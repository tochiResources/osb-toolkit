package libraries;

import java.nio.file.Path;

import examples.Examples;
import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.client.FftFrequencyOptions;
import moe.tochi.osbtk.client.FftOptions;
import moe.tochi.osbtk.model.FftResult;
import moe.tochi.osbtk.osb;

/** Audio library: FFT magnitudes and frequency queries. */
public final class Audio {
    private Audio() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("libraries-audio");

        try {
            Path wavPath = root.resolve("tone.wav");
            Examples.writeWav(wavPath);

            osb.Storyboarding.createStoryboard(
                    StoryboardOptions.defaults(),
                    generator -> {
                        var audio = generator.createAudio();

                        // The audio spectrum (FFT) of a file, reduced to a few magnitudes.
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

                        // The frequency, in Hz, that the FFT bins are measured against.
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
                    });
        } finally {
            Examples.removeDir(root);
        }
    }
}
