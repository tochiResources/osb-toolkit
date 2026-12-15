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
            The new sample handle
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
            The new sample handle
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
            The new sample handle
        """
        ...

    @overload
    def create(self, options: CreateSampleOptions) -> None:
        """Create a sound sample on a layer.

        Args:
            options: Create a sound sample on a layer.

        Returns:
            The new sample handle
        """
        ...

    def create(self, *args: object, **kwargs: object) -> None:
        """Create a sound sample on a layer.

        Returns:
            The new sample handle
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        return self._api.create(CreateSampleRequest(**to_kwargs(options)))

    def info(self) -> SampleInfo:
        """A sound-sample handle pair.

        Returns:
            The sample's state and identity
        """
        return self._api.info(SampleHandleRequest())

    @overload
    def set_exclude(self, exclude: bool) -> None:
        """Set a sample's excluded flag.

        Args:
            exclude: Whether the sample is excluded from output.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def set_exclude(self, options: SampleExcludeOptions) -> None:
        """Set a sample's excluded flag.

        Args:
            options: Set a sample's excluded flag.

        Returns:
            Acknowledged
        """
        ...

    def set_exclude(self, *args: object, **kwargs: object) -> None:
        """Set a sample's excluded flag.

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], SampleExcludeOptions) else SampleExcludeOptions(*args, **kwargs)
        self._api.set_exclude(SampleExcludeRequest(**to_kwargs(options)))

    @overload
    def write_osb(self) -> str:
        """Write one sample to its `.osb` text line with writer settings.

        Returns:
            The sample's `.osb` line
        """
        ...

    @overload
    def write_osb(self, export: Optional[ExportSettingsInput]) -> str:
        """Write one sample to its `.osb` text line with writer settings.

        Args:
            export: Optional writer/export settings.

        Returns:
            The sample's `.osb` line
        """
        ...

    @overload
    def write_osb(self, options: SampleWriteOsbOptions) -> str:
        """Write one sample to its `.osb` text line with writer settings.

        Args:
            options: Write one sample to its `.osb` text line with writer settings.

        Returns:
            The sample's `.osb` line
        """
        ...

    def write_osb(self, *args: object, **kwargs: object) -> str:
        """Write one sample to its `.osb` text line with writer settings.

        Returns:
            The sample's `.osb` line
        """
        options = args[0] if args and isinstance(args[0], SampleWriteOsbOptions) else SampleWriteOsbOptions(*args, **kwargs)
        return self._api.write_osb(SampleWriteOsbRequest(**to_kwargs(options))).value
