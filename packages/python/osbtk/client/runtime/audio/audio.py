from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.audio.audio_api import AudioAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.audio.audio import Audio as AudioBase


class Audio(AudioBase):
    """The abstract osb_client `Audio` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly."""

    def __init__(self, configuration: ApiClient, api: AudioAPI) -> None:
        """Creates a new `Audio` client."""
        lease = ClientSessions.runtime(configuration)
        super().__init__(configuration, api)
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
        return isinstance(value, AudioBase)


class AudioImpl(Audio):
    """Internal concrete `Audio` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient) -> None:
        """Creates a concrete `Audio` implementation sharing the runtime configuration."""
        super().__init__(configuration, AudioAPI(configuration))

    @staticmethod
    def _runtime_client_marker() -> None:
        """Concrete implementation of the runtime client marker."""
        return None
