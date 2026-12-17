from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.procedural.procedural_api import ProceduralAPI
from osbtk.models.orientation.projection_context import ProjectionContext
from osbtk.models.api.procedural.sprite_generate_request import SpriteGenerateRequest
from osbtk.models.api.procedural.sprite_manifest_result import SpriteManifestResult
from osbtk.models.orientation.sprite_projection import SpriteProjection
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import SpriteGenerateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Procedural(ABC):
    """The stateless osb_client `Procedural` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Procedural` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ProceduralAPI:
        """Returns the generated `Procedural` API bound to the stateless native bridge."""
        return ProceduralAPI(cls._configuration())

    @overload
    @classmethod
    def generate(cls, anchor: List[float], bitmapSize: Vector2, context: ProjectionContext, outDir: str, projection: SpriteProjection, sourcePath: str) -> SpriteManifestResult:
        """Generate procedural sprite resources and return the manifest of written files.

        Args:
            anchor: The sprite anchor in local `0..1` space.
            bitmapSize: The source bitmap size.
            context: The projected sprite context.
            outDir: The output directory.
            projection: The subdivision strategy.
            sourcePath: The source sprite path.

        Returns:
            The generated sprite manifest
        """
        ...

    @overload
    @classmethod
    def generate(cls, options: SpriteGenerateOptions) -> SpriteManifestResult:
        """Generate procedural sprite resources and return the manifest of written files.

        Args:
            options: Generate procedural sprite resources and return the manifest of written files.

        Returns:
            The generated sprite manifest
        """
        ...

    @classmethod
    def generate(cls, *args: object, **kwargs: object) -> SpriteManifestResult:
        """Generate procedural sprite resources and return the manifest of written files.

        Returns:
            The generated sprite manifest
        """
        options = args[0] if args and isinstance(args[0], SpriteGenerateOptions) else SpriteGenerateOptions(*args, **kwargs)
        return ProceduralAPI(cls._configuration()).generate(SpriteGenerateRequest(**to_kwargs(options)))
