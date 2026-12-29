//! Wire types for the `Sqlite` class.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// A request to open a SQLite database.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SqliteOpenRequest {
    /// The database file path, or `:memory:` for a database that lives only in
    /// memory (default: the configured default path, `osbtk.db` unless changed
    /// with `Sqlite.setDefaults`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// Open the database read-only (default `false`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub readonly: Option<bool>,
    /// Create the file when it is missing (default `true`; ignored when read-only).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub create: Option<bool>,
}

/// An open database.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct SqliteHandleResult {
    /// The handle the other `Sqlite` operations take.
    pub handle: u32,
}

/// A request naming an open database.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct SqliteHandleRequest {
    /// The database handle from `Sqlite.open`.
    pub handle: u32,
}

/// A request to mount a database as the `IO` file system.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct SqliteMountRequest {
    /// The database handle from `Sqlite.open`.
    pub handle: u32,
    /// The table that holds the files (default: the configured default table,
    /// `osbtk_files` unless changed; created when missing). ASCII letters,
    /// digits and `_`, not starting with a digit or `sqlite_`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub table: Option<String>,
    /// The column names (each defaults to the configured default column).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub columns: Option<SqliteFileColumns>,
}

/// The column names of a mounted file table. Each is optional in requests.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SqliteFileColumns {
    /// The normalized absolute path, the primary key (default `path`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// `1` for directories, `0` for files (default `is_dir`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub is_dir: Option<String>,
    /// A file's bytes (default `data`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub data: Option<String>,
    /// The modification time in milliseconds since the Unix epoch (default `modified`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub modified: Option<String>,
}

/// What the `Sqlite` operations use when a request leaves a setting out. In a
/// `Sqlite.setDefaults` request every field is optional and only the given
/// ones change.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SqliteDefaults {
    /// The database `Sqlite.open` uses when given no path (default `osbtk.db`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The file table `Sqlite.mount` uses (default `osbtk_files`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub table: Option<String>,
    /// The file table's column names.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub columns: Option<SqliteFileColumns>,
    /// The schema version (`PRAGMA user_version`) stamped on databases
    /// `Sqlite.open` creates; `0` (SQLite's own default) stamps nothing.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub user_version: Option<i64>,
}

/// A `Sqlite.setDefaults` request: only the given fields change.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SqliteSetDefaultsRequest {
    /// The database `Sqlite.open` uses when given no path.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The file table `Sqlite.mount` uses.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub table: Option<String>,
    /// The file table's column names; only the given ones change.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub columns: Option<SqliteFileColumns>,
    /// The schema version stamped on databases `Sqlite.open` creates; `0`
    /// stamps nothing.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub user_version: Option<i64>,
}

/// One schema migration: the SQL that brings a database up to `version`.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct SqliteMigration {
    /// The schema version this step produces (at least 1).
    pub version: i64,
    /// The statements to run (any number, `;`-separated).
    pub sql: String,
}

/// A request to migrate a database's schema.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SqliteMigrateRequest {
    /// The database handle from `Sqlite.open`.
    pub handle: u32,
    /// The migrations, in any order; those above the database's version and
    /// up to the target run in version order.
    pub migrations: Vec<SqliteMigration>,
    /// The version to end at (default: the highest migration version).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub target_version: Option<i64>,
}

/// What a migration run did.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SqliteMigrateResult {
    /// The schema version before the run.
    pub from_version: i64,
    /// The schema version after the run.
    pub to_version: i64,
    /// The versions applied, in order (empty when already up to date).
    pub applied: Vec<i64>,
}

/// A request to set a database's schema version.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct SqliteUserVersionRequest {
    /// The database handle from `Sqlite.open`.
    pub handle: u32,
    /// The schema version (`PRAGMA user_version`).
    pub version: i64,
}

/// One SQL statement and its parameters.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct SqliteStatementRequest {
    /// The database handle from `Sqlite.open`.
    pub handle: u32,
    /// The SQL statement.
    pub sql: String,
    /// The parameters: an array for `?` placeholders, or an object for named
    /// ones (`:name`, `@name` or `$name`, with or without the prefix). Values
    /// are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as
    /// `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub params: Option<serde_json::Value>,
}

/// Several `;`-separated statements without parameters.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct SqliteBatchRequest {
    /// The database handle from `Sqlite.open`.
    pub handle: u32,
    /// The SQL statements.
    pub sql: String,
}

/// What a statement changed.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SqliteExecuteResult {
    /// The rows the statement inserted, updated or deleted.
    pub changes: f64,
    /// The rowid of the last inserted row.
    pub last_insert_rowid: f64,
}

/// The rows of a query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct SqliteQueryResult {
    /// The result column names.
    pub columns: Vec<String>,
    /// One array of values per row, in column order. Values are `null`,
    /// numbers, strings, or blobs as `{"$blob": [bytes]}`.
    pub rows: Vec<Vec<serde_json::Value>>,
}
