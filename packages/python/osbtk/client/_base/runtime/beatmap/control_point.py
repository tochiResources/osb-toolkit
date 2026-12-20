from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.beatmap.control_point_api import ControlPointAPI
from osbtk.models.beatmap.control_point import ControlPoint as ControlPointModel
from osbtk.models.api.beatmap.control_point_configure_request import ControlPointConfigureRequest
from osbtk.models.api.beatmap.control_point_value_request import ControlPointValueRequest
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import ControlPointConfigureOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ControlPoint(Disposable, ABC):
    """The osb_client `ControlPoint` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: ControlPointAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
        self._configuration = configuration
        self._value = value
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

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        raise RuntimeError(f"Unsupported runtime value client: {tag}")

    @staticmethod
    def _bind_value(model: Any, value: Any) -> Any:
        """Coerces the bound runtime value model to a request property model."""
        if isinstance(value, model):
            return value
        data = value.to_dict() if hasattr(value, "to_dict") else value
        return model.from_dict(data)

    def bpm(self) -> float:
        """Return the control point's effective beats per minute.

        Returns:
            The BPM for the control point
        """
        return ControlPointAPI(self._configuration).bpm(ControlPointValueRequest(control_point=self._bind_value(ControlPointModel, self._value))).value

    def is_inherited(self) -> bool:
        """Return whether the control point is inherited rather than a red timing point.

        Returns:
            Whether the control point is inherited
        """
        return ControlPointAPI(self._configuration).is_inherited(ControlPointValueRequest(control_point=self._bind_value(ControlPointModel, self._value))).value

    def configure(self, options: ControlPointConfigureOptions) -> ControlPointRuntime:
        """Update the control point runtime value's fields and return it.

        Returns:
            Update the control point runtime value's fields and return it.
        """
        return self._create_value_client("ControlPoint", ControlPointAPI(self._configuration).configure(ControlPointConfigureRequest(**to_kwargs(options), control_point=self._bind_value(ControlPointModel, self._value))))
