"""Storyboard facades.

``Layer`` and ``Sprite`` mirror the storyboard ``OsbLayer``/``OsbSprite`` API
over the native JSON bridge (so scalar and object command values both work).
Command methods accept three shapes - easing-first
(``move(easing, start, end, ...)``), time-range (``move(start, end, ...)``) and
time-only (``move(time, ...)``).
"""

from __future__ import annotations

from typing import Any, Callable

Bridge = Callable[[dict[str, Any]], Any]


def _is_easing_like(value: Any) -> bool:
    """Whether a command's first argument is a named or cubic-bezier easing."""
    if isinstance(value, str):
        return True
    if isinstance(value, (list, tuple)):
        return len(value) == 4
    if isinstance(value, dict):
        return "x1" in value or "value" in value
    return hasattr(value, "x1") or (
        hasattr(value, "value") and hasattr(value, "to_dict") and not hasattr(value, "x")
    )


def _wire_easing(easing: Any) -> Any:
    """Normalizes an easing value to its unified wire JSON representation."""
    if easing is None:
        return "None"
    if isinstance(easing, str):
        return str(easing.value if hasattr(easing, "value") else easing)
    if isinstance(easing, (list, tuple)):
        if len(easing) != 4:
            raise ValueError("Cubic-bezier easing needs four control points [x1, y1, x2, y2]")
        return {
            "x1": easing[0],
            "y1": easing[1],
            "x2": easing[2],
            "y2": easing[3],
            "intensity": 2,
        }
    if isinstance(easing, dict):
        if "x1" in easing:
            return easing
        if "value" in easing:
            value = easing["value"]
            if hasattr(value, "value"):
                value = value.value
            return {"value": str(value), "intensity": easing.get("intensity", 1)}
        return easing
    if hasattr(easing, "to_dict"):
        data = easing.to_dict()
        if isinstance(data, dict) and "value" in data:
            value = data["value"]
            if hasattr(value, "value"):
                value = value.value
            return {"value": str(value), "intensity": data.get("intensity", 1)}
        return data
    return easing


def _normalize(args: tuple[Any, ...]) -> tuple[Any, Any, Any, Any, Any]:
    """Normalizes the three command shapes to (start, end, easing, startValue, endValue)."""
    if _is_easing_like(args[0]):
        return args[1], args[2], args[0], args[3], args[4]
    if len(args) == 2:
        return args[0], args[0], "None", args[1], args[1]
    easing = args[4] if len(args) > 4 else "None"
    return args[0], args[1], easing, args[2], args[3]


class Layer:
    """A storyboard layer or group container."""

    def __init__(self, bridge: Bridge, name: str, handle: int) -> None:
        self._bridge = bridge
        self.name = name
        self.handle = handle

    def create_sprite(
        self, texture_path: str, origin: str = "Centre", position: Any = None
    ) -> "Sprite":
        """``CreateSprite``."""
        request: dict[str, Any] = {
            "op": "Layer.createSprite",
            "layerHandle": self.handle,
            "path": texture_path,
            "origin": origin,
        }
        if position is not None:
            request["position"] = position
        handle = self._bridge(request)
        return Sprite(self._bridge, handle["layer"], handle["sprite"])

    def create_animation(
        self,
        texture_path: str,
        frames: int,
        frame_delay: float,
        loop_type: str,
        origin: str,
        position: Any,
    ) -> "Sprite":
        """``CreateAnimation``."""
        handle = self._bridge(
            {
                "op": "Layer.createAnimation",
                "layerHandle": self.handle,
                "path": texture_path,
                "frames": frames,
                "frameDelay": frame_delay,
                "loopType": loop_type,
                "origin": origin,
                "position": position,
            }
        )
        return Sprite(self._bridge, handle["layer"], handle["sprite"])

    def create_sample(self, sample_path: str, time: float, volume: float = 100.0) -> "Layer":
        """``CreateSample``."""
        self._bridge(
            {
                "op": "Layer.createSample",
                "layerHandle": self.handle,
                "path": sample_path,
                "time": time,
                "volume": volume,
            }
        )
        return self

    def create_group(self) -> "Group":
        """``CreateGroup``: a group nested in this layer or group."""
        handle = self._bridge({"op": "Layer.createGroup", "layer": self.handle})
        return Group(self._bridge, "", handle["layer"])

    def set_reverse_depth(self, value: bool) -> "Layer":
        """``ReverseDepth``."""
        self._bridge({"op": "Layer.reverseDepth", "layer": self.handle, "value": value})
        return self

    def add_index(self, index: float) -> "Layer":
        """``AddIndex``."""
        self._bridge({"op": "Layer.addIndex", "layer": self.handle, "index": index})
        return self

    def indexes(self) -> Any:
        """``Indexes``/``LowestIndex``/``HighestIndex``."""
        return self._bridge({"op": "Layer.indexes", "layer": self.handle})

    def change_position(self, osb_layer: str) -> "Layer":
        """``ChangePosition``."""
        self._bridge(
            {"op": "Layer.changePosition", "layer": self.handle, "osbLayer": osb_layer}
        )
        return self

    def move_to_top(self) -> "Layer":
        """``MoveToTop``."""
        self._bridge({"op": "Layer.moveToTop", "layer": self.handle})
        return self

    def move_to_bottom(self) -> "Layer":
        """``MoveToBottom``."""
        self._bridge({"op": "Layer.moveToBottom", "layer": self.handle})
        return self

    def flush(self) -> Any:
        """``Flush``."""
        return self._bridge({"op": "Layer.flush", "layer": self.handle})

    def discard(self) -> Any:
        """``Discard``."""
        return self._bridge({"op": "Layer.discard", "layer": self.handle})

    def discard_sprite(self, sprite: "Sprite") -> "Layer":
        """``DiscardSprite``."""
        self._bridge(
            {"op": "Layer.discardSprite", "layer": self.handle, "sprite": sprite.sprite}
        )
        return self


class Group(Layer):
    """A layering group with transform commands applied to its descendants."""

    def _command(self, kind: str, args: tuple[Any, ...]) -> "Group":
        start_time, end_time, easing, start, end = _normalize(args)
        return self._add(kind, start_time, end_time, easing, start, end)

    def _add(
        self,
        kind: str,
        start_time: float,
        end_time: float,
        easing: str = "None",
        start: Any = None,
        end: Any = None,
        parameter: str | None = None,
    ) -> "Group":
        easing = _wire_easing(easing)
        request: dict[str, Any] = {
            "op": "Group.command",
            "layer": self.handle,
            "kind": kind,
            "startTime": start_time,
            "endTime": end_time,
            "easing": easing,
            "start": start,
            "end": end,
        }
        if parameter is not None:
            request["parameter"] = parameter
        self._bridge(request)
        return self

    def command(
        self,
        kind: str,
        start_time: float,
        end_time: float,
        easing: str = "None",
        start: Any = None,
        end: Any = None,
        parameter: str | None = None,
    ) -> "Group":
        """Appends a transform command to the group."""
        return self._add(kind, start_time, end_time, easing, start, end, parameter)

    def move(self, *args: Any) -> "Group":
        return self._command("move", args)

    def move_x(self, *args: Any) -> "Group":
        return self._command("moveX", args)

    def move_y(self, *args: Any) -> "Group":
        return self._command("moveY", args)

    def scale(self, *args: Any) -> "Group":
        return self._command("scale", args)

    def scale_vec(self, *args: Any) -> "Group":
        return self._command("scaleVec", args)

    def scale_x(self, *args: Any) -> "Group":
        return self._command("scale", args)

    def scale_y(self, *args: Any) -> "Group":
        return self._command("scale", args)

    def rotate_x(self, *args: Any) -> "Group":
        return self._command("rotate", args)

    def rotate_y(self, *args: Any) -> "Group":
        return self._command("rotate", args)

    def anchor_x(self, *args: Any) -> "Group":
        return self._command("anchor", args)

    def anchor_y(self, *args: Any) -> "Group":
        return self._command("anchor", args)

    def rotate(self, *args: Any) -> "Group":
        return self._command("rotate", args)

    def fade(self, *args: Any) -> "Group":
        return self._command("fade", args)

    def color(self, *args: Any) -> "Group":
        return self._command("color", args)

    def color_hsb(self, *args: Any) -> "Group":
        return self._command("colorHsb", args)

    def anchor(self, *args: Any) -> "Group":
        return self._command("anchor", args)

    def set_anchor(self, point: Any) -> "Group":
        return self.anchor(0, 0, point, point)

    def parameter(
        self,
        parameter: str,
        start_time: float,
        end_time: float,
        start: float = 1.0,
        end: float = 1.0,
        easing: str = "None",
    ) -> "Group":
        return self._add("parameter", start_time, end_time, easing, start, end, parameter)

    def flip_h(self, start_time: float, end_time: float) -> "Group":
        return self.parameter("FlipHorizontal", start_time, end_time)

    def flip_v(self, start_time: float, end_time: float) -> "Group":
        return self.parameter("FlipVertical", start_time, end_time)

    def additive(self, start_time: float, end_time: float) -> "Group":
        return self.parameter("Additive", start_time, end_time)

    def state_at(self, time: float) -> Any:
        return self._bridge({"op": "Group.stateAt", "layer": self.handle, "time": time})

    def position_at(self, time: float) -> Any:
        return self.state_at(time)["position"]

    def scale_at(self, time: float) -> Any:
        return self.state_at(time)["scale"]

    def rotation_at(self, time: float) -> float:
        return self.state_at(time)["rotation"]

    def opacity_at(self, time: float) -> float:
        return self.state_at(time)["opacity"]

    def color_at(self, time: float) -> Any:
        return self.state_at(time)["color"]

    def additive_at(self, time: float) -> bool:
        return self.state_at(time)["additive"]

    def flip_h_at(self, time: float) -> bool:
        return self.state_at(time)["flipH"]

    def flip_v_at(self, time: float) -> bool:
        return self.state_at(time)["flipV"]

    def anchor_at(self, time: float) -> Any:
        return self.state_at(time)["anchor"]

    def position_x_at(self, time: float) -> float:
        return self.position_at(time)["x"]

    def position_y_at(self, time: float) -> float:
        return self.position_at(time)["y"]

    def scale_x_at(self, time: float) -> float:
        return self.scale_at(time)["x"]

    def scale_y_at(self, time: float) -> float:
        return self.scale_at(time)["y"]

    def rotation_x_at(self, time: float) -> float:
        return self.rotation_at(time)

    def rotation_y_at(self, time: float) -> float:
        return self.rotation_at(time)

    def anchor_x_at(self, time: float) -> float:
        return self.anchor_at(time)["x"]

    def anchor_y_at(self, time: float) -> float:
        return self.anchor_at(time)["y"]

    def commands(self) -> Any:
        return self._bridge({"op": "Group.commands", "layer": self.handle})

    def command_stats(self) -> Any:
        return self._bridge({"op": "Group.commandStats", "layer": self.handle})

    def clear_all_commands(
        self,
        clean_cut: bool = True,
        from_time: float | None = None,
        to_time: float | None = None,
    ) -> bool:
        request: dict[str, Any] = {
            "op": "Group.clearAllCommands",
            "layer": self.handle,
            "cleanCut": clean_cut,
        }
        if from_time is not None:
            request["fromTime"] = from_time
        if to_time is not None:
            request["toTime"] = to_time
        return bool(self._bridge(request)["value"])

    def clear_commands(
        self,
        kind: str,
        clean_cut: bool = True,
        from_time: float | None = None,
        to_time: float | None = None,
    ) -> bool:
        request: dict[str, Any] = {
            "op": "Group.clearCommands",
            "layer": self.handle,
            "kind": kind,
            "cleanCut": clean_cut,
        }
        if from_time is not None:
            request["fromTime"] = from_time
        if to_time is not None:
            request["toTime"] = to_time
        return bool(self._bridge(request)["value"])

    def is_active(self, time: float) -> bool:
        return bool(
            self._bridge({"op": "Group.isActive", "layer": self.handle, "time": time})[
                "value"
            ]
        )

    def time_range(self) -> Any:
        return self._bridge({"op": "Group.timeRange", "layer": self.handle})

    def set_initial_state(self, **state: Any) -> Any:
        request: dict[str, Any] = {"op": "Group.setInitialState", "layer": self.handle}
        request.update({key: value for key, value in state.items() if value is not None})
        return self._bridge(request)


class Sprite:
    """A storyboard sprite (the ``OsbSprite`` API)."""

    def __init__(self, bridge: Bridge, layer: int, sprite: int) -> None:
        self._bridge = bridge
        self.layer = layer
        self.sprite = sprite

    def info(self) -> Any:
        """The sprite's initial state and metadata."""
        return self._bridge({"op": "Sprite.info", "layer": self.layer, "sprite": self.sprite})

    def move(self, *args: Any) -> "Sprite":
        return self._command("move", args)

    def move_x(self, *args: Any) -> "Sprite":
        return self._command("moveX", args)

    def move_y(self, *args: Any) -> "Sprite":
        return self._command("moveY", args)

    def scale(self, *args: Any) -> "Sprite":
        return self._command("scale", args)

    def scale_vec(self, *args: Any) -> "Sprite":
        return self._command("scaleVec", args)

    def scale_x(self, *args: Any) -> "Sprite":
        return self._command("scale", args)

    def scale_y(self, *args: Any) -> "Sprite":
        return self._command("scale", args)

    def rotate_x(self, *args: Any) -> "Sprite":
        return self._command("rotate", args)

    def rotate_y(self, *args: Any) -> "Sprite":
        return self._command("rotate", args)

    def anchor_x(self, *args: Any) -> "Sprite":
        return self._command("anchor", args)

    def anchor_y(self, *args: Any) -> "Sprite":
        return self._command("anchor", args)

    def rotate(self, *args: Any) -> "Sprite":
        return self._command("rotate", args)

    def fade(self, *args: Any) -> "Sprite":
        return self._command("fade", args)

    def color(self, *args: Any) -> "Sprite":
        return self._command("color", args)

    def color_hsb(self, *args: Any) -> "Sprite":
        return self._command("colorHsb", args)

    def anchor(self, *args: Any) -> "Sprite":
        """``Anchor``: an animatable origin offset in texture pixels."""
        return self._command("anchor", args)

    def set_anchor(self, point: Any) -> "Sprite":
        """Sets a constant origin offset (a zero-length ``Anchor``)."""
        return self.anchor(0, 0, point, point)

    def parameter(
        self,
        parameter: str,
        start_time: float,
        end_time: float,
        start: float = 1.0,
        end: float = 1.0,
        easing: Any = "None",
    ) -> "Sprite":
        return self._add("parameter", start_time, end_time, easing, start, end, parameter)

    def flip_h(self, start_time: float, end_time: float) -> "Sprite":
        return self.parameter("FlipHorizontal", start_time, end_time)

    def flip_v(self, start_time: float, end_time: float) -> "Sprite":
        return self.parameter("FlipVertical", start_time, end_time)

    def additive(self, start_time: float, end_time: float) -> "Sprite":
        return self.parameter("Additive", start_time, end_time)

    def start_loop_group(self, start_time: float, count: float) -> "Sprite":
        """``StartLoopGroup``."""
        self._bridge(
            {
                "op": "Sprite.startLoopGroup",
                "layer": self.layer,
                "sprite": self.sprite,
                "startTime": start_time,
                "count": count,
            }
        )
        return self

    def start_trigger_group(
        self, name: str, start_time: float, end_time: float, group: int = 0
    ) -> "Sprite":
        """``StartTriggerGroup``."""
        self._bridge(
            {
                "op": "Sprite.startTriggerGroup",
                "layer": self.layer,
                "sprite": self.sprite,
                "name": name,
                "startTime": start_time,
                "endTime": end_time,
                "group": group,
            }
        )
        return self

    def end_group(self) -> "Sprite":
        """``EndGroup``."""
        self._bridge({"op": "Sprite.endGroup", "layer": self.layer, "sprite": self.sprite})
        return self

    def state_at(self, time: float) -> Any:
        return self._bridge(
            {"op": "Sprite.stateAt", "layer": self.layer, "sprite": self.sprite, "time": time}
        )

    def position_at(self, time: float) -> Any:
        return self.state_at(time)["position"]

    def scale_at(self, time: float) -> Any:
        return self.state_at(time)["scale"]

    def rotation_at(self, time: float) -> float:
        return self.state_at(time)["rotation"]

    def opacity_at(self, time: float) -> float:
        return self.state_at(time)["opacity"]

    def color_at(self, time: float) -> Any:
        return self.state_at(time)["color"]

    def additive_at(self, time: float) -> bool:
        return self.state_at(time)["additive"]

    def flip_h_at(self, time: float) -> bool:
        return self.state_at(time)["flipH"]

    def flip_v_at(self, time: float) -> bool:
        return self.state_at(time)["flipV"]

    def anchor_at(self, time: float) -> Any:
        """``AnchorAt``: the sampled origin offset."""
        return self.state_at(time)["anchor"]

    def position_x_at(self, time: float) -> float:
        return self.position_at(time)["x"]

    def position_y_at(self, time: float) -> float:
        return self.position_at(time)["y"]

    def scale_x_at(self, time: float) -> float:
        return self.scale_at(time)["x"]

    def scale_y_at(self, time: float) -> float:
        return self.scale_at(time)["y"]

    def rotation_x_at(self, time: float) -> float:
        return self.rotation_at(time)

    def rotation_y_at(self, time: float) -> float:
        return self.rotation_at(time)

    def anchor_x_at(self, time: float) -> float:
        return self.anchor_at(time)["x"]

    def anchor_y_at(self, time: float) -> float:
        return self.anchor_at(time)["y"]

    def _command(self, kind: str, args: tuple[Any, ...]) -> "Sprite":
        start_time, end_time, easing, start, end = _normalize(args)
        return self._add(kind, start_time, end_time, easing, start, end)

    def _add(
        self,
        kind: str,
        start_time: float,
        end_time: float,
        easing: Any,
        start: Any,
        end: Any,
        parameter: str | None = None,
    ) -> "Sprite":
        easing = _wire_easing(easing)
        request: dict[str, Any] = {
            "op": "Sprite.command",
            "kind": kind,
            "layer": self.layer,
            "sprite": self.sprite,
            "startTime": start_time,
            "endTime": end_time,
            "easing": easing,
            "start": start,
            "end": end,
        }
        if parameter is not None:
            request["parameter"] = parameter
        self._bridge(request)
        return self
