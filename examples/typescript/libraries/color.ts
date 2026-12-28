// Color helper client: adjustments, mixing, gradients, spaces and channels.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/color.ts

import { CoreColor } from '@tochii/osb-sdk-js';

import { RGB, attempt } from '../helpers';

function main(): void {
    const channel = {
        keys: [
            { time: 0, value: [1, 0, 0, 1] },
            { time: 100, value: [0, 0, 1, 1] },
        ],
    };

    const stops = [
        { offset: 0, color: { r: 0, g: 0, b: 0, a: 1 } },
        { offset: 1, color: { r: 1, g: 1, b: 1, a: 1 } },
    ];

    // Hue: `adjustHue` and `rotateHue` turn the color around the color wheel by degrees.
    const results = {
        adjustHue: CoreColor.adjustHue({ color: RGB, degrees: 120 }),
        // The typed `Color.apply` request `op` field collides with the flattened bridge
        // operation key, so these two calls are reported as unavailable; the
        // equivalent working path is `client.helpers.color.lighten(...)`.
        apply: attempt('Color.apply', () =>
            CoreColor.apply({ color: RGB, op: 'lighten', amount: 0.2 })
        ),

        applyChannel: attempt('Color.applyChannel', () =>
            CoreColor.applyChannel({ channel, op: 'lighten', amount: 0.2 })
        ),

        call: CoreColor.call({
            name: 'color.grayscale',
            input: { color: RGB },
        }),

        // `complement`, `grayscale` and `invert` need only the color.
        complement: CoreColor.complement(RGB),

        // `lighten`, `darken`, `saturate` and `desaturate` move one HSL component by an amount from
        // 0 to 1.
        darken: CoreColor.darken({ color: RGB, amount: 0.2 }),
        desaturate: CoreColor.desaturate({ color: RGB, amount: 0.2 }),
        fade: CoreColor.fade({ color: RGB, alpha: 0.2 }),

        // Alpha: `fade` and `withAlpha` set it, `fadeIn`/`opacify` raise it and
        // `fadeOut`/`transparentize` lower it.
        fadeIn: CoreColor.fadeIn({ color: RGB, amount: 0.2 }),
        fadeOut: CoreColor.fadeOut({ color: RGB, amount: 0.2 }),

        // Color spaces: `toSpace` converts to HSL or another space and `fromSpace` back, the
        // components held in x, y, z and w.
        fromSpace: CoreColor.fromSpace({
            value: { x: 1, y: 0, z: 0, w: 1 },
            space: 'rgb',
        }),

        // A gradient samples its color stops at a position from 0 to 1; `gradientChannel` bakes it
        // into keyframes over a time range.
        gradient: CoreColor.gradient({ stops, t: 0.5, space: 'rgb' }),
        gradientChannel: CoreColor.gradientChannel({
            stops,
            count: 5,
            start: 0,
            end: 100,
        }),

        grayscale: CoreColor.grayscale(RGB),
        invert: CoreColor.invert(RGB),
        lighten: CoreColor.lighten({ color: RGB, amount: 0.2 }),

        // `mix` blends toward another color by a weight; `shade` and `tint` blend toward black and
        // white.
        mix: CoreColor.mix({
            color: RGB,
            other: { r: 0, g: 0, b: 1, a: 1 },
            weight: 0.5,
        }),

        // `offset` adds to and `scale` multiplies the components in the given space; the
        // `...Channel` forms change every keyframe of a color channel.
        offset: CoreColor.offset({
            color: RGB,
            space: 'rgb',
            delta: { x: 0.1, y: 0, z: 0, w: 0 },
        }),

        offsetChannel: CoreColor.offsetChannel({
            channel,
            space: 'rgb',
            delta: { x: 0.1, y: 0, z: 0, w: 0 },
        }),

        opacify: CoreColor.opacify({ color: RGB, amount: 0.2 }),

        // `randomize` picks each component between min and max from a seed, so the same seed gives
        // the same color.
        randomize: CoreColor.randomize({
            color: RGB,
            seed: 1,
            min: { x: 0, y: 0, z: 0, w: 0 },
            max: { x: 1, y: 1, z: 1, w: 1 },
        }),

        randomizeChannel: CoreColor.randomizeChannel({
            channel,
            seed: 1,
            min: { x: 0, y: 0, z: 0, w: 0 },
            max: { x: 1, y: 1, z: 1, w: 1 },
        }),

        rotateHue: CoreColor.rotateHue({ color: RGB, degrees: 45 }),
        saturate: CoreColor.saturate({ color: RGB, amount: 0.2 }),
        scale: CoreColor.scale({
            color: RGB,
            space: 'rgb',
            factor: { x: 1.1, y: 1, z: 1, w: 1 },
        }),

        scaleChannel: CoreColor.scaleChannel({
            channel,
            space: 'rgb',
            factor: { x: 1.1, y: 1, z: 1, w: 1 },
        }),

        // `setComponent` replaces one component by index (0 = red).
        setComponent: CoreColor.setComponent({
            color: RGB,
            component: 0,
            value: 0.5,
        }),

        shade: CoreColor.shade({ color: RGB, weight: 0.5 }),
        tint: CoreColor.tint({ color: RGB, weight: 0.5 }),
        toSpace: CoreColor.toSpace({ color: RGB, space: 'hsl' }),
        transparentize: CoreColor.transparentize({
            color: RGB,
            amount: 0.2,
        }),

        withAlpha: CoreColor.withAlpha({ color: RGB, alpha: 0.5 }),
    };

    console.log(results);
}

main();
