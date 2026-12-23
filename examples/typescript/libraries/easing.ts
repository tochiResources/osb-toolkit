// Easing helper client: amplification, blending, remapping, sampling and generic call.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/easing.ts

import { CoreEasing, OsbEasing } from "@tochii/osb-sdk-js";

function main(): void {
    const results = {
        amplify: CoreEasing.amplifyEasing({
            easing: OsbEasing.InQuad,
            t: 0.5,
            amount: 2,
        }),
        amplifyBezier: CoreEasing.amplifyBezier({
            x1: 0.42,
            y1: 0,
            x2: 0.58,
            y2: 1,
            t: 0.5,
            amount: 2,
        }),
        bezier: CoreEasing.bezierValue({
            x1: 0.42,
            y1: 0,
            x2: 0.58,
            y2: 1,
            t: 0.5,
        }),
        blend: CoreEasing.blendEasing({
            a: OsbEasing.InQuad,
            b: OsbEasing.OutQuad,
            t: 0.5,
            amount: 0.5,
        }),
        call: CoreEasing.call({
            name: "easing.reverseEasing",
            input: { easing: OsbEasing.InQuad, t: 0.5 },
        }),
        compose: CoreEasing.composeEasing({
            outer: OsbEasing.OutQuad,
            inner: OsbEasing.InQuad,
            t: 0.5,
        }),
        mirror: CoreEasing.mirrorEasing({
            easing: OsbEasing.InQuad,
            t: 0.25,
        }),
        pingPong: CoreEasing.pingPongEasing({
            easing: OsbEasing.InQuad,
            t: 0.75,
        }),
        remap: CoreEasing.remapEasing({
            segments: [
                {
                    start: 0,
                    end: 0.5,
                    from: 0,
                    to: 0.5,
                    easing: OsbEasing.InQuad,
                },
                {
                    start: 0.5,
                    end: 1,
                    from: 0.5,
                    to: 1,
                    easing: OsbEasing.OutQuad,
                },
            ],
            t: 0.5,
        }),
        repeat: CoreEasing.repeatEasing({
            easing: OsbEasing.InQuad,
            t: 1.25,
            count: 2,
        }),
        reverse: CoreEasing.reverseEasing({
            easing: OsbEasing.InQuad,
            t: 0.25,
        }),
        sample: CoreEasing.sampleEasing({
            easing: OsbEasing.InQuad,
            count: 5,
        }),
        sampleBezier: CoreEasing.sampleBezier({
            x1: 0.42,
            y1: 0,
            x2: 0.58,
            y2: 1,
            count: 5,
        }),
        stagger: CoreEasing.staggerEasing({ index: 3, step: 100 }),
        stretch: CoreEasing.stretchEasing({
            easing: OsbEasing.InQuad,
            t: 50,
            from: 0,
            to: 100,
        }),
    };

    console.log(results);
}

main();
