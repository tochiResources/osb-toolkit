// Core concepts: version, easing, origin vectors, bounds and typed math.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/core.ts

import { CoreMath, CubicBezierEasing, Easing, OsbOrigin, client } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const version = client.version();
  const eased = await client.easing.applyEasing({ easing: Easing.InQuad, t: 0.5 });
  const customEased = await client.easing.easingValue({
    t: 0.5,
    cubicBezier: CubicBezierEasing(0.42, 0, 0.58, 1),
  });
  const originVector = await client.origin.getOriginVector({
    origin: OsbOrigin.Centre,
    width: 100,
    height: 100,
  });
  const inBounds = await client.origin.inScreenBounds({
    position: { x: 427, y: 240 },
    size: { x: 100, y: 100 },
    rotation: 0,
    origin: originVector,
  });
  const math = {
    clamp: await CoreMath.clamp({ value: 5, min: 0, max: 1 }),
    lerp: await CoreMath.lerp({ a: 0, b: 10, t: 0.25 }),
    vec2Add: await CoreMath.vec2Add({ a: { x: 1, y: 2 }, b: { x: 3, y: 4 } }),
    matrixIdentity: await CoreMath.matrixIdentity(),
    colorLerp: await CoreMath.colorLerp({
      a: { r: 1, g: 0, b: 0, a: 1 },
      b: { r: 0, g: 0, b: 1, a: 1 },
      t: 0.5,
    }),
    pi: CoreMath.PI,
  };

  console.log({ version, eased, customEased, originVector, inBounds, math });
}

await main();
