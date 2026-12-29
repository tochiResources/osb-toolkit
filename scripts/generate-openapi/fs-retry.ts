import { execSync } from 'node:child_process';
/**
 * Retries file writes, renames and removals that Windows briefly refuses while
 * another process (an editor, indexer or antivirus) holds the file, so one held
 * handle does not abort a full regeneration. Imported first by `index.ts`.
 */
import fs from 'node:fs';
import { syncBuiltinESMExports } from 'node:module';

const transient = new Set(['EBUSY', 'EPERM', 'EACCES', 'UNKNOWN', 'ENOTEMPTY']);
const pause = new Int32Array(new SharedArrayBuffer(4));

function retrying<T extends (...args: never[]) => unknown>(name: string, operation: T): T {
    return ((...args: Parameters<T>) => {
        for (let attempt = 1; ; attempt++) {
            try {
                return operation(...args);
            } catch (error) {
                const code = (error as NodeJS.ErrnoException).code ?? '';
                if (!transient.has(code) || attempt >= 20) throw error;
                Atomics.wait(pause, 0, 0, 50 * attempt);
                if (attempt === 1) console.warn(`openapi: ${name} hit ${code}, retrying`);
            }
        }
    }) as T;
}

for (const name of ['writeFileSync', 'renameSync', 'rmSync', 'copyFileSync', 'cpSync'] as const) {
    const original = fs[name].bind(fs) as (...args: never[]) => unknown;
    (fs as unknown as Record<string, unknown>)[name] = retrying(name, original);
}
syncBuiltinESMExports();

/**
 * Run an in-place formatter (`gofmt -w`, `cargo fmt`), retrying when it fails: on
 * Windows an editor or language server mapping a file makes the rewrite fail with
 * os error 1224 until it lets go.
 */
export function execFormatterWithRetry(command: string, cwd: string, attempts = 5): void {
    for (let attempt = 1; ; attempt++) {
        try {
            execSync(command, { cwd, stdio: 'inherit', shell: true });
            return;
        } catch (error) {
            if (attempt >= attempts) throw error;
            console.warn(`openapi: \`${command}\` failed (attempt ${attempt}), retrying`);
            Atomics.wait(pause, 0, 0, 2000 * attempt);
        }
    }
}
