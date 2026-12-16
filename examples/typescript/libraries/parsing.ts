// Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/parsing.ts

import { join } from 'node:path';

import { Parsing, client } from '@tochii/osb-sdk-js';

import { OSB, OSU, attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = await createTempRoot('libraries-parsing');
  const osuPath = join(root, 'map.osu');
  await client.io.writeString({ path: osuPath, content: OSU });
  const oszPath = join(root, 'map.osz');
  const oszDir = join(root, 'osz');
  await client.io.createDirAll({ path: oszDir });

  try {
    const beatmap = await Parsing.parseOsu({ text: OSU });
    const parsedFile = await attempt('Parsing.parseOsuFile', () =>
      Parsing.parseOsuFile({ path: osuPath })
    );
    const parsedOsb = await Parsing.parseOsb({ text: OSB });
    const simplified = await Parsing.simplify({
      points: [
        { x: 0, y: 0 },
        { x: 1, y: 0.05 },
        { x: 2, y: 0 },
      ],
      tolerance: 0.1,
    });
    const exportedOsu = await Parsing.exportOsu({ beatmap });
    const exportArchive = await Parsing.exportOsz({
      output: oszPath,
      files: [osuPath],
    }).catch(error => ({ error: String(error) }));
    const importArchive = await Parsing.importOsz({
      path: oszPath,
      outputDir: oszDir,
    }).catch(error => ({ error: String(error) }));

    console.log({
      audio: beatmap.audioFilename,
      parsedFile: 'title' in parsedFile ? parsedFile.title : parsedFile.unavailable,
      parsedOsb: parsedOsb.spriteCount,
      simplified: simplified.points.length,
      exportedOsu: exportedOsu.text.length,
      importArchive,
      exportArchive,
    });
  } finally {
    await client.io.removeDirAll({ path: root });
  }
}

await main();
