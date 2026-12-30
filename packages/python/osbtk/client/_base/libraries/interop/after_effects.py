from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.interop.after_effects_api import AfterEffectsAPI
from osbtk.models.api.interop.ae_build_aep_file_request import AeBuildAepFileRequest
from osbtk.models.api.interop.ae_build_aep_file_result import AeBuildAepFileResult
from osbtk.models.api.interop.ae_build_aep_request import AeBuildAepRequest
from osbtk.models.interop.ae_build_options import AeBuildOptions
from osbtk.models.interop.ae_document import AeDocument
from osbtk.models.interop.ae_document_format import AeDocumentFormat
from osbtk.models.api.interop.ae_document_parse_request import AeDocumentParseRequest
from osbtk.models.interop.ae_live_enrichment import AeLiveEnrichment
from osbtk.models.interop.ae_live_snapshot import AeLiveSnapshot
from osbtk.models.interop.ae_live_snapshot_export import AeLiveSnapshotExport
from osbtk.models.interop.ae_live_snapshot_options import AeLiveSnapshotOptions
from osbtk.models.api.interop.ae_parse_aep_request import AeParseAepRequest
from osbtk.models.api.interop.ae_parse_aepx_request import AeParseAepxRequest
from osbtk.models.api.interop.ae_parse_live_request import AeParseLiveRequest
from osbtk.models.interop.ae_parse_options import AeParseOptions
from osbtk.models.interop.ae_project import AeProject
from osbtk.models.api.interop.ae_to_live_snapshot_request import AeToLiveSnapshotRequest
from osbtk.models.api.interop.ae_write_document_request import AeWriteDocumentRequest
from osbtk.models.api.interop.ae_write_result import AeWriteResult
from osbtk.models.interop.import_plan import ImportPlan
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.client.options import AeBuildAepFileOptions, AeBuildAepOptions, AeDocumentParseOptions, AeParseAepOptions, AeParseAepxOptions, AeParseLiveOptions, AeToLiveSnapshotOptions, AeWriteDocumentOptions, to_kwargs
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
    def build_aep(cls) -> AeDocument:
        """Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.

        Returns:
            The built lossless document
        """
        ...

    @overload
    @classmethod
    def build_aep(cls, options: Optional[AeBuildOptions]) -> AeDocument:
        """Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.

        Args:
            options: Build options.

        Returns:
            The built lossless document
        """
        ...

    @overload
    @classmethod
    def build_aep(cls, options: Optional[AeBuildOptions], *, plan: Optional[ImportPlan] = None, storyboard: Optional[Storyboard] = None) -> AeDocument:
        """Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.

        Args:
            options: Build options.

        Returns:
            The built lossless document
        """
        ...

    @overload
    @classmethod
    def build_aep(cls, options: AeBuildAepOptions) -> AeDocument:
        """Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.

        Args:
            options: `AfterEffects.buildAep`: build an executable `.aep` document from a storyboard or an import plan.

        Returns:
            The built lossless document
        """
        ...

    @classmethod
    def build_aep(cls, *args: object, **kwargs: object) -> AeDocument:
        """Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.

        Returns:
            The built lossless document
        """
        options = args[0] if args and isinstance(args[0], AeBuildAepOptions) else AeBuildAepOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).build_aep(AeBuildAepRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def build_aep_file(cls, path: str) -> AeBuildAepFileResult:
        """Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.

        Args:
            path: The `.aep` file to write. Missing parent folders are created.

        Returns:
            The written path, size and loss report
        """
        ...

    @overload
    @classmethod
    def build_aep_file(cls, path: str, *, options: Optional[AeBuildOptions] = None, plan: Optional[ImportPlan] = None, storyboard: Optional[Storyboard] = None) -> AeBuildAepFileResult:
        """Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.

        Args:
            path: The `.aep` file to write. Missing parent folders are created.

        Returns:
            The written path, size and loss report
        """
        ...

    @overload
    @classmethod
    def build_aep_file(cls, options: AeBuildAepFileOptions) -> AeBuildAepFileResult:
        """Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.

        Args:
            options: `AfterEffects.buildAepFile`: build an `.aep` from a storyboard or an import plan and write it to `path` in one call, without returning the document.

        Returns:
            The written path, size and loss report
        """
        ...

    @classmethod
    def build_aep_file(cls, *args: object, **kwargs: object) -> AeBuildAepFileResult:
        """Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.

        Returns:
            The written path, size and loss report
        """
        options = args[0] if args and isinstance(args[0], AeBuildAepFileOptions) else AeBuildAepFileOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).build_aep_file(AeBuildAepFileRequest(**to_kwargs(options)))

    @classmethod
    def clear_cache(cls) -> None:
        """Clear the shared memory and disk cache used by After Effects baking and generator caching.

        Returns:
            The cache was cleared
        """
        AfterEffectsAPI(cls._configuration()).clear_cache()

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
    def parse_document(cls) -> AeDocument:
        """Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.

        Returns:
            The lossless document
        """
        ...

    @overload
    @classmethod
    def parse_document(cls, bytes: Optional[List[int]]) -> AeDocument:
        """Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.

        Args:
            bytes: The file bytes.

        Returns:
            The lossless document
        """
        ...

    @overload
    @classmethod
    def parse_document(cls, bytes: Optional[List[int]], *, format: Optional[AeDocumentFormat] = None, path: Optional[str] = None) -> AeDocument:
        """Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.

        Args:
            bytes: The file bytes.

        Returns:
            The lossless document
        """
        ...

    @overload
    @classmethod
    def parse_document(cls, options: AeDocumentParseOptions) -> AeDocument:
        """Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.

        Args:
            options: `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.

        Returns:
            The lossless document
        """
        ...

    @classmethod
    def parse_document(cls, *args: object, **kwargs: object) -> AeDocument:
        """Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.

        Returns:
            The lossless document
        """
        options = args[0] if args and isinstance(args[0], AeDocumentParseOptions) else AeDocumentParseOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).parse_document(AeDocumentParseRequest(**to_kwargs(options)))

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
    def parse_live(cls, snapshot: AeLiveSnapshot, *, enrichment: Optional[AeLiveEnrichment] = None, options: Optional[AeParseOptions] = None) -> AeProject:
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

    @overload
    @classmethod
    def to_live_snapshot(cls) -> AeLiveSnapshotExport:
        """Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.

        Returns:
            The rows, the written compositions and the left-out layers
        """
        ...

    @overload
    @classmethod
    def to_live_snapshot(cls, bytes: Optional[List[int]]) -> AeLiveSnapshotExport:
        """Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.

        Args:
            bytes: The `.aep` file bytes (used when `project` is absent).

        Returns:
            The rows, the written compositions and the left-out layers
        """
        ...

    @overload
    @classmethod
    def to_live_snapshot(cls, bytes: Optional[List[int]], *, options: Optional[AeParseOptions] = None, path: Optional[str] = None, project: Optional[AeProject] = None, snapshot: Optional[AeLiveSnapshotOptions] = None) -> AeLiveSnapshotExport:
        """Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.

        Args:
            bytes: The `.aep` file bytes (used when `project` is absent).

        Returns:
            The rows, the written compositions and the left-out layers
        """
        ...

    @overload
    @classmethod
    def to_live_snapshot(cls, options: AeToLiveSnapshotOptions) -> AeLiveSnapshotExport:
        """Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.

        Args:
            options: `AfterEffects.toLiveSnapshot`: a project as live-extraction database rows.

        Returns:
            The rows, the written compositions and the left-out layers
        """
        ...

    @classmethod
    def to_live_snapshot(cls, *args: object, **kwargs: object) -> AeLiveSnapshotExport:
        """Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.

        Returns:
            The rows, the written compositions and the left-out layers
        """
        options = args[0] if args and isinstance(args[0], AeToLiveSnapshotOptions) else AeToLiveSnapshotOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).to_live_snapshot(AeToLiveSnapshotRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_aep(cls, document: AeDocument) -> AeWriteResult:
        """Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.

        Args:
            document: The document to serialise.

        Returns:
            The written bytes and loss report
        """
        ...

    @overload
    @classmethod
    def write_aep(cls, document: AeDocument, *, allowLosses: Optional[bool] = None, path: Optional[str] = None) -> AeWriteResult:
        """Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.

        Args:
            document: The document to serialise.

        Returns:
            The written bytes and loss report
        """
        ...

    @overload
    @classmethod
    def write_aep(cls, options: AeWriteDocumentOptions) -> AeWriteResult:
        """Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.

        Args:
            options: `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.

        Returns:
            The written bytes and loss report
        """
        ...

    @classmethod
    def write_aep(cls, *args: object, **kwargs: object) -> AeWriteResult:
        """Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.

        Returns:
            The written bytes and loss report
        """
        options = args[0] if args and isinstance(args[0], AeWriteDocumentOptions) else AeWriteDocumentOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).write_aep(AeWriteDocumentRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_aepx(cls, document: AeDocument) -> AeWriteResult:
        """Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.

        Args:
            document: The document to serialise.

        Returns:
            The written bytes and loss report
        """
        ...

    @overload
    @classmethod
    def write_aepx(cls, document: AeDocument, *, allowLosses: Optional[bool] = None, path: Optional[str] = None) -> AeWriteResult:
        """Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.

        Args:
            document: The document to serialise.

        Returns:
            The written bytes and loss report
        """
        ...

    @overload
    @classmethod
    def write_aepx(cls, options: AeWriteDocumentOptions) -> AeWriteResult:
        """Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.

        Args:
            options: `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.

        Returns:
            The written bytes and loss report
        """
        ...

    @classmethod
    def write_aepx(cls, *args: object, **kwargs: object) -> AeWriteResult:
        """Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.

        Returns:
            The written bytes and loss report
        """
        options = args[0] if args and isinstance(args[0], AeWriteDocumentOptions) else AeWriteDocumentOptions(*args, **kwargs)
        return AfterEffectsAPI(cls._configuration()).write_aepx(AeWriteDocumentRequest(**to_kwargs(options)))
