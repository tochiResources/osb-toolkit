// 3D particle field for the Angelic Layer pipeline.
//
// Recreates Storybrew's 3D particle tunnel: additive particles moving through
// depth around a rotating parent group. The sprite tree is authored on the
// SDK's 3D layer and node APIs, then baked through a world with a 3D camera.

import {
    Color4,
    CoreMath,
    OsbOrigin,
    StoryboardField,
    type Generator,
    type Keyframe1,
    type Keyframe2,
    type Keyframe3,
    type Object3dAddChildrenOptions,
    type Storyboard,
    type World,
} from "@tochii/osb-sdk-js";

export function addParticles3D(generator: Generator, world: World): Storyboard {
    // ## Backdrop

    generator.seed(5);
    const startTime = 117249;
    const endTime = 204522;
    const depth = 50000;
    const count = 700;
    const layer = generator.getLayer2d("particles 3d", "Background");
    const bg = layer.createSprite({
        texturePath: "sb/pixel.png",
        origin: OsbOrigin.Centre,
    });
    bg.move(startTime, { x: 320, y: 240 });
    bg.scaleVec(startTime, {
        x: StoryboardField.WidthWidescreen,
        y: StoryboardField.Height,
    });
    bg.color(startTime, Color4.Black);
    bg.fade(startTime, startTime + 150, 0, 1);
    bg.fade(startTime + 150, endTime, 1, 1);
    const overlay = layer.createSprite({
        texturePath: "sb/highlight.png",
        origin: OsbOrigin.Centre,
    });
    overlay.move(startTime, { x: 320, y: 240 });
    overlay.scale(startTime, 1.2);
    overlay.color(startTime, Color4(0.06653965, 0.07356328, 0.07689026, 1));
    overlay.fade(startTime, startTime + 1500, 0, 0.6);
    overlay.fade(endTime, endTime + 500, 0.6, 0);

    generator.seed(5);

    // ## World transforms

    const parentZKeys: [number, number][] = [
        [startTime, -depth],
        [startTime + 10000, -depth + 50000],
        [146340 - 500, -depth + 50000],
        [146340, -depth + 10000],
        [175431, -depth + 20000],
        [179067, -(depth * 2)],
        [endTime, depth * 10],
    ];
    const duration = endTime - startTime;
    const parentPosition: Keyframe3[] = parentZKeys.map(([time, z]) => ({
        time,
        value: [0, CoreMath.lerp(500, -500, (time - startTime) / duration), z],
    }));
    const parentRotation: Keyframe3[] = [
        { time: startTime, value: [0, 0, CoreMath.radians(70)] },
        { time: 202704, value: [0, 0, 0] },
        { time: endTime, value: [0, 0, CoreMath.radians(-170)] },
    ];

    const parent = generator.createNode3d({ name: "particle group", layer: "Background" });
    for (let index = 0; index < parentPosition.length - 1; index++) {
        const a = parentPosition[index]!;
        const b = parentPosition[index + 1]!;
        parent.move(
            a.time,
            b.time,
            { x: a.value[0]!, y: a.value[1]!, z: a.value[2]! },
            { x: b.value[0]!, y: b.value[1]!, z: b.value[2]! },
        );
    }
    for (let index = 0; index < parentRotation.length - 1; index++) {
        const a = parentRotation[index]!;
        const b = parentRotation[index + 1]!;
        parent.rotateX(a.time, b.time, a.value[0]!, b.value[0]!);
        parent.rotateY(a.time, b.time, a.value[1]!, b.value[1]!);
        parent.rotateZ(a.time, b.time, a.value[2]!, b.value[2]!);
    }

    // ## Particle batches

    const particleLayer = generator.getLayer3d("particles 3d", "Background");
    const particleChildren: Object3dAddChildrenOptions["children"] = [];
    const particles = (
        start: number,
        initialDepthMin: number,
        initialDepthMax: number,
        particlesFadeIn: number,
        particleCount: number,
    ) => {
        for (let index = 0; index < particleCount; index++) {
            const scaleValue = generator.random(0.1, 0.6);
            const endFactor = generator.randomInt(2, 5).value;
            const scale: Keyframe2[] = [
                { time: 189976, value: [scaleValue, scaleValue] },
                { time: endTime, value: [scaleValue * endFactor, scaleValue * endFactor] },
            ];
            const opacity: Keyframe1[] = [
                { time: start, value: 0 },
                {
                    time:
                        start +
                        particlesFadeIn +
                        generator.randomInt(
                            Math.floor(particlesFadeIn / 2),
                            particlesFadeIn * 4,
                        ).value,
                    value: generator.random(0.7, 1),
                },
            ];
            const position: Keyframe3[] = [
                {
                    time: start,
                    value: [
                        generator.randomInt(-3000, 3000).value,
                        generator.randomInt(-3000, 3000).value,
                        generator.randomInt(initialDepthMin, initialDepthMax).value,
                    ],
                },
            ];
            const child = particleLayer.createSprite({
                texturePath: "sb/p2.png",
                origin: 4,
                additive: true,
            });
            // Typed Sprite3d keyframes travel with the child model to
            // the parent node in the batch addChildren call.
            child.value.position = position;
            child.value.scale = scale.map((key) => ({
                time: key.time,
                value: [key.value[0]!, key.value[1]!, 1],
            }));
            child.value.opacity = opacity;
            child.value.additive = true;
            child.value.rotationMode = "fixed";
            particleChildren.push(child.value);
        }
    };

    particles(startTime, -depth, depth, 1000, count);
    particles(174976, depth, depth * 2, 200, count);
    particles(175431, -(depth * 2), depth, 2000, Math.trunc(count / 2));
    particles(184522, -(depth * 3), -(depth * 2), 2000, Math.trunc(count / 2));
    particles(189976, -(depth * 4), -(depth * 3), 2000, Math.trunc(count / 2));
    particles(186340, -(depth * 5), -(depth * 4), 2000, Math.trunc(count / 2));
    particles(188158, -(depth * 6), -(depth * 5), 1000, Math.trunc(count / 3));
    particles(189976, -(depth * 7), -(depth * 6), 500, Math.trunc(count / 3));
    particles(191795, -(depth * 8), -(depth * 7), 200, Math.trunc(count / 4));
    particles(193613, -(depth * 9), -(depth * 8), 100, Math.trunc(count / 4));
    particles(195431, -(depth * 10), -(depth * 9), 50, Math.trunc(count / 4));

    const root = parent.addChildren(particleChildren);
    const sceneWorld = world.addScene({
        scene: { scene3d: { nodes: [root.value] } },
    });
    const camera = generator.createCamera3d({ name: "particles camera" });
    camera.value.position = [
        { time: startTime, value: [0, 0, 4000] },
        { time: endTime, value: [0, 0, 4000] },
    ];
    camera.value.nearClip = [{ time: startTime, value: 500 }];
    camera.value.nearFade = [{ time: startTime, value: 1000 }];
    camera.value.farFade = [{ time: startTime, value: 249500 }];
    camera.value.farClip = [{ time: startTime, value: 250000 }];
    camera.value.resolution = [1366, 768];
    const withCamera = sceneWorld.addCamera({ camera3d: camera.value });
    return withCamera.generate({
        startTime,
        endTime,
        timeStep: 2000,
        adaptiveSampling: false,
        tolerance2d: 5,
        tolerance1d: 0.001,
        decimals: 4,
        multithreaded: true,
        depthSort: false,
    });
}
