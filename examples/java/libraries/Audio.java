package libraries;

import java.nio.file.Path;

import moe.tochi.osbtk.api.AudioAPI;
import moe.tochi.osbtk.client.FftFrequencyOptions;
import moe.tochi.osbtk.client.FftOptions;
import moe.tochi.osbtk.model.FftResult;
import shared.Examples;

/** Audio library: FFT magnitudes and frequency queries. */
public final class Audio {
    private Audio() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("libraries-audio");
        try {
            Path wavPath = root.resolve("tone.wav");
            Examples.writeWav(wavPath);
            var audio =
                    new moe.tochi.osbtk.client.runtime.Generator(
                            moe.tochi.osbtk.client.GeneratorOptions.builder()
                                    .configuration(Examples.statelessClient())
                                    .build()).createAudio();

            Object audioFft =
                    Examples.attempt(
                            "Audio.fft",
                            () -> {
                                FftResult result =
                                        audio.fft(
                                                FftOptions.builder()
                                                        .path(wavPath.toString())
                                                        .magnitudes(4)
                                                        .build());
                                return Examples.map(
                                        "magnitudes", result.getMagnitudes().size());
                            });
            Object audioFrequency =
                    Examples.attempt(
                            "Audio.getFftFrequency",
                            () ->
                                    audio.getFftFrequency(
                                            FftFrequencyOptions.builder()
                                                    .customFrequency(800.0)
                                                    .build()));

            System.out.println(
                    Examples.map(
                            "audioFft", audioFft,
                            "audioFrequency", audioFrequency));
        } finally {
            Examples.removeDir(root);
        }
    }
}
