import { existsSync, readFileSync } from 'node:fs';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { pascal, root, snakeCase, withSceneAncestors } from './helpers';

interface Operation {
  name: string;
  runtime: boolean;
}

const spec = JSON.parse(
  readFileSync(join(root, 'bindings/openapi/osbtk.openapi.json'), 'utf8')
) as {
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

const byTag = new Map<string, Operation[]>();
for (const item of Object.values(spec.paths)) {
  const op = item.post;
  if (!op?.operationId || !op.tags?.length) continue;
  const tag = op.tags[0]!;
  const list = byTag.get(tag) ?? [];
  list.push({
    name: op.operationId.split('.').slice(1).join('.'),
    runtime: op['x-osbtk-runtime'] === true,
  });
  byTag.set(tag, list);
}

const pureStatelessTags = [...byTag]
  .filter(([, operations]) => operations.length > 0 && operations.every(op => !op.runtime))
  .map(([tag]) => tag)
  .sort();
const statelessCapableTags = [...byTag]
  .filter(([, operations]) => operations.some(op => !op.runtime))
  .map(([tag]) => tag)
  .sort();

const coreTags = new Set([
  'Core',
  'Curve',
  'Parsing',
  'Keyframe',
  'Timeline',
  'Color',
  'Command',
  'Origin',
  'Easing',
  'StoryboardField',
  'OsuPlayfield',
]);
const runtimeSectionTags = new Set([
  'Audio',
  'Generator',
  'Helpers',
  'Layer',
  'Group',
  'Sprite',
  'Scene2d',
  'Scene3d',
  'Animation',
  'Sample',
  'Beatmap',
  'ControlPoint',
  'Object2d',
  'Object3d',
  'Node2d',
  'Node3d',
  'Line2d',
  'Line3d',
  'Triangle2d',
  'Mesh2d',
  'Triangle3d',
  'Mesh3d',
  'Camera2d',
  'Camera3d',
  'World',
  'TimelineContext',
]);
const sectionOf = (tag: string): 'core' | 'runtime' | 'libraries' =>
  coreTags.has(tag) ? 'core' : runtimeSectionTags.has(tag) ? 'runtime' : 'libraries';

const read = (path: string): string =>
  existsSync(join(root, path)) ? readFileSync(join(root, path), 'utf8') : '';

function cppClass(tag: string): string {
  const source = read('bindings/cpp/osbtk_osb_client.hpp');
  const start = source.indexOf(`class ${tag}Base`);
  if (start < 0) return '';
  const end = source.indexOf('\n};', start);
  return source.slice(start, end + 3);
}

function rustImpl(tag: string): string {
  const source = read('crates/osb-sdk/src/osb_client.rs');
  if (tag === 'Audio') {
    const start = source.indexOf("impl<'a> Audio<'a> {");
    return start < 0 ? '' : source.slice(start, source.indexOf('\n}', start) + 2);
  }
  if (!source.includes(`pub struct ${tag};`)) return '';
  const start = source.indexOf(`impl ${tag} {`);
  return start < 0 ? '' : source.slice(start, source.indexOf('\n}', start) + 2);
}

interface LanguageAudit {
  file: (tag: string) => string;
  method: (name: string) => RegExp;
}

const languages: Record<string, LanguageAudit> = {
  typescript: {
    file: tag => read(`packages/sdk/src/lib/client/base/${sectionOf(tag)}/${tag}.ts`),
    method: name => new RegExp(`\\b(?:static\\s+)?async\\s+${name}\\s*\\(`),
  },
  csharp: {
    file: tag => {
      const section = sectionOf(tag);
      const dir = section === 'core' ? 'Core' : section === 'runtime' ? 'Runtime' : 'Libraries';
      return read(`bindings/csharp/tochiRes.osbTK/src/Client/Base/${dir}/${tag}.cs`);
    },
    method: name =>
      new RegExp(
        `(?:public|internal)\\s+(?:static\\s+)?[\\w<>,.?\\[\\] ]+\\s+${pascal(name)}\\s*\\(`
      ),
  },
  python: {
    file: tag => read(`bindings/python/osbtk/client/_base/${sectionOf(tag)}/${snakeCase(tag)}.py`),
    method: name => new RegExp(`def\\s+${snakeCase(name)}\\s*\\(`),
  },
  java: {
    file: tag =>
      read(`bindings/java/src/main/java/moe/tochi/osbtk/client/base/${sectionOf(tag)}/${tag}.java`),
    method: name =>
      new RegExp(
        `(?:public|protected)\\s+(?:static\\s+)?[\\w<>,.?\\[\\] ]+\\s+(?:${name}|${name}Op)\\s*\\(`
      ),
  },
  go: {
    file: tag => read(`bindings/go/osbtk/client/${sectionOf(tag)}/base_${snakeCase(tag)}.go`),
    method: name => new RegExp(`func\\s+\\([^)]*\\)\\s+${pascal(name)}\\s*\\(`),
  },
  cpp: {
    file: tag => cppClass(tag),
    method: name => new RegExp(`\\b${snakeCase(name)}_?\\s*\\(`),
  },
  rust: {
    file: tag => rustImpl(tag),
    method: name => new RegExp(`\\bpub fn ${snakeCase(name)}\\s*\\(`),
  },
};

describe('stateless client coverage', () => {
  it('exposes every non-runtime operation on every stateless client', () => {
    const gaps: string[] = [];
    for (const [language, audit] of Object.entries(languages)) {
      for (const tag of statelessCapableTags) {
        const operations = (byTag.get(tag) ?? []).filter(op => !op.runtime);
        const source = withSceneAncestors(tag, audit.file);
        if (!source) {
          gaps.push(`${language} ${tag}: missing class`);
          continue;
        }
        for (const operation of operations) {
          if (!audit.method(operation.name).test(source)) {
            gaps.push(`${language} ${tag}.${operation.name}`);
          }
        }
      }
    }
    expect(gaps).toEqual([]);
  });

  it('exposes every pure stateless client as a field on resolved clients', () => {
    const ts = read('packages/sdk/src/client/index.ts');
    const tsInterface = ts.slice(
      ts.indexOf('export interface Client {'),
      ts.indexOf('export function createClient')
    );
    const tsFactory = ts.slice(ts.indexOf('export function createClient'));
    const py = read('bindings/python/osbtk/__init__.py');
    const pyClient = py.slice(py.indexOf('class _Client:'), py.indexOf('client = _Client()'));
    const go = read('bindings/go/osbtk/clientkit/clientkit.go');
    const goClient = go.slice(go.indexOf('type Client struct {'), go.indexOf('// New builds'));
    const rust = read('crates/osb-sdk/src/osb_client.rs');
    const rustClient = rust.slice(rust.indexOf('pub struct Client {'));

    const gaps: string[] = [];
    for (const tag of pureStatelessTags) {
      const tsField = tag === 'IO' ? 'io' : tag.charAt(0).toLowerCase() + tag.slice(1);
      if (!new RegExp(`\\b${tsField}\\??:`).test(tsInterface)) {
        gaps.push(`typescript ${tag}: missing Client field`);
      }
      if (!new RegExp(`\\b${tsField}:`).test(tsFactory)) {
        gaps.push(`typescript ${tag}: missing createClient field`);
      }
      const pyField = snakeCase(tag);
      if (!new RegExp(`^\\s{4}${pyField}\\s*=`, 'm').test(pyClient)) {
        gaps.push(`python ${tag}: missing client field`);
      }
      if (!new RegExp(`^\\s+${tag}\\s+\\*`, 'm').test(goClient)) {
        gaps.push(`go ${tag}: missing clientkit field`);
      }
      const rustField = tag === 'Loop' ? 'r#loop' : snakeCase(tag);
      if (!new RegExp(`pub ${rustField}:`).test(rustClient)) {
        gaps.push(`rust ${tag}: missing Client field`);
      }
    }
    expect(gaps).toEqual([]);
  });
});
