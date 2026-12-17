import { mkdirSync, readFileSync, readdirSync, rmSync } from 'node:fs';
import { join } from 'node:path';

import { specPath } from '../shared';

export interface Operation {
  tag: string;
  name: string;
  body?: string;
  result?: string;
  resultArray?: boolean;
  description?: string;
  responseDescription?: string;
  /** Whether the operation requires live runtime state (`x-osbtk-runtime`). */
  runtime: boolean;
}

export interface OptionProperty {
  name: string;
  description?: string;
  required: boolean;
  type: string;
  nullable: boolean;
  refs: string[];
  schema: any;
}

export interface OptionModel {
  name: string;
  source: string;
  description?: string;
  properties: OptionProperty[];
}

export interface TagConstant {
  name: string;
  kind: 'vector2' | 'box2' | 'number';
  value: any;
  description?: string;
}

export interface Contract {
  operations: Map<string, Operation[]>;
  options: Map<string, OptionModel>;
  schemas: Record<string, any>;
  constants: Map<string, TagConstant[]>;
}

const core = new Set([
  'Core',
  'Curve',
  'Parsing',
  'Keyframe',
  'Timeline',
  'Color',
  'Math',
  'Command',
  'Origin',
  'Easing',
  'StoryboardField',
  'OsuPlayfield',
]);
const runtime = new Set([
  'Audio',
  'Generator',
  'Helpers',
  'Layer',
  'Group',
  'Sprite',
  'Sprite2d',
  'Sprite3d',
  'Scene2d',
  'Scene3d',
  'Animation',
  'Sample',
  'Beatmap',
  'ControlPoint',
  'Object2d',
  'Object3d',
  'Node2d',
  'Node3d',
  'Line2d',
  'Line3d',
  'Triangle2d',
  'Mesh2d',
  'Triangle3d',
  'Mesh3d',
  'Camera2d',
  'Camera3d',
  'World',
  'TimelineContext',
]);

/**
 * Stateless classes that are part of the shared scene-object class tree but do
 * not own contract operations. `Sprite2d`/`Sprite3d` are the abstract sprite
 * bases that the concrete line/triangle/mesh factories extend.
 */
export const syntheticClientTags = ['Sprite2d', 'Sprite3d'] as const;

/**
 * The inheritance tree for generated stateless scene-object clients.
 * Every class in the tree is emitted with the same base/superset split and
 * inherits both methods and abstract-class status from its parent.
 */
export const clientParent: Record<string, string | undefined> = {
  Object2d: undefined,
  Node2d: 'Object2d',
  Sprite2d: 'Object2d',
  Line2d: 'Sprite2d',
  Triangle2d: 'Sprite2d',
  Mesh2d: 'Sprite2d',
  Object3d: undefined,
  Node3d: 'Object3d',
  Sprite3d: 'Object3d',
  Line3d: 'Sprite3d',
  Triangle3d: 'Sprite3d',
  Mesh3d: 'Sprite3d',
};

/** The parent class name of a generated client class, if it inherits another. */
export function parentOf(tag: string): string | undefined {
  return clientParent[tag];
}

/** All ancestors of a generated client class, nearest parent first. */
export function ancestorsOf(tag: string): string[] {
  const result: string[] = [];
  let current = parentOf(tag);
  while (current) {
    result.push(current);
    current = parentOf(current);
  }
  return result;
}

/** The nearest generated ancestor that has a contract operation with `name`. */
export function inheritedOperationOwner(
  contract: Contract,
  tag: string,
  name: string
): string | undefined {
  for (const ancestor of ancestorsOf(tag)) {
    const operations = contract.operations.get(ancestor) ?? [];
    if (operations.some(operation => operation.name === name)) return ancestor;
  }
  return undefined;
}

/** The non-runtime operations a class declares itself (inherited ones are omitted). */
export function ownOperations(contract: Contract, tag: string): Operation[] {
  return (contract.operations.get(tag) ?? []).filter(
    operation => !inheritedOperationOwner(contract, tag, operation.name)
  );
}

export function sectionOf(tag: string): 'runtime' | 'core' | 'libraries' {
  if (core.has(tag)) return 'core';
  if (runtime.has(tag)) return 'runtime';
  return 'libraries';
}

export function refName(schema: any): string | undefined {
  return schema?.$ref?.split('/').pop();
}

export function readOperations(spec: any): Map<string, Operation[]> {
  const byTag = new Map<string, Operation[]>();
  for (const item of Object.values<any>(spec.paths)) {
    for (const op of Object.values<any>(item)) {
      if (!op?.operationId || !op.tags?.length) continue;
      const tag = op.tags[0] as string;
      const name = op.operationId.split('.').slice(1).join('.');
      const bodySchema = op.requestBody?.content?.['application/json']?.schema;
      const resultSchema = op.responses?.['200']?.content?.['application/json']?.schema;
      const list = byTag.get(tag) ?? [];
      list.push({
        tag,
        name,
        body: refName(bodySchema),
        result: refName(resultSchema) ?? refName(resultSchema?.items),
        resultArray: resultSchema?.type === 'array',
        description: op.description || op.summary,
        responseDescription: op.responses?.['200']?.description,
        runtime: op['x-osbtk-runtime'] === true,
      });
      byTag.set(tag, list);
    }
  }
  return byTag;
}

/**
 * Whether a request property is owned by a handle-bound osbClient class rather than
 * passed by the consumer: the layer/group/sprite handles themselves. A `layer`
 * *name* is a value prop and stays.
 */
export function isBindingProperty(name: string, schema: any): boolean {
  if (name === 'layerHandle' || name === 'sprite' || name === 'sample') return true;
  return name === 'layer' && (schema?.type === 'integer' || schema?.type === 'number');
}

function primitive(type: string | undefined): string {
  switch (type) {
    case 'integer':
    case 'number':
      return 'number';
    case 'boolean':
      return 'boolean';
    case 'string':
      return 'string';
    case 'object':
      return 'unknown';
    default:
      return 'unknown';
  }
}

function arrayType(schema: any): { type: string; refs: string[] } {
  const inner = schemaType(schema.items);
  return {
    type: inner.nullable ? `(${inner.type} | null)[]` : `${inner.type}[]`,
    refs: inner.refs,
  };
}

function schemaType(schema: any): { type: string; nullable: boolean; refs: string[] } {
  if (!schema) return { type: 'unknown', nullable: false, refs: [] };
  if (schema.$ref) {
    const ref = refName(schema)!;
    return { type: ref, nullable: false, refs: [ref] };
  }
  if (Array.isArray(schema.type)) {
    const types = schema.type.filter((type: string) => type !== 'null');
    const parts = types.map((type: string) =>
      type === 'array' ? arrayType(schema) : { type: primitive(type), refs: [] }
    );
    return {
      type: parts.map((part: { type: string }) => part.type).join(' | ') || 'unknown',
      nullable: types.length !== schema.type.length,
      refs: parts.flatMap((part: { refs: string[] }) => part.refs),
    };
  }
  if (schema.oneOf) {
    const parts = schema.oneOf.filter((part: any) => part.type !== 'null').map(schemaType);
    return {
      type: parts.map((part: { type: string }) => part.type).join(' | ') || 'unknown',
      nullable:
        parts.length !== schema.oneOf.length ||
        parts.some((part: { nullable: boolean }) => part.nullable),
      refs: parts.flatMap((part: { refs: string[] }) => part.refs),
    };
  }
  if (schema.type === 'array') {
    const array = arrayType(schema);
    return { type: array.type, nullable: false, refs: array.refs };
  }
  return { type: primitive(schema.type), nullable: false, refs: [] };
}

/** The description of a property, including one wrapped in a `oneOf`. */
function propertyDescription(property: any): string | undefined {
  return (
    property?.description ?? property?.oneOf?.find((part: any) => part.type !== 'null')?.description
  );
}

export function readContract(): Contract {
  const spec = JSON.parse(readFileSync(specPath, 'utf8'));
  const schemaNames = new Set(Object.keys(spec.components.schemas));
  const options = new Map<string, OptionModel>();
  for (const [source, schema] of Object.entries<any>(spec.components.schemas)) {
    if (!source.endsWith('Request')) continue;
    // Generator lookup operations expose positional index/name helpers rather than
    // a generated Options type; the request model remains available for the API layer.
    if (source === 'GeneratorObjectRequest') continue;
    const required = new Set<string>(schema.required ?? []);
    const properties = Object.entries<any>(schema.properties ?? {})
      .filter(([name, property]) => !isBindingProperty(name, property))
      .map(([name, property]) => {
        const type = schemaType(property);
        return {
          name,
          description: propertyDescription(property),
          required: required.has(name),
          type: type.type,
          nullable: type.nullable,
          refs: type.refs,
          schema: property,
        };
      })
      .sort((a, b) => a.name.localeCompare(b.name));
    const preferredName = source.replace(/Request$/, 'Options');
    const optionName = schemaNames.has(preferredName) ? `${source}Options` : preferredName;
    options.set(source, {
      name: optionName,
      source,
      description: schema.description,
      properties,
    });
  }
  const constants = new Map<string, TagConstant[]>();
  for (const [tag, entries] of Object.entries<any>(spec['x-osbtk-constants'] ?? {})) {
    constants.set(
      tag,
      Object.entries<any>(entries ?? {}).map(([name, entry]) => ({
        name,
        kind: entry.kind,
        value: entry.value,
        description: entry.description,
      }))
    );
  }
  return { operations: readOperations(spec), options, schemas: spec.components.schemas, constants };
}

/** The published static constants for a contract tag. */
export function tagConstants(contract: Contract, tag: string): TagConstant[] {
  return contract.constants.get(tag) ?? [];
}

export function snake(name: string): string {
  return name
    .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
    .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
    .toLowerCase();
}

export function pascal(name: string): string {
  return name.charAt(0).toUpperCase() + name.slice(1);
}

/** The public client class name for a contract tag. */
export function clientName(tag: string): string {
  return tag === 'Generator' ? 'Generator' : tag;
}

/** The contract tags with any runtime-dependent operation, in sorted order. */
export function runtimeTags(contract: Contract): Set<string> {
  const tags = new Set<string>();
  for (const [tag, operations] of contract.operations) {
    if (operations.some(operation => operation.runtime)) tags.add(tag);
  }
  return tags;
}

/** Whether a tag has any runtime-dependent operation. */
export function isRuntimeTag(contract: Contract, tag: string): boolean {
  return (contract.operations.get(tag) ?? []).some(operation => operation.runtime);
}

/** Whether a tag is purely stateless (no runtime-dependent operation). */
export function isStatelessTag(contract: Contract, tag: string): boolean {
  return !isRuntimeTag(contract, tag);
}

export function clear(dir: string, keep?: (file: string) => boolean): void {
  if (!dir) return;
  mkdirSync(dir, { recursive: true });
  for (const file of readdirSync(dir)) {
    if (keep && keep(file)) continue;
    rmSync(join(dir, file), { recursive: true, force: true });
  }
}

export type ResultKind =
  | 'void'
  | 'bool'
  | 'int'
  | 'float'
  | 'string'
  | 'point'
  | 'unknown'
  | 'layer'
  | 'sprite'
  | 'animation'
  | 'sample'
  | 'layerObject'
  | 'groupObject'
  | 'layerClient'
  | 'spriteClient'
  | 'groupClient'
  | 'audioClient'
  | 'numberArray'
  | 'model'
  | 'modelArray'
  | 'raw';

export interface ResultInfo {
  kind: ResultKind;
  property?: string;
  raw?: string;
  array?: boolean;
  nullable?: boolean;
}

interface ResultAdapter {
  kind: ResultKind;
  property: string;
  raw?: string;
  nullable?: boolean;
}

/** Result wrappers the osbClient surface unwraps into ordinary values. */
const resultAdapters: Record<string, ResultAdapter> = {
  OkResult: { kind: 'void', property: 'ok' },
  BoolResult: { kind: 'bool', property: 'value' },
  ScalarResult: { kind: 'float', property: 'value' },
  EasingResult: { kind: 'float', property: 'value' },
  NumberListResult: { kind: 'numberArray', property: 'value' },
  Vector2Result: { kind: 'model', property: 'value', raw: 'Vector2' },
  Vector3Result: { kind: 'model', property: 'value', raw: 'Vector3' },
  Vector3ListResult: { kind: 'modelArray', property: 'value', raw: 'Vector3' },
  ColorResult: { kind: 'model', property: 'value', raw: 'Color4' },
  ChannelResult: { kind: 'model', property: 'value', raw: 'Channel2d' },
  CommandListResult: { kind: 'modelArray', property: 'value', raw: 'StoryboardCommand' },
  TimelineResult: { kind: 'model', property: 'value', raw: 'TimelineTree' },
  TimelineClipListResult: { kind: 'modelArray', property: 'value', raw: 'TimelineClipItem' },
  KeyframeTransformResult: {
    kind: 'model',
    property: 'value',
    raw: 'KeyframeTransformValue',
  },
  OptionalTimeRangeResult: {
    kind: 'model',
    property: 'value',
    raw: 'TimeRangeResult',
    nullable: true,
  },
  AudioDurationResult: { kind: 'float', property: 'audioDuration' },
  SpriteCountResult: { kind: 'int', property: 'spriteCount' },
  VersionResult: { kind: 'string', property: 'version' },
  StringResult: { kind: 'string', property: 'value' },
  RandomResult: { kind: 'float', property: 'value' },
  OptionalPointResult: { kind: 'point', property: 'point' },
  Vector4Result: { kind: 'model', property: 'value', raw: 'Vector4' },
  Matrix4Result: { kind: 'model', property: 'value', raw: 'Matrix4' },
  QuaternionResult: { kind: 'model', property: 'value', raw: 'Quaternion' },
  Box2Result: { kind: 'model', property: 'value', raw: 'Box2' },
  RgbaColorResult: { kind: 'model', property: 'value', raw: 'RgbaColor' },
  HelperResult: { kind: 'unknown', property: 'value' },
  LayerHandle: { kind: 'layer', property: 'layer' },
  GroupFlushResult: { kind: 'int', property: 'removed' },
  GroupDiscardResult: { kind: 'int', property: 'layerCount' },
  ImportOsbResult: { kind: 'int', property: 'spriteCount' },
};

/** Whether a Generator operation is a positional object getter (no options model). */
export function isGeneratorObjectGetter(tag: string, op: Operation): boolean {
  return (
    tag === 'Generator' &&
    op.body === 'GeneratorObjectRequest' &&
    op.name.startsWith('get') &&
    op.name !== 'getLayer'
  );
}

export function osbClientResultInfo(tag: string, op: Operation): ResultInfo {
  const layerBound = tag === 'Layer' || tag === 'Group';
  if (tag === 'Generator' && op.name === 'getLayer') return { kind: 'layerClient' };
  if (tag === 'Generator' && op.name === 'getGroup') return { kind: 'groupClient' };
  if (tag === 'Generator' && op.name === 'createGroup') return { kind: 'groupClient' };
  if (layerBound && op.name === 'createSprite') return { kind: 'sprite' };
  if (layerBound && op.name === 'createAnimation') return { kind: 'animation' };
  if (layerBound && op.name === 'createSample') return { kind: 'sample' };
  if (tag === 'Sample' && op.name === 'create') return { kind: 'sample' };
  if (layerBound && op.name === 'createGroup') return { kind: 'groupObject' };
  if (tag === 'Generator' && op.name === 'createAudio') return { kind: 'audioClient' };
  if (!op.result) return { kind: 'void' };
  if (op.resultArray) return { kind: 'raw', raw: op.result, array: true };
  const adapter = resultAdapters[op.result];
  return adapter
    ? {
        kind: adapter.kind,
        property: adapter.property,
        raw: adapter.raw,
        nullable: adapter.nullable,
      }
    : { kind: 'raw', raw: op.result };
}

export function jsdoc(text: string | undefined, indent = ''): string {
  if (!text) return '';
  const lines = text.split('\n').map(line => `${indent} * ${line}`.trimEnd());
  return `${indent}/**\n${lines.join('\n')}\n${indent} */\n`;
}

/** The osbClient option type for a request schema. */
export function allRequestProperties(
  source: string,
  contract: Contract
): { name: string; property: any; required: boolean }[] {
  const schema = contract.schemas[source];
  const required = new Set<string>(schema?.required ?? []);
  return Object.entries<any>(schema?.properties ?? {})
    .map(([name, property]) => ({ name, property, required: required.has(name) }))
    .sort((a, b) => a.name.localeCompare(b.name));
}

export function optionFor(contract: Contract, op: Operation): OptionModel | undefined {
  return op.body ? contract.options.get(op.body) : undefined;
}

/** Empty request schemas are not emitted as generated model classes. */
export function requestModelGenerated(contract: Contract, source: string): boolean {
  return Object.keys(contract.schemas[source]?.properties ?? {}).length > 0;
}

/** The short summary shown above an osbClient accessor. */
export function operationSummary(tag: string, op: Operation, option?: OptionModel): string {
  return op.description || option?.description || `Calls the ${tag}.${op.name} bridge operation.`;
}

/** The description of one positional parameter. */
export function parameterDescription(property: OptionProperty): string {
  return property.description || `The \`${property.name}\` value.`;
}

/** The description of the `<X>Options` parameter. */
export function optionsDescription(option: OptionModel): string {
  return option.description || 'The request options.';
}

/** The friendly positional order for the most-used options. */
const preferredOrder: Record<string, string[]> = {
  LayerHandleRequest: ['name', 'osbLayer'],
  Node2dCreateRequest: ['layer', 'name'],
  Node3dCreateRequest: ['layer', 'name'],
  Scene2dCreateNodeRequest: ['layer', 'name'],
  Line2dCreateRequest: ['texturePath', 'bitmapSize', 'origin', 'name'],
  Triangle2dCreateRequest: ['texturePath', 'bitmapSize', 'origin', 'name'],
  CreateSpriteRequest: ['path', 'origin', 'position', 'layer'],
  CreateAnimationRequest: [
    'path',
    'frames',
    'frameDelay',
    'loopType',
    'origin',
    'position',
    'layer',
  ],
  CreateSampleRequest: ['path', 'time', 'volume', 'layer'],
  CommandRequest: ['kind', 'startTime', 'endTime', 'easing', 'start', 'end', 'parameter'],
  GroupCommandRequest: ['kind', 'startTime', 'endTime', 'easing', 'start', 'end', 'parameter'],
  ArcRequest: ['center', 'radius', 'startAngle', 'sweepAngle', 'count'],
  EllipseRequest: ['center', 'radiusX', 'radiusY', 'count'],
  EasingValueRequest: ['easing', 't', 'cubicBezier'],
  GetFftRequest: ['time', 'magnitudes', 'cutoff', 'easing'],
  EncodeVideoRequest: ['inputPattern', 'output', 'fps', 'codec', 'crf'],
  GetOriginVectorRequest: ['origin', 'width', 'height'],
  InScreenBoundsRequest: ['position', 'size', 'rotation', 'origin'],
  RenderShapesRequest: ['width', 'height', 'shapes', 'output', 'background'],
  StartLoopGroupRequest: ['startTime', 'count'],
  StartTriggerGroupRequest: ['name', 'startTime', 'endTime', 'group'],
  MathClampRequest: ['value', 'min', 'max'],
  MathClamp01Request: ['value'],
  MathLerpRequest: ['a', 'b', 't'],
  MathMapRangeRequest: ['value', 'inMin', 'inMax', 'outMin', 'outMax'],
  MathSmoothstepRequest: ['edge0', 'edge1', 'x'],
  MathDegreesRequest: ['radians'],
  MathRadiansRequest: ['degrees'],
  MathRoundToRequest: ['value', 'digits'],
  MathSignRequest: ['value'],
  MathHypotRequest: ['a', 'b'],
  MathMinRequest: ['a', 'b'],
  MathMaxRequest: ['a', 'b'],
  MathPowRequest: ['a', 'b'],
  MathAbsRequest: ['value'],
  MathFloorRequest: ['value'],
  MathCeilRequest: ['value'],
  MathRoundRequest: ['value'],
  MathSqrtRequest: ['value'],
  MathTruncRequest: ['value'],
  MathSinRequest: ['value'],
  MathCosRequest: ['value'],
  MathTanRequest: ['value'],
  MathAsinRequest: ['value'],
  MathAcosRequest: ['value'],
  MathAtanRequest: ['value'],
  MathExpRequest: ['value'],
  MathLogRequest: ['value'],
  MathLog10Request: ['value'],
  MathLog2Request: ['value'],
  MathAtan2Request: ['y', 'x'],
  MathVec2AddRequest: ['a', 'b'],
  MathVec2SubtractRequest: ['a', 'b'],
  MathVec2MultiplyRequest: ['a', 'b'],
  MathVec2ScaleRequest: ['value', 'factor'],
  MathVec2DotRequest: ['a', 'b'],
  MathVec2LengthRequest: ['value'],
  MathVec2LengthSquaredRequest: ['value'],
  MathVec2NormalizeRequest: ['value'],
  MathVec2DistanceRequest: ['a', 'b'],
  MathVec2LerpRequest: ['a', 'b', 't'],
  MathVec2PerpendicularRequest: ['value'],
  MathVec2NegateRequest: ['value'],
  MathVec2MinRequest: ['a', 'b'],
  MathVec2MaxRequest: ['a', 'b'],
  MathVec2ReflectRequest: ['vector', 'normal'],
  MathVec3AddRequest: ['a', 'b'],
  MathVec3SubtractRequest: ['a', 'b'],
  MathVec3MultiplyRequest: ['a', 'b'],
  MathVec3ScaleRequest: ['value', 'factor'],
  MathVec3DotRequest: ['a', 'b'],
  MathVec3CrossRequest: ['a', 'b'],
  MathVec3LengthRequest: ['value'],
  MathVec3NormalizeRequest: ['value'],
  MathVec3LerpRequest: ['a', 'b', 't'],
  MathVec3NegateRequest: ['value'],
  MathVec3XyRequest: ['value'],
  MathVec4AddRequest: ['a', 'b'],
  MathVec4SubtractRequest: ['a', 'b'],
  MathVec4ScaleRequest: ['value', 'factor'],
  MathVec4DotRequest: ['a', 'b'],
  MathVec4LengthRequest: ['value'],
  MathVec4NormalizeRequest: ['value'],
  MathMatrixIdentityRequest: [],
  MathMatrixMultiplyRequest: ['a', 'b'],
  MathMatrixTransposeRequest: ['value'],
  MathMatrixDeterminantRequest: ['value'],
  MathMatrixTranslationRequest: ['translation'],
  MathMatrixScaleRequest: ['scale'],
  MathMatrixRotationXRequest: ['angle'],
  MathMatrixRotationYRequest: ['angle'],
  MathMatrixRotationZRequest: ['angle'],
  MathMatrixFromEulerRequest: ['x', 'y', 'z'],
  MathMatrixFromQuaternionRequest: ['quaternion'],
  MathMatrixTransformPointRequest: ['matrix', 'point'],
  MathMatrixTransformVectorRequest: ['matrix', 'vector'],
  MathMatrixLookAtRequest: ['eye', 'target', 'up'],
  MathMatrixPerspectiveRequest: ['fovY', 'aspect', 'near', 'far'],
  MathMatrixOrthographicRequest: ['left', 'right', 'bottom', 'top', 'near', 'far'],
  MathQuaternionIdentityRequest: [],
  MathQuaternionFromAxisAngleRequest: ['axis', 'angle'],
  MathQuaternionFromEulerRequest: ['x', 'y', 'z'],
  MathQuaternionLengthRequest: ['quaternion'],
  MathQuaternionNormalizeRequest: ['quaternion'],
  MathQuaternionToMatrixRequest: ['quaternion'],
  MathQuaternionConjugateRequest: ['quaternion'],
  MathQuaternionDotRequest: ['a', 'b'],
  MathQuaternionMultiplyRequest: ['a', 'b'],
  MathQuaternionRotateVectorRequest: ['quaternion', 'vector'],
  MathQuaternionSlerpRequest: ['a', 'b', 't'],
  MathBoxCenterRequest: ['box'],
  MathBoxSizeRequest: ['box'],
  MathBoxContainsRequest: ['box', 'point'],
  MathBoxFromCenterSizeRequest: ['center', 'size'],
  MathColorFromHslRequest: ['hsl'],
  MathColorFromHsbRequest: ['hue', 'saturation', 'brightness', 'alpha'],
  MathColorToHslRequest: ['color'],
  MathColorLerpRequest: ['a', 'b', 't'],
  MathColorMultiplyRgbRequest: ['color', 'factor'],
  MathColorToRgba8Request: ['color'],
  MathColorNamedRequest: ['name'],
};

/** Properties in the order used by the positional convenience overload. */
export function orderedProperties(option: OptionModel): OptionProperty[] {
  const preferred = preferredOrder[option.source] ?? [];
  const byName = new Map(option.properties.map(property => [property.name, property]));
  const ordered = preferred.flatMap(name => {
    const property = byName.get(name);
    return property ? [property] : [];
  });
  const remaining = option.properties
    .filter(property => !preferred.includes(property.name))
    .sort((a, b) => Number(b.required) - Number(a.required) || a.name.localeCompare(b.name));
  return [...ordered, ...remaining].sort((a, b) => Number(b.required) - Number(a.required));
}
