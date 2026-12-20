// Internal WASM loader and JSON bridge helpers shared by the Neutral runtime.
// The generated `wasm/osb_wasm.js` is a CommonJS module (wasm-bindgen
// `--target nodejs`), loaded on the first runtime call
// through a `require` resolved for the host (`./require.ts`): Node 22.3+ needs no
// static `node:` import, and older Node hosts such as Adobe CEP panels use their
// CommonJS `require`.
import type * as Wasm from '../../wasm/osb_wasm.js';
import type { MediaInfo, StoryboardVideoFrames } from '../media/types.js';
import type { IOContext } from '../types/index.js';
import type { Json } from '../types/runtime.js';
import { nodeRequire } from './require.js';

interface WasmScope {
  /** A preloaded `osb_wasm.js` module (for bundles that ship it elsewhere). */
  __osbtk_wasm?: typeof Wasm;
  /** The absolute path of `osb_wasm.js` (for bundles that ship it elsewhere). */
  __osbtk_wasm_path?: string;
}

interface NativeRuntimeHandle {
  exec(request: string): string;
  free(): void;
}

let loaded: typeof Wasm | undefined;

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
  // Source execution (`src/runtime/wasm.ts`) and the bundled output
  // (`dist/*.js`) sit at different depths relative to the generated `wasm/`
  // directory, so probe the package-relative locations instead of relying on
  // the bundler preserving a single source-relative path. A bundle that ships
  // `osb_wasm.js` elsewhere sets `__osbtk_wasm_path`.
  const candidates = [
    ...(scope.__osbtk_wasm_path ? [scope.__osbtk_wasm_path] : []),
    '../../wasm/osb_wasm.js',
    '../wasm/osb_wasm.js',
    './wasm/osb_wasm.js',
  ];
  let lastError: unknown;
  for (const candidate of candidates) {
    try {
      return require(candidate) as typeof Wasm;
    } catch (error) {
      lastError = error;
    }
  }
  throw new Error(
    `Unable to load the osbTK WASM runtime from ${candidates.join(', ')}: ${String(lastError)}`
  );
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

/** Runs a raw JSON bridge request against the stateless WASM runtime. */
export function invoke(request: Json): Json {
  const prepared = prepareBridgeRequest(request);
  const response = JSON.parse(wasm().exec(JSON.stringify(prepared))) as Json;
  return transformBridgeResponse(response);
}

/** Creates a new live WASM runtime handle. */
export function createNativeRuntime(width: number, height: number): NativeRuntimeHandle {
  const inner = new (wasm().Runtime)(width, height) as NativeRuntimeHandle;
  return {
    exec(request: string): string {
      const parsed = JSON.parse(request) as Json;
      const prepared = prepareBridgeRequest(parsed);
      const response = JSON.parse(inner.exec(JSON.stringify(prepared))) as Json;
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
