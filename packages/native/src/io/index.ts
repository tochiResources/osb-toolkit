import { Stateless } from '../runtime/stateless/index.js';

/** The result of writing raw bytes to a file. */
export interface BytesWriteResult {
  /** The bytes that were written. */
  content: Uint8Array;
  /** The resolved path; reduced to the base name in a browser host. */
  filepath: string;
}

/** The result of writing UTF-8 text to a file. */
export interface TextWriteResult {
  /** The text that was written. */
  content: string;
  /** The resolved path; reduced to the base name in a browser host. */
  filepath: string;
}

/**
 * The file-operations library (`osb-core`): the toolkit's filesystem API.
 * Every context-specific implementation (`NodeIO`, `BrowserIO`) shares this
 * implementation through {@link StatelessIO}; only the installed WASM host
 * differs between contexts.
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

function stringValue(value: unknown): string {
  return (value as { value: string }).value;
}

/**
 * Shared stateless IO implementation over the generated WASM bridge API.
 * Subclasses only install their context-specific host in the constructor.
 */
export abstract class StatelessIO implements IO {
  protected constructor() {
    this.installHost();
  }

  /** Installs this IO context's host into `globalThis.__osbtk_io`. */
  protected abstract installHost(): void;

  environment(): string {
    return stringValue(Stateless.IO.environment());
  }

  installGlobalHost(): string {
    return stringValue(Stateless.IO.installGlobalHost());
  }

  read(path: string): Uint8Array {
    const result = Stateless.IO.read({ path }) as { content: number[] };
    return Uint8Array.from(result.content);
  }

  readText(path: string): string {
    return stringValue(Stateless.IO.readString({ path }));
  }

  write(path: string, bytes: Uint8Array): BytesWriteResult {
    const result = Stateless.IO.write({
      path,
      content: Array.from(bytes),
    }) as { content: number[]; filepath: string };
    return { content: Uint8Array.from(result.content), filepath: result.filepath };
  }

  writeText(path: string, contents: string): TextWriteResult {
    return Stateless.IO.writeString({
      path,
      content: contents,
    }) as TextWriteResult;
  }

  exists(path: string): boolean {
    return (Stateless.IO.exists({ path }) as { value: boolean }).value;
  }

  isFile(path: string): boolean {
    return (Stateless.IO.isFile({ path }) as { value: boolean }).value;
  }

  isDir(path: string): boolean {
    return (Stateless.IO.isDir({ path }) as { value: boolean }).value;
  }

  fileSize(path: string): number {
    return (Stateless.IO.fileSize({ path }) as { value: number }).value;
  }

  list(path: string): string[] {
    return (Stateless.IO.list({ path }) as { entries: string[] }).entries;
  }

  createDirAll(path: string): void {
    Stateless.IO.createDirAll({ path });
  }

  copy(from: string, to: string): void {
    Stateless.IO.copy({ from, to });
  }

  rename(from: string, to: string): void {
    Stateless.IO.rename({ from, to });
  }

  removeFile(path: string): void {
    Stateless.IO.removeFile({ path });
  }

  removeDirAll(path: string): void {
    Stateless.IO.removeDirAll({ path });
  }
}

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

/** Installs a host object into the well-known global bridge slot. */
export function setGlobalIOHost(host: IOFileHost, environment?: 'node' | 'browser'): void {
  const scope = globalThis as Record<string, unknown>;
  scope.__osbtk_io = host;
  if (environment) {
    scope.__osbtk_io_environment = environment;
  }
}
