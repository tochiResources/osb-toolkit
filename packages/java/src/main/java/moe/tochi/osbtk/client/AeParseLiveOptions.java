package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeLiveSnapshot;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.parseLive`: the live-extraction rows of a project database.
 */
public final class AeParseLiveOptions {
    /**
     * The rows (from `Project.snapshot`, or aetoosb's live store).
     */
    public final AeLiveSnapshot snapshot;

    private AeParseLiveOptions(Builder builder) {
        this.snapshot = builder.snapshot;
    }

    /**
     * Creates options for `AeParseLiveOptions` with positional values.
     */
    public AeParseLiveOptions(AeLiveSnapshot snapshot) {
        java.util.Objects.requireNonNull(snapshot, "snapshot");
        this.snapshot = snapshot;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link AeParseLiveOptions}.
     */
    public static final class Builder {
        private AeLiveSnapshot snapshot;

        /**
         * The rows (from `Project.snapshot`, or aetoosb's live store).
         */
        public Builder snapshot(AeLiveSnapshot value) {
            this.snapshot = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AeParseLiveOptions build() {
            java.util.Objects.requireNonNull(snapshot, "snapshot");
            return new AeParseLiveOptions(this);
        }
    }
}
