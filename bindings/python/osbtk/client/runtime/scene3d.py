from __future__ import annotations

from ...api.scene3d_api import Scene3dAPI
from ...models.baked_storyboard import BakedStoryboard
from ...models.scene3d_generate_request import Scene3dGenerateRequest
from ...models.scene3d_input import Scene3dInput
from ..options import Scene3dGenerateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Scene3d:
    """The clean `Scene3d` client."""

    def __init__(self, api: Scene3dAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Scene3d)

    @overload
    def generate(self, input: Scene3dInput) -> BakedStoryboard:
        """A `Scene3d.generate` request: a plain 3D scene.

        Args:
            input: The 3D scene.

        Returns:
            Baked command spans
        """
        ...

    @overload
    def generate(self, options: Scene3dGenerateOptions) -> BakedStoryboard:
        """A `Scene3d.generate` request: a plain 3D scene.

        Args:
            options: A `Scene3d.generate` request: a plain 3D scene.

        Returns:
            Baked command spans
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> BakedStoryboard:
        """A `Scene3d.generate` request: a plain 3D scene.

        Returns:
            Baked command spans
        """
        options = args[0] if args and isinstance(args[0], Scene3dGenerateOptions) else Scene3dGenerateOptions(*args, **kwargs)
        return self._api.generate(Scene3dGenerateRequest(**to_kwargs(options)))
