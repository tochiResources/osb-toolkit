// Part of the hand-written C++ SDK layered over the native `osbtk` binding:
// the live runtime the generated `osbtk::osb_client` clients run on. Use
// `osbtk::osb_client::create_storyboard` and its typed clients instead of
// calling `Runtime::exec` directly.
#pragma once

#include <stdexcept>
#include <string>

#include "../types.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

/// A live storyboard runtime bound to a native handle.
class Runtime {
public:
    Runtime(const Library& library, double width = 640.0, double height = 480.0)
        : native_(library, width, height) {}

    /// Runs a raw bridge request (`op` + a JSON body) against this runtime.
    Json exec(const std::string& op, const std::string& body) { return call(op, body); }

private:
    osbtk::Runtime native_;

    Json call(const std::string& op, const std::string& body) {
        std::string fields = body;
        if (!fields.empty() && fields.front() == '{' && fields.back() == '}') {
            fields = fields.substr(1, fields.size() - 2);
        }
        std::string request = "{\"op\":\"" + op + "\"";
        if (!fields.empty()) {
            request += "," + fields;
        }
        request += "}";
        Json json = detail::parse_json(native_.exec(request));
        if (const Json* error = json.find("error"); error != nullptr) {
            throw std::runtime_error("osbtk: " + error->string());
        }
        return json;
    }
};

}  // namespace osbtk::sdk
