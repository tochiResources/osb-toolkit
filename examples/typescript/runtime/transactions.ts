// Runtime and generator transaction rollback/commit behavior.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/transactions.ts

import { OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  await createStoryboard({ width: 640, height: 480 }, async sb => {
    const foreground = await sb.getLayer('Foreground');

    sb.beginTransaction();
    await foreground.createSprite('sb/temporary.png', OsbOrigin.Centre);
    const rolledBack = sb.rollbackTransaction();

    sb.beginTransaction();
    await foreground.createSprite('sb/committed.png', OsbOrigin.Centre);
    const committed = sb.commitTransaction();

    await sb.generator.beginTransaction();
    const generatorRolledBack = await sb.generator.rollbackTransaction();
    await sb.generator.beginTransaction();
    const generatorCommitted = await sb.generator.commitTransaction();

    console.log({ rolledBack, committed, generatorRolledBack, generatorCommitted });
  });
}

await main();
