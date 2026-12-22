#pragma once
// Header-only RAII wrapper over the osbTK C ABI (crates/osb-native, section
// 5.13). The shared library is loaded at runtime, so consumers need no import
// library or link step - just compile with the header and point `Library` at the
// `osb_native` shared object (or construct it without a path to use
// `OSBTK_NATIVE_LIB` / the platform loader search path).

#include <cstdlib>
#include <cstdint>
#include <stdexcept>
#include <string>
#include <vector>

#if defined(_WIN32)
#ifndef NOMINMAX
#define NOMINMAX
#endif
#include <windows.h>
#ifdef near
#undef near
#endif
#ifdef far
#undef far
#endif
#ifdef small
#undef small
#endif
#else
#include <dlfcn.h>
#endif

namespace osbtk {

/// The global filesystem context (`native` or `memory`) attached to bridge
/// requests.
inline std::string& filesystem_context() {
    static std::string value = "native";
    return value;
}

/// Adds the current filesystem context to a JSON bridge request.
inline std::string with_filesystem_context(const std::string& request) {
    if (request.empty() || request.front() != '{' ||
        request.find("\"filesystem\"") != std::string::npos) {
        return request;
    }
    const std::string field = "\"filesystem\":\"" + filesystem_context() + "\"";
    if (request == "{}") {
        return "{" + field + "}";
    }
    if (request.back() == '}') {
        return request.substr(0, request.size() - 1) + "," + field + "}";
    }
    return request;
}

struct BlobResult {
    std::string meta;
    std::vector<std::uint8_t> bytes;
};

class Library {
public:
    /// Loads the platform library from `OSBTK_NATIVE_LIB`, or lets the platform
    /// loader search its default library paths.
    Library() : Library(default_library_path()) {}

    explicit Library(const std::string& path) {
#if defined(_WIN32)
        handle_ = ::LoadLibraryA(path.c_str());
#else
        handle_ = ::dlopen(path.c_str(), RTLD_NOW);
#endif
        if (handle_ == nullptr) {
            throw std::runtime_error("osbtk: cannot load " + path);
        }
        version_ = reinterpret_cast<VersionFn>(symbol("osbtk_version"));
        exec_ = reinterpret_cast<CharFn>(symbol("osbtk_exec"));
        exec_blob_ = reinterpret_cast<ExecBlobFn>(symbol("osbtk_exec_blob"));
        bytes_free_ = reinterpret_cast<BytesFreeFn>(symbol("osbtk_bytes_free"));
        string_free_ = reinterpret_cast<FreeFn>(symbol("osbtk_string_free"));
        runtime_new_ = reinterpret_cast<RuntimeNewFn>(symbol("osbtk_runtime_new"));
        runtime_free_ = reinterpret_cast<RuntimeFreeFn>(symbol("osbtk_runtime_free"));
        runtime_exec_ = reinterpret_cast<RuntimeExecFn>(symbol("osbtk_runtime_exec"));
    }

    ~Library() { close(); }
    Library(const Library&) = delete;
    Library& operator=(const Library&) = delete;

    /// The runtime version string.
    std::string version() const { return take(version_()); }

    /// Runs a JSON request (`{"op": "..."}`) against the runtime.
    std::string exec(const std::string& request) const {
        const std::string prepared = with_filesystem_context(request);
        return take(exec_(prepared.c_str()));
    }

    /// Runs a byte-carrying IO request over the raw in-process transport.
    BlobResult exec_blob(const std::string& request, const std::vector<std::uint8_t>& input) const {
        const std::string prepared = with_filesystem_context(request);
        char* out_json = nullptr;
        std::uint8_t* out_data = nullptr;
        std::size_t out_len = 0;
        exec_blob_(
            prepared.c_str(),
            input.empty() ? nullptr : input.data(),
            input.size(),
            &out_json,
            &out_data,
            &out_len);
        BlobResult result;
        if (out_json != nullptr) {
            result.meta = out_json;
            string_free_(out_json);
        }
        if (out_data != nullptr && out_len > 0) {
            result.bytes.assign(out_data, out_data + out_len);
            bytes_free_(out_data, out_len);
        }
        return result;
    }

    void* runtime_new(double width, double height) const { return runtime_new_(width, height); }
    void runtime_free(void* handle) const { runtime_free_(handle); }
    std::string runtime_exec(void* handle, const std::string& request) const {
        return take(runtime_exec_(handle, request.c_str()));
    }

private:
    using VersionFn = char* (*)();
    using CharFn = char* (*)(const char*);
    using ExecBlobFn = int (*)(
        const char*,
        const std::uint8_t*,
        std::size_t,
        char**,
        std::uint8_t**,
        std::size_t*);
    using BytesFreeFn = void (*)(std::uint8_t*, std::size_t);
    using FreeFn = void (*)(char*);
    using RuntimeNewFn = void* (*)(double, double);
    using RuntimeFreeFn = void (*)(void*);
    using RuntimeExecFn = char* (*)(void*, const char*);

    void* handle_ = nullptr;
    VersionFn version_ = nullptr;
    CharFn exec_ = nullptr;
    ExecBlobFn exec_blob_ = nullptr;
    BytesFreeFn bytes_free_ = nullptr;
    FreeFn string_free_ = nullptr;
    RuntimeNewFn runtime_new_ = nullptr;
    RuntimeFreeFn runtime_free_ = nullptr;
    RuntimeExecFn runtime_exec_ = nullptr;

    static std::string default_library_path() {
        if (const char* configured = std::getenv("OSBTK_NATIVE_LIB")) {
            if (configured[0] != '\0') {
                return configured;
            }
        }
#if defined(_WIN32)
        return "osb_native.dll";
#elif defined(__APPLE__)
        return "libosb_native.dylib";
#else
        return "libosb_native.so";
#endif
    }

    void* symbol(const char* name) const {
#if defined(_WIN32)
        void* address = reinterpret_cast<void*>(::GetProcAddress(static_cast<HMODULE>(handle_), name));
#else
        void* address = ::dlsym(handle_, name);
#endif
        if (address == nullptr) {
            throw std::runtime_error(std::string("osbtk: missing symbol ") + name);
        }
        return address;
    }

    void close() {
        if (handle_ == nullptr) {
            return;
        }
#if defined(_WIN32)
        ::FreeLibrary(static_cast<HMODULE>(handle_));
#else
        ::dlclose(handle_);
#endif
        handle_ = nullptr;
    }

    std::string take(char* value) const {
        if (value == nullptr) {
            return {};
        }
        std::string result(value);
        string_free_(value);
        return result;
    }
};

/// An RAII handle to a live runtime (storyboard + context). Drive the
/// layer/sprite/command surface with JSON requests through `exec`.
class Runtime {
public:
    Runtime(const Library& library, double width = 640.0, double height = 480.0)
        : library_(&library), handle_(library.runtime_new(width, height)) {}

    ~Runtime() {
        if (handle_ != nullptr) {
            library_->runtime_free(handle_);
        }
    }

    Runtime(const Runtime&) = delete;
    Runtime& operator=(const Runtime&) = delete;

    std::string exec(const std::string& request) const {
        return library_->runtime_exec(handle_, with_filesystem_context(request));
    }

private:
    const Library* library_;
    void* handle_;
};

}  // namespace osbtk
