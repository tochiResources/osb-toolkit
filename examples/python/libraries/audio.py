"""Audio library: FFT magnitudes and frequency queries.

Run from the repository root:
    python examples/python/libraries/audio.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import (
    attempt,
    create_temp_root,
    remove_tree,
    write_wav,
)

from osbtk import Generator, client
from osbtk.client.options import FftFrequencyOptions, FftOptions


def main() -> None:
    root = create_temp_root("libraries-audio")
    wav_path = root / "tone.wav"
    write_wav(wav_path)

    try:
        with Generator() as generator:
            audio = generator.create_audio()

            # The audio spectrum (FFT) of a file, reduced to a few magnitudes.
            audio_fft = attempt(
                "Audio.fft",
                lambda: audio.fft(FftOptions(path=str(wav_path), magnitudes=4)),
            )

            # The frequency, in Hz, that the FFT bins are measured against.
            audio_frequency = attempt(
                "Audio.getFftFrequency",
                lambda: audio.get_fft_frequency(FftFrequencyOptions(customFrequency=800)),
            )

        print(
            {
                "audioFft": (
                    audio_fft["unavailable"]
                    if isinstance(audio_fft, dict)
                    else len(audio_fft.magnitudes)
                ),
                "audioFrequency": (
                    audio_frequency
                    if isinstance(audio_frequency, (int, float))
                    else audio_frequency["unavailable"]
                ),
            }
        )
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
