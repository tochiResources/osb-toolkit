from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.io.sqlite_api import SqliteAPI
from osbtk.models.api.io.io_read_result import IoReadResult
from osbtk.models.api.io.sqlite_batch_request import SqliteBatchRequest
from osbtk.models.io.sqlite_defaults import SqliteDefaults
from osbtk.models.api.io.sqlite_execute_result import SqliteExecuteResult
from osbtk.models.io.sqlite_file_columns import SqliteFileColumns
from osbtk.models.api.io.sqlite_handle_request import SqliteHandleRequest
from osbtk.models.api.io.sqlite_handle_result import SqliteHandleResult
from osbtk.models.api.io.sqlite_migrate_request import SqliteMigrateRequest
from osbtk.models.api.io.sqlite_migrate_result import SqliteMigrateResult
from osbtk.models.io.sqlite_migration import SqliteMigration
from osbtk.models.api.io.sqlite_mount_request import SqliteMountRequest
from osbtk.models.api.io.sqlite_open_request import SqliteOpenRequest
from osbtk.models.api.io.sqlite_query_result import SqliteQueryResult
from osbtk.models.api.io.sqlite_set_defaults_request import SqliteSetDefaultsRequest
from osbtk.models.api.io.sqlite_statement_request import SqliteStatementRequest
from osbtk.models.api.io.sqlite_user_version_request import SqliteUserVersionRequest
from osbtk.client.options import SqliteBatchOptions, SqliteHandleOptions, SqliteMigrateOptions, SqliteMountOptions, SqliteOpenOptions, SqliteSetDefaultsOptions, SqliteStatementOptions, SqliteUserVersionOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Sqlite(ABC):
    """The stateless osb_client `Sqlite` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Sqlite` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> SqliteAPI:
        """Returns the generated `Sqlite` API bound to the stateless native bridge."""
        return SqliteAPI(cls._configuration())

    @overload
    @classmethod
    def close(cls, handle: int) -> None:
        """Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.

        Args:
            handle: The database handle from `Sqlite.open`.

        Returns:
            The database was closed
        """
        ...

    @overload
    @classmethod
    def close(cls, options: SqliteHandleOptions) -> None:
        """Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.

        Args:
            options: A request naming an open database.

        Returns:
            The database was closed
        """
        ...

    @classmethod
    def close(cls, *args: object, **kwargs: object) -> None:
        """Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.

        Returns:
            The database was closed
        """
        options = args[0] if args and isinstance(args[0], SqliteHandleOptions) else SqliteHandleOptions(*args, **kwargs)
        SqliteAPI(cls._configuration()).close(SqliteHandleRequest(**to_kwargs(options)))

    @classmethod
    def defaults(cls) -> SqliteDefaults:
        """Return the settings the `Sqlite` operations use when a request leaves them out: the default database path, the file table and its columns, and the schema version stamped on new databases.

        Returns:
            The current defaults
        """
        return SqliteAPI(cls._configuration()).defaults()

    @overload
    @classmethod
    def execute(cls, handle: int, sql: str) -> SqliteExecuteResult:
        """Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

        Args:
            handle: The database handle from `Sqlite.open`.
            sql: The SQL statement.

        Returns:
            What the statement changed
        """
        ...

    @overload
    @classmethod
    def execute(cls, handle: int, sql: str, *, params: Optional[Any] = None) -> SqliteExecuteResult:
        """Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

        Args:
            handle: The database handle from `Sqlite.open`.
            sql: The SQL statement.

        Returns:
            What the statement changed
        """
        ...

    @overload
    @classmethod
    def execute(cls, options: SqliteStatementOptions) -> SqliteExecuteResult:
        """Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

        Args:
            options: One SQL statement and its parameters.

        Returns:
            What the statement changed
        """
        ...

    @classmethod
    def execute(cls, *args: object, **kwargs: object) -> SqliteExecuteResult:
        """Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

        Returns:
            What the statement changed
        """
        options = args[0] if args and isinstance(args[0], SqliteStatementOptions) else SqliteStatementOptions(*args, **kwargs)
        return SqliteAPI(cls._configuration()).execute(SqliteStatementRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def execute_batch(cls, handle: int, sql: str) -> None:
        """Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.

        Args:
            handle: The database handle from `Sqlite.open`.
            sql: The SQL statements.

        Returns:
            The statements ran
        """
        ...

    @overload
    @classmethod
    def execute_batch(cls, options: SqliteBatchOptions) -> None:
        """Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.

        Args:
            options: Several `;`-separated statements without parameters.

        Returns:
            The statements ran
        """
        ...

    @classmethod
    def execute_batch(cls, *args: object, **kwargs: object) -> None:
        """Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.

        Returns:
            The statements ran
        """
        options = args[0] if args and isinstance(args[0], SqliteBatchOptions) else SqliteBatchOptions(*args, **kwargs)
        SqliteAPI(cls._configuration()).execute_batch(SqliteBatchRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def migrate(cls, handle: int, migrations: List[SqliteMigration]) -> SqliteMigrateResult:
        """Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.

        Args:
            handle: The database handle from `Sqlite.open`.
            migrations: The migrations, in any order; those above the database's version and up to the target run in version order.

        Returns:
            What the run did
        """
        ...

    @overload
    @classmethod
    def migrate(cls, handle: int, migrations: List[SqliteMigration], *, targetVersion: Optional[int] = None) -> SqliteMigrateResult:
        """Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.

        Args:
            handle: The database handle from `Sqlite.open`.
            migrations: The migrations, in any order; those above the database's version and up to the target run in version order.

        Returns:
            What the run did
        """
        ...

    @overload
    @classmethod
    def migrate(cls, options: SqliteMigrateOptions) -> SqliteMigrateResult:
        """Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.

        Args:
            options: A request to migrate a database's schema.

        Returns:
            What the run did
        """
        ...

    @classmethod
    def migrate(cls, *args: object, **kwargs: object) -> SqliteMigrateResult:
        """Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.

        Returns:
            What the run did
        """
        options = args[0] if args and isinstance(args[0], SqliteMigrateOptions) else SqliteMigrateOptions(*args, **kwargs)
        return SqliteAPI(cls._configuration()).migrate(SqliteMigrateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def mount(cls, handle: int) -> None:
        """Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.

        Args:
            handle: The database handle from `Sqlite.open`.

        Returns:
            The database was mounted
        """
        ...

    @overload
    @classmethod
    def mount(cls, handle: int, *, columns: Optional[SqliteFileColumns] = None, table: Optional[str] = None) -> None:
        """Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.

        Args:
            handle: The database handle from `Sqlite.open`.

        Returns:
            The database was mounted
        """
        ...

    @overload
    @classmethod
    def mount(cls, options: SqliteMountOptions) -> None:
        """Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.

        Args:
            options: A request to mount a database as the `IO` file system.

        Returns:
            The database was mounted
        """
        ...

    @classmethod
    def mount(cls, *args: object, **kwargs: object) -> None:
        """Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.

        Returns:
            The database was mounted
        """
        options = args[0] if args and isinstance(args[0], SqliteMountOptions) else SqliteMountOptions(*args, **kwargs)
        SqliteAPI(cls._configuration()).mount(SqliteMountRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def open(cls) -> SqliteHandleResult:
        """Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.

        Returns:
            The database handle
        """
        ...

    @overload
    @classmethod
    def open(cls, create: Optional[bool]) -> SqliteHandleResult:
        """Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.

        Args:
            create: Create the file when it is missing (default `true`; ignored when read-only).

        Returns:
            The database handle
        """
        ...

    @overload
    @classmethod
    def open(cls, create: Optional[bool], *, path: Optional[str] = None, readonly: Optional[bool] = None) -> SqliteHandleResult:
        """Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.

        Args:
            create: Create the file when it is missing (default `true`; ignored when read-only).

        Returns:
            The database handle
        """
        ...

    @overload
    @classmethod
    def open(cls, options: SqliteOpenOptions) -> SqliteHandleResult:
        """Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.

        Args:
            options: A request to open a SQLite database.

        Returns:
            The database handle
        """
        ...

    @classmethod
    def open(cls, *args: object, **kwargs: object) -> SqliteHandleResult:
        """Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.

        Returns:
            The database handle
        """
        options = args[0] if args and isinstance(args[0], SqliteOpenOptions) else SqliteOpenOptions(*args, **kwargs)
        return SqliteAPI(cls._configuration()).open(SqliteOpenRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def query(cls, handle: int, sql: str) -> SqliteQueryResult:
        """Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

        Args:
            handle: The database handle from `Sqlite.open`.
            sql: The SQL statement.

        Returns:
            The column names and rows
        """
        ...

    @overload
    @classmethod
    def query(cls, handle: int, sql: str, *, params: Optional[Any] = None) -> SqliteQueryResult:
        """Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

        Args:
            handle: The database handle from `Sqlite.open`.
            sql: The SQL statement.

        Returns:
            The column names and rows
        """
        ...

    @overload
    @classmethod
    def query(cls, options: SqliteStatementOptions) -> SqliteQueryResult:
        """Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

        Args:
            options: One SQL statement and its parameters.

        Returns:
            The column names and rows
        """
        ...

    @classmethod
    def query(cls, *args: object, **kwargs: object) -> SqliteQueryResult:
        """Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

        Returns:
            The column names and rows
        """
        options = args[0] if args and isinstance(args[0], SqliteStatementOptions) else SqliteStatementOptions(*args, **kwargs)
        return SqliteAPI(cls._configuration()).query(SqliteStatementRequest(**to_kwargs(options)))

    @classmethod
    def reset_defaults(cls) -> SqliteDefaults:
        """Restore the built-in defaults (`osbtk.db`, the `osbtk_files` table with `path`, `is_dir`, `data` and `modified` columns, no schema version).

        Returns:
            The built-in defaults
        """
        return SqliteAPI(cls._configuration()).reset_defaults()

    @overload
    @classmethod
    def save(cls, handle: int) -> bool:
        """Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.

        Args:
            handle: The database handle from `Sqlite.open`.

        Returns:
            Whether the database was written
        """
        ...

    @overload
    @classmethod
    def save(cls, options: SqliteHandleOptions) -> bool:
        """Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.

        Args:
            options: A request naming an open database.

        Returns:
            Whether the database was written
        """
        ...

    @classmethod
    def save(cls, *args: object, **kwargs: object) -> bool:
        """Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.

        Returns:
            Whether the database was written
        """
        options = args[0] if args and isinstance(args[0], SqliteHandleOptions) else SqliteHandleOptions(*args, **kwargs)
        return SqliteAPI(cls._configuration()).save(SqliteHandleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def serialize(cls, handle: int) -> IoReadResult:
        """Return the serialized bytes of a database (the content of a `.db` file).

        Args:
            handle: The database handle from `Sqlite.open`.

        Returns:
            The database file bytes
        """
        ...

    @overload
    @classmethod
    def serialize(cls, options: SqliteHandleOptions) -> IoReadResult:
        """Return the serialized bytes of a database (the content of a `.db` file).

        Args:
            options: A request naming an open database.

        Returns:
            The database file bytes
        """
        ...

    @classmethod
    def serialize(cls, *args: object, **kwargs: object) -> IoReadResult:
        """Return the serialized bytes of a database (the content of a `.db` file).

        Returns:
            The database file bytes
        """
        options = args[0] if args and isinstance(args[0], SqliteHandleOptions) else SqliteHandleOptions(*args, **kwargs)
        return SqliteAPI(cls._configuration()).serialize(SqliteHandleRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def set_defaults(cls) -> SqliteDefaults:
        """Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.

        Returns:
            The defaults after the change
        """
        ...

    @overload
    @classmethod
    def set_defaults(cls, columns: Optional[SqliteFileColumns]) -> SqliteDefaults:
        """Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.

        Args:
            columns: The file table's column names; only the given ones change.

        Returns:
            The defaults after the change
        """
        ...

    @overload
    @classmethod
    def set_defaults(cls, columns: Optional[SqliteFileColumns], *, path: Optional[str] = None, table: Optional[str] = None, userVersion: Optional[int] = None) -> SqliteDefaults:
        """Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.

        Args:
            columns: The file table's column names; only the given ones change.

        Returns:
            The defaults after the change
        """
        ...

    @overload
    @classmethod
    def set_defaults(cls, options: SqliteSetDefaultsOptions) -> SqliteDefaults:
        """Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.

        Args:
            options: A `Sqlite.setDefaults` request: only the given fields change.

        Returns:
            The defaults after the change
        """
        ...

    @classmethod
    def set_defaults(cls, *args: object, **kwargs: object) -> SqliteDefaults:
        """Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.

        Returns:
            The defaults after the change
        """
        options = args[0] if args and isinstance(args[0], SqliteSetDefaultsOptions) else SqliteSetDefaultsOptions(*args, **kwargs)
        return SqliteAPI(cls._configuration()).set_defaults(SqliteSetDefaultsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def set_user_version(cls, handle: int, version: int) -> None:
        """Set a database's schema version (`PRAGMA user_version`).

        Args:
            handle: The database handle from `Sqlite.open`.
            version: The schema version (`PRAGMA user_version`).

        Returns:
            The schema version was set
        """
        ...

    @overload
    @classmethod
    def set_user_version(cls, options: SqliteUserVersionOptions) -> None:
        """Set a database's schema version (`PRAGMA user_version`).

        Args:
            options: A request to set a database's schema version.

        Returns:
            The schema version was set
        """
        ...

    @classmethod
    def set_user_version(cls, *args: object, **kwargs: object) -> None:
        """Set a database's schema version (`PRAGMA user_version`).

        Returns:
            The schema version was set
        """
        options = args[0] if args and isinstance(args[0], SqliteUserVersionOptions) else SqliteUserVersionOptions(*args, **kwargs)
        SqliteAPI(cls._configuration()).set_user_version(SqliteUserVersionRequest(**to_kwargs(options)))

    @classmethod
    def unmount(cls) -> None:
        """Return the `IO` operations to the file system below the mounted database.

        Returns:
            The database was unmounted
        """
        SqliteAPI(cls._configuration()).unmount()

    @overload
    @classmethod
    def user_version(cls, handle: int) -> float:
        """Return a database's schema version (`PRAGMA user_version`), for migrations.

        Args:
            handle: The database handle from `Sqlite.open`.

        Returns:
            The schema version
        """
        ...

    @overload
    @classmethod
    def user_version(cls, options: SqliteHandleOptions) -> float:
        """Return a database's schema version (`PRAGMA user_version`), for migrations.

        Args:
            options: A request naming an open database.

        Returns:
            The schema version
        """
        ...

    @classmethod
    def user_version(cls, *args: object, **kwargs: object) -> float:
        """Return a database's schema version (`PRAGMA user_version`), for migrations.

        Returns:
            The schema version
        """
        options = args[0] if args and isinstance(args[0], SqliteHandleOptions) else SqliteHandleOptions(*args, **kwargs)
        return SqliteAPI(cls._configuration()).user_version(SqliteHandleRequest(**to_kwargs(options))).value

    @classmethod
    def version(cls) -> str:
        """Return the bundled SQLite library version.

        Returns:
            The SQLite version
        """
        return SqliteAPI(cls._configuration()).version().value
