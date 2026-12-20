import { readFileSync, readdirSync } from 'node:fs';
import { extname, join } from 'node:path';
import { fileURLToPath } from 'node:url';

import { clientSegments, modelSegments, tagSection } from '../../../../scripts/generate-openapi/layout';

export const root = fileURLToPath(new URL('../../../../', import.meta.url));
export const bindings = join(root, 'packages');
export const specPath = join(bindings, 'openapi/osbtk.openapi.json');

/**
 * The per-test timeout for these suites. Each test scans the generated sources of
 * every SDK language; alone that takes under 2s, but with the whole suite reading
 * files in parallel (as in CI) it can pass 10s, beyond Vitest's 5s default.
 */
export const SOURCE_SCAN_TIMEOUT = 60_000;

const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
  paths: Record<
    string,
    {
      post?: {
        operationId?: string;
        tags?: string[];
        'x-osbtk-runtime'?: boolean;
      };
    }
  >;
};

const operationsByTag = new Map<string, { runtime: boolean }[]>();
for (const item of Object.values(spec.paths)) {
  const operation = item.post;
  if (!operation?.operationId || !operation.tags?.length) continue;
  const tag = operation.tags[0]!;
  const list = operationsByTag.get(tag) ?? [];
  list.push({ runtime: operation['x-osbtk-runtime'] === true });
  operationsByTag.set(tag, list);
}
const contractLayout = { operations: operationsByTag };
const runtimeTags = new Set(
  [...operationsByTag]
    .filter(([, operations]) => operations.some(operation => operation.runtime))
    .map(([tag]) => tag)
);

export function clientSegmentsFor(tag: string): string[] {
  return clientSegments(tag, contractLayout);
}

export function isRuntimeTag(tag: string): boolean {
  return runtimeTags.has(tag);
}

export const contractTags = [...operationsByTag.keys()].sort();

export function tsClientFile(tag: string, base = false): string {
  return join(
    root,
    'packages/js/src/generated/client',
    ...(base ? ['base'] : []),
    ...clientSegmentsFor(tag),
    `${tag}.ts`
  );
}

export function csClientFile(tag: string, base = false): string {
  return join(
    root,
    'packages/csharp/tochiRes.osbTK/src/Client',
    ...(base ? ['Base'] : []),
    ...clientSegmentsFor(tag).map(pascal),
    `${tag}.cs`
  );
}

export function pyClientFile(tag: string, base = false): string {
  return join(
    root,
    'packages/python/osbtk/client',
    ...(base ? ['_base'] : []),
    ...clientSegmentsFor(tag),
    `${snakeCase(tag)}.py`
  );
}

export function javaClientFile(tag: string, base = false): string {
  const section = tagSection(tag, runtimeTags.has(tag));
  return join(
    root,
    'packages/java/src/main/java/moe/tochi/osbtk/client',
    ...(base ? ['base'] : []),
    section,
    `${tag}.java`
  );
}

export function goClientFile(tag: string, base = true): string {
  const section = tagSection(tag, runtimeTags.has(tag));
  return join(
    root,
    'packages/go/osb/client',
    section,
    `${base ? 'base_' : 'client_'}${snakeCase(tag)}.go`
  );
}

export function tsModelFile(name: string): string {
  return join(root, 'packages/js/src/generated', ...modelSegments(name), `${name}.ts`);
}

export function csModelFile(name: string): string {
  const segments = modelSegments(name).slice(1).map(pascal);
  return join(
    root,
    'packages/csharp/tochiRes.osbTK/src/Generated/Model',
    ...segments,
    `${name}.cs`
  );
}

export function pyModelFile(name: string): string {
  return join(
    root,
    'packages/python/osbtk',
    ...modelSegments(name),
    `${snakeCase(name)}.py`
  );
}

export function rustModelFile(name: string): string {
  return join(
    root,
    'crates/osb-sdk/src',
    ...modelSegments(name),
    `${snakeCase(name)}.rs`
  );
}

export const cppClientRoot = join(root, 'packages/cpp/osbtk/osb_client');

export function cppClientFiles(): string[] {
  return filesUnder(cppClientRoot)
    .filter(file => file.endsWith('.hpp'))
    .sort();
}

export function cppClientSource(): string {
  return [join(root, 'packages/cpp/osbtk_osb_client.hpp'), ...cppClientFiles()]
    .map(file => readFileSync(file, 'utf8'))
    .join('\n');
}
const skipped = new Set(['node_modules', 'target', 'build', 'dist', '.git']);
const text = new Set(['.ts', '.cs', '.java', '.py', '.go', '.rs', '.hpp', '.h', '.cpp', '.json']);

export function filesUnder(dir: string): string[] {
  return readdirSync(dir, { withFileTypes: true }).flatMap(entry => {
    if (skipped.has(entry.name)) return [];
    const path = join(dir, entry.name);
    if (entry.isDirectory()) return filesUnder(path);
    return entry.isFile() && text.has(extname(entry.name)) ? [path] : [];
  });
}

export function hasTsDocAbove(lines: string[], index: number): boolean {
  if (index < 1) return false;
  if (!lines[index - 1].trim().endsWith('*/')) return false;
  let start = index - 1;
  while (start >= 0 && !lines[start].includes('/**')) start--;
  if (start < 0) return false;
  const content = lines
    .slice(start, index)
    .join('\n')
    .replace(/\/\*\*|\*\//g, '')
    .replace(/\*/g, '')
    .replace(/\s+/g, '');
  return content.length > 0;
}

export function hasXmlDocAbove(lines: string[], index: number): boolean {
  if (index < 1) return false;
  let cursor = index - 1;
  while (
    cursor >= 0 &&
    (lines[cursor].trim() === '' ||
      lines[cursor].trim().startsWith('[') ||
      lines[cursor].trim().startsWith('#['))
  ) {
    cursor--;
  }
  if (cursor < 0 || !lines[cursor].trim().startsWith('///')) return false;
  const block: string[] = [];
  while (cursor >= 0 && lines[cursor].trim().startsWith('///')) {
    block.unshift(lines[cursor].trim().replace(/^\/\/\/\s?/, ''));
    cursor--;
  }
  const text = block
    .join(' ')
    .replace(/<\/?summary>/g, '')
    .trim();
  return text.length > 0 && /[A-Za-z0-9]/.test(text);
}

export function hasTripleSlashDocAbove(lines: string[], index: number): boolean {
  let cursor = index - 1;
  while (cursor >= 0 && (lines[cursor].trim() === '' || lines[cursor].trim().startsWith('[['))) {
    cursor--;
  }
  if (cursor < 0 || !lines[cursor].trim().startsWith('///')) return false;
  const block: string[] = [];
  while (cursor >= 0 && lines[cursor].trim().startsWith('///')) {
    block.unshift(lines[cursor].trim().replace(/^\/\/\/\s?/, ''));
    cursor--;
  }
  const content = block.join(' ').trim();
  return content.length > 0 && /[A-Za-z0-9]/.test(content);
}

export function hasGoDocAbove(lines: string[], index: number): boolean {
  if (index < 1 || !lines[index - 1].trim().startsWith('//')) return false;
  const block: string[] = [];
  let cursor = index - 1;
  while (cursor >= 0 && lines[cursor].trim().startsWith('//')) {
    block.unshift(lines[cursor].trim().replace(/^\/\/\s?/, ''));
    cursor--;
  }
  const content = block.join(' ').trim();
  return content.length > 0 && /[A-Za-z0-9]/.test(content);
}

export function hasJavadocAbove(lines: string[], index: number): boolean {
  let cursor = index - 1;
  while (cursor >= 0 && (lines[cursor].trim().startsWith('@') || lines[cursor].trim() === '')) {
    cursor--;
  }
  if (cursor < 0 || !lines[cursor].trim().endsWith('*/')) return false;
  let start = cursor;
  while (start >= 0 && !lines[start].includes('/**')) start--;
  if (start < 0) return false;
  const content = lines
    .slice(start, cursor + 1)
    .join('\n')
    .replace(/\/\*\*|\*\//g, '')
    .replace(/\*/g, '')
    .replace(/\s+/g, '');
  return content.length > 0 && /[A-Za-z0-9]/.test(content);
}

export function hasPythonDocString(lines: string[], index: number): boolean {
  let cursor = index + 1;
  while (cursor < lines.length && lines[cursor].trim() === '') cursor++;
  if (cursor >= lines.length) return false;
  const line = lines[cursor].trim();
  if (!line.startsWith('"""')) return false;
  if (line.length > 6 && line.endsWith('"""')) {
    return /[A-Za-z0-9]/.test(line.slice(3, -3));
  }
  if (line.length > 3) return /[A-Za-z0-9]/.test(line.slice(3));
  cursor++;
  const body: string[] = [];
  while (cursor < lines.length && !lines[cursor].includes('"""')) {
    body.push(lines[cursor]);
    cursor++;
  }
  return /[A-Za-z0-9]/.test(body.join(' '));
}

export function snakeCase(name: string): string {
  return name
    .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
    .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
    .toLowerCase();
}

export function pascal(name: string): string {
  return name.charAt(0).toUpperCase() + name.slice(1);
}

export function escapeRegExp(value: string): string {
  return value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
}

export interface OpenApiOperation {
  operationId: string;
  description?: string;
  summary?: string;
  responses: Record<string, { description?: string }>;
}

export interface OpenApiSchema {
  description?: string;
  properties?: Record<
    string,
    {
      description?: string;
      oneOf?: { description?: string; type?: string }[];
      anyOf?: { description?: string; type?: string }[];
      allOf?: { description?: string; type?: string }[];
    }
  >;
}

export function sectionPath(tag: string): string {
  return tagSection(tag, runtimeTags.has(tag));
}

/** The generated scene-object client inheritance tree shared across SDKs. */
export const sceneObjectParents: Record<string, string> = {
  Node2d: 'Object2d',
  Sprite2d: 'Node2d',
  Line2d: 'Sprite2d',
  Triangle2d: 'Sprite2d',
  Mesh2d: 'Sprite2d',
  Animation2d: 'Sprite2d',
  Camera2d: 'Node2d',
  Scene2d: 'Object2d',
  Node3d: 'Object3d',
  Sprite3d: 'Node3d',
  Line3d: 'Sprite3d',
  Triangle3d: 'Sprite3d',
  Mesh3d: 'Sprite3d',
  Animation3d: 'Sprite3d',
  Camera3d: 'Node3d',
  Scene3d: 'Object3d',
};

/** Concatenates one client class's generated source with its ancestor classes. */
export function withSceneAncestors(tag: string, read: (tag: string) => string | undefined): string {
  const parts: string[] = [];
  const seen = new Set<string>();
  let current: string | undefined = tag;
  while (current && !seen.has(current)) {
    seen.add(current);
    const source = read(current);
    if (source) parts.push(source);
    current = sceneObjectParents[current];
  }
  return parts.join('\n');
}
