---
title: Sqlite
outline: [2]
---

# Sqlite

A library class: its methods are called on the class itself.

| Method                            | Summary                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [close](#close)                   | Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| [defaults](#defaults)             | Return the settings the `Sqlite` operations use when a request leaves them out: the default database path, the file table and its columns, and the schema version stamped on new databases.                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| [execute](#execute)               | Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.                                                                                                                                                                                                                                                                                                                                                                                                  |
| [executeBatch](#executeBatch)     | Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [migrate](#migrate)               | Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.                                                                                                                                                                                                                                                                                                                        |
| [mount](#mount)                   | Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.                                                                                                                                                                                                                                                                                                       |
| [open](#open)                     | Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB. |
| [query](#query)                   | Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [resetDefaults](#resetDefaults)   | Restore the built-in defaults (`osbtk.db`, the `osbtk_files` table with `path`, `is_dir`, `data` and `modified` columns, no schema version).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [save](#save)                     | Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [serialize](#serialize)           | Return the serialized bytes of a database (the content of a `.db` file).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| [setDefaults](#setDefaults)       | Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| [setUserVersion](#setUserVersion) | Set a database's schema version (`PRAGMA user_version`).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| [unmount](#unmount)               | Return the `IO` operations to the file system below the mounted database.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| [userVersion](#userVersion)       | Return a database's schema version (`PRAGMA user_version`), for migrations.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| [version](#version)               | Return the bundled SQLite library version.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

## close {#close}

Save (see `Sqlite.save`) and close a database; a mounted database is unmounted first.

::: code-group

```ts [TypeScript]
const result = await Sqlite.close(handle);
```

```ts [WebAssembly]
const result = Sqlite.close(options);
```

```csharp [C#]
var result = Sqlite.Close(handle);
```

```java [Java]
var result = Sqlite.close(handle);
```

```python [Python]
result = Sqlite.close(handle)
```

```go [Go]
result, _, err := client.Sqlite.Close(ctx, options.SqliteHandleOptions{Handle: handle})
```

```rust [Rust]
let result = Sqlite::close(SqliteHandleOptions::new(handle))?;
```

```cpp [C++]
auto result = Sqlite::close(handle);
```

:::

**Parameters** (the fields of `SqliteHandleOptions`)

| Name                                                                            | Type      | Required | Description                             |
| ------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The database was closed

## defaults {#defaults}

Return the settings the `Sqlite` operations use when a request leaves them out: the default database path, the file table and its columns, and the schema version stamped on new databases.

::: code-group

```ts [TypeScript]
const result = await Sqlite.defaults();
```

```ts [WebAssembly]
const result = Sqlite.defaults();
```

```csharp [C#]
var result = Sqlite.Defaults();
```

```java [Java]
var result = Sqlite.defaults();
```

```python [Python]
result = Sqlite.defaults()
```

```go [Go]
result, _, err := client.Sqlite.Defaults(ctx)
```

```rust [Rust]
let result = Sqlite::defaults()?;
```

```cpp [C++]
auto result = Sqlite::defaults();
```

:::

**Returns** [SqliteDefaults](/reference/sdk/models/s#SqliteDefaults): The current defaults

## execute {#execute}

Run one SQL statement with optional parameters and return the rows it changed and the last inserted rowid. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

::: code-group

```ts [TypeScript]
const result = await Sqlite.execute(handle, sql);
const result = await Sqlite.execute(handle, sql, options);
```

```ts [WebAssembly]
const result = Sqlite.execute(options);
```

```csharp [C#]
var result = Sqlite.Execute(handle, sql);
var result = Sqlite.Execute(handle, sql, options);
```

```java [Java]
var result = Sqlite.execute(handle, sql);
var result = Sqlite.execute(handle, sql, options);
```

```python [Python]
result = Sqlite.execute(handle, sql)
result = Sqlite.execute(handle, sql, options)
```

```go [Go]
result, _, err := client.Sqlite.Execute(ctx, options.SqliteStatementOptions{Handle: handle, Sql: sql})
```

```rust [Rust]
let result = Sqlite::execute(SqliteStatementOptions::new(handle, sql))?;
```

```cpp [C++]
auto result = Sqlite::execute(handle, sql);
auto result = Sqlite::execute(handle, sql, options);
```

:::

**Parameters** (the fields of `SqliteStatementOptions`)

| Name                                                                            | Type      | Required | Description                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`.                                                                                                                                                                                                                                                      |
| `params` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Params` (C#, Go) | `object`  |          | The parameters: an array for `?` placeholders, or an object for named ones (`:name`, `@name` or `$name`, with or without the prefix). Values are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text. |
| `sql` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sql` (C#, Go)       | `string`  | yes      | The SQL statement.                                                                                                                                                                                                                                                                           |

**Returns** [SqliteExecuteResult](/reference/sdk/models/s#SqliteExecuteResult): What the statement changed

## executeBatch {#executeBatch}

Run several `;`-separated SQL statements without parameters (schema setup, migrations). Never build this SQL from untrusted input: use `Sqlite.execute` with parameters for values.

::: code-group

```ts [TypeScript]
const result = await Sqlite.executeBatch(handle, sql);
```

```ts [WebAssembly]
const result = Sqlite.executeBatch(options);
```

```csharp [C#]
var result = Sqlite.ExecuteBatch(handle, sql);
```

```java [Java]
var result = Sqlite.executeBatch(handle, sql);
```

```python [Python]
result = Sqlite.execute_batch(handle, sql)
```

```go [Go]
result, _, err := client.Sqlite.ExecuteBatch(ctx, options.SqliteBatchOptions{Handle: handle, Sql: sql})
```

```rust [Rust]
let result = Sqlite::execute_batch(SqliteBatchOptions::new(handle, sql))?;
```

```cpp [C++]
auto result = Sqlite::execute_batch(handle, sql);
```

:::

**Parameters** (the fields of `SqliteBatchOptions`)

| Name                                                                            | Type      | Required | Description                             |
| ------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`. |
| `sql` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sql` (C#, Go)       | `string`  | yes      | The SQL statements.                     |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The statements ran

## migrate {#migrate}

Migrate a database's schema: run, in version order and in one transaction, every migration above its schema version (`PRAGMA user_version`) up to the target, stamping each version as it goes. A failing step rolls the whole run back. Fails when versions repeat or are below 1, or when the database is already newer than the target.

::: code-group

```ts [TypeScript]
const result = await Sqlite.migrate(handle, migrations);
const result = await Sqlite.migrate(handle, migrations, options);
```

```ts [WebAssembly]
const result = Sqlite.migrate(options);
```

```csharp [C#]
var result = Sqlite.Migrate(handle, migrations);
var result = Sqlite.Migrate(handle, migrations, options);
```

```java [Java]
var result = Sqlite.migrate(handle, migrations);
var result = Sqlite.migrate(handle, migrations, options);
```

```python [Python]
result = Sqlite.migrate(handle, migrations)
result = Sqlite.migrate(handle, migrations, options)
```

```go [Go]
result, _, err := client.Sqlite.Migrate(ctx, options.SqliteMigrateOptions{Handle: handle, Migrations: migrations})
```

```rust [Rust]
let result = Sqlite::migrate(SqliteMigrateOptions::new(handle, migrations))?;
```

```cpp [C++]
auto result = Sqlite::migrate(handle, migrations);
auto result = Sqlite::migrate(handle, migrations, options);
```

:::

**Parameters** (the fields of `SqliteMigrateOptions`)

| Name                                                                                                              | Type                                                         | Required | Description                                                                                                 |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go)                                   | `integer`                                                    | yes      | The database handle from `Sqlite.open`.                                                                     |
| `migrations` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Migrations` (C#, Go)                           | [SqliteMigration](/reference/sdk/models/s#SqliteMigration)[] | yes      | The migrations, in any order; those above the database's version and up to the target run in version order. |
| `targetVersion` (TypeScript, WebAssembly, Java, Python) · `TargetVersion` (C#, Go) · `target_version` (Rust, C++) | `integer` \| `null`                                          |          | The version to end at (default: the highest migration version).                                             |

**Returns** [SqliteMigrateResult](/reference/sdk/models/s#SqliteMigrateResult): What the run did

## mount {#mount}

Make a database the file system of every `IO` operation (and the project tools) on every thread: files and directories become rows of one of its tables (the default `osbtk_files` with `path`, `is_dir`, `data` and `modified` columns unless `table` and `columns` name others), so a whole project fits in one portable file. Replaces an earlier mount.

::: code-group

```ts [TypeScript]
const result = await Sqlite.mount(handle);
const result = await Sqlite.mount(handle, options);
```

```ts [WebAssembly]
const result = Sqlite.mount(options);
```

```csharp [C#]
var result = Sqlite.Mount(handle);
var result = Sqlite.Mount(handle, options);
```

```java [Java]
var result = Sqlite.mount(handle);
var result = Sqlite.mount(handle, options);
```

```python [Python]
result = Sqlite.mount(handle)
result = Sqlite.mount(handle, options)
```

```go [Go]
result, _, err := client.Sqlite.Mount(ctx, options.SqliteMountOptions{Handle: handle})
```

```rust [Rust]
let result = Sqlite::mount(SqliteMountOptions::new(handle))?;
```

```cpp [C++]
auto result = Sqlite::mount(handle);
auto result = Sqlite::mount(handle, options);
```

:::

**Parameters** (the fields of `SqliteMountOptions`)

| Name                                                                              | Type                                                                     | Required | Description                                                                                                                                                                                        |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go) | [SqliteFileColumns](/reference/sdk/models/s#SqliteFileColumns) \| `null` |          | The column names (each defaults to the configured default column).                                                                                                                                 |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go)   | `integer`                                                                | yes      | The database handle from `Sqlite.open`.                                                                                                                                                            |
| `table` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Table` (C#, Go)     | `string` \| `null`                                                       |          | The table that holds the files (default: the configured default table, `osbtk_files` unless changed; created when missing). ASCII letters, digits and `_`, not starting with a digit or `sqlite_`. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The database was mounted

## open {#open}

Open a SQLite database by path (`:memory:` for one that lives only in memory; without a path, the default path) and return its handle. A database this creates gets the default schema version, when one is set. On the native file system the file is opened directly and changes are written as they happen; in a WASM host, the memory filesystem context or a mounted database the file is read into memory and `Sqlite.save` or `Sqlite.close` writes it back. Every connection is locked down: defensive mode, an untrusted schema, no double-quoted string literals, no `ATTACH` (SQL cannot reach other files), no extensions, and SQL text up to 10 MiB.

::: code-group

```ts [TypeScript]
const result = await Sqlite.open();
const result = await Sqlite.open(create);
const result = await Sqlite.open(create, options);
```

```ts [WebAssembly]
const result = Sqlite.open(options);
```

```csharp [C#]
var result = Sqlite.Open();
var result = Sqlite.Open(create);
var result = Sqlite.Open(create, options);
```

```java [Java]
var result = Sqlite.open();
var result = Sqlite.open(create);
var result = Sqlite.open(create, options);
```

```python [Python]
result = Sqlite.open()
result = Sqlite.open(create)
result = Sqlite.open(create, options)
```

```go [Go]
result, _, err := client.Sqlite.Open(ctx, options.SqliteOpenOptions{})
```

```rust [Rust]
let result = Sqlite::open(SqliteOpenOptions::default())?;
```

```cpp [C++]
auto result = Sqlite::open();
auto result = Sqlite::open(create);
auto result = Sqlite::open(create, options);
```

:::

**Parameters** (the fields of `SqliteOpenOptions`)

| Name                                                                                | Type                | Required | Description                                                                                                                                                                 |
| ----------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `create` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Create` (C#, Go)     | `boolean` \| `null` |          | Create the file when it is missing (default `true`; ignored when read-only).                                                                                                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)         | `string` \| `null`  |          | The database file path, or `:memory:` for a database that lives only in memory (default: the configured default path, `osbtk.db` unless changed with `Sqlite.setDefaults`). |
| `readonly` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Readonly` (C#, Go) | `boolean` \| `null` |          | Open the database read-only (default `false`).                                                                                                                              |

**Returns** [SqliteHandleResult](/reference/sdk/models/s#SqliteHandleResult): The database handle

## query {#query}

Run one query with optional parameters and return its column names and every row. Pass values as `params` (bound, never spliced into the SQL) rather than building SQL strings; only one statement runs, so a value cannot add another.

::: code-group

```ts [TypeScript]
const result = await Sqlite.query(handle, sql);
const result = await Sqlite.query(handle, sql, options);
```

```ts [WebAssembly]
const result = Sqlite.query(options);
```

```csharp [C#]
var result = Sqlite.Query(handle, sql);
var result = Sqlite.Query(handle, sql, options);
```

```java [Java]
var result = Sqlite.query(handle, sql);
var result = Sqlite.query(handle, sql, options);
```

```python [Python]
result = Sqlite.query(handle, sql)
result = Sqlite.query(handle, sql, options)
```

```go [Go]
result, _, err := client.Sqlite.Query(ctx, options.SqliteStatementOptions{Handle: handle, Sql: sql})
```

```rust [Rust]
let result = Sqlite::query(SqliteStatementOptions::new(handle, sql))?;
```

```cpp [C++]
auto result = Sqlite::query(handle, sql);
auto result = Sqlite::query(handle, sql, options);
```

:::

**Parameters** (the fields of `SqliteStatementOptions`)

| Name                                                                            | Type      | Required | Description                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`.                                                                                                                                                                                                                                                      |
| `params` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Params` (C#, Go) | `object`  |          | The parameters: an array for `?` placeholders, or an object for named ones (`:name`, `@name` or `$name`, with or without the prefix). Values are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text. |
| `sql` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sql` (C#, Go)       | `string`  | yes      | The SQL statement.                                                                                                                                                                                                                                                                           |

**Returns** [SqliteQueryResult](/reference/sdk/models/s#SqliteQueryResult): The column names and rows

## resetDefaults {#resetDefaults}

Restore the built-in defaults (`osbtk.db`, the `osbtk_files` table with `path`, `is_dir`, `data` and `modified` columns, no schema version).

::: code-group

```ts [TypeScript]
const result = await Sqlite.resetDefaults();
```

```ts [WebAssembly]
const result = Sqlite.resetDefaults();
```

```csharp [C#]
var result = Sqlite.ResetDefaults();
```

```java [Java]
var result = Sqlite.resetDefaults();
```

```python [Python]
result = Sqlite.reset_defaults()
```

```go [Go]
result, _, err := client.Sqlite.ResetDefaults(ctx)
```

```rust [Rust]
let result = Sqlite::reset_defaults()?;
```

```cpp [C++]
auto result = Sqlite::reset_defaults();
```

:::

**Returns** [SqliteDefaults](/reference/sdk/models/s#SqliteDefaults): The built-in defaults

## save {#save}

Write an in-memory copy of a database file back to its path through the IO layer. Returns `false` for databases opened directly on the native file system (already saved) and `:memory:` databases.

::: code-group

```ts [TypeScript]
const result = await Sqlite.save(handle);
```

```ts [WebAssembly]
const result = Sqlite.save(options);
```

```csharp [C#]
var result = Sqlite.Save(handle);
```

```java [Java]
var result = Sqlite.save(handle);
```

```python [Python]
result = Sqlite.save(handle)
```

```go [Go]
result, _, err := client.Sqlite.Save(ctx, options.SqliteHandleOptions{Handle: handle})
```

```rust [Rust]
let result = Sqlite::save(SqliteHandleOptions::new(handle))?;
```

```cpp [C++]
auto result = Sqlite::save(handle);
```

:::

**Parameters** (the fields of `SqliteHandleOptions`)

| Name                                                                            | Type      | Required | Description                             |
| ------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the database was written

## serialize {#serialize}

Return the serialized bytes of a database (the content of a `.db` file).

::: code-group

```ts [TypeScript]
const result = await Sqlite.serialize(handle);
```

```ts [WebAssembly]
const result = Sqlite.serialize(options);
```

```csharp [C#]
var result = Sqlite.Serialize(handle);
```

```java [Java]
var result = Sqlite.serialize(handle);
```

```python [Python]
result = Sqlite.serialize(handle)
```

```go [Go]
result, _, err := client.Sqlite.Serialize(ctx, options.SqliteHandleOptions{Handle: handle})
```

```rust [Rust]
let result = Sqlite::serialize(SqliteHandleOptions::new(handle))?;
```

```cpp [C++]
auto result = Sqlite::serialize(handle);
```

:::

**Parameters** (the fields of `SqliteHandleOptions`)

| Name                                                                            | Type      | Required | Description                             |
| ------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`. |

**Returns** [IoReadResult](/reference/sdk/models/i#IoReadResult): The database file bytes

## setDefaults {#setDefaults}

Change the defaults for the whole process; only the given fields change. Names are checked like `Sqlite.mount` checks them.

::: code-group

```ts [TypeScript]
const result = await Sqlite.setDefaults();
const result = await Sqlite.setDefaults(columns);
const result = await Sqlite.setDefaults(columns, options);
```

```ts [WebAssembly]
const result = Sqlite.setDefaults(options);
```

```csharp [C#]
var result = Sqlite.SetDefaults();
var result = Sqlite.SetDefaults(columns);
var result = Sqlite.SetDefaults(columns, options);
```

```java [Java]
var result = Sqlite.setDefaults();
var result = Sqlite.setDefaults(columns);
var result = Sqlite.setDefaults(columns, options);
```

```python [Python]
result = Sqlite.set_defaults()
result = Sqlite.set_defaults(columns)
result = Sqlite.set_defaults(columns, options)
```

```go [Go]
result, _, err := client.Sqlite.SetDefaults(ctx, options.SqliteSetDefaultsOptions{})
```

```rust [Rust]
let result = Sqlite::set_defaults(SqliteSetDefaultsOptions::default())?;
```

```cpp [C++]
auto result = Sqlite::set_defaults();
auto result = Sqlite::set_defaults(columns);
auto result = Sqlite::set_defaults(columns, options);
```

:::

**Parameters** (the fields of `SqliteSetDefaultsOptions`)

| Name                                                                                                        | Type                                                                     | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go)                           | [SqliteFileColumns](/reference/sdk/models/s#SqliteFileColumns) \| `null` |          | The file table's column names; only the given ones change.                         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string` \| `null`                                                       |          | The database `Sqlite.open` uses when given no path.                                |
| `table` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Table` (C#, Go)                               | `string` \| `null`                                                       |          | The file table `Sqlite.mount` uses.                                                |
| `userVersion` (TypeScript, WebAssembly, Java, Python) · `UserVersion` (C#, Go) · `user_version` (Rust, C++) | `integer` \| `null`                                                      |          | The schema version stamped on databases `Sqlite.open` creates; `0` stamps nothing. |

**Returns** [SqliteDefaults](/reference/sdk/models/s#SqliteDefaults): The defaults after the change

## setUserVersion {#setUserVersion}

Set a database's schema version (`PRAGMA user_version`).

::: code-group

```ts [TypeScript]
const result = await Sqlite.setUserVersion(handle, version);
```

```ts [WebAssembly]
const result = Sqlite.setUserVersion(options);
```

```csharp [C#]
var result = Sqlite.SetUserVersion(handle, version);
```

```java [Java]
var result = Sqlite.setUserVersion(handle, version);
```

```python [Python]
result = Sqlite.set_user_version(handle, version)
```

```go [Go]
result, _, err := client.Sqlite.SetUserVersion(ctx, options.SqliteUserVersionOptions{Handle: handle, Version: version})
```

```rust [Rust]
let result = Sqlite::set_user_version(SqliteUserVersionOptions::new(handle, version))?;
```

```cpp [C++]
auto result = Sqlite::set_user_version(handle, version);
```

:::

**Parameters** (the fields of `SqliteUserVersionOptions`)

| Name                                                                              | Type      | Required | Description                                 |
| --------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go)   | `integer` | yes      | The database handle from `Sqlite.open`.     |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go) | `integer` | yes      | The schema version (`PRAGMA user_version`). |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The schema version was set

## unmount {#unmount}

Return the `IO` operations to the file system below the mounted database.

::: code-group

```ts [TypeScript]
const result = await Sqlite.unmount();
```

```ts [WebAssembly]
const result = Sqlite.unmount();
```

```csharp [C#]
var result = Sqlite.Unmount();
```

```java [Java]
var result = Sqlite.unmount();
```

```python [Python]
result = Sqlite.unmount()
```

```go [Go]
result, _, err := client.Sqlite.Unmount(ctx)
```

```rust [Rust]
let result = Sqlite::unmount()?;
```

```cpp [C++]
auto result = Sqlite::unmount();
```

:::

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The database was unmounted

## userVersion {#userVersion}

Return a database's schema version (`PRAGMA user_version`), for migrations.

::: code-group

```ts [TypeScript]
const result = await Sqlite.userVersion(handle);
```

```ts [WebAssembly]
const result = Sqlite.userVersion(options);
```

```csharp [C#]
var result = Sqlite.UserVersion(handle);
```

```java [Java]
var result = Sqlite.userVersion(handle);
```

```python [Python]
result = Sqlite.user_version(handle)
```

```go [Go]
result, _, err := client.Sqlite.UserVersion(ctx, options.SqliteHandleOptions{Handle: handle})
```

```rust [Rust]
let result = Sqlite::user_version(SqliteHandleOptions::new(handle))?;
```

```cpp [C++]
auto result = Sqlite::user_version(handle);
```

:::

**Parameters** (the fields of `SqliteHandleOptions`)

| Name                                                                            | Type      | Required | Description                             |
| ------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The schema version

## version {#version}

Return the bundled SQLite library version.

::: code-group

```ts [TypeScript]
const result = await Sqlite.version();
```

```ts [WebAssembly]
const result = Sqlite.version();
```

```csharp [C#]
var result = Sqlite.Version();
```

```java [Java]
var result = Sqlite.version();
```

```python [Python]
result = Sqlite.version()
```

```go [Go]
result, _, err := client.Sqlite.Version(ctx)
```

```rust [Rust]
let result = Sqlite::version()?;
```

```cpp [C++]
auto result = Sqlite::version();
```

:::

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The SQLite version
