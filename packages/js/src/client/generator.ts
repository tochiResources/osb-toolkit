import type { Configuration } from '../generated';
import { GeneratorAPI } from '../generated/api/storyboard/GeneratorAPI';
import {
    registerClientLifecycle,
    resolveFilesystem,
    resolveRuntimeConfiguration,
} from '../generated/bridge';
import { Generator as GeneratorBase } from '../generated/client/base/runtime/storyboard/Generator';
import type { GeneratorOptions, StoryboardOptions } from '../generated/client/options';
import { Audio, AudioImpl } from '../generated/client/runtime/Audio';
import { Generator } from '../generated/client/runtime/storyboard/Generator';
import { Group, GroupImpl } from '../generated/client/runtime/storyboard/Group';
import { Layer, LayerImpl } from '../generated/client/runtime/storyboard/Layer';
import { Sprite, SpriteImpl } from '../generated/client/runtime/storyboard/Sprite';

export type { Disposable } from '../generated/bridge';

/** A callback that authors against a live generator before it is disposed. */
export type StoryboardCallback<T> = (generator: Generator) => T;

function generatorOptions(
    options: StoryboardOptions,
    configuration?: Configuration
): GeneratorOptions {
    return {
        ...options,
        configuration: configuration ?? undefined,
    };
}

type StoryboardArgument<T> = StoryboardCallback<T> | StoryboardOptions | number;

function resolveStoryboardArguments<T>(
    first: StoryboardArgument<T>,
    second?: StoryboardCallback<T> | number,
    third?: StoryboardCallback<T>
): { options: StoryboardOptions; callback: StoryboardCallback<T> } {
    let options: StoryboardOptions = {};
    let callback: StoryboardCallback<T> | undefined;
    if (typeof first === 'function') {
        callback = first;
    } else if (typeof first === 'number') {
        options = { width: first };
        if (typeof second === 'number') {
            options.height = second;
            callback = third;
        } else {
            callback = second as StoryboardCallback<T> | undefined;
        }
    } else {
        options = first ?? {};
        callback = second as StoryboardCallback<T> | undefined;
    }
    if (typeof callback !== 'function') {
        throw new TypeError('createStoryboard requires a callback function');
    }
    return { options, callback };
}

function isPromiseLike<T>(value: unknown): value is PromiseLike<T> {
    return (
        typeof value === 'object' &&
        value !== null &&
        typeof (value as PromiseLike<T>).then === 'function'
    );
}

function createScopedStoryboard<T>(
    configuration: Configuration | undefined,
    first: StoryboardArgument<T>,
    second?: StoryboardCallback<T> | number,
    third?: StoryboardCallback<T>
): T {
    const { options, callback } = resolveStoryboardArguments(first, second, third);
    resolveFilesystem(options.filesystem);
    const generator = new Generator(generatorOptions(options, configuration));
    const dispose = (): void => {
        if (options.dispose !== false) {
            generator.dispose();
        }
    };
    try {
        const result = callback(generator);
        if (isPromiseLike<T>(result)) {
            return Promise.resolve(result).finally(dispose) as unknown as T;
        }
        dispose();
        return result;
    } catch (error) {
        dispose();
        throw error;
    }
}

/**
 * Creates a live storyboard generator, runs `callback` with it and always
 * disposes the generator afterwards, including when the callback throws or
 * rejects. Returns the callback's result so the built model (or another derived
 * value) can escape the scope; pass `options` (or `width`/`height`) to set the
 * global generator options such as the storyboard resolution.
 */
export function createStoryboard<T>(callback: StoryboardCallback<T>): T;
export function createStoryboard<T>(width: number, callback: StoryboardCallback<T>): T;
export function createStoryboard<T>(
    width: number,
    height: number,
    callback: StoryboardCallback<T>
): T;
export function createStoryboard<T>(options: StoryboardOptions, callback: StoryboardCallback<T>): T;
export function createStoryboard<T>(
    first: StoryboardArgument<T>,
    second?: StoryboardCallback<T> | number,
    third?: StoryboardCallback<T>
): T {
    return createScopedStoryboard(undefined, first, second, third);
}

/** Internal factory-backed form used by `client.create` with fallback configuration. */
export function createStoryboardWithConfiguration<T>(
    configuration: Configuration | undefined,
    first: StoryboardArgument<T>,
    second?: StoryboardCallback<T> | number,
    third?: StoryboardCallback<T>
): T {
    return createScopedStoryboard(configuration, first, second, third);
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
export function run(effect: EffectGenerator): EffectGenerator {
    effect.generate();
    return effect;
}
