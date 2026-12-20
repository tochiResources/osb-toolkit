#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Sqlite` base client.
/// </summary>
public abstract class Sqlite
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Sqlite` API client bound to the stateless native bridge.</summary>
    protected static SqliteAPI Api =>
        new SqliteAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    public static void Close(int handle) =>
        Close(new SqliteHandleOptions { Handle = handle });

    /// <summary>
    /// Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.
    /// </summary>
    /// <param name="options">A request naming an open database.</param>
    public static void Close(SqliteHandleOptions options)
    {
        Api.Close(new Model.SqliteHandleRequest(handle: options.Handle));
    }

    /// <summary>
    /// Return the settings the `Sqlite` operations use when a request leaves them out: the default database path, the file table and its columns, and the schema version stamped on new databases.
    /// </summary>
    /// <returns>The current defaults</returns>
    public static Model.SqliteDefaults Defaults() => Api.Defaults();

    /// <summary>
    /// Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="sql">The SQL statement.</param>
    /// <returns>What the statement changed</returns>
    public static Model.SqliteExecuteResult Execute(int handle, string sql) =>
        Execute(new SqliteStatementOptions { Handle = handle, Sql = sql });

    /// <summary>
    /// Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="sql">The SQL statement.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>What the statement changed</returns>
    public static Model.SqliteExecuteResult Execute(int handle, string sql, SqliteStatementOptions options)
    {
        options.Handle = handle;
        options.Sql = sql;
        return Execute(options);
    }

    /// <summary>
    /// Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
    /// </summary>
    /// <param name="options">One SQL statement and its parameters.</param>
    /// <returns>What the statement changed</returns>
    public static Model.SqliteExecuteResult Execute(SqliteStatementOptions options) => Api.Execute(new Model.SqliteStatementRequest(handle: options.Handle, varParams: options.Params, sql: options.Sql));

    /// <summary>
    /// Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="sql">The SQL statements.</param>
    public static void ExecuteBatch(int handle, string sql) =>
        ExecuteBatch(new SqliteBatchOptions { Handle = handle, Sql = sql });

    /// <summary>
    /// Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.
    /// </summary>
    /// <param name="options">Several `;`-separated statements without parameters.</param>
    public static void ExecuteBatch(SqliteBatchOptions options)
    {
        Api.ExecuteBatch(new Model.SqliteBatchRequest(handle: options.Handle, sql: options.Sql));
    }

    /// <summary>
    /// Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="migrations">The migrations, in any order; those above the database's version and up to the target run in version order.</param>
    /// <returns>What the run did</returns>
    public static Model.SqliteMigrateResult Migrate(int handle, List<Model.SqliteMigration> migrations) =>
        Migrate(new SqliteMigrateOptions { Handle = handle, Migrations = migrations });

    /// <summary>
    /// Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="migrations">The migrations, in any order; those above the database's version and up to the target run in version order.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>What the run did</returns>
    public static Model.SqliteMigrateResult Migrate(int handle, List<Model.SqliteMigration> migrations, SqliteMigrateOptions options)
    {
        options.Handle = handle;
        options.Migrations = migrations;
        return Migrate(options);
    }

    /// <summary>
    /// Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
    /// </summary>
    /// <param name="options">A request to migrate a database's schema.</param>
    /// <returns>What the run did</returns>
    public static Model.SqliteMigrateResult Migrate(SqliteMigrateOptions options) => Api.Migrate(new Model.SqliteMigrateRequest(handle: options.Handle, migrations: options.Migrations, targetVersion: options.TargetVersion));

    /// <summary>
    /// Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    public static void Mount(int handle) =>
        Mount(new SqliteMountOptions { Handle = handle });

    /// <summary>
    /// Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public static void Mount(int handle, SqliteMountOptions options)
    {
        options.Handle = handle;
        Mount(options);
    }

    /// <summary>
    /// Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
    /// </summary>
    /// <param name="options">A request to mount a database as the `IO` file system.</param>
    public static void Mount(SqliteMountOptions options)
    {
        Api.Mount(new Model.SqliteMountRequest(columns: options.Columns, handle: options.Handle, table: options.Table));
    }

    /// <summary>
    /// Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
    /// </summary>
    /// <returns>The database handle</returns>
    public static Model.SqliteHandleResult Open() =>
        Open(new SqliteOpenOptions {  });

    /// <summary>
    /// Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
    /// </summary>
    /// <param name="create">Create the file when it is missing (default `true`; ignored when read-only).</param>
    /// <returns>The database handle</returns>
    public static Model.SqliteHandleResult Open(bool? create) =>
        Open(new SqliteOpenOptions { Create = create });

    /// <summary>
    /// Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
    /// </summary>
    /// <param name="create">Create the file when it is missing (default `true`; ignored when read-only).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The database handle</returns>
    public static Model.SqliteHandleResult Open(bool? create, SqliteOpenOptions options)
    {
        options.Create = create;
        return Open(options);
    }

    /// <summary>
    /// Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
    /// </summary>
    /// <param name="options">A request to open a SQLite database.</param>
    /// <returns>The database handle</returns>
    public static Model.SqliteHandleResult Open(SqliteOpenOptions options) => Api.Open(new Model.SqliteOpenRequest(create: options.Create, path: options.Path, varReadonly: options.Readonly));

    /// <summary>
    /// Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="sql">The SQL statement.</param>
    /// <returns>The column names and rows</returns>
    public static Model.SqliteQueryResult Query(int handle, string sql) =>
        Query(new SqliteStatementOptions { Handle = handle, Sql = sql });

    /// <summary>
    /// Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="sql">The SQL statement.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The column names and rows</returns>
    public static Model.SqliteQueryResult Query(int handle, string sql, SqliteStatementOptions options)
    {
        options.Handle = handle;
        options.Sql = sql;
        return Query(options);
    }

    /// <summary>
    /// Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
    /// </summary>
    /// <param name="options">One SQL statement and its parameters.</param>
    /// <returns>The column names and rows</returns>
    public static Model.SqliteQueryResult Query(SqliteStatementOptions options) => Api.Query(new Model.SqliteStatementRequest(handle: options.Handle, varParams: options.Params, sql: options.Sql));

    /// <summary>
    /// Restore the built-in defaults (`osbtk.db`, the `osbtk_files` table with `path`, `is_dir`, `data` and `modified` columns, no schema version).
    /// </summary>
    /// <returns>The built-in defaults</returns>
    public static Model.SqliteDefaults ResetDefaults() => Api.ResetDefaults();

    /// <summary>
    /// Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <returns>Whether the database was written</returns>
    public static bool Save(int handle) =>
        Save(new SqliteHandleOptions { Handle = handle });

    /// <summary>
    /// Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.
    /// </summary>
    /// <param name="options">A request naming an open database.</param>
    /// <returns>Whether the database was written</returns>
    public static bool Save(SqliteHandleOptions options) => Api.Save(new Model.SqliteHandleRequest(handle: options.Handle)).Value;

    /// <summary>
    /// Return the serialized bytes of a database (the content of a `.db` file).
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <returns>The database file bytes</returns>
    public static Model.IoReadResult Serialize(int handle) =>
        Serialize(new SqliteHandleOptions { Handle = handle });

    /// <summary>
    /// Return the serialized bytes of a database (the content of a `.db` file).
    /// </summary>
    /// <param name="options">A request naming an open database.</param>
    /// <returns>The database file bytes</returns>
    public static Model.IoReadResult Serialize(SqliteHandleOptions options) => Api.Serialize(new Model.SqliteHandleRequest(handle: options.Handle));

    /// <summary>
    /// Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
    /// </summary>
    /// <returns>The defaults after the change</returns>
    public static Model.SqliteDefaults SetDefaults() =>
        SetDefaults(new SqliteSetDefaultsOptions {  });

    /// <summary>
    /// Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
    /// </summary>
    /// <param name="columns">The file table's column names; only the given ones change.</param>
    /// <returns>The defaults after the change</returns>
    public static Model.SqliteDefaults SetDefaults(Model.SqliteFileColumns columns) =>
        SetDefaults(new SqliteSetDefaultsOptions { Columns = columns });

    /// <summary>
    /// Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
    /// </summary>
    /// <param name="columns">The file table's column names; only the given ones change.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The defaults after the change</returns>
    public static Model.SqliteDefaults SetDefaults(Model.SqliteFileColumns columns, SqliteSetDefaultsOptions options)
    {
        options.Columns = columns;
        return SetDefaults(options);
    }

    /// <summary>
    /// Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
    /// </summary>
    /// <param name="options">A `Sqlite.setDefaults` request: only the given fields change.</param>
    /// <returns>The defaults after the change</returns>
    public static Model.SqliteDefaults SetDefaults(SqliteSetDefaultsOptions options) => Api.SetDefaults(new Model.SqliteSetDefaultsRequest(columns: options.Columns, path: options.Path, table: options.Table, userVersion: options.UserVersion));

    /// <summary>
    /// Set a database's schema version (`PRAGMA user_version`).
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <param name="version">The schema version (`PRAGMA user_version`).</param>
    public static void SetUserVersion(int handle, int version) =>
        SetUserVersion(new SqliteUserVersionOptions { Handle = handle, Version = version });

    /// <summary>
    /// Set a database's schema version (`PRAGMA user_version`).
    /// </summary>
    /// <param name="options">A request to set a database's schema version.</param>
    public static void SetUserVersion(SqliteUserVersionOptions options)
    {
        Api.SetUserVersion(new Model.SqliteUserVersionRequest(handle: options.Handle, varVersion: options.Version));
    }

    /// <summary>
    /// Return the `IO` operations to the file system below the mounted database.
    /// </summary>
    public static void Unmount()
    {
        Api.Unmount();
    }

    /// <summary>
    /// Return a database's schema version (`PRAGMA user_version`), for migrations.
    /// </summary>
    /// <param name="handle">The database handle from `Sqlite.open`.</param>
    /// <returns>The schema version</returns>
    public static double UserVersion(int handle) =>
        UserVersion(new SqliteHandleOptions { Handle = handle });

    /// <summary>
    /// Return a database's schema version (`PRAGMA user_version`), for migrations.
    /// </summary>
    /// <param name="options">A request naming an open database.</param>
    /// <returns>The schema version</returns>
    public static double UserVersion(SqliteHandleOptions options) => Api.UserVersion(new Model.SqliteHandleRequest(handle: options.Handle)).Value;

    /// <summary>
    /// Return the bundled SQLite library version.
    /// </summary>
    /// <returns>The SQLite version</returns>
    public static string Version() => Api.Version().Value;
}
