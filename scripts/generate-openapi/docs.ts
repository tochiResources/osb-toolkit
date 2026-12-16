import { execSync } from 'node:child_process';
import { mkdirSync, mkdtempSync, readFileSync, readdirSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { emitOsbClientDocs } from './osb_client';
import { root, specPath } from './shared';

/** Where the generated SDK reference is written (VitePress source). */
const output = join(root, 'docs', 'reference', 'api');

/**
 * Generates the SDK reference from the checked-in contract: the osbClient
 * class/options pages come from the contract metadata, while the raw
 * request/response models stay verbatim from the OpenAPI markdown generator.
 */
export function generateDocs(): void {
  const out = mkdtempSync(join(tmpdir(), 'osbtk-docs-'));
  try {
    execSync(
      [
        'yarn openapi-generator-cli generate',
        `-i "${specPath}"`,
        '-g markdown',
        `-o "${out}"`,
      ].join(' '),
      { cwd: root, stdio: 'inherit', shell: true }
    );

    mkdirSync(join(output, 'models'), { recursive: true });
    // Models can be renamed or removed by a contract change, so clear the
    // generated pages before writing the fresh set.
    rmSync(join(output, 'models'), { recursive: true, force: true });
    mkdirSync(join(output, 'models'), { recursive: true });
    const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
      components: {
        schemas: Record<string, { properties?: Record<string, { readOnly?: boolean }> }>;
      };
    };
    const modelFiles = readdirSync(join(out, 'Models')).filter(file => file.endsWith('.md'));
    for (const file of modelFiles) {
      let text = readFileSync(join(out, 'Models', file), 'utf8')
        .replaceAll('../Models/', './')
        .replace(/\[\[Back to Model list\].*$/m, '');
      const schemaName = file.replace(/\.md$/, '');
      const properties = spec.components.schemas[schemaName]?.properties ?? {};
      for (const [property, definition] of Object.entries(properties)) {
        if (!definition.readOnly) continue;
        const row = new RegExp(
          `^(\\| \\*\\*${property}\\*\\* \\|[^\\n]*?)(\\[default to [^\\]]+\\] \\|)$`,
          'm'
        );
        text = text.replace(row, '$1[readonly] $2');
      }
      writeFileSync(join(output, 'models', file), text, 'utf8');
    }
    writeFileSync(
      join(output, 'models', 'index.md'),
      [
        '# Models',
        '',
        ...modelFiles.map(file => `- [${file.replace(/\.md$/, '')}](./${file})`).sort(),
        '',
      ].join('\n'),
      'utf8'
    );

    emitOsbClientDocs();
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
