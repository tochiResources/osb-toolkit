package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * `Project.unpackFolder`.
 */
public final class ProjectUnpackFolderOptions {
    /**
     * The archive bytes (used when `path` is absent).
     */
    public final List<Integer> bytes;
    /**
     * The manifest file name (`osbp.yaml` by default).
     */
    public final String manifestFile;
    /**
     * The archive file.
     */
    public final String path;
    /**
     * The folder to extract into.
     */
    public final String target;

    private ProjectUnpackFolderOptions(Builder builder) {
        this.bytes = builder.bytes;
        this.manifestFile = builder.manifestFile;
        this.path = builder.path;
        this.target = builder.target;
    }

    /**
     * Creates options for `ProjectUnpackFolderOptions` with positional values.
     */
    public ProjectUnpackFolderOptions(String target) {
        java.util.Objects.requireNonNull(target, "target");
        this.bytes = null;
        this.manifestFile = null;
        this.path = null;
        this.target = target;
    }

    /**
     * Creates options for `ProjectUnpackFolderOptions` with positional values.
     */
    public ProjectUnpackFolderOptions(String target, List<Integer> bytes) {
        java.util.Objects.requireNonNull(target, "target");
        this.bytes = bytes;
        this.manifestFile = null;
        this.path = null;
        this.target = target;
    }

    /**
     * Creates options for `ProjectUnpackFolderOptions` with positional values.
     */
    public ProjectUnpackFolderOptions(String target, List<Integer> bytes, String manifestFile) {
        java.util.Objects.requireNonNull(target, "target");
        this.bytes = bytes;
        this.manifestFile = manifestFile;
        this.path = null;
        this.target = target;
    }

    /**
     * Creates options for `ProjectUnpackFolderOptions` with positional values.
     */
    public ProjectUnpackFolderOptions(String target, List<Integer> bytes, String manifestFile, String path) {
        java.util.Objects.requireNonNull(target, "target");
        this.bytes = bytes;
        this.manifestFile = manifestFile;
        this.path = path;
        this.target = target;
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
     * Builder for {@link ProjectUnpackFolderOptions}.
     */
    public static final class Builder {
        private List<Integer> bytes;
        private String manifestFile;
        private String path;
        private String target;

        /**
         * The archive bytes (used when `path` is absent).
         */
        public Builder bytes(List<Integer> value) {
            this.bytes = value;
            return this;
        }

        /**
         * The manifest file name (`osbp.yaml` by default).
         */
        public Builder manifestFile(String value) {
            this.manifestFile = value;
            return this;
        }

        /**
         * The archive file.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * The folder to extract into.
         */
        public Builder target(String value) {
            this.target = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ProjectUnpackFolderOptions build() {
            java.util.Objects.requireNonNull(target, "target");
            return new ProjectUnpackFolderOptions(this);
        }
    }
}
