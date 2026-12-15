from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.helpers_api import HelpersAPI
from ....models.helper_request import HelperRequest
from ....models.storyboard_command import StoryboardCommand
from ....client_support import Disposable
from ...options import HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Helpers(Disposable, ABC):
    """The osb_client `Helpers` abstract base client."""

    def __init__(self, api: HelpersAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api
        self._client_closed = False
        self._client_lease = None

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Helpers":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a shared motion-graphics helper by name with a raw input object.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a shared motion-graphics helper by name with a raw input object.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a shared motion-graphics helper by name with a raw input object.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a shared motion-graphics helper by name with a raw input object.

        Returns:
            The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def commands(self, name: str) -> List[StoryboardCommand]:
        """Dispatch a storyboard command helper such as select, shift or merge by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The transformed command list
        """
        ...

    @overload
    def commands(self, name: str, input: Optional[Any]) -> List[StoryboardCommand]:
        """Dispatch a storyboard command helper such as select, shift or merge by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The transformed command list
        """
        ...

    @overload
    def commands(self, options: HelperOptions) -> List[StoryboardCommand]:
        """Dispatch a storyboard command helper such as select, shift or merge by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The transformed command list
        """
        ...

    def commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Dispatch a storyboard command helper such as select, shift or merge by name.

        Returns:
            The transformed command list
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.commands(HelperRequest(**to_kwargs(options))).value

    @overload
    def keyframes(self, name: str) -> Any:
        """Dispatch a keyframe channel helper such as flatten, scale or align by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    @overload
    def keyframes(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a keyframe channel helper such as flatten, scale or align by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    @overload
    def keyframes(self, options: HelperOptions) -> Any:
        """Dispatch a keyframe channel helper such as flatten, scale or align by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    def keyframes(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a keyframe channel helper such as flatten, scale or align by name.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.keyframes(HelperRequest(**to_kwargs(options))).value
