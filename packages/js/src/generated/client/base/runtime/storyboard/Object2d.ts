import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Object2dAPI } from '../../../../api/storyboard/Object2dAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Node2dChild } from '../../../../models/storyboard/Node2dChild';
import type { Object2d as Object2dModel } from '../../../../models/storyboard/Object2d';
import type { Object2dInfo } from '../../../../models/storyboard/Object2dInfo';
import type { Object2dState } from '../../../../models/storyboard/Object2dState';
import type { OptionalObject2dResult } from '../../../../models/api/storyboard/OptionalObject2dResult';
import type { Scene2d } from '../../../../models/scene/Scene2d';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Node2d } from '../../../runtime/storyboard/Node2d';
import type { Object2d as Object2dRuntime } from '../../../runtime/storyboard/Object2d';
import type { Object2dAddChildOptions, Object2dAddChildrenOptions, Object2dColorOptions, Object2dConfigureOptions, Object2dExcludeOptions, Object2dFadeOptions, Object2dGetChildOptions, Object2dRemoveChildOptions, Object2dRemoveChildrenOptions, Object2dStateOptions, Object2dTimeOptions, ParentOptions } from '../../../options';
import { isObject2dAddChildOptions, isObject2dAddChildrenOptions, isObject2dColorOptions, isObject2dExcludeOptions, isObject2dFadeOptions, isObject2dGetChildOptions, isObject2dRemoveChildOptions, isObject2dRemoveChildrenOptions, isObject2dStateOptions, isObject2dTimeOptions, isParentOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Object2d` base client.
 */
export abstract class Object2d implements Disposable {
    /** Creates a new `Object2d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: Object2dModel
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D object state
     */
    stateAt(time: number): Object2dState;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    stateAt(options: Object2dStateOptions): Object2dState;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    stateAt(...args: unknown[]): Object2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Object2dAPI['stateAt']>[0]));
    }

    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    addChild(child: Node2dChild): Object2dRuntime;
    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param options Append a child to a 2D object.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    addChild(options: Object2dAddChildOptions): Object2dRuntime;
    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param options Append a child to a 2D object.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    addChild(...args: unknown[]): Object2dRuntime {
        const options: Object2dAddChildOptions =
            args.length === 1 && isObject2dAddChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ child: args[0] } as Object2dAddChildOptions)
            : (() => {
                  throw new TypeError(`addChild: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).addChild({ ...options, object: this.value } as Parameters<Object2dAPI['addChild']>[0]));
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    addChildren(children: Node2dChild[]): Object2dRuntime;
    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param options Append several children to a 2D object.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    addChildren(options: Object2dAddChildrenOptions): Object2dRuntime;
    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param options Append several children to a 2D object.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    addChildren(...args: unknown[]): Object2dRuntime {
        const options: Object2dAddChildrenOptions =
            args.length === 1 && isObject2dAddChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ children: args[0] } as Object2dAddChildrenOptions)
            : (() => {
                  throw new TypeError(`addChildren: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).addChildren({ ...options, object: this.value } as Parameters<Object2dAPI['addChildren']>[0]));
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    anchorAt(time: number): Vector2;
    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    anchorAt(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    anchorAt(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).anchorAt({ ...options, object: this.value } as Parameters<Object2dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    anchorXAt(time: number): number;
    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    anchorXAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    anchorXAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).anchorXAt({ ...options, object: this.value } as Parameters<Object2dAPI['anchorXAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    anchorYAt(time: number): number;
    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    anchorYAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    anchorYAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).anchorYAt({ ...options, object: this.value } as Parameters<Object2dAPI['anchorYAt']>[0])).value;
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    color(time: number, color: Color4 | null): void;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    color(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    color(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    color(options: Object2dColorOptions): void;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    color(...args: unknown[]): void {
        const options: Object2dColorOptions =
            args.length === 1 && isObject2dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dColorOptions)
            : (() => {
                  throw new TypeError(`color: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).color({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['color']>[0]), object: this.value } as Parameters<Object2dAPI['color']>[0]));
    }

    /**
     * Sample the 2D object's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's color at a time.
     */
    colorAt(time: number): Color4;
    /**
     * Sample the 2D object's color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color at a time.
     */
    colorAt(options: Object2dTimeOptions): Color4;
    /**
     * Sample the 2D object's color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color at a time.
     */
    colorAt(...args: unknown[]): Color4 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).colorAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    colorEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    colorEasingAt(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    colorEasingAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).colorEasingAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorEasingAt']>[0])).value;
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsb(time: number, color: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsb(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsb(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsb(options: Object2dColorOptions): void;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsb(...args: unknown[]): void {
        const options: Object2dColorOptions =
            args.length === 1 && isObject2dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dColorOptions)
            : (() => {
                  throw new TypeError(`colorHsb: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).colorHsb({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['colorHsb']>[0]), object: this.value } as Parameters<Object2dAPI['colorHsb']>[0]));
    }

    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    colorHsbAt(time: number): Color4;
    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    colorHsbAt(options: Object2dTimeOptions): Color4;
    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    colorHsbAt(...args: unknown[]): Color4 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).colorHsbAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorHsbAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    colorHsbEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    colorHsbEasingAt(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    colorHsbEasingAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).colorHsbEasingAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorHsbEasingAt']>[0])).value;
    }

    /**
     * Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Object2dConfigureOptions): Object2dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Object2dAPI['configure']>[0]));
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param fade The opacity at the start.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fade(time: number, fade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fade(startTime: number, endTime: number, startFade: number | null, endFade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fade(easing: CommandEasing, startTime: number, endTime: number, startFade: number | null, endFade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param options A 2D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fade(options: Object2dFadeOptions): void;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param options A 2D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fade(...args: unknown[]): void {
        const options: Object2dFadeOptions =
            args.length === 1 && isObject2dFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dFadeOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dFadeOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).fade({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['fade']>[0]), object: this.value } as Parameters<Object2dAPI['fade']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    fadeEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    fadeEasingAt(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    fadeEasingAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`fadeEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).fadeEasingAt({ ...options, object: this.value } as Parameters<Object2dAPI['fadeEasingAt']>[0])).value;
    }

    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * @param index The zero-based child index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    getChild(index: number): Node2d;
    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * @param options Look up a child of a 2D object by index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    getChild(options: Object2dGetChildOptions): Node2d;
    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * @param options Look up a child of a 2D object by index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    getChild(...args: unknown[]): Node2d {
        const options: Object2dGetChildOptions =
            args.length === 1 && isObject2dGetChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object2dGetChildOptions)
            : (() => {
                  throw new TypeError(`getChild: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).getChild({ ...options, object: this.value } as Parameters<Object2dAPI['getChild']>[0]));
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Return the 2D object's identity, hierarchy and configuration information.
     *
     * @returns Return the 2D object's identity, hierarchy and configuration information.
     */
    info(): Object2dInfo {
        return new Object2dAPI(this.configuration).info({ object: this.value } as Parameters<Object2dAPI['info']>[0]);
    }

    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    isActive(time: number): boolean;
    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    isActive(options: Object2dTimeOptions): boolean;
    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    isActive(...args: unknown[]): boolean {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).isActive({ ...options, object: this.value } as Parameters<Object2dAPI['isActive']>[0])).value;
    }

    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    opacityAt(time: number): number;
    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    opacityAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    opacityAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).opacityAt({ ...options, object: this.value } as Parameters<Object2dAPI['opacityAt']>[0])).value;
    }

    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parent(): OptionalObject2dResult;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parent(scene: Scene2d | null): OptionalObject2dResult;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param options The remaining options (`scene3d`).
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parent(scene: Scene2d | null, options?: Omit<ParentOptions, 'scene'>): OptionalObject2dResult;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parent(options: ParentOptions): OptionalObject2dResult;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parent(...args: unknown[]): OptionalObject2dResult {
        const options: ParentOptions =
            args.length === 1 && isParentOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ParentOptions)
            : args.length === 1
            ? ({ scene: args[0] } as ParentOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), scene: args[0] } as ParentOptions)
            : (() => {
                  throw new TypeError(`parent: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).parent({ ...options, child: this.value } as Parameters<Object2dAPI['parent']>[0]));
    }

    /**
     * Sample the 2D object's local position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    positionAt(time: number): Vector2;
    /**
     * Sample the 2D object's local position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    positionAt(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's local position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    positionAt(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).positionAt({ ...options, object: this.value } as Parameters<Object2dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local X position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    positionXAt(time: number): number;
    /**
     * Sample the 2D object's local X position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    positionXAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local X position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    positionXAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionXAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).positionXAt({ ...options, object: this.value } as Parameters<Object2dAPI['positionXAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local Y position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    positionYAt(time: number): number;
    /**
     * Sample the 2D object's local Y position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    positionYAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local Y position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    positionYAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionYAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).positionYAt({ ...options, object: this.value } as Parameters<Object2dAPI['positionYAt']>[0])).value;
    }

    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param index The zero-based child index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    removeChild(index: number): Object2dRuntime;
    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    removeChild(options: Object2dRemoveChildOptions): Object2dRuntime;
    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    removeChild(...args: unknown[]): Object2dRuntime {
        const options: Object2dRemoveChildOptions =
            args.length === 1 && isObject2dRemoveChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object2dRemoveChildOptions)
            : (() => {
                  throw new TypeError(`removeChild: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).removeChild({ ...options, object: this.value } as Parameters<Object2dAPI['removeChild']>[0]));
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param indexes The zero-based child indexes.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    removeChildren(indexes: number[]): Object2dRuntime;
    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    removeChildren(options: Object2dRemoveChildrenOptions): Object2dRuntime;
    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    removeChildren(...args: unknown[]): Object2dRuntime {
        const options: Object2dRemoveChildrenOptions =
            args.length === 1 && isObject2dRemoveChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as Object2dRemoveChildrenOptions)
            : (() => {
                  throw new TypeError(`removeChildren: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).removeChildren({ ...options, object: this.value } as Parameters<Object2dAPI['removeChildren']>[0]));
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    rotationAt(time: number): number;
    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    rotationAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    rotationAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).rotationAt({ ...options, object: this.value } as Parameters<Object2dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    rotationXAt(time: number): number;
    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    rotationXAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    rotationXAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationXAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).rotationXAt({ ...options, object: this.value } as Parameters<Object2dAPI['rotationXAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    rotationYAt(time: number): number;
    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    rotationYAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    rotationYAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationYAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).rotationYAt({ ...options, object: this.value } as Parameters<Object2dAPI['rotationYAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    scaleAt(time: number): Vector2;
    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    scaleAt(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    scaleAt(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).scaleAt({ ...options, object: this.value } as Parameters<Object2dAPI['scaleAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local X scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    scaleXAt(time: number): number;
    /**
     * Sample the 2D object's local X scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    scaleXAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local X scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    scaleXAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).scaleXAt({ ...options, object: this.value } as Parameters<Object2dAPI['scaleXAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    scaleYAt(time: number): number;
    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    scaleYAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    scaleYAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).scaleYAt({ ...options, object: this.value } as Parameters<Object2dAPI['scaleYAt']>[0])).value;
    }

    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    setExclude(exclude: boolean): void;
    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param options A 2D object exclusion mutation request.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    setExclude(options: Object2dExcludeOptions): void;
    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param options A 2D object exclusion mutation request.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    setExclude(...args: unknown[]): void {
        const options: Object2dExcludeOptions =
            args.length === 1 && isObject2dExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as Object2dExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).setExclude({ ...options, object: this.value } as Parameters<Object2dAPI['setExclude']>[0]));
    }

    /**
     * Return the 2D object subtree's keyframed time span.
     *
     * @returns Return the 2D object subtree's keyframed time span.
     */
    timeRange(): TimeRangeResult {
        return new Object2dAPI(this.configuration).timeRange({ object: this.value } as Parameters<Object2dAPI['timeRange']>[0]);
    }

    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    worldAnchorAt(time: number): Vector2;
    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    worldAnchorAt(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    worldAnchorAt(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldAnchorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).worldAnchorAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldAnchorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    worldColorAt(time: number): Color4;
    /**
     * Sample the 2D object's world color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    worldColorAt(options: Object2dTimeOptions): Color4;
    /**
     * Sample the 2D object's world color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    worldColorAt(...args: unknown[]): Color4 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).worldColorAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    worldOpacityAt(time: number): number;
    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    worldOpacityAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    worldOpacityAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).worldOpacityAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    worldPositionAt(time: number): Vector2;
    /**
     * Sample the 2D object's world position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    worldPositionAt(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's world position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    worldPositionAt(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).worldPositionAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    worldRotationAt(time: number): number;
    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    worldRotationAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    worldRotationAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).worldRotationAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    worldScaleAt(time: number): Vector2;
    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    worldScaleAt(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    worldScaleAt(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object2dAPI(this.configuration).worldScaleAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldScaleAt']>[0])).value;
    }
}
