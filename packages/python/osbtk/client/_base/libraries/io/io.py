from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.io.ioapi import IOAPI
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.api.io.export_osb_request import ExportOsbRequest
from osbtk.models.api.io.export_osu_request import ExportOsuRequest
from osbtk.models.api.io.export_osu_result import ExportOsuResult
from osbtk.models.io.export_settings import ExportSettings
from osbtk.models.api.io.export_storyboard_request import ExportStoryboardRequest
from osbtk.models.api.parsing.import_osb_request import ImportOsbRequest
from osbtk.models.api.io.inject_osu_events_request import InjectOsuEventsRequest
from osbtk.models.io.io_blob import IoBlob
from osbtk.models.io.io_buffer import IoBuffer
from osbtk.models.api.io.io_create_temp_dir_request import IoCreateTempDirRequest
from osbtk.models.api.io.io_list_entries_request import IoListEntriesRequest
from osbtk.models.api.io.io_list_entries_result import IoListEntriesResult
from osbtk.models.api.io.io_list_result import IoListResult
from osbtk.models.api.io.io_pick_result import IoPickResult
from osbtk.models.io.io_picker_filter import IoPickerFilter
from osbtk.models.api.io.io_picker_request import IoPickerRequest
from osbtk.models.api.io.io_read_result import IoReadResult
from osbtk.models.api.io.io_read_stream_chunk_request import IoReadStreamChunkRequest
from osbtk.models.api.io.io_set_modified_request import IoSetModifiedRequest
from osbtk.models.io.io_stat import IoStat
from osbtk.models.io.io_stream_chunk import IoStreamChunk
from osbtk.models.io.io_stream_handle import IoStreamHandle
from osbtk.models.api.io.io_stream_id_request import IoStreamIdRequest
from osbtk.models.api.io.io_temp_path_request import IoTempPathRequest
from osbtk.models.api.io.io_transfer_request import IoTransferRequest
from osbtk.models.api.io.io_write_blob_request import IoWriteBlobRequest
from osbtk.models.api.io.io_write_buffer_request import IoWriteBufferRequest
from osbtk.models.api.io.io_write_request import IoWriteRequest
from osbtk.models.api.io.io_write_result import IoWriteResult
from osbtk.models.api.io.io_write_stream_chunk_request import IoWriteStreamChunkRequest
from osbtk.models.api.io.io_write_text_request import IoWriteTextRequest
from osbtk.models.api.io.io_write_text_result import IoWriteTextResult
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.io.osz_export_request import OszExportRequest
from osbtk.models.api.io.osz_import_request import OszImportRequest
from osbtk.models.beatmap.osz_manifest import OszManifest
from osbtk.models.api.curve.path_request import PathRequest
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.client.options import ExportOsbOptions, ExportOsuOptions, ExportStoryboardOptions, ImportOsbOptions, InjectOsuEventsOptions, IoCreateTempDirOptions, IoListEntriesOptions, IoPickerOptions, IoReadStreamChunkOptions, IoSetModifiedOptions, IoStreamIdOptions, IoTempPathOptions, IoTransferOptions, IoWriteBlobOptions, IoWriteBufferOptions, IoWriteOptions, IoWriteStreamChunkOptions, IoWriteTextOptions, OszExportOptions, OszImportOptions, PathOptions, to_kwargs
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
    def absolute_sync(cls, path: str) -> str:
        """Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.

        Args:
            path: The input file path.

        Returns:
            The absolute path
        """
        ...

    @overload
    @classmethod
    def absolute_sync(cls, options: PathOptions) -> str:
        """Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The absolute path
        """
        ...

    @classmethod
    def absolute_sync(cls, *args: object, **kwargs: object) -> str:
        """Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.

        Returns:
            The absolute path
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).absolute_sync(PathRequest(**to_kwargs(options))).value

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
    def append_blob(cls, path: str, blob: IoBlob) -> None:
        """Append a binary payload to a file, creating it when missing.

        Args:
            path: The destination file path.
            blob: The blob to write.

        Returns:
            The blob was appended
        """
        ...

    @overload
    @classmethod
    def append_blob(cls, options: IoWriteBlobOptions) -> None:
        """Append a binary payload to a file, creating it when missing.

        Args:
            options: A request to write or append a blob to a file.

        Returns:
            The blob was appended
        """
        ...

    @classmethod
    def append_blob(cls, *args: object, **kwargs: object) -> None:
        """Append a binary payload to a file, creating it when missing.

        Returns:
            The blob was appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteBlobOptions) else IoWriteBlobOptions(*args, **kwargs)
        IOAPI(cls._configuration()).append_blob(IoWriteBlobRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def append_blob_sync(cls, path: str, blob: IoBlob) -> None:
        """Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.

        Args:
            path: The destination file path.
            blob: The blob to write.

        Returns:
            The blob was appended
        """
        ...

    @overload
    @classmethod
    def append_blob_sync(cls, options: IoWriteBlobOptions) -> None:
        """Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.

        Args:
            options: A request to write or append a blob to a file.

        Returns:
            The blob was appended
        """
        ...

    @classmethod
    def append_blob_sync(cls, *args: object, **kwargs: object) -> None:
        """Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.

        Returns:
            The blob was appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteBlobOptions) else IoWriteBlobOptions(*args, **kwargs)
        IOAPI(cls._configuration()).append_blob_sync(IoWriteBlobRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def append_buffer(cls, path: str, buffer: IoBuffer) -> None:
        """Append a byte buffer to a file, creating it when missing.

        Args:
            path: The destination file path.
            buffer: The buffer to write.

        Returns:
            The buffer was appended
        """
        ...

    @overload
    @classmethod
    def append_buffer(cls, options: IoWriteBufferOptions) -> None:
        """Append a byte buffer to a file, creating it when missing.

        Args:
            options: A request to write or append a byte buffer to a file.

        Returns:
            The buffer was appended
        """
        ...

    @classmethod
    def append_buffer(cls, *args: object, **kwargs: object) -> None:
        """Append a byte buffer to a file, creating it when missing.

        Returns:
            The buffer was appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteBufferOptions) else IoWriteBufferOptions(*args, **kwargs)
        IOAPI(cls._configuration()).append_buffer(IoWriteBufferRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def append_buffer_sync(cls, path: str, buffer: IoBuffer) -> None:
        """Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.

        Args:
            path: The destination file path.
            buffer: The buffer to write.

        Returns:
            The buffer was appended
        """
        ...

    @overload
    @classmethod
    def append_buffer_sync(cls, options: IoWriteBufferOptions) -> None:
        """Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.

        Args:
            options: A request to write or append a byte buffer to a file.

        Returns:
            The buffer was appended
        """
        ...

    @classmethod
    def append_buffer_sync(cls, *args: object, **kwargs: object) -> None:
        """Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.

        Returns:
            The buffer was appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteBufferOptions) else IoWriteBufferOptions(*args, **kwargs)
        IOAPI(cls._configuration()).append_buffer_sync(IoWriteBufferRequest(**to_kwargs(options)))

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
    def append_string_sync(cls, path: str, content: str) -> None:
        """Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.

        Args:
            path: The destination file path.
            content: The UTF-8 text to write.

        Returns:
            The text was appended
        """
        ...

    @overload
    @classmethod
    def append_string_sync(cls, options: IoWriteTextOptions) -> None:
        """Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.

        Args:
            options: A request to write UTF-8 text to a file.

        Returns:
            The text was appended
        """
        ...

    @classmethod
    def append_string_sync(cls, *args: object, **kwargs: object) -> None:
        """Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.

        Returns:
            The text was appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteTextOptions) else IoWriteTextOptions(*args, **kwargs)
        IOAPI(cls._configuration()).append_string_sync(IoWriteTextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def append_sync(cls, path: str, content: List[int]) -> None:
        """Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.

        Args:
            path: The destination file path.
            content: The bytes to write.

        Returns:
            The bytes were appended
        """
        ...

    @overload
    @classmethod
    def append_sync(cls, options: IoWriteOptions) -> None:
        """Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.

        Args:
            options: A request to write raw bytes to a file.

        Returns:
            The bytes were appended
        """
        ...

    @classmethod
    def append_sync(cls, *args: object, **kwargs: object) -> None:
        """Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.

        Returns:
            The bytes were appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteOptions) else IoWriteOptions(*args, **kwargs)
        IOAPI(cls._configuration()).append_sync(IoWriteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def cancel_stream(cls, id: str) -> None:
        """Close and discard any open stream session without persisting a write stream's bytes.

        Args:
            id: The stream session id.

        Returns:
            The stream session was discarded
        """
        ...

    @overload
    @classmethod
    def cancel_stream(cls, options: IoStreamIdOptions) -> None:
        """Close and discard any open stream session without persisting a write stream's bytes.

        Args:
            options: A request naming an open stream session.

        Returns:
            The stream session was discarded
        """
        ...

    @classmethod
    def cancel_stream(cls, *args: object, **kwargs: object) -> None:
        """Close and discard any open stream session without persisting a write stream's bytes.

        Returns:
            The stream session was discarded
        """
        options = args[0] if args and isinstance(args[0], IoStreamIdOptions) else IoStreamIdOptions(*args, **kwargs)
        IOAPI(cls._configuration()).cancel_stream(IoStreamIdRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def cancel_stream_sync(cls, id: str) -> None:
        """Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.

        Args:
            id: The stream session id.

        Returns:
            The stream session was discarded
        """
        ...

    @overload
    @classmethod
    def cancel_stream_sync(cls, options: IoStreamIdOptions) -> None:
        """Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.

        Args:
            options: A request naming an open stream session.

        Returns:
            The stream session was discarded
        """
        ...

    @classmethod
    def cancel_stream_sync(cls, *args: object, **kwargs: object) -> None:
        """Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.

        Returns:
            The stream session was discarded
        """
        options = args[0] if args and isinstance(args[0], IoStreamIdOptions) else IoStreamIdOptions(*args, **kwargs)
        IOAPI(cls._configuration()).cancel_stream_sync(IoStreamIdRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def close_read_stream(cls, id: str) -> None:
        """Close and release an open read stream session.

        Args:
            id: The stream session id.

        Returns:
            The read stream was closed
        """
        ...

    @overload
    @classmethod
    def close_read_stream(cls, options: IoStreamIdOptions) -> None:
        """Close and release an open read stream session.

        Args:
            options: A request naming an open stream session.

        Returns:
            The read stream was closed
        """
        ...

    @classmethod
    def close_read_stream(cls, *args: object, **kwargs: object) -> None:
        """Close and release an open read stream session.

        Returns:
            The read stream was closed
        """
        options = args[0] if args and isinstance(args[0], IoStreamIdOptions) else IoStreamIdOptions(*args, **kwargs)
        IOAPI(cls._configuration()).close_read_stream(IoStreamIdRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def close_read_stream_sync(cls, id: str) -> None:
        """Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.

        Args:
            id: The stream session id.

        Returns:
            The read stream was closed
        """
        ...

    @overload
    @classmethod
    def close_read_stream_sync(cls, options: IoStreamIdOptions) -> None:
        """Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.

        Args:
            options: A request naming an open stream session.

        Returns:
            The read stream was closed
        """
        ...

    @classmethod
    def close_read_stream_sync(cls, *args: object, **kwargs: object) -> None:
        """Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.

        Returns:
            The read stream was closed
        """
        options = args[0] if args and isinstance(args[0], IoStreamIdOptions) else IoStreamIdOptions(*args, **kwargs)
        IOAPI(cls._configuration()).close_read_stream_sync(IoStreamIdRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def close_write_stream(cls, id: str) -> IoWriteResult:
        """Close an open write stream, persisting its bytes and returning the write result.

        Args:
            id: The stream session id.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def close_write_stream(cls, options: IoStreamIdOptions) -> IoWriteResult:
        """Close an open write stream, persisting its bytes and returning the write result.

        Args:
            options: A request naming an open stream session.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @classmethod
    def close_write_stream(cls, *args: object, **kwargs: object) -> IoWriteResult:
        """Close an open write stream, persisting its bytes and returning the write result.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoStreamIdOptions) else IoStreamIdOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).close_write_stream(IoStreamIdRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def close_write_stream_sync(cls, id: str) -> IoWriteResult:
        """Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.

        Args:
            id: The stream session id.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def close_write_stream_sync(cls, options: IoStreamIdOptions) -> IoWriteResult:
        """Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.

        Args:
            options: A request naming an open stream session.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @classmethod
    def close_write_stream_sync(cls, *args: object, **kwargs: object) -> IoWriteResult:
        """Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoStreamIdOptions) else IoStreamIdOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).close_write_stream_sync(IoStreamIdRequest(**to_kwargs(options)))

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
    def copy_sync(cls, from_: str, to: str) -> None:
        """Copy a file from one path to another. Synchronous variant of `IO.copy`.

        Args:
            from_: The source path.
            to: The destination path.

        Returns:
            The file was copied
        """
        ...

    @overload
    @classmethod
    def copy_sync(cls, options: IoTransferOptions) -> None:
        """Copy a file from one path to another. Synchronous variant of `IO.copy`.

        Args:
            options: A request to copy or rename a path.

        Returns:
            The file was copied
        """
        ...

    @classmethod
    def copy_sync(cls, *args: object, **kwargs: object) -> None:
        """Copy a file from one path to another. Synchronous variant of `IO.copy`.

        Returns:
            The file was copied
        """
        options = args[0] if args and isinstance(args[0], IoTransferOptions) else IoTransferOptions(*args, **kwargs)
        IOAPI(cls._configuration()).copy_sync(IoTransferRequest(**to_kwargs(options)))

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

    @overload
    @classmethod
    def create_dir_all_sync(cls, path: str) -> None:
        """Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.

        Args:
            path: The input file path.

        Returns:
            The directory was created
        """
        ...

    @overload
    @classmethod
    def create_dir_all_sync(cls, options: PathOptions) -> None:
        """Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The directory was created
        """
        ...

    @classmethod
    def create_dir_all_sync(cls, *args: object, **kwargs: object) -> None:
        """Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.

        Returns:
            The directory was created
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).create_dir_all_sync(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_temp_dir(cls) -> str:
        """Create and return a unique temporary directory inside the temporary directory.

        Returns:
            The created temporary directory path
        """
        ...

    @overload
    @classmethod
    def create_temp_dir(cls, prefix: Optional[str]) -> str:
        """Create and return a unique temporary directory inside the temporary directory.

        Args:
            prefix: The directory-name prefix (default `osbtk`).

        Returns:
            The created temporary directory path
        """
        ...

    @overload
    @classmethod
    def create_temp_dir(cls, options: IoCreateTempDirOptions) -> str:
        """Create and return a unique temporary directory inside the temporary directory.

        Args:
            options: A request to create a unique temporary directory.

        Returns:
            The created temporary directory path
        """
        ...

    @classmethod
    def create_temp_dir(cls, *args: object, **kwargs: object) -> str:
        """Create and return a unique temporary directory inside the temporary directory.

        Returns:
            The created temporary directory path
        """
        options = args[0] if args and isinstance(args[0], IoCreateTempDirOptions) else IoCreateTempDirOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).create_temp_dir(IoCreateTempDirRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def create_temp_dir_sync(cls) -> str:
        """Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.

        Returns:
            The created temporary directory path
        """
        ...

    @overload
    @classmethod
    def create_temp_dir_sync(cls, prefix: Optional[str]) -> str:
        """Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.

        Args:
            prefix: The directory-name prefix (default `osbtk`).

        Returns:
            The created temporary directory path
        """
        ...

    @overload
    @classmethod
    def create_temp_dir_sync(cls, options: IoCreateTempDirOptions) -> str:
        """Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.

        Args:
            options: A request to create a unique temporary directory.

        Returns:
            The created temporary directory path
        """
        ...

    @classmethod
    def create_temp_dir_sync(cls, *args: object, **kwargs: object) -> str:
        """Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.

        Returns:
            The created temporary directory path
        """
        options = args[0] if args and isinstance(args[0], IoCreateTempDirOptions) else IoCreateTempDirOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).create_temp_dir_sync(IoCreateTempDirRequest(**to_kwargs(options))).value

    @classmethod
    def environment(cls) -> str:
        """Detect the host environment the filesystem bridge is running in.

        Returns:
            The detected host environment name
        """
        return IOAPI(cls._configuration()).environment().value

    @classmethod
    def environment_sync(cls) -> str:
        """Detect the host environment the filesystem bridge is running in. Synchronous variant of `IO.environment`.

        Returns:
            The detected host environment name
        """
        return IOAPI(cls._configuration()).environment_sync().value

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
    def exists_sync(cls, path: str) -> bool:
        """Whether a path exists. Synchronous variant of `IO.exists`.

        Args:
            path: The input file path.

        Returns:
            Whether the path exists
        """
        ...

    @overload
    @classmethod
    def exists_sync(cls, options: PathOptions) -> bool:
        """Whether a path exists. Synchronous variant of `IO.exists`.

        Args:
            options: A request carrying a single file path.

        Returns:
            Whether the path exists
        """
        ...

    @classmethod
    def exists_sync(cls, *args: object, **kwargs: object) -> bool:
        """Whether a path exists. Synchronous variant of `IO.exists`.

        Returns:
            Whether the path exists
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).exists_sync(PathRequest(**to_kwargs(options))).value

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
    def file_size_sync(cls, path: str) -> float:
        """Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.

        Args:
            path: The input file path.

        Returns:
            The file size in bytes
        """
        ...

    @overload
    @classmethod
    def file_size_sync(cls, options: PathOptions) -> float:
        """Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file size in bytes
        """
        ...

    @classmethod
    def file_size_sync(cls, *args: object, **kwargs: object) -> float:
        """Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.

        Returns:
            The file size in bytes
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).file_size_sync(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def import_osb(cls, path: str) -> Storyboard:
        """Read a .osb storyboard file and parse it into the typed storyboard model.

        Args:
            path: The `.osb` file path.

        Returns:
            The parsed storyboard
        """
        ...

    @overload
    @classmethod
    def import_osb(cls, path: str, *, detectLoops: Optional[bool] = None) -> Storyboard:
        """Read a .osb storyboard file and parse it into the typed storyboard model.

        Args:
            path: The `.osb` file path.

        Returns:
            The parsed storyboard
        """
        ...

    @overload
    @classmethod
    def import_osb(cls, options: ImportOsbOptions) -> Storyboard:
        """Read a .osb storyboard file and parse it into the typed storyboard model.

        Args:
            options: A request importing an `.osb` file from disk.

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
        options = args[0] if args and isinstance(args[0], ImportOsbOptions) else ImportOsbOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).import_osb(ImportOsbRequest(**to_kwargs(options)))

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

    @classmethod
    def install_global_host_sync(cls) -> str:
        """Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment. Synchronous variant of `IO.installGlobalHost`.

        Returns:
            The detected host environment name
        """
        return IOAPI(cls._configuration()).install_global_host_sync().value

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
    def is_dir_sync(cls, path: str) -> bool:
        """Whether a path is a directory. Synchronous variant of `IO.isDir`.

        Args:
            path: The input file path.

        Returns:
            Whether the path is a directory
        """
        ...

    @overload
    @classmethod
    def is_dir_sync(cls, options: PathOptions) -> bool:
        """Whether a path is a directory. Synchronous variant of `IO.isDir`.

        Args:
            options: A request carrying a single file path.

        Returns:
            Whether the path is a directory
        """
        ...

    @classmethod
    def is_dir_sync(cls, *args: object, **kwargs: object) -> bool:
        """Whether a path is a directory. Synchronous variant of `IO.isDir`.

        Returns:
            Whether the path is a directory
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).is_dir_sync(PathRequest(**to_kwargs(options))).value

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
    def is_file_sync(cls, path: str) -> bool:
        """Whether a path is a regular file. Synchronous variant of `IO.isFile`.

        Args:
            path: The input file path.

        Returns:
            Whether the path is a file
        """
        ...

    @overload
    @classmethod
    def is_file_sync(cls, options: PathOptions) -> bool:
        """Whether a path is a regular file. Synchronous variant of `IO.isFile`.

        Args:
            options: A request carrying a single file path.

        Returns:
            Whether the path is a file
        """
        ...

    @classmethod
    def is_file_sync(cls, *args: object, **kwargs: object) -> bool:
        """Whether a path is a regular file. Synchronous variant of `IO.isFile`.

        Returns:
            Whether the path is a file
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).is_file_sync(PathRequest(**to_kwargs(options))).value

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
    def list_entries_sync(cls, path: str) -> IoListEntriesResult:
        """List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.

        Args:
            path: The directory path.

        Returns:
            The directory entries with their stats
        """
        ...

    @overload
    @classmethod
    def list_entries_sync(cls, path: str, *, recursive: Optional[bool] = None) -> IoListEntriesResult:
        """List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.

        Args:
            path: The directory path.

        Returns:
            The directory entries with their stats
        """
        ...

    @overload
    @classmethod
    def list_entries_sync(cls, options: IoListEntriesOptions) -> IoListEntriesResult:
        """List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.

        Args:
            options: A request to list a directory's entries with their stats.

        Returns:
            The directory entries with their stats
        """
        ...

    @classmethod
    def list_entries_sync(cls, *args: object, **kwargs: object) -> IoListEntriesResult:
        """List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.

        Returns:
            The directory entries with their stats
        """
        options = args[0] if args and isinstance(args[0], IoListEntriesOptions) else IoListEntriesOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).list_entries_sync(IoListEntriesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def list_sync(cls, path: str) -> IoListResult:
        """List a directory's entry names, sorted. Synchronous variant of `IO.list`.

        Args:
            path: The input file path.

        Returns:
            The sorted directory entry names
        """
        ...

    @overload
    @classmethod
    def list_sync(cls, options: PathOptions) -> IoListResult:
        """List a directory's entry names, sorted. Synchronous variant of `IO.list`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The sorted directory entry names
        """
        ...

    @classmethod
    def list_sync(cls, *args: object, **kwargs: object) -> IoListResult:
        """List a directory's entry names, sorted. Synchronous variant of `IO.list`.

        Returns:
            The sorted directory entry names
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).list_sync(PathRequest(**to_kwargs(options)))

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
    def modified_time_sync(cls, path: str) -> float:
        """Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.

        Args:
            path: The input file path.

        Returns:
            The modification time in milliseconds since the Unix epoch
        """
        ...

    @overload
    @classmethod
    def modified_time_sync(cls, options: PathOptions) -> float:
        """Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The modification time in milliseconds since the Unix epoch
        """
        ...

    @classmethod
    def modified_time_sync(cls, *args: object, **kwargs: object) -> float:
        """Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.

        Returns:
            The modification time in milliseconds since the Unix epoch
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).modified_time_sync(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def open_read_stream(cls, path: str) -> IoStreamHandle:
        """Open a chunked read stream over a file and return its session handle.

        Args:
            path: The input file path.

        Returns:
            The opened stream session handle
        """
        ...

    @overload
    @classmethod
    def open_read_stream(cls, options: PathOptions) -> IoStreamHandle:
        """Open a chunked read stream over a file and return its session handle.

        Args:
            options: A request carrying a single file path.

        Returns:
            The opened stream session handle
        """
        ...

    @classmethod
    def open_read_stream(cls, *args: object, **kwargs: object) -> IoStreamHandle:
        """Open a chunked read stream over a file and return its session handle.

        Returns:
            The opened stream session handle
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).open_read_stream(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def open_read_stream_sync(cls, path: str) -> IoStreamHandle:
        """Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.

        Args:
            path: The input file path.

        Returns:
            The opened stream session handle
        """
        ...

    @overload
    @classmethod
    def open_read_stream_sync(cls, options: PathOptions) -> IoStreamHandle:
        """Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The opened stream session handle
        """
        ...

    @classmethod
    def open_read_stream_sync(cls, *args: object, **kwargs: object) -> IoStreamHandle:
        """Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.

        Returns:
            The opened stream session handle
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).open_read_stream_sync(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def open_write_stream(cls, path: str) -> IoStreamHandle:
        """Open a chunked write stream targeting a file and return its session handle.

        Args:
            path: The input file path.

        Returns:
            The opened stream session handle
        """
        ...

    @overload
    @classmethod
    def open_write_stream(cls, options: PathOptions) -> IoStreamHandle:
        """Open a chunked write stream targeting a file and return its session handle.

        Args:
            options: A request carrying a single file path.

        Returns:
            The opened stream session handle
        """
        ...

    @classmethod
    def open_write_stream(cls, *args: object, **kwargs: object) -> IoStreamHandle:
        """Open a chunked write stream targeting a file and return its session handle.

        Returns:
            The opened stream session handle
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).open_write_stream(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def open_write_stream_sync(cls, path: str) -> IoStreamHandle:
        """Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.

        Args:
            path: The input file path.

        Returns:
            The opened stream session handle
        """
        ...

    @overload
    @classmethod
    def open_write_stream_sync(cls, options: PathOptions) -> IoStreamHandle:
        """Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The opened stream session handle
        """
        ...

    @classmethod
    def open_write_stream_sync(cls, *args: object, **kwargs: object) -> IoStreamHandle:
        """Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.

        Returns:
            The opened stream session handle
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).open_write_stream_sync(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pick_file(cls) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen file paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_file(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen file paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_file(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen file paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_file(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen file paths (at most one)
        """
        ...

    @classmethod
    def pick_file(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen file paths (at most one)
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).pick_file(IoPickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pick_file_sync(cls) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.

        Returns:
            The chosen file paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_file_sync(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen file paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_file_sync(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen file paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_file_sync(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen file paths (at most one)
        """
        ...

    @classmethod
    def pick_file_sync(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.

        Returns:
            The chosen file paths (at most one)
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).pick_file_sync(IoPickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pick_files(cls) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen file paths
        """
        ...

    @overload
    @classmethod
    def pick_files(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen file paths
        """
        ...

    @overload
    @classmethod
    def pick_files(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen file paths
        """
        ...

    @overload
    @classmethod
    def pick_files(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen file paths
        """
        ...

    @classmethod
    def pick_files(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen file paths
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).pick_files(IoPickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pick_files_sync(cls) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.

        Returns:
            The chosen file paths
        """
        ...

    @overload
    @classmethod
    def pick_files_sync(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen file paths
        """
        ...

    @overload
    @classmethod
    def pick_files_sync(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen file paths
        """
        ...

    @overload
    @classmethod
    def pick_files_sync(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen file paths
        """
        ...

    @classmethod
    def pick_files_sync(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.

        Returns:
            The chosen file paths
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).pick_files_sync(IoPickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pick_folder(cls) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen folder paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_folder(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen folder paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_folder(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen folder paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_folder(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen folder paths (at most one)
        """
        ...

    @classmethod
    def pick_folder(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen folder paths (at most one)
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).pick_folder(IoPickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pick_folder_sync(cls) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.

        Returns:
            The chosen folder paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_folder_sync(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen folder paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_folder_sync(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen folder paths (at most one)
        """
        ...

    @overload
    @classmethod
    def pick_folder_sync(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen folder paths (at most one)
        """
        ...

    @classmethod
    def pick_folder_sync(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.

        Returns:
            The chosen folder paths (at most one)
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).pick_folder_sync(IoPickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pick_folders(cls) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen folder paths
        """
        ...

    @overload
    @classmethod
    def pick_folders(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen folder paths
        """
        ...

    @overload
    @classmethod
    def pick_folders(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen folder paths
        """
        ...

    @overload
    @classmethod
    def pick_folders(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen folder paths
        """
        ...

    @classmethod
    def pick_folders(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen folder paths
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).pick_folders(IoPickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def pick_folders_sync(cls) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.

        Returns:
            The chosen folder paths
        """
        ...

    @overload
    @classmethod
    def pick_folders_sync(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen folder paths
        """
        ...

    @overload
    @classmethod
    def pick_folders_sync(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen folder paths
        """
        ...

    @overload
    @classmethod
    def pick_folders_sync(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen folder paths
        """
        ...

    @classmethod
    def pick_folders_sync(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.

        Returns:
            The chosen folder paths
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).pick_folders_sync(IoPickerRequest(**to_kwargs(options)))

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
    def read_blob(cls, path: str) -> IoBlob:
        """Read a file as a binary payload with a media type inferred from its extension.

        Args:
            path: The input file path.

        Returns:
            The file's bytes and media type
        """
        ...

    @overload
    @classmethod
    def read_blob(cls, options: PathOptions) -> IoBlob:
        """Read a file as a binary payload with a media type inferred from its extension.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file's bytes and media type
        """
        ...

    @classmethod
    def read_blob(cls, *args: object, **kwargs: object) -> IoBlob:
        """Read a file as a binary payload with a media type inferred from its extension.

        Returns:
            The file's bytes and media type
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_blob(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def read_blob_sync(cls, path: str) -> IoBlob:
        """Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.

        Args:
            path: The input file path.

        Returns:
            The file's bytes and media type
        """
        ...

    @overload
    @classmethod
    def read_blob_sync(cls, options: PathOptions) -> IoBlob:
        """Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file's bytes and media type
        """
        ...

    @classmethod
    def read_blob_sync(cls, *args: object, **kwargs: object) -> IoBlob:
        """Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.

        Returns:
            The file's bytes and media type
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_blob_sync(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def read_buffer(cls, path: str) -> IoBuffer:
        """Read a file into an owned byte buffer.

        Args:
            path: The input file path.

        Returns:
            The file's bytes as a buffer
        """
        ...

    @overload
    @classmethod
    def read_buffer(cls, options: PathOptions) -> IoBuffer:
        """Read a file into an owned byte buffer.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file's bytes as a buffer
        """
        ...

    @classmethod
    def read_buffer(cls, *args: object, **kwargs: object) -> IoBuffer:
        """Read a file into an owned byte buffer.

        Returns:
            The file's bytes as a buffer
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_buffer(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def read_buffer_sync(cls, path: str) -> IoBuffer:
        """Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.

        Args:
            path: The input file path.

        Returns:
            The file's bytes as a buffer
        """
        ...

    @overload
    @classmethod
    def read_buffer_sync(cls, options: PathOptions) -> IoBuffer:
        """Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file's bytes as a buffer
        """
        ...

    @classmethod
    def read_buffer_sync(cls, *args: object, **kwargs: object) -> IoBuffer:
        """Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.

        Returns:
            The file's bytes as a buffer
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_buffer_sync(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def read_stream_chunk(cls, id: str) -> IoStreamChunk:
        """Read the next chunk from an open read stream.

        Args:
            id: The stream session id returned by `IO.openReadStream`.

        Returns:
            The next chunk and whether the stream ended
        """
        ...

    @overload
    @classmethod
    def read_stream_chunk(cls, id: str, *, maxBytes: Optional[float] = None) -> IoStreamChunk:
        """Read the next chunk from an open read stream.

        Args:
            id: The stream session id returned by `IO.openReadStream`.

        Returns:
            The next chunk and whether the stream ended
        """
        ...

    @overload
    @classmethod
    def read_stream_chunk(cls, options: IoReadStreamChunkOptions) -> IoStreamChunk:
        """Read the next chunk from an open read stream.

        Args:
            options: A request to read the next chunk of an open read stream.

        Returns:
            The next chunk and whether the stream ended
        """
        ...

    @classmethod
    def read_stream_chunk(cls, *args: object, **kwargs: object) -> IoStreamChunk:
        """Read the next chunk from an open read stream.

        Returns:
            The next chunk and whether the stream ended
        """
        options = args[0] if args and isinstance(args[0], IoReadStreamChunkOptions) else IoReadStreamChunkOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_stream_chunk(IoReadStreamChunkRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def read_stream_chunk_sync(cls, id: str) -> IoStreamChunk:
        """Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.

        Args:
            id: The stream session id returned by `IO.openReadStream`.

        Returns:
            The next chunk and whether the stream ended
        """
        ...

    @overload
    @classmethod
    def read_stream_chunk_sync(cls, id: str, *, maxBytes: Optional[float] = None) -> IoStreamChunk:
        """Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.

        Args:
            id: The stream session id returned by `IO.openReadStream`.

        Returns:
            The next chunk and whether the stream ended
        """
        ...

    @overload
    @classmethod
    def read_stream_chunk_sync(cls, options: IoReadStreamChunkOptions) -> IoStreamChunk:
        """Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.

        Args:
            options: A request to read the next chunk of an open read stream.

        Returns:
            The next chunk and whether the stream ended
        """
        ...

    @classmethod
    def read_stream_chunk_sync(cls, *args: object, **kwargs: object) -> IoStreamChunk:
        """Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.

        Returns:
            The next chunk and whether the stream ended
        """
        options = args[0] if args and isinstance(args[0], IoReadStreamChunkOptions) else IoReadStreamChunkOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_stream_chunk_sync(IoReadStreamChunkRequest(**to_kwargs(options)))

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
    def read_string_sync(cls, path: str) -> str:
        """Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.

        Args:
            path: The input file path.

        Returns:
            The file's UTF-8 text
        """
        ...

    @overload
    @classmethod
    def read_string_sync(cls, options: PathOptions) -> str:
        """Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file's UTF-8 text
        """
        ...

    @classmethod
    def read_string_sync(cls, *args: object, **kwargs: object) -> str:
        """Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.

        Returns:
            The file's UTF-8 text
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_string_sync(PathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def read_sync(cls, path: str) -> IoReadResult:
        """Read a file into a byte array. Synchronous variant of `IO.read`.

        Args:
            path: The input file path.

        Returns:
            The file's bytes
        """
        ...

    @overload
    @classmethod
    def read_sync(cls, options: PathOptions) -> IoReadResult:
        """Read a file into a byte array. Synchronous variant of `IO.read`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file's bytes
        """
        ...

    @classmethod
    def read_sync(cls, *args: object, **kwargs: object) -> IoReadResult:
        """Read a file into a byte array. Synchronous variant of `IO.read`.

        Returns:
            The file's bytes
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).read_sync(PathRequest(**to_kwargs(options)))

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
    def remove_dir_all_sync(cls, path: str) -> None:
        """Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.

        Args:
            path: The input file path.

        Returns:
            The directory was removed
        """
        ...

    @overload
    @classmethod
    def remove_dir_all_sync(cls, options: PathOptions) -> None:
        """Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The directory was removed
        """
        ...

    @classmethod
    def remove_dir_all_sync(cls, *args: object, **kwargs: object) -> None:
        """Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.

        Returns:
            The directory was removed
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).remove_dir_all_sync(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def remove_dir_sync(cls, path: str) -> None:
        """Remove an empty directory. Synchronous variant of `IO.removeDir`.

        Args:
            path: The input file path.

        Returns:
            The directory was removed
        """
        ...

    @overload
    @classmethod
    def remove_dir_sync(cls, options: PathOptions) -> None:
        """Remove an empty directory. Synchronous variant of `IO.removeDir`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The directory was removed
        """
        ...

    @classmethod
    def remove_dir_sync(cls, *args: object, **kwargs: object) -> None:
        """Remove an empty directory. Synchronous variant of `IO.removeDir`.

        Returns:
            The directory was removed
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).remove_dir_sync(PathRequest(**to_kwargs(options)))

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
    def remove_file_sync(cls, path: str) -> None:
        """Remove a file. Synchronous variant of `IO.removeFile`.

        Args:
            path: The input file path.

        Returns:
            The file was removed
        """
        ...

    @overload
    @classmethod
    def remove_file_sync(cls, options: PathOptions) -> None:
        """Remove a file. Synchronous variant of `IO.removeFile`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file was removed
        """
        ...

    @classmethod
    def remove_file_sync(cls, *args: object, **kwargs: object) -> None:
        """Remove a file. Synchronous variant of `IO.removeFile`.

        Returns:
            The file was removed
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).remove_file_sync(PathRequest(**to_kwargs(options)))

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
    def rename_sync(cls, from_: str, to: str) -> None:
        """Rename or move a file from one path to another. Synchronous variant of `IO.rename`.

        Args:
            from_: The source path.
            to: The destination path.

        Returns:
            The file was renamed
        """
        ...

    @overload
    @classmethod
    def rename_sync(cls, options: IoTransferOptions) -> None:
        """Rename or move a file from one path to another. Synchronous variant of `IO.rename`.

        Args:
            options: A request to copy or rename a path.

        Returns:
            The file was renamed
        """
        ...

    @classmethod
    def rename_sync(cls, *args: object, **kwargs: object) -> None:
        """Rename or move a file from one path to another. Synchronous variant of `IO.rename`.

        Returns:
            The file was renamed
        """
        options = args[0] if args and isinstance(args[0], IoTransferOptions) else IoTransferOptions(*args, **kwargs)
        IOAPI(cls._configuration()).rename_sync(IoTransferRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def save_file(cls) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen save file path (at most one)
        """
        ...

    @overload
    @classmethod
    def save_file(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen save file path (at most one)
        """
        ...

    @overload
    @classmethod
    def save_file(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen save file path (at most one)
        """
        ...

    @overload
    @classmethod
    def save_file(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen save file path (at most one)
        """
        ...

    @classmethod
    def save_file(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

        Returns:
            The chosen save file path (at most one)
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).save_file(IoPickerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def save_file_sync(cls) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.

        Returns:
            The chosen save file path (at most one)
        """
        ...

    @overload
    @classmethod
    def save_file_sync(cls, filters: Optional[List[IoPickerFilter]]) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen save file path (at most one)
        """
        ...

    @overload
    @classmethod
    def save_file_sync(cls, filters: Optional[List[IoPickerFilter]], *, initialDirectory: Optional[str] = None, suggestedName: Optional[str] = None, title: Optional[str] = None) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.

        Args:
            filters: File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.

        Returns:
            The chosen save file path (at most one)
        """
        ...

    @overload
    @classmethod
    def save_file_sync(cls, options: IoPickerOptions) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.

        Args:
            options: A request for a native file, folder or save picker dialog.

        Returns:
            The chosen save file path (at most one)
        """
        ...

    @classmethod
    def save_file_sync(cls, *args: object, **kwargs: object) -> IoPickResult:
        """Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.

        Returns:
            The chosen save file path (at most one)
        """
        options = args[0] if args and isinstance(args[0], IoPickerOptions) else IoPickerOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).save_file_sync(IoPickerRequest(**to_kwargs(options)))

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
    def set_modified_time_sync(cls, path: str) -> None:
        """Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.

        Args:
            path: The file path.

        Returns:
            The modification time was set
        """
        ...

    @overload
    @classmethod
    def set_modified_time_sync(cls, path: str, *, modifiedMs: Optional[float] = None) -> None:
        """Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.

        Args:
            path: The file path.

        Returns:
            The modification time was set
        """
        ...

    @overload
    @classmethod
    def set_modified_time_sync(cls, options: IoSetModifiedOptions) -> None:
        """Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.

        Args:
            options: A request to set when a file was last modified.

        Returns:
            The modification time was set
        """
        ...

    @classmethod
    def set_modified_time_sync(cls, *args: object, **kwargs: object) -> None:
        """Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.

        Returns:
            The modification time was set
        """
        options = args[0] if args and isinstance(args[0], IoSetModifiedOptions) else IoSetModifiedOptions(*args, **kwargs)
        IOAPI(cls._configuration()).set_modified_time_sync(IoSetModifiedRequest(**to_kwargs(options)))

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
    def stat_sync(cls, path: str) -> IoStat:
        """Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.

        Args:
            path: The input file path.

        Returns:
            The path stat
        """
        ...

    @overload
    @classmethod
    def stat_sync(cls, options: PathOptions) -> IoStat:
        """Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The path stat
        """
        ...

    @classmethod
    def stat_sync(cls, *args: object, **kwargs: object) -> IoStat:
        """Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.

        Returns:
            The path stat
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).stat_sync(PathRequest(**to_kwargs(options)))

    @classmethod
    def temp_dir(cls) -> str:
        """Return the temporary directory used by the active filesystem context.

        Returns:
            The temporary directory path
        """
        return IOAPI(cls._configuration()).temp_dir().value

    @classmethod
    def temp_dir_sync(cls) -> str:
        """Return the temporary directory used by the active filesystem context. Synchronous variant of `IO.tempDir`.

        Returns:
            The temporary directory path
        """
        return IOAPI(cls._configuration()).temp_dir_sync().value

    @overload
    @classmethod
    def temp_path(cls) -> str:
        """Return a unique path inside the temporary directory (not created).

        Returns:
            The unique temporary path
        """
        ...

    @overload
    @classmethod
    def temp_path(cls, prefix: Optional[str]) -> str:
        """Return a unique path inside the temporary directory (not created).

        Args:
            prefix: The file-name prefix (default `osbtk`).

        Returns:
            The unique temporary path
        """
        ...

    @overload
    @classmethod
    def temp_path(cls, options: IoTempPathOptions) -> str:
        """Return a unique path inside the temporary directory (not created).

        Args:
            options: A request for a unique path inside the temporary directory.

        Returns:
            The unique temporary path
        """
        ...

    @classmethod
    def temp_path(cls, *args: object, **kwargs: object) -> str:
        """Return a unique path inside the temporary directory (not created).

        Returns:
            The unique temporary path
        """
        options = args[0] if args and isinstance(args[0], IoTempPathOptions) else IoTempPathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).temp_path(IoTempPathRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def temp_path_sync(cls) -> str:
        """Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.

        Returns:
            The unique temporary path
        """
        ...

    @overload
    @classmethod
    def temp_path_sync(cls, prefix: Optional[str]) -> str:
        """Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.

        Args:
            prefix: The file-name prefix (default `osbtk`).

        Returns:
            The unique temporary path
        """
        ...

    @overload
    @classmethod
    def temp_path_sync(cls, options: IoTempPathOptions) -> str:
        """Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.

        Args:
            options: A request for a unique path inside the temporary directory.

        Returns:
            The unique temporary path
        """
        ...

    @classmethod
    def temp_path_sync(cls, *args: object, **kwargs: object) -> str:
        """Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.

        Returns:
            The unique temporary path
        """
        options = args[0] if args and isinstance(args[0], IoTempPathOptions) else IoTempPathOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).temp_path_sync(IoTempPathRequest(**to_kwargs(options))).value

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
    def touch_sync(cls, path: str) -> None:
        """Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.

        Args:
            path: The input file path.

        Returns:
            The file was touched
        """
        ...

    @overload
    @classmethod
    def touch_sync(cls, options: PathOptions) -> None:
        """Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.

        Args:
            options: A request carrying a single file path.

        Returns:
            The file was touched
        """
        ...

    @classmethod
    def touch_sync(cls, *args: object, **kwargs: object) -> None:
        """Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.

        Returns:
            The file was touched
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        IOAPI(cls._configuration()).touch_sync(PathRequest(**to_kwargs(options)))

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
    def write_blob(cls, path: str, blob: IoBlob) -> IoWriteResult:
        """Write a binary payload to a file and return the written bytes' write result.

        Args:
            path: The destination file path.
            blob: The blob to write.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def write_blob(cls, options: IoWriteBlobOptions) -> IoWriteResult:
        """Write a binary payload to a file and return the written bytes' write result.

        Args:
            options: A request to write or append a blob to a file.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @classmethod
    def write_blob(cls, *args: object, **kwargs: object) -> IoWriteResult:
        """Write a binary payload to a file and return the written bytes' write result.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoWriteBlobOptions) else IoWriteBlobOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).write_blob(IoWriteBlobRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_blob_sync(cls, path: str, blob: IoBlob) -> IoWriteResult:
        """Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.

        Args:
            path: The destination file path.
            blob: The blob to write.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def write_blob_sync(cls, options: IoWriteBlobOptions) -> IoWriteResult:
        """Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.

        Args:
            options: A request to write or append a blob to a file.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @classmethod
    def write_blob_sync(cls, *args: object, **kwargs: object) -> IoWriteResult:
        """Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoWriteBlobOptions) else IoWriteBlobOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).write_blob_sync(IoWriteBlobRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_buffer(cls, path: str, buffer: IoBuffer) -> IoWriteResult:
        """Write a byte buffer to a file and return the written buffer's write result.

        Args:
            path: The destination file path.
            buffer: The buffer to write.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def write_buffer(cls, options: IoWriteBufferOptions) -> IoWriteResult:
        """Write a byte buffer to a file and return the written buffer's write result.

        Args:
            options: A request to write or append a byte buffer to a file.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @classmethod
    def write_buffer(cls, *args: object, **kwargs: object) -> IoWriteResult:
        """Write a byte buffer to a file and return the written buffer's write result.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoWriteBufferOptions) else IoWriteBufferOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).write_buffer(IoWriteBufferRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_buffer_sync(cls, path: str, buffer: IoBuffer) -> IoWriteResult:
        """Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.

        Args:
            path: The destination file path.
            buffer: The buffer to write.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def write_buffer_sync(cls, options: IoWriteBufferOptions) -> IoWriteResult:
        """Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.

        Args:
            options: A request to write or append a byte buffer to a file.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @classmethod
    def write_buffer_sync(cls, *args: object, **kwargs: object) -> IoWriteResult:
        """Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoWriteBufferOptions) else IoWriteBufferOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).write_buffer_sync(IoWriteBufferRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_stream_chunk(cls, id: str, content: List[int]) -> None:
        """Append a chunk of bytes to an open write stream.

        Args:
            id: The stream session id returned by `IO.openWriteStream`.
            content: The bytes to append to the stream.

        Returns:
            The chunk was appended
        """
        ...

    @overload
    @classmethod
    def write_stream_chunk(cls, options: IoWriteStreamChunkOptions) -> None:
        """Append a chunk of bytes to an open write stream.

        Args:
            options: A request to append a chunk to an open write stream.

        Returns:
            The chunk was appended
        """
        ...

    @classmethod
    def write_stream_chunk(cls, *args: object, **kwargs: object) -> None:
        """Append a chunk of bytes to an open write stream.

        Returns:
            The chunk was appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteStreamChunkOptions) else IoWriteStreamChunkOptions(*args, **kwargs)
        IOAPI(cls._configuration()).write_stream_chunk(IoWriteStreamChunkRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_stream_chunk_sync(cls, id: str, content: List[int]) -> None:
        """Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.

        Args:
            id: The stream session id returned by `IO.openWriteStream`.
            content: The bytes to append to the stream.

        Returns:
            The chunk was appended
        """
        ...

    @overload
    @classmethod
    def write_stream_chunk_sync(cls, options: IoWriteStreamChunkOptions) -> None:
        """Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.

        Args:
            options: A request to append a chunk to an open write stream.

        Returns:
            The chunk was appended
        """
        ...

    @classmethod
    def write_stream_chunk_sync(cls, *args: object, **kwargs: object) -> None:
        """Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.

        Returns:
            The chunk was appended
        """
        options = args[0] if args and isinstance(args[0], IoWriteStreamChunkOptions) else IoWriteStreamChunkOptions(*args, **kwargs)
        IOAPI(cls._configuration()).write_stream_chunk_sync(IoWriteStreamChunkRequest(**to_kwargs(options)))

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

    @overload
    @classmethod
    def write_string_sync(cls, path: str, content: str) -> IoWriteTextResult:
        """Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.

        Args:
            path: The destination file path.
            content: The UTF-8 text to write.

        Returns:
            The written text, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def write_string_sync(cls, options: IoWriteTextOptions) -> IoWriteTextResult:
        """Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.

        Args:
            options: A request to write UTF-8 text to a file.

        Returns:
            The written text, resolved file path and persisted flag
        """
        ...

    @classmethod
    def write_string_sync(cls, *args: object, **kwargs: object) -> IoWriteTextResult:
        """Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.

        Returns:
            The written text, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoWriteTextOptions) else IoWriteTextOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).write_string_sync(IoWriteTextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def write_sync(cls, path: str, content: List[int]) -> IoWriteResult:
        """Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.

        Args:
            path: The destination file path.
            content: The bytes to write.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @overload
    @classmethod
    def write_sync(cls, options: IoWriteOptions) -> IoWriteResult:
        """Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.

        Args:
            options: A request to write raw bytes to a file.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        ...

    @classmethod
    def write_sync(cls, *args: object, **kwargs: object) -> IoWriteResult:
        """Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.

        Returns:
            The written bytes, resolved file path and persisted flag
        """
        options = args[0] if args and isinstance(args[0], IoWriteOptions) else IoWriteOptions(*args, **kwargs)
        return IOAPI(cls._configuration()).write_sync(IoWriteRequest(**to_kwargs(options)))
