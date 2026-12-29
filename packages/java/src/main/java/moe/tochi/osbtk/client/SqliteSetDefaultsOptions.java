package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SqliteFileColumns;
import java.util.List;
import java.util.Map;

/**
 * A `Sqlite.setDefaults` request: only the given fields change.
 */
public final class SqliteSetDefaultsOptions {
    /**
     * The file table's column names; only the given ones change.
     */
    public final SqliteFileColumns columns;
    /**
     * The database `Sqlite.open` uses when given no path.
     */
    public final String path;
    /**
     * The file table `Sqlite.mount` uses.
     */
    public final String table;
    /**
     * The schema version stamped on databases `Sqlite.open` creates; `0`
     * stamps nothing.
     */
    public final Long userVersion;

    private SqliteSetDefaultsOptions(Builder builder) {
        this.columns = builder.columns;
        this.path = builder.path;
        this.table = builder.table;
        this.userVersion = builder.userVersion;
    }

    /**
     * Creates options for `SqliteSetDefaultsOptions` with positional values.
     */
    public SqliteSetDefaultsOptions() {
        this.columns = null;
        this.path = null;
        this.table = null;
        this.userVersion = null;
    }

    /**
     * Creates options for `SqliteSetDefaultsOptions` with positional values.
     */
    public SqliteSetDefaultsOptions(SqliteFileColumns columns) {
        this.columns = columns;
        this.path = null;
        this.table = null;
        this.userVersion = null;
    }

    /**
     * Creates options for `SqliteSetDefaultsOptions` with positional values.
     */
    public SqliteSetDefaultsOptions(SqliteFileColumns columns, String path) {
        this.columns = columns;
        this.path = path;
        this.table = null;
        this.userVersion = null;
    }

    /**
     * Creates options for `SqliteSetDefaultsOptions` with positional values.
     */
    public SqliteSetDefaultsOptions(SqliteFileColumns columns, String path, String table) {
        this.columns = columns;
        this.path = path;
        this.table = table;
        this.userVersion = null;
    }

    /**
     * Creates options for `SqliteSetDefaultsOptions` with positional values.
     */
    public SqliteSetDefaultsOptions(SqliteFileColumns columns, String path, String table, Long userVersion) {
        this.columns = columns;
        this.path = path;
        this.table = table;
        this.userVersion = userVersion;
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
     * Builder for {@link SqliteSetDefaultsOptions}.
     */
    public static final class Builder {
        private SqliteFileColumns columns;
        private String path;
        private String table;
        private Long userVersion;

        /**
         * The file table's column names; only the given ones change.
         */
        public Builder columns(SqliteFileColumns value) {
            this.columns = value;
            return this;
        }

        /**
         * The database `Sqlite.open` uses when given no path.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * The file table `Sqlite.mount` uses.
         */
        public Builder table(String value) {
            this.table = value;
            return this;
        }

        /**
         * The schema version stamped on databases `Sqlite.open` creates; `0`
         * stamps nothing.
         */
        public Builder userVersion(Long value) {
            this.userVersion = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SqliteSetDefaultsOptions build() {
            return new SqliteSetDefaultsOptions(this);
        }
    }
}
