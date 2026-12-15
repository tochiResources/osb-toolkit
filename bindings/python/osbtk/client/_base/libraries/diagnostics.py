from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.diagnostics_api import DiagnosticsAPI
from ....models.beatmap import Beatmap
from ....models.diagnose_beatmap_request import DiagnoseBeatmapRequest
from ....models.diagnose_storyboard_request import DiagnoseStoryboardRequest
from ....models.diagnostic_report import DiagnosticReport
from ....models.storyboard import Storyboard
from ....models.text_request import TextRequest
from ....client_support import Disposable
from ...options import DiagnoseBeatmapOptions, DiagnoseStoryboardOptions, TextOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Diagnostics(Disposable, ABC):
    """The osb_client `Diagnostics` abstract base client."""

    def __init__(self, api: DiagnosticsAPI) -> None:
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

    def __enter__(self) -> "Diagnostics":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def diagnose_beatmap(self, beatmap: Beatmap) -> DiagnosticReport:
        """Diagnose a beatmap model for timing, structure and metadata issues.

        Args:
            beatmap: The beatmap model.

        Returns:
            Diagnostics for the beatmap model
        """
        ...

    @overload
    def diagnose_beatmap(self, options: DiagnoseBeatmapOptions) -> DiagnosticReport:
        """Diagnose a beatmap model for timing, structure and metadata issues.

        Args:
            options: A diagnostics request for the beatmap model.

        Returns:
            Diagnostics for the beatmap model
        """
        ...

    def diagnose_beatmap(self, *args: object, **kwargs: object) -> DiagnosticReport:
        """Diagnose a beatmap model for timing, structure and metadata issues.

        Returns:
            Diagnostics for the beatmap model
        """
        options = args[0] if args and isinstance(args[0], DiagnoseBeatmapOptions) else DiagnoseBeatmapOptions(*args, **kwargs)
        return self._api.diagnose_beatmap(DiagnoseBeatmapRequest(**to_kwargs(options)))

    @overload
    def diagnose_osb(self, text: str) -> DiagnosticReport:
        """Diagnose .osb storyboard text for parse and authoring issues.

        Args:
            text: The text payload.

        Returns:
            Diagnostics for an `.osb` storyboard
        """
        ...

    @overload
    def diagnose_osb(self, options: TextOptions) -> DiagnosticReport:
        """Diagnose .osb storyboard text for parse and authoring issues.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            Diagnostics for an `.osb` storyboard
        """
        ...

    def diagnose_osb(self, *args: object, **kwargs: object) -> DiagnosticReport:
        """Diagnose .osb storyboard text for parse and authoring issues.

        Returns:
            Diagnostics for an `.osb` storyboard
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.diagnose_osb(TextRequest(**to_kwargs(options)))

    @overload
    def diagnose_osu(self, text: str) -> DiagnosticReport:
        """Diagnose .osu beatmap text for timing and structure issues.

        Args:
            text: The text payload.

        Returns:
            Diagnostics for an `.osu` beatmap
        """
        ...

    @overload
    def diagnose_osu(self, options: TextOptions) -> DiagnosticReport:
        """Diagnose .osu beatmap text for timing and structure issues.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            Diagnostics for an `.osu` beatmap
        """
        ...

    def diagnose_osu(self, *args: object, **kwargs: object) -> DiagnosticReport:
        """Diagnose .osu beatmap text for timing and structure issues.

        Returns:
            Diagnostics for an `.osu` beatmap
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.diagnose_osu(TextRequest(**to_kwargs(options)))

    @overload
    def diagnose_storyboard(self, storyboard: Storyboard) -> DiagnosticReport:
        """Diagnose a storyboard model for command, timing and overlap issues.

        Args:
            storyboard: The storyboard model.

        Returns:
            Diagnostics for the storyboard model
        """
        ...

    @overload
    def diagnose_storyboard(self, options: DiagnoseStoryboardOptions) -> DiagnosticReport:
        """Diagnose a storyboard model for command, timing and overlap issues.

        Args:
            options: A diagnostics request for the storyboard model.

        Returns:
            Diagnostics for the storyboard model
        """
        ...

    def diagnose_storyboard(self, *args: object, **kwargs: object) -> DiagnosticReport:
        """Diagnose a storyboard model for command, timing and overlap issues.

        Returns:
            Diagnostics for the storyboard model
        """
        options = args[0] if args and isinstance(args[0], DiagnoseStoryboardOptions) else DiagnoseStoryboardOptions(*args, **kwargs)
        return self._api.diagnose_storyboard(DiagnoseStoryboardRequest(**to_kwargs(options)))
