import { describe, expect, it } from 'vitest';

import { OsuPlayfield, StoryboardField, createClient } from '../../src/index';

const client = createClient();

describe('osu! storyboard conventions', () => {
    it('exposes static field and playfield constants', () => {
        expect(StoryboardField.SizeCompact).toEqual({ x: 640, y: 480 });
        expect(StoryboardField.SizeWidescreen).toEqual({ x: 854, y: 480 });
        expect(StoryboardField.BoundsWidescreen).toEqual({
            min: { x: -107, y: 0 },
            max: { x: 747, y: 480 },
        });
        expect(OsuPlayfield.Size).toEqual({ x: 512, y: 384 });
        expect(OsuPlayfield.StoryboardSize).toEqual({ x: 640, y: 480 });
        expect(OsuPlayfield.StoryboardWidescreenSize).toEqual({ x: 854, y: 480 });
        expect(OsuPlayfield.StoryboardOffset).toEqual({ x: 64, y: 56 });
        expect(OsuPlayfield.HitobjectStackingOffset).toBe(6.4);
        expect(OsuPlayfield.ObjectRadius).toBe(64);
        expect(OsuPlayfield.StoryboardBounds).toEqual({
            min: { x: 0, y: 0 },
            max: { x: 640, y: 480 },
        });
        expect(OsuPlayfield.StoryboardWidescreenBounds).toEqual({
            min: { x: -107, y: 0 },
            max: { x: 747, y: 480 },
        });
        expect(OsuPlayfield.TopLeftWidescreen).toEqual({ x: -107, y: 0 });
        expect(OsuPlayfield.BottomRightWidescreen).toEqual({ x: 747, y: 480 });
    });

    it('exposes the stateless convention operations', async () => {
        expect(await client.storyboardField.getSizeCompact()).toEqual({ x: 640, y: 480 });
        expect(await client.storyboardField.getSizeWidescreen()).toEqual({ x: 854, y: 480 });
        expect(await client.storyboardField.getBoundsCompact()).toEqual({
            min: { x: 0, y: 0 },
            max: { x: 640, y: 480 },
        });
        expect(await client.storyboardField.getBoundsWidescreen()).toEqual({
            min: { x: -107, y: 0 },
            max: { x: 747, y: 480 },
        });
        expect(await client.osuPlayfield.getSize()).toEqual({ x: 512, y: 384 });
        expect(await client.osuPlayfield.getStoryboardSize()).toEqual({ x: 640, y: 480 });
        expect(await client.osuPlayfield.getStoryboardWidescreenSize()).toEqual({
            x: 854,
            y: 480,
        });
        expect(await client.osuPlayfield.getStoryboardOffset()).toEqual({ x: 64, y: 56 });
        expect(await client.osuPlayfield.getHitobjectStackingOffset()).toBe(6.4);
        expect(await client.osuPlayfield.getObjectRadius()).toBe(64);
        expect(await client.osuPlayfield.getStoryboardBounds()).toEqual({
            min: { x: 0, y: 0 },
            max: { x: 640, y: 480 },
        });
        expect(await client.osuPlayfield.getStoryboardWidescreenBounds()).toEqual({
            min: { x: -107, y: 0 },
            max: { x: 747, y: 480 },
        });
    });
});
