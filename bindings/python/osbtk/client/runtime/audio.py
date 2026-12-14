from __future__ import annotations

from ...api.audio_api import AudioAPI
from ...models.easing import Easing
from ...models.fft_frequency_request import FftFrequencyRequest
from ...models.fft_request import FftRequest
from ...models.fft_result import FftResult
from ...models.get_fft_request import GetFftRequest
from ..options import FftFrequencyOptions, FftOptions, GetFftOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Audio:
    """The clean `Audio` client."""

    def __init__(self, api: AudioAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Audio)

    def audio_duration(self) -> float:
        """Calls the Audio.audioDuration bridge operation.

        Returns:
            The loaded audio duration
        """
        return self._api.audio_duration().audio_duration

    @overload
    def fft(self, path: str) -> FftResult:
        """An FFT request against a `.wav` file.

        Args:
            path: Path to the audio file.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float]) -> FftResult:
        """An FFT request against a `.wav` file.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[Easing]) -> FftResult:
        """An FFT request against a `.wav` file.

        Args:
            path: Path to the audio file.
            cutoff: A normalization cut-off fraction in `0..=1`.
            easing: The easing applied across the bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int]) -> FftResult:
        """An FFT request against a `.wav` file.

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
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float]) -> FftResult:
        """An FFT request against a `.wav` file.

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
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int]) -> FftResult:
        """An FFT request against a `.wav` file.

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
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], magnitudes: Optional[int]) -> FftResult:
        """An FFT request against a `.wav` file.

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
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], magnitudes: Optional[int], splitChannels: Optional[bool]) -> FftResult:
        """An FFT request against a `.wav` file.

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
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], magnitudes: Optional[int], splitChannels: Optional[bool], stretch: Optional[float]) -> FftResult:
        """An FFT request against a `.wav` file.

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
    def fft(self, path: str, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], magnitudes: Optional[int], splitChannels: Optional[bool], stretch: Optional[float], time: Optional[float]) -> FftResult:
        """An FFT request against a `.wav` file.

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
        """An FFT request against a `.wav` file.

        Args:
            options: An FFT request against a `.wav` file.

        Returns:
            The FFT magnitudes
        """
        ...

    def fft(self, *args: object, **kwargs: object) -> FftResult:
        """An FFT request against a `.wav` file.

        Returns:
            The FFT magnitudes
        """
        options = args[0] if args and isinstance(args[0], FftOptions) else FftOptions(*args, **kwargs)
        return self._api.fft(FftRequest(**to_kwargs(options)))

    @overload
    def get_fft(self, time: float, magnitudes: int) -> FftResult:
        """An FFT request against the runtime's loaded audio.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float]) -> FftResult:
        """An FFT request against the runtime's loaded audio.

        Args:
            time: Sample time in milliseconds.
            magnitudes: Number of frequency bins.
            cutoff: A normalization cut-off fraction in `0..=1`.

        Returns:
            The FFT magnitudes
        """
        ...

    @overload
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing]) -> FftResult:
        """An FFT request against the runtime's loaded audio.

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
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int]) -> FftResult:
        """An FFT request against the runtime's loaded audio.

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
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float]) -> FftResult:
        """An FFT request against the runtime's loaded audio.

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
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int]) -> FftResult:
        """An FFT request against the runtime's loaded audio.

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
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str]) -> FftResult:
        """An FFT request against the runtime's loaded audio.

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
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str], splitChannels: Optional[bool]) -> FftResult:
        """An FFT request against the runtime's loaded audio.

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
    def get_fft(self, time: float, magnitudes: int, cutoff: Optional[float], easing: Optional[Easing], floatingPointValues: Optional[int], frequencyCutoff: Optional[float], lengthMultiplier: Optional[int], path: Optional[str], splitChannels: Optional[bool], stretch: Optional[float]) -> FftResult:
        """An FFT request against the runtime's loaded audio.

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
        """An FFT request against the runtime's loaded audio.

        Args:
            options: An FFT request against the runtime's loaded audio.

        Returns:
            The FFT magnitudes
        """
        ...

    def get_fft(self, *args: object, **kwargs: object) -> FftResult:
        """An FFT request against the runtime's loaded audio.

        Returns:
            The FFT magnitudes
        """
        options = args[0] if args and isinstance(args[0], GetFftOptions) else GetFftOptions(*args, **kwargs)
        return self._api.get_fft(GetFftRequest(**to_kwargs(options)))

    @overload
    def get_fft_frequency(self) -> float:
        """Query the FFT frequency for an audio path or custom override.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, customFrequency: Optional[float]) -> float:
        """Query the FFT frequency for an audio path or custom override.

        Args:
            customFrequency: A positive custom frequency override in hertz.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, customFrequency: Optional[float], path: Optional[str]) -> float:
        """Query the FFT frequency for an audio path or custom override.

        Args:
            customFrequency: A positive custom frequency override in hertz.
            path: Optional audio path (relative to the mapset root) to inspect.

        Returns:
            The FFT frequency in hertz
        """
        ...

    @overload
    def get_fft_frequency(self, options: FftFrequencyOptions) -> float:
        """Query the FFT frequency for an audio path or custom override.

        Args:
            options: Query the FFT frequency for an audio path or custom override.

        Returns:
            The FFT frequency in hertz
        """
        ...

    def get_fft_frequency(self, *args: object, **kwargs: object) -> float:
        """Query the FFT frequency for an audio path or custom override.

        Returns:
            The FFT frequency in hertz
        """
        options = args[0] if args and isinstance(args[0], FftFrequencyOptions) else FftFrequencyOptions(*args, **kwargs)
        return self._api.get_fft_frequency(FftFrequencyRequest(**to_kwargs(options))).value
