from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.media.media_api import MediaAPI
from osbtk.models.api.media.encode_video_request import EncodeVideoRequest
from osbtk.models.api.media.extract_audio_request import ExtractAudioRequest
from osbtk.models.api.media.extract_frames_request import ExtractFramesRequest
from osbtk.models.api.media.frame_result import FrameResult
from osbtk.models.media.media_info import MediaInfo
from osbtk.models.api.curve.path_request import PathRequest
from osbtk.models.media.pixel_format import PixelFormat
from osbtk.models.api.media.storyboard_video_request import StoryboardVideoRequest
from osbtk.models.media.video_codec import VideoCodec
from osbtk.client.options import EncodeVideoOptions, ExtractAudioOptions, ExtractFramesOptions, PathOptions, StoryboardVideoOptions, to_kwargs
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
    def encode_video(cls, inputPattern: str, output: str, fps: float, codec: Optional[VideoCodec], crf: Optional[int], *, pixelFormat: Optional[PixelFormat] = None) -> MediaInfo:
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
    def export_storyboard_video(cls, text: str, resourceDir: str, output: str, width: int, height: int) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            text: The `.osb` storyboard text.
            resourceDir: The directory textures are resolved against.
            output: The output video path.
            width: The output width in pixels.
            height: The output height in pixels.

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    @classmethod
    def export_storyboard_video(cls, text: str, resourceDir: str, output: str, width: int, height: int, *, audioPath: Optional[str] = None, crf: Optional[int] = None, end: Optional[float] = None, fps: Optional[float] = None, pixelFormat: Optional[PixelFormat] = None, resolutionX: Optional[float] = None, resolutionY: Optional[float] = None, start: Optional[float] = None) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            text: The `.osb` storyboard text.
            resourceDir: The directory textures are resolved against.
            output: The output video path.
            width: The output width in pixels.
            height: The output height in pixels.

        Returns:
            The exported video's metadata
        """
        ...

    @overload
    @classmethod
    def export_storyboard_video(cls, options: StoryboardVideoOptions) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

        Args:
            options: A storyboard-to-video export request.

        Returns:
            The exported video's metadata
        """
        ...

    @classmethod
    def export_storyboard_video(cls, *args: object, **kwargs: object) -> MediaInfo:
        """Render storyboard text or a model into a video file and return its media metadata.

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
    def extract_frames(cls, input: str, outputDir: str, *, count: Optional[int] = None, end: Optional[float] = None, fps: Optional[float] = None, height: Optional[int] = None, pixelFormat: Optional[PixelFormat] = None, start: Optional[float] = None, width: Optional[int] = None) -> FrameResult:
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

    @overload
    @classmethod
    def info(cls, path: str) -> MediaInfo:
        """Read a media file's container, stream and duration metadata.

        Args:
            path: The input file path.

        Returns:
            The media metadata
        """
        ...

    @overload
    @classmethod
    def info(cls, options: PathOptions) -> MediaInfo:
        """Read a media file's container, stream and duration metadata.

        Args:
            options: A request carrying a single file path.

        Returns:
            The media metadata
        """
        ...

    @classmethod
    def info(cls, *args: object, **kwargs: object) -> MediaInfo:
        """Read a media file's container, stream and duration metadata.

        Returns:
            The media metadata
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return MediaAPI(cls._configuration()).info(PathRequest(**to_kwargs(options)))
