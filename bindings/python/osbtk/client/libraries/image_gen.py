from __future__ import annotations

from ...api.image_gen_api import ImageGenAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.libraries.image_gen import ImageGen as ImageGenBase


class ImageGen(ImageGenBase):
    """The osb_client `ImageGen` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `ImageGen` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(ImageGenAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "ImageGen"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `ImageGen` client."""
        return isinstance(value, ImageGen)

