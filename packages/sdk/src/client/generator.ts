import * as native from '@tochii/osb-toolkit-native';

import { bridgeFetch } from '../interceptor';
import {
  AnimationAPI,
  AudioAPI,
  type Beatmap,
  Configuration,
  type ControlPoint,
  type FftResult,
  GeneratorAPI,
  LayerAPI,
  type OsbLayer,
  type OsbOrigin,
  SampleAPI,
  SpriteAPI,
  type Storyboard,
} from '../lib';
import {
  Animation,
  Audio,
  type CreateAnimationOptions,
  Generator as GeneratorClient,
  Layer,
  Sample,
  Sprite,
} from '../lib/client';

/**
 * A live storyboard runtime bound to a WASM handle. Its clients are driven
 * through the bridge transport; `dispose()` releases the native runtime (called
 * automatically by the `FinalizationRegistry` if you forget).
 */
export class Runtime {
  private readonly handle: native.Runtime;
  private disposed = false;

  /** The osbClient generator client bound to this runtime. */
  readonly generator: GeneratorClient;

  /** The osbClient audio client bound to this runtime. */
  readonly audio: Audio;

  private readonly layerApi: LayerAPI;
  private readonly spriteApi: SpriteAPI;
  private readonly animationApi: AnimationAPI;
  private readonly sampleApi: SampleAPI;

  constructor(width = 640, height = 480) {
    this.handle = new native.Runtime(width, height);
    const configuration = new Configuration({
      fetchApi: bridgeFetch(request => this.handle.exec(request)),
    });
    this.generator = new GeneratorClient(new GeneratorAPI(configuration));
    this.audio = new Audio(new AudioAPI(configuration));
    this.layerApi = new LayerAPI(configuration);
    this.spriteApi = new SpriteAPI(configuration);
    this.animationApi = new AnimationAPI(configuration);
    this.sampleApi = new SampleAPI(configuration);
    runtimeFinalizer.register(this, this.handle, this);
  }

  /** The loaded audio duration in milliseconds. */
  audioDuration(): Promise<number> {
    return this.audio.audioDuration();
  }

  /**
   * Resolves (or creates) a layer by name and binds its handle. When the layer
   * is created on first use, `osbLayer` assigns its osu! layer.
   */
  async layer(name: string, osbLayer?: OsbLayer | null): Promise<Layer> {
    const handle = await this.generator.layerHandle(
      osbLayer === null || osbLayer === undefined ? { name } : { name, osbLayer }
    );
    return new Layer(this.layerApi, this.spriteApi, this.animationApi, this.sampleApi, handle);
  }

  /**
   * Creates a new layer assigned to an osu! layer and binds its handle.
   * Throws when a layer with the same name already exists.
   */
  async createLayer(name: string, osbLayer?: OsbLayer | null): Promise<Layer> {
    const handle = await this.generator.createLayer(
      osbLayer === null || osbLayer === undefined ? { name } : { name, osbLayer }
    );
    return new Layer(this.layerApi, this.spriteApi, this.animationApi, this.sampleApi, handle);
  }

  /** Binds an existing layer/sprite pair. */
  sprite(layer: number, sprite: number): Sprite {
    return new Sprite(this.spriteApi, layer, sprite);
  }

  /** Starts a transaction: changes can be rolled back or committed. */
  beginTransaction(): void {
    this.op('Generator.beginTransaction');
  }

  /** Accepts the most recent transaction. */
  commitTransaction(): boolean {
    return Boolean(this.op('Generator.commitTransaction').value);
  }

  /** Restores the storyboard to the most recent transaction's start. */
  rollbackTransaction(): boolean {
    return Boolean(this.op('Generator.rollbackTransaction').value);
  }

  /** Runs a transaction op directly against the native handle. */
  private op(op: string): Record<string, unknown> {
    const value = this.handle.exec({ op }) as Record<string, unknown>;
    if (typeof value.error === 'string') {
      throw new Error(value.error);
    }
    return value;
  }

  /** Whether {@link dispose} has released this runtime. */
  get isDisposed(): boolean {
    return this.disposed;
  }

  /** Releases the underlying native runtime. Safe to call more than once. */
  dispose(): void {
    if (this.disposed) {
      return;
    }
    this.disposed = true;
    runtimeFinalizer.unregister(this);
    this.handle.dispose();
  }
}

/** Releases a runtime's native handle if `dispose()` was never called. */
const runtimeFinalizer = new FinalizationRegistry<native.Runtime>(handle => handle.dispose());

/** Global options for the runtime initialized by {@link createStoryboard}. */
export interface StoryboardOptions {
  /** The storyboard width in pixels (default `640`). */
  width?: number;
  /** The storyboard height in pixels (default `480`). */
  height?: number;
}

/** A callback that authors against a live runtime before it is disposed. */
export type StoryboardCallback<T> = (runtime: Runtime) => T | Promise<T>;

/**
 * Creates a runtime, runs `callback` with it and always disposes the runtime
 * afterwards, including when the callback throws or rejects. Returns the
 * callback's result so the built model (or another derived value) can escape
 * the scope; pass `options` to set the global runtime options such as the
 * storyboard resolution.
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
  const runtime = new Runtime(options.width, options.height);
  try {
    return await callback(runtime);
  } finally {
    runtime.dispose();
  }
}

/**
 * A storyboard generator (the `StoryboardObjectGenerator` equivalent).
 * Subclass it, override `generate()` and drive the storyboard through the
 * effect-script API.
 */
export abstract class Generator {
  /** The live storyboard runtime. */
  readonly runtime: Runtime;

  /** Creates a generator for a storyboard of the given resolution. */
  constructor(width = 640, height = 480) {
    this.runtime = new Runtime(width, height);
  }

  /** Creates a sprite on a layer. */
  async createSprite(layer: string, path: string, origin: OsbOrigin = 'Centre'): Promise<Sprite> {
    return (await this.getLayer(layer)).createSprite(path, origin);
  }

  /** Returns a layer that creates sprites/animations/samples. */
  getLayer(name: string, osbLayer?: OsbLayer | null): Promise<Layer> {
    return this.runtime.layer(name, osbLayer);
  }

  /** Creates a new layer with an optional osu! layer assignment. */
  createLayer(name: string, osbLayer?: OsbLayer | null): Promise<Layer> {
    return this.runtime.createLayer(name, osbLayer);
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
    return this.runtime.generator.beatmap();
  }

  /** The FFT magnitudes of the loaded audio. */
  getFft(time: number, magnitudes: number): Promise<FftResult> {
    return this.runtime.audio.getFft(time, magnitudes);
  }

  /** The active timing point at a time. */
  getTimingPointAt(time: number): Promise<ControlPoint> {
    return this.runtime.generator.timingPointAt(time);
  }

  /** The number of sprites on the storyboard. */
  spriteCount(): Promise<number> {
    return this.runtime.generator.spriteCount();
  }

  /**
   * The built storyboard model, so `generate()`'s result can be read back like
   * the runtime `Effect::generate` return value.
   */
  storyboard(): Promise<Storyboard> {
    return this.runtime.generator.storyboard();
  }

  /** Releases the underlying runtime. */
  dispose(): void {
    this.runtime.dispose();
  }

  /** Builds the storyboard (the effect entry point). */
  abstract generate(): Promise<void>;
}

/** Runs an effect's `generate()` against a fresh generator. */
export async function run(effect: Generator): Promise<Generator> {
  await effect.generate();
  return effect;
}
