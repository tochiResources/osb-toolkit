# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AdapterCapability": "adapter_capability",
    "AdapterDescriptor": "adapter_descriptor",
    "AdapterDirection": "adapter_direction",
    "AdapterList": "adapter_list",
    "AeBrewComposition": "ae_brew_composition",
    "AeBrewScriptOptions": "ae_brew_script_options",
    "AeChannel": "ae_channel",
    "AeCompositionRow": "ae_composition_row",
    "AeDocument": "ae_document",
    "AeDocumentChunk": "ae_document_chunk",
    "AeDocumentFormat": "ae_document_format",
    "AeEffect": "ae_effect",
    "AeEffectRow": "ae_effect_row",
    "AeItem": "ae_item",
    "AeItemKind": "ae_item_kind",
    "AeKeyframe": "ae_keyframe",
    "AeKeyframeRow": "ae_keyframe_row",
    "AeLayer": "ae_layer",
    "AeLayerRow": "ae_layer_row",
    "AeLayerType": "ae_layer_type",
    "AeLiveSnapshot": "ae_live_snapshot",
    "AeMarker": "ae_marker",
    "AeMarkerRow": "ae_marker_row",
    "AeParseOptions": "ae_parse_options",
    "AeProject": "ae_project",
    "AeReport": "ae_report",
    "AeReportLoss": "ae_report_loss",
    "AeShape": "ae_shape",
    "AeShapeRow": "ae_shape_row",
    "AeSolid": "ae_solid",
    "AeSolidRow": "ae_solid_row",
    "AeStoryboardOptions": "ae_storyboard_options",
    "AeText": "ae_text",
    "AeTextRow": "ae_text_row",
    "BakeFormat": "bake_format",
    "BakeOutput": "bake_output",
    "BakePlan": "bake_plan",
    "BakePlanLayer": "bake_plan_layer",
    "BakePlanOptions": "bake_plan_options",
    "GeneratedFile": "generated_file",
    "GeneratedFiles": "generated_files",
    "ImportAudio": "import_audio",
    "ImportEstimate": "import_estimate",
    "ImportEstimateComposition": "import_estimate_composition",
    "ImportLayerGroup": "import_layer_group",
    "ImportLayerKind": "import_layer_kind",
    "ImportPlan": "import_plan",
    "ImportPlanLayer": "import_plan_layer",
    "ImportPlanOptions": "import_plan_options",
    "ImportStructure": "import_structure",
    "LayerTreatment": "layer_treatment",
    "SdkLanguage": "sdk_language",
    "StorybrewScriptOptions": "storybrew_script_options",
    "VisibilityWindow": "visibility_window",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
