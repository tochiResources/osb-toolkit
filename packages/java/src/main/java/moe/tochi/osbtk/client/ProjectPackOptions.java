package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ArchiveEntry;
import java.util.List;
import java.util.Map;

/**
 * `Project.pack`: archive entries.
 */
public final class ProjectPackOptions {
    /**
     * The files to archive.
     */
    public final List<ArchiveEntry> entries;
    /**
     * The gzip level (0-9, default 6).
     */
    public final Integer level;

    private ProjectPackOptions(Builder builder) {
        this.entries = builder.entries;
        this.level = builder.level;
    }

    /**
     * Creates options for `ProjectPackOptions` with positional values.
     */
    public ProjectPackOptions(List<ArchiveEntry> entries) {
        java.util.Objects.requireNonNull(entries, "entries");
        this.entries = entries;
        this.level = null;
    }

    /**
     * Creates options for `ProjectPackOptions` with positional values.
     */
    public ProjectPackOptions(List<ArchiveEntry> entries, Integer level) {
        java.util.Objects.requireNonNull(entries, "entries");
        this.entries = entries;
        this.level = level;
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
     * Builder for {@link ProjectPackOptions}.
     */
    public static final class Builder {
        private List<ArchiveEntry> entries;
        private Integer level;

        /**
         * The files to archive.
         */
        public Builder entries(List<ArchiveEntry> value) {
            this.entries = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public ProjectPackOptions build() {
            java.util.Objects.requireNonNull(entries, "entries");
            return new ProjectPackOptions(this);
        }
    }
}
