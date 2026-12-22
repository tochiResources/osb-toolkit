// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/diagnostics.ts

import { Parsing, createClient } from '@tochii/osb-sdk-js';

import { OSB, OSU } from '../shared/helpers';

const client = createClient();

async function main(): Promise<void> {
  const beatmap = await Parsing.parseOsu(OSU);
  const results = {
    osu: await client.diagnostics.diagnoseOsu(OSU),
    osb: await client.diagnostics.diagnoseOsb(OSB),
    beatmap: await client.diagnostics.diagnoseBeatmap({ beatmap }),
    storyboard: await client.diagnostics.diagnoseStoryboard({
      storyboard: { layers: [] },
    }),
  };

  console.log(results);
}

await main();
