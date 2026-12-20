#pragma once
// Live (2D) storyboard effects: main background, trademark, pulses.
#include "core.hpp"

#include <algorithm>
#include <cmath>
#include <string>
#include <vector>

namespace examples::angelic {

/// Authors the main background, overlays, smoke, god rays and flares.
inline void author_main(Generator& generator) {
    seed_rng(0);
    const auto layer = [&](const std::string& name, OsbLayer osb_layer) {
        return get_layer(generator, name, osb_layer);
    };

    Layer main_layer = layer("main", OsbLayer::Background);
    Sprite centered = create_sprite(main_layer, "centered.jpg", OsbOrigin::Centre, 320.0, 240.0);
    fade(centered, 0.0, 0.0);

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

    const auto background = [&](double start, double end, double opacity, bool fade_out) {
        Layer bg_layer = layer("bg", OsbLayer::Background);
        Sprite sprite = create_sprite(bg_layer, "sb/bg.jpg", OsbOrigin::Centre, 320.0, 240.0);
        const double scale_value = HEIGHT / 1080.0;
        const double real_fade_time = fade_out ? fade_time : 0.0;
        fade(sprite, start, opacity);
        fade(sprite, end, end + real_fade_time, opacity, 0.0);
        scale(sprite, start, scale_value);
    };
    const auto girl = [&](double start, double end, double opacity, double fade_in,
                          const std::string& layer_name, bool fade_out) {
        Layer girl_layer = layer(layer_name, layer_name == "girl" ? OsbLayer::Foreground
                                                                   : OsbLayer::Background);
        Sprite sprite =
            create_sprite(girl_layer, "sb/girl_faded.png", OsbOrigin::BottomCentre, 0.0, 0.0);
        const double scale_value = (HEIGHT / 901.0) * 0.88;
        const double real_fade_time = fade_out ? fade_time : 0.0;
        fade(sprite, start, start + fade_in, 0.0, opacity);
        fade(sprite, end, end + real_fade_time, opacity, 0.0);
        scale(sprite, start, scale_value);
        move(sprite, start, Vector2{350.0, 480.0});
    };
    const auto light_flare_center = [&](double start, double end, double opacity, double fade_in,
                                        double scale_value, bool flicker, double flicker_intensity,
                                        bool fade_out) {
        Layer flare_layer = layer("flare center", OsbLayer::Foreground);
        Sprite sprite = create_sprite(flare_layer, "sb/flare1.jpg", OsbOrigin::Centre, 0.0, 0.0);
        const double real_fade_time = fade_out ? fade_time : 0.0;
        additive(sprite, start, end + real_fade_time);
        rotate(sprite, start, end, 0.0, 3.14159265358979323846 * 2.0);
        if (flicker) {
            const double flicker_end = end - fade_time > 319295.0 ? 319295.0 : end - fade_time;
            for (double time = start; time < flicker_end; time += INT_BEAT) {
                fade(sprite, time, time + INT_BEAT, opacity, opacity / flicker_intensity);
            }
            fade(sprite, end - fade_time, end, opacity, 0.0);
        } else {
            fade(sprite, start, start + fade_in, 0.0, opacity);
            fade(sprite, end, end + real_fade_time, opacity, 0.0);
        }
        scale(sprite, start, scale_value);
        move(sprite, start, Vector2{320.0, 200.0});
    };
    const auto light_flare_highlight = [&](double start, double end) {
        const double opacity = 0.8;
        const double length = end - start;
        const double loop_count = std::max(1.0, std::floor(length / BEAT));
        Layer highlight_layer = layer("flare highlight", OsbLayer::Overlay);
        Sprite sprite =
            create_sprite(highlight_layer, "sb/flare2.jpg", OsbOrigin::Centre, 0.0, 0.0);
        additive(sprite, start, end);
        start_loop_group(sprite, start, loop_count);
        fade(sprite, 0.0, BEAT, opacity, opacity * 0.4);
        end_group(sprite);
        scale(sprite, start, 1.5);
        move(sprite, start, Vector2{320.0, 450.0});
    };
    const auto smoke = [&](double start, double end, int cloud_count, double divider,
                           double scale_value, double opacity, const std::string& layer_name) {
        const double duration = end - start;
        Layer target = layer(layer_name, layer_name == "smoke top" ? OsbLayer::Overlay
                                                                   : OsbLayer::Background);
        for (int index = 0; index < cloud_count; ++index) {
            const double random_fade = rnd(0.05, 0.2) * opacity;
            const double randomize_scale = rnd(0.8, 1.5);
            const int random_start_time =
                ri(static_cast<int>(start),
                   static_cast<int>(start + std::floor(duration / 2.0)));
            const int random_end_time =
                ri(random_start_time + 10000,
                   random_start_time + 10000 +
                       static_cast<int>(std::floor(duration / divider)));
            const int smoke_index = ri(0, 8);
            Sprite sprite = create_sprite(target, "sb/smoke/s" + std::to_string(smoke_index) + ".png",
                                          OsbOrigin::Centre, 0.0, 0.0);
            additive(sprite, random_start_time, random_end_time);
            color(sprite, random_start_time, COLOR.smoke);
            scale(sprite, random_start_time, scale_value * randomize_scale);
            fade(sprite, random_start_time, random_start_time + 2000.0, 0.0, random_fade);
            if (random_end_time < end) {
                fade(sprite, random_end_time - 2000.0, random_end_time, random_fade, 0.0);
            } else {
                fade(sprite, end, end + 1000.0, random_fade, 0.0);
            }
            const int y = ri(300, 500);
            const int x1 = ri(-107, 747);
            const int x2 = ri(-107, 747);
            move(sprite, random_start_time, random_end_time, Vector2{static_cast<double>(x1),
                                                                     static_cast<double>(y)},
                 Vector2{static_cast<double>(x2), static_cast<double>(y)});
        }
    };
    const auto vignette = [&](double start, double end, double fade_in_time,
                              double fade_out_time) {
        Layer vignette_layer = layer("vignette", OsbLayer::Overlay);
        Sprite sprite =
            create_sprite(vignette_layer, "sb/vignette.png", OsbOrigin::Centre, 320.0, 240.0);
        fade(sprite, start, start + fade_in_time, 0.0, vignette_opacity);
        fade(sprite, end - fade_out_time, end, vignette_opacity, 0.0);
        scale_vec(sprite, start, Vector2{WIDTH / 1920.0, HEIGHT / 1080.0});
    };
    const auto god_rays = [&](double start, double end, const std::string& layer_name) {
        const int light_count = 4;
        const double length = end - start;
        const int duration = ri(8000, 16000);
        for (int index = 0; index < light_count; ++index) {
            const int pos_x = static_cast<int>(godrays_width / light_count);
            const double pos_x_offset = std::fabs(854.0 - godrays_width) / 2.0;
            const double rotation_start =
                deg(90.0 + ri(-godrays_angle, godrays_angle));
            const double rotation_end =
                deg(90.0 + ri(-godrays_angle * 2, godrays_angle));
            Layer rays_layer = layer(layer_name, OsbLayer::Foreground);
            Sprite sprite =
                create_sprite(rays_layer, "sb/godray.png", OsbOrigin::CentreLeft,
                              pos_x_offset + static_cast<double>(pos_x * index), -50.0);
            scale_vec(sprite, start, Vector2{0.5 * 1.5, 1.0 * 1.5});
            additive(sprite, start, end);
            fade(sprite, start, start + fade_time, 0.0, 0.35);
            fade(sprite, end - fade_time, end, 0.35, 0.0);
            color(sprite, start, COLOR.white);
            start_loop_group(sprite, start, std::trunc(length / duration));
            rotate(sprite, OsbEasing::InOutSine, 0.0, duration / 2.0, rotation_start,
                   rotation_end);
            rotate(sprite, OsbEasing::InOutSine, duration / 2.0, duration, rotation_end,
                   rotation_start);
            end_group(sprite);
        }
    };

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
    vignette(kiai_start, kiai_end2, INT_BEAT * 3.0, fade_time);
    vignette(outro_start, outro_end, INT_BEAT * 2.0, fade_time);
}

/// Authors the intro trademark logo, masks and orbiting particles.
inline void author_trademark(Generator& generator) {
    seed_rng(0);
    Layer layer = get_layer(generator, "trademark", OsbLayer::Background);
    const double start_time = 0.0;
    const double logo_width = 258.0;
    const double logo_height = 120.0;
    Sprite bg = create_sprite(layer, "sb/trademark/p.png", OsbOrigin::Centre, 320.0, 240.0);
    Sprite logo = create_sprite(layer, "sb/trademark/tochi.png", OsbOrigin::Centre, 0.0, 0.0);
    Sprite logo2 = create_sprite(layer, "sb/trademark/tochi2.png", OsbOrigin::Centre, 0.0, 0.0);
    Sprite mask = create_sprite(layer, "sb/trademark/p.png", OsbOrigin::Centre, 0.0, 0.0);
    Sprite mask2 = create_sprite(layer, "sb/trademark/p.png", OsbOrigin::Centre, 0.0, 0.0);
    layer.create_sample("sb/trademark/voicetag2.ogg", start_time - 10000.0, 90.0);

    scale_vec(bg, start_time - 10000.0, Vector2{WIDTH, HEIGHT});
    fade(bg, start_time - 10000.0, start_time - 9000.0, 0.0, 1.0);
    fade(bg, start_time - 800.0, start_time, 1.0, 0.0);
    const Vector2 position{320.0, 240.0};
    move(logo2, start_time - 7200.0, position);
    color(logo2, start_time - 7200.0, COLOR.black);
    scale(logo2, OsbEasing::OutSine, start_time - 7200.0, start_time - 6300.0, 0.4, 0.5);
    fade(logo2, start_time - 7200.0, start_time - 6800.0, 0.0, 0.4);
    fade(logo2, start_time - 7200.0, start_time - 6300.0, 0.4, 0.0);
    move(logo, start_time - 7200.0, position);
    scale(logo, OsbEasing::OutBack, start_time - 7200.0, start_time - 6300.0, 0.6, 0.5);
    fade(logo, start_time - 7200.0, start_time - 6300.0, 0.0, 1.0);
    fade(logo, start_time - 1300.0, start_time - 800.0, 1.0, 0.0);

    const double s_time = start_time - 9000.0;
    const double stop = start_time - 7200.0;
    Layer particle_layer = get_layer(generator, "trademark particles", OsbLayer::Background);
    for (int index = 0; index < 50; ++index) {
        Sprite sprite =
            create_sprite(particle_layer, "sb/trademark/c.png", OsbOrigin::Centre, 0.0, 0.0);
        const int radius_start = ri(600, 854);
        const int radius_end = ri(200, 400);
        const double angle = rnd(0.0, 3.14159265358979323846 * 2.0);
        const Vector2 start_pos{320.0 + std::cos(angle) * radius_start,
                                240.0 + std::sin(angle) * radius_start};
        const Vector2 center{320.0 + std::cos(angle), 240.0 + std::sin(angle)};
        const Vector2 end_pos{320.0 + std::cos(angle) * radius_end,
                              240.0 + std::sin(angle) * radius_end};
        const double fade_value = rnd(0.2, 1.0);
        const double scale_value = rnd(0.1, 0.5);
        const int delay = ri(0, 2000);
        scale(sprite, s_time - 1000.0, scale_value);
        const double expanded_scale = scale_value * rnd(1.5, 4.0);
        scale(sprite, s_time + delay, stop, scale_value, expanded_scale);
        scale(sprite, stop, scale_value);
        color(sprite, s_time - 1000.0, COLOR.black);
        move(sprite, OsbEasing::OutSine, s_time - 1000.0, s_time + delay, start_pos, center);
        move(sprite, OsbEasing::OutElastic, stop, stop + 2000.0, center, end_pos);
        const int fade_start = static_cast<int>(s_time) - ri(500, 1000);
        fade(sprite, fade_start, s_time, 0.0, fade_value);
        fade(sprite, start_time - 1300.0, start_time - 800.0, fade_value, 0.0);
        rotate(mask, stop + 1400.0, deg(20.0));
        scale_vec(mask, stop + 1400.0, Vector2{30.0, logo_height * 0.5 + 30.0});
        move(mask, OsbEasing::InOutExpo, stop + 1400.0, stop + 2900.0,
             Vector2{320.0 + logo_width / 2.7, 235.0}, Vector2{320.0 - logo_width / 2.7, 235.0});
        rotate(mask2, stop + 2500.0, deg(100.0));
        scale_vec(mask2, stop + 2500.0, Vector2{30.0, logo_width * 0.5 + 30.0});
        move(mask2, OsbEasing::InOutExpo, stop + 2500.0, stop + 4000.0,
             Vector2{320.0, 235.0 - logo_height * 0.5}, Vector2{320.0, 235.0 + logo_height * 0.5});
    }
}

/// Authors the full-screen additive pixel pulses on the beat hits.
inline void author_pulses(Generator& generator) {
    seed_rng(0);
    Layer pulses_layer = get_layer(generator, "pulses", OsbLayer::Overlay);
    Layer foreground = get_layer(generator, "pulses foreground", OsbLayer::Foreground);
    const Vector2 scale_value{WIDTH, HEIGHT};
    const auto pulse_out = [&](Layer& layer, const std::vector<double>& hits, double fade_time,
                               double fade_value, const Color& color_value, bool additive_flag) {
        for (const double hit : hits) {
            Sprite sprite = create_sprite(layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0);
            if (color_value.r != 1.0 || color_value.g != 1.0 || color_value.b != 1.0) {
                color(sprite, hit, color_value);
            }
            if (additive_flag) additive(sprite, hit, hit + fade_time);
            fade(sprite, hit, hit + fade_time, fade_value, 0.0);
            scale_vec(sprite, hit, scale_value);
        }
    };
    const auto pulse_in = [&](Layer& layer, const std::vector<double>& hits, double fade_time,
                              double fade_value, const Color& color_value, bool additive_flag) {
        for (const double hit : hits) {
            Sprite sprite = create_sprite(layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0);
            if (color_value.r != 1.0 || color_value.g != 1.0 || color_value.b != 1.0) {
                color(sprite, hit, color_value);
            }
            if (additive_flag) additive(sprite, hit - fade_time, hit);
            fade(sprite, hit - fade_time, hit, 0.0, fade_value);
            scale_vec(sprite, hit, scale_value);
        }
    };
    pulse_out(pulses_layer, {73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795},
              1000.0, 0.35, COLOR.antiqueWhite, true);
    pulse_in(pulses_layer, {117249}, 500.0, 0.35, COLOR.antiqueWhite, true);
    pulse_out(pulses_layer, {117249}, 3000.0, 0.35, COLOR.antiqueWhite, true);
    pulse_out(pulses_layer, {175431}, 5000.0, 0.15, COLOR.antiqueWhite, true);
    pulse_out(pulses_layer, {189976}, 5000.0, 0.05, COLOR.antiqueWhite, true);
    pulse_in(foreground, {59067}, INT_BEAT * 4.0, 1.0, COLOR.white, false);
    pulse_out(foreground, {59067}, INT_BEAT * 4.0, 0.35, COLOR.antiqueWhite, true);
    pulse_in(foreground, {204522}, INT_BEAT * 4.0, 1.0, COLOR.white, false);
    pulse_out(foreground, {204522}, INT_BEAT * 3.0, 1.0, COLOR.white, false);
    pulse_out(pulses_layer, {204522}, INT_BEAT * 3.0, 0.35, COLOR.antiqueWhite, true);
}

}  // namespace examples::angelic
