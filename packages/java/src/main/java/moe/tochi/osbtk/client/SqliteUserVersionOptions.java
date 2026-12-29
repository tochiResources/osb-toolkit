package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to set a database's schema version.
 */
public final class SqliteUserVersionOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    public final Integer handle;
    /**
     * The schema version (`PRAGMA user_version`).
     */
    public final Long version;

    private SqliteUserVersionOptions(Builder builder) {
        this.handle = builder.handle;
        this.version = builder.version;
    }

    /**
     * Creates options for `SqliteUserVersionOptions` with positional values.
     */
    public SqliteUserVersionOptions(Integer handle, Long version) {
        java.util.Objects.requireNonNull(handle, "handle");
        java.util.Objects.requireNonNull(version, "version");
        this.handle = handle;
        this.version = version;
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
     * Builder for {@link SqliteUserVersionOptions}.
     */
    public static final class Builder {
        private Integer handle;
        private Long version;

        /**
         * The database handle from `Sqlite.open`.
         */
        public Builder handle(Integer value) {
            this.handle = value;
            return this;
        }

        /**
         * The schema version (`PRAGMA user_version`).
         */
        public Builder version(Long value) {
            this.version = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SqliteUserVersionOptions build() {
            java.util.Objects.requireNonNull(handle, "handle");
            java.util.Objects.requireNonNull(version, "version");
            return new SqliteUserVersionOptions(this);
        }
    }
}
