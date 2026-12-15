from __future__ import annotations

from abc import ABC, abstractmethod
from ...api.group_api import GroupAPI
from ...api_client import ApiClient
from ...client_support import ClientSessions
from typing import Any, Optional
from .._base.runtime.group import Group as GroupBase
from .animation import Animation, AnimationImpl
from .sample import Sample, SampleImpl
from .sprite import Sprite, SpriteImpl


class Group(GroupBase):
    """The abstract osb_client `Group` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly."""

    def __init__(self, api_client: Optional[ApiClient] = None, handle: int = 0) -> None:
        """Creates a new `Group` client."""
        lease = ClientSessions.runtime(api_client)
        super().__init__(GroupAPI(lease.api_client), handle)
        self._configuration = lease.api_client
        self._client_lease = lease

    def _client_kind(self) -> str:
        """The concrete superset client kind."""
        return "Group"

    @staticmethod
    @abstractmethod
    def _runtime_client_marker() -> None:
        """Marks this runtime client as abstract so it cannot be initialized explicitly."""

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Group` client."""
        return isinstance(value, Group)

    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""
        return SpriteImpl(self._configuration, layer, sprite)

    def _create_animation_client(self, layer: int, sprite: int) -> Animation:
        """Creates the public animation client for a layer/sprite handle pair."""
        return AnimationImpl(self._configuration, layer, sprite)

    def _create_sample_client(self, layer: int, sample: int) -> Sample:
        """Creates the public sample client for a layer/sample handle pair."""
        return SampleImpl(self._configuration, layer, sample)

    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a child group handle."""
        return GroupImpl(self._configuration, handle)


class GroupImpl(Group):
    """Internal concrete `Group` implementation returned by the runtime factories."""

    @staticmethod
    def _runtime_client_marker() -> None:
        """Concrete implementation of the runtime client marker."""
        return None
