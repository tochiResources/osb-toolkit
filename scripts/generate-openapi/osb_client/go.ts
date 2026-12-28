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
    ownOperations,
    composedPropertyOrder,
    parentOf,
    pascal,
    syntheticClientTags,
    readContract,
    refName,
    requestModelGenerated,
    runtimeTags,
    snake,
    tagConstants,
    instantCommandFields,
} from './shared';
import type { Contract, Operation, ResultKind, TagConstant } from './shared';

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
        base = `osb.${refName(inner)!}`;
    } else if (types.includes('array')) {
        base = `[]${goType({ name: property.name, property: inner.items ?? {}, required: true }).type}`;
        container = true;
    } else if (inner.additionalProperties) {
        base = `map[string]${goType({ name: property.name, property: inner.additionalProperties, required: true }).type}`;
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
            const required = orderedProperties(option).filter(property => property.required);
            const constructor =
                required.length === 0
                    ? ''
                    : `\n\n// New${option.name} creates ${option.name} with its required fields populated.\nfunc New${option.name}(${required
                          .map(property => {
                              const type = goType({
                                  name: property.name,
                                  property: property.schema,
                                  required: true,
                              });
                              return `${property.name} ${type.type}`;
                          })
                          .join(', ')}) ${option.name} {\n\treturn ${option.name}{${[
                          ...required.map(property => `${pascal(property.name)}: ${property.name}`),
                          ...instantCommandFields(option).map(
                              ([target, source]) => `${pascal(target)}: &${source}`
                          ),
                      ].join(', ')}}\n}`;
            return `${goDoc(option.description ?? `A \`${option.name}\` request.`)}type ${option.name} struct {\n${fields}\n}${constructor}`;
        })
        .join('\n\n');
    const customStructs = `// Global options for a Generator runtime.
type GeneratorOptions struct {
\tGeneratorContextOptions
\t// The client configuration used to execute generated API requests.
\tConfiguration *osb.Configuration
}

// NewGeneratorOptions returns generator options with the given storyboard resolution.
func NewGeneratorOptions(width, height float64) GeneratorOptions {
\treturn GeneratorOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}

// Global options for a scoped storyboard runtime.
type StoryboardOptions struct {
\tGeneratorContextOptions
\t// Whether to close the runtime after the callback completes (default true).
\tDispose *bool
}

// NewStoryboardOptions returns storyboard options with the given storyboard resolution.
func NewStoryboardOptions(width, height float64) StoryboardOptions {
\treturn StoryboardOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}

// DefaultStoryboardOptions returns storyboard options with the default 640x480 resolution.
func DefaultStoryboardOptions() StoryboardOptions {
\twidth, height := 640.0, 480.0
\treturn StoryboardOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}`;
    const text = `package options\n\nimport (\n\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"\n)\n\n${structs}\n\n${customStructs}\n`;
    const outDir = join(dir, 'options');
    mkdirSync(outDir, { recursive: true });
    writeFileSync(join(outDir, 'options.go'), text, 'utf8');
}

function goBinding(tag: string, name: string): string {
    const spriteBound = tag === 'Sprite' || tag === 'Animation';
    if (name === 'layerHandle')
        return tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer' ? 'c.handle' : 'nil';
    if (tag === 'Sample') {
        if (name === 'layer') return 'c.layer';
        if (name === 'sample') return 'c.sample';
        return 'c.layer';
    }
    if (name === 'sprite') return spriteBound ? 'c.sprite' : 'sprite';
    return spriteBound ? 'c.layer' : 'c.handle';
}

function goBindingModelType(property: { name: string; property: any }): string {
    const inner =
        property.property.oneOf?.find((part: any) => part.type !== 'null') ?? property.property;
    const ref = refName(inner);
    if (ref) return `osb.${ref}`;
    if (inner.type === 'string') return 'string';
    if (inner.type === 'number' || inner.type === 'integer') return 'float64';
    if (inner.type === 'boolean') return 'bool';
    return 'map[string]interface{}';
}

function goModelFieldName(contract: Contract, source: string, propertyName: string): string {
    const properties = Object.keys(contract.schemas[source]?.properties ?? {});
    const field = pascal(propertyName);
    const collides = properties.some(other => {
        if (other === propertyName) return false;
        const otherField = pascal(other);
        return ['Get', 'Set', 'Has', 'Unset'].some(prefix => `${prefix}${otherField}` === field);
    });
    return collides ? `${field}Value` : field;
}

function goRequest(
    tag: string,
    source: string,
    contract: Contract,
    valueExpr = 'c.value'
): string[] {
    if (!requestModelGenerated(contract, source)) return ['body := map[string]interface{}{}'];
    const binding = isValueTag(tag) ? valueRequestBinding(tag, source, contract) : undefined;
    const bindingKeys = valueBindingKeys(source, contract);
    const properties = allRequestProperties(source, contract);
    const declared = composedPropertyOrder(source, contract);
    const required = properties
        .filter(property => property.required)
        .sort((a, b) => declared.indexOf(a.name) - declared.indexOf(b.name));
    const optional = properties.filter(property => !property.required);
    const bindingArg = (property: { name: string; property: any }) => {
        if (property.name === binding) {
            return `runtimeBindingValue[${goBindingModelType(property)}](${valueExpr})`;
        }
        return `*new(${goBindingModelType(property)})`;
    };
    const args = required.map(property =>
        bindingKeys.has(property.name)
            ? bindingArg(property)
            : isBindingProperty(property.name, property.property)
              ? goBinding(tag, property.name)
              : `options.${pascal(property.name)}`
    );
    const lines = [`body := osb.New${source}(${args.join(', ')})`];
    for (const property of optional) {
        if (bindingKeys.has(property.name)) {
            if (property.name !== binding) continue;
            lines.push(
                `if ${valueExpr} != nil {\n\t\tbody.Set${goModelFieldName(contract, source, property.name)}(runtimeBindingValue[${goBindingModelType(property)}](${valueExpr}))\n\t}`
            );
            continue;
        }
        if (isBindingProperty(property.name, property.property)) {
            if (property.name === 'layerHandle' && tag !== 'Layer' && tag !== 'Group') continue;
            lines.push(
                `body.Set${goModelFieldName(contract, source, property.name)}(${goBinding(tag, property.name)})`
            );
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
            `if options.${pascal(property.name)} != nil {\n\t\tbody.Set${goModelFieldName(contract, source, property.name)}(${value})\n\t}`
        );
    }
    return lines;
}

function goResult(tag: string, name: string, op: Operation): string {
    const info = osbClientResultInfo(tag, op);
    switch (info.kind) {
        case 'sprite':
        case 'spriteClient':
            return '*Sprite';
        case 'animation':
            return '*Animation';
        case 'sample':
            return '*Sample';
        case 'layerObject':
        case 'layerClient':
            return '*Layer';
        case 'groupObject':
        case 'groupClient':
            return '*Group';
        case 'audioClient':
            return '*Audio';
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
            return '*osb.Vector2';
        case 'unknown':
            return 'any';
        case 'numberArray':
            return '[]float64';
        case 'model':
            return `*osb.${info.raw}`;
        case 'modelArray':
            return `[]osb.${info.raw}`;
        case 'valueClient':
            return `*${info.raw}`;
        case 'sceneCameraClient':
            return 'any';
        case 'effectLayerClient':
            return '*EffectLayer';
        default:
            return info.array ? `[]osb.${info.raw}` : `*osb.${info.raw}`;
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
	body := osb.NewHelperRequest(name)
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

const goGeneratorLookupNames = new Set([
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

function goConstants(constants: TagConstant[], receiver: string): string {
    return constants
        .map(constant => {
            const description =
                constant.description ?? `The ${constant.name} osu! storyboard convention value.`;
            const doc = goDoc(`${constant.name}: ${description}`);
            if (constant.kind === 'vector2') {
                return `${doc}func (c ${receiver}) ${constant.name}() *osb.Vector2 {\n\tvalue := osb.Vector2{X: ${constant.value.x}, Y: ${constant.value.y}}\n\treturn &value\n}`;
            }
            if (constant.kind === 'box2') {
                const min = constant.value.min;
                const max = constant.value.max;
                return `${doc}func (c ${receiver}) ${constant.name}() *osb.Box2 {\n\tvalue := osb.Box2{Max: osb.Vector2{X: ${max.x}, Y: ${max.y}}, Min: osb.Vector2{X: ${min.x}, Y: ${min.y}}}\n\treturn &value\n}`;
            }
            return `${doc}func (c ${receiver}) ${constant.name}() float64 {\n\treturn ${constant.value}\n}`;
        })
        .join('\n\n');
}

function emitGo(contract: Contract): void {
    const dir = join(targets.go, 'client');
    clear(dir);
    emitGoOptions(dir, contract);
    const runtimeBound = runtimeTags(contract);
    const allTags = [...new Set([...contract.operations.keys(), ...syntheticClientTags])].sort();
    for (const tag of allTags) {
        const synthetic = (syntheticClientTags as readonly string[]).includes(tag);
        const className = clientName(tag);
        const isRuntime = runtimeBound.has(tag);
        const operations = ownOperations(contract, tag);
        const parent = parentOf(tag);
        const valueTag = isValueTag(tag);
        const apiTag = synthetic ? (parent ?? tag) : tag;
        const isLayer = tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer';
        const isSprite = tag === 'Sprite';
        const isSample = tag === 'Sample';
        const isAnimation = tag === 'Animation';
        const isBound = isSprite || isAnimation || isSample;
        const section = tagSection(tag, isRuntime);
        const outDir = join(dir, section);
        mkdirSync(outDir, { recursive: true });
        const baseName = `${tag.charAt(0).toLowerCase()}${tag.slice(1)}Base`;
        const usesOptions = operations.some(
            op => (optionFor(contract, op)?.properties.length ?? 0) > 0
        );
        const methods = operations
            .map(op => {
                const name = pascal(op.name);
                if (tag === 'Generator' && goGeneratorLookupNames.has(op.name)) {
                    const option = optionFor(contract, op);
                    const result = goResult(tag, op.name, op);
                    const info = osbClientResultInfo(tag, op);
                    const apiExpr = isRuntime ? 'c.api' : 'c.api()';
                    const call = `${apiExpr}.${name}(ctx).GeneratorObjectRequest(*body).Execute()`;
                    const statements = [
                        'body := osb.NewGeneratorObjectRequest()',
                        'switch value := lookup.(type) {',
                        'case int:',
                        '\tbody.SetIndex(int32(value))',
                        'case int32:',
                        '\tbody.SetIndex(value)',
                        'case string:',
                        '\tbody.SetName(value)',
                        'default:',
                        '\treturn nil, nil, fmt.Errorf("osb: object index or name is required")',
                        '}',
                    ];
                    if (info.kind === 'groupClient') {
                        statements.push(
                            `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newGroupFromSession(c.session, handle.Layer, false), resp, nil`
                        );
                    } else if (info.kind === 'valueClient') {
                        statements.push(
                            `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newRuntimeValueClient(c.session, "${info.raw}", value).(*${info.raw}), resp, nil`
                        );
                    } else if (info.kind === 'sceneCameraClient') {
                        statements.push(
                            `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newSceneCameraClient(c.session, value), resp, nil`
                        );
                    } else {
                        statements.push(`return ${call}`);
                    }
                    const signature = result
                        ? `(${result}, *http.Response, error)`
                        : '(*http.Response, error)';
                    const doc = goMethodDoc(tag, op, option, [
                        { name: 'ctx', description: 'The request context.' },
                        {
                            name: 'lookup',
                            description: `The ${op.name.slice(3)} name to look up (string) or ${op.name.slice(3)} index (int or int32).`,
                        },
                    ]);
                    const receiver = isRuntime ? `(c *${baseName})` : `(c ${baseName})`;
                    return `${doc}func ${receiver} ${name}(ctx context.Context, lookup any) ${signature} {\n\t${statements.join('\n\t')}\n}`;
                }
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
                const apiExpr = isRuntime ? 'c.api' : 'c.api()';
                const call = op.body
                    ? requestModelGenerated(contract, op.body)
                        ? `${apiExpr}.${name}(ctx).${op.body}(*body).Execute()`
                        : `${apiExpr}.${name}(ctx).Body(body).Execute()`
                    : `${apiExpr}.${name}(ctx).Execute()`;
                const statements = [...body];
                if (info.kind === 'sprite') {
                    statements.push(
                        `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newSpriteFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil`
                    );
                } else if (info.kind === 'animation') {
                    statements.push(
                        `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newAnimationFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil`
                    );
                } else if (info.kind === 'sample') {
                    statements.push(
                        `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newSampleFromSession(c.session, handle.Layer, handle.Sample, false), resp, nil`
                    );
                } else if (info.kind === 'layerObject' || info.kind === 'layerClient') {
                    statements.push(
                        `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newLayerFromSession(c.session, handle.Layer, false), resp, nil`
                    );
                } else if (info.kind === 'groupObject' || info.kind === 'groupClient') {
                    statements.push(
                        `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newGroupFromSession(c.session, handle.Layer, false), resp, nil`
                    );
                } else if (info.kind === 'spriteClient') {
                    statements.push(
                        `handle, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newSpriteFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil`
                    );
                } else if (info.kind === 'audioClient') {
                    statements.push(
                        `_, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newAudioFromSession(c.session, false), resp, nil`
                    );
                } else if (info.kind === 'void') {
                    statements.push(`_, resp, err := ${call}\n\treturn resp, err`);
                } else if (info.kind === 'valueClient') {
                    statements.push(
                        `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newRuntimeValueClient(c.session, "${info.raw}", value).(*${info.raw}), resp, nil`
                    );
                } else if (info.kind === 'sceneCameraClient') {
                    statements.push(
                        `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newSceneCameraClient(c.session, value), resp, nil`
                    );
                } else if (info.kind === 'effectLayerClient') {
                    statements.push(
                        `value, resp, err := ${call}\n\tif err != nil {\n\t\treturn nil, resp, err\n\t}\n\treturn newEffectLayerFromSession(c.session, value.GetLayer(), false), resp, nil`
                    );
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
                const signature = result
                    ? `(${result}, *http.Response, error)`
                    : '(*http.Response, error)';
                const docParams = [
                    { name: 'ctx', description: 'The request context.' },
                    ...(isLayer && op.body === 'HandleRequest'
                        ? [{ name: 'sprite', description: 'The sprite handle.' }]
                        : hasOptions
                          ? [{ name: 'options', description: optionsDescription(option!) }]
                          : []),
                ];
                const doc = goMethodDoc(tag, op, option, docParams);
                const receiver = isRuntime ? `(c *${baseName})` : `(c ${baseName})`;
                return `${doc}func ${receiver} ${name}(${args}) ${signature} {\n\t${statements.join('\n\t')}\n}`;
            })
            .join('\n\n');
        const baseFields = isLayer
            ? `\tapi     *osb.${tag}Service\n\thandle  int32`
            : isBound
              ? isSample
                  ? `\tapi    *osb.SampleService\n\tlayer  int32\n\tsample int32`
                  : `\tapi    *osb.${tag}Service\n\tlayer  int32\n\tsprite int32`
              : valueTag
                ? `\tapi *osb.${tag}Service\n\tvalue any`
                : `\tapi *osb.${tag}Service`;
        const baseInit = isLayer
            ? `api: api, session: session, ownsSession: owns, handle: handle`
            : isBound
              ? isSample
                  ? `api: api, session: session, ownsSession: owns, layer: layer, sample: sample`
                  : `api: api, session: session, ownsSession: owns, layer: layer, sprite: sprite`
              : valueTag
                ? `api: api, session: session, ownsSession: owns, value: value`
                : `api: api, session: session, ownsSession: owns`;
        const baseCtorParams = isLayer
            ? `api *osb.${tag}Service, session *osb.ClientSession, owns bool, handle int32`
            : isBound
              ? isSample
                  ? `api *osb.SampleService, session *osb.ClientSession, owns bool, layer, sample int32`
                  : `api *osb.${tag}Service, session *osb.ClientSession, owns bool, layer, sprite int32`
              : valueTag
                ? `api *osb.${tag}Service, session *osb.ClientSession, owns bool, values ...any`
                : `api *osb.${tag}Service, session *osb.ClientSession, owns bool`;
        const accessors = isLayer
            ? `// Handle returns the bound ${tag === 'Group' ? 'group' : 'layer'} handle.\nfunc (c *${baseName}) Handle() int32 {\n\treturn c.handle\n}\n\n`
            : isBound && !isAnimation
              ? `// Layer returns the bound layer handle.\nfunc (c *${baseName}) Layer() int32 {\n\treturn c.layer\n}\n\n// ${isSample ? 'Sample' : 'Sprite'} returns the bound ${isSample ? 'sample' : 'sprite'} handle.\nfunc (c *${baseName}) ${isSample ? 'Sample' : 'Sprite'}() int32 {\n\treturn c.${isSample ? 'sample' : 'sprite'}\n}\n\n`
              : '';
        const constantsText =
            !isRuntime && tagConstants(contract, tag).length > 0
                ? goConstants(tagConstants(contract, tag), baseName)
                : '';
        let baseText: string;
        if (!isRuntime) {
            const parentBase = parent
                ? `${parent.charAt(0).toLowerCase()}${parent.slice(1)}Base`
                : undefined;
            const baseImports = [
                ...(operations.length > 0 ? ['\t"context"', '\t"net/http"'] : []),
                ...(usesOptions
                    ? [
                          '\tosbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"',
                      ]
                    : []),
                '\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"',
            ];
            const structBody = parentBase ? ` {\n\t${parentBase}\n}` : '{}';
            baseText = `package ${section}\n\nimport (\n${baseImports.join('\n')}\n)\n\n// ${baseName} is the stateless generated base client for ${className}.\ntype ${baseName} struct${structBody}\n\n// api returns the generated ${apiTag} service bound to the shared stateless native bridge.\nfunc (c ${baseName}) api() *osb.${apiTag}Service {\n\treturn osb.StatelessAPI().${apiTag}API\n}${constantsText ? `\n\n${constantsText}` : ''}\n\n${methods}\n`;
        } else if (isAnimation) {
            baseText = `package ${section}\n\nimport (\n\t"context"\n\t"net/http"\n${usesOptions ? '\tosbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"\n' : ''}\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"\n)\n\n// ${baseName} is the abstract generated base client for ${className}.\ntype ${baseName} struct {\n\t*spriteBase\n\tapi *osb.AnimationService\n}\n\nfunc new${className}Base(api *osb.AnimationService, session *osb.ClientSession, owns bool, layer, sprite int32) *${baseName} {\n\treturn &${baseName}{spriteBase: newSpriteBase(session.API.SpriteAPI, session, owns, layer, sprite), api: api}\n}\n\n${methods}\n`;
        } else {
            const parentField = parent
                ? `${parent.charAt(0).toLowerCase()}${parent.slice(1)}Base`
                : '';
            const parentInit =
                parent && valueTag
                    ? `\t${parentField}: *new${parent}Base(session.API.${parent}API, session, false, values...),\n`
                    : '';
            const valuePrelude = valueTag
                ? `\tvar value any\n\tif len(values) > 0 {\n\t\tvalue = values[0]\n\t}\n`
                : '';
            baseText = `package ${section}\n\nimport (\n\t"context"\n${tag === 'Generator' ? '\t"fmt"\n' : ''}\t"net/http"\n${usesOptions ? '\tosbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"\n' : ''}\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"\n)\n\n// ${baseName} is the abstract generated base client for ${className}.\ntype ${baseName} struct {\n${parentField ? `\t${parentField}\n` : ''}${baseFields}\n\tsession     *osb.ClientSession\n\townsSession bool\n\tclosed      bool\n}\n\nfunc new${className}Base(${baseCtorParams}) *${baseName} {\n${valuePrelude}\treturn &${baseName}{${parentInit}\t\t${baseInit},\n\t}\n}\n\n// Close releases this client's native bridge if it owns one.\nfunc (c *${baseName}) Close() {\n\tif c.closed {\n\t\treturn\n\t}\n\tc.closed = true\n\tif c.ownsSession && c.session != nil {\n\t\tc.session.Close()\n\t}\n}\n\n// Closed reports whether this client has been closed.\nfunc (c *${baseName}) Closed() bool {\n\tif c.closed {\n\t\treturn true\n\t}\n\treturn c.session != nil && c.session.Closed()\n}\n\n${tag === 'Generator' ? `// Sprite creates a Sprite client bound to a layer/sprite handle pair on this runtime.\nfunc (c *${baseName}) Sprite(layer, sprite int32) *Sprite {\n\treturn newSpriteFromSession(c.session, layer, sprite, false)\n}\n\n` : ''}${accessors}${methods}\n`;
        }
        writeFileSync(join(outDir, `base_${snake(className)}.go`), baseText, 'utf8');

        // ---------------------------------------------------------------------
        // Public configurable/disposable superset client.
        // ---------------------------------------------------------------------
        const publicStruct = isRuntime
            ? tag === 'Generator'
                ? `// Generator is the runtime OsbClient client. Remember to close it after use when initialized explicitly.\ntype Generator struct {\n\t*${baseName}\n}\n`
                : `// ${className} is the OsbClient high-level client.\ntype ${className} struct {\n\t*${baseName}\n}\n`
            : `// ${className} is the static stateless OsbClient client.\ntype ${className} struct {\n\t${baseName}\n}\n`;
        const fromSessionArgs = isLayer
            ? `handle int32, owns bool`
            : isBound
              ? isSample
                  ? `layer, sample int32, owns bool`
                  : `layer, sprite int32, owns bool`
              : valueTag
                ? `owns bool, values ...any`
                : `owns bool`;
        const baseArgs = isLayer
            ? `session.API.${tag}API, session, owns, handle`
            : isBound
              ? isSample
                  ? `session.API.SampleAPI, session, owns, layer, sample`
                  : `session.API.${tag}API, session, owns, layer, sprite`
              : valueTag
                ? `session.API.${tag}API, session, owns, values...`
                : `session.API.${tag}API, session, owns`;
        const internalCtor = isRuntime
            ? `func new${className}FromSession(session *osb.ClientSession, ${fromSessionArgs}) *${className} {\n\treturn &${className}{${baseName}: new${className}Base(${baseArgs})}\n}\n`
            : '';
        let publicCtors = '';
        if (tag === 'Generator') {
            publicCtors = `// New${className} creates a ${className} client bound to a live native runtime. Remember to close it after use when initialized explicitly.
//
// It accepts a GeneratorOptions value (or pointer) or a numeric width with an
// optional height (default 480).
func New${className}(optionsOrWidth any, height ...float64) (*${className}, error) {
\tvar options osbClientOptions.GeneratorOptions
\tswitch value := optionsOrWidth.(type) {
\tcase osbClientOptions.GeneratorOptions:
\t\toptions = value
\tcase *osbClientOptions.GeneratorOptions:
\t\tif value != nil {
\t\t\toptions = *value
\t\t}
\tcase float64:
\t\toptions.Width = &value
\t\tif len(height) > 0 {
\t\t\toptions.Height = &height[0]
\t\t}
\tcase int:
\t\twidth := float64(value)
\t\toptions.Width = &width
\t\tif len(height) > 0 {
\t\t\toptions.Height = &height[0]
\t\t}
\tcase nil:
\tdefault:
\t\treturn nil, fmt.Errorf("osb: unsupported Generator options %T", optionsOrWidth)
\t}
\twidth, heightValue := 640.0, 480.0
\tif options.Width != nil {
\t\twidth = *options.Width
\t}
\tif options.Height != nil {
\t\theightValue = *options.Height
\t}
\tfilesystem := "native"
\tif options.Filesystem != nil {
\t\tfilesystem = string(*options.Filesystem)
\t}
\tosb.SetFilesystemContext(filesystem)
\tsession, err := osb.NewRuntimeSession(options.Configuration, width, heightValue)
\tif err != nil {
\t\treturn nil, err
\t}
\treturn New${className}WithSession(session, true), nil
}

// New${className}WithSession creates a ${className} client sharing an existing bridge session.
func New${className}WithSession(session *osb.ClientSession, owns bool) *${className} {
\treturn new${className}FromSession(session, owns)
}
`;
        }
        const newValueClientBody = `func new${className}WithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *${className} {\n\tvar resolved osbClientOptions.GeneratorOptions\n\tif len(options) > 0 {\n\t\tresolved = options[0]\n\t}\n\twidth, heightValue := 640.0, 480.0\n\tif resolved.Width != nil {\n\t\twidth = *resolved.Width\n\t}\n\tif resolved.Height != nil {\n\t\theightValue = *resolved.Height\n\t}\n\tsession, _ := osb.NewRuntimeSession(resolved.Configuration, width, heightValue)\n\tif session == nil {\n\t\treturn nil\n\t}\n\treturn new${className}FromSession(session, true, value)\n}`;
        const valuePublicCtors = valueTag
            ? `${newValueClientBody}\n\n// New${className} creates a ${className} client bound to a live native runtime.\nfunc New${className}(options ...osbClientOptions.GeneratorOptions) *${className} {\n\treturn new${className}WithValueOptions(nil, options...)\n}\n\n// New${className}WithValue creates a ${className} client bound to a runtime value.\nfunc New${className}WithValue(value any, options ...osbClientOptions.GeneratorOptions) *${className} {\n\treturn new${className}WithValueOptions(value, options...)\n}\n\n// New${className}WithSession creates a ${className} client sharing an existing bridge session.\nfunc New${className}WithSession(session *osb.ClientSession, owns bool, values ...any) *${className} {\n\treturn new${className}FromSession(session, owns, values...)\n}\n`
            : '';
        const publicImports = !isRuntime
            ? tag === 'Helpers'
                ? '\nimport (\n\t"context"\n\t"fmt"\n\n\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"\n)\n'
                : ''
            : tag === 'Generator'
              ? '\nimport (\n\t"encoding/json"\n\t"fmt"\n\n\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"\n\tosbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"\n)\n'
              : valueTag
                ? '\nimport (\n\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"\n\tosbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"\n)\n'
                : tag === 'Helpers'
                  ? '\nimport (\n\t"context"\n\t"fmt"\n\n\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"\n)\n'
                  : '\nimport (\n\tosb "github.com/tochiResources/osb-toolkit/packages/go/osb"\n)\n';
        const extraMethods =
            tag === 'Helpers' ? `\n\n${goTypedHelpers().replace(/c\.api\./g, 'c.api().')}` : '';
        const valueHelpers =
            tag === 'Generator'
                ? `\n\nfunc runtimeBindingValue[T any](value any) T {\n\tvar zero T\n\tif value == nil {\n\t\treturn zero\n\t}\n\tif typed, ok := value.(T); ok {\n\t\treturn typed\n\t}\n\traw, err := json.Marshal(value)\n\tif err != nil {\n\t\treturn zero\n\t}\n\t_ = json.Unmarshal(raw, &zero)\n\treturn zero\n}\n\nfunc newRuntimeValueClient(session *osb.ClientSession, tag string, value any) any {\n\tswitch tag {\n${[
                      ...runtimeValueTags,
                  ]
                      .sort()
                      .map(
                          name =>
                              `\tcase "${name}":\n\t\treturn new${name}FromSession(session, false, value)`
                      )
                      .join(
                          '\n'
                      )}\n\tdefault:\n\t\treturn nil\n\t}\n}\n\nfunc newSceneCameraClient(session *osb.ClientSession, value any) any {\n\twrapper, ok := value.(*osb.SceneCameraValue)\n\tif !ok || wrapper == nil {\n\t\treturn nil\n\t}\n\tif camera, ok := wrapper.GetCamera2dOk(); ok && camera != nil {\n\t\treturn newCamera2dFromSession(session, false, camera)\n\t}\n\tif camera, ok := wrapper.GetCamera3dOk(); ok && camera != nil {\n\t\treturn newCamera3dFromSession(session, false, camera)\n\t}\n\treturn nil\n}`
                : '';
        const isValueTypes = valueTag
            ? [...new Set([tag, ...runtimeValueTags])].filter(
                  candidate => candidate === tag || ancestorsOf(candidate).includes(tag)
              )
            : [tag];
        const instanceMethod =
            valueTag && isValueTypes.length > 1
                ? `func Is${className}(value any) bool {\n\tswitch value.(type) {\n\tcase ${isValueTypes
                      .map(name => `*${name}`)
                      .join(', ')}:\n\t\treturn true\n\tdefault:\n\t\treturn false\n\t}\n}`
                : `func Is${className}(value any) bool {\n\t_, ok := value.(*${className})\n\treturn ok\n}`;
        const valueAccessor = valueTag
            ? `\n\n// Value returns the bound runtime value model.\nfunc (c *${className}) Value() any {\n\treturn c.value\n}`
            : '';
        const publicText = `package ${section}\n${publicImports}\n${publicStruct}\n${internalCtor}${publicCtors}${valuePublicCtors}// Is${className} reports whether \`value\` is a \`*${className}\` client.\n${instanceMethod}${valueAccessor}${valueHelpers}${extraMethods}\n`;
        writeFileSync(join(outDir, `client_${snake(className)}.go`), publicText, 'utf8');
    }
}

/** Writes the composed OsbClient `clientkit` facade over the generated clients. */
function emitGoClientkit(contract: Contract): void {
    const tags = [...new Set([...contract.operations.keys(), ...syntheticClientTags])].sort();
    const runtimeBound = runtimeTags(contract);
    const coreTags = tags.filter(tag => tagSection(tag, runtimeBound.has(tag)) === 'core');
    const coreExtra = coreTags.filter(tag => tag !== 'Engine');
    const hasCore = coreTags.includes('Engine');
    const libraries = tags.filter(tag => tagSection(tag, runtimeBound.has(tag)) === 'libraries');

    const fields: string[] = [
        '\t// API is the low-level stateless bridge client.',
        '\tAPI *osb.ClientAPI',
        '',
    ];
    if (coreTags.length > 0) {
        if (hasCore) fields.push('\t// Engine is the Engine OsbClient.', '\tEngine *core.Engine');
        for (const tag of coreExtra)
            fields.push(`\t// ${tag} is the ${tag} OsbClient.`, `\t${tag} *core.${tag}`);
        fields.push('');
    }
    for (const tag of libraries)
        fields.push(`\t// ${tag} is the ${tag} OsbClient.`, `\t${tag} *libraries.${tag}`);

    const inits: string[] = ['\t\tAPI: session.API,'];
    if (coreTags.length > 0) {
        if (hasCore) inits.push('\t\tEngine: new(core.Engine),');
        for (const tag of coreExtra) inits.push(`\t\t${tag}: new(core.${tag}),`);
    }
    for (const tag of libraries) inits.push(`\t\t${tag}: new(libraries.${tag}),`);

    const importLines = [
        '\t"errors"',
        '',
        '\t"github.com/tochiResources/osb-toolkit/packages/go/osb"',
        ...(coreTags.length > 0
            ? ['\tcore "github.com/tochiResources/osb-toolkit/packages/go/osb/client/core"']
            : []),
        ...(libraries.length > 0
            ? [
                  '\tlibraries "github.com/tochiResources/osb-toolkit/packages/go/osb/client/libraries"',
              ]
            : []),
        '\tosbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"',
        '\tosbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"',
    ];

    const text = `// Code generated by scripts/generate-openapi/osb_client/go.ts; DO NOT EDIT.

// Package clientkit composes the generated OsbClient clients over the native
// bridge. The root osb package cannot import its own client subpackages (they
// import the generated models from the root), so this subpackage is the
// composed OsbClient surface: one Client for the stateless libraries and a
// scoped CreateStoryboard helper around the generated runtime Generator.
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
	session := osb.NewStatelessSession(nil)
	return &Client{
${inits.join('\n')}
	}, nil
}

// Disposable is implemented by SDK objects that own native resources and can
// release them with Close.
type Disposable = osb.Disposable

// StoryboardOptions holds the global options for the runtime initialized by
// CreateStoryboard. Zero values use the defaults (640x480, Dispose true).
type StoryboardOptions = osbClientOptions.StoryboardOptions

// CreateStoryboard creates a runtime, runs callback with it and closes the
// runtime afterwards, including when callback returns an error or panics.
func CreateStoryboard(callback func(*osbClientRuntime.Generator) error) error {
	return CreateStoryboardWithOptions(osbClientOptions.DefaultStoryboardOptions(), callback)
}

// CreateStoryboardWithWidth creates a runtime of width pixels and the default
// height, runs callback with it and closes the runtime afterwards.
func CreateStoryboardWithWidth(width float64, callback func(*osbClientRuntime.Generator) error) error {
	return CreateStoryboardWithSize(width, 480, callback)
}

// CreateStoryboardWithSize creates a runtime of width by height pixels, runs
// callback with it and closes the runtime afterwards.
func CreateStoryboardWithSize(width, height float64, callback func(*osbClientRuntime.Generator) error) error {
	options := osbClientOptions.NewStoryboardOptions(width, height)
	return CreateStoryboardWithOptions(options, callback)
}

// CreateStoryboardWithOptions creates a runtime with options, runs callback
// with it and closes the runtime afterwards unless options.Dispose is false,
// including when callback returns an error or panics.
func CreateStoryboardWithOptions(options StoryboardOptions, callback func(*osbClientRuntime.Generator) error) error {
	if callback == nil {
		return errors.New("osb: createStoryboard requires a callback")
	}
	instance, err := osbClientRuntime.NewGenerator(osbClientOptions.GeneratorOptions{
		GeneratorContextOptions: options.GeneratorContextOptions,
	})
	if err != nil {
		return err
	}
	if options.Dispose == nil || *options.Dispose {
		defer instance.Close()
	}
	return callback(instance)
}
`;
    writeFileSync(join(targets.go, 'clientkit', 'clientkit.go'), text, 'utf8');
}

export function emitGoClient(): void {
    const contract = readContract();
    emitGo(contract);
    emitGoClientkit(contract);
}
