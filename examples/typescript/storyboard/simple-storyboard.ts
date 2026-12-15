// A minimal, runnable storyboard authored entirely through the osbClient
// TypeScript runtime client. No texture/audio files are required to author the
// model; the storyboard is read back, exported to `.osb` text, diagnosed, and
// round-tripped through the parser.
//
// Run from the repository root:
//   yarn tsx examples/typescript/storyboard/simple-storyboard.ts

import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { Easing, Generator, OsbLoopType, OsbOrigin, Parsing, osb } from '@tochii/osb-sdk-js';

const BEATMAP = `osu file format v14

[General]
AudioFilename: audio/song.mp3
Mode: 0

[Metadata]
Title:Simple Storyboard
Artist:osbTK
Creator:T0chi
Version:Normal

[TimingPoints]
0,500,4,2,1,100,1,0

[HitObjects]
256,192,1000,1,0
`;

class SimpleStoryboard extends Generator {
  async generate(): Promise<void> {
    const background = await this.getLayer('Background');
    const backdrop = await background.createSprite('sb/bg.png', OsbOrigin.Centre, {
      x: 320,
      y: 240,
    });
    await backdrop.fade(Easing.OutQuad, 0, 800, 0, 1);
    await backdrop.scale(Easing.OutSine, 0, 4000, 1.05, 1.0);
    await backdrop.move(Easing.OutQuad, 0, 4000, { x: 320, y: 245 }, { x: 320, y: 235 });

    const foreground = await this.getLayer('Foreground');
    const title = await foreground.createSprite('sb/title.png', OsbOrigin.Centre, {
      x: 320,
      y: 220,
    });
    await title.fade(Easing.OutBack, 500, 1200, 0, 1);
    await title.scaleVec(0, { x: 0.8, y: 0.8 });
    await title.anchor(Easing.OutQuad, 500, 1200, { x: 0, y: 0 }, { x: 12, y: 6 });

    // A looping pulse, then a trigger-group flash.
    await title.startLoopGroup(1500, 3);
    await title.fade(Easing.OutQuad, 0, 250, 1, 0.35);
    await title.fade(Easing.InQuad, 250, 500, 0.35, 1);
    await title.endGroup();

    await title.startTriggerGroup('Passing', 2500, 3200, 1);
    await title.fade(Easing.None, 0, 150, 1, 0);
    await title.fade(Easing.None, 150, 300, 0, 1);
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
    await particle.move(Easing.OutExpo, 0, 3000, { x: 160, y: 320 }, { x: 500, y: 120 });
    await particle.scale(Easing.InQuad, 0, 3000, 1, 0);
    await particle.additive(0, 3000);
    await foreground.createSample('audio/hit.wav', 2500, 80);

    // A nested segment with reversed depth and custom indices.
    const group = await this.getLayer('Group');
    const child = await group.createSegment();
    await child.reverseDepth(true);
    await child.addIndex(3);
    await child.addIndex(-1);
    const accent = await child.createSprite('sb/accent.png', OsbOrigin.Centre, {
      x: 320,
      y: 360,
    });
    await accent.command({
      kind: 'move',
      startTime: 0,
      endTime: 1500,
      easing: Easing.None,
      start: { x: 320, y: 360 },
      end: { x: 320, y: 300 },
      cubicBezier: [0.42, 0, 0.58, 1],
    });
  }
}

async function main(): Promise<void> {
  const effect = new SimpleStoryboard();
  try {
    await effect.generate();

    // Inspect the live model and helper-created handles.
    const storyboard = await effect.storyboard();
    const spriteCount = await effect.spriteCount();
    const report = await osb.diagnostics.diagnoseStoryboard(storyboard);

    // Lossless `.osb` export from the live model.
    const exported = await osb.optimize.optimizeStoryboard({
      storyboard,
      options: {},
      exportSettings: { useFloatForTime: false, numberPrecision: 3 },
    });
    const parsed = await Parsing.parseOsb({ text: exported.osb });

    // Round-trip `.osu` text through the parser/exporter, and load it into the
    // live generator context.
    const beatmap = await Parsing.parseOsu({ text: BEATMAP });
    const loaded = await effect.runtime.generator.loadBeatmap({ text: BEATMAP });
    const beatmapCount = await effect.runtime.generator.beatmapCount();

    // Write the generated `.osb` with the toolkit IO surface.
    const outputPath = join(tmpdir(), 'osbtk-simple-storyboard.osb');
    osb.io.writeText(outputPath, exported.osb);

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
      bytes: osb.io.fileSize(outputPath),
    });
  } finally {
    effect.free();
  }
}

await main();
