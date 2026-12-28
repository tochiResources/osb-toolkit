import { mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { createClient, initialize, init } from '../../src/async/index';

describe('async SDK entry point', () => {
    it('loads the WASM runtime asynchronously before creating a client', async () => {
        expect(init).toBe(initialize);
        await initialize();
        const client = await createClient(undefined, 'node');
        expect(client.version()).toMatch(/^\d+\.\d+\.\d+/);

        const root = mkdtempSync(join(tmpdir(), 'osbtk-js-async-'));
        const file = join(root, 'hello.txt');
        try {
            await client.io.writeString(file, 'hello');
            expect(await client.io.readString(file)).toBe('hello');
        } finally {
            rmSync(root, { recursive: true, force: true });
        }
    });
});
