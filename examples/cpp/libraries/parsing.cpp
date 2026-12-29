// Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        examples::TempDir temp("libraries-parsing");
        const std::string osu_path = temp.file("map.osu");
        const std::string osz_path = temp.file("map.osz");
        const std::string osz_dir = temp.file("osz");
        examples::write_text(osu_path, examples::OSU);
        std::filesystem::create_directories(osz_dir);

        osbtk::osb_client::TextRequestOptions text_options;
        text_options.text = examples::OSU;

        // Parse `.osu` and `.osb` text into objects.
        const osbtk::sdk::Beatmap beatmap = osbtk::osb_client::Parsing::parse_osu(text_options);
        examples::print_field("audio", beatmap.audio_filename);

        text_options.text = examples::OSB;
        const osbtk::sdk::Json parsed_osb = osbtk::osb_client::Parsing::parse_osb(text_options);
        examples::print_field("parsedOsb", parsed_osb.at("spriteCount").number());

        // Curve simplification lives on Curve; .osu export and .osz archives on IO.
        const osbtk::sdk::PointList simplified =
            osbtk::osb_client::Curve::simplify({{0.0, 0.0}, {1.0, 0.05}, {2.0, 0.0}}, 0.1);

        examples::print_field("simplified", static_cast<int>(simplified.points.size()));

        // Write the beatmap back as `.osu` text.
        const osbtk::sdk::Json exported_osu =
            osbtk::osb_client::IO::export_osu(osbtk::osb_client::BeatmapModel(beatmap));

        examples::print_field("exportedOsu",
                              static_cast<int>(exported_osu.at("text").string().size()));

        const auto export_archive = examples::attempt("IO.exportOsz", [&] {
            return osbtk::osb_client::IO::export_osz(osz_path, {osu_path});
        });

        if (export_archive.ok) {
            examples::print_field("exportArchive", export_archive.value);
        } else {
            examples::print_field("exportArchive", export_archive.error);
        }

        const auto import_archive = examples::attempt("IO.importOsz", [&] {
            return osbtk::osb_client::IO::import_osz(osz_path, osz_dir);
        });

        if (import_archive.ok) {
            examples::print_field("importArchive", import_archive.value);
        } else {
            examples::print_field("importArchive", import_archive.error);
        }
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
