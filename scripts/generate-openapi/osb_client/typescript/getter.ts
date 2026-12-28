import {
    clientSegments,
    modelSegments,
    relativeSpecifier,
    tagCategory,
    tagSection,
} from '../../layout';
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
import { identityType, tsDoc, tsResultType } from './common';

export const generatorGetterNames = new Set([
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

export function tsGeneratorGetterMethod(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    clientType: (name: string) => string = name => name,
    modelType: TsTypeMapper = identityType
): string | undefined {
    if (tag !== 'Generator') return undefined;
    if (op.name !== 'getLayer' && op.name !== 'createGroup' && !generatorGetterNames.has(op.name))
        return undefined;
    const result = tsResultType(tag, op, clientType, modelType);
    if (op.name === 'getLayer' || op.name === 'createGroup') {
        if (!option) return undefined;
        const options = 'LayerHandleOptions';
        const isGroup = op.name === 'createGroup';
        const hook = isGroup
            ? `const resolved = this.api.getLayer(options);
        const handle = this.api.createGroup({ ...options, layerHandle: resolved.layer });
        return this.createGroupClient(handle.layer ?? 0);`
            : `const handle = this.api.getLayer(options);
        return this.createLayerClient(handle.layer);`;
        const signatures = [
            ...(isGroup
                ? [
                      tsDoc(tag, op, option, [
                          { name: 'layer', description: 'An existing Layer client.' },
                      ]) + `    createGroup(layer: Layer): ${result};`,
                  ]
                : []),
            tsDoc(tag, op, option, [{ name: 'name', description: 'The layer name.' }]) +
                `    ${op.name}(name: string): ${result};`,
            tsDoc(tag, op, option, [
                { name: 'name', description: 'The layer name.' },
                {
                    name: 'osbLayer',
                    description:
                        'The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.',
                },
            ]) + `    ${op.name}(name: string, osbLayer: OsbLayer | null): ${result};`,
            tsDoc(tag, op, option, [
                { name: 'index', description: 'The layer index to look up.' },
            ]) + `    ${op.name}(index: number): ${result};`,
            tsDoc(tag, op, option, [
                { name: 'index', description: 'The layer index to look up.' },
                {
                    name: 'osbLayer',
                    description: 'Optional osu! layer filter that constrains the index search.',
                },
            ]) + `    ${op.name}(index: number, osbLayer: OsbLayer | null): ${result};`,
            tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }]) +
                `    ${op.name}(options: ${options}): ${result};`,
        ];
        return `${signatures.join('\n')}
${tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }])}    ${op.name}(optionsOrName?: ${options} | string | number | Layer, osbLayer?: OsbLayer | null): ${result} {
        const options: ${options} =
            typeof optionsOrName === 'string'
                ? { name: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                : typeof optionsOrName === 'number'
                  ? { index: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                  : typeof optionsOrName === 'object' && optionsOrName !== null && 'handle' in optionsOrName && !('name' in optionsOrName)
                    ? ({} as LayerHandleOptions)
                    : ((optionsOrName ?? {}) as LayerHandleOptions);${
                        isGroup
                            ? `
        const handle =
            typeof optionsOrName === 'object' &&
            optionsOrName !== null &&
            'handle' in optionsOrName &&
            !('name' in optionsOrName)
                ? this.api.createGroup({ layerHandle: optionsOrName.handle } as Parameters<GeneratorAPI['createGroup']>[0])
                : (() => {
                      const resolved = this.api.getLayer(options);
                      return this.api.createGroup({ ...options, layerHandle: resolved.layer } as Parameters<GeneratorAPI['createGroup']>[0]);
                  })();
        return this.createGroupClient(handle.layer ?? 0);`
                            : `\n${hook}`
                    }
    }`;
    }
    const noun = op.name.slice(3);
    const allowEmpty = op.name === 'getWorld' || op.name === 'getControlPoint';
    const signatures = [
        ...(allowEmpty ? [tsDoc(tag, op, option, []) + `    ${op.name}(): ${result};`] : []),
        tsDoc(tag, op, option, [{ name: 'index', description: `The ${noun} index to look up.` }]) +
            `    ${op.name}(index: number): ${result};`,
        tsDoc(tag, op, option, [{ name: 'name', description: `The ${noun} name to look up.` }]) +
            `    ${op.name}(name: string): ${result};`,
    ];
    const request = allowEmpty
        ? `const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };`
        : `const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };`;
    const info = osbClientResultInfo(tag, op);
    const body =
        info.kind === 'groupClient'
            ? `const handle = this.api.${op.name}(request);
        return this.createGroupClient(handle.layer ?? 0);`
            : info.kind === 'valueClient'
              ? `const value = this.api.${op.name}(request);
        return this.createValueClient('${info.raw}', value) as ${result};`
              : info.kind === 'sceneCameraClient'
                ? `const value = this.api.${op.name}(request) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as ${clientType('Camera2d')})
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as ${clientType('Camera3d')});`
                : `return this.api.${op.name}(request);`;
    return `${signatures.join('\n')}
${tsDoc(tag, op, option, [{ name: 'indexOrName', description: `The ${noun} index or name to look up.` }])}    ${op.name}(indexOrName${allowEmpty ? '?' : ''}: number | string): ${result} {
        ${request}
        ${body}
    }`;
}
