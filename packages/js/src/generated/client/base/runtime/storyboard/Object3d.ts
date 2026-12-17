import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Object3dAPI } from '../../../../api/storyboard/Object3dAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { CubicBezierEasing } from '../../../../models/easing/CubicBezierEasing';
import type { Easing } from '../../../../models/easing/Easing';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node3dChild } from '../../../../models/storyboard/Node3dChild';
import type { Object3d as Object3dModel } from '../../../../models/storyboard/Object3d';
import type { Object3dInfo } from '../../../../models/storyboard/Object3dInfo';
import type { Object3dState } from '../../../../models/storyboard/Object3dState';
import type { OptionalObject3dResult } from '../../../../models/api/storyboard/OptionalObject3dResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { Scene2d } from '../../../../models/scene/Scene2d';
import type { Scene3d } from '../../../../models/scene/Scene3d';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Object3d as Object3dRuntime } from '../../../runtime/storyboard/Object3d';
import type { Object3dAddChildOptions, Object3dAddChildrenOptions, Object3dColorOptions, Object3dConfigureOptions, Object3dExcludeOptions, Object3dFadeOptions, Object3dRemoveChildOptions, Object3dRemoveChildrenOptions, Object3dStateOptions, Object3dTimeOptions, ParentOptions } from '../../../options';
import { isObject3dAddChildOptions, isObject3dAddChildrenOptions, isObject3dColorOptions, isObject3dConfigureOptions, isObject3dExcludeOptions, isObject3dFadeOptions, isObject3dRemoveChildOptions, isObject3dRemoveChildrenOptions, isObject3dStateOptions, isObject3dTimeOptions, isParentOptions } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(time: number): Promise<Object3dState>;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(options: Object3dStateOptions): Promise<Object3dState>;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(optionsOrTime?: Object3dStateOptions | number): Promise<Object3dState> {
        const options: Object3dStateOptions = isObject3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dStateOptions);
        return new Object3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Object3dAPI['stateAt']>[0]);
    }

    /**
     * Append a child object to a 2D (3D) parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @returns Append a child object to a 2D (3D) parent object and return the updated object.
     */
    async addChild(child: Node3dChild): Promise<Object3dRuntime>;
    /**
     * Append a child object to a 2D (3D) parent object and return the updated object.
     *
     * @param options Append a child to a 3D object.
     *
     * @returns Append a child object to a 2D (3D) parent object and return the updated object.
     */
    async addChild(options: Object3dAddChildOptions): Promise<Object3dRuntime>;
    /**
     * Append a child object to a 2D (3D) parent object and return the updated object.
     *
     * @param options Append a child to a 3D object.
     *
     * @returns Append a child object to a 2D (3D) parent object and return the updated object.
     */
    async addChild(optionsOrChild?: Object3dAddChildOptions | Node3dChild): Promise<Object3dRuntime> {
        const options: Object3dAddChildOptions = isObject3dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild } as Object3dAddChildOptions);
        const value = await new Object3dAPI(this.configuration).addChild({ ...options, object: this.value } as Parameters<Object3dAPI['addChild']>[0]);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Append several children to a 2D (3D) parent object and return the updated object.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @returns Append several children to a 2D (3D) parent object and return the updated object.
     */
    async addChildren(children: Node3dChild[]): Promise<Object3dRuntime>;
    /**
     * Append several children to a 2D (3D) parent object and return the updated object.
     *
     * @param options Append several children to a 3D object.
     *
     * @returns Append several children to a 2D (3D) parent object and return the updated object.
     */
    async addChildren(options: Object3dAddChildrenOptions): Promise<Object3dRuntime>;
    /**
     * Append several children to a 2D (3D) parent object and return the updated object.
     *
     * @param options Append several children to a 3D object.
     *
     * @returns Append several children to a 2D (3D) parent object and return the updated object.
     */
    async addChildren(optionsOrChildren?: Object3dAddChildrenOptions | Node3dChild[]): Promise<Object3dRuntime> {
        const options: Object3dAddChildrenOptions = isObject3dAddChildrenOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren } as Object3dAddChildrenOptions);
        const value = await new Object3dAPI(this.configuration).addChildren({ ...options, object: this.value } as Parameters<Object3dAPI['addChildren']>[0]);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    async anchorAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    async anchorAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    async anchorAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).anchorAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorAt']>[0])).value;
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(color: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null, startTime: number): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(options: Object3dColorOptions): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(optionsOrColor?: Object3dColorOptions | Color4 | null, cubicBezier?: CubicBezierEasing | null, easing?: Easing, end?: Color4 | null, endTime?: number, start?: Color4 | null, startTime?: number): Promise<void> {
        const options: Object3dColorOptions = isObject3dColorOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, cubicBezier: cubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Object3dColorOptions);
        await new Object3dAPI(this.configuration).color({ ...options, object: this.value } as Parameters<Object3dAPI['color']>[0]);
    }

    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    async colorAt(options: Object3dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    async colorAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Color4> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).colorAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorAt']>[0])).value;
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(color: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null, startTime: number): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(options: Object3dColorOptions): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(optionsOrColor?: Object3dColorOptions | Color4 | null, cubicBezier?: CubicBezierEasing | null, easing?: Easing, end?: Color4 | null, endTime?: number, start?: Color4 | null, startTime?: number): Promise<void> {
        const options: Object3dColorOptions = isObject3dColorOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, cubicBezier: cubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Object3dColorOptions);
        await new Object3dAPI(this.configuration).colorHsb({ ...options, object: this.value } as Parameters<Object3dAPI['colorHsb']>[0]);
    }

    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    async colorHsbAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    async colorHsbAt(options: Object3dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    async colorHsbAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Color4> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).colorHsbAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorHsbAt']>[0])).value;
    }

    /**
     * Configure the 2D (3D) object's state, flags and children and return its information.
     *
     * @returns Configure the 2D (3D) object's state, flags and children and return its information.
     */
    async configure(options: Object3dConfigureOptions): Promise<Object3dInfo> {
        return new Object3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Object3dAPI['configure']>[0]);
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(easing: Easing): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(easing: Easing, end: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(easing: Easing, end: number | null, endTime: number): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(easing: Easing, end: number | null, endTime: number, opacity: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     * @param start The opacity at the start.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(easing: Easing, end: number | null, endTime: number, opacity: number | null, start: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     * @param start The opacity at the start.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(easing: Easing, end: number | null, endTime: number, opacity: number | null, start: number | null, startTime: number): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(options: Object3dFadeOptions): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(optionsOrEasing?: Object3dFadeOptions | Easing, end?: number | null, endTime?: number, opacity?: number | null, start?: number | null, startTime?: number): Promise<void> {
        const options: Object3dFadeOptions = isObject3dFadeOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, end: end, endTime: endTime, opacity: opacity, start: start, startTime: startTime } as Object3dFadeOptions);
        await new Object3dAPI(this.configuration).fade({ ...options, object: this.value } as Parameters<Object3dAPI['fade']>[0]);
    }

    /**
     * Return the 2D (3D) object's identity, hierarchy and configuration information.
     *
     * @returns Return the 2D (3D) object's identity, hierarchy and configuration information.
     */
    async info(): Promise<Object3dInfo> {
        return new Object3dAPI(this.configuration).info({ object: this.value } as Parameters<Object3dAPI['info']>[0]);
    }

    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    async isActive(time: number): Promise<boolean>;
    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    async isActive(options: Object3dTimeOptions): Promise<boolean>;
    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    async isActive(optionsOrTime?: Object3dTimeOptions | number): Promise<boolean> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).isActive({ ...options, object: this.value } as Parameters<Object3dAPI['isActive']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    async opacityAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    async opacityAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).opacityAt({ ...options, object: this.value } as Parameters<Object3dAPI['opacityAt']>[0])).value;
    }

    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(): Promise<OptionalObject3dResult>;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(scene: Scene2d | null): Promise<OptionalObject3dResult>;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param scene3d The root 3D scene, when resolving a scene child parent.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(scene: Scene2d | null, scene3d: Scene3d | null): Promise<OptionalObject3dResult>;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(options: ParentOptions): Promise<OptionalObject3dResult>;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(optionsOrScene?: ParentOptions | Scene2d | null, scene3d?: Scene3d | null): Promise<OptionalObject3dResult> {
        const options: ParentOptions = isParentOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene, scene3d: scene3d } as ParentOptions);
        return new Object3dAPI(this.configuration).parent({ ...options, child3d: this.value } as Parameters<Object3dAPI['parent']>[0]);
    }

    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    async positionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    async positionAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    async positionAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).positionAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionAt']>[0])).value;
    }

    /**
     * Remove a child by index from a 2D (3D) parent object and return the updated object.
     *
     * @param index The zero-based child index.
     *
     * @returns Remove a child by index from a 2D (3D) parent object and return the updated object.
     */
    async removeChild(index: number): Promise<Object3dRuntime>;
    /**
     * Remove a child by index from a 2D (3D) parent object and return the updated object.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @returns Remove a child by index from a 2D (3D) parent object and return the updated object.
     */
    async removeChild(options: Object3dRemoveChildOptions): Promise<Object3dRuntime>;
    /**
     * Remove a child by index from a 2D (3D) parent object and return the updated object.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @returns Remove a child by index from a 2D (3D) parent object and return the updated object.
     */
    async removeChild(optionsOrIndex?: Object3dRemoveChildOptions | number): Promise<Object3dRuntime> {
        const options: Object3dRemoveChildOptions = isObject3dRemoveChildOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex } as Object3dRemoveChildOptions);
        const value = await new Object3dAPI(this.configuration).removeChild({ ...options, object: this.value } as Parameters<Object3dAPI['removeChild']>[0]);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Remove several children by index from a 2D (3D) parent object and return the updated object.
     *
     * @param indexes The zero-based child indexes.
     *
     * @returns Remove several children by index from a 2D (3D) parent object and return the updated object.
     */
    async removeChildren(indexes: number[]): Promise<Object3dRuntime>;
    /**
     * Remove several children by index from a 2D (3D) parent object and return the updated object.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @returns Remove several children by index from a 2D (3D) parent object and return the updated object.
     */
    async removeChildren(options: Object3dRemoveChildrenOptions): Promise<Object3dRuntime>;
    /**
     * Remove several children by index from a 2D (3D) parent object and return the updated object.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @returns Remove several children by index from a 2D (3D) parent object and return the updated object.
     */
    async removeChildren(optionsOrIndexes?: Object3dRemoveChildrenOptions | number[]): Promise<Object3dRuntime> {
        const options: Object3dRemoveChildrenOptions = isObject3dRemoveChildrenOptions(optionsOrIndexes)
            ? optionsOrIndexes
            : ({ indexes: optionsOrIndexes } as Object3dRemoveChildrenOptions);
        const value = await new Object3dAPI(this.configuration).removeChildren({ ...options, object: this.value } as Parameters<Object3dAPI['removeChildren']>[0]);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    async rotationAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    async rotationAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).rotationAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    async scaleAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    async scaleAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    async scaleAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).scaleAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleAt']>[0])).value;
    }

    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    async setExclude(exclude: boolean): Promise<void>;
    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param options A 3D object exclusion mutation request.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    async setExclude(options: Object3dExcludeOptions): Promise<void>;
    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param options A 3D object exclusion mutation request.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    async setExclude(optionsOrExclude?: Object3dExcludeOptions | boolean): Promise<void> {
        const options: Object3dExcludeOptions = isObject3dExcludeOptions(optionsOrExclude)
            ? optionsOrExclude
            : ({ exclude: optionsOrExclude } as Object3dExcludeOptions);
        await new Object3dAPI(this.configuration).setExclude({ ...options, object: this.value } as Parameters<Object3dAPI['setExclude']>[0]);
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     * @param zDepth The painter's-algorithm depth.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(options: Object3dConfigureOptions): Promise<Object3dInfo>;
    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 2D (3D) object's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object3dConfigureOptions | boolean | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dimensions?: Vector3 | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Keyframe3[], exclude?: boolean | null, faces?: MeshFace[], layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, orientation?: Vector4 | null, origin?: number | null, pivot?: Vector3 | null, points?: Keyframe3[][], position?: Vector3 | null, rotation?: Vector3 | null, rotationX?: number | null, rotationY?: number | null, rotationZ?: number | null, scale?: Vector3 | null, start?: Keyframe3[], texturePath?: string | null, thickness?: Keyframe1[], vertices?: Vector3[], zDepth?: number | null): Promise<Object3dInfo> {
        const options: Object3dConfigureOptions = isObject3dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dimensions: dimensions, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, orientation: orientation, origin: origin, pivot: pivot, points: points, position: position, rotation: rotation, rotationX: rotationX, rotationY: rotationY, rotationZ: rotationZ, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices, zDepth: zDepth } as Object3dConfigureOptions);
        return new Object3dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Object3dAPI['setInitialState']>[0]);
    }

    /**
     * Return the 2D (3D) object subtree's keyframed time span.
     *
     * @returns Return the 2D (3D) object subtree's keyframed time span.
     */
    async timeRange(): Promise<TimeRangeResult> {
        return new Object3dAPI(this.configuration).timeRange({ object: this.value } as Parameters<Object3dAPI['timeRange']>[0]);
    }

    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    async worldAnchorAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    async worldAnchorAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    async worldAnchorAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).worldAnchorAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldAnchorAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    async worldColorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    async worldColorAt(options: Object3dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    async worldColorAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Color4> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).worldColorAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    async worldOpacityAt(time: number): Promise<number>;
    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    async worldOpacityAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    async worldOpacityAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).worldOpacityAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    async worldPositionAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    async worldPositionAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).worldPositionAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    async worldRotationAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    async worldRotationAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).worldRotationAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    async worldScaleAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    async worldScaleAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    async worldScaleAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Object3dAPI(this.configuration).worldScaleAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldScaleAt']>[0])).value;
    }
}
