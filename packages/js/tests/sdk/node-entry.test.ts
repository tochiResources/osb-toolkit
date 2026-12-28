import { describe, expect, it } from 'vitest';

import { resolveIO } from '../../src/generated/bridge';
import { createClient, Engine, IO } from '../../src/node/index';

describe('@tochii/osb-sdk-js/node', () => {
    it('keeps using the WASM bridge with the Node IO context when a native addon is present', async () => {
        let nativeCalls = 0;
        const scope = globalThis as { __osbtk_native?: unknown };
        scope.__osbtk_native = {
            version: () => {
                nativeCalls += 1;
                return 'native';
            },
            execBinary: () => {
                nativeCalls += 1;
                return new Uint8Array();
            },
            createRuntime: () => {
                nativeCalls += 1;
                return {};
            },
            runtimeExec: () => {
                nativeCalls += 1;
                return '{}';
            },
            runtimeExecBinary: () => {
                nativeCalls += 1;
                return new Uint8Array();
            },
            runtimeFree: () => {
                nativeCalls += 1;
            },
        };
        try {
            expect(await IO.environment()).toBe('node');
            expect(resolveIO().environmentSync()).toBe('node');
            const client = createClient();
            expect(typeof client.version()).toBe('string');
            expect(typeof (await Engine.version())).toBe('string');
            expect(nativeCalls).toBe(0);
        } finally {
            delete scope.__osbtk_native;
        }
    });
});
