export type { Disposable, Json, StatelessRequest } from './runtime.js';

/**
 * The resolved WASM filesystem context: an explicit Node or browser host, or
 * automatic detection of the current runtime.
 */
export type IOContext = 'node' | 'browser' | 'auto';

/** The result of writing raw bytes to a file. */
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
}
