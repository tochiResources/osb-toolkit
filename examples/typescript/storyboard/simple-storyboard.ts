// A small storyboard authored through the runtime client, then exported to
// `.osb`, diagnosed and parsed back. No texture or audio files are needed.
//
// Run from the repository root:
//   yarn tsx examples/typescript/storyboard/simple-storyboard.ts

import { tmpdir } from 'node:os';
import { join } from 'node:path';

import {
    CubicBezierEasing,
    OsbEasing,
    OsbLoopType,
    OsbOrigin,
    Parsing,
    type Generator,
    createStoryboard,
    createClient,
} from '@tochii/osb-sdk-js';

import { OSU } from '../helpers';

const client = createClient();

function buildStoryboard(generator: Generator): void {
    // ## Layers and sprites
    //
    // Sprites are created on 2D layers; commands follow the runtime sprite API.
    const background = generator.getLayer2d('Background');

    const backdrop = background.createSprite({
        texturePath: 'sb/bg.png',
        origin: OsbOrigin.Centre,
    });

    backdrop.move(0, { x: 320, y: 240 });
    backdrop.fade(OsbEasing.OutQuad, 0, 800, 0, 1);
    backdrop.scale(OsbEasing.OutSine, 0, 4000, 1.05, 1.0);
    backdrop.move(OsbEasing.OutQuad, 0, 4000, { x: 320, y: 245 }, { x: 320, y: 235 });

    // The title pops in on the foreground layer.
    const foreground = generator.getLayer2d('Foreground');

    const title = foreground.createSprite({
        texturePath: 'sb/title.png',
        origin: OsbOrigin.Centre,
    });

    title.move(0, { x: 320, y: 220 });
    title.fade(OsbEasing.OutBack, 500, 1200, 0, 1);
    title.scaleVec(0, { x: 0.8, y: 0.8 });
    title.anchor(OsbEasing.OutQuad, 500, 1200, { x: 0, y: 0 }, { x: 12, y: 6 });

    // ## Loops and triggers
    //
    // A looping pulse, then a trigger-group flash.
    title.startLoopGroup(3, { startTime: 1500 });
    title.fade(OsbEasing.OutQuad, 0, 250, 1, 0.35);
    title.fade(OsbEasing.InQuad, 250, 500, 0.35, 1);
    title.endGroup();

    title.startTriggerGroup({ endTime: 3200, name: 'Passing', startTime: 2500, group: 1 });
    title.fade(OsbEasing.None, 0, 150, 1, 0);
    title.endGroup();

    // ## Animations and samples
    //
    // A typed animation handle plus a typed sound sample.
    const particle = foreground.createAnimation({
        texturePath: 'sb/particle.png',
        frames: 4,
        frameDelay: 50,
        loopType: OsbLoopType.LoopForever,
        origin: OsbOrigin.Centre,
    });

    particle.move(0, { x: 160, y: 320 });
    particle.move(OsbEasing.OutExpo, 0, 3000, { x: 160, y: 320 }, { x: 500, y: 120 });
    particle.scale(OsbEasing.InQuad, 0, 3000, 1, 0);
    particle.additive(0, 3000);
    generator.getLayer('Foreground').createSample('audio/hit.wav', 2500, 80);

    // ## Groups
    //
    // A nested group with a transform, reversed depth and custom indices.
    const group = generator.getLayer('Group');
    const child = group.createGroup();
    child.reverseDepth(true);
    child.addIndex(3);
    child.addIndex(-1);
    child.rotate(OsbEasing.InOutSine, 0, 1500, 0, 0.35);
    child.fade(OsbEasing.OutQuad, 0, 1500, 1, 0.8);

    const accent = child.createSprite('sb/accent.png', OsbOrigin.Centre, {
        x: 320,
        y: 360,
    });

    accent.move(
        CubicBezierEasing(0.42, 0, 0.58, 1),
        0,
        1500,
        { x: 320, y: 360 },
        { x: 320, y: 300 }
    );
}

async function main(): Promise<void> {
    const summary = createStoryboard(generator => {
        buildStoryboard(generator);

        // ## Export and inspect
        //
        // Inspect the live model and helper-created handles.
        const storyboard = generator.storyboard();
        const spriteCount = generator.spriteCount();
        const report = client.diagnostics.diagnoseStoryboard(storyboard);

        // Lossless `.osb` export from the live model.
        const exported = client.optimize.optimizeStoryboard(
            storyboard,
            {},
            {
                exportSettings: { useFloatForTime: false, numberPrecision: 3 },
            }
        );

        const parsed = Parsing.parseOsb(exported.osb);

        // Parse `.osu` text, and load it into the live generator context.
        const beatmap = Parsing.parseOsu(OSU);
        const loaded = generator.loadBeatmap(OSU);
        const beatmapCount = generator.beatmapCount();

        return {
            outputPath: join(tmpdir(), 'osbtk-simple-storyboard.osb'),
            exported,
            sprites: spriteCount,
            parsedSprites: parsed.spriteCount,
            parsedBeatmap: beatmap.audioFilename,
            loadedHitObjects: loaded.hitObjects,
            beatmapCount,
            diagnostics: {
                errors: report.errorCount,
                warnings: report.warningCount,
            },

            stats: exported.stats,
        };
    });

    // Write the generated `.osb` with the toolkit IO surface.
    await client.io.writeString(summary.outputPath, summary.exported.osb);
    const bytes = await client.io.fileSize(summary.outputPath);

    console.log({
        outputPath: summary.outputPath,
        sprites: summary.sprites,
        parsedSprites: summary.parsedSprites,
        parsedBeatmap: summary.parsedBeatmap,
        loadedHitObjects: summary.loadedHitObjects,
        beatmapCount: summary.beatmapCount,
        diagnostics: summary.diagnostics,
        stats: summary.stats,
        bytes,
    });
}

await main();
