from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.helpers_api import HelpersAPI
from osbtk.models.api.core.helper_request import HelperRequest
from osbtk.models.command.storyboard_command import StoryboardCommand
from osbtk.client.options import HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Helpers(ABC):
    """The stateless osb_client `Helpers` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Helpers` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> HelpersAPI:
        """Returns the generated `Helpers` API bound to the stateless native bridge."""
        return HelpersAPI(cls._configuration())

    @overload
    @classmethod
    def call(cls, name: str) -> Any:
        """Dispatch a shared motion-graphics helper by name with a raw input object.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
        """
        ...

    @overload
    @classmethod
    def call(cls, name: str, input: Optional[Any]) -> Any:
        """Dispatch a shared motion-graphics helper by name with a raw input object.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
        """
        ...

    @overload
    @classmethod
    def call(cls, options: HelperOptions) -> Any:
        """Dispatch a shared motion-graphics helper by name with a raw input object.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
        """
        ...

    @classmethod
    def call(cls, *args: object, **kwargs: object) -> Any:
        """Dispatch a shared motion-graphics helper by name with a raw input object.

        Returns:
            The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return HelpersAPI(cls._configuration()).call(HelperRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def commands(cls, name: str) -> List[StoryboardCommand]:
        """Dispatch a storyboard command helper such as select, shift or merge by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The transformed command list
        """
        ...

    @overload
    @classmethod
    def commands(cls, name: str, input: Optional[Any]) -> List[StoryboardCommand]:
        """Dispatch a storyboard command helper such as select, shift or merge by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The transformed command list
        """
        ...

    @overload
    @classmethod
    def commands(cls, options: HelperOptions) -> List[StoryboardCommand]:
        """Dispatch a storyboard command helper such as select, shift or merge by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The transformed command list
        """
        ...

    @classmethod
    def commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Dispatch a storyboard command helper such as select, shift or merge by name.

        Returns:
            The transformed command list
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return HelpersAPI(cls._configuration()).commands(HelperRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def keyframes(cls, name: str) -> Any:
        """Dispatch a keyframe channel helper such as flatten, scale or align by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    @overload
    @classmethod
    def keyframes(cls, name: str, input: Optional[Any]) -> Any:
        """Dispatch a keyframe channel helper such as flatten, scale or align by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    @overload
    @classmethod
    def keyframes(cls, options: HelperOptions) -> Any:
        """Dispatch a keyframe channel helper such as flatten, scale or align by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    @classmethod
    def keyframes(cls, *args: object, **kwargs: object) -> Any:
        """Dispatch a keyframe channel helper such as flatten, scale or align by name.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return HelpersAPI(cls._configuration()).keyframes(HelperRequest(**to_kwargs(options))).value
