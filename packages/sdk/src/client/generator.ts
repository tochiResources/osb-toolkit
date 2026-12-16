import {
  type Beatmap,
  type Configuration,
  type ControlPoint,
  type FftResult,
  type Node3d,
  type OsbLayer,
  type OsbOrigin,
  type SceneCameraValue,
  type Scene,
  type SceneNodeValue,
  type Storyboard,
} from '../lib';
import type { Disposable } from '../lib/bridge';
import type {
  CreateAnimationOptions,
  GeneratorSpriteCreateOptions,
  LayerHandleOptions,
} from '../lib/client';
import { Animation, Generator as GeneratorClient, Layer, Sample, Sprite } from '../lib/client';

export type { Disposable } from '../lib/bridge';

/** Global options for the runtime initialized by {@link createStoryboard}. */
export interface StoryboardOptions {
  /** The storyboard width in pixels (default `640`). */
  width?: number;
  /** The storyboard height in pixels (default `480`). */
  height?: number;
  /**
   * Whether to dispose the runtime after the callback completes (default
   * `true`). Set to `false` to keep the runtime alive for the caller to manage.
   */
  dispose?: boolean;
}

/** A callback that authors against a live generator before it is disposed. */
export type StoryboardCallback<T> = (sb: GeneratorClient) => T | Promise<T>;

/**
 * Creates a live storyboard generator, runs `callback` with it and always
 * disposes the generator afterwards, including when the callback throws or
 * rejects. Returns the callback's result so the built model (or another derived
 * value) can escape the scope; pass `options` to set the global generator
 * options such as the storyboard resolution.
 */
export function createStoryboard<T>(callback: StoryboardCallback<T>): Promise<T>;
export function createStoryboard<T>(
  options: StoryboardOptions,
  callback: StoryboardCallback<T>
): Promise<T>;
export async function createStoryboard<T>(
  optionsOrCallback: StoryboardOptions | StoryboardCallback<T>,
  maybeCallback?: StoryboardCallback<T>
): Promise<T> {
  const callback = typeof optionsOrCallback === 'function' ? optionsOrCallback : maybeCallback;
  if (typeof callback !== 'function') {
    throw new TypeError('createStoryboard requires a callback function');
  }
  const options = typeof optionsOrCallback === 'function' ? {} : (optionsOrCallback ?? {});
  const sb = new GeneratorClient(options.width ?? 640, options.height ?? 480);
  try {
    return await callback(sb);
  } finally {
    if (options.dispose !== false) {
      sb.dispose();
    }
  }
}

/**
 * A storyboard generator (the `StoryboardObjectGenerator` equivalent).
 * Subclass it, override `generate()` and drive the storyboard through the
 * effect-script API backed by a live superset `Generator` client.
 */
export abstract class EffectGenerator implements Disposable {
  private readonly client: GeneratorClient;

  /** Creates a generator for a storyboard with the default 640x480 resolution. */
  constructor();
  /** Creates a generator for a storyboard of the given resolution. */
  constructor(width: number, height?: number);
  /** Creates a generator using the given client configuration. */
  constructor(configuration: Configuration);
  /** Creates a generator for a storyboard. */
  constructor(...args: [] | [width: number, height?: number] | [configuration: Configuration]) {
    const first = args[0];
    if (first === undefined || typeof first === 'number') {
      this.client = new GeneratorClient(first ?? 640, typeof first === 'number' ? args[1] : 480);
    } else {
      this.client = new GeneratorClient(first);
    }
  }

  /** Resolves or creates a layer by name. */
  getLayer(name: string, osbLayer?: OsbLayer | null): Promise<Layer>;
  /** Resolves a layer by index with an optional osu! layer filter. */
  getLayer(index: number, osbLayer?: OsbLayer | null): Promise<Layer>;
  /** Resolves a layer by name or index using options. */
  getLayer(options: LayerHandleOptions): Promise<Layer>;
  getLayer(
    nameOrIndex: string | number | LayerHandleOptions,
    osbLayer?: OsbLayer | null
  ): Promise<Layer> {
    const options: LayerHandleOptions =
      typeof nameOrIndex === 'string'
        ? { name: nameOrIndex, ...(osbLayer != null ? { osbLayer } : {}) }
        : typeof nameOrIndex === 'number'
          ? { index: nameOrIndex, ...(osbLayer != null ? { osbLayer } : {}) }
          : nameOrIndex;
    return this.client.getLayer(options);
  }

  /** Creates a sprite on a layer. */
  async createSprite(layer: string, path: string, origin?: OsbOrigin): Promise<Sprite>;
  async createSprite(options: GeneratorSpriteCreateOptions): Promise<SceneNodeValue>;
  async createSprite(
    layerOrOptions: string | GeneratorSpriteCreateOptions,
    path?: string,
    origin: OsbOrigin = 'Centre' as OsbOrigin
  ): Promise<Sprite | SceneNodeValue> {
    if (typeof layerOrOptions === 'string') {
      return (await this.getLayer(layerOrOptions)).createSprite(path ?? '', origin);
    }
    return this.client.createSprite(layerOrOptions);
  }

  /** Finds a storyboard sprite by global index. */
  getSprite(index: number): Promise<Sprite>;
  /** Finds a storyboard sprite by name. */
  getSprite(name: string): Promise<Sprite>;
  getSprite(indexOrName: number | string): Promise<Sprite> {
    return typeof indexOrName === 'number'
      ? this.client.getSprite(indexOrName)
      : this.client.getSprite(indexOrName);
  }

  /** Finds a generated line node by index. */
  getLine(index: number): Promise<Node3d>;
  /** Finds a generated line node by name. */
  getLine(name: string): Promise<Node3d>;
  getLine(indexOrName: number | string): Promise<Node3d> {
    return typeof indexOrName === 'number'
      ? this.client.getLine(indexOrName)
      : this.client.getLine(indexOrName);
  }

  /** Finds a generated triangle node by index. */
  getTriangle(index: number): Promise<Node3d>;
  /** Finds a generated triangle node by name. */
  getTriangle(name: string): Promise<Node3d>;
  getTriangle(indexOrName: number | string): Promise<Node3d> {
    return typeof indexOrName === 'number'
      ? this.client.getTriangle(indexOrName)
      : this.client.getTriangle(indexOrName);
  }

  /** Finds a generated mesh node by index. */
  getMesh(index: number): Promise<Node3d>;
  /** Finds a generated mesh node by name. */
  getMesh(name: string): Promise<Node3d>;
  getMesh(indexOrName: number | string): Promise<Node3d> {
    return typeof indexOrName === 'number'
      ? this.client.getMesh(indexOrName)
      : this.client.getMesh(indexOrName);
  }

  /** Finds a generator scene by index. */
  getScene(index: number): Promise<Scene>;
  /** Finds a generator scene by name. */
  getScene(name: string): Promise<Scene>;
  getScene(indexOrName: number | string): Promise<Scene> {
    return typeof indexOrName === 'number'
      ? this.client.getScene(indexOrName)
      : this.client.getScene(indexOrName);
  }

  /** Finds a generator or scene camera by index. */
  getCamera(index: number): Promise<SceneCameraValue>;
  /** Finds a generator or scene camera by name. */
  getCamera(name: string): Promise<SceneCameraValue>;
  getCamera(indexOrName: number | string): Promise<SceneCameraValue> {
    return typeof indexOrName === 'number'
      ? this.client.getCamera(indexOrName)
      : this.client.getCamera(indexOrName);
  }

  /** Creates an animation sprite on a layer. */
  async createAnimation(layer: string, options: CreateAnimationOptions): Promise<Animation> {
    return (await this.getLayer(layer)).createAnimation(options);
  }

  /** Adds a sound sample to a layer. */
  async createSample(layer: string, path: string, time: number, volume: number): Promise<Sample> {
    return (await this.getLayer(layer)).createSample(path, time, volume);
  }

  /** The loaded beatmap. */
  getBeatmap(): Promise<Beatmap> {
    return this.client.beatmap();
  }

  /** The FFT magnitudes of the loaded audio. */
  getFft(time: number, magnitudes: number): Promise<FftResult> {
    return this.client.getFft({ time, magnitudes });
  }

  /** The active timing point at a time. */
  getTimingPointAt(time: number): Promise<ControlPoint> {
    return this.client.timingPointAt({ time });
  }

  /** The loaded audio duration in milliseconds. */
  audioDuration(): Promise<number> {
    return this.client.audioDuration();
  }

  /** Starts a transaction: changes can be rolled back or committed. */
  beginTransaction(): Promise<void> {
    return this.client.beginTransaction();
  }

  /** Accepts the most recent transaction. */
  commitTransaction(): Promise<boolean> {
    return this.client.commitTransaction();
  }

  /** Restores the storyboard to the most recent transaction's start. */
  rollbackTransaction(): Promise<boolean> {
    return this.client.rollbackTransaction();
  }

  /** The number of sprites on the storyboard. */
  spriteCount(): Promise<number> {
    return this.client.spriteCount();
  }

  /** The built storyboard model. */
  storyboard(): Promise<Storyboard> {
    return this.client.storyboard();
  }

  /** Whether {@link dispose} has released the underlying runtime. */
  get isDisposed(): boolean {
    return this.client.isDisposed;
  }

  /** Releases the underlying runtime. */
  dispose(): void {
    this.client.dispose();
  }

  /** Builds the storyboard (the effect entry point). */
  abstract generate(): Promise<void>;
}

/** Runs an effect's `generate()` against a fresh generator. */
export async function run(effect: EffectGenerator): Promise<EffectGenerator> {
  await effect.generate();
  return effect;
}
