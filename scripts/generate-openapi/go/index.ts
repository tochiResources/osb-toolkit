import { cpSync, mkdtempSync, readdirSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { execFormatterWithRetry } from '../fs-retry';
import { runGenerator, targets, templateDir } from '../shared';
import { annotateAllOfInheritance } from '../spec-extensions';
import {
  fixGoObjectDefaults,
  makeGoReadOnlyFieldsReadOnly,
  normalizeGoNames,
  emitGoClient,
} from './post-process';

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
  for (const [name, schema] of Object.entries<any>(document.components?.schemas ?? {})) {
    if (!schema || typeof schema !== 'object') continue;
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
        'packageName=osb,moduleName=github.com/tochiResources/osb-toolkit/packages/go,enumClassPrefix=true,apiNameSuffix=API,removeOperationIdPrefix=true,removeOperationIdPrefixDelimiter=.',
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
    ]);
    const isHandWritten = (file: string) => goKeep.has(file) || file.startsWith('library_');
    for (const file of readdirSync(targets.go)) {
      if (file.endsWith('.go') && !isHandWritten(file)) {
        rmSync(join(targets.go, file));
      }
    }
    for (const file of readdirSync(out)) {
      if (file.endsWith('.go') && !file.endsWith('_test.go')) {
        cpSync(join(out, file), join(targets.go, file), { force: true });
      }
    }
    normalizeGoNames(targets.go);
    makeGoReadOnlyFieldsReadOnly(targets.go);
    fixGoObjectDefaults(targets.go);
    emitGoClient();
    // Format the whole package tree, including the root models/APIs, the
    // emitters' osbClient clients and `clientkit`; `gofmt` recurses directories.
    execFormatterWithRetry('gofmt -w .', targets.go);
    console.log(`openapi: generated Go SDK into ${targets.go}`);
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
