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
import { identityType, tsDoc, tsResultType, type TsTypeMapper } from './common';
import { canGenerateSync, syncCallExpression, syncName } from './sync';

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
  modelType: TsTypeMapper = identityType,
  contract?: Contract,
  isSync = false
): string | undefined {
  if (tag !== 'Generator') return undefined;
  if (op.name !== 'getLayer' && op.name !== 'createGroup' && !generatorGetterNames.has(op.name))
    return undefined;
  if (isSync && !canGenerateSync(op)) return undefined;
  const methodName = isSync ? syncName(op.name) : op.name;
  const asyncPrefix = isSync ? '' : 'async ';
  const returnType = (type: string) => (isSync ? type : `Promise<${type}>`);
  const result = tsResultType(tag, op, clientType, modelType);
  if (op.name === 'getLayer' || op.name === 'createGroup') {
    if (!option) return undefined;
    const options = 'LayerHandleOptions';
    const isGroup = op.name === 'createGroup';
    const syncGetLayer = syncCallExpression(tag, op, contract, 'options');
    const getLayerOp = contract?.operations
      .get('Generator')
      ?.find(entry => entry.name === 'getLayer');
    const syncGetLayerCall = syncCallExpression(tag, getLayerOp ?? op, contract, 'options');
    const syncCreateGroupCall = (payload: string) => syncCallExpression(tag, op, contract, payload);
    const asyncHook = isGroup
      ? `const resolved = await this.api.getLayer(options);
        const handle = await this.api.createGroup({ ...options, layerHandle: resolved.layer });
        return this.createGroupClient(handle.layer ?? 0);`
      : `const handle = await this.api.getLayer(options);
        return this.createLayerClient(handle.layer);`;
    const syncHook = isGroup
      ? `const resolved = ${syncGetLayerCall};
        const handle = ${syncCreateGroupCall('{ ...options, layerHandle: resolved.layer }')};
        return this.createGroupClient(handle.layer ?? 0);`
      : `const handle = ${syncGetLayer};
        return this.createLayerClient(handle.layer);`;
    const hook = isSync ? syncHook : asyncHook;
    const signatures = [
      ...(isGroup
        ? [
            tsDoc(
              tag,
              op,
              option,
              [{ name: 'layer', description: 'An existing Layer client.' }],
              '    ',
              isSync
            ) + `    ${asyncPrefix}${methodName}(layer: Layer): ${returnType(result)};`,
          ]
        : []),
      tsDoc(tag, op, option, [{ name: 'name', description: 'The layer name.' }], '    ', isSync) +
        `    ${asyncPrefix}${methodName}(name: string): ${returnType(result)};`,
      tsDoc(
        tag,
        op,
        option,
        [
          { name: 'name', description: 'The layer name.' },
          {
            name: 'osbLayer',
            description:
              'The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.',
          },
        ],
        '    ',
        isSync
      ) +
        `    ${asyncPrefix}${methodName}(name: string, osbLayer: OsbLayer | null): ${returnType(result)};`,
      tsDoc(
        tag,
        op,
        option,
        [{ name: 'index', description: 'The layer index to look up.' }],
        '    ',
        isSync
      ) + `    ${asyncPrefix}${methodName}(index: number): ${returnType(result)};`,
      tsDoc(
        tag,
        op,
        option,
        [
          { name: 'index', description: 'The layer index to look up.' },
          {
            name: 'osbLayer',
            description: 'Optional osu! layer filter that constrains the index search.',
          },
        ],
        '    ',
        isSync
      ) +
        `    ${asyncPrefix}${methodName}(index: number, osbLayer: OsbLayer | null): ${returnType(result)};`,
      tsDoc(
        tag,
        op,
        option,
        [{ name: 'options', description: optionsDescription(option) }],
        '    ',
        isSync
      ) + `    ${asyncPrefix}${methodName}(options: ${options}): ${returnType(result)};`,
    ];
    let branch: string;
    if (isGroup) {
      const directAsync = `const handle =
            typeof optionsOrName === 'object' &&
            optionsOrName !== null &&
            'handle' in optionsOrName &&
            !('name' in optionsOrName)
                ? await this.api.createGroup({ layerHandle: optionsOrName.handle } as Parameters<GeneratorAPI['createGroup']>[0])
                : await this.api.createGroup(
                      (await (async () => {
                          const resolved = await this.api.getLayer(options);
                          return { ...options, layerHandle: resolved.layer };
                      })()) as Parameters<GeneratorAPI['createGroup']>[0]
                  );`;
      const directSync = `const handle =
            typeof optionsOrName === 'object' &&
            optionsOrName !== null &&
            'handle' in optionsOrName &&
            !('name' in optionsOrName)
                ? ${syncCreateGroupCall('{ layerHandle: optionsOrName.handle }')}
                : (() => {
                      const resolved = ${syncGetLayerCall};
                      return ${syncCreateGroupCall('{ ...options, layerHandle: resolved.layer }')};
                  })();`;
      const returnGroup = `\n        return this.createGroupClient(handle.layer ?? 0);`;
      branch = isSync ? `\n${directSync}${returnGroup}` : `\n${directAsync}${returnGroup}`;
    } else {
      branch = `\n${hook}`;
    }
    return `${signatures.join('\n')}
${tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }], '    ', isSync)}    ${asyncPrefix}${methodName}(optionsOrName?: ${options} | string | number | Layer, osbLayer?: OsbLayer | null): ${returnType(result)} {
        const options: ${options} =
            typeof optionsOrName === 'string'
                ? { name: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                : typeof optionsOrName === 'number'
                  ? { index: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                  : typeof optionsOrName === 'object' && optionsOrName !== null && 'handle' in optionsOrName && !('name' in optionsOrName)
                    ? ({} as LayerHandleOptions)
                    : ((optionsOrName ?? {}) as LayerHandleOptions);${branch}
    }`;
  }
  const noun = op.name.slice(3);
  const allowEmpty = op.name === 'getWorld' || op.name === 'getControlPoint';
  const signatures = [
    ...(allowEmpty
      ? [
          tsDoc(tag, op, option, [], '    ', isSync) +
            `    ${asyncPrefix}${methodName}(): ${returnType(result)};`,
        ]
      : []),
    tsDoc(
      tag,
      op,
      option,
      [{ name: 'index', description: `The ${noun} index to look up.` }],
      '    ',
      isSync
    ) + `    ${asyncPrefix}${methodName}(index: number): ${returnType(result)};`,
    tsDoc(
      tag,
      op,
      option,
      [{ name: 'name', description: `The ${noun} name to look up.` }],
      '    ',
      isSync
    ) + `    ${asyncPrefix}${methodName}(name: string): ${returnType(result)};`,
  ];
  const request = allowEmpty
    ? `const request = indexOrName === undefined ? {} : typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };`
    : `const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };`;
  const info = osbClientResultInfo(tag, op);
  const apiCall = isSync
    ? syncCallExpression(tag, op, contract, 'request')
    : `this.api.${op.name}(request)`;
  const awaited = isSync ? apiCall : `await ${apiCall}`;
  const body =
    info.kind === 'groupClient'
      ? `const handle = ${awaited};
        return this.createGroupClient(handle.layer ?? 0);`
      : info.kind === 'valueClient'
        ? `const value = ${awaited};
        return this.createValueClient('${info.raw}', value) as ${result};`
        : info.kind === 'sceneCameraClient'
          ? `const value = ${awaited} as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as ${clientType('Camera2d')})
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as ${clientType('Camera3d')});`
          : `return ${awaited};`;
  return `${signatures.join('\n')}
${tsDoc(tag, op, option, [{ name: 'indexOrName', description: `The ${noun} index or name to look up.` }], '    ', isSync)}    ${asyncPrefix}${methodName}(indexOrName${allowEmpty ? '?' : ''}: number | string): ${returnType(result)} {
        ${request}
        ${body}
    }`;
}
