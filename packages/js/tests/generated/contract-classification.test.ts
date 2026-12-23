import { existsSync, readFileSync } from 'node:fs';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import {
  cppClientFiles,
  cppClientSource,
  csClientFile,
  csModelFile,
  goClientFile,
  javaClientFile,
  pyClientFile,
  pyModelFile,
  root,
  rustModelFile,
  tsClientFile,
  tsModelFile,
  SOURCE_SCAN_TIMEOUT,
} from './helpers';
describe('stateless and runtime contract classification', { timeout: SOURCE_SCAN_TIMEOUT }, () => {
  const spec = JSON.parse(
    readFileSync(join(root, 'packages/openapi/osbtk.openapi.json'), 'utf8')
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
      [
        'Animation',
        'Animation2d',
        'Animation3d',
        'Audio',
        'Beatmap',
        'Camera2d',
        'Camera3d',
        'ControlPoint',
        'EffectLayer',
        'EffectLayer2d',
        'EffectLayer3d',
        'Generator',
        'Group',
        'Layer',
        'Layer2d',
        'Layer3d',
        'Line2d',
        'Line3d',
        'Mesh2d',
        'Mesh3d',
        'Node2d',
        'Node3d',
        'Object2d',
        'Object3d',
        'Sample',
        'Scene2d',
        'Scene3d',
        'Sprite',
        'Sprite2d',
        'Sprite3d',
        'StoryboardObjectGenerator',
        'StoryboardObjectScene2d',
        'StoryboardObjectScene3d',
        'Triangle2d',
        'Triangle3d',
        'World',
        'World2d',
        'World3d',
      ].sort()
    );
    expect(
      operations.find(op => op.operationId === 'Engine.version')?.['x-osbtk-runtime']
    ).toBeUndefined();
    expect(operations.filter(op => op['x-osbtk-runtime'] === true).length).toBeGreaterThan(100);
  });

  it('uses positional generator getters without GeneratorObjectOptions', () => {
    const files = [
      tsClientFile('Generator', true),
      csClientFile('Generator', true),
      javaClientFile('Generator', true),
      pyClientFile('Generator', true),
      goClientFile('Generator'),
      ...cppClientFiles(),
      'crates/osb-sdk/src/osb_client.rs',
    ];
    for (const file of files) {
      const source = readFileSync(file.startsWith(root) ? file : join(root, file), 'utf8');
      expect(source, file).not.toContain('GeneratorObjectOptions');
    }
    for (const file of files) {
      if (file.endsWith('base_generator.go')) continue;
      const source = readFileSync(file.startsWith(root) ? file : join(root, file), 'utf8');
      expect(source, file).not.toMatch(
        /\bget(?:Sprite|Line|Triangle|Mesh|Scene|Camera)\([^)]*Options/
      );
    }
    const ts = readFileSync(files[0], 'utf8');
    const python = readFileSync(files[3], 'utf8');
    const csharp = readFileSync(files[1], 'utf8');
    const java = readFileSync(files[2], 'utf8');
    const cpp = cppClientSource();
    const go = readFileSync(files[4], 'utf8');
    const rust = readFileSync(join(root, 'crates/osb-sdk/src/osb_client.rs'), 'utf8');
    const manifest = readFileSync(
      join(root, 'examples/typescript/operations/all-operations.ts'),
      'utf8'
    );
    for (const suffix of [
      'World',
      'Group',
      'Node',
      'Node2d',
      'Node3d',
      'Scene',
      'Camera',
      'Camera2d',
      'Camera3d',
    ]) {
      const name = `get${suffix}`;
      expect(ts).toContain(`${name}(index: number):`);
      expect(ts).toContain(`${name}(name: string):`);
      expect(ts).not.toContain(`${name}(options:`);
      expect(manifest).toContain(`operation: 'Generator.${name}'`);
      expect(manifest).not.toContain(`call: 'await sb.${name}(options)'`);
    }
    for (const name of [
      'get_world',
      'get_group',
      'get_node',
      'get_node2d',
      'get_node3d',
      'get_scene',
      'get_camera',
      'get_camera2d',
      'get_camera3d',
    ]) {
      expect(python).toContain(`def ${name}(self, index: int)`);
      expect(python).toContain(`def ${name}(self, name: str)`);
      expect(go).toContain(
        `${name.replace(/(^|_)(\w)/g, (_, __, c) => c.toUpperCase())}(ctx context.Context, lookup any)`
      );
      expect(rust).toMatch(
        new RegExp(`pub fn ${name}\\(\\s*&mut self,\\s*key: impl crate::IntoObjectLookup`)
      );
      expect(cpp).toContain(`${name}(int index)`);
      expect(cpp).toContain(`${name}(const std::string& name)`);
    }
    for (const name of [
      'World',
      'Group',
      'Node',
      'Node2d',
      'Node3d',
      'Scene',
      'Camera',
      'Camera2d',
      'Camera3d',
    ]) {
      expect(csharp).toContain(`Get${name}(int Index)`);
      expect(csharp).toContain(`Get${name}(string Name)`);
      expect(java).toContain(`get${name}(int index)`);
      expect(java).toContain(`get${name}(String name)`);
    }
  });

  it('lists every contract operation in every language operation manifest', () => {
    const expected = [...new Set(operations.map(operation => operation.operationId!))].sort();
    const manifests: [string, RegExp][] = [
      [
        'examples/typescript/operations/all-operations.ts',
        /operation:\s*'([^']+)'/g,
      ],
      [
        'examples/csharp/operations/AllOperations.cs',
        /new OperationCoverage\("([^"]+)"/g,
      ],
      [
        'examples/java/operations/AllOperations.java',
        /new OperationCoverage\("([^"]+)"/g,
      ],
      [
        'examples/python/operations/all_operations.py',
        /OperationCoverage\("([^"]+)"/g,
      ],
      [
        'examples/go/operations/all_operations.go',
        /operation:\s*"([^"]+)"/g,
      ],
      [
        'examples/rust/operations/all_operations.rs',
        /operation:\s*"([^"]+)"/g,
      ],
      [
        'examples/cpp/operations/all_operations.cpp',
        /OperationCoverage\{"([^"]+)"/g,
      ],
    ];
    for (const [path, pattern] of manifests) {
      const manifest = readFileSync(join(root, path), 'utf8');
      const listed = [...manifest.matchAll(pattern)].map(match => match[1]!);
      expect(listed.sort(), path).toEqual(expected);
    }
  });

  it('preserves transaction operations in generated Generator clients', () => {
    const expectMethods = (file: string, patterns: RegExp[]) => {
      const source = readFileSync(file.startsWith(root) ? file : join(root, file), 'utf8');
      for (const pattern of patterns) expect(source).toMatch(pattern);
    };

    expectMethods(tsClientFile('Generator', true), [
      /beginTransaction\(/,
      /commitTransaction\(/,
      /rollbackTransaction\(/,
    ]);
    expectMethods(csClientFile('Generator', true), [
      /public void BeginTransaction\(/,
      /public bool CommitTransaction\(/,
      /public bool RollbackTransaction\(/,
    ]);
    expectMethods(javaClientFile('Generator', true), [
      /public void beginTransaction\(/,
      /public boolean commitTransaction\(/,
      /public boolean rollbackTransaction\(/,
    ]);
    expectMethods(pyClientFile('Generator', true), [
      /def begin_transaction\(/,
      /def commit_transaction\(/,
      /def rollback_transaction\(/,
    ]);
    expectMethods(goClientFile('Generator'), [
      /func \(c \*generatorBase\) BeginTransaction\(/,
      /func \(c \*generatorBase\) CommitTransaction\(/,
      /func \(c \*generatorBase\) RollbackTransaction\(/,
    ]);
    const cpp = cppClientSource();
    for (const pattern of [
      /void begin_transaction\(\);/,
      /bool commit_transaction\(\);/,
      /bool rollback_transaction\(\);/,
    ]) {
      expect(cpp).toMatch(pattern);
    }
    expectMethods('crates/osb-sdk/src/osb_client.rs', [
      /pub fn begin_transaction\(&mut self\)/,
      /pub fn commit_transaction\(&mut self\)/,
      /pub fn rollback_transaction\(&mut self\)/,
    ]);
  });

  it('renames model schemas without an Input suffix and resolves name collisions', () => {
    const spec = JSON.parse(
      readFileSync(join(root, 'packages/openapi/osbtk.openapi.json'), 'utf8')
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
      expect(existsSync(tsModelFile(name)), name).toBe(true);
      expect(existsSync(csModelFile(name)), name).toBe(true);
      expect(
        existsSync(join(root, `packages/java/src/main/java/moe/tochi/osbtk/model/${name}.java`)),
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
      expect(existsSync(pyModelFile(name)), name).toBe(true);
      expect(existsSync(join(root, `packages/go/osb/model_${snake}.go`)), name).toBe(true);
      expect(existsSync(rustModelFile(name)), name).toBe(true);
    }

    // Collisions between a model and its client class are resolved per language.
    const tsScene2d = readFileSync(tsClientFile('Scene2d', true), 'utf8');
    expect(tsScene2d).toContain(
      "import type { Scene2d as Scene2dModel } from '../../../../models/scene/Scene2d';"
    );
    const tsObject2d = readFileSync(tsClientFile('Object2d', true), 'utf8');
    expect(tsObject2d).toContain('addChild(');
    expect(tsObject2d).toContain('addChildren(');
    const cpp = cppClientSource();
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
    const javaObject2d = readFileSync(javaClientFile('Object2d', true), 'utf8');
    expect(javaObject2d).toContain('addChild(');
    expect(javaObject2d).toContain('addChildren(');
    const csharpObject2d = readFileSync(csClientFile('Object2d', true), 'utf8');
    expect(csharpObject2d).toContain('AddChild(');
    expect(csharpObject2d).toContain('AddChildren(');

    // Request-options names that collided with renamed models are disambiguated.
    const tsOptions = readFileSync(join(root, 'packages/js/src/generated/client/options.ts'), 'utf8');
    expect(tsOptions).toContain('export interface OptimizeRequestOptions');
    expect(tsOptions).toContain('export interface TextRequestOptions');
    expect(tsOptions).toContain(
      "import type { OptimizeOptions } from '../models/optimize/OptimizeOptions';"
    );
    expect(tsOptions).toContain("import type { TextOptions } from '../models/text/TextOptions';");
    expect(tsOptions).toContain('options: OptimizeOptions;');
    expect(tsOptions).toContain('layoutOptions?: TextOptions;');
  });

  it('generates static stateless superset classes, concrete runtime values and abstract runtime children', () => {
    for (const tag of ['Text', 'Helpers', 'Engine', 'Parsing', 'Easing', 'Origin']) {
      const publicFile = readFileSync(tsClientFile(tag), 'utf8');
      expect(publicFile).toContain(`export abstract class ${tag}`);
      expect(publicFile).not.toContain('implements Disposable');
      expect(publicFile).not.toContain('constructor(');
      expect(publicFile).toContain('protected static get configuration');
      expect(publicFile).toContain('protected static get api');
      const baseFile = readFileSync(tsClientFile(tag, true), 'utf8');
      expect(baseFile).toContain(`export abstract class ${tag}`);
      expect(baseFile).toContain('abstract class');
      expect(baseFile).not.toContain('Disposable');
      expect(baseFile).toContain('static ');
      expect(baseFile).not.toContain('static async');
    }
    for (const tag of ['Layer', 'Group', 'Sprite', 'Animation', 'Sample', 'Audio']) {
      const file = readFileSync(tsClientFile(tag), 'utf8');
      expect(file).toContain(`export abstract class ${tag}`);
    }
    for (const tag of [
      'Beatmap',
      'ControlPoint',
      'World',
      'Object2d',
      'Node2d',
      'Sprite2d',
      'Line2d',
      'Triangle2d',
      'Mesh2d',
      'Camera2d',
      'Scene2d',
    ]) {
      const file = readFileSync(tsClientFile(tag), 'utf8');
      expect(file).toContain(`export class ${tag} extends ${tag}Base`);
      expect(file).toContain(`constructor(`);
      expect(file).toContain('static instanceOf(');
      expect(file).toContain(`export class ${tag}Impl extends ${tag}`);
    }
    const generator = readFileSync(tsClientFile('Generator'), 'utf8');
    expect(generator).toContain('export class Generator');
    expect(generator).toContain('dispose()');
    expect(generator).toContain('createAudio');
    expect(generator).toContain('Remember to dispose');
  });
  it('generates an inherited runtime scene-object hierarchy across languages', () => {
    expect(readFileSync(tsClientFile('Object2d', true), 'utf8')).toContain(
      'export abstract class Object2d'
    );
    expect(readFileSync(tsClientFile('Node2d', true), 'utf8')).toContain(
      'export abstract class Node2d extends Object2dBase'
    );
    expect(readFileSync(tsClientFile('Sprite2d', true), 'utf8')).toContain(
      'export abstract class Sprite2d extends Node2dBase'
    );
    const tsLine2d = readFileSync(tsClientFile('Line2d', true), 'utf8');
    expect(tsLine2d).toContain('export abstract class Line2d extends Sprite2dBase');
    expect(tsLine2d).not.toContain('addChild(');
    expect(readFileSync(tsClientFile('Object2d', true), 'utf8')).toContain('addChild(');
    expect(readFileSync(tsClientFile('Camera2d', true), 'utf8')).toContain(
      'export abstract class Camera2d extends Node2dBase'
    );
    expect(readFileSync(tsClientFile('StoryboardObjectScene2d', true), 'utf8')).toContain(
      'export abstract class StoryboardObjectScene2d extends Object2dBase'
    );
    expect(readFileSync(tsClientFile('Scene2d', true), 'utf8')).toContain(
      'export abstract class Scene2d extends StoryboardObjectScene2dBase'
    );
    expect(readFileSync(tsClientFile('World2d', true), 'utf8')).toContain(
      'export abstract class World2d extends WorldBase'
    );
    expect(readFileSync(tsClientFile('World', true), 'utf8')).toContain(
      'export abstract class World extends StoryboardObjectGeneratorBase'
    );
    expect(readFileSync(tsClientFile('Animation', true), 'utf8')).toContain(
      'export abstract class Animation extends Sprite'
    );

    expect(readFileSync(csClientFile('Node2d', true), 'utf8')).toContain(
      'public abstract class Node2d : Object2d'
    );
    expect(readFileSync(csClientFile('Line2d', true), 'utf8')).toContain(
      'public abstract class Line2d : Sprite2d'
    );
    expect(readFileSync(csClientFile('Camera2d', true), 'utf8')).toContain(
      'public abstract class Camera2d : Node2d'
    );
    expect(readFileSync(csClientFile('Animation', true), 'utf8')).toContain(
      'public abstract class Animation : Sprite'
    );

    expect(readFileSync(pyClientFile('Object2d', true), 'utf8')).toContain(
      'class Object2d(Disposable, ABC):'
    );
    expect(readFileSync(pyClientFile('Node2d', true), 'utf8')).toContain(
      'class Node2d(Object2dBase, ABC):'
    );
    expect(readFileSync(pyClientFile('Line2d', true), 'utf8')).toContain(
      'class Line2d(Sprite2dBase, ABC):'
    );
    expect(readFileSync(pyClientFile('Camera2d', true), 'utf8')).toContain(
      'class Camera2d(Node2dBase, ABC):'
    );

    expect(readFileSync(javaClientFile('Node2d', true), 'utf8')).toContain(
      'public abstract class Node2d extends Object2d'
    );
    expect(readFileSync(javaClientFile('Line2d', true), 'utf8')).toContain(
      'public abstract class Line2d extends Sprite2d'
    );
    expect(readFileSync(javaClientFile('Camera2d', true), 'utf8')).toContain(
      'public abstract class Camera2d extends Node2d'
    );
    expect(readFileSync(javaClientFile('Animation', true), 'utf8')).toContain(
      'public abstract class Animation extends Sprite'
    );

    expect(readFileSync(goClientFile('Node2d'), 'utf8')).toMatch(
      /type node2dBase struct \{\s*object2dBase/
    );
    expect(readFileSync(goClientFile('Line2d'), 'utf8')).toMatch(
      /type line2dBase struct \{\s*sprite2dBase/
    );
    expect(readFileSync(goClientFile('Camera2d'), 'utf8')).toMatch(
      /type camera2dBase struct \{\s*node2dBase/
    );
    expect(readFileSync(goClientFile('Animation'), 'utf8')).toContain('*spriteBase');

    const cpp = cppClientSource();
    expect(cpp).toContain('class Node2dBase : public Object2dBase {');
    expect(cpp).toContain('class Line2dBase : public Sprite2dBase {');
    expect(cpp).toContain('class Camera2dBase : public Node2dBase {');
    expect(cpp).toContain('class Scene2dBase : public StoryboardObjectScene2dBase {');
    expect(cpp).toContain('inline Object2dBase::~Object2dBase() = default;');
    expect(cpp).not.toContain('class Object2dBase {\npublic:\n    /// Create');

    const rust = readFileSync(join(root, 'crates/osb-sdk/src/osb_client.rs'), 'utf8');
    expect(rust).toContain('pub trait Node2dOps: Object2dOps');
    expect(rust).toContain('pub trait Line2dOps: Sprite2dOps');
    expect(rust).toContain('pub trait Camera2dOps: Node2dOps');
    expect(rust).toContain('impl Sprite2dOps for Line2d {}');
    expect(rust).toContain("std::ops::Deref for Animation<'a>");
  });

  it('keeps cameras on worlds and cameras, and gives worlds node transform fields', () => {
    const contract = JSON.parse(
      readFileSync(join(root, 'packages/openapi/osbtk.openapi.json'), 'utf8')
    ) as {
      paths: Record<string, { post?: { operationId?: string } }>;
      components: { schemas: Record<string, { properties?: Record<string, unknown> }> };
    };
    const schemas = contract.components.schemas;
    for (const scene of ['Scene2d', 'Scene3d']) {
      expect(schemas[scene]?.properties?.camera, `${scene}.camera`).toBeUndefined();
      expect(schemas[scene]?.properties?.cameras, `${scene}.cameras`).toBeUndefined();
    }
    expect(schemas.TimelineContext?.properties?.cameras).toBeUndefined();
    for (const field of ['position', 'scale', 'rotation', 'timeline', 'children']) {
      expect(schemas.World?.properties?.[field], `World.${field}`).toBeDefined();
    }
    const operations = new Set(
      Object.values(contract.paths)
        .map(item => item.post?.operationId)
        .filter((id): id is string => Boolean(id))
    );
    for (const removed of [
      'Scene2d.addCamera',
      'Scene2d.activeCamera',
      'Scene2d.createCamera',
      'Scene3d.addCamera',
      'Scene3d.activeCamera',
      'Scene3d.createCamera',
      'TimelineContext.addCamera',
    ]) {
      expect(operations.has(removed), `${removed} should not be available`).toBe(false);
    }
    expect(operations.has('World.addCamera')).toBe(true);
    expect(operations.has('World.activeCamera')).toBe(true);
    expect(operations.has('Generator.createCamera2d')).toBe(true);
    expect(operations.has('Generator.createCamera3d')).toBe(true);
    expect(operations.has('Scene2d.createCamera2d')).toBe(true);
    expect(operations.has('Scene2d.getCamera2d')).toBe(true);
  });
});
