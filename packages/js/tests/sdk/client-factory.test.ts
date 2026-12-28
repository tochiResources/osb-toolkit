import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { IO as GeneratedIO } from '../../src/generated/client/libraries/io/IO';
import { Configuration, jsonResponse } from '../../src/generated/runtime';
import { createClient, createStoryboard, Generator, Helpers, IO } from '../../src/index';

describe('handwritten client factory and context IO', () => {
    it('does not export a static default client', async () => {
        const sdk = await import('../../src/index');
        expect('client' in sdk).toBe(false);
    });

    it('exposes stateless helpers/io classes and no runtime generator or dispose', () => {
        const created = createClient();
        expect('audio' in created).toBe(false);
        expect('generator' in created).toBe(false);
        expect('dispose' in created).toBe(false);
        expect(created.helpers).toBe(Helpers);
        expect(created.io).toBe(IO);
    });

    it('creates a scoped storyboard through client.create', async () => {
        const created = createClient();
        let captured: Generator | undefined;
        const storyboard = await created.create(async generator => {
            captured = generator;
            expect(generator).toBeInstanceOf(Generator);
            await (
                await generator.getLayer('Foreground')
            ).createSprite('sb/dot.png', 'Centre' as never);
            return generator.storyboard();
        });
        expect(
            storyboard.layers.find(layer => layer.identifier === 'Foreground')?.sprites
        ).toHaveLength(1);
        expect(captured?.isDisposed).toBe(true);
    });

    it('uses the client configuration as the create fallback', async () => {
        let requests = 0;
        const configuration = new Configuration({
            basePath: 'http://osbtk.invalid/bridge',
            fetchApi: () => {
                requests += 1;
                return jsonResponse({ layer: 0 });
            },
        });
        const created = createClient(configuration);
        await created.create(async generator => {
            await generator.getLayer('Foreground');
        });
        expect(requests).toBeGreaterThan(0);
    });

    it('prefers the Node IO host in a mixed context', async () => {
        const descriptor = Object.getOwnPropertyDescriptor(globalThis, 'window');
        try {
            Object.defineProperty(globalThis, 'window', {
                value: {},
                configurable: true,
                writable: true,
            });
            expect(await IO.environment()).toBe('node');
            expect(await createClient().io.environment()).toBe('node');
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
            expect(written.written).toBe(true);
            expect(await GeneratedIO.readString({ path })).toBe('generated');
            await GeneratedIO.removeFile({ path });
            expect(await GeneratedIO.exists({ path })).toBe(false);
        } finally {
            await GeneratedIO.removeFile({ path }).catch(() => undefined);
        }
    });

    it('exposes audio as a generator operation', async () => {
        await createStoryboard(async generator => {
            const audio = await generator.createAudio();
            expect(audio).toBeDefined();
            expect(() => audio.fft({ path: 'does-not-exist.wav' })).toThrow();
        });
    });
});
