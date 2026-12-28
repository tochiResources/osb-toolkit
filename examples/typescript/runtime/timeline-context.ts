// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/timeline-context.ts

import { Generator, Object2d, OsbOrigin, Parsing, Scene2d, createClient } from '@tochii/osb-sdk-js';

import { OSU } from '../helpers';

const client = createClient();

function main(): void {
    const easyText = OSU.replace('Version:Normal', 'Version:Easy');
    const hardText = OSU.replace('Version:Normal', 'Version:Hard').replace('0,500,4', '0,400,4');
    const easy = Parsing.parseOsu(easyText);
    const hard = Parsing.parseOsu(hardText);

    let timeline = client.timelineContext.create({
        name: 'runtime-timeline',
        startTime: 0,
        endTime: 4000,
    });

    // Assign a mapset to the timeline and select the difficulty its queries read.
    timeline = client.timelineContext.assignMapset({
        timeline,
        mapset: { name: 'demo-mapset', beatmaps: [easy, hard] },
        select: true,
    });

    const selected = client.timelineContext.selectDifficulty({
        timeline,
        difficulty: 'Hard',
    });

    const active = client.timelineContext.activeBeatmap(selected);

    const info = client.timelineContext.contextInfo({
        timeline: selected,
        time: 1000,
    });

    const sceneClient = new Scene2d();
    const root = sceneClient.createNode();
    const sprite = sceneClient
        .getLayer2d('main')
        .createSprite('sb/dot.png', OsbOrigin.Centre, 'dot');
    const rootObject = new Object2d(root.value);
    const withChild = rootObject.addChild(sprite.value);
    rootObject.dispose();
    sceneClient.dispose();

    const scene = {
        name: 'timeline-scene',
        root: withChild.value,
    };

    // Timelines host scenes, and worlds host timelines.
    const timelineWithScene = client.timelineContext.addScene({
        timeline: selected,
        scene: { scene2d: scene },
    });

    const generator = new Generator();

    try {
        let world = generator.createWorld({ name: 'timeline-world' });
        world = world.addTimeline(timelineWithScene);
        const activeTimeline = world.activeTimeline({ time: 1000 });

        // Generate the world, then reduce the generated commands.
        const baked = world.generate({
            options: { startTime: 0, endTime: 0 },
        });

        console.log({
            timeline: timelineWithScene.name,
            mapset: info.activeMapset,
            difficulty: info.activeDifficulty,
            activeBeatmap: active.beatmap?.version,
            bpm: info.bpm,
            activeTimeline: {
                found: activeTimeline.found,
                name: activeTimeline.name,
            },

            sprites: baked.layers.reduce((count, layer) => count + layer.sprites.length, 0),
        });
    } finally {
        generator.dispose();
    }
}

main();
