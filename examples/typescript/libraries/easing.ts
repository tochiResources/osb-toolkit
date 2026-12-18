// Easing helper client: amplification, blending, remapping, sampling and generic call.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/easing.ts

import { CoreEasing, OsbEasing } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const results = {
    amplify: await CoreEasing.amplifyEasing({
      easing: OsbEasing.InQuad,
      t: 0.5,
      amount: 2,
    }),
    amplifyBezier: await CoreEasing.amplifyBezier({
      x1: 0.42,
      y1: 0,
      x2: 0.58,
      y2: 1,
      t: 0.5,
      amount: 2,
    }),
    bezier: await CoreEasing.bezierValue({
      x1: 0.42,
      y1: 0,
      x2: 0.58,
      y2: 1,
      t: 0.5,
    }),
    blend: await CoreEasing.blendEasing({
      a: OsbEasing.InQuad,
      b: OsbEasing.OutQuad,
      t: 0.5,
      amount: 0.5,
    }),
    call: await CoreEasing.call({
      name: 'easing.reverseEasing',
      input: { easing: OsbEasing.InQuad, t: 0.5 },
    }),
    compose: await CoreEasing.composeEasing({
      outer: OsbEasing.OutQuad,
      inner: OsbEasing.InQuad,
      t: 0.5,
    }),
    mirror: await CoreEasing.mirrorEasing({
      easing: OsbEasing.InQuad,
      t: 0.25,
    }),
    pingPong: await CoreEasing.pingPongEasing({
      easing: OsbEasing.InQuad,
      t: 0.75,
    }),
    remap: await CoreEasing.remapEasing({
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
    repeat: await CoreEasing.repeatEasing({
      easing: OsbEasing.InQuad,
      t: 1.25,
      count: 2,
    }),
    reverse: await CoreEasing.reverseEasing({
      easing: OsbEasing.InQuad,
      t: 0.25,
    }),
    sample: await CoreEasing.sampleEasing({
      easing: OsbEasing.InQuad,
      count: 5,
    }),
    sampleBezier: await CoreEasing.sampleBezier({
      x1: 0.42,
      y1: 0,
      x2: 0.58,
      y2: 1,
      count: 5,
    }),
    stagger: await CoreEasing.staggerEasing({ index: 3, step: 100 }),
    stretch: await CoreEasing.stretchEasing({
      easing: OsbEasing.InQuad,
      t: 50,
      from: 0,
      to: 100,
    }),
  };

  console.log(results);
}

await main();
