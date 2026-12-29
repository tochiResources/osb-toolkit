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

function main(): void {
    const version = client.version();

    // Evaluate a named easing, or a custom cubic bezier one, at a progress from 0 to 1.
    const eased = client.easing.applyEasing({
        easing: OsbEasing.InQuad,
        t: 0.5,
    });

    const customEased = client.easing.easingValue({
        t: 0.5,
        easing: CubicBezierEasing(0.42, 0, 0.58, 1),
    });

    // Origins: the offset an origin puts on a sprite of a given size, and whether a sprite is on
    // screen.
    const originVector = client.origin.getOriginVector({
        origin: OsbOrigin.Centre,
        width: 100,
        height: 100,
    });

    const inBounds = client.origin.inScreenBounds({
        position: Vector2(427, 240),
        size: Vector2(100, 100),
        rotation: 0,
        origin: originVector,
    });

    const math = {
        // Scalar helpers live on Math; vectors, matrices and colors have their own classes.
        clamp: CoreMath.clamp(5, 0, 1),
        lerp: CoreMath.lerp(0, 10, 0.25),
        vec2Add: client.vector2.add(Vector2(1, 2), Vector2(3, 4)),
        vec2Dot: Vector2(1, 2).dot(Vector2(3, 4)),
        matrixIdentity: client.matrix4.identity(),
        colorLerp: client.color.lerp(Color4.Red, Color4.Blue, 0.5),
        colorMix: Color4.Red.lerp(Color4.Blue, 0.5),
        pi: CoreMath.PI,
    };

    console.log({ version, eased, customEased, originVector, inBounds, math });
}

main();
