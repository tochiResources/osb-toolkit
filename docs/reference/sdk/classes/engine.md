---
title: Engine
outline: [2]
---

# Engine

A library class: its methods are called on the class itself.

| Method              | Summary                                        |
| ------------------- | ---------------------------------------------- |
| [version](#version) | Return the native osbTK engine version string. |

## version {#version}

Return the native osbTK engine version string.

::: code-group

```ts [TypeScript]
const result = await Engine.version();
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
