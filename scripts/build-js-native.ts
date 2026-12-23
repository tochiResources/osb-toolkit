#!/usr/bin/env -S tsx
// Builds the Node-API native library (`crates/osb-native-js`, which embeds the
// Rust `osb-sdk`) and writes a version- and target-suffixed copy into the
// repository's `libs/native/` directory. The `@tochii/osb-sdk-js` postinstall
// script installs the matching artifact into the package, and the release
// workflow publishes every file in `libs/native/`.
//
// Usage: tsx scripts/build-js-native.ts [--release] [--target <id>] [--skip-pack]
import { rmSync } from 'node:fs';
import { join } from 'node:path';

import { buildNativeAddon } from './native-addon';
import { hostTarget, localBin, resolveTarget, root, run } from './sdk-targets';

const release = process.argv.includes('--release');
const skipPack = process.argv.includes('--skip-pack');
const targetFlag = process.argv.indexOf('--target');
const target = targetFlag >= 0 ? resolveTarget(process.argv[targetFlag + 1] ?? '') : hostTarget();
const profile = release ? 'release' : 'debug';

const jsDir = join(root, 'packages', 'js');
if (!skipPack) {
  run(localBin('vp'), ['pack'], { cwd: jsDir });
}

const built = buildNativeAddon(target, profile);
console.log(`js-native: wrote ${built.artifactPath}`);

for (const legacy of [
  join(jsDir, 'native', 'osb_native_js.node'),
  join(jsDir, 'dist', 'osb_native_js.node'),
  join(root, 'target', profile, 'osb_native_js.node'),
]) {
  rmSync(legacy, { force: true });
}
