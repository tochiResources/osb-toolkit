package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * One SQL statement and its parameters.
 */
public final class SqliteStatementOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    public final Integer handle;
    /**
     * The parameters: an array for `?` placeholders, or an object for named
     * ones (`:name`, `@name` or `$name`, with or without the prefix). Values
     * are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as
     * `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text.
     */
    public final Object params;
    /**
     * The SQL statement.
     */
    public final String sql;

    private SqliteStatementOptions(Builder builder) {
        this.handle = builder.handle;
        this.params = builder.params;
        this.sql = builder.sql;
    }

    /**
     * Creates options for `SqliteStatementOptions` with positional values.
     */
    public SqliteStatementOptions(Integer handle, String sql) {
        java.util.Objects.requireNonNull(handle, "handle");
        java.util.Objects.requireNonNull(sql, "sql");
        this.handle = handle;
        this.params = null;
        this.sql = sql;
    }

    /**
     * Creates options for `SqliteStatementOptions` with positional values.
     */
    public SqliteStatementOptions(Integer handle, String sql, Object params) {
        java.util.Objects.requireNonNull(handle, "handle");
        java.util.Objects.requireNonNull(sql, "sql");
        this.handle = handle;
        this.params = params;
        this.sql = sql;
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
     * Builder for {@link SqliteStatementOptions}.
     */
    public static final class Builder {
        private Integer handle;
        private Object params;
        private String sql;

        /**
         * The database handle from `Sqlite.open`.
         */
        public Builder handle(Integer value) {
            this.handle = value;
            return this;
        }

        /**
         * The parameters: an array for `?` placeholders, or an object for named
         * ones (`:name`, `@name` or `$name`, with or without the prefix). Values
         * are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as
         * `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text.
         */
        public Builder params(Object value) {
            this.params = value;
            return this;
        }

        /**
         * The SQL statement.
         */
        public Builder sql(String value) {
            this.sql = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SqliteStatementOptions build() {
            java.util.Objects.requireNonNull(handle, "handle");
            java.util.Objects.requireNonNull(sql, "sql");
            return new SqliteStatementOptions(this);
        }
    }
}
