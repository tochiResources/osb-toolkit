#[allow(unused_imports)]
use super::*;

use std::path::PathBuf;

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

fn write_result_json(result: osb_core::io::WriteResult, path: &str) -> String {
    to_json(&IoWriteResult {
        written: result.written,
        content: result.content,
        filepath: osb_core::io_wasm::output_path(path),
    })
}

pub(super) fn io_read_buffer_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::read_buffer(&request.path) {
        Ok(buffer) => to_json(&IoBuffer {
            content: buffer.into_vec(),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_write_buffer_op(value: &Value) -> String {
    let request: IoWriteBufferRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::write_buffer(&request.path, request.buffer.content) {
        Ok(result) => write_result_json(result, &request.path),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_append_buffer_op(value: &Value) -> String {
    let request: IoWriteBufferRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    ok_or_error(osb_core::io_wasm::append_buffer(
        &request.path,
        request.buffer.content,
    ))
}

fn core_blob(blob: IoBlob) -> osb_core::io::Blob {
    osb_core::io::Blob {
        content: blob.content,
        mime_type: blob.mime_type,
    }
}

pub(super) fn io_read_blob_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::read_blob(&request.path) {
        Ok(blob) => to_json(&IoBlob {
            content: blob.content,
            mime_type: blob.mime_type,
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_write_blob_op(value: &Value) -> String {
    let request: IoWriteBlobRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::write_blob(&request.path, core_blob(request.blob)) {
        Ok(result) => write_result_json(result, &request.path),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_append_blob_op(value: &Value) -> String {
    let request: IoWriteBlobRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    ok_or_error(osb_core::io_wasm::append_blob(
        &request.path,
        core_blob(request.blob),
    ))
}

pub(super) fn io_open_read_stream_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::open_read_stream(&request.path) {
        Ok(handle) => to_json(&IoStreamHandle { id: handle.id }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_read_stream_chunk_op(value: &Value) -> String {
    let request: IoReadStreamChunkRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let max_bytes = request
        .max_bytes
        .filter(|value| value.is_finite() && *value > 0.0)
        .map(|value| value.floor() as usize);
    match osb_core::io_wasm::read_stream_chunk(&request.id, max_bytes) {
        Ok(chunk) => to_json(&IoStreamChunk {
            content: chunk.content,
            done: chunk.done,
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_close_read_stream_op(value: &Value) -> String {
    let request: IoStreamIdRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    ok_or_error(osb_core::io_wasm::close_read_stream(&request.id))
}

pub(super) fn io_open_write_stream_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::open_write_stream(&request.path) {
        Ok(handle) => to_json(&IoStreamHandle { id: handle.id }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_write_stream_chunk_op(value: &Value) -> String {
    let request: IoWriteStreamChunkRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    ok_or_error(osb_core::io_wasm::write_stream_chunk(
        &request.id,
        &request.content,
    ))
}

pub(super) fn io_close_write_stream_op(value: &Value) -> String {
    let request: IoStreamIdRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::close_write_stream(&request.id) {
        Ok(result) => {
            let path = result.filepath.clone();
            write_result_json(result, &path)
        }
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_cancel_stream_op(value: &Value) -> String {
    let request: IoStreamIdRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    ok_or_error(osb_core::io_wasm::cancel_stream(&request.id))
}

pub(super) fn io_temp_dir_op() -> String {
    to_json(&StringResult {
        value: osb_core::io::temp_dir().to_string_lossy().into_owned(),
    })
}

pub(super) fn io_temp_path_op(value: &Value) -> String {
    let request: IoTempPathRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let prefix = request.prefix.as_deref().unwrap_or("osbtk");
    to_json(&StringResult {
        value: osb_core::io_wasm::temp_path(prefix)
            .map(|path| path.to_string_lossy().into_owned())
            .unwrap_or_default(),
    })
}

pub(super) fn io_create_temp_dir_op(value: &Value) -> String {
    let request: IoCreateTempDirRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let prefix = request.prefix.as_deref().unwrap_or("osbtk");
    match osb_core::io_wasm::temp_dir_create(prefix) {
        Ok(path) => to_json(&StringResult {
            value: path.to_string_lossy().into_owned(),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn picker_options(request: IoPickerRequest) -> osb_core::io::PickerOptions {
    osb_core::io::PickerOptions {
        title: request.title,
        initial_directory: request
            .initial_directory
            .filter(|path| !path.is_empty())
            .map(PathBuf::from),
        filters: request
            .filters
            .into_iter()
            .map(|filter| osb_core::io::FileFilter::new(filter.name, filter.extensions))
            .collect(),
        suggested_name: request.suggested_name.filter(|name| !name.is_empty()),
    }
}

fn picker_result(result: osb_core::io::PickerResult<Vec<PathBuf>>) -> String {
    match result {
        Ok(paths) => to_json(&IoPickResult {
            paths: paths
                .into_iter()
                .map(|path| path.to_string_lossy().into_owned())
                .collect(),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn picker_request(value: &Value) -> Result<osb_core::io::PickerOptions, String> {
    let request: IoPickerRequest = parse_request(value)?;
    Ok(picker_options(request))
}

pub(super) fn io_pick_file_op(value: &Value) -> String {
    let options = match picker_request(value) {
        Ok(options) => options,
        Err(error) => return error_json(&error),
    };
    picker_result(osb_core::io::pick_file(&options).map(|path| path.into_iter().collect()))
}

pub(super) fn io_pick_files_op(value: &Value) -> String {
    let options = match picker_request(value) {
        Ok(options) => options,
        Err(error) => return error_json(&error),
    };
    picker_result(osb_core::io::pick_files(&options))
}

pub(super) fn io_pick_folder_op(value: &Value) -> String {
    let options = match picker_request(value) {
        Ok(options) => options,
        Err(error) => return error_json(&error),
    };
    picker_result(osb_core::io::pick_folder(&options).map(|path| path.into_iter().collect()))
}

pub(super) fn io_pick_folders_op(value: &Value) -> String {
    let options = match picker_request(value) {
        Ok(options) => options,
        Err(error) => return error_json(&error),
    };
    picker_result(osb_core::io::pick_folders(&options))
}

pub(super) fn io_save_file_op(value: &Value) -> String {
    let options = match picker_request(value) {
        Ok(options) => options,
        Err(error) => return error_json(&error),
    };
    picker_result(osb_core::io::save_file(&options).map(|path| path.into_iter().collect()))
}

fn raw_path(value: &Value) -> Result<&str, String> {
    value
        .get("path")
        .and_then(Value::as_str)
        .ok_or_else(|| "missing `path`".to_string())
}

fn raw_id(value: &Value) -> Result<&str, String> {
    value
        .get("id")
        .and_then(Value::as_str)
        .ok_or_else(|| "missing `id`".to_string())
}

fn raw_write_meta(result: &osb_core::io::WriteResult, path: &str) -> String {
    let filepath = if path.is_empty() {
        osb_core::io_wasm::output_path(&result.filepath)
    } else {
        osb_core::io_wasm::output_path(path)
    };
    serde_json::json!({
        "filepath": filepath,
        "written": result.written,
    })
    .to_string()
}

fn raw_write_result(
    result: osb_core::io::WriteResult,
    path: &str,
) -> Result<(String, Vec<u8>), String> {
    let meta = raw_write_meta(&result, path);
    Ok((meta, result.content))
}

/// Runs a byte-carrying IO operation with the payload kept out of the JSON
/// metadata. Returns the response metadata JSON and raw output bytes.
pub(super) fn binary_op(
    op: &str,
    value: &Value,
    input: &[u8],
) -> Result<(String, Vec<u8>), String> {
    match op {
        "IO.read" | "IO.readSync" | "IO.readBuffer" | "IO.readBufferSync" => {
            let path = raw_path(value)?;
            let bytes = osb_core::io_wasm::read(path).map_err(|error| error.to_string())?;
            Ok(("{}".to_string(), bytes))
        }
        "IO.readBlob" | "IO.readBlobSync" => {
            let path = raw_path(value)?;
            let blob = osb_core::io_wasm::read_blob(path).map_err(|error| error.to_string())?;
            let meta = serde_json::json!({ "mimeType": blob.mime_type }).to_string();
            Ok((meta, blob.content))
        }
        "IO.write" | "IO.writeSync" | "IO.writeBuffer" | "IO.writeBufferSync" => {
            let path = raw_path(value)?;
            let result = osb_core::io_wasm::write_buffer(path, input.to_vec())
                .map_err(|error| error.to_string())?;
            raw_write_result(result, path)
        }
        "IO.writeBlob" | "IO.writeBlobSync" => {
            let path = raw_path(value)?;
            let mime_type = value
                .get("mimeType")
                .and_then(Value::as_str)
                .or_else(|| {
                    value
                        .get("blob")
                        .and_then(|blob| blob.get("mimeType"))
                        .and_then(Value::as_str)
                })
                .map(str::to_string);
            let blob = osb_core::io::Blob {
                content: input.to_vec(),
                mime_type,
            };
            let result =
                osb_core::io_wasm::write_blob(path, blob).map_err(|error| error.to_string())?;
            raw_write_result(result, path)
        }
        "IO.append" | "IO.appendSync" | "IO.appendBuffer" | "IO.appendBufferSync" => {
            let path = raw_path(value)?;
            osb_core::io_wasm::append_buffer(path, input.to_vec())
                .map_err(|error| error.to_string())?;
            Ok((serde_json::json!({ "ok": true }).to_string(), Vec::new()))
        }
        "IO.appendBlob" | "IO.appendBlobSync" => {
            let path = raw_path(value)?;
            let mime_type = value
                .get("mimeType")
                .and_then(Value::as_str)
                .or_else(|| {
                    value
                        .get("blob")
                        .and_then(|blob| blob.get("mimeType"))
                        .and_then(Value::as_str)
                })
                .map(str::to_string);
            let blob = osb_core::io::Blob {
                content: input.to_vec(),
                mime_type,
            };
            osb_core::io_wasm::append_blob(path, blob).map_err(|error| error.to_string())?;
            Ok((serde_json::json!({ "ok": true }).to_string(), Vec::new()))
        }
        "IO.readStreamChunk" | "IO.readStreamChunkSync" => {
            let id = raw_id(value)?;
            let max_bytes = value
                .get("maxBytes")
                .and_then(Value::as_f64)
                .filter(|value| value.is_finite() && *value > 0.0)
                .map(|value| value.floor() as usize);
            let chunk = osb_core::io_wasm::read_stream_chunk(id, max_bytes)
                .map_err(|error| error.to_string())?;
            let meta = serde_json::json!({ "done": chunk.done }).to_string();
            Ok((meta, chunk.content))
        }
        "IO.writeStreamChunk" | "IO.writeStreamChunkSync" => {
            let id = raw_id(value)?;
            osb_core::io_wasm::write_stream_chunk(id, input).map_err(|error| error.to_string())?;
            Ok((serde_json::json!({ "ok": true }).to_string(), Vec::new()))
        }
        "IO.closeWriteStream" | "IO.closeWriteStreamSync" => {
            let id = raw_id(value)?;
            let result =
                osb_core::io_wasm::close_write_stream(id).map_err(|error| error.to_string())?;
            raw_write_result(result, "")
        }
        _ => Err(format!("unsupported raw IO op: {op}")),
    }
}
