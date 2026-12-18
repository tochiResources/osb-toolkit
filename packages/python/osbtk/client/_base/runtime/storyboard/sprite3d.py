from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.sprite3d_api import Sprite3dAPI
from osbtk.client._base.runtime.storyboard.node3d import Node3d as Node3dBase
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.io.export_settings import ExportSettings
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.api.storyboard.object3d_additive_request import Object3dAdditiveRequest
from osbtk.models.api.storyboard.object3d_request import Object3dRequest
from osbtk.models.api.storyboard.object3d_state_request import Object3dStateRequest
from osbtk.models.api.storyboard.object3d_time_request import Object3dTimeRequest
from osbtk.models.api.storyboard.object3d_write_osb_request import Object3dWriteOsbRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.storyboard.sorter_type import SorterType
from osbtk.models.api.storyboard.sprite3d_configure_request import Sprite3dConfigureRequest
from osbtk.models.storyboard.sprite3d_info import Sprite3dInfo
from osbtk.models.storyboard.sprite3d_state import Sprite3dState
from osbtk.models.core.vector3 import Vector3
from osbtk.api_client import ApiClient
from osbtk.client.options import Object3dAdditiveOptions, Object3dStateOptions, Object3dTimeOptions, Object3dWriteOsbOptions, Sprite3dConfigureOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Sprite3d(Node3dBase, ABC):
    """The osb_client `Sprite3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Sprite3dAPI) -> None:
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

    def __enter__(self) -> "Sprite3d":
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

    @overload
    def additive(self) -> None:
        """Apply an additive-blend command to the 3d sprite.

        Returns:
            Apply an additive-blend command to the 3d sprite.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Apply an additive-blend command to the 3d sprite.

        Args:
            easing: The easing function.

        Returns:
            Apply an additive-blend command to the 3d sprite.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Apply an additive-blend command to the 3d sprite.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Apply an additive-blend command to the 3d sprite.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Apply an additive-blend command to the 3d sprite.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Apply an additive-blend command to the 3d sprite.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], additive: Optional[bool]) -> None:
        """Apply an additive-blend command to the 3d sprite.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            additive: Whether additive blending is enabled.

        Returns:
            Apply an additive-blend command to the 3d sprite.
        """
        ...

    @overload
    def additive(self, options: Object3dAdditiveOptions) -> None:
        """Apply an additive-blend command to the 3d sprite.

        Args:
            options: An additive-blend mutation request for a 3D sprite.

        Returns:
            Apply an additive-blend command to the 3d sprite.
        """
        ...

    def additive(self, *args: object, **kwargs: object) -> None:
        """Apply an additive-blend command to the 3d sprite.

        Returns:
            Apply an additive-blend command to the 3d sprite.
        """
        options = args[0] if args and isinstance(args[0], Object3dAdditiveOptions) else Object3dAdditiveOptions(*args, **kwargs)
        Sprite3dAPI(self._configuration).additive(Object3dAdditiveRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def additive_at(self, time: float) -> bool:
        """Return whether the 3d sprite is additive at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return whether the 3d sprite is additive at a time.
        """
        ...

    @overload
    def additive_at(self, options: Object3dTimeOptions) -> bool:
        """Return whether the 3d sprite is additive at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return whether the 3d sprite is additive at a time.
        """
        ...

    def additive_at(self, *args: object, **kwargs: object) -> bool:
        """Return whether the 3d sprite is additive at a time.

        Returns:
            Return whether the 3d sprite is additive at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Sprite3dAPI(self._configuration).additive_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    def configure(self, options: Sprite3dConfigureOptions) -> Sprite3dInfo:
        """Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Sprite3dAPI(self._configuration).configure(Sprite3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def dof_at(self, time: float) -> DOFSpriteInfo:
        """Return the 3d sprite's depth-of-field fallback information at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 3d sprite's depth-of-field fallback information at a time.
        """
        ...

    @overload
    def dof_at(self, options: Object3dTimeOptions) -> DOFSpriteInfo:
        """Return the 3d sprite's depth-of-field fallback information at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return the 3d sprite's depth-of-field fallback information at a time.
        """
        ...

    def dof_at(self, *args: object, **kwargs: object) -> DOFSpriteInfo:
        """Return the 3d sprite's depth-of-field fallback information at a time.

        Returns:
            Return the 3d sprite's depth-of-field fallback information at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Sprite3dAPI(self._configuration).dof_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    def info(self) -> Sprite3dInfo:
        """Return the 3d sprite's identity, transform, texture and fallback information.

        Returns:
            Return the 3d sprite's identity, transform, texture and fallback information.
        """
        return Sprite3dAPI(self._configuration).info(Object3dRequest(object=self._bind_value(Object3d, self._value)))

    @overload
    def lod_at(self, time: float) -> LODSpriteInfo:
        """Return the 3d sprite's level-of-detail fallback information at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 3d sprite's level-of-detail fallback information at a time.
        """
        ...

    @overload
    def lod_at(self, options: Object3dTimeOptions) -> LODSpriteInfo:
        """Return the 3d sprite's level-of-detail fallback information at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return the 3d sprite's level-of-detail fallback information at a time.
        """
        ...

    def lod_at(self, *args: object, **kwargs: object) -> LODSpriteInfo:
        """Return the 3d sprite's level-of-detail fallback information at a time.

        Returns:
            Return the 3d sprite's level-of-detail fallback information at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Sprite3dAPI(self._configuration).lod_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def state_at(self, time: float) -> Sprite3dState:
        """Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
        """
        ...

    @overload
    def state_at(self, options: Object3dStateOptions) -> Sprite3dState:
        """Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.

        Args:
            options: A request to sample a 3D node.

        Returns:
            Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Sprite3dState:
        """Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.

        Returns:
            Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dStateOptions) else Object3dStateOptions(*args, **kwargs)
        return Sprite3dAPI(self._configuration).state_at(Object3dStateRequest(**to_kwargs(options), node=self._bind_value(Node3d, self._value)))

    @overload
    def texture_path_at(self, time: float) -> str:
        """Return the 3d sprite's active texture path at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 3d sprite's active texture path at a time.
        """
        ...

    @overload
    def texture_path_at(self, options: Object3dTimeOptions) -> str:
        """Return the 3d sprite's active texture path at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return the 3d sprite's active texture path at a time.
        """
        ...

    def texture_path_at(self, *args: object, **kwargs: object) -> str:
        """Return the 3d sprite's active texture path at a time.

        Returns:
            Return the 3d sprite's active texture path at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Sprite3dAPI(self._configuration).texture_path_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def write_osb(self) -> str:
        """Write the 3d sprite as .osb text.

        Returns:
            Write the 3d sprite as .osb text.
        """
        ...

    @overload
    def write_osb(self, exportSettings: Optional[ExportSettings]) -> str:
        """Write the 3d sprite as .osb text.

        Args:
            exportSettings: Optional writer/export settings.

        Returns:
            Write the 3d sprite as .osb text.
        """
        ...

    @overload
    def write_osb(self, options: Object3dWriteOsbOptions) -> str:
        """Write the 3d sprite as .osb text.

        Args:
            options: A `.osb` write request for a 3D object.

        Returns:
            Write the 3d sprite as .osb text.
        """
        ...

    def write_osb(self, *args: object, **kwargs: object) -> str:
        """Write the 3d sprite as .osb text.

        Returns:
            Write the 3d sprite as .osb text.
        """
        options = args[0] if args and isinstance(args[0], Object3dWriteOsbOptions) else Object3dWriteOsbOptions(*args, **kwargs)
        return Sprite3dAPI(self._configuration).write_osb(Object3dWriteOsbRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value
