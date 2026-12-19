import { describe, expect, it } from 'vitest';

import { Engine, Runtime, wasmBuild } from '../src/compat/index.js';
import { selectWasmBuild } from '../src/runtime/wasm.js';

describe('@tochii/osb-sdk-wasm/compat', () => {
  it('runs the runtime on the WebAssembly 1.0 build', () => {
    expect(wasmBuild()).toBe('compat');
    expect(Engine.version()).toMatchObject({ version: expect.any(String) });

    const sb = new Runtime();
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
    sb.dispose();
  });

  it('keeps the loaded build once a call has been made', () => {
    expect(() => selectWasmBuild('full')).toThrow(/compat osbTK WASM build is already loaded/);
  });
});
