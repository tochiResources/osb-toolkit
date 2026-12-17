from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.easing.easing_api import EasingAPI
from osbtk.models.api.easing.apply_easing_request import ApplyEasingRequest
from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing
from osbtk.models.easing.easing import Easing
from osbtk.models.api.easing.easing_amplify_bezier_request import EasingAmplifyBezierRequest
from osbtk.models.api.easing.easing_amplify_easing_request import EasingAmplifyEasingRequest
from osbtk.models.api.easing.easing_bezier_value_request import EasingBezierValueRequest
from osbtk.models.api.easing.easing_blend_easing_request import EasingBlendEasingRequest
from osbtk.models.api.easing.easing_compose_easing_request import EasingComposeEasingRequest
from osbtk.models.api.easing.easing_mirror_easing_request import EasingMirrorEasingRequest
from osbtk.models.api.easing.easing_ping_pong_easing_request import EasingPingPongEasingRequest
from osbtk.models.api.easing.easing_remap_easing_request import EasingRemapEasingRequest
from osbtk.models.api.easing.easing_repeat_easing_request import EasingRepeatEasingRequest
from osbtk.models.api.easing.easing_reverse_easing_request import EasingReverseEasingRequest
from osbtk.models.api.easing.easing_sample_bezier_request import EasingSampleBezierRequest
from osbtk.models.api.easing.easing_sample_easing_request import EasingSampleEasingRequest
from osbtk.models.easing.easing_segment import EasingSegment
from osbtk.models.api.easing.easing_stagger_easing_request import EasingStaggerEasingRequest
from osbtk.models.api.easing.easing_stretch_easing_request import EasingStretchEasingRequest
from osbtk.models.api.easing.easing_value_request import EasingValueRequest
from osbtk.models.api.core.helper_request import HelperRequest
from osbtk.client.options import ApplyEasingOptions, EasingAmplifyBezierOptions, EasingAmplifyEasingOptions, EasingBezierValueOptions, EasingBlendEasingOptions, EasingComposeEasingOptions, EasingMirrorEasingOptions, EasingPingPongEasingOptions, EasingRemapEasingOptions, EasingRepeatEasingOptions, EasingReverseEasingOptions, EasingSampleBezierOptions, EasingSampleEasingOptions, EasingStaggerEasingOptions, EasingStretchEasingOptions, EasingValueOptions, HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Easing(ABC):
    """The stateless osb_client `Easing` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Easing` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> EasingAPI:
        """Returns the generated `Easing` API bound to the stateless native bridge."""
        return EasingAPI(cls._configuration())

    @overload
    @classmethod
    def amplify_bezier(cls, t: float, x1: float, x2: float, y1: float, y2: float) -> float:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            t: The normalized time.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The amplified cubic-bezier easing value at `t`
        """
        ...

    @overload
    @classmethod
    def amplify_bezier(cls, t: float, x1: float, x2: float, y1: float, y2: float, amount: Optional[float]) -> float:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            t: The normalized time.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.
            amount: The amplification amount (default `2`).

        Returns:
            The amplified cubic-bezier easing value at `t`
        """
        ...

    @overload
    @classmethod
    def amplify_bezier(cls, options: EasingAmplifyBezierOptions) -> float:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            options: Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Returns:
            The amplified cubic-bezier easing value at `t`
        """
        ...

    @classmethod
    def amplify_bezier(cls, *args: object, **kwargs: object) -> float:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Returns:
            The amplified cubic-bezier easing value at `t`
        """
        options = args[0] if args and isinstance(args[0], EasingAmplifyBezierOptions) else EasingAmplifyBezierOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).amplify_bezier(EasingAmplifyBezierRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def amplify_easing(cls, amount: float, easing: Easing, t: float) -> float:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            amount: The amplification amount.
            easing: The easing function.
            t: The normalized time.

        Returns:
            The amplified easing value
        """
        ...

    @overload
    @classmethod
    def amplify_easing(cls, options: EasingAmplifyEasingOptions) -> float:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            options: Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Returns:
            The amplified easing value
        """
        ...

    @classmethod
    def amplify_easing(cls, *args: object, **kwargs: object) -> float:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Returns:
            The amplified easing value
        """
        options = args[0] if args and isinstance(args[0], EasingAmplifyEasingOptions) else EasingAmplifyEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).amplify_easing(EasingAmplifyEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def apply_easing(cls, easing: Easing, t: float) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Args:
            easing: The easing function.
            t: The normalized time in `0.0..=1.0`.

        Returns:
            The eased value at `t`
        """
        ...

    @overload
    @classmethod
    def apply_easing(cls, options: ApplyEasingOptions) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Args:
            options: An easing evaluation request.

        Returns:
            The eased value at `t`
        """
        ...

    @classmethod
    def apply_easing(cls, *args: object, **kwargs: object) -> float:
        """Evaluate a named easing function at a normalized time in 0..1.

        Returns:
            The eased value at `t`
        """
        options = args[0] if args and isinstance(args[0], ApplyEasingOptions) else ApplyEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).apply_easing(ApplyEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def bezier_value(cls, t: float, x1: float, x2: float, y1: float, y2: float) -> float:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            t: The normalized time.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The cubic-bezier easing value at `t`
        """
        ...

    @overload
    @classmethod
    def bezier_value(cls, options: EasingBezierValueOptions) -> float:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            options: Evaluate a cubic-bezier easing curve at normalized time t.

        Returns:
            The cubic-bezier easing value at `t`
        """
        ...

    @classmethod
    def bezier_value(cls, *args: object, **kwargs: object) -> float:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Returns:
            The cubic-bezier easing value at `t`
        """
        options = args[0] if args and isinstance(args[0], EasingBezierValueOptions) else EasingBezierValueOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).bezier_value(EasingBezierValueRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def blend_easing(cls, a: Easing, b: Easing, t: float) -> float:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The first easing.
            b: The second easing.
            t: The normalized time.

        Returns:
            The blended easing value
        """
        ...

    @overload
    @classmethod
    def blend_easing(cls, a: Easing, b: Easing, t: float, amount: Optional[float]) -> float:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The first easing.
            b: The second easing.
            t: The normalized time.
            amount: The blend amount (default `0.5`).

        Returns:
            The blended easing value
        """
        ...

    @overload
    @classmethod
    def blend_easing(cls, options: EasingBlendEasingOptions) -> float:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            options: Blend the outputs of two easing functions by an amount in 0..1.

        Returns:
            The blended easing value
        """
        ...

    @classmethod
    def blend_easing(cls, *args: object, **kwargs: object) -> float:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Returns:
            The blended easing value
        """
        options = args[0] if args and isinstance(args[0], EasingBlendEasingOptions) else EasingBlendEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).blend_easing(EasingBlendEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def call(cls, name: str) -> Any:
        """Dispatch a raw easing helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The scalar easing value or sample list returned by the invoked easing helper
        """
        ...

    @overload
    @classmethod
    def call(cls, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw easing helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The scalar easing value or sample list returned by the invoked easing helper
        """
        ...

    @overload
    @classmethod
    def call(cls, options: HelperOptions) -> Any:
        """Dispatch a raw easing helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The scalar easing value or sample list returned by the invoked easing helper
        """
        ...

    @classmethod
    def call(cls, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw easing helper by name.

        Returns:
            The scalar easing value or sample list returned by the invoked easing helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).call(HelperRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def compose_easing(cls, inner: Easing, outer: Easing, t: float) -> float:
        """Compose two easing functions as outer(inner(t)).

        Args:
            inner: The inner easing.
            outer: The outer easing.
            t: The normalized time.

        Returns:
            The composed easing value
        """
        ...

    @overload
    @classmethod
    def compose_easing(cls, options: EasingComposeEasingOptions) -> float:
        """Compose two easing functions as outer(inner(t)).

        Args:
            options: Compose two easing functions as outer(inner(t)).

        Returns:
            The composed easing value
        """
        ...

    @classmethod
    def compose_easing(cls, *args: object, **kwargs: object) -> float:
        """Compose two easing functions as outer(inner(t)).

        Returns:
            The composed easing value
        """
        options = args[0] if args and isinstance(args[0], EasingComposeEasingOptions) else EasingComposeEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).compose_easing(EasingComposeEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def easing_value(cls, t: float) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            t: The normalized time in `0.0..=1.0`.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @overload
    @classmethod
    def easing_value(cls, t: float, easing: Optional[Easing]) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            t: The normalized time in `0.0..=1.0`.
            easing: A named easing (used when `cubicBezier` is absent).

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @overload
    @classmethod
    def easing_value(cls, t: float, easing: Optional[Easing], cubicBezier: Optional[CubicBezierEasing]) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            t: The normalized time in `0.0..=1.0`.
            easing: A named easing (used when `cubicBezier` is absent).
            cubicBezier: A CSS-style cubic-bezier easing.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @overload
    @classmethod
    def easing_value(cls, options: EasingValueOptions) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Args:
            options: A named-or-custom easing evaluation request.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        ...

    @classmethod
    def easing_value(cls, *args: object, **kwargs: object) -> float:
        """Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

        Returns:
            The eased value at `t` for the named or cubic-bezier easing
        """
        options = args[0] if args and isinstance(args[0], EasingValueOptions) else EasingValueOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).easing_value(EasingValueRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def mirror_easing(cls, easing: Easing, t: float) -> float:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            easing: The easing function.
            t: The normalized time.

        Returns:
            The mirrored easing value
        """
        ...

    @overload
    @classmethod
    def mirror_easing(cls, options: EasingMirrorEasingOptions) -> float:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            options: Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Returns:
            The mirrored easing value
        """
        ...

    @classmethod
    def mirror_easing(cls, *args: object, **kwargs: object) -> float:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Returns:
            The mirrored easing value
        """
        options = args[0] if args and isinstance(args[0], EasingMirrorEasingOptions) else EasingMirrorEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).mirror_easing(EasingMirrorEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def ping_pong_easing(cls, easing: Easing, t: float) -> float:
        """Run an easing forward over the first half and backward over the second.

        Args:
            easing: The easing function.
            t: The normalized time.

        Returns:
            The ping-ponged easing value
        """
        ...

    @overload
    @classmethod
    def ping_pong_easing(cls, options: EasingPingPongEasingOptions) -> float:
        """Run an easing forward over the first half and backward over the second.

        Args:
            options: Run an easing forward over the first half and backward over the second.

        Returns:
            The ping-ponged easing value
        """
        ...

    @classmethod
    def ping_pong_easing(cls, *args: object, **kwargs: object) -> float:
        """Run an easing forward over the first half and backward over the second.

        Returns:
            The ping-ponged easing value
        """
        options = args[0] if args and isinstance(args[0], EasingPingPongEasingOptions) else EasingPingPongEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).ping_pong_easing(EasingPingPongEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def remap_easing(cls, segments: List[EasingSegment], t: float) -> float:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            segments: The piecewise remap segments.
            t: The normalized time.

        Returns:
            The remapped easing value
        """
        ...

    @overload
    @classmethod
    def remap_easing(cls, options: EasingRemapEasingOptions) -> float:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            options: Evaluate a piecewise easing remap defined by segments.

        Returns:
            The remapped easing value
        """
        ...

    @classmethod
    def remap_easing(cls, *args: object, **kwargs: object) -> float:
        """Evaluate a piecewise easing remap defined by segments.

        Returns:
            The remapped easing value
        """
        options = args[0] if args and isinstance(args[0], EasingRemapEasingOptions) else EasingRemapEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).remap_easing(EasingRemapEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def repeat_easing(cls, easing: Easing, t: float) -> float:
        """Tile an easing function a number of times across normalized time.

        Args:
            easing: The easing function.
            t: The normalized time.

        Returns:
            The repeated easing value
        """
        ...

    @overload
    @classmethod
    def repeat_easing(cls, easing: Easing, t: float, count: Optional[int]) -> float:
        """Tile an easing function a number of times across normalized time.

        Args:
            easing: The easing function.
            t: The normalized time.
            count: The repeat count (default `2`).

        Returns:
            The repeated easing value
        """
        ...

    @overload
    @classmethod
    def repeat_easing(cls, options: EasingRepeatEasingOptions) -> float:
        """Tile an easing function a number of times across normalized time.

        Args:
            options: Tile an easing function a number of times across normalized time.

        Returns:
            The repeated easing value
        """
        ...

    @classmethod
    def repeat_easing(cls, *args: object, **kwargs: object) -> float:
        """Tile an easing function a number of times across normalized time.

        Returns:
            The repeated easing value
        """
        options = args[0] if args and isinstance(args[0], EasingRepeatEasingOptions) else EasingRepeatEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).repeat_easing(EasingRepeatEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def reverse_easing(cls, easing: Easing, t: float) -> float:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            easing: The easing function.
            t: The normalized time.

        Returns:
            The time-reversed easing value
        """
        ...

    @overload
    @classmethod
    def reverse_easing(cls, options: EasingReverseEasingOptions) -> float:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            options: Time-reverse an easing function while keeping the endpoints fixed.

        Returns:
            The time-reversed easing value
        """
        ...

    @classmethod
    def reverse_easing(cls, *args: object, **kwargs: object) -> float:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Returns:
            The time-reversed easing value
        """
        options = args[0] if args and isinstance(args[0], EasingReverseEasingOptions) else EasingReverseEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).reverse_easing(EasingReverseEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def sample_bezier(cls, x1: float, x2: float, y1: float, y2: float) -> List[float]:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The evenly spaced cubic-bezier samples
        """
        ...

    @overload
    @classmethod
    def sample_bezier(cls, x1: float, x2: float, y1: float, y2: float, count: Optional[int]) -> List[float]:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.
            count: The sample count (default `8`).

        Returns:
            The evenly spaced cubic-bezier samples
        """
        ...

    @overload
    @classmethod
    def sample_bezier(cls, options: EasingSampleBezierOptions) -> List[float]:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            options: Sample a cubic-bezier easing curve into a list of values.

        Returns:
            The evenly spaced cubic-bezier samples
        """
        ...

    @classmethod
    def sample_bezier(cls, *args: object, **kwargs: object) -> List[float]:
        """Sample a cubic-bezier easing curve into a list of values.

        Returns:
            The evenly spaced cubic-bezier samples
        """
        options = args[0] if args and isinstance(args[0], EasingSampleBezierOptions) else EasingSampleBezierOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).sample_bezier(EasingSampleBezierRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def sample_easing(cls, easing: Easing) -> List[float]:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            easing: The easing function.

        Returns:
            The evenly spaced easing samples
        """
        ...

    @overload
    @classmethod
    def sample_easing(cls, easing: Easing, count: Optional[int]) -> List[float]:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            easing: The easing function.
            count: The sample count (default `8`).

        Returns:
            The evenly spaced easing samples
        """
        ...

    @overload
    @classmethod
    def sample_easing(cls, options: EasingSampleEasingOptions) -> List[float]:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            options: Sample a named easing function into a list of evenly spaced values.

        Returns:
            The evenly spaced easing samples
        """
        ...

    @classmethod
    def sample_easing(cls, *args: object, **kwargs: object) -> List[float]:
        """Sample a named easing function into a list of evenly spaced values.

        Returns:
            The evenly spaced easing samples
        """
        options = args[0] if args and isinstance(args[0], EasingSampleEasingOptions) else EasingSampleEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).sample_easing(EasingSampleEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def stagger_easing(cls, index: int, step: float) -> float:
        """Return the stagger offset for an element index and step.

        Args:
            index: The stagger index.
            step: The stagger step.

        Returns:
            The stagger offset in milliseconds
        """
        ...

    @overload
    @classmethod
    def stagger_easing(cls, options: EasingStaggerEasingOptions) -> float:
        """Return the stagger offset for an element index and step.

        Args:
            options: Return the stagger offset for an element index and step.

        Returns:
            The stagger offset in milliseconds
        """
        ...

    @classmethod
    def stagger_easing(cls, *args: object, **kwargs: object) -> float:
        """Return the stagger offset for an element index and step.

        Returns:
            The stagger offset in milliseconds
        """
        options = args[0] if args and isinstance(args[0], EasingStaggerEasingOptions) else EasingStaggerEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).stagger_easing(EasingStaggerEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def stretch_easing(cls, easing: Easing, from_: float, t: float, to: float) -> float:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            easing: The easing function.
            from_: The remap range start.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The eased value over the remapped subrange
        """
        ...

    @overload
    @classmethod
    def stretch_easing(cls, options: EasingStretchEasingOptions) -> float:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            options: Evaluate an easing over a subrange by remapping normalized time before applying it.

        Returns:
            The eased value over the remapped subrange
        """
        ...

    @classmethod
    def stretch_easing(cls, *args: object, **kwargs: object) -> float:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Returns:
            The eased value over the remapped subrange
        """
        options = args[0] if args and isinstance(args[0], EasingStretchEasingOptions) else EasingStretchEasingOptions(*args, **kwargs)
        return EasingAPI(cls._configuration()).stretch_easing(EasingStretchEasingRequest(**to_kwargs(options))).value
