from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.control_point_api import ControlPointAPI
from ....models.control_point import ControlPoint
from ....models.control_point_value_request import ControlPointValueRequest
from ....client_support import Disposable
from ...options import ControlPointValueOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class ControlPoint(Disposable, ABC):
    """The osb_client `ControlPoint` abstract base client."""

    def __init__(self, api: ControlPointAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api
        self._client_closed = False
        self._client_lease = None

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "ControlPoint":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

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
