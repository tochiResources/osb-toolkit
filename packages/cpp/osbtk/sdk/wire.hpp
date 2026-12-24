// Binary wire codec and raw pull transport for the osbTK native bridge.
//
// Value tags match `crates/osb-native/src/wire.rs`:
// 0 null, 1 false, 2 true, 3 i64, 4 u64, 5 f64, 6 string, 7 bytes,
// 8 array, 9 map. Frames are `[kind u8][payloadLen u32 LE][payload]`.
#pragma once

#include <cmath>
#include <cstddef>
#include <cstdint>
#include <cstring>
#include <optional>
#include <stdexcept>
#include <string>
#include <utility>
#include <vector>

#include "json.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

struct RawFrame {
    std::uint8_t kind = 0;
    Json value;
};

namespace wire {

constexpr int WIRE_PROTOCOL_VERSION = 1;
inline constexpr const char* WIRE_SCHEMA_HASH = "osbtk-wire-v1";

constexpr std::uint8_t TAG_NULL = 0;
constexpr std::uint8_t TAG_FALSE = 1;
constexpr std::uint8_t TAG_TRUE = 2;
constexpr std::uint8_t TAG_I64 = 3;
constexpr std::uint8_t TAG_U64 = 4;
constexpr std::uint8_t TAG_F64 = 5;
constexpr std::uint8_t TAG_STR = 6;
constexpr std::uint8_t TAG_BYTES = 7;
constexpr std::uint8_t TAG_ARRAY = 8;
constexpr std::uint8_t TAG_MAP = 9;

constexpr std::uint8_t FRAME_RESULT = 0;
constexpr std::uint8_t FRAME_PROGRESS = 1;
constexpr std::uint8_t FRAME_ERROR = 2;
constexpr std::uint8_t FRAME_END = 3;

/// Stable FNV-1a 32-bit operation id matching `crates/osb-native/src/op_ids.rs`.
inline std::uint32_t op_id(const std::string& name) {
    std::uint32_t hash = 0x811c9dc5u;
    for (const char raw : name) {
        hash ^= static_cast<std::uint8_t>(raw);
        hash *= 0x01000193u;
    }
    return hash;
}

namespace detail {

inline void write_u32(std::vector<std::uint8_t>& out, std::uint32_t value) {
    out.push_back(static_cast<std::uint8_t>(value & 0xffu));
    out.push_back(static_cast<std::uint8_t>((value >> 8) & 0xffu));
    out.push_back(static_cast<std::uint8_t>((value >> 16) & 0xffu));
    out.push_back(static_cast<std::uint8_t>((value >> 24) & 0xffu));
}

inline void write_u64(std::vector<std::uint8_t>& out, std::uint64_t value) {
    for (int index = 0; index < 8; ++index) {
        out.push_back(static_cast<std::uint8_t>((value >> (index * 8)) & 0xffu));
    }
}

inline void write_f64(std::vector<std::uint8_t>& out, double value) {
    std::uint64_t bits = 0;
    std::memcpy(&bits, &value, sizeof(bits));
    write_u64(out, bits);
}

inline void write_string(std::vector<std::uint8_t>& out, const std::string& value) {
    write_u32(out, static_cast<std::uint32_t>(value.size()));
    out.insert(out.end(), value.begin(), value.end());
}

inline void encode_value(const Json& value, std::vector<std::uint8_t>& out) {
    if (std::holds_alternative<std::nullptr_t>(value.value)) {
        out.push_back(TAG_NULL);
        return;
    }
    if (const bool* boolean = std::get_if<bool>(&value.value)) {
        out.push_back(*boolean ? TAG_TRUE : TAG_FALSE);
        return;
    }
    if (const double* number = std::get_if<double>(&value.value)) {
        if (!std::isfinite(*number)) {
            out.push_back(TAG_NULL);
            return;
        }
        if (std::trunc(*number) == *number && *number >= -9007199254740992.0 &&
            *number <= 9007199254740992.0) {
            out.push_back(TAG_I64);
            const auto integer = static_cast<std::int64_t>(*number);
            write_u64(out, static_cast<std::uint64_t>(integer));
            return;
        }
        out.push_back(TAG_F64);
        write_f64(out, *number);
        return;
    }
    if (const std::string* text = std::get_if<std::string>(&value.value)) {
        out.push_back(TAG_STR);
        write_string(out, *text);
        return;
    }
    if (const Json::Array* array = std::get_if<Json::Array>(&value.value)) {
        out.push_back(TAG_ARRAY);
        write_u32(out, static_cast<std::uint32_t>(array->size()));
        for (const Json& item : *array) {
            encode_value(item, out);
        }
        return;
    }
    const Json::Object& object = std::get<Json::Object>(value.value);
    out.push_back(TAG_MAP);
    write_u32(out, static_cast<std::uint32_t>(object.size()));
    for (const auto& entry : object) {
        write_string(out, entry.first);
        encode_value(entry.second, out);
    }
}

struct Reader {
    const std::vector<std::uint8_t>& data;
    std::size_t offset = 0;

    explicit Reader(const std::vector<std::uint8_t>& bytes) : data(bytes) {}

    std::uint8_t u8() {
        if (offset >= data.size()) {
            throw std::runtime_error("osbtk: truncated wire value");
        }
        return data[offset++];
    }

    std::uint32_t u32() {
        std::uint32_t value = 0;
        for (int index = 0; index < 4; ++index) {
            value |= static_cast<std::uint32_t>(u8()) << (index * 8);
        }
        return value;
    }

    std::uint64_t u64() {
        std::uint64_t value = 0;
        for (int index = 0; index < 8; ++index) {
            value |= static_cast<std::uint64_t>(u8()) << (index * 8);
        }
        return value;
    }

    std::vector<std::uint8_t> take(std::size_t count) {
        if (count > data.size() - offset) {
            throw std::runtime_error("osbtk: truncated wire value");
        }
        std::vector<std::uint8_t> result(
            data.begin() + static_cast<std::ptrdiff_t>(offset),
            data.begin() + static_cast<std::ptrdiff_t>(offset + count));
        offset += count;
        return result;
    }

    Json value() {
        const std::uint8_t tag = u8();
        switch (tag) {
            case TAG_NULL:
                return Json{nullptr};
            case TAG_FALSE:
                return Json{false};
            case TAG_TRUE:
                return Json{true};
            case TAG_I64: {
                const auto raw = static_cast<std::int64_t>(u64());
                return Json{static_cast<double>(raw)};
            }
            case TAG_U64:
                return Json{static_cast<double>(u64())};
            case TAG_F64: {
                const std::uint64_t bits = u64();
                double number = 0.0;
                std::memcpy(&number, &bits, sizeof(number));
                return Json{number};
            }
            case TAG_STR: {
                const std::uint32_t length = u32();
                const auto bytes = take(length);
                return Json{std::string(bytes.begin(), bytes.end())};
            }
            case TAG_BYTES: {
                const std::uint32_t length = u32();
                const auto bytes = take(length);
                Json::Array array;
                array.reserve(bytes.size());
                for (const std::uint8_t byte : bytes) {
                    array.push_back(Json{static_cast<double>(byte)});
                }
                return Json{std::move(array)};
            }
            case TAG_ARRAY: {
                const std::uint32_t length = u32();
                Json::Array array;
                array.reserve(length);
                for (std::uint32_t index = 0; index < length; ++index) {
                    array.push_back(value());
                }
                return Json{std::move(array)};
            }
            case TAG_MAP: {
                const std::uint32_t length = u32();
                Json::Object object;
                object.reserve(length);
                for (std::uint32_t index = 0; index < length; ++index) {
                    const std::uint32_t key_length = u32();
                    const auto key_bytes = take(key_length);
                    std::string key(key_bytes.begin(), key_bytes.end());
                    object.emplace_back(std::move(key), value());
                }
                return Json{std::move(object)};
            }
            default:
                throw std::runtime_error(
                    "osbtk: unknown wire value tag " + std::to_string(tag));
        }
    }
};

}  // namespace detail

/// Encodes one value into the compact binary wire format.
inline std::vector<std::uint8_t> encode(const Json& value) {
    std::vector<std::uint8_t> out;
    out.reserve(128);
    detail::encode_value(value, out);
    return out;
}

/// Encodes one value into the compact binary wire format.
inline std::vector<std::uint8_t> encode(const Json& value, std::vector<std::uint8_t>& out) {
    detail::encode_value(value, out);
    return out;
}

/// Decodes one complete value from wire bytes.
inline Json decode(const std::vector<std::uint8_t>& data) {
    detail::Reader reader(data);
    Json value = reader.value();
    if (reader.offset != data.size()) {
        throw std::runtime_error("osbtk: wire value has trailing bytes");
    }
    return value;
}

/// Decodes concatenated frames from a binary bridge response.
inline std::vector<RawFrame> decode_frames(const std::vector<std::uint8_t>& data) {
    std::vector<RawFrame> frames;
    std::size_t offset = 0;
    while (offset < data.size()) {
        if (offset + 5 > data.size()) {
            throw std::runtime_error("osbtk: truncated wire frame header");
        }
        const std::uint8_t kind = data[offset];
        const std::size_t length = static_cast<std::size_t>(data[offset + 1]) |
            (static_cast<std::size_t>(data[offset + 2]) << 8) |
            (static_cast<std::size_t>(data[offset + 3]) << 16) |
            (static_cast<std::size_t>(data[offset + 4]) << 24);
        const std::size_t start = offset + 5;
        if (length > data.size() - start) {
            throw std::runtime_error("osbtk: truncated wire frame payload");
        }
        std::vector<std::uint8_t> payload(
            data.begin() + static_cast<std::ptrdiff_t>(start),
            data.begin() + static_cast<std::ptrdiff_t>(start + length));
        frames.push_back(RawFrame{kind, decode(payload)});
        offset = start + length;
    }
    return frames;
}

inline std::string error_message(const Json& value) {
    if (value.is_object()) {
        if (const Json* error = value.find("error"); error != nullptr && error->is_string()) {
            return error->string();
        }
    }
    return value.is_string() ? value.string() : std::string("binary bridge operation failed");
}

}  // namespace wire

/// Pull generator over binary frames buffered in a native raw session.
class RawGenerator {
public:
    RawGenerator(RawGenerator&& other) noexcept
        : library_(other.library_),
          session_(other.session_),
          finished_(other.finished_),
          pending_(std::move(other.pending_)) {
        other.library_ = nullptr;
        other.session_ = 0;
        other.finished_ = true;
    }

    RawGenerator& operator=(RawGenerator&& other) noexcept {
        if (this != &other) {
            release_session();
            library_ = other.library_;
            session_ = other.session_;
            finished_ = other.finished_;
            pending_ = std::move(other.pending_);
            other.library_ = nullptr;
            other.session_ = 0;
            other.finished_ = true;
        }
        return *this;
    }

    RawGenerator(const RawGenerator&) = delete;
    RawGenerator& operator=(const RawGenerator&) = delete;

    ~RawGenerator() { release_session(); }

    /// Whether another frame can be pulled.
    bool has_next() {
        if (pending_.has_value()) {
            return true;
        }
        if (finished_ || session_ == 0 || library_ == nullptr) {
            return false;
        }
        const std::vector<std::uint8_t> data = library_->call_next(session_);
        if (data.empty()) {
            close();
            return false;
        }
        const std::vector<RawFrame> frames = wire::decode_frames(data);
        if (frames.empty() || frames.front().kind == wire::FRAME_END) {
            close();
            return false;
        }
        pending_ = frames.front();
        if (pending_->kind == wire::FRAME_RESULT || pending_->kind == wire::FRAME_ERROR) {
            finished_ = true;
            release_session();
        }
        return true;
    }

    /// Alias for `has_next` used by C++ iterators.
    bool hasNext() { return has_next(); }

    /// Pulls the next frame; throws when exhausted.
    RawFrame next() {
        if (!has_next()) {
            throw std::out_of_range("osbtk: raw generator exhausted");
        }
        RawFrame frame = std::move(*pending_);
        pending_.reset();
        return frame;
    }

    /// Releases the native session slot.
    void close() {
        finished_ = true;
        release_session();
    }

private:
    friend class RawClient;

    RawGenerator(const osbtk::Library* library, std::uint32_t session)
        : library_(library), session_(session) {}

    const osbtk::Library* library_ = nullptr;
    std::uint32_t session_ = 0;
    bool finished_ = false;
    std::optional<RawFrame> pending_;

    void release_session() {
        if (library_ != nullptr && session_ != 0) {
            try {
                library_->call_close(session_);
            } catch (...) {
                // Best-effort session release.
            }
        }
        session_ = 0;
    }
};

/// Raw binary bridge client returning frame generators/lists.
class RawClient {
public:
    explicit RawClient(const osbtk::Library& library) : library_(&library) {}

    RawClient(const osbtk::Library& library, Json base) : library_(&library), base_(std::move(base)) {}

    /// Opens a pull generator for a request map.
    RawGenerator open(Json request) const {
        const Json merged = merge(std::move(request));
        const std::vector<std::uint8_t> encoded = wire::encode(merged);
        const std::vector<std::uint8_t> response = library_->call_open(encoded);
        const std::vector<RawFrame> frames = wire::decode_frames(response);
        for (const RawFrame& frame : frames) {
            if (frame.kind == wire::FRAME_ERROR) {
                throw std::runtime_error("osbtk: " + wire::error_message(frame.value));
            }
            if (frame.kind != wire::FRAME_RESULT) {
                continue;
            }
            if (!frame.value.is_object()) {
                break;
            }
            if (const Json* error = frame.value.find("error");
                error != nullptr && error->is_string()) {
                throw std::runtime_error("osbtk: " + error->string());
            }
            const Json* session = frame.value.find("session");
            if (session != nullptr && session->is_number()) {
                return RawGenerator(library_, static_cast<std::uint32_t>(session->number()));
            }
            break;
        }
        throw std::runtime_error("osbtk: raw session open returned no session id");
    }

    /// Runs a request and collects all response frames.
    std::vector<RawFrame> call(Json request) const {
        RawGenerator generator = open(std::move(request));
        std::vector<RawFrame> frames;
        while (generator.has_next()) {
            frames.push_back(generator.next());
        }
        return frames;
    }

    /// Runs a request and returns the result payload, throwing on bridge errors.
    Json result(Json request) const {
        for (RawFrame& frame : call(std::move(request))) {
            if (frame.kind == wire::FRAME_ERROR) {
                throw std::runtime_error("osbtk: " + wire::error_message(frame.value));
            }
            if (frame.kind == wire::FRAME_RESULT) {
                if (frame.value.is_object()) {
                    if (const Json* error = frame.value.find("error");
                        error != nullptr && error->is_string()) {
                        throw std::runtime_error("osbtk: " + error->string());
                    }
                }
                return std::move(frame.value);
            }
        }
        throw std::runtime_error("osbtk: binary bridge operation returned no result frame");
    }

private:
    const osbtk::Library* library_;
    Json base_ = Json{Json::Object{}};

    Json merge(Json request) const {
        Json::Object merged;
        if (base_.is_object()) {
            merged = base_.object();
        }
        if (request.is_object()) {
            for (const auto& entry : request.object()) {
                bool replaced = false;
                for (auto& existing : merged) {
                    if (existing.first == entry.first) {
                        existing.second = entry.second;
                        replaced = true;
                        break;
                    }
                }
                if (!replaced) {
                    merged.push_back(entry);
                }
            }
        }
        const bool has_filesystem = [&] {
            for (const auto& entry : merged) {
                if (entry.first == "filesystem") return true;
            }
            return false;
        }();
        if (!has_filesystem) {
            merged.emplace_back("filesystem", Json{osbtk::filesystem_context()});
        }
        std::string op;
        bool call_op = false;
        for (const auto& entry : merged) {
            if (entry.first == "op" && entry.second.is_string()) {
                op = entry.second.string();
                call_op = op.rfind("call.", 0) == 0;
                break;
            }
        }
        if (!op.empty() && !call_op) {
            Json::Object rewritten;
            rewritten.reserve(merged.size() + 1);
            for (auto& entry : merged) {
                if (entry.first != "op") {
                    rewritten.push_back(std::move(entry));
                }
            }
            rewritten.emplace_back("opId", Json{static_cast<double>(wire::op_id(op))});
            return Json{std::move(rewritten)};
        }
        return Json{std::move(merged)};
    }
};

}  // namespace osbtk::sdk
