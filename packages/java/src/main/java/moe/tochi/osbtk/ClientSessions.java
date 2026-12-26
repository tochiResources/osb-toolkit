package moe.tochi.osbtk;

import java.lang.foreign.MemorySegment;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

import moe.tochi.osbtk.bridge.BridgeInterceptor;
import moe.tochi.osbtk.bridge.NativeBridge;
import okhttp3.OkHttpClient;

/** Creates and resolves native bridge sessions for generated osbClient clients. */
public final class ClientSessions {
    private static final Map<ApiClient, ClientSession> RUNTIME_SESSIONS =
            Collections.synchronizedMap(new WeakHashMap<>());
    private static ApiClient statelessConfiguration;

    private ClientSessions() {}

    /** Returns the shared stateless native bridge configuration. */
    public static synchronized ApiClient statelessConfiguration() {
        if (statelessConfiguration == null) {
            statelessConfiguration = createApiClient(NativeBridge::exec, NativeBridge::execBinary);
        }
        return statelessConfiguration;
    }

    /** Returns a stateless bridge lease, creating a native client when needed. */
    public static ClientLease stateless(ApiClient apiClient) {
        if (apiClient != null) {
            return new ClientLease(apiClient, null, false);
        }
        return new ClientLease(createApiClient(NativeBridge::exec, NativeBridge::execBinary), null, false);
    }

    /**
     * Returns a live runtime bridge lease. A supplied client that already
     * belongs to a runtime session is shared without ownership; any other
     * supplied client is used as-is.
     */
    public static ClientLease runtime(ApiClient apiClient, double width, double height) {
        return runtime(apiClient, width, height, null);
    }

    /**
     * Returns a live runtime bridge lease after selecting the filesystem context.
     */
    public static ClientLease runtime(
            ApiClient apiClient,
            double width,
            double height,
            moe.tochi.osbtk.model.FilesystemContext filesystem) {
        BridgeInterceptor.setFilesystemContext(filesystem == null ? "native" : filesystem.getValue());
        if (apiClient != null) {
            ClientSession existing;
            synchronized (RUNTIME_SESSIONS) {
                existing = RUNTIME_SESSIONS.get(apiClient);
            }
            if (existing != null) {
                return new ClientLease(apiClient, existing, false);
            }
            return new ClientLease(apiClient, null, false);
        }
        MemorySegment handle = NativeBridge.runtimeNew(width, height);
        final ApiClient[] holder = new ApiClient[1];
        Runnable remove = () -> {
            if (holder[0] != null) {
                RUNTIME_SESSIONS.remove(holder[0]);
            }
        };
        ApiClient created =
                createApiClient(
                        request -> NativeBridge.runtimeExec(handle, request),
                        request -> NativeBridge.runtimeExecBinary(handle, request));
        holder[0] = created;
        ClientSession session = new ClientSession(created, handle, remove);
        RUNTIME_SESSIONS.put(created, session);
        return new ClientLease(created, session, true);
    }

    private static ApiClient createApiClient(
            BridgeInterceptor.Bridge bridge, BridgeInterceptor.BinaryBridge binaryBridge) {
        OkHttpClient httpClient =
                new OkHttpClient.Builder().addInterceptor(new BridgeInterceptor(bridge, binaryBridge)).build();
        ApiClient apiClient = new ApiClient(httpClient);
        apiClient.setBasePath("http://osbtk.invalid");
        return apiClient;
    }
}
