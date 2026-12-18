from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.layer2d_api import Layer2dAPI
from osbtk.models.storyboard.layer2d import Layer2d as Layer2dModel
from osbtk.models.api.storyboard.layer2d_line_create_request import Layer2dLineCreateRequest
from osbtk.models.api.storyboard.layer2d_mesh_create_request import Layer2dMeshCreateRequest
from osbtk.models.api.storyboard.layer2d_object_request import Layer2dObjectRequest
from osbtk.models.api.storyboard.layer2d_sprite_create_request import Layer2dSpriteCreateRequest
from osbtk.models.api.text.layer2d_text_create_request import Layer2dTextCreateRequest
from osbtk.models.api.storyboard.layer2d_triangle_create_request import Layer2dTriangleCreateRequest
from osbtk.models.core.osb_loop_type import OsbLoopType
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.text.text_style import TextStyle
from osbtk.models.text.text_unit import TextUnit
from osbtk.models.core.vector2 import Vector2
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import Layer2dLineCreateOptions, Layer2dMeshCreateOptions, Layer2dObjectOptions, Layer2dSpriteCreateOptions, Layer2dTextCreateOptions, Layer2dTriangleCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Layer2d(Disposable, ABC):
    """The osb_client `Layer2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Layer2dAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
        self._configuration = configuration
        self._value = value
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

    def __enter__(self) -> "Layer2d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        raise RuntimeError(f"Unsupported runtime value client: {tag}")

    @staticmethod
    def _bind_value(model: Any, value: Any) -> Any:
        """Coerces the bound runtime value model to a request property model."""
        if isinstance(value, model):
            return value
        data = value.to_dict() if hasattr(value, "to_dict") else value
        return model.from_dict(data)

    @overload
    def create_animation(self, texturePath: str) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[OsbOrigin]) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[OsbOrigin], name: Optional[str]) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[OsbOrigin], name: Optional[str], *, additive: Optional[bool] = None, frameDelay: Optional[float] = None, frames: Optional[int] = None, loopType: Optional[OsbLoopType] = None) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, options: Layer2dSpriteCreateOptions) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D sprite or animation on a layer.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dSpriteCreateOptions) else Layer2dSpriteCreateOptions(*args, **kwargs)
        return self._create_value_client("Animation2d", Layer2dAPI(self._configuration).create_animation(Layer2dSpriteCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_line(self, texturePath: str) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.
            name: An optional line node name for generator lookups.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, options: Layer2dLineCreateOptions) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D line on a layer.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dLineCreateOptions) else Layer2dLineCreateOptions(*args, **kwargs)
        return self._create_value_client("Line2d", Layer2dAPI(self._configuration).create_line(Layer2dLineCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_mesh(self) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, texturePath: Optional[str]) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The default texture path.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, texturePath: Optional[str], origin: Optional[OsbOrigin]) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The default texture path.
            origin: The texture anchor origin.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, texturePath: Optional[str], origin: Optional[OsbOrigin], name: Optional[str]) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The default texture path.
            origin: The texture anchor origin.
            name: A label for debugging.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, texturePath: Optional[str], origin: Optional[OsbOrigin], name: Optional[str], *, bitmapSize: Optional[List[float]] = None) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The default texture path.
            origin: The texture anchor origin.
            name: A label for debugging.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, options: Layer2dMeshCreateOptions) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D mesh on a layer.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dMeshCreateOptions) else Layer2dMeshCreateOptions(*args, **kwargs)
        return self._create_value_client("Mesh2d", Layer2dAPI(self._configuration).create_mesh(Layer2dMeshCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_sprite(self, texturePath: str) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[OsbOrigin]) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[OsbOrigin], name: Optional[str]) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[OsbOrigin], name: Optional[str], *, additive: Optional[bool] = None, frameDelay: Optional[float] = None, frames: Optional[int] = None, loopType: Optional[OsbLoopType] = None) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, options: Layer2dSpriteCreateOptions) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D sprite or animation on a layer.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dSpriteCreateOptions) else Layer2dSpriteCreateOptions(*args, **kwargs)
        return self._create_value_client("Sprite2d", Layer2dAPI(self._configuration).create_sprite(Layer2dSpriteCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_text(self, text: str) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2]) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit]) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit], style: Optional[TextStyle]) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.
            style: The text style.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit], style: Optional[TextStyle], *, anchor: Optional[OsbOrigin] = None, directory: Optional[str] = None, name: Optional[str] = None) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.
            style: The text style.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, options: Layer2dTextCreateOptions) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            options: Create a text on a 2D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    def create_text(self, *args: object, **kwargs: object) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        options = args[0] if args and isinstance(args[0], Layer2dTextCreateOptions) else Layer2dTextCreateOptions(*args, **kwargs)
        return self._create_value_client("Node2d", Layer2dAPI(self._configuration).create_text(Layer2dTextCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_triangle(self, texturePath: str) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.
            name: An optional triangle node name for generator lookups.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, options: Layer2dTriangleCreateOptions) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D triangle on a layer.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dTriangleCreateOptions) else Layer2dTriangleCreateOptions(*args, **kwargs)
        return self._create_value_client("Triangle2d", Layer2dAPI(self._configuration).create_triangle(Layer2dTriangleCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_animation(self) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int]) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int], *, name: Optional[str] = None) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, options: Layer2dObjectOptions) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        ...

    def get_animation(self, *args: object, **kwargs: object) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Animation2d", Layer2dAPI(self._configuration).get_animation(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_line(self) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int]) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int], *, name: Optional[str] = None) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, options: Layer2dObjectOptions) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        ...

    def get_line(self, *args: object, **kwargs: object) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Line2d", Layer2dAPI(self._configuration).get_line(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_mesh(self) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int]) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int], *, name: Optional[str] = None) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, options: Layer2dObjectOptions) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        ...

    def get_mesh(self, *args: object, **kwargs: object) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Mesh2d", Layer2dAPI(self._configuration).get_mesh(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_sprite(self) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int]) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int], *, name: Optional[str] = None) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, options: Layer2dObjectOptions) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        ...

    def get_sprite(self, *args: object, **kwargs: object) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Sprite2d", Layer2dAPI(self._configuration).get_sprite(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_triangle(self) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int]) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int], *, name: Optional[str] = None) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, options: Layer2dObjectOptions) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        ...

    def get_triangle(self, *args: object, **kwargs: object) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Triangle2d", Layer2dAPI(self._configuration).get_triangle(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))
