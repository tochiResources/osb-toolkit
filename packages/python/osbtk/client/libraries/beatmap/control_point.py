from __future__ import annotations

from osbtk.api.beatmap.control_point_api import ControlPointAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.beatmap.control_point import ControlPoint as ControlPointBase


class ControlPoint(ControlPointBase, ABC):
    """The abstract stateless osb_client `ControlPoint` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> ControlPointAPI:
        """Returns the generated `ControlPoint` API client bound to the stateless bridge."""
        return ControlPointAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
