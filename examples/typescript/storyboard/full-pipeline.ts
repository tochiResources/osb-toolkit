// End-to-end storyboard pipeline: beatmap parsing -> timeline context ->
// scene graph -> world bake -> diagnostics -> optimized `.osb` export ->
// parser round-trip -> host file output.
//
// Run from the repository root:
//   yarn tsx examples/typescript/storyboard/full-pipeline.ts

import { join } from 'node:path';

import {
  Generator,
  Object2d,
  OsbLayer,
  OsbOrigin,
  Parsing,
  Scene2d,
  client,
} from '@tochii/osb-sdk-js';

import { OSU, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const easy = await Parsing.parseOsu({ text: OSU.replace('Version:Normal', 'Version:Easy') });
  const hard = await Parsing.parseOsu({
    text: OSU.replace('Version:Normal', 'Version:Hard').replace('0,500,4', '0,400,4'),
  });

  let timeline = await client.timelineContext.create({
    name: 'full-pipeline',
    startTime: 0,
    endTime: 1000,
  });
  timeline = await client.timelineContext.assignMapset({
    timeline,
    mapset: { name: 'pipeline-mapset', beatmaps: [easy, hard] },
    select: true,
  });
  timeline = await client.timelineContext.selectDifficulty({ timeline, difficulty: 'Hard' });
  const activeBeatmap = await client.timelineContext.activeBeatmap({ timeline });
  const info = await client.timelineContext.contextInfo({ timeline, time: 500 });

  const sceneClient = new Scene2d();
  const root = await sceneClient.createNode({
    name: 'root',
    layer: OsbLayer.Foreground,
  });
  const backdrop = await sceneClient.createSprite({
    texturePath: 'sb/bg.png',
    name: 'backdrop',
    origin: OsbOrigin.Centre,
  });
  const backdropModel = backdrop.value as never as { transform?: unknown };
  backdropModel.transform = {
    position: {
      keys: [
        { time: 0, value: [427, 240] },
        { time: 1000, value: [427, 230] },
      ],
    },
    scale: {
      keys: [
        { time: 0, value: [1.05, 1.05] },
        { time: 1000, value: [1, 1] },
      ],
    },
    opacity: { keys: [{ time: 0, value: [1] }] },
  };
  const title = await sceneClient.createSprite({
    texturePath: 'sb/title.png',
    name: 'title',
    origin: OsbOrigin.Centre,
  });
  const titleModel = title.value as never as { transform?: unknown };
  titleModel.transform = {
    position: { keys: [{ time: 0, value: [427, 220] }] },
    opacity: {
      keys: [
        { time: 0, value: [0] },
        { time: 500, value: [1] },
      ],
    },
  };
  const rootObject = new Object2d(root.value as never);
  const withChildren = await rootObject.addChildren([backdropModel, titleModel] as never);
  rootObject.dispose();
  sceneClient.dispose();
  const scene = { root: withChildren.value };
  const timelineWithScene = await client.timelineContext.addScene({
    timeline,
    scene: { scene2d: scene } as never,
  });

  const generator = new Generator();
  try {
    let world = await generator.createWorld({ name: 'pipeline-world' });
    world = await world.addTimeline({ timeline: timelineWithScene });
    const storyboard = await world.generate({ options: { startTime: 0, endTime: 1000 } });
    const report = await client.diagnostics.diagnoseStoryboard({ storyboard });
    const exported = await client.optimize.optimizeStoryboard({
      storyboard,
      options: {},
      exportSettings: { useFloatForTime: false, numberPrecision: 3 },
    });
    const parsed = await Parsing.parseOsb({ text: exported.osb });

    const rootDir = await createTempRoot('full-pipeline');
    const outputPath = join(rootDir, 'full-pipeline.osb');
    await client.io.writeString({ path: outputPath, content: exported.osb });
    const bytes = await client.io.fileSize({ path: outputPath });
    await client.io.removeDirAll({ path: rootDir });

    console.log({
      difficulty: info.activeDifficulty,
      activeBeatmap: activeBeatmap.beatmap?.version,
      bpm: info.bpm,
      layers: storyboard.layers.length,
      sprites: storyboard.layers.reduce((count, layer) => count + layer.sprites.length, 0),
      parsedSprites: parsed.spriteCount,
      diagnostics: { errors: report.errorCount, warnings: report.warningCount },
      commandsBefore: exported.stats.commandsBefore,
      commandsAfter: exported.stats.commandsAfter,
      bytes,
    });
  } finally {
    generator.dispose();
  }
}

await main();
