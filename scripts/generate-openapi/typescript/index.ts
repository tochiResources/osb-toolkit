import { cpSync, existsSync, mkdirSync, mkdtempSync, readdirSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { restructureTypeScriptGenerated } from '../post-process/structure';
import { runGenerator, targets, templateDir } from '../shared';
import { annotateAllOfInheritance } from '../spec-extensions';
import { emitStatelessWasmApi, emitTypeScriptClient } from './post-process';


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
  for (const [name, schema] of Object.entries<any>(document.components?.schemas ?? {})) {
    if (!schema || typeof schema !== 'object') continue;
    const math = TS_MATH_MODELS[name];
    if (math) schema[math] = true;
    if (name === 'CubicBezierEasing') schema['x-osbtk-ts-cubic-bezier-factory'] = true;
    if (name === 'Easing') schema['x-osbtk-ts-easing-factory'] = true;
    if (name === 'Node2dChild' || name === 'Node3dChild') {
      schema['x-osbtk-child-union'] = true;
      schema['x-osbtk-child-node'] = name === 'Node2dChild' ? 'Node2d' : 'Node3d';
    }
  }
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
    restructureTypeScriptGenerated(targets.typescript);
    emitTypeScriptClient();
    emitStatelessWasmApi();
    console.log(`openapi: generated TypeScript SDK into ${targets.typescript}`);
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
