import { cpSync, mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { execFormatterWithRetry } from '../fs-retry';
import { emitRustOsbClient } from '../osb_client';
import { placementRust } from '../placement';
import { root, runGenerator, targets, templateDir } from '../shared';

const RUST_FIXED_MODELS: Record<string, string> = {
    CubicBezierEasing: 'cubic-bezier',
    Easing: 'easing',
    EasingValue: 'easing-value',
    Box2: 'box2',
};

const RUST_MATH_MODELS = ['Vector2', 'Vector3', 'Vector4', 'Quaternion', 'Color4'];

const RUST_IMPL_MODELS: Record<string, string> = {
    BakedValueScalar: 'baked-value-scalar',
    BakedValueVector2: 'baked-value-vector2',
    CommandValueScalar: 'command-value-scalar',
    CommandValueVector2: 'command-value-vector2',
    CommandValueColor: 'command-value-color',
    CommandValueParameter: 'command-value-parameter',
    CommandValueNone: 'command-value-none',
    CommandValue: 'command-value',
};

const RUST_COPY_MODELS = new Set(['Vector2', 'Vector3', 'Vector4', 'Quaternion', 'Color4']);

/** Annotates the temporary generation spec for the custom templates. */
function annotateRustSpec(document: any): void {
    const schemas = document.components?.schemas ?? {};
    const annotate = (name: string, schema: any): void => {
        if (!schema || typeof schema !== 'object') return;
        const fixed = RUST_FIXED_MODELS[name];
        if (fixed) {
            schema['x-osbtk-rust-fixed'] = true;
            schema[`x-osbtk-rust-fixed-${fixed}`] = true;
        }
        if (RUST_MATH_MODELS.includes(name)) {
            schema[`x-osbtk-rust-math-${name.toLowerCase()}`] = true;
        }
        if (RUST_COPY_MODELS.has(name)) schema['x-osbtk-rust-copy'] = true;
        if (name === 'Matrix4') {
            schema['x-osbtk-rust-matrix4'] = true;
            schema['x-osbtk-rust-no-default-derive'] = true;
        }
        const impl = RUST_IMPL_MODELS[name];
        if (impl) schema[`x-osbtk-rust-impl-${impl}`] = true;
        if (name === 'Node2dChild' || name === 'Node3dChild') {
            schema['x-osbtk-rust-child-union'] = true;
            schema['x-osbtk-rust-child-node'] = name === 'Node2dChild' ? 'Node2d' : 'Node3d';
        }
        const required = new Set<string>(schema.required ?? []);
        for (const [property, definition] of Object.entries<any>(schema.properties ?? {})) {
            if (!definition || typeof definition !== 'object') continue;
            if (definition.readOnly) {
                definition['x-osbtk-rust-readonly-required'] = required.has(property);
                const rawDefault = definition.default;
                definition['x-osbtk-rust-default'] =
                    rawDefault === undefined
                        ? 'Default::default()'
                        : typeof rawDefault === 'string'
                          ? `${JSON.stringify(rawDefault)}.to_string()`
                          : String(rawDefault);
            }
        }
        for (const part of schema.oneOf ?? []) {
            if (part?.title) annotate(part.title, part);
        }
    };
    for (const [name, schema] of Object.entries<any>(schemas)) annotate(name, schema);
}

/** Generates the Rust SDK models (the client/runtime are hand-written). */
export function generateRust(): void {
    const out = mkdtempSync(join(tmpdir(), 'osbtk-ogen-rust-'));
    try {
        runGenerator({
            out,
            generator: 'rust',
            templateDir: templateDir('rust'),
            transformSpec: annotateRustSpec,
            globalProperty: 'models,supportingFiles',
            additionalProperties:
                'packageName=osb_sdk,packageVersion=0.1.0,hideGenerationTimestamp=true',
        });

        // Only the generated models are used; `lib.rs`/`client.rs`/`runtime.rs`
        // are hand-written and live beside them.
        rmSync(targets.rust, { recursive: true, force: true });
        cpSync(join(out, 'src', 'models'), targets.rust, { recursive: true });
        placementRust(targets.rust);
        emitRustOsbClient();
        execFormatterWithRetry('cargo fmt -p osb-sdk', root);
        console.log(`openapi: generated Rust SDK models into ${targets.rust}`);
    } finally {
        rmSync(out, { recursive: true, force: true });
    }
}
