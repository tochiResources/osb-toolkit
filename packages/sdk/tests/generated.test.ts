import { readdirSync, readFileSync } from 'node:fs';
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

describe('generated clean options', () => {
  const files = filesUnder(bindings).map(file => ({
    path: relative(root, file),
    source: readFileSync(file, 'utf8'),
  }));

  it('does not emit models for handle-only requests', () => {
    for (const name of ['HandleOptions', 'SegmentOptions']) {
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

function pascal(name: string): string {
  return name.charAt(0).toUpperCase() + name.slice(1);
}

function escapeRegExp(value: string): string {
  return value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
}

describe('generated clean TS/C# documentation', () => {
  it('documents every public clean TypeScript client member and option', () => {
    const rootTs = join(root, 'packages/sdk/src/lib');
    const clientDir = join(rootTs, 'client');
    const clientFiles = filesUnder(clientDir).filter(
      file =>
        file.endsWith('.ts') && /[\\/]client[\\/](runtime|core|libraries)[\\/][^\\/]+$/.test(file)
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

  it('documents every public clean TypeScript model export', () => {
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

  it('documents every public clean C# client member and option', () => {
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
});

describe('generated clean client coverage', () => {
  it('exposes every OpenAPI operation in both clean TS and C# clients', () => {
    const spec = JSON.parse(readFileSync(join(bindings, 'openapi/osbtk.openapi.json'), 'utf8'));
    const tsRoot = join(root, 'packages/sdk/src/lib/client');
    const csRoot = join(bindings, 'csharp/tochiRes.osbTK/src/Client');
    const tsByTag = new Map(
      filesUnder(tsRoot)
        .filter(file => file.endsWith('.ts') && !file.endsWith('index.ts'))
        .map(file => [relative(tsRoot, file).split(/[\\/]/).pop()!.replace(/\.ts$/, ''), file])
    );
    const csByTag = new Map(
      filesUnder(csRoot)
        .filter(file => file.endsWith('.cs') && !file.endsWith('Options.cs'))
        .map(file => [relative(csRoot, file).split(/[\\/]/).pop()!.replace(/\.cs$/, ''), file])
    );
    const missing: string[] = [];
    for (const item of Object.values<any>(spec.paths)) {
      const operation = item.post;
      if (!operation?.operationId) continue;
      const separator = operation.operationId.indexOf('.');
      const tag = operation.operationId.slice(0, separator);
      const name = operation.operationId.slice(separator + 1);
      const tsFile = tsByTag.get(tag);
      const csFile = csByTag.get(tag);
      if (!tsFile) missing.push(`TS client missing tag ${tag} for ${operation.operationId}`);
      else {
        const tsSource = readFileSync(tsFile, 'utf8');
        if (!new RegExp(`\\b(?:async\\s+)?${escapeRegExp(name)}\\s*\\(`).test(tsSource)) {
          missing.push(`TS ${tag}.${name} missing from ${relative(root, tsFile)}`);
        }
      }
      if (!csFile) missing.push(`C# client missing tag ${tag} for ${operation.operationId}`);
      else {
        const csSource = readFileSync(csFile, 'utf8');
        if (
          !new RegExp(`\\bpublic\\b[^\\n]*\\b${escapeRegExp(pascal(name))}\\s*\\(`).test(csSource)
        ) {
          missing.push(`C# ${tag}.${name} missing from ${relative(root, csFile)}`);
        }
      }
    }
    expect(missing).toEqual([]);
  });
});
