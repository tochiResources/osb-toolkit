//! A file system stored in a SQLite database, mountable as the `osb_core::io`
//! host.
//!
//! Files and directories are rows of one table ([`FileTable`]: `osbtk_files`
//! with `path`, `is_dir`, `data` and `modified` columns unless configured),
//! keyed by their
//! normalized absolute path (`/` separators; relative paths are taken from the
//! root). The root directory always exists.

use std::sync::{Arc, Mutex, MutexGuard};

use osb_core::io::{Host, Stat};
use rusqlite::{params, OptionalExtension};

use super::{sql_error, with_database};

const SCHEMA: &str = "CREATE TABLE IF NOT EXISTS {t} (
    {c_path} TEXT PRIMARY KEY NOT NULL,
    {c_dir} INTEGER NOT NULL,
    {c_data} BLOB,
    {c_mod} REAL NOT NULL
)";

static MOUNTED: Mutex<Option<u64>> = Mutex::new(None);

fn mounted_slot() -> MutexGuard<'static, Option<u64>> {
    MOUNTED.lock().unwrap_or_else(|error| error.into_inner())
}

/// The table and columns a mounted file system stores its files in.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct FileTable {
    /// The table (default `osbtk_files`).
    pub table: String,
    /// The column of the normalized absolute path, the primary key (default `path`).
    pub path: String,
    /// The column that is `1` for directories and `0` for files (default `is_dir`).
    pub is_dir: String,
    /// The column of a file's bytes (default `data`).
    pub data: String,
    /// The column of the modification time in ms since the Unix epoch (default `modified`).
    pub modified: String,
}

impl Default for FileTable {
    fn default() -> Self {
        Self {
            table: "osbtk_files".into(),
            path: "path".into(),
            is_dir: "is_dir".into(),
            data: "data".into(),
            modified: "modified".into(),
        }
    }
}

impl FileTable {
    /// Checks every name (see [`identifier`]) and that the columns differ.
    pub fn validate(&self) -> Result<(), String> {
        for name in [
            &self.table,
            &self.path,
            &self.is_dir,
            &self.data,
            &self.modified,
        ] {
            identifier(name)?;
        }
        let columns = [&self.path, &self.is_dir, &self.data, &self.modified];
        for (index, column) in columns.iter().enumerate() {
            if columns[index + 1..]
                .iter()
                .any(|other| other.eq_ignore_ascii_case(column))
            {
                return Err(format!(
                    "the file table uses the column name `{column}` twice"
                ));
            }
        }
        Ok(())
    }

    /// `template` with `{t}` and the `{c_*}` column placeholders replaced by
    /// the quoted names.
    fn render(&self, template: &str) -> String {
        let quote = |name: &str| format!("\"{name}\"");
        template
            .replace("{t}", &quote(&self.table))
            .replace("{c_path}", &quote(&self.path))
            .replace("{c_dir}", &quote(&self.is_dir))
            .replace("{c_data}", &quote(&self.data))
            .replace("{c_mod}", &quote(&self.modified))
    }
}

/// Brings an existing file table up to `layout`: adds the columns an older or
/// hand-made table lacks (directories, contents and times get `0`, `NULL` and
/// `0`). A table without the path column cannot be a file table.
fn upgrade(connection: &rusqlite::Connection, layout: &FileTable) -> Result<(), String> {
    let mut statement = connection
        .prepare(
            &layout
                .render("SELECT name FROM pragma_table_info('{table}')")
                .replace("{table}", &layout.table),
        )
        .map_err(sql_error)?;
    let present: Vec<String> = statement
        .query_map([], |row| row.get::<_, String>(0))
        .map_err(sql_error)?
        .collect::<Result<_, _>>()
        .map_err(sql_error)?;
    let has = |column: &str| present.iter().any(|name| name.eq_ignore_ascii_case(column));
    if !has(&layout.path) {
        return Err(format!(
            "the table `{}` has no `{}` column, so it cannot hold files",
            layout.table, layout.path
        ));
    }
    let additions = [
        (&layout.is_dir, "{c_dir} INTEGER NOT NULL DEFAULT 0"),
        (&layout.data, "{c_data} BLOB"),
        (&layout.modified, "{c_mod} REAL NOT NULL DEFAULT 0"),
    ];
    for (column, definition) in additions {
        if !has(column) {
            connection
                .execute_batch(
                    &layout.render(&format!("ALTER TABLE {{t}} ADD COLUMN {definition}")),
                )
                .map_err(sql_error)?;
        }
    }
    Ok(())
}

/// Checks that `name` is a plain SQL identifier: ASCII letters, digits and
/// `_`, not starting with a digit or `sqlite_`, at most 64 characters. Names
/// are always quoted in statements as well.
pub fn identifier(name: &str) -> Result<(), String> {
    let plain = !name.is_empty()
        && name.len() <= 64
        && !name.starts_with(|c: char| c.is_ascii_digit())
        && name.chars().all(|c| c.is_ascii_alphanumeric() || c == '_');
    if !plain || name.to_ascii_lowercase().starts_with("sqlite_") {
        return Err(format!(
            "`{name}` is not a valid SQLite name: use ASCII letters, digits and `_`, not starting with a digit or `sqlite_`"
        ));
    }
    Ok(())
}

/// Makes a database the file system for every `osb_core::io` operation on
/// every thread, until [`unmount`] (or closing it). Files are rows of
/// `layout`'s table, created when missing. Replaces an earlier mount.
pub fn mount(handle: u64, layout: FileTable) -> Result<(), String> {
    layout.validate()?;
    with_database(handle, |database| {
        if database.readonly {
            return Err("a read-only SQLite database cannot be mounted".to_string());
        }
        database
            .connection
            .execute_batch(&layout.render(SCHEMA))
            .map_err(sql_error)?;
        upgrade(&database.connection, &layout)
    })?;
    *mounted_slot() = Some(handle);
    osb_core::io::install_shared_host(Arc::new(SqliteHost { handle, layout }));
    Ok(())
}

/// Removes the mounted database, returning `osb_core::io` to the file system
/// below it. Returns the handle that was mounted.
pub fn unmount() -> Option<u64> {
    let handle = mounted_slot().take();
    if handle.is_some() {
        osb_core::io::take_shared_host();
    }
    handle
}

/// The handle of the mounted database.
pub fn mounted() -> Option<u64> {
    *mounted_slot()
}

/// Runs `action` with the mount lifted when `handle` is the mounted database.
pub(crate) fn without_mount<T>(handle: u64, action: impl FnOnce() -> T) -> T {
    if mounted() != Some(handle) {
        return action();
    }
    let host = osb_core::io::take_shared_host();
    let result = action();
    if let Some(host) = host {
        osb_core::io::install_shared_host(host);
    }
    result
}

/// A path as a table key: absolute, `/`-separated, with `.` and `..` resolved.
fn key(path: &str) -> String {
    let mut parts: Vec<&str> = Vec::new();
    for part in path.split(['/', '\\']) {
        match part {
            "" | "." => {}
            ".." => {
                parts.pop();
            }
            part => parts.push(part),
        }
    }
    format!("/{}", parts.join("/"))
}

/// The directory keys above a key, outermost first, without the root.
fn ancestors(key: &str) -> Vec<String> {
    let mut result = Vec::new();
    let mut end = 0;
    while let Some(offset) = key[end + 1..].find('/') {
        end += 1 + offset;
        result.push(key[..end].to_string());
    }
    result
}

/// The prefix of everything below a directory key.
fn below(key: &str) -> String {
    if key == "/" {
        "/".to_string()
    } else {
        format!("{key}/")
    }
}

struct SqliteHost {
    handle: u64,
    layout: FileTable,
}

/// One row: whether it is a directory, the content size and its time.
type Entry = (bool, u64, f64);

impl SqliteHost {
    /// A statement with the table and column names filled in.
    fn sql(&self, template: &str) -> String {
        self.layout.render(template)
    }

    fn with<T>(
        &self,
        action: impl FnOnce(&rusqlite::Connection) -> rusqlite::Result<T>,
    ) -> Result<T, String> {
        with_database(self.handle, |database| {
            action(&database.connection).map_err(sql_error)
        })
    }

    fn entry(&self, key: &str) -> Result<Option<Entry>, String> {
        if key == "/" {
            return Ok(Some((true, 0, 0.0)));
        }
        self.with(|connection| {
            connection
                .query_row(
                    &self.sql(
                        "SELECT {c_dir}, length({c_data}), {c_mod} FROM {t} WHERE {c_path} = ?1",
                    ),
                    [key],
                    |row| {
                        Ok((
                            row.get::<_, bool>(0)?,
                            row.get::<_, Option<i64>>(1)?.unwrap_or(0) as u64,
                            row.get::<_, f64>(2)?,
                        ))
                    },
                )
                .optional()
        })
    }

    /// Inserts the missing directories above (and, with `itself`, at) a key.
    fn make_dirs(
        &self,
        connection: &rusqlite::Connection,
        key: &str,
        itself: bool,
    ) -> rusqlite::Result<()> {
        let now = osb_core::io::now_ms();
        let mut dirs = ancestors(key);
        if itself && key != "/" {
            dirs.push(key.to_string());
        }
        for dir in dirs {
            connection.execute(
                &self.sql("INSERT OR IGNORE INTO {t} ({c_path}, {c_dir}, {c_data}, {c_mod}) VALUES (?1, 1, NULL, ?2)"),
                params![dir, now],
            )?;
        }
        Ok(())
    }

    fn require_dir_parent(&self, key: &str) -> Result<(), String> {
        for dir in ancestors(key) {
            if let Some((false, _, _)) = self.entry(&dir)? {
                return Err(format!("not a directory: {dir}"));
            }
        }
        Ok(())
    }
}

impl Host for SqliteHost {
    fn read(&self, path: &str) -> Result<Vec<u8>, String> {
        let key = key(path);
        self.with(|connection| {
            connection
                .query_row(
                    &self.sql("SELECT {c_data} FROM {t} WHERE {c_path} = ?1 AND {c_dir} = 0"),
                    [&key],
                    |row| row.get::<_, Option<Vec<u8>>>(0),
                )
                .optional()
        })?
        .map(Option::unwrap_or_default)
        .ok_or_else(|| format!("file not found: {path}"))
    }

    fn write(&self, path: &str, bytes: &[u8]) -> Result<(), String> {
        let key = key(path);
        if let Some((true, _, _)) = self.entry(&key)? {
            return Err(format!("cannot write a directory: {path}"));
        }
        self.require_dir_parent(&key)?;
        self.with(|connection| {
            self.make_dirs(connection, &key, false)?;
            connection.execute(
                &self.sql("INSERT OR REPLACE INTO {t} ({c_path}, {c_dir}, {c_data}, {c_mod}) VALUES (?1, 0, ?2, ?3)"),
                params![key, bytes, osb_core::io::now_ms()],
            )?;
            Ok(())
        })
    }

    fn exists(&self, path: &str) -> bool {
        matches!(self.entry(&key(path)), Ok(Some(_)))
    }

    fn is_file(&self, path: &str) -> bool {
        matches!(self.entry(&key(path)), Ok(Some((false, _, _))))
    }

    fn is_dir(&self, path: &str) -> bool {
        matches!(self.entry(&key(path)), Ok(Some((true, _, _))))
    }

    fn file_size(&self, path: &str) -> Result<u64, String> {
        match self.entry(&key(path))? {
            Some((false, size, _)) => Ok(size),
            Some((true, _, _)) => Err(format!("not a file: {path}")),
            None => Err(format!("file not found: {path}")),
        }
    }

    fn list(&self, path: &str) -> Result<Vec<String>, String> {
        let key = key(path);
        match self.entry(&key)? {
            Some((true, _, _)) => {}
            Some(_) => return Err(format!("not a directory: {path}")),
            None => return Err(format!("directory not found: {path}")),
        }
        let prefix = below(&key);
        let length = prefix.chars().count() as i64;
        self.with(|connection| {
            let mut statement = connection.prepare(&self.sql(
                "SELECT substr({c_path}, ?2 + 1) FROM {t}
                 WHERE substr({c_path}, 1, ?2) = ?1 AND {c_path} <> ?1
                   AND instr(substr({c_path}, ?2 + 1), '/') = 0
                 ORDER BY {c_path}",
            ))?;
            let names = statement
                .query_map(params![prefix, length], |row| row.get::<_, String>(0))?
                .collect::<rusqlite::Result<Vec<String>>>()?;
            Ok(names)
        })
    }

    fn create_dir_all(&self, path: &str) -> Result<(), String> {
        let key = key(path);
        if let Some((false, _, _)) = self.entry(&key)? {
            return Err(format!("path is a file: {path}"));
        }
        self.require_dir_parent(&key)?;
        self.with(|connection| self.make_dirs(connection, &key, true))
    }

    fn remove_file(&self, path: &str) -> Result<(), String> {
        let key = key(path);
        let removed = self.with(|connection| {
            connection.execute(
                &self.sql("DELETE FROM {t} WHERE {c_path} = ?1 AND {c_dir} = 0"),
                [&key],
            )
        })?;
        if removed == 0 {
            return Err(format!("file not found: {path}"));
        }
        Ok(())
    }

    fn remove_dir_all(&self, path: &str) -> Result<(), String> {
        let key = key(path);
        if key != "/" && !matches!(self.entry(&key)?, Some((true, _, _))) {
            return Err(format!("directory not found: {path}"));
        }
        let prefix = below(&key);
        let length = prefix.chars().count() as i64;
        self.with(|connection| {
            connection.execute(
                &self.sql("DELETE FROM {t} WHERE {c_path} = ?1 OR substr({c_path}, 1, ?3) = ?2"),
                params![key, prefix, length],
            )?;
            Ok(())
        })
    }

    fn copy(&self, from: &str, to: &str) -> Result<(), String> {
        let bytes = self.read(from)?;
        self.write(to, &bytes)
    }

    fn rename(&self, from: &str, to: &str) -> Result<(), String> {
        let source = key(from);
        let target = key(to);
        let Some((is_dir, _, _)) = self.entry(&source)? else {
            return Err(format!("path not found: {from}"));
        };
        if source == target {
            return Ok(());
        }
        if is_dir && target.starts_with(&below(&source)) {
            return Err(format!("cannot move a directory into itself: {to}"));
        }
        self.require_dir_parent(&target)?;
        let prefix = below(&source);
        let length = prefix.chars().count() as i64;
        let source_length = source.chars().count() as i64;
        self.with(|connection| {
            self.make_dirs(connection, &target, false)?;
            connection.execute(
                &self.sql("DELETE FROM {t} WHERE {c_path} = ?1 OR substr({c_path}, 1, ?3) = ?2"),
                params![
                    target,
                    below(&target),
                    below(&target).chars().count() as i64
                ],
            )?;
            connection.execute(
                &self.sql(
                    "UPDATE {t} SET {c_path} = ?1 || substr({c_path}, ?4 + 1)
                 WHERE {c_path} = ?2 OR substr({c_path}, 1, ?5) = ?3",
                ),
                params![target, source, prefix, source_length, length],
            )?;
            Ok(())
        })
    }

    fn stat(&self, path: &str) -> Result<Stat, String> {
        match self.entry(&key(path))? {
            Some((is_dir, size, modified)) => Ok(Stat {
                is_file: !is_dir,
                is_dir,
                size: if is_dir { 0 } else { size },
                modified_ms: (modified > 0.0).then_some(modified),
                ..Stat::default()
            }),
            None => Err(format!("path not found: {path}")),
        }
    }

    fn set_modified(&self, path: &str, ms: f64) -> Result<(), String> {
        let key = key(path);
        let changed = self.with(|connection| {
            connection.execute(
                &self.sql("UPDATE {t} SET {c_mod} = ?2 WHERE {c_path} = ?1"),
                params![key, ms],
            )
        })?;
        if changed == 0 {
            return Err(format!("path not found: {path}"));
        }
        Ok(())
    }
}
