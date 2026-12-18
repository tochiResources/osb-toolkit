// Color helper client: adjustments, mixing, gradients, spaces and channels.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/color.ts

import { CoreColor } from '@tochii/osb-sdk-js';

import { RGB, attempt } from '../shared/helpers';

async function main(): Promise<void> {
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
  const results = {
    adjustHue: await CoreColor.adjustHue({ color: RGB, degrees: 120 }),
    // The typed `Color.apply` request `op` field collides with the flattened bridge
    // operation key, so these two calls are reported as unavailable; the
    // equivalent working path is `client.helpers.color.lighten(...)`.
    apply: await attempt('Color.apply', () =>
      CoreColor.apply({ color: RGB, op: 'lighten', amount: 0.2 })
    ),
    applyChannel: await attempt('Color.applyChannel', () =>
      CoreColor.applyChannel({ channel, op: 'lighten', amount: 0.2 })
    ),
    call: await CoreColor.call({
      name: 'color.grayscale',
      input: { color: RGB },
    }),
    complement: await CoreColor.complement(RGB),
    darken: await CoreColor.darken({ color: RGB, amount: 0.2 }),
    desaturate: await CoreColor.desaturate({ color: RGB, amount: 0.2 }),
    fade: await CoreColor.fade({ color: RGB, alpha: 0.2 }),
    fadeIn: await CoreColor.fadeIn({ color: RGB, amount: 0.2 }),
    fadeOut: await CoreColor.fadeOut({ color: RGB, amount: 0.2 }),
    fromSpace: await CoreColor.fromSpace({
      value: { x: 1, y: 0, z: 0, w: 1 },
      space: 'rgb',
    }),
    gradient: await CoreColor.gradient({ stops, t: 0.5, space: 'rgb' }),
    gradientChannel: await CoreColor.gradientChannel({
      stops,
      count: 5,
      start: 0,
      end: 100,
    }),
    grayscale: await CoreColor.grayscale(RGB),
    invert: await CoreColor.invert(RGB),
    lighten: await CoreColor.lighten({ color: RGB, amount: 0.2 }),
    mix: await CoreColor.mix({
      color: RGB,
      other: { r: 0, g: 0, b: 1, a: 1 },
      weight: 0.5,
    }),
    offset: await CoreColor.offset({
      color: RGB,
      space: 'rgb',
      delta: { x: 0.1, y: 0, z: 0, w: 0 },
    }),
    offsetChannel: await CoreColor.offsetChannel({
      channel,
      space: 'rgb',
      delta: { x: 0.1, y: 0, z: 0, w: 0 },
    }),
    opacify: await CoreColor.opacify({ color: RGB, amount: 0.2 }),
    randomize: await CoreColor.randomize({
      color: RGB,
      seed: 1,
      min: { x: 0, y: 0, z: 0, w: 0 },
      max: { x: 1, y: 1, z: 1, w: 1 },
    }),
    randomizeChannel: await CoreColor.randomizeChannel({
      channel,
      seed: 1,
      min: { x: 0, y: 0, z: 0, w: 0 },
      max: { x: 1, y: 1, z: 1, w: 1 },
    }),
    rotateHue: await CoreColor.rotateHue({ color: RGB, degrees: 45 }),
    saturate: await CoreColor.saturate({ color: RGB, amount: 0.2 }),
    scale: await CoreColor.scale({
      color: RGB,
      space: 'rgb',
      factor: { x: 1.1, y: 1, z: 1, w: 1 },
    }),
    scaleChannel: await CoreColor.scaleChannel({
      channel,
      space: 'rgb',
      factor: { x: 1.1, y: 1, z: 1, w: 1 },
    }),
    setComponent: await CoreColor.setComponent({
      color: RGB,
      component: 0,
      value: 0.5,
    }),
    shade: await CoreColor.shade({ color: RGB, weight: 0.5 }),
    tint: await CoreColor.tint({ color: RGB, weight: 0.5 }),
    toSpace: await CoreColor.toSpace({ color: RGB, space: 'hsl' }),
    transparentize: await CoreColor.transparentize({
      color: RGB,
      amount: 0.2,
    }),
    withAlpha: await CoreColor.withAlpha({ color: RGB, alpha: 0.5 }),
  };

  console.log(results);
}

await main();
