// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <cctype>
#include <cstddef>
#include <cstdlib>
#include <initializer_list>
#include <stdexcept>
#include <string>
#include <utility>
#include <variant>
#include <vector>

namespace osbtk::sdk {

// --- Minimal JSON (objects are vector-of-pairs so the type may be incomplete) --

struct Json {
    using Array = std::vector<Json>;
    using Object = std::vector<std::pair<std::string, Json>>;
    std::variant<std::nullptr_t, bool, double, std::string, Array, Object> value;

    bool is_object() const { return std::holds_alternative<Object>(value); }
    bool is_array() const { return std::holds_alternative<Array>(value); }
    bool is_number() const { return std::holds_alternative<double>(value); }
    bool is_string() const { return std::holds_alternative<std::string>(value); }
    bool is_bool() const { return std::holds_alternative<bool>(value); }

    const Object& object() const { return std::get<Object>(value); }
    const Array& array() const { return std::get<Array>(value); }
    double number() const { return is_number() ? std::get<double>(value) : 0.0; }
    bool boolean() const { return is_bool() ? std::get<bool>(value) : false; }
    std::string string() const { return is_string() ? std::get<std::string>(value) : std::string(); }

    const Json* find(const std::string& key) const {
        if (!is_object()) {
            return nullptr;
        }
        for (const auto& entry : object()) {
            if (entry.first == key) {
                return &entry.second;
            }
        }
        return nullptr;
    }

    const Json& at(const std::string& key) const {
        const Json* found = find(key);
        if (found == nullptr) {
            throw std::runtime_error("osbtk: missing JSON key " + key);
        }
        return *found;
    }
};

namespace detail {

struct Parser {
    const std::string& text;
    std::size_t index = 0;

    explicit Parser(const std::string& input) : text(input) {}

    void skip() {
        while (index < text.size() && std::isspace(static_cast<unsigned char>(text[index]))) {
            ++index;
        }
    }

    [[noreturn]] void fail(const std::string& message) const {
        throw std::runtime_error("osbtk: invalid JSON (" + message + ") at " + std::to_string(index));
    }

    Json parse() {
        skip();
        Json value = parse_value();
        skip();
        return value;
    }

    Json parse_value() {
        skip();
        if (index >= text.size()) {
            fail("unexpected end");
        }
        const char c = text[index];
        if (c == '{') return parse_object();
        if (c == '[') return parse_array();
        if (c == '"') return Json{parse_string()};
        if (c == 't' || c == 'f') return parse_bool();
        if (c == 'n') return parse_null();
        return Json{parse_number()};
    }

    Json parse_object() {
        ++index;  // {
        Json::Object object;
        skip();
        if (index < text.size() && text[index] == '}') {
            ++index;
            return Json{object};
        }
        while (true) {
            skip();
            std::string key = parse_string();
            skip();
            if (index >= text.size() || text[index] != ':') fail("expected :");
            ++index;
            object.emplace_back(std::move(key), parse_value());
            skip();
            if (index >= text.size()) fail("unterminated object");
            if (text[index] == ',') {
                ++index;
                continue;
            }
            if (text[index] == '}') {
                ++index;
                break;
            }
            fail("expected , or }");
        }
        return Json{object};
    }

    Json parse_array() {
        ++index;  // [
        Json::Array array;
        skip();
        if (index < text.size() && text[index] == ']') {
            ++index;
            return Json{array};
        }
        while (true) {
            array.push_back(parse_value());
            skip();
            if (index >= text.size()) fail("unterminated array");
            if (text[index] == ',') {
                ++index;
                continue;
            }
            if (text[index] == ']') {
                ++index;
                break;
            }
            fail("expected , or ]");
        }
        return Json{array};
    }

    std::string parse_string() {
        if (index >= text.size() || text[index] != '"') fail("expected string");
        ++index;
        std::string result;
        while (index < text.size()) {
            const char c = text[index++];
            if (c == '"') {
                return result;
            }
            if (c != '\\') {
                result.push_back(c);
                continue;
            }
            if (index >= text.size()) fail("bad escape");
            const char escape = text[index++];
            switch (escape) {
                case '"': result.push_back('"'); break;
                case '\\': result.push_back('\\'); break;
                case '/': result.push_back('/'); break;
                case 'b': result.push_back('\b'); break;
                case 'f': result.push_back('\f'); break;
                case 'n': result.push_back('\n'); break;
                case 'r': result.push_back('\r'); break;
                case 't': result.push_back('\t'); break;
                case 'u': {
                    if (index + 4 > text.size()) fail("bad \\u escape");
                    const int code = std::strtol(text.substr(index, 4).c_str(), nullptr, 16);
                    index += 4;
                    if (code < 0x80) {
                        result.push_back(static_cast<char>(code));
                    } else if (code < 0x800) {
                        result.push_back(static_cast<char>(0xC0 | (code >> 6)));
                        result.push_back(static_cast<char>(0x80 | (code & 0x3F)));
                    } else {
                        result.push_back(static_cast<char>(0xE0 | (code >> 12)));
                        result.push_back(static_cast<char>(0x80 | ((code >> 6) & 0x3F)));
                        result.push_back(static_cast<char>(0x80 | (code & 0x3F)));
                    }
                    break;
                }
                default: fail("unknown escape");
            }
        }
        fail("unterminated string");
    }

    Json parse_bool() {
        if (text.compare(index, 4, "true") == 0) {
            index += 4;
            return Json{true};
        }
        if (text.compare(index, 5, "false") == 0) {
            index += 5;
            return Json{false};
        }
        fail("expected bool");
    }

    Json parse_null() {
        if (text.compare(index, 4, "null") == 0) {
            index += 4;
            return Json{nullptr};
        }
        fail("expected null");
    }

    double parse_number() {
        const char* start = text.c_str() + index;
        char* end = nullptr;
        const double value = std::strtod(start, &end);
        if (end == start) fail("expected number");
        index += static_cast<std::size_t>(end - start);
        return value;
    }
};

inline Json parse_json(const std::string& text) { return Parser(text).parse(); }

inline std::string number(double value) { return std::to_string(value); }

inline std::string quote(const std::string& value) {
    std::string result = "\"";
    for (const char c : value) {
        switch (c) {
            case '"': result += "\\\""; break;
            case '\\': result += "\\\\"; break;
            case '\n': result += "\\n"; break;
            case '\r': result += "\\r"; break;
            case '\t': result += "\\t"; break;
            default: result.push_back(c); break;
        }
    }
    result += "\"";
    return result;
}

/// Serializes a parsed `Json` value back to text.
inline std::string json_text(const Json& value) {
    if (std::holds_alternative<std::nullptr_t>(value.value)) return "null";
    if (const bool* boolean = std::get_if<bool>(&value.value)) {
        return *boolean ? "true" : "false";
    }
    if (const double* number = std::get_if<double>(&value.value)) {
        return detail::number(*number);
    }
    if (const std::string* text = std::get_if<std::string>(&value.value)) {
        return detail::quote(*text);
    }
    if (const Json::Array* array = std::get_if<Json::Array>(&value.value)) {
        std::string out = "[";
        for (std::size_t index = 0; index < array->size(); ++index) {
            if (index > 0) out += ",";
            out += json_text((*array)[index]);
        }
        return out + "]";
    }
    const Json::Object& object = value.object();
    std::string out = "{";
    for (std::size_t index = 0; index < object.size(); ++index) {
        if (index > 0) out += ",";
        out += detail::quote(object[index].first) + ":" + json_text(object[index].second);
    }
    return out + "}";
}

}  // namespace detail

}  // namespace osbtk::sdk
