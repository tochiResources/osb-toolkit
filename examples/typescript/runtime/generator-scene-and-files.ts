// Live generator scene operations and file-backed mapset/project queries.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/generator-scene-and-files.ts

import { join } from 'node:path';

import { OsbLayer, createStoryboard, createClient } from '@tochii/osb-sdk-js';

import { OSU, attempt, createTempRoot } from '../helpers';

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot('runtime-generator', client);
    await client.io.writeString({ path: join(root, 'map.osu'), content: OSU });
    const projectFile = join(root, 'project.txt');
    await client.io.writeString(projectFile, 'project metadata');

    try {
        createStoryboard({ width: 640, height: 480 }, generator => {
            const generated = generator.generate();
            const layer = generator.getLayer('Foreground');
            const layerHandle = layer.handle;
            const groupHandle = generator.createGroup(layer);

            const createdLayer = generator.getLayer({
                name: 'Lyrics',
                osbLayer: OsbLayer.Overlay,
            });

            const gotLayer = generator.getLayer(createdLayer.handle);

            // Import an existing `.osb` into the storyboard being built.
            const imported = generator.importOsb(
                '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
            );

            const storyboard = generator.storyboard();
            const spriteCount = generator.spriteCount();

            // Audio helpers: the track length and its spectrum.
            const audioDuration = generator.audioDuration();

            const generatorFftFrequency = generator.getFftFrequency({
                customFrequency: 1000,
            });

            // Mapset and project files: read text files and load bitmaps relative to each folder.
            const mapset = attempt('Generator.loadMapset', () => generator.loadMapset(root));

            const mapsetFile = attempt('Generator.readMapsetFile', () =>
                generator.readMapsetFile('map.osu')
            );

            const mapsetBitmap = attempt('Generator.getMapsetBitmap', () =>
                generator.getMapsetBitmap('bg.png')
            );

            const projectBitmap = attempt('Generator.getProjectBitmap', () =>
                generator.getProjectBitmap(projectFile)
            );

            const anyBitmap = attempt('Generator.getBitmap', () =>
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
        await client.io.removeDirAll(root);
    }
}

await main();
