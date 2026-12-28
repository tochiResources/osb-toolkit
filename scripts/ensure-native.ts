// Builds the native library (`osb-native`) that the SDK tests load, unless
// `OSBTK_NATIVE_READY` says a caller already built it this run. The build
// defaults to the debug profile; pass `--release` to build the release library.
//
// Each `test:<sdk>` script starts with this, so it works on its own;
// `test:bindings` builds once up front and sets `OSBTK_NATIVE_READY` so the
// SDK scripts it runs skip even Cargo's up-to-date check.
import { spawnSync } from 'node:child_process';
import { dirname, join } from 'node:path';
import { fileURLToPath } from 'node:url';

if (process.env.OSBTK_NATIVE_READY) process.exit(0);

// Resolve from this script so package tasks (e.g. packages/js) can call it.
const root = join(dirname(fileURLToPath(import.meta.url)), '..');
const args = [join('scripts', 'cargo.ts'), 'build', '-p', 'osb-native'];
if (process.argv.includes('--release')) args.push('--release');
const result = spawnSync('tsx', args, {
    cwd: root,
    stdio: 'inherit',
    shell: process.platform === 'win32',
});
process.exit(result.status ?? 1);
