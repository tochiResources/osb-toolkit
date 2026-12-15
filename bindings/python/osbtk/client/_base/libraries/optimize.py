from __future__ import annotations

from abc import ABC, abstractmethod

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
from ....client_support import Disposable
from ...options import ExportOsbOptions, ExportStoryboardOptions, OptimizeOptions, OptimizeOsuOptions, OptimizeStoryboardOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Optimize(Disposable, ABC):
    """The osb_client `Optimize` abstract base client."""

    def __init__(self, api: OptimizeAPI) -> None:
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

    def __enter__(self) -> "Optimize":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def export_osb(self, text: str) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            text: The `.osb` storyboard text to re-export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    def export_osb(self, text: str, exportSettings: Optional[ExportSettingsInput]) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            text: The `.osb` storyboard text to re-export.
            exportSettings: Optional writer/export settings.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    def export_osb(self, options: ExportOsbOptions) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            options: A direct `.osb` export request from raw text.

        Returns:
            The exported `.osb` text
        """
        ...

    def export_osb(self, *args: object, **kwargs: object) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Returns:
            The exported `.osb` text
        """
        options = args[0] if args and isinstance(args[0], ExportOsbOptions) else ExportOsbOptions(*args, **kwargs)
        return self._api.export_osb(ExportOsbRequest(**to_kwargs(options))).value

    @overload
    def export_storyboard(self, storyboard: Storyboard) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            storyboard: The storyboard model to export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    def export_storyboard(self, storyboard: Storyboard, exportSettings: Optional[ExportSettingsInput]) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            storyboard: The storyboard model to export.
            exportSettings: Optional writer/export settings.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    def export_storyboard(self, options: ExportStoryboardOptions) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            options: A direct `.osb` export request from a storyboard model.

        Returns:
            The exported `.osb` text
        """
        ...

    def export_storyboard(self, *args: object, **kwargs: object) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Returns:
            The exported `.osb` text
        """
        options = args[0] if args and isinstance(args[0], ExportStoryboardOptions) else ExportStoryboardOptions(*args, **kwargs)
        return self._api.export_storyboard(ExportStoryboardRequest(**to_kwargs(options))).value

    @overload
    def optimize_osb(self, options: OptimizeOptionsInput, text: str) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Args:
            options: The optimization options.
            text: The `.osb` storyboard text.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    def optimize_osb(self, options: OptimizeOptionsInput, text: str, exportSettings: Optional[ExportSettingsInput]) -> OptimizeResult:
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
    def optimize_osb(self, options: OptimizeOptions) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Args:
            options: An `.osb` optimization request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    def optimize_osb(self, *args: object, **kwargs: object) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOptions) else OptimizeOptions(*args, **kwargs)
        return self._api.optimize_osb(OptimizeRequest(**to_kwargs(options)))

    @overload
    def optimize_osu(self, text: str) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Args:
            text: The `.osu` beatmap text.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    @overload
    def optimize_osu(self, options: OptimizeOsuOptions) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Args:
            options: An `.osu` optimization request.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    def optimize_osu(self, *args: object, **kwargs: object) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Returns:
            The optimized `.osu` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOsuOptions) else OptimizeOsuOptions(*args, **kwargs)
        return self._api.optimize_osu(OptimizeOsuRequest(**to_kwargs(options)))

    @overload
    def optimize_storyboard(self, options: OptimizeOptionsInput, storyboard: Storyboard) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Args:
            options: The optimization options.
            storyboard: The storyboard model (`Generator.storyboard` shape).

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    def optimize_storyboard(self, options: OptimizeOptionsInput, storyboard: Storyboard, exportSettings: Optional[ExportSettingsInput]) -> OptimizeResult:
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
    def optimize_storyboard(self, options: OptimizeStoryboardOptions) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Args:
            options: A live-model optimization/export request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    def optimize_storyboard(self, *args: object, **kwargs: object) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeStoryboardOptions) else OptimizeStoryboardOptions(*args, **kwargs)
        return self._api.optimize_storyboard(OptimizeStoryboardRequest(**to_kwargs(options)))
