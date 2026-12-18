from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.storyboard_object_scene2d_api import StoryboardObjectScene2dAPI
from osbtk.client._base.runtime.storyboard.object2d import Object2d as Object2dBase
from osbtk.models.api.storyboard.layer_handle_request import LayerHandleRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.api_client import ApiClient
from osbtk.client.options import LayerHandleOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class StoryboardObjectScene2d(Object2dBase, ABC):
    """The osb_client `StoryboardObjectScene2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: StoryboardObjectScene2dAPI) -> None:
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

    def __enter__(self) -> "StoryboardObjectScene2d":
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
    def get_layer2d(self) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    @overload
    def get_layer2d(self, name: Optional[str]) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    @overload
    def get_layer2d(self, name: Optional[str], osbLayer: Optional[OsbLayer]) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.
            osbLayer: The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    @overload
    def get_layer2d(self, name: Optional[str], osbLayer: Optional[OsbLayer], *, index: Optional[int] = None) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.
            osbLayer: The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    @overload
    def get_layer2d(self, options: LayerHandleOptions) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Args:
            options: Resolve or create a layer by name or index.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        ...

    def get_layer2d(self, *args: object, **kwargs: object) -> Layer2d:
        """Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._create_value_client("Layer2d", StoryboardObjectScene2dAPI(self._configuration).get_layer2d(LayerHandleRequest(**to_kwargs(options))))

    @overload
    def get_layer3d(self) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    @overload
    def get_layer3d(self, name: Optional[str]) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    @overload
    def get_layer3d(self, name: Optional[str], osbLayer: Optional[OsbLayer]) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.
            osbLayer: The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    @overload
    def get_layer3d(self, name: Optional[str], osbLayer: Optional[OsbLayer], *, index: Optional[int] = None) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Args:
            name: The layer name. When supplied without an index, the layer is created on first use.
            osbLayer: The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    @overload
    def get_layer3d(self, options: LayerHandleOptions) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Args:
            options: Resolve or create a layer by name or index.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        ...

    def get_layer3d(self, *args: object, **kwargs: object) -> Layer3d:
        """Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

        Returns:
            Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
        """
        options = args[0] if args and isinstance(args[0], LayerHandleOptions) else LayerHandleOptions(*args, **kwargs)
        return self._create_value_client("Layer3d", StoryboardObjectScene2dAPI(self._configuration).get_layer3d(LayerHandleRequest(**to_kwargs(options))))
