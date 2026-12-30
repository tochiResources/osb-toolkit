# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AdapterIdRequest": "adapter_id_request",
    "AdapterRegisterRequest": "adapter_register_request",
    "AeBakeResult": "ae_bake_result",
    "AeBuildAepFileRequest": "ae_build_aep_file_request",
    "AeBuildAepFileResult": "ae_build_aep_file_result",
    "AeBuildAepRequest": "ae_build_aep_request",
    "AeDocumentParseRequest": "ae_document_parse_request",
    "AeParseAepRequest": "ae_parse_aep_request",
    "AeParseAepxRequest": "ae_parse_aepx_request",
    "AeParseLiveRequest": "ae_parse_live_request",
    "AeToLiveSnapshotRequest": "ae_to_live_snapshot_request",
    "AeWriteDocumentRequest": "ae_write_document_request",
    "AeWriteResult": "ae_write_result",
    "ImportPlanBaseNameRequest": "import_plan_base_name_request",
    "ImportPlanCreateRequest": "import_plan_create_request",
    "ImportPlanEstimateRequest": "import_plan_estimate_request",
    "ImportPlanFromAeProjectRequest": "import_plan_from_ae_project_request",
    "RenderPlanBakesRequest": "render_plan_bakes_request",
    "ScriptgenAeBrewRequest": "scriptgen_ae_brew_request",
    "ScriptgenSdkRequest": "scriptgen_sdk_request",
    "ScriptgenStorybrewRequest": "scriptgen_storybrew_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
