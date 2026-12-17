import type { Configuration } from '../../../../runtime';
import { MathAPI } from '../../../../api/core/MathAPI';
import type { Box2 } from '../../../../models/core/Box2';
import type { Color4 } from '../../../../models/color/Color4';
import type { ColorName } from '../../../../models/color/ColorName';
import type { Matrix4 } from '../../../../models/core/Matrix4';
import type { Quaternion } from '../../../../models/core/Quaternion';
import type { RgbaColor } from '../../../../models/color/RgbaColor';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { MathAbsOptions, MathAcosOptions, MathAsinOptions, MathAtan2Options, MathAtanOptions, MathBoxCenterOptions, MathBoxContainsOptions, MathBoxFromCenterSizeOptions, MathBoxSizeOptions, MathCeilOptions, MathClamp01Options, MathClampOptions, MathColorFromHsbOptions, MathColorFromHslOptions, MathColorLerpOptions, MathColorMultiplyRgbOptions, MathColorNamedOptions, MathColorToHslOptions, MathColorToRgba8Options, MathCosOptions, MathDegreesOptions, MathExpOptions, MathFloorOptions, MathHypotOptions, MathLerpOptions, MathLog10Options, MathLog2Options, MathLogOptions, MathMapRangeOptions, MathMatrixDeterminantOptions, MathMatrixFromEulerOptions, MathMatrixFromQuaternionOptions, MathMatrixLookAtOptions, MathMatrixMultiplyOptions, MathMatrixOrthographicOptions, MathMatrixPerspectiveOptions, MathMatrixRotationXOptions, MathMatrixRotationYOptions, MathMatrixRotationZOptions, MathMatrixScaleOptions, MathMatrixTransformPointOptions, MathMatrixTransformVectorOptions, MathMatrixTranslationOptions, MathMatrixTransposeOptions, MathMaxOptions, MathMinOptions, MathPowOptions, MathQuaternionConjugateOptions, MathQuaternionDotOptions, MathQuaternionFromAxisAngleOptions, MathQuaternionFromEulerOptions, MathQuaternionLengthOptions, MathQuaternionMultiplyOptions, MathQuaternionNormalizeOptions, MathQuaternionRotateVectorOptions, MathQuaternionSlerpOptions, MathQuaternionToMatrixOptions, MathRadiansOptions, MathRoundOptions, MathRoundToOptions, MathSignOptions, MathSinOptions, MathSmoothstepOptions, MathSqrtOptions, MathTanOptions, MathTruncOptions, MathVec2AddOptions, MathVec2DistanceOptions, MathVec2DotOptions, MathVec2LengthOptions, MathVec2LengthSquaredOptions, MathVec2LerpOptions, MathVec2MaxOptions, MathVec2MinOptions, MathVec2MultiplyOptions, MathVec2NegateOptions, MathVec2NormalizeOptions, MathVec2PerpendicularOptions, MathVec2ReflectOptions, MathVec2ScaleOptions, MathVec2SubtractOptions, MathVec3AddOptions, MathVec3CrossOptions, MathVec3DotOptions, MathVec3LengthOptions, MathVec3LerpOptions, MathVec3MultiplyOptions, MathVec3NegateOptions, MathVec3NormalizeOptions, MathVec3ScaleOptions, MathVec3SubtractOptions, MathVec3XyOptions, MathVec4AddOptions, MathVec4DotOptions, MathVec4LengthOptions, MathVec4NormalizeOptions, MathVec4ScaleOptions, MathVec4SubtractOptions } from '../../../options';
import { isMathAbsOptions, isMathAcosOptions, isMathAsinOptions, isMathAtan2Options, isMathAtanOptions, isMathBoxCenterOptions, isMathBoxContainsOptions, isMathBoxFromCenterSizeOptions, isMathBoxSizeOptions, isMathCeilOptions, isMathClamp01Options, isMathClampOptions, isMathColorFromHsbOptions, isMathColorFromHslOptions, isMathColorLerpOptions, isMathColorMultiplyRgbOptions, isMathColorNamedOptions, isMathColorToHslOptions, isMathColorToRgba8Options, isMathCosOptions, isMathDegreesOptions, isMathExpOptions, isMathFloorOptions, isMathHypotOptions, isMathLerpOptions, isMathLog10Options, isMathLog2Options, isMathLogOptions, isMathMapRangeOptions, isMathMatrixDeterminantOptions, isMathMatrixFromEulerOptions, isMathMatrixFromQuaternionOptions, isMathMatrixLookAtOptions, isMathMatrixMultiplyOptions, isMathMatrixOrthographicOptions, isMathMatrixPerspectiveOptions, isMathMatrixRotationXOptions, isMathMatrixRotationYOptions, isMathMatrixRotationZOptions, isMathMatrixScaleOptions, isMathMatrixTransformPointOptions, isMathMatrixTransformVectorOptions, isMathMatrixTranslationOptions, isMathMatrixTransposeOptions, isMathMaxOptions, isMathMinOptions, isMathPowOptions, isMathQuaternionConjugateOptions, isMathQuaternionDotOptions, isMathQuaternionFromAxisAngleOptions, isMathQuaternionFromEulerOptions, isMathQuaternionLengthOptions, isMathQuaternionMultiplyOptions, isMathQuaternionNormalizeOptions, isMathQuaternionRotateVectorOptions, isMathQuaternionSlerpOptions, isMathQuaternionToMatrixOptions, isMathRadiansOptions, isMathRoundOptions, isMathRoundToOptions, isMathSignOptions, isMathSinOptions, isMathSmoothstepOptions, isMathSqrtOptions, isMathTanOptions, isMathTruncOptions, isMathVec2AddOptions, isMathVec2DistanceOptions, isMathVec2DotOptions, isMathVec2LengthOptions, isMathVec2LengthSquaredOptions, isMathVec2LerpOptions, isMathVec2MaxOptions, isMathVec2MinOptions, isMathVec2MultiplyOptions, isMathVec2NegateOptions, isMathVec2NormalizeOptions, isMathVec2PerpendicularOptions, isMathVec2ReflectOptions, isMathVec2ScaleOptions, isMathVec2SubtractOptions, isMathVec3AddOptions, isMathVec3CrossOptions, isMathVec3DotOptions, isMathVec3LengthOptions, isMathVec3LerpOptions, isMathVec3MultiplyOptions, isMathVec3NegateOptions, isMathVec3NormalizeOptions, isMathVec3ScaleOptions, isMathVec3SubtractOptions, isMathVec3XyOptions, isMathVec4AddOptions, isMathVec4DotOptions, isMathVec4LengthOptions, isMathVec4NormalizeOptions, isMathVec4ScaleOptions, isMathVec4SubtractOptions } from '../../../options';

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
    static async abs(optionsOrValue?: MathAbsOptions | number): Promise<number> {
        const options: MathAbsOptions = isMathAbsOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathAbsOptions);
        return (await new MathAPI(this.configuration).abs(options)).value;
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
    static async acos(optionsOrValue?: MathAcosOptions | number): Promise<number> {
        const options: MathAcosOptions = isMathAcosOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathAcosOptions);
        return (await new MathAPI(this.configuration).acos(options)).value;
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
    static async asin(optionsOrValue?: MathAsinOptions | number): Promise<number> {
        const options: MathAsinOptions = isMathAsinOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathAsinOptions);
        return (await new MathAPI(this.configuration).asin(options)).value;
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
    static async atan(optionsOrValue?: MathAtanOptions | number): Promise<number> {
        const options: MathAtanOptions = isMathAtanOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathAtanOptions);
        return (await new MathAPI(this.configuration).atan(options)).value;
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
    static async atan2(optionsOrY?: MathAtan2Options | number, x?: number): Promise<number> {
        const options: MathAtan2Options = isMathAtan2Options(optionsOrY)
            ? optionsOrY
            : ({ y: optionsOrY, x: x } as MathAtan2Options);
        return (await new MathAPI(this.configuration).atan2(options)).value;
    }

    /**
     * Return the center point of a 2D bounding box.
     *
     * @param value The input box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static async boxCenter(value: Box2): Promise<Vector2>;
    /**
     * Return the center point of a 2D bounding box.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static async boxCenter(options: MathBoxCenterOptions): Promise<Vector2>;
    /**
     * Return the center point of a 2D bounding box.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static async boxCenter(optionsOrValue?: MathBoxCenterOptions | Box2): Promise<Vector2> {
        const options: MathBoxCenterOptions = isMathBoxCenterOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathBoxCenterOptions);
        return (await new MathAPI(this.configuration).boxCenter(options)).value;
    }

    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param point The point to test.
     * @param value The input box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static async boxContains(point: Vector2, value: Box2): Promise<boolean>;
    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static async boxContains(options: MathBoxContainsOptions): Promise<boolean>;
    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static async boxContains(optionsOrPoint?: MathBoxContainsOptions | Vector2, value?: Box2): Promise<boolean> {
        const options: MathBoxContainsOptions = isMathBoxContainsOptions(optionsOrPoint)
            ? optionsOrPoint
            : ({ point: optionsOrPoint, value: value } as MathBoxContainsOptions);
        return (await new MathAPI(this.configuration).boxContains(options)).value;
    }

    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param center The box center.
     * @param size The box width and height.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static async boxFromCenterSize(center: Vector2, size: Vector2): Promise<Box2>;
    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static async boxFromCenterSize(options: MathBoxFromCenterSizeOptions): Promise<Box2>;
    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static async boxFromCenterSize(optionsOrCenter?: MathBoxFromCenterSizeOptions | Vector2, size?: Vector2): Promise<Box2> {
        const options: MathBoxFromCenterSizeOptions = isMathBoxFromCenterSizeOptions(optionsOrCenter)
            ? optionsOrCenter
            : ({ center: optionsOrCenter, size: size } as MathBoxFromCenterSizeOptions);
        return (await new MathAPI(this.configuration).boxFromCenterSize(options)).value;
    }

    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param value The input box.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static async boxSize(value: Box2): Promise<Vector2>;
    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static async boxSize(options: MathBoxSizeOptions): Promise<Vector2>;
    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static async boxSize(optionsOrValue?: MathBoxSizeOptions | Box2): Promise<Vector2> {
        const options: MathBoxSizeOptions = isMathBoxSizeOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathBoxSizeOptions);
        return (await new MathAPI(this.configuration).boxSize(options)).value;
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
    static async ceil(optionsOrValue?: MathCeilOptions | number): Promise<number> {
        const options: MathCeilOptions = isMathCeilOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathCeilOptions);
        return (await new MathAPI(this.configuration).ceil(options)).value;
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
    static async clamp(optionsOrValue?: MathClampOptions | number, min?: number, max?: number): Promise<number> {
        const options: MathClampOptions = isMathClampOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue, min: min, max: max } as MathClampOptions);
        return (await new MathAPI(this.configuration).clamp(options)).value;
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
    static async clamp01(optionsOrValue?: MathClamp01Options | number): Promise<number> {
        const options: MathClamp01Options = isMathClamp01Options(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathClamp01Options);
        return (await new MathAPI(this.configuration).clamp01(options)).value;
    }

    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param hue The hue in turns.
     * @param saturation The saturation.
     * @param brightness The brightness.
     * @param alpha The alpha.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static async colorFromHsb(hue: number, saturation: number, brightness: number, alpha: number): Promise<Color4>;
    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static async colorFromHsb(options: MathColorFromHsbOptions): Promise<Color4>;
    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static async colorFromHsb(optionsOrHue?: MathColorFromHsbOptions | number, saturation?: number, brightness?: number, alpha?: number): Promise<Color4> {
        const options: MathColorFromHsbOptions = isMathColorFromHsbOptions(optionsOrHue)
            ? optionsOrHue
            : ({ hue: optionsOrHue, saturation: saturation, brightness: brightness, alpha: alpha } as MathColorFromHsbOptions);
        return (await new MathAPI(this.configuration).colorFromHsb(options)).value;
    }

    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param hsl The hue/saturation/lightness/alpha vector.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static async colorFromHsl(hsl: Vector4): Promise<Color4>;
    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static async colorFromHsl(options: MathColorFromHslOptions): Promise<Color4>;
    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static async colorFromHsl(optionsOrHsl?: MathColorFromHslOptions | Vector4): Promise<Color4> {
        const options: MathColorFromHslOptions = isMathColorFromHslOptions(optionsOrHsl)
            ? optionsOrHsl
            : ({ hsl: optionsOrHsl } as MathColorFromHslOptions);
        return (await new MathAPI(this.configuration).colorFromHsl(options)).value;
    }

    /**
     * Linearly interpolate between two colors.
     *
     * @param a The color at `t = 0`.
     * @param b The color at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two colors.
     */
    static async colorLerp(a: Color4, b: Color4, t: number): Promise<Color4>;
    /**
     * Linearly interpolate between two colors.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @returns Linearly interpolate between two colors.
     */
    static async colorLerp(options: MathColorLerpOptions): Promise<Color4>;
    /**
     * Linearly interpolate between two colors.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @returns Linearly interpolate between two colors.
     */
    static async colorLerp(optionsOrA?: MathColorLerpOptions | Color4, b?: Color4, t?: number): Promise<Color4> {
        const options: MathColorLerpOptions = isMathColorLerpOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b, t: t } as MathColorLerpOptions);
        return (await new MathAPI(this.configuration).colorLerp(options)).value;
    }

    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param color The input color.
     * @param factor The RGB multiplier.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static async colorMultiplyRgb(color: Color4, factor: number): Promise<Color4>;
    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static async colorMultiplyRgb(options: MathColorMultiplyRgbOptions): Promise<Color4>;
    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static async colorMultiplyRgb(optionsOrColor?: MathColorMultiplyRgbOptions | Color4, factor?: number): Promise<Color4> {
        const options: MathColorMultiplyRgbOptions = isMathColorMultiplyRgbOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, factor: factor } as MathColorMultiplyRgbOptions);
        return (await new MathAPI(this.configuration).colorMultiplyRgb(options)).value;
    }

    /**
     * Return a named color from the OpenTK palette.
     *
     * @param name The palette color name.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static async colorNamed(name: ColorName): Promise<Color4>;
    /**
     * Return a named color from the OpenTK palette.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static async colorNamed(options: MathColorNamedOptions): Promise<Color4>;
    /**
     * Return a named color from the OpenTK palette.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static async colorNamed(optionsOrName?: MathColorNamedOptions | ColorName): Promise<Color4> {
        const options: MathColorNamedOptions = isMathColorNamedOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as MathColorNamedOptions);
        return (await new MathAPI(this.configuration).colorNamed(options)).value;
    }

    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param color The input color.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static async colorToHsl(color: Color4): Promise<Vector4>;
    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static async colorToHsl(options: MathColorToHslOptions): Promise<Vector4>;
    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static async colorToHsl(optionsOrColor?: MathColorToHslOptions | Color4): Promise<Vector4> {
        const options: MathColorToHslOptions = isMathColorToHslOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor } as MathColorToHslOptions);
        return (await new MathAPI(this.configuration).colorToHsl(options)).value;
    }

    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param color The input color.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static async colorToRgba8(color: Color4): Promise<RgbaColor>;
    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static async colorToRgba8(options: MathColorToRgba8Options): Promise<RgbaColor>;
    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static async colorToRgba8(optionsOrColor?: MathColorToRgba8Options | Color4): Promise<RgbaColor> {
        const options: MathColorToRgba8Options = isMathColorToRgba8Options(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor } as MathColorToRgba8Options);
        return (await new MathAPI(this.configuration).colorToRgba8(options)).value;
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
    static async cos(optionsOrValue?: MathCosOptions | number): Promise<number> {
        const options: MathCosOptions = isMathCosOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathCosOptions);
        return (await new MathAPI(this.configuration).cos(options)).value;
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
    static async degrees(optionsOrRadians?: MathDegreesOptions | number): Promise<number> {
        const options: MathDegreesOptions = isMathDegreesOptions(optionsOrRadians)
            ? optionsOrRadians
            : ({ radians: optionsOrRadians } as MathDegreesOptions);
        return (await new MathAPI(this.configuration).degrees(options)).value;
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
    static async exp(optionsOrValue?: MathExpOptions | number): Promise<number> {
        const options: MathExpOptions = isMathExpOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathExpOptions);
        return (await new MathAPI(this.configuration).exp(options)).value;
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
    static async floor(optionsOrValue?: MathFloorOptions | number): Promise<number> {
        const options: MathFloorOptions = isMathFloorOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathFloorOptions);
        return (await new MathAPI(this.configuration).floor(options)).value;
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
    static async hypot(optionsOrA?: MathHypotOptions | number, b?: number): Promise<number> {
        const options: MathHypotOptions = isMathHypotOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathHypotOptions);
        return (await new MathAPI(this.configuration).hypot(options)).value;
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
    static async lerp(optionsOrA?: MathLerpOptions | number, b?: number, t?: number): Promise<number> {
        const options: MathLerpOptions = isMathLerpOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b, t: t } as MathLerpOptions);
        return (await new MathAPI(this.configuration).lerp(options)).value;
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
    static async log(optionsOrValue?: MathLogOptions | number): Promise<number> {
        const options: MathLogOptions = isMathLogOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathLogOptions);
        return (await new MathAPI(this.configuration).log(options)).value;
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
    static async log10(optionsOrValue?: MathLog10Options | number): Promise<number> {
        const options: MathLog10Options = isMathLog10Options(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathLog10Options);
        return (await new MathAPI(this.configuration).log10(options)).value;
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
    static async log2(optionsOrValue?: MathLog2Options | number): Promise<number> {
        const options: MathLog2Options = isMathLog2Options(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathLog2Options);
        return (await new MathAPI(this.configuration).log2(options)).value;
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
    static async mapRange(optionsOrValue?: MathMapRangeOptions | number, inMin?: number, inMax?: number, outMin?: number, outMax?: number): Promise<number> {
        const options: MathMapRangeOptions = isMathMapRangeOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue, inMin: inMin, inMax: inMax, outMin: outMin, outMax: outMax } as MathMapRangeOptions);
        return (await new MathAPI(this.configuration).mapRange(options)).value;
    }

    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param value The input matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static async matrixDeterminant(value: Matrix4): Promise<number>;
    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static async matrixDeterminant(options: MathMatrixDeterminantOptions): Promise<number>;
    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static async matrixDeterminant(optionsOrValue?: MathMatrixDeterminantOptions | Matrix4): Promise<number> {
        const options: MathMatrixDeterminantOptions = isMathMatrixDeterminantOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathMatrixDeterminantOptions);
        return (await new MathAPI(this.configuration).matrixDeterminant(options)).value;
    }

    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static async matrixFromEuler(x: number, y: number, z: number): Promise<Matrix4>;
    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static async matrixFromEuler(options: MathMatrixFromEulerOptions): Promise<Matrix4>;
    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static async matrixFromEuler(optionsOrX?: MathMatrixFromEulerOptions | number, y?: number, z?: number): Promise<Matrix4> {
        const options: MathMatrixFromEulerOptions = isMathMatrixFromEulerOptions(optionsOrX)
            ? optionsOrX
            : ({ x: optionsOrX, y: y, z: z } as MathMatrixFromEulerOptions);
        return (await new MathAPI(this.configuration).matrixFromEuler(options)).value;
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async matrixFromQuaternion(quaternion: Quaternion): Promise<Matrix4>;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async matrixFromQuaternion(options: MathMatrixFromQuaternionOptions): Promise<Matrix4>;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async matrixFromQuaternion(optionsOrQuaternion?: MathMatrixFromQuaternionOptions | Quaternion): Promise<Matrix4> {
        const options: MathMatrixFromQuaternionOptions = isMathMatrixFromQuaternionOptions(optionsOrQuaternion)
            ? optionsOrQuaternion
            : ({ quaternion: optionsOrQuaternion } as MathMatrixFromQuaternionOptions);
        return (await new MathAPI(this.configuration).matrixFromQuaternion(options)).value;
    }

    /**
     * Return the 4x4 identity matrix.
     *
     * @returns Return the 4x4 identity matrix.
     */
    static async matrixIdentity(): Promise<Matrix4> {
        return (await new MathAPI(this.configuration).matrixIdentity({})).value;
    }

    /**
     * Build a right-handed look-at view matrix.
     *
     * @param eye The eye position.
     * @param target The look-at target.
     * @param up The up vector.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static async matrixLookAt(eye: Vector3, target: Vector3, up: Vector3): Promise<Matrix4>;
    /**
     * Build a right-handed look-at view matrix.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static async matrixLookAt(options: MathMatrixLookAtOptions): Promise<Matrix4>;
    /**
     * Build a right-handed look-at view matrix.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static async matrixLookAt(optionsOrEye?: MathMatrixLookAtOptions | Vector3, target?: Vector3, up?: Vector3): Promise<Matrix4> {
        const options: MathMatrixLookAtOptions = isMathMatrixLookAtOptions(optionsOrEye)
            ? optionsOrEye
            : ({ eye: optionsOrEye, target: target, up: up } as MathMatrixLookAtOptions);
        return (await new MathAPI(this.configuration).matrixLookAt(options)).value;
    }

    /**
     * Multiply two 4x4 matrices.
     *
     * @param a The left matrix.
     * @param b The right matrix.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static async matrixMultiply(a: Matrix4, b: Matrix4): Promise<Matrix4>;
    /**
     * Multiply two 4x4 matrices.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static async matrixMultiply(options: MathMatrixMultiplyOptions): Promise<Matrix4>;
    /**
     * Multiply two 4x4 matrices.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static async matrixMultiply(optionsOrA?: MathMatrixMultiplyOptions | Matrix4, b?: Matrix4): Promise<Matrix4> {
        const options: MathMatrixMultiplyOptions = isMathMatrixMultiplyOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathMatrixMultiplyOptions);
        return (await new MathAPI(this.configuration).matrixMultiply(options)).value;
    }

    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param left The left clip plane.
     * @param right The right clip plane.
     * @param bottom The bottom clip plane.
     * @param top The top clip plane.
     * @param near The near clip distance.
     * @param far The far clip distance.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static async matrixOrthographic(left: number, right: number, bottom: number, top: number, near: number, far: number): Promise<Matrix4>;
    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static async matrixOrthographic(options: MathMatrixOrthographicOptions): Promise<Matrix4>;
    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static async matrixOrthographic(optionsOrLeft?: MathMatrixOrthographicOptions | number, right?: number, bottom?: number, top?: number, near?: number, far?: number): Promise<Matrix4> {
        const options: MathMatrixOrthographicOptions = isMathMatrixOrthographicOptions(optionsOrLeft)
            ? optionsOrLeft
            : ({ left: optionsOrLeft, right: right, bottom: bottom, top: top, near: near, far: far } as MathMatrixOrthographicOptions);
        return (await new MathAPI(this.configuration).matrixOrthographic(options)).value;
    }

    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param fovY The vertical field of view in radians.
     * @param aspect The aspect ratio (width / height).
     * @param near The near clip distance.
     * @param far The far clip distance.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static async matrixPerspective(fovY: number, aspect: number, near: number, far: number): Promise<Matrix4>;
    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static async matrixPerspective(options: MathMatrixPerspectiveOptions): Promise<Matrix4>;
    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static async matrixPerspective(optionsOrFovY?: MathMatrixPerspectiveOptions | number, aspect?: number, near?: number, far?: number): Promise<Matrix4> {
        const options: MathMatrixPerspectiveOptions = isMathMatrixPerspectiveOptions(optionsOrFovY)
            ? optionsOrFovY
            : ({ fovY: optionsOrFovY, aspect: aspect, near: near, far: far } as MathMatrixPerspectiveOptions);
        return (await new MathAPI(this.configuration).matrixPerspective(options)).value;
    }

    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static async matrixRotationX(angle: number): Promise<Matrix4>;
    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static async matrixRotationX(options: MathMatrixRotationXOptions): Promise<Matrix4>;
    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static async matrixRotationX(optionsOrAngle?: MathMatrixRotationXOptions | number): Promise<Matrix4> {
        const options: MathMatrixRotationXOptions = isMathMatrixRotationXOptions(optionsOrAngle)
            ? optionsOrAngle
            : ({ angle: optionsOrAngle } as MathMatrixRotationXOptions);
        return (await new MathAPI(this.configuration).matrixRotationX(options)).value;
    }

    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static async matrixRotationY(angle: number): Promise<Matrix4>;
    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static async matrixRotationY(options: MathMatrixRotationYOptions): Promise<Matrix4>;
    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static async matrixRotationY(optionsOrAngle?: MathMatrixRotationYOptions | number): Promise<Matrix4> {
        const options: MathMatrixRotationYOptions = isMathMatrixRotationYOptions(optionsOrAngle)
            ? optionsOrAngle
            : ({ angle: optionsOrAngle } as MathMatrixRotationYOptions);
        return (await new MathAPI(this.configuration).matrixRotationY(options)).value;
    }

    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static async matrixRotationZ(angle: number): Promise<Matrix4>;
    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static async matrixRotationZ(options: MathMatrixRotationZOptions): Promise<Matrix4>;
    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static async matrixRotationZ(optionsOrAngle?: MathMatrixRotationZOptions | number): Promise<Matrix4> {
        const options: MathMatrixRotationZOptions = isMathMatrixRotationZOptions(optionsOrAngle)
            ? optionsOrAngle
            : ({ angle: optionsOrAngle } as MathMatrixRotationZOptions);
        return (await new MathAPI(this.configuration).matrixRotationZ(options)).value;
    }

    /**
     * Build a scale matrix.
     *
     * @param scale The per-axis scale.
     *
     * @returns Build a scale matrix.
     */
    static async matrixScale(scale: Vector3): Promise<Matrix4>;
    /**
     * Build a scale matrix.
     *
     * @param options Build a scale matrix.
     *
     * @returns Build a scale matrix.
     */
    static async matrixScale(options: MathMatrixScaleOptions): Promise<Matrix4>;
    /**
     * Build a scale matrix.
     *
     * @param options Build a scale matrix.
     *
     * @returns Build a scale matrix.
     */
    static async matrixScale(optionsOrScale?: MathMatrixScaleOptions | Vector3): Promise<Matrix4> {
        const options: MathMatrixScaleOptions = isMathMatrixScaleOptions(optionsOrScale)
            ? optionsOrScale
            : ({ scale: optionsOrScale } as MathMatrixScaleOptions);
        return (await new MathAPI(this.configuration).matrixScale(options)).value;
    }

    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param point The point to transform.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static async matrixTransformPoint(matrix: Matrix4, point: Vector3): Promise<Vector3>;
    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static async matrixTransformPoint(options: MathMatrixTransformPointOptions): Promise<Vector3>;
    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static async matrixTransformPoint(optionsOrMatrix?: MathMatrixTransformPointOptions | Matrix4, point?: Vector3): Promise<Vector3> {
        const options: MathMatrixTransformPointOptions = isMathMatrixTransformPointOptions(optionsOrMatrix)
            ? optionsOrMatrix
            : ({ matrix: optionsOrMatrix, point: point } as MathMatrixTransformPointOptions);
        return (await new MathAPI(this.configuration).matrixTransformPoint(options)).value;
    }

    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param vector The vector to transform.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static async matrixTransformVector(matrix: Matrix4, vector: Vector4): Promise<Vector4>;
    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static async matrixTransformVector(options: MathMatrixTransformVectorOptions): Promise<Vector4>;
    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static async matrixTransformVector(optionsOrMatrix?: MathMatrixTransformVectorOptions | Matrix4, vector?: Vector4): Promise<Vector4> {
        const options: MathMatrixTransformVectorOptions = isMathMatrixTransformVectorOptions(optionsOrMatrix)
            ? optionsOrMatrix
            : ({ matrix: optionsOrMatrix, vector: vector } as MathMatrixTransformVectorOptions);
        return (await new MathAPI(this.configuration).matrixTransformVector(options)).value;
    }

    /**
     * Build a translation matrix.
     *
     * @param translation The translation vector.
     *
     * @returns Build a translation matrix.
     */
    static async matrixTranslation(translation: Vector3): Promise<Matrix4>;
    /**
     * Build a translation matrix.
     *
     * @param options Build a translation matrix.
     *
     * @returns Build a translation matrix.
     */
    static async matrixTranslation(options: MathMatrixTranslationOptions): Promise<Matrix4>;
    /**
     * Build a translation matrix.
     *
     * @param options Build a translation matrix.
     *
     * @returns Build a translation matrix.
     */
    static async matrixTranslation(optionsOrTranslation?: MathMatrixTranslationOptions | Vector3): Promise<Matrix4> {
        const options: MathMatrixTranslationOptions = isMathMatrixTranslationOptions(optionsOrTranslation)
            ? optionsOrTranslation
            : ({ translation: optionsOrTranslation } as MathMatrixTranslationOptions);
        return (await new MathAPI(this.configuration).matrixTranslation(options)).value;
    }

    /**
     * Transpose a 4x4 matrix.
     *
     * @param value The matrix to transpose.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static async matrixTranspose(value: Matrix4): Promise<Matrix4>;
    /**
     * Transpose a 4x4 matrix.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static async matrixTranspose(options: MathMatrixTransposeOptions): Promise<Matrix4>;
    /**
     * Transpose a 4x4 matrix.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static async matrixTranspose(optionsOrValue?: MathMatrixTransposeOptions | Matrix4): Promise<Matrix4> {
        const options: MathMatrixTransposeOptions = isMathMatrixTransposeOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathMatrixTransposeOptions);
        return (await new MathAPI(this.configuration).matrixTranspose(options)).value;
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
    static async max(optionsOrA?: MathMaxOptions | number, b?: number): Promise<number> {
        const options: MathMaxOptions = isMathMaxOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathMaxOptions);
        return (await new MathAPI(this.configuration).max(options)).value;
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
    static async min(optionsOrA?: MathMinOptions | number, b?: number): Promise<number> {
        const options: MathMinOptions = isMathMinOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathMinOptions);
        return (await new MathAPI(this.configuration).min(options)).value;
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
    static async pow(optionsOrA?: MathPowOptions | number, b?: number): Promise<number> {
        const options: MathPowOptions = isMathPowOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathPowOptions);
        return (await new MathAPI(this.configuration).pow(options)).value;
    }

    /**
     * Return the conjugate of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @returns Return the conjugate of a quaternion.
     */
    static async quaternionConjugate(quaternion: Quaternion): Promise<Quaternion>;
    /**
     * Return the conjugate of a quaternion.
     *
     * @param options Return the conjugate of a quaternion.
     *
     * @returns Return the conjugate of a quaternion.
     */
    static async quaternionConjugate(options: MathQuaternionConjugateOptions): Promise<Quaternion>;
    /**
     * Return the conjugate of a quaternion.
     *
     * @param options Return the conjugate of a quaternion.
     *
     * @returns Return the conjugate of a quaternion.
     */
    static async quaternionConjugate(optionsOrQuaternion?: MathQuaternionConjugateOptions | Quaternion): Promise<Quaternion> {
        const options: MathQuaternionConjugateOptions = isMathQuaternionConjugateOptions(optionsOrQuaternion)
            ? optionsOrQuaternion
            : ({ quaternion: optionsOrQuaternion } as MathQuaternionConjugateOptions);
        return (await new MathAPI(this.configuration).quaternionConjugate(options)).value;
    }

    /**
     * Compute the dot product of two quaternions.
     *
     * @param a The first quaternion.
     * @param b The second quaternion.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static async quaternionDot(a: Quaternion, b: Quaternion): Promise<number>;
    /**
     * Compute the dot product of two quaternions.
     *
     * @param options Compute the dot product of two quaternions.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static async quaternionDot(options: MathQuaternionDotOptions): Promise<number>;
    /**
     * Compute the dot product of two quaternions.
     *
     * @param options Compute the dot product of two quaternions.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static async quaternionDot(optionsOrA?: MathQuaternionDotOptions | Quaternion, b?: Quaternion): Promise<number> {
        const options: MathQuaternionDotOptions = isMathQuaternionDotOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathQuaternionDotOptions);
        return (await new MathAPI(this.configuration).quaternionDot(options)).value;
    }

    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param axis The rotation axis.
     * @param angle The rotation angle in radians.
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static async quaternionFromAxisAngle(axis: Vector3, angle: number): Promise<Quaternion>;
    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param options Build a quaternion from an axis and an angle (radians).
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static async quaternionFromAxisAngle(options: MathQuaternionFromAxisAngleOptions): Promise<Quaternion>;
    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param options Build a quaternion from an axis and an angle (radians).
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static async quaternionFromAxisAngle(optionsOrAxis?: MathQuaternionFromAxisAngleOptions | Vector3, angle?: number): Promise<Quaternion> {
        const options: MathQuaternionFromAxisAngleOptions = isMathQuaternionFromAxisAngleOptions(optionsOrAxis)
            ? optionsOrAxis
            : ({ axis: optionsOrAxis, angle: angle } as MathQuaternionFromAxisAngleOptions);
        return (await new MathAPI(this.configuration).quaternionFromAxisAngle(options)).value;
    }

    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @returns Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    static async quaternionFromEuler(x: number, y: number, z: number): Promise<Quaternion>;
    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    static async quaternionFromEuler(options: MathQuaternionFromEulerOptions): Promise<Quaternion>;
    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    static async quaternionFromEuler(optionsOrX?: MathQuaternionFromEulerOptions | number, y?: number, z?: number): Promise<Quaternion> {
        const options: MathQuaternionFromEulerOptions = isMathQuaternionFromEulerOptions(optionsOrX)
            ? optionsOrX
            : ({ x: optionsOrX, y: y, z: z } as MathQuaternionFromEulerOptions);
        return (await new MathAPI(this.configuration).quaternionFromEuler(options)).value;
    }

    /**
     * Return the identity quaternion.
     *
     * @returns Return the identity quaternion.
     */
    static async quaternionIdentity(): Promise<Quaternion> {
        return (await new MathAPI(this.configuration).quaternionIdentity({})).value;
    }

    /**
     * Return the length of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static async quaternionLength(quaternion: Quaternion): Promise<number>;
    /**
     * Return the length of a quaternion.
     *
     * @param options Return the length of a quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static async quaternionLength(options: MathQuaternionLengthOptions): Promise<number>;
    /**
     * Return the length of a quaternion.
     *
     * @param options Return the length of a quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static async quaternionLength(optionsOrQuaternion?: MathQuaternionLengthOptions | Quaternion): Promise<number> {
        const options: MathQuaternionLengthOptions = isMathQuaternionLengthOptions(optionsOrQuaternion)
            ? optionsOrQuaternion
            : ({ quaternion: optionsOrQuaternion } as MathQuaternionLengthOptions);
        return (await new MathAPI(this.configuration).quaternionLength(options)).value;
    }

    /**
     * Multiply two quaternions.
     *
     * @param a The left quaternion.
     * @param b The right quaternion.
     *
     * @returns Multiply two quaternions.
     */
    static async quaternionMultiply(a: Quaternion, b: Quaternion): Promise<Quaternion>;
    /**
     * Multiply two quaternions.
     *
     * @param options Multiply two quaternions.
     *
     * @returns Multiply two quaternions.
     */
    static async quaternionMultiply(options: MathQuaternionMultiplyOptions): Promise<Quaternion>;
    /**
     * Multiply two quaternions.
     *
     * @param options Multiply two quaternions.
     *
     * @returns Multiply two quaternions.
     */
    static async quaternionMultiply(optionsOrA?: MathQuaternionMultiplyOptions | Quaternion, b?: Quaternion): Promise<Quaternion> {
        const options: MathQuaternionMultiplyOptions = isMathQuaternionMultiplyOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathQuaternionMultiplyOptions);
        return (await new MathAPI(this.configuration).quaternionMultiply(options)).value;
    }

    /**
     * Normalize a quaternion to unit length.
     *
     * @param quaternion The quaternion to normalize.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static async quaternionNormalize(quaternion: Quaternion): Promise<Quaternion>;
    /**
     * Normalize a quaternion to unit length.
     *
     * @param options Normalize a quaternion to unit length.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static async quaternionNormalize(options: MathQuaternionNormalizeOptions): Promise<Quaternion>;
    /**
     * Normalize a quaternion to unit length.
     *
     * @param options Normalize a quaternion to unit length.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static async quaternionNormalize(optionsOrQuaternion?: MathQuaternionNormalizeOptions | Quaternion): Promise<Quaternion> {
        const options: MathQuaternionNormalizeOptions = isMathQuaternionNormalizeOptions(optionsOrQuaternion)
            ? optionsOrQuaternion
            : ({ quaternion: optionsOrQuaternion } as MathQuaternionNormalizeOptions);
        return (await new MathAPI(this.configuration).quaternionNormalize(options)).value;
    }

    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param quaternion The rotation quaternion.
     * @param vector The vector to rotate.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static async quaternionRotateVector(quaternion: Quaternion, vector: Vector3): Promise<Vector3>;
    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param options Rotate a 3D vector by a quaternion.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static async quaternionRotateVector(options: MathQuaternionRotateVectorOptions): Promise<Vector3>;
    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param options Rotate a 3D vector by a quaternion.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static async quaternionRotateVector(optionsOrQuaternion?: MathQuaternionRotateVectorOptions | Quaternion, vector?: Vector3): Promise<Vector3> {
        const options: MathQuaternionRotateVectorOptions = isMathQuaternionRotateVectorOptions(optionsOrQuaternion)
            ? optionsOrQuaternion
            : ({ quaternion: optionsOrQuaternion, vector: vector } as MathQuaternionRotateVectorOptions);
        return (await new MathAPI(this.configuration).quaternionRotateVector(options)).value;
    }

    /**
     * Spherically interpolate between two quaternions.
     *
     * @param a The quaternion at `t = 0`.
     * @param b The quaternion at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Spherically interpolate between two quaternions.
     */
    static async quaternionSlerp(a: Quaternion, b: Quaternion, t: number): Promise<Quaternion>;
    /**
     * Spherically interpolate between two quaternions.
     *
     * @param options Spherically interpolate between two quaternions.
     *
     * @returns Spherically interpolate between two quaternions.
     */
    static async quaternionSlerp(options: MathQuaternionSlerpOptions): Promise<Quaternion>;
    /**
     * Spherically interpolate between two quaternions.
     *
     * @param options Spherically interpolate between two quaternions.
     *
     * @returns Spherically interpolate between two quaternions.
     */
    static async quaternionSlerp(optionsOrA?: MathQuaternionSlerpOptions | Quaternion, b?: Quaternion, t?: number): Promise<Quaternion> {
        const options: MathQuaternionSlerpOptions = isMathQuaternionSlerpOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b, t: t } as MathQuaternionSlerpOptions);
        return (await new MathAPI(this.configuration).quaternionSlerp(options)).value;
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async quaternionToMatrix(quaternion: Quaternion): Promise<Matrix4>;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async quaternionToMatrix(options: MathQuaternionToMatrixOptions): Promise<Matrix4>;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async quaternionToMatrix(optionsOrQuaternion?: MathQuaternionToMatrixOptions | Quaternion): Promise<Matrix4> {
        const options: MathQuaternionToMatrixOptions = isMathQuaternionToMatrixOptions(optionsOrQuaternion)
            ? optionsOrQuaternion
            : ({ quaternion: optionsOrQuaternion } as MathQuaternionToMatrixOptions);
        return (await new MathAPI(this.configuration).quaternionToMatrix(options)).value;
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
    static async radians(optionsOrDegrees?: MathRadiansOptions | number): Promise<number> {
        const options: MathRadiansOptions = isMathRadiansOptions(optionsOrDegrees)
            ? optionsOrDegrees
            : ({ degrees: optionsOrDegrees } as MathRadiansOptions);
        return (await new MathAPI(this.configuration).radians(options)).value;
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
    static async round(optionsOrValue?: MathRoundOptions | number): Promise<number> {
        const options: MathRoundOptions = isMathRoundOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathRoundOptions);
        return (await new MathAPI(this.configuration).round(options)).value;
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
    static async roundTo(optionsOrValue?: MathRoundToOptions | number, digits?: number): Promise<number> {
        const options: MathRoundToOptions = isMathRoundToOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue, digits: digits } as MathRoundToOptions);
        return (await new MathAPI(this.configuration).roundTo(options)).value;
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
    static async sign(optionsOrValue?: MathSignOptions | number): Promise<number> {
        const options: MathSignOptions = isMathSignOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathSignOptions);
        return (await new MathAPI(this.configuration).sign(options)).value;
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
    static async sin(optionsOrValue?: MathSinOptions | number): Promise<number> {
        const options: MathSinOptions = isMathSinOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathSinOptions);
        return (await new MathAPI(this.configuration).sin(options)).value;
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
    static async smoothstep(optionsOrEdge0?: MathSmoothstepOptions | number, edge1?: number, x?: number): Promise<number> {
        const options: MathSmoothstepOptions = isMathSmoothstepOptions(optionsOrEdge0)
            ? optionsOrEdge0
            : ({ edge0: optionsOrEdge0, edge1: edge1, x: x } as MathSmoothstepOptions);
        return (await new MathAPI(this.configuration).smoothstep(options)).value;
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
    static async sqrt(optionsOrValue?: MathSqrtOptions | number): Promise<number> {
        const options: MathSqrtOptions = isMathSqrtOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathSqrtOptions);
        return (await new MathAPI(this.configuration).sqrt(options)).value;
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
    static async tan(optionsOrValue?: MathTanOptions | number): Promise<number> {
        const options: MathTanOptions = isMathTanOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathTanOptions);
        return (await new MathAPI(this.configuration).tan(options)).value;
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
    static async trunc(optionsOrValue?: MathTruncOptions | number): Promise<number> {
        const options: MathTruncOptions = isMathTruncOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathTruncOptions);
        return (await new MathAPI(this.configuration).trunc(options)).value;
    }

    /**
     * Add two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Add two 2D vectors.
     */
    static async vec2Add(a: Vector2, b: Vector2): Promise<Vector2>;
    /**
     * Add two 2D vectors.
     *
     * @param options Add two 2D vectors.
     *
     * @returns Add two 2D vectors.
     */
    static async vec2Add(options: MathVec2AddOptions): Promise<Vector2>;
    /**
     * Add two 2D vectors.
     *
     * @param options Add two 2D vectors.
     *
     * @returns Add two 2D vectors.
     */
    static async vec2Add(optionsOrA?: MathVec2AddOptions | Vector2, b?: Vector2): Promise<Vector2> {
        const options: MathVec2AddOptions = isMathVec2AddOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec2AddOptions);
        return (await new MathAPI(this.configuration).vec2Add(options)).value;
    }

    /**
     * Return the distance between two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static async vec2Distance(a: Vector2, b: Vector2): Promise<Vector2>;
    /**
     * Return the distance between two 2D vectors.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static async vec2Distance(options: MathVec2DistanceOptions): Promise<Vector2>;
    /**
     * Return the distance between two 2D vectors.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static async vec2Distance(optionsOrA?: MathVec2DistanceOptions | Vector2, b?: Vector2): Promise<Vector2> {
        const options: MathVec2DistanceOptions = isMathVec2DistanceOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec2DistanceOptions);
        return (await new MathAPI(this.configuration).vec2Distance(options)).value;
    }

    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static async vec2Dot(a: Vector2, b: Vector2): Promise<Vector2>;
    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static async vec2Dot(options: MathVec2DotOptions): Promise<Vector2>;
    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static async vec2Dot(optionsOrA?: MathVec2DotOptions | Vector2, b?: Vector2): Promise<Vector2> {
        const options: MathVec2DotOptions = isMathVec2DotOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec2DotOptions);
        return (await new MathAPI(this.configuration).vec2Dot(options)).value;
    }

    /**
     * Return the length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static async vec2Length(value: Vector2): Promise<Vector2>;
    /**
     * Return the length of a 2D vector.
     *
     * @param options Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static async vec2Length(options: MathVec2LengthOptions): Promise<Vector2>;
    /**
     * Return the length of a 2D vector.
     *
     * @param options Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static async vec2Length(optionsOrValue?: MathVec2LengthOptions | Vector2): Promise<Vector2> {
        const options: MathVec2LengthOptions = isMathVec2LengthOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec2LengthOptions);
        return (await new MathAPI(this.configuration).vec2Length(options)).value;
    }

    /**
     * Return the squared length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static async vec2LengthSquared(value: Vector2): Promise<Vector2>;
    /**
     * Return the squared length of a 2D vector.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static async vec2LengthSquared(options: MathVec2LengthSquaredOptions): Promise<Vector2>;
    /**
     * Return the squared length of a 2D vector.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static async vec2LengthSquared(optionsOrValue?: MathVec2LengthSquaredOptions | Vector2): Promise<Vector2> {
        const options: MathVec2LengthSquaredOptions = isMathVec2LengthSquaredOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec2LengthSquaredOptions);
        return (await new MathAPI(this.configuration).vec2LengthSquared(options)).value;
    }

    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static async vec2Lerp(a: Vector2, b: Vector2, t: number): Promise<Vector2>;
    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static async vec2Lerp(options: MathVec2LerpOptions): Promise<Vector2>;
    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static async vec2Lerp(optionsOrA?: MathVec2LerpOptions | Vector2, b?: Vector2, t?: number): Promise<Vector2> {
        const options: MathVec2LerpOptions = isMathVec2LerpOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b, t: t } as MathVec2LerpOptions);
        return (await new MathAPI(this.configuration).vec2Lerp(options)).value;
    }

    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static async vec2Max(a: Vector2, b: Vector2): Promise<Vector2>;
    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static async vec2Max(options: MathVec2MaxOptions): Promise<Vector2>;
    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static async vec2Max(optionsOrA?: MathVec2MaxOptions | Vector2, b?: Vector2): Promise<Vector2> {
        const options: MathVec2MaxOptions = isMathVec2MaxOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec2MaxOptions);
        return (await new MathAPI(this.configuration).vec2Max(options)).value;
    }

    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static async vec2Min(a: Vector2, b: Vector2): Promise<Vector2>;
    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static async vec2Min(options: MathVec2MinOptions): Promise<Vector2>;
    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static async vec2Min(optionsOrA?: MathVec2MinOptions | Vector2, b?: Vector2): Promise<Vector2> {
        const options: MathVec2MinOptions = isMathVec2MinOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec2MinOptions);
        return (await new MathAPI(this.configuration).vec2Min(options)).value;
    }

    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static async vec2Multiply(a: Vector2, b: Vector2): Promise<Vector2>;
    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static async vec2Multiply(options: MathVec2MultiplyOptions): Promise<Vector2>;
    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static async vec2Multiply(optionsOrA?: MathVec2MultiplyOptions | Vector2, b?: Vector2): Promise<Vector2> {
        const options: MathVec2MultiplyOptions = isMathVec2MultiplyOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec2MultiplyOptions);
        return (await new MathAPI(this.configuration).vec2Multiply(options)).value;
    }

    /**
     * Negate a 2D vector.
     *
     * @param value The vector to negate.
     *
     * @returns Negate a 2D vector.
     */
    static async vec2Negate(value: Vector2): Promise<Vector2>;
    /**
     * Negate a 2D vector.
     *
     * @param options Negate a 2D vector.
     *
     * @returns Negate a 2D vector.
     */
    static async vec2Negate(options: MathVec2NegateOptions): Promise<Vector2>;
    /**
     * Negate a 2D vector.
     *
     * @param options Negate a 2D vector.
     *
     * @returns Negate a 2D vector.
     */
    static async vec2Negate(optionsOrValue?: MathVec2NegateOptions | Vector2): Promise<Vector2> {
        const options: MathVec2NegateOptions = isMathVec2NegateOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec2NegateOptions);
        return (await new MathAPI(this.configuration).vec2Negate(options)).value;
    }

    /**
     * Normalize a 2D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static async vec2Normalize(value: Vector2): Promise<Vector2>;
    /**
     * Normalize a 2D vector to unit length.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static async vec2Normalize(options: MathVec2NormalizeOptions): Promise<Vector2>;
    /**
     * Normalize a 2D vector to unit length.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static async vec2Normalize(optionsOrValue?: MathVec2NormalizeOptions | Vector2): Promise<Vector2> {
        const options: MathVec2NormalizeOptions = isMathVec2NormalizeOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec2NormalizeOptions);
        return (await new MathAPI(this.configuration).vec2Normalize(options)).value;
    }

    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param value The input vector.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static async vec2Perpendicular(value: Vector2): Promise<Vector2>;
    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static async vec2Perpendicular(options: MathVec2PerpendicularOptions): Promise<Vector2>;
    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static async vec2Perpendicular(optionsOrValue?: MathVec2PerpendicularOptions | Vector2): Promise<Vector2> {
        const options: MathVec2PerpendicularOptions = isMathVec2PerpendicularOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec2PerpendicularOptions);
        return (await new MathAPI(this.configuration).vec2Perpendicular(options)).value;
    }

    /**
     * Reflect a 2D vector about a normal.
     *
     * @param vector The vector to reflect.
     * @param normal The reflection normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static async vec2Reflect(vector: Vector2, normal: Vector2): Promise<Vector2>;
    /**
     * Reflect a 2D vector about a normal.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static async vec2Reflect(options: MathVec2ReflectOptions): Promise<Vector2>;
    /**
     * Reflect a 2D vector about a normal.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static async vec2Reflect(optionsOrVector?: MathVec2ReflectOptions | Vector2, normal?: Vector2): Promise<Vector2> {
        const options: MathVec2ReflectOptions = isMathVec2ReflectOptions(optionsOrVector)
            ? optionsOrVector
            : ({ vector: optionsOrVector, normal: normal } as MathVec2ReflectOptions);
        return (await new MathAPI(this.configuration).vec2Reflect(options)).value;
    }

    /**
     * Scale a 2D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static async vec2Scale(value: Vector2, factor: number): Promise<Vector2>;
    /**
     * Scale a 2D vector by a scalar.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static async vec2Scale(options: MathVec2ScaleOptions): Promise<Vector2>;
    /**
     * Scale a 2D vector by a scalar.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static async vec2Scale(optionsOrValue?: MathVec2ScaleOptions | Vector2, factor?: number): Promise<Vector2> {
        const options: MathVec2ScaleOptions = isMathVec2ScaleOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue, factor: factor } as MathVec2ScaleOptions);
        return (await new MathAPI(this.configuration).vec2Scale(options)).value;
    }

    /**
     * Subtract two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Subtract two 2D vectors.
     */
    static async vec2Subtract(a: Vector2, b: Vector2): Promise<Vector2>;
    /**
     * Subtract two 2D vectors.
     *
     * @param options Subtract two 2D vectors.
     *
     * @returns Subtract two 2D vectors.
     */
    static async vec2Subtract(options: MathVec2SubtractOptions): Promise<Vector2>;
    /**
     * Subtract two 2D vectors.
     *
     * @param options Subtract two 2D vectors.
     *
     * @returns Subtract two 2D vectors.
     */
    static async vec2Subtract(optionsOrA?: MathVec2SubtractOptions | Vector2, b?: Vector2): Promise<Vector2> {
        const options: MathVec2SubtractOptions = isMathVec2SubtractOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec2SubtractOptions);
        return (await new MathAPI(this.configuration).vec2Subtract(options)).value;
    }

    /**
     * Add two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Add two 3D vectors.
     */
    static async vec3Add(a: Vector3, b: Vector3): Promise<Vector3>;
    /**
     * Add two 3D vectors.
     *
     * @param options Add two 3D vectors.
     *
     * @returns Add two 3D vectors.
     */
    static async vec3Add(options: MathVec3AddOptions): Promise<Vector3>;
    /**
     * Add two 3D vectors.
     *
     * @param options Add two 3D vectors.
     *
     * @returns Add two 3D vectors.
     */
    static async vec3Add(optionsOrA?: MathVec3AddOptions | Vector3, b?: Vector3): Promise<Vector3> {
        const options: MathVec3AddOptions = isMathVec3AddOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec3AddOptions);
        return (await new MathAPI(this.configuration).vec3Add(options)).value;
    }

    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static async vec3Cross(a: Vector3, b: Vector3): Promise<Vector3>;
    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static async vec3Cross(options: MathVec3CrossOptions): Promise<Vector3>;
    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static async vec3Cross(optionsOrA?: MathVec3CrossOptions | Vector3, b?: Vector3): Promise<Vector3> {
        const options: MathVec3CrossOptions = isMathVec3CrossOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec3CrossOptions);
        return (await new MathAPI(this.configuration).vec3Cross(options)).value;
    }

    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static async vec3Dot(a: Vector3, b: Vector3): Promise<Vector3>;
    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static async vec3Dot(options: MathVec3DotOptions): Promise<Vector3>;
    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static async vec3Dot(optionsOrA?: MathVec3DotOptions | Vector3, b?: Vector3): Promise<Vector3> {
        const options: MathVec3DotOptions = isMathVec3DotOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec3DotOptions);
        return (await new MathAPI(this.configuration).vec3Dot(options)).value;
    }

    /**
     * Return the length of a 3D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static async vec3Length(value: Vector3): Promise<Vector3>;
    /**
     * Return the length of a 3D vector.
     *
     * @param options Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static async vec3Length(options: MathVec3LengthOptions): Promise<Vector3>;
    /**
     * Return the length of a 3D vector.
     *
     * @param options Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static async vec3Length(optionsOrValue?: MathVec3LengthOptions | Vector3): Promise<Vector3> {
        const options: MathVec3LengthOptions = isMathVec3LengthOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec3LengthOptions);
        return (await new MathAPI(this.configuration).vec3Length(options)).value;
    }

    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static async vec3Lerp(a: Vector3, b: Vector3, t: number): Promise<Vector3>;
    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static async vec3Lerp(options: MathVec3LerpOptions): Promise<Vector3>;
    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static async vec3Lerp(optionsOrA?: MathVec3LerpOptions | Vector3, b?: Vector3, t?: number): Promise<Vector3> {
        const options: MathVec3LerpOptions = isMathVec3LerpOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b, t: t } as MathVec3LerpOptions);
        return (await new MathAPI(this.configuration).vec3Lerp(options)).value;
    }

    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static async vec3Multiply(a: Vector3, b: Vector3): Promise<Vector3>;
    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static async vec3Multiply(options: MathVec3MultiplyOptions): Promise<Vector3>;
    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static async vec3Multiply(optionsOrA?: MathVec3MultiplyOptions | Vector3, b?: Vector3): Promise<Vector3> {
        const options: MathVec3MultiplyOptions = isMathVec3MultiplyOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec3MultiplyOptions);
        return (await new MathAPI(this.configuration).vec3Multiply(options)).value;
    }

    /**
     * Negate a 3D vector.
     *
     * @param value The vector to negate.
     *
     * @returns Negate a 3D vector.
     */
    static async vec3Negate(value: Vector3): Promise<Vector3>;
    /**
     * Negate a 3D vector.
     *
     * @param options Negate a 3D vector.
     *
     * @returns Negate a 3D vector.
     */
    static async vec3Negate(options: MathVec3NegateOptions): Promise<Vector3>;
    /**
     * Negate a 3D vector.
     *
     * @param options Negate a 3D vector.
     *
     * @returns Negate a 3D vector.
     */
    static async vec3Negate(optionsOrValue?: MathVec3NegateOptions | Vector3): Promise<Vector3> {
        const options: MathVec3NegateOptions = isMathVec3NegateOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec3NegateOptions);
        return (await new MathAPI(this.configuration).vec3Negate(options)).value;
    }

    /**
     * Normalize a 3D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static async vec3Normalize(value: Vector3): Promise<Vector3>;
    /**
     * Normalize a 3D vector to unit length.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static async vec3Normalize(options: MathVec3NormalizeOptions): Promise<Vector3>;
    /**
     * Normalize a 3D vector to unit length.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static async vec3Normalize(optionsOrValue?: MathVec3NormalizeOptions | Vector3): Promise<Vector3> {
        const options: MathVec3NormalizeOptions = isMathVec3NormalizeOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec3NormalizeOptions);
        return (await new MathAPI(this.configuration).vec3Normalize(options)).value;
    }

    /**
     * Scale a 3D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static async vec3Scale(value: Vector3, factor: number): Promise<Vector3>;
    /**
     * Scale a 3D vector by a scalar.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static async vec3Scale(options: MathVec3ScaleOptions): Promise<Vector3>;
    /**
     * Scale a 3D vector by a scalar.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static async vec3Scale(optionsOrValue?: MathVec3ScaleOptions | Vector3, factor?: number): Promise<Vector3> {
        const options: MathVec3ScaleOptions = isMathVec3ScaleOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue, factor: factor } as MathVec3ScaleOptions);
        return (await new MathAPI(this.configuration).vec3Scale(options)).value;
    }

    /**
     * Subtract two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Subtract two 3D vectors.
     */
    static async vec3Subtract(a: Vector3, b: Vector3): Promise<Vector3>;
    /**
     * Subtract two 3D vectors.
     *
     * @param options Subtract two 3D vectors.
     *
     * @returns Subtract two 3D vectors.
     */
    static async vec3Subtract(options: MathVec3SubtractOptions): Promise<Vector3>;
    /**
     * Subtract two 3D vectors.
     *
     * @param options Subtract two 3D vectors.
     *
     * @returns Subtract two 3D vectors.
     */
    static async vec3Subtract(optionsOrA?: MathVec3SubtractOptions | Vector3, b?: Vector3): Promise<Vector3> {
        const options: MathVec3SubtractOptions = isMathVec3SubtractOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec3SubtractOptions);
        return (await new MathAPI(this.configuration).vec3Subtract(options)).value;
    }

    /**
     * Return the XY components of a 3D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static async vec3Xy(value: Vector3): Promise<Vector3>;
    /**
     * Return the XY components of a 3D vector.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static async vec3Xy(options: MathVec3XyOptions): Promise<Vector3>;
    /**
     * Return the XY components of a 3D vector.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static async vec3Xy(optionsOrValue?: MathVec3XyOptions | Vector3): Promise<Vector3> {
        const options: MathVec3XyOptions = isMathVec3XyOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec3XyOptions);
        return (await new MathAPI(this.configuration).vec3Xy(options)).value;
    }

    /**
     * Add two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Add two 4D vectors.
     */
    static async vec4Add(a: Vector4, b: Vector4): Promise<Vector4>;
    /**
     * Add two 4D vectors.
     *
     * @param options Add two 4D vectors.
     *
     * @returns Add two 4D vectors.
     */
    static async vec4Add(options: MathVec4AddOptions): Promise<Vector4>;
    /**
     * Add two 4D vectors.
     *
     * @param options Add two 4D vectors.
     *
     * @returns Add two 4D vectors.
     */
    static async vec4Add(optionsOrA?: MathVec4AddOptions | Vector4, b?: Vector4): Promise<Vector4> {
        const options: MathVec4AddOptions = isMathVec4AddOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec4AddOptions);
        return (await new MathAPI(this.configuration).vec4Add(options)).value;
    }

    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static async vec4Dot(a: Vector4, b: Vector4): Promise<Vector4>;
    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static async vec4Dot(options: MathVec4DotOptions): Promise<Vector4>;
    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static async vec4Dot(optionsOrA?: MathVec4DotOptions | Vector4, b?: Vector4): Promise<Vector4> {
        const options: MathVec4DotOptions = isMathVec4DotOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec4DotOptions);
        return (await new MathAPI(this.configuration).vec4Dot(options)).value;
    }

    /**
     * Return the length of a 4D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static async vec4Length(value: Vector4): Promise<Vector4>;
    /**
     * Return the length of a 4D vector.
     *
     * @param options Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static async vec4Length(options: MathVec4LengthOptions): Promise<Vector4>;
    /**
     * Return the length of a 4D vector.
     *
     * @param options Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static async vec4Length(optionsOrValue?: MathVec4LengthOptions | Vector4): Promise<Vector4> {
        const options: MathVec4LengthOptions = isMathVec4LengthOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec4LengthOptions);
        return (await new MathAPI(this.configuration).vec4Length(options)).value;
    }

    /**
     * Normalize a 4D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static async vec4Normalize(value: Vector4): Promise<Vector4>;
    /**
     * Normalize a 4D vector to unit length.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static async vec4Normalize(options: MathVec4NormalizeOptions): Promise<Vector4>;
    /**
     * Normalize a 4D vector to unit length.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static async vec4Normalize(optionsOrValue?: MathVec4NormalizeOptions | Vector4): Promise<Vector4> {
        const options: MathVec4NormalizeOptions = isMathVec4NormalizeOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as MathVec4NormalizeOptions);
        return (await new MathAPI(this.configuration).vec4Normalize(options)).value;
    }

    /**
     * Scale a 4D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static async vec4Scale(value: Vector4, factor: number): Promise<Vector4>;
    /**
     * Scale a 4D vector by a scalar.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static async vec4Scale(options: MathVec4ScaleOptions): Promise<Vector4>;
    /**
     * Scale a 4D vector by a scalar.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static async vec4Scale(optionsOrValue?: MathVec4ScaleOptions | Vector4, factor?: number): Promise<Vector4> {
        const options: MathVec4ScaleOptions = isMathVec4ScaleOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue, factor: factor } as MathVec4ScaleOptions);
        return (await new MathAPI(this.configuration).vec4Scale(options)).value;
    }

    /**
     * Subtract two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Subtract two 4D vectors.
     */
    static async vec4Subtract(a: Vector4, b: Vector4): Promise<Vector4>;
    /**
     * Subtract two 4D vectors.
     *
     * @param options Subtract two 4D vectors.
     *
     * @returns Subtract two 4D vectors.
     */
    static async vec4Subtract(options: MathVec4SubtractOptions): Promise<Vector4>;
    /**
     * Subtract two 4D vectors.
     *
     * @param options Subtract two 4D vectors.
     *
     * @returns Subtract two 4D vectors.
     */
    static async vec4Subtract(optionsOrA?: MathVec4SubtractOptions | Vector4, b?: Vector4): Promise<Vector4> {
        const options: MathVec4SubtractOptions = isMathVec4SubtractOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b } as MathVec4SubtractOptions);
        return (await new MathAPI(this.configuration).vec4Subtract(options)).value;
    }
}
