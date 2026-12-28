// Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/curve.ts

import { BooleanOperation, Curve, CurveKind } from '@tochii/osb-sdk-js';

function main(): void {
    const line = {
        kind: CurveKind.Bezier,
        points: [
            { x: 0, y: 0 },
            { x: 25, y: 50 },
            { x: 75, y: 50 },
            { x: 100, y: 0 },
        ],
    };

    // Measure the curve: bounding box and length, then the point, tangent, normal and curvature
    // halfway along (t = 0.5).
    const bounds = Curve.boundingBox(line);
    const length = Curve.length(line);
    const point = Curve.point({ curve: line, t: 0.5 });
    const tangent = Curve.tangent({ curve: line, t: 0.5 });
    const normal = Curve.normal({ curve: line, t: 0.5 });
    const curvature = Curve.curvature({ curve: line, t: 0.5 });

    // `sample` returns evenly spaced points; `flatten` turns the curve into a polyline.
    const sample = Curve.sample({ curve: line, count: 9 });
    const flatten = Curve.flatten(line);

    // Distance from a point to the curve, and the curve offset sideways by a distance.
    const distance = Curve.distanceTo({
        curve: line,
        point: { x: 50, y: 20 },
    });

    const offset = Curve.offset({ curve: line, distance: 4 });

    // Shape builders: an arc from a center, radius and angles, and an ellipse from its two radii.
    const arc = Curve.arc({
        center: { x: 0, y: 0 },
        radius: 20,
        startAngle: 0,
        sweepAngle: 180,
        count: 9,
    });

    const ellipse = Curve.ellipse({
        center: { x: 0, y: 0 },
        radiusX: 20,
        radiusY: 10,
        count: 12,
    });

    // Where two line segments cross.
    const intersection = Curve.lineIntersect({
        a1: { x: 0, y: 0 },
        a2: { x: 10, y: 10 },
        b1: { x: 0, y: 10 },
        b2: { x: 10, y: 0 },
    });

    // `fit` turns points back into a smooth bezier curve within a tolerance.
    const fit = Curve.fit({ points: sample.points, tolerance: 0.5 });

    // `stroke` outlines a polyline at a width, giving the shape a sprite would cover.
    const stroke = Curve.stroke({
        points: [
            { x: 0, y: 0 },
            { x: 10, y: 0 },
            { x: 10, y: 10 },
        ],

        width: 2,
        closed: false,
    });

    const square = (x: number) => [
        { x, y: 0 },
        { x: x + 10, y: 0 },
        { x: x + 10, y: 10 },
        { x, y: 10 },
    ];

    // Polygon boolean operations (union, intersection, difference) between a subject and a clip
    // shape.
    const boolean = Curve.boolean({
        subject: square(0),
        clip: square(5),
        operation: BooleanOperation.Intersection,
    });

    console.log({
        bounds,
        length,
        point,
        tangent,
        normal,
        curvature,
        sample: sample.points.length,
        flatten: flatten.points.length,
        distance,
        offset: offset.points.length,
        arc: arc.points.length,
        ellipse: ellipse.points.length,
        intersection,
        fit: fit.curves.length,
        stroke: stroke.points.length,
        boolean: boolean.contours.length,
    });
}

main();
