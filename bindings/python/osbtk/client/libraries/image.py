from __future__ import annotations

from ...api.image_api import ImageAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.image import Image as ImageBase


class Image(ImageBase):
    """The osb_client `Image` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Image` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(ImageAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Image"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Image` client."""
        return isinstance(value, Image)

