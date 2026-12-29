import { cpSync, mkdirSync, mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { emitCSharpClient } from '../osb_client';
import { placementCSharp } from '../placement';
import { runGenerator, targets, templateDir } from '../shared';
import { annotateAllOfInheritance, annotateOneOfDispatch } from '../spec-extensions';

const CS_MATH_MODELS = ['Vector2', 'Vector3', 'Vector4', 'Box2', 'Quaternion', 'Color4', 'Matrix4'];

/** Annotates the temporary generation spec for the custom templates. */
function annotateCSharpSpec(document: any): void {
    annotateAllOfInheritance(document);
    const schemas = document.components?.schemas ?? {};
    const flatten = (
        schema: any,
        seen = new Set<string>()
    ): { properties: Record<string, any>; required: Set<string> } => {
        const properties: Record<string, any> = {};
        const required = new Set<string>();
        if (!schema || typeof schema !== 'object') return { properties, required };
        for (const part of schema.allOf ?? []) {
            const ref = part?.$ref?.split('/').pop();
            if (ref) {
                if (seen.has(ref)) continue;
                seen.add(ref);
                const inherited = flatten(schemas[ref], seen);
                Object.assign(properties, inherited.properties);
                for (const key of inherited.required) required.add(key);
            }
            for (const [key, value] of Object.entries<any>(part?.properties ?? {})) {
                properties[key] = value;
            }
            for (const key of part?.required ?? []) required.add(key);
        }
        for (const [key, value] of Object.entries<any>(schema.properties ?? {})) {
            properties[key] = value;
        }
        for (const key of schema.required ?? []) required.add(key);
        return { properties, required };
    };
    const annotate = (name: string, schema: any): void => {
        if (!schema || typeof schema !== 'object') return;
        if (CS_MATH_MODELS.includes(name)) {
            schema[`x-osbtk-cs-math-${name.toLowerCase()}`] = true;
        }
        if (name === 'CubicBezierEasing') schema['x-osbtk-cs-cubic-bezier'] = true;
        if (name === 'Easing') schema['x-osbtk-cs-easing'] = true;
        if (name === 'EasingValue') {
            schema['x-osbtk-cs-easing-value'] = true;
            schema['x-osbtk-cs-implicit-branches'] = ['OsbEasing', 'Easing', 'CubicBezierEasing'];
        }
        if (name === 'Node2dChild') {
            schema['x-osbtk-cs-implicit-branches'] = [
                'StoryboardSprite',
                'StoryboardLayer',
                'Node2d',
            ];
        }
        if (name === 'Node3dChild') {
            schema['x-osbtk-cs-implicit-branches'] = [
                'StoryboardSprite',
                'StoryboardLayer',
                'Node3d',
            ];
        }
        const flattened = flatten(schema);
        const annotated = Object.values<any>(schema.properties ?? {}).some(
            value => value?.['x-osbtk-inherited'] !== undefined
        );
        const effectiveProperties = annotated ? (schema.properties ?? {}) : flattened.properties;
        const own = Object.entries<any>(effectiveProperties).filter(
            ([, value]) => !value?.['x-osbtk-inherited']
        );
        const ownReadWrite = own.filter(([, value]) => !value?.readOnly);
        schema['x-osbtk-cs-has-own-vars'] = ownReadWrite.length > 0;
        const required = annotated ? new Set<string>(schema.required ?? []) : flattened.required;
        const requiredOwn = ownReadWrite
            .map(([property]) => property)
            .filter(property => required.has(property))
            .sort();
        schema['x-osbtk-cs-required-ctor'] =
            requiredOwn.length > 0 &&
            requiredOwn.length !== ownReadWrite.length &&
            name !== 'CubicBezierEasing' &&
            name !== 'Easing';
        for (const part of schema.oneOf ?? []) {
            if (part?.title) annotate(part.title, part);
        }
    };
    for (const [name, schema] of Object.entries<any>(schemas)) {
        annotate(name, schema);
    }
    annotateOneOfDispatch(document);
}

/** Generates the C# SDK (models + one API class per tag + the client). */
export function generateCSharp(): void {
    const out = mkdtempSync(join(tmpdir(), 'osbtk-ogen-'));
    try {
        runGenerator({
            out,
            generator: 'csharp',
            templateDir: templateDir('csharp'),
            transformSpec: annotateCSharpSpec,
            globalProperty: 'models,apis,supportingFiles',
            additionalProperties:
                'packageName=tochiRes.osbTK,library=httpclient,targetFramework=netstandard2.0;net8.0,netCoreProjectFile=true,nullableReferenceTypes=true,generateSyncMethods=true,apiNameSuffix=API,removeOperationIdPrefix=true,removeOperationIdPrefixDelimiter=.',
        });

        const source = join(out, 'src', 'tochiRes.osbTK');
        rmSync(targets.csharp, { recursive: true, force: true });
        mkdirSync(targets.csharp, { recursive: true });
        for (const part of ['Model', 'Api', 'Client']) {
            cpSync(join(source, part), join(targets.csharp, part), { recursive: true });
        }
        placementCSharp(targets.csharp);
        emitCSharpClient();
        console.log(`openapi: generated C# SDK into ${targets.csharp}`);
    } finally {
        rmSync(out, { recursive: true, force: true });
    }
}
