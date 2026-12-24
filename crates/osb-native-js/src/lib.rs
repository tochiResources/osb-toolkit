//! Node-API native library exposing the native Rust `osb-sdk` to Node, Bun and Deno.
//!
//! Built as a regular shared library (`.dll`/`.so`/`.dylib`), not a `.node`
//! extension; the JavaScript loader opens it with `process.dlopen`.
//!
//! The surface is intentionally tiny: `version`, the binary stateless bridge
//! (`execBinary`, `execBinaryWithProgress`, `callOpen`/`callNext`/`callClose`)
//! and a `Runtime` handle (`createRuntime`/`runtimeExec`/`runtimeFree`) for the
//! storyboard runtime. The live runtime handle retains the JSON request ABI.

#![allow(non_camel_case_types)]

use std::ffi::{c_char, c_void, CString};
use std::panic::{catch_unwind, AssertUnwindSafe};
use std::ptr;

type napi_env = *mut c_void;
type napi_value = *mut c_void;
type napi_callback_info = *mut c_void;
type napi_callback = Option<unsafe extern "C" fn(napi_env, napi_callback_info) -> napi_value>;
type napi_finalize = Option<unsafe extern "C" fn(napi_env, *mut c_void, *mut c_void)>;

extern "C" {
    fn napi_get_cb_info(
        env: napi_env,
        info: napi_callback_info,
        argc: *mut usize,
        argv: *mut napi_value,
        this_arg: *mut napi_value,
        data: *mut *mut c_void,
    ) -> i32;
    fn napi_get_value_string_utf8(
        env: napi_env,
        value: napi_value,
        buf: *mut c_char,
        bufsize: usize,
        result: *mut usize,
    ) -> i32;
    fn napi_create_string_utf8(
        env: napi_env,
        str_: *const c_char,
        length: usize,
        result: *mut napi_value,
    ) -> i32;
    fn napi_get_value_double(env: napi_env, value: napi_value, result: *mut f64) -> i32;
    fn napi_is_buffer(env: napi_env, value: napi_value, result: *mut bool) -> i32;
    fn napi_get_buffer_info(
        env: napi_env,
        value: napi_value,
        data: *mut *mut c_void,
        length: *mut usize,
    ) -> i32;
    fn napi_is_typedarray(env: napi_env, value: napi_value, result: *mut bool) -> i32;
    fn napi_get_typedarray_info(
        env: napi_env,
        value: napi_value,
        type_: *mut i32,
        length: *mut usize,
        data: *mut *mut c_void,
        arraybuffer: *mut napi_value,
        byte_offset: *mut usize,
    ) -> i32;
    fn napi_create_buffer_copy(
        env: napi_env,
        length: usize,
        data: *const c_void,
        result_data: *mut *mut c_void,
        result: *mut napi_value,
    ) -> i32;
    fn napi_create_function(
        env: napi_env,
        name: *const c_char,
        length: usize,
        cb: napi_callback,
        data: *mut c_void,
        result: *mut napi_value,
    ) -> i32;
    fn napi_set_named_property(
        env: napi_env,
        object: napi_value,
        name: *const c_char,
        value: napi_value,
    ) -> i32;
    fn napi_create_external(
        env: napi_env,
        data: *mut c_void,
        finalize_cb: napi_finalize,
        finalize_hint: *mut c_void,
        result: *mut napi_value,
    ) -> i32;
    fn napi_get_value_external(env: napi_env, value: napi_value, result: *mut *mut c_void) -> i32;
    fn napi_get_undefined(env: napi_env, result: *mut napi_value) -> i32;
    fn napi_call_function(
        env: napi_env,
        recv: napi_value,
        func: napi_value,
        argc: usize,
        argv: *const napi_value,
        result: *mut napi_value,
    ) -> i32;
    fn napi_throw_error(env: napi_env, code: *const c_char, message: *const c_char) -> i32;
}

struct RuntimeSlot {
    runtime: Option<osb_sdk::bridge::Runtime>,
}

fn check(status: i32) -> Result<(), String> {
    if status == 0 {
        Ok(())
    } else {
        Err(format!("Node-API call failed with status {status}"))
    }
}

fn throw(env: napi_env, message: &str) {
    if let Ok(message) = CString::new(message.replace('\0', " ")) {
        unsafe {
            napi_throw_error(env, ptr::null(), message.as_ptr());
        }
    }
}

fn callback_args<const N: usize>(
    env: napi_env,
    info: napi_callback_info,
) -> Result<[napi_value; N], String> {
    let mut argc = N;
    let mut argv = [ptr::null_mut(); N];
    let mut this = ptr::null_mut();
    let mut data: *mut c_void = ptr::null_mut();
    unsafe {
        check(napi_get_cb_info(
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
    let mut length = 0usize;
    unsafe {
        check(napi_get_value_string_utf8(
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
        check(napi_get_value_string_utf8(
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
    let mut number = 0.0f64;
    unsafe {
        check(napi_get_value_double(env, value, &mut number))?;
    }
    Ok(number)
}

fn get_bytes(env: napi_env, value: napi_value) -> Result<Vec<u8>, String> {
    let mut is_buffer = false;
    unsafe {
        check(napi_is_buffer(env, value, &mut is_buffer))?;
    }
    if is_buffer {
        let mut data: *mut c_void = ptr::null_mut();
        let mut length = 0usize;
        unsafe {
            check(napi_get_buffer_info(env, value, &mut data, &mut length))?;
        }
        if length == 0 || data.is_null() {
            return Ok(Vec::new());
        }
        return Ok(unsafe { std::slice::from_raw_parts(data.cast::<u8>(), length) }.to_vec());
    }
    let mut is_typedarray = false;
    unsafe {
        check(napi_is_typedarray(env, value, &mut is_typedarray))?;
    }
    if is_typedarray {
        let mut kind = 0i32;
        let mut length = 0usize;
        let mut data: *mut c_void = ptr::null_mut();
        let mut arraybuffer = ptr::null_mut();
        let mut byte_offset = 0usize;
        unsafe {
            check(napi_get_typedarray_info(
                env,
                value,
                &mut kind,
                &mut length,
                &mut data,
                &mut arraybuffer,
                &mut byte_offset,
            ))?;
        }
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
    let mut result = ptr::null_mut();
    let data = if bytes.is_empty() {
        [0u8].as_ptr().cast()
    } else {
        bytes.as_ptr().cast()
    };
    unsafe {
        check(napi_create_buffer_copy(
            env,
            bytes.len(),
            data,
            ptr::null_mut(),
            &mut result,
        ))?;
    }
    Ok(result)
}

fn make_string(env: napi_env, value: &str) -> napi_value {
    let mut result = ptr::null_mut();
    let status =
        unsafe { napi_create_string_utf8(env, value.as_ptr().cast(), value.len(), &mut result) };
    if status == 0 {
        result
    } else {
        ptr::null_mut()
    }
}

fn finish(env: napi_env, result: Result<napi_value, String>) -> napi_value {
    match result {
        Ok(value) => value,
        Err(message) => {
            throw(env, &message);
            ptr::null_mut()
        }
    }
}

fn guarded<F>(env: napi_env, body: F) -> napi_value
where
    F: FnOnce() -> Result<napi_value, String>,
{
    match catch_unwind(AssertUnwindSafe(body)) {
        Ok(result) => finish(env, result),
        Err(_) => {
            throw(env, "panic in osb-native-js addon");
            ptr::null_mut()
        }
    }
}

unsafe extern "C" fn js_version(env: napi_env, _info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let version = osb_sdk::Client::version().map_err(|error| error.to_string())?;
        Ok(make_string(env, &version))
    })
}

fn call_progress(env: napi_env, callback: napi_value, event_json: &str) {
    unsafe {
        let mut undefined = ptr::null_mut();
        if napi_get_undefined(env, &mut undefined) != 0 {
            return;
        }
        let argument = make_string(env, event_json);
        let args = [argument];
        let mut result = ptr::null_mut();
        let _ = napi_call_function(env, undefined, callback, 1, args.as_ptr(), &mut result);
    }
}

fn call_progress_bytes(env: napi_env, callback: napi_value, frame: &[u8]) {
    unsafe {
        let mut undefined = ptr::null_mut();
        if napi_get_undefined(env, &mut undefined) != 0 {
            return;
        }
        let Ok(argument) = make_bytes(env, frame) else {
            return;
        };
        let args = [argument];
        let mut result = ptr::null_mut();
        let _ = napi_call_function(env, undefined, callback, 1, args.as_ptr(), &mut result);
    }
}

unsafe extern "C" fn js_exec_binary(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let request = get_bytes(env, argv[0])?;
        let response = osb_sdk::bridge::exec_binary(&request);
        make_bytes(env, &response)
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
        let env_ptr = env;
        let response = osb_sdk::bridge::exec_binary_with_progress(&request, move |frame| {
            call_progress_bytes(env_ptr, callback, frame);
        });
        make_bytes(env, &response)
    })
}

unsafe extern "C" fn js_call_open(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let request = get_bytes(env, argv[0])?;
        let response = osb_sdk::bridge::call_open(&request);
        make_bytes(env, &response)
    })
}

unsafe extern "C" fn js_call_next(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let session = get_number(env, argv[0])? as u32;
        let response = osb_sdk::bridge::call_next(session);
        make_bytes(env, &response)
    })
}

unsafe extern "C" fn js_call_close(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let session = get_number(env, argv[0])? as u32;
        let response = osb_sdk::bridge::call_close(session);
        make_bytes(env, &response)
    })
}

unsafe extern "C" fn js_create_runtime(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<2>(env, info)?;
        let width = get_number(env, argv[0])? as f32;
        let height = get_number(env, argv[1])? as f32;
        let slot = Box::into_raw(Box::new(RuntimeSlot {
            runtime: Some(osb_sdk::bridge::Runtime::new(width, height)),
        }))
        .cast::<c_void>();
        let mut result = ptr::null_mut();
        check(napi_create_external(
            env,
            slot,
            Some(finalize_runtime),
            ptr::null_mut(),
            &mut result,
        ))?;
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
        Ok(make_string(env, &runtime.exec(&request)))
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
        let env_ptr = env;
        let callback_ptr = callback;
        let result = runtime.exec_with_progress(&request, move |event| {
            call_progress(env_ptr, callback_ptr, event);
        });
        Ok(make_string(env, &result))
    })
}

unsafe extern "C" fn js_runtime_free(env: napi_env, info: napi_callback_info) -> napi_value {
    guarded(env, || {
        let argv = callback_args::<1>(env, info)?;
        let slot = runtime_slot(env, argv[0])?;
        (*slot).runtime.take();
        let mut undefined = ptr::null_mut();
        check(napi_get_undefined(env, &mut undefined))?;
        Ok(undefined)
    })
}

unsafe fn runtime_slot(env: napi_env, value: napi_value) -> Result<*mut RuntimeSlot, String> {
    let mut data: *mut c_void = ptr::null_mut();
    check(napi_get_value_external(env, value, &mut data))?;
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
    let functions: [(&[u8], napi_callback); 10] = [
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
        (
            b"runtimeExecWithProgress\0",
            Some(js_runtime_exec_with_progress),
        ),
        (b"runtimeFree\0", Some(js_runtime_free)),
    ];
    for (name, callback) in functions {
        let mut function = ptr::null_mut();
        unsafe {
            check(napi_create_function(
                env,
                name.as_ptr().cast(),
                name.len() - 1,
                callback,
                ptr::null_mut(),
                &mut function,
            ))?;
            check(napi_set_named_property(
                env,
                exports,
                name.as_ptr().cast(),
                function,
            ))?;
        }
    }
    Ok(())
}

#[no_mangle]
pub extern "C" fn napi_register_module_v1(env: napi_env, exports: napi_value) -> napi_value {
    let _ = catch_unwind(AssertUnwindSafe(|| {
        if let Err(message) = register(env, exports) {
            throw(env, &message);
        }
    }));
    exports
}
