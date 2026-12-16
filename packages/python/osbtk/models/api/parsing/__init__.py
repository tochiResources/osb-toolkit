# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ExportOsuRequest": "export_osu_request",
    "ExportOsuResult": "export_osu_result",
    "ImportOsbResult": "import_osb_result",
    "OszExportRequest": "osz_export_request",
    "OszImportRequest": "osz_import_request",
    "ParseBytesRequest": "parse_bytes_request",
    "ParseObjRequest": "parse_obj_request",
    "ParseOsbResult": "parse_osb_result",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
