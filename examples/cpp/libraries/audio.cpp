// Audio library: FFT magnitudes and frequency queries.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        examples::TempDir temp("libraries-audio");
        const std::string wav_path = temp.file("tone.wav");
        examples::write_wav(wav_path);

        // The audio spectrum (FFT) of a file, reduced to a few magnitudes.
        const auto audio_fft = examples::attempt("Audio.fft", [&] {
            osbtk::osb_client::FftOptions options;
            options.path = wav_path;
            options.magnitudes = 4;
            osbtk::osb_client::Generator generator(lib);
            return generator.create_audio().fft(options);
        });

        if (audio_fft.ok) {
            examples::print_field(
                "audioFft", static_cast<int>(audio_fft.value.at("magnitudes").array().size()));
        } else {
            examples::print_field("audioFft", audio_fft.error);
        }

        // The frequency, in Hz, that the FFT bins are measured against.
        const auto audio_frequency = examples::attempt("Audio.getFftFrequency", [&] {
            return osbtk::osb_client::create_storyboard(
                lib, [&](osbtk::osb_client::Generator& sb) {
                    osbtk::osb_client::FftFrequencyOptions options;
                    options.custom_frequency = 800.0;
                    return sb.create_audio().get_fft_frequency(options);
                });
        });

        if (audio_frequency.ok) {
            examples::print_field("audioFrequency", audio_frequency.value);
        } else {
            examples::print_field("audioFrequency", audio_frequency.error);
        }
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
