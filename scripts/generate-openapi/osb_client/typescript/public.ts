import { relativeSpecifier } from '../../layout';
import {
    ancestorsOf,
    jsdoc,
    operationSummary,
    optionFor,
    runtimeValueTags,
    valueModelName,
} from '../shared';
import type { Contract, Operation } from '../shared';
import { tsDoc, usesFileHost } from './common';

export interface PublicClassContext {
    tag: string;
    isRuntime: boolean;
    valueTag: boolean;
    className: string;
    apiTag: string;
    isAnimation: boolean;
    isSprite: boolean;
    isSample: boolean;
    isLayer: boolean;
    publicDirSegments: string[];
    baseClientRefs: Set<string>;
    runtimeBound: Set<string>;
    valueResultTags: Set<string>;
    operations: Operation[];
    contract: Contract;
    apiImportPath: (name: string) => string;
    baseClassPath: (name: string) => string;
    publicClassPath: (name: string) => string;
    modelImportPath: (type: string) => string;
}

/** Builds the public superset client file for one contract tag. */
export function buildPublicClass(ctx: PublicClassContext): string {
    const {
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
    } = ctx;
    const publicImports: string[] = [
        ...(isRuntime && tag === 'Generator'
            ? []
            : [
                  `import type { Configuration } from '${relativeSpecifier(publicDirSegments, ['runtime'])}';`,
              ]),
        isRuntime
            ? tag === 'Generator'
                ? `import {\n    registerClientLifecycle,\n    resolveRuntimeConfiguration,\n    type Disposable,\n} from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`
                : valueTag
                  ? `import {\n    registerClientLifecycle,\n    resolveRuntimeConfiguration,\n    type Disposable,\n} from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`
                  : `import {\n    registerClientLifecycle,\n    type Disposable,\n} from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`
            : usesFileHost(tag)
              ? `import { ioConfiguration } from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`
              : `import { statelessConfiguration } from '${relativeSpecifier(publicDirSegments, ['bridge'])}';`,
    ];
    publicImports.push(
        `import { ${apiTag}API } from '${relativeSpecifier(publicDirSegments, apiImportPath(apiTag))}';`
    );
    if (isAnimation) {
        publicImports.push(
            `import { AnimationAPI } from '${relativeSpecifier(publicDirSegments, apiImportPath('Animation'))}';`,
            `import { SpriteAPI } from '${relativeSpecifier(publicDirSegments, apiImportPath('Sprite'))}';`
        );
    }
    publicImports.push(
        `import { ${className} as ${className}Base } from '${relativeSpecifier(publicDirSegments, baseClassPath(tag))}';`
    );
    if (isSprite) {
        publicImports.push(
            `import { SpriteAPI } from '${relativeSpecifier(publicDirSegments, apiImportPath('Sprite'))}';`
        );
    }
    for (const name of [...baseClientRefs].sort()) {
        if (name === tag) continue;
        const specifier = relativeSpecifier(publicDirSegments, publicClassPath(name));
        if (runtimeBound.has(name)) {
            publicImports.push(`import { ${name}, ${name}Impl } from '${specifier}';`);
        } else {
            publicImports.push(`import { ${name} } from '${specifier}';`);
        }
    }
    if (tag === 'Generator') {
        publicImports.push(
            `import { Audio, AudioImpl } from '${relativeSpecifier(publicDirSegments, publicClassPath('Audio'))}';`
        );
        publicImports.push(
            `import type { GeneratorOptions } from '${relativeSpecifier(publicDirSegments, ['client', 'options'])}';`
        );
    }
    const valueModelRawPublic = valueModelName(tag);
    const valueModelAliasPublic =
        valueModelRawPublic === className ||
        [...baseClientRefs].includes(valueModelRawPublic) ||
        valueResultTags.has(valueModelRawPublic)
            ? `${valueModelRawPublic}Model`
            : valueModelRawPublic;
    if (valueTag) {
        publicImports.push(
            `import type { GeneratorOptions } from '${relativeSpecifier(publicDirSegments, ['client', 'options'])}';`,
            `import type { ${valueModelRawPublic}${valueModelAliasPublic !== valueModelRawPublic ? ` as ${valueModelAliasPublic}` : ''} } from '${relativeSpecifier(publicDirSegments, modelImportPath(valueModelRawPublic))}';`
        );
        for (const resultTag of [...valueResultTags].sort()) {
            if (resultTag === tag || baseClientRefs.has(resultTag)) continue;
            publicImports.push(
                `import { ${resultTag}Impl } from '${relativeSpecifier(publicDirSegments, publicClassPath(resultTag))}';`
            );
        }
    }
    // Deduplicate imports (Generator imports the same classes it references as hooks).
    const dedupedPublicImports = [...new Set(publicImports)];
    const constructorDoc = jsdoc(
        tag === 'Generator' ? '' : `Creates a new \`${className}\` client.`,
        '    '
    );
    const instanceDoc = jsdoc(`Returns whether \`value\` is a \`${className}\` instance.`, '    ');
    let publicText: string;
    if (!isRuntime) {
        const classDoc = jsdoc(
            `The abstract stateless osbClient \`${className}\` client.\n\nCall its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.`
        );
        const reservedStaticNames = new Set(['length', 'name', 'prototype', 'caller', 'arguments']);
        const ownStaticMethods = operations
            .filter(op => reservedStaticNames.has(op.name))
            .map(
                op =>
                    `${tsDoc(tag, op, optionFor(contract, op), [], '    ')}    static readonly ${op.name}: typeof ${className}Base.${op.name} = ${className}Base.${op.name};`
            )
            .join('\n\n');
        publicText = `${dedupedPublicImports.join('\n')}\n\n${classDoc}export abstract class ${className} extends ${className}Base {\n    /** The shared stateless native bridge configuration. */\n    protected static get configuration(): Configuration {\n        return ${usesFileHost(tag) ? 'ioConfiguration()' : 'statelessConfiguration()'};\n    }\n\n    /** The generated \`${apiTag}\` API client bound to the stateless native bridge. */\n    protected static get api(): ${apiTag}API {\n        return new ${apiTag}API(this.configuration);\n    }${ownStaticMethods ? `\n\n${ownStaticMethods}` : ''}\n}\n`;
    } else if (tag === 'Generator') {
        const classDoc = jsdoc(
            `The osbClient \`Generator\` client.\n\nThis is the only runtime client initialized explicitly. Remember to call \`dispose()\` after use to release its native runtime.`
        );
        const publicConstructor = `    /** Creates a new \`Generator\` client with the default 640x480 resolution. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new \`Generator\` client with the given storyboard resolution. Remember to dispose it after use when initialized explicitly. */
    constructor(width: number, height?: number);
    /** Creates a new \`Generator\` client using the given options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new \`Generator\` client. Remember to dispose it after use when initialized explicitly. */
    constructor(optionsOrWidth?: GeneratorOptions | number, height = 480) {
        const options: GeneratorOptions =
            typeof optionsOrWidth === 'number'
                ? { width: optionsOrWidth, height }
                : (optionsOrWidth ?? {});
        const width = options.width ?? 640;
        const heightValue = options.height ?? 480;
        const resolved = resolveRuntimeConfiguration(options.configuration ?? undefined, width, heightValue, options.filesystem);
        super(resolved.configuration, new ${tag}API(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }`;
        const valueCases = [...runtimeValueTags]
            .sort()
            .map(
                valueTagName =>
                    `            case '${valueTagName}':\n                return new ${valueTagName}Impl(this.configuration, value as never);`
            )
            .join('\n');
        const publicHooks = `
    protected createLayerClient(handle: number): Layer {
        return new LayerImpl(this.configuration, handle);
    }

    protected createGroupClient(handle: number): Group {
        return new GroupImpl(this.configuration, handle);
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new SpriteImpl(this.configuration, layer, sprite);
    }

    protected createAudioClient(): Audio {
        return new AudioImpl(this.configuration);
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
${valueCases}
            default:
                throw new Error(\`Unknown runtime value client: \${tag}\`);
        }
    }`;
        publicText = `${dedupedPublicImports.join('\n')}\n\n${classDoc}export class ${className} extends ${className}Base implements Disposable {\n${constructorDoc}${publicConstructor}\n\n${instanceDoc}    static instanceOf(value: unknown): value is ${className} {\n        return value instanceof ${className};\n    }${publicHooks}\n}\n`;
    } else if (valueTag) {
        const valueCases = [...valueResultTags]
            .sort()
            .map(resultTag => {
                const implName = resultTag === tag ? `${className}Impl` : `${resultTag}Impl`;
                return `            case '${resultTag}':\n                return new ${implName}(this.configuration, value as never);`;
            })
            .join('\n');
        const classDoc = jsdoc(
            `The osbClient \`${className}\` runtime value client.\n\nInitialize it directly or obtain it from the \`Generator\` factories; remember to call \`dispose()\` after use when initialized explicitly.`
        );
        const publicConstructor = `    /** Creates a new \`${className}\` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new \`${className}\` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: ${valueModelAliasPublic}, configuration?: Configuration);
    /** Creates a new \`${className}\` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new \`${className}\` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: ${valueModelAliasPublic} | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as ${valueModelAliasPublic};
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }`;
        const effectLayerHook =
            tag === 'StoryboardObjectGenerator' ||
            ancestorsOf(tag).includes('StoryboardObjectGenerator')
                ? `\n\n    protected createEffectLayerClient(handle: number): EffectLayer {\n        return new EffectLayerImpl(this.configuration, handle);\n    }`
                : '';
        const valueHook = `\n\n    protected createValueClient(tag: string, value: unknown): unknown {\n        switch (tag) {\n${valueCases}\n            default:\n                throw new Error(\`Unknown runtime value client: \${tag}\`);\n        }\n    }${effectLayerHook}`;
        publicText = `${dedupedPublicImports.join('\n')}\n\n${classDoc}export class ${className} extends ${className}Base implements Disposable {\n${publicConstructor}\n\n${instanceDoc}    static instanceOf(value: unknown): value is ${className} {\n        return value instanceof ${className}Base;\n    }\n\n    static [Symbol.hasInstance](value: unknown): boolean {\n        return value instanceof ${className}Base;\n    }${valueHook}\n}\n\n/** Internal concrete \`${className}\` implementation returned by the runtime value factories. */\nexport class ${className}Impl extends ${className} {\n    /** Creates the concrete \`${className}\` implementation sharing the parent runtime configuration. */\n    constructor(configuration: Configuration, value: ${valueModelAliasPublic}) {\n        super(value, configuration);\n    }\n}\n`;
    } else {
        const classDoc = jsdoc(
            `The abstract osbClient \`${className}\` client.\n\nObtain an instance from the \`Generator\` or another runtime factory; it cannot be initialized explicitly.`
        );
        const params = isLayer
            ? `configuration: Configuration, api: ${tag}API, handle: number`
            : isAnimation
              ? 'configuration: Configuration, api: AnimationAPI, sprites: SpriteAPI, layer: number, sprite: number'
              : isSprite
                ? 'configuration: Configuration, api: SpriteAPI, layer: number, sprite: number'
                : isSample
                  ? 'configuration: Configuration, api: SampleAPI, layer: number, sample: number'
                  : `configuration: Configuration, api: ${tag}API`;
        const superArgs = isLayer
            ? 'configuration, api, handle'
            : isAnimation
              ? 'configuration, api, sprites, layer, sprite'
              : isSprite
                ? 'configuration, api, layer, sprite'
                : isSample
                  ? 'configuration, api, layer, sample'
                  : 'configuration, api';
        const implParams = isLayer
            ? 'configuration: Configuration, handle: number'
            : isAnimation || isSprite
              ? 'configuration: Configuration, layer: number, sprite: number'
              : isSample
                ? 'configuration: Configuration, layer: number, sample: number'
                : 'configuration: Configuration';
        const implSuperArgs = isLayer
            ? `configuration, new ${tag}API(configuration), handle`
            : isAnimation
              ? 'configuration, new AnimationAPI(configuration), new SpriteAPI(configuration), layer, sprite'
              : isSprite
                ? 'configuration, new SpriteAPI(configuration), layer, sprite'
                : isSample
                  ? 'configuration, new SampleAPI(configuration), layer, sample'
                  : `configuration, new ${tag}API(configuration)`;
        const publicHooks: string[] = [];
        if (isLayer) {
            publicHooks.push(
                `    protected createSpriteClient(layer: number, sprite: number): Sprite {\n        return new SpriteImpl(this.configuration, layer, sprite);\n    }`,
                `    protected createAnimationClient(layer: number, sprite: number): Animation {\n        return new AnimationImpl(this.configuration, layer, sprite);\n    }`,
                `    protected createSampleClient(layer: number, sample: number): Sample {\n        return new SampleImpl(this.configuration, layer, sample);\n    }`,
                `    protected createGroupClient(handle: number): Group {\n        return new GroupImpl(this.configuration, handle);\n    }`
            );
        } else if (isSample) {
            publicHooks.push(
                `    protected createSampleClient(layer: number, sample: number): Sample {\n        return new SampleImpl(this.configuration, layer, sample);\n    }`
            );
        }
        const baseCheck = isSprite ? 'SpriteBase' : isAnimation ? 'AnimationBase' : className;
        const spriteHasInstance = isSprite
            ? `\n\n    /** Whether \`value\` is a sprite or animation client. */\n    static [Symbol.hasInstance](value: unknown): boolean {\n        return value instanceof SpriteBase;\n    }`
            : '';
        publicText = `${dedupedPublicImports.join('\n')}\n\n${classDoc}export abstract class ${className} extends ${className}Base implements Disposable {\n    protected constructor(${params}) {\n        super(${superArgs});\n        registerClientLifecycle(this, () => {});\n    }\n\n${instanceDoc}    static instanceOf(value: unknown): value is ${className} {\n        return value instanceof ${baseCheck};\n    }${spriteHasInstance}${publicHooks.length ? `\n\n${publicHooks.join('\n\n')}` : ''}\n}\n\n/** Internal concrete \`${className}\` implementation returned by the superset factories. */\nexport class ${className}Impl extends ${className} {\n    /** Creates the concrete \`${className}\` implementation sharing the parent runtime configuration. */\n    constructor(${implParams}) {\n        super(${implSuperArgs});\n    }\n}\n`;
    }
    return publicText;
}
