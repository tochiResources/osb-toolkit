import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Object2dAPI } from '../../../../api/storyboard/Object2dAPI';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../../models/color/Color4';
import type { CubicBezierEasing } from '../../../../models/easing/CubicBezierEasing';
import type { Easing } from '../../../../models/easing/Easing';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node2dChild } from '../../../../models/storyboard/Node2dChild';
import type { Object2d as Object2dModel } from '../../../../models/storyboard/Object2d';
import type { Object2dInfo } from '../../../../models/storyboard/Object2dInfo';
import type { Object2dState } from '../../../../models/storyboard/Object2dState';
import type { OptionalObject2dResult } from '../../../../models/api/storyboard/OptionalObject2dResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Scene2d } from '../../../../models/scene/Scene2d';
import type { Scene3d } from '../../../../models/scene/Scene3d';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Object2d as Object2dRuntime } from '../../../runtime/storyboard/Object2d';
import type { Object2dAddChildOptions, Object2dAddChildrenOptions, Object2dColorOptions, Object2dConfigureOptions, Object2dExcludeOptions, Object2dFadeOptions, Object2dRemoveChildOptions, Object2dRemoveChildrenOptions, Object2dStateOptions, Object2dTimeOptions, ParentOptions } from '../../../options';
import { isObject2dAddChildOptions, isObject2dAddChildrenOptions, isObject2dColorOptions, isObject2dConfigureOptions, isObject2dExcludeOptions, isObject2dFadeOptions, isObject2dRemoveChildOptions, isObject2dRemoveChildrenOptions, isObject2dStateOptions, isObject2dTimeOptions, isParentOptions } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(time: number): Promise<Object2dState>;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(options: Object2dStateOptions): Promise<Object2dState>;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(optionsOrTime?: Object2dStateOptions | number): Promise<Object2dState> {
        const options: Object2dStateOptions = isObject2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dStateOptions);
        return new Object2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Object2dAPI['stateAt']>[0]);
    }

    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    async addChild(child: Node2dChild): Promise<Object2dRuntime>;
    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param options Append a child to a 2D object.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    async addChild(options: Object2dAddChildOptions): Promise<Object2dRuntime>;
    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param options Append a child to a 2D object.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    async addChild(optionsOrChild?: Object2dAddChildOptions | Node2dChild): Promise<Object2dRuntime> {
        const options: Object2dAddChildOptions = isObject2dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild } as Object2dAddChildOptions);
        const value = await new Object2dAPI(this.configuration).addChild({ ...options, object: this.value } as Parameters<Object2dAPI['addChild']>[0]);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    async addChildren(children: Node2dChild[]): Promise<Object2dRuntime>;
    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param options Append several children to a 2D object.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    async addChildren(options: Object2dAddChildrenOptions): Promise<Object2dRuntime>;
    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param options Append several children to a 2D object.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    async addChildren(optionsOrChildren?: Object2dAddChildrenOptions | Node2dChild[]): Promise<Object2dRuntime> {
        const options: Object2dAddChildrenOptions = isObject2dAddChildrenOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren } as Object2dAddChildrenOptions);
        const value = await new Object2dAPI(this.configuration).addChildren({ ...options, object: this.value } as Parameters<Object2dAPI['addChildren']>[0]);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    async anchorAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    async anchorAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    async anchorAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Vector2> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).anchorAt({ ...options, object: this.value } as Parameters<Object2dAPI['anchorAt']>[0])).value;
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(color: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null, startTime: number): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(options: Object2dColorOptions): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(optionsOrColor?: Object2dColorOptions | Color4 | null, cubicBezier?: CubicBezierEasing | null, easing?: Easing, end?: Color4 | null, endTime?: number, start?: Color4 | null, startTime?: number): Promise<void> {
        const options: Object2dColorOptions = isObject2dColorOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, cubicBezier: cubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Object2dColorOptions);
        await new Object2dAPI(this.configuration).color({ ...options, object: this.value } as Parameters<Object2dAPI['color']>[0]);
    }

    /**
     * Sample the 2D object's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D object's color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color at a time.
     */
    async colorAt(options: Object2dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D object's color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color at a time.
     */
    async colorAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Color4> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).colorAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorAt']>[0])).value;
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(color: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null, startTime: number): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(options: Object2dColorOptions): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(optionsOrColor?: Object2dColorOptions | Color4 | null, cubicBezier?: CubicBezierEasing | null, easing?: Easing, end?: Color4 | null, endTime?: number, start?: Color4 | null, startTime?: number): Promise<void> {
        const options: Object2dColorOptions = isObject2dColorOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, cubicBezier: cubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Object2dColorOptions);
        await new Object2dAPI(this.configuration).colorHsb({ ...options, object: this.value } as Parameters<Object2dAPI['colorHsb']>[0]);
    }

    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    async colorHsbAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    async colorHsbAt(options: Object2dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    async colorHsbAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Color4> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).colorHsbAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorHsbAt']>[0])).value;
    }

    /**
     * Configure the 2D object's state, flags and children and return its information.
     *
     * @returns Configure the 2D object's state, flags and children and return its information.
     */
    async configure(options: Object2dConfigureOptions): Promise<Object2dInfo> {
        return new Object2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Object2dAPI['configure']>[0]);
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(easing: Easing): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(easing: Easing, end: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(easing: Easing, end: number | null, endTime: number): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(easing: Easing, end: number | null, endTime: number, opacity: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     * @param start The opacity at the start.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(easing: Easing, end: number | null, endTime: number, opacity: number | null, start: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     * @param start The opacity at the start.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(easing: Easing, end: number | null, endTime: number, opacity: number | null, start: number | null, startTime: number): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param options A 2D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(options: Object2dFadeOptions): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param options A 2D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(optionsOrEasing?: Object2dFadeOptions | Easing, end?: number | null, endTime?: number, opacity?: number | null, start?: number | null, startTime?: number): Promise<void> {
        const options: Object2dFadeOptions = isObject2dFadeOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, end: end, endTime: endTime, opacity: opacity, start: start, startTime: startTime } as Object2dFadeOptions);
        await new Object2dAPI(this.configuration).fade({ ...options, object: this.value } as Parameters<Object2dAPI['fade']>[0]);
    }

    /**
     * Return the 2D object's identity, hierarchy and configuration information.
     *
     * @returns Return the 2D object's identity, hierarchy and configuration information.
     */
    async info(): Promise<Object2dInfo> {
        return new Object2dAPI(this.configuration).info({ object: this.value } as Parameters<Object2dAPI['info']>[0]);
    }

    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    async isActive(time: number): Promise<boolean>;
    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    async isActive(options: Object2dTimeOptions): Promise<boolean>;
    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    async isActive(optionsOrTime?: Object2dTimeOptions | number): Promise<boolean> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).isActive({ ...options, object: this.value } as Parameters<Object2dAPI['isActive']>[0])).value;
    }

    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    async opacityAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    async opacityAt(optionsOrTime?: Object2dTimeOptions | number): Promise<number> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).opacityAt({ ...options, object: this.value } as Parameters<Object2dAPI['opacityAt']>[0])).value;
    }

    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(): Promise<OptionalObject2dResult>;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(scene: Scene2d | null): Promise<OptionalObject2dResult>;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param scene3d The root 3D scene, when resolving a scene child parent.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(scene: Scene2d | null, scene3d: Scene3d | null): Promise<OptionalObject2dResult>;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(options: ParentOptions): Promise<OptionalObject2dResult>;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(optionsOrScene?: ParentOptions | Scene2d | null, scene3d?: Scene3d | null): Promise<OptionalObject2dResult> {
        const options: ParentOptions = isParentOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene, scene3d: scene3d } as ParentOptions);
        return new Object2dAPI(this.configuration).parent({ ...options, child: this.value } as Parameters<Object2dAPI['parent']>[0]);
    }

    /**
     * Sample the 2D object's local position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    async positionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's local position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    async positionAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's local position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    async positionAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Vector2> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).positionAt({ ...options, object: this.value } as Parameters<Object2dAPI['positionAt']>[0])).value;
    }

    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param index The zero-based child index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    async removeChild(index: number): Promise<Object2dRuntime>;
    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    async removeChild(options: Object2dRemoveChildOptions): Promise<Object2dRuntime>;
    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    async removeChild(optionsOrIndex?: Object2dRemoveChildOptions | number): Promise<Object2dRuntime> {
        const options: Object2dRemoveChildOptions = isObject2dRemoveChildOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex } as Object2dRemoveChildOptions);
        const value = await new Object2dAPI(this.configuration).removeChild({ ...options, object: this.value } as Parameters<Object2dAPI['removeChild']>[0]);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param indexes The zero-based child indexes.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    async removeChildren(indexes: number[]): Promise<Object2dRuntime>;
    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    async removeChildren(options: Object2dRemoveChildrenOptions): Promise<Object2dRuntime>;
    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    async removeChildren(optionsOrIndexes?: Object2dRemoveChildrenOptions | number[]): Promise<Object2dRuntime> {
        const options: Object2dRemoveChildrenOptions = isObject2dRemoveChildrenOptions(optionsOrIndexes)
            ? optionsOrIndexes
            : ({ indexes: optionsOrIndexes } as Object2dRemoveChildrenOptions);
        const value = await new Object2dAPI(this.configuration).removeChildren({ ...options, object: this.value } as Parameters<Object2dAPI['removeChildren']>[0]);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    async rotationAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    async rotationAt(optionsOrTime?: Object2dTimeOptions | number): Promise<number> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).rotationAt({ ...options, object: this.value } as Parameters<Object2dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    async scaleAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    async scaleAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    async scaleAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Vector2> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).scaleAt({ ...options, object: this.value } as Parameters<Object2dAPI['scaleAt']>[0])).value;
    }

    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    async setExclude(exclude: boolean): Promise<void>;
    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param options A 2D object exclusion mutation request.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    async setExclude(options: Object2dExcludeOptions): Promise<void>;
    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param options A 2D object exclusion mutation request.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    async setExclude(optionsOrExclude?: Object2dExcludeOptions | boolean): Promise<void> {
        const options: Object2dExcludeOptions = isObject2dExcludeOptions(optionsOrExclude)
            ? optionsOrExclude
            : ({ exclude: optionsOrExclude } as Object2dExcludeOptions);
        await new Object2dAPI(this.configuration).setExclude({ ...options, object: this.value } as Parameters<Object2dAPI['setExclude']>[0]);
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(options: Object2dConfigureOptions): Promise<Object2dInfo>;
    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2D object's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object2dConfigureOptions | boolean | null, anchor?: Vector2 | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Channel2d | null, exclude?: boolean | null, faces?: MeshFace[], flipH?: boolean | null, flipV?: boolean | null, layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, points?: Channel2d[], position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, start?: Channel2d | null, texturePath?: string | null, thickness?: Channel2d | null, vertices?: Vector2[]): Promise<Object2dInfo> {
        const options: Object2dConfigureOptions = isObject2dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, anchor: anchor, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, flipH: flipH, flipV: flipV, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, origin: origin, points: points, position: position, rotation: rotation, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices } as Object2dConfigureOptions);
        return new Object2dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Object2dAPI['setInitialState']>[0]);
    }

    /**
     * Return the 2D object subtree's keyframed time span.
     *
     * @returns Return the 2D object subtree's keyframed time span.
     */
    async timeRange(): Promise<TimeRangeResult> {
        return new Object2dAPI(this.configuration).timeRange({ object: this.value } as Parameters<Object2dAPI['timeRange']>[0]);
    }

    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    async worldAnchorAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    async worldAnchorAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    async worldAnchorAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Vector2> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).worldAnchorAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldAnchorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    async worldColorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D object's world color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    async worldColorAt(options: Object2dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D object's world color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    async worldColorAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Color4> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).worldColorAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    async worldOpacityAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    async worldOpacityAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    async worldOpacityAt(optionsOrTime?: Object2dTimeOptions | number): Promise<number> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).worldOpacityAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's world position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    async worldPositionAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's world position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    async worldPositionAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Vector2> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).worldPositionAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    async worldRotationAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    async worldRotationAt(optionsOrTime?: Object2dTimeOptions | number): Promise<number> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).worldRotationAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    async worldScaleAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    async worldScaleAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    async worldScaleAt(optionsOrTime?: Object2dTimeOptions | number): Promise<Vector2> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Object2dAPI(this.configuration).worldScaleAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldScaleAt']>[0])).value;
    }
}
