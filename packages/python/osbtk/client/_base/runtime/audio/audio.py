from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.audio.audio_api import AudioAPI
from osbtk.models.api.audio.fft_frequency_request import FftFrequencyRequest
from osbtk.models.api.audio.fft_request import FftRequest
from osbtk.models.api.audio.fft_result import FftResult
from osbtk.models.api.audio.get_fft_request import GetFftRequest
from osbtk.models.easing.osb_easing import OsbEasing
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import FftFrequencyOptions, FftOptions, GetFftOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Audio(Disposable, ABC):
    """The osb_client `Audio` abstract base client."""

    def __init__(self, configuration: ApiClient, api: AudioAPI) -> None:
        """Binds this client to its generated API client."""
        self._configuration = configuration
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

    def __enter__(self) -> "Audio":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    def audio_duration(self) -> float:
        """Return the duration of the runtime's loaded audio in milliseconds.

        Returns:
            The loaded audio duration
        """
        return self._api.audio_duration().audio_duration

    @overload
    def fft(self, path: str) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[OsbEasing]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz.
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], magnitudes: Optional[int]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz.
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            magnitudes: Number of frequency bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], magnitudes: Optional[int], splitChannels: Optional[bool]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz.
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            magnitudes: Number of frequency bins.
            splitChannels: Whether to duplicate each bin into separate channel values.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], magnitudes: Optional[int], splitChannels: Optional[bool], stretch: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz.
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            magnitudes: Number of frequency bins.
            splitChannels: Whether to duplicate each bin into separate channel values.
            stretch: Spectrum stretch factor (1.0 by default).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], magnitudes: Optional[int], splitChannels: Optional[bool], stretch: Optional[float], time: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz.
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            magnitudes: Number of frequency bins.
            splitChannels: Whether to duplicate each bin into separate channel values.
            stretch: Spectrum stretch factor (1.0 by default).
            time: Sample time in milliseconds.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, options: FftOptions) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Args:
            options: An FFT request against a `.wav` file.

        Returns:
            The FFT magnitudes
        """
        ...

    def fft(self, *args: object, **kwargs: object) -> FftResult:
        """Sample FFT magnitudes from a WAV file at a time with the requested bin count.

        Returns:
            The FFT magnitudes
        """
        options = args[0] if args and isinstance(args[0], FftOptions) else FftOptions(*args, **kwargs)
        return self._api.fft(FftRequest(**to_kwargs(options)))

    @overload
    def get_fft(self, time: float, magnitudes: int) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing]) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int]) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int]) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str]) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            path: Optional audio path (relative to the mapset root) to sample instead of the loaded audio.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str], splitChannels: Optional[bool]) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            path: Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
            splitChannels: Whether to duplicate each bin into separate channel values.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[OsbEasing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str], splitChannels: Optional[bool], stretch: Optional[float]) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.
            floatingPointValues: Number of raw FFT floating-point values (default 1024).
            frequencyCutoff: A frequency cut-off in hertz (enables advanced spectrum sampling).
            lengthMultiplier: Output length multiplier (source default 10 for advanced sampling).
            path: Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
            splitChannels: Whether to duplicate each bin into separate channel values.
            stretch: Spectrum stretch factor (1.0 by default).

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, options: GetFftOptions) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Args:
            options: An FFT request against the runtime's loaded audio.

        Returns:
            The FFT magnitudes
        """
        ...

    def get_fft(self, *args: object, **kwargs: object) -> FftResult:
        """Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

        Returns:
            The FFT magnitudes
        """
        options = args[0] if args and isinstance(args[0], GetFftOptions) else GetFftOptions(*args, **kwargs)
        return self._api.get_fft(GetFftRequest(**to_kwargs(options)))

    @overload
    def get_fft_frequency(self) -> float:
        """Return the dominant or custom FFT frequency in hertz.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, customFrequency: Optional[float]) -> float:
        """Return the dominant or custom FFT frequency in hertz.

        Args:
            customFrequency: A positive custom frequency override in hertz.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, customFrequency: Optional[float], path: Optional[str]) -> float:
        """Return the dominant or custom FFT frequency in hertz.

        Args:
            customFrequency: A positive custom frequency override in hertz.
            path: Optional audio path (relative to the mapset root) to inspect.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, options: FftFrequencyOptions) -> float:
        """Return the dominant or custom FFT frequency in hertz.

        Args:
            options: Query the FFT frequency for an audio path or custom override.

        Returns:
            The FFT frequency in hertz
        """
        ...

    def get_fft_frequency(self, *args: object, **kwargs: object) -> float:
        """Return the dominant or custom FFT frequency in hertz.

        Returns:
            The FFT frequency in hertz
        """
        options = args[0] if args and isinstance(args[0], FftFrequencyOptions) else FftFrequencyOptions(*args, **kwargs)
        return self._api.get_fft_frequency(FftFrequencyRequest(**to_kwargs(options))).value
