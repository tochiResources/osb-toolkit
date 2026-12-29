package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeLiveEnrichment;
import moe.tochi.osbtk.model.AeLiveSnapshot;
import moe.tochi.osbtk.model.AeParseOptions;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.parseLive`: the live-extraction rows of a project database.
 */
public final class AeParseLiveOptions {
    /**
     * An optional static `.aep`/`.aepx` project used to fill missing structural
     * metadata and act as a differential oracle; live values and timing win.
     */
    public final AeLiveEnrichment enrichment;
    /**
     * How keyframes are parsed (custom easing intensity, ...).
     */
    public final AeParseOptions options;
    /**
     * The rows (from `Project.snapshotAe` or a live extraction).
     */
    public final AeLiveSnapshot snapshot;

    private AeParseLiveOptions(Builder builder) {
        this.enrichment = builder.enrichment;
        this.options = builder.options;
        this.snapshot = builder.snapshot;
    }

    /**
     * Creates options for `AeParseLiveOptions` with positional values.
     */
    public AeParseLiveOptions(AeLiveSnapshot snapshot) {
        java.util.Objects.requireNonNull(snapshot, "snapshot");
        this.enrichment = null;
        this.options = null;
        this.snapshot = snapshot;
    }

    /**
     * Creates options for `AeParseLiveOptions` with positional values.
     */
    public AeParseLiveOptions(AeLiveSnapshot snapshot, AeLiveEnrichment enrichment) {
        java.util.Objects.requireNonNull(snapshot, "snapshot");
        this.enrichment = enrichment;
        this.options = null;
        this.snapshot = snapshot;
    }

    /**
     * Creates options for `AeParseLiveOptions` with positional values.
     */
    public AeParseLiveOptions(AeLiveSnapshot snapshot, AeLiveEnrichment enrichment, AeParseOptions options) {
        java.util.Objects.requireNonNull(snapshot, "snapshot");
        this.enrichment = enrichment;
        this.options = options;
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
        private AeLiveEnrichment enrichment;
        private AeParseOptions options;
        private AeLiveSnapshot snapshot;

        /**
         * An optional static `.aep`/`.aepx` project used to fill missing structural
         * metadata and act as a differential oracle; live values and timing win.
         */
        public Builder enrichment(AeLiveEnrichment value) {
            this.enrichment = value;
            return this;
        }

        /**
         * How keyframes are parsed (custom easing intensity, ...).
         */
        public Builder options(AeParseOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The rows (from `Project.snapshotAe` or a live extraction).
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
