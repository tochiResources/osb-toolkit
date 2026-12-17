// A minimal, runnable storyboard authored entirely through the osbClient
// TypeScript runtime client. No texture/audio files are required to author the
// model; the storyboard is read back, exported to `.osb` text, diagnosed, and
// round-tripped through the parser.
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
  client,
} from '@tochii/osb-sdk-js';

import { OSU } from '../shared/helpers';

async function author(generator: Generator): Promise<void> {
  const background = await generator.getLayer('Background');
  const backdrop = await background.createSprite('sb/bg.png', OsbOrigin.Centre, {
    x: 320,
    y: 240,
  });
  await backdrop.fade(OsbEasing.OutQuad, 0, 800, 0, 1);
  await backdrop.scale(OsbEasing.OutSine, 0, 4000, 1.05, 1.0);
  await backdrop.move(OsbEasing.OutQuad, 0, 4000, { x: 320, y: 245 }, { x: 320, y: 235 });

  const foreground = await generator.getLayer('Foreground');
  const title = await foreground.createSprite('sb/title.png', OsbOrigin.Centre, {
    x: 320,
    y: 220,
  });
  await title.fade(OsbEasing.OutBack, 500, 1200, 0, 1);
  await title.scaleVec(0, { x: 0.8, y: 0.8 });
  await title.anchor(OsbEasing.OutQuad, 500, 1200, { x: 0, y: 0 }, { x: 12, y: 6 });

  // A looping pulse, then a trigger-group flash.
  await title.startLoopGroup(1500, 3);
  await title.fade(OsbEasing.OutQuad, 0, 250, 1, 0.35);
  await title.fade(OsbEasing.InQuad, 250, 500, 0.35, 1);
  await title.endGroup();

  await title.startTriggerGroup('Passing', 2500, 3200, 1);
  await title.fade(OsbEasing.None, 0, 150, 1, 0);
  await title.fade(OsbEasing.None, 150, 300, 0, 1);
  await title.endGroup();

  // A typed animation handle plus a typed sound sample.
  const particle = await foreground.createAnimation({
    path: 'sb/particle.png',
    frames: 4,
    frameDelay: 50,
    loopType: OsbLoopType.LoopForever,
    origin: OsbOrigin.Centre,
    position: { x: 160, y: 320 },
  });
  await particle.move(OsbEasing.OutExpo, 0, 3000, { x: 160, y: 320 }, { x: 500, y: 120 });
  await particle.scale(OsbEasing.InQuad, 0, 3000, 1, 0);
  await particle.additive(0, 3000);
  await foreground.createSample('audio/hit.wav', 2500, 80);

  // A nested group with a transform, reversed depth and custom indices.
  const group = await generator.getLayer('Group');
  const child = await group.createGroup();
  await child.reverseDepth(true);
  await child.addIndex(3);
  await child.addIndex(-1);
  await child.rotate(OsbEasing.InOutSine, 0, 1500, 0, 0.35);
  await child.fade(OsbEasing.OutQuad, 0, 1500, 1, 0.8);
  const accent = await child.createSprite('sb/accent.png', OsbOrigin.Centre, {
    x: 320,
    y: 360,
  });
  await accent.command({
    kind: 'move',
    startTime: 0,
    endTime: 1500,
    easing: CubicBezierEasing(0.42, 0, 0.58, 1),
    start: { kind: 'vector2', value: { x: 320, y: 360 } },
    end: { kind: 'vector2', value: { x: 320, y: 300 } },
  });
}

async function main(): Promise<void> {
  await createStoryboard(async generator => {
    await author(generator);

    // Inspect the live model and helper-created handles.
    const storyboard = await generator.storyboard();
    const spriteCount = await generator.spriteCount();
    const report = await client.diagnostics.diagnoseStoryboard(storyboard);

    // Lossless `.osb` export from the live model.
    const exported = await client.optimize.optimizeStoryboard({
      storyboard,
      options: {},
      exportSettings: { useFloatForTime: false, numberPrecision: 3 },
    });
    const parsed = await Parsing.parseOsb({ text: exported.osb });

    // Round-trip `.osu` text through the parser/exporter, and load it into the
    // live generator context.
    const beatmap = await Parsing.parseOsu({ text: OSU });
    const loaded = await generator.loadBeatmap({ text: OSU });
    const beatmapCount = await generator.beatmapCount();

    // Write the generated `.osb` with the toolkit IO surface.
    const outputPath = join(tmpdir(), 'osbtk-simple-storyboard.osb');
    await client.io.writeString({ path: outputPath, content: exported.osb });

    console.log({
      outputPath,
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
      bytes: await client.io.fileSize({ path: outputPath }),
    });
  });
}

await main();
