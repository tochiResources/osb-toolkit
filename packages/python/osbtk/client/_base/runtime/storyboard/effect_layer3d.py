from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.effect_layer3d_api import EffectLayer3dAPI
from osbtk.client._base.runtime.storyboard.layer3d import Layer3d as Layer3dBase
from osbtk.models.effects.effect import Effect
from osbtk.models.api.effects.effect_layer3d_add_effects_request import EffectLayer3dAddEffectsRequest
from osbtk.models.api.effects.effect_layer3d_add_request import EffectLayer3dAddRequest
from osbtk.models.api.effects.effect_layer3d_get_effects_request import EffectLayer3dGetEffectsRequest
from osbtk.models.api.effects.effect_layer3d_get_request import EffectLayer3dGetRequest
from osbtk.models.api.effects.effect_layer3d_remove_effects_request import EffectLayer3dRemoveEffectsRequest
from osbtk.models.api.effects.effect_layer3d_remove_request import EffectLayer3dRemoveRequest
from osbtk.models.api.effects.effects_result import EffectsResult
from osbtk.models.storyboard.layer3d import Layer3d
from osbtk.api_client import ApiClient
from osbtk.client.options import EffectLayer3dAddEffectsOptions, EffectLayer3dAddOptions, EffectLayer3dGetOptions, EffectLayer3dRemoveEffectsOptions, EffectLayer3dRemoveOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class EffectLayer3d(Layer3dBase, ABC):
    """The osb_client `EffectLayer3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: EffectLayer3dAPI) -> None:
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

    def __enter__(self) -> "EffectLayer3d":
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
    def add_effect(self, effect: Effect) -> Effect:
        """Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.

        Args:
            effect: The effect to add.

        Returns:
            Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
        """
        ...

    @overload
    def add_effect(self, effect: Effect, *, index: Optional[int] = None) -> Effect:
        """Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.

        Args:
            effect: The effect to add.

        Returns:
            Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
        """
        ...

    @overload
    def add_effect(self, options: EffectLayer3dAddOptions) -> Effect:
        """Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.

        Args:
            options: Add one effect to a 3D layer (`EffectLayer3d.addEffect`).

        Returns:
            Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
        """
        ...

    def add_effect(self, *args: object, **kwargs: object) -> Effect:
        """Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.

        Returns:
            Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer3dAddOptions) else EffectLayer3dAddOptions(*args, **kwargs)
        return EffectLayer3dAPI(self._configuration).add_effect(EffectLayer3dAddRequest(**to_kwargs(options), layer=self._bind_value(Layer3d, self._value)))

    @overload
    def add_effects(self, effects: List[Effect]) -> EffectsResult:
        """Add several effects to a 3D effect layer and return its effects.

        Args:
            effects: The effects to add.

        Returns:
            Add several effects to a 3D effect layer and return its effects.
        """
        ...

    @overload
    def add_effects(self, options: EffectLayer3dAddEffectsOptions) -> EffectsResult:
        """Add several effects to a 3D effect layer and return its effects.

        Args:
            options: Add several effects to a 3D layer (`EffectLayer3d.addEffects`).

        Returns:
            Add several effects to a 3D effect layer and return its effects.
        """
        ...

    def add_effects(self, *args: object, **kwargs: object) -> EffectsResult:
        """Add several effects to a 3D effect layer and return its effects.

        Returns:
            Add several effects to a 3D effect layer and return its effects.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer3dAddEffectsOptions) else EffectLayer3dAddEffectsOptions(*args, **kwargs)
        return EffectLayer3dAPI(self._configuration).add_effects(EffectLayer3dAddEffectsRequest(**to_kwargs(options), layer=self._bind_value(Layer3d, self._value)))

    @overload
    def get_effect(self, index: int) -> Effect:
        """Look up one effect on a 3D effect layer by index.

        Args:
            index: The effect index to look up.

        Returns:
            Look up one effect on a 3D effect layer by index.
        """
        ...

    @overload
    def get_effect(self, options: EffectLayer3dGetOptions) -> Effect:
        """Look up one effect on a 3D effect layer by index.

        Args:
            options: Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).

        Returns:
            Look up one effect on a 3D effect layer by index.
        """
        ...

    def get_effect(self, *args: object, **kwargs: object) -> Effect:
        """Look up one effect on a 3D effect layer by index.

        Returns:
            Look up one effect on a 3D effect layer by index.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer3dGetOptions) else EffectLayer3dGetOptions(*args, **kwargs)
        return EffectLayer3dAPI(self._configuration).get_effect(EffectLayer3dGetRequest(**to_kwargs(options), layer=self._bind_value(Layer3d, self._value)))

    def get_effects(self) -> EffectsResult:
        """Read the effects attached to a 3D effect layer.

        Returns:
            Read the effects attached to a 3D effect layer.
        """
        return EffectLayer3dAPI(self._configuration).get_effects(EffectLayer3dGetEffectsRequest(layer=self._bind_value(Layer3d, self._value)))

    @overload
    def remove_effect(self, index: int) -> Effect:
        """Remove one effect from a 3D effect layer by index and return the removed effect.

        Args:
            index: The effect index to remove.

        Returns:
            Remove one effect from a 3D effect layer by index and return the removed effect.
        """
        ...

    @overload
    def remove_effect(self, options: EffectLayer3dRemoveOptions) -> Effect:
        """Remove one effect from a 3D effect layer by index and return the removed effect.

        Args:
            options: Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).

        Returns:
            Remove one effect from a 3D effect layer by index and return the removed effect.
        """
        ...

    def remove_effect(self, *args: object, **kwargs: object) -> Effect:
        """Remove one effect from a 3D effect layer by index and return the removed effect.

        Returns:
            Remove one effect from a 3D effect layer by index and return the removed effect.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer3dRemoveOptions) else EffectLayer3dRemoveOptions(*args, **kwargs)
        return EffectLayer3dAPI(self._configuration).remove_effect(EffectLayer3dRemoveRequest(**to_kwargs(options), layer=self._bind_value(Layer3d, self._value)))

    @overload
    def remove_effects(self, indexes: List[int]) -> EffectsResult:
        """Remove several effects from a 3D effect layer by index and return the removed effects.

        Args:
            indexes: The effect indexes to remove.

        Returns:
            Remove several effects from a 3D effect layer by index and return the removed effects.
        """
        ...

    @overload
    def remove_effects(self, options: EffectLayer3dRemoveEffectsOptions) -> EffectsResult:
        """Remove several effects from a 3D effect layer by index and return the removed effects.

        Args:
            options: Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).

        Returns:
            Remove several effects from a 3D effect layer by index and return the removed effects.
        """
        ...

    def remove_effects(self, *args: object, **kwargs: object) -> EffectsResult:
        """Remove several effects from a 3D effect layer by index and return the removed effects.

        Returns:
            Remove several effects from a 3D effect layer by index and return the removed effects.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer3dRemoveEffectsOptions) else EffectLayer3dRemoveEffectsOptions(*args, **kwargs)
        return EffectLayer3dAPI(self._configuration).remove_effects(EffectLayer3dRemoveEffectsRequest(**to_kwargs(options), layer=self._bind_value(Layer3d, self._value)))
