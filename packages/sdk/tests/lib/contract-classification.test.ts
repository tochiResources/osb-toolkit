import { existsSync, readFileSync } from 'node:fs';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { root, sectionPath } from './helpers';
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
    const python = readFileSync(join(root, files[3]), 'utf8');
    const csharp = readFileSync(join(root, files[1]), 'utf8');
    const java = readFileSync(join(root, files[2]), 'utf8');
    const cpp = readFileSync(join(root, files[5]), 'utf8');
    const go = readFileSync(join(root, files[4]), 'utf8');
    const rust = readFileSync(join(root, files[6]), 'utf8');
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
      expect(ts).toContain(`async ${name}(index: number):`);
      expect(ts).toContain(`async ${name}(name: string):`);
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

  it('lists every contract operation in the TypeScript operation manifest', () => {
    const manifest = readFileSync(
      join(root, 'examples/typescript/operations/all-operations.ts'),
      'utf8'
    );
    const listed = [...manifest.matchAll(/operation: '([^']+)'/g)].map(match => match[1]!);
    const expected = [...new Set(operations.map(operation => operation.operationId!))];
    expect(listed.sort()).toEqual(expected.sort());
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
    expect(tsScene2d).toContain('static async addChild(child: Node2dChild, scene: Scene2dModel)');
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
      'public static moe.tochi.osbtk.model.Scene2d addChild(moe.tochi.osbtk.model.Node2d child, moe.tochi.osbtk.model.Scene2d scene)'
    );
    const csharpScene2d = readFileSync(
      join(root, 'bindings/csharp/tochiRes.osbTK/src/Client/Base/Runtime/Scene2d.cs'),
      'utf8'
    );
    expect(csharpScene2d).toContain(
      'public static Model.Scene2d AddChild(Model.Node2dChild Child, Model.Scene2d Scene)'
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
      expect(baseFile).toContain(`export abstract class ${tag}`);
      expect(baseFile).toContain('abstract class');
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
  it('generates an abstract inherited scene-object hierarchy across languages', () => {
    const tsRoot = join(root, 'packages/sdk/src/lib/client/base/runtime');
    expect(readFileSync(join(tsRoot, 'Object2d.ts'), 'utf8')).toContain(
      'export abstract class Object2d'
    );
    expect(readFileSync(join(tsRoot, 'Node2d.ts'), 'utf8')).toContain(
      'export abstract class Node2d extends Object2dBase'
    );
    expect(readFileSync(join(tsRoot, 'Sprite2d.ts'), 'utf8')).toContain(
      'export abstract class Sprite2d extends Object2dBase'
    );
    const tsLine2d = readFileSync(join(tsRoot, 'Line2d.ts'), 'utf8');
    expect(tsLine2d).toContain('export abstract class Line2d extends Sprite2dBase');
    expect(tsLine2d).not.toContain('static async addChild(');
    expect(readFileSync(join(tsRoot, 'Object2d.ts'), 'utf8')).toContain('static async addChild(');
    expect(readFileSync(join(tsRoot, 'Animation.ts'), 'utf8')).toContain(
      'export abstract class Animation extends Sprite'
    );

    const csRoot = join(root, 'bindings/csharp/tochiRes.osbTK/src/Client/Base/Runtime');
    expect(readFileSync(join(csRoot, 'Node2d.cs'), 'utf8')).toContain(
      'public abstract class Node2d : Object2d'
    );
    expect(readFileSync(join(csRoot, 'Line2d.cs'), 'utf8')).toContain(
      'public abstract class Line2d : Sprite2d'
    );
    expect(readFileSync(join(csRoot, 'Animation.cs'), 'utf8')).toContain(
      'public abstract class Animation : Sprite'
    );

    const pyRoot = join(root, 'bindings/python/osbtk/client/_base/runtime');
    expect(readFileSync(join(pyRoot, 'node2d.py'), 'utf8')).toContain(
      'class Node2d(Object2dBase, ABC):'
    );
    expect(readFileSync(join(pyRoot, 'line2d.py'), 'utf8')).toContain(
      'class Line2d(Sprite2dBase, ABC):'
    );
    expect(readFileSync(join(pyRoot, 'object2d.py'), 'utf8')).toContain('class Object2d(ABC):');

    const javaRoot = join(root, 'bindings/java/src/main/java/moe/tochi/osbtk/client/base/runtime');
    expect(readFileSync(join(javaRoot, 'Node2d.java'), 'utf8')).toContain(
      'public abstract class Node2d extends Object2d'
    );
    expect(readFileSync(join(javaRoot, 'Line2d.java'), 'utf8')).toContain(
      'public abstract class Line2d extends Sprite2d'
    );
    expect(readFileSync(join(javaRoot, 'Animation.java'), 'utf8')).toContain(
      'public abstract class Animation extends Sprite'
    );

    const goRoot = join(root, 'bindings/go/osbtk/client/runtime');
    expect(readFileSync(join(goRoot, 'base_node2d.go'), 'utf8')).toMatch(
      /type node2dBase struct \{\s*object2dBase/
    );
    expect(readFileSync(join(goRoot, 'base_line2d.go'), 'utf8')).toMatch(
      /type line2dBase struct \{\s*sprite2dBase/
    );
    expect(readFileSync(join(goRoot, 'base_animation.go'), 'utf8')).toContain('*spriteBase');

    const cpp = readFileSync(join(root, 'bindings/cpp/osbtk_osb_client.hpp'), 'utf8');
    expect(cpp).toContain('class Node2dBase : public Object2dBase {');
    expect(cpp).toContain('class Line2dBase : public Sprite2dBase {');
    expect(cpp).toContain('virtual ~Object2dBase() = 0;');
    expect(cpp).toContain('inline Object2dBase::~Object2dBase() = default;');
    expect(cpp).not.toContain('class Object2dBase {\npublic:\n    /// Create');

    const rust = readFileSync(join(root, 'crates/osb-sdk/src/osb_client.rs'), 'utf8');
    expect(rust).toContain('pub trait Node2dOps: Object2dOps');
    expect(rust).toContain('pub trait Line2dOps: Sprite2dOps');
    expect(rust).toContain('impl Sprite2dOps for Line2d {}');
    expect(rust).toContain("std::ops::Deref for Animation<'a>");
  });

  it('keeps cameras on worlds and cameras, and gives worlds node transform fields', () => {
    const contract = JSON.parse(
      readFileSync(join(root, 'bindings/openapi/osbtk.openapi.json'), 'utf8')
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
    expect(operations.has('Camera2d.create')).toBe(true);
    expect(operations.has('Camera3d.create')).toBe(true);
  });
});
