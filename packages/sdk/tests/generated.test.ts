import { existsSync, readdirSync, readFileSync } from 'node:fs';
import { extname, join, relative } from 'node:path';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

const root = fileURLToPath(new URL('../../../', import.meta.url));
const bindings = join(root, 'bindings');
const skipped = new Set(['node_modules', 'target', 'build', 'dist', '.git']);
const text = new Set(['.ts', '.cs', '.java', '.py', '.go', '.rs', '.hpp', '.h', '.cpp', '.json']);

function filesUnder(dir: string): string[] {
  return readdirSync(dir, { withFileTypes: true }).flatMap(entry => {
    if (skipped.has(entry.name)) return [];
    const path = join(dir, entry.name);
    if (entry.isDirectory()) return filesUnder(path);
    return entry.isFile() && text.has(extname(entry.name)) ? [path] : [];
  });
}

interface OpenApiOperation {
  operationId: string;
  description?: string;
  summary?: string;
  responses: Record<string, { description?: string }>;
}

interface OpenApiSchema {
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

describe('generated OpenAPI documentation', () => {
  const spec = JSON.parse(
    readFileSync(join(root, 'bindings/openapi/osbtk.openapi.json'), 'utf8')
  ) as {
    paths: Record<string, { post?: OpenApiOperation }>;
    components: { schemas: Record<string, OpenApiSchema> };
  };
  const operations = Object.values(spec.paths)
    .map(item => item.post)
    .filter((operation): operation is OpenApiOperation => Boolean(operation));

  it('gives every operation a dedicated contextual description', () => {
    expect(operations).toHaveLength(382);
    const missing = operations
      .filter(operation => !operation.description?.trim())
      .map(op => op.operationId);
    expect(missing).toEqual([]);
    const generic = operations
      .filter(operation =>
        /(helper result|^Acknowledged$|^The new .* handle$|^The layer handle$)/i.test(
          operation.description ?? ''
        )
      )
      .map(operation => `${operation.operationId}: ${operation.description}`);
    expect(generic).toEqual([]);
    const createGroup = operations.find(operation => operation.operationId === 'Layer.createGroup');
    expect(createGroup?.description).toMatch(/nested child group/i);
    const groupOperations = operations.filter(operation =>
      operation.operationId.startsWith('Group.')
    );
    expect(groupOperations).toHaveLength(25);
  });

  it('only exposes sprite creation through generators, layers and sprite groups', () => {
    const ids = new Set(operations.map(operation => operation.operationId));
    for (const allowed of [
      'Generator.createSprite',
      'Layer.createSprite',
      'Layer.createAnimation',
      'Group.createSprite',
      'Group.createAnimation',
    ]) {
      expect(ids.has(allowed), `${allowed} should be available`).toBe(true);
    }
    for (const removed of [
      'Scene2d.createSprite',
      'Scene3d.createSprite',
      'Sprite2d.create',
      'Sprite3d.create',
    ]) {
      expect(ids.has(removed), `${removed} should not be available`).toBe(false);
    }
    const creators = operations
      .filter(operation => /\.create(?:Sprite|Animation)$/.test(operation.operationId))
      .map(operation => operation.operationId)
      .sort();
    expect(creators).toEqual(
      [
        'Generator.createSprite',
        'Group.createAnimation',
        'Group.createSprite',
        'Layer.createAnimation',
        'Layer.createSprite',
      ].sort()
    );
  });

  it('gives every operation a contextual return description', () => {
    const missing = operations
      .filter(operation => !operation.responses['200']?.description?.trim())
      .map(operation => operation.operationId);
    expect(missing).toEqual([]);
    const generic = operations
      .filter(operation =>
        /(helper result|^Acknowledged$|^The new .* handle$|^The layer handle$)/i.test(
          operation.responses['200']?.description ?? ''
        )
      )
      .map(operation => `${operation.operationId}: ${operation.responses['200']?.description}`);
    expect(generic).toEqual([]);
  });

  it('documents request schemas and properties without generic placeholders', () => {
    const genericRequests = Object.entries(spec.components.schemas)
      .filter(
        ([name, schema]) =>
          name.endsWith('Request') &&
          /^An? `[A-Za-z0-9_.]+` request\.?$/.test(schema.description ?? '')
      )
      .map(([name]) => name);
    expect(genericRequests).toEqual([]);
    const genericProperties: string[] = [];
    for (const [name, schema] of Object.entries(spec.components.schemas)) {
      for (const [property, definition] of Object.entries(schema.properties ?? {})) {
        const description = definition.description ?? '';
        if (/^The `?[A-Za-z0-9_]+`? value\.$/.test(description)) {
          genericProperties.push(`${name}.${property}`);
        }
      }
    }
    expect(genericProperties).toEqual([]);
  });

  it('documents and types named helper methods instead of unknown placeholders', () => {
    const easing = readFileSync(
      join(root, 'packages/sdk/src/lib/client/base/core/Easing.ts'),
      'utf8'
    );
    expect(easing).not.toContain('EasingHelperOptions');
    expect(easing).not.toMatch(/@returns The .* helper result/i);
    expect(easing).not.toMatch(/@param options A `.*` request\./);
    expect(easing).toContain(
      'async composeEasing(options: EasingComposeEasingOptions): Promise<number>'
    );
    expect(easing).toContain(
      'async mirrorEasing(options: EasingMirrorEasingOptions): Promise<number>'
    );
    expect(easing).toContain(
      'async pingPongEasing(options: EasingPingPongEasingOptions): Promise<number>'
    );
    expect(easing).toContain('@returns The composed easing value');
    const command = readFileSync(
      join(root, 'packages/sdk/src/lib/client/base/core/Command.ts'),
      'utf8'
    );
    expect(command).toContain('async call(options: HelperOptions): Promise<StoryboardCommand[]>');
    const helpers = readFileSync(
      join(root, 'packages/sdk/src/lib/client/base/runtime/Helpers.ts'),
      'utf8'
    );
    expect(helpers).toContain('async commands(name: string): Promise<StoryboardCommand[]>');
  });
});

describe('generated osbClient options', () => {
  const files = filesUnder(bindings).map(file => ({
    path: relative(root, file),
    source: readFileSync(file, 'utf8'),
  }));

  it('does not emit models for handle-only requests', () => {
    for (const name of ['HandleOptions', 'GroupOptions']) {
      const offenders = files
        .filter(file => new RegExp(`\\b${name}\\b`).test(file.source))
        .map(file => file.path);
      expect(offenders, `${name} is generated for a handle-only request`).toEqual([]);
    }
  });

  it('does not emit empty TypeScript option interfaces', () => {
    const options = readFileSync(join(root, 'packages/sdk/src/lib/client/options.ts'), 'utf8');
    const empty = options.match(/export interface \w+Options \{\s*\}/g) ?? [];
    expect(empty).toEqual([]);
  });
});

function hasTsDocAbove(lines: string[], index: number): boolean {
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

function hasXmlDocAbove(lines: string[], index: number): boolean {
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

function hasTripleSlashDocAbove(lines: string[], index: number): boolean {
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

function hasGoDocAbove(lines: string[], index: number): boolean {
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

function hasJavadocAbove(lines: string[], index: number): boolean {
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

function hasPythonDocString(lines: string[], index: number): boolean {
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

function snakeCase(name: string): string {
  return name
    .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
    .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
    .toLowerCase();
}

function pascal(name: string): string {
  return name.charAt(0).toUpperCase() + name.slice(1);
}

function escapeRegExp(value: string): string {
  return value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
}

describe('generated osbClient TS/C# documentation', () => {
  it('documents every public osbClient TypeScript client member and option', () => {
    const rootTs = join(root, 'packages/sdk/src/lib');
    const clientDir = join(rootTs, 'client');
    const clientFiles = filesUnder(clientDir).filter(
      file =>
        file.endsWith('.ts') &&
        /[\\/]client[\\/](base[\\/])?(runtime|core|libraries)[\\/][^\\/]+$/.test(file)
    );
    const missing: string[] = [];
    for (const file of clientFiles) {
      const lines = readFileSync(file, 'utf8').split('\n');
      lines.forEach((line, index) => {
        if (
          /^\s*(export\s+)?class\s+\w+/.test(line) ||
          /^\s*constructor\s*\(/.test(line) ||
          /^\s*static\s+instanceOf\s*\(/.test(line) ||
          /^\s*async\s+\w+\s*\(/.test(line)
        ) {
          if (!hasTsDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
      });
    }
    const options = readFileSync(join(clientDir, 'options.ts'), 'utf8').split('\n');
    let inInterface = false;
    options.forEach((line, index) => {
      if (/^export interface \w+/.test(line)) {
        inInterface = true;
        if (!hasTsDocAbove(options, index)) {
          missing.push(`packages/sdk/src/lib/client/options.ts:${index + 1}: ${line.trim()}`);
        }
        return;
      }
      if (/^export function is\w+Options/.test(line)) {
        if (!hasTsDocAbove(options, index)) {
          missing.push(`packages/sdk/src/lib/client/options.ts:${index + 1}: ${line.trim()}`);
        }
        return;
      }
      if (inInterface && line.trim() === '}') {
        inInterface = false;
        return;
      }
      if (inInterface && /^\s{4}[A-Za-z_]\w*\??:/.test(line)) {
        if (!hasTsDocAbove(options, index)) {
          missing.push(`packages/sdk/src/lib/client/options.ts:${index + 1}: ${line.trim()}`);
        }
      }
    });
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient TypeScript model export', () => {
    const modelsDir = join(root, 'packages/sdk/src/lib/models');
    const missing: string[] = [];
    for (const file of filesUnder(modelsDir).filter(file => file.endsWith('.ts'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      let inInterface = false;
      lines.forEach((line, index) => {
        if (/^export (function|const|type|interface) /.test(line)) {
          if (!hasTsDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
        if (line.startsWith('export interface ')) inInterface = true;
        if (inInterface && line === '}') inInterface = false;
        if (inInterface && /^\s{4}[A-Za-z_]\w*\??:/.test(line) && !hasTsDocAbove(lines, index)) {
          missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
        }
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient C# client member and option', () => {
    const clientRoot = join(bindings, 'csharp/tochiRes.osbTK/src/Client');
    const missing: string[] = [];
    for (const file of filesUnder(clientRoot).filter(file => file.endsWith('.cs'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      lines.forEach((line, index) => {
        if (/^\s*(public|protected)\s+/.test(line) && !/\b(class|enum|interface)\b/.test(line)) {
          if (!hasXmlDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        } else if (/^\s*public\s+(sealed\s+)?class\b/.test(line)) {
          if (!hasXmlDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public generated C# model member', () => {
    const modelRoot = join(bindings, 'csharp/tochiRes.osbTK/src/generated/Model');
    const missing: string[] = [];
    for (const file of filesUnder(modelRoot).filter(file => file.endsWith('.cs'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      lines.forEach((line, index) => {
        if (/^\s*public\s+/.test(line) && !hasXmlDocAbove(lines, index)) {
          missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
        }
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient Python client member, option and helper', () => {
    const clientRoot = join(bindings, 'python/osbtk/client');
    const missing: string[] = [];
    for (const file of filesUnder(clientRoot).filter(file => file.endsWith('.py'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      const isOptions = file.endsWith('options.py');
      let inDataclass = false;
      lines.forEach((line, index) => {
        if (/^\s*class\s+\w+/.test(line)) {
          if (!hasPythonDocString(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
          inDataclass = isOptions && (lines[index - 1]?.trim() ?? '') === '@dataclass';
          return;
        }
        if (/^\s*(?:async\s+)?def\s+\w+\s*\(/.test(line)) {
          if (!hasPythonDocString(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
          return;
        }
        if (isOptions && inDataclass && /^\s{4}[A-Za-z_]\w*\s*:/.test(line)) {
          const previous = lines[index - 1]?.trim() ?? '';
          if (!previous.startsWith('#') || !/[A-Za-z0-9]/.test(previous.slice(1))) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
        if (isOptions && inDataclass && /^\S/.test(line)) inDataclass = false;
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient Go client member and option', () => {
    const roots = [join(bindings, 'go/osbtk/client'), join(bindings, 'go/osbtk/clientkit')];
    const missing: string[] = [];
    for (const dir of roots) {
      for (const file of filesUnder(dir).filter(
        file => file.endsWith('.go') && !file.endsWith('_test.go')
      )) {
        const lines = readFileSync(file, 'utf8').split('\n');
        let inStruct = false;
        lines.forEach((line, index) => {
          if (/^type\s+[A-Z]\w*\b/.test(line)) {
            if (!hasGoDocAbove(lines, index)) {
              missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
            }
            if (/struct\s*\{\s*$/.test(line)) inStruct = true;
            return;
          }
          if (/^func\s+(?:\([^)]*\)\s+)?[A-Z]\w*\s*\(/.test(line)) {
            if (!hasGoDocAbove(lines, index)) {
              missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
            }
            return;
          }
          if (inStruct) {
            if (line.startsWith('}')) {
              inStruct = false;
              return;
            }
            if (/^\t[A-Z]\w*\s+\S/.test(line) && !hasGoDocAbove(lines, index)) {
              missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
            }
          }
        });
      }
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient Java client member and option', () => {
    const clientRoot = join(bindings, 'java/src/main/java/moe/tochi/osbtk/client');
    const missing: string[] = [];
    for (const file of filesUnder(clientRoot).filter(file => file.endsWith('.java'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      lines.forEach((line, index) => {
        if (/^\s*(public|protected)\s+/.test(line) && !hasJavadocAbove(lines, index)) {
          missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
        }
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient C++ client, option and model member', () => {
    const file = join(bindings, 'cpp/osbtk_osb_client.hpp');
    const lines = readFileSync(file, 'utf8').split('\n');
    const missing: string[] = [];
    let inStruct = false;
    let inClass = false;
    let access: 'public' | 'protected' | 'private' = 'private';
    lines.forEach((line, index) => {
      const trimmed = line.trim();
      if (/^(struct|class)\s+\w+/.test(line)) {
        if (!hasTripleSlashDocAbove(lines, index)) {
          missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
        }
        if (line.startsWith('struct ')) inStruct = true;
        else {
          inClass = true;
          access = 'private';
        }
        return;
      }
      if (inStruct) {
        if (line === '};') {
          inStruct = false;
          return;
        }
        if (
          (/^\s{4}[A-Z]\w*\s*\(/.test(line) || /^\s{4}[A-Za-z_][^();]*;/.test(line)) &&
          !trimmed.startsWith('///') &&
          !hasTripleSlashDocAbove(lines, index)
        ) {
          missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
        }
        return;
      }
      if (inClass) {
        if (line === '};') {
          inClass = false;
          return;
        }
        if (trimmed === 'public:') {
          access = 'public';
          return;
        }
        if (trimmed === 'protected:') {
          access = 'protected';
          return;
        }
        if (trimmed === 'private:') {
          access = 'private';
          return;
        }
        if (access === 'public' && /^\s{4}\S/.test(line) && trimmed !== '}') {
          if (trimmed.startsWith('///')) return;
          if (!hasTripleSlashDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
      }
    });
    expect(missing).toEqual([]);
  });
});

describe('generated osbClient client coverage', () => {
  const clientClassName = (tag: string) => (tag === 'Generator' ? 'Generator' : tag);

  it('exposes every OpenAPI operation in both osbClient TS and C# clients', () => {
    const spec = JSON.parse(readFileSync(join(bindings, 'openapi/osbtk.openapi.json'), 'utf8'));
    const tsRoot = join(root, 'packages/sdk/src/lib/client');
    const csRoot = join(bindings, 'csharp/tochiRes.osbTK/src/Client');
    const byTag = (dir: string, suffix: string, skip: string): Map<string, string[]> => {
      const map = new Map<string, string[]>();
      for (const file of filesUnder(dir).filter(
        file => file.endsWith(suffix) && !file.endsWith(skip)
      )) {
        const tag = relative(dir, file).split(/[\\/]/).pop()!.replace(suffix, '');
        map.set(tag, [...(map.get(tag) ?? []), file]);
      }
      return map;
    };
    const tsByTag = byTag(tsRoot, '.ts', 'index.ts');
    const csByTag = byTag(csRoot, '.cs', 'Options.cs');
    const missing: string[] = [];
    for (const item of Object.values<any>(spec.paths)) {
      const operation = item.post;
      if (!operation?.operationId) continue;
      const separator = operation.operationId.indexOf('.');
      const tag = operation.operationId.slice(0, separator);
      const name = operation.operationId.slice(separator + 1);
      const tsFiles = tsByTag.get(clientClassName(tag));
      const csFiles = csByTag.get(clientClassName(tag));
      if (!tsFiles) missing.push(`TS client missing tag ${tag} for ${operation.operationId}`);
      else {
        const tsSource = tsFiles.map(file => readFileSync(file, 'utf8')).join('\n');
        if (!new RegExp(`\\b(?:async\\s+)?${escapeRegExp(name)}\\s*\\(`).test(tsSource)) {
          missing.push(`TS ${tag}.${name} missing from ${relative(root, tsFiles[0])}`);
        }
      }
      if (!csFiles) missing.push(`C# client missing tag ${tag} for ${operation.operationId}`);
      else {
        const csSource = csFiles.map(file => readFileSync(file, 'utf8')).join('\n');
        if (
          !new RegExp(`\\bpublic\\b[^\\n]*\\b${escapeRegExp(pascal(name))}\\s*\\(`).test(csSource)
        ) {
          missing.push(`C# ${tag}.${name} missing from ${relative(root, csFiles[0])}`);
        }
      }
    }
    expect(missing).toEqual([]);
  });

  it('exposes every OpenAPI operation in Python, Go, Java and C++ osbClient clients', () => {
    const spec = JSON.parse(readFileSync(join(bindings, 'openapi/osbtk.openapi.json'), 'utf8'));
    const classesByFile = (
      dir: string,
      suffix: string,
      pattern: RegExp,
      stripBase = false
    ): Map<string, string> => {
      const map = new Map<string, string>();
      for (const file of filesUnder(dir).filter(file => file.endsWith(suffix))) {
        const source = readFileSync(file, 'utf8');
        for (const match of source.matchAll(pattern)) {
          const raw = match[1] ?? match[2];
          let tag = raw;
          if (stripBase && raw.endsWith('Base')) {
            const trimmed = raw.slice(0, -4);
            tag = trimmed.charAt(0).toUpperCase() + trimmed.slice(1);
          }
          map.set(tag, `${map.get(tag) ?? ''}\n${source}`);
        }
      }
      return map;
    };
    const pyByTag = classesByFile(
      join(bindings, 'python/osbtk/client'),
      '.py',
      /^class (\w+)(?:\(|:)/gm,
      true
    );
    const goByTag = classesByFile(
      join(bindings, 'go/osbtk/client'),
      '.go',
      /^type (\w+) struct/gm,
      true
    );
    const javaByTag = classesByFile(
      join(bindings, 'java/src/main/java/moe/tochi/osbtk/client'),
      '.java',
      /^public abstract class (\w+)|^public class (\w+)/gm
    );
    const javaExtraByTag = classesByFile(
      join(bindings, 'java/src/main/java/moe/tochi/osbtk/client'),
      '.java',
      /^public final class (\w+)/gm,
      true
    );
    const cppByTag = new Map<string, string>();
    const cppLines = readFileSync(join(bindings, 'cpp/osbtk_osb_client.hpp'), 'utf8').split('\n');
    let cppTag: string | null = null;
    let cppBuffer: string[] = [];
    for (const line of cppLines) {
      const match = /^class (\w+)/.exec(line);
      if (match) {
        cppTag = match[1];
        cppBuffer = [];
      }
      if (cppTag) cppBuffer.push(line);
      if (cppTag && line === '};') {
        const raw = cppTag;
        const tag = raw.endsWith('Base') ? raw.slice(0, -4) : raw;
        cppByTag.set(tag, `${cppByTag.get(tag) ?? ''}\n${cppBuffer.join('\n')}`);
        cppTag = null;
      }
    }
    const missing: string[] = [];
    for (const item of Object.values<any>(spec.paths)) {
      const operation = item.post;
      if (!operation?.operationId) continue;
      const separator = operation.operationId.indexOf('.');
      const tag = operation.operationId.slice(0, separator);
      const name = operation.operationId.slice(separator + 1);
      const pySource = pyByTag.get(clientClassName(tag));
      if (!pySource) missing.push(`Python client missing tag ${tag} for ${operation.operationId}`);
      else if (!new RegExp(`\\bdef ${escapeRegExp(snakeCase(name))}\\s*\\(`).test(pySource)) {
        missing.push(`Python ${tag}.${name} missing from osbClient client`);
      }
      const goSource = goByTag.get(clientClassName(tag));
      if (!goSource) missing.push(`Go client missing tag ${tag} for ${operation.operationId}`);
      else if (
        !new RegExp(`\\bfunc\\s+\\([^)]*\\)\\s+${escapeRegExp(pascal(name))}\\s*\\(`).test(goSource)
      ) {
        missing.push(`Go ${tag}.${name} missing from osbClient client`);
      }
      const javaSource =
        (javaByTag.get(clientClassName(tag)) ?? '') +
        '\n' +
        (javaExtraByTag.get(clientClassName(tag)) ?? '');
      if (!javaSource) missing.push(`Java client missing tag ${tag} for ${operation.operationId}`);
      else if (
        !new RegExp(`\\bpublic\\b[^\\n]*\\b${escapeRegExp(name)}(?:Op)?\\s*\\(`).test(javaSource)
      ) {
        missing.push(`Java ${tag}.${name} missing from osbClient client`);
      }
      const cppSource = cppByTag.get(clientClassName(tag));
      if (!cppSource) missing.push(`C++ client missing tag ${tag} for ${operation.operationId}`);
      else if (!new RegExp(`\\b${escapeRegExp(snakeCase(name))}_?\\s*\\(`).test(cppSource)) {
        missing.push(`C++ ${tag}.${name} missing from osbClient client`);
      }
    }
    expect(missing).toEqual([]);
  });
});

describe('stateless and runtime contract classification', () => {
  const spec = JSON.parse(
    readFileSync(join(root, 'bindings/openapi/osbtk.openapi.json'), 'utf8')
  ) as {
    paths: Record<string, { post?: { operationId?: string; 'x-osbtk-runtime'?: boolean } }>;
  };
  const operations = Object.values(spec.paths)
    .map(item => item.post)
    .filter((operation): operation is NonNullable<typeof operation> =>
      Boolean(operation?.operationId)
    );
  const runtimeTags = new Set(
    operations
      .filter(operation => operation['x-osbtk-runtime'] === true)
      .map(operation => operation.operationId!.split('.')[0])
  );

  it('marks runtime operations explicitly and defaults stateless', () => {
    expect(runtimeTags.has('Generator')).toBe(true);
    expect([...runtimeTags].sort()).toEqual(
      ['Animation', 'Audio', 'Generator', 'Group', 'Layer', 'Sample', 'Sprite'].sort()
    );
    expect(
      operations.find(op => op.operationId === 'Core.version')?.['x-osbtk-runtime']
    ).toBeUndefined();
    expect(operations.filter(op => op['x-osbtk-runtime'] === true).length).toBeGreaterThan(100);
  });

  it('uses positional generator getters without GeneratorObjectOptions', () => {
    const files = [
      'packages/sdk/src/lib/client/base/runtime/Generator.ts',
      'bindings/csharp/tochiRes.osbTK/src/Client/Base/Runtime/Generator.cs',
      'bindings/java/src/main/java/moe/tochi/osbtk/client/base/runtime/Generator.java',
      'bindings/python/osbtk/client/_base/runtime/generator.py',
      'bindings/go/osbtk/client/runtime/base_generator.go',
      'bindings/cpp/osbtk_osb_client.hpp',
      'crates/osb-sdk/src/osb_client.rs',
    ];
    for (const file of files) {
      const source = readFileSync(join(root, file), 'utf8');
      expect(source, file).not.toContain('GeneratorObjectOptions');
    }
    for (const file of files) {
      if (file.endsWith('base_generator.go')) continue;
      const source = readFileSync(join(root, file), 'utf8');
      expect(source, file).not.toMatch(
        /\bget(?:Sprite|Line|Triangle|Mesh|Scene|Camera)\([^)]*Options/
      );
    }
    const ts = readFileSync(join(root, files[0]), 'utf8');
    for (const name of [
      'getSprite',
      'getLine',
      'getTriangle',
      'getMesh',
      'getScene',
      'getCamera',
    ]) {
      expect(ts).toContain(`async ${name}(index: number):`);
      expect(ts).toContain(`async ${name}(name: string):`);
      expect(ts).not.toContain(`${name}(options:`);
    }
  });

  it('preserves transaction operations in generated Generator clients', () => {
    const expectMethods = (file: string, patterns: RegExp[]) => {
      const source = readFileSync(join(root, file), 'utf8');
      for (const pattern of patterns) expect(source).toMatch(pattern);
    };

    expectMethods('packages/sdk/src/lib/client/base/runtime/Generator.ts', [
      /async beginTransaction\(/,
      /async commitTransaction\(/,
      /async rollbackTransaction\(/,
    ]);
    expectMethods('bindings/csharp/tochiRes.osbTK/src/Client/Base/Runtime/Generator.cs', [
      /public void BeginTransaction\(/,
      /public bool CommitTransaction\(/,
      /public bool RollbackTransaction\(/,
    ]);
    expectMethods(
      'bindings/java/src/main/java/moe/tochi/osbtk/client/base/runtime/Generator.java',
      [
        /public void beginTransaction\(/,
        /public boolean commitTransaction\(/,
        /public boolean rollbackTransaction\(/,
      ]
    );
    expectMethods('bindings/python/osbtk/client/_base/runtime/generator.py', [
      /def begin_transaction\(/,
      /def commit_transaction\(/,
      /def rollback_transaction\(/,
    ]);
    expectMethods('bindings/go/osbtk/client/runtime/base_generator.go', [
      /func \(c \*generatorBase\) BeginTransaction\(/,
      /func \(c \*generatorBase\) CommitTransaction\(/,
      /func \(c \*generatorBase\) RollbackTransaction\(/,
    ]);
    expectMethods('bindings/cpp/osbtk_osb_client.hpp', [
      /void begin_transaction\(\);/,
      /bool commit_transaction\(\);/,
      /bool rollback_transaction\(\);/,
    ]);
    expectMethods('crates/osb-sdk/src/osb_client.rs', [
      /pub fn begin_transaction\(&mut self\)/,
      /pub fn commit_transaction\(&mut self\)/,
      /pub fn rollback_transaction\(&mut self\)/,
    ]);
  });

  it('renames model schemas without an Input suffix and resolves name collisions', () => {
    const spec = JSON.parse(
      readFileSync(join(root, 'bindings/openapi/osbtk.openapi.json'), 'utf8')
    ) as { components: { schemas: Record<string, unknown> } };
    const schemas = Object.keys(spec.components.schemas);
    expect(schemas.filter(name => name.endsWith('Input'))).toEqual([]);
    for (const name of [
      'Node2d',
      'Node3d',
      'Scene2d',
      'Scene3d',
      'Scene',
      'Camera2d',
      'Camera3d',
      'World',
      'WorldSpace',
      'Timeline',
      'TimelineClip',
      'TimelineContext',
      'ColorStop',
      'OptimizeOptions',
      'TextOptions',
    ]) {
      expect(schemas, name).toContain(name);
    }
    for (const oldName of ['Node2dInput', 'Scene2dInput', 'WorldInput', 'TimelineInput']) {
      expect(schemas, oldName).not.toContain(oldName);
    }

    // The renamed models are generated in every SDK under their new names.
    for (const name of [
      'Node2d',
      'Scene2d',
      'Timeline',
      'ColorStop',
      'OptimizeOptions',
      'TextOptions',
    ]) {
      expect(existsSync(join(root, `packages/sdk/src/lib/models/${name}.ts`)), name).toBe(true);
      expect(
        existsSync(join(root, `bindings/csharp/tochiRes.osbTK/src/generated/Model/${name}.cs`)),
        name
      ).toBe(true);
      expect(
        existsSync(join(root, `bindings/java/src/main/java/moe/tochi/osbtk/model/${name}.java`)),
        name
      ).toBe(true);
    }
    const snakeName = (name: string) => name.replace(/([a-z0-9])([A-Z])/g, '$1_$2').toLowerCase();
    for (const name of [
      'Node2d',
      'Scene2d',
      'Timeline',
      'ColorStop',
      'OptimizeOptions',
      'TextOptions',
    ]) {
      const snake = snakeName(name);
      expect(existsSync(join(root, `bindings/python/osbtk/models/${snake}.py`)), name).toBe(true);
      expect(existsSync(join(root, `bindings/go/osbtk/model_${snake}.go`)), name).toBe(true);
      expect(existsSync(join(root, `crates/osb-sdk/src/models/${snake}.rs`)), name).toBe(true);
    }

    // Collisions between a model and its client class are resolved per language.
    const tsScene2d = readFileSync(
      join(root, 'packages/sdk/src/lib/client/base/runtime/Scene2d.ts'),
      'utf8'
    );
    expect(tsScene2d).toContain(
      "import type { Scene2d as Scene2dModel } from '../../../models/Scene2d';"
    );
    expect(tsScene2d).toContain('static async addChild(child: Node2d, scene: Scene2dModel)');
    expect(tsScene2d).toContain('static async generate(input: Scene2dModel)');
    const cpp = readFileSync(join(root, 'bindings/cpp/osbtk_osb_client.hpp'), 'utf8');
    for (const name of [
      'Camera2d',
      'Camera3d',
      'Node2d',
      'Node3d',
      'Scene2d',
      'Scene3d',
      'Timeline',
      'TimelineContext',
      'World',
    ]) {
      expect(cpp, name).toContain(`struct ${name}Model {`);
      expect(cpp, name).toContain(`class ${name} : public`);
    }
    const javaScene2d = readFileSync(
      join(root, 'bindings/java/src/main/java/moe/tochi/osbtk/client/base/runtime/Scene2d.java'),
      'utf8'
    );
    expect(javaScene2d).toContain(
      'public static moe.tochi.osbtk.model.Scene2d addChild(Node2d child, moe.tochi.osbtk.model.Scene2d scene)'
    );
    const csharpScene2d = readFileSync(
      join(root, 'bindings/csharp/tochiRes.osbTK/src/Client/Base/Runtime/Scene2d.cs'),
      'utf8'
    );
    expect(csharpScene2d).toContain(
      'public static Model.Scene2d AddChild(Model.Node2d Child, Model.Scene2d Scene)'
    );

    // Request-options names that collided with renamed models are disambiguated.
    const tsOptions = readFileSync(join(root, 'packages/sdk/src/lib/client/options.ts'), 'utf8');
    expect(tsOptions).toContain('export interface OptimizeRequestOptions');
    expect(tsOptions).toContain('export interface TextRequestOptions');
    expect(tsOptions).toContain(
      "import type { OptimizeOptions } from '../models/OptimizeOptions';"
    );
    expect(tsOptions).toContain("import type { TextOptions } from '../models/TextOptions';");
    expect(tsOptions).toContain('options: OptimizeOptions;');
    expect(tsOptions).toContain('layoutOptions?: TextOptions;');
  });

  it('generates static stateless superset classes and abstract runtime children', () => {
    const clientRoot = join(root, 'packages/sdk/src/lib/client');
    for (const tag of ['Text', 'Helpers', 'Core', 'Parsing']) {
      const publicFile = readFileSync(join(clientRoot, sectionPath(tag), `${tag}.ts`), 'utf8');
      expect(publicFile).toContain(`export abstract class ${tag}`);
      expect(publicFile).not.toContain('implements Disposable');
      expect(publicFile).not.toContain('constructor(');
      expect(publicFile).toContain('protected static get configuration');
      expect(publicFile).toContain('protected static get api');
      const baseFile = readFileSync(
        join(clientRoot, 'base', sectionPath(tag), `${tag}.ts`),
        'utf8'
      );
      expect(baseFile).toContain(`export class ${tag}`);
      expect(baseFile).not.toContain('abstract class');
      expect(baseFile).not.toContain('Disposable');
      expect(baseFile).toContain('static async');
    }
    for (const tag of ['Layer', 'Group', 'Sprite', 'Animation', 'Sample', 'Audio']) {
      const file = readFileSync(join(clientRoot, 'runtime', `${tag}.ts`), 'utf8');
      expect(file).toContain(`export abstract class ${tag}`);
    }
    const generator = readFileSync(join(clientRoot, 'runtime', 'Generator.ts'), 'utf8');
    expect(generator).toContain('export class Generator');
    expect(generator).toContain('dispose()');
    expect(generator).toContain('createAudio');
    expect(generator).toContain('Remember to dispose');
  });
});

function sectionPath(tag: string): string {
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
