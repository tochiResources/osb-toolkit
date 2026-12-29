import { cpSync, mkdtempSync, readdirSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { execFormatterWithRetry } from '../fs-retry';
import { emitGoClient } from '../osb_client';
import { runGenerator, targets, templateDir } from '../shared';
import { annotateAllOfInheritance, annotateOneOfDispatch } from '../spec-extensions';

const GO_MATH_MODELS: Record<string, string> = {
    Vector2: 'vector2',
    Vector3: 'vector3',
    Vector4: 'vector4',
    Box2: 'box2',
    Quaternion: 'quaternion',
    Color4: 'color4',
    Matrix4: 'matrix4',
};

const GO_CUSTOM_CONSTRUCTORS: Record<string, string> = {
    Vector4: 'vector4',
    Color4: 'color4',
    Quaternion: 'quaternion',
    Box2: 'box2',
    CubicBezierEasing: 'cubic-bezier',
    Easing: 'easing',
};

/** Annotates the temporary generation spec for the custom templates. */
function annotateGoSpec(document: any): void {
    annotateAllOfInheritance(document);
    annotateOneOfDispatch(document);
    const annotate = (name: string, schema: any): void => {
        if (!schema || typeof schema !== 'object') return;
        const math = GO_MATH_MODELS[name];
        if (math) {
            schema[`x-osbtk-go-${math}`] = true;
            if (name !== 'Box2') schema['x-osbtk-go-uses-math'] = true;
        }
        const ctor = GO_CUSTOM_CONSTRUCTORS[name];
        if (ctor) {
            schema['x-osbtk-go-custom-constructor'] = true;
            schema[`x-osbtk-go-ctor-${ctor}`] = true;
        }
        if (name === 'EasingValue') schema['x-osbtk-go-easing-value-helpers'] = true;
        const resolveGoPropertyName = (name: string): string => {
            const pem = name.charAt(0).toUpperCase() + name.slice(1);
            const properties = Object.keys(schema.properties ?? {});
            const collides = properties.some(other => {
                if (other === name) return false;
                const otherName = other.charAt(0).toUpperCase() + other.slice(1);
                return ['Get', 'Set', 'Has', 'Unset'].some(
                    prefix => `${prefix}${otherName}` === pem
                );
            });
            return collides ? `${pem}Value` : pem;
        };
        for (const [propertyName, definition] of Object.entries<any>(schema.properties ?? {})) {
            if (!definition || typeof definition !== 'object') continue;
            const renamed = resolveGoPropertyName(propertyName);
            const natural = propertyName.charAt(0).toUpperCase() + propertyName.slice(1);
            if (renamed !== natural) {
                definition['x-osbtk-go-field-name'] = renamed;
            }
            if (
                definition.default !== null &&
                typeof definition.default === 'object' &&
                !Array.isArray(definition.default)
            ) {
                definition['x-osbtk-go-skip-default'] = true;
            }
        }
        for (const part of schema.oneOf ?? []) {
            if (part?.title) annotate(part.title, part);
        }
    };
    for (const [name, schema] of Object.entries<any>(document.components?.schemas ?? {})) {
        annotate(name, schema);
    }
    for (const item of Object.values<any>(document.paths ?? {})) {
        for (const operation of Object.values<any>(item)) {
            if (!operation || typeof operation !== 'object' || !operation.operationId) continue;
            const raw = String(operation.operationId);
            const method = raw.includes('.') ? raw.slice(raw.lastIndexOf('.') + 1) : raw;
            operation['x-osbtk-go-execute'] = method.charAt(0).toLowerCase() + method.slice(1);
        }
    }
}

/** Generates the Go SDK (models + one service per tag + the client). */
export function generateGo(): void {
    const out = mkdtempSync(join(tmpdir(), 'osb-ogen-go-'));
    try {
        runGenerator({
            out,
            generator: 'go',
            templateDir: templateDir('go'),
            transformSpec: annotateGoSpec,
            globalProperty: 'models,apis,supportingFiles',
            additionalProperties:
                'packageName=osb,moduleName=github.com/tochiResources/osb-toolkit/packages/go,enumClassPrefix=true,apiNameSuffix=,removeOperationIdPrefix=true,removeOperationIdPrefixDelimiter=.',
        });

        // The hand-written `native*.go`/`bridge.go`/`sdk.go`/`library_*.go`/
        // `sdk_test.go` stay; stale generated files are removed before the fresh
        // ones are copied.
        const goKeep = new Set([
            'native.go',
            'native_windows.go',
            'native_unix.go',
            'bridge.go',
            'sdk.go',
            'sdk_test.go',
            'session.go',
            'wire.go',
            'wire_test.go',
        ]);
        const isHandWritten = (file: string) => goKeep.has(file) || file.startsWith('library_');
        for (const file of readdirSync(targets.go)) {
            if (file.endsWith('.go') && !isHandWritten(file)) {
                rmSync(join(targets.go, file));
            }
        }
        for (const file of readdirSync(out)) {
            if (file.endsWith('.go') && !file.endsWith('_test.go')) {
                const target = file.startsWith('api_') ? file.slice('api_'.length) : file;
                cpSync(join(out, file), join(targets.go, target), { force: true });
            }
        }
        emitGoClient();
        // Format the whole package tree, including the root models/APIs, the
        // emitters' osbClient clients and `clientkit`; `gofmt` recurses directories.
        execFormatterWithRetry('gofmt -w .', targets.go);
        console.log(`openapi: generated Go SDK into ${targets.go}`);
    } finally {
        rmSync(out, { recursive: true, force: true });
    }
}
