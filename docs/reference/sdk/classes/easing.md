---
title: Easing
outline: [2]
---

# Easing

A library class: its methods are called on the class itself.

| Method                            | Summary                                                                              |
| --------------------------------- | ------------------------------------------------------------------------------------ |
| [amplifyBezier](#amplifyBezier)   | Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.       |
| [amplifyEasing](#amplifyEasing)   | Strengthen or relax an easing curve toward linear while keeping its endpoints fixed. |
| [applyEasing](#applyEasing)       | Evaluate a named easing function at a normalized time in 0..1.                       |
| [bezierValue](#bezierValue)       | Evaluate a cubic-bezier easing curve at normalized time t.                           |
| [blendEasing](#blendEasing)       | Blend the outputs of two easing functions by an amount in 0..1.                      |
| [call](#call)                     | Dispatch a raw easing helper by name.                                                |
| [composeEasing](#composeEasing)   | Compose two easing functions as outer(inner(t)).                                     |
| [easingValue](#easingValue)       | Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.          |
| [mirrorEasing](#mirrorEasing)     | Mirror an easing about t = 0.5 while keeping the endpoints fixed.                    |
| [pingPongEasing](#pingPongEasing) | Run an easing forward over the first half and backward over the second.              |
| [remapEasing](#remapEasing)       | Evaluate a piecewise easing remap defined by segments.                               |
| [repeatEasing](#repeatEasing)     | Tile an easing function a number of times across normalized time.                    |
| [reverseEasing](#reverseEasing)   | Time-reverse an easing function while keeping the endpoints fixed.                   |
| [sampleBezier](#sampleBezier)     | Sample a cubic-bezier easing curve into a list of values.                            |
| [sampleEasing](#sampleEasing)     | Sample a named easing function into a list of evenly spaced values.                  |
| [staggerEasing](#staggerEasing)   | Return the stagger offset for an element index and step.                             |
| [stretchEasing](#stretchEasing)   | Evaluate an easing over a subrange by remapping normalized time before applying it.  |

## amplifyBezier {#amplifyBezier}

Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

::: code-group

```ts [TypeScript]
const result = await Easing.amplifyBezier(x1, y1, x2, y2, t);
const result = await Easing.amplifyBezier(x1, y1, x2, y2, t, options);
```

```ts [WebAssembly]
const result = Easing.amplifyBezier(options);
```

```csharp [C#]
var result = Easing.AmplifyBezier(x1, y1, x2, y2, t);
var result = Easing.AmplifyBezier(x1, y1, x2, y2, t, options);
```

```java [Java]
var result = Easing.amplifyBezier(x1, y1, x2, y2, t);
var result = Easing.amplifyBezier(x1, y1, x2, y2, t, options);
```

```python [Python]
result = Easing.amplify_bezier(x1, y1, x2, y2, t)
result = Easing.amplify_bezier(x1, y1, x2, y2, t, options)
```

```go [Go]
result, _, err := client.Easing.AmplifyBezier(ctx, options.EasingAmplifyBezierOptions{T: t, X1: x1, X2: x2, Y1: y1, Y2: y2})
```

```rust [Rust]
let result = Easing::amplify_bezier(EasingAmplifyBezierOptions::new(t, x1, x2, y1, y2))?;
```

```cpp [C++]
auto result = Easing::amplify_bezier(x1, y1, x2, y2, t);
auto result = Easing::amplify_bezier(x1, y1, x2, y2, t, options);
```

:::

**Parameters** (the fields of `EasingAmplifyBezierOptions`)

| Name                                                                            | Type               | Required | Description                             |
| ------------------------------------------------------------------------------- | ------------------ | -------- | --------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null` |          | The amplification amount (default `2`). |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`           | yes      | The normalized time.                    |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go)         | `number`           | yes      | The cubic-bezier x1 control point.      |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go)         | `number`           | yes      | The cubic-bezier x2 control point.      |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go)         | `number`           | yes      | The cubic-bezier y1 control point.      |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go)         | `number`           | yes      | The cubic-bezier y2 control point.      |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The amplified cubic-bezier easing value at `t`

## amplifyEasing {#amplifyEasing}

Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

::: code-group

```ts [TypeScript]
const result = await Easing.amplifyEasing(easing, t, amount);
```

```ts [WebAssembly]
const result = Easing.amplifyEasing(options);
```

```csharp [C#]
var result = Easing.AmplifyEasing(easing, t, amount);
```

```java [Java]
var result = Easing.amplifyEasing(easing, t, amount);
```

```python [Python]
result = Easing.amplify_easing(easing, t, amount)
```

```go [Go]
result, _, err := client.Easing.AmplifyEasing(ctx, options.EasingAmplifyEasingOptions{Amount: amount, Easing: easing, T: t})
```

```rust [Rust]
let result = Easing::amplify_easing(EasingAmplifyEasingOptions::new(amount, easing, t))?;
```

```cpp [C++]
auto result = Easing::amplify_easing(easing, t, amount);
```

:::

**Parameters** (the fields of `EasingAmplifyEasingOptions`)

| Name                                                                            | Type                                           | Required | Description               |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                       | yes      | The amplification amount. |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.      |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time.      |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The amplified easing value

## applyEasing {#applyEasing}

Evaluate a named easing function at a normalized time in 0..1.

::: code-group

```ts [TypeScript]
const result = await Easing.applyEasing(easing, t);
```

```ts [WebAssembly]
const result = Easing.applyEasing(options);
```

```csharp [C#]
var result = Easing.ApplyEasing(easing, t);
```

```java [Java]
var result = Easing.applyEasing(easing, t);
```

```python [Python]
result = Easing.apply_easing(easing, t)
```

```go [Go]
result, _, err := client.Easing.ApplyEasing(ctx, options.ApplyEasingOptions{Easing: easing, T: t})
```

```rust [Rust]
let result = Easing::apply_easing(ApplyEasingOptions::new(easing, t))?;
```

```cpp [C++]
auto result = Easing::apply_easing(easing, t);
```

:::

**Parameters** (the fields of `ApplyEasingOptions`)

| Name                                                                            | Type                                           | Required | Description                         |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.                |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time in `0.0..=1.0`. |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The eased value at `t`

## bezierValue {#bezierValue}

Evaluate a cubic-bezier easing curve at normalized time t.

::: code-group

```ts [TypeScript]
const result = await Easing.bezierValue(x1, y1, x2, y2, t);
```

```ts [WebAssembly]
const result = Easing.bezierValue(options);
```

```csharp [C#]
var result = Easing.BezierValue(x1, y1, x2, y2, t);
```

```java [Java]
var result = Easing.bezierValue(x1, y1, x2, y2, t);
```

```python [Python]
result = Easing.bezier_value(x1, y1, x2, y2, t)
```

```go [Go]
result, _, err := client.Easing.BezierValue(ctx, options.EasingBezierValueOptions{T: t, X1: x1, X2: x2, Y1: y1, Y2: y2})
```

```rust [Rust]
let result = Easing::bezier_value(EasingBezierValueOptions::new(t, x1, x2, y1, y2))?;
```

```cpp [C++]
auto result = Easing::bezier_value(x1, y1, x2, y2, t);
```

:::

**Parameters** (the fields of `EasingBezierValueOptions`)

| Name                                                                    | Type     | Required | Description                        |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------------------- |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)   | `number` | yes      | The normalized time.               |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go) | `number` | yes      | The cubic-bezier x1 control point. |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go) | `number` | yes      | The cubic-bezier x2 control point. |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go) | `number` | yes      | The cubic-bezier y1 control point. |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go) | `number` | yes      | The cubic-bezier y2 control point. |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The cubic-bezier easing value at `t`

## blendEasing {#blendEasing}

Blend the outputs of two easing functions by an amount in 0..1.

::: code-group

```ts [TypeScript]
const result = await Easing.blendEasing(a, b, t);
const result = await Easing.blendEasing(a, b, t, options);
```

```ts [WebAssembly]
const result = Easing.blendEasing(options);
```

```csharp [C#]
var result = Easing.BlendEasing(a, b, t);
var result = Easing.BlendEasing(a, b, t, options);
```

```java [Java]
var result = Easing.blendEasing(a, b, t);
var result = Easing.blendEasing(a, b, t, options);
```

```python [Python]
result = Easing.blend_easing(a, b, t)
result = Easing.blend_easing(a, b, t, options)
```

```go [Go]
result, _, err := client.Easing.BlendEasing(ctx, options.EasingBlendEasingOptions{A: a, B: b, T: t})
```

```rust [Rust]
let result = Easing::blend_easing(EasingBlendEasingOptions::new(a, b, t))?;
```

```cpp [C++]
auto result = Easing::blend_easing(a, b, t);
auto result = Easing::blend_easing(a, b, t, options);
```

:::

**Parameters** (the fields of `EasingBlendEasingOptions`)

| Name                                                                            | Type                                           | Required | Description                       |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go)           | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The first easing.                 |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null`                             |          | The blend amount (default `0.5`). |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go)           | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The second easing.                |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time.              |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The blended easing value

## call {#call}

Dispatch a raw easing helper by name.

::: code-group

```ts [TypeScript]
const result = await Easing.call(name);
const result = await Easing.call(name, input);
```

```ts [WebAssembly]
const result = Easing.call(options);
```

```csharp [C#]
var result = Easing.Call(name);
var result = Easing.Call(name, input);
```

```java [Java]
var result = Easing.call(name);
var result = Easing.call(name, input);
```

```python [Python]
result = Easing.call(name)
result = Easing.call(name, input)
```

```go [Go]
result, _, err := client.Easing.Call(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Easing::call(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Easing::call(name);
auto result = Easing::call(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [HelperResult](/reference/sdk/models/h#HelperResult): The scalar easing value or sample list returned by the invoked easing helper

## composeEasing {#composeEasing}

Compose two easing functions as outer(inner(t)).

::: code-group

```ts [TypeScript]
const result = await Easing.composeEasing(outer, inner, t);
```

```ts [WebAssembly]
const result = Easing.composeEasing(options);
```

```csharp [C#]
var result = Easing.ComposeEasing(outer, inner, t);
```

```java [Java]
var result = Easing.composeEasing(outer, inner, t);
```

```python [Python]
result = Easing.compose_easing(outer, inner, t)
```

```go [Go]
result, _, err := client.Easing.ComposeEasing(ctx, options.EasingComposeEasingOptions{Inner: inner, Outer: outer, T: t})
```

```rust [Rust]
let result = Easing::compose_easing(EasingComposeEasingOptions::new(inner, outer, t))?;
```

```cpp [C++]
auto result = Easing::compose_easing(outer, inner, t);
```

:::

**Parameters** (the fields of `EasingComposeEasingOptions`)

| Name                                                                          | Type                                           | Required | Description          |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `inner` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Inner` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The inner easing.    |
| `outer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Outer` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The outer easing.    |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)         | `number`                                       | yes      | The normalized time. |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The composed easing value

## easingValue {#easingValue}

Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

::: code-group

```ts [TypeScript]
const result = await Easing.easingValue(t);
const result = await Easing.easingValue(t, easing);
```

```ts [WebAssembly]
const result = Easing.easingValue(options);
```

```csharp [C#]
var result = Easing.EasingValue(t);
var result = Easing.EasingValue(t, easing);
```

```java [Java]
var result = Easing.easingValue(t);
var result = Easing.easingValue(t, easing);
```

```python [Python]
result = Easing.easing_value(t)
result = Easing.easing_value(t, easing)
```

```go [Go]
result, _, err := client.Easing.EasingValue(ctx, options.EasingValueOptions{T: t})
```

```rust [Rust]
let result = Easing::easing_value(EasingValueOptions::new(t))?;
```

```cpp [C++]
auto result = Easing::easing_value(t);
auto result = Easing::easing_value(t, easing);
```

:::

**Parameters** (the fields of `EasingValueOptions`)

| Name                                                                            | Type                                               | Required | Description                                       |
| ------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function or custom cubic-bezier curve. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                           | yes      | The normalized time in `0.0..=1.0`.               |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The eased value at `t` for the named or cubic-bezier easing

## mirrorEasing {#mirrorEasing}

Mirror an easing about t = 0.5 while keeping the endpoints fixed.

::: code-group

```ts [TypeScript]
const result = await Easing.mirrorEasing(easing, t);
```

```ts [WebAssembly]
const result = Easing.mirrorEasing(options);
```

```csharp [C#]
var result = Easing.MirrorEasing(easing, t);
```

```java [Java]
var result = Easing.mirrorEasing(easing, t);
```

```python [Python]
result = Easing.mirror_easing(easing, t)
```

```go [Go]
result, _, err := client.Easing.MirrorEasing(ctx, options.EasingMirrorEasingOptions{Easing: easing, T: t})
```

```rust [Rust]
let result = Easing::mirror_easing(EasingMirrorEasingOptions::new(easing, t))?;
```

```cpp [C++]
auto result = Easing::mirror_easing(easing, t);
```

:::

**Parameters** (the fields of `EasingMirrorEasingOptions`)

| Name                                                                            | Type                                           | Required | Description          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time. |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The mirrored easing value

## pingPongEasing {#pingPongEasing}

Run an easing forward over the first half and backward over the second.

::: code-group

```ts [TypeScript]
const result = await Easing.pingPongEasing(easing, t);
```

```ts [WebAssembly]
const result = Easing.pingPongEasing(options);
```

```csharp [C#]
var result = Easing.PingPongEasing(easing, t);
```

```java [Java]
var result = Easing.pingPongEasing(easing, t);
```

```python [Python]
result = Easing.ping_pong_easing(easing, t)
```

```go [Go]
result, _, err := client.Easing.PingPongEasing(ctx, options.EasingPingPongEasingOptions{Easing: easing, T: t})
```

```rust [Rust]
let result = Easing::ping_pong_easing(EasingPingPongEasingOptions::new(easing, t))?;
```

```cpp [C++]
auto result = Easing::ping_pong_easing(easing, t);
```

:::

**Parameters** (the fields of `EasingPingPongEasingOptions`)

| Name                                                                            | Type                                           | Required | Description          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time. |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The ping-ponged easing value

## remapEasing {#remapEasing}

Evaluate a piecewise easing remap defined by segments.

::: code-group

```ts [TypeScript]
const result = await Easing.remapEasing(segments, t);
```

```ts [WebAssembly]
const result = Easing.remapEasing(options);
```

```csharp [C#]
var result = Easing.RemapEasing(segments, t);
```

```java [Java]
var result = Easing.remapEasing(segments, t);
```

```python [Python]
result = Easing.remap_easing(segments, t)
```

```go [Go]
result, _, err := client.Easing.RemapEasing(ctx, options.EasingRemapEasingOptions{Segments: segments, T: t})
```

```rust [Rust]
let result = Easing::remap_easing(EasingRemapEasingOptions::new(segments, t))?;
```

```cpp [C++]
auto result = Easing::remap_easing(segments, t);
```

:::

**Parameters** (the fields of `EasingRemapEasingOptions`)

| Name                                                                                | Type                                                     | Required | Description                   |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------------------------- |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go) | [EasingSegment](/reference/sdk/models/e#EasingSegment)[] | yes      | The piecewise remap segments. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)               | `number`                                                 | yes      | The normalized time.          |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The remapped easing value

## repeatEasing {#repeatEasing}

Tile an easing function a number of times across normalized time.

::: code-group

```ts [TypeScript]
const result = await Easing.repeatEasing(easing, t);
const result = await Easing.repeatEasing(easing, t, options);
```

```ts [WebAssembly]
const result = Easing.repeatEasing(options);
```

```csharp [C#]
var result = Easing.RepeatEasing(easing, t);
var result = Easing.RepeatEasing(easing, t, options);
```

```java [Java]
var result = Easing.repeatEasing(easing, t);
var result = Easing.repeatEasing(easing, t, options);
```

```python [Python]
result = Easing.repeat_easing(easing, t)
result = Easing.repeat_easing(easing, t, options)
```

```go [Go]
result, _, err := client.Easing.RepeatEasing(ctx, options.EasingRepeatEasingOptions{Easing: easing, T: t})
```

```rust [Rust]
let result = Easing::repeat_easing(EasingRepeatEasingOptions::new(easing, t))?;
```

```cpp [C++]
auto result = Easing::repeat_easing(easing, t);
auto result = Easing::repeat_easing(easing, t, options);
```

:::

**Parameters** (the fields of `EasingRepeatEasingOptions`)

| Name                                                                            | Type                                           | Required | Description                     |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer` \| `null`                            |          | The repeat count (default `2`). |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.            |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time.            |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The repeated easing value

## reverseEasing {#reverseEasing}

Time-reverse an easing function while keeping the endpoints fixed.

::: code-group

```ts [TypeScript]
const result = await Easing.reverseEasing(easing, t);
```

```ts [WebAssembly]
const result = Easing.reverseEasing(options);
```

```csharp [C#]
var result = Easing.ReverseEasing(easing, t);
```

```java [Java]
var result = Easing.reverseEasing(easing, t);
```

```python [Python]
result = Easing.reverse_easing(easing, t)
```

```go [Go]
result, _, err := client.Easing.ReverseEasing(ctx, options.EasingReverseEasingOptions{Easing: easing, T: t})
```

```rust [Rust]
let result = Easing::reverse_easing(EasingReverseEasingOptions::new(easing, t))?;
```

```cpp [C++]
auto result = Easing::reverse_easing(easing, t);
```

:::

**Parameters** (the fields of `EasingReverseEasingOptions`)

| Name                                                                            | Type                                           | Required | Description          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time. |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The time-reversed easing value

## sampleBezier {#sampleBezier}

Sample a cubic-bezier easing curve into a list of values.

::: code-group

```ts [TypeScript]
const result = await Easing.sampleBezier(x1, y1, x2, y2);
const result = await Easing.sampleBezier(x1, y1, x2, y2, options);
```

```ts [WebAssembly]
const result = Easing.sampleBezier(options);
```

```csharp [C#]
var result = Easing.SampleBezier(x1, y1, x2, y2);
var result = Easing.SampleBezier(x1, y1, x2, y2, options);
```

```java [Java]
var result = Easing.sampleBezier(x1, y1, x2, y2);
var result = Easing.sampleBezier(x1, y1, x2, y2, options);
```

```python [Python]
result = Easing.sample_bezier(x1, y1, x2, y2)
result = Easing.sample_bezier(x1, y1, x2, y2, options)
```

```go [Go]
result, _, err := client.Easing.SampleBezier(ctx, options.EasingSampleBezierOptions{X1: x1, X2: x2, Y1: y1, Y2: y2})
```

```rust [Rust]
let result = Easing::sample_bezier(EasingSampleBezierOptions::new(x1, x2, y1, y2))?;
```

```cpp [C++]
auto result = Easing::sample_bezier(x1, y1, x2, y2);
auto result = Easing::sample_bezier(x1, y1, x2, y2, options);
```

:::

**Parameters** (the fields of `EasingSampleBezierOptions`)

| Name                                                                          | Type                | Required | Description                        |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go) | `integer` \| `null` |          | The sample count (default `8`).    |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go)       | `number`            | yes      | The cubic-bezier x1 control point. |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go)       | `number`            | yes      | The cubic-bezier x2 control point. |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go)       | `number`            | yes      | The cubic-bezier y1 control point. |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go)       | `number`            | yes      | The cubic-bezier y2 control point. |

**Returns** [NumberListResult](/reference/sdk/models/n#NumberListResult): The evenly spaced cubic-bezier samples

## sampleEasing {#sampleEasing}

Sample a named easing function into a list of evenly spaced values.

::: code-group

```ts [TypeScript]
const result = await Easing.sampleEasing(easing);
const result = await Easing.sampleEasing(easing, options);
```

```ts [WebAssembly]
const result = Easing.sampleEasing(options);
```

```csharp [C#]
var result = Easing.SampleEasing(easing);
var result = Easing.SampleEasing(easing, options);
```

```java [Java]
var result = Easing.sampleEasing(easing);
var result = Easing.sampleEasing(easing, options);
```

```python [Python]
result = Easing.sample_easing(easing)
result = Easing.sample_easing(easing, options)
```

```go [Go]
result, _, err := client.Easing.SampleEasing(ctx, options.EasingSampleEasingOptions{Easing: easing})
```

```rust [Rust]
let result = Easing::sample_easing(EasingSampleEasingOptions::new(easing))?;
```

```cpp [C++]
auto result = Easing::sample_easing(easing);
auto result = Easing::sample_easing(easing, options);
```

:::

**Parameters** (the fields of `EasingSampleEasingOptions`)

| Name                                                                            | Type                                           | Required | Description                     |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer` \| `null`                            |          | The sample count (default `8`). |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.            |

**Returns** [NumberListResult](/reference/sdk/models/n#NumberListResult): The evenly spaced easing samples

## staggerEasing {#staggerEasing}

Return the stagger offset for an element index and step.

::: code-group

```ts [TypeScript]
const result = await Easing.staggerEasing(index, step);
```

```ts [WebAssembly]
const result = Easing.staggerEasing(options);
```

```csharp [C#]
var result = Easing.StaggerEasing(index, step);
```

```java [Java]
var result = Easing.staggerEasing(index, step);
```

```python [Python]
result = Easing.stagger_easing(index, step)
```

```go [Go]
result, _, err := client.Easing.StaggerEasing(ctx, options.EasingStaggerEasingOptions{Index: index, Step: step})
```

```rust [Rust]
let result = Easing::stagger_easing(EasingStaggerEasingOptions::new(index, step))?;
```

```cpp [C++]
auto result = Easing::stagger_easing(index, step);
```

:::

**Parameters** (the fields of `EasingStaggerEasingOptions`)

| Name                                                                          | Type      | Required | Description        |
| ----------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The stagger index. |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)   | `number`  | yes      | The stagger step.  |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The stagger offset in milliseconds

## stretchEasing {#stretchEasing}

Evaluate an easing over a subrange by remapping normalized time before applying it.

::: code-group

```ts [TypeScript]
const result = await Easing.stretchEasing(easing, t, from, to);
```

```ts [WebAssembly]
const result = Easing.stretchEasing(options);
```

```csharp [C#]
var result = Easing.StretchEasing(easing, t, from, to);
```

```java [Java]
var result = Easing.stretchEasing(easing, t, from, to);
```

```python [Python]
result = Easing.stretch_easing(easing, t, from, to)
```

```go [Go]
result, _, err := client.Easing.StretchEasing(ctx, options.EasingStretchEasingOptions{Easing: easing, From: from, T: t, To: to})
```

```rust [Rust]
let result = Easing::stretch_easing(EasingStretchEasingOptions::new(easing, from, t, to))?;
```

```cpp [C++]
auto result = Easing::stretch_easing(easing, t, from, to);
```

:::

**Parameters** (the fields of `EasingStretchEasingOptions`)

| Name                                                                            | Type                                           | Required | Description            |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ---------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.   |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)     | `number`                                       | yes      | The remap range start. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time.   |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)         | `number`                                       | yes      | The remap range end.   |

**Returns** [EasingResult](/reference/sdk/models/e#EasingResult): The eased value over the remapped subrange
