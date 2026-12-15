from __future__ import annotations

from ...api.procedural_api import ProceduralAPI
from ...models.projection_context_input import ProjectionContextInput
from ...models.sprite_generate_request import SpriteGenerateRequest
from ...models.sprite_manifest_result import SpriteManifestResult
from ...models.sprite_projection_input import SpriteProjectionInput
from ...models.vector2 import Vector2
from ..options import SpriteGenerateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Procedural:
    """The osb_client `Procedural` client."""

    def __init__(self, api: ProceduralAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Procedural` client."""
        return isinstance(value, Procedural)

    @overload
    def generate(self, anchor: List[float], bitmapSize: Vector2, context: ProjectionContextInput, outDir: str, projection: SpriteProjectionInput, sourcePath: str) -> SpriteManifestResult:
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
    def generate(self, options: SpriteGenerateOptions) -> SpriteManifestResult:
        """Generate procedural sprite resources and return the manifest of written files.

        Args:
            options: Generate procedural sprite resources and return the manifest of written files.

        Returns:
            The generated sprite manifest
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> SpriteManifestResult:
        """Generate procedural sprite resources and return the manifest of written files.

        Returns:
            The generated sprite manifest
        """
        options = args[0] if args and isinstance(args[0], SpriteGenerateOptions) else SpriteGenerateOptions(*args, **kwargs)
        return self._api.generate(SpriteGenerateRequest(**to_kwargs(options)))
