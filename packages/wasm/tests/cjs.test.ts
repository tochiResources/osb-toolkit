import { execFileSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

const packageDir = fileURLToPath(new URL('..', import.meta.url));

/** Runs `code` as CommonJS in a fresh Node process inside the package (self-referencing its name). */
function runCjs(code: string): unknown {
  const output = execFileSync(process.execPath, ['-e', code], {
    cwd: packageDir,
    encoding: 'utf8',
  });
  return JSON.parse(output) as unknown;
}

describe('@tochii/osb-sdk-wasm CommonJS build', () => {
  it('requires the full build', () => {
    expect(
      runCjs(`
        const sdk = require('@tochii/osb-sdk-wasm');
        const version = sdk.Engine.version();
        console.log(JSON.stringify({ version, build: sdk.wasmBuild(), file: require.resolve('@tochii/osb-sdk-wasm') }));
      `)
    ).toMatchObject({
      version: { version: expect.any(String) },
      build: 'full',
      file: expect.stringMatching(/index\.cjs$/),
    });
  });

  it('requires the compat build', () => {
    expect(
      runCjs(`
        const sdk = require('@tochii/osb-sdk-wasm/compat');
        const version = sdk.Engine.version();
        console.log(JSON.stringify({ version, build: sdk.wasmBuild() }));
      `)
    ).toMatchObject({ version: { version: expect.any(String) }, build: 'compat' });
  });
});
