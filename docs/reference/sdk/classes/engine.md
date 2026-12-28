---
title: Engine
outline: [2]
---

# Engine

A library class: its methods are called on the class itself.

| Method                              | Summary                                                                                                                                                                                                                                               |
| ----------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [configureMemory](#configureMemory) | Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value. |
| [memoryUsage](#memoryUsage)         | Report what the toolkit holds in memory: cached bytes and entries, the reserved WASM linear memory (WASM only), open stateful handles and the current memory limits.                                                                                  |
| [releaseMemory](#releaseMemory)     | Drop the toolkit's in-memory caches now (disk caches are kept).                                                                                                                                                                                       |
| [version](#version)                 | Return the native osbTK engine version string.                                                                                                                                                                                                        |

## configureMemory {#configureMemory}

Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.

::: code-group

```ts [TypeScript]
const result = Engine.configureMemory();
const result = Engine.configureMemory(cacheBytes);
const result = Engine.configureMemory(cacheBytes, options);
```

```ts [WebAssembly]
const result = Engine.configureMemory(options);
```

```csharp [C#]
var result = Engine.ConfigureMemory();
var result = Engine.ConfigureMemory(cacheBytes);
var result = Engine.ConfigureMemory(cacheBytes, options);
```

```java [Java]
var result = Engine.configureMemory();
var result = Engine.configureMemory(cacheBytes);
var result = Engine.configureMemory(cacheBytes, options);
```

```python [Python]
result = Engine.configure_memory()
result = Engine.configure_memory(cacheBytes)
result = Engine.configure_memory(cacheBytes, options)
```

```go [Go]
result, _, err := client.Engine.ConfigureMemory(ctx, options.EngineConfigureMemoryOptions{})
```

```rust [Rust]
let result = Engine::configure_memory(EngineConfigureMemoryOptions::default())?;
```

```cpp [C++]
auto result = Engine::configure_memory();
auto result = Engine::configure_memory(cache_bytes);
auto result = Engine::configure_memory(cache_bytes, options);
```

:::

**Parameters** (the fields of `EngineConfigureMemoryOptions`)

| Name                                                                                                               | Type                | Required | Description                                                                           |
| ------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ------------------------------------------------------------------------------------- |
| `cacheBytes` (TypeScript, WebAssembly, Java, Python) · `CacheBytes` (C#, Go) · `cache_bytes` (Rust, C++)           | `integer` \| `null` |          | The most bytes the in-memory caches keep (`0` disables them).                         |
| `recycleBytes` (TypeScript, WebAssembly, Java, Python) · `RecycleBytes` (C#, Go) · `recycle_bytes` (Rust, C++)     | `integer` \| `null` |          | Release memory once an idle runtime retains at least this many bytes (`0` = never).   |
| `recycleIdleMs` (TypeScript, WebAssembly, Java, Python) · `RecycleIdleMs` (C#, Go) · `recycle_idle_ms` (Rust, C++) | `integer` \| `null` |          | How long the runtime must be idle before that release, in milliseconds (`0` = never). |

**Returns** [MemoryLimits](/reference/sdk/models/m#MemoryLimits): The effective limits

## memoryUsage {#memoryUsage}

Report what the toolkit holds in memory: cached bytes and entries, the reserved WASM linear memory (WASM only), open stateful handles and the current memory limits.

::: code-group

```ts [TypeScript]
const result = Engine.memoryUsage();
```

```ts [WebAssembly]
const result = Engine.memoryUsage();
```

```csharp [C#]
var result = Engine.MemoryUsage();
```

```java [Java]
var result = Engine.memoryUsage();
```

```python [Python]
result = Engine.memory_usage()
```

```go [Go]
result, _, err := client.Engine.MemoryUsage(ctx)
```

```rust [Rust]
let result = Engine::memory_usage()?;
```

```cpp [C++]
auto result = Engine::memory_usage();
```

:::

**Returns** [MemoryUsage](/reference/sdk/models/m#MemoryUsage): The memory usage

## releaseMemory {#releaseMemory}

Drop the toolkit's in-memory caches now (disk caches are kept).

::: code-group

```ts [TypeScript]
const result = Engine.releaseMemory();
```

```ts [WebAssembly]
const result = Engine.releaseMemory();
```

```csharp [C#]
var result = Engine.ReleaseMemory();
```

```java [Java]
var result = Engine.releaseMemory();
```

```python [Python]
result = Engine.release_memory()
```

```go [Go]
result, _, err := client.Engine.ReleaseMemory(ctx)
```

```rust [Rust]
let result = Engine::release_memory()?;
```

```cpp [C++]
auto result = Engine::release_memory();
```

:::

**Returns** [MemoryRelease](/reference/sdk/models/m#MemoryRelease): The released bytes

## version {#version}

Return the native osbTK engine version string.

::: code-group

```ts [TypeScript]
const result = Engine.version();
```

```ts [WebAssembly]
const result = Engine.version();
```

```csharp [C#]
var result = Engine.Version();
```

```java [Java]
var result = Engine.version();
```

```python [Python]
result = Engine.version()
```

```go [Go]
result, _, err := client.Engine.Version(ctx)
```

```rust [Rust]
let result = Engine::version()?;
```

```cpp [C++]
auto result = Engine::version();
```

:::

**Returns** [VersionResult](/reference/sdk/models/v#VersionResult): The runtime version
