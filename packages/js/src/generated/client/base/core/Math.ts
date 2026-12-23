import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { MathAPI } from '../../../api/core/MathAPI';
import type { MathAbsOptions, MathAcosOptions, MathAsinOptions, MathAtan2Options, MathAtanOptions, MathCeilOptions, MathClamp01Options, MathClampOptions, MathCosOptions, MathDegreesOptions, MathExpOptions, MathFloorOptions, MathHypotOptions, MathLerpOptions, MathLog10Options, MathLog2Options, MathLogOptions, MathMapRangeOptions, MathMaxOptions, MathMinOptions, MathPowOptions, MathRadiansOptions, MathRoundOptions, MathRoundToOptions, MathSignOptions, MathSinOptions, MathSmoothstepOptions, MathSqrtOptions, MathTanOptions, MathTruncOptions } from '../../options';
import { isMathAbsOptions, isMathAcosOptions, isMathAsinOptions, isMathAtan2Options, isMathAtanOptions, isMathCeilOptions, isMathClamp01Options, isMathClampOptions, isMathCosOptions, isMathDegreesOptions, isMathExpOptions, isMathFloorOptions, isMathHypotOptions, isMathLerpOptions, isMathLog10Options, isMathLog2Options, isMathLogOptions, isMathMapRangeOptions, isMathMaxOptions, isMathMinOptions, isMathPowOptions, isMathRadiansOptions, isMathRoundOptions, isMathRoundToOptions, isMathSignOptions, isMathSinOptions, isMathSmoothstepOptions, isMathSqrtOptions, isMathTanOptions, isMathTruncOptions } from '../../options';

/**
 * The stateless osbClient `Math` base client.
 */
export abstract class Math {
    /** The stateless native bridge configuration resolved by the `Math` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Math` must be bound to a stateless native bridge.');
    }

    /** The generated `Math` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Math` must be bound to a stateless native bridge.');
    }

    /**
     * The multiplier converting degrees to radians (PI / 180).
     */
    static readonly DEGREES_TO_RADIANS: number = 0.017453292519943295;

    /**
     * Euler's number, the base of the natural logarithm.
     */
    static readonly E: number = 2.718281828459045;

    /**
     * The ratio of a circle's circumference to its diameter.
     */
    static readonly PI: number = 3.141592653589793;

    /**
     * A right angle in radians (PI / 2).
     */
    static readonly PI_OVER_2: number = 1.5707963267948966;

    /**
     * The multiplier converting radians to degrees (180 / PI).
     */
    static readonly RADIANS_TO_DEGREES: number = 57.29577951308232;

    /**
     * A full turn in radians (2 * PI).
     */
    static readonly TWO_PI: number = 6.283185307179586;

    /**
     * Return the absolute value.
     *
     * @param value The scalar operand.
     *
     * @returns Return the absolute value.
     */
    static abs(value: number): number;
    /**
     * Return the absolute value.
     *
     * @param options Return the absolute value.
     *
     * @returns Return the absolute value.
     */
    static abs(options: MathAbsOptions): number;
    /**
     * Return the absolute value.
     *
     * @param options Return the absolute value.
     *
     * @returns Return the absolute value.
     */
    static abs(...args: unknown[]): number {
        const options: MathAbsOptions =
            args.length === 1 && isMathAbsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAbsOptions)
            : (() => {
                  throw new TypeError(`abs: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).abs(options)).value;
    }

    /**
     * Return the arccosine in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arccosine in radians.
     */
    static acos(value: number): number;
    /**
     * Return the arccosine in radians.
     *
     * @param options Return the arccosine in radians.
     *
     * @returns Return the arccosine in radians.
     */
    static acos(options: MathAcosOptions): number;
    /**
     * Return the arccosine in radians.
     *
     * @param options Return the arccosine in radians.
     *
     * @returns Return the arccosine in radians.
     */
    static acos(...args: unknown[]): number {
        const options: MathAcosOptions =
            args.length === 1 && isMathAcosOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAcosOptions)
            : (() => {
                  throw new TypeError(`acos: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).acos(options)).value;
    }

    /**
     * Return the arcsine in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arcsine in radians.
     */
    static asin(value: number): number;
    /**
     * Return the arcsine in radians.
     *
     * @param options Return the arcsine in radians.
     *
     * @returns Return the arcsine in radians.
     */
    static asin(options: MathAsinOptions): number;
    /**
     * Return the arcsine in radians.
     *
     * @param options Return the arcsine in radians.
     *
     * @returns Return the arcsine in radians.
     */
    static asin(...args: unknown[]): number {
        const options: MathAsinOptions =
            args.length === 1 && isMathAsinOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAsinOptions)
            : (() => {
                  throw new TypeError(`asin: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).asin(options)).value;
    }

    /**
     * Return the arctangent in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arctangent in radians.
     */
    static atan(value: number): number;
    /**
     * Return the arctangent in radians.
     *
     * @param options Return the arctangent in radians.
     *
     * @returns Return the arctangent in radians.
     */
    static atan(options: MathAtanOptions): number;
    /**
     * Return the arctangent in radians.
     *
     * @param options Return the arctangent in radians.
     *
     * @returns Return the arctangent in radians.
     */
    static atan(...args: unknown[]): number {
        const options: MathAtanOptions =
            args.length === 1 && isMathAtanOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAtanOptions)
            : (() => {
                  throw new TypeError(`atan: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).atan(options)).value;
    }

    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param y The numerator (Y coordinate).
     * @param x The denominator (X coordinate).
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static atan2(y: number, x: number): number;
    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param options Return the four-quadrant arctangent of `y / x`.
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static atan2(options: MathAtan2Options): number;
    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param options Return the four-quadrant arctangent of `y / x`.
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static atan2(...args: unknown[]): number {
        const options: MathAtan2Options =
            args.length === 1 && isMathAtan2Options(args[0])
            ? args[0]
            : args.length === 2
            ? ({ y: args[0], x: args[1] } as MathAtan2Options)
            : (() => {
                  throw new TypeError(`atan2: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).atan2(options)).value;
    }

    /**
     * Round up to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @returns Round up to the nearest integer.
     */
    static ceil(value: number): number;
    /**
     * Round up to the nearest integer.
     *
     * @param options Round up to the nearest integer.
     *
     * @returns Round up to the nearest integer.
     */
    static ceil(options: MathCeilOptions): number;
    /**
     * Round up to the nearest integer.
     *
     * @param options Round up to the nearest integer.
     *
     * @returns Round up to the nearest integer.
     */
    static ceil(...args: unknown[]): number {
        const options: MathCeilOptions =
            args.length === 1 && isMathCeilOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathCeilOptions)
            : (() => {
                  throw new TypeError(`ceil: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).ceil(options)).value;
    }

    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param value The value to clamp.
     * @param min The lower bound.
     * @param max The upper bound.
     *
     * @returns Clamp a value to the inclusive range `min..=max`.
     */
    static clamp(value: number, min: number, max: number): number;
    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param options Clamp a value to the inclusive range `min..=max`.
     *
     * @returns Clamp a value to the inclusive range `min..=max`.
     */
    static clamp(options: MathClampOptions): number;
    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param options Clamp a value to the inclusive range `min..=max`.
     *
     * @returns Clamp a value to the inclusive range `min..=max`.
     */
    static clamp(...args: unknown[]): number {
        const options: MathClampOptions =
            args.length === 1 && isMathClampOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ value: args[0], min: args[1], max: args[2] } as MathClampOptions)
            : (() => {
                  throw new TypeError(`clamp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).clamp(options)).value;
    }

    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param value The value to clamp.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static clamp01(value: number): number;
    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param options Clamp a value to the interval `0.0..=1.0`.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static clamp01(options: MathClamp01Options): number;
    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param options Clamp a value to the interval `0.0..=1.0`.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static clamp01(...args: unknown[]): number {
        const options: MathClamp01Options =
            args.length === 1 && isMathClamp01Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathClamp01Options)
            : (() => {
                  throw new TypeError(`clamp01: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).clamp01(options)).value;
    }

    /**
     * Return the cosine of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static cos(value: number): number;
    /**
     * Return the cosine of an angle in radians.
     *
     * @param options Return the cosine of an angle in radians.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static cos(options: MathCosOptions): number;
    /**
     * Return the cosine of an angle in radians.
     *
     * @param options Return the cosine of an angle in radians.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static cos(...args: unknown[]): number {
        const options: MathCosOptions =
            args.length === 1 && isMathCosOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathCosOptions)
            : (() => {
                  throw new TypeError(`cos: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).cos(options)).value;
    }

    /**
     * Convert radians to degrees.
     *
     * @param radians The angle in radians.
     *
     * @returns Convert radians to degrees.
     */
    static degrees(radians: number): number;
    /**
     * Convert radians to degrees.
     *
     * @param options Convert radians to degrees.
     *
     * @returns Convert radians to degrees.
     */
    static degrees(options: MathDegreesOptions): number;
    /**
     * Convert radians to degrees.
     *
     * @param options Convert radians to degrees.
     *
     * @returns Convert radians to degrees.
     */
    static degrees(...args: unknown[]): number {
        const options: MathDegreesOptions =
            args.length === 1 && isMathDegreesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ radians: args[0] } as MathDegreesOptions)
            : (() => {
                  throw new TypeError(`degrees: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).degrees(options)).value;
    }

    /**
     * Return `e` raised to the value.
     *
     * @param value The scalar operand.
     *
     * @returns Return `e` raised to the value.
     */
    static exp(value: number): number;
    /**
     * Return `e` raised to the value.
     *
     * @param options Return `e` raised to the value.
     *
     * @returns Return `e` raised to the value.
     */
    static exp(options: MathExpOptions): number;
    /**
     * Return `e` raised to the value.
     *
     * @param options Return `e` raised to the value.
     *
     * @returns Return `e` raised to the value.
     */
    static exp(...args: unknown[]): number {
        const options: MathExpOptions =
            args.length === 1 && isMathExpOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathExpOptions)
            : (() => {
                  throw new TypeError(`exp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).exp(options)).value;
    }

    /**
     * Round down to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @returns Round down to the nearest integer.
     */
    static floor(value: number): number;
    /**
     * Round down to the nearest integer.
     *
     * @param options Round down to the nearest integer.
     *
     * @returns Round down to the nearest integer.
     */
    static floor(options: MathFloorOptions): number;
    /**
     * Round down to the nearest integer.
     *
     * @param options Round down to the nearest integer.
     *
     * @returns Round down to the nearest integer.
     */
    static floor(...args: unknown[]): number {
        const options: MathFloorOptions =
            args.length === 1 && isMathFloorOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathFloorOptions)
            : (() => {
                  throw new TypeError(`floor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).floor(options)).value;
    }

    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param a The first leg.
     * @param b The second leg.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static hypot(a: number, b: number): number;
    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param options Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static hypot(options: MathHypotOptions): number;
    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param options Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static hypot(...args: unknown[]): number {
        const options: MathHypotOptions =
            args.length === 1 && isMathHypotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathHypotOptions)
            : (() => {
                  throw new TypeError(`hypot: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).hypot(options)).value;
    }

    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param a The value at `t = 0`.
     * @param b The value at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two scalars by `t`.
     */
    static lerp(a: number, b: number, t: number): number;
    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param options Linearly interpolate between two scalars by `t`.
     *
     * @returns Linearly interpolate between two scalars by `t`.
     */
    static lerp(options: MathLerpOptions): number;
    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param options Linearly interpolate between two scalars by `t`.
     *
     * @returns Linearly interpolate between two scalars by `t`.
     */
    static lerp(...args: unknown[]): number {
        const options: MathLerpOptions =
            args.length === 1 && isMathLerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as MathLerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).lerp(options)).value;
    }

    /**
     * Return the natural logarithm.
     *
     * @param value The scalar operand.
     *
     * @returns Return the natural logarithm.
     */
    static log(value: number): number;
    /**
     * Return the natural logarithm.
     *
     * @param options Return the natural logarithm.
     *
     * @returns Return the natural logarithm.
     */
    static log(options: MathLogOptions): number;
    /**
     * Return the natural logarithm.
     *
     * @param options Return the natural logarithm.
     *
     * @returns Return the natural logarithm.
     */
    static log(...args: unknown[]): number {
        const options: MathLogOptions =
            args.length === 1 && isMathLogOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLogOptions)
            : (() => {
                  throw new TypeError(`log: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).log(options)).value;
    }

    /**
     * Return the base-10 logarithm.
     *
     * @param value The scalar operand.
     *
     * @returns Return the base-10 logarithm.
     */
    static log10(value: number): number;
    /**
     * Return the base-10 logarithm.
     *
     * @param options Return the base-10 logarithm.
     *
     * @returns Return the base-10 logarithm.
     */
    static log10(options: MathLog10Options): number;
    /**
     * Return the base-10 logarithm.
     *
     * @param options Return the base-10 logarithm.
     *
     * @returns Return the base-10 logarithm.
     */
    static log10(...args: unknown[]): number {
        const options: MathLog10Options =
            args.length === 1 && isMathLog10Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLog10Options)
            : (() => {
                  throw new TypeError(`log10: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).log10(options)).value;
    }

    /**
     * Return the base-2 logarithm.
     *
     * @param value The scalar operand.
     *
     * @returns Return the base-2 logarithm.
     */
    static log2(value: number): number;
    /**
     * Return the base-2 logarithm.
     *
     * @param options Return the base-2 logarithm.
     *
     * @returns Return the base-2 logarithm.
     */
    static log2(options: MathLog2Options): number;
    /**
     * Return the base-2 logarithm.
     *
     * @param options Return the base-2 logarithm.
     *
     * @returns Return the base-2 logarithm.
     */
    static log2(...args: unknown[]): number {
        const options: MathLog2Options =
            args.length === 1 && isMathLog2Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLog2Options)
            : (() => {
                  throw new TypeError(`log2: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).log2(options)).value;
    }

    /**
     * Remap a value from one range to another.
     *
     * @param value The value to remap.
     * @param inMin The input range start.
     * @param inMax The input range end.
     * @param outMin The output value at `inMin`.
     * @param outMax The output value at `inMax`.
     *
     * @returns Remap a value from one range to another.
     */
    static mapRange(value: number, inMin: number, inMax: number, outMin: number, outMax: number): number;
    /**
     * Remap a value from one range to another.
     *
     * @param options Remap a value from one range to another.
     *
     * @returns Remap a value from one range to another.
     */
    static mapRange(options: MathMapRangeOptions): number;
    /**
     * Remap a value from one range to another.
     *
     * @param options Remap a value from one range to another.
     *
     * @returns Remap a value from one range to another.
     */
    static mapRange(...args: unknown[]): number {
        const options: MathMapRangeOptions =
            args.length === 1 && isMathMapRangeOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ value: args[0], inMin: args[1], inMax: args[2], outMin: args[3], outMax: args[4] } as MathMapRangeOptions)
            : (() => {
                  throw new TypeError(`mapRange: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).mapRange(options)).value;
    }

    /**
     * Return the larger of two scalars.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @returns Return the larger of two scalars.
     */
    static max(a: number, b: number): number;
    /**
     * Return the larger of two scalars.
     *
     * @param options Return the larger of two scalars.
     *
     * @returns Return the larger of two scalars.
     */
    static max(options: MathMaxOptions): number;
    /**
     * Return the larger of two scalars.
     *
     * @param options Return the larger of two scalars.
     *
     * @returns Return the larger of two scalars.
     */
    static max(...args: unknown[]): number {
        const options: MathMaxOptions =
            args.length === 1 && isMathMaxOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathMaxOptions)
            : (() => {
                  throw new TypeError(`max: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).max(options)).value;
    }

    /**
     * Return the smaller of two scalars.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @returns Return the smaller of two scalars.
     */
    static min(a: number, b: number): number;
    /**
     * Return the smaller of two scalars.
     *
     * @param options Return the smaller of two scalars.
     *
     * @returns Return the smaller of two scalars.
     */
    static min(options: MathMinOptions): number;
    /**
     * Return the smaller of two scalars.
     *
     * @param options Return the smaller of two scalars.
     *
     * @returns Return the smaller of two scalars.
     */
    static min(...args: unknown[]): number {
        const options: MathMinOptions =
            args.length === 1 && isMathMinOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathMinOptions)
            : (() => {
                  throw new TypeError(`min: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).min(options)).value;
    }

    /**
     * Raise `a` to the power `b`.
     *
     * @param a The base.
     * @param b The exponent.
     *
     * @returns Raise `a` to the power `b`.
     */
    static pow(a: number, b: number): number;
    /**
     * Raise `a` to the power `b`.
     *
     * @param options Raise `a` to the power `b`.
     *
     * @returns Raise `a` to the power `b`.
     */
    static pow(options: MathPowOptions): number;
    /**
     * Raise `a` to the power `b`.
     *
     * @param options Raise `a` to the power `b`.
     *
     * @returns Raise `a` to the power `b`.
     */
    static pow(...args: unknown[]): number {
        const options: MathPowOptions =
            args.length === 1 && isMathPowOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathPowOptions)
            : (() => {
                  throw new TypeError(`pow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).pow(options)).value;
    }

    /**
     * Convert degrees to radians.
     *
     * @param degrees The angle in degrees.
     *
     * @returns Convert degrees to radians.
     */
    static radians(degrees: number): number;
    /**
     * Convert degrees to radians.
     *
     * @param options Convert degrees to radians.
     *
     * @returns Convert degrees to radians.
     */
    static radians(options: MathRadiansOptions): number;
    /**
     * Convert degrees to radians.
     *
     * @param options Convert degrees to radians.
     *
     * @returns Convert degrees to radians.
     */
    static radians(...args: unknown[]): number {
        const options: MathRadiansOptions =
            args.length === 1 && isMathRadiansOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ degrees: args[0] } as MathRadiansOptions)
            : (() => {
                  throw new TypeError(`radians: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).radians(options)).value;
    }

    /**
     * Round to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @returns Round to the nearest integer.
     */
    static round(value: number): number;
    /**
     * Round to the nearest integer.
     *
     * @param options Round to the nearest integer.
     *
     * @returns Round to the nearest integer.
     */
    static round(options: MathRoundOptions): number;
    /**
     * Round to the nearest integer.
     *
     * @param options Round to the nearest integer.
     *
     * @returns Round to the nearest integer.
     */
    static round(...args: unknown[]): number {
        const options: MathRoundOptions =
            args.length === 1 && isMathRoundOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathRoundOptions)
            : (() => {
                  throw new TypeError(`round: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).round(options)).value;
    }

    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param value The value to round.
     * @param digits The number of decimal places.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static roundTo(value: number, digits: number): number;
    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param options Round a value to the requested number of decimal digits.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static roundTo(options: MathRoundToOptions): number;
    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param options Round a value to the requested number of decimal digits.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static roundTo(...args: unknown[]): number {
        const options: MathRoundToOptions =
            args.length === 1 && isMathRoundToOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], digits: args[1] } as MathRoundToOptions)
            : (() => {
                  throw new TypeError(`roundTo: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).roundTo(options)).value;
    }

    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param value The scalar operand.
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static sign(value: number): number;
    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param options Return the sign of a value (`-1`, `0` or `1`).
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static sign(options: MathSignOptions): number;
    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param options Return the sign of a value (`-1`, `0` or `1`).
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static sign(...args: unknown[]): number {
        const options: MathSignOptions =
            args.length === 1 && isMathSignOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSignOptions)
            : (() => {
                  throw new TypeError(`sign: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).sign(options)).value;
    }

    /**
     * Return the sine of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the sine of an angle in radians.
     */
    static sin(value: number): number;
    /**
     * Return the sine of an angle in radians.
     *
     * @param options Return the sine of an angle in radians.
     *
     * @returns Return the sine of an angle in radians.
     */
    static sin(options: MathSinOptions): number;
    /**
     * Return the sine of an angle in radians.
     *
     * @param options Return the sine of an angle in radians.
     *
     * @returns Return the sine of an angle in radians.
     */
    static sin(...args: unknown[]): number {
        const options: MathSinOptions =
            args.length === 1 && isMathSinOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSinOptions)
            : (() => {
                  throw new TypeError(`sin: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).sin(options)).value;
    }

    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param edge0 The lower edge.
     * @param edge1 The upper edge.
     * @param x The sample point.
     *
     * @returns Evaluate a smooth Hermite interpolation between two edges.
     */
    static smoothstep(edge0: number, edge1: number, x: number): number;
    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param options Evaluate a smooth Hermite interpolation between two edges.
     *
     * @returns Evaluate a smooth Hermite interpolation between two edges.
     */
    static smoothstep(options: MathSmoothstepOptions): number;
    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param options Evaluate a smooth Hermite interpolation between two edges.
     *
     * @returns Evaluate a smooth Hermite interpolation between two edges.
     */
    static smoothstep(...args: unknown[]): number {
        const options: MathSmoothstepOptions =
            args.length === 1 && isMathSmoothstepOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ edge0: args[0], edge1: args[1], x: args[2] } as MathSmoothstepOptions)
            : (() => {
                  throw new TypeError(`smoothstep: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).smoothstep(options)).value;
    }

    /**
     * Return the square root.
     *
     * @param value The scalar operand.
     *
     * @returns Return the square root.
     */
    static sqrt(value: number): number;
    /**
     * Return the square root.
     *
     * @param options Return the square root.
     *
     * @returns Return the square root.
     */
    static sqrt(options: MathSqrtOptions): number;
    /**
     * Return the square root.
     *
     * @param options Return the square root.
     *
     * @returns Return the square root.
     */
    static sqrt(...args: unknown[]): number {
        const options: MathSqrtOptions =
            args.length === 1 && isMathSqrtOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSqrtOptions)
            : (() => {
                  throw new TypeError(`sqrt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).sqrt(options)).value;
    }

    /**
     * Return the tangent of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static tan(value: number): number;
    /**
     * Return the tangent of an angle in radians.
     *
     * @param options Return the tangent of an angle in radians.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static tan(options: MathTanOptions): number;
    /**
     * Return the tangent of an angle in radians.
     *
     * @param options Return the tangent of an angle in radians.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static tan(...args: unknown[]): number {
        const options: MathTanOptions =
            args.length === 1 && isMathTanOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathTanOptions)
            : (() => {
                  throw new TypeError(`tan: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).tan(options)).value;
    }

    /**
     * Truncate toward zero.
     *
     * @param value The scalar operand.
     *
     * @returns Truncate toward zero.
     */
    static trunc(value: number): number;
    /**
     * Truncate toward zero.
     *
     * @param options Truncate toward zero.
     *
     * @returns Truncate toward zero.
     */
    static trunc(options: MathTruncOptions): number;
    /**
     * Truncate toward zero.
     *
     * @param options Truncate toward zero.
     *
     * @returns Truncate toward zero.
     */
    static trunc(...args: unknown[]): number {
        const options: MathTruncOptions =
            args.length === 1 && isMathTruncOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathTruncOptions)
            : (() => {
                  throw new TypeError(`trunc: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MathAPI(this.configuration).trunc(options)).value;
    }
}
