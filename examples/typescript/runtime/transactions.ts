// Runtime and generator transaction rollback/commit behavior.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/transactions.ts

import { OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  await createStoryboard({ width: 640, height: 480 }, async runtime => {
    const foreground = await runtime.layer('Foreground');

    runtime.beginTransaction();
    await foreground.createSprite('sb/temporary.png', OsbOrigin.Centre);
    const rolledBack = runtime.rollbackTransaction();

    runtime.beginTransaction();
    await foreground.createSprite('sb/committed.png', OsbOrigin.Centre);
    const committed = runtime.commitTransaction();

    await runtime.generator.beginTransaction();
    const generatorRolledBack = await runtime.generator.rollbackTransaction();
    await runtime.generator.beginTransaction();
    const generatorCommitted = await runtime.generator.commitTransaction();

    console.log({ rolledBack, committed, generatorRolledBack, generatorCommitted });
  });
}

await main();
