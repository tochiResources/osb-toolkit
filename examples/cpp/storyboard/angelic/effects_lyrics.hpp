#pragma once
// Floating credit lines rendered through the runtime generator layer text API.
// Each line is a text group whose letters are animated independently on the beat.
#include <string>
#include <vector>

#include "beatmap.hpp"

namespace examples::angelic {
using osbtk::osb_client::Generator;
using osbtk::osb_client::Group;
using osbtk::osb_client::Layer;
using osbtk::osb_client::LayerTextCreateOptions;
using osbtk::osb_client::Sprite;
using osbtk::osb_client::TextStyle;
using osbtk::sdk::CommandRequestKind;
using osbtk::sdk::OsbEasing;
using osbtk::sdk::OsbLayer;
using osbtk::sdk::OsbOrigin;
using osbtk::sdk::Vector2;

/// Authors the three credit lines and their per-letter pulse animation.
inline void addLyrics(Generator& generator) {
    // ## Text lines

    Layer layer = generator.get_layer("lyrics", OsbLayer::Background);
    const double section_start = 117249.0;
    const double section_end = 204522.0;
    const double lyrics_beat = std::trunc(generator.beat_duration_at(168158.0));

    struct Line {
        std::string text;
        double y = 0.0;
    };

    const std::vector<Line> lines = {
        {"beatmap : lince cosmico", 200.0},
        {"storyboard : tochiii", 260.0},
        {"hitsounds : ttmnzk", 320.0},
    };

    std::vector<double> pulse_times = {160886.0, 162022.0, 162476.0, 162704.0,
                                       164522.0, 166340.0, 167476.0};

    for (double time = 168158.0; time < 174295.0; time += lyrics_beat) {
        pulse_times.push_back(time);
    }

    for (const Line& line : lines) {
        LayerTextCreateOptions options;
        options.text = line.text;
        options.position = Vector2{320.0, line.y};
        options.unit = "Letter";
        TextStyle style;
        style.size = 20.0;
        options.style = style;
        options.anchor = OsbOrigin::Centre;
        options.directory = "sb/lyrics";
        Group text = layer.create_text(options);
        text.command(CommandRequestKind::Fade, section_start, section_start + 100.0, 0.0, 1.0);
        text.command(CommandRequestKind::Fade, section_end - 100.0, section_end, 1.0, 0.0);

        text.command(CommandRequestKind::Move, OsbEasing::OutSine, section_start,
                     section_start + 600.0, Vector2{340.0, line.y + 20.0},
                     Vector2{320.0, line.y});

        const std::size_t letter_count = text.sprites().at("sprites").array().size();

        for (std::size_t index = 0; index < letter_count; ++index) {
            Sprite letter = text.get_sprite(static_cast<int>(index));

            for (const double base : pulse_times) {
                letter.command(CommandRequestKind::Scale, OsbEasing::OutExpo, base + 13.0,
                               base + 143.0, 2.5, 1.0);
            }
        }
    }
}

}  // namespace examples::angelic
