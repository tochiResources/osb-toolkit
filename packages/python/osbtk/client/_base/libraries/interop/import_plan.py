from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.interop.import_plan_api import ImportPlanAPI
from osbtk.models.api.interop.ae_bake_result import AeBakeResult
from osbtk.models.interop.ae_live_snapshot import AeLiveSnapshot
from osbtk.models.interop.ae_project import AeProject
from osbtk.models.interop.ae_storyboard_options import AeStoryboardOptions
from osbtk.models.io.export_settings import ExportSettings
from osbtk.models.storyboard.generate_options import GenerateOptions
from osbtk.models.interop.import_estimate import ImportEstimate
from osbtk.models.interop.import_plan import ImportPlan
from osbtk.models.api.interop.import_plan_base_name_request import ImportPlanBaseNameRequest
from osbtk.models.api.interop.import_plan_create_request import ImportPlanCreateRequest
from osbtk.models.api.interop.import_plan_estimate_request import ImportPlanEstimateRequest
from osbtk.models.api.interop.import_plan_from_ae_project_request import ImportPlanFromAeProjectRequest
from osbtk.models.interop.import_plan_options import ImportPlanOptions
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.client.options import ImportPlanBaseNameOptions, ImportPlanCreateOptions, ImportPlanEstimateOptions, ImportPlanFromAeProjectOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ImportPlan(ABC):
    """The stateless osb_client `ImportPlan` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ImportPlan` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ImportPlanAPI:
        """Returns the generated `ImportPlan` API bound to the stateless native bridge."""
        return ImportPlanAPI(cls._configuration())

    @overload
    @classmethod
    def bake_ae_project(cls) -> AeBakeResult:
        """Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.

        Returns:
            The storyboard and bake report
        """
        ...

    @overload
    @classmethod
    def bake_ae_project(cls, project: Optional[AeProject]) -> AeBakeResult:
        """Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.

        Args:
            project: The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.

        Returns:
            The storyboard and bake report
        """
        ...

    @overload
    @classmethod
    def bake_ae_project(cls, project: Optional[AeProject], options: Optional[AeStoryboardOptions]) -> AeBakeResult:
        """Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.

        Args:
            project: The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
            options: The baking options.

        Returns:
            The storyboard and bake report
        """
        ...

    @overload
    @classmethod
    def bake_ae_project(cls, project: Optional[AeProject], options: Optional[AeStoryboardOptions], generate: Optional[GenerateOptions]) -> AeBakeResult:
        """Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.

        Args:
            project: The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
            options: The baking options.
            generate: Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.

        Returns:
            The storyboard and bake report
        """
        ...

    @overload
    @classmethod
    def bake_ae_project(cls, project: Optional[AeProject], options: Optional[AeStoryboardOptions], generate: Optional[GenerateOptions], *, exportSettings: Optional[ExportSettings] = None, snapshot: Optional[AeLiveSnapshot] = None) -> AeBakeResult:
        """Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.

        Args:
            project: The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
            options: The baking options.
            generate: Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.

        Returns:
            The storyboard and bake report
        """
        ...

    @overload
    @classmethod
    def bake_ae_project(cls, options: ImportPlanFromAeProjectOptions) -> AeBakeResult:
        """Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.

        Args:
            options: `ImportPlan.fromAeProject`.

        Returns:
            The storyboard and bake report
        """
        ...

    @classmethod
    def bake_ae_project(cls, *args: object, **kwargs: object) -> AeBakeResult:
        """Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.

        Returns:
            The storyboard and bake report
        """
        options = args[0] if args and isinstance(args[0], ImportPlanFromAeProjectOptions) else ImportPlanFromAeProjectOptions(*args, **kwargs)
        return ImportPlanAPI(cls._configuration()).bake_ae_project(ImportPlanFromAeProjectRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def base_name(cls, mapset: str) -> str:
        """The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.

        Args:
            mapset: The mapset folder name (e.g. `37292 Chata - Remind`).

        Returns:
            The base name
        """
        ...

    @overload
    @classmethod
    def base_name(cls, mapset: str, *, artist: Optional[str] = None, title: Optional[str] = None) -> str:
        """The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.

        Args:
            mapset: The mapset folder name (e.g. `37292 Chata - Remind`).

        Returns:
            The base name
        """
        ...

    @overload
    @classmethod
    def base_name(cls, options: ImportPlanBaseNameOptions) -> str:
        """The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.

        Args:
            options: `ImportPlan.baseName`.

        Returns:
            The base name
        """
        ...

    @classmethod
    def base_name(cls, *args: object, **kwargs: object) -> str:
        """The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.

        Returns:
            The base name
        """
        options = args[0] if args and isinstance(args[0], ImportPlanBaseNameOptions) else ImportPlanBaseNameOptions(*args, **kwargs)
        return ImportPlanAPI(cls._configuration()).base_name(ImportPlanBaseNameRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def create(cls) -> ImportPlan:
        """Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.

        Returns:
            The import plan
        """
        ...

    @overload
    @classmethod
    def create(cls, storyboard: Optional[Storyboard]) -> ImportPlan:
        """Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.

        Args:
            storyboard: The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.

        Returns:
            The import plan
        """
        ...

    @overload
    @classmethod
    def create(cls, storyboard: Optional[Storyboard], options: Optional[ImportPlanOptions]) -> ImportPlan:
        """Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.

        Args:
            storyboard: The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.
            options: The plan options.

        Returns:
            The import plan
        """
        ...

    @overload
    @classmethod
    def create(cls, storyboard: Optional[Storyboard], options: Optional[ImportPlanOptions], *, text: Optional[str] = None) -> ImportPlan:
        """Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.

        Args:
            storyboard: The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.
            options: The plan options.

        Returns:
            The import plan
        """
        ...

    @overload
    @classmethod
    def create(cls, options: ImportPlanCreateOptions) -> ImportPlan:
        """Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.

        Args:
            options: `ImportPlan.create`.

        Returns:
            The import plan
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> ImportPlan:
        """Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.

        Returns:
            The import plan
        """
        options = args[0] if args and isinstance(args[0], ImportPlanCreateOptions) else ImportPlanCreateOptions(*args, **kwargs)
        return ImportPlanAPI(cls._configuration()).create(ImportPlanCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def estimate(cls, plan: ImportPlan) -> ImportEstimate:
        """Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.

        Args:
            plan: The plan to estimate.

        Returns:
            The estimate
        """
        ...

    @overload
    @classmethod
    def estimate(cls, plan: ImportPlan, *, maxLayersPerComp: Optional[int] = None) -> ImportEstimate:
        """Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.

        Args:
            plan: The plan to estimate.

        Returns:
            The estimate
        """
        ...

    @overload
    @classmethod
    def estimate(cls, options: ImportPlanEstimateOptions) -> ImportEstimate:
        """Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.

        Args:
            options: `ImportPlan.estimate`.

        Returns:
            The estimate
        """
        ...

    @classmethod
    def estimate(cls, *args: object, **kwargs: object) -> ImportEstimate:
        """Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.

        Returns:
            The estimate
        """
        options = args[0] if args and isinstance(args[0], ImportPlanEstimateOptions) else ImportPlanEstimateOptions(*args, **kwargs)
        return ImportPlanAPI(cls._configuration()).estimate(ImportPlanEstimateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def from_ae_project(cls) -> Storyboard:
        """Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).

        Returns:
            The storyboard
        """
        ...

    @overload
    @classmethod
    def from_ae_project(cls, project: Optional[AeProject]) -> Storyboard:
        """Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).

        Args:
            project: The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.

        Returns:
            The storyboard
        """
        ...

    @overload
    @classmethod
    def from_ae_project(cls, project: Optional[AeProject], options: Optional[AeStoryboardOptions]) -> Storyboard:
        """Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).

        Args:
            project: The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
            options: The baking options.

        Returns:
            The storyboard
        """
        ...

    @overload
    @classmethod
    def from_ae_project(cls, project: Optional[AeProject], options: Optional[AeStoryboardOptions], generate: Optional[GenerateOptions]) -> Storyboard:
        """Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).

        Args:
            project: The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
            options: The baking options.
            generate: Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.

        Returns:
            The storyboard
        """
        ...

    @overload
    @classmethod
    def from_ae_project(cls, project: Optional[AeProject], options: Optional[AeStoryboardOptions], generate: Optional[GenerateOptions], *, exportSettings: Optional[ExportSettings] = None, snapshot: Optional[AeLiveSnapshot] = None) -> Storyboard:
        """Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).

        Args:
            project: The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
            options: The baking options.
            generate: Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.

        Returns:
            The storyboard
        """
        ...

    @overload
    @classmethod
    def from_ae_project(cls, options: ImportPlanFromAeProjectOptions) -> Storyboard:
        """Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).

        Args:
            options: `ImportPlan.fromAeProject`.

        Returns:
            The storyboard
        """
        ...

    @classmethod
    def from_ae_project(cls, *args: object, **kwargs: object) -> Storyboard:
        """Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).

        Returns:
            The storyboard
        """
        options = args[0] if args and isinstance(args[0], ImportPlanFromAeProjectOptions) else ImportPlanFromAeProjectOptions(*args, **kwargs)
        return ImportPlanAPI(cls._configuration()).from_ae_project(ImportPlanFromAeProjectRequest(**to_kwargs(options)))
