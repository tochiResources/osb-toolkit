from __future__ import annotations

from ...api.media_api import MediaAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.media import Media as MediaBase


class Media(MediaBase):
    """The osb_client `Media` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Media` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(MediaAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Media"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Media` client."""
        return isinstance(value, Media)

