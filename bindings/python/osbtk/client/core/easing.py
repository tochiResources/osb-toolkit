from __future__ import annotations

from ...api.easing_api import EasingAPI
from ...models.easing import Easing
from ...models.easing_amplify_bezier_request import EasingAmplifyBezierRequest
from ...models.easing_amplify_easing_request import EasingAmplifyEasingRequest
from ...models.easing_bezier_value_request import EasingBezierValueRequest
from ...models.easing_blend_easing_request import EasingBlendEasingRequest
from ...models.easing_compose_easing_request import EasingComposeEasingRequest
from ...models.easing_mirror_easing_request import EasingMirrorEasingRequest
from ...models.easing_ping_pong_easing_request import EasingPingPongEasingRequest
from ...models.easing_remap_easing_request import EasingRemapEasingRequest
from ...models.easing_repeat_easing_request import EasingRepeatEasingRequest
from ...models.easing_reverse_easing_request import EasingReverseEasingRequest
from ...models.easing_sample_bezier_request import EasingSampleBezierRequest
from ...models.easing_sample_easing_request import EasingSampleEasingRequest
from ...models.easing_segment_input import EasingSegmentInput
from ...models.easing_stagger_easing_request import EasingStaggerEasingRequest
from ...models.easing_stretch_easing_request import EasingStretchEasingRequest
from ...models.helper_request import HelperRequest
from ..options import EasingAmplifyBezierOptions, EasingAmplifyEasingOptions, EasingBezierValueOptions, EasingBlendEasingOptions, EasingComposeEasingOptions, EasingMirrorEasingOptions, EasingPingPongEasingOptions, EasingRemapEasingOptions, EasingRepeatEasingOptions, EasingReverseEasingOptions, EasingSampleBezierOptions, EasingSampleEasingOptions, EasingStaggerEasingOptions, EasingStretchEasingOptions, HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Easing:
    """The osb_client `Easing` client."""

    def __init__(self, api: EasingAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Easing` client."""
        return isinstance(value, Easing)

    @overload
    def amplify_bezier(self, t: float, x1: float, x2: float, y1: float, y2: float) -> float:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            t: The normalized time.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, t: float, x1: float, x2: float, y1: float, y2: float, amount: Optional[float]) -> float:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            t: The normalized time.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.
            amount: The amplification amount (default `2`).

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, options: EasingAmplifyBezierOptions) -> float:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            options: A `Easing.amplifyBezier` request.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    def amplify_bezier(self, *args: object, **kwargs: object) -> float:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Returns:
            The Easing.amplifyBezier helper result
        """
        options = args[0] if args and isinstance(args[0], EasingAmplifyBezierOptions) else EasingAmplifyBezierOptions(*args, **kwargs)
        return self._api.amplify_bezier(EasingAmplifyBezierRequest(**to_kwargs(options))).value

    @overload
    def amplify_easing(self, amount: float, easing: Easing, t: float) -> float:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            amount: The amplification amount.
            easing: The easing function.
            t: The normalized time.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, options: EasingAmplifyEasingOptions) -> float:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            options: A `Easing.amplifyEasing` request.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    def amplify_easing(self, *args: object, **kwargs: object) -> float:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Returns:
            The Easing.amplifyEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingAmplifyEasingOptions) else EasingAmplifyEasingOptions(*args, **kwargs)
        return self._api.amplify_easing(EasingAmplifyEasingRequest(**to_kwargs(options))).value

    @overload
    def bezier_value(self, t: float, x1: float, x2: float, y1: float, y2: float) -> float:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            t: The normalized time.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, options: EasingBezierValueOptions) -> float:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            options: A `Easing.bezierValue` request.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    def bezier_value(self, *args: object, **kwargs: object) -> float:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Returns:
            The Easing.bezierValue helper result
        """
        options = args[0] if args and isinstance(args[0], EasingBezierValueOptions) else EasingBezierValueOptions(*args, **kwargs)
        return self._api.bezier_value(EasingBezierValueRequest(**to_kwargs(options))).value

    @overload
    def blend_easing(self, a: Easing, b: Easing, t: float) -> float:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The first easing.
            b: The second easing.
            t: The normalized time.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Easing, b: Easing, t: float, amount: Optional[float]) -> float:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The first easing.
            b: The second easing.
            t: The normalized time.
            amount: The blend amount (default `0.5`).

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, options: EasingBlendEasingOptions) -> float:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            options: A `Easing.blendEasing` request.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    def blend_easing(self, *args: object, **kwargs: object) -> float:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Returns:
            The Easing.blendEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingBlendEasingOptions) else EasingBlendEasingOptions(*args, **kwargs)
        return self._api.blend_easing(EasingBlendEasingRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a raw easing helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The easing helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw easing helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The easing helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a raw easing helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The easing helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw easing helper by name.

        Returns:
            The easing helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def compose_easing(self, inner: Easing, outer: Easing, t: float) -> float:
        """Compose two easing functions as outer(inner(t)).

        Args:
            inner: The inner easing.
            outer: The outer easing.
            t: The normalized time.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, options: EasingComposeEasingOptions) -> float:
        """Compose two easing functions as outer(inner(t)).

        Args:
            options: A `Easing.composeEasing` request.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    def compose_easing(self, *args: object, **kwargs: object) -> float:
        """Compose two easing functions as outer(inner(t)).

        Returns:
            The Easing.composeEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingComposeEasingOptions) else EasingComposeEasingOptions(*args, **kwargs)
        return self._api.compose_easing(EasingComposeEasingRequest(**to_kwargs(options))).value

    @overload
    def mirror_easing(self, easing: Easing, t: float) -> float:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            easing: The easing function.
            t: The normalized time.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, options: EasingMirrorEasingOptions) -> float:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            options: A `Easing.mirrorEasing` request.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    def mirror_easing(self, *args: object, **kwargs: object) -> float:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Returns:
            The Easing.mirrorEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingMirrorEasingOptions) else EasingMirrorEasingOptions(*args, **kwargs)
        return self._api.mirror_easing(EasingMirrorEasingRequest(**to_kwargs(options))).value

    @overload
    def ping_pong_easing(self, easing: Easing, t: float) -> float:
        """Run an easing forward over the first half and backward over the second.

        Args:
            easing: The easing function.
            t: The normalized time.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, options: EasingPingPongEasingOptions) -> float:
        """Run an easing forward over the first half and backward over the second.

        Args:
            options: A `Easing.pingPongEasing` request.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    def ping_pong_easing(self, *args: object, **kwargs: object) -> float:
        """Run an easing forward over the first half and backward over the second.

        Returns:
            The Easing.pingPongEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingPingPongEasingOptions) else EasingPingPongEasingOptions(*args, **kwargs)
        return self._api.ping_pong_easing(EasingPingPongEasingRequest(**to_kwargs(options))).value

    @overload
    def remap_easing(self, segments: List[EasingSegmentInput], t: float) -> float:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            segments: The piecewise remap segments.
            t: The normalized time.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, options: EasingRemapEasingOptions) -> float:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            options: A `Easing.remapEasing` request.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    def remap_easing(self, *args: object, **kwargs: object) -> float:
        """Evaluate a piecewise easing remap defined by segments.

        Returns:
            The Easing.remapEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingRemapEasingOptions) else EasingRemapEasingOptions(*args, **kwargs)
        return self._api.remap_easing(EasingRemapEasingRequest(**to_kwargs(options))).value

    @overload
    def repeat_easing(self, easing: Easing, t: float) -> float:
        """Tile an easing function a number of times across normalized time.

        Args:
            easing: The easing function.
            t: The normalized time.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, easing: Easing, t: float, count: Optional[int]) -> float:
        """Tile an easing function a number of times across normalized time.

        Args:
            easing: The easing function.
            t: The normalized time.
            count: The repeat count (default `2`).

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, options: EasingRepeatEasingOptions) -> float:
        """Tile an easing function a number of times across normalized time.

        Args:
            options: A `Easing.repeatEasing` request.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    def repeat_easing(self, *args: object, **kwargs: object) -> float:
        """Tile an easing function a number of times across normalized time.

        Returns:
            The Easing.repeatEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingRepeatEasingOptions) else EasingRepeatEasingOptions(*args, **kwargs)
        return self._api.repeat_easing(EasingRepeatEasingRequest(**to_kwargs(options))).value

    @overload
    def reverse_easing(self, easing: Easing, t: float) -> float:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            easing: The easing function.
            t: The normalized time.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, options: EasingReverseEasingOptions) -> float:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            options: A `Easing.reverseEasing` request.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    def reverse_easing(self, *args: object, **kwargs: object) -> float:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Returns:
            The Easing.reverseEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingReverseEasingOptions) else EasingReverseEasingOptions(*args, **kwargs)
        return self._api.reverse_easing(EasingReverseEasingRequest(**to_kwargs(options))).value

    @overload
    def sample_bezier(self, x1: float, x2: float, y1: float, y2: float) -> List[float]:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, x1: float, x2: float, y1: float, y2: float, count: Optional[int]) -> List[float]:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.
            count: The sample count (default `8`).

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, options: EasingSampleBezierOptions) -> List[float]:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            options: A `Easing.sampleBezier` request.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    def sample_bezier(self, *args: object, **kwargs: object) -> List[float]:
        """Sample a cubic-bezier easing curve into a list of values.

        Returns:
            The Easing.sampleBezier helper result
        """
        options = args[0] if args and isinstance(args[0], EasingSampleBezierOptions) else EasingSampleBezierOptions(*args, **kwargs)
        return self._api.sample_bezier(EasingSampleBezierRequest(**to_kwargs(options))).value

    @overload
    def sample_easing(self, easing: Easing) -> List[float]:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            easing: The easing function.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, easing: Easing, count: Optional[int]) -> List[float]:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            easing: The easing function.
            count: The sample count (default `8`).

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, options: EasingSampleEasingOptions) -> List[float]:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            options: A `Easing.sampleEasing` request.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    def sample_easing(self, *args: object, **kwargs: object) -> List[float]:
        """Sample a named easing function into a list of evenly spaced values.

        Returns:
            The Easing.sampleEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingSampleEasingOptions) else EasingSampleEasingOptions(*args, **kwargs)
        return self._api.sample_easing(EasingSampleEasingRequest(**to_kwargs(options))).value

    @overload
    def stagger_easing(self, index: int, step: float) -> float:
        """Return the stagger offset for an element index and step.

        Args:
            index: The stagger index.
            step: The stagger step.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, options: EasingStaggerEasingOptions) -> float:
        """Return the stagger offset for an element index and step.

        Args:
            options: A `Easing.staggerEasing` request.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    def stagger_easing(self, *args: object, **kwargs: object) -> float:
        """Return the stagger offset for an element index and step.

        Returns:
            The Easing.staggerEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingStaggerEasingOptions) else EasingStaggerEasingOptions(*args, **kwargs)
        return self._api.stagger_easing(EasingStaggerEasingRequest(**to_kwargs(options))).value

    @overload
    def stretch_easing(self, easing: Easing, from_: float, t: float, to: float) -> float:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            easing: The easing function.
            from_: The remap range start.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, options: EasingStretchEasingOptions) -> float:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            options: A `Easing.stretchEasing` request.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    def stretch_easing(self, *args: object, **kwargs: object) -> float:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Returns:
            The Easing.stretchEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingStretchEasingOptions) else EasingStretchEasingOptions(*args, **kwargs)
        return self._api.stretch_easing(EasingStretchEasingRequest(**to_kwargs(options))).value
