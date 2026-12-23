// Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/curve.ts

import { BooleanOperation, Curve, CurveKind } from "@tochii/osb-sdk-js";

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
    const bounds = Curve.boundingBox(line);
    const length = Curve.length(line);
    const point = Curve.point({ curve: line, t: 0.5 });
    const tangent = Curve.tangent({ curve: line, t: 0.5 });
    const normal = Curve.normal({ curve: line, t: 0.5 });
    const curvature = Curve.curvature({ curve: line, t: 0.5 });
    const sample = Curve.sample({ curve: line, count: 9 });
    const flatten = Curve.flatten(line);
    const distance = Curve.distanceTo({
        curve: line,
        point: { x: 50, y: 20 },
    });
    const offset = Curve.offset({ curve: line, distance: 4 });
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
    const intersection = Curve.lineIntersect({
        a1: { x: 0, y: 0 },
        a2: { x: 10, y: 10 },
        b1: { x: 0, y: 10 },
        b2: { x: 10, y: 0 },
    });
    const fit = Curve.fit({ points: sample.points, tolerance: 0.5 });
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
