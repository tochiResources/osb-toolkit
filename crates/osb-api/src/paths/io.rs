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
    request_body = ImportOsbRequest,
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
    description = "Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.",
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
    description = "Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.",
    request_body = StoryboardVideoRequest,
    responses((status = 200, description = "The exported video's metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.exportStoryboardGIF",
    tag = "Media",
    operation_id = "Media.exportStoryboardGIF",
    description = "Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.",
    request_body = StoryboardVideoRequest,
    responses((status = 200, description = "The exported GIF's metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard_gif() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.exportStoryboardFrames",
    tag = "Media",
    operation_id = "Media.exportStoryboardFrames",
    description = "Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.",
    request_body = StoryboardVideoRequest,
    responses((status = 200, description = "The exported frame count, directory and filename pattern", body = FrameResult))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard_frames() {}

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
    path = "/bridge/Media.gpuAdapters",
    tag = "Media",
    operation_id = "Media.gpuAdapters",
    description = "List the GPU adapters visible to the toolkit's compute compositor (including software adapters), for the `gpuIndex` and `gpuAdapter` processing options of media and generator operations. Auto mode only selects hardware adapters; a software adapter is used only when explicitly selected by index or name. Returns an empty list where GPU compute is unavailable.",
    responses((status = 200, description = "The visible GPU adapters", body = MediaGpuAdaptersResult))
)]
#[allow(dead_code)]
pub(crate) fn media_gpu_adapters() {}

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

#[utoipa::path(
    post,
    path = "/bridge/IO.readBuffer",
    tag = "IO",
    operation_id = "IO.readBuffer",
    description = "Read a file into an owned byte buffer.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's bytes as a buffer", body = IoBuffer))
)]
#[allow(dead_code)]
pub(crate) fn io_read_buffer() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeBuffer",
    tag = "IO",
    operation_id = "IO.writeBuffer",
    description = "Write a byte buffer to a file and return the written buffer's write result.",
    request_body = IoWriteBufferRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_buffer() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.appendBuffer",
    tag = "IO",
    operation_id = "IO.appendBuffer",
    description = "Append a byte buffer to a file, creating it when missing.",
    request_body = IoWriteBufferRequest,
    responses((status = 200, description = "The buffer was appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_append_buffer() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readBlob",
    tag = "IO",
    operation_id = "IO.readBlob",
    description = "Read a file as a binary payload with a media type inferred from its extension.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's bytes and media type", body = IoBlob))
)]
#[allow(dead_code)]
pub(crate) fn io_read_blob() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeBlob",
    tag = "IO",
    operation_id = "IO.writeBlob",
    description = "Write a binary payload to a file and return the written bytes' write result.",
    request_body = IoWriteBlobRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_blob() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.appendBlob",
    tag = "IO",
    operation_id = "IO.appendBlob",
    description = "Append a binary payload to a file, creating it when missing.",
    request_body = IoWriteBlobRequest,
    responses((status = 200, description = "The blob was appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_append_blob() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.openReadStream",
    tag = "IO",
    operation_id = "IO.openReadStream",
    description = "Open a chunked read stream over a file and return its session handle.",
    request_body = PathRequest,
    responses((status = 200, description = "The opened stream session handle", body = IoStreamHandle))
)]
#[allow(dead_code)]
pub(crate) fn io_open_read_stream() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readStreamChunk",
    tag = "IO",
    operation_id = "IO.readStreamChunk",
    description = "Read the next chunk from an open read stream.",
    request_body = IoReadStreamChunkRequest,
    responses((status = 200, description = "The next chunk and whether the stream ended", body = IoStreamChunk))
)]
#[allow(dead_code)]
pub(crate) fn io_read_stream_chunk() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.closeReadStream",
    tag = "IO",
    operation_id = "IO.closeReadStream",
    description = "Close and release an open read stream session.",
    request_body = IoStreamIdRequest,
    responses((status = 200, description = "The read stream was closed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_close_read_stream() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.openWriteStream",
    tag = "IO",
    operation_id = "IO.openWriteStream",
    description = "Open a chunked write stream targeting a file and return its session handle.",
    request_body = PathRequest,
    responses((status = 200, description = "The opened stream session handle", body = IoStreamHandle))
)]
#[allow(dead_code)]
pub(crate) fn io_open_write_stream() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeStreamChunk",
    tag = "IO",
    operation_id = "IO.writeStreamChunk",
    description = "Append a chunk of bytes to an open write stream.",
    request_body = IoWriteStreamChunkRequest,
    responses((status = 200, description = "The chunk was appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_stream_chunk() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.closeWriteStream",
    tag = "IO",
    operation_id = "IO.closeWriteStream",
    description = "Close an open write stream, persisting its bytes and returning the write result.",
    request_body = IoStreamIdRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_close_write_stream() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.cancelStream",
    tag = "IO",
    operation_id = "IO.cancelStream",
    description = "Close and discard any open stream session without persisting a write stream's bytes.",
    request_body = IoStreamIdRequest,
    responses((status = 200, description = "The stream session was discarded", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_cancel_stream() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.tempDir",
    tag = "IO",
    operation_id = "IO.tempDir",
    description = "Return the temporary directory used by the active filesystem context.",
    responses((status = 200, description = "The temporary directory path", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_temp_dir() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.tempPath",
    tag = "IO",
    operation_id = "IO.tempPath",
    description = "Return a unique path inside the temporary directory (not created).",
    request_body = IoTempPathRequest,
    responses((status = 200, description = "The unique temporary path", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_temp_path() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.createTempDir",
    tag = "IO",
    operation_id = "IO.createTempDir",
    description = "Create and return a unique temporary directory inside the temporary directory.",
    request_body = IoCreateTempDirRequest,
    responses((status = 200, description = "The created temporary directory path", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_create_temp_dir() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.environmentSync",
    tag = "IO",
    operation_id = "IO.environmentSync",
    description = "Detect the host environment the filesystem bridge is running in. Synchronous variant of `IO.environment`.",
    responses((status = 200, description = "The detected host environment name", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_environment_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.installGlobalHostSync",
    tag = "IO",
    operation_id = "IO.installGlobalHostSync",
    description = "Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment. Synchronous variant of `IO.installGlobalHost`.",
    responses((status = 200, description = "The detected host environment name", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_install_global_host_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readSync",
    tag = "IO",
    operation_id = "IO.readSync",
    description = "Read a file into a byte array. Synchronous variant of `IO.read`.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's bytes", body = IoReadResult))
)]
#[allow(dead_code)]
pub(crate) fn io_read_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readStringSync",
    tag = "IO",
    operation_id = "IO.readStringSync",
    description = "Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's UTF-8 text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_read_string_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeSync",
    tag = "IO",
    operation_id = "IO.writeSync",
    description = "Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.",
    request_body = IoWriteRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeStringSync",
    tag = "IO",
    operation_id = "IO.writeStringSync",
    description = "Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.",
    request_body = IoWriteTextRequest,
    responses((status = 200, description = "The written text, resolved file path and persisted flag", body = IoWriteTextResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_string_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.existsSync",
    tag = "IO",
    operation_id = "IO.existsSync",
    description = "Whether a path exists. Synchronous variant of `IO.exists`.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path exists", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_exists_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.isFileSync",
    tag = "IO",
    operation_id = "IO.isFileSync",
    description = "Whether a path is a regular file. Synchronous variant of `IO.isFile`.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path is a file", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_is_file_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.isDirSync",
    tag = "IO",
    operation_id = "IO.isDirSync",
    description = "Whether a path is a directory. Synchronous variant of `IO.isDir`.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path is a directory", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_is_dir_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.fileSizeSync",
    tag = "IO",
    operation_id = "IO.fileSizeSync",
    description = "Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.",
    request_body = PathRequest,
    responses((status = 200, description = "The file size in bytes", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn io_file_size_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.listSync",
    tag = "IO",
    operation_id = "IO.listSync",
    description = "List a directory's entry names, sorted. Synchronous variant of `IO.list`.",
    request_body = PathRequest,
    responses((status = 200, description = "The sorted directory entry names", body = IoListResult))
)]
#[allow(dead_code)]
pub(crate) fn io_list_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.createDirAllSync",
    tag = "IO",
    operation_id = "IO.createDirAllSync",
    description = "Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.",
    request_body = PathRequest,
    responses((status = 200, description = "The directory was created", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_create_dir_all_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.copySync",
    tag = "IO",
    operation_id = "IO.copySync",
    description = "Copy a file from one path to another. Synchronous variant of `IO.copy`.",
    request_body = IoTransferRequest,
    responses((status = 200, description = "The file was copied", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_copy_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.renameSync",
    tag = "IO",
    operation_id = "IO.renameSync",
    description = "Rename or move a file from one path to another. Synchronous variant of `IO.rename`.",
    request_body = IoTransferRequest,
    responses((status = 200, description = "The file was renamed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_rename_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.removeFileSync",
    tag = "IO",
    operation_id = "IO.removeFileSync",
    description = "Remove a file. Synchronous variant of `IO.removeFile`.",
    request_body = PathRequest,
    responses((status = 200, description = "The file was removed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_remove_file_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.removeDirAllSync",
    tag = "IO",
    operation_id = "IO.removeDirAllSync",
    description = "Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.",
    request_body = PathRequest,
    responses((status = 200, description = "The directory was removed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_remove_dir_all_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.statSync",
    tag = "IO",
    operation_id = "IO.statSync",
    description = "Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.",
    request_body = PathRequest,
    responses((status = 200, description = "The path stat", body = IoStat))
)]
#[allow(dead_code)]
pub(crate) fn io_stat_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.modifiedTimeSync",
    tag = "IO",
    operation_id = "IO.modifiedTimeSync",
    description = "Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.",
    request_body = PathRequest,
    responses((status = 200, description = "The modification time in milliseconds since the Unix epoch", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn io_modified_time_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.setModifiedTimeSync",
    tag = "IO",
    operation_id = "IO.setModifiedTimeSync",
    description = "Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.",
    request_body = IoSetModifiedRequest,
    responses((status = 200, description = "The modification time was set", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_set_modified_time_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.touchSync",
    tag = "IO",
    operation_id = "IO.touchSync",
    description = "Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.",
    request_body = PathRequest,
    responses((status = 200, description = "The file was touched", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_touch_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.listEntriesSync",
    tag = "IO",
    operation_id = "IO.listEntriesSync",
    description = "List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.",
    request_body = IoListEntriesRequest,
    responses((status = 200, description = "The directory entries with their stats", body = IoListEntriesResult))
)]
#[allow(dead_code)]
pub(crate) fn io_list_entries_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.appendSync",
    tag = "IO",
    operation_id = "IO.appendSync",
    description = "Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.",
    request_body = IoWriteRequest,
    responses((status = 200, description = "The bytes were appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_append_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.appendStringSync",
    tag = "IO",
    operation_id = "IO.appendStringSync",
    description = "Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.",
    request_body = IoWriteTextRequest,
    responses((status = 200, description = "The text was appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_append_string_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.removeDirSync",
    tag = "IO",
    operation_id = "IO.removeDirSync",
    description = "Remove an empty directory. Synchronous variant of `IO.removeDir`.",
    request_body = PathRequest,
    responses((status = 200, description = "The directory was removed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_remove_dir_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.absoluteSync",
    tag = "IO",
    operation_id = "IO.absoluteSync",
    description = "Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.",
    request_body = PathRequest,
    responses((status = 200, description = "The absolute path", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_absolute_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readBufferSync",
    tag = "IO",
    operation_id = "IO.readBufferSync",
    description = "Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's bytes as a buffer", body = IoBuffer))
)]
#[allow(dead_code)]
pub(crate) fn io_read_buffer_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeBufferSync",
    tag = "IO",
    operation_id = "IO.writeBufferSync",
    description = "Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.",
    request_body = IoWriteBufferRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_buffer_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.appendBufferSync",
    tag = "IO",
    operation_id = "IO.appendBufferSync",
    description = "Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.",
    request_body = IoWriteBufferRequest,
    responses((status = 200, description = "The buffer was appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_append_buffer_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readBlobSync",
    tag = "IO",
    operation_id = "IO.readBlobSync",
    description = "Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's bytes and media type", body = IoBlob))
)]
#[allow(dead_code)]
pub(crate) fn io_read_blob_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeBlobSync",
    tag = "IO",
    operation_id = "IO.writeBlobSync",
    description = "Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.",
    request_body = IoWriteBlobRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_blob_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.appendBlobSync",
    tag = "IO",
    operation_id = "IO.appendBlobSync",
    description = "Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.",
    request_body = IoWriteBlobRequest,
    responses((status = 200, description = "The blob was appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_append_blob_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.openReadStreamSync",
    tag = "IO",
    operation_id = "IO.openReadStreamSync",
    description = "Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.",
    request_body = PathRequest,
    responses((status = 200, description = "The opened stream session handle", body = IoStreamHandle))
)]
#[allow(dead_code)]
pub(crate) fn io_open_read_stream_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readStreamChunkSync",
    tag = "IO",
    operation_id = "IO.readStreamChunkSync",
    description = "Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.",
    request_body = IoReadStreamChunkRequest,
    responses((status = 200, description = "The next chunk and whether the stream ended", body = IoStreamChunk))
)]
#[allow(dead_code)]
pub(crate) fn io_read_stream_chunk_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.closeReadStreamSync",
    tag = "IO",
    operation_id = "IO.closeReadStreamSync",
    description = "Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.",
    request_body = IoStreamIdRequest,
    responses((status = 200, description = "The read stream was closed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_close_read_stream_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.openWriteStreamSync",
    tag = "IO",
    operation_id = "IO.openWriteStreamSync",
    description = "Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.",
    request_body = PathRequest,
    responses((status = 200, description = "The opened stream session handle", body = IoStreamHandle))
)]
#[allow(dead_code)]
pub(crate) fn io_open_write_stream_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeStreamChunkSync",
    tag = "IO",
    operation_id = "IO.writeStreamChunkSync",
    description = "Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.",
    request_body = IoWriteStreamChunkRequest,
    responses((status = 200, description = "The chunk was appended", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_stream_chunk_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.closeWriteStreamSync",
    tag = "IO",
    operation_id = "IO.closeWriteStreamSync",
    description = "Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.",
    request_body = IoStreamIdRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_close_write_stream_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.cancelStreamSync",
    tag = "IO",
    operation_id = "IO.cancelStreamSync",
    description = "Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.",
    request_body = IoStreamIdRequest,
    responses((status = 200, description = "The stream session was discarded", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_cancel_stream_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.tempDirSync",
    tag = "IO",
    operation_id = "IO.tempDirSync",
    description = "Return the temporary directory used by the active filesystem context. Synchronous variant of `IO.tempDir`.",
    responses((status = 200, description = "The temporary directory path", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_temp_dir_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.tempPathSync",
    tag = "IO",
    operation_id = "IO.tempPathSync",
    description = "Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.",
    request_body = IoTempPathRequest,
    responses((status = 200, description = "The unique temporary path", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_temp_path_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.createTempDirSync",
    tag = "IO",
    operation_id = "IO.createTempDirSync",
    description = "Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.",
    request_body = IoCreateTempDirRequest,
    responses((status = 200, description = "The created temporary directory path", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_create_temp_dir_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.pickFile",
    tag = "IO",
    operation_id = "IO.pickFile",
    description = "Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen file paths (at most one)", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_pick_file() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.pickFiles",
    tag = "IO",
    operation_id = "IO.pickFiles",
    description = "Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen file paths", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_pick_files() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.pickFolder",
    tag = "IO",
    operation_id = "IO.pickFolder",
    description = "Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen folder paths (at most one)", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_pick_folder() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.pickFolders",
    tag = "IO",
    operation_id = "IO.pickFolders",
    description = "Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen folder paths", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_pick_folders() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.pickFileSync",
    tag = "IO",
    operation_id = "IO.pickFileSync",
    description = "Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen file paths (at most one)", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_pick_file_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.pickFilesSync",
    tag = "IO",
    operation_id = "IO.pickFilesSync",
    description = "Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen file paths", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_pick_files_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.pickFolderSync",
    tag = "IO",
    operation_id = "IO.pickFolderSync",
    description = "Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen folder paths (at most one)", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_pick_folder_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.pickFoldersSync",
    tag = "IO",
    operation_id = "IO.pickFoldersSync",
    description = "Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen folder paths", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_pick_folders_sync() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.saveFile",
    tag = "IO",
    operation_id = "IO.saveFile",
    description = "Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen save file path (at most one)", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_save_file() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.saveFileSync",
    tag = "IO",
    operation_id = "IO.saveFileSync",
    description = "Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.",
    request_body = IoPickerRequest,
    responses((status = 200, description = "The chosen save file path (at most one)", body = IoPickResult))
)]
#[allow(dead_code)]
pub(crate) fn io_save_file_sync() {}
