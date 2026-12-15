// Optimize library: storyboard/beatmap optimization, export and live-model export.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/optimize.ts

import { osb } from '@tochii/osb-sdk-js';

import { OSB, OSU } from '../shared/helpers';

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
  const optimizedOsb = await osb.optimize.optimizeOsb({ text: OSB, options: optimizeOptions });
  const optimizedOsu = await osb.optimize.optimizeOsu({ text: OSU });
  const exportedOsb = await osb.optimize.exportOsb({
    text: OSB,
    exportSettings: { numberPrecision: 3 },
  });
  const exportedStoryboard = await osb.optimize.exportStoryboard({
    storyboard: { layers: [] },
    exportSettings: { useFloatForMove: true },
  });
  const optimizedStoryboard = await osb.optimize.optimizeStoryboard({
    storyboard: { layers: [] },
    options: optimizeOptions,
    exportSettings: { numberPrecision: 3 },
  });

  console.log({
    osb: optimizedOsb.osb.length,
    osu: optimizedOsu.text.length,
    exportedOsb: exportedOsb.length,
    exportedStoryboard: exportedStoryboard.length,
    optimizedStoryboard: optimizedStoryboard.osb.length,
  });
}

await main();
