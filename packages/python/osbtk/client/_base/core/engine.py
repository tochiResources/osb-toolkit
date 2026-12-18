from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.engine_api import EngineAPI
from typing import Any, Dict, List, Optional, Union


class Engine(ABC):
    """The stateless osb_client `Engine` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Engine` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> EngineAPI:
        """Returns the generated `Engine` API bound to the stateless native bridge."""
        return EngineAPI(cls._configuration())

    @classmethod
    def version(cls) -> str:
        """Return the native osbTK engine version string.

        Returns:
            The runtime version
        """
        return EngineAPI(cls._configuration()).version().version
