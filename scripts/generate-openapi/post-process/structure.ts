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

import { modelCategory, pascalName, relativeSpecifier, tagCategory } from '../layout';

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
    modelNames.map(name => [name, ['models', modelCategory(name), name] as string[]])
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
    const category = modelCategory(name);
    const text = rewrite(readFileSync(source, 'utf8'), ['models', category]);
    const destination = join(modelsDir, category, `${name}.ts`);
    mkdirSync(dirname(destination), { recursive: true });
    writeFileSync(destination, text, 'utf8');
    rmSync(source, { force: true });
  }
  writeFileSync(
    join(modelsDir, 'index.ts'),
    `${modelNames
      .slice()
      .sort()
      .map(name => `export * from './${modelCategory(name)}/${name}';`)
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
  const modelCategoryByModule = new Map<string, string>();
  for (const file of modelFiles) {
    const module = file.slice(0, -'.py'.length);
    let className = modelExports.get(module)?.split(',')[0]?.split(' as ')[0]?.trim();
    if (!className) {
      const source = readFileSync(join(modelsDir, file), 'utf8');
      className = /^class (\w+)\(BaseModel\):/m.exec(source)?.[1];
    }
    if (!className) throw new Error(`openapi: cannot classify Python model module ${module}`);
    modelCategoryByModule.set(module, modelCategory(className));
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
        const category =
          packageName === 'models'
            ? modelCategoryByModule.get(module)
            : apiCategoryByModule.get(module);
        return category ? `from osbtk.${packageName}.${category}.${module} import` : match;
      }
    );

  for (const file of modelFiles) {
    const module = file.slice(0, -'.py'.length);
    const category = modelCategoryByModule.get(module)!;
    const source = join(modelsDir, file);
    const text = rewrite(readFileSync(source, 'utf8'), 'models');
    const destination = join(modelsDir, category, file);
    mkdirSync(dirname(destination), { recursive: true });
    writeFileSync(destination, text, 'utf8');
    rmSync(source, { force: true });
  }
  writeFileSync(
    join(modelsDir, '__init__.py'),
    `# coding: utf-8\n\n# flake8: noqa\n# import models into model package\n` +
      `${modelFiles
        .slice()
        .sort((a, b) => a.localeCompare(b))
        .map(file => {
          const module = file.slice(0, -'.py'.length);
          const category = modelCategoryByModule.get(module)!;
          return `from osbtk.models.${category}.${module} import ${modelExports.get(module) ?? ''}`;
        })
        .join('\n')}\n`,
    'utf8'
  );
  for (const category of new Set(modelCategoryByModule.values())) {
    const lines = modelFiles
      .filter(file => modelCategoryByModule.get(file.slice(0, -'.py'.length)) === category)
      .sort()
      .map(file => {
        const module = file.slice(0, -'.py'.length);
        return `from osbtk.models.${category}.${module} import ${modelExports.get(module) ?? ''}`;
      });
    writeFileSync(
      join(modelsDir, category, '__init__.py'),
      `# coding: utf-8\n\n# flake8: noqa\n${lines.join('\n')}\n`,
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
  move('Model', modelCategory);
  move('Api', name => tagCategory(name.slice(0, -'API'.length)));
}

/** Moves Rust model files into category folders and rebuilds module re-exports. */
export function restructureRustGenerated(modelsDir: string): void {
  const modPath = join(modelsDir, 'mod.rs');
  const modules = new Map<string, string>();
  for (const line of readFileSync(modPath, 'utf8').split(/\r?\n/)) {
    const match = /^pub use self::(\w+)::(\w+);$/.exec(line.trim());
    if (match) modules.set(match[1]!, match[2]!);
  }
  const categoryByModule = new Map<string, string>();
  for (const [module, className] of modules) {
    categoryByModule.set(module, modelCategory(className));
  }
  for (const [module, category] of categoryByModule) {
    const source = join(modelsDir, `${module}.rs`);
    if (!existsSync(source)) continue;
    const destination = join(modelsDir, category, `${module}.rs`);
    mkdirSync(dirname(destination), { recursive: true });
    renameSync(source, destination);
  }
  const categories = [...new Set(categoryByModule.values())].sort();
  for (const category of categories) {
    const entries = [...modules.entries()]
      .filter(([module]) => categoryByModule.get(module) === category)
      .sort(([a], [b]) => a.localeCompare(b));
    writeFileSync(
      join(modelsDir, category, 'mod.rs'),
      entries
        .map(([module, className]) => `mod ${module};\npub use self::${module}::${className};`)
        .join('\n') + '\n',
      'utf8'
    );
  }
  const root = categories
    .map(category => `pub mod ${category};\npub use self::${category}::*;`)
    .join('\n');
  writeFileSync(modPath, `${root}\n`, 'utf8');
}
