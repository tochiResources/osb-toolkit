import { mkdirSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { targets } from '../shared';
import {
  clientName,
  osbClientResultInfo,
  clear,
  operationSummary,
  optionFor,
  optionsDescription,
  orderedProperties,
  parameterDescription,
  readContract,
  refName,
  requestModelGenerated,
  sectionOf,
  snake,
} from './shared';
import type { Contract, Operation, OptionModel } from './shared';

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

function pythonOptionType(
  option: OptionModel,
  property: { name: string; schema: any; required: boolean }
): string {
  if (
    (option.source === 'CommandRequest' || option.source === 'GroupCommandRequest') &&
    property.name === 'easing'
  ) {
    return 'Union[Easing, CubicBezierEasing, List[float]]';
  }
  if (
    (option.source === 'CommandRequest' || option.source === 'GroupCommandRequest') &&
    property.name === 'cubicBezier'
  ) {
    return 'Optional[Union[CubicBezierEasing, List[float]]]';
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
  const refs = new Set<string>();
  for (const option of contract.options.values()) {
    for (const property of option.properties) {
      for (const ref of property.refs) refs.add(ref);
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
          const type = pythonOptionType(option, {
            name: property.name,
            schema: property.schema,
            required: property.required,
          });
          const doc = pythonDoc(property.description ?? `The \`${property.name}\` value.`, '    ');
          const identifier = pythonIdentifier(property.name);
          const declaration = `    ${identifier}: ${type}${property.required ? '' : ' = None'}`;
          return `${doc}\n${declaration}`;
        })
        .join('\n');
      const title = `    """${option.description ?? `A \`${option.name}\` request.`}"""\n`;
      return `@dataclass\nclass ${option.name}:\n${title}${properties}`;
    })
    .join('\n\n');
  const renames = [...fieldNames.entries()]
    .sort(([a], [b]) => a.localeCompare(b))
    .map(([identifier, name]) => `    ${JSON.stringify(identifier)}: ${JSON.stringify(name)},`)
    .join('\n');
  const mapping = renames ? `_FIELD_NAMES: Dict[str, str] = {\n${renames}\n}\n\n` : '';
  const keyExpression = fieldNames.size ? '_FIELD_NAMES.get(key, key)' : 'key';
  const normalizeHelpers = `
def normalize_command_easing(easing: Any, cubic_bezier: Any = None) -> tuple[Any, Any]:
    \"\"\"Normalize a named, cubic-bezier model, or control-point array command easing.\"\"\"
    def as_cubic(value: Any) -> CubicBezierEasing:
        \"\"\"Coerce a cubic-bezier model, mapping, or point sequence.\"\"\"
        if isinstance(value, CubicBezierEasing):
            return value
        if isinstance(value, dict):
            return CubicBezierEasing.from_dict(value)
        if isinstance(value, (list, tuple)):
            if len(value) != 4:
                raise ValueError("Cubic-bezier easing needs four control points [x1, y1, x2, y2]")
            return CubicBezierEasing(x1=value[0], y1=value[1], x2=value[2], y2=value[3])
        raise TypeError("Unsupported cubic-bezier easing value")

    if isinstance(easing, (CubicBezierEasing, list, tuple)) or (
        isinstance(easing, dict) and "x1" in easing
    ):
        return Easing.NONE, as_cubic(easing)
    if cubic_bezier is not None and not isinstance(cubic_bezier, CubicBezierEasing):
        cubic_bezier = as_cubic(cubic_bezier)
    if easing is None:
        easing = Easing.NONE
    return easing, cubic_bezier
`;
  const text = `from __future__ import annotations\n\nfrom dataclasses import asdict, dataclass\nfrom typing import Any, Dict, List, Optional, Union\n${[
    ...refs,
  ]
    .sort()
    .map(type => `\nfrom ..models.${snake(type)} import ${type}`)
    .join(
      ''
    )}\n\n${classes}\n\n\n${mapping}def to_kwargs(options: object) -> Dict[str, Any]:\n    """Convert an osb_client options dataclass to request model keyword arguments."""\n    return {${keyExpression}: value for key, value in asdict(options).items() if value is not None}\n${normalizeHelpers}`;
  writeFileSync(join(dir, 'options.py'), text, 'utf8');
}

function pythonResult(tag: string, name: string, op: Operation): string {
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
    default:
      return info.array ? `List[${info.raw}]` : (info.raw ?? 'None');
  }
}

function pythonRequest(tag: string, source: string, options: boolean, contract: Contract): string {
  if (!requestModelGenerated(contract, source)) {
    return '{}';
  }
  if (tag === 'Layer' || tag === 'Group') {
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
        if isinstance(args[0], (Easing, CubicBezierEasing, list, tuple)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="${kind}", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))`;
  const vector = (name: string, kind: string) => `    def ${name}(self, *args: object) -> None:
        """Adds a \`${kind}\` command to the sprite."""
        if isinstance(args[0], (Easing, CubicBezierEasing, list, tuple)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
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
                easing=Easing.NONE,
                startTime=start_time,
                endTime=start_time if end_time is None else end_time,
                start=1,
                end=1,
                parameter=ParameterType.${parameter},
            )
        )`;
  return [
    scalar('move_x', 'moveX'),
    scalar('move_y', 'moveY'),
    scalar('scale', 'scale'),
    scalar('rotate', 'rotate'),
    scalar('fade', 'fade'),
    vector('move', 'move'),
    vector('scale_vec', 'scaleVec'),
    vector('anchor', 'anchor'),
    vector('color', 'color'),
    vector('color_hsb', 'colorHsb'),
    parameter('additive', 'ADDITIVE'),
    parameter('flip_h', 'FLIPHORIZONTAL'),
    parameter('flip_v', 'FLIPVERTICAL'),
    `    def parameter(self, easing: Any, start_time: float, end_time: float, parameter: ParameterType) -> None:
        """Adds a \`parameter\` command to the sprite."""
        self.command(CommandOptions(kind="parameter", easing=easing, startTime=start_time, endTime=end_time, start=1, end=1, parameter=parameter))`,
  ].join('\n\n');
}

/** The typed command helpers on the osb_client `Group` client. */
function pythonGroupExtras(): string {
  return pythonSpriteExtras()
    .replaceAll('CommandOptions', 'GroupCommandOptions')
    .replaceAll('to the sprite', 'to the group');
}

const pythonGeneratorGetterNames = new Set([
  'getSprite',
  'getLine',
  'getTriangle',
  'getMesh',
  'getScene',
  'getCamera',
]);

function pythonGeneratorGetterMethod(
  tag: string,
  op: Operation,
  option: OptionModel | undefined
): string | undefined {
  if (tag !== 'Generator' || !option) return undefined;
  if (op.name !== 'getLayer' && !pythonGeneratorGetterNames.has(op.name)) return undefined;
  const method = snake(op.name);
  const result = pythonResult(tag, op.name, op);
  const doc = (params: { name: string; description: string }[]) =>
    pythonMethodDoc(tag, op, option, params);
  if (op.name === 'getLayer') {
    const signatures = [
      `${doc([{ name: 'name', description: 'The layer name.' }])}        ...`,
      `${doc([
        { name: 'name', description: 'The layer name.' },
        { name: 'osbLayer', description: 'The osu! layer assignment applied on first creation.' },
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
          `    @overload\n    def ${method}(self, ${params[index]}) -> ${result}:\n${body}`
      )
      .join('\n\n');
    return `${overloads}

    def ${method}(self, *args: object, **kwargs: object) -> ${result}:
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
        return self._api.${method}(LayerHandleRequest(**to_kwargs(options))).layer`;
  }
  const params = ['index: int', 'name: str', `options: ${option.name}`];
  const docs = [
    [{ name: 'index', description: 'The object index to look up.' }],
    [{ name: 'name', description: 'The object name to look up.' }],
    [{ name: 'options', description: optionsDescription(option) }],
  ];
  const overloads = params
    .map(
      (param, index) =>
        `    @overload\n    def ${method}(self, ${param}) -> ${result}:\n${doc(docs[index]!)}        ...`
    )
    .join('\n\n');
  return `${overloads}

    def ${method}(self, *args: object, **kwargs: object) -> ${result}:
${doc([{ name: 'options', description: optionsDescription(option) }])}        if args and isinstance(args[0], ${option.name}):
            options = args[0]
        else:
            values = dict(kwargs)
            if args:
                first = args[0]
                if isinstance(first, bool):
                    raise TypeError("An index or name is required")
                if isinstance(first, int):
                    values.setdefault("index", first)
                elif first is not None:
                    values.setdefault("name", first)
            options = ${option.name}(**values)
        return self._api.${method}(GeneratorObjectRequest(**to_kwargs(options)))`;
}

function emitPython(contract: Contract): void {
  const dir = join(targets.python, 'client');
  clear(dir);
  emitPythonOptions(dir, contract);
  const sections: Record<string, string[]> = { runtime: [], core: [], libraries: [] };
  for (const [tag, operations] of [...contract.operations].sort()) {
    const className = clientName(tag);
    const isLayer = tag === 'Layer' || tag === 'Group';
    const isSprite = tag === 'Sprite';
    const isAnimation = tag === 'Animation';
    const isSample = tag === 'Sample';
    const bound = isLayer || isSprite || isAnimation || isSample;
    const section = sectionOf(tag);
    const outDir = join(dir, section);
    mkdirSync(outDir, { recursive: true });
    const models = new Set<string>();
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
      const option = optionFor(contract, op);
      if (option) {
        if (option.properties.length > 0) optionNames.add(option.name);
        if (option.properties.length > 0) {
          hasOverload = true;
        }
        for (const property of option.properties) {
          for (const ref of property.refs) models.add(ref);
        }
      }
    }
    const hasCommand = operations.some(op => op.name === 'command');
    const imports = [
      'from __future__ import annotations',
      '',
      `from ...api.${snake(tag)}_api import ${tag}API`,
      ...[...models].sort().map(type => `from ...models.${snake(type)} import ${type}`),
      ...(isLayer
        ? [
            'from ...api.animation_api import AnimationAPI',
            'from ...api.sample_api import SampleAPI',
            'from ...api.sprite_api import SpriteAPI',
            'from .animation import Animation',
            'from .sample import Sample',
            'from .sprite import Sprite',
            ...(tag === 'Layer'
              ? ['from ...api.group_api import GroupAPI', 'from .group import Group']
              : []),
          ]
        : isAnimation
          ? ['from ...api.sprite_api import SpriteAPI', 'from .sprite import Sprite']
          : []),
      ...(optionNames.size || hasCommand
        ? [
            `from ..options import ${(hasCommand ? [...optionNames, 'normalize_command_easing'] : [...optionNames]).filter(Boolean).sort().join(', ')}, to_kwargs`,
          ]
        : []),
      'from typing import Any, Dict, List, Optional',
      ...(hasOverload ? ['from typing import overload'] : []),
    ];
    const methods = operations
      .map(op => {
        const option = optionFor(contract, op);
        const getter = pythonGeneratorGetterMethod(tag, op, option);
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
        const result = pythonResult(tag, op.name, op);
        const name = snake(op.name);
        const apiField = isAnimation ? 'self._animation_api' : 'self._api';
        let body: string;
        if (isLayer && op.name === 'createSprite') {
          body = `        handle = self._api.${name}(${call})\n        return Sprite(self._sprites, handle.layer, handle.sprite)`;
        } else if (isLayer && op.name === 'createAnimation') {
          body = `        handle = self._api.${name}(${call})\n        return Animation(self._animations, self._sprites, handle.layer, handle.sprite)`;
        } else if (isLayer && op.name === 'createSample') {
          body = `        handle = self._api.${name}(${call})\n        return Sample(self._samples, handle.layer, handle.sample)`;
        } else if (isLayer && op.name === 'createGroup') {
          const groupApi = tag === 'Layer' ? 'GroupAPI(self._api.api_client)' : 'self._api';
          body = `        handle = self._api.${name}(${call})\n        return Group(${groupApi}, self._sprites, handle.layer, self._animations, self._samples)`;
        } else if (isSample && op.name === 'create') {
          body = `        handle = self._api.${name}(${call})\n        return Sample(self._api, handle.layer, handle.sample)`;
        } else {
          const info = osbClientResultInfo(tag, op);
          const commandPrelude =
            op.name === 'command' && option
              ? `        options.easing, options.cubicBezier = normalize_command_easing(options.easing, options.cubicBezier)\n`
              : '';
          if (info.kind === 'void') {
            body = `${commandPrelude}        ${apiField}.${name}(${call})`;
          } else if (info.property) {
            body = `${commandPrelude}        return ${apiField}.${name}(${call}).${snake(info.property)}`;
          } else {
            body = `${commandPrelude}        return ${apiField}.${name}(${call})`;
          }
        }
        const overload = option && option.properties.length > 0 ? orderedProperties(option) : [];
        const docParams =
          isLayer && op.body === 'HandleRequest'
            ? [{ name: 'sprite', description: 'The sprite handle.' }]
            : [];
        if (overload.length === 0) {
          return `    def ${name}(self${args}) -> ${result}:\n${pythonMethodDoc(tag, op, option, docParams)}${body}`;
        }
        const requiredCount = overload.filter(property => property.required).length;
        const start = requiredCount === 0 ? 0 : requiredCount;
        const signatures: string[] = [];
        for (let arity = start; arity <= overload.length; arity++) {
          const subset = overload.slice(0, arity);
          const parameters = subset
            .map(property => {
              const type = pythonOptionType(option, {
                name: property.name,
                schema: property.schema,
                required: property.required,
              });
              return `${pythonIdentifier(property.name)}: ${type}`;
            })
            .join(', ');
          signatures.push(
            `    @overload\n    def ${name}(self${parameters ? `, ${parameters}` : ''}) -> ${result}:\n${pythonMethodDoc(
              tag,
              op,
              option,
              subset.map(property => ({
                name: pythonIdentifier(property.name),
                description: parameterDescription(property),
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
        return `${signatures.join('\n\n')}\n\n    def ${name}(self, *args: object, **kwargs: object) -> ${result}:\n${pythonMethodDoc(tag, op, option, docParams)}        options = args[0] if args and isinstance(args[0], ${option.name}) else ${option.name}(*args, **kwargs)\n${body}`;
      })
      .join('\n\n');
    const constructor = isLayer
      ? `    def __init__(self, api: ${tag}API, sprites: SpriteAPI, handle: int, animations: Optional[AnimationAPI] = None, samples: Optional[SampleAPI] = None) -> None:\n        """Binds this client to a ${tag === 'Group' ? 'group' : 'layer'} handle."""\n        self._api = api\n        self._sprites = sprites\n        self._handle = handle\n        self._animations = animations if animations is not None else AnimationAPI(api.api_client)\n        self._samples = samples if samples is not None else SampleAPI(api.api_client)`
      : isAnimation
        ? `    def __init__(self, api: AnimationAPI, sprites: SpriteAPI, layer: int, sprite: int) -> None:\n        """Binds this client to an animation handle."""\n        super().__init__(sprites, layer, sprite)\n        self._animation_api = api`
        : isSample
          ? `    def __init__(self, api: SampleAPI, layer: int = 0, sample: int = 0) -> None:\n        """Binds this client to a sample handle."""\n        self._api = api\n        self._layer = layer\n        self._sample = sample`
          : bound
            ? `    def __init__(self, api: ${tag}API, layer: int, sprite: int) -> None:\n        """Binds this client to a layer/sprite handle pair."""\n        self._api = api\n        self._layer = layer\n        self._sprite = sprite`
            : `    def __init__(self, api: ${tag}API) -> None:\n        """Binds this client to its generated API client."""\n        self._api = api`;
    const inheritance = isAnimation ? '(Sprite)' : '';
    const text = `${imports.join('\n')}\n\n\nclass ${className}${inheritance}:\n    """The osb_client \`${className}\` client."""\n\n${constructor}\n\n    @staticmethod\n    def instance_of(value: object) -> bool:\n        """Whether \`value\` is a \`${className}\` client."""\n        return isinstance(value, ${className})\n\n${methods}${tag === 'Sprite' ? `\n\n${pythonSpriteExtras()}` : tag === 'Group' ? `\n\n${pythonGroupExtras()}` : ''}\n`;
    writeFileSync(join(outDir, `${snake(className)}.py`), text, 'utf8');
    sections[section].push(className);
  }
  for (const [section, tags] of Object.entries(sections)) {
    writeFileSync(
      join(dir, section, '__init__.py'),
      `${tags.map(tag => `from .${snake(tag)} import ${tag}`).join('\n')}\n\n__all__ = [${tags.map(tag => `"${tag}"`).join(', ')}]\n`,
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
