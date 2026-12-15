from __future__ import annotations

from ...api.loop_api import LoopAPI
from ...models.loop_detect_request import LoopDetectRequest
from ...models.loop_detect_result import LoopDetectResult
from ...models.loop_sample_input import LoopSampleInput
from ..options import LoopDetectOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Loop:
    """The osb_client `Loop` client."""

    def __init__(self, api: LoopAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Loop` client."""
        return isinstance(value, Loop)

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
