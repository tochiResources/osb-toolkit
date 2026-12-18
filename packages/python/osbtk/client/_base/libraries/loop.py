from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.loops.loop_api import LoopAPI
from osbtk.models.api.loops.loop_detect_request import LoopDetectRequest
from osbtk.models.api.loops.loop_detect_result import LoopDetectResult
from osbtk.models.loops.loop_sample import LoopSample
from osbtk.client.options import LoopDetectOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Loop(ABC):
    """The stateless osb_client `Loop` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Loop` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> LoopAPI:
        """Returns the generated `Loop` API bound to the stateless native bridge."""
        return LoopAPI(cls._configuration())

    @overload
    @classmethod
    def detect(cls, samples: List[LoopSample], minPeriod: float, maxPeriod: float, tolerance: float) -> LoopDetectResult:
        """Detect a repeating loop period in a channel or sample sequence.

        Args:
            samples: The sampled signal.
            minPeriod: Minimum candidate period.
            maxPeriod: Maximum candidate period.
            tolerance: Maximum allowed mismatch.

        Returns:
            The detected loop period, if any
        """
        ...

    @overload
    @classmethod
    def detect(cls, options: LoopDetectOptions) -> LoopDetectResult:
        """Detect a repeating loop period in a channel or sample sequence.

        Args:
            options: Detect a repeating loop period in a channel or sample sequence.

        Returns:
            The detected loop period, if any
        """
        ...

    @classmethod
    def detect(cls, *args: object, **kwargs: object) -> LoopDetectResult:
        """Detect a repeating loop period in a channel or sample sequence.

        Returns:
            The detected loop period, if any
        """
        options = args[0] if args and isinstance(args[0], LoopDetectOptions) else LoopDetectOptions(*args, **kwargs)
        return LoopAPI(cls._configuration()).detect(LoopDetectRequest(**to_kwargs(options)))
