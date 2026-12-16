import type { Configuration } from '../lib';
import { GeneratorAPI } from '../lib/api/GeneratorAPI';
import {
  registerClientLifecycle,
  resolveFilesystem,
  resolveRuntimeConfiguration,
} from '../lib/bridge';
import { Generator as GeneratorBase } from '../lib/client/base/runtime/Generator';
import type { GeneratorOptions, StoryboardOptions } from '../lib/client/options';
import { Audio, AudioImpl } from '../lib/client/runtime/Audio';
import { Generator } from '../lib/client/runtime/Generator';
import { Group, GroupImpl } from '../lib/client/runtime/Group';
import { Layer, LayerImpl } from '../lib/client/runtime/Layer';
import { Sprite, SpriteImpl } from '../lib/client/runtime/Sprite';

export type { Disposable } from '../lib/bridge';

/** A callback that authors against a live generator before it is disposed. */
export type StoryboardCallback<T> = (generator: Generator) => T | Promise<T>;

function generatorOptions(
  options: StoryboardOptions,
  configuration?: Configuration
): GeneratorOptions {
  return {
    ...options,
    configuration: configuration ?? undefined,
  };
}

async function createScopedStoryboard<T>(
  optionsOrCallback: StoryboardOptions | StoryboardCallback<T>,
  maybeCallback: StoryboardCallback<T> | undefined,
  configuration: Configuration | undefined
): Promise<T> {
  const callback = typeof optionsOrCallback === 'function' ? optionsOrCallback : maybeCallback;
  if (typeof callback !== 'function') {
    throw new TypeError('createStoryboard requires a callback function');
  }
  const options: StoryboardOptions =
    typeof optionsOrCallback === 'function' ? {} : (optionsOrCallback ?? {});
  resolveFilesystem(options.filesystem);
  const generator = new Generator(generatorOptions(options, configuration));
  try {
    return await callback(generator);
  } finally {
    if (options.dispose !== false) {
      generator.dispose();
    }
  }
}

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
  return createScopedStoryboard(optionsOrCallback, maybeCallback, undefined);
}

/** Internal factory-backed form used by `client.create` with fallback configuration. */
export function createStoryboardWithConfiguration<T>(
  configuration: Configuration | undefined,
  optionsOrCallback: StoryboardOptions | StoryboardCallback<T>,
  maybeCallback?: StoryboardCallback<T>
): Promise<T> {
  return createScopedStoryboard(optionsOrCallback, maybeCallback, configuration);
}

/**
 * The abstract storyboard effect generator. Subclass it and override
 * `generate()`; it mirrors the generated superset `Generator` surface while
 * inheriting the abstract generated base client.
 */
export abstract class EffectGenerator extends GeneratorBase {
  /** Creates a generator for a storyboard with the default 640x480 resolution. */
  constructor();
  /** Creates a generator for a storyboard of the given resolution. */
  constructor(width: number, height?: number);
  /** Creates a generator using the given generator options. */
  constructor(options: GeneratorOptions);
  /** Creates a generator for a storyboard. */
  constructor(optionsOrWidth?: GeneratorOptions | number, height = 480) {
    const options: GeneratorOptions =
      typeof optionsOrWidth === 'number'
        ? { width: optionsOrWidth, height }
        : (optionsOrWidth ?? {});
    const width = options.width ?? 640;
    const heightValue = options.height ?? 480;
    const resolved = resolveRuntimeConfiguration(
      options.configuration ?? undefined,
      width,
      heightValue,
      options.filesystem
    );
    super(resolved.configuration, new GeneratorAPI(resolved.configuration));
    registerClientLifecycle(this, resolved.dispose);
  }

  protected createLayerClient(handle: number): Layer {
    return new LayerImpl(this.configuration, handle);
  }

  protected createGroupClient(handle: number): Group {
    return new GroupImpl(this.configuration, handle);
  }

  protected createSpriteClient(layer: number, sprite: number): Sprite {
    return new SpriteImpl(this.configuration, layer, sprite);
  }

  protected createAudioClient(): Audio {
    return new AudioImpl(this.configuration);
  }
}

/** Runs an effect's `generate()` against a fresh generator. */
export async function run(effect: EffectGenerator): Promise<EffectGenerator> {
  await effect.generate();
  return effect;
}
