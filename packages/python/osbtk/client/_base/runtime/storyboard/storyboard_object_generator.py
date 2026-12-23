from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.storyboard_object_generator_api import StoryboardObjectGeneratorAPI
from osbtk.models.api.effects.effect_layer_create_request import EffectLayerCreateRequest
from osbtk.models.api.storyboard.layer_handle_request import LayerHandleRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import EffectLayerCreateOptions, LayerHandleOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from osbtk.client.runtime.storyboard.effect_layer import EffectLayer


class StoryboardObjectGenerator(Disposable, ABC):
    """The osb_client `StoryboardObjectGenerator` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: StoryboardObjectGeneratorAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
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

    def __enter__(self) -> "StoryboardObjectGenerator":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @abstractmethod
    def _create_effect_layer_client(self, handle: int) -> EffectLayer:
        """Creates the public effect-layer client for a layer handle."""

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        raise RuntimeError(f"Unsupported runtime value client: {tag}")

    @staticmethod
    def _bind_value(model: Any, value: Any) -> Any:
        """Coerces the bound runtime value model to a request property model."""
        if isinstance(value, model):
            return value
        data = value.to_dict() if hasattr(value, "to_dict") else value
        return model.from_dict(data)

    @overload
    def create_effect_layer(self) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
        """
        ...

    @overload
    def create_effect_layer(self, index: Optional[int]) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
        """
        ...

    @overload
    def create_effect_layer(self, index: Optional[int], *, name: Optional[str] = None, osbLayer: Optional[OsbLayer] = None) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
        """
        ...

    @overload
    def create_effect_layer(self, options: EffectLayerCreateOptions) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).

        Args:
            options: Create an effect layer (or resolve an existing layer bound to the effect-layer model).

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
        """
        ...

    def create_effect_layer(self, *args: object, **kwargs: object) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
        """
        options = args[0] if args and isinstance(args[0], EffectLayerCreateOptions) else EffectLayerCreateOptions(*args, **kwargs)
        handle = StoryboardObjectGeneratorAPI(self._configuration).create_effect_layer(EffectLayerCreateRequest(**to_kwargs(options)))
        return self._create_effect_layer_client(handle.layer)

    @overload
    def create_effect_layer2d(self) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        ...

    @overload
    def create_effect_layer2d(self, index: Optional[int]) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        ...

    @overload
    def create_effect_layer2d(self, index: Optional[int], *, name: Optional[str] = None, osbLayer: Optional[OsbLayer] = None) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        ...

    @overload
    def create_effect_layer2d(self, options: EffectLayerCreateOptions) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Args:
            options: Create an effect layer (or resolve an existing layer bound to the effect-layer model).

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        ...

    def create_effect_layer2d(self, *args: object, **kwargs: object) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerCreateOptions) else EffectLayerCreateOptions(*args, **kwargs)
        return self._create_value_client("EffectLayer2d", StoryboardObjectGeneratorAPI(self._configuration).create_effect_layer2d(EffectLayerCreateRequest(**to_kwargs(options))))

    @overload
    def create_effect_layer3d(self) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        ...

    @overload
    def create_effect_layer3d(self, index: Optional[int]) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        ...

    @overload
    def create_effect_layer3d(self, index: Optional[int], *, name: Optional[str] = None, osbLayer: Optional[OsbLayer] = None) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        ...

    @overload
    def create_effect_layer3d(self, options: EffectLayerCreateOptions) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Args:
            options: Create an effect layer (or resolve an existing layer bound to the effect-layer model).

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        ...

    def create_effect_layer3d(self, *args: object, **kwargs: object) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerCreateOptions) else EffectLayerCreateOptions(*args, **kwargs)
        return self._create_value_client("EffectLayer3d", StoryboardObjectGeneratorAPI(self._configuration).create_effect_layer3d(EffectLayerCreateRequest(**to_kwargs(options))))

    @overload
    def get_effect_layer(self) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model.
        """
        ...

    @overload
    def get_effect_layer(self, index: Optional[int]) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model.
        """
        ...

    @overload
    def get_effect_layer(self, index: Optional[int], *, name: Optional[str] = None, osbLayer: Optional[OsbLayer] = None) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model.
        """
        ...

    @overload
    def get_effect_layer(self, options: EffectLayerCreateOptions) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model.

        Args:
            options: Create an effect layer (or resolve an existing layer bound to the effect-layer model).

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model.
        """
        ...

    def get_effect_layer(self, *args: object, **kwargs: object) -> EffectLayer:
        """Resolve or create a storyboard layer and bind it to the effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the effect-layer model.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerCreateOptions) else EffectLayerCreateOptions(*args, **kwargs)
        handle = StoryboardObjectGeneratorAPI(self._configuration).get_effect_layer(EffectLayerCreateRequest(**to_kwargs(options)))
        return self._create_effect_layer_client(handle.layer)

    @overload
    def get_effect_layer2d(self) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        ...

    @overload
    def get_effect_layer2d(self, index: Optional[int]) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        ...

    @overload
    def get_effect_layer2d(self, index: Optional[int], *, name: Optional[str] = None, osbLayer: Optional[OsbLayer] = None) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        ...

    @overload
    def get_effect_layer2d(self, options: EffectLayerCreateOptions) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Args:
            options: Create an effect layer (or resolve an existing layer bound to the effect-layer model).

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        ...

    def get_effect_layer2d(self, *args: object, **kwargs: object) -> EffectLayer2d:
        """Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerCreateOptions) else EffectLayerCreateOptions(*args, **kwargs)
        return self._create_value_client("EffectLayer2d", StoryboardObjectGeneratorAPI(self._configuration).get_effect_layer2d(EffectLayerCreateRequest(**to_kwargs(options))))

    @overload
    def get_effect_layer3d(self) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        ...

    @overload
    def get_effect_layer3d(self, index: Optional[int]) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        ...

    @overload
    def get_effect_layer3d(self, index: Optional[int], *, name: Optional[str] = None, osbLayer: Optional[OsbLayer] = None) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Args:
            index: The layer index to look up.

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        ...

    @overload
    def get_effect_layer3d(self, options: EffectLayerCreateOptions) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Args:
            options: Create an effect layer (or resolve an existing layer bound to the effect-layer model).

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        ...

    def get_effect_layer3d(self, *args: object, **kwargs: object) -> EffectLayer3d:
        """Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

        Returns:
            Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerCreateOptions) else EffectLayerCreateOptions(*args, **kwargs)
        return self._create_value_client("EffectLayer3d", StoryboardObjectGeneratorAPI(self._configuration).get_effect_layer3d(EffectLayerCreateRequest(**to_kwargs(options))))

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
        return self._create_value_client("Layer2d", StoryboardObjectGeneratorAPI(self._configuration).get_layer2d(LayerHandleRequest(**to_kwargs(options))))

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
        return self._create_value_client("Layer3d", StoryboardObjectGeneratorAPI(self._configuration).get_layer3d(LayerHandleRequest(**to_kwargs(options))))
