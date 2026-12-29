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

    it('forwards progress callbacks from stateless export/import operations', () => {
        const events: { operation: string; phase: string; done: boolean; fraction?: number }[] = [];
        const output = Stateless.IO.exportOsb({
            text: '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,1000,1,1\n',
            onProgress: (event: (typeof events)[number]) => events.push(event),
        }) as { value: string };
        expect(output.value).toContain('Sprite,Foreground');
        expect(events[0]).toMatchObject({ operation: 'IO.exportOsb', phase: 'start', done: false });
        expect(events.some(event => event.fraction !== undefined)).toBe(true);
        expect(events.at(-1)).toMatchObject({ operation: 'IO.exportOsb', done: true });
    });

    it('parses an osb summary', () => {
        const summary = Stateless.Parsing.parseOsb({
            text: '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n',
        }) as {
            spriteCount: number;
        };
        expect(summary.spriteCount).toBe(1);
    });

    it('runs the After Effects interop: live rows -> storyboard, plans, scripts and adapters', () => {
        const fixture = (name: string) =>
            readFileSync(
                fileURLToPath(
                    new URL(
                        `../../../crates/osb-native/tests/fixtures/conformance/${name}`,
                        import.meta.url
                    )
                ),
                'utf8'
            );
        const project = Stateless.AfterEffects.parseLive({
            snapshot: JSON.parse(fixture('golden.snapshot.json')),
        });
        const bake = { assetStripPrefix: 'assets/', assetPrefix: 'sb/' };
        const storyboard = Stateless.ImportPlan.fromAeProject({ project, options: bake }) as {
            layers: { identifier: string; sprites: unknown[] }[];
        };
        expect(storyboard.layers.map(layer => layer.identifier)).toContain('Foreground');

        const plan = Stateless.ImportPlan.create({ storyboard }) as { layers: { name: string }[] };
        expect(plan.layers.length).toBeGreaterThan(0);

        const aeDocument = Stateless.AfterEffects.buildAep({
            storyboard,
            options: { fps: 30 },
        }) as { chunks: unknown[] };
        expect(aeDocument.chunks.length).toBeGreaterThan(0);
        const aeBinary = Stateless.AfterEffects.writeAep({ document: aeDocument }) as {
            bytes: Uint8Array;
            report: { lossless: boolean };
        };
        expect(aeBinary.report.lossless).toBe(true);
        expect(aeBinary.bytes[0]).toBe(0x52);

        const scripts = Stateless.Scriptgen.storybrew({ project, bake }) as {
            files: { path: string; contents: string }[];
        };
        expect(scripts.files.map(file => file.path)).toEqual([
            'OsbScript.cs',
            'scriptslibrary/OsbScriptSource.cs',
            'scriptslibrary/compositions/Main.cs',
        ]);

        const bakes = Stateless.Render.planBakes({ project }) as { bakeCount: number };
        expect(bakes.bakeCount).toBe(0);

        const adapters = Stateless.Adapter.list() as { adapters: { id: string }[] };
        expect(adapters.adapters.map(adapter => adapter.id).slice(0, 4)).toEqual([
            'osb',
            'ae',
            'storybrew',
            'aebrew',
        ]);

        const archive = Stateless.Project.pack({
            entries: [
                { path: 'osbp.yaml', bytes: [...new TextEncoder().encode('project_name: x\n')] },
            ],
        }) as { bytes: Uint8Array };
        const listing = Stateless.Project.list({ bytes: archive.bytes }) as {
            entries: { path: string }[];
        };
        expect(listing.entries.map(entry => entry.path)).toEqual(['osbp.yaml']);
    });
});
