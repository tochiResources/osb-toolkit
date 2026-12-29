from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.interop.scriptgen_api import ScriptgenAPI
from osbtk.models.interop.ae_brew_script_options import AeBrewScriptOptions
from osbtk.models.interop.ae_project import AeProject
from osbtk.models.interop.ae_storyboard_options import AeStoryboardOptions
from osbtk.models.storyboard.generate_options import GenerateOptions
from osbtk.models.interop.generated_file import GeneratedFile
from osbtk.models.interop.generated_files import GeneratedFiles
from osbtk.models.api.interop.scriptgen_ae_brew_request import ScriptgenAeBrewRequest
from osbtk.models.api.interop.scriptgen_sdk_request import ScriptgenSdkRequest
from osbtk.models.api.interop.scriptgen_storybrew_request import ScriptgenStorybrewRequest
from osbtk.models.interop.sdk_language import SdkLanguage
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.interop.storybrew_script_options import StorybrewScriptOptions
from osbtk.client.options import ScriptgenAeBrewOptions, ScriptgenSdkOptions, ScriptgenStorybrewOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Scriptgen(ABC):
    """The stateless osb_client `Scriptgen` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Scriptgen` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ScriptgenAPI:
        """Returns the generated `Scriptgen` API bound to the stateless native bridge."""
        return ScriptgenAPI(cls._configuration())

    @overload
    @classmethod
    def aebrew(cls) -> GeneratedFiles:
        """Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def aebrew(cls, storyboard: Optional[Storyboard]) -> GeneratedFiles:
        """Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.

        Args:
            storyboard: The storyboard to mirror.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def aebrew(cls, storyboard: Optional[Storyboard], options: Optional[AeBrewScriptOptions]) -> GeneratedFiles:
        """Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.

        Args:
            storyboard: The storyboard to mirror.
            options: The script options.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def aebrew(cls, storyboard: Optional[Storyboard], options: Optional[AeBrewScriptOptions], *, bake: Optional[AeStoryboardOptions] = None, generate: Optional[GenerateOptions] = None, project: Optional[AeProject] = None) -> GeneratedFiles:
        """Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.

        Args:
            storyboard: The storyboard to mirror.
            options: The script options.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def aebrew(cls, options: ScriptgenAeBrewOptions) -> GeneratedFiles:
        """Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.

        Args:
            options: `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.

        Returns:
            The files
        """
        ...

    @classmethod
    def aebrew(cls, *args: object, **kwargs: object) -> GeneratedFiles:
        """Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.

        Returns:
            The files
        """
        options = args[0] if args and isinstance(args[0], ScriptgenAeBrewOptions) else ScriptgenAeBrewOptions(*args, **kwargs)
        return ScriptgenAPI(cls._configuration()).aebrew(ScriptgenAeBrewRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def sdk(cls, project: AeProject) -> GeneratedFile:
        """Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.

        Args:
            project: The After Effects project.

        Returns:
            The file
        """
        ...

    @overload
    @classmethod
    def sdk(cls, project: AeProject, language: Optional[SdkLanguage]) -> GeneratedFile:
        """Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.

        Args:
            project: The After Effects project.
            language: The language to emit.

        Returns:
            The file
        """
        ...

    @overload
    @classmethod
    def sdk(cls, project: AeProject, language: Optional[SdkLanguage], module: Optional[str]) -> GeneratedFile:
        """Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.

        Args:
            project: The After Effects project.
            language: The language to emit.
            module: The module (class/constant) name (`AeProject` by default).

        Returns:
            The file
        """
        ...

    @overload
    @classmethod
    def sdk(cls, options: ScriptgenSdkOptions) -> GeneratedFile:
        """Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.

        Args:
            options: `Scriptgen.sdk`.

        Returns:
            The file
        """
        ...

    @classmethod
    def sdk(cls, *args: object, **kwargs: object) -> GeneratedFile:
        """Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.

        Returns:
            The file
        """
        options = args[0] if args and isinstance(args[0], ScriptgenSdkOptions) else ScriptgenSdkOptions(*args, **kwargs)
        return ScriptgenAPI(cls._configuration()).sdk(ScriptgenSdkRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def storybrew(cls) -> GeneratedFiles:
        """Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def storybrew(cls, storyboard: Optional[Storyboard]) -> GeneratedFiles:
        """Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.

        Args:
            storyboard: The storyboard to mirror.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def storybrew(cls, storyboard: Optional[Storyboard], options: Optional[StorybrewScriptOptions]) -> GeneratedFiles:
        """Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.

        Args:
            storyboard: The storyboard to mirror.
            options: The script options.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def storybrew(cls, storyboard: Optional[Storyboard], options: Optional[StorybrewScriptOptions], *, bake: Optional[AeStoryboardOptions] = None, generate: Optional[GenerateOptions] = None, project: Optional[AeProject] = None) -> GeneratedFiles:
        """Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.

        Args:
            storyboard: The storyboard to mirror.
            options: The script options.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def storybrew(cls, options: ScriptgenStorybrewOptions) -> GeneratedFiles:
        """Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.

        Args:
            options: `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard` composition) or from baking `project` (one source file per composition).

        Returns:
            The files
        """
        ...

    @classmethod
    def storybrew(cls, *args: object, **kwargs: object) -> GeneratedFiles:
        """Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.

        Returns:
            The files
        """
        options = args[0] if args and isinstance(args[0], ScriptgenStorybrewOptions) else ScriptgenStorybrewOptions(*args, **kwargs)
        return ScriptgenAPI(cls._configuration()).storybrew(ScriptgenStorybrewRequest(**to_kwargs(options)))
