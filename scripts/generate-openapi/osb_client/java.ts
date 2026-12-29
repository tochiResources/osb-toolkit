import { mkdirSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { tagSection } from '../layout';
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
import type { OverloadParam } from './shared';
import type { Contract, Operation, OptionModel, TagConstant } from './shared';

/** Java keywords that cannot be method names. */
const JAVA_RESERVED = new Set([
    'boolean',
    'byte',
    'char',
    'class',
    'default',
    'do',
    'double',
    'else',
    'enum',
    'extends',
    'final',
    'float',
    'for',
    'if',
    'implements',
    'import',
    'instanceof',
    'int',
    'interface',
    'long',
    'native',
    'new',
    'package',
    'private',
    'protected',
    'public',
    'return',
    'short',
    'static',
    'strictfp',
    'super',
    'switch',
    'synchronized',
    'this',
    'throw',
    'throws',
    'transient',
    'try',
    'void',
    'volatile',
    'while',
]);

/** The OsbClient Java method name for an operation (reserved words get an `Op` suffix). */
function javaMethodName(name: string): string {
    return JAVA_RESERVED.has(name) ? `${name}Op` : name;
}

/** The generated Java API method name for an operation. */
function javaApiMethodName(name: string): string {
    if (name === 'boolean') return 'callBoolean';
    if (name === 'new') return 'callNew';
    if (name === 'list') return 'callList';
    return name;
}

function javaType(property: { name: string; property: any; required: boolean }): string {
    const inner =
        property.property.oneOf?.find((part: any) => part.type !== 'null') ?? property.property;
    const types = Array.isArray(inner.type)
        ? inner.type.filter((type: string) => type !== 'null')
        : [inner.type];
    if (inner.$ref) return refName(inner)!;
    if (types.includes('array')) {
        return `List<${javaType({ name: property.name, property: inner.items ?? {}, required: true })}>`;
    }
    if (inner.additionalProperties) {
        return `Map<String, ${javaType({ name: property.name, property: inner.additionalProperties, required: true })}>`;
    }
    switch (types[0]) {
        case 'integer':
            return inner.format === 'int64' ? 'Long' : 'Integer';
        case 'number':
            return 'Double';
        case 'boolean':
            return 'Boolean';
        case 'string':
            return 'String';
        case 'object':
            return 'Object';
        default:
            return 'Object';
    }
}

function javaDoc(text: string | undefined, indent = ''): string {
    if (!text) return '';
    const body = text
        .split('\n')
        .map(line => `${indent} * ${line}`.trimEnd())
        .join('\n');
    return `${indent}/**\n${body}\n${indent} */\n`;
}

/** A method Javadoc block with the summary, parameter docs and return doc. */
function javaMethodDoc(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    params: { name: string; description: string }[],
    hasReturn: boolean
): string {
    const oneLine = (text: string) => text.replace(/\s+/g, ' ').trim();
    const lines = ['    /**', `     * ${oneLine(operationSummary(tag, op, option))}`];
    if (params.length > 0) lines.push('     *');
    for (const param of params) {
        lines.push(`     * @param ${param.name} ${oneLine(param.description)}`);
    }
    if (hasReturn && op.responseDescription) {
        lines.push('     *', `     * @return ${oneLine(op.responseDescription)}`);
    }
    lines.push('     */');
    return `${lines.join('\n')}\n`;
}

function javaUnionBranches(contract: Contract, property: any): string[] {
    const inner = property?.oneOf?.find((part: any) => part.type !== 'null') ?? property;
    const ref = refName(inner);
    if (!ref) return [];
    const schema = contract.schemas[ref];
    if (!Array.isArray(schema?.oneOf)) return [];
    return schema.oneOf
        .map((part: any) => refName(part))
        .filter((name: string | undefined): name is string => Boolean(name));
}

function emitJavaOptions(dir: string, contract: Contract): void {
    for (const option of contract.options.values()) {
        if (option.properties.length === 0) continue;
        const extensible = option.source === 'GeneratorContextRequest';
        const models = new Set<string>();
        for (const property of option.properties) {
            for (const ref of property.refs) models.add(ref);
            for (const branch of javaUnionBranches(contract, property.schema)) models.add(branch);
        }
        const imports = [
            ...[...models].sort().map(type => `import moe.tochi.osbtk.model.${type};`),
            'import java.util.List;',
            'import java.util.Map;',
        ];
        const fields = option.properties
            .map(property => {
                const type = javaType({
                    name: property.name,
                    property: property.schema,
                    required: property.required,
                });
                return `${javaDoc(
                    property.description ?? `The \`${property.name}\` value.`,
                    '    '
                )}    public final ${type} ${property.name};`;
            })
            .join('\n');
        const assignments = option.properties
            .map(property => `        this.${property.name} = builder.${property.name};`)
            .join('\n');
        const builderFields = option.properties
            .map(property => {
                const type = javaType({
                    name: property.name,
                    property: property.schema,
                    required: property.required,
                });
                return `        private ${type} ${property.name};`;
            })
            .join('\n');
        const builderSetters = option.properties
            .map(property => {
                const type = javaType({
                    name: property.name,
                    property: property.schema,
                    required: property.required,
                });
                const main = `${javaDoc(
                    property.description ?? `The \`${property.name}\` value.`,
                    '        '
                )}        public Builder ${property.name}(${type} value) {\n            this.${property.name} = value;\n            return this;\n        }`;
                const branches = javaUnionBranches(contract, property.schema).map(
                    branch =>
                        `${javaDoc(
                            property.description ?? `The \`${property.name}\` value.`,
                            '        '
                        )}        public Builder ${property.name}(${branch} value) {\n            this.${property.name} = new ${type}(value);\n            return this;\n        }`
                );
                return [main, ...branches].join('\n\n');
            })
            .join('\n\n');
        const required = option.properties
            .filter(property => property.required)
            .map(
                property =>
                    `            java.util.Objects.requireNonNull(${property.name}, "${property.name}");`
            )
            .join('\n');
        const order = orderedProperties(option);
        const requiredCount = order.filter(property => property.required).length;
        const constructors: string[] = [];
        for (
            let arity = Math.max(requiredCount === 0 ? 0 : requiredCount, 0);
            arity <= order.length;
            arity++
        ) {
            if (arity === 0 && requiredCount > 0) continue;
            const subset = order.slice(0, arity);
            const parameters = subset
                .map(property => {
                    const type = javaType({
                        name: property.name,
                        property: property.schema,
                        required: property.required,
                    });
                    return `${type} ${property.name}`;
                })
                .join(', ');
            const included = new Set(subset.map(property => property.name));
            const body = [
                ...subset
                    .filter(property => property.required)
                    .map(
                        property =>
                            `        java.util.Objects.requireNonNull(${property.name}, "${property.name}");`
                    ),
                ...option.properties.map(property =>
                    included.has(property.name)
                        ? `        this.${property.name} = ${property.name};`
                        : `        this.${property.name} = null;`
                ),
            ].join('\n');
            constructors.push(
                `${javaDoc(
                    `Creates options for \`${option.name}\` with positional values.`,
                    '    '
                )}    public ${option.name}(${parameters}) {\n${body}\n    }`
            );
        }
        const text = `package moe.tochi.osbtk.client;\n\n${imports.join('\n')}\n\n${javaDoc(
            option.description ?? `A \`${option.name}\` request.`
        )}public ${extensible ? '' : 'final '}class ${option.name} {\n${fields}\n\n${extensible ? '    /**\n     * Creates options from a builder.\n     *\n     * @param builder the options builder\n     */\n' : ''}    ${extensible ? 'protected' : 'private'} ${option.name}(Builder builder) {\n${assignments}\n    }\n\n${constructors.join('\n\n')}\n\n    /**\n     * Creates a new builder for these options.\n     *\n     * @return a new builder\n     */\n    public static Builder builder() {\n        return new Builder();\n    }\n\n    /**\n     * Builder for {@link ${option.name}}.\n     */\n    public static ${extensible ? '' : 'final '}class Builder {\n${builderFields}\n\n${builderSetters}\n\n        /**\n         * Builds the options.\n         *\n         * @return the built options\n         */\n        public ${option.name} build() {\n${required ? `${required}\n` : ''}            return new ${option.name}(this);\n        }\n    }\n}\n`;
        writeFileSync(join(dir, `${option.name}.java`), text, 'utf8');
        if (extensible) {
            const overrides = option.properties
                .map(property => {
                    const type = javaType({
                        name: property.name,
                        property: property.schema,
                        required: property.required,
                    });
                    return `${javaDoc(
                        property.description ?? `The \`${property.name}\` value.`,
                        '        '
                    )}        @Override
        public Builder ${property.name}(${type} value) {
            super.${property.name}(value);
            return this;
        }`;
                })
                .join('\n\n');
            const generatedText = `package moe.tochi.osbtk.client;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.model.FilesystemContext;

/**
 * Global options for a Generator runtime.
 */
public final class GeneratorOptions extends GeneratorContextOptions {
    /** The client configuration used to execute generated API requests. */
    public final ApiClient configuration;

    private GeneratorOptions(Builder builder) {
        super(builder);
        this.configuration = builder.configuration;
    }

    /** Creates options with default context values. */
    public GeneratorOptions() {
        this(builder());
    }

    /** Creates options with the given width and height in pixels. */
    public GeneratorOptions(double width, double height) {
        this(builder().width(width).height(height));
    }

    /** Creates options with the given width and the default height (480 pixels). */
    public GeneratorOptions(double width) {
        this(width, 480.0);
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link GeneratorOptions}.
     */
    public static final class Builder extends GeneratorContextOptions.Builder {
        private ApiClient configuration;

        /**
         * Sets the client configuration.
         *
         * @param value the client configuration
         * @return this builder
         */
        public Builder configuration(ApiClient value) {
            this.configuration = value;
            return this;
        }

${overrides}

        /**
         * Builds the options.
         *
         * @return the built options
         */
        @Override
        public GeneratorOptions build() {
            return new GeneratorOptions(this);
        }
    }
}
`;
            writeFileSync(join(dir, 'GeneratorOptions.java'), generatedText, 'utf8');
        }
    }
}

function javaResult(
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
            return 'boolean';
        case 'int':
        case 'layer':
            return 'int';
        case 'float':
            return 'double';
        case 'string':
            return 'String';
        case 'point':
            return 'Vector2';
        case 'unknown':
            return 'Object';
        case 'numberArray':
            return 'List<Double>';
        case 'model':
            return `moe.tochi.osbtk.model.${info.raw}`;
        case 'modelArray':
            return `List<moe.tochi.osbtk.model.${info.raw}>`;
        case 'effectLayerClient':
            return clientType('EffectLayer');
        case 'valueClient':
            return clientType(info.raw ?? tag).startsWith('moe.')
                ? clientType(info.raw ?? tag)
                : `moe.tochi.osbtk.client.runtime.${info.raw}`;
        case 'sceneCameraClient':
            return 'Object';
        default:
            return info.array
                ? `List<moe.tochi.osbtk.model.${info.raw}>`
                : info.raw
                  ? `moe.tochi.osbtk.model.${info.raw}`
                  : 'void';
    }
}

function javaRequest(
    tag: string,
    source: string,
    contract: Contract,
    valueExpr = 'this.value'
): string {
    if (!requestModelGenerated(contract, source)) return 'new java.util.HashMap<String, Object>()';
    const binding = isValueTag(tag) ? valueRequestBinding(tag, source, contract) : undefined;
    const bindingKeys = valueBindingKeys(source, contract);
    const properties = allRequestProperties(source, contract)
        .map(property => {
            let value: string;
            if (bindingKeys.has(property.name)) {
                const setter = property.name === 'object' ? '_object' : property.name;
                if (property.name !== binding) {
                    return `            .${setter}(null)`;
                }
                const inner =
                    property.property.oneOf?.find((part: any) => part.type !== 'null') ??
                    property.property;
                const ref = refName(inner);
                const type = ref ? `moe.tochi.osbtk.model.${ref}` : 'Object';
                return ref
                    ? `            .${setter}(bindValue(${type}.class, ${valueExpr}))`
                    : `            .${setter}((${type}) ${valueExpr})`;
            }
            if (isBindingProperty(property.name, property.property)) {
                const spriteBound = tag === 'Sprite' || tag === 'Animation';
                if (property.name === 'layerHandle')
                    value =
                        tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer'
                            ? 'this.handle'
                            : 'null';
                else if (tag === 'Sample') {
                    if (property.name === 'layer') value = 'this.layer';
                    else if (property.name === 'sample') value = 'this.sample';
                    else value = 'this.layer';
                } else if (property.name === 'sprite')
                    value = spriteBound ? 'this.sprite' : 'sprite';
                else value = spriteBound ? 'this.layer' : 'this.handle';
            } else {
                value = `options.${property.name}`;
            }
            const setter = ['configuration', 'file', 'object'].includes(property.name)
                ? `_${property.name}`
                : property.name;
            return `            .${setter}(${value})`;
        })
        .join('\n');
    return `new ${source}()\n${properties}`;
}

/** The typed command helpers on the OsbClient `Sprite` client (the three shapes). */
function javaSpriteExtras(): string {
    const kindEnum = (kind: string) => kind.replace(/([a-z0-9])([A-Z])/g, '$1_$2').toUpperCase();
    const doc = (summary: string) => `    /** ${summary} */`;
    const easingOverloads = (
        name: string,
        params: string,
        args: string,
        call: (easing: string) => string
    ) => `${doc(`Adds a \`${name}\` command with a named easing.`)}
    public void ${name}(OsbEasing easing, ${params}) throws ApiException {
        ${call('new EasingValue(easing)')}
    }

${doc(`Adds a \`${name}\` command with an intensified named easing.`)}
    public void ${name}(Easing easing, ${params}) throws ApiException {
        ${call('new EasingValue(easing)')}
    }

${doc(`Adds a \`${name}\` command with a cubic-bezier easing.`)}
    public void ${name}(CubicBezierEasing easing, ${params}) throws ApiException {
        ${call('new EasingValue(easing)')}
    }

${doc(`Adds a \`${name}\` command from [x1, y1, x2, y2] cubic-bezier control points.`)}
    public void ${name}(double[] easing, ${params}) throws ApiException {
        ${name}(cubicBezier(easing), ${args});
    }

${doc(`Adds a \`${name}\` command using a wire easing value.`)}
    public void ${name}(EasingValue easing, ${params}) throws ApiException {
        ${call('easing')}
    }

${doc(`Adds a \`${name}\` command with linear easing.`)}
    public void ${name}(${params.replace('OsbEasing easing, ', '').replace('Double startTime, Double endTime, ', 'Double startTime, Double endTime, ')}) throws ApiException {
        ${name}(OsbEasing.NONE, ${args.replace(/easing, /, '')});
    }`;
    const scalarRaw = (name: string, kind: string) => {
        const params = 'Double startTime, Double endTime, Double start, Double end';
        const base = `${doc(`Adds a \`${kind}\` command using an easing and a scalar range.`)}
    public void ${name}(Double time, Double value) throws ApiException {
        ${name}(OsbEasing.NONE, time, time, value, value);
    }`;
        const call = (easing: string) =>
            `command(CommandOptions.builder().kind(CommandRequestKind.${kindEnum(kind)}).startTime(startTime).endTime(endTime).easing(${easing}).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());`;
        return `${easingOverloads(name, params, 'startTime, endTime, start, end', call)}\n\n${base}`;
    };
    const scalar = (name: string, kind: string) =>
        javaRenameCommandParams(scalarRaw(name, kind), name);
    const vectorRaw = (name: string, kind: string) => {
        const params = 'Double startTime, Double endTime, Vector2 start, Vector2 end';
        const base = `${doc(`Sets \`${kind}\` at a single time.`)}
    public void ${name}(Double time, Vector2 value) throws ApiException {
        ${name}(OsbEasing.NONE, time, time, value, value);
    }`;
        const call = (easing: string) =>
            `command(CommandOptions.builder().kind(CommandRequestKind.${kindEnum(kind)}).startTime(startTime).endTime(endTime).easing(${easing}).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());`;
        return `${easingOverloads(name, params, 'startTime, endTime, start, end', call)}\n\n${base}`;
    };
    const vector = (name: string, kind: string) =>
        javaRenameCommandParams(vectorRaw(name, kind), name);
    const colorRaw = (name: string, kind: string) => {
        const params = 'Double startTime, Double endTime, Color4 start, Color4 end';
        const base = `${doc(`Sets \`${kind}\` at a single time.`)}
    public void ${name}(Double time, Color4 value) throws ApiException {
        ${name}(OsbEasing.NONE, time, time, value, value);
    }`;
        const call = (easing: string) =>
            `command(CommandOptions.builder().kind(CommandRequestKind.${kindEnum(kind)}).startTime(startTime).endTime(endTime).easing(${easing}).start(CommandValue.color(start)).end(CommandValue.color(end)).build());`;
        return `${easingOverloads(name, params, 'startTime, endTime, start, end', call)}\n\n${base}`;
    };
    const color = (name: string, kind: string) =>
        javaRenameCommandParams(colorRaw(name, kind), name);
    const parameter = (
        name: string,
        parameter: string
    ) => `${doc(`Adds a \`${parameter}\` parameter command.`)}
    public void ${name}(Double startTime, Double endTime) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(OsbEasing.NONE).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(ParameterType.${parameter}).build());
    }

${doc(`Sets the \`${parameter}\` parameter at a single time.`)}
    public void ${name}(Double time) throws ApiException {
        ${name}(time, time);
    }`;
    const axisRaw = (name: string, kind: string, axis: 'x' | 'y', other: number) => {
        const params = 'Double startTime, Double endTime, Double start, Double end';
        const call = (easing: string) => {
            const point = (v: string) =>
                `new Vector2(${axis === 'x' ? v : `${String(other)}.0`}, ${axis === 'y' ? v : `${String(other)}.0`})`;
            return `command(CommandOptions.builder().kind(CommandRequestKind.${kindEnum(kind)}).startTime(startTime).endTime(endTime).easing(${easing}).start(CommandValue.vector2(${point('start')})).end(CommandValue.vector2(${point('end')})).build());`;
        };
        return `${easingOverloads(name, params, 'startTime, endTime, start, end', call)}

${doc(`Sets the ${axis.toUpperCase()} axis at a single time.`)}
    public void ${name}(Double time, Double value) throws ApiException {
        ${name}(OsbEasing.NONE, time, time, value, value);
    }`;
    };
    const axis = (name: string, kind: string, axis: 'x' | 'y', other: number) =>
        javaRenameCommandParams(axisRaw(name, kind, axis, other), name);
    const getter = (signature: string, summary: string, body: string) =>
        `${doc(summary)}
    public ${signature} throws ApiException { return ${body}; }`;
    return [
        scalar('moveX', 'moveX'),
        scalar('moveY', 'moveY'),
        scalar('scale', 'scale'),
        scalar('scaleX', 'scale'),
        scalar('scaleY', 'scale'),
        scalar('rotate', 'rotate'),
        scalar('rotateX', 'rotate'),
        scalar('rotateY', 'rotate'),
        scalar('fade', 'fade'),
        vector('move', 'move'),
        vector('scaleVec', 'scaleVec'),
        axis('anchorX', 'anchor', 'x', 0),
        axis('anchorY', 'anchor', 'y', 0),
        vector('anchor', 'anchor'),
        color('color', 'color'),
        color('colorHsb', 'colorHsb'),
        parameter('additive', 'ADDITIVE'),
        parameter('flipH', 'FLIP_HORIZONTAL'),
        parameter('flipV', 'FLIP_VERTICAL'),
        `${doc('Adds a `parameter` command with an explicit parameter kind.')}
    public void parameter(OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

${doc('Adds a `parameter` command with an intensified named easing.')}
    public void parameter(Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

${doc('Adds a `parameter` command with a cubic-bezier easing.')}
    public void parameter(CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

${doc('Adds a `parameter` command using a wire easing value.')}
    public void parameter(EasingValue easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }`,
        `${doc('Builds a cubic-bezier easing from `[x1, y1, x2, y2]` control points.')}
    private static CubicBezierEasing cubicBezier(double[] points) {
        if (points.length != 4) throw new IllegalArgumentException("Cubic-bezier easing needs four control points");
        return new CubicBezierEasing(points[0], points[1], points[2], points[3]);
    }`,
        getter(
            'Vector2 positionAt(double time)',
            'The sprite position at `time`.',
            'stateAt(time).getPosition()'
        ),
        getter(
            'double positionXAt(double time)',
            'The sprite X position at `time`.',
            'stateAt(time).getPosition().getX()'
        ),
        getter(
            'double positionYAt(double time)',
            'The sprite Y position at `time`.',
            'stateAt(time).getPosition().getY()'
        ),
        getter(
            'Vector2 scaleAt(double time)',
            'The sprite scale at `time`.',
            'stateAt(time).getScale()'
        ),
        getter(
            'double scaleXAt(double time)',
            'The sprite X scale at `time`.',
            'stateAt(time).getScale().getX()'
        ),
        getter(
            'double scaleYAt(double time)',
            'The sprite Y scale at `time`.',
            'stateAt(time).getScale().getY()'
        ),
        getter(
            'double rotationAt(double time)',
            'The sprite rotation at `time` in radians.',
            'stateAt(time).getRotation()'
        ),
        getter(
            'double rotationXAt(double time)',
            'The sprite rotation at `time` in radians.',
            'stateAt(time).getRotation()'
        ),
        getter(
            'double rotationYAt(double time)',
            'The sprite rotation at `time` in radians.',
            'stateAt(time).getRotation()'
        ),
        getter(
            'double opacityAt(double time)',
            'The sprite opacity at `time`.',
            'stateAt(time).getOpacity()'
        ),
        getter(
            'Color4 colorAt(double time)',
            'The sprite color at `time`.',
            'stateAt(time).getColor()'
        ),
        getter(
            'Vector2 anchorAt(double time)',
            'The sprite origin anchor offset at `time`.',
            'stateAt(time).getAnchor()'
        ),
        getter(
            'double anchorXAt(double time)',
            'The sprite X anchor offset at `time`.',
            'stateAt(time).getAnchor().getX()'
        ),
        getter(
            'double anchorYAt(double time)',
            'The sprite Y anchor offset at `time`.',
            'stateAt(time).getAnchor().getY()'
        ),
        getter(
            'boolean additiveAt(double time)',
            'Whether the sprite is additive at `time`.',
            'stateAt(time).getAdditive()'
        ),
        getter(
            'boolean flipHAt(double time)',
            'Whether the sprite is horizontally flipped at `time`.',
            'stateAt(time).getFlipH()'
        ),
        getter(
            'boolean flipVAt(double time)',
            'Whether the sprite is vertically flipped at `time`.',
            'stateAt(time).getFlipV()'
        ),
    ].join('\n\n');
}

/** The typed command helpers on the OsbClient `Group` client. */
function javaGroupExtras(): string {
    return javaSpriteExtras()
        .replaceAll('sprite', 'group')
        .replaceAll('CommandOptions', 'GroupCommandOptions');
}

const javaGeneratorGetterNames = new Set([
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

function javaGeneratorGetterMethod(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    contract: Contract,
    clientType: (name: string) => string = name => name
): string | undefined {
    if (tag !== 'Generator') return undefined;
    if (
        op.name !== 'getLayer' &&
        op.name !== 'createGroup' &&
        !javaGeneratorGetterNames.has(op.name)
    )
        return undefined;
    const method = javaMethodName(op.name);
    const result = javaResult(tag, op.name, op, clientType);
    const docs = (params: { name: string; description: string }[]) =>
        javaMethodDoc(tag, op, option, params, result !== 'void');
    if (op.name === 'getLayer' || op.name === 'createGroup') {
        if (!option) return undefined;
        const isGroup = op.name === 'createGroup';
        const methodName = isGroup ? 'createGroup' : 'getLayer';
        const call = javaRequest('Generator', 'LayerHandleRequest', contract);
        return [
            `${docs([{ name: 'name', description: 'The layer name.' }])}    public ${result} ${methodName}(String name) throws ApiException {
        return ${methodName}(LayerHandleOptions.builder().name(name).build());
    }`,
            `${docs([
                { name: 'name', description: 'The layer name.' },
                {
                    name: 'osbLayer',
                    description:
                        'The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.',
                },
            ])}    public ${result} ${methodName}(String name, OsbLayer osbLayer) throws ApiException {
        return ${methodName}(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }`,
            `${docs([{ name: 'index', description: 'The layer index to look up.' }])}    public ${result} ${methodName}(int index) throws ApiException {
        return ${methodName}(LayerHandleOptions.builder().index(index).build());
    }`,
            `${docs([
                { name: 'index', description: 'The layer index to look up.' },
                {
                    name: 'osbLayer',
                    description: 'Optional osu! layer filter that constrains the index search.',
                },
            ])}    public ${result} ${methodName}(int index, OsbLayer osbLayer) throws ApiException {
        return ${methodName}(LayerHandleOptions.builder().index(index).osbLayer(osbLayer).build());
    }`,
            ...(isGroup
                ? [
                      `${docs([{ name: 'layer', description: 'An existing Layer client.' }])}    public ${result} ${methodName}(moe.tochi.osbtk.client.runtime.Layer layer) throws ApiException {
        return createGroupClient(api.createGroup(new LayerHandleRequest().layerHandle(layer.handle())).getLayer());
    }`,
                  ]
                : []),
            `${docs([{ name: 'options', description: optionsDescription(option) }])}    public ${result} ${methodName}(LayerHandleOptions options) throws ApiException {
        ${isGroup ? 'LayerHandle resolved = api.getLayer(' + call + ');\n        return createGroupClient(api.createGroup(new LayerHandleRequest().layerHandle(resolved.getLayer())).getLayer());' : 'return createLayerClient(api.getLayer(' + call + ').getLayer());'}
    }`,
        ].join('\n\n');
    }
    const noun = op.name.slice(3);
    const info = osbClientResultInfo(tag, op);
    const wrapped = (call: string) => {
        if (info.kind === 'valueClient') {
            return `(${result}) createValueClient("${info.raw}", ${call})`;
        }
        if (info.kind === 'sceneCameraClient') {
            return `cameraValueClient(${call})`;
        }
        return call;
    };
    const lookup = (paramName: string, paramType: string, mutator: string, docText: string) => {
        const call = `api.${method}(new GeneratorObjectRequest().${mutator}(${paramName}))`;
        if (op.name === 'getGroup') {
            return `${docs([{ name: paramName, description: docText }])}    public ${result} ${method}(${paramType} ${paramName}) throws ApiException {
        LayerHandle handle = ${call};
        return createGroupClient(handle.getLayer());
    }`;
        }
        return `${docs([{ name: paramName, description: docText }])}    public ${result} ${method}(${paramType} ${paramName}) throws ApiException {
        return ${wrapped(call)};
    }`;
    };
    return [
        ...(op.name === 'getWorld' || op.name === 'getControlPoint'
            ? [
                  `${docs([])}    public ${result} ${method}() throws ApiException {
        return ${wrapped(`api.${method}(new GeneratorObjectRequest())`)};
    }`,
              ]
            : []),
        lookup('index', 'int', 'index', `The ${noun} index to look up.`),
        lookup('name', 'String', 'name', `The ${noun} name to look up.`),
    ].join('\n\n');
}
function javaNumber(value: number): string {
    return Number.isInteger(value) ? `${value}.0` : String(value);
}

function javaConstantValue(constant: TagConstant): string {
    if (constant.kind === 'vector2') {
        return `new Vector2(${javaNumber(constant.value.x)}, ${javaNumber(constant.value.y)})`;
    }
    if (constant.kind === 'box2') {
        const min = constant.value.min;
        const max = constant.value.max;
        return `new Box2(new Vector2(${javaNumber(min.x)}, ${javaNumber(min.y)}), new Vector2(${javaNumber(max.x)}, ${javaNumber(max.y)}))`;
    }
    return javaNumber(constant.value);
}

function javaConstants(constants: TagConstant[]): string {
    return constants
        .map(constant => {
            const type =
                constant.kind === 'vector2'
                    ? 'Vector2'
                    : constant.kind === 'box2'
                      ? 'Box2'
                      : 'double';
            const description =
                constant.description ?? `The ${constant.name} osu! storyboard convention value.`;
            return `${javaDoc(description, '    ')}    public static final ${type} ${constant.name} = ${javaConstantValue(constant)};`;
        })
        .join('\n\n');
}

function emitJava(contract: Contract): void {
    const dir = join(targets.java, 'moe', 'tochi', 'osbtk', 'client');
    clear(dir);
    emitJavaOptions(dir, contract);
    const runtimeBound = runtimeTags(contract);
    const allTags = [...new Set([...contract.operations.keys(), ...syntheticClientTags])].sort();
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
        const bound = isLayer || isSprite || isAnimation || isSample;
        const section = tagSection(tag, isRuntime);
        const outDir = join(dir, section);
        const baseOutDir = join(dir, 'base', section);
        mkdirSync(outDir, { recursive: true });
        mkdirSync(baseOutDir, { recursive: true });
        const models = new Set<string>();
        const optionNames = new Set<string>();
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
            if (info.kind === 'sceneCameraClient') models.add('SceneCameraValue');
            if (isLayer && ['sprite', 'animation'].includes(osbClientResultInfo(tag, op).kind)) {
                models.add('Handle');
            }
            if (isLayer && osbClientResultInfo(tag, op).kind === 'sample')
                models.add('SampleHandle');
            if (isSample && op.name === 'create') models.add('SampleHandle');
            if (isLayer && osbClientResultInfo(tag, op).kind === 'groupObject')
                models.add('LayerHandle');
            if (tag === 'Generator' && (op.name === 'getLayer' || op.name === 'createGroup')) {
                models.add('LayerHandle');
            }
            if (tag === 'Generator' && op.name === 'getSprite') models.add('Handle');
            const option = optionFor(contract, op);
            if (option) {
                if (option.properties.length > 0) optionNames.add(option.name);
                for (const property of option.properties) {
                    for (const ref of property.refs) models.add(ref);
                }
            }
        }
        const constants = tagConstants(contract, tag);
        if (constants.some(constant => constant.kind === 'vector2')) models.add('Vector2');
        if (constants.some(constant => constant.kind === 'box2')) models.add('Box2');
        const constantsText = constants.length > 0 ? javaConstants(constants) : '';
        const baseClientType = (name: string) =>
            `moe.tochi.osbtk.client.${tagSection(name, runtimeBound.has(name))}.${name}`;
        const apiField = isAnimation ? 'animationApi' : 'api';
        const baseMethodCalls = operations
            .map(op => {
                const option = optionFor(contract, op);
                const getter = javaGeneratorGetterMethod(tag, op, option, contract, baseClientType);
                if (getter) return getter;
                const hasOptions = (option?.properties.length ?? 0) > 0;
                let args = '';
                let call = '';
                if (isLayer && op.body === 'HandleRequest') {
                    args = 'int sprite';
                    call = javaRequest(tag, op.body, contract);
                } else if (bound && op.body === 'HandleRequest') {
                    call = javaRequest(tag, op.body, contract);
                } else if (option) {
                    args = hasOptions ? `${option.name} options` : '';
                    call = javaRequest(tag, option.source, contract);
                }
                const result = javaResult(tag, op.name, op, baseClientType);
                const name = javaMethodName(op.name);
                const apiMethod = javaApiMethodName(op.name);
                const info = osbClientResultInfo(tag, op);
                let text: string;
                if (isLayer && info.kind === 'sprite') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        Handle handle = ${apiField}.${apiMethod}(${call});\n        return createSpriteClient(handle.getLayer(), handle.getSprite());\n    }`;
                } else if (isLayer && info.kind === 'animation') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        Handle handle = ${apiField}.${apiMethod}(${call});\n        return createAnimationClient(handle.getLayer(), handle.getSprite());\n    }`;
                } else if (isLayer && osbClientResultInfo(tag, op).kind === 'sample') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        SampleHandle handle = ${apiField}.${apiMethod}(${call});\n        return createSampleClient(handle.getLayer(), handle.getSample());\n    }`;
                } else if (isLayer && osbClientResultInfo(tag, op).kind === 'groupObject') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        LayerHandle handle = ${apiField}.${apiMethod}(${call});\n        return createGroupClient(handle.getLayer());\n    }`;
                } else if (isSample && op.name === 'create') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        SampleHandle handle = ${apiField}.${apiMethod}(${call});\n        return createSampleClient(handle.getLayer(), handle.getSample());\n    }`;
                } else if (tag === 'Generator' && info.kind === 'groupClient') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        LayerHandle handle = ${apiField}.${apiMethod}(${call});\n        return createGroupClient(handle.getLayer());\n    }`;
                } else if (tag === 'Generator' && info.kind === 'audioClient') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        ${apiField}.${apiMethod}(${call});\n        return createAudioClient();\n    }`;
                } else if (
                    tag === 'Generator' &&
                    (info.kind === 'layerClient' || info.kind === 'spriteClient')
                ) {
                    const body =
                        info.kind === 'layerClient'
                            ? `LayerHandle handle = ${apiField}.${apiMethod}(${call});\n        return createLayerClient(handle.getLayer());`
                            : `Handle handle = ${apiField}.${apiMethod}(${call});\n        return createSpriteClient(handle.getLayer(), handle.getSprite());`;
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        ${body}\n    }`;
                } else if (info.kind === 'effectLayerClient') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        moe.tochi.osbtk.model.EffectLayer handle = ${apiField}.${apiMethod}(${call});\n        return createEffectLayerClient(handle.getLayer());\n    }`;
                } else if (info.kind === 'valueClient') {
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        return (${result}) createValueClient("${info.raw}", ${apiField}.${apiMethod}(${call}));\n    }`;
                } else if (info.kind === 'sceneCameraClient') {
                    text = `    public Object ${name}(${args}) throws ApiException {\n        return cameraValueClient(${apiField}.${apiMethod}(${call}));\n    }`;
                } else if (info.kind === 'void') {
                    text = `    public void ${name}(${args}) throws ApiException {\n        ${apiField}.${apiMethod}(${call});\n    }`;
                } else {
                    const access = info.property ? `.get${pascal(info.property)}()` : '';
                    text = `    public ${result} ${name}(${args}) throws ApiException {\n        return ${apiField}.${apiMethod}(${call})${access};\n    }`;
                }
                const overloads: string[] = [];
                if (op.name !== 'configure' && option && option.properties.length > 0) {
                    for (const set of overloadSets(op, option)) {
                        let combos: { param: OverloadParam; type: string }[][] = [[]];
                        for (const param of set) {
                            const property = param.property;
                            const branches = javaUnionBranches(contract, property.schema);
                            if (branches.length > 0) {
                                combos = combos.flatMap(combo =>
                                    branches.map(branch => [
                                        ...combo,
                                        { param, type: `moe.tochi.osbtk.model.${branch}` },
                                    ])
                                );
                            } else {
                                const rawType = javaType({
                                    name: property.name,
                                    property: property.schema,
                                    required: property.required,
                                });
                                const type = rawType.replace(
                                    new RegExp(`\\b${tag}\\b`, 'g'),
                                    `moe.tochi.osbtk.model.${tag}`
                                );
                                combos = combos.map(combo => [...combo, { param, type }]);
                            }
                        }
                        for (const combo of combos) {
                            const parameters = combo
                                .map(entry => `${entry.type} ${entry.param.name}`)
                                .join(', ');
                            const setters = combo
                                .flatMap(entry =>
                                    entry.param.fields.map(
                                        field => `.${field}(${entry.param.name})`
                                    )
                                )
                                .join('');
                            const invocation = set.rest
                                ? `${name}(${restParamName(set)}${setters}.build());`
                                : `${name}(${option.name}.builder()${setters}.build());`;
                            const body =
                                result === 'void'
                                    ? `        ${invocation}`
                                    : `        return ${invocation}`;
                            const doc = javaMethodDoc(
                                tag,
                                op,
                                option,
                                [
                                    ...set.map(param => ({
                                        name: param.name,
                                        description: parameterDescription(param.property),
                                    })),
                                    ...(set.rest
                                        ? [
                                              {
                                                  name: restParamName(set),
                                                  description:
                                                      'A builder holding the remaining options; the positional values above take precedence.',
                                              },
                                          ]
                                        : []),
                                ],
                                result !== 'void'
                            );
                            overloads.push(
                                `${doc}    public ${result} ${name}(${parameters}${set.rest ? `, ${option.name}.Builder ${restParamName(set)}` : ''}) throws ApiException {\n${body}\n    }`
                            );
                        }
                    }
                }
                const docParams =
                    isLayer && op.body === 'HandleRequest'
                        ? [{ name: 'sprite', description: 'The sprite handle.' }]
                        : hasOptions
                          ? [{ name: 'options', description: optionsDescription(option!) }]
                          : [];
                const doc = javaMethodDoc(tag, op, option, docParams, result !== 'void');
                return [...overloads, `${doc}${text}`].join('\n\n');
            })
            .join('\n\n');
        const baseMethodCallsText = isRuntime
            ? baseMethodCalls
            : baseMethodCalls
                  .replace(/\bpublic (?!static )/g, 'public static ')
                  .replace(/\bapi\./g, `new ${apiTag}API(configuration()).`);
        let baseCtor: string;
        if (isLayer) {
            baseCtor = `    private final ${tag}API api;\n    private final int handle;\n\n    /**\n     * Creates a ${tag.toLowerCase()} base client bound to a ${tag.toLowerCase()} handle.\n     *\n     * @param configuration the client configuration\n     * @param api the ${tag.toLowerCase()} API\n     * @param handle the ${tag.toLowerCase()} handle\n     */\n    protected ${tag}(ApiClient configuration, ${tag}API api, int handle) {\n        this.clientConfiguration = configuration;\n        this.api = api;\n        this.handle = handle;\n    }`;
        } else if (isAnimation) {
            baseCtor = `    private final AnimationAPI animationApi;\n\n    /**\n     * Creates an animation base client bound to a layer/sprite handle pair.\n     *\n     * @param configuration the client configuration\n     * @param api the animation API\n     * @param sprites the sprite API\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     */\n    protected Animation(ApiClient configuration, AnimationAPI api, SpriteAPI sprites, int layer, int sprite) {\n        super(configuration, sprites, layer, sprite);\n        this.animationApi = api;\n    }`;
        } else if (isSprite) {
            baseCtor = `    private final SpriteAPI api;\n    /** The bound layer handle. */\n    protected final int layer;\n    /** The bound sprite handle. */\n    protected final int sprite;\n\n    /**\n     * Creates a sprite base client bound to a layer/sprite handle pair.\n     *\n     * @param configuration the client configuration\n     * @param api the sprite API\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     */\n    protected Sprite(ApiClient configuration, SpriteAPI api, int layer, int sprite) {\n        this.clientConfiguration = configuration;\n        this.api = api;\n        this.layer = layer;\n        this.sprite = sprite;\n    }`;
        } else if (isSample) {
            baseCtor = `    private final SampleAPI api;\n    private final int layer;\n    private final int sample;\n\n    /**\n     * Creates a sample base client bound to a layer/sample handle pair.\n     *\n     * @param configuration the client configuration\n     * @param api the sample API\n     * @param layer the layer handle\n     * @param sample the sample handle\n     */\n    protected Sample(ApiClient configuration, SampleAPI api, int layer, int sample) {\n        this.clientConfiguration = configuration;\n        this.api = api;\n        this.layer = layer;\n        this.sample = sample;\n    }`;
        } else if (valueTag) {
            baseCtor = `${parent ? '' : '    /** The bound runtime value model. */\n    protected Object value;\n\n'}    private final ${tag}API api;\n\n    /**\n     * Creates a ${className} base client.\n     *\n     * @param configuration the client configuration\n     * @param api the ${tag} API\n     * @param value the bound runtime value model\n     */\n    protected ${className}(ApiClient configuration, ${tag}API api, Object value) {\n${parent ? `        super(configuration, new moe.tochi.osbtk.api.${parent}API(configuration), value);\n` : ''}        this.clientConfiguration = configuration;\n        this.api = api;\n        this.value = value;\n    }`;
        } else if (isRuntime) {
            baseCtor = `    private final ${tag}API api;\n\n    /**\n     * Creates a ${className} base client.\n     *\n     * @param configuration the client configuration\n     * @param api the ${tag} API\n     */\n    protected ${className}(ApiClient configuration, ${tag}API api) {\n        this.clientConfiguration = configuration;\n        this.api = api;\n    }`;
        } else {
            baseCtor = `    /**\n     * Returns the stateless native bridge configuration resolved by the superset.\n     *\n     * @return the stateless API client\n     */\n    protected static ApiClient configuration() {\n        return ClientSessions.statelessConfiguration();\n    }`;
        }
        const baseHooks: string[] = [];
        if (tag === 'Generator') {
            baseHooks.push(
                '    /**\n     * Creates the public layer client for a layer handle.\n     *\n     * @param handle the layer handle\n     * @return the public layer client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Layer createLayerClient(int handle);',
                '    /**\n     * Creates the public group client for a layer handle.\n     *\n     * @param handle the group handle\n     * @return the public group client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Group createGroupClient(int handle);',
                '    /**\n     * Creates the public sprite client for a layer/sprite handle pair.\n     *\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     * @return the public sprite client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Sprite createSpriteClient(int layer, int sprite);',
                '    /**\n     * Creates the public audio client sharing this generator runtime.\n     *\n     * @return the public audio client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Audio createAudioClient();'
            );
        } else if (isLayer) {
            baseHooks.push(
                '    /**\n     * Creates the public sprite client for a layer/sprite handle pair.\n     *\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     * @return the public sprite client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Sprite createSpriteClient(int layer, int sprite);',
                '    /**\n     * Creates the public animation client for a layer/sprite handle pair.\n     *\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     * @return the public animation client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Animation createAnimationClient(int layer, int sprite);',
                '    /**\n     * Creates the public sample client for a layer/sample handle pair.\n     *\n     * @param layer the layer handle\n     * @param sample the sample handle\n     * @return the public sample client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Sample createSampleClient(int layer, int sample);',
                '    /**\n     * Creates the public group client for a child group handle.\n     *\n     * @param handle the child group handle\n     * @return the public group client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Group createGroupClient(int handle);'
            );
        } else if (isSample) {
            baseHooks.push(
                '    /**\n     * Creates the public sample client for a layer/sample handle pair.\n     *\n     * @param layer the layer handle\n     * @param sample the sample handle\n     * @return the public sample client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.Sample createSampleClient(int layer, int sample);'
            );
        } else if (tag === 'StoryboardObjectGenerator') {
            baseHooks.push(
                '    /**\n     * Creates the public effect-layer client for a layer handle.\n     *\n     * @param handle the layer handle\n     * @return the public effect-layer client\n     */\n    protected abstract moe.tochi.osbtk.client.runtime.EffectLayer createEffectLayerClient(int handle);'
            );
        }
        if (tag === 'Generator' || (valueTag && !parent)) {
            baseHooks.push(
                '    /** Wraps a runtime value factory result as its public client. */\n    protected Object createValueClient(String tag, Object value) {\n        return value;\n    }\n\n    /** Wraps a scene camera lookup result as its public client. */\n    protected Object cameraValueClient(Object value) {\n        return value;\n    }'
            );
            if (valueTag && !parent) {
                baseHooks.push(
                    '    /** Coerces the bound runtime value model to a generated request property model. */\n    protected static <T> T bindValue(Class<T> model, Object value) {\n        if (value == null) {\n            return null;\n        }\n        if (model.isInstance(value)) {\n            return model.cast(value);\n        }\n        com.google.gson.Gson gson = moe.tochi.osbtk.JSON.getGson();\n        com.google.gson.JsonObject source = gson.toJsonTree(value).getAsJsonObject();\n        com.google.gson.JsonObject merged;\n        try {\n            java.lang.reflect.Field field = model.getField("openapiFields");\n            @SuppressWarnings("unchecked")\n            java.util.Set<String> allowed = (java.util.Set<String>) field.get(null);\n            merged = gson.toJsonTree(model.getDeclaredConstructor().newInstance()).getAsJsonObject();\n            for (java.util.Map.Entry<String, com.google.gson.JsonElement> entry : source.entrySet()) {\n                if (allowed.contains(entry.getKey()) && !entry.getValue().isJsonNull()) {\n                    merged.add(entry.getKey(), entry.getValue());\n                }\n            }\n        } catch (Exception error) {\n            throw new IllegalStateException("Cannot bind runtime value to " + model.getName(), error);\n        }\n        return gson.fromJson(merged, model);\n    }'
                );
            }
        }
        const baseAccessors = isLayer
            ? `\n    /**\n     * Returns the ${tag === 'Group' ? 'group' : 'layer'} handle.\n     *\n     * @return the handle\n     */\n    public int handle() {\n        return this.handle;\n    }`
            : isSprite
              ? `\n    /**\n     * Returns the layer handle.\n     *\n     * @return the layer handle\n     */\n    public int layer() {\n        return this.layer;\n    }\n\n    /**\n     * Returns the sprite handle.\n     *\n     * @return the sprite handle\n     */\n    public int sprite() {\n        return this.sprite;\n    }`
              : isSample
                ? `\n    /**\n     * Returns the layer handle.\n     *\n     * @return the layer handle\n     */\n    public int layer() {\n        return this.layer;\n    }\n\n    /**\n     * Returns the sample handle.\n     *\n     * @return the sample handle\n     */\n    public int sample() {\n        return this.sample;\n    }`
                : '';
        const baseImports = `package moe.tochi.osbtk.client.base.${section};\n\nimport moe.tochi.osbtk.ApiClient;\nimport moe.tochi.osbtk.ApiException;\nimport moe.tochi.osbtk.ClientLease;\nimport moe.tochi.osbtk.ClientSessions;\nimport moe.tochi.osbtk.api.${apiTag}API;\n${isAnimation ? 'import moe.tochi.osbtk.api.SpriteAPI;\n' : ''}${
            ['Sprite', 'Group'].includes(tag)
                ? `import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.EasingValue;
`
                : ''
        }${[...models]
            .filter(type => type !== tag)
            .sort()
            .map(type => `import moe.tochi.osbtk.model.${type};`)
            .join('\n')}\n${[...optionNames]
            .sort()
            .map(type => `import moe.tochi.osbtk.client.${type};`)
            .join('\n')}\nimport java.util.List;\nimport java.util.Map;\n\n`;
        let baseText: string;
        if (!isRuntime) {
            baseText = `${baseImports}/**\n * The abstract stateless OsbClient \`${className}\` base client.\n */\npublic abstract class ${className}${parent ? ` extends ${parent}` : ''} {\n${baseCtor}${constantsText ? `\n\n${constantsText}` : ''}\n\n${baseMethodCallsText}\n}\n`;
        } else {
            const runtimeLifecycle = isAnimation
                ? ''
                : `\n    private ClientLease clientLease;\n    private boolean clientClosed;\n\n    /**\n     * The API client used to construct child clients.\n     */\n    protected ApiClient clientConfiguration;\n\n    /**\n     * Registers the bridge session owned by this client.\n     *\n     * @param lease the client lease\n     */\n    protected void initializeClient(ClientLease lease) {\n        this.clientLease = lease;\n        this.clientConfiguration = lease.apiClient();\n    }\n\n    /**\n     * Whether this client has been closed.\n     *\n     * @return true when closed\n     */\n    public boolean isClosed() {\n        return clientClosed;\n    }\n\n    /**\n     * Releases the native bridge session owned by this client.\n     */\n    @Override\n    public void close() {\n        if (clientClosed) {\n            return;\n        }\n        clientClosed = true;\n        if (clientLease != null) {\n            clientLease.close();\n        }\n    }`;
            baseText = `${baseImports}/**\n * The abstract OsbClient \`${className}\` base client.\n */\npublic abstract class ${className}${isAnimation ? ' extends Sprite' : valueTag && parent ? ' extends ' + parent : ''} implements AutoCloseable {\n${baseCtor}${runtimeLifecycle}${baseAccessors}\n${baseHooks.length ? `\n${baseHooks.join('\n\n')}\n` : ''}\n${baseMethodCallsText}${tag === 'Sprite' ? `\n\n${javaSpriteExtras()}` : tag === 'Group' ? `\n\n${javaGroupExtras()}` : ''}\n}\n`;
        }
        writeFileSync(join(baseOutDir, `${className}.java`), baseText, 'utf8');

        // ---------------------------------------------------------------------
        // Public superset class.
        // ---------------------------------------------------------------------
        const doc = (text: string) => javaDoc(text, '    ');
        const publicHeader = `package moe.tochi.osbtk.client.${section};\n\nimport moe.tochi.osbtk.ApiClient;\nimport moe.tochi.osbtk.ApiException;\nimport moe.tochi.osbtk.ClientLease;\nimport moe.tochi.osbtk.ClientSessions;\n${tag === 'Generator' || valueTag ? 'import moe.tochi.osbtk.client.GeneratorOptions;\n' : ''}${isAnimation ? 'import moe.tochi.osbtk.api.SpriteAPI;\n' : ''}import moe.tochi.osbtk.api.${apiTag}API;\nimport java.util.List;\n\n`;
        let publicText: string;
        if (!isRuntime) {
            publicText = `${publicHeader}${javaDoc(`The abstract stateless OsbClient \`${className}\` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.`)}public abstract class ${className} extends moe.tochi.osbtk.client.base.${section}.${className} {\n    /**\n     * Returns the shared stateless native bridge configuration.\n     *\n     * @return the shared stateless API client\n     */\n    protected static ApiClient configuration() {\n        return ClientSessions.statelessConfiguration();\n    }\n}\n`;
            writeFileSync(join(outDir, `${className}.java`), publicText, 'utf8');
            continue;
        }
        const ctor = (docText: string, signature: string, body: string) =>
            `${doc(docText)}    public ${className}(${signature}) {\n${body}\n    }`;
        let publicCtors = '';
        let baseCall = '';
        let implCtorParams = '';
        let implSuperArgs = '';
        if (tag === 'Generator') {
            publicCtors = `${ctor('Creates a new `Generator` client bound to a live native runtime. Remember to close or dispose this generator after use when you initialize it explicitly.', '', '        this(GeneratorOptions.builder().build());')}\n\n${ctor('Creates a new `Generator` client with the given storyboard resolution. Remember to close or dispose this generator after use when you initialize it explicitly.', 'double width, double height', '        this(GeneratorOptions.builder().width(width).height(height).build());')}\n\n${ctor('Creates a new `Generator` client with the given storyboard width and the default height. Remember to close or dispose this generator after use when you initialize it explicitly.', 'double width', '        this(width, 480.0);')}\n\n${ctor('Creates a new `Generator` client using the given options. Remember to close or dispose this generator after use when you initialize it explicitly.', 'GeneratorOptions options', '        this(ClientSessions.runtime(\n                java.util.Objects.requireNonNull(options, "options").configuration,\n                options.width != null ? options.width : 640.0,\n                options.height != null ? options.height : 480.0,\n                options.filesystem));')}`;
            baseCall = `    private ${className}(ClientLease lease) {\n        super(lease.apiClient(), new ${tag}API(lease.apiClient()));\n        initializeClient(lease);\n    }`;
        } else {
            const factoryParams = isLayer
                ? 'int handle'
                : isAnimation || isSprite
                  ? 'int layer, int sprite'
                  : isSample
                    ? 'int layer, int sample'
                    : '';
            const factoryArgs = isLayer
                ? 'handle'
                : isAnimation || isSprite
                  ? 'layer, sprite'
                  : isSample
                    ? 'layer, sample'
                    : '';
            implCtorParams = valueTag
                ? 'ClientLease lease, Object value'
                : isLayer
                  ? 'ClientLease lease, int handle'
                  : isAnimation || isSprite
                    ? 'ClientLease lease, int layer, int sprite'
                    : isSample
                      ? 'ClientLease lease, int layer, int sample'
                      : 'ClientLease lease';
            implSuperArgs = valueTag
                ? `lease.apiClient(), new ${tag}API(lease.apiClient()), lease, value`
                : isLayer
                  ? `lease.apiClient(), new ${tag}API(lease.apiClient()), lease, handle`
                  : isAnimation
                    ? `lease.apiClient(), new AnimationAPI(lease.apiClient()), new SpriteAPI(lease.apiClient()), lease, layer, sprite`
                    : isSprite
                      ? `lease.apiClient(), new SpriteAPI(lease.apiClient()), lease, layer, sprite`
                      : isSample
                        ? `lease.apiClient(), new SampleAPI(lease.apiClient()), lease, layer, sample`
                        : `lease.apiClient(), new ${tag}API(lease.apiClient()), lease`;
            const ctorParams = valueTag
                ? `ApiClient configuration, ${tag}API api, ClientLease lease, Object value`
                : isLayer
                  ? `ApiClient configuration, ${tag}API api, ClientLease lease, int handle`
                  : isAnimation
                    ? 'ApiClient configuration, AnimationAPI api, SpriteAPI sprites, ClientLease lease, int layer, int sprite'
                    : isSprite
                      ? 'ApiClient configuration, SpriteAPI api, ClientLease lease, int layer, int sprite'
                      : isSample
                        ? 'ApiClient configuration, SampleAPI api, ClientLease lease, int layer, int sample'
                        : `ApiClient configuration, ${tag}API api, ClientLease lease`;
            const superArgs = valueTag
                ? 'configuration, api, value'
                : isLayer
                  ? 'configuration, api, handle'
                  : isAnimation
                    ? 'configuration, api, sprites, layer, sprite'
                    : isSprite
                      ? 'configuration, api, layer, sprite'
                      : isSample
                        ? 'configuration, api, layer, sample'
                        : 'configuration, api';
            const createClientParams = isLayer
                ? '* @param handle the layer or group handle\n     '
                : isAnimation || isSprite
                  ? '* @param layer the layer handle\n     * @param sprite the sprite handle\n     '
                  : isSample
                    ? '* @param layer the layer handle\n     * @param sample the sample handle\n     '
                    : '';
            const valuePublicCtors = valueTag
                ? `${ctor(`Creates a new \`${className}\` client bound to a live native runtime.`, '', '        this(GeneratorOptions.builder().build());')}\n\n${ctor(`Creates a new \`${className}\` client bound to a runtime value.`, 'Object value', '        this(value, GeneratorOptions.builder().build());')}\n\n${ctor(`Creates a new \`${className}\` client using the given options.`, 'GeneratorOptions options', '        this(ClientSessions.runtime(\n                java.util.Objects.requireNonNull(options, "options").configuration,\n                options.width != null ? options.width : 640.0,\n                options.height != null ? options.height : 480.0,\n                options.filesystem), (Object) null);')}\n\n${ctor(`Creates a new \`${className}\` client bound to a runtime value using the given options.`, 'Object value, GeneratorOptions options', '        this(ClientSessions.runtime(\n                java.util.Objects.requireNonNull(options, "options").configuration,\n                options.width != null ? options.width : 640.0,\n                options.height != null ? options.height : 480.0,\n                options.filesystem), value);')}\n\n    private ${className}(ClientLease lease, Object value) {\n        this(lease.apiClient(), new ${tag}API(lease.apiClient()), lease, value);\n    }\n\n`
                : '';
            publicCtors = valueTag
                ? `${valuePublicCtors}    ${className}(${ctorParams}) {\n        super(${superArgs});\n        initializeClient(lease);\n    }\n\n    /**\n     * Creates a ${className} client on a live runtime session.\n     *\n     * @param apiClient the API client\n     * @return the ${className} client\n     */\n    public static ${className} createClient(ApiClient apiClient) {\n        return createClient(apiClient, null);\n    }\n\n    /**\n     * Creates a ${className} client bound to a runtime value.\n     *\n     * @param apiClient the API client\n     * @param value the bound runtime value\n     * @return the ${className} client\n     */\n    public static ${className} createClient(ApiClient apiClient, Object value) {\n        return new ${className}Impl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);\n    }`
                : `${valuePublicCtors}    ${className}(${ctorParams}) {\n        super(${superArgs});\n        initializeClient(lease);\n    }\n\n    /**\n     * Creates a ${className} client on a live runtime session.\n     *\n     * @param apiClient the API client\n     ${createClientParams}* @return the ${className} client\n     */\n    public static ${className} createClient(ApiClient apiClient${factoryParams ? `, ${factoryParams}` : ''}) {\n        return new ${className}Impl(ClientSessions.runtime(apiClient, 640.0, 480.0)${factoryArgs ? `, ${factoryArgs}` : ''});\n    }`;
        }
        const publicHooks: string[] = [];
        if (tag === 'Generator') {
            publicHooks.push(
                `    /**\n     * Creates the public layer client for a layer handle.\n     *\n     * @param handle the layer handle\n     * @return the public layer client\n     */\n    @Override\n    protected Layer createLayerClient(int handle) {\n        return Layer.createClient(clientConfiguration, handle);\n    }`,
                `    /**\n     * Creates the public group client for a layer handle.\n     *\n     * @param handle the group handle\n     * @return the public group client\n     */\n    @Override\n    protected Group createGroupClient(int handle) {\n        return Group.createClient(clientConfiguration, handle);\n    }`,
                `    /**\n     * Creates the public sprite client for a layer/sprite handle pair.\n     *\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     * @return the public sprite client\n     */\n    @Override\n    protected Sprite createSpriteClient(int layer, int sprite) {\n        return Sprite.createClient(clientConfiguration, layer, sprite);\n    }`,
                `    /**\n     * Creates the public audio client sharing this generator runtime.\n     *\n     * @return the bound audio client\n     */\n    @Override\n    protected Audio createAudioClient() {\n        return Audio.createClient(clientConfiguration);\n    }`
            );
        } else if (isLayer) {
            publicHooks.push(
                `    /**\n     * Creates the public sprite client for a layer/sprite handle pair.\n     *\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     * @return the public sprite client\n     */\n    @Override\n    protected Sprite createSpriteClient(int layer, int sprite) {\n        return Sprite.createClient(clientConfiguration, layer, sprite);\n    }`,
                `    /**\n     * Creates the public animation client for a layer/sprite handle pair.\n     *\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     * @return the public animation client\n     */\n    @Override\n    protected Animation createAnimationClient(int layer, int sprite) {\n        return Animation.createClient(clientConfiguration, layer, sprite);\n    }`,
                `    /**\n     * Creates the public sample client for a layer/sample handle pair.\n     *\n     * @param layer the layer handle\n     * @param sample the sample handle\n     * @return the public sample client\n     */\n    @Override\n    protected Sample createSampleClient(int layer, int sample) {\n        return Sample.createClient(clientConfiguration, layer, sample);\n    }`,
                `    /**\n     * Creates the public group client for a child group handle.\n     *\n     * @param handle the child group handle\n     * @return the public group client\n     */\n    @Override\n    protected Group createGroupClient(int handle) {\n        return Group.createClient(clientConfiguration, handle);\n    }`
            );
        } else if (isSample) {
            publicHooks.push(
                `    /**\n     * Creates the public sample client for a layer/sample handle pair.\n     *\n     * @param layer the layer handle\n     * @param sample the sample handle\n     * @return the public sample client\n     */\n    @Override\n    protected Sample createSampleClient(int layer, int sample) {\n        return Sample.createClient(clientConfiguration, layer, sample);\n    }`
            );
        } else if (
            tag === 'StoryboardObjectGenerator' ||
            ancestorsOf(tag).includes('StoryboardObjectGenerator')
        ) {
            publicHooks.push(
                `    /**\n     * Creates the public effect-layer client for a layer handle.\n     *\n     * @param handle the layer handle\n     * @return the public effect-layer client\n     */\n    @Override\n    protected EffectLayer createEffectLayerClient(int handle) {\n        return EffectLayer.createClient(clientConfiguration, handle);\n    }`
            );
        }
        if (tag === 'Generator' || valueTag) {
            const cases = [...valueResultTags]
                .sort()
                .map(resultTag => {
                    const runtimeClass = `moe.tochi.osbtk.client.runtime.${resultTag}`;
                    return `        if ("${resultTag}".equals(tag)) {\n            return ${runtimeClass}.createClient(clientConfiguration, value);\n        }`;
                })
                .join('\n');
            publicHooks.push(
                `    /** Wraps a runtime value factory result as its public client. */\n    @Override\n    protected Object createValueClient(String tag, Object value) {\n${cases}\n        throw new IllegalArgumentException("Unknown runtime value client: " + tag);\n    }`,
                `    /** Wraps a scene camera lookup result as its public client. */\n    @Override\n    protected Object cameraValueClient(Object rawValue) {\n        if (rawValue == null) {\n            return null;\n        }\n        moe.tochi.osbtk.model.SceneCameraValue value = (moe.tochi.osbtk.model.SceneCameraValue) rawValue;\n        if (value.getCamera2d() != null) {\n            return Camera2d.createClient(clientConfiguration, value.getCamera2d());\n        }\n        return Camera3d.createClient(clientConfiguration, value.getCamera3d());\n    }`
            );
        }
        const classDoc =
            tag === 'Generator'
                ? `The OsbClient \`Generator\` client. This is the only runtime client initialized explicitly. Remember to call \`close()\` after use to release its native runtime.`
                : `The abstract OsbClient \`${className}\` client. Obtain an instance from the \`Generator\` or another runtime factory; it cannot be initialized explicitly.`;
        const classBody = `${javaDoc(classDoc)}public ${tag === 'Generator' || valueTag ? '' : 'abstract '}class ${className} extends moe.tochi.osbtk.client.base.${section}.${className} implements AutoCloseable {\n${publicCtors}${baseCall ? `\n\n${baseCall}` : ''}\n\n    /**\n     * Whether \`value\` is a \`${className}\` client.\n     *\n     * @param value the value to test\n     * @return true when the value is a \`${className}\` client\n     */\n    public static boolean instanceOf(Object value) {\n        return value instanceof moe.tochi.osbtk.client.base.${section}.${className};\n    }\n${valueTag ? '\n    /** Returns the bound runtime value model. */\n    public Object value() {\n        return value;\n    }\n' : ''}${publicHooks.length ? `\n${publicHooks.join('\n\n')}\n` : ''}${tag === 'Generator' ? `\n    /**\n     * Creates a Sprite client bound to a layer/sprite handle pair on this runtime.\n     *\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     * @return the public sprite client\n     */\n    public Sprite sprite(int layer, int sprite) {\n        return Sprite.createClient(clientConfiguration, layer, sprite);\n    }\n` : ''}\n}`;
        const implBlock =
            tag === 'Generator'
                ? ''
                : `\n\nclass ${className}Impl extends ${className} {\n    ${className}Impl(${implCtorParams}) {\n        super(${implSuperArgs});\n    }\n}`;
        publicText = `${publicHeader}${classBody}${implBlock}\n`;
        writeFileSync(join(outDir, `${className}.java`), publicText, 'utf8');
    }
}

export function emitJavaClient(): void {
    emitJava(readContract());
}

/** Renames the value parameters of a sprite command helper to the command's names. */
function javaRenameCommandParams(text: string, name: string): string {
    const names = commandValueNames(name.charAt(0).toLowerCase() + name.slice(1));
    return text.replace(/(?<![\w.'"])(start|end|value)(?![\w'"(])/g, word =>
        word === 'start' ? names.start : word === 'end' ? names.end : names.single
    );
}
