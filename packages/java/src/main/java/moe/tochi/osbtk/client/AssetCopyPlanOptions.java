package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AssetManifestEntry;
import java.util.List;
import java.util.Map;

/**
 * `Assets.copyPlan`.
 */
public final class AssetCopyPlanOptions {
    /**
     * The manifest entries.
     */
    public final List<AssetManifestEntry> entries;
    /**
     * The absolute mapset root.
     */
    public final String mapsetRoot;
    /**
     * The absolute project root.
     */
    public final String projectRoot;

    private AssetCopyPlanOptions(Builder builder) {
        this.entries = builder.entries;
        this.mapsetRoot = builder.mapsetRoot;
        this.projectRoot = builder.projectRoot;
    }

    /**
     * Creates options for `AssetCopyPlanOptions` with positional values.
     */
    public AssetCopyPlanOptions(List<AssetManifestEntry> entries, String projectRoot, String mapsetRoot) {
        java.util.Objects.requireNonNull(entries, "entries");
        java.util.Objects.requireNonNull(projectRoot, "projectRoot");
        java.util.Objects.requireNonNull(mapsetRoot, "mapsetRoot");
        this.entries = entries;
        this.mapsetRoot = mapsetRoot;
        this.projectRoot = projectRoot;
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
     * Builder for {@link AssetCopyPlanOptions}.
     */
    public static final class Builder {
        private List<AssetManifestEntry> entries;
        private String mapsetRoot;
        private String projectRoot;

        /**
         * The manifest entries.
         */
        public Builder entries(List<AssetManifestEntry> value) {
            this.entries = value;
            return this;
        }

        /**
         * The absolute mapset root.
         */
        public Builder mapsetRoot(String value) {
            this.mapsetRoot = value;
            return this;
        }

        /**
         * The absolute project root.
         */
        public Builder projectRoot(String value) {
            this.projectRoot = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AssetCopyPlanOptions build() {
            java.util.Objects.requireNonNull(entries, "entries");
            java.util.Objects.requireNonNull(mapsetRoot, "mapsetRoot");
            java.util.Objects.requireNonNull(projectRoot, "projectRoot");
            return new AssetCopyPlanOptions(this);
        }
    }
}
