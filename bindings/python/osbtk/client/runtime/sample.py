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
        """The new sample handle

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.

        Returns:
            The new sample handle
        """
        ...

    @overload
    def create(self, path: str, time: float, volume: Optional[float]) -> Sample:
        """The new sample handle

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).

        Returns:
            The new sample handle
        """
        ...

    @overload
    def create(self, path: str, time: float, volume: Optional[float], layer: Optional[str]) -> Sample:
        """The new sample handle

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).
            layer: The target layer name (omitted when `layerHandle` is set).

        Returns:
            The new sample handle
        """
        ...

    @overload
    def create(self, options: CreateSampleOptions) -> Sample:
        """The new sample handle

        Args:
            options: Create a sound sample on a layer.

        Returns:
            The new sample handle
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Sample:
        """The new sample handle

        Returns:
            The new sample handle
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        handle = self._api.create(CreateSampleRequest(**to_kwargs(options)))
        return Sample(self._api, handle.layer, handle.sample)

    def info(self) -> SampleInfo:
        """The sample's state and identity

        Returns:
            The sample's state and identity
        """
        return self._api.info(SampleHandleRequest(layer=self._layer, sample=self._sample))

    @overload
    def set_exclude(self, exclude: bool) -> None:
        """Acknowledged

        Args:
            exclude: Whether the sample is excluded from output.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def set_exclude(self, options: SampleExcludeOptions) -> None:
        """Acknowledged

        Args:
            options: Set a sample's excluded flag.

        Returns:
            Acknowledged
        """
        ...

    def set_exclude(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], SampleExcludeOptions) else SampleExcludeOptions(*args, **kwargs)
        self._api.set_exclude(SampleExcludeRequest(layer=self._layer, sample=self._sample, **to_kwargs(options)))

    @overload
    def write_osb(self) -> str:
        """The sample's `.osb` line

        Returns:
            The sample's `.osb` line
        """
        ...

    @overload
    def write_osb(self, exportSettings: Optional[ExportSettingsInput]) -> str:
        """The sample's `.osb` line

        Args:
            exportSettings: The `exportSettings` value.

        Returns:
            The sample's `.osb` line
        """
        ...

    @overload
    def write_osb(self, options: SampleWriteOsbOptions) -> str:
        """The sample's `.osb` line

        Args:
            options: Write one sample to its `.osb` text line with writer settings.

        Returns:
            The sample's `.osb` line
        """
        ...

    def write_osb(self, *args: object, **kwargs: object) -> str:
        """The sample's `.osb` line

        Returns:
            The sample's `.osb` line
        """
        options = args[0] if args and isinstance(args[0], SampleWriteOsbOptions) else SampleWriteOsbOptions(*args, **kwargs)
        return self._api.write_osb(SampleWriteOsbRequest(layer=self._layer, sample=self._sample, **to_kwargs(options))).value
