import { mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { resolveIO } from '../../src/generated/bridge';
import { IO, createClient } from '../../src/index';

const client = createClient();

describe('typed async and Sync IO', () => {
    it('reads and writes raw bytes, buffers, blobs and streams', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-io-data-'));
        const file = join(root, 'bytes.bin');
        const blobFile = join(root, 'blob.bin');
        const streamFile = join(root, 'stream.bin');
        try {
            const written = await IO.write(file, Uint8Array.from([1, 2, 3]));
            expect(Array.from(written.content)).toEqual([1, 2, 3]);
            expect(Array.from(await client.io.read(file))).toEqual([1, 2, 3]);
            expect(Array.from(client.io.readSync(file))).toEqual([1, 2, 3]);
            expect(Array.from(new Uint8Array(await client.io.readBuffer(file)))).toEqual([1, 2, 3]);
            expect(Array.from(new Uint8Array(client.io.readBufferSync(file)))).toEqual([1, 2, 3]);

            const blob = await client.io.readBlob(file, 'application/x-test');
            expect(blob.type).toBe('application/x-test');
            expect(Array.from(new Uint8Array(await blob.arrayBuffer()))).toEqual([1, 2, 3]);
            const syncBlob = client.io.readBlobSync(file);
            expect(Array.from(new Uint8Array(await syncBlob.arrayBuffer()))).toEqual([1, 2, 3]);

            await client.io.writeBlob(blobFile, new Blob([Uint8Array.from([4, 5])]));
            expect(Array.from(await client.io.read(blobFile))).toEqual([4, 5]);
            expect(() =>
                client.io.writeBlobSync(blobFile, new Blob([Uint8Array.from([1])]))
            ).toThrow(/synchronously/);

            await client.io.writeStream(
                streamFile,
                new ReadableStream<Uint8Array>({
                    start(controller) {
                        controller.enqueue(Uint8Array.from([6, 7]));
                        controller.enqueue(Uint8Array.from([8]));
                        controller.close();
                    },
                })
            );
            const reader = (await client.io.readStream(streamFile)).getReader();
            const chunks: number[] = [];
            for (;;) {
                const { done, value } = await reader.read();
                if (done) break;
                chunks.push(...value);
            }
            expect(chunks).toEqual([6, 7, 8]);
            expect(Array.from(client.io.readSync(streamFile))).toEqual([6, 7, 8]);

            await client.io.append(file, Uint8Array.from([9]));
            expect(client.io.readSync(file)).toEqual(Uint8Array.from([1, 2, 3, 9]));
            expect(client.io.existsSync(file)).toBe(true);
            expect(client.io.readStringSync(file)).toBeDefined();
        } finally {
            rmSync(root, { recursive: true, force: true });
        }
    });

    it('writes and appends arrays of byte chunks instead of treating them as numeric bytes', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-io-chunks-'));
        const syncStream = join(root, 'sync-stream.bin');
        const asyncStream = join(root, 'async-stream.bin');
        const syncWrite = join(root, 'sync-write.bin');
        const asyncWrite = join(root, 'async-write.bin');
        const chunks = () => [Uint8Array.from([97, 98]), Uint8Array.from([99, 100])];
        try {
            expect(Array.from(IO.writeStreamSync(syncStream, chunks()).content)).toEqual([
                97, 98, 99, 100,
            ]);
            expect(Array.from(IO.readSync(syncStream))).toEqual([97, 98, 99, 100]);
            expect(Array.from((await IO.writeStream(asyncStream, chunks())).content)).toEqual([
                97, 98, 99, 100,
            ]);
            expect(Array.from((await IO.read(asyncStream)) || [])).toEqual([97, 98, 99, 100]);

            IO.appendStreamSync(syncStream, chunks());
            expect(Array.from(IO.readSync(syncStream))).toEqual([97, 98, 99, 100, 97, 98, 99, 100]);
            await IO.appendStream(asyncStream, chunks());
            expect(Array.from(await IO.read(asyncStream))).toEqual([
                97, 98, 99, 100, 97, 98, 99, 100,
            ]);

            await IO.write(syncWrite, chunks());
            expect(Array.from(IO.readSync(syncWrite))).toEqual([97, 98, 99, 100]);
            await IO.append(asyncWrite, chunks());
            expect(Array.from(IO.readSync(asyncWrite))).toEqual([97, 98, 99, 100]);
            await IO.write(asyncWrite, [1, 2, 3]);
            expect(Array.from(IO.readSync(asyncWrite))).toEqual([1, 2, 3]);
        } finally {
            rmSync(root, { recursive: true, force: true });
        }
    });

    it('exposes native picker operations and reports unsupported contexts', async () => {
        const io = resolveIO();
        const options = {
            title: 'Import',
            initialDirectory: tmpdir(),
            filters: [{ name: 'Images', extensions: ['png', '.jpg'] }],
            suggestedName: 'export.osb',
        };
        expect(() => io.pickFileSync(options)).toThrow(/not available in this environment/);
        await expect(io.pickFile(options)).rejects.toThrow(/not available in this environment/);
        expect(() => io.pickFilesSync(options)).toThrow(/not available in this environment/);
        expect(() => io.pickFolderSync(options)).toThrow(/not available in this environment/);
        expect(() => io.pickFoldersSync(options)).toThrow(/not available in this environment/);
        expect(() => io.saveFileSync(options)).toThrow(/not available in this environment/);
        await expect(io.saveFile(options)).rejects.toThrow(/not available in this environment/);
        expect(typeof IO.pickFile).toBe('function');
        expect(typeof IO.pickFileSync).toBe('function');
        expect(typeof IO.pickFiles).toBe('function');
        expect(typeof IO.pickFilesSync).toBe('function');
        expect(typeof IO.pickFolder).toBe('function');
        expect(typeof IO.pickFolderSync).toBe('function');
        expect(typeof IO.pickFolders).toBe('function');
        expect(typeof IO.pickFoldersSync).toBe('function');
        expect(typeof IO.saveFile).toBe('function');
        expect(typeof IO.saveFileSync).toBe('function');
    });

    it('exposes temp-dir operations asynchronously and synchronously', async () => {
        const dir = await client.io.createTempDir('osbtk-js-temp-');
        let syncDir: string | undefined;
        try {
            expect(dir).toContain('osbtk-js-temp-');
            expect(await client.io.exists(dir)).toBe(true);
            expect(client.io.tempDirSync()).toBe(tmpdir());
            expect(client.io.tempPathSync('osbtk-js-path-')).toContain('osbtk-js-path-');
            syncDir = client.io.createTempDirSync('osbtk-js-temp-sync-');
            expect(syncDir).toContain('osbtk-js-temp-sync-');
        } finally {
            await client.io.removeDirAll(dir);
            if (syncDir !== undefined) {
                await client.io.removeDirAll(syncDir);
            }
        }
    });
});
