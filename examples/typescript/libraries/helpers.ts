// Typed motion-graphics helper namespaces and the generated Helpers client.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/helpers.ts

import {
  OsbEasing,
  Helpers,
  OsbOrigin,
  type StoryboardCommand,
  type TimelineTree,
  createClient,
} from '@tochii/osb-sdk-js';

import { RGB } from '../shared/helpers';

const client = createClient();

async function main(): Promise<void> {
  const channel = {
    keys: [
      { time: 0, value: [0, 0] },
      { time: 1000, value: [100, 50] },
    ],
  };
  const commands: StoryboardCommand[] = [
    {
      kind: 'fade',
      startTime: 0,
      endTime: 100,
      easing: OsbEasing.None,
      start: { kind: 'scalar', value: 0 },
      end: { kind: 'scalar', value: 1 },
    },
  ];
  const timeline: TimelineTree = { clips: [] };

  const helperResults = {
    call: await client.helpers.call('easing.stretchEasing', {
      easing: OsbEasing.InQuad,
      t: 50,
      from: 0,
      to: 100,
    }),
    keyframeCall: await client.helpers.keyframe.scaleKeyframes(channel, 2),
    commandCall: await client.helpers.command.shiftCommands(commands, 50),
    colorCall: await client.helpers.color.lighten(RGB, 0.2),
    originCall: await client.helpers.origin.resolveAnchor(
      OsbOrigin.Centre,
      { x: 10, y: -5 },
      100,
      100
    ),
    easingCall: await client.helpers.easing.stretch(OsbEasing.InQuad, 50, 0, 100),
    timelineCall: await client.helpers.timeline.duration(timeline),
    scene2dCall: await client.helpers.scene2d.resolve({
      root: { name: 'root', children: [] },
    }),
    scene3dCall: await client.helpers.scene3d.orbit({
      radius: 10,
      count: 5,
    }),
  };

  const helpers = Helpers;
  const helperService = {
    call: await helpers.call('easing.stretchEasing', {
      easing: OsbEasing.InQuad,
      t: 50,
      from: 0,
      to: 100,
    }),
    commands: await helpers.commands('command.shiftCommands', {
      commands,
      delta: 50,
    }),
    keyframes: await helpers.keyframes('keyframe.scaleKeyframes', {
      channel,
      factor: 2,
    }),
  };

  console.log({ helperResults, helperService });
}

await main();
