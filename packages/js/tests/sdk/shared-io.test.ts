import { existsSync, mkdirSync, mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { BrowserIO, installBrowserIOHost } from '@tochii/osb-sdk-wasm/browser';
import { installNodeIOHost } from '@tochii/osb-sdk-wasm/node';

import { resolveFilesystem, resolveIO } from '../../src/generated/bridge';
import {
    Generator,
    Image,
    ImageGen,
    Media,
    IO,
    ShapeKind,
    createClient,
    createStoryboard,
} from '../../src/index';

const client = createClient();

const OSU =
    'osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n' +
    '[Metadata]\nTitle:Shared IO\nArtist:Artist\nCreator:Creator\nVersion:Normal\n' +
    '[TimingPoints]\n0,500,4,2,1,100,1,0\n' +
    '[HitObjects]\n256,192,1000,1,0\n';

function rectShape() {
    return {
        kind: ShapeKind.Rect,
        center: { x: 8, y: 8 },
        size: { x: 12, y: 12 },
        fill: { r: 255, g: 32, b: 64, a: 255 },
    };
}

describe('shared global host IO', () => {
    it('routes stateless and runtime file operations through the Node host', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-shared-io-node-')).replaceAll('\\', '/');
        const p = (...parts: string[]) => parts.join('/');
        const osuPath = p(root, 'beatmap.osu');
        const firstImage = p(root, 'first.png');
        const secondImage = p(root, 'second.png');
        const processedImage = p(root, 'processed.png');
        const atlasPath = p(root, 'atlas.png');
        const oszPath = p(root, 'pack.osz');
        const extracted = p(root, 'extracted');
        const framesDir = p(root, 'frames');
        const mapsetDir = p(root, 'mapset');
        const projectDir = p(root, 'project');
        mkdirSync(mapsetDir);
        mkdirSync(projectDir);
        writeFileSync(osuPath, OSU);
        writeFileSync(p(mapsetDir, 'a.osu'), OSU);
        writeFileSync(p(mapsetDir, 'notes.txt'), 'mapset text');
        writeFileSync(p(projectDir, 'notes.txt'), 'project text');

        try {
            const beatmap = await IO.importOsu(osuPath);
            expect(beatmap.audioFilename).toBe('song.mp3');
            expect(beatmap.version).toBe('Normal');

            const first = await ImageGen.renderShapes(16, 16, [rectShape()], firstImage);
            expect(first.width).toBe(16);
            expect(existsSync(firstImage)).toBe(true);
            await ImageGen.renderShapes(16, 16, [rectShape()], secondImage);

            const info = await Image.info(firstImage);
            expect(info.width).toBe(16);
            expect(info.height).toBe(16);
            const processed = await Image.process({
                options: { invert: true },
                output: processedImage,
                path: firstImage,
            });
            expect(processed.width).toBe(16);
            expect(existsSync(processedImage)).toBe(true);

            const atlas = await ImageGen.packAtlas({
                maxWidth: 64,
                output: atlasPath,
                padding: 2,
                paths: [firstImage, secondImage],
            });
            expect(atlas.frames).toHaveLength(2);
            expect(existsSync(atlasPath)).toBe(true);
            expect((await Image.info(atlasPath)).width).toBe(atlas.width);

            const exported = await IO.exportOsz({ files: [osuPath], output: oszPath });
            expect(exported.files).toEqual(['beatmap.osu']);
            expect(existsSync(oszPath)).toBe(true);
            const imported = await IO.importOsz({ outputDir: extracted, path: oszPath });
            expect(imported.files).toEqual(['beatmap.osu']);
            expect(imported.osuText).toContain('[Metadata]');
            expect(existsSync(p(extracted, 'beatmap.osu'))).toBe(true);

            expect(() =>
                Media.extractFrames({
                    input: p(root, 'missing.mp4'),
                    outputDir: framesDir,
                    count: 1,
                })
            ).toThrow();
            expect(existsSync(framesDir)).toBe(true);

            writeFileSync(p(mapsetDir, 'dot.png'), readFileSync(firstImage));
            const generator = new Generator({ mapsetPath: mapsetDir, projectPath: projectDir });
            try {
                await generator.configureContext({
                    mapsetPath: mapsetDir,
                    projectPath: projectDir,
                });
                expect(await generator.readMapsetFile('notes.txt')).toBe('mapset text');
                expect(await generator.readProjectFile('notes.txt')).toBe('project text');
                const bitmap = await generator.getMapsetBitmap('dot.png');
                expect(bitmap.found).toBe(true);
                expect(bitmap.width).toBe(16);
                expect(bitmap.height).toBe(16);
                const mapset = await generator.loadMapset(mapsetDir);
                expect(mapset.count).toBe(1);
                const loaded = await generator.loadBeatmapFile(osuPath);
                expect(loaded.hitObjects).toBe(1);
            } finally {
                generator.dispose();
            }
        } finally {
            rmSync(root, { recursive: true, force: true });
        }
    });

    it('honours the memory filesystem option and reports written flags', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-shared-io-memory-'));
        const path = join(root, 'memory.txt').replaceAll('\\', '/');
        try {
            await createStoryboard({ filesystem: 'memory' }, async () => {
                const written = await client.io.writeString({ path, content: 'memory' });
                expect(written.written).toBe(false);
                expect(written.content).toBe('memory');
                expect(await client.io.exists({ path })).toBe(true);
                expect(await client.io.readString({ path })).toBe('memory');
                expect(existsSync(path)).toBe(false);
            });
            resolveFilesystem('native');
            expect(resolveIO().environmentSync()).toBe('node');
            const nativeWritten = await client.io.writeString({ path, content: 'native' });
            expect(nativeWritten.written).toBe(true);
            expect(existsSync(path)).toBe(true);
        } finally {
            rmSync(root, { recursive: true, force: true });
            resolveFilesystem('native');
        }
    });

    it('routes stateless and runtime file operations through the Browser host', async () => {
        expect(await client.io.environment()).toBe('node');
        installBrowserIOHost();
        const io = new BrowserIO();
        try {
            expect(io.environmentSync()).toBe('browser');
            io.writeTextSync('/virtual/beatmap.osu', OSU);
            expect((await IO.importOsu('/virtual/beatmap.osu')).audioFilename).toBe('song.mp3');

            await ImageGen.renderShapes(16, 16, [rectShape()], '/virtual/first.png');
            await ImageGen.renderShapes(16, 16, [rectShape()], '/virtual/second.png');
            expect((await Image.info('/virtual/first.png')).width).toBe(16);
            expect(
                (
                    await Image.process({
                        options: { grayscale: true },
                        output: '/virtual/processed.png',
                        path: '/virtual/first.png',
                    })
                ).width
            ).toBe(16);
            expect(io.existsSync('/virtual/processed.png')).toBe(true);
            const atlas = await ImageGen.packAtlas({
                maxWidth: 64,
                output: '/virtual/atlas.png',
                paths: ['/virtual/first.png', '/virtual/second.png'],
            });
            expect(atlas.frames).toHaveLength(2);
            expect(io.existsSync('/virtual/atlas.png')).toBe(true);

            const exported = await IO.exportOsz({
                files: ['/virtual/beatmap.osu'],
                output: '/virtual/map.osz',
            });
            expect(exported.files).toEqual(['beatmap.osu']);
            expect(io.existsSync('/virtual/map.osz')).toBe(true);
            const imported = await IO.importOsz({
                outputDir: '/virtual/extracted',
                path: '/virtual/map.osz',
            });
            expect(imported.files).toEqual(['beatmap.osu']);
            expect(io.readTextSync('/virtual/extracted/beatmap.osu')).toContain('[Metadata]');

            expect(() =>
                Media.extractFrames({
                    input: '/virtual/missing.mp4',
                    outputDir: '/virtual/frames',
                    count: 1,
                })
            ).toThrow();
            expect(io.isDirSync('/virtual/frames')).toBe(true);

            io.writeTextSync('/virtual/mapset/notes.txt', 'mapset text');
            io.writeTextSync('/virtual/mapset/a.osu', OSU);
            io.writeSync('/virtual/mapset/dot.png', io.readSync('/virtual/first.png'));
            const generator = new Generator({
                mapsetPath: '/virtual/mapset',
                projectPath: '/virtual/mapset',
            });
            try {
                await generator.configureContext({
                    mapsetPath: '/virtual/mapset',
                    projectPath: '/virtual/mapset',
                });
                expect(await generator.readMapsetFile('notes.txt')).toBe('mapset text');
                expect(await generator.readProjectFile('notes.txt')).toBe('mapset text');
                const bitmap = await generator.getMapsetBitmap('dot.png');
                expect(bitmap.found).toBe(true);
                expect(bitmap.width).toBe(16);
                expect((await generator.loadMapset('/virtual/mapset')).count).toBe(1);
                expect((await generator.loadBeatmapFile('/virtual/mapset/a.osu')).hitObjects).toBe(
                    1
                );
            } finally {
                generator.dispose();
            }
        } finally {
            installNodeIOHost();
        }
    });
});
