// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/timeline-context.ts

import { Generator, Object2d, OsbOrigin, Parsing, Scene2d, client } from '@tochii/osb-sdk-js';

import { OSU } from '../shared/helpers';

async function main(): Promise<void> {
  const easyText = OSU.replace('Version:Normal', 'Version:Easy');
  const hardText = OSU.replace('Version:Normal', 'Version:Hard').replace('0,500,4', '0,400,4');
  const easy = await Parsing.parseOsu({ text: easyText });
  const hard = await Parsing.parseOsu({ text: hardText });

  let timeline = await client.timelineContext.create({
    name: 'runtime-timeline',
    startTime: 0,
    endTime: 4000,
  });
  timeline = await client.timelineContext.assignMapset({
    timeline,
    mapset: { name: 'demo-mapset', beatmaps: [easy, hard] },
    select: true,
  });
  const selected = await client.timelineContext.selectDifficulty({
    timeline,
    difficulty: 'Hard',
  });
  const active = await client.timelineContext.activeBeatmap({ timeline: selected });
  const info = await client.timelineContext.contextInfo({ timeline: selected, time: 1000 });

  const sceneClient = new Scene2d();
  const root = await sceneClient.createNode();
  const sprite = await sceneClient.createSprite({
    texturePath: 'sb/dot.png',
    name: 'dot',
    origin: OsbOrigin.Centre,
  });
  const rootObject = new Object2d(root.value as never);
  const withChild = await rootObject.addChild(sprite.value as never);
  rootObject.dispose();
  sceneClient.dispose();
  const scene = {
    name: 'timeline-scene',
    root: withChild.value,
  };
  const timelineWithScene = await client.timelineContext.addScene({
    timeline: selected,
    scene: { scene2d: scene } as never,
  });

  const generator = new Generator();
  try {
    let world = await generator.createWorld({ name: 'timeline-world' });
    world = await world.addTimeline({ timeline: timelineWithScene });
    const activeTimeline = await world.activeTimeline({ time: 1000 });
    const baked = await world.generate({ options: { startTime: 0, endTime: 0 } });

    console.log({
      timeline: timelineWithScene.name,
      mapset: info.activeMapset,
      difficulty: info.activeDifficulty,
      activeBeatmap: active.beatmap?.version,
      bpm: info.bpm,
      activeTimeline: { found: activeTimeline.found, name: activeTimeline.name },
      sprites: baked.layers.reduce((count, layer) => count + layer.sprites.length, 0),
    });
  } finally {
    generator.dispose();
  }
}

await main();
