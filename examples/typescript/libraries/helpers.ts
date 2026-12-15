// Typed motion-graphics helper namespaces and the generated Helpers client.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/helpers.ts

import {
  Easing,
  HelpersClient,
  OsbOrigin,
  type StoryboardCommand,
  type Timeline,
  nativeConfiguration,
  osb,
} from '@tochii/osb-sdk-js';
import { HelpersAPI } from '@tochii/osb-sdk-js/lib';

import { RGB } from '../shared/helpers';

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
      easing: Easing.None,
      cubicBezier: undefined,
      start: { kind: 'scalar', value: 0 },
      end: { kind: 'scalar', value: 1 },
    },
  ];
  const timeline: Timeline = { clips: [] };

  const helperResults = {
    call: await osb.helpers.call('easing.stretchEasing', {
      easing: Easing.InQuad,
      t: 50,
      from: 0,
      to: 100,
    }),
    keyframeCall: await osb.helpers.keyframe.scaleKeyframes(channel, 2),
    commandCall: await osb.helpers.command.shiftCommands(commands, 50),
    colorCall: await osb.helpers.color.lighten(RGB, 0.2),
    originCall: await osb.helpers.origin.resolveAnchor(
      OsbOrigin.Centre,
      { x: 10, y: -5 },
      100,
      100
    ),
    easingCall: await osb.helpers.easing.stretch(Easing.InQuad, 50, 0, 100),
    timelineCall: await osb.helpers.timeline.duration(timeline),
    scene2dCall: await osb.helpers.scene2d.resolve({
      root: { name: 'root', children: [] },
    }),
    scene3dCall: await osb.helpers.scene3d.orbit({ radius: 10, count: 5 }),
  };

  const helperClient = new HelpersClient(new HelpersAPI(nativeConfiguration()));
  const helperService = {
    call: await helperClient.call({
      name: 'easing.stretchEasing',
      input: { easing: Easing.InQuad, t: 50, from: 0, to: 100 },
    }),
    commands: await helperClient.commands({
      name: 'command.shiftCommands',
      input: { commands, delta: 50 },
    }),
    keyframes: await helperClient.keyframes({
      name: 'keyframe.scaleKeyframes',
      input: { channel, factor: 2 },
    }),
  };

  console.log({ helperResults, helperService });
}

await main();
