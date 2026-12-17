from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.parsing.parsing_api import ParsingAPI
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.api.parsing.export_osu_request import ExportOsuRequest
from osbtk.models.api.parsing.export_osu_result import ExportOsuResult
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.parsing.obj_parse_options import ObjParseOptions
from osbtk.models.api.parsing.osz_export_request import OszExportRequest
from osbtk.models.api.parsing.osz_import_request import OszImportRequest
from osbtk.models.beatmap.osz_manifest import OszManifest
from osbtk.models.api.parsing.parse_bytes_request import ParseBytesRequest
from osbtk.models.api.parsing.parse_obj_request import ParseObjRequest
from osbtk.models.api.parsing.parse_osb_result import ParseOsbResult
from osbtk.models.api.curve.path_request import PathRequest
from osbtk.models.api.curve.point_list_result import PointListResult
from osbtk.models.api.curve.simplify_request import SimplifyRequest
from osbtk.models.api.text.text_request import TextRequest
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import ExportOsuOptions, OszExportOptions, OszImportOptions, ParseBytesOptions, ParseObjOptions, PathOptions, SimplifyOptions, TextRequestOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Parsing(ABC):
    """The stateless osb_client `Parsing` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Parsing` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ParsingAPI:
        """Returns the generated `Parsing` API bound to the stateless native bridge."""
        return ParsingAPI(cls._configuration())

    @overload
    @classmethod
    def export_osu(cls, beatmap: Beatmap) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Args:
            beatmap: The beatmap to serialize.

        Returns:
            The serialized .osu text
        """
        ...

    @overload
    @classmethod
    def export_osu(cls, options: ExportOsuOptions) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Args:
            options: A request to export a beatmap as `.osu` text.

        Returns:
            The serialized .osu text
        """
        ...

    @classmethod
    def export_osu(cls, *args: object, **kwargs: object) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Returns:
            The serialized .osu text
        """
        options = args[0] if args and isinstance(args[0], ExportOsuOptions) else ExportOsuOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).export_osu(ExportOsuRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def export_osz(cls, files: List[str], output: str) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Args:
            files: The files to pack (they are stored under their base names).
            output: The output `.osz` path.

        Returns:
            The written archive manifest
        """
        ...

    @overload
    @classmethod
    def export_osz(cls, options: OszExportOptions) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Args:
            options: An `.osz` export request.

        Returns:
            The written archive manifest
        """
        ...

    @classmethod
    def export_osz(cls, *args: object, **kwargs: object) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Returns:
            The written archive manifest
        """
        options = args[0] if args and isinstance(args[0], OszExportOptions) else OszExportOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).export_osz(OszExportRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def import_osz(cls, outputDir: str, path: str) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Args:
            outputDir: The directory to extract into.
            path: The `.osz` path.

        Returns:
            The extracted archive manifest
        """
        ...

    @overload
    @classmethod
    def import_osz(cls, options: OszImportOptions) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Args:
            options: An `.osz` import request.

        Returns:
            The extracted archive manifest
        """
        ...

    @classmethod
    def import_osz(cls, *args: object, **kwargs: object) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Returns:
            The extracted archive manifest
        """
        options = args[0] if args and isinstance(args[0], OszImportOptions) else OszImportOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).import_osz(OszImportRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_gltf(cls, bytes: List[int]) -> Node3d:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Args:
            bytes: The file bytes.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    @classmethod
    def parse_gltf(cls, bytes: List[int], parseOptions: Optional[ObjParseOptions]) -> Node3d:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Args:
            bytes: The file bytes.
            parseOptions: Parsing/material options.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    @classmethod
    def parse_gltf(cls, options: ParseBytesOptions) -> Node3d:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Args:
            options: A binary STL/GLB parsing request.

        Returns:
            The parsed mesh node
        """
        ...

    @classmethod
    def parse_gltf(cls, *args: object, **kwargs: object) -> Node3d:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Returns:
            The parsed mesh node
        """
        options = args[0] if args and isinstance(args[0], ParseBytesOptions) else ParseBytesOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).parse_gltf(ParseBytesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_obj(cls, text: str) -> Node3d:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Args:
            text: The OBJ text.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    @classmethod
    def parse_obj(cls, text: str, parseOptions: Optional[ObjParseOptions]) -> Node3d:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Args:
            text: The OBJ text.
            parseOptions: Parsing/material options.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    @classmethod
    def parse_obj(cls, options: ParseObjOptions) -> Node3d:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Args:
            options: A text-based OBJ parsing request.

        Returns:
            The parsed mesh node
        """
        ...

    @classmethod
    def parse_obj(cls, *args: object, **kwargs: object) -> Node3d:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Returns:
            The parsed mesh node
        """
        options = args[0] if args and isinstance(args[0], ParseObjOptions) else ParseObjOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).parse_obj(ParseObjRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_osb(cls, text: str) -> ParseOsbResult:
        """Parse .osb storyboard text into a sprite-count summary.

        Args:
            text: The text payload.

        Returns:
            The storyboard summary
        """
        ...

    @overload
    @classmethod
    def parse_osb(cls, options: TextRequestOptions) -> ParseOsbResult:
        """Parse .osb storyboard text into a sprite-count summary.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The storyboard summary
        """
        ...

    @classmethod
    def parse_osb(cls, *args: object, **kwargs: object) -> ParseOsbResult:
        """Parse .osb storyboard text into a sprite-count summary.

        Returns:
            The storyboard summary
        """
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).parse_osb(TextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_osu(cls, text: str) -> Beatmap:
        """Parse .osu beatmap text into the typed beatmap model.

        Args:
            text: The text payload.

        Returns:
            The parsed beatmap
        """
        ...

    @overload
    @classmethod
    def parse_osu(cls, options: TextRequestOptions) -> Beatmap:
        """Parse .osu beatmap text into the typed beatmap model.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The parsed beatmap
        """
        ...

    @classmethod
    def parse_osu(cls, *args: object, **kwargs: object) -> Beatmap:
        """Parse .osu beatmap text into the typed beatmap model.

        Returns:
            The parsed beatmap
        """
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).parse_osu(TextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_osu_file(cls, path: str) -> Beatmap:
        """Parse a .osu beatmap file into the typed beatmap model.

        Args:
            path: The input file path.

        Returns:
            The parsed beatmap
        """
        ...

    @overload
    @classmethod
    def parse_osu_file(cls, options: PathOptions) -> Beatmap:
        """Parse a .osu beatmap file into the typed beatmap model.

        Args:
            options: A request carrying a single file path.

        Returns:
            The parsed beatmap
        """
        ...

    @classmethod
    def parse_osu_file(cls, *args: object, **kwargs: object) -> Beatmap:
        """Parse a .osu beatmap file into the typed beatmap model.

        Returns:
            The parsed beatmap
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).parse_osu_file(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_stl(cls, bytes: List[int]) -> Node3d:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Args:
            bytes: The file bytes.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    @classmethod
    def parse_stl(cls, bytes: List[int], parseOptions: Optional[ObjParseOptions]) -> Node3d:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Args:
            bytes: The file bytes.
            parseOptions: Parsing/material options.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    @classmethod
    def parse_stl(cls, options: ParseBytesOptions) -> Node3d:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Args:
            options: A binary STL/GLB parsing request.

        Returns:
            The parsed mesh node
        """
        ...

    @classmethod
    def parse_stl(cls, *args: object, **kwargs: object) -> Node3d:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Returns:
            The parsed mesh node
        """
        options = args[0] if args and isinstance(args[0], ParseBytesOptions) else ParseBytesOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).parse_stl(ParseBytesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def simplify(cls, points: List[Vector2], tolerance: float) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Args:
            points: The polyline to simplify.
            tolerance: The maximum deviation to allow.

        Returns:
            The simplified polyline
        """
        ...

    @overload
    @classmethod
    def simplify(cls, options: SimplifyOptions) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Args:
            options: A Douglas-Peucker simplification request.

        Returns:
            The simplified polyline
        """
        ...

    @classmethod
    def simplify(cls, *args: object, **kwargs: object) -> PointListResult:
        """Simplify a polyline with Douglas-Peucker tolerance.

        Returns:
            The simplified polyline
        """
        options = args[0] if args and isinstance(args[0], SimplifyOptions) else SimplifyOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).simplify(SimplifyRequest(**to_kwargs(options)))
