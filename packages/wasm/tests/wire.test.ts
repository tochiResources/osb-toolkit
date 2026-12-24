import { describe, expect, it } from 'vitest';

import {
  decodeWireFrames,
  decodeWireValue,
  encodeWireFrame,
  encodeWireValue,
  FRAME_RESULT,
  RawGenerator,
  WIRE_PROTOCOL_VERSION,
  WIRE_SCHEMA_HASH,
} from '../src/runtime/wire.js';

describe('binary wire conformance', () => {
  it('matches the Rust cross-language conformance vector', () => {
    const value = { a: [1, 'x', true, null], b: -2, c: 1.5 };
    const encoded = encodeWireValue(value);
    const hex = Array.from(encoded, byte => byte.toString(16).padStart(2, '0')).join('');
    expect(hex).toBe(
      '0903000000010000006108040000000301000000000000000601000000780200010000006203feffffffffffffff010000006305000000000000f83f'
    );
    expect(decodeWireValue(encoded)).toEqual(value);
  });

  it('encodes and decodes raw byte frames with generator iteration', () => {
    const frame = encodeWireFrame(FRAME_RESULT, { ok: true });
    const frames = decodeWireFrames(frame);
    expect(frames).toEqual([{ kind: FRAME_RESULT, value: { ok: true } }]);
    const generator = new RawGenerator(frames);
    expect(generator.next()).toEqual({ done: false, value: { kind: FRAME_RESULT, value: { ok: true } } });
    expect(generator.next().done).toBe(true);
  });

  it('exports the protocol compatibility constants', () => {
    expect(WIRE_PROTOCOL_VERSION).toBe(1);
    expect(WIRE_SCHEMA_HASH).toBe('osbtk-wire-v1');
  });
});
