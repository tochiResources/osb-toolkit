"""The 3D world and unified storyboard bake."""

from __future__ import annotations

from typing import Any, Dict, Optional

from osbtk.libraries.helpers._base import call


class _Scene3d:
    """The 3D world and unified storyboard bake."""

    @staticmethod
    def bake_world(world: Any, options2d: Optional[Dict[str, Any]] = None) -> Any:
        """Bakes a 3D world (`{ nodes, camera, options }`) into a storyboard model."""
        return call("scene3d.bakeWorld", {"world": world, "options2d": options2d or {}})

    @staticmethod
    def bake_scene(input: Dict[str, Any]) -> Any:
        """Bakes a set of 2D and 3D worlds (`{ worlds2d, worlds3d, ... }`) into one storyboard."""
        return call("scene3d.bakeScene", input)

    @staticmethod
    def apply_easing_to_scene(scene: Any, easing: str = "None", samples: int = 8) -> Any:
        """Re-eases every node and camera channel in a 3D scene."""
        return call("scene3d.applyEasing", {"scene": scene, "easing": easing, "samples": samples})

    @staticmethod
    def apply_bezier(
        scene: Any,
        x1: float = 0.42,
        y1: float = 0.0,
        x2: float = 0.58,
        y2: float = 1.0,
        samples: int = 8,
    ) -> Any:
        """Re-eases every channel following a cubic-bezier curve."""
        return call(
            "scene3d.applyBezier",
            {"scene": scene, "x1": x1, "y1": y1, "x2": x2, "y2": y2, "samples": samples},
        )

    @staticmethod
    def retime(scene: Any, factor: float = 1.0, anchor: float = 0.0) -> Any:
        """Scales a whole 3D scene in time about `anchor`."""
        return call("scene3d.retime", {"scene": scene, "factor": factor, "anchor": anchor})

    @staticmethod
    def look_at(eye: Any, target: Any, up: Optional[Any] = None) -> Any:
        """The Euler rotation pointing local +Z at `target`."""
        return call("scene3d.lookAt", {"eye": eye, "target": target, "up": up})

    @staticmethod
    def look_at_channel(positions: Any, target: Any, up: Optional[Any] = None) -> Any:
        """A `lookAt` rotation channel (one key per position key)."""
        return call(
            "scene3d.lookAtChannel", {"positions": positions, "target": target, "up": up}
        )

    @staticmethod
    def billboard(position: Any, camera: Any, up: Optional[Any] = None) -> Any:
        """The Euler rotation turning `position` towards `camera`."""
        return call(
            "scene3d.billboard", {"position": position, "camera": camera, "up": up}
        )

    @staticmethod
    def billboard_channel(positions: Any, camera: Any, up: Optional[Any] = None) -> Any:
        """A `billboard` rotation channel sampled at `positions`."""
        return call(
            "scene3d.billboardChannel",
            {"positions": positions, "camera": camera, "up": up},
        )

    @staticmethod
    def trail(channel: Any, count: int = 3, spacing: float = 50.0) -> Any:
        """`count` copies of `channel`, each lagging by `spacing` ms."""
        return call("scene3d.trail", {"channel": channel, "count": count, "spacing": spacing})

    @staticmethod
    def text(text: str, atlas: Any, options: Optional[Any] = None) -> Any:
        """Lays `text` out against a bitmap glyph atlas."""
        return call(
            "scene3d.text", {"text": text, "atlas": atlas, "options": options or {}}
        )
