package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to open a SQLite database.
 */
public final class SqliteOpenOptions {
    /**
     * Create the file when it is missing (default `true`; ignored when read-only).
     */
    public final Boolean create;
    /**
     * The database file path, or `:memory:` for a database that lives only in
     * memory (default: the configured default path, `osbtk.db` unless changed
     * with `Sqlite.setDefaults`).
     */
    public final String path;
    /**
     * Open the database read-only (default `false`).
     */
    public final Boolean readonly;

    private SqliteOpenOptions(Builder builder) {
        this.create = builder.create;
        this.path = builder.path;
        this.readonly = builder.readonly;
    }

    /**
     * Creates options for `SqliteOpenOptions` with positional values.
     */
    public SqliteOpenOptions() {
        this.create = null;
        this.path = null;
        this.readonly = null;
    }

    /**
     * Creates options for `SqliteOpenOptions` with positional values.
     */
    public SqliteOpenOptions(Boolean create) {
        this.create = create;
        this.path = null;
        this.readonly = null;
    }

    /**
     * Creates options for `SqliteOpenOptions` with positional values.
     */
    public SqliteOpenOptions(Boolean create, String path) {
        this.create = create;
        this.path = path;
        this.readonly = null;
    }

    /**
     * Creates options for `SqliteOpenOptions` with positional values.
     */
    public SqliteOpenOptions(Boolean create, String path, Boolean readonly) {
        this.create = create;
        this.path = path;
        this.readonly = readonly;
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
     * Builder for {@link SqliteOpenOptions}.
     */
    public static final class Builder {
        private Boolean create;
        private String path;
        private Boolean readonly;

        /**
         * Create the file when it is missing (default `true`; ignored when read-only).
         */
        public Builder create(Boolean value) {
            this.create = value;
            return this;
        }

        /**
         * The database file path, or `:memory:` for a database that lives only in
         * memory (default: the configured default path, `osbtk.db` unless changed
         * with `Sqlite.setDefaults`).
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Open the database read-only (default `false`).
         */
        public Builder readonly(Boolean value) {
            this.readonly = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SqliteOpenOptions build() {
            return new SqliteOpenOptions(this);
        }
    }
}
