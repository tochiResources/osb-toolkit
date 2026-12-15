// Media library: probing, frame extraction, encoding, audio extraction and video export.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        examples::TempDir temp("libraries-media");
        const std::string shape_output = temp.file("shape.png");

        std::string audio_status = "ok";
        const auto results = examples::attempt("Media", [&] {
            osbtk::osb_client::RenderShapesOptions render;
            render.width = 32;
            render.height = 32;
            render.output = shape_output;
            osbtk::osb_client::Shape shape;
            shape.kind = "Rect";
            shape.center = {16.0, 16.0};
            shape.size = {16.0, 16.0};
            osbtk::osb_client::RgbaColor fill;
            fill.r = 255;
            fill.g = 80;
            fill.b = 40;
            fill.a = 255;
            shape.fill = fill;
            render.shapes.push_back(shape);
            osbtk::osb_client::ImageGen::render_shapes(render);

            osbtk::osb_client::PathOptions info_path;
            info_path.path = shape_output;
            const osbtk::sdk::Json info = osbtk::osb_client::Media::info(info_path);

            const std::string frames_dir = temp.file("frames");
            std::filesystem::create_directories(frames_dir);
            osbtk::osb_client::ExtractFramesOptions extract;
            extract.input = shape_output;
            extract.output_dir = frames_dir;
            const osbtk::sdk::Json frames = osbtk::osb_client::Media::extract_frames(extract);

            const std::string clip_path = temp.file("clip.mp4");
            osbtk::osb_client::EncodeVideoOptions encode;
            encode.input_pattern = (temp.path / "frames" / "frame_%04d.png").string();
            encode.output = clip_path;
            encode.fps = 2.0;
            const osbtk::sdk::Json clip = osbtk::osb_client::Media::encode_video(encode);

            const std::string audio_path = temp.file("extracted.wav");
            osbtk::osb_client::ExtractAudioOptions extract_audio;
            extract_audio.input = clip_path;
            extract_audio.output = audio_path;
            const auto audio_result = examples::attempt("Media.extractAudio", [&] {
                osbtk::osb_client::Media::extract_audio(extract_audio);
                return true;
            });
            if (!audio_result.ok) {
                audio_status = "unavailable";
            }

            osbtk::osb_client::StoryboardVideoOptions video;
            video.text = examples::OSB;
            video.resource_dir = temp.path.string();
            video.output = temp.file("storyboard.mp4");
            video.width = 320;
            video.height = 180;
            video.end = 0.1;
            video.fps = 2.0;
            const osbtk::sdk::Json storyboard = osbtk::osb_client::Media::export_storyboard(video);

            std::string summary = "{\"info\":" +
                osbtk::sdk::detail::quote(info.at("format").string()) +
                ",\"frames\":" +
                osbtk::sdk::detail::number(frames.at("count").number()) +
                ",\"clip\":" +
                osbtk::sdk::detail::number(clip.at("duration").number()) +
                ",\"audio\":" + osbtk::sdk::detail::quote(audio_status) + ",\"storyboard\":" +
                osbtk::sdk::detail::number(storyboard.at("duration").number()) + "}";
            return osbtk::sdk::detail::parse_json(summary);
        });

        if (results.ok) {
            examples::print_field("results", results.value);
        } else {
            examples::print_field("results", results.error);
        }
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
