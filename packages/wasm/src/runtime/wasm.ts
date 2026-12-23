// Internal WASM loader and JSON bridge helpers shared by the Neutral runtime.
// The generated `wasm/osb_wasm.js` is a CommonJS module (wasm-bindgen
// `--target nodejs`), loaded on the first runtime call
// through a `require` resolved for the host (`./require.ts`): Node 22.3+ needs no
// static `node:` import, older Node ESM loads `node:module` at startup, and
// CommonJS/CEP hosts use their own `require`.
import type * as Wasm from '../../wasm/osb_wasm.js';
import type { MediaInfo, StoryboardVideoFrames } from '../media/types.js';
import type { IOContext } from '../types/index.js';
import type { Json } from '../types/runtime.js';
import {
  parseProgressEvent,
  reportHostProgress,
  type ProgressCallback,
} from './progress.js';
import { nodeRequire } from './require.js';

interface WasmScope {
  /** A preloaded `osb_wasm.js` module (for bundles that ship it elsewhere). */
  __osbtk_wasm?: typeof Wasm;
  /** The absolute path of `osb_wasm.js` (for bundles that ship it elsewhere). */
  __osbtk_wasm_path?: string;
  /** The absolute path of the async `osb_wasm_async.js` loader. */
  __osbtk_wasm_async_path?: string;
}

type AsyncWasmModule = typeof Wasm & {
  /** The async initializer exported by the patched `osb_wasm_async.js`. */
  __osbtk_async_init?: () => Promise<unknown>;
  /** Alias for the async initializer. */
  init?: () => Promise<unknown>;
};

interface NativeRuntimeHandle {
  exec(request: string, onProgress?: ProgressCallback): string;
  free(): void;
}

interface WasmBlobModule {
  execBlob?(request: string, input: Uint8Array): { meta: string; bytes: Uint8Array };
}

interface WasmProgressModule {
  execWithProgress?(request: string, callback: (eventJson: string) => void): string;
}

interface WasmRuntimeHandle {
  exec(request: string): string;
  execWithProgress?(request: string, callback: (eventJson: string) => void): string;
  free(): void;
}

let loaded: typeof Wasm | undefined;
let loadingAsync: Promise<void> | undefined;

function describeError(error: unknown): string {
  if (error instanceof Error) {
    return error.stack || error.message || String(error);
  }
  return String(error);
}

function candidateList(suffix: 'osb_wasm.js' | 'osb_wasm_async.js'): string[] {
  const scope = globalThis as WasmScope;
  const asyncCandidateFromSyncPath =
    suffix === 'osb_wasm_async.js' && scope.__osbtk_wasm_path
      ? scope.__osbtk_wasm_path.replace(/osb_wasm\.js$/, 'osb_wasm_async.js')
      : undefined;
  const configured =
    suffix === 'osb_wasm_async.js'
      ? [scope.__osbtk_wasm_async_path, asyncCandidateFromSyncPath]
      : [scope.__osbtk_wasm_path];
  // Source execution (`src/runtime/wasm.ts`) and the bundled output
  // (`dist/*.js`) sit at different depths relative to the generated `wasm/`
  // directory, so probe the package-relative locations instead of relying on
  // the bundler preserving a single source-relative path. A bundle that ships
  // the loader elsewhere sets `__osbtk_wasm_path` / `__osbtk_wasm_async_path`.
  return [
    ...new Set(
      [
        ...configured.filter((candidate): candidate is string => Boolean(candidate)),
        `../../wasm/${suffix}`,
        `../wasm/${suffix}`,
        `./wasm/${suffix}`,
      ].filter(Boolean)
    ),
  ];
}

function loadFailureMessage(candidates: string[], errors: unknown[], asyncLoader: boolean): string {
  const details = candidates
    .map((candidate, index) => `  - ${candidate}: ${describeError(errors[index])}`)
    .join('\n');
  const hint = asyncLoader
    ? 'Include osb_wasm_async.js next to osb_wasm.js, set globalThis.__osbtk_wasm_async_path, or preload globalThis.__osbtk_wasm with the initialized module.'
    : 'Include osb_wasm.js next to osb_wasm_bg.wasm, set globalThis.__osbtk_wasm_path, or preload globalThis.__osbtk_wasm.';
  return `Unable to load the osbTK WASM runtime${asyncLoader ? ' asynchronously' : ''}. Tried:\n${details}\n${hint}`;
}

function loadWasm(): typeof Wasm {
  const scope = globalThis as WasmScope;
  if (scope.__osbtk_wasm) return scope.__osbtk_wasm;
  // `import.meta` is empty in the CommonJS build, where the module's own
  // `require` already resolves relative to this file.
  const require = nodeRequire((import.meta as { url?: string }).url);
  if (!require) {
    throw new Error(
      'The WASM runtime requires a Node host (Node 12+, including an Adobe CEP panel with Node enabled).'
    );
  }
  const candidates = candidateList('osb_wasm.js');
  const errors: unknown[] = [];
  for (const candidate of candidates) {
    try {
      const module = require(candidate) as typeof Wasm;
      loaded = module;
      scope.__osbtk_wasm = module;
      return module;
    } catch (error) {
      errors.push(error);
    }
  }
  throw new Error(loadFailureMessage(candidates, errors, false), {
    cause: errors[errors.length - 1],
  });
}

/**
 * Loads and initializes the patched async WASM loader (`osb_wasm_async.js`).
 * It compiles the module with `WebAssembly.compile()` instead of the
 * synchronous `new WebAssembly.Module()` that blocks hosts such as Adobe CEP.
 */
export async function initializeWasm(): Promise<void> {
  if (loaded) return;
  const scope = globalThis as WasmScope;
  if (scope.__osbtk_wasm) {
    const preloaded = scope.__osbtk_wasm as AsyncWasmModule;
    const init = preloaded.__osbtk_async_init ?? preloaded.init;
    if (typeof init === 'function') {
      try {
        await init.call(preloaded);
      } catch (error) {
        throw new Error(
          `Failed to initialize the preloaded osbTK WASM runtime: ${describeError(error)}`,
          { cause: error }
        );
      }
    }
    loaded = preloaded;
    return;
  }
  if (loadingAsync) return loadingAsync;
  loadingAsync = (async () => {
    const require = nodeRequire((import.meta as { url?: string }).url);
    if (!require) {
      throw new Error(
        'The WASM runtime requires a Node host (Node 12+, including an Adobe CEP panel with Node enabled).'
      );
    }
    const candidates = candidateList('osb_wasm_async.js');
    const errors: unknown[] = [];
    for (const candidate of candidates) {
      let module: AsyncWasmModule;
      try {
        module = require(candidate) as AsyncWasmModule;
      } catch (error) {
        errors.push(error);
        continue;
      }
      try {
        const init = module.__osbtk_async_init ?? module.init;
        if (typeof init !== 'function') {
          throw new Error(
            `${candidate} does not export an async initializer (expected __osbtk_async_init or init)`
          );
        }
        await init.call(module);
        loaded = module as typeof Wasm;
        scope.__osbtk_wasm = module as typeof Wasm;
        return;
      } catch (error) {
        throw new Error(
          `Failed to initialize the osbTK WASM runtime from ${candidate}: ${describeError(error)}`,
          { cause: error }
        );
      }
    }
    throw new Error(loadFailureMessage(candidates, errors, true), {
      cause: errors[errors.length - 1],
    });
  })().finally(() => {
    loadingAsync = undefined;
  });
  return loadingAsync;
}

function wasm(): typeof Wasm {
  loaded ??= loadWasm();
  return loaded;
}

/** The filesystem context resolved by the JavaScript host. */
export function currentIOContext(): Exclude<IOContext, 'auto'> {
  const scope = globalThis as {
    __osbtk_io_environment?: string;
    process?: { versions?: { node?: string } };
  };
  if (scope.__osbtk_io_environment === 'node' || scope.__osbtk_io_environment === 'browser') {
    return scope.__osbtk_io_environment;
  }
  return scope.process?.versions?.node ? 'node' : 'browser';
}

/**
 * WASM has no native filesystem of its own: force the native libraries to the
 * memory filesystem context and let the installed Node/browser host perform
 * the actual I/O.
 */
export function prepareBridgeRequest(request: Json): Json {
  if (typeof request !== 'object' || request === null || Array.isArray(request)) {
    return request;
  }
  return { ...(request as Record<string, unknown>), filesystem: 'memory' };
}

/**
 * Transform a memory-context response into the Node/browser host filesystem
 * result. In the Node host a successful write is persisted to the real
 * filesystem, so `written` becomes `true`.
 */
export function transformBridgeResponse(response: Json): Json {
  if (typeof response !== 'object' || response === null || Array.isArray(response)) {
    return response;
  }
  const object = response as Record<string, unknown>;
  if (typeof object.written !== 'boolean') {
    return response;
  }
  const scope = globalThis as { __osbtk_io?: unknown };
  const persisted = scope.__osbtk_io != null && currentIOContext() === 'node';
  return { ...object, written: persisted };
}

const RAW_IO_OPS = new Set([
  'IO.read',
  'IO.readSync',
  'IO.readBuffer',
  'IO.readBufferSync',
  'IO.readBlob',
  'IO.readBlobSync',
  'IO.write',
  'IO.writeSync',
  'IO.writeBuffer',
  'IO.writeBufferSync',
  'IO.writeBlob',
  'IO.writeBlobSync',
  'IO.append',
  'IO.appendSync',
  'IO.appendBuffer',
  'IO.appendBufferSync',
  'IO.appendBlob',
  'IO.appendBlobSync',
  'IO.readStreamChunk',
  'IO.readStreamChunkSync',
  'IO.writeStreamChunk',
  'IO.writeStreamChunkSync',
  'IO.closeWriteStream',
  'IO.closeWriteStreamSync',
]);

function asBytes(value: unknown): Uint8Array<ArrayBuffer> | undefined {
  if (Array.isArray(value)) return Uint8Array.from(value as number[]);
  if (value instanceof Uint8Array) return Uint8Array.from(value);
  if (value instanceof ArrayBuffer) return new Uint8Array(value);
  if (ArrayBuffer.isView(value)) {
    return Uint8Array.from(
      new Uint8Array(value.buffer as ArrayBuffer, value.byteOffset, value.byteLength)
    );
  }
  return undefined;
}

/** Runs a raw JSON bridge request against the stateless WASM runtime. */
export function invoke(request: Json, onProgress?: ProgressCallback): Json {
  const fields =
    typeof request === 'object' && request !== null && !Array.isArray(request)
      ? { ...(request as Record<string, unknown>) }
      : undefined;
  const op = typeof fields?.op === 'string' ? fields.op : '';
  const embedded = fields?.onProgress;
  const progress =
    typeof onProgress === 'function'
      ? onProgress
      : typeof embedded === 'function'
        ? (embedded as ProgressCallback)
        : undefined;
  if (fields) delete fields.onProgress;
  if (fields && RAW_IO_OPS.has(op)) {
    let input = new Uint8Array();
    const content = fields.content;
    const bytes = asBytes(content);
    if (bytes !== undefined) input = bytes;
    delete fields.content;
    if (typeof fields.buffer === 'object' && fields.buffer !== null) {
      const buffer = fields.buffer as Record<string, unknown>;
      const bufferBytes = asBytes(buffer.content);
      if (bufferBytes !== undefined) input = bufferBytes;
      delete fields.buffer;
    }
    if (typeof fields.blob === 'object' && fields.blob !== null) {
      const blob = fields.blob as Record<string, unknown>;
      const blobBytes = asBytes(blob.content);
      if (blobBytes !== undefined) input = blobBytes;
      if (fields.mimeType === undefined && typeof blob.mimeType === 'string') {
        fields.mimeType = blob.mimeType;
      }
      delete fields.blob;
    }
    reportHostProgress(progress, op, 'start', 0, 1);
    const result = invokeBlob(fields, input);
    const meta =
      typeof result.meta === 'object' && result.meta !== null && !Array.isArray(result.meta)
        ? (result.meta as Record<string, unknown>)
        : {};
    reportHostProgress(progress, op, 'complete', 1, 1, undefined, true);
    if (op.includes('read') || op.includes('write') || op.includes('closeWriteStream')) {
      return { ...meta, content: Array.from(result.bytes) };
    }
    return meta;
  }
  const prepared = prepareBridgeRequest(fields ?? request);
  const module = wasm() as typeof Wasm & WasmProgressModule;
  let response: Json;
  if (progress && typeof module.execWithProgress === 'function') {
    const errors: unknown[] = [];
    const handler = (eventJson: string): void => {
      try {
        progress(parseProgressEvent(eventJson));
      } catch (error) {
        errors.push(error);
      }
    };
    response = JSON.parse(module.execWithProgress(JSON.stringify(prepared), handler)) as Json;
    if (errors.length > 0) throw errors[0];
  } else {
    if (progress) reportHostProgress(progress, op, 'start', 0, 1);
    response = JSON.parse(module.exec(JSON.stringify(prepared))) as Json;
    if (progress) reportHostProgress(progress, op, 'complete', 1, 1, undefined, true);
  }
  return transformBridgeResponse(response);
}

/**
 * Runs a byte-carrying IO request over the raw WASM transport, returning the
 * JSON metadata and the payload bytes separately.
 */
export function invokeBlob(request: Json, input: Uint8Array): { meta: Json; bytes: Uint8Array } {
  const prepared = prepareBridgeRequest(request);
  const module = wasm() as typeof Wasm & WasmBlobModule;
  if (typeof module.execBlob !== 'function') {
    throw new Error('The loaded WASM runtime does not expose the raw blob transport.');
  }
  const result = module.execBlob(JSON.stringify(prepared), input);
  return {
    meta: transformBridgeResponse(JSON.parse(result.meta) as Json),
    bytes: result.bytes,
  };
}

/** Creates a new live WASM runtime handle. */
export function createNativeRuntime(width: number, height: number): NativeRuntimeHandle {
  const inner = new (wasm().Runtime)(width, height) as WasmRuntimeHandle;
  return {
    exec(request: string, onProgress?: ProgressCallback): string {
      const parsed = JSON.parse(request) as Json;
      const prepared = prepareBridgeRequest(parsed);
      const errors: unknown[] = [];
      let response: Json;
      if (onProgress && typeof inner.execWithProgress === 'function') {
        const handler = (eventJson: string): void => {
          try {
            onProgress(parseProgressEvent(eventJson));
          } catch (error) {
            errors.push(error);
          }
        };
        response = JSON.parse(inner.execWithProgress(JSON.stringify(prepared), handler)) as Json;
      } else {
        response = JSON.parse(inner.exec(JSON.stringify(prepared))) as Json;
      }
      if (errors.length > 0) throw errors[0];
      return JSON.stringify(transformBridgeResponse(response));
    },
    free(): void {
      inner.free();
    },
  };
}

/**
 * Loads the native `StoryboardVideo` frame renderer for a
 * `Media.exportStoryboardVideo` request. The caller owns the frames and must
 * call `free()` when done.
 */
export function createStoryboardVideo(request: Json): StoryboardVideoFrames {
  const module = wasm();
  const inner = new module.StoryboardVideo(JSON.stringify(request));
  return {
    get frameCount(): number {
      return inner.frameCount;
    },
    get fps(): number {
      return inner.fps;
    },
    get width(): number {
      return inner.width;
    },
    get height(): number {
      return inner.height;
    },
    render(index: number): Uint8Array {
      return inner.render(index);
    },
    webSettings(): string {
      return inner.webSettings();
    },
    ffmpegArgs(): string {
      return inner.ffmpegArgs();
    },
    free(): void {
      inner.free();
    },
  };
}

/** The `ffprobe` arguments for a media path (`probeArgs` from the WASM module). */
export function mediaProbeArgs(path: string): string[] {
  return JSON.parse(wasm().probeArgs(path)) as string[];
}

/** Reads `ffprobe`'s JSON output into a `MediaInfo` (`parseProbe` from WASM). */
export function parseMediaProbe(json: string): MediaInfo {
  return JSON.parse(wasm().parseProbe(json)) as MediaInfo;
}
