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
    it('requires the runtime', () => {
        expect(
            runCjs(`
        const sdk = require('@tochii/osb-sdk-wasm');
        const version = sdk.Engine.version();
        console.log(JSON.stringify({ version, file: require.resolve('@tochii/osb-sdk-wasm') }));
      `)
        ).toMatchObject({
            version: { version: expect.any(String) },
            file: expect.stringMatching(/index\.cjs$/),
        });
    });

    it('initializes the async subpath', () => {
        const output = execFileSync(
            process.execPath,
            [
                '-e',
                `
          (async () => {
            const sdk = require('@tochii/osb-sdk-wasm/async');
            await sdk.initialize();
            console.log(JSON.stringify({
              version: sdk.Engine.version(),
              file: require.resolve('@tochii/osb-sdk-wasm/async'),
            }));
          })();
        `,
            ],
            { cwd: packageDir, encoding: 'utf8' }
        );
        expect(JSON.parse(output) as unknown).toMatchObject({
            version: { version: expect.any(String) },
            file: expect.stringMatching(/async\.cjs$/),
        });
    });
});
