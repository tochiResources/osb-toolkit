"""Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.

Run from the repository root:
    python examples/python/libraries/curve.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import client
from osbtk.client.options import (
    ArcOptions,
    BooleanOptions,
    CurveDistanceOptions,
    CurveOffsetOptions,
    CurveOptions,
    CurvePointOptions,
    CurveSampleOptions,
    EllipseOptions,
    FitOptions,
    LineIntersectOptions,
    StrokeOptions,
)
from osbtk.models import BooleanOperation, CurveKind, CurveSpec, Vector2


def main() -> None:
    line = CurveSpec(
        kind=CurveKind.BEZIER,
        points=[
            Vector2(x=0, y=0),
            Vector2(x=25, y=50),
            Vector2(x=75, y=50),
            Vector2(x=100, y=0),
        ],
    )
    bounds = client.curve.bounding_box(CurveOptions(curve=line))
    length = client.curve.length(CurveOptions(curve=line))
    point = client.curve.point(CurvePointOptions(curve=line, t=0.5))
    tangent = client.curve.tangent(CurvePointOptions(curve=line, t=0.5))
    normal = client.curve.normal(CurvePointOptions(curve=line, t=0.5))
    curvature = client.curve.curvature(CurvePointOptions(curve=line, t=0.5))
    sample = client.curve.sample(CurveSampleOptions(curve=line, count=9))
    flatten = client.curve.flatten(CurveOptions(curve=line))
    distance = client.curve.distance_to(
        CurveDistanceOptions(curve=line, point=Vector2(x=50, y=20))
    )
    offset = client.curve.offset(CurveOffsetOptions(curve=line, distance=4))
    arc = client.curve.arc(
        ArcOptions(
            center=Vector2(x=0, y=0),
            radius=20,
            startAngle=0,
            sweepAngle=180,
            count=9,
        )
    )
    ellipse = client.curve.ellipse(
        EllipseOptions(
            center=Vector2(x=0, y=0),
            radiusX=20,
            radiusY=10,
            count=12,
        )
    )
    intersection = client.curve.line_intersect(
        LineIntersectOptions(
            a1=Vector2(x=0, y=0),
            a2=Vector2(x=10, y=10),
            b1=Vector2(x=0, y=10),
            b2=Vector2(x=10, y=0),
        )
    )
    fit = client.curve.fit(FitOptions(points=sample.points, tolerance=0.5))
    stroke = client.curve.stroke(
        StrokeOptions(
            points=[
                Vector2(x=0, y=0),
                Vector2(x=10, y=0),
                Vector2(x=10, y=10),
            ],
            width=2,
            closed=False,
        )
    )

    def square(x: float) -> list[Vector2]:
        return [
            Vector2(x=x, y=0),
            Vector2(x=x + 10, y=0),
            Vector2(x=x + 10, y=10),
            Vector2(x=x, y=10),
        ]

    boolean = client.curve.boolean(
        BooleanOptions(
            subject=square(0),
            clip=square(5),
            operation=BooleanOperation.INTERSECTION,
        )
    )

    print(
        {
            "bounds": bounds,
            "length": length,
            "point": point,
            "tangent": tangent,
            "normal": normal,
            "curvature": curvature,
            "sample": len(sample.points),
            "flatten": len(flatten.points),
            "distance": distance,
            "offset": len(offset.points),
            "arc": len(arc.points),
            "ellipse": len(ellipse.points),
            "intersection": intersection,
            "fit": len(fit.curves),
            "stroke": len(stroke.points),
            "boolean": len(boolean.contours),
        }
    )


if __name__ == "__main__":
    main()
