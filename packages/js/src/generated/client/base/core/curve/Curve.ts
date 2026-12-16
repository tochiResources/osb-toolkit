import type { Configuration } from '../../../../runtime';
import { CurveAPI } from '../../../../api/curve/CurveAPI';
import type { BooleanOperation } from '../../../../models/curve/BooleanOperation';
import type { Box2 } from '../../../../models/core/Box2';
import type { ContourListResult } from '../../../../models/api/curve/ContourListResult';
import type { CurveSpec } from '../../../../models/curve/CurveSpec';
import type { FitResult } from '../../../../models/api/curve/FitResult';
import type { PointListResult } from '../../../../models/api/curve/PointListResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { ArcOptions, BooleanOptions, CurveDistanceOptions, CurveOffsetOptions, CurveOptions, CurvePointOptions, CurveSampleOptions, EllipseOptions, FitOptions, LineIntersectOptions, StrokeOptions } from '../../../options';
import { isArcOptions, isBooleanOptions, isCurveDistanceOptions, isCurveOffsetOptions, isCurveOptions, isCurvePointOptions, isCurveSampleOptions, isEllipseOptions, isFitOptions, isLineIntersectOptions, isStrokeOptions } from '../../../options';

/**
 * The stateless osbClient `Curve` base client.
 */
export abstract class Curve {
    /** The stateless native bridge configuration resolved by the `Curve` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Curve` must be bound to a stateless native bridge.');
    }

    /** The generated `Curve` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Curve` must be bound to a stateless native bridge.');
    }

    /**
     * Sample points along a circular arc defined by center, radius and sweep angle.
     *
     * @param center The arc centre.
     * @param radius The radius.
     * @param startAngle The start angle in degrees.
     * @param sweepAngle The sweep angle in degrees.
     *
     * @returns Points along a circular arc
     */
    static async arc(center: Vector2, radius: number, startAngle: number, sweepAngle: number): Promise<PointListResult>;
    /**
     * Sample points along a circular arc defined by center, radius and sweep angle.
     *
     * @param center The arc centre.
     * @param radius The radius.
     * @param startAngle The start angle in degrees.
     * @param sweepAngle The sweep angle in degrees.
     * @param count The number of points (default `64`).
     *
     * @returns Points along a circular arc
     */
    static async arc(center: Vector2, radius: number, startAngle: number, sweepAngle: number, count: number | null): Promise<PointListResult>;
    /**
     * Sample points along a circular arc defined by center, radius and sweep angle.
     *
     * @param options A circular-arc sampling request.
     *
     * @returns Points along a circular arc
     */
    static async arc(options: ArcOptions): Promise<PointListResult>;
    /**
     * Sample points along a circular arc defined by center, radius and sweep angle.
     *
     * @param options A circular-arc sampling request.
     *
     * @returns Points along a circular arc
     */
    static async arc(optionsOrCenter?: ArcOptions | Vector2, radius?: number, startAngle?: number, sweepAngle?: number, count?: number | null): Promise<PointListResult> {
        const options: ArcOptions = isArcOptions(optionsOrCenter)
            ? optionsOrCenter
            : ({ center: optionsOrCenter, radius: radius, startAngle: startAngle, sweepAngle: sweepAngle, count: count } as ArcOptions);
        return new CurveAPI(this.configuration).arc(options);
    }

    /**
     * Combine two closed contours with a boolean polygon operation.
     *
     * @param clip The clip polygon.
     * @param operation The operation to apply.
     * @param subject The subject polygon.
     *
     * @returns The resulting contours
     */
    static async boolean(clip: Vector2[], operation: BooleanOperation, subject: Vector2[]): Promise<ContourListResult>;
    /**
     * Combine two closed contours with a boolean polygon operation.
     *
     * @param options A polygon boolean request.
     *
     * @returns The resulting contours
     */
    static async boolean(options: BooleanOptions): Promise<ContourListResult>;
    /**
     * Combine two closed contours with a boolean polygon operation.
     *
     * @param options A polygon boolean request.
     *
     * @returns The resulting contours
     */
    static async boolean(optionsOrClip?: BooleanOptions | Vector2[], operation?: BooleanOperation, subject?: Vector2[]): Promise<ContourListResult> {
        const options: BooleanOptions = isBooleanOptions(optionsOrClip)
            ? optionsOrClip
            : ({ clip: optionsOrClip, operation: operation, subject: subject } as BooleanOptions);
        return new CurveAPI(this.configuration)._boolean(options);
    }

    /**
     * Return the axis-aligned bounding box of a curve or polyline.
     *
     * @param curve The curve.
     *
     * @returns The curve's axis-aligned bounding box
     */
    static async boundingBox(curve: CurveSpec): Promise<Box2>;
    /**
     * Return the axis-aligned bounding box of a curve or polyline.
     *
     * @param options A curve query.
     *
     * @returns The curve's axis-aligned bounding box
     */
    static async boundingBox(options: CurveOptions): Promise<Box2>;
    /**
     * Return the axis-aligned bounding box of a curve or polyline.
     *
     * @param options A curve query.
     *
     * @returns The curve's axis-aligned bounding box
     */
    static async boundingBox(optionsOrCurve?: CurveOptions | CurveSpec): Promise<Box2> {
        const options: CurveOptions = isCurveOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve } as CurveOptions);
        return new CurveAPI(this.configuration).boundingBox(options);
    }

    /**
     * Return the signed curvature of the curve at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     *
     * @returns The curvature at `t`
     */
    static async curvature(curve: CurveSpec, t: number): Promise<number>;
    /**
     * Return the signed curvature of the curve at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     * @param byArcLength Sample by arc length instead of the raw parameter (default `false`).
     *
     * @returns The curvature at `t`
     */
    static async curvature(curve: CurveSpec, t: number, byArcLength: boolean | null): Promise<number>;
    /**
     * Return the signed curvature of the curve at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @returns The curvature at `t`
     */
    static async curvature(options: CurvePointOptions): Promise<number>;
    /**
     * Return the signed curvature of the curve at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @returns The curvature at `t`
     */
    static async curvature(optionsOrCurve?: CurvePointOptions | CurveSpec, t?: number, byArcLength?: boolean | null): Promise<number> {
        const options: CurvePointOptions = isCurvePointOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve, t: t, byArcLength: byArcLength } as CurvePointOptions);
        return (await new CurveAPI(this.configuration).curvature(options)).value;
    }

    /**
     * Return the shortest distance from a point to the curve.
     *
     * @param curve The curve.
     * @param point The query point.
     *
     * @returns The distance from a point to the curve
     */
    static async distanceTo(curve: CurveSpec, point: Vector2): Promise<number>;
    /**
     * Return the shortest distance from a point to the curve.
     *
     * @param options A curve hit-test request.
     *
     * @returns The distance from a point to the curve
     */
    static async distanceTo(options: CurveDistanceOptions): Promise<number>;
    /**
     * Return the shortest distance from a point to the curve.
     *
     * @param options A curve hit-test request.
     *
     * @returns The distance from a point to the curve
     */
    static async distanceTo(optionsOrCurve?: CurveDistanceOptions | CurveSpec, point?: Vector2): Promise<number> {
        const options: CurveDistanceOptions = isCurveDistanceOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve, point: point } as CurveDistanceOptions);
        return (await new CurveAPI(this.configuration).distanceTo(options)).value;
    }

    /**
     * Sample points around an ellipse defined by center and radii.
     *
     * @param center The ellipse centre.
     * @param radiusX The horizontal radius.
     * @param radiusY The vertical radius.
     *
     * @returns Points around an ellipse
     */
    static async ellipse(center: Vector2, radiusX: number, radiusY: number): Promise<PointListResult>;
    /**
     * Sample points around an ellipse defined by center and radii.
     *
     * @param center The ellipse centre.
     * @param radiusX The horizontal radius.
     * @param radiusY The vertical radius.
     * @param count The number of points (default `64`).
     *
     * @returns Points around an ellipse
     */
    static async ellipse(center: Vector2, radiusX: number, radiusY: number, count: number | null): Promise<PointListResult>;
    /**
     * Sample points around an ellipse defined by center and radii.
     *
     * @param options An ellipse sampling request.
     *
     * @returns Points around an ellipse
     */
    static async ellipse(options: EllipseOptions): Promise<PointListResult>;
    /**
     * Sample points around an ellipse defined by center and radii.
     *
     * @param options An ellipse sampling request.
     *
     * @returns Points around an ellipse
     */
    static async ellipse(optionsOrCenter?: EllipseOptions | Vector2, radiusX?: number, radiusY?: number, count?: number | null): Promise<PointListResult> {
        const options: EllipseOptions = isEllipseOptions(optionsOrCenter)
            ? optionsOrCenter
            : ({ center: optionsOrCenter, radiusX: radiusX, radiusY: radiusY, count: count } as EllipseOptions);
        return new CurveAPI(this.configuration).ellipse(options);
    }

    /**
     * Fit cubic Bezier segments to a polyline within a tolerance.
     *
     * @param points The points to fit.
     * @param tolerance The maximum allowed deviation.
     *
     * @returns The fitted cubic Bézier segments
     */
    static async fit(points: Vector2[], tolerance: number): Promise<FitResult>;
    /**
     * Fit cubic Bezier segments to a polyline within a tolerance.
     *
     * @param options A curve-fitting request: approximate a polyline with cubic Béziers.
     *
     * @returns The fitted cubic Bézier segments
     */
    static async fit(options: FitOptions): Promise<FitResult>;
    /**
     * Fit cubic Bezier segments to a polyline within a tolerance.
     *
     * @param options A curve-fitting request: approximate a polyline with cubic Béziers.
     *
     * @returns The fitted cubic Bézier segments
     */
    static async fit(optionsOrPoints?: FitOptions | Vector2[], tolerance?: number): Promise<FitResult> {
        const options: FitOptions = isFitOptions(optionsOrPoints)
            ? optionsOrPoints
            : ({ points: optionsOrPoints, tolerance: tolerance } as FitOptions);
        return new CurveAPI(this.configuration).fit(options);
    }

    /**
     * Flatten a curve into a polyline of points.
     *
     * @param curve The curve.
     *
     * @returns The flattened polyline
     */
    static async flatten(curve: CurveSpec): Promise<PointListResult>;
    /**
     * Flatten a curve into a polyline of points.
     *
     * @param options A curve query.
     *
     * @returns The flattened polyline
     */
    static async flatten(options: CurveOptions): Promise<PointListResult>;
    /**
     * Flatten a curve into a polyline of points.
     *
     * @param options A curve query.
     *
     * @returns The flattened polyline
     */
    static async flatten(optionsOrCurve?: CurveOptions | CurveSpec): Promise<PointListResult> {
        const options: CurveOptions = isCurveOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve } as CurveOptions);
        return new CurveAPI(this.configuration).flatten(options);
    }

    /**
     * Return the arc length of the curve.
     *
     * @param curve The curve.
     *
     * @returns The curve's arc length
     */
    static async length(curve: CurveSpec): Promise<number>;
    /**
     * Return the arc length of the curve.
     *
     * @param options A curve query.
     *
     * @returns The curve's arc length
     */
    static async length(options: CurveOptions): Promise<number>;
    /**
     * Return the arc length of the curve.
     *
     * @param options A curve query.
     *
     * @returns The curve's arc length
     */
    static async length(optionsOrCurve?: CurveOptions | CurveSpec): Promise<number> {
        const options: CurveOptions = isCurveOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve } as CurveOptions);
        return (await new CurveAPI(this.configuration).length(options)).value;
    }

    /**
     * Return the intersection of two line segments, or null when they do not cross.
     *
     * @param a1 The first segment's start.
     * @param a2 The first segment's end.
     * @param b1 The second segment's start.
     * @param b2 The second segment's end.
     *
     * @returns The intersection point, or null
     */
    static async lineIntersect(a1: Vector2, a2: Vector2, b1: Vector2, b2: Vector2): Promise<Vector2 | null>;
    /**
     * Return the intersection of two line segments, or null when they do not cross.
     *
     * @param options A line-segment intersection request.
     *
     * @returns The intersection point, or null
     */
    static async lineIntersect(options: LineIntersectOptions): Promise<Vector2 | null>;
    /**
     * Return the intersection of two line segments, or null when they do not cross.
     *
     * @param options A line-segment intersection request.
     *
     * @returns The intersection point, or null
     */
    static async lineIntersect(optionsOrA1?: LineIntersectOptions | Vector2, a2?: Vector2, b1?: Vector2, b2?: Vector2): Promise<Vector2 | null> {
        const options: LineIntersectOptions = isLineIntersectOptions(optionsOrA1)
            ? optionsOrA1
            : ({ a1: optionsOrA1, a2: a2, b1: b1, b2: b2 } as LineIntersectOptions);
        return (await new CurveAPI(this.configuration).lineIntersect(options)).point ?? null;
    }

    /**
     * Return the unit normal vector at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     *
     * @returns The unit normal at `t`
     */
    static async normal(curve: CurveSpec, t: number): Promise<Vector2>;
    /**
     * Return the unit normal vector at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     * @param byArcLength Sample by arc length instead of the raw parameter (default `false`).
     *
     * @returns The unit normal at `t`
     */
    static async normal(curve: CurveSpec, t: number, byArcLength: boolean | null): Promise<Vector2>;
    /**
     * Return the unit normal vector at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @returns The unit normal at `t`
     */
    static async normal(options: CurvePointOptions): Promise<Vector2>;
    /**
     * Return the unit normal vector at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @returns The unit normal at `t`
     */
    static async normal(optionsOrCurve?: CurvePointOptions | CurveSpec, t?: number, byArcLength?: boolean | null): Promise<Vector2> {
        const options: CurvePointOptions = isCurvePointOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve, t: t, byArcLength: byArcLength } as CurvePointOptions);
        return new CurveAPI(this.configuration).normal(options);
    }

    /**
     * Offset a curve along its normal by a distance.
     *
     * @param curve The curve.
     * @param distance The signed offset along the curve's local normal.
     *
     * @returns The polyline offset along the curve's normal
     */
    static async offset(curve: CurveSpec, distance: number): Promise<PointListResult>;
    /**
     * Offset a curve along its normal by a distance.
     *
     * @param options A curve offset request.
     *
     * @returns The polyline offset along the curve's normal
     */
    static async offset(options: CurveOffsetOptions): Promise<PointListResult>;
    /**
     * Offset a curve along its normal by a distance.
     *
     * @param options A curve offset request.
     *
     * @returns The polyline offset along the curve's normal
     */
    static async offset(optionsOrCurve?: CurveOffsetOptions | CurveSpec, distance?: number): Promise<PointListResult> {
        const options: CurveOffsetOptions = isCurveOffsetOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve, distance: distance } as CurveOffsetOptions);
        return new CurveAPI(this.configuration).offset(options);
    }

    /**
     * Evaluate the curve at t parametrically or by arc length.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     *
     * @returns The point at `t`, parametrically or by arc length
     */
    static async point(curve: CurveSpec, t: number): Promise<Vector2>;
    /**
     * Evaluate the curve at t parametrically or by arc length.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     * @param byArcLength Sample by arc length instead of the raw parameter (default `false`).
     *
     * @returns The point at `t`, parametrically or by arc length
     */
    static async point(curve: CurveSpec, t: number, byArcLength: boolean | null): Promise<Vector2>;
    /**
     * Evaluate the curve at t parametrically or by arc length.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @returns The point at `t`, parametrically or by arc length
     */
    static async point(options: CurvePointOptions): Promise<Vector2>;
    /**
     * Evaluate the curve at t parametrically or by arc length.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @returns The point at `t`, parametrically or by arc length
     */
    static async point(optionsOrCurve?: CurvePointOptions | CurveSpec, t?: number, byArcLength?: boolean | null): Promise<Vector2> {
        const options: CurvePointOptions = isCurvePointOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve, t: t, byArcLength: byArcLength } as CurvePointOptions);
        return new CurveAPI(this.configuration).point(options);
    }

    /**
     * Sample evenly spaced points along the curve.
     *
     * @param count The number of points to sample.
     * @param curve The curve.
     *
     * @returns `count` points along the curve
     */
    static async sample(count: number, curve: CurveSpec): Promise<PointListResult>;
    /**
     * Sample evenly spaced points along the curve.
     *
     * @param count The number of points to sample.
     * @param curve The curve.
     * @param byArcLength Sample by arc length instead of the raw parameter (default `false`).
     *
     * @returns `count` points along the curve
     */
    static async sample(count: number, curve: CurveSpec, byArcLength: boolean | null): Promise<PointListResult>;
    /**
     * Sample evenly spaced points along the curve.
     *
     * @param options A curve sampling request.
     *
     * @returns `count` points along the curve
     */
    static async sample(options: CurveSampleOptions): Promise<PointListResult>;
    /**
     * Sample evenly spaced points along the curve.
     *
     * @param options A curve sampling request.
     *
     * @returns `count` points along the curve
     */
    static async sample(optionsOrCount?: CurveSampleOptions | number, curve?: CurveSpec, byArcLength?: boolean | null): Promise<PointListResult> {
        const options: CurveSampleOptions = isCurveSampleOptions(optionsOrCount)
            ? optionsOrCount
            : ({ count: optionsOrCount, curve: curve, byArcLength: byArcLength } as CurveSampleOptions);
        return new CurveAPI(this.configuration).sample(options);
    }

    /**
     * Build the closed outline of a stroked polyline with the given width.
     *
     * @param points The centreline points.
     * @param width The total stroke width.
     *
     * @returns The closed stroke outline
     */
    static async stroke(points: Vector2[], width: number): Promise<PointListResult>;
    /**
     * Build the closed outline of a stroked polyline with the given width.
     *
     * @param points The centreline points.
     * @param width The total stroke width.
     * @param closed Whether the centreline is closed (default `false`).
     *
     * @returns The closed stroke outline
     */
    static async stroke(points: Vector2[], width: number, closed: boolean | null): Promise<PointListResult>;
    /**
     * Build the closed outline of a stroked polyline with the given width.
     *
     * @param options A polyline stroking request.
     *
     * @returns The closed stroke outline
     */
    static async stroke(options: StrokeOptions): Promise<PointListResult>;
    /**
     * Build the closed outline of a stroked polyline with the given width.
     *
     * @param options A polyline stroking request.
     *
     * @returns The closed stroke outline
     */
    static async stroke(optionsOrPoints?: StrokeOptions | Vector2[], width?: number, closed?: boolean | null): Promise<PointListResult> {
        const options: StrokeOptions = isStrokeOptions(optionsOrPoints)
            ? optionsOrPoints
            : ({ points: optionsOrPoints, width: width, closed: closed } as StrokeOptions);
        return new CurveAPI(this.configuration).stroke(options);
    }

    /**
     * Return the unit tangent vector at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     *
     * @returns The unit tangent at `t`
     */
    static async tangent(curve: CurveSpec, t: number): Promise<Vector2>;
    /**
     * Return the unit tangent vector at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     * @param byArcLength Sample by arc length instead of the raw parameter (default `false`).
     *
     * @returns The unit tangent at `t`
     */
    static async tangent(curve: CurveSpec, t: number, byArcLength: boolean | null): Promise<Vector2>;
    /**
     * Return the unit tangent vector at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @returns The unit tangent at `t`
     */
    static async tangent(options: CurvePointOptions): Promise<Vector2>;
    /**
     * Return the unit tangent vector at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @returns The unit tangent at `t`
     */
    static async tangent(optionsOrCurve?: CurvePointOptions | CurveSpec, t?: number, byArcLength?: boolean | null): Promise<Vector2> {
        const options: CurvePointOptions = isCurvePointOptions(optionsOrCurve)
            ? optionsOrCurve
            : ({ curve: optionsOrCurve, t: t, byArcLength: byArcLength } as CurvePointOptions);
        return new CurveAPI(this.configuration).tangent(options);
    }
}
