// Worlds, scene/camera selection and timeline mapsets/difficulties.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/worlds-and-timelines.ts

import { OsbOrigin, Parsing, client } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const world = await client.world.create({ name: 'main' });
  const space = await client.world.space({ world });
  const near = await client.world.lodAt({ world, distance: 0 });
  const far = await client.world.lodAt({ world, distance: space.size.x });
  const sharp = await client.world.dofAt({ world, distance: space.dofFocus });
  const blurred = await client.world.dofAt({
    world,
    distance: space.dofFocus + space.dofRange * 2,
  });

  const sprite = await client.scene2d.createSprite({
    texturePath: 'sb/dot.png',
    origin: OsbOrigin.Centre,
  });
  const scene = await client.scene2d.addChild({ child: sprite, scene: { name: 'scene' } });
  const low = await client.camera2d.create();
  const high = await client.camera2d.create();
  high.name = 'high';
  high.index = 10;
  high.position = {
    keys: [
      { time: 0, value: [0, 0] },
      { time: 100, value: [20, 0] },
    ],
  };
  let worldWithCameras = await client.world.addScene({ world, scene: { scene2d: scene } });
  worldWithCameras = await client.world.addCamera({
    world: worldWithCameras,
    camera: { camera2d: low },
  });
  worldWithCameras = await client.world.addCamera({
    world: worldWithCameras,
    camera: { camera2d: high },
  });
  const active = await client.world.activeCamera({ world: worldWithCameras, time: 50 });

  const osu = (version: string, beatMs: number) =>
    `osu file format v14\n\n[General]\nAudioFilename: audio.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:${version}\n[TimingPoints]\n0,${beatMs},4,1,1,100,1,0\n`;
  const easy = await Parsing.parseOsu({ text: osu('Easy', 500) });
  const hard = await Parsing.parseOsu({ text: osu('Hard', 400) });
  let timeline = await client.timelineContext.create({ name: 'context' });
  timeline = await client.timelineContext.assignMapset({
    timeline,
    mapset: { name: 'mapset', beatmaps: [easy, hard] },
  });
  timeline = await client.timelineContext.selectDifficulty({ timeline, difficulty: 'Hard' });
  const context = await client.timelineContext.contextInfo({ timeline, time: 0 });
  const worldWithTimeline = await client.world.addTimeline({ world: worldWithCameras, timeline });

  console.log({
    world: worldWithTimeline.name,
    scale: space.scale,
    lodLevels: space.lodLevels,
    lod: [near.level, far.level],
    dof: [sharp.opacity, blurred.opacity],
    activeCamera: active.name,
    activeDifficulty: context.activeDifficulty,
    bpm: context.bpm,
  });
}

await main();
