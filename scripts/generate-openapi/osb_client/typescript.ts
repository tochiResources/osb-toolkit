import { mkdirSync, writeFileSync as writeFile } from 'node:fs';
import { join } from 'node:path';

import {
  clientSegments,
  modelSegments,
  relativeSpecifier,
  tagCategory,
  tagSection,
} from '../layout';
import { targets } from '../shared';
import {
  ancestorsOf,
  clientName,
  osbClientResultInfo,
  clear,
  isValueTag,
  valueRequestBinding,
  jsdoc,
  operationSummary,
  optionFor,
  optionsDescription,
  orderedProperties,
  overloadSets,
  restParamName,
  ownOperations,
  parentOf,
  runtimeValueTags,
  syntheticClientTags,
  parameterDescription,
  commandValueNames,
  readContract,
  runtimeTags,
  tagConstants,
  valueModelName,
} from './shared';
import type { Contract, Operation, OptionModel, OptionProperty, TagConstant } from './shared';

/** Drops import specifiers a generated file never references (and imports left empty). */
export function pruneUnusedImports(text: string): string {
  const importPattern = /^import (type )?\{([^}]*)\} from '([^']+)';\n/gm;
  const body = text
    .replace(importPattern, '')
    .replace(/\/\*[\s\S]*?\*\//g, '')
    .replace(/\/\/.*$/gm, '')
    .replace(/'(?:[^'\\\n]|\\.)*'|"(?:[^"\\\n]|\\.)*"/g, "''");
  const used = (name: string) => new RegExp(`(?<![\\w$.])${name.replace(/\$/g, '\\$')}(?![\\w$])`).test(body);
  return text.replace(importPattern, (_whole, typeOnly: string | undefined, list: string, from: string) => {
    const kept = list
      .split(',')
      .map(part => part.trim())
      .filter(Boolean)
      .filter(part => used(part.split(/\s+as\s+/).pop()!.replace(/^type\s+/, '')));
    if (kept.length === 0) return '';
    const multiline = list.includes('\n');
    const names = multiline ? `\n    ${kept.join(',\n    ')},\n` : ` ${kept.join(', ')} `;
    return `import ${typeOnly ?? ''}{${names}} from '${from}';\n`;
  });
}


/** Tags whose operations read or write files, so their stateless client must
 * first install the platform file host (`ioConfiguration`). */
function usesFileHost(tag: string): boolean {
  return tag === 'IO' || tag === 'Sqlite';
}

function writeFileSync(path: string, text: string, encoding: 'utf8'): void {
  writeFile(path, path.endsWith('.ts') ? pruneUnusedImports(text) : text, encoding);
}

export type TsTypeMapper = (type: string) => string;

const identityType: TsTypeMapper = type => type;

function tsModelAliasResolver(aliases: Map<string, string>): TsTypeMapper {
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

function isLayerCreateOption(option: OptionModel, property: OptionProperty): boolean {
  return (
    option.source.includes('Create') &&
    property.name === 'layer' &&
    (property.type === 'string' || property.type === 'OsbLayer')
  );
}

function tsPropertyTypeFor(
  option: OptionModel,
  property: OptionProperty,
  modelType: TsTypeMapper = identityType
): string {
  if (isLayerCreateOption(option, property)) {
    return `Layer | OsbLayer | string${property.nullable ? ' | null' : ''}`;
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

const commandEasingHelpers = `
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

function tsConstantLiteral(constant: TagConstant): string {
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

function tsConstants(constants: TagConstant[]): string {
  return constants
    .map(constant => {
      const type =
        constant.kind === 'vector2' ? 'Vector2' : constant.kind === 'box2' ? 'Box2' : 'number';
      const doc = jsdoc(
        constant.description ?? `The ${constant.name} osu! storyboard convention value.`,
        '    '
      );
      return `${doc}    static readonly ${constant.name}: ${type} = ${tsConstantLiteral(constant)};`;
    })
    .join('\n\n');
}

function tsGuardName(option: OptionModel): string {
  return `is${option.name}`;
}

function tsGuard(option: OptionModel): string {
  const keys = option.properties.filter(property => property.required);
  const names = (keys.length ? keys : option.properties).map(
    property => `'${property.name}' in value`
  );
  const check = names.join(keys.length ? ' && ' : ' || ');
  return `export function ${tsGuardName(option)}(value: unknown): value is ${option.name} {\n    return typeof value === 'object' && value !== null && (${check});\n}`;
}

function emitTypeScriptOptions(dir: string, contract: Contract): void {
  const models = new Set<string>();
  for (const option of contract.options.values()) {
    for (const property of option.properties) {
      for (const ref of property.refs) models.add(ref);
    }
  }
  const optionNames = new Set([...contract.options.values()].map(option => option.name));
  if (
    [...contract.options.values()].some(option =>
      option.properties.some(
        property => property.name === 'easing' && property.refs.includes('EasingValue')
      )
    )
  ) {
    models.add('OsbEasing');
    models.add('Easing');
    models.add('CubicBezierEasing');
  }
  const aliases = new Map<string, string>();
  for (const model of models) {
    if (optionNames.has(model)) aliases.set(model, `${model}Model`);
  }
  const modelType = tsModelAliasResolver(aliases);
  const hasLayerUnion = [...contract.options.values()].some(
    option =>
      option.source.includes('Create') &&
      option.properties.some(property => property.name === 'layer')
  );
  if (hasLayerUnion) models.add('OsbLayer');
  const sortedModels = [...models].sort();
  const imports = sortedModels.map(type => {
    const alias = aliases.get(type);
    const specifier = relativeSpecifier(['client'], [...modelSegments(type), type]);
    return `import type { ${type}${alias ? ` as ${alias}` : ''} } from '${specifier}';`;
  });
  const interfaces = [...contract.options.values()]
    .filter(option => option.properties.length > 0)
    .map(option => {
      const properties = option.properties
        .map(property => {
          const optional = property.required ? '' : '?';
          const description = property.description || `The \`${property.name}\` value.`;
          return `${jsdoc(description, '    ')}    ${property.name}${optional}: ${tsPropertyTypeFor(option, property, modelType)};`;
        })
        .join('\n');
      const guard =
        option.properties.length > 0
          ? `\n\n/** Type guard for {@link ${option.name}}. */\n${tsGuard(option)}`
          : '';
      const description = option.description || `Options for the ${option.name}.`;
      return `${jsdoc(description)}export interface ${option.name} {\n${properties}\n}${guard}`;
    })
    .join('\n\n');
  const layerSpecifier = relativeSpecifier(
    ['client'],
    ['client', ...clientSegments('Layer', contract), 'Layer']
  );
  const customImports = [
    `import type { IOContext } from '@tochii/osb-sdk-wasm/types';`,
    `import type { Configuration } from '${relativeSpecifier(['client'], ['runtime'])}';`,
    ...(hasLayerUnion ? [`import type { Layer } from '${layerSpecifier}';`] : []),
    ...imports,
  ];
  const customInterfaces = `/**
 * Global options for a Generator runtime.
 */
export interface GeneratorOptions extends GeneratorContextOptions {
    /** The client configuration used to execute generated API requests. */
    configuration?: Configuration | null;
}

/** Type guard for {@link GeneratorOptions}. */
export function isGeneratorOptions(value: unknown): value is GeneratorOptions {
    return typeof value === 'object' && value !== null && ('baseName' in value || 'filesystem' in value || 'height' in value || 'mapsetPath' in value || 'multithreaded' in value || 'name' in value || 'projectPath' in value || 'randomSeed' in value || 'storyboardFolder' in value || 'width' in value || 'configuration' in value);
}

/**
 * Global options for a scoped storyboard runtime.
 */
export interface StoryboardOptions extends GeneratorContextOptions {
    /**
     * Whether to dispose the runtime after the callback completes (default
     * \`true\`). Set to \`false\` to keep the runtime alive for the caller to manage.
     */
    dispose?: boolean;
}

/** Type guard for {@link StoryboardOptions}. */
export function isStoryboardOptions(value: unknown): value is StoryboardOptions {
    return typeof value === 'object' && value !== null && ('baseName' in value || 'filesystem' in value || 'height' in value || 'mapsetPath' in value || 'multithreaded' in value || 'name' in value || 'projectPath' in value || 'randomSeed' in value || 'storyboardFolder' in value || 'width' in value || 'dispose' in value);
}`;
  const text = `${customImports.length ? `${customImports.join('\n')}\n\n` : ''}${interfaces}\n\n${customInterfaces}\n${commandEasingHelpers}`;
  writeFileSync(join(dir, 'options.ts'), text, 'utf8');
}

export function tsResultType(
  tag: string,
  op: Operation,
  clientType: (name: string) => string = name => name,
  modelType: TsTypeMapper = identityType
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
    default: {
      const mapped = info.raw ? modelType(info.raw) : info.raw;
      const raw = mapped === tag ? `${tag}Model` : mapped;
      return info.array ? `${raw}[]` : (raw ?? 'void');
    }
  }
}

/** One JSDoc block with a summary, parameter docs and an optional return doc. */
function tsDoc(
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

const tsReserved = new Set([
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

function tsParamName(name: string): string {
  return tsReserved.has(name) ? `_${name}` : name;
}

function tsApiMethodName(name: string): string {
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

const generatorGetterNames = new Set([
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

function tsGeneratorGetterMethod(
  tag: string,
  op: Operation,
  option: OptionModel | undefined,
  clientType: (name: string) => string = name => name,
  modelType: TsTypeMapper = identityType
): string | undefined {
  if (tag !== 'Generator') return undefined;
  if (op.name !== 'getLayer' && op.name !== 'createGroup' && !generatorGetterNames.has(op.name))
    return undefined;
  const result = tsResultType(tag, op, clientType, modelType);
  if (op.name === 'getLayer' || op.name === 'createGroup') {
    if (!option) return undefined;
    const options = 'LayerHandleOptions';
    const isGroup = op.name === 'createGroup';
    const hook = isGroup
      ? `const resolved = await this.api.getLayer(options);
        const handle = await this.api.createGroup({ ...options, layerHandle: resolved.layer });
        return this.createGroupClient(handle.layer ?? 0);`
      : `const handle = await this.api.getLayer(options);
        return this.createLayerClient(handle.layer);`;
    const signatures = [
      ...(isGroup
        ? [
            tsDoc(tag, op, option, [{ name: 'layer', description: 'An existing Layer client.' }]) +
              `    async createGroup(layer: Layer): Promise<${result}>;`,
          ]
        : []),
      tsDoc(tag, op, option, [{ name: 'name', description: 'The layer name.' }]) +
        `    async ${op.name}(name: string): Promise<${result}>;`,
      tsDoc(tag, op, option, [
        { name: 'name', description: 'The layer name.' },
        {
          name: 'osbLayer',
          description:
            'The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.',
        },
      ]) + `    async ${op.name}(name: string, osbLayer: OsbLayer | null): Promise<${result}>;`,
      tsDoc(tag, op, option, [{ name: 'index', description: 'The layer index to look up.' }]) +
        `    async ${op.name}(index: number): Promise<${result}>;`,
      tsDoc(tag, op, option, [
        { name: 'index', description: 'The layer index to look up.' },
        {
          name: 'osbLayer',
          description: 'Optional osu! layer filter that constrains the index search.',
        },
      ]) + `    async ${op.name}(index: number, osbLayer: OsbLayer | null): Promise<${result}>;`,
      tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }]) +
        `    async ${op.name}(options: ${options}): Promise<${result}>;`,
    ];
    return `${signatures.join('\n')}
${tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }])}    async ${op.name}(optionsOrName?: ${options} | string | number | Layer, osbLayer?: OsbLayer | null): Promise<${result}> {
        const options: ${options} =
            typeof optionsOrName === 'string'
                ? { name: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                : typeof optionsOrName === 'number'
                  ? { index: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                  : typeof optionsOrName === 'object' && optionsOrName !== null && 'handle' in optionsOrName && !('name' in optionsOrName)
                    ? ({} as LayerHandleOptions)
                    : ((optionsOrName ?? {}) as LayerHandleOptions);${
                      isGroup
                        ? `
        const handle =
            typeof optionsOrName === 'object' &&
            optionsOrName !== null &&
            'handle' in optionsOrName &&
            !('name' in optionsOrName)
                ? await this.api.createGroup({ layerHandle: optionsOrName.handle } as Parameters<GeneratorAPI['createGroup']>[0])
                : await this.api.createGroup(
                      (await (async () => {
                          const resolved = await this.api.getLayer(options);
                          return { ...options, layerHandle: resolved.layer };
                      })()) as Parameters<GeneratorAPI['createGroup']>[0]
                  );
        return this.createGroupClient(handle.layer ?? 0);`
                        : `\n${hook}`
                    }
    }`;
  }
  const noun = op.name.slice(3);
  const allowEmpty = op.name === 'getWorld' || op.name === 'getControlPoint';
  const signatures = [
    ...(allowEmpty
      ? [tsDoc(tag, op, option, []) + `    async ${op.name}(): Promise<${result}>;`]
      : []),
    tsDoc(tag, op, option, [{ name: 'index', description: `The ${noun} index to look up.` }]) +
      `    async ${op.name}(index: number): Promise<${result}>;`,
    tsDoc(tag, op, option, [{ name: 'name', description: `The ${noun} name to look up.` }]) +
      `    async ${op.name}(name: string): Promise<${result}>;`,
  ];
  const request = allowEmpty
    ? `const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };`
    : `const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };`;
  const info = osbClientResultInfo(tag, op);
  const body =
    info.kind === 'groupClient'
      ? `const handle = await this.api.${op.name}(request);
        return this.createGroupClient(handle.layer ?? 0);`
      : info.kind === 'valueClient'
        ? `const value = await this.api.${op.name}(request);
        return this.createValueClient('${info.raw}', value) as ${result};`
        : info.kind === 'sceneCameraClient'
          ? `const value = await this.api.${op.name}(request) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as ${clientType('Camera2d')})
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as ${clientType('Camera3d')});`
          : `return this.api.${op.name}(request);`;
  return `${signatures.join('\n')}
${tsDoc(tag, op, option, [{ name: 'indexOrName', description: `The ${noun} index or name to look up.` }])}    async ${op.name}(indexOrName${allowEmpty ? '?' : ''}: number | string): Promise<${result}> {
        ${request}
        ${body}
    }`;
}
function tsMethod(
  tag: string,
  op: Operation,
  option: OptionModel | undefined,
  clientType: (name: string) => string = name => name,
  isStatic = false,
  modelType: TsTypeMapper = identityType,
  contract?: Contract
): string {
  const getter = tsGeneratorGetterMethod(tag, op, option, clientType, modelType);
  if (getter) return getter;
  const methodPrefix = isStatic ? 'static ' : '';
  const apiMethod = tsApiMethodName(op.name);
  const result = tsResultType(tag, op, clientType, modelType);
  const hasOptions = (option?.properties.length ?? 0) > 0;
  const isLayer = tag === 'Layer' || tag === 'Group';
  const isSprite = tag === 'Sprite';
  const isSample = tag === 'Sample';
  const isAnimation = tag === 'Animation';
  const isBound = isSprite || isAnimation || isSample;
  const valueTag = isValueTag(tag);
  const clientApi = isAnimation
    ? 'this.animationApi'
    : isStatic || valueTag
      ? `new ${tag}API(this.configuration)`
      : 'this.api';
  const boundFields = isSample
    ? '{ layer: this.layer, sample: this.sample }'
    : '{ layer: this.layer, sprite: this.sprite }';
  let args = '';
  let call = '';
  let statement: string;

  if (isLayer && op.body === 'HandleRequest') {
    args = 'sprite: number';
    call = `{ layer: this.handle, sprite }`;
  } else if (isLayer && option) {
    args = hasOptions ? `options: ${option.name}` : '';
    const body = hasOptions
      ? `{ layerHandle: this.handle, ...options }`
      : `{ layerHandle: this.handle }`;
    const segment = hasOptions ? `{ layer: this.handle, ...options }` : `{ layer: this.handle }`;
    call = op.body?.startsWith('Create') ? body : segment;
  } else if (isBound && option) {
    if (isSample && op.name === 'create') {
      args = hasOptions ? `options: ${option.name}` : '';
      call = hasOptions ? 'options' : '{}';
    } else {
      args = hasOptions ? `options: ${option.name}` : '';
      call = hasOptions
        ? isSample
          ? `{ layer: this.layer, sample: this.sample, ...options }`
          : `{ layer: this.layer, sprite: this.sprite, ...options }`
        : boundFields;
    }
  } else if (isBound && op.body === 'HandleRequest') {
    call = boundFields;
  } else if (option) {
    args = hasOptions ? `options: ${option.name}` : '';
    call = hasOptions ? 'options' : '{}';
  }
  const layerProperty = option?.properties.find(property => property.name === 'layer');
  const layerCreate = Boolean(
    option &&
    option.source.includes('Create') &&
    layerProperty &&
    (layerProperty.type === 'string' || layerProperty.type === 'OsbLayer')
  );
  if (layerCreate && option) {
    const sourceCall = call || 'options';
    const hasOptionsCall = sourceCall === 'options' || sourceCall.includes('...options');
    if (hasOptionsCall) {
      const fallback = isLayer
        ? `{ layerHandle: this.handle, ...options } as unknown as Parameters<${tag}API['${apiMethod}']>[0]`
        : `options as unknown as Parameters<${tag}API['${apiMethod}']>[0]`;
      call = `(() => {
            const layerValue = (options as ${option.name}).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as ${option.name};
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<${tag}API['${apiMethod}']>[0];
            }
            return ${fallback};
        })()`;
    }
  }
  if (isSprite && op.name === 'command') {
    call = `({ layer: this.layer, sprite: this.sprite, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<SpriteAPI['command']>[0]`;
  }
  if (tag === 'Group' && op.name === 'command') {
    call = `({ layer: this.handle, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<GroupAPI['command']>[0]`;
  }
  if (
    option &&
    option.properties.some(
      property => property.name === 'easing' && property.refs.includes('EasingValue')
    ) &&
    !(isSprite && op.name === 'command') &&
    !(tag === 'Group' && op.name === 'command')
  ) {
    if (call === 'options') {
      call = `({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<${tag}API['${apiMethod}']>[0]`;
    } else if (call.startsWith('{')) {
      call = `({ ...(${call}), easing: normalizeCommandEasing((options as ${option.name}).easing) }) as Parameters<${tag}API['${apiMethod}']>[0]`;
    }
  }
  if (tag === 'Generator' && op.name === 'configureContext') {
    call = `options as unknown as Parameters<GeneratorAPI['configureContext']>[0]`;
  }
  if (valueTag) {
    const candidate = op.body && contract ? valueRequestBinding(tag, op.body, contract) : undefined;
    if (candidate) {
      const target =
        tag === 'Beatmap'
          ? 'this.value'
          : tag === 'ControlPoint'
            ? 'this.value'
            : tag === 'Camera2d' || tag === 'Camera3d'
              ? 'this.value'
              : tag === 'Scene2d' || tag === 'Scene3d'
                ? 'this.value'
                : tag === 'World'
                  ? 'this.value'
                  : 'this.value';
      if (call === '' || call === '{}') {
        call = `{ ${candidate}: ${target} } as Parameters<${tag}API['${apiMethod}']>[0]`;
      } else if (call === 'options') {
        call = `{ ...options, ${candidate}: ${target} } as Parameters<${tag}API['${apiMethod}']>[0]`;
      } else {
        call = `{ ...(${call}), ${candidate}: ${target} } as Parameters<${tag}API['${apiMethod}']>[0]`;
      }
    }
  }

  const info = osbClientResultInfo(tag, op);
  if (info.kind === 'sprite') {
    statement = `        const handle = await ${clientApi}.${apiMethod}(${call});\n        return this.createSpriteClient(handle.layer ?? ${isLayer ? 'this.handle' : 'this.layer'}, handle.sprite ?? ${isLayer ? '0' : 'this.sprite'});`;
  } else if (info.kind === 'animation') {
    statement = `        const handle = await ${clientApi}.${apiMethod}(${call});\n        return this.createAnimationClient(handle.layer ?? ${isLayer ? 'this.handle' : 'this.layer'}, handle.sprite ?? ${isLayer ? '0' : 'this.sprite'});`;
  } else if (info.kind === 'sample') {
    statement = isSample
      ? `        const handle = await ${clientApi}.${apiMethod}(${call});\n        return this.createSampleClient(handle.layer ?? this.layer, handle.sample ?? this.sample);`
      : `        const handle = await ${clientApi}.${apiMethod}(${call});\n        return this.createSampleClient(handle.layer ?? ${isLayer ? 'this.handle' : 'this.layer'}, handle.sample ?? ${isLayer ? '0' : 'this.sample'});`;
  } else if (info.kind === 'layerObject' || info.kind === 'layerClient') {
    statement = `        const handle = await ${clientApi}.${apiMethod}(${call});\n        return this.createLayerClient(handle.layer ?? ${isLayer ? 'this.handle' : '0'});`;
  } else if (info.kind === 'groupObject' || info.kind === 'groupClient') {
    statement = `        const handle = await ${clientApi}.${apiMethod}(${call});\n        return this.createGroupClient(handle.layer ?? ${isLayer ? 'this.handle' : '0'});`;
  } else if (info.kind === 'audioClient') {
    statement = `        await ${clientApi}.${apiMethod}(${call});\n        return this.createAudioClient();`;
  } else if (info.kind === 'spriteClient') {
    statement = `        const handle = await ${clientApi}.${apiMethod}(${call});\n        return this.createSpriteClient(handle.layer, handle.sprite);`;
  } else if (info.kind === 'valueClient') {
    const resultTag = info.raw ?? tag;
    statement = `        const value = await ${clientApi}.${apiMethod}(${call});\n        return this.createValueClient('${resultTag}', value) as ${clientType(resultTag)};`;
  } else if (info.kind === 'sceneCameraClient') {
    statement = `        const value = await ${clientApi}.${apiMethod}(${call}) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as ${clientType('Camera2d')})
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as ${clientType('Camera3d')});`;
  } else if (info.kind === 'void') {
    statement = `        await ${clientApi}.${apiMethod}(${call});`;
  } else if (info.property) {
    const value = `(await ${clientApi}.${apiMethod}(${call})).${info.property}`;
    statement = `        return ${info.kind === 'point' || info.nullable ? `${value} ?? null` : value};`;
  } else {
    statement = `        return ${clientApi}.${apiMethod}(${call});`;
  }

  if (
    isLayer &&
    layerCreate &&
    option &&
    ['createSprite', 'createAnimation', 'createSample'].includes(op.name)
  ) {
    const layerType = 'Layer | OsbLayer | string';
    const docFor = (params: { name: string; description: string }[]) =>
      tsDoc(tag, op, option, params);
    const signatures: string[] = [];
    let implementation = '';
    let prelude = '';
    if (op.name === 'createSprite') {
      signatures.push(
        docFor([
          {
            name: 'layer',
            description: 'The target layer, existing Layer client, or osu! layer name.',
          },
          { name: 'path', description: 'The texture path (relative to the mapset).' },
          { name: 'origin', description: 'The sprite anchor origin.' },
        ]) +
          `    ${methodPrefix}async createSprite(layer: ${layerType}, path: string, origin: OsbOrigin): Promise<${result}>;`,
        docFor([
          {
            name: 'layer',
            description: 'The target layer, existing Layer client, or osu! layer name.',
          },
          { name: 'path', description: 'The texture path (relative to the mapset).' },
          { name: 'origin', description: 'The sprite anchor origin.' },
          {
            name: 'position',
            description: 'The initial position; omitted means the sprite default.',
          },
        ]) +
          `    ${methodPrefix}async createSprite(layer: ${layerType}, path: string, origin: OsbOrigin, position: Vector2 | null): Promise<${result}>;`
      );
      implementation = `optionsOrPath?: CreateSpriteOptions | Layer | string, origin?: OsbOrigin | string, position?: Vector2 | string | null, layer?: ${layerType} | Vector2 | null`;
      prelude = `        const firstValue = optionsOrPath as unknown;
        let options: CreateSpriteOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { path: origin as string, origin: position as OsbOrigin, layer: firstValue as Layer, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else if (typeof firstValue === 'string' && typeof origin === 'string' && typeof position === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: origin, origin: position as OsbOrigin, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else {
            options = isCreateSpriteOptions(firstValue) ? firstValue : ({ path: firstValue, origin: origin as OsbOrigin, position: position as Vector2 | null, layer: layer as Layer | OsbLayer | string | null } as CreateSpriteOptions);
        }`;
    } else if (op.name === 'createAnimation') {
      signatures.push(
        docFor([
          {
            name: 'layer',
            description: 'The target layer, existing Layer client, or osu! layer name.',
          },
          { name: 'path', description: 'The texture path (relative to the mapset).' },
          { name: 'frames', description: 'The number of frames.' },
          { name: 'frameDelay', description: 'Delay between frames, in milliseconds.' },
          { name: 'loopType', description: 'How the animation loops.' },
          { name: 'origin', description: 'The sprite anchor origin.' },
          { name: 'position', description: 'The initial position.' },
        ]) +
          `    ${methodPrefix}async createAnimation(layer: ${layerType}, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Promise<${result}>;`
      );
      implementation = `optionsOrPath?: CreateAnimationOptions | Layer | string, frames?: number | string, frameDelay?: number, loopType?: OsbLoopType | number, origin?: OsbOrigin | OsbLoopType, position?: Vector2 | OsbOrigin, layer?: ${layerType} | Vector2 | null`;
      prelude = `        const firstValue = optionsOrPath as unknown;
        let options: CreateAnimationOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: frames as string, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else if (typeof firstValue === 'string' && typeof frames === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: frames, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else {
            options = isCreateAnimationOptions(firstValue) ? firstValue : ({ path: firstValue, frames: frames as number, frameDelay: frameDelay as number, loopType: loopType as OsbLoopType, origin: origin as OsbOrigin, position: position as Vector2, layer: layer as Layer | OsbLayer | string | null } as CreateAnimationOptions);
        }`;
    } else {
      signatures.push(
        docFor([
          {
            name: 'layer',
            description: 'The target layer, existing Layer client, or osu! layer name.',
          },
          { name: 'path', description: 'The sample path (relative to the mapset).' },
          { name: 'time', description: 'The sample time in milliseconds.' },
        ]) +
          `    ${methodPrefix}async createSample(layer: ${layerType}, path: string, time: number): Promise<${result}>;`,
        docFor([
          {
            name: 'layer',
            description: 'The target layer, existing Layer client, or osu! layer name.',
          },
          { name: 'path', description: 'The sample path (relative to the mapset).' },
          { name: 'time', description: 'The sample time in milliseconds.' },
          { name: 'volume', description: 'The sample volume (0..=100).' },
        ]) +
          `    ${methodPrefix}async createSample(layer: ${layerType}, path: string, time: number, volume: number | null): Promise<${result}>;`
      );
      implementation = `optionsOrPath?: CreateSampleOptions | Layer | string, time?: number | string, volume?: number | null, layer?: ${layerType} | number | null`;
      prelude = `        const firstValue = optionsOrPath as unknown;
        let options: CreateSampleOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: time as string, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else if (typeof firstValue === 'string' && typeof time === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: time, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else {
            options = isCreateSampleOptions(firstValue) ? firstValue : ({ path: firstValue, time: time as number, volume: volume as number | null, layer: layer as Layer | OsbLayer | string | null } as CreateSampleOptions);
        }`;
    }
    const overload = orderedProperties(option);
    const genericSignatures: string[] = [];
    const requiredCount = overload.filter(property => property.required).length;
    const start = requiredCount === 0 ? 0 : requiredCount;
    for (let arity = start; arity <= overload.length; arity++) {
      const subset = overload.slice(0, arity);
      const parameters = subset
        .map(
          property =>
            `${tsParamName(property.name)}: ${tsPropertyTypeFor(option, property, modelType)}`
        )
        .join(', ');
      const doc = tsDoc(
        tag,
        op,
        option,
        subset.map(property => ({
          name: tsParamName(property.name),
          description: parameterDescription(property),
        }))
      );
      genericSignatures.push(
        `${doc}    ${methodPrefix}async ${op.name}(${parameters}): Promise<${result}>;`
      );
    }
    genericSignatures.push(
      `${tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }])}    ${methodPrefix}async ${op.name}(options: ${option.name}): Promise<${result}>;`
    );
    const implementationDoc = tsDoc(tag, op, option, [
      { name: 'options', description: optionsDescription(option) },
    ]);
    return `${[...signatures, ...genericSignatures].join('\n')}\n${implementationDoc}    ${methodPrefix}async ${op.name}(${implementation}): Promise<${result}> {\n${prelude}\n${statement}\n    }`;
  }

  const overload =
    op.name !== 'configure' && option && option.properties.length > 0
      ? orderedProperties(option)
      : [];
  if (overload.length === 0) {
    const params =
      isLayer && op.body === 'HandleRequest'
        ? [{ name: 'sprite', description: 'The sprite handle.' }]
        : [];
    return `${tsDoc(tag, op, option, params)}    ${methodPrefix}async ${op.name}(${args}): Promise<${result}> {\n${statement}\n    }`;
  }

  const sets = overloadSets(op, option);
  const signatures = sets.map(set => {
    const positional = set.map(
      param => `${tsParamName(param.name)}: ${tsPropertyTypeFor(option, param.property, modelType)}`
    );
    const rest = set.rest
      ? [
          `${restParamName(set)}?: Omit<${option.name}, ${set.map(param => `'${param.property.name}'`).join(' | ') || 'never'}>`,
        ]
      : [];
    const doc = tsDoc(tag, op, option, [
      ...set.map(param => ({
        name: tsParamName(param.name),
        description: parameterDescription(param.property),
      })),
      ...(set.rest
        ? [
            {
              name: restParamName(set),
              description: `The remaining options (${set.rest.map(property => `\`${property.name}\``).join(', ')}).`,
            },
          ]
        : []),
    ]);
    return `${doc}    ${methodPrefix}async ${op.name}(${[...positional, ...rest].join(', ')}): Promise<${result}>;`;
  });
  signatures.push(
    `${tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }])}    ${methodPrefix}async ${op.name}(options: ${option.name}): Promise<${result}>;`
  );
  const cases = sets
    .map(set => {
      const fields = set.flatMap((param, index) =>
        param.fields.map(field => `${field}: args[${index}]`)
      );
      const spread = set.rest ? [`...(args[${set.length}] as object | undefined)`] : [];
      return `args.length === ${set.length + (set.rest ? 1 : 0)}\n            ? ({ ${[...spread, ...fields].join(', ')} } as ${option.name})`;
    })
    .join('\n            : ');
  const prelude = `        const options: ${option.name} =\n            args.length === 1 && ${tsGuardName(option)}(args[0])\n            ? args[0]\n            : ${cases}\n            : (() => {\n                  throw new TypeError(\`${op.name}: unsupported arguments\`);\n              })();`;
  const implementationDoc = tsDoc(tag, op, option, [
    { name: 'options', description: optionsDescription(option) },
  ]);
  return `${signatures.join('\n')}\n${implementationDoc}    ${methodPrefix}async ${op.name}(...args: unknown[]): Promise<${result}> {\n${prelude}\n${statement}\n    }`;
}

/** The typed command helpers on the osbClient `Sprite` client (the three shapes). */
function tsSpriteExtras(): string {
  const point = '{ x: number; y: number }';
  const color = '{ r: number; g: number; b: number; a: number }';
  const doc = (text: string) => `    /**\n     * ${text}\n     */\n`;
  const scalarRaw = (name: string, kind: string): string => {
    const d = doc(`Adds a \`${kind}\` command with scalar start/end values.`);
    return `${d}    async ${name}(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
${d}    async ${name}(startTime: number, endTime: number, start: number, end: number): Promise<void>;
${d}    async ${name}(time: number, value: number): Promise<void>;
${d}    async ${name}(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: '${kind}', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }`;
  };
  const scalar = (name: string, kind: string) => tsRenameCommandParams(scalarRaw(name, kind), name);
  const vectorRaw = (name: string, kind: string): string => {
    const d = doc(`Adds a \`${kind}\` command with vector start/end values.`);
    return `${d}    async ${name}(easing: CommandEasing, startTime: number, endTime: number, start: ${point}, end: ${point}): Promise<void>;
${d}    async ${name}(startTime: number, endTime: number, start: ${point}, end: ${point}): Promise<void>;
${d}    async ${name}(time: number, value: ${point}): Promise<void>;
${d}    async ${name}(a: CommandEasing | number, b: number | ${point}, c?: number | ${point}, d?: ${point}, e?: ${point}): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: '${kind}', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as ${point} }, end: { kind: 'vector2', value: e as ${point} } });
        } else if (e !== undefined) {
            await this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as ${point} }, end: { kind: 'vector2', value: d as ${point} } });
        } else {
            await this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as ${point} }, end: { kind: 'vector2', value: b as ${point} } });
        }
    }`;
  };
  const vector = (name: string, kind: string) => tsRenameCommandParams(vectorRaw(name, kind), name);
  const rgbaRaw = (name: string, kind: string): string => {
    const d = doc(`Adds a \`${kind}\` command with color start/end values.`);
    return `${d}    async ${name}(easing: CommandEasing, startTime: number, endTime: number, start: ${color}, end: ${color}): Promise<void>;
${d}    async ${name}(startTime: number, endTime: number, start: ${color}, end: ${color}): Promise<void>;
${d}    async ${name}(time: number, value: ${color}): Promise<void>;
${d}    async ${name}(a: CommandEasing | number, b: number | ${color}, c?: number | ${color}, d?: ${color}, e?: ${color}): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: '${kind}', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as ${color} }, end: { kind: 'color', value: e as ${color} } });
        } else if (e !== undefined) {
            await this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as ${color} }, end: { kind: 'color', value: d as ${color} } });
        } else {
            await this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as ${color} }, end: { kind: 'color', value: b as ${color} } });
        }
    }`;
  };
  const rgba = (name: string, kind: string) => tsRenameCommandParams(rgbaRaw(name, kind), name);
  const parameter = (name: string, parameter: string): string => {
    const d = doc(`Adds a \`${parameter}\` parameter command.`);
    return `${d}    async ${name}(startTime: number, endTime: number): Promise<void>;
${d}    async ${name}(time: number): Promise<void>;
${d}    async ${name}(a: number, b?: number): Promise<void> {
        await this.command({
            kind: 'parameter',
            parameter: '${parameter}' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }`;
  };
  const axisVectorRaw = (
    name: string,
    kind: string,
    axis: 'x' | 'y',
    otherValue: number
  ): string => {
    const d = doc(`Adds a \`${kind}\` command on the ${axis.toUpperCase()} axis.`);
    const pointExpr = `(v: number) => ({ x: ${axis === 'x' ? 'v' : String(otherValue)}, y: ${axis === 'y' ? 'v' : String(otherValue)} })`;
    return `${d}    async ${name}(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
${d}    async ${name}(startTime: number, endTime: number, start: number, end: number): Promise<void>;
${d}    async ${name}(time: number, value: number): Promise<void>;
${d}    async ${name}(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        const point = ${pointExpr};
        if (isCommandEasing(a)) {
            await this.command({ kind: '${kind}', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (e !== undefined) {
            await this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            await this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }`;
  };
  const axisVector = (name: string, kind: string, axis: 'x' | 'y', otherValue: number) =>
    tsRenameCommandParams(axisVectorRaw(name, kind, axis, otherValue), name);
  const simple = (signature: string, summary: string, body: string): string =>
    `${doc(summary)}    ${signature} {\n${body}\n    }`;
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
    axisVector('anchorX', 'anchor', 'x', 0),
    axisVector('anchorY', 'anchor', 'y', 0),
    vector('anchor', 'anchor'),
    rgba('color', 'color'),
    rgba('colorHsb', 'colorHsb'),
    parameter('additive', 'Additive'),
    parameter('flipH', 'FlipHorizontal'),
    parameter('flipV', 'FlipVertical'),
    simple(
      'async parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType): Promise<void>',
      'Adds a parameter command with an explicit parameter kind.',
      "        await this.command({ kind: 'parameter', parameter, startTime, endTime, easing, start: { kind: 'scalar', value: 1 }, end: { kind: 'scalar', value: 1 } });"
    ),
    simple(
      'async positionXAt(time: number): Promise<number>',
      'The sprite X position at `time`.',
      '        return (await this.stateAt(time)).position.x;'
    ),
    simple(
      'async positionYAt(time: number): Promise<number>',
      'The sprite Y position at `time`.',
      '        return (await this.stateAt(time)).position.y;'
    ),
    simple(
      'async scaleXAt(time: number): Promise<number>',
      'The sprite X scale at `time`.',
      '        return (await this.stateAt(time)).scale.x;'
    ),
    simple(
      'async scaleYAt(time: number): Promise<number>',
      'The sprite Y scale at `time`.',
      '        return (await this.stateAt(time)).scale.y;'
    ),
    simple(
      'async rotationXAt(time: number): Promise<number>',
      'The sprite rotation at `time` in radians.',
      '        return (await this.stateAt(time)).rotation;'
    ),
    simple(
      'async rotationYAt(time: number): Promise<number>',
      'The sprite rotation at `time` in radians.',
      '        return (await this.stateAt(time)).rotation;'
    ),
    simple(
      'async anchorXAt(time: number): Promise<number>',
      'The sprite X anchor offset at `time`.',
      '        return (await this.stateAt(time)).anchor.x;'
    ),
    simple(
      'async anchorYAt(time: number): Promise<number>',
      'The sprite Y anchor offset at `time`.',
      '        return (await this.stateAt(time)).anchor.y;'
    ),
    simple(
      `async positionAt(time: number): Promise<${point}>`,
      'The sprite position at `time`.',
      '        return (await this.stateAt(time)).position;'
    ),
    simple(
      `async scaleAt(time: number): Promise<${point}>`,
      'The sprite scale at `time`.',
      '        return (await this.stateAt(time)).scale;'
    ),
    simple(
      'async rotationAt(time: number): Promise<number>',
      'The sprite rotation at `time` in radians.',
      '        return (await this.stateAt(time)).rotation;'
    ),
    simple(
      'async opacityAt(time: number): Promise<number>',
      'The sprite opacity at `time`.',
      '        return (await this.stateAt(time)).opacity;'
    ),
    simple(
      `async colorAt(time: number): Promise<${color}>`,
      'The sprite color at `time`.',
      '        return (await this.stateAt(time)).color;'
    ),
    simple(
      'async additiveAt(time: number): Promise<boolean>',
      'Whether the sprite is additive at `time`.',
      '        return (await this.stateAt(time)).additive;'
    ),
    simple(
      'async flipHAt(time: number): Promise<boolean>',
      'Whether the sprite is horizontally flipped at `time`.',
      '        return (await this.stateAt(time)).flipH;'
    ),
    simple(
      'async flipVAt(time: number): Promise<boolean>',
      'Whether the sprite is vertically flipped at `time`.',
      '        return (await this.stateAt(time)).flipV;'
    ),
    simple(
      `async anchorAt(time: number): Promise<${point}>`,
      'The sprite origin anchor offset at `time`.',
      '        return (await this.stateAt(time)).anchor;'
    ),
    simple(
      `async setAnchor(anchor: ${point}): Promise<void>`,
      'Sets the sprite origin anchor offset from time zero.',
      '        await this.anchor(0, anchor);'
    ),
  ].join('\n\n');
}

function emitTypeScript(contract: Contract): void {
  const dir = join(targets.typescript, 'client');
  clear(dir);
  emitTypeScriptOptions(dir, contract);
  const sections: Record<string, string[]> = { runtime: [], core: [], libraries: [] };
  const runtimeBound = runtimeTags(contract);
  const allTags = [...new Set([...contract.operations.keys(), ...syntheticClientTags])].sort();
  for (const tag of allTags) {
    const synthetic = (syntheticClientTags as readonly string[]).includes(tag);
    const isRuntime = runtimeBound.has(tag);
    const operations = ownOperations(contract, tag);
    const className = clientName(tag);
    const parent = parentOf(tag);
    const apiTag = synthetic ? (parent ?? tag) : tag;
    const section = tagSection(tag, isRuntime);
    const segments = clientSegments(tag, contract);
    const outDir = join(dir, ...segments);
    const baseOutDir = join(dir, 'base', ...segments);
    const publicDirSegments = ['client', ...segments];
    const baseDirSegments = ['client', 'base', ...segments];
    const publicClassPath = (name: string) => ['client', ...clientSegments(name, contract), name];
    const baseClassPath = (name: string) => [
      'client',
      'base',
      ...clientSegments(name, contract),
      name,
    ];
    const apiImportPath = (name: string) => [
      'api',
      tagCategory(name.endsWith('API') ? name.slice(0, -'API'.length) : name),
      `${name.endsWith('API') ? name : `${name}API`}`,
    ];
    const modelImportPath = (type: string) => [...modelSegments(type), type];
    mkdirSync(outDir, { recursive: true });
    mkdirSync(baseOutDir, { recursive: true });
    const isLayer = tag === 'Layer' || tag === 'Group';
    const isSprite = tag === 'Sprite';
    const isAnimation = tag === 'Animation';
    const isSample = tag === 'Sample';
    const valueTag = isValueTag(tag);
    const valueResultTags = new Set<string>();
    if (valueTag) valueResultTags.add(tag);
    if (tag === 'Generator') for (const name of runtimeValueTags) valueResultTags.add(name);
    for (const owner of [tag, ...ancestorsOf(tag)]) {
      for (const ownerOp of contract.operations.get(owner) ?? []) {
        const ownerInfo = osbClientResultInfo(owner, ownerOp);
        if (ownerInfo.kind === 'valueClient' && ownerInfo.raw) valueResultTags.add(ownerInfo.raw);
        if (ownerInfo.kind === 'sceneCameraClient') {
          valueResultTags.add('Camera2d');
          valueResultTags.add('Camera3d');
        }
      }
    }
    const results = new Set<string>();
    if (valueTag) {
      results.add(valueModelName(tag));
      for (const ancestor of ancestorsOf(tag)) {
        if (isValueTag(ancestor)) results.add(valueModelName(ancestor));
      }
    }
    const baseClientRefs = new Set<string>();
    const addClientRef = (name: string) => baseClientRefs.add(name);
    if (tag === 'Generator') {
      addClientRef('Layer');
      addClientRef('Group');
      addClientRef('Sprite');
      addClientRef('Audio');
      for (const name of runtimeValueTags) addClientRef(name);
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
      if (
        (info.kind === 'raw' || info.kind === 'model' || info.kind === 'modelArray') &&
        info.raw
      ) {
        results.add(info.raw);
      }
      if (info.kind === 'point') results.add('Vector2');
      if (info.kind === 'sprite' || info.kind === 'spriteClient') addClientRef('Sprite');
      if (info.kind === 'animation') addClientRef('Animation');
      if (info.kind === 'sample') addClientRef('Sample');
      if (info.kind === 'layerObject' || info.kind === 'layerClient') addClientRef('Layer');
      if (info.kind === 'groupObject' || info.kind === 'groupClient') addClientRef('Group');
      if (info.kind === 'valueClient' && info.raw) addClientRef(info.raw);
      if (info.kind === 'sceneCameraClient') {
        addClientRef('Camera2d');
        addClientRef('Camera3d');
      }
      const option = optionFor(contract, op);
      if (option) {
        for (const property of option.properties) {
          for (const ref of property.refs) {
            if ((tag === 'Sprite' || tag === 'Group') && ref === 'CubicBezierEasing') continue;
            results.add(ref);
          }
        }
      }
    }
    const constants = tagConstants(contract, tag);
    if (constants.some(constant => constant.kind === 'vector2')) results.add('Vector2');
    if (constants.some(constant => constant.kind === 'box2')) results.add('Box2');
    const constantsText = constants.length > 0 ? tsConstants(constants) : '';
    const usesLayerType = operations.some(op => {
      const option = optionFor(contract, op);
      return Boolean(
        option && option.properties.some(property => isLayerCreateOption(option, property))
      );
    });
    if (usesLayerType) results.add('OsbLayer');
    const options = new Set<string>();
    const guards = new Set<string>();
    for (const op of operations) {
      const option = optionFor(contract, op);
      if (option && option.properties.length > 0) {
        options.add(option.name);
        const specialGeneratorGetter =
          tag === 'Generator' &&
          (op.name === 'getLayer' ||
            op.name === 'createGroup' ||
            generatorGetterNames.has(op.name));
        if (!specialGeneratorGetter) {
          guards.add(tsGuardName(option));
        }
      }
    }
    const collidingNames = new Set<string>([tag, className, ...options, ...baseClientRefs]);
    const modelAliases = new Map<string, string>();
    for (const type of results) {
      if (collidingNames.has(type)) modelAliases.set(type, `${type}Model`);
    }
    const modelType = tsModelAliasResolver(modelAliases);

    // ---------------------------------------------------------------------
    // Abstract generated base/subset class (not exported from public barrels).
    // ---------------------------------------------------------------------
    const baseImports = [
      `import type { Configuration } from '${relativeSpecifier(baseDirSegments, ['runtime'])}';`,
      ...(usesLayerType && tag !== 'Layer' && !baseClientRefs.has('Layer')
        ? [
            `import type { Layer } from '${relativeSpecifier(baseDirSegments, publicClassPath('Layer'))}';`,
          ]
        : []),
      ...(isRuntime
        ? [
            `import { disposeClient, isClientDisposed, type Disposable } from '${relativeSpecifier(baseDirSegments, ['bridge'])}';`,
          ]
        : operations.length > 0
          ? [
              `import { ${apiTag}API } from '${relativeSpecifier(baseDirSegments, apiImportPath(apiTag))}';`,
            ]
          : []),
      ...(isRuntime
        ? [
            valueTag
              ? `import { ${tag}API } from '${relativeSpecifier(baseDirSegments, apiImportPath(tag))}';`
              : `import type { ${tag}API } from '${relativeSpecifier(baseDirSegments, apiImportPath(tag))}';`,
          ]
        : []),
      ...((!isRuntime || valueTag) && parent
        ? [
            `import { ${parent} as ${parent}Base } from '${relativeSpecifier(baseDirSegments, baseClassPath(parent))}';`,
          ]
        : []),
      ...[...results].sort().map(type => {
        const alias = modelAliases.get(type);
        return `import type { ${type}${alias ? ` as ${alias}` : ''} } from '${relativeSpecifier(baseDirSegments, modelImportPath(type))}';`;
      }),
      ...[...baseClientRefs]
        .sort()
        .filter(name => !(isAnimation && name === 'Sprite'))
        .map(name =>
          name === className
            ? `import type { ${name} as ${name}Runtime } from '${relativeSpecifier(baseDirSegments, publicClassPath(name))}';`
            : `import type { ${name} } from '${relativeSpecifier(baseDirSegments, publicClassPath(name))}';`
        ),
      ...(isAnimation
        ? [
            `import type { SpriteAPI } from '${relativeSpecifier(baseDirSegments, apiImportPath('SpriteAPI'))}';`,
            `import { Sprite } from '${relativeSpecifier(baseDirSegments, baseClassPath('Sprite'))}';`,
          ]
        : []),
    ];
    if (options.size) {
      baseImports.push(
        `import type { ${[...options].sort().join(', ')} } from '${relativeSpecifier(baseDirSegments, ['client', 'options'])}';`
      );
    }
    if (
      [...contract.options.values()].some(
        option =>
          options.has(option.name) &&
          option.properties.some(property => property.name === 'filesystem')
      )
    ) {
      baseImports.push(`import type { IOContext } from '@tochii/osb-sdk-wasm/types';`);
    }
    if (guards.size) {
      baseImports.push(
        `import { ${[...guards].sort().join(', ')} } from '${relativeSpecifier(baseDirSegments, ['client', 'options'])}';`
      );
    }
    const usesCommandEasing = operations.some(op =>
      optionFor(contract, op)?.properties.some(
        property => property.name === 'easing' && property.refs.includes('EasingValue')
      )
    );
    if (tag === 'Sprite' || tag === 'Group' || usesCommandEasing) {
      baseImports.push(
        `import type { CommandEasing, CubicBezierEasingInput } from '${relativeSpecifier(baseDirSegments, ['client', 'options'])}';`
      );
      baseImports.push(
        `import { isCommandEasing, normalizeCommandEasing } from '${relativeSpecifier(baseDirSegments, ['client', 'options'])}';`
      );
    }
    const clientType = (name: string) => (name === className ? `${name}Runtime` : name);
    const methods = operations
      .map(op =>
        tsMethod(tag, op, optionFor(contract, op), clientType, !isRuntime, modelType, contract)
      )
      .join('\n\n');
    const extras =
      tag === 'Sprite'
        ? `\n\n${tsSpriteExtras()}`
        : tag === 'Group'
          ? `\n\n${tsSpriteExtras().replaceAll('sprite', 'group').replaceAll('Sprite', 'Group')}`
          : '';
    const valueModelRaw = valueModelName(tag);
    const valueModelTs = modelAliases.get(valueModelRaw) ?? valueModelRaw;
    const valueChain = [
      ...new Set([tag, ...ancestorsOf(tag)].filter(isValueTag).map(valueModelName)),
    ].map(model => modelAliases.get(model) ?? model);
    const declaredValueTs = valueChain.join(' & ');
    let constructor: string;
    if (valueTag) {
      constructor = parent
        ? `    constructor(\n        configuration: Configuration,\n        value: ${valueModelTs}\n    ) {\n        super(configuration, value as never);\n    }\n\n    declare readonly value: ${declaredValueTs};`
        : `    constructor(\n        protected readonly configuration: Configuration,\n        readonly value: ${valueModelTs}\n    ) {}`;
    } else if (isLayer) {
      constructor = `    constructor(\n        protected readonly configuration: Configuration,\n        protected readonly api: ${tag}API,\n        readonly handle: number\n    ) {}`;
    } else if (isAnimation) {
      constructor = `    private readonly animationApi: AnimationAPI;\n\n    /** Creates a new \`${className}\` base client. */\n    constructor(\n        configuration: Configuration,\n        api: AnimationAPI,\n        sprites: SpriteAPI,\n        layer: number,\n        sprite: number\n    ) {\n        super(configuration, sprites, layer, sprite);\n        this.animationApi = api;\n    }`;
    } else if (isSample) {
      constructor = `    constructor(\n        protected readonly configuration: Configuration,\n        protected readonly api: SampleAPI,\n        readonly layer: number,\n        readonly sample: number\n    ) {}`;
    } else if (isSprite) {
      constructor = `    constructor(\n        protected readonly configuration: Configuration,\n        protected readonly api: SpriteAPI,\n        readonly layer: number,\n        readonly sprite: number\n    ) {}`;
    } else {
      constructor = `    constructor(\n        protected readonly configuration: Configuration,\n        protected readonly api: ${tag}API\n    ) {}`;
    }
    const baseHooks: string[] = [];
    if (tag === 'Generator') {
      baseHooks.push(
        `    /** Creates the public layer client for a layer handle. */\n    protected abstract createLayerClient(handle: number): ${clientType('Layer')};`,
        `    /** Creates the public group client for a layer handle. */\n    protected abstract createGroupClient(handle: number): ${clientType('Group')};`,
        `    /** Creates the public sprite client for a layer/sprite handle pair. */\n    protected abstract createSpriteClient(layer: number, sprite: number): ${clientType('Sprite')};`,
        `    /** Creates the public audio client sharing this generator runtime. */\n    protected abstract createAudioClient(): ${clientType('Audio')};`,
        `    /** Creates a public runtime value client from a factory result. */\n    protected createValueClient(tag: string, _value: unknown): unknown {\n        throw new Error(\`Unsupported runtime value client: \${tag}\`);\n    }`
      );
    } else if (isLayer) {
      baseHooks.push(
        `    /** Creates the public sprite client for a layer/sprite handle pair. */\n    protected abstract createSpriteClient(layer: number, sprite: number): ${clientType('Sprite')};`,
        `    /** Creates the public animation client for a layer/sprite handle pair. */\n    protected abstract createAnimationClient(layer: number, sprite: number): ${clientType('Animation')};`,
        `    /** Creates the public sample client for a layer/sample handle pair. */\n    protected abstract createSampleClient(layer: number, sample: number): ${clientType('Sample')};`,
        `    /** Creates the public group client for a child group handle. */\n    protected abstract createGroupClient(handle: number): ${clientType('Group')};`
      );
    } else if (isSample) {
      baseHooks.push(
        `    /** Creates the public sample client for a layer/sample handle pair. */\n    protected abstract createSampleClient(layer: number, sample: number): ${clientType('Sample')};`
      );
    } else if (valueTag) {
      baseHooks.push(
        `    /** Creates a public runtime value client from an operation result. */\n    protected createValueClient(tag: string, _value: unknown): unknown {\n        throw new Error(\`Unsupported runtime value client: \${tag}\`);\n    }`
      );
    }
    const baseInheritance = isAnimation
      ? ' extends Sprite'
      : valueTag && parent
        ? ` extends ${parent}Base`
        : '';
    let baseText: string;
    if (!isRuntime) {
      const baseDoc = jsdoc(`The stateless osbClient \`${className}\` base client.`);
      baseText = `${baseImports.join('\n')}\n\n${baseDoc}export abstract class ${className}${parent ? ` extends ${parent}Base` : ''} {\n    /** The stateless native bridge configuration resolved by the \`${className}\` superset. */\n    protected static get configuration(): Configuration {\n        throw new Error('osbClient \`${className}\` must be bound to a stateless native bridge.');\n    }\n\n    /** The generated \`${apiTag}\` API client bound to the stateless native bridge. */\n    protected static get api(): object {\n        throw new Error('osbClient \`${className}\` must be bound to a stateless native bridge.');\n    }${constantsText ? `\n\n${constantsText}` : ''}\n\n${methods}${extras}\n}\n`;
    } else {
      const baseDoc = jsdoc(`The abstract osbClient \`${className}\` base client.`);
      baseText = `${baseImports.join('\n')}\n\n${baseDoc}export abstract class ${className}${baseInheritance} implements Disposable {\n    /** Creates a new \`${className}\` base client. */\n${constructor}\n\n    /** Releases this client's native bridge, if it owns one. */\n    dispose(): void {\n        disposeClient(this);\n    }\n\n    /** Whether this client has been disposed. */\n    get isDisposed(): boolean {\n        return isClientDisposed(this);\n    }\n${baseHooks.length ? `\n${baseHooks.join('\n\n')}\n` : ''}\n${methods}${extras}\n}\n`;
    }
    writeFileSync(join(baseOutDir, `${className}.ts`), baseText, 'utf8');

    // ---------------------------------------------------------------------
    // Public superset class.
    // ---------------------------------------------------------------------
    const publicImports: string[] = [
      ...(isRuntime && tag === 'Generator'
        ? []
        : [
            `import type { Configuration } from '${relativeSpecifier(publicDirSegments, ['runtime'])}';`,
          ]),
      isRuntime
        ? tag === 'Generator'
          ? `import {\n    registerClientLifecycle,\n    resolveRuntimeConfiguration,\n    type Disposable,\n} from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`
          : valueTag
            ? `import {\n    registerClientLifecycle,\n    resolveRuntimeConfiguration,\n    type Disposable,\n} from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`
            : `import {\n    registerClientLifecycle,\n    type Disposable,\n} from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`
        : usesFileHost(tag)
          ? `import { ioConfiguration } from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`
          : `import { statelessConfiguration } from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`,
    ];
    publicImports.push(
      `import { ${apiTag}API } from '${relativeSpecifier(publicDirSegments, apiImportPath(apiTag))}';`
    );
    if (isAnimation) {
      publicImports.push(
        `import { AnimationAPI } from '${relativeSpecifier(publicDirSegments, apiImportPath('Animation'))}';`,
        `import { SpriteAPI } from '${relativeSpecifier(publicDirSegments, apiImportPath('Sprite'))}';`
      );
    }
    publicImports.push(
      `import { ${className} as ${className}Base } from '${relativeSpecifier(publicDirSegments, baseClassPath(tag))}';`
    );
    if (isSprite) {
      publicImports.push(
        `import { SpriteAPI } from '${relativeSpecifier(publicDirSegments, apiImportPath('Sprite'))}';`
      );
    }
    for (const name of [...baseClientRefs].sort()) {
      if (name === tag) continue;
      const specifier = relativeSpecifier(publicDirSegments, publicClassPath(name));
      if (runtimeBound.has(name)) {
        publicImports.push(`import { ${name}, ${name}Impl } from '${specifier}';`);
      } else {
        publicImports.push(`import { ${name} } from '${specifier}';`);
      }
    }
    if (tag === 'Generator') {
      publicImports.push(
        `import { Audio, AudioImpl } from '${relativeSpecifier(publicDirSegments, publicClassPath('Audio'))}';`
      );
      publicImports.push(
        `import type { GeneratorOptions } from '${relativeSpecifier(publicDirSegments, ['client', 'options'])}';`
      );
    }
    const valueModelRawPublic = valueModelName(tag);
    const valueModelAliasPublic =
      valueModelRawPublic === className ||
      [...baseClientRefs].includes(valueModelRawPublic) ||
      valueResultTags.has(valueModelRawPublic)
        ? `${valueModelRawPublic}Model`
        : valueModelRawPublic;
    if (valueTag) {
      publicImports.push(
        `import type { GeneratorOptions } from '${relativeSpecifier(publicDirSegments, ['client', 'options'])}';`,
        `import type { ${valueModelRawPublic}${valueModelAliasPublic !== valueModelRawPublic ? ` as ${valueModelAliasPublic}` : ''} } from '${relativeSpecifier(publicDirSegments, modelImportPath(valueModelRawPublic))}';`
      );
      for (const resultTag of [...valueResultTags].sort()) {
        if (resultTag === tag || baseClientRefs.has(resultTag)) continue;
        publicImports.push(
          `import { ${resultTag}Impl } from '${relativeSpecifier(publicDirSegments, publicClassPath(resultTag))}';`
        );
      }
    }
    // Deduplicate imports (Generator imports the same classes it references as hooks).
    const dedupedPublicImports = [...new Set(publicImports)];
    const constructorDoc = jsdoc(
      tag === 'Generator' ? '' : `Creates a new \`${className}\` client.`,
      '    '
    );
    const instanceDoc = jsdoc(`Returns whether \`value\` is a \`${className}\` instance.`, '    ');
    let publicText: string;
    if (!isRuntime) {
      const classDoc = jsdoc(
        `The abstract stateless osbClient \`${className}\` client.\n\nCall its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.`
      );
      const reservedStaticNames = new Set(['length', 'name', 'prototype', 'caller', 'arguments']);
      const ownStaticMethods = operations
        .filter(op => reservedStaticNames.has(op.name))
        .map(
          op =>
            `${tsDoc(tag, op, optionFor(contract, op), [], '    ')}    static readonly ${op.name}: typeof ${className}Base.${op.name} = ${className}Base.${op.name};`
        )
        .join('\n\n');
      publicText = `${dedupedPublicImports.join('\n')}\n\n${classDoc}export abstract class ${className} extends ${className}Base {\n    /** The shared stateless native bridge configuration. */\n    protected static get configuration(): Configuration {\n        return ${usesFileHost(tag) ? 'ioConfiguration()' : 'statelessConfiguration()'};\n    }\n\n    /** The generated \`${apiTag}\` API client bound to the stateless native bridge. */\n    protected static get api(): ${apiTag}API {\n        return new ${apiTag}API(this.configuration);\n    }${ownStaticMethods ? `\n\n${ownStaticMethods}` : ''}\n}\n`;
    } else if (tag === 'Generator') {
      const classDoc = jsdoc(
        `The osbClient \`Generator\` client.\n\nThis is the only runtime client initialized explicitly. Remember to call \`dispose()\` after use to release its native runtime.`
      );
      const publicConstructor = `    /** Creates a new \`Generator\` client with the default 640x480 resolution. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new \`Generator\` client with the given storyboard resolution. Remember to dispose it after use when initialized explicitly. */
    constructor(width: number, height?: number);
    /** Creates a new \`Generator\` client using the given options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new \`Generator\` client. Remember to dispose it after use when initialized explicitly. */
    constructor(optionsOrWidth?: GeneratorOptions | number, height = 480) {
        const options: GeneratorOptions =
            typeof optionsOrWidth === 'number'
                ? { width: optionsOrWidth, height }
                : (optionsOrWidth ?? {});
        const width = options.width ?? 640;
        const heightValue = options.height ?? 480;
        const resolved = resolveRuntimeConfiguration(options.configuration ?? undefined, width, heightValue, options.filesystem);
        super(resolved.configuration, new ${tag}API(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }`;
      const valueCases = [...runtimeValueTags]
        .sort()
        .map(
          valueTagName =>
            `            case '${valueTagName}':\n                return new ${valueTagName}Impl(this.configuration, value as never);`
        )
        .join('\n');
      const publicHooks = `
    protected createLayerClient(handle: number): Layer {
        return new LayerImpl(this.configuration, handle);
    }

    protected createGroupClient(handle: number): Group {
        return new GroupImpl(this.configuration, handle);
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new SpriteImpl(this.configuration, layer, sprite);
    }

    protected createAudioClient(): Audio {
        return new AudioImpl(this.configuration);
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
${valueCases}
            default:
                throw new Error(\`Unknown runtime value client: \${tag}\`);
        }
    }`;
      publicText = `${dedupedPublicImports.join('\n')}\n\n${classDoc}export class ${className} extends ${className}Base implements Disposable {\n${constructorDoc}${publicConstructor}\n\n${instanceDoc}    static instanceOf(value: unknown): value is ${className} {\n        return value instanceof ${className};\n    }${publicHooks}\n}\n`;
    } else if (valueTag) {
      const valueCases = [...valueResultTags]
        .sort()
        .map(resultTag => {
          const implName = resultTag === tag ? `${className}Impl` : `${resultTag}Impl`;
          return `            case '${resultTag}':\n                return new ${implName}(this.configuration, value as never);`;
        })
        .join('\n');
      const classDoc = jsdoc(
        `The osbClient \`${className}\` runtime value client.\n\nInitialize it directly or obtain it from the \`Generator\` factories; remember to call \`dispose()\` after use when initialized explicitly.`
      );
      const publicConstructor = `    /** Creates a new \`${className}\` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new \`${className}\` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: ${valueModelAliasPublic}, configuration?: Configuration);
    /** Creates a new \`${className}\` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new \`${className}\` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: ${valueModelAliasPublic} | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as ${valueModelAliasPublic};
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }`;
      const valueHook = `\n\n    protected createValueClient(tag: string, value: unknown): unknown {\n        switch (tag) {\n${valueCases}\n            default:\n                throw new Error(\`Unknown runtime value client: \${tag}\`);\n        }\n    }`;
      publicText = `${dedupedPublicImports.join('\n')}\n\n${classDoc}export class ${className} extends ${className}Base implements Disposable {\n${publicConstructor}\n\n${instanceDoc}    static instanceOf(value: unknown): value is ${className} {\n        return value instanceof ${className}Base;\n    }\n\n    static [Symbol.hasInstance](value: unknown): boolean {\n        return value instanceof ${className}Base;\n    }${valueHook}\n}\n\n/** Internal concrete \`${className}\` implementation returned by the runtime value factories. */\nexport class ${className}Impl extends ${className} {\n    /** Creates the concrete \`${className}\` implementation sharing the parent runtime configuration. */\n    constructor(configuration: Configuration, value: ${valueModelAliasPublic}) {\n        super(value, configuration);\n    }\n}\n`;
    } else {
      const classDoc = jsdoc(
        `The abstract osbClient \`${className}\` client.\n\nObtain an instance from the \`Generator\` or another runtime factory; it cannot be initialized explicitly.`
      );
      const params = isLayer
        ? `configuration: Configuration, api: ${tag}API, handle: number`
        : isAnimation
          ? 'configuration: Configuration, api: AnimationAPI, sprites: SpriteAPI, layer: number, sprite: number'
          : isSprite
            ? 'configuration: Configuration, api: SpriteAPI, layer: number, sprite: number'
            : isSample
              ? 'configuration: Configuration, api: SampleAPI, layer: number, sample: number'
              : `configuration: Configuration, api: ${tag}API`;
      const superArgs = isLayer
        ? 'configuration, api, handle'
        : isAnimation
          ? 'configuration, api, sprites, layer, sprite'
          : isSprite
            ? 'configuration, api, layer, sprite'
            : isSample
              ? 'configuration, api, layer, sample'
              : 'configuration, api';
      const implParams = isLayer
        ? 'configuration: Configuration, handle: number'
        : isAnimation || isSprite
          ? 'configuration: Configuration, layer: number, sprite: number'
          : isSample
            ? 'configuration: Configuration, layer: number, sample: number'
            : 'configuration: Configuration';
      const implSuperArgs = isLayer
        ? `configuration, new ${tag}API(configuration), handle`
        : isAnimation
          ? 'configuration, new AnimationAPI(configuration), new SpriteAPI(configuration), layer, sprite'
          : isSprite
            ? 'configuration, new SpriteAPI(configuration), layer, sprite'
            : isSample
              ? 'configuration, new SampleAPI(configuration), layer, sample'
              : `configuration, new ${tag}API(configuration)`;
      const publicHooks: string[] = [];
      if (isLayer) {
        publicHooks.push(
          `    protected createSpriteClient(layer: number, sprite: number): Sprite {\n        return new SpriteImpl(this.configuration, layer, sprite);\n    }`,
          `    protected createAnimationClient(layer: number, sprite: number): Animation {\n        return new AnimationImpl(this.configuration, layer, sprite);\n    }`,
          `    protected createSampleClient(layer: number, sample: number): Sample {\n        return new SampleImpl(this.configuration, layer, sample);\n    }`,
          `    protected createGroupClient(handle: number): Group {\n        return new GroupImpl(this.configuration, handle);\n    }`
        );
      } else if (isSample) {
        publicHooks.push(
          `    protected createSampleClient(layer: number, sample: number): Sample {\n        return new SampleImpl(this.configuration, layer, sample);\n    }`
        );
      }
      const baseCheck = isSprite ? 'SpriteBase' : isAnimation ? 'AnimationBase' : className;
      const spriteHasInstance = isSprite
        ? `\n\n    /** Whether \`value\` is a sprite or animation client. */\n    static [Symbol.hasInstance](value: unknown): boolean {\n        return value instanceof SpriteBase;\n    }`
        : '';
      publicText = `${dedupedPublicImports.join('\n')}\n\n${classDoc}export abstract class ${className} extends ${className}Base implements Disposable {\n    protected constructor(${params}) {\n        super(${superArgs});\n        registerClientLifecycle(this, () => {});\n    }\n\n${instanceDoc}    static instanceOf(value: unknown): value is ${className} {\n        return value instanceof ${baseCheck};\n    }${spriteHasInstance}${publicHooks.length ? `\n\n${publicHooks.join('\n\n')}` : ''}\n}\n\n/** Internal concrete \`${className}\` implementation returned by the superset factories. */\nexport class ${className}Impl extends ${className} {\n    /** Creates the concrete \`${className}\` implementation sharing the parent runtime configuration. */\n    constructor(${implParams}) {\n        super(${implSuperArgs});\n    }\n}\n`;
    }
    writeFileSync(join(outDir, `${className}.ts`), publicText, 'utf8');
    if (!(section === 'runtime' && className === 'Audio')) {
      const target = publicClassPath(tag);
      sections[section].push(
        `export { ${className} } from '${relativeSpecifier(['client', section], target)}';`
      );
    }
  }
  for (const [section, entries] of Object.entries(sections)) {
    writeFileSync(join(dir, section, 'index.ts'), `${entries.slice().sort().join('\n')}\n`, 'utf8');
  }
  writeFileSync(
    join(dir, 'index.ts'),
    `export * from './options';\n${Object.entries(sections)
      .map(([section]) => `export * from './${section}';`)
      .join('\n')}\n`,
    'utf8'
  );
}

export function emitTypeScriptClient(): void {
  emitTypeScript(readContract());
}

/** Renames the value parameters of a sprite command helper's overload signatures. */
function tsRenameCommandParams(text: string, name: string): string {
  const names = commandValueNames(name);
  return text
    .split('\n')
    .map(line =>
      /^\s+async \w+\((?!a: )/.test(line)
        ? line
            .replace(/\bstart(?=: )/, names.start)
            .replace(/\bend(?=: )/, names.end)
            .replace(/\bvalue(?=: )/, names.single)
        : line
    )
    .join('\n');
}
