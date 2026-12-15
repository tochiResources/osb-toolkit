from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.loop_api import LoopAPI
from ....models.loop_detect_request import LoopDetectRequest
from ....models.loop_detect_result import LoopDetectResult
from ....models.loop_sample_input import LoopSampleInput
from ....client_support import Disposable
from ...options import LoopDetectOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Loop(Disposable, ABC):
    """The osb_client `Loop` abstract base client."""

    def __init__(self, api: LoopAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api
        self._client_closed = False
        self._client_lease = None

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Loop":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def detect(self, maxPeriod: float, minPeriod: float, samples: List[LoopSampleInput], tolerance: float) -> LoopDetectResult:
        """Detect a repeating loop period in a channel or sample sequence.

        Args:
            maxPeriod: Maximum candidate period.
            minPeriod: Minimum candidate period.
            samples: The sampled signal.
            tolerance: Maximum allowed mismatch.

        Returns:
            The detected loop period, if any
        """
        ...

    @overload
    def detect(self, options: LoopDetectOptions) -> LoopDetectResult:
        """Detect a repeating loop period in a channel or sample sequence.

        Args:
            options: Detect a repeating loop period in a channel or sample sequence.

        Returns:
            The detected loop period, if any
        """
        ...

    def detect(self, *args: object, **kwargs: object) -> LoopDetectResult:
        """Detect a repeating loop period in a channel or sample sequence.

        Returns:
            The detected loop period, if any
        """
        options = args[0] if args and isinstance(args[0], LoopDetectOptions) else LoopDetectOptions(*args, **kwargs)
        return self._api.detect(LoopDetectRequest(**to_kwargs(options)))
