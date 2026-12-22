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
  createClient,
} from '@tochii/osb-sdk-js';

const client = createClient();

async function main(): Promise<void> {
  const version = client.version();
  const eased = await client.easing.applyEasing({
    easing: OsbEasing.InQuad,
    t: 0.5,
  });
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
    // Scalar helpers live on Math; vectors, matrices and colors have their own classes.
    clamp: await CoreMath.clamp(5, 0, 1),
    lerp: await CoreMath.lerp(0, 10, 0.25),
    vec2Add: await client.vector2.add(Vector2(1, 2), Vector2(3, 4)),
    vec2Dot: Vector2(1, 2).dot(Vector2(3, 4)),
    matrixIdentity: await client.matrix4.identity(),
    colorLerp: await client.color.lerp(Color4.Red, Color4.Blue, 0.5),
    colorMix: Color4.Red.lerp(Color4.Blue, 0.5),
    pi: CoreMath.PI,
  };

  console.log({ version, eased, customEased, originVector, inBounds, math });
}

await main();
