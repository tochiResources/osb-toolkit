from __future__ import annotations

from ...api.layer_api import LayerAPI
from ...models.create_animation_request import CreateAnimationRequest
from ...models.create_sample_request import CreateSampleRequest
from ...models.create_sprite_request import CreateSpriteRequest
from ...models.handle_request import HandleRequest
from ...models.osb_layer import OsbLayer
from ...models.osb_loop_type import OsbLoopType
from ...models.osb_origin import OsbOrigin
from ...models.samples_result import SamplesResult
from ...models.segment_add_index_request import SegmentAddIndexRequest
from ...models.segment_change_position_request import SegmentChangePositionRequest
from ...models.segment_indexes_result import SegmentIndexesResult
from ...models.segment_request import SegmentRequest
from ...models.segment_reverse_depth_request import SegmentReverseDepthRequest
from ...models.sprites_result import SpritesResult
from ...models.vector2 import Vector2
from ...api.animation_api import AnimationAPI
from ...api.sample_api import SampleAPI
from ...api.sprite_api import SpriteAPI
from .animation import Animation
from .sample import Sample
from .sprite import Sprite
from ..options import CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, SegmentAddIndexOptions, SegmentChangePositionOptions, SegmentReverseDepthOptions, to_kwargs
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
        """Acknowledged

        Args:
            index: The index to record.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def add_index(self, options: SegmentAddIndexOptions) -> None:
        """Acknowledged

        Args:
            options: Record a depth index on a segment.

        Returns:
            Acknowledged
        """
        ...

    def add_index(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], SegmentAddIndexOptions) else SegmentAddIndexOptions(*args, **kwargs)
        self._api.add_index(SegmentAddIndexRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def change_position(self, osbLayer: OsbLayer) -> None:
        """Acknowledged

        Args:
            osbLayer: The destination osu! layer.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def change_position(self, options: SegmentChangePositionOptions) -> None:
        """Acknowledged

        Args:
            options: Move a segment to another osu! layer (`ChangePosition`).

        Returns:
            Acknowledged
        """
        ...

    def change_position(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], SegmentChangePositionOptions) else SegmentChangePositionOptions(*args, **kwargs)
        self._api.change_position(SegmentChangePositionRequest(layer=self._handle, **to_kwargs(options)))

    def clean(self) -> int:
        """The number of sprites removed

        Returns:
            The number of sprites removed
        """
        return self._api.clean(SegmentRequest(layer=self._handle)).removed

    @overload
    def create_animation(self, path: str, frames: int, frameDelay: float, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2) -> Animation:
        """The new animation handle

        Args:
            path: The texture path (relative to the mapset).
            frames: The number of frames.
            frameDelay: Delay between frames, in milliseconds.
            loopType: How the animation loops.
            origin: The sprite anchor origin.
            position: The initial position.

        Returns:
            The new animation handle
        """
        ...

    @overload
    def create_animation(self, path: str, frames: int, frameDelay: float, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Optional[str]) -> Animation:
        """The new animation handle

        Args:
            path: The texture path (relative to the mapset).
            frames: The number of frames.
            frameDelay: Delay between frames, in milliseconds.
            loopType: How the animation loops.
            origin: The sprite anchor origin.
            position: The initial position.
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            The new animation handle
        """
        ...

    @overload
    def create_animation(self, options: CreateAnimationOptions) -> Animation:
        """The new animation handle

        Args:
            options: Create an animation sprite.

        Returns:
            The new animation handle
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation:
        """The new animation handle

        Returns:
            The new animation handle
        """
        options = args[0] if args and isinstance(args[0], CreateAnimationOptions) else CreateAnimationOptions(*args, **kwargs)
        handle = self._api.create_animation(CreateAnimationRequest(layer_handle=self._handle, **to_kwargs(options)))
        return Animation(self._animations, self._sprites, handle.layer, handle.sprite)

    @overload
    def create_sample(self, path: str, time: float) -> Sample:
        """The new sample handle

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.

        Returns:
            The new sample handle
        """
        ...

    @overload
    def create_sample(self, path: str, time: float, volume: Optional[float]) -> Sample:
        """The new sample handle

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).

        Returns:
            The new sample handle
        """
        ...

    @overload
    def create_sample(self, path: str, time: float, volume: Optional[float], layer: Optional[str]) -> Sample:
        """The new sample handle

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            The new sample handle
        """
        ...

    @overload
    def create_sample(self, options: CreateSampleOptions) -> Sample:
        """The new sample handle

        Args:
            options: Create a sound sample on a layer.

        Returns:
            The new sample handle
        """
        ...

    def create_sample(self, *args: object, **kwargs: object) -> Sample:
        """The new sample handle

        Returns:
            The new sample handle
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        handle = self._api.create_sample(CreateSampleRequest(layer_handle=self._handle, **to_kwargs(options)))
        return Sample(self._samples, handle.layer, handle.sample)

    def create_segment(self) -> Layer:
        """The new segment handle

        Returns:
            The new segment handle
        """
        handle = self._api.create_segment(SegmentRequest(layer=self._handle))
        return Layer(self._api, self._sprites, handle.layer, self._animations, self._samples)

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin) -> Sprite:
        """The new sprite handle

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.

        Returns:
            The new sprite handle
        """
        ...

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin, position: Optional[Vector2]) -> Sprite:
        """The new sprite handle

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.
            position: The `position` value.

        Returns:
            The new sprite handle
        """
        ...

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin, position: Optional[Vector2], layer: Optional[str]) -> Sprite:
        """The new sprite handle

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.
            position: The `position` value.
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            The new sprite handle
        """
        ...

    @overload
    def create_sprite(self, options: CreateSpriteOptions) -> Sprite:
        """The new sprite handle

        Args:
            options: Create a sprite.

        Returns:
            The new sprite handle
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite:
        """The new sprite handle

        Returns:
            The new sprite handle
        """
        options = args[0] if args and isinstance(args[0], CreateSpriteOptions) else CreateSpriteOptions(*args, **kwargs)
        handle = self._api.create_sprite(CreateSpriteRequest(layer_handle=self._handle, **to_kwargs(options)))
        return Sprite(self._sprites, handle.layer, handle.sprite)

    def discard(self) -> int:
        """The remaining top-level layer count

        Returns:
            The remaining top-level layer count
        """
        return self._api.discard(SegmentRequest(layer=self._handle)).layer_count

    def discard_sprite(self, sprite: int) -> bool:
        """Whether the sprite was discarded

        Args:
            sprite: The sprite handle.

        Returns:
            Whether the sprite was discarded
        """
        return self._api.discard_sprite(HandleRequest(layer=self._handle, sprite=sprite)).value

    def indexes(self) -> SegmentIndexesResult:
        """The segment's indexes and bounds

        Returns:
            The segment's indexes and bounds
        """
        return self._api.indexes(SegmentRequest(layer=self._handle))

    def move_to_bottom(self) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        self._api.move_to_bottom(SegmentRequest(layer=self._handle))

    def move_to_top(self) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        self._api.move_to_top(SegmentRequest(layer=self._handle))

    @overload
    def reverse_depth(self, value: bool) -> None:
        """Acknowledged

        Args:
            value: Whether children are emitted in reverse order.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def reverse_depth(self, options: SegmentReverseDepthOptions) -> None:
        """Acknowledged

        Args:
            options: Set a segment's reverse-depth flag.

        Returns:
            Acknowledged
        """
        ...

    def reverse_depth(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], SegmentReverseDepthOptions) else SegmentReverseDepthOptions(*args, **kwargs)
        self._api.reverse_depth(SegmentReverseDepthRequest(layer=self._handle, **to_kwargs(options)))

    def samples(self) -> SamplesResult:
        """The layer's sound samples

        Returns:
            The layer's sound samples
        """
        return self._api.samples(SegmentRequest(layer=self._handle))

    def sprites(self) -> SpritesResult:
        """The layer's sprites

        Returns:
            The layer's sprites
        """
        return self._api.sprites(SegmentRequest(layer=self._handle))
