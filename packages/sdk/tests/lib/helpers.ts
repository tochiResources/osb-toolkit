import { readdirSync } from 'node:fs';
import { extname, join } from 'node:path';
import { fileURLToPath } from 'node:url';
export const root = fileURLToPath(new URL('../../../../', import.meta.url));
export const bindings = join(root, 'bindings');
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
  if (
    [
      'Core',
      'Curve',
      'Parsing',
      'Keyframe',
      'Timeline',
      'Color',
      'Command',
      'Origin',
      'Easing',
    ].includes(tag)
  ) {
    return 'core';
  }
  if (
    [
      'Diagnostics',
      'Image',
      'ImageGen',
      'Loop',
      'Media',
      'Optimize',
      'Orientation',
      'Procedural',
      'Subdivision',
      'Text',
    ].includes(tag)
  ) {
    return 'libraries';
  }
  return 'runtime';
}

/** The generated scene-object client inheritance tree shared across SDKs. */
export const sceneObjectParents: Record<string, string> = {
  Node2d: 'Object2d',
  Sprite2d: 'Object2d',
  Line2d: 'Sprite2d',
  Triangle2d: 'Sprite2d',
  Mesh2d: 'Sprite2d',
  Node3d: 'Object3d',
  Sprite3d: 'Object3d',
  Line3d: 'Sprite3d',
  Triangle3d: 'Sprite3d',
  Mesh3d: 'Sprite3d',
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
