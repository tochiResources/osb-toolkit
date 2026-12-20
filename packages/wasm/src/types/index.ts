export type { Disposable, Json, StatelessRequest } from './runtime.js';

/**
 * The resolved WASM filesystem context: an explicit Node or browser host, or
 * automatic detection of the current runtime.
 */
export type IOContext = 'node' | 'browser' | 'auto';

/** The result of writing raw bytes to a file. */
/**
 * What a path is, its size and its timestamps. Times are milliseconds since the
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

/**
 * The file-operations library (`osb-core`): the toolkit's filesystem API.
 * Every context-specific implementation shares this interface; only the
 * installed WASM host differs between contexts.
 */
export interface IO {
  /** The detected host environment. */
  environment(): string;
  /** Installs a filesystem host from `globalThis.__osbtk_io`, if present. */
  installGlobalHost(): string;
  /** Reads a file into a byte array. */
  read(path: string): Uint8Array;
  /** Reads a file into a UTF-8 string. */
  readText(path: string): string;
  /** Writes bytes to a file. */
  write(path: string, bytes: Uint8Array): BytesWriteResult;
  /** Writes a UTF-8 string to a file. */
  writeText(path: string, contents: string): TextWriteResult;
  /** Whether a path exists. */
  exists(path: string): boolean;
  /** Whether a path is a regular file. */
  isFile(path: string): boolean;
  /** Whether a path is a directory. */
  isDir(path: string): boolean;
  /** The size of a file in bytes. */
  fileSize(path: string): number;
  /** Lists a directory's entry names, sorted. */
  list(path: string): string[];
  /** Creates a directory and any missing parents. */
  createDirAll(path: string): void;
  /** Copies a file. */
  copy(from: string, to: string): void;
  /** Renames (or moves) a file. */
  rename(from: string, to: string): void;
  /** Removes a file. */
  removeFile(path: string): void;
  /** Removes a directory and everything inside it. */
  removeDirAll(path: string): void;
  /** The type, size and timestamps of a path. */
  stat(path: string): IOStat;
  /** When a path was last modified, in milliseconds since the Unix epoch. */
  modifiedTime(path: string): number;
  /** Sets when a file was last modified (default: now). */
  setModifiedTime(path: string, modifiedMs?: number): void;
  /** Creates a file when it is missing and sets its modification time to now. */
  touch(path: string): void;
  /** A directory's entries with their stats, sorted by path; optionally recursive. */
  listEntries(path: string, recursive?: boolean): IOEntry[];
  /** Appends bytes to a file, creating it when missing. */
  append(path: string, bytes: Uint8Array): void;
  /** Appends UTF-8 text to a file, creating it when missing. */
  appendText(path: string, contents: string): void;
  /** Removes an empty directory. */
  removeDir(path: string): void;
  /** The absolute, normalized form of a path. */
  absolute(path: string): string;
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
}
