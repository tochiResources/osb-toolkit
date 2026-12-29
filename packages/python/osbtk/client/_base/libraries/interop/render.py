from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.interop.render_api import RenderAPI
from osbtk.models.interop.ae_project import AeProject
from osbtk.models.interop.bake_plan import BakePlan
from osbtk.models.interop.bake_plan_options import BakePlanOptions
from osbtk.models.api.interop.render_plan_bakes_request import RenderPlanBakesRequest
from osbtk.client.options import RenderPlanBakesOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Render(ABC):
    """The stateless osb_client `Render` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Render` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> RenderAPI:
        """Returns the generated `Render` API bound to the stateless native bridge."""
        return RenderAPI(cls._configuration())

    @overload
    @classmethod
    def plan_bakes(cls, project: AeProject) -> BakePlan:
        """Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.

        Args:
            project: The After Effects project.

        Returns:
            The plan
        """
        ...

    @overload
    @classmethod
    def plan_bakes(cls, project: AeProject, *, options: Optional[BakePlanOptions] = None) -> BakePlan:
        """Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.

        Args:
            project: The After Effects project.

        Returns:
            The plan
        """
        ...

    @overload
    @classmethod
    def plan_bakes(cls, options: RenderPlanBakesOptions) -> BakePlan:
        """Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.

        Args:
            options: `Render.planBakes`.

        Returns:
            The plan
        """
        ...

    @classmethod
    def plan_bakes(cls, *args: object, **kwargs: object) -> BakePlan:
        """Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.

        Returns:
            The plan
        """
        options = args[0] if args and isinstance(args[0], RenderPlanBakesOptions) else RenderPlanBakesOptions(*args, **kwargs)
        return RenderAPI(cls._configuration()).plan_bakes(RenderPlanBakesRequest(**to_kwargs(options)))
