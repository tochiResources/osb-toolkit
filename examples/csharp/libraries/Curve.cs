// Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Curve
{
    public static void Main()
    {
        CurveSpec line = new(
            kind: CurveKind.Bezier,
            points:
            [
                new Vector2(0, 0),
                new Vector2(25, 50),
                new Vector2(75, 50),
                new Vector2(100, 0),
            ]
        );

        Box2 bounds = tochiRes.osbTK.Client.Core.Curve.BoundingBox(line);
        double length = tochiRes.osbTK.Client.Core.Curve.Length(line);
        Vector2 point = tochiRes.osbTK.Client.Core.Curve.Point(line, 0.5);
        Vector2 tangent = tochiRes.osbTK.Client.Core.Curve.Tangent(line, 0.5);
        Vector2 normal = tochiRes.osbTK.Client.Core.Curve.Normal(line, 0.5);
        double curvature = tochiRes.osbTK.Client.Core.Curve.Curvature(line, 0.5);
        PointListResult sample = tochiRes.osbTK.Client.Core.Curve.Sample(line, 9);
        PointListResult flatten = tochiRes.osbTK.Client.Core.Curve.Flatten(line);
        double distance = tochiRes.osbTK.Client.Core.Curve.DistanceTo(line, new Vector2(50, 20));
        PointListResult offset = tochiRes.osbTK.Client.Core.Curve.Offset(line, 4);

        PointListResult arc = tochiRes.osbTK.Client.Core.Curve.Arc(
            new ArcOptions
            {
                Center = new Vector2(0, 0),
                Radius = 20,
                StartAngle = 0,
                SweepAngle = 180,
                Count = 9,
            }
        );

        PointListResult ellipse = tochiRes.osbTK.Client.Core.Curve.Ellipse(
            new EllipseOptions
            {
                Center = new Vector2(0, 0),
                RadiusX = 20,
                RadiusY = 10,
                Count = 12,
            }
        );

        Vector2 intersection = tochiRes.osbTK.Client.Core.Curve.LineIntersect(
            new LineIntersectOptions
            {
                A1 = new Vector2(0, 0),
                A2 = new Vector2(10, 10),
                B1 = new Vector2(0, 10),
                B2 = new Vector2(10, 0),
            }
        );

        FitResult fit = tochiRes.osbTK.Client.Core.Curve.Fit(
            new FitOptions { Points = sample.Points, Tolerance = 0.5 }
        );

        PointListResult stroke = tochiRes.osbTK.Client.Core.Curve.Stroke(
            new StrokeOptions
            {
                Points =
                [
                    new Vector2(0, 0),
                    new Vector2(10, 0),
                    new Vector2(10, 10),
                ],

                Width = 2,
                Closed = false,
            }
        );

        ContourListResult boolean = tochiRes.osbTK.Client.Core.Curve.Boolean(
            new BooleanOptions
            {
                Subject = Square(0),
                Clip = Square(5),
                Operation = BooleanOperation.Intersection,
            }
        );

        ExampleHelpers.Print(
            new
            {
                bounds,
                length,
                point,
                tangent,
                normal,
                curvature,
                sample = sample.Points.Count,
                flatten = flatten.Points.Count,
                distance,
                offset = offset.Points.Count,
                arc = arc.Points.Count,
                ellipse = ellipse.Points.Count,
                intersection,
                fit = fit.Curves.Count,
                stroke = stroke.Points.Count,
                boolean = boolean.Contours.Count,
            }
        );
    }

    private static List<Vector2> Square(double x) =>
        [
            new Vector2(x, 0),
            new Vector2(x + 10, 0),
            new Vector2(x + 10, 10),
            new Vector2(x, 10),
        ];
}
