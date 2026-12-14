from __future__ import annotations

from ...api.command_api import CommandAPI
from ...models.helper_request import HelperRequest
from ..options import HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Command:
    """The clean `Command` client."""

    def __init__(self, api: CommandAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Command)

    @overload
    def call(self, name: str) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The command helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The command helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The command helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The command helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value
