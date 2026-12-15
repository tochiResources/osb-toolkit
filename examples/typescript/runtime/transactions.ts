// Runtime and generator transaction rollback/commit behavior.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/transactions.ts

import { OsbOrigin, Runtime } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const runtime = new Runtime(640, 480);
  try {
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
  } finally {
    runtime.dispose();
  }
}

await main();
