import { readFileSync } from 'node:fs';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

import { Runtime, Stateless } from '../src/runtime/index.js';
import { IO as IONoun } from '../src/runtime/stateless/index.js';
/** The corpus is also exercised by the Rust, TS, C#, C++ and Python bindings. */
const corpusPath = fileURLToPath(
  new URL('../../../crates/osb-runtime/tests/golden/storyboarding3d/basic.json', import.meta.url)
);

interface Expect {
  spriteCount?: number;
  firstSpritePath?: string;
}

interface Case {
  input: unknown;
  expect: Expect;
}

describe('@tochii/osb-sdk-wasm stateless wasm API', () => {
  it('reports the version', () => {
    const version = Stateless.Engine.version() as { version: string };
    expect(version.version).toBeTruthy();
  });

  it('exposes generated IO noun classes on the Stateless facade', () => {
    expect(Stateless.IO).toBe(IONoun);
    expect(typeof Stateless.IO.rename).toBe('function');
    expect(Stateless.IO.rename({ from: 'a', to: 'b' })).toHaveProperty('error');
  });

  it('bakes the shared golden corpus', () => {
    const corpus = JSON.parse(readFileSync(corpusPath, 'utf8')) as { cases: Case[] };
    expect(corpus.cases.length).toBeGreaterThan(0);
    const runtime = new Runtime();
    try {
      for (const testCase of corpus.cases) {
        const baked = runtime.exec({
          op: 'Generator.generateScene',
          scene: { scene3d: testCase.input },
        }) as { layers: { sprites: { texturePath: string }[] }[] };
        const sprites = baked.layers.flatMap(layer => layer.sprites);
        if (testCase.expect.spriteCount !== undefined) {
          expect(sprites).toHaveLength(testCase.expect.spriteCount);
        }
        if (testCase.expect.firstSpritePath !== undefined) {
          expect(sprites[0]?.texturePath).toBe(testCase.expect.firstSpritePath);
        }
      }
    } finally {
      runtime.dispose();
    }
  });

  it('parses a beatmap summary', () => {
    const beatmap = Stateless.Parsing.parseOsu({
      text:
        'osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n' +
        '[TimingPoints]\n0,500,4,2,1,100,1,0\n' +
        '[HitObjects]\n256,192,1000,1,0\n',
    }) as { audioFilename: string; hitObjects: { kind: string }[] };
    expect(beatmap.audioFilename).toBe('song.mp3');
    expect(beatmap.hitObjects[0]?.kind).toBe('Circle');
  });

  it('parses an osb summary', () => {
    const summary = Stateless.Parsing.parseOsb({
      text: '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n',
    }) as {
      spriteCount: number;
    };
    expect(summary.spriteCount).toBe(1);
  });
});
