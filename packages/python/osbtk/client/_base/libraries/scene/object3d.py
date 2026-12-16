from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.object3d_api import Object3dAPI
from osbtk.models.scene.node3d import Node3d
from osbtk.models.api.scene.node3d_add_child_request import Node3dAddChildRequest
from osbtk.models.api.scene.node3d_add_children_request import Node3dAddChildrenRequest
from osbtk.models.scene.node3d_child import Node3dChild
from osbtk.models.parsing.obj_parse_options import ObjParseOptions
from osbtk.models.api.scene.object3d_rotation_flip_request import Object3dRotationFlipRequest
from osbtk.models.scene.object3d_state import Object3dState
from osbtk.models.api.scene.object3d_state_request import Object3dStateRequest
from osbtk.models.api.parsing.parse_bytes_request import ParseBytesRequest
from osbtk.models.api.parsing.parse_obj_request import ParseObjRequest
from osbtk.client.options import Node3dAddChildOptions, Node3dAddChildrenOptions, Object3dRotationFlipOptions, Object3dStateOptions, ParseBytesOptions, ParseObjOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Object3d(ABC):
    """The stateless osb_client `Object3d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Object3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Object3dAPI:
        """Returns the generated `Object3d` API bound to the stateless native bridge."""
        return Object3dAPI(cls._configuration())

    @overload
    @classmethod
    def add_child(cls, child: Union[StoryboardSprite, StoryboardLayer, Node3d], node: Node3d) -> Node3d:
        """Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.

        Args:
            child: The child node, storyboard sprite or storyboard layer/group to append.
            node: The node to update.

        Returns:
            The updated 3D node
        """
        ...

    @overload
    @classmethod
    def add_child(cls, options: Node3dAddChildOptions) -> Node3d:
        """Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.

        Args:
            options: Append a child node, sprite or sprite group to a 3D group node and return the updated node.

        Returns:
            The updated 3D node
        """
        ...

    @classmethod
    def add_child(cls, *args: object, **kwargs: object) -> Node3d:
        """Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.

        Returns:
            The updated 3D node
        """
        options = args[0] if args and isinstance(args[0], Node3dAddChildOptions) else Node3dAddChildOptions(*args, **kwargs)
        return Object3dAPI(cls._configuration()).add_child(Node3dAddChildRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_children(cls, children: List[Union[StoryboardSprite, StoryboardLayer, Node3d]], node: Node3d) -> Node3d:
        """Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.

        Args:
            children: The child nodes, storyboard sprites and storyboard layers/groups to append.
            node: The node to update.

        Returns:
            The updated 3D node with all children appended
        """
        ...

    @overload
    @classmethod
    def add_children(cls, options: Node3dAddChildrenOptions) -> Node3d:
        """Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.

        Args:
            options: Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.

        Returns:
            The updated 3D node with all children appended
        """
        ...

    @classmethod
    def add_children(cls, *args: object, **kwargs: object) -> Node3d:
        """Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.

        Returns:
            The updated 3D node with all children appended
        """
        options = args[0] if args and isinstance(args[0], Node3dAddChildrenOptions) else Node3dAddChildrenOptions(*args, **kwargs)
        return Object3dAPI(cls._configuration()).add_children(Node3dAddChildrenRequest(**to_kwargs(options)))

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
    def parse_gltf(cls, bytes: List[int], parseOptions: Optional[ObjParseOptions]) -> Node3d:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Args:
            bytes: The file bytes.
            parseOptions: Parsing/material options.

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
        return Object3dAPI(cls._configuration()).parse_gltf(ParseBytesRequest(**to_kwargs(options)))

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
    def parse_obj(cls, text: str, parseOptions: Optional[ObjParseOptions]) -> Node3d:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Args:
            text: The OBJ text.
            parseOptions: Parsing/material options.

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
        return Object3dAPI(cls._configuration()).parse_obj(ParseObjRequest(**to_kwargs(options)))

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
    def parse_stl(cls, bytes: List[int], parseOptions: Optional[ObjParseOptions]) -> Node3d:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Args:
            bytes: The file bytes.
            parseOptions: Parsing/material options.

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
        return Object3dAPI(cls._configuration()).parse_stl(ParseBytesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def rotation_flip(cls, state: Object3dState) -> Object3dState:
        """Apply a rotation-flip operation to a sampled 3D object state.

        Args:
            state: The state to update.

        Returns:
            The updated 3D object state
        """
        ...

    @overload
    @classmethod
    def rotation_flip(cls, state: Object3dState, flip: Optional[bool]) -> Object3dState:
        """Apply a rotation-flip operation to a sampled 3D object state.

        Args:
            state: The state to update.
            flip: Whether to negate the rotation.

        Returns:
            The updated 3D object state
        """
        ...

    @overload
    @classmethod
    def rotation_flip(cls, options: Object3dRotationFlipOptions) -> Object3dState:
        """Apply a rotation-flip operation to a sampled 3D object state.

        Args:
            options: An `Object3d.rotationFlip` request: optionally negates a state's rotation.

        Returns:
            The updated 3D object state
        """
        ...

    @classmethod
    def rotation_flip(cls, *args: object, **kwargs: object) -> Object3dState:
        """Apply a rotation-flip operation to a sampled 3D object state.

        Returns:
            The updated 3D object state
        """
        options = args[0] if args and isinstance(args[0], Object3dRotationFlipOptions) else Object3dRotationFlipOptions(*args, **kwargs)
        return Object3dAPI(cls._configuration()).rotation_flip(Object3dRotationFlipRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def state_at(cls, node: Node3d, time: float) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Args:
            node: The node to sample.
            time: The sample time in milliseconds.

        Returns:
            The sampled 3D object state
        """
        ...

    @overload
    @classmethod
    def state_at(cls, options: Object3dStateOptions) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Args:
            options: A request to sample a 3D node.

        Returns:
            The sampled 3D object state
        """
        ...

    @classmethod
    def state_at(cls, *args: object, **kwargs: object) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Returns:
            The sampled 3D object state
        """
        options = args[0] if args and isinstance(args[0], Object3dStateOptions) else Object3dStateOptions(*args, **kwargs)
        return Object3dAPI(cls._configuration()).state_at(Object3dStateRequest(**to_kwargs(options)))
