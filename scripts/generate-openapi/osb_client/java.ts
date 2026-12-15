import { mkdirSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { targets } from '../shared';
import {
  allRequestProperties,
  clientName,
  osbClientResultInfo,
  clear,
  isBindingProperty,
  operationSummary,
  optionFor,
  optionsDescription,
  orderedProperties,
  parameterDescription,
  pascal,
  readContract,
  refName,
  requestModelGenerated,
  sectionOf,
} from './shared';
import type { Contract, Operation, OptionModel } from './shared';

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

function emitJavaOptions(dir: string, contract: Contract): void {
  for (const option of contract.options.values()) {
    if (option.properties.length === 0) continue;
    const models = new Set<string>();
    for (const property of option.properties) {
      for (const ref of property.refs) models.add(ref);
    }
    const imports = [
      ...[...models].sort().map(type => `import moe.tochi.osbtk.model.${type};`),
      'import java.util.List;',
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
        return `${javaDoc(
          property.description ?? `The \`${property.name}\` value.`,
          '        '
        )}        public Builder ${property.name}(${type} value) {\n            this.${property.name} = value;\n            return this;\n        }`;
      })
      .join('\n\n');
    const required = option.properties
      .filter(property => property.required)
      .map(
        property =>
          `            java.util.Objects.requireNonNull(${property.name}, "${property.name}");`
      )
      .join('\n');
    const text = `package moe.tochi.osbtk.client;\n\n${imports.join('\n')}\n\n${javaDoc(
      option.description ?? `A \`${option.name}\` request.`
    )}public final class ${option.name} {\n${fields}\n\n    private ${option.name}(Builder builder) {\n${assignments}\n    }\n\n    /**\n     * Creates a new builder for these options.\n     *\n     * @return a new builder\n     */\n    public static Builder builder() {\n        return new Builder();\n    }\n\n    /**\n     * Builder for {@link ${option.name}}.\n     */\n    public static final class Builder {\n${builderFields}\n\n${builderSetters}\n\n        /**\n         * Builds the options.\n         *\n         * @return the built options\n         */\n        public ${option.name} build() {\n${required ? `${required}\n` : ''}            return new ${option.name}(this);\n        }\n    }\n}\n`;
    writeFileSync(join(dir, `${option.name}.java`), text, 'utf8');
  }
}

function javaResult(tag: string, name: string, op: Operation): string {
  const info = osbClientResultInfo(tag, op);
  switch (info.kind) {
    case 'sprite':
      return 'Sprite';
    case 'animation':
      return 'Animation';
    case 'sample':
      return 'Sample';
    case 'layerObject':
      return 'Layer';
    case 'groupObject':
      return 'Group';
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
    default:
      return info.array
        ? `List<moe.tochi.osbtk.model.${info.raw}>`
        : info.raw
          ? `moe.tochi.osbtk.model.${info.raw}`
          : 'void';
  }
}

function javaRequest(tag: string, source: string, contract: Contract): string {
  if (!requestModelGenerated(contract, source)) return 'new java.util.HashMap<String, Object>()';
  const properties = allRequestProperties(source, contract)
    .map(property => {
      let value: string;
      if (isBindingProperty(property.name, property.property)) {
        const spriteBound = tag === 'Sprite' || tag === 'Animation';
        if (property.name === 'layerHandle')
          value = tag === 'Layer' || tag === 'Group' ? 'this.handle' : 'null';
        else if (tag === 'Sample') {
          if (property.name === 'layer') value = 'this.layer';
          else if (property.name === 'sample') value = 'this.sample';
          else value = 'this.layer';
        } else if (property.name === 'sprite') value = spriteBound ? 'this.sprite' : 'sprite';
        else value = spriteBound ? 'this.layer' : 'this.handle';
      } else {
        value = `options.${property.name}`;
      }
      return `            .${property.name}(${value})`;
    })
    .join('\n');
  return `new ${source}()\n${properties}`;
}

/** The typed command helpers on the OsbClient `Sprite` client (the three shapes). */
function javaSpriteExtras(): string {
  const scalar = (
    name: string,
    kind: string
  ) => `${doc(`Adds a \`${kind}\` command using an easing and a value range.`)}
    public void ${name}(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command("${kind}", startTime, endTime, easing, start, end);
    }

${doc(`Adds a \`${kind}\` command with linear easing.`)}
    public void ${name}(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        ${name}(Easing.NONE, startTime, endTime, start, end);
    }

${doc(`Sets \`${kind}\` at a single time.`)}
    public void ${name}(Double time, Double value) throws ApiException {
        ${name}(Easing.NONE, time, time, value, value);
    }

${doc(`Adds a \`${kind}\` command with a cubic-bezier easing.`)}
    public void ${name}(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command("${kind}", startTime, endTime, Easing.NONE, start, end, null, easing);
    }

${doc(`Adds a \`${kind}\` command from [x1, y1, x2, y2] cubic-bezier control points.`)}
    public void ${name}(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        ${name}(cubicBezier(easing), startTime, endTime, start, end);
    }`;
  const vector = (
    name: string,
    kind: string
  ) => `${doc(`Adds a \`${kind}\` command using an easing and a vector range.`)}
    public void ${name}(Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command("${kind}", startTime, endTime, easing, start, end);
    }

${doc(`Adds a \`${kind}\` command with linear easing.`)}
    public void ${name}(Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        ${name}(Easing.NONE, startTime, endTime, start, end);
    }

${doc(`Sets \`${kind}\` at a single time.`)}
    public void ${name}(Double time, Vector2 value) throws ApiException {
        ${name}(Easing.NONE, time, time, value, value);
    }

${doc(`Adds a \`${kind}\` command with a cubic-bezier easing.`)}
    public void ${name}(CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command("${kind}", startTime, endTime, Easing.NONE, start, end, null, easing);
    }

${doc(`Adds a \`${kind}\` command from [x1, y1, x2, y2] cubic-bezier control points.`)}
    public void ${name}(double[] easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        ${name}(cubicBezier(easing), startTime, endTime, start, end);
    }`;
  const color = (
    name: string,
    kind: string
  ) => `${doc(`Adds a \`${kind}\` command using an easing and a color range.`)}
    public void ${name}(Easing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command("${kind}", startTime, endTime, easing, start, end);
    }

${doc(`Adds a \`${kind}\` command with linear easing.`)}
    public void ${name}(Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        ${name}(Easing.NONE, startTime, endTime, start, end);
    }

${doc(`Sets \`${kind}\` at a single time.`)}
    public void ${name}(Double time, Color4 value) throws ApiException {
        ${name}(Easing.NONE, time, time, value, value);
    }

${doc(`Adds a \`${kind}\` command with a cubic-bezier easing.`)}
    public void ${name}(CubicBezierEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command("${kind}", startTime, endTime, Easing.NONE, start, end, null, easing);
    }

${doc(`Adds a \`${kind}\` command from [x1, y1, x2, y2] cubic-bezier control points.`)}
    public void ${name}(double[] easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        ${name}(cubicBezier(easing), startTime, endTime, start, end);
    }`;
  const parameter = (
    name: string,
    parameter: string
  ) => `${doc(`Adds a \`${parameter}\` parameter command.`)}
    public void ${name}(Double startTime, Double endTime) throws ApiException {
        command("parameter", startTime, endTime, Easing.NONE, 1, 1, ParameterType.${parameter});
    }

${doc(`Sets the \`${parameter}\` parameter at a single time.`)}
    public void ${name}(Double time) throws ApiException {
        ${name}(time, time);
    }`;
  const doc = (summary: string) => `    /** ${summary} */`;
  return [
    scalar('moveX', 'moveX'),
    scalar('moveY', 'moveY'),
    scalar('scale', 'scale'),
    scalar('rotate', 'rotate'),
    scalar('fade', 'fade'),
    vector('move', 'move'),
    vector('scaleVec', 'scaleVec'),
    vector('anchor', 'anchor'),
    color('color', 'color'),
    color('colorHsb', 'colorHsb'),
    parameter('additive', 'ADDITIVE'),
    parameter('flipH', 'FLIP_HORIZONTAL'),
    parameter('flipV', 'FLIP_VERTICAL'),
    `${doc('Adds a `parameter` command with an explicit parameter kind.')}
    public void parameter(Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command("parameter", startTime, endTime, easing, 1, 1, parameter);
    }`,
    `${doc('Adds a `parameter` command with a cubic-bezier easing.')}
    public void parameter(CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command("parameter", startTime, endTime, Easing.NONE, 1, 1, parameter, easing);
    }`,
    `${doc('Builds a cubic-bezier easing from `[x1, y1, x2, y2]` control points.')}
    private static CubicBezierEasing cubicBezier(double[] points) {
        if (points.length != 4) throw new IllegalArgumentException("Cubic-bezier easing needs four control points");
        return new CubicBezierEasing().x1(points[0]).y1(points[1]).x2(points[2]).y2(points[3]);
    }`,
  ].join('\n\n');
}

/** The typed command helpers on the OsbClient `Group` client. */
function javaGroupExtras(): string {
  return javaSpriteExtras().replaceAll('sprite', 'group');
}

const javaGeneratorGetterNames = new Set([
  'getSprite',
  'getLine',
  'getTriangle',
  'getMesh',
  'getScene',
  'getCamera',
]);

function javaGeneratorGetterMethod(
  tag: string,
  op: Operation,
  option: OptionModel | undefined,
  contract: Contract
): string | undefined {
  if (tag !== 'Generator' || !option) return undefined;
  if (op.name !== 'getLayer' && !javaGeneratorGetterNames.has(op.name)) return undefined;
  const method = javaMethodName(op.name);
  const result = javaResult(tag, op.name, op);
  const docs = (params: { name: string; description: string }[]) =>
    javaMethodDoc(tag, op, option, params, result !== 'void');
  if (op.name === 'getLayer') {
    const call = javaRequest('Generator', 'LayerHandleRequest', contract);
    return [
      `${docs([{ name: 'name', description: 'The layer name.' }])}    public int getLayer(String name) throws ApiException {
        return getLayer(LayerHandleOptions.builder().name(name).build());
    }`,
      `${docs([
        { name: 'name', description: 'The layer name.' },
        {
          name: 'osbLayer',
          description:
            'The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.',
        },
      ])}    public int getLayer(String name, OsbLayer osbLayer) throws ApiException {
        return getLayer(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }`,
      `${docs([{ name: 'index', description: 'The layer index to look up.' }])}    public int getLayer(int index) throws ApiException {
        return getLayer(LayerHandleOptions.builder().index(index).build());
    }`,
      `${docs([
        { name: 'index', description: 'The layer index to look up.' },
        {
          name: 'osbLayer',
          description: 'Optional osu! layer filter that constrains the index search.',
        },
      ])}    public int getLayer(int index, OsbLayer osbLayer) throws ApiException {
        return getLayer(LayerHandleOptions.builder().index(index).osbLayer(osbLayer).build());
    }`,
      `${docs([{ name: 'options', description: optionsDescription(option) }])}    public int getLayer(LayerHandleOptions options) throws ApiException {
        return api.getLayer(${call}).getLayer();
    }`,
    ].join('\n\n');
  }
  const call = javaRequest('Generator', option.source, contract);
  return [
    `${docs([{ name: 'index', description: 'The object index to look up.' }])}    public ${result} ${method}(int index) throws ApiException {
        return ${method}(GeneratorObjectOptions.builder().index(index).build());
    }`,
    `${docs([{ name: 'name', description: 'The object name to look up.' }])}    public ${result} ${method}(String name) throws ApiException {
        return ${method}(GeneratorObjectOptions.builder().name(name).build());
    }`,
    `${docs([{ name: 'options', description: optionsDescription(option) }])}    public ${result} ${method}(GeneratorObjectOptions options) throws ApiException {
        return api.${method}(${call});
    }`,
  ].join('\n\n');
}

function emitJava(contract: Contract): void {
  const dir = join(targets.java, 'moe', 'tochi', 'osbtk', 'client');
  clear(dir);
  emitJavaOptions(dir, contract);
  for (const [tag, operations] of [...contract.operations].sort()) {
    const className = clientName(tag);
    const isLayer = tag === 'Layer' || tag === 'Group';
    const isSprite = tag === 'Sprite';
    const isSample = tag === 'Sample';
    const bound = isLayer || isSprite || tag === 'Animation' || isSample;
    const section = sectionOf(tag);
    const outDir = join(dir, section);
    mkdirSync(outDir, { recursive: true });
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
      if (isLayer && (op.name === 'createSprite' || op.name === 'createAnimation')) {
        models.add('Handle');
      }
      if (isLayer && op.name === 'createSample') models.add('SampleHandle');
      if (isSample && op.name === 'create') models.add('SampleHandle');
      if (isLayer && op.name === 'createGroup') models.add('LayerHandle');
      const option = optionFor(contract, op);
      if (option) {
        if (option.properties.length > 0) optionNames.add(option.name);
        for (const property of option.properties) {
          for (const ref of property.refs) models.add(ref);
        }
      }
    }
    const imports = [
      'import moe.tochi.osbtk.ApiException;',
      `import moe.tochi.osbtk.api.${tag}API;`,
      ...[...models]
        .filter(type => type !== tag)
        .sort()
        .map(type => `import moe.tochi.osbtk.model.${type};`),
      ...[...optionNames].sort().map(type => `import moe.tochi.osbtk.client.${type};`),
      ...(isLayer
        ? [
            'import moe.tochi.osbtk.api.AnimationAPI;',
            'import moe.tochi.osbtk.api.SampleAPI;',
            'import moe.tochi.osbtk.api.SpriteAPI;',
            ...(tag === 'Layer' ? ['import moe.tochi.osbtk.api.GroupAPI;'] : []),
          ]
        : []),
      ...(tag === 'Sprite'
        ? ['import moe.tochi.osbtk.model.Color4;', 'import moe.tochi.osbtk.model.Vector2;']
        : []),
    ];
    const methods = operations
      .map(op => {
        const option = optionFor(contract, op);
        const getter = javaGeneratorGetterMethod(tag, op, option, contract);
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
        const result = javaResult(tag, op.name, op);
        let text: string;
        if (isLayer && op.name === 'createSprite') {
          text = `    public ${result} ${javaMethodName(op.name)}(${args}) throws ApiException {\n        Handle handle = api.${javaApiMethodName(op.name)}(${call});\n        return new Sprite(this.sprites, handle.getLayer(), handle.getSprite());\n    }`;
        } else if (isLayer && op.name === 'createAnimation') {
          text = `    public ${result} ${javaMethodName(op.name)}(${args}) throws ApiException {\n        Handle handle = api.${javaApiMethodName(op.name)}(${call});\n        return new Animation(this.animations, handle.getLayer(), handle.getSprite());\n    }`;
        } else if (isLayer && op.name === 'createSample') {
          text = `    public ${result} ${javaMethodName(op.name)}(${args}) throws ApiException {\n        SampleHandle handle = api.${javaApiMethodName(op.name)}(${call});\n        return new Sample(this.samples, handle.getLayer(), handle.getSample());\n    }`;
        } else if (isLayer && op.name === 'createGroup') {
          const groupApi = tag === 'Layer' ? 'new GroupAPI(this.api.getApiClient())' : 'this.api';
          text = `    public ${result} ${javaMethodName(op.name)}(${args}) throws ApiException {\n        LayerHandle handle = api.${javaApiMethodName(op.name)}(${call});\n        return new Group(${groupApi}, this.sprites, this.animations, this.samples, handle.getLayer());\n    }`;
        } else if (isSample && op.name === 'create') {
          text = `    public ${result} ${javaMethodName(op.name)}(${args}) throws ApiException {\n        SampleHandle handle = api.${javaApiMethodName(op.name)}(${call});\n        return new Sample(this.api, handle.getLayer(), handle.getSample());\n    }`;
        } else {
          const info = osbClientResultInfo(tag, op);
          if (info.kind === 'void') {
            text = `    public void ${javaMethodName(op.name)}(${args}) throws ApiException {\n        api.${javaApiMethodName(op.name)}(${call});\n    }`;
          } else {
            const access = info.property ? `.get${pascal(info.property)}()` : '';
            text = `    public ${result} ${javaMethodName(op.name)}(${args}) throws ApiException {\n        return api.${javaApiMethodName(op.name)}(${call})${access};\n    }`;
          }
        }
        const overloads: string[] = [];
        if (
          option &&
          option.properties.length > 0 &&
          !option.properties.some(property => property.type === tag)
        ) {
          const order = orderedProperties(option);
          const requiredCount = order.filter(property => property.required).length;
          const start = requiredCount === 0 ? 0 : requiredCount;
          for (let arity = start; arity <= order.length; arity++) {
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
            const setters = subset.map(property => `.${property.name}(${property.name})`).join('');
            const invocation = `${javaMethodName(op.name)}(${option.name}.builder()${setters}.build());`;
            const body =
              result === 'void' ? `        ${invocation}` : `        return ${invocation}`;
            const doc = javaMethodDoc(
              tag,
              op,
              option,
              subset.map(property => ({
                name: property.name,
                description: parameterDescription(property),
              })),
              result !== 'void'
            );
            overloads.push(
              `${doc}    public ${result} ${javaMethodName(op.name)}(${parameters}) throws ApiException {\n${body}\n    }`
            );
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
    const member = isLayer
      ? `    private final ${tag}API api;\n    private final SpriteAPI sprites;\n    private final AnimationAPI animations;\n    private final SampleAPI samples;\n    private final int handle;\n\n    /**\n     * Creates a ${tag.toLowerCase()} client bound to a ${tag.toLowerCase()} handle.\n     *\n     * @param api the ${tag.toLowerCase()} API\n     * @param sprites the sprite API\n     * @param handle the ${tag.toLowerCase()} handle\n     */\n    public ${tag}(${tag}API api, SpriteAPI sprites, int handle) {\n        this(api, sprites, new AnimationAPI(api.getApiClient()), new SampleAPI(api.getApiClient()), handle);\n    }\n\n    /**\n     * Creates a ${tag.toLowerCase()} client bound to a ${tag.toLowerCase()} handle with explicit animation and sample APIs.\n     *\n     * @param api the ${tag.toLowerCase()} API\n     * @param sprites the sprite API\n     * @param animations the animation API\n     * @param samples the sample API\n     * @param handle the ${tag.toLowerCase()} handle\n     */\n    public ${tag}(${tag}API api, SpriteAPI sprites, AnimationAPI animations, SampleAPI samples, int handle) {\n        this.api = api;\n        this.sprites = sprites;\n        this.animations = animations;\n        this.samples = samples;\n        this.handle = handle;\n    }`
      : isSample
        ? `    private final SampleAPI api;\n    private final int layer;\n    private final int sample;\n\n    /**\n     * Creates an unbound sample client.\n     *\n     * @param api the sample API\n     */\n    public Sample(SampleAPI api) {\n        this(api, 0, 0);\n    }\n\n    /**\n     * Creates a sample client bound to a layer/sample handle pair.\n     *\n     * @param api the sample API\n     * @param layer the layer handle\n     * @param sample the sample handle\n     */\n    public Sample(SampleAPI api, int layer, int sample) {\n        this.api = api;\n        this.layer = layer;\n        this.sample = sample;\n    }`
        : bound
          ? `    private final ${tag}API api;\n    private final int layer;\n    private final int sprite;\n\n    /**\n     * Creates a ${tag} client bound to a layer/sprite handle pair.\n     *\n     * @param api the ${tag} API\n     * @param layer the layer handle\n     * @param sprite the sprite handle\n     */\n    public ${tag}(${tag}API api, int layer, int sprite) {\n        this.api = api;\n        this.layer = layer;\n        this.sprite = sprite;\n    }`
          : `    private final ${tag}API api;\n\n    /**\n     * Creates a ${className} OsbClient.\n     *\n     * @param api the ${tag} API\n     */\n    public ${className}(${tag}API api) {\n        this.api = api;\n    }`;
    const text = `package moe.tochi.osbtk.client.${section};\n\n${imports.join('\n')}\nimport java.util.List;\n\n${javaDoc(`The OsbClient \`${className}\` client.`)}public final class ${className} {\n${member}\n\n    /**\n     * Whether \`value\` is a \`${className}\` client.\n     *\n     * @param value the value to test\n     * @return true when the value is a \`${className}\` client\n     */\n    public static boolean instanceOf(Object value) {\n        return value instanceof ${className};\n    }\n\n${methods}${tag === 'Sprite' ? `\n\n${javaSpriteExtras()}` : tag === 'Group' ? `\n\n${javaGroupExtras()}` : ''}\n}\n`;
    writeFileSync(join(outDir, `${className}.java`), text, 'utf8');
  }
}

export function emitJavaClient(): void {
  emitJava(readContract());
}
