/** Progress notification shape shared by the WASM media/runtime helpers. */
export interface ProgressEvent {
    operation: string;
    phase: string;
    current: number;
    total?: number;
    fraction?: number;
    percent?: number;
    message?: string;
    done: boolean;
}

/** Receives progress events from an export/import operation. */
export type ProgressCallback = (event: ProgressEvent) => void;

/** Parses the JSON progress event emitted by the Rust/WASM bridge. */
export function parseProgressEvent(json: string): ProgressEvent {
    const value = JSON.parse(json) as Partial<ProgressEvent>;
    return {
        operation: typeof value.operation === 'string' ? value.operation : '',
        phase: typeof value.phase === 'string' ? value.phase : 'progress',
        current: typeof value.current === 'number' ? value.current : 0,
        ...(typeof value.total === 'number' ? { total: value.total } : {}),
        ...(typeof value.fraction === 'number' ? { fraction: value.fraction } : {}),
        ...(typeof value.percent === 'number' ? { percent: value.percent } : {}),
        ...(typeof value.message === 'string' ? { message: value.message } : {}),
        done: value.done === true,
    };
}

/** Emits a host-side progress event (used by the Node/browser media fallback). */
export function reportProgress(
    callback: ProgressCallback | undefined,
    operation: string,
    phase: string,
    current: number,
    total?: number,
    message?: string,
    done = false
): void {
    if (typeof callback !== 'function') return;
    const fraction =
        total !== undefined && Number.isFinite(total) && total > 0
            ? Math.min(1, Math.max(0, current / total))
            : undefined;
    callback({
        operation,
        phase,
        current,
        ...(total !== undefined ? { total } : {}),
        ...(fraction !== undefined ? { fraction, percent: fraction * 100 } : {}),
        ...(message !== undefined ? { message } : {}),
        done,
    });
}

/** Emits a host-side progress event with the standard bridge event shape. */
export function reportHostProgress(
    callback: ProgressCallback | undefined,
    operation: string,
    stage: string,
    current: number,
    total?: number,
    message?: string,
    done = false
): void {
    reportProgress(callback, operation, stage, current, total, message, done);
}
