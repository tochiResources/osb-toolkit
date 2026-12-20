#[allow(unused_imports)]
use super::*;

pub(super) fn io_path_request(value: &Value) -> Result<PathRequest, String> {
    parse_request(value)
}

pub(super) fn io_environment_op() -> String {
    to_json(&StringResult {
        value: osb_core::io_wasm::environment().as_str().to_string(),
    })
}

pub(super) fn io_install_global_host_op() -> String {
    to_json(&StringResult {
        value: osb_core::io_wasm::install_from_global()
            .as_str()
            .to_string(),
    })
}

pub(super) fn io_read_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::read(&request.path) {
        Ok(content) => to_json(&IoReadResult { content }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_read_string_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::read_string(&request.path) {
        Ok(value) => to_json(&StringResult { value }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_write_op(value: &Value) -> String {
    let request: IoWriteRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io::write_result(&request.path, &request.content) {
        Ok(result) => to_json(&IoWriteResult {
            written: result.written,
            content: result.content,
            filepath: osb_core::io_wasm::output_path(&request.path),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_write_string_op(value: &Value) -> String {
    let request: IoWriteTextRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io::write_string_result(&request.path, &request.content) {
        Ok(result) => to_json(&IoWriteTextResult {
            written: result.written,
            content: result.content,
            filepath: osb_core::io_wasm::output_path(&request.path),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_exists_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&BoolResult {
        value: osb_core::io_wasm::exists(&request.path),
    })
}

pub(super) fn io_is_file_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&BoolResult {
        value: osb_core::io_wasm::is_file(&request.path),
    })
}

pub(super) fn io_is_dir_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&BoolResult {
        value: osb_core::io_wasm::is_dir(&request.path),
    })
}

pub(super) fn io_file_size_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::file_size(&request.path) {
        Ok(value) => to_json(&ScalarResult {
            value: value as f64,
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_list_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::list(&request.path) {
        Ok(entries) => to_json(&IoListResult { entries }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_create_dir_all_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::create_dir_all(&request.path) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_copy_op(value: &Value) -> String {
    let request: IoTransferRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::copy(&request.from, &request.to) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_rename_op(value: &Value) -> String {
    let request: IoTransferRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::rename(&request.from, &request.to) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_remove_file_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::remove_file(&request.path) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_remove_dir_all_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::remove_dir_all(&request.path) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_stat(stat: osb_core::io::Stat) -> IoStat {
    IoStat {
        is_file: stat.is_file,
        is_dir: stat.is_dir,
        is_symlink: stat.is_symlink,
        size: stat.size as f64,
        modified_ms: stat.modified_ms,
        created_ms: stat.created_ms,
        accessed_ms: stat.accessed_ms,
        readonly: stat.readonly,
    }
}

fn ok_or_error(result: osb_core::io_wasm::Result<()>) -> String {
    match result {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_stat_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::stat(&request.path) {
        Ok(stat) => to_json(&io_stat(stat)),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_modified_time_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::modified_ms(&request.path) {
        Ok(value) => to_json(&ScalarResult { value }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_set_modified_time_op(value: &Value) -> String {
    let request: IoSetModifiedRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let ms = request.modified_ms.unwrap_or_else(osb_core::io::now_ms);
    ok_or_error(osb_core::io_wasm::set_modified_ms(&request.path, ms))
}

pub(super) fn io_touch_op(value: &Value) -> String {
    match io_path_request(value) {
        Ok(request) => ok_or_error(osb_core::io_wasm::touch(&request.path)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn io_list_entries_op(value: &Value) -> String {
    let request: IoListEntriesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::list_entries(&request.path, request.recursive.unwrap_or(false)) {
        Ok(entries) => to_json(&IoListEntriesResult {
            entries: entries
                .into_iter()
                .map(|entry| IoEntry {
                    path: entry.path,
                    name: entry.name,
                    stat: io_stat(entry.stat),
                })
                .collect(),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_append_op(value: &Value) -> String {
    match parse_request::<IoWriteRequest>(value) {
        Ok(request) => ok_or_error(osb_core::io_wasm::append(&request.path, &request.content)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn io_append_string_op(value: &Value) -> String {
    match parse_request::<IoWriteTextRequest>(value) {
        Ok(request) => ok_or_error(osb_core::io_wasm::append(
            &request.path,
            request.content.as_bytes(),
        )),
        Err(error) => error_json(&error),
    }
}

pub(super) fn io_remove_dir_op(value: &Value) -> String {
    match io_path_request(value) {
        Ok(request) => ok_or_error(osb_core::io_wasm::remove_dir(&request.path)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn io_absolute_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::absolute(&request.path) {
        Ok(value) => to_json(&StringResult { value }),
        Err(error) => error_json(&error.to_string()),
    }
}
