package moe.tochi.osbtk;

/**
 * Tracks how deeply model reads nest on the current thread. A model's
 * {@code validateJsonElement} checks its whole subtree, so only the outermost
 * read validates; the reads nested in it would only repeat that work.
 */
public final class ReadValidation {
    private static final ThreadLocal<int[]> DEPTH = ThreadLocal.withInitial(() -> new int[1]);

    private ReadValidation() {}

    /** Enters a model read; returns whether it is the outermost one, which validates. */
    public static boolean enter() {
        return DEPTH.get()[0]++ == 0;
    }

    /** Leaves the model read {@link #enter()} entered. */
    public static void exit() {
        DEPTH.get()[0]--;
    }
}
