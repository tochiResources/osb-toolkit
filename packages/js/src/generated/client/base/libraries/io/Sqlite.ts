import type { Configuration } from '../../../../runtime';
import { SqliteAPI } from '../../../../api/io/SqliteAPI';
import type { IoReadResult } from '../../../../models/api/io/IoReadResult';
import type { SqliteDefaults } from '../../../../models/io/SqliteDefaults';
import type { SqliteExecuteResult } from '../../../../models/api/io/SqliteExecuteResult';
import type { SqliteFileColumns } from '../../../../models/io/SqliteFileColumns';
import type { SqliteHandleResult } from '../../../../models/api/io/SqliteHandleResult';
import type { SqliteMigrateResult } from '../../../../models/api/io/SqliteMigrateResult';
import type { SqliteMigration } from '../../../../models/io/SqliteMigration';
import type { SqliteQueryResult } from '../../../../models/api/io/SqliteQueryResult';
import type { SqliteBatchOptions, SqliteHandleOptions, SqliteMigrateOptions, SqliteMountOptions, SqliteOpenOptions, SqliteSetDefaultsOptions, SqliteStatementOptions, SqliteUserVersionOptions } from '../../../options';
import { isSqliteBatchOptions, isSqliteHandleOptions, isSqliteMigrateOptions, isSqliteMountOptions, isSqliteOpenOptions, isSqliteSetDefaultsOptions, isSqliteStatementOptions, isSqliteUserVersionOptions } from '../../../options';

/**
 * The stateless osbClient `Sqlite` base client.
 */
export abstract class Sqlite {
    /** The stateless native bridge configuration resolved by the `Sqlite` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Sqlite` must be bound to a stateless native bridge.');
    }

    /** The generated `Sqlite` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Sqlite` must be bound to a stateless native bridge.');
    }

    /**
     * Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.
     *
     * @param handle The database handle from `Sqlite.open`.
     *
     * @returns The database was closed
     */
    static async close(handle: number): Promise<void>;
    /**
     * Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.
     *
     * @param options A request naming an open database.
     *
     * @returns The database was closed
     */
    static async close(options: SqliteHandleOptions): Promise<void>;
    /**
     * Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.
     *
     * @param options A request naming an open database.
     *
     * @returns The database was closed
     */
    static async close(...args: unknown[]): Promise<void> {
        const options: SqliteHandleOptions =
            args.length === 1 && isSqliteHandleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ handle: args[0] } as SqliteHandleOptions)
            : (() => {
                  throw new TypeError(`close: unsupported arguments`);
              })();
        await new SqliteAPI(this.configuration).close(options);
    }

    /**
     * Return the settings the `Sqlite` operations use when a request leaves them out: the default database path, the file table and its columns, and the schema version stamped on new databases.
     *
     * @returns The current defaults
     */
    static async defaults(): Promise<SqliteDefaults> {
        return new SqliteAPI(this.configuration).defaults();
    }

    /**
     * Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statement.
     *
     * @returns What the statement changed
     */
    static async execute(handle: number, sql: string): Promise<SqliteExecuteResult>;
    /**
     * Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statement.
     * @param options The remaining options (`params`).
     *
     * @returns What the statement changed
     */
    static async execute(handle: number, sql: string, options?: Omit<SqliteStatementOptions, 'handle' | 'sql'>): Promise<SqliteExecuteResult>;
    /**
     * Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param options One SQL statement and its parameters.
     *
     * @returns What the statement changed
     */
    static async execute(options: SqliteStatementOptions): Promise<SqliteExecuteResult>;
    /**
     * Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param options One SQL statement and its parameters.
     *
     * @returns What the statement changed
     */
    static async execute(...args: unknown[]): Promise<SqliteExecuteResult> {
        const options: SqliteStatementOptions =
            args.length === 1 && isSqliteStatementOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ handle: args[0], sql: args[1] } as SqliteStatementOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), handle: args[0], sql: args[1] } as SqliteStatementOptions)
            : (() => {
                  throw new TypeError(`execute: unsupported arguments`);
              })();
        return new SqliteAPI(this.configuration).execute(options);
    }

    /**
     * Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statements.
     *
     * @returns The statements ran
     */
    static async executeBatch(handle: number, sql: string): Promise<void>;
    /**
     * Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.
     *
     * @param options Several `;`-separated statements without parameters.
     *
     * @returns The statements ran
     */
    static async executeBatch(options: SqliteBatchOptions): Promise<void>;
    /**
     * Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.
     *
     * @param options Several `;`-separated statements without parameters.
     *
     * @returns The statements ran
     */
    static async executeBatch(...args: unknown[]): Promise<void> {
        const options: SqliteBatchOptions =
            args.length === 1 && isSqliteBatchOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ handle: args[0], sql: args[1] } as SqliteBatchOptions)
            : (() => {
                  throw new TypeError(`executeBatch: unsupported arguments`);
              })();
        await new SqliteAPI(this.configuration).executeBatch(options);
    }

    /**
     * Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param migrations The migrations, in any order; those above the database's version and up to the target run in version order.
     *
     * @returns What the run did
     */
    static async migrate(handle: number, migrations: SqliteMigration[]): Promise<SqliteMigrateResult>;
    /**
     * Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param migrations The migrations, in any order; those above the database's version and up to the target run in version order.
     * @param options The remaining options (`targetVersion`).
     *
     * @returns What the run did
     */
    static async migrate(handle: number, migrations: SqliteMigration[], options?: Omit<SqliteMigrateOptions, 'handle' | 'migrations'>): Promise<SqliteMigrateResult>;
    /**
     * Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
     *
     * @param options A request to migrate a database's schema.
     *
     * @returns What the run did
     */
    static async migrate(options: SqliteMigrateOptions): Promise<SqliteMigrateResult>;
    /**
     * Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
     *
     * @param options A request to migrate a database's schema.
     *
     * @returns What the run did
     */
    static async migrate(...args: unknown[]): Promise<SqliteMigrateResult> {
        const options: SqliteMigrateOptions =
            args.length === 1 && isSqliteMigrateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ handle: args[0], migrations: args[1] } as SqliteMigrateOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), handle: args[0], migrations: args[1] } as SqliteMigrateOptions)
            : (() => {
                  throw new TypeError(`migrate: unsupported arguments`);
              })();
        return new SqliteAPI(this.configuration).migrate(options);
    }

    /**
     * Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
     *
     * @param handle The database handle from `Sqlite.open`.
     *
     * @returns The database was mounted
     */
    static async mount(handle: number): Promise<void>;
    /**
     * Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param options The remaining options (`columns`, `table`).
     *
     * @returns The database was mounted
     */
    static async mount(handle: number, options?: Omit<SqliteMountOptions, 'handle'>): Promise<void>;
    /**
     * Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
     *
     * @param options A request to mount a database as the `IO` file system.
     *
     * @returns The database was mounted
     */
    static async mount(options: SqliteMountOptions): Promise<void>;
    /**
     * Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
     *
     * @param options A request to mount a database as the `IO` file system.
     *
     * @returns The database was mounted
     */
    static async mount(...args: unknown[]): Promise<void> {
        const options: SqliteMountOptions =
            args.length === 1 && isSqliteMountOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ handle: args[0] } as SqliteMountOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), handle: args[0] } as SqliteMountOptions)
            : (() => {
                  throw new TypeError(`mount: unsupported arguments`);
              })();
        await new SqliteAPI(this.configuration).mount(options);
    }

    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @returns The database handle
     */
    static async open(): Promise<SqliteHandleResult>;
    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @param create Create the file when it is missing (default `true`; ignored when read-only).
     *
     * @returns The database handle
     */
    static async open(create: boolean | null): Promise<SqliteHandleResult>;
    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @param create Create the file when it is missing (default `true`; ignored when read-only).
     * @param options The remaining options (`path`, `readonly`).
     *
     * @returns The database handle
     */
    static async open(create: boolean | null, options?: Omit<SqliteOpenOptions, 'create'>): Promise<SqliteHandleResult>;
    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @param options A request to open a SQLite database.
     *
     * @returns The database handle
     */
    static async open(options: SqliteOpenOptions): Promise<SqliteHandleResult>;
    /**
     * Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
     *
     * @param options A request to open a SQLite database.
     *
     * @returns The database handle
     */
    static async open(...args: unknown[]): Promise<SqliteHandleResult> {
        const options: SqliteOpenOptions =
            args.length === 1 && isSqliteOpenOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SqliteOpenOptions)
            : args.length === 1
            ? ({ create: args[0] } as SqliteOpenOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), create: args[0] } as SqliteOpenOptions)
            : (() => {
                  throw new TypeError(`open: unsupported arguments`);
              })();
        return new SqliteAPI(this.configuration).open(options);
    }

    /**
     * Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statement.
     *
     * @returns The column names and rows
     */
    static async query(handle: number, sql: string): Promise<SqliteQueryResult>;
    /**
     * Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param sql The SQL statement.
     * @param options The remaining options (`params`).
     *
     * @returns The column names and rows
     */
    static async query(handle: number, sql: string, options?: Omit<SqliteStatementOptions, 'handle' | 'sql'>): Promise<SqliteQueryResult>;
    /**
     * Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param options One SQL statement and its parameters.
     *
     * @returns The column names and rows
     */
    static async query(options: SqliteStatementOptions): Promise<SqliteQueryResult>;
    /**
     * Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
     *
     * @param options One SQL statement and its parameters.
     *
     * @returns The column names and rows
     */
    static async query(...args: unknown[]): Promise<SqliteQueryResult> {
        const options: SqliteStatementOptions =
            args.length === 1 && isSqliteStatementOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ handle: args[0], sql: args[1] } as SqliteStatementOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), handle: args[0], sql: args[1] } as SqliteStatementOptions)
            : (() => {
                  throw new TypeError(`query: unsupported arguments`);
              })();
        return new SqliteAPI(this.configuration).query(options);
    }

    /**
     * Restore the built-in defaults (`osbtk.db`, the `osbtk_files` table with `path`, `is_dir`, `data` and `modified` columns, no schema version).
     *
     * @returns The built-in defaults
     */
    static async resetDefaults(): Promise<SqliteDefaults> {
        return new SqliteAPI(this.configuration).resetDefaults();
    }

    /**
     * Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.
     *
     * @param handle The database handle from `Sqlite.open`.
     *
     * @returns Whether the database was written
     */
    static async save(handle: number): Promise<boolean>;
    /**
     * Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.
     *
     * @param options A request naming an open database.
     *
     * @returns Whether the database was written
     */
    static async save(options: SqliteHandleOptions): Promise<boolean>;
    /**
     * Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.
     *
     * @param options A request naming an open database.
     *
     * @returns Whether the database was written
     */
    static async save(...args: unknown[]): Promise<boolean> {
        const options: SqliteHandleOptions =
            args.length === 1 && isSqliteHandleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ handle: args[0] } as SqliteHandleOptions)
            : (() => {
                  throw new TypeError(`save: unsupported arguments`);
              })();
        return (await new SqliteAPI(this.configuration).save(options)).value;
    }

    /**
     * Return the serialized bytes of a database (the content of a `.db` file).
     *
     * @param handle The database handle from `Sqlite.open`.
     *
     * @returns The database file bytes
     */
    static async serialize(handle: number): Promise<IoReadResult>;
    /**
     * Return the serialized bytes of a database (the content of a `.db` file).
     *
     * @param options A request naming an open database.
     *
     * @returns The database file bytes
     */
    static async serialize(options: SqliteHandleOptions): Promise<IoReadResult>;
    /**
     * Return the serialized bytes of a database (the content of a `.db` file).
     *
     * @param options A request naming an open database.
     *
     * @returns The database file bytes
     */
    static async serialize(...args: unknown[]): Promise<IoReadResult> {
        const options: SqliteHandleOptions =
            args.length === 1 && isSqliteHandleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ handle: args[0] } as SqliteHandleOptions)
            : (() => {
                  throw new TypeError(`serialize: unsupported arguments`);
              })();
        return new SqliteAPI(this.configuration).serialize(options);
    }

    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @returns The defaults after the change
     */
    static async setDefaults(): Promise<SqliteDefaults>;
    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @param columns The file table's column names; only the given ones change.
     *
     * @returns The defaults after the change
     */
    static async setDefaults(columns: SqliteFileColumns | null): Promise<SqliteDefaults>;
    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @param columns The file table's column names; only the given ones change.
     * @param options The remaining options (`path`, `table`, `userVersion`).
     *
     * @returns The defaults after the change
     */
    static async setDefaults(columns: SqliteFileColumns | null, options?: Omit<SqliteSetDefaultsOptions, 'columns'>): Promise<SqliteDefaults>;
    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @param options A `Sqlite.setDefaults` request: only the given fields change.
     *
     * @returns The defaults after the change
     */
    static async setDefaults(options: SqliteSetDefaultsOptions): Promise<SqliteDefaults>;
    /**
     * Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
     *
     * @param options A `Sqlite.setDefaults` request: only the given fields change.
     *
     * @returns The defaults after the change
     */
    static async setDefaults(...args: unknown[]): Promise<SqliteDefaults> {
        const options: SqliteSetDefaultsOptions =
            args.length === 1 && isSqliteSetDefaultsOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SqliteSetDefaultsOptions)
            : args.length === 1
            ? ({ columns: args[0] } as SqliteSetDefaultsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), columns: args[0] } as SqliteSetDefaultsOptions)
            : (() => {
                  throw new TypeError(`setDefaults: unsupported arguments`);
              })();
        return new SqliteAPI(this.configuration).setDefaults(options);
    }

    /**
     * Set a database's schema version (`PRAGMA user_version`).
     *
     * @param handle The database handle from `Sqlite.open`.
     * @param version The schema version (`PRAGMA user_version`).
     *
     * @returns The schema version was set
     */
    static async setUserVersion(handle: number, version: number): Promise<void>;
    /**
     * Set a database's schema version (`PRAGMA user_version`).
     *
     * @param options A request to set a database's schema version.
     *
     * @returns The schema version was set
     */
    static async setUserVersion(options: SqliteUserVersionOptions): Promise<void>;
    /**
     * Set a database's schema version (`PRAGMA user_version`).
     *
     * @param options A request to set a database's schema version.
     *
     * @returns The schema version was set
     */
    static async setUserVersion(...args: unknown[]): Promise<void> {
        const options: SqliteUserVersionOptions =
            args.length === 1 && isSqliteUserVersionOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ handle: args[0], version: args[1] } as SqliteUserVersionOptions)
            : (() => {
                  throw new TypeError(`setUserVersion: unsupported arguments`);
              })();
        await new SqliteAPI(this.configuration).setUserVersion(options);
    }

    /**
     * Return the `IO` operations to the file system below the mounted database.
     *
     * @returns The database was unmounted
     */
    static async unmount(): Promise<void> {
        await new SqliteAPI(this.configuration).unmount();
    }

    /**
     * Return a database's schema version (`PRAGMA user_version`), for migrations.
     *
     * @param handle The database handle from `Sqlite.open`.
     *
     * @returns The schema version
     */
    static async userVersion(handle: number): Promise<number>;
    /**
     * Return a database's schema version (`PRAGMA user_version`), for migrations.
     *
     * @param options A request naming an open database.
     *
     * @returns The schema version
     */
    static async userVersion(options: SqliteHandleOptions): Promise<number>;
    /**
     * Return a database's schema version (`PRAGMA user_version`), for migrations.
     *
     * @param options A request naming an open database.
     *
     * @returns The schema version
     */
    static async userVersion(...args: unknown[]): Promise<number> {
        const options: SqliteHandleOptions =
            args.length === 1 && isSqliteHandleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ handle: args[0] } as SqliteHandleOptions)
            : (() => {
                  throw new TypeError(`userVersion: unsupported arguments`);
              })();
        return (await new SqliteAPI(this.configuration).userVersion(options)).value;
    }

    /**
     * Return the bundled SQLite library version.
     *
     * @returns The SQLite version
     */
    static async version(): Promise<string> {
        return (await new SqliteAPI(this.configuration).version()).value;
    }
}
