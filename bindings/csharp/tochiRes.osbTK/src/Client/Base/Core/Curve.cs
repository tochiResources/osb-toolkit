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
    /// <param name="Center">The arc centre.</param>
    /// <param name="Radius">The radius.</param>
    /// <param name="StartAngle">The start angle in degrees.</param>
    /// <param name="SweepAngle">The sweep angle in degrees.</param>
    /// <returns>Points along a circular arc</returns>
    public static Model.PointListResult Arc(Model.Vector2 Center, double Radius, double StartAngle, double SweepAngle) =>
        Arc(new ArcOptions { Center = Center, Radius = Radius, StartAngle = StartAngle, SweepAngle = SweepAngle });

    /// <summary>
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    /// </summary>
    /// <param name="Center">The arc centre.</param>
    /// <param name="Radius">The radius.</param>
    /// <param name="StartAngle">The start angle in degrees.</param>
    /// <param name="SweepAngle">The sweep angle in degrees.</param>
    /// <param name="Count">The number of points (default `64`).</param>
    /// <returns>Points along a circular arc</returns>
    public static Model.PointListResult Arc(Model.Vector2 Center, double Radius, double StartAngle, double SweepAngle, int? Count) =>
        Arc(new ArcOptions { Center = Center, Radius = Radius, StartAngle = StartAngle, SweepAngle = SweepAngle, Count = Count });

    /// <summary>
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    /// </summary>
    /// <param name="options">A circular-arc sampling request.</param>
    /// <returns>Points along a circular arc</returns>
    public static Model.PointListResult Arc(ArcOptions options) => Api.Arc(new Model.ArcRequest(options.Center, options.Count, options.Radius, options.StartAngle, options.SweepAngle));

    /// <summary>
    /// Combine two closed contours with a boolean polygon operation.
    /// </summary>
    /// <param name="Clip">The clip polygon.</param>
    /// <param name="Operation">The operation to apply.</param>
    /// <param name="Subject">The subject polygon.</param>
    /// <returns>The resulting contours</returns>
    public static Model.ContourListResult Boolean(List<Model.Vector2> Clip, Model.BooleanOperation Operation, List<Model.Vector2> Subject) =>
        Boolean(new BooleanOptions { Clip = Clip, Operation = Operation, Subject = Subject });

    /// <summary>
    /// Combine two closed contours with a boolean polygon operation.
    /// </summary>
    /// <param name="options">A polygon boolean request.</param>
    /// <returns>The resulting contours</returns>
    public static Model.ContourListResult Boolean(BooleanOptions options) => Api.Boolean(new Model.BooleanRequest(options.Clip, options.Operation, options.Subject));

    /// <summary>
    /// Return the axis-aligned bounding box of a curve or polyline.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <returns>The curve's axis-aligned bounding box</returns>
    public static Model.Box2 BoundingBox(Model.CurveSpec Curve) =>
        BoundingBox(new CurveOptions { Curve = Curve });

    /// <summary>
    /// Return the axis-aligned bounding box of a curve or polyline.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The curve's axis-aligned bounding box</returns>
    public static Model.Box2 BoundingBox(CurveOptions options) => Api.BoundingBox(new Model.CurveRequest(options.Curve));

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <returns>The curvature at `t`</returns>
    public static double Curvature(Model.CurveSpec Curve, double T) =>
        Curvature(new CurvePointOptions { Curve = Curve, T = T });

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>The curvature at `t`</returns>
    public static double Curvature(Model.CurveSpec Curve, double T, bool? ByArcLength) =>
        Curvature(new CurvePointOptions { Curve = Curve, T = T, ByArcLength = ByArcLength });

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The curvature at `t`</returns>
    public static double Curvature(CurvePointOptions options) => Api.Curvature(new Model.CurvePointRequest(options.ByArcLength, options.Curve, options.T)).Value;

    /// <summary>
    /// Return the shortest distance from a point to the curve.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="Point">The query point.</param>
    /// <returns>The distance from a point to the curve</returns>
    public static double DistanceTo(Model.CurveSpec Curve, Model.Vector2 Point) =>
        DistanceTo(new CurveDistanceOptions { Curve = Curve, Point = Point });

    /// <summary>
    /// Return the shortest distance from a point to the curve.
    /// </summary>
    /// <param name="options">A curve hit-test request.</param>
    /// <returns>The distance from a point to the curve</returns>
    public static double DistanceTo(CurveDistanceOptions options) => Api.DistanceTo(new Model.CurveDistanceRequest(options.Curve, options.Point)).Value;

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="Center">The ellipse centre.</param>
    /// <param name="RadiusX">The horizontal radius.</param>
    /// <param name="RadiusY">The vertical radius.</param>
    /// <returns>Points around an ellipse</returns>
    public static Model.PointListResult Ellipse(Model.Vector2 Center, double RadiusX, double RadiusY) =>
        Ellipse(new EllipseOptions { Center = Center, RadiusX = RadiusX, RadiusY = RadiusY });

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="Center">The ellipse centre.</param>
    /// <param name="RadiusX">The horizontal radius.</param>
    /// <param name="RadiusY">The vertical radius.</param>
    /// <param name="Count">The number of points (default `64`).</param>
    /// <returns>Points around an ellipse</returns>
    public static Model.PointListResult Ellipse(Model.Vector2 Center, double RadiusX, double RadiusY, int? Count) =>
        Ellipse(new EllipseOptions { Center = Center, RadiusX = RadiusX, RadiusY = RadiusY, Count = Count });

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="options">An ellipse sampling request.</param>
    /// <returns>Points around an ellipse</returns>
    public static Model.PointListResult Ellipse(EllipseOptions options) => Api.Ellipse(new Model.EllipseRequest(options.Center, options.Count, options.RadiusX, options.RadiusY));

    /// <summary>
    /// Fit cubic Bezier segments to a polyline within a tolerance.
    /// </summary>
    /// <param name="Points">The points to fit.</param>
    /// <param name="Tolerance">The maximum allowed deviation.</param>
    /// <returns>The fitted cubic Bézier segments</returns>
    public static Model.FitResult Fit(List<Model.Vector2> Points, double Tolerance) =>
        Fit(new FitOptions { Points = Points, Tolerance = Tolerance });

    /// <summary>
    /// Fit cubic Bezier segments to a polyline within a tolerance.
    /// </summary>
    /// <param name="options">A curve-fitting request: approximate a polyline with cubic Béziers.</param>
    /// <returns>The fitted cubic Bézier segments</returns>
    public static Model.FitResult Fit(FitOptions options) => Api.Fit(new Model.FitRequest(options.Points, options.Tolerance));

    /// <summary>
    /// Flatten a curve into a polyline of points.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <returns>The flattened polyline</returns>
    public static Model.PointListResult Flatten(Model.CurveSpec Curve) =>
        Flatten(new CurveOptions { Curve = Curve });

    /// <summary>
    /// Flatten a curve into a polyline of points.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The flattened polyline</returns>
    public static Model.PointListResult Flatten(CurveOptions options) => Api.Flatten(new Model.CurveRequest(options.Curve));

    /// <summary>
    /// Return the arc length of the curve.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <returns>The curve's arc length</returns>
    public static double Length(Model.CurveSpec Curve) =>
        Length(new CurveOptions { Curve = Curve });

    /// <summary>
    /// Return the arc length of the curve.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The curve's arc length</returns>
    public static double Length(CurveOptions options) => Api.Length(new Model.CurveRequest(options.Curve)).Value;

    /// <summary>
    /// Return the intersection of two line segments, or null when they do not cross.
    /// </summary>
    /// <param name="A1">The first segment's start.</param>
    /// <param name="A2">The first segment's end.</param>
    /// <param name="B1">The second segment's start.</param>
    /// <param name="B2">The second segment's end.</param>
    /// <returns>The intersection point, or null</returns>
    public static Model.Vector2 LineIntersect(Model.Vector2 A1, Model.Vector2 A2, Model.Vector2 B1, Model.Vector2 B2) =>
        LineIntersect(new LineIntersectOptions { A1 = A1, A2 = A2, B1 = B1, B2 = B2 });

    /// <summary>
    /// Return the intersection of two line segments, or null when they do not cross.
    /// </summary>
    /// <param name="options">A line-segment intersection request.</param>
    /// <returns>The intersection point, or null</returns>
    public static Model.Vector2 LineIntersect(LineIntersectOptions options) => Api.LineIntersect(new Model.LineIntersectRequest(options.A1, options.A2, options.B1, options.B2)).Point;

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <returns>The unit normal at `t`</returns>
    public static Model.Vector2 Normal(Model.CurveSpec Curve, double T) =>
        Normal(new CurvePointOptions { Curve = Curve, T = T });

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>The unit normal at `t`</returns>
    public static Model.Vector2 Normal(Model.CurveSpec Curve, double T, bool? ByArcLength) =>
        Normal(new CurvePointOptions { Curve = Curve, T = T, ByArcLength = ByArcLength });

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The unit normal at `t`</returns>
    public static Model.Vector2 Normal(CurvePointOptions options) => Api.Normal(new Model.CurvePointRequest(options.ByArcLength, options.Curve, options.T));

    /// <summary>
    /// Offset a curve along its normal by a distance.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="Distance">The signed offset along the curve's local normal.</param>
    /// <returns>The polyline offset along the curve's normal</returns>
    public static Model.PointListResult Offset(Model.CurveSpec Curve, double Distance) =>
        Offset(new CurveOffsetOptions { Curve = Curve, Distance = Distance });

    /// <summary>
    /// Offset a curve along its normal by a distance.
    /// </summary>
    /// <param name="options">A curve offset request.</param>
    /// <returns>The polyline offset along the curve's normal</returns>
    public static Model.PointListResult Offset(CurveOffsetOptions options) => Api.Offset(new Model.CurveOffsetRequest(options.Curve, options.Distance));

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public static Model.Vector2 Point(Model.CurveSpec Curve, double T) =>
        Point(new CurvePointOptions { Curve = Curve, T = T });

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public static Model.Vector2 Point(Model.CurveSpec Curve, double T, bool? ByArcLength) =>
        Point(new CurvePointOptions { Curve = Curve, T = T, ByArcLength = ByArcLength });

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public static Model.Vector2 Point(CurvePointOptions options) => Api.Point(new Model.CurvePointRequest(options.ByArcLength, options.Curve, options.T));

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="Count">The number of points to sample.</param>
    /// <param name="Curve">The curve.</param>
    /// <returns>`count` points along the curve</returns>
    public static Model.PointListResult Sample(int Count, Model.CurveSpec Curve) =>
        Sample(new CurveSampleOptions { Count = Count, Curve = Curve });

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="Count">The number of points to sample.</param>
    /// <param name="Curve">The curve.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>`count` points along the curve</returns>
    public static Model.PointListResult Sample(int Count, Model.CurveSpec Curve, bool? ByArcLength) =>
        Sample(new CurveSampleOptions { Count = Count, Curve = Curve, ByArcLength = ByArcLength });

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="options">A curve sampling request.</param>
    /// <returns>`count` points along the curve</returns>
    public static Model.PointListResult Sample(CurveSampleOptions options) => Api.Sample(new Model.CurveSampleRequest(options.ByArcLength, options.Count, options.Curve));

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="Points">The centreline points.</param>
    /// <param name="Width">The total stroke width.</param>
    /// <returns>The closed stroke outline</returns>
    public static Model.PointListResult Stroke(List<Model.Vector2> Points, double Width) =>
        Stroke(new StrokeOptions { Points = Points, Width = Width });

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="Points">The centreline points.</param>
    /// <param name="Width">The total stroke width.</param>
    /// <param name="Closed">Whether the centreline is closed (default `false`).</param>
    /// <returns>The closed stroke outline</returns>
    public static Model.PointListResult Stroke(List<Model.Vector2> Points, double Width, bool? Closed) =>
        Stroke(new StrokeOptions { Points = Points, Width = Width, Closed = Closed });

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="options">A polyline stroking request.</param>
    /// <returns>The closed stroke outline</returns>
    public static Model.PointListResult Stroke(StrokeOptions options) => Api.Stroke(new Model.StrokeRequest(options.Closed, options.Points, options.Width));

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <returns>The unit tangent at `t`</returns>
    public static Model.Vector2 Tangent(Model.CurveSpec Curve, double T) =>
        Tangent(new CurvePointOptions { Curve = Curve, T = T });

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>The unit tangent at `t`</returns>
    public static Model.Vector2 Tangent(Model.CurveSpec Curve, double T, bool? ByArcLength) =>
        Tangent(new CurvePointOptions { Curve = Curve, T = T, ByArcLength = ByArcLength });

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The unit tangent at `t`</returns>
    public static Model.Vector2 Tangent(CurvePointOptions options) => Api.Tangent(new Model.CurvePointRequest(options.ByArcLength, options.Curve, options.T));
}
