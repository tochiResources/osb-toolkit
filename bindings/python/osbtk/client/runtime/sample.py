from __future__ import annotations

from ...api.sample_api import SampleAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.sample import Sample as SampleBase


class Sample(SampleBase):
    """The osb_client `Sample` client."""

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
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Sample` client."""
        return isinstance(value, Sample)

    def _create_sample_client(self, layer: int, sample: int) -> Sample:
        """Creates the public sample client for a layer/sample handle pair."""
        return Sample(self._configuration, layer, sample)

