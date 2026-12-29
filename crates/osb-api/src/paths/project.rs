#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseOsu",
    tag = "Parsing",
    operation_id = "Parsing.parseOsu",
    description = "Parse .osu beatmap text into the typed beatmap model.",
    request_body = TextRequest,
    responses((status = 200, description = "The parsed beatmap", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn parse_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseOsb",
    tag = "Parsing",
    operation_id = "Parsing.parseOsb",
    description = "Parse .osb storyboard text into a sprite-count summary.",
    request_body = TextRequest,
    responses((status = 200, description = "The storyboard summary", body = ParseOsbResult))
)]
#[allow(dead_code)]
pub(crate) fn parse_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseStoryboard",
    tag = "Parsing",
    operation_id = "Parsing.parseStoryboard",
    description = "Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.",
    request_body = ParseStoryboardRequest,
    responses((status = 200, description = "The parsed storyboard", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn parse_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.pack",
    tag = "Project",
    operation_id = "Project.pack",
    description = "Pack files into a gzipped project archive.",
    request_body = crate::project::ProjectPackRequest,
    responses((status = 200, description = "The archive", body = crate::project::ProjectArchive))
)]
#[allow(dead_code)]
pub(crate) fn project_pack() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.unpack",
    tag = "Project",
    operation_id = "Project.unpack",
    description = "Unpack a project archive's files (unsafe paths are rejected).",
    request_body = crate::project::ProjectBytesRequest,
    responses((status = 200, description = "The files", body = crate::project::ProjectArchiveEntries))
)]
#[allow(dead_code)]
pub(crate) fn project_unpack() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.list",
    tag = "Project",
    operation_id = "Project.list",
    description = "List a project archive's entries without extracting them.",
    request_body = crate::project::ProjectBytesRequest,
    responses((status = 200, description = "The entries", body = crate::project::ProjectArchiveListing))
)]
#[allow(dead_code)]
pub(crate) fn project_list() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.packFolder",
    tag = "Project",
    operation_id = "Project.packFolder",
    description = "Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.",
    request_body = crate::project::ProjectPackFolderRequest,
    responses((status = 200, description = "The archive", body = crate::project::ProjectArchive))
)]
#[allow(dead_code)]
pub(crate) fn project_pack_folder() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.unpackFolder",
    tag = "Project",
    operation_id = "Project.unpackFolder",
    description = "Extract a project archive (bytes or file) into a folder and return its manifest.",
    request_body = crate::project::ProjectUnpackFolderRequest,
    responses((status = 200, description = "The manifest", body = crate::project::ProjectManifest))
)]
#[allow(dead_code)]
pub(crate) fn project_unpack_folder() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.open",
    tag = "Project",
    operation_id = "Project.open",
    description = "Open a project folder: its manifest, asset files and whether its database exists.",
    request_body = crate::project::ProjectFolderRequest,
    responses((status = 200, description = "The project", body = crate::project::ProjectInfo))
)]
#[allow(dead_code)]
pub(crate) fn project_open() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.clearData",
    tag = "Project",
    operation_id = "Project.clearData",
    description = "Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.",
    request_body = crate::project::ProjectClearDataRequest,
    responses((status = 200, description = "What was removed", body = crate::project::ProjectClearDataResult))
)]
#[allow(dead_code)]
pub(crate) fn project_clear_data() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.parseManifest",
    tag = "Project",
    operation_id = "Project.parseManifest",
    description = "Parse project manifest YAML; unknown fields are kept verbatim.",
    request_body = TextRequest,
    responses((status = 200, description = "The manifest", body = crate::project::ProjectManifest))
)]
#[allow(dead_code)]
pub(crate) fn project_parse_manifest() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.writeManifest",
    tag = "Project",
    operation_id = "Project.writeManifest",
    description = "Write a project manifest as YAML.",
    request_body = crate::project::ProjectManifestRequest,
    responses((status = 200, description = "The YAML", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn project_write_manifest() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.setExtension",
    tag = "Project",
    operation_id = "Project.setExtension",
    description = "Set (or with `null` remove) an adapter's data in a manifest's `extensions`.",
    request_body = crate::project::ProjectSetExtensionRequest,
    responses((status = 200, description = "The manifest", body = crate::project::ProjectManifest))
)]
#[allow(dead_code)]
pub(crate) fn project_set_extension() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.snapshotAe",
    tag = "Project",
    operation_id = "Project.snapshotAe",
    description = "Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).",
    request_body = crate::project::ProjectFolderRequest,
    responses((status = 200, description = "The rows", body = crate::after_effects::AeLiveSnapshot))
)]
#[allow(dead_code)]
pub(crate) fn project_snapshot_ae() {}

#[utoipa::path(
    post,
    path = "/bridge/Scriptgen.storybrew",
    tag = "Scriptgen",
    operation_id = "Scriptgen.storybrew",
    description = "Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.",
    request_body = crate::scriptgen::ScriptgenStorybrewRequest,
    responses((status = 200, description = "The files", body = crate::scriptgen::GeneratedFiles))
)]
#[allow(dead_code)]
pub(crate) fn scriptgen_storybrew() {}

#[utoipa::path(
    post,
    path = "/bridge/Scriptgen.aebrew",
    tag = "Scriptgen",
    operation_id = "Scriptgen.aebrew",
    description = "Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.",
    request_body = crate::scriptgen::ScriptgenAeBrewRequest,
    responses((status = 200, description = "The files", body = crate::scriptgen::GeneratedFiles))
)]
#[allow(dead_code)]
pub(crate) fn scriptgen_aebrew() {}

#[utoipa::path(
    post,
    path = "/bridge/Scriptgen.sdk",
    tag = "Scriptgen",
    operation_id = "Scriptgen.sdk",
    description = "Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.",
    request_body = crate::scriptgen::ScriptgenSdkRequest,
    responses((status = 200, description = "The file", body = crate::scriptgen::GeneratedFile))
)]
#[allow(dead_code)]
pub(crate) fn scriptgen_sdk() {}

#[utoipa::path(
    post,
    path = "/bridge/Adapter.list",
    tag = "Adapter",
    operation_id = "Adapter.list",
    description = "List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.",
    responses((status = 200, description = "The adapters", body = crate::project::AdapterList))
)]
#[allow(dead_code)]
pub(crate) fn adapter_list() {}

#[utoipa::path(
    post,
    path = "/bridge/Adapter.get",
    tag = "Adapter",
    operation_id = "Adapter.get",
    description = "Get an adapter by id.",
    request_body = crate::project::AdapterIdRequest,
    responses((status = 200, description = "The adapter", body = crate::project::AdapterDescriptor))
)]
#[allow(dead_code)]
pub(crate) fn adapter_get() {}

#[utoipa::path(
    post,
    path = "/bridge/Adapter.register",
    tag = "Adapter",
    operation_id = "Adapter.register",
    description = "Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.",
    request_body = crate::project::AdapterRegisterRequest,
    responses((status = 200, description = "The registered adapter", body = crate::project::AdapterDescriptor))
)]
#[allow(dead_code)]
pub(crate) fn adapter_register() {}

#[utoipa::path(
    post,
    path = "/bridge/Adapter.unregister",
    tag = "Adapter",
    operation_id = "Adapter.unregister",
    description = "Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.",
    request_body = crate::project::AdapterIdRequest,
    responses((status = 200, description = "Whether an adapter was removed", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn adapter_unregister() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.keyframes",
    tag = "Helpers",
    operation_id = "Helpers.keyframes",
    description = "Dispatch a keyframe channel helper such as flatten, scale or align by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn storyboarding3d_helper() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.call",
    tag = "Helpers",
    operation_id = "Helpers.call",
    description = "Dispatch a shared motion-graphics helper by name with a raw input object.",
    request_body = HelperRequest,
    responses((status = 200, description = "The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn helper() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.commands",
    tag = "Helpers",
    operation_id = "Helpers.commands",
    description = "Dispatch a storyboard command helper such as select, shift or merge by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The transformed command list", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_helper() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseObj",
    tag = "Parsing",
    operation_id = "Parsing.parseObj",
    description = "Parse Wavefront OBJ text into a 3D mesh node.",
    request_body = ParseObjRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_obj() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseStl",
    tag = "Parsing",
    operation_id = "Parsing.parseStl",
    description = "Parse binary or text STL mesh data into a 3D mesh node.",
    request_body = ParseBytesRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_stl() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseGltf",
    tag = "Parsing",
    operation_id = "Parsing.parseGltf",
    description = "Parse a glTF binary or text mesh into a 3D mesh node.",
    request_body = ParseBytesRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_gltf() {}
