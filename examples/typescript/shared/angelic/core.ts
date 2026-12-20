// Shared constants, deterministic RNG, channels and geometry for the
// Angelic Layer storyboard pipeline.

import { OsbOrigin } from '@tochii/osb-sdk-js';

export const WIDTH = 854;
export const HEIGHT = 480;
export const BEAT = 454.545454545455;
export const INT_BEAT = 454;
export const AUDIO_DURATION = 321000;

export const COLOR = {
  white: { r: 1, g: 1, b: 1, a: 1 },
  black: { r: 0, g: 0, b: 0, a: 1 },
  antiqueWhite: { r: 250 / 255, g: 235 / 255, b: 215 / 255, a: 1 },
  smoke: { r: 0.5266665, g: 0.8390663, b: 1, a: 1 },
  beige: { r: 0.9137547, g: 0.9137547, b: 0.9137547, a: 1 },
  feather1: { r: 0.21321559, g: 0.2646741, b: 0.28693986, a: 1 },
  royalBlue: { r: 0.2549, g: 0.4118, b: 0.8824, a: 1 },
  featherA: { r: 0.7372549, g: 0.9333334, b: 1, a: 0.1 },
  featherB: { r: 0.7399999, g: 0.93500006, b: 1, a: 0.10333328 },
  lyricsMin: { r: 1, g: 1, b: 1, a: 1 },
  lyricsMax: { r: 120 / 255, g: 120 / 255, b: 120 / 255, a: 1 },
};

export const BITMAP = {
  'sb/p.png': { width: 530, height: 534 },
  'sb/feather/feather1.png': { width: 365, height: 1021 },
  'sb/feather/feather2.png': { width: 137, height: 397 },
  'sb/feather/feather3.png': { width: 105, height: 329 },
} as const;

export type Vec2 = { x: number; y: number };
export type Color = { r: number; g: number; b: number; a: number };

export const deg = (value: number) => (value * Math.PI) / 180;
export const rgba = (color: Color) => [color.r, color.g, color.b, color.a];
export const clamp = (value: number, min: number, max: number) =>
  Math.min(max, Math.max(min, value));
export const lerp = (a: number, b: number, t: number) => a + (b - a) * t;

/** Deterministic 32-bit seeded RNG matching .NET's legacy `System.Random`. */
export class Rng {
  private readonly seedArray = new Int32Array(56);
  private inext = 0;
  private inextp = 21;

  constructor(seed: number) {
    const subtraction = seed === -2147483648 ? 2147483647 : Math.abs(seed | 0);
    let mj = 161803398 - subtraction;
    this.seedArray[55] = mj;
    let mk = 1;
    for (let i = 1; i < 55; i++) {
      const index = (21 * i) % 55;
      this.seedArray[index] = mk;
      mk = mj - mk;
      if (mk < 0) mk += 2147483647;
      mj = this.seedArray[index]!;
    }
    for (let k = 1; k < 5; k++) {
      for (let i = 1; i < 56; i++) {
        this.seedArray[i] = this.seedArray[i]! - this.seedArray[1 + ((i + 30) % 55)]!;
        if (this.seedArray[i]! < 0) this.seedArray[i] = this.seedArray[i]! + 2147483647;
      }
    }
  }

  private sample(): number {
    this.inext = this.inext + 1 >= 56 ? 1 : this.inext + 1;
    this.inextp = this.inextp + 1 >= 56 ? 1 : this.inextp + 1;
    let value = this.seedArray[this.inext]! - this.seedArray[this.inextp]!;
    if (value === 2147483647) value--;
    if (value < 0) value += 2147483647;
    this.seedArray[this.inext] = value;
    return value * (1 / 2147483647);
  }

  range(min: number, max: number): number {
    return min + this.sample() * (max - min);
  }

  int(min: number, max: number): number {
    if (max <= min) return min;
    return Math.trunc(this.sample() * (max - min)) + min;
  }

  float(min: number, max: number): number {
    return Math.fround(min + this.sample() * (max - min));
  }
}

let rng = new Rng(0);

export function seedRng(seed: number): void {
  rng = new Rng(seed);
}

export const rnd = (min: number, max: number) => rng.range(min, max);
export const rndf = (min: number, max: number) => rng.float(min, max);
export const ri = (min: number, max: number) => rng.int(min, max);

/** A keyframed channel with linear interpolation; missing times use the fallback. */
export class Channel<T> {
  private readonly values = new Map<number, T>();

  constructor(private readonly fallback: T) {}

  add(time: number, value: T): void {
    this.values.set(time, value);
  }

  get size(): number {
    return this.values.size;
  }

  valueAt(time: number): T {
    if (this.values.size === 0) return this.fallback;
    const keys = [...this.values.entries()].sort((a, b) => a[0] - b[0]);
    if (time <= keys[0]![0]) return keys[0]![1];
    if (time >= keys[keys.length - 1]![0]) return keys[keys.length - 1]![1];
    for (let i = 0; i < keys.length - 1; i++) {
      const [t0, v0] = keys[i]!;
      const [t1, v1] = keys[i + 1]!;
      if (time <= t1) {
        const t = t1 === t0 ? 0 : (time - t0) / (t1 - t0);
        if (typeof v0 === 'number') return lerp(v0, v1 as unknown as number, t) as T;
        if (Array.isArray(v0)) {
          return (v0 as number[]).map((v, index) =>
            lerp(v, (v1 as number[])[index]!, t)
          ) as unknown as T;
        }
        return v0;
      }
    }
    return keys[keys.length - 1]![1];
  }

  entries(): [number, T][] {
    return [...this.values.entries()].sort((a, b) => a[0] - b[0]);
  }
}

export type Channel3 = { x: Channel<number>; y: Channel<number>; z: Channel<number> };

export function channel3(): Channel3 {
  return {
    x: new Channel(0),
    y: new Channel(0),
    z: new Channel(0),
  };
}

export function positionKeys(channel: Channel3): { time: number; value: number[] }[] {
  const times = new Set<number>();
  for (const item of [...channel.x.entries(), ...channel.y.entries(), ...channel.z.entries()]) {
    times.add(item[0]);
  }
  return [...times]
    .sort((a, b) => a - b)
    .map(time => ({
      time,
      value: [channel.x.valueAt(time), channel.y.valueAt(time), channel.z.valueAt(time)],
    }));
}

export function vector2Keys(channel: Channel<number[]>): { time: number; value: number[] }[] {
  return channel.entries().map(([time, value]) => ({ time, value }));
}

export function scalarKeys(channel: Channel<number>): { time: number; value: number }[] {
  return channel.entries().map(([time, value]) => ({ time, value }));
}

export function colorKeys(channel: Channel<number[]>): { time: number; value: number[] }[] {
  return channel.entries().map(([time, value]) => ({ time, value }));
}

/** Adds a short keyed impulse (with optional hold/reset), as the 3D effects use. */
export function setHelperScalar(
  channel: Channel<number>,
  time: number,
  duration: number,
  value: number,
  resetDuration = 0,
  holdReset = false
): void {
  const delay = duration < 10 ? 10 : duration;
  const previous = channel.valueAt(time);
  if (channel.size > 0) channel.add(time, previous);
  channel.add(time + 8 + delay, value);
  if (resetDuration > 0 && holdReset) channel.add(time + 8 + delay + resetDuration, value);
  if (resetDuration > 0) {
    channel.add(time + 8 + delay + resetDuration + (holdReset ? 10 : 0), previous);
  }
}

export function setHelperVector(
  channel: Channel<number[]>,
  time: number,
  duration: number,
  value: number[],
  resetDuration = 0,
  holdReset = false
): void {
  const delay = duration < 10 ? 10 : duration;
  const previous = channel.valueAt(time);
  if (channel.size > 0) channel.add(time, previous);
  channel.add(time + 8 + delay, value);
  if (resetDuration > 0 && holdReset) channel.add(time + 8 + delay + resetDuration, value);
  if (resetDuration > 0) {
    channel.add(time + 8 + delay + resetDuration + (holdReset ? 10 : 0), previous);
  }
}

export function rgbToHsl(color: Color): [number, number, number, number] {
  const max = Math.max(color.r, color.g, color.b);
  const min = Math.min(color.r, color.g, color.b);
  const l = (max + min) / 2;
  if (max === min) return [0, 0, l, color.a];
  const d = max - min;
  const s = l > 0.5 ? d / (2 - max - min) : d / (max + min);
  let h = 0;
  if (max === color.r) h = (color.g - color.b) / d + (color.g < color.b ? 6 : 0);
  else if (max === color.g) h = (color.b - color.r) / d + 2;
  else h = (color.r - color.g) / d + 4;
  return [h / 6, s, l, color.a];
}

export function hslToRgb(h: number, s: number, l: number, a: number): Color {
  if (s === 0) return { r: l, g: l, b: l, a };
  const hue = (p: number, q: number, t: number) => {
    let value = t;
    if (value < 0) value += 1;
    if (value > 1) value -= 1;
    if (value < 1 / 6) return p + (q - p) * 6 * value;
    if (value < 1 / 2) return q;
    if (value < 2 / 3) return p + (q - p) * (2 / 3 - value) * 6;
    return p;
  };
  const q = l < 0.5 ? l * (1 + s) : l + s - l * s;
  const p = 2 * l - q;
  return { r: hue(p, q, h + 1 / 3), g: hue(p, q, h), b: hue(p, q, h - 1 / 3), a };
}

const ORIGIN_VECTOR: Record<string, (w: number, h: number) => Vec2> = {
  [OsbOrigin.TopLeft]: () => ({ x: 0, y: 0 }),
  [OsbOrigin.TopCentre]: (w, h) => ({ x: -w / 2, y: 0 }),
  [OsbOrigin.TopRight]: (w, h) => ({ x: -w, y: 0 }),
  [OsbOrigin.CentreLeft]: (w, h) => ({ x: 0, y: -h / 2 }),
  [OsbOrigin.Centre]: (w, h) => ({ x: -w / 2, y: -h / 2 }),
  [OsbOrigin.CentreRight]: (w, h) => ({ x: -w, y: -h / 2 }),
  [OsbOrigin.BottomLeft]: (w, h) => ({ x: 0, y: -h }),
  [OsbOrigin.BottomCentre]: (w, h) => ({ x: -w / 2, y: -h }),
  [OsbOrigin.BottomRight]: (w, h) => ({ x: -w, y: -h }),
};

// The widescreen storyboard bounds used by the particle visibility checks.
const SCREEN_LEFT = -106.6667;
const SCREEN_RIGHT = 746.6666;
const SCREEN_TOP = 0;
const SCREEN_BOTTOM = 480;
const SCREEN_CENTER = {
  x: (SCREEN_LEFT + SCREEN_RIGHT) / 2,
  y: (SCREEN_TOP + SCREEN_BOTTOM) / 2,
};
const SCREEN_HALF = {
  x: (SCREEN_RIGHT - SCREEN_LEFT) / 2,
  y: (SCREEN_BOTTOM - SCREEN_TOP) / 2,
};

/** Whether a moving sprite's oriented box ever intersects the screen bounds. */
export function inScreenBounds(
  size: { width: number; height: number },
  start: Vec2,
  end: Vec2,
  rotation: number,
  scale: Vec2,
  origin: OsbOrigin,
  duration: number
): boolean {
  const w = size.width * scale.x;
  const h = size.height * scale.y;
  const offset = ORIGIN_VECTOR[origin]!(w, h);
  const cos = Math.abs(Math.cos(rotation));
  const sin = Math.abs(Math.sin(rotation));
  const halfW = w / 2;
  const halfH = h / 2;
  for (let t = 0; t < duration; t += 200) {
    const progress = duration === 0 ? 0 : t / duration;
    const cx = lerp(start.x, end.x, progress) + offset.x + w / 2;
    const cy = lerp(start.y, end.y, progress) + offset.y + h / 2;
    const dx = cx - SCREEN_CENTER.x;
    const dy = cy - SCREEN_CENTER.y;
    if (Math.abs(dx) > halfW * cos + halfH * sin + SCREEN_HALF.x) continue;
    if (Math.abs(dy) > halfW * sin + halfH * cos + SCREEN_HALF.y) continue;
    if (Math.abs(dx * cos + dy * sin) > SCREEN_HALF.x * cos + SCREEN_HALF.y * sin + halfW) continue;
    if (Math.abs(-dx * sin + dy * cos) > SCREEN_HALF.x * sin + SCREEN_HALF.y * cos + halfH)
      continue;
    return true;
  }
  return false;
}
