# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AutoFlipSettings": "auto_flip_settings",
    "GeneratedSpriteOutput": "generated_sprite_output",
    "ResolvedSpriteOutput": "resolved_sprite_output",
    "SubSpriteOutput": "sub_sprite_output",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
