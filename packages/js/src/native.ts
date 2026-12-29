// Native Node-API transport backed by `crates/osb-native`: the same shared
// library (`osb_native.dll`, `libosb_native.so`, `libosb_native.dylib`) the C#,
// C++, Go, Java and Python SDKs load, which also registers a Node-API module.
// It is exclusive to the `@tochii/osb-sdk-js/native` entry point and is loaded
// directly with `process.dlopen` from an explicit path, the package's
// `native/<target>/` directory (installed by postinstall), or the nearest cargo
// `target/{release,debug}` directory in a repository checkout.
import {
    decodeWireFrames,
    encodeWireValue,
    FRAME_ERROR,
    FRAME_PROGRESS,
    FRAME_RESULT,
    nodeRequire,
    parseProgressEvent,
} from '@tochii/osb-sdk-wasm/runtime';

import type { ProgressCallback } from './progress';

interface NativeAddon {
    version(): string;
    execBinary?(request: Uint8Array): Uint8Array;
    execBinaryWithProgress?(
        request: Uint8Array,
        callback: (frameBytes: Uint8Array) => void
    ): Uint8Array;
    callOpen?(request: Uint8Array): Uint8Array;
    callNext?(session: number): Uint8Array;
    callClose?(session: number): Uint8Array;
    createRuntime(width: number, height: number): unknown;
    runtimeExec(handle: unknown, request: string): string;
    runtimeExecBinary(handle: unknown, request: Uint8Array): Uint8Array;
    runtimeExecWithProgress?(
        handle: unknown,
        request: string,
        callback: (eventJson: string) => void
    ): string;
    runtimeFree(handle: unknown): void;
}

export interface NativeRuntimeBridge {
    exec(request: unknown, onProgress?: ProgressCallback): unknown;
    dispose(): void;
}

interface PathApi {
    dirname(path: string): string;
    join(...parts: string[]): string;
    resolve(...parts: string[]): string;
}

interface FsApi {
    existsSync(path: string): boolean;
    statSync?(path: string): { mtimeMs: number; isFile(): boolean };
}

interface ResolvingRequire {
    (id: string): unknown;
    resolve?: (id: string) => string;
}

interface NativeProcessApi {
    arch?: string;
    platform?: string;
    env?: Record<string, string | undefined>;
    dlopen?: (module: { exports: unknown }, filename: string) => void;
    getBuiltinModule?: (id: string) => unknown;
}

interface NativeScope {
    __osbtk_native?: unknown;
    __osbtk_native_path?: string;
    /** Set to `false` to ignore cargo build outputs in a repository checkout. */
    __osbtk_native_checkout?: boolean;
    __osbtk_io_environment?: string;
    process?: NativeProcessApi;
}

interface NativeAddonError extends Error {
    code: string;
    path?: string;
}

const NATIVE_EXPORTS = [
    'version',
    'execBinary',
    'createRuntime',
    'runtimeExec',
    'runtimeExecBinary',
    'runtimeFree',
] as const;

function moduleRequire(): ResolvingRequire | undefined {
    return nodeRequire((import.meta as { url?: string }).url) as ResolvingRequire | undefined;
}

function requireBuiltin<T>(require: ResolvingRequire, id: string): T | undefined {
    const specifiers = id.startsWith('node:') ? [id, id.slice('node:'.length)] : [id];
    for (const specifier of specifiers) {
        try {
            return require(specifier) as T;
        } catch {
            // Try the next spelling on hosts without the `node:` prefix.
        }
    }
    return undefined;
}

function nativeTarget(): string | undefined {
    const process = (globalThis as NativeScope).process;
    const os =
        process?.platform === 'win32'
            ? 'windows'
            : process?.platform === 'darwin'
              ? 'macos'
              : process?.platform === 'linux'
                ? 'linux'
                : undefined;
    const arch =
        process?.arch === 'x64'
            ? 'x64'
            : process?.arch === 'ia32'
              ? 'x86'
              : process?.arch === 'arm64'
                ? 'arm64'
                : process?.arch === 'arm'
                  ? 'arm'
                  : undefined;
    return os && arch ? `${os}-${arch}` : undefined;
}

function nativeLibraryFileName(target: string): string | undefined {
    const os = target.slice(0, target.indexOf('-'));
    switch (os) {
        case 'windows':
            return 'osb_native.dll';
        case 'macos':
            return 'libosb_native.dylib';
        case 'linux':
            return 'libosb_native.so';
        default:
            return undefined;
    }
}

function missingNativeExports(value: unknown): string[] {
    if (typeof value !== 'object' || value === null) return [...NATIVE_EXPORTS];
    const addon = value as Record<string, unknown>;
    return NATIVE_EXPORTS.filter(name => typeof addon[name] !== 'function');
}

function isNativeAddon(value: unknown): value is NativeAddon {
    return missingNativeExports(value).length === 0;
}

function createNativeAddonError(
    code: string,
    message: string,
    options: { cause?: unknown; path?: string } = {}
): NativeAddonError {
    const error = (
        options.cause === undefined
            ? new Error(message)
            : new Error(message, { cause: options.cause })
    ) as NativeAddonError;
    error.code = code;
    if (options.path !== undefined) error.path = options.path;
    return error;
}

function describeError(error: unknown): string {
    if (!(error instanceof Error)) return String(error);
    const code = (error as { code?: unknown }).code;
    const message = error.message || String(error);
    return typeof code === 'string' && code.length > 0 && !message.includes(code)
        ? `${message} (${code})`
        : message;
}

function packageRoot(require: ResolvingRequire, pathApi: PathApi | undefined): string | undefined {
    if (!pathApi || typeof require.resolve !== 'function') return undefined;
    for (const specifier of ['@tochii/osb-sdk-js/package.json', '../package.json']) {
        try {
            const manifest = require.resolve(specifier);
            if (typeof manifest === 'string') return pathApi.dirname(manifest);
        } catch {
            // Try the next resolution strategy (bundled output vs package scope).
        }
    }
    return undefined;
}

interface NativeCandidate {
    path: string;
    explicit: boolean;
}

function isFile(fs: FsApi | undefined, path: string): boolean {
    if (!fs) return false;
    try {
        return fs.statSync ? fs.statSync(path).isFile() : fs.existsSync(path);
    } catch {
        return false;
    }
}

function modifiedAt(fs: FsApi, path: string): number {
    try {
        return fs.statSync?.(path).mtimeMs ?? 0;
    } catch {
        return 0;
    }
}

/**
 * Picks the library to load: an explicit path (always used, even when
 * missing, so load errors name it), the package-installed copy, or the most
 * recently built cargo output in the nearest `target/` directory above the
 * package (a repository checkout).
 */
function nativeCandidate(require: ResolvingRequire): NativeCandidate | undefined {
    const scope = globalThis as NativeScope;
    const env = scope.process?.env ?? {};
    const pathApi = requireBuiltin<PathApi>(require, 'node:path');
    const configured = [
        scope.__osbtk_native_path,
        env.OSBTK_NATIVE_PATH,
        env.OSBTK_NATIVE_LIB,
    ].find((value): value is string => typeof value === 'string' && value.length > 0);
    if (configured) {
        return { path: pathApi ? pathApi.resolve(configured) : configured, explicit: true };
    }
    const target = nativeTarget();
    const fileName = target ? nativeLibraryFileName(target) : undefined;
    const root = packageRoot(require, pathApi);
    if (!target || !fileName || !root || !pathApi) return undefined;
    const fs = requireBuiltin<FsApi>(require, 'node:fs');
    const installed = pathApi.join(root, 'native', target, fileName);
    if (!fs || isFile(fs, installed)) return { path: installed, explicit: false };
    if (scope.__osbtk_native_checkout === false) return undefined;

    let directory = root;
    for (;;) {
        const built = ['release', 'debug']
            .map(profile => pathApi.join(directory, 'target', profile, fileName))
            .filter(path => isFile(fs, path))
            .sort((a, b) => modifiedAt(fs, b) - modifiedAt(fs, a));
        if (built.length > 0) return { path: built[0]!, explicit: false };
        const parent = pathApi.dirname(directory);
        if (parent === directory) break;
        directory = parent;
    }
    return undefined;
}

function loadNativeLibrary(candidate: NativeCandidate): NativeAddon {
    const scope = globalThis as NativeScope;
    const process = scope.process;
    if (!process || typeof process.dlopen !== 'function') {
        throw createNativeAddonError(
            'OSBTK_NATIVE_ADDON_UNAVAILABLE',
            `the native osbTK SDK library requires a Node-compatible runtime with process.dlopen (wanted ${candidate.path})`
        );
    }
    const module = { exports: {} as unknown };
    try {
        process.dlopen(module, candidate.path);
    } catch (cause) {
        throw createNativeAddonError(
            'OSBTK_NATIVE_ADDON_LOAD_FAILED',
            `failed to load the native osbTK SDK library from ${candidate.path}: ${describeError(cause)}`,
            { cause, path: candidate.path }
        );
    }
    const missing = missingNativeExports(module.exports);
    if (missing.length > 0) {
        throw createNativeAddonError(
            'OSBTK_NATIVE_ADDON_INVALID',
            `the native osbTK SDK library at ${candidate.path} does not export ${missing.join(', ')}`,
            { path: candidate.path }
        );
    }
    return module.exports as NativeAddon;
}

let probed: NativeAddon | undefined;
let nativeTransportMode = false;

/** Enables the native FFI transport for this module instance (`/native` entry). */
export function enableNativeTransport(): void {
    nativeTransportMode = true;
}

/** Enables or disables the native FFI transport (used by tests). */
export function setNativeTransportEnabled(enabled: boolean): void {
    nativeTransportMode = enabled;
}

/** Whether the native FFI transport was selected by the imported entry point. */
export function nativeTransportEnabled(): boolean {
    return nativeTransportMode;
}

/** Clears the cached native library (used by tests). */
export function resetNativeAddonProbe(): void {
    probed = undefined;
}

/**
 * Loads the native library when installed or configured. Missing optional
 * installations return undefined so `/native` can throw its installation
 * guidance; a library that exists but fails to load throws the loader error
 * with its original cause preserved.
 */
export function nativeAddon(): NativeAddon | undefined {
    const scope = globalThis as NativeScope;
    if (scope.__osbtk_native !== undefined && scope.__osbtk_native !== null) {
        if (isNativeAddon(scope.__osbtk_native)) return scope.__osbtk_native;
        const missing = missingNativeExports(scope.__osbtk_native);
        throw createNativeAddonError(
            'OSBTK_NATIVE_ADDON_INVALID',
            `globalThis.__osbtk_native is missing native osbTK SDK functions: ${missing.join(', ')}`
        );
    }
    if (probed) return probed;

    const require = moduleRequire();
    if (!require) return undefined;
    const candidate = nativeCandidate(require);
    if (!candidate) return undefined;
    const addon = loadNativeLibrary(candidate);
    probed = addon;
    return addon;
}

/** Loads the native library or throws a clear installation/load error. */
export function requireNativeAddon(): NativeAddon {
    const addon = nativeAddon();
    if (addon) return addon;

    const scope = globalThis as NativeScope;
    const target = nativeTarget();
    const fileName = target ? nativeLibraryFileName(target) : undefined;
    if (!target || !fileName) {
        const platform = scope.process?.platform ?? 'unknown';
        const arch = scope.process?.arch ?? 'unknown';
        throw createNativeAddonError(
            'OSBTK_NATIVE_ADDON_UNAVAILABLE',
            `the native osbTK SDK library is unavailable for ${platform}/${arch}; ` +
                'supported targets are windows-x64, windows-x86, windows-arm64, ' +
                'linux-x64, linux-x86, linux-arm64, linux-arm, macos-x64 and macos-arm64'
        );
    }

    const require = moduleRequire();
    const pathApi = require ? requireBuiltin<PathApi>(require, 'node:path') : undefined;
    const root = require ? packageRoot(require, pathApi) : undefined;
    const expected =
        root && pathApi
            ? pathApi.join(root, 'native', target, fileName)
            : `native/${target}/${fileName}`;
    const message =
        `the native osbTK SDK library (${fileName}, ${target}) is unavailable; ` +
        `the @tochii/osb-sdk-js postinstall script installs it at ${expected}, ` +
        'a repository checkout uses `cargo build -p osb-native --release`, or set ' +
        'OSBTK_NATIVE_PATH to the downloaded native library';
    throw createNativeAddonError('OSBTK_NATIVE_ADDON_UNAVAILABLE', message);
}

function progressHandler(
    onProgress: ProgressCallback,
    errors: unknown[]
): (eventJson: string) => void {
    return eventJson => {
        try {
            onProgress(parseProgressEvent(eventJson));
        } catch (error) {
            errors.push(error);
        }
    };
}

/** Returns the result carried by binary bridge response frames. */
function binaryFrameResult(resultBytes: Uint8Array): unknown {
    for (const frame of decodeWireFrames(resultBytes)) {
        if (frame.kind === FRAME_ERROR) {
            const value = frame.value as { error?: unknown } | null;
            throw new Error(
                typeof value?.error === 'string' ? value.error : 'binary bridge operation failed'
            );
        }
        if (frame.kind === FRAME_RESULT) return frame.value;
    }
    throw new Error('binary bridge operation returned no result frame');
}

/** Runs a bridge request directly against the native Rust SDK. */
export function nativeBridgeExec(request: unknown, onProgress?: ProgressCallback): unknown {
    const addon = requireNativeAddon();
    if (typeof addon.execBinary !== 'function') {
        throw new Error('The loaded native addon does not expose the binary bridge transport.');
    }
    const errors: unknown[] = [];
    const handleFrame = (frameBytes: Uint8Array): void => {
        for (const frame of decodeWireFrames(frameBytes)) {
            if (frame.kind !== FRAME_PROGRESS || typeof onProgress !== 'function') continue;
            try {
                onProgress(frame.value as Parameters<ProgressCallback>[0]);
            } catch (error) {
                errors.push(error);
            }
        }
    };
    const encoded = encodeWireValue(request);
    const resultBytes =
        typeof onProgress === 'function' && typeof addon.execBinaryWithProgress === 'function'
            ? addon.execBinaryWithProgress(encoded, handleFrame)
            : addon.execBinary(encoded);
    if (errors.length > 0) throw errors[0];
    return binaryFrameResult(resultBytes);
}

function binaryRawIoRequest(request: unknown, input: Uint8Array): Record<string, unknown> {
    const fields =
        typeof request === 'object' && request !== null && !Array.isArray(request)
            ? { ...(request as Record<string, unknown>) }
            : {};
    const op = typeof fields.op === 'string' ? fields.op : '';
    const base = op.endsWith('Sync') ? op.slice(0, -'Sync'.length) : op;
    if (base === 'IO.write' || base === 'IO.append' || base === 'IO.writeStreamChunk') {
        fields.content = input;
    } else if (base === 'IO.writeBuffer' || base === 'IO.appendBuffer') {
        fields.buffer = { content: input };
    } else if (base === 'IO.writeBlob' || base === 'IO.appendBlob') {
        const mimeType = typeof fields.mimeType === 'string' ? fields.mimeType : undefined;
        delete fields.mimeType;
        fields.blob = { content: input, ...(mimeType !== undefined ? { mimeType } : {}) };
    }
    return fields;
}

/** Runs a byte-carrying IO bridge request directly against the native Rust SDK. */
export function nativeBridgeExecBlob(
    request: unknown,
    input: Uint8Array
): { meta: unknown; bytes: Uint8Array } {
    const response = nativeBridgeExec(binaryRawIoRequest(request, input));
    const meta =
        typeof response === 'object' && response !== null && !Array.isArray(response)
            ? { ...(response as Record<string, unknown>) }
            : {};
    const content = meta.content;
    let bytes: Uint8Array = new Uint8Array();
    if (content instanceof Uint8Array) bytes = content;
    else if (Array.isArray(content)) bytes = Uint8Array.from(content as number[]);
    else if (content instanceof ArrayBuffer) bytes = new Uint8Array(content);
    delete meta.content;
    return { meta, bytes };
}

/** Creates a native runtime handle for the `/native` entry point. */
export function createNativeBridgeRuntime(width: number, height: number): NativeRuntimeBridge {
    const addon = requireNativeAddon();
    const handle = addon.createRuntime(width, height);
    let disposed = false;
    return {
        exec(request: unknown, onProgress?: ProgressCallback): unknown {
            if (disposed) throw new Error('the native osbTK runtime has been disposed');
            if (
                typeof onProgress === 'function' &&
                typeof addon.runtimeExecWithProgress === 'function'
            ) {
                const errors: unknown[] = [];
                const result = addon.runtimeExecWithProgress(
                    handle,
                    JSON.stringify(request),
                    progressHandler(onProgress, errors)
                );
                if (errors.length > 0) throw errors[0];
                return JSON.parse(result) as unknown;
            }
            // Binary wire: pure operations skip the runtime's JSON value tree.
            return binaryFrameResult(addon.runtimeExecBinary(handle, encodeWireValue(request)));
        },
        dispose(): void {
            if (disposed) return;
            disposed = true;
            try {
                addon.runtimeFree(handle);
            } catch {
                // Already finalized by the host.
            }
        },
    };
}
