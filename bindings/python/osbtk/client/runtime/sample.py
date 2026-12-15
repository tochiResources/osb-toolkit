from __future__ import annotations

from abc import ABC, abstractmethod
from ...api.sample_api import SampleAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.sample import Sample as SampleBase


class Sample(SampleBase):
    """The abstract osb_client `Sample` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly."""

    def __init__(self, api_client: Optional[ApiClient] = None, layer: int = 0, sample: int = 0) -> None:
        """Creates a new `Sample` client."""
        lease = ClientSessions.runtime(api_client)
        super().__init__(SampleAPI(lease.api_client), layer, sample)
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Sample"

    @staticmethod
    @abstractmethod
    def _runtime_client_marker() -> None:
        """Marks this runtime client as abstract so it cannot be initialized explicitly."""

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Sample` client."""
        return isinstance(value, Sample)

    def _create_sample_client(self, layer: int, sample: int) -> Sample:
        """Creates the public sample client for a layer/sample handle pair."""
        return SampleImpl(self._configuration, layer, sample)


class SampleImpl(Sample):
    """Internal concrete `Sample` implementation returned by the runtime factories."""

    @staticmethod
    def _runtime_client_marker() -> None:
        """Concrete implementation of the runtime client marker."""
        return None
