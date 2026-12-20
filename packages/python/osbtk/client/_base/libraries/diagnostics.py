from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.diagnostics.diagnostics_api import DiagnosticsAPI
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.api.diagnostics.diagnose_beatmap_request import DiagnoseBeatmapRequest
from osbtk.models.api.diagnostics.diagnose_storyboard_request import DiagnoseStoryboardRequest
from osbtk.models.diagnostics.diagnostic_report import DiagnosticReport
from osbtk.models.diagnostics.frame_stats_options import FrameStatsOptions
from osbtk.models.api.diagnostics.frame_stats_request import FrameStatsRequest
from osbtk.models.api.diagnostics.frame_stats_result import FrameStatsResult
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.api.text.text_request import TextRequest
from osbtk.client.options import DiagnoseBeatmapOptions, DiagnoseStoryboardOptions, FrameStatsRequestOptions, TextRequestOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Diagnostics(ABC):
    """The stateless osb_client `Diagnostics` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Diagnostics` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> DiagnosticsAPI:
        """Returns the generated `Diagnostics` API bound to the stateless native bridge."""
        return DiagnosticsAPI(cls._configuration())

    @overload
    @classmethod
    def diagnose_beatmap(cls, beatmap: Beatmap) -> DiagnosticReport:
        """Diagnose a beatmap model for timing, structure and metadata issues.

        Args:
            beatmap: The beatmap model.

        Returns:
            Diagnostics for the beatmap model
        """
        ...

    @overload
    @classmethod
    def diagnose_beatmap(cls, options: DiagnoseBeatmapOptions) -> DiagnosticReport:
        """Diagnose a beatmap model for timing, structure and metadata issues.

        Args:
            options: A diagnostics request for the beatmap model.

        Returns:
            Diagnostics for the beatmap model
        """
        ...

    @classmethod
    def diagnose_beatmap(cls, *args: object, **kwargs: object) -> DiagnosticReport:
        """Diagnose a beatmap model for timing, structure and metadata issues.

        Returns:
            Diagnostics for the beatmap model
        """
        options = args[0] if args and isinstance(args[0], DiagnoseBeatmapOptions) else DiagnoseBeatmapOptions(*args, **kwargs)
        return DiagnosticsAPI(cls._configuration()).diagnose_beatmap(DiagnoseBeatmapRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def diagnose_osb(cls, text: str) -> DiagnosticReport:
        """Diagnose .osb storyboard text for parse and authoring issues.

        Args:
            text: The text payload.

        Returns:
            Diagnostics for an `.osb` storyboard
        """
        ...

    @overload
    @classmethod
    def diagnose_osb(cls, options: TextRequestOptions) -> DiagnosticReport:
        """Diagnose .osb storyboard text for parse and authoring issues.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            Diagnostics for an `.osb` storyboard
        """
        ...

    @classmethod
    def diagnose_osb(cls, *args: object, **kwargs: object) -> DiagnosticReport:
        """Diagnose .osb storyboard text for parse and authoring issues.

        Returns:
            Diagnostics for an `.osb` storyboard
        """
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
        return DiagnosticsAPI(cls._configuration()).diagnose_osb(TextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def diagnose_osu(cls, text: str) -> DiagnosticReport:
        """Diagnose .osu beatmap text for timing and structure issues.

        Args:
            text: The text payload.

        Returns:
            Diagnostics for an `.osu` beatmap
        """
        ...

    @overload
    @classmethod
    def diagnose_osu(cls, options: TextRequestOptions) -> DiagnosticReport:
        """Diagnose .osu beatmap text for timing and structure issues.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            Diagnostics for an `.osu` beatmap
        """
        ...

    @classmethod
    def diagnose_osu(cls, *args: object, **kwargs: object) -> DiagnosticReport:
        """Diagnose .osu beatmap text for timing and structure issues.

        Returns:
            Diagnostics for an `.osu` beatmap
        """
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
        return DiagnosticsAPI(cls._configuration()).diagnose_osu(TextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def diagnose_storyboard(cls, storyboard: Storyboard) -> DiagnosticReport:
        """Diagnose a storyboard model for command, timing and overlap issues.

        Args:
            storyboard: The storyboard model.

        Returns:
            Diagnostics for the storyboard model
        """
        ...

    @overload
    @classmethod
    def diagnose_storyboard(cls, options: DiagnoseStoryboardOptions) -> DiagnosticReport:
        """Diagnose a storyboard model for command, timing and overlap issues.

        Args:
            options: A diagnostics request for the storyboard model.

        Returns:
            Diagnostics for the storyboard model
        """
        ...

    @classmethod
    def diagnose_storyboard(cls, *args: object, **kwargs: object) -> DiagnosticReport:
        """Diagnose a storyboard model for command, timing and overlap issues.

        Returns:
            Diagnostics for the storyboard model
        """
        options = args[0] if args and isinstance(args[0], DiagnoseStoryboardOptions) else DiagnoseStoryboardOptions(*args, **kwargs)
        return DiagnosticsAPI(cls._configuration()).diagnose_storyboard(DiagnoseStoryboardRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def frame_stats(cls, storyboard: Storyboard) -> FrameStatsResult:
        """Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.

        Args:
            storyboard: The storyboard model.

        Returns:
            The worst frames and the frame-load findings
        """
        ...

    @overload
    @classmethod
    def frame_stats(cls, storyboard: Storyboard, *, options: Optional[FrameStatsOptions] = None) -> FrameStatsResult:
        """Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.

        Args:
            storyboard: The storyboard model.

        Returns:
            The worst frames and the frame-load findings
        """
        ...

    @overload
    @classmethod
    def frame_stats(cls, options: FrameStatsRequestOptions) -> FrameStatsResult:
        """Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.

        Args:
            options: A frame-load analysis request for the storyboard model.

        Returns:
            The worst frames and the frame-load findings
        """
        ...

    @classmethod
    def frame_stats(cls, *args: object, **kwargs: object) -> FrameStatsResult:
        """Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.

        Returns:
            The worst frames and the frame-load findings
        """
        options = args[0] if args and isinstance(args[0], FrameStatsRequestOptions) else FrameStatsRequestOptions(*args, **kwargs)
        return DiagnosticsAPI(cls._configuration()).frame_stats(FrameStatsRequest(**to_kwargs(options)))
