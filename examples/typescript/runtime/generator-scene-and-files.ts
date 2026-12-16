// Live generator scene operations and file-backed mapset/project queries.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/generator-scene-and-files.ts

import { join } from 'node:path';

import { OsbLayer, createStoryboard, client } from '@tochii/osb-sdk-js';

import { OSU, attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = await createTempRoot('runtime-generator');
  await client.io.writeString({ path: join(root, 'map.osu'), content: OSU });
  const projectFile = join(root, 'project.txt');
  await client.io.writeString({ path: projectFile, content: 'project metadata' });

  try {
    await createStoryboard({ width: 640, height: 480 }, async generator => {
      const generated = await generator.generate();
      const layer = await generator.getLayer('Foreground');
      const layerHandle = layer.handle;
      const groupHandle = await generator.createGroup({
        parent: { layer: layerHandle },
      });
      const createdLayer = await generator.getLayer({
        name: 'Lyrics',
        osbLayer: OsbLayer.Overlay,
      });
      const gotLayer = await generator.getLayer(createdLayer.handle);
      const imported = await generator.importOsb(
        '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
      );
      const storyboard = await generator.storyboard();
      const spriteCount = await generator.spriteCount();
      const audioDuration = await generator.audioDuration();
      const generatorFftFrequency = await generator.getFftFrequency({
        customFrequency: 1000,
      });
      const mapset = await attempt('Generator.loadMapset', () => generator.loadMapset(root));
      const mapsetFile = await attempt('Generator.readMapsetFile', () =>
        generator.readMapsetFile('map.osu')
      );
      const mapsetBitmap = await attempt('Generator.getMapsetBitmap', () =>
        generator.getMapsetBitmap('bg.png')
      );
      const projectBitmap = await attempt('Generator.getProjectBitmap', () =>
        generator.getProjectBitmap(projectFile)
      );
      const anyBitmap = await attempt('Generator.getBitmap', () =>
        generator.getBitmap(projectFile)
      );

      console.log({
        generated: generated.layers.length,
        groupHandle,
        layerHandle,
        createdLayer,
        gotLayer,
        imported,
        storyboard: storyboard.layers.length,
        spriteCount,
        audioDuration,
        generatorFftFrequency,
        mapset,
        mapsetFile,
        mapsetBitmap,
        projectBitmap,
        anyBitmap,
      });
    });
  } finally {
    await client.io.removeDirAll({ path: root });
  }
}

await main();
