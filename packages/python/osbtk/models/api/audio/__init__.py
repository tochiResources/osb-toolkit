# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AudioDurationResult": "audio_duration_result",
    "FftFrequencyRequest": "fft_frequency_request",
    "FftRequest": "fft_request",
    "FftResult": "fft_result",
    "GetFftRequest": "get_fft_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
