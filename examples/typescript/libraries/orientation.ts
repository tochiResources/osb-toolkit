// Orientation library: resolving sprite orientation against a 3D camera context.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/orientation.ts

import { createClient } from '@tochii/osb-sdk-js';

import { cameraContext } from '../shared/helpers';

const client = createClient();

async function main(): Promise<void> {
  const orientation = await client.orientation.resolve({
    orientation: { mode: 'legacy', axis: 'unitX' },
    context: cameraContext,
  });

  console.log(orientation);
}

await main();
