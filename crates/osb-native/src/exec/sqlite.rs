#[allow(unused_imports)]
use super::*;
use osb_api::{
    SqliteBatchRequest, SqliteDefaults, SqliteExecuteResult, SqliteFileColumns,
    SqliteHandleRequest, SqliteHandleResult, SqliteMigrateRequest, SqliteMigrateResult,
    SqliteMountRequest, SqliteOpenRequest, SqliteQueryResult, SqliteSetDefaultsRequest,
    SqliteStatementRequest, SqliteUserVersionRequest,
};

fn respond<T, R: serde::Serialize>(result: Result<T, String>, map: impl FnOnce(T) -> R) -> String {
    match result {
        Ok(value) => to_json(&map(value)),
        Err(error) => error_json(&error),
    }
}

fn ok() -> OkResult {
    OkResult { ok: true }
}

pub(super) fn sqlite_version_op() -> String {
    to_json(&StringResult {
        value: osb_sqlite::sqlite_version().to_string(),
    })
}

pub(super) fn sqlite_open_typed(request: SqliteOpenRequest) -> String {
    let options = osb_sqlite::OpenOptions {
        readonly: request.readonly.unwrap_or(false),
        create: request.create.unwrap_or(true),
    };
    respond(
        osb_sqlite::open(request.path.as_deref(), options),
        |handle| SqliteHandleResult {
            handle: handle as u32,
        },
    )
}

pub(super) fn sqlite_open_op(value: &Value) -> String {
    match parse_request::<SqliteOpenRequest>(value) {
        Ok(request) => sqlite_open_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_execute_typed(request: SqliteStatementRequest) -> String {
    respond(
        osb_sqlite::execute(request.handle.into(), &request.sql, request.params.as_ref()),
        |execution| SqliteExecuteResult {
            changes: execution.changes as f64,
            last_insert_rowid: execution.last_insert_rowid as f64,
        },
    )
}

pub(super) fn sqlite_execute_op(value: &Value) -> String {
    match parse_request::<SqliteStatementRequest>(value) {
        Ok(request) => sqlite_execute_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_execute_batch_typed(request: SqliteBatchRequest) -> String {
    respond(
        osb_sqlite::execute_batch(request.handle.into(), &request.sql),
        |()| ok(),
    )
}

pub(super) fn sqlite_execute_batch_op(value: &Value) -> String {
    match parse_request::<SqliteBatchRequest>(value) {
        Ok(request) => sqlite_execute_batch_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_query_typed(request: SqliteStatementRequest) -> String {
    respond(
        osb_sqlite::query(request.handle.into(), &request.sql, request.params.as_ref()),
        |rows| SqliteQueryResult {
            columns: rows.columns,
            rows: rows.rows,
        },
    )
}

pub(super) fn sqlite_query_op(value: &Value) -> String {
    match parse_request::<SqliteStatementRequest>(value) {
        Ok(request) => sqlite_query_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_save_typed(request: SqliteHandleRequest) -> String {
    respond(osb_sqlite::save(request.handle.into()), |saved| {
        BoolResult { value: saved }
    })
}

pub(super) fn sqlite_save_op(value: &Value) -> String {
    match parse_request::<SqliteHandleRequest>(value) {
        Ok(request) => sqlite_save_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_close_typed(request: SqliteHandleRequest) -> String {
    respond(osb_sqlite::close(request.handle.into()), |()| ok())
}

pub(super) fn sqlite_close_op(value: &Value) -> String {
    match parse_request::<SqliteHandleRequest>(value) {
        Ok(request) => sqlite_close_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_serialize_typed(request: SqliteHandleRequest) -> String {
    respond(osb_sqlite::serialize(request.handle.into()), |content| {
        IoReadResult { content }
    })
}

pub(super) fn sqlite_serialize_op(value: &Value) -> String {
    match parse_request::<SqliteHandleRequest>(value) {
        Ok(request) => sqlite_serialize_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_migrate_typed(request: SqliteMigrateRequest) -> String {
    let migrations: Vec<osb_sqlite::Migration> = request
        .migrations
        .into_iter()
        .map(|step| osb_sqlite::Migration {
            version: step.version,
            sql: step.sql,
        })
        .collect();
    respond(
        osb_sqlite::migrate(request.handle.into(), &migrations, request.target_version),
        |migrated| SqliteMigrateResult {
            from_version: migrated.from,
            to_version: migrated.to,
            applied: migrated.applied,
        },
    )
}

pub(super) fn sqlite_migrate_op(value: &Value) -> String {
    match parse_request::<SqliteMigrateRequest>(value) {
        Ok(request) => sqlite_migrate_typed(request),
        Err(error) => error_json(&error),
    }
}

/// `table` and `columns` over `base`: each given name replaces its default.
fn file_table(
    base: osb_sqlite::FileTable,
    table: Option<String>,
    columns: Option<SqliteFileColumns>,
) -> osb_sqlite::FileTable {
    let columns = columns.unwrap_or_default();
    osb_sqlite::FileTable {
        table: table.unwrap_or(base.table),
        path: columns.path.unwrap_or(base.path),
        is_dir: columns.is_dir.unwrap_or(base.is_dir),
        data: columns.data.unwrap_or(base.data),
        modified: columns.modified.unwrap_or(base.modified),
    }
}

fn defaults_json(defaults: osb_sqlite::Defaults) -> SqliteDefaults {
    let table = defaults.file_table;
    SqliteDefaults {
        path: Some(defaults.path),
        table: Some(table.table),
        columns: Some(SqliteFileColumns {
            path: Some(table.path),
            is_dir: Some(table.is_dir),
            data: Some(table.data),
            modified: Some(table.modified),
        }),
        user_version: Some(defaults.user_version.unwrap_or(0)),
    }
}

pub(super) fn sqlite_mount_typed(request: SqliteMountRequest) -> String {
    let layout = file_table(
        osb_sqlite::defaults().file_table,
        request.table,
        request.columns,
    );
    respond(osb_sqlite::mount(request.handle.into(), layout), |()| ok())
}

pub(super) fn sqlite_mount_op(value: &Value) -> String {
    match parse_request::<SqliteMountRequest>(value) {
        Ok(request) => sqlite_mount_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_defaults_op() -> String {
    to_json(&defaults_json(osb_sqlite::defaults()))
}

pub(super) fn sqlite_set_defaults_typed(request: SqliteSetDefaultsRequest) -> String {
    let current = osb_sqlite::defaults();
    let next = osb_sqlite::Defaults {
        path: request.path.unwrap_or(current.path),
        file_table: file_table(current.file_table, request.table, request.columns),
        user_version: match request.user_version {
            Some(0) => None,
            Some(version) => Some(version),
            None => current.user_version,
        },
    };
    respond(osb_sqlite::set_defaults(next), |()| {
        defaults_json(osb_sqlite::defaults())
    })
}

pub(super) fn sqlite_set_defaults_op(value: &Value) -> String {
    match parse_request::<SqliteSetDefaultsRequest>(value) {
        Ok(request) => sqlite_set_defaults_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_reset_defaults_op() -> String {
    let defaults = osb_sqlite::Defaults::default();
    respond(osb_sqlite::set_defaults(defaults.clone()), |()| {
        defaults_json(defaults)
    })
}

pub(super) fn sqlite_user_version_typed(request: SqliteHandleRequest) -> String {
    respond(osb_sqlite::user_version(request.handle.into()), |version| {
        ScalarResult {
            value: version as f64,
        }
    })
}

pub(super) fn sqlite_user_version_op(value: &Value) -> String {
    match parse_request::<SqliteHandleRequest>(value) {
        Ok(request) => sqlite_user_version_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_set_user_version_typed(request: SqliteUserVersionRequest) -> String {
    respond(
        osb_sqlite::set_user_version(request.handle.into(), request.version),
        |()| ok(),
    )
}

pub(super) fn sqlite_set_user_version_op(value: &Value) -> String {
    match parse_request::<SqliteUserVersionRequest>(value) {
        Ok(request) => sqlite_set_user_version_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn sqlite_unmount_op() -> String {
    osb_sqlite::unmount();
    to_json(&ok())
}
