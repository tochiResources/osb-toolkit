// Parsing library: `.osu`, `.osb` and model parsing.
// `.osu` export and `.osz` archives live on IO; curve simplification on Curve.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/parsing.ts

import { join } from 'node:path';

import { Curve, Parsing, createClient } from '@tochii/osb-sdk-js';

import { OSB, OSU, createTempRoot } from '../shared/helpers';

const client = createClient();

async function main(): Promise<void> {
  const root = await createTempRoot('libraries-parsing');
  const osuPath = join(root, 'map.osu');
  const oszPath = join(root, 'map.osz');
  const oszDir = join(root, 'osz');
  await client.io.writeString(osuPath, OSU);
  await client.io.createDirAll(oszDir);

  try {
    const beatmap = await Parsing.parseOsu(OSU);
    const parsedOsb = await Parsing.parseOsb(OSB);
    const simplified = await Curve.simplify(
      [
        { x: 0, y: 0 },
        { x: 1, y: 0.05 },
        { x: 2, y: 0 },
      ],
      0.1
    );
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
