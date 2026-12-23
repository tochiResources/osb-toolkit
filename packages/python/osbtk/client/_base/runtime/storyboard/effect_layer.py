from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.effect_layer_api import EffectLayerAPI
from osbtk.models.effects.effect import Effect
from osbtk.models.api.effects.effect_layer_add_effects_request import EffectLayerAddEffectsRequest
from osbtk.models.api.effects.effect_layer_add_request import EffectLayerAddRequest
from osbtk.models.api.effects.effect_layer_get_effects_request import EffectLayerGetEffectsRequest
from osbtk.models.api.effects.effect_layer_get_request import EffectLayerGetRequest
from osbtk.models.api.effects.effect_layer_remove_effects_request import EffectLayerRemoveEffectsRequest
from osbtk.models.api.effects.effect_layer_remove_request import EffectLayerRemoveRequest
from osbtk.models.api.effects.effects_result import EffectsResult
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import EffectLayerAddEffectsOptions, EffectLayerAddOptions, EffectLayerGetOptions, EffectLayerRemoveEffectsOptions, EffectLayerRemoveOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from osbtk.client.runtime.storyboard.animation import Animation
    from osbtk.client.runtime.storyboard.group import Group
    from osbtk.client.runtime.storyboard.sample import Sample
    from osbtk.client.runtime.storyboard.sprite import Sprite


class EffectLayer(Disposable, ABC):
    """The osb_client `EffectLayer` abstract base client."""

    def __init__(self, configuration: ApiClient, api: EffectLayerAPI, handle: int) -> None:
        """Binds this client to a layer handle."""
        self._configuration = configuration
        self._api = api
        self._handle = handle
        self._client_closed = False
        self._client_lease = None
    @property
    def handle(self) -> int:
        """The layer handle."""
        return self._handle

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

    def __enter__(self) -> "EffectLayer":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @abstractmethod
    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""

    @abstractmethod
    def _create_animation_client(self, layer: int, sprite: int) -> Animation:
        """Creates the public animation client for a layer/sprite handle pair."""

    @abstractmethod
    def _create_sample_client(self, layer: int, sample: int) -> Sample:
        """Creates the public sample client for a layer/sample handle pair."""

    @abstractmethod
    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a child group handle."""

    @overload
    def add_effect(self, effect: Effect) -> Effect:
        """Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.

        Args:
            effect: The effect to add.

        Returns:
            Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
        """
        ...

    @overload
    def add_effect(self, effect: Effect, *, index: Optional[int] = None) -> Effect:
        """Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.

        Args:
            effect: The effect to add.

        Returns:
            Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
        """
        ...

    @overload
    def add_effect(self, options: EffectLayerAddOptions) -> Effect:
        """Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.

        Args:
            options: Add one effect to a layer handle (`EffectLayer.addEffect`).

        Returns:
            Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
        """
        ...

    def add_effect(self, *args: object, **kwargs: object) -> Effect:
        """Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.

        Returns:
            Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerAddOptions) else EffectLayerAddOptions(*args, **kwargs)
        return self._api.add_effect(EffectLayerAddRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def add_effects(self, effects: List[Effect]) -> EffectsResult:
        """Add several effects to an effect layer and return its effects.

        Args:
            effects: The effects to add.

        Returns:
            Add several effects to an effect layer and return its effects.
        """
        ...

    @overload
    def add_effects(self, options: EffectLayerAddEffectsOptions) -> EffectsResult:
        """Add several effects to an effect layer and return its effects.

        Args:
            options: Add several effects to a layer handle (`EffectLayer.addEffects`).

        Returns:
            Add several effects to an effect layer and return its effects.
        """
        ...

    def add_effects(self, *args: object, **kwargs: object) -> EffectsResult:
        """Add several effects to an effect layer and return its effects.

        Returns:
            Add several effects to an effect layer and return its effects.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerAddEffectsOptions) else EffectLayerAddEffectsOptions(*args, **kwargs)
        return self._api.add_effects(EffectLayerAddEffectsRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def get_effect(self, index: int) -> Effect:
        """Look up one effect on an effect layer by index.

        Args:
            index: The effect index to look up.

        Returns:
            Look up one effect on an effect layer by index.
        """
        ...

    @overload
    def get_effect(self, options: EffectLayerGetOptions) -> Effect:
        """Look up one effect on an effect layer by index.

        Args:
            options: Look up one effect on a layer handle (`EffectLayer.getEffect`).

        Returns:
            Look up one effect on an effect layer by index.
        """
        ...

    def get_effect(self, *args: object, **kwargs: object) -> Effect:
        """Look up one effect on an effect layer by index.

        Returns:
            Look up one effect on an effect layer by index.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerGetOptions) else EffectLayerGetOptions(*args, **kwargs)
        return self._api.get_effect(EffectLayerGetRequest(layer=self._handle, **to_kwargs(options)))

    def get_effects(self) -> EffectsResult:
        """Read the effects attached to an effect layer.

        Returns:
            Read the effects attached to an effect layer.
        """
        return self._api.get_effects(EffectLayerGetEffectsRequest(layer=self._handle))

    @overload
    def remove_effect(self, index: int) -> Effect:
        """Remove one effect from an effect layer by index and return the removed effect.

        Args:
            index: The effect index to remove.

        Returns:
            Remove one effect from an effect layer by index and return the removed effect.
        """
        ...

    @overload
    def remove_effect(self, options: EffectLayerRemoveOptions) -> Effect:
        """Remove one effect from an effect layer by index and return the removed effect.

        Args:
            options: Remove one effect from a layer handle (`EffectLayer.removeEffect`).

        Returns:
            Remove one effect from an effect layer by index and return the removed effect.
        """
        ...

    def remove_effect(self, *args: object, **kwargs: object) -> Effect:
        """Remove one effect from an effect layer by index and return the removed effect.

        Returns:
            Remove one effect from an effect layer by index and return the removed effect.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerRemoveOptions) else EffectLayerRemoveOptions(*args, **kwargs)
        return self._api.remove_effect(EffectLayerRemoveRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def remove_effects(self, indexes: List[int]) -> EffectsResult:
        """Remove several effects from an effect layer by index and return the removed effects.

        Args:
            indexes: The effect indexes to remove.

        Returns:
            Remove several effects from an effect layer by index and return the removed effects.
        """
        ...

    @overload
    def remove_effects(self, options: EffectLayerRemoveEffectsOptions) -> EffectsResult:
        """Remove several effects from an effect layer by index and return the removed effects.

        Args:
            options: Remove several effects from a layer handle (`EffectLayer.removeEffects`).

        Returns:
            Remove several effects from an effect layer by index and return the removed effects.
        """
        ...

    def remove_effects(self, *args: object, **kwargs: object) -> EffectsResult:
        """Remove several effects from an effect layer by index and return the removed effects.

        Returns:
            Remove several effects from an effect layer by index and return the removed effects.
        """
        options = args[0] if args and isinstance(args[0], EffectLayerRemoveEffectsOptions) else EffectLayerRemoveEffectsOptions(*args, **kwargs)
        return self._api.remove_effects(EffectLayerRemoveEffectsRequest(layer=self._handle, **to_kwargs(options)))
