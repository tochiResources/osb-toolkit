package core

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// curveBase is the abstract generated base client for Curve.
type curveBase struct {
	api *osbtk.CurveService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newCurveBase(api *osbtk.CurveService, session *osbtk.ClientSession, owns bool) *curveBase {
	return &curveBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *curveBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *curveBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Arc: Sample points along a circular arc defined by center, radius and sweep angle.
//
// ctx: The request context.
// options: A circular-arc sampling request.
//
// returns: Points along a circular arc
func (c *curveBase) Arc(ctx context.Context, options osbClient.ArcOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewArcRequest(options.Center, options.Radius, options.StartAngle, options.SweepAngle)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	return c.api.Arc(ctx).ArcRequest(*body).Execute()
}

// Boolean: Combine two closed contours with a boolean polygon operation.
//
// ctx: The request context.
// options: A polygon boolean request.
//
// returns: The resulting contours
func (c *curveBase) Boolean(ctx context.Context, options osbClient.BooleanOptions) (*osbtk.ContourListResult, *http.Response, error) {
	body := osbtk.NewBooleanRequest(options.Clip, options.Operation, options.Subject)
	return c.api.Boolean(ctx).BooleanRequest(*body).Execute()
}

// BoundingBox: Return the axis-aligned bounding box of a curve or polyline.
//
// ctx: The request context.
// options: A curve query.
//
// returns: The curve's axis-aligned bounding box
func (c *curveBase) BoundingBox(ctx context.Context, options osbClient.CurveOptions) (*osbtk.Box2, *http.Response, error) {
	body := osbtk.NewCurveRequest(options.Curve)
	return c.api.BoundingBox(ctx).CurveRequest(*body).Execute()
}

// Curvature: Return the signed curvature of the curve at parameter t.
//
// ctx: The request context.
// options: A curve query at a parametric or arc-length position.
//
// returns: The curvature at `t`
func (c *curveBase) Curvature(ctx context.Context, options osbClient.CurvePointOptions) (float64, *http.Response, error) {
	body := osbtk.NewCurvePointRequest(options.Curve, options.T)
	if options.ByArcLength != nil {
		body.SetByArcLength(*options.ByArcLength)
	}
	value, resp, err := c.api.Curvature(ctx).CurvePointRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// DistanceTo: Return the shortest distance from a point to the curve.
//
// ctx: The request context.
// options: A curve hit-test request.
//
// returns: The distance from a point to the curve
func (c *curveBase) DistanceTo(ctx context.Context, options osbClient.CurveDistanceOptions) (float64, *http.Response, error) {
	body := osbtk.NewCurveDistanceRequest(options.Curve, options.Point)
	value, resp, err := c.api.DistanceTo(ctx).CurveDistanceRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Ellipse: Sample points around an ellipse defined by center and radii.
//
// ctx: The request context.
// options: An ellipse sampling request.
//
// returns: Points around an ellipse
func (c *curveBase) Ellipse(ctx context.Context, options osbClient.EllipseOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewEllipseRequest(options.Center, options.RadiusX, options.RadiusY)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	return c.api.Ellipse(ctx).EllipseRequest(*body).Execute()
}

// Fit: Fit cubic Bezier segments to a polyline within a tolerance.
//
// ctx: The request context.
// options: A curve-fitting request: approximate a polyline with cubic Béziers.
//
// returns: The fitted cubic Bézier segments
func (c *curveBase) Fit(ctx context.Context, options osbClient.FitOptions) (*osbtk.FitResult, *http.Response, error) {
	body := osbtk.NewFitRequest(options.Points, options.Tolerance)
	return c.api.Fit(ctx).FitRequest(*body).Execute()
}

// Flatten: Flatten a curve into a polyline of points.
//
// ctx: The request context.
// options: A curve query.
//
// returns: The flattened polyline
func (c *curveBase) Flatten(ctx context.Context, options osbClient.CurveOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewCurveRequest(options.Curve)
	return c.api.Flatten(ctx).CurveRequest(*body).Execute()
}

// Length: Return the arc length of the curve.
//
// ctx: The request context.
// options: A curve query.
//
// returns: The curve's arc length
func (c *curveBase) Length(ctx context.Context, options osbClient.CurveOptions) (float64, *http.Response, error) {
	body := osbtk.NewCurveRequest(options.Curve)
	value, resp, err := c.api.Length(ctx).CurveRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// LineIntersect: Return the intersection of two line segments, or null when they do not cross.
//
// ctx: The request context.
// options: A line-segment intersection request.
//
// returns: The intersection point, or null
func (c *curveBase) LineIntersect(ctx context.Context, options osbClient.LineIntersectOptions) (*osbtk.Vector2, *http.Response, error) {
	body := osbtk.NewLineIntersectRequest(options.A1, options.A2, options.B1, options.B2)
	value, resp, err := c.api.LineIntersect(ctx).LineIntersectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Point.Get(), resp, nil
}

// Normal: Return the unit normal vector at parameter t.
//
// ctx: The request context.
// options: A curve query at a parametric or arc-length position.
//
// returns: The unit normal at `t`
func (c *curveBase) Normal(ctx context.Context, options osbClient.CurvePointOptions) (*osbtk.Vector2, *http.Response, error) {
	body := osbtk.NewCurvePointRequest(options.Curve, options.T)
	if options.ByArcLength != nil {
		body.SetByArcLength(*options.ByArcLength)
	}
	return c.api.Normal(ctx).CurvePointRequest(*body).Execute()
}

// Offset: Offset a curve along its normal by a distance.
//
// ctx: The request context.
// options: A curve offset request.
//
// returns: The polyline offset along the curve's normal
func (c *curveBase) Offset(ctx context.Context, options osbClient.CurveOffsetOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewCurveOffsetRequest(options.Curve, options.Distance)
	return c.api.Offset(ctx).CurveOffsetRequest(*body).Execute()
}

// Point: Evaluate the curve at t parametrically or by arc length.
//
// ctx: The request context.
// options: A curve query at a parametric or arc-length position.
//
// returns: The point at `t`, parametrically or by arc length
func (c *curveBase) Point(ctx context.Context, options osbClient.CurvePointOptions) (*osbtk.Vector2, *http.Response, error) {
	body := osbtk.NewCurvePointRequest(options.Curve, options.T)
	if options.ByArcLength != nil {
		body.SetByArcLength(*options.ByArcLength)
	}
	return c.api.Point(ctx).CurvePointRequest(*body).Execute()
}

// Sample: Sample evenly spaced points along the curve.
//
// ctx: The request context.
// options: A curve sampling request.
//
// returns: `count` points along the curve
func (c *curveBase) Sample(ctx context.Context, options osbClient.CurveSampleOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewCurveSampleRequest(options.Count, options.Curve)
	if options.ByArcLength != nil {
		body.SetByArcLength(*options.ByArcLength)
	}
	return c.api.Sample(ctx).CurveSampleRequest(*body).Execute()
}

// Stroke: Build the closed outline of a stroked polyline with the given width.
//
// ctx: The request context.
// options: A polyline stroking request.
//
// returns: The closed stroke outline
func (c *curveBase) Stroke(ctx context.Context, options osbClient.StrokeOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewStrokeRequest(options.Points, options.Width)
	if options.Closed != nil {
		body.SetClosed(*options.Closed)
	}
	return c.api.Stroke(ctx).StrokeRequest(*body).Execute()
}

// Tangent: Return the unit tangent vector at parameter t.
//
// ctx: The request context.
// options: A curve query at a parametric or arc-length position.
//
// returns: The unit tangent at `t`
func (c *curveBase) Tangent(ctx context.Context, options osbClient.CurvePointOptions) (*osbtk.Vector2, *http.Response, error) {
	body := osbtk.NewCurvePointRequest(options.Curve, options.T)
	if options.ByArcLength != nil {
		body.SetByArcLength(*options.ByArcLength)
	}
	return c.api.Tangent(ctx).CurvePointRequest(*body).Execute()
}
