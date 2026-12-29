use super::*;
use serde_json::json;
use std::sync::Mutex;

/// The mount is process-wide, so tests that touch it run one at a time.
static SERIAL: Mutex<()> = Mutex::new(());

fn serial() -> std::sync::MutexGuard<'static, ()> {
    SERIAL.lock().unwrap_or_else(|error| error.into_inner())
}

#[test]
fn runs_statements_with_positional_named_and_blob_parameters() {
    let db = open(Some(":memory:"), OpenOptions::default()).unwrap();
    execute_batch(
        db,
        "CREATE TABLE sprites (id INTEGER PRIMARY KEY, path TEXT, opacity REAL, visible INTEGER, data BLOB)",
    )
    .unwrap();

    let first = execute(
        db,
        "INSERT INTO sprites (path, opacity, visible, data) VALUES (?, ?, ?, ?)",
        Some(&json!(["sb/a.png", 0.5, true, { "$blob": [1, 2, 255] }])),
    )
    .unwrap();
    assert_eq!(
        first,
        Execution {
            changes: 1,
            last_insert_rowid: 1
        }
    );

    execute(
        db,
        "INSERT INTO sprites (path, opacity, visible) VALUES (:path, @opacity, $visible)",
        Some(&json!({ "path": "sb/b.png", "opacity": 1, "visible": false })),
    )
    .unwrap();

    let rows = query(
        db,
        "SELECT path, opacity, visible, data FROM sprites ORDER BY id",
        None,
    )
    .unwrap();
    assert_eq!(rows.columns, vec!["path", "opacity", "visible", "data"]);
    assert_eq!(
        rows.rows,
        vec![
            vec![
                json!("sb/a.png"),
                json!(0.5),
                json!(1),
                json!({ "$blob": [1, 2, 255] })
            ],
            // A REAL column stores the integer 1 as 1.0.
            vec![json!("sb/b.png"), json!(1.0), json!(0), json!(null)],
        ]
    );
    assert_eq!(rows.objects()[1]["path"], json!("sb/b.png"));

    let filtered = query(
        db,
        "SELECT count(*) AS n FROM sprites WHERE opacity > ?",
        Some(&json!([0.75])),
    )
    .unwrap();
    assert_eq!(filtered.rows, vec![vec![json!(1)]]);

    assert!(execute(db, "INSERT INTO missing VALUES (1)", None).is_err());
    assert!(execute(db, "SELECT :nope", Some(&json!({ "other": 1 }))).is_err());
    close(db).unwrap();
    assert!(query(db, "SELECT 1", None).is_err());
}

#[test]
fn opens_native_files_directly() {
    let _serial = serial();
    let dir = osb_core::io::temp_dir_guard("osb-sqlite-native").unwrap();
    let path = dir.join("project.db").to_string_lossy().into_owned();

    let db = open(Some(&path), OpenOptions::default()).unwrap();
    execute_batch(
        db,
        "CREATE TABLE t (v TEXT); INSERT INTO t VALUES ('kept');",
    )
    .unwrap();
    assert!(!save(db).unwrap(), "direct databases need no save");
    close(db).unwrap();

    let reopened = open(
        Some(&path),
        OpenOptions {
            readonly: true,
            create: false,
        },
    )
    .unwrap();
    assert_eq!(
        query(reopened, "SELECT v FROM t", None).unwrap().rows,
        vec![vec![json!("kept")]]
    );
    assert!(execute(reopened, "INSERT INTO t VALUES ('x')", None).is_err());
    close(reopened).unwrap();

    let missing = dir.join("missing.db").to_string_lossy().into_owned();
    assert!(open(
        Some(&missing),
        OpenOptions {
            readonly: false,
            create: false
        }
    )
    .is_err());
    osb_core::io::remove_dir_all(&dir).unwrap();
}

#[test]
fn buffers_databases_outside_the_native_file_system_and_saves_them() {
    let _serial = serial();
    let _memory = osb_core::io::with_filesystem(osb_core::io::FilesystemContext::Memory);
    let path = "/osb-sqlite-memory/cache.db";

    let db = open(Some(path), OpenOptions::default()).unwrap();
    execute_batch(db, "CREATE TABLE cache (k TEXT PRIMARY KEY, v TEXT)").unwrap();
    execute(
        db,
        "INSERT INTO cache VALUES (?, ?)",
        Some(&json!(["a", "1"])),
    )
    .unwrap();
    assert!(
        !osb_core::io::exists(path),
        "nothing is written before save"
    );
    close(db).unwrap();
    assert!(osb_core::io::is_file(path));
    assert!(osb_core::io::read(path)
        .unwrap()
        .starts_with(b"SQLite format 3\0"));

    let reopened = open(Some(path), OpenOptions::default()).unwrap();
    assert_eq!(
        query(reopened, "SELECT v FROM cache WHERE k = 'a'", None)
            .unwrap()
            .rows,
        vec![vec![json!("1")]]
    );
    assert_eq!(&serialize(reopened).unwrap()[..16], b"SQLite format 3\0");
    close(reopened).unwrap();
    osb_core::io::remove_dir_all("/osb-sqlite-memory").unwrap();
}

#[test]
fn mounts_a_database_as_the_io_file_system() {
    let _serial = serial();
    let db = open(Some(":memory:"), OpenOptions::default()).unwrap();
    mount(db, FileTable::default()).unwrap();
    assert_eq!(mounted(), Some(db));
    assert!(!osb_core::io::uses_native_filesystem());

    use osb_core::io;
    io::create_dir_all("/project/assets").unwrap();
    io::write_string("/project/assets/a.txt", "alpha").unwrap();
    io::write("/project/b.bin", [1, 2, 3]).unwrap();
    io::append("/project/assets/a.txt", b"!").unwrap();
    assert_eq!(io::read_string("project/assets/a.txt").unwrap(), "alpha!");
    assert!(io::is_dir("/project") && io::is_file("/project/b.bin"));
    assert_eq!(io::file_size("/project/b.bin").unwrap(), 3);

    let names: Vec<String> = io::read_dir("/project")
        .unwrap()
        .into_iter()
        .map(|e| e.name)
        .collect();
    assert_eq!(names, vec!["assets", "b.bin"]);
    let all: Vec<String> = io::list_entries("/", true)
        .unwrap()
        .into_iter()
        .map(|e| e.path)
        .collect();
    assert_eq!(
        all,
        vec![
            "project",
            "project/assets",
            "project/assets/a.txt",
            "project/b.bin"
        ]
    );

    io::set_modified_ms("/project/b.bin", 1234.0).unwrap();
    let stat = io::stat("/project/b.bin").unwrap();
    assert_eq!(
        (stat.is_file, stat.size, stat.modified_ms),
        (true, 3, Some(1234.0))
    );

    io::rename("/project/assets", "/project/media").unwrap();
    assert_eq!(io::read_string("/project/media/a.txt").unwrap(), "alpha!");
    assert!(!io::exists("/project/assets"));
    io::copy("/project/b.bin", "/project/c.bin").unwrap();
    io::remove_file("/project/b.bin").unwrap();
    assert!(
        io::write("/project/c.bin/x", [0]).is_err(),
        "a file is not a directory"
    );

    // The files are rows of the mounted database.
    let rows = query(
        db,
        "SELECT path FROM osbtk_files WHERE is_dir = 0 ORDER BY path",
        None,
    )
    .unwrap();
    assert_eq!(
        rows.rows,
        vec![
            vec![json!("/project/c.bin")],
            vec![json!("/project/media/a.txt")]
        ]
    );

    io::remove_dir_all("/project").unwrap();
    assert!(!io::exists("/project/c.bin"));
    assert_eq!(unmount(), Some(db));
    assert!(io::uses_native_filesystem());
    close(db).unwrap();
}

#[test]
fn saves_a_mounted_buffered_database_below_the_mount() {
    let _serial = serial();
    let _memory = osb_core::io::with_filesystem(osb_core::io::FilesystemContext::Memory);
    let path = "/osb-sqlite-mounted/project.db";
    let db = open(Some(path), OpenOptions::default()).unwrap();
    mount(db, FileTable::default()).unwrap();
    osb_core::io::write_string("/inside.txt", "stored in the database").unwrap();
    assert!(save(db).unwrap());
    close(db).unwrap();
    assert_eq!(mounted(), None);

    // The memory file system below the mount holds the database file, not the text file.
    assert!(osb_core::io::is_file(path));
    assert!(!osb_core::io::exists("/inside.txt"));

    let reopened = open(Some(path), OpenOptions::default()).unwrap();
    mount(reopened, FileTable::default()).unwrap();
    assert_eq!(
        osb_core::io::read_string("/inside.txt").unwrap(),
        "stored in the database"
    );
    close(reopened).unwrap();
    osb_core::io::remove_dir_all("/osb-sqlite-mounted").unwrap();
}

#[test]
fn mounts_into_a_custom_table_and_rejects_unsafe_names() {
    let _serial = serial();
    let db = open(Some(":memory:"), OpenOptions::default()).unwrap();
    for bad in [
        "",
        "1files",
        "files; DROP TABLE x",
        "sqlite_master",
        "naïve",
        "a\"b",
    ] {
        assert!(
            mount(
                db,
                FileTable {
                    table: bad.into(),
                    ..FileTable::default()
                }
            )
            .is_err(),
            "{bad:?} must be rejected"
        );
    }
    assert_eq!(mounted(), None);

    mount(
        db,
        FileTable {
            table: "project_files".into(),
            path: "file_path".into(),
            ..FileTable::default()
        },
    )
    .unwrap();
    osb_core::io::write_string("/a.txt", "custom").unwrap();
    unmount();
    let rows = query(db, "SELECT file_path FROM project_files", None).unwrap();
    assert_eq!(rows.rows, vec![vec![json!("/a.txt")]]);
    let default = query(
        db,
        "SELECT name FROM sqlite_master WHERE name = 'osbtk_files'",
        None,
    )
    .unwrap();
    assert!(default.rows.is_empty(), "the default table is not created");
    close(db).unwrap();
}

#[test]
fn applies_and_validates_the_defaults() {
    let _serial = serial();
    let dir = osb_core::io::temp_dir_guard("osb-sqlite-defaults").unwrap();
    let path = dir.join("default.sqlite").to_string_lossy().into_owned();
    let before = defaults();

    let duplicate = FileTable {
        data: "path".into(),
        ..FileTable::default()
    };
    assert!(set_defaults(Defaults {
        file_table: duplicate,
        ..before.clone()
    })
    .is_err());
    assert!(set_defaults(Defaults {
        path: " ".into(),
        ..before.clone()
    })
    .is_err());

    set_defaults(Defaults {
        path: path.clone(),
        file_table: FileTable {
            table: "files".into(),
            ..FileTable::default()
        },
        user_version: Some(3),
    })
    .unwrap();
    let db = open(None, OpenOptions::default()).unwrap();
    assert_eq!(
        user_version(db).unwrap(),
        3,
        "a created database gets the default version"
    );
    set_user_version(db, 4).unwrap();
    mount(db, defaults().file_table).unwrap();
    osb_core::io::write_string("/x.txt", "x").unwrap();
    unmount();
    assert_eq!(
        query(db, "SELECT count(*) FROM files", None).unwrap().rows,
        vec![vec![json!(1)]]
    );
    close(db).unwrap();

    let reopened = open(None, OpenOptions::default()).unwrap();
    assert_eq!(
        user_version(reopened).unwrap(),
        4,
        "an existing database keeps its version"
    );
    close(reopened).unwrap();

    set_defaults(before).unwrap();
    osb_core::io::remove_dir_all(&dir).unwrap();
}

#[test]
fn migrates_in_order_and_rolls_back_a_failing_run() {
    let _serial = serial();
    let db = open(Some(":memory:"), OpenOptions::default()).unwrap();
    let steps = vec![
        Migration {
            version: 2,
            sql: "ALTER TABLE items ADD COLUMN size INTEGER".into(),
        },
        Migration {
            version: 1,
            sql: "CREATE TABLE items (name TEXT)".into(),
        },
    ];
    let migrated = migrate(db, &steps, None).unwrap();
    assert_eq!(
        (migrated.from, migrated.to, migrated.applied),
        (0, 2, vec![1, 2])
    );
    assert!(
        migrate(db, &steps, None).unwrap().applied.is_empty(),
        "already up to date"
    );
    assert!(
        migrate(db, &steps, Some(1)).is_err(),
        "the database is newer than the target"
    );

    let failing = vec![
        Migration {
            version: 3,
            sql: "CREATE TABLE extra (x)".into(),
        },
        Migration {
            version: 4,
            sql: "NOT SQL".into(),
        },
    ];
    assert!(migrate(db, &failing, None).is_err());
    assert_eq!(
        user_version(db).unwrap(),
        2,
        "a failing run changes nothing"
    );
    let tables = query(
        db,
        "SELECT count(*) FROM sqlite_master WHERE name = 'extra'",
        None,
    )
    .unwrap();
    assert_eq!(tables.rows, vec![vec![json!(0)]]);

    let repeated = vec![
        Migration {
            version: 5,
            sql: String::new(),
        },
        Migration {
            version: 5,
            sql: String::new(),
        },
    ];
    assert!(migrate(db, &repeated, None).is_err());
    close(db).unwrap();
}

#[test]
fn mount_upgrades_an_older_file_table() {
    let _serial = serial();
    let db = open(Some(":memory:"), OpenOptions::default()).unwrap();
    execute_batch(
        db,
        "CREATE TABLE osbtk_files (path TEXT PRIMARY KEY NOT NULL, data BLOB)",
    )
    .unwrap();
    execute(
        db,
        "INSERT INTO osbtk_files (path, data) VALUES ('/old.txt', X'6869')",
        None,
    )
    .unwrap();
    mount(db, FileTable::default()).unwrap();
    assert_eq!(osb_core::io::read_string("/old.txt").unwrap(), "hi");
    osb_core::io::write_string("/new.txt", "new").unwrap();
    unmount();
    let columns = query(
        db,
        "SELECT name FROM pragma_table_info('osbtk_files')",
        None,
    )
    .unwrap();
    assert_eq!(columns.rows.len(), 4);

    execute_batch(db, "CREATE TABLE odd (id INTEGER)").unwrap();
    let odd = FileTable {
        table: "odd".into(),
        ..FileTable::default()
    };
    assert!(
        mount(db, odd).is_err(),
        "a table without the path column is refused"
    );
    close(db).unwrap();
}

#[test]
fn refuses_injection_and_file_access_by_default() {
    let _serial = serial();
    let db = open(Some(":memory:"), OpenOptions::default()).unwrap();
    execute_batch(db, "CREATE TABLE users (name TEXT)").unwrap();

    // A value is data, never SQL.
    let hostile = "x'); DROP TABLE users; --";
    execute(db, "INSERT INTO users VALUES (?1)", Some(&json!([hostile]))).unwrap();
    let rows = query(db, "SELECT name FROM users", None).unwrap();
    assert_eq!(rows.rows, vec![vec![json!(hostile)]]);

    // One statement per call: a stacked query is refused, not run.
    assert!(execute(db, "SELECT 1; DROP TABLE users", None).is_err());
    assert!(query(db, "SELECT 1; DROP TABLE users", None).is_err());
    assert_eq!(
        query(db, "SELECT count(*) FROM users", None).unwrap().rows,
        vec![vec![json!(1)]]
    );

    // No other files: ATTACH is off.
    assert!(execute(db, "ATTACH DATABASE 'other.db' AS other", None).is_err());
    assert!(!std::path::Path::new("other.db").exists());

    // No extensions, no schema tampering, no double-quoted strings.
    assert!(query(db, "SELECT load_extension('evil')", None).is_err());
    assert!(execute_batch(
        db,
        "PRAGMA writable_schema = ON; UPDATE sqlite_master SET sql = ''"
    )
    .is_err());
    assert!(query(db, "SELECT \"not a column\"", None).is_err());
    close(db).unwrap();
}

#[test]
fn clears_every_table_except_the_kept_ones() {
    let db = open(Some(":memory:"), OpenOptions::default()).unwrap();
    execute_batch(
        db,
        "CREATE TABLE meta (id INTEGER PRIMARY KEY, settings TEXT);
         CREATE TABLE layers (id INTEGER PRIMARY KEY, name TEXT);
         CREATE TABLE \"key frames\" (id INTEGER PRIMARY KEY AUTOINCREMENT, t REAL);
         INSERT INTO meta (settings) VALUES ('{}');
         INSERT INTO layers (name) VALUES ('a'), ('b');
         INSERT INTO \"key frames\" (t) VALUES (1), (2), (3);",
    )
    .unwrap();

    let cleared = clear_tables(db, &["META".to_string()]).unwrap();
    assert_eq!(
        cleared,
        ClearedTables {
            tables: vec!["layers".to_string(), "key frames".to_string()],
            rows: 5,
        }
    );
    let count = |table: &str| {
        query(db, &format!("SELECT COUNT(*) AS n FROM {table}"), None)
            .unwrap()
            .objects()[0]["n"]
            .clone()
    };
    assert_eq!(count("meta"), json!(1));
    assert_eq!(count("layers"), json!(0));
    assert_eq!(count("\"key frames\""), json!(0));
    close(db).unwrap();
}
