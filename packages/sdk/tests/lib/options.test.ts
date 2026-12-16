import { readFileSync } from 'node:fs';
import { join, relative } from 'node:path';

import { describe, expect, it } from 'vitest';

import { bindings, filesUnder, root } from './helpers';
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
