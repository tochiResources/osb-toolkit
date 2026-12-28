// Audio library: FFT magnitudes and frequency queries.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Audio
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("libraries-audio");
        string wavPath = Path.Combine(root, "tone.wav");
        ExampleHelpers.WriteWav(wavPath);

        try
        {
            osb.Storyboarding.CreateStoryboard(sb =>
            {
                using var audio = sb.CreateAudio();

                // The audio spectrum (FFT) of a file, reduced to a few magnitudes.
                object audioFft = ExampleHelpers.Attempt(
                    "Audio.fft",
                    () => audio.Fft(new FftOptions { Path = wavPath, Magnitudes = 4 })
                );

                // The frequency, in Hz, that the FFT bins are measured against.
                object audioFrequency = ExampleHelpers.Attempt(
                    "Audio.getFftFrequency",
                    () =>
                        audio.GetFftFrequency(
                            new FftFrequencyOptions { CustomFrequency = 800 }
                        )
                );

                object fftSummary =
                    audioFft is FftResult result ? result.Magnitudes.Count : audioFft;

                ExampleHelpers.Print(new { audioFft = fftSummary, audioFrequency });
            });
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(root);
        }
    }
}
