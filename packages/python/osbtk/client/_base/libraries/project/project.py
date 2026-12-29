from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.project.project_api import ProjectAPI
from osbtk.models.interop.ae_live_snapshot import AeLiveSnapshot
from osbtk.models.project.archive_entry import ArchiveEntry
from osbtk.models.project.archive_file import ArchiveFile
from osbtk.models.project.project_archive import ProjectArchive
from osbtk.models.project.project_archive_entries import ProjectArchiveEntries
from osbtk.models.project.project_archive_listing import ProjectArchiveListing
from osbtk.models.api.project.project_bytes_request import ProjectBytesRequest
from osbtk.models.api.project.project_clear_data_request import ProjectClearDataRequest
from osbtk.models.api.project.project_clear_data_result import ProjectClearDataResult
from osbtk.models.api.project.project_folder_request import ProjectFolderRequest
from osbtk.models.project.project_info import ProjectInfo
from osbtk.models.project.project_manifest import ProjectManifest
from osbtk.models.api.project.project_manifest_request import ProjectManifestRequest
from osbtk.models.api.project.project_pack_folder_request import ProjectPackFolderRequest
from osbtk.models.api.project.project_pack_request import ProjectPackRequest
from osbtk.models.api.project.project_set_extension_request import ProjectSetExtensionRequest
from osbtk.models.api.project.project_unpack_folder_request import ProjectUnpackFolderRequest
from osbtk.models.api.text.text_request import TextRequest
from osbtk.client.options import ProjectBytesOptions, ProjectClearDataOptions, ProjectFolderOptions, ProjectManifestOptions, ProjectPackFolderOptions, ProjectPackOptions, ProjectSetExtensionOptions, ProjectUnpackFolderOptions, TextRequestOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Project(ABC):
    """The stateless osb_client `Project` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Project` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ProjectAPI:
        """Returns the generated `Project` API bound to the stateless native bridge."""
        return ProjectAPI(cls._configuration())

    @overload
    @classmethod
    def clear_data(cls, root: str) -> ProjectClearDataResult:
        """Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.

        Args:
            root: The project root.

        Returns:
            What was removed
        """
        ...

    @overload
    @classmethod
    def clear_data(cls, root: str, *, keep: Optional[List[str]] = None, manifestFile: Optional[str] = None) -> ProjectClearDataResult:
        """Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.

        Args:
            root: The project root.

        Returns:
            What was removed
        """
        ...

    @overload
    @classmethod
    def clear_data(cls, options: ProjectClearDataOptions) -> ProjectClearDataResult:
        """Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.

        Args:
            options: `Project.clearData`: a project folder and the tables whose rows stay.

        Returns:
            What was removed
        """
        ...

    @classmethod
    def clear_data(cls, *args: object, **kwargs: object) -> ProjectClearDataResult:
        """Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.

        Returns:
            What was removed
        """
        options = args[0] if args and isinstance(args[0], ProjectClearDataOptions) else ProjectClearDataOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).clear_data(ProjectClearDataRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def list(cls, bytes: List[int]) -> ProjectArchiveListing:
        """List a project archive's entries without extracting them.

        Args:
            bytes: The archive bytes.

        Returns:
            The entries
        """
        ...

    @overload
    @classmethod
    def list(cls, options: ProjectBytesOptions) -> ProjectArchiveListing:
        """List a project archive's entries without extracting them.

        Args:
            options: An archive's bytes.

        Returns:
            The entries
        """
        ...

    @classmethod
    def list(cls, *args: object, **kwargs: object) -> ProjectArchiveListing:
        """List a project archive's entries without extracting them.

        Returns:
            The entries
        """
        options = args[0] if args and isinstance(args[0], ProjectBytesOptions) else ProjectBytesOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).list(ProjectBytesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def open(cls, root: str) -> ProjectInfo:
        """Open a project folder: its manifest, asset files and whether its database exists.

        Args:
            root: The project root.

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def open(cls, root: str, *, manifestFile: Optional[str] = None) -> ProjectInfo:
        """Open a project folder: its manifest, asset files and whether its database exists.

        Args:
            root: The project root.

        Returns:
            The project
        """
        ...

    @overload
    @classmethod
    def open(cls, options: ProjectFolderOptions) -> ProjectInfo:
        """Open a project folder: its manifest, asset files and whether its database exists.

        Args:
            options: A project folder.

        Returns:
            The project
        """
        ...

    @classmethod
    def open(cls, *args: object, **kwargs: object) -> ProjectInfo:
        """Open a project folder: its manifest, asset files and whether its database exists.

        Returns:
            The project
        """
        options = args[0] if args and isinstance(args[0], ProjectFolderOptions) else ProjectFolderOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).open(ProjectFolderRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pack(cls, entries: List[ArchiveEntry]) -> ProjectArchive:
        """Pack files into a gzipped project archive.

        Args:
            entries: The files to archive.

        Returns:
            The archive
        """
        ...

    @overload
    @classmethod
    def pack(cls, entries: List[ArchiveEntry], *, level: Optional[int] = None) -> ProjectArchive:
        """Pack files into a gzipped project archive.

        Args:
            entries: The files to archive.

        Returns:
            The archive
        """
        ...

    @overload
    @classmethod
    def pack(cls, options: ProjectPackOptions) -> ProjectArchive:
        """Pack files into a gzipped project archive.

        Args:
            options: `Project.pack`: archive entries.

        Returns:
            The archive
        """
        ...

    @classmethod
    def pack(cls, *args: object, **kwargs: object) -> ProjectArchive:
        """Pack files into a gzipped project archive.

        Returns:
            The archive
        """
        options = args[0] if args and isinstance(args[0], ProjectPackOptions) else ProjectPackOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).pack(ProjectPackRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pack_folder(cls, root: str) -> ProjectArchive:
        """Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.

        Args:
            root: The project root.

        Returns:
            The archive
        """
        ...

    @overload
    @classmethod
    def pack_folder(cls, root: str, *, extraEntries: Optional[List[ArchiveEntry]] = None, extraFiles: Optional[List[ArchiveFile]] = None, level: Optional[int] = None, manifestFile: Optional[str] = None, output: Optional[str] = None) -> ProjectArchive:
        """Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.

        Args:
            root: The project root.

        Returns:
            The archive
        """
        ...

    @overload
    @classmethod
    def pack_folder(cls, options: ProjectPackFolderOptions) -> ProjectArchive:
        """Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.

        Args:
            options: `Project.packFolder`.

        Returns:
            The archive
        """
        ...

    @classmethod
    def pack_folder(cls, *args: object, **kwargs: object) -> ProjectArchive:
        """Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.

        Returns:
            The archive
        """
        options = args[0] if args and isinstance(args[0], ProjectPackFolderOptions) else ProjectPackFolderOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).pack_folder(ProjectPackFolderRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def parse_manifest(cls, text: str) -> ProjectManifest:
        """Parse project manifest YAML; unknown fields are kept verbatim.

        Args:
            text: The text payload.

        Returns:
            The manifest
        """
        ...

    @overload
    @classmethod
    def parse_manifest(cls, options: TextRequestOptions) -> ProjectManifest:
        """Parse project manifest YAML; unknown fields are kept verbatim.

        Args:
            options: A request carrying a block of text (an effect script, `.osu` or `.osb`).

        Returns:
            The manifest
        """
        ...

    @classmethod
    def parse_manifest(cls, *args: object, **kwargs: object) -> ProjectManifest:
        """Parse project manifest YAML; unknown fields are kept verbatim.

        Returns:
            The manifest
        """
        options = args[0] if args and isinstance(args[0], TextRequestOptions) else TextRequestOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).parse_manifest(TextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def set_extension(cls, manifest: ProjectManifest, adapterId: str, value: Any) -> ProjectManifest:
        """Set (or with `null` remove) an adapter's data in a manifest's `extensions`.

        Args:
            manifest: The manifest.
            adapterId: The adapter id.
            value: The adapter's data (`null` removes it).

        Returns:
            The manifest
        """
        ...

    @overload
    @classmethod
    def set_extension(cls, options: ProjectSetExtensionOptions) -> ProjectManifest:
        """Set (or with `null` remove) an adapter's data in a manifest's `extensions`.

        Args:
            options: `Project.setExtension`.

        Returns:
            The manifest
        """
        ...

    @classmethod
    def set_extension(cls, *args: object, **kwargs: object) -> ProjectManifest:
        """Set (or with `null` remove) an adapter's data in a manifest's `extensions`.

        Returns:
            The manifest
        """
        options = args[0] if args and isinstance(args[0], ProjectSetExtensionOptions) else ProjectSetExtensionOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).set_extension(ProjectSetExtensionRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def snapshot_ae(cls, root: str) -> AeLiveSnapshot:
        """Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).

        Args:
            root: The project root.

        Returns:
            The rows
        """
        ...

    @overload
    @classmethod
    def snapshot_ae(cls, root: str, *, manifestFile: Optional[str] = None) -> AeLiveSnapshot:
        """Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).

        Args:
            root: The project root.

        Returns:
            The rows
        """
        ...

    @overload
    @classmethod
    def snapshot_ae(cls, options: ProjectFolderOptions) -> AeLiveSnapshot:
        """Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).

        Args:
            options: A project folder.

        Returns:
            The rows
        """
        ...

    @classmethod
    def snapshot_ae(cls, *args: object, **kwargs: object) -> AeLiveSnapshot:
        """Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).

        Returns:
            The rows
        """
        options = args[0] if args and isinstance(args[0], ProjectFolderOptions) else ProjectFolderOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).snapshot_ae(ProjectFolderRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def unpack(cls, bytes: List[int]) -> ProjectArchiveEntries:
        """Unpack a project archive's files (unsafe paths are rejected).

        Args:
            bytes: The archive bytes.

        Returns:
            The files
        """
        ...

    @overload
    @classmethod
    def unpack(cls, options: ProjectBytesOptions) -> ProjectArchiveEntries:
        """Unpack a project archive's files (unsafe paths are rejected).

        Args:
            options: An archive's bytes.

        Returns:
            The files
        """
        ...

    @classmethod
    def unpack(cls, *args: object, **kwargs: object) -> ProjectArchiveEntries:
        """Unpack a project archive's files (unsafe paths are rejected).

        Returns:
            The files
        """
        options = args[0] if args and isinstance(args[0], ProjectBytesOptions) else ProjectBytesOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).unpack(ProjectBytesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def unpack_folder(cls, target: str) -> ProjectManifest:
        """Extract a project archive (bytes or file) into a folder and return its manifest.

        Args:
            target: The folder to extract into.

        Returns:
            The manifest
        """
        ...

    @overload
    @classmethod
    def unpack_folder(cls, target: str, *, bytes: Optional[List[int]] = None, manifestFile: Optional[str] = None, path: Optional[str] = None) -> ProjectManifest:
        """Extract a project archive (bytes or file) into a folder and return its manifest.

        Args:
            target: The folder to extract into.

        Returns:
            The manifest
        """
        ...

    @overload
    @classmethod
    def unpack_folder(cls, options: ProjectUnpackFolderOptions) -> ProjectManifest:
        """Extract a project archive (bytes or file) into a folder and return its manifest.

        Args:
            options: `Project.unpackFolder`.

        Returns:
            The manifest
        """
        ...

    @classmethod
    def unpack_folder(cls, *args: object, **kwargs: object) -> ProjectManifest:
        """Extract a project archive (bytes or file) into a folder and return its manifest.

        Returns:
            The manifest
        """
        options = args[0] if args and isinstance(args[0], ProjectUnpackFolderOptions) else ProjectUnpackFolderOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).unpack_folder(ProjectUnpackFolderRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_manifest(cls, manifest: ProjectManifest) -> str:
        """Write a project manifest as YAML.

        Args:
            manifest: The manifest.

        Returns:
            The YAML
        """
        ...

    @overload
    @classmethod
    def write_manifest(cls, options: ProjectManifestOptions) -> str:
        """Write a project manifest as YAML.

        Args:
            options: A manifest.

        Returns:
            The YAML
        """
        ...

    @classmethod
    def write_manifest(cls, *args: object, **kwargs: object) -> str:
        """Write a project manifest as YAML.

        Returns:
            The YAML
        """
        options = args[0] if args and isinstance(args[0], ProjectManifestOptions) else ProjectManifestOptions(*args, **kwargs)
        return ProjectAPI(cls._configuration()).write_manifest(ProjectManifestRequest(**to_kwargs(options))).value
