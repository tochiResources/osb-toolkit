#pragma once
// Live 2D storyboard effects: main background, trademark, pulses.
#include <algorithm>
#include <cmath>
#include <initializer_list>
#include <string>
#include <vector>

#include "beatmap.hpp"

namespace examples::angelic {
using osbtk::osb_client::Generator;
using osbtk::osb_client::Layer;
using osbtk::osb_client::Sprite;
using osbtk::sdk::CommandRequestKind;
using osbtk::sdk::OsbEasing;
using osbtk::sdk::OsbLayer;
using osbtk::sdk::OsbOrigin;
using osbtk::osb_client::StoryboardField;
using osbtk::sdk::Vector2;

/// Authors the main background, overlays, smoke, god rays and flares.
inline void addMain(Generator& generator) {
    // ## Setup

    generator.seed(0);

    Layer main_layer = generator.get_layer("main", OsbLayer::Background);
    Sprite centered = main_layer.create_sprite("centered.jpg", OsbOrigin::Centre);
    centered.command(CommandRequestKind::Move, 0.0, Vector2{320.0, 240.0});
    centered.command(CommandRequestKind::Fade, 0.0, 0.0);

    // Section times in milliseconds: the intro, the kiai sections and the outro.
    const double intro_start = 885.0;
    const double intro_start2 = 26340.0;
    const double intro_end = 59067.0;
    const double outro_start = 291795.0;
    const double outro_end = 320885.0;
    const double kiai_start = 204522.0;
    const double kiai_end = 233613.0;
    const double kiai_end2 = 262704.0;
    const double fade_time = 200.0;
    const int smoke_count = 100;
    const double smoke_size = 0.5;
    const int godrays_width = 640;
    const int godrays_angle = 10;
    const double vignette_opacity = 0.5;

    // ## Builders

    const auto background = [&](double start, double end, double opacity, bool fade_out) {
        Layer bg_layer = generator.get_layer("bg", OsbLayer::Background);
        Sprite sprite = bg_layer.create_sprite("sb/bg.jpg", OsbOrigin::Centre);
        sprite.command(CommandRequestKind::Move, start, Vector2{320.0, 240.0});
        const double scale_value = StoryboardField::Height / 1080.0;
        const double real_fade_time = fade_out ? fade_time : 0.0;
        sprite.command(CommandRequestKind::Fade, start, opacity);
        sprite.command(CommandRequestKind::Fade, end, end + real_fade_time, opacity, 0.0);
        sprite.command(CommandRequestKind::Scale, start, scale_value);
    };

    // The character art, anchored at the bottom. The intro copy sits on a background layer so the
    // flare draws over it.
    const auto girl = [&](double start, double end, double opacity, double fade_in,
                          const std::string& layer_name, bool fade_out) {
        Layer girl_layer = generator.get_layer(
            layer_name, layer_name == "girl" ? OsbLayer::Foreground : OsbLayer::Background);

        Sprite sprite = girl_layer.create_sprite("sb/girl_faded.png", OsbOrigin::BottomCentre);
        const double scale_value = (StoryboardField::Height / 901.0) * 0.88;
        const double real_fade_time = fade_out ? fade_time : 0.0;
        sprite.command(CommandRequestKind::Fade, start, start + fade_in, 0.0, opacity);
        sprite.command(CommandRequestKind::Fade, end, end + real_fade_time, opacity, 0.0);
        sprite.command(CommandRequestKind::Scale, start, scale_value);
        sprite.command(CommandRequestKind::Move, start, Vector2{350.0, 480.0});
    };

    // A flare that turns once over its window. With `flicker`, it dims on every beat instead of
    // fading in.
    const auto light_flare_center = [&](double start, double end, double opacity,
                                        double fade_in, double scale_value, bool flicker,
                                        double flicker_intensity, bool fade_out) {
        Layer flare_layer = generator.get_layer("flare center", OsbLayer::Foreground);
        Sprite sprite = flare_layer.create_sprite("sb/flare1.jpg", OsbOrigin::Centre);
        const double real_fade_time = fade_out ? fade_time : 0.0;
        sprite.command(CommandRequestKind::Additive, start, end + real_fade_time, 1.0, 1.0);

        sprite.command(CommandRequestKind::Rotate, start, end, 0.0,
                       osbtk::osb_client::Math::TWO_PI);

        if (flicker) {
            const double time_step = std::trunc(generator.beat_duration_at(start));
            const double flicker_end = end - fade_time > 319295.0 ? 319295.0 : end - fade_time;

            for (double time = start; time < flicker_end; time += time_step) {
                sprite.command(CommandRequestKind::Fade, time, time + time_step, opacity,
                               opacity / flicker_intensity);
            }

            sprite.command(CommandRequestKind::Fade, end - fade_time, end, opacity, 0.0);
        } else {
            sprite.command(CommandRequestKind::Fade, start, start + fade_in, 0.0, opacity);
            sprite.command(CommandRequestKind::Fade, end, end + real_fade_time, opacity, 0.0);
        }

        sprite.command(CommandRequestKind::Scale, start, scale_value);
        sprite.command(CommandRequestKind::Move, start, Vector2{320.0, 200.0});
    };

    // A flare that pulses once per beat: a loop group repeats one fade for the length of the
    // window.
    const auto light_flare_highlight = [&](double start, double end) {
        const double opacity = 0.8;
        const double length = end - start;
        const double beat_duration = generator.beat_duration_at(start);
        const double loop_count = std::max(1.0, std::floor(length / beat_duration));
        Layer highlight_layer = generator.get_layer("flare highlight", OsbLayer::Overlay);
        Sprite sprite = highlight_layer.create_sprite("sb/flare2.jpg", OsbOrigin::Centre);
        sprite.command(CommandRequestKind::Additive, start, end, 1.0, 1.0);
        sprite.start_loop_group(start, loop_count);
        sprite.command(CommandRequestKind::Fade, 0.0, beat_duration, opacity, opacity * 0.4);
        sprite.end_group();
        sprite.command(CommandRequestKind::Scale, start, 1.5);
        sprite.command(CommandRequestKind::Move, start, Vector2{320.0, 450.0});
    };

    // Smoke clouds: each gets a random texture, size, opacity, height and drift across the screen,
    // starting in the first half of the window.
    const auto smoke = [&](double start, double end, int cloud_count, double divider,
                           double scale_value, double opacity, const std::string& layer_name) {
        const double duration = end - start;

        Layer target = generator.get_layer(
            layer_name, layer_name == "smoke top" ? OsbLayer::Overlay : OsbLayer::Background);

        for (int index = 0; index < cloud_count; ++index) {
            const double random_fade = generator.random(0.05, 0.2) * opacity;
            const double randomize_scale = generator.random(0.8, 1.5);

            const int random_start_time = static_cast<int>(
                generator
                    .random_int(static_cast<int>(start),
                                static_cast<int>(start + std::floor(duration / 2.0)))
                    .at("value")
                    .number());

            const int random_end_time = static_cast<int>(
                generator
                    .random_int(
                        random_start_time + 10000,
                        random_start_time + 10000 +
                            static_cast<int>(std::floor(duration / divider)))
                    .at("value")
                    .number());

            const int smoke_index = static_cast<int>(
                generator.random_int(0, 8).at("value").number());

            Sprite sprite = target.create_sprite(
                "sb/smoke/s" + std::to_string(smoke_index) + ".png", OsbOrigin::Centre);

            sprite.command(CommandRequestKind::Additive, random_start_time, random_end_time, 1.0,
                           1.0);

            sprite.command(
                CommandRequestKind::Color,
                static_cast<double>(random_start_time),
                SMOKE
            );

            sprite.command(CommandRequestKind::Scale, static_cast<double>(random_start_time),
                           scale_value * randomize_scale);

            sprite.command(CommandRequestKind::Fade, static_cast<double>(random_start_time),
                           random_start_time + 2000.0, 0.0, random_fade);

            if (random_end_time < end) {
                sprite.command(CommandRequestKind::Fade, random_end_time - 2000.0,
                               random_end_time, random_fade, 0.0);
            } else {
                sprite.command(CommandRequestKind::Fade, end, end + 1000.0, random_fade, 0.0);
            }

            const int y = static_cast<int>(generator.random_int(300, 500).at("value").number());

            const int x1 =
                static_cast<int>(generator.random_int(-107, 747).at("value").number());

            const int x2 =
                static_cast<int>(generator.random_int(-107, 747).at("value").number());

            sprite.command(CommandRequestKind::Move, static_cast<double>(random_start_time),
                           static_cast<double>(random_end_time),
                           Vector2{static_cast<double>(x1), static_cast<double>(y)},
                           Vector2{static_cast<double>(x2), static_cast<double>(y)});
        }
    };

    // Darkened screen edges, stretched to the widescreen playfield.
    const auto vignette = [&](double start, double end, double fade_in_time,
                              double fade_out_time) {
        Layer vignette_layer = generator.get_layer("vignette", OsbLayer::Overlay);
        Sprite sprite = vignette_layer.create_sprite("sb/vignette.png", OsbOrigin::Centre);
        sprite.command(CommandRequestKind::Move, start, Vector2{320.0, 240.0});

        sprite.command(CommandRequestKind::Fade, start, start + fade_in_time, 0.0,
                       vignette_opacity);

        sprite.command(CommandRequestKind::Fade, end - fade_out_time, end, vignette_opacity, 0.0);

        sprite.command(CommandRequestKind::ScaleVec, start,
                       Vector2{StoryboardField::WidthWidescreen / 1920.0,
                               StoryboardField::Height / 1080.0});
    };

    // Light rays hanging from the top edge, swinging side to side in a loop.
    const auto god_rays = [&](double start, double end, const std::string& layer_name) {
        const int light_count = 4;
        const double length = end - start;

        const int duration = static_cast<int>(
            generator.random_int(8000, 16000).at("value").number());

        for (int index = 0; index < light_count; ++index) {
            const int pos_x = static_cast<int>(godrays_width / light_count);
            const double pos_x_offset = std::fabs(854.0 - godrays_width) / 2.0;

            const double rotation_start = osbtk::osb_client::Math::radians(
                90.0 + static_cast<int>(generator
                                            .random_int(-godrays_angle, godrays_angle)
                                            .at("value")
                                            .number()));

            const double rotation_end = osbtk::osb_client::Math::radians(
                90.0 + static_cast<int>(generator
                                            .random_int(-godrays_angle * 2, godrays_angle)
                                            .at("value")
                                            .number()));

            Layer rays_layer = generator.get_layer(layer_name, OsbLayer::Foreground);
            Sprite sprite = rays_layer.create_sprite("sb/godray.png", OsbOrigin::CentreLeft);

            sprite.command(CommandRequestKind::Move, start,
                           Vector2{pos_x_offset + static_cast<double>(pos_x * index), -50.0});

            sprite.command(CommandRequestKind::ScaleVec, start, Vector2{0.5 * 1.5, 1.0 * 1.5});
            sprite.command(CommandRequestKind::Additive, start, end, 1.0, 1.0);
            sprite.command(CommandRequestKind::Fade, start, start + fade_time, 0.0, 0.35);
            sprite.command(CommandRequestKind::Fade, end - fade_time, end, 0.35, 0.0);
            sprite.command(CommandRequestKind::Color, start, WHITE);
            sprite.start_loop_group(start, std::trunc(length / duration));

            sprite.command(CommandRequestKind::Rotate, OsbEasing::InOutSine, 0.0, duration / 2.0,
                           rotation_start, rotation_end);

            sprite.command(CommandRequestKind::Rotate, OsbEasing::InOutSine, duration / 2.0,
                           duration, rotation_end, rotation_start);

            sprite.end_group();
        }
    };

    // ## Render calls

    background(intro_start, intro_end, 0.1, false);
    background(kiai_start, kiai_end2, 1.0, true);
    background(outro_start, outro_end, 0.1, true);
    girl(intro_start, intro_end, 0.3, 3000.0, "girl intro", false);
    girl(kiai_start, kiai_end2, 1.0, 0.0, "girl", true);
    girl(outro_start, outro_end, 0.3, 0.0, "girl", true);
    light_flare_center(intro_start, intro_end, 0.8, 3000.0, 0.5, false, 1.5, false);
    light_flare_center(kiai_start, kiai_end2, 0.3, 0.0, 1.0, false, 1.5, true);
    light_flare_center(outro_start, outro_end, 0.8, 0.0, 0.5, true, 1.5, true);
    light_flare_highlight(kiai_start, kiai_end);
    smoke(intro_start2, intro_end, smoke_count, 4.0, smoke_size, 0.6, "smoke top");
    smoke(kiai_start, kiai_end2, smoke_count, 4.0, smoke_size * 2.0, 1.0, "smoke bottom");
    smoke(kiai_start, kiai_end2, smoke_count, 4.0, smoke_size, 1.0, "smoke top");
    god_rays(kiai_start, kiai_end2, "godrays");
    const double beat_duration = std::trunc(generator.beat_duration_at(204522.0));
    vignette(kiai_start, kiai_end2, beat_duration * 3.0, fade_time);
    vignette(outro_start, outro_end, beat_duration * 2.0, fade_time);
}

/// Authors the intro trademark logo, masks and orbiting particles.
inline void addTrademark(Generator& generator) {
    // ## Trademark card

    generator.seed(0);
    Layer layer = generator.get_layer("trademark", OsbLayer::Background);
    const double start_time = 0.0;
    const double logo_width = 258.0;
    const double logo_height = 120.0;
    Sprite bg = layer.create_sprite("sb/trademark/p.png", OsbOrigin::Centre);
    bg.command(CommandRequestKind::Move, start_time - 10000.0, Vector2{320.0, 240.0});
    Sprite logo = layer.create_sprite("sb/trademark/tochi.png", OsbOrigin::Centre);

    // The logo, a shadow copy behind it and two masks that wipe across it.
    Sprite logo2 = layer.create_sprite("sb/trademark/tochi2.png", OsbOrigin::Centre);
    Sprite mask = layer.create_sprite("sb/trademark/p.png", OsbOrigin::Centre);
    Sprite mask2 = layer.create_sprite("sb/trademark/p.png", OsbOrigin::Centre);

    generator.get_layer("trademark", OsbLayer::Background)
        .create_sample("sb/trademark/voicetag2.ogg", start_time - 10000.0, 90.0);

    bg.command(CommandRequestKind::ScaleVec, start_time - 10000.0,
               Vector2{StoryboardField::WidthWidescreen, StoryboardField::Height});

    bg.command(CommandRequestKind::Fade, start_time - 10000.0, start_time - 9000.0, 0.0, 1.0);
    bg.command(CommandRequestKind::Fade, start_time - 800.0, start_time, 1.0, 0.0);
    const Vector2 position{320.0, 240.0};
    logo2.command(CommandRequestKind::Move, start_time - 7200.0, position);
    logo2.command(CommandRequestKind::Color, start_time - 7200.0, BLACK);

    logo2.command(CommandRequestKind::Scale, OsbEasing::OutSine, start_time - 7200.0,
                  start_time - 6300.0, 0.4, 0.5);

    logo2.command(CommandRequestKind::Fade, start_time - 7200.0, start_time - 6800.0, 0.0, 0.4);
    logo2.command(CommandRequestKind::Fade, start_time - 7200.0, start_time - 6300.0, 0.4, 0.0);
    logo.command(CommandRequestKind::Move, start_time - 7200.0, position);

    logo.command(CommandRequestKind::Scale, OsbEasing::OutBack, start_time - 7200.0,
                 start_time - 6300.0, 0.6, 0.5);

    logo.command(CommandRequestKind::Fade, start_time - 7200.0, start_time - 6300.0, 0.0, 1.0);
    logo.command(CommandRequestKind::Fade, start_time - 1300.0, start_time - 800.0, 1.0, 0.0);

    // ## Orbiting particles

    const double s_time = start_time - 9000.0;
    const double stop = start_time - 7200.0;

    // Particles fly in from outside the screen, gather around the logo, then burst outward when it
    // appears.
    Layer particle_layer = generator.get_layer("trademark particles", OsbLayer::Background);

    for (int index = 0; index < 50; ++index) {
        Sprite sprite = particle_layer.create_sprite("sb/trademark/c.png", OsbOrigin::Centre);

        const int radius_start = static_cast<int>(
            generator.random_int(600, 854).at("value").number());

        const int radius_end = static_cast<int>(
            generator.random_int(200, 400).at("value").number());

        const double angle = generator.random(0.0, osbtk::osb_client::Math::TWO_PI);

        const Vector2 start_pos{320.0 + std::cos(angle) * radius_start,
                                240.0 + std::sin(angle) * radius_start};

        const Vector2 center{320.0 + std::cos(angle), 240.0 + std::sin(angle)};

        const Vector2 end_pos{320.0 + std::cos(angle) * radius_end,
                              240.0 + std::sin(angle) * radius_end};

        const double fade_value = generator.random(0.2, 1.0);
        const double scale_value = generator.random(0.1, 0.5);
        const int delay = static_cast<int>(generator.random_int(0, 2000).at("value").number());
        sprite.command(CommandRequestKind::Scale, s_time - 1000.0, scale_value);

        sprite.command(CommandRequestKind::Scale, s_time + delay, stop, scale_value,
                       scale_value * generator.random(1.5, 4.0));

        sprite.command(CommandRequestKind::Scale, stop, scale_value);
        sprite.command(CommandRequestKind::Color, s_time - 1000.0, BLACK);

        sprite.command(CommandRequestKind::Move, OsbEasing::OutSine, s_time - 1000.0,
                       s_time + delay, start_pos, center);

        sprite.command(CommandRequestKind::Move, OsbEasing::OutElastic, stop, stop + 2000.0,
                       center, end_pos);

        const int fade_delay =
            static_cast<int>(generator.random_int(500, 1000).at("value").number());

        sprite.command(CommandRequestKind::Fade, s_time - static_cast<double>(fade_delay), s_time,
                       0.0, fade_value);

        sprite.command(CommandRequestKind::Fade, start_time - 1300.0, start_time - 800.0,
                       fade_value, 0.0);

        mask.command(CommandRequestKind::Rotate, stop + 1400.0,
                     osbtk::osb_client::Math::radians(20.0));

        mask.command(CommandRequestKind::ScaleVec, stop + 1400.0,
                     Vector2{30.0, logo_height * 0.5 + 30.0});

        mask.command(CommandRequestKind::Move, OsbEasing::InOutExpo, stop + 1400.0, stop + 2900.0,
                     Vector2{320.0 + logo_width / 2.7, 235.0},
                     Vector2{320.0 - logo_width / 2.7, 235.0});

        mask2.command(CommandRequestKind::Rotate, stop + 2500.0,
                      osbtk::osb_client::Math::radians(100.0));

        mask2.command(CommandRequestKind::ScaleVec, stop + 2500.0,
                      Vector2{30.0, logo_width * 0.5 + 30.0});

        mask2.command(CommandRequestKind::Move, OsbEasing::InOutExpo, stop + 2500.0, stop + 4000.0,
                      Vector2{320.0, 235.0 - logo_height * 0.5},
                      Vector2{320.0, 235.0 + logo_height * 0.5});
    }
}

/// Authors the full-screen additive pixel pulses on the beat hits.
inline void addPulses(Generator& generator) {
    // ## Pulse builders

    generator.seed(0);
    const osbtk::sdk::Color4 antique_white = osbtk::sdk::Color4::from_rgba8(250, 235, 215);
    Layer pulses_layer = generator.get_layer("pulses", OsbLayer::Overlay);
    Layer foreground = generator.get_layer("pulses foreground", OsbLayer::Foreground);
    const Vector2 scale_value{StoryboardField::WidthWidescreen, StoryboardField::Height};

    // A full-screen flash on each hit time that fades out.
    const auto pulse_out = [&](Layer& layer, const std::vector<double>& hits, double fade_time,
                               double fade_value, const osbtk::sdk::Color4& color_value,
                               bool additive_flag) {
        for (const double hit : hits) {
            Sprite sprite = layer.create_sprite("sb/pixel.png", OsbOrigin::Centre);
            sprite.command(CommandRequestKind::Move, hit, Vector2{320.0, 240.0});

            if (color_value.r != 1.0 || color_value.g != 1.0 || color_value.b != 1.0) {
                sprite.command(CommandRequestKind::Color, hit, color_value);
            }

            if (additive_flag) {
                sprite.command(CommandRequestKind::Additive, hit, hit + fade_time, 1.0, 1.0);
            }

            sprite.command(CommandRequestKind::Fade, hit, hit + fade_time, fade_value, 0.0);
            sprite.command(CommandRequestKind::ScaleVec, hit, scale_value);
        }
    };

    // A full-screen glow that fades in and ends on each hit time.
    const auto pulse_in = [&](Layer& layer, const std::vector<double>& hits, double fade_time,
                              double fade_value, const osbtk::sdk::Color4& color_value,
                              bool additive_flag) {
        for (const double hit : hits) {
            Sprite sprite = layer.create_sprite("sb/pixel.png", OsbOrigin::Centre);
            sprite.command(CommandRequestKind::Move, hit - fade_time, Vector2{320.0, 240.0});

            if (color_value.r != 1.0 || color_value.g != 1.0 || color_value.b != 1.0) {
                sprite.command(CommandRequestKind::Color, hit, color_value);
            }

            if (additive_flag) {
                sprite.command(CommandRequestKind::Additive, hit - fade_time, hit, 1.0, 1.0);
            }

            sprite.command(CommandRequestKind::Fade, hit - fade_time, hit, 0.0, fade_value);
            sprite.command(CommandRequestKind::ScaleVec, hit, scale_value);
        }
    };

    // ## Pulse schedule

    const double beat_duration = std::trunc(generator.beat_duration_at(204522.0));

    pulse_out(pulses_layer, {73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795},
              1000.0, 0.35, antique_white, true);

    pulse_in(pulses_layer, {117249}, 500.0, 0.35, antique_white, true);
    pulse_out(pulses_layer, {117249}, 3000.0, 0.35, antique_white, true);
    pulse_out(pulses_layer, {175431}, 5000.0, 0.15, antique_white, true);
    pulse_out(pulses_layer, {189976}, 5000.0, 0.05, antique_white, true);
    pulse_in(foreground, {59067}, beat_duration * 4.0, 1.0, WHITE, false);
    pulse_out(foreground, {59067}, beat_duration * 4.0, 0.35, antique_white, true);
    pulse_in(foreground, {204522}, beat_duration * 4.0, 1.0, WHITE, false);
    pulse_out(foreground, {204522}, beat_duration * 3.0, 1.0, WHITE, false);
    pulse_out(pulses_layer, {204522}, beat_duration * 3.0, 0.35, antique_white, true);
}

}  // namespace examples::angelic
