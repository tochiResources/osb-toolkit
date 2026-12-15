//go:build ignore

// Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.
//
// Run from examples/go:
//   go run ./libraries/curve.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	line := osbtk.CurveSpec{
		Kind: osbtk.CURVEKIND_BEZIER,
		Points: []osbtk.Vector2{
			{X: 0, Y: 0},
			{X: 25, Y: 50},
			{X: 75, Y: 50},
			{X: 100, Y: 0},
		},
	}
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
	sample, _, err := client.Curve.Sample(ctx, options.CurveSampleOptions{Curve: line, Count: 9})
	if err != nil {
		panic(err)
	}
	flatten, _, err := client.Curve.Flatten(ctx, options.CurveOptions{Curve: line})
	if err != nil {
		panic(err)
	}
	distance, _, err := client.Curve.DistanceTo(ctx, options.CurveDistanceOptions{
		Curve: line,
		Point: osbtk.Vector2{X: 50, Y: 20},
	})
	if err != nil {
		panic(err)
	}
	offset, _, err := client.Curve.Offset(ctx, options.CurveOffsetOptions{Curve: line, Distance: 4})
	if err != nil {
		panic(err)
	}
	arc, _, err := client.Curve.Arc(ctx, options.ArcOptions{
		Center:     osbtk.Vector2{X: 0, Y: 0},
		Radius:     20,
		StartAngle: 0,
		SweepAngle: 180,
		Count:      shared.Ptr(int32(9)),
	})
	if err != nil {
		panic(err)
	}
	ellipse, _, err := client.Curve.Ellipse(ctx, options.EllipseOptions{
		Center:  osbtk.Vector2{X: 0, Y: 0},
		RadiusX: 20,
		RadiusY: 10,
		Count:   shared.Ptr(int32(12)),
	})
	if err != nil {
		panic(err)
	}
	intersection, _, err := client.Curve.LineIntersect(ctx, options.LineIntersectOptions{
		A1: osbtk.Vector2{X: 0, Y: 0},
		A2: osbtk.Vector2{X: 10, Y: 10},
		B1: osbtk.Vector2{X: 0, Y: 10},
		B2: osbtk.Vector2{X: 10, Y: 0},
	})
	if err != nil {
		panic(err)
	}
	fit, _, err := client.Curve.Fit(ctx, options.FitOptions{
		Points:    sample.Points,
		Tolerance: 0.5,
	})
	if err != nil {
		panic(err)
	}
	stroke, _, err := client.Curve.Stroke(ctx, options.StrokeOptions{
		Points: []osbtk.Vector2{
			{X: 0, Y: 0},
			{X: 10, Y: 0},
			{X: 10, Y: 10},
		},
		Width:  2,
		Closed: shared.Ptr(false),
	})
	if err != nil {
		panic(err)
	}
	square := func(x float64) []osbtk.Vector2 {
		return []osbtk.Vector2{
			{X: x, Y: 0},
			{X: x + 10, Y: 0},
			{X: x + 10, Y: 10},
			{X: x, Y: 10},
		}
	}
	boolean, _, err := client.Curve.Boolean(ctx, options.BooleanOptions{
		Subject:   square(0),
		Clip:      square(5),
		Operation: osbtk.BOOLEANOPERATION_INTERSECTION,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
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
