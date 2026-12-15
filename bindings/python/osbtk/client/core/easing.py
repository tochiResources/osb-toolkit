from __future__ import annotations

from ...api.easing_api import EasingAPI
from ...models.easing import Easing
from ...models.easing_helper_request import EasingHelperRequest
from ...models.easing_segment_input import EasingSegmentInput
from ...models.helper_request import HelperRequest
from ..options import EasingHelperOptions, HelperOptions, to_kwargs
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
    def amplify_bezier(self) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, options: EasingHelperOptions) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    def amplify_bezier(self, *args: object, **kwargs: object) -> Any:
        """Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

        Returns:
            The Easing.amplifyBezier helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.amplify_bezier(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def amplify_easing(self) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, options: EasingHelperOptions) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    def amplify_easing(self, *args: object, **kwargs: object) -> Any:
        """Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

        Returns:
            The Easing.amplifyEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.amplify_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def bezier_value(self) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, options: EasingHelperOptions) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    def bezier_value(self, *args: object, **kwargs: object) -> Any:
        """Evaluate a cubic-bezier easing curve at normalized time t.

        Returns:
            The Easing.bezierValue helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.bezier_value(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def blend_easing(self) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, options: EasingHelperOptions) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    def blend_easing(self, *args: object, **kwargs: object) -> Any:
        """Blend the outputs of two easing functions by an amount in 0..1.

        Returns:
            The Easing.blendEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.blend_easing(EasingHelperRequest(**to_kwargs(options))).value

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
    def compose_easing(self) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, options: EasingHelperOptions) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    def compose_easing(self, *args: object, **kwargs: object) -> Any:
        """Compose two easing functions as outer(inner(t)).

        Returns:
            The Easing.composeEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.compose_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def mirror_easing(self) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, options: EasingHelperOptions) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    def mirror_easing(self, *args: object, **kwargs: object) -> Any:
        """Mirror an easing about t = 0.5 while keeping the endpoints fixed.

        Returns:
            The Easing.mirrorEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.mirror_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def ping_pong_easing(self) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, options: EasingHelperOptions) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    def ping_pong_easing(self, *args: object, **kwargs: object) -> Any:
        """Run an easing forward over the first half and backward over the second.

        Returns:
            The Easing.pingPongEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.ping_pong_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def remap_easing(self) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, options: EasingHelperOptions) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    def remap_easing(self, *args: object, **kwargs: object) -> Any:
        """Evaluate a piecewise easing remap defined by segments.

        Returns:
            The Easing.remapEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.remap_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def repeat_easing(self) -> Any:
        """Tile an easing function a number of times across normalized time.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, options: EasingHelperOptions) -> Any:
        """Tile an easing function a number of times across normalized time.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    def repeat_easing(self, *args: object, **kwargs: object) -> Any:
        """Tile an easing function a number of times across normalized time.

        Returns:
            The Easing.repeatEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.repeat_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def reverse_easing(self) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, options: EasingHelperOptions) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    def reverse_easing(self, *args: object, **kwargs: object) -> Any:
        """Time-reverse an easing function while keeping the endpoints fixed.

        Returns:
            The Easing.reverseEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.reverse_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def sample_bezier(self) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, options: EasingHelperOptions) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    def sample_bezier(self, *args: object, **kwargs: object) -> Any:
        """Sample a cubic-bezier easing curve into a list of values.

        Returns:
            The Easing.sampleBezier helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.sample_bezier(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def sample_easing(self) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, options: EasingHelperOptions) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    def sample_easing(self, *args: object, **kwargs: object) -> Any:
        """Sample a named easing function into a list of evenly spaced values.

        Returns:
            The Easing.sampleEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.sample_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def stagger_easing(self) -> Any:
        """Return the stagger offset for an element index and step.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, options: EasingHelperOptions) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    def stagger_easing(self, *args: object, **kwargs: object) -> Any:
        """Return the stagger offset for an element index and step.

        Returns:
            The Easing.staggerEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.stagger_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def stretch_easing(self) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from_: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            a: The `a` value.
            amount: The amplification amount.
            b: The `b` value.
            count: The repeat/sample count.
            easing: The `easing` value.
            from_: The remap range start.
            index: The stagger index.
            inner: The `inner` value.
            outer: The `outer` value.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, options: EasingHelperOptions) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    def stretch_easing(self, *args: object, **kwargs: object) -> Any:
        """Evaluate an easing over a subrange by remapping normalized time before applying it.

        Returns:
            The Easing.stretchEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.stretch_easing(EasingHelperRequest(**to_kwargs(options))).value
