export type { Disposable, Json, StatelessRequest } from './runtime.js';

/**
 * The resolved WASM filesystem context: an explicit Node or browser host, or
 * automatic detection of the current runtime.
 */
export type IOContext = 'node' | 'browser' | 'auto';

/** What a path is, its size and its timestamps. Times are milliseconds since the
 * Unix epoch; a time the file system or host does not record is left out.
 */
export interface IOStat {
    isFile: boolean;
    isDir: boolean;
    /** Whether the path itself is a symbolic link (the rest describes its target). */
    isSymlink: boolean;
    /** The size in bytes (`0` for directories). */
    size: number;
    modifiedMs?: number;
    createdMs?: number;
    accessedMs?: number;
    readonly: boolean;
}

/** A directory entry with its stat, as `IO.listEntries` returns it. */
export interface IOEntry {
    /** The path relative to the listed directory, with `/` separators. */
    path: string;
    name: string;
    stat: IOStat;
}

/** What an `IOFileHost.stat` returns: `IOStat` with the host's time field names. */
export interface IOHostStat {
    isFile: boolean;
    isDir: boolean;
    isSymlink?: boolean;
    size: number;
    mtimeMs?: number;
    birthtimeMs?: number;
    atimeMs?: number;
    readonly?: boolean;
}

export interface BytesWriteResult {
    /** The bytes that were written. */
    content: Uint8Array;
    /** The resolved path; reduced to the base name in a browser host. */
    filepath: string;
    /** Whether the bytes were persisted to the native filesystem. */
    written: boolean;
}

/** The result of writing UTF-8 text to a file. */
export interface TextWriteResult {
    /** The text that was written. */
    content: string;
    /** The resolved path; reduced to the base name in a browser host. */
    filepath: string;
    /** Whether the text was persisted to the native filesystem. */
    written: boolean;
}

/** A source of raw bytes: an `ArrayBuffer` or any view over one (`Uint8Array`, Node `Buffer`, ...). */
export type IOBufferSource = ArrayBuffer | ArrayBufferView;

/** A stream-like byte source accepted by the async `write`/`append` operations. */
export type IOStreamSource =
    | ReadableStream<Uint8Array>
    | AsyncIterable<IOBufferSource>
    | Iterable<IOBufferSource>
    | Blob;

/** Data accepted by the async `write`/`append` operations. */
export type IODataSource = string | IOBufferSource | IOStreamSource;

/** Data accepted by the synchronous `*Sync` write operations. */
export type IOSyncDataSource = string | IOBufferSource | Iterable<IOBufferSource>;

/** One event/chunk of a stream session. */
export interface IOStreamChunk {
    /** The bytes in this chunk. */
    content: Uint8Array;
    /** Whether the stream reached its end. */
    done: boolean;
}

/**
 * One file-type filter offered by a native file picker (`IO.pickFile` and
 * friends). Extensions such as `png`, `.jpg` or `*`; an empty list matches
 * all files.
 */
export interface IOPickerFilter {
    /** The label shown in the picker's file-type menu. */
    name: string;
    /** The extensions matched by the filter (empty matches all files). */
    extensions?: string[];
}

/** Options for a native file, folder or save picker dialog. */
export interface IOPickerOptions {
    /** The dialog title (the host default when omitted). */
    title?: string | null;
    /** The directory shown initially when it exists. */
    initialDirectory?: string | null;
    /** File-type filters (ignored by folder pickers). */
    filters?: IOPickerFilter[] | null;
    /** Suggested file name shown by save pickers (ignored by open pickers). */
    suggestedName?: string | null;
}

/**
 * The file-operations library (`osb-core`): the toolkit's filesystem API.
 * Every context-specific implementation shares this interface; only the
 * installed WASM host differs between contexts.
 *
 * IO follows the Node `fs` convention: every operation is asynchronous by
 * default, and the synchronous variant carries a `Sync` suffix. Sync methods
 * transform the bridge's byte payloads into the operation's expected data type
 * synchronously (`Uint8Array`, `ArrayBuffer`, `Blob`, `ReadableStream`), so
 * they work inside the synchronous Rust/WASM call boundary.
 */
export interface IO {
    /** The detected host environment. */
    environment(): Promise<string>;
    /** The detected host environment, synchronously. */
    environmentSync(): string;
    /** Installs a filesystem host from `globalThis.__osbtk_io`, if present. */
    installGlobalHost(): Promise<string>;
    /** Installs a filesystem host from `globalThis.__osbtk_io`, synchronously. */
    installGlobalHostSync(): string;
    /** Reads a file into raw bytes. */
    read(path: string): Promise<Uint8Array>;
    /** Reads a file into raw bytes, synchronously. */
    readSync(path: string): Uint8Array;
    /** Reads a file into an owned `ArrayBuffer`. */
    readBuffer(path: string): Promise<ArrayBuffer>;
    /** Reads a file into an owned `ArrayBuffer`, synchronously. */
    readBufferSync(path: string): ArrayBuffer;
    /** Reads a file as a `Blob` (inferring its media type from the path when omitted). */
    readBlob(path: string, type?: string): Promise<Blob>;
    /** Reads a file as a `Blob`, synchronously. */
    readBlobSync(path: string, type?: string): Blob;
    /** Reads a file into a UTF-8 string. */
    readText(path: string): Promise<string>;
    /** Reads a file into a UTF-8 string, synchronously. */
    readTextSync(path: string): string;
    /** Opens a `ReadableStream` over a file's bytes. */
    readStream(path: string): Promise<ReadableStream<Uint8Array>>;
    /** Opens a `ReadableStream` over a file's bytes, synchronously. */
    readStreamSync(path: string): ReadableStream<Uint8Array>;
    /** Writes bytes, text or a stream/blob to a file. */
    write(path: string, data: IODataSource): Promise<BytesWriteResult>;
    /** Writes synchronously available data to a file. */
    writeSync(path: string, data: IOSyncDataSource): BytesWriteResult;
    /** Writes an `ArrayBuffer` or view to a file. */
    writeBuffer(path: string, buffer: IOBufferSource): Promise<BytesWriteResult>;
    /** Writes an `ArrayBuffer` or view to a file, synchronously. */
    writeBufferSync(path: string, buffer: IOBufferSource): BytesWriteResult;
    /** Writes a `Blob` to a file. */
    writeBlob(path: string, blob: Blob): Promise<BytesWriteResult>;
    /** Writes a `Blob` to a file synchronously (throws: Blob contents are asynchronous). */
    writeBlobSync(path: string, blob: Blob): BytesWriteResult;
    /** Writes a UTF-8 string to a file. */
    writeText(path: string, contents: string): Promise<TextWriteResult>;
    /** Writes a UTF-8 string to a file, synchronously. */
    writeTextSync(path: string, contents: string): TextWriteResult;
    /** Writes a readable stream, async iterable, iterable or blob to a file. */
    writeStream(path: string, source: IOStreamSource): Promise<BytesWriteResult>;
    /** Writes a synchronous iterable or buffer to a file. */
    writeStreamSync(path: string, source: IOSyncDataSource): BytesWriteResult;
    /** Whether a path exists. */
    exists(path: string): Promise<boolean>;
    /** Whether a path exists, synchronously. */
    existsSync(path: string): boolean;
    /** Whether a path is a regular file. */
    isFile(path: string): Promise<boolean>;
    /** Whether a path is a regular file, synchronously. */
    isFileSync(path: string): boolean;
    /** Whether a path is a directory. */
    isDir(path: string): Promise<boolean>;
    /** Whether a path is a directory, synchronously. */
    isDirSync(path: string): boolean;
    /** The size of a file in bytes. */
    fileSize(path: string): Promise<number>;
    /** The size of a file in bytes, synchronously. */
    fileSizeSync(path: string): number;
    /** Lists a directory's entry names, sorted. */
    list(path: string): Promise<string[]>;
    /** Lists a directory's entry names, sorted, synchronously. */
    listSync(path: string): string[];
    /** Creates a directory and any missing parents. */
    createDirAll(path: string): Promise<void>;
    /** Creates a directory and any missing parents, synchronously. */
    createDirAllSync(path: string): void;
    /** Copies a file. */
    copy(from: string, to: string): Promise<void>;
    /** Copies a file, synchronously. */
    copySync(from: string, to: string): void;
    /** Renames (or moves) a file. */
    rename(from: string, to: string): Promise<void>;
    /** Renames (or moves) a file, synchronously. */
    renameSync(from: string, to: string): void;
    /** Removes a file. */
    removeFile(path: string): Promise<void>;
    /** Removes a file, synchronously. */
    removeFileSync(path: string): void;
    /** Removes a directory and everything inside it. */
    removeDirAll(path: string): Promise<void>;
    /** Removes a directory and everything inside it, synchronously. */
    removeDirAllSync(path: string): void;
    /** The type, size and timestamps of a path. */
    stat(path: string): Promise<IOStat>;
    /** The type, size and timestamps of a path, synchronously. */
    statSync(path: string): IOStat;
    /** When a path was last modified, in milliseconds since the Unix epoch. */
    modifiedTime(path: string): Promise<number>;
    /** When a path was last modified, in milliseconds since the Unix epoch, synchronously. */
    modifiedTimeSync(path: string): number;
    /** Sets when a file was last modified (default: now). */
    setModifiedTime(path: string, modifiedMs?: number): Promise<void>;
    /** Sets when a file was last modified (default: now), synchronously. */
    setModifiedTimeSync(path: string, modifiedMs?: number): void;
    /** Creates a file when it is missing and sets its modification time to now. */
    touch(path: string): Promise<void>;
    /** Creates a file when it is missing and sets its modification time to now, synchronously. */
    touchSync(path: string): void;
    /** A directory's entries with their stats, sorted by path; optionally recursive. */
    listEntries(path: string, recursive?: boolean): Promise<IOEntry[]>;
    /** A directory's entries with their stats, sorted by path; optionally recursive, synchronously. */
    listEntriesSync(path: string, recursive?: boolean): IOEntry[];
    /** Appends bytes, text or a stream/blob to a file, creating it when missing. */
    append(path: string, data: IODataSource): Promise<void>;
    /** Appends synchronously available data to a file, creating it when missing. */
    appendSync(path: string, data: IOSyncDataSource): void;
    /** Appends an `ArrayBuffer` or view to a file, creating it when missing. */
    appendBuffer(path: string, buffer: IOBufferSource): Promise<void>;
    /** Appends an `ArrayBuffer` or view to a file, creating it when missing, synchronously. */
    appendBufferSync(path: string, buffer: IOBufferSource): void;
    /** Appends a `Blob` to a file, creating it when missing. */
    appendBlob(path: string, blob: Blob): Promise<void>;
    /** Appends a `Blob` to a file synchronously (throws: Blob contents are asynchronous). */
    appendBlobSync(path: string, blob: Blob): void;
    /** Appends UTF-8 text to a file, creating it when missing. */
    appendText(path: string, contents: string): Promise<void>;
    /** Appends UTF-8 text to a file, creating it when missing, synchronously. */
    appendTextSync(path: string, contents: string): void;
    /** Appends a stream's bytes to a file, creating it when missing. */
    appendStream(path: string, source: IOStreamSource): Promise<void>;
    /** Appends a synchronous iterable's bytes to a file, creating it when missing. */
    appendStreamSync(path: string, source: IOSyncDataSource): void;
    /** Removes an empty directory. */
    removeDir(path: string): Promise<void>;
    /** Removes an empty directory, synchronously. */
    removeDirSync(path: string): void;
    /** The absolute, normalized form of a path. */
    absolute(path: string): Promise<string>;
    /** The absolute, normalized form of a path, synchronously. */
    absoluteSync(path: string): string;
    /** Opens a chunked read stream session and returns its id. */
    openReadStream(path: string): Promise<string>;
    /** Opens a chunked read stream session and returns its id, synchronously. */
    openReadStreamSync(path: string): string;
    /** Reads the next chunk from an open read stream session. */
    readStreamChunk(id: string, maxBytes?: number): Promise<IOStreamChunk>;
    /** Reads the next chunk from an open read stream session, synchronously. */
    readStreamChunkSync(id: string, maxBytes?: number): IOStreamChunk;
    /** Closes an open read stream session. */
    closeReadStream(id: string): Promise<void>;
    /** Closes an open read stream session, synchronously. */
    closeReadStreamSync(id: string): void;
    /** Opens a chunked write stream session and returns its id. */
    openWriteStream(path: string): Promise<string>;
    /** Opens a chunked write stream session and returns its id, synchronously. */
    openWriteStreamSync(path: string): string;
    /** Appends a chunk to an open write stream session. */
    writeStreamChunk(id: string, chunk: IOBufferSource): Promise<void>;
    /** Appends a chunk to an open write stream session, synchronously. */
    writeStreamChunkSync(id: string, chunk: IOBufferSource): void;
    /** Closes an open write stream session and returns the persisted write result. */
    closeWriteStream(id: string): Promise<BytesWriteResult>;
    /** Closes an open write stream session, synchronously. */
    closeWriteStreamSync(id: string): BytesWriteResult;
    /** Discards an open stream session without persisting a write stream. */
    cancelStream(id: string): Promise<void>;
    /** Discards an open stream session without persisting a write stream, synchronously. */
    cancelStreamSync(id: string): void;
    /** The temporary directory of the active host (`/tmp` in a browser/memory host). */
    tempDir(): Promise<string>;
    /** The temporary directory of the active host, synchronously. */
    tempDirSync(): string;
    /** A unique, uncreated path inside the temporary directory. */
    tempPath(prefix?: string): Promise<string>;
    /** A unique, uncreated path inside the temporary directory, synchronously. */
    tempPathSync(prefix?: string): string;
    /** Creates and returns a unique temporary directory. */
    createTempDir(prefix?: string): Promise<string>;
    /** Creates and returns a unique temporary directory, synchronously. */
    createTempDirSync(prefix?: string): string;
    /** Opens the host's native file picker for one file, returning the chosen paths (empty on cancel). */
    pickFile(options?: IOPickerOptions): Promise<string[]>;
    /** Opens the host's native file picker for one file, synchronously. */
    pickFileSync(options?: IOPickerOptions): string[];
    /** Opens the host's native file picker for one or more files. */
    pickFiles(options?: IOPickerOptions): Promise<string[]>;
    /** Opens the host's native file picker for one or more files, synchronously. */
    pickFilesSync(options?: IOPickerOptions): string[];
    /** Opens the host's native folder picker for one folder, returning the chosen paths (empty on cancel). */
    pickFolder(options?: IOPickerOptions): Promise<string[]>;
    /** Opens the host's native folder picker for one folder, synchronously. */
    pickFolderSync(options?: IOPickerOptions): string[];
    /** Opens the host's native folder picker for one or more folders. */
    pickFolders(options?: IOPickerOptions): Promise<string[]>;
    /** Opens the host's native folder picker for one or more folders, synchronously. */
    pickFoldersSync(options?: IOPickerOptions): string[];
    /** Opens the host's native save picker for one file, returning the chosen path (empty on cancel). */
    saveFile(options?: IOPickerOptions): Promise<string[]>;
    /** Opens the host's native save picker for one file, synchronously. */
    saveFileSync(options?: IOPickerOptions): string[];
}

/** The host bridge a context installs for WASM file operations. */
export interface IOFileHost {
    read(path: string): Uint8Array;
    write(path: string, bytes: Uint8Array): void;
    exists(path: string): boolean;
    isFile(path: string): boolean;
    isDir(path: string): boolean;
    fileSize(path: string): number;
    list(path: string): string[];
    createDirAll(path: string): void;
    removeFile(path: string): void;
    removeDirAll(path: string): void;
    copy(from: string, to: string): void;
    rename(from: string, to: string): void;
    /** Optional: a path's stat with times; without it the bridge reports no times. */
    stat?(path: string): IOHostStat;
    /** Optional: sets a file's modification time in milliseconds since the Unix epoch. */
    setModified?(path: string, modifiedMs: number): void;
    /** Optional: the host's temporary directory (Node's `os.tmpdir()`); defaults to `/tmp`. */
    tempDir?(): string;
}
