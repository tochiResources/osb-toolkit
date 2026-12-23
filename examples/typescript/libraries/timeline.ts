// Timeline helper client: composition, slicing, transforms and generic call.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/timeline.ts

import { CoreTimeline, type Channel2d, type TimelineTree } from "@tochii/osb-sdk-js";

function main(): void {
    const channel: Channel2d = {
        keys: [
            { time: 0, value: [0, 0] },
            { time: 1000, value: [100, 50] },
        ],
    };
    const timeline: TimelineTree = {
        clips: [
            {
                start: 0,
                channel: {
                    keys: [
                        { time: 0, value: [0] },
                        { time: 100, value: [1] },
                    ],
                },
            },
            { start: 200, channel },
        ],
    };
    const results = {
        add: CoreTimeline.add({ timeline, channel, start: 500 }),
        allClips: CoreTimeline.allClips({ timeline }),
        childCount: CoreTimeline.childCount({ timeline }),
        clipCount: CoreTimeline.clipCount({ timeline }),
        duration: CoreTimeline.duration({ timeline }),
        flush: CoreTimeline.flush({ timeline }),
        group: CoreTimeline.group({ timeline, child: timeline }),
        merge: CoreTimeline.merge({ timeline, other: timeline }),
        create: CoreTimeline.new(),
        repeat: CoreTimeline.repeat({ timeline, count: 2 }),
        reverse: CoreTimeline.reverse({ timeline }),
        scale: CoreTimeline.scale({ timeline, factor: 2 }),
        shift: CoreTimeline.shift({ timeline, delta: 100 }),
        slice: CoreTimeline.slice({ timeline, start: 0, end: 100 }),
        stagger: CoreTimeline.stagger({ timeline, step: 100 }),
        timeRange: CoreTimeline.timeRange({ timeline }),
        call: CoreTimeline.call({
            name: "timeline.durationOf",
            input: { timeline },
        }),
    };

    console.log(results);
}

main();
