from __future__ import annotations

from ...api.origin_api import OriginAPI
from ...models.helper_request import HelperRequest
from ...models.origin_helper_request import OriginHelperRequest
from ...models.osb_origin import OsbOrigin
from ...models.vector2 import Vector2
from ...models.vector3 import Vector3
from ..options import HelperOptions, OriginHelperOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Origin:
    """The clean `Origin` client."""

    def __init__(self, api: OriginAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Origin)

    @overload
    def call(self, name: str) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The origin helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The origin helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The origin helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The origin helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def get_origin_vector(self) -> Any:
        """An origin helper's typed input.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.
            size: The sprite size for inScreenBounds.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2], width: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.
            size: The sprite size for inScreenBounds.
            width: The image width.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, options: OriginHelperOptions) -> Any:
        """An origin helper's typed input.

        Args:
            options: An origin helper's typed input.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    def get_origin_vector(self, *args: object, **kwargs: object) -> Any:
        """An origin helper's typed input.

        Returns:
            The Origin.getOriginVector helper result
        """
        options = args[0] if args and isinstance(args[0], OriginHelperOptions) else OriginHelperOptions(*args, **kwargs)
        return self._api.get_origin_vector(OriginHelperRequest(**to_kwargs(options))).value

    @overload
    def in_screen_bounds(self) -> Any:
        """An origin helper's typed input.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.
            size: The sprite size for inScreenBounds.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2], width: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.
            size: The sprite size for inScreenBounds.
            width: The image width.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, options: OriginHelperOptions) -> Any:
        """An origin helper's typed input.

        Args:
            options: An origin helper's typed input.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> Any:
        """An origin helper's typed input.

        Returns:
            The Origin.inScreenBounds helper result
        """
        options = args[0] if args and isinstance(args[0], OriginHelperOptions) else OriginHelperOptions(*args, **kwargs)
        return self._api.in_screen_bounds(OriginHelperRequest(**to_kwargs(options))).value

    @overload
    def resolve_anchor(self) -> Any:
        """An origin helper's typed input.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.
            size: The sprite size for inScreenBounds.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2], width: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.
            size: The sprite size for inScreenBounds.
            width: The image width.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, options: OriginHelperOptions) -> Any:
        """An origin helper's typed input.

        Args:
            options: An origin helper's typed input.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    def resolve_anchor(self, *args: object, **kwargs: object) -> Any:
        """An origin helper's typed input.

        Returns:
            The Origin.resolveAnchor helper result
        """
        options = args[0] if args and isinstance(args[0], OriginHelperOptions) else OriginHelperOptions(*args, **kwargs)
        return self._api.resolve_anchor(OriginHelperRequest(**to_kwargs(options))).value

    @overload
    def resolve_anchor3d(self) -> Any:
        """An origin helper's typed input.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.
            size: The sprite size for inScreenBounds.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2], width: Optional[float]) -> Any:
        """An origin helper's typed input.

        Args:
            anchor: The anchor offset (2D or 3D) in texture pixels.
            height: The image height.
            origin: The anchor origin enum.
            originOffset: The resolved origin vector for inScreenBounds.
            position: The sprite centre for inScreenBounds.
            rotation: The rotation in radians for inScreenBounds.
            size: The sprite size for inScreenBounds.
            width: The image width.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, options: OriginHelperOptions) -> Any:
        """An origin helper's typed input.

        Args:
            options: An origin helper's typed input.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    def resolve_anchor3d(self, *args: object, **kwargs: object) -> Any:
        """An origin helper's typed input.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        options = args[0] if args and isinstance(args[0], OriginHelperOptions) else OriginHelperOptions(*args, **kwargs)
        return self._api.resolve_anchor3d(OriginHelperRequest(**to_kwargs(options))).value
