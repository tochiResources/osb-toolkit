from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.sample_api import SampleAPI
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.api.storyboard.create_sample_request import CreateSampleRequest
from osbtk.models.io.export_settings import ExportSettings
from osbtk.models.api.storyboard.sample_configure_request import SampleConfigureRequest
from osbtk.models.api.storyboard.sample_exclude_request import SampleExcludeRequest
from osbtk.models.api.storyboard.sample_handle_request import SampleHandleRequest
from osbtk.models.storyboard.sample_info import SampleInfo
from osbtk.models.api.storyboard.sample_write_osb_request import SampleWriteOsbRequest
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import CreateSampleOptions, SampleConfigureOptions, SampleExcludeOptions, SampleWriteOsbOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from osbtk.client.runtime.storyboard.sample import Sample as SampleRuntime


class Sample(Disposable, ABC):
    """The osb_client `Sample` abstract base client."""

    def __init__(self, configuration: ApiClient, api: SampleAPI, layer: int, sample: int) -> None:
        """Binds this client to a sample handle."""
        self._configuration = configuration
        self._api = api
        self._layer = layer
        self._sample = sample
        self._client_closed = False
        self._client_lease = None
    @property
    def layer(self) -> int:
        """The sample's layer handle."""
        return self._layer

    @property
    def sample(self) -> int:
        """The sample's index within its layer."""
        return self._sample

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

    def __enter__(self) -> "Sample":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @abstractmethod
    def _create_sample_client(self, layer: int, sample: int) -> SampleRuntime:
        """Creates the public sample client for a layer/sample handle pair."""

    def configure(self, options: SampleConfigureOptions) -> SampleInfo:
        """Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.

        Returns:
            The configured sample information
        """
        return self._api.configure(SampleConfigureRequest(layer=self._layer, sample=self._sample, **to_kwargs(options)))

    @overload
    def create(self, path: str, time: float) -> SampleRuntime:
        """Create a sound sample on a target layer and return its handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.

        Returns:
            The created sample handle
        """
        ...

    @overload
    def create(self, path: str, time: float, volume: Optional[float]) -> SampleRuntime:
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
    def create(self, path: str, time: float, volume: Optional[float], layer: Optional[str]) -> SampleRuntime:
        """Create a sound sample on a target layer and return its handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).
            layer: The target layer name.

        Returns:
            The created sample handle
        """
        ...

    @overload
    def create(self, options: CreateSampleOptions) -> SampleRuntime:
        """Create a sound sample on a target layer and return its handle.

        Args:
            options: Create a sound sample on a layer.

        Returns:
            The created sample handle
        """
        ...

    def create(self, *args: object, **kwargs: object) -> SampleRuntime:
        """Create a sound sample on a target layer and return its handle.

        Returns:
            The created sample handle
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        handle = self._api.create(CreateSampleRequest(**to_kwargs(options)))
        return self._create_sample_client(handle.layer, handle.sample)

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
    def write_osb(self, exportSettings: Optional[ExportSettings]) -> str:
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
