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
const BOOLEAN_COLUMNS: [&str; 25] = [
    "visible",
    "additive",
    "audio_enabled",
    "auto_gen",
    "three_d",
    "was_three_d",
    "dimensions_separated",
    "three_d_per_char",
    "has_key_at_start",
    "has_key_at_end",
    "has_camera",
    "within_composition",
    "hold",
    "loop",
    "loop_x",
    "loop_y",
    "loop_z",
    "hide",
    "has_stroke",
    "has_dash",
    "has_fill",
    "all_caps",
    "horizontal",
    "has_color_fill",
    "depth_of_field",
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

#[cfg(not(target_arch = "wasm32"))]
fn has_table(connection: &rusqlite::Connection, table: &str) -> bool {
    connection
        .query_row(
            "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = ?1",
            [table],
            |_| Ok(()),
        )
        .is_ok()
}

#[cfg(not(target_arch = "wasm32"))]
fn optional_table_rows(
    connection: &rusqlite::Connection,
    table: &str,
) -> ProjectResult<Vec<serde_json::Value>> {
    if has_table(connection, table) {
        table_rows(connection, table)
    } else {
        Ok(Vec::new())
    }
}

/// Read the extraction rows of a project database.
#[cfg(not(target_arch = "wasm32"))]
pub fn read_ae_snapshot(path: &Path) -> ProjectResult<AeLiveSnapshot> {
    let connection =
        rusqlite::Connection::open_with_flags(path, rusqlite::OpenFlags::SQLITE_OPEN_READ_ONLY)
            .map_err(|error| crate::ProjectError::Database(error.to_string()))?;
    let snapshot = serde_json::json!({
        "compositions": optional_table_rows(&connection, "compositions")?,
        "layers": optional_table_rows(&connection, "layers")?,
        "keyframes": optional_table_rows(&connection, "keyframes")?,
        "effects": optional_table_rows(&connection, "effects")?,
        "markers": optional_table_rows(&connection, "markers")?,
        "solid": optional_table_rows(&connection, "solid")?,
        "shape": optional_table_rows(&connection, "shape")?,
        "text": optional_table_rows(&connection, "text")?,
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
                     CREATE TABLE layers (id INTEGER, comp_id INTEGER, layer_index REAL, name TEXT, layer_name TEXT, layer_type TEXT, layer_kind TEXT, start_ms INTEGER, end_ms INTEGER, visible INTEGER, additive INTEGER, origin TEXT, path TEXT, audio_level_left REAL, audio_level_right REAL);
                     CREATE TABLE keyframes (id INTEGER, layer_id INTEGER, property TEXT, axis TEXT, key_index INTEGER, time_ms INTEGER, value_num REAL, value_text TEXT, easing TEXT, hold INTEGER);
                     CREATE TABLE effects (id INTEGER, layer_id INTEGER, effect_index INTEGER, match_name TEXT, effect_type TEXT, params_json TEXT);
                     CREATE TABLE markers (id INTEGER, comp_id INTEGER, layer_id INTEGER, time_ms INTEGER, comment TEXT, kind TEXT, value TEXT);
                     CREATE TABLE solid (layer_id INTEGER, bitmap_width INTEGER, bitmap_height INTEGER, color TEXT, hide INTEGER);
                     CREATE TABLE shape (layer_id INTEGER, shape_type TEXT, pos_offset_x REAL, pos_offset_y REAL, skew REAL, skew_axis REAL, vertices_json TEXT, shape_size_x REAL, shape_size_y REAL, rect_roundness REAL, poly_points REAL, rotation REAL, inner_radius REAL, inner_roundness REAL, outer_radius REAL, outer_roundness REAL, has_stroke INTEGER, stroke_width REAL, line_cap TEXT, line_join TEXT, line_miter_limit REAL, has_dash INTEGER, dash_spacing REAL, dash_gap REAL, dash_offset REAL, has_fill INTEGER, fill_composite TEXT);
                     CREATE TABLE text (layer_id INTEGER, input TEXT, font_name TEXT, font_family TEXT, font_location TEXT, font_size REAL, tracking REAL, tsume REAL, scale_x REAL, scale_y REAL, baseline_shift REAL, baseline_locs TEXT, all_caps INTEGER, font_style TEXT, line_height REAL, horizontal INTEGER, has_color_fill INTEGER, color TEXT, has_stroke INTEGER, stroke_color TEXT, stroke_thickness REAL);
                     INSERT INTO compositions VALUES (1, 'Main', 7, 854, 480, 60.0, 1000);
                     INSERT INTO layers VALUES (2, 1, 1, 'bg.png', 'bg', 'Image', 'Background', 0, 1000, 1, 1, 'Centre', 'assets/bg.png', -3.0, -3.0);
                     INSERT INTO keyframes VALUES (3, 2, 'opacity', '', 0, 0, 0.5, NULL, 'OutQuad', 0);
                     INSERT INTO effects VALUES (4, 2, 1, 'ADBE Fill', 'fill', '{\"color\":[]}');
                     INSERT INTO markers VALUES (5, 1, 2, 0, 'group;hero;', 'group', NULL);
                     INSERT INTO solid VALUES (2, 10, 20, '#ff0000', 0);
                     INSERT INTO shape VALUES (2, 'rect', NULL, NULL, NULL, NULL, NULL, 100.0, 50.0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, 1, 'nonzero');
                     INSERT INTO text VALUES (2, 'hi', 'Arial', NULL, NULL, 12.0, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, 1, 1, '#00ff00', 0, NULL, NULL);",
                )
                .unwrap();
        }
        let snapshot = read_ae_snapshot(&path).unwrap();
        assert_eq!(snapshot.compositions[0].name, "Main");
        assert!(snapshot.layers[0].additive);
        assert_eq!(snapshot.layers[0].path.as_deref(), Some("assets/bg.png"));
        assert_eq!(snapshot.keyframes[0].value_num, Some(0.5));
        assert_eq!(snapshot.layers[0].audio_level_left, Some(-3.0));
        assert_eq!(snapshot.markers.len(), 1);
        assert_eq!(snapshot.markers[0].comment, "group;hero;");
        assert_eq!(snapshot.effects.len(), 1);
        assert_eq!(snapshot.solid[0].color, "#ff0000");
        assert!(snapshot.shape[0].has_fill);
        assert_eq!(snapshot.text[0].input, "hi");
        let normalized =
            osb_runtime::after_effects::AeProject::from_live(&snapshot, &Default::default());
        let layer = &normalized.items[0].layers[0];
        assert_eq!(layer.layer_group.as_deref(), Some("group;hero;"));
        assert_eq!(layer.solid.as_ref().unwrap().color, "#ff0000");
        assert_eq!(layer.text.as_ref().unwrap().input, "hi");
        std::fs::remove_file(&path).unwrap();
    }
}
