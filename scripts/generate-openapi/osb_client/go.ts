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
  pascal,
  readContract,
  refName,
  requestModelGenerated,
  sectionOf,
  snake,
} from './shared';
import type { Contract, Operation, ResultKind } from './shared';

function goType(property: { name: string; property: any; required: boolean }): {
  type: string;
  pointer: boolean;
  container: boolean;
} {
  const inner =
    property.property.oneOf?.find((part: any) => part.type !== 'null') ?? property.property;
  const types = Array.isArray(inner.type)
    ? inner.type.filter((type: string) => type !== 'null')
    : [inner.type];
  let base: string;
  let container = false;
  if (inner.$ref) {
    base = `osbtk.${refName(inner)!}`;
  } else if (types.includes('array')) {
    base = `[]${goType({ name: property.name, property: inner.items ?? {}, required: true }).type}`;
    container = true;
  } else {
    switch (types[0]) {
      case 'integer':
        base = inner.format === 'int64' ? 'int64' : 'int32';
        break;
      case 'number':
        base = 'float64';
        break;
      case 'boolean':
        base = 'bool';
        break;
      case 'string':
        base = 'string';
        break;
      case 'object':
        base = 'map[string]interface{}';
        container = true;
        break;
      default:
        base = 'interface{}';
        container = true;
    }
  }
  if (property.required || container) return { type: base, pointer: false, container };
  return { type: `*${base}`, pointer: true, container: false };
}

function goDoc(text: string | undefined, indent = ''): string {
  if (!text) return '';
  return `${text
    .split('\n')
    .map(line => `${indent}// ${line}`.trimEnd())
    .join('\n')}\n`;
}

/** A method comment with the summary, parameter docs and an optional return. */
function goMethodDoc(
  tag: string,
  op: Operation,
  option: OptionModel | undefined,
  params: { name: string; description: string }[]
): string {
  const oneLine = (text: string) => text.replace(/\s+/g, ' ').trim();
  const lines = [`// ${pascal(op.name)}: ${oneLine(operationSummary(tag, op, option))}`];
  if (params.length > 0) lines.push('//');
  for (const param of params) {
    lines.push(`// ${param.name}: ${oneLine(param.description)}`);
  }
  if (op.responseDescription) {
    lines.push('//', `// returns: ${oneLine(op.responseDescription)}`);
  }
  return `${lines.join('\n')}\n`;
}

function emitGoOptions(dir: string, contract: Contract): void {
  const structs = [...contract.options.values()]
    .filter(option => option.properties.length > 0)
    .map(option => {
      const fields = option.properties
        .map(property => {
          const type = goType({
            name: property.name,
            property: property.schema,
            required: property.required,
          });
          return `${goDoc(
            property.description ?? `The \`${property.name}\` value.`,
            '\t'
          )}\t${pascal(property.name)} ${type.type}`;
        })
        .join('\n');
      return `${goDoc(option.description ?? `A \`${option.name}\` request.`)}type ${option.name} struct {\n${fields}\n}`;
    })
    .join('\n\n');
  const text = `package options\n\nimport (\n\tosbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"\n)\n\n${structs}\n`;
  const outDir = join(dir, 'options');
  mkdirSync(outDir, { recursive: true });
  writeFileSync(join(outDir, 'options.go'), text, 'utf8');
}

function goBinding(tag: string, name: string): string {
  const spriteBound = tag === 'Sprite' || tag === 'Animation';
  if (name === 'layerHandle') return tag === 'Layer' || tag === 'Group' ? 'c.handle' : 'nil';
  if (tag === 'Sample') {
    if (name === 'layer') return 'c.layer';
    if (name === 'sample') return 'c.sample';
    return 'c.layer';
  }
  if (name === 'sprite') return spriteBound ? 'c.sprite' : 'sprite';
  return spriteBound ? 'c.layer' : 'c.handle';
}

function goRequest(tag: string, source: string, contract: Contract): string[] {
  if (!requestModelGenerated(contract, source)) return ['body := map[string]interface{}{}'];
  const properties = allRequestProperties(source, contract);
  const required = properties.filter(property => property.required);
  const optional = properties.filter(property => !property.required);
  const args = required.map(property =>
    isBindingProperty(property.name, property.property)
      ? goBinding(tag, property.name)
      : `options.${pascal(property.name)}`
  );
  const lines = [`body := osbtk.New${source}(${args.join(', ')})`];
  for (const property of optional) {
    if (isBindingProperty(property.name, property.property)) {
      if (property.name === 'layerHandle' && tag !== 'Layer' && tag !== 'Group') continue;
      lines.push(`body.Set${pascal(property.name)}(${goBinding(tag, property.name)})`);
      continue;
    }
    const type = goType({
      name: property.name,
      property: property.property,
      required: property.required,
    });
    const value = type.pointer
      ? `*options.${pascal(property.name)}`
      : `options.${pascal(property.name)}`;
    lines.push(
      `if options.${pascal(property.name)} != nil {\n\t\tbody.Set${pascal(property.name)}(${value})\n\t}`
    );
  }
  return lines;
}

function goResult(tag: string, name: string, op: Operation): string {
  const info = osbClientResultInfo(tag, op);
  switch (info.kind) {
    case 'sprite':
      return '*Sprite';
    case 'animation':
      return '*Animation';
    case 'sample':
      return '*Sample';
    case 'layerObject':
      return '*Layer';
    case 'groupObject':
      return '*Group';
    case 'void':
      return '';
    case 'bool':
      return 'bool';
    case 'int':
    case 'layer':
      return 'int32';
    case 'float':
      return 'float64';
    case 'string':
      return 'string';
    case 'point':
      return '*osbtk.Vector2';
    case 'unknown':
      return 'any';
    case 'numberArray':
      return '[]float64';
    case 'model':
      return `*osbtk.${info.raw}`;
    case 'modelArray':
      return `[]osbtk.${info.raw}`;
    default:
      return info.array ? `[]osbtk.${info.raw}` : `*osbtk.${info.raw}`;
  }
}

function goZero(kind: ResultKind): string {
  switch (kind) {
    case 'bool':
      return 'false';
    case 'int':
    case 'layer':
      return '0';
    case 'float':
      return '0';
    case 'string':
      return '""';
    default:
      return 'nil';
  }
}

/** The typed easing/timeline/scene3d conveniences on top of Helpers.Call. */
function goTypedHelpers(): string {
  return `// helperValue calls one helper and returns its raw value.
func (c *Helpers) helperValue(ctx context.Context, name string, input map[string]any) (any, error) {
	body := osbtk.NewHelperRequest(name)
	body.SetInput(input)
	value, _, err := c.api.Call(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, err
	}
	return value.Value, nil
}

func (c *Helpers) helperScalar(ctx context.Context, name string, input map[string]any) (float64, error) {
	value, err := c.helperValue(ctx, name, input)
	if err != nil {
		return 0, err
	}
	number, ok := value.(float64)
	if !ok {
		return 0, fmt.Errorf("helper %s returned %T, want a number", name, value)
	}
	return number, nil
}

func (c *Helpers) helperMap(ctx context.Context, name string, input map[string]any) (map[string]any, error) {
	value, err := c.helperValue(ctx, name, input)
	if err != nil {
		return nil, err
	}
	object, ok := value.(map[string]any)
	if !ok {
		return nil, fmt.Errorf("helper %s returned %T, want an object", name, value)
	}
	return object, nil
}

func (c *Helpers) helperVector(ctx context.Context, name string, input map[string]any) ([]float64, error) {
	value, err := c.helperValue(ctx, name, input)
	if err != nil {
		return nil, err
	}
	items, ok := value.([]any)
	if !ok {
		return nil, fmt.Errorf("helper %s returned %T, want a vector", name, value)
	}
	vector := make([]float64, len(items))
	for index, item := range items {
		number, ok := item.(float64)
		if !ok {
			return nil, fmt.Errorf("helper %s vector item %d is %T", name, index, item)
		}
		vector[index] = number
	}
	return vector, nil
}

// AmplifyEasing strengthens \`easing\` at \`t\` by \`amount\`.
func (c *Helpers) AmplifyEasing(ctx context.Context, easing string, t float64, amount float64) (float64, error) {
	return c.helperScalar(ctx, "easing.amplifyEasing", map[string]any{"easing": easing, "t": t, "amount": amount})
}

// StretchEasing stretches \`easing\` over \`[from, to]\` at \`t\`.
func (c *Helpers) StretchEasing(ctx context.Context, easing string, t float64, from float64, to float64) (float64, error) {
	return c.helperScalar(ctx, "easing.stretchEasing", map[string]any{"easing": easing, "t": t, "from": from, "to": to})
}

// SampleEasing samples \`easing\` into \`count\` evenly spaced values.
func (c *Helpers) SampleEasing(ctx context.Context, easing string, count int) ([]float64, error) {
	return c.helperVector(ctx, "easing.sampleEasing", map[string]any{"easing": easing, "count": count})
}

// BezierEasing samples the cubic-bezier \`(x1, y1, x2, y2)\` into \`count\` values.
func (c *Helpers) BezierEasing(ctx context.Context, x1 float64, y1 float64, x2 float64, y2 float64, count int) ([]float64, error) {
	return c.helperVector(ctx, "easing.sampleBezier", map[string]any{"x1": x1, "y1": y1, "x2": x2, "y2": y2, "count": count})
}

// TimelineDuration returns a timeline's natural duration.
func (c *Helpers) TimelineDuration(ctx context.Context, timeline map[string]any) (float64, error) {
	return c.helperScalar(ctx, "timeline.durationOf", map[string]any{"timeline": timeline})
}

// FlushTimeline flattens a timeline (groups included) to absolute-time clips.
func (c *Helpers) FlushTimeline(ctx context.Context, timeline map[string]any) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.flushTimeline", map[string]any{"timeline": timeline})
}

// MergeTimelines appends \`other\` to \`timeline\`.
func (c *Helpers) MergeTimelines(ctx context.Context, timeline map[string]any, other map[string]any) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.mergeTimelines", map[string]any{"timeline": timeline, "other": other})
}

// ShiftTimeline shifts every clip by \`delta\` ms.
func (c *Helpers) ShiftTimeline(ctx context.Context, timeline map[string]any, delta float64) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.shiftTimeline", map[string]any{"timeline": timeline, "delta": delta})
}

// ScaleTimeline scales the timeline in time about \`anchor\`.
func (c *Helpers) ScaleTimeline(ctx context.Context, timeline map[string]any, factor float64, anchor float64) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.scaleTimeline", map[string]any{"timeline": timeline, "factor": factor, "anchor": anchor})
}

// ReverseTimeline reverses the timeline.
func (c *Helpers) ReverseTimeline(ctx context.Context, timeline map[string]any) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.reverseTimeline", map[string]any{"timeline": timeline})
}

// RepeatTimeline repeats the timeline \`count\` times (optionally ping-ponging).
func (c *Helpers) RepeatTimeline(ctx context.Context, timeline map[string]any, count int, pingPong bool) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.repeatTimeline", map[string]any{"timeline": timeline, "count": count, "pingPong": pingPong})
}

// ApplyEasingToScene re-eases every node/camera channel in a 3D scene.
func (c *Helpers) ApplyEasingToScene(ctx context.Context, scene map[string]any, easing string, samples int) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.applyEasing", map[string]any{"scene": scene, "easing": easing, "samples": samples})
}

// RetimeScene scales a whole 3D scene in time about \`anchor\`.
func (c *Helpers) RetimeScene(ctx context.Context, scene map[string]any, factor float64, anchor float64) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.retime", map[string]any{"scene": scene, "factor": factor, "anchor": anchor})
}

// LookAt returns the Euler rotation pointing local +Z at \`target\`.
func (c *Helpers) LookAt(ctx context.Context, eye []float64, target []float64, up []float64) ([]float64, error) {
	return c.helperVector(ctx, "scene3d.lookAt", map[string]any{"eye": eye, "target": target, "up": up})
}

// LookAtChannel returns a look-at rotation channel (one key per position key).
func (c *Helpers) LookAtChannel(ctx context.Context, positions map[string]any, target []float64, up []float64) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.lookAtChannel", map[string]any{"positions": positions, "target": target, "up": up})
}

// Billboard turns \`position\` towards \`camera\`.
func (c *Helpers) Billboard(ctx context.Context, position []float64, camera []float64, up []float64) ([]float64, error) {
	return c.helperVector(ctx, "scene3d.billboard", map[string]any{"position": position, "camera": camera, "up": up})
}

// BillboardChannel returns a billboard rotation channel.
func (c *Helpers) BillboardChannel(ctx context.Context, positions map[string]any, camera map[string]any, up []float64) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.billboardChannel", map[string]any{"positions": positions, "camera": camera, "up": up})
}

// Trail returns \`count\` copies of \`channel\`, each lagging by \`spacing\` ms.
func (c *Helpers) Trail(ctx context.Context, channel map[string]any, count int, spacing float64) ([]any, error) {
	value, err := c.helperValue(ctx, "scene3d.trail", map[string]any{"channel": channel, "count": count, "spacing": spacing})
	if err != nil {
		return nil, err
	}
	trails, ok := value.([]any)
	if !ok {
		return nil, fmt.Errorf("helper scene3d.trail returned %T, want a list", value)
	}
	return trails, nil
}

// Text lays \`text\` out against a bitmap glyph atlas.
func (c *Helpers) Text(ctx context.Context, text string, atlas map[string]any, options map[string]any) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.text", map[string]any{"text": text, "atlas": atlas, "options": options})
}`;
}

function emitGo(contract: Contract): void {
  const dir = join(targets.go, 'client');
  clear(dir);
  emitGoOptions(dir, contract);
  for (const [tag, operations] of [...contract.operations].sort()) {
    const className = clientName(tag);
    const isLayer = tag === 'Layer' || tag === 'Group';
    const isSprite = tag === 'Sprite';
    const isSample = tag === 'Sample';
    const isBound = isSprite || tag === 'Animation' || isSample;
    const section = sectionOf(tag);
    const outDir = join(dir, section);
    mkdirSync(outDir, { recursive: true });
    const usesOptions = operations.some(
      op => (optionFor(contract, op)?.properties.length ?? 0) > 0
    );
    const methods = operations
      .map(op => {
        const name = pascal(op.name);
        const option = optionFor(contract, op);
        const hasOptions = (option?.properties.length ?? 0) > 0;
        let args = 'ctx context.Context';
        let body: string[] = [];
        if (isLayer && op.body === 'HandleRequest') {
          args += ', sprite int32';
          body = goRequest(tag, op.body, contract);
        } else if (option && op.body) {
          if (hasOptions) args += `, options osbClient.${option.name}`;
          body = goRequest(tag, option.source, contract);
        }
        const result = goResult(tag, op.name, op);
        const info = osbClientResultInfo(tag, op);
        const call = op.body
          ? requestModelGenerated(contract, op.body)
            ? `c.api.${name}(ctx).${op.body}(*body).Execute()`
            : `c.api.${name}(ctx).Body(body).Execute()`
          : `c.api.${name}(ctx).Execute()`;
        const statements = [...body];
        if (info.kind === 'sprite') {
          statements.push(
            `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn NewSprite(c.sprites, handle.Layer, handle.Sprite), resp, nil`
          );
        } else if (info.kind === 'layerObject') {
          statements.push(
            `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn NewLayerWithServices(c.api, c.sprites, handle.Layer, c.animations, c.samples), resp, nil`
          );
        } else if (info.kind === 'groupObject') {
          const groupApi = tag === 'Layer' ? 'c.api.Group()' : 'c.api';
          statements.push(
            `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn NewGroupWithServices(${groupApi}, c.sprites, handle.Layer, c.animations, c.samples), resp, nil`
          );
        } else if (info.kind === 'animation') {
          statements.push(
            `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn NewAnimation(c.animations, handle.Layer, handle.Sprite), resp, nil`
          );
        } else if (info.kind === 'sample') {
          const samples = tag === 'Sample' ? 'c.api' : 'c.samples';
          statements.push(
            `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn NewSample(${samples}, handle.Layer, handle.Sample), resp, nil`
          );
        } else if (info.kind === 'void') {
          statements.push(`_, resp, err := ${call}\n\treturn resp, err`);
        } else if (info.kind === 'raw') {
          statements.push(`return ${call}`);
        } else if (info.kind === 'model') {
          const getter = `Get${pascal(info.property ?? 'value')}`;
          if (info.nullable) {
            statements.push(
              `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\tresult, _ := value.${getter}Ok()\n\treturn result, resp, nil`
            );
          } else {
            statements.push(
              `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\tresult := value.${getter}()\n\treturn &result, resp, nil`
            );
          }
        } else if (info.kind === 'modelArray' || info.kind === 'numberArray') {
          const getter = `Get${pascal(info.property ?? 'value')}`;
          statements.push(
            `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn value.${getter}(), resp, nil`
          );
        } else {
          const access = info.kind === 'point' ? 'Point.Get()' : pascal(info.property!);
          statements.push(
            `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn ${goZero(info.kind)}, resp, err\n\t}\n\treturn value.${access}, resp, nil`
          );
        }
        const signature = result ? `(${result}, *http.Response, error)` : '(*http.Response, error)';
        const docParams = [
          { name: 'ctx', description: 'The request context.' },
          ...(isLayer && op.body === 'HandleRequest'
            ? [{ name: 'sprite', description: 'The sprite handle.' }]
            : hasOptions
              ? [{ name: 'options', description: optionsDescription(option!) }]
              : []),
        ];
        const doc = goMethodDoc(tag, op, option, docParams);
        return `${doc}func (c *${className}) ${name}(${args}) ${signature} {\n\t${statements.join('\n\t')}\n}`;
      })
      .join('\n\n');
    const member = isLayer
      ? `// ${tag} is the handle-bound OsbClient ${tag === 'Group' ? 'group' : 'layer'}.\ntype ${tag} struct {\n\tapi        *osbtk.${tag}Service\n\tsprites    *osbtk.SpriteService\n\tanimations *osbtk.AnimationService\n\tsamples    *osbtk.SampleService\n\thandle     int32\n}\n\n// New${tag} creates a ${tag === 'Group' ? 'group' : 'layer'} client bound to the given handle.\nfunc New${tag}(api *osbtk.${tag}Service, sprites *osbtk.SpriteService, handle int32) *${tag} {\n\treturn &${tag}{api: api, sprites: sprites, handle: handle}\n}\n\n// New${tag}WithServices creates a ${tag === 'Group' ? 'group' : 'layer'} client bound to the given handle with animation and sample services.\nfunc New${tag}WithServices(api *osbtk.${tag}Service, sprites *osbtk.SpriteService, handle int32, animations *osbtk.AnimationService, samples *osbtk.SampleService) *${tag} {\n\treturn &${tag}{api: api, sprites: sprites, animations: animations, samples: samples, handle: handle}\n}`
      : isSample
        ? `// Sample is the handle-bound OsbClient.\ntype Sample struct {\n\tapi    *osbtk.SampleService\n\tlayer  int32\n\tsample int32\n}\n\n// NewSample creates a sample client, optionally bound to a layer/sample handle pair.\nfunc NewSample(api *osbtk.SampleService, handles ...int32) *Sample {\n\tvalue := &Sample{api: api}\n\tif len(handles) >= 2 {\n\t\tvalue.layer = handles[0]\n\t\tvalue.sample = handles[1]\n\t}\n\treturn value\n}`
        : isBound
          ? `// ${tag} is the handle-bound OsbClient.\ntype ${tag} struct {\n\tapi    *osbtk.${tag}Service\n\tlayer  int32\n\tsprite int32\n}\n\n// New${tag} creates a ${tag} client bound to a layer/sprite handle pair.\nfunc New${tag}(api *osbtk.${tag}Service, layer int32, sprite int32) *${tag} {\n\treturn &${tag}{api: api, layer: layer, sprite: sprite}\n}`
          : `// ${className} is the OsbClient high-level client.\ntype ${className} struct {\n\tapi *osbtk.${tag}Service\n}\n\n// New${className} creates a ${className} OsbClient.\nfunc New${className}(api *osbtk.${tag}Service) *${className} {\n\treturn &${className}{api: api}\n}`;
    const optionsImport = usesOptions
      ? '\tosbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"\n'
      : '';
    const fmtImport = tag === 'Helpers' ? '\t"fmt"\n' : '';
    const extraMethods = tag === 'Helpers' ? `\n\n${goTypedHelpers()}` : '';
    const text = `package ${section}\n\nimport (\n\t"context"\n\t"net/http"\n${fmtImport}\n${optionsImport}\tosbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"\n)\n\n${member}\n\n// Is${className} reports whether \`value\` is a \`*${className}\` client.
func Is${className}(value any) bool {\n\t_, ok := value.(*${className})\n\treturn ok\n}\n\n${methods}${extraMethods}\n`;
    writeFileSync(join(outDir, `client_${snake(className)}.go`), text, 'utf8');
  }
}

const clientkitRuntime = new Set([
  'Audio',
  'Generator',
  'Group',
  'Helpers',
  'Scene2d',
  'Scene3d',
  'Animation',
  'Beatmap',
  'Camera2d',
  'Camera3d',
  'ControlPoint',
  'Line2d',
  'Line3d',
  'Mesh2d',
  'Mesh3d',
  'Node2d',
  'Node3d',
  'Object2d',
  'Object3d',
  'Sample',
  'Triangle2d',
  'Triangle3d',
  'World',
  'TimelineContext',
]);
const clientkitCore = new Set([
  'Core',
  'Curve',
  'Parsing',
  'Keyframe',
  'Timeline',
  'Color',
  'Command',
  'Origin',
  'Easing',
]);
const runtimeLive = new Set(['Audio', 'Generator']);

/** Writes the composed OsbClient `clientkit` facade over the generated clients. */
function emitGoClientkit(contract: Contract): void {
  const tags = [...contract.operations.keys()].sort();
  const runtime = tags.filter(tag => clientkitRuntime.has(tag));
  const live = tags.filter(tag => runtimeLive.has(tag));
  const coreTags = tags.filter(tag => clientkitCore.has(tag));
  const coreExtra = coreTags.filter(tag => tag !== 'Core');
  const hasCore = coreTags.includes('Core');
  const libraries = tags.filter(
    tag =>
      !coreTags.includes(tag) &&
      !clientkitRuntime.has(tag) &&
      tag !== 'Layer' &&
      tag !== 'Group' &&
      tag !== 'Sprite'
  );

  const fields: string[] = [
    '\t// API is the low-level stateless bridge client.',
    '\tAPI *osbtk.ClientAPI',
    '',
  ];
  if (coreTags.length > 0) {
    if (hasCore) fields.push('\t// Core is the Core OsbClient.', '\tCore *core.Core');
    for (const tag of coreExtra)
      fields.push(`\t// ${tag} is the ${tag} OsbClient.`, `\t${tag} *core.${tag}`);
    fields.push('');
  }
  for (const tag of runtime)
    fields.push(
      `\t// ${tag} is the ${clientName(tag)} OsbClient.`,
      `\t${tag} *osbClientRuntime.${clientName(tag)}`
    );
  if (runtime.length > 0 && libraries.length > 0) fields.push('');
  for (const tag of libraries)
    fields.push(`\t// ${tag} is the ${tag} OsbClient.`, `\t${tag} *libraries.${tag}`);

  const inits: string[] = ['\t\tAPI: api,'];
  if (coreTags.length > 0) {
    if (hasCore) inits.push('\t\tCore: core.NewCore(api.CoreAPI),');
    for (const tag of coreExtra) inits.push(`\t\t${tag}: core.New${tag}(api.${tag}API),`);
  }
  for (const tag of runtime) {
    if (tag === 'Animation') {
      inits.push('\t\tAnimation: osbClientRuntime.NewAnimation(api.AnimationAPI, 0, 0),');
    } else if (tag === 'Group') {
      inits.push('\t\tGroup: osbClientRuntime.NewGroup(api.GroupAPI, api.SpriteAPI, 0),');
    } else {
      inits.push(`\t\t${tag}: osbClientRuntime.New${clientName(tag)}(api.${tag}API),`);
    }
  }
  for (const tag of libraries) inits.push(`\t\t${tag}: libraries.New${tag}(api.${tag}API),`);

  const importLines = [
    '\t"context"',
    '\t"errors"',
    '',
    '\t"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"',
    ...(coreTags.length > 0
      ? ['\tcore "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/core"']
      : []),
    ...(libraries.length > 0
      ? ['\tlibraries "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/libraries"']
      : []),
    '\tosbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"',
    '\tosbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"',
  ];

  const text = `// Code generated by scripts/generate-openapi/osb_client/go.ts; DO NOT EDIT.

// Package clientkit composes the generated OsbClient clients over the native
// bridge. The root osbtk package cannot import its own client subpackages (they
// import the generated models from the root), so this subpackage is the
// composed OsbClient surface: one Client for the stateless libraries and one
// OsbRuntime that resolves handle-bound Layer/Sprite values.
package clientkit

import (
${importLines.join('\n')}
)

// Client is the stateless SDK surface: the core and library OsbClient clients.
type Client struct {
${fields.join('\n')}
}

// New builds the stateless client over the native bridge.
func New() (*Client, error) {
	api, err := osbtk.Client()
	if err != nil {
		return nil, err
	}
	return &Client{
${inits.join('\n')}
	}, nil
}

// Disposable is implemented by SDK objects that own native resources and can
// release them with Close.
type Disposable = osbtk.Disposable

// StoryboardOptions holds the global options for the runtime initialized by
// CreateStoryboard. Zero values use the defaults (640x480, Dispose true).
type StoryboardOptions = osbtk.StoryboardOptions

// CreateStoryboard creates a runtime, runs callback with it and closes the
// runtime afterwards, including when callback returns an error or panics.
func CreateStoryboard(callback func(*OsbRuntime) error) error {
	return CreateStoryboardWithOptions(osbtk.DefaultStoryboardOptions(), callback)
}

// CreateStoryboardWithOptions creates a runtime with options, runs callback
// with it and closes the runtime afterwards unless options.Dispose is false,
// including when callback returns an error or panics.
func CreateStoryboardWithOptions(options StoryboardOptions, callback func(*OsbRuntime) error) error {
	if callback == nil {
		return errors.New("osbtk: createStoryboard requires a callback")
	}
	width := options.Width
	if width == 0 {
		width = 640
	}
	height := options.Height
	if height == 0 {
		height = 480
	}
	instance, err := NewOsbRuntime(width, height)
	if err != nil {
		return err
	}
	if options.Dispose == nil || *options.Dispose {
		defer instance.Close()
	}
	return callback(instance)
}

// OsbRuntime is a live storyboard runtime with the OsbClient generator/audio clients
// and helpers that bind Layer/Sprite handles.
type OsbRuntime struct {
	// OsbRuntime is the underlying native runtime.
	*osbtk.OsbRuntime

${live.map(tag => `\t// ${tag} is the runtime-bound ${clientName(tag)} OsbClient.\n\t${tag} *osbClientRuntime.${clientName(tag)}`).join('\n')}

	layers     *osbtk.LayerService
	groups     *osbtk.GroupService
	sprites    *osbtk.SpriteService
	animations *osbtk.AnimationService
	samples    *osbtk.SampleService
}

var _ Disposable = (*OsbRuntime)(nil)

// NewOsbRuntime creates a runtime of the given storyboard resolution.
func NewOsbRuntime(width, height float64) (*OsbRuntime, error) {
	instance, err := osbtk.NewOsbRuntime(width, height)
	if err != nil {
		return nil, err
	}
	return &OsbRuntime{
		OsbRuntime: instance,
${live.map(tag => `\t\t${tag}: osbClientRuntime.New${clientName(tag)}(instance.${tag}()),`).join('\n')}
		layers:     instance.Layer(),
		groups:     instance.Group(),
		sprites:    instance.Sprite(),
		animations: instance.Animation(),
		samples:    instance.Sample(),
	}, nil
}

// Layer resolves (creating on first use) a layer by name and binds its handle.
func (r *OsbRuntime) Layer(name string) (*osbClientRuntime.Layer, error) {
	return r.layerWithOptions(osbClient.LayerHandleOptions{Name: name})
}

// LayerWithOsbLayer resolves (creating on first use) a layer by name with an
// osu! layer assignment applied when the layer is created.
func (r *OsbRuntime) LayerWithOsbLayer(name string, osbLayer osbtk.OsbLayer) (*osbClientRuntime.Layer, error) {
	return r.layerWithOptions(osbClient.LayerHandleOptions{Name: name, OsbLayer: &osbLayer})
}

// CreateLayer creates a new named layer assigned to an osu! layer, failing on
// duplicate layer names.
func (r *OsbRuntime) CreateLayer(name string, osbLayer *osbtk.OsbLayer) (*osbClientRuntime.Layer, error) {
	if name == "" {
		return nil, errors.New("osbtk: layer name is required")
	}
	handle, _, err := r.Generator.CreateLayer(
		context.Background(),
		osbClient.LayerHandleOptions{Name: name, OsbLayer: osbLayer},
	)
	if err != nil {
		return nil, err
	}
	return osbClientRuntime.NewLayerWithServices(r.layers, r.sprites, handle, r.animations, r.samples), nil
}

func (r *OsbRuntime) layerWithOptions(options osbClient.LayerHandleOptions) (*osbClientRuntime.Layer, error) {
	if options.Name == "" {
		return nil, errors.New("osbtk: layer name is required")
	}
	handle, _, err := r.Generator.LayerHandle(context.Background(), options)
	if err != nil {
		return nil, err
	}
	return osbClientRuntime.NewLayerWithServices(r.layers, r.sprites, handle, r.animations, r.samples), nil
}

// Group binds an existing group handle.
func (r *OsbRuntime) Group(handle int32) *osbClientRuntime.Group {
	return osbClientRuntime.NewGroupWithServices(r.groups, r.sprites, handle, r.animations, r.samples)
}

// Sprite binds an existing layer/sprite handle pair.
func (r *OsbRuntime) Sprite(layer, sprite int32) *osbClientRuntime.Sprite {
	return osbClientRuntime.NewSprite(r.sprites, layer, sprite)
}
`;
  writeFileSync(join(targets.go, 'clientkit', 'clientkit.go'), text, 'utf8');
}

export function emitGoClient(): void {
  const contract = readContract();
  emitGo(contract);
  emitGoClientkit(contract);
}
