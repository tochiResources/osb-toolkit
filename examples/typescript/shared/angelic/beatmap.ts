// Synthetic beatmap, lyric glyph metrics and particle presets for the pipeline.
// The beatmap supplies the timing point and the hit objects that the follow and
// highlight effects react to; the bitmap sizes match the mapset assets.

import { OsbEasing, OsbOrigin } from '@tochii/osb-sdk-js';

import { BEAT, COLOR, type Color, type Vec2 } from './core';

export const FOLLOW_WINDOWS: [number, number][] = [
  [75431, 77022],
  [79976, 80772],
  [82704, 84181],
  [86795, 88045],
  [91795, 92590],
  [92704, 93499],
  [93613, 94408],
  [94522, 95317],
  [95431, 96795],
  [106340, 107135],
  [107249, 108044],
  [108158, 108953],
  [109067, 109862],
  [109976, 111340],
  [262704, 284522],
  [284522, 285885],
  [285885, 291795],
];

const FOLLOW_COUNTS = [8, 4, 8, 6, 6, 5, 6, 4, 8, 10, 5, 6, 5, 4, 138, 3, 18];

const HIGHLIGHT_WINDOWS: [number, number][] = [
  [233613, 236795],
  [237249, 240431],
  [240886, 244067],
  [244522, 247931],
  [248158, 251340],
  [251795, 254976],
  [255431, 258613],
  [259067, 262476],
];
const HIGHLIGHT_ITERATIONS = [67, 67, 67, 67, 67, 67, 67, 65];

/** Builds the synthetic beatmap: one timing point plus the follow/highlight objects. */
export function syntheticBeatmap(): string {
  const lines = [
    'osu file format v14',
    '',
    '[General]',
    'AudioFilename: audio.ogg',
    'Mode: 0',
    'StackLeniency: 0.1',
    '',
    '[Metadata]',
    'Title:Angelic layer (Kurubukko Remix)',
    'Artist:SHIKI',
    'Creator:Lince Cosmico',
    'Version:Astral Voyager',
    'BeatmapSetID:2301567',
    '',
    '[Difficulty]',
    'CircleSize:4',
    'OverallDifficulty:8.4',
    'ApproachRate:9',
    'SliderMultiplier:1.6',
    'SliderTickRate:1',
    '',
    '[TimingPoints]',
    '482,454.545454545455,4,2,1,30,1,0',
    '',
    '[HitObjects]',
  ];
  let first = true;
  const hits: { time: number; line: string }[] = [];
  const addHit = (x: number, y: number, time: number, circle: boolean, length: number) => {
    const cx = Math.round(x);
    const cy = Math.round(y);
    if (circle) {
      hits.push({ time, line: `${cx},${cy},${Math.round(time)},1,0,0:0:0:0:` });
      return;
    }
    const ex = Math.round(x + length);
    hits.push({
      time,
      line: `${cx},${cy},${Math.round(time)},2,0,L|${ex}:${cy},1,${length.toFixed(6)},0|0,2:0|0,0:0:0:`,
    });
  };
  FOLLOW_WINDOWS.forEach(([start, end], windowIndex) => {
    const count = FOLLOW_COUNTS[windowIndex]!;
    const span = end - start - 12;
    for (let index = 0; index < count; index++) {
      const time = start + 6 + (span * index) / Math.max(1, count);
      const x = 80 + ((index * 37 + windowIndex * 23) % 440);
      const y = 80 + ((index * 29 + windowIndex * 17) % 300);
      addHit(x, y, time, first, 8);
      first = false;
    }
  });
  HIGHLIGHT_WINDOWS.forEach(([start], windowIndex) => {
    const iterations = HIGHLIGHT_ITERATIONS[windowIndex]!;
    const timestep = BEAT / 16;
    const duration = 5 + (iterations - 1) * timestep + timestep / 2;
    const pixelLength = (duration * 1.6 * 100) / BEAT;
    addHit(120 + windowIndex * 20, 140 + windowIndex * 24, start + 100, false, pixelLength);
  });
  hits.sort((a, b) => a.time - b.time);
  for (const hit of hits) lines.push(hit.line);
  return `${lines.join('\n')}\n`;
}

export function glyphMetrics(): Record<string, { path: string; advance: number; offsetY: number }> {
  const entries: [string, number, number][] = [
    ['b', 45, 16],
    ['e', 42, 33],
    ['a', 39, 33],
    ['t', 31, 20],
    ['m', 55, 33],
    ['p', 45, 33],
    [':', 15, 35],
    ['l', 17, 16],
    ['i', 13, 16],
    ['n', 44, 33],
    ['c', 41, 33],
    ['o', 44, 33],
    ['s', 37, 33],
    ['r', 29, 33],
    ['y', 39, 20],
    ['d', 45, 16],
    ['h', 44, 16],
    ['u', 44, 33],
    ['z', 37, 33],
    ['k', 39, 16],
  ];
  const metrics: Record<string, { path: string; advance: number; offsetY: number }> = {};
  for (const [character, advance, offsetY] of entries) {
    const hex = character.charCodeAt(0).toString(16).padStart(4, '0');
    metrics[character] = { path: `sb/lyrics/${hex}.png`, advance, offsetY };
  }
  return metrics;
}

export interface ParticleOptions {
  path: string;
  origin: OsbOrigin;
  scale: Vec2;
  rotation: number;
  color: Color;
  colorVariance: number;
  additive: boolean;
  particleCount: number;
  lifetime: number;
  spawnOrigin: Vec2;
  spawnSpread: number;
  angle: number;
  cutoffAtY: number;
  angleSpread: number;
  speed: number;
  easing: OsbEasing;
  layerName: string;
  osbLayer: 'Background' | 'Foreground' | 'Overlay';
  varyingSpeed?: boolean;
  feather?: boolean;
}

export const FEATHER_A: ParticleOptions = {
  path: 'sb/feather/feather1.png',
  origin: OsbOrigin.Centre,
  scale: { x: 0.05, y: 0.05 },
  rotation: 360,
  color: COLOR.featherA,
  colorVariance: 0.2,
  additive: true,
  particleCount: 200,
  lifetime: 5000,
  spawnOrigin: { x: 320, y: 200 },
  spawnSpread: 100,
  angle: -20,
  cutoffAtY: 0,
  angleSpread: 20,
  speed: 50,
  easing: OsbEasing.None,
  layerName: 'feathers',
  osbLayer: 'Foreground',
  varyingSpeed: true,
  feather: true,
};

export const FEATHER_B: ParticleOptions = {
  ...FEATHER_A,
  color: COLOR.featherB,
  colorVariance: 0.6,
  angle: -160,
};

export const SLOW_OPTIONS: ParticleOptions = {
  path: 'sb/p.png',
  origin: OsbOrigin.Centre,
  scale: { x: 0.01, y: 0.01 },
  rotation: 0,
  color: COLOR.white,
  colorVariance: 0,
  additive: true,
  particleCount: 150,
  lifetime: 10000,
  spawnOrigin: { x: 320, y: 480 },
  spawnSpread: 360,
  angle: -90,
  cutoffAtY: 300,
  angleSpread: 60,
  speed: 10,
  easing: OsbEasing.None,
  layerName: '',
  osbLayer: 'Background',
};

export const PARTICLE_BOTTOM: ParticleOptions = {
  ...SLOW_OPTIONS,
  path: 'sb/p.png',
  scale: { x: 0.005, y: 0.005 },
  particleCount: 200,
  speed: 50,
  layerName: 'particles bottom',
  osbLayer: 'Background',
};

export const PARTICLE_TOP: ParticleOptions = {
  ...PARTICLE_BOTTOM,
  scale: { x: 0.01, y: 0.01 },
  particleCount: 100,
  layerName: 'particles top',
  osbLayer: 'Overlay',
};
