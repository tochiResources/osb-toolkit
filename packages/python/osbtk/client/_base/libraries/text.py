from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.text.text_api import TextAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.text.glyph_atlas import GlyphAtlas
from osbtk.models.image.image_options import ImageOptions
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.text.text_align import TextAlign
from osbtk.models.text.text_direction import TextDirection
from osbtk.models.text.text_font import TextFont
from osbtk.models.text.text_image import TextImage
from osbtk.models.text.text_justify import TextJustify
from osbtk.models.text.text_kern_run import TextKernRun
from osbtk.models.api.text.text_layout_request import TextLayoutRequest
from osbtk.models.api.text.text_layout_result import TextLayoutResult
from osbtk.models.api.text.text_measure_request import TextMeasureRequest
from osbtk.models.text.text_metrics import TextMetrics
from osbtk.models.text.text_options import TextOptions
from osbtk.models.api.text.text_render_request import TextRenderRequest
from osbtk.models.text.text_style import TextStyle
from osbtk.models.api.text.text_style_create_request import TextStyleCreateRequest
from osbtk.models.text.text_style_run import TextStyleRun
from osbtk.models.text.text_unit import TextUnit
from osbtk.models.api.text.text_units_request import TextUnitsRequest
from osbtk.models.api.text.text_units_result import TextUnitsResult
from osbtk.client.options import TextLayoutOptions, TextMeasureOptions, TextRenderOptions, TextStyleCreateOptions, TextUnitsOptions, to_kwargs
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
    def create_style(cls) -> TextStyle:
        """Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.

        Returns:
            The text style
        """
        ...

    @overload
    @classmethod
    def create_style(cls, size: Optional[float]) -> TextStyle:
        """Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.

        Args:
            size: The font size in pixels (the em height).

        Returns:
            The text style
        """
        ...

    @overload
    @classmethod
    def create_style(cls, size: Optional[float], color: Optional[Color4]) -> TextStyle:
        """Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.

        Args:
            size: The font size in pixels (the em height).
            color: The fill color.

        Returns:
            The text style
        """
        ...

    @overload
    @classmethod
    def create_style(cls, size: Optional[float], color: Optional[Color4], font: Optional[TextFont]) -> TextStyle:
        """Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.

        Args:
            size: The font size in pixels (the em height).
            color: The fill color.
            font: The font.

        Returns:
            The text style
        """
        ...

    @overload
    @classmethod
    def create_style(cls, size: Optional[float], color: Optional[Color4], font: Optional[TextFont], *, align: Optional[TextAlign] = None, boxHeight: Optional[float] = None, boxWidth: Optional[float] = None, direction: Optional[TextDirection] = None, effects: Optional[ImageOptions] = None, justify: Optional[TextJustify] = None, kerning: Optional[List[TextKernRun]] = None, letterSpacing: Optional[float] = None, lineHeight: Optional[float] = None, maxWidth: Optional[float] = None, padding: Optional[int] = None, runs: Optional[List[TextStyleRun]] = None, wordSpacing: Optional[float] = None) -> TextStyle:
        """Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.

        Args:
            size: The font size in pixels (the em height).
            color: The fill color.
            font: The font.

        Returns:
            The text style
        """
        ...

    @overload
    @classmethod
    def create_style(cls, options: TextStyleCreateOptions) -> TextStyle:
        """Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.

        Args:
            options: A request to create a text style with defaults filled in.

        Returns:
            The text style
        """
        ...

    @classmethod
    def create_style(cls, *args: object, **kwargs: object) -> TextStyle:
        """Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.

        Returns:
            The text style
        """
        options = args[0] if args and isinstance(args[0], TextStyleCreateOptions) else TextStyleCreateOptions(*args, **kwargs)
        return TextAPI(cls._configuration()).create_style(TextStyleCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def layout(cls, text: str, atlas: GlyphAtlas) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Args:
            text: The text.
            atlas: The glyph atlas.

        Returns:
            The laid-out glyphs
        """
        ...

    @overload
    @classmethod
    def layout(cls, text: str, atlas: GlyphAtlas, *, layoutOptions: Optional[TextOptions] = None) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Args:
            text: The text.
            atlas: The glyph atlas.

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
    def measure(cls, text: str) -> TextMetrics:
        """Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.

        Args:
            text: The text.

        Returns:
            The measured layout
        """
        ...

    @overload
    @classmethod
    def measure(cls, text: str, style: Optional[TextStyle]) -> TextMetrics:
        """Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.

        Args:
            text: The text.
            style: The style.

        Returns:
            The measured layout
        """
        ...

    @overload
    @classmethod
    def measure(cls, options: TextMeasureOptions) -> TextMetrics:
        """Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.

        Args:
            options: A request to measure a text without rendering it.

        Returns:
            The measured layout
        """
        ...

    @classmethod
    def measure(cls, *args: object, **kwargs: object) -> TextMetrics:
        """Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.

        Returns:
            The measured layout
        """
        options = args[0] if args and isinstance(args[0], TextMeasureOptions) else TextMeasureOptions(*args, **kwargs)
        return TextAPI(cls._configuration()).measure(TextMeasureRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def plane(cls, text: str, atlas: GlyphAtlas) -> Node3d:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Args:
            text: The text.
            atlas: The glyph atlas.

        Returns:
            A text node ready for a scene
        """
        ...

    @overload
    @classmethod
    def plane(cls, text: str, atlas: GlyphAtlas, *, layoutOptions: Optional[TextOptions] = None) -> Node3d:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Args:
            text: The text.
            atlas: The glyph atlas.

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

    @overload
    @classmethod
    def render(cls, text: str, output: str) -> TextImage:
        """Render a whole text into one image with a font, style and image effects.

        Args:
            text: The text.
            output: The output image path (its extension selects the format).

        Returns:
            The rendered image and its layout
        """
        ...

    @overload
    @classmethod
    def render(cls, text: str, output: str, style: Optional[TextStyle]) -> TextImage:
        """Render a whole text into one image with a font, style and image effects.

        Args:
            text: The text.
            output: The output image path (its extension selects the format).
            style: The style.

        Returns:
            The rendered image and its layout
        """
        ...

    @overload
    @classmethod
    def render(cls, options: TextRenderOptions) -> TextImage:
        """Render a whole text into one image with a font, style and image effects.

        Args:
            options: A request to render a whole text into one image.

        Returns:
            The rendered image and its layout
        """
        ...

    @classmethod
    def render(cls, *args: object, **kwargs: object) -> TextImage:
        """Render a whole text into one image with a font, style and image effects.

        Returns:
            The rendered image and its layout
        """
        options = args[0] if args and isinstance(args[0], TextRenderOptions) else TextRenderOptions(*args, **kwargs)
        return TextAPI(cls._configuration()).render(TextRenderRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def render_units(cls, text: str, directory: str) -> TextUnitsResult:
        """Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.

        Args:
            text: The text.
            directory: The output folder for the unit images.

        Returns:
            The rendered units and the layout
        """
        ...

    @overload
    @classmethod
    def render_units(cls, text: str, directory: str, unit: Optional[TextUnit]) -> TextUnitsResult:
        """Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.

        Args:
            text: The text.
            directory: The output folder for the unit images.
            unit: How the text is split.

        Returns:
            The rendered units and the layout
        """
        ...

    @overload
    @classmethod
    def render_units(cls, text: str, directory: str, unit: Optional[TextUnit], style: Optional[TextStyle]) -> TextUnitsResult:
        """Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.

        Args:
            text: The text.
            directory: The output folder for the unit images.
            unit: How the text is split.
            style: The style.

        Returns:
            The rendered units and the layout
        """
        ...

    @overload
    @classmethod
    def render_units(cls, text: str, directory: str, unit: Optional[TextUnit], style: Optional[TextStyle], *, cache: Optional[bool] = None, cleanup: Optional[bool] = None, prefix: Optional[str] = None) -> TextUnitsResult:
        """Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.

        Args:
            text: The text.
            directory: The output folder for the unit images.
            unit: How the text is split.
            style: The style.

        Returns:
            The rendered units and the layout
        """
        ...

    @overload
    @classmethod
    def render_units(cls, options: TextUnitsOptions) -> TextUnitsResult:
        """Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.

        Args:
            options: A request to render each unit of a text into its own cached image.

        Returns:
            The rendered units and the layout
        """
        ...

    @classmethod
    def render_units(cls, *args: object, **kwargs: object) -> TextUnitsResult:
        """Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.

        Returns:
            The rendered units and the layout
        """
        options = args[0] if args and isinstance(args[0], TextUnitsOptions) else TextUnitsOptions(*args, **kwargs)
        return TextAPI(cls._configuration()).render_units(TextUnitsRequest(**to_kwargs(options)))
