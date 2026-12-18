// Runtime and generator transaction rollback/commit behavior.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/transactions.ts

import { OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  await createStoryboard({ width: 640, height: 480 }, async generator => {
    const foreground = await generator.getLayer('Foreground');

    generator.beginTransaction();
    await foreground.createSprite('sb/temporary.png', OsbOrigin.Centre);
    const rolledBack = generator.rollbackTransaction();

    generator.beginTransaction();
    await foreground.createSprite('sb/committed.png', OsbOrigin.Centre);
    const committed = generator.commitTransaction();

    await generator.beginTransaction();
    const generatorRolledBack = await generator.rollbackTransaction();
    await generator.beginTransaction();
    const generatorCommitted = await generator.commitTransaction();

    console.log({
      rolledBack,
      committed,
      generatorRolledBack,
      generatorCommitted,
    });
  });
}

await main();
