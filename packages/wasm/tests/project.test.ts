import { existsSync, mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { NodeIO } from '../src/node/index.js';
import { Stateless } from '../src/runtime/index.js';

const MANIFEST = 'project_name: Wasm Project\nslug: wasm-project\ndb_file: osbp.db\n';

describe('@tochii/osb-sdk-wasm project folders', () => {
    it('packs, opens and unpacks a project folder in the memory filesystem', () => {
        const root = '/osbtk-wasm-project';
        const target = '/osbtk-wasm-unpacked';
        try {
            Stateless.IO.writeString({ path: `${root}/osbp.yaml`, content: MANIFEST });
            Stateless.IO.writeString({ path: `${root}/assets/sub/a.png`, content: 'a' });
            Stateless.IO.writeString({ path: `${root}/assets/b.wav`, content: 'b' });
            Stateless.IO.writeString({ path: `${root}/osbp.db`, content: 'db' });

            const info = Stateless.Project.open({ root }) as {
                manifest: { project_name: string };
                assets: string[];
                hasDatabase: boolean;
            };
            expect(info.manifest.project_name).toBe('Wasm Project');
            expect(info.assets).toEqual(['assets/b.wav', 'assets/sub/a.png']);
            expect(info.hasDatabase).toBe(true);

            const archive = Stateless.Project.packFolder({
                root,
                extraEntries: [{ path: 'project.aep', bytes: [1, 2, 3] }],
            }) as { bytes: Uint8Array };
            const listing = Stateless.Project.list({ bytes: archive.bytes }) as {
                entries: { path: string }[];
            };
            expect(listing.entries.map(entry => entry.path)).toEqual([
                'osbp.yaml',
                'osbp.db',
                'assets/b.wav',
                'assets/sub/a.png',
                'project.aep',
            ]);

            const manifest = Stateless.Project.unpackFolder({
                bytes: archive.bytes,
                target,
            }) as { project_name: string };
            expect(manifest.project_name).toBe('Wasm Project');
            expect(
                (
                    Stateless.IO.readString({ path: `${target}/assets/sub/a.png` }) as {
                        value: string;
                    }
                ).value
            ).toBe('a');
            expect(
                (Stateless.IO.readString({ path: `${target}/osbp.db` }) as { value: string }).value
            ).toBe('db');
            expect(Stateless.IO.exists({ path: `${target}/project.aep` })).toMatchObject({
                value: true,
            });
            expect(existsSync(join(tmpdir(), 'osbtk-wasm-unpacked'))).toBe(false);
        } finally {
            for (const path of [root, target]) {
                if ((Stateless.IO.exists({ path }) as { value: boolean }).value) {
                    Stateless.IO.removeDirAll({ path });
                }
            }
        }
    });

    it('packs, opens and unpacks a project folder through the Node host', () => {
        const base = mkdtempSync(join(tmpdir(), 'osbtk-wasm-project-node-'));
        const root = join(base, 'project');
        const target = join(base, 'unpacked');
        const archivePath = join(base, 'project.osbp');
        try {
            writeFileSync(join(base, 'marker'), '');
            new NodeIO();
            Stateless.IO.createDirAll({ path: join(root, 'assets', 'sub') });
            Stateless.IO.writeString({ path: join(root, 'osbp.yaml'), content: MANIFEST });
            Stateless.IO.writeString({ path: join(root, 'assets', 'sub', 'a.png'), content: 'a' });
            Stateless.IO.writeString({ path: join(root, 'osbp.db'), content: 'db' });

            const info = Stateless.Project.open({ root }) as {
                manifest: { project_name: string };
                assets: string[];
                hasDatabase: boolean;
            };
            expect(info.manifest.project_name).toBe('Wasm Project');
            expect(info.assets).toEqual(['assets/sub/a.png']);
            expect(info.hasDatabase).toBe(true);

            const written = Stateless.Project.packFolder({
                root,
                output: archivePath,
            }) as { bytes: Uint8Array; path?: string };
            expect(written.bytes).toEqual(new Uint8Array());
            expect(written.bytes).toHaveLength(0);
            expect(written.path).toBe(archivePath);
            expect(existsSync(archivePath)).toBe(true);

            const manifest = Stateless.Project.unpackFolder({
                path: archivePath,
                target,
            }) as { project_name: string };
            expect(manifest.project_name).toBe('Wasm Project');
            expect(readFileSync(join(target, 'assets', 'sub', 'a.png'), 'utf8')).toBe('a');
            expect(readFileSync(join(target, 'osbp.db'), 'utf8')).toBe('db');
        } finally {
            rmSync(base, { recursive: true, force: true });
        }
    });
});
