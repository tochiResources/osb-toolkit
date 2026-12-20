#pragma once
// Shared constants, deterministic RNG, channels, geometry and command helpers
// for the Angelic Layer storyboard pipeline.
#include "../helpers.hpp"

#include <algorithm>
#include <array>
#include <cmath>
#include <cstdint>
#include <limits>
#include <map>
#include <optional>
#include <stdexcept>
#include <string>
#include <type_traits>
#include <utility>
#include <vector>

namespace examples::angelic {

using osbtk::sdk::Color4;
using osbtk::sdk::CommandRequestKind;
using osbtk::sdk::CommandValue;
using osbtk::sdk::EasingValue;
using osbtk::sdk::Json;
using osbtk::sdk::OsbEasing;
using osbtk::sdk::OsbLayer;
using osbtk::sdk::OsbOrigin;
using osbtk::sdk::Vector2;
using osbtk::osb_client::CreateSpriteOptions;
using osbtk::osb_client::Generator;
using osbtk::osb_client::Layer;
using osbtk::osb_client::Sprite;

using Color = Color4;

constexpr double WIDTH = 854.0;
constexpr double HEIGHT = 480.0;
constexpr double BEAT = 454.545454545455;
constexpr int INT_BEAT = 454;
constexpr double AUDIO_DURATION = 321000.0;

struct Colors {
    Color white{1.0, 1.0, 1.0, 1.0};
    Color black{0.0, 0.0, 0.0, 1.0};
    Color antiqueWhite{250.0 / 255.0, 235.0 / 255.0, 215.0 / 255.0, 1.0};
    Color smoke{0.5266665, 0.8390663, 1.0, 1.0};
    Color beige{0.9137547, 0.9137547, 0.9137547, 1.0};
    Color feather1{0.21321559, 0.2646741, 0.28693986, 1.0};
    Color royalBlue{0.2549, 0.4118, 0.8824, 1.0};
    Color featherA{0.7372549, 0.9333334, 1.0, 0.1};
    Color featherB{0.7399999, 0.93500006, 1.0, 0.10333328};
    Color lyricsMin{1.0, 1.0, 1.0, 1.0};
    Color lyricsMax{120.0 / 255.0, 120.0 / 255.0, 120.0 / 255.0, 1.0};
};

inline const Colors COLOR{};

inline double deg(double value) { return (value * 3.14159265358979323846) / 180.0; }

inline std::vector<double> rgba(const Color& color) {
    return {color.r, color.g, color.b, color.a};
}

inline double clamp(double value, double min, double max) {
    return std::min(max, std::max(min, value));
}

inline double lerp(double a, double b, double t) { return a + (b - a) * t; }

inline std::int32_t wrap_i32(std::int64_t value) {
    const std::uint32_t bits = static_cast<std::uint32_t>(static_cast<std::uint64_t>(value));
    if (bits <= 0x7FFFFFFFU) {
        return static_cast<std::int32_t>(bits);
    }
    return static_cast<std::int32_t>(static_cast<std::int64_t>(bits) - 4294967296LL);
}

/// Deterministic 32-bit seeded RNG matching .NET's legacy `System.Random`.
class Rng {
public:
    explicit Rng(std::int32_t seed = 0) {
        const std::int64_t subtraction =
            seed == std::numeric_limits<std::int32_t>::min()
                ? 2147483647LL
                : (seed < 0 ? -static_cast<std::int64_t>(seed) : static_cast<std::int64_t>(seed));
        std::int64_t mj = 161803398LL - subtraction;
        seed_array_[55] = wrap_i32(mj);
        std::int32_t mk = 1;
        for (int i = 1; i < 55; ++i) {
            const int index = (21 * i) % 55;
            seed_array_[static_cast<std::size_t>(index)] = mk;
            std::int64_t next_mk = mj - static_cast<std::int64_t>(mk);
            if (next_mk < 0) next_mk += 2147483647LL;
            mk = wrap_i32(next_mk);
            mj = seed_array_[static_cast<std::size_t>(index)];
        }
        for (int k = 1; k < 5; ++k) {
            for (int i = 1; i < 56; ++i) {
                std::int64_t value =
                    static_cast<std::int64_t>(seed_array_[static_cast<std::size_t>(i)]) -
                    static_cast<std::int64_t>(
                        seed_array_[static_cast<std::size_t>(1 + ((i + 30) % 55))]);
                if (value < 0) value += 2147483647LL;
                seed_array_[static_cast<std::size_t>(i)] = wrap_i32(value);
            }
        }
    }

    double sample() {
        inext_ = inext_ + 1 >= 56 ? 1 : inext_ + 1;
        inextp_ = inextp_ + 1 >= 56 ? 1 : inextp_ + 1;
        std::int64_t value =
            static_cast<std::int64_t>(seed_array_[static_cast<std::size_t>(inext_)]) -
            static_cast<std::int64_t>(seed_array_[static_cast<std::size_t>(inextp_)]);
        if (value == 2147483647LL) --value;
        if (value < 0) value += 2147483647LL;
        seed_array_[static_cast<std::size_t>(inext_)] = wrap_i32(value);
        return static_cast<double>(value) * (1.0 / 2147483647.0);
    }

    double range(double min, double max) { return min + sample() * (max - min); }

    int int_value(int min, int max) {
        if (max <= min) return min;
        return static_cast<int>(std::trunc(sample() * static_cast<double>(max - min))) + min;
    }

    double float_value(double min, double max) {
        return static_cast<double>(static_cast<float>(min + sample() * (max - min)));
    }

private:
    std::array<std::int32_t, 56> seed_array_{};
    int inext_ = 0;
    int inextp_ = 21;
};

inline Rng& rng_state() {
    static Rng rng(0);
    return rng;
}

inline void seed_rng(int seed) { rng_state() = Rng(seed); }
inline double rnd(double min, double max) { return rng_state().range(min, max); }
inline double rndf(double min, double max) { return rng_state().float_value(min, max); }
inline int ri(int min, int max) { return rng_state().int_value(min, max); }

/// A keyframed channel with linear interpolation; missing times use the fallback.
template <typename T>
class Channel {
public:
    Channel() : fallback_{} {}
    explicit Channel(T fallback) : fallback_(std::move(fallback)) {}

    void add(double time, T value) { values_[time] = std::move(value); }
    std::size_t size() const { return values_.size(); }

    T value_at(double time) const {
        if (values_.empty()) return fallback_;
        const auto first = values_.begin();
        if (time <= first->first) return first->second;
        const auto last = std::prev(values_.end());
        if (time >= last->first) return last->second;
        const auto next = values_.upper_bound(time);
        const auto previous = std::prev(next);
        if (next->first == previous->first) return previous->second;
        const double t = (time - previous->first) / (next->first - previous->first);
        return interpolate(previous->second, next->second, t);
    }

    std::vector<std::pair<double, T>> entries() const {
        return std::vector<std::pair<double, T>>(values_.begin(), values_.end());
    }

private:
    static T interpolate(const T& a, const T& b, double t) {
        if constexpr (std::is_arithmetic_v<T>) {
            return a + (b - a) * t;
        } else if constexpr (std::is_same_v<T, std::vector<double>>) {
            std::vector<double> result(a.size());
            for (std::size_t index = 0; index < a.size(); ++index) {
                result[index] = a[index] + (b[index] - a[index]) * t;
            }
            return result;
        } else {
            return a;
        }
    }

    std::map<double, T> values_;
    T fallback_;
};

struct Channel3 {
    Channel<double> x{0.0};
    Channel<double> y{0.0};
    Channel<double> z{0.0};
};

inline Channel3 channel3() { return Channel3{}; }

struct VecKey {
    double time = 0.0;
    std::vector<double> value;
};

struct ScalarKey {
    double time = 0.0;
    double value = 0.0;
};

inline std::vector<VecKey> position_keys(const Channel3& channel) {
    std::vector<double> times;
    for (const auto& key : channel.x.entries()) times.push_back(key.first);
    for (const auto& key : channel.y.entries()) times.push_back(key.first);
    for (const auto& key : channel.z.entries()) times.push_back(key.first);
    std::sort(times.begin(), times.end());
    times.erase(std::unique(times.begin(), times.end()), times.end());
    std::vector<VecKey> keys;
    keys.reserve(times.size());
    for (const double time : times) {
        keys.push_back(VecKey{
            time,
            {channel.x.value_at(time), channel.y.value_at(time), channel.z.value_at(time)},
        });
    }
    return keys;
}

inline std::vector<VecKey> vector2_keys(const Channel<std::vector<double>>& channel) {
    std::vector<VecKey> keys;
    for (const auto& entry : channel.entries()) keys.push_back(VecKey{entry.first, entry.second});
    return keys;
}

inline std::vector<ScalarKey> scalar_keys(const Channel<double>& channel) {
    std::vector<ScalarKey> keys;
    for (const auto& entry : channel.entries()) keys.push_back(ScalarKey{entry.first, entry.second});
    return keys;
}

inline std::vector<VecKey> color_keys(const Channel<std::vector<double>>& channel) {
    return vector2_keys(channel);
}

inline std::vector<VecKey> entries_keys(const Channel<std::vector<double>>& channel) {
    return vector2_keys(channel);
}

/// Adds a short keyed impulse (with optional hold/reset), as the 3D effects use.
inline void set_helper_scalar(Channel<double>& channel, double time, double duration, double value,
                              double reset_duration = 0.0, bool hold_reset = false) {
    const double delay = duration < 10.0 ? 10.0 : duration;
    const double previous = channel.value_at(time);
    if (channel.size() > 0) channel.add(time, previous);
    channel.add(time + 8.0 + delay, value);
    if (reset_duration > 0.0 && hold_reset) {
        channel.add(time + 8.0 + delay + reset_duration, value);
    }
    if (reset_duration > 0.0) {
        channel.add(time + 8.0 + delay + reset_duration + (hold_reset ? 10.0 : 0.0), previous);
    }
}

inline void set_helper_vector(Channel<std::vector<double>>& channel, double time, double duration,
                              std::vector<double> value, double reset_duration = 0.0,
                              bool hold_reset = false) {
    const double delay = duration < 10.0 ? 10.0 : duration;
    const std::vector<double> previous = channel.value_at(time);
    if (channel.size() > 0) channel.add(time, previous);
    channel.add(time + 8.0 + delay, value);
    if (reset_duration > 0.0 && hold_reset) {
        channel.add(time + 8.0 + delay + reset_duration, value);
    }
    if (reset_duration > 0.0) {
        channel.add(time + 8.0 + delay + reset_duration + (hold_reset ? 10.0 : 0.0), previous);
    }
}

inline std::array<double, 4> rgb_to_hsl(const Color& color) {
    const double max = std::max({color.r, color.g, color.b});
    const double min = std::min({color.r, color.g, color.b});
    const double l = (max + min) / 2.0;
    if (max == min) return {0.0, 0.0, l, color.a};
    const double d = max - min;
    const double s = l > 0.5 ? d / (2.0 - max - min) : d / (max + min);
    double h = 0.0;
    if (max == color.r) {
        h = (color.g - color.b) / d + (color.g < color.b ? 6.0 : 0.0);
    } else if (max == color.g) {
        h = (color.b - color.r) / d + 2.0;
    } else {
        h = (color.r - color.g) / d + 4.0;
    }
    return {h / 6.0, s, l, color.a};
}

inline Color hsl_to_rgb(double h, double s, double l, double a) {
    if (s == 0.0) return Color{l, l, l, a};
    const auto hue = [](double p, double q, double t) {
        double value = t;
        if (value < 0.0) value += 1.0;
        if (value > 1.0) value -= 1.0;
        if (value < 1.0 / 6.0) return p + (q - p) * 6.0 * value;
        if (value < 1.0 / 2.0) return q;
        if (value < 2.0 / 3.0) return p + (q - p) * (2.0 / 3.0 - value) * 6.0;
        return p;
    };
    const double q = l < 0.5 ? l * (1.0 + s) : l + s - l * s;
    const double p = 2.0 * l - q;
    return Color{
        hue(p, q, h + 1.0 / 3.0),
        hue(p, q, h),
        hue(p, q, h - 1.0 / 3.0),
        a,
    };
}

inline Vector2 origin_offset(OsbOrigin origin, double w, double h) {
    switch (origin) {
        case OsbOrigin::TopLeft: return {0.0, 0.0};
        case OsbOrigin::TopCentre: return {-w / 2.0, 0.0};
        case OsbOrigin::TopRight: return {-w, 0.0};
        case OsbOrigin::CentreLeft: return {0.0, -h / 2.0};
        case OsbOrigin::Centre: return {-w / 2.0, -h / 2.0};
        case OsbOrigin::CentreRight: return {-w, -h / 2.0};
        case OsbOrigin::BottomLeft: return {0.0, -h};
        case OsbOrigin::BottomCentre: return {-w / 2.0, -h};
        case OsbOrigin::BottomRight: return {-w, -h};
    }
    return {0.0, 0.0};
}

struct BitmapSize {
    double width = 0.0;
    double height = 0.0;
};

inline BitmapSize bitmap_size(const std::string& path) {
    if (path == "sb/p.png") return {530.0, 534.0};
    if (path == "sb/feather/feather1.png") return {365.0, 1021.0};
    if (path == "sb/feather/feather2.png") return {137.0, 397.0};
    if (path == "sb/feather/feather3.png") return {105.0, 329.0};
    throw std::runtime_error("unknown Angelic Layer bitmap: " + path);
}

// The widescreen storyboard bounds used by the particle visibility checks.
constexpr double SCREEN_LEFT = -106.6667;
constexpr double SCREEN_RIGHT = 746.6666;
constexpr double SCREEN_TOP = 0.0;
constexpr double SCREEN_BOTTOM = 480.0;

/// Whether a moving sprite's oriented box ever intersects the screen bounds.
inline bool in_screen_bounds(BitmapSize size, Vector2 start, Vector2 end, double rotation,
                             Vector2 scale, OsbOrigin origin, double duration) {
    const double w = size.width * scale.x;
    const double h = size.height * scale.y;
    const Vector2 offset = origin_offset(origin, w, h);
    const double cos = std::fabs(std::cos(rotation));
    const double sin = std::fabs(std::sin(rotation));
    const double half_w = w / 2.0;
    const double half_h = h / 2.0;
    const double screen_center_x = (SCREEN_LEFT + SCREEN_RIGHT) / 2.0;
    const double screen_center_y = (SCREEN_TOP + SCREEN_BOTTOM) / 2.0;
    const double screen_half_x = (SCREEN_RIGHT - SCREEN_LEFT) / 2.0;
    const double screen_half_y = (SCREEN_BOTTOM - SCREEN_TOP) / 2.0;
    for (double t = 0.0; t < duration; t += 200.0) {
        const double progress = duration == 0.0 ? 0.0 : t / duration;
        const double cx = lerp(start.x, end.x, progress) + offset.x + w / 2.0;
        const double cy = lerp(start.y, end.y, progress) + offset.y + h / 2.0;
        const double dx = cx - screen_center_x;
        const double dy = cy - screen_center_y;
        if (std::fabs(dx) > half_w * cos + half_h * sin + screen_half_x) continue;
        if (std::fabs(dy) > half_w * sin + half_h * cos + screen_half_y) continue;
        if (std::fabs(dx * cos + dy * sin) >
            screen_half_x * cos + screen_half_y * sin + half_w) {
            continue;
        }
        if (std::fabs(-dx * sin + dy * cos) >
            screen_half_x * sin + screen_half_y * cos + half_h) {
            continue;
        }
        return true;
    }
    return false;
}

// --- Live generator / sprite convenience wrappers matching the reference ---

inline Layer get_layer(Generator& generator, const std::string& name, OsbLayer osb_layer) {
    return generator.get_layer(name, osb_layer);
}

inline Sprite create_sprite(Layer& layer, const std::string& path, OsbOrigin origin, double x,
                            double y) {
    CreateSpriteOptions options;
    options.path = path;
    options.origin = origin;
    options.position = Vector2{x, y};
    return layer.create_sprite(options);
}

inline void send_command(Sprite& sprite, CommandRequestKind kind, OsbEasing easing,
                         double start_time, double end_time, CommandValue start, CommandValue end,
                         const std::optional<std::string>& parameter = std::nullopt) {
    osbtk::osb_client::CommandOptions command;
    command.kind = kind;
    command.easing = easing;
    command.start_time = start_time;
    command.end_time = end_time;
    command.start = std::move(start);
    command.end = std::move(end);
    if (parameter) command.parameter = *parameter;
    sprite.command(command);
}

inline void fade(Sprite& sprite, double time, double opacity) {
    const CommandValue value = CommandValue::from_scalar(opacity);
    send_command(sprite, CommandRequestKind::Fade, OsbEasing::None, time, time, value, value);
}

inline void fade(Sprite& sprite, double start, double end, double from, double to) {
    send_command(sprite, CommandRequestKind::Fade, OsbEasing::None, start, end,
                 CommandValue::from_scalar(from), CommandValue::from_scalar(to));
}

inline void fade(Sprite& sprite, OsbEasing easing, double start, double end, double from,
                 double to) {
    send_command(sprite, CommandRequestKind::Fade, easing, start, end,
                 CommandValue::from_scalar(from), CommandValue::from_scalar(to));
}

inline void scale(Sprite& sprite, double time, double value) {
    const CommandValue endpoint = CommandValue::from_scalar(value);
    send_command(sprite, CommandRequestKind::Scale, OsbEasing::None, time, time, endpoint,
                 endpoint);
}

inline void scale(Sprite& sprite, double start, double end, double from, double to) {
    send_command(sprite, CommandRequestKind::Scale, OsbEasing::None, start, end,
                 CommandValue::from_scalar(from), CommandValue::from_scalar(to));
}

inline void scale(Sprite& sprite, OsbEasing easing, double start, double end, double from,
                  double to) {
    send_command(sprite, CommandRequestKind::Scale, easing, start, end,
                 CommandValue::from_scalar(from), CommandValue::from_scalar(to));
}

inline void scale_vec(Sprite& sprite, double time, Vector2 value) {
    const CommandValue endpoint = CommandValue::from_vector2(value);
    send_command(sprite, CommandRequestKind::ScaleVec, OsbEasing::None, time, time, endpoint,
                 endpoint);
}

inline void scale_vec(Sprite& sprite, OsbEasing easing, double start, double end, Vector2 from,
                      Vector2 to) {
    send_command(sprite, CommandRequestKind::ScaleVec, easing, start, end,
                 CommandValue::from_vector2(from), CommandValue::from_vector2(to));
}

inline void move(Sprite& sprite, double time, Vector2 position) {
    const CommandValue endpoint = CommandValue::from_vector2(position);
    send_command(sprite, CommandRequestKind::Move, OsbEasing::None, time, time, endpoint, endpoint);
}

inline void move(Sprite& sprite, double start, double end, Vector2 from, Vector2 to) {
    send_command(sprite, CommandRequestKind::Move, OsbEasing::None, start, end,
                 CommandValue::from_vector2(from), CommandValue::from_vector2(to));
}

inline void move(Sprite& sprite, OsbEasing easing, double start, double end, Vector2 from,
                 Vector2 to) {
    send_command(sprite, CommandRequestKind::Move, easing, start, end,
                 CommandValue::from_vector2(from), CommandValue::from_vector2(to));
}

inline void rotate(Sprite& sprite, double time, double angle) {
    const CommandValue endpoint = CommandValue::from_scalar(angle);
    send_command(sprite, CommandRequestKind::Rotate, OsbEasing::None, time, time, endpoint,
                 endpoint);
}

inline void rotate(Sprite& sprite, double start, double end, double from, double to) {
    send_command(sprite, CommandRequestKind::Rotate, OsbEasing::None, start, end,
                 CommandValue::from_scalar(from), CommandValue::from_scalar(to));
}

inline void rotate(Sprite& sprite, OsbEasing easing, double start, double end, double from,
                   double to) {
    send_command(sprite, CommandRequestKind::Rotate, easing, start, end,
                 CommandValue::from_scalar(from), CommandValue::from_scalar(to));
}

inline void color(Sprite& sprite, double time, Color value) {
    const CommandValue endpoint = CommandValue::from_color(value);
    send_command(sprite, CommandRequestKind::Color, OsbEasing::None, time, time, endpoint, endpoint);
}

inline void additive(Sprite& sprite, double start, double end) {
    const CommandValue one = CommandValue::from_scalar(1.0);
    send_command(sprite, CommandRequestKind::Parameter, OsbEasing::None, start, end, one, one,
                 std::string("Additive"));
}

inline void flip_h(Sprite& sprite, double start, double end) {
    const CommandValue one = CommandValue::from_scalar(1.0);
    send_command(sprite, CommandRequestKind::Parameter, OsbEasing::None, start, end, one, one,
                 std::string("FlipHorizontal"));
}

inline void start_loop_group(Sprite& sprite, double start_time, double count) {
    sprite.start_loop_group(start_time, count);
}

inline void end_group(Sprite& sprite) { sprite.end_group(); }

}  // namespace examples::angelic
