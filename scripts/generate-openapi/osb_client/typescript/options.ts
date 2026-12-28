import { join } from 'node:path';

import { clientSegments, modelSegments, relativeSpecifier } from '../../layout';
import { jsdoc } from '../shared';
import type { Contract } from '../shared';
import {
    commandEasingHelpers,
    tsGuard,
    tsModelAliasResolver,
    tsPropertyTypeFor,
    writeFileSync,
} from './common';

export function emitTypeScriptOptions(dir: string, contract: Contract): void {
    const models = new Set<string>();
    for (const option of contract.options.values()) {
        for (const property of option.properties) {
            for (const ref of property.refs) models.add(ref);
        }
    }
    const optionNames = new Set([...contract.options.values()].map(option => option.name));
    if (
        [...contract.options.values()].some(option =>
            option.properties.some(
                property => property.name === 'easing' && property.refs.includes('EasingValue')
            )
        )
    ) {
        models.add('OsbEasing');
        models.add('Easing');
        models.add('CubicBezierEasing');
    }
    const aliases = new Map<string, string>();
    for (const model of models) {
        if (optionNames.has(model)) aliases.set(model, `${model}Model`);
    }
    const modelType = tsModelAliasResolver(aliases);
    const hasLayerUnion = [...contract.options.values()].some(
        option =>
            option.source.includes('Create') &&
            option.properties.some(property => property.name === 'layer')
    );
    if (hasLayerUnion) models.add('OsbLayer');
    const sortedModels = [...models].sort();
    const imports = sortedModels.map(type => {
        const alias = aliases.get(type);
        const specifier = relativeSpecifier(['client'], [...modelSegments(type), type]);
        return `import type { ${type}${alias ? ` as ${alias}` : ''} } from '${specifier}';`;
    });
    const interfaces = [...contract.options.values()]
        .filter(option => option.properties.length > 0)
        .map(option => {
            const properties = option.properties
                .map(property => {
                    const optional = property.required ? '' : '?';
                    const description = property.description || `The \`${property.name}\` value.`;
                    return `${jsdoc(description, '    ')}    ${property.name}${optional}: ${tsPropertyTypeFor(option, property, modelType)};`;
                })
                .join('\n');
            const progressProperty =
                '    /** Receives progress events for long-running export/import operations. */\n    onProgress?: ProgressCallback;';
            const allProperties = properties
                ? `${properties}\n${progressProperty}`
                : progressProperty;
            const guard =
                option.properties.length > 0
                    ? `\n\n/** Type guard for {@link ${option.name}}. */\n${tsGuard(option)}`
                    : '';
            const description = option.description || `Options for the ${option.name}.`;
            return `${jsdoc(description)}export interface ${option.name} {\n${allProperties}\n}${guard}`;
        })
        .join('\n\n');
    const layerSpecifier = relativeSpecifier(
        ['client'],
        ['client', ...clientSegments('Layer', contract), 'Layer']
    );
    const customImports = [
        `import type { IOContext } from '@tochii/osb-sdk-wasm/types';`,
        `import type { ProgressCallback } from '${relativeSpecifier(['client'], ['..', 'progress'])}';`,
        `import type { Configuration } from '${relativeSpecifier(['client'], ['runtime'])}';`,
        ...(hasLayerUnion ? [`import type { Layer } from '${layerSpecifier}';`] : []),
        ...imports,
    ];
    const customInterfaces = `/**
 * Global options for a Generator runtime.
 */
export interface GeneratorOptions extends GeneratorContextOptions {
    /** The client configuration used to execute generated API requests. */
    configuration?: Configuration | null;
}

/** Type guard for {@link GeneratorOptions}. */
export function isGeneratorOptions(value: unknown): value is GeneratorOptions {
    return typeof value === 'object' && value !== null && ('baseName' in value || 'filesystem' in value || 'height' in value || 'mapsetPath' in value || 'multithreaded' in value || 'name' in value || 'projectPath' in value || 'randomSeed' in value || 'storyboardFolder' in value || 'width' in value || 'configuration' in value);
}

/**
 * Global options for a scoped storyboard runtime.
 */
export interface StoryboardOptions extends GeneratorContextOptions {
    /**
     * Whether to dispose the runtime after the callback completes (default
     * \`true\`). Set to \`false\` to keep the runtime alive for the caller to manage.
     */
    dispose?: boolean;
}

/** Type guard for {@link StoryboardOptions}. */
export function isStoryboardOptions(value: unknown): value is StoryboardOptions {
    return typeof value === 'object' && value !== null && ('baseName' in value || 'filesystem' in value || 'height' in value || 'mapsetPath' in value || 'multithreaded' in value || 'name' in value || 'projectPath' in value || 'randomSeed' in value || 'storyboardFolder' in value || 'width' in value || 'dispose' in value);
}`;
    const text = `${customImports.length ? `${customImports.join('\n')}\n\n` : ''}${interfaces}\n\n${customInterfaces}\n${commandEasingHelpers}`;
    writeFileSync(join(dir, 'options.ts'), text, 'utf8');
}
