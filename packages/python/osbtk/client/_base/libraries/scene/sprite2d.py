from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.object2d_api import Object2dAPI
from osbtk.client._base.libraries.scene.object2d import Object2d as Object2dBase
from typing import Any, Dict, List, Optional


class Sprite2d(Object2dBase, ABC):
    """The stateless osb_client `Sprite2d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Sprite2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Object2dAPI:
        """Returns the generated `Object2d` API bound to the stateless native bridge."""
        return Object2dAPI(cls._configuration())


