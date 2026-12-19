import { execFileSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

const packageDir = fileURLToPath(new URL('../..', import.meta.url));

/** Runs `code` as CommonJS in a fresh Node process inside the package (self-referencing its name). */
function runCjs(code: string): unknown {
  const output = execFileSync(process.execPath, ['-e', `(async () => { ${code} })()`], {
    cwd: packageDir,
    encoding: 'utf8',
  });
  return JSON.parse(output) as unknown;
}

describe('@tochii/osb-sdk-js CommonJS build', () => {
  for (const [entry, build] of [
    ['@tochii/osb-sdk-js', 'full'],
    ['@tochii/osb-sdk-js/node', 'full'],
    ['@tochii/osb-sdk-js/browser', 'full'],
    ['@tochii/osb-sdk-js/compat', 'compat'],
  ] as const) {
    it(`requires ${entry}`, () => {
      expect(
        runCjs(`
          const sdk = require('${entry}');
          const version = await sdk.Engine.version();
          const { wasmBuild } = require('@tochii/osb-sdk-wasm/runtime');
          console.log(JSON.stringify({ version, build: wasmBuild(), file: require.resolve('${entry}') }));
        `)
      ).toMatchObject({
        version: expect.any(String),
        build,
        file: expect.stringMatching(/\.cjs$/),
      });
    });
  }
});
