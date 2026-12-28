import { writeFileSync as writeFile } from 'node:fs';

import {
    clientSegments,
    modelSegments,
    relativeSpecifier,
    tagCategory,
    tagSection,
} from '../../layout';
import { jsdoc, operationSummary, osbClientResultInfo } from '../shared';
import type { Contract, Operation, OptionModel, OptionProperty, TagConstant } from '../shared';

/** Drops import specifiers a generated file never references (and imports left empty). */
export function pruneUnusedImports(text: string): string {
    const importPattern = /^import (type )?\{([^}]*)\} from '([^']+)';\n/gm;
    const body = text
        .replace(importPattern, '')
        .replace(/\/\*[\s\S]*?\*\//g, '')
        .replace(/\/\/.*$/gm, '')
        .replace(/'(?:[^'\\\n]|\\.)*'|"(?:[^"\\\n]|\\.)*"/g, "''");
    const used = (name: string) =>
        new RegExp(`(?<![\\w$.])${name.replace(/\$/g, '\\$')}(?![\\w$])`).test(body);
    return text.replace(
        importPattern,
        (_whole, typeOnly: string | undefined, list: string, from: string) => {
            const kept = list
                .split(',')
                .map(part => part.trim())
                .filter(Boolean)
                .filter(part =>
                    used(
                        part
                            .split(/\s+as\s+/)
                            .pop()!
                            .replace(/^type\s+/, '')
                    )
                );
            if (kept.length === 0) return '';
            const multiline = list.includes('\n');
            const names = multiline ? `\n    ${kept.join(',\n    ')},\n` : ` ${kept.join(', ')} `;
            return `import ${typeOnly ?? ''}{${names}} from '${from}';\n`;
        }
    );
}

/** Tags whose operations read or write files, so their stateless client must
 * first install the platform file host (`ioConfiguration`). */
export function usesFileHost(tag: string): boolean {
    return tag === 'IO' || tag === 'Sqlite';
}

export function writeFileSync(path: string, text: string, encoding: 'utf8'): void {
    writeFile(path, path.endsWith('.ts') ? pruneUnusedImports(text) : text, encoding);
}

/**
 * Whether a generated TypeScript client method remains asynchronous. The bridge
 * is synchronous except for the file IO async/default split and the two media
 * operations whose host ffmpeg/WebCodecs work is asynchronous.
 */
export function tsAsyncOperation(tag: string, op: Operation): boolean {
    return (
        tag === 'IO' ||
        (tag === 'Media' && (op.name === 'info' || op.name === 'exportStoryboardVideo'))
    );
}

export type TsTypeMapper = (type: string) => string;

export const identityType: TsTypeMapper = type => type;

export function tsModelAliasResolver(aliases: Map<string, string>): TsTypeMapper {
    const entries = [...aliases.entries()].sort((a, b) => b[0].length - a[0].length);
    return type => {
        let mapped = type;
        for (const [name, alias] of entries) {
            mapped = mapped.replace(new RegExp(`\\b${name}\\b`, 'g'), alias);
        }
        return mapped;
    };
}

export function tsPropertyType(
    property: OptionProperty,
    modelType: TsTypeMapper = identityType
): string {
    return `${modelType(property.type)}${property.nullable ? ' | null' : ''}`;
}

export function isLayerCreateOption(option: OptionModel, property: OptionProperty): boolean {
    return (
        option.source.includes('Create') &&
        property.name === 'layer' &&
        (property.type === 'string' || property.type === 'OsbLayer')
    );
}

export function tsPropertyTypeFor(
    option: OptionModel,
    property: OptionProperty,
    modelType: TsTypeMapper = identityType
): string {
    if (isLayerCreateOption(option, property)) {
        return `Layer | OsbLayer | string${property.nullable ? ' | null' : ''}`;
    }
    if (property.schema?.['x-osbtk-bytes']) {
        return `Uint8Array${property.nullable ? ' | null' : ''}`;
    }
    if (
        property.name === 'easing' &&
        (property.refs.includes('EasingValue') ||
            option.source === 'CommandRequest' ||
            option.source === 'GroupCommandRequest')
    ) {
        return `CommandEasing${property.nullable ? ' | null' : ''}`;
    }
    if (property.name === 'filesystem') {
        return `${modelType(property.type)} | IOContext${property.nullable ? ' | null' : ''}`;
    }
    return tsPropertyType(property, modelType);
}

export const commandEasingHelpers = `
/** A cubic-bezier easing input: the \`CubicBezierEasing\` model or \`[x1, y1, x2, y2]\`. */
export type CubicBezierEasingInput = CubicBezierEasing | readonly [number, number, number, number];

/** An easing accepted by command helpers: a named easing, an \`Easing\` wrapper, a cubic-bezier model, or its control points. */
export type CommandEasing = OsbEasing | Easing | CubicBezierEasingInput;

/** Whether \`value\` is an inline cubic-bezier easing input. */
export function isCubicBezierEasingInput(value: unknown): value is CubicBezierEasingInput {
    return Array.isArray(value) || (typeof value === 'object' && value !== null && 'x1' in value);
}

/** Whether \`value\` is an accepted command easing input. */
export function isCommandEasing(value: unknown): value is CommandEasing {
    return typeof value === 'string' || isCubicBezierEasingInput(value) ||
        (typeof value === 'object' && value !== null && 'value' in value);
}

function toCubicBezier(value: CubicBezierEasingInput): CubicBezierEasing {
    if (Array.isArray(value)) {
        return { x1: value[0], y1: value[1], x2: value[2], y2: value[3], intensity: 1 };
    }
    return value as CubicBezierEasing;
}

/** Normalizes a command easing into the unified wire easing value. */
export function normalizeCommandEasing(
    easing: CommandEasing | null | undefined
): OsbEasing | Easing | CubicBezierEasing {
    if (easing === null || easing === undefined) return 'None' as OsbEasing;
    if (typeof easing === 'string') return easing as OsbEasing;
    if (isCubicBezierEasingInput(easing)) return toCubicBezier(easing);
    const wrapper = easing as Easing;
    return { value: wrapper.value, intensity: wrapper.intensity ?? 1 };
}
`;

export function tsConstantLiteral(constant: TagConstant): string {
    if (constant.kind === 'vector2') {
        return `{ x: ${constant.value.x}, y: ${constant.value.y} }`;
    }
    if (constant.kind === 'box2') {
        const min = constant.value.min;
        const max = constant.value.max;
        return `{ min: { x: ${min.x}, y: ${min.y} }, max: { x: ${max.x}, y: ${max.y} } }`;
    }
    return String(constant.value);
}

export function tsConstants(constants: TagConstant[]): string {
    return constants
        .map(constant => {
            const type =
                constant.kind === 'vector2'
                    ? 'Vector2'
                    : constant.kind === 'box2'
                      ? 'Box2'
                      : 'number';
            const doc = jsdoc(
                constant.description ?? `The ${constant.name} osu! storyboard convention value.`,
                '    '
            );
            return `${doc}    static readonly ${constant.name}: ${type} = ${tsConstantLiteral(constant)};`;
        })
        .join('\n\n');
}

export function tsGuardName(option: OptionModel): string {
    return `is${option.name}`;
}

export function tsGuard(option: OptionModel): string {
    const keys = option.properties.filter(property => property.required);
    const names = (keys.length ? keys : option.properties).map(
        property => `'${property.name}' in value`
    );
    const check = names.join(keys.length ? ' && ' : ' || ');
    return `export function ${tsGuardName(option)}(value: unknown): value is ${option.name} {\n    return typeof value === 'object' && value !== null && (${check});\n}`;
}

export function tsResultType(
    tag: string,
    op: Operation,
    clientType: (name: string) => string = name => name,
    modelType: TsTypeMapper = identityType
): string {
    let info = osbClientResultInfo(tag, op);
    if (
        tag === 'StoryboardObjectGenerator' &&
        (op.name === 'createEffectLayer' || op.name === 'getEffectLayer')
    ) {
        info = { kind: 'effectLayerClient' };
    }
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
            return 'void';
        case 'bool':
            return 'boolean';
        case 'int':
        case 'float':
        case 'layer':
            return 'number';
        case 'string':
            return 'string';
        case 'point':
            return 'Vector2 | null';
        case 'unknown':
            return 'unknown';
        case 'numberArray':
            return 'number[]';
        case 'model': {
            const raw = info.raw ? modelType(info.raw) : info.raw;
            return `${raw}${info.nullable ? ' | null' : ''}`;
        }
        case 'modelArray': {
            const raw = info.raw ? modelType(info.raw) : info.raw;
            return `${raw}[]`;
        }
        case 'valueClient':
            return clientType(info.raw ?? tag);
        case 'sceneCameraClient':
            return `${clientType('Camera2d')} | ${clientType('Camera3d')}`;
        case 'effectLayerClient':
            return clientType('EffectLayer');
        default: {
            const mapped = info.raw ? modelType(info.raw) : info.raw;
            const raw = mapped === tag ? `${tag}Model` : mapped;
            return info.array ? `${raw}[]` : (raw ?? 'void');
        }
    }
}

/** One JSDoc block with a summary, parameter docs and an optional return doc. */
export function tsDoc(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    params: { name: string; description: string }[],
    indent = '    '
): string {
    const oneLine = (text: string) => text.replace(/\s+/g, ' ').trim();
    const lines = [`${indent}/**`, `${indent} * ${oneLine(operationSummary(tag, op, option))}`];
    if (params.length > 0) lines.push(`${indent} *`);
    for (const param of params) {
        lines.push(`${indent} * @param ${param.name} ${oneLine(param.description)}`);
    }
    if (op.responseDescription) {
        lines.push(`${indent} *`, `${indent} * @returns ${oneLine(op.responseDescription)}`);
    }
    lines.push(`${indent} */`);
    return `${lines.join('\n')}\n`;
}

export const tsReserved = new Set([
    'break',
    'case',
    'catch',
    'class',
    'const',
    'continue',
    'debugger',
    'default',
    'delete',
    'do',
    'else',
    'enum',
    'export',
    'extends',
    'false',
    'finally',
    'for',
    'function',
    'if',
    'import',
    'in',
    'instanceof',
    'new',
    'null',
    'return',
    'super',
    'switch',
    'this',
    'throw',
    'true',
    'try',
    'typeof',
    'var',
    'void',
    'while',
    'with',
    'yield',
    'let',
    'static',
    'implements',
    'interface',
    'package',
    'private',
    'protected',
    'public',
    'await',
]);

export function tsParamName(name: string): string {
    return tsReserved.has(name) ? `_${name}` : name;
}

export function tsApiMethodName(name: string): string {
    // OpenAPI Generator escapes operation methods that collide with built-in
    // names (`boolean`, `new`, `exists`) with a leading underscore.
    return name === 'boolean'
        ? '_boolean'
        : name === 'new'
          ? '_new'
          : name === 'exists'
            ? '_exists'
            : name;
}
