// Core concepts: version, easing, origin vectors, bounds and raw math.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/core.ts

import { Core, CubicBezierEasing, Easing, OsbOrigin, client } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const version = client.version();
  const eased = await Core.applyEasing({ easing: Easing.InQuad, t: 0.5 });
  const customEased = await Core.easingValue({
    t: 0.5,
    cubicBezier: CubicBezierEasing(0.42, 0, 0.58, 1),
  });
  const originVector = await Core.getOriginVector({
    origin: OsbOrigin.Centre,
    width: 100,
    height: 100,
  });
  const inBounds = await Core.inScreenBounds({
    position: { x: 427, y: 240 },
    size: { x: 100, y: 100 },
    rotation: 0,
    origin: originVector,
  });
  const math = await Core.math({
    name: 'vec2.add',
    args: [
      { x: 1, y: 2 },
      { x: 3, y: 4 },
    ],
  });

  console.log({ version, eased, customEased, originVector, inBounds, math });
}

await main();
