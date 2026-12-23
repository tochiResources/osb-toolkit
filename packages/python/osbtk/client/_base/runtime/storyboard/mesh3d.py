from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.mesh3d_api import Mesh3dAPI
from osbtk.client._base.runtime.storyboard.sprite3d import Sprite3d as Sprite3dBase
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.effects.effect import Effect
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.api.storyboard.mesh3d_configure_request import Mesh3dConfigureRequest
from osbtk.models.storyboard.mesh3d_info import Mesh3dInfo
from osbtk.models.api.storyboard.mesh3d_rotation_flip_request import Mesh3dRotationFlipRequest
from osbtk.models.storyboard.mesh3d_state import Mesh3dState
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.api.storyboard.mesh_faces_result import MeshFacesResult
from osbtk.models.api.storyboard.mesh_materials_result import MeshMaterialsResult
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.api.storyboard.object3d_request import Object3dRequest
from osbtk.models.storyboard.object3d_state import Object3dState
from osbtk.models.api.storyboard.object3d_state_request import Object3dStateRequest
from osbtk.models.api.storyboard.object3d_time_request import Object3dTimeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.curve.point_list_result import PointListResult
from osbtk.models.storyboard.sorter_type import SorterType
from osbtk.models.core.vector3 import Vector3
from osbtk.api_client import ApiClient
from osbtk.client.options import Mesh3dConfigureOptions, Mesh3dRotationFlipOptions, Object3dStateOptions, Object3dTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Mesh3d(Sprite3dBase, ABC):
    """The osb_client `Mesh3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Mesh3dAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
        super().__init__(configuration, value, api)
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

    def __enter__(self) -> "Mesh3d":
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

    def configure(self, options: Mesh3dConfigureOptions) -> Mesh3dInfo:
        """Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Mesh3dAPI(self._configuration).configure(Mesh3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def faces_at(self, time: float) -> MeshFacesResult:
        """Return the 3d mesh's faces at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 3d mesh's faces at a time.
        """
        ...

    @overload
    def faces_at(self, options: Object3dTimeOptions) -> MeshFacesResult:
        """Return the 3d mesh's faces at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return the 3d mesh's faces at a time.
        """
        ...

    def faces_at(self, *args: object, **kwargs: object) -> MeshFacesResult:
        """Return the 3d mesh's faces at a time.

        Returns:
            Return the 3d mesh's faces at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Mesh3dAPI(self._configuration).faces_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    def info(self) -> Mesh3dInfo:
        """Return the 3d mesh's identity, transform and geometry information.

        Returns:
            Return the 3d mesh's identity, transform and geometry information.
        """
        return Mesh3dAPI(self._configuration).info(Object3dRequest(object=self._bind_value(Object3d, self._value)))

    @overload
    def materials_at(self, time: float) -> MeshMaterialsResult:
        """Return the 3d mesh's material map at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 3d mesh's material map at a time.
        """
        ...

    @overload
    def materials_at(self, options: Object3dTimeOptions) -> MeshMaterialsResult:
        """Return the 3d mesh's material map at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return the 3d mesh's material map at a time.
        """
        ...

    def materials_at(self, *args: object, **kwargs: object) -> MeshMaterialsResult:
        """Return the 3d mesh's material map at a time.

        Returns:
            Return the 3d mesh's material map at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Mesh3dAPI(self._configuration).materials_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def points_at(self, time: float) -> PointListResult:
        """Sample the 3d mesh's points at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d mesh's points at a time.
        """
        ...

    @overload
    def points_at(self, options: Object3dTimeOptions) -> PointListResult:
        """Sample the 3d mesh's points at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d mesh's points at a time.
        """
        ...

    def points_at(self, *args: object, **kwargs: object) -> PointListResult:
        """Sample the 3d mesh's points at a time.

        Returns:
            Sample the 3d mesh's points at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Mesh3dAPI(self._configuration).points_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotation_flip(self, state: Object3dState) -> Object3dState:
        """Flip the rotation of a 3d mesh state.

        Args:
            state: The state to update.

        Returns:
            Flip the rotation of a 3d mesh state.
        """
        ...

    @overload
    def rotation_flip(self, state: Object3dState, *, flip: Optional[bool] = None) -> Object3dState:
        """Flip the rotation of a 3d mesh state.

        Args:
            state: The state to update.

        Returns:
            Flip the rotation of a 3d mesh state.
        """
        ...

    @overload
    def rotation_flip(self, options: Mesh3dRotationFlipOptions) -> Object3dState:
        """Flip the rotation of a 3d mesh state.

        Args:
            options: A request to reflect a 3D mesh state across its local axes.

        Returns:
            Flip the rotation of a 3d mesh state.
        """
        ...

    def rotation_flip(self, *args: object, **kwargs: object) -> Object3dState:
        """Flip the rotation of a 3d mesh state.

        Returns:
            Flip the rotation of a 3d mesh state.
        """
        options = args[0] if args and isinstance(args[0], Mesh3dRotationFlipOptions) else Mesh3dRotationFlipOptions(*args, **kwargs)
        return Mesh3dAPI(self._configuration).rotation_flip(Mesh3dRotationFlipRequest(**to_kwargs(options)))

    @overload
    def state_at(self, time: float) -> Mesh3dState:
        """Sample the 3d mesh's full sprite and mesh state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d mesh's full sprite and mesh state at a time.
        """
        ...

    @overload
    def state_at(self, options: Object3dStateOptions) -> Mesh3dState:
        """Sample the 3d mesh's full sprite and mesh state at a time.

        Args:
            options: A request to sample a 3D node.

        Returns:
            Sample the 3d mesh's full sprite and mesh state at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Mesh3dState:
        """Sample the 3d mesh's full sprite and mesh state at a time.

        Returns:
            Sample the 3d mesh's full sprite and mesh state at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dStateOptions) else Object3dStateOptions(*args, **kwargs)
        return Mesh3dAPI(self._configuration).state_at(Object3dStateRequest(**to_kwargs(options), node=self._bind_value(Node3d, self._value)))

    @overload
    def vertices_at(self, time: float) -> List[Vector3]:
        """Sample the 3d mesh's vertices at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d mesh's vertices at a time.
        """
        ...

    @overload
    def vertices_at(self, options: Object3dTimeOptions) -> List[Vector3]:
        """Sample the 3d mesh's vertices at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d mesh's vertices at a time.
        """
        ...

    def vertices_at(self, *args: object, **kwargs: object) -> List[Vector3]:
        """Sample the 3d mesh's vertices at a time.

        Returns:
            Sample the 3d mesh's vertices at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Mesh3dAPI(self._configuration).vertices_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value
