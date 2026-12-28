#!/usr/bin/env -S tsx
import { existsSync, readdirSync, rmSync, statSync } from 'node:fs';
import { dirname, join, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

// Flushes the toolkit's build outputs so stale artifacts do not accumulate on
// disk. By default it removes every generated build directory; pass `--rust` to
// flush only the Rust `target` caches, or `--incremental` for just their
// incremental caches.
//
// `--partial` (what the build scripts run before building) keeps the Rust caches
// under a size budget instead of flushing them: once `target/` and
// `examples/rust/target` together pass `--max-mb` (default 2048, or
// `OSBTK_RUST_CACHE_MAX_MB`), it removes the incremental caches, then whole build
// directories (`target/debug`, `target/release`, a cross target such as
// `target/i686-pc-windows-msvc`, `target/wasm-mvp`, ...) from the least recently
// used, until the total fits. A build directory is removed whole, so Cargo never
// finds half of one. One used in the last `--keep-recent-min` minutes (default
// 30, or `OSBTK_RUST_CACHE_KEEP_MIN`) is never removed: it is the build a script
// just made and the next one reuses (removing it made `test:bindings` rebuild
// the release library `build:native` had just finished).

const root = resolve(dirname(fileURLToPath(import.meta.url)), '..');
const args = new Set(process.argv.slice(2));
const rustOnly = args.has('--rust');
const incrementalOnly = args.has('--incremental');
const partial = args.has('--partial');
const maxMb = Number(
    args.has('--max-mb')
        ? process.argv[process.argv.indexOf('--max-mb') + 1]
        : (process.env.OSBTK_RUST_CACHE_MAX_MB ?? 2048)
);

const keepRecentMin = Number(
    args.has('--keep-recent-min')
        ? process.argv[process.argv.indexOf('--keep-recent-min') + 1]
        : (process.env.OSBTK_RUST_CACHE_KEEP_MIN ?? 30)
);

let removed = 0;
let bytes = 0;

/** A directory's total size and the newest modification time of anything in it. */
function dirStats(path: string): { bytes: number; newest: number } {
    let bytes = 0;
    let newest = 0;
    for (const entry of readdirSync(path, { withFileTypes: true })) {
        const child = join(path, entry.name);
        try {
            if (entry.isDirectory()) {
                const stats = dirStats(child);
                bytes += stats.bytes;
                newest = Math.max(newest, stats.newest);
            } else if (entry.isFile()) {
                const stat = statSync(child);
                bytes += stat.size;
                newest = Math.max(newest, stat.mtimeMs);
            }
        } catch {
            // A file may vanish mid-walk; ignore.
        }
    }
    return { bytes, newest };
}

const dirSize = (path: string) => dirStats(path).bytes;

/** `incremental` directories at most `depth` levels below `path` (`<triple>/<profile>/incremental`). */
function incrementalDirs(path: string, depth: number): string[] {
    if (depth === 0 || !existsSync(path) || !statSync(path).isDirectory()) return [];
    return readdirSync(path, { withFileTypes: true })
        .filter(entry => entry.isDirectory())
        .flatMap(entry =>
            entry.name === 'incremental'
                ? [join(path, entry.name)]
                : incrementalDirs(join(path, entry.name), depth - 1)
        );
}

function relativeTo(path: string): string {
    return path.slice(root.length + 1);
}

/**
 * Removes a path and returns the bytes it freed. A file another process holds
 * open (an editor's rust-analyzer, a running test) cannot be removed on Windows;
 * that path is left in place with a note instead of failing the whole clean.
 */
function remove(relative: string): number {
    const path = join(root, relative);
    if (!existsSync(path)) {
        return 0;
    }
    let size = 0;
    try {
        size = statSync(path).isDirectory() ? dirSize(path) : statSync(path).size;
    } catch {
        size = 0;
    }
    try {
        rmSync(path, { recursive: true, force: true });
    } catch (error) {
        const code = (error as NodeJS.ErrnoException).code;
        if (code !== 'EPERM' && code !== 'EBUSY' && code !== 'EACCES') throw error;
        const left = existsSync(path) ? dirSize(path) : 0;
        const freed = Math.max(0, size - left);
        bytes += freed;
        console.log(
            `clean: skipped ${relative}, in use by another process (${code}); freed ${(freed / 1024 / 1024).toFixed(1)} MB of it`
        );
        return freed;
    }
    removed += 1;
    bytes += size;
    console.log(`clean: removed ${relative} (${(size / 1024 / 1024).toFixed(1)} MB)`);
    return size;
}

/** Removes `<parent>/<child>/<name>` for every grandchild name in `names`. */
function removeNestedChildren(parent: string, names: ReadonlySet<string>): void {
    const path = join(root, parent);
    if (!existsSync(path)) {
        return;
    }
    for (const entry of readdirSync(path, { withFileTypes: true })) {
        if (!entry.isDirectory()) {
            continue;
        }
        for (const name of names) {
            remove(join(parent, entry.name, name));
        }
    }
}

/** Removes every directory named `name` anywhere below `relative`. */
function removeNamedRecursive(relative: string, name: string): void {
    const path = join(root, relative);
    if (!existsSync(path)) {
        return;
    }
    for (const entry of readdirSync(path, { withFileTypes: true })) {
        if (!entry.isDirectory()) {
            continue;
        }
        const child = join(relative, entry.name);
        if (entry.name === name) {
            remove(child);
        } else {
            removeNamedRecursive(child, name);
        }
    }
}

/** Removes `<parent>/<child>/target` for every child of `parent`. */
function removeNestedTargets(parent: string): void {
    const path = join(root, parent);
    if (!existsSync(path)) {
        return;
    }
    for (const entry of readdirSync(path, { withFileTypes: true })) {
        if (entry.isDirectory()) {
            remove(join(parent, entry.name, 'target'));
        }
    }
}

const MB = 1024 * 1024;

/** The Rust caches the partial clean budgets: each one's build directories. */
const RUST_TARGETS = ['target', join('examples', 'rust', 'target')];

if (partial) {
    // Each build directory is a unit; the small bookkeeping files beside them stay.
    const units = RUST_TARGETS.filter(target => existsSync(join(root, target))).flatMap(target =>
        readdirSync(join(root, target), { withFileTypes: true })
            .filter(entry => entry.isDirectory())
            .map(entry => ({
                relative: join(target, entry.name),
                ...dirStats(join(root, target, entry.name)),
            }))
            .filter(unit => unit.bytes > 0)
    );
    let total = units.reduce((sum, unit) => sum + unit.bytes, 0);
    const budget = maxMb * MB;
    if (total <= budget) {
        console.log(`clean: Rust caches ${(total / MB).toFixed(0)} MB (<= ${maxMb} MB); kept`);
        process.exit(0);
    }
    console.log(`clean: Rust caches ${(total / MB).toFixed(0)} MB (> ${maxMb} MB); trimming`);
    // The incremental caches first: the largest, fastest-growing part, and the
    // cheapest to lose (dependencies stay built).
    for (const unit of units) {
        for (const incremental of incrementalDirs(join(root, unit.relative), 3)) {
            const freed = remove(relativeTo(incremental));
            unit.bytes -= freed;
            total -= freed;
        }
    }
    // Then whole build directories, least recently used first, never one in
    // recent use.
    const recent = Date.now() - keepRecentMin * 60_000;
    for (const unit of [...units].sort((a, b) => a.newest - b.newest)) {
        if (total <= budget) break;
        if (unit.newest >= recent) {
            console.log(`clean: kept ${unit.relative}, used in the last ${keepRecentMin} min`);
            continue;
        }
        total -= remove(unit.relative);
    }
    console.log(
        `clean: done - removed ${removed} directories (~${(bytes / MB).toFixed(1)} MB); ${(total / MB).toFixed(0)} MB kept`
    );
    process.exit(0);
}

// Rust: the root workspace target and every standalone example crate's target.
if (incrementalOnly) {
    // The per-crate incremental cache is the largest and fastest-growing
    // artifact; flushing just it reclaims most of the space without forcing a
    // full recompile of dependencies.
    for (const profile of existsSync(join(root, 'target'))
        ? readdirSync(join(root, 'target'), { withFileTypes: true })
        : []) {
        if (profile.isDirectory()) {
            remove(join('target', profile.name, 'incremental'));
        }
    }
} else {
    remove('target');
    for (const entry of existsSync(root) ? readdirSync(root, { withFileTypes: true }) : []) {
        if (entry.isDirectory() && entry.name.startsWith('dist-')) {
            removeNestedTargets(entry.name);
        }
    }
}

if (!rustOnly && !incrementalOnly) {
    // Native binding build outputs.
    remove('packages/wasm/wasm');
    removeNestedChildren('packages/csharp', new Set(['bin', 'obj']));
    removeNestedTargets('packages/csharp');
    remove('packages/java/target');
    remove('packages/cpp/test/build');

    // Example build outputs (including the standalone Rust example workspace).
    remove('examples/rust/target');
    remove('examples/cpp/build');
    remove('examples/csharp/bin');
    remove('examples/csharp/obj');
    removeNestedChildren('examples/csharp', new Set(['bin', 'obj']));
    remove('examples/java/target');
    removeNamedRecursive('examples/python', '__pycache__');

    // .NET helper and test projects outside the bindings tree.
    removeNestedChildren('tools', new Set(['bin', 'obj']));

    // JS/TS build outputs and caches.
    removeNestedChildren('packages', new Set(['dist']));
    removeNestedChildren('apps', new Set(['dist']));
    remove('dist/sdk');
    remove('dist');
    remove('artifacts');
    remove('docs/dist');
    remove('docs/.vitepress/dist');
    remove('docs/.vitepress/cache');
    remove('.turbo');
    remove('node_modules/.vite');
    remove('.yarn/install-state.gz');

    // Stray top-level compiler artifacts (for example from C++ example builds).
    for (const entry of existsSync(root) ? readdirSync(root, { withFileTypes: true }) : []) {
        if (entry.isFile() && /\.(?:obj|pdb)$/i.test(entry.name)) {
            remove(entry.name);
        }
    }

    // Python bytecode caches.
    removeNamedRecursive('packages/python', '__pycache__');
}

console.log(
    `clean: done - removed ${removed} directories (~${(bytes / 1024 / 1024).toFixed(1)} MB)`
);
