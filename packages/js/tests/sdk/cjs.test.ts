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
    for (const entry of [
        '@tochii/osb-sdk-js',
        '@tochii/osb-sdk-js/node',
        '@tochii/osb-sdk-js/browser',
        '@tochii/osb-sdk-js/native',
    ]) {
        it(`requires ${entry}`, () => {
            expect(
                runCjs(`
          const sdk = require('${entry}');
          const version = await sdk.Engine.version();
          console.log(JSON.stringify({ version, file: require.resolve('${entry}') }));
        `)
            ).toMatchObject({
                version: expect.any(String),
                file: expect.stringMatching(/\.cjs$/),
            });
        });
    }

    for (const entry of [
        '@tochii/osb-sdk-js/async',
        '@tochii/osb-sdk-js/async/node',
        '@tochii/osb-sdk-js/async/browser',
    ]) {
        it(`requires ${entry}`, () => {
            expect(
                runCjs(`
          const sdk = require('${entry}');
          await sdk.initialize();
          const client = await sdk.createClient(undefined, 'browser');
          console.log(JSON.stringify({
            version: client.version(),
            file: require.resolve('${entry}'),
          }));
        `)
            ).toMatchObject({
                version: expect.any(String),
                file: expect.stringMatching(/\.cjs$/),
            });
        });
    }
});
