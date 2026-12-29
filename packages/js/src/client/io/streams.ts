import type {
    BytesWriteResult,
    IOStreamChunk,
    IOStreamSource,
    IOSyncDataSource,
} from '@tochii/osb-sdk-wasm/types';

import { syncIOExec, syncIORaw } from '../../generated/bridge';
import type { IORawBytes } from '../../types/io';
import { ioAsyncChunks, ioConcat, ioSyncChunks, ioToBytes } from './internal';

function ioOp(base: string, sync: boolean): string {
    return sync ? `${base}Sync` : base;
}

function rawMeta(value: unknown): Record<string, unknown> {
    return typeof value === 'object' && value !== null && !Array.isArray(value)
        ? (value as Record<string, unknown>)
        : {};
}

function rawWriteResult(meta: unknown, content: Uint8Array): BytesWriteResult {
    const fields = rawMeta(meta);
    return {
        content,
        filepath: typeof fields.filepath === 'string' ? fields.filepath : '',
        written: fields.written === true,
    };
}

function ioOpenReadStreamWith(sync: boolean, path: string): string {
    return (syncIOExec({ op: ioOp('IO.openReadStream', sync), path }) as { id: string }).id;
}

/** Opens a chunked read stream session synchronously and returns its id. */
export function ioOpenReadStreamSync(path: string): string {
    return ioOpenReadStreamWith(true, path);
}

/** Opens a chunked read stream session and returns its id. */
export function ioOpenReadStream(path: string): string {
    return ioOpenReadStreamWith(false, path);
}

function ioReadStreamChunkWith(sync: boolean, id: string, maxBytes?: number): IOStreamChunk {
    const result = syncIORaw(
        maxBytes === undefined
            ? { op: ioOp('IO.readStreamChunk', sync), id }
            : { op: ioOp('IO.readStreamChunk', sync), id, maxBytes }
    );
    return {
        content: result.bytes,
        done: rawMeta(result.meta).done === true,
    };
}

/** Reads a chunk from an open read stream session synchronously. */
export function ioReadStreamChunkSync(id: string, maxBytes?: number): IOStreamChunk {
    return ioReadStreamChunkWith(true, id, maxBytes);
}

/** Reads a chunk from an open read stream session. */
export function ioReadStreamChunk(id: string, maxBytes?: number): IOStreamChunk {
    return ioReadStreamChunkWith(false, id, maxBytes);
}

function ioCloseReadStreamWith(sync: boolean, id: string): void {
    syncIOExec({ op: ioOp('IO.closeReadStream', sync), id });
}

/** Closes an open read stream session synchronously. */
export function ioCloseReadStreamSync(id: string): void {
    ioCloseReadStreamWith(true, id);
}

/** Closes an open read stream session. */
export function ioCloseReadStream(id: string): void {
    ioCloseReadStreamWith(false, id);
}

function ioOpenWriteStreamWith(sync: boolean, path: string): string {
    return (syncIOExec({ op: ioOp('IO.openWriteStream', sync), path }) as { id: string }).id;
}

/** Opens a chunked write stream session synchronously and returns its id. */
export function ioOpenWriteStreamSync(path: string): string {
    return ioOpenWriteStreamWith(true, path);
}

/** Opens a chunked write stream session and returns its id. */
export function ioOpenWriteStream(path: string): string {
    return ioOpenWriteStreamWith(false, path);
}

function ioWriteStreamChunkWith(sync: boolean, id: string, chunk: Uint8Array): void {
    syncIORaw({ op: ioOp('IO.writeStreamChunk', sync), id }, chunk);
}

/** Appends a chunk to an open write stream session synchronously. */
export function ioWriteStreamChunkSync(id: string, chunk: IORawBytes): void {
    ioWriteStreamChunkWith(true, id, ioToBytes(chunk));
}

/** Appends a chunk to an open write stream session. */
export function ioWriteStreamChunk(id: string, chunk: IORawBytes): void {
    ioWriteStreamChunkWith(false, id, ioToBytes(chunk));
}

function ioCloseWriteStreamWith(sync: boolean, id: string): BytesWriteResult {
    const result = syncIORaw({ op: ioOp('IO.closeWriteStream', sync), id });
    return rawWriteResult(result.meta, result.bytes);
}

/** Closes an open write stream session synchronously. */
export function ioCloseWriteStreamSync(id: string): BytesWriteResult {
    return ioCloseWriteStreamWith(true, id);
}

/** Closes an open write stream session. */
export function ioCloseWriteStream(id: string): BytesWriteResult {
    return ioCloseWriteStreamWith(false, id);
}

function ioCancelStreamWith(sync: boolean, id: string): void {
    syncIOExec({ op: ioOp('IO.cancelStream', sync), id });
}

/** Discards an open stream session synchronously. */
export function ioCancelStreamSync(id: string): void {
    ioCancelStreamWith(true, id);
}

/** Discards an open stream session. */
export function ioCancelStream(id: string): void {
    ioCancelStreamWith(false, id);
}

function ioReadStreamWith(sync: boolean, path: string): ReadableStream<Uint8Array> {
    const handle = syncIOExec({ op: ioOp('IO.openReadStream', sync), path }) as { id: string };
    let closed = false;
    const finish = (): void => {
        if (closed) return;
        closed = true;
        syncIOExec({ op: ioOp('IO.closeReadStream', sync), id: handle.id });
    };
    return new ReadableStream<Uint8Array>({
        pull: controller => {
            try {
                const chunk = ioReadStreamChunkWith(sync, handle.id);
                if (chunk.content.length > 0) controller.enqueue(chunk.content);
                if (chunk.done) {
                    finish();
                    controller.close();
                }
            } catch (error) {
                finish();
                controller.error(error);
            }
        },
        cancel: () => {
            finish();
        },
    });
}

/** Opens a `ReadableStream` over a file's bytes synchronously. */
export function ioReadStreamSync(path: string): ReadableStream<Uint8Array> {
    return ioReadStreamWith(true, path);
}

/** Opens a `ReadableStream` over a file's bytes. */
export function ioReadStream(path: string): ReadableStream<Uint8Array> {
    return ioReadStreamWith(false, path);
}

/** Writes synchronously available stream data to a file. */
export function ioWriteStreamSync(
    path: string,
    source: IOSyncDataSource | readonly number[]
): BytesWriteResult {
    const id = ioOpenWriteStreamWith(true, path);
    try {
        for (const chunk of ioSyncChunks(source)) {
            if (chunk.length > 0) ioWriteStreamChunkWith(true, id, chunk);
        }
        return ioCloseWriteStreamWith(true, id);
    } catch (error) {
        try {
            ioCancelStreamWith(true, id);
        } catch {
            // The stream already closed before the error.
        }
        throw error;
    }
}

/** Writes a stream, blob or iterable to a file asynchronously. */
export async function ioWriteStream(
    path: string,
    source: IOStreamSource | readonly number[]
): Promise<BytesWriteResult> {
    const id = ioOpenWriteStreamWith(false, path);
    try {
        for await (const chunk of ioAsyncChunks(source)) {
            if (chunk.length > 0) ioWriteStreamChunkWith(false, id, chunk);
        }
        return ioCloseWriteStreamWith(false, id);
    } catch (error) {
        try {
            ioCancelStreamWith(false, id);
        } catch {
            // The stream already closed before the error.
        }
        throw error;
    }
}

/** Appends a stream's bytes to a file asynchronously. */
export async function ioAppendStream(path: string, source: IOStreamSource): Promise<void> {
    const chunks: Uint8Array[] = [];
    for await (const chunk of ioAsyncChunks(source)) chunks.push(chunk);
    syncIORaw({ op: 'IO.append', path }, ioConcat(chunks));
}

/** Appends a synchronous stream's bytes to a file. */
export function ioAppendStreamSync(
    path: string,
    source: IOSyncDataSource | readonly number[]
): void {
    syncIORaw({ op: 'IO.appendSync', path }, ioConcat(ioSyncChunks(source)));
}
