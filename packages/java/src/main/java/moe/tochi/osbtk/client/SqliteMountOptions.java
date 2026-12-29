package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SqliteFileColumns;
import java.util.List;
import java.util.Map;

/**
 * A request to mount a database as the `IO` file system.
 */
public final class SqliteMountOptions {
    /**
     * The column names (each defaults to the configured default column).
     */
    public final SqliteFileColumns columns;
    /**
     * The database handle from `Sqlite.open`.
     */
    public final Integer handle;
    /**
     * The table that holds the files (default: the configured default table,
     * `osbtk_files` unless changed; created when missing). ASCII letters,
     * digits and `_`, not starting with a digit or `sqlite_`.
     */
    public final String table;

    private SqliteMountOptions(Builder builder) {
        this.columns = builder.columns;
        this.handle = builder.handle;
        this.table = builder.table;
    }

    /**
     * Creates options for `SqliteMountOptions` with positional values.
     */
    public SqliteMountOptions(Integer handle) {
        java.util.Objects.requireNonNull(handle, "handle");
        this.columns = null;
        this.handle = handle;
        this.table = null;
    }

    /**
     * Creates options for `SqliteMountOptions` with positional values.
     */
    public SqliteMountOptions(Integer handle, SqliteFileColumns columns) {
        java.util.Objects.requireNonNull(handle, "handle");
        this.columns = columns;
        this.handle = handle;
        this.table = null;
    }

    /**
     * Creates options for `SqliteMountOptions` with positional values.
     */
    public SqliteMountOptions(Integer handle, SqliteFileColumns columns, String table) {
        java.util.Objects.requireNonNull(handle, "handle");
        this.columns = columns;
        this.handle = handle;
        this.table = table;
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
     * Builder for {@link SqliteMountOptions}.
     */
    public static final class Builder {
        private SqliteFileColumns columns;
        private Integer handle;
        private String table;

        /**
         * The column names (each defaults to the configured default column).
         */
        public Builder columns(SqliteFileColumns value) {
            this.columns = value;
            return this;
        }

        /**
         * The database handle from `Sqlite.open`.
         */
        public Builder handle(Integer value) {
            this.handle = value;
            return this;
        }

        /**
         * The table that holds the files (default: the configured default table,
         * `osbtk_files` unless changed; created when missing). ASCII letters,
         * digits and `_`, not starting with a digit or `sqlite_`.
         */
        public Builder table(String value) {
            this.table = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SqliteMountOptions build() {
            java.util.Objects.requireNonNull(handle, "handle");
            return new SqliteMountOptions(this);
        }
    }
}
