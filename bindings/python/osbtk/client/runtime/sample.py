from __future__ import annotations

from ...api.sample_api import SampleAPI
from ...models.create_sample_request import CreateSampleRequest
from ...models.export_settings_input import ExportSettingsInput
from ...models.sample_exclude_request import SampleExcludeRequest
from ...models.sample_handle_request import SampleHandleRequest
from ...models.sample_info import SampleInfo
from ...models.sample_write_osb_request import SampleWriteOsbRequest
from ..options import CreateSampleOptions, SampleExcludeOptions, SampleWriteOsbOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Sample:
    """The osb_client `Sample` client."""

    def __init__(self, api: SampleAPI, layer: int = 0, sample: int = 0) -> None:
        """Binds this client to a sample handle."""
        self._api = api
        self._layer = layer
        self._sample = sample

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Sample` client."""
        return isinstance(value, Sample)

    @overload
    def create(self, path: str, time: float) -> Sample:
        """Create a sound sample on a target layer and return its handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.

        Returns:
            The created sample handle
        """
        ...

    @overload
    def create(self, path: str, time: float, volume: Optional[float]) -> Sample:
        """Create a sound sample on a target layer and return its handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).

        Returns:
            The created sample handle
        """
        ...

    @overload
    def create(self, path: str, time: float, volume: Optional[float], layer: Optional[str]) -> Sample:
        """Create a sound sample on a target layer and return its handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            The created sample handle
        """
        ...

    @overload
    def create(self, options: CreateSampleOptions) -> Sample:
        """Create a sound sample on a target layer and return its handle.

        Args:
            options: Create a sound sample on a layer.

        Returns:
            The created sample handle
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Sample:
        """Create a sound sample on a target layer and return its handle.

        Returns:
            The created sample handle
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        handle = self._api.create(CreateSampleRequest(**to_kwargs(options)))
        return Sample(self._api, handle.layer, handle.sample)

    def info(self) -> SampleInfo:
        """Return a sample's path, time, volume and exclusion state.

        Returns:
            The sample's state and identity
        """
        return self._api.info(SampleHandleRequest(layer=self._layer, sample=self._sample))

    @overload
    def set_exclude(self, exclude: bool) -> None:
        """Set whether a sample is excluded from storyboard output.

        Args:
            exclude: Whether the sample is excluded from output.

        Returns:
            The sample excluded flag was updated
        """
        ...

    @overload
    def set_exclude(self, options: SampleExcludeOptions) -> None:
        """Set whether a sample is excluded from storyboard output.

        Args:
            options: Set a sample's excluded flag.

        Returns:
            The sample excluded flag was updated
        """
        ...

    def set_exclude(self, *args: object, **kwargs: object) -> None:
        """Set whether a sample is excluded from storyboard output.

        Returns:
            The sample excluded flag was updated
        """
        options = args[0] if args and isinstance(args[0], SampleExcludeOptions) else SampleExcludeOptions(*args, **kwargs)
        self._api.set_exclude(SampleExcludeRequest(layer=self._layer, sample=self._sample, **to_kwargs(options)))

    @overload
    def write_osb(self) -> str:
        """Write a sample as its .osb line with optional export settings.

        Returns:
            The sample's `.osb` line
        """
        ...

    @overload
    def write_osb(self, exportSettings: Optional[ExportSettingsInput]) -> str:
        """Write a sample as its .osb line with optional export settings.

        Args:
            exportSettings: Optional writer/export settings.

        Returns:
            The sample's `.osb` line
        """
        ...

    @overload
    def write_osb(self, options: SampleWriteOsbOptions) -> str:
        """Write a sample as its .osb line with optional export settings.

        Args:
            options: Write one sample to its `.osb` text line with writer settings.

        Returns:
            The sample's `.osb` line
        """
        ...

    def write_osb(self, *args: object, **kwargs: object) -> str:
        """Write a sample as its .osb line with optional export settings.

        Returns:
            The sample's `.osb` line
        """
        options = args[0] if args and isinstance(args[0], SampleWriteOsbOptions) else SampleWriteOsbOptions(*args, **kwargs)
        return self._api.write_osb(SampleWriteOsbRequest(layer=self._layer, sample=self._sample, **to_kwargs(options))).value
