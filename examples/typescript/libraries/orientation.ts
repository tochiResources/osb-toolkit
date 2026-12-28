// Orientation library: resolving sprite orientation against a 3D camera context.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/orientation.ts

import { createClient } from '@tochii/osb-sdk-js';

import { cameraContext } from '../helpers';

const client = createClient();

// Resolve the camera's orientation (where it looks and which way is up) from its context.
function main(): void {
    const orientation = client.orientation.resolve({
        orientation: { mode: 'legacy', axis: 'unitX' },
        context: cameraContext,
    });

    console.log(orientation);
}

main();
