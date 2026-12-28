package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ArchiveEntry;
import moe.tochi.osbtk.model.ArchiveFile;
import java.util.List;
import java.util.Map;

/**
 * `Project.packFolder`.
 */
public final class ProjectPackFolderOptions {
    /**
     * Extra files (e.g. the After Effects project), replacing collected files
     * with the same path.
     */
    public final List<ArchiveEntry> extraEntries;
    /**
     * Extra files read from disk (e.g. a large After Effects project), so
     * their bytes are not sent with the request. They replace collected
     * files and `extra_entries` with the same path.
     */
    public final List<ArchiveFile> extraFiles;
    /**
     * The gzip level (0-9, default 6).
     */
    public final Integer level;
    /**
     * The manifest file name (`osbp.yaml` by default).
     */
    public final String manifestFile;
    /**
     * Write the archive to this file instead of returning its bytes.
     */
    public final String output;
    /**
     * The project root.
     */
    public final String root;

    private ProjectPackFolderOptions(Builder builder) {
        this.extraEntries = builder.extraEntries;
        this.extraFiles = builder.extraFiles;
        this.level = builder.level;
        this.manifestFile = builder.manifestFile;
        this.output = builder.output;
        this.root = builder.root;
    }

    /**
     * Creates options for `ProjectPackFolderOptions` with positional values.
     */
    public ProjectPackFolderOptions(String root) {
        java.util.Objects.requireNonNull(root, "root");
        this.extraEntries = null;
        this.extraFiles = null;
        this.level = null;
        this.manifestFile = null;
        this.output = null;
        this.root = root;
    }

    /**
     * Creates options for `ProjectPackFolderOptions` with positional values.
     */
    public ProjectPackFolderOptions(String root, List<ArchiveEntry> extraEntries) {
        java.util.Objects.requireNonNull(root, "root");
        this.extraEntries = extraEntries;
        this.extraFiles = null;
        this.level = null;
        this.manifestFile = null;
        this.output = null;
        this.root = root;
    }

    /**
     * Creates options for `ProjectPackFolderOptions` with positional values.
     */
    public ProjectPackFolderOptions(String root, List<ArchiveEntry> extraEntries, List<ArchiveFile> extraFiles) {
        java.util.Objects.requireNonNull(root, "root");
        this.extraEntries = extraEntries;
        this.extraFiles = extraFiles;
        this.level = null;
        this.manifestFile = null;
        this.output = null;
        this.root = root;
    }

    /**
     * Creates options for `ProjectPackFolderOptions` with positional values.
     */
    public ProjectPackFolderOptions(String root, List<ArchiveEntry> extraEntries, List<ArchiveFile> extraFiles, Integer level) {
        java.util.Objects.requireNonNull(root, "root");
        this.extraEntries = extraEntries;
        this.extraFiles = extraFiles;
        this.level = level;
        this.manifestFile = null;
        this.output = null;
        this.root = root;
    }

    /**
     * Creates options for `ProjectPackFolderOptions` with positional values.
     */
    public ProjectPackFolderOptions(String root, List<ArchiveEntry> extraEntries, List<ArchiveFile> extraFiles, Integer level, String manifestFile) {
        java.util.Objects.requireNonNull(root, "root");
        this.extraEntries = extraEntries;
        this.extraFiles = extraFiles;
        this.level = level;
        this.manifestFile = manifestFile;
        this.output = null;
        this.root = root;
    }

    /**
     * Creates options for `ProjectPackFolderOptions` with positional values.
     */
    public ProjectPackFolderOptions(String root, List<ArchiveEntry> extraEntries, List<ArchiveFile> extraFiles, Integer level, String manifestFile, String output) {
        java.util.Objects.requireNonNull(root, "root");
        this.extraEntries = extraEntries;
        this.extraFiles = extraFiles;
        this.level = level;
        this.manifestFile = manifestFile;
        this.output = output;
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
     * Builder for {@link ProjectPackFolderOptions}.
     */
    public static final class Builder {
        private List<ArchiveEntry> extraEntries;
        private List<ArchiveFile> extraFiles;
        private Integer level;
        private String manifestFile;
        private String output;
        private String root;

        /**
         * Extra files (e.g. the After Effects project), replacing collected files
         * with the same path.
         */
        public Builder extraEntries(List<ArchiveEntry> value) {
            this.extraEntries = value;
            return this;
        }

        /**
         * Extra files read from disk (e.g. a large After Effects project), so
         * their bytes are not sent with the request. They replace collected
         * files and `extra_entries` with the same path.
         */
        public Builder extraFiles(List<ArchiveFile> value) {
            this.extraFiles = value;
            return this;
        }

        /**
         * The gzip level (0-9, default 6).
         */
        public Builder level(Integer value) {
            this.level = value;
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
         * Write the archive to this file instead of returning its bytes.
         */
        public Builder output(String value) {
            this.output = value;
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
        public ProjectPackFolderOptions build() {
            java.util.Objects.requireNonNull(root, "root");
            return new ProjectPackFolderOptions(this);
        }
    }
}
