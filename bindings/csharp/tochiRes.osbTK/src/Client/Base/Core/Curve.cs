#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract OsbClient `Curve` base client.
/// </summary>
public abstract class Curve : IDisposable
{
    private readonly CurveAPI api;

    /// <summary>
    /// Creates a new abstract `Curve` base client.
    /// </summary>
    protected Curve(CurveAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    /// </summary>
    /// <param name="Center">The arc centre.</param>
    /// <param name="Radius">The radius.</param>
    /// <param name="StartAngle">The start angle in degrees.</param>
    /// <param name="SweepAngle">The sweep angle in degrees.</param>
    /// <returns>Points along a circular arc</returns>
    public Model.PointListResult Arc(Model.Vector2 Center, double Radius, double StartAngle, double SweepAngle) =>
        this.Arc(new ArcOptions { Center = Center, Radius = Radius, StartAngle = StartAngle, SweepAngle = SweepAngle });

    /// <summary>
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    /// </summary>
    /// <param name="Center">The arc centre.</param>
    /// <param name="Radius">The radius.</param>
    /// <param name="StartAngle">The start angle in degrees.</param>
    /// <param name="SweepAngle">The sweep angle in degrees.</param>
    /// <param name="Count">The number of points (default `64`).</param>
    /// <returns>Points along a circular arc</returns>
    public Model.PointListResult Arc(Model.Vector2 Center, double Radius, double StartAngle, double SweepAngle, int? Count) =>
        this.Arc(new ArcOptions { Center = Center, Radius = Radius, StartAngle = StartAngle, SweepAngle = SweepAngle, Count = Count });

    /// <summary>
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    /// </summary>
    /// <param name="options">A circular-arc sampling request.</param>
    /// <returns>Points along a circular arc</returns>
    public Model.PointListResult Arc(ArcOptions options) => api.Arc(new Model.ArcRequest(options.Center, options.Count, options.Radius, options.StartAngle, options.SweepAngle));

    /// <summary>
    /// Combine two closed contours with a boolean polygon operation.
    /// </summary>
    /// <param name="Clip">The clip polygon.</param>
    /// <param name="Operation">The operation to apply.</param>
    /// <param name="Subject">The subject polygon.</param>
    /// <returns>The resulting contours</returns>
    public Model.ContourListResult Boolean(List<Model.Vector2> Clip, Model.BooleanOperation Operation, List<Model.Vector2> Subject) =>
        this.Boolean(new BooleanOptions { Clip = Clip, Operation = Operation, Subject = Subject });

    /// <summary>
    /// Combine two closed contours with a boolean polygon operation.
    /// </summary>
    /// <param name="options">A polygon boolean request.</param>
    /// <returns>The resulting contours</returns>
    public Model.ContourListResult Boolean(BooleanOptions options) => api.Boolean(new Model.BooleanRequest(options.Clip, options.Operation, options.Subject));

    /// <summary>
    /// Return the axis-aligned bounding box of a curve or polyline.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <returns>The curve's axis-aligned bounding box</returns>
    public Model.Box2 BoundingBox(Model.CurveSpec Curve) =>
        this.BoundingBox(new CurveOptions { Curve = Curve });

    /// <summary>
    /// Return the axis-aligned bounding box of a curve or polyline.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The curve's axis-aligned bounding box</returns>
    public Model.Box2 BoundingBox(CurveOptions options) => api.BoundingBox(new Model.CurveRequest(options.Curve));

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <returns>The curvature at `t`</returns>
    public double Curvature(Model.CurveSpec Curve, double T) =>
        this.Curvature(new CurvePointOptions { Curve = Curve, T = T });

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>The curvature at `t`</returns>
    public double Curvature(Model.CurveSpec Curve, double T, bool? ByArcLength) =>
        this.Curvature(new CurvePointOptions { Curve = Curve, T = T, ByArcLength = ByArcLength });

    /// <summary>
    /// Return the signed curvature of the curve at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The curvature at `t`</returns>
    public double Curvature(CurvePointOptions options) => api.Curvature(new Model.CurvePointRequest(options.ByArcLength, options.Curve, options.T)).Value;

    /// <summary>
    /// Return the shortest distance from a point to the curve.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="Point">The query point.</param>
    /// <returns>The distance from a point to the curve</returns>
    public double DistanceTo(Model.CurveSpec Curve, Model.Vector2 Point) =>
        this.DistanceTo(new CurveDistanceOptions { Curve = Curve, Point = Point });

    /// <summary>
    /// Return the shortest distance from a point to the curve.
    /// </summary>
    /// <param name="options">A curve hit-test request.</param>
    /// <returns>The distance from a point to the curve</returns>
    public double DistanceTo(CurveDistanceOptions options) => api.DistanceTo(new Model.CurveDistanceRequest(options.Curve, options.Point)).Value;

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="Center">The ellipse centre.</param>
    /// <param name="RadiusX">The horizontal radius.</param>
    /// <param name="RadiusY">The vertical radius.</param>
    /// <returns>Points around an ellipse</returns>
    public Model.PointListResult Ellipse(Model.Vector2 Center, double RadiusX, double RadiusY) =>
        this.Ellipse(new EllipseOptions { Center = Center, RadiusX = RadiusX, RadiusY = RadiusY });

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="Center">The ellipse centre.</param>
    /// <param name="RadiusX">The horizontal radius.</param>
    /// <param name="RadiusY">The vertical radius.</param>
    /// <param name="Count">The number of points (default `64`).</param>
    /// <returns>Points around an ellipse</returns>
    public Model.PointListResult Ellipse(Model.Vector2 Center, double RadiusX, double RadiusY, int? Count) =>
        this.Ellipse(new EllipseOptions { Center = Center, RadiusX = RadiusX, RadiusY = RadiusY, Count = Count });

    /// <summary>
    /// Sample points around an ellipse defined by center and radii.
    /// </summary>
    /// <param name="options">An ellipse sampling request.</param>
    /// <returns>Points around an ellipse</returns>
    public Model.PointListResult Ellipse(EllipseOptions options) => api.Ellipse(new Model.EllipseRequest(options.Center, options.Count, options.RadiusX, options.RadiusY));

    /// <summary>
    /// Fit cubic Bezier segments to a polyline within a tolerance.
    /// </summary>
    /// <param name="Points">The points to fit.</param>
    /// <param name="Tolerance">The maximum allowed deviation.</param>
    /// <returns>The fitted cubic Bézier segments</returns>
    public Model.FitResult Fit(List<Model.Vector2> Points, double Tolerance) =>
        this.Fit(new FitOptions { Points = Points, Tolerance = Tolerance });

    /// <summary>
    /// Fit cubic Bezier segments to a polyline within a tolerance.
    /// </summary>
    /// <param name="options">A curve-fitting request: approximate a polyline with cubic Béziers.</param>
    /// <returns>The fitted cubic Bézier segments</returns>
    public Model.FitResult Fit(FitOptions options) => api.Fit(new Model.FitRequest(options.Points, options.Tolerance));

    /// <summary>
    /// Flatten a curve into a polyline of points.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <returns>The flattened polyline</returns>
    public Model.PointListResult Flatten(Model.CurveSpec Curve) =>
        this.Flatten(new CurveOptions { Curve = Curve });

    /// <summary>
    /// Flatten a curve into a polyline of points.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The flattened polyline</returns>
    public Model.PointListResult Flatten(CurveOptions options) => api.Flatten(new Model.CurveRequest(options.Curve));

    /// <summary>
    /// Return the arc length of the curve.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <returns>The curve's arc length</returns>
    public double Length(Model.CurveSpec Curve) =>
        this.Length(new CurveOptions { Curve = Curve });

    /// <summary>
    /// Return the arc length of the curve.
    /// </summary>
    /// <param name="options">A curve query.</param>
    /// <returns>The curve's arc length</returns>
    public double Length(CurveOptions options) => api.Length(new Model.CurveRequest(options.Curve)).Value;

    /// <summary>
    /// Return the intersection of two line segments, or null when they do not cross.
    /// </summary>
    /// <param name="A1">The first segment's start.</param>
    /// <param name="A2">The first segment's end.</param>
    /// <param name="B1">The second segment's start.</param>
    /// <param name="B2">The second segment's end.</param>
    /// <returns>The intersection point, or null</returns>
    public Model.Vector2 LineIntersect(Model.Vector2 A1, Model.Vector2 A2, Model.Vector2 B1, Model.Vector2 B2) =>
        this.LineIntersect(new LineIntersectOptions { A1 = A1, A2 = A2, B1 = B1, B2 = B2 });

    /// <summary>
    /// Return the intersection of two line segments, or null when they do not cross.
    /// </summary>
    /// <param name="options">A line-segment intersection request.</param>
    /// <returns>The intersection point, or null</returns>
    public Model.Vector2 LineIntersect(LineIntersectOptions options) => api.LineIntersect(new Model.LineIntersectRequest(options.A1, options.A2, options.B1, options.B2)).Point;

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <returns>The unit normal at `t`</returns>
    public Model.Vector2 Normal(Model.CurveSpec Curve, double T) =>
        this.Normal(new CurvePointOptions { Curve = Curve, T = T });

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>The unit normal at `t`</returns>
    public Model.Vector2 Normal(Model.CurveSpec Curve, double T, bool? ByArcLength) =>
        this.Normal(new CurvePointOptions { Curve = Curve, T = T, ByArcLength = ByArcLength });

    /// <summary>
    /// Return the unit normal vector at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The unit normal at `t`</returns>
    public Model.Vector2 Normal(CurvePointOptions options) => api.Normal(new Model.CurvePointRequest(options.ByArcLength, options.Curve, options.T));

    /// <summary>
    /// Offset a curve along its normal by a distance.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="Distance">The signed offset along the curve's local normal.</param>
    /// <returns>The polyline offset along the curve's normal</returns>
    public Model.PointListResult Offset(Model.CurveSpec Curve, double Distance) =>
        this.Offset(new CurveOffsetOptions { Curve = Curve, Distance = Distance });

    /// <summary>
    /// Offset a curve along its normal by a distance.
    /// </summary>
    /// <param name="options">A curve offset request.</param>
    /// <returns>The polyline offset along the curve's normal</returns>
    public Model.PointListResult Offset(CurveOffsetOptions options) => api.Offset(new Model.CurveOffsetRequest(options.Curve, options.Distance));

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public Model.Vector2 Point(Model.CurveSpec Curve, double T) =>
        this.Point(new CurvePointOptions { Curve = Curve, T = T });

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public Model.Vector2 Point(Model.CurveSpec Curve, double T, bool? ByArcLength) =>
        this.Point(new CurvePointOptions { Curve = Curve, T = T, ByArcLength = ByArcLength });

    /// <summary>
    /// Evaluate the curve at t parametrically or by arc length.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The point at `t`, parametrically or by arc length</returns>
    public Model.Vector2 Point(CurvePointOptions options) => api.Point(new Model.CurvePointRequest(options.ByArcLength, options.Curve, options.T));

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="Count">The number of points to sample.</param>
    /// <param name="Curve">The curve.</param>
    /// <returns>`count` points along the curve</returns>
    public Model.PointListResult Sample(int Count, Model.CurveSpec Curve) =>
        this.Sample(new CurveSampleOptions { Count = Count, Curve = Curve });

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="Count">The number of points to sample.</param>
    /// <param name="Curve">The curve.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>`count` points along the curve</returns>
    public Model.PointListResult Sample(int Count, Model.CurveSpec Curve, bool? ByArcLength) =>
        this.Sample(new CurveSampleOptions { Count = Count, Curve = Curve, ByArcLength = ByArcLength });

    /// <summary>
    /// Sample evenly spaced points along the curve.
    /// </summary>
    /// <param name="options">A curve sampling request.</param>
    /// <returns>`count` points along the curve</returns>
    public Model.PointListResult Sample(CurveSampleOptions options) => api.Sample(new Model.CurveSampleRequest(options.ByArcLength, options.Count, options.Curve));

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="Points">The centreline points.</param>
    /// <param name="Width">The total stroke width.</param>
    /// <returns>The closed stroke outline</returns>
    public Model.PointListResult Stroke(List<Model.Vector2> Points, double Width) =>
        this.Stroke(new StrokeOptions { Points = Points, Width = Width });

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="Points">The centreline points.</param>
    /// <param name="Width">The total stroke width.</param>
    /// <param name="Closed">Whether the centreline is closed (default `false`).</param>
    /// <returns>The closed stroke outline</returns>
    public Model.PointListResult Stroke(List<Model.Vector2> Points, double Width, bool? Closed) =>
        this.Stroke(new StrokeOptions { Points = Points, Width = Width, Closed = Closed });

    /// <summary>
    /// Build the closed outline of a stroked polyline with the given width.
    /// </summary>
    /// <param name="options">A polyline stroking request.</param>
    /// <returns>The closed stroke outline</returns>
    public Model.PointListResult Stroke(StrokeOptions options) => api.Stroke(new Model.StrokeRequest(options.Closed, options.Points, options.Width));

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <returns>The unit tangent at `t`</returns>
    public Model.Vector2 Tangent(Model.CurveSpec Curve, double T) =>
        this.Tangent(new CurvePointOptions { Curve = Curve, T = T });

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="Curve">The curve.</param>
    /// <param name="T">The position in `0.0..=1.0`.</param>
    /// <param name="ByArcLength">Sample by arc length instead of the raw parameter (default `false`).</param>
    /// <returns>The unit tangent at `t`</returns>
    public Model.Vector2 Tangent(Model.CurveSpec Curve, double T, bool? ByArcLength) =>
        this.Tangent(new CurvePointOptions { Curve = Curve, T = T, ByArcLength = ByArcLength });

    /// <summary>
    /// Return the unit tangent vector at parameter t.
    /// </summary>
    /// <param name="options">A curve query at a parametric or arc-length position.</param>
    /// <returns>The unit tangent at `t`</returns>
    public Model.Vector2 Tangent(CurvePointOptions options) => api.Tangent(new Model.CurvePointRequest(options.ByArcLength, options.Curve, options.T));
}
