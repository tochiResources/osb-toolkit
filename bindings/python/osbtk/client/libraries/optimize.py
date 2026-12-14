from __future__ import annotations

from ...api.optimize_api import OptimizeAPI
from ...models.optimize_options_input import OptimizeOptionsInput
from ...models.optimize_osu_request import OptimizeOsuRequest
from ...models.optimize_osu_result import OptimizeOsuResult
from ...models.optimize_request import OptimizeRequest
from ...models.optimize_result import OptimizeResult
from ..options import OptimizeOptions, OptimizeOsuOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Optimize:
    """The clean `Optimize` client."""

    def __init__(self, api: OptimizeAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Optimize)

    @overload
    def optimize_osb(self, options: OptimizeOptionsInput, text: str) -> OptimizeResult:
        """An `.osb` optimization request.

        Args:
            options: The optimization options.
            text: The `.osb` storyboard text.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    def optimize_osb(self, options: OptimizeOptions) -> OptimizeResult:
        """An `.osb` optimization request.

        Args:
            options: An `.osb` optimization request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    def optimize_osb(self, *args: object, **kwargs: object) -> OptimizeResult:
        """An `.osb` optimization request.

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOptions) else OptimizeOptions(*args, **kwargs)
        return self._api.optimize_osb(OptimizeRequest(**to_kwargs(options)))

    @overload
    def optimize_osu(self, text: str) -> OptimizeOsuResult:
        """An `.osu` optimization request.

        Args:
            text: The `.osu` beatmap text.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    @overload
    def optimize_osu(self, options: OptimizeOsuOptions) -> OptimizeOsuResult:
        """An `.osu` optimization request.

        Args:
            options: An `.osu` optimization request.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    def optimize_osu(self, *args: object, **kwargs: object) -> OptimizeOsuResult:
        """An `.osu` optimization request.

        Returns:
            The optimized `.osu` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOsuOptions) else OptimizeOsuOptions(*args, **kwargs)
        return self._api.optimize_osu(OptimizeOsuRequest(**to_kwargs(options)))
