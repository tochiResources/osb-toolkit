from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.text.text_api import TextAPI
from osbtk.models.text.glyph_atlas import GlyphAtlas
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.api.text.text_layout_request import TextLayoutRequest
from osbtk.models.api.text.text_layout_result import TextLayoutResult
from osbtk.models.text.text_options import TextOptions
from osbtk.client.options import TextLayoutOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Text(ABC):
    """The stateless osb_client `Text` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Text` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> TextAPI:
        """Returns the generated `Text` API bound to the stateless native bridge."""
        return TextAPI(cls._configuration())

    @overload
    @classmethod
    def layout(cls, atlas: GlyphAtlas, text: str) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Args:
            atlas: The glyph atlas.
            text: The text.

        Returns:
            The laid-out glyphs
        """
        ...

    @overload
    @classmethod
    def layout(cls, atlas: GlyphAtlas, text: str, layoutOptions: Optional[TextOptions]) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Args:
            atlas: The glyph atlas.
            text: The text.
            layoutOptions: The layout options.

        Returns:
            The laid-out glyphs
        """
        ...

    @overload
    @classmethod
    def layout(cls, options: TextLayoutOptions) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Args:
            options: A text layout/plane request.

        Returns:
            The laid-out glyphs
        """
        ...

    @classmethod
    def layout(cls, *args: object, **kwargs: object) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Returns:
            The laid-out glyphs
        """
        options = args[0] if args and isinstance(args[0], TextLayoutOptions) else TextLayoutOptions(*args, **kwargs)
        return TextAPI(cls._configuration()).layout(TextLayoutRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def plane(cls, atlas: GlyphAtlas, text: str) -> Node3d:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Args:
            atlas: The glyph atlas.
            text: The text.

        Returns:
            A text node ready for a scene
        """
        ...

    @overload
    @classmethod
    def plane(cls, atlas: GlyphAtlas, text: str, layoutOptions: Optional[TextOptions]) -> Node3d:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Args:
            atlas: The glyph atlas.
            text: The text.
            layoutOptions: The layout options.

        Returns:
            A text node ready for a scene
        """
        ...

    @overload
    @classmethod
    def plane(cls, options: TextLayoutOptions) -> Node3d:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Args:
            options: A text layout/plane request.

        Returns:
            A text node ready for a scene
        """
        ...

    @classmethod
    def plane(cls, *args: object, **kwargs: object) -> Node3d:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Returns:
            A text node ready for a scene
        """
        options = args[0] if args and isinstance(args[0], TextLayoutOptions) else TextLayoutOptions(*args, **kwargs)
        return TextAPI(cls._configuration()).plane(TextLayoutRequest(**to_kwargs(options)))
