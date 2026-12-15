from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.text_api import TextAPI
from ....models.glyph_atlas_input import GlyphAtlasInput
from ....models.node3d_input import Node3dInput
from ....models.text_layout_request import TextLayoutRequest
from ....models.text_layout_result import TextLayoutResult
from ....models.text_options_input import TextOptionsInput
from ....client_support import Disposable
from ...options import TextLayoutOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Text(Disposable, ABC):
    """The osb_client `Text` abstract base client."""

    def __init__(self, api: TextAPI) -> None:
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

    def __enter__(self) -> "Text":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def layout(self, atlas: GlyphAtlasInput, text: str) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Args:
            atlas: The glyph atlas.
            text: The text.

        Returns:
            The laid-out glyphs
        """
        ...

    @overload
    def layout(self, atlas: GlyphAtlasInput, text: str, layoutOptions: Optional[TextOptionsInput]) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Args:
            atlas: The glyph atlas.
            text: The text.
            layoutOptions: The layout options.

        Returns:
            The laid-out glyphs
        """
        ...

    @overload
    def layout(self, options: TextLayoutOptions) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Args:
            options: A text layout/plane request.

        Returns:
            The laid-out glyphs
        """
        ...

    def layout(self, *args: object, **kwargs: object) -> TextLayoutResult:
        """Lay out text against a bitmap glyph atlas and return positioned glyphs.

        Returns:
            The laid-out glyphs
        """
        options = args[0] if args and isinstance(args[0], TextLayoutOptions) else TextLayoutOptions(*args, **kwargs)
        return self._api.layout(TextLayoutRequest(**to_kwargs(options)))

    @overload
    def plane(self, atlas: GlyphAtlasInput, text: str) -> Node3dInput:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Args:
            atlas: The glyph atlas.
            text: The text.

        Returns:
            A text node ready for a scene
        """
        ...

    @overload
    def plane(self, atlas: GlyphAtlasInput, text: str, layoutOptions: Optional[TextOptionsInput]) -> Node3dInput:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Args:
            atlas: The glyph atlas.
            text: The text.
            layoutOptions: The layout options.

        Returns:
            A text node ready for a scene
        """
        ...

    @overload
    def plane(self, options: TextLayoutOptions) -> Node3dInput:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Args:
            options: A text layout/plane request.

        Returns:
            A text node ready for a scene
        """
        ...

    def plane(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D text node ready to add to a scene from laid-out glyphs.

        Returns:
            A text node ready for a scene
        """
        options = args[0] if args and isinstance(args[0], TextLayoutOptions) else TextLayoutOptions(*args, **kwargs)
        return self._api.plane(TextLayoutRequest(**to_kwargs(options)))
