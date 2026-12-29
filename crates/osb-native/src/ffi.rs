//! The C ABI entry points. Each returns a NUL-terminated UTF-8 JSON string that
//! the caller releases with [`osbtk_string_free`]; `catch_unwind` keeps a panic
//! from unwinding across the boundary.

use std::ffi::{c_char, CStr, CString};
use std::panic::{catch_unwind, AssertUnwindSafe};

use crate::error_json;
use crate::exec::{exec, exec_blob};
use crate::runtime::{runtime_exec, OsbTKRuntime};

fn into_c_string(value: String) -> *mut c_char {
    CString::new(value)
        .map(CString::into_raw)
        .unwrap_or(std::ptr::null_mut())
}

fn guarded<F: FnOnce() -> String>(f: F) -> *mut c_char {
    into_c_string(
        catch_unwind(AssertUnwindSafe(f))
            .unwrap_or_else(|_| error_json("panic at the FFI boundary")),
    )
}

/// # Safety
/// `ptr` must be null or a NUL-terminated UTF-8 C string valid for the call.
unsafe fn read(ptr: *const c_char) -> Result<String, String> {
    if ptr.is_null() {
        return Err("null input".into());
    }
    CStr::from_ptr(ptr)
        .to_str()
        .map(str::to_string)
        .map_err(|error| error.to_string())
}

/// The runtime version string.
#[no_mangle]
pub extern "C" fn osbtk_version() -> *mut c_char {
    into_c_string(env!("CARGO_PKG_VERSION").to_string())
}

/// Runs a JSON request (`{"op": "...", ...}`) against the runtime, returning JSON.
///
/// # Safety
///
/// `request_json` must be a NUL-terminated UTF-8 C string, or null (which returns
/// an error JSON). The result must be released with [`osbtk_string_free`].
#[no_mangle]
pub unsafe extern "C" fn osbtk_exec(request_json: *const c_char) -> *mut c_char {
    let request = read(request_json);
    guarded(move || match request {
        Ok(request) => exec(&request),
        Err(error) => error_json(&error),
    })
}

/// Runs a byte-carrying IO request, keeping metadata as JSON and the payload as
/// raw bytes. Returns 1 when the out slots were populated.
///
/// # Safety
///
/// `request_json` must be a NUL-terminated UTF-8 C string. `input` must point
/// to `input_len` readable bytes (or be null when `input_len` is zero). The out
/// parameters must be valid writable pointers; release `out_json` with
/// [`osbtk_string_free`] and `out_data` with [`osbtk_bytes_free`].
#[no_mangle]
pub unsafe extern "C" fn osbtk_exec_blob(
    request_json: *const c_char,
    input: *const u8,
    input_len: usize,
    out_json: *mut *mut c_char,
    out_data: *mut *mut u8,
    out_len: *mut usize,
) -> i32 {
    if !out_json.is_null() {
        *out_json = std::ptr::null_mut();
    }
    if !out_data.is_null() {
        *out_data = std::ptr::null_mut();
    }
    if !out_len.is_null() {
        *out_len = 0;
    }
    let filled = catch_unwind(AssertUnwindSafe(|| {
        let request = match read(request_json) {
            Ok(request) => request,
            Err(error) => return (error_json(&error), Vec::new()),
        };
        let bytes = if input_len == 0 || input.is_null() {
            &[][..]
        } else {
            std::slice::from_raw_parts(input, input_len)
        };
        exec_blob(&request, bytes)
    }))
    .unwrap_or_else(|_| (error_json("panic at the FFI boundary"), Vec::new()));
    let (meta, bytes) = filled;
    if !out_json.is_null() {
        *out_json = into_c_string(meta);
    }
    if !out_data.is_null() && !out_len.is_null() {
        let len = bytes.len();
        if len > 0 {
            let boxed = bytes.into_boxed_slice();
            *out_data = Box::into_raw(boxed).cast::<u8>();
        }
        *out_len = len;
    }
    1
}

/// Runs a binary wire request and returns the framed response bytes. The out
/// buffer must be released with [`osbtk_bytes_free`].
///
/// # Safety
///
/// `request` must point to `request_len` readable bytes (or be null when the
/// length is zero); `out_data` and `out_len` must be valid writable pointers.
#[no_mangle]
pub unsafe extern "C" fn osbtk_exec_binary(
    request: *const u8,
    request_len: usize,
    out_data: *mut *mut u8,
    out_len: *mut usize,
) -> i32 {
    if !out_data.is_null() {
        *out_data = std::ptr::null_mut();
    }
    if !out_len.is_null() {
        *out_len = 0;
    }
    let bytes = if request_len == 0 || request.is_null() {
        &[][..]
    } else {
        std::slice::from_raw_parts(request, request_len)
    };
    let result = catch_unwind(AssertUnwindSafe(|| crate::exec_binary(bytes)))
        .unwrap_or_else(|_| crate::exec_binary(b""));
    if !out_data.is_null() && !out_len.is_null() {
        let len = result.len();
        if len > 0 {
            *out_data = Box::into_raw(result.into_boxed_slice()).cast::<u8>();
        }
        *out_len = len;
    }
    1
}

/// Runs one binary wire request against a runtime handle and returns framed
/// binary response bytes through `out_data` / `out_len` (release them with
/// [`osbtk_bytes_free`]). Operations the runtime does not handle itself skip
/// the JSON value tree and run through the typed dispatcher.
///
/// Returns 1 when response bytes were written.
///
/// # Safety
///
/// `runtime` must come from [`osbtk_runtime_new`] and not be freed; `request`
/// must point to `request_len` readable bytes (or be null when the length is
/// zero); `out_data` and `out_len` must be valid writable pointers.
#[no_mangle]
pub unsafe extern "C" fn osbtk_runtime_exec_binary(
    runtime: *mut OsbTKRuntime,
    request: *const u8,
    request_len: usize,
    out_data: *mut *mut u8,
    out_len: *mut usize,
) -> i32 {
    if !out_data.is_null() {
        *out_data = std::ptr::null_mut();
    }
    if !out_len.is_null() {
        *out_len = 0;
    }
    let bytes = if request_len == 0 || request.is_null() {
        &[][..]
    } else {
        std::slice::from_raw_parts(request, request_len)
    };
    let result = if runtime.is_null() {
        crate::exec::json_result_frame(&error_json("null runtime"))
    } else {
        let runtime = &mut *runtime;
        catch_unwind(AssertUnwindSafe(|| {
            crate::runtime_exec_binary(runtime, bytes)
        }))
        .unwrap_or_else(|_| {
            crate::exec::json_result_frame(&error_json("runtime operation panicked"))
        })
    };
    if !out_data.is_null() && !out_len.is_null() {
        let len = result.len();
        if len > 0 {
            *out_data = Box::into_raw(result.into_boxed_slice()).cast::<u8>();
        }
        *out_len = len;
    }
    1
}

/// Releases raw bytes returned by [`osbtk_exec_blob`], [`osbtk_exec_binary`],
/// [`osbtk_runtime_exec_binary`], [`osbtk_call_open`], [`osbtk_call_next`] or
/// [`osbtk_call_close`].
///
/// # Safety
///
/// `ptr` must be a pointer returned by one of those functions with the same
/// `len`, or null; it must not be freed twice.
#[no_mangle]
pub unsafe extern "C" fn osbtk_bytes_free(ptr: *mut u8, len: usize) {
    if !ptr.is_null() && len > 0 {
        let slice = std::ptr::slice_from_raw_parts_mut(ptr, len);
        drop(Box::from_raw(slice));
    }
}

unsafe fn write_byte_result(result: Vec<u8>, out_data: *mut *mut u8, out_len: *mut usize) -> i32 {
    if !out_data.is_null() {
        *out_data = std::ptr::null_mut();
    }
    if !out_len.is_null() {
        *out_len = 0;
    }
    if !out_data.is_null() && !out_len.is_null() {
        let len = result.len();
        if len > 0 {
            *out_data = Box::into_raw(result.into_boxed_slice()).cast::<u8>();
        }
        *out_len = len;
    }
    1
}

/// Opens a raw pull session for a binary wire request. The returned result
/// frame carries `{ "session": id }`.
///
/// # Safety
///
/// `request` must point to `request_len` readable bytes (or be null when the
/// length is zero); `out_data` and `out_len` must be valid writable pointers.
#[no_mangle]
pub unsafe extern "C" fn osbtk_call_open(
    request: *const u8,
    request_len: usize,
    out_data: *mut *mut u8,
    out_len: *mut usize,
) -> i32 {
    let bytes = if request_len == 0 || request.is_null() {
        &[][..]
    } else {
        std::slice::from_raw_parts(request, request_len)
    };
    let result = catch_unwind(AssertUnwindSafe(|| crate::call_open(bytes)))
        .unwrap_or_else(|_| crate::call_open(b""));
    write_byte_result(result, out_data, out_len)
}

/// Pulls the next frame from a raw session. Exhausted sessions return a
/// `FRAME_END` frame.
///
/// # Safety
///
/// `out_data` and `out_len` must be valid writable pointers.
#[no_mangle]
pub unsafe extern "C" fn osbtk_call_next(
    session: u32,
    out_data: *mut *mut u8,
    out_len: *mut usize,
) -> i32 {
    let result = catch_unwind(AssertUnwindSafe(|| crate::call_next(session)))
        .unwrap_or_else(|_| crate::call_next(session));
    write_byte_result(result, out_data, out_len)
}

/// Releases a raw session slot.
///
/// # Safety
///
/// `out_data` and `out_len` must be valid writable pointers.
#[no_mangle]
pub unsafe extern "C" fn osbtk_call_close(
    session: u32,
    out_data: *mut *mut u8,
    out_len: *mut usize,
) -> i32 {
    let result = catch_unwind(AssertUnwindSafe(|| crate::call_close(session)))
        .unwrap_or_else(|_| crate::call_close(session));
    write_byte_result(result, out_data, out_len)
}

/// Releases a string returned by any `osbtk_*` function.
///
/// # Safety
///
/// `ptr` must be a pointer previously returned by an `osbtk_*` function and not
/// already freed; null is ignored.
#[no_mangle]
pub unsafe extern "C" fn osbtk_string_free(ptr: *mut c_char) {
    if !ptr.is_null() {
        drop(CString::from_raw(ptr));
    }
}

/// Creates a runtime handle (storyboard + context) of the given resolution.
#[no_mangle]
pub extern "C" fn osbtk_runtime_new(width: f64, height: f64) -> *mut OsbTKRuntime {
    Box::into_raw(Box::new(OsbTKRuntime::new(width as f32, height as f32)))
}

/// Releases a runtime handle created by [`osbtk_runtime_new`].
///
/// # Safety
///
/// `runtime` must be a pointer returned by [`osbtk_runtime_new`] and not already
/// freed; null is ignored.
#[no_mangle]
pub unsafe extern "C" fn osbtk_runtime_free(runtime: *mut OsbTKRuntime) {
    if !runtime.is_null() {
        drop(Box::from_raw(runtime));
    }
}

/// Runs a JSON request against a runtime handle (layers/sprites/commands/sampling).
///
/// # Safety
///
/// `runtime` must be a live pointer from [`osbtk_runtime_new`]; `request_json`
/// must be a NUL-terminated UTF-8 C string or null. Free the result with
/// [`osbtk_string_free`].
#[no_mangle]
pub unsafe extern "C" fn osbtk_runtime_exec(
    runtime: *mut OsbTKRuntime,
    request_json: *const c_char,
) -> *mut c_char {
    if runtime.is_null() {
        return guarded(|| error_json("null runtime"));
    }
    let runtime = &mut *runtime;
    let request = read(request_json);
    guarded(move || match request {
        Ok(request) => runtime_exec(runtime, &request),
        Err(error) => error_json(&error),
    })
}

#[cfg(test)]
mod tests {
    use super::*;

    /// Reads and frees an `osbtk_*` result.
    unsafe fn take(ptr: *mut c_char) -> String {
        let value = CStr::from_ptr(ptr).to_str().unwrap().to_string();
        osbtk_string_free(ptr);
        value
    }

    #[test]
    fn exec_round_trips_through_the_c_abi() {
        let request = CString::new(r#"{"op":"Engine.version"}"#).unwrap();
        let value: serde_json::Value =
            serde_json::from_str(&unsafe { take(osbtk_exec(request.as_ptr())) }).unwrap();
        assert_eq!(value["version"], env!("CARGO_PKG_VERSION"));

        let null = unsafe { take(osbtk_exec(std::ptr::null())) };
        assert!(serde_json::from_str::<serde_json::Value>(&null).unwrap()["error"].is_string());
    }

    #[test]
    fn runtime_exec_binary_round_trips_through_the_c_abi() {
        let request = crate::wire::encode_value_bytes(&serde_json::json!({
            "op": "Generator.getLayer2d",
            "name": "Foreground"
        }))
        .unwrap();
        let run = |runtime: *mut OsbTKRuntime| unsafe {
            let mut data = std::ptr::null_mut();
            let mut len = 0usize;
            let written = osbtk_runtime_exec_binary(
                runtime,
                request.as_ptr(),
                request.len(),
                &mut data,
                &mut len,
            );
            assert_eq!(written, 1);
            let bytes = std::slice::from_raw_parts(data, len).to_vec();
            osbtk_bytes_free(data, len);
            assert_eq!(bytes[0], crate::wire::FRAME_RESULT);
            crate::wire::decode_value(&bytes[5..]).unwrap()
        };
        let runtime = osbtk_runtime_new(640.0, 480.0);
        let layer = run(runtime);
        assert!(layer.get("error").is_none(), "{layer}");
        unsafe { osbtk_runtime_free(runtime) };
        assert!(run(std::ptr::null_mut())["error"].is_string());
    }

    #[test]
    fn version_and_string_free_are_safe() {
        let version = unsafe { take(osbtk_version()) };
        assert!(!version.is_empty());
        unsafe { osbtk_string_free(std::ptr::null_mut()) };
    }
}
