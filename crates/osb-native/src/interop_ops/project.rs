//! `Project`, `Assets` and `Adapter` operations: archives, manifests, asset copies and the adapter registry.

use serde_json::Value;

use super::parse_request;
use crate::{error_json, to_json};

pub(super) fn adapter_get(value: &Value) -> String {
    let request: osb_api::project::AdapterIdRequest = request!(value);
    match osb_project::adapter::get(&request.id) {
        Some(adapter) => to_json(&adapter),
        None => error_json(&format!("no adapter `{}`", request.id)),
    }
}

pub(super) fn adapter_register(value: &Value) -> String {
    let request: osb_api::project::AdapterRegisterRequest = request!(value);
    project_json(osb_project::adapter::register(request.adapter))
}

pub(super) fn adapter_unregister(value: &Value) -> String {
    let request: osb_api::project::AdapterIdRequest = request!(value);
    project_json(
        osb_project::adapter::unregister(&request.id).map(|value| osb_api::BoolResult { value }),
    )
}

pub(super) fn assets_manifest(value: &Value) -> String {
    let request: osb_api::assets::AssetManifestRequest = request!(value);
    to_json(&osb_api::assets::AssetManifest {
        entries: osb_runtime::assets::manifest::manifest(
            &request.assets,
            request.sb_prefix.as_deref(),
        ),
    })
}

pub(super) fn assets_copy_plan(value: &Value) -> String {
    let request: osb_api::assets::AssetCopyPlanRequest = request!(value);
    to_json(&osb_api::assets::AssetCopyPlan {
        entries: osb_runtime::assets::manifest::copy_plan(
            &request.entries,
            &request.project_root,
            &request.mapset_root,
        ),
    })
}

pub(super) fn assets_copy(value: &Value) -> String {
    let request: osb_api::assets::AssetCopyRequest = request!(value);
    match osb_runtime::assets::manifest::copy(&request.entries) {
        Ok(copied) => to_json(&osb_api::IntResult {
            value: copied as i64,
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn project_json<T: serde::Serialize>(result: osb_project::ProjectResult<T>) -> String {
    match result {
        Ok(value) => to_json(&value),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn project_pack(value: &Value) -> String {
    use osb_api::project::ProjectPackRequest;
    let request: ProjectPackRequest = request!(value);
    project_pack_typed(request)
}

pub(crate) fn project_pack_typed(request: osb_api::project::ProjectPackRequest) -> String {
    use osb_api::project::ProjectArchive;
    project_json(
        osb_project::container::pack(&request.entries, request.level)
            .map(|bytes| ProjectArchive { bytes, path: None }),
    )
}

pub(super) fn project_unpack(value: &Value) -> String {
    let request: osb_api::project::ProjectBytesRequest = request!(value);
    project_unpack_typed(request)
}

pub(crate) fn project_unpack_typed(request: osb_api::project::ProjectBytesRequest) -> String {
    use osb_api::project::ProjectArchiveEntries;
    project_json(
        osb_project::container::unpack(&request.bytes)
            .map(|entries| ProjectArchiveEntries { entries }),
    )
}

pub(super) fn project_list(value: &Value) -> String {
    let request: osb_api::project::ProjectBytesRequest = request!(value);
    project_list_typed(request)
}

pub(crate) fn project_list_typed(request: osb_api::project::ProjectBytesRequest) -> String {
    use osb_api::project::ProjectArchiveListing;
    project_json(
        osb_project::container::list(&request.bytes)
            .map(|entries| ProjectArchiveListing { entries }),
    )
}

pub(super) fn project_pack_folder(value: &Value) -> String {
    let request: osb_api::project::ProjectPackFolderRequest = request!(value);
    project_pack_folder_typed(request)
}

pub(crate) fn project_pack_folder_typed(
    request: osb_api::project::ProjectPackFolderRequest,
) -> String {
    use osb_api::project::ProjectArchive;
    let mut extra = request.extra_entries;
    for file in request.extra_files {
        match osb_core::io::read(&file.source) {
            Ok(bytes) => extra.push(osb_project::container::ArchiveEntry {
                path: file.path,
                bytes,
            }),
            Err(error) => return project_json::<ProjectArchive>(Err(error.into())),
        }
    }
    let packed = osb_project::package::pack(
        std::path::Path::new(&request.root),
        request.manifest_file.as_deref(),
        request.level,
        extra,
    );
    project_json(packed.and_then(|bytes| match request.output {
        Some(output) => {
            if let Some(parent) = output_parent(&output) {
                osb_core::io::create_dir_all(parent)?;
            }
            osb_core::io::write(&output, &bytes)?;
            Ok(ProjectArchive {
                bytes: Vec::new(),
                path: Some(output),
            })
        }
        None => Ok(ProjectArchive { bytes, path: None }),
    }))
}

/// The parent directory of an output path using either separator, so Windows
/// paths keep working when the bridge runs in the WASM build.
fn output_parent(output: &str) -> Option<&str> {
    let index = output.rfind(['/', '\\'])?;
    let parent = &output[..index];
    if parent.is_empty() || (parent.len() == 2 && parent.ends_with(':')) {
        None
    } else {
        Some(parent)
    }
}

pub(super) fn project_unpack_folder(value: &Value) -> String {
    let request: osb_api::project::ProjectUnpackFolderRequest = request!(value);
    project_unpack_folder_typed(request)
}

pub(crate) fn project_unpack_folder_typed(
    request: osb_api::project::ProjectUnpackFolderRequest,
) -> String {
    let bytes = match &request.path {
        Some(path) => match osb_core::io::read(path) {
            Ok(bytes) => bytes,
            Err(error) => return error_json(&error.to_string()),
        },
        None => request.bytes,
    };
    project_json(osb_project::package::unpack(
        &bytes,
        std::path::Path::new(&request.target),
        request.manifest_file.as_deref(),
    ))
}

pub(super) fn project_open(value: &Value) -> String {
    let request: osb_api::project::ProjectFolderRequest = request!(value);
    project_json(osb_project::package::open(
        std::path::Path::new(&request.root),
        request.manifest_file.as_deref(),
    ))
}

pub(super) fn project_clear_data(value: &Value) -> String {
    let request: osb_api::project::ProjectClearDataRequest = request!(value);
    let root = std::path::Path::new(&request.root);
    let manifest = match osb_project::package::read_manifest(root, request.manifest_file.as_deref())
    {
        Ok(manifest) => manifest,
        Err(error) => return error_json(&error.to_string()),
    };
    let path = root.join(&manifest.db_file);
    // Fold a write-ahead log in first, so its rows are cleared too.
    osb_project::database::checkpoint(&path);
    let options = osb_sqlite::OpenOptions {
        readonly: false,
        create: false,
    };
    let handle = match osb_sqlite::open(Some(&path.to_string_lossy()), options) {
        Ok(handle) => handle,
        Err(error) => return error_json(&error),
    };
    let cleared = osb_sqlite::clear_tables(handle, &request.keep);
    let closed = osb_sqlite::close(handle);
    match (cleared, closed) {
        (Ok(cleared), Ok(())) => to_json(&osb_api::project::ProjectClearDataResult {
            tables: cleared.tables,
            rows: cleared.rows,
        }),
        (Err(error), _) | (_, Err(error)) => error_json(&error),
    }
}

pub(super) fn project_parse_manifest(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Project.parseManifest requires `text`");
    };
    project_json(osb_project::manifest::ProjectManifest::parse(text))
}

pub(super) fn project_write_manifest(value: &Value) -> String {
    let request: osb_api::project::ProjectManifestRequest = request!(value);
    project_json(
        request
            .manifest
            .to_yaml()
            .map(|value| osb_api::StringResult { value }),
    )
}

pub(super) fn project_set_extension(value: &Value) -> String {
    let request: osb_api::project::ProjectSetExtensionRequest = request!(value);
    let mut manifest = request.manifest;
    manifest.set_extension(&request.adapter_id, request.value);
    to_json(&manifest)
}

pub(super) fn project_snapshot_ae(value: &Value) -> String {
    let request: osb_api::project::ProjectFolderRequest = request!(value);
    let root = std::path::Path::new(&request.root);
    project_json(
        osb_project::package::read_manifest(root, request.manifest_file.as_deref()).and_then(
            |manifest| osb_project::database::read_ae_snapshot(&root.join(&manifest.db_file)),
        ),
    )
}
