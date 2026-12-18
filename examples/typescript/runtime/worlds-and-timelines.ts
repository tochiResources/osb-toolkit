// Worlds, scene/camera selection and timeline mapsets/difficulties.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/worlds-and-timelines.ts

import {
  Camera2d as Camera2dClient,
  Generator,
  Object2d,
  OsbOrigin,
  Parsing,
  Scene2d,
  client,
} from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const generator = new Generator();
  try {
    const world = await generator.createWorld({ name: 'main' });
    const space = await world.space();
    const near = await world.lodAt(0);
    const far = await world.lodAt(space.size.x);
    const sharp = await world.dofAt(space.dofFocus);
    const blurred = await world.dofAt(space.dofFocus + space.dofRange * 2);

    const sceneClient = new Scene2d();
    const root = await sceneClient.createNode();
    const sprite = await (
      await sceneClient.getLayer2d()
    ).createSprite('sb/dot.png', OsbOrigin.Centre);
    const rootObject = new Object2d(root.value as never);
    const withChild = await rootObject.addChild(sprite.value as never);
    rootObject.dispose();
    sceneClient.dispose();
    const scene = { name: 'scene', root: withChild.value };

    const low = await generator.createCamera2d();
    const high = new Camera2dClient({
      ...(await generator.createCamera2d()).value,
      name: 'high',
      index: 10,
      position: {
        keys: [
          { time: 0, value: [0, 0] },
          { time: 100, value: [20, 0] },
        ],
      },
    } as never);
    let worldWithCameras = await world.addScene({
      scene: { scene2d: scene },
    } as never);
    worldWithCameras = await worldWithCameras.addCamera({
      camera: { camera2d: low.value },
    });
    worldWithCameras = await worldWithCameras.addCamera({
      camera: { camera2d: high.value },
    });
    const active = await worldWithCameras.activeCamera({ time: 50 });

    const osu = (version: string, beatMs: number) =>
      `osu file format v14\n\n[General]\nAudioFilename: audio.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:${version}\n[TimingPoints]\n0,${beatMs},4,1,1,100,1,0\n`;
    const easy = await Parsing.parseOsu({ text: osu('Easy', 500) });
    const hard = await Parsing.parseOsu({ text: osu('Hard', 400) });
    let timeline = await client.timelineContext.create({ name: 'context' });
    timeline = await client.timelineContext.assignMapset({
      timeline,
      mapset: { name: 'mapset', beatmaps: [easy, hard] },
    });
    timeline = await client.timelineContext.selectDifficulty({
      timeline,
      difficulty: 'Hard',
    });
    const context = await client.timelineContext.contextInfo({
      timeline,
      time: 0,
    });
    const worldWithTimeline = await worldWithCameras.addTimeline({
      timeline,
    });

    low.dispose();
    high.dispose();

    console.log({
      world: worldWithTimeline.value.name,
      scale: space.scale,
      lodLevels: space.lodLevels,
      lod: [near.level, far.level],
      dof: [sharp.opacity, blurred.opacity],
      activeCamera: active.name,
      activeDifficulty: context.activeDifficulty,
      bpm: context.bpm,
    });
  } finally {
    generator.dispose();
  }
}

await main();
