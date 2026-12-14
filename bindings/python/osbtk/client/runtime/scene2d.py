from __future__ import annotations

from ...api.scene2d_api import Scene2dAPI
from ...models.scene2d_generate_request import Scene2dGenerateRequest
from ...models.scene2d_input import Scene2dInput
from ...models.storyboard import Storyboard
from ..options import Scene2dGenerateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Scene2d:
    """The clean `Scene2d` client."""

    def __init__(self, api: Scene2dAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Scene2d)

    @overload
    def generate(self, input: Scene2dInput) -> Storyboard:
        """A `Scene2d.generate` request: a plain 2D scene.

        Args:
            input: The 2D scene.

        Returns:
            The baked 2D storyboard
        """
        ...

    @overload
    def generate(self, options: Scene2dGenerateOptions) -> Storyboard:
        """A `Scene2d.generate` request: a plain 2D scene.

        Args:
            options: A `Scene2d.generate` request: a plain 2D scene.

        Returns:
            The baked 2D storyboard
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> Storyboard:
        """A `Scene2d.generate` request: a plain 2D scene.

        Returns:
            The baked 2D storyboard
        """
        options = args[0] if args and isinstance(args[0], Scene2dGenerateOptions) else Scene2dGenerateOptions(*args, **kwargs)
        return self._api.generate(Scene2dGenerateRequest(**to_kwargs(options)))
