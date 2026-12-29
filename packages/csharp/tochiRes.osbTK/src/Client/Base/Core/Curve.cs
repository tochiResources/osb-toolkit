#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Curve` base client.
/// </summary>
public abstract class Curve
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Curve` API client bound to the stateless native bridge.</summary>
    protected static CurveAPI Api =>
        new CurveAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    /// </summary>
    /// <param name="center">The arc centre.</param>
    /// <param name="radius">The radius.</param>
    /// <param name="startAngle">The start angle in degrees.</param>
    /// <param name="sweepAngle">The sweep angle in degrees.</param>
    /// <returns>Points along a circular arc</returns>
    public static Model.PointListResult Arc(Model.Vector2 center, double radius, double startAngle, double sweepAngle) =>
        Arc(new ArcOptions { Center = center, Radius = radius, StartAngle = startAngle, SweepAngle = sweepAngle });

    /// <summary>
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    /// </summary>
    /// <param name="center">The arc centre.</param>
    /// <param name="radius">The radius.</param>
    /// <param name="startAngle">The start angle in degrees.</param>
    /// <param name="sweepAngle">The sweep angle in degrees.</param>
    /// <param name="count">The number of points (default `64`).</param>
    /// <returns>Points along a circular arc</returns>
    public static Model.PointListResult Arc(Model.Vector2 center, double radius, double startAngle, double sweepAngle, int? count) =>
        Arc(new ArcOptions { Center = center, Radius = radius, StartAngle = startAngle, SweepAngle = sweepAngle, Count = count });

    /// <summary>
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    /// </summary>
    /// <param name="options">A circular-arc sampling request.</param>
    /// <returns>Points along a circular arc</returns>
    public static Model.PointListResult Arc(ArcOptions options) => Api.Arc(new Model.ArcRequest(center: options.Center, count: options.Count, radius: options.Radius, startAngle: options.StartAngle, sweepAngle: options.SweepAngle));

    /// <summary>
    /// Combine two closed contours with a boolean polygon operation.
    /// </summary>
    /// <param name="subject">The subject polygon.</param>
    /// <param name="clip">The clip polygon.</param>
    /// <param name="operation">The operation to apply.</param>
    /// <returns>The resulting contours</returns>
    public static Model.ContourListResult Boolean(List<Model.Vector2> subject, List<Model.Vector2> clip, Model.BooleanOperation operation) =>
        Boolean(new BooleanOptions { Subject = subject, Clip = clip, Operation = operation });

    /// <summary>
    /// Combine two closed contours with a boolean polygon operation.
    /// </summary>
    /// <param name="options">A polygon boolean request.</param>
    /// <returns>The resulting contours</returns>
    public static Model.ContourListResult Boolean(BooleanOptions options) => Api.Boolean(new Model.BooleanRequest(clip: options.Clip, operation: options.Operation, subject: options.Subject));

    /// <summary>
    /// Return the axis-aligned bounding box of a curve or polyline.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <returns>The curve's axis-aligned bounding box</returns>
    public static Model.Box2 BoundingBox(Model.CurveSpec curve) =>
        BoundingBox(new CurveOptions { Curve = curve });

    /// <summary>
    /// Return the axis-aligned bounding box of a curve or polyline.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The curve's axis-aligned bounding box</returns>
    public static Model.Box2 BoundingBox(CurveOptions options) => Api.BoundingBox(new Model.CurveRequest(curve: options.Curve));

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="t">The position in `0.0..=1.0`.</param>
    /// <returns>The curvature at `t`</returns>
    public static double Curvature(Model.CurveSpec curve, double t) =>
        Curvature(new CurvePointOptions { Curve = curve, T = t });

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="t">The position in `0.0..=1.0`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The curvature at `t`</returns>
    public static double Curvature(Model.CurveSpec curve, double t, CurvePointOptions options)
    {
        options.Curve = curve;
        options.T = t;
        return Curvature(options);
    }

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The curvature at `t`</returns>
    public static double Curvature(CurvePointOptions options) => Api.Curvature(new Model.CurvePointRequest(byArcLength: options.ByArcLength, curve: options.Curve, t: options.T)).Value;

    /// <summary>
    /// Return the shortest distance from a point to the curve.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="point">The query point.</param>
    /// <returns>The distance from a point to the curve</returns>
    public static double DistanceTo(Model.CurveSpec curve, Model.Vector2 point) =>
        DistanceTo(new CurveDistanceOptions { Curve = curve, Point = point });

    /// <summary>
    /// Return the shortest distance from a point to the curve.
    /// </summary>
    /// <param name="options">A curve hit-test request.</param>
    /// <returns>The distance from a point to the curve</returns>
    public static double DistanceTo(CurveDistanceOptions options) => Api.DistanceTo(new Model.CurveDistanceRequest(curve: options.Curve, point: options.Point)).Value;

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="center">The ellipse centre.</param>
    /// <param name="radiusX">The horizontal radius.</param>
    /// <param name="radiusY">The vertical radius.</param>
    /// <returns>Points around an ellipse</returns>
    public static Model.PointListResult Ellipse(Model.Vector2 center, double radiusX, double radiusY) =>
        Ellipse(new EllipseOptions { Center = center, RadiusX = radiusX, RadiusY = radiusY });

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="center">The ellipse centre.</param>
    /// <param name="radiusX">The horizontal radius.</param>
    /// <param name="radiusY">The vertical radius.</param>
    /// <param name="count">The number of points (default `64`).</param>
    /// <returns>Points around an ellipse</returns>
    public static Model.PointListResult Ellipse(Model.Vector2 center, double radiusX, double radiusY, int? count) =>
        Ellipse(new EllipseOptions { Center = center, RadiusX = radiusX, RadiusY = radiusY, Count = count });

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="options">An ellipse sampling request.</param>
    /// <returns>Points around an ellipse</returns>
    public static Model.PointListResult Ellipse(EllipseOptions options) => Api.Ellipse(new Model.EllipseRequest(center: options.Center, count: options.Count, radiusX: options.RadiusX, radiusY: options.RadiusY));

    /// <summary>
    /// Fit cubic Bezier segments to a polyline within a tolerance.
    /// </summary>
    /// <param name="points">The points to fit.</param>
    /// <param name="tolerance">The maximum allowed deviation.</param>
    /// <returns>The fitted cubic Bézier segments</returns>
    public static Model.FitResult Fit(List<Model.Vector2> points, double tolerance) =>
        Fit(new FitOptions { Points = points, Tolerance = tolerance });

    /// <summary>
    /// Fit cubic Bezier segments to a polyline within a tolerance.
    /// </summary>
    /// <param name="options">A curve-fitting request: approximate a polyline with cubic Béziers.</param>
    /// <returns>The fitted cubic Bézier segments</returns>
    public static Model.FitResult Fit(FitOptions options) => Api.Fit(new Model.FitRequest(points: options.Points, tolerance: options.Tolerance));

    /// <summary>
    /// Flatten a curve into a polyline of points.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <returns>The flattened polyline</returns>
    public static Model.PointListResult Flatten(Model.CurveSpec curve) =>
        Flatten(new CurveOptions { Curve = curve });

    /// <summary>
    /// Flatten a curve into a polyline of points.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The flattened polyline</returns>
    public static Model.PointListResult Flatten(CurveOptions options) => Api.Flatten(new Model.CurveRequest(curve: options.Curve));

    /// <summary>
    /// Return the arc length of the curve.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <returns>The curve's arc length</returns>
    public static double Length(Model.CurveSpec curve) =>
        Length(new CurveOptions { Curve = curve });

    /// <summary>
    /// Return the arc length of the curve.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The curve's arc length</returns>
    public static double Length(CurveOptions options) => Api.Length(new Model.CurveRequest(curve: options.Curve)).Value;

    /// <summary>
    /// Return the intersection of two line segments, or null when they do not cross.
    /// </summary>
    /// <param name="a1">The first segment's start.</param>
    /// <param name="a2">The first segment's end.</param>
    /// <param name="b1">The second segment's start.</param>
    /// <param name="b2">The second segment's end.</param>
    /// <returns>The intersection point, or null</returns>
    public static Model.Vector2 LineIntersect(Model.Vector2 a1, Model.Vector2 a2, Model.Vector2 b1, Model.Vector2 b2) =>
        LineIntersect(new LineIntersectOptions { A1 = a1, A2 = a2, B1 = b1, B2 = b2 });

    /// <summary>
    /// Return the intersection of two line segments, or null when they do not cross.
    /// </summary>
    /// <param name="options">A line-segment intersection request.</param>
    /// <returns>The intersection point, or null</returns>
    public static Model.Vector2 LineIntersect(LineIntersectOptions options) => Api.LineIntersect(new Model.LineIntersectRequest(a1: options.A1, a2: options.A2, b1: options.B1, b2: options.B2)).Point;

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="t">The position in `0.0..=1.0`.</param>
    /// <returns>The unit normal at `t`</returns>
    public static Model.Vector2 Normal(Model.CurveSpec curve, double t) =>
        Normal(new CurvePointOptions { Curve = curve, T = t });

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="t">The position in `0.0..=1.0`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The unit normal at `t`</returns>
    public static Model.Vector2 Normal(Model.CurveSpec curve, double t, CurvePointOptions options)
    {
        options.Curve = curve;
        options.T = t;
        return Normal(options);
    }

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The unit normal at `t`</returns>
    public static Model.Vector2 Normal(CurvePointOptions options) => Api.Normal(new Model.CurvePointRequest(byArcLength: options.ByArcLength, curve: options.Curve, t: options.T));

    /// <summary>
    /// Offset a curve along its normal by a distance.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="distance">The signed offset along the curve's local normal.</param>
    /// <returns>The polyline offset along the curve's normal</returns>
    public static Model.PointListResult Offset(Model.CurveSpec curve, double distance) =>
        Offset(new CurveOffsetOptions { Curve = curve, Distance = distance });

    /// <summary>
    /// Offset a curve along its normal by a distance.
    /// </summary>
    /// <param name="options">A curve offset request.</param>
    /// <returns>The polyline offset along the curve's normal</returns>
    public static Model.PointListResult Offset(CurveOffsetOptions options) => Api.Offset(new Model.CurveOffsetRequest(curve: options.Curve, distance: options.Distance));

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="t">The position in `0.0..=1.0`.</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public static Model.Vector2 Point(Model.CurveSpec curve, double t) =>
        Point(new CurvePointOptions { Curve = curve, T = t });

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="t">The position in `0.0..=1.0`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public static Model.Vector2 Point(Model.CurveSpec curve, double t, CurvePointOptions options)
    {
        options.Curve = curve;
        options.T = t;
        return Point(options);
    }

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public static Model.Vector2 Point(CurvePointOptions options) => Api.Point(new Model.CurvePointRequest(byArcLength: options.ByArcLength, curve: options.Curve, t: options.T));

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="count">The number of points to sample.</param>
    /// <returns>`count` points along the curve</returns>
    public static Model.PointListResult Sample(Model.CurveSpec curve, int count) =>
        Sample(new CurveSampleOptions { Curve = curve, Count = count });

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="count">The number of points to sample.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>`count` points along the curve</returns>
    public static Model.PointListResult Sample(Model.CurveSpec curve, int count, CurveSampleOptions options)
    {
        options.Curve = curve;
        options.Count = count;
        return Sample(options);
    }

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="options">A curve sampling request.</param>
    /// <returns>`count` points along the curve</returns>
    public static Model.PointListResult Sample(CurveSampleOptions options) => Api.Sample(new Model.CurveSampleRequest(byArcLength: options.ByArcLength, count: options.Count, curve: options.Curve));

    /// <summary>
    /// Simplify a polyline with Douglas-Peucker tolerance.
    /// </summary>
    /// <param name="points">The polyline to simplify.</param>
    /// <param name="tolerance">The maximum deviation to allow.</param>
    /// <returns>The simplified polyline</returns>
    public static Model.PointListResult Simplify(List<Model.Vector2> points, double tolerance) =>
        Simplify(new SimplifyOptions { Points = points, Tolerance = tolerance });

    /// <summary>
    /// Simplify a polyline with Douglas-Peucker tolerance.
    /// </summary>
    /// <param name="options">A Douglas-Peucker simplification request.</param>
    /// <returns>The simplified polyline</returns>
    public static Model.PointListResult Simplify(SimplifyOptions options) => Api.Simplify(new Model.SimplifyRequest(points: options.Points, tolerance: options.Tolerance));

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="points">The centreline points.</param>
    /// <param name="width">The total stroke width.</param>
    /// <returns>The closed stroke outline</returns>
    public static Model.PointListResult Stroke(List<Model.Vector2> points, double width) =>
        Stroke(new StrokeOptions { Points = points, Width = width });

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="points">The centreline points.</param>
    /// <param name="width">The total stroke width.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The closed stroke outline</returns>
    public static Model.PointListResult Stroke(List<Model.Vector2> points, double width, StrokeOptions options)
    {
        options.Points = points;
        options.Width = width;
        return Stroke(options);
    }

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="options">A polyline stroking request.</param>
    /// <returns>The closed stroke outline</returns>
    public static Model.PointListResult Stroke(StrokeOptions options) => Api.Stroke(new Model.StrokeRequest(closed: options.Closed, points: options.Points, width: options.Width));

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="t">The position in `0.0..=1.0`.</param>
    /// <returns>The unit tangent at `t`</returns>
    public static Model.Vector2 Tangent(Model.CurveSpec curve, double t) =>
        Tangent(new CurvePointOptions { Curve = curve, T = t });

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="curve">The curve.</param>
    /// <param name="t">The position in `0.0..=1.0`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The unit tangent at `t`</returns>
    public static Model.Vector2 Tangent(Model.CurveSpec curve, double t, CurvePointOptions options)
    {
        options.Curve = curve;
        options.T = t;
        return Tangent(options);
    }

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The unit tangent at `t`</returns>
    public static Model.Vector2 Tangent(CurvePointOptions options) => Api.Tangent(new Model.CurvePointRequest(byArcLength: options.ByArcLength, curve: options.Curve, t: options.T));
}
