import { existsSync, readFileSync } from 'node:fs';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { initialize, initializeWasm, init } from '../src/async/index.js';

describe('async WASM loader', () => {
    it('ships an async loader that compiles with WebAssembly.compile()', () => {
        const loader = join(process.cwd(), 'wasm', 'osb_wasm_async.js');
        expect(existsSync(loader)).toBe(true);
        const source = readFileSync(loader, 'utf8');
        expect(source).toContain('WebAssembly.compile');
        expect(source).toContain('__osbtk_async_init');
        expect(source).not.toContain('new WebAssembly.Module');
    });

    it('initializes the runtime asynchronously and exposes it to the sync API', async () => {
        expect(init).toBe(initialize);
        await initialize();
        const { Stateless } = await import('../src/runtime/index.js');
        const version = Stateless.Engine.version() as { version: string };
        expect(version.version).toMatch(/^\d+\.\d+\.\d+/);
        await expect(initializeWasm()).resolves.toBeUndefined();
    });
});
