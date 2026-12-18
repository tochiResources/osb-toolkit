from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.image.image_api import ImageAPI
from osbtk.models.api.image.image_adjust_request import ImageAdjustRequest
from osbtk.models.image.image_bevel import ImageBevel
from osbtk.models.api.image.image_bevel_create_request import ImageBevelCreateRequest
from osbtk.models.api.image.image_bevel_request import ImageBevelRequest
from osbtk.models.image.image_color import ImageColor
from osbtk.models.api.image.image_color_create_request import ImageColorCreateRequest
from osbtk.models.image.image_drop_shadow import ImageDropShadow
from osbtk.models.api.image.image_drop_shadow_create_request import ImageDropShadowCreateRequest
from osbtk.models.api.image.image_drop_shadow_request import ImageDropShadowRequest
from osbtk.models.api.image.image_filter_request import ImageFilterRequest
from osbtk.models.image.image_glow import ImageGlow
from osbtk.models.api.image.image_glow_create_request import ImageGlowCreateRequest
from osbtk.models.api.image.image_glow_request import ImageGlowRequest
from osbtk.models.image.image_gradient_map import ImageGradientMap
from osbtk.models.api.image.image_gradient_map_create_request import ImageGradientMapCreateRequest
from osbtk.models.api.image.image_gradient_map_request import ImageGradientMapRequest
from osbtk.models.image.image_info import ImageInfo
from osbtk.models.image.image_options import ImageOptions
from osbtk.models.image.image_outline import ImageOutline
from osbtk.models.api.image.image_outline_create_request import ImageOutlineCreateRequest
from osbtk.models.api.image.image_outline_request import ImageOutlineRequest
from osbtk.models.image.image_pattern import ImagePattern
from osbtk.models.api.image.image_pattern_create_request import ImagePatternCreateRequest
from osbtk.models.image.image_pattern_kind import ImagePatternKind
from osbtk.models.api.image.image_pattern_request import ImagePatternRequest
from osbtk.models.api.image.image_process_request import ImageProcessRequest
from osbtk.models.api.image.image_resize_request import ImageResizeRequest
from osbtk.models.api.curve.path_request import PathRequest
from osbtk.client.options import ImageAdjustOptions, ImageBevelCreateOptions, ImageBevelOptions, ImageColorCreateOptions, ImageDropShadowCreateOptions, ImageDropShadowOptions, ImageFilterOptions, ImageGlowCreateOptions, ImageGlowOptions, ImageGradientMapCreateOptions, ImageGradientMapOptions, ImageOutlineCreateOptions, ImageOutlineOptions, ImagePatternCreateOptions, ImagePatternOptions, ImageProcessOptions, ImageResizeOptions, PathOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Image(ABC):
    """The stateless osb_client `Image` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Image` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ImageAPI:
        """Returns the generated `Image` API bound to the stateless native bridge."""
        return ImageAPI(cls._configuration())

    @overload
    @classmethod
    def bevel(cls, path: str, output: str, strength: int, highlight: ImageColor, shadow: ImageColor) -> ImageInfo:
        """Bevel an image's alpha edges and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            strength: The bevel strength in `0..=255`.
            highlight: The highlight colour (lit from the top-left).
            shadow: The shadow colour (away from the light).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def bevel(cls, options: ImageBevelOptions) -> ImageInfo:
        """Bevel an image's alpha edges and write the result.

        Args:
            options: A request to bevel an image's alpha edges.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def bevel(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Bevel an image's alpha edges and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageBevelOptions) else ImageBevelOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).bevel(ImageBevelRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def blur(cls, path: str, output: str, amount: float) -> ImageInfo:
        """Gaussian-blur an image by a sigma and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            amount: The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def blur(cls, options: ImageAdjustOptions) -> ImageInfo:
        """Gaussian-blur an image by a sigma and write the result.

        Args:
            options: A request to apply one scalar adjustment to an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def blur(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Gaussian-blur an image by a sigma and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageAdjustOptions) else ImageAdjustOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).blur(ImageAdjustRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def brightness(cls, path: str, output: str, amount: float) -> ImageInfo:
        """Change an image's brightness (`-1..=1`) and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            amount: The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def brightness(cls, options: ImageAdjustOptions) -> ImageInfo:
        """Change an image's brightness (`-1..=1`) and write the result.

        Args:
            options: A request to apply one scalar adjustment to an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def brightness(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Change an image's brightness (`-1..=1`) and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageAdjustOptions) else ImageAdjustOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).brightness(ImageAdjustRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def contrast(cls, path: str, output: str, amount: float) -> ImageInfo:
        """Change an image's contrast (`-1..=1`) and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            amount: The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def contrast(cls, options: ImageAdjustOptions) -> ImageInfo:
        """Change an image's contrast (`-1..=1`) and write the result.

        Args:
            options: A request to apply one scalar adjustment to an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def contrast(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Change an image's contrast (`-1..=1`) and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageAdjustOptions) else ImageAdjustOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).contrast(ImageAdjustRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_bevel(cls, strength: int, highlight: ImageColor, shadow: ImageColor) -> ImageBevel:
        """Create a reusable bevel effect.

        Args:
            strength: The bevel strength in `0..=255`.
            highlight: The highlight colour (lit from the top-left).
            shadow: The shadow colour (away from the light).

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @overload
    @classmethod
    def create_bevel(cls, options: ImageBevelCreateOptions) -> ImageBevel:
        """Create a reusable bevel effect.

        Args:
            options: A request to create a bevel effect.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @classmethod
    def create_bevel(cls, *args: object, **kwargs: object) -> ImageBevel:
        """Create a reusable bevel effect.

        Returns:
            The effect value, reusable in image and text options
        """
        options = args[0] if args and isinstance(args[0], ImageBevelCreateOptions) else ImageBevelCreateOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).create_bevel(ImageBevelCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color(cls, r: int, g: int, b: int, a: int) -> ImageColor:
        """Create an 8-bit RGBA image color.

        Args:
            r: The red channel.
            g: The green channel.
            b: The blue channel.
            a: The alpha channel.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @overload
    @classmethod
    def create_color(cls, options: ImageColorCreateOptions) -> ImageColor:
        """Create an 8-bit RGBA image color.

        Args:
            options: A request to create an 8-bit RGBA image color.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @classmethod
    def create_color(cls, *args: object, **kwargs: object) -> ImageColor:
        """Create an 8-bit RGBA image color.

        Returns:
            The effect value, reusable in image and text options
        """
        options = args[0] if args and isinstance(args[0], ImageColorCreateOptions) else ImageColorCreateOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).create_color(ImageColorCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_drop_shadow(cls, offsetX: int, offsetY: int, blur: int, color: ImageColor) -> ImageDropShadow:
        """Create a reusable drop-shadow effect.

        Args:
            offsetX: The horizontal offset in pixels.
            offsetY: The vertical offset in pixels.
            blur: The Gaussian blur radius.
            color: The shadow colour.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @overload
    @classmethod
    def create_drop_shadow(cls, options: ImageDropShadowCreateOptions) -> ImageDropShadow:
        """Create a reusable drop-shadow effect.

        Args:
            options: A request to create a drop-shadow effect.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @classmethod
    def create_drop_shadow(cls, *args: object, **kwargs: object) -> ImageDropShadow:
        """Create a reusable drop-shadow effect.

        Returns:
            The effect value, reusable in image and text options
        """
        options = args[0] if args and isinstance(args[0], ImageDropShadowCreateOptions) else ImageDropShadowCreateOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).create_drop_shadow(ImageDropShadowCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_glow(cls, radius: int, color: ImageColor) -> ImageGlow:
        """Create a reusable glow effect.

        Args:
            radius: The Gaussian blur radius.
            color: The glow colour.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @overload
    @classmethod
    def create_glow(cls, options: ImageGlowCreateOptions) -> ImageGlow:
        """Create a reusable glow effect.

        Args:
            options: A request to create a glow effect.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @classmethod
    def create_glow(cls, *args: object, **kwargs: object) -> ImageGlow:
        """Create a reusable glow effect.

        Returns:
            The effect value, reusable in image and text options
        """
        options = args[0] if args and isinstance(args[0], ImageGlowCreateOptions) else ImageGlowCreateOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).create_glow(ImageGlowCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_gradient_map(cls, black: ImageColor, white: ImageColor) -> ImageGradientMap:
        """Create a reusable gradient-map effect.

        Args:
            black: The colour mapped to black.
            white: The colour mapped to white.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @overload
    @classmethod
    def create_gradient_map(cls, options: ImageGradientMapCreateOptions) -> ImageGradientMap:
        """Create a reusable gradient-map effect.

        Args:
            options: A request to create a gradient-map effect.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @classmethod
    def create_gradient_map(cls, *args: object, **kwargs: object) -> ImageGradientMap:
        """Create a reusable gradient-map effect.

        Returns:
            The effect value, reusable in image and text options
        """
        options = args[0] if args and isinstance(args[0], ImageGradientMapCreateOptions) else ImageGradientMapCreateOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).create_gradient_map(ImageGradientMapCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_outline(cls, width: int, color: ImageColor) -> ImageOutline:
        """Create a reusable outline effect.

        Args:
            width: The outline width in pixels.
            color: The outline colour.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @overload
    @classmethod
    def create_outline(cls, options: ImageOutlineCreateOptions) -> ImageOutline:
        """Create a reusable outline effect.

        Args:
            options: A request to create an outline effect.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @classmethod
    def create_outline(cls, *args: object, **kwargs: object) -> ImageOutline:
        """Create a reusable outline effect.

        Returns:
            The effect value, reusable in image and text options
        """
        options = args[0] if args and isinstance(args[0], ImageOutlineCreateOptions) else ImageOutlineCreateOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).create_outline(ImageOutlineCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_pattern(cls, kind: ImagePatternKind, size: int, color: ImageColor, opacity: float) -> ImagePattern:
        """Create a reusable pattern effect.

        Args:
            kind: The pattern kind.
            size: The cell size in pixels.
            color: The pattern colour.
            opacity: The pattern opacity in `0.0..=1.0`.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @overload
    @classmethod
    def create_pattern(cls, options: ImagePatternCreateOptions) -> ImagePattern:
        """Create a reusable pattern effect.

        Args:
            options: A request to create a pattern effect.

        Returns:
            The effect value, reusable in image and text options
        """
        ...

    @classmethod
    def create_pattern(cls, *args: object, **kwargs: object) -> ImagePattern:
        """Create a reusable pattern effect.

        Returns:
            The effect value, reusable in image and text options
        """
        options = args[0] if args and isinstance(args[0], ImagePatternCreateOptions) else ImagePatternCreateOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).create_pattern(ImagePatternCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def drop_shadow(cls, path: str, output: str, offsetX: int, offsetY: int, blur: int, color: ImageColor) -> ImageInfo:
        """Draw a drop shadow behind an image and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            offsetX: The horizontal offset in pixels.
            offsetY: The vertical offset in pixels.
            blur: The Gaussian blur radius.
            color: The shadow colour.

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def drop_shadow(cls, options: ImageDropShadowOptions) -> ImageInfo:
        """Draw a drop shadow behind an image and write the result.

        Args:
            options: A request to draw a drop shadow behind an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def drop_shadow(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Draw a drop shadow behind an image and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageDropShadowOptions) else ImageDropShadowOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).drop_shadow(ImageDropShadowRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def glow(cls, path: str, output: str, radius: int, color: ImageColor) -> ImageInfo:
        """Draw a glow behind an image and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            radius: The Gaussian blur radius.
            color: The glow colour.

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def glow(cls, options: ImageGlowOptions) -> ImageInfo:
        """Draw a glow behind an image and write the result.

        Args:
            options: A request to draw a glow behind an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def glow(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Draw a glow behind an image and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageGlowOptions) else ImageGlowOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).glow(ImageGlowRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def gradient_map(cls, path: str, output: str, black: ImageColor, white: ImageColor) -> ImageInfo:
        """Remap an image's luminance between two colors and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            black: The colour mapped to black.
            white: The colour mapped to white.

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def gradient_map(cls, options: ImageGradientMapOptions) -> ImageInfo:
        """Remap an image's luminance between two colors and write the result.

        Args:
            options: A request to remap an image's luminance between two colors.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def gradient_map(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Remap an image's luminance between two colors and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageGradientMapOptions) else ImageGradientMapOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).gradient_map(ImageGradientMapRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def grayscale(cls, path: str, output: str) -> ImageInfo:
        """Convert an image to grayscale and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def grayscale(cls, options: ImageFilterOptions) -> ImageInfo:
        """Convert an image to grayscale and write the result.

        Args:
            options: A request to apply a parameterless filter to an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def grayscale(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Convert an image to grayscale and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageFilterOptions) else ImageFilterOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).grayscale(ImageFilterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def info(cls, path: str) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Args:
            path: The input file path.

        Returns:
            The image's metadata
        """
        ...

    @overload
    @classmethod
    def info(cls, options: PathOptions) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Args:
            options: A request carrying a single file path.

        Returns:
            The image's metadata
        """
        ...

    @classmethod
    def info(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Returns:
            The image's metadata
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).info(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def invert(cls, path: str, output: str) -> ImageInfo:
        """Invert an image's colors and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def invert(cls, options: ImageFilterOptions) -> ImageInfo:
        """Invert an image's colors and write the result.

        Args:
            options: A request to apply a parameterless filter to an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def invert(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Invert an image's colors and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageFilterOptions) else ImageFilterOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).invert(ImageFilterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def outline(cls, path: str, output: str, width: int, color: ImageColor) -> ImageInfo:
        """Draw an outline behind an image and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            width: The outline width in pixels.
            color: The outline colour.

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def outline(cls, options: ImageOutlineOptions) -> ImageInfo:
        """Draw an outline behind an image and write the result.

        Args:
            options: A request to draw an outline behind an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def outline(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Draw an outline behind an image and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageOutlineOptions) else ImageOutlineOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).outline(ImageOutlineRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pattern(cls, path: str, output: str, kind: ImagePatternKind, size: int, color: ImageColor, opacity: float) -> ImageInfo:
        """Overlay a repeating pattern on an image and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            kind: The pattern kind.
            size: The cell size in pixels.
            color: The pattern colour.
            opacity: The pattern opacity in `0.0..=1.0`.

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def pattern(cls, options: ImagePatternOptions) -> ImageInfo:
        """Overlay a repeating pattern on an image and write the result.

        Args:
            options: A request to overlay a repeating pattern on an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def pattern(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Overlay a repeating pattern on an image and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImagePatternOptions) else ImagePatternOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).pattern(ImagePatternRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pixelate(cls, path: str, output: str, amount: float) -> ImageInfo:
        """Pixelate an image with a block size and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            amount: The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def pixelate(cls, options: ImageAdjustOptions) -> ImageInfo:
        """Pixelate an image with a block size and write the result.

        Args:
            options: A request to apply one scalar adjustment to an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def pixelate(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Pixelate an image with a block size and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageAdjustOptions) else ImageAdjustOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).pixelate(ImageAdjustRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def process(cls, path: str, output: str, options: ImageOptions) -> ImageInfo:
        """Apply image filters, transforms and effects and write the result to an output path.

        Args:
            path: The input file path.
            output: The output file path (its extension selects the format).
            options: The processing options.

        Returns:
            The processed image's metadata
        """
        ...

    @overload
    @classmethod
    def process(cls, options: ImageProcessOptions) -> ImageInfo:
        """Apply image filters, transforms and effects and write the result to an output path.

        Args:
            options: An image processing request: read `path`, apply `options`, write `output`.

        Returns:
            The processed image's metadata
        """
        ...

    @classmethod
    def process(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Apply image filters, transforms and effects and write the result to an output path.

        Returns:
            The processed image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageProcessOptions) else ImageProcessOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).process(ImageProcessRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def resize(cls, path: str, output: str) -> ImageInfo:
        """Resize an image and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def resize(cls, path: str, output: str, width: Optional[int]) -> ImageInfo:
        """Resize an image and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            width: The target width in pixels.

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def resize(cls, path: str, output: str, width: Optional[int], height: Optional[int]) -> ImageInfo:
        """Resize an image and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            width: The target width in pixels.
            height: The target height in pixels.

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def resize(cls, options: ImageResizeOptions) -> ImageInfo:
        """Resize an image and write the result.

        Args:
            options: A request to resize an image (a missing side keeps the aspect ratio).

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def resize(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Resize an image and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageResizeOptions) else ImageResizeOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).resize(ImageResizeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def sharpen(cls, path: str, output: str, amount: float) -> ImageInfo:
        """Unsharp-mask an image by a sigma and write the result.

        Args:
            path: The input image path.
            output: The output image path (its extension selects the format).
            amount: The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).

        Returns:
            The written image's metadata
        """
        ...

    @overload
    @classmethod
    def sharpen(cls, options: ImageAdjustOptions) -> ImageInfo:
        """Unsharp-mask an image by a sigma and write the result.

        Args:
            options: A request to apply one scalar adjustment to an image.

        Returns:
            The written image's metadata
        """
        ...

    @classmethod
    def sharpen(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Unsharp-mask an image by a sigma and write the result.

        Returns:
            The written image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageAdjustOptions) else ImageAdjustOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).sharpen(ImageAdjustRequest(**to_kwargs(options)))
