import { mkdirSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import {
    clientBaseSegments,
    clientSegments,
    modelSegments,
    tagCategory,
    tagSection,
} from '../layout';
import { targets } from '../shared';
import {
    ancestorsOf,
    clientName,
    osbClientResultInfo,
    clear,
    operationSummary,
    optionFor,
    isValueTag,
    valueRequestBinding,
    runtimeValueTags,
    optionsDescription,
    isCommandOperation,
    orderedProperties,
    overloadSets,
    ownOperations,
    parameterDescription,
    parentOf,
    syntheticClientTags,
    readContract,
    refName,
    requestModelGenerated,
    runtimeTags,
    snake,
    tagConstants,
} from './shared';
import type { Contract, Operation, OptionModel, TagConstant } from './shared';

/** The generated `api/<module>.py` module name for a tag. */
function pythonApiModule(tag: string): string {
    return tag === 'IO' ? 'ioapi' : `${snake(tag)}_api`;
}

/** Python keywords that cannot be used as identifiers. */
const PYTHON_RESERVED = new Set([
    'False',
    'None',
    'True',
    'and',
    'as',
    'assert',
    'async',
    'await',
    'break',
    'class',
    'continue',
    'def',
    'del',
    'elif',
    'else',
    'except',
    'finally',
    'for',
    'from',
    'global',
    'if',
    'import',
    'in',
    'is',
    'lambda',
    'nonlocal',
    'not',
    'or',
    'pass',
    'raise',
    'return',
    'try',
    'while',
    'with',
    'yield',
]);

/** The legal Python identifier for a contract property name. */
function pythonIdentifier(name: string): string {
    return PYTHON_RESERVED.has(name) ? `${name}_` : name;
}

function pythonType(property: { name: string; property: any; required: boolean }): string {
    const inner =
        property.property.oneOf?.find((part: any) => part.type !== 'null') ?? property.property;
    const types = Array.isArray(inner.type)
        ? inner.type.filter((type: string) => type !== 'null')
        : [inner.type];
    let base: string;
    if (inner.$ref) {
        base = refName(inner)!;
    } else if (types.includes('array')) {
        base = `List[${pythonType({
            name: property.name,
            property: inner.items ?? {},
            required: true,
        })}]`;
    } else {
        switch (types[0]) {
            case 'integer':
                base = 'int';
                break;
            case 'number':
                base = 'float';
                break;
            case 'boolean':
                base = 'bool';
                break;
            case 'string':
                base = 'str';
                break;
            case 'object':
                base = 'Any';
                break;
            default:
                base = 'Any';
        }
    }
    const optional = !property.required || !!property.nullable;
    return optional && !base.startsWith('Optional[') ? `Optional[${base}]` : base;
}

function pythonUnionBranches(contract: Contract, schema: any): string[] {
    const inner = schema?.oneOf?.find((part: any) => part.type !== 'null') ?? schema;
    const ref = refName(inner);
    if (!ref) return [];
    const target = contract.schemas[ref];
    if (!Array.isArray(target?.oneOf)) return [];
    return target.oneOf
        .map((part: any) => refName(part))
        .filter((name: string | undefined): name is string => Boolean(name));
}

function pythonSchemaRefs(contract: Contract, schema: any): string[] {
    if (!schema) return [];
    const refs: string[] = [];
    const inner = schema.oneOf?.find((part: any) => part.type !== 'null') ?? schema;
    const ref = refName(inner);
    if (ref) {
        refs.push(ref);
        for (const branch of pythonUnionBranches(contract, schema)) refs.push(branch);
    }
    const types = Array.isArray(inner.type) ? inner.type : [inner.type];
    if (types.includes('array') && inner.items) {
        refs.push(...pythonSchemaRefs(contract, inner.items));
    }
    return refs;
}

function pythonOptionType(
    contract: Contract,
    option: OptionModel,
    property: { name: string; schema: any; required: boolean }
): string {
    const inner =
        property.schema?.oneOf?.find((part: any) => part.type !== 'null') ?? property.schema;
    const types = Array.isArray(inner?.type) ? inner.type : [inner?.type];
    const branches = pythonUnionBranches(contract, property.schema);
    if (branches.length > 0) {
        const union = `Union[${branches.join(', ')}]`;
        return property.required ? union : `Optional[${union}]`;
    }
    if (types.includes('array') && inner?.items) {
        const itemBranches = pythonUnionBranches(contract, inner.items);
        if (itemBranches.length > 0) {
            const item = `Union[${itemBranches.join(', ')}]`;
            const value = `List[${item}]`;
            return property.required ? value : `Optional[${value}]`;
        }
    }
    return pythonType({
        name: property.name,
        property: property.schema,
        required: property.required,
    });
}

function pythonDoc(text: string | undefined, indent = ''): string {
    if (!text) return '';
    return text
        .split('\n')
        .map(line => `${indent}# ${line}`.trimEnd())
        .join('\n');
}

/** A method docstring with the summary, parameter docs and an optional return. */
function pythonMethodDoc(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    params: { name: string; description: string }[],
    indent = '        '
): string {
    const oneLine = (text: string) => text.replace(/\s+/g, ' ').trim();
    const lines = [`${indent}"""${oneLine(operationSummary(tag, op, option))}`];
    if (params.length > 0) {
        lines.push('', `${indent}Args:`);
        for (const param of params) {
            lines.push(`${indent}    ${param.name}: ${oneLine(param.description)}`);
        }
    }
    if (op.responseDescription) {
        lines.push('', `${indent}Returns:`, `${indent}    ${oneLine(op.responseDescription)}`);
    }
    lines.push(`${indent}"""`);
    return `${lines.join('\n')}\n`;
}

function emitPythonOptions(dir: string, contract: Contract): void {
    const refs = new Set<string>([
        'CommandValueScalar',
        'CommandValueVector2',
        'CommandValueColor',
        'CommandValueParameter',
        'CommandValueNone',
        'ParameterValue',
    ]);
    for (const option of contract.options.values()) {
        for (const property of option.properties) {
            for (const ref of property.refs) refs.add(ref);
            for (const ref of pythonSchemaRefs(contract, property.schema)) refs.add(ref);
        }
    }
    const fieldNames = new Map<string, string>();
    for (const option of contract.options.values()) {
        for (const property of option.properties) {
            const identifier = pythonIdentifier(property.name);
            if (identifier !== property.name) fieldNames.set(identifier, property.name);
        }
    }
    const classes = [...contract.options.values()]
        .filter(option => option.properties.length > 0)
        .map(option => {
            const properties = orderedProperties(option)
                .map(property => {
                    const type = pythonOptionType(contract, option, {
                        name: property.name,
                        schema: property.schema,
                        required: property.required,
                    });
                    const doc = pythonDoc(
                        property.description ?? `The \`${property.name}\` value.`,
                        '    '
                    );
                    const identifier = pythonIdentifier(property.name);
                    const declaration = `    ${identifier}: ${type}${property.required ? '' : ' = None'}`;
                    return `${doc}\n${declaration}`;
                })
                .join('\n');
            const title = `    """${option.description ?? `A \`${option.name}\` request.`}"""\n`;
            return `@dataclass\nclass ${option.name}:\n${title}${properties}`;
        })
        .join('\n\n');
    const customClasses = `@dataclass
class GeneratorOptions(GeneratorContextOptions):
    """Global options for a Generator runtime."""
    # The client configuration used to execute generated API requests.
    configuration: Optional[ApiClient] = None

@dataclass
class StoryboardOptions(GeneratorContextOptions):
    """Global options for a scoped storyboard runtime."""
    # Whether to close the runtime after the callback completes (default \`True\`).
    dispose: bool = True`;
    const renames = [...fieldNames.entries()]
        .sort(([a], [b]) => a.localeCompare(b))
        .map(([identifier, name]) => `    ${JSON.stringify(identifier)}: ${JSON.stringify(name)},`)
        .join('\n');
    const mapping = renames ? `_FIELD_NAMES: Dict[str, str] = {\n${renames}\n}\n\n` : '';
    const keyExpression = fieldNames.size ? '_FIELD_NAMES.get(key, key)' : 'key';
    const normalizeHelpers = `

def normalize_command_kind(kind: Any) -> CommandRequestKind:
    \"\"\"Coerce a command kind string or enum into CommandRequestKind.\"\"\"
    if isinstance(kind, CommandRequestKind):
        return kind
    return CommandRequestKind(kind)

def normalize_command_value(value: Any) -> Optional[CommandValue]:
    \"\"\"Coerce a scalar, vector, color, wire mapping or CommandValue into CommandValue.\"\"\"
    if value is None or isinstance(value, CommandValue):
        return value
    if isinstance(value, CommandValueScalar):
        return CommandValue(value)
    if isinstance(value, CommandValueVector2):
        return CommandValue(value)
    if isinstance(value, CommandValueColor):
        return CommandValue(value)
    if isinstance(value, CommandValueParameter):
        return CommandValue(value)
    if isinstance(value, CommandValueNone):
        return CommandValue(value)
    if isinstance(value, (bool,)):
        return CommandValue(CommandValueScalar(kind="scalar", value=float(value)))
    if isinstance(value, (int, float)):
        return CommandValue(CommandValueScalar(kind="scalar", value=float(value)))
    if isinstance(value, Vector2):
        return CommandValue(CommandValueVector2(kind="vector2", value=value))
    if isinstance(value, Color4):
        return CommandValue(CommandValueColor(kind="color", value=value))
    if isinstance(value, dict):
        if "kind" in value:
            return CommandValue.from_dict(value)
        if "x" in value and "y" in value:
            return CommandValue(CommandValueVector2(kind="vector2", value=Vector2(**value)))
        if all(channel in value for channel in ("r", "g", "b", "a")):
            return CommandValue(CommandValueColor(kind="color", value=Color4(**value)))
    if isinstance(value, (list, tuple)) and len(value) == 2:
        return CommandValue(
            CommandValueVector2(kind="vector2", value=Vector2(x=value[0], y=value[1]))
        )
    raise TypeError(f"Unsupported command value: {value!r}")

def normalize_command_easing(easing: Any) -> Any:
    \"\"\"Normalize a named easing, easing wrapper, cubic-bezier model, or control-point array.\"\"\"
    if easing is None:
        return OsbEasing.NONE
    if isinstance(easing, OsbEasing):
        return easing
    if isinstance(easing, str):
        return OsbEasing(easing)
    if isinstance(easing, Easing):
        return easing
    if isinstance(easing, CubicBezierEasing):
        return easing
    if isinstance(easing, dict):
        if "value" in easing:
            return Easing(
                OsbEasing(easing["value"]),
                easing.get("intensity", 1),
            )
        return CubicBezierEasing.from_dict(easing)
    if isinstance(easing, (list, tuple)):
        if len(easing) != 4:
            raise ValueError("Cubic-bezier easing needs four control points [x1, y1, x2, y2]")
        return CubicBezierEasing(x1=easing[0], y1=easing[1], x2=easing[2], y2=easing[3])
    return easing
`;
    const text = `from __future__ import annotations\n\nfrom dataclasses import dataclass, fields, is_dataclass\nfrom typing import Any, Dict, List, Optional, Union\nfrom osbtk.api_client import ApiClient\n${[
        ...refs,
    ]
        .sort()
        .map(
            type =>
                `\nfrom osbtk.models.${modelSegments(type).slice(1).join('.')}.${snake(type)} import ${type}`
        )
        .join(
            ''
        )}\n\n${classes}\n\n${customClasses}\n\n\n${mapping}def _option_value(value: Any) -> Any:\n    """Nested option dataclasses become dicts; models and other values pass through uncopied."""\n    if is_dataclass(value) and not isinstance(value, type):\n        return {field.name: _option_value(getattr(value, field.name)) for field in fields(value)}\n    if isinstance(value, list):\n        return [_option_value(item) for item in value] if any(is_dataclass(item) for item in value[:1]) else value\n    return value\n\n\ndef to_kwargs(options: object) -> Dict[str, Any]:\n    """Convert an osb_client options dataclass to request model keyword arguments."""\n    # Shallow on purpose: \`dataclasses.asdict\` deep-copies every value, which\n    # copies a whole storyboard model before it is sent.\n    data = {${keyExpression}: _option_value(value) for key, value in ((field.name, getattr(options, field.name)) for field in fields(options)) if value is not None}\n    if "easing" in data:\n        data["easing"] = normalize_command_easing(data["easing"])\n    return data\n${normalizeHelpers}`;
    writeFileSync(join(dir, 'options.py'), text, 'utf8');
}

function pythonConstantValue(constant: TagConstant): string {
    if (constant.kind === 'vector2') {
        return `Vector2(x=${constant.value.x}, y=${constant.value.y})`;
    }
    if (constant.kind === 'box2') {
        const min = constant.value.min;
        const max = constant.value.max;
        return `Box2(max=Vector2(x=${max.x}, y=${max.y}), min=Vector2(x=${min.x}, y=${min.y}))`;
    }
    return String(constant.value);
}

function pythonConstants(constants: TagConstant[]): string {
    return constants
        .map(constant => {
            const type =
                constant.kind === 'vector2'
                    ? 'Vector2'
                    : constant.kind === 'box2'
                      ? 'Box2'
                      : 'float';
            const description =
                constant.description ?? `The ${constant.name} osu! storyboard convention value.`;
            return `${pythonDoc(description, '    ')}\n    ${constant.name}: ClassVar[${type}] = ${pythonConstantValue(constant)}`;
        })
        .join('\n\n');
}

function pythonResult(
    tag: string,
    name: string,
    op: Operation,
    clientType: (name: string) => string = name => name
): string {
    const info = osbClientResultInfo(tag, op);
    switch (info.kind) {
        case 'sprite':
            return clientType('Sprite');
        case 'animation':
            return clientType('Animation');
        case 'sample':
            return clientType('Sample');
        case 'layerObject':
        case 'layerClient':
            return clientType('Layer');
        case 'groupObject':
        case 'groupClient':
            return clientType('Group');
        case 'audioClient':
            return clientType('Audio');
        case 'spriteClient':
            return clientType('Sprite');
        case 'void':
            return 'None';
        case 'bool':
            return 'bool';
        case 'int':
        case 'layer':
            return 'int';
        case 'float':
            return 'float';
        case 'string':
            return 'str';
        case 'point':
            return 'Optional[Vector2]';
        case 'unknown':
            return 'Any';
        case 'numberArray':
            return 'List[float]';
        case 'model':
            return `${info.raw}${info.nullable ? ' | None' : ''}`;
        case 'modelArray':
            return `List[${info.raw}]`;
        case 'effectLayerClient':
            return clientType('EffectLayer');
        case 'valueClient':
            return clientType(info.raw ?? tag);
        case 'sceneCameraClient':
            return `Union[${clientType('Camera2d')}, ${clientType('Camera3d')}]`;
        default:
            return info.array ? `List[${info.raw}]` : (info.raw ?? 'None');
    }
}

function pythonBindingModel(
    contract: Contract,
    source: string,
    binding: string
): string | undefined {
    const schema = contract.schemas[source]?.properties?.[binding];
    const inner = schema?.oneOf?.find((part: any) => part.type !== 'null') ?? schema;
    return refName(inner);
}

function pythonRequest(tag: string, source: string, options: boolean, contract: Contract): string {
    if (!requestModelGenerated(contract, source)) {
        return '{}';
    }
    const binding = isValueTag(tag) ? valueRequestBinding(tag, source, contract) : undefined;
    const bindingModel = binding ? pythonBindingModel(contract, source, binding) : undefined;
    const bindingModelRef = bindingModel === tag ? `${bindingModel}Model` : bindingModel;
    const boundValue = bindingModelRef
        ? `self._bind_value(${bindingModelRef}, self._value)`
        : 'self._value';
    const bindingArg = binding ? `${snake(binding)}=${boundValue}` : '';
    if (isValueTag(tag) && !['Layer', 'Group', 'Sprite', 'Animation', 'Sample'].includes(tag)) {
        return `${source}(${[options ? '**to_kwargs(options)' : '', bindingArg].filter(Boolean).join(', ')})`;
    }
    if (tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer') {
        if (source.startsWith('Create')) {
            return `${source}(layer_handle=self._handle${options ? ', **to_kwargs(options)' : ''})`;
        }
        return `${source}(layer=self._handle${options ? ', **to_kwargs(options)' : ''})`;
    }
    if (tag === 'Sprite' || tag === 'Animation') {
        return `${source}(layer=self._layer, sprite=self._sprite${options ? ', **to_kwargs(options)' : ''})`;
    }
    if (tag === 'Sample') {
        if (source === 'CreateSampleRequest') {
            return options ? `${source}(**to_kwargs(options))` : `${source}()`;
        }
        return `${source}(layer=self._layer, sample=self._sample${
            options ? ', **to_kwargs(options)' : ''
        })`;
    }
    return options ? `${source}(**to_kwargs(options))` : `${source}()`;
}

/** The typed command helpers on the osb_client `Sprite` client (the three shapes). */
function pythonSpriteExtras(): string {
    const scalar = (name: string, kind: string) => `    def ${name}(self, *args: object) -> None:
        """Adds a \`${kind}\` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="${kind}", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))`;
    const vector = (name: string, kind: string) => `    def ${name}(self, *args: object) -> None:
        """Adds a \`${kind}\` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="${kind}", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))`;
    const parameter = (
        name: string,
        parameter: string
    ) => `    def ${name}(self, start_time: float, end_time: Optional[float] = None) -> None:
        """Adds a \`${parameter}\` parameter command to the sprite."""
        self.command(
            CommandOptions(
                kind="parameter",
                easing=OsbEasing.NONE,
                startTime=start_time,
                endTime=start_time if end_time is None else end_time,
                start=1,
                end=1,
                parameter=ParameterType.${parameter},
            )
        )`;
    const axis = (
        name: string,
        kind: string,
        axis: 'x' | 'y',
        other: number
    ) => `    def ${name}(self, *args: object) -> None:
        """Adds a \`${kind}\` command on the ${axis.toUpperCase()} axis to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        point = lambda value: {"x": value if "${axis}" == "x" else ${other}, "y": value if "${axis}" == "y" else ${other}}
        self.command(CommandOptions(kind="${kind}", easing=easing, startTime=start_time, endTime=end_time, start=point(start), end=point(end)))`;
    const getter = (name: string, body: string) => `    def ${name}(self, time: float) -> Any:
        """Samples ${name.replaceAll('_', ' ')} at \`time\`."""
        state = self.state_at(time)
        return ${body}`;
    return [
        scalar('move_x', 'moveX'),
        scalar('move_y', 'moveY'),
        scalar('scale', 'scale'),
        scalar('scale_x', 'scale'),
        scalar('scale_y', 'scale'),
        scalar('rotate', 'rotate'),
        scalar('rotate_x', 'rotate'),
        scalar('rotate_y', 'rotate'),
        scalar('fade', 'fade'),
        vector('move', 'move'),
        vector('scale_vec', 'scaleVec'),
        axis('anchor_x', 'anchor', 'x', 0),
        axis('anchor_y', 'anchor', 'y', 0),
        vector('anchor', 'anchor'),
        vector('color', 'color'),
        vector('color_hsb', 'colorHsb'),
        parameter('additive', 'ADDITIVE'),
        parameter('flip_h', 'FLIPHORIZONTAL'),
        parameter('flip_v', 'FLIPVERTICAL'),
        `    def parameter(self, easing: Any, start_time: float, end_time: float, parameter: ParameterType) -> None:
        """Adds a \`parameter\` command to the sprite."""
        self.command(CommandOptions(kind="parameter", easing=easing, startTime=start_time, endTime=end_time, start=1, end=1, parameter=parameter))`,
        getter('position_at', 'state["position"]'),
        getter('position_x_at', 'state["position"]["x"]'),
        getter('position_y_at', 'state["position"]["y"]'),
        getter('scale_at', 'state["scale"]'),
        getter('scale_x_at', 'state["scale"]["x"]'),
        getter('scale_y_at', 'state["scale"]["y"]'),
        getter('rotation_at', 'state["rotation"]'),
        getter('rotation_x_at', 'state["rotation"]'),
        getter('rotation_y_at', 'state["rotation"]'),
        getter('opacity_at', 'state["opacity"]'),
        getter('color_at', 'state["color"]'),
        getter('anchor_at', 'state["anchor"]'),
        getter('anchor_x_at', 'state["anchor"]["x"]'),
        getter('anchor_y_at', 'state["anchor"]["y"]'),
        getter('additive_at', 'state["additive"]'),
        getter('flip_h_at', 'state["flipH"]'),
        getter('flip_v_at', 'state["flipV"]'),
    ].join('\n\n');
}

/** The typed command helpers on the osb_client `Group` client. */
function pythonGroupExtras(): string {
    return pythonSpriteExtras()
        .replaceAll('CommandOptions', 'GroupCommandOptions')
        .replaceAll('to the sprite', 'to the group');
}

const pythonGeneratorGetterNames = new Set([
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

function pythonGeneratorGetterMethod(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    clientType: (name: string) => string = name => name
): string | undefined {
    if (tag !== 'Generator') return undefined;
    if (
        op.name !== 'getLayer' &&
        op.name !== 'createGroup' &&
        !pythonGeneratorGetterNames.has(op.name)
    )
        return undefined;
    const method = snake(op.name);
    const result = pythonResult(tag, op.name, op, clientType);
    const doc = (params: { name: string; description: string }[]) =>
        pythonMethodDoc(tag, op, option, params);
    if (op.name === 'getLayer' || op.name === 'createGroup') {
        if (!option) return undefined;
        const isGroup = op.name === 'createGroup';
        const methodName = isGroup ? 'create_group' : 'get_layer';
        const signatures = [
            `${doc([{ name: 'name', description: 'The layer name.' }])}        ...`,
            `${doc([
                { name: 'name', description: 'The layer name.' },
                {
                    name: 'osbLayer',
                    description: 'The osu! layer assignment applied on first creation.',
                },
            ])}        ...`,
            `${doc([{ name: 'index', description: 'The layer index to look up.' }])}        ...`,
            `${doc([
                { name: 'index', description: 'The layer index to look up.' },
                {
                    name: 'osbLayer',
                    description: 'Optional osu! layer filter that constrains the index search.',
                },
            ])}        ...`,
            `${doc([{ name: 'options', description: optionsDescription(option) }])}        ...`,
        ];
        const params = [
            'name: str',
            'name: str, osbLayer: Optional[OsbLayer]',
            'index: int',
            'index: int, osbLayer: Optional[OsbLayer]',
            `options: ${option.name}`,
        ];
        const overloads = signatures
            .map(
                (body, index) =>
                    `    @overload\n    def ${methodName}(self, ${params[index]}) -> ${result}:\n${body}`
            )
            .join('\n\n');
        return `${overloads}

    def ${methodName}(self, *args: object, **kwargs: object) -> ${result}:
${doc([{ name: 'options', description: optionsDescription(option) }])}        if args and isinstance(args[0], ${option.name}):
            options = args[0]
        else:
            values = dict(kwargs)
            if "osb_layer" in values and "osbLayer" not in values:
                values["osbLayer"] = values.pop("osb_layer")
            if args:
                first = args[0]
                if isinstance(first, bool):
                    raise TypeError("A layer name or index is required")
                if isinstance(first, int):
                    values.setdefault("index", first)
                elif first is not None:
                    values.setdefault("name", first)
                if len(args) > 1 and args[1] is not None:
                    values.setdefault("osbLayer", args[1])
            options = ${option.name}(**values)
        ${isGroup ? 'resolved = self._api.get_layer(LayerHandleRequest(**to_kwargs(options)))\n        handle = self._api.create_group(LayerHandleRequest(layer_handle=resolved.layer, **to_kwargs(options)))\n        return self._create_group_client(handle.layer)' : 'return self._create_layer_client(self._api.get_layer(LayerHandleRequest(**to_kwargs(options))).layer)'}`;
    }
    const noun = op.name.slice(3);
    const params =
        op.name === 'getWorld' ? ['', 'index: int', 'name: str'] : ['index: int', 'name: str'];
    const docs =
        op.name === 'getWorld'
            ? [
                  [],
                  [{ name: 'index', description: `The ${noun} index to look up.` }],
                  [{ name: 'name', description: `The ${noun} name to look up.` }],
              ]
            : [
                  [{ name: 'index', description: `The ${noun} index to look up.` }],
                  [{ name: 'name', description: `The ${noun} name to look up.` }],
              ];
    const overloads = params
        .map(
            (param, index) =>
                `    @overload\n    def ${method}(self${param ? `, ${param}` : ''}) -> ${result}:\n${doc(docs[index]!)}        ...`
        )
        .join('\n\n');
    const resultInfo = osbClientResultInfo(tag, op);
    const body =
        op.name === 'getGroup'
            ? `handle = self._api.get_group(request)
        return self._create_group_client(handle.layer)`
            : resultInfo.kind === 'valueClient'
              ? `return self._create_value_client("${resultInfo.raw}", self._api.${method}(request))`
              : resultInfo.kind === 'sceneCameraClient'
                ? `value = self._api.${method}(request)
        if getattr(value, "camera2d", None) is not None:
            return self._create_value_client("Camera2d", value.camera2d)
        return self._create_value_client("Camera3d", getattr(value, "camera3d", None))`
                : `return self._api.${method}(request)`;
    return `${overloads}

    def ${method}(self, *args: object, **kwargs: object) -> ${result}:
${doc([{ name: 'indexOrName', description: `The ${noun} index or name to look up.` }])}        values = dict(kwargs)
        if args:
            first = args[0]
            if isinstance(first, bool):
                raise TypeError("An index or name is required")
            if isinstance(first, int):
                values.setdefault("index", first)
            elif first is not None:
                values.setdefault("name", first)
        request = GeneratorObjectRequest(index=values.get("index"), name=values.get("name"))
        ${body}`;
}
function emitPython(contract: Contract): void {
    const dir = join(targets.python, 'client');
    clear(dir);
    emitPythonOptions(dir, contract);
    const sections: Record<string, string[]> = { runtime: [], core: [], libraries: [] };
    const runtimeBound = runtimeTags(contract);
    const allTags = [...new Set([...contract.operations.keys(), ...syntheticClientTags])].sort();
    const publicModulePath = (name: string) =>
        `osbtk.client.${clientSegments(name, contract).join('.')}.${snake(name)}`;
    const baseModulePath = (name: string) =>
        `osbtk.client._base.${clientBaseSegments(name, contract).slice(1).join('.')}.${snake(name)}`;
    const apiModulePath = (name: string) =>
        `osbtk.api.${tagCategory(name.endsWith('API') ? name.slice(0, -'API'.length) : name)}.${pythonApiModule(name.endsWith('API') ? name.slice(0, -'API'.length) : name)}`;
    const modelModulePath = (type: string) =>
        `osbtk.models.${modelSegments(type).slice(1).join('.')}.${type === 'CreateVRDeNoiseRequest' ? 'create_vrde_noise_request' : snake(type)}`;
    for (const tag of allTags) {
        const synthetic = (syntheticClientTags as readonly string[]).includes(tag);
        const className = clientName(tag);
        const isRuntime = runtimeBound.has(tag);
        const operations = ownOperations(contract, tag);
        const parent = parentOf(tag);
        const valueTag = isValueTag(tag);
        const valueResultTags = new Set<string>();
        if (valueTag) valueResultTags.add(tag);
        if (tag === 'Generator') for (const name of runtimeValueTags) valueResultTags.add(name);
        for (const owner of [tag, ...ancestorsOf(tag)]) {
            for (const ownerOp of contract.operations.get(owner) ?? []) {
                const ownerInfo = osbClientResultInfo(owner, ownerOp);
                if (ownerInfo.kind === 'valueClient' && ownerInfo.raw)
                    valueResultTags.add(ownerInfo.raw);
                if (ownerInfo.kind === 'sceneCameraClient') {
                    valueResultTags.add('Camera2d');
                    valueResultTags.add('Camera3d');
                }
            }
        }
        const apiTag = synthetic ? (parent ?? tag) : tag;
        const isLayer = tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer';
        const isSprite = tag === 'Sprite';
        const isAnimation = tag === 'Animation';
        const isSample = tag === 'Sample';
        const section = tagSection(tag, isRuntime);
        const segments = clientSegments(tag, contract);
        const outDir = join(dir, ...segments);
        const baseOutDir = join(dir, '_base', ...segments);
        mkdirSync(outDir, { recursive: true });
        mkdirSync(baseOutDir, { recursive: true });
        writeFileSync(join(outDir, '__init__.py'), '', { flag: 'a' });
        writeFileSync(join(baseOutDir, '__init__.py'), '', { flag: 'a' });
        mkdirSync(join(dir, '_base'), { recursive: true });
        writeFileSync(join(dir, '_base', '__init__.py'), '', { flag: 'a' });
        writeFileSync(join(dir, '_base', section, '__init__.py'), '', { flag: 'a' });
        const baseClientRefs = new Set<string>();
        const addClientRef = (name: string) => baseClientRefs.add(name);
        if (tag === 'Generator') {
            addClientRef('Layer');
            addClientRef('Group');
            addClientRef('Sprite');
            addClientRef('Audio');
        }
        if (isLayer) {
            addClientRef('Sprite');
            addClientRef('Animation');
            addClientRef('Sample');
            addClientRef('Group');
        }
        if (isSample) addClientRef('Sample');
        for (const op of operations) {
            const info = osbClientResultInfo(tag, op);
            if (info.kind === 'sprite' || info.kind === 'spriteClient') addClientRef('Sprite');
            if (info.kind === 'animation') addClientRef('Animation');
            if (info.kind === 'sample') addClientRef('Sample');
            if (info.kind === 'layerObject' || info.kind === 'layerClient') addClientRef('Layer');
            if (info.kind === 'groupObject' || info.kind === 'groupClient') addClientRef('Group');
            if (info.kind === 'effectLayerClient') addClientRef('EffectLayer');
        }
        if (
            tag === 'StoryboardObjectGenerator' ||
            ancestorsOf(tag).includes('StoryboardObjectGenerator')
        ) {
            addClientRef('EffectLayer');
        }
        const models = new Set<string>();
        const bindingModels = new Set<string>();
        const optionNames = new Set<string>();
        let hasOverload = false;
        for (const op of operations) {
            if (op.body && requestModelGenerated(contract, op.body)) models.add(op.body);
            const info = osbClientResultInfo(tag, op);
            if (
                (info.kind === 'raw' || info.kind === 'model' || info.kind === 'modelArray') &&
                info.raw
            ) {
                models.add(info.raw);
            }
            if (info.kind === 'point') models.add('Vector2');
            if (
                tag === 'Generator' &&
                (op.name === 'getLayer' || pythonGeneratorGetterNames.has(op.name))
            ) {
                hasOverload = true;
            }
            const option = optionFor(contract, op);
            if (option) {
                if (option.properties.length > 0) optionNames.add(option.name);
                if (option.properties.length > 0) hasOverload = true;
                for (const property of option.properties) {
                    for (const ref of property.refs) models.add(ref);
                }
                if (isValueTag(tag)) {
                    const binding = valueRequestBinding(tag, option.source, contract);
                    const bindingModel = binding
                        ? pythonBindingModel(contract, option.source, binding)
                        : undefined;
                    if (bindingModel) {
                        models.add(bindingModel);
                        bindingModels.add(bindingModel);
                    }
                }
            }
        }
        const constants = tagConstants(contract, tag);
        if (constants.some(constant => constant.kind === 'vector2')) models.add('Vector2');
        if (constants.some(constant => constant.kind === 'box2')) models.add('Box2');
        const constantsText = constants.length > 0 ? pythonConstants(constants) : '';
        const hasCommand = operations.some(op => op.name === 'command');
        const clientType = (name: string) => (name === className ? `${name}Runtime` : name);
        const baseImports = [
            'from __future__ import annotations',
            '',
            'from abc import ABC, abstractmethod',
            '',
            `from ${apiModulePath(apiTag)} import ${apiTag}API`,
            ...((!isRuntime || valueTag) && parent
                ? [`from ${baseModulePath(parent)} import ${parent} as ${parent}Base`]
                : []),
            ...(isAnimation
                ? [
                      `from ${apiModulePath('Sprite')} import SpriteAPI`,
                      `from ${baseModulePath('Sprite')} import Sprite`,
                  ]
                : []),
            ...(isRuntime && ['Sprite', 'Group'].includes(tag)
                ? [
                      'from osbtk.models.easing.osb_easing import OsbEasing',
                      'from osbtk.models.easing.easing import Easing',
                      'from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing',
                  ]
                : []),
            ...[...models]
                .sort()
                .map(
                    type =>
                        `from ${modelModulePath(type)} import ${type}${
                            bindingModels.has(type) && type === tag ? ` as ${type}Model` : ''
                        }`
                ),
            ...(isRuntime && !(valueTag && parent)
                ? ['from osbtk.client_support import Disposable']
                : []),
            ...(isRuntime ? ['from osbtk.api_client import ApiClient'] : []),
            ...(optionNames.size || hasCommand
                ? [
                      `from osbtk.client.options import ${(hasCommand ? [...optionNames, 'normalize_command_easing', 'normalize_command_kind', 'normalize_command_value'] : [...optionNames]).filter(Boolean).sort().join(', ')}, to_kwargs`,
                  ]
                : []),
            constantsText
                ? 'from typing import Any, ClassVar, Dict, List, Optional, Union'
                : 'from typing import Any, Dict, List, Optional, Union',
            ...(hasOverload ? ['from typing import overload'] : []),
            ...(baseClientRefs.size
                ? [
                      'from typing import TYPE_CHECKING',
                      '',
                      'if TYPE_CHECKING:',
                      ...[...baseClientRefs]
                          .sort()
                          .map(name =>
                              name === className
                                  ? `    from ${publicModulePath(name)} import ${name} as ${name}Runtime`
                                  : `    from ${publicModulePath(name)} import ${name}`
                          ),
                  ]
                : []),
        ];
        const baseMethods = operations
            .map(op => {
                const option = optionFor(contract, op);
                const getter = pythonGeneratorGetterMethod(tag, op, option, clientType);
                if (getter) return getter;
                const hasOptions = (option?.properties.length ?? 0) > 0;
                let args = '';
                let call = '';
                if (isLayer && op.body === 'HandleRequest') {
                    args = ', sprite: int';
                    call = 'HandleRequest(layer=self._handle, sprite=sprite)';
                } else if (option) {
                    args = hasOptions ? `, options: ${option.name}` : '';
                    call = pythonRequest(tag, option.source, hasOptions, contract);
                }
                const result = pythonResult(tag, op.name, op, clientType);
                const name = snake(op.name);
                const apiField = isAnimation
                    ? 'self._animation_api'
                    : valueTag
                      ? `${tag}API(self._configuration)`
                      : 'self._api';
                let body: string;
                if (isLayer && osbClientResultInfo(tag, op).kind === 'sprite') {
                    body = `        handle = self._api.${name}(${call})\n        return self._create_sprite_client(handle.layer, handle.sprite)`;
                } else if (isLayer && osbClientResultInfo(tag, op).kind === 'animation') {
                    body = `        handle = self._api.${name}(${call})\n        return self._create_animation_client(handle.layer, handle.sprite)`;
                } else if (isLayer && osbClientResultInfo(tag, op).kind === 'sample') {
                    body = `        handle = self._api.${name}(${call})\n        return self._create_sample_client(handle.layer, handle.sample)`;
                } else if (isLayer && osbClientResultInfo(tag, op).kind === 'groupObject') {
                    body = `        handle = self._api.${name}(${call})\n        return self._create_group_client(handle.layer)`;
                } else if (isSample && op.name === 'create') {
                    body = `        handle = self._api.${name}(${call})\n        return self._create_sample_client(handle.layer, handle.sample)`;
                } else {
                    const info = osbClientResultInfo(tag, op);
                    const commandPrelude =
                        op.name === 'command' && option
                            ? `        options.kind = normalize_command_kind(options.kind)\n        options.start = normalize_command_value(options.start)\n        options.end = normalize_command_value(options.end)\n        options.easing = normalize_command_easing(options.easing)\n`
                            : '';
                    if (info.kind === 'groupClient' || info.kind === 'groupObject') {
                        body = `${commandPrelude}        handle = ${apiField}.${name}(${call})\n        return self._create_group_client(handle.layer)`;
                    } else if (info.kind === 'layerClient' || info.kind === 'layerObject') {
                        body = `${commandPrelude}        handle = ${apiField}.${name}(${call})\n        return self._create_layer_client(handle.layer)`;
                    } else if (info.kind === 'audioClient') {
                        body = `${commandPrelude}        ${apiField}.${name}(${call})\n        return self._create_audio_client()`;
                    } else if (info.kind === 'spriteClient') {
                        body = `${commandPrelude}        handle = ${apiField}.${name}(${call})\n        return self._create_sprite_client(handle.layer, handle.sprite)`;
                    } else if (info.kind === 'effectLayerClient') {
                        body = `${commandPrelude}        handle = ${apiField}.${name}(${call})\n        return self._create_effect_layer_client(handle.layer)`;
                    } else if (info.kind === 'valueClient') {
                        body = `${commandPrelude}        return self._create_value_client("${info.raw}", ${apiField}.${name}(${call}))`;
                    } else if (info.kind === 'sceneCameraClient') {
                        body = `${commandPrelude}        value = ${apiField}.${name}(${call})\n        if getattr(value, "camera2d", None) is not None:\n            return self._create_value_client("Camera2d", value.camera2d)\n        return self._create_value_client("Camera3d", getattr(value, "camera3d", None))`;
                    } else if (info.kind === 'void') {
                        body = `${commandPrelude}        ${apiField}.${name}(${call})`;
                    } else if (info.property) {
                        body = `${commandPrelude}        return ${apiField}.${name}(${call}).${snake(info.property)}`;
                    } else {
                        body = `${commandPrelude}        return ${apiField}.${name}(${call})`;
                    }
                }
                const overload =
                    op.name !== 'configure' && option && option.properties.length > 0
                        ? orderedProperties(option)
                        : [];
                const docParams =
                    isLayer && op.body === 'HandleRequest'
                        ? [{ name: 'sprite', description: 'The sprite handle.' }]
                        : [];
                if (overload.length === 0) {
                    return `    def ${name}(self${args}) -> ${result}:\n${pythonMethodDoc(tag, op, option, docParams)}${body}`;
                }
                const sets = overloadSets(op, option!);
                const signatures: string[] = [];
                for (const set of sets) {
                    const parameters = set
                        .map(param => {
                            const type = pythonOptionType(contract, option, {
                                name: param.property.name,
                                schema: param.property.schema,
                                required: param.property.required,
                            });
                            return `${pythonIdentifier(param.name)}: ${type}`;
                        })
                        .concat(
                            set.rest
                                ? [
                                      '*',
                                      ...set.rest.map(property => {
                                          const type = pythonOptionType(contract, option, {
                                              name: property.name,
                                              schema: property.schema,
                                              required: false,
                                          });
                                          return `${pythonIdentifier(property.name)}: ${type} = None`;
                                      }),
                                  ]
                                : []
                        )
                        .join(', ');
                    signatures.push(
                        `    @overload\n    def ${name}(self${parameters ? `, ${parameters}` : ''}) -> ${result}:\n${pythonMethodDoc(
                            tag,
                            op,
                            option,
                            set.map(param => ({
                                name: pythonIdentifier(param.name),
                                description: parameterDescription(param.property),
                            }))
                        )}        ...`
                    );
                }
                signatures.push(
                    `    @overload\n    def ${name}(self, options: ${option.name}) -> ${result}:\n${pythonMethodDoc(
                        tag,
                        op,
                        option,
                        [{ name: 'options', description: optionsDescription(option) }]
                    )}        ...`
                );
                if (isCommandOperation(op)) {
                    const branches = sets
                        .map(
                            set =>
                                `        elif len(args) == ${set.length}:\n            options = ${option.name}(${set
                                    .flatMap((param, index) =>
                                        param.fields.map(
                                            field => `${pythonIdentifier(field)}=args[${index}]`
                                        )
                                    )
                                    .join(', ')})`
                        )
                        .join('\n');
                    return `${signatures.join('\n\n')}\n\n    def ${name}(self, *args: object, **kwargs: object) -> ${result}:\n${pythonMethodDoc(tag, op, option, docParams)}        if len(args) == 1 and isinstance(args[0], ${option.name}):\n            options = args[0]\n${branches}\n        elif not args:\n            options = ${option.name}(**kwargs)\n        else:\n            raise TypeError(\"${name}: unsupported arguments\")\n${body}`;
                }
                return `${signatures.join('\n\n')}\n\n    def ${name}(self, *args: object, **kwargs: object) -> ${result}:\n${pythonMethodDoc(tag, op, option, docParams)}        options = args[0] if args and isinstance(args[0], ${option.name}) else ${option.name}(*args, **kwargs)\n${body}`;
            })
            .join('\n\n');
        const baseMethodsText = isRuntime
            ? baseMethods
            : baseMethods
                  .replace(/    def /g, '    @classmethod\n    def ')
                  .replace(/\bdef (\w+)\(self/g, 'def $1(cls')
                  .replace(/self\._api\b/g, `${apiTag}API(cls._configuration())`);
        let baseConstructor: string;
        if (isLayer) {
            baseConstructor = `    def __init__(self, configuration: ApiClient, api: ${tag}API, handle: int) -> None:\n        """Binds this client to a ${tag === 'Group' ? 'group' : 'layer'} handle."""\n        self._configuration = configuration\n        self._api = api\n        self._handle = handle\n        self._client_closed = False\n        self._client_lease = None`;
        } else if (isAnimation) {
            baseConstructor = `    def __init__(self, configuration: ApiClient, api: AnimationAPI, sprites: SpriteAPI, layer: int, sprite: int) -> None:\n        """Binds this client to an animation handle."""\n        super().__init__(configuration, sprites, layer, sprite)\n        self._configuration = configuration\n        self._animation_api = api`;
        } else if (isSample) {
            baseConstructor = `    def __init__(self, configuration: ApiClient, api: SampleAPI, layer: int, sample: int) -> None:\n        """Binds this client to a sample handle."""\n        self._configuration = configuration\n        self._api = api\n        self._layer = layer\n        self._sample = sample\n        self._client_closed = False\n        self._client_lease = None`;
        } else if (isSprite) {
            baseConstructor = `    def __init__(self, configuration: ApiClient, api: SpriteAPI, layer: int, sprite: int) -> None:\n        """Binds this client to a layer/sprite handle pair."""\n        self._configuration = configuration\n        self._api = api\n        self._layer = layer\n        self._sprite = sprite\n        self._client_closed = False\n        self._client_lease = None`;
        } else if (valueTag) {
            baseConstructor = `    def __init__(self, configuration: ApiClient, value: Any, api: ${tag}API) -> None:\n        """Binds this client to its generated API client and runtime value."""\n${parent ? '        super().__init__(configuration, value, api)\n' : ''}        self._configuration = configuration\n        self._value = value\n        self._api = api\n        self._client_closed = False\n        self._client_lease = None`;
        } else if (isRuntime) {
            baseConstructor = `    def __init__(self, configuration: ApiClient, api: ${tag}API) -> None:\n        """Binds this client to its generated API client."""\n        self._configuration = configuration\n        self._api = api\n        self._client_closed = False\n        self._client_lease = None`;
        } else {
            baseConstructor = `    @classmethod\n    @abstractmethod\n    def _configuration(cls) -> Any:\n        """Returns the stateless native bridge configuration resolved by the superset."""\n        raise RuntimeError("osb_client \`${className}\` must be bound to a stateless native bridge.")\n\n    @classmethod\n    def _api(cls) -> ${apiTag}API:\n        """Returns the generated \`${apiTag}\` API bound to the stateless native bridge."""\n        return ${apiTag}API(cls._configuration())`;
        }
        const baseHooks: string[] = [];
        if (tag === 'Generator') {
            baseHooks.push(
                '    @abstractmethod\n    def _create_layer_client(self, handle: int) -> Layer:\n        """Creates the public layer client for a layer handle."""',
                '    @abstractmethod\n    def _create_group_client(self, handle: int) -> Group:\n        """Creates the public group client for a layer handle."""',
                '    @abstractmethod\n    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:\n        """Creates the public sprite client for a layer/sprite handle pair."""',
                '    @abstractmethod\n    def _create_audio_client(self) -> Audio:\n        """Creates the public audio client sharing this generator runtime."""'
            );
        } else if (isLayer) {
            baseHooks.push(
                `    @abstractmethod\n    def _create_sprite_client(self, layer: int, sprite: int) -> ${clientType('Sprite')}:\n        """Creates the public sprite client for a layer/sprite handle pair."""`,
                `    @abstractmethod\n    def _create_animation_client(self, layer: int, sprite: int) -> ${clientType('Animation')}:\n        """Creates the public animation client for a layer/sprite handle pair."""`,
                `    @abstractmethod\n    def _create_sample_client(self, layer: int, sample: int) -> ${clientType('Sample')}:\n        """Creates the public sample client for a layer/sample handle pair."""`,
                `    @abstractmethod\n    def _create_group_client(self, handle: int) -> ${clientType('Group')}:\n        """Creates the public group client for a child group handle."""`
            );
        } else if (isSample) {
            baseHooks.push(
                '    @abstractmethod\n    def _create_sample_client(self, layer: int, sample: int) -> SampleRuntime:\n        """Creates the public sample client for a layer/sample handle pair."""'
            );
        } else if (valueTag) {
            if (tag === 'StoryboardObjectGenerator') {
                baseHooks.push(
                    '    @abstractmethod\n    def _create_effect_layer_client(self, handle: int) -> EffectLayer:\n        """Creates the public effect-layer client for a layer handle."""'
                );
            }
            baseHooks.push(
                '    def _create_value_client(self, tag: str, value: Any) -> Any:\n        """Wraps an operation result as its public runtime value client."""\n        raise RuntimeError(f"Unsupported runtime value client: {tag}")'
            );
            if (!parent) {
                baseHooks.push(
                    '    @staticmethod\n    def _bind_value(model: Any, value: Any) -> Any:\n        """Coerces the bound runtime value model to a request property model."""\n        if isinstance(value, model):\n            return value\n        data = value.to_dict() if hasattr(value, "to_dict") else value\n        return model.from_dict(data)'
                );
            }
        }
        const propertyAccessors = isSprite
            ? `\n    @property\n    def layer(self) -> int:\n        """The sprite's layer handle."""\n        return self._layer\n\n    @property\n    def sprite(self) -> int:\n        """The sprite's index within its layer."""\n        return self._sprite`
            : isLayer
              ? `\n    @property\n    def handle(self) -> int:\n        """The ${tag === 'Group' ? 'group' : 'layer'} handle."""\n        return self._handle`
              : isSample
                ? `\n    @property\n    def layer(self) -> int:\n        """The sample's layer handle."""\n        return self._layer\n\n    @property\n    def sample(self) -> int:\n        """The sample's index within its layer."""\n        return self._sample`
                : '';
        const baseInheritance = isAnimation
            ? '(Sprite)'
            : isRuntime
              ? valueTag && parent
                  ? `(${parent}Base, ABC)`
                  : '(Disposable, ABC)'
              : parent
                ? `(${parent}Base, ABC)`
                : '(ABC)';
        let baseText: string;
        if (!isRuntime) {
            baseText = `${baseImports.join('\n')}\n\n\nclass ${className}${baseInheritance}:\n    """The stateless osb_client \`${className}\` base client."""${constantsText ? `\n\n${constantsText}` : ''}\n\n${baseConstructor}\n\n${baseMethodsText}\n`;
        } else {
            baseText = `${baseImports.join('\n')}\n\n\nclass ${className}${baseInheritance}:\n    """The osb_client \`${className}\` abstract base client."""\n\n${baseConstructor}${propertyAccessors}\n\n    def close(self) -> None:\n        """Releases this client's native bridge, if it owns one."""\n        if self._client_closed:\n            return\n        self._client_closed = True\n        lease = getattr(self, "_client_lease", None)\n        if lease is not None:\n            lease.close()\n\n    def dispose(self) -> None:\n        """Disposes this client. Alias for :meth:\`close\`."""\n        self.close()\n\n    @property\n    def closed(self) -> bool:\n        """Whether this client has been closed."""\n        return self._client_closed\n\n    def __enter__(self) -> "${className}":\n        """Enters the client context."""\n        return self\n\n    def __exit__(self, *_: object) -> None:\n        """Closes the client on context exit."""\n        self.close()\n\n    @abstractmethod\n    def _client_kind(self) -> str:\n        """The concrete superset client kind."""\n${baseHooks.length ? `\n${baseHooks.join('\n\n')}\n` : ''}\n${baseMethodsText}${tag === 'Sprite' ? `\n\n${pythonSpriteExtras()}` : tag === 'Group' ? `\n\n${pythonGroupExtras()}` : ''}\n`;
        }
        writeFileSync(join(baseOutDir, `${snake(className)}.py`), baseText, 'utf8');

        // ---------------------------------------------------------------------
        // Public superset class.
        // ---------------------------------------------------------------------
        const publicImports = [
            'from __future__ import annotations',
            '',
            ...(isRuntime ? ['from abc import ABC, abstractmethod', ''] : []),
            `from ${apiModulePath(apiTag)} import ${apiTag}API`,
            ...(isAnimation
                ? [
                      `from ${apiModulePath('Animation')} import AnimationAPI`,
                      `from ${apiModulePath('Sprite')} import SpriteAPI`,
                  ]
                : []),
            ...(isRuntime ? ['from osbtk.api_client import ApiClient'] : []),
            'from osbtk.client_support import ClientSessions',
            ...(isRuntime
                ? [
                      ...(tag === 'Generator' ? ['from typing import overload'] : []),
                      'from typing import Any, Optional, Union',
                  ]
                : ['from abc import ABC, abstractmethod', 'from typing import Any']),
            `from ${baseModulePath(tag)} import ${className} as ${className}Base`,
            ...(isAnimation ? [`from ${publicModulePath('Sprite')} import Sprite`] : []),
            ...[...baseClientRefs]
                .sort()
                .filter(name => name !== tag)
                .map(name =>
                    runtimeBound.has(name)
                        ? `from ${publicModulePath(name)} import ${name}, ${name}Impl`
                        : `from ${publicModulePath(name)} import ${name}`
                ),
            ...(tag === 'Generator'
                ? [
                      `from ${publicModulePath('Audio')} import Audio, AudioImpl`,
                      'from osbtk.client.options import GeneratorOptions',
                      'from osbtk.bridge import set_filesystem_context',
                  ]
                : []),
        ];
        const dedupedPublicImports = [...new Set(publicImports)];
        const classDoc = (text: string) => `    """${text.replace(/\s+/g, ' ').trim()}"""`;
        let publicText: string;
        if (!isRuntime) {
            publicText = `${dedupedPublicImports.join('\n')}\n\n\nclass ${className}(${className}Base, ABC):\n${classDoc(
                `The abstract stateless osb_client \`${className}\` client. Call its class methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.`
            )}\n\n    @classmethod\n    def _configuration(cls) -> Any:\n        """Returns the shared stateless native bridge configuration."""\n        return ClientSessions.stateless_configuration()\n\n    @classmethod\n    def _api(cls) -> ${apiTag}API:\n        """Returns the generated \`${apiTag}\` API client bound to the stateless bridge."""\n        return ${apiTag}API(cls._configuration())\n\n    @staticmethod\n    @abstractmethod\n    def _stateless_client_marker() -> None:\n        """Marks this static stateless client as abstract so it cannot be initialized."""\n`;
        } else if (tag === 'Generator') {
            const publicConstructor = `    @overload
    def __init__(self) -> None:
        """Creates a new \`Generator\` client with the default 640x480 resolution. Remember to close or dispose it after use when initialized explicitly."""
        ...

    @overload
    def __init__(self, width: float, height: float = 480.0) -> None:
        """Creates a new \`Generator\` client with the given storyboard resolution. Remember to close or dispose it after use when initialized explicitly."""
        ...

    @overload
    def __init__(self, options: GeneratorOptions) -> None:
        """Creates a new \`Generator\` client using the given options. Remember to close or dispose it after use when initialized explicitly."""
        ...

    def __init__(self, options_or_width: Any = None, height: float = 480.0) -> None:
        """Creates a new \`Generator\` client. Remember to close or dispose it after use when initialized explicitly."""
        if isinstance(options_or_width, (int, float)) and not isinstance(options_or_width, bool):
            options = GeneratorOptions(width=float(options_or_width), height=float(height))
        elif options_or_width is None:
            options = GeneratorOptions()
        elif isinstance(options_or_width, GeneratorOptions):
            options = options_or_width
        else:
            raise TypeError("Generator options must be a GeneratorOptions instance or a width number")
        width = options.width if options.width is not None else 640.0
        height = options.height if options.height is not None else 480.0
        set_filesystem_context(options.filesystem)
        lease = ClientSessions.runtime(options.configuration, width, height)
        super().__init__(lease.api_client, GeneratorAPI(lease.api_client))
        self._configuration = lease.api_client
        self._client_lease = lease`;
            const valueCases = [...runtimeValueTags]
                .sort()
                .map(resultTag => {
                    const module = publicModulePath(resultTag);
                    return `        if tag == "${resultTag}":\n            from ${module} import ${resultTag}Impl\n            return ${resultTag}Impl(self._configuration, value)`;
                })
                .join('\n');
            const publicHooks = [
                '    def _create_layer_client(self, handle: int) -> Layer:\n        """Creates the public layer client for a layer handle."""\n        return LayerImpl(self._configuration, handle)',
                '    def _create_group_client(self, handle: int) -> Group:\n        """Creates the public group client for a layer handle."""\n        return GroupImpl(self._configuration, handle)',
                '    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:\n        """Creates the public sprite client for a layer/sprite handle pair."""\n        return SpriteImpl(self._configuration, layer, sprite)',
                '    def _create_audio_client(self) -> Audio:\n        """Creates the public audio client sharing this generator runtime."""\n        return AudioImpl(self._configuration)',
                `    def _create_value_client(self, tag: str, value: Any) -> Any:\n        """Wraps an operation result as its public runtime value client."""\n${valueCases}\n        raise RuntimeError(f"Unknown runtime value client: {tag}")`,
            ];
            publicText = `${dedupedPublicImports.join('\n')}\n\n\nclass ${className}(${className}Base):\n${classDoc(
                `The osb_client \`Generator\` client. This is the only runtime client initialized explicitly. Remember to close or dispose it after use when you initialize it explicitly.`
            )}\n\n${publicConstructor}\n\n    def _client_kind(self) -> str:\n        """The concrete superset client kind."""\n        return "${tag}"\n\n    @staticmethod\n    def instance_of(value: object) -> bool:\n        """Whether \`value\` is a \`${className}\` client."""\n        return isinstance(value, ${className})\n\n${publicHooks.join('\n\n')}\n`;
        } else {
            const params = isLayer
                ? `configuration: ApiClient, api: ${tag}API, handle: int`
                : isAnimation
                  ? 'configuration: ApiClient, api: AnimationAPI, sprites: SpriteAPI, layer: int, sprite: int'
                  : isSprite
                    ? 'configuration: ApiClient, api: SpriteAPI, layer: int, sprite: int'
                    : isSample
                      ? 'configuration: ApiClient, api: SampleAPI, layer: int, sample: int'
                      : `configuration: ApiClient, api: ${tag}API`;
            const initCall = isAnimation
                ? `AnimationBase.__init__(self, configuration, api, sprites, layer, sprite)`
                : isSprite
                  ? `super().__init__(configuration, api, layer, sprite)`
                  : isSample
                    ? `super().__init__(configuration, api, layer, sample)`
                    : isLayer
                      ? `super().__init__(configuration, api, handle)`
                      : `super().__init__(configuration, api)`;
            const implParams = valueTag
                ? 'configuration: ApiClient, value: Any = None'
                : isLayer
                  ? 'configuration: ApiClient, handle: int'
                  : isAnimation || isSprite
                    ? 'configuration: ApiClient, layer: int, sprite: int'
                    : isSample
                      ? 'configuration: ApiClient, layer: int, sample: int'
                      : 'configuration: ApiClient';
            const implInitCall = valueTag
                ? 'super().__init__(value, configuration)'
                : isAnimation
                  ? 'super().__init__(configuration, AnimationAPI(configuration), SpriteAPI(configuration), layer, sprite)'
                  : isSprite
                    ? 'super().__init__(configuration, SpriteAPI(configuration), layer, sprite)'
                    : isSample
                      ? 'super().__init__(configuration, SampleAPI(configuration), layer, sample)'
                      : isLayer
                        ? `super().__init__(configuration, ${tag}API(configuration), handle)`
                        : `super().__init__(configuration, ${tag}API(configuration))`;
            const publicParams = valueTag
                ? `value: Any = None, configuration: ApiClient | None = None`
                : params;
            const publicInitCall = valueTag
                ? `        if configuration is None and isinstance(value, ApiClient):\n            configuration = value\n            value = None\n        if configuration is None:\n            lease = ClientSessions.runtime(None)\n            configuration = lease.api_client\n        else:\n            lease = None\n        resolved_value = {} if value is None else value\n        super().__init__(configuration, resolved_value, ${tag}API(configuration))\n        self._configuration = configuration\n        self._value = resolved_value\n        self._client_lease = lease`
                : `        lease = ClientSessions.runtime(configuration)\n        ${initCall}\n        self._configuration = lease.api_client\n        self._client_lease = lease`;
            const publicConstructor = `    def __init__(self, ${publicParams}) -> None:\n        """Creates a new \`${className}\` client."""\n${publicInitCall}`;
            const publicHooks: string[] = [];
            if (isLayer) {
                publicHooks.push(
                    '    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:\n        """Creates the public sprite client for a layer/sprite handle pair."""\n        return SpriteImpl(self._configuration, layer, sprite)',
                    '    def _create_animation_client(self, layer: int, sprite: int) -> Animation:\n        """Creates the public animation client for a layer/sprite handle pair."""\n        return AnimationImpl(self._configuration, layer, sprite)',
                    '    def _create_sample_client(self, layer: int, sample: int) -> Sample:\n        """Creates the public sample client for a layer/sample handle pair."""\n        return SampleImpl(self._configuration, layer, sample)',
                    '    def _create_group_client(self, handle: int) -> Group:\n        """Creates the public group client for a child group handle."""\n        return GroupImpl(self._configuration, handle)'
                );
            } else if (isSample) {
                publicHooks.push(
                    '    def _create_sample_client(self, layer: int, sample: int) -> Sample:\n        """Creates the public sample client for a layer/sample handle pair."""\n        return SampleImpl(self._configuration, layer, sample)'
                );
            } else if (valueTag) {
                const valueCases = [...valueResultTags]
                    .sort()
                    .map(resultTag => {
                        if (resultTag === tag)
                            return `        if tag == "${resultTag}":\n            return ${className}Impl(configuration=self._configuration, value=value)`;
                        const module = publicModulePath(resultTag);
                        return `        if tag == "${resultTag}":\n            from ${module} import ${resultTag}Impl\n            return ${resultTag}Impl(self._configuration, value)`;
                    })
                    .join('\n');
                publicHooks.push(
                    `    def _create_value_client(self, tag: str, value: Any) -> Any:\n        """Wraps an operation result as its public runtime value client."""\n${valueCases}\n        raise RuntimeError(f"Unknown runtime value client: {tag}")`
                );
                if (
                    tag === 'StoryboardObjectGenerator' ||
                    ancestorsOf(tag).includes('StoryboardObjectGenerator')
                ) {
                    publicHooks.push(
                        '    def _create_effect_layer_client(self, handle: int) -> EffectLayer:\n        """Creates the public effect-layer client for a layer handle."""\n        return EffectLayerImpl(self._configuration, handle)'
                    );
                }
            }
            const publicInheritance = isAnimation
                ? '(Sprite, AnimationBase)'
                : `(${className}Base)`;
            const valueAccessor = valueTag
                ? '\n\n    @property\n    def value(self) -> Any:\n        """Returns the bound runtime value model."""\n        return self._value'
                : '';
            publicText = `${dedupedPublicImports.join('\n')}\n\n\nclass ${className}${publicInheritance}:\n${classDoc(
                valueTag
                    ? `The osb_client \`${className}\` runtime value client. Initialize it directly or obtain it from the Generator factories.`
                    : `The abstract osb_client \`${className}\` client. Obtain an instance from the Generator or another runtime factory; it cannot be initialized explicitly.`
            )}\n\n${publicConstructor}${valueAccessor}\n\n    def _client_kind(self) -> str:\n        """The concrete superset client kind."""\n        return "${tag}"${valueTag ? '' : '\n\n    @staticmethod\n    @abstractmethod\n    def _runtime_client_marker() -> None:\n        """Marks this runtime client as abstract so it cannot be initialized explicitly."""'}\n\n    @staticmethod\n    def instance_of(value: object) -> bool:\n        """Whether \`value\` is a \`${className}\` client."""\n        return isinstance(value, ${className}Base)${publicHooks.length ? `\n\n${publicHooks.join('\n\n')}` : ''}\n\n\nclass ${className}Impl(${className}):\n    """Internal concrete \`${className}\` implementation returned by the runtime factories."""\n\n    def __init__(self, ${implParams}) -> None:\n        """Creates a concrete \`${className}\` implementation sharing the runtime configuration."""\n        ${implInitCall}${valueTag ? '' : '\n\n    @staticmethod\n    def _runtime_client_marker() -> None:\n        """Concrete implementation of the runtime client marker."""\n        return None'}\n`;
        }
        writeFileSync(join(outDir, `${snake(className)}.py`), publicText, 'utf8');
        sections[section].push(className);
    }
    for (const [section, tags] of Object.entries(sections)) {
        writeFileSync(
            join(dir, section, '__init__.py'),
            `${tags
                .map(tag => `from ${publicModulePath(tag)} import ${tag}`)
                .join('\n')}\n\n__all__ = [${tags.map(tag => `"${tag}"`).join(', ')}]\n`,
            'utf8'
        );
    }
    writeFileSync(
        join(dir, '__init__.py'),
        `${Object.entries(sections)
            .map(([section, tags]) => `from .${section} import ${tags.join(', ')}`)
            .join('\n')}\n\n__all__ = [${Object.values(sections)
            .flat()
            .map(tag => `"${tag}"`)
            .join(', ')}]\n`,
        'utf8'
    );
}

export function emitPythonClient(): void {
    emitPython(readContract());
}
