import type {
  BytesWriteResult,
  IO,
  IOBufferSource,
  IODataSource,
  IOEntry,
  IOStat,
  IOStreamChunk,
  IOStreamSource,
  IOSyncDataSource,
  TextWriteResult,
} from '@tochii/osb-sdk-wasm/types';

import { syncIOExec } from '../generated/bridge';

function exec<T>(op: string, request: Record<string, unknown> = {}): T {
  return syncIOExec({ ...request, op }) as T;
}

function isArrayBuffer(value: unknown): value is ArrayBuffer {
  return Object.prototype.toString.call(value) === '[object ArrayBuffer]';
}

function toUint8Array(value: IOBufferSource): Uint8Array {
  if (isArrayBuffer(value)) return new Uint8Array(value);
  const view = value as ArrayBufferView;
  return new Uint8Array(view.buffer as ArrayBuffer, view.byteOffset, view.byteLength);
}

function toArrayBuffer(bytes: Uint8Array): ArrayBuffer {
  return bytes.buffer.slice(bytes.byteOffset, bytes.byteOffset + bytes.byteLength) as ArrayBuffer;
}

function toBytesResult(value: unknown): BytesWriteResult {
  const result = value as { content: number[]; filepath: string; written?: boolean };
  return {
    content: Uint8Array.from(result.content),
    filepath: result.filepath,
    written: result.written ?? false,
  };
}

function toTextResult(value: unknown): TextWriteResult {
  const result = value as { content: string; filepath: string; written?: boolean };
  return {
    content: result.content,
    filepath: result.filepath,
    written: result.written ?? false,
  };
}

function mimeTypeForPath(path: string): string {
  const dot = path.lastIndexOf('.');
  const extension = dot < 0 ? '' : path.slice(dot + 1).toLowerCase();
  const types: Record<string, string> = {
    png: 'image/png',
    jpg: 'image/jpeg',
    jpeg: 'image/jpeg',
    gif: 'image/gif',
    webp: 'image/webp',
    bmp: 'image/bmp',
    svg: 'image/svg+xml',
    ico: 'image/x-icon',
    tif: 'image/tiff',
    tiff: 'image/tiff',
    mp3: 'audio/mpeg',
    wav: 'audio/wav',
    ogg: 'audio/ogg',
    flac: 'audio/flac',
    m4a: 'audio/mp4',
    mp4: 'video/mp4',
    webm: 'video/webm',
    mov: 'video/quicktime',
    mkv: 'video/x-matroska',
    avi: 'video/x-msvideo',
    osu: 'text/plain',
    osb: 'text/plain',
    txt: 'text/plain',
    md: 'text/plain',
    json: 'application/json',
    csv: 'text/csv',
    zip: 'application/zip',
    osz: 'application/zip',
    pdf: 'application/pdf',
  };
  return types[extension] ?? 'application/octet-stream';
}

const encoder = new TextEncoder();

function syncChunks(source: IOSyncDataSource): Uint8Array[] {
  if (typeof source === 'string') return [encoder.encode(source)];
  if (isArrayBuffer(source) || ArrayBuffer.isView(source)) {
    return [toUint8Array(source as IOBufferSource)];
  }
  const chunks: Uint8Array[] = [];
  for (const chunk of source as Iterable<IOBufferSource>) {
    chunks.push(toUint8Array(chunk));
  }
  return chunks;
}

async function asyncChunks(source: IOStreamSource): Promise<Uint8Array[]> {
  if (typeof (source as Blob).stream === 'function') {
    const bytes = new Uint8Array(await (source as Blob).arrayBuffer());
    return [bytes];
  }
  if (typeof (source as ReadableStream<Uint8Array>).getReader === 'function') {
    const reader = (source as ReadableStream<Uint8Array>).getReader();
    const chunks: Uint8Array[] = [];
    for (;;) {
      const { done, value } = await reader.read();
      if (done) break;
      if (value) chunks.push(value);
    }
    return chunks;
  }
  if (typeof (source as AsyncIterable<IOBufferSource>)[Symbol.asyncIterator] === 'function') {
    const chunks: Uint8Array[] = [];
    for await (const chunk of source as AsyncIterable<IOBufferSource>) {
      chunks.push(toUint8Array(chunk));
    }
    return chunks;
  }
  return syncChunks(source as IOSyncDataSource);
}

function concat(chunks: Uint8Array[]): Uint8Array {
  if (chunks.length === 1) return chunks[0]!;
  let length = 0;
  for (const chunk of chunks) length += chunk.length;
  const output = new Uint8Array(length);
  let offset = 0;
  for (const chunk of chunks) {
    output.set(chunk, offset);
    offset += chunk.length;
  }
  return output;
}

/**
 * The native-filesystem IO implementation of `/native`: every operation is a
 * direct Node-API call into the Rust SDK, without a JS filesystem host or the
 * WASM memory bridge.
 */
export class NativeIO implements IO {
  async environment(): Promise<string> {
    return this.environmentSync();
  }

  environmentSync(): string {
    return (exec<{ value: string }>('IO.environmentSync') ?? { value: 'native' }).value;
  }

  async installGlobalHost(): Promise<string> {
    return this.installGlobalHostSync();
  }

  installGlobalHostSync(): string {
    return exec<{ value: string }>('IO.installGlobalHostSync').value;
  }

  async read(path: string): Promise<Uint8Array> {
    return this.readSync(path);
  }

  readSync(path: string): Uint8Array {
    return Uint8Array.from(exec<{ content: number[] }>('IO.readSync', { path }).content);
  }

  async readBuffer(path: string): Promise<ArrayBuffer> {
    return this.readBufferSync(path);
  }

  readBufferSync(path: string): ArrayBuffer {
    return toArrayBuffer(
      Uint8Array.from(exec<{ content: number[] }>('IO.readBufferSync', { path }).content)
    );
  }

  async readBlob(path: string, type?: string): Promise<Blob> {
    return this.readBlobSync(path, type);
  }

  readBlobSync(path: string, type?: string): Blob {
    const result = exec<{ content: number[]; mimeType?: string }>('IO.readBlobSync', { path });
    return new Blob([Uint8Array.from(result.content)], {
      type: type ?? result.mimeType ?? mimeTypeForPath(path),
    });
  }

  async readText(path: string): Promise<string> {
    return this.readTextSync(path);
  }

  readTextSync(path: string): string {
    return exec<{ value: string }>('IO.readStringSync', { path }).value;
  }

  async readStream(path: string): Promise<ReadableStream<Uint8Array>> {
    return this.readStreamSync(path);
  }

  readStreamSync(path: string): ReadableStream<Uint8Array> {
    const id = this.openReadStreamSync(path);
    let closed = false;
    const finish = (): void => {
      if (closed) return;
      closed = true;
      this.closeReadStreamSync(id);
    };
    return new ReadableStream<Uint8Array>({
      pull: controller => {
        try {
          const chunk = this.readStreamChunkSync(id);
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
      cancel: () => finish(),
    });
  }

  async write(path: string, data: IODataSource): Promise<BytesWriteResult> {
    if (typeof data === 'string' || isArrayBuffer(data) || ArrayBuffer.isView(data)) {
      return this.writeSync(path, data as IOSyncDataSource);
    }
    return this.writeStream(path, data as IOStreamSource);
  }

  writeSync(path: string, data: IOSyncDataSource): BytesWriteResult {
    if (typeof data === 'string') return this.writeBufferSync(path, encoder.encode(data));
    if (isArrayBuffer(data) || ArrayBuffer.isView(data)) {
      return this.writeBufferSync(path, data as IOBufferSource);
    }
    return this.writeStreamSync(path, data);
  }

  async writeBuffer(path: string, buffer: IOBufferSource): Promise<BytesWriteResult> {
    return this.writeBufferSync(path, buffer);
  }

  writeBufferSync(path: string, buffer: IOBufferSource): BytesWriteResult {
    return toBytesResult(
      exec('IO.writeBufferSync', {
        path,
        buffer: { content: Array.from(toUint8Array(buffer)) },
      })
    );
  }

  async writeBlob(path: string, blob: Blob): Promise<BytesWriteResult> {
    const bytes = new Uint8Array(await blob.arrayBuffer());
    return toBytesResult(
      exec('IO.writeBlob', {
        path,
        blob: { content: Array.from(bytes), mimeType: blob.type || mimeTypeForPath(path) },
      })
    );
  }

  writeBlobSync(_path: string, _blob: Blob): BytesWriteResult {
    throw new TypeError(
      'writeBlobSync cannot read Blob contents synchronously; use writeBlob() or writeSync() with bytes'
    );
  }

  async writeText(path: string, contents: string): Promise<TextWriteResult> {
    return this.writeTextSync(path, contents);
  }

  writeTextSync(path: string, contents: string): TextWriteResult {
    return toTextResult(exec('IO.writeStringSync', { path, content: contents }));
  }

  async writeStream(path: string, source: IOStreamSource): Promise<BytesWriteResult> {
    const id = this.openWriteStreamSync(path);
    try {
      for (const chunk of await asyncChunks(source)) {
        if (chunk.length > 0) this.writeStreamChunkSync(id, chunk);
      }
      return this.closeWriteStreamSync(id);
    } catch (error) {
      try {
        this.cancelStreamSync(id);
      } catch {
        // Already closed.
      }
      throw error;
    }
  }

  writeStreamSync(path: string, source: IOSyncDataSource): BytesWriteResult {
    const id = this.openWriteStreamSync(path);
    try {
      for (const chunk of syncChunks(source)) {
        if (chunk.length > 0) this.writeStreamChunkSync(id, chunk);
      }
      return this.closeWriteStreamSync(id);
    } catch (error) {
      try {
        this.cancelStreamSync(id);
      } catch {
        // Already closed.
      }
      throw error;
    }
  }

  async exists(path: string): Promise<boolean> {
    return this.existsSync(path);
  }

  existsSync(path: string): boolean {
    return exec<{ value: boolean }>('IO.existsSync', { path }).value;
  }

  async isFile(path: string): Promise<boolean> {
    return this.isFileSync(path);
  }

  isFileSync(path: string): boolean {
    return exec<{ value: boolean }>('IO.isFileSync', { path }).value;
  }

  async isDir(path: string): Promise<boolean> {
    return this.isDirSync(path);
  }

  isDirSync(path: string): boolean {
    return exec<{ value: boolean }>('IO.isDirSync', { path }).value;
  }

  async fileSize(path: string): Promise<number> {
    return this.fileSizeSync(path);
  }

  fileSizeSync(path: string): number {
    return exec<{ value: number }>('IO.fileSizeSync', { path }).value;
  }

  async list(path: string): Promise<string[]> {
    return this.listSync(path);
  }

  listSync(path: string): string[] {
    return exec<{ entries: string[] }>('IO.listSync', { path }).entries;
  }

  async createDirAll(path: string): Promise<void> {
    this.createDirAllSync(path);
  }

  createDirAllSync(path: string): void {
    exec('IO.createDirAllSync', { path });
  }

  async copy(from: string, to: string): Promise<void> {
    this.copySync(from, to);
  }

  copySync(from: string, to: string): void {
    exec('IO.copySync', { from, to });
  }

  async rename(from: string, to: string): Promise<void> {
    this.renameSync(from, to);
  }

  renameSync(from: string, to: string): void {
    exec('IO.renameSync', { from, to });
  }

  async removeFile(path: string): Promise<void> {
    this.removeFileSync(path);
  }

  removeFileSync(path: string): void {
    exec('IO.removeFileSync', { path });
  }

  async removeDirAll(path: string): Promise<void> {
    this.removeDirAllSync(path);
  }

  removeDirAllSync(path: string): void {
    exec('IO.removeDirAllSync', { path });
  }

  async stat(path: string): Promise<IOStat> {
    return this.statSync(path);
  }

  statSync(path: string): IOStat {
    return exec<IOStat>('IO.statSync', { path });
  }

  async modifiedTime(path: string): Promise<number> {
    return this.modifiedTimeSync(path);
  }

  modifiedTimeSync(path: string): number {
    return exec<{ value: number }>('IO.modifiedTimeSync', { path }).value;
  }

  async setModifiedTime(path: string, modifiedMs?: number): Promise<void> {
    this.setModifiedTimeSync(path, modifiedMs);
  }

  setModifiedTimeSync(path: string, modifiedMs?: number): void {
    exec('IO.setModifiedTimeSync', modifiedMs === undefined ? { path } : { path, modifiedMs });
  }

  async touch(path: string): Promise<void> {
    this.touchSync(path);
  }

  touchSync(path: string): void {
    exec('IO.touchSync', { path });
  }

  async listEntries(path: string, recursive = false): Promise<IOEntry[]> {
    return this.listEntriesSync(path, recursive);
  }

  listEntriesSync(path: string, recursive = false): IOEntry[] {
    return exec<{ entries: IOEntry[] }>('IO.listEntriesSync', { path, recursive }).entries;
  }

  async append(path: string, data: IODataSource): Promise<void> {
    await this.appendStream(path, data as IOStreamSource);
  }

  appendSync(path: string, data: IOSyncDataSource): void {
    if (typeof data === 'string') {
      exec('IO.appendStringSync', { path, content: data });
      return;
    }
    if (isArrayBuffer(data) || ArrayBuffer.isView(data)) {
      exec('IO.appendBufferSync', {
        path,
        buffer: { content: Array.from(toUint8Array(data as IOBufferSource)) },
      });
      return;
    }
    exec('IO.appendBufferSync', {
      path,
      buffer: { content: Array.from(concat(syncChunks(data))) },
    });
  }

  async appendBuffer(path: string, buffer: IOBufferSource): Promise<void> {
    this.appendBufferSync(path, buffer);
  }

  appendBufferSync(path: string, buffer: IOBufferSource): void {
    exec('IO.appendBufferSync', {
      path,
      buffer: { content: Array.from(toUint8Array(buffer)) },
    });
  }

  async appendBlob(path: string, blob: Blob): Promise<void> {
    const bytes = new Uint8Array(await blob.arrayBuffer());
    exec('IO.appendBlob', {
      path,
      blob: { content: Array.from(bytes), mimeType: blob.type || mimeTypeForPath(path) },
    });
  }

  appendBlobSync(_path: string, _blob: Blob): void {
    throw new TypeError(
      'appendBlobSync cannot read Blob contents synchronously; use appendBlob() or appendSync() with bytes'
    );
  }

  async appendText(path: string, contents: string): Promise<void> {
    this.appendTextSync(path, contents);
  }

  appendTextSync(path: string, contents: string): void {
    exec('IO.appendStringSync', { path, content: contents });
  }

  async appendStream(path: string, source: IOStreamSource): Promise<void> {
    const bytes = concat(await asyncChunks(source));
    exec('IO.appendBufferSync', { path, buffer: { content: Array.from(bytes) } });
  }

  appendStreamSync(path: string, source: IOSyncDataSource): void {
    exec('IO.appendBufferSync', {
      path,
      buffer: { content: Array.from(concat(syncChunks(source))) },
    });
  }

  async removeDir(path: string): Promise<void> {
    this.removeDirSync(path);
  }

  removeDirSync(path: string): void {
    exec('IO.removeDirSync', { path });
  }

  async absolute(path: string): Promise<string> {
    return this.absoluteSync(path);
  }

  absoluteSync(path: string): string {
    return exec<{ value: string }>('IO.absoluteSync', { path }).value;
  }

  async openReadStream(path: string): Promise<string> {
    return this.openReadStreamSync(path);
  }

  openReadStreamSync(path: string): string {
    return exec<{ id: string }>('IO.openReadStreamSync', { path }).id;
  }

  async readStreamChunk(id: string, maxBytes?: number): Promise<IOStreamChunk> {
    return this.readStreamChunkSync(id, maxBytes);
  }

  readStreamChunkSync(id: string, maxBytes?: number): IOStreamChunk {
    const result = exec<{ content: number[]; done: boolean }>(
      'IO.readStreamChunkSync',
      maxBytes === undefined ? { id } : { id, maxBytes }
    );
    return { content: Uint8Array.from(result.content), done: result.done };
  }

  async closeReadStream(id: string): Promise<void> {
    this.closeReadStreamSync(id);
  }

  closeReadStreamSync(id: string): void {
    exec('IO.closeReadStreamSync', { id });
  }

  async openWriteStream(path: string): Promise<string> {
    return this.openWriteStreamSync(path);
  }

  openWriteStreamSync(path: string): string {
    return exec<{ id: string }>('IO.openWriteStreamSync', { path }).id;
  }

  async writeStreamChunk(id: string, chunk: IOBufferSource): Promise<void> {
    this.writeStreamChunkSync(id, chunk);
  }

  writeStreamChunkSync(id: string, chunk: IOBufferSource): void {
    exec('IO.writeStreamChunkSync', {
      id,
      content: Array.from(toUint8Array(chunk)),
    });
  }

  async closeWriteStream(id: string): Promise<BytesWriteResult> {
    return this.closeWriteStreamSync(id);
  }

  closeWriteStreamSync(id: string): BytesWriteResult {
    return toBytesResult(exec('IO.closeWriteStreamSync', { id }));
  }

  async cancelStream(id: string): Promise<void> {
    this.cancelStreamSync(id);
  }

  cancelStreamSync(id: string): void {
    exec('IO.cancelStreamSync', { id });
  }

  async tempDir(): Promise<string> {
    return this.tempDirSync();
  }

  tempDirSync(): string {
    return exec<{ value: string }>('IO.tempDirSync').value;
  }

  async tempPath(prefix?: string): Promise<string> {
    return this.tempPathSync(prefix);
  }

  tempPathSync(prefix?: string): string {
    return exec<{ value: string }>(
      'IO.tempPathSync',
      prefix === undefined ? {} : { prefix }
    ).value;
  }

  async createTempDir(prefix?: string): Promise<string> {
    return this.createTempDirSync(prefix);
  }

  createTempDirSync(prefix?: string): string {
    return exec<{ value: string }>(
      'IO.createTempDirSync',
      prefix === undefined ? {} : { prefix }
    ).value;
  }
}

/** Builds the native FFI IO host for `/native`. */
export function createNativeIO(): IO {
  return new NativeIO();
}
