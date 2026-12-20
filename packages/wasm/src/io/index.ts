import { Stateless } from '../runtime/stateless/index.js';
import type {
  BytesWriteResult,
  IO,
  IOEntry,
  IOFileHost,
  IOStat,
  TextWriteResult,
} from '../types/index.js';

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
    }) as { content: number[]; filepath: string; written?: boolean };
    return {
      content: Uint8Array.from(result.content),
      filepath: result.filepath,
      written: result.written ?? false,
    };
  }

  writeText(path: string, contents: string): TextWriteResult {
    const result = Stateless.IO.writeString({
      path,
      content: contents,
    }) as { content: string; filepath: string; written?: boolean };
    return {
      content: result.content,
      filepath: result.filepath,
      written: result.written ?? false,
    };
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

  stat(path: string): IOStat {
    return Stateless.IO.stat({ path }) as unknown as IOStat;
  }

  modifiedTime(path: string): number {
    return (Stateless.IO.modifiedTime({ path }) as { value: number }).value;
  }

  setModifiedTime(path: string, modifiedMs?: number): void {
    Stateless.IO.setModifiedTime(modifiedMs === undefined ? { path } : { path, modifiedMs });
  }

  touch(path: string): void {
    Stateless.IO.touch({ path });
  }

  listEntries(path: string, recursive = false): IOEntry[] {
    return (Stateless.IO.listEntries({ path, recursive }) as unknown as { entries: IOEntry[] })
      .entries;
  }

  append(path: string, bytes: Uint8Array): void {
    Stateless.IO.append({ path, content: Array.from(bytes) });
  }

  appendText(path: string, contents: string): void {
    Stateless.IO.appendString({ path, content: contents });
  }

  removeDir(path: string): void {
    Stateless.IO.removeDir({ path });
  }

  absolute(path: string): string {
    return stringValue(Stateless.IO.absolute({ path }));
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
