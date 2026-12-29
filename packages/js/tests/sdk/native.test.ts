import { execFileSync } from 'node:child_process';
import { cpSync, existsSync, mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { fileURLToPath, pathToFileURL } from 'node:url';

import { describe, expect, it } from 'vitest';

import { resolveFilesystem, resolveIO } from '../../src/generated/bridge';
import {
    createClient,
    createStoryboard,
    Engine,
    Generator,
    IO,
    OsbOrigin,
} from '../../src/native/index';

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

function libraryName(): string {
    if (process.platform === 'win32') return 'osb_native.dll';
    return `libosb_native.${process.platform === 'darwin' ? 'dylib' : 'so'}`;
}

function stagePackage(name: string): { staging: string; packageJson: string } {
    const staging = mkdtempSync(join(packageDir, name));
    cpSync(join(packageDir, 'dist'), join(staging, 'dist'), { recursive: true });
    cpSync(join(packageDir, 'package.json'), join(staging, 'package.json'));
    return { staging, packageJson: join(staging, 'package.json') };
}

async function runStagedImport(staging: string, scriptBody: string): Promise<unknown> {
    const nativeUrl = pathToFileURL(join(staging, 'dist', 'native.js')).href;
    const env = { ...process.env };
    delete env.OSBTK_NATIVE_PATH;
    delete env.OSBTK_NATIVE_LIB;
    const script = `
    const nativeUrl = ${JSON.stringify(nativeUrl)};
    ${scriptBody}
  `;
    const output = execFileSync(process.execPath, ['--input-type=module', '--eval', script], {
        cwd: packageDir,
        env,
        encoding: 'utf8',
    });
    return JSON.parse(output) as unknown;
}

describe('@tochii/osb-sdk-js/native', () => {
    it('uses the native FFI bridge with the native filesystem by default', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-native-entry-'));
        const file = join(root, 'native.txt').replaceAll('\\', '/');
        try {
            expect(await IO.environment()).toBe('native');
            expect(resolveIO().environmentSync()).toBe('native');

            const written = await IO.writeString(file, 'through native ffi');
            expect(written.written).toBe(true);
            expect(existsSync(file)).toBe(true);
            expect(IO.readStringSync(file)).toBe('through native ffi');

            const created = createClient();
            expect(created.version()).toBe(await Engine.version());
        } finally {
            rmSync(root, { recursive: true, force: true });
            resolveFilesystem('native');
        }
    });

    it('forwards progress callbacks through the native FFI bridge', async () => {
        const events: { operation: string; phase: string; done: boolean; fraction?: number }[] = [];
        const text = await IO.exportOsb({
            text: '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,1000,1,1\n',
            onProgress: event => events.push(event),
        });
        expect(text).toContain('Sprite,Foreground');
        expect(events[0]).toMatchObject({ operation: 'IO.exportOsb', phase: 'start', done: false });
        expect(events.some(event => event.fraction !== undefined && event.phase === 'export')).toBe(
            true
        );
        expect(events.at(-1)).toMatchObject({ operation: 'IO.exportOsb', done: true });
    });

    it('runs storyboard runtime clients through the native runtime handle', async () => {
        const generator = new Generator();
        try {
            const layer = await generator.getLayer('Foreground');
            const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
            await sprite.fade(0, 1000, 0, 1);
            expect((await sprite.stateAt(500)).opacity).toBeCloseTo(0.5, 6);
        } finally {
            generator.dispose();
        }
    });

    it('throws when the native library is unavailable', { timeout: 20_000 }, async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-native-missing-'));
        const { staging } = stagePackage('.native-missing-');
        const nativeUrl = pathToFileURL(join(staging, 'dist', 'native.js')).href;
        try {
            const result = await runStagedImport(
                staging,
                `
          // Ignore this checkout's cargo build so the library is truly missing.
          globalThis.__osbtk_native_checkout = false;
          let error;
          try {
            await import(${JSON.stringify(nativeUrl)});
          } catch (caught) {
            error = caught;
          }
          console.log(JSON.stringify({
            code: error && error.code,
            message: error && error.message,
          }));
        `
            );
            expect(result).toEqual({
                code: 'OSBTK_NATIVE_ADDON_UNAVAILABLE',
                message: expect.stringMatching(/postinstall[\s\S]*OSBTK_NATIVE_PATH/),
            });
        } finally {
            rmSync(staging, { recursive: true, force: true });
            rmSync(root, { recursive: true, force: true });
        }
    });

    it(
        'preserves the loader error for a corrupt installed native library',
        { timeout: 20_000 },
        async () => {
            const { staging } = stagePackage('.native-corrupt-');
            const nativeDir = join(staging, 'native', targetId());
            const libraryPath = join(nativeDir, libraryName());
            try {
                cpSync(join(packageDir, 'package.json'), join(staging, 'package.json'));
                await import('node:fs').then(fs => {
                    fs.mkdirSync(nativeDir, { recursive: true });
                    fs.writeFileSync(libraryPath, 'not a shared library');
                });
                const result = (await runStagedImport(
                    staging,
                    `
          let error;
          try {
            await import(nativeUrl);
          } catch (caught) {
            error = caught;
          }
          console.log(JSON.stringify({
            code: error && error.code,
            message: error && error.message,
            path: error && error.path,
            causeCode: error && error.cause && error.cause.code,
            causeMessage: error && error.cause && error.cause.message,
          }));
        `
                )) as Record<string, unknown>;
                expect(result.code).toBe('OSBTK_NATIVE_ADDON_LOAD_FAILED');
                expect(result.path).toBe(libraryPath);
                expect(result.message).toContain(libraryPath);
                expect(result.causeCode).toBe('ERR_DLOPEN_FAILED');
                expect(result.message).toContain(String(result.causeMessage));
            } finally {
                rmSync(staging, { recursive: true, force: true });
            }
        }
    );

    it('does not fall back to browser or memory hosts', async () => {
        expect(await IO.environment()).toBe('native');
        expect(() => resolveFilesystem('memory')).toThrow(/No browser IO host is installed/);
        expect(() => createClient(undefined, 'browser')).toThrow(/No browser IO host is installed/);
        expect(() => createStoryboard({ filesystem: 'memory' }, () => 'unreachable')).toThrow(
            /No browser IO host is installed/
        );
        expect(await IO.environment()).toBe('native');
    });
});
