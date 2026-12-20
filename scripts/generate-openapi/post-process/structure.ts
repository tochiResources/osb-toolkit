import {
  existsSync,
  mkdirSync,
  readdirSync,
  readFileSync,
  renameSync,
  rmSync,
  writeFileSync,
} from 'node:fs';
import { dirname, join } from 'node:path';

import { modelSegments, pascalName, relativeSpecifier, tagCategory } from '../layout';

function moveToCategory(root: string, relative: string, target: string): void {
  const from = join(root, relative);
  const to = join(root, target);
  mkdirSync(dirname(to), { recursive: true });
  renameSync(from, to);
}

/** Rewrites relative `.ts` imports after model/API files move into category folders. */
export function restructureTypeScriptGenerated(root: string): void {
  const modelsDir = join(root, 'models');
  const modelNames = readdirSync(modelsDir)
    .filter(file => file.endsWith('.ts') && file !== 'index.ts')
    .map(file => file.slice(0, -'.ts'.length));
  const modelPaths = new Map(
    modelNames.map(name => [name, [...modelSegments(name), name] as string[]])
  );

  const apiDir = join(root, 'api');
  const apiNames = readdirSync(apiDir)
    .filter(file => file.endsWith('.ts') && file !== 'index.ts')
    .map(file => file.slice(0, -'.ts'.length));
  const apiPaths = new Map(
    apiNames.map(name => {
      const tag = name.slice(0, -'API'.length);
      return [name, ['api', tagCategory(tag), name] as string[]];
    })
  );

  const rewrite = (text: string, fromSegments: string[]): string =>
    text.replace(/(from\s+['"])(\.[^'"]+)(['"])/g, (match, head, specifier: string, tail) => {
      let target: string[] | undefined;
      if (specifier === '../runtime') {
        target = ['runtime'];
      } else if (specifier.startsWith('../models/')) {
        target = modelPaths.get(specifier.slice('../models/'.length));
      } else if (specifier.startsWith('./') && fromSegments[0] === 'models') {
        target = modelPaths.get(specifier.slice('./'.length));
      } else if (specifier.startsWith('../api/')) {
        target = apiPaths.get(specifier.slice('../api/'.length));
      } else if (specifier.startsWith('./') && fromSegments[0] === 'api') {
        target = apiPaths.get(specifier.slice('./'.length));
      }
      if (!target) return match;
      return `${head}${relativeSpecifier(fromSegments, target)}${tail}`;
    });

  for (const name of modelNames) {
    const source = join(modelsDir, `${name}.ts`);
    const segments = modelSegments(name);
    const text = rewrite(readFileSync(source, 'utf8'), segments);
    const destination = join(modelsDir, ...segments.slice(1), `${name}.ts`);
    mkdirSync(dirname(destination), { recursive: true });
    writeFileSync(destination, text, 'utf8');
    rmSync(source, { force: true });
  }
  writeFileSync(
    join(modelsDir, 'index.ts'),
    `${modelNames
      .slice()
      .sort()
      .map(name => {
        const segments = modelSegments(name);
        return `export * from './${segments.slice(1).join('/')}/${name}';`;
      })
      .join('\n')}\n`,
    'utf8'
  );

  for (const name of apiNames) {
    const source = join(apiDir, `${name}.ts`);
    const tag = name.slice(0, -'API'.length);
    const category = tagCategory(tag);
    const text = rewrite(readFileSync(source, 'utf8'), ['api', category]);
    const destination = join(apiDir, category, `${name}.ts`);
    mkdirSync(dirname(destination), { recursive: true });
    writeFileSync(destination, text, 'utf8');
    rmSync(source, { force: true });
  }
  writeFileSync(
    join(apiDir, 'index.ts'),
    `${apiNames
      .slice()
      .sort()
      .map(name => {
        const tag = name.slice(0, -'API'.length);
        return `export * from './${tagCategory(tag)}/${name}';`;
      })
      .join('\n')}\n`,
    'utf8'
  );
}

/** Rewrites Python `osbtk.models.*`/`osbtk.api.*` imports after category moves. */
export function restructurePythonGenerated(root: string): void {
  const modelsDir = join(root, 'models');
  const apiDir = join(root, 'api');

  const parseInit = (dir: string, packageName: string): Map<string, string> => {
    const initPath = join(dir, '__init__.py');
    const map = new Map<string, string>();
    for (const line of readFileSync(initPath, 'utf8').split(/\r?\n/)) {
      const match = new RegExp(`^from ${packageName}\\.(\\w+) import (.+)$`).exec(line);
      if (match) map.set(match[1]!, match[2]!);
    }
    return map;
  };

  const modelExports = parseInit(modelsDir, 'osbtk.models');
  const modelFiles = readdirSync(modelsDir).filter(
    file => file.endsWith('.py') && file !== '__init__.py'
  );
  const modelSegmentsByModule = new Map<string, string[]>();
  for (const file of modelFiles) {
    const module = file.slice(0, -'.py'.length);
    let className = modelExports.get(module)?.split(',')[0]?.split(' as ')[0]?.trim();
    if (!className) {
      const source = readFileSync(join(modelsDir, file), 'utf8');
      className = /^class (\w+)\(BaseModel\):/m.exec(source)?.[1];
    }
    if (!className) throw new Error(`openapi: cannot classify Python model module ${module}`);
    modelSegmentsByModule.set(module, modelSegments(className).slice(1));
  }

  const apiExports = parseInit(apiDir, 'osbtk.api');
  const apiFiles = readdirSync(apiDir).filter(
    file => file.endsWith('.py') && file !== '__init__.py'
  );
  const apiCategoryByModule = new Map<string, string>();
  for (const file of apiFiles) {
    const module = file.slice(0, -'.py'.length);
    const exported = apiExports.get(module) ?? '';
    const apiClass = exported.split(',')[0]!.split(' as ')[0]!.trim();
    const tag = apiClass.replace(/API$/, '');
    apiCategoryByModule.set(module, tagCategory(tag));
  }

  const rewrite = (text: string, packageName: 'models' | 'api'): string =>
    text.replace(
      new RegExp(`from osbtk\\.${packageName}\\.(\\w+) import`, 'g'),
      (match, module: string) => {
        const segments =
          packageName === 'models'
            ? modelSegmentsByModule.get(module)
            : apiCategoryByModule.has(module)
              ? [apiCategoryByModule.get(module)!]
              : undefined;
        return segments
          ? `from osbtk.${packageName}.${segments.join('.')}.${module} import`
          : match;
      }
    );

  const modelEntriesBySegments = new Map<string, { module: string; export: string }[]>();
  for (const file of modelFiles) {
    const module = file.slice(0, -'.py'.length);
    const segments = modelSegmentsByModule.get(module)!;
    const key = segments.join('/');
    const entries = modelEntriesBySegments.get(key) ?? [];
    entries.push({ module, export: modelExports.get(module) ?? '' });
    modelEntriesBySegments.set(key, entries);

    const source = join(modelsDir, file);
    const text = rewrite(readFileSync(source, 'utf8'), 'models');
    const destination = join(modelsDir, ...segments, file);
    mkdirSync(dirname(destination), { recursive: true });
    writeFileSync(destination, text, 'utf8');
    rmSync(source, { force: true });
  }
  writeFileSync(
    join(modelsDir, '__init__.py'),
    `# coding: utf-8\n\n# flake8: noqa\n# import models into model package\n` +
      `${[...modelEntriesBySegments.entries()]
        .sort(([a], [b]) => a.localeCompare(b))
        .flatMap(([key, entries]) =>
          entries
            .sort((a, b) => a.module.localeCompare(b.module))
            .map(
              entry =>
                `from osbtk.models.${key.replaceAll('/', '.')}.${entry.module} import ${entry.export}`
            )
        )
        .join('\n')}\n`,
    'utf8'
  );
  const lazyInit = (exports: { name: string; module: string }[], header: string): string => {
    const entries = exports
      .slice()
      .sort((a, b) => a.name.localeCompare(b.name))
      .map(entry => `    ${JSON.stringify(entry.name)}: ${JSON.stringify(entry.module)},`);
    return `${header}
from importlib import import_module

_EXPORTS = {
${entries.join('\n')}
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
`;
  };
  for (const [key, entries] of [...modelEntriesBySegments.entries()].sort(([a], [b]) =>
    a.localeCompare(b)
  )) {
    const segments = key.split('/');
    const exportNames = entries.map(entry => ({
      name: entry.export.split(' as ').pop()!.trim(),
      module: entry.module,
    }));
    writeFileSync(
      join(modelsDir, ...segments, '__init__.py'),
      lazyInit(exportNames, '# coding: utf-8\n\n# flake8: noqa'),
      'utf8'
    );
  }
  const apiSegmentEntries = [...modelEntriesBySegments.entries()].filter(([key]) =>
    key.startsWith('api/')
  );
  if (apiSegmentEntries.length > 0) {
    const apiExports = apiSegmentEntries.flatMap(([key, entries]) => {
      const category = key.split('/')[1]!;
      return entries.map(entry => ({
        name: entry.export.split(' as ').pop()!.trim(),
        module: `${category}.${entry.module}`,
      }));
    });
    writeFileSync(
      join(modelsDir, 'api', '__init__.py'),
      lazyInit(apiExports, '# coding: utf-8\n\n# flake8: noqa'),
      'utf8'
    );
  }

  for (const file of apiFiles) {
    const module = file.slice(0, -'.py'.length);
    const category = apiCategoryByModule.get(module)!;
    const source = join(apiDir, file);
    let text = readFileSync(source, 'utf8');
    text = rewrite(text, 'models');
    text = rewrite(text, 'api');
    const destination = join(apiDir, category, file);
    mkdirSync(dirname(destination), { recursive: true });
    writeFileSync(destination, text, 'utf8');
    rmSync(source, { force: true });
  }
  writeFileSync(
    join(apiDir, '__init__.py'),
    `# flake8: noqa\n\n# import apis into api package\n` +
      `${apiFiles
        .slice()
        .sort((a, b) => a.localeCompare(b))
        .map(file => {
          const module = file.slice(0, -'.py'.length);
          const category = apiCategoryByModule.get(module)!;
          return `from osbtk.api.${category}.${module} import ${apiExports.get(module) ?? ''}`;
        })
        .join('\n')}\n`,
    'utf8'
  );
  for (const category of new Set(apiCategoryByModule.values())) {
    const lines = apiFiles
      .filter(file => apiCategoryByModule.get(file.slice(0, -'.py'.length)) === category)
      .sort()
      .map(file => {
        const module = file.slice(0, -'.py'.length);
        return `from osbtk.api.${category}.${module} import ${apiExports.get(module) ?? ''}`;
      });
    writeFileSync(
      join(apiDir, category, '__init__.py'),
      `# flake8: noqa\n\n# import apis into api package\n${lines.join('\n')}\n`,
      'utf8'
    );
  }
}

/** Moves C# raw model/API files into category folders without changing namespaces. */
export function restructureCSharpGenerated(root: string): void {
  const supporting = new Set(['AbstractOpenAPISchema']);
  const move = (directory: string, categoryFor: (name: string) => string): void => {
    const dir = join(root, directory);
    if (!existsSync(dir)) return;
    const files = readdirSync(dir).filter(file => file.endsWith('.cs'));
    for (const file of files) {
      const name = file.slice(0, -'.cs'.length);
      if (supporting.has(name)) continue;
      const category = pascalName(categoryFor(name));
      moveToCategory(root, join(directory, file), join(directory, category, file));
    }
  };
  move('Api', name => tagCategory(name.slice(0, -'API'.length)));
  const modelDir = join(root, 'Model');
  if (!existsSync(modelDir)) return;
  for (const file of readdirSync(modelDir).filter(file => file.endsWith('.cs'))) {
    const name = file.slice(0, -'.cs'.length);
    if (supporting.has(name)) continue;
    const segments = modelSegments(name).slice(1).map(pascalName);
    moveToCategory(root, join('Model', file), join('Model', ...segments, file));
  }
}

/** Moves Rust model files into category folders and rebuilds module re-exports. */
export function restructureRustGenerated(modelsDir: string): void {
  const modPath = join(modelsDir, 'mod.rs');
  const modules = new Map<string, string>();
  for (const line of readFileSync(modPath, 'utf8').split(/\r?\n/)) {
    const match = /^pub use self::(\w+)::(\w+);$/.exec(line.trim());
    if (match) modules.set(match[1]!, match[2]!);
  }
  const segmentsByModule = new Map<string, string[]>();
  for (const [module, className] of modules) {
    segmentsByModule.set(module, modelSegments(className).slice(1));
  }
  const entriesByPath = new Map<string, { module: string; className: string }[]>();
  for (const [module, segments] of segmentsByModule) {
    const source = join(modelsDir, `${module}.rs`);
    if (!existsSync(source)) continue;
    const destination = join(modelsDir, ...segments, `${module}.rs`);
    mkdirSync(dirname(destination), { recursive: true });
    renameSync(source, destination);
    const key = segments.join('/');
    const entries = entriesByPath.get(key) ?? [];
    entries.push({ module, className: modules.get(module)! });
    entriesByPath.set(key, entries);
  }
  for (const [key, entries] of entriesByPath) {
    const segments = key.split('/');
    writeFileSync(
      join(modelsDir, ...segments, 'mod.rs'),
      entries
        .sort((a, b) => a.module.localeCompare(b.module))
        .map(entry => `mod ${entry.module};\npub use self::${entry.module}::${entry.className};`)
        .join('\n') + '\n',
      'utf8'
    );
  }
  const apiCategories = [...entriesByPath.keys()]
    .filter(key => key.startsWith('api/'))
    .map(key => key.split('/')[1]!)
    .filter((category, index, list) => list.indexOf(category) === index)
    .sort();
  if (apiCategories.length > 0) {
    writeFileSync(
      join(modelsDir, 'api', 'mod.rs'),
      apiCategories
        .map(category => `pub mod ${category};\npub use self::${category}::*;`)
        .join('\n') + '\n',
      'utf8'
    );
  }
  const rootDirectories = [
    ...new Set([...entriesByPath.keys()].map(key => key.split('/')[0]!)),
  ].sort();
  const root = rootDirectories
    .map(directory => `pub mod ${directory};\npub use self::${directory}::*;`)
    .join('\n');
  writeFileSync(modPath, `${root}\n`, 'utf8');
}
