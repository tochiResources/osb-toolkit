import { describe, expect, it } from 'vitest';

import { BrowserIO, browserBasename, createBrowserIO } from '../../src/browser/io.js';

describe('@tochii/osb-sdk-wasm browser IO', () => {
    it('uses the shared IO implementation with an in-memory browser host', async () => {
        const io = createBrowserIO();
        expect(io).toBeInstanceOf(BrowserIO);
        expect(await io.environment()).toBe('browser');
        const written = await io.writeText('/virtual/dir/hello.txt', 'hello');
        expect(written.content).toBe('hello');
        expect(written.filepath).toBe('hello.txt');
        expect(await io.exists('/virtual/dir/hello.txt')).toBe(true);
        expect(await io.readText('/virtual/dir/hello.txt')).toBe('hello');
        expect(await io.list('/virtual/dir')).toEqual(['hello.txt']);
        await io.copy('/virtual/dir/hello.txt', '/virtual/dir/copy.txt');
        io.renameSync('/virtual/dir/copy.txt', '/virtual/dir/renamed.txt');
        expect(await io.readText('/virtual/dir/renamed.txt')).toBe('hello');
        await io.removeDirAll('/virtual');
        expect(io.existsSync('/virtual/dir/hello.txt')).toBe(false);
        expect(browserBasename('/virtual/dir/hello.txt')).toBe('hello.txt');
        expect(io.tempDirSync()).toBe('/tmp');
    });

    it('reduces binary written paths and supports blobs, buffers and streams', async () => {
        const io = new BrowserIO();
        const result = await io.write('/virtual/assets/data.bin', Uint8Array.from([1, 2, 3]));
        expect(Array.from(result.content)).toEqual([1, 2, 3]);
        expect(result.filepath).toBe('data.bin');
        expect(Array.from(await io.read('/virtual/assets/data.bin'))).toEqual([1, 2, 3]);

        const blob = await io.readBlob('/virtual/assets/data.bin', 'application/x-test');
        expect(blob.type).toBe('application/x-test');
        expect(Array.from(new Uint8Array(await blob.arrayBuffer()))).toEqual([1, 2, 3]);

        await io.writeBlob('/virtual/assets/blob.bin', blob);
        expect(Array.from(io.readSync('/virtual/assets/blob.bin'))).toEqual([1, 2, 3]);

        const stream = await io.readStream('/virtual/assets/blob.bin');
        const reader = stream.getReader();
        const chunks: number[] = [];
        for (;;) {
            const { done, value } = await reader.read();
            if (done) break;
            chunks.push(...value);
        }
        expect(chunks).toEqual([1, 2, 3]);

        const dir = await io.createTempDir('osbtk-browser-temp-');
        try {
            expect(dir.startsWith('/tmp/')).toBe(true);
            expect(await io.exists(dir)).toBe(true);
        } finally {
            await io.removeDirAll(dir);
            await io.removeDirAll('/virtual');
        }
    });
});
