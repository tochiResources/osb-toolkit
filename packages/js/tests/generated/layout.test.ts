import { existsSync, readdirSync, readFileSync } from 'node:fs';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import {
  bindings,
  clientSegmentsFor,
  contractTags,
  csClientFile,
  csModelFile,
  isRuntimeTag,
  javaClientFile,
  pyClientFile,
  pyModelFile,
  root,
  rustModelFile,
  tsClientFile,
  tsModelFile,
  SOURCE_SCAN_TIMEOUT,
} from './helpers';

describe('generated SDK package and category layout', { timeout: SOURCE_SCAN_TIMEOUT }, () => {
  it('uses the renamed package layout and generated output directory', () => {
    expect(existsSync(join(root, 'packages/js'))).toBe(true);
    expect(existsSync(join(root, 'packages/wasm'))).toBe(true);
    expect(existsSync(join(root, 'bindings'))).toBe(false);
    expect(existsSync(join(root, 'packages/js/src/lib'))).toBe(false);
    expect(existsSync(join(root, 'packages/js/src/generated'))).toBe(true);

    const rootPackage = JSON.parse(readFileSync(join(root, 'package.json'), 'utf8')) as {
      workspaces: string[];
    };
    expect(rootPackage.workspaces).toEqual(['packages/js', 'packages/wasm', 'docs']);
    const wasmPackage = JSON.parse(
      readFileSync(join(bindings, 'wasm/package.json'), 'utf8')
    ) as { name: string };
    expect(wasmPackage.name).toBe('@tochii/osb-sdk-wasm');
    const jsPackage = JSON.parse(readFileSync(join(bindings, 'js/package.json'), 'utf8')) as {
      dependencies: Record<string, string>;
    };
    expect(jsPackage.dependencies['@tochii/osb-sdk-wasm']).toBe('workspace:*');
  });

  it('publishes js and wasm with READMEs, catalogued toolchain and no private flags', () => {
    const catalog = readFileSync(join(root, '.yarnrc.yml'), 'utf8');
    expect(catalog).toMatch(/"@deltabox\/toolchain": \^\d+\.\d+\.\d+/);

    const rootPackage = JSON.parse(readFileSync(join(root, 'package.json'), 'utf8')) as {
      devDependencies: Record<string, string>;
    };
    expect(rootPackage.devDependencies['@deltabox/toolchain']).toBe('catalog:');

    for (const [name, packageName] of [
      ['js', '@tochii/osb-sdk-js'],
      ['wasm', '@tochii/osb-sdk-wasm'],
    ] as const) {
      const directory = join(bindings, name);
      const manifest = JSON.parse(readFileSync(join(directory, 'package.json'), 'utf8')) as {
        private?: boolean;
        devDependencies: Record<string, string>;
      };
      expect(manifest.private, name).toBeUndefined();
      expect(manifest.devDependencies['@deltabox/toolchain'], name).toBe('catalog:');

      const readme = readFileSync(join(directory, 'README.md'), 'utf8');
      expect(readme).toContain(`# \`${packageName}\``);
      expect(readme).toContain(
        'Full documentation, guides, examples and the API reference live at'
      );
      expect(readme).toContain('[osbtk.tochi.moe](https://osbtk.tochi.moe)');
      expect(readme).toContain(
        'https://github.com/tochiResources/osb-toolkit/releases/latest'
      );
    }
  });

  it('splits generated models and APIs into category folders without changing namespaces', () => {
    for (const [name, category] of [
      ['Node2d', 'storyboard'],
      ['World', 'scene'],
      ['Color4', 'color'],
      ['TimelineTree', 'timeline'],
      ['ImageOptions', 'image'],
    ] as const) {
      expect(existsSync(tsModelFile(name)), `TS ${name}`).toBe(true);
      expect(existsSync(csModelFile(name)), `C# ${name}`).toBe(true);
      expect(existsSync(pyModelFile(name)), `Python ${name}`).toBe(true);
      expect(existsSync(rustModelFile(name)), `Rust ${name}`).toBe(true);
      expect(tsModelFile(name)).toContain(join('models', category));
      expect(csModelFile(name)).toContain(
        join('Generated', 'Model', category[0]!.toUpperCase() + category.slice(1))
      );
      expect(pyModelFile(name)).toContain(join('models', category));
      expect(rustModelFile(name)).toContain(join('models', category));
    }

    for (const [name, category] of [
      ['WorldCreateRequest', 'scene'],
      ['AudioDurationResult', 'audio'],
    ] as const) {
      expect(existsSync(tsModelFile(name)), `TS ${name}`).toBe(true);
      expect(existsSync(csModelFile(name)), `C# ${name}`).toBe(true);
      expect(existsSync(pyModelFile(name)), `Python ${name}`).toBe(true);
      expect(existsSync(rustModelFile(name)), `Rust ${name}`).toBe(true);
      expect(tsModelFile(name)).toContain(join('models', 'api', category));
      expect(csModelFile(name)).toContain(
        join('Generated', 'Model', 'Api', category[0]!.toUpperCase() + category.slice(1))
      );
      expect(pyModelFile(name)).toContain(join('models', 'api', category));
      expect(rustModelFile(name)).toContain(join('models', 'api', category));
    }
    const csharpSourceDirs = readdirSync(join(bindings, 'csharp/tochiRes.osbTK/src'));
    expect(csharpSourceDirs).toContain('Generated');
    expect(csharpSourceDirs).not.toContain('generated');

    expect(
      readFileSync(join(bindings, 'js/src/generated/api/storyboard/Node2dAPI.ts'), 'utf8')
    ).toContain('export class Node2dAPI');
    const csharpApi = readFileSync(
      join(bindings, 'csharp/tochiRes.osbTK/src/Generated/Api/Storyboard/Node2dAPI.cs'),
      'utf8'
    );
    expect(csharpApi).toMatch(/namespace tochiRes\.osbTK\.Api\b/);
    const csharpModel = readFileSync(csModelFile('Node2d'), 'utf8');
    expect(csharpModel).toMatch(/namespace tochiRes\.osbTK\.Model\b/);
    expect(
      readFileSync(join(bindings, 'python/osbtk/api/storyboard/node2d_api.py'), 'utf8')
    ).toContain('class Node2dAPI:');
    expect(
      readFileSync(join(bindings, 'python/osbtk/models/storyboard/node2d.py'), 'utf8')
    ).toContain('class Node2d(BaseModel):');
    expect(readFileSync(join(bindings, 'python/osbtk/models/__init__.py'), 'utf8')).toContain(
      'from osbtk.models.storyboard.node2d import Node2d'
    );
    expect(readFileSync(join(root, 'crates/osb-sdk/src/models/mod.rs'), 'utf8')).toContain(
      'pub use self::scene::*;'
    );
  });

  it('puts stateless classes under libraries, runtime classes under runtime, and organizes by category', () => {
    for (const tag of contractTags) {
      const segments = clientSegmentsFor(tag);
      // Single-class category folders are flattened into their section.
      expect(segments.length).toBeGreaterThanOrEqual(1);
      if (isRuntimeTag(tag)) {
        expect(segments[0], tag).toBe('runtime');
      } else if (segments[0] !== 'core') {
        expect(segments[0], tag).toBe('libraries');
      }
      expect(existsSync(tsClientFile(tag)), `TS ${tag}`).toBe(true);
      expect(existsSync(tsClientFile(tag, true)), `TS base ${tag}`).toBe(true);
      expect(existsSync(csClientFile(tag)), `C# ${tag}`).toBe(true);
      expect(existsSync(csClientFile(tag, true)), `C# base ${tag}`).toBe(true);
      expect(existsSync(pyClientFile(tag)), `Python ${tag}`).toBe(true);
      expect(existsSync(pyClientFile(tag, true)), `Python base ${tag}`).toBe(true);
      expect(existsSync(javaClientFile(tag)), `Java ${tag}`).toBe(true);
      expect(existsSync(javaClientFile(tag, true)), `Java base ${tag}`).toBe(true);
    }
    expect(clientSegmentsFor('Scene2d')[0]).toBe('runtime');
    expect(clientSegmentsFor('Scene2d')[1]).toBe('scene');
    expect(clientSegmentsFor('Generator')[0]).toBe('runtime');
    expect(clientSegmentsFor('Generator')[1]).toBe('storyboard');
    expect(clientSegmentsFor('Audio')[0]).toBe('runtime');
    // Single-class category folders (here `audio`) are flattened into the section.
    expect(clientSegmentsFor('Audio')).toEqual(['runtime']);
    expect(clientSegmentsFor('Engine')[0]).toBe('core');
    expect(clientSegmentsFor('Origin')[0]).toBe('core');
    expect(clientSegmentsFor('Origin')[1]).toBe('storyboarding');
  });

  it('keeps stateless classes abstract and constructor-free while runtime bases receive configuration and api', () => {
    for (const tag of contractTags) {
      if (isRuntimeTag(tag)) continue;
      const tsPublic = readFileSync(tsClientFile(tag), 'utf8');
      const tsBase = readFileSync(tsClientFile(tag, true), 'utf8');
      expect(tsPublic, tag).toMatch(/export abstract class /);
      expect(tsPublic, tag).not.toMatch(/\bconstructor\s*\(/);
      expect(tsBase, tag).toMatch(/export abstract class /);
      expect(tsBase, tag).not.toMatch(/\bconstructor\s*\(/);

      const pyBase = readFileSync(pyClientFile(tag, true), 'utf8');
      expect(pyBase, tag).not.toMatch(/def __init__\(/);
    }

    const runtimeValueTags = new Set([
      'Beatmap',
      'ControlPoint',
      'World',
      'World2d',
      'World3d',
      'Layer2d',
      'Layer3d',
      'EffectLayer2d',
      'EffectLayer3d',
      'StoryboardObjectGenerator',
      'StoryboardObjectScene2d',
      'StoryboardObjectScene3d',
      'Object2d',
      'Object3d',
      'Node2d',
      'Node3d',
      'Sprite2d',
      'Sprite3d',
      'Line2d',
      'Line3d',
      'Triangle2d',
      'Triangle3d',
      'Mesh2d',
      'Mesh3d',
      'Animation2d',
      'Animation3d',
      'Camera2d',
      'Camera3d',
      'Scene2d',
      'Scene3d',
    ]);
    for (const tag of contractTags.filter(tag => isRuntimeTag(tag))) {
      const valueTag = runtimeValueTags.has(tag);
      const tsBase = readFileSync(tsClientFile(tag, true), 'utf8');
      expect(tsBase, tag).toContain('configuration: Configuration');
      if (valueTag) expect(tsBase, tag).toContain('readonly value:');
      else expect(tsBase, tag).toMatch(/api: \w+API/);
      const csBase = readFileSync(csClientFile(tag, true), 'utf8');
      expect(csBase, tag).toContain('Configuration configuration');
      expect(csBase, tag).toMatch(/\w+API api/);
      const pyBase = readFileSync(pyClientFile(tag, true), 'utf8');
      expect(pyBase, tag).toContain('configuration: ApiClient');
      expect(pyBase, tag).toMatch(/api: \w+API/);
      const javaBase = readFileSync(javaClientFile(tag, true), 'utf8');
      expect(javaBase, tag).toContain('ApiClient configuration');
      expect(javaBase, tag).toMatch(/\w+API api/);

      const tsPublic = readFileSync(tsClientFile(tag), 'utf8');
      if (tag === 'Generator' || valueTag) {
        expect(tsPublic, tag).toContain(`export class ${tag}`);
      } else {
        expect(tsPublic, tag).toMatch(/export abstract class /);
        expect(tsPublic, tag).toMatch(/protected constructor\([^)]*configuration: Configuration,[^)]*\bapi: /s);
      }
    }
  });
});
