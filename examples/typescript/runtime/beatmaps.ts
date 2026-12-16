// Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/beatmaps.ts

import { join } from 'node:path';

import { Beatmap, ControlPoint, createStoryboard, client } from '@tochii/osb-sdk-js';

import { OSU, attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = await createTempRoot('runtime-beatmaps');
  const osuPath = join(root, 'map.osu');
  await client.io.writeString({ path: osuPath, content: OSU });
  try {
    await createStoryboard({ width: 640, height: 480 }, async generator => {
      const loaded = await generator.loadBeatmap({ text: OSU });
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

      const beatmapInfo = await Beatmap.info({ beatmap });
      const beatmapDifficulty = await Beatmap.difficultyRange({
        difficulty: 5,
        max: 10,
        mid: 6,
        min: 4,
      });
      const bpmAt = await Beatmap.bpmAt({ beatmap, time: 1000 });
      const beatDurationAt = await Beatmap.beatDurationAt({ beatmap, time: 1000 });
      const beatmapControlPoint = await Beatmap.controlPointAt({ beatmap, time: 1000 });
      const beatmapControlPoints = await Beatmap.controlPoints({ beatmap });
      const beatmapTimingPoint = await Beatmap.timingPointAt({ beatmap, time: 1000 });
      const beatmapTimingPoints = await Beatmap.timingPoints({ beatmap });
      const beatmapHitObjects = await Beatmap.hitObjects({ beatmap });
      const beatmapHitObjectCount = await Beatmap.hitObjectCount({ beatmap });
      const beatmapTicks = await Beatmap.timingTicks({
        beatmap,
        startTime: 0,
        endTime: 1000,
        snapDivisor: 4,
      });

      const controlPoint = beatmap.timingPoints[0]!;
      const cpBpm = await ControlPoint.bpm({ controlPoint });
      const cpInherited = await ControlPoint.isInherited({ controlPoint });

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
        timingPoint: beatmapTimingPoint.time,
        timingPointCount: beatmapTimingPoints.timingPoints.length,
        beatmapHitObjects: beatmapHitObjects.hitObjects.length,
        hitObjectCount: beatmapHitObjectCount,
        ticks: beatmapTicks.ticks.length,
        cpBpm,
        cpInherited,
      });
    });
  } finally {
    await client.io.removeDirAll({ path: root });
  }
}

await main();
