// Parsing library: `.osu`, `.osb` and model parsing.
// `.osu` export and `.osz` archives live on IO; curve simplification on Curve.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/parsing.ts

import { join } from 'node:path';

import { Curve, Parsing, createClient } from '@tochii/osb-sdk-js';

import { OSB, OSU, createTempRoot } from '../helpers';

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot('libraries-parsing', client);
    const osuPath = join(root, 'map.osu');
    const oszPath = join(root, 'map.osz');
    const oszDir = join(root, 'osz');
    await client.io.writeString(osuPath, OSU);
    await client.io.createDirAll(oszDir);

    // Parse `.osu` and `.osb` text into objects.
    try {
        const beatmap = Parsing.parseOsu(OSU);
        const parsedOsb = Parsing.parseOsb(OSB);

        const simplified = Curve.simplify(
            [
                { x: 0, y: 0 },
                { x: 1, y: 0.05 },
                { x: 2, y: 0 },
            ],

            0.1
        );

        // Write the beatmap back as `.osu` text.
        const exportedOsu = await client.io.exportOsu(beatmap);
        // Archives pack and unpack mapset files.
        const exportArchive = await client.io.exportOsz(oszPath, [osuPath]);
        const importArchive = await client.io.importOsz(oszPath, oszDir);

        console.log({
            audio: beatmap.audioFilename,
            parsedOsb: parsedOsb.spriteCount,
            simplified: simplified.points.length,
            exportedOsu: exportedOsu.text.length,
            exportArchive,
            importArchive,
        });
    } finally {
        await client.io.removeDirAll(root);
    }
}

await main();
