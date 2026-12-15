// Command helper client: selection, transforms, easing, quantization and generic call.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/command.ts

import { CoreCommand, Easing, type StoryboardCommand } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const commands: StoryboardCommand[] = [
    {
      kind: 'fade',
      startTime: 0,
      endTime: 100,
      easing: Easing.None,
      cubicBezier: undefined,
      start: { kind: 'scalar', value: 0 },
      end: { kind: 'scalar', value: 1 },
    },
    {
      kind: 'fade',
      startTime: 200,
      endTime: 300,
      easing: Easing.None,
      cubicBezier: undefined,
      start: { kind: 'scalar', value: 1 },
      end: { kind: 'scalar', value: 0 },
    },
  ] as StoryboardCommand[];
  const commandOptions = { commands };
  const results = {
    align: await CoreCommand.alignCommands({
      ...commandOptions,
      beat: 500,
      offset: 0,
      subdivision: 4,
      valueStep: 0,
    }),
    applyBezier: await CoreCommand.applyBezier({
      ...commandOptions,
      kind: 'fade',
      x1: 0.42,
      y1: 0,
      x2: 0.58,
      y2: 1,
      samples: 4,
    }),
    applyEasing: await CoreCommand.applyEasing({
      ...commandOptions,
      kind: 'fade',
      easing: Easing.OutQuad,
      samples: 4,
    }),
    call: await CoreCommand.call({
      name: 'command.shiftCommands',
      input: { ...commandOptions, delta: 50 },
    }),
    duplicate: await CoreCommand.duplicateCommands({
      ...commandOptions,
      offset: 1000,
      count: 2,
    }),
    filter: await CoreCommand.filterCommands({
      ...commandOptions,
      kind: 'fade',
      start: 0,
      end: 150,
    }),
    flatten: await CoreCommand.flattenCommands({ ...commandOptions, mode: 'mean' }),
    map: await CoreCommand.mapCommands({
      ...commandOptions,
      valueScale: 2,
      valueOffset: 0,
    }),
    merge: await CoreCommand.mergeCommands({ ...commandOptions, tolerance: 0 }),
    quantize: await CoreCommand.quantizeCommands({
      ...commandOptions,
      timeStep: 50,
      valueStep: 0.1,
    }),
    randomize: await CoreCommand.randomizeCommands({
      ...commandOptions,
      seed: 1,
      min: 0,
      max: 1,
    }),
    remove: await CoreCommand.removeCommands({
      ...commandOptions,
      kind: 'fade',
      start: 0,
      end: 100,
    }),
    reverse: await CoreCommand.reverseCommands({ ...commandOptions, start: 0, end: 300 }),
    scale: await CoreCommand.scaleCommands({
      ...commandOptions,
      factor: 2,
      anchor: 0,
    }),
    select: await CoreCommand.selectCommands({ ...commandOptions, start: 150 }),
    setEasing: await CoreCommand.setEasing({ ...commandOptions, easing: Easing.OutQuad }),
    shift: await CoreCommand.shiftCommands({ ...commandOptions, delta: 100 }),
    split: await CoreCommand.splitCommands({ ...commandOptions, at: 150 }),
  };

  console.log(results);
}

await main();
