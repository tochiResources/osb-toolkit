import { execFileSync } from 'node:child_process';
import { readdirSync, readFileSync } from 'node:fs';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

const packageDir = fileURLToPath(new URL('..', import.meta.url));

function runEsm(code: string): string {
    return execFileSync(process.execPath, ['--input-type=module', '--eval', code], {
        cwd: packageDir,
        encoding: 'utf8',
    });
}

describe('@tochii/osb-sdk-wasm ESM build', () => {
    it('loads every ESM entry without process.getBuiltinModule (Node 17 path)', () => {
        const output = runEsm(`
      delete process.getBuiltinModule;
      const entries = [
        '@tochii/osb-sdk-wasm',
        '@tochii/osb-sdk-wasm/runtime',
        '@tochii/osb-sdk-wasm/node',
        '@tochii/osb-sdk-wasm/browser',
        '@tochii/osb-sdk-wasm/async',
        '@tochii/osb-sdk-wasm/async/node',
        '@tochii/osb-sdk-wasm/async/browser',
      ];
      const results = {};
      for (const entry of entries) {
        const mod = await import(entry);
        if (entry.includes('/async')) await mod.initialize();
        if (entry.endsWith('/node')) {
          results[entry] = mod.createNodeIO().environmentSync();
        } else if (entry.endsWith('/browser')) {
          results[entry] = mod.createBrowserIO().environmentSync();
        } else {
          const version = mod.Engine.version();
          results[entry] = typeof version === 'string' ? version : version.version;
        }
      }
      console.log(JSON.stringify(results));
    `);
        const results = JSON.parse(output) as Record<string, string>;
        expect(results['@tochii/osb-sdk-wasm/node']).toBe('node');
        expect(results['@tochii/osb-sdk-wasm/browser']).toBe('browser');
        expect(results['@tochii/osb-sdk-wasm/async/node']).toBe('node');
        expect(results['@tochii/osb-sdk-wasm/async/browser']).toBe('browser');
        for (const entry of [
            '@tochii/osb-sdk-wasm',
            '@tochii/osb-sdk-wasm/runtime',
            '@tochii/osb-sdk-wasm/async',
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
