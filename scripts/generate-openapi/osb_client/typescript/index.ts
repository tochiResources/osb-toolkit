import { mkdirSync } from 'node:fs';
import { join } from 'node:path';

import {
    clientSegments,
    modelSegments,
    relativeSpecifier,
    tagCategory,
    tagSection,
} from '../../layout';
import { targets } from '../../shared';
import {
    ancestorsOf,
    clear,
    clientName,
    commandValueNames,
    isValueTag,
    jsdoc,
    operationSummary,
    optionFor,
    optionsDescription,
    orderedProperties,
    osbClientResultInfo,
    overloadSets,
    ownOperations,
    parameterDescription,
    parentOf,
    readContract,
    restParamName,
    runtimeTags,
    runtimeValueTags,
    syntheticClientTags,
    tagConstants,
    valueModelName,
    valueRequestBinding,
} from '../shared';
import type { Contract, Operation, OptionModel, OptionProperty, TagConstant } from '../shared';
import {
    isLayerCreateOption,
    tsApiMethodName,
    tsConstantLiteral,
    tsConstants,
    tsDoc,
    tsGuard,
    tsGuardName,
    tsModelAliasResolver,
    tsParamName,
    tsPropertyType,
    tsPropertyTypeFor,
    tsReserved,
    tsResultType,
    usesFileHost,
    writeFileSync,
} from './common';
import { tsSpriteExtras } from './extras';
import { generatorGetterNames } from './getter';
import { createIoTypeScript } from './io';
import { tsMethod } from './method';
import { emitTypeScriptOptions } from './options';
import { buildPublicClass } from './public';

const ioTypeScript = createIoTypeScript({
    tsDoc,
    tsResultType,
    tsPropertyTypeFor,
    tsGuardName,
    tsParamName,
    orderedProperties,
    overloadSets,
    restParamName,
    parameterDescription,
    optionsDescription,
    osbClientResultInfo,
});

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
        const publicClassPath = (name: string) => [
            'client',
            ...clientSegments(name, contract),
            name,
        ];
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
        const isLayer = tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer';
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
                if (ownerInfo.kind === 'valueClient' && ownerInfo.raw)
                    valueResultTags.add(ownerInfo.raw);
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
        if (
            tag === 'StoryboardObjectGenerator' ||
            ancestorsOf(tag).includes('StoryboardObjectGenerator')
        ) {
            addClientRef('EffectLayer');
        }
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
            if (
                info.kind === 'effectLayerClient' ||
                (tag === 'StoryboardObjectGenerator' &&
                    (op.name === 'createEffectLayer' || op.name === 'getEffectLayer'))
            )
                addClientRef('EffectLayer');
            if (info.kind === 'sceneCameraClient') {
                addClientRef('Camera2d');
                addClientRef('Camera3d');
            }
            const option = optionFor(contract, op);
            if (option) {
                for (const property of option.properties) {
                    for (const ref of property.refs) {
                        if ((tag === 'Sprite' || tag === 'Group') && ref === 'CubicBezierEasing')
                            continue;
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
                      valueTag || tag === 'EffectLayer'
                          ? `import { ${tag}API } from '${relativeSpecifier(baseDirSegments, apiImportPath(tag))}';`
                          : `import type { ${tag}API } from '${relativeSpecifier(baseDirSegments, apiImportPath(tag))}';`,
                      ...(tag === 'EffectLayer'
                          ? [
                                `import { LayerAPI } from '${relativeSpecifier(baseDirSegments, apiImportPath('Layer'))}';`,
                            ]
                          : []),
                  ]
                : []),
            ...((!isRuntime || valueTag || (isLayer && parent)) && parent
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
        if (tag === 'IO') {
            baseImports.push(
                `import { syncIOExec } from '${relativeSpecifier(baseDirSegments, ['bridge'])}';`
            );
            baseImports.push(
                `import { ioAppend, ioAppendBlob, ioAppendBlobSync, ioAppendBuffer, ioAppendBufferSync, ioAppendStream, ioAppendStreamSync, ioAppendSync, ioCancelStream, ioCancelStreamSync, ioCloseReadStream, ioCloseReadStreamSync, ioCloseWriteStream, ioCloseWriteStreamSync, ioOpenReadStream, ioOpenReadStreamSync, ioOpenWriteStream, ioOpenWriteStreamSync, ioRead, ioReadBlob, ioReadBlobSync, ioReadBuffer, ioReadBufferSync, ioReadStream, ioReadStreamChunk, ioReadStreamChunkSync, ioReadStreamSync, ioReadSync, ioWrite, ioWriteBlob, ioWriteBlobSync, ioWriteBuffer, ioWriteBufferSync, ioWriteStream, ioWriteStreamChunk, ioWriteStreamChunkSync, ioWriteStreamSync, ioWriteSync } from '../../../../../client/io';`
            );
            baseImports.push(
                `import type { BytesWriteResult, IOBufferSource, IODataSource, IOStreamChunk, IOStreamSource, IOSyncDataSource } from '@tochii/osb-sdk-wasm/types';`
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
        let methods: string;
        if (tag === 'IO') {
            const parts: string[] = [];
            const emitted = new Set<string>();
            for (const op of operations) {
                const isSync = op.name.endsWith('Sync');
                const base = isSync ? op.name.slice(0, -4) : op.name;
                if (ioTypeScript.customBaseOps.has(base)) {
                    const custom = ioTypeScript.customMethod(base, isSync);
                    if (custom) {
                        parts.push(custom);
                        emitted.add(op.name);
                    }
                }
            }
            parts.push(ioTypeScript.streamExtras());
            for (const op of operations) {
                if (emitted.has(op.name)) continue;
                if (op.name.endsWith('Sync')) {
                    parts.push(
                        ioTypeScript.syncGenericMethod(tag, op, optionFor(contract, op), modelType)
                    );
                } else {
                    parts.push(
                        tsMethod(
                            tag,
                            op,
                            optionFor(contract, op),
                            clientType,
                            !isRuntime,
                            modelType,
                            contract
                        )
                    );
                }
            }
            methods = parts.join('\n\n');
        } else {
            methods = operations
                .map(op =>
                    tsMethod(
                        tag,
                        op,
                        optionFor(contract, op),
                        clientType,
                        !isRuntime,
                        modelType,
                        contract
                    )
                )
                .join('\n\n');
        }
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
            constructor = parent
                ? `    constructor(\n        configuration: Configuration,\n        _api: ${tag}API,\n        handle: number\n    ) {\n        super(configuration, new LayerAPI(configuration), handle);\n    }`
                : `    constructor(\n        protected readonly configuration: Configuration,\n        protected readonly api: ${tag}API,\n        readonly handle: number\n    ) {}`;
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
            if (!parent)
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
            if (tag === 'StoryboardObjectGenerator') {
                baseHooks.push(
                    `    /** Creates the public effect-layer client for a layer handle. */\n    protected createEffectLayerClient(_handle: number): ${clientType('EffectLayer')} {\n        throw new Error('Unsupported effect-layer client');\n    }`
                );
            }
            baseHooks.push(
                `    /** Creates a public runtime value client from an operation result. */\n    protected createValueClient(tag: string, _value: unknown): unknown {\n        throw new Error(\`Unsupported runtime value client: \${tag}\`);\n    }`
            );
        }
        const baseInheritance = isAnimation
            ? ' extends Sprite'
            : (valueTag || (isLayer && parent)) && parent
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
        const publicText = buildPublicClass({
            tag,
            isRuntime,
            valueTag,
            className,
            apiTag,
            isAnimation,
            isSprite,
            isSample,
            isLayer,
            publicDirSegments,
            baseClientRefs,
            runtimeBound,
            valueResultTags,
            operations,
            contract,
            apiImportPath,
            baseClassPath,
            publicClassPath,
            modelImportPath,
        });
        writeFileSync(join(outDir, `${className}.ts`), publicText, 'utf8');
        if (!(section === 'runtime' && className === 'Audio')) {
            const target = publicClassPath(tag);
            sections[section].push(
                `export { ${className} } from '${relativeSpecifier(['client', section], target)}';`
            );
        }
    }
    for (const [section, entries] of Object.entries(sections)) {
        writeFileSync(
            join(dir, section, 'index.ts'),
            `${entries.slice().sort().join('\n')}\n`,
            'utf8'
        );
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
