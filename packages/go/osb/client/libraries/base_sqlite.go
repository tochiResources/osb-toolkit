package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// sqliteBase is the stateless generated base client for Sqlite.
type sqliteBase struct{}

// api returns the generated Sqlite service bound to the shared stateless native bridge.
func (c sqliteBase) api() *osb.SqliteService {
	return osb.StatelessAPI().SqliteAPI
}

// Close: Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.
//
// ctx: The request context.
// options: A request naming an open database.
//
// returns: The database was closed
func (c sqliteBase) Close(ctx context.Context, options osbClient.SqliteHandleOptions) (*http.Response, error) {
	body := osb.NewSqliteHandleRequest(options.Handle)
	_, resp, err := c.api().Close(ctx).SqliteHandleRequest(*body).Execute()
	return resp, err
}

// Defaults: Return the settings the `Sqlite` operations use when a request leaves them out: the default database path, the file table and its columns, and the schema version stamped on new databases.
//
// ctx: The request context.
//
// returns: The current defaults
func (c sqliteBase) Defaults(ctx context.Context) (*osb.SqliteDefaults, *http.Response, error) {
	return c.api().Defaults(ctx).Execute()
}

// Execute: Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
//
// ctx: The request context.
// options: One SQL statement and its parameters.
//
// returns: What the statement changed
func (c sqliteBase) Execute(ctx context.Context, options osbClient.SqliteStatementOptions) (*osb.SqliteExecuteResult, *http.Response, error) {
	body := osb.NewSqliteStatementRequest(options.Handle, options.Sql)
	if options.Params != nil {
		body.SetParams(options.Params)
	}
	return c.api().Execute(ctx).SqliteStatementRequest(*body).Execute()
}

// ExecuteBatch: Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.
//
// ctx: The request context.
// options: Several `;`-separated statements without parameters.
//
// returns: The statements ran
func (c sqliteBase) ExecuteBatch(ctx context.Context, options osbClient.SqliteBatchOptions) (*http.Response, error) {
	body := osb.NewSqliteBatchRequest(options.Handle, options.Sql)
	_, resp, err := c.api().ExecuteBatch(ctx).SqliteBatchRequest(*body).Execute()
	return resp, err
}

// Migrate: Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.
//
// ctx: The request context.
// options: A request to migrate a database's schema.
//
// returns: What the run did
func (c sqliteBase) Migrate(ctx context.Context, options osbClient.SqliteMigrateOptions) (*osb.SqliteMigrateResult, *http.Response, error) {
	body := osb.NewSqliteMigrateRequest(options.Handle, options.Migrations)
	if options.TargetVersion != nil {
		body.SetTargetVersion(*options.TargetVersion)
	}
	return c.api().Migrate(ctx).SqliteMigrateRequest(*body).Execute()
}

// Mount: Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.
//
// ctx: The request context.
// options: A request to mount a database as the `IO` file system.
//
// returns: The database was mounted
func (c sqliteBase) Mount(ctx context.Context, options osbClient.SqliteMountOptions) (*http.Response, error) {
	body := osb.NewSqliteMountRequest(options.Handle)
	if options.Columns != nil {
		body.SetColumns(*options.Columns)
	}
	if options.Table != nil {
		body.SetTable(*options.Table)
	}
	_, resp, err := c.api().Mount(ctx).SqliteMountRequest(*body).Execute()
	return resp, err
}

// Open: Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.
//
// ctx: The request context.
// options: A request to open a SQLite database.
//
// returns: The database handle
func (c sqliteBase) Open(ctx context.Context, options osbClient.SqliteOpenOptions) (*osb.SqliteHandleResult, *http.Response, error) {
	body := osb.NewSqliteOpenRequest()
	if options.Create != nil {
		body.SetCreate(*options.Create)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.Readonly != nil {
		body.SetReadonly(*options.Readonly)
	}
	return c.api().Open(ctx).SqliteOpenRequest(*body).Execute()
}

// Query: Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.
//
// ctx: The request context.
// options: One SQL statement and its parameters.
//
// returns: The column names and rows
func (c sqliteBase) Query(ctx context.Context, options osbClient.SqliteStatementOptions) (*osb.SqliteQueryResult, *http.Response, error) {
	body := osb.NewSqliteStatementRequest(options.Handle, options.Sql)
	if options.Params != nil {
		body.SetParams(options.Params)
	}
	return c.api().Query(ctx).SqliteStatementRequest(*body).Execute()
}

// ResetDefaults: Restore the built-in defaults (`osbtk.db`, the `osbtk_files` table with `path`, `is_dir`, `data` and `modified` columns, no schema version).
//
// ctx: The request context.
//
// returns: The built-in defaults
func (c sqliteBase) ResetDefaults(ctx context.Context) (*osb.SqliteDefaults, *http.Response, error) {
	return c.api().ResetDefaults(ctx).Execute()
}

// Save: Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.
//
// ctx: The request context.
// options: A request naming an open database.
//
// returns: Whether the database was written
func (c sqliteBase) Save(ctx context.Context, options osbClient.SqliteHandleOptions) (bool, *http.Response, error) {
	body := osb.NewSqliteHandleRequest(options.Handle)
	value, resp, err := c.api().Save(ctx).SqliteHandleRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Serialize: Return the serialized bytes of a database (the content of a `.db` file).
//
// ctx: The request context.
// options: A request naming an open database.
//
// returns: The database file bytes
func (c sqliteBase) Serialize(ctx context.Context, options osbClient.SqliteHandleOptions) (*osb.IoReadResult, *http.Response, error) {
	body := osb.NewSqliteHandleRequest(options.Handle)
	return c.api().Serialize(ctx).SqliteHandleRequest(*body).Execute()
}

// SetDefaults: Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.
//
// ctx: The request context.
// options: A `Sqlite.setDefaults` request: only the given fields change.
//
// returns: The defaults after the change
func (c sqliteBase) SetDefaults(ctx context.Context, options osbClient.SqliteSetDefaultsOptions) (*osb.SqliteDefaults, *http.Response, error) {
	body := osb.NewSqliteSetDefaultsRequest()
	if options.Columns != nil {
		body.SetColumns(*options.Columns)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.Table != nil {
		body.SetTable(*options.Table)
	}
	if options.UserVersion != nil {
		body.SetUserVersion(*options.UserVersion)
	}
	return c.api().SetDefaults(ctx).SqliteSetDefaultsRequest(*body).Execute()
}

// SetUserVersion: Set a database's schema version (`PRAGMA user_version`).
//
// ctx: The request context.
// options: A request to set a database's schema version.
//
// returns: The schema version was set
func (c sqliteBase) SetUserVersion(ctx context.Context, options osbClient.SqliteUserVersionOptions) (*http.Response, error) {
	body := osb.NewSqliteUserVersionRequest(options.Handle, options.Version)
	_, resp, err := c.api().SetUserVersion(ctx).SqliteUserVersionRequest(*body).Execute()
	return resp, err
}

// Unmount: Return the `IO` operations to the file system below the mounted database.
//
// ctx: The request context.
//
// returns: The database was unmounted
func (c sqliteBase) Unmount(ctx context.Context) (*http.Response, error) {
	_, resp, err := c.api().Unmount(ctx).Execute()
	return resp, err
}

// UserVersion: Return a database's schema version (`PRAGMA user_version`), for migrations.
//
// ctx: The request context.
// options: A request naming an open database.
//
// returns: The schema version
func (c sqliteBase) UserVersion(ctx context.Context, options osbClient.SqliteHandleOptions) (float64, *http.Response, error) {
	body := osb.NewSqliteHandleRequest(options.Handle)
	value, resp, err := c.api().UserVersion(ctx).SqliteHandleRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Version: Return the bundled SQLite library version.
//
// ctx: The request context.
//
// returns: The SQLite version
func (c sqliteBase) Version(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api().Version(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
