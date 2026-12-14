import type { Storyboard } from '../../lib';
import type { Axis, Call, Channel } from './types';

/** The strictly 3D constructors and the 3D world / unified storyboard bake. */
export interface Scene3dHelpers {
  /** A circular orbit position channel. */
  orbit(options?: {
    center?: number[];
    radius?: number;
    radiusX?: number;
    radiusY?: number;
    startAngle?: number;
    sweep?: number;
    count?: number;
  }): Promise<Channel>;
  /** A 2D circular orbit (`z = 0`). */
  orbit2d(options?: {
    center?: [number, number];
    radius?: number;
    radiusX?: number;
    radiusY?: number;
    startAngle?: number;
    sweep?: number;
    count?: number;
  }): Promise<Channel>;
  /** A procedural spin about an axis. */
  spin(options?: {
    axis?: Axis;
    turns?: number;
    duration?: number;
    count?: number;
  }): Promise<Channel>;
  /** Independent spins about X, Y and Z. */
  tumble(options?: { turns?: number[]; duration?: number; count?: number }): Promise<Channel>;
  /** A position channel sampled along a polyline. */
  pathFollow(
    points: number[][],
    options?: { count?: number; byArcLength?: boolean }
  ): Promise<Channel>;
  /**
   * Bakes a 3D world (`{ nodes, camera, options }`) into a full storyboard
   * model; `options2d` controls the embedding of any 2D subtrees.
   */
  bakeWorld(world: unknown, options2d?: unknown): Promise<Storyboard>;
  /**
   * Bakes a set of 2D and 3D worlds (`{ worlds2d, worlds3d, options, options2d }`)
   * into one storyboard model.
   */
  bakeScene(input: unknown): Promise<Storyboard>;
  /**
   * Re-eases every node and camera channel in a plain 3D scene, returning the
   * updated scene value.
   */
  applyEasing(scene: unknown, options?: { easing?: string; samples?: number }): Promise<unknown>;
  /** Re-eases every channel following a cubic-bezier curve. */
  applyBezier(
    scene: unknown,
    options?: { x1?: number; y1?: number; x2?: number; y2?: number; samples?: number }
  ): Promise<unknown>;
  /** Scales a whole 3D scene in time about `anchor`. */
  retime(scene: unknown, options?: { factor?: number; anchor?: number }): Promise<unknown>;
  /** The Euler rotation that points an object's local `+Z` at `target`. */
  lookAt(eye: number[], target: number[], options?: { up?: number[] }): Promise<number[]>;
  /** A `lookAt` rotation channel (one Euler key per position key). */
  lookAtChannel(
    positions: Channel,
    target: number[],
    options?: { up?: number[] }
  ): Promise<Channel>;
  /** The Euler rotation that turns `position` towards `camera`. */
  billboard(position: number[], camera: number[], options?: { up?: number[] }): Promise<number[]>;
  /** A `billboard` rotation channel sampled at `positions`. */
  billboardChannel(
    positions: Channel,
    camera: Channel,
    options?: { up?: number[] }
  ): Promise<Channel>;
  /** `count` copies of `channel`, each lagging by `spacing` ms. */
  trail(channel: Channel, options?: { count?: number; spacing?: number }): Promise<Channel[]>;
  /** Lays `text` out against a bitmap glyph atlas, returning `{ glyphs }`. */
  text(text: string, atlas: unknown, options?: unknown): Promise<unknown>;
}

/** Builds the strictly 3D constructor + world-bake client. */
export function createScene3dHelpers(call: Call): Scene3dHelpers {
  return {
    orbit: (options = {}) => call('scene3d.orbit', options),
    orbit2d: (options = {}) => call('scene3d.orbit', options),
    spin: (options = {}) => call('scene3d.spin', options),
    tumble: (options = {}) => call('scene3d.tumble', options),
    pathFollow: (points, options = {}) => call('scene3d.pathFollow', { points, ...options }),
    bakeWorld: (world, options2d = {}) => call('scene3d.bakeWorld', { world, options2d }),
    bakeScene: input => call('scene3d.bakeScene', input),
    applyEasing: (scene, options = {}) => call('scene3d.applyEasing', { scene, ...options }),
    applyBezier: (scene, options = {}) => call('scene3d.applyBezier', { scene, ...options }),
    retime: (scene, options = {}) => call('scene3d.retime', { scene, ...options }),
    lookAt: (eye, target, options = {}) => call('scene3d.lookAt', { eye, target, ...options }),
    lookAtChannel: (positions, target, options = {}) =>
      call('scene3d.lookAtChannel', { positions, target, ...options }),
    billboard: (position, camera, options = {}) =>
      call('scene3d.billboard', { position, camera, ...options }),
    billboardChannel: (positions, camera, options = {}) =>
      call('scene3d.billboardChannel', { positions, camera, ...options }),
    trail: (channel, options = {}) => call('scene3d.trail', { channel, ...options }),
    text: (text, atlas, options = {}) => call('scene3d.text', { text, atlas, options }),
  };
}
