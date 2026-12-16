# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AnimationMeta": "animation_meta",
    "GeneratorContextInfo": "generator_context_info",
    "Handle": "handle",
    "LayerHandle": "layer_handle",
    "SampleHandle": "sample_handle",
    "SampleInfo": "sample_info",
    "SpriteCommandStats": "sprite_command_stats",
    "SpriteInfo": "sprite_info",
    "SpriteState": "sprite_state",
    "Storyboard": "storyboard",
    "StoryboardLayer": "storyboard_layer",
    "StoryboardLoop": "storyboard_loop",
    "StoryboardSample": "storyboard_sample",
    "StoryboardSprite": "storyboard_sprite",
    "StoryboardTrigger": "storyboard_trigger",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
