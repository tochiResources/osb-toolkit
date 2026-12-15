from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.parsing_api import ParsingAPI
from ....models.beatmap import Beatmap
from ....models.export_osu_request import ExportOsuRequest
from ....models.export_osu_result import ExportOsuResult
from ....models.osz_export_request import OszExportRequest
from ....models.osz_import_request import OszImportRequest
from ....models.osz_manifest import OszManifest
from ....models.parse_osb_result import ParseOsbResult
from ....models.path_request import PathRequest
from ....models.point_list_result import PointListResult
from ....models.simplify_request import SimplifyRequest
from ....models.text_request import TextRequest
from ....models.vector2 import Vector2
from ....client_support import Disposable
from ...options import ExportOsuOptions, OszExportOptions, OszImportOptions, PathOptions, SimplifyOptions, TextOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Parsing(Disposable, ABC):
    """The osb_client `Parsing` abstract base client."""

    def __init__(self, api: ParsingAPI) -> None:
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

    def __enter__(self) -> "Parsing":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def export_osu(self, beatmap: Beatmap) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Args:
            beatmap: The beatmap to serialize.

        Returns:
            The serialized .osu text
        """
        ...

    @overload
    def export_osu(self, options: ExportOsuOptions) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Args:
            options: A request to export a beatmap as `.osu` text.

        Returns:
            The serialized .osu text
        """
        ...

    def export_osu(self, *args: object, **kwargs: object) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Returns:
            The serialized .osu text
        """
        options = args[0] if args and isinstance(args[0], ExportOsuOptions) else ExportOsuOptions(*args, **kwargs)
        return self._api.export_osu(ExportOsuRequest(**to_kwargs(options)))

    @overload
    def export_osz(self, files: List[str], output: str) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Args:
            files: The files to pack (they are stored under their base names).
            output: The output `.osz` path.

        Returns:
            The written archive manifest
        """
        ...

    @overload
    def export_osz(self, options: OszExportOptions) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Args:
            options: An `.osz` export request.

        Returns:
            The written archive manifest
        """
        ...

    def export_osz(self, *args: object, **kwargs: object) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Returns:
            The written archive manifest
        """
        options = args[0] if args and isinstance(args[0], OszExportOptions) else OszExportOptions(*args, **kwargs)
        return self._api.export_osz(OszExportRequest(**to_kwargs(options)))

    @overload
    def import_osz(self, outputDir: str, path: str) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Args:
            outputDir: The directory to extract into.
            path: The `.osz` path.

        Returns:
            The extracted archive manifest
        """
        ...

    @overload
    def import_osz(self, options: OszImportOptions) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Args:
            options: An `.osz` import request.

        Returns:
            The extracted archive manifest
        """
        ...

    def import_osz(self, *args: object, **kwargs: object) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Returns:
            The extracted archive manifest
        """
        options = args[0] if args and isinstance(args[0], OszImportOptions) else OszImportOptions(*args, **kwargs)
        return self._api.import_osz(OszImportRequest(**to_kwargs(options)))

    @overload
    def parse_osb(self, text: str) -> ParseOsbResult:
        """Parse .osb storyboard text into a sprite-count summary.

        Args:
            text: The text payload.

        Returns:
            The storyboard summary
        """
        ...

    @overload
    def parse_osb(self, options: TextOptions) -> ParseOsbResult:
        """Parse .osb storyboard text into a sprite-count summary.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The storyboard summary
        """
        ...

    def parse_osb(self, *args: object, **kwargs: object) -> ParseOsbResult:
        """Parse .osb storyboard text into a sprite-count summary.

        Returns:
            The storyboard summary
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.parse_osb(TextRequest(**to_kwargs(options)))

    @overload
    def parse_osu(self, text: str) -> Beatmap:
        """Parse .osu beatmap text into the typed beatmap model.

        Args:
            text: The text payload.

        Returns:
            The parsed beatmap
        """
        ...

    @overload
    def parse_osu(self, options: TextOptions) -> Beatmap:
        """Parse .osu beatmap text into the typed beatmap model.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The parsed beatmap
        """
        ...

    def parse_osu(self, *args: object, **kwargs: object) -> Beatmap:
        """Parse .osu beatmap text into the typed beatmap model.

        Returns:
            The parsed beatmap
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.parse_osu(TextRequest(**to_kwargs(options)))

    @overload
    def parse_osu_file(self, path: str) -> Beatmap:
        """Parse a .osu beatmap file into the typed beatmap model.

        Args:
            path: The input file path.

        Returns:
            The parsed beatmap
        """
        ...

    @overload
    def parse_osu_file(self, options: PathOptions) -> Beatmap:
        """Parse a .osu beatmap file into the typed beatmap model.

        Args:
            options: A request carrying a single file path.

        Returns:
            The parsed beatmap
        """
        ...

    def parse_osu_file(self, *args: object, **kwargs: object) -> Beatmap:
        """Parse a .osu beatmap file into the typed beatmap model.

        Returns:
            The parsed beatmap
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.parse_osu_file(PathRequest(**to_kwargs(options)))

    @overload
    def simplify(self, points: List[Vector2], tolerance: float) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Args:
            points: The polyline to simplify.
            tolerance: The maximum deviation to allow.

        Returns:
            The simplified polyline
        """
        ...

    @overload
    def simplify(self, options: SimplifyOptions) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Args:
            options: A Douglas-Peucker simplification request.

        Returns:
            The simplified polyline
        """
        ...

    def simplify(self, *args: object, **kwargs: object) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Returns:
            The simplified polyline
        """
        options = args[0] if args and isinstance(args[0], SimplifyOptions) else SimplifyOptions(*args, **kwargs)
        return self._api.simplify(SimplifyRequest(**to_kwargs(options)))
