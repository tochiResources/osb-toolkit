/**
 * One progress notification emitted by a bridge operation.
 *
 * `onProgress` callbacks are optional on every export/import request. A
 * callback receives events with `current`/`total` (and normalized `fraction`
 * and `percent`) for each phase, then a final event with `done: true`.
 */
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

/** Parses the JSON event emitted by the native/WASM progress sink. */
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

/** Forwards one parsed event to a callback, collecting callback failures. */
export function deliverProgress(
    callback: ProgressCallback,
    event: ProgressEvent,
    errors?: unknown[]
): void {
    try {
        callback(event);
    } catch (error) {
        errors?.push(error);
    }
}
