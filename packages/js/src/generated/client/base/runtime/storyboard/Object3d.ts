import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Object3dAPI } from '../../../../api/storyboard/Object3dAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Node3dChild } from '../../../../models/storyboard/Node3dChild';
import type { Object3d as Object3dModel } from '../../../../models/storyboard/Object3d';
import type { Object3dInfo } from '../../../../models/storyboard/Object3dInfo';
import type { Object3dState } from '../../../../models/storyboard/Object3dState';
import type { OptionalObject3dResult } from '../../../../models/api/storyboard/OptionalObject3dResult';
import type { Scene2d } from '../../../../models/scene/Scene2d';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Node3d } from '../../../runtime/storyboard/Node3d';
import type { Object3d as Object3dRuntime } from '../../../runtime/storyboard/Object3d';
import type { Object3dAddChildOptions, Object3dAddChildrenOptions, Object3dColorOptions, Object3dConfigureOptions, Object3dExcludeOptions, Object3dFadeOptions, Object3dGetChildOptions, Object3dRemoveChildOptions, Object3dRemoveChildrenOptions, Object3dStateOptions, Object3dTimeOptions, ParentOptions } from '../../../options';
import { isObject3dAddChildOptions, isObject3dAddChildrenOptions, isObject3dColorOptions, isObject3dExcludeOptions, isObject3dFadeOptions, isObject3dGetChildOptions, isObject3dRemoveChildOptions, isObject3dRemoveChildrenOptions, isObject3dStateOptions, isObject3dTimeOptions, isParentOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Object3d` base client.
 */
export abstract class Object3d implements Disposable {
    /** Creates a new `Object3d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: Object3dModel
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
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D object state
     */
    stateAt(time: number): Object3dState;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    stateAt(options: Object3dStateOptions): Object3dState;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    stateAt(...args: unknown[]): Object3dState {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Object3dAPI['stateAt']>[0]));
    }

    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    addChild(child: Node3dChild): Object3dRuntime;
    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * @param options Append a child to a 3D object.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    addChild(options: Object3dAddChildOptions): Object3dRuntime;
    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * @param options Append a child to a 3D object.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    addChild(...args: unknown[]): Object3dRuntime {
        const options: Object3dAddChildOptions =
            args.length === 1 && isObject3dAddChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ child: args[0] } as Object3dAddChildOptions)
            : (() => {
                  throw new TypeError(`addChild: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).addChild({ ...options, object: this.value } as Parameters<Object3dAPI['addChild']>[0]));
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    addChildren(children: Node3dChild[]): Object3dRuntime;
    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * @param options Append several children to a 3D object.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    addChildren(options: Object3dAddChildrenOptions): Object3dRuntime;
    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * @param options Append several children to a 3D object.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    addChildren(...args: unknown[]): Object3dRuntime {
        const options: Object3dAddChildrenOptions =
            args.length === 1 && isObject3dAddChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ children: args[0] } as Object3dAddChildrenOptions)
            : (() => {
                  throw new TypeError(`addChildren: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).addChildren({ ...options, object: this.value } as Parameters<Object3dAPI['addChildren']>[0]));
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    anchorAt(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    anchorAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    anchorAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).anchorAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    anchorXAt(time: number): number;
    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    anchorXAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    anchorXAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).anchorXAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorXAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    anchorYAt(time: number): number;
    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    anchorYAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    anchorYAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).anchorYAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorYAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    anchorZAt(time: number): number;
    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    anchorZAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    anchorZAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorZAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).anchorZAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorZAt']>[0])).value;
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    color(time: number, color: Color4 | null): void;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    color(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    color(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    color(options: Object3dColorOptions): void;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    color(...args: unknown[]): void {
        const options: Object3dColorOptions =
            args.length === 1 && isObject3dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dColorOptions)
            : (() => {
                  throw new TypeError(`color: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).color({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['color']>[0]), object: this.value } as Parameters<Object3dAPI['color']>[0]));
    }

    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    colorAt(time: number): Color4;
    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    colorAt(options: Object3dTimeOptions): Color4;
    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    colorAt(...args: unknown[]): Color4 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).colorAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    colorEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    colorEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    colorEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).colorEasingAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorEasingAt']>[0])).value;
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsb(time: number, color: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsb(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsb(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsb(options: Object3dColorOptions): void;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsb(...args: unknown[]): void {
        const options: Object3dColorOptions =
            args.length === 1 && isObject3dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dColorOptions)
            : (() => {
                  throw new TypeError(`colorHsb: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).colorHsb({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['colorHsb']>[0]), object: this.value } as Parameters<Object3dAPI['colorHsb']>[0]));
    }

    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    colorHsbAt(time: number): Color4;
    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    colorHsbAt(options: Object3dTimeOptions): Color4;
    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    colorHsbAt(...args: unknown[]): Color4 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).colorHsbAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorHsbAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    colorHsbEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    colorHsbEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    colorHsbEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).colorHsbEasingAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorHsbEasingAt']>[0])).value;
    }

    /**
     * Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Object3dConfigureOptions): Object3dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Object3dAPI['configure']>[0]));
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param fade The opacity at the start.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fade(time: number, fade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fade(startTime: number, endTime: number, startFade: number | null, endFade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fade(easing: CommandEasing, startTime: number, endTime: number, startFade: number | null, endFade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fade(options: Object3dFadeOptions): void;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fade(...args: unknown[]): void {
        const options: Object3dFadeOptions =
            args.length === 1 && isObject3dFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dFadeOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dFadeOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).fade({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['fade']>[0]), object: this.value } as Parameters<Object3dAPI['fade']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    fadeEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    fadeEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    fadeEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`fadeEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).fadeEasingAt({ ...options, object: this.value } as Parameters<Object3dAPI['fadeEasingAt']>[0])).value;
    }

    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * @param index The zero-based child index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    getChild(index: number): Node3d;
    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * @param options Look up a child of a 3D object by index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    getChild(options: Object3dGetChildOptions): Node3d;
    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * @param options Look up a child of a 3D object by index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    getChild(...args: unknown[]): Node3d {
        const options: Object3dGetChildOptions =
            args.length === 1 && isObject3dGetChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object3dGetChildOptions)
            : (() => {
                  throw new TypeError(`getChild: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).getChild({ ...options, object: this.value } as Parameters<Object3dAPI['getChild']>[0]));
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Return the 2D (3D) object's identity, hierarchy and configuration information.
     *
     * @returns Return the 2D (3D) object's identity, hierarchy and configuration information.
     */
    info(): Object3dInfo {
        return new Object3dAPI(this.configuration).info({ object: this.value } as Parameters<Object3dAPI['info']>[0]);
    }

    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    isActive(time: number): boolean;
    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    isActive(options: Object3dTimeOptions): boolean;
    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    isActive(...args: unknown[]): boolean {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).isActive({ ...options, object: this.value } as Parameters<Object3dAPI['isActive']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    opacityAt(time: number): number;
    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    opacityAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    opacityAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).opacityAt({ ...options, object: this.value } as Parameters<Object3dAPI['opacityAt']>[0])).value;
    }

    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parent(): OptionalObject3dResult;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parent(scene: Scene2d | null): OptionalObject3dResult;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param options The remaining options (`scene3d`).
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parent(scene: Scene2d | null, options?: Omit<ParentOptions, 'scene'>): OptionalObject3dResult;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parent(options: ParentOptions): OptionalObject3dResult;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parent(...args: unknown[]): OptionalObject3dResult {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).parent({ ...options, child3d: this.value } as Parameters<Object3dAPI['parent']>[0]));
    }

    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    positionAt(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    positionAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    positionAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).positionAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local X position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    positionXAt(time: number): number;
    /**
     * Sample the 3D object's local X position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    positionXAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local X position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    positionXAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionXAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).positionXAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionXAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Y position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    positionYAt(time: number): number;
    /**
     * Sample the 3D object's local Y position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    positionYAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Y position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    positionYAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionYAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).positionYAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionYAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Z position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    positionZAt(time: number): number;
    /**
     * Sample the 3D object's local Z position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    positionZAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Z position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    positionZAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionZAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).positionZAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionZAt']>[0])).value;
    }

    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * @param index The zero-based child index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    removeChild(index: number): Object3dRuntime;
    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    removeChild(options: Object3dRemoveChildOptions): Object3dRuntime;
    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    removeChild(...args: unknown[]): Object3dRuntime {
        const options: Object3dRemoveChildOptions =
            args.length === 1 && isObject3dRemoveChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object3dRemoveChildOptions)
            : (() => {
                  throw new TypeError(`removeChild: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).removeChild({ ...options, object: this.value } as Parameters<Object3dAPI['removeChild']>[0]));
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * @param indexes The zero-based child indexes.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    removeChildren(indexes: number[]): Object3dRuntime;
    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    removeChildren(options: Object3dRemoveChildrenOptions): Object3dRuntime;
    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    removeChildren(...args: unknown[]): Object3dRuntime {
        const options: Object3dRemoveChildrenOptions =
            args.length === 1 && isObject3dRemoveChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as Object3dRemoveChildrenOptions)
            : (() => {
                  throw new TypeError(`removeChildren: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).removeChildren({ ...options, object: this.value } as Parameters<Object3dAPI['removeChildren']>[0]));
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    rotationAt(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    rotationAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    rotationAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).rotationAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    rotationXAt(time: number): number;
    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    rotationXAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    rotationXAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationXAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).rotationXAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationXAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    rotationYAt(time: number): number;
    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    rotationYAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    rotationYAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationYAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).rotationYAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationYAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    rotationZAt(time: number): number;
    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    rotationZAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    rotationZAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationZAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).rotationZAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationZAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    scaleAt(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    scaleAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    scaleAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).scaleAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local X scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    scaleXAt(time: number): number;
    /**
     * Sample the 3D object's local X scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    scaleXAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local X scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    scaleXAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).scaleXAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleXAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    scaleYAt(time: number): number;
    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    scaleYAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    scaleYAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).scaleYAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleYAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    scaleZAt(time: number): number;
    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    scaleZAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    scaleZAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleZAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).scaleZAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleZAt']>[0])).value;
    }

    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    setExclude(exclude: boolean): void;
    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param options A 3D object exclusion mutation request.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    setExclude(options: Object3dExcludeOptions): void;
    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param options A 3D object exclusion mutation request.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    setExclude(...args: unknown[]): void {
        const options: Object3dExcludeOptions =
            args.length === 1 && isObject3dExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as Object3dExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).setExclude({ ...options, object: this.value } as Parameters<Object3dAPI['setExclude']>[0]));
    }

    /**
     * Return the 2D (3D) object subtree's keyframed time span.
     *
     * @returns Return the 2D (3D) object subtree's keyframed time span.
     */
    timeRange(): TimeRangeResult {
        return new Object3dAPI(this.configuration).timeRange({ object: this.value } as Parameters<Object3dAPI['timeRange']>[0]);
    }

    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    worldAnchorAt(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    worldAnchorAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    worldAnchorAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldAnchorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).worldAnchorAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldAnchorAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    worldColorAt(time: number): Color4;
    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    worldColorAt(options: Object3dTimeOptions): Color4;
    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    worldColorAt(...args: unknown[]): Color4 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).worldColorAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    worldOpacityAt(time: number): number;
    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    worldOpacityAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    worldOpacityAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).worldOpacityAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    worldPositionAt(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    worldPositionAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    worldPositionAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).worldPositionAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    worldRotationAt(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    worldRotationAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    worldRotationAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).worldRotationAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    worldScaleAt(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    worldScaleAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    worldScaleAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Object3dAPI(this.configuration).worldScaleAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldScaleAt']>[0])).value;
    }
}
