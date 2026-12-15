from __future__ import annotations

from ...api.command_api import CommandAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.core.command import Command as CommandBase


class Command(CommandBase):
    """The osb_client `Command` client."""

    def __init__(self, api_client: Optional[ApiClient] = None) -> None:
        """Creates a new `Command` client."""
        lease = ClientSessions.stateless(api_client)
        super().__init__(CommandAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Command"

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Command` client."""
        return isinstance(value, Command)

