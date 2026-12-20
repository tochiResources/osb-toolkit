from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.io.ioapi import IOAPI
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.api.io.export_osb_request import ExportOsbRequest
from osbtk.models.api.io.export_osu_request import ExportOsuRequest
from osbtk.models.api.io.export_osu_result import ExportOsuResult
from osbtk.models.io.export_settings import ExportSettings
from osbtk.models.api.io.export_storyboard_request import ExportStoryboardRequest
from osbtk.models.api.io.inject_osu_events_request import InjectOsuEventsRequest
from osbtk.models.api.io.io_list_entries_request import IoListEntriesRequest
from osbtk.models.api.io.io_list_entries_result import IoListEntriesResult
from osbtk.models.api.io.io_list_result import IoListResult
from osbtk.models.api.io.io_read_result import IoReadResult
from osbtk.models.api.io.io_set_modified_request import IoSetModifiedRequest
from osbtk.models.io.io_stat import IoStat
from osbtk.models.api.io.io_transfer_request import IoTransferRequest
from osbtk.models.api.io.io_write_request import IoWriteRequest
from osbtk.models.api.io.io_write_result import IoWriteResult
from osbtk.models.api.io.io_write_text_request import IoWriteTextRequest
from osbtk.models.api.io.io_write_text_result import IoWriteTextResult
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.io.osz_export_request import OszExportRequest
from osbtk.models.api.io.osz_import_request import OszImportRequest
from osbtk.models.beatmap.osz_manifest import OszManifest
from osbtk.models.api.curve.path_request import PathRequest
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.client.options import ExportOsbOptions, ExportOsuOptions, ExportStoryboardOptions, InjectOsuEventsOptions, IoListEntriesOptions, IoSetModifiedOptions, IoTransferOptions, IoWriteOptions, IoWriteTextOptions, OszExportOptions, OszImportOptions, PathOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class IO(ABC):
    """The stateless osb_client `IO` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `IO` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> IOAPI:
        """Returns the generated `IO` API bound to the stateless native bridge."""
        return IOAPI(cls._configuration())

    @overload
    @classmethod
    def absolute(cls, path: str) -> str:
        """Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.

        Args:
            path: The input file path.

        Returns:
            The absolute path
        """
        ...

    @overload
    @classmethod
    def absolute(cls, options: PathOptions) -> str:
        """Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.

        Args:
            options: A request carrying a single file path.

        Returns:
            The absolute path
        """
        ...

    @classmethod
    def absolute(cls, *args: object, **kwargs: object) -> str:
        """Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.

        Returns:
            The absolute path
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).absolute(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def append(cls, path: str, content: List[int]) -> None:
        """Append bytes to a file, creating it when missing.

        Args:
            path: The destination file path.
            content: The bytes to write.

        Returns:
            The bytes were appended
        """
        ...

    @overload
    @classmethod
    def append(cls, options: IoWriteOptions) -> None:
        """Append bytes to a file, creating it when missing.

        Args:
            options: A request to write raw bytes to a file.

        Returns:
            The bytes were appended
        """
        ...

    @classmethod
    def append(cls, *args: object, **kwargs: object) -> None:
        """Append bytes to a file, creating it when missing.

        Returns:
            The bytes were appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteOptions) else IoWriteOptions(*args, **kwargs)
        IOAPI(cls._configuration()).append(IoWriteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def append_string(cls, path: str, content: str) -> None:
        """Append UTF-8 text to a file, creating it when missing.

        Args:
            path: The destination file path.
            content: The UTF-8 text to write.

        Returns:
            The text was appended
        """
        ...

    @overload
    @classmethod
    def append_string(cls, options: IoWriteTextOptions) -> None:
        """Append UTF-8 text to a file, creating it when missing.

        Args:
            options: A request to write UTF-8 text to a file.

        Returns:
            The text was appended
        """
        ...

    @classmethod
    def append_string(cls, *args: object, **kwargs: object) -> None:
        """Append UTF-8 text to a file, creating it when missing.

        Returns:
            The text was appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteTextOptions) else IoWriteTextOptions(*args, **kwargs)
        IOAPI(cls._configuration()).append_string(IoWriteTextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def copy(cls, from_: str, to: str) -> None:
        """Copy a file from one path to another.

        Args:
            from_: The source path.
            to: The destination path.

        Returns:
            The file was copied
        """
        ...

    @overload
    @classmethod
    def copy(cls, options: IoTransferOptions) -> None:
        """Copy a file from one path to another.

        Args:
            options: A request to copy or rename a path.

        Returns:
            The file was copied
        """
        ...

    @classmethod
    def copy(cls, *args: object, **kwargs: object) -> None:
        """Copy a file from one path to another.

        Returns:
            The file was copied
        """
        options = args[0] if args and isinstance(args[0], IoTransferOptions) else IoTransferOptions(*args, **kwargs)
        IOAPI(cls._configuration()).copy(IoTransferRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_dir_all(cls, path: str) -> None:
        """Create a directory and any missing parents.

        Args:
            path: The input file path.

        Returns:
            The directory was created
        """
        ...

    @overload
    @classmethod
    def create_dir_all(cls, options: PathOptions) -> None:
        """Create a directory and any missing parents.

        Args:
            options: A request carrying a single file path.

        Returns:
            The directory was created
        """
        ...

    @classmethod
    def create_dir_all(cls, *args: object, **kwargs: object) -> None:
        """Create a directory and any missing parents.

        Returns:
            The directory was created
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).create_dir_all(PathRequest(**to_kwargs(options)))

    @classmethod
    def environment(cls) -> str:
        """Detect the host environment the filesystem bridge is running in.

        Returns:
            The detected host environment name
        """
        return IOAPI(cls._configuration()).environment().value

    @overload
    @classmethod
    def exists(cls, path: str) -> bool:
        """Whether a path exists.

        Args:
            path: The input file path.

        Returns:
            Whether the path exists
        """
        ...

    @overload
    @classmethod
    def exists(cls, options: PathOptions) -> bool:
        """Whether a path exists.

        Args:
            options: A request carrying a single file path.

        Returns:
            Whether the path exists
        """
        ...

    @classmethod
    def exists(cls, *args: object, **kwargs: object) -> bool:
        """Whether a path exists.

        Returns:
            Whether the path exists
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).exists(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def export_osb(cls, text: str) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            text: The `.osb` storyboard text to re-export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    @classmethod
    def export_osb(cls, text: str, *, exportSettings: Optional[ExportSettings] = None) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            text: The `.osb` storyboard text to re-export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    @classmethod
    def export_osb(cls, options: ExportOsbOptions) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Args:
            options: A direct `.osb` export request from raw text.

        Returns:
            The exported `.osb` text
        """
        ...

    @classmethod
    def export_osb(cls, *args: object, **kwargs: object) -> str:
        """Re-export .osb storyboard text using the requested writer settings.

        Returns:
            The exported `.osb` text
        """
        options = args[0] if args and isinstance(args[0], ExportOsbOptions) else ExportOsbOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).export_osb(ExportOsbRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def export_osu(cls, beatmap: Beatmap) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Args:
            beatmap: The beatmap to serialize.

        Returns:
            The serialized .osu text
        """
        ...

    @overload
    @classmethod
    def export_osu(cls, options: ExportOsuOptions) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Args:
            options: A request to export a beatmap as `.osu` text.

        Returns:
            The serialized .osu text
        """
        ...

    @classmethod
    def export_osu(cls, *args: object, **kwargs: object) -> ExportOsuResult:
        """Serialize a beatmap model back to .osu text.

        Returns:
            The serialized .osu text
        """
        options = args[0] if args and isinstance(args[0], ExportOsuOptions) else ExportOsuOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).export_osu(ExportOsuRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def export_osz(cls, output: str, files: List[str]) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Args:
            output: The output `.osz` path.
            files: The files to pack (they are stored under their base names).

        Returns:
            The written archive manifest
        """
        ...

    @overload
    @classmethod
    def export_osz(cls, options: OszExportOptions) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Args:
            options: An `.osz` export request.

        Returns:
            The written archive manifest
        """
        ...

    @classmethod
    def export_osz(cls, *args: object, **kwargs: object) -> OszManifest:
        """Pack the listed files into an .osz archive and return its manifest.

        Returns:
            The written archive manifest
        """
        options = args[0] if args and isinstance(args[0], OszExportOptions) else OszExportOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).export_osz(OszExportRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def export_storyboard(cls, storyboard: Storyboard) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            storyboard: The storyboard model to export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    @classmethod
    def export_storyboard(cls, storyboard: Storyboard, *, exportSettings: Optional[ExportSettings] = None) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            storyboard: The storyboard model to export.

        Returns:
            The exported `.osb` text
        """
        ...

    @overload
    @classmethod
    def export_storyboard(cls, options: ExportStoryboardOptions) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Args:
            options: A direct `.osb` export request from a storyboard model.

        Returns:
            The exported `.osb` text
        """
        ...

    @classmethod
    def export_storyboard(cls, *args: object, **kwargs: object) -> str:
        """Export a storyboard model to .osb text using the requested writer settings.

        Returns:
            The exported `.osb` text
        """
        options = args[0] if args and isinstance(args[0], ExportStoryboardOptions) else ExportStoryboardOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).export_storyboard(ExportStoryboardRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def file_size(cls, path: str) -> float:
        """Return the size of a file in bytes.

        Args:
            path: The input file path.

        Returns:
            The file size in bytes
        """
        ...

    @overload
    @classmethod
    def file_size(cls, options: PathOptions) -> float:
        """Return the size of a file in bytes.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file size in bytes
        """
        ...

    @classmethod
    def file_size(cls, *args: object, **kwargs: object) -> float:
        """Return the size of a file in bytes.

        Returns:
            The file size in bytes
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).file_size(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def import_osb(cls, path: str) -> Storyboard:
        """Read a .osb storyboard file and parse it into the typed storyboard model.

        Args:
            path: The input file path.

        Returns:
            The parsed storyboard
        """
        ...

    @overload
    @classmethod
    def import_osb(cls, options: PathOptions) -> Storyboard:
        """Read a .osb storyboard file and parse it into the typed storyboard model.

        Args:
            options: A request carrying a single file path.

        Returns:
            The parsed storyboard
        """
        ...

    @classmethod
    def import_osb(cls, *args: object, **kwargs: object) -> Storyboard:
        """Read a .osb storyboard file and parse it into the typed storyboard model.

        Returns:
            The parsed storyboard
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).import_osb(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def import_osu(cls, path: str) -> Beatmap:
        """Read a .osu beatmap file and parse it into the typed beatmap model.

        Args:
            path: The input file path.

        Returns:
            The parsed beatmap
        """
        ...

    @overload
    @classmethod
    def import_osu(cls, options: PathOptions) -> Beatmap:
        """Read a .osu beatmap file and parse it into the typed beatmap model.

        Args:
            options: A request carrying a single file path.

        Returns:
            The parsed beatmap
        """
        ...

    @classmethod
    def import_osu(cls, *args: object, **kwargs: object) -> Beatmap:
        """Read a .osu beatmap file and parse it into the typed beatmap model.

        Returns:
            The parsed beatmap
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).import_osu(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def import_osz(cls, path: str, outputDir: str) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Args:
            path: The `.osz` path.
            outputDir: The directory to extract into.

        Returns:
            The extracted archive manifest
        """
        ...

    @overload
    @classmethod
    def import_osz(cls, options: OszImportOptions) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Args:
            options: An `.osz` import request.

        Returns:
            The extracted archive manifest
        """
        ...

    @classmethod
    def import_osz(cls, *args: object, **kwargs: object) -> OszManifest:
        """Extract an .osz archive into a directory and return its manifest.

        Returns:
            The extracted archive manifest
        """
        options = args[0] if args and isinstance(args[0], OszImportOptions) else OszImportOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).import_osz(OszImportRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def inject_osu_events(cls, osu: str, storyboard: Storyboard) -> str:
        """Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.

        Args:
            osu: The `.osu` file text.
            storyboard: The storyboard whose events are written.

        Returns:
            The `.osu` text with the storyboard events
        """
        ...

    @overload
    @classmethod
    def inject_osu_events(cls, osu: str, storyboard: Storyboard, layers: Optional[List[OsbLayer]]) -> str:
        """Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.

        Args:
            osu: The `.osu` file text.
            storyboard: The storyboard whose events are written.
            layers: Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.

        Returns:
            The `.osu` text with the storyboard events
        """
        ...

    @overload
    @classmethod
    def inject_osu_events(cls, osu: str, storyboard: Storyboard, layers: Optional[List[OsbLayer]], *, exportSettings: Optional[ExportSettings] = None) -> str:
        """Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.

        Args:
            osu: The `.osu` file text.
            storyboard: The storyboard whose events are written.
            layers: Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.

        Returns:
            The `.osu` text with the storyboard events
        """
        ...

    @overload
    @classmethod
    def inject_osu_events(cls, options: InjectOsuEventsOptions) -> str:
        """Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.

        Args:
            options: `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.

        Returns:
            The `.osu` text with the storyboard events
        """
        ...

    @classmethod
    def inject_osu_events(cls, *args: object, **kwargs: object) -> str:
        """Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.

        Returns:
            The `.osu` text with the storyboard events
        """
        options = args[0] if args and isinstance(args[0], InjectOsuEventsOptions) else InjectOsuEventsOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).inject_osu_events(InjectOsuEventsRequest(**to_kwargs(options))).value

    @classmethod
    def install_global_host(cls) -> str:
        """Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.

        Returns:
            The detected host environment name
        """
        return IOAPI(cls._configuration()).install_global_host().value

    @overload
    @classmethod
    def is_dir(cls, path: str) -> bool:
        """Whether a path is a directory.

        Args:
            path: The input file path.

        Returns:
            Whether the path is a directory
        """
        ...

    @overload
    @classmethod
    def is_dir(cls, options: PathOptions) -> bool:
        """Whether a path is a directory.

        Args:
            options: A request carrying a single file path.

        Returns:
            Whether the path is a directory
        """
        ...

    @classmethod
    def is_dir(cls, *args: object, **kwargs: object) -> bool:
        """Whether a path is a directory.

        Returns:
            Whether the path is a directory
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).is_dir(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def is_file(cls, path: str) -> bool:
        """Whether a path is a regular file.

        Args:
            path: The input file path.

        Returns:
            Whether the path is a file
        """
        ...

    @overload
    @classmethod
    def is_file(cls, options: PathOptions) -> bool:
        """Whether a path is a regular file.

        Args:
            options: A request carrying a single file path.

        Returns:
            Whether the path is a file
        """
        ...

    @classmethod
    def is_file(cls, *args: object, **kwargs: object) -> bool:
        """Whether a path is a regular file.

        Returns:
            Whether the path is a file
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).is_file(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def list(cls, path: str) -> IoListResult:
        """List a directory's entry names, sorted.

        Args:
            path: The input file path.

        Returns:
            The sorted directory entry names
        """
        ...

    @overload
    @classmethod
    def list(cls, options: PathOptions) -> IoListResult:
        """List a directory's entry names, sorted.

        Args:
            options: A request carrying a single file path.

        Returns:
            The sorted directory entry names
        """
        ...

    @classmethod
    def list(cls, *args: object, **kwargs: object) -> IoListResult:
        """List a directory's entry names, sorted.

        Returns:
            The sorted directory entry names
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).list(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def list_entries(cls, path: str) -> IoListEntriesResult:
        """List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.

        Args:
            path: The directory path.

        Returns:
            The directory entries with their stats
        """
        ...

    @overload
    @classmethod
    def list_entries(cls, path: str, *, recursive: Optional[bool] = None) -> IoListEntriesResult:
        """List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.

        Args:
            path: The directory path.

        Returns:
            The directory entries with their stats
        """
        ...

    @overload
    @classmethod
    def list_entries(cls, options: IoListEntriesOptions) -> IoListEntriesResult:
        """List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.

        Args:
            options: A request to list a directory's entries with their stats.

        Returns:
            The directory entries with their stats
        """
        ...

    @classmethod
    def list_entries(cls, *args: object, **kwargs: object) -> IoListEntriesResult:
        """List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.

        Returns:
            The directory entries with their stats
        """
        options = args[0] if args and isinstance(args[0], IoListEntriesOptions) else IoListEntriesOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).list_entries(IoListEntriesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def modified_time(cls, path: str) -> float:
        """Return when a file or directory was last modified, in milliseconds since the Unix epoch.

        Args:
            path: The input file path.

        Returns:
            The modification time in milliseconds since the Unix epoch
        """
        ...

    @overload
    @classmethod
    def modified_time(cls, options: PathOptions) -> float:
        """Return when a file or directory was last modified, in milliseconds since the Unix epoch.

        Args:
            options: A request carrying a single file path.

        Returns:
            The modification time in milliseconds since the Unix epoch
        """
        ...

    @classmethod
    def modified_time(cls, *args: object, **kwargs: object) -> float:
        """Return when a file or directory was last modified, in milliseconds since the Unix epoch.

        Returns:
            The modification time in milliseconds since the Unix epoch
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).modified_time(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def read(cls, path: str) -> IoReadResult:
        """Read a file into a byte array.

        Args:
            path: The input file path.

        Returns:
            The file's bytes
        """
        ...

    @overload
    @classmethod
    def read(cls, options: PathOptions) -> IoReadResult:
        """Read a file into a byte array.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file's bytes
        """
        ...

    @classmethod
    def read(cls, *args: object, **kwargs: object) -> IoReadResult:
        """Read a file into a byte array.

        Returns:
            The file's bytes
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def read_string(cls, path: str) -> str:
        """Read a file into a UTF-8 string.

        Args:
            path: The input file path.

        Returns:
            The file's UTF-8 text
        """
        ...

    @overload
    @classmethod
    def read_string(cls, options: PathOptions) -> str:
        """Read a file into a UTF-8 string.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file's UTF-8 text
        """
        ...

    @classmethod
    def read_string(cls, *args: object, **kwargs: object) -> str:
        """Read a file into a UTF-8 string.

        Returns:
            The file's UTF-8 text
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_string(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def remove_dir(cls, path: str) -> None:
        """Remove an empty directory.

        Args:
            path: The input file path.

        Returns:
            The directory was removed
        """
        ...

    @overload
    @classmethod
    def remove_dir(cls, options: PathOptions) -> None:
        """Remove an empty directory.

        Args:
            options: A request carrying a single file path.

        Returns:
            The directory was removed
        """
        ...

    @classmethod
    def remove_dir(cls, *args: object, **kwargs: object) -> None:
        """Remove an empty directory.

        Returns:
            The directory was removed
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).remove_dir(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def remove_dir_all(cls, path: str) -> None:
        """Remove a directory and everything inside it.

        Args:
            path: The input file path.

        Returns:
            The directory was removed
        """
        ...

    @overload
    @classmethod
    def remove_dir_all(cls, options: PathOptions) -> None:
        """Remove a directory and everything inside it.

        Args:
            options: A request carrying a single file path.

        Returns:
            The directory was removed
        """
        ...

    @classmethod
    def remove_dir_all(cls, *args: object, **kwargs: object) -> None:
        """Remove a directory and everything inside it.

        Returns:
            The directory was removed
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).remove_dir_all(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def remove_file(cls, path: str) -> None:
        """Remove a file.

        Args:
            path: The input file path.

        Returns:
            The file was removed
        """
        ...

    @overload
    @classmethod
    def remove_file(cls, options: PathOptions) -> None:
        """Remove a file.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file was removed
        """
        ...

    @classmethod
    def remove_file(cls, *args: object, **kwargs: object) -> None:
        """Remove a file.

        Returns:
            The file was removed
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).remove_file(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def rename(cls, from_: str, to: str) -> None:
        """Rename or move a file from one path to another.

        Args:
            from_: The source path.
            to: The destination path.

        Returns:
            The file was renamed
        """
        ...

    @overload
    @classmethod
    def rename(cls, options: IoTransferOptions) -> None:
        """Rename or move a file from one path to another.

        Args:
            options: A request to copy or rename a path.

        Returns:
            The file was renamed
        """
        ...

    @classmethod
    def rename(cls, *args: object, **kwargs: object) -> None:
        """Rename or move a file from one path to another.

        Returns:
            The file was renamed
        """
        options = args[0] if args and isinstance(args[0], IoTransferOptions) else IoTransferOptions(*args, **kwargs)
        IOAPI(cls._configuration()).rename(IoTransferRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def set_modified_time(cls, path: str) -> None:
        """Set when a file was last modified, in milliseconds since the Unix epoch (default: now).

        Args:
            path: The file path.

        Returns:
            The modification time was set
        """
        ...

    @overload
    @classmethod
    def set_modified_time(cls, path: str, *, modifiedMs: Optional[float] = None) -> None:
        """Set when a file was last modified, in milliseconds since the Unix epoch (default: now).

        Args:
            path: The file path.

        Returns:
            The modification time was set
        """
        ...

    @overload
    @classmethod
    def set_modified_time(cls, options: IoSetModifiedOptions) -> None:
        """Set when a file was last modified, in milliseconds since the Unix epoch (default: now).

        Args:
            options: A request to set when a file was last modified.

        Returns:
            The modification time was set
        """
        ...

    @classmethod
    def set_modified_time(cls, *args: object, **kwargs: object) -> None:
        """Set when a file was last modified, in milliseconds since the Unix epoch (default: now).

        Returns:
            The modification time was set
        """
        options = args[0] if args and isinstance(args[0], IoSetModifiedOptions) else IoSetModifiedOptions(*args, **kwargs)
        IOAPI(cls._configuration()).set_modified_time(IoSetModifiedRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def stat(cls, path: str) -> IoStat:
        """Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.

        Args:
            path: The input file path.

        Returns:
            The path stat
        """
        ...

    @overload
    @classmethod
    def stat(cls, options: PathOptions) -> IoStat:
        """Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.

        Args:
            options: A request carrying a single file path.

        Returns:
            The path stat
        """
        ...

    @classmethod
    def stat(cls, *args: object, **kwargs: object) -> IoStat:
        """Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.

        Returns:
            The path stat
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).stat(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def touch(cls, path: str) -> None:
        """Create a file when it is missing, then set its modification time to now.

        Args:
            path: The input file path.

        Returns:
            The file was touched
        """
        ...

    @overload
    @classmethod
    def touch(cls, options: PathOptions) -> None:
        """Create a file when it is missing, then set its modification time to now.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file was touched
        """
        ...

    @classmethod
    def touch(cls, *args: object, **kwargs: object) -> None:
        """Create a file when it is missing, then set its modification time to now.

        Returns:
            The file was touched
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).touch(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write(cls, path: str, content: List[int]) -> IoWriteResult:
        """Write bytes to a file and return whether the content was written, the written content and resolved path.

        Args:
            path: The destination file path.
            content: The bytes to write.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def write(cls, options: IoWriteOptions) -> IoWriteResult:
        """Write bytes to a file and return whether the content was written, the written content and resolved path.

        Args:
            options: A request to write raw bytes to a file.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @classmethod
    def write(cls, *args: object, **kwargs: object) -> IoWriteResult:
        """Write bytes to a file and return whether the content was written, the written content and resolved path.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoWriteOptions) else IoWriteOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).write(IoWriteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_string(cls, path: str, content: str) -> IoWriteTextResult:
        """Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.

        Args:
            path: The destination file path.
            content: The UTF-8 text to write.

        Returns:
            The written text, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def write_string(cls, options: IoWriteTextOptions) -> IoWriteTextResult:
        """Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.

        Args:
            options: A request to write UTF-8 text to a file.

        Returns:
            The written text, resolved file path and persisted flag
        """
        ...

    @classmethod
    def write_string(cls, *args: object, **kwargs: object) -> IoWriteTextResult:
        """Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.

        Returns:
            The written text, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoWriteTextOptions) else IoWriteTextOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).write_string(IoWriteTextRequest(**to_kwargs(options)))
