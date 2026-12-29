from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.effect_layer2d_api import EffectLayer2dAPI
from osbtk.client._base.runtime.storyboard.layer2d import Layer2d as Layer2dBase
from osbtk.models.effects.effect import Effect
from osbtk.models.api.effects.effect_layer2d_add_effects_request import EffectLayer2dAddEffectsRequest
from osbtk.models.api.effects.effect_layer2d_add_request import EffectLayer2dAddRequest
from osbtk.models.api.effects.effect_layer2d_get_effects_request import EffectLayer2dGetEffectsRequest
from osbtk.models.api.effects.effect_layer2d_get_request import EffectLayer2dGetRequest
from osbtk.models.api.effects.effect_layer2d_remove_effects_request import EffectLayer2dRemoveEffectsRequest
from osbtk.models.api.effects.effect_layer2d_remove_request import EffectLayer2dRemoveRequest
from osbtk.models.api.effects.effects_result import EffectsResult
from osbtk.models.storyboard.layer2d import Layer2d
from osbtk.api_client import ApiClient
from osbtk.client.options import EffectLayer2dAddEffectsOptions, EffectLayer2dAddOptions, EffectLayer2dGetOptions, EffectLayer2dRemoveEffectsOptions, EffectLayer2dRemoveOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class EffectLayer2d(Layer2dBase, ABC):
    """The osb_client `EffectLayer2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: EffectLayer2dAPI) -> None:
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

    def __enter__(self) -> "EffectLayer2d":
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
        """Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.

        Args:
            effect: The effect to add.

        Returns:
            Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
        """
        ...

    @overload
    def add_effect(self, effect: Effect, *, index: Optional[int] = None) -> Effect:
        """Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.

        Args:
            effect: The effect to add.

        Returns:
            Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
        """
        ...

    @overload
    def add_effect(self, options: EffectLayer2dAddOptions) -> Effect:
        """Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.

        Args:
            options: Add one effect to a 2D layer (`EffectLayer2d.addEffect`).

        Returns:
            Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
        """
        ...

    def add_effect(self, *args: object, **kwargs: object) -> Effect:
        """Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.

        Returns:
            Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer2dAddOptions) else EffectLayer2dAddOptions(*args, **kwargs)
        return EffectLayer2dAPI(self._configuration).add_effect(EffectLayer2dAddRequest(**to_kwargs(options), layer=self._bind_value(Layer2d, self._value)))

    @overload
    def add_effects(self, effects: List[Effect]) -> EffectsResult:
        """Add several effects to a 2D effect layer and return its effects.

        Args:
            effects: The effects to add.

        Returns:
            Add several effects to a 2D effect layer and return its effects.
        """
        ...

    @overload
    def add_effects(self, options: EffectLayer2dAddEffectsOptions) -> EffectsResult:
        """Add several effects to a 2D effect layer and return its effects.

        Args:
            options: Add several effects to a 2D layer (`EffectLayer2d.addEffects`).

        Returns:
            Add several effects to a 2D effect layer and return its effects.
        """
        ...

    def add_effects(self, *args: object, **kwargs: object) -> EffectsResult:
        """Add several effects to a 2D effect layer and return its effects.

        Returns:
            Add several effects to a 2D effect layer and return its effects.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer2dAddEffectsOptions) else EffectLayer2dAddEffectsOptions(*args, **kwargs)
        return EffectLayer2dAPI(self._configuration).add_effects(EffectLayer2dAddEffectsRequest(**to_kwargs(options), layer=self._bind_value(Layer2d, self._value)))

    @overload
    def get_effect(self, index: int) -> Effect:
        """Look up one effect on a 2D effect layer by index.

        Args:
            index: The effect index to look up.

        Returns:
            Look up one effect on a 2D effect layer by index.
        """
        ...

    @overload
    def get_effect(self, options: EffectLayer2dGetOptions) -> Effect:
        """Look up one effect on a 2D effect layer by index.

        Args:
            options: Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).

        Returns:
            Look up one effect on a 2D effect layer by index.
        """
        ...

    def get_effect(self, *args: object, **kwargs: object) -> Effect:
        """Look up one effect on a 2D effect layer by index.

        Returns:
            Look up one effect on a 2D effect layer by index.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer2dGetOptions) else EffectLayer2dGetOptions(*args, **kwargs)
        return EffectLayer2dAPI(self._configuration).get_effect(EffectLayer2dGetRequest(**to_kwargs(options), layer=self._bind_value(Layer2d, self._value)))

    def get_effects(self) -> EffectsResult:
        """Read the effects attached to a 2D effect layer.

        Returns:
            Read the effects attached to a 2D effect layer.
        """
        return EffectLayer2dAPI(self._configuration).get_effects(EffectLayer2dGetEffectsRequest(layer=self._bind_value(Layer2d, self._value)))

    @overload
    def remove_effect(self, index: int) -> Effect:
        """Remove one effect from a 2D effect layer by index and return the removed effect.

        Args:
            index: The effect index to remove.

        Returns:
            Remove one effect from a 2D effect layer by index and return the removed effect.
        """
        ...

    @overload
    def remove_effect(self, options: EffectLayer2dRemoveOptions) -> Effect:
        """Remove one effect from a 2D effect layer by index and return the removed effect.

        Args:
            options: Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).

        Returns:
            Remove one effect from a 2D effect layer by index and return the removed effect.
        """
        ...

    def remove_effect(self, *args: object, **kwargs: object) -> Effect:
        """Remove one effect from a 2D effect layer by index and return the removed effect.

        Returns:
            Remove one effect from a 2D effect layer by index and return the removed effect.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer2dRemoveOptions) else EffectLayer2dRemoveOptions(*args, **kwargs)
        return EffectLayer2dAPI(self._configuration).remove_effect(EffectLayer2dRemoveRequest(**to_kwargs(options), layer=self._bind_value(Layer2d, self._value)))

    @overload
    def remove_effects(self, indexes: List[int]) -> EffectsResult:
        """Remove several effects from a 2D effect layer by index and return the removed effects.

        Args:
            indexes: The effect indexes to remove.

        Returns:
            Remove several effects from a 2D effect layer by index and return the removed effects.
        """
        ...

    @overload
    def remove_effects(self, options: EffectLayer2dRemoveEffectsOptions) -> EffectsResult:
        """Remove several effects from a 2D effect layer by index and return the removed effects.

        Args:
            options: Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).

        Returns:
            Remove several effects from a 2D effect layer by index and return the removed effects.
        """
        ...

    def remove_effects(self, *args: object, **kwargs: object) -> EffectsResult:
        """Remove several effects from a 2D effect layer by index and return the removed effects.

        Returns:
            Remove several effects from a 2D effect layer by index and return the removed effects.
        """
        options = args[0] if args and isinstance(args[0], EffectLayer2dRemoveEffectsOptions) else EffectLayer2dRemoveEffectsOptions(*args, **kwargs)
        return EffectLayer2dAPI(self._configuration).remove_effects(EffectLayer2dRemoveEffectsRequest(**to_kwargs(options), layer=self._bind_value(Layer2d, self._value)))
