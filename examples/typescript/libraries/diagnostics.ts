// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/diagnostics.ts

import { Parsing, client } from '@tochii/osb-sdk-js';

import { OSB, OSU } from '../shared/helpers';

async function main(): Promise<void> {
  const beatmap = await Parsing.parseOsu({ text: OSU });
  const results = {
    osu: await client.diagnostics.diagnoseOsu({ text: OSU }),
    osb: await client.diagnostics.diagnoseOsb({ text: OSB }),
    beatmap: await client.diagnostics.diagnoseBeatmap({ beatmap }),
    storyboard: await client.diagnostics.diagnoseStoryboard({
      storyboard: { layers: [] },
    }),
  };

  console.log(results);
}

await main();
