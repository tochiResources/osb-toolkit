// Core concepts: version, easing, origin vectors, bounds and typed math.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/core.ts

import {
  Color4,
  CoreMath,
  CubicBezierEasing,
  OsbEasing,
  OsbOrigin,
  Vector2,
  client,
} from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const version = client.version();
  const eased = await client.easing.applyEasing({ easing: OsbEasing.InQuad, t: 0.5 });
  const customEased = await client.easing.easingValue({
    t: 0.5,
    easing: CubicBezierEasing(0.42, 0, 0.58, 1),
  });
  const originVector = await client.origin.getOriginVector({
    origin: OsbOrigin.Centre,
    width: 100,
    height: 100,
  });
  const inBounds = await client.origin.inScreenBounds({
    position: Vector2(427, 240),
    size: Vector2(100, 100),
    rotation: 0,
    origin: originVector,
  });
  const math = {
    clamp: await CoreMath.clamp({ value: 5, min: 0, max: 1 }),
    lerp: await CoreMath.lerp({ a: 0, b: 10, t: 0.25 }),
    vec2Add: await CoreMath.vec2Add({ a: Vector2(1, 2), b: Vector2(3, 4) }),
    vec2Dot: Vector2(1, 2).dot(Vector2(3, 4)),
    matrixIdentity: await CoreMath.matrixIdentity(),
    colorLerp: await CoreMath.colorLerp({
      a: Color4.Red,
      b: Color4.Blue,
      t: 0.5,
    }),
    colorMix: Color4.Red.lerp(Color4.Blue, 0.5),
    pi: CoreMath.PI,
  };

  console.log({ version, eased, customEased, originVector, inBounds, math });
}

await main();
