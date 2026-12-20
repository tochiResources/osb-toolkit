import { readFileSync } from 'node:fs';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import {
  root,
  tsClientFile,
  type OpenApiOperation,
  type OpenApiSchema,
  SOURCE_SCAN_TIMEOUT,
} from './helpers';
describe('generated OpenAPI documentation', { timeout: SOURCE_SCAN_TIMEOUT }, () => {
  const spec = JSON.parse(
    readFileSync(join(root, 'packages/openapi/osbtk.openapi.json'), 'utf8')
  ) as {
    paths: Record<string, { post?: OpenApiOperation }>;
    components: { schemas: Record<string, OpenApiSchema> };
  };
  const operations = Object.values(spec.paths)
    .map(item => item.post)
    .filter((operation): operation is OpenApiOperation => Boolean(operation));

  it('gives every operation a dedicated contextual description', () => {
    expect(operations.length).toBeGreaterThan(350);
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
    expect(groupOperations).toHaveLength(29);
  });

  it('keeps sprite/node factories on their natural classes', () => {
    const ids = new Set(operations.map(operation => operation.operationId));
    for (const allowed of [
      'Layer2d.createSprite',
      'Layer3d.createSprite',
      'Layer3d.createLineEx',
      'Layer.createSprite',
      'Layer.createAnimation',
      'Group.createSprite',
      'Group.createAnimation',
      'Generator.createNode2d',
      'Generator.createNode3d',
      'Generator.createCamera2d',
      'Generator.createCamera3d',
    ]) {
      expect(ids.has(allowed), `${allowed} should be available`).toBe(true);
    }
    for (const removed of [
      'Generator.createSprite',
      'Generator.createLine',
      'Generator.createTriangle',
      'Generator.createMesh',
      'Generator.getSprite',
      'Generator.getLine',
      'Generator.getTriangle',
      'Generator.getMesh',
      'Generator.createSprite2d',
      'Generator.createLine3dEx',
      'Scene2d.createSprite',
      'Scene3d.createMesh',
      'World.create',
    ]) {
      expect(ids.has(removed), `${removed} should not be available`).toBe(false);
    }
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
    const easing = readFileSync(tsClientFile('Easing', true), 'utf8');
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
    const command = readFileSync(tsClientFile('Command', true), 'utf8');
    expect(command).toContain('async call(options: HelperOptions): Promise<StoryboardCommand[]>');
    const helpers = readFileSync(tsClientFile('Helpers', true), 'utf8');
    expect(helpers).toContain('async commands(name: string): Promise<StoryboardCommand[]>');
  });
});
