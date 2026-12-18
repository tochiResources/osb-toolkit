from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.interop.adapter_api import AdapterAPI
from osbtk.models.interop.adapter_descriptor import AdapterDescriptor
from osbtk.models.api.interop.adapter_id_request import AdapterIdRequest
from osbtk.models.interop.adapter_list import AdapterList
from osbtk.models.api.interop.adapter_register_request import AdapterRegisterRequest
from osbtk.client.options import AdapterIdOptions, AdapterRegisterOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Adapter(ABC):
    """The stateless osb_client `Adapter` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Adapter` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> AdapterAPI:
        """Returns the generated `Adapter` API bound to the stateless native bridge."""
        return AdapterAPI(cls._configuration())

    @overload
    @classmethod
    def get(cls, id: str) -> AdapterDescriptor:
        """Get an adapter by id.

        Args:
            id: The adapter id.

        Returns:
            The adapter
        """
        ...

    @overload
    @classmethod
    def get(cls, options: AdapterIdOptions) -> AdapterDescriptor:
        """Get an adapter by id.

        Args:
            options: `Adapter.get` / `Adapter.unregister`.

        Returns:
            The adapter
        """
        ...

    @classmethod
    def get(cls, *args: object, **kwargs: object) -> AdapterDescriptor:
        """Get an adapter by id.

        Returns:
            The adapter
        """
        options = args[0] if args and isinstance(args[0], AdapterIdOptions) else AdapterIdOptions(*args, **kwargs)
        return AdapterAPI(cls._configuration()).get(AdapterIdRequest(**to_kwargs(options)))

    @classmethod
    def list(cls) -> AdapterList:
        """List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.

        Returns:
            The adapters
        """
        return AdapterAPI(cls._configuration()).list()

    @overload
    @classmethod
    def register(cls, adapter: AdapterDescriptor) -> AdapterDescriptor:
        """Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.

        Args:
            adapter: The adapter to register.

        Returns:
            The registered adapter
        """
        ...

    @overload
    @classmethod
    def register(cls, options: AdapterRegisterOptions) -> AdapterDescriptor:
        """Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.

        Args:
            options: `Adapter.register`.

        Returns:
            The registered adapter
        """
        ...

    @classmethod
    def register(cls, *args: object, **kwargs: object) -> AdapterDescriptor:
        """Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.

        Returns:
            The registered adapter
        """
        options = args[0] if args and isinstance(args[0], AdapterRegisterOptions) else AdapterRegisterOptions(*args, **kwargs)
        return AdapterAPI(cls._configuration()).register(AdapterRegisterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def unregister(cls, id: str) -> bool:
        """Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.

        Args:
            id: The adapter id.

        Returns:
            Whether an adapter was removed
        """
        ...

    @overload
    @classmethod
    def unregister(cls, options: AdapterIdOptions) -> bool:
        """Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.

        Args:
            options: `Adapter.get` / `Adapter.unregister`.

        Returns:
            Whether an adapter was removed
        """
        ...

    @classmethod
    def unregister(cls, *args: object, **kwargs: object) -> bool:
        """Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.

        Returns:
            Whether an adapter was removed
        """
        options = args[0] if args and isinstance(args[0], AdapterIdOptions) else AdapterIdOptions(*args, **kwargs)
        return AdapterAPI(cls._configuration()).unregister(AdapterIdRequest(**to_kwargs(options))).value
