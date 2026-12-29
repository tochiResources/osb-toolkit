import type { Configuration } from '../../../runtime';
import { EngineAPI } from '../../../api/core/EngineAPI';
import type { MemoryLimits } from '../../../models/core/MemoryLimits';
import type { MemoryRelease } from '../../../models/core/MemoryRelease';
import type { MemoryUsage } from '../../../models/core/MemoryUsage';
import type { EngineConfigureMemoryOptions } from '../../options';
import { isEngineConfigureMemoryOptions } from '../../options';

/**
 * The stateless osbClient `Engine` base client.
 */
export abstract class Engine {
    /** The stateless native bridge configuration resolved by the `Engine` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Engine` must be bound to a stateless native bridge.');
    }

    /** The generated `Engine` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Engine` must be bound to a stateless native bridge.');
    }

    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @returns The effective limits
     */
    static configureMemory(): MemoryLimits;
    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @param cacheBytes The most bytes the in-memory caches keep (`0` disables them).
     *
     * @returns The effective limits
     */
    static configureMemory(cacheBytes: number | null): MemoryLimits;
    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @param cacheBytes The most bytes the in-memory caches keep (`0` disables them).
     * @param options The remaining options (`recycleBytes`, `recycleIdleMs`).
     *
     * @returns The effective limits
     */
    static configureMemory(cacheBytes: number | null, options?: Omit<EngineConfigureMemoryOptions, 'cacheBytes'>): MemoryLimits;
    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @param options `Engine.configureMemory`: the limits to change; absent fields keep their value.
     *
     * @returns The effective limits
     */
    static configureMemory(options: EngineConfigureMemoryOptions): MemoryLimits;
    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @param options `Engine.configureMemory`: the limits to change; absent fields keep their value.
     *
     * @returns The effective limits
     */
    static configureMemory(...args: unknown[]): MemoryLimits {
        const options: EngineConfigureMemoryOptions =
            args.length === 1 && isEngineConfigureMemoryOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as EngineConfigureMemoryOptions)
            : args.length === 1
            ? ({ cacheBytes: args[0] } as EngineConfigureMemoryOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cacheBytes: args[0] } as EngineConfigureMemoryOptions)
            : (() => {
                  throw new TypeError(`configureMemory: unsupported arguments`);
              })();
        return new EngineAPI(this.configuration).configureMemory(options);
    }

    /**
     * Report what the toolkit holds in memory: cached bytes and entries, the reserved WASM linear memory (WASM only), open stateful handles and the current memory limits.
     *
     * @returns The memory usage
     */
    static memoryUsage(): MemoryUsage {
        return new EngineAPI(this.configuration).memoryUsage();
    }

    /**
     * Drop the toolkit's in-memory caches now (disk caches are kept).
     *
     * @returns The released bytes
     */
    static releaseMemory(): MemoryRelease {
        return new EngineAPI(this.configuration).releaseMemory();
    }

    /**
     * Return the native osbTK engine version string.
     *
     * @returns The runtime version
     */
    static version(): string {
        return new EngineAPI(this.configuration).version().version;
    }
}
