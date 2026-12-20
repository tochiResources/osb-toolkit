package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SqliteAPI;
import moe.tochi.osbtk.model.IoReadResult;
import moe.tochi.osbtk.model.SqliteBatchRequest;
import moe.tochi.osbtk.model.SqliteDefaults;
import moe.tochi.osbtk.model.SqliteExecuteResult;
import moe.tochi.osbtk.model.SqliteFileColumns;
import moe.tochi.osbtk.model.SqliteHandleRequest;
import moe.tochi.osbtk.model.SqliteHandleResult;
import moe.tochi.osbtk.model.SqliteMigrateRequest;
import moe.tochi.osbtk.model.SqliteMigrateResult;
import moe.tochi.osbtk.model.SqliteMigration;
import moe.tochi.osbtk.model.SqliteMountRequest;
import moe.tochi.osbtk.model.SqliteOpenRequest;
import moe.tochi.osbtk.model.SqliteQueryResult;
import moe.tochi.osbtk.model.SqliteSetDefaultsRequest;
import moe.tochi.osbtk.model.SqliteStatementRequest;
import moe.tochi.osbtk.model.SqliteUserVersionRequest;
import moe.tochi.osbtk.client.SqliteBatchOptions;
import moe.tochi.osbtk.client.SqliteHandleOptions;
import moe.tochi.osbtk.client.SqliteMigrateOptions;
import moe.tochi.osbtk.client.SqliteMountOptions;
import moe.tochi.osbtk.client.SqliteOpenOptions;
import moe.tochi.osbtk.client.SqliteSetDefaultsOptions;
import moe.tochi.osbtk.client.SqliteStatementOptions;
import moe.tochi.osbtk.client.SqliteUserVersionOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Sqlite` base client.
 */
public abstract class Sqlite {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.
     *
     * @param handle The database handle from `Sqlite.open`.
     */
    public static void close(Integer handle) throws ApiException {
        close(SqliteHandleOptions.builder().handle(handle).build());
    }

    /**
     * Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.
     *
     * @param options A request naming an open database.
     */
    public static void close(SqliteHandleOptions options) throws ApiException {
        new SqliteAPI(configuration()).close(new SqliteHandleRequest()
            .handle(options.handle));
    }

    /**
     * Return the settings the `Sqlite` operations use when a request leaves them out: the default database path, the file table and its columns, and the schema version stamped on new databases.
     *
     * @return The current defaults
     */
    public static moe.tochi.osbtk.model.SqliteDefaults defaults() throws ApiException {
        return new SqliteAPI(configuration()).defaults();
    }

    /**
     * Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statement.
     *
     * @return What the statement changed
     */
    public static moe.tochi.osbtk.model.SqliteExecuteResult execute(Integer handle, String sql) throws ApiException {
        return execute(SqliteStatementOptions.builder().handle(handle).sql(sql).build());
    }

    /**
     * Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statement.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return What the statement changed
     */
    public static moe.tochi.osbtk.model.SqliteExecuteResult execute(Integer handle, String sql, SqliteStatementOptions.Builder options) throws ApiException {
        return execute(options.handle(handle).sql(sql).build());
    }

    /**
     * Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param options One SQL statement and its parameters.
     *
     * @return What the statement changed
     */
    public static moe.tochi.osbtk.model.SqliteExecuteResult execute(SqliteStatementOptions options) throws ApiException {
        return new SqliteAPI(configuration()).execute(new SqliteStatementRequest()
            .handle(options.handle)
            .params(options.params)
            .sql(options.sql));
    }

    /**
     * Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statements.
     */
    public static void executeBatch(Integer handle, String sql) throws ApiException {
        executeBatch(SqliteBatchOptions.builder().handle(handle).sql(sql).build());
    }

    /**
     * Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.
     *
     * @param options Several `;`-separated statements without parameters.
     */
    public static void executeBatch(SqliteBatchOptions options) throws ApiException {
        new SqliteAPI(configuration()).executeBatch(new SqliteBatchRequest()
            .handle(options.handle)
            .sql(options.sql));
    }

    /**
     * Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param migrations The migrations, in any order; those above the database's version and up to the target run in version order.
     *
     * @return What the run did
     */
    public static moe.tochi.osbtk.model.SqliteMigrateResult migrate(Integer handle, List<SqliteMigration> migrations) throws ApiException {
        return migrate(SqliteMigrateOptions.builder().handle(handle).migrations(migrations).build());
    }

    /**
     * Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param migrations The migrations, in any order; those above the database's version and up to the target run in version order.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return What the run did
     */
    public static moe.tochi.osbtk.model.SqliteMigrateResult migrate(Integer handle, List<SqliteMigration> migrations, SqliteMigrateOptions.Builder options) throws ApiException {
        return migrate(options.handle(handle).migrations(migrations).build());
    }

    /**
     * Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
     *
     * @param options A request to migrate a database's schema.
     *
     * @return What the run did
     */
    public static moe.tochi.osbtk.model.SqliteMigrateResult migrate(SqliteMigrateOptions options) throws ApiException {
        return new SqliteAPI(configuration()).migrate(new SqliteMigrateRequest()
            .handle(options.handle)
            .migrations(options.migrations)
            .targetVersion(options.targetVersion));
    }

    /**
     * Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
     *
     * @param handle The database handle from `Sqlite.open`.
     */
    public static void mount(Integer handle) throws ApiException {
        mount(SqliteMountOptions.builder().handle(handle).build());
    }

    /**
     * Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public static void mount(Integer handle, SqliteMountOptions.Builder options) throws ApiException {
        mount(options.handle(handle).build());
    }

    /**
     * Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
     *
     * @param options A request to mount a database as the `IO` file system.
     */
    public static void mount(SqliteMountOptions options) throws ApiException {
        new SqliteAPI(configuration()).mount(new SqliteMountRequest()
            .columns(options.columns)
            .handle(options.handle)
            .table(options.table));
    }

    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @return The database handle
     */
    public static moe.tochi.osbtk.model.SqliteHandleResult open() throws ApiException {
        return open(SqliteOpenOptions.builder().build());
    }

    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @param create Create the file when it is missing (default `true`; ignored when read-only).
     *
     * @return The database handle
     */
    public static moe.tochi.osbtk.model.SqliteHandleResult open(Boolean create) throws ApiException {
        return open(SqliteOpenOptions.builder().create(create).build());
    }

    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @param create Create the file when it is missing (default `true`; ignored when read-only).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The database handle
     */
    public static moe.tochi.osbtk.model.SqliteHandleResult open(Boolean create, SqliteOpenOptions.Builder options) throws ApiException {
        return open(options.create(create).build());
    }

    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @param options A request to open a SQLite database.
     *
     * @return The database handle
     */
    public static moe.tochi.osbtk.model.SqliteHandleResult open(SqliteOpenOptions options) throws ApiException {
        return new SqliteAPI(configuration()).open(new SqliteOpenRequest()
            .create(options.create)
            .path(options.path)
            .readonly(options.readonly));
    }

    /**
     * Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statement.
     *
     * @return The column names and rows
     */
    public static moe.tochi.osbtk.model.SqliteQueryResult query(Integer handle, String sql) throws ApiException {
        return query(SqliteStatementOptions.builder().handle(handle).sql(sql).build());
    }

    /**
     * Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statement.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The column names and rows
     */
    public static moe.tochi.osbtk.model.SqliteQueryResult query(Integer handle, String sql, SqliteStatementOptions.Builder options) throws ApiException {
        return query(options.handle(handle).sql(sql).build());
    }

    /**
     * Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param options One SQL statement and its parameters.
     *
     * @return The column names and rows
     */
    public static moe.tochi.osbtk.model.SqliteQueryResult query(SqliteStatementOptions options) throws ApiException {
        return new SqliteAPI(configuration()).query(new SqliteStatementRequest()
            .handle(options.handle)
            .params(options.params)
            .sql(options.sql));
    }

    /**
     * Restore the built-in defaults (`osbtk.db`, the `osbtk_files` table with `path`, `is_dir`, `data` and `modified` columns, no schema version).
     *
     * @return The built-in defaults
     */
    public static moe.tochi.osbtk.model.SqliteDefaults resetDefaults() throws ApiException {
        return new SqliteAPI(configuration()).resetDefaults();
    }

    /**
     * Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.
     *
     * @param handle The database handle from `Sqlite.open`.
     *
     * @return Whether the database was written
     */
    public static boolean save(Integer handle) throws ApiException {
        return save(SqliteHandleOptions.builder().handle(handle).build());
    }

    /**
     * Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.
     *
     * @param options A request naming an open database.
     *
     * @return Whether the database was written
     */
    public static boolean save(SqliteHandleOptions options) throws ApiException {
        return new SqliteAPI(configuration()).save(new SqliteHandleRequest()
            .handle(options.handle)).getValue();
    }

    /**
     * Return the serialized bytes of a database (the content of a `.db` file).
     *
     * @param handle The database handle from `Sqlite.open`.
     *
     * @return The database file bytes
     */
    public static moe.tochi.osbtk.model.IoReadResult serialize(Integer handle) throws ApiException {
        return serialize(SqliteHandleOptions.builder().handle(handle).build());
    }

    /**
     * Return the serialized bytes of a database (the content of a `.db` file).
     *
     * @param options A request naming an open database.
     *
     * @return The database file bytes
     */
    public static moe.tochi.osbtk.model.IoReadResult serialize(SqliteHandleOptions options) throws ApiException {
        return new SqliteAPI(configuration()).serialize(new SqliteHandleRequest()
            .handle(options.handle));
    }

    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @return The defaults after the change
     */
    public static moe.tochi.osbtk.model.SqliteDefaults setDefaults() throws ApiException {
        return setDefaults(SqliteSetDefaultsOptions.builder().build());
    }

    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @param columns The file table's column names; only the given ones change.
     *
     * @return The defaults after the change
     */
    public static moe.tochi.osbtk.model.SqliteDefaults setDefaults(SqliteFileColumns columns) throws ApiException {
        return setDefaults(SqliteSetDefaultsOptions.builder().columns(columns).build());
    }

    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @param columns The file table's column names; only the given ones change.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The defaults after the change
     */
    public static moe.tochi.osbtk.model.SqliteDefaults setDefaults(SqliteFileColumns columns, SqliteSetDefaultsOptions.Builder options) throws ApiException {
        return setDefaults(options.columns(columns).build());
    }

    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @param options A `Sqlite.setDefaults` request: only the given fields change.
     *
     * @return The defaults after the change
     */
    public static moe.tochi.osbtk.model.SqliteDefaults setDefaults(SqliteSetDefaultsOptions options) throws ApiException {
        return new SqliteAPI(configuration()).setDefaults(new SqliteSetDefaultsRequest()
            .columns(options.columns)
            .path(options.path)
            .table(options.table)
            .userVersion(options.userVersion));
    }

    /**
     * Set a database's schema version (`PRAGMA user_version`).
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param version The schema version (`PRAGMA user_version`).
     */
    public static void setUserVersion(Integer handle, Long version) throws ApiException {
        setUserVersion(SqliteUserVersionOptions.builder().handle(handle).version(version).build());
    }

    /**
     * Set a database's schema version (`PRAGMA user_version`).
     *
     * @param options A request to set a database's schema version.
     */
    public static void setUserVersion(SqliteUserVersionOptions options) throws ApiException {
        new SqliteAPI(configuration()).setUserVersion(new SqliteUserVersionRequest()
            .handle(options.handle)
            .version(options.version));
    }

    /**
     * Return the `IO` operations to the file system below the mounted database.
     */
    public static void unmount() throws ApiException {
        new SqliteAPI(configuration()).unmount();
    }

    /**
     * Return a database's schema version (`PRAGMA user_version`), for migrations.
     *
     * @param handle The database handle from `Sqlite.open`.
     *
     * @return The schema version
     */
    public static double userVersion(Integer handle) throws ApiException {
        return userVersion(SqliteHandleOptions.builder().handle(handle).build());
    }

    /**
     * Return a database's schema version (`PRAGMA user_version`), for migrations.
     *
     * @param options A request naming an open database.
     *
     * @return The schema version
     */
    public static double userVersion(SqliteHandleOptions options) throws ApiException {
        return new SqliteAPI(configuration()).userVersion(new SqliteHandleRequest()
            .handle(options.handle)).getValue();
    }

    /**
     * Return the bundled SQLite library version.
     *
     * @return The SQLite version
     */
    public static String version() throws ApiException {
        return new SqliteAPI(configuration()).version().getValue();
    }
}
