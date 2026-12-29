// Full storyboard pipeline: recreates the "Angelic layer (Kurubukko Remix)"
// storyboard by [tochiii](https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the TypeScript SDK, then
// diagnoses it, optimizes/exports the `.osb`, parses the result and writes it
// through IO.
//
// Run from the repository root:
//   yarn tsx examples/typescript/storyboard/full-pipeline.ts

import { join } from 'node:path';

import { Parsing, createClient } from '@tochii/osb-sdk-js';

import { createTempRoot } from '../helpers';
import { buildAngelicLayer } from './angelic';

const client = createClient();

async function main(): Promise<void> {
    const storyboard = buildAngelicLayer(client);
    const report = client.diagnostics.diagnoseStoryboard({ storyboard });

    const exported = client.optimize.optimizeStoryboard({
        storyboard,
        options: {},
        exportSettings: { useFloatForTime: false, numberPrecision: 4 },
    });

    const parsed = Parsing.parseOsb(exported.osb);

    const rootDir = await createTempRoot('full-pipeline', client);
    const outputPath = join(rootDir, '2301567.osb');
    await client.io.writeString(outputPath, exported.osb);
    const bytes = await client.io.fileSize(outputPath);
    await client.io.removeDirAll(rootDir);

    console.log({
        layers: storyboard.layers.length,
        sprites: storyboard.layers.reduce((count, layer) => count + layer.sprites.length, 0),
        parsedSprites: parsed.spriteCount,
        diagnostics: {
            errors: report.errorCount,
            warnings: report.warningCount,
        },

        commandsBefore: exported.stats.commandsBefore,
        commandsAfter: exported.stats.commandsAfter,
        bytes,
    });
}

await main();
