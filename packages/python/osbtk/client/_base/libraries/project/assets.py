from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.project.assets_api import AssetsAPI
from osbtk.models.project.asset_copy_entry import AssetCopyEntry
from osbtk.models.project.asset_copy_plan import AssetCopyPlan
from osbtk.models.api.project.asset_copy_plan_request import AssetCopyPlanRequest
from osbtk.models.api.project.asset_copy_request import AssetCopyRequest
from osbtk.models.project.asset_manifest import AssetManifest
from osbtk.models.project.asset_manifest_entry import AssetManifestEntry
from osbtk.models.api.project.asset_manifest_request import AssetManifestRequest
from osbtk.models.project.asset_source import AssetSource
from osbtk.models.api.core.int_result import IntResult
from osbtk.client.options import AssetCopyOptions, AssetCopyPlanOptions, AssetManifestOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Assets(ABC):
    """The stateless osb_client `Assets` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Assets` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> AssetsAPI:
        """Returns the generated `Assets` API bound to the stateless native bridge."""
        return AssetsAPI(cls._configuration())

    @overload
    @classmethod
    def copy(cls, entries: List[AssetCopyEntry]) -> IntResult:
        """Run a copy plan, creating target folders. Returns the number of files copied.

        Args:
            entries: The copies to run (from `Assets.copyPlan`).

        Returns:
            The number of files copied
        """
        ...

    @overload
    @classmethod
    def copy(cls, options: AssetCopyOptions) -> IntResult:
        """Run a copy plan, creating target folders. Returns the number of files copied.

        Args:
            options: `Assets.copy`.

        Returns:
            The number of files copied
        """
        ...

    @classmethod
    def copy(cls, *args: object, **kwargs: object) -> IntResult:
        """Run a copy plan, creating target folders. Returns the number of files copied.

        Returns:
            The number of files copied
        """
        options = args[0] if args and isinstance(args[0], AssetCopyOptions) else AssetCopyOptions(*args, **kwargs)
        return AssetsAPI(cls._configuration()).copy(AssetCopyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def copy_plan(cls, entries: List[AssetManifestEntry], projectRoot: str, mapsetRoot: str) -> AssetCopyPlan:
        """Resolve a manifest into absolute copies from the project root to the mapset root.

        Args:
            entries: The manifest entries.
            projectRoot: The absolute project root.
            mapsetRoot: The absolute mapset root.

        Returns:
            The copies
        """
        ...

    @overload
    @classmethod
    def copy_plan(cls, options: AssetCopyPlanOptions) -> AssetCopyPlan:
        """Resolve a manifest into absolute copies from the project root to the mapset root.

        Args:
            options: `Assets.copyPlan`.

        Returns:
            The copies
        """
        ...

    @classmethod
    def copy_plan(cls, *args: object, **kwargs: object) -> AssetCopyPlan:
        """Resolve a manifest into absolute copies from the project root to the mapset root.

        Returns:
            The copies
        """
        options = args[0] if args and isinstance(args[0], AssetCopyPlanOptions) else AssetCopyPlanOptions(*args, **kwargs)
        return AssetsAPI(cls._configuration()).copy_plan(AssetCopyPlanRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def manifest(cls, assets: List[AssetSource]) -> AssetManifest:
        """Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.

        Args:
            assets: The project assets.

        Returns:
            The manifest
        """
        ...

    @overload
    @classmethod
    def manifest(cls, assets: List[AssetSource], *, sbPrefix: Optional[str] = None) -> AssetManifest:
        """Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.

        Args:
            assets: The project assets.

        Returns:
            The manifest
        """
        ...

    @overload
    @classmethod
    def manifest(cls, options: AssetManifestOptions) -> AssetManifest:
        """Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.

        Args:
            options: `Assets.manifest`.

        Returns:
            The manifest
        """
        ...

    @classmethod
    def manifest(cls, *args: object, **kwargs: object) -> AssetManifest:
        """Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.

        Returns:
            The manifest
        """
        options = args[0] if args and isinstance(args[0], AssetManifestOptions) else AssetManifestOptions(*args, **kwargs)
        return AssetsAPI(cls._configuration()).manifest(AssetManifestRequest(**to_kwargs(options)))
