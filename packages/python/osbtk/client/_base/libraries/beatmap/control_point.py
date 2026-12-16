from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.beatmap.control_point_api import ControlPointAPI
from osbtk.models.beatmap.control_point import ControlPoint
from osbtk.models.api.beatmap.control_point_value_request import ControlPointValueRequest
from osbtk.client.options import ControlPointValueOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class ControlPoint(ABC):
    """The stateless osb_client `ControlPoint` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ControlPoint` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ControlPointAPI:
        """Returns the generated `ControlPoint` API bound to the stateless native bridge."""
        return ControlPointAPI(cls._configuration())

    @overload
    @classmethod
    def bpm(cls, controlPoint: ControlPoint) -> float:
        """Return the control point's effective beats per minute.

        Args:
            controlPoint: The control point whose properties are queried.

        Returns:
            The BPM for the control point
        """
        ...

    @overload
    @classmethod
    def bpm(cls, options: ControlPointValueOptions) -> float:
        """Return the control point's effective beats per minute.

        Args:
            options: A property query against a control point.

        Returns:
            The BPM for the control point
        """
        ...

    @classmethod
    def bpm(cls, *args: object, **kwargs: object) -> float:
        """Return the control point's effective beats per minute.

        Returns:
            The BPM for the control point
        """
        options = args[0] if args and isinstance(args[0], ControlPointValueOptions) else ControlPointValueOptions(*args, **kwargs)
        return ControlPointAPI(cls._configuration()).bpm(ControlPointValueRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def is_inherited(cls, controlPoint: ControlPoint) -> bool:
        """Return whether the control point is inherited rather than a red timing point.

        Args:
            controlPoint: The control point whose properties are queried.

        Returns:
            Whether the control point is inherited
        """
        ...

    @overload
    @classmethod
    def is_inherited(cls, options: ControlPointValueOptions) -> bool:
        """Return whether the control point is inherited rather than a red timing point.

        Args:
            options: A property query against a control point.

        Returns:
            Whether the control point is inherited
        """
        ...

    @classmethod
    def is_inherited(cls, *args: object, **kwargs: object) -> bool:
        """Return whether the control point is inherited rather than a red timing point.

        Returns:
            Whether the control point is inherited
        """
        options = args[0] if args and isinstance(args[0], ControlPointValueOptions) else ControlPointValueOptions(*args, **kwargs)
        return ControlPointAPI(cls._configuration()).is_inherited(ControlPointValueRequest(**to_kwargs(options))).value
