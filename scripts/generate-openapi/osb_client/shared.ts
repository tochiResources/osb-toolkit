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
  'Engine',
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
  'Animation2d',
  'Animation3d',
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
 * The runtime value classes (beatmaps, scenes, cameras, nodes and sprite
 * leaves) are concrete superset clients: they can be initialized directly or
 * obtained from the overloaded `Generator` factories.
 */
export const runtimeValueTags = new Set([
  'Beatmap',
  'ControlPoint',
  'World',
  'Object2d',
  'Object3d',
  'Node2d',
  'Node3d',
  'Sprite2d',
  'Sprite3d',
  'Line2d',
  'Line3d',
  'Triangle2d',
  'Triangle3d',
  'Mesh2d',
  'Mesh3d',
  'Animation2d',
  'Animation3d',
  'Camera2d',
  'Camera3d',
  'Scene2d',
  'Scene3d',
]);

/** Whether a tag is an explicitly initializable runtime value client. */
export function isValueTag(tag: string): boolean {
  return runtimeValueTags.has(tag);
}

/**
 * The wire model backing a runtime value class. The 3D sprite/line/triangle/
 * mesh classes share the unified `Node3d` wire model.
 */
export function valueModelName(tag: string): string {
  switch (tag) {
    case 'Sprite2d':
    case 'Line2d':
    case 'Triangle2d':
    case 'Mesh2d':
    case 'Animation2d':
      return 'Object2d';
    case 'Sprite3d':
    case 'Line3d':
    case 'Triangle3d':
    case 'Mesh3d':
    case 'Animation3d':
      return 'Node3d';
    default:
      return tag;
  }
}

/** Whether a public runtime superset is concrete (initializable). */
export function isConcreteRuntimeTag(tag: string): boolean {
  return tag === 'Generator' || runtimeValueTags.has(tag);
}

/**
 * The tag's bound value property name inside generated request models.
 * Runtime value clients inject their bound model under this property.
 */
export function valueBindingProperty(tag: string): string | undefined {
  switch (tag) {
    case 'Beatmap':
      return 'beatmap';
    case 'ControlPoint':
      return 'controlPoint';
    case 'Camera2d':
    case 'Camera3d':
      return 'camera';
    case 'Scene2d':
    case 'Scene3d':
      return 'scene';
    case 'World':
      return 'world';
    case 'Object2d':
    case 'Object3d':
    case 'Node2d':
    case 'Node3d':
    case 'Sprite2d':
    case 'Sprite3d':
    case 'Line2d':
    case 'Line3d':
    case 'Triangle2d':
    case 'Triangle3d':
    case 'Mesh2d':
    case 'Mesh3d':
    case 'Animation2d':
    case 'Animation3d':
      return 'object';
    default:
      return undefined;
  }
}

/** The named model schema referenced by a property, including nullable wrappers. */
function propertyRefName(schema: any): string | undefined {
  if (!schema || typeof schema !== 'object') return undefined;
  if (schema.$ref) return refName(schema);
  for (const part of [...(schema.oneOf ?? []), ...(schema.anyOf ?? []), ...(schema.allOf ?? [])]) {
    const ref = propertyRefName(part);
    if (ref) return ref;
  }
  return undefined;
}

/** Whether a request property's schema can carry the bound value model for `tag`. */
function bindingAcceptsProperty(tag: string, property: any): boolean {
  if (!runtimeValueTags.has(tag)) return false;
  const ref = propertyRefName(property);
  if (!ref) return true;
  const model = valueModelName(tag);
  if (ref === model) return true;
  const twoD = [
    'Object2d',
    'Node2d',
    'Sprite2d',
    'Line2d',
    'Triangle2d',
    'Mesh2d',
    'Animation2d',
    'Camera2d',
    'Scene2d',
  ];
  const threeD = [
    'Object3d',
    'Node3d',
    'Sprite3d',
    'Line3d',
    'Triangle3d',
    'Mesh3d',
    'Animation3d',
    'Camera3d',
    'Scene3d',
  ];
  if (twoD.includes(tag) && ['Object2d', 'Node2d'].includes(ref)) return true;
  if (threeD.includes(tag) && ['Object3d', 'Node3d'].includes(ref)) return true;
  if (tag === 'Scene2d' && ref === 'Scene2d') return true;
  if (tag === 'Scene3d' && ref === 'Scene3d') return true;
  if (tag === 'Camera2d' && ref === 'Camera2d') return true;
  if (tag === 'Camera3d' && ref === 'Camera3d') return true;
  return false;
}

/** The property in a request schema that carries a bound runtime value. */
export function valueRequestBindingForProps(
  tag: string,
  schemaProps: string[],
  schemaProperties?: Record<string, any>
): string | undefined {
  let candidates: string[];
  if (tag === 'Object2d') candidates = ['object', 'node', 'child'];
  else if (tag === 'Object3d') candidates = ['object', 'node', 'child3d'];
  else if (tag === 'Scene2d') candidates = ['scene', 'scene2d', 'object', 'node'];
  else if (tag === 'Scene3d') candidates = ['scene3d', 'scene', 'object', 'node'];
  else {
    const binding = valueBindingProperty(tag);
    candidates = [
      ...(binding ? [binding] : []),
      'object',
      'node',
      'camera',
      'beatmap',
      'controlPoint',
      'world',
      'scene',
      'scene3d',
    ];
  }
  return candidates.find(
    name =>
      schemaProps.includes(name) &&
      (!schemaProperties || bindingAcceptsProperty(tag, schemaProperties[name]))
  );
}

/** The property in a request schema that carries a bound runtime value. */
export function valueRequestBinding(
  tag: string,
  source: string,
  contract: Contract
): string | undefined {
  const properties = contract.schemas[source]?.properties ?? {};
  return valueRequestBindingForProps(tag, Object.keys(properties), properties);
}

/** All request properties filtered out of generated options as bound targets. */
export function valueBindingKeys(source: string, contract: Contract): Set<string> {
  const properties = contract.schemas[source]?.properties ?? {};
  const schemaProps = Object.keys(properties);
  const keys = new Set<string>();
  for (const operations of contract.operations.values()) {
    for (const op of operations) {
      if (op.body !== source || !runtimeValueTags.has(op.tag)) continue;
      const binding = valueRequestBindingForProps(op.tag, schemaProps, properties);
      if (binding) keys.add(binding);
    }
  }
  return keys;
}

/** The runtime value tag produced by a Generator factory operation, if any. */
export function generatorValueFactoryTag(op: Operation): string | undefined {
  if (op.tag !== 'Generator' || op.name === 'getCamera') return undefined;
  const map: Record<string, string> = {
    createBeatmap: 'Beatmap',
    getBeatmap: 'Beatmap',
    createControlPoint: 'ControlPoint',
    getControlPoint: 'ControlPoint',
    createObject2d: 'Object2d',
    getObject2d: 'Object2d',
    createObject3d: 'Object3d',
    getObject3d: 'Object3d',
    createNode2d: 'Node2d',
    getNode2d: 'Node2d',
    getNode: 'Node3d',
    createNode3d: 'Node3d',
    getNode3d: 'Node3d',
    createSprite2d: 'Sprite2d',
    getSprite2d: 'Sprite2d',
    createSprite3d: 'Sprite3d',
    getSprite3d: 'Sprite3d',
    createLine2d: 'Line2d',
    getLine2d: 'Line2d',
    createLine3d: 'Line3d',
    getLine3d: 'Line3d',
    createLine3dEx: 'Line3d',
    createTriangle2d: 'Triangle2d',
    getTriangle2d: 'Triangle2d',
    createTriangle3d: 'Triangle3d',
    getTriangle3d: 'Triangle3d',
    createMesh2d: 'Mesh2d',
    getMesh2d: 'Mesh2d',
    createMesh3d: 'Mesh3d',
    getMesh3d: 'Mesh3d',
    createAnimation2d: 'Animation2d',
    getAnimation2d: 'Animation2d',
    createAnimation3d: 'Animation3d',
    getAnimation3d: 'Animation3d',
    createCamera2d: 'Camera2d',
    getCamera2d: 'Camera2d',
    createCamera3d: 'Camera3d',
    getCamera3d: 'Camera3d',
    getCamera: 'Camera3d',
    createScene2d: 'Scene2d',
    getScene: 'Scene2d',
    createScene3d: 'Scene3d',
    createWorld: 'World',
    getWorld: 'World',
  };
  return map[op.name];
}

/** The runtime value tag produced by a Scene factory operation, if any. */
export function sceneValueFactoryTag(op: Operation): string | undefined {
  if (op.tag !== 'Scene2d' && op.tag !== 'Scene3d') return undefined;
  const suffix = op.tag === 'Scene2d' ? '2d' : '3d';
  const map: Record<string, string> = {
    createCamera2d: 'Camera2d',
    getCamera2d: 'Camera2d',
    createCamera3d: 'Camera3d',
    getCamera3d: 'Camera3d',
    createNode: `Node${suffix}`,
    getNode: `Node${suffix}`,
    createSprite: `Sprite${suffix}`,
    getSprite: `Sprite${suffix}`,
    createLine: `Line${suffix}`,
    getLine: `Line${suffix}`,
    createTriangle: `Triangle${suffix}`,
    getTriangle: `Triangle${suffix}`,
    createMesh: `Mesh${suffix}`,
    getMesh: `Mesh${suffix}`,
    createAnimation: `Animation${suffix}`,
    getAnimation: `Animation${suffix}`,
  };
  return map[op.name];
}

/** Any runtime value tag produced by a factory-like operation. */
export function valueFactoryTag(tag: string, op: Operation): string | undefined {
  return generatorValueFactoryTag(op) ?? sceneValueFactoryTag(op);
}

/** Whether `getCamera` returns the 2D-or-3D camera union wrapper. */
export function isSceneCameraLookup(tag: string, op: Operation): boolean {
  return (tag === 'Generator' || tag === 'Scene2d' || tag === 'Scene3d') && op.name === 'getCamera';
}

/**
 * The runtime value tag of an operation result that should be wrapped back
 * into a runtime client, if any.
 */
export function valueResultTag(tag: string, op: Operation): string | undefined {
  if (isSceneCameraLookup(tag, op)) return undefined;
  const factory = valueFactoryTag(tag, op);
  if (factory) return factory;
  if (runtimeValueTags.has(tag) && op.result && runtimeValueTags.has(op.result)) {
    return op.result;
  }
  return undefined;
}

/**
 * Stateless synthetic classes that do not own contract operations. Every
 * scene-object class now owns contract operations, so this list stays empty
 * while keeping the shared generator contract.
 */
export const syntheticClientTags = [] as const;

/**
 * The inheritance tree for generated scene-object clients.
 * Every class in the tree is emitted with the same base/superset split and
 * inherits methods, overrides and class status from its parent.
 */
export const clientParent: Record<string, string | undefined> = {
  Object2d: undefined,
  Node2d: 'Object2d',
  Sprite2d: 'Node2d',
  Line2d: 'Sprite2d',
  Triangle2d: 'Sprite2d',
  Mesh2d: 'Sprite2d',
  Camera2d: 'Node2d',
  Scene2d: 'Object2d',
  Object3d: undefined,
  Node3d: 'Object3d',
  Sprite3d: 'Node3d',
  Line3d: 'Sprite3d',
  Triangle3d: 'Sprite3d',
  Mesh3d: 'Sprite3d',
  Animation2d: 'Sprite2d',
  Animation3d: 'Sprite3d',
  Camera3d: 'Node3d',
  Scene3d: 'Object3d',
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

/** Whether an operation has the same wire signature as another operation. */
function sameOperationSignature(a: Operation, b: Operation): boolean {
  return (
    a.name === b.name &&
    a.body === b.body &&
    a.result === b.result &&
    Boolean(a.resultArray) === Boolean(b.resultArray)
  );
}

/** The nearest generated ancestor that declares the same operation without overriding it. */
export function inheritedOperationOwner(
  contract: Contract,
  tag: string,
  name: string
): string | undefined {
  const operation = (contract.operations.get(tag) ?? []).find(entry => entry.name === name);
  if (!operation) return undefined;
  for (const ancestor of ancestorsOf(tag)) {
    const match = (contract.operations.get(ancestor) ?? []).find(entry =>
      sameOperationSignature(operation, entry)
    );
    if (!match) continue;
    const parentOwner = inheritedOperationOwner(contract, ancestor, name);
    if (parentOwner) {
      const parentMatch = (contract.operations.get(parentOwner) ?? []).find(entry =>
        sameOperationSignature(operation, entry)
      );
      if (parentMatch) return parentOwner;
    }
    return ancestor;
  }
  return undefined;
}

/** The operations a class declares itself (unchanged inherited ones are omitted; overrides stay). */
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

const valueBindingNames = new Set([
  'object',
  'node',
  'child',
  'child3d',
  'scene',
  'scene2d',
  'scene3d',
  'camera',
  'beatmap',
  'controlPoint',
  'world',
]);

export function readContract(): Contract {
  const spec = JSON.parse(readFileSync(specPath, 'utf8'));
  const schemaNames = new Set(Object.keys(spec.components.schemas));
  const requestTags = new Map<string, Set<string>>();
  for (const item of Object.values<any>(spec.paths ?? {})) {
    for (const op of Object.values<any>(item)) {
      if (!op?.operationId || !op.tags?.length) continue;
      const body = refName(op.requestBody?.content?.['application/json']?.schema);
      if (!body) continue;
      const tags = requestTags.get(body) ?? new Set<string>();
      tags.add(op.tags[0] as string);
      requestTags.set(body, tags);
    }
  }
  const options = new Map<string, OptionModel>();
  for (const [source, schema] of Object.entries<any>(spec.components.schemas)) {
    if (!source.endsWith('Request')) continue;
    // Generator lookup operations expose positional index/name helpers rather than
    // a generated Options type; the request model remains available for the API layer.
    if (source === 'GeneratorObjectRequest') continue;
    const required = new Set<string>(schema.required ?? []);
    const schemaProps = Object.keys(schema.properties ?? {});
    const boundKeys = new Set<string>();
    for (const tag of requestTags.get(source) ?? []) {
      if (!runtimeValueTags.has(tag)) continue;
      const binding = valueRequestBindingForProps(tag, schemaProps, schema.properties);
      if (binding) boundKeys.add(binding);
    }
    const properties = Object.entries<any>(schema.properties ?? {})
      .filter(([name, property]) => !isBindingProperty(name, property) && !boundKeys.has(name))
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
  | 'raw'
  | 'valueClient'
  | 'sceneCameraClient';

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
  if (isSceneCameraLookup(tag, op)) return { kind: 'sceneCameraClient' };
  const factoryValue = valueFactoryTag(tag, op);
  if (factoryValue) return { kind: 'valueClient', raw: factoryValue };
  const valueResult = valueResultTag(tag, op);
  if (valueResult) return { kind: 'valueClient', raw: valueResult };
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
    .sort((a, b) => (a.name < b.name ? -1 : a.name > b.name ? 1 : 0));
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
  CommandRequest: ['kind', 'easing', 'startTime', 'endTime', 'start', 'end', 'parameter'],
  GroupCommandRequest: ['kind', 'easing', 'startTime', 'endTime', 'start', 'end', 'parameter'],
  Node2dCommandRequest: ['easing', 'startTime', 'endTime', 'start', 'end', 'parameter', 'kind'],
  Node3dCommandRequest: ['easing', 'startTime', 'endTime', 'start', 'end', 'parameter', 'kind'],
  Node2dScalarCommandRequest: ['easing', 'startTime', 'endTime', 'start', 'end'],
  Node2dVectorCommandRequest: ['easing', 'startTime', 'endTime', 'start', 'end'],
  Node2dParameterCommandRequest: ['easing', 'startTime', 'endTime', 'parameter', 'start', 'end'],
  Node3dScalarCommandRequest: ['easing', 'startTime', 'endTime', 'start', 'end'],
  Node3dVectorCommandRequest: ['easing', 'startTime', 'endTime', 'start', 'end'],
  Node3dParameterCommandRequest: ['easing', 'startTime', 'endTime', 'parameter', 'start', 'end'],
  Node2dOrientationRequest: ['easing', 'startTime', 'endTime', 'start', 'end', 'lockedAxes'],
  Node3dOrientationRequest: ['easing', 'startTime', 'endTime', 'start', 'end', 'lockedAxes'],
  Object2dFadeRequest: ['easing', 'startTime', 'endTime', 'start', 'end', 'opacity'],
  Object3dFadeRequest: ['easing', 'startTime', 'endTime', 'start', 'end', 'opacity'],
  Object2dColorRequest: ['easing', 'startTime', 'endTime', 'start', 'end', 'color'],
  Object3dColorRequest: ['easing', 'startTime', 'endTime', 'start', 'end', 'color'],
  Object2dAdditiveRequest: ['easing', 'startTime', 'endTime', 'additive'],
  Object3dAdditiveRequest: ['easing', 'startTime', 'endTime', 'additive'],
  ArcRequest: ['center', 'radius', 'startAngle', 'sweepAngle', 'count'],
  EllipseRequest: ['center', 'radiusX', 'radiusY', 'count'],
  EasingValueRequest: ['easing', 't'],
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
