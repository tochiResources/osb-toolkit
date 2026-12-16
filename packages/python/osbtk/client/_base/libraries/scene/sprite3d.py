from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.object3d_api import Object3dAPI
from osbtk.client._base.libraries.scene.object3d import Object3d as Object3dBase
from typing import Any, Dict, List, Optional


class Sprite3d(Object3dBase, ABC):
    """The stateless osb_client `Sprite3d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Sprite3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Object3dAPI:
        """Returns the generated `Object3d` API bound to the stateless native bridge."""
        return Object3dAPI(cls._configuration())


