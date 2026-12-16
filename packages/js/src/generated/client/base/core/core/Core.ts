import type { Configuration } from '../../../../runtime';
import { CoreAPI } from '../../../../api/core/CoreAPI';
import type { CubicBezierEasing } from '../../../../models/easing/CubicBezierEasing';
import type { Easing } from '../../../../models/easing/Easing';
import type { MathResult } from '../../../../models/api/core/MathResult';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { ApplyEasingOptions, EasingValueOptions, GetOriginVectorOptions, InScreenBoundsOptions, MathOptions } from '../../../options';
import { isApplyEasingOptions, isEasingValueOptions, isGetOriginVectorOptions, isInScreenBoundsOptions, isMathOptions } from '../../../options';

/**
 * The stateless osbClient `Core` base client.
 */
export abstract class Core {
    /** The stateless native bridge configuration resolved by the `Core` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Core` must be bound to a stateless native bridge.');
    }

    /** The generated `Core` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Core` must be bound to a stateless native bridge.');
    }

    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param easing The easing function.
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t`
     */
    static async applyEasing(easing: Easing, t: number): Promise<number>;
    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param options An easing evaluation request.
     *
     * @returns The eased value at `t`
     */
    static async applyEasing(options: ApplyEasingOptions): Promise<number>;
    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param options An easing evaluation request.
     *
     * @returns The eased value at `t`
     */
    static async applyEasing(optionsOrEasing?: ApplyEasingOptions | Easing, t?: number): Promise<number> {
        const options: ApplyEasingOptions = isApplyEasingOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, t: t } as ApplyEasingOptions);
        return (await new CoreAPI(this.configuration).applyEasing(options)).value;
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(t: number): Promise<number>;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing A named easing (used when `cubicBezier` is absent).
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(t: number, easing: Easing | null): Promise<number>;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing A named easing (used when `cubicBezier` is absent).
     * @param cubicBezier A CSS-style cubic-bezier easing.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(t: number, easing: Easing | null, cubicBezier: CubicBezierEasing | null): Promise<number>;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(options: EasingValueOptions): Promise<number>;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(optionsOrT?: EasingValueOptions | number, easing?: Easing | null, cubicBezier?: CubicBezierEasing | null): Promise<number> {
        const options: EasingValueOptions = isEasingValueOptions(optionsOrT)
            ? optionsOrT
            : ({ t: optionsOrT, easing: easing, cubicBezier: cubicBezier } as EasingValueOptions);
        return (await new CoreAPI(this.configuration).easingValue(options)).value;
    }

    /**
     * Return the anchor offset vector for an osu! origin at the given image size.
     *
     * @param origin The sprite anchor origin.
     * @param width The sprite width.
     * @param height The sprite height.
     *
     * @returns The anchor offset for the origin
     */
    static async getOriginVector(origin: OsbOrigin, width: number, height: number): Promise<Vector2>;
    /**
     * Return the anchor offset vector for an osu! origin at the given image size.
     *
     * @param options The anchor offset for an origin.
     *
     * @returns The anchor offset for the origin
     */
    static async getOriginVector(options: GetOriginVectorOptions): Promise<Vector2>;
    /**
     * Return the anchor offset vector for an osu! origin at the given image size.
     *
     * @param options The anchor offset for an origin.
     *
     * @returns The anchor offset for the origin
     */
    static async getOriginVector(optionsOrOrigin?: GetOriginVectorOptions | OsbOrigin, width?: number, height?: number): Promise<Vector2> {
        const options: GetOriginVectorOptions = isGetOriginVectorOptions(optionsOrOrigin)
            ? optionsOrOrigin
            : ({ origin: optionsOrOrigin, width: width, height: height } as GetOriginVectorOptions);
        return new CoreAPI(this.configuration).getOriginVector(options);
    }

    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param position The sprite centre position.
     * @param size The sprite size.
     * @param rotation The rotation in radians.
     * @param origin The anchor offset (from `GetOriginVector`).
     *
     * @returns Whether the sprite's bounds intersect the screen
     */
    static async inScreenBounds(position: Vector2, size: Vector2, rotation: number, origin: Vector2): Promise<boolean>;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
     *
     * @returns Whether the sprite's bounds intersect the screen
     */
    static async inScreenBounds(options: InScreenBoundsOptions): Promise<boolean>;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
     *
     * @returns Whether the sprite's bounds intersect the screen
     */
    static async inScreenBounds(optionsOrPosition?: InScreenBoundsOptions | Vector2, size?: Vector2, rotation?: number, origin?: Vector2): Promise<boolean> {
        const options: InScreenBoundsOptions = isInScreenBoundsOptions(optionsOrPosition)
            ? optionsOrPosition
            : ({ position: optionsOrPosition, size: size, rotation: rotation, origin: origin } as InScreenBoundsOptions);
        return (await new CoreAPI(this.configuration).inScreenBounds(options)).value;
    }

    /**
     * Evaluate a scalar or vector math operation through the stateless math surface.
     *
     * @param name The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
     *
     * @returns The stateless math result
     */
    static async math(name: string): Promise<MathResult>;
    /**
     * Evaluate a scalar or vector math operation through the stateless math surface.
     *
     * @param name The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
     * @param args The positional arguments (numbers, vectors, matrices, quaternions, ...).
     *
     * @returns The stateless math result
     */
    static async math(name: string, args: unknown[]): Promise<MathResult>;
    /**
     * Evaluate a scalar or vector math operation through the stateless math surface.
     *
     * @param options A stateless math operation: a function name plus its positional arguments.
     *
     * @returns The stateless math result
     */
    static async math(options: MathOptions): Promise<MathResult>;
    /**
     * Evaluate a scalar or vector math operation through the stateless math surface.
     *
     * @param options A stateless math operation: a function name plus its positional arguments.
     *
     * @returns The stateless math result
     */
    static async math(optionsOrName?: MathOptions | string, args?: unknown[]): Promise<MathResult> {
        const options: MathOptions = isMathOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, args: args } as MathOptions);
        return new CoreAPI(this.configuration).math(options);
    }

    /**
     * Return the native osbTK engine version string.
     *
     * @returns The runtime version
     */
    static async version(): Promise<string> {
        return (await new CoreAPI(this.configuration).version()).version;
    }
}
