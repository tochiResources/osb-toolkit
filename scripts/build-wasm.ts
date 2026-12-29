#!/usr/bin/env -S tsx
// Builds the `osb-wasm` bindings into `packages/wasm/wasm`: the WebAssembly 1.0
// (MVP) build that is published, or with `--full` the full-feature build for
// local use (Node 17+; never published).
//
// The default build uses the debug profile; pass `--release` for a release
// build.
//
// Usage: tsx scripts/build-wasm.ts [--full] [--release]
import { join } from 'node:path';

import { bindgenWasm, cargoBuildWasm, root } from './sdk-targets';

const build = process.argv.includes('--full') ? 'full' : 'mvp';
const profile = process.argv.includes('--release') ? 'release' : 'debug';
bindgenWasm(cargoBuildWasm(build, profile), join(root, 'packages', 'wasm', 'wasm'));
