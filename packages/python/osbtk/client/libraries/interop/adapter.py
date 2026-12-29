from __future__ import annotations

from osbtk.api.interop.adapter_api import AdapterAPI
from osbtk.client_support import ClientSessions
from abc import ABC, abstractmethod
from typing import Any
from osbtk.client._base.libraries.interop.adapter import Adapter as AdapterBase


class Adapter(AdapterBase, ABC):
    """The abstract stateless osb_client `Adapter` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the shared stateless native bridge configuration."""
        return ClientSessions.stateless_configuration()

    @classmethod
    def _api(cls) -> AdapterAPI:
        """Returns the generated `Adapter` API client bound to the stateless bridge."""
        return AdapterAPI(cls._configuration())

    @staticmethod
    @abstractmethod
    def _stateless_client_marker() -> None:
        """Marks this static stateless client as abstract so it cannot be initialized."""
