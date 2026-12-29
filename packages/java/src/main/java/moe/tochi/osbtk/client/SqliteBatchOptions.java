package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Several `;`-separated statements without parameters.
 */
public final class SqliteBatchOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    public final Integer handle;
    /**
     * The SQL statements.
     */
    public final String sql;

    private SqliteBatchOptions(Builder builder) {
        this.handle = builder.handle;
        this.sql = builder.sql;
    }

    /**
     * Creates options for `SqliteBatchOptions` with positional values.
     */
    public SqliteBatchOptions(Integer handle, String sql) {
        java.util.Objects.requireNonNull(handle, "handle");
        java.util.Objects.requireNonNull(sql, "sql");
        this.handle = handle;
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
     * Builder for {@link SqliteBatchOptions}.
     */
    public static final class Builder {
        private Integer handle;
        private String sql;

        /**
         * The database handle from `Sqlite.open`.
         */
        public Builder handle(Integer value) {
            this.handle = value;
            return this;
        }

        /**
         * The SQL statements.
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
        public SqliteBatchOptions build() {
            java.util.Objects.requireNonNull(handle, "handle");
            java.util.Objects.requireNonNull(sql, "sql");
            return new SqliteBatchOptions(this);
        }
    }
}
