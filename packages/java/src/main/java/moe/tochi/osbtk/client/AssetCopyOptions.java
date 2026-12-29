package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AssetCopyEntry;
import java.util.List;
import java.util.Map;

/**
 * `Assets.copy`.
 */
public final class AssetCopyOptions {
    /**
     * The copies to run (from `Assets.copyPlan`).
     */
    public final List<AssetCopyEntry> entries;

    private AssetCopyOptions(Builder builder) {
        this.entries = builder.entries;
    }

    /**
     * Creates options for `AssetCopyOptions` with positional values.
     */
    public AssetCopyOptions(List<AssetCopyEntry> entries) {
        java.util.Objects.requireNonNull(entries, "entries");
        this.entries = entries;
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
     * Builder for {@link AssetCopyOptions}.
     */
    public static final class Builder {
        private List<AssetCopyEntry> entries;

        /**
         * The copies to run (from `Assets.copyPlan`).
         */
        public Builder entries(List<AssetCopyEntry> value) {
            this.entries = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AssetCopyOptions build() {
            java.util.Objects.requireNonNull(entries, "entries");
            return new AssetCopyOptions(this);
        }
    }
}
