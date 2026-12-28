package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.EngineAPI;
import moe.tochi.osbtk.model.EngineConfigureMemoryRequest;
import moe.tochi.osbtk.model.MemoryLimits;
import moe.tochi.osbtk.model.MemoryRelease;
import moe.tochi.osbtk.model.MemoryUsage;
import moe.tochi.osbtk.client.EngineConfigureMemoryOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Engine` base client.
 */
public abstract class Engine {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @return The effective limits
     */
    public static moe.tochi.osbtk.model.MemoryLimits configureMemory() throws ApiException {
        return configureMemory(EngineConfigureMemoryOptions.builder().build());
    }

    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @param cacheBytes The most bytes the in-memory caches keep (`0` disables them).
     *
     * @return The effective limits
     */
    public static moe.tochi.osbtk.model.MemoryLimits configureMemory(Long cacheBytes) throws ApiException {
        return configureMemory(EngineConfigureMemoryOptions.builder().cacheBytes(cacheBytes).build());
    }

    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @param cacheBytes The most bytes the in-memory caches keep (`0` disables them).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The effective limits
     */
    public static moe.tochi.osbtk.model.MemoryLimits configureMemory(Long cacheBytes, EngineConfigureMemoryOptions.Builder options) throws ApiException {
        return configureMemory(options.cacheBytes(cacheBytes).build());
    }

    /**
     * Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
     *
     * @param options `Engine.configureMemory`: the limits to change; absent fields keep their value.
     *
     * @return The effective limits
     */
    public static moe.tochi.osbtk.model.MemoryLimits configureMemory(EngineConfigureMemoryOptions options) throws ApiException {
        return new EngineAPI(configuration()).configureMemory(new EngineConfigureMemoryRequest()
            .cacheBytes(options.cacheBytes)
            .recycleBytes(options.recycleBytes)
            .recycleIdleMs(options.recycleIdleMs));
    }

    /**
     * Report what the toolkit holds in memory: cached bytes and entries, the reserved WASM linear memory (WASM only), open stateful handles and the current memory limits.
     *
     * @return The memory usage
     */
    public static moe.tochi.osbtk.model.MemoryUsage memoryUsage() throws ApiException {
        return new EngineAPI(configuration()).memoryUsage();
    }

    /**
     * Drop the toolkit's in-memory caches now (disk caches are kept).
     *
     * @return The released bytes
     */
    public static moe.tochi.osbtk.model.MemoryRelease releaseMemory() throws ApiException {
        return new EngineAPI(configuration()).releaseMemory();
    }

    /**
     * Return the native osbTK engine version string.
     *
     * @return The runtime version
     */
    public static String version() throws ApiException {
        return new EngineAPI(configuration()).version().getVersion();
    }
}
