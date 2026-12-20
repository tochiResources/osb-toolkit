package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.CurveAPI;
import moe.tochi.osbtk.model.ArcRequest;
import moe.tochi.osbtk.model.BooleanOperation;
import moe.tochi.osbtk.model.BooleanRequest;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.ContourListResult;
import moe.tochi.osbtk.model.CurveDistanceRequest;
import moe.tochi.osbtk.model.CurveOffsetRequest;
import moe.tochi.osbtk.model.CurvePointRequest;
import moe.tochi.osbtk.model.CurveRequest;
import moe.tochi.osbtk.model.CurveSampleRequest;
import moe.tochi.osbtk.model.CurveSpec;
import moe.tochi.osbtk.model.EllipseRequest;
import moe.tochi.osbtk.model.FitRequest;
import moe.tochi.osbtk.model.FitResult;
import moe.tochi.osbtk.model.LineIntersectRequest;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.SimplifyRequest;
import moe.tochi.osbtk.model.StrokeRequest;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.ArcOptions;
import moe.tochi.osbtk.client.BooleanOptions;
import moe.tochi.osbtk.client.CurveDistanceOptions;
import moe.tochi.osbtk.client.CurveOffsetOptions;
import moe.tochi.osbtk.client.CurveOptions;
import moe.tochi.osbtk.client.CurvePointOptions;
import moe.tochi.osbtk.client.CurveSampleOptions;
import moe.tochi.osbtk.client.EllipseOptions;
import moe.tochi.osbtk.client.FitOptions;
import moe.tochi.osbtk.client.LineIntersectOptions;
import moe.tochi.osbtk.client.SimplifyOptions;
import moe.tochi.osbtk.client.StrokeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Curve` base client.
 */
public abstract class Curve {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Sample points along a circular arc defined by center, radius and sweep angle.
     *
     * @param center The arc centre.
     * @param radius The radius.
     * @param startAngle The start angle in degrees.
     * @param sweepAngle The sweep angle in degrees.
     *
     * @return Points along a circular arc
     */
    public static moe.tochi.osbtk.model.PointListResult arc(Vector2 center, Double radius, Double startAngle, Double sweepAngle) throws ApiException {
        return arc(ArcOptions.builder().center(center).radius(radius).startAngle(startAngle).sweepAngle(sweepAngle).build());
    }

    /**
     * Sample points along a circular arc defined by center, radius and sweep angle.
     *
     * @param center The arc centre.
     * @param radius The radius.
     * @param startAngle The start angle in degrees.
     * @param sweepAngle The sweep angle in degrees.
     * @param count The number of points (default `64`).
     *
     * @return Points along a circular arc
     */
    public static moe.tochi.osbtk.model.PointListResult arc(Vector2 center, Double radius, Double startAngle, Double sweepAngle, Integer count) throws ApiException {
        return arc(ArcOptions.builder().center(center).radius(radius).startAngle(startAngle).sweepAngle(sweepAngle).count(count).build());
    }

    /**
     * Sample points along a circular arc defined by center, radius and sweep angle.
     *
     * @param options A circular-arc sampling request.
     *
     * @return Points along a circular arc
     */
    public static moe.tochi.osbtk.model.PointListResult arc(ArcOptions options) throws ApiException {
        return new CurveAPI(configuration()).arc(new ArcRequest()
            .center(options.center)
            .count(options.count)
            .radius(options.radius)
            .startAngle(options.startAngle)
            .sweepAngle(options.sweepAngle));
    }

    /**
     * Combine two closed contours with a boolean polygon operation.
     *
     * @param subject The subject polygon.
     * @param clip The clip polygon.
     * @param operation The operation to apply.
     *
     * @return The resulting contours
     */
    public static moe.tochi.osbtk.model.ContourListResult booleanOp(List<Vector2> subject, List<Vector2> clip, BooleanOperation operation) throws ApiException {
        return booleanOp(BooleanOptions.builder().subject(subject).clip(clip).operation(operation).build());
    }

    /**
     * Combine two closed contours with a boolean polygon operation.
     *
     * @param options A polygon boolean request.
     *
     * @return The resulting contours
     */
    public static moe.tochi.osbtk.model.ContourListResult booleanOp(BooleanOptions options) throws ApiException {
        return new CurveAPI(configuration()).callBoolean(new BooleanRequest()
            .clip(options.clip)
            .operation(options.operation)
            .subject(options.subject));
    }

    /**
     * Return the axis-aligned bounding box of a curve or polyline.
     *
     * @param curve The curve.
     *
     * @return The curve's axis-aligned bounding box
     */
    public static moe.tochi.osbtk.model.Box2 boundingBox(CurveSpec curve) throws ApiException {
        return boundingBox(CurveOptions.builder().curve(curve).build());
    }

    /**
     * Return the axis-aligned bounding box of a curve or polyline.
     *
     * @param options A curve query.
     *
     * @return The curve's axis-aligned bounding box
     */
    public static moe.tochi.osbtk.model.Box2 boundingBox(CurveOptions options) throws ApiException {
        return new CurveAPI(configuration()).boundingBox(new CurveRequest()
            .curve(options.curve));
    }

    /**
     * Return the signed curvature of the curve at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     *
     * @return The curvature at `t`
     */
    public static double curvature(CurveSpec curve, Double t) throws ApiException {
        return curvature(CurvePointOptions.builder().curve(curve).t(t).build());
    }

    /**
     * Return the signed curvature of the curve at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The curvature at `t`
     */
    public static double curvature(CurveSpec curve, Double t, CurvePointOptions.Builder options) throws ApiException {
        return curvature(options.curve(curve).t(t).build());
    }

    /**
     * Return the signed curvature of the curve at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @return The curvature at `t`
     */
    public static double curvature(CurvePointOptions options) throws ApiException {
        return new CurveAPI(configuration()).curvature(new CurvePointRequest()
            .byArcLength(options.byArcLength)
            .curve(options.curve)
            .t(options.t)).getValue();
    }

    /**
     * Return the shortest distance from a point to the curve.
     *
     * @param curve The curve.
     * @param point The query point.
     *
     * @return The distance from a point to the curve
     */
    public static double distanceTo(CurveSpec curve, Vector2 point) throws ApiException {
        return distanceTo(CurveDistanceOptions.builder().curve(curve).point(point).build());
    }

    /**
     * Return the shortest distance from a point to the curve.
     *
     * @param options A curve hit-test request.
     *
     * @return The distance from a point to the curve
     */
    public static double distanceTo(CurveDistanceOptions options) throws ApiException {
        return new CurveAPI(configuration()).distanceTo(new CurveDistanceRequest()
            .curve(options.curve)
            .point(options.point)).getValue();
    }

    /**
     * Sample points around an ellipse defined by center and radii.
     *
     * @param center The ellipse centre.
     * @param radiusX The horizontal radius.
     * @param radiusY The vertical radius.
     *
     * @return Points around an ellipse
     */
    public static moe.tochi.osbtk.model.PointListResult ellipse(Vector2 center, Double radiusX, Double radiusY) throws ApiException {
        return ellipse(EllipseOptions.builder().center(center).radiusX(radiusX).radiusY(radiusY).build());
    }

    /**
     * Sample points around an ellipse defined by center and radii.
     *
     * @param center The ellipse centre.
     * @param radiusX The horizontal radius.
     * @param radiusY The vertical radius.
     * @param count The number of points (default `64`).
     *
     * @return Points around an ellipse
     */
    public static moe.tochi.osbtk.model.PointListResult ellipse(Vector2 center, Double radiusX, Double radiusY, Integer count) throws ApiException {
        return ellipse(EllipseOptions.builder().center(center).radiusX(radiusX).radiusY(radiusY).count(count).build());
    }

    /**
     * Sample points around an ellipse defined by center and radii.
     *
     * @param options An ellipse sampling request.
     *
     * @return Points around an ellipse
     */
    public static moe.tochi.osbtk.model.PointListResult ellipse(EllipseOptions options) throws ApiException {
        return new CurveAPI(configuration()).ellipse(new EllipseRequest()
            .center(options.center)
            .count(options.count)
            .radiusX(options.radiusX)
            .radiusY(options.radiusY));
    }

    /**
     * Fit cubic Bezier segments to a polyline within a tolerance.
     *
     * @param points The points to fit.
     * @param tolerance The maximum allowed deviation.
     *
     * @return The fitted cubic Bézier segments
     */
    public static moe.tochi.osbtk.model.FitResult fit(List<Vector2> points, Double tolerance) throws ApiException {
        return fit(FitOptions.builder().points(points).tolerance(tolerance).build());
    }

    /**
     * Fit cubic Bezier segments to a polyline within a tolerance.
     *
     * @param options A curve-fitting request: approximate a polyline with cubic Béziers.
     *
     * @return The fitted cubic Bézier segments
     */
    public static moe.tochi.osbtk.model.FitResult fit(FitOptions options) throws ApiException {
        return new CurveAPI(configuration()).fit(new FitRequest()
            .points(options.points)
            .tolerance(options.tolerance));
    }

    /**
     * Flatten a curve into a polyline of points.
     *
     * @param curve The curve.
     *
     * @return The flattened polyline
     */
    public static moe.tochi.osbtk.model.PointListResult flatten(CurveSpec curve) throws ApiException {
        return flatten(CurveOptions.builder().curve(curve).build());
    }

    /**
     * Flatten a curve into a polyline of points.
     *
     * @param options A curve query.
     *
     * @return The flattened polyline
     */
    public static moe.tochi.osbtk.model.PointListResult flatten(CurveOptions options) throws ApiException {
        return new CurveAPI(configuration()).flatten(new CurveRequest()
            .curve(options.curve));
    }

    /**
     * Return the arc length of the curve.
     *
     * @param curve The curve.
     *
     * @return The curve's arc length
     */
    public static double length(CurveSpec curve) throws ApiException {
        return length(CurveOptions.builder().curve(curve).build());
    }

    /**
     * Return the arc length of the curve.
     *
     * @param options A curve query.
     *
     * @return The curve's arc length
     */
    public static double length(CurveOptions options) throws ApiException {
        return new CurveAPI(configuration()).length(new CurveRequest()
            .curve(options.curve)).getValue();
    }

    /**
     * Return the intersection of two line segments, or null when they do not cross.
     *
     * @param a1 The first segment's start.
     * @param a2 The first segment's end.
     * @param b1 The second segment's start.
     * @param b2 The second segment's end.
     *
     * @return The intersection point, or null
     */
    public static Vector2 lineIntersect(Vector2 a1, Vector2 a2, Vector2 b1, Vector2 b2) throws ApiException {
        return lineIntersect(LineIntersectOptions.builder().a1(a1).a2(a2).b1(b1).b2(b2).build());
    }

    /**
     * Return the intersection of two line segments, or null when they do not cross.
     *
     * @param options A line-segment intersection request.
     *
     * @return The intersection point, or null
     */
    public static Vector2 lineIntersect(LineIntersectOptions options) throws ApiException {
        return new CurveAPI(configuration()).lineIntersect(new LineIntersectRequest()
            .a1(options.a1)
            .a2(options.a2)
            .b1(options.b1)
            .b2(options.b2)).getPoint();
    }

    /**
     * Return the unit normal vector at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     *
     * @return The unit normal at `t`
     */
    public static moe.tochi.osbtk.model.Vector2 normal(CurveSpec curve, Double t) throws ApiException {
        return normal(CurvePointOptions.builder().curve(curve).t(t).build());
    }

    /**
     * Return the unit normal vector at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The unit normal at `t`
     */
    public static moe.tochi.osbtk.model.Vector2 normal(CurveSpec curve, Double t, CurvePointOptions.Builder options) throws ApiException {
        return normal(options.curve(curve).t(t).build());
    }

    /**
     * Return the unit normal vector at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @return The unit normal at `t`
     */
    public static moe.tochi.osbtk.model.Vector2 normal(CurvePointOptions options) throws ApiException {
        return new CurveAPI(configuration()).normal(new CurvePointRequest()
            .byArcLength(options.byArcLength)
            .curve(options.curve)
            .t(options.t));
    }

    /**
     * Offset a curve along its normal by a distance.
     *
     * @param curve The curve.
     * @param distance The signed offset along the curve's local normal.
     *
     * @return The polyline offset along the curve's normal
     */
    public static moe.tochi.osbtk.model.PointListResult offset(CurveSpec curve, Double distance) throws ApiException {
        return offset(CurveOffsetOptions.builder().curve(curve).distance(distance).build());
    }

    /**
     * Offset a curve along its normal by a distance.
     *
     * @param options A curve offset request.
     *
     * @return The polyline offset along the curve's normal
     */
    public static moe.tochi.osbtk.model.PointListResult offset(CurveOffsetOptions options) throws ApiException {
        return new CurveAPI(configuration()).offset(new CurveOffsetRequest()
            .curve(options.curve)
            .distance(options.distance));
    }

    /**
     * Evaluate the curve at t parametrically or by arc length.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     *
     * @return The point at `t`, parametrically or by arc length
     */
    public static moe.tochi.osbtk.model.Vector2 point(CurveSpec curve, Double t) throws ApiException {
        return point(CurvePointOptions.builder().curve(curve).t(t).build());
    }

    /**
     * Evaluate the curve at t parametrically or by arc length.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The point at `t`, parametrically or by arc length
     */
    public static moe.tochi.osbtk.model.Vector2 point(CurveSpec curve, Double t, CurvePointOptions.Builder options) throws ApiException {
        return point(options.curve(curve).t(t).build());
    }

    /**
     * Evaluate the curve at t parametrically or by arc length.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @return The point at `t`, parametrically or by arc length
     */
    public static moe.tochi.osbtk.model.Vector2 point(CurvePointOptions options) throws ApiException {
        return new CurveAPI(configuration()).point(new CurvePointRequest()
            .byArcLength(options.byArcLength)
            .curve(options.curve)
            .t(options.t));
    }

    /**
     * Sample evenly spaced points along the curve.
     *
     * @param curve The curve.
     * @param count The number of points to sample.
     *
     * @return `count` points along the curve
     */
    public static moe.tochi.osbtk.model.PointListResult sample(CurveSpec curve, Integer count) throws ApiException {
        return sample(CurveSampleOptions.builder().curve(curve).count(count).build());
    }

    /**
     * Sample evenly spaced points along the curve.
     *
     * @param curve The curve.
     * @param count The number of points to sample.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return `count` points along the curve
     */
    public static moe.tochi.osbtk.model.PointListResult sample(CurveSpec curve, Integer count, CurveSampleOptions.Builder options) throws ApiException {
        return sample(options.curve(curve).count(count).build());
    }

    /**
     * Sample evenly spaced points along the curve.
     *
     * @param options A curve sampling request.
     *
     * @return `count` points along the curve
     */
    public static moe.tochi.osbtk.model.PointListResult sample(CurveSampleOptions options) throws ApiException {
        return new CurveAPI(configuration()).sample(new CurveSampleRequest()
            .byArcLength(options.byArcLength)
            .count(options.count)
            .curve(options.curve));
    }

    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param points The polyline to simplify.
     * @param tolerance The maximum deviation to allow.
     *
     * @return The simplified polyline
     */
    public static moe.tochi.osbtk.model.PointListResult simplify(List<Vector2> points, Double tolerance) throws ApiException {
        return simplify(SimplifyOptions.builder().points(points).tolerance(tolerance).build());
    }

    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @return The simplified polyline
     */
    public static moe.tochi.osbtk.model.PointListResult simplify(SimplifyOptions options) throws ApiException {
        return new CurveAPI(configuration()).simplify(new SimplifyRequest()
            .points(options.points)
            .tolerance(options.tolerance));
    }

    /**
     * Build the closed outline of a stroked polyline with the given width.
     *
     * @param points The centreline points.
     * @param width The total stroke width.
     *
     * @return The closed stroke outline
     */
    public static moe.tochi.osbtk.model.PointListResult stroke(List<Vector2> points, Double width) throws ApiException {
        return stroke(StrokeOptions.builder().points(points).width(width).build());
    }

    /**
     * Build the closed outline of a stroked polyline with the given width.
     *
     * @param points The centreline points.
     * @param width The total stroke width.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The closed stroke outline
     */
    public static moe.tochi.osbtk.model.PointListResult stroke(List<Vector2> points, Double width, StrokeOptions.Builder options) throws ApiException {
        return stroke(options.points(points).width(width).build());
    }

    /**
     * Build the closed outline of a stroked polyline with the given width.
     *
     * @param options A polyline stroking request.
     *
     * @return The closed stroke outline
     */
    public static moe.tochi.osbtk.model.PointListResult stroke(StrokeOptions options) throws ApiException {
        return new CurveAPI(configuration()).stroke(new StrokeRequest()
            .closed(options.closed)
            .points(options.points)
            .width(options.width));
    }

    /**
     * Return the unit tangent vector at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     *
     * @return The unit tangent at `t`
     */
    public static moe.tochi.osbtk.model.Vector2 tangent(CurveSpec curve, Double t) throws ApiException {
        return tangent(CurvePointOptions.builder().curve(curve).t(t).build());
    }

    /**
     * Return the unit tangent vector at parameter t.
     *
     * @param curve The curve.
     * @param t The position in `0.0..=1.0`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The unit tangent at `t`
     */
    public static moe.tochi.osbtk.model.Vector2 tangent(CurveSpec curve, Double t, CurvePointOptions.Builder options) throws ApiException {
        return tangent(options.curve(curve).t(t).build());
    }

    /**
     * Return the unit tangent vector at parameter t.
     *
     * @param options A curve query at a parametric or arc-length position.
     *
     * @return The unit tangent at `t`
     */
    public static moe.tochi.osbtk.model.Vector2 tangent(CurvePointOptions options) throws ApiException {
        return new CurveAPI(configuration()).tangent(new CurvePointRequest()
            .byArcLength(options.byArcLength)
            .curve(options.curve)
            .t(options.t));
    }
}
