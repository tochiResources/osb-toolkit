// Worlds, scene/camera selection and timeline mapsets/difficulties.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/worlds-and-timelines.ts

import {
    Camera2d as Camera2dClient,
    Generator,
    Object2d,
    OsbOrigin,
    Parsing,
    Scene2d,
    createClient,
} from '@tochii/osb-sdk-js';

const client = createClient();

function main(): void {
    const generator = new Generator();

    // A runtime has one world; its space sets how large the world is compared with a scene.
    try {
        const world = generator.createWorld({ name: 'main' });
        const space = world.space();

        const sceneClient = new Scene2d();
        const root = sceneClient.createNode();
        const sprite = sceneClient.getLayer2d('main').createSprite('sb/dot.png', OsbOrigin.Centre);
        const rootObject = new Object2d(root.value);
        const withChild = rootObject.addChild(sprite.value);
        rootObject.dispose();
        sceneClient.dispose();
        const scene = { name: 'scene', root: withChild.value };

        const low = generator.createCamera2d();

        const high = new Camera2dClient({
            ...generator.createCamera2d().value,
            name: 'high',
            index: 10,
            position: {
                keys: [
                    { time: 0, value: [0, 0] },
                    { time: 100, value: [20, 0] },
                ],
            },
        });

        // Scenes, cameras and timelines are added to the world; the active camera is the one with the
        // largest index active at a time.
        let worldWithCameras = world.addScene({
            scene: { scene2d: scene },
        });

        worldWithCameras = worldWithCameras.addCamera({
            camera: { camera2d: low.value },
        });

        worldWithCameras = worldWithCameras.addCamera({
            camera: { camera2d: high.value },
        });

        const active = worldWithCameras.activeCamera({ time: 50 });

        const osu = (version: string, beatMs: number) =>
            `osu file format v14\n\n[General]\nAudioFilename: audio.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:${version}\n[TimingPoints]\n0,${beatMs},4,1,1,100,1,0\n`;

        const easy = Parsing.parseOsu({ text: osu('Easy', 500) });
        const hard = Parsing.parseOsu({ text: osu('Hard', 400) });
        let timeline = client.timelineContext.create({ name: 'context' });

        // A timeline context owns a mapset and selects the difficulty that context queries read.
        timeline = client.timelineContext.assignMapset({
            timeline,
            mapset: { name: 'mapset', beatmaps: [easy, hard] },
        });

        timeline = client.timelineContext.selectDifficulty({
            timeline,
            difficulty: 'Hard',
        });

        const context = client.timelineContext.contextInfo({
            timeline,
            time: 0,
        });

        const worldWithTimeline = worldWithCameras.addTimeline({
            timeline,
        });

        low.dispose();
        high.dispose();

        console.log({
            world: worldWithTimeline.value.name,
            scale: space.scale,
            size: space.size,
            matrix: space.matrix,
            activeCamera: active.name,
            activeDifficulty: context.activeDifficulty,
            bpm: context.bpm,
        });
    } finally {
        generator.dispose();
    }
}

main();
