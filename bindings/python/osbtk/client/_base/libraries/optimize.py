from __future__ import annotations

from ....api.optimize_api import OptimizeAPI
from ....models.export_osb_request import ExportOsbRequest
from ....models.export_settings_input import ExportSettingsInput
from ....models.export_storyboard_request import ExportStoryboardRequest
from ....models.optimize_options_input import OptimizeOptionsInput
from ....models.optimize_osu_request import OptimizeOsuRequest
from ....models.optimize_osu_result import OptimizeOsuResult
from ....models.optimize_request import OptimizeRequest
from ....models.optimize_result import OptimizeResult
from ....models.optimize_storyboard_request import OptimizeStoryboardRequest
from ....models.storyboard import Storyboard
from ...options import ExportOsbOptions, ExportStoryboardOptions, OptimizeOptions, OptimizeOsuOptions, OptimizeStoryboardOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Optimize:
    """The stateless osb_client `Optimize` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Optimize` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> OptimizeAPI:
        """Returns the generated `Optimize` API bound to the stateless native bridge."""
        return OptimizeAPI(cls._configuration())

    @overload
    @classmethod
    def export_osb(cls, text: str) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            text: The `.osb` storyboard text to re-export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    @classmethod
    def export_osb(cls, text: str, exportSettings: Optional[ExportSettingsInput]) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            text: The `.osb` storyboard text to re-export.
            exportSettings: Optional writer/export settings.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    @classmethod
    def export_osb(cls, options: ExportOsbOptions) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            options: A direct `.osb` export request from raw text.

        Returns:
            The exported `.osb` text
        """
        ...

    @classmethod
    def export_osb(cls, *args: object, **kwargs: object) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Returns:
            The exported `.osb` text
        """
        options = args[0] if args and isinstance(args[0], ExportOsbOptions) else ExportOsbOptions(*args, **kwargs)
        return cls._api().export_osb(ExportOsbRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def export_storyboard(cls, storyboard: Storyboard) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            storyboard: The storyboard model to export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    @classmethod
    def export_storyboard(cls, storyboard: Storyboard, exportSettings: Optional[ExportSettingsInput]) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            storyboard: The storyboard model to export.
            exportSettings: Optional writer/export settings.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    @classmethod
    def export_storyboard(cls, options: ExportStoryboardOptions) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            options: A direct `.osb` export request from a storyboard model.

        Returns:
            The exported `.osb` text
        """
        ...

    @classmethod
    def export_storyboard(cls, *args: object, **kwargs: object) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Returns:
            The exported `.osb` text
        """
        options = args[0] if args and isinstance(args[0], ExportStoryboardOptions) else ExportStoryboardOptions(*args, **kwargs)
        return cls._api().export_storyboard(ExportStoryboardRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def optimize_osb(cls, options: OptimizeOptionsInput, text: str) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Args:
            options: The optimization options.
            text: The `.osb` storyboard text.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_osb(cls, options: OptimizeOptionsInput, text: str, exportSettings: Optional[ExportSettingsInput]) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Args:
            options: The optimization options.
            text: The `.osb` storyboard text.
            exportSettings: Optional writer/export settings for the optimized `.osb` text.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_osb(cls, options: OptimizeOptions) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Args:
            options: An `.osb` optimization request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @classmethod
    def optimize_osb(cls, *args: object, **kwargs: object) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOptions) else OptimizeOptions(*args, **kwargs)
        return cls._api().optimize_osb(OptimizeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def optimize_osu(cls, text: str) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Args:
            text: The `.osu` beatmap text.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_osu(cls, options: OptimizeOsuOptions) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Args:
            options: An `.osu` optimization request.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    @classmethod
    def optimize_osu(cls, *args: object, **kwargs: object) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Returns:
            The optimized `.osu` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOsuOptions) else OptimizeOsuOptions(*args, **kwargs)
        return cls._api().optimize_osu(OptimizeOsuRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def optimize_storyboard(cls, options: OptimizeOptionsInput, storyboard: Storyboard) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Args:
            options: The optimization options.
            storyboard: The storyboard model (`Generator.storyboard` shape).

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_storyboard(cls, options: OptimizeOptionsInput, storyboard: Storyboard, exportSettings: Optional[ExportSettingsInput]) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Args:
            options: The optimization options.
            storyboard: The storyboard model (`Generator.storyboard` shape).
            exportSettings: Optional writer/export settings for the optimized `.osb` text.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_storyboard(cls, options: OptimizeStoryboardOptions) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Args:
            options: A live-model optimization/export request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @classmethod
    def optimize_storyboard(cls, *args: object, **kwargs: object) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeStoryboardOptions) else OptimizeStoryboardOptions(*args, **kwargs)
        return cls._api().optimize_storyboard(OptimizeStoryboardRequest(**to_kwargs(options)))
