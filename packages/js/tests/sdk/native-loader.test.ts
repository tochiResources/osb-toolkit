import { existsSync, mkdtempSync, rmSync, statSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join, relative, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

import { afterEach, describe, expect, it } from 'vitest';

import { nativeAddon, requireNativeAddon, resetNativeAddonProbe } from '../../src/native';

const packageDir = fileURLToPath(new URL('../..', import.meta.url));

function targetId(): string {
    const os =
        process.platform === 'win32'
            ? 'windows'
            : process.platform === 'darwin'
              ? 'macos'
              : 'linux';
    const arch =
        process.arch === 'x64'
            ? 'x64'
            : process.arch === 'ia32'
              ? 'x86'
              : process.arch === 'arm64'
                ? 'arm64'
                : 'arm';
    return `${os}-${arch}`;
}

function extension(): string {
    return process.platform === 'win32' ? 'dll' : process.platform === 'darwin' ? 'dylib' : 'so';
}

function libraryName(): string {
    return process.platform === 'win32' ? 'osb_native.dll' : `libosb_native.${extension()}`;
}

const repoRoot = resolve(packageDir, '..', '..');
const installedLibrary = join(packageDir, 'native', targetId(), libraryName());
/** The shared library the loader picks in this checkout: the newest cargo build. */
const builtLibrary = ['release', 'debug']
    .map(profile => join(repoRoot, 'target', profile, libraryName()))
    .filter(path => existsSync(path))
    .sort((a, b) => statSync(b).mtimeMs - statSync(a).mtimeMs)[0]!;
const temporary: string[] = [];

function tempFile(name: string, contents?: string): string {
    const directory = mkdtempSync(join(tmpdir(), 'osbtk-native-loader-'));
    temporary.push(directory);
    const file = join(directory, name);
    if (contents !== undefined) writeFileSync(file, contents);
    return file;
}

function withEnvironment(values: Record<string, string | undefined>, run: () => void): void {
    const merged: Record<string, string | undefined> = {
        OSBTK_NATIVE_PATH: undefined,
        OSBTK_NATIVE_LIB: undefined,
        ...values,
    };
    const saved = new Map<string, string | undefined>();
    for (const [key, value] of Object.entries(merged)) {
        saved.set(key, process.env[key]);
        if (value === undefined) delete process.env[key];
        else process.env[key] = value;
    }
    const globals = globalThis as { __osbtk_native?: unknown; __osbtk_native_path?: string };
    const savedNative = globals.__osbtk_native;
    const savedNativePath = globals.__osbtk_native_path;
    delete globals.__osbtk_native;
    delete globals.__osbtk_native_path;
    resetNativeAddonProbe();
    try {
        run();
    } finally {
        for (const [key, value] of saved) {
            if (value === undefined) delete process.env[key];
            else process.env[key] = value;
        }
        if (savedNative === undefined) delete globals.__osbtk_native;
        else globals.__osbtk_native = savedNative;
        if (savedNativePath === undefined) delete globals.__osbtk_native_path;
        else globals.__osbtk_native_path = savedNativePath;
        resetNativeAddonProbe();
    }
}

afterEach(() => {
    for (const directory of temporary.splice(0)) {
        rmSync(directory, { recursive: true, force: true });
    }
});

describe('native library loader', () => {
    it('loads the cargo-built shared osb_native library in a checkout through process.dlopen', () => {
        // A checkout installs no package copy; the loader uses `target/` directly.
        expect(existsSync(installedLibrary)).toBe(false);
        expect(builtLibrary).toBeDefined();
        const original = process.dlopen;
        let calls = 0;
        let loadedPath: string | undefined;
        process.dlopen = ((module: object, filename: string) => {
            calls += 1;
            loadedPath = filename;
            return original.call(process, module, filename);
        }) as typeof process.dlopen;
        try {
            resetNativeAddonProbe();
            const addon = nativeAddon();
            expect(addon?.version()).toMatch(/^\d+\.\d+\.\d+/);
            expect(calls).toBe(1);
            expect(loadedPath).toBe(builtLibrary);
        } finally {
            process.dlopen = original;
            resetNativeAddonProbe();
        }
    });

    it('resolves explicit relative OSBTK_NATIVE_PATH and OSBTK_NATIVE_LIB from the working directory', () => {
        withEnvironment({}, () => {
            const relativePath = relative(process.cwd(), builtLibrary);
            process.env.OSBTK_NATIVE_PATH = relativePath;
            const addon = requireNativeAddon();
            expect(addon.version()).toMatch(/^\d+\.\d+\.\d+/);
        });
        withEnvironment({}, () => {
            process.env.OSBTK_NATIVE_LIB = relative(process.cwd(), builtLibrary);
            expect(requireNativeAddon().version()).toMatch(/^\d+\.\d+\.\d+/);
        });
    });

    it('prefers __osbtk_native_path over environment overrides', () => {
        withEnvironment({}, () => {
            const globals = globalThis as { __osbtk_native_path?: string };
            globals.__osbtk_native_path = builtLibrary;
            process.env.OSBTK_NATIVE_PATH = join(tmpdir(), 'missing-native-library');
            expect(requireNativeAddon().version()).toMatch(/^\d+\.\d+\.\d+/);
        });
    });

    it('throws the real loader error for a missing explicit library and does not cache failures', () => {
        withEnvironment({}, () => {
            const missing = resolve(tmpdir(), 'osbtk-missing-native-library', libraryName());
            process.env.OSBTK_NATIVE_PATH = missing;
            let caught: unknown;
            try {
                requireNativeAddon();
            } catch (error) {
                caught = error;
            }
            expect(caught).toBeInstanceOf(Error);
            const error = caught as Error & { code?: string; path?: string; cause?: Error };
            expect(error.code).toBe('OSBTK_NATIVE_ADDON_LOAD_FAILED');
            expect(error.path).toBe(missing);
            expect(error.message).toContain(missing);
            expect(error.message).toContain(error.cause?.message ?? 'missing-cause');
            expect(error.cause).toBeInstanceOf(Error);
            expect((error.cause as { code?: string }).code).toBe('ERR_DLOPEN_FAILED');

            process.env.OSBTK_NATIVE_PATH = builtLibrary;
            expect(requireNativeAddon().version()).toMatch(/^\d+\.\d+\.\d+/);
        });
    });

    it('throws the real loader error for a corrupt explicit library', () => {
        withEnvironment({}, () => {
            const corrupt = tempFile(libraryName(), 'not a native library');
            process.env.OSBTK_NATIVE_PATH = corrupt;
            let caught: unknown;
            try {
                requireNativeAddon();
            } catch (error) {
                caught = error;
            }
            const error = caught as Error & { code?: string; path?: string; cause?: Error };
            expect(error.code).toBe('OSBTK_NATIVE_ADDON_LOAD_FAILED');
            expect(error.path).toBe(corrupt);
            expect(error.message).toContain(corrupt);
            expect(error.cause).toBeInstanceOf(Error);
            expect((error.cause as { code?: string }).code).toBe('ERR_DLOPEN_FAILED');
            expect(error.message).toContain(error.cause?.message ?? 'missing-cause');
        });
    });

    it('rejects an invalid preloaded addon instead of silently ignoring it', () => {
        resetNativeAddonProbe();
        const globals = globalThis as { __osbtk_native?: unknown };
        globals.__osbtk_native = { version: () => 'fake' };
        try {
            let caught: unknown;
            try {
                requireNativeAddon();
            } catch (error) {
                caught = error;
            }
            const error = caught as Error & { code?: string };
            expect(error.code).toBe('OSBTK_NATIVE_ADDON_INVALID');
            expect(error.message).toContain('globalThis.__osbtk_native');
            expect(error.message).toContain('execBinary');
            expect(error.message).toContain('createRuntime');
            expect(error.message).toContain('runtimeExec');
            expect(error.message).toContain('runtimeExecBinary');
            expect(error.message).toContain('runtimeFree');
        } finally {
            delete globals.__osbtk_native;
            resetNativeAddonProbe();
        }
    });

    it('accepts a complete preloaded addon even when explicit paths fail', () => {
        withEnvironment({}, () => {
            const fake = {
                version: () => 'preloaded',
                execBinary: () => new Uint8Array(),
                createRuntime: () => ({}),
                runtimeExec: () => '{}',
                runtimeExecBinary: () => new Uint8Array(),
                runtimeFree: () => {},
            };
            (globalThis as { __osbtk_native?: unknown }).__osbtk_native = fake;
            process.env.OSBTK_NATIVE_PATH = join(tmpdir(), 'missing-native-library');
            expect(nativeAddon()).toBe(fake);
        });
    });
});
