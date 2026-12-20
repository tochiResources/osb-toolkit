# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Diagnostic": "diagnostic",
    "DiagnosticCode": "diagnostic_code",
    "DiagnosticReport": "diagnostic_report",
    "DiagnosticSeverity": "diagnostic_severity",
    "FrameStats": "frame_stats",
    "FrameStatsOptions": "frame_stats_options",
    "FrameStatsReport": "frame_stats_report",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
