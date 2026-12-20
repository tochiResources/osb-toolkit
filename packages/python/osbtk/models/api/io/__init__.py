# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ExportOsbRequest": "export_osb_request",
    "ExportOsuRequest": "export_osu_request",
    "ExportOsuResult": "export_osu_result",
    "ExportStoryboardRequest": "export_storyboard_request",
    "InjectOsuEventsRequest": "inject_osu_events_request",
    "IoListEntriesRequest": "io_list_entries_request",
    "IoListEntriesResult": "io_list_entries_result",
    "IoListResult": "io_list_result",
    "IoReadResult": "io_read_result",
    "IoSetModifiedRequest": "io_set_modified_request",
    "IoTransferRequest": "io_transfer_request",
    "IoWriteRequest": "io_write_request",
    "IoWriteResult": "io_write_result",
    "IoWriteTextRequest": "io_write_text_request",
    "IoWriteTextResult": "io_write_text_result",
    "OszExportRequest": "osz_export_request",
    "OszImportRequest": "osz_import_request",
    "SqliteBatchRequest": "sqlite_batch_request",
    "SqliteExecuteResult": "sqlite_execute_result",
    "SqliteHandleRequest": "sqlite_handle_request",
    "SqliteHandleResult": "sqlite_handle_result",
    "SqliteMigrateRequest": "sqlite_migrate_request",
    "SqliteMigrateResult": "sqlite_migrate_result",
    "SqliteMountRequest": "sqlite_mount_request",
    "SqliteOpenRequest": "sqlite_open_request",
    "SqliteQueryResult": "sqlite_query_result",
    "SqliteSetDefaultsRequest": "sqlite_set_defaults_request",
    "SqliteStatementRequest": "sqlite_statement_request",
    "SqliteUserVersionRequest": "sqlite_user_version_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
