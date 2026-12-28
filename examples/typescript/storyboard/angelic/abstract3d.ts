// 3D abstract feather tunnel for the Angelic Layer pipeline.
//
// Recreates Storybrew's Abstract3D effect: a rotating depth-sorted tunnel of
// feather sprites whose scales and colors pulse on the beat. The sprite tree is
// authored on the SDK's 3D layer and node APIs, then baked through a world with
// a 3D camera.

import {
    Color4,
    CoreMath,
    OsbOrigin,
    StoryboardField,
    type Generator,
    type Keyframe1,
    type Keyframe2,
    type Keyframe3,
    type Keyframe4,
    type Object3dAddChildrenOptions,
    type Storyboard,
    type World,
} from '@tochii/osb-sdk-js';

export function addAbstract3D(generator: Generator, world: World): Storyboard {
    // ## Backdrop

    generator.seed(1);
    const backgroundLayer = generator.getLayer2d('abstract feathers', 'Background');

    const bg = backgroundLayer.createSprite({
        texturePath: 'sb/pixel.png',
        origin: OsbOrigin.Centre,
    });

    bg.move(59067, { x: 320, y: 240 });
    bg.scaleVec(59067, { x: StoryboardField.WidthWidescreen, y: StoryboardField.Height });
    bg.color(59067, Color4(0.9137547, 0.9137547, 0.9137547, 1));
    bg.fade(117249, 117249 + 1500, 1, 0);

    const depthOverlay = backgroundLayer.createSprite({
        texturePath: 'sb/highlight.png',
        origin: OsbOrigin.Centre,
    });

    depthOverlay.move(59067, { x: 320, y: 240 });
    depthOverlay.scale(59067, 0.6);
    depthOverlay.color(59067, Color4.White);
    depthOverlay.fade(59067, 59067 + 1500, 0, 1);
    depthOverlay.fade(117249, 117249 + 50, 1, 0);

    generator.seed(1);

    // ## World transforms

    const beatDuration = generator.beatDurationAt(59067);
    const intBeat = Math.trunc(beatDuration);
    const startTime = 59067;
    const endTime = 117249;
    const fadeTime = 100;
    const baseLength = 50;
    const depth = 5000;
    const feathersCount = 30;
    const duration = endTime - startTime;

    const parentZAtPulse = CoreMath.lerp(-depth, depth, (103158 - startTime) / duration);

    const parentPosition: Keyframe3[] = [
        { time: startTime, value: [0, 0, -depth] },
        { time: endTime, value: [0, 0, depth] },
        { time: 103158, value: [0, 0, parentZAtPulse] },
        { time: 103316, value: [0, 0, -1000] },
        { time: 117022, value: [0, 0, -1000] },
    ];

    const parentRotation: Keyframe3[] = [
        { time: startTime, value: [CoreMath.radians(-5), CoreMath.radians(-5), 0] },
        { time: 73613, value: [CoreMath.radians(-5), CoreMath.radians(-5), 0] },
        { time: 73771, value: [CoreMath.radians(10), CoreMath.radians(5), 0] },
        { time: 88158, value: [CoreMath.radians(10), 0, 0] },
        { time: 95438, value: [CoreMath.radians(10), 0, 0] },
        { time: 103158, value: [0, CoreMath.radians(5), 0] },
        { time: 103316, value: [0, CoreMath.radians(5), 0] },
        { time: 117022, value: [0, 0, 0] },
        { time: 117040, value: [0, 0, 0] },
        { time: endTime, value: [CoreMath.radians(-5), CoreMath.radians(-5), 0] },
        { time: endTime + 18, value: [CoreMath.radians(5), CoreMath.radians(5), 0] },
    ];

    const parent = generator.createNode3d({ name: 'parent', layer: 'Background' });

    for (let index = 0; index < parentPosition.length - 1; index++) {
        const a = parentPosition[index]!;
        const b = parentPosition[index + 1]!;

        parent.move(
            a.time,
            b.time,
            { x: a.value[0]!, y: a.value[1]!, z: a.value[2]! },
            { x: b.value[0]!, y: b.value[1]!, z: b.value[2]! }
        );
    }

    for (let index = 0; index < parentRotation.length - 1; index++) {
        const a = parentRotation[index]!;
        const b = parentRotation[index + 1]!;
        parent.rotateX(a.time, b.time, a.value[0]!, b.value[0]!);
        parent.rotateY(a.time, b.time, a.value[1]!, b.value[1]!);
        parent.rotateZ(a.time, b.time, a.value[2]!, b.value[2]!);
    }

    // ## Feather tunnel objects

    const objects = generator.getLayer3d('abstract feathers', 'Background');
    const children: Object3dAddChildrenOptions['children'] = [];

    for (let object = 0; object < 30; object++) {
        const delay = generator.randomInt(0, Math.floor(duration / 2)).value;

        const rand1 = {
            x: generator.randomInt(-100, 0).value,
            y: generator.randomInt(-200, 200).value,
        };

        const rand2 = {
            x: generator.randomInt(0, 200).value,
            y: generator.randomInt(-200, 200).value,
        };

        const rand3 = {
            x: generator.randomInt(-200, -100).value,
            y: generator.randomInt(-200, 200).value,
        };

        const _skipped = generator.randomInt(1, 3).value; // Keeps the random sequence in step with the other languages.
        const length = generator.randomInt(baseLength - 200, baseLength + 200).value;

        const startPosition = {
            x: generator.randomInt(-300, 300).value,
            y: generator.randomInt(-300, 300).value,
        };

        const startPositionZ = generator.randomInt(-depth, depth).value;

        const finalFeatherCount =
            feathersCount + generator.randomInt(-(feathersCount / 2), feathersCount / 2).value;

        for (let index = 0; index < finalFeatherCount; index++) {
            const path = `sb/feather/feather${generator.randomInt(2, 4).value}.png`;
            const sTime = delay + startTime + fadeTime * index;
            const colorNum = generator.randomInt(0, 2).value;

            const featherColor =
                colorNum > 0 ? Color4(0.21321559, 0.2646741, 0.28693986, 1) : Color4.Black;

            const delta = index / (feathersCount - 1);

            const position: Keyframe3[] = [
                {
                    time: sTime,
                    value: [
                        startPosition.x +
                            (delta < 0.5
                                ? CoreMath.lerp(rand1.x, rand2.x, delta * 2)
                                : CoreMath.lerp(rand2.x, rand3.x, delta * 2 - 1)),

                        startPosition.y +
                            (delta < 0.5
                                ? CoreMath.lerp(rand1.y, rand2.y, delta * 2)
                                : CoreMath.lerp(rand2.y, rand3.y, delta * 2 - 1)),

                        startPositionZ + index * length,
                    ],
                },
            ];

            const opacity: Keyframe1[] = [
                { time: sTime, value: 0 },
                { time: sTime + fadeTime, value: 1 },
            ];

            const rotation: Keyframe1[] = [
                { time: startTime, value: generator.randomInt(-1, 1).value },
                { time: endTime, value: generator.randomInt(-1, 1).value },
            ];

            const startScale =
                index % 2 === 0
                    ? -Math.fround(generator.random(0.05, 0.5))
                    : Math.fround(generator.random(0.05, 0.5));

            const endScale =
                index % 2 === 0
                    ? -Math.fround(generator.random(0.05, 0.5))
                    : Math.fround(generator.random(0.05, 0.5));

            const pulseBase = CoreMath.lerp(startScale, endScale, (73158 - startTime) / duration);
            const resetDuration = 50 + 20 * index;

            const scale: Keyframe2[] = [
                { time: startTime, value: [startScale, startScale] },
                { time: endTime, value: [endScale, endScale] },
                { time: 73158, value: [pulseBase, pulseBase] },
                {
                    time: 73176,
                    value: [
                        Math.fround(generator.random(0.5, 2)),
                        Math.fround(generator.random(0.5, 2)),
                    ],
                },

                { time: 73176 + resetDuration, value: [pulseBase, pulseBase] },
            ];

            const color: Keyframe4[] = [
                {
                    time: 0,
                    value: [featherColor.r, featherColor.g, featherColor.b, featherColor.a],
                },
                {
                    time: 73158,
                    value: [featherColor.r, featherColor.g, featherColor.b, featherColor.a],
                },
                { time: 73176, value: [0.2549, 0.4118, 0.8824, 1] },
                {
                    time: 73176 + resetDuration,
                    value: [featherColor.r, featherColor.g, featherColor.b, featherColor.a],
                },
            ];

            if (index >= generator.randomInt(0, finalFeatherCount).value) {
                const pulseReset = Math.trunc(beatDuration / 8);

                for (let time = startTime; time < endTime; time += intBeat) {
                    if (time >= 88158) continue;
                    if (time >= 73045 && time < 73499) continue;
                    const base = CoreMath.lerp(startScale, endScale, (time - startTime) / duration);
                    scale.push({ time, value: [base, base] });
                    scale.push({ time: time + 18, value: [base + 0.03, base + 0.03] });
                    scale.push({ time: time + 18 + pulseReset, value: [base, base] });
                }
            }

            scale.sort((a, b) => a.time - b.time);

            const child = objects.createSprite({
                texturePath: path,
                origin: 4,
            });
            // Keyframed channels are set on the typed Sprite3d value and
            // handed to the parent node in one batch by addChildren.
            child.value.position = position.map(key => ({
                time: key.time,
                value: [key.value[0]!, key.value[1]!, key.value[2]!],
            }));

            child.value.scale = scale.map(key => ({
                time: key.time,
                value: [key.value[0]!, key.value[1]!, 1],
            }));

            child.value.spriteRotation = rotation;
            child.value.color = color;
            child.value.opacity = opacity;
            children.push(child.value);
        }
    }

    const root = parent.addChildren(children);

    const withScene = world.addScene({
        scene: { scene3d: { nodes: [root.value] } },
    });

    const camera = generator.createCamera3d({ name: 'abstract feathers camera' });

    camera.value.position = [
        { time: startTime, value: [0, 0, 4000] },
        { time: endTime, value: [0, 0, 4000] },
    ];

    camera.value.nearClip = [{ time: startTime, value: 1000 }];
    camera.value.nearFade = [{ time: startTime, value: 3000 }];
    camera.value.farFade = [{ time: startTime, value: 700000 }];
    camera.value.farClip = [{ time: startTime, value: 800000 }];
    camera.value.resolution = [1366, 768];
    const withCamera = withScene.addCamera({ camera3d: camera.value });

    return withCamera.generate({
        startTime,
        endTime,
        timeStep: 500,
        adaptiveSampling: false,
        tolerance2d: 5,
        tolerance1d: 0.001,
        decimals: 4,
        multithreaded: true,
        depthSort: false,
    });
}
