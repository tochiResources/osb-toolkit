# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "IoListResult": "io_list_result",
    "IoReadResult": "io_read_result",
    "IoTransferRequest": "io_transfer_request",
    "IoWriteRequest": "io_write_request",
    "IoWriteResult": "io_write_result",
    "IoWriteTextRequest": "io_write_text_request",
    "IoWriteTextResult": "io_write_text_result",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
