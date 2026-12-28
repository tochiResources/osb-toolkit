# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ArchiveEntry": "archive_entry",
    "ArchiveEntryInfo": "archive_entry_info",
    "ArchiveFile": "archive_file",
    "AssetCopyEntry": "asset_copy_entry",
    "AssetCopyPlan": "asset_copy_plan",
    "AssetKind": "asset_kind",
    "AssetManifest": "asset_manifest",
    "AssetManifestEntry": "asset_manifest_entry",
    "AssetSource": "asset_source",
    "ProjectArchive": "project_archive",
    "ProjectArchiveEntries": "project_archive_entries",
    "ProjectArchiveListing": "project_archive_listing",
    "ProjectComposition": "project_composition",
    "ProjectInfo": "project_info",
    "ProjectManifest": "project_manifest",
    "ProjectTargets": "project_targets",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
