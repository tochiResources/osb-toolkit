from __future__ import annotations

from ...api.control_point_api import ControlPointAPI
from ...models.control_point import ControlPoint
from ...models.control_point_value_request import ControlPointValueRequest
from ..options import ControlPointValueOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class ControlPoint:
    """The osb_client `ControlPoint` client."""

    def __init__(self, api: ControlPointAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `ControlPoint` client."""
        return isinstance(value, ControlPoint)

    @overload
    def bpm(self, controlPoint: ControlPoint) -> float:
        """Return the control point's effective beats per minute.

        Args:
            controlPoint: The control point whose properties are queried.

        Returns:
            The BPM for the control point
        """
        ...

    @overload
    def bpm(self, options: ControlPointValueOptions) -> float:
        """Return the control point's effective beats per minute.

        Args:
            options: A property query against a control point.

        Returns:
            The BPM for the control point
        """
        ...

    def bpm(self, *args: object, **kwargs: object) -> float:
        """Return the control point's effective beats per minute.

        Returns:
            The BPM for the control point
        """
        options = args[0] if args and isinstance(args[0], ControlPointValueOptions) else ControlPointValueOptions(*args, **kwargs)
        return self._api.bpm(ControlPointValueRequest(**to_kwargs(options))).value

    @overload
    def is_inherited(self, controlPoint: ControlPoint) -> bool:
        """Return whether the control point is inherited rather than a red timing point.

        Args:
            controlPoint: The control point whose properties are queried.

        Returns:
            Whether the control point is inherited
        """
        ...

    @overload
    def is_inherited(self, options: ControlPointValueOptions) -> bool:
        """Return whether the control point is inherited rather than a red timing point.

        Args:
            options: A property query against a control point.

        Returns:
            Whether the control point is inherited
        """
        ...

    def is_inherited(self, *args: object, **kwargs: object) -> bool:
        """Return whether the control point is inherited rather than a red timing point.

        Returns:
            Whether the control point is inherited
        """
        options = args[0] if args and isinstance(args[0], ControlPointValueOptions) else ControlPointValueOptions(*args, **kwargs)
        return self._api.is_inherited(ControlPointValueRequest(**to_kwargs(options))).value
