from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.media_api import MediaAPI
from ....models.encode_video_request import EncodeVideoRequest
from ....models.extract_audio_request import ExtractAudioRequest
from ....models.extract_frames_request import ExtractFramesRequest
from ....models.frame_result import FrameResult
from ....models.media_info import MediaInfo
from ....models.path_request import PathRequest
from ....models.storyboard_video_request import StoryboardVideoRequest
from ....client_support import Disposable
from ...options import EncodeVideoOptions, ExtractAudioOptions, ExtractFramesOptions, PathOptions, StoryboardVideoOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Media(Disposable, ABC):
    """The osb_client `Media` abstract base client."""

    def __init__(self, api: MediaAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api
        self._client_closed = False
        self._client_lease = None

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Media":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def encode_video(self, inputPattern: str, output: str, fps: float) -> MediaInfo:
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
    def encode_video(self, inputPattern: str, output: str, fps: float, codec: Optional[str]) -> MediaInfo:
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
    def encode_video(self, inputPattern: str, output: str, fps: float, codec: Optional[str], crf: Optional[int]) -> MediaInfo:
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
    def encode_video(self, inputPattern: str, output: str, fps: float, codec: Optional[str], crf: Optional[int], pixelFormat: Optional[str]) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Args:
            inputPattern: The input filename pattern (e.g. `frames/frame_%04d.png`).
            output: The output video path.
            fps: The frame rate.
            codec: The video codec (default `libx264`).
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).
            pixelFormat: The output pixel format (default `yuv420p`).

        Returns:
            The encoded video's metadata
        """
        ...

    @overload
    def encode_video(self, options: EncodeVideoOptions) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Args:
            options: An image-sequence encoding request (frames -> video).

        Returns:
            The encoded video's metadata
        """
        ...

    def encode_video(self, *args: object, **kwargs: object) -> MediaInfo:
        """Encode an image sequence into a video file and return its media metadata.

        Returns:
            The encoded video's metadata
        """
        options = args[0] if args and isinstance(args[0], EncodeVideoOptions) else EncodeVideoOptions(*args, **kwargs)
        return self._api.encode_video(EncodeVideoRequest(**to_kwargs(options)))

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int, audioPath: Optional[str]) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.
            audioPath: An optional audio track to mux.

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int, audioPath: Optional[str], crf: Optional[int]) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.
            audioPath: An optional audio track to mux.
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int, audioPath: Optional[str], crf: Optional[int], end: Optional[float]) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.
            audioPath: An optional audio track to mux.
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).
            end: The end time in seconds (defaults to the storyboard's duration).

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int, audioPath: Optional[str], crf: Optional[int], end: Optional[float], fps: Optional[float]) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.
            audioPath: An optional audio track to mux.
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).
            end: The end time in seconds (defaults to the storyboard's duration).
            fps: The frame rate (default `60`).

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int, audioPath: Optional[str], crf: Optional[int], end: Optional[float], fps: Optional[float], pixelFormat: Optional[str]) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.
            audioPath: An optional audio track to mux.
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).
            end: The end time in seconds (defaults to the storyboard's duration).
            fps: The frame rate (default `60`).
            pixelFormat: The output pixel format (default `yuv420p`).

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int, audioPath: Optional[str], crf: Optional[int], end: Optional[float], fps: Optional[float], pixelFormat: Optional[str], resolutionX: Optional[float]) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.
            audioPath: An optional audio track to mux.
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).
            end: The end time in seconds (defaults to the storyboard's duration).
            fps: The frame rate (default `60`).
            pixelFormat: The output pixel format (default `yuv420p`).
            resolutionX: The storyboard playfield width (default `640`).

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int, audioPath: Optional[str], crf: Optional[int], end: Optional[float], fps: Optional[float], pixelFormat: Optional[str], resolutionX: Optional[float], resolutionY: Optional[float]) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.
            audioPath: An optional audio track to mux.
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).
            end: The end time in seconds (defaults to the storyboard's duration).
            fps: The frame rate (default `60`).
            pixelFormat: The output pixel format (default `yuv420p`).
            resolutionX: The storyboard playfield width (default `640`).
            resolutionY: The storyboard playfield height (default `480`).

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, height: int, output: str, resourceDir: str, text: str, width: int, audioPath: Optional[str], crf: Optional[int], end: Optional[float], fps: Optional[float], pixelFormat: Optional[str], resolutionX: Optional[float], resolutionY: Optional[float], start: Optional[float]) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            height: The output height in pixels.
            output: The output video path.
            resourceDir: The directory textures are resolved against.
            text: The `.osb` storyboard text.
            width: The output width in pixels.
            audioPath: An optional audio track to mux.
            crf: The constant-rate-factor quality (`0`-`51`; lower is better).
            end: The end time in seconds (defaults to the storyboard's duration).
            fps: The frame rate (default `60`).
            pixelFormat: The output pixel format (default `yuv420p`).
            resolutionX: The storyboard playfield width (default `640`).
            resolutionY: The storyboard playfield height (default `480`).
            start: The start time in seconds.

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    def export_storyboard(self, options: StoryboardVideoOptions) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            options: A storyboard-to-video export request.

        Returns:
            The exported video's metadata
        """
        ...

    def export_storyboard(self, *args: object, **kwargs: object) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Returns:
            The exported video's metadata
        """
        options = args[0] if args and isinstance(args[0], StoryboardVideoOptions) else StoryboardVideoOptions(*args, **kwargs)
        return self._api.export_storyboard(StoryboardVideoRequest(**to_kwargs(options)))

    @overload
    def extract_audio(self, input: str, output: str) -> None:
        """Extract the audio track from a media file to the requested output path.

        Args:
            input: The input media path.
            output: The output audio path (its extension selects the format).

        Returns:
            The audio track was extracted to the requested output path
        """
        ...

    @overload
    def extract_audio(self, options: ExtractAudioOptions) -> None:
        """Extract the audio track from a media file to the requested output path.

        Args:
            options: An audio-extraction request (media -> audio file).

        Returns:
            The audio track was extracted to the requested output path
        """
        ...

    def extract_audio(self, *args: object, **kwargs: object) -> None:
        """Extract the audio track from a media file to the requested output path.

        Returns:
            The audio track was extracted to the requested output path
        """
        options = args[0] if args and isinstance(args[0], ExtractAudioOptions) else ExtractAudioOptions(*args, **kwargs)
        self._api.extract_audio(ExtractAudioRequest(**to_kwargs(options)))

    @overload
    def extract_frames(self, input: str, outputDir: str) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.

        Returns:
            The extracted frame count
        """
        ...

    @overload
    def extract_frames(self, input: str, outputDir: str, count: Optional[int]) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.
            count: The maximum number of frames to extract.

        Returns:
            The extracted frame count
        """
        ...

    @overload
    def extract_frames(self, input: str, outputDir: str, count: Optional[int], end: Optional[float]) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.
            count: The maximum number of frames to extract.
            end: The end time in seconds (exclusive).

        Returns:
            The extracted frame count
        """
        ...

    @overload
    def extract_frames(self, input: str, outputDir: str, count: Optional[int], end: Optional[float], fps: Optional[float]) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.
            count: The maximum number of frames to extract.
            end: The end time in seconds (exclusive).
            fps: The sampling rate (frames per second); defaults to the source rate.

        Returns:
            The extracted frame count
        """
        ...

    @overload
    def extract_frames(self, input: str, outputDir: str, count: Optional[int], end: Optional[float], fps: Optional[float], height: Optional[int]) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.
            count: The maximum number of frames to extract.
            end: The end time in seconds (exclusive).
            fps: The sampling rate (frames per second); defaults to the source rate.
            height: Scale frames to this height.

        Returns:
            The extracted frame count
        """
        ...

    @overload
    def extract_frames(self, input: str, outputDir: str, count: Optional[int], end: Optional[float], fps: Optional[float], height: Optional[int], pixelFormat: Optional[str]) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.
            count: The maximum number of frames to extract.
            end: The end time in seconds (exclusive).
            fps: The sampling rate (frames per second); defaults to the source rate.
            height: Scale frames to this height.
            pixelFormat: The output pixel format (default `png` for frames).

        Returns:
            The extracted frame count
        """
        ...

    @overload
    def extract_frames(self, input: str, outputDir: str, count: Optional[int], end: Optional[float], fps: Optional[float], height: Optional[int], pixelFormat: Optional[str], start: Optional[float]) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.
            count: The maximum number of frames to extract.
            end: The end time in seconds (exclusive).
            fps: The sampling rate (frames per second); defaults to the source rate.
            height: Scale frames to this height.
            pixelFormat: The output pixel format (default `png` for frames).
            start: The start time in seconds.

        Returns:
            The extracted frame count
        """
        ...

    @overload
    def extract_frames(self, input: str, outputDir: str, count: Optional[int], end: Optional[float], fps: Optional[float], height: Optional[int], pixelFormat: Optional[str], start: Optional[float], width: Optional[int]) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            input: The input media path.
            outputDir: The directory to write frames into.
            count: The maximum number of frames to extract.
            end: The end time in seconds (exclusive).
            fps: The sampling rate (frames per second); defaults to the source rate.
            height: Scale frames to this height.
            pixelFormat: The output pixel format (default `png` for frames).
            start: The start time in seconds.
            width: Scale frames to this width.

        Returns:
            The extracted frame count
        """
        ...

    @overload
    def extract_frames(self, options: ExtractFramesOptions) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Args:
            options: A frame-extraction request (video -> image sequence).

        Returns:
            The extracted frame count
        """
        ...

    def extract_frames(self, *args: object, **kwargs: object) -> FrameResult:
        """Extract image frames from a video file and return the frame count.

        Returns:
            The extracted frame count
        """
        options = args[0] if args and isinstance(args[0], ExtractFramesOptions) else ExtractFramesOptions(*args, **kwargs)
        return self._api.extract_frames(ExtractFramesRequest(**to_kwargs(options)))

    @overload
    def info(self, path: str) -> MediaInfo:
        """Read a media file's container, stream and duration metadata.

        Args:
            path: The input file path.

        Returns:
            The media metadata
        """
        ...

    @overload
    def info(self, options: PathOptions) -> MediaInfo:
        """Read a media file's container, stream and duration metadata.

        Args:
            options: A request carrying a single file path.

        Returns:
            The media metadata
        """
        ...

    def info(self, *args: object, **kwargs: object) -> MediaInfo:
        """Read a media file's container, stream and duration metadata.

        Returns:
            The media metadata
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.info(PathRequest(**to_kwargs(options)))
