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

import { restructureTypeScriptGenerated } from '../post-process/structure';
import { runGenerator, targets } from '../shared';
import {
  documentTypeScriptModels,
  emitStatelessWasmApi,
  emitTypeScriptClient,
  extendTypeScriptErrors,
  protectTransport,
} from './post-process';

/** Makes the child oneOf unions dispatch by JSON shape instead of required-field guards. */
function fixChildUnionModels(modelsDir: string): void {
  const unions: { name: string; node: string; label: string }[] = [
    { name: 'Node2dChild', node: 'Node2d', label: '2D' },
    { name: 'Node3dChild', node: 'Node3d', label: '3D' },
  ];
  for (const union of unions) {
    const path = join(modelsDir, `${union.name}.ts`);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    const fromMarker = `export function ${union.name}FromJSONTyped(json: any, ignoreDiscriminator: boolean): ${union.name} {`;
    const toMarker = `export function ${union.name}ToJSONTyped(value?: ${union.name} | null, ignoreDiscriminator: boolean = false): any {`;
    const fromStart = text.indexOf(fromMarker);
    const toStart = text.indexOf(toMarker);
    if (fromStart < 0 || toStart < 0) continue;
    const fromEnd = text.indexOf('\n}\n', fromStart);
    const toEnd = text.indexOf('\n}\n', toStart);
    if (fromEnd < 0 || toEnd < 0) continue;
    const fromBody = `${fromMarker}
    if (json == null) {
        return json;
    }
    if (typeof json !== 'object') {
        return json;
    }
    if ('texturePath' in json) {
        return StoryboardSpriteFromJSONTyped(json, true);
    }
    if ('sprites' in json || 'identifier' in json) {
        return StoryboardLayerFromJSONTyped(json, true);
    }
    return ${union.node}FromJSONTyped(json, true);
}`;
    const toBody = `${toMarker}
    if (value == null) {
        return value;
    }
    if (typeof value !== 'object') {
        return value;
    }
    if ('texturePath' in value) {
        return StoryboardSpriteToJSON(value as StoryboardSprite);
    }
    if ('sprites' in value || 'identifier' in value) {
        return StoryboardLayerToJSON(value as StoryboardLayer);
    }
    return ${union.node}ToJSON(value as ${union.node});
}`;
    text = `${text.slice(0, fromStart)}${fromBody}${text.slice(fromEnd + 3)}`;
    const shiftedToStart = text.indexOf(toMarker);
    const shiftedToEnd = text.indexOf('\n}\n', shiftedToStart);
    if (shiftedToStart >= 0 && shiftedToEnd >= 0) {
      text = `${text.slice(0, shiftedToStart)}${toBody}${text.slice(shiftedToEnd + 3)}`;
    }
    writeFileSync(path, text, 'utf8');
  }
}

/** Generates the TypeScript SDK and normalizes its folder/barrel names. */
export function generateTypeScript(): void {
  const out = mkdtempSync(join(tmpdir(), 'osbtk-ogen-ts-'));
  try {
    runGenerator({
      out,
      generator: 'typescript-fetch',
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
    // The generator names each operation's parameter interface after the
    // method alone (`InfoRequest`), which collides when two classes share a
    // method name (e.g. `Image.info` and `Media.info`). The generator has
    // already kept these names clear of models, so qualifying them with the
    // class (as `Api<Class><Name>`) is both unique and model-safe.
    const apisDir = join(targets.typescript, 'apis');
    for (const file of readdirSync(apisDir)) {
      if (!file.endsWith('.ts') || file === 'index.ts') {
        continue;
      }
      const path = join(apisDir, file);
      const className = file.slice(0, -'.ts'.length);
      let text = readFileSync(path, 'utf8');
      for (const match of text.matchAll(/^export interface (\w+)/gm)) {
        text = text.replace(new RegExp(`\\b${match[1]}\\b`, 'g'), `Api${className}${match[1]}`);
      }
      writeFileSync(path, text, 'utf8');
    }
    // `typescript-fetch` hardcodes the plural `apis/` folder (its
    // `--api-package` option is ignored). Move it to the singular `api/` to
    // match the other SDKs. Copy+remove is reliable on Windows where a rename
    // can fail with EPERM while an editor or scanner holds the directory.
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
    documentTypeScriptModels(join(targets.typescript, 'models'));
    fixChildUnionModels(join(targets.typescript, 'models'));
    protectTransport(join(targets.typescript, 'api'));
    extendTypeScriptErrors(join(targets.typescript, 'runtime.ts'));
    restructureTypeScriptGenerated(targets.typescript);
    emitTypeScriptClient();
    emitStatelessWasmApi();
    console.log(`openapi: generated TypeScript SDK into ${targets.typescript}`);
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
