from __future__ import annotations

from abc import ABC, abstractmethod
from osbtk.api.storyboard.sample_api import SampleAPI
from osbtk.api_client import ApiClient
from osbtk.client_support import ClientSessions
from typing import Any, Optional, Union
from osbtk.client._base.runtime.storyboard.sample import Sample as SampleBase


class Sample(SampleBase):
    """The abstract osb_client `Sample` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly."""

    def __init__(self, configuration: ApiClient, api: SampleAPI, layer: int, sample: int) -> None:
        """Creates a new `Sample` client."""
        lease = ClientSessions.runtime(configuration)
        super().__init__(configuration, api, layer, sample)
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
        return isinstance(value, SampleBase)

    def _create_sample_client(self, layer: int, sample: int) -> Sample:
        """Creates the public sample client for a layer/sample handle pair."""
        return SampleImpl(self._configuration, layer, sample)


class SampleImpl(Sample):
    """Internal concrete `Sample` implementation returned by the runtime factories."""

    def __init__(self, configuration: ApiClient, layer: int, sample: int) -> None:
        """Creates a concrete `Sample` implementation sharing the runtime configuration."""
        super().__init__(configuration, SampleAPI(configuration), layer, sample)

    @staticmethod
    def _runtime_client_marker() -> None:
        """Concrete implementation of the runtime client marker."""
        return None
