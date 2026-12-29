import { mkdirSync, rmSync, writeFileSync } from 'node:fs';
import { dirname, join } from 'node:path';

import { modelCategory, modelSegments, tagCategory } from '../layout';
import { root } from '../shared';
import {
    osbClientResultInfo,
    isBindingProperty,
    isValueTag,
    operationSummary,
    optionFor,
    isCommandOperation,
    orderedProperties,
    overloadSets,
    ownOperations,
    parentOf,
    readContract,
    refName,
    runtimeTags,
    runtimeValueTags,
    snake,
    syntheticClientTags,
    tagConstants,
    valueModelName,
    valueRequestBinding,
} from './shared';
import type {
    Contract,
    Operation,
    OptionModel,
    OptionProperty,
    OverloadSet,
    TagConstant,
} from './shared';

/** The stateless tags that get an osb_client C++ client. */
const cppOsbClientTags = [
    'Engine',
    'Curve',
    'Parsing',
    'IO',
    'Sqlite',
    'Keyframe',
    'Timeline',
    'Color',
    'Math',
    'Vector2',
    'Vector3',
    'Vector4',
    'Matrix4',
    'Quaternion',
    'Box2',
    'Command',
    'Origin',
    'Easing',
    'StoryboardField',
    'OsuPlayfield',
    'Beatmap',
    'Camera2d',
    'Camera3d',
    'ControlPoint',
    'Diagnostics',
    'Optimize',
    'Image',
    'ImageGen',
    'Media',
    'Loop',
    'Orientation',
    'Procedural',
    'Subdivision',
    'Text',
    'Scene2d',
    'Scene3d',
    'Sprite2d',
    'Sprite3d',
    'Line2d',
    'Line3d',
    'Mesh2d',
    'Mesh3d',
    'Node2d',
    'Node3d',
    'Object2d',
    'Object3d',
    'Triangle2d',
    'Triangle3d',
    'Animation2d',
    'Animation3d',
    'World',
    'World2d',
    'World3d',
    'Layer2d',
    'Layer3d',
    'EffectLayer2d',
    'EffectLayer3d',
    'StoryboardObjectGenerator',
    'StoryboardObjectScene2d',
    'StoryboardObjectScene3d',
    'TimelineContext',
    'Helpers',
    'AfterEffects',
    'ImportPlan',
    'Assets',
    'Project',
    'Scriptgen',
    'Mask',
    'Render',
    'Adapter',
    'ThreeDChannelEffects',
    'AudioEffects',
    'BlurSharpenEffects',
    'ChannelEffects',
    'ColorCorrectionEffects',
    'DistortEffects',
    'ExpressionControlsEffects',
    'GenerateEffects',
    'ImmersiveVideoEffects',
    'KeyingEffects',
    'MatteEffects',
    'NoiseGrainEffects',
    'ObsoleteEffects',
    'PaintEffects',
    'PerspectiveEffects',
    'SimulationEffects',
    'StylizeEffects',
    'TextEffects',
    'TimeEffects',
    'TransitionEffects',
    'UtilityEffects',
] as const;

/** The tags whose original hand-written C++ osb_client clients wrapped `osbtk_sdk.hpp`. */
const cppLegacyOsbClientTags = new Set([
    'Core',
    'Curve',
    'Parsing',
    'Audio',
    'Diagnostics',
    'Optimize',
    'Image',
    'ImageGen',
    'Media',
    'Scene2d',
    'Scene3d',
    'Helpers',
]);

/** The handle-bound runtime tags; their clients are bound to a `Runtime`. */
const cppRuntimeTags = [
    'Generator',
    'Layer',
    'Group',
    'EffectLayer',
    'Sprite',
    'Animation',
    'Sample',
    'Audio',
] as const;

/** The C++ member order inside each `<X>Options` struct. */
const fieldOrder: Record<string, string[]> = {
    ApplyEasingRequest: ['easing', 't'],
    EasingValueRequest: ['easing', 't'],
    TextRequest: ['text'],
    ParseStoryboardRequest: ['text', 'detectLoops'],
    ImportOsbRequest: ['path', 'detectLoops'],
    CurveRequest: ['curve'],
    CurvePointRequest: ['curve', 't', 'byArcLength'],
    CurveSampleRequest: ['count', 'curve', 'byArcLength'],
    SimplifyRequest: ['points', 'tolerance'],
    CurveDistanceRequest: ['curve', 'point'],
    CurveOffsetRequest: ['curve', 'distance'],
    ArcRequest: ['center', 'radius', 'startAngle', 'sweepAngle', 'count'],
    EllipseRequest: ['center', 'radiusX', 'radiusY', 'count'],
    LineIntersectRequest: ['a1', 'a2', 'b1', 'b2'],
    GetOriginVectorRequest: ['origin', 'width', 'height'],
    InScreenBoundsRequest: ['position', 'size', 'rotation', 'origin'],
    FftRequest: ['path', 'time', 'magnitudes'],
    PathRequest: ['path'],
    ExtractAudioRequest: ['input', 'output', 'ffmpegPath'],
};

interface CppField {
    name: string;
    type: string;
    default?: string;
    doc?: string;
}

/**
 * Complex requests stay as a JSON string field because the hand-written C++ SDK
 * already takes their request body as JSON.
 */
const fieldOverrides: Record<string, CppField[]> = {
    EasingValueRequest: [
        {
            name: 'easing',
            type: 'sdk::EasingValue',
            default: 'sdk::OsbEasing::None',
            doc: 'The easing function or custom cubic-bezier curve.',
        },
        { name: 't', type: 'double', default: '0.0', doc: 'The normalized time in `0.0..=1.0`.' },
    ],
    OptimizeRequest: [
        { name: 'text', type: 'std::string', default: '""', doc: 'The storyboard text.' },
        {
            name: 'deduplicate',
            type: 'bool',
            default: 'false',
            doc: 'Whether to deduplicate commands.',
        },
        {
            name: 'remove_redundant',
            type: 'bool',
            default: 'false',
            doc: 'Remove zero-duration no-op commands.',
        },
        {
            name: 'merge_adjacent',
            type: 'bool',
            default: 'false',
            doc: 'Merge adjacent continuous commands.',
        },
        {
            name: 'split_threshold',
            type: 'std::optional<double>',
            doc: 'Split commands longer than this many milliseconds.',
        },
        {
            name: 'flatten_loops',
            type: 'bool',
            default: 'false',
            doc: 'Expand loop groups into top-level commands.',
        },
        {
            name: 'flatten_triggers',
            type: 'bool',
            default: 'false',
            doc: 'Expand trigger groups into top-level commands.',
        },
        {
            name: 'deduplicate_sprites',
            type: 'bool',
            default: 'false',
            doc: 'Remove duplicate sprites on a layer.',
        },
        {
            name: 'sort_sprites',
            type: 'bool',
            default: 'false',
            doc: 'Sort sprites by their earliest command time.',
        },
    ],
    OptimizeStoryboardRequest: [
        {
            name: 'storyboard_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The storyboard model as JSON.',
        },
        {
            name: 'options_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The optimization options as JSON.',
        },
    ],
    HelperRequest: [
        { name: 'name', type: 'std::string', default: '""', doc: 'The helper name.' },
        {
            name: 'input_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The helper input as a JSON object.',
        },
    ],
    Scene2dGenerateRequest: [
        {
            name: 'input_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The 2D scene as JSON.',
        },
    ],
    Scene2dAddChildRequest: [
        {
            name: 'scene_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The scene as JSON.',
        },
        {
            name: 'child_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The child node as JSON.',
        },
    ],
    Scene2dTimeRangeRequest: [
        {
            name: 'scene_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The scene as JSON.',
        },
    ],
    Scene3dGenerateRequest: [
        {
            name: 'input_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The 3D scene as JSON.',
        },
    ],
    Scene3dAddChildRequest: [
        {
            name: 'scene_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The scene as JSON.',
        },
        {
            name: 'child_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The child node as JSON.',
        },
    ],
    Scene3dTimeRangeRequest: [
        {
            name: 'scene_json',
            type: 'std::string',
            default: '"{}"',
            doc: 'The scene as JSON.',
        },
    ],
    CreateSpriteRequest: [
        { name: 'path', type: 'std::string', default: '""', doc: 'The texture path.' },
        {
            name: 'origin',
            type: 'sdk::OsbOrigin',
            default: 'sdk::OsbOrigin::Centre',
            doc: 'The sprite anchor origin.',
        },
        {
            name: 'position',
            type: 'std::optional<sdk::Vector2>',
            doc: 'The initial position; omitted means the sprite default.',
        },
        {
            name: 'layer',
            type: 'std::string',
            default: '""',
            doc: 'The target layer name.',
        },
    ],
    CreateAnimationRequest: [
        { name: 'path', type: 'std::string', default: '""', doc: 'The texture path.' },
        { name: 'frames', type: 'int', default: '0', doc: 'The number of frames.' },
        {
            name: 'frame_delay',
            type: 'double',
            default: '0.0',
            doc: 'Delay between frames, in milliseconds.',
        },
        {
            name: 'loop_type',
            type: 'sdk::OsbLoopType',
            default: 'sdk::OsbLoopType::LoopForever',
            doc: 'How the animation loops.',
        },
        {
            name: 'origin',
            type: 'sdk::OsbOrigin',
            default: 'sdk::OsbOrigin::Centre',
            doc: 'The sprite anchor origin.',
        },
        { name: 'position', type: 'sdk::Vector2', doc: 'The initial position.' },
        {
            name: 'layer',
            type: 'std::string',
            default: '""',
            doc: 'The target layer name.',
        },
    ],
    CreateSampleRequest: [
        { name: 'path', type: 'std::string', default: '""', doc: 'The sample path.' },
        { name: 'time', type: 'double', default: '0.0', doc: 'The sample time.' },
        { name: 'volume', type: 'double', default: '100.0', doc: 'The sample volume.' },
        {
            name: 'layer',
            type: 'std::string',
            default: '""',
            doc: 'The target layer name.',
        },
    ],
    GroupAddIndexRequest: [
        { name: 'index', type: 'double', default: '0.0', doc: 'The depth index.' },
    ],
    GroupChangePositionRequest: [
        {
            name: 'osb_layer',
            type: 'sdk::OsbLayer',
            default: 'sdk::OsbLayer::Background',
            doc: 'The destination osu! layer.',
        },
    ],
    GroupReverseDepthRequest: [
        {
            name: 'value',
            type: 'bool',
            default: 'false',
            doc: 'Whether children are emitted in reverse order.',
        },
    ],
    GroupCommandRequest: [
        { name: 'kind', type: 'std::string', default: '""', doc: 'The command kind.' },
        { name: 'start_time', type: 'double', default: '0.0', doc: 'The start time.' },
        { name: 'end_time', type: 'double', default: '0.0', doc: 'The end time.' },
        {
            name: 'easing',
            type: 'sdk::EasingValue',
            default: 'sdk::OsbEasing::None',
            doc: 'The easing function or custom cubic-bezier curve.',
        },
        {
            name: 'start_json',
            type: 'std::string',
            default: '""',
            doc: 'The start value as JSON (scalar, point or color).',
        },
        {
            name: 'end_json',
            type: 'std::string',
            default: '""',
            doc: 'The end value as JSON (scalar, point or color).',
        },
        {
            name: 'parameter',
            type: 'std::string',
            default: '""',
            doc: 'The parameter kind for a `parameter` command.',
        },
    ],
    CommandRequest: [
        { name: 'kind', type: 'std::string', default: '""', doc: 'The command kind.' },
        { name: 'start_time', type: 'double', default: '0.0', doc: 'The start time.' },
        { name: 'end_time', type: 'double', default: '0.0', doc: 'The end time.' },
        {
            name: 'easing',
            type: 'sdk::EasingValue',
            default: 'sdk::OsbEasing::None',
            doc: 'The easing function or custom cubic-bezier curve.',
        },
        {
            name: 'start_json',
            type: 'std::string',
            default: '""',
            doc: 'The start value as JSON (scalar, point or color).',
        },
        {
            name: 'end_json',
            type: 'std::string',
            default: '""',
            doc: 'The end value as JSON (scalar, point or color).',
        },
        {
            name: 'parameter',
            type: 'std::string',
            default: '""',
            doc: 'The parameter kind for a `parameter` command.',
        },
    ],
    TimeRequest: [{ name: 'time', type: 'double', default: '0.0', doc: 'The time.' }],
    RandomRequest: [
        { name: 'max', type: 'double', default: '0.0', doc: 'The exclusive upper bound.' },
        { name: 'min', type: 'double', default: '0.0', doc: 'The inclusive lower bound.' },
    ],
    LayerHandleRequest: [
        { name: 'name', type: 'std::string', default: '""', doc: 'The layer name.' },
        {
            name: 'osb_layer',
            type: 'std::optional<sdk::OsbLayer>',
            doc: 'The osu! layer assignment used when creating a custom layer.',
        },
    ],
    StartLoopGroupRequest: [
        { name: 'start_time', type: 'double', default: '0.0', doc: 'The loop start time.' },
        { name: 'count', type: 'double', default: '0.0', doc: 'The number of iterations.' },
    ],
    StartTriggerGroupRequest: [
        { name: 'name', type: 'std::string', default: '""', doc: 'The trigger name.' },
        { name: 'start_time', type: 'double', default: '0.0', doc: 'The trigger start time.' },
        { name: 'end_time', type: 'double', default: '0.0', doc: 'The trigger end time.' },
        { name: 'group', type: 'int', default: '0', doc: 'The trigger group index.' },
    ],
    GetFftRequest: [
        { name: 'time', type: 'double', default: '0.0', doc: 'The sample time.' },
        { name: 'magnitudes', type: 'int', default: '64', doc: 'The number of frequency bins.' },
        { name: 'cutoff', type: 'double', default: '0.0', doc: 'A frequency cut-off.' },
        { name: 'easing', type: 'std::string', default: '"None"', doc: 'The bin easing.' },
    ],
};

/** Options whose complex fields are typed models instead of raw JSON strings. */
const typedSources = new Set([
    'ImageProcessRequest',
    'RenderShapesRequest',
    'AtlasRequest',
    'ExtractFramesRequest',
    'EncodeVideoRequest',
    'ExtractAudioRequest',
    'MediaInfoRequest',
    'StoryboardVideoRequest',
    'ExportOsuRequest',
    'OszImportRequest',
    'OszExportRequest',
]);

/** The member order for the typed options, matching their call sites. */
const typedOrder: Record<string, string[]> = {
    ParseStoryboardRequest: ['text', 'detectLoops'],
    ImportOsbRequest: ['path', 'detectLoops'],
    ImageProcessRequest: ['path', 'output', 'options'],
    RenderShapesRequest: ['width', 'height', 'output', 'shapes', 'background', 'supersample'],
    AtlasRequest: ['paths', 'output', 'maxWidth', 'padding'],
    ExtractFramesRequest: [
        'input',
        'outputDir',
        'start',
        'end',
        'ffmpegPath',
        'fps',
        'count',
        'width',
        'height',
        'pixelFormat',
    ],
    EncodeVideoRequest: [
        'inputPattern',
        'output',
        'fps',
        'codec',
        'crf',
        'ffmpegPath',
        'ffprobePath',
        'pixelFormat',
    ],
    ExtractAudioRequest: ['input', 'output', 'ffmpegPath'],
    MediaInfoRequest: ['path', 'ffprobePath'],
    StoryboardVideoRequest: [
        'text',
        'resourceDir',
        'output',
        'outputDir',
        'format',
        'jpegQuality',
        'audioBitrate',
        'audioCodec',
        'audioPath',
        'beatmap',
        'codec',
        'embedMetadata',
        'embedThumbnail',
        'width',
        'height',
        'resolutionX',
        'resolutionY',
        'fps',
        'start',
        'end',
        'ffmpegPath',
        'ffprobePath',
        'pixelFormat',
        'preset',
        'crf',
        'videoBitrate',
        'hitobjects',
        'hitsounds',
        'skinHitsounds',
        'mapsetPath',
        'skinPath',
        'replayPath',
        'replayMode',
        'mods',
        'storyboardDim',
        'gameplayOpacity',
        'storyboardOpacity',
        'gameplay',
        'thumbnailPath',
        'thumbnailTime',
    ],
    ExportOsuRequest: ['beatmap'],
    OszImportRequest: ['path', 'outputDir'],
    OszExportRequest: ['output', 'files'],
};

/** Models the hand-written C++ SDK already provides. */
const sdkModels = new Set([
    'Vector2',
    'Vector3',
    'Vector4',
    'Color4',
    'CommandValue',
    'CurveSpec',
    'Easing',
    'EasingValue',
    'CubicBezierEasing',
]);

/** C++ keywords that cannot be used as method/field identifiers. */
const CPC_RESERVED = new Set([
    'alignas',
    'alignof',
    'and',
    'and_eq',
    'asm',
    'auto',
    'bitand',
    'bitor',
    'bool',
    'break',
    'case',
    'catch',
    'char',
    'char8_t',
    'char16_t',
    'char32_t',
    'class',
    'compl',
    'concept',
    'const',
    'consteval',
    'constexpr',
    'constinit',
    'const_cast',
    'continue',
    'co_await',
    'co_return',
    'co_yield',
    'decltype',
    'default',
    'delete',
    'do',
    'double',
    'dynamic_cast',
    'else',
    'enum',
    'explicit',
    'export',
    'extern',
    'false',
    'float',
    'for',
    'friend',
    'goto',
    'if',
    'inline',
    'int',
    'long',
    'mutable',
    'namespace',
    'new',
    'noexcept',
    'not',
    'not_eq',
    'nullptr',
    'operator',
    'or',
    'or_eq',
    'private',
    'protected',
    'public',
    'register',
    'reinterpret_cast',
    'requires',
    'return',
    'short',
    'signed',
    'sizeof',
    'static',
    'static_assert',
    'static_cast',
    'struct',
    'switch',
    'template',
    'this',
    'thread_local',
    'throw',
    'true',
    'try',
    'typedef',
    'typeid',
    'typename',
    'union',
    'unsigned',
    'using',
    'virtual',
    'void',
    'volatile',
    'wchar_t',
    'while',
    'xor',
    'xor_eq',
]);

function cppIdentifier(name: string): string {
    return CPC_RESERVED.has(name) ? `${name}_` : name;
}

/**
 * The core math value models, which the C++ SDK shares between the models and
 * the math clients, so they keep their names.
 */
const cppSharedValueModels = new Set([
    'Box2',
    'Matrix4',
    'Quaternion',
    'Vector2',
    'Vector3',
    'Vector4',
]);

/**
 * The C++ name of a generated model: a model named like a generated client class
 * (`Node2d`, `Beatmap`, ...) is suffixed `Model`, since C++ has no import aliases
 * and both live in `osb_client`.
 */
function cppModelName(name: string): string {
    const clientClass = cppOsbClientTags.includes(name) || cppRuntimeTags.includes(name);
    return clientClass && !cppSharedValueModels.has(name) ? `${name}Model` : name;
}

/** Enums the hand-written C++ SDK already provides together with `to_string`. */
const sdkEnums = new Set([
    'OsbOrigin',
    'OsbLoopType',
    'OsbLayer',
    'CurveKind',
    'BooleanOperation',
    'ColorSpace',
    'ColorApplyOp',
    'ColorName',
    'CommandRequestKind',
    'FlattenMode',
    'ChannelAxis',
    'FilesystemContext',
    'SliderCurveType',
    'LegacyAxis',
    'VideoCodec',
    'VideoPreset',
    'AudioCodec',
    'PixelFormat',
]);

type TypedKind = 'string' | 'int' | 'double' | 'bool' | 'enum' | 'model' | 'vector' | 'raw';

interface TypedType {
    base: string;
    kind: TypedKind;
    model?: string;
    item?: TypedType;
}

interface TypedField {
    key: string;
    name: string;
    type: string;
    optional: boolean;
    value: TypedType;
    doc?: string;
}

/** Maps a contract schema to the C++ type that carries it. */
const cppChildUnions = new Map<string, { node: string; nodeModel: string }>([
    ['Node2dChild', { node: 'Node2d', nodeModel: 'Node2dModel' }],
    ['Node3dChild', { node: 'Node3d', nodeModel: 'Node3dModel' }],
]);

function typedType(schema: any, contract: Contract): TypedType {
    const inner = schema?.oneOf?.find((part: any) => part.type !== 'null') ?? schema ?? {};
    if (inner.$ref) {
        const name = refName(inner)!;
        if (cppChildUnions.has(name)) return { base: name, kind: 'model', model: name };
        if (sdkEnums.has(name)) return { base: `sdk::${name}`, kind: 'enum', model: name };
        if (sdkModels.has(name)) return { base: `sdk::${name}`, kind: 'model', model: name };
        const target = contract.schemas[name];
        if (target && target.type !== 'object' && !Array.isArray(target.allOf)) {
            return { base: 'std::string', kind: 'string' };
        }
        return { base: cppModelName(name), kind: 'model', model: name };
    }
    const types = Array.isArray(inner.type)
        ? inner.type.filter((type: string) => type !== 'null')
        : [inner.type];
    if (types.includes('array')) {
        const item = typedType(inner.items ?? {}, contract);
        return { base: `std::vector<${item.base}>`, kind: 'vector', item };
    }
    switch (types[0]) {
        case 'integer':
            return { base: 'int', kind: 'int' };
        case 'number':
            return { base: 'double', kind: 'double' };
        case 'boolean':
            return { base: 'bool', kind: 'bool' };
        case 'string':
            return { base: 'std::string', kind: 'string' };
        default:
            return { base: 'std::string', kind: 'raw' };
    }
}

function isNullable(schema: any): boolean {
    return Array.isArray(schema?.type) && schema.type.includes('null');
}

function typedFields(option: OptionModel, contract: Contract): TypedField[] {
    const order = typedOrder[option.source] ?? option.properties.map(property => property.name);
    const byName = new Map(option.properties.map(property => [property.name, property]));
    return order.flatMap(key => {
        const property = byName.get(key);
        if (!property) return [];
        const value = typedType(property.schema, contract);
        const optional = isNullable(property.schema) || !property.required;
        return [
            {
                key,
                name: snake(key),
                type: optional ? `std::optional<${value.base}>` : value.base,
                optional,
                value,
                doc: property.description,
            },
        ];
    });
}

function mergedSchema(name: string, contract: Contract): any {
    const schema = contract.schemas[name] ?? {};
    if (!Array.isArray(schema.allOf)) return schema;
    const properties: Record<string, any> = {};
    const required: string[] = [];
    for (const part of schema.allOf) {
        const ref = refName(part);
        const base = ref ? mergedSchema(ref, contract) : part;
        Object.assign(properties, base?.properties ?? {});
        required.push(...(base?.required ?? []));
    }
    Object.assign(properties, schema.properties ?? {});
    required.push(...(schema.required ?? []));
    return {
        ...schema,
        type: schema.type ?? 'object',
        properties,
        required: [...new Set(required)],
    };
}

function schemaFields(name: string, contract: Contract): TypedField[] {
    const schema = mergedSchema(name, contract);
    const required = new Set<string>(schema.required ?? []);
    return Object.entries<any>(schema.properties ?? {}).map(([key, property]) => {
        // Scene/timeline containment is mutually recursive (scenes host timelines
        // and timelines host scenes); C++ value types cannot close that cycle
        // through std::optional, so these fields carry raw JSON arrays/objects.
        const recursiveTimelines =
            (name === 'Scene2d' || name === 'Scene3d') && key === 'timelines';
        // OcclusionOptions.2d/3d are recursive overrides; keep them as raw JSON
        // strings and give valid identifiers (keys cannot start with a digit).
        const occlusionDimension = name === 'OcclusionOptions' && (key === '2d' || key === '3d');
        const value =
            recursiveTimelines || occlusionDimension
                ? ({ base: 'std::string', kind: 'raw' } as TypedType)
                : typedType(property, contract);
        const optional = isNullable(property) || !required.has(key);
        return {
            key,
            name: occlusionDimension
                ? key === '2d'
                    ? 'dimension_2d'
                    : 'dimension_3d'
                : snake(key),
            type: optional ? `std::optional<${value.base}>` : value.base,
            optional,
            value,
            doc: property.description,
        };
    });
}

function typedDefault(field: TypedField): string {
    if (field.optional) return '';
    switch (field.value.kind) {
        case 'string':
            return '""';
        case 'int':
            return '0';
        case 'double':
            return '0.0';
        case 'bool':
            return 'false';
        case 'enum':
        case 'vector':
        case 'model':
            return '{}';
        case 'raw':
            return '"{}"';
    }
}

function encodeValue(value: TypedType, expression: string): string {
    switch (value.kind) {
        case 'string':
            return `sdk::detail::quote(${expression})`;
        case 'int':
            return `std::to_string(${expression})`;
        case 'double':
            return `sdk::detail::number(${expression})`;
        case 'bool':
            return `(${expression} ? "true" : "false")`;
        case 'enum':
            return `sdk::detail::quote(sdk::to_string(${expression}))`;
        case 'model':
            return value.model === 'Vector2'
                ? `detail::vec(${expression})`
                : value.model === 'CommandValue'
                  ? `sdk::command_value_json(${expression})`
                  : value.model === 'EasingValue'
                    ? `sdk::easing_value_json(${expression})`
                    : value.model === 'Easing'
                      ? `sdk::easing_json(${expression})`
                      : value.model === 'CubicBezierEasing'
                        ? `sdk::cubic_bezier_json(${expression})`
                        : `json(${expression})`;
        case 'vector':
            return `json(${expression})`;
        case 'raw':
            return expression;
    }
}

function emitSerializer(
    name: string,
    fields: TypedField[],
    fn = 'json',
    omit?: Set<string>
): string {
    const lines = [
        `inline std::string ${fn}(const ${name}& value) {`,
        '    std::string body = "{";',
        '    bool first = true;',
        '    const auto add = [&](const char* key, const std::string& encoded) {',
        '        if (!first) body += ",";',
        '        first = false;',
        '        body += "\\"" + std::string(key) + "\\":" + encoded;',
        '    };',
    ];
    for (const field of fields) {
        if (omit?.has(field.name)) continue;
        const name = cppIdentifier(field.name);
        const expression = field.optional
            ? encodeValue(field.value, `*value.${name}`)
            : encodeValue(field.value, `value.${name}`);
        if (field.optional) {
            lines.push(`    if (value.${name}) add("${field.key}", ${expression});`);
        } else {
            lines.push(`    add("${field.key}", ${expression});`);
        }
    }
    lines.push('    body += "}";', '    return body;', '}');
    return lines.join('\n');
}

function snakeToCamel(name: string): string {
    return name.replace(/_([a-z0-9])/g, (_, char: string) => char.toUpperCase());
}

function legacyFieldKey(
    option: OptionModel,
    fieldName: string
): { key: string; required: boolean } {
    const base = fieldName.replace(/_json$/, '');
    const property = option.properties.find(candidate => snake(candidate.name) === base);
    return {
        key: property?.name ?? snakeToCamel(base),
        required: property?.required ?? true,
    };
}

function encodeLegacyValue(type: string, expression: string, raw: boolean): string {
    if (type.startsWith('std::optional<') && type.endsWith('>')) {
        return encodeLegacyValue(type.slice('std::optional<'.length, -1), `*${expression}`, raw);
    }
    if (type === 'std::string') {
        return raw ? expression : `sdk::detail::quote(${expression})`;
    }
    if (type === 'int') return `std::to_string(${expression})`;
    if (type === 'double') return `sdk::detail::number(${expression})`;
    if (type === 'bool') return `(${expression} ? "true" : "false")`;
    if (type === 'sdk::Vector2') return `detail::vec(${expression})`;
    if (type === 'sdk::CurveSpec') return `detail::curve_spec(${expression})`;
    if (type === 'sdk::CubicBezierEasing') return `sdk::cubic_bezier_json(${expression})`;
    if (type === 'sdk::EasingValue') return `sdk::easing_value_json(${expression})`;
    if (type === 'sdk::OsbEasing') return `sdk::detail::quote(sdk::to_string(${expression}))`;
    if (type === 'sdk::Box2') return `detail::box2(${expression})`;
    if (
        type === 'sdk::OsbOrigin' ||
        type === 'sdk::OsbLoopType' ||
        type === 'sdk::OsbLayer' ||
        type === 'sdk::CurveKind' ||
        type === 'sdk::BooleanOperation'
    ) {
        return `sdk::detail::quote(sdk::to_string(${expression}))`;
    }
    if (type.startsWith('std::vector<') && type.endsWith('>')) {
        const item = type.slice('std::vector<'.length, -1);
        return `detail::array_json(${expression}, [](const ${item}& item) { return ${encodeLegacyValue(
            item,
            'item',
            false
        )}; })`;
    }
    throw new Error(`osb_client (cpp): cannot serialize legacy field type ${type}`);
}

function emitLegacySerializer(option: OptionModel, fields: CppField[]): string {
    const lines = [
        `inline std::string request_json(const ${option.name}& value) {`,
        '    std::string body = "{";',
        '    bool first = true;',
        '    const auto add = [&](const char* key, const std::string& encoded) {',
        '        if (!first) body += ",";',
        '        first = false;',
        '        body += "\\"" + std::string(key) + "\\":" + encoded;',
        '    };',
    ];
    for (const field of fields) {
        const { key, required } = legacyFieldKey(option, field.name);
        const name = cppIdentifier(field.name);
        const optional = field.type.startsWith('std::optional<');
        const raw = field.name.endsWith('_json') || field.name === 'input_json';
        const expression = encodeLegacyValue(field.type, `value.${name}`, raw);
        if (optional) {
            lines.push(`    if (value.${name}) add("${key}", ${expression});`);
        } else if (!required && field.type === 'std::string') {
            lines.push(`    if (!value.${name}.empty()) add("${key}", ${expression});`);
        } else {
            lines.push(`    add("${key}", ${expression});`);
        }
    }
    lines.push('    body += "}";', '    return body;', '}');
    return lines.join('\n');
}

function emitVectorSerializer(item: TypedType): string {
    return [
        `inline std::string json(const std::vector<${item.base}>& value) {`,
        `    return detail::array_json(value, [](const ${item.base}& item) {`,
        `        return ${encodeValue(item, 'item')};`,
        '    });',
        '}',
    ].join('\n');
}

function collectModels(contract: Contract, options: OptionModel[]): string[] {
    const seen = new Set<string>();
    const visiting = new Set<string>();
    const order: string[] = [];
    const visit = (schema: any): void => {
        const inner = schema?.oneOf?.find((part: any) => part.type !== 'null') ?? schema;
        if (!inner) return;
        if (inner.$ref) {
            const name = refName(inner)!.split('/').pop()!;
            if (sdkModels.has(name) || seen.has(name) || visiting.has(name)) return;
            const target = contract.schemas[name];
            if (!target || (target.type !== 'object' && !Array.isArray(target.allOf))) return;
            visiting.add(name);
            for (const part of target.allOf ?? []) {
                const parent = refName(part);
                if (parent) visit({ $ref: `#/components/schemas/${parent}` });
            }
            for (const [key, property] of Object.entries<any>(
                mergedSchema(name, contract).properties ?? {}
            )) {
                // The scene/timeline recursive containment fields are emitted as raw
                // JSON strings in the C++ models (see schemaFields), so they do not
                // create a model dependency edge.
                if (
                    ((name === 'Scene2d' || name === 'Scene3d') && key === 'timelines') ||
                    (name === 'OcclusionOptions' && (key === '2d' || key === '3d'))
                ) {
                    continue;
                }
                visit(property);
            }
            visiting.delete(name);
            seen.add(name);
            order.push(name);
            return;
        }
        if (Array.isArray(inner.type) ? inner.type.includes('array') : inner.type === 'array') {
            visit(inner.items);
        }
    };
    for (const option of options) {
        for (const property of option.properties) visit(property.schema);
    }
    for (const tag of runtimeValueTags) {
        visit({ $ref: `#/components/schemas/${valueModelName(tag)}` });
    }
    return order;
}

function stringEnumDefault(contract: Contract, property: any): string | undefined {
    const inner = property?.oneOf?.find((part: any) => part.type !== 'null') ?? property;
    const name = refName(inner);
    const target = name ? contract.schemas[name] : inner;
    if (!target || target.type !== 'string' || !Array.isArray(target.enum)) return undefined;
    const value = target.enum.includes('None') ? 'None' : target.enum[0];
    return JSON.stringify(value);
}

function emitModelStruct(name: string, contract: Contract): string {
    const schema = mergedSchema(name, contract);
    const parent = (contract.schemas[name]?.allOf ?? [])
        .map((part: any) => refName(part))
        .find((ref: string | undefined): ref is string => Boolean(ref));
    const inherited = new Set(
        parent ? Object.keys(mergedSchema(parent, contract).properties ?? {}) : []
    );
    const fields = schemaFields(name, contract)
        .filter(field => !inherited.has(field.key))
        .map(field => {
            const doc = `    /// ${oneLine(field.doc ?? `The \`${field.name}\` value.`)}\n`;
            let fallback = typedDefault(field);
            if (!field.optional && field.type === 'std::string') {
                const enumDefault = stringEnumDefault(contract, schema.properties?.[field.key]);
                if (enumDefault !== undefined) fallback = enumDefault;
            }
            if (name === 'ControlPoint' && field.name === 'sample_set') fallback = '"None"';
            if (name === 'ControlPoint' && field.name === 'speed_multiplier') fallback = '1.0';
            const value = fallback ? ` = ${fallback}` : '';
            return `${doc}    ${field.type} ${cppIdentifier(field.name)}${value};`;
        })
        .join('\n');
    const doc = schema.description
        ? `/// ${oneLine(schema.description)}\n`
        : `/// A \`${name}\` value.\n`;
    let extra = '';
    if (name === 'ControlPoint') {
        extra = `\n\n    /// Default constructor.\n    ControlPointModel() = default;\n    /// Converts from the hand-written SDK control point.\n    ControlPointModel(const sdk::ControlPoint& source) {\n        beat_duration = source.beat_duration;\n        beat_per_measure = source.beat_per_measure;\n        bpm = source.bpm;\n        custom_sample_set = source.custom_sample_set;\n        effect_flags = source.effect_flags;\n        is_kiai = source.is_kiai;\n        omit_first_bar_line = source.omit_first_bar_line;\n        sample_set = source.sample_set;\n        speed_multiplier = source.speed_multiplier;\n        time = source.time;\n        timing_change = source.timing_change;\n        volume = source.volume;\n    }`;
    } else if (name === 'Beatmap') {
        extra = `\n\n    /// Default constructor.\n    BeatmapModel() = default;\n    /// Converts from the hand-written SDK beatmap model.\n    BeatmapModel(const sdk::Beatmap& source) {\n        approach_rate = source.approach_rate;\n        artist = source.artist;\n        artist_unicode = source.artist_unicode.empty() ? std::nullopt : std::optional<std::string>(source.artist_unicode);\n        audio_filename = source.audio_filename;\n        audio_lead_in = source.audio_lead_in;\n        background_path = source.background_path;\n        beatmap_set_id = source.beatmap_set_id;\n        bookmarks = source.bookmarks;\n        for (const sdk::BeatmapBreak& item : source.breaks) {\n            BeatmapBreak entry;\n            entry.start_time = item.start_time;\n            entry.end_time = item.end_time;\n            breaks.push_back(entry);\n        }\n        circle_size = source.circle_size;\n        combo_colors = source.combo_colors;\n        creator = source.creator;\n        format_version = source.format_version;\n        hp_drain_rate = source.hp_drain_rate;\n        id = source.id;\n        mode = source.mode;\n        overall_difficulty = source.overall_difficulty;\n        preview_time = source.preview_time;\n        slider_multiplier = source.slider_multiplier;\n        slider_tick_rate = source.slider_tick_rate;\n        this->source = source.source.empty() ? std::nullopt : std::optional<std::string>(source.source);\n        stack_leniency = source.stack_leniency;\n        tags = source.tags.empty() ? std::nullopt : std::optional<std::string>(source.tags);\n        title = source.title;\n        title_unicode = source.title_unicode.empty() ? std::nullopt : std::optional<std::string>(source.title_unicode);\n        version = source.version;\n        for (const sdk::ControlPoint& point : source.timing_points) timing_points.emplace_back(point);\n        for (const sdk::HitObject& source_object : source.hit_objects) {\n            HitObject object;\n            object.additions = source_object.additions;\n            object.additions_sample_set = source_object.additions_sample_set;\n            object.color = source_object.color;\n            object.color_index = source_object.color_index;\n            object.combo_index = source_object.combo_index;\n            object.combo_offset = source_object.combo_offset;\n            object.custom_sample_set = source_object.custom_sample_set;\n            object.end_position = source_object.end_position;\n            object.end_time = source_object.end_time;\n            object.flags = source_object.flags;\n            switch (source_object.kind) {\n                case sdk::HitObjectKind::Slider: object.kind = \"Slider\"; break;\n                case sdk::HitObjectKind::Spinner: object.kind = \"Spinner\"; break;\n                case sdk::HitObjectKind::Hold: object.kind = \"Hold\"; break;\n                default: object.kind = \"Circle\"; break;\n            }\n            object.new_combo = source_object.new_combo;\n            object.sample_path = source_object.sample_path;\n            object.sample_set = source_object.sample_set;\n            if (!source_object.node_samples.empty()) {\n                object.node_samples.emplace();\n            }\n            for (const sdk::HitSample& source_sample : source_object.node_samples) {\n                HitSample sample;\n                sample.additions = source_sample.additions;\n                sample.additions_sample_set = source_sample.additions_sample_set;\n                sample.sample_set = source_sample.sample_set;\n                sample.custom_sample_set = source_sample.custom_sample_set;\n                sample.volume = source_sample.volume;\n                sample.sample_path = source_sample.sample_path;\n                object.node_samples->push_back(sample);\n            }\n            if (source_object.slider) {\n                SliderData slider;\n                slider.control_points = source_object.slider->control_points;\n                slider.curve_type = source_object.slider->curve_type;\n                if (!source_object.slider->segments.empty()) {\n                    slider.segments.emplace();\n                }\n                for (const sdk::SliderSegment& source_segment : source_object.slider->segments) {\n                    SliderSegment segment;\n                    segment.start_index = source_segment.start_index;\n                    segment.curve_type = source_segment.curve_type;\n                    slider.segments->push_back(segment);\n                }\n                slider.pixel_length = source_object.slider->pixel_length;\n                slider.repeat_count = source_object.slider->repeat_count;\n                slider.repeats = source_object.slider->repeats;\n                slider.tip_position = source_object.slider->tip_position;\n                slider.travel_count = source_object.slider->travel_count;\n                slider.travel_duration = source_object.slider->travel_duration;\n                object.slider = slider;\n            }\n            object.stack_height = source_object.stack_height;\n            object.stack_offset = source_object.stack_offset;\n            object.start_time = source_object.start_time;\n            object.volume = source_object.volume;\n            object.x = source_object.x;\n            object.y = source_object.y;\n            hit_objects.push_back(object);\n        }\n    }`;
    } else if (name === 'Box2') {
        extra = `

    /// Default constructor.
    Box2() = default;
    /// Creates a box from its minimum and maximum corners.
    Box2(sdk::Vector2 min_value, sdk::Vector2 max_value) : min(min_value), max(max_value) {}

    /// The zero box at the origin.
    static const Box2 Zero;
    static Box2 from_center_size(sdk::Vector2 center, sdk::Vector2 size_value) {
        const sdk::Vector2 half = size_value * 0.5;
        return Box2{center - half, center + half};
    }
    static Box2 from_points(const std::vector<sdk::Vector2>& points) {
        if (points.empty()) return Zero;
        sdk::Vector2 minimum = points.front();
        sdk::Vector2 maximum = points.front();
        for (const sdk::Vector2& point : points) {
            minimum = minimum.min(point);
            maximum = maximum.max(point);
        }
        return Box2{minimum, maximum};
    }
    double width() const { return max.x - min.x; }
    double height() const { return max.y - min.y; }
    sdk::Vector2 size() const { return max - min; }
    sdk::Vector2 half_size() const { return size() * 0.5; }
    sdk::Vector2 center() const { return (min + max) * 0.5; }
    bool contains(sdk::Vector2 point) const {
        return point.x >= min.x && point.x <= max.x && point.y >= min.y && point.y <= max.y;
    }
    bool intersects(const Box2& other) const {
        return min.x <= other.max.x && max.x >= other.min.x && min.y <= other.max.y && max.y >= other.min.y;
    }
    Box2 inflated(sdk::Vector2 amount) const { return Box2{min - amount, max + amount}; }
    Box2 translated(sdk::Vector2 offset) const { return Box2{min + offset, max + offset}; }`;
    } else if (name === 'Quaternion') {
        extra = `

    /// Default constructor.
    Quaternion() = default;
    /// Creates a quaternion from x, y, z, and w components.
    Quaternion(double x_value, double y_value, double z_value, double w_value)
        : w(w_value), x(x_value), y(y_value), z(z_value) {}

    /// The identity rotation.
    static const Quaternion Identity;
    /// The zero quaternion.
    static const Quaternion Zero;

    static Quaternion from_axis_angle(sdk::Vector3 axis, double angle) {
        const sdk::Vector3 normalized = axis.normalized();
        const double sin_half = std::sin(angle * 0.5);
        return Quaternion{normalized.x * sin_half, normalized.y * sin_half, normalized.z * sin_half, std::cos(angle * 0.5)};
    }
    static Quaternion from_euler_angles(double x_value, double y_value, double z_value) {
        const double sx = std::sin(x_value * 0.5), cx = std::cos(x_value * 0.5);
        const double sy = std::sin(y_value * 0.5), cy = std::cos(y_value * 0.5);
        const double sz = std::sin(z_value * 0.5), cz = std::cos(z_value * 0.5);
        return Quaternion{
            sx * cy * cz - cx * sy * sz,
            cx * sy * cz + sx * cy * sz,
            cx * cy * sz - sx * sy * cz,
            cx * cy * cz + sx * sy * sz,
        };
    }
    static Quaternion from_euler(double x_value, double y_value, double z_value) {
        return from_euler_angles(x_value, y_value, z_value);
    }
    double length() const { return std::sqrt(x * x + y * y + z * z + w * w); }
    double length_squared() const { return x * x + y * y + z * z + w * w; }
    Quaternion normalized() const {
        const double len = length();
        if (len == 0.0) return Identity;
        return Quaternion{x / len, y / len, z / len, w / len};
    }
    void normalize() { *this = normalized(); }
    Quaternion conjugate() const { return Quaternion{-x, -y, -z, w}; }
    Quaternion inverted() const {
        const double length_sq = length_squared();
        if (length_sq == 0.0) return Identity;
        const Quaternion c = conjugate();
        return Quaternion{c.x / length_sq, c.y / length_sq, c.z / length_sq, c.w / length_sq};
    }
    sdk::Vector3 transform(sdk::Vector3 vector) const {
        const Quaternion q = normalized();
        const sdk::Vector3 u{q.x, q.y, q.z};
        const sdk::Vector3 t = u.cross(vector) * 2.0;
        return vector + t * q.w + u.cross(t);
    }
    Matrix4 to_matrix() const;
    Quaternion multiply(const Quaternion& other) const {
        return Quaternion{
            w * other.x + x * other.w + y * other.z - z * other.y,
            w * other.y - x * other.z + y * other.w + z * other.x,
            w * other.z + x * other.y - y * other.x + z * other.w,
            w * other.w - x * other.x - y * other.y - z * other.z,
        };
    }
    static Quaternion slerp(Quaternion a, Quaternion b, double amount) {
        a = a.normalized();
        b = b.normalized();
        double dot = a.x * b.x + a.y * b.y + a.z * b.z + a.w * b.w;
        if (dot < 0.0) {
            b = Quaternion{-b.x, -b.y, -b.z, -b.w};
            dot = -dot;
        }
        if (dot > 0.9995) {
            return Quaternion{
                a.x + (b.x - a.x) * amount,
                a.y + (b.y - a.y) * amount,
                a.z + (b.z - a.z) * amount,
                a.w + (b.w - a.w) * amount,
            }.normalized();
        }
        const double theta = std::acos(std::clamp(dot, -1.0, 1.0));
        const double sin_theta = std::sin(theta);
        const double wa = std::sin((1.0 - amount) * theta) / sin_theta;
        const double wb = std::sin(amount * theta) / sin_theta;
        return Quaternion{
            a.x * wa + b.x * wb,
            a.y * wa + b.y * wb,
            a.z * wa + b.z * wb,
            a.w * wa + b.w * wb,
        }.normalized();
    }
    Quaternion operator*(const Quaternion& other) const { return multiply(other); }
    sdk::Vector3 operator*(sdk::Vector3 vector) const { return transform(vector); }`;
    } else if (name === 'Matrix4') {
        extra = `

    /// Creates the identity matrix.
    Matrix4()
        : m{1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0,
            0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0} {}
    /// Creates a matrix from its column-major elements.
    explicit Matrix4(std::vector<double> values) : m(std::move(values)) {}
    /// Creates a matrix from a braced list of column-major elements.
    Matrix4(std::initializer_list<double> values) : m(values) {}

    /// The zero matrix.
    static const Matrix4 Zero;
    static Matrix4 identity() { return Matrix4{}; }
    static Matrix4 translation(sdk::Vector3 translation_value) {
        Matrix4 result;
        result.m[12] = translation_value.x;
        result.m[13] = translation_value.y;
        result.m[14] = translation_value.z;
        return result;
    }
    static Matrix4 scale(sdk::Vector3 scale_value) {
        Matrix4 result;
        result.m[0] = scale_value.x;
        result.m[5] = scale_value.y;
        result.m[10] = scale_value.z;
        return result;
    }
    static Matrix4 rotation_x(double angle) {
        const double s = std::sin(angle), c = std::cos(angle);
        Matrix4 result;
        result.m[5] = c; result.m[6] = s; result.m[9] = -s; result.m[10] = c;
        return result;
    }
    static Matrix4 rotation_y(double angle) {
        const double s = std::sin(angle), c = std::cos(angle);
        Matrix4 result;
        result.m[0] = c; result.m[2] = -s; result.m[8] = s; result.m[10] = c;
        return result;
    }
    static Matrix4 rotation_z(double angle) {
        const double s = std::sin(angle), c = std::cos(angle);
        Matrix4 result;
        result.m[0] = c; result.m[1] = s; result.m[4] = -s; result.m[5] = c;
        return result;
    }
    static Matrix4 from_euler_xyz(double x_value, double y_value, double z_value) {
        return rotation_z(z_value).multiply(rotation_y(y_value)).multiply(rotation_x(x_value));
    }
    static Matrix4 from_quaternion(const Quaternion& quaternion);
    static Matrix4 look_at(sdk::Vector3 eye, sdk::Vector3 target, sdk::Vector3 up) {
        const sdk::Vector3 forward = (target - eye).normalized();
        const sdk::Vector3 side = forward.cross(up).normalized();
        const sdk::Vector3 up2 = side.cross(forward);
        return Matrix4{
            side.x, up2.x, -forward.x, 0.0,
            side.y, up2.y, -forward.y, 0.0,
            side.z, up2.z, -forward.z, 0.0,
            -side.dot(eye), -up2.dot(eye), forward.dot(eye), 1.0,
        };
    }
    static Matrix4 perspective(double fov_y, double aspect, double near_value, double far_value) {
        const double f = 1.0 / std::tan(fov_y * 0.5);
        const double range = 1.0 / (near_value - far_value);
        Matrix4 result{std::vector<double>(16, 0.0)};
        result.m[0] = f / aspect;
        result.m[5] = f;
        result.m[10] = (near_value + far_value) * range;
        result.m[11] = -1.0;
        result.m[14] = 2.0 * near_value * far_value * range;
        return result;
    }
    static Matrix4 orthographic(double left, double right, double bottom, double top, double near_value, double far_value) {
        Matrix4 result{std::vector<double>(16, 0.0)};
        result.m[0] = 2.0 / (right - left);
        result.m[5] = 2.0 / (top - bottom);
        result.m[10] = -2.0 / (far_value - near_value);
        result.m[12] = -(right + left) / (right - left);
        result.m[13] = -(top + bottom) / (top - bottom);
        result.m[14] = -(far_value + near_value) / (far_value - near_value);
        result.m[15] = 1.0;
        return result;
    }
    double at(int col, int row) const {
        const int index = col * 4 + row;
        return index >= 0 && index < static_cast<int>(m.size()) ? m[static_cast<size_t>(index)] : 0.0;
    }
    Matrix4 multiply(const Matrix4& other) const {
        std::vector<double> out(16, 0.0);
        for (int col = 0; col < 4; ++col) {
            for (int row = 0; row < 4; ++row) {
                for (int k = 0; k < 4; ++k) {
                    out[static_cast<size_t>(col * 4 + row)] += at(k, row) * other.at(col, k);
                }
            }
        }
        return Matrix4{std::move(out)};
    }
    sdk::Vector4 transform(sdk::Vector4 value) const {
        return sdk::Vector4{
            at(0, 0) * value.x + at(1, 0) * value.y + at(2, 0) * value.z + at(3, 0) * value.w,
            at(0, 1) * value.x + at(1, 1) * value.y + at(2, 1) * value.z + at(3, 1) * value.w,
            at(0, 2) * value.x + at(1, 2) * value.y + at(2, 2) * value.z + at(3, 2) * value.w,
            at(0, 3) * value.x + at(1, 3) * value.y + at(2, 3) * value.z + at(3, 3) * value.w,
        };
    }
    sdk::Vector3 transform_point(sdk::Vector3 point) const {
        const sdk::Vector4 clip = transform(sdk::Vector4{point.x, point.y, point.z, 1.0});
        if (std::abs(clip.w) < 1e-12) return sdk::Vector3{clip.x, clip.y, clip.z};
        return sdk::Vector3{clip.x / clip.w, clip.y / clip.w, clip.z / clip.w};
    }
    Matrix4 transpose() const {
        std::vector<double> out(16, 0.0);
        for (int col = 0; col < 4; ++col) {
            for (int row = 0; row < 4; ++row) {
                out[static_cast<size_t>(col * 4 + row)] = at(row, col);
            }
        }
        return Matrix4{std::move(out)};
    }
    double determinant() const {
        const auto minor = [&](int row, int col) {
            std::vector<double> values;
            for (int r = 0; r < 4; ++r) {
                if (r == row) continue;
                for (int c = 0; c < 4; ++c) {
                    if (c == col) continue;
                    values.push_back(at(c, r));
                }
            }
            return values[0] * (values[4] * values[8] - values[5] * values[7])
                - values[1] * (values[3] * values[8] - values[5] * values[6])
                + values[2] * (values[3] * values[7] - values[4] * values[6]);
        };
        double result = 0.0;
        for (int col = 0; col < 4; ++col) {
            result += (col % 2 == 0 ? 1.0 : -1.0) * at(col, 0) * minor(0, col);
        }
        return result;
    }
    Matrix4 operator*(const Matrix4& other) const { return multiply(other); }
    sdk::Vector4 operator*(sdk::Vector4 value) const { return transform(value); }`;
    }
    const inheritance = parent ? ` : ${cppModelName(parent)}` : '';
    let definitions = '';
    if (name === 'Box2') {
        definitions = '\ninline const Box2 Box2::Zero{sdk::Vector2::Zero, sdk::Vector2::Zero};';
    } else if (name === 'Quaternion') {
        definitions = `\ninline const Quaternion Quaternion::Identity{0.0, 0.0, 0.0, 1.0};
inline const Quaternion Quaternion::Zero{0.0, 0.0, 0.0, 0.0};
inline Matrix4 Matrix4::from_quaternion(const Quaternion& quaternion) {
    const Quaternion q = quaternion.normalized();
    const double xx = q.x * q.x, yy = q.y * q.y, zz = q.z * q.z;
    const double xy = q.x * q.y, xz = q.x * q.z, yz = q.y * q.z;
    const double wx = q.w * q.x, wy = q.w * q.y, wz = q.w * q.z;
    return Matrix4{
        1.0 - 2.0 * (yy + zz), 2.0 * (xy + wz), 2.0 * (xz - wy), 0.0,
        2.0 * (xy - wz), 1.0 - 2.0 * (xx + zz), 2.0 * (yz + wx), 0.0,
        2.0 * (xz + wy), 2.0 * (yz - wx), 1.0 - 2.0 * (xx + yy), 0.0,
        0.0, 0.0, 0.0, 1.0,
    };
}`;
    } else if (name === 'Matrix4') {
        definitions = '\ninline const Matrix4 Matrix4::Zero{std::vector<double>(16, 0.0)};';
    }
    const forward =
        name === 'Matrix4'
            ? '/// Forward declaration of `Quaternion` for matrix construction helpers.\nstruct Quaternion;\n\n'
            : '';
    return `${forward}${doc}struct ${cppModelName(name)}${inheritance} {\n${fields}${extra}\n};${definitions}`;
}

function oneLine(text: string): string {
    return text.replace(/\s+/g, ' ').trim();
}

function indent(text: string, spaces: number): string {
    const pad = ' '.repeat(spaces);
    return text
        .split('\n')
        .map(line => (line ? `${pad}${line}` : line))
        .join('\n');
}

function cppType(property: OptionProperty): string {
    const schema = property.schema;
    const inner = schema?.oneOf?.find((part: any) => part.type !== 'null') ?? schema;
    if (inner?.$ref) {
        const name = refName(inner)!;
        if (cppChildUnions.has(name)) return name;
        if (
            sdkEnums.has(name) ||
            sdkModels.has(name) ||
            name === 'OsbEasing' ||
            name === 'Easing' ||
            name === 'EasingValue'
        ) {
            return `sdk::${name}`;
        }
        return cppModelName(name);
    }
    const types = Array.isArray(inner?.type)
        ? inner.type.filter((type: string) => type !== 'null')
        : [inner?.type];
    if (types.includes('array')) {
        const item: OptionProperty = {
            name: property.name,
            description: property.description,
            required: true,
            type: 'unknown',
            nullable: false,
            refs: [],
            schema: inner?.items ?? {},
        };
        return `std::vector<${cppType(item)}>`;
    }
    switch (types[0]) {
        case 'integer':
            return 'int';
        case 'number':
            return 'double';
        case 'boolean':
            return 'bool';
        case 'string':
            return 'std::string';
        default:
            return 'std::string';
    }
}

function cppDefault(property: OptionProperty, type: string): string | undefined {
    const inner =
        property.schema?.oneOf?.find((part: any) => part.type !== 'null') ?? property.schema;
    if (type === 'std::string') {
        if (refName(inner) === 'OsbEasing') return 'sdk::OsbEasing::None';
        if (property.name.endsWith('Json') || property.name.endsWith('_json')) return '"{}"';
        return '""';
    }
    if (type === 'double') return '0.0';
    if (type === 'int') {
        if (property.required) return '0';
        if (property.name === 'count' || property.name === 'magnitudes') return '64';
        return '0';
    }
    if (type === 'bool') return 'false';
    if (type === 'sdk::OsbOrigin') return 'sdk::OsbOrigin::Centre';
    if (type.startsWith('sdk::') || type.startsWith('std::vector')) return '{}';
    return undefined;
}

function cppFields(source: string, contract: Contract): CppField[] {
    const override = fieldOverrides[source];
    if (override) return override;
    const schema = contract.schemas[source];
    const required = new Set<string>(schema?.required ?? []);
    const properties = schema?.properties ?? {};
    const order = fieldOrder[source] ?? Object.keys(properties);
    return order.flatMap(name => {
        const property = properties[name];
        if (!property) return [];
        if (isBindingProperty(name, property)) return [];
        const optionProperty: OptionProperty = {
            name,
            description: property.description,
            required: required.has(name),
            type: '',
            nullable: false,
            refs: [],
            schema: property,
        };
        const type = cppType(optionProperty);
        return [
            {
                name: snake(name),
                type,
                default: cppDefault(optionProperty, type),
                doc: property.description,
            },
        ];
    });
}

function emitOptions(
    option: OptionModel,
    contract: Contract,
    useTypedSources: Set<string>
): string {
    const schema = contract.schemas[option.source] ?? {};
    const fields = useTypedSources.has(option.source)
        ? typedFields(option, contract).map(field => {
              let fallback = typedDefault(field);
              if (!field.optional && field.type === 'std::string') {
                  const enumDefault = stringEnumDefault(contract, schema.properties?.[field.key]);
                  if (enumDefault !== undefined) fallback = enumDefault;
              }
              return {
                  name: field.name,
                  type: field.type,
                  default: fallback,
                  doc: field.doc,
              };
          })
        : cppFields(option.source, contract);
    const text = fields
        .map(field => {
            const doc = `    /// ${oneLine(field.doc ?? `The \`${field.name}\` value.`)}\n`;
            const value = field.default ? ` = ${field.default}` : '';
            return `${doc}    ${field.type} ${cppIdentifier(field.name)}${value};`;
        })
        .join('\n');
    const doc = option.description
        ? `/// ${oneLine(option.description)}\n`
        : `/// A \`${option.name}\` request.\n`;
    return `${doc}struct ${option.name} {\n${text}\n};`;
}

function cppResultType(tag: string, op: Operation): string {
    if (tag === 'Engine' && op.name === 'lineIntersect') return 'Json';
    const info = osbClientResultInfo(tag, op);
    switch (info.kind) {
        case 'sprite':
        case 'spriteClient':
            return 'Sprite';
        case 'animation':
            return 'Animation';
        case 'sample':
            return 'Sample';
        case 'layerObject':
        case 'layerClient':
            return 'Layer';
        case 'groupObject':
        case 'groupClient':
            return 'Group';
        case 'audioClient':
            return 'Audio';
        case 'valueClient':
            return info.raw ?? 'Json';
        case 'void':
            return 'void';
        case 'bool':
            return 'bool';
        case 'int':
        case 'layer':
            return 'int';
        case 'float':
            return 'double';
        case 'string':
            return 'std::string';
        case 'point':
        case 'unknown':
            return 'Json';
        default:
            if (info.raw === 'Beatmap') return 'sdk::Beatmap';
            if (info.raw === 'SpriteState') return 'sdk::SpriteState';
            if (info.raw === 'Box2') return 'sdk::Box2';
            if (info.raw === 'Vector2') return 'sdk::Vector2';
            if (info.raw === 'PointListResult') return 'sdk::PointList';
            if (info.raw === 'TextResult') return 'std::string';
            return 'Json';
    }
}

function cppBody(tag: string, op: Operation): string {
    const key = `${tag}.${op.name}`;
    switch (key) {
        case 'Engine.version':
            return 'return impl_.version();';
        case 'Easing.easingValue':
            return [
                'std::string body = "{\\"easing\\":" + sdk::easing_value_json(options.easing) + ",\\"t\\":" + sdk::detail::number(options.t) + "}";',
                'return detail::call(*library_, "Easing.easingValue", body).at("value").number();',
            ].join('\n');
        case 'Parsing.parseOsu':
            return 'return impl_.parse_beatmap(options.text);';
        case 'Parsing.parseOsb':
            return 'return impl_.parse_osb(options.text);';
        case 'Curve.length':
            return 'return impl_.length(options.curve);';
        case 'Curve.boundingBox':
            return 'return impl_.bounding_box(options.curve);';
        case 'Curve.point':
            return 'return impl_.point(options.curve, options.t, options.by_arc_length);';
        case 'Curve.tangent':
            return 'return impl_.tangent(options.curve, options.t);';
        case 'Curve.sample':
            return 'return impl_.sample(options.curve, options.count, options.by_arc_length);';
        case 'Curve.normal':
            return 'return impl_.normal(options.curve, options.t);';
        case 'Curve.curvature':
            return 'return impl_.curvature(options.curve, options.t);';
        case 'Curve.distanceTo':
            return 'return impl_.distance_to(options.curve, options.point);';
        case 'Curve.offset':
            return 'return impl_.offset(options.curve, options.distance);';
        case 'Curve.arc':
            return 'return impl_.arc(options.center, options.radius, options.start_angle, options.sweep_angle, options.count);';
        case 'Curve.ellipse':
            return 'return impl_.ellipse(options.center, options.radius_x, options.radius_y, options.count);';
        case 'Curve.lineIntersect':
            return 'return impl_.line_intersect(options.a1, options.a2, options.b1, options.b2);';
        case 'Curve.fit':
            return 'return impl_.fit(options.points, options.tolerance);';
        case 'Curve.stroke':
            return 'return impl_.stroke(options.points, options.width, options.closed);';
        case 'Curve.boolean':
            return 'return impl_.boolean(options.subject, options.clip, options.operation);';
        case 'Audio.fft':
            return [
                'return detail::call(*library_, "Audio.fft",',
                '    "{\\"path\\":" + sdk::detail::quote(options.path) +',
                '    ",\\"time\\":" + sdk::detail::number(options.time) +',
                '    ",\\"magnitudes\\":" + std::to_string(options.magnitudes) + "}");',
            ].join('\n');
        case 'Audio.getFft':
            return [
                'if (sb_ == nullptr) {',
                '    throw std::runtime_error("osbtk: Audio.getFft needs a runtime");',
                '}',
                'std::string body = "{\\"time\\":" + sdk::detail::number(options.time)',
                '    + ",\\"magnitudes\\":" + std::to_string(options.magnitudes)',
                '    + ",\\"cutoff\\":" + sdk::detail::number(options.cutoff)',
                '    + ",\\"easing\\":" + sdk::detail::quote(options.easing) + "}";',
                'return sb_->exec("Audio.getFft", body);',
            ].join('\n');
        case 'Audio.audioDuration':
            return [
                'if (sb_ == nullptr) {',
                '    throw std::runtime_error("osbtk: Audio.audioDuration needs a runtime");',
                '}',
                'return sb_->exec("Audio.audioDuration", "{}").at("audioDuration").number();',
            ].join('\n');
        case 'Diagnostics.diagnoseOsb':
            return 'return impl_.diagnose_osb(options.text);';
        case 'Diagnostics.diagnoseOsu':
            return 'return impl_.diagnose_osu(options.text);';
        case 'Helpers.call':
            return 'return impl_.call(options.name, options.input_json);';
        case 'Helpers.commands':
            return [
                'return detail::call(*library_, "Helpers.commands",',
                '    "{\\"name\\":" + sdk::detail::quote(options.name) +',
                '    ",\\"input\\":" + options.input_json + "}");',
            ].join('\n');
        case 'Helpers.keyframes':
            return [
                'return detail::call(*library_, "Helpers.keyframes",',
                '    "{\\"name\\":" + sdk::detail::quote(options.name) +',
                '    ",\\"input\\":" + options.input_json + "}");',
            ].join('\n');
        case 'Image.info':
            return 'return impl_.info(options.path);';
        case 'Image.process':
            return 'return impl_.process(options.path, options.output, json(options.options));';
        case 'ImageGen.renderShapes':
            return 'return impl_.render_shapes(request_json(options));';
        case 'ImageGen.packAtlas':
            return 'return impl_.pack_atlas(request_json(options));';
        case 'Media.info':
            return 'return detail::call(*library_, "Media.info", request_json(options));';
        case 'Media.extractFrames':
            return 'return impl_.extract_frames(request_json(options));';
        case 'Media.encodeVideo':
            return 'return impl_.encode_video(request_json(options));';
        case 'Media.extractAudio':
            return 'detail::call(*library_, "Media.extractAudio", request_json(options));';
        case 'Media.exportStoryboardVideo':
            return 'return impl_.export_storyboard(request_json(options));';
        case 'Media.exportStoryboardGIF':
            return 'return impl_.export_storyboard_gif(request_json(options));';
        case 'Media.exportStoryboardFrames':
            return 'return impl_.export_storyboard_frames(request_json(options));';
        case 'Optimize.optimizeOsb':
            return [
                'std::string optimize = "{\\"deduplicate\\":" + std::string(options.deduplicate ? "true" : "false");',
                'if (options.remove_redundant) optimize += ",\\"removeRedundant\\":true";',
                'if (options.merge_adjacent) optimize += ",\\"mergeAdjacent\\":true";',
                'if (options.split_threshold) optimize += ",\\"splitThreshold\\":" + sdk::detail::number(*options.split_threshold);',
                'if (options.flatten_loops) optimize += ",\\"flattenLoops\\":true";',
                'if (options.flatten_triggers) optimize += ",\\"flattenTriggers\\":true";',
                'if (options.deduplicate_sprites) optimize += ",\\"deduplicateSprites\\":true";',
                'if (options.sort_sprites) optimize += ",\\"sortSprites\\":true";',
                'optimize += "}";',
                'return impl_.optimize_osb_with_options(options.text, optimize);',
            ].join('\n');
        case 'Optimize.optimizeStoryboard':
            return 'return impl_.optimize_storyboard(options.storyboard_json, options.options_json);';
        case 'Optimize.optimizeOsu':
            return 'return impl_.optimize_osu(options.text);';
        case 'Scene2d.generate':
            return 'return detail::call(*library_, "Scene2d.generate", "{\\"input\\":" + options.input_json + "}");';
        case 'Scene2d.createNode':
            return 'return detail::call(*library_, "Scene2d.createNode", "{\\"layer\\":" + sdk::detail::quote(sdk::to_string(options.layer)) + ",\\"name\\":" + sdk::detail::quote(options.name) + "}");';
        case 'Scene2d.addChild':
            return 'return detail::call(*library_, "Scene2d.addChild", "{\\"scene\\":" + options.scene_json + ",\\"child\\":" + options.child_json + "}");';
        case 'Scene2d.timeRange':
            return 'return detail::call(*library_, "Scene2d.timeRange", "{\\"scene\\":" + options.scene_json + "}");';
        case 'Scene3d.generate':
            return 'return detail::call(*library_, "Scene3d.generate", "{\\"input\\":" + options.input_json + "}");';
        case 'Scene3d.createNode':
            return 'return detail::call(*library_, "Scene3d.createNode", "{}");';
        case 'Scene3d.addChild':
            return 'return detail::call(*library_, "Scene3d.addChild", "{\\"scene\\":" + options.scene_json + ",\\"child\\":" + options.child_json + "}");';
        case 'Scene3d.timeRange':
            return 'return detail::call(*library_, "Scene3d.timeRange", "{\\"scene\\":" + options.scene_json + "}");';
        default:
            throw new Error(`osb_client (cpp): no body for ${key}`);
    }
}

function cppRuntimeBody(tag: string, op: Operation): string {
    const key = `${tag}.${op.name}`;
    switch (key) {
        case 'Generator.beatmap':
            return 'return sdk::parse_beatmap_json(sb_->exec("Generator.beatmap", "{}"));';
        case 'Generator.controlPointAt':
            return 'return sb_->exec("Generator.controlPointAt", "{\\"time\\":" + sdk::detail::number(options.time) + "}");';
        case 'Generator.loadBeatmap':
            return 'return sb_->exec("Generator.loadBeatmap", "{\\"text\\":" + sdk::detail::quote(options.text) + "}");';
        case 'Generator.random':
            return 'return sb_->exec("Generator.random", "{\\"max\\":" + sdk::detail::number(options.max) + ",\\"min\\":" + sdk::detail::number(options.min) + "}").at("value").number();';
        case 'Generator.spriteCount':
            return 'return static_cast<int>(sb_->exec("Generator.spriteCount", "{}").at("spriteCount").number());';
        case 'Generator.storyboard':
            return 'return sb_->exec("Generator.storyboard", "{}");';

        case 'Generator.timingPointAt':
            return 'return sb_->exec("Generator.timingPointAt", "{\\"time\\":" + sdk::detail::number(options.time) + "}");';
        case 'Layer.addIndex':
            return 'sb_->exec("Layer.addIndex", "{\\"layer\\":" + std::to_string(handle_) + ",\\"index\\":" + sdk::detail::number(options.index) + "}");';
        case 'Layer.changePosition':
            return 'sb_->exec("Layer.changePosition", "{\\"layer\\":" + std::to_string(handle_) + ",\\"osbLayer\\":" + sdk::detail::quote(sdk::to_string(options.osb_layer)) + "}");';
        case 'Layer.flush':
            return 'return static_cast<int>(sb_->exec("Layer.flush", "{\\"layer\\":" + std::to_string(handle_) + "}").at("removed").number());';
        case 'Layer.createAnimation':
            return [
                'std::string body = "{\\"layerHandle\\":" + std::to_string(handle_)',
                '    + ",\\"path\\":" + sdk::detail::quote(options.path)',
                '    + ",\\"frames\\":" + std::to_string(options.frames)',
                '    + ",\\"frameDelay\\":" + sdk::detail::number(options.frame_delay)',
                '    + ",\\"loopType\\":" + sdk::detail::quote(sdk::to_string(options.loop_type))',
                '    + ",\\"origin\\":" + sdk::detail::quote(sdk::to_string(options.origin))',
                '    + ",\\"position\\":" + detail::vec(options.position);',
                'if (!options.layer.empty()) body += ",\\"layer\\":" + sdk::detail::quote(options.layer);',
                'body += "}";',
                'sdk::Json handle = sb_->exec("Layer.createAnimation", body);',
                'return create_animation_client(static_cast<int>(handle.at("layer").number()),',
                '                               static_cast<int>(handle.at("sprite").number()));',
            ].join('\n');
        case 'Layer.createSample':
            return [
                'std::string body = "{\\"layerHandle\\":" + std::to_string(handle_)',
                '    + ",\\"path\\":" + sdk::detail::quote(options.path)',
                '    + ",\\"time\\":" + sdk::detail::number(options.time)',
                '    + ",\\"volume\\":" + sdk::detail::number(options.volume);',
                'if (!options.layer.empty()) body += ",\\"layer\\":" + sdk::detail::quote(options.layer);',
                'body += "}";',
                'sdk::Json handle = sb_->exec("Layer.createSample", body);',
                'return create_sample_client(static_cast<int>(handle.at("layer").number()),',
                '                            static_cast<int>(handle.at("sample").number()));',
            ].join('\n');
        case 'Layer.createGroup':
            return [
                'sdk::Json handle = sb_->exec("Layer.createGroup",',
                '    "{\\"layer\\":" + std::to_string(handle_) + "}");',
                'return create_group_client(static_cast<int>(handle.at("layer").number()));',
            ].join('\n');
        case 'Layer.createSprite':
            return [
                'std::string body = "{\\"layerHandle\\":" + std::to_string(handle_)',
                '    + ",\\"path\\":" + sdk::detail::quote(options.path)',
                '    + ",\\"origin\\":" + sdk::detail::quote(sdk::to_string(options.origin));',
                'if (options.position) body += ",\\"position\\":" + detail::vec(*options.position);',
                'if (!options.layer.empty()) body += ",\\"layer\\":" + sdk::detail::quote(options.layer);',
                'body += "}";',
                'sdk::Json handle = sb_->exec("Layer.createSprite", body);',
                'return create_sprite_client(static_cast<int>(handle.at("layer").number()),',
                '                            static_cast<int>(handle.at("sprite").number()));',
            ].join('\n');
        case 'Layer.discard':
            return 'return static_cast<int>(sb_->exec("Layer.discard", "{\\"layer\\":" + std::to_string(handle_) + "}").at("layerCount").number());';
        case 'Layer.discardSprite':
            return 'return sb_->exec("Layer.discardSprite", "{\\"layer\\":" + std::to_string(handle_) + ",\\"sprite\\":" + std::to_string(sprite) + "}").at("value").boolean();';
        case 'Layer.indexes':
            return 'return sb_->exec("Layer.indexes", "{\\"layer\\":" + std::to_string(handle_) + "}");';
        case 'Layer.moveToBottom':
            return 'sb_->exec("Layer.moveToBottom", "{\\"layer\\":" + std::to_string(handle_) + "}");';
        case 'Layer.moveToTop':
            return 'sb_->exec("Layer.moveToTop", "{\\"layer\\":" + std::to_string(handle_) + "}");';
        case 'Layer.reverseDepth':
            return 'sb_->exec("Layer.reverseDepth", "{\\"layer\\":" + std::to_string(handle_) + ",\\"value\\":" + (options.value ? "true" : "false") + "}");';
        case 'Group.discardSprite':
            return 'return sb_->exec("Group.discardSprite", "{\\"layer\\":" + std::to_string(handle_) + ",\\"sprite\\":" + std::to_string(sprite) + "}").at("value").boolean();';
        case 'Sprite.endGroup':
            return 'sb_->exec("Sprite.endGroup", "{\\"layer\\":" + std::to_string(layer_) + ",\\"sprite\\":" + std::to_string(sprite_) + "}");';
        case 'Sprite.info':
            return 'return sb_->exec("Sprite.info", "{\\"layer\\":" + std::to_string(layer_) + ",\\"sprite\\":" + std::to_string(sprite_) + "}");';
        case 'Sprite.startLoopGroup':
            return 'sb_->exec("Sprite.startLoopGroup", "{\\"layer\\":" + std::to_string(layer_) + ",\\"sprite\\":" + std::to_string(sprite_) + ",\\"startTime\\":" + sdk::detail::number(options.start_time) + ",\\"count\\":" + sdk::detail::number(options.count) + "}");';
        case 'Sprite.startTriggerGroup':
            return 'sb_->exec("Sprite.startTriggerGroup", "{\\"layer\\":" + std::to_string(layer_) + ",\\"sprite\\":" + std::to_string(sprite_) + ",\\"name\\":" + sdk::detail::quote(options.name) + ",\\"startTime\\":" + sdk::detail::number(options.start_time) + ",\\"endTime\\":" + sdk::detail::number(options.end_time) + ",\\"group\\":" + std::to_string(options.group) + "}");';
        case 'Sprite.stateAt':
            return 'return sdk::parse_state(sb_->exec("Sprite.stateAt", "{\\"layer\\":" + std::to_string(layer_) + ",\\"sprite\\":" + std::to_string(sprite_) + ",\\"time\\":" + sdk::detail::number(options.time) + "}"));';
        default:
            throw new Error(`osb_client (cpp): no runtime body for ${key}`);
    }
}

function cppStatelessImpl(tag: string): { impl?: string; curve?: boolean } {
    switch (tag) {
        case 'Engine':
            return { impl: 'sdk::Client' };
        case 'Parsing':
            return { impl: 'sdk::Storyboarding', curve: true };
        case 'Helpers':
            return { impl: 'sdk::Scene3d::Helpers' };
        case 'ImageGen':
            return { impl: 'sdk::ImageGen' };
        case 'Scene2d':
        case 'Scene3d':
            return {};
        default:
            return cppLegacyOsbClientTags.has(tag) ? { impl: `sdk::${tag}` } : {};
    }
}

function genericResult(tag: string, op: Operation, callExpression: string): string {
    const result = cppResultType(tag, op);
    const info = osbClientResultInfo(tag, op);
    const property = info.property ?? 'value';
    if (info.kind === 'valueClient') {
        return `Json response = ${callExpression};\n        return ${info.raw}(response, *library_);`;
    }
    if (result === 'void') return `${callExpression};`;
    if (result === 'sdk::Beatmap') return `return sdk::parse_beatmap_json(${callExpression});`;
    if (result === 'sdk::SpriteState') return `return sdk::parse_state(${callExpression});`;
    if (result === 'sdk::Box2') return `return detail::parse_box2(${callExpression});`;
    if (result === 'sdk::Vector2') {
        const source =
            info.kind === 'model' ? `${callExpression}.at("${property}")` : callExpression;
        return `return sdk::parse_vec2(${source});`;
    }
    if (result === 'sdk::PointList') return `return detail::parse_points(${callExpression});`;
    if (result === 'std::string') return `return ${callExpression}.at("value").string();`;
    switch (info.kind) {
        case 'bool':
            return `return ${callExpression}.at("${property}").boolean();`;
        case 'int':
        case 'layer':
            return `return static_cast<int>(${callExpression}.at("${property}").number());`;
        case 'float':
            return `return ${callExpression}.at("${property}").number();`;
        case 'string':
            return `return ${callExpression}.at("${property}").string();`;
        case 'unknown':
        case 'point':
        case 'numberArray':
        case 'model':
        case 'modelArray':
            return `return ${callExpression}.at("${property}");`;
        default:
            return `return ${callExpression};`;
    }
}

function genericOptionBody(option: OptionModel | undefined): string {
    return (option?.properties.length ?? 0) > 0 ? 'request_json(options)' : '"{}"';
}

function genericOsbClientBody(tag: string, op: Operation, option: OptionModel | undefined): string {
    const callExpression =
        tag === 'Audio' &&
        (op.name === 'audioDuration' || op.name === 'getFft' || op.name === 'getFftFrequency')
            ? `detail::call_runtime(sb_, "${tag}.${op.name}", ${genericOptionBody(option)})`
            : `detail::call(*library_, "${tag}.${op.name}", ${genericOptionBody(option)})`;
    return genericResult(tag, op, callExpression);
}

function genericValueBody(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    contract: Contract
): string {
    const binding = op.body ? valueRequestBinding(tag, op.body, contract) : undefined;
    const optionsExpr = (option?.properties.length ?? 0) > 0 ? 'request_json(options)' : '"{}"';
    const requestExpr = binding
        ? `detail::merge_json("{\\"${binding}\\":" + detail::encode_json(value_) + "}", ${optionsExpr})`
        : optionsExpr;
    const callExpression = `detail::call(*library_, "${tag}.${op.name}", ${requestExpr})`;
    return genericResult(tag, op, callExpression);
}

function genericRuntimeBody(tag: string, op: Operation, option: OptionModel | undefined): string {
    let base = '"{}"';
    if (tag === 'Sprite' || tag === 'Animation') {
        base =
            '"{\\"layer\\":" + std::to_string(layer_) + ",\\"sprite\\":" + std::to_string(sprite_) + "}"';
    } else if (tag === 'Layer' || tag === 'EffectLayer') {
        base = '"{\\"layer\\":" + std::to_string(handle_) + "}"';
    } else if (tag === 'Group') {
        const layerHandle =
            op.body === 'CreateSpriteRequest' ||
            op.body === 'CreateAnimationRequest' ||
            op.body === 'CreateSampleRequest';
        base = layerHandle
            ? '"{\\"layerHandle\\":" + std::to_string(handle_) + "}"'
            : '"{\\"layer\\":" + std::to_string(handle_) + "}"';
    } else if (tag === 'Sample' && op.name !== 'create') {
        base =
            '"{\\"layer\\":" + std::to_string(layer_) + ",\\"sample\\":" + std::to_string(sample_) + "}"';
    }
    const body =
        (option?.properties.length ?? 0) > 0
            ? `detail::merge_json(${base}, request_json(options))`
            : base;
    const callExpression = `sb_->exec("${tag}.${op.name}", ${body})`;
    const info = osbClientResultInfo(tag, op);
    if (info.kind === 'sprite' || info.kind === 'spriteClient') {
        return [
            `sdk::Json handle = ${callExpression};`,
            'return create_sprite_client(static_cast<int>(handle.at("layer").number()),',
            '                            static_cast<int>(handle.at("sprite").number()));',
        ].join('\n');
    }
    if (info.kind === 'animation') {
        return [
            `sdk::Json handle = ${callExpression};`,
            'return create_animation_client(static_cast<int>(handle.at("layer").number()),',
            '                               static_cast<int>(handle.at("sprite").number()));',
        ].join('\n');
    }
    if (info.kind === 'sample') {
        return [
            `sdk::Json handle = ${callExpression};`,
            'return create_sample_client(static_cast<int>(handle.at("layer").number()),',
            '                            static_cast<int>(handle.at("sample").number()));',
        ].join('\n');
    }
    if (info.kind === 'groupObject' || info.kind === 'groupClient') {
        return [
            `sdk::Json handle = ${callExpression};`,
            'return create_group_client(static_cast<int>(handle.at("layer").number()));',
        ].join('\n');
    }
    if (info.kind === 'layerObject' || info.kind === 'layerClient') {
        return [
            `sdk::Json handle = ${callExpression};`,
            'return create_layer_client(static_cast<int>(handle.at("layer").number()));',
        ].join('\n');
    }
    if (info.kind === 'audioClient') {
        return [`${callExpression};`, 'return Audio(*library_, bridge_);'].join('\n');
    }
    return genericResult(tag, op, callExpression);
}

interface CppMethodInfo {
    result: string;
    name: string;
    params: string;
    isConst: boolean;
    doc: string;
    body: string;
}

function cppOptionFieldLookup(
    option: OptionModel,
    contract: Contract,
    useTypedSources: Set<string>
): Map<string, CppField> {
    const fields: CppField[] = useTypedSources.has(option.source)
        ? typedFields(option, contract).map(field => ({
              name: field.name,
              type: field.type,
              doc: field.doc,
          }))
        : cppFields(option.source, contract);
    const lookup = new Map<string, CppField>();
    for (const field of fields) {
        const base = field.name.replace(/_json$/, '');
        const property =
            option.properties.find(candidate => snake(candidate.name) === field.name) ??
            option.properties.find(candidate => snake(candidate.name) === base) ??
            option.properties.find(candidate => candidate.name === snakeToCamel(base)) ??
            option.properties.find(candidate => candidate.name === snakeToCamel(field.name));
        if (property) lookup.set(property.name, field);
    }
    for (const property of option.properties) {
        if (!lookup.has(property.name)) {
            const direct = fields.find(field => field.name === snake(property.name));
            if (direct) lookup.set(property.name, direct);
        }
    }
    return lookup;
}

function cppPositionalSignature(
    option: OptionModel,
    subset: OptionProperty[],
    lookup: Map<string, CppField>
): { params: string; assignments: string[] } {
    const params: string[] = [];
    const assignments: string[] = [];
    for (const property of subset) {
        const field = lookup.get(property.name);
        if (!field) {
            throw new Error(`osb_client (cpp): missing field for ${option.name}.${property.name}`);
        }
        const param = cppIdentifier(snake(property.name));
        params.push(`${field.type} ${param}`);
        assignments.push(`    options.${cppIdentifier(field.name)} = ${param};`);
    }
    return { params: params.join(', '), assignments };
}

function cppPositionalOverloads(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    info: CppMethodInfo,
    contract: Contract,
    runtime: boolean,
    useTypedSources: Set<string>
): { decls: string[]; defs: string[] } {
    if (!option || option.properties.length === 0 || op.name === 'configure') {
        return { decls: [], defs: [] };
    }
    if (runtime && tag === 'Generator' && (op.name === 'getLayer' || op.name === 'createGroup')) {
        return { decls: [], defs: [] };
    }
    const lookup = cppOptionFieldLookup(option, contract, useTypedSources);
    const allProperties = orderedProperties(option);
    const missing = allProperties.filter(property => !lookup.has(property.name));
    // A source whose nested object is flattened into the options struct (`OptimizeRequest`)
    // still gets positional overloads for its other fields: the flattened fields are
    // set through a trailing options struct.
    const flattened = option.source in fieldOverrides;
    if (missing.some(property => property.required) && !flattened) {
        console.warn(
            `osb_client (cpp): skipping positional overloads for ${option.name}; unmapped required fields: ${missing
                .filter(property => property.required)
                .map(property => property.name)
                .join(', ')}`
        );
        return { decls: [], defs: [] };
    }
    if (isCommandOperation(op)) {
        const decls: string[] = [];
        const defs: string[] = [];
        for (const set of overloadSets(op, option)) {
            // C++ has no trailing options parameter: the extra fields (`lockedAxes`, ...)
            // are set through the options struct, so the rest form would repeat the last set.
            if (set.rest) continue;
            const params = set
                .map(
                    param =>
                        `${lookup.get(param.fields[0]!)!.type} ${cppIdentifier(snake(param.name))}`
                )
                .join(', ');
            const assignments = set.flatMap(param =>
                param.fields.map(
                    field =>
                        `    positional_options.${cppIdentifier(lookup.get(field)!.name)} = ${cppIdentifier(snake(param.name))};`
                )
            );
            decls.push(
                `${info.doc}    ${runtime ? '' : 'static '}${info.result} ${info.name}(${params});`
            );
            defs.push(
                `inline ${info.result} ${tag}Base::${info.name}(${params}) {\n    ${option.name} positional_options;\n${assignments.join('\n')}\n    ${info.result === 'void' ? '' : 'return '}${tag}Base::${info.name}(positional_options);\n}`
            );
        }
        return { decls, defs };
    }
    const decls: string[] = [];
    const defs: string[] = [];
    const seen = new Set<string>();
    const candidates = overloadSets(op, option).flatMap((original): OverloadSet[] => {
        if (!flattened) return [original];
        // Without the flattened fields: the mapped fields alone, and the mapped fields
        // followed by the options struct for the rest.
        const plain: OverloadSet = original.filter(param => lookup.has(param.property.name));
        const withRest: OverloadSet = [...plain];
        withRest.rest = original.rest ?? [];
        return plain.length === original.length && !original.rest ? [plain] : [plain, withRest];
    });
    for (const set of candidates) {
        if (set.some(param => !lookup.has(param.property.name))) continue;
        const key = `${set.map(param => param.property.name).join(',')}${set.rest ? '+rest' : ''}`;
        if (seen.has(key)) continue;
        seen.add(key);
        if (set.length === 1 && !set.rest) {
            const field = lookup.get(set[0]!.property.name)!;
            const condition = `std::enable_if_t<std::is_constructible_v<${field.type}, T>, int>`;
            decls.push(
                `${info.doc}    template <typename T, ${condition} = 0> ${runtime ? '' : 'static '}${info.result} ${info.name}(T&& value);`
            );
            defs.push(
                `template <typename T, ${condition}> inline ${info.result} ${tag}Base::${info.name}(T&& value) {\n    ${option.name} positional_options;\n    positional_options.${cppIdentifier(field.name)} = std::forward<T>(value);\n    ${info.result === 'void' ? '' : 'return '}${tag}Base::${info.name}(positional_options);\n}`
            );
            continue;
        }
        if (set.length === 0) continue;
        const { params, assignments } = cppPositionalSignature(
            option,
            set.map(param => param.property),
            lookup
        );
        const allParams = set.rest ? `${params}, ${option.name} positional_options` : params;
        decls.push(
            `${info.doc}    ${runtime ? '' : 'static '}${info.result} ${info.name}(${allParams});`
        );
        const renamedAssignments = assignments.map(line =>
            line.replace(/\boptions\./, 'positional_options.')
        );
        const declare = set.rest ? '' : `    ${option.name} positional_options;\n`;
        defs.push(
            `inline ${info.result} ${tag}Base::${info.name}(${allParams}) {\n${declare}${renamedAssignments.join('\n')}${renamedAssignments.length ? '\n' : ''}    ${info.result === 'void' ? '' : 'return '}${tag}Base::${info.name}(positional_options);\n}`
        );
    }
    return { decls, defs };
}

function cppMethodInfo(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    runtime: boolean,
    contract: Contract
): CppMethodInfo {
    const result = cppResultType(tag, op);
    const name = cppIdentifier(snake(op.name));
    let body: string;
    if (isValueTag(tag)) {
        body = genericValueBody(tag, op, option, contract);
    } else {
        try {
            body = runtime ? cppRuntimeBody(tag, op) : cppBody(tag, op);
        } catch {
            body = runtime
                ? genericRuntimeBody(tag, op, option)
                : genericOsbClientBody(tag, op, option);
        }
    }
    if (!runtime) {
        body = body
            .replace(/\*library_\b/g, 'configuration()')
            .replace(/\blibrary_\b/g, '&configuration()')
            .replace(/\bimpl_\./g, 'impl().')
            .replace(/\bcurve_\./g, 'curve().');
    }
    const doc = op.description
        ? `${op.description
              .split('\n')
              .map(line => `    /// ${line.trimEnd()}`)
              .join('\n')}\n`
        : `    /// ${oneLine(operationSummary(tag, op, option))}\n`;
    let params = '';
    if (
        runtime &&
        (tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer') &&
        op.body === 'HandleRequest'
    ) {
        params = 'int sprite';
    } else if ((option?.properties.length ?? 0) > 0) {
        params = `const ${option!.name}& options`;
    }
    return { result, name, params, isConst: false, doc, body };
}

function cppRuntimeHooks(tag: string): string {
    switch (tag) {
        case 'Generator':
            return [
                '    /// Creates the public layer client for a layer handle.',
                '    virtual Layer create_layer_client(int handle) = 0;',
                '    /// Creates the public group client for a layer handle.',
                '    virtual Group create_group_client(int handle) = 0;',
                '    /// Creates the public sprite client for a layer/sprite handle pair.',
                '    virtual Sprite create_sprite_client(int layer, int sprite) = 0;',
            ].join('\n');
        case 'Layer':
        case 'Group':
            return [
                '    /// Creates the public sprite client for a layer/sprite handle pair.',
                '    virtual Sprite create_sprite_client(int layer, int sprite) = 0;',
                '    /// Creates the public animation client for a layer/sprite handle pair.',
                '    virtual Animation create_animation_client(int layer, int sprite) = 0;',
                '    /// Creates the public sample client for a layer/sample handle pair.',
                '    virtual Sample create_sample_client(int layer, int sample) = 0;',
                '    /// Creates the public group client for a child group handle.',
                '    virtual Group create_group_client(int handle) = 0;',
            ].join('\n');
        case 'Sample':
            return [
                '    /// Creates the public sample client for a layer/sample handle pair.',
                '    virtual Sample create_sample_client(int layer, int sample) = 0;',
            ].join('\n');
        default:
            return '';
    }
}

const cppGeneratorLookupNames = new Set([
    'getWorld',
    'getGroup',
    'getNode',
    'getNode2d',
    'getNode3d',
    'getScene',
    'getCamera',
    'getCamera2d',
    'getCamera3d',
]);

function isCppGeneratorLookup(tag: string, op: Operation): boolean {
    return tag === 'Generator' && cppGeneratorLookupNames.has(op.name);
}

function cppConstantValue(constant: TagConstant): { type: string; value: string } {
    if (constant.kind === 'vector2') {
        return {
            type: 'sdk::Vector2',
            value: `sdk::Vector2{${constant.value.x}, ${constant.value.y}}`,
        };
    }
    if (constant.kind === 'box2') {
        const min = constant.value.min;
        const max = constant.value.max;
        return {
            type: 'sdk::Box2',
            value: `sdk::Box2{sdk::Vector2{${min.x}, ${min.y}}, sdk::Vector2{${max.x}, ${max.y}}}`,
        };
    }
    return { type: 'double', value: String(constant.value) };
}

function cppConstants(constants: TagConstant[]): string {
    return constants
        .map(constant => {
            const { type, value } = cppConstantValue(constant);
            const description =
                constant.description ?? `The ${constant.name} osu! storyboard convention value.`;
            const storage = type === 'double' ? 'static constexpr' : 'static inline const';
            return `    /// ${oneLine(description)}\n    ${storage} ${type} ${constant.name} = ${value};`;
        })
        .join('\n\n');
}

function emitBaseClass(
    tag: string,
    operations: Operation[],
    contract: Contract,
    runtime: boolean,
    useTypedSources: Set<string>
): string {
    const methods = operations
        .filter(op => !isCppGeneratorLookup(tag, op))
        .map(op => {
            const option = optionFor(contract, op);
            const info = cppMethodInfo(tag, op, option, runtime, contract);
            // Effect scripts override `generate()`: with options, the parameterless form is
            // a separate virtual overload.
            const entry = runtime && tag === 'Generator' && op.name === 'generate';
            const withOptions = !!option && option.properties.length > 0;
            const virtual = entry && !withOptions ? 'virtual ' : '';
            const entryDecl =
                entry && withOptions
                    ? [
                          `    /// Builds the storyboard with the default options (the effect entry point).\n    virtual ${info.result} ${info.name}();`,
                      ]
                    : [];
            const overloads = cppPositionalOverloads(
                tag,
                op,
                option,
                info,
                contract,
                runtime,
                useTypedSources
            );
            return [
                `${info.doc}    ${runtime ? virtual : 'static '}${info.result} ${info.name}(${info.params})${info.isConst ? ' const' : ''};`,
                ...overloads.decls,
                ...entryDecl,
            ].join('\n\n');
        })
        .join('\n\n');
    const hooks = runtime ? cppRuntimeHooks(tag) : '';
    const overloadDecls =
        tag === 'Generator'
            ? `
    /// The underlying low-level runtime for raw requests and transactions.
    sdk::Runtime& native() const { return *sb_; }
    /// Resolve or create a layer by name.
    Layer get_layer(const std::string& name, std::optional<sdk::OsbLayer> osb_layer = std::nullopt);
    /// Resolve a layer by index with an optional osu! layer filter.
    Layer get_layer(int index, std::optional<sdk::OsbLayer> osb_layer = std::nullopt);
    /// Resolve or create a layer by name and create a nested child group beneath it.
    Group create_group(const std::string& name, std::optional<sdk::OsbLayer> osb_layer = std::nullopt);
    /// Resolve a layer by index and create a nested child group beneath it.
    Group create_group(int index, std::optional<sdk::OsbLayer> osb_layer = std::nullopt);
    /// Find a generator world by index.
    World get_world(int index);
    /// Find a generator world by name.
    World get_world(const std::string& name);
    /// Find a storyboard group by index.
    Group get_group(int index);
    /// Find a storyboard group by name.
    Group get_group(const std::string& name);
    /// Find a generator node by index.
    Node3d get_node(int index);
    /// Find a generator node by name.
    Node3d get_node(const std::string& name);
    /// Find a 2D generator node by index.
    Node2d get_node2d(int index);
    /// Find a 2D generator node by name.
    Node2d get_node2d(const std::string& name);
    /// Find a 3D generator node by index.
    Node3d get_node3d(int index);
    /// Find a 3D generator node by name.
    Node3d get_node3d(const std::string& name);
    /// Find a generator scene by index.
    Scene2d get_scene(int index);
    /// Find a generator scene by name.
    Scene2d get_scene(const std::string& name);
    /// Find a generator or scene camera by index.
    Json get_camera(int index);
    /// Find a generator or scene camera by name.
    Json get_camera(const std::string& name);
    /// Find a 2D camera by index.
    Camera2d get_camera2d(int index);
    /// Find a 2D camera by name.
    Camera2d get_camera2d(const std::string& name);
    /// Find a 3D camera by index.
    Camera3d get_camera3d(int index);
    /// Find a 3D camera by name.
    Camera3d get_camera3d(const std::string& name);`
            : '';
    const accessors =
        tag === 'Sprite' || tag === 'Animation'
            ? `    /// The layer handle index.
    int layer() const { return layer_; }
    /// The sprite handle index.
    int sprite() const { return sprite_; }`
            : tag === 'Sample'
              ? `    /// The layer handle index.
    int layer() const { return layer_; }
    /// The sample handle index.
    int sample() const { return sample_; }`
              : tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer'
                ? `    /// The layer or group handle index.
    int handle() const { return handle_; }`
                : '';
    if (isValueTag(tag)) {
        const parent = parentOf(tag);
        const inheritance = parent ? ` : public ${parent}Base` : '';
        const fields = parent ? '' : `\n    Json value_;\n    const Library* library_;`;
        const initializer = parent
            ? ` : ${parent}Base(value, library)`
            : ` : value_(value), library_(library)`;
        const accessor = parent
            ? ''
            : `\n    /// Returns the bound runtime value model.\n    const Json& value() const { return value_; }`;
        return `/// The abstract osb_client \`${tag}\` base client.
class ${tag}Base${inheritance} {
public:
    /// Pure virtual destructor so the abstract base client cannot be instantiated.
    virtual ~${tag}Base() = 0;
    /// Whether this is a concrete superset client.
    virtual bool is_client_superset() const = 0;${accessor}
${methods}

protected:
    /// Creates a base client bound to a runtime value and configuration library.
    ${tag}Base(const Json& value, const Library* library)${initializer} {}${fields}
};
inline ${tag}Base::~${tag}Base() = default;`;
    }
    if (!runtime) {
        const helper = cppStatelessImpl(tag);
        const constants = cppConstants(tagConstants(contract, tag));
        const parent = parentOf(tag);
        const inheritance = parent ? ` : public ${parent}Base` : '';
        return `/// The abstract stateless osb_client \`${tag}\` base client.
class ${tag}Base${inheritance} {
public:
    /// Pure virtual destructor so the stateless base client cannot be instantiated.
    virtual ~${tag}Base() = 0;
${constants ? `\n${constants}\n` : ''}${methods}

protected:
    /// The shared stateless native bridge configuration.
    static const Library& configuration() { return ::osbtk::osb_client::detail::stateless_library(); }${helper.curve ? `\n    /// A stateless curve helper bound to the shared bridge.\n    static sdk::Curve curve() { return sdk::Curve(configuration()); }` : ''}${helper.impl ? `\n    /// A stateless ${helper.impl} helper bound to the shared bridge.\n    static ${helper.impl} impl() { return ${helper.impl}(configuration()); }` : ''}
};
inline ${tag}Base::~${tag}Base() = default;`;
    }
    let constructor: string;
    let fields: string;
    switch (tag) {
        case 'Sprite':
            constructor = `    SpriteBase(const Library& library, std::shared_ptr<RuntimeBridge> bridge, int layer, int sprite)
        : library_(&library), bridge_(std::move(bridge)), sb_(&bridge_->runtime), layer_(layer), sprite_(sprite) {}`;
            fields =
                '    const Library* library_;\n    std::shared_ptr<RuntimeBridge> bridge_;\n    sdk::Runtime* sb_;\n    int layer_;\n    int sprite_;';
            break;
        case 'Animation':
            constructor = `    AnimationBase(const Library& library, std::shared_ptr<RuntimeBridge> bridge, int layer, int sprite)
        : SpriteBase(library, std::move(bridge), layer, sprite) {}`;
            fields = '';
            break;
        case 'EffectLayer':
            constructor = `    EffectLayerBase(const Library& library, std::shared_ptr<RuntimeBridge> bridge, int handle)
        : LayerBase(library, std::move(bridge), handle) {}`;
            fields = '';
            break;
        case 'Sample':
            constructor = `    SampleBase(const Library& library, std::shared_ptr<RuntimeBridge> bridge, int layer, int sample)
        : library_(&library), bridge_(std::move(bridge)), sb_(&bridge_->runtime), layer_(layer), sample_(sample) {}`;
            fields =
                '    const Library* library_;\n    std::shared_ptr<RuntimeBridge> bridge_;\n    sdk::Runtime* sb_;\n    int layer_;\n    int sample_;';
            break;
        case 'Generator':
            constructor = `    GeneratorBase(const Library& library, std::shared_ptr<RuntimeBridge> bridge)
        : library_(&library), bridge_(std::move(bridge)), sb_(&bridge_->runtime) {}`;
            fields =
                '    const Library* library_;\n    std::shared_ptr<RuntimeBridge> bridge_;\n    sdk::Runtime* sb_;';
            break;
        case 'Audio':
            constructor = `    AudioBase(const Library& library, std::shared_ptr<RuntimeBridge> bridge)
        : library_(&library), bridge_(std::move(bridge)), sb_(&bridge_->runtime) {}`;
            fields =
                '    const Library* library_;\n    std::shared_ptr<RuntimeBridge> bridge_;\n    sdk::Runtime* sb_;';
            break;
        default:
            constructor = `    ${tag}Base(const Library& library, std::shared_ptr<RuntimeBridge> bridge, int handle)
        : library_(&library), bridge_(std::move(bridge)), sb_(&bridge_->runtime), handle_(handle) {}`;
            fields =
                '    const Library* library_;\n    std::shared_ptr<RuntimeBridge> bridge_;\n    sdk::Runtime* sb_;\n    int handle_;';
            break;
    }
    const inheritance =
        tag === 'Animation'
            ? ' : public SpriteBase'
            : tag === 'EffectLayer'
              ? ' : public LayerBase'
              : '';
    return `/// The abstract osb_client \`${tag}\` base client.
class ${tag}Base${inheritance} {
public:
    /// Destroys the base client.
    virtual ~${tag}Base() = default;
    /// Whether this is a concrete superset client.
    virtual bool is_client_superset() const = 0;
    /// Releases this client's native runtime bridge when owned.
    virtual void dispose() {
        bridge_.reset();
        sb_ = nullptr;
    }${accessors ? `\n${accessors}\n` : ''}
${hooks ? `\n${hooks}\n` : ''}
${methods}${overloadDecls}${tag === 'Sprite' || tag === 'Group' ? `\n\n${cppCommandExtras(tag)}` : ''}

protected:
${constructor}
${fields}
};`;
}

/**
 * Typed command helpers on the runtime \`SpriteBase\` (and, by inheritance,
 * \`AnimationBase\`) and \`GroupBase\` clients, matching the other SDKs'
 * \`fade\`/\`move\`/... helpers over the generic \`command\` op.
 */
function cppCommandExtras(tag: 'Sprite' | 'Group'): string {
    const options = tag === 'Sprite' ? 'CommandOptions' : 'GroupCommandOptions';
    const noun = tag === 'Sprite' ? 'sprite' : 'group';
    const valued = (name: string, kind: string, type: string, doc: string) =>
        `    /// ${doc}
    void ${name}(sdk::EasingValue easing, double start_time, double end_time, ${type} start, ${type} end) {
        push_command(sdk::CommandRequestKind::${kind}, std::move(easing), start_time, end_time, sdk::CommandValue(start), sdk::CommandValue(end), std::nullopt);
    }`;
    const flag = (name: string, parameter: string, doc: string) =>
        `    /// ${doc}
    void ${name}(double start_time, double end_time) {
        parameter(sdk::OsbEasing::None, start_time, end_time, sdk::ParameterType::${parameter});
    }`;
    return [
        valued('move', 'Move', 'sdk::Vector2', `Adds a move command to the ${noun}.`),
        valued('move_x', 'MoveX', 'double', `Adds a horizontal move command to the ${noun}.`),
        valued('move_y', 'MoveY', 'double', `Adds a vertical move command to the ${noun}.`),
        valued('scale', 'Scale', 'double', `Adds a uniform scale command to the ${noun}.`),
        valued(
            'scale_vec',
            'ScaleVec',
            'sdk::Vector2',
            `Adds a per-axis scale command to the ${noun}.`
        ),
        valued('rotate', 'Rotate', 'double', `Adds a rotation command (radians) to the ${noun}.`),
        valued('fade', 'Fade', 'double', `Adds a fade (opacity) command to the ${noun}.`),
        valued('color', 'Color', 'sdk::Color4', `Adds an RGB color command to the ${noun}.`),
        valued(
            'color_hsb',
            'ColorHsb',
            'sdk::Color4',
            `Adds a hue/saturation/brightness color command to the ${noun}.`
        ),
        valued(
            'anchor',
            'Anchor',
            'sdk::Vector2',
            `Adds an origin-offset (anchor) command to the ${noun}.`
        ),
        `    /// Adds a \`parameter\` command (additive blending or a flip) to the ${noun}.
    void parameter(sdk::EasingValue easing, double start_time, double end_time, sdk::ParameterType parameter) {
        const char* name = parameter == sdk::ParameterType::FlipHorizontal ? "FlipHorizontal"
            : parameter == sdk::ParameterType::FlipVertical ? "FlipVertical" : "Additive";
        push_command(sdk::CommandRequestKind::Parameter, std::move(easing), start_time, end_time, sdk::CommandValue(1.0), sdk::CommandValue(1.0), std::string(name));
    }`,
        flag(
            'additive',
            'Additive',
            `Makes the ${noun} additive between \`start_time\` and \`end_time\`.`
        ),
        flag(
            'flip_h',
            'FlipHorizontal',
            `Flips the ${noun} horizontally between \`start_time\` and \`end_time\`.`
        ),
        flag(
            'flip_v',
            'FlipVertical',
            `Flips the ${noun} vertically between \`start_time\` and \`end_time\`.`
        ),
        `private:
    void push_command(sdk::CommandRequestKind kind, sdk::EasingValue easing, double start_time, double end_time,
                      sdk::CommandValue start, sdk::CommandValue end, std::optional<std::string> parameter) {
        ${options} options;
        options.kind = kind;
        options.easing = std::move(easing);
        options.start_time = start_time;
        options.end_time = end_time;
        options.start = std::move(start);
        options.end = std::move(end);
        options.parameter = std::move(parameter);
        command(options);
    }`,
    ].join('\n\n');
}

/**
 * Core math classes whose names match the `osb_client` math model structs
 * (`Matrix4`, `Quaternion`, ...). Their bridge clients live in the nested
 * `osb_client::core` namespace so both stay addressable.
 */
const cppNamespacedCoreTags = new Set([
    'Vector2',
    'Vector3',
    'Vector4',
    'Matrix4',
    'Quaternion',
    'Box2',
]);

function emitPublicClass(tag: string, runtime: boolean): string {
    if (!runtime && cppNamespacedCoreTags.has(tag)) {
        return `/// Bridge operations of the \`${tag}\` math class (the \`${tag}\` model keeps its local helpers).
namespace core {
${emitPublicClass(`__${tag}`, false).replaceAll(`__${tag}`, tag)}
}  // namespace core`;
    }
    if (!runtime) {
        return `/// The abstract stateless osb_client \`${tag}\` client. Call its static methods directly; it cannot be initialized explicitly.
class ${tag} : public detail::${tag}Base {
public:
    /// Pure virtual destructor so the stateless client cannot be instantiated.
    virtual ~${tag}() = 0;
protected:
    /// The shared stateless native bridge configuration.
    static const Library& configuration() { return ::osbtk::osb_client::detail::stateless_library(); }
};
inline ${tag}::~${tag}() = default;`;
    }
    if (isValueTag(tag)) {
        const model = cppModelName(valueModelName(tag));
        return `/// The osb_client \`${tag}\` runtime value client. Initialize it directly or obtain it from the \`Generator\` factories.
class ${tag} : public detail::${tag}Base {
public:
    /// Creates a new \`${tag}\` client with an empty value model.
    explicit ${tag}(const ${model}& value = {})
        : detail::${tag}Base(sdk::detail::parse_json(json(value)), &detail::stateless_library()) {}
    /// Creates a new \`${tag}\` client bound to a value model and configuration library.
    ${tag}(const ${model}& value, const Library& library)
        : detail::${tag}Base(sdk::detail::parse_json(json(value)), &library) {}
    /// Creates a new \`${tag}\` client from a wire value and configuration library.
    ${tag}(const Json& value, const Library& library)
        : detail::${tag}Base(value, &library) {}
    /// Creates a new \`${tag}\` client using the given configuration library.
    explicit ${tag}(const Library& library)
        : detail::${tag}Base(sdk::detail::parse_json("{}"), &library) {}
    /// Whether this is a concrete superset client.
    bool is_client_superset() const override { return true; }
};`;
    }
    let ctor: string;
    switch (tag) {
        case 'Generator':
            ctor = `    /// Creates a generator client bound to a live native runtime. Remember to dispose it after use when initialized explicitly.
    explicit Generator(const Library& library, const GeneratorOptions& options = {})
        : detail::GeneratorBase(
              library,
              std::make_shared<detail::RuntimeBridge>(
                  options.configuration != nullptr ? *options.configuration : library,
                  options.filesystem ? sdk::to_string(*options.filesystem) : "native",
                  options.width.value_or(640.0),
                  options.height.value_or(480.0))) {}
    /// Creates a generator client using options carrying its configuration library.
    explicit Generator(const GeneratorOptions& options)
        : detail::GeneratorBase(
              detail::require_library(options.configuration),
              std::make_shared<detail::RuntimeBridge>(
                  detail::require_library(options.configuration),
                  options.filesystem ? sdk::to_string(*options.filesystem) : "native",
                  options.width.value_or(640.0),
                  options.height.value_or(480.0))) {}`;
            break;
        case 'Audio':
            ctor = `    /// Creates an audio client sharing a generator runtime bridge.
    Audio(const Library& library, std::shared_ptr<detail::RuntimeBridge> bridge)
        : detail::AudioBase(library, std::move(bridge)) {}`;
            break;
        case 'Sprite':
        case 'Animation':
            ctor = `    /// Creates a ${tag.toLowerCase()} client bound to a live native runtime.
    explicit ${tag}(const Library& library, int layer, int sprite, double width = 640.0, double height = 480.0)
        : detail::${tag}Base(library, std::make_shared<detail::RuntimeBridge>(library, width, height), layer, sprite) {}
    /// Creates a ${tag.toLowerCase()} client sharing a live runtime bridge.
    ${tag}(const Library& library, std::shared_ptr<detail::RuntimeBridge> bridge, int layer, int sprite)
        : detail::${tag}Base(library, std::move(bridge), layer, sprite) {}`;
            break;
        case 'Sample':
            ctor = `    /// Creates a sample client bound to a live native runtime.
    explicit Sample(const Library& library, int layer, int sample, double width = 640.0, double height = 480.0)
        : detail::SampleBase(library, std::make_shared<detail::RuntimeBridge>(library, width, height), layer, sample) {}
    /// Creates a sample client sharing a live runtime bridge.
    Sample(const Library& library, std::shared_ptr<detail::RuntimeBridge> bridge, int layer, int sample)
        : detail::SampleBase(library, std::move(bridge), layer, sample) {}`;
            break;
        default:
            ctor = `    /// Creates a ${tag.toLowerCase()} client bound to a live native runtime.
    explicit ${tag}(const Library& library, int handle, double width = 640.0, double height = 480.0)
        : detail::${tag}Base(library, std::make_shared<detail::RuntimeBridge>(library, width, height), handle) {}
    /// Creates a ${tag.toLowerCase()} client sharing a live runtime bridge.
    ${tag}(const Library& library, std::shared_ptr<detail::RuntimeBridge> bridge, int handle)
        : detail::${tag}Base(library, std::move(bridge), handle) {}`;
            break;
    }
    let hooks = '';
    switch (tag) {
        case 'Generator':
            hooks = `    /// Creates the public layer client for a layer handle.
    Layer create_layer_client(int handle) override { return Layer(*library_, bridge_, handle); }
    /// Creates the public group client for a layer handle.
    Group create_group_client(int handle) override { return Group(*library_, bridge_, handle); }
    /// Creates the public sprite client for a layer/sprite handle pair.
    Sprite create_sprite_client(int layer, int sprite) override { return Sprite(*library_, bridge_, layer, sprite); }`;
            break;
        case 'Layer':
        case 'Group':
        case 'EffectLayer':
            hooks = `    /// Creates the public sprite client for a layer/sprite handle pair.
    Sprite create_sprite_client(int layer, int sprite) override { return Sprite(*library_, bridge_, layer, sprite); }
    /// Creates the public animation client for a layer/sprite handle pair.
    Animation create_animation_client(int layer, int sprite) override { return Animation(*library_, bridge_, layer, sprite); }
    /// Creates the public sample client for a layer/sample handle pair.
    Sample create_sample_client(int layer, int sample) override { return Sample(*library_, bridge_, layer, sample); }
    /// Creates the public group client for a child group handle.
    Group create_group_client(int handle) override { return Group(*library_, bridge_, handle); }`;
            break;
        case 'Sample':
            hooks = `    /// Creates the public sample client for a layer/sample handle pair.
    Sample create_sample_client(int layer, int sample) override { return Sample(*library_, bridge_, layer, sample); }`;
            break;
    }
    const friendClasses = [
        'Generator',
        'EffectGenerator',
        'Layer',
        'EffectLayer',
        'Group',
        'Sample',
        'Animation',
        'Sprite',
        'Audio',
        'detail::GeneratorBase',
        'detail::LayerBase',
        'detail::EffectLayerBase',
        'detail::GroupBase',
        'detail::SampleBase',
        'detail::SpriteBase',
        'detail::AnimationBase',
        'detail::AudioBase',
    ].filter(name => name !== tag);
    const friends =
        tag === 'Generator'
            ? ''
            : `
private:
${friendClasses.map(name => `    friend class ${name};`).join('\n')}
${ctor}
`;
    const classDoc =
        tag === 'Generator'
            ? `The osb_client \`Generator\` client. This is the only runtime client initialized explicitly. Remember to dispose it after use to release its native runtime.`
            : `The osb_client \`${tag}\` client. Obtain an instance from the \`Generator\` or another runtime factory; it cannot be initialized explicitly.`;
    return `/// ${classDoc}
class ${tag} : public detail::${tag}Base {
public:
${tag === 'Generator' ? `${ctor}\n` : ''}    /// Whether this is a concrete superset client.
    bool is_client_superset() const override { return true; }
${hooks ? `\n${hooks}` : ''}${friends}\n};`;
}

function emitBaseDefinitions(
    tag: string,
    operations: Operation[],
    contract: Contract,
    runtime: boolean,
    useTypedSources: Set<string>
): string {
    const definitions: string[] = [];
    for (const op of operations.filter(op => !isCppGeneratorLookup(tag, op))) {
        const option = optionFor(contract, op);
        const info = cppMethodInfo(tag, op, option, runtime, contract);
        definitions.push(
            `inline ${info.result} ${tag}Base::${info.name}(${info.params})${info.isConst ? ' const' : ''} {\n${indent(info.body, 4)}\n}`
        );
        const overloads = cppPositionalOverloads(
            tag,
            op,
            option,
            info,
            contract,
            runtime,
            useTypedSources
        );
        definitions.push(...overloads.defs);
        if (
            runtime &&
            tag === 'Generator' &&
            op.name === 'generate' &&
            option &&
            option.properties.length > 0
        ) {
            definitions.push(
                `inline ${info.result} ${tag}Base::${info.name}() {\n    return ${info.name}(${option.name}{});\n}`
            );
        }
    }
    const methods = definitions.join('\n\n');
    if (tag !== 'Generator') return methods;
    const lookupOps = [
        { name: 'getWorld', result: 'World' },
        { name: 'getNode', result: 'Node3d' },
        { name: 'getNode2d', result: 'Node2d' },
        { name: 'getNode3d', result: 'Node3d' },
        { name: 'getScene', result: 'Scene2d', unwrapScene: true },
        { name: 'getCamera', result: 'Json' },
        { name: 'getCamera2d', result: 'Camera2d' },
        { name: 'getCamera3d', result: 'Camera3d' },
    ]
        .map(({ name, result, unwrapScene }) => {
            const snakeName = name.replace(/([a-z0-9])([A-Z])/g, '$1_$2').toLowerCase();
            const wrap = (responseName: string) => {
                if (result === 'Json') return `return ${responseName};`;
                if (unwrapScene) {
                    return `if (const Json* nested = ${responseName}.find("scene2d")) ${responseName} = *nested;\n    return ${result}(${responseName}, *library_);`;
                }
                return `return ${result}(${responseName}, *library_);`;
            };
            return `inline ${result} GeneratorBase::${snakeName}(int index) {
    std::string body = "{\\"index\\":" + std::to_string(index) + "}";
    Json response = sb_->exec("Generator.${name}", body);
    ${wrap('response')}
}

inline ${result} GeneratorBase::${snakeName}(const std::string& name) {
    std::string body = "{\\"name\\":" + sdk::detail::quote(name) + "}";
    Json response = sb_->exec("Generator.${name}", body);
    ${wrap('response')}
}`;
        })
        .join('\n\n');
    const overloads = `inline Layer GeneratorBase::get_layer(const std::string& name, std::optional<sdk::OsbLayer> osb_layer) {
    LayerHandleOptions options;
    options.name = name;
    options.osb_layer = osb_layer;
    return get_layer(options);
}

inline Layer GeneratorBase::get_layer(int index, std::optional<sdk::OsbLayer> osb_layer) {
    LayerHandleOptions options;
    options.index = index;
    options.osb_layer = osb_layer;
    return get_layer(options);
}

inline Group GeneratorBase::create_group(const std::string& name, std::optional<sdk::OsbLayer> osb_layer) {
    LayerHandleOptions options;
    options.name = name;
    options.osb_layer = osb_layer;
    return create_group(options);
}

inline Group GeneratorBase::create_group(int index, std::optional<sdk::OsbLayer> osb_layer) {
    LayerHandleOptions options;
    options.index = index;
    options.osb_layer = osb_layer;
    return create_group(options);
}

inline Group GeneratorBase::get_group(int index) {
    std::string body = "{\\"index\\":" + std::to_string(index) + "}";
    sdk::Json handle = sb_->exec("Generator.getGroup", body);
    return create_group_client(static_cast<int>(handle.at("layer").number()));
}

inline Group GeneratorBase::get_group(const std::string& name) {
    std::string body = "{\\"name\\":" + sdk::detail::quote(name) + "}";
    sdk::Json handle = sb_->exec("Generator.getGroup", body);
    return create_group_client(static_cast<int>(handle.at("layer").number()));
}

${lookupOps}
`;
    return `${methods}\n\n${overloads}`;
}

function cppWriteGenerated(relativePath: string, includes: string[], body: string): void {
    const directory = join(root, 'packages', 'cpp', 'osbtk', 'osb_client');
    const file = join(directory, relativePath);
    mkdirSync(dirname(file), { recursive: true });
    const includeBlock = includes.length
        ? `\n${includes.map(line => `#include ${line}`).join('\n')}\n`
        : '';
    const text = `// <auto-generated/>
// Generated from the OpenAPI contract by scripts/generate-openapi/osb_client/cpp.ts; do not edit.
#pragma once
${includeBlock}
${body}`;
    writeFileSync(file, text.replace(/\r\n/g, '\n'), 'utf8');
}

function cppWriteClient(relativePath: string, includes: string[], body: string): void {
    cppWriteGenerated(
        relativePath,
        includes,
        `namespace osbtk::osb_client {\n\n${body}\n\n} // namespace osbtk::osb_client\n`
    );
}

function cppWriteDetail(relativePath: string, includes: string[], body: string): void {
    cppWriteGenerated(
        relativePath,
        includes,
        `namespace osbtk::osb_client::detail {\n\n${body}\n\n} // namespace osbtk::osb_client::detail\n`
    );
}

function cppUmbrella(relativePath: string, comment: string, includes: string[]): void {
    const file = join(root, 'packages', 'cpp', relativePath);
    mkdirSync(dirname(file), { recursive: true });
    const text = `// <auto-generated/>
// Generated from the OpenAPI contract by scripts/generate-openapi/osb_client/cpp.ts; do not edit.
#pragma once

${comment}

${includes.map(line => `#include ${line}`).join('\n')}
`;
    writeFileSync(file, text.replace(/\r\n/g, '\n'), 'utf8');
}

const cppDetailHelpers = `inline std::string encode_number(double value) {
    if (std::isfinite(value) && std::trunc(value) == value &&
        value >= -9007199254740992.0 && value <= 9007199254740992.0) {
        return std::to_string(static_cast<long long>(value));
    }
    return sdk::detail::number(value);
}

inline std::string encode_json(const Json& value) {
    if (std::holds_alternative<std::nullptr_t>(value.value)) return "null";
    if (std::holds_alternative<bool>(value.value)) {
        return std::get<bool>(value.value) ? "true" : "false";
    }
    if (std::holds_alternative<double>(value.value)) {
        return encode_number(std::get<double>(value.value));
    }
    if (std::holds_alternative<std::string>(value.value)) {
        return sdk::detail::quote(std::get<std::string>(value.value));
    }
    if (std::holds_alternative<Json::Array>(value.value)) {
        std::string out = "[";
        const auto& items = std::get<Json::Array>(value.value);
        for (std::size_t index = 0; index < items.size(); ++index) {
            if (index != 0) out += ",";
            out += encode_json(items[index]);
        }
        return out + "]";
    }
    std::string out = "{";
    const auto& entries = std::get<Json::Object>(value.value);
    for (std::size_t index = 0; index < entries.size(); ++index) {
        if (index != 0) out += ",";
        out += sdk::detail::quote(entries[index].first) + ":" + encode_json(entries[index].second);
    }
    return out + "}";
}

inline std::string vec(sdk::Vector2 value) {
    return "{\\"x\\":" + sdk::detail::number(value.x) + ",\\"y\\":" + sdk::detail::number(value.y) + "}";
}

template <typename T, typename Encode>
inline std::string array_json(const std::vector<T>& values, Encode encode) {
    std::string out = "[";
    for (std::size_t index = 0; index < values.size(); ++index) {
        if (index != 0) out += ",";
        out += encode(values[index]);
    }
    return out + "]";
}

inline bool raw_io_op(const std::string& op) {
    static const std::vector<std::string> ops = {
        "IO.read", "IO.readSync", "IO.readBuffer", "IO.readBufferSync",
        "IO.readBlob", "IO.readBlobSync", "IO.write", "IO.writeSync",
        "IO.writeBuffer", "IO.writeBufferSync", "IO.writeBlob", "IO.writeBlobSync",
        "IO.append", "IO.appendSync", "IO.appendBuffer", "IO.appendBufferSync",
        "IO.appendBlob", "IO.appendBlobSync", "IO.readStreamChunk",
        "IO.readStreamChunkSync", "IO.writeStreamChunk", "IO.writeStreamChunkSync",
        "IO.closeWriteStream", "IO.closeWriteStreamSync",
    };
    return std::find(ops.begin(), ops.end(), op) != ops.end();
}

inline void append_raw_bytes(std::vector<std::uint8_t>& out, const Json& value) {
    if (!value.is_array()) return;
    for (const Json& item : value.array()) {
        out.push_back(static_cast<std::uint8_t>(static_cast<int>(item.number())));
    }
}

inline Json call(const Library& library, const std::string& op, const std::string& body) {
    std::string fields = body;
    if (fields.size() >= 2 && fields.front() == '{' && fields.back() == '}') {
        fields = fields.substr(1, fields.size() - 2);
    }
    std::string request = "{\\"op\\":" + sdk::detail::quote(op);
    if (!fields.empty()) request += "," + fields;
    request += "}";
    if (raw_io_op(op)) {
        Json parsed = sdk::detail::parse_json(request);
        std::vector<std::uint8_t> input;
        Json::Object meta;
        for (const auto& entry : parsed.object()) {
            if (entry.first == "content") {
                append_raw_bytes(input, entry.second);
                continue;
            }
            if (entry.first == "buffer" && entry.second.is_object()) {
                if (const Json* content = entry.second.find("content"); content != nullptr) {
                    append_raw_bytes(input, *content);
                }
                continue;
            }
            if (entry.first == "blob" && entry.second.is_object()) {
                if (const Json* content = entry.second.find("content"); content != nullptr) {
                    append_raw_bytes(input, *content);
                }
                if (parsed.find("mimeType") == nullptr) {
                    if (const Json* mime = entry.second.find("mimeType"); mime != nullptr) {
                        meta.emplace_back("mimeType", *mime);
                    }
                }
                continue;
            }
            meta.push_back(entry);
        }
        osbtk::BlobResult result =
            library.exec_blob(encode_json(Json{meta}), input);
        Json response = sdk::detail::parse_json(result.meta);
        if (const Json* error = response.find("error"); error != nullptr) {
            throw std::runtime_error("osbtk: " + error->string());
        }
        if (op.find("read") != std::string::npos
            || op.find("write") != std::string::npos
            || op.rfind("IO.closeWriteStream", 0) == 0) {
            Json::Object augmented;
            for (const auto& entry : response.object()) {
                if (entry.first != "content") augmented.push_back(entry);
            }
            Json::Array content;
            content.reserve(result.bytes.size());
            for (std::uint8_t byte : result.bytes) {
                content.push_back(Json{static_cast<double>(byte)});
            }
            augmented.emplace_back("content", Json{std::move(content)});
            return Json{std::move(augmented)};
        }
        return response;
    }
    Json json = sdk::detail::parse_json(library.exec(request));
    if (const Json* error = json.find("error"); error != nullptr) {
        throw std::runtime_error("osbtk: " + error->string());
    }
    return json;
}

inline Json call_library(const Library* library, const std::string& op, const std::string& body) {
    if (library == nullptr) {
        throw std::runtime_error("osbtk: this operation needs a stateless library");
    }
    return call(*library, op, body);
}

inline Json call_runtime(sdk::Runtime* sb, const std::string& op, const std::string& body) {
    if (sb == nullptr) {
        throw std::runtime_error("osbtk: this operation needs a runtime");
    }
    return sb->exec(op, body);
}

inline std::string merge_json(const std::string& base, const std::string& extra) {
    if (extra.empty() || extra == "{}") return base;
    if (base.empty() || base == "{}") return extra;
    return base.substr(0, base.size() - 1) + "," + extra.substr(1);
}

inline std::string curve_spec(const sdk::CurveSpec& curve) {
    std::string body = "{\\"kind\\":" + sdk::detail::quote(sdk::to_string(curve.kind)) + ",\\"points\\":[";
    for (std::size_t index = 0; index < curve.points.size(); ++index) {
        if (index != 0) body += ",";
        body += vec(curve.points[index]);
    }
    body += "]";
    if (!curve.weights.empty()) {
        body += ",\\"weights\\":[";
        for (std::size_t index = 0; index < curve.weights.size(); ++index) {
            if (index != 0) body += ",";
            body += sdk::detail::number(curve.weights[index]);
        }
        body += "]";
    }
    if (curve.degree >= 0) body += ",\\"degree\\":" + std::to_string(curve.degree);
    body += "}";
    return body;
}

inline std::string box2(const sdk::Box2& value) {
    return "{\\"min\\":" + vec(value.min) + ",\\"max\\":" + vec(value.max) + "}";
}

inline sdk::Box2 parse_box2(const Json& value) {
    return sdk::Box2{sdk::parse_vec2(value.at("min")), sdk::parse_vec2(value.at("max"))};
}

inline sdk::PointList parse_points(const Json& value) {
    sdk::PointList list;
    if (const Json* points = value.find("points"); points != nullptr && points->is_array()) {
        for (const Json& point : points->array()) list.points.push_back(sdk::parse_vec2(point));
    }
    return list;
}

/// Resolves a required configuration library pointer.
inline const Library& require_library(const Library* library) {
    if (library == nullptr) {
        throw std::runtime_error("osbtk: GeneratorOptions requires a configuration library");
    }
    return *library;
}

/// Owns one native storyboard runtime shared by generated runtime clients.
struct RuntimeBridge {
    /// The owned low-level runtime.
    sdk::Runtime runtime;
    /// Creates a runtime with the given resolution.
    RuntimeBridge(const Library& library, double width, double height) : runtime(library, width, height) {}
    /// Creates a runtime with the given resolution and filesystem context.
    RuntimeBridge(const Library& library, const std::string& filesystem, double width, double height)
        : runtime(library, width, height) {
        ::osbtk::filesystem_context() = filesystem.empty() ? "native" : filesystem;
    }
};

inline const Library*& stateless_library_slot() {
    static const Library* value = nullptr;
    return value;
}

inline void set_stateless_library(const Library& library) {
    stateless_library_slot() = &library;
}

inline const Library& stateless_library() {
    if (stateless_library_slot() == nullptr) {
        throw std::runtime_error("osbtk: stateless native bridge is not configured; construct an osb_client::Client first");
    }
    return *stateless_library_slot();
}`;

const cppCreateStoryboardGuard = `/// Owns a generator runtime for one callback scope.
struct StoryboardRuntimeGuard {
    /// The generator to manage.
    Generator* runtime;
    /// Whether to delete the generator on scope exit.
    bool dispose;
    /// Deletes the generator when dispose is true.
    ~StoryboardRuntimeGuard() {
        if (dispose) {
            delete runtime;
        }
    }
};`;

const cppCreateStoryboard = `/// Creates a runtime with \`options\`, runs \`callback\` with it and destroys the
/// runtime afterwards unless \`options.dispose\` is false, including when
/// \`callback\` throws. Returns the callback's result.
template <typename Callback>
auto create_storyboard(const Library& library, const StoryboardOptions& options, Callback&& callback)
    -> decltype(callback(std::declval<Generator&>())) {
    detail::set_stateless_library(library);
    GeneratorOptions generator_options;
    generator_options.width = options.width;
    generator_options.height = options.height;
    generator_options.filesystem = options.filesystem;
    detail::StoryboardRuntimeGuard guard{
        new Generator(library, generator_options),
        options.dispose,
    };
    return callback(*guard.runtime);
}

/// Creates a runtime of \`width\` by \`height\` pixels, runs \`callback\` with it and
/// destroys the runtime afterwards, including when \`callback\` throws.
template <typename Callback>
auto create_storyboard(const Library& library, double width, double height, Callback&& callback)
    -> decltype(callback(std::declval<Generator&>())) {
    StoryboardOptions options;
    options.width = width;
    options.height = height;
    return create_storyboard(library, options, std::forward<Callback>(callback));
}

/// Creates a runtime of \`width\` pixels and the default height, runs \`callback\`
/// with it and destroys the runtime afterwards, including when \`callback\` throws.
template <typename Callback>
auto create_storyboard(const Library& library, double width, Callback&& callback)
    -> decltype(callback(std::declval<Generator&>())) {
    return create_storyboard(library, width, 480.0, std::forward<Callback>(callback));
}

/// Creates a runtime, runs \`callback\` with it and destroys the runtime
/// afterwards, including when \`callback\` throws. Returns the callback's result.
template <typename Callback>
auto create_storyboard(const Library& library, Callback&& callback)
    -> decltype(callback(std::declval<Generator&>())) {
    return create_storyboard(library, StoryboardOptions{}, std::forward<Callback>(callback));
}`;

/** Writes the generated osb_client C++ clients and `<X>Options` types. */
export function emitCppOsbClient(): void {
    const contract = readContract();
    const options = new Map<string, OptionModel>();
    for (const tag of [...cppOsbClientTags, ...cppRuntimeTags]) {
        for (const op of contract.operations.get(tag) ?? []) {
            const option = optionFor(contract, op);
            if (option && option.properties.length > 0) options.set(option.name, option);
        }
    }

    const legacySources = new Set<string>();
    const genericLegacySources = new Set<string>();
    for (const [tag, operations] of contract.operations) {
        const runtimeTag = (cppRuntimeTags as readonly string[]).includes(tag);
        for (const op of operations) {
            let legacy = true;
            try {
                if (runtimeTag) cppRuntimeBody(tag, op);
                else cppBody(tag, op);
            } catch {
                legacy = false;
            }
            const option = optionFor(contract, op);
            if (!option) continue;
            if (legacy) legacySources.add(option.source);
            else if (option.properties.length > 0) genericLegacySources.add(option.source);
        }
    }

    const useTypedSources = new Set(typedSources);
    for (const option of options.values()) {
        if (!legacySources.has(option.source)) useTypedSources.add(option.source);
    }

    const optionList = [...options.values()].sort((a, b) => a.name.localeCompare(b.name));
    const typedOptions = optionList.filter(option => useTypedSources.has(option.source));
    const legacySerializerOptions = optionList.filter(
        option => !useTypedSources.has(option.source) && genericLegacySources.has(option.source)
    );
    const modelNames = collectModels(contract, typedOptions);
    const modelFields = new Map(modelNames.map(name => [name, schemaFields(name, contract)]));
    const readOnlyModelFields = new Map(
        modelNames.map(name => [
            name,
            new Set(
                Object.entries<any>(contract.schemas[name]?.properties ?? {})
                    .filter(([, property]) => property.readOnly)
                    .map(([key]) => snake(key))
            ),
        ])
    );

    const vectorItems = new Map<string, TypedType>();
    const collectVectorItem = (value: TypedType): void => {
        if (value.kind !== 'vector' || !value.item) return;
        collectVectorItem(value.item);
        vectorItems.set(value.item.base, value.item);
    };
    for (const fields of [
        ...modelFields.values(),
        ...typedOptions.map(option => typedFields(option, contract)),
    ]) {
        for (const field of fields) {
            if (field.value.kind === 'vector') collectVectorItem(field.value);
        }
    }

    const osbClientRoot = join(root, 'packages', 'cpp', 'osbtk', 'osb_client');
    rmSync(osbClientRoot, { recursive: true, force: true });
    mkdirSync(osbClientRoot, { recursive: true });

    const optionCategory = new Map<string, string>();
    for (const [tag, operations] of contract.operations) {
        const category = tagCategory(tag);
        for (const op of operations) {
            const option = optionFor(contract, op);
            if (option && options.has(option.name) && !optionCategory.has(option.name)) {
                optionCategory.set(option.name, category);
            }
        }
    }
    for (const option of optionList) {
        if (!optionCategory.has(option.name)) {
            optionCategory.set(option.name, modelCategory(option.name));
        }
    }
    // --- detail/helpers.hpp --------------------------------------------------
    cppWriteClient(
        'detail/helpers.hpp',
        [
            '<algorithm>',
            '<cmath>',
            '<cstdint>',
            '<memory>',
            '<optional>',
            '<stdexcept>',
            '<string>',
            '<type_traits>',
            '<utility>',
            '<vector>',
            '"osbtk_sdk.hpp"',
        ],
        `using Json = sdk::Json;
using Library = osbtk::Library;

namespace detail {

${cppDetailHelpers}

} // namespace detail`
    );

    // --- models.hpp ----------------------------------------------------------
    const childUnionModelText = [...cppChildUnions.entries()]
        .map(([name, info]) => {
            return `/// A ${name} value: a storyboard sprite, a storyboard layer/group or a scene node.
struct ${name} {
    /// A generic storyboard sprite.
    std::optional<StoryboardSprite> storyboard_sprite;
    /// A storyboard layer or sprite group.
    std::optional<StoryboardLayer> storyboard_layer;
    /// An existing scene node.
    std::optional<${info.nodeModel}> ${snake(info.node)};
    /// Creates an empty child union.
    ${name}() = default;
    /// Creates a child union holding a generic storyboard sprite.
    ${name}(const StoryboardSprite& value) : storyboard_sprite(value) {}
    /// Creates a child union holding a storyboard layer or sprite group.
    ${name}(const StoryboardLayer& value) : storyboard_layer(value) {}
    /// Creates a child union holding an existing scene node.
    ${name}(const ${info.nodeModel}& value) : ${snake(info.node)}(value) {}
};`;
        })
        .join('\n\n');
    const quaternionMatrix =
        modelNames.includes('Quaternion') && modelNames.includes('Matrix4')
            ? `inline Matrix4 Quaternion::to_matrix() const {
    const Quaternion q = normalized();
    const double xx = q.x * q.x, yy = q.y * q.y, zz = q.z * q.z;
    const double xy = q.x * q.y, xz = q.x * q.z, yz = q.y * q.z;
    const double wx = q.w * q.x, wy = q.w * q.y, wz = q.w * q.z;
    return Matrix4{std::vector<double>{
        1.0 - 2.0 * (yy + zz), 2.0 * (xy + wz), 2.0 * (xz - wy), 0.0,
        2.0 * (xy - wz), 1.0 - 2.0 * (xx + zz), 2.0 * (yz + wx), 0.0,
        2.0 * (xz + wy), 2.0 * (yz - wx), 1.0 - 2.0 * (xx + yy), 0.0,
        0.0, 0.0, 0.0, 1.0,
    }};
}`
            : '';
    const modelText = [
        modelNames.map(name => emitModelStruct(name, contract)).join('\n\n'),
        childUnionModelText,
        quaternionMatrix,
    ]
        .filter(Boolean)
        .join('\n\n');
    cppWriteClient(
        'models.hpp',
        [
            '<cmath>',
            '<initializer_list>',
            '<optional>',
            '<string>',
            '<utility>',
            '<vector>',
            '"osbtk_sdk.hpp"',
        ],
        modelText
    );

    // --- options/<category>.hpp ---------------------------------------------
    const optionsByCategory = new Map<string, string[]>();
    const appendOption = (category: string, text: string): void => {
        const list = optionsByCategory.get(category) ?? [];
        list.push(text);
        optionsByCategory.set(category, list);
    };
    for (const option of optionList) {
        appendOption(
            optionCategory.get(option.name)!,
            emitOptions(option, contract, useTypedSources)
        );
    }
    appendOption(
        'storyboard',
        `/// Global options for a Generator runtime.
struct GeneratorOptions : GeneratorContextOptions {
    /// The optional library configuration used to execute requests.
    const Library* configuration = nullptr;
};

/// Global options for a scoped storyboard runtime.
struct StoryboardOptions : GeneratorContextOptions {
    /// Whether to destroy the runtime after the callback completes (default \`true\`).
    bool dispose = true;
};`
    );
    const optionCategories = [...optionsByCategory.keys()].sort();
    for (const category of optionCategories) {
        cppWriteClient(
            `options/${category}.hpp`,
            ['<optional>', '<string>', '<vector>', '"../models.hpp"', '"osbtk_sdk.hpp"'],
            optionsByCategory.get(category)!.join('\n\n')
        );
    }
    cppUmbrella(
        'osbtk/osb_client/options.hpp',
        '// Per-category `<X>Options` request structs.',
        optionCategories.map(category => `"options/${category}.hpp"`)
    );

    // --- serializers ---------------------------------------------------------
    const serializerDecls = [
        ...modelNames.map(name => `inline std::string json(const ${cppModelName(name)}& value);`),
        ...[...cppChildUnions.keys()].map(name => `inline std::string json(const ${name}& value);`),
        ...[...vectorItems.values()].map(
            item => `inline std::string json(const std::vector<${item.base}>& value);`
        ),
        ...typedOptions.map(
            option => `inline std::string request_json(const ${option.name}& value);`
        ),
        ...legacySerializerOptions.map(
            option => `inline std::string request_json(const ${option.name}& value);`
        ),
    ].join('\n');
    cppWriteClient(
        'serializers/declarations.hpp',
        ['<string>', '<vector>', '"../models.hpp"', '"../options.hpp"', '"osbtk_sdk.hpp"'],
        serializerDecls
    );

    const primitiveSerializers = [
        'inline std::string json(const sdk::Color4& value) {\n        return "{\\"r\\":" + sdk::detail::number(value.r) + ",\\"g\\":" + sdk::detail::number(value.g) + ",\\"b\\":" + sdk::detail::number(value.b) + ",\\"a\\":" + sdk::detail::number(value.a) + "}";\n    }',
        'inline std::string json(const sdk::Vector3& value) {\n        return "{\\"x\\":" + sdk::detail::number(value.x) + ",\\"y\\":" + sdk::detail::number(value.y) + ",\\"z\\":" + sdk::detail::number(value.z) + "}";\n    }',
        'inline std::string json(const sdk::Vector4& value) {\n        return "{\\"x\\":" + sdk::detail::number(value.x) + ",\\"y\\":" + sdk::detail::number(value.y) + ",\\"z\\":" + sdk::detail::number(value.z) + ",\\"w\\":" + sdk::detail::number(value.w) + "}";\n    }',
    ].join('\n\n');
    cppWriteClient('serializers/primitives.hpp', ['"declarations.hpp"'], primitiveSerializers);

    const modelSerializersByCategory = new Map<string, string[]>();
    const appendModelSerializer = (category: string, text: string): void => {
        const list = modelSerializersByCategory.get(category) ?? [];
        list.push(text);
        modelSerializersByCategory.set(category, list);
    };
    for (const [name, info] of cppChildUnions.entries()) {
        const field = snake(info.node);
        appendModelSerializer(
            modelCategory(name),
            `inline std::string json(const ${name}& value) {
    if (value.storyboard_sprite) return json(*value.storyboard_sprite);
    if (value.storyboard_layer) return json(*value.storyboard_layer);
    if (value.${field}) return json(*value.${field});
    return "{}";
}`
        );
    }
    for (const name of modelNames) {
        appendModelSerializer(
            modelSegments(name).slice(1).join('/'),
            emitSerializer(
                cppModelName(name),
                modelFields.get(name)!,
                'json',
                readOnlyModelFields.get(name)
            )
        );
    }
    for (const category of [...modelSerializersByCategory.keys()].sort()) {
        const declarations = `${'../'.repeat(category.split('/').length)}declarations.hpp`;
        cppWriteClient(
            `serializers/models/${category}.hpp`,
            ['<string>', `"${declarations}"`],
            modelSerializersByCategory.get(category)!.join('\n\n')
        );
    }
    cppWriteClient(
        'serializers/vectors.hpp',
        ['<string>', '<vector>', '"declarations.hpp"'],
        [...vectorItems.values()].map(item => emitVectorSerializer(item)).join('\n\n')
    );
    const allModelSerializerCategories = [...new Set(modelSerializersByCategory.keys())].sort();
    cppUmbrella(
        'osbtk/osb_client/serializers/models.hpp',
        '// JSON serializers for generated wire models.',
        [
            '"primitives.hpp"',
            ...allModelSerializerCategories.map(category => `"models/${category}.hpp"`),
            '"vectors.hpp"',
        ]
    );

    const requestSerializersByCategory = new Map<string, string[]>();
    const appendRequestSerializer = (category: string, text: string): void => {
        const list = requestSerializersByCategory.get(category) ?? [];
        list.push(text);
        requestSerializersByCategory.set(category, list);
    };
    for (const option of typedOptions) {
        appendRequestSerializer(
            optionCategory.get(option.name)!,
            emitSerializer(option.name, typedFields(option, contract), 'request_json')
        );
    }
    for (const option of legacySerializerOptions) {
        appendRequestSerializer(
            optionCategory.get(option.name)!,
            emitLegacySerializer(option, cppFields(option.source, contract))
        );
    }
    const requestCategories = [...new Set(requestSerializersByCategory.keys())].sort();
    for (const category of requestCategories) {
        cppWriteClient(
            `serializers/requests/${category}.hpp`,
            ['<string>', '"../declarations.hpp"'],
            requestSerializersByCategory.get(category)!.join('\n\n')
        );
    }
    cppUmbrella(
        'osbtk/osb_client/serializers/requests.hpp',
        '// JSON request serializers for generated options structs.',
        requestCategories.map(category => `"requests/${category}.hpp"`)
    );
    cppUmbrella(
        'osbtk/osb_client/serializers.hpp',
        '// Generated JSON serializers for models and request options.',
        ['"serializers/declarations.hpp"', '"serializers/models.hpp"', '"serializers/requests.hpp"']
    );

    // --- forward declarations and client bases ------------------------------
    const runtimeOrder = [
        'Sprite',
        'Animation',
        'Sample',
        'Group',
        'Layer',
        'EffectLayer',
        'Audio',
        'Generator',
    ];
    const runtimeBound = runtimeTags(contract);
    const allStatelessTags: string[] = [
        ...new Set([...cppOsbClientTags, ...syntheticClientTags]),
    ].filter(tag => !runtimeBound.has(tag) && !isValueTag(tag));
    const orderedStatelessTags: string[] = [];
    const visitStatelessTag = (tag: string): void => {
        if (orderedStatelessTags.includes(tag) || !allStatelessTags.includes(tag)) return;
        const parent = parentOf(tag);
        if (parent) visitStatelessTag(parent);
        orderedStatelessTags.push(tag);
    };
    for (const tag of allStatelessTags) visitStatelessTag(tag);
    const orderedValueTags: string[] = [];
    const visitValueTag = (tag: string): void => {
        if (orderedValueTags.includes(tag)) return;
        const parent = parentOf(tag);
        if (parent) visitValueTag(parent);
        orderedValueTags.push(tag);
    };
    for (const tag of runtimeValueTags) visitValueTag(tag);
    const allTags = [
        ...orderedStatelessTags.map(tag => ({ tag, runtime: false })),
        ...orderedValueTags.map(tag => ({ tag, runtime: true })),
        ...runtimeOrder.map(tag => ({ tag, runtime: true })),
    ];
    const forwardDecls = `${orderedValueTags
        .map(tag => `/// Forward declaration of the public \`${tag}\` client.\nclass ${tag};`)
        .join('\n')}\n${runtimeOrder
        .map(tag => `/// Forward declaration of the public \`${tag}\` client.\nclass ${tag};`)
        .join(
            '\n'
        )}\n/// Forward declaration of the abstract effect generator.\nclass EffectGenerator;`;
    cppWriteClient('forward.hpp', [], forwardDecls);

    const ownTagOps = (tag: string): Operation[] => {
        return ownOperations(contract, tag);
    };
    const baseByCategory = new Map<string, string[]>();
    const baseCategoryDeps = new Map<string, Set<string>>();
    for (const { tag, runtime } of allTags) {
        const category = tagCategory(tag);
        const list = baseByCategory.get(category) ?? [];
        const parent = parentOf(tag);
        if (parent) {
            const parentCategory = tagCategory(parent);
            if (parentCategory !== category) {
                const deps = baseCategoryDeps.get(category) ?? new Set<string>();
                deps.add(parentCategory);
                baseCategoryDeps.set(category, deps);
            }
        }
        list.push(emitBaseClass(tag, ownTagOps(tag), contract, runtime, useTypedSources));
        baseByCategory.set(category, list);
    }
    const baseCategories = [...baseByCategory.keys()].sort();
    for (const category of baseCategories) {
        const deps = [...(baseCategoryDeps.get(category) ?? [])].sort();
        cppWriteClient(
            `base/${category}.hpp`,
            [
                '<memory>',
                '<optional>',
                '<string>',
                '<vector>',
                ...deps.map(dep => `"${dep}.hpp"`),
                '"../detail/helpers.hpp"',
                '"../forward.hpp"',
                '"../models.hpp"',
                '"../options.hpp"',
            ],
            `namespace detail {\n\n${baseByCategory.get(category)!.join('\n\n')}\n\n} // namespace detail`
        );
    }
    cppUmbrella(
        'osbtk/osb_client/base.hpp',
        '// Generated `<X>Base` client declarations grouped by category.',
        baseCategories.map(category => `"base/${category}.hpp"`)
    );

    // --- public client classes ----------------------------------------------
    const effectGeneratorClass = `/// The abstract effect-script generator mirroring the concrete Generator.
class EffectGenerator : public detail::GeneratorBase {
public:
    /// Creates an effect generator bound to a live native runtime.
    explicit EffectGenerator(const Library& library, const GeneratorOptions& options = {})
        : detail::GeneratorBase(
              library,
              std::make_shared<detail::RuntimeBridge>(
                  options.configuration != nullptr ? *options.configuration : library,
                  options.width.value_or(640.0),
                  options.height.value_or(480.0))) {}
    /// Creates an effect generator using options carrying its configuration library.
    explicit EffectGenerator(const GeneratorOptions& options)
        : detail::GeneratorBase(
              detail::require_library(options.configuration),
              std::make_shared<detail::RuntimeBridge>(
                  detail::require_library(options.configuration),
                  options.width.value_or(640.0),
                  options.height.value_or(480.0))) {}
    /// Whether this is a concrete superset client.
    bool is_client_superset() const override { return true; }
    /// Creates the public layer client for a layer handle.
    Layer create_layer_client(int handle) override { return Layer(*library_, bridge_, handle); }
    /// Creates the public group client for a group handle.
    Group create_group_client(int handle) override { return Group(*library_, bridge_, handle); }
    /// Creates the public sprite client for a layer/sprite handle pair.
    Sprite create_sprite_client(int layer, int sprite) override { return Sprite(*library_, bridge_, layer, sprite); }
    /// Builds the storyboard (the effect entry point).
    Json generate() override = 0;
};`;
    const statelessClassesByCategory = new Map<string, string[]>();
    for (const tag of orderedStatelessTags) {
        const category = tagCategory(tag);
        const list = statelessClassesByCategory.get(category) ?? [];
        list.push(emitPublicClass(tag, false));
        statelessClassesByCategory.set(category, list);
    }
    const statelessClientCategories = [...statelessClassesByCategory.keys()].sort();
    for (const category of statelessClientCategories) {
        cppWriteClient(
            `clients/stateless/${category}.hpp`,
            ['<memory>', '"../../base.hpp"', '"../../options.hpp"'],
            statelessClassesByCategory.get(category)!.join('\n\n')
        );
    }
    cppUmbrella(
        'osbtk/osb_client/clients/stateless.hpp',
        '// Public stateless osb_client clients grouped by category.',
        statelessClientCategories.map(category => `"stateless/${category}.hpp"`)
    );

    const runtimeClassesByCategory = new Map<string, string[]>();
    for (const tag of [...orderedValueTags, ...runtimeOrder]) {
        const category = tagCategory(tag);
        const list = runtimeClassesByCategory.get(category) ?? [];
        list.push(emitPublicClass(tag, true));
        runtimeClassesByCategory.set(category, list);
    }
    const effectCategory = tagCategory('Generator');
    runtimeClassesByCategory.set(effectCategory, [
        ...(runtimeClassesByCategory.get(effectCategory) ?? []),
        effectGeneratorClass,
    ]);
    const runtimeClientCategories = [...runtimeClassesByCategory.keys()].sort();
    for (const category of runtimeClientCategories) {
        cppWriteClient(
            `clients/runtime/${category}.hpp`,
            ['<memory>', '"../../base.hpp"', '"../../options.hpp"', '"../../serializers.hpp"'],
            runtimeClassesByCategory.get(category)!.join('\n\n')
        );
    }
    cppUmbrella(
        'osbtk/osb_client/clients/runtime.hpp',
        '// Public runtime osb_client clients grouped by category.',
        runtimeClientCategories.map(category => `"runtime/${category}.hpp"`)
    );
    cppUmbrella(
        'osbtk/osb_client/clients.hpp',
        '// Public osb_client classes grouped by runtime section and category.',
        ['"clients/stateless.hpp"', '"clients/runtime.hpp"']
    );

    // --- declarations and implementations -----------------------------------
    cppUmbrella(
        'osbtk/osb_client/declarations.hpp',
        '// Aggregated declarations for generated osb_client clients.',
        [
            '"detail/helpers.hpp"',
            '"models.hpp"',
            '"options.hpp"',
            '"serializers.hpp"',
            '"forward.hpp"',
            '"base.hpp"',
            '"clients.hpp"',
        ]
    );

    const statelessImplFiles: string[] = [];
    const runtimeImplFiles: string[] = [];
    // Categories holding a single class are not given their own folder.
    const implCategorySize = new Map<string, number>();
    for (const { tag, runtime } of allTags) {
        const key = `${runtime ? 'runtime' : 'stateless'}/${tagCategory(tag)}`;
        implCategorySize.set(key, (implCategorySize.get(key) ?? 0) + 1);
    }
    for (const { tag, runtime } of allTags) {
        const definition = emitBaseDefinitions(
            tag,
            ownTagOps(tag),
            contract,
            runtime,
            useTypedSources
        );
        if (!definition.trim()) continue;
        const section = runtime ? 'runtime' : 'stateless';
        const category = tagCategory(tag);
        const nested = (implCategorySize.get(`${section}/${category}`) ?? 0) > 1;
        const folder = nested ? `${section}/${category}` : section;
        const relative = `impl/${folder}/${tag}.hpp`;
        cppWriteDetail(
            relative,
            [nested ? '"../../../declarations.hpp"' : '"../../declarations.hpp"'],
            definition
        );
        if (runtime) runtimeImplFiles.push(`"${folder}/${tag}.hpp"`);
        else statelessImplFiles.push(`"${folder}/${tag}.hpp"`);
    }
    cppUmbrella(
        'osbtk/osb_client/impl/stateless.hpp',
        '// Inline method definitions for stateless osb_client clients.',
        statelessImplFiles
    );
    cppUmbrella(
        'osbtk/osb_client/impl/runtime.hpp',
        '// Inline method definitions for runtime osb_client clients.',
        runtimeImplFiles
    );
    cppUmbrella(
        'osbtk/osb_client/impl.hpp',
        '// Inline method definitions for generated osb_client clients.',
        ['"impl/stateless.hpp"', '"impl/runtime.hpp"']
    );

    // --- create_storyboard, Client and umbrellas -----------------------------
    cppWriteClient(
        'create_storyboard.hpp',
        ['<utility>', '"declarations.hpp"'],
        `namespace detail {\n\n${cppCreateStoryboardGuard}\n\n} // namespace detail\n\n${cppCreateStoryboard}`
    );
    cppWriteClient(
        'client.hpp',
        ['"detail/helpers.hpp"'],
        `/// Configures the shared stateless native bridge from an explicit library.
class Client {
public:
    /// Binds the stateless native bridge to the given library.
    explicit Client(const Library& library) {
        detail::set_stateless_library(library);
    }
};`
    );
    cppUmbrella(
        'osbtk/osb_client.hpp',
        '// osb_client high-level C++ clients: one class per contract tag with `<X>Options`\n// inputs, split by category and runtime section. Include this umbrella (or the\n// root `osbtk_osb_client.hpp`) for the complete client surface.',
        [
            '"osb_client/declarations.hpp"',
            '"osb_client/impl.hpp"',
            '"osb_client/create_storyboard.hpp"',
            '"osb_client/client.hpp"',
        ]
    );
    cppUmbrella(
        'osbtk_osb_client.hpp',
        '// Public umbrella for the generated C++ osb_client SDK.',
        ['"osbtk/osb_client.hpp"']
    );
    console.log('openapi: generated C++ osb_client headers into packages/cpp/osbtk/osb_client');
}
