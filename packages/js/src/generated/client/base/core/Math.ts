import type { Configuration } from '../../../runtime';
import { MathAPI } from '../../../api/core/MathAPI';
import { syncBridgeCall } from '../../../bridge';
import { MathAbsRequestToJSON } from '../../../models/api/core/MathAbsRequest';
import { MathAcosRequestToJSON } from '../../../models/api/core/MathAcosRequest';
import { MathAsinRequestToJSON } from '../../../models/api/core/MathAsinRequest';
import { MathAtan2RequestToJSON } from '../../../models/api/core/MathAtan2Request';
import { MathAtanRequestToJSON } from '../../../models/api/core/MathAtanRequest';
import { MathCeilRequestToJSON } from '../../../models/api/core/MathCeilRequest';
import { MathClamp01RequestToJSON } from '../../../models/api/core/MathClamp01Request';
import { MathClampRequestToJSON } from '../../../models/api/core/MathClampRequest';
import { MathCosRequestToJSON } from '../../../models/api/core/MathCosRequest';
import { MathDegreesRequestToJSON } from '../../../models/api/core/MathDegreesRequest';
import { MathExpRequestToJSON } from '../../../models/api/core/MathExpRequest';
import { MathFloorRequestToJSON } from '../../../models/api/core/MathFloorRequest';
import { MathHypotRequestToJSON } from '../../../models/api/core/MathHypotRequest';
import { MathLerpRequestToJSON } from '../../../models/api/core/MathLerpRequest';
import { MathLog10RequestToJSON } from '../../../models/api/core/MathLog10Request';
import { MathLog2RequestToJSON } from '../../../models/api/core/MathLog2Request';
import { MathLogRequestToJSON } from '../../../models/api/core/MathLogRequest';
import { MathMapRangeRequestToJSON } from '../../../models/api/core/MathMapRangeRequest';
import { MathMaxRequestToJSON } from '../../../models/api/core/MathMaxRequest';
import { MathMinRequestToJSON } from '../../../models/api/core/MathMinRequest';
import { MathPowRequestToJSON } from '../../../models/api/core/MathPowRequest';
import { MathRadiansRequestToJSON } from '../../../models/api/core/MathRadiansRequest';
import { MathRoundRequestToJSON } from '../../../models/api/core/MathRoundRequest';
import { MathRoundToRequestToJSON } from '../../../models/api/core/MathRoundToRequest';
import { MathSignRequestToJSON } from '../../../models/api/core/MathSignRequest';
import { MathSinRequestToJSON } from '../../../models/api/core/MathSinRequest';
import { MathSmoothstepRequestToJSON } from '../../../models/api/core/MathSmoothstepRequest';
import { MathSqrtRequestToJSON } from '../../../models/api/core/MathSqrtRequest';
import { MathTanRequestToJSON } from '../../../models/api/core/MathTanRequest';
import { MathTruncRequestToJSON } from '../../../models/api/core/MathTruncRequest';
import { ScalarResultFromJSON } from '../../../models/api/core/ScalarResult';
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
    static async abs(value: number): Promise<number>;
    /**
     * Return the absolute value.
     *
     * @param options Return the absolute value.
     *
     * @returns Return the absolute value.
     */
    static async abs(options: MathAbsOptions): Promise<number>;
    /**
     * Return the absolute value.
     *
     * @param options Return the absolute value.
     *
     * @returns Return the absolute value.
     */
    static async abs(...args: unknown[]): Promise<number> {
        const options: MathAbsOptions =
            args.length === 1 && isMathAbsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAbsOptions)
            : (() => {
                  throw new TypeError(`abs: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).abs(options)).value;
    }

    /**
     * Return the absolute value.
     *
     * Synchronous variant of `abs`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the absolute value.
     */
    static absSync(value: number): number;
    /**
     * Return the absolute value.
     *
     * Synchronous variant of `abs`.
     *
     * @param options Return the absolute value.
     *
     * @returns Return the absolute value.
     */
    static absSync(options: MathAbsOptions): number;
    /**
     * Return the absolute value.
     *
     * Synchronous variant of `abs`.
     *
     * @param options Return the absolute value.
     *
     * @returns Return the absolute value.
     */
    static absSync(...args: unknown[]): number {
        const options: MathAbsOptions =
            args.length === 1 && isMathAbsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAbsOptions)
            : (() => {
                  throw new TypeError(`abs: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.abs', MathAbsRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the arccosine in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arccosine in radians.
     */
    static async acos(value: number): Promise<number>;
    /**
     * Return the arccosine in radians.
     *
     * @param options Return the arccosine in radians.
     *
     * @returns Return the arccosine in radians.
     */
    static async acos(options: MathAcosOptions): Promise<number>;
    /**
     * Return the arccosine in radians.
     *
     * @param options Return the arccosine in radians.
     *
     * @returns Return the arccosine in radians.
     */
    static async acos(...args: unknown[]): Promise<number> {
        const options: MathAcosOptions =
            args.length === 1 && isMathAcosOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAcosOptions)
            : (() => {
                  throw new TypeError(`acos: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).acos(options)).value;
    }

    /**
     * Return the arccosine in radians.
     *
     * Synchronous variant of `acos`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arccosine in radians.
     */
    static acosSync(value: number): number;
    /**
     * Return the arccosine in radians.
     *
     * Synchronous variant of `acos`.
     *
     * @param options Return the arccosine in radians.
     *
     * @returns Return the arccosine in radians.
     */
    static acosSync(options: MathAcosOptions): number;
    /**
     * Return the arccosine in radians.
     *
     * Synchronous variant of `acos`.
     *
     * @param options Return the arccosine in radians.
     *
     * @returns Return the arccosine in radians.
     */
    static acosSync(...args: unknown[]): number {
        const options: MathAcosOptions =
            args.length === 1 && isMathAcosOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAcosOptions)
            : (() => {
                  throw new TypeError(`acos: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.acos', MathAcosRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the arcsine in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arcsine in radians.
     */
    static async asin(value: number): Promise<number>;
    /**
     * Return the arcsine in radians.
     *
     * @param options Return the arcsine in radians.
     *
     * @returns Return the arcsine in radians.
     */
    static async asin(options: MathAsinOptions): Promise<number>;
    /**
     * Return the arcsine in radians.
     *
     * @param options Return the arcsine in radians.
     *
     * @returns Return the arcsine in radians.
     */
    static async asin(...args: unknown[]): Promise<number> {
        const options: MathAsinOptions =
            args.length === 1 && isMathAsinOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAsinOptions)
            : (() => {
                  throw new TypeError(`asin: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).asin(options)).value;
    }

    /**
     * Return the arcsine in radians.
     *
     * Synchronous variant of `asin`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arcsine in radians.
     */
    static asinSync(value: number): number;
    /**
     * Return the arcsine in radians.
     *
     * Synchronous variant of `asin`.
     *
     * @param options Return the arcsine in radians.
     *
     * @returns Return the arcsine in radians.
     */
    static asinSync(options: MathAsinOptions): number;
    /**
     * Return the arcsine in radians.
     *
     * Synchronous variant of `asin`.
     *
     * @param options Return the arcsine in radians.
     *
     * @returns Return the arcsine in radians.
     */
    static asinSync(...args: unknown[]): number {
        const options: MathAsinOptions =
            args.length === 1 && isMathAsinOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAsinOptions)
            : (() => {
                  throw new TypeError(`asin: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.asin', MathAsinRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the arctangent in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arctangent in radians.
     */
    static async atan(value: number): Promise<number>;
    /**
     * Return the arctangent in radians.
     *
     * @param options Return the arctangent in radians.
     *
     * @returns Return the arctangent in radians.
     */
    static async atan(options: MathAtanOptions): Promise<number>;
    /**
     * Return the arctangent in radians.
     *
     * @param options Return the arctangent in radians.
     *
     * @returns Return the arctangent in radians.
     */
    static async atan(...args: unknown[]): Promise<number> {
        const options: MathAtanOptions =
            args.length === 1 && isMathAtanOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAtanOptions)
            : (() => {
                  throw new TypeError(`atan: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).atan(options)).value;
    }

    /**
     * Return the arctangent in radians.
     *
     * Synchronous variant of `atan`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the arctangent in radians.
     */
    static atanSync(value: number): number;
    /**
     * Return the arctangent in radians.
     *
     * Synchronous variant of `atan`.
     *
     * @param options Return the arctangent in radians.
     *
     * @returns Return the arctangent in radians.
     */
    static atanSync(options: MathAtanOptions): number;
    /**
     * Return the arctangent in radians.
     *
     * Synchronous variant of `atan`.
     *
     * @param options Return the arctangent in radians.
     *
     * @returns Return the arctangent in radians.
     */
    static atanSync(...args: unknown[]): number {
        const options: MathAtanOptions =
            args.length === 1 && isMathAtanOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathAtanOptions)
            : (() => {
                  throw new TypeError(`atan: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.atan', MathAtanRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param y The numerator (Y coordinate).
     * @param x The denominator (X coordinate).
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static async atan2(y: number, x: number): Promise<number>;
    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param options Return the four-quadrant arctangent of `y / x`.
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static async atan2(options: MathAtan2Options): Promise<number>;
    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param options Return the four-quadrant arctangent of `y / x`.
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static async atan2(...args: unknown[]): Promise<number> {
        const options: MathAtan2Options =
            args.length === 1 && isMathAtan2Options(args[0])
            ? args[0]
            : args.length === 2
            ? ({ y: args[0], x: args[1] } as MathAtan2Options)
            : (() => {
                  throw new TypeError(`atan2: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).atan2(options)).value;
    }

    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * Synchronous variant of `atan2`.
     *
     * @param y The numerator (Y coordinate).
     * @param x The denominator (X coordinate).
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static atan2Sync(y: number, x: number): number;
    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * Synchronous variant of `atan2`.
     *
     * @param options Return the four-quadrant arctangent of `y / x`.
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static atan2Sync(options: MathAtan2Options): number;
    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * Synchronous variant of `atan2`.
     *
     * @param options Return the four-quadrant arctangent of `y / x`.
     *
     * @returns Return the four-quadrant arctangent of `y / x`.
     */
    static atan2Sync(...args: unknown[]): number {
        const options: MathAtan2Options =
            args.length === 1 && isMathAtan2Options(args[0])
            ? args[0]
            : args.length === 2
            ? ({ y: args[0], x: args[1] } as MathAtan2Options)
            : (() => {
                  throw new TypeError(`atan2: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.atan2', MathAtan2RequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Round up to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @returns Round up to the nearest integer.
     */
    static async ceil(value: number): Promise<number>;
    /**
     * Round up to the nearest integer.
     *
     * @param options Round up to the nearest integer.
     *
     * @returns Round up to the nearest integer.
     */
    static async ceil(options: MathCeilOptions): Promise<number>;
    /**
     * Round up to the nearest integer.
     *
     * @param options Round up to the nearest integer.
     *
     * @returns Round up to the nearest integer.
     */
    static async ceil(...args: unknown[]): Promise<number> {
        const options: MathCeilOptions =
            args.length === 1 && isMathCeilOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathCeilOptions)
            : (() => {
                  throw new TypeError(`ceil: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).ceil(options)).value;
    }

    /**
     * Round up to the nearest integer.
     *
     * Synchronous variant of `ceil`.
     *
     * @param value The scalar operand.
     *
     * @returns Round up to the nearest integer.
     */
    static ceilSync(value: number): number;
    /**
     * Round up to the nearest integer.
     *
     * Synchronous variant of `ceil`.
     *
     * @param options Round up to the nearest integer.
     *
     * @returns Round up to the nearest integer.
     */
    static ceilSync(options: MathCeilOptions): number;
    /**
     * Round up to the nearest integer.
     *
     * Synchronous variant of `ceil`.
     *
     * @param options Round up to the nearest integer.
     *
     * @returns Round up to the nearest integer.
     */
    static ceilSync(...args: unknown[]): number {
        const options: MathCeilOptions =
            args.length === 1 && isMathCeilOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathCeilOptions)
            : (() => {
                  throw new TypeError(`ceil: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.ceil', MathCeilRequestToJSON(options), ScalarResultFromJSON)).value;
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
    static async clamp(value: number, min: number, max: number): Promise<number>;
    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param options Clamp a value to the inclusive range `min..=max`.
     *
     * @returns Clamp a value to the inclusive range `min..=max`.
     */
    static async clamp(options: MathClampOptions): Promise<number>;
    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param options Clamp a value to the inclusive range `min..=max`.
     *
     * @returns Clamp a value to the inclusive range `min..=max`.
     */
    static async clamp(...args: unknown[]): Promise<number> {
        const options: MathClampOptions =
            args.length === 1 && isMathClampOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ value: args[0], min: args[1], max: args[2] } as MathClampOptions)
            : (() => {
                  throw new TypeError(`clamp: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).clamp(options)).value;
    }

    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * Synchronous variant of `clamp`.
     *
     * @param value The value to clamp.
     * @param min The lower bound.
     * @param max The upper bound.
     *
     * @returns Clamp a value to the inclusive range `min..=max`.
     */
    static clampSync(value: number, min: number, max: number): number;
    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * Synchronous variant of `clamp`.
     *
     * @param options Clamp a value to the inclusive range `min..=max`.
     *
     * @returns Clamp a value to the inclusive range `min..=max`.
     */
    static clampSync(options: MathClampOptions): number;
    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * Synchronous variant of `clamp`.
     *
     * @param options Clamp a value to the inclusive range `min..=max`.
     *
     * @returns Clamp a value to the inclusive range `min..=max`.
     */
    static clampSync(...args: unknown[]): number {
        const options: MathClampOptions =
            args.length === 1 && isMathClampOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ value: args[0], min: args[1], max: args[2] } as MathClampOptions)
            : (() => {
                  throw new TypeError(`clamp: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.clamp', MathClampRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param value The value to clamp.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static async clamp01(value: number): Promise<number>;
    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param options Clamp a value to the interval `0.0..=1.0`.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static async clamp01(options: MathClamp01Options): Promise<number>;
    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param options Clamp a value to the interval `0.0..=1.0`.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static async clamp01(...args: unknown[]): Promise<number> {
        const options: MathClamp01Options =
            args.length === 1 && isMathClamp01Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathClamp01Options)
            : (() => {
                  throw new TypeError(`clamp01: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).clamp01(options)).value;
    }

    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * Synchronous variant of `clamp01`.
     *
     * @param value The value to clamp.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static clamp01Sync(value: number): number;
    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * Synchronous variant of `clamp01`.
     *
     * @param options Clamp a value to the interval `0.0..=1.0`.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static clamp01Sync(options: MathClamp01Options): number;
    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * Synchronous variant of `clamp01`.
     *
     * @param options Clamp a value to the interval `0.0..=1.0`.
     *
     * @returns Clamp a value to the interval `0.0..=1.0`.
     */
    static clamp01Sync(...args: unknown[]): number {
        const options: MathClamp01Options =
            args.length === 1 && isMathClamp01Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathClamp01Options)
            : (() => {
                  throw new TypeError(`clamp01: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.clamp01', MathClamp01RequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the cosine of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static async cos(value: number): Promise<number>;
    /**
     * Return the cosine of an angle in radians.
     *
     * @param options Return the cosine of an angle in radians.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static async cos(options: MathCosOptions): Promise<number>;
    /**
     * Return the cosine of an angle in radians.
     *
     * @param options Return the cosine of an angle in radians.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static async cos(...args: unknown[]): Promise<number> {
        const options: MathCosOptions =
            args.length === 1 && isMathCosOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathCosOptions)
            : (() => {
                  throw new TypeError(`cos: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).cos(options)).value;
    }

    /**
     * Return the cosine of an angle in radians.
     *
     * Synchronous variant of `cos`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static cosSync(value: number): number;
    /**
     * Return the cosine of an angle in radians.
     *
     * Synchronous variant of `cos`.
     *
     * @param options Return the cosine of an angle in radians.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static cosSync(options: MathCosOptions): number;
    /**
     * Return the cosine of an angle in radians.
     *
     * Synchronous variant of `cos`.
     *
     * @param options Return the cosine of an angle in radians.
     *
     * @returns Return the cosine of an angle in radians.
     */
    static cosSync(...args: unknown[]): number {
        const options: MathCosOptions =
            args.length === 1 && isMathCosOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathCosOptions)
            : (() => {
                  throw new TypeError(`cos: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.cos', MathCosRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Convert radians to degrees.
     *
     * @param radians The angle in radians.
     *
     * @returns Convert radians to degrees.
     */
    static async degrees(radians: number): Promise<number>;
    /**
     * Convert radians to degrees.
     *
     * @param options Convert radians to degrees.
     *
     * @returns Convert radians to degrees.
     */
    static async degrees(options: MathDegreesOptions): Promise<number>;
    /**
     * Convert radians to degrees.
     *
     * @param options Convert radians to degrees.
     *
     * @returns Convert radians to degrees.
     */
    static async degrees(...args: unknown[]): Promise<number> {
        const options: MathDegreesOptions =
            args.length === 1 && isMathDegreesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ radians: args[0] } as MathDegreesOptions)
            : (() => {
                  throw new TypeError(`degrees: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).degrees(options)).value;
    }

    /**
     * Convert radians to degrees.
     *
     * Synchronous variant of `degrees`.
     *
     * @param radians The angle in radians.
     *
     * @returns Convert radians to degrees.
     */
    static degreesSync(radians: number): number;
    /**
     * Convert radians to degrees.
     *
     * Synchronous variant of `degrees`.
     *
     * @param options Convert radians to degrees.
     *
     * @returns Convert radians to degrees.
     */
    static degreesSync(options: MathDegreesOptions): number;
    /**
     * Convert radians to degrees.
     *
     * Synchronous variant of `degrees`.
     *
     * @param options Convert radians to degrees.
     *
     * @returns Convert radians to degrees.
     */
    static degreesSync(...args: unknown[]): number {
        const options: MathDegreesOptions =
            args.length === 1 && isMathDegreesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ radians: args[0] } as MathDegreesOptions)
            : (() => {
                  throw new TypeError(`degrees: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.degrees', MathDegreesRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return `e` raised to the value.
     *
     * @param value The scalar operand.
     *
     * @returns Return `e` raised to the value.
     */
    static async exp(value: number): Promise<number>;
    /**
     * Return `e` raised to the value.
     *
     * @param options Return `e` raised to the value.
     *
     * @returns Return `e` raised to the value.
     */
    static async exp(options: MathExpOptions): Promise<number>;
    /**
     * Return `e` raised to the value.
     *
     * @param options Return `e` raised to the value.
     *
     * @returns Return `e` raised to the value.
     */
    static async exp(...args: unknown[]): Promise<number> {
        const options: MathExpOptions =
            args.length === 1 && isMathExpOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathExpOptions)
            : (() => {
                  throw new TypeError(`exp: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).exp(options)).value;
    }

    /**
     * Return `e` raised to the value.
     *
     * Synchronous variant of `exp`.
     *
     * @param value The scalar operand.
     *
     * @returns Return `e` raised to the value.
     */
    static expSync(value: number): number;
    /**
     * Return `e` raised to the value.
     *
     * Synchronous variant of `exp`.
     *
     * @param options Return `e` raised to the value.
     *
     * @returns Return `e` raised to the value.
     */
    static expSync(options: MathExpOptions): number;
    /**
     * Return `e` raised to the value.
     *
     * Synchronous variant of `exp`.
     *
     * @param options Return `e` raised to the value.
     *
     * @returns Return `e` raised to the value.
     */
    static expSync(...args: unknown[]): number {
        const options: MathExpOptions =
            args.length === 1 && isMathExpOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathExpOptions)
            : (() => {
                  throw new TypeError(`exp: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.exp', MathExpRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Round down to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @returns Round down to the nearest integer.
     */
    static async floor(value: number): Promise<number>;
    /**
     * Round down to the nearest integer.
     *
     * @param options Round down to the nearest integer.
     *
     * @returns Round down to the nearest integer.
     */
    static async floor(options: MathFloorOptions): Promise<number>;
    /**
     * Round down to the nearest integer.
     *
     * @param options Round down to the nearest integer.
     *
     * @returns Round down to the nearest integer.
     */
    static async floor(...args: unknown[]): Promise<number> {
        const options: MathFloorOptions =
            args.length === 1 && isMathFloorOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathFloorOptions)
            : (() => {
                  throw new TypeError(`floor: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).floor(options)).value;
    }

    /**
     * Round down to the nearest integer.
     *
     * Synchronous variant of `floor`.
     *
     * @param value The scalar operand.
     *
     * @returns Round down to the nearest integer.
     */
    static floorSync(value: number): number;
    /**
     * Round down to the nearest integer.
     *
     * Synchronous variant of `floor`.
     *
     * @param options Round down to the nearest integer.
     *
     * @returns Round down to the nearest integer.
     */
    static floorSync(options: MathFloorOptions): number;
    /**
     * Round down to the nearest integer.
     *
     * Synchronous variant of `floor`.
     *
     * @param options Round down to the nearest integer.
     *
     * @returns Round down to the nearest integer.
     */
    static floorSync(...args: unknown[]): number {
        const options: MathFloorOptions =
            args.length === 1 && isMathFloorOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathFloorOptions)
            : (() => {
                  throw new TypeError(`floor: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.floor', MathFloorRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param a The first leg.
     * @param b The second leg.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static async hypot(a: number, b: number): Promise<number>;
    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param options Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static async hypot(options: MathHypotOptions): Promise<number>;
    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param options Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static async hypot(...args: unknown[]): Promise<number> {
        const options: MathHypotOptions =
            args.length === 1 && isMathHypotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathHypotOptions)
            : (() => {
                  throw new TypeError(`hypot: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).hypot(options)).value;
    }

    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * Synchronous variant of `hypot`.
     *
     * @param a The first leg.
     * @param b The second leg.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static hypotSync(a: number, b: number): number;
    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * Synchronous variant of `hypot`.
     *
     * @param options Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static hypotSync(options: MathHypotOptions): number;
    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * Synchronous variant of `hypot`.
     *
     * @param options Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @returns Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    static hypotSync(...args: unknown[]): number {
        const options: MathHypotOptions =
            args.length === 1 && isMathHypotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathHypotOptions)
            : (() => {
                  throw new TypeError(`hypot: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.hypot', MathHypotRequestToJSON(options), ScalarResultFromJSON)).value;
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
    static async lerp(a: number, b: number, t: number): Promise<number>;
    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param options Linearly interpolate between two scalars by `t`.
     *
     * @returns Linearly interpolate between two scalars by `t`.
     */
    static async lerp(options: MathLerpOptions): Promise<number>;
    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param options Linearly interpolate between two scalars by `t`.
     *
     * @returns Linearly interpolate between two scalars by `t`.
     */
    static async lerp(...args: unknown[]): Promise<number> {
        const options: MathLerpOptions =
            args.length === 1 && isMathLerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as MathLerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).lerp(options)).value;
    }

    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * Synchronous variant of `lerp`.
     *
     * @param a The value at `t = 0`.
     * @param b The value at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two scalars by `t`.
     */
    static lerpSync(a: number, b: number, t: number): number;
    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * Synchronous variant of `lerp`.
     *
     * @param options Linearly interpolate between two scalars by `t`.
     *
     * @returns Linearly interpolate between two scalars by `t`.
     */
    static lerpSync(options: MathLerpOptions): number;
    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * Synchronous variant of `lerp`.
     *
     * @param options Linearly interpolate between two scalars by `t`.
     *
     * @returns Linearly interpolate between two scalars by `t`.
     */
    static lerpSync(...args: unknown[]): number {
        const options: MathLerpOptions =
            args.length === 1 && isMathLerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as MathLerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.lerp', MathLerpRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the natural logarithm.
     *
     * @param value The scalar operand.
     *
     * @returns Return the natural logarithm.
     */
    static async log(value: number): Promise<number>;
    /**
     * Return the natural logarithm.
     *
     * @param options Return the natural logarithm.
     *
     * @returns Return the natural logarithm.
     */
    static async log(options: MathLogOptions): Promise<number>;
    /**
     * Return the natural logarithm.
     *
     * @param options Return the natural logarithm.
     *
     * @returns Return the natural logarithm.
     */
    static async log(...args: unknown[]): Promise<number> {
        const options: MathLogOptions =
            args.length === 1 && isMathLogOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLogOptions)
            : (() => {
                  throw new TypeError(`log: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).log(options)).value;
    }

    /**
     * Return the natural logarithm.
     *
     * Synchronous variant of `log`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the natural logarithm.
     */
    static logSync(value: number): number;
    /**
     * Return the natural logarithm.
     *
     * Synchronous variant of `log`.
     *
     * @param options Return the natural logarithm.
     *
     * @returns Return the natural logarithm.
     */
    static logSync(options: MathLogOptions): number;
    /**
     * Return the natural logarithm.
     *
     * Synchronous variant of `log`.
     *
     * @param options Return the natural logarithm.
     *
     * @returns Return the natural logarithm.
     */
    static logSync(...args: unknown[]): number {
        const options: MathLogOptions =
            args.length === 1 && isMathLogOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLogOptions)
            : (() => {
                  throw new TypeError(`log: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.log', MathLogRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the base-10 logarithm.
     *
     * @param value The scalar operand.
     *
     * @returns Return the base-10 logarithm.
     */
    static async log10(value: number): Promise<number>;
    /**
     * Return the base-10 logarithm.
     *
     * @param options Return the base-10 logarithm.
     *
     * @returns Return the base-10 logarithm.
     */
    static async log10(options: MathLog10Options): Promise<number>;
    /**
     * Return the base-10 logarithm.
     *
     * @param options Return the base-10 logarithm.
     *
     * @returns Return the base-10 logarithm.
     */
    static async log10(...args: unknown[]): Promise<number> {
        const options: MathLog10Options =
            args.length === 1 && isMathLog10Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLog10Options)
            : (() => {
                  throw new TypeError(`log10: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).log10(options)).value;
    }

    /**
     * Return the base-10 logarithm.
     *
     * Synchronous variant of `log10`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the base-10 logarithm.
     */
    static log10Sync(value: number): number;
    /**
     * Return the base-10 logarithm.
     *
     * Synchronous variant of `log10`.
     *
     * @param options Return the base-10 logarithm.
     *
     * @returns Return the base-10 logarithm.
     */
    static log10Sync(options: MathLog10Options): number;
    /**
     * Return the base-10 logarithm.
     *
     * Synchronous variant of `log10`.
     *
     * @param options Return the base-10 logarithm.
     *
     * @returns Return the base-10 logarithm.
     */
    static log10Sync(...args: unknown[]): number {
        const options: MathLog10Options =
            args.length === 1 && isMathLog10Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLog10Options)
            : (() => {
                  throw new TypeError(`log10: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.log10', MathLog10RequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the base-2 logarithm.
     *
     * @param value The scalar operand.
     *
     * @returns Return the base-2 logarithm.
     */
    static async log2(value: number): Promise<number>;
    /**
     * Return the base-2 logarithm.
     *
     * @param options Return the base-2 logarithm.
     *
     * @returns Return the base-2 logarithm.
     */
    static async log2(options: MathLog2Options): Promise<number>;
    /**
     * Return the base-2 logarithm.
     *
     * @param options Return the base-2 logarithm.
     *
     * @returns Return the base-2 logarithm.
     */
    static async log2(...args: unknown[]): Promise<number> {
        const options: MathLog2Options =
            args.length === 1 && isMathLog2Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLog2Options)
            : (() => {
                  throw new TypeError(`log2: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).log2(options)).value;
    }

    /**
     * Return the base-2 logarithm.
     *
     * Synchronous variant of `log2`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the base-2 logarithm.
     */
    static log2Sync(value: number): number;
    /**
     * Return the base-2 logarithm.
     *
     * Synchronous variant of `log2`.
     *
     * @param options Return the base-2 logarithm.
     *
     * @returns Return the base-2 logarithm.
     */
    static log2Sync(options: MathLog2Options): number;
    /**
     * Return the base-2 logarithm.
     *
     * Synchronous variant of `log2`.
     *
     * @param options Return the base-2 logarithm.
     *
     * @returns Return the base-2 logarithm.
     */
    static log2Sync(...args: unknown[]): number {
        const options: MathLog2Options =
            args.length === 1 && isMathLog2Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathLog2Options)
            : (() => {
                  throw new TypeError(`log2: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.log2', MathLog2RequestToJSON(options), ScalarResultFromJSON)).value;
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
    static async mapRange(value: number, inMin: number, inMax: number, outMin: number, outMax: number): Promise<number>;
    /**
     * Remap a value from one range to another.
     *
     * @param options Remap a value from one range to another.
     *
     * @returns Remap a value from one range to another.
     */
    static async mapRange(options: MathMapRangeOptions): Promise<number>;
    /**
     * Remap a value from one range to another.
     *
     * @param options Remap a value from one range to another.
     *
     * @returns Remap a value from one range to another.
     */
    static async mapRange(...args: unknown[]): Promise<number> {
        const options: MathMapRangeOptions =
            args.length === 1 && isMathMapRangeOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ value: args[0], inMin: args[1], inMax: args[2], outMin: args[3], outMax: args[4] } as MathMapRangeOptions)
            : (() => {
                  throw new TypeError(`mapRange: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).mapRange(options)).value;
    }

    /**
     * Remap a value from one range to another.
     *
     * Synchronous variant of `mapRange`.
     *
     * @param value The value to remap.
     * @param inMin The input range start.
     * @param inMax The input range end.
     * @param outMin The output value at `inMin`.
     * @param outMax The output value at `inMax`.
     *
     * @returns Remap a value from one range to another.
     */
    static mapRangeSync(value: number, inMin: number, inMax: number, outMin: number, outMax: number): number;
    /**
     * Remap a value from one range to another.
     *
     * Synchronous variant of `mapRange`.
     *
     * @param options Remap a value from one range to another.
     *
     * @returns Remap a value from one range to another.
     */
    static mapRangeSync(options: MathMapRangeOptions): number;
    /**
     * Remap a value from one range to another.
     *
     * Synchronous variant of `mapRange`.
     *
     * @param options Remap a value from one range to another.
     *
     * @returns Remap a value from one range to another.
     */
    static mapRangeSync(...args: unknown[]): number {
        const options: MathMapRangeOptions =
            args.length === 1 && isMathMapRangeOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ value: args[0], inMin: args[1], inMax: args[2], outMin: args[3], outMax: args[4] } as MathMapRangeOptions)
            : (() => {
                  throw new TypeError(`mapRange: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.mapRange', MathMapRangeRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the larger of two scalars.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @returns Return the larger of two scalars.
     */
    static async max(a: number, b: number): Promise<number>;
    /**
     * Return the larger of two scalars.
     *
     * @param options Return the larger of two scalars.
     *
     * @returns Return the larger of two scalars.
     */
    static async max(options: MathMaxOptions): Promise<number>;
    /**
     * Return the larger of two scalars.
     *
     * @param options Return the larger of two scalars.
     *
     * @returns Return the larger of two scalars.
     */
    static async max(...args: unknown[]): Promise<number> {
        const options: MathMaxOptions =
            args.length === 1 && isMathMaxOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathMaxOptions)
            : (() => {
                  throw new TypeError(`max: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).max(options)).value;
    }

    /**
     * Return the larger of two scalars.
     *
     * Synchronous variant of `max`.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @returns Return the larger of two scalars.
     */
    static maxSync(a: number, b: number): number;
    /**
     * Return the larger of two scalars.
     *
     * Synchronous variant of `max`.
     *
     * @param options Return the larger of two scalars.
     *
     * @returns Return the larger of two scalars.
     */
    static maxSync(options: MathMaxOptions): number;
    /**
     * Return the larger of two scalars.
     *
     * Synchronous variant of `max`.
     *
     * @param options Return the larger of two scalars.
     *
     * @returns Return the larger of two scalars.
     */
    static maxSync(...args: unknown[]): number {
        const options: MathMaxOptions =
            args.length === 1 && isMathMaxOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathMaxOptions)
            : (() => {
                  throw new TypeError(`max: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.max', MathMaxRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the smaller of two scalars.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @returns Return the smaller of two scalars.
     */
    static async min(a: number, b: number): Promise<number>;
    /**
     * Return the smaller of two scalars.
     *
     * @param options Return the smaller of two scalars.
     *
     * @returns Return the smaller of two scalars.
     */
    static async min(options: MathMinOptions): Promise<number>;
    /**
     * Return the smaller of two scalars.
     *
     * @param options Return the smaller of two scalars.
     *
     * @returns Return the smaller of two scalars.
     */
    static async min(...args: unknown[]): Promise<number> {
        const options: MathMinOptions =
            args.length === 1 && isMathMinOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathMinOptions)
            : (() => {
                  throw new TypeError(`min: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).min(options)).value;
    }

    /**
     * Return the smaller of two scalars.
     *
     * Synchronous variant of `min`.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @returns Return the smaller of two scalars.
     */
    static minSync(a: number, b: number): number;
    /**
     * Return the smaller of two scalars.
     *
     * Synchronous variant of `min`.
     *
     * @param options Return the smaller of two scalars.
     *
     * @returns Return the smaller of two scalars.
     */
    static minSync(options: MathMinOptions): number;
    /**
     * Return the smaller of two scalars.
     *
     * Synchronous variant of `min`.
     *
     * @param options Return the smaller of two scalars.
     *
     * @returns Return the smaller of two scalars.
     */
    static minSync(...args: unknown[]): number {
        const options: MathMinOptions =
            args.length === 1 && isMathMinOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathMinOptions)
            : (() => {
                  throw new TypeError(`min: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.min', MathMinRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Raise `a` to the power `b`.
     *
     * @param a The base.
     * @param b The exponent.
     *
     * @returns Raise `a` to the power `b`.
     */
    static async pow(a: number, b: number): Promise<number>;
    /**
     * Raise `a` to the power `b`.
     *
     * @param options Raise `a` to the power `b`.
     *
     * @returns Raise `a` to the power `b`.
     */
    static async pow(options: MathPowOptions): Promise<number>;
    /**
     * Raise `a` to the power `b`.
     *
     * @param options Raise `a` to the power `b`.
     *
     * @returns Raise `a` to the power `b`.
     */
    static async pow(...args: unknown[]): Promise<number> {
        const options: MathPowOptions =
            args.length === 1 && isMathPowOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathPowOptions)
            : (() => {
                  throw new TypeError(`pow: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).pow(options)).value;
    }

    /**
     * Raise `a` to the power `b`.
     *
     * Synchronous variant of `pow`.
     *
     * @param a The base.
     * @param b The exponent.
     *
     * @returns Raise `a` to the power `b`.
     */
    static powSync(a: number, b: number): number;
    /**
     * Raise `a` to the power `b`.
     *
     * Synchronous variant of `pow`.
     *
     * @param options Raise `a` to the power `b`.
     *
     * @returns Raise `a` to the power `b`.
     */
    static powSync(options: MathPowOptions): number;
    /**
     * Raise `a` to the power `b`.
     *
     * Synchronous variant of `pow`.
     *
     * @param options Raise `a` to the power `b`.
     *
     * @returns Raise `a` to the power `b`.
     */
    static powSync(...args: unknown[]): number {
        const options: MathPowOptions =
            args.length === 1 && isMathPowOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as MathPowOptions)
            : (() => {
                  throw new TypeError(`pow: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.pow', MathPowRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Convert degrees to radians.
     *
     * @param degrees The angle in degrees.
     *
     * @returns Convert degrees to radians.
     */
    static async radians(degrees: number): Promise<number>;
    /**
     * Convert degrees to radians.
     *
     * @param options Convert degrees to radians.
     *
     * @returns Convert degrees to radians.
     */
    static async radians(options: MathRadiansOptions): Promise<number>;
    /**
     * Convert degrees to radians.
     *
     * @param options Convert degrees to radians.
     *
     * @returns Convert degrees to radians.
     */
    static async radians(...args: unknown[]): Promise<number> {
        const options: MathRadiansOptions =
            args.length === 1 && isMathRadiansOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ degrees: args[0] } as MathRadiansOptions)
            : (() => {
                  throw new TypeError(`radians: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).radians(options)).value;
    }

    /**
     * Convert degrees to radians.
     *
     * Synchronous variant of `radians`.
     *
     * @param degrees The angle in degrees.
     *
     * @returns Convert degrees to radians.
     */
    static radiansSync(degrees: number): number;
    /**
     * Convert degrees to radians.
     *
     * Synchronous variant of `radians`.
     *
     * @param options Convert degrees to radians.
     *
     * @returns Convert degrees to radians.
     */
    static radiansSync(options: MathRadiansOptions): number;
    /**
     * Convert degrees to radians.
     *
     * Synchronous variant of `radians`.
     *
     * @param options Convert degrees to radians.
     *
     * @returns Convert degrees to radians.
     */
    static radiansSync(...args: unknown[]): number {
        const options: MathRadiansOptions =
            args.length === 1 && isMathRadiansOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ degrees: args[0] } as MathRadiansOptions)
            : (() => {
                  throw new TypeError(`radians: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.radians', MathRadiansRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Round to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @returns Round to the nearest integer.
     */
    static async round(value: number): Promise<number>;
    /**
     * Round to the nearest integer.
     *
     * @param options Round to the nearest integer.
     *
     * @returns Round to the nearest integer.
     */
    static async round(options: MathRoundOptions): Promise<number>;
    /**
     * Round to the nearest integer.
     *
     * @param options Round to the nearest integer.
     *
     * @returns Round to the nearest integer.
     */
    static async round(...args: unknown[]): Promise<number> {
        const options: MathRoundOptions =
            args.length === 1 && isMathRoundOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathRoundOptions)
            : (() => {
                  throw new TypeError(`round: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).round(options)).value;
    }

    /**
     * Round to the nearest integer.
     *
     * Synchronous variant of `round`.
     *
     * @param value The scalar operand.
     *
     * @returns Round to the nearest integer.
     */
    static roundSync(value: number): number;
    /**
     * Round to the nearest integer.
     *
     * Synchronous variant of `round`.
     *
     * @param options Round to the nearest integer.
     *
     * @returns Round to the nearest integer.
     */
    static roundSync(options: MathRoundOptions): number;
    /**
     * Round to the nearest integer.
     *
     * Synchronous variant of `round`.
     *
     * @param options Round to the nearest integer.
     *
     * @returns Round to the nearest integer.
     */
    static roundSync(...args: unknown[]): number {
        const options: MathRoundOptions =
            args.length === 1 && isMathRoundOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathRoundOptions)
            : (() => {
                  throw new TypeError(`round: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.round', MathRoundRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param value The value to round.
     * @param digits The number of decimal places.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static async roundTo(value: number, digits: number): Promise<number>;
    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param options Round a value to the requested number of decimal digits.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static async roundTo(options: MathRoundToOptions): Promise<number>;
    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param options Round a value to the requested number of decimal digits.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static async roundTo(...args: unknown[]): Promise<number> {
        const options: MathRoundToOptions =
            args.length === 1 && isMathRoundToOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], digits: args[1] } as MathRoundToOptions)
            : (() => {
                  throw new TypeError(`roundTo: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).roundTo(options)).value;
    }

    /**
     * Round a value to the requested number of decimal digits.
     *
     * Synchronous variant of `roundTo`.
     *
     * @param value The value to round.
     * @param digits The number of decimal places.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static roundToSync(value: number, digits: number): number;
    /**
     * Round a value to the requested number of decimal digits.
     *
     * Synchronous variant of `roundTo`.
     *
     * @param options Round a value to the requested number of decimal digits.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static roundToSync(options: MathRoundToOptions): number;
    /**
     * Round a value to the requested number of decimal digits.
     *
     * Synchronous variant of `roundTo`.
     *
     * @param options Round a value to the requested number of decimal digits.
     *
     * @returns Round a value to the requested number of decimal digits.
     */
    static roundToSync(...args: unknown[]): number {
        const options: MathRoundToOptions =
            args.length === 1 && isMathRoundToOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], digits: args[1] } as MathRoundToOptions)
            : (() => {
                  throw new TypeError(`roundTo: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.roundTo', MathRoundToRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param value The scalar operand.
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static async sign(value: number): Promise<number>;
    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param options Return the sign of a value (`-1`, `0` or `1`).
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static async sign(options: MathSignOptions): Promise<number>;
    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param options Return the sign of a value (`-1`, `0` or `1`).
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static async sign(...args: unknown[]): Promise<number> {
        const options: MathSignOptions =
            args.length === 1 && isMathSignOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSignOptions)
            : (() => {
                  throw new TypeError(`sign: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).sign(options)).value;
    }

    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * Synchronous variant of `sign`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static signSync(value: number): number;
    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * Synchronous variant of `sign`.
     *
     * @param options Return the sign of a value (`-1`, `0` or `1`).
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static signSync(options: MathSignOptions): number;
    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * Synchronous variant of `sign`.
     *
     * @param options Return the sign of a value (`-1`, `0` or `1`).
     *
     * @returns Return the sign of a value (`-1`, `0` or `1`).
     */
    static signSync(...args: unknown[]): number {
        const options: MathSignOptions =
            args.length === 1 && isMathSignOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSignOptions)
            : (() => {
                  throw new TypeError(`sign: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.sign', MathSignRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the sine of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the sine of an angle in radians.
     */
    static async sin(value: number): Promise<number>;
    /**
     * Return the sine of an angle in radians.
     *
     * @param options Return the sine of an angle in radians.
     *
     * @returns Return the sine of an angle in radians.
     */
    static async sin(options: MathSinOptions): Promise<number>;
    /**
     * Return the sine of an angle in radians.
     *
     * @param options Return the sine of an angle in radians.
     *
     * @returns Return the sine of an angle in radians.
     */
    static async sin(...args: unknown[]): Promise<number> {
        const options: MathSinOptions =
            args.length === 1 && isMathSinOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSinOptions)
            : (() => {
                  throw new TypeError(`sin: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).sin(options)).value;
    }

    /**
     * Return the sine of an angle in radians.
     *
     * Synchronous variant of `sin`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the sine of an angle in radians.
     */
    static sinSync(value: number): number;
    /**
     * Return the sine of an angle in radians.
     *
     * Synchronous variant of `sin`.
     *
     * @param options Return the sine of an angle in radians.
     *
     * @returns Return the sine of an angle in radians.
     */
    static sinSync(options: MathSinOptions): number;
    /**
     * Return the sine of an angle in radians.
     *
     * Synchronous variant of `sin`.
     *
     * @param options Return the sine of an angle in radians.
     *
     * @returns Return the sine of an angle in radians.
     */
    static sinSync(...args: unknown[]): number {
        const options: MathSinOptions =
            args.length === 1 && isMathSinOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSinOptions)
            : (() => {
                  throw new TypeError(`sin: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.sin', MathSinRequestToJSON(options), ScalarResultFromJSON)).value;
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
    static async smoothstep(edge0: number, edge1: number, x: number): Promise<number>;
    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param options Evaluate a smooth Hermite interpolation between two edges.
     *
     * @returns Evaluate a smooth Hermite interpolation between two edges.
     */
    static async smoothstep(options: MathSmoothstepOptions): Promise<number>;
    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param options Evaluate a smooth Hermite interpolation between two edges.
     *
     * @returns Evaluate a smooth Hermite interpolation between two edges.
     */
    static async smoothstep(...args: unknown[]): Promise<number> {
        const options: MathSmoothstepOptions =
            args.length === 1 && isMathSmoothstepOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ edge0: args[0], edge1: args[1], x: args[2] } as MathSmoothstepOptions)
            : (() => {
                  throw new TypeError(`smoothstep: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).smoothstep(options)).value;
    }

    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * Synchronous variant of `smoothstep`.
     *
     * @param edge0 The lower edge.
     * @param edge1 The upper edge.
     * @param x The sample point.
     *
     * @returns Evaluate a smooth Hermite interpolation between two edges.
     */
    static smoothstepSync(edge0: number, edge1: number, x: number): number;
    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * Synchronous variant of `smoothstep`.
     *
     * @param options Evaluate a smooth Hermite interpolation between two edges.
     *
     * @returns Evaluate a smooth Hermite interpolation between two edges.
     */
    static smoothstepSync(options: MathSmoothstepOptions): number;
    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * Synchronous variant of `smoothstep`.
     *
     * @param options Evaluate a smooth Hermite interpolation between two edges.
     *
     * @returns Evaluate a smooth Hermite interpolation between two edges.
     */
    static smoothstepSync(...args: unknown[]): number {
        const options: MathSmoothstepOptions =
            args.length === 1 && isMathSmoothstepOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ edge0: args[0], edge1: args[1], x: args[2] } as MathSmoothstepOptions)
            : (() => {
                  throw new TypeError(`smoothstep: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.smoothstep', MathSmoothstepRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the square root.
     *
     * @param value The scalar operand.
     *
     * @returns Return the square root.
     */
    static async sqrt(value: number): Promise<number>;
    /**
     * Return the square root.
     *
     * @param options Return the square root.
     *
     * @returns Return the square root.
     */
    static async sqrt(options: MathSqrtOptions): Promise<number>;
    /**
     * Return the square root.
     *
     * @param options Return the square root.
     *
     * @returns Return the square root.
     */
    static async sqrt(...args: unknown[]): Promise<number> {
        const options: MathSqrtOptions =
            args.length === 1 && isMathSqrtOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSqrtOptions)
            : (() => {
                  throw new TypeError(`sqrt: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).sqrt(options)).value;
    }

    /**
     * Return the square root.
     *
     * Synchronous variant of `sqrt`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the square root.
     */
    static sqrtSync(value: number): number;
    /**
     * Return the square root.
     *
     * Synchronous variant of `sqrt`.
     *
     * @param options Return the square root.
     *
     * @returns Return the square root.
     */
    static sqrtSync(options: MathSqrtOptions): number;
    /**
     * Return the square root.
     *
     * Synchronous variant of `sqrt`.
     *
     * @param options Return the square root.
     *
     * @returns Return the square root.
     */
    static sqrtSync(...args: unknown[]): number {
        const options: MathSqrtOptions =
            args.length === 1 && isMathSqrtOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathSqrtOptions)
            : (() => {
                  throw new TypeError(`sqrt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.sqrt', MathSqrtRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the tangent of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static async tan(value: number): Promise<number>;
    /**
     * Return the tangent of an angle in radians.
     *
     * @param options Return the tangent of an angle in radians.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static async tan(options: MathTanOptions): Promise<number>;
    /**
     * Return the tangent of an angle in radians.
     *
     * @param options Return the tangent of an angle in radians.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static async tan(...args: unknown[]): Promise<number> {
        const options: MathTanOptions =
            args.length === 1 && isMathTanOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathTanOptions)
            : (() => {
                  throw new TypeError(`tan: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).tan(options)).value;
    }

    /**
     * Return the tangent of an angle in radians.
     *
     * Synchronous variant of `tan`.
     *
     * @param value The scalar operand.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static tanSync(value: number): number;
    /**
     * Return the tangent of an angle in radians.
     *
     * Synchronous variant of `tan`.
     *
     * @param options Return the tangent of an angle in radians.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static tanSync(options: MathTanOptions): number;
    /**
     * Return the tangent of an angle in radians.
     *
     * Synchronous variant of `tan`.
     *
     * @param options Return the tangent of an angle in radians.
     *
     * @returns Return the tangent of an angle in radians.
     */
    static tanSync(...args: unknown[]): number {
        const options: MathTanOptions =
            args.length === 1 && isMathTanOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathTanOptions)
            : (() => {
                  throw new TypeError(`tan: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.tan', MathTanRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Truncate toward zero.
     *
     * @param value The scalar operand.
     *
     * @returns Truncate toward zero.
     */
    static async trunc(value: number): Promise<number>;
    /**
     * Truncate toward zero.
     *
     * @param options Truncate toward zero.
     *
     * @returns Truncate toward zero.
     */
    static async trunc(options: MathTruncOptions): Promise<number>;
    /**
     * Truncate toward zero.
     *
     * @param options Truncate toward zero.
     *
     * @returns Truncate toward zero.
     */
    static async trunc(...args: unknown[]): Promise<number> {
        const options: MathTruncOptions =
            args.length === 1 && isMathTruncOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathTruncOptions)
            : (() => {
                  throw new TypeError(`trunc: unsupported arguments`);
              })();
        return (await new MathAPI(this.configuration).trunc(options)).value;
    }

    /**
     * Truncate toward zero.
     *
     * Synchronous variant of `trunc`.
     *
     * @param value The scalar operand.
     *
     * @returns Truncate toward zero.
     */
    static truncSync(value: number): number;
    /**
     * Truncate toward zero.
     *
     * Synchronous variant of `trunc`.
     *
     * @param options Truncate toward zero.
     *
     * @returns Truncate toward zero.
     */
    static truncSync(options: MathTruncOptions): number;
    /**
     * Truncate toward zero.
     *
     * Synchronous variant of `trunc`.
     *
     * @param options Truncate toward zero.
     *
     * @returns Truncate toward zero.
     */
    static truncSync(...args: unknown[]): number {
        const options: MathTruncOptions =
            args.length === 1 && isMathTruncOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as MathTruncOptions)
            : (() => {
                  throw new TypeError(`trunc: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Math.trunc', MathTruncRequestToJSON(options), ScalarResultFromJSON)).value;
    }
}
