from __future__ import annotations

from ...api.generator_api import GeneratorAPI
from ...models.beatmap import Beatmap
from ...models.camera3d_kind import Camera3dKind
from ...models.control_point import ControlPoint
from ...models.generator_camera_create_request import GeneratorCameraCreateRequest
from ...models.generator_node_create_request import GeneratorNodeCreateRequest
from ...models.generator_segment_request import GeneratorSegmentRequest
from ...models.generator_sprite_create_request import GeneratorSpriteCreateRequest
from ...models.layer_handle import LayerHandle
from ...models.layer_handle_request import LayerHandleRequest
from ...models.line3d_create_request import Line3dCreateRequest
from ...models.load_beatmap_result import LoadBeatmapResult
from ...models.mesh3d_create_request import Mesh3dCreateRequest
from ...models.node3d_input import Node3dInput
from ...models.osb_layer import OsbLayer
from ...models.osb_origin import OsbOrigin
from ...models.random_request import RandomRequest
from ...models.scene_camera_value import SceneCameraValue
from ...models.scene_create_request import SceneCreateRequest
from ...models.scene_generate_request import SceneGenerateRequest
from ...models.scene_input import SceneInput
from ...models.scene_kind import SceneKind
from ...models.scene_node_value import SceneNodeValue
from ...models.storyboard import Storyboard
from ...models.text_request import TextRequest
from ...models.time_request import TimeRequest
from ...models.triangle3d_create_request import Triangle3dCreateRequest
from ..options import GeneratorCameraCreateOptions, GeneratorNodeCreateOptions, GeneratorSegmentOptions, GeneratorSpriteCreateOptions, LayerHandleOptions, Line3dCreateOptions, Mesh3dCreateOptions, RandomOptions, SceneCreateOptions, SceneGenerateOptions, TextOptions, TimeOptions, Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Generator:
    """The clean `Generator` client."""

    def __init__(self, api: GeneratorAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Generator)

    def beatmap(self) -> Beatmap:
        """Calls the Generator.beatmap bridge operation.

        Returns:
            The loaded beatmap, or null
        """
        return self._api.beatmap()

    def begin_transaction(self) -> None:
        """Calls the Generator.beginTransaction bridge operation.

        Returns:
            Acknowledged
        """
        self._api.begin_transaction()

    def commit_transaction(self) -> bool:
        """Calls the Generator.commitTransaction bridge operation.

        Returns:
            Whether a transaction was committed
        """
        return self._api.commit_transaction().value

    @overload
    def control_point_at(self, time: float) -> ControlPoint:
        """A time query.

        Args:
            time: The time in milliseconds.

        Returns:
            The active control point, or null
        """
        ...

    @overload
    def control_point_at(self, options: TimeOptions) -> ControlPoint:
        """A time query.

        Args:
            options: A time query.

        Returns:
            The active control point, or null
        """
        ...

    def control_point_at(self, *args: object, **kwargs: object) -> ControlPoint:
        """A time query.

        Returns:
            The active control point, or null
        """
        options = args[0] if args and isinstance(args[0], TimeOptions) else TimeOptions(*args, **kwargs)
        return self._api.control_point_at(TimeRequest(**to_kwargs(options)))

    @overload
    def create_camera(self, dimension: SceneKind) -> SceneCameraValue:
        """A `Generator.createCamera` request.

        Args:
            dimension: The scene dimension.

        Returns:
            A new 2D or 3D camera value
        """
        ...

    @overload
    def create_camera(self, dimension: SceneKind, kind: Optional[Camera3dKind]) -> SceneCameraValue:
        """A `Generator.createCamera` request.

        Args:
            dimension: The scene dimension.
            kind: The 3D projection kind (ignored for 2D cameras).

        Returns:
            A new 2D or 3D camera value
        """
        ...

    @overload
    def create_camera(self, options: GeneratorCameraCreateOptions) -> SceneCameraValue:
        """A `Generator.createCamera` request.

        Args:
            options: A `Generator.createCamera` request.

        Returns:
            A new 2D or 3D camera value
        """
        ...

    def create_camera(self, *args: object, **kwargs: object) -> SceneCameraValue:
        """A `Generator.createCamera` request.

        Returns:
            A new 2D or 3D camera value
        """
        options = args[0] if args and isinstance(args[0], GeneratorCameraCreateOptions) else GeneratorCameraCreateOptions(*args, **kwargs)
        return self._api.create_camera(GeneratorCameraCreateRequest(**to_kwargs(options)))

    @overload
    def create_layer(self, name: str) -> int:
        """Resolve (or create) a layer by name.

        Args:
            name: The layer name.

        Returns:
            The layer handle
        """
        ...

    @overload
    def create_layer(self, options: LayerHandleOptions) -> int:
        """Resolve (or create) a layer by name.

        Args:
            options: Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        ...

    def create_layer(self, *args: object, **kwargs: object) -> int:
        """Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.create_layer(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def create_line(self, texturePath: str) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin id (`0..8`).

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, options: Line3dCreateOptions) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            options: A `Line3d.create` request.

        Returns:
            A new 3D line node
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Line3d.create` request.

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return self._api.create_line(Line3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_mesh(self) -> Node3dInput:
        """A `Mesh3d.create` request.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, name: Optional[str]) -> Node3dInput:
        """A `Mesh3d.create` request.

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, options: Mesh3dCreateOptions) -> Node3dInput:
        """A `Mesh3d.create` request.

        Args:
            options: A `Mesh3d.create` request.

        Returns:
            A new 3D mesh node
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Mesh3d.create` request.

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return self._api.create_mesh(Mesh3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_node(self, dimension: SceneKind) -> SceneNodeValue:
        """A `Generator.createNode` request.

        Args:
            dimension: The scene dimension.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, dimension: SceneKind, layer: Optional[OsbLayer]) -> SceneNodeValue:
        """A `Generator.createNode` request.

        Args:
            dimension: The scene dimension.
            layer: The osu! layer.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, dimension: SceneKind, layer: Optional[OsbLayer], name: Optional[str]) -> SceneNodeValue:
        """A `Generator.createNode` request.

        Args:
            dimension: The scene dimension.
            layer: The osu! layer.
            name: A label for debugging.

        Returns:
            A new 2D or 3D node value
        """
        ...

    @overload
    def create_node(self, options: GeneratorNodeCreateOptions) -> SceneNodeValue:
        """A `Generator.createNode` request.

        Args:
            options: A `Generator.createNode` request.

        Returns:
            A new 2D or 3D node value
        """
        ...

    def create_node(self, *args: object, **kwargs: object) -> SceneNodeValue:
        """A `Generator.createNode` request.

        Returns:
            A new 2D or 3D node value
        """
        options = args[0] if args and isinstance(args[0], GeneratorNodeCreateOptions) else GeneratorNodeCreateOptions(*args, **kwargs)
        return self._api.create_node(GeneratorNodeCreateRequest(**to_kwargs(options)))

    @overload
    def create_scene(self, kind: SceneKind) -> SceneInput:
        """A `Generator.createScene` request: the scene dimension.

        Args:
            kind: The dimension of the empty scene.

        Returns:
            An empty scene value
        """
        ...

    @overload
    def create_scene(self, options: SceneCreateOptions) -> SceneInput:
        """A `Generator.createScene` request: the scene dimension.

        Args:
            options: A `Generator.createScene` request: the scene dimension.

        Returns:
            An empty scene value
        """
        ...

    def create_scene(self, *args: object, **kwargs: object) -> SceneInput:
        """A `Generator.createScene` request: the scene dimension.

        Returns:
            An empty scene value
        """
        options = args[0] if args and isinstance(args[0], SceneCreateOptions) else SceneCreateOptions(*args, **kwargs)
        return self._api.create_scene(SceneCreateRequest(**to_kwargs(options)))

    @overload
    def create_segment(self, parent: LayerHandle) -> int:
        """A `Generator.createSegment` request.

        Args:
            parent: The parent layer handle.

        Returns:
            The new segment handle
        """
        ...

    @overload
    def create_segment(self, options: GeneratorSegmentOptions) -> int:
        """A `Generator.createSegment` request.

        Args:
            options: A `Generator.createSegment` request.

        Returns:
            The new segment handle
        """
        ...

    def create_segment(self, *args: object, **kwargs: object) -> int:
        """A `Generator.createSegment` request.

        Returns:
            The new segment handle
        """
        options = args[0] if args and isinstance(args[0], GeneratorSegmentOptions) else GeneratorSegmentOptions(*args, **kwargs)
        return self._api.create_segment(GeneratorSegmentRequest(**to_kwargs(options))).layer

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str) -> SceneNodeValue:
        """A `Generator.createSprite` request.

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str, additive: Optional[bool]) -> SceneNodeValue:
        """A `Generator.createSprite` request.

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str, additive: Optional[bool], origin: Optional[OsbOrigin]) -> SceneNodeValue:
        """A `Generator.createSprite` request.

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            origin: The 2D anchor origin (used for `scene2d`).

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, dimension: SceneKind, texturePath: str, additive: Optional[bool], origin: Optional[OsbOrigin], origin3d: Optional[int]) -> SceneNodeValue:
        """A `Generator.createSprite` request.

        Args:
            dimension: The scene dimension.
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            origin: The 2D anchor origin (used for `scene2d`).
            origin3d: The 3D anchor origin id (used for `scene3d`).

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    @overload
    def create_sprite(self, options: GeneratorSpriteCreateOptions) -> SceneNodeValue:
        """A `Generator.createSprite` request.

        Args:
            options: A `Generator.createSprite` request.

        Returns:
            A new 2D or 3D sprite node value
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> SceneNodeValue:
        """A `Generator.createSprite` request.

        Returns:
            A new 2D or 3D sprite node value
        """
        options = args[0] if args and isinstance(args[0], GeneratorSpriteCreateOptions) else GeneratorSpriteCreateOptions(*args, **kwargs)
        return self._api.create_sprite(GeneratorSpriteCreateRequest(**to_kwargs(options)))

    @overload
    def create_triangle(self, texturePath: str) -> Node3dInput:
        """A `Triangle3d.create` request.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """A `Triangle3d.create` request.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """A `Triangle3d.create` request.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin id (`0..8`).

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, options: Triangle3dCreateOptions) -> Node3dInput:
        """A `Triangle3d.create` request.

        Args:
            options: A `Triangle3d.create` request.

        Returns:
            A new 3D triangle node
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Triangle3d.create` request.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return self._api.create_triangle(Triangle3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_world(self, kind: SceneKind) -> SceneInput:
        """A `Generator.createScene` request: the scene dimension.

        Args:
            kind: The dimension of the empty scene.

        Returns:
            An empty world value
        """
        ...

    @overload
    def create_world(self, options: SceneCreateOptions) -> SceneInput:
        """A `Generator.createScene` request: the scene dimension.

        Args:
            options: A `Generator.createScene` request: the scene dimension.

        Returns:
            An empty world value
        """
        ...

    def create_world(self, *args: object, **kwargs: object) -> SceneInput:
        """A `Generator.createScene` request: the scene dimension.

        Returns:
            An empty world value
        """
        options = args[0] if args and isinstance(args[0], SceneCreateOptions) else SceneCreateOptions(*args, **kwargs)
        return self._api.create_world(SceneCreateRequest(**to_kwargs(options)))

    def generate(self) -> Storyboard:
        """Calls the Generator.generate bridge operation.

        Returns:
            The built storyboard model
        """
        return self._api.generate()

    @overload
    def generate_scene(self, scene: SceneInput) -> Storyboard:
        """A `Generator.generateScene` request: the scene to bake.

        Args:
            scene: The 2D or 3D scene.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate_scene(self, options: SceneGenerateOptions) -> Storyboard:
        """A `Generator.generateScene` request: the scene to bake.

        Args:
            options: A `Generator.generateScene` request: the scene to bake.

        Returns:
            The baked storyboard model
        """
        ...

    def generate_scene(self, *args: object, **kwargs: object) -> Storyboard:
        """A `Generator.generateScene` request: the scene to bake.

        Returns:
            The baked storyboard model
        """
        options = args[0] if args and isinstance(args[0], SceneGenerateOptions) else SceneGenerateOptions(*args, **kwargs)
        return self._api.generate_scene(SceneGenerateRequest(**to_kwargs(options)))

    @overload
    def get_layer(self, name: str) -> int:
        """Resolve (or create) a layer by name.

        Args:
            name: The layer name.

        Returns:
            The layer handle
        """
        ...

    @overload
    def get_layer(self, options: LayerHandleOptions) -> int:
        """Resolve (or create) a layer by name.

        Args:
            options: Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        ...

    def get_layer(self, *args: object, **kwargs: object) -> int:
        """Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.get_layer(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def import_osb(self, text: str) -> int:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Args:
            text: The text payload.

        Returns:
            The sprite count after import
        """
        ...

    @overload
    def import_osb(self, options: TextOptions) -> int:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The sprite count after import
        """
        ...

    def import_osb(self, *args: object, **kwargs: object) -> int:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The sprite count after import
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.import_osb(TextRequest(**to_kwargs(options))).sprite_count

    @overload
    def layer_handle(self, name: str) -> int:
        """Resolve (or create) a layer by name.

        Args:
            name: The layer name.

        Returns:
            The layer handle
        """
        ...

    @overload
    def layer_handle(self, options: LayerHandleOptions) -> int:
        """Resolve (or create) a layer by name.

        Args:
            options: Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        ...

    def layer_handle(self, *args: object, **kwargs: object) -> int:
        """Resolve (or create) a layer by name.

        Returns:
            The layer handle
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._api.layer_handle(LayerHandleRequest(**to_kwargs(options))).layer

    @overload
    def load_beatmap(self, text: str) -> LoadBeatmapResult:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Args:
            text: The text payload.

        Returns:
            A summary of the loaded beatmap
        """
        ...

    @overload
    def load_beatmap(self, options: TextOptions) -> LoadBeatmapResult:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            A summary of the loaded beatmap
        """
        ...

    def load_beatmap(self, *args: object, **kwargs: object) -> LoadBeatmapResult:
        """A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            A summary of the loaded beatmap
        """
        options = args[0] if args and isinstance(args[0], TextOptions) else TextOptions(*args, **kwargs)
        return self._api.load_beatmap(TextRequest(**to_kwargs(options)))

    @overload
    def random(self, max: float, min: float) -> float:
        """A deterministic random request.

        Args:
            max: The exclusive upper bound.
            min: The inclusive lower bound.

        Returns:
            A deterministic random value
        """
        ...

    @overload
    def random(self, options: RandomOptions) -> float:
        """A deterministic random request.

        Args:
            options: A deterministic random request.

        Returns:
            A deterministic random value
        """
        ...

    def random(self, *args: object, **kwargs: object) -> float:
        """A deterministic random request.

        Returns:
            A deterministic random value
        """
        options = args[0] if args and isinstance(args[0], RandomOptions) else RandomOptions(*args, **kwargs)
        return self._api.random(RandomRequest(**to_kwargs(options))).value

    def rollback_transaction(self) -> bool:
        """Calls the Generator.rollbackTransaction bridge operation.

        Returns:
            Whether a transaction was rolled back
        """
        return self._api.rollback_transaction().value

    def sprite_count(self) -> int:
        """Calls the Generator.spriteCount bridge operation.

        Returns:
            The storyboard sprite count
        """
        return self._api.sprite_count().sprite_count

    def storyboard(self) -> Storyboard:
        """Calls the Generator.storyboard bridge operation.

        Returns:
            The built storyboard model
        """
        return self._api.storyboard()

    @overload
    def timing_point_at(self, time: float) -> ControlPoint:
        """A time query.

        Args:
            time: The time in milliseconds.

        Returns:
            The active red timing point
        """
        ...

    @overload
    def timing_point_at(self, options: TimeOptions) -> ControlPoint:
        """A time query.

        Args:
            options: A time query.

        Returns:
            The active red timing point
        """
        ...

    def timing_point_at(self, *args: object, **kwargs: object) -> ControlPoint:
        """A time query.

        Returns:
            The active red timing point
        """
        options = args[0] if args and isinstance(args[0], TimeOptions) else TimeOptions(*args, **kwargs)
        return self._api.timing_point_at(TimeRequest(**to_kwargs(options)))
