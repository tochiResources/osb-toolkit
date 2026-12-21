---
title: ControlPoint
outline: [2]
---

# ControlPoint

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                      | Summary                                                                       |
| --------------------------- | ----------------------------------------------------------------------------- |
| [bpm](#bpm)                 | Return the control point's effective beats per minute.                        |
| [configure](#configure)     | Update the control point runtime value's fields and return it.                |
| [isInherited](#isInherited) | Return whether the control point is inherited rather than a red timing point. |

## bpm {#bpm}

Return the control point's effective beats per minute.

::: code-group

```ts [TypeScript]
const result = await controlPoint.bpm();
```

```ts [WebAssembly]
const result = controlPoint.bpm();
```

```csharp [C#]
var result = controlPoint.Bpm();
```

```java [Java]
var result = controlPoint.bpm();
```

```python [Python]
result = control_point.bpm()
```

```go [Go]
result, _, err := controlPoint.Bpm(ctx)
```

```rust [Rust]
let result = control_point.bpm()?;
```

```cpp [C++]
auto result = control_point.bpm();
```

:::

**Parameters**

| Name                                                                                                           | Type                                                 | Required | Description                                     |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------- |
| `controlPoint` (TypeScript, WebAssembly, Java, Python) · `ControlPoint` (C#, Go) · `control_point` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint) | yes      | The control point whose properties are queried. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The BPM for the control point

## configure {#configure}

Update the control point runtime value's fields and return it.

::: code-group

```ts [TypeScript]
const result = await controlPoint.configure();
```

```ts [WebAssembly]
const result = controlPoint.configure();
```

```csharp [C#]
var result = controlPoint.Configure();
```

```java [Java]
var result = controlPoint.configure();
```

```python [Python]
result = control_point.configure()
```

```go [Go]
result, _, err := controlPoint.Configure(ctx)
```

```rust [Rust]
let result = control_point.configure()?;
```

```cpp [C++]
auto result = control_point.configure();
```

:::

**Parameters**

| Name                                                                                                           | Type                                                           | Required | Description                             |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | --------------------------------------- |
| `controlPoint` (TypeScript, WebAssembly, Java, Python) · `ControlPoint` (C#, Go) · `control_point` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint) \| `null` |          | The control point to update.            |
| `isKiai` (TypeScript, WebAssembly, Java, Python) · `IsKiai` (C#, Go) · `is_kiai` (Rust, C++)                   | `boolean` \| `null`                                            |          | Whether kiai time is active.            |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number` \| `null`                                             |          | The point's start time in milliseconds. |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                                | `number` \| `null`                                             |          | The default sample volume.              |

**Returns** [ControlPoint](/reference/sdk/models/c#ControlPoint): Update the control point runtime value's fields and return it.

## isInherited {#isInherited}

Return whether the control point is inherited rather than a red timing point.

::: code-group

```ts [TypeScript]
const result = await controlPoint.isInherited();
```

```ts [WebAssembly]
const result = controlPoint.isInherited();
```

```csharp [C#]
var result = controlPoint.IsInherited();
```

```java [Java]
var result = controlPoint.isInherited();
```

```python [Python]
result = control_point.is_inherited()
```

```go [Go]
result, _, err := controlPoint.IsInherited(ctx)
```

```rust [Rust]
let result = control_point.is_inherited()?;
```

```cpp [C++]
auto result = control_point.is_inherited();
```

:::

**Parameters**

| Name                                                                                                           | Type                                                 | Required | Description                                     |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------- |
| `controlPoint` (TypeScript, WebAssembly, Java, Python) · `ControlPoint` (C#, Go) · `control_point` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint) | yes      | The control point whose properties are queried. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the control point is inherited
