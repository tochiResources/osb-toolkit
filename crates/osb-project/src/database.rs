//! Reading the project database's live-extraction rows.
//!
//! The database is SQLite. Native builds read it directly; WebAssembly builds
//! cannot, so their host reads the rows itself (e.g. with `sql.js`) and passes
//! them to `AfterEffects.parseLive`.

use std::path::Path;

use osb_runtime::after_effects::AeLiveSnapshot;

use crate::ProjectResult;

/// Fold a write-ahead log back into the database, so a copy of the file is
/// self-contained. Missing or non-database files are left alone.
pub fn checkpoint(path: &Path) {
    // Only a database on the real disk has a WAL to fold in; on a host, memory
    // or SQLite-mounted file system the path is not a native file.
    #[cfg(not(target_arch = "wasm32"))]
    if osb_core::io::uses_native_filesystem() && path.is_file() {
        if let Ok(connection) = rusqlite::Connection::open(path) {
            let _ = connection.execute_batch("PRAGMA wal_checkpoint(TRUNCATE)");
        }
    }
    #[cfg(target_arch = "wasm32")]
    let _ = path;
}

/// Columns stored as SQLite integers that the rows model as booleans.
#[cfg(not(target_arch = "wasm32"))]
const BOOLEAN_COLUMNS: [&str; 7] = [
    "visible",
    "additive",
    "audio_enabled",
    "auto_gen",
    "three_d",
    "hold",
    "within_composition",
];

#[cfg(not(target_arch = "wasm32"))]
fn table_rows(
    connection: &rusqlite::Connection,
    table: &str,
) -> ProjectResult<Vec<serde_json::Value>> {
    use rusqlite::types::ValueRef;
    use serde_json::{Map, Number, Value};

    let database = |error: rusqlite::Error| crate::ProjectError::Database(error.to_string());
    let mut statement = connection
        .prepare(&format!("SELECT * FROM {table} ORDER BY rowid"))
        .map_err(database)?;
    let columns: Vec<String> = statement.column_names().map(str::to_string).collect();
    let rows = statement
        .query_map([], |row| {
            let mut object = Map::new();
            for (index, column) in columns.iter().enumerate() {
                let value = match row.get_ref(index)? {
                    ValueRef::Null => Value::Null,
                    ValueRef::Integer(value) if BOOLEAN_COLUMNS.contains(&column.as_str()) => {
                        Value::Bool(value != 0)
                    }
                    ValueRef::Integer(value) => Value::from(value),
                    ValueRef::Real(value) => {
                        Number::from_f64(value).map_or(Value::Null, Value::Number)
                    }
                    ValueRef::Text(text) => {
                        Value::String(String::from_utf8_lossy(text).into_owned())
                    }
                    ValueRef::Blob(_) => Value::Null,
                };
                object.insert(column.clone(), value);
            }
            Ok(Value::Object(object))
        })
        .map_err(database)?;
    rows.collect::<Result<_, _>>().map_err(database)
}

/// Read the `compositions`, `layers` and `keyframes` rows of a project database.
#[cfg(not(target_arch = "wasm32"))]
pub fn read_ae_snapshot(path: &Path) -> ProjectResult<AeLiveSnapshot> {
    let connection =
        rusqlite::Connection::open_with_flags(path, rusqlite::OpenFlags::SQLITE_OPEN_READ_ONLY)
            .map_err(|error| crate::ProjectError::Database(error.to_string()))?;
    let snapshot = serde_json::json!({
        "compositions": table_rows(&connection, "compositions")?,
        "layers": table_rows(&connection, "layers")?,
        "keyframes": table_rows(&connection, "keyframes")?,
    });
    serde_json::from_value(snapshot)
        .map_err(|error| crate::ProjectError::Database(error.to_string()))
}

/// Read the `compositions`, `layers` and `keyframes` rows of a project database.
#[cfg(target_arch = "wasm32")]
pub fn read_ae_snapshot(_path: &Path) -> ProjectResult<AeLiveSnapshot> {
    Err(crate::ProjectError::Database(
        "reading the project database needs a native build; read the rows on the host and use AfterEffects.parseLive".into(),
    ))
}

#[cfg(all(test, not(target_arch = "wasm32")))]
mod tests {
    use super::*;

    #[test]
    fn reads_extraction_rows() {
        let path = std::env::temp_dir().join(format!("osbtk-db-{}.db", std::process::id()));
        let _ = std::fs::remove_file(&path);
        {
            let connection = rusqlite::Connection::open(&path).unwrap();
            connection
                .execute_batch(
                    "CREATE TABLE compositions (id INTEGER, name TEXT, comp_id INTEGER, width INTEGER, height INTEGER, frame_rate REAL, duration_ms INTEGER);
                     CREATE TABLE layers (id INTEGER, comp_id INTEGER, layer_index REAL, name TEXT, layer_name TEXT, layer_type TEXT, layer_kind TEXT, start_ms INTEGER, end_ms INTEGER, visible INTEGER, additive INTEGER, origin TEXT, path TEXT);
                     CREATE TABLE keyframes (id INTEGER, layer_id INTEGER, property TEXT, axis TEXT, key_index INTEGER, time_ms INTEGER, value_num REAL, value_text TEXT, easing TEXT, hold INTEGER);
                     INSERT INTO compositions VALUES (1, 'Main', 7, 854, 480, 60.0, 1000);
                     INSERT INTO layers VALUES (2, 1, 1, 'bg.png', 'bg', 'Image', 'Background', 0, 1000, 1, 1, 'Centre', 'assets/bg.png');
                     INSERT INTO keyframes VALUES (3, 2, 'opacity', '', 0, 0, 0.5, NULL, 'OutQuad', 0);",
                )
                .unwrap();
        }
        let snapshot = read_ae_snapshot(&path).unwrap();
        assert_eq!(snapshot.compositions[0].name, "Main");
        assert!(snapshot.layers[0].additive);
        assert_eq!(snapshot.layers[0].path.as_deref(), Some("assets/bg.png"));
        assert_eq!(snapshot.keyframes[0].value_num, Some(0.5));
        std::fs::remove_file(&path).unwrap();
    }
}
