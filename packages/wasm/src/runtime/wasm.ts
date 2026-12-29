// Internal WASM loader and JSON bridge helpers shared by the Neutral runtime.
// The generated `wasm/osb_wasm.js` is a CommonJS module (wasm-bindgen
// `--target nodejs`), loaded on the first runtime call
// through a `require` resolved for the host (`./require.ts`): Node 22.3+ needs no
// static `node:` import, older Node ESM loads `node:module` at startup, and
// CommonJS/CEP hosts use their own `require`.
import type * as Wasm from '../../wasm/osb_wasm.js';
import type { MediaInfo, StoryboardVideoFrames } from '../media/types.js';
import type { IOContext } from '../types/index.js';
import type { Json } from '../types/runtime.js';
import {
    parseProgressEvent,
    reportHostProgress,
    type ProgressCallback,
    type ProgressEvent,
} from './progress.js';
import { nodeRequire } from './require.js';
import {
    decodeWireFrames,
    encodeWireValue,
    FRAME_END,
    FRAME_ERROR,
    FRAME_PROGRESS,
    FRAME_RESULT,
    RawGenerator,
    WIRE_PROTOCOL_VERSION,
    WIRE_SCHEMA_HASH,
    wireOpId,
    type RawFrame,
} from './wire.js';

export { RawGenerator, type RawFrame } from './wire.js';

interface WasmBinaryModule {
    execBinary?(request: Uint8Array): Uint8Array;
    execBinaryWithProgress?(request: Uint8Array, callback: (frame: Uint8Array) => void): Uint8Array;
    callOpen?(request: Uint8Array): Uint8Array;
    callNext?(session: number): Uint8Array;
    callClose?(session: number): Uint8Array;
}

let wireProtocolChecked = false;

const RAW_PROTOCOL_OPS = new Set(['call.open', 'call.next', 'call.close']);

function withWireOpId(request: Json): Json {
    if (typeof request !== 'object' || request === null || Array.isArray(request)) return request;
    const fields = request as Record<string, unknown>;
    if (typeof fields.op !== 'string' || fields.op.length === 0 || fields.opId !== undefined) {
        return request;
    }
    if (RAW_PROTOCOL_OPS.has(fields.op)) return request;
    const { op, ...rest } = fields;
    return { ...rest, opId: wireOpId(op as string) };
}

function ensureWireProtocol(module: typeof Wasm & WasmBinaryModule): void {
    if (wireProtocolChecked) return;
    const request = encodeWireValue({ op: 'Engine.wireProtocol' });
    let bytes: Uint8Array;
    if (typeof module.execBinaryWithProgress === 'function') {
        bytes = module.execBinaryWithProgress(request, () => {});
    } else {
        bytes = module.execBinary!(request);
    }
    const frames = decodeWireFrames(bytes);
    const result = frames.find(frame => frame.kind === FRAME_RESULT)?.value as
        | { version?: unknown; schemaHash?: unknown; error?: unknown }
        | undefined;
    if (!result || result.error) {
        throw new Error(
            `Binary bridge handshake failed: ${typeof result?.error === 'string' ? result.error : 'no result'}`
        );
    }
    if (result.version !== WIRE_PROTOCOL_VERSION || result.schemaHash !== WIRE_SCHEMA_HASH) {
        throw new Error(
            `Incompatible binary bridge protocol: expected ${WIRE_PROTOCOL_VERSION}/${WIRE_SCHEMA_HASH}, got ${String(result.version)}/${String(result.schemaHash)}`
        );
    }
    wireProtocolChecked = true;
}

function invokeBinary(prepared: Json, onProgress?: (event: ProgressEvent) => void): Json {
    beginCall();
    try {
        const result = invokeBinaryOnce(prepared, onProgress);
        noteMemoryResult(prepared, result);
        return result;
    } finally {
        endCall();
    }
}

function invokeBinaryOnce(prepared: Json, onProgress?: (event: ProgressEvent) => void): Json {
    const module = wasm() as typeof Wasm & WasmBinaryModule;
    if (typeof module.execBinary !== 'function') {
        throw new Error('The loaded WASM runtime does not expose the binary bridge transport.');
    }
    ensureWireProtocol(module);
    const errors: unknown[] = [];
    const handleProgress = (frameBytes: Uint8Array): void => {
        for (const frame of decodeWireFrames(frameBytes)) {
            if (frame.kind !== FRAME_PROGRESS || !onProgress) continue;
            try {
                onProgress(frame.value as ProgressEvent);
            } catch (error) {
                errors.push(error);
            }
        }
    };
    const encoded = encodeWireValue(prepared);
    const resultBytes =
        onProgress && typeof module.execBinaryWithProgress === 'function'
            ? module.execBinaryWithProgress(encoded, handleProgress)
            : module.execBinary(encoded);
    const frames = decodeWireFrames(resultBytes);
    if (errors.length > 0) throw errors[0];
    for (const frame of frames) {
        if (frame.kind === FRAME_RESULT) return transformBridgeResponse(frame.value as Json);
        if (frame.kind === FRAME_ERROR) {
            const value = frame.value as { error?: unknown } | null;
            throw new Error(
                typeof value?.error === 'string' ? value.error : 'binary bridge operation failed'
            );
        }
    }
    throw new Error('binary bridge operation returned no result frame');
}

/** A pull iterator over one raw session, fetching frames on demand via
 * `callNext` and releasing the session on completion/return/close. */
export class RawSession implements IterableIterator<RawFrame> {
    private done = false;
    private closed = false;
    constructor(
        private readonly sessionId: number,
        private readonly module: WasmBinaryModule,
        private readonly onProgress?: (event: ProgressEvent) => void
    ) {}

    get id(): number {
        return this.sessionId;
    }

    next(): IteratorResult<RawFrame> {
        if (this.done || this.closed) return { done: true, value: undefined };
        const bytes = this.module.callNext?.(this.sessionId);
        if (!bytes || bytes.length === 0) {
            this.finish();
            return { done: true, value: undefined };
        }
        const [frame] = decodeWireFrames(bytes);
        if (!frame || frame.kind === FRAME_END) {
            this.finish();
            return { done: true, value: undefined };
        }
        if (frame.kind === FRAME_PROGRESS && this.onProgress) {
            try {
                this.onProgress(frame.value as ProgressEvent);
            } catch (error) {
                this.finish();
                throw error;
            }
        }
        if (frame.kind === FRAME_RESULT || frame.kind === FRAME_ERROR) {
            this.finish();
        }
        return { done: false, value: frame };
    }

    return(): IteratorResult<RawFrame> {
        this.finish();
        return { done: true, value: undefined };
    }

    throw(error?: unknown): IteratorResult<RawFrame> {
        this.finish();
        throw error;
    }

    [Symbol.iterator](): IterableIterator<RawFrame> {
        return this;
    }

    /** Releases the native session slot (idempotent). */
    close(): void {
        this.finish();
    }

    private finish(): void {
        if (this.closed) return;
        this.closed = true;
        this.done = true;
        try {
            this.module.callClose?.(this.sessionId);
        } catch {
            // Session release is best-effort during iterator completion.
        }
    }
}

/** A typed pull stream over one raw session: yields progress events and
 * exposes the decoded final result, auto-closing the session on completion,
 * early return, or error. */
export class TypedSession<T> implements IterableIterator<ProgressEvent> {
    private finalResult: T | undefined;
    private hasResult = false;
    private done = false;

    constructor(
        private readonly session: RawSession,
        private readonly decode: (value: unknown) => T
    ) {}

    /** The decoded result once the result frame has been consumed. */
    get result(): T | undefined {
        return this.hasResult ? this.finalResult : undefined;
    }

    /** Whether the result frame has been consumed. */
    get completed(): boolean {
        return this.hasResult;
    }

    next(): IteratorResult<ProgressEvent> {
        while (!this.done) {
            const step = this.session.next();
            if (step.done || !step.value) {
                this.done = true;
                return { done: true, value: undefined };
            }
            const frame = step.value;
            if (frame.kind === FRAME_PROGRESS) {
                return { done: false, value: frame.value as ProgressEvent };
            }
            if (frame.kind === FRAME_RESULT) {
                this.done = true;
                this.finalResult = this.decode(frame.value);
                this.hasResult = true;
                return { done: true, value: undefined };
            }
            if (frame.kind === FRAME_ERROR) {
                this.done = true;
                const value = frame.value as { error?: unknown } | null;
                throw new Error(
                    typeof value?.error === 'string'
                        ? value.error
                        : 'binary bridge operation failed'
                );
            }
        }
        return { done: true, value: undefined };
    }

    return(): IteratorResult<ProgressEvent> {
        this.close();
        return { done: true, value: undefined };
    }

    throw(error?: unknown): IteratorResult<ProgressEvent> {
        this.close();
        throw error;
    }

    [Symbol.iterator](): IterableIterator<ProgressEvent> {
        return this;
    }

    /** Consumes all remaining frames and returns the decoded result. */
    finish(): T {
        while (!this.done) this.next();
        if (!this.hasResult) {
            throw new Error('operation stream ended without a result frame');
        }
        return this.finalResult as T;
    }

    /** Releases the underlying session (idempotent). */
    close(): void {
        this.done = true;
        this.session.close();
    }
}

/** Raw binary bridge client: operations return frame generators. */
export class RawClient {
    constructor(private readonly baseRequest: Json = {}) {}

    /** Opens a raw pull session for a request, returning an on-demand generator. */
    openRaw(request: Json, onProgress?: (event: ProgressEvent) => void): RawSession {
        const module = wasm() as typeof Wasm & WasmBinaryModule;
        if (
            typeof module.callOpen !== 'function' ||
            typeof module.callNext !== 'function' ||
            typeof module.callClose !== 'function'
        ) {
            throw new Error('The loaded WASM runtime does not expose the raw session transport.');
        }
        ensureWireProtocol(module);
        const prepared = prepareBridgeRequest(
            withWireOpId({
                ...(typeof this.baseRequest === 'object' &&
                this.baseRequest !== null &&
                !Array.isArray(this.baseRequest)
                    ? (this.baseRequest as Record<string, unknown>)
                    : {}),
                ...(typeof request === 'object' && request !== null && !Array.isArray(request)
                    ? (request as Record<string, unknown>)
                    : {}),
            })
        );
        const response = module.callOpen(encodeWireValue(prepared));
        for (const frame of decodeWireFrames(response)) {
            if (frame.kind === FRAME_ERROR) {
                const value = frame.value as { error?: unknown } | null;
                throw new Error(
                    typeof value?.error === 'string' ? value.error : 'raw session open failed'
                );
            }
            if (frame.kind !== FRAME_RESULT) continue;
            const value = frame.value as { session?: unknown; error?: unknown } | null;
            if (typeof value?.error === 'string') throw new Error(value.error);
            if (typeof value?.session !== 'number') {
                throw new Error('raw session open returned no session id');
            }
            return new RawSession(value.session, module, onProgress);
        }
        throw new Error('raw session open returned no result frame');
    }

    /** Opens a typed pull stream: progress events are yielded and the final
     * result is decoded through `decode` without JSON text. */
    openTyped<T>(
        request: Json,
        decode: (value: unknown) => T,
        onProgress?: (event: ProgressEvent) => void
    ): TypedSession<T> {
        return new TypedSession(this.openRaw(request, onProgress), decode);
    }

    /** Runs an operation through a typed pull stream and returns its decoded result. */
    callTyped<T>(request: Json, decode: (value: unknown) => T, onProgress?: ProgressCallback): T {
        return this.openTyped(request, decode, onProgress).finish();
    }

    callRaw(request: Json, onProgress?: ProgressCallback): RawGenerator {
        const prepared = prepareBridgeRequest(
            withWireOpId({
                ...(typeof this.baseRequest === 'object' &&
                this.baseRequest !== null &&
                !Array.isArray(this.baseRequest)
                    ? (this.baseRequest as Record<string, unknown>)
                    : {}),
                ...(typeof request === 'object' && request !== null && !Array.isArray(request)
                    ? (request as Record<string, unknown>)
                    : {}),
            })
        );
        const module = wasm() as typeof Wasm & WasmBinaryModule;
        if (typeof module.execBinary !== 'function') {
            throw new Error('The loaded WASM runtime does not expose the binary bridge transport.');
        }
        ensureWireProtocol(module);
        const frames: RawFrame[] = [];
        const errors: unknown[] = [];
        const handleProgress = (frameBytes: Uint8Array): void => {
            for (const frame of decodeWireFrames(frameBytes)) {
                frames.push(frame);
                if (frame.kind === FRAME_PROGRESS && onProgress) {
                    try {
                        onProgress(frame.value as ProgressEvent);
                    } catch (error) {
                        errors.push(error);
                    }
                }
            }
        };
        const encoded = encodeWireValue(prepared);
        const resultBytes =
            onProgress && typeof module.execBinaryWithProgress === 'function'
                ? module.execBinaryWithProgress(encoded, handleProgress)
                : module.execBinary(encoded);
        for (const frame of decodeWireFrames(resultBytes)) frames.push(frame);
        if (errors.length > 0) throw errors[0];
        return new RawGenerator(frames);
    }
}

interface WasmScope {
    /** A preloaded `osb_wasm.js` module (for bundles that ship it elsewhere). */
    __osbtk_wasm?: typeof Wasm;
    /** The absolute path of `osb_wasm.js` (for bundles that ship it elsewhere). */
    __osbtk_wasm_path?: string;
    /** The absolute path of the async `osb_wasm_async.js` loader. */
    __osbtk_wasm_async_path?: string;
}

type AsyncWasmModule = typeof Wasm & {
    /** The async initializer exported by the patched `osb_wasm_async.js`. */
    __osbtk_async_init?: () => Promise<unknown>;
    /** Alias for the async initializer. */
    init?: () => Promise<unknown>;
};

interface NativeRuntimeHandle {
    exec(request: Json, onProgress?: ProgressCallback): Json;
    free(): void;
}

interface WasmRuntimeHandle {
    exec(request: string): string;
    execBinary?(request: Uint8Array): Uint8Array;
    execWithProgress?(request: string, callback: (eventJson: string) => void): string;
    free(): void;
}

/** Returns the result carried by binary runtime response frames. */
function runtimeFrameResult(resultBytes: Uint8Array): Json {
    for (const frame of decodeWireFrames(resultBytes)) {
        if (frame.kind === FRAME_RESULT) return frame.value as Json;
        if (frame.kind === FRAME_ERROR) {
            const value = frame.value as { error?: unknown } | null;
            return {
                error: typeof value?.error === 'string' ? value.error : 'runtime operation failed',
            };
        }
    }
    return { error: 'runtime operation returned no result frame' };
}

let loaded: typeof Wasm | undefined;
let loadingAsync: Promise<void> | undefined;
/** Whether the runtime was loaded through the async loader (`initializeWasm`). */
let loadedAsync = false;
/** The old instance, still served while an async recycle loads its replacement. */
let recyclingFrom: typeof Wasm | undefined;

// --- Memory recycling ------------------------------------------------------
//
// WASM linear memory never shrinks. Mirroring the toolkit's memory limits
// (`Engine.configureMemory`), the loader restarts an idle instance that has
// reserved at least `recycleBytes` once no call ran for `recycleIdleMs`, unless
// it holds open handles (SQLite databases, streams, sessions). The configured
// limits are applied again to the fresh instance.

interface MemoryLimitsMirror {
    cacheBytes: number;
    recycleBytes: number;
    recycleIdleMs: number;
}

const memoryLimits: MemoryLimitsMirror = {
    cacheBytes: 256 * 1024 * 1024,
    recycleBytes: 1024 * 1024 * 1024,
    recycleIdleMs: 60_000,
};
/** The last `Engine.configureMemory` request, replayed on a fresh instance. */
let memoryUpdate: Record<string, unknown> | undefined;
let callsInFlight = 0;
let recycleTimer: ReturnType<typeof setTimeout> | undefined;
let recycleListener: ((event: WasmRecycleEvent) => void) | undefined;

/** What a memory recycle did, for {@link onWasmRecycle}. */
export interface WasmRecycleEvent {
    /** The reserved linear memory released, in bytes. */
    releasedBytes: number;
}

/** Calls `listener` after each automatic recycle (pass `undefined` to stop). */
export function onWasmRecycle(listener: ((event: WasmRecycleEvent) => void) | undefined): void {
    recycleListener = listener;
}

function beginCall(): void {
    callsInFlight += 1;
    if (recycleTimer !== undefined) {
        clearTimeout(recycleTimer);
        recycleTimer = undefined;
    }
}

function endCall(): void {
    callsInFlight = Math.max(0, callsInFlight - 1);
    if (callsInFlight > 0) return;
    scheduleRecycle();
}

function scheduleRecycle(): void {
    const { recycleBytes, recycleIdleMs } = memoryLimits;
    if (recycleTimer !== undefined) clearTimeout(recycleTimer);
    recycleTimer = undefined;
    if (!(recycleBytes > 0) || !(recycleIdleMs > 0) || !loaded) return;
    if (wasmMemoryBytes() < recycleBytes) return;
    const timer = setTimeout(() => {
        recycleTimer = undefined;
        void recycleIfIdle();
    }, recycleIdleMs);
    (timer as { unref?: () => void }).unref?.();
    recycleTimer = timer;
}

function operationOf(prepared: Json): string {
    if (typeof prepared !== 'object' || prepared === null || Array.isArray(prepared)) return '';
    const fields = prepared as Record<string, unknown>;
    if (typeof fields.op === 'string') return fields.op;
    if (fields.opId === wireOpId('Engine.configureMemory')) return 'Engine.configureMemory';
    if (fields.opId === wireOpId('Engine.memoryUsage')) return 'Engine.memoryUsage';
    return '';
}

function mirrorLimits(value: unknown): void {
    if (typeof value !== 'object' || value === null) return;
    const limits = value as Record<string, unknown>;
    for (const key of ['cacheBytes', 'recycleBytes', 'recycleIdleMs'] as const) {
        const next = Number(limits[key]);
        if (Number.isFinite(next) && next >= 0) memoryLimits[key] = next;
    }
}

function noteMemoryResult(prepared: Json, result: Json): void {
    const op = operationOf(prepared);
    if (op === 'Engine.configureMemory') {
        const { op: _op, opId: _opId, ...update } = prepared as Record<string, unknown>;
        memoryUpdate = { ...memoryUpdate, ...update };
        mirrorLimits(result);
    } else if (op === 'Engine.memoryUsage') {
        mirrorLimits((result as { limits?: unknown } | null)?.limits);
    }
}

/** Applies the configured memory limits to a freshly loaded instance. */
function replayMemoryLimits(): void {
    if (!memoryUpdate) return;
    invokeBinaryOnce(
        prepareBridgeRequest(withWireOpId({ op: 'Engine.configureMemory', ...memoryUpdate }))
    );
}

async function recycleIfIdle(): Promise<void> {
    if (callsInFlight > 0 || !loaded || recyclingFrom) return;
    const before = wasmMemoryBytes();
    if (before < memoryLimits.recycleBytes) return;
    let openHandles = 0;
    try {
        const usage = invokeBinaryOnce(
            prepareBridgeRequest(withWireOpId({ op: 'Engine.memoryUsage' }))
        ) as { openHandles?: number } | null;
        openHandles = Number(usage?.openHandles ?? 0);
    } catch {
        // A trapped instance cannot report; recycling it is the right call.
    }
    if (openHandles > 0) return;
    await recycleWasm();
    recycleListener?.({ releasedBytes: Math.max(0, before - wasmMemoryBytes()) });
}

/**
 * Replaces the WASM instance with a fresh one now (the automatic recycle does
 * this when idle). Loaded through the async loader, the old instance keeps
 * serving calls until its replacement is ready. Open handles (SQLite
 * databases, streams, sessions) do not carry over.
 */
export async function recycleWasm(): Promise<void> {
    if (recycleTimer !== undefined) clearTimeout(recycleTimer);
    recycleTimer = undefined;
    const wasAsync = loadedAsync;
    const old = loaded;
    resetWasm();
    if (!wasAsync) return;
    recyclingFrom = old;
    try {
        await initializeWasm();
    } finally {
        recyclingFrom = undefined;
    }
}
/** The resolved module id `loaded` was required from, to drop it on reset. */
let loadedId: string | undefined;

type ResolvingRequire = {
    resolve?: (id: string) => string;
    cache?: Record<string, unknown>;
};

function rememberLoadedId(require: unknown, candidate: string): void {
    try {
        loadedId = (require as ResolvingRequire).resolve?.(candidate);
    } catch {
        loadedId = undefined;
    }
}

/**
 * Drops the loaded WASM runtime, so the next `initialize()` (or runtime call)
 * starts a fresh instance with new linear memory. WASM memory only grows, so a
 * long-lived host recycles the runtime to give a memory peak back, or to
 * recover after a trap (`unreachable`, out of memory) leaves the instance
 * unusable. Objects made by the old runtime keep using it until they are
 * collected; runtime handles (open SQLite databases, sessions) do not carry
 * over. Call it only while no runtime call is in flight.
 */
export function resetWasm(): void {
    const scope = globalThis as WasmScope;
    if (scope.__osbtk_wasm === loaded) delete scope.__osbtk_wasm;
    loaded = undefined;
    loadedAsync = false;
    if (loadedId) {
        const require = nodeRequire((import.meta as { url?: string }).url) as
            | ResolvingRequire
            | undefined;
        if (require?.cache) delete require.cache[loadedId];
        loadedId = undefined;
    }
}

/** The loaded WASM runtime's linear memory size in bytes (0 when unknown). */
export function wasmMemoryBytes(): number {
    if (!loaded) return 0;
    const read = (loaded as { __osbtk_memory_bytes?: () => number }).__osbtk_memory_bytes;
    if (typeof read === 'function') return read();
    // The synchronous loader exposes no memory handle: ask the runtime.
    try {
        const usage = invokeBinaryOnce(
            prepareBridgeRequest(withWireOpId({ op: 'Engine.memoryUsage' }))
        ) as { reservedBytes?: number } | null;
        return Number(usage?.reservedBytes ?? 0);
    } catch {
        return 0;
    }
}

function describeError(error: unknown): string {
    if (error instanceof Error) {
        return error.stack || error.message || String(error);
    }
    return String(error);
}

function candidateList(suffix: 'osb_wasm.js' | 'osb_wasm_async.js'): string[] {
    const scope = globalThis as WasmScope;
    const asyncCandidateFromSyncPath =
        suffix === 'osb_wasm_async.js' && scope.__osbtk_wasm_path
            ? scope.__osbtk_wasm_path.replace(/osb_wasm\.js$/, 'osb_wasm_async.js')
            : undefined;
    const configured =
        suffix === 'osb_wasm_async.js'
            ? [scope.__osbtk_wasm_async_path, asyncCandidateFromSyncPath]
            : [scope.__osbtk_wasm_path];
    // Source execution (`src/runtime/wasm.ts`) and the bundled output
    // (`dist/*.js`) sit at different depths relative to the generated `wasm/`
    // directory, so probe the package-relative locations instead of relying on
    // the bundler preserving a single source-relative path. A bundle that ships
    // the loader elsewhere sets `__osbtk_wasm_path` / `__osbtk_wasm_async_path`.
    return [
        ...new Set(
            [
                ...configured.filter((candidate): candidate is string => Boolean(candidate)),
                `../../wasm/${suffix}`,
                `../wasm/${suffix}`,
                `./wasm/${suffix}`,
            ].filter(Boolean)
        ),
    ];
}

function loadFailureMessage(candidates: string[], errors: unknown[], asyncLoader: boolean): string {
    const details = candidates
        .map((candidate, index) => `  - ${candidate}: ${describeError(errors[index])}`)
        .join('\n');
    const hint = asyncLoader
        ? 'Include osb_wasm_async.js next to osb_wasm.js, set globalThis.__osbtk_wasm_async_path, or preload globalThis.__osbtk_wasm with the initialized module.'
        : 'Include osb_wasm.js next to osb_wasm_bg.wasm, set globalThis.__osbtk_wasm_path, or preload globalThis.__osbtk_wasm.';
    return `Unable to load the osbTK WASM runtime${asyncLoader ? ' asynchronously' : ''}. Tried:\n${details}\n${hint}`;
}

function loadWasm(): typeof Wasm {
    const scope = globalThis as WasmScope;
    if (scope.__osbtk_wasm) return scope.__osbtk_wasm;
    // `import.meta` is empty in the CommonJS build, where the module's own
    // `require` already resolves relative to this file.
    const require = nodeRequire((import.meta as { url?: string }).url);
    if (!require) {
        throw new Error(
            'The WASM runtime requires a Node host (Node 12+, including an Adobe CEP panel with Node enabled).'
        );
    }
    const candidates = candidateList('osb_wasm.js');
    const errors: unknown[] = [];
    for (const candidate of candidates) {
        try {
            const module = require(candidate) as typeof Wasm;
            loaded = module;
            rememberLoadedId(require, candidate);
            scope.__osbtk_wasm = module;
            return module;
        } catch (error) {
            errors.push(error);
        }
    }
    throw new Error(loadFailureMessage(candidates, errors, false), {
        cause: errors[errors.length - 1],
    });
}

/**
 * Loads and initializes the patched async WASM loader (`osb_wasm_async.js`).
 * It compiles the module with `WebAssembly.compile()` instead of the
 * synchronous `new WebAssembly.Module()` that blocks hosts such as Adobe CEP.
 */
export async function initializeWasm(): Promise<void> {
    if (loaded) return;
    const scope = globalThis as WasmScope;
    if (scope.__osbtk_wasm) {
        const preloaded = scope.__osbtk_wasm as AsyncWasmModule;
        const init = preloaded.__osbtk_async_init ?? preloaded.init;
        if (typeof init === 'function') {
            try {
                await init.call(preloaded);
            } catch (error) {
                throw new Error(
                    `Failed to initialize the preloaded osbTK WASM runtime: ${describeError(error)}`,
                    { cause: error }
                );
            }
        }
        loaded = preloaded;
        loadedAsync = true;
        replayMemoryLimits();
        return;
    }
    if (loadingAsync) return loadingAsync;
    loadingAsync = (async () => {
        const require = nodeRequire((import.meta as { url?: string }).url);
        if (!require) {
            throw new Error(
                'The WASM runtime requires a Node host (Node 12+, including an Adobe CEP panel with Node enabled).'
            );
        }
        const candidates = candidateList('osb_wasm_async.js');
        const errors: unknown[] = [];
        for (const candidate of candidates) {
            let module: AsyncWasmModule;
            try {
                module = require(candidate) as AsyncWasmModule;
            } catch (error) {
                errors.push(error);
                continue;
            }
            try {
                const init = module.__osbtk_async_init ?? module.init;
                if (typeof init !== 'function') {
                    throw new Error(
                        `${candidate} does not export an async initializer (expected __osbtk_async_init or init)`
                    );
                }
                await init.call(module);
                loaded = module as typeof Wasm;
                loadedAsync = true;
                rememberLoadedId(require, candidate);
                scope.__osbtk_wasm = module as typeof Wasm;
                replayMemoryLimits();
                return;
            } catch (error) {
                throw new Error(
                    `Failed to initialize the osbTK WASM runtime from ${candidate}: ${describeError(error)}`,
                    { cause: error }
                );
            }
        }
        throw new Error(loadFailureMessage(candidates, errors, true), {
            cause: errors[errors.length - 1],
        });
    })().finally(() => {
        loadingAsync = undefined;
    });
    return loadingAsync;
}

function wasm(): typeof Wasm {
    if (loaded) return loaded;
    if (recyclingFrom) return recyclingFrom;
    loaded = loadWasm();
    replayMemoryLimits();
    return loaded;
}

/** The filesystem context resolved by the JavaScript host. */
export function currentIOContext(): Exclude<IOContext, 'auto'> {
    const scope = globalThis as {
        __osbtk_io_environment?: string;
        process?: { versions?: { node?: string } };
    };
    if (scope.__osbtk_io_environment === 'node' || scope.__osbtk_io_environment === 'browser') {
        return scope.__osbtk_io_environment;
    }
    return scope.process?.versions?.node ? 'node' : 'browser';
}

/**
 * WASM has no native filesystem of its own: force the native libraries to the
 * memory filesystem context and let the installed Node/browser host perform
 * the actual I/O.
 */
export function prepareBridgeRequest(request: Json): Json {
    if (typeof request !== 'object' || request === null || Array.isArray(request)) {
        return request;
    }
    return { ...(request as Record<string, unknown>), filesystem: 'memory' };
}

/**
 * Transform a memory-context response into the Node/browser host filesystem
 * result. In the Node host a successful write is persisted to the real
 * filesystem, so `written` becomes `true`.
 */
export function transformBridgeResponse(response: Json): Json {
    if (typeof response !== 'object' || response === null || Array.isArray(response)) {
        return response;
    }
    const object = response as Record<string, unknown>;
    if (typeof object.written !== 'boolean') {
        return response;
    }
    const scope = globalThis as { __osbtk_io?: unknown };
    const persisted = scope.__osbtk_io != null && currentIOContext() === 'node';
    return { ...object, written: persisted };
}

const RAW_IO_OPS = new Set([
    'IO.read',
    'IO.readSync',
    'IO.readBuffer',
    'IO.readBufferSync',
    'IO.readBlob',
    'IO.readBlobSync',
    'IO.write',
    'IO.writeSync',
    'IO.writeBuffer',
    'IO.writeBufferSync',
    'IO.writeBlob',
    'IO.writeBlobSync',
    'IO.append',
    'IO.appendSync',
    'IO.appendBuffer',
    'IO.appendBufferSync',
    'IO.appendBlob',
    'IO.appendBlobSync',
    'IO.readStreamChunk',
    'IO.readStreamChunkSync',
    'IO.writeStreamChunk',
    'IO.writeStreamChunkSync',
    'IO.closeWriteStream',
    'IO.closeWriteStreamSync',
]);

function asBytes(value: unknown): Uint8Array<ArrayBuffer> | undefined {
    if (Array.isArray(value)) return Uint8Array.from(value as number[]);
    if (value instanceof Uint8Array) return Uint8Array.from(value);
    if (value instanceof ArrayBuffer) return new Uint8Array(value);
    if (ArrayBuffer.isView(value)) {
        return Uint8Array.from(
            new Uint8Array(value.buffer as ArrayBuffer, value.byteOffset, value.byteLength)
        );
    }
    return undefined;
}

/** Runs a raw JSON bridge request against the stateless WASM runtime. */
export function invoke(request: Json, onProgress?: ProgressCallback): Json {
    const fields =
        typeof request === 'object' && request !== null && !Array.isArray(request)
            ? { ...(request as Record<string, unknown>) }
            : undefined;
    const op = typeof fields?.op === 'string' ? fields.op : '';
    const embedded = fields?.onProgress;
    const progress =
        typeof onProgress === 'function'
            ? onProgress
            : typeof embedded === 'function'
              ? (embedded as ProgressCallback)
              : undefined;
    if (fields) delete fields.onProgress;
    if (fields && RAW_IO_OPS.has(op)) {
        let input = new Uint8Array();
        const content = fields.content;
        const bytes = asBytes(content);
        if (bytes !== undefined) input = bytes;
        delete fields.content;
        if (typeof fields.buffer === 'object' && fields.buffer !== null) {
            const buffer = fields.buffer as Record<string, unknown>;
            const bufferBytes = asBytes(buffer.content);
            if (bufferBytes !== undefined) input = bufferBytes;
            delete fields.buffer;
        }
        if (typeof fields.blob === 'object' && fields.blob !== null) {
            const blob = fields.blob as Record<string, unknown>;
            const blobBytes = asBytes(blob.content);
            if (blobBytes !== undefined) input = blobBytes;
            if (fields.mimeType === undefined && typeof blob.mimeType === 'string') {
                fields.mimeType = blob.mimeType;
            }
            delete fields.blob;
        }
        reportHostProgress(progress, op, 'start', 0, 1);
        const result = invokeBlob(fields, input);
        const meta =
            typeof result.meta === 'object' && result.meta !== null && !Array.isArray(result.meta)
                ? (result.meta as Record<string, unknown>)
                : {};
        reportHostProgress(progress, op, 'complete', 1, 1, undefined, true);
        if (op.includes('read') || op.includes('write') || op.includes('closeWriteStream')) {
            return { ...meta, content: Array.from(result.bytes) };
        }
        return meta;
    }
    const module = wasm() as typeof Wasm & WasmBinaryModule;
    if (typeof module.execBinary !== 'function') {
        throw new Error('The loaded WASM runtime does not expose the binary bridge transport.');
    }
    return invokeBinary(prepareBridgeRequest(withWireOpId(fields ?? request)), progress);
}

function binaryRawIoRequest(request: Json, input: Uint8Array): Json {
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

/**
 * Runs a byte-carrying IO request over the binary wire transport, returning the
 * result metadata and the payload bytes separately.
 */
export function invokeBlob(request: Json, input: Uint8Array): { meta: Json; bytes: Uint8Array } {
    const response = invokeBinary(prepareBridgeRequest(binaryRawIoRequest(request, input)));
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

/** Creates a new live WASM runtime handle. */
export function createNativeRuntime(width: number, height: number): NativeRuntimeHandle {
    const inner = new (wasm().Runtime)(width, height) as WasmRuntimeHandle;
    return {
        exec(request: Json, onProgress?: ProgressCallback): Json {
            const prepared = prepareBridgeRequest(request);
            const errors: unknown[] = [];
            let response: Json;
            if (!onProgress && typeof inner.execBinary === 'function') {
                // Binary wire: pure operations skip the runtime's JSON value tree.
                response = runtimeFrameResult(inner.execBinary(encodeWireValue(prepared)));
            } else if (onProgress && typeof inner.execWithProgress === 'function') {
                const handler = (eventJson: string): void => {
                    try {
                        onProgress(parseProgressEvent(eventJson));
                    } catch (error) {
                        errors.push(error);
                    }
                };
                response = JSON.parse(
                    inner.execWithProgress(JSON.stringify(prepared), handler)
                ) as Json;
            } else {
                response = JSON.parse(inner.exec(JSON.stringify(prepared))) as Json;
            }
            if (errors.length > 0) throw errors[0];
            return transformBridgeResponse(response);
        },
        free(): void {
            inner.free();
        },
    };
}

/**
 * Loads the native `StoryboardVideo` frame renderer for a
 * `Media.exportStoryboardVideo` request. The caller owns the frames and must
 * call `free()` when done.
 */
export function createStoryboardVideo(request: Json): StoryboardVideoFrames {
    const module = wasm();
    const inner = new module.StoryboardVideo(JSON.stringify(request));
    return {
        get frameCount(): number {
            return inner.frameCount;
        },
        get fps(): number {
            return inner.fps;
        },
        get width(): number {
            return inner.width;
        },
        get height(): number {
            return inner.height;
        },
        render(index: number): Uint8Array {
            return inner.render(index);
        },
        webSettings(): string {
            return inner.webSettings();
        },
        ffmpegArgs(): string {
            return inner.ffmpegArgs();
        },
        free(): void {
            inner.free();
        },
    };
}

/** The `ffprobe` arguments for a media path (`probeArgs` from the WASM module). */
export function mediaProbeArgs(path: string): string[] {
    return JSON.parse(wasm().probeArgs(path)) as string[];
}

/** Reads `ffprobe`'s JSON output into a `MediaInfo` (`parseProbe` from WASM). */
export function parseMediaProbe(json: string): MediaInfo {
    return JSON.parse(wasm().parseProbe(json)) as MediaInfo;
}
