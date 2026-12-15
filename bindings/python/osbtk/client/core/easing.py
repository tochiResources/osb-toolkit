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
    """The clean `Easing` client."""

    def __init__(self, api: EasingAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Easing)

    @overload
    def amplify_bezier(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    @overload
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def amplify_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.amplifyBezier helper result
        """
        ...

    def amplify_bezier(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.amplifyBezier helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.amplify_bezier(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def amplify_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    @overload
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def amplify_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.amplifyEasing helper result
        """
        ...

    def amplify_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.amplifyEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.amplify_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def bezier_value(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    @overload
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def bezier_value(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.bezierValue helper result
        """
        ...

    def bezier_value(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.bezierValue helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.bezier_value(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def blend_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    @overload
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def blend_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.blendEasing helper result
        """
        ...

    def blend_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.blendEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.blend_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The easing helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The easing helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The easing helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The easing helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def compose_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    @overload
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def compose_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.composeEasing helper result
        """
        ...

    def compose_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.composeEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.compose_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def mirror_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    @overload
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def mirror_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.mirrorEasing helper result
        """
        ...

    def mirror_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.mirrorEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.mirror_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def ping_pong_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    @overload
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def ping_pong_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.pingPongEasing helper result
        """
        ...

    def ping_pong_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.pingPongEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.ping_pong_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def remap_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    @overload
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def remap_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.remapEasing helper result
        """
        ...

    def remap_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.remapEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.remap_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def repeat_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    @overload
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def repeat_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.repeatEasing helper result
        """
        ...

    def repeat_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.repeatEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.repeat_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def reverse_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    @overload
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def reverse_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.reverseEasing helper result
        """
        ...

    def reverse_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.reverseEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.reverse_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def sample_bezier(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    @overload
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def sample_bezier(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.sampleBezier helper result
        """
        ...

    def sample_bezier(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.sampleBezier helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.sample_bezier(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def sample_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    @overload
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def sample_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.sampleEasing helper result
        """
        ...

    def sample_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.sampleEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.sample_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def stagger_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    @overload
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def stagger_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.staggerEasing helper result
        """
        ...

    def stagger_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.staggerEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.stagger_easing(EasingHelperRequest(**to_kwargs(options))).value

    @overload
    def stretch_easing(self) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
            segments: The piecewise remap segments.
            step: The stagger step.
            t: The normalized time.
            to: The remap range end.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    @overload
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
    def stretch_easing(self, a: Optional[Easing], amount: Optional[float], b: Optional[Easing], count: Optional[int], easing: Optional[Easing], from: Optional[float], index: Optional[int], inner: Optional[Easing], outer: Optional[Easing], segments: Optional[List[EasingSegmentInput]], step: Optional[float], t: Optional[float], to: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """An easing helper's typed input.

        Args:
            a: The first easing for blendEasing.
            amount: The amplification amount.
            b: The second easing for blendEasing.
            count: The repeat/sample count.
            easing: The primary easing function.
            from: The remap range start.
            index: The stagger index.
            inner: The inner easing for composeEasing.
            outer: The outer easing for composeEasing.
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
        """An easing helper's typed input.

        Args:
            options: An easing helper's typed input.

        Returns:
            The Easing.stretchEasing helper result
        """
        ...

    def stretch_easing(self, *args: object, **kwargs: object) -> Any:
        """An easing helper's typed input.

        Returns:
            The Easing.stretchEasing helper result
        """
        options = args[0] if args and isinstance(args[0], EasingHelperOptions) else EasingHelperOptions(*args, **kwargs)
        return self._api.stretch_easing(EasingHelperRequest(**to_kwargs(options))).value
