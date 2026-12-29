//! Node-API module surface of the shared `osb_native` library, so Node, Bun
//! and Deno load the very same `.dll`/`.so`/`.dylib` the C#, C++, Go, Java and
//! Python SDKs use (the JavaScript loader opens it with `process.dlopen`).
//!
//! The `napi_*` functions are resolved from the host process at module
//! registration instead of being linked, so the library keeps no link-time or
//! load-time dependency on Node: other SDKs load it as a plain C ABI library
//! and never touch this module. This mirrors node-gyp's Windows delay-load
//! hook, which binds Node-API to the host executable (`node.exe`, Electron,
//! Bun, Deno, ...) rather than a fixed `node.exe` import.
//!
//! The surface is intentionally tiny: `version`, the binary stateless bridge
//! (`execBinary`, `execBinaryWithProgress`, `callOpen`/`callNext`/`callClose`)
//! and a runtime handle (`createRuntime`/`runtimeExec`/`runtimeFree`) for the
//! storyboard runtime, which retains the JSON request ABI.

#![allow(non_camel_case_types)]

use std::ffi::{c_char, c_void, CString};
use std::panic::{catch_unwind, AssertUnwindSafe};
use std::ptr;
use std::sync::OnceLock;

use crate::runtime::{runtime_exec, runtime_exec_with_progress, OsbTKRuntime};

type napi_env = *mut c_void;
type napi_value = *mut c_void;
type napi_callback_info = *mut c_void;
type napi_callback = Option<unsafe extern "C" fn(napi_env, napi_callback_info) -> napi_value>;
type napi_finalize = Option<unsafe extern "C" fn(napi_env, *mut c_void, *mut c_void)>;

/// Declares the Node-API function table and its host-process resolver.
macro_rules! napi_table {
    ($($field:ident = $symbol:literal : fn($($arg:ty),*);)*) => {
        struct Api {
            $($field: unsafe extern "C" fn($($arg),*) -> i32,)*
        }

        impl Api {
            fn resolve() -> Result<Api, String> {
                Ok(Api {
                    $($field: {
                        let address = host::symbol(concat!($symbol, "\0"))
                            .ok_or_else(|| format!("Node-API symbol {} not found in the host process", $symbol))?;
                        // SAFETY: the host exports this Node-API function with
                        // exactly the declared C signature.
                        unsafe {
                            std::mem::transmute::<*mut c_void, unsafe extern "C" fn($($arg),*) -> i32>(address)
                        }
                    },)*
                })
            }
        }
    };
}

napi_table! {
    get_cb_info = "napi_get_cb_info": fn(napi_env, napi_callback_info, *mut usize, *mut napi_value, *mut napi_value, *mut *mut c_void);
    get_value_string_utf8 = "napi_get_value_string_utf8": fn(napi_env, napi_value, *mut c_char, usize, *mut usize);
    create_string_utf8 = "napi_create_string_utf8": fn(napi_env, *const c_char, usize, *mut napi_value);
    get_value_double = "napi_get_value_double": fn(napi_env, napi_value, *mut f64);
    is_buffer = "napi_is_buffer": fn(napi_env, napi_value, *mut bool);
    get_buffer_info = "napi_get_buffer_info": fn(napi_env, napi_value, *mut *mut c_void, *mut usize);
    is_typedarray = "napi_is_typedarray": fn(napi_env, napi_value, *mut bool);
    get_typedarray_info = "napi_get_typedarray_info": fn(napi_env, napi_value, *mut i32, *mut usize, *mut *mut c_void, *mut napi_value, *mut usize);
    create_buffer_copy = "napi_create_buffer_copy": fn(napi_env, usize, *const c_void, *mut *mut c_void, *mut napi_value);
    create_function = "napi_create_function": fn(napi_env, *const c_char, usize, napi_callback, *mut c_void, *mut napi_value);
    set_named_property = "napi_set_named_property": fn(napi_env, napi_value, *const c_char, napi_value);
    create_external = "napi_create_external": fn(napi_env, *mut c_void, napi_finalize, *mut c_void, *mut napi_value);
    get_value_external = "napi_get_value_external": fn(napi_env, napi_value, *mut *mut c_void);
    get_undefined = "napi_get_undefined": fn(napi_env, *mut napi_value);
    call_function = "napi_call_function": fn(napi_env, napi_value, napi_value, usize, *const napi_value, *mut napi_value);
    throw_error = "napi_throw_error": fn(napi_env, *const c_char, *const c_char);
}

#[cfg(windows)]
mod host {
    use std::ffi::{c_char, c_void};

    #[link(name = "kernel32")]
    extern "system" {
        fn GetModuleHandleW(name: *const u16) -> *mut c_void;
        fn GetProcAddress(module: *mut c_void, name: *const c_char) -> *mut c_void;
    }

    /// Looks `name` (NUL-terminated) up in the host executable, then in the
    /// shared Node library some embedders load (`node.dll`/`libnode.dll`).
    pub(super) fn symbol(name: &str) -> Option<*mut c_void> {
        let wide = |text: &str| text.encode_utf16().chain(Some(0)).collect::<Vec<u16>>();
        let modules = [None, Some(wide("node.dll")), Some(wide("libnode.dll"))];
        for module in &modules {
            // SAFETY: plain Win32 lookups with NUL-terminated names.
            let handle = unsafe {
                GetModuleHandleW(
                    module
                        .as_ref()
                        .map_or(std::ptr::null(), |name| name.as_ptr()),
                )
            };
            if handle.is_null() {
                continue;
            }
            let address = unsafe { GetProcAddress(handle, name.as_ptr().cast()) };
            if !address.is_null() {
                return Some(address);
            }
        }
        None
    }
}

#[cfg(unix)]
mod host {
    use std::ffi::{c_char, c_void};

    extern "C" {
        fn dlsym(handle: *mut c_void, symbol: *const c_char) -> *mut c_void;
    }

    #[cfg(any(target_os = "macos", target_os = "ios"))]
    const RTLD_DEFAULT: *mut c_void = -2isize as *mut c_void;
    #[cfg(not(any(target_os = "macos", target_os = "ios")))]
    const RTLD_DEFAULT: *mut c_void = std::ptr::null_mut();

    /// Looks `name` (NUL-terminated) up across the host process's global
    /// symbol scope, where Node, Bun and Deno export Node-API.
    pub(super) fn symbol(name: &str) -> Option<*mut c_void> {
        // SAFETY: `name` is NUL-terminated; RTLD_DEFAULT searches loaded images.
        let address = unsafe { dlsym(RTLD_DEFAULT, name.as_ptr().cast()) };
        (!address.is_null()).then_some(address)
    }
}

#[cfg(not(any(windows, unix)))]
mod host {
    pub(super) fn symbol(_name: &str) -> Option<*mut std::ffi::c_void> {
        None
    }
}

static API: OnceLock<Result<Api, String>> = OnceLock::new();

fn api() -> Result<&'static Api, String> {
    API.get_or_init(Api::resolve).as_ref().map_err(Clone::clone)
}

struct RuntimeSlot {
    runtime: Option<OsbTKRuntime>,
}

fn check(status: i32) -> Result<(), String> {
    if status == 0 {
        Ok(())
    } else {
        Err(format!("Node-API call failed with status {status}"))
    }
}

fn throw(env: napi_env, message: &str) {
    let Ok(api) = api() else {
        return;
    };
    if let Ok(message) = CString::new(message.replace('\0', " ")) {
        unsafe {
            (api.throw_error)(env, ptr::null(), message.as_ptr());
        }
    }
}

fn callback_args<const N: usize>(
    env: napi_env,
    info: napi_callback_info,
) -> Result<[napi_value; N], String> {
    let api = api()?;
    let mut argc = N;
    let mut argv = [ptr::null_mut(); N];
    let mut this = ptr::null_mut();
    let mut data: *mut c_void = ptr::null_mut();
    unsafe {
        check((api.get_cb_info)(
            env,
            info,
            &mut argc,
            argv.as_mut_ptr(),
            &mut this,
            &mut data,
        ))?;
    }
    if argc < N {
        return Err(format!("expected {N} argument(s), got {argc}"));
    }
    Ok(argv)
}

fn get_string(env: napi_env, value: napi_value) -> Result<String, String> {
    let api = api()?;
    let mut length = 0usize;
    unsafe {
        check((api.get_value_string_utf8)(
            env,
            value,
            ptr::null_mut(),
            0,
            &mut length,
        ))?;
    }
    let mut buffer = vec![0u8; length + 1];
    let mut written = 0usize;
    unsafe {
        check((api.get_value_string_utf8)(
            env,
            value,
            buffer.as_mut_ptr().cast(),
            buffer.len(),
            &mut written,
        ))?;
    }
    buffer.truncate(written);
    String::from_utf8(buffer).map_err(|error| error.to_string())
}

fn get_number(env: napi_env, value: napi_value) -> Result<f64, String> {
    let api = api()?;
    let mut number = 0.0f64;
    unsafe {
        check((api.get_value_double)(env, value, &mut number))?;
    }
    Ok(number)
}

fn get_bytes(env: napi_env, value: napi_value) -> Result<Vec<u8>, String> {
    let api = api()?;
    let mut is_buffer = false;
    unsafe {
        check((api.is_buffer)(env, value, &mut is_buffer))?;
    }
    if is_buffer {
        let mut data: *mut c_void = ptr::null_mut();
        let mut length = 0usize;
        unsafe {
            check((api.get_buffer_info)(env, value, &mut data, &mut length))?;
        }
        if length == 0 || data.is_null() {
            return Ok(Vec::new());
        }
        return Ok(unsafe { std::slice::from_raw_parts(data.cast::<u8>(), length) }.to_vec());
    }
    let mut is_typedarray = false;
    unsafe {
        check((api.is_typedarray)(env, value, &mut is_typedarray))?;
    }
    if is_typedarray {
        let mut kind = 0i32;
        let mut length = 0usize;
        let mut data: *mut c_void = ptr::null_mut();
        let mut arraybuffer = ptr::null_mut();
        let mut byte_offset = 0usize;
        unsafe {
            check((api.get_typedarray_info)(
                env,
                value,
                &mut kind,
                &mut length,
                &mut data,
                &mut arraybuffer,
                &mut byte_offset,
            ))?;
        }
        // napi_int8_array = 0, napi_uint8_array = 1, napi_uint8_clamped_array = 2.
        if kind != 1 && kind != 2 {
            return Err("expected a Uint8Array".to_string());
        }
        if length == 0 || data.is_null() {
            return Ok(Vec::new());
        }
        return Ok(unsafe { std::slice::from_raw_parts(data.cast::<u8>(), length) }.to_vec());
    }
    Err("expected a Buffer or Uint8Array".to_string())
}

fn make_bytes(env: napi_env, bytes: &[u8]) -> Result<napi_value, String> {
    let api = api()?;
    let mut result = ptr::null_mut();
    let data = if bytes.is_empty() {
        [0u8].as_ptr().cast()
    } else {
        bytes.as_ptr().cast()
    };
    unsafe {
        check((api.create_buffer_copy)(
            env,
            bytes.len(),
            data,
            ptr::null_mut(),
            &mut result,
        ))?;
    }
    Ok(result)
}

fn make_string(env: napi_env, value: &str) -> Result<napi_value, String> {
    let api = api()?;
    let mut result = ptr::null_mut();
    unsafe {
        check((api.create_string_utf8)(
            env,
            value.as_ptr().cast(),
            value.len(),
            &mut result,
        ))?;
    }
    Ok(result)
}

fn undefined(env: napi_env) -> Result<napi_value, String> {
    let api = api()?;
    let mut value = ptr::null_mut();
    unsafe {
        check((api.get_undefined)(env, &mut value))?;
    }
    Ok(value)
}

fn guarded<F>(env: napi_env, body: F) -> napi_value
where
    F: FnOnce() -> Result<napi_value, String>,
{
    let result = catch_unwind(AssertUnwindSafe(body))
        .unwrap_or_else(|_| Err("panic in the osb_native Node-API module".to_string()));
    match result {
        Ok(value) => value,
        Err(message) => {
            throw(env, &message);
            ptr::null_mut()
        }
    }
}

/// Calls a JavaScript progress callback with one argument; failures are
/// ignored so progress never aborts the running operation.
fn call_back(env: napi_env, callback: napi_value, argument: Result<napi_value, String>) {
    let (Ok(api), Ok(argument), Ok(receiver)) = (api(), argument, undefined(env)) else {
        return;
    };
    let args = [argument];
    let mut result = ptr::null_mut();
    unsafe {
        let _ = (api.call_function)(env, receiver, callback, 1, args.as_ptr(), &mut result);
    }
}

unsafe extern "C" fn js_version(env: napi_env, _info: napi_callback_info) -> napi_value {
    guarded(env, || make_string(env, env!("CARGO_PKG_VERSION")))
}

unsafe extern "C" fn js_exec_binary(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let request = get_bytes(env, argv[0])?;
        make_bytes(env, &crate::exec_binary(&request))
    })
}

unsafe extern "C" fn js_exec_binary_with_progress(
    env: napi_env,
    info: napi_callback_info,
) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<2>(env, info)?;
        let request = get_bytes(env, argv[0])?;
        let callback = argv[1];
        let response = crate::exec_binary_with_progress(&request, move |frame| {
            call_back(env, callback, make_bytes(env, frame));
        });
        make_bytes(env, &response)
    })
}

unsafe extern "C" fn js_call_open(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let request = get_bytes(env, argv[0])?;
        make_bytes(env, &crate::call_open(&request))
    })
}

unsafe extern "C" fn js_call_next(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let session = get_number(env, argv[0])? as u32;
        make_bytes(env, &crate::call_next(session))
    })
}

unsafe extern "C" fn js_call_close(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let session = get_number(env, argv[0])? as u32;
        make_bytes(env, &crate::call_close(session))
    })
}

unsafe extern "C" fn js_create_runtime(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let api = api()?;
        let argv = callback_args::<2>(env, info)?;
        let width = get_number(env, argv[0])? as f32;
        let height = get_number(env, argv[1])? as f32;
        let slot = Box::into_raw(Box::new(RuntimeSlot {
            runtime: Some(OsbTKRuntime::new(width, height)),
        }))
        .cast::<c_void>();
        let mut result = ptr::null_mut();
        let status = (api.create_external)(
            env,
            slot,
            Some(finalize_runtime),
            ptr::null_mut(),
            &mut result,
        );
        if status != 0 {
            drop(Box::from_raw(slot.cast::<RuntimeSlot>()));
            check(status)?;
        }
        Ok(result)
    })
}

unsafe extern "C" fn js_runtime_exec(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<2>(env, info)?;
        let slot = runtime_slot(env, argv[0])?;
        let request = get_string(env, argv[1])?;
        let Some(runtime) = (*slot).runtime.as_mut() else {
            return Err("runtime has already been disposed".to_string());
        };
        make_string(env, &runtime_exec(runtime, &request))
    })
}

unsafe extern "C" fn js_runtime_exec_binary(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<2>(env, info)?;
        let slot = runtime_slot(env, argv[0])?;
        let request = get_bytes(env, argv[1])?;
        let Some(runtime) = (*slot).runtime.as_mut() else {
            return Err("runtime has already been disposed".to_string());
        };
        make_bytes(env, &crate::runtime_exec_binary(runtime, &request))
    })
}

unsafe extern "C" fn js_runtime_exec_with_progress(
    env: napi_env,
    info: napi_callback_info,
) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<3>(env, info)?;
        let slot = runtime_slot(env, argv[0])?;
        let request = get_string(env, argv[1])?;
        let callback = argv[2];
        let Some(runtime) = (*slot).runtime.as_mut() else {
            return Err("runtime has already been disposed".to_string());
        };
        let result = runtime_exec_with_progress(runtime, &request, move |event| {
            call_back(env, callback, make_string(env, event));
        });
        make_string(env, &result)
    })
}

unsafe extern "C" fn js_runtime_free(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let slot = runtime_slot(env, argv[0])?;
        (*slot).runtime.take();
        undefined(env)
    })
}

unsafe fn runtime_slot(env: napi_env, value: napi_value) -> Result<*mut RuntimeSlot, String> {
    let api = api()?;
    let mut data: *mut c_void = ptr::null_mut();
    check((api.get_value_external)(env, value, &mut data))?;
    if data.is_null() {
        return Err("invalid runtime handle".to_string());
    }
    Ok(data.cast::<RuntimeSlot>())
}

unsafe extern "C" fn finalize_runtime(_env: napi_env, data: *mut c_void, _hint: *mut c_void) {
    if !data.is_null() {
        drop(Box::from_raw(data.cast::<RuntimeSlot>()));
    }
}

fn register(env: napi_env, exports: napi_value) -> Result<(), String> {
    let api = api()?;
    let functions: [(&[u8], napi_callback); 11] = [
        (b"version\0", Some(js_version)),
        (b"execBinary\0", Some(js_exec_binary)),
        (
            b"execBinaryWithProgress\0",
            Some(js_exec_binary_with_progress),
        ),
        (b"callOpen\0", Some(js_call_open)),
        (b"callNext\0", Some(js_call_next)),
        (b"callClose\0", Some(js_call_close)),
        (b"createRuntime\0", Some(js_create_runtime)),
        (b"runtimeExec\0", Some(js_runtime_exec)),
        (b"runtimeExecBinary\0", Some(js_runtime_exec_binary)),
        (
            b"runtimeExecWithProgress\0",
            Some(js_runtime_exec_with_progress),
        ),
        (b"runtimeFree\0", Some(js_runtime_free)),
    ];
    for (name, callback) in functions {
        let mut function = ptr::null_mut();
        unsafe {
            check((api.create_function)(
                env,
                name.as_ptr().cast(),
                name.len() - 1,
                callback,
                ptr::null_mut(),
                &mut function,
            ))?;
            check((api.set_named_property)(
                env,
                exports,
                name.as_ptr().cast(),
                function,
            ))?;
        }
    }
    Ok(())
}

/// Node-API module entry point, called by `process.dlopen` in Node, Bun and
/// Deno. Never called when the library is loaded as a plain C ABI library.
#[no_mangle]
pub extern "C" fn napi_register_module_v1(env: napi_env, exports: napi_value) -> napi_value {
    let _ = catch_unwind(AssertUnwindSafe(|| {
        if let Err(message) = register(env, exports) {
            throw(env, &message);
        }
    }));
    exports
}

#[cfg(test)]
mod tests {
    #[test]
    fn host_lookup_does_not_require_node() {
        // Outside a Node host the Node-API symbols are simply absent, which
        // must surface as an error rather than a crash or link failure.
        assert!(super::host::symbol("napi_definitely_missing_symbol\0").is_none());
    }
}
