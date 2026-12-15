package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Curve is the OsbClient high-level client.
type Curve struct {
	api *osbtk.CurveService
}

// NewCurve creates a Curve OsbClient.
func NewCurve(api *osbtk.CurveService) *Curve {
	return &Curve{api: api}
}

// IsCurve reports whether `value` is a `*Curve` client.
func IsCurve(value any) bool {
	_, ok := value.(*Curve)
	return ok
}

// Arc: Sample points along a circular arc defined by center, radius and sweep angle.
//
// ctx: The request context.
// options: A circular-arc sampling request.
//
// returns: Points along a circular arc
func (c *Curve) Arc(ctx context.Context, options osbClient.ArcOptions) (*osbtk.PointListResult, *http.Response, error) {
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
func (c *Curve) Boolean(ctx context.Context, options osbClient.BooleanOptions) (*osbtk.ContourListResult, *http.Response, error) {
	body := osbtk.NewBooleanRequest(options.Clip, options.Operation, options.Subject)
	return c.api.Boolean(ctx).BooleanRequest(*body).Execute()
}

// BoundingBox: Return the axis-aligned bounding box of a curve or polyline.
//
// ctx: The request context.
// options: A curve query.
//
// returns: The curve's axis-aligned bounding box
func (c *Curve) BoundingBox(ctx context.Context, options osbClient.CurveOptions) (*osbtk.Box2, *http.Response, error) {
	body := osbtk.NewCurveRequest(options.Curve)
	return c.api.BoundingBox(ctx).CurveRequest(*body).Execute()
}

// Curvature: Return the signed curvature of the curve at parameter t.
//
// ctx: The request context.
// options: A curve query at a parametric or arc-length position.
//
// returns: The curvature at `t`
func (c *Curve) Curvature(ctx context.Context, options osbClient.CurvePointOptions) (float64, *http.Response, error) {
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
func (c *Curve) DistanceTo(ctx context.Context, options osbClient.CurveDistanceOptions) (float64, *http.Response, error) {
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
func (c *Curve) Ellipse(ctx context.Context, options osbClient.EllipseOptions) (*osbtk.PointListResult, *http.Response, error) {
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
func (c *Curve) Fit(ctx context.Context, options osbClient.FitOptions) (*osbtk.FitResult, *http.Response, error) {
	body := osbtk.NewFitRequest(options.Points, options.Tolerance)
	return c.api.Fit(ctx).FitRequest(*body).Execute()
}

// Flatten: Flatten a curve into a polyline of points.
//
// ctx: The request context.
// options: A curve query.
//
// returns: The flattened polyline
func (c *Curve) Flatten(ctx context.Context, options osbClient.CurveOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewCurveRequest(options.Curve)
	return c.api.Flatten(ctx).CurveRequest(*body).Execute()
}

// Length: Return the arc length of the curve.
//
// ctx: The request context.
// options: A curve query.
//
// returns: The curve's arc length
func (c *Curve) Length(ctx context.Context, options osbClient.CurveOptions) (float64, *http.Response, error) {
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
func (c *Curve) LineIntersect(ctx context.Context, options osbClient.LineIntersectOptions) (*osbtk.Vector2, *http.Response, error) {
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
func (c *Curve) Normal(ctx context.Context, options osbClient.CurvePointOptions) (*osbtk.Vector2, *http.Response, error) {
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
func (c *Curve) Offset(ctx context.Context, options osbClient.CurveOffsetOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewCurveOffsetRequest(options.Curve, options.Distance)
	return c.api.Offset(ctx).CurveOffsetRequest(*body).Execute()
}

// Point: Evaluate the curve at t parametrically or by arc length.
//
// ctx: The request context.
// options: A curve query at a parametric or arc-length position.
//
// returns: The point at `t`, parametrically or by arc length
func (c *Curve) Point(ctx context.Context, options osbClient.CurvePointOptions) (*osbtk.Vector2, *http.Response, error) {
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
func (c *Curve) Sample(ctx context.Context, options osbClient.CurveSampleOptions) (*osbtk.PointListResult, *http.Response, error) {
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
func (c *Curve) Stroke(ctx context.Context, options osbClient.StrokeOptions) (*osbtk.PointListResult, *http.Response, error) {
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
func (c *Curve) Tangent(ctx context.Context, options osbClient.CurvePointOptions) (*osbtk.Vector2, *http.Response, error) {
	body := osbtk.NewCurvePointRequest(options.Curve, options.T)
	if options.ByArcLength != nil {
		body.SetByArcLength(*options.ByArcLength)
	}
	return c.api.Tangent(ctx).CurvePointRequest(*body).Execute()
}
