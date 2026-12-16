// Live generator scene operations and file-backed mapset/project queries.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/generator-scene-and-files.ts

import { join } from 'node:path';

import { OsbLayer, createStoryboard, client } from '@tochii/osb-sdk-js';

import { OSU, attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = createTempRoot('runtime-generator');
  client.io.writeText(join(root, 'map.osu'), OSU);
  const projectFile = join(root, 'project.txt');
  client.io.writeText(projectFile, 'project metadata');

  try {
    await createStoryboard({ width: 640, height: 480 }, async sb => {
      const generated = await sb.generate();
      const layer = await sb.getLayer('Foreground');
      const layerHandle = layer.handle;
      const groupHandle = await sb.createGroup({
        parent: { layer: layerHandle },
      });
      const createdLayer = await sb.getLayer({
        name: 'Lyrics',
        osbLayer: OsbLayer.Overlay,
      });
      const gotLayer = await sb.getLayer(createdLayer.handle);
      const imported = await sb.importOsb(
        '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
      );
      const storyboard = await sb.storyboard();
      const spriteCount = await sb.spriteCount();
      const audioDuration = await sb.audioDuration();
      const generatorFftFrequency = await sb.getFftFrequency({
        customFrequency: 1000,
      });
      const mapset = await attempt('Generator.loadMapset', () => sb.loadMapset(root));
      const mapsetFile = await attempt('Generator.readMapsetFile', () =>
        sb.readMapsetFile('map.osu')
      );
      const mapsetBitmap = await attempt('Generator.getMapsetBitmap', () =>
        sb.getMapsetBitmap('bg.png')
      );
      const projectBitmap = await attempt('Generator.getProjectBitmap', () =>
        sb.getProjectBitmap(projectFile)
      );
      const anyBitmap = await attempt('Generator.getBitmap', () => sb.getBitmap(projectFile));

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
    client.io.removeDirAll(root);
  }
}

await main();
