from __future__ import annotations

from ...api.parsing_api import ParsingAPI
from ...models.beatmap import Beatmap
from ...models.export_osu_request import ExportOsuRequest
from ...models.export_osu_result import ExportOsuResult
from ...models.osz_export_request import OszExportRequest
from ...models.osz_import_request import OszImportRequest
from ...models.osz_manifest import OszManifest
from ...models.parse_osb_result import ParseOsbResult
from ...models.path_request import PathRequest
from ...models.point_list_result import PointListResult
from ...models.simplify_request import SimplifyRequest
from ...models.text_request import TextRequest
from ...models.vector2 import Vector2
from ..options import ExportOsuOptions, OszExportOptions, OszImportOptions, PathOptions, SimplifyOptions, TextOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Parsing:
    """The clean `Parsing` client."""

    def __init__(self, api: ParsingAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Parsing)

    @overload
    def export_osu(self, beatmap: Beatmap) -> ExportOsuResult:
        """A request to export a beatmap as `.osu` text.

        Args:
            beatmap: The beatmap to serialize.

        Returns:
            The serialized .osu text
        """
        ...

    @overload
    def export_osu(self, options: ExportOsuOptions) -> ExportOsuResult:
        """A request to export a beatmap as `.osu` text.

        Args:
            options: A request to export a beatmap as `.osu` text.

        Returns:
            The serialized .osu text
        """
        ...

    def export_osu(self, *args: object, **kwargs: object) -> ExportOsuResult:
        """A request to export a beatmap as `.osu` text.

        Returns:
            The serialized .osu text
        """
        options = args[0] if args and isinstance(args[0], ExportOsuOptions) else ExportOsuOptions(*args, **kwargs)
        return self._api.export_osu(ExportOsuRequest(**to_kwargs(options)))

    @overload
    def export_osz(self, files: List[str], output: str) -> OszManifest:
        """An `.osz` export request.

        Args:
            files: The files to pack (they are stored under their base names).
            output: The output `.osz` path.

        Returns:
            The written archive manifest
        """
        ...

    @overload
    def export_osz(self, options: OszExportOptions) -> OszManifest:
        """An `.osz` export request.

        Args:
            options: An `.osz` export request.

        Returns:
            The written archive manifest
        """
        ...

    def export_osz(self, *args: object, **kwargs: object) -> OszManifest:
        """An `.osz` export request.

        Returns:
            The written archive manifest
        """
        options = args[0] if args and isinstance(args[0], OszExportOptions) else OszExportOptions(*args, **kwargs)
        return self._api.export_osz(OszExportRequest(**to_kwargs(options)))

    @overload
    def import_osz(self, outputDir: str, path: str) -> OszManifest:
        """An `.osz` import request.

        Args:
            outputDir: The directory to extract into.
            path: The `.osz` path.

        Returns:
            The extracted archive manifest
        """
        ...

    @overload
    def import_osz(self, options: OszImportOptions) -> OszManifest:
        """An `.osz` import request.

        Args:
            options: An `.osz` import request.

        Returns:
            The extracted archive manifest
        """
        ...

    def import_osz(self, *args: object, **kwargs: object) -> OszManifest:
        """An `.osz` import request.

        Returns:
            The extracted archive manifest
        """
        options = args[0] if args and isinstance(args[0], OszImportOptions) else OszImportOptions(*args, **kwargs)
        return self._api.import_osz(OszImportRequest(**to_kwargs(options)))

    @overload
    def parse_osb(self, text: str) -> ParseOsbResult:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Args:
            text: The text payload.

        Returns:
            The storyboard summary
        """
        ...

    @overload
    def parse_osb(self, options: TextOptions) -> ParseOsbResult:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The storyboard summary
        """
        ...

    def parse_osb(self, *args: object, **kwargs: object) -> ParseOsbResult:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The storyboard summary
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.parse_osb(TextRequest(**to_kwargs(options)))

    @overload
    def parse_osu(self, text: str) -> Beatmap:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Args:
            text: The text payload.

        Returns:
            The parsed beatmap
        """
        ...

    @overload
    def parse_osu(self, options: TextOptions) -> Beatmap:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The parsed beatmap
        """
        ...

    def parse_osu(self, *args: object, **kwargs: object) -> Beatmap:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The parsed beatmap
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.parse_osu(TextRequest(**to_kwargs(options)))

    @overload
    def parse_osu_file(self, path: str) -> Beatmap:
        """A request carrying a single file path.

        Args:
            path: The input file path.

        Returns:
            The parsed beatmap
        """
        ...

    @overload
    def parse_osu_file(self, options: PathOptions) -> Beatmap:
        """A request carrying a single file path.

        Args:
            options: A request carrying a single file path.

        Returns:
            The parsed beatmap
        """
        ...

    def parse_osu_file(self, *args: object, **kwargs: object) -> Beatmap:
        """A request carrying a single file path.

        Returns:
            The parsed beatmap
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.parse_osu_file(PathRequest(**to_kwargs(options)))

    @overload
    def simplify(self, points: List[Vector2], tolerance: float) -> PointListResult:
        """A Douglas-Peucker simplification request.

        Args:
            points: The polyline to simplify.
            tolerance: The maximum deviation to allow.

        Returns:
            The simplified polyline
        """
        ...

    @overload
    def simplify(self, options: SimplifyOptions) -> PointListResult:
        """A Douglas-Peucker simplification request.

        Args:
            options: A Douglas-Peucker simplification request.

        Returns:
            The simplified polyline
        """
        ...

    def simplify(self, *args: object, **kwargs: object) -> PointListResult:
        """A Douglas-Peucker simplification request.

        Returns:
            The simplified polyline
        """
        options = args[0] if args and isinstance(args[0], SimplifyOptions) else SimplifyOptions(*args, **kwargs)
        return self._api.simplify(SimplifyRequest(**to_kwargs(options)))
