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
    identityType,
    isLayerCreateOption,
    tsApiMethodName,
    tsAsyncOperation,
    tsDoc,
    tsGuardName,
    tsParamName,
    tsPropertyTypeFor,
    tsReserved,
    tsResultType,
    type TsTypeMapper,
} from './common';
import { tsGeneratorGetterMethod } from './getter';

export function tsMethod(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    clientType: (name: string) => string = name => name,
    isStatic = false,
    modelType: TsTypeMapper = identityType,
    contract?: Contract
): string {
    const getter = tsGeneratorGetterMethod(tag, op, option, clientType, modelType);
    if (getter) return getter;
    const methodPrefix = isStatic ? 'static ' : '';
    const apiMethod = tsApiMethodName(op.name);
    const result = tsResultType(tag, op, clientType, modelType);
    const isAsync = tsAsyncOperation(tag, op);
    const callPrefix = isAsync ? 'await ' : '';
    const asyncKeyword = isAsync ? 'async ' : '';
    const returnType = isAsync ? `Promise<${result}>` : result;
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const isLayer = tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer';
    const isSprite = tag === 'Sprite';
    const isSample = tag === 'Sample';
    const isAnimation = tag === 'Animation';
    const isBound = isSprite || isAnimation || isSample;
    const valueTag = isValueTag(tag);
    const clientApi = isAnimation
        ? 'this.animationApi'
        : tag === 'EffectLayer'
          ? `new EffectLayerAPI(this.configuration)`
          : isStatic || valueTag
            ? `new ${tag}API(this.configuration)`
            : 'this.api';
    const boundFields = isSample
        ? '{ layer: this.layer, sample: this.sample }'
        : '{ layer: this.layer, sprite: this.sprite }';
    let args = '';
    let call = '';
    let statement: string;

    if (isLayer && op.body === 'HandleRequest') {
        args = 'sprite: number';
        call = `{ layer: this.handle, sprite }`;
    } else if (isLayer && option) {
        args = hasOptions ? `options: ${option.name}` : '';
        const body = hasOptions
            ? `{ layerHandle: this.handle, ...options }`
            : `{ layerHandle: this.handle }`;
        const segment = hasOptions
            ? `{ layer: this.handle, ...options }`
            : `{ layer: this.handle }`;
        call = op.body?.startsWith('Create') ? body : segment;
    } else if (isBound && option) {
        if (isSample && op.name === 'create') {
            args = hasOptions ? `options: ${option.name}` : '';
            call = hasOptions ? 'options' : '{}';
        } else {
            args = hasOptions ? `options: ${option.name}` : '';
            call = hasOptions
                ? isSample
                    ? `{ layer: this.layer, sample: this.sample, ...options }`
                    : `{ layer: this.layer, sprite: this.sprite, ...options }`
                : boundFields;
        }
    } else if (isBound && op.body === 'HandleRequest') {
        call = boundFields;
    } else if (option) {
        args = hasOptions ? `options: ${option.name}` : '';
        call = hasOptions ? 'options' : '{}';
    }
    const layerProperty = option?.properties.find(property => property.name === 'layer');
    const layerCreate = Boolean(
        option &&
        option.source.includes('Create') &&
        layerProperty &&
        (layerProperty.type === 'string' || layerProperty.type === 'OsbLayer')
    );
    if (layerCreate && option) {
        const sourceCall = call || 'options';
        const hasOptionsCall = sourceCall === 'options' || sourceCall.includes('...options');
        if (hasOptionsCall) {
            const fallback = isLayer
                ? `{ layerHandle: this.handle, ...options } as unknown as Parameters<${tag}API['${apiMethod}']>[0]`
                : `options as unknown as Parameters<${tag}API['${apiMethod}']>[0]`;
            call = `(() => {
            const layerValue = (options as ${option.name}).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as ${option.name};
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<${tag}API['${apiMethod}']>[0];
            }
            return ${fallback};
        })()`;
        }
    }
    if (isSprite && op.name === 'command') {
        call = `({ layer: this.layer, sprite: this.sprite, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<SpriteAPI['command']>[0]`;
    }
    if (tag === 'Group' && op.name === 'command') {
        call = `({ layer: this.handle, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<GroupAPI['command']>[0]`;
    }
    if (
        option &&
        option.properties.some(
            property => property.name === 'easing' && property.refs.includes('EasingValue')
        ) &&
        !(isSprite && op.name === 'command') &&
        !(tag === 'Group' && op.name === 'command')
    ) {
        if (call === 'options') {
            call = `({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<${tag}API['${apiMethod}']>[0]`;
        } else if (call.startsWith('{')) {
            call = `({ ...(${call}), easing: normalizeCommandEasing((options as ${option.name}).easing) }) as Parameters<${tag}API['${apiMethod}']>[0]`;
        }
    }
    if (tag === 'Generator' && op.name === 'configureContext') {
        call = `options as unknown as Parameters<GeneratorAPI['configureContext']>[0]`;
    }
    if (valueTag) {
        const candidate =
            op.body && contract ? valueRequestBinding(tag, op.body, contract) : undefined;
        if (candidate) {
            const target =
                tag === 'Beatmap'
                    ? 'this.value'
                    : tag === 'ControlPoint'
                      ? 'this.value'
                      : tag === 'Camera2d' || tag === 'Camera3d'
                        ? 'this.value'
                        : tag === 'Scene2d' || tag === 'Scene3d'
                          ? 'this.value'
                          : tag === 'World'
                            ? 'this.value'
                            : 'this.value';
            if (call === '' || call === '{}') {
                call = `{ ${candidate}: ${target} } as Parameters<${tag}API['${apiMethod}']>[0]`;
            } else if (call === 'options') {
                call = `{ ...options, ${candidate}: ${target} } as Parameters<${tag}API['${apiMethod}']>[0]`;
            } else {
                call = `{ ...(${call}), ${candidate}: ${target} } as Parameters<${tag}API['${apiMethod}']>[0]`;
            }
        }
    }

    let info = osbClientResultInfo(tag, op);
    if (
        tag === 'StoryboardObjectGenerator' &&
        (op.name === 'createEffectLayer' || op.name === 'getEffectLayer')
    ) {
        info = { kind: 'effectLayerClient' };
    }
    const rawApiCall = `${clientApi}.${apiMethod}(${call})`;
    const apiCall = rawApiCall;
    const asyncCall = `${callPrefix}${apiCall}`;
    if (info.kind === 'sprite') {
        statement = `        const handle = ${asyncCall};
        return this.createSpriteClient(handle.layer ?? ${isLayer ? 'this.handle' : 'this.layer'}, handle.sprite ?? ${isLayer ? '0' : 'this.sprite'});`;
    } else if (info.kind === 'animation') {
        statement = `        const handle = ${asyncCall};
        return this.createAnimationClient(handle.layer ?? ${isLayer ? 'this.handle' : 'this.layer'}, handle.sprite ?? ${isLayer ? '0' : 'this.sprite'});`;
    } else if (info.kind === 'sample') {
        statement = isSample
            ? `        const handle = ${asyncCall};
        return this.createSampleClient(handle.layer ?? this.layer, handle.sample ?? this.sample);`
            : `        const handle = ${asyncCall};
        return this.createSampleClient(handle.layer ?? ${isLayer ? 'this.handle' : 'this.layer'}, handle.sample ?? ${isLayer ? '0' : 'this.sample'});`;
    } else if (info.kind === 'layerObject' || info.kind === 'layerClient') {
        statement = `        const handle = ${asyncCall};
        return this.createLayerClient(handle.layer ?? ${isLayer ? 'this.handle' : '0'});`;
    } else if (info.kind === 'groupObject' || info.kind === 'groupClient') {
        statement = `        const handle = ${asyncCall};
        return this.createGroupClient(handle.layer ?? ${isLayer ? 'this.handle' : '0'});`;
    } else if (info.kind === 'audioClient') {
        statement = isAsync
            ? `        await ${apiCall};
        return this.createAudioClient();`
            : `        ${apiCall};
        return this.createAudioClient();`;
    } else if (info.kind === 'spriteClient') {
        statement = `        const handle = ${asyncCall};
        return this.createSpriteClient(handle.layer, handle.sprite);`;
    } else if (info.kind === 'valueClient') {
        const resultTag = info.raw ?? tag;
        statement = `        const value = ${asyncCall};
        return this.createValueClient('${resultTag}', value) as ${clientType(resultTag)};`;
    } else if (info.kind === 'effectLayerClient') {
        statement = `        const value = ${asyncCall} as { layer?: number };
        return this.createEffectLayerClient(value.layer ?? 0);`;
    } else if (info.kind === 'sceneCameraClient') {
        statement = `        const value = ${asyncCall} as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as ${clientType('Camera2d')})
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as ${clientType('Camera3d')});`;
    } else if (info.kind === 'void') {
        statement = isAsync ? `        await ${apiCall};` : `        ${apiCall};`;
    } else if (info.property) {
        const value = isAsync
            ? `(await ${apiCall}).${info.property}`
            : `${apiCall}.${info.property}`;
        statement = `        return ${info.kind === 'point' || info.nullable ? `${value} ?? null` : value};`;
    } else {
        statement = `        return ${apiCall};`;
    }

    if (
        isLayer &&
        layerCreate &&
        option &&
        ['createSprite', 'createAnimation', 'createSample'].includes(op.name)
    ) {
        const layerType = 'Layer | OsbLayer | string';
        const docFor = (params: { name: string; description: string }[]) =>
            tsDoc(tag, op, option, params);
        const signatures: string[] = [];
        let implementation = '';
        let prelude = '';
        if (op.name === 'createSprite') {
            signatures.push(
                docFor([
                    {
                        name: 'layer',
                        description: 'The target layer, existing Layer client, or osu! layer name.',
                    },
                    { name: 'path', description: 'The texture path (relative to the mapset).' },
                    { name: 'origin', description: 'The sprite anchor origin.' },
                ]) +
                    `    ${methodPrefix}${asyncKeyword}createSprite(layer: ${layerType}, path: string, origin: OsbOrigin): ${returnType};`,
                docFor([
                    {
                        name: 'layer',
                        description: 'The target layer, existing Layer client, or osu! layer name.',
                    },
                    { name: 'path', description: 'The texture path (relative to the mapset).' },
                    { name: 'origin', description: 'The sprite anchor origin.' },
                    {
                        name: 'position',
                        description: 'The initial position; omitted means the sprite default.',
                    },
                ]) +
                    `    ${methodPrefix}${asyncKeyword}createSprite(layer: ${layerType}, path: string, origin: OsbOrigin, position: Vector2 | null): ${returnType};`
            );
            implementation = `optionsOrPath?: CreateSpriteOptions | Layer | string, origin?: OsbOrigin | string, position?: Vector2 | string | null, layer?: ${layerType} | Vector2 | null`;
            prelude = `        const firstValue = optionsOrPath as unknown;
        let options: CreateSpriteOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { path: origin as string, origin: position as OsbOrigin, layer: firstValue as Layer, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else if (typeof firstValue === 'string' && typeof origin === 'string' && typeof position === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: origin, origin: position as OsbOrigin, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else {
            options = isCreateSpriteOptions(firstValue) ? firstValue : ({ path: firstValue, origin: origin as OsbOrigin, position: position as Vector2 | null, layer: layer as Layer | OsbLayer | string | null } as CreateSpriteOptions);
        }`;
        } else if (op.name === 'createAnimation') {
            signatures.push(
                docFor([
                    {
                        name: 'layer',
                        description: 'The target layer, existing Layer client, or osu! layer name.',
                    },
                    { name: 'path', description: 'The texture path (relative to the mapset).' },
                    { name: 'frames', description: 'The number of frames.' },
                    { name: 'frameDelay', description: 'Delay between frames, in milliseconds.' },
                    { name: 'loopType', description: 'How the animation loops.' },
                    { name: 'origin', description: 'The sprite anchor origin.' },
                    { name: 'position', description: 'The initial position.' },
                ]) +
                    `    ${methodPrefix}${asyncKeyword}createAnimation(layer: ${layerType}, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): ${returnType};`
            );
            implementation = `optionsOrPath?: CreateAnimationOptions | Layer | string, frames?: number | string, frameDelay?: number, loopType?: OsbLoopType | number, origin?: OsbOrigin | OsbLoopType, position?: Vector2 | OsbOrigin, layer?: ${layerType} | Vector2 | null`;
            prelude = `        const firstValue = optionsOrPath as unknown;
        let options: CreateAnimationOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: frames as string, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else if (typeof firstValue === 'string' && typeof frames === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: frames, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else {
            options = isCreateAnimationOptions(firstValue) ? firstValue : ({ path: firstValue, frames: frames as number, frameDelay: frameDelay as number, loopType: loopType as OsbLoopType, origin: origin as OsbOrigin, position: position as Vector2, layer: layer as Layer | OsbLayer | string | null } as CreateAnimationOptions);
        }`;
        } else {
            signatures.push(
                docFor([
                    {
                        name: 'layer',
                        description: 'The target layer, existing Layer client, or osu! layer name.',
                    },
                    { name: 'path', description: 'The sample path (relative to the mapset).' },
                    { name: 'time', description: 'The sample time in milliseconds.' },
                ]) +
                    `    ${methodPrefix}${asyncKeyword}createSample(layer: ${layerType}, path: string, time: number): ${returnType};`,
                docFor([
                    {
                        name: 'layer',
                        description: 'The target layer, existing Layer client, or osu! layer name.',
                    },
                    { name: 'path', description: 'The sample path (relative to the mapset).' },
                    { name: 'time', description: 'The sample time in milliseconds.' },
                    { name: 'volume', description: 'The sample volume (0..=100).' },
                ]) +
                    `    ${methodPrefix}${asyncKeyword}createSample(layer: ${layerType}, path: string, time: number, volume: number | null): ${returnType};`
            );
            implementation = `optionsOrPath?: CreateSampleOptions | Layer | string, time?: number | string, volume?: number | null, layer?: ${layerType} | number | null`;
            prelude = `        const firstValue = optionsOrPath as unknown;
        let options: CreateSampleOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: time as string, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else if (typeof firstValue === 'string' && typeof time === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: time, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else {
            options = isCreateSampleOptions(firstValue) ? firstValue : ({ path: firstValue, time: time as number, volume: volume as number | null, layer: layer as Layer | OsbLayer | string | null } as CreateSampleOptions);
        }`;
        }
        const overload = orderedProperties(option);
        const genericSignatures: string[] = [];
        const requiredCount = overload.filter(property => property.required).length;
        const start = requiredCount === 0 ? 0 : requiredCount;
        for (let arity = start; arity <= overload.length; arity++) {
            const subset = overload.slice(0, arity);
            const parameters = subset
                .map(
                    property =>
                        `${tsParamName(property.name)}: ${tsPropertyTypeFor(option, property, modelType)}`
                )
                .join(', ');
            const doc = tsDoc(
                tag,
                op,
                option,
                subset.map(property => ({
                    name: tsParamName(property.name),
                    description: parameterDescription(property),
                }))
            );
            genericSignatures.push(
                `${doc}    ${methodPrefix}${asyncKeyword}${op.name}(${parameters}): ${returnType};`
            );
        }
        genericSignatures.push(
            `${tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }])}    ${methodPrefix}${asyncKeyword}${op.name}(options: ${option.name}): ${returnType};`
        );
        const implementationDoc = tsDoc(tag, op, option, [
            { name: 'options', description: optionsDescription(option) },
        ]);
        return `${[...signatures, ...genericSignatures].join('\n')}\n${implementationDoc}    ${methodPrefix}${asyncKeyword}${op.name}(${implementation}): ${returnType} {\n${prelude}\n${statement}\n    }`;
    }

    const overload =
        op.name !== 'configure' && option && option.properties.length > 0
            ? orderedProperties(option)
            : [];
    if (overload.length === 0) {
        const params =
            isLayer && op.body === 'HandleRequest'
                ? [{ name: 'sprite', description: 'The sprite handle.' }]
                : [];
        return `${tsDoc(tag, op, option, params)}    ${methodPrefix}${asyncKeyword}${op.name}(${args}): ${returnType} {\n${statement}\n    }`;
    }

    const sets = overloadSets(op, option);
    const signatures = sets.map(set => {
        const positional = set.map(
            param =>
                `${tsParamName(param.name)}: ${tsPropertyTypeFor(option, param.property, modelType)}`
        );
        const rest = set.rest
            ? [
                  `${restParamName(set)}?: Omit<${option.name}, ${set.map(param => `'${param.property.name}'`).join(' | ') || 'never'}>`,
              ]
            : [];
        const doc = tsDoc(tag, op, option, [
            ...set.map(param => ({
                name: tsParamName(param.name),
                description: parameterDescription(param.property),
            })),
            ...(set.rest
                ? [
                      {
                          name: restParamName(set),
                          description: `The remaining options (${set.rest.map(property => `\`${property.name}\``).join(', ')}).`,
                      },
                  ]
                : []),
        ]);
        return `${doc}    ${methodPrefix}${asyncKeyword}${op.name}(${[...positional, ...rest].join(', ')}): ${returnType};`;
    });
    signatures.push(
        `${tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }])}    ${methodPrefix}${asyncKeyword}${op.name}(options: ${option.name}): ${returnType};`
    );
    const cases = sets
        .map(set => {
            const fields = set.flatMap((param, index) =>
                param.fields.map(field => `${field}: args[${index}]`)
            );
            const spread = set.rest ? [`...(args[${set.length}] as object | undefined)`] : [];
            return `args.length === ${set.length + (set.rest ? 1 : 0)}\n            ? ({ ${[...spread, ...fields].join(', ')} } as ${option.name})`;
        })
        .join('\n            : ');
    const prelude = `        const options: ${option.name} =\n            args.length === 1 && ${tsGuardName(option)}(args[0])\n            ? args[0]\n            : ${cases}\n            : (() => {\n                  throw new TypeError(\`${op.name}: unsupported arguments\`);\n              })();`;
    const implementationDoc = tsDoc(tag, op, option, [
        { name: 'options', description: optionsDescription(option) },
    ]);
    return `${signatures.join('\n')}\n${implementationDoc}    ${methodPrefix}${asyncKeyword}${op.name}(...args: unknown[]): ${returnType} {\n${prelude}\n${statement}\n    }`;
}

/** The typed command helpers on the osbClient `Sprite` client (the three shapes). */
