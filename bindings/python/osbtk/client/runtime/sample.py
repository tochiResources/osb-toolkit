from __future__ import annotations

from ...api.sample_api import SampleAPI
from ...models.create_sample_request import CreateSampleRequest
from ..options import CreateSampleOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Sample:
    """The clean `Sample` client."""

    def __init__(self, api: SampleAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Sample)

    @overload
    def create(self, path: str, time: float) -> None:
        """Create a sound sample on a layer.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def create(self, path: str, time: float, volume: Optional[float]) -> None:
        """Create a sound sample on a layer.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).

        Returns:
            Acknowledged
        """
        ...

    @overload
    def create(self, path: str, time: float, volume: Optional[float], layer: Optional[str]) -> None:
        """Create a sound sample on a layer.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            Acknowledged
        """
        ...

    @overload
    def create(self, options: CreateSampleOptions) -> None:
        """Create a sound sample on a layer.

        Args:
            options: Create a sound sample on a layer.

        Returns:
            Acknowledged
        """
        ...

    def create(self, *args: object, **kwargs: object) -> None:
        """Create a sound sample on a layer.

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        self._api.create(CreateSampleRequest(**to_kwargs(options)))
