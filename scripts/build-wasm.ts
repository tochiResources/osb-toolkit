#!/usr/bin/env -S tsx
// Builds the `osb-wasm` bindings into `packages/wasm/wasm` (the full build) and
// `packages/wasm/wasm-compat` (the WebAssembly 1.0 build for older engines).
//
// Usage: tsx scripts/build-wasm.ts [--only full|compat]
import { join } from 'node:path';

import {
  bindgenWasm,
  cargoBuildWasm,
  root,
  WASM_BUILDS,
  type WasmBuild,
  wasmBuildDir,
} from './sdk-targets';

const onlyIndex = process.argv.indexOf('--only');
const only = onlyIndex === -1 ? undefined : (process.argv[onlyIndex + 1] as WasmBuild | undefined);
if (only !== undefined && !WASM_BUILDS.includes(only)) {
  throw new Error(`--only expects one of ${WASM_BUILDS.join(', ')}`);
}

for (const build of only ? [only] : WASM_BUILDS) {
  bindgenWasm(
    cargoBuildWasm(build, 'release'),
    join(root, 'packages', 'wasm', wasmBuildDir(build))
  );
}
