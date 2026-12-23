import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { IOAPI } from '../../../../api/io/IOAPI';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { ExportOsuResult } from '../../../../models/api/io/ExportOsuResult';
import type { IoListEntriesResult } from '../../../../models/api/io/IoListEntriesResult';
import type { IoListResult } from '../../../../models/api/io/IoListResult';
import type { IoPickResult } from '../../../../models/api/io/IoPickResult';
import type { IoPickerFilter } from '../../../../models/io/IoPickerFilter';
import type { IoStat } from '../../../../models/io/IoStat';
import type { IoWriteTextResult } from '../../../../models/api/io/IoWriteTextResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OszManifest } from '../../../../models/beatmap/OszManifest';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { ExportOsbOptions, ExportOsuOptions, ExportStoryboardOptions, InjectOsuEventsOptions, IoCreateTempDirOptions, IoListEntriesOptions, IoPickerOptions, IoSetModifiedOptions, IoTempPathOptions, IoTransferOptions, IoWriteTextOptions, OszExportOptions, OszImportOptions, PathOptions } from '../../../options';
import { isExportOsbOptions, isExportOsuOptions, isExportStoryboardOptions, isInjectOsuEventsOptions, isIoCreateTempDirOptions, isIoListEntriesOptions, isIoPickerOptions, isIoSetModifiedOptions, isIoTempPathOptions, isIoTransferOptions, isIoWriteTextOptions, isOszExportOptions, isOszImportOptions, isPathOptions } from '../../../options';
import { syncIOExec } from '../../../../bridge';
import { ioAppend, ioAppendBlob, ioAppendBlobSync, ioAppendBuffer, ioAppendBufferSync, ioAppendStream, ioAppendStreamSync, ioAppendSync, ioCancelStream, ioCancelStreamSync, ioCloseReadStream, ioCloseReadStreamSync, ioCloseWriteStream, ioCloseWriteStreamSync, ioOpenReadStream, ioOpenReadStreamSync, ioOpenWriteStream, ioOpenWriteStreamSync, ioRead, ioReadBlob, ioReadBlobSync, ioReadBuffer, ioReadBufferSync, ioReadStream, ioReadStreamChunk, ioReadStreamChunkSync, ioReadStreamSync, ioReadSync, ioWrite, ioWriteBlob, ioWriteBlobSync, ioWriteBuffer, ioWriteBufferSync, ioWriteStream, ioWriteStreamChunk, ioWriteStreamChunkSync, ioWriteStreamSync, ioWriteSync } from '../../../../../client/io';
import type { BytesWriteResult, IOBufferSource, IODataSource, IOStreamChunk, IOStreamSource, IOSyncDataSource } from '@tochii/osb-sdk-wasm/types';

/**
 * The stateless osbClient `IO` base client.
 */
export abstract class IO {
    /** The stateless native bridge configuration resolved by the `IO` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `IO` must be bound to a stateless native bridge.');
    }

    /** The generated `IO` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `IO` must be bound to a stateless native bridge.');
    }

    /**
     * Append bytes, text or a stream/blob to a file, creating it when missing.
     */
    static async append(path: string, content: IODataSource | readonly number[]): Promise<void>;
    /**
     * Append bytes, text or a stream/blob to a file, creating it when missing.
     */
    static async append(options: { path: string; content: IODataSource | readonly number[] }): Promise<void>;
    /**
     * Append bytes, text or a stream/blob to a file, creating it when missing.
     */
    static async append(...args: unknown[]): Promise<void> {
        const options: { path: string; content: IODataSource | readonly number[] } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'content' in args[0]
            ? (args[0] as { path: string; content: IODataSource | readonly number[] })
            : args.length === 2
            ? ({ path: args[0] as string, content: args[1] as IODataSource | readonly number[] })
            : (() => {
                  throw new TypeError(`append: unsupported arguments`);
              })();
        return ioAppend(options.path, options.content);
    }

    /**
     * Append a `Blob` to a file.
     */
    static async appendBlob(path: string, blob: Blob): Promise<void>;
    /**
     * Append a `Blob` to a file.
     */
    static async appendBlob(options: { path: string; blob: Blob }): Promise<void>;
    /**
     * Append a `Blob` to a file.
     */
    static async appendBlob(...args: unknown[]): Promise<void> {
        const options: { path: string; blob: Blob } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'blob' in args[0]
            ? (args[0] as { path: string; blob: Blob })
            : args.length === 2
            ? ({ path: args[0] as string, blob: args[1] as Blob })
            : (() => {
                  throw new TypeError(`appendBlob: unsupported arguments`);
              })();
        return ioAppendBlob(options.path, options.blob);
    }

    /**
     * Append a `Blob` to a file.
     */
    static appendBlobSync(path: string, blob: Blob): void;
    /**
     * Append a `Blob` to a file.
     */
    static appendBlobSync(options: { path: string; blob: Blob }): void;
    /**
     * Append a `Blob` to a file.
     */
    static appendBlobSync(...args: unknown[]): void {
        const options: { path: string; blob: Blob } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'blob' in args[0]
            ? (args[0] as { path: string; blob: Blob })
            : args.length === 2
            ? ({ path: args[0] as string, blob: args[1] as Blob })
            : (() => {
                  throw new TypeError(`appendBlobSync: unsupported arguments`);
              })();
        return ioAppendBlobSync(options.path, options.blob);
    }

    /**
     * Append an `ArrayBuffer` or view to a file, creating it when missing.
     */
    static async appendBuffer(path: string, buffer: IOBufferSource | readonly number[]): Promise<void>;
    /**
     * Append an `ArrayBuffer` or view to a file, creating it when missing.
     */
    static async appendBuffer(options: { path: string; buffer: IOBufferSource | readonly number[] }): Promise<void>;
    /**
     * Append an `ArrayBuffer` or view to a file, creating it when missing.
     */
    static async appendBuffer(...args: unknown[]): Promise<void> {
        const options: { path: string; buffer: IOBufferSource | readonly number[] } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'buffer' in args[0]
            ? (args[0] as { path: string; buffer: IOBufferSource | readonly number[] })
            : args.length === 2
            ? ({ path: args[0] as string, buffer: args[1] as IOBufferSource | readonly number[] })
            : (() => {
                  throw new TypeError(`appendBuffer: unsupported arguments`);
              })();
        return ioAppendBuffer(options.path, options.buffer);
    }

    /**
     * Append an `ArrayBuffer` or view to a file, creating it when missing.
     */
    static appendBufferSync(path: string, buffer: IOBufferSource | readonly number[]): void;
    /**
     * Append an `ArrayBuffer` or view to a file, creating it when missing.
     */
    static appendBufferSync(options: { path: string; buffer: IOBufferSource | readonly number[] }): void;
    /**
     * Append an `ArrayBuffer` or view to a file, creating it when missing.
     */
    static appendBufferSync(...args: unknown[]): void {
        const options: { path: string; buffer: IOBufferSource | readonly number[] } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'buffer' in args[0]
            ? (args[0] as { path: string; buffer: IOBufferSource | readonly number[] })
            : args.length === 2
            ? ({ path: args[0] as string, buffer: args[1] as IOBufferSource | readonly number[] })
            : (() => {
                  throw new TypeError(`appendBufferSync: unsupported arguments`);
              })();
        return ioAppendBufferSync(options.path, options.buffer);
    }

    /**
     * Append bytes, text or a stream/blob to a file, creating it when missing.
     */
    static appendSync(path: string, content: IOSyncDataSource | readonly number[]): void;
    /**
     * Append bytes, text or a stream/blob to a file, creating it when missing.
     */
    static appendSync(options: { path: string; content: IOSyncDataSource | readonly number[] }): void;
    /**
     * Append bytes, text or a stream/blob to a file, creating it when missing.
     */
    static appendSync(...args: unknown[]): void {
        const options: { path: string; content: IOSyncDataSource | readonly number[] } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'content' in args[0]
            ? (args[0] as { path: string; content: IOSyncDataSource | readonly number[] })
            : args.length === 2
            ? ({ path: args[0] as string, content: args[1] as IOSyncDataSource | readonly number[] })
            : (() => {
                  throw new TypeError(`appendSync: unsupported arguments`);
              })();
        return ioAppendSync(options.path, options.content);
    }

    /**
     * Close and discard any open stream session.
     */
    static async cancelStream(id: string): Promise<void>;
    /**
     * Close and discard any open stream session.
     */
    static async cancelStream(options: { id: string }): Promise<void>;
    /**
     * Close and discard any open stream session.
     */
    static async cancelStream(...args: unknown[]): Promise<void> {
        const options: { id: string } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string })
            : args.length === 1
            ? ({ id: args[0] as string })
            : (() => {
                  throw new TypeError(`cancelStream: unsupported arguments`);
              })();
        return ioCancelStream(options.id);
    }

    /**
     * Close and discard any open stream session.
     */
    static cancelStreamSync(id: string): void;
    /**
     * Close and discard any open stream session.
     */
    static cancelStreamSync(options: { id: string }): void;
    /**
     * Close and discard any open stream session.
     */
    static cancelStreamSync(...args: unknown[]): void {
        const options: { id: string } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string })
            : args.length === 1
            ? ({ id: args[0] as string })
            : (() => {
                  throw new TypeError(`cancelStreamSync: unsupported arguments`);
              })();
        return ioCancelStreamSync(options.id);
    }

    /**
     * Close an open read stream session.
     */
    static async closeReadStream(id: string): Promise<void>;
    /**
     * Close an open read stream session.
     */
    static async closeReadStream(options: { id: string }): Promise<void>;
    /**
     * Close an open read stream session.
     */
    static async closeReadStream(...args: unknown[]): Promise<void> {
        const options: { id: string } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string })
            : args.length === 1
            ? ({ id: args[0] as string })
            : (() => {
                  throw new TypeError(`closeReadStream: unsupported arguments`);
              })();
        return ioCloseReadStream(options.id);
    }

    /**
     * Close an open read stream session.
     */
    static closeReadStreamSync(id: string): void;
    /**
     * Close an open read stream session.
     */
    static closeReadStreamSync(options: { id: string }): void;
    /**
     * Close an open read stream session.
     */
    static closeReadStreamSync(...args: unknown[]): void {
        const options: { id: string } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string })
            : args.length === 1
            ? ({ id: args[0] as string })
            : (() => {
                  throw new TypeError(`closeReadStreamSync: unsupported arguments`);
              })();
        return ioCloseReadStreamSync(options.id);
    }

    /**
     * Close an open write stream session and return the persisted write result.
     */
    static async closeWriteStream(id: string): Promise<BytesWriteResult>;
    /**
     * Close an open write stream session and return the persisted write result.
     */
    static async closeWriteStream(options: { id: string }): Promise<BytesWriteResult>;
    /**
     * Close an open write stream session and return the persisted write result.
     */
    static async closeWriteStream(...args: unknown[]): Promise<BytesWriteResult> {
        const options: { id: string } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string })
            : args.length === 1
            ? ({ id: args[0] as string })
            : (() => {
                  throw new TypeError(`closeWriteStream: unsupported arguments`);
              })();
        return ioCloseWriteStream(options.id);
    }

    /**
     * Close an open write stream session and return the persisted write result.
     */
    static closeWriteStreamSync(id: string): BytesWriteResult;
    /**
     * Close an open write stream session and return the persisted write result.
     */
    static closeWriteStreamSync(options: { id: string }): BytesWriteResult;
    /**
     * Close an open write stream session and return the persisted write result.
     */
    static closeWriteStreamSync(...args: unknown[]): BytesWriteResult {
        const options: { id: string } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string })
            : args.length === 1
            ? ({ id: args[0] as string })
            : (() => {
                  throw new TypeError(`closeWriteStreamSync: unsupported arguments`);
              })();
        return ioCloseWriteStreamSync(options.id);
    }

    /**
     * Open a chunked read stream session and return its id.
     */
    static async openReadStream(path: string): Promise<string>;
    /**
     * Open a chunked read stream session and return its id.
     */
    static async openReadStream(options: PathOptions): Promise<string>;
    /**
     * Open a chunked read stream session and return its id.
     */
    static async openReadStream(...args: unknown[]): Promise<string> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`openReadStream: unsupported arguments`);
              })();
        return ioOpenReadStream(options.path);
    }

    /**
     * Open a chunked read stream session and return its id.
     */
    static openReadStreamSync(path: string): string;
    /**
     * Open a chunked read stream session and return its id.
     */
    static openReadStreamSync(options: PathOptions): string;
    /**
     * Open a chunked read stream session and return its id.
     */
    static openReadStreamSync(...args: unknown[]): string {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`openReadStreamSync: unsupported arguments`);
              })();
        return ioOpenReadStreamSync(options.path);
    }

    /**
     * Open a chunked write stream session and return its id.
     */
    static async openWriteStream(path: string): Promise<string>;
    /**
     * Open a chunked write stream session and return its id.
     */
    static async openWriteStream(options: PathOptions): Promise<string>;
    /**
     * Open a chunked write stream session and return its id.
     */
    static async openWriteStream(...args: unknown[]): Promise<string> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`openWriteStream: unsupported arguments`);
              })();
        return ioOpenWriteStream(options.path);
    }

    /**
     * Open a chunked write stream session and return its id.
     */
    static openWriteStreamSync(path: string): string;
    /**
     * Open a chunked write stream session and return its id.
     */
    static openWriteStreamSync(options: PathOptions): string;
    /**
     * Open a chunked write stream session and return its id.
     */
    static openWriteStreamSync(...args: unknown[]): string {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`openWriteStreamSync: unsupported arguments`);
              })();
        return ioOpenWriteStreamSync(options.path);
    }

    /**
     * Read a file into raw bytes.
     */
    static async read(path: string): Promise<Uint8Array>;
    /**
     * Read a file into raw bytes.
     */
    static async read(options: PathOptions): Promise<Uint8Array>;
    /**
     * Read a file into raw bytes.
     */
    static async read(...args: unknown[]): Promise<Uint8Array> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`read: unsupported arguments`);
              })();
        return ioRead(options.path);
    }

    /**
     * Read a file as a `Blob`, inferring its media type from its extension.
     */
    static async readBlob(path: string, type?: string): Promise<Blob>;
    /**
     * Read a file as a `Blob`, inferring its media type from its extension.
     */
    static async readBlob(options: PathOptions, type?: string): Promise<Blob>;
    /**
     * Read a file as a `Blob`, inferring its media type from its extension.
     */
    static async readBlob(...args: unknown[]): Promise<Blob> {
        const options: PathOptions =
            args.length >= 1 && isPathOptions(args[0])
            ? args[0]
            : args.length >= 1 && typeof args[0] === 'string'
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readBlob: unsupported arguments`);
              })();
        const type = args.length >= 2 ? (args[1] as string | undefined) : undefined;
        return ioReadBlob(options.path, type);
    }

    /**
     * Read a file as a `Blob`, inferring its media type from its extension.
     */
    static readBlobSync(path: string, type?: string): Blob;
    /**
     * Read a file as a `Blob`, inferring its media type from its extension.
     */
    static readBlobSync(options: PathOptions, type?: string): Blob;
    /**
     * Read a file as a `Blob`, inferring its media type from its extension.
     */
    static readBlobSync(...args: unknown[]): Blob {
        const options: PathOptions =
            args.length >= 1 && isPathOptions(args[0])
            ? args[0]
            : args.length >= 1 && typeof args[0] === 'string'
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readBlobSync: unsupported arguments`);
              })();
        const type = args.length >= 2 ? (args[1] as string | undefined) : undefined;
        return ioReadBlobSync(options.path, type);
    }

    /**
     * Read a file into an owned `ArrayBuffer`.
     */
    static async readBuffer(path: string): Promise<ArrayBuffer>;
    /**
     * Read a file into an owned `ArrayBuffer`.
     */
    static async readBuffer(options: PathOptions): Promise<ArrayBuffer>;
    /**
     * Read a file into an owned `ArrayBuffer`.
     */
    static async readBuffer(...args: unknown[]): Promise<ArrayBuffer> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readBuffer: unsupported arguments`);
              })();
        return ioReadBuffer(options.path);
    }

    /**
     * Read a file into an owned `ArrayBuffer`.
     */
    static readBufferSync(path: string): ArrayBuffer;
    /**
     * Read a file into an owned `ArrayBuffer`.
     */
    static readBufferSync(options: PathOptions): ArrayBuffer;
    /**
     * Read a file into an owned `ArrayBuffer`.
     */
    static readBufferSync(...args: unknown[]): ArrayBuffer {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readBufferSync: unsupported arguments`);
              })();
        return ioReadBufferSync(options.path);
    }

    /**
     * Read the next chunk from an open read stream session.
     */
    static async readStreamChunk(id: string, maxBytes?: number): Promise<IOStreamChunk>;
    /**
     * Read the next chunk from an open read stream session.
     */
    static async readStreamChunk(options: { id: string; maxBytes?: number }): Promise<IOStreamChunk>;
    /**
     * Read the next chunk from an open read stream session.
     */
    static async readStreamChunk(...args: unknown[]): Promise<IOStreamChunk> {
        const options: { id: string; maxBytes?: number } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string; maxBytes?: number })
            : args.length >= 1
            ? ({ id: args[0] as string, maxBytes: args[1] as number | undefined })
            : (() => {
                  throw new TypeError(`readStreamChunk: unsupported arguments`);
              })();
        return ioReadStreamChunk(options.id, options.maxBytes);
    }

    /**
     * Read the next chunk from an open read stream session.
     */
    static readStreamChunkSync(id: string, maxBytes?: number): IOStreamChunk;
    /**
     * Read the next chunk from an open read stream session.
     */
    static readStreamChunkSync(options: { id: string; maxBytes?: number }): IOStreamChunk;
    /**
     * Read the next chunk from an open read stream session.
     */
    static readStreamChunkSync(...args: unknown[]): IOStreamChunk {
        const options: { id: string; maxBytes?: number } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string; maxBytes?: number })
            : args.length >= 1
            ? ({ id: args[0] as string, maxBytes: args[1] as number | undefined })
            : (() => {
                  throw new TypeError(`readStreamChunkSync: unsupported arguments`);
              })();
        return ioReadStreamChunkSync(options.id, options.maxBytes);
    }

    /**
     * Read a file into raw bytes.
     */
    static readSync(path: string): Uint8Array;
    /**
     * Read a file into raw bytes.
     */
    static readSync(options: PathOptions): Uint8Array;
    /**
     * Read a file into raw bytes.
     */
    static readSync(...args: unknown[]): Uint8Array {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readSync: unsupported arguments`);
              })();
        return ioReadSync(options.path);
    }

    /**
     * Write bytes, text, a buffer, blob or stream to a file.
     */
    static async write(path: string, content: IODataSource | readonly number[]): Promise<BytesWriteResult>;
    /**
     * Write bytes, text, a buffer, blob or stream to a file.
     */
    static async write(options: { path: string; content: IODataSource | readonly number[] }): Promise<BytesWriteResult>;
    /**
     * Write bytes, text, a buffer, blob or stream to a file.
     */
    static async write(...args: unknown[]): Promise<BytesWriteResult> {
        const options: { path: string; content: IODataSource | readonly number[] } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'content' in args[0]
            ? (args[0] as { path: string; content: IODataSource | readonly number[] })
            : args.length === 2
            ? ({ path: args[0] as string, content: args[1] as IODataSource | readonly number[] })
            : (() => {
                  throw new TypeError(`write: unsupported arguments`);
              })();
        return ioWrite(options.path, options.content);
    }

    /**
     * Write a `Blob` to a file.
     */
    static async writeBlob(path: string, blob: Blob): Promise<BytesWriteResult>;
    /**
     * Write a `Blob` to a file.
     */
    static async writeBlob(options: { path: string; blob: Blob }): Promise<BytesWriteResult>;
    /**
     * Write a `Blob` to a file.
     */
    static async writeBlob(...args: unknown[]): Promise<BytesWriteResult> {
        const options: { path: string; blob: Blob } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'blob' in args[0]
            ? (args[0] as { path: string; blob: Blob })
            : args.length === 2
            ? ({ path: args[0] as string, blob: args[1] as Blob })
            : (() => {
                  throw new TypeError(`writeBlob: unsupported arguments`);
              })();
        return ioWriteBlob(options.path, options.blob);
    }

    /**
     * Write a `Blob` to a file.
     */
    static writeBlobSync(path: string, blob: Blob): BytesWriteResult;
    /**
     * Write a `Blob` to a file.
     */
    static writeBlobSync(options: { path: string; blob: Blob }): BytesWriteResult;
    /**
     * Write a `Blob` to a file.
     */
    static writeBlobSync(...args: unknown[]): BytesWriteResult {
        const options: { path: string; blob: Blob } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'blob' in args[0]
            ? (args[0] as { path: string; blob: Blob })
            : args.length === 2
            ? ({ path: args[0] as string, blob: args[1] as Blob })
            : (() => {
                  throw new TypeError(`writeBlobSync: unsupported arguments`);
              })();
        return ioWriteBlobSync(options.path, options.blob);
    }

    /**
     * Write an `ArrayBuffer` or view to a file.
     */
    static async writeBuffer(path: string, buffer: IOBufferSource | readonly number[]): Promise<BytesWriteResult>;
    /**
     * Write an `ArrayBuffer` or view to a file.
     */
    static async writeBuffer(options: { path: string; buffer: IOBufferSource | readonly number[] }): Promise<BytesWriteResult>;
    /**
     * Write an `ArrayBuffer` or view to a file.
     */
    static async writeBuffer(...args: unknown[]): Promise<BytesWriteResult> {
        const options: { path: string; buffer: IOBufferSource | readonly number[] } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'buffer' in args[0]
            ? (args[0] as { path: string; buffer: IOBufferSource | readonly number[] })
            : args.length === 2
            ? ({ path: args[0] as string, buffer: args[1] as IOBufferSource | readonly number[] })
            : (() => {
                  throw new TypeError(`writeBuffer: unsupported arguments`);
              })();
        return ioWriteBuffer(options.path, options.buffer);
    }

    /**
     * Write an `ArrayBuffer` or view to a file.
     */
    static writeBufferSync(path: string, buffer: IOBufferSource | readonly number[]): BytesWriteResult;
    /**
     * Write an `ArrayBuffer` or view to a file.
     */
    static writeBufferSync(options: { path: string; buffer: IOBufferSource | readonly number[] }): BytesWriteResult;
    /**
     * Write an `ArrayBuffer` or view to a file.
     */
    static writeBufferSync(...args: unknown[]): BytesWriteResult {
        const options: { path: string; buffer: IOBufferSource | readonly number[] } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'buffer' in args[0]
            ? (args[0] as { path: string; buffer: IOBufferSource | readonly number[] })
            : args.length === 2
            ? ({ path: args[0] as string, buffer: args[1] as IOBufferSource | readonly number[] })
            : (() => {
                  throw new TypeError(`writeBufferSync: unsupported arguments`);
              })();
        return ioWriteBufferSync(options.path, options.buffer);
    }

    /**
     * Append a chunk to an open write stream session.
     */
    static async writeStreamChunk(id: string, content: IOBufferSource): Promise<void>;
    /**
     * Append a chunk to an open write stream session.
     */
    static async writeStreamChunk(options: { id: string; content: IOBufferSource }): Promise<void>;
    /**
     * Append a chunk to an open write stream session.
     */
    static async writeStreamChunk(...args: unknown[]): Promise<void> {
        const options: { id: string; content: IOBufferSource } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0] &&
            'content' in args[0]
            ? (args[0] as { id: string; content: IOBufferSource })
            : args.length === 2
            ? ({ id: args[0] as string, content: args[1] as IOBufferSource })
            : (() => {
                  throw new TypeError(`writeStreamChunk: unsupported arguments`);
              })();
        return ioWriteStreamChunk(options.id, options.content);
    }

    /**
     * Append a chunk to an open write stream session.
     */
    static writeStreamChunkSync(id: string, content: IOBufferSource): void;
    /**
     * Append a chunk to an open write stream session.
     */
    static writeStreamChunkSync(options: { id: string; content: IOBufferSource }): void;
    /**
     * Append a chunk to an open write stream session.
     */
    static writeStreamChunkSync(...args: unknown[]): void {
        const options: { id: string; content: IOBufferSource } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0] &&
            'content' in args[0]
            ? (args[0] as { id: string; content: IOBufferSource })
            : args.length === 2
            ? ({ id: args[0] as string, content: args[1] as IOBufferSource })
            : (() => {
                  throw new TypeError(`writeStreamChunkSync: unsupported arguments`);
              })();
        return ioWriteStreamChunkSync(options.id, options.content);
    }

    /**
     * Write bytes, text, a buffer, blob or stream to a file.
     */
    static writeSync(path: string, content: IOSyncDataSource | readonly number[]): BytesWriteResult;
    /**
     * Write bytes, text, a buffer, blob or stream to a file.
     */
    static writeSync(options: { path: string; content: IOSyncDataSource | readonly number[] }): BytesWriteResult;
    /**
     * Write bytes, text, a buffer, blob or stream to a file.
     */
    static writeSync(...args: unknown[]): BytesWriteResult {
        const options: { path: string; content: IOSyncDataSource | readonly number[] } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'content' in args[0]
            ? (args[0] as { path: string; content: IOSyncDataSource | readonly number[] })
            : args.length === 2
            ? ({ path: args[0] as string, content: args[1] as IOSyncDataSource | readonly number[] })
            : (() => {
                  throw new TypeError(`writeSync: unsupported arguments`);
              })();
        return ioWriteSync(options.path, options.content);
    }

    /**
     * Open a `ReadableStream` over a file's bytes.
     */
    /**
     * Open a `ReadableStream` over a file's bytes.
     */
    static async readStream(path: string): Promise<ReadableStream<Uint8Array>>;
    /**
     * Open a `ReadableStream` over a file's bytes.
     */
    static async readStream(options: PathOptions): Promise<ReadableStream<Uint8Array>>;
    /**
     * Open a `ReadableStream` over a file's bytes.
     */
    static async readStream(...args: unknown[]): Promise<ReadableStream<Uint8Array>> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readStream: unsupported arguments`);
              })();
        return ioReadStream(options.path);
    }

    /**
     * Open a `ReadableStream` over a file's bytes.
     */
    /**
     * Open a `ReadableStream` over a file's bytes.
     */
    static readStreamSync(path: string): ReadableStream<Uint8Array>;
    /**
     * Open a `ReadableStream` over a file's bytes.
     */
    static readStreamSync(options: PathOptions): ReadableStream<Uint8Array>;
    /**
     * Open a `ReadableStream` over a file's bytes.
     */
    static readStreamSync(...args: unknown[]): ReadableStream<Uint8Array> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readStreamSync: unsupported arguments`);
              })();
        return ioReadStreamSync(options.path);
    }

    /**
     * Write a readable stream, async iterable, iterable or blob to a file.
     */
    /**
     * Write a readable stream, async iterable, iterable or blob to a file.
     */
    static async writeStream(path: string, source: IOStreamSource): Promise<BytesWriteResult>;
    /**
     * Write a readable stream, async iterable, iterable or blob to a file.
     */
    static async writeStream(options: { path: string; source: IOStreamSource }): Promise<BytesWriteResult>;
    /**
     * Write a readable stream, async iterable, iterable or blob to a file.
     */
    static async writeStream(...args: unknown[]): Promise<BytesWriteResult> {
        const options: { path: string; source: IOStreamSource } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'source' in args[0]
            ? (args[0] as { path: string; source: IOStreamSource })
            : args.length === 2
            ? ({ path: args[0] as string, source: args[1] as IOStreamSource })
            : (() => {
                  throw new TypeError(`writeStream: unsupported arguments`);
              })();
        return ioWriteStream(options.path, options.source);
    }

    /**
     * Write a readable stream, async iterable, iterable or blob to a file.
     */
    /**
     * Write a readable stream, async iterable, iterable or blob to a file.
     */
    static writeStreamSync(path: string, source: IOSyncDataSource): BytesWriteResult;
    /**
     * Write a readable stream, async iterable, iterable or blob to a file.
     */
    static writeStreamSync(options: { path: string; source: IOSyncDataSource }): BytesWriteResult;
    /**
     * Write a readable stream, async iterable, iterable or blob to a file.
     */
    static writeStreamSync(...args: unknown[]): BytesWriteResult {
        const options: { path: string; source: IOSyncDataSource } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'source' in args[0]
            ? (args[0] as { path: string; source: IOSyncDataSource })
            : args.length === 2
            ? ({ path: args[0] as string, source: args[1] as IOSyncDataSource })
            : (() => {
                  throw new TypeError(`writeStreamSync: unsupported arguments`);
              })();
        return ioWriteStreamSync(options.path, options.source);
    }

    /**
     * Append a stream's bytes to a file, creating it when missing.
     */
    /**
     * Append a stream's bytes to a file, creating it when missing.
     */
    static async appendStream(path: string, source: IOStreamSource): Promise<void>;
    /**
     * Append a stream's bytes to a file, creating it when missing.
     */
    static async appendStream(options: { path: string; source: IOStreamSource }): Promise<void>;
    /**
     * Append a stream's bytes to a file, creating it when missing.
     */
    static async appendStream(...args: unknown[]): Promise<void> {
        const options: { path: string; source: IOStreamSource } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'source' in args[0]
            ? (args[0] as { path: string; source: IOStreamSource })
            : args.length === 2
            ? ({ path: args[0] as string, source: args[1] as IOStreamSource })
            : (() => {
                  throw new TypeError(`appendStream: unsupported arguments`);
              })();
        return ioAppendStream(options.path, options.source);
    }

    /**
     * Append a stream's bytes to a file, creating it when missing.
     */
    /**
     * Append a stream's bytes to a file, creating it when missing.
     */
    static appendStreamSync(path: string, source: IOSyncDataSource): void;
    /**
     * Append a stream's bytes to a file, creating it when missing.
     */
    static appendStreamSync(options: { path: string; source: IOSyncDataSource }): void;
    /**
     * Append a stream's bytes to a file, creating it when missing.
     */
    static appendStreamSync(...args: unknown[]): void {
        const options: { path: string; source: IOSyncDataSource } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            'source' in args[0]
            ? (args[0] as { path: string; source: IOSyncDataSource })
            : args.length === 2
            ? ({ path: args[0] as string, source: args[1] as IOSyncDataSource })
            : (() => {
                  throw new TypeError(`appendStreamSync: unsupported arguments`);
              })();
        return ioAppendStreamSync(options.path, options.source);
    }

    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
     *
     * @param path The input file path.
     *
     * @returns The absolute path
     */
    static async absolute(path: string): Promise<string>;
    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The absolute path
     */
    static async absolute(options: PathOptions): Promise<string>;
    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The absolute path
     */
    static async absolute(...args: unknown[]): Promise<string> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`absolute: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).absolute(options))).value;
    }

    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.
     *
     * @param path The input file path.
     *
     * @returns The absolute path
     */
    static absoluteSync(path: string): string;
    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The absolute path
     */
    static absoluteSync(options: PathOptions): string;
    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The absolute path
     */
    static absoluteSync(...args: unknown[]): string {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`absoluteSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.absoluteSync' }) as { value: string }).value;
    }

    /**
     * Append UTF-8 text to a file, creating it when missing.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     *
     * @returns The text was appended
     */
    static async appendString(path: string, content: string): Promise<void>;
    /**
     * Append UTF-8 text to a file, creating it when missing.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The text was appended
     */
    static async appendString(options: IoWriteTextOptions): Promise<void>;
    /**
     * Append UTF-8 text to a file, creating it when missing.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The text was appended
     */
    static async appendString(...args: unknown[]): Promise<void> {
        const options: IoWriteTextOptions =
            args.length === 1 && isIoWriteTextOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], content: args[1] } as IoWriteTextOptions)
            : (() => {
                  throw new TypeError(`appendString: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).appendString(options));
    }

    /**
     * Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     *
     * @returns The text was appended
     */
    static appendStringSync(path: string, content: string): void;
    /**
     * Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The text was appended
     */
    static appendStringSync(options: IoWriteTextOptions): void;
    /**
     * Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The text was appended
     */
    static appendStringSync(...args: unknown[]): void {
        const options: IoWriteTextOptions =
            args.length === 1 && isIoWriteTextOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], content: args[1] } as IoWriteTextOptions)
            : (() => {
                  throw new TypeError(`appendStringSync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.appendStringSync' });
    }

    /**
     * Copy a file from one path to another.
     *
     * @param from The source path.
     * @param to The destination path.
     *
     * @returns The file was copied
     */
    static async copy(from: string, to: string): Promise<void>;
    /**
     * Copy a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was copied
     */
    static async copy(options: IoTransferOptions): Promise<void>;
    /**
     * Copy a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was copied
     */
    static async copy(...args: unknown[]): Promise<void> {
        const options: IoTransferOptions =
            args.length === 1 && isIoTransferOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ from: args[0], to: args[1] } as IoTransferOptions)
            : (() => {
                  throw new TypeError(`copy: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).copy(options));
    }

    /**
     * Copy a file from one path to another. Synchronous variant of `IO.copy`.
     *
     * @param from The source path.
     * @param to The destination path.
     *
     * @returns The file was copied
     */
    static copySync(from: string, to: string): void;
    /**
     * Copy a file from one path to another. Synchronous variant of `IO.copy`.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was copied
     */
    static copySync(options: IoTransferOptions): void;
    /**
     * Copy a file from one path to another. Synchronous variant of `IO.copy`.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was copied
     */
    static copySync(...args: unknown[]): void {
        const options: IoTransferOptions =
            args.length === 1 && isIoTransferOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ from: args[0], to: args[1] } as IoTransferOptions)
            : (() => {
                  throw new TypeError(`copySync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.copySync' });
    }

    /**
     * Create a directory and any missing parents.
     *
     * @param path The input file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(path: string): Promise<void>;
    /**
     * Create a directory and any missing parents.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(options: PathOptions): Promise<void>;
    /**
     * Create a directory and any missing parents.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`createDirAll: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).createDirAll(options));
    }

    /**
     * Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.
     *
     * @param path The input file path.
     *
     * @returns The directory was created
     */
    static createDirAllSync(path: string): void;
    /**
     * Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was created
     */
    static createDirAllSync(options: PathOptions): void;
    /**
     * Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was created
     */
    static createDirAllSync(...args: unknown[]): void {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`createDirAllSync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.createDirAllSync' });
    }

    /**
     * Create and return a unique temporary directory inside the temporary directory.
     *
     * @returns The created temporary directory path
     */
    static async createTempDir(): Promise<string>;
    /**
     * Create and return a unique temporary directory inside the temporary directory.
     *
     * @param prefix The directory-name prefix (default `osbtk`).
     *
     * @returns The created temporary directory path
     */
    static async createTempDir(prefix: string | null): Promise<string>;
    /**
     * Create and return a unique temporary directory inside the temporary directory.
     *
     * @param options A request to create a unique temporary directory.
     *
     * @returns The created temporary directory path
     */
    static async createTempDir(options: IoCreateTempDirOptions): Promise<string>;
    /**
     * Create and return a unique temporary directory inside the temporary directory.
     *
     * @param options A request to create a unique temporary directory.
     *
     * @returns The created temporary directory path
     */
    static async createTempDir(...args: unknown[]): Promise<string> {
        const options: IoCreateTempDirOptions =
            args.length === 1 && isIoCreateTempDirOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoCreateTempDirOptions)
            : args.length === 1
            ? ({ prefix: args[0] } as IoCreateTempDirOptions)
            : (() => {
                  throw new TypeError(`createTempDir: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).createTempDir(options))).value;
    }

    /**
     * Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
     *
     * @returns The created temporary directory path
     */
    static createTempDirSync(): string;
    /**
     * Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
     *
     * @param prefix The directory-name prefix (default `osbtk`).
     *
     * @returns The created temporary directory path
     */
    static createTempDirSync(prefix: string | null): string;
    /**
     * Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
     *
     * @param options A request to create a unique temporary directory.
     *
     * @returns The created temporary directory path
     */
    static createTempDirSync(options: IoCreateTempDirOptions): string;
    /**
     * Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
     *
     * @param options A request to create a unique temporary directory.
     *
     * @returns The created temporary directory path
     */
    static createTempDirSync(...args: unknown[]): string {
        const options: IoCreateTempDirOptions =
            args.length === 1 && isIoCreateTempDirOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoCreateTempDirOptions)
            : args.length === 1
            ? ({ prefix: args[0] } as IoCreateTempDirOptions)
            : (() => {
                  throw new TypeError(`createTempDirSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.createTempDirSync' }) as { value: string }).value;
    }

    /**
     * Detect the host environment the filesystem bridge is running in.
     *
     * @returns The detected host environment name
     */
    static async environment(): Promise<string> {
        return (await new IOAPI(this.configuration).environment()).value;
    }

    /**
     * Detect the host environment the filesystem bridge is running in. Synchronous variant of `IO.environment`.
     *
     * @returns The detected host environment name
     */
    static environmentSync(): string {
        return (syncIOExec({ op: 'IO.environmentSync' }) as { value: string }).value;
    }

    /**
     * Whether a path exists.
     *
     * @param path The input file path.
     *
     * @returns Whether the path exists
     */
    static async exists(path: string): Promise<boolean>;
    /**
     * Whether a path exists.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path exists
     */
    static async exists(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path exists.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path exists
     */
    static async exists(...args: unknown[]): Promise<boolean> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`exists: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration)._exists(options))).value;
    }

    /**
     * Whether a path exists. Synchronous variant of `IO.exists`.
     *
     * @param path The input file path.
     *
     * @returns Whether the path exists
     */
    static existsSync(path: string): boolean;
    /**
     * Whether a path exists. Synchronous variant of `IO.exists`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path exists
     */
    static existsSync(options: PathOptions): boolean;
    /**
     * Whether a path exists. Synchronous variant of `IO.exists`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path exists
     */
    static existsSync(...args: unknown[]): boolean {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`existsSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.existsSync' }) as { value: boolean }).value;
    }

    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(text: string): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     * @param options The remaining options (`exportSettings`).
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(text: string, options?: Omit<ExportOsbOptions, 'text'>): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(options: ExportOsbOptions): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(...args: unknown[]): Promise<string> {
        const options: ExportOsbOptions =
            args.length === 1 && isExportOsbOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as ExportOsbOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), text: args[0] } as ExportOsbOptions)
            : (() => {
                  throw new TypeError(`exportOsb: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).exportOsb(options))).value;
    }

    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param beatmap The beatmap to serialize.
     *
     * @returns The serialized .osu text
     */
    static async exportOsu(beatmap: Beatmap): Promise<ExportOsuResult>;
    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @returns The serialized .osu text
     */
    static async exportOsu(options: ExportOsuOptions): Promise<ExportOsuResult>;
    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @returns The serialized .osu text
     */
    static async exportOsu(...args: unknown[]): Promise<ExportOsuResult> {
        const options: ExportOsuOptions =
            args.length === 1 && isExportOsuOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ beatmap: args[0] } as ExportOsuOptions)
            : (() => {
                  throw new TypeError(`exportOsu: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).exportOsu(options));
    }

    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param output The output `.osz` path.
     * @param files The files to pack (they are stored under their base names).
     *
     * @returns The written archive manifest
     */
    static async exportOsz(output: string, files: string[]): Promise<OszManifest>;
    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param options An `.osz` export request.
     *
     * @returns The written archive manifest
     */
    static async exportOsz(options: OszExportOptions): Promise<OszManifest>;
    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param options An `.osz` export request.
     *
     * @returns The written archive manifest
     */
    static async exportOsz(...args: unknown[]): Promise<OszManifest> {
        const options: OszExportOptions =
            args.length === 1 && isOszExportOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ output: args[0], files: args[1] } as OszExportOptions)
            : (() => {
                  throw new TypeError(`exportOsz: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).exportOsz(options));
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(storyboard: Storyboard): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     * @param options The remaining options (`exportSettings`).
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(storyboard: Storyboard, options?: Omit<ExportStoryboardOptions, 'storyboard'>): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(options: ExportStoryboardOptions): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(...args: unknown[]): Promise<string> {
        const options: ExportStoryboardOptions =
            args.length === 1 && isExportStoryboardOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as ExportStoryboardOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), storyboard: args[0] } as ExportStoryboardOptions)
            : (() => {
                  throw new TypeError(`exportStoryboard: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).exportStoryboard(options))).value;
    }

    /**
     * Return the size of a file in bytes.
     *
     * @param path The input file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(path: string): Promise<number>;
    /**
     * Return the size of a file in bytes.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(options: PathOptions): Promise<number>;
    /**
     * Return the size of a file in bytes.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(...args: unknown[]): Promise<number> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`fileSize: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).fileSize(options))).value;
    }

    /**
     * Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.
     *
     * @param path The input file path.
     *
     * @returns The file size in bytes
     */
    static fileSizeSync(path: string): number;
    /**
     * Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file size in bytes
     */
    static fileSizeSync(options: PathOptions): number;
    /**
     * Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file size in bytes
     */
    static fileSizeSync(...args: unknown[]): number {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`fileSizeSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.fileSizeSync' }) as { value: number }).value;
    }

    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param path The input file path.
     *
     * @returns The parsed storyboard
     */
    static async importOsb(path: string): Promise<Storyboard>;
    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed storyboard
     */
    static async importOsb(options: PathOptions): Promise<Storyboard>;
    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed storyboard
     */
    static async importOsb(...args: unknown[]): Promise<Storyboard> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`importOsb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).importOsb(options));
    }

    /**
     * Read a .osu beatmap file and parse it into the typed beatmap model.
     *
     * @param path The input file path.
     *
     * @returns The parsed beatmap
     */
    static async importOsu(path: string): Promise<Beatmap>;
    /**
     * Read a .osu beatmap file and parse it into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    static async importOsu(options: PathOptions): Promise<Beatmap>;
    /**
     * Read a .osu beatmap file and parse it into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    static async importOsu(...args: unknown[]): Promise<Beatmap> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`importOsu: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).importOsu(options));
    }

    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param path The `.osz` path.
     * @param outputDir The directory to extract into.
     *
     * @returns The extracted archive manifest
     */
    static async importOsz(path: string, outputDir: string): Promise<OszManifest>;
    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param options An `.osz` import request.
     *
     * @returns The extracted archive manifest
     */
    static async importOsz(options: OszImportOptions): Promise<OszManifest>;
    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param options An `.osz` import request.
     *
     * @returns The extracted archive manifest
     */
    static async importOsz(...args: unknown[]): Promise<OszManifest> {
        const options: OszImportOptions =
            args.length === 1 && isOszImportOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], outputDir: args[1] } as OszImportOptions)
            : (() => {
                  throw new TypeError(`importOsz: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).importOsz(options));
    }

    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(osu: string, storyboard: Storyboard): Promise<string>;
    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     * @param layers Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(osu: string, storyboard: Storyboard, layers: OsbLayer[]): Promise<string>;
    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     * @param layers Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.
     * @param options The remaining options (`exportSettings`).
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(osu: string, storyboard: Storyboard, layers: OsbLayer[], options?: Omit<InjectOsuEventsOptions, 'osu' | 'storyboard' | 'layers'>): Promise<string>;
    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param options `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(options: InjectOsuEventsOptions): Promise<string>;
    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param options `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(...args: unknown[]): Promise<string> {
        const options: InjectOsuEventsOptions =
            args.length === 1 && isInjectOsuEventsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ osu: args[0], storyboard: args[1] } as InjectOsuEventsOptions)
            : args.length === 3
            ? ({ osu: args[0], storyboard: args[1], layers: args[2] } as InjectOsuEventsOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), osu: args[0], storyboard: args[1], layers: args[2] } as InjectOsuEventsOptions)
            : (() => {
                  throw new TypeError(`injectOsuEvents: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).injectOsuEvents(options))).value;
    }

    /**
     * Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
     *
     * @returns The detected host environment name
     */
    static async installGlobalHost(): Promise<string> {
        return (await new IOAPI(this.configuration).installGlobalHost()).value;
    }

    /**
     * Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment. Synchronous variant of `IO.installGlobalHost`.
     *
     * @returns The detected host environment name
     */
    static installGlobalHostSync(): string {
        return (syncIOExec({ op: 'IO.installGlobalHostSync' }) as { value: string }).value;
    }

    /**
     * Whether a path is a directory.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(path: string): Promise<boolean>;
    /**
     * Whether a path is a directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path is a directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(...args: unknown[]): Promise<boolean> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isDir: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).isDir(options))).value;
    }

    /**
     * Whether a path is a directory. Synchronous variant of `IO.isDir`.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a directory
     */
    static isDirSync(path: string): boolean;
    /**
     * Whether a path is a directory. Synchronous variant of `IO.isDir`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a directory
     */
    static isDirSync(options: PathOptions): boolean;
    /**
     * Whether a path is a directory. Synchronous variant of `IO.isDir`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a directory
     */
    static isDirSync(...args: unknown[]): boolean {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isDirSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.isDirSync' }) as { value: boolean }).value;
    }

    /**
     * Whether a path is a regular file.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(path: string): Promise<boolean>;
    /**
     * Whether a path is a regular file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path is a regular file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(...args: unknown[]): Promise<boolean> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isFile: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).isFile(options))).value;
    }

    /**
     * Whether a path is a regular file. Synchronous variant of `IO.isFile`.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a file
     */
    static isFileSync(path: string): boolean;
    /**
     * Whether a path is a regular file. Synchronous variant of `IO.isFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a file
     */
    static isFileSync(options: PathOptions): boolean;
    /**
     * Whether a path is a regular file. Synchronous variant of `IO.isFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a file
     */
    static isFileSync(...args: unknown[]): boolean {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isFileSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.isFileSync' }) as { value: boolean }).value;
    }

    /**
     * List a directory's entry names, sorted.
     *
     * @param path The input file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(path: string): Promise<IoListResult>;
    /**
     * List a directory's entry names, sorted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(options: PathOptions): Promise<IoListResult>;
    /**
     * List a directory's entry names, sorted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(...args: unknown[]): Promise<IoListResult> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`list: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).list(options));
    }

    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param path The directory path.
     *
     * @returns The directory entries with their stats
     */
    static async listEntries(path: string): Promise<IoListEntriesResult>;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param path The directory path.
     * @param options The remaining options (`recursive`).
     *
     * @returns The directory entries with their stats
     */
    static async listEntries(path: string, options?: Omit<IoListEntriesOptions, 'path'>): Promise<IoListEntriesResult>;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param options A request to list a directory's entries with their stats.
     *
     * @returns The directory entries with their stats
     */
    static async listEntries(options: IoListEntriesOptions): Promise<IoListEntriesResult>;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param options A request to list a directory's entries with their stats.
     *
     * @returns The directory entries with their stats
     */
    static async listEntries(...args: unknown[]): Promise<IoListEntriesResult> {
        const options: IoListEntriesOptions =
            args.length === 1 && isIoListEntriesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as IoListEntriesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as IoListEntriesOptions)
            : (() => {
                  throw new TypeError(`listEntries: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).listEntries(options));
    }

    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
     *
     * @param path The directory path.
     *
     * @returns The directory entries with their stats
     */
    static listEntriesSync(path: string): IoListEntriesResult;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
     *
     * @param path The directory path.
     * @param options The remaining options (`recursive`).
     *
     * @returns The directory entries with their stats
     */
    static listEntriesSync(path: string, options?: Omit<IoListEntriesOptions, 'path'>): IoListEntriesResult;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
     *
     * @param options A request to list a directory's entries with their stats.
     *
     * @returns The directory entries with their stats
     */
    static listEntriesSync(options: IoListEntriesOptions): IoListEntriesResult;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
     *
     * @param options A request to list a directory's entries with their stats.
     *
     * @returns The directory entries with their stats
     */
    static listEntriesSync(...args: unknown[]): IoListEntriesResult {
        const options: IoListEntriesOptions =
            args.length === 1 && isIoListEntriesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as IoListEntriesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as IoListEntriesOptions)
            : (() => {
                  throw new TypeError(`listEntriesSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.listEntriesSync' }) as IoListEntriesResult;
    }

    /**
     * List a directory's entry names, sorted. Synchronous variant of `IO.list`.
     *
     * @param path The input file path.
     *
     * @returns The sorted directory entry names
     */
    static listSync(path: string): IoListResult;
    /**
     * List a directory's entry names, sorted. Synchronous variant of `IO.list`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sorted directory entry names
     */
    static listSync(options: PathOptions): IoListResult;
    /**
     * List a directory's entry names, sorted. Synchronous variant of `IO.list`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sorted directory entry names
     */
    static listSync(...args: unknown[]): IoListResult {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`listSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.listSync' }) as IoListResult;
    }

    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch.
     *
     * @param path The input file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static async modifiedTime(path: string): Promise<number>;
    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static async modifiedTime(options: PathOptions): Promise<number>;
    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static async modifiedTime(...args: unknown[]): Promise<number> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`modifiedTime: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).modifiedTime(options))).value;
    }

    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.
     *
     * @param path The input file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static modifiedTimeSync(path: string): number;
    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static modifiedTimeSync(options: PathOptions): number;
    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static modifiedTimeSync(...args: unknown[]): number {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`modifiedTimeSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.modifiedTimeSync' }) as { value: number }).value;
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @returns The chosen file paths (at most one)
     */
    static async pickFile(): Promise<IoPickResult>;
    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen file paths (at most one)
     */
    static async pickFile(filters: IoPickerFilter[]): Promise<IoPickResult>;
    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen file paths (at most one)
     */
    static async pickFile(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): Promise<IoPickResult>;
    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen file paths (at most one)
     */
    static async pickFile(options: IoPickerOptions): Promise<IoPickResult>;
    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen file paths (at most one)
     */
    static async pickFile(...args: unknown[]): Promise<IoPickResult> {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`pickFile: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).pickFile(options));
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @returns The chosen file paths (at most one)
     */
    static pickFileSync(): IoPickResult;
    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen file paths (at most one)
     */
    static pickFileSync(filters: IoPickerFilter[]): IoPickResult;
    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen file paths (at most one)
     */
    static pickFileSync(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): IoPickResult;
    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen file paths (at most one)
     */
    static pickFileSync(options: IoPickerOptions): IoPickResult;
    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen file paths (at most one)
     */
    static pickFileSync(...args: unknown[]): IoPickResult {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`pickFileSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.pickFileSync' }) as IoPickResult;
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @returns The chosen file paths
     */
    static async pickFiles(): Promise<IoPickResult>;
    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen file paths
     */
    static async pickFiles(filters: IoPickerFilter[]): Promise<IoPickResult>;
    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen file paths
     */
    static async pickFiles(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): Promise<IoPickResult>;
    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen file paths
     */
    static async pickFiles(options: IoPickerOptions): Promise<IoPickResult>;
    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen file paths
     */
    static async pickFiles(...args: unknown[]): Promise<IoPickResult> {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`pickFiles: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).pickFiles(options));
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @returns The chosen file paths
     */
    static pickFilesSync(): IoPickResult;
    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen file paths
     */
    static pickFilesSync(filters: IoPickerFilter[]): IoPickResult;
    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen file paths
     */
    static pickFilesSync(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): IoPickResult;
    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen file paths
     */
    static pickFilesSync(options: IoPickerOptions): IoPickResult;
    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen file paths
     */
    static pickFilesSync(...args: unknown[]): IoPickResult {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`pickFilesSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.pickFilesSync' }) as IoPickResult;
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @returns The chosen folder paths (at most one)
     */
    static async pickFolder(): Promise<IoPickResult>;
    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen folder paths (at most one)
     */
    static async pickFolder(filters: IoPickerFilter[]): Promise<IoPickResult>;
    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen folder paths (at most one)
     */
    static async pickFolder(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): Promise<IoPickResult>;
    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen folder paths (at most one)
     */
    static async pickFolder(options: IoPickerOptions): Promise<IoPickResult>;
    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen folder paths (at most one)
     */
    static async pickFolder(...args: unknown[]): Promise<IoPickResult> {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`pickFolder: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).pickFolder(options));
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @returns The chosen folder paths (at most one)
     */
    static pickFolderSync(): IoPickResult;
    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen folder paths (at most one)
     */
    static pickFolderSync(filters: IoPickerFilter[]): IoPickResult;
    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen folder paths (at most one)
     */
    static pickFolderSync(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): IoPickResult;
    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen folder paths (at most one)
     */
    static pickFolderSync(options: IoPickerOptions): IoPickResult;
    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen folder paths (at most one)
     */
    static pickFolderSync(...args: unknown[]): IoPickResult {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`pickFolderSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.pickFolderSync' }) as IoPickResult;
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @returns The chosen folder paths
     */
    static async pickFolders(): Promise<IoPickResult>;
    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen folder paths
     */
    static async pickFolders(filters: IoPickerFilter[]): Promise<IoPickResult>;
    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen folder paths
     */
    static async pickFolders(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): Promise<IoPickResult>;
    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen folder paths
     */
    static async pickFolders(options: IoPickerOptions): Promise<IoPickResult>;
    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen folder paths
     */
    static async pickFolders(...args: unknown[]): Promise<IoPickResult> {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`pickFolders: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).pickFolders(options));
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @returns The chosen folder paths
     */
    static pickFoldersSync(): IoPickResult;
    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen folder paths
     */
    static pickFoldersSync(filters: IoPickerFilter[]): IoPickResult;
    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen folder paths
     */
    static pickFoldersSync(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): IoPickResult;
    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen folder paths
     */
    static pickFoldersSync(options: IoPickerOptions): IoPickResult;
    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen folder paths
     */
    static pickFoldersSync(...args: unknown[]): IoPickResult {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`pickFoldersSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.pickFoldersSync' }) as IoPickResult;
    }

    /**
     * Read a file into a UTF-8 string.
     *
     * @param path The input file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(path: string): Promise<string>;
    /**
     * Read a file into a UTF-8 string.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(options: PathOptions): Promise<string>;
    /**
     * Read a file into a UTF-8 string.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(...args: unknown[]): Promise<string> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readString: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).readString(options))).value;
    }

    /**
     * Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.
     *
     * @param path The input file path.
     *
     * @returns The file's UTF-8 text
     */
    static readStringSync(path: string): string;
    /**
     * Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's UTF-8 text
     */
    static readStringSync(options: PathOptions): string;
    /**
     * Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's UTF-8 text
     */
    static readStringSync(...args: unknown[]): string {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readStringSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.readStringSync' }) as { value: string }).value;
    }

    /**
     * Remove an empty directory.
     *
     * @param path The input file path.
     *
     * @returns The directory was removed
     */
    static async removeDir(path: string): Promise<void>;
    /**
     * Remove an empty directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDir(options: PathOptions): Promise<void>;
    /**
     * Remove an empty directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDir(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeDir: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).removeDir(options));
    }

    /**
     * Remove a directory and everything inside it.
     *
     * @param path The input file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(path: string): Promise<void>;
    /**
     * Remove a directory and everything inside it.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(options: PathOptions): Promise<void>;
    /**
     * Remove a directory and everything inside it.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeDirAll: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).removeDirAll(options));
    }

    /**
     * Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.
     *
     * @param path The input file path.
     *
     * @returns The directory was removed
     */
    static removeDirAllSync(path: string): void;
    /**
     * Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static removeDirAllSync(options: PathOptions): void;
    /**
     * Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static removeDirAllSync(...args: unknown[]): void {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeDirAllSync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.removeDirAllSync' });
    }

    /**
     * Remove an empty directory. Synchronous variant of `IO.removeDir`.
     *
     * @param path The input file path.
     *
     * @returns The directory was removed
     */
    static removeDirSync(path: string): void;
    /**
     * Remove an empty directory. Synchronous variant of `IO.removeDir`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static removeDirSync(options: PathOptions): void;
    /**
     * Remove an empty directory. Synchronous variant of `IO.removeDir`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static removeDirSync(...args: unknown[]): void {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeDirSync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.removeDirSync' });
    }

    /**
     * Remove a file.
     *
     * @param path The input file path.
     *
     * @returns The file was removed
     */
    static async removeFile(path: string): Promise<void>;
    /**
     * Remove a file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was removed
     */
    static async removeFile(options: PathOptions): Promise<void>;
    /**
     * Remove a file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was removed
     */
    static async removeFile(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeFile: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).removeFile(options));
    }

    /**
     * Remove a file. Synchronous variant of `IO.removeFile`.
     *
     * @param path The input file path.
     *
     * @returns The file was removed
     */
    static removeFileSync(path: string): void;
    /**
     * Remove a file. Synchronous variant of `IO.removeFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was removed
     */
    static removeFileSync(options: PathOptions): void;
    /**
     * Remove a file. Synchronous variant of `IO.removeFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was removed
     */
    static removeFileSync(...args: unknown[]): void {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeFileSync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.removeFileSync' });
    }

    /**
     * Rename or move a file from one path to another.
     *
     * @param from The source path.
     * @param to The destination path.
     *
     * @returns The file was renamed
     */
    static async rename(from: string, to: string): Promise<void>;
    /**
     * Rename or move a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was renamed
     */
    static async rename(options: IoTransferOptions): Promise<void>;
    /**
     * Rename or move a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was renamed
     */
    static async rename(...args: unknown[]): Promise<void> {
        const options: IoTransferOptions =
            args.length === 1 && isIoTransferOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ from: args[0], to: args[1] } as IoTransferOptions)
            : (() => {
                  throw new TypeError(`rename: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).rename(options));
    }

    /**
     * Rename or move a file from one path to another. Synchronous variant of `IO.rename`.
     *
     * @param from The source path.
     * @param to The destination path.
     *
     * @returns The file was renamed
     */
    static renameSync(from: string, to: string): void;
    /**
     * Rename or move a file from one path to another. Synchronous variant of `IO.rename`.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was renamed
     */
    static renameSync(options: IoTransferOptions): void;
    /**
     * Rename or move a file from one path to another. Synchronous variant of `IO.rename`.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was renamed
     */
    static renameSync(...args: unknown[]): void {
        const options: IoTransferOptions =
            args.length === 1 && isIoTransferOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ from: args[0], to: args[1] } as IoTransferOptions)
            : (() => {
                  throw new TypeError(`renameSync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.renameSync' });
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @returns The chosen save file path (at most one)
     */
    static async saveFile(): Promise<IoPickResult>;
    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen save file path (at most one)
     */
    static async saveFile(filters: IoPickerFilter[]): Promise<IoPickResult>;
    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen save file path (at most one)
     */
    static async saveFile(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): Promise<IoPickResult>;
    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen save file path (at most one)
     */
    static async saveFile(options: IoPickerOptions): Promise<IoPickResult>;
    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen save file path (at most one)
     */
    static async saveFile(...args: unknown[]): Promise<IoPickResult> {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`saveFile: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).saveFile(options));
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @returns The chosen save file path (at most one)
     */
    static saveFileSync(): IoPickResult;
    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @returns The chosen save file path (at most one)
     */
    static saveFileSync(filters: IoPickerFilter[]): IoPickResult;
    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options The remaining options (`initialDirectory`, `suggestedName`, `title`).
     *
     * @returns The chosen save file path (at most one)
     */
    static saveFileSync(filters: IoPickerFilter[], options?: Omit<IoPickerOptions, 'filters'>): IoPickResult;
    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen save file path (at most one)
     */
    static saveFileSync(options: IoPickerOptions): IoPickResult;
    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @returns The chosen save file path (at most one)
     */
    static saveFileSync(...args: unknown[]): IoPickResult {
        const options: IoPickerOptions =
            args.length === 1 && isIoPickerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoPickerOptions)
            : args.length === 1
            ? ({ filters: args[0] } as IoPickerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), filters: args[0] } as IoPickerOptions)
            : (() => {
                  throw new TypeError(`saveFileSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.saveFileSync' }) as IoPickResult;
    }

    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param path The file path.
     *
     * @returns The modification time was set
     */
    static async setModifiedTime(path: string): Promise<void>;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param path The file path.
     * @param options The remaining options (`modifiedMs`).
     *
     * @returns The modification time was set
     */
    static async setModifiedTime(path: string, options?: Omit<IoSetModifiedOptions, 'path'>): Promise<void>;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param options A request to set when a file was last modified.
     *
     * @returns The modification time was set
     */
    static async setModifiedTime(options: IoSetModifiedOptions): Promise<void>;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param options A request to set when a file was last modified.
     *
     * @returns The modification time was set
     */
    static async setModifiedTime(...args: unknown[]): Promise<void> {
        const options: IoSetModifiedOptions =
            args.length === 1 && isIoSetModifiedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as IoSetModifiedOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as IoSetModifiedOptions)
            : (() => {
                  throw new TypeError(`setModifiedTime: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).setModifiedTime(options));
    }

    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
     *
     * @param path The file path.
     *
     * @returns The modification time was set
     */
    static setModifiedTimeSync(path: string): void;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
     *
     * @param path The file path.
     * @param options The remaining options (`modifiedMs`).
     *
     * @returns The modification time was set
     */
    static setModifiedTimeSync(path: string, options?: Omit<IoSetModifiedOptions, 'path'>): void;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
     *
     * @param options A request to set when a file was last modified.
     *
     * @returns The modification time was set
     */
    static setModifiedTimeSync(options: IoSetModifiedOptions): void;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
     *
     * @param options A request to set when a file was last modified.
     *
     * @returns The modification time was set
     */
    static setModifiedTimeSync(...args: unknown[]): void {
        const options: IoSetModifiedOptions =
            args.length === 1 && isIoSetModifiedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as IoSetModifiedOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as IoSetModifiedOptions)
            : (() => {
                  throw new TypeError(`setModifiedTimeSync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.setModifiedTimeSync' });
    }

    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
     *
     * @param path The input file path.
     *
     * @returns The path stat
     */
    static async stat(path: string): Promise<IoStat>;
    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The path stat
     */
    static async stat(options: PathOptions): Promise<IoStat>;
    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The path stat
     */
    static async stat(...args: unknown[]): Promise<IoStat> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`stat: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).stat(options));
    }

    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.
     *
     * @param path The input file path.
     *
     * @returns The path stat
     */
    static statSync(path: string): IoStat;
    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The path stat
     */
    static statSync(options: PathOptions): IoStat;
    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The path stat
     */
    static statSync(...args: unknown[]): IoStat {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`statSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.statSync' }) as IoStat;
    }

    /**
     * Return the temporary directory used by the active filesystem context.
     *
     * @returns The temporary directory path
     */
    static async tempDir(): Promise<string> {
        return (await new IOAPI(this.configuration).tempDir()).value;
    }

    /**
     * Return the temporary directory used by the active filesystem context. Synchronous variant of `IO.tempDir`.
     *
     * @returns The temporary directory path
     */
    static tempDirSync(): string {
        return (syncIOExec({ op: 'IO.tempDirSync' }) as { value: string }).value;
    }

    /**
     * Return a unique path inside the temporary directory (not created).
     *
     * @returns The unique temporary path
     */
    static async tempPath(): Promise<string>;
    /**
     * Return a unique path inside the temporary directory (not created).
     *
     * @param prefix The file-name prefix (default `osbtk`).
     *
     * @returns The unique temporary path
     */
    static async tempPath(prefix: string | null): Promise<string>;
    /**
     * Return a unique path inside the temporary directory (not created).
     *
     * @param options A request for a unique path inside the temporary directory.
     *
     * @returns The unique temporary path
     */
    static async tempPath(options: IoTempPathOptions): Promise<string>;
    /**
     * Return a unique path inside the temporary directory (not created).
     *
     * @param options A request for a unique path inside the temporary directory.
     *
     * @returns The unique temporary path
     */
    static async tempPath(...args: unknown[]): Promise<string> {
        const options: IoTempPathOptions =
            args.length === 1 && isIoTempPathOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoTempPathOptions)
            : args.length === 1
            ? ({ prefix: args[0] } as IoTempPathOptions)
            : (() => {
                  throw new TypeError(`tempPath: unsupported arguments`);
              })();
        return (await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).tempPath(options))).value;
    }

    /**
     * Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
     *
     * @returns The unique temporary path
     */
    static tempPathSync(): string;
    /**
     * Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
     *
     * @param prefix The file-name prefix (default `osbtk`).
     *
     * @returns The unique temporary path
     */
    static tempPathSync(prefix: string | null): string;
    /**
     * Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
     *
     * @param options A request for a unique path inside the temporary directory.
     *
     * @returns The unique temporary path
     */
    static tempPathSync(options: IoTempPathOptions): string;
    /**
     * Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
     *
     * @param options A request for a unique path inside the temporary directory.
     *
     * @returns The unique temporary path
     */
    static tempPathSync(...args: unknown[]): string {
        const options: IoTempPathOptions =
            args.length === 1 && isIoTempPathOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as IoTempPathOptions)
            : args.length === 1
            ? ({ prefix: args[0] } as IoTempPathOptions)
            : (() => {
                  throw new TypeError(`tempPathSync: unsupported arguments`);
              })();
        return (syncIOExec({ ...options, op: 'IO.tempPathSync' }) as { value: string }).value;
    }

    /**
     * Create a file when it is missing, then set its modification time to now.
     *
     * @param path The input file path.
     *
     * @returns The file was touched
     */
    static async touch(path: string): Promise<void>;
    /**
     * Create a file when it is missing, then set its modification time to now.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was touched
     */
    static async touch(options: PathOptions): Promise<void>;
    /**
     * Create a file when it is missing, then set its modification time to now.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was touched
     */
    static async touch(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`touch: unsupported arguments`);
              })();
        await withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).touch(options));
    }

    /**
     * Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.
     *
     * @param path The input file path.
     *
     * @returns The file was touched
     */
    static touchSync(path: string): void;
    /**
     * Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was touched
     */
    static touchSync(options: PathOptions): void;
    /**
     * Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was touched
     */
    static touchSync(...args: unknown[]): void {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`touchSync: unsupported arguments`);
              })();
        syncIOExec({ ...options, op: 'IO.touchSync' });
    }

    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(path: string, content: string): Promise<IoWriteTextResult>;
    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(options: IoWriteTextOptions): Promise<IoWriteTextResult>;
    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(...args: unknown[]): Promise<IoWriteTextResult> {
        const options: IoWriteTextOptions =
            args.length === 1 && isIoWriteTextOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], content: args[1] } as IoWriteTextOptions)
            : (() => {
                  throw new TypeError(`writeString: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new IOAPI(this.configuration).writeString(options));
    }

    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static writeStringSync(path: string, content: string): IoWriteTextResult;
    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static writeStringSync(options: IoWriteTextOptions): IoWriteTextResult;
    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static writeStringSync(...args: unknown[]): IoWriteTextResult {
        const options: IoWriteTextOptions =
            args.length === 1 && isIoWriteTextOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], content: args[1] } as IoWriteTextOptions)
            : (() => {
                  throw new TypeError(`writeStringSync: unsupported arguments`);
              })();
        return syncIOExec({ ...options, op: 'IO.writeStringSync' }) as IoWriteTextResult;
    }
}
