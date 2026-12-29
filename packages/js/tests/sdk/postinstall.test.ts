import { spawn } from 'node:child_process';
import {
    cpSync,
    existsSync,
    mkdirSync,
    mkdtempSync,
    readFileSync,
    rmSync,
    writeFileSync,
} from 'node:fs';
import { createServer } from 'node:http';
import type { AddressInfo } from 'node:net';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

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

const version = (
    JSON.parse(readFileSync(join(packageDir, 'package.json'), 'utf8')) as { version: string }
).version;

/** Copies the postinstall script into a throwaway package under `root`. */
function fakePackage(root: string): { script: string; nativeDir: string } {
    const directory = join(root, 'packages', 'js');
    mkdirSync(join(directory, 'scripts'), { recursive: true });
    writeFileSync(join(directory, 'package.json'), JSON.stringify({ version }));
    const script = join(directory, 'scripts', 'postinstall.cjs');
    cpSync(join(packageDir, 'scripts', 'postinstall.cjs'), script);
    const nativeDir = join(directory, 'native', targetId());
    mkdirSync(nativeDir, { recursive: true });
    return { script, nativeDir };
}

function runScript(script: string, env: Record<string, string | undefined> = {}): Promise<number> {
    return new Promise((resolve, reject) => {
        const child = spawn(process.execPath, [script], {
            env: { ...process.env, OSBTK_SKIP_NATIVE_POSTINSTALL: '', ...env },
            stdio: 'ignore',
        });
        child.on('error', reject);
        child.on('exit', code => resolve(code ?? 1));
    });
}

describe('@tochii/osb-sdk-js postinstall', () => {
    it('installs nothing in a repository checkout and drops any installed copy', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-postinstall-'));
        try {
            mkdirSync(join(root, 'crates', 'osb-native'), { recursive: true });
            writeFileSync(join(root, 'crates', 'osb-native', 'Cargo.toml'), '[package]\n');
            const { script, nativeDir } = fakePackage(root);
            const stale = join(nativeDir, libraryName());
            writeFileSync(stale, 'old');

            expect(await runScript(script, { OSBTK_NATIVE_URL: '' })).toBe(0);
            expect(existsSync(stale)).toBe(false);
        } finally {
            rmSync(root, { recursive: true, force: true });
        }
    });

    it('downloads the shared osb_native release artifact outside a checkout', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-postinstall-'));
        const requested: string[] = [];
        const server = createServer((request, response) => {
            requested.push(request.url ?? '');
            response.writeHead(200);
            response.end('shared native library');
        });
        await new Promise<void>(resolve => server.listen(0, '127.0.0.1', resolve));
        try {
            const { script, nativeDir } = fakePackage(root);
            const { port } = server.address() as AddressInfo;
            const fileName = `osb_native-${version}-${targetId()}.${extension()}`;
            const url = `http://127.0.0.1:${port}/${fileName}`;

            expect(await runScript(script, { OSBTK_NATIVE_URL: url })).toBe(0);
            expect(requested).toEqual([`/${fileName}`]);
            expect(readFileSync(join(nativeDir, libraryName()), 'utf8')).toBe(
                'shared native library'
            );
            expect(readFileSync(join(nativeDir, 'artifact.txt'), 'utf8').trim()).toBe(fileName);
        } finally {
            server.close();
            rmSync(root, { recursive: true, force: true });
        }
    });
});
