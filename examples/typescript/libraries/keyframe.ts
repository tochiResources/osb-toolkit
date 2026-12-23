// Keyframe helper client: constructors, channel transforms and generic call.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/keyframe.ts

import { CoreKeyframe, OsbEasing } from "@tochii/osb-sdk-js";

function main(): void {
    const channel = {
        keys: [
            { time: 0, value: [0, 0] },
            { time: 1000, value: [100, 50] },
        ],
    };
    const results = {
        align: CoreKeyframe.alignKeyframes({ channel, beat: 250 }),
        ease: CoreKeyframe.easeKeyframes({
            channel,
            easing: OsbEasing.OutQuad,
        }),
        flatten: CoreKeyframe.flatten({ channel, mode: "mean" }),
        loop: CoreKeyframe.loopKeyframes({ channel, count: 2 }),
        merge: CoreKeyframe.mergeKeyframes({ channel, other: channel }),
        mirror: CoreKeyframe.mirror({ channel, pivot: 100 }),
        offset: CoreKeyframe.offsetKeyframes({ channel, delta: 10 }),
        pulse: CoreKeyframe.pulse({ amplitude: 10, frequency: 2 }),
        randomize: CoreKeyframe.randomize({
            channel,
            seed: 1,
            min: 0,
            max: 10,
        }),
        repeat: CoreKeyframe.repeatKeyframes({ channel, count: 2 }),
        resample: CoreKeyframe.resampleKeyframes({ channel, count: 5 }),
        reverse: CoreKeyframe.reverseKeyframes({ channel }),
        scale: CoreKeyframe.scaleKeyframes({ channel, factor: 2 }),
        scatter: CoreKeyframe.scatter({ seed: 1, count: 5 }),
        simplify: CoreKeyframe.simplifyKeyframes({
            channel,
            tolerance: 0.5,
        }),
        smooth: CoreKeyframe.smoothKeyframes({ channel, window: 3 }),
        stagger: CoreKeyframe.stagger({ index: 3, step: 100 }),
        call: CoreKeyframe.call({
            name: "keyframe.scaleKeyframes",
            input: { channel, factor: 2 },
        }),
    };

    console.log(results);
}

main();
