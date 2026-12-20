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
const BOOLEAN_COLUMNS: [&str; 44] = [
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
    "enabled",
    "disabled",
    "motion_blur",
    "adjustment_layer",
    "guide_layer",
    "collapse_transformations",
    "shy",
    "locked",
    "solo",
    "effects_enabled",
    "inverted",
    "linked",
    "auto_focus",
    "casts_shadows",
    "faux_bold",
    "faux_italic",
    "apply_fill",
    "apply_stroke",
    "stroke_over_fill",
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
    let meta = optional_table_rows(&connection, "ae_meta")?
        .into_iter()
        .next()
        .unwrap_or(serde_json::Value::Null);
    let meta_field = |name: &str| meta.get(name).cloned().unwrap_or(serde_json::Value::Null);
    let snapshot = serde_json::json!({
        "compositions": optional_table_rows(&connection, "compositions")?,
        "layers": optional_table_rows(&connection, "layers")?,
        "keyframes": optional_table_rows(&connection, "keyframes")?,
        "effects": optional_table_rows(&connection, "effects")?,
        "markers": optional_table_rows(&connection, "markers")?,
        "solid": optional_table_rows(&connection, "solid")?,
        "shape": optional_table_rows(&connection, "shape")?,
        "text": optional_table_rows(&connection, "text")?,
        "expressions": optional_table_rows(&connection, "expressions")?,
        "masks": optional_table_rows(&connection, "masks")?,
        "mattes": optional_table_rows(&connection, "mattes")?,
        "cameras": optional_table_rows(&connection, "cameras")?,
        "lights": optional_table_rows(&connection, "lights")?,
        "schemaVersion": meta_field("schema_version"),
        "sourceFile": meta_field("source_file"),
        "sourceMtimeMs": meta_field("source_mtime_ms"),
        "sourceChecksum": meta_field("source_checksum"),
        "sourceVersion": meta_field("source_version"),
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
                    "CREATE TABLE compositions (id INTEGER, name TEXT, comp_id INTEGER, width INTEGER, height INTEGER, frame_rate REAL, duration_ms INTEGER, time_scale INTEGER, frame_duration INTEGER, motion_blur INTEGER, background_color TEXT);
                     CREATE TABLE layers (id INTEGER, comp_id INTEGER, layer_index REAL, name TEXT, layer_name TEXT, layer_type TEXT, layer_kind TEXT, start_ms INTEGER, end_ms INTEGER, visible INTEGER, additive INTEGER, origin TEXT, path TEXT, audio_level_left REAL, audio_level_right REAL, ae_layer_id INTEGER, source_item_id INTEGER, stretch REAL, motion_blur INTEGER, effects_enabled INTEGER);
                     CREATE TABLE keyframes (id INTEGER, layer_id INTEGER, property TEXT, axis TEXT, key_index INTEGER, time_ms INTEGER, value_num REAL, value_text TEXT, easing TEXT, hold INTEGER);
                     CREATE TABLE effects (id INTEGER, layer_id INTEGER, effect_index INTEGER, match_name TEXT, effect_type TEXT, params_json TEXT, display_name TEXT, enabled INTEGER, arbitrary_json TEXT);
                     CREATE TABLE markers (id INTEGER, comp_id INTEGER, layer_id INTEGER, time_ms INTEGER, comment TEXT, kind TEXT, value TEXT);
                     CREATE TABLE solid (layer_id INTEGER, bitmap_width INTEGER, bitmap_height INTEGER, color TEXT, hide INTEGER);
                     CREATE TABLE shape (layer_id INTEGER, shape_type TEXT, pos_offset_x REAL, pos_offset_y REAL, skew REAL, skew_axis REAL, vertices_json TEXT, shape_size_x REAL, shape_size_y REAL, rect_roundness REAL, poly_points REAL, rotation REAL, inner_radius REAL, inner_roundness REAL, outer_radius REAL, outer_roundness REAL, has_stroke INTEGER, stroke_width REAL, line_cap TEXT, line_join TEXT, line_miter_limit REAL, has_dash INTEGER, dash_spacing REAL, dash_gap REAL, dash_offset REAL, has_fill INTEGER, fill_composite TEXT, trim_start REAL, repeater_copies REAL);
                     CREATE TABLE text (layer_id INTEGER, input TEXT, font_name TEXT, font_family TEXT, font_location TEXT, font_size REAL, tracking REAL, tsume REAL, scale_x REAL, scale_y REAL, baseline_shift REAL, baseline_locs TEXT, all_caps INTEGER, font_style TEXT, line_height REAL, horizontal INTEGER, has_color_fill INTEGER, color TEXT, has_stroke INTEGER, stroke_color TEXT, stroke_thickness REAL, style_runs_json TEXT, faux_bold INTEGER);
                     CREATE TABLE expressions (id INTEGER, layer_id INTEGER, effect_id INTEGER, property TEXT, axis TEXT, match_name TEXT, source TEXT, enabled INTEGER, disabled INTEGER, error TEXT);
                     CREATE TABLE masks (id INTEGER, layer_id INTEGER, mask_index INTEGER, name TEXT, mode TEXT, inverted INTEGER, feather_x REAL, feather_y REAL, opacity REAL, expansion REAL, path_json TEXT);
                     CREATE TABLE mattes (id INTEGER, layer_id INTEGER, mode TEXT, inverted INTEGER, linked INTEGER, matte_layer_id INTEGER, matte_layer_index REAL, matte_layer_name TEXT);
                     CREATE TABLE cameras (layer_id INTEGER, zoom REAL, position TEXT, auto_focus INTEGER, depth_of_field INTEGER);
                     CREATE TABLE lights (layer_id INTEGER, light_type TEXT, intensity REAL, color TEXT, casts_shadows INTEGER);
                     CREATE TABLE ae_meta (schema_version INTEGER, source_file TEXT, source_mtime_ms REAL, source_checksum TEXT, source_version TEXT);
                     INSERT INTO compositions VALUES (1, 'Main', 7, 854, 480, 60.0, 1000, 30000, 1001, 1, '#0a141e');
                     INSERT INTO layers VALUES (2, 1, 1, 'bg.png', 'bg', 'Image', 'Background', 0, 1000, 1, 1, 'Centre', 'assets/bg.png', -3.0, -3.0, 50, 8, 100.0, 1, 1);
                     INSERT INTO keyframes VALUES (3, 2, 'opacity', '', 0, 0, 0.5, NULL, 'OutQuad', 0);
                     INSERT INTO effects VALUES (4, 2, 1, 'ADBE Fill', 'fill', '{\"color\":[]}', 'Fill', 1, '{\"kind\":\"levels\",\"data\":{\"header\":[1,2],\"channels\":[[0,1,1,0,1]]}}');
                     INSERT INTO markers VALUES (5, 1, 2, 0, 'group;hero;', 'group', NULL);
                     INSERT INTO solid VALUES (2, 10, 20, '#ff0000', 0);
                     INSERT INTO shape VALUES (2, 'rect', NULL, NULL, NULL, NULL, NULL, 100.0, 50.0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, 1, 'nonzero', 10.0, 3.0);
                     INSERT INTO text VALUES (2, 'hi', 'Arial', NULL, NULL, 12.0, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, NULL, 1, 1, '#00ff00', 0, NULL, NULL, '[{\"length\":2,\"fontSize\":12}]', 1);
                     INSERT INTO expressions VALUES (6, 2, NULL, 'opacity', '', 'ADBE Opacity', 'loopOut()', 0, 1, NULL);
                     INSERT INTO masks VALUES (7, 2, 1, 'Mask 1', 'add', 1, 4.0, 5.0, 75.0, 2.0, '{\"closed\":true}');
                     INSERT INTO mattes VALUES (8, 2, 'alpha', 0, 1, 2, 1.0, 'bg');
                     INSERT INTO cameras VALUES (2, 1000.0, '[0,0,-1000]', 0, 0);
                     INSERT INTO lights VALUES (2, 'point', 50.0, '#ffffff', 1);
                     INSERT INTO ae_meta VALUES (2, 'project.aep', 1234.0, 'abc', '26.2');",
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
        assert_eq!(snapshot.source_file.as_deref(), Some("project.aep"));
        assert_eq!(snapshot.source_checksum.as_deref(), Some("abc"));
        assert_eq!(snapshot.expressions.len(), 1);
        assert_eq!(snapshot.masks.len(), 1);
        assert_eq!(snapshot.mattes.len(), 1);
        assert_eq!(snapshot.cameras.len(), 1);
        assert_eq!(snapshot.lights.len(), 1);
        let normalized =
            osb_runtime::after_effects::AeProject::from_live(&snapshot, &Default::default());
        let comp = &normalized.items[0];
        assert_eq!(comp.time_scale, Some(30000));
        assert_eq!(comp.frame_duration, Some(1001));
        assert!(comp.motion_blur);
        assert_eq!(comp.background_color.as_deref(), Some("#0a141e"));
        let layer = &comp.layers[0];
        assert_eq!(layer.layer_group.as_deref(), Some("group;hero;"));
        assert_eq!(layer.solid.as_ref().unwrap().color, "#ff0000");
        assert_eq!(layer.text.as_ref().unwrap().input, "hi");
        assert_eq!(layer.ae_layer_id, Some(50));
        assert_eq!(layer.stretch, Some(100.0));
        assert!(layer.motion_blur && layer.effects_enabled);
        assert_eq!(layer.expressions.len(), 1);
        assert!(!layer.expressions[0].enabled && layer.expressions[0].disabled);
        assert_eq!(layer.masks[0].feather_x, 4.0);
        assert!(layer.masks[0].inverted);
        assert_eq!(layer.matte.as_ref().unwrap().mode, "alpha");
        assert_eq!(layer.camera.as_ref().unwrap().zoom, Some(1000.0));
        assert_eq!(layer.light.as_ref().unwrap().light_type, "point");
        let effect = &layer.effects[0];
        assert_eq!(effect.display_name.as_deref(), Some("Fill"));
        assert!(effect.levels.is_some());
        assert_eq!(layer.shapes[0].trim_start, Some(10.0));
        assert_eq!(layer.shapes[0].repeater_copies, Some(3.0));
        assert_eq!(layer.text.as_ref().unwrap().style_runs[0].length, 2);
        assert!(layer.text.as_ref().unwrap().faux_bold);
        std::fs::remove_file(&path).unwrap();
    }
}
