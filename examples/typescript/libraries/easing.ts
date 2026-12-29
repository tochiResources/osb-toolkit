// Easing helper client: amplification, blending, remapping, sampling and generic call.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/easing.ts

import { CoreEasing, OsbEasing } from '@tochii/osb-sdk-js';

// Every helper evaluates an easing at progress `t` (0 to 1) and returns the eased value. `amplify`
// exaggerates the curve by an amount.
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

        // Cubic bezier easing from its two control points (x1, y1, x2, y2), like CSS
        // `cubic-bezier`.
        bezier: CoreEasing.bezierValue({
            x1: 0.42,
            y1: 0,
            x2: 0.58,
            y2: 1,
            t: 0.5,
        }),

        // `blendEasing` mixes two easings by an amount; `composeEasing` feeds the inner easing's
        // result into the outer one.
        blend: CoreEasing.blendEasing({
            a: OsbEasing.InQuad,
            b: OsbEasing.OutQuad,
            t: 0.5,
            amount: 0.5,
        }),

        call: CoreEasing.call({
            name: 'easing.reverseEasing',
            input: { easing: OsbEasing.InQuad, t: 0.5 },
        }),

        compose: CoreEasing.composeEasing({
            outer: OsbEasing.OutQuad,
            inner: OsbEasing.InQuad,
            t: 0.5,
        }),

        // `mirrorEasing` plays the easing forward then back; `pingPongEasing` keeps bouncing past t
        // = 1; `repeatEasing` restarts it `count` times.
        mirror: CoreEasing.mirrorEasing({
            easing: OsbEasing.InQuad,
            t: 0.25,
        }),

        pingPong: CoreEasing.pingPongEasing({
            easing: OsbEasing.InQuad,
            t: 0.75,
        }),

        // `remapEasing` builds one curve from segments, each mapping a slice of progress to a value
        // range with its own easing.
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

        // `sampleEasing` and `sampleBezier` return `count` evenly spaced values of the curve.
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

        // `staggerEasing` gives the delay of item `index` when items start `step` ms apart;
        // `stretchEasing` evaluates the easing over a from..to range instead of 0..1.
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
