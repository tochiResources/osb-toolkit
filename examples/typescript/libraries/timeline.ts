// Timeline helper client: composition, slicing, transforms and generic call.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/timeline.ts

import { CoreTimeline, type Channel2d, type TimelineTree } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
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
    add: await CoreTimeline.add({ timeline, channel, start: 500 }),
    allClips: await CoreTimeline.allClips({ timeline }),
    childCount: await CoreTimeline.childCount({ timeline }),
    clipCount: await CoreTimeline.clipCount({ timeline }),
    duration: await CoreTimeline.duration({ timeline }),
    flush: await CoreTimeline.flush({ timeline }),
    group: await CoreTimeline.group({ timeline, child: timeline }),
    merge: await CoreTimeline.merge({ timeline, other: timeline }),
    create: await CoreTimeline.new(),
    repeat: await CoreTimeline.repeat({ timeline, count: 2 }),
    reverse: await CoreTimeline.reverse({ timeline }),
    scale: await CoreTimeline.scale({ timeline, factor: 2 }),
    shift: await CoreTimeline.shift({ timeline, delta: 100 }),
    slice: await CoreTimeline.slice({ timeline, start: 0, end: 100 }),
    stagger: await CoreTimeline.stagger({ timeline, step: 100 }),
    timeRange: await CoreTimeline.timeRange({ timeline }),
    call: await CoreTimeline.call({
      name: 'timeline.durationOf',
      input: { timeline },
    }),
  };

  console.log(results);
}

await main();
