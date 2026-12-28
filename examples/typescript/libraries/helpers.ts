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

import { RGB } from '../helpers';

const client = createClient();

function main(): void {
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

    // `call` runs any helper by its operation name; the typed helpers below call one directly.
    const helperResults = {
        call: client.helpers.call('easing.stretchEasing', {
            easing: OsbEasing.InQuad,
            t: 50,
            from: 0,
            to: 100,
        }),

        keyframeCall: client.helpers.keyframe.scaleKeyframes(channel, 2),
        commandCall: client.helpers.command.shiftCommands(commands, 50),
        colorCall: client.helpers.color.lighten(RGB, 0.2),
        originCall: client.helpers.origin.resolveAnchor(
            OsbOrigin.Centre,
            { x: 10, y: -5 },
            100,
            100
        ),
        easingCall: client.helpers.easing.stretch(OsbEasing.InQuad, 50, 0, 100),
        timelineCall: client.helpers.timeline.duration(timeline),
        scene2dCall: client.helpers.scene2d.resolve({
            root: { name: 'root', children: [] },
        }),

        scene3dCall: client.helpers.scene3d.orbit({
            radius: 10,
            count: 5,
        }),
    };

    const helpers = Helpers;

    const helperService = {
        call: helpers.call('easing.stretchEasing', {
            easing: OsbEasing.InQuad,
            t: 50,
            from: 0,
            to: 100,
        }),

        commands: helpers.commands('command.shiftCommands', {
            commands,
            delta: 50,
        }),

        keyframes: helpers.keyframes('keyframe.scaleKeyframes', {
            channel,
            factor: 2,
        }),
    };

    console.log({ helperResults, helperService });
}

main();
