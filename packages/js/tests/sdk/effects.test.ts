import { describe, expect, it } from 'vitest';

import { BlurSharpenEffects, OsbLayer, StylizeEffects, createStoryboard } from '../../src/index';

describe('effect layers and effect factories', () => {
    it('creates configured effects and applies effect layers recursively', async () => {
        const result = await createStoryboard(async generator => {
            const world = generator.createWorld();
            const blur = BlurSharpenEffects.createGaussianBlur({ blurriness: 12 });
            expect(blur.id).toBe('ec.blur.gaussian');
            expect(blur.params).toMatchObject({ blurriness: 12 });
            const glow = StylizeEffects.createGlow({ radius: 20 });
            expect(glow.id).toBe('ec.stylize.glow');

            const adjustment = world.createEffectLayer2d({
                name: 'Adjustments',
                osbLayer: OsbLayer.Foreground,
            });
            adjustment.createSprite('sb/dot.png');
            adjustment.addEffect(blur);
            adjustment.addEffects([glow]);
            expect(adjustment.getEffects().effects).toHaveLength(2);
            const removed = adjustment.removeEffect(0);
            expect(removed.id).toBe(blur.id);

            const board = generator.generate();
            const layer = board.layers.find(entry => entry.identifier === 'Adjustments');
            return {
                layerEffects: layer?.effects?.map(effect => effect.id) ?? [],
                spriteEffects: layer?.sprites[0]?.effects?.map(effect => effect.id) ?? [],
                sprites: layer?.sprites.length ?? 0,
            };
        });
        expect(result.sprites).toBe(1);
        expect(result.layerEffects).toEqual(['ec.stylize.glow']);
        expect(result.spriteEffects).toEqual(['ec.stylize.glow']);
    });

    it('passes occlusion options through generate options', async () => {
        const result = await createStoryboard(async generator => {
            return generator.createGenerateOptions({
                occlusion: {
                    method: 'zBuffer',
                    frontFaceCulling: true,
                    _3d: { backfaceCulling: false },
                },
            });
        });
        expect(result.occlusion).toMatchObject({
            method: 'zBuffer',
            frontFaceCulling: true,
            _3d: { backfaceCulling: false },
        });
    });
});
