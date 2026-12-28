import { mkdtempSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { createClient, Generator, type ProgressEvent } from '../../src/index';

const client = createClient();

const OSB =
    '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,1000,1,1\n M,0,0,1000,320,240,400,240\n';

function collect(events: ProgressEvent[]) {
    return (event: ProgressEvent): void => {
        events.push(event);
    };
}

function expectProgress(events: ProgressEvent[], operation: string): void {
    expect(events[0]).toMatchObject({ operation, phase: 'start', done: false });
    expect(events.at(-1)).toMatchObject({ operation, phase: 'complete', done: true });
    expect(events.some(event => event.fraction !== undefined && event.percent !== undefined)).toBe(
        true
    );
    expect(events.some(event => event.phase !== 'start' && event.phase !== 'complete')).toBe(true);
}

describe('export/import progress callbacks', () => {
    it('reports progress for storyboard/beatmap export and parsing imports', async () => {
        const exported: ProgressEvent[] = [];
        const text = (await client.io.exportOsb({
            text: OSB,
            onProgress: collect(exported),
        })) as string;
        expect(text).toContain('Sprite,Foreground');
        expectProgress(exported, 'IO.exportOsb');
        expect(
            exported.some(
                event =>
                    event.phase === 'export' &&
                    event.message?.includes('layer Foreground') &&
                    event.message.includes('sb/dot.png')
            )
        ).toBe(true);

        const parsed: ProgressEvent[] = [];
        const storyboard = await client.parsing.parseStoryboard({
            text: OSB,
            onProgress: collect(parsed),
        });
        expect(storyboard.layers.flatMap(layer => layer.sprites)).toHaveLength(1);
        expectProgress(parsed, 'Parsing.parseStoryboard');
        expect(
            parsed.some(
                event =>
                    event.message?.includes('layer Foreground') &&
                    event.message.includes('sb/dot.png')
            )
        ).toBe(true);

        const planned: ProgressEvent[] = [];
        const plan = await client.importPlan.create({
            storyboard,
            onProgress: collect(planned),
        });
        expect(plan.layers).toHaveLength(1);
        expectProgress(planned, 'ImportPlan.create');
        expect(
            planned.some(
                event =>
                    event.phase === 'plan' &&
                    event.message?.includes('layer Foreground') &&
                    event.message.includes('sb/dot.png')
            )
        ).toBe(true);
        expect(
            planned.some(
                event =>
                    event.phase === 'structure' && event.message?.includes('composition (Main)')
            )
        ).toBe(true);

        const estimated: ProgressEvent[] = [];
        const estimate = await client.importPlan.estimate({
            plan,
            onProgress: collect(estimated),
        });
        expect(estimate.layers).toBe(1);
        expectProgress(estimated, 'ImportPlan.estimate');
        expect(
            estimated.some(
                event =>
                    event.phase === 'estimate' &&
                    event.message?.includes('layer Foreground') &&
                    event.message.includes('sb/dot.png')
            )
        ).toBe(true);
        expect(
            estimated.some(
                event =>
                    event.phase === 'compositions' && event.message?.includes('composition (Main)')
            )
        ).toBe(true);

        const walked: ProgressEvent[] = [];
        await client.parsing.parseOsb({ text: OSB, onProgress: collect(walked) });
        expectProgress(walked, 'Parsing.parseOsb');
    });

    it('reports progress for archive pack/unpack and installs asset copies', async () => {
        const packed: ProgressEvent[] = [];
        const archive = await client.project.pack({
            entries: [
                { path: 'one.txt', bytes: new TextEncoder().encode('one') },
                { path: 'two.txt', bytes: new TextEncoder().encode('two') },
            ],
            onProgress: collect(packed),
        });
        const archiveBytes = archive.bytes ?? new Uint8Array();
        expect(archiveBytes.length).toBeGreaterThan(0);
        expectProgress(packed, 'Project.pack');

        const unpacked: ProgressEvent[] = [];
        const listing = await client.project.unpack({
            bytes: archiveBytes,
            onProgress: collect(unpacked),
        });
        expect(listing.entries.map(entry => entry.path)).toEqual(['one.txt', 'two.txt']);
        expectProgress(unpacked, 'Project.unpack');
    });

    it('reports progress for After Effects document reads and writes', async () => {
        const build: ProgressEvent[] = [];
        const document = await client.afterEffects.parseLive({
            snapshot: {
                compositions: [{ id: 1, name: 'Comp' }],
                layers: [],
                keyframes: [],
            },
            onProgress: collect(build),
        });
        expectProgress(build, 'AfterEffects.parseLive');

        const write: ProgressEvent[] = [];
        const result = await client.afterEffects.writeAep({
            document: {
                chunks: [{ id: 'LIST', data: new TextEncoder().encode('x') }],
            },
            onProgress: collect(write),
        });
        expect((result.bytes ?? []).length).toBeGreaterThan(0);
        expectProgress(write, 'AfterEffects.writeAep');
    });

    it('reports progress for runtime storyboard imports', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-progress-runtime-'));
        const file = join(root, 'storyboard.osb');
        writeFileSync(file, OSB, 'utf8');
        const generator = new Generator();
        const events: ProgressEvent[] = [];
        try {
            const count = await generator.importOsb({ path: file, onProgress: collect(events) });
            expect(count).toBe(1);
            expectProgress(events, 'Generator.importOsb');
        } finally {
            generator.dispose();
            rmSync(root, { recursive: true, force: true });
        }
    });
});
