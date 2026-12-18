// Text: styled text rendered to PNGs, split into letters, words or lines, and
// placed as storyboard sprites. Glyph atlases cover prepared bitmap fonts.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        examples::TempDir temp("libraries-text");

        // An empty font uses the built-in bitmap font; effects apply to every image.
        osbtk::osb_client::ImageColor black;
        black.a = 255;
        osbtk::osb_client::ImageOutline outline;
        outline.width = 2;
        outline.color = black;
        osbtk::osb_client::ImageOptions effects;
        effects.outline = outline;

        osbtk::osb_client::TextStyle style;
        style.size = 32.0;
        style.color = osbtk::sdk::Color4::White;
        style.letter_spacing = 2.0;
        style.effects = effects;

        const osbtk::sdk::Json metrics = osbtk::osb_client::Text::measure("Hello osbTK", style);
        const osbtk::sdk::Json image = osbtk::osb_client::Text::render("Hello osbTK", temp.file("title.png"), style);
        examples::print_field("width", metrics.at("width").number());
        examples::print_field("image", image.at("width").number());

        // One PNG per word; cleanup removes stale unit images from the folder.
        osbtk::osb_client::TextUnitsOptions units_options;
        units_options.cleanup = true;
        const osbtk::sdk::Json words = osbtk::osb_client::Text::render_units(
            "Hello wide world", temp.file("words"), "Word", style, units_options);
        examples::print_field("words", static_cast<int>(words.at("units").array().size()));

        // create_text places one sprite per letter inside a new group on the layer.
        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                osbtk::osb_client::GeneratorContextOptions context;
                context.mapset_path = temp.path.string();
                sb.configure_context(std::nullopt, context);

                osbtk::osb_client::LayerTextCreateOptions placement;
                placement.anchor = osbtk::sdk::OsbOrigin::Centre;
                const osbtk::sdk::Json text = sb.get_layer("Foreground").create_text(
                    "HELLO", osbtk::sdk::Vector2{320.0, 240.0}, "Letter", style, placement);
                examples::print_field("letters", static_cast<int>(text.at("sprites").array().size()));
                examples::print_field("sprites", sb.sprite_count());
            });

        // A prepared glyph atlas lays out one sprite per glyph.
        osbtk::osb_client::TextLayoutOptions layout_options;
        layout_options.text = "AB";
        layout_options.atlas.line_height = 16.0;
        layout_options.atlas.glyphs =
            R"({"A":{"sprite":"sb/a.png","advance":12,"width":10,"height":12},)"
            R"("B":{"sprite":"sb/b.png","advance":11,"width":10,"height":12}})";
        const osbtk::sdk::Json layout = osbtk::osb_client::Text::layout(layout_options);
        examples::print_field("layout", static_cast<int>(layout.at("glyphs").array().size()));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
