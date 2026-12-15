// Live generator scene operations and file-backed mapset/project queries.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/generator-scene-and-files.ts

import { join } from 'node:path';

import { OsbLayer, createStoryboard, osb } from '@tochii/osb-sdk-js';

import { OSU, attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = createTempRoot('runtime-generator');
  osb.io.writeText(join(root, 'map.osu'), OSU);
  const projectFile = join(root, 'project.txt');
  osb.io.writeText(projectFile, 'project metadata');

  try {
    await createStoryboard({ width: 640, height: 480 }, async runtime => {
      const generated = await runtime.generator.generate();
      const layerHandle = await runtime.generator.layerHandle('Foreground');
      const groupHandle = await runtime.generator.createGroup({
        parent: { layer: layerHandle },
      });
      const createdLayer = await runtime.generator.createLayer({
        name: 'Lyrics',
        osbLayer: OsbLayer.Overlay,
      });
      const gotLayer = await runtime.generator.getLayer('Lyrics');
      const imported = await runtime.generator.importOsb(
        '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
      );
      const storyboard = await runtime.generator.storyboard();
      const spriteCount = await runtime.generator.spriteCount();
      const audioDuration = await runtime.generator.audioDuration();
      const generatorFftFrequency = await runtime.generator.getFftFrequency({
        customFrequency: 1000,
      });
      const mapset = await attempt('Generator.loadMapset', () =>
        runtime.generator.loadMapset(root)
      );
      const mapsetFile = await attempt('Generator.readMapsetFile', () =>
        runtime.generator.readMapsetFile('map.osu')
      );
      const mapsetBitmap = await attempt('Generator.getMapsetBitmap', () =>
        runtime.generator.getMapsetBitmap('bg.png')
      );
      const projectBitmap = await attempt('Generator.getProjectBitmap', () =>
        runtime.generator.getProjectBitmap(projectFile)
      );
      const anyBitmap = await attempt('Generator.getBitmap', () =>
        runtime.generator.getBitmap(projectFile)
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
    osb.io.removeDirAll(root);
  }
}

await main();
