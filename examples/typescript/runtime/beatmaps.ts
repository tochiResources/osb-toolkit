// Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/beatmaps.ts

import { join } from 'node:path';

import {
  ControlPoint as ControlPointClient,
  createStoryboard,
  createClient,
} from '@tochii/osb-sdk-js';

import { OSU, attempt, createTempRoot } from '../shared/helpers';

const client = createClient();

async function main(): Promise<void> {
  const root = await createTempRoot('runtime-beatmaps');
  const osuPath = join(root, 'map.osu');
  await client.io.writeString(osuPath, OSU);
  try {
    await createStoryboard({ width: 640, height: 480 }, async generator => {
      const loaded = await generator.loadBeatmap(OSU);
      const loadedFile = await attempt('Generator.loadBeatmapFile', () =>
        generator.loadBeatmapFile(osuPath)
      );
      const beatmapCount = await generator.beatmapCount();
      const beatmaps = await generator.beatmaps();
      const selected = await generator.selectBeatmap('Normal');
      const beatmap = await generator.getBeatmap('Normal');
      const activeBeatmap = await generator.beatmap();
      const hitObjects = await generator.hitObjects();
      const controlPoints = await generator.controlPoints();
      const timingPoints = await generator.timingPoints();
      const timingTicks = await generator.timingTicks({
        startTime: 0,
        endTime: 2000,
        snapDivisor: 4,
      });
      const timingPointAt = await generator.timingPointAt(1000);
      const controlPointAt = await generator.controlPointAt(1000);

      const beatmapInfo = (await beatmap.info()).value;
      const beatmapDifficulty = await beatmap.difficultyRange({
        difficulty: 5,
        max: 10,
        mid: 6,
        min: 4,
      });
      const bpmAt = await beatmap.bpmAt(1000);
      const beatDurationAt = await beatmap.beatDurationAt(1000);
      const beatmapControlPoint = await beatmap.controlPointAt(1000);
      const beatmapControlPoints = await beatmap.controlPoints();
      const beatmapTimingPoint = await beatmap.timingPointAt(1000);
      const beatmapTimingPoints = await beatmap.timingPoints();
      const beatmapHitObjects = await beatmap.hitObjects();
      const beatmapHitObjectCount = await beatmap.hitObjectCount();
      const beatmapTicks = await beatmap.timingTicks({
        startTime: 0,
        endTime: 1000,
        snapDivisor: 4,
      });

      const controlPoint = beatmap.value.timingPoints[0]!;
      const cp = new ControlPointClient(controlPoint);
      const cpBpm = await cp.bpm();
      const cpInherited = await cp.isInherited();
      cp.dispose();

      console.log({
        loaded: loaded.hitObjects,
        loadedFile: 'hitObjects' in loadedFile ? loadedFile.hitObjects : loadedFile.unavailable,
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
