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
          const description = property.description || `The \`${property.name}\` value.`;
          return `${xml(description)}    public ${type} ${pascal(property.name)} { get; set; }`;
        })
        .join('\n\n');
      const description = option.description || `Options for the ${option.name}.`;
      return `${xml(description, '')}public sealed class ${option.name}\n{\n${properties}\n}`;
    })
    .join('\n\n');
  const text = `#nullable disable\nusing System.Collections.Generic;\nusing tochiRes.osbTK.Model;\n\nnamespace tochiRes.osbTK.Client;\n\n${classes}\n`;
  writeFileSync(join(dir, 'Options.cs'), text, 'utf8');
}

function csharpRequest(tag: string, source: string, contract: Contract): string {
  if (!requestModelGenerated(contract, source)) return 'new { }';
  const spriteBound = tag === 'Sprite' || tag === 'Animation';
  const properties = allRequestProperties(source, contract).map(property => {
    if (isBindingProperty(property.name, property.property)) {
      if (property.name === 'layerHandle')
        return tag === 'Layer' || tag === 'Group' ? 'this.handle' : 'null';
      if (property.name === 'sprite') return spriteBound ? 'this.sprite' : 'sprite';
      if (property.name === 'sample') return tag === 'Sample' ? 'this.sample' : 'sample';
      return spriteBound || tag === 'Sample' ? 'this.layer' : 'this.handle';
    }
    return `options.${pascal(property.name)}`;
  });
  return `new Model.${source}(${properties.join(', ')})`;
}

/** The typed command helpers on the OsbClient `Sprite` client (the three shapes). */
function csharpSpriteExtras(): string {
  const doc = (summary: string) => `    /// <summary>\n    /// ${summary}\n    /// </summary>\n`;
  const scalar = (name: string, kind: string) => {
    const d = doc(`Adds a \`${kind}\` command with scalar start/end values.`);
    return `${d}    public Sprite ${name}(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("${kind}", startTime, endTime, easing, start, end);
        return this;
    }

${d}    public Sprite ${name}(double startTime, double endTime, double start, double end) =>
        ${name}(Easing.None, startTime, endTime, start, end);

${d}    public Sprite ${name}(double time, double value) =>
        ${name}(Easing.None, time, time, value, value);

${d}    public Sprite ${name}(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end) =>
        Command(new CommandOptions { Kind = "${kind}", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

${d}    public Sprite ${name}(double[] easing, double startTime, double endTime, double start, double end) =>
        ${name}(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);`;
  };
  const vector = (name: string, kind: string) => {
    const d = doc(`Adds a \`${kind}\` command with vector start/end values.`);
    return `${d}    public Sprite ${name}(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("${kind}", startTime, endTime, easing, start, end);
        return this;
    }

${d}    public Sprite ${name}(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ${name}(Easing.None, startTime, endTime, start, end);

${d}    public Sprite ${name}(double time, Vector2 value) =>
        ${name}(Easing.None, time, time, value, value);

${d}    public Sprite ${name}(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Command(new CommandOptions { Kind = "${kind}", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

${d}    public Sprite ${name}(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        ${name}(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);`;
  };
  const color = (name: string, kind: string) => {
    const d = doc(`Adds a \`${kind}\` command with color start/end values.`);
    return `${d}    public Sprite ${name}(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command("${kind}", startTime, endTime, easing, start, end);
        return this;
    }

${d}    public Sprite ${name}(double startTime, double endTime, Color4 start, Color4 end) =>
        ${name}(Easing.None, startTime, endTime, start, end);

${d}    public Sprite ${name}(double time, Color4 value) =>
        ${name}(Easing.None, time, time, value, value);

${d}    public Sprite ${name}(Model.CubicBezierEasing easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Command(new CommandOptions { Kind = "${kind}", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

${d}    public Sprite ${name}(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        ${name}(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);`;
  };
  const parameter = (name: string, parameter: string) => {
    const d = doc(`Adds a \`${parameter}\` parameter command.`);
    return `${d}    public Sprite ${name}(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.${parameter});
        return this;
    }

${d}    public Sprite ${name}(double time) =>
        ${name}(time, time);`;
  };
  const getter = (signature: string, summary: string, body: string) =>
    `${doc(summary)}    public ${signature} => ${body};`;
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
    `${doc('Adds a parameter command with an explicit parameter kind.')}    public Sprite Parameter(Easing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command("parameter", startTime, endTime, easing, 1, 1, parameter);
        return this;
    }`,
    `${doc('Adds a parameter command with a cubic-bezier easing.')}    public Sprite Parameter(Model.CubicBezierEasing easing, double startTime, double endTime, ParameterType parameter) =>
        Command(new CommandOptions { Kind = "parameter", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = 1, End = 1, Parameter = parameter, CubicBezier = easing });

    /// <summary>
    /// Creates a cubic-bezier easing from [x1, y1, x2, y2].
    /// </summary>
    private static Model.CubicBezierEasing CubicBezierEasingFromPoints(double[] points)
    {
        if (points.Length != 4) throw new ArgumentException("Cubic-bezier easing needs four control points", nameof(points));
        return new Model.CubicBezierEasing { X1 = points[0], Y1 = points[1], X2 = points[2], Y2 = points[3] };
    }`,
    getter(
      'Model.Vector2 PositionAt(double time)',
      'The sprite position at `time`.',
      'StateAt(time).Position'
    ),
    getter(
      'Model.Vector2 ScaleAt(double time)',
      'The sprite scale at `time`.',
      'StateAt(time).Scale'
    ),
    getter(
      'double RotationAt(double time)',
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
      'Sprite SetAnchor(Model.Vector2 anchor)',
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
  return csharpSpriteExtras()
    .replaceAll('Sprite', 'Group')
    .replaceAll('sprite', 'group')
    .replaceAll('CommandOptions', 'GroupCommandOptions');
}

const csharpGeneratorGetterNames = new Set([
  'getSprite',
  'getLine',
  'getTriangle',
  'getMesh',
  'getScene',
  'getCamera',
]);

function csharpGeneratorGetterMethod(
  tag: string,
  op: Operation,
  option: OptionModel | undefined
): string | undefined {
  if (tag !== 'Generator' || !option) return undefined;
  if (op.name !== 'getLayer' && !csharpGeneratorGetterNames.has(op.name)) return undefined;
  const method = pascal(op.name);
  const result = csharpResult(tag, op.name, op);
  const docs = (params: { name: string; description: string }[]) =>
    xmlMethodDoc(tag, op, option, params, result !== 'void');
  const nameParam = { name: 'Name', description: 'The layer name.' };
  const indexParam = { name: 'Index', description: 'The index to look up.' };
  const layerParam = {
    name: 'OsbLayer',
    description:
      'The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.',
  };
  if (op.name === 'getLayer') {
    return [
      `${docs([nameParam])}    public ${result} ${method}(string Name) =>
        this.${method}(new LayerHandleOptions { Name = Name });`,
      `${docs([nameParam, layerParam])}    public ${result} ${method}(string Name, Model.OsbLayer? OsbLayer) =>
        this.${method}(new LayerHandleOptions { Name = Name, OsbLayer = OsbLayer });`,
      `${docs([indexParam])}    public ${result} ${method}(int Index) =>
        this.${method}(new LayerHandleOptions { Index = Index });`,
      `${docs([indexParam, layerParam])}    public ${result} ${method}(int Index, Model.OsbLayer? OsbLayer) =>
        this.${method}(new LayerHandleOptions { Index = Index, OsbLayer = OsbLayer });`,
      `${docs([{ name: 'options', description: optionsDescription(option) }])}    public ${result} ${method}(LayerHandleOptions options) => api.${method}(new Model.LayerHandleRequest { Index = options.Index, Name = options.Name, OsbLayer = options.OsbLayer }).Layer;`,
    ].join('\n\n');
  }
  return [
    `${docs([{ name: 'Index', description: 'The object index to look up.' }])}    public ${result} ${method}(int Index) =>
        this.${method}(new GeneratorObjectOptions { Index = Index });`,
    `${docs([{ name: 'Name', description: 'The object name to look up.' }])}    public ${result} ${method}(string Name) =>
        this.${method}(new GeneratorObjectOptions { Name = Name });`,
    `${docs([{ name: 'options', description: optionsDescription(option) }])}    public ${result} ${method}(GeneratorObjectOptions options) => api.${method}(new Model.GeneratorObjectRequest { Index = options.Index, Name = options.Name });`,
  ].join('\n\n');
}

function emitCSharp(contract: Contract): void {
  const dir = join(targets.csharp, '..', 'Client');
  clear(dir);
  emitCSharpOptions(dir, contract);
  for (const [tag, operations] of [...contract.operations].sort()) {
    const className = clientName(tag);
    const isLayer = tag === 'Layer' || tag === 'Group';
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
        const getter = csharpGeneratorGetterMethod(tag, op, option);
        if (getter) return getter;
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
        } else if (isLayer && op.name === 'createGroup') {
          const groupApi =
            tag === 'Layer'
              ? 'new GroupAPI(this.api.Client, this.api.AsynchronousClient, this.api.Configuration)'
              : 'this.api';
          text = `    public ${result} ${method}(${args})\n    {\n        var handle = ${apiField}.${apiMethod}(${call});\n        return new Group(${groupApi}, this.sprites, this.animations, this.samples, handle.Layer);\n    }`;
        } else {
          const info = osbClientResultInfo(tag, op);
          const hide = tag === 'Animation' && op.name === 'info' ? 'new ' : '';
          if (info.kind === 'void' && isSprite) {
            text = `    public Sprite ${method}(${args})\n    {\n        ${apiField}.${apiMethod}(${call});\n        return this;\n    }`;
          } else if (info.kind === 'void' && isLayer) {
            text = `    public ${tag} ${method}(${args})\n    {\n        ${apiField}.${apiMethod}(${call});\n        return this;\n    }`;
          } else if (info.kind === 'void') {
            text = `    public void ${method}(${args})\n    {\n        ${apiField}.${apiMethod}(${call});\n    }`;
          } else {
            const access = info.property
              ? `.${info.property === 'version' ? 'VarVersion' : pascal(info.property)}`
              : '';
            text = `    public ${hide}${result} ${method}(${args}) => ${apiField}.${apiMethod}(${call})${access};`;
          }
        }
        const overload = option && option.properties.length > 0 ? orderedProperties(option) : [];
        const overloadResult =
          result === 'void' && isSprite ? 'Sprite' : result === 'void' && isLayer ? tag : result;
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
    const ctorDoc = `    /// <summary>\n    /// Creates a new \`${className}\` client.\n    /// </summary>\n`;
    const instanceDoc = `    /// <summary>\n    /// Returns whether \`value\` is a \`${className}\` instance.\n    /// </summary>\n`;
    const member = isLayer
      ? `    private readonly ${tag}API api;\n    private readonly SpriteAPI sprites;\n    private readonly AnimationAPI animations;\n    private readonly SampleAPI samples;\n    private readonly int handle;\n\n${ctorDoc}    public ${tag}(${tag}API api, SpriteAPI sprites, AnimationAPI animations, SampleAPI samples, int handle)\n    {\n        this.api = api;\n        this.sprites = sprites;\n        this.animations = animations;\n        this.samples = samples;\n        this.handle = handle;\n    }`
      : tag === 'Animation'
        ? `    private readonly AnimationAPI animationApi;\n\n${ctorDoc}    public Animation(AnimationAPI animationApi, SpriteAPI sprites, int layer, int sprite) : base(sprites, layer, sprite)\n    {\n        this.animationApi = animationApi;\n    }`
        : tag === 'Sample'
          ? `    private readonly SampleAPI api;\n    private readonly int layer;\n    private readonly int sample;\n\n${ctorDoc}    public Sample(SampleAPI api, int layer = 0, int sample = 0)\n    {\n        this.api = api;\n        this.layer = layer;\n        this.sample = sample;\n    }`
          : bound
            ? `    private readonly ${tag}API api;\n    /// <summary>\n    /// The bound layer handle.\n    /// </summary>\n    protected readonly int layer;\n    /// <summary>\n    /// The bound sprite handle.\n    /// </summary>\n    protected readonly int sprite;\n\n${ctorDoc}    public ${tag}(${tag}API api, int layer, int sprite)\n    {\n        this.api = api;\n        this.layer = layer;\n        this.sprite = sprite;\n    }`
            : `    private readonly ${tag}API api;\n\n${ctorDoc}    public ${className}(${tag}API api)\n    {\n        this.api = api;\n    }`;
    const modifiers = tag === 'Sprite' || tag === 'Animation' ? '' : ' sealed';
    const inheritance = tag === 'Animation' ? ' : Sprite' : '';
    const text = `#nullable disable\nusing tochiRes.osbTK.Api;\nusing tochiRes.osbTK.Client;\nusing tochiRes.osbTK.Model;\nusing Model = tochiRes.osbTK.Model;\n\nnamespace tochiRes.osbTK.Client.${pascal(section)};\n\n${xml(`The OsbClient \`${className}\` client.`, '')}public${modifiers} class ${className}${inheritance}\n{\n${member}\n\n${instanceDoc}    ${tag === 'Animation' ? 'new ' : ''}public static bool InstanceOf(object value) => value is ${className};\n\n${methods}${tag === 'Sprite' ? `\n\n${csharpSpriteExtras()}` : tag === 'Group' ? `\n\n${csharpGroupExtras()}` : ''}\n}\n`;
    writeFileSync(join(outDir, `${className}.cs`), text, 'utf8');
  }
}

function csharpResult(tag: string, name: string, op: Operation): string {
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
    case 'layer':
      return 'int';
    default:
      return info.array ? `List<Model.${info.raw}>` : info.raw ? `Model.${info.raw}` : 'void';
  }
}

export function emitCSharpClient(): void {
  emitCSharp(readContract());
}
