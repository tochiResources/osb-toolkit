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
    """The osb_client `Origin` client."""

    def __init__(self, api: OriginAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Origin` client."""
        return isinstance(value, Origin)

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The origin helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The origin helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a raw origin helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The origin helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw origin helper by name.

        Returns:
            The origin helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def get_origin_vector(self) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3]) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            anchor: The `anchor` value.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float]) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            anchor: The `anchor` value.
            height: The image height.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin]) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2]) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2]) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float]) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2]) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.
            size: The `size` value.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2], width: Optional[float]) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.
            size: The `size` value.
            width: The image width.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    @overload
    def get_origin_vector(self, options: OriginHelperOptions) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Args:
            options: An origin helper's typed input.

        Returns:
            The Origin.getOriginVector helper result
        """
        ...

    def get_origin_vector(self, *args: object, **kwargs: object) -> Any:
        """Return an anchor origin's offset vector for an image size.

        Returns:
            The Origin.getOriginVector helper result
        """
        options = args[0] if args and isinstance(args[0], OriginHelperOptions) else OriginHelperOptions(*args, **kwargs)
        return self._api.get_origin_vector(OriginHelperRequest(**to_kwargs(options))).value

    @overload
    def in_screen_bounds(self) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3]) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            anchor: The `anchor` value.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float]) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            anchor: The `anchor` value.
            height: The image height.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin]) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2]) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2]) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float]) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2]) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.
            size: The `size` value.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2], width: Optional[float]) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.
            size: The `size` value.
            width: The image width.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    @overload
    def in_screen_bounds(self, options: OriginHelperOptions) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Args:
            options: An origin helper's typed input.

        Returns:
            The Origin.inScreenBounds helper result
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> Any:
        """Check whether a rotated sprite's bounds intersect the screen.

        Returns:
            The Origin.inScreenBounds helper result
        """
        options = args[0] if args and isinstance(args[0], OriginHelperOptions) else OriginHelperOptions(*args, **kwargs)
        return self._api.in_screen_bounds(OriginHelperRequest(**to_kwargs(options))).value

    @overload
    def resolve_anchor(self) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3]) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float]) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin]) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2]) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2]) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float]) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2]) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.
            size: The `size` value.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2], width: Optional[float]) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.
            size: The `size` value.
            width: The image width.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    @overload
    def resolve_anchor(self, options: OriginHelperOptions) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Args:
            options: An origin helper's typed input.

        Returns:
            The Origin.resolveAnchor helper result
        """
        ...

    def resolve_anchor(self, *args: object, **kwargs: object) -> Any:
        """Resolve a 2D anchor point relative to an image size and origin.

        Returns:
            The Origin.resolveAnchor helper result
        """
        options = args[0] if args and isinstance(args[0], OriginHelperOptions) else OriginHelperOptions(*args, **kwargs)
        return self._api.resolve_anchor(OriginHelperRequest(**to_kwargs(options))).value

    @overload
    def resolve_anchor3d(self) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3]) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float]) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin]) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2]) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2]) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float]) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2]) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.
            size: The `size` value.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, anchor: Optional[Vector3], height: Optional[float], origin: Optional[OsbOrigin], originOffset: Optional[Vector2], position: Optional[Vector2], rotation: Optional[float], size: Optional[Vector2], width: Optional[float]) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            anchor: The `anchor` value.
            height: The image height.
            origin: The `origin` value.
            originOffset: The `originOffset` value.
            position: The `position` value.
            rotation: The rotation in radians for inScreenBounds.
            size: The `size` value.
            width: The image width.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    @overload
    def resolve_anchor3d(self, options: OriginHelperOptions) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Args:
            options: An origin helper's typed input.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        ...

    def resolve_anchor3d(self, *args: object, **kwargs: object) -> Any:
        """Resolve a 3D anchor point relative to an image size and origin.

        Returns:
            The Origin.resolveAnchor3d helper result
        """
        options = args[0] if args and isinstance(args[0], OriginHelperOptions) else OriginHelperOptions(*args, **kwargs)
        return self._api.resolve_anchor3d(OriginHelperRequest(**to_kwargs(options))).value
