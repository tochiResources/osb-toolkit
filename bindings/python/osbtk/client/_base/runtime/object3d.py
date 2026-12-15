from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.object3d_api import Object3dAPI
from ....models.node3d_add_child_request import Node3dAddChildRequest
from ....models.node3d_input import Node3dInput
from ....models.obj_parse_options_input import ObjParseOptionsInput
from ....models.object3d_rotation_flip_request import Object3dRotationFlipRequest
from ....models.object3d_state import Object3dState
from ....models.object3d_state_request import Object3dStateRequest
from ....models.parse_bytes_request import ParseBytesRequest
from ....models.parse_obj_request import ParseObjRequest
from ....client_support import Disposable
from ...options import Node3dAddChildOptions, Object3dRotationFlipOptions, Object3dStateOptions, ParseBytesOptions, ParseObjOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Object3d(Disposable, ABC):
    """The osb_client `Object3d` abstract base client."""

    def __init__(self, api: Object3dAPI) -> None:
        """Binds this client to its generated API client."""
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

    def __enter__(self) -> "Object3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def add_child(self, child: Node3dInput, node: Node3dInput) -> Node3dInput:
        """Append a child to a 3D object node and return the updated node.

        Args:
            child: The child to append.
            node: The node to update.

        Returns:
            The updated 3D node
        """
        ...

    @overload
    def add_child(self, options: Node3dAddChildOptions) -> Node3dInput:
        """Append a child to a 3D object node and return the updated node.

        Args:
            options: Append a child node to a 3D group node and return the updated node.

        Returns:
            The updated 3D node
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Node3dInput:
        """Append a child to a 3D object node and return the updated node.

        Returns:
            The updated 3D node
        """
        options = args[0] if args and isinstance(args[0], Node3dAddChildOptions) else Node3dAddChildOptions(*args, **kwargs)
        return self._api.add_child(Node3dAddChildRequest(**to_kwargs(options)))

    @overload
    def parse_gltf(self, bytes: List[int]) -> Node3dInput:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Args:
            bytes: The file bytes.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    def parse_gltf(self, bytes: List[int], parseOptions: Optional[ObjParseOptionsInput]) -> Node3dInput:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Args:
            bytes: The file bytes.
            parseOptions: Parsing/material options.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    def parse_gltf(self, options: ParseBytesOptions) -> Node3dInput:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Args:
            options: A binary STL/GLB parsing request.

        Returns:
            The parsed mesh node
        """
        ...

    def parse_gltf(self, *args: object, **kwargs: object) -> Node3dInput:
        """Parse a glTF binary or text mesh into a 3D mesh node.

        Returns:
            The parsed mesh node
        """
        options = args[0] if args and isinstance(args[0], ParseBytesOptions) else ParseBytesOptions(*args, **kwargs)
        return self._api.parse_gltf(ParseBytesRequest(**to_kwargs(options)))

    @overload
    def parse_obj(self, text: str) -> Node3dInput:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Args:
            text: The OBJ text.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    def parse_obj(self, text: str, parseOptions: Optional[ObjParseOptionsInput]) -> Node3dInput:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Args:
            text: The OBJ text.
            parseOptions: Parsing/material options.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    def parse_obj(self, options: ParseObjOptions) -> Node3dInput:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Args:
            options: A text-based OBJ parsing request.

        Returns:
            The parsed mesh node
        """
        ...

    def parse_obj(self, *args: object, **kwargs: object) -> Node3dInput:
        """Parse Wavefront OBJ text into a 3D mesh node.

        Returns:
            The parsed mesh node
        """
        options = args[0] if args and isinstance(args[0], ParseObjOptions) else ParseObjOptions(*args, **kwargs)
        return self._api.parse_obj(ParseObjRequest(**to_kwargs(options)))

    @overload
    def parse_stl(self, bytes: List[int]) -> Node3dInput:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Args:
            bytes: The file bytes.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    def parse_stl(self, bytes: List[int], parseOptions: Optional[ObjParseOptionsInput]) -> Node3dInput:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Args:
            bytes: The file bytes.
            parseOptions: Parsing/material options.

        Returns:
            The parsed mesh node
        """
        ...

    @overload
    def parse_stl(self, options: ParseBytesOptions) -> Node3dInput:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Args:
            options: A binary STL/GLB parsing request.

        Returns:
            The parsed mesh node
        """
        ...

    def parse_stl(self, *args: object, **kwargs: object) -> Node3dInput:
        """Parse binary or text STL mesh data into a 3D mesh node.

        Returns:
            The parsed mesh node
        """
        options = args[0] if args and isinstance(args[0], ParseBytesOptions) else ParseBytesOptions(*args, **kwargs)
        return self._api.parse_stl(ParseBytesRequest(**to_kwargs(options)))

    @overload
    def rotation_flip(self, state: Object3dState) -> Object3dState:
        """Apply a rotation-flip operation to a sampled 3D object state.

        Args:
            state: The state to update.

        Returns:
            The updated 3D object state
        """
        ...

    @overload
    def rotation_flip(self, state: Object3dState, flip: Optional[bool]) -> Object3dState:
        """Apply a rotation-flip operation to a sampled 3D object state.

        Args:
            state: The state to update.
            flip: Whether to negate the rotation.

        Returns:
            The updated 3D object state
        """
        ...

    @overload
    def rotation_flip(self, options: Object3dRotationFlipOptions) -> Object3dState:
        """Apply a rotation-flip operation to a sampled 3D object state.

        Args:
            options: An `Object3d.rotationFlip` request: optionally negates a state's rotation.

        Returns:
            The updated 3D object state
        """
        ...

    def rotation_flip(self, *args: object, **kwargs: object) -> Object3dState:
        """Apply a rotation-flip operation to a sampled 3D object state.

        Returns:
            The updated 3D object state
        """
        options = args[0] if args and isinstance(args[0], Object3dRotationFlipOptions) else Object3dRotationFlipOptions(*args, **kwargs)
        return self._api.rotation_flip(Object3dRotationFlipRequest(**to_kwargs(options)))

    @overload
    def state_at(self, node: Node3dInput, time: float) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Args:
            node: The node to sample.
            time: The sample time in milliseconds.

        Returns:
            The sampled 3D object state
        """
        ...

    @overload
    def state_at(self, options: Object3dStateOptions) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Args:
            options: A request to sample a 3D node.

        Returns:
            The sampled 3D object state
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Returns:
            The sampled 3D object state
        """
        options = args[0] if args and isinstance(args[0], Object3dStateOptions) else Object3dStateOptions(*args, **kwargs)
        return self._api.state_at(Object3dStateRequest(**to_kwargs(options)))
