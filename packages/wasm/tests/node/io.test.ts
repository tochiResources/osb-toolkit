import { existsSync, mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { NodeIO, createNodeIO, installNodeIOHost } from '../../src/node/io.js';

describe('@tochii/osb-sdk-wasm node IO', () => {
    it('installs the Node host and reports the Node environment', async () => {
        expect(installNodeIOHost()).toBe('node');
        const io = createNodeIO();
        expect(io).toBeInstanceOf(NodeIO);
        expect(io.environmentSync()).toBe('node');
        expect(await io.environment()).toBe('node');
        expect(io.tempDirSync()).toBe(tmpdir());
    });

    it('round-trips files asynchronously and synchronously', async () => {
        const io = new NodeIO();
        const root = mkdtempSync(join(tmpdir(), 'osbtk-native-node-io-'));
        const file = join(root, 'a.txt');
        try {
            const written = await io.writeText(file, 'hello');
            expect(written.content).toBe('hello');
            expect(written.filepath).toBe(file);
            expect(await io.exists(file)).toBe(true);
            expect(await io.isFile(file)).toBe(true);
            expect(await io.isDir(root)).toBe(true);
            expect(await io.fileSize(file)).toBe(5);
            expect(await io.readText(file)).toBe('hello');
            expect(await io.list(root)).toEqual(['a.txt']);

            expect(io.existsSync(file)).toBe(true);
            expect(io.readTextSync(file)).toBe('hello');
            await io.copy(file, join(root, 'b.txt'));
            io.renameSync(join(root, 'b.txt'), join(root, 'c.txt'));
            expect(await io.readText(join(root, 'c.txt'))).toBe('hello');
            expect(io.existsSync(join(root, 'b.txt'))).toBe(false);
            await io.removeFile(join(root, 'c.txt'));
            expect(io.existsSync(join(root, 'c.txt'))).toBe(false);
        } finally {
            await io.removeDirAll(root);
        }
        expect(existsSync(root)).toBe(false);
    });

    it('transforms bytes into buffers, blobs and streams', async () => {
        const io = new NodeIO();
        const root = mkdtempSync(join(tmpdir(), 'osbtk-native-node-io-data-'));
        const file = join(root, 'data.bin');
        try {
            const written = io.writeBufferSync(file, new Uint8Array([1, 2, 3, 4]));
            expect(Array.from(written.content)).toEqual([1, 2, 3, 4]);
            expect(Array.from(io.readSync(file))).toEqual([1, 2, 3, 4]);
            expect(Array.from(new Uint8Array(await io.readBuffer(file)))).toEqual([1, 2, 3, 4]);

            const blob = await io.readBlob(file, 'application/x-test');
            expect(blob.type).toBe('application/x-test');
            expect(Array.from(new Uint8Array(await blob.arrayBuffer()))).toEqual([1, 2, 3, 4]);
            const blobSync = io.readBlobSync(file);
            expect(Array.from(new Uint8Array(await blobSync.arrayBuffer()))).toEqual([1, 2, 3, 4]);

            const blobFile = join(root, 'copy.bin');
            await io.writeBlob(blobFile, new Blob([Uint8Array.from([9, 8, 7])]));
            expect(Array.from(io.readSync(blobFile))).toEqual([9, 8, 7]);

            const streamFile = join(root, 'stream.bin');
            await io.writeStream(
                streamFile,
                new ReadableStream<Uint8Array>({
                    start(controller) {
                        controller.enqueue(Uint8Array.from([5, 6]));
                        controller.enqueue(Uint8Array.from([7]));
                        controller.close();
                    },
                })
            );
            const reader = (await io.readStream(streamFile)).getReader();
            const chunks: number[] = [];
            for (;;) {
                const { done, value } = await reader.read();
                if (done) break;
                chunks.push(...value);
            }
            expect(chunks).toEqual([5, 6, 7]);
            expect(() => io.writeBlobSync(blobFile, blob)).toThrow(/synchronously/);
        } finally {
            await io.removeDirAll(root);
        }
    });

    it('exposes temporary directory operations', async () => {
        const io = new NodeIO();
        const dir = await io.createTempDir('osbtk-node-temp-');
        const file = join(dir, 'tmp.txt');
        try {
            expect(io.tempDirSync()).toBe(tmpdir());
            expect(await io.exists(dir)).toBe(true);
            expect(io.tempPathSync('osbtk-node-path-')).toContain('osbtk-node-path-');
            const written = await io.writeText(file, 'tmp');
            expect(written.written).toBe(true);
            expect(io.readTextSync(file)).toBe('tmp');
        } finally {
            rmSync(dir, { recursive: true, force: true });
        }
    });
});
