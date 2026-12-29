package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A project folder.
 */
public final class ProjectFolderOptions {
    /**
     * The manifest file name (`osbp.yaml` by default).
     */
    public final String manifestFile;
    /**
     * The project root.
     */
    public final String root;

    private ProjectFolderOptions(Builder builder) {
        this.manifestFile = builder.manifestFile;
        this.root = builder.root;
    }

    /**
     * Creates options for `ProjectFolderOptions` with positional values.
     */
    public ProjectFolderOptions(String root) {
        java.util.Objects.requireNonNull(root, "root");
        this.manifestFile = null;
        this.root = root;
    }

    /**
     * Creates options for `ProjectFolderOptions` with positional values.
     */
    public ProjectFolderOptions(String root, String manifestFile) {
        java.util.Objects.requireNonNull(root, "root");
        this.manifestFile = manifestFile;
        this.root = root;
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
     * Builder for {@link ProjectFolderOptions}.
     */
    public static final class Builder {
        private String manifestFile;
        private String root;

        /**
         * The manifest file name (`osbp.yaml` by default).
         */
        public Builder manifestFile(String value) {
            this.manifestFile = value;
            return this;
        }

        /**
         * The project root.
         */
        public Builder root(String value) {
            this.root = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ProjectFolderOptions build() {
            java.util.Objects.requireNonNull(root, "root");
            return new ProjectFolderOptions(this);
        }
    }
}
