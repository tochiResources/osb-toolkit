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

let active: ProgressCallback | undefined;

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

/** The callback installed by the generated client wrapper for the active call. */
export function currentProgressCallback(): ProgressCallback | undefined {
  return active;
}

/**
 * Runs `action` with `callback` installed as the current progress callback.
 * The generated osbClient methods wrap their API call in this helper so
 * `{ onProgress }` works uniformly for every export/import operation.
 */
export function withProgress<T>(callback: ProgressCallback | null | undefined, action: () => T): T {
  if (typeof callback !== 'function') return action();
  const previous = active;
  active = callback;
  try {
    return action();
  } finally {
    active = previous;
  }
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
