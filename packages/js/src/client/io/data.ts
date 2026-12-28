import type {
    BytesWriteResult,
    IOBufferSource,
    IODataSource,
    IOStreamSource,
    IOSyncDataSource,
} from '@tochii/osb-sdk-wasm/types';

import { syncIORaw } from '../../generated/bridge';
import type { IORawBytes } from '../../types/io';
import { ioIsByteArray, ioToArrayBuffer, ioToBytes, isArrayBuffer } from './internal';
import { ioAppendStream, ioAppendStreamSync, ioWriteStream, ioWriteStreamSync } from './streams';

function ioOp(base: string, sync: boolean): string {
    return sync ? `${base}Sync` : base;
}

function rawWriteResult(meta: unknown, bytes: Uint8Array): BytesWriteResult {
    const fields =
        typeof meta === 'object' && meta !== null && !Array.isArray(meta)
            ? (meta as { filepath?: string; written?: boolean })
            : {};
    return {
        content: bytes,
        filepath: fields.filepath ?? '',
        written: fields.written ?? false,
    };
}

function rawMeta(meta: unknown): Record<string, unknown> {
    return typeof meta === 'object' && meta !== null && !Array.isArray(meta)
        ? (meta as Record<string, unknown>)
        : {};
}

function ioReadWith(sync: boolean, path: string): Uint8Array {
    return syncIORaw({ op: ioOp('IO.read', sync), path }).bytes;
}

/** Reads a file into raw bytes synchronously through the bridge. */
export function ioReadSync(path: string): Uint8Array {
    return ioReadWith(true, path);
}

/** Reads a file into raw bytes through the bridge. */
export function ioRead(path: string): Uint8Array {
    return ioReadWith(false, path);
}

function ioReadBufferWith(sync: boolean, path: string): ArrayBuffer {
    return ioToArrayBuffer(syncIORaw({ op: ioOp('IO.readBuffer', sync), path }).bytes);
}

/** Reads a file into an owned `ArrayBuffer` synchronously through the bridge. */
export function ioReadBufferSync(path: string): ArrayBuffer {
    return ioReadBufferWith(true, path);
}

/** Reads a file into an owned `ArrayBuffer` through the bridge. */
export function ioReadBuffer(path: string): ArrayBuffer {
    return ioReadBufferWith(false, path);
}

function ioReadBlobWith(sync: boolean, path: string, type?: string): Blob {
    const result = syncIORaw({ op: ioOp('IO.readBlob', sync), path });
    const mimeType = rawMeta(result.meta).mimeType;
    return new Blob([result.bytes as BlobPart], {
        type: type ?? (typeof mimeType === 'string' ? mimeType : 'application/octet-stream'),
    });
}

/** Reads a file as a `Blob` synchronously through the bridge. */
export function ioReadBlobSync(path: string, type?: string): Blob {
    return ioReadBlobWith(true, path, type);
}

/** Reads a file as a `Blob` through the bridge. */
export function ioReadBlob(path: string, type?: string): Blob {
    return ioReadBlobWith(false, path, type);
}

function ioWriteBytesWith(sync: boolean, path: string, bytes: Uint8Array): BytesWriteResult {
    const result = syncIORaw({ op: ioOp('IO.write', sync), path }, bytes);
    return rawWriteResult(result.meta, result.bytes);
}

function ioWriteBufferWith(sync: boolean, path: string, buffer: IORawBytes): BytesWriteResult {
    const result = syncIORaw({ op: ioOp('IO.writeBuffer', sync), path }, ioToBytes(buffer));
    return rawWriteResult(result.meta, result.bytes);
}

/** Writes an `ArrayBuffer` or bytes to a file synchronously. */
export function ioWriteBufferSync(path: string, buffer: IORawBytes): BytesWriteResult {
    return ioWriteBufferWith(true, path, buffer);
}

/** Writes an `ArrayBuffer` or bytes to a file. */
export function ioWriteBuffer(path: string, buffer: IORawBytes): BytesWriteResult {
    return ioWriteBufferWith(false, path, buffer);
}

function ioIsDataBytes(data: unknown): data is IORawBytes {
    return ioIsByteArray(data) || isArrayBuffer(data) || ArrayBuffer.isView(data);
}

function ioWriteDataWith(sync: boolean, path: string, data: string | IORawBytes): BytesWriteResult {
    if (typeof data === 'string') {
        return ioWriteBytesWith(sync, path, new TextEncoder().encode(data));
    }
    return ioWriteBytesWith(sync, path, ioToBytes(data));
}

/** Writes synchronously available data to a file. */
export function ioWriteSync(
    path: string,
    data: IOSyncDataSource | readonly number[]
): BytesWriteResult {
    if (typeof data === 'string' || ioIsDataBytes(data)) {
        return ioWriteDataWith(true, path, data);
    }
    return ioWriteStreamSync(path, data);
}

/** Writes a stream, blob, iterable or buffer to a file asynchronously. */
export async function ioWrite(
    path: string,
    data: IODataSource | readonly number[]
): Promise<BytesWriteResult> {
    if (typeof data === 'string' || ioIsDataBytes(data)) {
        return ioWriteDataWith(false, path, data);
    }
    return ioWriteStream(path, data as IOStreamSource);
}

/** Writes a `Blob` to a file asynchronously. */
export async function ioWriteBlob(path: string, blob: Blob): Promise<BytesWriteResult> {
    const bytes = new Uint8Array(await blob.arrayBuffer());
    const result = syncIORaw(
        {
            op: 'IO.writeBlob',
            path,
            mimeType: blob.type || 'application/octet-stream',
        },
        bytes
    );
    return rawWriteResult(result.meta, result.bytes);
}

function ioAppendBytesWith(sync: boolean, path: string, bytes: Uint8Array): void {
    syncIORaw({ op: ioOp('IO.append', sync), path }, bytes);
}

function ioAppendBufferWith(sync: boolean, path: string, buffer: IORawBytes): void {
    syncIORaw({ op: ioOp('IO.appendBuffer', sync), path }, ioToBytes(buffer));
}

/** Appends an `ArrayBuffer` or bytes to a file synchronously. */
export function ioAppendBufferSync(path: string, buffer: IORawBytes): void {
    ioAppendBufferWith(true, path, buffer);
}

/** Appends an `ArrayBuffer` or bytes to a file. */
export function ioAppendBuffer(path: string, buffer: IORawBytes): void {
    ioAppendBufferWith(false, path, buffer);
}

/** Appends synchronously available data to a file. */
export function ioAppendSync(path: string, data: IOSyncDataSource | readonly number[]): void {
    if (typeof data === 'string') {
        ioAppendBytesWith(true, path, new TextEncoder().encode(data));
        return;
    }
    if (ioIsDataBytes(data)) {
        ioAppendBytesWith(true, path, ioToBytes(data));
        return;
    }
    ioAppendStreamSync(path, data);
}

/** Appends data or a stream to a file asynchronously. */
export async function ioAppend(
    path: string,
    data: IODataSource | readonly number[]
): Promise<void> {
    if (typeof data === 'string') {
        ioAppendBytesWith(false, path, new TextEncoder().encode(data));
        return;
    }
    if (ioIsDataBytes(data)) {
        ioAppendBytesWith(false, path, ioToBytes(data));
        return;
    }
    await ioAppendStream(path, data as IOStreamSource);
}

/** Appends a `Blob` to a file asynchronously. */
export async function ioAppendBlob(path: string, blob: Blob): Promise<void> {
    const bytes = new Uint8Array(await blob.arrayBuffer());
    syncIORaw(
        {
            op: 'IO.appendBlob',
            path,
            mimeType: blob.type || 'application/octet-stream',
        },
        bytes
    );
}

/** Throws because Blob contents cannot be read synchronously. */
export function ioWriteBlobSync(_path: string, _blob: Blob): BytesWriteResult {
    throw new TypeError(
        'writeBlobSync cannot read Blob contents synchronously; use writeBlob() or writeSync() with bytes'
    );
}

/** Throws because Blob contents cannot be read synchronously. */
export function ioAppendBlobSync(_path: string, _blob: Blob): void {
    throw new TypeError(
        'appendBlobSync cannot read Blob contents synchronously; use appendBlob() or appendSync() with bytes'
    );
}
