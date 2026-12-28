//go:build ignore

// Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.
//
// Run from examples/go:
//   go run ./libraries/curve.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	line := osb.CurveSpec{
		Kind: osb.CURVEKIND_BEZIER,
		Points: []osb.Vector2{
			{X: 0, Y: 0},
			{X: 25, Y: 50},
			{X: 75, Y: 50},
			{X: 100, Y: 0},
		},
	}

	// Measure the curve: bounding box and length, then the point, tangent, normal and curvature
	// halfway along (t = 0.5).
	bounds, _, err := client.Curve.BoundingBox(ctx, options.CurveOptions{Curve: line})
	if err != nil {
		panic(err)
	}

	length, _, err := client.Curve.Length(ctx, options.CurveOptions{Curve: line})
	if err != nil {
		panic(err)
	}

	point, _, err := client.Curve.Point(ctx, options.CurvePointOptions{Curve: line, T: 0.5})
	if err != nil {
		panic(err)
	}

	tangent, _, err := client.Curve.Tangent(ctx, options.CurvePointOptions{Curve: line, T: 0.5})
	if err != nil {
		panic(err)
	}

	normal, _, err := client.Curve.Normal(ctx, options.CurvePointOptions{Curve: line, T: 0.5})
	if err != nil {
		panic(err)
	}

	curvature, _, err := client.Curve.Curvature(ctx, options.CurvePointOptions{Curve: line, T: 0.5})
	if err != nil {
		panic(err)
	}

	// `sample` returns evenly spaced points; `flatten` turns the curve into a polyline.
	sample, _, err := client.Curve.Sample(ctx, options.CurveSampleOptions{Curve: line, Count: 9})
	if err != nil {
		panic(err)
	}

	flatten, _, err := client.Curve.Flatten(ctx, options.CurveOptions{Curve: line})
	if err != nil {
		panic(err)
	}

	// Distance from a point to the curve, and the curve offset sideways by a distance.
	distance, _, err := client.Curve.DistanceTo(ctx, options.CurveDistanceOptions{
		Curve: line,
		Point: osb.Vector2{X: 50, Y: 20},
	})

	if err != nil {
		panic(err)
	}

	offset, _, err := client.Curve.Offset(ctx, options.CurveOffsetOptions{Curve: line, Distance: 4})
	if err != nil {
		panic(err)
	}

	// Shape builders: an arc from a center, radius and angles, and an ellipse from its two radii.
	arc, _, err := client.Curve.Arc(ctx, options.ArcOptions{
		Center:     osb.Vector2{X: 0, Y: 0},
		Radius:     20,
		StartAngle: 0,
		SweepAngle: 180,
		Count:      helpers.Ptr(int32(9)),
	})

	if err != nil {
		panic(err)
	}

	ellipse, _, err := client.Curve.Ellipse(ctx, options.EllipseOptions{
		Center:  osb.Vector2{X: 0, Y: 0},
		RadiusX: 20,
		RadiusY: 10,
		Count:   helpers.Ptr(int32(12)),
	})

	if err != nil {
		panic(err)
	}

	// Where two line segments cross.
	intersection, _, err := client.Curve.LineIntersect(ctx, options.LineIntersectOptions{
		A1: osb.Vector2{X: 0, Y: 0},
		A2: osb.Vector2{X: 10, Y: 10},
		B1: osb.Vector2{X: 0, Y: 10},
		B2: osb.Vector2{X: 10, Y: 0},
	})

	if err != nil {
		panic(err)
	}

	// `fit` turns points back into a smooth bezier curve within a tolerance.
	fit, _, err := client.Curve.Fit(ctx, options.FitOptions{Points: sample.Points, Tolerance: 0.5})
	if err != nil {
		panic(err)
	}

	// `stroke` outlines a polyline at a width, giving the shape a sprite would cover.
	stroke, _, err := client.Curve.Stroke(ctx, options.StrokeOptions{Points: []osb.Vector2{
		{X: 0, Y: 0},
		{X: 10, Y: 0},
		{X: 10, Y: 10},
	}, Width: 2, Closed: helpers.Ptr(false)})

	if err != nil {
		panic(err)
	}

	square := func(x float64) []osb.Vector2 {
		return []osb.Vector2{
			{X: x, Y: 0},
			{X: x + 10, Y: 0},
			{X: x + 10, Y: 10},
			{X: x, Y: 10},
		}
	}

	// Polygon boolean operations (union, intersection, difference) between a subject and a clip
	// shape.
	boolean, _, err := client.Curve.Boolean(ctx, options.BooleanOptions{
		Subject:   square(0),
		Clip:      square(5),
		Operation: osb.BOOLEANOPERATION_INTERSECTION,
	})

	if err != nil {
		panic(err)
	}

	helpers.Print(map[string]any{
		"bounds":       bounds,
		"length":       length,
		"point":        point,
		"tangent":      tangent,
		"normal":       normal,
		"curvature":    curvature,
		"sample":       len(sample.Points),
		"flatten":      len(flatten.Points),
		"distance":     distance,
		"offset":       len(offset.Points),
		"arc":          len(arc.Points),
		"ellipse":      len(ellipse.Points),
		"intersection": intersection,
		"fit":          len(fit.Curves),
		"stroke":       len(stroke.Points),
		"boolean":      len(boolean.Contours),
	})
}
