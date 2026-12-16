import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { createClient, createIO, osb } from '../../src/index';
import { IO as GeneratedIO } from '../../src/lib/client/libraries/IO';
describe('handwritten client factory and context IO', () => {
  it('disposes the generator runtime through the client factory', () => {
    const client = createClient();
    expect('audio' in client).toBe(false);
    expect(client.generator.isDisposed).toBe(false);
    client.dispose();
    expect(client.generator.isDisposed).toBe(true);
    expect(() => client.dispose()).not.toThrow();
  });

  it('prefers the Node IO host in a mixed context', () => {
    const descriptor = Object.getOwnPropertyDescriptor(globalThis, 'window');
    try {
      Object.defineProperty(globalThis, 'window', {
        value: {},
        configurable: true,
        writable: true,
      });
      expect(createIO().environment()).toBe('node');
      expect(osb.io.environment()).toBe('node');
    } finally {
      if (descriptor) Object.defineProperty(globalThis, 'window', descriptor);
      else delete (globalThis as Record<string, unknown>).window;
    }
  });

  it('resolves the generated stateless IO client through the context host factory', async () => {
    expect(await GeneratedIO.environment()).toBe('node');
    const path = join(tmpdir(), `osbtk-generated-io-${Date.now()}.txt`);
    try {
      const written = await GeneratedIO.writeString({ path, content: 'generated' });
      expect(written.content).toBe('generated');
      expect(written.filepath).toBe(path);
      expect(await GeneratedIO.readString({ path })).toBe('generated');
      await GeneratedIO.removeFile({ path });
      expect(await GeneratedIO.exists({ path })).toBe(false);
    } finally {
      await GeneratedIO.removeFile({ path }).catch(() => undefined);
    }
  });

  it('exposes audio as a generator operation', async () => {
    const audio = await osb.generator.createAudio();
    expect(audio).toBeDefined();
    await expect(audio.fft({ path: 'does-not-exist.wav' })).rejects.toThrow();
  });
});
