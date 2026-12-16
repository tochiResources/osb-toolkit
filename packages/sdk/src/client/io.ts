import type {
  BytesWriteResult,
  IO as NativeIOContract,
  TextWriteResult,
} from '@tochii/osb-toolkit-native/types';

import { resolveIO } from '../lib/bridge';

export type {
  BytesWriteResult,
  IOFileHost,
  TextWriteResult,
} from '@tochii/osb-toolkit-native/types';

/** Resolves and installs the shared host-backed filesystem implementation. */
function host(): NativeIOContract {
  return resolveIO();
}

/**
 * The stateless file-operations library (`osb-core`): the toolkit's filesystem
 * API. Every method resolves the shared host-backed IO instance, so the class
 * matches the other stateless SDK clients and cannot be instantiated.
 */
export abstract class IO {
  /** The detected host environment. */
  static environment(): string {
    return host().environment();
  }

  /** Installs a filesystem host from `globalThis.__osbtk_io`, if present. */
  static installGlobalHost(): string {
    return host().installGlobalHost();
  }

  /** Reads a file into a byte array. */
  static read(path: string): Uint8Array {
    return host().read(path);
  }

  /** Reads a file into a UTF-8 string. */
  static readText(path: string): string {
    return host().readText(path);
  }

  /** Writes bytes to a file. */
  static write(path: string, bytes: Uint8Array): BytesWriteResult {
    return host().write(path, bytes);
  }

  /** Writes a UTF-8 string to a file. */
  static writeText(path: string, contents: string): TextWriteResult {
    return host().writeText(path, contents);
  }

  /** Whether a path exists. */
  static exists(path: string): boolean {
    return host().exists(path);
  }

  /** Whether a path is a regular file. */
  static isFile(path: string): boolean {
    return host().isFile(path);
  }

  /** Whether a path is a directory. */
  static isDir(path: string): boolean {
    return host().isDir(path);
  }

  /** The size of a file in bytes. */
  static fileSize(path: string): number {
    return host().fileSize(path);
  }

  /** Lists a directory's entry names, sorted. */
  static list(path: string): string[] {
    return host().list(path);
  }

  /** Creates a directory and any missing parents. */
  static createDirAll(path: string): void {
    host().createDirAll(path);
  }

  /** Copies a file. */
  static copy(from: string, to: string): void {
    host().copy(from, to);
  }

  /** Renames (or moves) a file. */
  static rename(from: string, to: string): void {
    host().rename(from, to);
  }

  /** Removes a file. */
  static removeFile(path: string): void {
    host().removeFile(path);
  }

  /** Removes a directory and everything inside it. */
  static removeDirAll(path: string): void {
    host().removeDirAll(path);
  }
}
