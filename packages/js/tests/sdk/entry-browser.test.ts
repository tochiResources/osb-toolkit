import { describe, expect, it } from 'vitest';

import { BrowserIO } from '@tochii/osb-sdk-wasm/browser';

import { Engine } from '../../src/browser/index';
import { resolveIO } from '../../src/generated/bridge';

describe('@tochii/osb-sdk-js/browser', () => {
    it('installs only the browser host and falls back to it under Node', async () => {
        expect(resolveIO()).toBeInstanceOf(BrowserIO);
        expect(() => resolveIO('node')).toThrow(/No node IO host is installed/);
        expect(typeof (await Engine.version())).toBe('string');
    });
});
