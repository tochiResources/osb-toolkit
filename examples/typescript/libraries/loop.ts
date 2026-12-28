// Loop library: detecting periodic signals in sampled values.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/loop.ts

import { createClient } from '@tochii/osb-sdk-js';

const client = createClient();

// Look for a repeating pattern in sampled values: the shortest period between min and max that
// repeats within the tolerance, so the commands can become a loop.
function main(): void {
    const loop = client.loop.detect({
        samples: [
            { time: 0, value: 0 },
            { time: 10, value: 0.5 },
            { time: 20, value: 0 },
            { time: 30, value: 0.5 },
            { time: 40, value: 0 },
        ],

        minPeriod: 10,
        maxPeriod: 40,
        tolerance: 0.01,
    });

    console.log(loop);
}

main();
