// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <optional>
#include <stdexcept>
#include <string>
#include <utility>
#include <vector>
#include "storyboarding.hpp"

namespace osbtk::sdk {

/// The 3D scene library: a sibling that reuses the `Storyboarding` surface (via
/// inheritance) and adds scene generation.
class Scene3d : public Storyboarding {
public:
    using Storyboarding::Storyboarding;

    /// Generates a 3D scene into a 2D storyboard.
    Json generate(const std::string& input_json) const {
        return call("Generator.generateScene", "{\"scene\":{\"scene3d\":" + input_json + "}}");
    }

    /// The 3D motion-graphics keyframe helpers: pure keyframe-channel
    /// utilities, canonical in `osb_runtime::storyboarding3d::helpers`.
    class Helpers {
    public:
        /// A single keyframe: a time and a value of one, two or three components.
        struct ChannelKey {
            double time = 0.0;
            std::vector<double> value;
        };

        /// A keyframed channel: a list of `(time, value)` samples.
        struct Channel {
            std::vector<ChannelKey> keys;
        };

        explicit Helpers(const Library& library) : library_(&library) {}

        /// Calls any shared helper by name (`keyframe.*`, `scene3d.*`, `command.*`,
        /// `origin.*`; unprefixed names are resolved by library).
        Json call(const std::string& name, const std::string& input_json) const {
            Json json = detail::parse_json(library_->exec("{\"op\":\"Helpers.call\",\"name\":"
                                                          + detail::quote(name) + ",\"input\":" + input_json + "}"));
            if (const Json* error = json.find("error"); error != nullptr) {
                throw std::runtime_error("osbtk: " + error->string());
            }
            return json.at("value");
        }

        /// Applies any keyframe transform (e.g. `keyframe.flatten`) to a 2D command channel.
        Json transform_commands(const std::string& commands, const std::string& kind,
                                const std::string& name, const std::string& options = "{}") const {
            std::string extra = options == "{}" ? std::string()
                                                : "," + options.substr(1, options.size() - 2);
            return call(name, "{\"commands\":" + commands + ",\"kind\":" + detail::quote(kind) + extra + "}");
        }

        /// The anchor offset for an enum origin, in texture pixels.
        Vector2 origin_vector(const std::string& origin, double width, double height) const {
            return parse_vec2(call("origin.getOriginVector",
                "{\"origin\":" + detail::quote(origin) + ",\"width\":" + detail::number(width)
                + ",\"height\":" + detail::number(height) + "}"));
        }

        /// The effective pivot: the enum origin vector plus an explicit anchor offset.
        Vector2 resolve_anchor(const std::string& origin, Vector2 anchor, double width, double height) const {
            return parse_vec2(call("origin.resolveAnchor",
                "{\"origin\":" + detail::quote(origin) + ",\"anchor\":" + point(anchor)
                + ",\"width\":" + detail::number(width) + ",\"height\":" + detail::number(height) + "}"));
        }

        /// Whether a rotated sprite's bounds intersect the screen.
        bool in_screen_bounds(Vector2 position, Vector2 size, double rotation, Vector2 origin) const {
            return call("origin.inScreenBounds", "{\"position\":" + point(position) + ",\"size\":"
                                                     + point(size) + ",\"rotation\":"
                                                     + detail::number(rotation) + ",\"origin\":"
                                                     + point(origin) + "}").boolean();
        }

        Channel flatten(const Channel& channel, const std::string& axis = "", const std::string& mode = "mean") const {
            return channel_call("flatten", "{\"channel\":" + channel_json(channel) + ",\"axis\":"
                                               + (axis.empty() ? "null" : detail::quote(axis))
                                               + ",\"mode\":" + detail::quote(mode) + "}");
        }

        Channel scale_keyframes(const Channel& channel, double factor) const {
            return channel_call("scaleKeyframes", "{\"channel\":" + channel_json(channel)
                                                      + ",\"factor\":" + detail::number(factor) + "}");
        }

        Channel offset_keyframes(const Channel& channel, double delta) const {
            return channel_call("offsetKeyframes", "{\"channel\":" + channel_json(channel)
                                                       + ",\"delta\":" + detail::number(delta) + "}");
        }

        Channel mirror(const Channel& channel, const std::string& axis = "", double pivot = 0.0) const {
            return channel_call("mirror", "{\"channel\":" + channel_json(channel) + ",\"axis\":"
                                              + (axis.empty() ? "null" : detail::quote(axis))
                                              + ",\"pivot\":" + detail::number(pivot) + "}");
        }

        Channel randomize(const Channel& channel, double min = -1.0, double max = 1.0,
                          long long seed = 0, double step = 0.0) const {
            return channel_call("randomize", "{\"channel\":" + channel_json(channel) + ",\"min\":"
                                                 + detail::number(min) + ",\"max\":" + detail::number(max)
                                                 + ",\"seed\":" + std::to_string(seed) + ",\"step\":"
                                                 + detail::number(step) + "}");
        }

        Channel reverse_keyframes(const Channel& channel, double start, double end) const {
            return channel_call("reverseKeyframes", "{\"channel\":" + channel_json(channel)
                                                        + ",\"start\":" + detail::number(start)
                                                        + ",\"end\":" + detail::number(end) + "}");
        }

        Channel repeat_keyframes(const Channel& channel, int count, double start, double end,
                                 bool ping_pong = false) const {
            return channel_call("repeatKeyframes", "{\"channel\":" + channel_json(channel)
                                                       + ",\"count\":" + std::to_string(count)
                                                       + ",\"start\":" + detail::number(start)
                                                       + ",\"end\":" + detail::number(end)
                                                       + ",\"pingPong\":" + (ping_pong ? "true" : "false") + "}");
        }

        Channel resample_keyframes(const Channel& channel, double step, int count = 0) const {
            return channel_call("resampleKeyframes", "{\"channel\":" + channel_json(channel)
                                                         + ",\"step\":" + detail::number(step)
                                                         + ",\"count\":" + std::to_string(count) + "}");
        }

        Channel smooth_keyframes(const Channel& channel, int window = 3) const {
            return channel_call("smoothKeyframes", "{\"channel\":" + channel_json(channel)
                                                       + ",\"window\":" + std::to_string(window) + "}");
        }

        Channel simplify_keyframes(const Channel& channel, double tolerance = 0.1, int decimals = 3) const {
            return channel_call("simplifyKeyframes", "{\"channel\":" + channel_json(channel)
                                                         + ",\"tolerance\":" + detail::number(tolerance)
                                                         + ",\"decimals\":" + std::to_string(decimals) + "}");
        }

        Channel align_keyframes(const Channel& channel, double beat = 500.0, double offset = 0.0,
                                int subdivision = 1) const {
            return channel_call("alignKeyframes", "{\"channel\":" + channel_json(channel)
                                                      + ",\"beat\":" + detail::number(beat)
                                                      + ",\"offset\":" + detail::number(offset)
                                                      + ",\"subdivision\":" + std::to_string(subdivision) + "}");
        }

        Channel ease_keyframes(const Channel& channel, const std::string& easing = "None", int samples = 8) const {
            return channel_call("easeKeyframes", "{\"channel\":" + channel_json(channel)
                                                     + ",\"easing\":" + detail::quote(easing)
                                                     + ",\"samples\":" + std::to_string(samples) + "}");
        }

        Channel merge_keyframes(const Channel& channel, const Channel& other, double amount = 0.5) const {
            return channel_call("mergeKeyframes", "{\"channel\":" + channel_json(channel)
                                                      + ",\"other\":" + channel_json(other)
                                                      + ",\"amount\":" + detail::number(amount) + "}");
        }

        double stagger(int index, double step) const {
            Json value = call("stagger", "{\"index\":" + std::to_string(index) + ",\"step\":"
                                             + detail::number(step) + "}");
            return value.number();
        }

        Channel orbit(double radius_x = 100.0, double radius_y = 100.0, double start_angle = 0.0,
                      double sweep = 6.283185307179586, int count = 32) const {
            return channel_call("orbit", "{\"radiusX\":" + detail::number(radius_x) + ",\"radiusY\":"
                                             + detail::number(radius_y) + ",\"startAngle\":"
                                             + detail::number(start_angle) + ",\"sweep\":"
                                             + detail::number(sweep) + ",\"count\":" + std::to_string(count) + "}");
        }

        Channel pulse(double base = 1.0, double amplitude = 0.5, double frequency = 1.0,
                      double phase = 0.0, double step = 0.0, double duration = 1000.0) const {
            return channel_call("pulse", "{\"base\":" + detail::number(base) + ",\"amplitude\":"
                                             + detail::number(amplitude) + ",\"frequency\":"
                                             + detail::number(frequency) + ",\"phase\":" + detail::number(phase)
                                             + ",\"step\":" + detail::number(step) + ",\"duration\":"
                                             + detail::number(duration) + "}");
        }

        Json scatter(long long seed = 0, int count = 8, double spread = 0.0) const {
            return call("scatter", "{\"seed\":" + std::to_string(seed) + ",\"count\":" + std::to_string(count)
                                       + ",\"spread\":" + detail::number(spread) + "}");
        }

        Channel spin(const std::string& axis = "z", double turns = 1.0, double duration = 1000.0,
                     int count = 16) const {
            return channel_call("spin", "{\"axis\":" + detail::quote(axis) + ",\"turns\":"
                                            + detail::number(turns) + ",\"duration\":"
                                            + detail::number(duration) + ",\"count\":" + std::to_string(count) + "}");
        }

        Channel path_follow(const std::string& points_json, int count = 16, bool by_arc_length = false) const {
            return channel_call("pathFollow", "{\"points\":" + points_json + ",\"count\":"
                                                  + std::to_string(count) + ",\"byArcLength\":"
                                                  + (by_arc_length ? "true" : "false") + "}");
        }

        /// The 3D effective pivot: a Vec3 anchor whose z anchors depth (raw Json).
        Json resolve_anchor_3d(const std::string& origin, const std::string& anchor_json,
                               double width, double height) const {
            return call("origin.resolveAnchor3d",
                "{\"origin\":" + detail::quote(origin) + ",\"anchor\":" + anchor_json
                + ",\"width\":" + detail::number(width) + ",\"height\":" + detail::number(height) + "}");
        }

        // -- timelines --

        // -- easings --

        /// Amplifies an easing about linear by `amount` (`>1` stronger).
        double amplify_easing(const std::string& easing, double t, double amount = 2.0) const {
            return call("easing.amplifyEasing", "{\"easing\":" + detail::quote(easing)
                + ",\"t\":" + detail::number(t) + ",\"amount\":" + detail::number(amount) + "}")
                .number();
        }

        /// Stretches an easing over `[from, to]` at `t`.
        double stretch_easing(const std::string& easing, double t, double from = 0.0,
                              double to = 1.0) const {
            return call("easing.stretchEasing", "{\"easing\":" + detail::quote(easing)
                + ",\"t\":" + detail::number(t) + ",\"from\":" + detail::number(from)
                + ",\"to\":" + detail::number(to) + "}").number();
        }

        /// Samples an easing into `count` evenly spaced values.
        Json sample_easing(const std::string& easing, int count = 8) const {
            return call("easing.sampleEasing", "{\"easing\":" + detail::quote(easing)
                + ",\"count\":" + std::to_string(count) + "}");
        }

        /// Samples a cubic-bezier into `count` values.
        Json sample_bezier(double x1, double y1, double x2, double y2, int count = 8) const {
            return call("easing.sampleBezier", "{\"x1\":" + detail::number(x1)
                + ",\"y1\":" + detail::number(y1) + ",\"x2\":" + detail::number(x2)
                + ",\"y2\":" + detail::number(y2) + ",\"count\":" + std::to_string(count) + "}");
        }

        // -- timelines --

        /// The timeline's total duration.
        double timeline_duration(const std::string& timeline_json) const {
            return call("timeline.durationOf", "{\"timeline\":" + timeline_json + "}").number();
        }
        /// Resolves a timeline tree to flat absolute-time clips.
        Json flush_timeline(const std::string& timeline_json) const {
            return call("timeline.flushTimeline", "{\"timeline\":" + timeline_json + "}");
        }

        /// Overlays two timelines' clips and children.
        Json merge_timelines(const std::string& a, const std::string& b) const {
            return call("timeline.mergeTimelines", "{\"timeline\":" + a + ",\"other\":" + b + "}");
        }

        /// Adds a nested child timeline (a group).
        Json group_timeline(const std::string& timeline_json,
                            const std::string& child_json = "{\"clips\":[]}") const {
            return call("timeline.addGroup",
                "{\"timeline\":" + timeline_json + ",\"child\":" + child_json + "}");
        }

        /// The total clip count across the tree.
        int timeline_clip_count(const std::string& timeline_json) const {
            return static_cast<int>(
                call("timeline.clipCount", "{\"timeline\":" + timeline_json + "}").number());
        }

        // -- command easing --

        /// Sets an easing on every command (apply an easing to a whole group/scene).
        Json set_easing(const std::string& commands, const std::string& easing) const {
            return call("command.setEasing",
                "{\"commands\":" + commands + ",\"easing\":" + detail::quote(easing) + "}");
        }

        /// Re-eases a command channel with a named easing, resolving it into commands.
        Json apply_easing(const std::string& commands, const std::string& kind,
                          const std::string& easing, int samples = 8) const {
            return call("command.applyEasing", "{\"commands\":" + commands + ",\"kind\":"
                + detail::quote(kind) + ",\"easing\":" + detail::quote(easing)
                + ",\"samples\":" + std::to_string(samples) + "}");
        }

        /// Re-eases a command channel with a cubic-bezier, resolving it into commands.
        Json apply_bezier(const std::string& commands, const std::string& kind, double x1,
                          double y1, double x2, double y2, int samples = 8) const {
            return call("command.applyBezier", "{\"commands\":" + commands + ",\"kind\":"
                + detail::quote(kind) + ",\"x1\":" + detail::number(x1) + ",\"y1\":"
                + detail::number(y1) + ",\"x2\":" + detail::number(x2) + ",\"y2\":"
                + detail::number(y2) + ",\"samples\":" + std::to_string(samples) + "}");
        }

        // -- colors --

        /// Converts a color into its (x, y, z, w) components in `space` (raw Json).
        Json color_to_space(const std::string& color_json, const std::string& space = "rgb") const {
            return call("color.toSpace",
                "{\"color\":" + color_json + ",\"space\":" + detail::quote(space) + "}");
        }

        /// Builds a color from (x, y, z, w) components in `space`.
        Json color_from_space(const std::string& value_json, const std::string& space = "rgb") const {
            return call("color.fromSpace",
                "{\"value\":" + value_json + ",\"space\":" + detail::quote(space) + "}");
        }

        /// Adds a per-component `delta` in `space`.
        Json color_offset(const std::string& color_json, const std::string& delta_json,
                          const std::string& space = "rgb") const {
            return call("color.offset", "{\"color\":" + color_json + ",\"delta\":" + delta_json
                + ",\"space\":" + detail::quote(space) + "}");
        }

        /// Multiplies each component by a per-component `factor` in `space`.
        Json color_scale(const std::string& color_json, const std::string& factor_json,
                         const std::string& space = "rgb") const {
            return call("color.scale", "{\"color\":" + color_json + ",\"factor\":" + factor_json
                + ",\"space\":" + detail::quote(space) + "}");
        }

        /// Applies a named CSS/Sass helper with extra options.
        Json color_apply(const std::string& color_json, const std::string& op,
                         const std::string& extra = "{}") const {
            std::string body = extra == "{}" ? std::string()
                                             : "," + extra.substr(1, extra.size() - 2);
            return call("color.apply",
                "{\"color\":" + color_json + ",\"op\":" + detail::quote(op) + body + "}");
        }

        /// Raises HSL lightness.
        Json lighten(const std::string& color_json, double amount) const {
            return color_apply(color_json, "lighten", "{\"amount\":" + detail::number(amount) + "}");
        }
        /// Lowers HSL lightness.
        Json darken(const std::string& color_json, double amount) const {
            return color_apply(color_json, "darken", "{\"amount\":" + detail::number(amount) + "}");
        }
        /// Raises HSL saturation.
        Json saturate(const std::string& color_json, double amount) const {
            return color_apply(color_json, "saturate", "{\"amount\":" + detail::number(amount) + "}");
        }
        /// Lowers HSL saturation.
        Json desaturate(const std::string& color_json, double amount) const {
            return color_apply(color_json, "desaturate", "{\"amount\":" + detail::number(amount) + "}");
        }
        /// Rotates the hue by `degrees`.
        Json adjust_hue(const std::string& color_json, double degrees) const {
            return color_apply(color_json, "adjustHue", "{\"degrees\":" + detail::number(degrees) + "}");
        }
        /// The 180-degree hue rotation.
        Json complement(const std::string& color_json) const { return color_apply(color_json, "complement"); }
        /// Drops HSL saturation to zero.
        Json grayscale(const std::string& color_json) const { return color_apply(color_json, "grayscale"); }
        /// The RGB inverse, keeping alpha.
        Json invert(const std::string& color_json) const { return color_apply(color_json, "invert"); }
        /// The Sass weighted mix, accounting for alpha.
        Json mix(const std::string& color_json, const std::string& other_json, double weight = 0.5) const {
            return color_apply(color_json, "mix",
                "{\"other\":" + other_json + ",\"weight\":" + detail::number(weight) + "}");
        }
        /// Mixes toward white.
        Json tint(const std::string& color_json, double weight = 0.5) const {
            return color_apply(color_json, "tint", "{\"weight\":" + detail::number(weight) + "}");
        }
        /// Mixes toward black.
        Json shade(const std::string& color_json, double weight = 0.5) const {
            return color_apply(color_json, "shade", "{\"weight\":" + detail::number(weight) + "}");
        }
        /// Raises alpha.
        Json opacify(const std::string& color_json, double amount) const {
            return color_apply(color_json, "opacify", "{\"amount\":" + detail::number(amount) + "}");
        }
        /// Lowers alpha.
        Json transparentize(const std::string& color_json, double amount) const {
            return color_apply(color_json, "transparentize", "{\"amount\":" + detail::number(amount) + "}");
        }
        /// Sets the alpha channel.
        Json with_alpha(const std::string& color_json, double alpha) const {
            return color_apply(color_json, "withAlpha", "{\"alpha\":" + detail::number(alpha) + "}");
        }

        /// Samples a multi-stop gradient at `t` (0..=1).
        Json gradient(const std::string& stops_json, double t, const std::string& space = "rgb",
                      bool repeat = false) const {
            return call("color.gradient", "{\"stops\":" + stops_json + ",\"t\":"
                + detail::number(t) + ",\"space\":" + detail::quote(space) + ",\"repeat\":"
                + (repeat ? "true" : "false") + "}");
        }

        /// Builds a color channel by sampling a gradient `count` times.
        Json gradient_channel(const std::string& stops_json, int count = 16, double start = 0.0,
                              double end = 1000.0, const std::string& space = "rgb",
                              bool repeat = false) const {
            return call("color.gradientChannel", "{\"stops\":" + stops_json + ",\"count\":"
                + std::to_string(count) + ",\"start\":" + detail::number(start) + ",\"end\":"
                + detail::number(end) + ",\"space\":" + detail::quote(space) + ",\"repeat\":"
                + (repeat ? "true" : "false") + "}");
        }

        // -- 2D scenes --

        /// Resolves a 2D scene into per-sprite command sets.
        Json resolve_scene2d(const std::string& scene_json, const std::string& options = "{}") const {
            return call("scene2d.resolve",
                "{\"scene\":" + scene_json + ",\"options\":" + options + "}");
        }

        /// Bakes a 2D scene into a full storyboard model (per-node layers).
        Json bake_scene2d(const std::string& scene_json, const std::string& options = "{}") const {
            return call("scene2d.bake",
                "{\"scene\":" + scene_json + ",\"options\":" + options + "}");
        }

        /// The scene's occupied [start, end] range.
        Json scene2d_time_range(const std::string& scene_json) const {
            return call("scene2d.timeRange", "{\"scene\":" + scene_json + "}");
        }

        /// Translates the whole scene (children inherit).
        Json translate_scene2d(const std::string& scene_json, const std::string& delta_json) const {
            return call("scene2d.translate",
                "{\"scene\":" + scene_json + ",\"delta\":" + delta_json + "}");
        }

        /// Scales the whole scene about its origin.
        Json scale_scene2d(const std::string& scene_json, double factor) const {
            return call("scene2d.scale",
                "{\"scene\":" + scene_json + ",\"factor\":" + detail::number(factor) + "}");
        }

        /// Rotates the whole scene (radians).
        Json rotate_scene2d(const std::string& scene_json, double radians) const {
            return call("scene2d.rotate",
                "{\"scene\":" + scene_json + ",\"radians\":" + detail::number(radians) + "}");
        }

        /// Flattens the whole scene.
        Json flatten_scene2d(const std::string& scene_json, const std::string& axis = "",
                             const std::string& mode = "mean") const {
            return call("scene2d.flatten", "{\"scene\":" + scene_json + ",\"axis\":"
                + (axis.empty() ? "null" : detail::quote(axis)) + ",\"mode\":"
                + detail::quote(mode) + "}");
        }

        /// Shifts the whole scene in time.
        Json shift_scene2d(const std::string& scene_json, double delta) const {
            return call("scene2d.shift",
                "{\"scene\":" + scene_json + ",\"delta\":" + detail::number(delta) + "}");
        }

        /// Reverses the whole scene in time.
        Json reverse_scene2d(const std::string& scene_json, double start = 0.0,
                             double end = 0.0) const {
            return call("scene2d.reverse", "{\"scene\":" + scene_json + ",\"start\":"
                + detail::number(start) + ",\"end\":" + detail::number(end) + "}");
        }

        // -- 3D worlds / storyboard bake --

        /// Bakes a 3D world (`{ nodes, camera, options }`) into a storyboard model.
        Json bake_world(const std::string& world_json, const std::string& options2d = "{}") const {
            return call("scene3d.bakeWorld",
                "{\"world\":" + world_json + ",\"options2d\":" + options2d + "}");
        }

        /// Bakes a set of 2D and 3D worlds (`{ worlds2d, worlds3d, ... }`) into one storyboard.
        Json bake_scene(const std::string& input_json) const {
            return call("scene3d.bakeScene", input_json);
        }

        // -- scene-wide easing, retiming and orientation --

        /// Re-eases every node and camera channel in a plain 3D scene.
        Json apply_easing_to_scene(const std::string& scene_json, const std::string& easing,
                                   int samples = 8) const {
            return call("scene3d.applyEasing",
                "{\"scene\":" + scene_json + ",\"easing\":" + detail::quote(easing)
                + ",\"samples\":" + std::to_string(samples) + "}");
        }

        /// Re-eases every 3D-scene channel following a cubic-bezier.
        Json apply_bezier_to_scene(const std::string& scene_json, double x1, double y1,
                                   double x2, double y2, int samples = 8) const {
            return call("scene3d.applyBezier",
                "{\"scene\":" + scene_json + ",\"x1\":" + detail::number(x1) + ",\"y1\":"
                + detail::number(y1) + ",\"x2\":" + detail::number(x2) + ",\"y2\":"
                + detail::number(y2) + ",\"samples\":" + std::to_string(samples) + "}");
        }

        /// Scales a whole 3D scene in time about `anchor`.
        Json retime_scene(const std::string& scene_json, double factor,
                          double anchor = 0.0) const {
            return call("scene3d.retime",
                "{\"scene\":" + scene_json + ",\"factor\":" + detail::number(factor)
                + ",\"anchor\":" + detail::number(anchor) + "}");
        }

        /// The Euler rotation pointing local +Z at `target`.
        Json look_at(Vector3 eye, Vector3 target, Vector3 up) const {
            return call("scene3d.lookAt", "{\"eye\":" + point3(eye) + ",\"target\":"
                + point3(target) + ",\"up\":" + point3(up) + "}");
        }

        /// A look-at rotation channel (one key per position key).
        Json look_at_channel(const std::string& positions_json, Vector3 target, Vector3 up) const {
            return call("scene3d.lookAtChannel",
                "{\"positions\":" + positions_json + ",\"target\":" + point3(target)
                + ",\"up\":" + point3(up) + "}");
        }

        /// The Euler rotation turning `position` towards `camera`.
        Json billboard(Vector3 position, Vector3 camera, Vector3 up) const {
            return call("scene3d.billboard", "{\"position\":" + point3(position)
                + ",\"camera\":" + point3(camera) + ",\"up\":" + point3(up) + "}");
        }

        /// A billboard rotation channel sampled at `positions`.
        Json billboard_channel(const std::string& positions_json,
                               const std::string& camera_json, Vector3 up) const {
            return call("scene3d.billboardChannel",
                "{\"positions\":" + positions_json + ",\"camera\":" + camera_json
                + ",\"up\":" + point3(up) + "}");
        }

        /// `count` copies of `channel`, each lagging by `spacing` ms.
        Json trail(const std::string& channel_json, int count = 3,
                   double spacing = 50.0) const {
            return call("scene3d.trail", "{\"channel\":" + channel_json + ",\"count\":"
                + std::to_string(count) + ",\"spacing\":" + detail::number(spacing) + "}");
        }

        /// Lays `text` out against a bitmap glyph atlas.
        Json text(const std::string& text, const std::string& atlas_json,
                  const std::string& options_json = "{}") const {
            return call("scene3d.text", "{\"text\":" + detail::quote(text) + ",\"atlas\":"
                + atlas_json + ",\"options\":" + options_json + "}");
        }

    private:
        const Library* library_;

        static std::string point(Vector2 value) {
            return "{\"x\":" + detail::number(value.x) + ",\"y\":" + detail::number(value.y) + "}";
        }

        static std::string point3(Vector3 value) {
            return "[" + detail::number(value.x) + "," + detail::number(value.y) + ","
                + detail::number(value.z) + "]";
        }

        static std::string channel_json(const Channel& channel) {
            std::string out = "{\"keys\":[";
            for (std::size_t i = 0; i < channel.keys.size(); ++i) {
                if (i != 0) {
                    out += ",";
                }
                const ChannelKey& key = channel.keys[i];
                out += "{\"time\":" + detail::number(key.time) + ",\"value\":[";
                for (std::size_t j = 0; j < key.value.size(); ++j) {
                    if (j != 0) {
                        out += ",";
                    }
                    out += detail::number(key.value[j]);
                }
                out += "]}";
            }
            return out + "]}";
        }

        static Channel parse_channel(const Json& json) {
            Channel channel;
            if (const Json* keys = json.find("keys"); keys != nullptr && keys->is_array()) {
                for (const Json& key : keys->array()) {
                    ChannelKey entry;
                    if (const Json* time = key.find("time"); time != nullptr) {
                        entry.time = time->number();
                    }
                    if (const Json* values = key.find("value"); values != nullptr && values->is_array()) {
                        for (const Json& value : values->array()) {
                            entry.value.push_back(value.number());
                        }
                    }
                    channel.keys.push_back(entry);
                }
            }
            return channel;
        }

        Channel channel_call(const std::string& name, const std::string& input_json) const {
            return parse_channel(call(name, input_json));
        }
    };

    /// The 3D keyframe helpers facade.
    Helpers helpers() const { return Helpers(*library_); }
};

}  // namespace osbtk::sdk
