package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request naming an open database.
 */
public final class SqliteHandleOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    public final Integer handle;

    private SqliteHandleOptions(Builder builder) {
        this.handle = builder.handle;
    }

    /**
     * Creates options for `SqliteHandleOptions` with positional values.
     */
    public SqliteHandleOptions(Integer handle) {
        java.util.Objects.requireNonNull(handle, "handle");
        this.handle = handle;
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
     * Builder for {@link SqliteHandleOptions}.
     */
    public static final class Builder {
        private Integer handle;

        /**
         * The database handle from `Sqlite.open`.
         */
        public Builder handle(Integer value) {
            this.handle = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SqliteHandleOptions build() {
            java.util.Objects.requireNonNull(handle, "handle");
            return new SqliteHandleOptions(this);
        }
    }
}
