package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.MathAPI;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorName;
import moe.tochi.osbtk.model.MathAbsRequest;
import moe.tochi.osbtk.model.MathAcosRequest;
import moe.tochi.osbtk.model.MathAsinRequest;
import moe.tochi.osbtk.model.MathAtan2Request;
import moe.tochi.osbtk.model.MathAtanRequest;
import moe.tochi.osbtk.model.MathBoxCenterRequest;
import moe.tochi.osbtk.model.MathBoxContainsRequest;
import moe.tochi.osbtk.model.MathBoxFromCenterSizeRequest;
import moe.tochi.osbtk.model.MathBoxSizeRequest;
import moe.tochi.osbtk.model.MathCeilRequest;
import moe.tochi.osbtk.model.MathClamp01Request;
import moe.tochi.osbtk.model.MathClampRequest;
import moe.tochi.osbtk.model.MathColorFromHsbRequest;
import moe.tochi.osbtk.model.MathColorFromHslRequest;
import moe.tochi.osbtk.model.MathColorLerpRequest;
import moe.tochi.osbtk.model.MathColorMultiplyRgbRequest;
import moe.tochi.osbtk.model.MathColorNamedRequest;
import moe.tochi.osbtk.model.MathColorToHslRequest;
import moe.tochi.osbtk.model.MathColorToRgba8Request;
import moe.tochi.osbtk.model.MathCosRequest;
import moe.tochi.osbtk.model.MathDegreesRequest;
import moe.tochi.osbtk.model.MathExpRequest;
import moe.tochi.osbtk.model.MathFloorRequest;
import moe.tochi.osbtk.model.MathHypotRequest;
import moe.tochi.osbtk.model.MathLerpRequest;
import moe.tochi.osbtk.model.MathLog10Request;
import moe.tochi.osbtk.model.MathLog2Request;
import moe.tochi.osbtk.model.MathLogRequest;
import moe.tochi.osbtk.model.MathMapRangeRequest;
import moe.tochi.osbtk.model.MathMatrixDeterminantRequest;
import moe.tochi.osbtk.model.MathMatrixFromEulerRequest;
import moe.tochi.osbtk.model.MathMatrixFromQuaternionRequest;
import moe.tochi.osbtk.model.MathMatrixLookAtRequest;
import moe.tochi.osbtk.model.MathMatrixMultiplyRequest;
import moe.tochi.osbtk.model.MathMatrixOrthographicRequest;
import moe.tochi.osbtk.model.MathMatrixPerspectiveRequest;
import moe.tochi.osbtk.model.MathMatrixRotationXRequest;
import moe.tochi.osbtk.model.MathMatrixRotationYRequest;
import moe.tochi.osbtk.model.MathMatrixRotationZRequest;
import moe.tochi.osbtk.model.MathMatrixScaleRequest;
import moe.tochi.osbtk.model.MathMatrixTransformPointRequest;
import moe.tochi.osbtk.model.MathMatrixTransformVectorRequest;
import moe.tochi.osbtk.model.MathMatrixTranslationRequest;
import moe.tochi.osbtk.model.MathMatrixTransposeRequest;
import moe.tochi.osbtk.model.MathMaxRequest;
import moe.tochi.osbtk.model.MathMinRequest;
import moe.tochi.osbtk.model.MathPowRequest;
import moe.tochi.osbtk.model.MathQuaternionConjugateRequest;
import moe.tochi.osbtk.model.MathQuaternionDotRequest;
import moe.tochi.osbtk.model.MathQuaternionFromAxisAngleRequest;
import moe.tochi.osbtk.model.MathQuaternionFromEulerRequest;
import moe.tochi.osbtk.model.MathQuaternionLengthRequest;
import moe.tochi.osbtk.model.MathQuaternionMultiplyRequest;
import moe.tochi.osbtk.model.MathQuaternionNormalizeRequest;
import moe.tochi.osbtk.model.MathQuaternionRotateVectorRequest;
import moe.tochi.osbtk.model.MathQuaternionSlerpRequest;
import moe.tochi.osbtk.model.MathQuaternionToMatrixRequest;
import moe.tochi.osbtk.model.MathRadiansRequest;
import moe.tochi.osbtk.model.MathRoundRequest;
import moe.tochi.osbtk.model.MathRoundToRequest;
import moe.tochi.osbtk.model.MathSignRequest;
import moe.tochi.osbtk.model.MathSinRequest;
import moe.tochi.osbtk.model.MathSmoothstepRequest;
import moe.tochi.osbtk.model.MathSqrtRequest;
import moe.tochi.osbtk.model.MathTanRequest;
import moe.tochi.osbtk.model.MathTruncRequest;
import moe.tochi.osbtk.model.MathVec2AddRequest;
import moe.tochi.osbtk.model.MathVec2DistanceRequest;
import moe.tochi.osbtk.model.MathVec2DotRequest;
import moe.tochi.osbtk.model.MathVec2LengthRequest;
import moe.tochi.osbtk.model.MathVec2LengthSquaredRequest;
import moe.tochi.osbtk.model.MathVec2LerpRequest;
import moe.tochi.osbtk.model.MathVec2MaxRequest;
import moe.tochi.osbtk.model.MathVec2MinRequest;
import moe.tochi.osbtk.model.MathVec2MultiplyRequest;
import moe.tochi.osbtk.model.MathVec2NegateRequest;
import moe.tochi.osbtk.model.MathVec2NormalizeRequest;
import moe.tochi.osbtk.model.MathVec2PerpendicularRequest;
import moe.tochi.osbtk.model.MathVec2ReflectRequest;
import moe.tochi.osbtk.model.MathVec2ScaleRequest;
import moe.tochi.osbtk.model.MathVec2SubtractRequest;
import moe.tochi.osbtk.model.MathVec3AddRequest;
import moe.tochi.osbtk.model.MathVec3CrossRequest;
import moe.tochi.osbtk.model.MathVec3DotRequest;
import moe.tochi.osbtk.model.MathVec3LengthRequest;
import moe.tochi.osbtk.model.MathVec3LerpRequest;
import moe.tochi.osbtk.model.MathVec3MultiplyRequest;
import moe.tochi.osbtk.model.MathVec3NegateRequest;
import moe.tochi.osbtk.model.MathVec3NormalizeRequest;
import moe.tochi.osbtk.model.MathVec3ScaleRequest;
import moe.tochi.osbtk.model.MathVec3SubtractRequest;
import moe.tochi.osbtk.model.MathVec3XyRequest;
import moe.tochi.osbtk.model.MathVec4AddRequest;
import moe.tochi.osbtk.model.MathVec4DotRequest;
import moe.tochi.osbtk.model.MathVec4LengthRequest;
import moe.tochi.osbtk.model.MathVec4NormalizeRequest;
import moe.tochi.osbtk.model.MathVec4ScaleRequest;
import moe.tochi.osbtk.model.MathVec4SubtractRequest;
import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.Quaternion;
import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.MathAbsOptions;
import moe.tochi.osbtk.client.MathAcosOptions;
import moe.tochi.osbtk.client.MathAsinOptions;
import moe.tochi.osbtk.client.MathAtan2Options;
import moe.tochi.osbtk.client.MathAtanOptions;
import moe.tochi.osbtk.client.MathBoxCenterOptions;
import moe.tochi.osbtk.client.MathBoxContainsOptions;
import moe.tochi.osbtk.client.MathBoxFromCenterSizeOptions;
import moe.tochi.osbtk.client.MathBoxSizeOptions;
import moe.tochi.osbtk.client.MathCeilOptions;
import moe.tochi.osbtk.client.MathClamp01Options;
import moe.tochi.osbtk.client.MathClampOptions;
import moe.tochi.osbtk.client.MathColorFromHsbOptions;
import moe.tochi.osbtk.client.MathColorFromHslOptions;
import moe.tochi.osbtk.client.MathColorLerpOptions;
import moe.tochi.osbtk.client.MathColorMultiplyRgbOptions;
import moe.tochi.osbtk.client.MathColorNamedOptions;
import moe.tochi.osbtk.client.MathColorToHslOptions;
import moe.tochi.osbtk.client.MathColorToRgba8Options;
import moe.tochi.osbtk.client.MathCosOptions;
import moe.tochi.osbtk.client.MathDegreesOptions;
import moe.tochi.osbtk.client.MathExpOptions;
import moe.tochi.osbtk.client.MathFloorOptions;
import moe.tochi.osbtk.client.MathHypotOptions;
import moe.tochi.osbtk.client.MathLerpOptions;
import moe.tochi.osbtk.client.MathLog10Options;
import moe.tochi.osbtk.client.MathLog2Options;
import moe.tochi.osbtk.client.MathLogOptions;
import moe.tochi.osbtk.client.MathMapRangeOptions;
import moe.tochi.osbtk.client.MathMatrixDeterminantOptions;
import moe.tochi.osbtk.client.MathMatrixFromEulerOptions;
import moe.tochi.osbtk.client.MathMatrixFromQuaternionOptions;
import moe.tochi.osbtk.client.MathMatrixLookAtOptions;
import moe.tochi.osbtk.client.MathMatrixMultiplyOptions;
import moe.tochi.osbtk.client.MathMatrixOrthographicOptions;
import moe.tochi.osbtk.client.MathMatrixPerspectiveOptions;
import moe.tochi.osbtk.client.MathMatrixRotationXOptions;
import moe.tochi.osbtk.client.MathMatrixRotationYOptions;
import moe.tochi.osbtk.client.MathMatrixRotationZOptions;
import moe.tochi.osbtk.client.MathMatrixScaleOptions;
import moe.tochi.osbtk.client.MathMatrixTransformPointOptions;
import moe.tochi.osbtk.client.MathMatrixTransformVectorOptions;
import moe.tochi.osbtk.client.MathMatrixTranslationOptions;
import moe.tochi.osbtk.client.MathMatrixTransposeOptions;
import moe.tochi.osbtk.client.MathMaxOptions;
import moe.tochi.osbtk.client.MathMinOptions;
import moe.tochi.osbtk.client.MathPowOptions;
import moe.tochi.osbtk.client.MathQuaternionConjugateOptions;
import moe.tochi.osbtk.client.MathQuaternionDotOptions;
import moe.tochi.osbtk.client.MathQuaternionFromAxisAngleOptions;
import moe.tochi.osbtk.client.MathQuaternionFromEulerOptions;
import moe.tochi.osbtk.client.MathQuaternionLengthOptions;
import moe.tochi.osbtk.client.MathQuaternionMultiplyOptions;
import moe.tochi.osbtk.client.MathQuaternionNormalizeOptions;
import moe.tochi.osbtk.client.MathQuaternionRotateVectorOptions;
import moe.tochi.osbtk.client.MathQuaternionSlerpOptions;
import moe.tochi.osbtk.client.MathQuaternionToMatrixOptions;
import moe.tochi.osbtk.client.MathRadiansOptions;
import moe.tochi.osbtk.client.MathRoundOptions;
import moe.tochi.osbtk.client.MathRoundToOptions;
import moe.tochi.osbtk.client.MathSignOptions;
import moe.tochi.osbtk.client.MathSinOptions;
import moe.tochi.osbtk.client.MathSmoothstepOptions;
import moe.tochi.osbtk.client.MathSqrtOptions;
import moe.tochi.osbtk.client.MathTanOptions;
import moe.tochi.osbtk.client.MathTruncOptions;
import moe.tochi.osbtk.client.MathVec2AddOptions;
import moe.tochi.osbtk.client.MathVec2DistanceOptions;
import moe.tochi.osbtk.client.MathVec2DotOptions;
import moe.tochi.osbtk.client.MathVec2LengthOptions;
import moe.tochi.osbtk.client.MathVec2LengthSquaredOptions;
import moe.tochi.osbtk.client.MathVec2LerpOptions;
import moe.tochi.osbtk.client.MathVec2MaxOptions;
import moe.tochi.osbtk.client.MathVec2MinOptions;
import moe.tochi.osbtk.client.MathVec2MultiplyOptions;
import moe.tochi.osbtk.client.MathVec2NegateOptions;
import moe.tochi.osbtk.client.MathVec2NormalizeOptions;
import moe.tochi.osbtk.client.MathVec2PerpendicularOptions;
import moe.tochi.osbtk.client.MathVec2ReflectOptions;
import moe.tochi.osbtk.client.MathVec2ScaleOptions;
import moe.tochi.osbtk.client.MathVec2SubtractOptions;
import moe.tochi.osbtk.client.MathVec3AddOptions;
import moe.tochi.osbtk.client.MathVec3CrossOptions;
import moe.tochi.osbtk.client.MathVec3DotOptions;
import moe.tochi.osbtk.client.MathVec3LengthOptions;
import moe.tochi.osbtk.client.MathVec3LerpOptions;
import moe.tochi.osbtk.client.MathVec3MultiplyOptions;
import moe.tochi.osbtk.client.MathVec3NegateOptions;
import moe.tochi.osbtk.client.MathVec3NormalizeOptions;
import moe.tochi.osbtk.client.MathVec3ScaleOptions;
import moe.tochi.osbtk.client.MathVec3SubtractOptions;
import moe.tochi.osbtk.client.MathVec3XyOptions;
import moe.tochi.osbtk.client.MathVec4AddOptions;
import moe.tochi.osbtk.client.MathVec4DotOptions;
import moe.tochi.osbtk.client.MathVec4LengthOptions;
import moe.tochi.osbtk.client.MathVec4NormalizeOptions;
import moe.tochi.osbtk.client.MathVec4ScaleOptions;
import moe.tochi.osbtk.client.MathVec4SubtractOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Math` base client.
 */
public abstract class Math {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * The multiplier converting degrees to radians (PI / 180).
     */
    public static final double DEGREES_TO_RADIANS = 0.017453292519943295;

    /**
     * Euler's number, the base of the natural logarithm.
     */
    public static final double E = 2.718281828459045;

    /**
     * The ratio of a circle's circumference to its diameter.
     */
    public static final double PI = 3.141592653589793;

    /**
     * A right angle in radians (PI / 2).
     */
    public static final double PI_OVER_2 = 1.5707963267948966;

    /**
     * The multiplier converting radians to degrees (180 / PI).
     */
    public static final double RADIANS_TO_DEGREES = 57.29577951308232;

    /**
     * A full turn in radians (2 * PI).
     */
    public static final double TWO_PI = 6.283185307179586;

    /**
     * Return the absolute value.
     *
     * @param value The scalar operand.
     *
     * @return Return the absolute value.
     */
    public static double abs(Double value) throws ApiException {
        return abs(MathAbsOptions.builder().value(value).build());
    }

    /**
     * Return the absolute value.
     *
     * @param options Return the absolute value.
     *
     * @return Return the absolute value.
     */
    public static double abs(MathAbsOptions options) throws ApiException {
        return new MathAPI(configuration()).abs(new MathAbsRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the arccosine in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the arccosine in radians.
     */
    public static double acos(Double value) throws ApiException {
        return acos(MathAcosOptions.builder().value(value).build());
    }

    /**
     * Return the arccosine in radians.
     *
     * @param options Return the arccosine in radians.
     *
     * @return Return the arccosine in radians.
     */
    public static double acos(MathAcosOptions options) throws ApiException {
        return new MathAPI(configuration()).acos(new MathAcosRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the arcsine in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the arcsine in radians.
     */
    public static double asin(Double value) throws ApiException {
        return asin(MathAsinOptions.builder().value(value).build());
    }

    /**
     * Return the arcsine in radians.
     *
     * @param options Return the arcsine in radians.
     *
     * @return Return the arcsine in radians.
     */
    public static double asin(MathAsinOptions options) throws ApiException {
        return new MathAPI(configuration()).asin(new MathAsinRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the arctangent in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the arctangent in radians.
     */
    public static double atan(Double value) throws ApiException {
        return atan(MathAtanOptions.builder().value(value).build());
    }

    /**
     * Return the arctangent in radians.
     *
     * @param options Return the arctangent in radians.
     *
     * @return Return the arctangent in radians.
     */
    public static double atan(MathAtanOptions options) throws ApiException {
        return new MathAPI(configuration()).atan(new MathAtanRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param y The numerator (Y coordinate).
     * @param x The denominator (X coordinate).
     *
     * @return Return the four-quadrant arctangent of `y / x`.
     */
    public static double atan2(Double y, Double x) throws ApiException {
        return atan2(MathAtan2Options.builder().y(y).x(x).build());
    }

    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param options Return the four-quadrant arctangent of `y / x`.
     *
     * @return Return the four-quadrant arctangent of `y / x`.
     */
    public static double atan2(MathAtan2Options options) throws ApiException {
        return new MathAPI(configuration()).atan2(new MathAtan2Request()
            .x(options.x)
            .y(options.y)).getValue();
    }

    /**
     * Return the center point of a 2D bounding box.
     *
     * @param value The input box.
     *
     * @return Return the center point of a 2D bounding box.
     */
    public static moe.tochi.osbtk.model.Vector2 boxCenter(Box2 value) throws ApiException {
        return boxCenter(MathBoxCenterOptions.builder().value(value).build());
    }

    /**
     * Return the center point of a 2D bounding box.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @return Return the center point of a 2D bounding box.
     */
    public static moe.tochi.osbtk.model.Vector2 boxCenter(MathBoxCenterOptions options) throws ApiException {
        return new MathAPI(configuration()).boxCenter(new MathBoxCenterRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param point The point to test.
     * @param value The input box.
     *
     * @return Return whether a point lies inside or on a 2D bounding box.
     */
    public static boolean boxContains(Vector2 point, Box2 value) throws ApiException {
        return boxContains(MathBoxContainsOptions.builder().point(point).value(value).build());
    }

    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @return Return whether a point lies inside or on a 2D bounding box.
     */
    public static boolean boxContains(MathBoxContainsOptions options) throws ApiException {
        return new MathAPI(configuration()).boxContains(new MathBoxContainsRequest()
            .point(options.point)
            .value(options.value)).getValue();
    }

    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param center The box center.
     * @param size The box width and height.
     *
     * @return Build a 2D bounding box from its center and size.
     */
    public static moe.tochi.osbtk.model.Box2 boxFromCenterSize(Vector2 center, Vector2 size) throws ApiException {
        return boxFromCenterSize(MathBoxFromCenterSizeOptions.builder().center(center).size(size).build());
    }

    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @return Build a 2D bounding box from its center and size.
     */
    public static moe.tochi.osbtk.model.Box2 boxFromCenterSize(MathBoxFromCenterSizeOptions options) throws ApiException {
        return new MathAPI(configuration()).boxFromCenterSize(new MathBoxFromCenterSizeRequest()
            .center(options.center)
            .size(options.size)).getValue();
    }

    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param value The input box.
     *
     * @return Return the width and height of a 2D bounding box as a vector.
     */
    public static moe.tochi.osbtk.model.Vector2 boxSize(Box2 value) throws ApiException {
        return boxSize(MathBoxSizeOptions.builder().value(value).build());
    }

    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @return Return the width and height of a 2D bounding box as a vector.
     */
    public static moe.tochi.osbtk.model.Vector2 boxSize(MathBoxSizeOptions options) throws ApiException {
        return new MathAPI(configuration()).boxSize(new MathBoxSizeRequest()
            .value(options.value)).getValue();
    }

    /**
     * Round up to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @return Round up to the nearest integer.
     */
    public static double ceil(Double value) throws ApiException {
        return ceil(MathCeilOptions.builder().value(value).build());
    }

    /**
     * Round up to the nearest integer.
     *
     * @param options Round up to the nearest integer.
     *
     * @return Round up to the nearest integer.
     */
    public static double ceil(MathCeilOptions options) throws ApiException {
        return new MathAPI(configuration()).ceil(new MathCeilRequest()
            .value(options.value)).getValue();
    }

    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param value The value to clamp.
     * @param min The lower bound.
     * @param max The upper bound.
     *
     * @return Clamp a value to the inclusive range `min..=max`.
     */
    public static double clamp(Double value, Double min, Double max) throws ApiException {
        return clamp(MathClampOptions.builder().value(value).min(min).max(max).build());
    }

    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param options Clamp a value to the inclusive range `min..=max`.
     *
     * @return Clamp a value to the inclusive range `min..=max`.
     */
    public static double clamp(MathClampOptions options) throws ApiException {
        return new MathAPI(configuration()).clamp(new MathClampRequest()
            .max(options.max)
            .min(options.min)
            .value(options.value)).getValue();
    }

    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param value The value to clamp.
     *
     * @return Clamp a value to the interval `0.0..=1.0`.
     */
    public static double clamp01(Double value) throws ApiException {
        return clamp01(MathClamp01Options.builder().value(value).build());
    }

    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param options Clamp a value to the interval `0.0..=1.0`.
     *
     * @return Clamp a value to the interval `0.0..=1.0`.
     */
    public static double clamp01(MathClamp01Options options) throws ApiException {
        return new MathAPI(configuration()).clamp01(new MathClamp01Request()
            .value(options.value)).getValue();
    }

    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param hue The hue in turns.
     * @param saturation The saturation.
     * @param brightness The brightness.
     * @param alpha The alpha.
     *
     * @return Build a color from hue/saturation/brightness/alpha components.
     */
    public static moe.tochi.osbtk.model.Color4 colorFromHsb(Double hue, Double saturation, Double brightness, Double alpha) throws ApiException {
        return colorFromHsb(MathColorFromHsbOptions.builder().hue(hue).saturation(saturation).brightness(brightness).alpha(alpha).build());
    }

    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @return Build a color from hue/saturation/brightness/alpha components.
     */
    public static moe.tochi.osbtk.model.Color4 colorFromHsb(MathColorFromHsbOptions options) throws ApiException {
        return new MathAPI(configuration()).colorFromHsb(new MathColorFromHsbRequest()
            .alpha(options.alpha)
            .brightness(options.brightness)
            .hue(options.hue)
            .saturation(options.saturation)).getValue();
    }

    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param hsl The hue/saturation/lightness/alpha vector.
     *
     * @return Build a color from an HSL vector `[h, s, l, a]`.
     */
    public static moe.tochi.osbtk.model.Color4 colorFromHsl(Vector4 hsl) throws ApiException {
        return colorFromHsl(MathColorFromHslOptions.builder().hsl(hsl).build());
    }

    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @return Build a color from an HSL vector `[h, s, l, a]`.
     */
    public static moe.tochi.osbtk.model.Color4 colorFromHsl(MathColorFromHslOptions options) throws ApiException {
        return new MathAPI(configuration()).colorFromHsl(new MathColorFromHslRequest()
            .hsl(options.hsl)).getValue();
    }

    /**
     * Linearly interpolate between two colors.
     *
     * @param a The color at `t = 0`.
     * @param b The color at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Linearly interpolate between two colors.
     */
    public static moe.tochi.osbtk.model.Color4 colorLerp(Color4 a, Color4 b, Double t) throws ApiException {
        return colorLerp(MathColorLerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Linearly interpolate between two colors.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @return Linearly interpolate between two colors.
     */
    public static moe.tochi.osbtk.model.Color4 colorLerp(MathColorLerpOptions options) throws ApiException {
        return new MathAPI(configuration()).colorLerp(new MathColorLerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param color The input color.
     * @param factor The RGB multiplier.
     *
     * @return Multiply a color RGB channels by a factor, preserving alpha.
     */
    public static moe.tochi.osbtk.model.Color4 colorMultiplyRgb(Color4 color, Double factor) throws ApiException {
        return colorMultiplyRgb(MathColorMultiplyRgbOptions.builder().color(color).factor(factor).build());
    }

    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @return Multiply a color RGB channels by a factor, preserving alpha.
     */
    public static moe.tochi.osbtk.model.Color4 colorMultiplyRgb(MathColorMultiplyRgbOptions options) throws ApiException {
        return new MathAPI(configuration()).colorMultiplyRgb(new MathColorMultiplyRgbRequest()
            .color(options.color)
            .factor(options.factor)).getValue();
    }

    /**
     * Return a named color from the OpenTK palette.
     *
     * @param name The palette color name.
     *
     * @return Return a named color from the OpenTK palette.
     */
    public static moe.tochi.osbtk.model.Color4 colorNamed(ColorName name) throws ApiException {
        return colorNamed(MathColorNamedOptions.builder().name(name).build());
    }

    /**
     * Return a named color from the OpenTK palette.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @return Return a named color from the OpenTK palette.
     */
    public static moe.tochi.osbtk.model.Color4 colorNamed(MathColorNamedOptions options) throws ApiException {
        return new MathAPI(configuration()).colorNamed(new MathColorNamedRequest()
            .name(options.name)).getValue();
    }

    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param color The input color.
     *
     * @return Convert a color to its HSL vector `[h, s, l, a]`.
     */
    public static moe.tochi.osbtk.model.Vector4 colorToHsl(Color4 color) throws ApiException {
        return colorToHsl(MathColorToHslOptions.builder().color(color).build());
    }

    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @return Convert a color to its HSL vector `[h, s, l, a]`.
     */
    public static moe.tochi.osbtk.model.Vector4 colorToHsl(MathColorToHslOptions options) throws ApiException {
        return new MathAPI(configuration()).colorToHsl(new MathColorToHslRequest()
            .color(options.color)).getValue();
    }

    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param color The input color.
     *
     * @return Convert a color to 8-bit RGBA channels.
     */
    public static moe.tochi.osbtk.model.RgbaColor colorToRgba8(Color4 color) throws ApiException {
        return colorToRgba8(MathColorToRgba8Options.builder().color(color).build());
    }

    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @return Convert a color to 8-bit RGBA channels.
     */
    public static moe.tochi.osbtk.model.RgbaColor colorToRgba8(MathColorToRgba8Options options) throws ApiException {
        return new MathAPI(configuration()).colorToRgba8(new MathColorToRgba8Request()
            .color(options.color)).getValue();
    }

    /**
     * Return the cosine of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the cosine of an angle in radians.
     */
    public static double cos(Double value) throws ApiException {
        return cos(MathCosOptions.builder().value(value).build());
    }

    /**
     * Return the cosine of an angle in radians.
     *
     * @param options Return the cosine of an angle in radians.
     *
     * @return Return the cosine of an angle in radians.
     */
    public static double cos(MathCosOptions options) throws ApiException {
        return new MathAPI(configuration()).cos(new MathCosRequest()
            .value(options.value)).getValue();
    }

    /**
     * Convert radians to degrees.
     *
     * @param radians The angle in radians.
     *
     * @return Convert radians to degrees.
     */
    public static double degrees(Double radians) throws ApiException {
        return degrees(MathDegreesOptions.builder().radians(radians).build());
    }

    /**
     * Convert radians to degrees.
     *
     * @param options Convert radians to degrees.
     *
     * @return Convert radians to degrees.
     */
    public static double degrees(MathDegreesOptions options) throws ApiException {
        return new MathAPI(configuration()).degrees(new MathDegreesRequest()
            .radians(options.radians)).getValue();
    }

    /**
     * Return `e` raised to the value.
     *
     * @param value The scalar operand.
     *
     * @return Return `e` raised to the value.
     */
    public static double exp(Double value) throws ApiException {
        return exp(MathExpOptions.builder().value(value).build());
    }

    /**
     * Return `e` raised to the value.
     *
     * @param options Return `e` raised to the value.
     *
     * @return Return `e` raised to the value.
     */
    public static double exp(MathExpOptions options) throws ApiException {
        return new MathAPI(configuration()).exp(new MathExpRequest()
            .value(options.value)).getValue();
    }

    /**
     * Round down to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @return Round down to the nearest integer.
     */
    public static double floor(Double value) throws ApiException {
        return floor(MathFloorOptions.builder().value(value).build());
    }

    /**
     * Round down to the nearest integer.
     *
     * @param options Round down to the nearest integer.
     *
     * @return Round down to the nearest integer.
     */
    public static double floor(MathFloorOptions options) throws ApiException {
        return new MathAPI(configuration()).floor(new MathFloorRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param a The first leg.
     * @param b The second leg.
     *
     * @return Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    public static double hypot(Double a, Double b) throws ApiException {
        return hypot(MathHypotOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param options Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @return Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    public static double hypot(MathHypotOptions options) throws ApiException {
        return new MathAPI(configuration()).hypot(new MathHypotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param a The value at `t = 0`.
     * @param b The value at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Linearly interpolate between two scalars by `t`.
     */
    public static double lerp(Double a, Double b, Double t) throws ApiException {
        return lerp(MathLerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param options Linearly interpolate between two scalars by `t`.
     *
     * @return Linearly interpolate between two scalars by `t`.
     */
    public static double lerp(MathLerpOptions options) throws ApiException {
        return new MathAPI(configuration()).lerp(new MathLerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Return the natural logarithm.
     *
     * @param value The scalar operand.
     *
     * @return Return the natural logarithm.
     */
    public static double log(Double value) throws ApiException {
        return log(MathLogOptions.builder().value(value).build());
    }

    /**
     * Return the natural logarithm.
     *
     * @param options Return the natural logarithm.
     *
     * @return Return the natural logarithm.
     */
    public static double log(MathLogOptions options) throws ApiException {
        return new MathAPI(configuration()).log(new MathLogRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the base-10 logarithm.
     *
     * @param value The scalar operand.
     *
     * @return Return the base-10 logarithm.
     */
    public static double log10(Double value) throws ApiException {
        return log10(MathLog10Options.builder().value(value).build());
    }

    /**
     * Return the base-10 logarithm.
     *
     * @param options Return the base-10 logarithm.
     *
     * @return Return the base-10 logarithm.
     */
    public static double log10(MathLog10Options options) throws ApiException {
        return new MathAPI(configuration()).log10(new MathLog10Request()
            .value(options.value)).getValue();
    }

    /**
     * Return the base-2 logarithm.
     *
     * @param value The scalar operand.
     *
     * @return Return the base-2 logarithm.
     */
    public static double log2(Double value) throws ApiException {
        return log2(MathLog2Options.builder().value(value).build());
    }

    /**
     * Return the base-2 logarithm.
     *
     * @param options Return the base-2 logarithm.
     *
     * @return Return the base-2 logarithm.
     */
    public static double log2(MathLog2Options options) throws ApiException {
        return new MathAPI(configuration()).log2(new MathLog2Request()
            .value(options.value)).getValue();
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
     * @return Remap a value from one range to another.
     */
    public static double mapRange(Double value, Double inMin, Double inMax, Double outMin, Double outMax) throws ApiException {
        return mapRange(MathMapRangeOptions.builder().value(value).inMin(inMin).inMax(inMax).outMin(outMin).outMax(outMax).build());
    }

    /**
     * Remap a value from one range to another.
     *
     * @param options Remap a value from one range to another.
     *
     * @return Remap a value from one range to another.
     */
    public static double mapRange(MathMapRangeOptions options) throws ApiException {
        return new MathAPI(configuration()).mapRange(new MathMapRangeRequest()
            .inMax(options.inMax)
            .inMin(options.inMin)
            .outMax(options.outMax)
            .outMin(options.outMin)
            .value(options.value)).getValue();
    }

    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param value The input matrix.
     *
     * @return Compute the determinant of a 4x4 matrix.
     */
    public static double matrixDeterminant(Matrix4 value) throws ApiException {
        return matrixDeterminant(MathMatrixDeterminantOptions.builder().value(value).build());
    }

    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @return Compute the determinant of a 4x4 matrix.
     */
    public static double matrixDeterminant(MathMatrixDeterminantOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixDeterminant(new MathMatrixDeterminantRequest()
            .value(options.value)).getValue();
    }

    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @return Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixFromEuler(Double x, Double y, Double z) throws ApiException {
        return matrixFromEuler(MathMatrixFromEulerOptions.builder().x(x).y(y).z(z).build());
    }

    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @return Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixFromEuler(MathMatrixFromEulerOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixFromEuler(new MathMatrixFromEulerRequest()
            .x(options.x)
            .y(options.y)
            .z(options.z)).getValue();
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @return Convert a quaternion to a rotation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixFromQuaternion(Quaternion quaternion) throws ApiException {
        return matrixFromQuaternion(MathMatrixFromQuaternionOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @return Convert a quaternion to a rotation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixFromQuaternion(MathMatrixFromQuaternionOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixFromQuaternion(new MathMatrixFromQuaternionRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Return the 4x4 identity matrix.
     *
     * @return Return the 4x4 identity matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixIdentity() throws ApiException {
        return new MathAPI(configuration()).matrixIdentity(new java.util.HashMap<String, Object>()).getValue();
    }

    /**
     * Build a right-handed look-at view matrix.
     *
     * @param eye The eye position.
     * @param target The look-at target.
     * @param up The up vector.
     *
     * @return Build a right-handed look-at view matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixLookAt(Vector3 eye, Vector3 target, Vector3 up) throws ApiException {
        return matrixLookAt(MathMatrixLookAtOptions.builder().eye(eye).target(target).up(up).build());
    }

    /**
     * Build a right-handed look-at view matrix.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @return Build a right-handed look-at view matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixLookAt(MathMatrixLookAtOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixLookAt(new MathMatrixLookAtRequest()
            .eye(options.eye)
            .target(options.target)
            .up(options.up)).getValue();
    }

    /**
     * Multiply two 4x4 matrices.
     *
     * @param a The left matrix.
     * @param b The right matrix.
     *
     * @return Multiply two 4x4 matrices.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixMultiply(Matrix4 a, Matrix4 b) throws ApiException {
        return matrixMultiply(MathMatrixMultiplyOptions.builder().a(a).b(b).build());
    }

    /**
     * Multiply two 4x4 matrices.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @return Multiply two 4x4 matrices.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixMultiply(MathMatrixMultiplyOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixMultiply(new MathMatrixMultiplyRequest()
            .a(options.a)
            .b(options.b)).getValue();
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
     * @return Build a right-handed orthographic projection matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixOrthographic(Double left, Double right, Double bottom, Double top, Double near, Double far) throws ApiException {
        return matrixOrthographic(MathMatrixOrthographicOptions.builder().left(left).right(right).bottom(bottom).top(top).near(near).far(far).build());
    }

    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @return Build a right-handed orthographic projection matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixOrthographic(MathMatrixOrthographicOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixOrthographic(new MathMatrixOrthographicRequest()
            .bottom(options.bottom)
            .far(options.far)
            .left(options.left)
            .near(options.near)
            .right(options.right)
            .top(options.top)).getValue();
    }

    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param fovY The vertical field of view in radians.
     * @param aspect The aspect ratio (width / height).
     * @param near The near clip distance.
     * @param far The far clip distance.
     *
     * @return Build a right-handed perspective projection matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixPerspective(Double fovY, Double aspect, Double near, Double far) throws ApiException {
        return matrixPerspective(MathMatrixPerspectiveOptions.builder().fovY(fovY).aspect(aspect).near(near).far(far).build());
    }

    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @return Build a right-handed perspective projection matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixPerspective(MathMatrixPerspectiveOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixPerspective(new MathMatrixPerspectiveRequest()
            .aspect(options.aspect)
            .far(options.far)
            .fovY(options.fovY)
            .near(options.near)).getValue();
    }

    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @return Build a rotation matrix around the X axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixRotationX(Double angle) throws ApiException {
        return matrixRotationX(MathMatrixRotationXOptions.builder().angle(angle).build());
    }

    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @return Build a rotation matrix around the X axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixRotationX(MathMatrixRotationXOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixRotationX(new MathMatrixRotationXRequest()
            .angle(options.angle)).getValue();
    }

    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @return Build a rotation matrix around the Y axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixRotationY(Double angle) throws ApiException {
        return matrixRotationY(MathMatrixRotationYOptions.builder().angle(angle).build());
    }

    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @return Build a rotation matrix around the Y axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixRotationY(MathMatrixRotationYOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixRotationY(new MathMatrixRotationYRequest()
            .angle(options.angle)).getValue();
    }

    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @return Build a rotation matrix around the Z axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixRotationZ(Double angle) throws ApiException {
        return matrixRotationZ(MathMatrixRotationZOptions.builder().angle(angle).build());
    }

    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @return Build a rotation matrix around the Z axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixRotationZ(MathMatrixRotationZOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixRotationZ(new MathMatrixRotationZRequest()
            .angle(options.angle)).getValue();
    }

    /**
     * Build a scale matrix.
     *
     * @param scale The per-axis scale.
     *
     * @return Build a scale matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixScale(Vector3 scale) throws ApiException {
        return matrixScale(MathMatrixScaleOptions.builder().scale(scale).build());
    }

    /**
     * Build a scale matrix.
     *
     * @param options Build a scale matrix.
     *
     * @return Build a scale matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixScale(MathMatrixScaleOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixScale(new MathMatrixScaleRequest()
            .scale(options.scale)).getValue();
    }

    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param point The point to transform.
     *
     * @return Project a 3D point through a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Vector3 matrixTransformPoint(Matrix4 matrix, Vector3 point) throws ApiException {
        return matrixTransformPoint(MathMatrixTransformPointOptions.builder().matrix(matrix).point(point).build());
    }

    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @return Project a 3D point through a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Vector3 matrixTransformPoint(MathMatrixTransformPointOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixTransformPoint(new MathMatrixTransformPointRequest()
            .matrix(options.matrix)
            .point(options.point)).getValue();
    }

    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param vector The vector to transform.
     *
     * @return Transform a 4D vector by a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Vector4 matrixTransformVector(Matrix4 matrix, Vector4 vector) throws ApiException {
        return matrixTransformVector(MathMatrixTransformVectorOptions.builder().matrix(matrix).vector(vector).build());
    }

    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @return Transform a 4D vector by a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Vector4 matrixTransformVector(MathMatrixTransformVectorOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixTransformVector(new MathMatrixTransformVectorRequest()
            .matrix(options.matrix)
            .vector(options.vector)).getValue();
    }

    /**
     * Build a translation matrix.
     *
     * @param translation The translation vector.
     *
     * @return Build a translation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixTranslation(Vector3 translation) throws ApiException {
        return matrixTranslation(MathMatrixTranslationOptions.builder().translation(translation).build());
    }

    /**
     * Build a translation matrix.
     *
     * @param options Build a translation matrix.
     *
     * @return Build a translation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixTranslation(MathMatrixTranslationOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixTranslation(new MathMatrixTranslationRequest()
            .translation(options.translation)).getValue();
    }

    /**
     * Transpose a 4x4 matrix.
     *
     * @param value The matrix to transpose.
     *
     * @return Transpose a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixTranspose(Matrix4 value) throws ApiException {
        return matrixTranspose(MathMatrixTransposeOptions.builder().value(value).build());
    }

    /**
     * Transpose a 4x4 matrix.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @return Transpose a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 matrixTranspose(MathMatrixTransposeOptions options) throws ApiException {
        return new MathAPI(configuration()).matrixTranspose(new MathMatrixTransposeRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the larger of two scalars.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @return Return the larger of two scalars.
     */
    public static double max(Double a, Double b) throws ApiException {
        return max(MathMaxOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the larger of two scalars.
     *
     * @param options Return the larger of two scalars.
     *
     * @return Return the larger of two scalars.
     */
    public static double max(MathMaxOptions options) throws ApiException {
        return new MathAPI(configuration()).max(new MathMaxRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the smaller of two scalars.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @return Return the smaller of two scalars.
     */
    public static double min(Double a, Double b) throws ApiException {
        return min(MathMinOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the smaller of two scalars.
     *
     * @param options Return the smaller of two scalars.
     *
     * @return Return the smaller of two scalars.
     */
    public static double min(MathMinOptions options) throws ApiException {
        return new MathAPI(configuration()).min(new MathMinRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Raise `a` to the power `b`.
     *
     * @param a The base.
     * @param b The exponent.
     *
     * @return Raise `a` to the power `b`.
     */
    public static double pow(Double a, Double b) throws ApiException {
        return pow(MathPowOptions.builder().a(a).b(b).build());
    }

    /**
     * Raise `a` to the power `b`.
     *
     * @param options Raise `a` to the power `b`.
     *
     * @return Raise `a` to the power `b`.
     */
    public static double pow(MathPowOptions options) throws ApiException {
        return new MathAPI(configuration()).pow(new MathPowRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the conjugate of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @return Return the conjugate of a quaternion.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionConjugate(Quaternion quaternion) throws ApiException {
        return quaternionConjugate(MathQuaternionConjugateOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Return the conjugate of a quaternion.
     *
     * @param options Return the conjugate of a quaternion.
     *
     * @return Return the conjugate of a quaternion.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionConjugate(MathQuaternionConjugateOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionConjugate(new MathQuaternionConjugateRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Compute the dot product of two quaternions.
     *
     * @param a The first quaternion.
     * @param b The second quaternion.
     *
     * @return Compute the dot product of two quaternions.
     */
    public static double quaternionDot(Quaternion a, Quaternion b) throws ApiException {
        return quaternionDot(MathQuaternionDotOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the dot product of two quaternions.
     *
     * @param options Compute the dot product of two quaternions.
     *
     * @return Compute the dot product of two quaternions.
     */
    public static double quaternionDot(MathQuaternionDotOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionDot(new MathQuaternionDotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param axis The rotation axis.
     * @param angle The rotation angle in radians.
     *
     * @return Build a quaternion from an axis and an angle (radians).
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionFromAxisAngle(Vector3 axis, Double angle) throws ApiException {
        return quaternionFromAxisAngle(MathQuaternionFromAxisAngleOptions.builder().axis(axis).angle(angle).build());
    }

    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param options Build a quaternion from an axis and an angle (radians).
     *
     * @return Build a quaternion from an axis and an angle (radians).
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionFromAxisAngle(MathQuaternionFromAxisAngleOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionFromAxisAngle(new MathQuaternionFromAxisAngleRequest()
            .angle(options.angle)
            .axis(options.axis)).getValue();
    }

    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @return Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionFromEuler(Double x, Double y, Double z) throws ApiException {
        return quaternionFromEuler(MathQuaternionFromEulerOptions.builder().x(x).y(y).z(z).build());
    }

    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @return Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionFromEuler(MathQuaternionFromEulerOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionFromEuler(new MathQuaternionFromEulerRequest()
            .x(options.x)
            .y(options.y)
            .z(options.z)).getValue();
    }

    /**
     * Return the identity quaternion.
     *
     * @return Return the identity quaternion.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionIdentity() throws ApiException {
        return new MathAPI(configuration()).quaternionIdentity(new java.util.HashMap<String, Object>()).getValue();
    }

    /**
     * Return the length of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @return Return the length of a quaternion.
     */
    public static double quaternionLength(Quaternion quaternion) throws ApiException {
        return quaternionLength(MathQuaternionLengthOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Return the length of a quaternion.
     *
     * @param options Return the length of a quaternion.
     *
     * @return Return the length of a quaternion.
     */
    public static double quaternionLength(MathQuaternionLengthOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionLength(new MathQuaternionLengthRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Multiply two quaternions.
     *
     * @param a The left quaternion.
     * @param b The right quaternion.
     *
     * @return Multiply two quaternions.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionMultiply(Quaternion a, Quaternion b) throws ApiException {
        return quaternionMultiply(MathQuaternionMultiplyOptions.builder().a(a).b(b).build());
    }

    /**
     * Multiply two quaternions.
     *
     * @param options Multiply two quaternions.
     *
     * @return Multiply two quaternions.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionMultiply(MathQuaternionMultiplyOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionMultiply(new MathQuaternionMultiplyRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Normalize a quaternion to unit length.
     *
     * @param quaternion The quaternion to normalize.
     *
     * @return Normalize a quaternion to unit length.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionNormalize(Quaternion quaternion) throws ApiException {
        return quaternionNormalize(MathQuaternionNormalizeOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Normalize a quaternion to unit length.
     *
     * @param options Normalize a quaternion to unit length.
     *
     * @return Normalize a quaternion to unit length.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionNormalize(MathQuaternionNormalizeOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionNormalize(new MathQuaternionNormalizeRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param quaternion The rotation quaternion.
     * @param vector The vector to rotate.
     *
     * @return Rotate a 3D vector by a quaternion.
     */
    public static moe.tochi.osbtk.model.Vector3 quaternionRotateVector(Quaternion quaternion, Vector3 vector) throws ApiException {
        return quaternionRotateVector(MathQuaternionRotateVectorOptions.builder().quaternion(quaternion).vector(vector).build());
    }

    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param options Rotate a 3D vector by a quaternion.
     *
     * @return Rotate a 3D vector by a quaternion.
     */
    public static moe.tochi.osbtk.model.Vector3 quaternionRotateVector(MathQuaternionRotateVectorOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionRotateVector(new MathQuaternionRotateVectorRequest()
            .quaternion(options.quaternion)
            .vector(options.vector)).getValue();
    }

    /**
     * Spherically interpolate between two quaternions.
     *
     * @param a The quaternion at `t = 0`.
     * @param b The quaternion at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Spherically interpolate between two quaternions.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionSlerp(Quaternion a, Quaternion b, Double t) throws ApiException {
        return quaternionSlerp(MathQuaternionSlerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Spherically interpolate between two quaternions.
     *
     * @param options Spherically interpolate between two quaternions.
     *
     * @return Spherically interpolate between two quaternions.
     */
    public static moe.tochi.osbtk.model.Quaternion quaternionSlerp(MathQuaternionSlerpOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionSlerp(new MathQuaternionSlerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @return Convert a quaternion to a rotation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 quaternionToMatrix(Quaternion quaternion) throws ApiException {
        return quaternionToMatrix(MathQuaternionToMatrixOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @return Convert a quaternion to a rotation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 quaternionToMatrix(MathQuaternionToMatrixOptions options) throws ApiException {
        return new MathAPI(configuration()).quaternionToMatrix(new MathQuaternionToMatrixRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Convert degrees to radians.
     *
     * @param degrees The angle in degrees.
     *
     * @return Convert degrees to radians.
     */
    public static double radians(Double degrees) throws ApiException {
        return radians(MathRadiansOptions.builder().degrees(degrees).build());
    }

    /**
     * Convert degrees to radians.
     *
     * @param options Convert degrees to radians.
     *
     * @return Convert degrees to radians.
     */
    public static double radians(MathRadiansOptions options) throws ApiException {
        return new MathAPI(configuration()).radians(new MathRadiansRequest()
            .degrees(options.degrees)).getValue();
    }

    /**
     * Round to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @return Round to the nearest integer.
     */
    public static double round(Double value) throws ApiException {
        return round(MathRoundOptions.builder().value(value).build());
    }

    /**
     * Round to the nearest integer.
     *
     * @param options Round to the nearest integer.
     *
     * @return Round to the nearest integer.
     */
    public static double round(MathRoundOptions options) throws ApiException {
        return new MathAPI(configuration()).round(new MathRoundRequest()
            .value(options.value)).getValue();
    }

    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param value The value to round.
     * @param digits The number of decimal places.
     *
     * @return Round a value to the requested number of decimal digits.
     */
    public static double roundTo(Double value, Integer digits) throws ApiException {
        return roundTo(MathRoundToOptions.builder().value(value).digits(digits).build());
    }

    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param options Round a value to the requested number of decimal digits.
     *
     * @return Round a value to the requested number of decimal digits.
     */
    public static double roundTo(MathRoundToOptions options) throws ApiException {
        return new MathAPI(configuration()).roundTo(new MathRoundToRequest()
            .digits(options.digits)
            .value(options.value)).getValue();
    }

    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param value The scalar operand.
     *
     * @return Return the sign of a value (`-1`, `0` or `1`).
     */
    public static double sign(Double value) throws ApiException {
        return sign(MathSignOptions.builder().value(value).build());
    }

    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param options Return the sign of a value (`-1`, `0` or `1`).
     *
     * @return Return the sign of a value (`-1`, `0` or `1`).
     */
    public static double sign(MathSignOptions options) throws ApiException {
        return new MathAPI(configuration()).sign(new MathSignRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the sine of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the sine of an angle in radians.
     */
    public static double sin(Double value) throws ApiException {
        return sin(MathSinOptions.builder().value(value).build());
    }

    /**
     * Return the sine of an angle in radians.
     *
     * @param options Return the sine of an angle in radians.
     *
     * @return Return the sine of an angle in radians.
     */
    public static double sin(MathSinOptions options) throws ApiException {
        return new MathAPI(configuration()).sin(new MathSinRequest()
            .value(options.value)).getValue();
    }

    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param edge0 The lower edge.
     * @param edge1 The upper edge.
     * @param x The sample point.
     *
     * @return Evaluate a smooth Hermite interpolation between two edges.
     */
    public static double smoothstep(Double edge0, Double edge1, Double x) throws ApiException {
        return smoothstep(MathSmoothstepOptions.builder().edge0(edge0).edge1(edge1).x(x).build());
    }

    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param options Evaluate a smooth Hermite interpolation between two edges.
     *
     * @return Evaluate a smooth Hermite interpolation between two edges.
     */
    public static double smoothstep(MathSmoothstepOptions options) throws ApiException {
        return new MathAPI(configuration()).smoothstep(new MathSmoothstepRequest()
            .edge0(options.edge0)
            .edge1(options.edge1)
            .x(options.x)).getValue();
    }

    /**
     * Return the square root.
     *
     * @param value The scalar operand.
     *
     * @return Return the square root.
     */
    public static double sqrt(Double value) throws ApiException {
        return sqrt(MathSqrtOptions.builder().value(value).build());
    }

    /**
     * Return the square root.
     *
     * @param options Return the square root.
     *
     * @return Return the square root.
     */
    public static double sqrt(MathSqrtOptions options) throws ApiException {
        return new MathAPI(configuration()).sqrt(new MathSqrtRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the tangent of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the tangent of an angle in radians.
     */
    public static double tan(Double value) throws ApiException {
        return tan(MathTanOptions.builder().value(value).build());
    }

    /**
     * Return the tangent of an angle in radians.
     *
     * @param options Return the tangent of an angle in radians.
     *
     * @return Return the tangent of an angle in radians.
     */
    public static double tan(MathTanOptions options) throws ApiException {
        return new MathAPI(configuration()).tan(new MathTanRequest()
            .value(options.value)).getValue();
    }

    /**
     * Truncate toward zero.
     *
     * @param value The scalar operand.
     *
     * @return Truncate toward zero.
     */
    public static double trunc(Double value) throws ApiException {
        return trunc(MathTruncOptions.builder().value(value).build());
    }

    /**
     * Truncate toward zero.
     *
     * @param options Truncate toward zero.
     *
     * @return Truncate toward zero.
     */
    public static double trunc(MathTruncOptions options) throws ApiException {
        return new MathAPI(configuration()).trunc(new MathTruncRequest()
            .value(options.value)).getValue();
    }

    /**
     * Add two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Add two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Add(Vector2 a, Vector2 b) throws ApiException {
        return vec2Add(MathVec2AddOptions.builder().a(a).b(b).build());
    }

    /**
     * Add two 2D vectors.
     *
     * @param options Add two 2D vectors.
     *
     * @return Add two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Add(MathVec2AddOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Add(new MathVec2AddRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the distance between two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Return the distance between two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Distance(Vector2 a, Vector2 b) throws ApiException {
        return vec2Distance(MathVec2DistanceOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the distance between two 2D vectors.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @return Return the distance between two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Distance(MathVec2DistanceOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Distance(new MathVec2DistanceRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Compute the dot product of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Dot(Vector2 a, Vector2 b) throws ApiException {
        return vec2Dot(MathVec2DotOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @return Compute the dot product of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Dot(MathVec2DotOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Dot(new MathVec2DotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @return Return the length of a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Length(Vector2 value) throws ApiException {
        return vec2Length(MathVec2LengthOptions.builder().value(value).build());
    }

    /**
     * Return the length of a 2D vector.
     *
     * @param options Return the length of a 2D vector.
     *
     * @return Return the length of a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Length(MathVec2LengthOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Length(new MathVec2LengthRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the squared length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @return Return the squared length of a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2LengthSquared(Vector2 value) throws ApiException {
        return vec2LengthSquared(MathVec2LengthSquaredOptions.builder().value(value).build());
    }

    /**
     * Return the squared length of a 2D vector.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @return Return the squared length of a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2LengthSquared(MathVec2LengthSquaredOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2LengthSquared(new MathVec2LengthSquaredRequest()
            .value(options.value)).getValue();
    }

    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Linearly interpolate between two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Lerp(Vector2 a, Vector2 b, Double t) throws ApiException {
        return vec2Lerp(MathVec2LerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @return Linearly interpolate between two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Lerp(MathVec2LerpOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Lerp(new MathVec2LerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Return the component-wise maximum of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Max(Vector2 a, Vector2 b) throws ApiException {
        return vec2Max(MathVec2MaxOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @return Return the component-wise maximum of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Max(MathVec2MaxOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Max(new MathVec2MaxRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Return the component-wise minimum of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Min(Vector2 a, Vector2 b) throws ApiException {
        return vec2Min(MathVec2MinOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @return Return the component-wise minimum of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Min(MathVec2MinOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Min(new MathVec2MinRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Multiply two 2D vectors component-wise.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Multiply(Vector2 a, Vector2 b) throws ApiException {
        return vec2Multiply(MathVec2MultiplyOptions.builder().a(a).b(b).build());
    }

    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @return Multiply two 2D vectors component-wise.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Multiply(MathVec2MultiplyOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Multiply(new MathVec2MultiplyRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Negate a 2D vector.
     *
     * @param value The vector to negate.
     *
     * @return Negate a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Negate(Vector2 value) throws ApiException {
        return vec2Negate(MathVec2NegateOptions.builder().value(value).build());
    }

    /**
     * Negate a 2D vector.
     *
     * @param options Negate a 2D vector.
     *
     * @return Negate a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Negate(MathVec2NegateOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Negate(new MathVec2NegateRequest()
            .value(options.value)).getValue();
    }

    /**
     * Normalize a 2D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @return Normalize a 2D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Normalize(Vector2 value) throws ApiException {
        return vec2Normalize(MathVec2NormalizeOptions.builder().value(value).build());
    }

    /**
     * Normalize a 2D vector to unit length.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @return Normalize a 2D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Normalize(MathVec2NormalizeOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Normalize(new MathVec2NormalizeRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param value The input vector.
     *
     * @return Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Perpendicular(Vector2 value) throws ApiException {
        return vec2Perpendicular(MathVec2PerpendicularOptions.builder().value(value).build());
    }

    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @return Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Perpendicular(MathVec2PerpendicularOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Perpendicular(new MathVec2PerpendicularRequest()
            .value(options.value)).getValue();
    }

    /**
     * Reflect a 2D vector about a normal.
     *
     * @param vector The vector to reflect.
     * @param normal The reflection normal.
     *
     * @return Reflect a 2D vector about a normal.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Reflect(Vector2 vector, Vector2 normal) throws ApiException {
        return vec2Reflect(MathVec2ReflectOptions.builder().vector(vector).normal(normal).build());
    }

    /**
     * Reflect a 2D vector about a normal.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @return Reflect a 2D vector about a normal.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Reflect(MathVec2ReflectOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Reflect(new MathVec2ReflectRequest()
            .normal(options.normal)
            .vector(options.vector)).getValue();
    }

    /**
     * Scale a 2D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @return Scale a 2D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Scale(Vector2 value, Double factor) throws ApiException {
        return vec2Scale(MathVec2ScaleOptions.builder().value(value).factor(factor).build());
    }

    /**
     * Scale a 2D vector by a scalar.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @return Scale a 2D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Scale(MathVec2ScaleOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Scale(new MathVec2ScaleRequest()
            .factor(options.factor)
            .value(options.value)).getValue();
    }

    /**
     * Subtract two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Subtract two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Subtract(Vector2 a, Vector2 b) throws ApiException {
        return vec2Subtract(MathVec2SubtractOptions.builder().a(a).b(b).build());
    }

    /**
     * Subtract two 2D vectors.
     *
     * @param options Subtract two 2D vectors.
     *
     * @return Subtract two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 vec2Subtract(MathVec2SubtractOptions options) throws ApiException {
        return new MathAPI(configuration()).vec2Subtract(new MathVec2SubtractRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Add two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Add two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Add(Vector3 a, Vector3 b) throws ApiException {
        return vec3Add(MathVec3AddOptions.builder().a(a).b(b).build());
    }

    /**
     * Add two 3D vectors.
     *
     * @param options Add two 3D vectors.
     *
     * @return Add two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Add(MathVec3AddOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Add(new MathVec3AddRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Compute the cross product of two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Cross(Vector3 a, Vector3 b) throws ApiException {
        return vec3Cross(MathVec3CrossOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @return Compute the cross product of two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Cross(MathVec3CrossOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Cross(new MathVec3CrossRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Compute the dot product of two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Dot(Vector3 a, Vector3 b) throws ApiException {
        return vec3Dot(MathVec3DotOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @return Compute the dot product of two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Dot(MathVec3DotOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Dot(new MathVec3DotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the length of a 3D vector.
     *
     * @param value The input vector.
     *
     * @return Return the length of a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Length(Vector3 value) throws ApiException {
        return vec3Length(MathVec3LengthOptions.builder().value(value).build());
    }

    /**
     * Return the length of a 3D vector.
     *
     * @param options Return the length of a 3D vector.
     *
     * @return Return the length of a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Length(MathVec3LengthOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Length(new MathVec3LengthRequest()
            .value(options.value)).getValue();
    }

    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Linearly interpolate between two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Lerp(Vector3 a, Vector3 b, Double t) throws ApiException {
        return vec3Lerp(MathVec3LerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @return Linearly interpolate between two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Lerp(MathVec3LerpOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Lerp(new MathVec3LerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Multiply two 3D vectors component-wise.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Multiply(Vector3 a, Vector3 b) throws ApiException {
        return vec3Multiply(MathVec3MultiplyOptions.builder().a(a).b(b).build());
    }

    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @return Multiply two 3D vectors component-wise.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Multiply(MathVec3MultiplyOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Multiply(new MathVec3MultiplyRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Negate a 3D vector.
     *
     * @param value The vector to negate.
     *
     * @return Negate a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Negate(Vector3 value) throws ApiException {
        return vec3Negate(MathVec3NegateOptions.builder().value(value).build());
    }

    /**
     * Negate a 3D vector.
     *
     * @param options Negate a 3D vector.
     *
     * @return Negate a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Negate(MathVec3NegateOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Negate(new MathVec3NegateRequest()
            .value(options.value)).getValue();
    }

    /**
     * Normalize a 3D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @return Normalize a 3D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Normalize(Vector3 value) throws ApiException {
        return vec3Normalize(MathVec3NormalizeOptions.builder().value(value).build());
    }

    /**
     * Normalize a 3D vector to unit length.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @return Normalize a 3D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Normalize(MathVec3NormalizeOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Normalize(new MathVec3NormalizeRequest()
            .value(options.value)).getValue();
    }

    /**
     * Scale a 3D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @return Scale a 3D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Scale(Vector3 value, Double factor) throws ApiException {
        return vec3Scale(MathVec3ScaleOptions.builder().value(value).factor(factor).build());
    }

    /**
     * Scale a 3D vector by a scalar.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @return Scale a 3D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Scale(MathVec3ScaleOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Scale(new MathVec3ScaleRequest()
            .factor(options.factor)
            .value(options.value)).getValue();
    }

    /**
     * Subtract two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Subtract two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Subtract(Vector3 a, Vector3 b) throws ApiException {
        return vec3Subtract(MathVec3SubtractOptions.builder().a(a).b(b).build());
    }

    /**
     * Subtract two 3D vectors.
     *
     * @param options Subtract two 3D vectors.
     *
     * @return Subtract two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Subtract(MathVec3SubtractOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Subtract(new MathVec3SubtractRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the XY components of a 3D vector.
     *
     * @param value The input vector.
     *
     * @return Return the XY components of a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Xy(Vector3 value) throws ApiException {
        return vec3Xy(MathVec3XyOptions.builder().value(value).build());
    }

    /**
     * Return the XY components of a 3D vector.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @return Return the XY components of a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 vec3Xy(MathVec3XyOptions options) throws ApiException {
        return new MathAPI(configuration()).vec3Xy(new MathVec3XyRequest()
            .value(options.value)).getValue();
    }

    /**
     * Add two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @return Add two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Add(Vector4 a, Vector4 b) throws ApiException {
        return vec4Add(MathVec4AddOptions.builder().a(a).b(b).build());
    }

    /**
     * Add two 4D vectors.
     *
     * @param options Add two 4D vectors.
     *
     * @return Add two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Add(MathVec4AddOptions options) throws ApiException {
        return new MathAPI(configuration()).vec4Add(new MathVec4AddRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @return Compute the dot product of two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Dot(Vector4 a, Vector4 b) throws ApiException {
        return vec4Dot(MathVec4DotOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @return Compute the dot product of two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Dot(MathVec4DotOptions options) throws ApiException {
        return new MathAPI(configuration()).vec4Dot(new MathVec4DotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the length of a 4D vector.
     *
     * @param value The input vector.
     *
     * @return Return the length of a 4D vector.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Length(Vector4 value) throws ApiException {
        return vec4Length(MathVec4LengthOptions.builder().value(value).build());
    }

    /**
     * Return the length of a 4D vector.
     *
     * @param options Return the length of a 4D vector.
     *
     * @return Return the length of a 4D vector.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Length(MathVec4LengthOptions options) throws ApiException {
        return new MathAPI(configuration()).vec4Length(new MathVec4LengthRequest()
            .value(options.value)).getValue();
    }

    /**
     * Normalize a 4D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @return Normalize a 4D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Normalize(Vector4 value) throws ApiException {
        return vec4Normalize(MathVec4NormalizeOptions.builder().value(value).build());
    }

    /**
     * Normalize a 4D vector to unit length.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @return Normalize a 4D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Normalize(MathVec4NormalizeOptions options) throws ApiException {
        return new MathAPI(configuration()).vec4Normalize(new MathVec4NormalizeRequest()
            .value(options.value)).getValue();
    }

    /**
     * Scale a 4D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @return Scale a 4D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Scale(Vector4 value, Double factor) throws ApiException {
        return vec4Scale(MathVec4ScaleOptions.builder().value(value).factor(factor).build());
    }

    /**
     * Scale a 4D vector by a scalar.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @return Scale a 4D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Scale(MathVec4ScaleOptions options) throws ApiException {
        return new MathAPI(configuration()).vec4Scale(new MathVec4ScaleRequest()
            .factor(options.factor)
            .value(options.value)).getValue();
    }

    /**
     * Subtract two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @return Subtract two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Subtract(Vector4 a, Vector4 b) throws ApiException {
        return vec4Subtract(MathVec4SubtractOptions.builder().a(a).b(b).build());
    }

    /**
     * Subtract two 4D vectors.
     *
     * @param options Subtract two 4D vectors.
     *
     * @return Subtract two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 vec4Subtract(MathVec4SubtractOptions options) throws ApiException {
        return new MathAPI(configuration()).vec4Subtract(new MathVec4SubtractRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }
}
