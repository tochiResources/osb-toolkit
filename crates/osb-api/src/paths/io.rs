#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/IO.importOsu",
    tag = "IO",
    operation_id = "IO.importOsu",
    description = "Read a .osu beatmap file and parse it into the typed beatmap model.",
    request_body = PathRequest,
    responses((status = 200, description = "The parsed beatmap", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn io_import_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.importOsb",
    tag = "IO",
    operation_id = "IO.importOsb",
    description = "Read a .osb storyboard file and parse it into the typed storyboard model.",
    request_body = PathRequest,
    responses((status = 200, description = "The parsed storyboard", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn io_import_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Assets.manifest",
    tag = "Assets",
    operation_id = "Assets.manifest",
    description = "Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.",
    request_body = crate::assets::AssetManifestRequest,
    responses((status = 200, description = "The manifest", body = crate::assets::AssetManifest))
)]
#[allow(dead_code)]
pub(crate) fn assets_manifest() {}

#[utoipa::path(
    post,
    path = "/bridge/Assets.copyPlan",
    tag = "Assets",
    operation_id = "Assets.copyPlan",
    description = "Resolve a manifest into absolute copies from the project root to the mapset root.",
    request_body = crate::assets::AssetCopyPlanRequest,
    responses((status = 200, description = "The copies", body = crate::assets::AssetCopyPlan))
)]
#[allow(dead_code)]
pub(crate) fn assets_copy_plan() {}

#[utoipa::path(
    post,
    path = "/bridge/Assets.copy",
    tag = "Assets",
    operation_id = "Assets.copy",
    description = "Run a copy plan, creating target folders. Returns the number of files copied.",
    request_body = crate::assets::AssetCopyRequest,
    responses((status = 200, description = "The number of files copied", body = IntResult))
)]
#[allow(dead_code)]
pub(crate) fn assets_copy() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exportOsu",
    tag = "IO",
    operation_id = "IO.exportOsu",
    description = "Serialize a beatmap model back to .osu text.",
    request_body = ExportOsuRequest,
    responses((status = 200, description = "The serialized .osu text", body = ExportOsuResult))
)]
#[allow(dead_code)]
pub(crate) fn export_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.importOsz",
    tag = "IO",
    operation_id = "IO.importOsz",
    description = "Extract an .osz archive into a directory and return its manifest.",
    request_body = OszImportRequest,
    responses((status = 200, description = "The extracted archive manifest", body = OszManifest))
)]
#[allow(dead_code)]
pub(crate) fn import_osz() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exportOsz",
    tag = "IO",
    operation_id = "IO.exportOsz",
    description = "Pack the listed files into an .osz archive and return its manifest.",
    request_body = OszExportRequest,
    responses((status = 200, description = "The written archive manifest", body = OszManifest))
)]
#[allow(dead_code)]
pub(crate) fn export_osz() {}

#[utoipa::path(
    post,
    path = "/bridge/Audio.fft",
    tag = "Audio",
    operation_id = "Audio.fft",
    description = "Sample FFT magnitudes from a WAV file at a time with the requested bin count.",
    request_body = FftRequest,
    responses((status = 200, description = "The FFT magnitudes", body = FftResult))
)]
#[allow(dead_code)]
pub(crate) fn fft() {}

#[utoipa::path(
    post,
    path = "/bridge/Audio.getFft",
    tag = "Audio",
    operation_id = "Audio.getFft",
    description = "Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.",
    request_body = GetFftRequest,
    responses((status = 200, description = "The FFT magnitudes", body = FftResult))
)]
#[allow(dead_code)]
pub(crate) fn get_fft() {}

#[utoipa::path(
    post,
    path = "/runtime/Audio.getFftFrequency",
    tag = "Audio",
    operation_id = "Audio.getFftFrequency",
    description = "Return the dominant or custom FFT frequency in hertz.",
    request_body = FftFrequencyRequest,
    responses((status = 200, description = "The FFT frequency in hertz", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn audio_get_fft_frequency() {}

#[utoipa::path(
    post,
    path = "/bridge/Audio.audioDuration",
    tag = "Audio",
    operation_id = "Audio.audioDuration",
    description = "Return the duration of the runtime's loaded audio in milliseconds.",
    responses((status = 200, description = "The loaded audio duration", body = AudioDurationResult))
)]
#[allow(dead_code)]
pub(crate) fn audio_duration() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exportOsb",
    tag = "IO",
    operation_id = "IO.exportOsb",
    description = "Re-export .osb storyboard text using the requested writer settings.",
    request_body = ExportOsbRequest,
    responses((status = 200, description = "The exported `.osb` text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn export_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exportStoryboard",
    tag = "IO",
    operation_id = "IO.exportStoryboard",
    description = "Export a storyboard model to .osb text using the requested writer settings.",
    request_body = ExportStoryboardRequest,
    responses((status = 200, description = "The exported `.osb` text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard_model() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.injectOsuEvents",
    tag = "IO",
    operation_id = "IO.injectOsuEvents",
    description = "Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.",
    request_body = InjectOsuEventsRequest,
    responses((status = 200, description = "The `.osu` text with the storyboard events", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn inject_osu_events() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.info",
    tag = "Media",
    operation_id = "Media.info",
    description = "Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).",
    request_body = MediaInfoRequest,
    responses((status = 200, description = "The media metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn media_info() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.extractFrames",
    tag = "Media",
    operation_id = "Media.extractFrames",
    description = "Extract image frames from a video file and return the frame count.",
    request_body = ExtractFramesRequest,
    responses((status = 200, description = "The extracted frame count", body = FrameResult))
)]
#[allow(dead_code)]
pub(crate) fn extract_frames() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.encodeVideo",
    tag = "Media",
    operation_id = "Media.encodeVideo",
    description = "Encode an image sequence into a video file and return its media metadata.",
    request_body = EncodeVideoRequest,
    responses((status = 200, description = "The encoded video's metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn encode_video() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.extractAudio",
    tag = "Media",
    operation_id = "Media.extractAudio",
    description = "Extract the audio track from a media file to the requested output path.",
    request_body = ExtractAudioRequest,
    responses((status = 200, description = "The audio track was extracted to the requested output path", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn extract_audio() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.exportStoryboardVideo",
    tag = "Media",
    operation_id = "Media.exportStoryboardVideo",
    description = "Render storyboard text into a video file and return its media metadata. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).",
    request_body = StoryboardVideoRequest,
    responses((status = 200, description = "The exported video's metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.tools",
    tag = "Media",
    operation_id = "Media.tools",
    description = "Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).",
    responses((status = 200, description = "The executables set for the process", body = MediaTools))
)]
#[allow(dead_code)]
pub(crate) fn media_tools() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.findTools",
    tag = "Media",
    operation_id = "Media.findTools",
    description = "Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.",
    responses((status = 200, description = "The executables found", body = ResolvedMediaTools))
)]
#[allow(dead_code)]
pub(crate) fn media_find_tools() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.setTools",
    tag = "Media",
    operation_id = "Media.setTools",
    description = "Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.",
    request_body = MediaSetToolsRequest,
    responses((status = 200, description = "The executables now set", body = MediaTools))
)]
#[allow(dead_code)]
pub(crate) fn media_set_tools() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.resetTools",
    tag = "Media",
    operation_id = "Media.resetTools",
    description = "Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.",
    responses((status = 200, description = "The executables now set (none)", body = MediaTools))
)]
#[allow(dead_code)]
pub(crate) fn media_reset_tools() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.environment",
    tag = "IO",
    operation_id = "IO.environment",
    description = "Detect the host environment the filesystem bridge is running in.",
    responses((status = 200, description = "The detected host environment name", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_environment() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.installGlobalHost",
    tag = "IO",
    operation_id = "IO.installGlobalHost",
    description = "Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.",
    responses((status = 200, description = "The detected host environment name", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_install_global_host() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.read",
    tag = "IO",
    operation_id = "IO.read",
    description = "Read a file into a byte array.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's bytes", body = IoReadResult))
)]
#[allow(dead_code)]
pub(crate) fn io_read() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readString",
    tag = "IO",
    operation_id = "IO.readString",
    description = "Read a file into a UTF-8 string.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's UTF-8 text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_read_string() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.write",
    tag = "IO",
    operation_id = "IO.write",
    description = "Write bytes to a file and return whether the content was written, the written content and resolved path.",
    request_body = IoWriteRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeString",
    tag = "IO",
    operation_id = "IO.writeString",
    description = "Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.",
    request_body = IoWriteTextRequest,
    responses((status = 200, description = "The written text, resolved file path and persisted flag", body = IoWriteTextResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_string() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exists",
    tag = "IO",
    operation_id = "IO.exists",
    description = "Whether a path exists.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path exists", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_exists() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.isFile",
    tag = "IO",
    operation_id = "IO.isFile",
    description = "Whether a path is a regular file.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path is a file", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_is_file() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.isDir",
    tag = "IO",
    operation_id = "IO.isDir",
    description = "Whether a path is a directory.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path is a directory", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_is_dir() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.fileSize",
    tag = "IO",
    operation_id = "IO.fileSize",
    description = "Return the size of a file in bytes.",
    request_body = PathRequest,
    responses((status = 200, description = "The file size in bytes", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn io_file_size() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.list",
    tag = "IO",
    operation_id = "IO.list",
    description = "List a directory's entry names, sorted.",
    request_body = PathRequest,
    responses((status = 200, description = "The sorted directory entry names", body = IoListResult))
)]
#[allow(dead_code)]
pub(crate) fn io_list() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.createDirAll",
    tag = "IO",
    operation_id = "IO.createDirAll",
    description = "Create a directory and any missing parents.",
    request_body = PathRequest,
    responses((status = 200, description = "The directory was created", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_create_dir_all() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.copy",
    tag = "IO",
    operation_id = "IO.copy",
    description = "Copy a file from one path to another.",
    request_body = IoTransferRequest,
    responses((status = 200, description = "The file was copied", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_copy() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.rename",
    tag = "IO",
    operation_id = "IO.rename",
    description = "Rename or move a file from one path to another.",
    request_body = IoTransferRequest,
    responses((status = 200, description = "The file was renamed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_rename() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.removeFile",
    tag = "IO",
    operation_id = "IO.removeFile",
    description = "Remove a file.",
    request_body = PathRequest,
    responses((status = 200, description = "The file was removed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_remove_file() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.removeDirAll",
    tag = "IO",
    operation_id = "IO.removeDirAll",
    description = "Remove a directory and everything inside it.",
    request_body = PathRequest,
    responses((status = 200, description = "The directory was removed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_remove_dir_all() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.stat",
    tag = "IO",
    operation_id = "IO.stat",
    description = "Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.",
    request_body = PathRequest,
    responses((status = 200, description = "The path stat", body = IoStat))
)]
#[allow(dead_code)]
pub(crate) fn io_stat() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.modifiedTime",
    tag = "IO",
    operation_id = "IO.modifiedTime",
    description = "Return when a file or directory was last modified, in milliseconds since the Unix epoch.",
    request_body = PathRequest,
    responses((status = 200, description = "The modification time in milliseconds since the Unix epoch", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn io_modified_time() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.setModifiedTime",
    tag = "IO",
    operation_id = "IO.setModifiedTime",
    description = "Set when a file was last modified, in milliseconds since the Unix epoch (default: now).",
    request_body = IoSetModifiedRequest,
    responses((status = 200, description = "The modification time was set", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_set_modified_time() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.touch",
    tag = "IO",
    operation_id = "IO.touch",
    description = "Create a file when it is missing, then set its modification time to now.",
    request_body = PathRequest,
    responses((status = 200, description = "The file was touched", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_touch() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.listEntries",
    tag = "IO",
    operation_id = "IO.listEntries",
    description = "List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.",
    request_body = IoListEntriesRequest,
    responses((status = 200, description = "The directory entries with their stats", body = IoListEntriesResult))
)]
#[allow(dead_code)]
pub(crate) fn io_list_entries() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.append",
    tag = "IO",
    operation_id = "IO.append",
    description = "Append bytes to a file, creating it when missing.",
    request_body = IoWriteRequest,
    responses((status = 200, description = "The bytes were appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_append() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.appendString",
    tag = "IO",
    operation_id = "IO.appendString",
    description = "Append UTF-8 text to a file, creating it when missing.",
    request_body = IoWriteTextRequest,
    responses((status = 200, description = "The text was appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_append_string() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.removeDir",
    tag = "IO",
    operation_id = "IO.removeDir",
    description = "Remove an empty directory.",
    request_body = PathRequest,
    responses((status = 200, description = "The directory was removed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_remove_dir() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.absolute",
    tag = "IO",
    operation_id = "IO.absolute",
    description = "Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.",
    request_body = PathRequest,
    responses((status = 200, description = "The absolute path", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_absolute() {}
