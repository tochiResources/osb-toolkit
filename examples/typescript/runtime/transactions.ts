// Runtime and generator transaction rollback/commit behavior.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/transactions.ts

import { OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

function main(): void {
    createStoryboard({ width: 640, height: 480 }, generator => {
        const foreground = generator.getLayer('Foreground');

        // Changes made inside a transaction are dropped by `rollbackTransaction`...
        generator.beginTransaction();
        foreground.createSprite('sb/temporary.png', OsbOrigin.Centre);
        const rolledBack = generator.rollbackTransaction();

        generator.beginTransaction();

        foreground.createSprite('sb/committed.png', OsbOrigin.Centre);
        const committed = generator.commitTransaction();

        generator.beginTransaction();
        const generatorRolledBack = generator.rollbackTransaction();
        generator.beginTransaction();
        const generatorCommitted = generator.commitTransaction();

        console.log({
            rolledBack,
            committed,
            generatorRolledBack,
            generatorCommitted,
        });
    });
}

main();
