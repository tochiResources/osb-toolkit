# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AssetCopyPlanRequest": "asset_copy_plan_request",
    "AssetCopyRequest": "asset_copy_request",
    "AssetManifestRequest": "asset_manifest_request",
    "ProjectBytesRequest": "project_bytes_request",
    "ProjectClearDataRequest": "project_clear_data_request",
    "ProjectClearDataResult": "project_clear_data_result",
    "ProjectFolderRequest": "project_folder_request",
    "ProjectManifestRequest": "project_manifest_request",
    "ProjectPackFolderRequest": "project_pack_folder_request",
    "ProjectPackRequest": "project_pack_request",
    "ProjectSetExtensionRequest": "project_set_extension_request",
    "ProjectUnpackFolderRequest": "project_unpack_folder_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
