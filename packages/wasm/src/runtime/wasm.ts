// Internal WASM loader and JSON bridge helpers shared by the Neutral runtime.
// The generated `wasm/osb_wasm.js` is a CommonJS module (wasm-bindgen
// `--target nodejs`). Loading it through the runtime's built-in module API
// avoids a static `node:` import so the module graph can still be inspected in
// browser-oriented builds.
import type * as Wasm from '../../wasm/osb_wasm.js';
import type { IOContext } from '../types/index.js';
import type { Json } from '../types/runtime.js';

interface NodeProcess {
  getBuiltinModule?: (id: string) => unknown;
  versions?: { node?: string };
}

interface NodeModuleApi {
  createRequire?: (url: string) => (id: string) => unknown;
}

interface NativeRuntimeHandle {
  exec(request: string): string;
  free(): void;
}

function loadWasm(): typeof Wasm {
  const proc = (globalThis as { process?: NodeProcess }).process;
  const moduleApi = proc?.getBuiltinModule?.('node:module') as NodeModuleApi | undefined;
  const require = moduleApi?.createRequire?.(import.meta.url);
  if (!require) {
    throw new Error(
      'The WASM runtime requires a Node-compatible host with process.getBuiltinModule.'
    );
  }
  // Source execution (`src/runtime/wasm.ts`) and the bundled output
  // (`dist/*.js`) sit at different depths relative to the generated `wasm/`
  // directory, so probe the package-relative locations instead of relying on
  // the bundler preserving a single source-relative path.
  const candidates = ['../../wasm/osb_wasm.js', '../wasm/osb_wasm.js', './wasm/osb_wasm.js'];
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

const wasm = loadWasm();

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
  const response = JSON.parse(wasm.exec(JSON.stringify(prepared))) as Json;
  return transformBridgeResponse(response);
}

/** Creates a new live WASM runtime handle. */
export function createNativeRuntime(width: number, height: number): NativeRuntimeHandle {
  const inner = new wasm.Runtime(width, height) as NativeRuntimeHandle;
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
