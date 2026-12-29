//! SQLite for osbTK.
//!
//! Databases are opened by path and addressed by a numeric handle, so every SDK
//! reaches them through the stateless JSON bridge:
//!
//! - On the native file system a database file is opened directly and every
//!   change is written as it happens.
//! - Anywhere else (a WASM host, the memory context, or another mounted
//!   database) the file is read through `osb_core::io` into an in-memory
//!   database, and [`save`] (or [`close`]) writes it back the same way.
//!
//! What `osbTK` picks when a call leaves it out (the database path, the file
//! table and its columns, the schema version stamped on new databases) is a
//! process-wide [`Defaults`], changed with [`set_defaults`].
//!
//! SQL parameters and result values are JSON: `null`, booleans (stored as
//! `0`/`1`), numbers, strings, and blobs as `{"$blob": [bytes]}`.
//!
//! [`mount`] makes a database (one table of it, `osbtk_files` by default) the file system that every `osb_core::io`
//! operation (and so the `IO` class and the project tools) reads and writes:
//! one portable file that holds a whole project.

mod fs;
mod migrate;

use std::collections::HashMap;
use std::sync::{LazyLock, Mutex, MutexGuard};

use rusqlite::types::{Value as SqlValue, ValueRef};
use rusqlite::{Connection, OpenFlags, MAIN_DB};
use serde_json::{Map, Number, Value};

pub use fs::{identifier, mount, mounted, unmount, FileTable};
pub use migrate::{migrate, Migrated, Migration};

/// The SQLite library version.
pub fn sqlite_version() -> &'static str {
    rusqlite::version()
}

/// What the other functions use when a call leaves a setting out.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct Defaults {
    /// The database [`open`] uses when given no path (default `osbtk.db`).
    pub path: String,
    /// The table and columns [`mount`] stores files in when given none.
    pub file_table: FileTable,
    /// The schema version (`PRAGMA user_version`) [`open`] stamps on a
    /// database it creates (default none: SQLite's `0`).
    pub user_version: Option<i64>,
}

impl Default for Defaults {
    fn default() -> Self {
        Self {
            path: "osbtk.db".into(),
            file_table: FileTable::default(),
            user_version: None,
        }
    }
}

static DEFAULTS: LazyLock<Mutex<Defaults>> = LazyLock::new(Mutex::default);

fn defaults_slot() -> MutexGuard<'static, Defaults> {
    DEFAULTS.lock().unwrap_or_else(|error| error.into_inner())
}

/// The current defaults.
pub fn defaults() -> Defaults {
    defaults_slot().clone()
}

/// Replaces the defaults (for the whole process) after checking them.
pub fn set_defaults(defaults: Defaults) -> Result<(), String> {
    defaults.file_table.validate()?;
    if defaults.path.trim().is_empty() {
        return Err("the default SQLite database path cannot be empty".into());
    }
    *defaults_slot() = defaults;
    Ok(())
}

struct Database {
    connection: Connection,
    /// The file the database was opened from, when it has one.
    path: Option<String>,
    /// Whether the database lives in memory and [`save`] writes it to `path`.
    buffered: bool,
    readonly: bool,
}

#[derive(Default)]
struct Databases {
    next: u64,
    open: HashMap<u64, Database>,
}

static DATABASES: LazyLock<Mutex<Databases>> = LazyLock::new(Mutex::default);

/// The number of open database handles.
pub fn open_count() -> usize {
    databases().open.len()
}

fn databases() -> MutexGuard<'static, Databases> {
    DATABASES.lock().unwrap_or_else(|error| error.into_inner())
}

fn with_database<T>(
    handle: u64,
    action: impl FnOnce(&mut Database) -> Result<T, String>,
) -> Result<T, String> {
    let mut databases = databases();
    let database = databases
        .open
        .get_mut(&handle)
        .ok_or_else(|| format!("no open SQLite database with handle {handle}"))?;
    action(database)
}

fn sql_error(error: rusqlite::Error) -> String {
    error.to_string()
}

/// How [`open`] opens a database.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct OpenOptions {
    /// Open the database read-only.
    pub readonly: bool,
    /// Create the file when it is missing (ignored when `readonly`).
    pub create: bool,
}

impl Default for OpenOptions {
    fn default() -> Self {
        Self {
            readonly: false,
            create: true,
        }
    }
}

/// The longest SQL text one call may run (10 MiB).
pub const MAX_SQL_LENGTH: i32 = 10 * 1024 * 1024;

/// Locks a new connection down. Against injection, values only ever reach SQL as
/// bound parameters and [`execute`]/[`query`] run exactly one statement
/// (rusqlite refuses trailing statements), so a value cannot smuggle in a
/// second one. On top of that:
/// - defensive mode: no `writable_schema` or other ways to corrupt the file;
/// - untrusted schema: functions and virtual tables with side effects cannot
///   run from views, triggers or defaults stored in a (possibly foreign)
///   database file;
/// - no double-quoted string literals, so a misquoted identifier fails
///   instead of silently becoming a string;
/// - no `ATTACH`, so SQL cannot open other files on the disk;
/// - SQL text limited to [`MAX_SQL_LENGTH`].
///
/// Extension loading stays off (SQLite's default; it is never enabled).
fn harden(connection: &Connection) -> Result<(), String> {
    use rusqlite::config::DbConfig;
    use rusqlite::limits::Limit;
    for (setting, on) in [
        (DbConfig::SQLITE_DBCONFIG_DEFENSIVE, true),
        (DbConfig::SQLITE_DBCONFIG_TRUSTED_SCHEMA, false),
        (DbConfig::SQLITE_DBCONFIG_DQS_DML, false),
        (DbConfig::SQLITE_DBCONFIG_DQS_DDL, false),
    ] {
        connection.set_db_config(setting, on).map_err(sql_error)?;
    }
    connection
        .set_limit(Limit::SQLITE_LIMIT_ATTACHED, 0)
        .map_err(sql_error)?;
    connection
        .set_limit(Limit::SQLITE_LIMIT_SQL_LENGTH, MAX_SQL_LENGTH)
        .map_err(sql_error)?;
    Ok(())
}

/// Opens a database and returns its handle. `path` is a file path, or
/// `:memory:` for a database that lives only in memory; `None` opens the
/// default path ([`Defaults::path`]). A database this creates gets the default
/// schema version ([`Defaults::user_version`]), when there is one.
pub fn open(path: Option<&str>, options: OpenOptions) -> Result<u64, String> {
    let defaults = defaults();
    let path = path.unwrap_or(&defaults.path);
    let in_memory = path.is_empty() || path == ":memory:";
    let mut created = in_memory;
    let direct =
        !in_memory && !cfg!(target_arch = "wasm32") && osb_core::io::uses_native_filesystem();
    let database = if in_memory {
        Database {
            connection: Connection::open_in_memory().map_err(sql_error)?,
            path: None,
            buffered: false,
            readonly: options.readonly,
        }
    } else if direct {
        let mut flags = OpenFlags::SQLITE_OPEN_URI | OpenFlags::SQLITE_OPEN_NO_MUTEX;
        flags |= if options.readonly {
            OpenFlags::SQLITE_OPEN_READ_ONLY
        } else if options.create {
            OpenFlags::SQLITE_OPEN_READ_WRITE | OpenFlags::SQLITE_OPEN_CREATE
        } else {
            OpenFlags::SQLITE_OPEN_READ_WRITE
        };
        created = !std::path::Path::new(path).exists();
        Database {
            connection: Connection::open_with_flags(path, flags).map_err(sql_error)?,
            path: Some(path.to_string()),
            buffered: false,
            readonly: options.readonly,
        }
    } else {
        let mut connection = Connection::open_in_memory().map_err(sql_error)?;
        if osb_core::io::is_file(path) {
            let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
            let size = bytes.len();
            connection
                .deserialize_read_exact(MAIN_DB, bytes.as_slice(), size, options.readonly)
                .map_err(sql_error)?;
        } else if options.readonly || !options.create {
            return Err(format!("SQLite database not found: {path}"));
        } else {
            created = true;
        }
        Database {
            connection,
            path: Some(path.to_string()),
            buffered: true,
            readonly: options.readonly,
        }
    };
    harden(&database.connection)?;
    if let (true, false, Some(version)) = (created, options.readonly, defaults.user_version) {
        database
            .connection
            .pragma_update(None, "user_version", version)
            .map_err(sql_error)?;
    }
    let mut databases = databases();
    databases.next += 1;
    let handle = databases.next;
    databases.open.insert(handle, database);
    Ok(handle)
}

/// What [`execute`] changed.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct Execution {
    /// The rows the statement inserted, updated or deleted.
    pub changes: u64,
    /// The rowid of the last inserted row.
    pub last_insert_rowid: i64,
}

/// Runs one statement with parameters (a JSON array for `?` placeholders, or
/// an object for named ones, with or without the leading `:`, `@` or `$`).
pub fn execute(handle: u64, sql: &str, params: Option<&Value>) -> Result<Execution, String> {
    with_database(handle, |database| {
        let connection = &database.connection;
        let mut statement = connection.prepare(sql).map_err(sql_error)?;
        bind(&mut statement, params)?;
        let changes = statement.raw_execute().map_err(sql_error)? as u64;
        Ok(Execution {
            changes,
            last_insert_rowid: connection.last_insert_rowid(),
        })
    })
}

/// Runs several `;`-separated statements without parameters.
pub fn execute_batch(handle: u64, sql: &str) -> Result<(), String> {
    with_database(handle, |database| {
        database.connection.execute_batch(sql).map_err(sql_error)
    })
}

/// The rows of a query: the column names and one array of values per row.
#[derive(Debug, Clone, PartialEq)]
pub struct Rows {
    /// The result column names.
    pub columns: Vec<String>,
    /// One value per column, per row.
    pub rows: Vec<Vec<Value>>,
}

impl Rows {
    /// The rows as objects keyed by column name.
    pub fn objects(&self) -> Vec<Map<String, Value>> {
        self.rows
            .iter()
            .map(|row| {
                self.columns
                    .iter()
                    .cloned()
                    .zip(row.iter().cloned())
                    .collect()
            })
            .collect()
    }
}

/// Runs a query and returns every row.
pub fn query(handle: u64, sql: &str, params: Option<&Value>) -> Result<Rows, String> {
    with_database(handle, |database| {
        let mut statement = database.connection.prepare(sql).map_err(sql_error)?;
        bind(&mut statement, params)?;
        let columns: Vec<String> = statement.column_names().map(str::to_string).collect();
        let count = columns.len();
        let mut raw = statement.raw_query();
        let mut rows = Vec::new();
        while let Some(row) = raw.next().map_err(sql_error)? {
            let mut values = Vec::with_capacity(count);
            for index in 0..count {
                values.push(to_json(row.get_ref(index).map_err(sql_error)?));
            }
            rows.push(values);
        }
        Ok(Rows { columns, rows })
    })
}

/// Writes an in-memory copy of a database file back to its path. A database
/// opened directly on the native file system is already saved, so this only
/// returns `false`, as it does for `:memory:` databases.
pub fn save(handle: u64) -> Result<bool, String> {
    let (path, bytes) = with_database(handle, |database| {
        let Some(path) = database.path.clone().filter(|_| database.buffered) else {
            return Ok(None);
        };
        if database.readonly {
            return Err(format!("the SQLite database is read-only: {path}"));
        }
        let data = database.connection.serialize(MAIN_DB).map_err(sql_error)?;
        Ok(Some((path, data.to_vec())))
    })?
    .map_or((None, Vec::new()), |(path, bytes)| (Some(path), bytes));
    let Some(path) = path else {
        return Ok(false);
    };
    // A database stored inside the mounted one would be written into itself;
    // the mount is lifted while the file is written to the layer below it.
    fs::without_mount(handle, || osb_core::io::write(&path, &bytes))
        .map_err(|error| error.to_string())?;
    Ok(true)
}

/// What [`clear_tables`] removed.
#[derive(Debug, Clone, Default, PartialEq, Eq)]
pub struct ClearedTables {
    /// The tables emptied, in schema order.
    pub tables: Vec<String>,
    /// The rows deleted across them.
    pub rows: u64,
}

/// Deletes every row of the database's tables, except SQLite's own and those
/// named in `keep` (ignoring ASCII case), in one transaction, then compacts the
/// file with `VACUUM`. The tables themselves stay. A buffered database is
/// written back by [`save`] or [`close`].
pub fn clear_tables(handle: u64, keep: &[String]) -> Result<ClearedTables, String> {
    with_database(handle, |database| {
        if database.readonly {
            return Err("the SQLite database is read-only".to_string());
        }
        let connection = &database.connection;
        let names: Vec<String> = {
            let mut statement = connection
                .prepare(
                    "SELECT name FROM sqlite_master WHERE type = 'table' \
                     AND name NOT LIKE 'sqlite\\_%' ESCAPE '\\' ORDER BY rowid",
                )
                .map_err(sql_error)?;
            let rows = statement
                .query_map([], |row| row.get::<_, String>(0))
                .map_err(sql_error)?;
            rows.collect::<Result<_, _>>().map_err(sql_error)?
        };
        let mut cleared = ClearedTables::default();
        let transaction = connection.unchecked_transaction().map_err(sql_error)?;
        for name in names {
            if keep.iter().any(|kept| kept.eq_ignore_ascii_case(&name)) {
                continue;
            }
            let quoted = name.replace('"', "\"\"");
            let deleted = transaction
                .execute(&format!("DELETE FROM \"{quoted}\""), [])
                .map_err(sql_error)?;
            cleared.rows += deleted as u64;
            cleared.tables.push(name);
        }
        transaction.commit().map_err(sql_error)?;
        // `VACUUM` builds the compacted copy in an attached temporary database,
        // which the hardening forbids; lift that for this one fixed statement.
        use rusqlite::limits::Limit;
        connection
            .set_limit(Limit::SQLITE_LIMIT_ATTACHED, 1)
            .map_err(sql_error)?;
        let vacuumed = connection.execute_batch("VACUUM").map_err(sql_error);
        connection
            .set_limit(Limit::SQLITE_LIMIT_ATTACHED, 0)
            .map_err(sql_error)?;
        vacuumed?;
        Ok(cleared)
    })
}

/// Saves a buffered database (see [`save`]) and closes it. A mounted database
/// is unmounted first.
pub fn close(handle: u64) -> Result<(), String> {
    if !databases().open.contains_key(&handle) {
        return Err(format!("no open SQLite database with handle {handle}"));
    }
    if mounted() == Some(handle) {
        unmount();
    }
    let readonly = with_database(handle, |database| Ok(database.readonly))?;
    if !readonly {
        save(handle)?;
    }
    databases().open.remove(&handle);
    Ok(())
}

/// The serialized bytes of a database (the content of a `.db` file).
pub fn serialize(handle: u64) -> Result<Vec<u8>, String> {
    with_database(handle, |database| {
        Ok(database
            .connection
            .serialize(MAIN_DB)
            .map_err(sql_error)?
            .to_vec())
    })
}

/// A database's schema version (`PRAGMA user_version`), for migrations.
pub fn user_version(handle: u64) -> Result<i64, String> {
    with_database(handle, |database| {
        database
            .connection
            .pragma_query_value(None, "user_version", |row| row.get(0))
            .map_err(sql_error)
    })
}

/// Sets a database's schema version (`PRAGMA user_version`).
pub fn set_user_version(handle: u64, version: i64) -> Result<(), String> {
    with_database(handle, |database| {
        database
            .connection
            .pragma_update(None, "user_version", version)
            .map_err(sql_error)
    })
}

/// The handles of the open databases, ascending.
pub fn handles() -> Vec<u64> {
    let mut handles: Vec<u64> = databases().open.keys().copied().collect();
    handles.sort_unstable();
    handles
}

// ---------------------------------------------------------------- values

fn bind(statement: &mut rusqlite::Statement<'_>, params: Option<&Value>) -> Result<(), String> {
    match params {
        None | Some(Value::Null) => Ok(()),
        Some(Value::Array(values)) => {
            for (index, value) in values.iter().enumerate() {
                statement
                    .raw_bind_parameter(index + 1, from_json(value)?)
                    .map_err(sql_error)?;
            }
            Ok(())
        }
        Some(Value::Object(values)) => {
            for (name, value) in values {
                let index = [String::new(), ":".into(), "@".into(), "$".into()]
                    .iter()
                    .find_map(|prefix| {
                        let key = if name.starts_with([':', '@', '$']) {
                            name.clone()
                        } else {
                            format!("{prefix}{name}")
                        };
                        statement.parameter_index(&key).ok().flatten()
                    })
                    .ok_or_else(|| format!("the statement has no parameter named `{name}`"))?;
                statement
                    .raw_bind_parameter(index, from_json(value)?)
                    .map_err(sql_error)?;
            }
            Ok(())
        }
        Some(other) => Err(format!(
            "SQL parameters must be an array or an object, not {other}"
        )),
    }
}

/// A JSON value as an SQLite value.
fn from_json(value: &Value) -> Result<SqlValue, String> {
    Ok(match value {
        Value::Null => SqlValue::Null,
        Value::Bool(flag) => SqlValue::Integer(i64::from(*flag)),
        Value::Number(number) => match number.as_i64() {
            Some(integer) => SqlValue::Integer(integer),
            None => SqlValue::Real(number.as_f64().unwrap_or(f64::NAN)),
        },
        Value::String(text) => SqlValue::Text(text.clone()),
        Value::Object(object) if object.len() == 1 && object.contains_key("$blob") => {
            let bytes = object["$blob"]
                .as_array()
                .ok_or("`$blob` must be an array of bytes")?
                .iter()
                .map(|byte| {
                    byte.as_u64()
                        .filter(|byte| *byte <= 255)
                        .map(|byte| byte as u8)
                        .ok_or("`$blob` must be an array of bytes (0-255)")
                })
                .collect::<Result<Vec<u8>, _>>()?;
            SqlValue::Blob(bytes)
        }
        // Other arrays and objects are stored as their JSON text.
        other => SqlValue::Text(other.to_string()),
    })
}

/// An SQLite value as JSON.
fn to_json(value: ValueRef<'_>) -> Value {
    match value {
        ValueRef::Null => Value::Null,
        ValueRef::Integer(integer) => Value::Number(integer.into()),
        ValueRef::Real(real) => Number::from_f64(real).map_or(Value::Null, Value::Number),
        ValueRef::Text(text) => Value::String(String::from_utf8_lossy(text).into_owned()),
        ValueRef::Blob(bytes) => {
            let mut object = Map::new();
            object.insert(
                "$blob".into(),
                Value::Array(bytes.iter().map(|byte| Value::from(*byte)).collect()),
            );
            Value::Object(object)
        }
    }
}

#[cfg(test)]
mod tests;
