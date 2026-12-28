import { afterEach, describe, expect, it, vi } from 'vitest';

vi.mock('../src/runtime/require.js', () => ({
    nodeBuiltin: () => undefined,
    nodeRequire: () => (id: string) => {
        throw new Error(`loader failed for ${id}`);
    },
}));

describe('WASM loader diagnostics', () => {
    afterEach(() => {
        delete (globalThis as { __osbtk_wasm?: unknown }).__osbtk_wasm;
    });

    it('reports every tried candidate and its real error', async () => {
        const { initializeWasm, invoke } = await import('../src/runtime/wasm.js');

        await expect(initializeWasm()).rejects.toThrow(
            /Unable to load the osbTK WASM runtime asynchronously[\s\S]*osb_wasm_async\.js[\s\S]*loader failed for/
        );

        delete (globalThis as { __osbtk_wasm?: unknown }).__osbtk_wasm;
        expect(() => invoke({ op: 'Engine.version' })).toThrow(
            /Unable to load the osbTK WASM runtime[\s\S]*\.\.\/\.\.\/wasm\/osb_wasm\.js: Error: loader failed for \.\.\/\.\.\/wasm\/osb_wasm\.js[\s\S]*\.\.\/wasm\/osb_wasm\.js: Error: loader failed for \.\.\/wasm\/osb_wasm\.js[\s\S]*\.\/wasm\/osb_wasm\.js: Error: loader failed for \.\/wasm\/osb_wasm\.js/
        );
    });
});
