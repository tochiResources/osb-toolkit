from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.optimize.optimize_api import OptimizeAPI
from osbtk.models.keyframe.channel_keyframe import ChannelKeyframe
from osbtk.models.storyboard.command_sampling import CommandSampling
from osbtk.models.easing.easing_bake import EasingBake
from osbtk.models.io.export_settings import ExportSettings
from osbtk.models.optimize.keyframe_sampling import KeyframeSampling
from osbtk.models.api.optimize.keyframes_result import KeyframesResult
from osbtk.models.storyboard.motion_smoothing import MotionSmoothing
from osbtk.models.optimize.optimize_options import OptimizeOptions
from osbtk.models.api.optimize.optimize_osu_request import OptimizeOsuRequest
from osbtk.models.api.optimize.optimize_osu_result import OptimizeOsuResult
from osbtk.models.api.optimize.optimize_reduce_commands_request import OptimizeReduceCommandsRequest
from osbtk.models.api.optimize.optimize_reduce_commands_result import OptimizeReduceCommandsResult
from osbtk.models.api.optimize.optimize_reduce_keyframes_request import OptimizeReduceKeyframesRequest
from osbtk.models.api.optimize.optimize_request import OptimizeRequest
from osbtk.models.api.optimize.optimize_result import OptimizeResult
from osbtk.models.api.optimize.optimize_smooth_keyframes_request import OptimizeSmoothKeyframesRequest
from osbtk.models.api.optimize.optimize_storyboard_request import OptimizeStoryboardRequest
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.client.options import OptimizeOsuOptions, OptimizeReduceCommandsOptions, OptimizeReduceKeyframesOptions, OptimizeRequestOptions, OptimizeSmoothKeyframesOptions, OptimizeStoryboardOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Optimize(ABC):
    """The stateless osb_client `Optimize` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Optimize` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> OptimizeAPI:
        """Returns the generated `Optimize` API bound to the stateless native bridge."""
        return OptimizeAPI(cls._configuration())

    @overload
    @classmethod
    def optimize_osb(cls, text: str, options: OptimizeOptions) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Args:
            text: The `.osb` storyboard text.
            options: The optimization options.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_osb(cls, text: str, options: OptimizeOptions, *, exportSettings: Optional[ExportSettings] = None) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Args:
            text: The `.osb` storyboard text.
            options: The optimization options.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_osb(cls, options: OptimizeRequestOptions) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Args:
            options: An `.osb` optimization request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @classmethod
    def optimize_osb(cls, *args: object, **kwargs: object) -> OptimizeResult:
        """Optimize .osb storyboard text and return the rewritten text with statistics.

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeRequestOptions) else OptimizeRequestOptions(*args, **kwargs)
        return OptimizeAPI(cls._configuration()).optimize_osb(OptimizeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def optimize_osu(cls, text: str) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Args:
            text: The `.osu` beatmap text.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_osu(cls, options: OptimizeOsuOptions) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Args:
            options: An `.osu` optimization request.

        Returns:
            The optimized `.osu` text and stats
        """
        ...

    @classmethod
    def optimize_osu(cls, *args: object, **kwargs: object) -> OptimizeOsuResult:
        """Remove duplicate or unnecessary timing points from .osu text and return statistics.

        Returns:
            The optimized `.osu` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeOsuOptions) else OptimizeOsuOptions(*args, **kwargs)
        return OptimizeAPI(cls._configuration()).optimize_osu(OptimizeOsuRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def optimize_storyboard(cls, storyboard: Storyboard, options: OptimizeOptions) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Args:
            storyboard: The storyboard model (`Generator.storyboard` shape).
            options: The optimization options.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_storyboard(cls, storyboard: Storyboard, options: OptimizeOptions, *, exportSettings: Optional[ExportSettings] = None) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Args:
            storyboard: The storyboard model (`Generator.storyboard` shape).
            options: The optimization options.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @overload
    @classmethod
    def optimize_storyboard(cls, options: OptimizeStoryboardOptions) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Args:
            options: A live-model optimization/export request.

        Returns:
            The optimized `.osb` text and stats
        """
        ...

    @classmethod
    def optimize_storyboard(cls, *args: object, **kwargs: object) -> OptimizeResult:
        """Optimize a storyboard model and return the rewritten .osb text with statistics.

        Returns:
            The optimized `.osb` text and stats
        """
        options = args[0] if args and isinstance(args[0], OptimizeStoryboardOptions) else OptimizeStoryboardOptions(*args, **kwargs)
        return OptimizeAPI(cls._configuration()).optimize_storyboard(OptimizeStoryboardRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def reduce_commands(cls) -> OptimizeReduceCommandsResult:
        """Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.

        Returns:
            The reduced storyboard and counts
        """
        ...

    @overload
    @classmethod
    def reduce_commands(cls, storyboard: Optional[Storyboard]) -> OptimizeReduceCommandsResult:
        """Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.

        Args:
            storyboard: The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.

        Returns:
            The reduced storyboard and counts
        """
        ...

    @overload
    @classmethod
    def reduce_commands(cls, storyboard: Optional[Storyboard], sampling: Optional[CommandSampling]) -> OptimizeReduceCommandsResult:
        """Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.

        Args:
            storyboard: The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.
            sampling: The per-kind sampling (the generate defaults when absent).

        Returns:
            The reduced storyboard and counts
        """
        ...

    @overload
    @classmethod
    def reduce_commands(cls, storyboard: Optional[Storyboard], sampling: Optional[CommandSampling], timeStep: Optional[float]) -> OptimizeReduceCommandsResult:
        """Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.

        Args:
            storyboard: The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.
            sampling: The per-kind sampling (the generate defaults when absent).
            timeStep: The sample step in milliseconds when the sampling sets none (default `16`).

        Returns:
            The reduced storyboard and counts
        """
        ...

    @overload
    @classmethod
    def reduce_commands(cls, storyboard: Optional[Storyboard], sampling: Optional[CommandSampling], timeStep: Optional[float], *, detectLoops: Optional[bool] = None, easingBake: Optional[EasingBake] = None, exportSettings: Optional[ExportSettings] = None, text: Optional[str] = None) -> OptimizeReduceCommandsResult:
        """Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.

        Args:
            storyboard: The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.
            sampling: The per-kind sampling (the generate defaults when absent).
            timeStep: The sample step in milliseconds when the sampling sets none (default `16`).

        Returns:
            The reduced storyboard and counts
        """
        ...

    @overload
    @classmethod
    def reduce_commands(cls, options: OptimizeReduceCommandsOptions) -> OptimizeReduceCommandsResult:
        """Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.

        Args:
            options: `Optimize.reduceCommands`: resample and simplify an existing storyboard's commands with the generate sampling (per kind; loops and triggers kept).

        Returns:
            The reduced storyboard and counts
        """
        ...

    @classmethod
    def reduce_commands(cls, *args: object, **kwargs: object) -> OptimizeReduceCommandsResult:
        """Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.

        Returns:
            The reduced storyboard and counts
        """
        options = args[0] if args and isinstance(args[0], OptimizeReduceCommandsOptions) else OptimizeReduceCommandsOptions(*args, **kwargs)
        return OptimizeAPI(cls._configuration()).reduce_commands(OptimizeReduceCommandsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def reduce_keyframes(cls, keyframes: List[ChannelKeyframe]) -> KeyframesResult:
        """Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.

        Args:
            keyframes: The keyframes (any number of value components).

        Returns:
            The reduced keyframes
        """
        ...

    @overload
    @classmethod
    def reduce_keyframes(cls, keyframes: List[ChannelKeyframe], *, easingBake: Optional[EasingBake] = None, sampling: Optional[KeyframeSampling] = None) -> KeyframesResult:
        """Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.

        Args:
            keyframes: The keyframes (any number of value components).

        Returns:
            The reduced keyframes
        """
        ...

    @overload
    @classmethod
    def reduce_keyframes(cls, options: OptimizeReduceKeyframesOptions) -> KeyframesResult:
        """Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.

        Args:
            options: `Optimize.reduceKeyframes`: simplify a keyframe list on its own.

        Returns:
            The reduced keyframes
        """
        ...

    @classmethod
    def reduce_keyframes(cls, *args: object, **kwargs: object) -> KeyframesResult:
        """Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.

        Returns:
            The reduced keyframes
        """
        options = args[0] if args and isinstance(args[0], OptimizeReduceKeyframesOptions) else OptimizeReduceKeyframesOptions(*args, **kwargs)
        return OptimizeAPI(cls._configuration()).reduce_keyframes(OptimizeReduceKeyframesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def smooth_keyframes(cls, keyframes: List[ChannelKeyframe]) -> KeyframesResult:
        """Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.

        Args:
            keyframes: The keyframes (any number of value components).

        Returns:
            The smoothed keyframes
        """
        ...

    @overload
    @classmethod
    def smooth_keyframes(cls, keyframes: List[ChannelKeyframe], *, easingBake: Optional[EasingBake] = None, smoothing: Optional[MotionSmoothing] = None) -> KeyframesResult:
        """Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.

        Args:
            keyframes: The keyframes (any number of value components).

        Returns:
            The smoothed keyframes
        """
        ...

    @overload
    @classmethod
    def smooth_keyframes(cls, options: OptimizeSmoothKeyframesOptions) -> KeyframesResult:
        """Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.

        Args:
            options: `Optimize.smoothKeyframes`: remove jitter from a keyframe list without reducing it.

        Returns:
            The smoothed keyframes
        """
        ...

    @classmethod
    def smooth_keyframes(cls, *args: object, **kwargs: object) -> KeyframesResult:
        """Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.

        Returns:
            The smoothed keyframes
        """
        options = args[0] if args and isinstance(args[0], OptimizeSmoothKeyframesOptions) else OptimizeSmoothKeyframesOptions(*args, **kwargs)
        return OptimizeAPI(cls._configuration()).smooth_keyframes(OptimizeSmoothKeyframesRequest(**to_kwargs(options)))
