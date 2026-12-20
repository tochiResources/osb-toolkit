from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.curve.curve_api import CurveAPI
from osbtk.models.api.curve.arc_request import ArcRequest
from osbtk.models.curve.boolean_operation import BooleanOperation
from osbtk.models.api.curve.boolean_request import BooleanRequest
from osbtk.models.core.box2 import Box2
from osbtk.models.api.curve.contour_list_result import ContourListResult
from osbtk.models.api.curve.curve_distance_request import CurveDistanceRequest
from osbtk.models.api.curve.curve_offset_request import CurveOffsetRequest
from osbtk.models.api.curve.curve_point_request import CurvePointRequest
from osbtk.models.api.curve.curve_request import CurveRequest
from osbtk.models.api.curve.curve_sample_request import CurveSampleRequest
from osbtk.models.curve.curve_spec import CurveSpec
from osbtk.models.api.curve.ellipse_request import EllipseRequest
from osbtk.models.api.curve.fit_request import FitRequest
from osbtk.models.api.curve.fit_result import FitResult
from osbtk.models.api.curve.line_intersect_request import LineIntersectRequest
from osbtk.models.api.curve.point_list_result import PointListResult
from osbtk.models.api.curve.simplify_request import SimplifyRequest
from osbtk.models.api.curve.stroke_request import StrokeRequest
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import ArcOptions, BooleanOptions, CurveDistanceOptions, CurveOffsetOptions, CurveOptions, CurvePointOptions, CurveSampleOptions, EllipseOptions, FitOptions, LineIntersectOptions, SimplifyOptions, StrokeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Curve(ABC):
    """The stateless osb_client `Curve` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Curve` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> CurveAPI:
        """Returns the generated `Curve` API bound to the stateless native bridge."""
        return CurveAPI(cls._configuration())

    @overload
    @classmethod
    def arc(cls, center: Vector2, radius: float, startAngle: float, sweepAngle: float) -> PointListResult:
        """Sample points along a circular arc defined by center, radius and sweep angle.

        Args:
            center: The arc centre.
            radius: The radius.
            startAngle: The start angle in degrees.
            sweepAngle: The sweep angle in degrees.

        Returns:
            Points along a circular arc
        """
        ...

    @overload
    @classmethod
    def arc(cls, center: Vector2, radius: float, startAngle: float, sweepAngle: float, count: Optional[int]) -> PointListResult:
        """Sample points along a circular arc defined by center, radius and sweep angle.

        Args:
            center: The arc centre.
            radius: The radius.
            startAngle: The start angle in degrees.
            sweepAngle: The sweep angle in degrees.
            count: The number of points (default `64`).

        Returns:
            Points along a circular arc
        """
        ...

    @overload
    @classmethod
    def arc(cls, options: ArcOptions) -> PointListResult:
        """Sample points along a circular arc defined by center, radius and sweep angle.

        Args:
            options: A circular-arc sampling request.

        Returns:
            Points along a circular arc
        """
        ...

    @classmethod
    def arc(cls, *args: object, **kwargs: object) -> PointListResult:
        """Sample points along a circular arc defined by center, radius and sweep angle.

        Returns:
            Points along a circular arc
        """
        options = args[0] if args and isinstance(args[0], ArcOptions) else ArcOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).arc(ArcRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def boolean(cls, subject: List[Vector2], clip: List[Vector2], operation: BooleanOperation) -> ContourListResult:
        """Combine two closed contours with a boolean polygon operation.

        Args:
            subject: The subject polygon.
            clip: The clip polygon.
            operation: The operation to apply.

        Returns:
            The resulting contours
        """
        ...

    @overload
    @classmethod
    def boolean(cls, options: BooleanOptions) -> ContourListResult:
        """Combine two closed contours with a boolean polygon operation.

        Args:
            options: A polygon boolean request.

        Returns:
            The resulting contours
        """
        ...

    @classmethod
    def boolean(cls, *args: object, **kwargs: object) -> ContourListResult:
        """Combine two closed contours with a boolean polygon operation.

        Returns:
            The resulting contours
        """
        options = args[0] if args and isinstance(args[0], BooleanOptions) else BooleanOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).boolean(BooleanRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def bounding_box(cls, curve: CurveSpec) -> Box2:
        """Return the axis-aligned bounding box of a curve or polyline.

        Args:
            curve: The curve.

        Returns:
            The curve's axis-aligned bounding box
        """
        ...

    @overload
    @classmethod
    def bounding_box(cls, options: CurveOptions) -> Box2:
        """Return the axis-aligned bounding box of a curve or polyline.

        Args:
            options: A curve query.

        Returns:
            The curve's axis-aligned bounding box
        """
        ...

    @classmethod
    def bounding_box(cls, *args: object, **kwargs: object) -> Box2:
        """Return the axis-aligned bounding box of a curve or polyline.

        Returns:
            The curve's axis-aligned bounding box
        """
        options = args[0] if args and isinstance(args[0], CurveOptions) else CurveOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).bounding_box(CurveRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def curvature(cls, curve: CurveSpec, t: float) -> float:
        """Return the signed curvature of the curve at parameter t.

        Args:
            curve: The curve.
            t: The position in `0.0..=1.0`.

        Returns:
            The curvature at `t`
        """
        ...

    @overload
    @classmethod
    def curvature(cls, curve: CurveSpec, t: float, *, byArcLength: Optional[bool] = None) -> float:
        """Return the signed curvature of the curve at parameter t.

        Args:
            curve: The curve.
            t: The position in `0.0..=1.0`.

        Returns:
            The curvature at `t`
        """
        ...

    @overload
    @classmethod
    def curvature(cls, options: CurvePointOptions) -> float:
        """Return the signed curvature of the curve at parameter t.

        Args:
            options: A curve query at a parametric or arc-length position.

        Returns:
            The curvature at `t`
        """
        ...

    @classmethod
    def curvature(cls, *args: object, **kwargs: object) -> float:
        """Return the signed curvature of the curve at parameter t.

        Returns:
            The curvature at `t`
        """
        options = args[0] if args and isinstance(args[0], CurvePointOptions) else CurvePointOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).curvature(CurvePointRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def distance_to(cls, curve: CurveSpec, point: Vector2) -> float:
        """Return the shortest distance from a point to the curve.

        Args:
            curve: The curve.
            point: The query point.

        Returns:
            The distance from a point to the curve
        """
        ...

    @overload
    @classmethod
    def distance_to(cls, options: CurveDistanceOptions) -> float:
        """Return the shortest distance from a point to the curve.

        Args:
            options: A curve hit-test request.

        Returns:
            The distance from a point to the curve
        """
        ...

    @classmethod
    def distance_to(cls, *args: object, **kwargs: object) -> float:
        """Return the shortest distance from a point to the curve.

        Returns:
            The distance from a point to the curve
        """
        options = args[0] if args and isinstance(args[0], CurveDistanceOptions) else CurveDistanceOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).distance_to(CurveDistanceRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def ellipse(cls, center: Vector2, radiusX: float, radiusY: float) -> PointListResult:
        """Sample points around an ellipse defined by center and radii.

        Args:
            center: The ellipse centre.
            radiusX: The horizontal radius.
            radiusY: The vertical radius.

        Returns:
            Points around an ellipse
        """
        ...

    @overload
    @classmethod
    def ellipse(cls, center: Vector2, radiusX: float, radiusY: float, count: Optional[int]) -> PointListResult:
        """Sample points around an ellipse defined by center and radii.

        Args:
            center: The ellipse centre.
            radiusX: The horizontal radius.
            radiusY: The vertical radius.
            count: The number of points (default `64`).

        Returns:
            Points around an ellipse
        """
        ...

    @overload
    @classmethod
    def ellipse(cls, options: EllipseOptions) -> PointListResult:
        """Sample points around an ellipse defined by center and radii.

        Args:
            options: An ellipse sampling request.

        Returns:
            Points around an ellipse
        """
        ...

    @classmethod
    def ellipse(cls, *args: object, **kwargs: object) -> PointListResult:
        """Sample points around an ellipse defined by center and radii.

        Returns:
            Points around an ellipse
        """
        options = args[0] if args and isinstance(args[0], EllipseOptions) else EllipseOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).ellipse(EllipseRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def fit(cls, points: List[Vector2], tolerance: float) -> FitResult:
        """Fit cubic Bezier segments to a polyline within a tolerance.

        Args:
            points: The points to fit.
            tolerance: The maximum allowed deviation.

        Returns:
            The fitted cubic Bézier segments
        """
        ...

    @overload
    @classmethod
    def fit(cls, options: FitOptions) -> FitResult:
        """Fit cubic Bezier segments to a polyline within a tolerance.

        Args:
            options: A curve-fitting request: approximate a polyline with cubic Béziers.

        Returns:
            The fitted cubic Bézier segments
        """
        ...

    @classmethod
    def fit(cls, *args: object, **kwargs: object) -> FitResult:
        """Fit cubic Bezier segments to a polyline within a tolerance.

        Returns:
            The fitted cubic Bézier segments
        """
        options = args[0] if args and isinstance(args[0], FitOptions) else FitOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).fit(FitRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def flatten(cls, curve: CurveSpec) -> PointListResult:
        """Flatten a curve into a polyline of points.

        Args:
            curve: The curve.

        Returns:
            The flattened polyline
        """
        ...

    @overload
    @classmethod
    def flatten(cls, options: CurveOptions) -> PointListResult:
        """Flatten a curve into a polyline of points.

        Args:
            options: A curve query.

        Returns:
            The flattened polyline
        """
        ...

    @classmethod
    def flatten(cls, *args: object, **kwargs: object) -> PointListResult:
        """Flatten a curve into a polyline of points.

        Returns:
            The flattened polyline
        """
        options = args[0] if args and isinstance(args[0], CurveOptions) else CurveOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).flatten(CurveRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def length(cls, curve: CurveSpec) -> float:
        """Return the arc length of the curve.

        Args:
            curve: The curve.

        Returns:
            The curve's arc length
        """
        ...

    @overload
    @classmethod
    def length(cls, options: CurveOptions) -> float:
        """Return the arc length of the curve.

        Args:
            options: A curve query.

        Returns:
            The curve's arc length
        """
        ...

    @classmethod
    def length(cls, *args: object, **kwargs: object) -> float:
        """Return the arc length of the curve.

        Returns:
            The curve's arc length
        """
        options = args[0] if args and isinstance(args[0], CurveOptions) else CurveOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).length(CurveRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def line_intersect(cls, a1: Vector2, a2: Vector2, b1: Vector2, b2: Vector2) -> Optional[Vector2]:
        """Return the intersection of two line segments, or null when they do not cross.

        Args:
            a1: The first segment's start.
            a2: The first segment's end.
            b1: The second segment's start.
            b2: The second segment's end.

        Returns:
            The intersection point, or null
        """
        ...

    @overload
    @classmethod
    def line_intersect(cls, options: LineIntersectOptions) -> Optional[Vector2]:
        """Return the intersection of two line segments, or null when they do not cross.

        Args:
            options: A line-segment intersection request.

        Returns:
            The intersection point, or null
        """
        ...

    @classmethod
    def line_intersect(cls, *args: object, **kwargs: object) -> Optional[Vector2]:
        """Return the intersection of two line segments, or null when they do not cross.

        Returns:
            The intersection point, or null
        """
        options = args[0] if args and isinstance(args[0], LineIntersectOptions) else LineIntersectOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).line_intersect(LineIntersectRequest(**to_kwargs(options))).point

    @overload
    @classmethod
    def normal(cls, curve: CurveSpec, t: float) -> Vector2:
        """Return the unit normal vector at parameter t.

        Args:
            curve: The curve.
            t: The position in `0.0..=1.0`.

        Returns:
            The unit normal at `t`
        """
        ...

    @overload
    @classmethod
    def normal(cls, curve: CurveSpec, t: float, *, byArcLength: Optional[bool] = None) -> Vector2:
        """Return the unit normal vector at parameter t.

        Args:
            curve: The curve.
            t: The position in `0.0..=1.0`.

        Returns:
            The unit normal at `t`
        """
        ...

    @overload
    @classmethod
    def normal(cls, options: CurvePointOptions) -> Vector2:
        """Return the unit normal vector at parameter t.

        Args:
            options: A curve query at a parametric or arc-length position.

        Returns:
            The unit normal at `t`
        """
        ...

    @classmethod
    def normal(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the unit normal vector at parameter t.

        Returns:
            The unit normal at `t`
        """
        options = args[0] if args and isinstance(args[0], CurvePointOptions) else CurvePointOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).normal(CurvePointRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def offset(cls, curve: CurveSpec, distance: float) -> PointListResult:
        """Offset a curve along its normal by a distance.

        Args:
            curve: The curve.
            distance: The signed offset along the curve's local normal.

        Returns:
            The polyline offset along the curve's normal
        """
        ...

    @overload
    @classmethod
    def offset(cls, options: CurveOffsetOptions) -> PointListResult:
        """Offset a curve along its normal by a distance.

        Args:
            options: A curve offset request.

        Returns:
            The polyline offset along the curve's normal
        """
        ...

    @classmethod
    def offset(cls, *args: object, **kwargs: object) -> PointListResult:
        """Offset a curve along its normal by a distance.

        Returns:
            The polyline offset along the curve's normal
        """
        options = args[0] if args and isinstance(args[0], CurveOffsetOptions) else CurveOffsetOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).offset(CurveOffsetRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def point(cls, curve: CurveSpec, t: float) -> Vector2:
        """Evaluate the curve at t parametrically or by arc length.

        Args:
            curve: The curve.
            t: The position in `0.0..=1.0`.

        Returns:
            The point at `t`, parametrically or by arc length
        """
        ...

    @overload
    @classmethod
    def point(cls, curve: CurveSpec, t: float, *, byArcLength: Optional[bool] = None) -> Vector2:
        """Evaluate the curve at t parametrically or by arc length.

        Args:
            curve: The curve.
            t: The position in `0.0..=1.0`.

        Returns:
            The point at `t`, parametrically or by arc length
        """
        ...

    @overload
    @classmethod
    def point(cls, options: CurvePointOptions) -> Vector2:
        """Evaluate the curve at t parametrically or by arc length.

        Args:
            options: A curve query at a parametric or arc-length position.

        Returns:
            The point at `t`, parametrically or by arc length
        """
        ...

    @classmethod
    def point(cls, *args: object, **kwargs: object) -> Vector2:
        """Evaluate the curve at t parametrically or by arc length.

        Returns:
            The point at `t`, parametrically or by arc length
        """
        options = args[0] if args and isinstance(args[0], CurvePointOptions) else CurvePointOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).point(CurvePointRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def sample(cls, curve: CurveSpec, count: int) -> PointListResult:
        """Sample evenly spaced points along the curve.

        Args:
            curve: The curve.
            count: The number of points to sample.

        Returns:
            `count` points along the curve
        """
        ...

    @overload
    @classmethod
    def sample(cls, curve: CurveSpec, count: int, *, byArcLength: Optional[bool] = None) -> PointListResult:
        """Sample evenly spaced points along the curve.

        Args:
            curve: The curve.
            count: The number of points to sample.

        Returns:
            `count` points along the curve
        """
        ...

    @overload
    @classmethod
    def sample(cls, options: CurveSampleOptions) -> PointListResult:
        """Sample evenly spaced points along the curve.

        Args:
            options: A curve sampling request.

        Returns:
            `count` points along the curve
        """
        ...

    @classmethod
    def sample(cls, *args: object, **kwargs: object) -> PointListResult:
        """Sample evenly spaced points along the curve.

        Returns:
            `count` points along the curve
        """
        options = args[0] if args and isinstance(args[0], CurveSampleOptions) else CurveSampleOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).sample(CurveSampleRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def simplify(cls, points: List[Vector2], tolerance: float) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Args:
            points: The polyline to simplify.
            tolerance: The maximum deviation to allow.

        Returns:
            The simplified polyline
        """
        ...

    @overload
    @classmethod
    def simplify(cls, options: SimplifyOptions) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Args:
            options: A Douglas-Peucker simplification request.

        Returns:
            The simplified polyline
        """
        ...

    @classmethod
    def simplify(cls, *args: object, **kwargs: object) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Returns:
            The simplified polyline
        """
        options = args[0] if args and isinstance(args[0], SimplifyOptions) else SimplifyOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).simplify(SimplifyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def stroke(cls, points: List[Vector2], width: float) -> PointListResult:
        """Build the closed outline of a stroked polyline with the given width.

        Args:
            points: The centreline points.
            width: The total stroke width.

        Returns:
            The closed stroke outline
        """
        ...

    @overload
    @classmethod
    def stroke(cls, points: List[Vector2], width: float, *, closed: Optional[bool] = None) -> PointListResult:
        """Build the closed outline of a stroked polyline with the given width.

        Args:
            points: The centreline points.
            width: The total stroke width.

        Returns:
            The closed stroke outline
        """
        ...

    @overload
    @classmethod
    def stroke(cls, options: StrokeOptions) -> PointListResult:
        """Build the closed outline of a stroked polyline with the given width.

        Args:
            options: A polyline stroking request.

        Returns:
            The closed stroke outline
        """
        ...

    @classmethod
    def stroke(cls, *args: object, **kwargs: object) -> PointListResult:
        """Build the closed outline of a stroked polyline with the given width.

        Returns:
            The closed stroke outline
        """
        options = args[0] if args and isinstance(args[0], StrokeOptions) else StrokeOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).stroke(StrokeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def tangent(cls, curve: CurveSpec, t: float) -> Vector2:
        """Return the unit tangent vector at parameter t.

        Args:
            curve: The curve.
            t: The position in `0.0..=1.0`.

        Returns:
            The unit tangent at `t`
        """
        ...

    @overload
    @classmethod
    def tangent(cls, curve: CurveSpec, t: float, *, byArcLength: Optional[bool] = None) -> Vector2:
        """Return the unit tangent vector at parameter t.

        Args:
            curve: The curve.
            t: The position in `0.0..=1.0`.

        Returns:
            The unit tangent at `t`
        """
        ...

    @overload
    @classmethod
    def tangent(cls, options: CurvePointOptions) -> Vector2:
        """Return the unit tangent vector at parameter t.

        Args:
            options: A curve query at a parametric or arc-length position.

        Returns:
            The unit tangent at `t`
        """
        ...

    @classmethod
    def tangent(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the unit tangent vector at parameter t.

        Returns:
            The unit tangent at `t`
        """
        options = args[0] if args and isinstance(args[0], CurvePointOptions) else CurvePointOptions(*args, **kwargs)
        return CurveAPI(cls._configuration()).tangent(CurvePointRequest(**to_kwargs(options)))
