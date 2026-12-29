"""Generator context, logging, dependencies, deterministic RNG and audio metadata.

Run from the repository root:
    python examples/python/runtime/generator_context.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import attempt, create_temp_root, remove_tree, write_text, write_wav

from osbtk import Generator, StoryboardOptions, create_storyboard

from osbtk.client.options import (
    FftFrequencyOptions,
    GeneratorContextOptions,
    GetFftOptions,
    PathOptions,
    RandomIntOptions,
    RandomOptions,
    RandomSeedOptions,
    TextRequestOptions,
)


def main() -> None:
    root = create_temp_root("runtime-context")
    wav_path = root / "tone.wav"
    write_wav(wav_path)
    project_file = root / "project.txt"
    write_text(project_file, "project metadata")

    def run_example(sb: Generator) -> None:
        generator = sb

        # The context names the effect and sets its folders, threading and random seed.
        context = generator.configure_context(
            GeneratorContextOptions(
                name="ExampleEffect",
                baseName="map",
                storyboardFolder="sb",
                multithreaded=False,
                randomSeed=42,
                projectPath=str(root),
                mapsetPath=str(root),
            )
        )

        info = generator.context_info()

        # Log lines are collected on the generator and can be read back or replaced.
        generator.log("runtime example")
        generator.log(TextRequestOptions(text="second line"))
        log_text = generator.log_text()
        generator.set_log(TextRequestOptions(text="reset"))

        # Declare files the effect depends on, so a watcher can rebuild it when they change.
        generator.add_dependency("dep.txt")
        watched = generator.is_watched("dep.txt")

        # Seeded random numbers: the same seed always gives the same sequence.
        seeded = generator.seed(RandomSeedOptions(seed=123))
        seed = generator.random_seed()
        random_value = generator.random(RandomOptions(max=10, min=0))
        random_int = generator.random_int(RandomIntOptions(max=10, min=0))

        # Load the audio track and sample its spectrum (FFT) at a time.
        audio_duration = attempt(
            "Generator.loadAudio",
            lambda: generator.load_audio(PathOptions(path=str(wav_path))),
        )

        fft = generator.get_fft(GetFftOptions(time=0, magnitudes=4))
        fft_frequency = generator.get_fft_frequency(FftFrequencyOptions(customFrequency=800))

        # Read a file relative to the project folder.
        project_text = attempt(
            "Generator.readProjectFile",
            lambda: generator.read_project_file(PathOptions(path=str(project_file))),
        )

        print(
            {
                "context": context.name,
                "info": info.name,
                "logText": log_text,
                "watched": watched,
                "seeded": seeded.seed,
                "seed": seed.seed,
                "random": random_value,
                "randomInt": random_int.value,
                "audioDuration": (
                    audio_duration
                    if isinstance(audio_duration, (int, float))
                    else audio_duration["unavailable"]
                ),
                "fftBins": len(fft.magnitudes),
                "fftFrequency": fft_frequency,
                "projectText": project_text,
            }
        )

    try:
        create_storyboard(StoryboardOptions(width=640, height=480), run_example)
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
