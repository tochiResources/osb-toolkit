import { mkdirSync, readFileSync, readdirSync, rmSync } from 'node:fs';
import { join } from 'node:path';

import { root, specPath } from '../shared';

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
    'Vector2',
    'Vector3',
    'Vector4',
    'Matrix4',
    'Quaternion',
    'Box2',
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
    'Layer2d',
    'Layer3d',
    'EffectLayer',
    'EffectLayer2d',
    'EffectLayer3d',
    'World2d',
    'World3d',
    'StoryboardObjectGenerator',
    'StoryboardObjectScene2d',
    'StoryboardObjectScene3d',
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
    'Layer2d',
    'Layer3d',
    'EffectLayer2d',
    'EffectLayer3d',
    'World2d',
    'World3d',
    'StoryboardObjectGenerator',
    'StoryboardObjectScene2d',
    'StoryboardObjectScene3d',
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
        case 'World2d':
        case 'World3d':
        case 'StoryboardObjectGenerator':
            return 'World';
        case 'StoryboardObjectScene2d':
            return 'Scene2d';
        case 'StoryboardObjectScene3d':
            return 'Scene3d';
        case 'EffectLayer2d':
            return 'Layer2d';
        case 'EffectLayer3d':
            return 'Layer3d';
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
        case 'World2d':
        case 'World3d':
            return 'world';
        case 'Layer2d':
        case 'Layer3d':
        case 'EffectLayer2d':
        case 'EffectLayer3d':
            return 'layer';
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
    for (const part of [
        ...(schema.oneOf ?? []),
        ...(schema.anyOf ?? []),
        ...(schema.allOf ?? []),
    ]) {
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
        createCamera2d: 'Camera2d',
        getCamera2d: 'Camera2d',
        createCamera3d: 'Camera3d',
        getCamera3d: 'Camera3d',
        getCamera: 'Camera3d',
        createScene2d: 'Scene2d',
        getScene: 'Scene2d',
        createScene3d: 'Scene3d',
        createWorld: 'World',
        createWorld2d: 'World2d',
        createWorld3d: 'World3d',
        getLayer2d: 'Layer2d',
        getLayer3d: 'Layer3d',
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

/** The runtime value tag produced by a `Layer2d`/`Layer3d` object factory, if any. */
export function layerValueFactoryTag(op: Operation): string | undefined {
    if (op.tag !== 'Layer2d' && op.tag !== 'Layer3d') return undefined;
    const suffix = op.tag === 'Layer2d' ? '2d' : '3d';
    // A text or gameplay presentation is a node holding one sprite child per unit/part.
    if (
        op.name === 'createText' ||
        op.name === 'createGameplayHitobjects2d' ||
        op.name === 'createGameplayHitobjects3d' ||
        op.name === 'createGameplayCursor2d' ||
        op.name === 'createGameplayCursor3d' ||
        op.name === 'createGameplaySpinners2d' ||
        op.name === 'createGameplaySpinners3d'
    )
        return `Node${suffix}`;
    const match = /^(?:create|get)(Sprite|Animation|Line|LineEx|Triangle|Mesh)$/.exec(op.name);
    if (!match) return undefined;
    const kind = match[1] === 'LineEx' ? 'Line' : match[1];
    return `${kind}${suffix}`;
}

/** The axis-specific world class produced by `World2d.create` / `World3d.create`. */
function worldValueFactoryTag(op: Operation): string | undefined {
    return (op.tag === 'World2d' || op.tag === 'World3d') && op.name === 'create'
        ? op.tag
        : undefined;
}

/** Any runtime value tag produced by a factory-like operation. */
export function valueFactoryTag(tag: string, op: Operation): string | undefined {
    return (
        generatorValueFactoryTag(op) ??
        sceneValueFactoryTag(op) ??
        layerValueFactoryTag(op) ??
        worldValueFactoryTag(op)
    );
}

/** Whether `getCamera` returns the 2D-or-3D camera union wrapper. */
export function isSceneCameraLookup(tag: string, op: Operation): boolean {
    return (
        (tag === 'Generator' || tag === 'Scene2d' || tag === 'Scene3d') && op.name === 'getCamera'
    );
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
    StoryboardObjectScene2d: 'Object2d',
    Scene2d: 'StoryboardObjectScene2d',
    Object3d: undefined,
    Node3d: 'Object3d',
    Sprite3d: 'Node3d',
    Line3d: 'Sprite3d',
    Triangle3d: 'Sprite3d',
    Mesh3d: 'Sprite3d',
    Animation2d: 'Sprite2d',
    Animation3d: 'Sprite3d',
    Camera3d: 'Node3d',
    StoryboardObjectScene3d: 'Object3d',
    Scene3d: 'StoryboardObjectScene3d',
    StoryboardObjectGenerator: undefined,
    World: 'StoryboardObjectGenerator',
    World2d: 'World',
    World3d: 'World',
    Layer2d: undefined,
    Layer3d: undefined,
    EffectLayer: 'Layer',
    EffectLayer2d: 'Layer2d',
    EffectLayer3d: 'Layer3d',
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
        Boolean(a.resultArray) === Boolean(b.resultArray) &&
        valueFactoryTag(a.tag, a) === valueFactoryTag(b.tag, b)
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
    if (name === 'layerHandle') return true;
    // Runtime handles are numeric; a `sprite`/`sample` model (e.g. `Mask.sprite`) is an option.
    const numeric = schema?.type === 'integer' || schema?.type === 'number';
    return (name === 'sprite' || name === 'sample' || name === 'layer') && numeric;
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
        property?.description ??
        property?.oneOf?.find((part: any) => part.type !== 'null')?.description
    );
}

/**
 * Resolves `allOf` composition (Rust `#[serde(flatten)]`) into a schema with the
 * merged `properties`/`required` of every part. The `allOf` list is kept so
 * emitters can still detect the parent model; `x-osbtk-parent` names it.
 */
function flattenAllOf(schemas: Record<string, any>): void {
    const resolved = new Map<string, any>();
    const resolve = (name: string): any => {
        const cached = resolved.get(name);
        if (cached) return cached;
        const schema = schemas[name];
        if (!schema || !Array.isArray(schema.allOf)) return schema;
        const properties: Record<string, any> = {};
        const required: string[] = [];
        let parent: string | undefined;
        for (const part of schema.allOf) {
            const ref = refName(part);
            const base = ref ? resolve(ref) : part;
            if (ref && !parent) parent = ref;
            Object.assign(properties, base?.properties ?? {});
            required.push(...(base?.required ?? []));
        }
        Object.assign(properties, schema.properties ?? {});
        required.push(...(schema.required ?? []));
        const merged = {
            ...schema,
            type: schema.type ?? 'object',
            properties,
            required: [...new Set(required)],
            ...(parent ? { 'x-osbtk-parent': parent } : {}),
        };
        resolved.set(name, merged);
        return merged;
    };
    for (const name of Object.keys(schemas)) schemas[name] = resolve(name);
}

export function readContract(): Contract {
    const spec = JSON.parse(readFileSync(specPath, 'utf8'));
    flattenAllOf(spec.components.schemas);
    for (const [name, schema] of Object.entries<any>(spec.components.schemas)) {
        if (schema?.['x-osbtk-parent']) schemaParents.set(name, schema['x-osbtk-parent']);
        if (schema?.required) schemaRequired.set(name, schema.required);
    }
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
            .filter(
                ([name, property]) => !isBindingProperty(name, property) && !boundKeys.has(name)
            )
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
    return {
        operations: readOperations(spec),
        options,
        schemas: spec.components.schemas,
        constants,
    };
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
    | 'sceneCameraClient'
    | 'effectLayerClient';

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
    const layerBound = tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer';
    if (isSceneCameraLookup(tag, op)) return { kind: 'sceneCameraClient' };
    if (tag === 'StoryboardObjectGenerator') {
        if (op.name === 'createEffectLayer' || op.name === 'getEffectLayer') {
            return { kind: 'effectLayerClient' };
        }
        if (op.name === 'createEffectLayer2d' || op.name === 'getEffectLayer2d') {
            return { kind: 'valueClient', raw: 'EffectLayer2d' };
        }
        if (op.name === 'createEffectLayer3d' || op.name === 'getEffectLayer3d') {
            return { kind: 'valueClient', raw: 'EffectLayer3d' };
        }
    }
    const factoryValue = valueFactoryTag(tag, op);
    if (factoryValue) return { kind: 'valueClient', raw: factoryValue };
    const valueResult = valueResultTag(tag, op);
    if (valueResult) return { kind: 'valueClient', raw: valueResult };
    if (tag === 'Generator' && op.name === 'getLayer') return { kind: 'layerClient' };
    if (tag === 'Generator' && op.name === 'getGroup') return { kind: 'groupClient' };
    if (tag === 'Generator' && op.name === 'createGroup') return { kind: 'groupClient' };
    if (layerBound && (op.name === 'createSprite' || op.name === 'getSprite'))
        return { kind: 'sprite' };
    if (layerBound && (op.name === 'createAnimation' || op.name === 'getAnimation'))
        return { kind: 'animation' };
    if (layerBound && (op.name === 'createSample' || op.name === 'getSample'))
        return { kind: 'sample' };
    if (tag === 'Sample' && op.name === 'create') return { kind: 'sample' };
    // A created text or gameplay presentation is a group of sprites: callers get the group object back.
    if (
        layerBound &&
        (op.name === 'createGroup' ||
            op.name === 'createText' ||
            op.name === 'createGameplayHitobjects' ||
            op.name === 'createGameplayCursor' ||
            op.name === 'createGameplaySpinners')
    )
        return { kind: 'groupObject' };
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
/**
 * The declaration order of a request's properties the way OpenAPI generators
 * see it: `allOf` parts first (in order, recursively), then the schema's own
 * properties, each part alphabetical.
 */
export function composedPropertyOrder(source: string, contract: Contract): string[] {
    const order: string[] = [];
    const visit = (schema: any): void => {
        if (!schema) return;
        if (Array.isArray(schema.allOf)) {
            for (const part of schema.allOf) {
                const ref = refName(part);
                visit(ref ? contract.schemas[ref] : part);
            }
        }
        for (const name of Object.keys(schema.properties ?? {}).sort()) {
            if (!order.includes(name)) order.push(name);
        }
    };
    visit(contract.schemas[source]);
    return order;
}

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
    SamplingMoveRequest: ['algorithm', 'tolerance', 'timeStep'],
    SamplingMoveXRequest: ['algorithm', 'tolerance', 'timeStep'],
    SamplingMoveYRequest: ['algorithm', 'tolerance', 'timeStep'],
    SamplingScaleRequest: ['algorithm', 'tolerance', 'timeStep'],
    SamplingScaleVecRequest: ['algorithm', 'tolerance', 'timeStep'],
    SamplingRotateRequest: ['algorithm', 'tolerance', 'timeStep'],
    SamplingFadeRequest: ['algorithm', 'tolerance', 'timeStep'],
    SamplingColorRequest: ['algorithm', 'tolerance', 'timeStep'],
    SamplingRequest: ['algorithm', 'timeStep'],
    GeneratorGenerateRequest: ['options'],
    ImportPlanFromAeProjectRequest: ['project', 'options', 'generate'],
    ImportPlanCreateRequest: ['storyboard', 'options'],
    OptimizeReduceCommandsRequest: ['storyboard', 'sampling', 'timeStep'],
    ScriptgenStorybrewRequest: ['storyboard', 'options'],
    ScriptgenAeBrewRequest: ['storyboard', 'options'],
    ScriptgenSdkRequest: ['project', 'language', 'module'],
    InjectOsuEventsRequest: ['osu', 'storyboard', 'layers'],
    SceneGenerateRequest: ['scene', 'options'],
    GenerateOptionsCreateRequest: ['sampling', 'timeStep'],
    CommandOffsetCreateRequest: ['offset', 'kinds'],
    CommandLoopCreateRequest: ['count', 'startTime', 'kinds'],
    GenerateFilterCreateRequest: ['names'],
    EasingIntensityCreateRequest: ['intensity', 'kinds'],
    SpriteConfigureRequest: ['activeSpans'],
    SampleConfigureRequest: ['activeSpans'],
    LayerConfigureRequest: ['activeSpans'],
    LayerTextCreateRequest: ['text', 'position', 'unit', 'style'],
    Layer2dTextCreateRequest: ['text', 'position', 'unit', 'style'],
    Layer3dTextCreateRequest: ['text', 'position', 'unit', 'style'],
    LayerHitobjectsCreateRequest: ['beatmap', 'gameplay', 'mods', 'skinPath', 'directory', 'name'],
    Layer2dHitobjectsCreateRequest: [
        'beatmap',
        'gameplay',
        'mods',
        'skinPath',
        'directory',
        'name',
    ],
    Layer3dHitobjectsCreateRequest: [
        'beatmap',
        'gameplay',
        'mods',
        'skinPath',
        'directory',
        'name',
    ],
    LayerSpinnerCreateRequest: ['beatmap', 'gameplay', 'mods', 'skinPath', 'directory', 'name'],
    Layer2dSpinnerCreateRequest: ['beatmap', 'gameplay', 'mods', 'skinPath', 'directory', 'name'],
    Layer3dSpinnerCreateRequest: ['beatmap', 'gameplay', 'mods', 'skinPath', 'directory', 'name'],
    LayerAutopilotCursorCreateRequest: [
        'beatmap',
        'replayPath',
        'replayMode',
        'gameplay',
        'mods',
        'skinPath',
        'directory',
        'name',
    ],
    Layer2dAutopilotCursorCreateRequest: [
        'beatmap',
        'replayPath',
        'replayMode',
        'gameplay',
        'mods',
        'skinPath',
        'directory',
        'name',
    ],
    Layer3dAutopilotCursorCreateRequest: [
        'beatmap',
        'replayPath',
        'replayMode',
        'gameplay',
        'mods',
        'skinPath',
        'directory',
        'name',
    ],
    TextMeasureRequest: ['text', 'style'],
    TextRenderRequest: ['text', 'output', 'style'],
    TextUnitsRequest: ['text', 'directory', 'unit', 'style'],
    TextStyle: ['size', 'color', 'font'],
    ImageGlowRequest: ['path', 'output', 'radius', 'color'],
    ImageDropShadowRequest: ['path', 'output', 'offsetX', 'offsetY', 'blur', 'color'],
    ImageOutlineRequest: ['path', 'output', 'width', 'color'],
    ImageBevelRequest: ['path', 'output', 'strength', 'highlight', 'shadow'],
    ImageGradientMapRequest: ['path', 'output', 'black', 'white'],
    ImagePatternRequest: ['path', 'output', 'kind', 'size', 'color', 'opacity'],
    ImageAdjustRequest: ['path', 'output', 'amount'],
    ImageFilterRequest: ['path', 'output'],
    ImageResizeRequest: ['path', 'output', 'width', 'height'],
    ImageGlow: ['radius', 'color'],
    ImageDropShadow: ['offsetX', 'offsetY', 'blur', 'color'],
    ImageOutline: ['width', 'color'],
    ImageBevel: ['strength', 'highlight', 'shadow'],
    ImageGradientMap: ['black', 'white'],
    ImagePattern: ['kind', 'size', 'color', 'opacity'],
    ImageColor: ['r', 'g', 'b', 'a'],
    SpriteSwitchTextureRequest: ['time', 'texturePath', 'overlap'],
    HelperRequest: ['name', 'input'],
    LayerHandleRequest: ['name', 'osbLayer'],
    Node2dCreateRequest: ['layer', 'name'],
    Node3dCreateRequest: ['layer', 'name'],
    Scene2dCreateNodeRequest: ['layer', 'name'],
    Line2dCreateRequest: ['texturePath', 'bitmapSize', 'origin', 'name'],
    Triangle2dCreateRequest: ['texturePath', 'bitmapSize', 'origin', 'name'],
    Sprite2dCreateRequest: ['texturePath', 'origin', 'name'],
    Sprite3dCreateRequest: ['texturePath', 'origin', 'name'],
    Mesh2dCreateRequest: ['texturePath', 'origin', 'name'],
    Line3dCreateRequest: ['texturePath', 'bitmapSize', 'origin', 'name'],
    Line3dExCreateRequest: ['texturePath', 'edgeSprite', 'capSprite', 'origin'],
    Triangle3dCreateRequest: ['texturePath', 'bitmapSize', 'origin', 'name'],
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
    Vector2AddRequest: ['a', 'b'],
    Vector2SubtractRequest: ['a', 'b'],
    Vector2MultiplyRequest: ['a', 'b'],
    Vector2ScaleRequest: ['value', 'factor'],
    Vector2DotRequest: ['a', 'b'],
    Vector2LengthRequest: ['value'],
    Vector2LengthSquaredRequest: ['value'],
    Vector2NormalizeRequest: ['value'],
    Vector2DistanceRequest: ['a', 'b'],
    Vector2LerpRequest: ['a', 'b', 't'],
    Vector2PerpendicularRequest: ['value'],
    Vector2NegateRequest: ['value'],
    Vector2MinRequest: ['a', 'b'],
    Vector2MaxRequest: ['a', 'b'],
    Vector2ReflectRequest: ['vector', 'normal'],
    Vector3AddRequest: ['a', 'b'],
    Vector3SubtractRequest: ['a', 'b'],
    Vector3MultiplyRequest: ['a', 'b'],
    Vector3ScaleRequest: ['value', 'factor'],
    Vector3DotRequest: ['a', 'b'],
    Vector3CrossRequest: ['a', 'b'],
    Vector3LengthRequest: ['value'],
    Vector3NormalizeRequest: ['value'],
    Vector3LerpRequest: ['a', 'b', 't'],
    Vector3NegateRequest: ['value'],
    Vector3XyRequest: ['value'],
    Vector4AddRequest: ['a', 'b'],
    Vector4SubtractRequest: ['a', 'b'],
    Vector4ScaleRequest: ['value', 'factor'],
    Vector4DotRequest: ['a', 'b'],
    Vector4LengthRequest: ['value'],
    Vector4NormalizeRequest: ['value'],
    Matrix4IdentityRequest: [],
    Matrix4MultiplyRequest: ['a', 'b'],
    Matrix4TransposeRequest: ['value'],
    Matrix4DeterminantRequest: ['value'],
    Matrix4TranslationRequest: ['translation'],
    Matrix4ScaleRequest: ['scale'],
    Matrix4RotationXRequest: ['angle'],
    Matrix4RotationYRequest: ['angle'],
    Matrix4RotationZRequest: ['angle'],
    Matrix4FromEulerRequest: ['x', 'y', 'z'],
    Matrix4FromQuaternionRequest: ['quaternion'],
    Matrix4TransformPointRequest: ['matrix', 'point'],
    Matrix4TransformVectorRequest: ['matrix', 'vector'],
    Matrix4LookAtRequest: ['eye', 'target', 'up'],
    Matrix4PerspectiveRequest: ['fovY', 'aspect', 'near', 'far'],
    Matrix4OrthographicRequest: ['left', 'right', 'bottom', 'top', 'near', 'far'],
    QuaternionIdentityRequest: [],
    QuaternionFromAxisAngleRequest: ['axis', 'angle'],
    QuaternionFromEulerRequest: ['x', 'y', 'z'],
    QuaternionLengthRequest: ['quaternion'],
    QuaternionNormalizeRequest: ['quaternion'],
    QuaternionToMatrixRequest: ['quaternion'],
    QuaternionConjugateRequest: ['quaternion'],
    QuaternionDotRequest: ['a', 'b'],
    QuaternionMultiplyRequest: ['a', 'b'],
    QuaternionRotateVectorRequest: ['quaternion', 'vector'],
    QuaternionSlerpRequest: ['a', 'b', 't'],
    Box2CenterRequest: ['box'],
    Box2SizeRequest: ['box'],
    Box2ContainsRequest: ['box', 'point'],
    Box2FromCenterSizeRequest: ['center', 'size'],
    ColorFromHslRequest: ['hsl'],
    ColorFromHsbRequest: ['hue', 'saturation', 'brightness', 'alpha'],
    ColorToHslRequest: ['color'],
    ColorLerpRequest: ['a', 'b', 't'],
    ColorMultiplyRgbRequest: ['color', 'factor'],
    ColorToRgba8Request: ['color'],
    ColorNamedRequest: ['name'],
};
/** Catalog parameter order for each generated EffectCraft factory request. */
const effectOrder: Record<string, string[]> = JSON.parse(
    readFileSync(join(root, 'scripts', 'generate-openapi', 'effect-order.json'), 'utf8')
);

/** Properties in the order used by the positional convenience overload. */
/** `allOf` parent of each request schema, filled by `readContract`. */
const schemaParents = new Map<string, string>();
/** Each schema's `required` list, in Rust declaration order (properties are alphabetical). */
const schemaRequired = new Map<string, string[]>();

/** The preferred positional order of a request, inherited from its `allOf` parent. */
function preferredOrderOf(source: string): string[] {
    let current: string | undefined = source;
    while (current) {
        const preferred = preferredOrder[current] ?? effectOrder[current];
        if (preferred) return preferred;
        current = schemaParents.get(current);
    }
    return [];
}

export function orderedProperties(option: OptionModel): OptionProperty[] {
    const preferred = preferredOrderOf(option.source);
    // Required fields keep their declaration order; optional ones stay alphabetical.
    const requiredOrder = schemaRequired.get(option.source) ?? [];
    const declared = (property: OptionProperty): number => {
        const index = requiredOrder.indexOf(property.name);
        return index < 0 ? requiredOrder.length : index;
    };
    const byName = new Map(option.properties.map(property => [property.name, property]));
    const ordered = preferred.flatMap(name => {
        const property = byName.get(name);
        return property ? [property] : [];
    });
    const remaining = option.properties
        .filter(property => !preferred.includes(property.name))
        .sort(
            (a, b) =>
                Number(b.required) - Number(a.required) ||
                declared(a) - declared(b) ||
                a.name.localeCompare(b.name)
        );
    return [...ordered, ...remaining].sort((a, b) => Number(b.required) - Number(a.required));
}

/**
 * A method overload's positional parameters. When `rest` is set the overload ends with an
 * options parameter carrying those remaining (non-positional) fields.
 */
export type OverloadSet = OverloadParam[] & { rest?: OptionProperty[] };

/** One positional parameter of a method overload: its name and the option fields it fills. */
export interface OverloadParam {
    name: string;
    property: OptionProperty;
    fields: string[];
}

/**
 * Request bodies of storyboard commands: typed node commands, the generic `command`
 * operations (sprite, group, node), object fade/color/additive, orientation and the
 * `Command.create*` factories.
 */
const commandRequestPattern =
    /^(?:Node|Object)[23]d(?:Scalar|Vector|Parameter|Toggle)?CommandRequest$|^Object[23]d(?:Fade|Color|Additive)Request$|^Node[23]dOrientationRequest$|^(?:Group)?CommandRequest$|^Command(?:Scalar|Vector|Color|Parameter)?CreateRequest$/;

const commandValueNameTable: Record<string, string> = {
    move: 'position',
    moveX: 'x',
    moveY: 'y',
    moveZ: 'z',
    scale: 'scale',
    scaleVec: 'scale',
    scaleX: 'scaleX',
    scaleY: 'scaleY',
    scaleZ: 'scaleZ',
    rotate: 'rotation',
    rotateX: 'rotationX',
    rotateY: 'rotationY',
    rotateZ: 'rotationZ',
    anchor: 'anchor',
    anchorX: 'anchorX',
    anchorY: 'anchorY',
    anchorZ: 'anchorZ',
    fade: 'fade',
    color: 'color',
    colorHsb: 'color',
    orientation: 'orientation',
};

/**
 * The value parameter names of a storyboard command, following OsbSprite:
 * `moveX(time, x)` / `moveX(startTime, endTime, startX, endX)`.
 */
export function commandValueNames(command: string): { single: string; start: string; end: string } {
    const single = commandValueNameTable[command] ?? 'value';
    const suffix = single.charAt(0).toUpperCase() + single.slice(1);
    return { single, start: `start${suffix}`, end: `end${suffix}` };
}

/** Whether an operation is a storyboard command whose overloads follow OsbSprite. */
export function isCommandOperation(op: Operation): boolean {
    return commandRequestPattern.test(op.body ?? '');
}

/**
 * The positional overloads of a method, shortest first. Storyboard commands follow
 * OsbSprite (`time, value` / `startTime, endTime, start, end` / `easing, ...`) and always
 * take at least a time; every other method gets one overload per prefix of its ordered
 * options, starting at its required fields.
 */
export function overloadSets(op: Operation, option: OptionModel): OverloadSet[] {
    if (isCommandOperation(op)) {
        const byName = new Map(option.properties.map(property => [property.name, property]));
        const param = (name: string, field: string, extra: string[] = []): OverloadParam => {
            const property = byName.get(field);
            if (!property)
                throw new Error(`${op.tag}.${op.name}: command option has no \`${field}\``);
            return { name, property: { ...property, required: true }, fields: [field, ...extra] };
        };
        const time = param('time', 'startTime', ['endTime']);
        const span = [param('startTime', 'startTime'), param('endTime', 'endTime')];
        // Generic `command` operations and `Command.createCommand` take the command kind first.
        const lead = byName.has('kind') ? [param('kind', 'kind')] : [];
        const used = new Set(['kind', 'easing', 'startTime', 'endTime']);
        // Toggles (flipH, flipV, additive) only take a time or a span, like OsbSprite's
        // `Additive(time)` / `Additive(startTime, endTime)`; their other fields stay in options.
        // A parameter command's value is its parameter; a generic command (with a kind)
        // takes start/end values and keeps `parameter` in its options.
        const valueField =
            byName.has('parameter') && !byName.has('kind')
                ? 'parameter'
                : byName.has('start')
                  ? 'start'
                  : null;
        const sets = ((): OverloadSet[] => {
            if (!valueField) return [[time], span];
            const easing = byName.has('easing') ? [param('easing', 'easing')] : [];
            if (valueField !== 'start') {
                // One value for the whole span (parameter, additive): OsbSprite's `Parameter`.
                used.add(valueField);
                const value = param(valueField, valueField);
                return [
                    [time, value],
                    [...span, value],
                    ...(easing.length ? [[...easing, ...span, value]] : []),
                ];
            }
            used.add('start').add('end');
            const command = op.name.replace(/^create(?=[A-Z])/, '');
            const names = commandValueNames(command.charAt(0).toLowerCase() + command.slice(1));
            const values = [param(names.start, 'start'), param(names.end, 'end')];
            return [
                [time, param(names.single, 'start', ['end'])],
                [...span, ...values],
                ...(easing.length ? [[...easing, ...span, ...values]] : []),
            ];
        })();
        // Fields no positional parameter covers (`parameter` on a generic command, an
        // orientation's `lockedAxes`) go in a trailing options parameter on every overload.
        const rest = option.properties.filter(
            property =>
                ['parameter', 'lockedAxes'].includes(property.name) && !used.has(property.name)
        );
        const full: OverloadSet[] = sets.map(set => [...lead, ...set]);
        if (rest.length) {
            const withRest: OverloadSet = [...full[full.length - 1]];
            withRest.rest = rest;
            full.push(withRest);
        }
        return full;
    }
    const order = orderedProperties(option);
    if (effectOrder[option.source]) {
        const positional: OverloadSet = order.map(property => ({
            name: property.name,
            property,
            fields: [property.name],
        }));
        return order.length > 0 ? [positional] : [];
    }
    const requiredCount = order.filter(property => property.required).length;
    // Positional parameters cover the required fields plus the "important" ones (the
    // option's preferred order); everything else goes in a trailing options parameter.
    const preferred = new Set(preferredOrderOf(option.source));
    let important = order.findIndex(
        (property, index) => index >= requiredCount && !preferred.has(property.name)
    );
    if (important === -1) important = order.length;
    if (important === 0 && order.length > 0) important = 1;
    const positional = (count: number): OverloadSet =>
        order
            .slice(0, count)
            .map(property => ({ name: property.name, property, fields: [property.name] }));
    const sets: OverloadSet[] = [];
    for (let arity = requiredCount; arity <= important; arity++) sets.push(positional(arity));
    if (important < order.length) {
        const withRest = positional(important);
        withRest.rest = order.slice(important);
        sets.push(withRest);
    }
    return sets;
}

/**
 * Optional command fields a required-field constructor fills from another field, so
 * `startTime` + a start value alone build an instant command (`endTime = startTime`,
 * `end = start`), like OsbSprite's `MoveX(time, x)`.
 */
export function instantCommandFields(option: OptionModel): [target: string, source: string][] {
    if (!commandRequestPattern.test(option.source)) return [];
    const byName = new Map(option.properties.map(property => [property.name, property]));
    return (
        [
            ['endTime', 'startTime'],
            ['end', 'start'],
        ] as [string, string][]
    ).filter(
        ([target, source]) => byName.get(target)?.required === false && byName.get(source)?.required
    );
}

/** The name of an overload's trailing options parameter, avoiding a positional `options`. */
export function restParamName(set: OverloadSet): string {
    return set.some(param => param.name === 'options') ? 'moreOptions' : 'options';
}
