#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.version",
    tag = "Sqlite",
    operation_id = "Sqlite.version",
    description = "Return the bundled SQLite library version.",
    responses((status = 200, description = "The SQLite version", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_version() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.open",
    tag = "Sqlite",
    operation_id = "Sqlite.open",
    description = "Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.",
    request_body = SqliteOpenRequest,
    responses((status = 200, description = "The database handle", body = SqliteHandleResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_open() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.execute",
    tag = "Sqlite",
    operation_id = "Sqlite.execute",
    description = "Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.",
    request_body = SqliteStatementRequest,
    responses((status = 200, description = "What the statement changed", body = SqliteExecuteResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_execute() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.executeBatch",
    tag = "Sqlite",
    operation_id = "Sqlite.executeBatch",
    description = "Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.",
    request_body = SqliteBatchRequest,
    responses((status = 200, description = "The statements ran", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_execute_batch() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.query",
    tag = "Sqlite",
    operation_id = "Sqlite.query",
    description = "Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.",
    request_body = SqliteStatementRequest,
    responses((status = 200, description = "The column names and rows", body = SqliteQueryResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_query() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.save",
    tag = "Sqlite",
    operation_id = "Sqlite.save",
    description = "Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.",
    request_body = SqliteHandleRequest,
    responses((status = 200, description = "Whether the database was written", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_save() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.close",
    tag = "Sqlite",
    operation_id = "Sqlite.close",
    description = "Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.",
    request_body = SqliteHandleRequest,
    responses((status = 200, description = "The database was closed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_close() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.serialize",
    tag = "Sqlite",
    operation_id = "Sqlite.serialize",
    description = "Return the serialized bytes of a database (the content of a `.db` file).",
    request_body = SqliteHandleRequest,
    responses((status = 200, description = "The database file bytes", body = IoReadResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_serialize() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.mount",
    tag = "Sqlite",
    operation_id = "Sqlite.mount",
    description = "Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.",
    request_body = SqliteMountRequest,
    responses((status = 200, description = "The database was mounted", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_mount() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.unmount",
    tag = "Sqlite",
    operation_id = "Sqlite.unmount",
    description = "Return the `IO` operations to the file system below the mounted database.",
    responses((status = 200, description = "The database was unmounted", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_unmount() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.defaults",
    tag = "Sqlite",
    operation_id = "Sqlite.defaults",
    description = "Return the settings the `Sqlite` operations use when a request leaves them out: the default database path, the file table and its columns, and the schema version stamped on new databases.",
    responses((status = 200, description = "The current defaults", body = SqliteDefaults))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_defaults() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.setDefaults",
    tag = "Sqlite",
    operation_id = "Sqlite.setDefaults",
    description = "Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.",
    request_body = SqliteSetDefaultsRequest,
    responses((status = 200, description = "The defaults after the change", body = SqliteDefaults))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_set_defaults() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.resetDefaults",
    tag = "Sqlite",
    operation_id = "Sqlite.resetDefaults",
    description = "Restore the built-in defaults (`osbtk.db`, the `osbtk_files` table with `path`, `is_dir`, `data` and `modified` columns, no schema version).",
    responses((status = 200, description = "The built-in defaults", body = SqliteDefaults))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_reset_defaults() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.userVersion",
    tag = "Sqlite",
    operation_id = "Sqlite.userVersion",
    description = "Return a database's schema version (`PRAGMA user_version`), for migrations.",
    request_body = SqliteHandleRequest,
    responses((status = 200, description = "The schema version", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_user_version() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.setUserVersion",
    tag = "Sqlite",
    operation_id = "Sqlite.setUserVersion",
    description = "Set a database's schema version (`PRAGMA user_version`).",
    request_body = SqliteUserVersionRequest,
    responses((status = 200, description = "The schema version was set", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_set_user_version() {}

#[utoipa::path(
    post,
    path = "/bridge/Sqlite.migrate",
    tag = "Sqlite",
    operation_id = "Sqlite.migrate",
    description = "Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.",
    request_body = SqliteMigrateRequest,
    responses((status = 200, description = "What the run did", body = SqliteMigrateResult))
)]
#[allow(dead_code)]
pub(crate) fn sqlite_migrate() {}
