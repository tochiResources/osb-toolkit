package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeLiveSnapshotOptions;
import moe.tochi.osbtk.model.AeParseOptions;
import moe.tochi.osbtk.model.AeProject;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.toLiveSnapshot`: a project as live-extraction database rows.
 */
public final class AeToLiveSnapshotOptions {
    /**
     * The `.aep` file bytes (used when `project` is absent).
     */
    public final List<Integer> bytes;
    /**
     * How the `.aep` is parsed (custom easing intensity, project root, ...).
     */
    public final AeParseOptions options;
    /**
     * The `.aep` file path (used when `project` is absent and `bytes` is empty).
     */
    public final String path;
    /**
     * A parsed project (from `parseAep`, `parseAepx` or `parseLive`). Give `path` or `bytes`
     * instead to parse a `.aep` and convert it in one call, without the project leaving the
     * toolkit.
     */
    public final AeProject project;
    /**
     * Which compositions and layers are written.
     */
    public final AeLiveSnapshotOptions snapshot;

    private AeToLiveSnapshotOptions(Builder builder) {
        this.bytes = builder.bytes;
        this.options = builder.options;
        this.path = builder.path;
        this.project = builder.project;
        this.snapshot = builder.snapshot;
    }

    /**
     * Creates options for `AeToLiveSnapshotOptions` with positional values.
     */
    public AeToLiveSnapshotOptions() {
        this.bytes = null;
        this.options = null;
        this.path = null;
        this.project = null;
        this.snapshot = null;
    }

    /**
     * Creates options for `AeToLiveSnapshotOptions` with positional values.
     */
    public AeToLiveSnapshotOptions(List<Integer> bytes) {
        this.bytes = bytes;
        this.options = null;
        this.path = null;
        this.project = null;
        this.snapshot = null;
    }

    /**
     * Creates options for `AeToLiveSnapshotOptions` with positional values.
     */
    public AeToLiveSnapshotOptions(List<Integer> bytes, AeParseOptions options) {
        this.bytes = bytes;
        this.options = options;
        this.path = null;
        this.project = null;
        this.snapshot = null;
    }

    /**
     * Creates options for `AeToLiveSnapshotOptions` with positional values.
     */
    public AeToLiveSnapshotOptions(List<Integer> bytes, AeParseOptions options, String path) {
        this.bytes = bytes;
        this.options = options;
        this.path = path;
        this.project = null;
        this.snapshot = null;
    }

    /**
     * Creates options for `AeToLiveSnapshotOptions` with positional values.
     */
    public AeToLiveSnapshotOptions(List<Integer> bytes, AeParseOptions options, String path, AeProject project) {
        this.bytes = bytes;
        this.options = options;
        this.path = path;
        this.project = project;
        this.snapshot = null;
    }

    /**
     * Creates options for `AeToLiveSnapshotOptions` with positional values.
     */
    public AeToLiveSnapshotOptions(List<Integer> bytes, AeParseOptions options, String path, AeProject project, AeLiveSnapshotOptions snapshot) {
        this.bytes = bytes;
        this.options = options;
        this.path = path;
        this.project = project;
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
     * Builder for {@link AeToLiveSnapshotOptions}.
     */
    public static final class Builder {
        private List<Integer> bytes;
        private AeParseOptions options;
        private String path;
        private AeProject project;
        private AeLiveSnapshotOptions snapshot;

        /**
         * The `.aep` file bytes (used when `project` is absent).
         */
        public Builder bytes(List<Integer> value) {
            this.bytes = value;
            return this;
        }

        /**
         * How the `.aep` is parsed (custom easing intensity, project root, ...).
         */
        public Builder options(AeParseOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The `.aep` file path (used when `project` is absent and `bytes` is empty).
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * A parsed project (from `parseAep`, `parseAepx` or `parseLive`). Give `path` or `bytes`
         * instead to parse a `.aep` and convert it in one call, without the project leaving the
         * toolkit.
         */
        public Builder project(AeProject value) {
            this.project = value;
            return this;
        }

        /**
         * Which compositions and layers are written.
         */
        public Builder snapshot(AeLiveSnapshotOptions value) {
            this.snapshot = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AeToLiveSnapshotOptions build() {
            return new AeToLiveSnapshotOptions(this);
        }
    }
}
