import { syncIOExec } from '../../generated/bridge';
import type {
  BytesWriteResult,
  IOBufferSource,
  IODataSource,
  IOStreamSource,
  IOSyncDataSource,
} from '@tochii/osb-sdk-wasm/types';
import type { IORawBytes } from '../../types/io';
import {
  ioToArrayBuffer,
  ioToBytes,
  ioWriteResult,
  isArrayBuffer,
} from './internal';
import { ioAppendStream, ioAppendStreamSync, ioWriteStream, ioWriteStreamSync } from './streams';

function ioOp(base: string, sync: boolean): string {
  return sync ? `${base}Sync` : base;
}

function ioReadWith(sync: boolean, path: string): Uint8Array {
  const result = syncIOExec({ op: ioOp('IO.read', sync), path }) as { content: number[] };
  return Uint8Array.from(result.content);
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
  const result = syncIOExec({ op: ioOp('IO.readBuffer', sync), path }) as { content: number[] };
  return ioToArrayBuffer(Uint8Array.from(result.content));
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
  const result = syncIOExec({ op: ioOp('IO.readBlob', sync), path }) as {
    content: number[];
    mimeType?: string;
  };
  return new Blob([new Uint8Array(result.content)], {
    type: type ?? result.mimeType ?? 'application/octet-stream',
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
  return ioWriteResult(
    syncIOExec({ op: ioOp('IO.write', sync), path, content: Array.from(bytes) })
  );
}

function ioWriteBufferWith(sync: boolean, path: string, buffer: IORawBytes): BytesWriteResult {
  return ioWriteResult(
    syncIOExec({
      op: ioOp('IO.writeBuffer', sync),
      path,
      buffer: { content: Array.from(ioToBytes(buffer)) },
    })
  );
}

/** Writes an `ArrayBuffer` or bytes to a file synchronously. */
export function ioWriteBufferSync(path: string, buffer: IORawBytes): BytesWriteResult {
  return ioWriteBufferWith(true, path, buffer);
}

/** Writes an `ArrayBuffer` or bytes to a file. */
export function ioWriteBuffer(path: string, buffer: IORawBytes): BytesWriteResult {
  return ioWriteBufferWith(false, path, buffer);
}

function ioWriteDataWith(
  sync: boolean,
  path: string,
  data: IOSyncDataSource | readonly number[]
): BytesWriteResult {
  if (typeof data === 'string') {
    return ioWriteBytesWith(sync, path, new TextEncoder().encode(data));
  }
  if (Array.isArray(data) || isArrayBuffer(data) || ArrayBuffer.isView(data)) {
    return ioWriteBytesWith(sync, path, ioToBytes(data as IORawBytes));
  }
  if (sync) return ioWriteStreamSync(path, data);
  return ioWriteBufferWrite(path, data);
}

function ioWriteBufferWrite(
  path: string,
  data: IOSyncDataSource | readonly number[]
): BytesWriteResult {
  return ioWriteStreamSync(path, data);
}

/** Writes synchronously available data to a file. */
export function ioWriteSync(
  path: string,
  data: IOSyncDataSource | readonly number[]
): BytesWriteResult {
  return ioWriteDataWith(true, path, data);
}

/** Writes a stream, blob, iterable or buffer to a file asynchronously. */
export async function ioWrite(
  path: string,
  data: IODataSource | readonly number[]
): Promise<BytesWriteResult> {
  if (
    typeof data === 'string' ||
    Array.isArray(data) ||
    isArrayBuffer(data) ||
    ArrayBuffer.isView(data)
  ) {
    return ioWriteDataWith(false, path, data as IOSyncDataSource | readonly number[]);
  }
  return ioWriteStream(path, data as IOStreamSource);
}

/** Writes a `Blob` to a file asynchronously. */
export async function ioWriteBlob(path: string, blob: Blob): Promise<BytesWriteResult> {
  const bytes = new Uint8Array(await blob.arrayBuffer());
  return ioWriteResult(
    syncIOExec({
      op: 'IO.writeBlob',
      path,
      blob: {
        content: Array.from(bytes),
        mimeType: blob.type || 'application/octet-stream',
      },
    })
  );
}

function ioAppendBytesWith(sync: boolean, path: string, bytes: Uint8Array): void {
  syncIOExec({ op: ioOp('IO.append', sync), path, content: Array.from(bytes) });
}

function ioAppendBufferWith(sync: boolean, path: string, buffer: IORawBytes): void {
  syncIOExec({
    op: ioOp('IO.appendBuffer', sync),
    path,
    buffer: { content: Array.from(ioToBytes(buffer)) },
  });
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
  if (Array.isArray(data) || isArrayBuffer(data) || ArrayBuffer.isView(data)) {
    ioAppendBytesWith(true, path, ioToBytes(data as IORawBytes));
    return;
  }
  ioAppendStreamSync(path, data);
}

/** Appends data or a stream to a file asynchronously. */
export async function ioAppend(path: string, data: IODataSource | readonly number[]): Promise<void> {
  if (typeof data === 'string') {
    ioAppendBytesWith(false, path, new TextEncoder().encode(data));
    return;
  }
  if (Array.isArray(data) || isArrayBuffer(data) || ArrayBuffer.isView(data)) {
    ioAppendBytesWith(false, path, ioToBytes(data as IORawBytes));
    return;
  }
  await ioAppendStream(path, data as IOStreamSource);
}

/** Appends a `Blob` to a file asynchronously. */
export async function ioAppendBlob(path: string, blob: Blob): Promise<void> {
  const bytes = new Uint8Array(await blob.arrayBuffer());
  syncIOExec({
    op: 'IO.appendBlob',
    path,
    blob: {
      content: Array.from(bytes),
      mimeType: blob.type || 'application/octet-stream',
    },
  });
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
