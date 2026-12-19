#!/usr/bin/env -S tsx
// Builds the `osb-wasm` bindings into `packages/wasm/wasm`: the WebAssembly 1.0
// (MVP) build that is published, or with `--full` the full-feature build for
// local use (Node 17+; never published).
//
// Usage: tsx scripts/build-wasm.ts [--full]
import { join } from 'node:path';

import { bindgenWasm, cargoBuildWasm, root } from './sdk-targets';

const build = process.argv.includes('--full') ? 'full' : 'mvp';
bindgenWasm(cargoBuildWasm(build, 'release'), join(root, 'packages', 'wasm', 'wasm'));
