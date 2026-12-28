import { setGlobalIOHost, StatelessIO } from '../io/index.js';
import { Stateless } from '../runtime/stateless/index.js';
import type { IO, IOFileHost } from '../types/browser.js';

function normalizePath(path: string): string {
    const parts: string[] = [];
    for (const part of path.replace(/\\/g, '/').split('/')) {
        if (!part || part === '.') continue;
        if (part === '..') {
            parts.pop();
        } else {
            parts.push(part);
        }
    }
    return `/${parts.join('/')}`;
}

function parentOf(path: string): string {
    const normalized = normalizePath(path);
    if (normalized === '/') return '/';
    const index = normalized.lastIndexOf('/');
    return index <= 0 ? '/' : normalized.slice(0, index);
}

function baseName(path: string): string {
    const normalized = normalizePath(path);
    const index = normalized.lastIndexOf('/');
    return index < 0 ? normalized : normalized.slice(index + 1);
}

/** Creates an in-memory browser filesystem host for the WASM IO bridge. */
export function createBrowserHost(): IOFileHost {
    const files = new Map<string, Uint8Array>();
    const dirs = new Set<string>(['/']);
    /** Modification times in milliseconds since the Unix epoch, by path. */
    const modified = new Map<string, number>([['/', Date.now()]]);

    const ensureDir = (path: string): void => {
        const normalized = normalizePath(path);
        if (normalized === '/') {
            dirs.add('/');
            return;
        }
        let current = '';
        for (const part of normalized.split('/').filter(Boolean)) {
            current += `/${part}`;
            if (!dirs.has(current)) {
                dirs.add(current);
                modified.set(current, Date.now());
            }
        }
    };

    const requireFile = (path: string): Uint8Array => {
        const normalized = normalizePath(path);
        const value = files.get(normalized);
        if (!value) {
            throw new Error(`ENOENT: no such file: ${path}`);
        }
        return value;
    };

    const requireDir = (path: string): string => {
        const normalized = normalizePath(path);
        if (!dirs.has(normalized)) {
            throw new Error(`ENOENT: no such directory: ${path}`);
        }
        return normalized;
    };

    const removeEntry = (path: string): void => {
        const normalized = normalizePath(path);
        if (files.delete(normalized)) return;
        if (!dirs.has(normalized)) return;
        const prefix = normalized === '/' ? '/' : `${normalized}/`;
        for (const file of Array.from(files.keys())) {
            if (file === normalized || file.startsWith(prefix)) files.delete(file);
        }
        for (const dir of Array.from(dirs)) {
            if (dir === normalized || dir.startsWith(prefix)) dirs.delete(dir);
        }
        for (const entry of Array.from(modified.keys())) {
            if (entry === normalized || entry.startsWith(prefix)) modified.delete(entry);
        }
    };

    return {
        read: path => requireFile(path),
        write: (path, bytes) => {
            const normalized = normalizePath(path);
            if (dirs.has(normalized)) {
                throw new Error(`EISDIR: cannot write a directory: ${path}`);
            }
            ensureDir(parentOf(normalized));
            files.set(normalized, Uint8Array.from(bytes));
            modified.set(normalized, Date.now());
        },
        exists: path => {
            const normalized = normalizePath(path);
            return files.has(normalized) || dirs.has(normalized);
        },
        isFile: path => files.has(normalizePath(path)),
        isDir: path => dirs.has(normalizePath(path)),
        fileSize: path => requireFile(path).length,
        list: path => {
            const normalized = requireDir(path);
            const prefix = normalized === '/' ? '/' : `${normalized}/`;
            const entries = new Set<string>();
            for (const entry of [...files.keys(), ...dirs]) {
                if (entry === normalized || !entry.startsWith(prefix)) continue;
                const remainder = entry.slice(prefix.length);
                if (!remainder) continue;
                entries.add(remainder.split('/')[0]!);
            }
            return [...entries].sort();
        },
        createDirAll: path => {
            ensureDir(path);
        },
        removeFile: path => {
            const normalized = normalizePath(path);
            if (!files.delete(normalized)) {
                throw new Error(`ENOENT: no such file: ${path}`);
            }
            modified.delete(normalized);
        },
        removeDirAll: path => {
            const normalized = normalizePath(path);
            if (normalized === '/') {
                files.clear();
                dirs.clear();
                modified.clear();
                dirs.add('/');
                modified.set('/', Date.now());
                return;
            }
            if (!dirs.has(normalized)) {
                throw new Error(`ENOENT: no such directory: ${path}`);
            }
            removeEntry(normalized);
        },
        copy: (from, to) => {
            const source = requireFile(from);
            const normalized = normalizePath(to);
            ensureDir(parentOf(normalized));
            files.set(normalized, Uint8Array.from(source));
            modified.set(normalized, Date.now());
        },
        rename: (from, to) => {
            const source = normalizePath(from);
            const target = normalizePath(to);
            if (files.has(source)) {
                ensureDir(parentOf(target));
                files.set(target, files.get(source)!);
                files.delete(source);
                modified.set(target, modified.get(source) ?? Date.now());
                modified.delete(source);
                return;
            }
            if (dirs.has(source)) {
                const prefix = `${source}/`;
                const moved: Array<[string, Uint8Array]> = [];
                for (const [file, value] of files) {
                    if (file === source || file.startsWith(prefix)) {
                        moved.push([`${target}${file.slice(source.length)}`, value]);
                    }
                }
                const movedDirs = [...dirs]
                    .filter(dir => dir === source || dir.startsWith(prefix))
                    .map(dir => `${target}${dir.slice(source.length)}`);
                removeEntry(source);
                for (const dir of movedDirs) ensureDir(dir);
                for (const [file, value] of moved) {
                    files.set(file, value);
                    modified.set(file, Date.now());
                }
                return;
            }
            throw new Error(`ENOENT: no such path: ${from}`);
        },
        stat: path => {
            const normalized = normalizePath(path);
            const file = files.get(normalized);
            if (file) {
                return {
                    isFile: true,
                    isDir: false,
                    size: file.length,
                    mtimeMs: modified.get(normalized),
                };
            }
            if (dirs.has(normalized)) {
                return { isFile: false, isDir: true, size: 0, mtimeMs: modified.get(normalized) };
            }
            throw new Error(`ENOENT: no such path: ${path}`);
        },
        setModified: (path, modifiedMs) => {
            const normalized = normalizePath(path);
            if (!files.has(normalized) && !dirs.has(normalized)) {
                throw new Error(`ENOENT: no such path: ${path}`);
            }
            modified.set(normalized, modifiedMs);
        },
        tempDir: () => '/tmp',
    };
}

/**
 * Installs the browser in-memory filesystem host into
 * `globalThis.__osbtk_io` and tells the WASM bridge to use it.
 */
export function installBrowserIOHost(): string {
    setGlobalIOHost(createBrowserHost(), 'browser');
    return (Stateless.IO.installGlobalHost() as { value: string }).value;
}

/** The stateless IO implementation backed by the browser in-memory host. */
export class BrowserIO extends StatelessIO {
    constructor() {
        super();
    }

    protected installHost(): void {
        installBrowserIOHost();
    }
}

/** Builds a browser-backed stateless IO implementation. */
export function createBrowserIO(): IO {
    return new BrowserIO();
}

/** The base name of a path as used for browser file results. */
export function browserBasename(path: string): string {
    return baseName(path);
}
