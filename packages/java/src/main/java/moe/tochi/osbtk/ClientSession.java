package moe.tochi.osbtk;

import java.lang.foreign.MemorySegment;
import java.lang.ref.Cleaner;

import moe.tochi.osbtk.bridge.NativeBridge;

/**
 * A shared native runtime handle and the generated {@link ApiClient} wired to
 * its bridge. Only the owning {@link ClientLease} releases it.
 */
final class ClientSession implements AutoCloseable {
    private static final Cleaner CLEANER = Cleaner.create();

    private final ApiClient apiClient;
    private final Cleaner.Cleanable cleanable;
    private final Runnable onClose;
    private volatile boolean closed;

    ClientSession(ApiClient apiClient, MemorySegment runtimeHandle, Runnable onClose) {
        this.apiClient = apiClient;
        this.onClose = onClose;
        this.cleanable = CLEANER.register(this, new NativeState(runtimeHandle));
    }

    ApiClient apiClient() {
        return apiClient;
    }

    boolean isClosed() {
        return closed;
    }

    @Override
    public void close() {
        if (closed) {
            return;
        }
        closed = true;
        onClose.run();
        cleanable.clean();
    }

    private static final class NativeState implements Runnable {
        private MemorySegment handle;

        NativeState(MemorySegment handle) {
            this.handle = handle;
        }

        @Override
        public void run() {
            if (handle != null) {
                NativeBridge.runtimeFree(handle);
                handle = null;
            }
        }
    }
}
