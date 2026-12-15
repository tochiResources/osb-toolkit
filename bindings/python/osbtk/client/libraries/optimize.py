from __future__ import annotations

from ...api.optimize_api import OptimizeAPI
from ...models.export_osb_request import ExportOsbRequest
from ...models.export_settings_input import ExportSettingsInput
from ...models.export_storyboard_request import ExportStoryboardRequest
from ...models.optimize_options_input import OptimizeOptionsInput
from ...models.optimize_osu_request import OptimizeOsuRequest
from ...models.optimize_osu_result import OptimizeOsuResult
from ...models.optimize_request import OptimizeRequest
from ...models.optimize_result import OptimizeResult
from ...models.optimize_storyboard_request import OptimizeStoryboardRequest
from ...models.storyboard import Storyboard
from ..options import ExportOsbOptions, ExportStoryboardOptions, OptimizeOptions, OptimizeOsuOptions, OptimizeStoryboardOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Optimize:
    """The osb_client `Optimize` client."""

    def __init__(self, api: OptimizeAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Optimize` client."""
        return isinstance(value, Optimize)

    @overload
    def export_osb(self, text: str) -> str:
        """The exported `.osb` text

        Args:
            text: The `.osb` storyboard text to re-export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    def export_osb(self, text: str, exportSettings: Optional[ExportSettingsInput]) -> str:
        """The exported `.osb` text

        Args:
            text: The `.osb` storyboard text to re-export.
            exportSettings: The `exportSettings` value.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    def export_osb(self, options: ExportOsbOptions) -> str:
        """The exported `.osb` text

        Args:
            options: A direct `.osb` export request from raw text.

        Returns:
            The exported `.osb` text
        """
        ...

    def export_osb(self, *args: object, **kwargs: object) -> str:
        """The exported `.osb` text

        Returns:
            The exported `.osb` text
        """
        options = args[0] if args and isinstance(args[0], ExportOsbOptions) else ExportOsbOptions(*args, **kwargs)
        return self._api.export_osb(ExportOsbRequest(**to_kwargs(options))).value

    @overload
    def export_storyboard(self, storyboard: Storyboard) -> str:
        """The exported `.osb` text

        Args:
            storyboard: The storyboard model to export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    def export_storyboard(self, storyboard: Storyboard, exportSettings: Optional[ExportSettingsInput]) -> str:
        """The exported `.osb` text

        Args:
            storyboard: The storyboard model to export.
            exportSettings: The `exportSettings` value.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    def export_storyboard(self, options: ExportStoryboardOptions) -> str:
        """The exported `.osb` text

        Args:
            options: A direct `.osb` export request from a storyboard model.

        Returns:
            The exported `.osb` text
        """
        ...

    def export_storyboard(self, *args: object, **kwargs: object) -> str:
        """The exported `.osb` text

        Returns:
            The exported `.osb` text
        """
        options = args[0] if args and isinstance(args[0], ExportStoryboardOptions) else ExportStoryboardOptions(*args, **kwargs)
        return self._api.export_storyboard(ExportStoryboardRequest(**to_kwargs(options))).value

    @overload
    def optimize_osb(self, options: OptimizeOptionsInput, text: str) -> OptimizeResult:
        """The optimized `.osb` text and stats

        Args:
            options: The optimization options.
            text: The `.osb` storyboard text.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    def optimize_osb(self, options: OptimizeOptionsInput, text: str, exportSettings: Optional[ExportSettingsInput]) -> OptimizeResult:
        """The optimized `.osb` text and stats

        Args:
            options: The optimization options.
            text: The `.osb` storyboard text.
            exportSettings: The `exportSettings` value.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    def optimize_osb(self, options: OptimizeOptions) -> OptimizeResult:
        """The optimized `.osb` text and stats

        Args:
            options: An `.osb` optimization request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    def optimize_osb(self, *args: object, **kwargs: object) -> OptimizeResult:
        """The optimized `.osb` text and stats

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOptions) else OptimizeOptions(*args, **kwargs)
        return self._api.optimize_osb(OptimizeRequest(**to_kwargs(options)))

    @overload
    def optimize_osu(self, text: str) -> OptimizeOsuResult:
        """The optimized `.osu` text and stats

        Args:
            text: The `.osu` beatmap text.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    @overload
    def optimize_osu(self, options: OptimizeOsuOptions) -> OptimizeOsuResult:
        """The optimized `.osu` text and stats

        Args:
            options: An `.osu` optimization request.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    def optimize_osu(self, *args: object, **kwargs: object) -> OptimizeOsuResult:
        """The optimized `.osu` text and stats

        Returns:
            The optimized `.osu` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOsuOptions) else OptimizeOsuOptions(*args, **kwargs)
        return self._api.optimize_osu(OptimizeOsuRequest(**to_kwargs(options)))

    @overload
    def optimize_storyboard(self, options: OptimizeOptionsInput, storyboard: Storyboard) -> OptimizeResult:
        """The optimized `.osb` text and stats

        Args:
            options: The optimization options.
            storyboard: The storyboard model (`Generator.storyboard` shape).

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    def optimize_storyboard(self, options: OptimizeOptionsInput, storyboard: Storyboard, exportSettings: Optional[ExportSettingsInput]) -> OptimizeResult:
        """The optimized `.osb` text and stats

        Args:
            options: The optimization options.
            storyboard: The storyboard model (`Generator.storyboard` shape).
            exportSettings: The `exportSettings` value.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    def optimize_storyboard(self, options: OptimizeStoryboardOptions) -> OptimizeResult:
        """The optimized `.osb` text and stats

        Args:
            options: A live-model optimization/export request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    def optimize_storyboard(self, *args: object, **kwargs: object) -> OptimizeResult:
        """The optimized `.osb` text and stats

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeStoryboardOptions) else OptimizeStoryboardOptions(*args, **kwargs)
        return self._api.optimize_storyboard(OptimizeStoryboardRequest(**to_kwargs(options)))
