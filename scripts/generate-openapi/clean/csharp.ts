import { mkdirSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { targets } from '../shared';
import {
  allRequestProperties,
  cleanResultInfo,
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
  sectionOf,
} from './shared';
import type { Contract, Operation, OptionModel } from './shared';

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
  if (inner.$ref) {
    const name = refName(inner)!;
    const type = qualified ? `Model.${name}` : name;
    const isEnum = Array.isArray(contract.schemas[name]?.enum);
    return isEnum && !property.required ? `${type}?` : type;
  }
  if (types.includes('array')) {
    const item = csharpType(
      { name: property.name, property: inner.items ?? {}, required: true },
      contract,
      qualified
    );
    return `List<${item}>`;
  }
  switch (types[0]) {
    case 'integer':
      return property.required ? 'int' : 'int?';
    case 'number':
      return property.required ? 'double' : 'double?';
    case 'boolean':
      return property.required ? 'bool' : 'bool?';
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
          return `${xml(property.description)}    public ${type} ${pascal(property.name)} { get; set; }`;
        })
        .join('\n\n');
      return `${xml(option.description, '')}public sealed class ${option.name}\n{\n${properties}\n}`;
    })
    .join('\n\n');
  const text = `#nullable disable\nusing System.Collections.Generic;\nusing tochiRes.osbTK.Model;\n\nnamespace tochiRes.osbTK.Client;\n\n${classes}\n`;
  writeFileSync(join(dir, 'Options.cs'), text, 'utf8');
}

function csharpRequest(tag: string, source: string, contract: Contract): string {
  const spriteBound = tag === 'Sprite' || tag === 'Animation';
  const properties = allRequestProperties(source, contract).map(property => {
    if (isBindingProperty(property.name, property.property)) {
      if (property.name === 'layerHandle') return tag === 'Layer' ? 'this.handle' : 'null';
      if (property.name === 'sprite') return spriteBound ? 'this.sprite' : 'sprite';
      if (property.name === 'sample') return tag === 'Sample' ? 'this.sample' : 'sample';
      return spriteBound || tag === 'Sample' ? 'this.layer' : 'this.handle';
    }
    return `options.${pascal(property.name)}`;
  });
  return `new Model.${source}(${properties.join(', ')})`;
}

/** The typed command helpers on the clean `Sprite` client (the three shapes). */
function csharpSpriteExtras(): string {
  const scalar = (
    name: string,
    kind: string
  ) => `    public Sprite ${name}(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("${kind}", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite ${name}(double startTime, double endTime, double start, double end) =>
        ${name}(Easing.None, startTime, endTime, start, end);

    public Sprite ${name}(double time, double value) =>
        ${name}(Easing.None, time, time, value, value);`;
  const vector = (
    name: string,
    kind: string
  ) => `    public Sprite ${name}(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("${kind}", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite ${name}(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ${name}(Easing.None, startTime, endTime, start, end);

    public Sprite ${name}(double time, Vector2 value) =>
        ${name}(Easing.None, time, time, value, value);`;
  const color = (
    name: string,
    kind: string
  ) => `    public Sprite ${name}(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command("${kind}", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite ${name}(double startTime, double endTime, Color4 start, Color4 end) =>
        ${name}(Easing.None, startTime, endTime, start, end);

    public Sprite ${name}(double time, Color4 value) =>
        ${name}(Easing.None, time, time, value, value);`;
  const parameter = (
    name: string,
    parameter: string
  ) => `    public Sprite ${name}(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.${parameter});
        return this;
    }

    public Sprite ${name}(double time) =>
        ${name}(time, time);`;
  return [
    scalar('MoveX', 'moveX'),
    scalar('MoveY', 'moveY'),
    scalar('Scale', 'scale'),
    scalar('Rotate', 'rotate'),
    scalar('Fade', 'fade'),
    vector('Move', 'move'),
    vector('ScaleVec', 'scaleVec'),
    vector('Anchor', 'anchor'),
    color('Color', 'color'),
    color('ColorHsb', 'colorHsb'),
    parameter('Additive', 'Additive'),
    parameter('FlipH', 'FlipHorizontal'),
    parameter('FlipV', 'FlipVertical'),
    `    public Sprite Parameter(Easing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command("parameter", startTime, endTime, easing, 1, 1, parameter);
        return this;
    }`,
    `    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    public double RotationAt(double time) => StateAt(time).Rotation;

    public double OpacityAt(double time) => StateAt(time).Opacity;

    public Model.Color4 ColorAt(double time) => StateAt(time).Color;

    public Model.Vector2 AnchorAt(double time) => StateAt(time).Anchor;

    public Sprite SetAnchor(Model.Vector2 anchor) => Anchor(0, anchor);

    public bool AdditiveAt(double time) => StateAt(time).Additive;

    public bool FlipHAt(double time) => StateAt(time).FlipH;

    public bool FlipVAt(double time) => StateAt(time).FlipV;`,
  ].join('\n\n');
}

function emitCSharp(contract: Contract): void {
  const dir = join(targets.csharp, '..', 'Client');
  clear(dir);
  emitCSharpOptions(dir, contract);
  for (const [tag, operations] of [...contract.operations].sort()) {
    const isLayer = tag === 'Layer';
    const isSprite = tag === 'Sprite';
    const isSample = tag === 'Sample';
    const bound = isLayer || isSprite || tag === 'Animation' || isSample;
    const apiField = tag === 'Animation' ? 'animationApi' : 'api';
    const section = sectionOf(tag);
    const outDir = join(dir, pascal(section));
    mkdirSync(outDir, { recursive: true });
    const methods = operations
      .map(op => {
        const option = optionFor(contract, op);
        const hasOptions = (option?.properties.length ?? 0) > 0;
        let args = '';
        let call = '';
        if (isLayer && op.body === 'HandleRequest') {
          args = 'int sprite';
          call = csharpRequest(tag, op.body, contract);
        } else if (option) {
          args = hasOptions ? `${option.name} options` : '';
          call = csharpRequest(tag, option.source, contract);
        } else if (bound && op.body === 'HandleRequest') {
          call = csharpRequest(tag, 'HandleRequest', contract);
        }
        const result = csharpResult(tag, op.name, op);
        const method = pascal(op.name);
        const apiMethod = op.name === 'new' ? 'CallNew' : method;
        let text: string;
        if (isLayer && op.name === 'createSprite') {
          text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${apiField}.${apiMethod}(${call});\n        return new Sprite(this.sprites, handle.Layer, handle.Sprite);\n    }`;
        } else if (isLayer && op.name === 'createAnimation') {
          text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${apiField}.${apiMethod}(${call});\n        return new Animation(this.animations, this.sprites, handle.Layer, handle.Sprite);\n    }`;
        } else if (isLayer && op.name === 'createSample') {
          text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${apiField}.${apiMethod}(${call});\n        return new Sample(this.samples, handle.Layer, handle.Sample);\n    }`;
        } else if (isSample && op.name === 'create') {
          text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${apiField}.${apiMethod}(${call});\n        return new Sample(this.api, handle.Layer, handle.Sample);\n    }`;
        } else if (isLayer && op.name === 'createSegment') {
          text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${apiField}.${apiMethod}(${call});\n        return new Layer(this.api, this.sprites, this.animations, this.samples, handle.Layer);\n    }`;
        } else {
          const info = cleanResultInfo(tag, op);
          const hide = tag === 'Animation' && op.name === 'info' ? 'new ' : '';
          if (info.kind === 'void' && isSprite) {
            text = `    public Sprite ${method}(${args})\n    {\n        ${apiField}.${apiMethod}(${call});\n        return this;\n    }`;
          } else if (info.kind === 'void' && isLayer) {
            text = `    public Layer ${method}(${args})\n    {\n        ${apiField}.${apiMethod}(${call});\n        return this;\n    }`;
          } else if (info.kind === 'void') {
            text = `    public void ${method}(${args})\n    {\n        ${apiField}.${apiMethod}(${call});\n    }`;
          } else {
            const access = info.property
              ? `.${info.property === 'version' ? 'VarVersion' : pascal(info.property)}`
              : '';
            text = `    public ${hide}${result} ${method}(${args}) => ${apiField}.${apiMethod}(${call})${access};`;
          }
        }
        const helperOption =
          option !== undefined &&
          [
            'KeyframeRequest',
            'TimelineRequest',
            'ColorRequest',
            'CommandHelperRequest',
            'OriginHelperRequest',
            'EasingHelperRequest',
          ].includes(option.source);
        const overload =
          option && option.properties.length > 0 && !helperOption ? orderedProperties(option) : [];
        const overloadResult =
          result === 'void' && isSprite
            ? 'Sprite'
            : result === 'void' && isLayer
              ? 'Layer'
              : result;
        const overloads: string[] = [];
        if (overload.length) {
          const requiredCount = overload.filter(property => property.required).length;
          const start = requiredCount === 0 ? 0 : requiredCount;
          for (let arity = start; arity <= overload.length; arity++) {
            const subset = overload.slice(0, arity);
            const parameters = subset
              .map(property => {
                const type = csharpType(
                  {
                    name: property.name,
                    property: property.schema,
                    required: property.required,
                  },
                  contract,
                  true
                );
                return `${type} ${pascal(property.name)}`;
              })
              .join(', ');
            const initializer = subset
              .map(property => `${pascal(property.name)} = ${pascal(property.name)}`)
              .join(', ');
            const doc = xmlMethodDoc(
              tag,
              op,
              option,
              subset.map(property => ({
                name: pascal(property.name),
                description: parameterDescription(property),
              })),
              result !== 'void'
            );
            overloads.push(
              `${doc}    public ${overloadResult} ${method}(${parameters}) =>\n        this.${method}(new ${option.name} { ${initializer} });`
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
        return [...overloads, `${doc}${text}`].join('\n\n');
      })
      .join('\n\n');
    const member = isLayer
      ? `    private readonly LayerAPI api;\n    private readonly SpriteAPI sprites;\n    private readonly AnimationAPI animations;\n    private readonly SampleAPI samples;\n    private readonly int handle;\n\n    public Layer(LayerAPI api, SpriteAPI sprites, AnimationAPI animations, SampleAPI samples, int handle)\n    {\n        this.api = api;\n        this.sprites = sprites;\n        this.animations = animations;\n        this.samples = samples;\n        this.handle = handle;\n    }`
      : tag === 'Animation'
        ? `    private readonly AnimationAPI animationApi;\n\n    public Animation(AnimationAPI animationApi, SpriteAPI sprites, int layer, int sprite) : base(sprites, layer, sprite)\n    {\n        this.animationApi = animationApi;\n    }`
        : tag === 'Sample'
          ? `    private readonly SampleAPI api;\n    private readonly int layer;\n    private readonly int sample;\n\n    public Sample(SampleAPI api, int layer = 0, int sample = 0)\n    {\n        this.api = api;\n        this.layer = layer;\n        this.sample = sample;\n    }`
          : bound
            ? `    private readonly ${tag}API api;\n    protected readonly int layer;\n    protected readonly int sprite;\n\n    public ${tag}(${tag}API api, int layer, int sprite)\n    {\n        this.api = api;\n        this.layer = layer;\n        this.sprite = sprite;\n    }`
            : `    private readonly ${tag}API api;\n\n    public ${tag}(${tag}API api)\n    {\n        this.api = api;\n    }`;
    const modifiers = tag === 'Sprite' || tag === 'Animation' ? '' : ' sealed';
    const inheritance = tag === 'Animation' ? ' : Sprite' : '';
    const text = `#nullable disable\nusing tochiRes.osbTK.Api;\nusing tochiRes.osbTK.Client;\nusing tochiRes.osbTK.Model;\nusing Model = tochiRes.osbTK.Model;\n\nnamespace tochiRes.osbTK.Client.${pascal(section)};\n\n${xml(`The clean \`${tag}\` client.`, '')}public${modifiers} class ${tag}${inheritance}\n{\n${member}\n\n    ${tag === 'Animation' ? 'new ' : ''}public static bool InstanceOf(object value) => value is ${tag};\n\n${methods}${tag === 'Sprite' ? `\n\n${csharpSpriteExtras()}` : ''}\n}\n`;
    writeFileSync(join(outDir, `${tag}.cs`), text, 'utf8');
  }
}

function csharpResult(tag: string, name: string, op: Operation): string {
  const info = cleanResultInfo(tag, op);
  switch (info.kind) {
    case 'sprite':
      return 'Sprite';
    case 'animation':
      return 'Animation';
    case 'sample':
      return 'Sample';
    case 'layerObject':
      return 'Layer';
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
    case 'layer':
      return 'int';
    default:
      return info.array ? `List<Model.${info.raw}>` : info.raw ? `Model.${info.raw}` : 'void';
  }
}

export function emitCSharpClient(): void {
  emitCSharp(readContract());
}
