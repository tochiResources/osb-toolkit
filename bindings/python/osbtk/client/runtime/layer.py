from __future__ import annotations

from ...api.layer_api import LayerAPI
from ...models.create_animation_request import CreateAnimationRequest
from ...models.create_sample_request import CreateSampleRequest
from ...models.create_sprite_request import CreateSpriteRequest
from ...models.group_add_index_request import GroupAddIndexRequest
from ...models.group_change_position_request import GroupChangePositionRequest
from ...models.group_indexes_result import GroupIndexesResult
from ...models.group_request import GroupRequest
from ...models.group_reverse_depth_request import GroupReverseDepthRequest
from ...models.handle_request import HandleRequest
from ...models.osb_layer import OsbLayer
from ...models.osb_loop_type import OsbLoopType
from ...models.osb_origin import OsbOrigin
from ...models.samples_result import SamplesResult
from ...models.sprites_result import SpritesResult
from ...models.vector2 import Vector2
from ...api.animation_api import AnimationAPI
from ...api.sample_api import SampleAPI
from ...api.sprite_api import SpriteAPI
from .animation import Animation
from .sample import Sample
from .sprite import Sprite
from ...api.group_api import GroupAPI
from .group import Group
from ..options import CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, GroupAddIndexOptions, GroupChangePositionOptions, GroupReverseDepthOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Layer:
    """The osb_client `Layer` client."""

    def __init__(self, api: LayerAPI, sprites: SpriteAPI, handle: int, animations: Optional[AnimationAPI] = None, samples: Optional[SampleAPI] = None) -> None:
        """Binds this client to a layer handle."""
        self._api = api
        self._sprites = sprites
        self._handle = handle
        self._animations = animations if animations is not None else AnimationAPI(api.api_client)
        self._samples = samples if samples is not None else SampleAPI(api.api_client)

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Layer` client."""
        return isinstance(value, Layer)

    @overload
    def add_index(self, index: float) -> None:
        """Record a depth index on the layer or group for ordering diagnostics and exports.

        Args:
            index: The index to record.

        Returns:
            The depth index was recorded on the layer or group
        """
        ...

    @overload
    def add_index(self, options: GroupAddIndexOptions) -> None:
        """Record a depth index on the layer or group for ordering diagnostics and exports.

        Args:
            options: Record a depth index on a group.

        Returns:
            The depth index was recorded on the layer or group
        """
        ...

    def add_index(self, *args: object, **kwargs: object) -> None:
        """Record a depth index on the layer or group for ordering diagnostics and exports.

        Returns:
            The depth index was recorded on the layer or group
        """
        options = args[0] if args and isinstance(args[0], GroupAddIndexOptions) else GroupAddIndexOptions(*args, **kwargs)
        self._api.add_index(GroupAddIndexRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def change_position(self, osbLayer: OsbLayer) -> None:
        """Move the layer or group to a different standard osu! layer.

        Args:
            osbLayer: The destination osu! layer.

        Returns:
            The layer or group was moved to the requested osu! layer
        """
        ...

    @overload
    def change_position(self, options: GroupChangePositionOptions) -> None:
        """Move the layer or group to a different standard osu! layer.

        Args:
            options: Move a group to another osu! layer (`ChangePosition`).

        Returns:
            The layer or group was moved to the requested osu! layer
        """
        ...

    def change_position(self, *args: object, **kwargs: object) -> None:
        """Move the layer or group to a different standard osu! layer.

        Returns:
            The layer or group was moved to the requested osu! layer
        """
        options = args[0] if args and isinstance(args[0], GroupChangePositionOptions) else GroupChangePositionOptions(*args, **kwargs)
        self._api.change_position(GroupChangePositionRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def create_animation(self, path: str, frames: int, frameDelay: float, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2) -> Animation:
        """Create an animation sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            frames: The number of frames.
            frameDelay: Delay between frames, in milliseconds.
            loopType: How the animation loops.
            origin: The sprite anchor origin.
            position: The initial position.

        Returns:
            The new animation handle on the layer or group
        """
        ...

    @overload
    def create_animation(self, path: str, frames: int, frameDelay: float, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Optional[str]) -> Animation:
        """Create an animation sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            frames: The number of frames.
            frameDelay: Delay between frames, in milliseconds.
            loopType: How the animation loops.
            origin: The sprite anchor origin.
            position: The initial position.
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            The new animation handle on the layer or group
        """
        ...

    @overload
    def create_animation(self, options: CreateAnimationOptions) -> Animation:
        """Create an animation sprite on a layer or group and return its layer/sprite handle.

        Args:
            options: Create an animation sprite.

        Returns:
            The new animation handle on the layer or group
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation:
        """Create an animation sprite on a layer or group and return its layer/sprite handle.

        Returns:
            The new animation handle on the layer or group
        """
        options = args[0] if args and isinstance(args[0], CreateAnimationOptions) else CreateAnimationOptions(*args, **kwargs)
        handle = self._api.create_animation(CreateAnimationRequest(layer_handle=self._handle, **to_kwargs(options)))
        return Animation(self._animations, self._sprites, handle.layer, handle.sprite)

    def create_group(self) -> Group:
        """Create a nested child group under this layer or group and return its handle.

        Returns:
            The created group handle inside the parent group
        """
        handle = self._api.create_group(GroupRequest(layer=self._handle))
        return Group(GroupAPI(self._api.api_client), self._sprites, handle.layer, self._animations, self._samples)

    @overload
    def create_sample(self, path: str, time: float) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.

        Returns:
            The new sample handle on the layer or group
        """
        ...

    @overload
    def create_sample(self, path: str, time: float, volume: Optional[float]) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).

        Returns:
            The new sample handle on the layer or group
        """
        ...

    @overload
    def create_sample(self, path: str, time: float, volume: Optional[float], layer: Optional[str]) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            The new sample handle on the layer or group
        """
        ...

    @overload
    def create_sample(self, options: CreateSampleOptions) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Args:
            options: Create a sound sample on a layer.

        Returns:
            The new sample handle on the layer or group
        """
        ...

    def create_sample(self, *args: object, **kwargs: object) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Returns:
            The new sample handle on the layer or group
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        handle = self._api.create_sample(CreateSampleRequest(layer_handle=self._handle, **to_kwargs(options)))
        return Sample(self._samples, handle.layer, handle.sample)

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.

        Returns:
            The new sprite handle on the layer or group
        """
        ...

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin, position: Optional[Vector2]) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.
            position: The initial position; omitted means the sprite's default.

        Returns:
            The new sprite handle on the layer or group
        """
        ...

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin, position: Optional[Vector2], layer: Optional[str]) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.
            position: The initial position; omitted means the sprite's default.
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            The new sprite handle on the layer or group
        """
        ...

    @overload
    def create_sprite(self, options: CreateSpriteOptions) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Args:
            options: Create a sprite.

        Returns:
            The new sprite handle on the layer or group
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Returns:
            The new sprite handle on the layer or group
        """
        options = args[0] if args and isinstance(args[0], CreateSpriteOptions) else CreateSpriteOptions(*args, **kwargs)
        handle = self._api.create_sprite(CreateSpriteRequest(layer_handle=self._handle, **to_kwargs(options)))
        return Sprite(self._sprites, handle.layer, handle.sprite)

    def discard(self) -> int:
        """Discard the layer or group and its contents from the storyboard, returning the top-level layer count.

        Returns:
            The remaining top-level layer count
        """
        return self._api.discard(GroupRequest(layer=self._handle)).layer_count

    def discard_sprite(self, sprite: int) -> bool:
        """Exclude a sprite from storyboard output and report whether it existed.

        Args:
            sprite: The sprite handle.

        Returns:
            Whether the sprite was discarded
        """
        return self._api.discard_sprite(HandleRequest(layer=self._handle, sprite=sprite)).value

    def flush(self) -> int:
        """Flush zero-duration sprites from the layer or group and return the removed count.

        Returns:
            The number of sprites removed
        """
        return self._api.flush(GroupRequest(layer=self._handle)).removed

    def indexes(self) -> GroupIndexesResult:
        """Return the layer or group's recorded depth indexes with their lowest and highest bounds.

        Returns:
            The layer or group's indexes and bounds
        """
        return self._api.indexes(GroupRequest(layer=self._handle))

    def move_to_bottom(self) -> None:
        """Move the layer or group first among its siblings so it draws below them.

        Returns:
            The layer or group was moved to draw below its siblings
        """
        self._api.move_to_bottom(GroupRequest(layer=self._handle))

    def move_to_top(self) -> None:
        """Move the layer or group last among its siblings so it draws above them.

        Returns:
            The layer or group was moved to draw above its siblings
        """
        self._api.move_to_top(GroupRequest(layer=self._handle))

    @overload
    def reverse_depth(self, value: bool) -> None:
        """Set whether the layer or group emits its children in reverse depth order.

        Args:
            value: Whether children are emitted in reverse order.

        Returns:
            The layer or group reverse-depth flag was updated
        """
        ...

    @overload
    def reverse_depth(self, options: GroupReverseDepthOptions) -> None:
        """Set whether the layer or group emits its children in reverse depth order.

        Args:
            options: Set a group's reverse-depth flag.

        Returns:
            The layer or group reverse-depth flag was updated
        """
        ...

    def reverse_depth(self, *args: object, **kwargs: object) -> None:
        """Set whether the layer or group emits its children in reverse depth order.

        Returns:
            The layer or group reverse-depth flag was updated
        """
        options = args[0] if args and isinstance(args[0], GroupReverseDepthOptions) else GroupReverseDepthOptions(*args, **kwargs)
        self._api.reverse_depth(GroupReverseDepthRequest(layer=self._handle, **to_kwargs(options)))

    def samples(self) -> SamplesResult:
        """Return the sound samples attached to the layer or group.

        Returns:
            The layer or group's sound samples
        """
        return self._api.samples(GroupRequest(layer=self._handle))

    def sprites(self) -> SpritesResult:
        """Return the sprites attached to the layer or group.

        Returns:
            The layer or group's sprites
        """
        return self._api.sprites(GroupRequest(layer=self._handle))
