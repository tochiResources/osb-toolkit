import { describe, expect, it } from 'vitest';

import { BrowserIO } from '@tochii/osb-sdk-wasm/browser';
import { NodeIO } from '@tochii/osb-sdk-wasm/node';
import { wasmBuild } from '@tochii/osb-sdk-wasm/runtime';

import { Engine } from '../../src/compat/index';
import { resolveIO } from '../../src/generated/bridge';

describe('@tochii/osb-sdk-js/compat', () => {
  it('runs the SDK on the compat WASM build with both hosts', async () => {
    expect(typeof (await Engine.version())).toBe('string');
    expect(wasmBuild()).toBe('compat');
    expect(resolveIO('node')).toBeInstanceOf(NodeIO);
    expect(resolveIO('browser')).toBeInstanceOf(BrowserIO);
  });
});
