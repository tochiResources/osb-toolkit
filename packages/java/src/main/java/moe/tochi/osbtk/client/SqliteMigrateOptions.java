package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SqliteMigration;
import java.util.List;
import java.util.Map;

/**
 * A request to migrate a database's schema.
 */
public final class SqliteMigrateOptions {
    /**
     * The database handle from `Sqlite.open`.
     */
    public final Integer handle;
    /**
     * The migrations, in any order; those above the database's version and
     * up to the target run in version order.
     */
    public final List<SqliteMigration> migrations;
    /**
     * The version to end at (default: the highest migration version).
     */
    public final Long targetVersion;

    private SqliteMigrateOptions(Builder builder) {
        this.handle = builder.handle;
        this.migrations = builder.migrations;
        this.targetVersion = builder.targetVersion;
    }

    /**
     * Creates options for `SqliteMigrateOptions` with positional values.
     */
    public SqliteMigrateOptions(Integer handle, List<SqliteMigration> migrations) {
        java.util.Objects.requireNonNull(handle, "handle");
        java.util.Objects.requireNonNull(migrations, "migrations");
        this.handle = handle;
        this.migrations = migrations;
        this.targetVersion = null;
    }

    /**
     * Creates options for `SqliteMigrateOptions` with positional values.
     */
    public SqliteMigrateOptions(Integer handle, List<SqliteMigration> migrations, Long targetVersion) {
        java.util.Objects.requireNonNull(handle, "handle");
        java.util.Objects.requireNonNull(migrations, "migrations");
        this.handle = handle;
        this.migrations = migrations;
        this.targetVersion = targetVersion;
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
     * Builder for {@link SqliteMigrateOptions}.
     */
    public static final class Builder {
        private Integer handle;
        private List<SqliteMigration> migrations;
        private Long targetVersion;

        /**
         * The database handle from `Sqlite.open`.
         */
        public Builder handle(Integer value) {
            this.handle = value;
            return this;
        }

        /**
         * The migrations, in any order; those above the database's version and
         * up to the target run in version order.
         */
        public Builder migrations(List<SqliteMigration> value) {
            this.migrations = value;
            return this;
        }

        /**
         * The version to end at (default: the highest migration version).
         */
        public Builder targetVersion(Long value) {
            this.targetVersion = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SqliteMigrateOptions build() {
            java.util.Objects.requireNonNull(handle, "handle");
            java.util.Objects.requireNonNull(migrations, "migrations");
            return new SqliteMigrateOptions(this);
        }
    }
}
