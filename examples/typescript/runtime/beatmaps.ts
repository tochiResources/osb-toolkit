// Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/beatmaps.ts

import { join } from 'node:path';

import {
  BeatmapClient,
  ControlPointClient,
  createStoryboard,
  nativeConfiguration,
  osb,
} from '@tochii/osb-sdk-js';
import { BeatmapAPI, ControlPointAPI } from '@tochii/osb-sdk-js/lib';

import { OSU, attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = createTempRoot('runtime-beatmaps');
  const osuPath = join(root, 'map.osu');
  osb.io.writeText(osuPath, OSU);
  try {
    await createStoryboard({ width: 640, height: 480 }, async runtime => {
      const loaded = await runtime.generator.loadBeatmap({ text: OSU });
      const loadedFile = await attempt('Generator.loadBeatmapFile', () =>
        runtime.generator.loadBeatmapFile(osuPath)
      );
      const beatmapCount = await runtime.generator.beatmapCount();
      const beatmaps = await runtime.generator.beatmaps();
      const selected = await runtime.generator.selectBeatmap('Normal');
      const beatmap = await runtime.generator.getBeatmap('Normal');
      const activeBeatmap = await runtime.generator.beatmap();
      const hitObjects = await runtime.generator.hitObjects();
      const controlPoints = await runtime.generator.controlPoints();
      const timingPoints = await runtime.generator.timingPoints();
      const timingTicks = await runtime.generator.timingTicks({
        startTime: 0,
        endTime: 2000,
        snapDivisor: 4,
      });
      const timingPointAt = await runtime.generator.timingPointAt(1000);
      const controlPointAt = await runtime.generator.controlPointAt(1000);

      const configuration = nativeConfiguration();
      const beatmapClient = new BeatmapClient(new BeatmapAPI(configuration));
      const beatmapInfo = await beatmapClient.info({ beatmap });
      const beatmapDifficulty = await beatmapClient.difficultyRange({
        difficulty: 5,
        max: 10,
        mid: 6,
        min: 4,
      });
      const bpmAt = await beatmapClient.bpmAt({ beatmap, time: 1000 });
      const beatDurationAt = await beatmapClient.beatDurationAt({ beatmap, time: 1000 });
      const beatmapControlPoint = await beatmapClient.controlPointAt({ beatmap, time: 1000 });
      const beatmapControlPoints = await beatmapClient.controlPoints({ beatmap });
      const beatmapTimingPoint = await beatmapClient.timingPointAt({ beatmap, time: 1000 });
      const beatmapTimingPoints = await beatmapClient.timingPoints({ beatmap });
      const beatmapHitObjects = await beatmapClient.hitObjects({ beatmap });
      const beatmapHitObjectCount = await beatmapClient.hitObjectCount({ beatmap });
      const beatmapTicks = await beatmapClient.timingTicks({
        beatmap,
        startTime: 0,
        endTime: 1000,
        snapDivisor: 4,
      });

      const controlPointClient = new ControlPointClient(new ControlPointAPI(configuration));
      const controlPoint = beatmap.timingPoints[0]!;
      const cpBpm = await controlPointClient.bpm({ controlPoint });
      const cpInherited = await controlPointClient.isInherited({ controlPoint });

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
    osb.io.removeDirAll(root);
  }
}

await main();
