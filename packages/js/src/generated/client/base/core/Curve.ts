import type { Configuration } from '../../../runtime';
import { CurveAPI } from '../../../api/curve/CurveAPI';
import type { BooleanOperation } from '../../../models/curve/BooleanOperation';
import type { Box2 } from '../../../models/core/Box2';
import type { ContourListResult } from '../../../models/api/curve/ContourListResult';
import type { CurveSpec } from '../../../models/curve/CurveSpec';
import type { FitResult } from '../../../models/api/curve/FitResult';
import type { PointListResult } from '../../../models/api/curve/PointListResult';
import type { Vector2 } from '../../../models/core/Vector2';
import type { ArcOptions, BooleanOptions, CurveDistanceOptions, CurveOffsetOptions, CurveOptions, CurvePointOptions, CurveSampleOptions, EllipseOptions, FitOptions, LineIntersectOptions, SimplifyOptions, StrokeOptions } from '../../options';
import { isArcOptions, isBooleanOptions, isCurveDistanceOptions, isCurveOffsetOptions, isCurveOptions, isCurvePointOptions, isCurveSampleOptions, isEllipseOptions, isFitOptions, isLineIntersectOptions, isSimplifyOptions, isStrokeOptions } from '../../options';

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
    static async arc(...args: unknown[]): Promise<PointListResult> {
        const options: ArcOptions =
            args.length === 1 && isArcOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ center: args[0], radius: args[1], startAngle: args[2], sweepAngle: args[3] } as ArcOptions)
            : args.length === 5
            ? ({ center: args[0], radius: args[1], startAngle: args[2], sweepAngle: args[3], count: args[4] } as ArcOptions)
            : (() => {
                  throw new TypeError(`arc: unsupported arguments`);
              })();
        return new CurveAPI(this.configuration).arc(options);
    }

    /**
     * Combine two closed contours with a boolean polygon operation.
     *
     * @param subject The subject polygon.
     * @param clip The clip polygon.
     * @param operation The operation to apply.
     *
     * @returns The resulting contours
     */
    static async boolean(subject: Vector2[], clip: Vector2[], operation: BooleanOperation): Promise<ContourListResult>;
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
    static async boolean(...args: unknown[]): Promise<ContourListResult> {
        const options: BooleanOptions =
            args.length === 1 && isBooleanOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ subject: args[0], clip: args[1], operation: args[2] } as BooleanOptions)
            : (() => {
                  throw new TypeError(`boolean: unsupported arguments`);
              })();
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
    static async boundingBox(...args: unknown[]): Promise<Box2> {
        const options: CurveOptions =
            args.length === 1 && isCurveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ curve: args[0] } as CurveOptions)
            : (() => {
                  throw new TypeError(`boundingBox: unsupported arguments`);
              })();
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
     * @param options The remaining options (`byArcLength`).
     *
     * @returns The curvature at `t`
     */
    static async curvature(curve: CurveSpec, t: number, options?: Omit<CurvePointOptions, 'curve' | 't'>): Promise<number>;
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
    static async curvature(...args: unknown[]): Promise<number> {
        const options: CurvePointOptions =
            args.length === 1 && isCurvePointOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ curve: args[0], t: args[1] } as CurvePointOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), curve: args[0], t: args[1] } as CurvePointOptions)
            : (() => {
                  throw new TypeError(`curvature: unsupported arguments`);
              })();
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
    static async distanceTo(...args: unknown[]): Promise<number> {
        const options: CurveDistanceOptions =
            args.length === 1 && isCurveDistanceOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ curve: args[0], point: args[1] } as CurveDistanceOptions)
            : (() => {
                  throw new TypeError(`distanceTo: unsupported arguments`);
              })();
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
    static async ellipse(...args: unknown[]): Promise<PointListResult> {
        const options: EllipseOptions =
            args.length === 1 && isEllipseOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ center: args[0], radiusX: args[1], radiusY: args[2] } as EllipseOptions)
            : args.length === 4
            ? ({ center: args[0], radiusX: args[1], radiusY: args[2], count: args[3] } as EllipseOptions)
            : (() => {
                  throw new TypeError(`ellipse: unsupported arguments`);
              })();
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
    static async fit(...args: unknown[]): Promise<FitResult> {
        const options: FitOptions =
            args.length === 1 && isFitOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ points: args[0], tolerance: args[1] } as FitOptions)
            : (() => {
                  throw new TypeError(`fit: unsupported arguments`);
              })();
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
    static async flatten(...args: unknown[]): Promise<PointListResult> {
        const options: CurveOptions =
            args.length === 1 && isCurveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ curve: args[0] } as CurveOptions)
            : (() => {
                  throw new TypeError(`flatten: unsupported arguments`);
              })();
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
    static async length(...args: unknown[]): Promise<number> {
        const options: CurveOptions =
            args.length === 1 && isCurveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ curve: args[0] } as CurveOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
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
    static async lineIntersect(...args: unknown[]): Promise<Vector2 | null> {
        const options: LineIntersectOptions =
            args.length === 1 && isLineIntersectOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ a1: args[0], a2: args[1], b1: args[2], b2: args[3] } as LineIntersectOptions)
            : (() => {
                  throw new TypeError(`lineIntersect: unsupported arguments`);
              })();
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
     * @param options The remaining options (`byArcLength`).
     *
     * @returns The unit normal at `t`
     */
    static async normal(curve: CurveSpec, t: number, options?: Omit<CurvePointOptions, 'curve' | 't'>): Promise<Vector2>;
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
    static async normal(...args: unknown[]): Promise<Vector2> {
        const options: CurvePointOptions =
            args.length === 1 && isCurvePointOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ curve: args[0], t: args[1] } as CurvePointOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), curve: args[0], t: args[1] } as CurvePointOptions)
            : (() => {
                  throw new TypeError(`normal: unsupported arguments`);
              })();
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
    static async offset(...args: unknown[]): Promise<PointListResult> {
        const options: CurveOffsetOptions =
            args.length === 1 && isCurveOffsetOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ curve: args[0], distance: args[1] } as CurveOffsetOptions)
            : (() => {
                  throw new TypeError(`offset: unsupported arguments`);
              })();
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
     * @param options The remaining options (`byArcLength`).
     *
     * @returns The point at `t`, parametrically or by arc length
     */
    static async point(curve: CurveSpec, t: number, options?: Omit<CurvePointOptions, 'curve' | 't'>): Promise<Vector2>;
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
    static async point(...args: unknown[]): Promise<Vector2> {
        const options: CurvePointOptions =
            args.length === 1 && isCurvePointOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ curve: args[0], t: args[1] } as CurvePointOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), curve: args[0], t: args[1] } as CurvePointOptions)
            : (() => {
                  throw new TypeError(`point: unsupported arguments`);
              })();
        return new CurveAPI(this.configuration).point(options);
    }

    /**
     * Sample evenly spaced points along the curve.
     *
     * @param curve The curve.
     * @param count The number of points to sample.
     *
     * @returns `count` points along the curve
     */
    static async sample(curve: CurveSpec, count: number): Promise<PointListResult>;
    /**
     * Sample evenly spaced points along the curve.
     *
     * @param curve The curve.
     * @param count The number of points to sample.
     * @param options The remaining options (`byArcLength`).
     *
     * @returns `count` points along the curve
     */
    static async sample(curve: CurveSpec, count: number, options?: Omit<CurveSampleOptions, 'curve' | 'count'>): Promise<PointListResult>;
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
    static async sample(...args: unknown[]): Promise<PointListResult> {
        const options: CurveSampleOptions =
            args.length === 1 && isCurveSampleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ curve: args[0], count: args[1] } as CurveSampleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), curve: args[0], count: args[1] } as CurveSampleOptions)
            : (() => {
                  throw new TypeError(`sample: unsupported arguments`);
              })();
        return new CurveAPI(this.configuration).sample(options);
    }

    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param points The polyline to simplify.
     * @param tolerance The maximum deviation to allow.
     *
     * @returns The simplified polyline
     */
    static async simplify(points: Vector2[], tolerance: number): Promise<PointListResult>;
    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @returns The simplified polyline
     */
    static async simplify(options: SimplifyOptions): Promise<PointListResult>;
    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @returns The simplified polyline
     */
    static async simplify(...args: unknown[]): Promise<PointListResult> {
        const options: SimplifyOptions =
            args.length === 1 && isSimplifyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ points: args[0], tolerance: args[1] } as SimplifyOptions)
            : (() => {
                  throw new TypeError(`simplify: unsupported arguments`);
              })();
        return new CurveAPI(this.configuration).simplify(options);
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
     * @param options The remaining options (`closed`).
     *
     * @returns The closed stroke outline
     */
    static async stroke(points: Vector2[], width: number, options?: Omit<StrokeOptions, 'points' | 'width'>): Promise<PointListResult>;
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
    static async stroke(...args: unknown[]): Promise<PointListResult> {
        const options: StrokeOptions =
            args.length === 1 && isStrokeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ points: args[0], width: args[1] } as StrokeOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), points: args[0], width: args[1] } as StrokeOptions)
            : (() => {
                  throw new TypeError(`stroke: unsupported arguments`);
              })();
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
     * @param options The remaining options (`byArcLength`).
     *
     * @returns The unit tangent at `t`
     */
    static async tangent(curve: CurveSpec, t: number, options?: Omit<CurvePointOptions, 'curve' | 't'>): Promise<Vector2>;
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
    static async tangent(...args: unknown[]): Promise<Vector2> {
        const options: CurvePointOptions =
            args.length === 1 && isCurvePointOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ curve: args[0], t: args[1] } as CurvePointOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), curve: args[0], t: args[1] } as CurvePointOptions)
            : (() => {
                  throw new TypeError(`tangent: unsupported arguments`);
              })();
        return new CurveAPI(this.configuration).tangent(options);
    }
}
