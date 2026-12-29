import { mkdirSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { clientSegments, tagSection } from '../layout';
import { targets } from '../shared';
import {
    allRequestProperties,
    clientName,
    osbClientResultInfo,
    clear,
    isBindingProperty,
    isValueTag,
    valueRequestBinding,
    valueBindingKeys,
    valueModelName,
    runtimeValueTags,
    ancestorsOf,
    operationSummary,
    optionFor,
    optionsDescription,
    orderedProperties,
    overloadSets,
    restParamName,
    ownOperations,
    parameterDescription,
    parentOf,
    syntheticClientTags,
    commandValueNames,
    pascal,
    readContract,
    refName,
    requestModelGenerated,
    runtimeTags,
    tagConstants,
} from './shared';
import type { Contract, Operation, OptionModel, TagConstant } from './shared';

function csharpType(
    property: { name: string; property: any; required: boolean },
    contract: Contract,
    qualified = false
): string {
    const inner =
        property.property.oneOf?.find((part: any) => part.type !== 'null') ?? property.property;
    const types = Array.isArray(inner.type)
        ? inner.type.filter((type: string) => type !== 'null')
        : [inner.type];
    const nullable =
        (Array.isArray(inner.type) && inner.type.includes('null')) ||
        Boolean(property.property.oneOf?.some((part: any) => part.type === 'null'));
    if (inner.$ref) {
        const name = refName(inner)!;
        const type = qualified ? `Model.${name}` : name;
        const isEnum = Array.isArray(contract.schemas[name]?.enum);
        // An optional enum must be nullable: its zero value is no enum member, and the
        // server only fills its default when the field is left out.
        return isEnum && (nullable || !property.required) ? `${type}?` : type;
    }
    if (types.includes('array')) {
        // The generated models type `int64` items as `long`; lists do not widen.
        const items = (inner.items ?? {}) as { type?: string | string[]; format?: string };
        if (items.format === 'int64' && [items.type].flat().includes('integer')) {
            return 'List<long>';
        }
        const item = csharpType(
            { name: property.name, property: inner.items ?? {}, required: true },
            contract,
            qualified
        );
        return `List<${item}>`;
    }
    if (inner.additionalProperties) {
        return `Dictionary<string, ${csharpType(
            { name: property.name, property: inner.additionalProperties ?? {}, required: true },
            contract,
            qualified
        )}>`;
    }
    switch (types[0]) {
        case 'integer':
            return nullable ? 'int?' : 'int';
        case 'number':
            return nullable ? 'double?' : 'double';
        case 'boolean':
            return nullable ? 'bool?' : 'bool';
        case 'string':
            return 'string';
        case 'object':
            return 'object';
        default:
            return 'object';
    }
}

function xml(text: string | undefined, indent = '    '): string {
    if (!text) return '';
    const body = text
        .replaceAll('&', '&amp;')
        .replaceAll('<', '&lt;')
        .replaceAll('>', '&gt;')
        .split('\n')
        .map(line => `${indent}/// ${line}`.trimEnd())
        .join('\n');
    return `${indent}/// <summary>\n${body}\n${indent}/// </summary>\n`;
}

/** A method XML-doc block with the summary, parameter docs and return doc. */
function xmlMethodDoc(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    params: { name: string; description: string }[],
    hasReturn: boolean
): string {
    const escape = (text: string) =>
        text
            .replace(/\s+/g, ' ')
            .trim()
            .replaceAll('&', '&amp;')
            .replaceAll('<', '&lt;')
            .replaceAll('>', '&gt;');
    const lines = [
        '    /// <summary>',
        `    /// ${escape(operationSummary(tag, op, option))}`,
        '    /// </summary>',
    ];
    for (const param of params) {
        lines.push(`    /// <param name="${param.name}">${escape(param.description)}</param>`);
    }
    if (hasReturn && op.responseDescription) {
        lines.push(`    /// <returns>${escape(op.responseDescription)}</returns>`);
    }
    return `${lines.join('\n')}\n`;
}

/**
 * The initializer for an optional non-nullable `bool`/`int`/`double` option with a
 * spec default. The wrappers always send these fields, so without it an unset
 * option would send the type's zero value (`HardwareAcceleration = false` turned
 * the GPU off) instead of letting the default apply.
 */
function csharpDefault(type: string, property: { required: boolean; schema: any }): string {
    if (property.required) {
        return '';
    }
    const value = property.schema?.default;
    if (type === 'bool' && typeof value === 'boolean') {
        return value ? ' = true;' : '';
    }
    if ((type === 'int' || type === 'double') && typeof value === 'number' && value !== 0) {
        return ` = ${value};`;
    }
    return '';
}

function emitCSharpOptions(dir: string, contract: Contract): void {
    const classes = [...contract.options.values()]
        .filter(option => option.properties.length > 0)
        .map(option => {
            const properties = option.properties
                .map(property => {
                    const type = csharpType(
                        {
                            name: property.name,
                            property: property.schema,
                            required: property.required,
                        },
                        contract
                    );
                    const description = property.description || `The \`${property.name}\` value.`;
                    return `${xml(description)}    public ${type} ${pascal(property.name)} { get; set; }${csharpDefault(type, property)}`;
                })
                .join('\n\n');
            const order = orderedProperties(option);
            const requiredCount = order.filter(property => property.required).length;
            const constructors: string[] = [
                `${xml(`Initializes a new instance of ${option.name}.`)}    public ${option.name}() { }`,
            ];
            for (let arity = Math.max(requiredCount, 1); arity <= order.length; arity++) {
                const subset = order.slice(0, arity);
                const parameters = subset
                    .map(property => {
                        const type = csharpType(
                            {
                                name: property.name,
                                property: property.schema,
                                required: property.required,
                            },
                            contract
                        );
                        return `${type} ${pascal(property.name)}`;
                    })
                    .join(', ');
                const assignments = subset
                    .map(
                        property =>
                            `        this.${pascal(property.name)} = ${pascal(property.name)};`
                    )
                    .join('\n');
                constructors.push(
                    `${xml(`Initializes a new instance of ${option.name} with positional values.`)}    public ${option.name}(${parameters})\n    {\n${assignments}\n    }`
                );
            }
            const description = option.description || `Options for the ${option.name}.`;
            const modifier = option.source === 'GeneratorContextRequest' ? 'class' : 'sealed class';
            return `${xml(description, '')}public ${modifier} ${option.name}\n{\n${properties}\n\n${constructors.join('\n\n')}\n}`;
        })
        .join('\n\n');
    const customClasses = `/// <summary>
/// Global options for a Generator runtime.
/// </summary>
public sealed class GeneratorOptions : GeneratorContextOptions
{
    /// <summary>Creates generator options with the default resolution.</summary>
    public GeneratorOptions()
    {
    }

    /// <summary>Creates generator options with the given width and height in pixels.</summary>
    public GeneratorOptions(double width, double height)
    {
        Width = width;
        Height = height;
    }

    /// <summary>Creates generator options with the given width and the default height.</summary>
    public GeneratorOptions(double width)
        : this(width, 480)
    {
    }

    /// <summary>The client configuration used to execute generated API requests.</summary>
    public Configuration Configuration { get; set; }
}`;
    const text = `#nullable disable\nusing System;\nusing System.Collections.Generic;\nusing tochiRes.osbTK.Model;\n\nnamespace tochiRes.osbTK.Client;\n\n${classes}\n\n${customClasses}\n`;
    writeFileSync(join(dir, 'Options.cs'), text, 'utf8');
}

function csharpRequest(
    tag: string,
    source: string,
    contract: Contract,
    valueExpr?: string
): string {
    if (!requestModelGenerated(contract, source)) return 'new { }';
    const spriteBound = tag === 'Sprite' || tag === 'Animation';
    const binding = isValueTag(tag) ? valueRequestBinding(tag, source, contract) : undefined;
    const bindingKeys = valueBindingKeys(source, contract);
    const properties = allRequestProperties(source, contract).map(property => {
        if (bindingKeys.has(property.name)) {
            if (property.name !== binding) return 'null';
            const type = csharpType(
                { name: property.name, property: property.property, required: property.required },
                contract,
                true
            );
            return valueExpr === 'this.RawValue'
                ? `BindModel<${type}>(this.RawValue)`
                : `(${type})(object)${valueExpr ?? 'null'}`;
        }
        if (isBindingProperty(property.name, property.property)) {
            if (property.name === 'layerHandle')
                return tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer'
                    ? 'this.handle'
                    : 'null';
            if (property.name === 'sprite') return spriteBound ? 'this.sprite' : 'sprite';
            if (property.name === 'sample') return tag === 'Sample' ? 'this.sample' : 'sample';
            return spriteBound || tag === 'Sample' ? 'this.layer' : 'this.handle';
        }
        return `options.${pascal(property.name)}`;
    });
    // Named arguments: models composed with `allOf` order their constructor
    // parameters parent-first, so positional order cannot be assumed.
    const names = allRequestProperties(source, contract).map(property =>
        csharpCtorParameter(property.name)
    );
    return `new Model.${source}(${properties.map((value, index) => `${names[index]}: ${value}`).join(', ')})`;
}

/** C# reserved words that must be escaped with `@` when used as identifiers. */
const csharpKeywords = new Set([
    'base',
    'bool',
    'byte',
    'case',
    'char',
    'checked',
    'class',
    'const',
    'decimal',
    'default',
    'delegate',
    'do',
    'double',
    'else',
    'enum',
    'event',
    'explicit',
    'extern',
    'false',
    'finally',
    'fixed',
    'float',
    'for',
    'foreach',
    'goto',
    'if',
    'implicit',
    'in',
    'int',
    'interface',
    'internal',
    'is',
    'lock',
    'long',
    'namespace',
    'new',
    'null',
    'object',
    'operator',
    'out',
    'override',
    'params',
    'private',
    'protected',
    'public',
    'readonly',
    'ref',
    'return',
    'sbyte',
    'sealed',
    'short',
    'sizeof',
    'static',
    'string',
    'struct',
    'switch',
    'this',
    'throw',
    'true',
    'try',
    'typeof',
    'uint',
    'ulong',
    'unchecked',
    'unsafe',
    'ushort',
    'using',
    'virtual',
    'void',
    'volatile',
    'while',
]);

/** The camelCase C# method parameter name for a wire property (keywords escaped). */
export function csharpParameterName(name: string): string {
    const camel = name.charAt(0).toLowerCase() + name.slice(1);
    return csharpKeywords.has(camel) ? `@${camel}` : camel;
}

/** The openapi-generator C# constructor parameter name for a wire property. */
function csharpCtorParameter(name: string): string {
    const camel = name.charAt(0).toLowerCase() + name.slice(1);
    // openapi-generator prefixes C# keywords and a few of its own reserved names.
    return csharpKeywords.has(camel) ||
        ['configuration', 'environment', 'parameter', 'version'].includes(camel)
        ? `var${pascal(camel)}`
        : camel;
}

/** The typed command helpers on the OsbClient `Sprite` client (the three shapes). */
function csharpSpriteExtras(typeName = 'Sprite'): string {
    const doc = (summary: string) => `    /// <summary>\n    /// ${summary}\n    /// </summary>\n`;
    const kindEnum = (kind: string) => kind.charAt(0).toUpperCase() + kind.slice(1);
    const scalarRaw = (name: string, kind: string) => {
        const d = doc(`Adds a \`${kind}\` command with scalar start/end values.`);
        const k = kindEnum(kind);
        return `${d}    public ${typeName} ${name}(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.${k}, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

${d}    public ${typeName} ${name}(double[] easing, double startTime, double endTime, double start, double end) =>
        ${name}(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

${d}    public ${typeName} ${name}(double startTime, double endTime, double start, double end) =>
        ${name}(Model.OsbEasing.None, startTime, endTime, start, end);

${d}    public ${typeName} ${name}(double time, double value) =>
        ${name}(Model.OsbEasing.None, time, time, value, value);`;
    };
    const scalar = (name: string, kind: string) =>
        csharpRenameCommandParams(scalarRaw(name, kind), name);
    const vectorRaw = (name: string, kind: string) => {
        const d = doc(`Adds a \`${kind}\` command with vector start/end values.`);
        const k = kindEnum(kind);
        return `${d}    public ${typeName} ${name}(Model.EasingValue easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.${k}, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

${d}    public ${typeName} ${name}(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        ${name}(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

${d}    public ${typeName} ${name}(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ${name}(Model.OsbEasing.None, startTime, endTime, start, end);

${d}    public ${typeName} ${name}(double time, Vector2 value) =>
        ${name}(Model.OsbEasing.None, time, time, value, value);`;
    };
    const vector = (name: string, kind: string) =>
        csharpRenameCommandParams(vectorRaw(name, kind), name);
    const colorRaw = (name: string, kind: string) => {
        const d = doc(`Adds a \`${kind}\` command with color start/end values.`);
        const k = kindEnum(kind);
        return `${d}    public ${typeName} ${name}(Model.EasingValue easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.${k}, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

${d}    public ${typeName} ${name}(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        ${name}(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

${d}    public ${typeName} ${name}(double startTime, double endTime, Color4 start, Color4 end) =>
        ${name}(Model.OsbEasing.None, startTime, endTime, start, end);

${d}    public ${typeName} ${name}(double time, Color4 value) =>
        ${name}(Model.OsbEasing.None, time, time, value, value);`;
    };
    const color = (name: string, kind: string) =>
        csharpRenameCommandParams(colorRaw(name, kind), name);
    const parameter = (name: string, parameter: string) => {
        const d = doc(`Adds a \`${parameter}\` parameter command.`);
        return `${d}    public ${typeName} ${name}(double startTime, double endTime)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = Model.OsbEasing.None, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.${parameter} });
        return this;
    }

${d}    public ${typeName} ${name}(double time) =>
        ${name}(time, time);`;
    };
    const axisCommandRaw = (name: string, kind: string, axis: 'x' | 'y', other: number) => {
        const d = doc(`Adds a \`${kind}\` command on the ${axis.toUpperCase()} axis.`);
        const point = (value: string) =>
            `new Vector2(${axis === 'x' ? value : String(other)}, ${axis === 'y' ? value : String(other)})`;
        const k = kindEnum(kind);
        return `${d}    public ${typeName} ${name}(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.${k}, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(${point('start')}), End = Model.CommandValue.FromVector2(${point('end')}) });
        return this;
    }

${d}    public ${typeName} ${name}(double startTime, double endTime, double start, double end) =>
        ${name}(Model.OsbEasing.None, startTime, endTime, start, end);

${d}    public ${typeName} ${name}(double time, double value) =>
        ${name}(Model.OsbEasing.None, time, time, value, value);`;
    };
    const axisCommand = (name: string, kind: string, axis: 'x' | 'y', other: number) =>
        csharpRenameCommandParams(axisCommandRaw(name, kind, axis, other), name);
    const getter = (signature: string, summary: string, body: string) =>
        `${doc(summary)}    public ${signature} => ${body};`;
    return [
        scalar('MoveX', 'moveX'),
        scalar('MoveY', 'moveY'),
        scalar('Scale', 'scale'),
        scalar('ScaleX', 'scale'),
        scalar('ScaleY', 'scale'),
        scalar('Rotate', 'rotate'),
        scalar('RotateX', 'rotate'),
        scalar('RotateY', 'rotate'),
        scalar('Fade', 'fade'),
        vector('Move', 'move'),
        vector('ScaleVec', 'scaleVec'),
        axisCommand('AnchorX', 'anchor', 'x', 0),
        axisCommand('AnchorY', 'anchor', 'y', 0),
        vector('Anchor', 'anchor'),
        color('Color', 'color'),
        color('ColorHsb', 'colorHsb'),
        parameter('Additive', 'Additive'),
        parameter('FlipH', 'FlipHorizontal'),
        parameter('FlipV', 'FlipVertical'),
        `${doc('Adds a parameter command with an explicit parameter kind.')}    public ${typeName} Parameter(Model.EasingValue easing, double startTime, double endTime, ParameterType parameter)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = parameter });
        return this;
    }

    /// <summary>
    /// Creates a cubic-bezier easing from [x1, y1, x2, y2].
    /// </summary>
    private static Model.CubicBezierEasing CubicBezierEasingFromPoints(double[] points)
    {
        if (points.Length != 4) throw new ArgumentException("Cubic-bezier easing needs four control points", nameof(points));
        return new Model.CubicBezierEasing(points[0], points[1], points[2], points[3]);
    }`,
        getter(
            'Model.Vector2 PositionAt(double time)',
            'The sprite position at `time`.',
            'StateAt(time).Position'
        ),
        getter(
            'double PositionXAt(double time)',
            'The sprite X position at `time`.',
            'StateAt(time).Position.X'
        ),
        getter(
            'double PositionYAt(double time)',
            'The sprite Y position at `time`.',
            'StateAt(time).Position.Y'
        ),
        getter(
            'Model.Vector2 ScaleAt(double time)',
            'The sprite scale at `time`.',
            'StateAt(time).Scale'
        ),
        getter(
            'double ScaleXAt(double time)',
            'The sprite X scale at `time`.',
            'StateAt(time).Scale.X'
        ),
        getter(
            'double ScaleYAt(double time)',
            'The sprite Y scale at `time`.',
            'StateAt(time).Scale.Y'
        ),
        getter(
            'double RotationAt(double time)',
            'The sprite rotation at `time` in radians.',
            'StateAt(time).Rotation'
        ),
        getter(
            'double RotationXAt(double time)',
            'The sprite rotation at `time` in radians.',
            'StateAt(time).Rotation'
        ),
        getter(
            'double RotationYAt(double time)',
            'The sprite rotation at `time` in radians.',
            'StateAt(time).Rotation'
        ),
        getter(
            'double OpacityAt(double time)',
            'The sprite opacity at `time`.',
            'StateAt(time).Opacity'
        ),
        getter(
            'Model.Color4 ColorAt(double time)',
            'The sprite color at `time`.',
            'StateAt(time).Color'
        ),
        getter(
            'Model.Vector2 AnchorAt(double time)',
            'The sprite origin anchor offset at `time`.',
            'StateAt(time).Anchor'
        ),
        getter(
            'double AnchorXAt(double time)',
            'The sprite X anchor offset at `time`.',
            'StateAt(time).Anchor.X'
        ),
        getter(
            'double AnchorYAt(double time)',
            'The sprite Y anchor offset at `time`.',
            'StateAt(time).Anchor.Y'
        ),
        getter(
            `${typeName} SetAnchor(Model.Vector2 anchor)`,
            'Sets the sprite origin anchor offset from time zero.',
            'Anchor(0, anchor)'
        ),
        getter(
            'bool AdditiveAt(double time)',
            'Whether the sprite is additive at `time`.',
            'StateAt(time).Additive'
        ),
        getter(
            'bool FlipHAt(double time)',
            'Whether the sprite is horizontally flipped at `time`.',
            'StateAt(time).FlipH'
        ),
        getter(
            'bool FlipVAt(double time)',
            'Whether the sprite is vertically flipped at `time`.',
            'StateAt(time).FlipV'
        ),
    ].join('\n\n');
}

/** The typed command helpers on the OsbClient `Group` client. */
function csharpGroupExtras(): string {
    return csharpSpriteExtras('Group')
        .replaceAll('sprite', 'group')
        .replaceAll('CommandOptions', 'GroupCommandOptions');
}

const csharpGeneratorGetterNames = new Set([
    'getWorld',
    'getGroup',
    'getNode',
    'getNode2d',
    'getNode3d',
    'getScene',
    'getCamera',
    'getCamera2d',
    'getCamera3d',
    'getObject2d',
    'getObject3d',
    'getSprite2d',
    'getSprite3d',
    'getLine2d',
    'getLine3d',
    'getTriangle2d',
    'getTriangle3d',
    'getMesh2d',
    'getMesh3d',
    'getAnimation2d',
    'getAnimation3d',
    'getControlPoint',
]);

function csharpGeneratorGetterMethod(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    clientType: (name: string) => string = name => name
): string | undefined {
    if (tag !== 'Generator') return undefined;
    if (
        op.name !== 'getLayer' &&
        op.name !== 'createGroup' &&
        !csharpGeneratorGetterNames.has(op.name)
    )
        return undefined;
    const method = pascal(op.name);
    const result = csharpResult(tag, op.name, op, clientType);
    const docs = (params: { name: string; description: string }[]) =>
        xmlMethodDoc(tag, op, option, params, result !== 'void');
    const nameParam = { name: 'Name', description: 'The layer name.' };
    const indexParam = { name: 'Index', description: 'The index to look up.' };
    const layerParam = {
        name: 'OsbLayer',
        description:
            'The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.',
    };
    if (op.name === 'getLayer' || op.name === 'createGroup') {
        if (!option) return undefined;
        const isGroup = op.name === 'createGroup';
        const resultBody = isGroup
            ? `        var handle = api.GetLayer(new Model.LayerHandleRequest { Index = options.Index, Name = options.Name, OsbLayer = options.OsbLayer });
        var created = api.CreateGroup(new Model.LayerHandleRequest { Index = options.Index, Name = options.Name, OsbLayer = options.OsbLayer, LayerHandle = handle.Layer });
        return CreateGroupClient(created.Layer);`
            : `        var handle = api.GetLayer(new Model.LayerHandleRequest { Index = options.Index, Name = options.Name, OsbLayer = options.OsbLayer });
        return CreateLayerClient(handle.Layer);`;
        return [
            `${docs([nameParam])}    public ${result} ${method}(string Name) =>
        this.${method}(new LayerHandleOptions { Name = Name });`,
            `${docs([nameParam, layerParam])}    public ${result} ${method}(string Name, Model.OsbLayer? OsbLayer) =>
        this.${method}(new LayerHandleOptions { Name = Name, OsbLayer = OsbLayer });`,
            `${docs([indexParam])}    public ${result} ${method}(int Index) =>
        this.${method}(new LayerHandleOptions { Index = Index });`,
            `${docs([indexParam, layerParam])}    public ${result} ${method}(int Index, Model.OsbLayer? OsbLayer) =>
        this.${method}(new LayerHandleOptions { Index = Index, OsbLayer = OsbLayer });`,
            ...(isGroup
                ? [
                      `${docs([{ name: 'layer', description: 'An existing Layer client.' }])}    public ${result} ${method}(LayerRuntime layer)
    {
        var handle = api.CreateGroup(new Model.LayerHandleRequest { LayerHandle = layer.Handle });
        return CreateGroupClient(handle.Layer);
    }`,
                  ]
                : []),
            `${docs([{ name: 'options', description: optionsDescription(option) }])}    public ${result} ${method}(LayerHandleOptions options)
    {
${resultBody}
    }`,
        ].join('\n\n');
    }
    const noun = op.name.slice(3);
    const info = osbClientResultInfo(tag, op);
    const lookup = (
        paramName: string,
        paramType: string,
        field: 'Index' | 'Name',
        docText: string
    ) => {
        const call = `api.${method}(new Model.GeneratorObjectRequest { ${field} = ${paramName} })`;
        if (op.name === 'getGroup') {
            return `${docs([{ name: paramName, description: docText }])}    public ${result} ${method}(${paramType} ${paramName})
    {
        var handle = ${call};
        return CreateGroupClient(handle.Layer);
    }`;
        }
        if (info.kind === 'valueClient') {
            return `${docs([{ name: paramName, description: docText }])}    public ${result} ${method}(${paramType} ${paramName}) => (${result})CreateValueClient("${info.raw}", ${call});`;
        }
        if (info.kind === 'sceneCameraClient') {
            return `${docs([{ name: paramName, description: docText }])}    public object ${method}(${paramType} ${paramName}) { var value = ${call}; return value.Camera2d is not null ? CreateValueClient("Camera2d", value.Camera2d) : CreateValueClient("Camera3d", (object)value.Camera3d ?? value); }`;
        }
        return `${docs([{ name: paramName, description: docText }])}    public ${result} ${method}(${paramType} ${paramName}) => ${call};`;
    };
    return [
        ...(op.name === 'getWorld'
            ? [
                  info.kind === 'valueClient'
                      ? `${docs([])}    public ${result} ${method}() => (${result})CreateValueClient("${info.raw}", api.${method}(new Model.GeneratorObjectRequest { }));`
                      : `${docs([])}    public ${result} ${method}() => api.${method}(new Model.GeneratorObjectRequest { });`,
              ]
            : []),
        lookup('Index', 'int', 'Index', `The ${noun} index to look up.`),
        lookup('Name', 'string', 'Name', `The ${noun} name to look up.`),
    ].join('\n\n');
}
function csharpConstantLiteral(constant: TagConstant): string {
    if (constant.kind === 'vector2') {
        return `new Model.Vector2(${constant.value.x}, ${constant.value.y})`;
    }
    if (constant.kind === 'box2') {
        const min = constant.value.min;
        const max = constant.value.max;
        return `new Model.Box2(new Model.Vector2(${min.x}, ${min.y}), new Model.Vector2(${max.x}, ${max.y}))`;
    }
    return String(constant.value);
}

function csharpConstants(constants: TagConstant[]): string {
    return constants
        .map(constant => {
            const type =
                constant.kind === 'vector2'
                    ? 'Model.Vector2'
                    : constant.kind === 'box2'
                      ? 'Model.Box2'
                      : 'double';
            const summary =
                constant.description ?? `The ${constant.name} osu! storyboard convention value.`;
            return `${xml(summary, '    ')}    public static readonly ${type} ${constant.name} = ${csharpConstantLiteral(constant)};`;
        })
        .join('\n\n');
}

/** A default wire model expression for a runtime value client constructor. */
function csharpDefaultValueModel(tag: string): string {
    const model = valueModelName(tag);
    if (model === 'Scene3d') {
        return 'new Model.Scene3d(nodes: new global::System.Collections.Generic.List<Model.Node3d>())';
    }
    if (tag === 'Beatmap') {
        return 'new Model.Beatmap(artist: string.Empty, audioFilename: string.Empty, bookmarks: new global::System.Collections.Generic.List<double>(), breaks: new global::System.Collections.Generic.List<Model.BeatmapBreak>(), comboColors: new global::System.Collections.Generic.List<Model.Color4>(), creator: string.Empty, hitObjects: new global::System.Collections.Generic.List<Model.HitObject>(), timingPoints: new global::System.Collections.Generic.List<Model.ControlPoint>(), title: string.Empty, varVersion: string.Empty)';
    }
    return `new Model.${model}()`;
}

function emitCSharp(contract: Contract): void {
    const dir = join(targets.csharp, '..', 'Client');
    clear(dir);
    emitCSharpOptions(dir, contract);
    const runtimeBound = runtimeTags(contract);
    const apiCtor = (name: string) =>
        `new ${name}(lease.Transport, lease.Transport, lease.Configuration)`;
    const allTags = [...new Set([...contract.operations.keys(), ...syntheticClientTags])].sort();
    for (const tag of allTags) {
        const synthetic = (syntheticClientTags as readonly string[]).includes(tag);
        const className = clientName(tag);
        const isRuntime = runtimeBound.has(tag);
        const operations = ownOperations(contract, tag);
        const parent = parentOf(tag);
        const apiTag = synthetic ? (parent ?? tag) : tag;
        const isLayer = tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer';
        const isSprite = tag === 'Sprite';
        const isAnimation = tag === 'Animation';
        const isSample = tag === 'Sample';
        const bound = isLayer || isSprite || isAnimation || isSample;
        const apiField = tag === 'Animation' ? 'animationApi' : 'api';
        const section = tagSection(tag, isRuntime);
        const folderSegments = clientSegments(tag, contract).map(pascal);
        const outDir = join(dir, ...folderSegments);
        const baseOutDir = join(dir, 'Base', ...folderSegments);
        mkdirSync(outDir, { recursive: true });
        mkdirSync(baseOutDir, { recursive: true });
        const baseClientRefs = new Set<string>();
        const addClientRef = (name: string) => baseClientRefs.add(name);
        if (tag === 'Generator') {
            addClientRef('Layer');
            addClientRef('Group');
            addClientRef('Sprite');
            addClientRef('Audio');
        }
        if (isLayer) {
            addClientRef(tag);
            addClientRef('Sprite');
            addClientRef('Animation');
            addClientRef('Sample');
            addClientRef('Group');
        }
        if (isSprite) addClientRef('Sprite');
        if (isSample) addClientRef('Sample');
        for (const op of operations) {
            const info = osbClientResultInfo(tag, op);
            if (info.kind === 'sprite' || info.kind === 'spriteClient') addClientRef('Sprite');
            if (info.kind === 'animation') addClientRef('Animation');
            if (info.kind === 'sample') addClientRef('Sample');
            if (info.kind === 'layerObject' || info.kind === 'layerClient') addClientRef('Layer');
            if (info.kind === 'groupObject' || info.kind === 'groupClient') addClientRef('Group');
            if (info.kind === 'effectLayerClient') addClientRef('EffectLayer');
            if (info.kind === 'valueClient' && info.raw) addClientRef(info.raw);
        }
        const clientType = (name: string) => `${name}Runtime`;
        const valueTagEarly = isValueTag(tag);
        const valueResultTags = new Set<string>();
        if (valueTagEarly) valueResultTags.add(tag);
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
        const valueApi = valueTagEarly
            ? `(new ${tag}API(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration))`
            : apiField;

        // ---------------------------------------------------------------------
        // Abstract generated base/subset class (not part of the public barrels).
        // ---------------------------------------------------------------------
        const baseMethods = operations
            .map(op => {
                const option = optionFor(contract, op);
                const getter = csharpGeneratorGetterMethod(tag, op, option, clientType);
                if (getter) return getter;
                const hasOptions = (option?.properties.length ?? 0) > 0;
                let args = '';
                let call = '';
                if (isLayer && op.body === 'HandleRequest') {
                    args = 'int sprite';
                    call = csharpRequest(tag, op.body, contract);
                } else if (option) {
                    args = hasOptions ? `${option.name} options` : '';
                    call = csharpRequest(
                        tag,
                        option.source,
                        contract,
                        valueTagEarly ? 'this.RawValue' : undefined
                    );
                } else if (bound && op.body === 'HandleRequest') {
                    call = csharpRequest(tag, 'HandleRequest', contract);
                }
                const result = csharpResult(tag, op.name, op, clientType);
                const method = pascal(op.name);
                const apiMethod =
                    op.name === 'new'
                        ? 'CallNew'
                        : op.name === 'parameter'
                          ? 'CallParameter'
                          : method;
                const info = osbClientResultInfo(tag, op);
                const selfType = clientType(tag);
                const hidesParent =
                    isRuntime &&
                    parent &&
                    ancestorsOf(tag).some(ancestor =>
                        (contract.operations.get(ancestor) ?? []).some(
                            ancestorOp => ancestorOp.name === op.name && ancestorOp.body === op.body
                        )
                    );
                let text: string;
                if (isLayer && osbClientResultInfo(tag, op).kind === 'sprite') {
                    text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${valueApi}.${apiMethod}(${call});\n        return CreateSpriteClient(handle.Layer, handle.Sprite);\n    }`;
                } else if (isLayer && osbClientResultInfo(tag, op).kind === 'animation') {
                    text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${valueApi}.${apiMethod}(${call});\n        return CreateAnimationClient(handle.Layer, handle.Sprite);\n    }`;
                } else if (isLayer && osbClientResultInfo(tag, op).kind === 'sample') {
                    text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${valueApi}.${apiMethod}(${call});\n        return CreateSampleClient(handle.Layer, handle.Sample);\n    }`;
                } else if (isSample && op.name === 'create') {
                    text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${valueApi}.${apiMethod}(${call});\n        return CreateSampleClient(handle.Layer, handle.Sample);\n    }`;
                } else if (isLayer && osbClientResultInfo(tag, op).kind === 'groupObject') {
                    text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${valueApi}.${apiMethod}(${call});\n        return CreateGroupClient(handle.Layer);\n    }`;
                } else if (tag === 'Generator' && info.kind === 'groupClient') {
                    text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${valueApi}.${apiMethod}(${call});\n        return CreateGroupClient(handle.Layer);\n    }`;
                } else if (tag === 'Generator' && info.kind === 'audioClient') {
                    text = `    public ${result} ${method}(${args})\n    {\n        ${valueApi}.${apiMethod}(${call});\n        return CreateAudioClient();\n    }`;
                } else if (
                    tag === 'Generator' &&
                    (info.kind === 'layerClient' || info.kind === 'spriteClient')
                ) {
                    const value =
                        info.kind === 'layerClient'
                            ? 'return CreateLayerClient(handle.Layer);'
                            : 'return CreateSpriteClient(handle.Layer, handle.Sprite);';
                    text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${valueApi}.${apiMethod}(${call});\n        ${value}\n    }`;
                } else if (info.kind === 'void' && isSprite) {
                    text = `    public ${selfType} ${method}(${args})\n    {\n        ${valueApi}.${apiMethod}(${call});\n        return this is ${selfType} self ? self : ${selfType}.CreateClient(ClientConfiguration, layer, sprite);\n    }`;
                } else if (info.kind === 'void' && isLayer) {
                    text = `    public ${selfType} ${method}(${args})\n    {\n        ${valueApi}.${apiMethod}(${call});\n        return (${selfType})this;\n    }`;
                } else if (info.kind === 'void') {
                    text = `    public void ${method}(${args})\n    {\n        ${valueApi}.${apiMethod}(${call});\n    }`;
                } else if (info.kind === 'effectLayerClient') {
                    text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${valueApi}.${apiMethod}(${call});\n        return CreateEffectLayerClient(handle.Layer);\n    }`;
                } else if (info.kind === 'valueClient') {
                    text = `    public ${result} ${method}(${args}) => (${result})CreateValueClient("${info.raw}", ${valueApi}.${apiMethod}(${call}));`;
                } else if (info.kind === 'sceneCameraClient') {
                    text = `    public object ${method}(${args}) { var value = ${valueApi}.${apiMethod}(${call}); return value.Camera2d is not null ? CreateValueClient("Camera2d", value.Camera2d) : CreateValueClient("Camera3d", (object)value.Camera3d ?? value); }`;
                } else {
                    const hide = tag === 'Animation' && op.name === 'info' ? 'new ' : '';
                    // Effect scripts override `Generate()`: the parameterless form is the
                    // virtual one (the parameterless overload when the operation has options).
                    const virtual =
                        tag === 'Generator' &&
                        op.name === 'generate' &&
                        !(option && option.properties.length > 0)
                            ? 'virtual '
                            : '';
                    const access = info.property
                        ? `.${info.property === 'version' ? 'VarVersion' : pascal(info.property)}`
                        : '';
                    text = `    public ${hide}${virtual}${result} ${method}(${args}) => ${valueApi}.${apiMethod}(${call})${access};`;
                }
                const overload =
                    op.name !== 'configure' && option && option.properties.length > 0
                        ? orderedProperties(option)
                        : [];
                const overloadResult =
                    result === 'void' && isSprite
                        ? selfType
                        : result === 'void' && isLayer
                          ? selfType
                          : result;
                const overloads: string[] = [];
                if (overload.length) {
                    for (const set of overloadSets(op, option!)) {
                        const parameters = set
                            .map(param => {
                                const type = csharpType(
                                    {
                                        name: param.property.name,
                                        property: param.property.schema,
                                        required: param.property.required,
                                    },
                                    contract,
                                    true
                                );
                                return `${type} ${csharpParameterName(param.name)}`;
                            })
                            .join(', ');
                        const initializer = set
                            .flatMap(param =>
                                param.fields.map(
                                    field => `${pascal(field)} = ${csharpParameterName(param.name)}`
                                )
                            )
                            .join(', ');
                        const doc = xmlMethodDoc(
                            tag,
                            op,
                            option,
                            set.map(param => ({
                                name: csharpParameterName(param.name).replace(/^@/, ''),
                                description: parameterDescription(param.property),
                            })),
                            result !== 'void'
                        );
                        if (set.rest) {
                            const assignments = set
                                .flatMap(param =>
                                    param.fields.map(
                                        field =>
                                            `        ${restParamName(set)}.${pascal(field)} = ${csharpParameterName(param.name)};\n`
                                    )
                                )
                                .join('');
                            overloads.push(
                                `${doc.replace(/(    \/\/\/ <returns>|$)/, `    /// <param name="${restParamName(set)}">The remaining options; the positional values above take precedence.</param>\n$1`)}    public ${overloadResult} ${method}(${parameters}, ${option.name} ${restParamName(set)})\n    {\n${assignments}        ${overloadResult === 'void' ? '' : 'return '}this.${method}(${restParamName(set)});\n    }`
                            );
                            continue;
                        }
                        const overridable =
                            tag === 'Generator' && op.name === 'generate' && set.length === 0
                                ? 'virtual '
                                : '';
                        overloads.push(
                            `${doc}    public ${overridable}${overloadResult} ${method}(${parameters}) =>\n        this.${method}(new ${option.name} { ${initializer} });`
                        );
                    }
                }
                const docParams =
                    isLayer && op.body === 'HandleRequest'
                        ? [{ name: 'sprite', description: 'The sprite handle.' }]
                        : hasOptions
                          ? [{ name: 'options', description: optionsDescription(option!) }]
                          : [];
                const doc = xmlMethodDoc(tag, op, option, docParams, result !== 'void');
                const rendered = [...overloads, `${doc}${text}`].join('\n\n');
                return hidesParent
                    ? rendered.replace(/^(    )public /gm, '$1public new ')
                    : rendered;
            })
            .join('\n\n');
        const baseMethodsText = isRuntime
            ? baseMethods
            : baseMethods
                  .replace(/\bpublic (?!static )/g, 'public static ')
                  .replace(/\bthis\./g, '')
                  .replace(/\bapi\./g, 'Api.');
        const baseCtorDoc = xml(`Creates a new abstract \`${className}\` base client.`, '    ');
        const constantsText = csharpConstants(tagConstants(contract, tag));
        const hide = parent ? 'new ' : '';
        const statelessBaseMember = `    /// <summary>The shared stateless native bridge configuration.</summary>\n    protected static ${hide}Configuration Configuration => ClientSessions.StatelessConfiguration;\n\n    /// <summary>The generated \`${apiTag}\` API client bound to the stateless native bridge.</summary>\n    protected static ${hide}${apiTag}API Api =>\n        new ${apiTag}API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);${constantsText ? `\n\n${constantsText}` : ''}`;
        const valueTag = valueTagEarly;
        const defaultValueModel = valueTag ? csharpDefaultValueModel(tag) : '';
        const baseMember = isLayer
            ? `    private readonly ${tag}API api;\n    private readonly int handle;\n\n${baseCtorDoc}    protected ${tag}(Configuration configuration, ${tag}API api, int handle)\n    {\n        ClientConfiguration = configuration;\n        this.api = api;\n        this.handle = handle;\n    }`
            : isAnimation
              ? `    private readonly AnimationAPI animationApi;\n\n${baseCtorDoc}    protected Animation(Configuration configuration, AnimationAPI api, SpriteAPI sprites, int layer, int sprite) : base(configuration, sprites, layer, sprite)\n    {\n        ClientConfiguration = configuration;\n        this.animationApi = api;\n    }`
              : isSample
                ? `    private readonly SampleAPI api;\n    private readonly int layer;\n    private readonly int sample;\n\n${baseCtorDoc}    protected Sample(Configuration configuration, SampleAPI api, int layer, int sample)\n    {\n        ClientConfiguration = configuration;\n        this.api = api;\n        this.layer = layer;\n        this.sample = sample;\n    }`
                : bound
                  ? `    private readonly ${tag}API api;\n    /// <summary>\n    /// The bound layer handle.\n    /// </summary>\n    protected readonly int layer;\n    /// <summary>\n    /// The bound sprite handle.\n    /// </summary>\n    protected readonly int sprite;\n\n${baseCtorDoc}    protected ${tag}(Configuration configuration, ${tag}API api, int layer, int sprite)\n    {\n        ClientConfiguration = configuration;\n        this.api = api;\n        this.layer = layer;\n        this.sprite = sprite;\n    }`
                  : valueTag
                    ? `    private readonly ${tag}API api;${parent ? '' : `\n    /// <summary>The bound runtime value model.</summary>\n    protected object RawValue { get; set; }`}\n\n${baseCtorDoc}    protected ${className}(Configuration configuration, ${tag}API api, object value = null)${parent ? ' : base(configuration, null, value)' : ''}\n    {\n        ClientConfiguration = configuration;\n        this.api = api;\n        RawValue = value ?? ${defaultValueModel};\n    }`
                    : `    private readonly ${tag}API api;\n\n${baseCtorDoc}    protected ${className}(Configuration configuration, ${tag}API api)\n    {\n        ClientConfiguration = configuration;\n        this.api = api;\n    }`;
        const baseAccessors = isAnimation
            ? ''
            : isLayer
              ? `\n    /// <summary>\n    /// The ${tag === 'Group' ? 'group' : 'layer'} handle.\n    /// </summary>\n    public int Handle => handle;`
              : isSprite
                ? `\n    /// <summary>\n    /// The layer handle.\n    /// </summary>\n    public int LayerIndex => layer;\n\n    /// <summary>\n    /// The sprite handle.\n    /// </summary>\n    public int SpriteIndex => sprite;`
                : isSample
                  ? `\n    /// <summary>\n    /// The layer handle.\n    /// </summary>\n    public int LayerIndex => layer;\n\n    /// <summary>\n    /// The sample handle.\n    /// </summary>\n    public int SampleIndex => sample;`
                  : '';
        const baseHooks: string[] = [];
        if (tag === 'Generator') {
            baseHooks.push(
                '    /// <summary>Creates the public layer client for a layer handle.</summary>\n    protected abstract LayerRuntime CreateLayerClient(int handle);',
                '    /// <summary>Creates the public group client for a layer handle.</summary>\n    protected abstract GroupRuntime CreateGroupClient(int handle);',
                '    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>\n    protected abstract SpriteRuntime CreateSpriteClient(int layer, int sprite);',
                '    /// <summary>Creates the public audio client sharing this generator runtime.</summary>\n    protected abstract AudioRuntime CreateAudioClient();'
            );
        } else if (isLayer) {
            baseHooks.push(
                '    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>\n    protected abstract SpriteRuntime CreateSpriteClient(int layer, int sprite);',
                '    /// <summary>Creates the public animation client for a layer/sprite handle pair.</summary>\n    protected abstract AnimationRuntime CreateAnimationClient(int layer, int sprite);',
                '    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>\n    protected abstract SampleRuntime CreateSampleClient(int layer, int sample);',
                '    /// <summary>Creates the public group client for a child group handle.</summary>\n    protected abstract GroupRuntime CreateGroupClient(int handle);'
            );
        } else if (isSample) {
            baseHooks.push(
                '    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>\n    protected abstract SampleRuntime CreateSampleClient(int layer, int sample);'
            );
        } else if (tag === 'StoryboardObjectGenerator') {
            baseHooks.push(
                '    /// <summary>Creates the public effect-layer client for a layer handle.</summary>\n    protected abstract EffectLayerRuntime CreateEffectLayerClient(int handle);'
            );
        }
        if (tag === 'Generator' || (valueTag && !parent)) {
            baseHooks.push(
                '    /// <summary>Wraps a runtime value factory result as its public client.</summary>\n    protected virtual object CreateValueClient(string tag, object value) => value;'
            );
        }
        if (valueTag && !parent) {
            baseHooks.push(
                '    /// <summary>Coerces the bound value model to a generated request property model.</summary>\n    protected static T BindModel<T>(object value)\n    {\n        if (value is T model)\n        {\n            return model;\n        }\n        return global::Newtonsoft.Json.JsonConvert.DeserializeObject<T>(\n            global::Newtonsoft.Json.JsonConvert.SerializeObject(value),\n            new global::Newtonsoft.Json.JsonSerializerSettings\n            {\n                NullValueHandling = global::Newtonsoft.Json.NullValueHandling.Ignore,\n            });\n    }'
            );
        }
        const baseAliases = [...baseClientRefs]
            .sort()
            .map(
                name =>
                    `using ${name}Runtime = global::tochiRes.osbTK.Client.${pascal(tagSection(name, runtimeBound.has(name)))}.${name};`
            );
        const baseInheritance = isAnimation
            ? ' : Sprite'
            : valueTag && parent
              ? ` : ${parent}`
              : ' : IDisposable';
        const lifecycleBlock =
            isAnimation || (valueTag && parent)
                ? ''
                : `\n    private IDisposable _clientLifetime;\n\n    /// <summary>\n    /// The client configuration used to construct child clients.\n    /// </summary>\n    protected Configuration ClientConfiguration { get; set; }\n\n    /// <summary>\n    /// Whether <see cref=\"Dispose\"/> has released this client's native bridge.\n    /// </summary>\n    public bool IsDisposed { get; private set; }\n\n    /// <summary>\n    /// Registers the bridge session owned by this client.\n    /// </summary>\n    protected void InitializeClient(Configuration configuration, IDisposable lifetime)\n    {\n        ClientConfiguration = configuration;\n        _clientLifetime = lifetime;\n    }\n\n    /// <summary>\n    /// Releases the client's native bridge.\n    /// </summary>\n    public virtual void Dispose()\n    {\n        if (IsDisposed)\n        {\n            return;\n        }\n        IsDisposed = true;\n        _clientLifetime?.Dispose();\n        _clientLifetime = null!;\n        GC.SuppressFinalize(this);\n    }`;
        let baseText: string;
        if (!isRuntime) {
            baseText = `#nullable disable\nusing System;\nusing tochiRes.osbTK.Api;\nusing tochiRes.osbTK.Client;\nusing tochiRes.osbTK.Model;\nusing Model = tochiRes.osbTK.Model;\n${baseAliases.join('\n')}\n\nnamespace tochiRes.osbTK.Client.Base.${pascal(section)};\n\n${xml(`The abstract stateless OsbClient \`${className}\` base client.`, '')}public abstract class ${className}${parent ? ` : ${parent}` : ''}\n{\n${statelessBaseMember}\n\n${baseMethodsText}\n}\n`;
        } else {
            baseText = `#nullable disable\n#pragma warning disable CS0108, CS0109, CS0114\nusing System;\nusing tochiRes.osbTK.Api;\nusing tochiRes.osbTK.Client;\nusing tochiRes.osbTK.Model;\nusing Model = tochiRes.osbTK.Model;\n${baseAliases.join('\n')}\n\nnamespace tochiRes.osbTK.Client.Base.${pascal(section)};\n\n${xml(`The abstract OsbClient \`${className}\` base client.`, '')}public abstract class ${className}${baseInheritance}\n{\n${baseMember}${lifecycleBlock}${baseAccessors}\n${baseHooks.length ? `\n${baseHooks.join('\n\n')}\n` : ''}\n${baseMethodsText}\n}\n`;
        }
        writeFileSync(join(baseOutDir, `${className}.cs`), baseText, 'utf8');

        // ---------------------------------------------------------------------
        // ---------------------------------------------------------------------
        // Public superset class.
        // ---------------------------------------------------------------------
        const ctorDocs = (text: string) => xml(text, '    ');
        let publicText: string;
        if (!isRuntime) {
            publicText = `#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ${className}Base = global::tochiRes.osbTK.Client.Base.${pascal(section)}.${className};

namespace tochiRes.osbTK.Client.${pascal(section)};

${xml(`The abstract stateless OsbClient \`${className}\` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.`, '')}public abstract class ${className} : ${className}Base
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated \`${apiTag}\` API client bound to the stateless native bridge.</summary>
    protected static new ${apiTag}API Api =>
        new ${apiTag}API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
`;
            writeFileSync(join(outDir, `${className}.cs`), publicText, 'utf8');
            continue;
        }
        let publicCtor: string;
        if (tag === 'Generator') {
            publicCtor = `${ctorDocs('Creates a new `Generator` client bound to a live native runtime. Remember to dispose this generator after use when you initialize it explicitly.')}    public Generator()
        : this(new GeneratorOptions())
    {
    }

${ctorDocs('Creates a new `Generator` client with the given storyboard resolution. Remember to dispose this generator after use when you initialize it explicitly.')}    public Generator(double width, double height = 480)
        : this(new GeneratorOptions { Width = width, Height = height })
    {
    }

${ctorDocs('Creates a new `Generator` client using the given options. Remember to dispose this generator after use when you initialize it explicitly.')}    public Generator(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    private Generator(ClientLease lease)
        : base(lease.Configuration, new GeneratorAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }`;
        } else {
            const parameters = isLayer
                ? `Configuration configuration, ${tag}API api, ClientLease lease, int handle`
                : isAnimation
                  ? 'Configuration configuration, AnimationAPI api, SpriteAPI sprites, ClientLease lease, int layer, int sprite'
                  : isSprite
                    ? 'Configuration configuration, SpriteAPI api, ClientLease lease, int layer, int sprite'
                    : isSample
                      ? 'Configuration configuration, SampleAPI api, ClientLease lease, int layer, int sample'
                      : valueTag
                        ? `Configuration configuration, ${tag}API api, ClientLease lease, object value = null`
                        : `Configuration configuration, ${tag}API api, ClientLease lease`;
            const baseArgs = isLayer
                ? 'configuration, api, handle'
                : isAnimation
                  ? 'configuration, api, sprites, layer, sprite'
                  : isSprite
                    ? 'configuration, api, layer, sprite'
                    : isSample
                      ? 'configuration, api, layer, sample'
                      : valueTag
                        ? 'configuration, api, value'
                        : 'configuration, api';
            const factoryParams = isLayer
                ? 'Configuration configuration, int handle'
                : isAnimation || isSprite
                  ? 'Configuration configuration, int layer, int sprite'
                  : isSample
                    ? 'Configuration configuration, int layer, int sample'
                    : valueTag
                      ? 'Configuration configuration = null, object value = null'
                      : 'Configuration configuration = null';
            const extraCall = isLayer
                ? ', handle'
                : isAnimation || isSprite
                  ? ', layer, sprite'
                  : isSample
                    ? ', layer, sample'
                    : valueTag
                      ? ', value'
                      : '';
            const valuePublicCtor = valueTag
                ? `    /// <summary>Creates a new \`${className}\` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public ${className}()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new \`${className}\` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public ${className}(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new \`${className}\` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public ${className}(Model.${valueModelName(tag)} value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private ${className}(object value, ClientLease lease)
        : this(lease.Configuration, new ${tag}API(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private ${className}(ClientLease lease)
        : this(lease.Configuration, new ${tag}API(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

`
                : '';
            publicCtor = `${valuePublicCtor}    private ${className}(${parameters})
        : base(${baseArgs})
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static ${className} CreateClient(${factoryParams}) =>
        new ${className}Impl(ClientSessions.Runtime(configuration)${extraCall});`;
        }
        const publicHooks: string[] = [];
        if (tag === 'Generator') {
            publicHooks.push(
                '    /// <summary>Creates the public layer client for a layer handle.</summary>\n    protected override Layer CreateLayerClient(int handle) => Layer.CreateClient(ClientConfiguration, handle);',
                '    /// <summary>Creates the public group client for a layer handle.</summary>\n    protected override Group CreateGroupClient(int handle) => Group.CreateClient(ClientConfiguration, handle);',
                '    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>\n    protected override Sprite CreateSpriteClient(int layer, int sprite) => Sprite.CreateClient(ClientConfiguration, layer, sprite);',
                '    /// <summary>Creates the public audio client sharing this generator runtime.</summary>\n    protected override Audio CreateAudioClient() => Audio.CreateClient(ClientConfiguration);'
            );
        } else if (isLayer) {
            publicHooks.push(
                '    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>\n    protected override Sprite CreateSpriteClient(int layer, int sprite) => Sprite.CreateClient(ClientConfiguration, layer, sprite);',
                '    /// <summary>Creates the public animation client for a layer/sprite handle pair.</summary>\n    protected override Animation CreateAnimationClient(int layer, int sprite) => Animation.CreateClient(ClientConfiguration, layer, sprite);',
                '    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>\n    protected override Sample CreateSampleClient(int layer, int sample) => Sample.CreateClient(ClientConfiguration, layer, sample);',
                '    /// <summary>Creates the public group client for a child group handle.</summary>\n    protected override Group CreateGroupClient(int handle) => Group.CreateClient(ClientConfiguration, handle);'
            );
        } else if (isSample) {
            publicHooks.push(
                '    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>\n    protected override Sample CreateSampleClient(int layer, int sample) => Sample.CreateClient(ClientConfiguration, layer, sample);'
            );
        } else if (
            tag === 'StoryboardObjectGenerator' ||
            ancestorsOf(tag).includes('StoryboardObjectGenerator')
        ) {
            publicHooks.push(
                '    /// <summary>Creates the public effect-layer client for a layer handle.</summary>\n    protected override EffectLayer CreateEffectLayerClient(int handle) => global::tochiRes.osbTK.Client.Runtime.EffectLayer.CreateClient(ClientConfiguration, handle);'
            );
        }
        if (tag === 'Generator' || valueTag) {
            const cases = [...valueResultTags]
                .sort()
                .map(resultTag => {
                    const target =
                        resultTag === tag
                            ? className
                            : `global::tochiRes.osbTK.Client.${pascal(tagSection(resultTag, runtimeBound.has(resultTag)))}.${resultTag}`;
                    return `            case "${resultTag}":\n                return ${target}.CreateClient(ClientConfiguration, value);`;
                })
                .join('\n');
            publicHooks.push(
                `    /// <summary>Wraps a runtime value factory result as its public client.</summary>\n    protected override object CreateValueClient(string tag, object value)\n    {\n        switch (tag)\n        {\n${cases}\n            default:\n                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));\n        }\n    }`
            );
        }
        const implCtorArgs = isLayer
            ? 'ClientLease lease, int handle'
            : isAnimation || isSprite || isSample
              ? isSample
                  ? 'ClientLease lease, int layer, int sample'
                  : 'ClientLease lease, int layer, int sprite'
              : valueTag
                ? 'ClientLease lease, object value = null'
                : 'ClientLease lease';
        const implBaseArgs = isLayer
            ? `lease.Configuration, ${apiCtor(`${tag}API`).replace('lease.', 'lease.')}, lease, handle`
            : isAnimation
              ? `lease.Configuration, ${apiCtor('AnimationAPI')}, ${apiCtor('SpriteAPI')}, lease, layer, sprite`
              : isSprite
                ? `lease.Configuration, ${apiCtor('SpriteAPI')}, lease, layer, sprite`
                : isSample
                  ? `lease.Configuration, ${apiCtor('SampleAPI')}, lease, layer, sample`
                  : valueTag
                    ? `lease.Configuration, ${apiCtor(`${tag}API`)}, lease, value`
                    : `lease.Configuration, ${apiCtor(`${tag}API`)}, lease`;
        const implType =
            tag === 'Generator'
                ? ''
                : `\n\n    private sealed class ${className}Impl : ${className}\n    {\n        internal ${className}Impl(${implCtorArgs})\n            : base(${implBaseArgs})\n        {\n        }\n    }`;
        const classDoc =
            tag === 'Generator'
                ? `The OsbClient \`Generator\` client. This is the only runtime client initialized explicitly. Remember to call \`Dispose()\` after use to release its native runtime.`
                : valueTag
                  ? `The OsbClient \`${className}\` runtime value client. Initialize it directly or obtain it from the \`Generator\` factories; remember to call \`Dispose()\` after use when initialized explicitly.`
                  : `The abstract OsbClient \`${className}\` client. Obtain an instance from the \`Generator\` or another runtime factory; it cannot be initialized explicitly.`;
        publicText = `#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ${className}Base = global::tochiRes.osbTK.Client.Base.${pascal(section)}.${className};

namespace tochiRes.osbTK.Client.${pascal(section)};

${xml(classDoc, '')}public ${valueTag ? '' : 'abstract '}class ${className} : ${className}Base, IDisposable
{
${valueTag ? '    /// <summary>The bound runtime value model.</summary>\n    public object Value => RawValue;\n\n' : ''}${publicCtor}

${xml(`Returns whether \`value\` is a \`${className}\` instance.`, '    ')}    public static bool InstanceOf(object value) => value is ${className}Base;

${publicHooks.join('\n\n')}${tag === 'Sprite' ? `\n\n${csharpSpriteExtras()}` : tag === 'Animation' ? `\n\n${csharpSpriteExtras('Animation')}` : tag === 'Group' ? `\n\n${csharpGroupExtras()}` : ''}${implType}
}
`;
        if (tag === 'Generator') {
            publicText = publicText.replace(
                'public abstract class Generator : GeneratorBase, IDisposable',
                'public class Generator : GeneratorBase, IDisposable'
            );
        }
        writeFileSync(join(outDir, `${className}.cs`), publicText, 'utf8');
    }
}

function csharpResult(
    tag: string,
    name: string,
    op: Operation,
    clientType: (name: string) => string = name => name
): string {
    const info = osbClientResultInfo(tag, op);
    switch (info.kind) {
        case 'sprite':
        case 'spriteClient':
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
        case 'void':
            return 'void';
        case 'bool':
            return 'bool';
        case 'int':
            return 'int';
        case 'float':
            return 'double';
        case 'string':
            return 'string';
        case 'point':
            return 'Model.Vector2';
        case 'unknown':
            return 'object';
        case 'numberArray':
            return 'List<double>';
        case 'model':
            return `Model.${info.raw}`;
        case 'modelArray':
            return `List<Model.${info.raw}>`;
        case 'effectLayerClient':
            return clientType('EffectLayer');
        case 'valueClient':
            return clientType(info.raw ?? tag);
        case 'sceneCameraClient':
            return 'object';
        case 'layer':
            return 'int';
        default:
            return info.array ? `List<Model.${info.raw}>` : info.raw ? `Model.${info.raw}` : 'void';
    }
}

export function emitCSharpClient(): void {
    emitCSharp(readContract());
}

/** Renames the value parameters of a sprite command helper to the command's names. */
function csharpRenameCommandParams(text: string, name: string): string {
    const names = commandValueNames(name.charAt(0).toLowerCase() + name.slice(1));
    return text.replace(/(?<![\w.'"])(start|end|value)(?![\w'"(])/g, word =>
        word === 'start' ? names.start : word === 'end' ? names.end : names.single
    );
}
