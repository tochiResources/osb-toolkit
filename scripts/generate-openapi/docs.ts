import { mkdirSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import {
    clientName,
    instantCommandFields,
    isValueTag,
    optionFor,
    overloadSets,
    pascal,
    readContract,
    restParamName,
    snake,
} from './osb_client/shared';
import type { Contract, Operation } from './osb_client/shared';
import { root, specPath } from './shared';

/** Where the SDK-scoped OpenAPI documents are written. */
const output = join(root, 'packages', 'openapi', 'sdk');

type Casing = 'camel' | 'pascal' | 'snake';

/** How one SDK names and exposes the shared contract. */
interface SdkProfile {
    id: string;
    language: string;
    package: string;
    version: () => string;
    manifest: string;
    methods: Casing;
    parameters: Casing;
    members: Casing;
    /** Whether the SDK has positional method overloads (otherwise options/constructors only). */
    overloads: boolean;
    /** How the trailing options of an overload are passed. */
    restOptions?: string;
    /** How option structs are built from their required fields, when the SDK has no overloads. */
    constructor?: (option: string) => string;
}

const read = (path: string): string => readFileSync(join(root, path), 'utf8');
const match = (path: string, pattern: RegExp): string => {
    const found = read(path).match(pattern)?.[1];
    if (!found) throw new Error(`docs: no version in ${path}`);
    return found;
};

const profiles: SdkProfile[] = [
    {
        id: 'typescript',
        language: 'TypeScript',
        package: '@tochii/osb-sdk-js',
        version: () => JSON.parse(read('packages/js/package.json')).version,
        manifest: 'packages/js/package.json',
        methods: 'camel',
        parameters: 'camel',
        members: 'camel',
        overloads: true,
        restOptions: 'Omit<Options, positional fields>',
    },
    {
        id: 'wasm',
        language: 'WebAssembly',
        package: '@tochii/osb-sdk-wasm',
        version: () => JSON.parse(read('packages/wasm/package.json')).version,
        manifest: 'packages/wasm/package.json',
        methods: 'camel',
        parameters: 'camel',
        members: 'camel',
        overloads: false,
    },
    {
        id: 'csharp',
        language: 'C#',
        package: 'tochiRes.osbTK',
        version: () =>
            match(
                'packages/csharp/tochiRes.osbTK/tochiRes.osbTK.csproj',
                /<Version>([^<]+)<\/Version>/
            ),
        manifest: 'packages/csharp/tochiRes.osbTK/tochiRes.osbTK.csproj',
        methods: 'pascal',
        parameters: 'camel',
        members: 'pascal',
        overloads: true,
        restOptions: 'Options (positional values take precedence)',
    },
    {
        id: 'java',
        language: 'Java',
        package: 'moe.tochi:osbtk-sdk',
        version: () =>
            match(
                'packages/java/pom.xml',
                /<artifactId>osbtk-sdk<\/artifactId>\s*<version>([^<]+)<\/version>/
            ),
        manifest: 'packages/java/pom.xml',
        methods: 'camel',
        parameters: 'camel',
        members: 'camel',
        overloads: true,
        restOptions: 'Options.Builder (positional values take precedence)',
    },
    {
        id: 'python',
        language: 'Python',
        package: 'osbtk-sdk',
        version: () => match('packages/python/pyproject.toml', /^version\s*=\s*"([^"]+)"/m),
        manifest: 'packages/python/pyproject.toml',
        methods: 'snake',
        parameters: 'camel',
        members: 'camel',
        overloads: true,
        restOptions: 'keyword-only arguments',
    },
    {
        id: 'go',
        language: 'Go',
        package: 'github.com/tochiResources/osb-toolkit/packages/go',
        version: () => match('crates/osb-sdk/Cargo.toml', /^version\s*=\s*"([^"]+)"/m),
        manifest: 'packages/go/go.mod',
        methods: 'pascal',
        parameters: 'camel',
        members: 'pascal',
        overloads: false,
        constructor: option => `New${option}(required fields...)`,
    },
    {
        id: 'rust',
        language: 'Rust',
        package: 'osb-sdk',
        version: () => match('crates/osb-sdk/Cargo.toml', /^version\s*=\s*"([^"]+)"/m),
        manifest: 'crates/osb-sdk/Cargo.toml',
        methods: 'snake',
        parameters: 'snake',
        members: 'snake',
        overloads: false,
        constructor: option => `${option}::new(required fields...) / From<(required fields...)>`,
    },
    {
        id: 'cpp',
        language: 'C++',
        package: 'osbtk',
        version: () => match('packages/cpp/CMakeLists.txt', /project\(osbtk VERSION ([\d.]+)/),
        manifest: 'packages/cpp/CMakeLists.txt',
        methods: 'snake',
        parameters: 'snake',
        members: 'snake',
        overloads: true,
        restOptions: 'Options (positional values take precedence)',
    },
];

function cased(name: string, casing: Casing): string {
    if (casing === 'snake') return snake(name);
    if (casing === 'pascal') return pascal(name);
    return name.charAt(0).toLowerCase() + name.slice(1);
}

/** The SDK-specific description of one operation. */
function operationExtension(
    contract: Contract,
    profile: SdkProfile,
    op: Operation
): Record<string, unknown> {
    const option = op.name === 'configure' ? undefined : optionFor(contract, op);
    const method = cased(op.name, profile.methods);
    const extension: Record<string, unknown> = {
        class: clientName(op.tag),
        method,
        // Stateless library classes expose class-level methods; runtime classes instance methods.
        static: !op.runtime && !isValueTag(op.tag),
        runtime: op.runtime,
    };
    if (
        profile.id === 'typescript' &&
        ((op.tag === 'IO' && !op.name.endsWith('Sync')) ||
            (op.tag === 'Media' && (op.name === 'info' || op.name === 'exportStoryboardVideo')))
    ) {
        extension.async = true;
    }
    if (!option || option.properties.length === 0) return extension;
    extension.options = option.name;
    if (profile.overloads) {
        extension.overloads = overloadSets(op, option).map(set => ({
            parameters: set.map(param => ({
                name: cased(param.name, profile.parameters),
                fields: param.fields,
            })),
            ...(set.rest
                ? {
                      options: {
                          name: cased(restParamName(set), profile.parameters),
                          type: profile.restOptions,
                          fields: set.rest.map(property => property.name),
                      },
                  }
                : {}),
        }));
    } else if (profile.constructor) {
        const required = option.properties.filter(property => property.required);
        if (required.length > 0) {
            extension.constructor = {
                call: profile.constructor(option.name),
                parameters: required.map(property => cased(property.name, profile.parameters)),
                defaults: Object.fromEntries(instantCommandFields(option)),
            };
        }
    }
    return extension;
}

/**
 * Generates one OpenAPI document per SDK from the shared contract. Each keeps
 * the shared paths and schemas, takes the SDK's own package version, and adds
 * `x-osbtk-sdk*` extensions naming the SDK's classes, methods, overloads and
 * members, since the SDKs expose the same contract with different shapes.
 */
export function generateDocs(): void {
    const contract = readContract();
    const operations = new Map<string, Operation>();
    for (const list of contract.operations.values()) {
        for (const op of list) operations.set(`${op.tag}.${op.name}`, op);
    }
    rmSync(output, { recursive: true, force: true });
    mkdirSync(output, { recursive: true });
    const index: Record<string, unknown>[] = [];
    for (const profile of profiles) {
        const spec = JSON.parse(readFileSync(specPath, 'utf8'));
        const contractVersion = spec.info?.version;
        const version = profile.version();
        spec.info = {
            ...spec.info,
            title: `osbTK ${profile.language} SDK`,
            version,
            description: `The osbTK contract as exposed by the ${profile.language} SDK (\`${profile.package}\` ${version}). Operations and schemas carry \`x-osbtk-sdk*\` extensions with the SDK's own class, method, overload and member names.`,
        };
        spec['x-osbtk-sdk'] = {
            id: profile.id,
            language: profile.language,
            package: profile.package,
            version,
            manifest: profile.manifest,
            contractVersion,
            source: 'packages/openapi/osbtk.openapi.json',
            methodCasing: profile.methods,
            parameterCasing: profile.parameters,
            memberCasing: profile.members,
            positionalOverloads: profile.overloads,
        };
        for (const item of Object.values<Record<string, any>>(spec.paths ?? {})) {
            for (const operation of Object.values<any>(item)) {
                const op = operations.get(operation?.operationId);
                if (op) operation['x-osbtk-sdk-method'] = operationExtension(contract, profile, op);
            }
        }
        const applyMemberNames = (schema: any): void => {
            if (!schema || typeof schema !== 'object') return;
            for (const [name, property] of Object.entries<any>(schema.properties ?? {})) {
                const member = cased(name, profile.members);
                if (member !== name && property && typeof property === 'object') {
                    property['x-osbtk-sdk-name'] = member;
                }
            }
            for (const key of ['allOf', 'oneOf', 'anyOf']) {
                for (const part of schema[key] ?? []) applyMemberNames(part);
            }
            applyMemberNames(schema.items);
        };
        for (const schema of Object.values<any>(spec.components?.schemas ?? {})) {
            applyMemberNames(schema);
        }
        const file = `osbtk.${profile.id}.openapi.json`;
        writeFileSync(join(output, file), `${JSON.stringify(spec, null, 2)}\n`, 'utf8');
        index.push({
            id: profile.id,
            language: profile.language,
            package: profile.package,
            version,
            file,
        });
    }
    writeFileSync(
        join(output, 'index.json'),
        `${JSON.stringify({ contract: 'osbtk.openapi.json', sdks: index }, null, 2)}\n`,
        'utf8'
    );
}
