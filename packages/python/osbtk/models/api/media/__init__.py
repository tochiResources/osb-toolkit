# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "EncodeVideoRequest": "encode_video_request",
    "ExtractAudioRequest": "extract_audio_request",
    "ExtractFramesRequest": "extract_frames_request",
    "FrameIndexResult": "frame_index_result",
    "FrameResult": "frame_result",
    "LodSampleResult": "lod_sample_result",
    "MediaGpuAdaptersResult": "media_gpu_adapters_result",
    "MediaInfoRequest": "media_info_request",
    "MediaSetToolsRequest": "media_set_tools_request",
    "StoryboardVideoRequest": "storyboard_video_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
