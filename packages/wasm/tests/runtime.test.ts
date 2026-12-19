import { createRequire } from 'node:module';

import { describe, expect, it } from 'vitest';

import { Runtime, wasmBuild } from '../src/runtime/index.js';
const require = createRequire(import.meta.url);

describe('@tochii/osb-sdk-wasm runtime', () => {
  it('defines the wasm exec entry point', () => {
    const wasm = require('../wasm/osb_wasm.js') as { exec?: (request: string) => string };
    expect(typeof wasm.exec).toBe('function');
    expect(JSON.parse(wasm.exec!(JSON.stringify({ op: 'Engine.version' })))).toMatchObject({
      version: expect.any(String),
    });
  });

  it('drives the storyboard runtime', () => {
    const sb = new Runtime();
    expect('createSprite' in sb).toBe(false);
    const handle = sb.exec({
      op: 'Layer.createSprite',
      layer: 'Foreground',
      path: 'sb/dot.png',
      origin: 4,
    }) as { layer: number; sprite: number };
    sb.exec({
      op: 'Sprite.command',
      kind: 'move',
      layer: handle.layer,
      sprite: handle.sprite,
      startTime: 0,
      endTime: 1000,
      start: { x: 0, y: 0 },
      end: { x: 100, y: 0 },
    });
    const state = sb.exec({
      op: 'Sprite.stateAt',
      layer: handle.layer,
      sprite: handle.sprite,
      time: 500,
    }) as { position: { x: number } };
    expect(state.position.x).toBe(50);
    expect(sb.isDisposed).toBe(false);
    expect(wasmBuild()).toBe('full');
    sb.dispose();
    expect(sb.isDisposed).toBe(true);
    sb.dispose();
  });
});
