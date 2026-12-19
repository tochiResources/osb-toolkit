import { readFileSync } from 'node:fs';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { filesUnder, root, SOURCE_SCAN_TIMEOUT } from './helpers';

/** Overload parameter-name lists of every `async name(...): Promise<void>;` declaration. */
function overloads(source: string): Map<string, string[][]> {
  const map = new Map<string, string[][]>();
  for (const match of source.matchAll(/^\s+async (\w+)\(([^)]*)\): Promise<void>;$/gm)) {
    const params = match[2]!
      .split(',')
      .map(param => param.trim().split(/[?:]/)[0]!.trim())
      .filter(Boolean);
    map.set(match[1]!, [...(map.get(match[1]!) ?? []), params]);
  }
  return map;
}

describe('generated command overloads', { timeout: SOURCE_SCAN_TIMEOUT }, () => {
  const dir = join(root, 'packages/js/src/generated/client/base/runtime/storyboard');
  const commandClients = filesUnder(dir).filter(file =>
    /[\\/](Sprite|Group|Node[23]d|Object[23]d|Sprite[23]d)\.ts$/.test(file)
  );
  const commands = /^(fade|move|moveX|moveY|moveZ|scale|scaleVec|scaleX|scaleY|scaleZ|rotate|rotateX|rotateY|rotateZ|anchor|anchorX|anchorY|anchorZ|color|colorHsb|orientation|parameter|additive|flipH|flipV)$/;

  it('covers the command clients', () => {
    expect(commandClients.length).toBeGreaterThanOrEqual(6);
  });

  it('never declares a command without a time or without values', () => {
    for (const file of commandClients) {
      for (const [name, sets] of overloads(readFileSync(file, 'utf8'))) {
        if (!commands.test(name)) continue;
        for (const params of sets) {
          if (params.length === 1 && params[0] === 'options') continue;
          const label = `${file}: ${name}(${params.join(', ')})`;
          // osu! commands always need a time; an easing alone or a span without values is invalid.
          expect(params.length, label).toBeGreaterThan(0);
          expect(params.filter(param => param !== 'easing').length, label).toBeGreaterThan(0);
          if (params[0] === 'easing') expect(params.length, label).toBeGreaterThan(3);
        }
      }
    }
  });

  it('offers OsbSprite forms: (time, value), (startTime, endTime, ...) and an easing-first form', () => {
    const sprite = overloads(readFileSync(join(dir, 'Sprite.ts'), 'utf8'));
    expect(sprite.get('fade')).toEqual(
      expect.arrayContaining([
        ['time', 'fade'],
        ['startTime', 'endTime', 'startFade', 'endFade'],
        ['easing', 'startTime', 'endTime', 'startFade', 'endFade'],
      ])
    );
    const toggles = overloads(readFileSync(join(dir, 'Sprite2d.ts'), 'utf8'));
    expect(toggles.get('additive')).toEqual(expect.arrayContaining([['time'], ['startTime', 'endTime']]));
    const group = overloads(readFileSync(join(dir, 'Group.ts'), 'utf8'));
    expect(group.get('command')?.[0]?.slice(0, 2)).toEqual(['kind', 'time']);
  });
});
