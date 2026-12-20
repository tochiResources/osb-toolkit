package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AdapterAPI;
import moe.tochi.osbtk.model.AdapterDescriptor;
import moe.tochi.osbtk.model.AdapterIdRequest;
import moe.tochi.osbtk.model.AdapterList;
import moe.tochi.osbtk.model.AdapterRegisterRequest;
import moe.tochi.osbtk.client.AdapterIdOptions;
import moe.tochi.osbtk.client.AdapterRegisterOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Adapter` base client.
 */
public abstract class Adapter {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Get an adapter by id.
     *
     * @param id The adapter id.
     *
     * @return The adapter
     */
    public static moe.tochi.osbtk.model.AdapterDescriptor get(String id) throws ApiException {
        return get(AdapterIdOptions.builder().id(id).build());
    }

    /**
     * Get an adapter by id.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @return The adapter
     */
    public static moe.tochi.osbtk.model.AdapterDescriptor get(AdapterIdOptions options) throws ApiException {
        return new AdapterAPI(configuration()).get(new AdapterIdRequest()
            .id(options.id));
    }

    /**
     * List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.
     *
     * @return The adapters
     */
    public static moe.tochi.osbtk.model.AdapterList list() throws ApiException {
        return new AdapterAPI(configuration()).callList();
    }

    /**
     * Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
     *
     * @param adapter The adapter to register.
     *
     * @return The registered adapter
     */
    public static moe.tochi.osbtk.model.AdapterDescriptor register(AdapterDescriptor adapter) throws ApiException {
        return register(AdapterRegisterOptions.builder().adapter(adapter).build());
    }

    /**
     * Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
     *
     * @param options `Adapter.register`.
     *
     * @return The registered adapter
     */
    public static moe.tochi.osbtk.model.AdapterDescriptor register(AdapterRegisterOptions options) throws ApiException {
        return new AdapterAPI(configuration()).register(new AdapterRegisterRequest()
            .adapter(options.adapter));
    }

    /**
     * Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
     *
     * @param id The adapter id.
     *
     * @return Whether an adapter was removed
     */
    public static boolean unregister(String id) throws ApiException {
        return unregister(AdapterIdOptions.builder().id(id).build());
    }

    /**
     * Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
     *
     * @param options `Adapter.get` / `Adapter.unregister`.
     *
     * @return Whether an adapter was removed
     */
    public static boolean unregister(AdapterIdOptions options) throws ApiException {
        return new AdapterAPI(configuration()).unregister(new AdapterIdRequest()
            .id(options.id)).getValue();
    }
}
