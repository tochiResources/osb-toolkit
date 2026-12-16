// Internal WASM loader and JSON bridge helpers shared by the Neutral runtime.
// The generated `wasm/osb_wasm.js` is a CommonJS module (wasm-bindgen
// `--target nodejs`). Loading it through the runtime's built-in module API
// avoids a static `node:` import so the module graph can still be inspected in
// browser-oriented builds.
import type * as Wasm from '../../wasm/osb_wasm.js';

/** Any JSON-serializable request or result value flowing over the bridge. */
export type Json = unknown;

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
  return require('../../wasm/osb_wasm.js') as typeof Wasm;
}

const wasm = loadWasm();

/** Runs a raw JSON bridge request against the stateless WASM runtime. */
export function invoke(request: Json): Json {
  return JSON.parse(wasm.exec(JSON.stringify(request))) as Json;
}

/** Bakes a plain 3D input (`Bake3dInput`) into baked command-span JSON. */
export function rawBake3d(input: Json): Json {
  return JSON.parse(wasm.bake3d(JSON.stringify(input))) as Json;
}

/** Creates a new live WASM runtime handle. */
export function createNativeRuntime(width: number, height: number): NativeRuntimeHandle {
  return new wasm.Runtime(width, height) as NativeRuntimeHandle;
}
