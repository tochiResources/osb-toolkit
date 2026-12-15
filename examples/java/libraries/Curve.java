package libraries;

import java.util.List;

import moe.tochi.osbtk.client.BooleanOptions;
import moe.tochi.osbtk.model.BooleanOperation;
import moe.tochi.osbtk.model.ContourListResult;
import moe.tochi.osbtk.model.CurveKind;
import moe.tochi.osbtk.model.CurveSpec;
import moe.tochi.osbtk.model.FitResult;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import shared.Examples;

/** Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans. */
public final class Curve {
    private Curve() {}

    private static List<Vector2> square(double x) {
        return List.of(
                new Vector2().x(x).y(0.0),
                new Vector2().x(x + 10.0).y(0.0),
                new Vector2().x(x + 10.0).y(10.0),
                new Vector2().x(x).y(10.0));
    }

    public static void main(String[] args) throws Exception {
        CurveSpec line =
                new CurveSpec()
                        .kind(CurveKind.BEZIER)
                        .points(
                                List.of(
                                        new Vector2().x(0.0).y(0.0),
                                        new Vector2().x(25.0).y(50.0),
                                        new Vector2().x(75.0).y(50.0),
                                        new Vector2().x(100.0).y(0.0)));
        var bounds = osb.Curve.boundingBox(line);
        double length = osb.Curve.length(line);
        Vector2 point = osb.Curve.point(line, 0.5);
        Vector2 tangent = osb.Curve.tangent(line, 0.5);
        Vector2 normal = osb.Curve.normal(line, 0.5);
        double curvature = osb.Curve.curvature(line, 0.5);
        PointListResult sample = osb.Curve.sample(9, line);
        PointListResult flatten = osb.Curve.flatten(line);
        double distance = osb.Curve.distanceTo(line, new Vector2().x(50.0).y(20.0));
        PointListResult offset = osb.Curve.offset(line, 4.0);
        PointListResult arc =
                osb.Curve.arc(new Vector2().x(0.0).y(0.0), 20.0, 0.0, 180.0, 9);
        PointListResult ellipse =
                osb.Curve.ellipse(new Vector2().x(0.0).y(0.0), 20.0, 10.0, 12);
        Vector2 intersection =
                osb.Curve.lineIntersect(
                        new Vector2().x(0.0).y(0.0),
                        new Vector2().x(10.0).y(10.0),
                        new Vector2().x(0.0).y(10.0),
                        new Vector2().x(10.0).y(0.0));
        FitResult fit = osb.Curve.fit(sample.getPoints(), 0.5);
        PointListResult stroke =
                osb.Curve.stroke(
                        List.of(
                                new Vector2().x(0.0).y(0.0),
                                new Vector2().x(10.0).y(0.0),
                                new Vector2().x(10.0).y(10.0)),
                        2.0,
                        false);
        ContourListResult booleanResult =
                osb.Curve.booleanOp(
                        BooleanOptions.builder()
                                .subject(square(0.0))
                                .clip(square(5.0))
                                .operation(BooleanOperation.INTERSECTION)
                                .build());

        System.out.println(
                Examples.map(
                        "bounds", bounds,
                        "length", length,
                        "point", point,
                        "tangent", tangent,
                        "normal", normal,
                        "curvature", curvature,
                        "sample", sample.getPoints().size(),
                        "flatten", flatten.getPoints().size(),
                        "distance", distance,
                        "offset", offset.getPoints().size(),
                        "arc", arc.getPoints().size(),
                        "ellipse", ellipse.getPoints().size(),
                        "intersection", intersection,
                        "fit", fit.getCurves().size(),
                        "stroke", stroke.getPoints().size(),
                        "boolean", booleanResult.getContours().size()));
    }
}
