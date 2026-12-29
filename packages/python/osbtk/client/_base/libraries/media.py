from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.media.media_api import MediaAPI
from osbtk.models.media.audio_codec import AudioCodec
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.api.media.encode_video_request import EncodeVideoRequest
from osbtk.models.media.export_segment import ExportSegment
from osbtk.models.api.media.extract_audio_request import ExtractAudioRequest
from osbtk.models.api.media.extract_frames_request import ExtractFramesRequest
from osbtk.models.media.frame_image_format import FrameImageFormat
from osbtk.models.api.media.frame_result import FrameResult
from osbtk.models.media.gameplay_options import GameplayOptions
from osbtk.models.api.media.media_gpu_adapters_result import MediaGpuAdaptersResult
from osbtk.models.media.media_info import MediaInfo
from osbtk.models.api.media.media_info_request import MediaInfoRequest
from osbtk.models.api.media.media_set_tools_request import MediaSetToolsRequest
from osbtk.models.media.media_tools import MediaTools
from osbtk.models.media.pixel_format import PixelFormat
from osbtk.models.interop.processing_backend import ProcessingBackend
from osbtk.models.media.replay_mode import ReplayMode
from osbtk.models.media.resolved_media_tools import ResolvedMediaTools
from osbtk.models.api.media.storyboard_video_request import StoryboardVideoRequest
from osbtk.models.media.video_codec import VideoCodec
from osbtk.models.media.video_preset import VideoPreset
from osbtk.client.options import EncodeVideoOptions, ExtractAudioOptions, ExtractFramesOptions, MediaInfoOptions, MediaSetToolsOptions, StoryboardVideoOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Media(ABC):
    """The stateless osb_client `Media` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Media` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> MediaAPI:
        """Returns the generated `Media` API bound to the stateless native bridge."""
        return MediaAPI(cls._configuration())

    @overload
    @classmethod
    def encode_video(cls, inputPattern: str, output: str, fps: float) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Args:
            inputPattern: The input filename pattern (e.g. `frames/frame_%04d.png`).
            output: The output video path.
            fps: The frame rate.

        Returns:
            The encoded video's metadata
        """
        ...

    @overload
    @classmethod
    def encode_video(cls, inputPattern: str, output: str, fps: float, codec: Optional[VideoCodec]) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Args:
            inputPattern: The input filename pattern (e.g. `frames/frame_%04d.png`).
            output: The output video path.
            fps: The frame rate.
            codec: The video codec (default `libx264`).

        Returns:
            The encoded video's metadata
        """
        ...

    @overload
    @classmethod
    def encode_video(cls, inputPattern: str, output: str, fps: float, codec: Optional[VideoCodec], crf: Optional[int]) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Args:
            inputPattern: The input filename pattern (e.g. `frames/frame_%04d.png`).
            output: The output video path.
            fps: The frame rate.
            codec: The video codec (default `libx264`).
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).

        Returns:
            The encoded video's metadata
        """
        ...

    @overload
    @classmethod
    def encode_video(cls, inputPattern: str, output: str, fps: float, codec: Optional[VideoCodec], crf: Optional[int], *, ffmpegPath: Optional[str] = None, ffprobePath: Optional[str] = None, pixelFormat: Optional[PixelFormat] = None) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Args:
            inputPattern: The input filename pattern (e.g. `frames/frame_%04d.png`).
            output: The output video path.
            fps: The frame rate.
            codec: The video codec (default `libx264`).
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).

        Returns:
            The encoded video's metadata
        """
        ...

    @overload
    @classmethod
    def encode_video(cls, options: EncodeVideoOptions) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Args:
            options: An image-sequence encoding request (frames -> video).

        Returns:
            The encoded video's metadata
        """
        ...

    @classmethod
    def encode_video(cls, *args: object, **kwargs: object) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Returns:
            The encoded video's metadata
        """
        options = args[0] if args and isinstance(args[0], EncodeVideoOptions) else EncodeVideoOptions(*args, **kwargs)
        return MediaAPI(cls._configuration()).encode_video(EncodeVideoRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def export_storyboard_frames(cls, text: str, resourceDir: str, output: str, width: int, height: int) -> FrameResult:
        """Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

        Args:
            text: The `.osb` storyboard text.
            resourceDir: The directory textures are resolved against.
            output: The output path: the video/GIF file, or the output directory for exported frames.
            width: The output width in pixels.
            height: The output height in pixels.

        Returns:
            The exported frame count, directory and filename pattern
        """
        ...

    @overload
    @classmethod
    def export_storyboard_frames(cls, text: str, resourceDir: str, output: str, width: int, height: int, *, audioBitrate: Optional[int] = None, audioCodec: Optional[AudioCodec] = None, audioPath: Optional[str] = None, backend: Optional[ProcessingBackend] = None, beatmap: Optional[Beatmap] = None, codec: Optional[VideoCodec] = None, cpuCores: Optional[List[int]] = None, crf: Optional[int] = None, embedMetadata: Optional[bool] = None, embedThumbnail: Optional[bool] = None, end: Optional[float] = None, ffmpegPath: Optional[str] = None, ffprobePath: Optional[str] = None, format: Optional[FrameImageFormat] = None, fps: Optional[float] = None, gameplay: Optional[GameplayOptions] = None, gameplayOpacity: Optional[float] = None, gpuAdapter: Optional[str] = None, gpuIndex: Optional[int] = None, hardwareAcceleration: Optional[bool] = None, hitobjects: Optional[bool] = None, hitsounds: Optional[bool] = None, jpegQuality: Optional[int] = None, mapsetPath: Optional[str] = None, maxCpuCores: Optional[int] = None, maxGpuFrames: Optional[int] = None, maxGpuVramMb: Optional[int] = None, maxMemoryMb: Optional[int] = None, mods: Optional[List[str]] = None, outputDir: Optional[str] = None, pixelFormat: Optional[PixelFormat] = None, preset: Optional[VideoPreset] = None, replayMode: Optional[ReplayMode] = None, replayPath: Optional[str] = None, resolutionX: Optional[float] = None, resolutionY: Optional[float] = None, segments: Optional[List[ExportSegment]] = None, skinHitsounds: Optional[bool] = None, skinPath: Optional[str] = None, start: Optional[float] = None, storyboardDim: Optional[float] = None, storyboardOpacity: Optional[float] = None, thumbnailPath: Optional[str] = None, thumbnailTime: Optional[float] = None, time: Optional[float] = None, times: Optional[List[float]] = None, videoBitrate: Optional[int] = None) -> FrameResult:
        """Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

        Args:
            text: The `.osb` storyboard text.
            resourceDir: The directory textures are resolved against.
            output: The output path: the video/GIF file, or the output directory for exported frames.
            width: The output width in pixels.
            height: The output height in pixels.

        Returns:
            The exported frame count, directory and filename pattern
        """
        ...

    @overload
    @classmethod
    def export_storyboard_frames(cls, options: StoryboardVideoOptions) -> FrameResult:
        """Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

        Args:
            options: A storyboard-to-video export request.

        Returns:
            The exported frame count, directory and filename pattern
        """
        ...

    @classmethod
    def export_storyboard_frames(cls, *args: object, **kwargs: object) -> FrameResult:
        """Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

        Returns:
            The exported frame count, directory and filename pattern
        """
        options = args[0] if args and isinstance(args[0], StoryboardVideoOptions) else StoryboardVideoOptions(*args, **kwargs)
        return MediaAPI(cls._configuration()).export_storyboard_frames(StoryboardVideoRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def export_storyboard_gif(cls, text: str, resourceDir: str, output: str, width: int, height: int) -> MediaInfo:
        """Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

        Args:
            text: The `.osb` storyboard text.
            resourceDir: The directory textures are resolved against.
            output: The output path: the video/GIF file, or the output directory for exported frames.
            width: The output width in pixels.
            height: The output height in pixels.

        Returns:
            The exported GIF's metadata
        """
        ...

    @overload
    @classmethod
    def export_storyboard_gif(cls, text: str, resourceDir: str, output: str, width: int, height: int, *, audioBitrate: Optional[int] = None, audioCodec: Optional[AudioCodec] = None, audioPath: Optional[str] = None, backend: Optional[ProcessingBackend] = None, beatmap: Optional[Beatmap] = None, codec: Optional[VideoCodec] = None, cpuCores: Optional[List[int]] = None, crf: Optional[int] = None, embedMetadata: Optional[bool] = None, embedThumbnail: Optional[bool] = None, end: Optional[float] = None, ffmpegPath: Optional[str] = None, ffprobePath: Optional[str] = None, format: Optional[FrameImageFormat] = None, fps: Optional[float] = None, gameplay: Optional[GameplayOptions] = None, gameplayOpacity: Optional[float] = None, gpuAdapter: Optional[str] = None, gpuIndex: Optional[int] = None, hardwareAcceleration: Optional[bool] = None, hitobjects: Optional[bool] = None, hitsounds: Optional[bool] = None, jpegQuality: Optional[int] = None, mapsetPath: Optional[str] = None, maxCpuCores: Optional[int] = None, maxGpuFrames: Optional[int] = None, maxGpuVramMb: Optional[int] = None, maxMemoryMb: Optional[int] = None, mods: Optional[List[str]] = None, outputDir: Optional[str] = None, pixelFormat: Optional[PixelFormat] = None, preset: Optional[VideoPreset] = None, replayMode: Optional[ReplayMode] = None, replayPath: Optional[str] = None, resolutionX: Optional[float] = None, resolutionY: Optional[float] = None, segments: Optional[List[ExportSegment]] = None, skinHitsounds: Optional[bool] = None, skinPath: Optional[str] = None, start: Optional[float] = None, storyboardDim: Optional[float] = None, storyboardOpacity: Optional[float] = None, thumbnailPath: Optional[str] = None, thumbnailTime: Optional[float] = None, time: Optional[float] = None, times: Optional[List[float]] = None, videoBitrate: Optional[int] = None) -> MediaInfo:
        """Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

        Args:
            text: The `.osb` storyboard text.
            resourceDir: The directory textures are resolved against.
            output: The output path: the video/GIF file, or the output directory for exported frames.
            width: The output width in pixels.
            height: The output height in pixels.

        Returns:
            The exported GIF's metadata
        """
        ...

    @overload
    @classmethod
    def export_storyboard_gif(cls, options: StoryboardVideoOptions) -> MediaInfo:
        """Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

        Args:
            options: A storyboard-to-video export request.

        Returns:
            The exported GIF's metadata
        """
        ...

    @classmethod
    def export_storyboard_gif(cls, *args: object, **kwargs: object) -> MediaInfo:
        """Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

        Returns:
            The exported GIF's metadata
        """
        options = args[0] if args and isinstance(args[0], StoryboardVideoOptions) else StoryboardVideoOptions(*args, **kwargs)
        return MediaAPI(cls._configuration()).export_storyboard_gif(StoryboardVideoRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def export_storyboard_video(cls, text: str, resourceDir: str, output: str, width: int, height: int) -> MediaInfo:
        """Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.

        Args:
            text: The `.osb` storyboard text.
            resourceDir: The directory textures are resolved against.
            output: The output path: the video/GIF file, or the output directory for exported frames.
            width: The output width in pixels.
            height: The output height in pixels.

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    @classmethod
    def export_storyboard_video(cls, text: str, resourceDir: str, output: str, width: int, height: int, *, audioBitrate: Optional[int] = None, audioCodec: Optional[AudioCodec] = None, audioPath: Optional[str] = None, backend: Optional[ProcessingBackend] = None, beatmap: Optional[Beatmap] = None, codec: Optional[VideoCodec] = None, cpuCores: Optional[List[int]] = None, crf: Optional[int] = None, embedMetadata: Optional[bool] = None, embedThumbnail: Optional[bool] = None, end: Optional[float] = None, ffmpegPath: Optional[str] = None, ffprobePath: Optional[str] = None, format: Optional[FrameImageFormat] = None, fps: Optional[float] = None, gameplay: Optional[GameplayOptions] = None, gameplayOpacity: Optional[float] = None, gpuAdapter: Optional[str] = None, gpuIndex: Optional[int] = None, hardwareAcceleration: Optional[bool] = None, hitobjects: Optional[bool] = None, hitsounds: Optional[bool] = None, jpegQuality: Optional[int] = None, mapsetPath: Optional[str] = None, maxCpuCores: Optional[int] = None, maxGpuFrames: Optional[int] = None, maxGpuVramMb: Optional[int] = None, maxMemoryMb: Optional[int] = None, mods: Optional[List[str]] = None, outputDir: Optional[str] = None, pixelFormat: Optional[PixelFormat] = None, preset: Optional[VideoPreset] = None, replayMode: Optional[ReplayMode] = None, replayPath: Optional[str] = None, resolutionX: Optional[float] = None, resolutionY: Optional[float] = None, segments: Optional[List[ExportSegment]] = None, skinHitsounds: Optional[bool] = None, skinPath: Optional[str] = None, start: Optional[float] = None, storyboardDim: Optional[float] = None, storyboardOpacity: Optional[float] = None, thumbnailPath: Optional[str] = None, thumbnailTime: Optional[float] = None, time: Optional[float] = None, times: Optional[List[float]] = None, videoBitrate: Optional[int] = None) -> MediaInfo:
        """Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.

        Args:
            text: The `.osb` storyboard text.
            resourceDir: The directory textures are resolved against.
            output: The output path: the video/GIF file, or the output directory for exported frames.
            width: The output width in pixels.
            height: The output height in pixels.

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    @classmethod
    def export_storyboard_video(cls, options: StoryboardVideoOptions) -> MediaInfo:
        """Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.

        Args:
            options: A storyboard-to-video export request.

        Returns:
            The exported video's metadata
        """
        ...

    @classmethod
    def export_storyboard_video(cls, *args: object, **kwargs: object) -> MediaInfo:
        """Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.

        Returns:
            The exported video's metadata
        """
        options = args[0] if args and isinstance(args[0], StoryboardVideoOptions) else StoryboardVideoOptions(*args, **kwargs)
        return MediaAPI(cls._configuration()).export_storyboard_video(StoryboardVideoRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def extract_audio(cls, input: str, output: str) -> None:
        """Extract the audio track from a media file to the requested output path.

        Args:
            input: The input media path.
            output: The output audio path (its extension selects the format).

        Returns:
            The audio track was extracted to the requested output path
        """
        ...

    @overload
    @classmethod
    def extract_audio(cls, input: str, output: str, *, ffmpegPath: Optional[str] = None) -> None:
        """Extract the audio track from a media file to the requested output path.

        Args:
            input: The input media path.
            output: The output audio path (its extension selects the format).

        Returns:
            The audio track was extracted to the requested output path
        """
        ...

    @overload
    @classmethod
    def extract_audio(cls, options: ExtractAudioOptions) -> None:
        """Extract the audio track from a media file to the requested output path.

        Args:
            options: An audio-extraction request (media -> audio file).

        Returns:
            The audio track was extracted to the requested output path
        """
        ...

    @classmethod
    def extract_audio(cls, *args: object, **kwargs: object) -> None:
        """Extract the audio track from a media file to the requested output path.

        Returns:
            The audio track was extracted to the requested output path
        """
        options = args[0] if args and isinstance(args[0], ExtractAudioOptions) else ExtractAudioOptions(*args, **kwargs)
        MediaAPI(cls._configuration()).extract_audio(ExtractAudioRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def extract_frames(cls, input: str, outputDir: str) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.

        Returns:
            The extracted frame count
        """
        ...

    @overload
    @classmethod
    def extract_frames(cls, input: str, outputDir: str, *, count: Optional[int] = None, end: Optional[float] = None, ffmpegPath: Optional[str] = None, fps: Optional[float] = None, height: Optional[int] = None, pixelFormat: Optional[PixelFormat] = None, start: Optional[float] = None, width: Optional[int] = None) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.

        Returns:
            The extracted frame count
        """
        ...

    @overload
    @classmethod
    def extract_frames(cls, options: ExtractFramesOptions) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            options: A frame-extraction request (video -> image sequence).

        Returns:
            The extracted frame count
        """
        ...

    @classmethod
    def extract_frames(cls, *args: object, **kwargs: object) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Returns:
            The extracted frame count
        """
        options = args[0] if args and isinstance(args[0], ExtractFramesOptions) else ExtractFramesOptions(*args, **kwargs)
        return MediaAPI(cls._configuration()).extract_frames(ExtractFramesRequest(**to_kwargs(options)))

    @classmethod
    def find_tools(cls) -> ResolvedMediaTools:
        """Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.

        Returns:
            The executables found
        """
        return MediaAPI(cls._configuration()).find_tools()

    @classmethod
    def gpu_adapters(cls) -> MediaGpuAdaptersResult:
        """List the GPU adapters visible to the toolkit's compute compositor (including software adapters), for the `gpuIndex` and `gpuAdapter` processing options of media and generator operations. Auto mode only selects hardware adapters; a software adapter is used only when explicitly selected by index or name. Returns an empty list where GPU compute is unavailable.

        Returns:
            The visible GPU adapters
        """
        return MediaAPI(cls._configuration()).gpu_adapters()

    @overload
    @classmethod
    def info(cls, path: str) -> MediaInfo:
        """Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.

        Args:
            path: The media file to read.

        Returns:
            The media metadata
        """
        ...

    @overload
    @classmethod
    def info(cls, path: str, *, ffprobePath: Optional[str] = None) -> MediaInfo:
        """Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.

        Args:
            path: The media file to read.

        Returns:
            The media metadata
        """
        ...

    @overload
    @classmethod
    def info(cls, options: MediaInfoOptions) -> MediaInfo:
        """Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.

        Args:
            options: A media probe request (`Media.info`).

        Returns:
            The media metadata
        """
        ...

    @classmethod
    def info(cls, *args: object, **kwargs: object) -> MediaInfo:
        """Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.

        Returns:
            The media metadata
        """
        options = args[0] if args and isinstance(args[0], MediaInfoOptions) else MediaInfoOptions(*args, **kwargs)
        return MediaAPI(cls._configuration()).info(MediaInfoRequest(**to_kwargs(options)))

    @classmethod
    def reset_tools(cls) -> MediaTools:
        """Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.

        Returns:
            The executables now set (none)
        """
        return MediaAPI(cls._configuration()).reset_tools()

    @overload
    @classmethod
    def set_tools(cls) -> MediaTools:
        """Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.

        Returns:
            The executables now set
        """
        ...

    @overload
    @classmethod
    def set_tools(cls, ffmpeg: Optional[str]) -> MediaTools:
        """Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.

        Args:
            ffmpeg: The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.

        Returns:
            The executables now set
        """
        ...

    @overload
    @classmethod
    def set_tools(cls, ffmpeg: Optional[str], *, ffprobe: Optional[str] = None) -> MediaTools:
        """Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.

        Args:
            ffmpeg: The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.

        Returns:
            The executables now set
        """
        ...

    @overload
    @classmethod
    def set_tools(cls, options: MediaSetToolsOptions) -> MediaTools:
        """Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.

        Args:
            options: A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).

        Returns:
            The executables now set
        """
        ...

    @classmethod
    def set_tools(cls, *args: object, **kwargs: object) -> MediaTools:
        """Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.

        Returns:
            The executables now set
        """
        options = args[0] if args and isinstance(args[0], MediaSetToolsOptions) else MediaSetToolsOptions(*args, **kwargs)
        return MediaAPI(cls._configuration()).set_tools(MediaSetToolsRequest(**to_kwargs(options)))

    @classmethod
    def tools(cls) -> MediaTools:
        """Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).

        Returns:
            The executables set for the process
        """
        return MediaAPI(cls._configuration()).tools()
