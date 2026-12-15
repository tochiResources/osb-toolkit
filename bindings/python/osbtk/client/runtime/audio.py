from __future__ import annotations

from abc import ABC, abstractmethod
from ...api.audio_api import AudioAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.audio import Audio as AudioBase


class Audio(AudioBase):
    """The abstract osb_client `Audio` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Audio` client."""
        lease = ClientSessions.runtime(api_client)
        super().__init__(AudioAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Audio"

    @staticmethod
    @abstractmethod
    def _runtime_client_marker() -> None:
        """Marks this runtime client as abstract so it cannot be initialized explicitly."""

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Audio` client."""
        return isinstance(value, Audio)


class AudioImpl(Audio):
    """Internal concrete `Audio` implementation returned by the runtime factories."""

    @staticmethod
    def _runtime_client_marker() -> None:
        """Concrete implementation of the runtime client marker."""
        return None
