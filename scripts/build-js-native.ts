#!/usr/bin/env -S tsx
// Builds the native Node-API addon (`crates/osb-native-js`, which embeds the
// Rust `osb-sdk`) and copies it next to the JS SDK dist bundle. The
// `@tochii/osb-sdk-js/native` entry point loads this addon and falls back to the
// WASM bridge when it is absent.
//
// Usage: tsx scripts/build-js-native.ts [--release] [--skip-pack]
import { cpSync, existsSync, mkdirSync } from 'node:fs';
import { join } from 'node:path';

import { localBin, root, run } from './sdk-targets';

const release = process.argv.includes('--release');
const skipPack = process.argv.includes('--skip-pack');
const profile = release ? 'release' : 'debug';
const cargoArgs = ['build', '-p', 'osb-native-js'];
if (release) cargoArgs.push('--release');
run('cargo', cargoArgs, { cwd: root });

const extension =
  process.platform === 'win32' ? 'dll' : process.platform === 'darwin' ? 'dylib' : 'so';
const libraryName =
  process.platform === 'win32' ? `osb_native_js.${extension}` : `libosb_native_js.${extension}`;
const source = join(root, 'target', profile, libraryName);
if (!existsSync(source)) {
  throw new Error(`built native addon not found: ${source}`);
}

const jsDir = join(root, 'packages', 'js');
if (!skipPack) {
  run(localBin('vp'), ['pack'], { cwd: jsDir });
}
const dist = join(jsDir, 'dist');
mkdirSync(dist, { recursive: true });
const destination = join(dist, 'osb_native_js.node');
cpSync(source, destination, { force: true });
const targetCopy = join(root, 'target', profile, 'osb_native_js.node');
cpSync(source, targetCopy, { force: true });
console.log(`js-native: copied ${source} -> ${destination}`);
