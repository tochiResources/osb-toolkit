//! `AfterEffects` operations: static `.aep`/`.aepx` parsing and live extraction rows.

use serde_json::Value;

use super::parse_request;
use crate::{error_json, to_json};
use osb_ae::tree::{Body, Chunk};
use osb_ae::AepFile;
use osb_api::after_effects::{
    AeDocument as WireDocument, AeDocumentChunk, AeDocumentFormat, AeDocumentParseRequest,
    AeReport as WireReport, AeReportLoss, AeWriteDocumentRequest, AeWriteResult,
};

fn ae_document_json(
    result: Result<osb_ae::AeDocument, osb_ae::AeError>,
    options: &osb_api::after_effects::AeParseOptions,
) -> String {
    match result {
        Ok(document) => to_json(&osb_api::after_effects::AeProject::from_document(
            &document, options,
        )),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn clear_cache() -> String {
    match osb_runtime::cache::clear_shared() {
        Ok(_) => to_json(&osb_api::OkResult { ok: true }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn parse_aep(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseAepRequest = request!(value);
    parse_aep_typed(request)
}

/// `AfterEffects.parseAep` reports these steps: the file read, the chunk
/// tree, the normalized project and its serialization.
const PARSE_AEP_STEPS: f64 = 4.0;

fn parse_aep_step(step: f64) {
    osb_core::progress::report("parse", step, Some(PARSE_AEP_STEPS));
}

pub(crate) fn parse_aep_typed(request: osb_api::after_effects::AeParseAepRequest) -> String {
    parse_aep_step(0.0);
    let mut options = request.options.unwrap_or_default();
    let owned;
    let bytes: &[u8] = if !request.bytes.is_empty() {
        &request.bytes
    } else if let Some(path) = request.path {
        if options.project_root.is_none() {
            options.project_root = std::path::Path::new(&path)
                .parent()
                .map(|parent| parent.to_string_lossy().into_owned());
        }
        owned = match osb_core::io::read(&path) {
            Ok(bytes) => bytes,
            Err(error) => return error_json(&error.to_string()),
        };
        &owned
    } else {
        return error_json("AfterEffects.parseAep requires `path` or `bytes`");
    };
    parse_aep_step(1.0);
    let document = match osb_ae::AeDocument::parse_aep(bytes) {
        Ok(document) => document,
        Err(error) => return error_json(&error.to_string()),
    };
    parse_aep_step(2.0);
    let project = osb_api::after_effects::AeProject::from_document(&document, &options);
    drop(document);
    parse_aep_step(3.0);
    let result = to_json(&project);
    parse_aep_step(PARSE_AEP_STEPS);
    result
}

pub(super) fn parse_aepx(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseAepxRequest = request!(value);
    parse_aepx_typed(request)
}

pub(crate) fn parse_aepx_typed(request: osb_api::after_effects::AeParseAepxRequest) -> String {
    let options = request.options.unwrap_or_default();
    if let Some(text) = request.text {
        return ae_document_json(osb_ae::AeDocument::parse_aepx_text(&text), &options);
    }
    match request.path {
        Some(path) => {
            let mut options = options;
            if options.project_root.is_none() {
                options.project_root = std::path::Path::new(&path)
                    .parent()
                    .map(|parent| parent.to_string_lossy().into_owned());
            }
            let bytes = match osb_core::io::read(&path) {
                Ok(bytes) => bytes,
                Err(error) => return error_json(&error.to_string()),
            };
            ae_document_json(osb_ae::AeDocument::parse_aepx(&bytes), &options)
        }
        None => error_json("AfterEffects.parseAepx requires `path` or `text`"),
    }
}

pub(super) fn parse_live(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseLiveRequest = request!(value);
    parse_live_typed(request)
}

pub(crate) fn parse_live_typed(request: osb_api::after_effects::AeParseLiveRequest) -> String {
    osb_core::progress::report("parse", 0.0, Some(1.0));
    let options = request.options.unwrap_or_default();
    let project = match &request.enrichment {
        Some(enrichment) => osb_api::after_effects::AeProject::from_live_enriched(
            &request.snapshot,
            &options,
            enrichment,
        ),
        None => osb_api::after_effects::AeProject::from_live(&request.snapshot, &options),
    };
    osb_core::progress::report("parse", 1.0, Some(1.0));
    to_json(&project)
}

pub(super) fn bake_ae(
    project: osb_api::after_effects::AeProject,
    options: Option<osb_api::import_plan::AeStoryboardOptions>,
    generate: Option<&osb_api::GenerateOptions>,
) -> (
    osb_runtime::after_effects::AeProject,
    osb_api::import_plan::AeStoryboardOptions,
) {
    let mut options = options.unwrap_or_default();
    let mut project = project;
    if let Some(generate) = generate {
        if options.backend == osb_api::import_plan::ProcessingBackend::Auto {
            options.backend = generate.backend;
        }
        options.hardware_acceleration &= generate.hardware_acceleration;
        if options.max_cpu_cores.is_none() {
            options.max_cpu_cores = generate.max_cpu_cores;
        }
        if options.cpu_cores.is_empty() {
            options.cpu_cores = generate.cpu_cores.clone();
        }
        if options.max_gpu_vram_mb.is_none() {
            options.max_gpu_vram_mb = generate.max_gpu_vram_mb;
        }
        if options.gpu_index.is_none() {
            options.gpu_index = generate.gpu_index;
        }
        if options.gpu_adapter.is_none() {
            options.gpu_adapter = generate.gpu_adapter.clone();
        }
        if options.max_gpu_frames.is_none() {
            options.max_gpu_frames = generate.max_gpu_frames;
        }
        if options.max_memory_mb.is_none() {
            options.max_memory_mb = generate.max_memory_mb;
        }
        if options.cache_directories.is_empty() {
            options.cache_directories = generate.cache_directories.clone();
        }
        options.disk_cache |= generate.disk_cache;
        if options.adobe_disk_cache_directory.is_none() {
            options.adobe_disk_cache_directory = generate.adobe_disk_cache_directory.clone();
        }
        if options.adobe_disk_cache_directories.is_empty() {
            options.adobe_disk_cache_directories = generate.adobe_disk_cache_directories.clone();
        }
        options.adobe_disk_cache &= generate.adobe_disk_cache;
        if options.sprite_scale.is_none() {
            options.sprite_scale = generate.sprite_scale;
        }
        if options.animation_scale.is_none() {
            options.animation_scale = generate.animation_scale;
        }
        options.cache &= generate.cache;
        if options.projection == osb_api::import_plan::AeProjectionMode::Auto {
            options.projection = generate.projection;
        }
        options.projection_warp &= generate.projection_warp;
        options.projection_depth_fade &= generate.projection_depth_fade;
        if options.occlusion.is_none() {
            options.occlusion = generate.occlusion.clone();
        }
        let mut merge = |filter: &osb_api::GenerateFilter, include: bool| {
            if filter.names.is_empty() && filter.layers.is_empty() {
                return;
            }
            let target = options.bake_filter.get_or_insert_with(Default::default);
            let (layers, osb_layers) = if include {
                (&mut target.include_layers, &mut target.include_osb_layers)
            } else {
                (&mut target.exclude_layers, &mut target.exclude_osb_layers)
            };
            layers.extend(filter.names.iter().cloned());
            osb_layers.extend(filter.layers.iter().cloned());
        };
        if let Some(filter) = &generate.include {
            merge(filter, true);
        }
        if let Some(filter) = &generate.exclude {
            merge(filter, false);
        }
    }
    let expression_options = options.expression_options();
    if let Some(generate) = generate {
        let context =
            crate::apply::ApplyContext::new(&osb_api::CommandSampling::default(), generate);
        crate::apply::apply_ae_project(
            &mut project,
            &context,
            options.clip_to_layer,
            options.expression_enabled.then_some(&expression_options),
        );
    } else if options.expression_enabled {
        osb_runtime::after_effects::bake_ae_expressions(&mut project, &expression_options);
    }
    (project, options)
}

fn chunk_id(text: &str) -> Result<[u8; 4], String> {
    let bytes = text.as_bytes();
    if bytes.is_empty() || bytes.len() > 4 || !bytes.iter().all(|byte| byte.is_ascii_graphic()) {
        return Err(format!(
            "invalid chunk id `{text}` (expected 1 to 4 printable ASCII bytes)"
        ));
    }
    let mut id = [b' '; 4];
    for (target, source) in id.iter_mut().zip(bytes) {
        *target = *source;
    }
    Ok(id)
}

fn id_text(id: &[u8; 4]) -> String {
    let end = id
        .iter()
        .rposition(|byte| *byte != b' ' && *byte != 0)
        .map_or(0, |index| index + 1);
    String::from_utf8_lossy(&id[..end]).into_owned()
}

fn wire_chunk_to_osb(chunk: &AeDocumentChunk) -> Result<Chunk, String> {
    let id = chunk_id(&chunk.id)?;
    let body = if chunk.nested {
        if chunk.opaque || chunk.list_type.is_some() {
            return Err(format!("chunk `{}` is both nested and a list", chunk.id));
        }
        let children = chunk
            .children
            .iter()
            .map(wire_chunk_to_osb)
            .collect::<Result<Vec<_>, _>>()?;
        Body::Chunks(children)
    } else if let Some(list_type) = &chunk.list_type {
        let list_type = chunk_id(list_type)?;
        if chunk.opaque {
            Body::OpaqueList {
                list_type,
                data: chunk.data.clone(),
            }
        } else {
            if !chunk.data.is_empty() {
                return Err(format!(
                    "parsed list chunk `{}` cannot carry data bytes",
                    chunk.id
                ));
            }
            let children = chunk
                .children
                .iter()
                .map(wire_chunk_to_osb)
                .collect::<Result<Vec<_>, _>>()?;
            Body::List {
                list_type,
                children,
            }
        }
    } else {
        if !chunk.children.is_empty() {
            return Err(format!(
                "data chunk `{}` cannot carry child chunks",
                chunk.id
            ));
        }
        Body::Data(chunk.data.clone())
    };
    Ok(Chunk {
        id,
        body,
        pad: chunk.pad,
    })
}

fn wire_to_file(document: &WireDocument) -> Result<AepFile, String> {
    let chunks = document
        .chunks
        .iter()
        .map(wire_chunk_to_osb)
        .collect::<Result<Vec<_>, _>>()?;
    Ok(AepFile {
        chunks,
        trailer: document.trailer.clone(),
    })
}

/// Moves a chunk into its wire form, so the document's bytes are not copied
/// (a built project can hold millions of chunks).
fn chunk_into_wire(chunk: Chunk) -> AeDocumentChunk {
    let (data, list_type, children, opaque, nested) = match chunk.body {
        Body::Data(data) => (data, None, Vec::new(), false, false),
        Body::Chunks(children) => (
            Vec::new(),
            None,
            children.into_iter().map(chunk_into_wire).collect(),
            false,
            true,
        ),
        Body::List {
            list_type,
            children,
        } => (
            Vec::new(),
            Some(id_text(&list_type)),
            children.into_iter().map(chunk_into_wire).collect(),
            false,
            false,
        ),
        Body::OpaqueList { list_type, data } => {
            (data, Some(id_text(&list_type)), Vec::new(), true, false)
        }
    };
    AeDocumentChunk {
        id: id_text(&chunk.id),
        data,
        list_type,
        children,
        opaque,
        nested,
        pad: chunk.pad,
    }
}

pub(crate) fn file_into_wire(file: AepFile) -> WireDocument {
    WireDocument {
        chunks: file.chunks.into_iter().map(chunk_into_wire).collect(),
        trailer: file.trailer,
    }
}

fn report_to_wire(report: &osb_ae::AeReport) -> WireReport {
    WireReport {
        lossless: report.is_lossless(),
        total: report.total(),
        categories: report.categories().into_iter().collect(),
        losses: report
            .losses
            .iter()
            .map(|loss| AeReportLoss {
                category: loss.category.clone(),
                detail: loss.detail.clone(),
            })
            .collect(),
        limitations: report.limitations.clone(),
    }
}

fn infer_format(path: Option<&str>, bytes: &[u8]) -> AeDocumentFormat {
    if let Some(path) = path {
        let lower = path.to_ascii_lowercase();
        if lower.ends_with(".aepx") {
            return AeDocumentFormat::Aepx;
        }
        if lower.ends_with(".aep") {
            return AeDocumentFormat::Aep;
        }
    }
    if bytes.starts_with(b"RIFX") {
        AeDocumentFormat::Aep
    } else if osb_ae::is_aepx(bytes) {
        AeDocumentFormat::Aepx
    } else {
        AeDocumentFormat::Aep
    }
}

pub(crate) fn parse_document_typed(request: AeDocumentParseRequest) -> String {
    let (bytes, path) = if !request.bytes.is_empty() {
        (request.bytes, request.path)
    } else if let Some(path) = &request.path {
        match osb_core::io::read(path) {
            Ok(bytes) => (bytes, Some(path.clone())),
            Err(error) => return error_json(&error.to_string()),
        }
    } else {
        return error_json("AfterEffects.parseDocument requires `path` or `bytes`");
    };
    let format = request
        .format
        .unwrap_or_else(|| infer_format(path.as_deref(), &bytes));
    let document = match format {
        AeDocumentFormat::Aep => osb_ae::AeDocument::parse_aep(&bytes),
        AeDocumentFormat::Aepx => osb_ae::AeDocument::parse_aepx(&bytes),
    };
    match document {
        Ok(document) => to_json(&file_into_wire(document.into_file())),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn parse_document(value: &Value) -> String {
    let request: AeDocumentParseRequest = request!(value);
    parse_document_typed(request)
}

pub(crate) fn parse_document_request(request: &str) -> String {
    let request: AeDocumentParseRequest = match serde_json::from_str(request) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    parse_document_typed(request)
}

/// Write a built document straight to `path` as `.aep`, returning only the
/// path, size and loss report (`AfterEffects.buildAepFile`).
pub(super) fn write_document_file(document: osb_ae::AeDocument, path: String) -> String {
    osb_core::progress::report("write", 0.0, Some(1.0));
    if let Some(parent) = std::path::Path::new(&path).parent() {
        let parent = parent.to_string_lossy();
        if !parent.is_empty() {
            if let Err(error) = osb_core::io::create_dir_all(parent.as_ref() as &str) {
                return error_json(&error.to_string());
            }
        }
    }
    let written = if osb_core::io::filesystem() == osb_core::io::FilesystemContext::Memory
        && !osb_core::io::has_host()
    {
        // The memory filesystem holds whole files anyway: write in one go.
        document
            .write_aep_with_report()
            .and_then(|(bytes, report)| {
                osb_core::io::write(&path, &bytes)
                    .map(|_| (bytes.len() as u64, report))
                    .map_err(|error| osb_ae::AeError::IO(error.into()))
            })
    } else {
        // Stream into `<path>.partial` and rename it on success, so a huge
        // project is never held encoded in memory and a failed or
        // interrupted write never leaves a truncated `.aep` behind.
        let mut file = match super::aep_write::TempFile::create(
            super::aep_write::partial_path(&path),
            document.encoded_len().ok(),
        ) {
            Ok(file) => file,
            Err(error) => return error_json(&error),
        };
        let streamed = document.write_aep_to(&mut file);
        drop(document);
        match streamed {
            Ok(done) => file
                .commit(&path)
                .map(|()| done)
                .map_err(|error| osb_ae::AeError::IO(std::io::Error::other(error))),
            Err(error) => Err(error),
        }
    };
    let (byte_length, report) = match written {
        Ok(written) => written,
        Err(error) => return error_json(&error.to_string()),
    };
    osb_core::progress::report("write", 1.0, Some(1.0));
    to_json(&osb_api::after_effects::AeBuildAepFileResult {
        path,
        byte_length,
        report: report_to_wire(&report),
    })
}

fn write_document_result(bytes: Vec<u8>, report: osb_ae::AeReport, path: Option<String>) -> String {
    osb_core::progress::report("write", 0.0, Some(1.0));
    if let Some(path) = path {
        if let Err(error) = osb_core::io::write(&path, &bytes) {
            return error_json(&error.to_string());
        }
    }
    osb_core::progress::report("write", 1.0, Some(1.0));
    let result = AeWriteResult {
        bytes,
        report: report_to_wire(&report),
    };
    to_json(&result)
}

pub(super) fn build_aep(value: &Value) -> String {
    match super::aep_build::build_aep_request(value) {
        Ok(document) => to_json(&file_into_wire(document.into_file())),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn build_aep_request_str(request: &str) -> String {
    match super::aep_build::build_aep_request_str(request) {
        Ok(document) => to_json(&file_into_wire(document.into_file())),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn write_aep_typed(request: AeWriteDocumentRequest) -> String {
    let file = match wire_to_file(&request.document) {
        Ok(file) => file,
        Err(error) => return error_json(&error),
    };
    let document = osb_ae::AeDocument::from_file(file);
    osb_core::progress::report("encode", 0.0, Some(1.0));
    match document.write_aep_with_report() {
        Ok((bytes, report)) => {
            osb_core::progress::report("encode", 1.0, Some(1.0));
            write_document_result(bytes, report, request.path)
        }
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn write_aep(value: &Value) -> String {
    let request: AeWriteDocumentRequest = request!(value);
    write_aep_typed(request)
}

pub(crate) fn write_aep_request(request: &str) -> String {
    let request: AeWriteDocumentRequest = match serde_json::from_str(request) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    write_aep_typed(request)
}

pub(super) fn write_aepx(value: &Value) -> String {
    let request: AeWriteDocumentRequest = request!(value);
    write_aepx_typed(request)
}

pub(crate) fn write_aepx_request(request: &str) -> String {
    let request: AeWriteDocumentRequest = match serde_json::from_str(request) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    write_aepx_typed(request)
}

pub(crate) fn write_aepx_typed(request: AeWriteDocumentRequest) -> String {
    let file = match wire_to_file(&request.document) {
        Ok(file) => file,
        Err(error) => return error_json(&error),
    };
    let document = osb_ae::AeDocument::from_file(file);
    match document.write_aepx_with_report() {
        Ok((bytes, report)) => {
            if !report.is_lossless() && !request.allow_losses {
                return error_json(&report.to_string());
            }
            write_document_result(bytes, report, request.path)
        }
        Err(error) => error_json(&error.to_string()),
    }
}
