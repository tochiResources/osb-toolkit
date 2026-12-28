// Subdivision library: tessellating a quad sprite against a projected grid.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/subdivision.ts

import { createClient } from '@tochii/osb-sdk-js';

import { attempt, cameraContext } from '../helpers';

const client = createClient();

function main(): void {
    const projection = { mode: 'grid', slicesX: 2, slicesY: 2 } as const;

    // Split a sprite into a grid of smaller sprites, so each piece can be projected on its own (for
    // 3D or warps).
    const subdivided = attempt('Subdivision.sprite', () =>
        client.subdivision.sprite({
            anchor: [0.5, 0.5],
            bitmapSize: { x: 100, y: 100 },
            context: cameraContext,
            projection,
        })
    );

    console.log({
        subdivided: 'unavailable' in subdivided ? subdivided.unavailable : subdivided.cells.length,
    });
}

main();
