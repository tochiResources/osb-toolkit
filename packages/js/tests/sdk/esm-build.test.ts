import { execFileSync } from 'node:child_process';
import { readdirSync, readFileSync } from 'node:fs';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

const packageDir = fileURLToPath(new URL('../..', import.meta.url));

function runEsm(code: string): string {
    return execFileSync(process.execPath, ['--input-type=module', '--eval', code], {
        cwd: packageDir,
        encoding: 'utf8',
    });
}

describe('@tochii/osb-sdk-js ESM build', () => {
    it('loads every ESM entry without process.getBuiltinModule (Node 17 path)', () => {
        const output = runEsm(`
      delete process.getBuiltinModule;
      const entries = [
        '@tochii/osb-sdk-js',
        '@tochii/osb-sdk-js/node',
        '@tochii/osb-sdk-js/browser',
        '@tochii/osb-sdk-js/native',
        '@tochii/osb-sdk-js/core',
        '@tochii/osb-sdk-js/async',
        '@tochii/osb-sdk-js/async/node',
        '@tochii/osb-sdk-js/async/browser',
      ];
      const results = {};
      for (const entry of entries) {
        const mod = await import(entry);
        if (entry.includes('/async')) {
          results[entry] = (await mod.createClient(undefined, entry.endsWith('/browser') ? 'browser' : 'node')).version();
        } else {
          results[entry] = mod.Engine.version();
        }
      }
      console.log(JSON.stringify(results));
    `);
        const results = JSON.parse(output) as Record<string, string>;
        for (const entry of [
            '@tochii/osb-sdk-js',
            '@tochii/osb-sdk-js/node',
            '@tochii/osb-sdk-js/browser',
            '@tochii/osb-sdk-js/native',
            '@tochii/osb-sdk-js/core',
            '@tochii/osb-sdk-js/async',
            '@tochii/osb-sdk-js/async/node',
            '@tochii/osb-sdk-js/async/browser',
        ]) {
            expect(results[entry]).toMatch(/^\d+\.\d+\.\d+/);
        }
    });

    it('does not put static Node imports or require shims in ESM output', () => {
        const files = readdirSync(join(packageDir, 'dist')).filter(file => file.endsWith('.js'));
        for (const file of files) {
            const source = readFileSync(join(packageDir, 'dist', file), 'utf8');
            expect(source, file).not.toMatch(/\bfrom\s+["']node:/);
            expect(source, file).not.toMatch(/\bimport\s*\(\s*["']node:/);
            expect(source, file).not.toContain('__require');
        }
    });
});
