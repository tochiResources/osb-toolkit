// Optimize library: storyboard/beatmap optimization, export and live-model export.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/optimize.ts

import { createClient } from '@tochii/osb-sdk-js';

import { OSB, OSU } from '../shared/helpers';

const client = createClient();

async function main(): Promise<void> {
  const optimizeOptions = {
    deduplicate: true,
    removeRedundant: false,
    mergeAdjacent: false,
    splitThreshold: null,
    flattenLoops: false,
    flattenTriggers: false,
    deduplicateSprites: false,
    sortSprites: false,
  };
  const optimizedOsb = await client.optimize.optimizeOsb(OSB, optimizeOptions);
  const optimizedOsu = await client.optimize.optimizeOsu(OSU);
  // Plain export (no optimization) lives on IO.
  const exportedOsb = await client.io.exportOsb(OSB, {
    exportSettings: { numberPrecision: 3 },
  });
  const exportedStoryboard = await client.io.exportStoryboard(
    { layers: [] },
    { exportSettings: { useFloatForMove: true } }
  );
  const optimizedStoryboard = await client.optimize.optimizeStoryboard(
    { layers: [] },
    optimizeOptions,
    { exportSettings: { numberPrecision: 3 } }
  );

  console.log({
    osb: optimizedOsb.osb.length,
    osu: optimizedOsu.text.length,
    exportedOsb: exportedOsb.length,
    exportedStoryboard: exportedStoryboard.length,
    optimizedStoryboard: optimizedStoryboard.osb.length,
  });
}

await main();
