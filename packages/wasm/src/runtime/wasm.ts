// Internal WASM loader and JSON bridge helpers shared by the Neutral runtime.
// The generated `wasm/osb_wasm.js` and `wasm-compat/osb_wasm.js` are CommonJS
// modules (wasm-bindgen `--target nodejs`), loaded on the first runtime call
// through a `require` resolved for the host (`./require.ts`): Node 22.3+ needs no
// static `node:` import, and older Node hosts such as Adobe CEP panels use their
// CommonJS `require`.
import type * as Wasm from '../../wasm/osb_wasm.js';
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

/**
 * The WASM build the runtime loads: `full` (the default, Node 17+) or `compat`
 * (WebAssembly 1.0 only, for older engines such as Adobe CEP 10's Node 12).
 */
export type WasmBuild = 'full' | 'compat';

let selectedBuild: WasmBuild = 'full';
let loaded: { build: WasmBuild; module: typeof Wasm } | undefined;

/**
 * Selects the WASM build. `@tochii/osb-sdk-wasm/compat` calls this with
 * `'compat'`; the build is loaded on the first runtime call, so it can no longer
 * change once a call has been made.
 */
export function selectWasmBuild(build: WasmBuild): void {
  if (loaded && loaded.build !== build) {
    throw new Error(
      `The ${loaded.build} osbTK WASM build is already loaded; select the ${build} build before the first runtime call.`
    );
  }
  selectedBuild = build;
}

/** The WASM build the runtime uses (or will load on its first call). */
export function wasmBuild(): WasmBuild {
  return loaded?.build ?? selectedBuild;
}

function loadWasm(build: WasmBuild): typeof Wasm {
  const scope = globalThis as WasmScope;
  if (scope.__osbtk_wasm) return scope.__osbtk_wasm;
  // `import.meta` is empty in the CommonJS build, where the module's own
  // `require` already resolves relative to this file.
  const require = nodeRequire((import.meta as { url?: string }).url);
  if (!require) {
    throw new Error(
      'The WASM runtime requires a Node host (Node 17+ for the full build; Node 12+ for `@tochii/osb-sdk-wasm/compat`, including an Adobe CEP panel with Node enabled).'
    );
  }
  // Source execution (`src/runtime/wasm.ts`) and the bundled output
  // (`dist/*.js`) sit at different depths relative to the generated build
  // directories, so probe the package-relative locations instead of relying on
  // the bundler preserving a single source-relative path. A bundle that ships
  // `osb_wasm.js` elsewhere sets `__osbtk_wasm_path`.
  const dir = build === 'full' ? 'wasm' : 'wasm-compat';
  const candidates = [
    ...(scope.__osbtk_wasm_path ? [scope.__osbtk_wasm_path] : []),
    `../../${dir}/osb_wasm.js`,
    `../${dir}/osb_wasm.js`,
    `./${dir}/osb_wasm.js`,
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
    `Unable to load the ${build} osbTK WASM runtime from ${candidates.join(', ')}: ${String(lastError)}`
  );
}

function wasm(): typeof Wasm {
  if (!loaded) loaded = { build: selectedBuild, module: loadWasm(selectedBuild) };
  return loaded.module;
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
