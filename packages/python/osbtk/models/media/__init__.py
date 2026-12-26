# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AudioCodec": "audio_codec",
    "ExportedSegment": "exported_segment",
    "ExportSegment": "export_segment",
    "FrameImageFormat": "frame_image_format",
    "GameplayCreateOptions": "gameplay_create_options",
    "GameplayCursorCreateOptions": "gameplay_cursor_create_options",
    "GameplayElementToggles": "gameplay_element_toggles",
    "GameplayOptions": "gameplay_options",
    "MediaGpuAdapter": "media_gpu_adapter",
    "MediaInfo": "media_info",
    "MediaTools": "media_tools",
    "PixelFormat": "pixel_format",
    "ReplayMode": "replay_mode",
    "ResolvedMediaTools": "resolved_media_tools",
    "VideoCodec": "video_codec",
    "VideoPreset": "video_preset",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
