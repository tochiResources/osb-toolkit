package moe.tochi.osbtk;

/**
 * A generated client's reference to an {@link ApiClient}. Only the lease that
 * created a runtime session owns and releases it; child clients share the
 * parent's lease without taking ownership.
 */
public final class ClientLease implements AutoCloseable {
    private final ApiClient apiClient;
    private final ClientSession session;
    private final boolean owned;

    ClientLease(ApiClient apiClient, ClientSession session, boolean owned) {
        this.apiClient = apiClient;
        this.session = session;
        this.owned = owned;
    }

    /** The generated API client wired to this lease's bridge. */
    public ApiClient apiClient() {
        return apiClient;
    }

    /** Whether the underlying session has been closed. */
    public boolean isClosed() {
        return session != null && session.isClosed();
    }

    @Override
    public void close() {
        if (owned && session != null) {
            session.close();
        }
    }
}
