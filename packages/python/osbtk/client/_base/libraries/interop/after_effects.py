from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.interop.after_effects_api import AfterEffectsAPI
from osbtk.models.interop.ae_live_snapshot import AeLiveSnapshot
from osbtk.models.api.interop.ae_parse_aep_request import AeParseAepRequest
from osbtk.models.api.interop.ae_parse_aepx_request import AeParseAepxRequest
from osbtk.models.api.interop.ae_parse_live_request import AeParseLiveRequest
from osbtk.models.interop.ae_parse_options import AeParseOptions
from osbtk.models.interop.ae_project import AeProject
from osbtk.client.options import AeParseAepOptions, AeParseAepxOptions, AeParseLiveOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class AfterEffects(ABC):
    """The stateless osb_client `AfterEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `AfterEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> AfterEffectsAPI:
        """Returns the generated `AfterEffects` API bound to the stateless native bridge."""
        return AfterEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def parse_aep(cls) -> AeProject:
        """Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def parse_aep(cls, bytes: Optional[List[int]]) -> AeProject:
        """Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.

        Args:
            bytes: The `.aep` file bytes.

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def parse_aep(cls, bytes: Optional[List[int]], *, options: Optional[AeParseOptions] = None, path: Optional[str] = None) -> AeProject:
        """Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.

        Args:
            bytes: The `.aep` file bytes.

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def parse_aep(cls, options: AeParseAepOptions) -> AeProject:
        """Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.

        Args:
            options: `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.

        Returns:
            The project
        """
        ...

    @classmethod
    def parse_aep(cls, *args: object, **kwargs: object) -> AeProject:
        """Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.

        Returns:
            The project
        """
        options = args[0] if args and isinstance(args[0], AeParseAepOptions) else AeParseAepOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).parse_aep(AeParseAepRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_aepx(cls) -> AeProject:
        """Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def parse_aepx(cls, options: Optional[AeParseOptions]) -> AeProject:
        """Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.

        Args:
            options: How keyframes are parsed (custom easing intensity, ...).

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def parse_aepx(cls, options: Optional[AeParseOptions], *, path: Optional[str] = None, text: Optional[str] = None) -> AeProject:
        """Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.

        Args:
            options: How keyframes are parsed (custom easing intensity, ...).

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def parse_aepx(cls, options: AeParseAepxOptions) -> AeProject:
        """Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.

        Args:
            options: `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.

        Returns:
            The project
        """
        ...

    @classmethod
    def parse_aepx(cls, *args: object, **kwargs: object) -> AeProject:
        """Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.

        Returns:
            The project
        """
        options = args[0] if args and isinstance(args[0], AeParseAepxOptions) else AeParseAepxOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).parse_aepx(AeParseAepxRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_live(cls, snapshot: AeLiveSnapshot) -> AeProject:
        """Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).

        Args:
            snapshot: The rows (from `Project.snapshotAe` or a live extraction).

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def parse_live(cls, snapshot: AeLiveSnapshot, *, options: Optional[AeParseOptions] = None) -> AeProject:
        """Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).

        Args:
            snapshot: The rows (from `Project.snapshotAe` or a live extraction).

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def parse_live(cls, options: AeParseLiveOptions) -> AeProject:
        """Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).

        Args:
            options: `AfterEffects.parseLive`: the live-extraction rows of a project database.

        Returns:
            The project
        """
        ...

    @classmethod
    def parse_live(cls, *args: object, **kwargs: object) -> AeProject:
        """Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).

        Returns:
            The project
        """
        options = args[0] if args and isinstance(args[0], AeParseLiveOptions) else AeParseLiveOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).parse_live(AeParseLiveRequest(**to_kwargs(options)))
