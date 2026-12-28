/**
 * `@tochii/osb-sdk-wasm/runtime` - the host-agnostic WASM runtime.
 *
 * It drives the same Rust engine as the other bindings and exposes the
 * generated stateless bridge API plus the live `Runtime` class. Context-specific
 * filesystem hosts live in the `node` and `browser` subpaths.
 */
import type { Disposable, Json } from '../types/runtime.js';
import { createNativeRuntime } from './wasm.js';
export type { WasmRecycleEvent } from './wasm.js';

export { nodeRequire } from './require.js';
export {
    initializeWasm,
    invoke,
    onWasmRecycle,
    recycleWasm,
    resetWasm,
    wasmMemoryBytes,
    invokeBlob,
    RawClient,
    RawGenerator,
    RawSession,
    TypedSession,
} from './wasm.js';
export {
    decodeWireFrames,
    decodeWireValue,
    encodeWireFrame,
    encodeWireValue,
    FRAME_END,
    FRAME_ERROR,
    FRAME_PROGRESS,
    FRAME_RESULT,
    wireOpId,
    type RawFrame,
} from './wire.js';
export * from './stateless/index.js';
export { parseProgressEvent, reportHostProgress, reportProgress } from './progress.js';
export type { ProgressCallback, ProgressEvent } from './progress.js';

/** A live runtime (storyboard + context) - the storyboard API. */
export class Runtime implements Disposable {
    private readonly inner: ReturnType<typeof createNativeRuntime>;
    private disposed = false;

    constructor(width = 640, height = 480) {
        this.inner = createNativeRuntime(width, height);
    }

    /** Whether {@link dispose} has released the underlying native runtime. */
    get isDisposed(): boolean {
        return this.disposed;
    }

    /** Runs a JSON request against this runtime. */
    exec(request: Json, onProgress?: import('./progress.js').ProgressCallback): Json {
        return this.inner.exec(request, onProgress);
    }

    /** Releases the underlying native runtime. Safe to call more than once. */
    dispose(): void {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        this.inner.free();
    }
}
