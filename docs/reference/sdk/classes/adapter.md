---
title: Adapter
outline: [2]
---

# Adapter

A library class: its methods are called on the class itself.

| Method                    | Summary                                                                                                                    |
| ------------------------- | -------------------------------------------------------------------------------------------------------------------------- |
| [get](#get)               | Get an adapter by id.                                                                                                      |
| [list](#list)             | List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.  |
| [register](#register)     | Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced. |
| [unregister](#unregister) | Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.                               |

## get {#get}

Get an adapter by id.

::: code-group

```ts [TypeScript]
const result = await Adapter.get(id);
```

```ts [WebAssembly]
const result = Adapter.get(options);
```

```csharp [C#]
var result = Adapter.Get(id);
```

```java [Java]
var result = Adapter.get(id);
```

```python [Python]
result = Adapter.get(id)
```

```go [Go]
result, _, err := client.Adapter.Get(ctx, options.AdapterIdOptions{Id: id})
```

```rust [Rust]
let result = Adapter::get(AdapterIdOptions::new(id))?;
```

```cpp [C++]
auto result = Adapter::get(id);
```

:::

**Parameters** (the fields of `AdapterIdOptions`)

| Name                                                                    | Type     | Required | Description     |
| ----------------------------------------------------------------------- | -------- | -------- | --------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The adapter id. |

**Returns** [AdapterDescriptor](/reference/sdk/models/a#AdapterDescriptor): The adapter

## list {#list}

List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.

::: code-group

```ts [TypeScript]
const result = await Adapter.list();
```

```ts [WebAssembly]
const result = Adapter.list();
```

```csharp [C#]
var result = Adapter.List();
```

```java [Java]
var result = Adapter.list();
```

```python [Python]
result = Adapter.list()
```

```go [Go]
result, _, err := client.Adapter.List(ctx)
```

```rust [Rust]
let result = Adapter::list()?;
```

```cpp [C++]
auto result = Adapter::list();
```

:::

**Returns** [AdapterList](/reference/sdk/models/a#AdapterList): The adapters

## register {#register}

Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.

::: code-group

```ts [TypeScript]
const result = await Adapter.register(adapter);
```

```ts [WebAssembly]
const result = Adapter.register(options);
```

```csharp [C#]
var result = Adapter.Register(adapter);
```

```java [Java]
var result = Adapter.register(adapter);
```

```python [Python]
result = Adapter.register(adapter)
```

```go [Go]
result, _, err := client.Adapter.Register(ctx, options.AdapterRegisterOptions{Adapter: adapter})
```

```rust [Rust]
let result = Adapter::register(AdapterRegisterOptions::new(adapter))?;
```

```cpp [C++]
auto result = Adapter::register(adapter);
```

:::

**Parameters** (the fields of `AdapterRegisterOptions`)

| Name                                                                              | Type                                                           | Required | Description              |
| --------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ------------------------ |
| `adapter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Adapter` (C#, Go) | [AdapterDescriptor](/reference/sdk/models/a#AdapterDescriptor) | yes      | The adapter to register. |

**Returns** [AdapterDescriptor](/reference/sdk/models/a#AdapterDescriptor): The registered adapter

## unregister {#unregister}

Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.

::: code-group

```ts [TypeScript]
const result = await Adapter.unregister(id);
```

```ts [WebAssembly]
const result = Adapter.unregister(options);
```

```csharp [C#]
var result = Adapter.Unregister(id);
```

```java [Java]
var result = Adapter.unregister(id);
```

```python [Python]
result = Adapter.unregister(id)
```

```go [Go]
result, _, err := client.Adapter.Unregister(ctx, options.AdapterIdOptions{Id: id})
```

```rust [Rust]
let result = Adapter::unregister(AdapterIdOptions::new(id))?;
```

```cpp [C++]
auto result = Adapter::unregister(id);
```

:::

**Parameters** (the fields of `AdapterIdOptions`)

| Name                                                                    | Type     | Required | Description     |
| ----------------------------------------------------------------------- | -------- | -------- | --------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The adapter id. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether an adapter was removed
