/** Any JSON-serializable request or result value flowing over the bridge. */
export type Json = unknown;

/** An SDK object that owns native resources and can release them. */
export interface Disposable {
    /** Releases the object's native resources. Safe to call more than once. */
    dispose(): void;
}

export type { StatelessRequest } from './stateless.js';
