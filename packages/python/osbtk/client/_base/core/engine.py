from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.engine_api import EngineAPI
from osbtk.models.api.core.engine_configure_memory_request import EngineConfigureMemoryRequest
from osbtk.models.core.memory_limits import MemoryLimits
from osbtk.models.core.memory_release import MemoryRelease
from osbtk.models.core.memory_usage import MemoryUsage
from osbtk.client.options import EngineConfigureMemoryOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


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

    @overload
    @classmethod
    def configure_memory(cls) -> MemoryLimits:
        """Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.

        Returns:
            The effective limits
        """
        ...

    @overload
    @classmethod
    def configure_memory(cls, cacheBytes: Optional[int]) -> MemoryLimits:
        """Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.

        Args:
            cacheBytes: The most bytes the in-memory caches keep (`0` disables them).

        Returns:
            The effective limits
        """
        ...

    @overload
    @classmethod
    def configure_memory(cls, cacheBytes: Optional[int], *, recycleBytes: Optional[int] = None, recycleIdleMs: Optional[int] = None) -> MemoryLimits:
        """Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.

        Args:
            cacheBytes: The most bytes the in-memory caches keep (`0` disables them).

        Returns:
            The effective limits
        """
        ...

    @overload
    @classmethod
    def configure_memory(cls, options: EngineConfigureMemoryOptions) -> MemoryLimits:
        """Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.

        Args:
            options: `Engine.configureMemory`: the limits to change; absent fields keep their value.

        Returns:
            The effective limits
        """
        ...

    @classmethod
    def configure_memory(cls, *args: object, **kwargs: object) -> MemoryLimits:
        """Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.

        Returns:
            The effective limits
        """
        options = args[0] if args and isinstance(args[0], EngineConfigureMemoryOptions) else EngineConfigureMemoryOptions(*args, **kwargs)
        return EngineAPI(cls._configuration()).configure_memory(EngineConfigureMemoryRequest(**to_kwargs(options)))

    @classmethod
    def memory_usage(cls) -> MemoryUsage:
        """Report what the toolkit holds in memory: cached bytes and entries, the reserved WASM linear memory (WASM only), open stateful handles and the current memory limits.

        Returns:
            The memory usage
        """
        return EngineAPI(cls._configuration()).memory_usage()

    @classmethod
    def release_memory(cls) -> MemoryRelease:
        """Drop the toolkit's in-memory caches now (disk caches are kept).

        Returns:
            The released bytes
        """
        return EngineAPI(cls._configuration()).release_memory()

    @classmethod
    def version(cls) -> str:
        """Return the native osbTK engine version string.

        Returns:
            The runtime version
        """
        return EngineAPI(cls._configuration()).version().version
