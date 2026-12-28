import {
    cpSync,
    existsSync,
    mkdirSync,
    mkdtempSync,
    readdirSync,
    readFileSync,
    rmSync,
    writeFileSync,
} from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { modelSegments, relativeSpecifier } from '../layout';
import { emitTypeScriptClient } from '../osb_client';
import { placementTypeScript } from '../placement';
import { runGenerator, targets, templateDir } from '../shared';
import { annotateAllOfInheritance } from '../spec-extensions';
import { emitStatelessWasmApi } from './stateless';

const TS_MATH_MODELS: Record<string, string> = {
    Vector2: 'x-osbtk-ts-vector2',
    Vector3: 'x-osbtk-ts-vector3',
    Vector4: 'x-osbtk-ts-vector4',
    Box2: 'x-osbtk-ts-box2',
    Quaternion: 'x-osbtk-ts-quaternion',
    Color4: 'x-osbtk-ts-color4',
    Matrix4: 'x-osbtk-ts-matrix4',
};

const TS_ASYNC_OPERATIONS = new Set(['Media.info', 'Media.exportStoryboardVideo']);

/** Annotates the temporary generation spec for the custom templates. */
function annotateTypeScriptSpec(document: any): void {
    annotateAllOfInheritance(document);
    for (const item of Object.values<any>(document.paths ?? {})) {
        for (const operation of Object.values<any>(item)) {
            if (operation?.operationId && TS_ASYNC_OPERATIONS.has(operation.operationId)) {
                operation['x-osbtk-async'] = true;
            }
        }
    }
    const schemas = document.components?.schemas ?? {};
    const flatten = (schema: any, seen = new Set<string>()): Record<string, any> => {
        const properties: Record<string, any> = {};
        if (!schema || typeof schema !== 'object') return properties;
        for (const part of schema.allOf ?? []) {
            const ref = part?.$ref?.split('/').pop();
            if (ref) {
                if (seen.has(ref)) continue;
                seen.add(ref);
                Object.assign(properties, flatten(schemas[ref], seen));
            }
            Object.assign(properties, part?.properties ?? {});
        }
        Object.assign(properties, schema.properties ?? {});
        return properties;
    };
    const collectRefs = (schema: any, refs: Set<string>): void => {
        if (!schema || typeof schema !== 'object') return;
        const ref = schema.$ref?.split('/').pop();
        if (ref) refs.add(ref);
        for (const value of Object.values<any>(schema.properties ?? {})) collectRefs(value, refs);
        if (schema.items) collectRefs(schema.items, refs);
        if (schema.additionalProperties && typeof schema.additionalProperties === 'object') {
            collectRefs(schema.additionalProperties, refs);
        }
        for (const key of ['allOf', 'oneOf', 'anyOf']) {
            for (const part of schema[key] ?? []) {
                if (part?.title && !part.$ref) refs.add(part.title);
                collectRefs(part, refs);
            }
        }
    };
    const annotate = (name: string, schema: any): void => {
        if (!schema || typeof schema !== 'object') return;
        const math = TS_MATH_MODELS[name];
        if (math) schema[math] = true;
        if (name === 'CubicBezierEasing') schema['x-osbtk-ts-cubic-bezier-factory'] = true;
        if (name === 'Easing') schema['x-osbtk-ts-easing-factory'] = true;
        if (name === 'Node2dChild' || name === 'Node3dChild') {
            schema['x-osbtk-child-union'] = true;
            schema['x-osbtk-child-node'] = name === 'Node2dChild' ? 'Node2d' : 'Node3d';
        }
        const fromDir = modelSegments(name);
        schema['x-osbtk-ts-runtime'] = relativeSpecifier(fromDir, ['runtime']);
        if (schema['x-osbtk-parent']) {
            schema['x-osbtk-ts-parent-import'] = relativeSpecifier(fromDir, [
                ...modelSegments(schema['x-osbtk-parent']),
                schema['x-osbtk-parent'],
            ]);
        }
        const refs = new Set<string>();
        if (Array.isArray(schema.oneOf)) {
            for (const part of schema.oneOf) {
                const ref = part?.$ref?.split('/').pop();
                if (ref) refs.add(ref);
                else if (part?.title) refs.add(part.title);
                else if (part?.items) {
                    const itemRef = part.items.$ref?.split('/').pop();
                    if (itemRef) refs.add(itemRef);
                    else if (part.items.title) refs.add(part.items.title);
                }
            }
        } else {
            collectRefs(schema, refs);
            const annotatedSchema = Object.values<any>(schema.properties ?? {}).some(
                value => value?.['x-osbtk-inherited'] !== undefined
            );
            const effectiveProperties = annotatedSchema
                ? (schema.properties ?? {})
                : flatten(schema);
            for (const definition of Object.values<any>(effectiveProperties)) {
                collectRefs(definition, refs);
            }
        }
        if (schema['x-osbtk-parent']) refs.add(schema['x-osbtk-parent']);
        refs.delete(name);
        schema['x-osbtk-ts-imports'] = [...refs]
            .sort((a, b) => a.localeCompare(b))
            .map(ref => ({
                name: ref,
                path: relativeSpecifier(fromDir, [...modelSegments(ref), ref]),
            }));
        for (const part of schema.oneOf ?? []) {
            if (part?.title && !part.$ref) annotate(part.title, part);
        }
    };
    for (const [name, schema] of Object.entries<any>(schemas)) annotate(name, schema);
}

export function generateTypeScript(): void {
    const out = mkdtempSync(join(tmpdir(), 'osbtk-ogen-ts-'));
    try {
        runGenerator({
            out,
            generator: 'typescript-fetch',
            templateDir: templateDir('typescript-fetch'),
            transformSpec: annotateTypeScriptSpec,
            globalProperty: 'models,apis,supportingFiles',
            additionalProperties:
                'npmName=@tochii/osb-sdk-js,npmVersion=0.1.0,supportsES6=true,typescriptThreePlus=true,useSingleRequestParameter=false,apiNameSuffix=API,removeOperationIdPrefix=true,removeOperationIdPrefixDelimiter=.',
        });

        const bridgePath = join(targets.typescript, 'bridge.ts');
        const bridgeSource = existsSync(bridgePath) ? readFileSync(bridgePath, 'utf8') : undefined;
        rmSync(targets.typescript, { recursive: true, force: true });
        mkdirSync(targets.typescript, { recursive: true });
        cpSync(join(out, 'src'), targets.typescript, { recursive: true });
        if (bridgeSource !== undefined) writeFileSync(bridgePath, bridgeSource, 'utf8');
        // `typescript-fetch` hardcodes the plural `apis/` folder (its
        // `--api-package` option is ignored). Move it to the singular `api/` to
        // match the other SDKs. Copy+remove is reliable on Windows where a rename
        // can fail with EPERM while an editor or scanner holds the directory.
        const apisDir = join(targets.typescript, 'apis');
        const apiDir = join(targets.typescript, 'api');
        rmSync(apiDir, { recursive: true, force: true });
        cpSync(apisDir, apiDir, { recursive: true });
        rmSync(apisDir, { recursive: true, force: true });
        const barrelPath = join(targets.typescript, 'index.ts');
        writeFileSync(
            barrelPath,
            readFileSync(barrelPath, 'utf8')
                .replaceAll("'./apis/index'", "'./api/index'")
                .replaceAll("'./apis'", "'./api'"),
            'utf8'
        );
        placementTypeScript(targets.typescript);
        emitTypeScriptClient();
        emitStatelessWasmApi();
        console.log(`openapi: generated TypeScript SDK into ${targets.typescript}`);
    } finally {
        rmSync(out, { recursive: true, force: true });
    }
}
