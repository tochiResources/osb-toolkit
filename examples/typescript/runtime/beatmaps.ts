// Runtime mapset loading, mapset context queries and the Beatmap/ControlPoint clients.
// Load a mapset folder with `loadMapset` and pick a difficulty by name with
// `getBeatmap`; load a single `.osu` file only when that one file is wanted.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/beatmaps.ts

import { join } from 'node:path';

import {
    ControlPoint as ControlPointClient,
    createStoryboard,
    createClient,
} from '@tochii/osb-sdk-js';

import { OSU, createTempRoot } from '../helpers';

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot('runtime-beatmaps', client);
    await client.io.writeString(join(root, 'map.osu'), OSU);

    try {
        createStoryboard({ width: 640, height: 480 }, generator => {
            // Load the whole mapset folder, then pick a difficulty by name.
            const mapset = generator.loadMapset(root);
            const beatmapCount = generator.beatmapCount();
            const beatmaps = generator.beatmaps();
            const selected = generator.selectBeatmap('Normal');
            const beatmap = generator.getBeatmap('Normal');
            const activeBeatmap = generator.beatmap();

            // Read the beatmap: hit objects, control points, timing points and ticks.
            const hitObjects = generator.hitObjects();
            const controlPoints = generator.controlPoints();
            const timingPoints = generator.timingPoints();

            const timingTicks = generator.timingTicks({
                startTime: 0,
                endTime: 2000,
                snapDivisor: 4,
            });

            // Timing queries at a time: the active timing point, control point, BPM and beat length.
            const timingPointAt = generator.timingPointAt(1000);
            const controlPointAt = generator.controlPointAt(1000);

            const beatmapInfo = beatmap.info().value;

            const beatmapDifficulty = beatmap.difficultyRange({
                difficulty: 5,
                max: 10,
                mid: 6,
                min: 4,
            });

            const bpmAt = beatmap.bpmAt(1000);
            const beatDurationAt = beatmap.beatDurationAt(1000);
            const beatmapControlPoint = beatmap.controlPointAt(1000);
            const beatmapControlPoints = beatmap.controlPoints();
            const beatmapTimingPoint = beatmap.timingPointAt(1000);
            const beatmapTimingPoints = beatmap.timingPoints();
            const beatmapHitObjects = beatmap.hitObjects();
            const beatmapHitObjectCount = beatmap.hitObjectCount();

            const beatmapTicks = beatmap.timingTicks({
                startTime: 0,
                endTime: 1000,
                snapDivisor: 4,
            });

            const controlPoint = beatmap.value.timingPoints[0]!;
            const cp = new ControlPointClient(controlPoint);
            const cpBpm = cp.bpm();
            const cpInherited = cp.isInherited();
            cp.dispose();

            console.log({
                mapset: mapset.beatmaps.map(map => map.version),
                beatmapCount,
                beatmaps: beatmaps.count,
                selected,
                title: beatmapInfo.title,
                active: activeBeatmap.version,
                hitObjects: hitObjects.hitObjects.length,
                controlPoints: controlPoints.controlPoints.length,
                timingPoints: timingPoints.timingPoints.length,
                timingTicks: timingTicks.ticks.length,
                timingPointAt: timingPointAt.time,
                controlPointAt: controlPointAt.time,
                difficulty: beatmapDifficulty,
                bpmAt,
                beatDurationAt,
                cp: beatmapControlPoint.controlPoint?.time,
                cpCount: beatmapControlPoints.controlPoints.length,
                timingPoint: beatmapTimingPoint.value.time,
                timingPointCount: beatmapTimingPoints.timingPoints.length,
                beatmapHitObjects: beatmapHitObjects.hitObjects.length,
                hitObjectCount: beatmapHitObjectCount,
                ticks: beatmapTicks.ticks.length,
                cpBpm,
                cpInherited,
            });
        });
    } finally {
        await client.io.removeDirAll(root);
    }
}

await main();
