// Worlds, scene/camera selection and timeline mapsets/difficulties.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/worlds-and-timelines.ts

import { OsbOrigin, Parsing, SceneKind, osb } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const world = await osb.world.create({ name: 'main' });
  const space = await osb.world.space({ world });
  const near = await osb.world.lodAt({ world, distance: 0 });
  const far = await osb.world.lodAt({ world, distance: space.size.x });
  const sharp = await osb.world.dofAt({ world, distance: space.dofFocus });
  const blurred = await osb.world.dofAt({
    world,
    distance: space.dofFocus + space.dofRange * 2,
  });

  const sprite = (
    await osb.generator.createSprite({
      dimension: SceneKind.Scene2d,
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    })
  ).node2d!;
  const scene = await osb.scene2d.addChild({ child: sprite, scene: { name: 'scene' } });
  const low = await osb.scene2d.createCamera();
  const high = await osb.scene2d.createCamera();
  high.name = 'high';
  high.index = 10;
  high.position = {
    keys: [
      { time: 0, value: [0, 0] },
      { time: 100, value: [20, 0] },
    ],
  };
  let withCameras = await osb.scene2d.addCamera({ scene, camera: low });
  withCameras = await osb.scene2d.addCamera({ scene: withCameras, camera: high });
  const active = await osb.scene2d.activeCamera({ scene: withCameras, time: 50 });

  const osu = (version: string, beatMs: number) =>
    `osu file format v14\n\n[General]\nAudioFilename: audio.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:${version}\n[TimingPoints]\n0,${beatMs},4,1,1,100,1,0\n`;
  const easy = await Parsing.parseOsu({ text: osu('Easy', 500) });
  const hard = await Parsing.parseOsu({ text: osu('Hard', 400) });
  let timeline = await osb.timelineContext.create({ name: 'context' });
  timeline = await osb.timelineContext.assignMapset({
    timeline,
    mapset: { name: 'mapset', beatmaps: [easy, hard] },
  });
  timeline = await osb.timelineContext.selectDifficulty({ timeline, difficulty: 'Hard' });
  const context = await osb.timelineContext.contextInfo({ timeline, time: 0 });
  const worldWithTimeline = await osb.world.addTimeline({ world, timeline });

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
