#!/usr/bin/env -S tsx
// Generates the SDK reference (`docs/reference/sdk/`) from the per-SDK OpenAPI
// documents in `packages/openapi/sdk/` (written by `yarn openapi`). Each document
// carries `x-osbtk-sdk*` extensions with that SDK's class, method, overload and
// member names, so one page set documents all eight SDKs side by side: a page per
// class (each method with a call per SDK, its parameters and its return type), the
// models grouped by initial letter, and an overview.
//
// The pages are rendered with dbx's `generateMarkdownFile` and formatted with
// `formatGenerated`. The sidebar goes to `docs/reference/sdk/sidebar.json`.
//
// Usage: tsx scripts/generate-sdk-reference.ts
import { mkdirSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { formatGenerated, generateMarkdownFile } from '@deltabox/toolchain/config';

import type { Operation as ContractOperation } from './generate-openapi/osb_client/shared';
import {
    ancestorChain,
    childrenByParent,
    classHierarchy,
    contractOperations,
    flattenSchemas,
    resultTypeText,
} from './sdk-reference-info';
import { repoBlob } from './repo-links';
import type { Schema } from './sdk-reference-info';
import { root } from './sdk-targets';

const sdkDir = join(root, 'packages', 'openapi', 'sdk');
const outDir = join(root, 'docs', 'reference', 'sdk');
const base = '/reference/sdk';

interface Overload {
    parameters: { name: string; fields: string[] }[];
    options?: { name: string; type?: string; fields: string[] };
}

interface MethodExtension {
    class: string;
    method: string;
    static: boolean;
    runtime: boolean;
    async?: boolean;
    options?: string;
    overloads?: Overload[];
    constructor?: { call: string; parameters: string[]; defaults: Record<string, unknown> };
}

/** The extension's `constructor` (an own property: every object inherits one). */
const constructorOf = (method: MethodExtension) =>
    Object.hasOwn(method, 'constructor') ? method.constructor : undefined;

interface SdkInfo {
    id: string;
    language: string;
    package: string;
    version: string;
    methodCasing: string;
    parameterCasing: string;
    memberCasing: string;
    positionalOverloads: boolean;
}

interface Sdk {
    info: SdkInfo;
    spec: Schema;
    /** operationId -> the SDK's method extension. */
    methods: Map<string, MethodExtension>;
}

/** The SDKs in tab order, with the code-fence language of each. */
const LANGUAGES: { id: string; fence: string }[] = [
    { id: 'typescript', fence: 'ts' },
    { id: 'wasm', fence: 'ts' },
    { id: 'csharp', fence: 'csharp' },
    { id: 'java', fence: 'java' },
    { id: 'python', fence: 'python' },
    { id: 'go', fence: 'go' },
    { id: 'rust', fence: 'rust' },
    { id: 'cpp', fence: 'cpp' },
];

// ---- input ---------------------------------------------------------------------

function loadSdks(): Sdk[] {
    const index = JSON.parse(readFileSync(join(sdkDir, 'index.json'), 'utf8')) as {
        sdks: { id: string; file: string }[];
    };
    const byId = new Map(index.sdks.map(entry => [entry.id, entry.file]));
    return LANGUAGES.map(({ id }) => {
        const file = byId.get(id);
        if (!file) throw new Error(`sdk-reference: no ${id} document in ${sdkDir}`);
        const spec = JSON.parse(readFileSync(join(sdkDir, file), 'utf8')) as Schema;
        if (spec.components?.schemas) {
            spec.components.schemas = flattenSchemas(spec.components.schemas);
        }
        const methods = new Map<string, MethodExtension>();
        for (const item of Object.values<Schema>(spec.paths ?? {})) {
            for (const operation of Object.values<Schema>(item)) {
                const extension = operation?.['x-osbtk-sdk-method'] as MethodExtension | undefined;
                if (extension) methods.set(operation.operationId, extension);
            }
        }
        return { info: spec['x-osbtk-sdk'] as SdkInfo, spec, methods };
    });
}

// ---- text ----------------------------------------------------------------------

/** Escapes prose for VitePress (Vue templates): `<`, `>` and `{{` outside code spans. */
function prose(text: string | undefined): string {
    if (!text) return '';
    return text
        .split(/(`[^`]*`)/)
        .map((part, index) =>
            index % 2 === 1
                ? part
                : part
                      .replaceAll('<', '&lt;')
                      .replaceAll('>', '&gt;')
                      .replaceAll('{{', '&#123;&#123;')
        )
        .join('');
}

/** Prose for a table cell: one line, pipes escaped. */
function cell(text: string | undefined): string {
    return prose(text)
        .replace(/\s*\n\s*/g, ' ')
        .replaceAll('|', '\\|');
}

const lowerFirst = (value: string) => value.charAt(0).toLowerCase() + value.slice(1);
const upperFirst = (value: string) => value.charAt(0).toUpperCase() + value.slice(1);
const slug = (value: string) => value.toLowerCase();
const refName = (ref: string) => ref.slice(ref.lastIndexOf('/') + 1);
const modelPage = (name: string) => `${base}/models/${slug(name.charAt(0))}`;
const modelLink = (name: string) => `[${name}](${modelPage(name)}#${name})`;
const classLink = (name: string) => `[${name}](${base}/classes/${slug(name)})`;

/** A schema's type, with models linked. Pipes are escaped, for table cells. */
function typeOf(schema: Schema | undefined): string {
    if (!schema) return '`unknown`';
    if (schema.$ref) return modelLink(refName(schema.$ref));
    const union = schema.oneOf ?? schema.anyOf;
    if (union) return union.map(typeOf).join(' \\| ');
    if (schema.allOf?.length === 1) return typeOf(schema.allOf[0]);
    if (schema.enum)
        return schema.enum.map((value: unknown) => `\`${JSON.stringify(value)}\``).join(' \\| ');
    if (schema.const !== undefined) return `\`${JSON.stringify(schema.const)}\``;
    const types: string[] = Array.isArray(schema.type) ? schema.type : [schema.type ?? 'object'];
    return types
        .map(type => {
            if (type === 'array') return `${typeOf(schema.items)}[]`;
            if (type === 'object') {
                if (
                    schema.additionalProperties &&
                    typeof schema.additionalProperties === 'object'
                ) {
                    return `map<string, ${typeOf(schema.additionalProperties)}>`;
                }
                return '`object`';
            }
            return `\`${type}\``;
        })
        .join(' \\| ');
}

/**
 * A property's name in every SDK, grouped: `` `startTime` (TypeScript, Java) ·
 * `StartTime` (C#, Go) ``. One name for all SDKs is shown alone.
 */
function memberNames(sdks: Sdk[], schemaName: string, property: string): string {
    const groups = new Map<string, string[]>();
    for (const sdk of sdks) {
        const schema = sdk.spec.components?.schemas?.[schemaName];
        const name = schema?.properties?.[property]?.['x-osbtk-sdk-name'] ?? property;
        groups.set(name, [...(groups.get(name) ?? []), sdk.info.language]);
    }
    if (groups.size === 1) return `\`${property}\``;
    return [...groups]
        .map(([name, languages]) => `\`${name}\` (${languages.join(', ')})`)
        .join(' · ');
}

/** A property table of an object schema. */
function propertyTable(sdks: Sdk[], schemaName: string, schema: Schema): string[] {
    const properties = Object.entries<Schema>(schema.properties ?? {});
    if (properties.length === 0) return [];
    const required = new Set<string>(schema.required ?? []);
    return [
        '| Name | Type | Required | Description |',
        '| --- | --- | --- | --- |',
        ...properties.map(
            ([name, property]) =>
                `| ${memberNames(sdks, schemaName, name)} | ${typeOf(property)} | ${required.has(name) ? 'yes' : ''} | ${cell(property.description)} |`
        ),
    ];
}

// ---- methods -------------------------------------------------------------------

/** The arguments of one call, in the SDK's own syntax. */
function callArguments(language: string, method: MethodExtension): string[] {
    if (language === 'go') {
        if (!method.options) return ['ctx'];
        const fields = (constructorOf(method)?.parameters ?? []).map(
            name => `${upperFirst(name)}: ${name}`
        );
        return [`ctx, options.${method.options}{${fields.join(', ')}}`];
    }
    if (language === 'rust') {
        if (!method.options) return [''];
        return [
            constructorOf(method)
                ? `${method.options}::new(${constructorOf(method)!.parameters.join(', ')})`
                : `${method.options}::default()`,
        ];
    }
    if (!method.overloads?.length) return [method.options ? 'options' : ''];
    return method.overloads.map(overload =>
        [
            ...overload.parameters.map(parameter => parameter.name),
            ...(overload.options ? [overload.options.name] : []),
        ].join(', ')
    );
}

/** One line per overload calling the method in one SDK. */
function callLines(language: string, method: MethodExtension, returns: boolean): string[] {
    const separator = language === 'rust' || language === 'cpp' ? '::' : '.';
    const receiver = method.static
        ? language === 'go'
            ? `client.${method.class}.`
            : `${method.class}${separator}`
        : `${language === 'python' || language === 'rust' || language === 'cpp' ? snake(method.class) : lowerFirst(method.class)}.`;
    return callArguments(language, method).map(args => {
        const call = `${receiver}${method.method}(${args})`;
        switch (language) {
            case 'typescript':
                return `${returns ? 'const result = ' : ''}${method.async ? 'await ' : ''}${call};`;
            case 'wasm':
                return `${returns ? 'const result = ' : ''}${call};`;
            case 'csharp':
            case 'java':
                return `${returns ? 'var result = ' : ''}${call};`;
            case 'python':
                return `${returns ? 'result = ' : ''}${call}`;
            case 'go':
                return `${returns ? 'result, _, err' : '_, err'} := ${call}`;
            case 'rust':
                return `${returns ? 'let result = ' : ''}${call}?;`;
            default:
                return `${returns ? 'auto result = ' : ''}${call};`;
        }
    });
}

function snake(value: string): string {
    return value
        .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
        .replace(/([A-Z]+)([A-Z][a-z])/g, '$1_$2')
        .toLowerCase();
}

interface Operation {
    id: string;
    name: string;
    summary?: string;
    description?: string;
    request?: string;
    requestSchema?: Schema;
    response?: Schema;
    responseDescription?: string;
}

/** The operations of the shared contract (from the first SDK document), by class. */
function operationsByClass(sdks: Sdk[]): Map<string, Operation[]> {
    const spec = sdks[0]!.spec;
    const byClass = new Map<string, Operation[]>();
    for (const item of Object.values<Schema>(spec.paths ?? {})) {
        for (const operation of Object.values<Schema>(item)) {
            const extension = operation?.['x-osbtk-sdk-method'] as MethodExtension | undefined;
            if (!extension) continue;
            const requestRef = operation.requestBody?.content?.['application/json']?.schema?.$ref;
            const success = operation.responses?.['200'] ?? operation.responses?.['201'];
            const name = String(operation.operationId).split('.').pop()!;
            const entry: Operation = {
                id: operation.operationId,
                name,
                summary: operation.summary,
                description: operation.description,
                request: requestRef ? refName(requestRef) : undefined,
                requestSchema: requestRef
                    ? spec.components?.schemas?.[refName(requestRef)]
                    : undefined,
                response: success?.content?.['application/json']?.schema,
                responseDescription: success?.description,
            };
            byClass.set(extension.class, [...(byClass.get(extension.class) ?? []), entry]);
        }
    }
    for (const list of byClass.values()) list.sort((a, b) => a.name.localeCompare(b.name));
    return new Map([...byClass].sort(([a], [b]) => a.localeCompare(b)));
}

type Kind = 'library' | 'runtime' | 'value';

function kindOf(sdks: Sdk[], operations: Operation[]): Kind {
    const method = sdks[0]!.methods.get(operations[0]!.id)!;
    if (method.runtime) return 'runtime';
    return method.static ? 'library' : 'value';
}

const KIND_TEXT: Record<Kind, string> = {
    library: 'A library class: its methods are called on the class itself.',
    runtime:
        'A runtime object: its methods are called on an instance, which holds its state in the native engine.',
    value: 'A value type: its methods are called on a value and return a new one.',
};

interface ClassTree {
    ancestors: Map<string, string[]>;
    derived: Map<string, string[]>;
}

function classPage(
    sdks: Sdk[],
    name: string,
    operations: Operation[],
    contractOps: Map<string, ContractOperation>,
    tree: ClassTree
): string {
    const lines: string[] = [KIND_TEXT[kindOf(sdks, operations)], ''];
    const ancestors = tree.ancestors.get(name) ?? [];
    if (ancestors.length > 0) {
        lines.push(`Inherits ${ancestors.map(classLink).join(' → ')}.`, '');
    }
    const derived = tree.derived.get(name) ?? [];
    if (derived.length > 0) {
        lines.push(`Derived classes: ${derived.map(classLink).join(', ')}.`, '');
    }
    lines.push('| Method | Summary |', '| --- | --- |');
    for (const op of operations) lines.push(`| [${op.name}](#${op.name}) | ${cell(op.summary)} |`);
    for (const op of operations) {
        lines.push('', `## ${op.name} {#${op.name}}`, '');
        const text = op.description ?? op.summary;
        if (text) lines.push(prose(text), '');
        const contractOp = contractOps.get(op.id);
        const resultType = contractOp
            ? resultTypeText(contractOp, classLink, modelLink)
            : typeOf(op.response).replaceAll('\\|', '|');
        const returns = resultType !== null;
        lines.push('::: code-group', '');
        for (const { id, fence } of LANGUAGES) {
            const sdk = sdks.find(entry => entry.info.id === id)!;
            const method = sdk.methods.get(op.id);
            if (!method) continue;
            lines.push(
                `\`\`\`${fence} [${sdk.info.language}]`,
                ...callLines(id, method, returns),
                '```',
                ''
            );
        }
        lines.push(':::', '');
        const options = sdks[0]!.methods.get(op.id)?.options;
        if (op.requestSchema && Object.keys(op.requestSchema.properties ?? {}).length > 0) {
            lines.push(
                `**Parameters**${options ? ` (the fields of \`${options}\`)` : ''}`,
                '',
                ...propertyTable(sdks, op.request!, op.requestSchema),
                ''
            );
        }
        lines.push(
            returns
                ? `**Returns** ${resultType}${op.responseDescription ? `: ${prose(op.responseDescription)}` : ''}`
                : '**Returns** nothing.'
        );
    }
    return lines.join('\n');
}

// ---- models --------------------------------------------------------------------

function modelSection(
    sdks: Sdk[],
    name: string,
    schema: Schema,
    modelParents: Map<string, string>,
    modelDerived: Map<string, string[]>
): string[] {
    const lines = [`## ${name} {#${name}}`, ''];
    if (schema.description) lines.push(prose(schema.description), '');
    const ancestors = ancestorChain(modelParents, name);
    if (ancestors.length > 0) {
        lines.push(`Inherits ${ancestors.map(modelLink).join(' → ')}.`, '');
    }
    const derived = modelDerived.get(name) ?? [];
    if (derived.length > 0) {
        lines.push(`Derived models: ${derived.map(modelLink).join(', ')}.`, '');
    }
    if (schema.enum) {
        lines.push(`One of ${typeOf(schema).replaceAll('\\|', '|').replaceAll(' | ', ', ')}.`, '');
    } else if (schema.oneOf ?? schema.anyOf) {
        lines.push(`One of ${typeOf(schema).replaceAll(' \\| ', ', ')}.`, '');
    } else if (schema.properties) {
        lines.push(...propertyTable(sdks, name, schema), '');
    } else {
        lines.push(`A ${typeOf(schema).replaceAll('\\|', '|')}.`, '');
    }
    return lines;
}

// ---- pages ---------------------------------------------------------------------

async function page(path: string, title: string, body: string, outline?: number[]): Promise<void> {
    const markdown = generateMarkdownFile({ title, body, ...(outline ? { outline } : {}) });
    const formatted = await formatGenerated(markdown, { fileName: 'page.md' });
    mkdirSync(join(path, '..'), { recursive: true });
    writeFileSync(path, formatted);
}

async function main(): Promise<void> {
    const sdks = loadSdks();
    const classes = operationsByClass(sdks);
    const schemas = sdks[0]!.spec.components?.schemas ?? {};
    const classTree = classHierarchy();
    const contractOps = contractOperations();
    const modelParents = new Map<string, string>();
    for (const [name, schema] of Object.entries(schemas)) {
        const parent = schema['x-osbtk-parent'];
        if (parent) modelParents.set(name, parent);
    }
    const modelDerived = childrenByParent(modelParents);
    rmSync(outDir, { recursive: true, force: true });

    const kinds: Record<Kind, string[]> = { library: [], runtime: [], value: [] };
    for (const [name, operations] of classes) {
        kinds[kindOf(sdks, operations)].push(name);
        await page(
            join(outDir, 'classes', `${slug(name)}.md`),
            name,
            classPage(sdks, name, operations, contractOps, classTree),
            [2]
        );
    }

    const letters = new Map<string, string[]>();
    for (const name of Object.keys(schemas).sort((a, b) => a.localeCompare(b))) {
        const letter = name.charAt(0).toUpperCase();
        letters.set(letter, [...(letters.get(letter) ?? []), name]);
    }
    for (const [letter, names] of letters) {
        const body = names
            .flatMap(name => modelSection(sdks, name, schemas[name]!, modelParents, modelDerived))
            .join('\n');
        await page(join(outDir, 'models', `${slug(letter)}.md`), `Models · ${letter}`, body, [2]);
    }

    const overview = [
        'Every SDK exposes the same classes and models, generated from one contract',
        `([\`packages/openapi/osbtk.openapi.json\`](${repoBlob}/packages/openapi/osbtk.openapi.json)). Each class page shows every method`,
        'as a call in each SDK, with its parameters and its return type; the models',
        'list each field under its name in each SDK.',
        '',
        'Factories return the concrete runtime class (for example `Layer2d.createSprite`',
        'returns `Sprite2d`, not the generic `Object2d` base). Runtime classes mirror the',
        'native value hierarchy: `Object2d` → `Node2d` → `Sprite2d`, with `Line2d`,',
        '`Triangle2d`, `Mesh2d` and `Animation2d` derived from `Sprite2d`; `Camera2d` derives',
        'from `Node2d` and `Scene2d` from `Object2d` via `StoryboardObjectScene2d`, and the 3D',
        'classes mirror the same tree from `Object3d`. Class and model pages list inherited',
        'and derived types; methods',
        'and fields inherited from a base type are documented on the base page.',
        '',
        '## SDKs',
        '',
        '| SDK | Package | Version | Methods | Parameters | Members | Positional overloads |',
        '| --- | --- | --- | --- | --- | --- | --- |',
        ...sdks.map(
            ({ info }) =>
                `| ${info.language} | \`${info.package}\` | ${info.version} | ${info.methodCasing} | ${info.parameterCasing} | ${info.memberCasing} | ${info.positionalOverloads ? 'yes' : 'no (options structs)'} |`
        ),
        '',
        'Go calls take a `context.Context` and an options struct; Rust calls take an',
        'options struct (`::new` takes its required fields) and return a `Result`;',
        'WebAssembly calls take a `StatelessRequest` options object and run synchronously.',
        '',
        ...(['library', 'runtime', 'value'] as Kind[]).flatMap(kind => [
            `## ${{ library: 'Libraries', runtime: 'Runtime objects', value: 'Values' }[kind]}`,
            '',
            KIND_TEXT[kind],
            '',
            kinds[kind]
                .map(name => `${classLink(name)} (${classes.get(name)!.length})`)
                .join(' · '),
            '',
        ]),
        '## Models',
        '',
        `${Object.keys(schemas).length} models: ${[...letters.keys()].map(letter => `[${letter}](${base}/models/${slug(letter)})`).join(' · ')}`,
    ].join('\n');
    await page(join(outDir, 'index.md'), 'SDK reference', overview);

    const sidebar = [
        { text: 'Overview', link: `${base}/` },
        ...(['library', 'runtime', 'value'] as Kind[]).map(kind => ({
            text: { library: 'Libraries', runtime: 'Runtime objects', value: 'Values' }[kind],
            collapsed: true,
            items: kinds[kind].map(name => ({ text: name, link: `${base}/classes/${slug(name)}` })),
        })),
        {
            text: 'Models',
            collapsed: true,
            items: [...letters.keys()].map(letter => ({
                text: letter,
                link: `${base}/models/${slug(letter)}`,
            })),
        },
    ];
    writeFileSync(join(outDir, 'sidebar.json'), `${JSON.stringify(sidebar, null, 2)}\n`);
    console.log(
        `sdk-reference: ${classes.size} classes, ${Object.keys(schemas).length} models, ${sdks.length} SDKs -> ${outDir}`
    );
}

await main();
