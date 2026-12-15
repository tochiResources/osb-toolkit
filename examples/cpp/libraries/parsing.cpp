// Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives.
#include "../shared/helpers.hpp"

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
        const osbtk::sdk::Beatmap beatmap = osbtk::osb_client::Parsing::parse_osu(text_options);
        examples::print_field("audio", beatmap.audio_filename);

        const auto parsed_file = examples::attempt("Parsing.parseOsuFile", [&] {
            osbtk::osb_client::PathOptions path_options;
            path_options.path = osu_path;
            return osbtk::osb_client::Parsing::parse_osu_file(path_options);
        });
        if (parsed_file.ok) {
            examples::print_field("parsedFile", parsed_file.value.title);
        } else {
            examples::print_field("parsedFile", parsed_file.error);
        }

        text_options.text = examples::OSB;
        const osbtk::sdk::Json parsed_osb = osbtk::osb_client::Parsing::parse_osb(text_options);
        examples::print_field("parsedOsb", parsed_osb.at("spriteCount").number());

        osbtk::osb_client::SimplifyOptions simplify;
        simplify.points = {{0.0, 0.0}, {1.0, 0.05}, {2.0, 0.0}};
        simplify.tolerance = 0.1;
        examples::print_field("simplified",
                              static_cast<int>(osbtk::osb_client::Parsing::simplify(simplify).points.size()));

        osbtk::osb_client::ExportOsuOptions export_osu;
        export_osu.beatmap = osbtk::osb_client::BeatmapModel(beatmap);
        const osbtk::sdk::Json exported_osu = osbtk::osb_client::Parsing::export_osu(export_osu);
        examples::print_field("exportedOsu",
                              static_cast<int>(exported_osu.at("text").string().size()));

        const auto export_archive = examples::attempt("Parsing.exportOsz", [&] {
            osbtk::osb_client::OszExportOptions options;
            options.output = osz_path;
            options.files = {osu_path};
            return osbtk::osb_client::Parsing::export_osz(options);
        });
        if (export_archive.ok) {
            examples::print_field("exportArchive", export_archive.value);
        } else {
            examples::print_field("exportArchive", export_archive.error);
        }

        const auto import_archive = examples::attempt("Parsing.importOsz", [&] {
            osbtk::osb_client::OszImportOptions options;
            options.path = osz_path;
            options.output_dir = osz_dir;
            return osbtk::osb_client::Parsing::import_osz(options);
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
