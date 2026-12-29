from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboarding.parsing_api import ParsingAPI
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.parsing.obj_parse_options import ObjParseOptions
from osbtk.models.api.parsing.parse_bytes_request import ParseBytesRequest
from osbtk.models.api.parsing.parse_obj_request import ParseObjRequest
from osbtk.models.api.parsing.parse_osb_result import ParseOsbResult
from osbtk.models.api.parsing.parse_storyboard_request import ParseStoryboardRequest
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.api.text.text_request import TextRequest
from osbtk.client.options import ParseBytesOptions, ParseObjOptions, ParseStoryboardOptions, TextRequestOptions, to_kwargs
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
    def parse_gltf(cls, bytes: List[int], *, parseOptions: Optional[ObjParseOptions] = None) -> Node3d:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Args:
            bytes: The file bytes.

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
    def parse_obj(cls, text: str, *, parseOptions: Optional[ObjParseOptions] = None) -> Node3d:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Args:
            text: The OBJ text.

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
    def parse_stl(cls, bytes: List[int], *, parseOptions: Optional[ObjParseOptions] = None) -> Node3d:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Args:
            bytes: The file bytes.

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
    def parse_storyboard(cls, text: str) -> Storyboard:
        """Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.

        Args:
            text: The `.osb` or `.osu [Events]` text payload.

        Returns:
            The parsed storyboard
        """
        ...

    @overload
    @classmethod
    def parse_storyboard(cls, text: str, *, detectLoops: Optional[bool] = None) -> Storyboard:
        """Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.

        Args:
            text: The `.osb` or `.osu [Events]` text payload.

        Returns:
            The parsed storyboard
        """
        ...

    @overload
    @classmethod
    def parse_storyboard(cls, options: ParseStoryboardOptions) -> Storyboard:
        """Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.

        Args:
            options: A request parsing storyboard text into the storyboard model.

        Returns:
            The parsed storyboard
        """
        ...

    @classmethod
    def parse_storyboard(cls, *args: object, **kwargs: object) -> Storyboard:
        """Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.

        Returns:
            The parsed storyboard
        """
        options = args[0] if args and isinstance(args[0], ParseStoryboardOptions) else ParseStoryboardOptions(*args, **kwargs)
        return ParsingAPI(cls._configuration()).parse_storyboard(ParseStoryboardRequest(**to_kwargs(options)))
