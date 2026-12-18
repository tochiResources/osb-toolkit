// Keyframe helper client: constructors, channel transforms and generic call.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/keyframe.ts

import { CoreKeyframe, OsbEasing } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const channel = {
    keys: [
      { time: 0, value: [0, 0] },
      { time: 1000, value: [100, 50] },
    ],
  };
  const results = {
    align: await CoreKeyframe.alignKeyframes({ channel, beat: 250 }),
    ease: await CoreKeyframe.easeKeyframes({
      channel,
      easing: OsbEasing.OutQuad,
    }),
    flatten: await CoreKeyframe.flatten({ channel, mode: 'mean' }),
    loop: await CoreKeyframe.loopKeyframes({ channel, count: 2 }),
    merge: await CoreKeyframe.mergeKeyframes({ channel, other: channel }),
    mirror: await CoreKeyframe.mirror({ channel, pivot: 100 }),
    offset: await CoreKeyframe.offsetKeyframes({ channel, delta: 10 }),
    pulse: await CoreKeyframe.pulse({ amplitude: 10, frequency: 2 }),
    randomize: await CoreKeyframe.randomize({
      channel,
      seed: 1,
      min: 0,
      max: 10,
    }),
    repeat: await CoreKeyframe.repeatKeyframes({ channel, count: 2 }),
    resample: await CoreKeyframe.resampleKeyframes({ channel, count: 5 }),
    reverse: await CoreKeyframe.reverseKeyframes({ channel }),
    scale: await CoreKeyframe.scaleKeyframes({ channel, factor: 2 }),
    scatter: await CoreKeyframe.scatter({ seed: 1, count: 5 }),
    simplify: await CoreKeyframe.simplifyKeyframes({
      channel,
      tolerance: 0.5,
    }),
    smooth: await CoreKeyframe.smoothKeyframes({ channel, window: 3 }),
    stagger: await CoreKeyframe.stagger({ index: 3, step: 100 }),
    call: await CoreKeyframe.call({
      name: 'keyframe.scaleKeyframes',
      input: { channel, factor: 2 },
    }),
  };

  console.log(results);
}

await main();
