// Angelic Layer storyboard pipeline entry point.
//
// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
// (https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the TypeScript SDK.
//
// The scoped `createStoryboard` runtime loads the showcase beatmap from the
// repository fixtures, authors each 2D/3D effect, bakes the keyframed sources
// and merges every result into one storyboard.

import { tmpdir } from 'node:os';
import { join } from 'node:path';

import {
    OsbLayer,
    StoryboardField,
    createStoryboard,
    type Client,
    type Storyboard,
    type StoryboardLayer,
} from '@tochii/osb-sdk-js';

import { addAbstract3D } from './abstract3d';
import { MAPSET_DIRECTORY } from './beatmap';
import {
    addHitobjectFollow,
    addHitobjectHighlight,
    addLyrics,
    addMain,
    addPhyllotaxis,
    addPulses,
    addTrademark,
} from './effects';
import {
    FEATHER_A,
    FEATHER_B,
    PARTICLE_BOTTOM,
    PARTICLE_TOP,
    SLOW_OPTIONS,
    addParticleEffect,
} from './effects/particles';
import { addParticles3D } from './particles3d';

const generatedMapsetDirectory = join(tmpdir(), 'osbtk-angelic-layer');

/** Builds the full Angelic Layer storyboard through the SDK runtime. */
export function buildAngelicLayer(client: Client): Storyboard {
    return createStoryboard(
        {
            width: StoryboardField.WidthWidescreen,
            height: StoryboardField.Height,
            randomSeed: 0,
            mapsetPath: generatedMapsetDirectory,
        },

        generator => {
            generator.configureContext({ mapsetPath: generatedMapsetDirectory });
            generator.loadMapset(MAPSET_DIRECTORY);
            const hitObjects = generator.hitObjects().hitObjects;
            const world = generator.createWorld();

            // ## Live 2D layers

            addMain(generator);
            addTrademark(generator);
            addPulses(generator);
            addLyrics(generator);

            // ## Particle presets

            const particle3d = addParticles3D(generator, world);

            addParticleEffect(generator, client, 0, 204522, 262704, PARTICLE_BOTTOM);
            addParticleEffect(generator, client, 10, 204522, 262704, PARTICLE_TOP);

            generator.seed(10);
            addParticleEffect(generator, client, null, 44522, 51795, SLOW_OPTIONS);
            addParticleEffect(generator, client, null, 291795, 306340, SLOW_OPTIONS);
            addParticleEffect(generator, client, 0, 204522, 233613, FEATHER_A);
            addParticleEffect(generator, client, 0, 204522, 233613, FEATHER_B);

            // ## Remaining 2D effects

            addPhyllotaxis(generator);
            const abstract = addAbstract3D(generator, world);
            addHitobjectFollow(generator, hitObjects);
            addHitobjectHighlight(generator, hitObjects);

            // Merge the live storyboard with the baked 3D scenes in osu! layer order.

            const live = generator.storyboard();
            const parts = [live, particle3d, abstract];

            const order: StoryboardLayer['osbLayer'][] = [
                OsbLayer.Background,
                OsbLayer.Fail,
                OsbLayer.Pass,
                OsbLayer.Foreground,
                OsbLayer.Overlay,
            ];

            const layers: StoryboardLayer[] = order.map((osbLayer, index) => ({
                identifier: osbLayer,
                index,
                osbLayer,
                reverseDepth: false,
                samples: [],
                sprites: [],
            }));

            for (const part of parts) {
                for (const layer of part.layers) {
                    const target = layers[order.indexOf(layer.osbLayer)]!;
                    target.sprites.push(...layer.sprites);
                    target.samples.push(...layer.samples);
                }
            }

            return { layers };
        }
    );
}
