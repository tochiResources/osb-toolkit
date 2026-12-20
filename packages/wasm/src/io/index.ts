import { Stateless } from '../runtime/stateless/index.js';
import type {
  BytesWriteResult,
  IO,
  IOBufferSource,
  IODataSource,
  IOEntry,
  IOFileHost,
  IOStat,
  IOStreamChunk,
  IOStreamSource,
  IOSyncDataSource,
  TextWriteResult,
} from '../types/index.js';
import {
  stringValue,
  isArrayBuffer,
  toUint8Array,
  toArrayBuffer,
  toBytesResult,
  toTextResult,
  mimeTypeForPath,
  isAsyncOnlySource,
  concatChunks,
  syncChunks,
  asyncChunks,
} from './helpers.js';

/**
 * Shared stateless IO implementation over the generated WASM bridge API.
 * Subclasses only install their context-specific host in the constructor.
 *
 * Every operation is async by default; the `*Sync` variants call the same
 * synchronous WASM bridge directly and convert its byte payloads into the
 * operation's data type without waiting on an event loop.
 */
export abstract class StatelessIO implements IO {
  protected constructor() {
    this.installHost();
  }

  /** Installs this IO context's host into `globalThis.__osbtk_io`. */
  protected abstract installHost(): void;

  async environment(): Promise<string> {
    return this.environmentSync();
  }

  environmentSync(): string {
    return stringValue(Stateless.IO.environmentSync());
  }

  async installGlobalHost(): Promise<string> {
    return this.installGlobalHostSync();
  }

  installGlobalHostSync(): string {
    return stringValue(Stateless.IO.installGlobalHostSync());
  }

  async read(path: string): Promise<Uint8Array> {
    return this.readSync(path);
  }

  readSync(path: string): Uint8Array {
    const result = Stateless.IO.readSync({ path }) as { content: number[] };
    return Uint8Array.from(result.content);
  }

  async readBuffer(path: string): Promise<ArrayBuffer> {
    return this.readBufferSync(path);
  }

  readBufferSync(path: string): ArrayBuffer {
    const result = Stateless.IO.readBufferSync({ path }) as { content: number[] };
    return toArrayBuffer(Uint8Array.from(result.content));
  }

  async readBlob(path: string, type?: string): Promise<Blob> {
    return this.readBlobSync(path, type);
  }

  readBlobSync(path: string, type?: string): Blob {
    const result = Stateless.IO.readBlobSync({ path }) as {
      content: number[];
      mimeType?: string;
    };
    return new Blob([Uint8Array.from(result.content)], {
      type: type ?? result.mimeType ?? mimeTypeForPath(path),
    });
  }

  async readText(path: string): Promise<string> {
    return this.readTextSync(path);
  }

  readTextSync(path: string): string {
    return stringValue(Stateless.IO.readStringSync({ path }));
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
      cancel: () => {
        finish();
      },
    });
  }

  async write(path: string, data: IODataSource): Promise<BytesWriteResult> {
    if (
      typeof data === 'string' ||
      isArrayBuffer(data) ||
      ArrayBuffer.isView(data)
    ) {
      return this.writeSync(path, data as IOSyncDataSource);
    }
    return this.writeStream(path, data as IOStreamSource);
  }

  writeSync(path: string, data: IOSyncDataSource): BytesWriteResult {
    if (typeof data === 'string') {
      return this.writeBufferSync(path, new TextEncoder().encode(data));
    }
    if (isArrayBuffer(data) || ArrayBuffer.isView(data)) {
      return this.writeBufferSync(path, data as IOBufferSource);
    }
    return this.writeStreamSync(path, data);
  }

  async writeBuffer(path: string, buffer: IOBufferSource): Promise<BytesWriteResult> {
    return this.writeBufferSync(path, buffer);
  }

  writeBufferSync(path: string, buffer: IOBufferSource): BytesWriteResult {
    const result = Stateless.IO.writeBufferSync({
      path,
      buffer: { content: Array.from(toUint8Array(buffer)) },
    });
    return toBytesResult(result);
  }

  async writeBlob(path: string, blob: Blob): Promise<BytesWriteResult> {
    const bytes = new Uint8Array(await blob.arrayBuffer());
    const result = Stateless.IO.writeBlob({
      path,
      blob: { content: Array.from(bytes), mimeType: blob.type || mimeTypeForPath(path) },
    });
    return toBytesResult(result);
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
    return toTextResult(Stateless.IO.writeStringSync({ path, content: contents }));
  }

  async writeStream(path: string, source: IOStreamSource): Promise<BytesWriteResult> {
    const id = this.openWriteStreamSync(path);
    try {
      for await (const chunk of asyncChunks(source)) {
        if (chunk.length > 0) this.writeStreamChunkSync(id, chunk);
      }
      return this.closeWriteStreamSync(id);
    } catch (error) {
      try {
        this.cancelStreamSync(id);
      } catch {
        // The stream already closed before the error.
      }
      throw error;
    }
  }

  writeStreamSync(path: string, source: IOSyncDataSource): BytesWriteResult {
    const chunks = syncChunks(source);
    const id = this.openWriteStreamSync(path);
    try {
      for (const chunk of chunks) {
        if (chunk.length > 0) this.writeStreamChunkSync(id, chunk);
      }
      return this.closeWriteStreamSync(id);
    } catch (error) {
      try {
        this.cancelStreamSync(id);
      } catch {
        // The stream already closed before the error.
      }
      throw error;
    }
  }

  async exists(path: string): Promise<boolean> {
    return this.existsSync(path);
  }

  existsSync(path: string): boolean {
    return (Stateless.IO.existsSync({ path }) as { value: boolean }).value;
  }

  async isFile(path: string): Promise<boolean> {
    return this.isFileSync(path);
  }

  isFileSync(path: string): boolean {
    return (Stateless.IO.isFileSync({ path }) as { value: boolean }).value;
  }

  async isDir(path: string): Promise<boolean> {
    return this.isDirSync(path);
  }

  isDirSync(path: string): boolean {
    return (Stateless.IO.isDirSync({ path }) as { value: boolean }).value;
  }

  async fileSize(path: string): Promise<number> {
    return this.fileSizeSync(path);
  }

  fileSizeSync(path: string): number {
    return (Stateless.IO.fileSizeSync({ path }) as { value: number }).value;
  }

  async list(path: string): Promise<string[]> {
    return this.listSync(path);
  }

  listSync(path: string): string[] {
    return (Stateless.IO.listSync({ path }) as { entries: string[] }).entries;
  }

  async createDirAll(path: string): Promise<void> {
    this.createDirAllSync(path);
  }

  createDirAllSync(path: string): void {
    Stateless.IO.createDirAllSync({ path });
  }

  async copy(from: string, to: string): Promise<void> {
    this.copySync(from, to);
  }

  copySync(from: string, to: string): void {
    Stateless.IO.copySync({ from, to });
  }

  async rename(from: string, to: string): Promise<void> {
    this.renameSync(from, to);
  }

  renameSync(from: string, to: string): void {
    Stateless.IO.renameSync({ from, to });
  }

  async removeFile(path: string): Promise<void> {
    this.removeFileSync(path);
  }

  removeFileSync(path: string): void {
    Stateless.IO.removeFileSync({ path });
  }

  async removeDirAll(path: string): Promise<void> {
    this.removeDirAllSync(path);
  }

  removeDirAllSync(path: string): void {
    Stateless.IO.removeDirAllSync({ path });
  }

  async stat(path: string): Promise<IOStat> {
    return this.statSync(path);
  }

  statSync(path: string): IOStat {
    return Stateless.IO.statSync({ path }) as unknown as IOStat;
  }

  async modifiedTime(path: string): Promise<number> {
    return this.modifiedTimeSync(path);
  }

  modifiedTimeSync(path: string): number {
    return (Stateless.IO.modifiedTimeSync({ path }) as { value: number }).value;
  }

  async setModifiedTime(path: string, modifiedMs?: number): Promise<void> {
    this.setModifiedTimeSync(path, modifiedMs);
  }

  setModifiedTimeSync(path: string, modifiedMs?: number): void {
    Stateless.IO.setModifiedTimeSync(modifiedMs === undefined ? { path } : { path, modifiedMs });
  }

  async touch(path: string): Promise<void> {
    this.touchSync(path);
  }

  touchSync(path: string): void {
    Stateless.IO.touchSync({ path });
  }

  async listEntries(path: string, recursive = false): Promise<IOEntry[]> {
    return this.listEntriesSync(path, recursive);
  }

  listEntriesSync(path: string, recursive = false): IOEntry[] {
    return (Stateless.IO.listEntriesSync({ path, recursive }) as unknown as { entries: IOEntry[] })
      .entries;
  }

  async append(path: string, data: IODataSource): Promise<void> {
    const chunks: Uint8Array[] = [];
    if (
      typeof data === 'string' ||
      isArrayBuffer(data) ||
      ArrayBuffer.isView(data)
    ) {
      this.appendSync(path, data as IOSyncDataSource);
      return;
    }
    for await (const chunk of asyncChunks(data as IOStreamSource)) chunks.push(chunk);
    this.appendBufferSync(path, concatChunks(chunks));
  }

  appendSync(path: string, data: IOSyncDataSource): void {
    if (typeof data === 'string') {
      this.appendTextSync(path, data);
      return;
    }
    if (isArrayBuffer(data) || ArrayBuffer.isView(data)) {
      this.appendBufferSync(path, data as IOBufferSource);
      return;
    }
    this.appendStreamSync(path, data);
  }

  async appendBuffer(path: string, buffer: IOBufferSource): Promise<void> {
    this.appendBufferSync(path, buffer);
  }

  appendBufferSync(path: string, buffer: IOBufferSource): void {
    Stateless.IO.appendBufferSync({
      path,
      buffer: { content: Array.from(toUint8Array(buffer)) },
    });
  }

  async appendBlob(path: string, blob: Blob): Promise<void> {
    const bytes = new Uint8Array(await blob.arrayBuffer());
    Stateless.IO.appendBlob({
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
    Stateless.IO.appendStringSync({ path, content: contents });
  }

  async appendStream(path: string, source: IOStreamSource): Promise<void> {
    const chunks: Uint8Array[] = [];
    for await (const chunk of asyncChunks(source)) chunks.push(chunk);
    this.appendBufferSync(path, concatChunks(chunks));
  }

  appendStreamSync(path: string, source: IOSyncDataSource): void {
    const chunks = syncChunks(source);
    this.appendBufferSync(path, concatChunks(chunks));
  }

  async removeDir(path: string): Promise<void> {
    this.removeDirSync(path);
  }

  removeDirSync(path: string): void {
    Stateless.IO.removeDirSync({ path });
  }

  async absolute(path: string): Promise<string> {
    return this.absoluteSync(path);
  }

  absoluteSync(path: string): string {
    return stringValue(Stateless.IO.absoluteSync({ path }));
  }

  async openReadStream(path: string): Promise<string> {
    return this.openReadStreamSync(path);
  }

  openReadStreamSync(path: string): string {
    const result = Stateless.IO.openReadStreamSync({ path }) as { id: string };
    return result.id;
  }

  async readStreamChunk(id: string, maxBytes?: number): Promise<IOStreamChunk> {
    return this.readStreamChunkSync(id, maxBytes);
  }

  readStreamChunkSync(id: string, maxBytes?: number): IOStreamChunk {
    const result = Stateless.IO.readStreamChunkSync(
      maxBytes === undefined ? { id } : { id, maxBytes }
    ) as { content: number[]; done: boolean };
    return { content: Uint8Array.from(result.content), done: result.done };
  }

  async closeReadStream(id: string): Promise<void> {
    this.closeReadStreamSync(id);
  }

  closeReadStreamSync(id: string): void {
    Stateless.IO.closeReadStreamSync({ id });
  }

  async openWriteStream(path: string): Promise<string> {
    return this.openWriteStreamSync(path);
  }

  openWriteStreamSync(path: string): string {
    const result = Stateless.IO.openWriteStreamSync({ path }) as { id: string };
    return result.id;
  }

  async writeStreamChunk(id: string, chunk: IOBufferSource): Promise<void> {
    this.writeStreamChunkSync(id, chunk);
  }

  writeStreamChunkSync(id: string, chunk: IOBufferSource): void {
    Stateless.IO.writeStreamChunkSync({
      id,
      content: Array.from(toUint8Array(chunk)),
    });
  }

  async closeWriteStream(id: string): Promise<BytesWriteResult> {
    return this.closeWriteStreamSync(id);
  }

  closeWriteStreamSync(id: string): BytesWriteResult {
    return toBytesResult(Stateless.IO.closeWriteStreamSync({ id }));
  }

  async cancelStream(id: string): Promise<void> {
    this.cancelStreamSync(id);
  }

  cancelStreamSync(id: string): void {
    Stateless.IO.cancelStreamSync({ id });
  }

  async tempDir(): Promise<string> {
    return this.tempDirSync();
  }

  tempDirSync(): string {
    return stringValue(Stateless.IO.tempDirSync());
  }

  async tempPath(prefix?: string): Promise<string> {
    return this.tempPathSync(prefix);
  }

  tempPathSync(prefix?: string): string {
    return stringValue(Stateless.IO.tempPathSync(prefix === undefined ? {} : { prefix }));
  }

  async createTempDir(prefix?: string): Promise<string> {
    return this.createTempDirSync(prefix);
  }

  createTempDirSync(prefix?: string): string {
    return stringValue(Stateless.IO.createTempDirSync(prefix === undefined ? {} : { prefix }));
  }
}

/** Installs a host object into the well-known global bridge slot. */
export function setGlobalIOHost(host: IOFileHost, environment?: 'node' | 'browser'): void {
  const scope = globalThis as Record<string, unknown>;
  scope.__osbtk_io = host;
  if (environment) {
    scope.__osbtk_io_environment = environment;
  }
}
