---
title: Helpers
outline: [2]
---

# Helpers

A library class: its methods are called on the class itself.

| Method                  | Summary                                                                      |
| ----------------------- | ---------------------------------------------------------------------------- |
| [call](#call)           | Dispatch a shared motion-graphics helper by name with a raw input object.    |
| [commands](#commands)   | Dispatch a storyboard command helper such as select, shift or merge by name. |
| [keyframes](#keyframes) | Dispatch a keyframe channel helper such as flatten, scale or align by name.  |

## call {#call}

Dispatch a shared motion-graphics helper by name with a raw input object.

::: code-group

```ts [TypeScript]
const result = await Helpers.call(name);
const result = await Helpers.call(name, input);
```

```ts [WebAssembly]
const result = Helpers.call(options);
```

```csharp [C#]
var result = Helpers.Call(name);
var result = Helpers.Call(name, input);
```

```java [Java]
var result = Helpers.call(name);
var result = Helpers.call(name, input);
```

```python [Python]
result = Helpers.call(name)
result = Helpers.call(name, input)
```

```go [Go]
result, _, err := client.Helpers.Call(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Helpers::call(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Helpers::call(name);
auto result = Helpers::call(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [HelperResult](/reference/sdk/models/h#HelperResult): The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper

## commands {#commands}

Dispatch a storyboard command helper such as select, shift or merge by name.

::: code-group

```ts [TypeScript]
const result = await Helpers.commands(name);
const result = await Helpers.commands(name, input);
```

```ts [WebAssembly]
const result = Helpers.commands(options);
```

```csharp [C#]
var result = Helpers.Commands(name);
var result = Helpers.Commands(name, input);
```

```java [Java]
var result = Helpers.commands(name);
var result = Helpers.commands(name, input);
```

```python [Python]
result = Helpers.commands(name)
result = Helpers.commands(name, input)
```

```go [Go]
result, _, err := client.Helpers.Commands(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Helpers::commands(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Helpers::commands(name);
auto result = Helpers::commands(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The transformed command list

## keyframes {#keyframes}

Dispatch a keyframe channel helper such as flatten, scale or align by name.

::: code-group

```ts [TypeScript]
const result = await Helpers.keyframes(name);
const result = await Helpers.keyframes(name, input);
```

```ts [WebAssembly]
const result = Helpers.keyframes(options);
```

```csharp [C#]
var result = Helpers.Keyframes(name);
var result = Helpers.Keyframes(name, input);
```

```java [Java]
var result = Helpers.keyframes(name);
var result = Helpers.keyframes(name, input);
```

```python [Python]
result = Helpers.keyframes(name)
result = Helpers.keyframes(name, input)
```

```go [Go]
result, _, err := client.Helpers.Keyframes(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Helpers::keyframes(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Helpers::keyframes(name);
auto result = Helpers::keyframes(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [HelperResult](/reference/sdk/models/h#HelperResult): The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
