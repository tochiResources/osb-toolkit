import { describe, expect, it } from 'vitest';

import { ColorHelpers, KeyframeHelpers, createClient, createStoryboard } from '../../src/index';

const client = createClient();

describe('positional overloads', () => {
    it('accepts positional storyboard resolution forms', async () => {
        const custom = await createStoryboard(800, 600, async generator => generator.storyboard());
        expect(custom.layers.length).toBeGreaterThan(0);

        const widthOnly = await createStoryboard(640, async generator => generator.storyboard());
        expect(widthOnly.layers.length).toBeGreaterThan(0);

        const fromClient = await client.create(800, 600, async generator =>
            generator.spriteCount()
        );
        expect(fromClient).toBe(0);
    });

    it('accepts positional required helper fields', async () => {
        const color = { r: 0.5, g: 0.5, b: 0.5, a: 1 };
        const shifted = await ColorHelpers.offset(color, [0.1, 0, 0, 0], 'rgb');
        expect(shifted.r).toBeCloseTo(0.6, 5);

        const channel = {
            keys: [
                { time: 0, value: [0] },
                { time: 100, value: [1] },
            ],
        };
        const repeated = await KeyframeHelpers.repeatKeyframes(channel, 2, 0, 100);
        expect(repeated.keys.length).toBeGreaterThan(2);
    });
});
