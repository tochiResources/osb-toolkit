---
title: Loop
outline: [2]
---

# Loop

A library class: its methods are called on the class itself.

| Method            | Summary                                                         |
| ----------------- | --------------------------------------------------------------- |
| [detect](#detect) | Detect a repeating loop period in a channel or sample sequence. |

## detect {#detect}

Detect a repeating loop period in a channel or sample sequence.

::: code-group

```ts [TypeScript]
const result = await Loop.detect(samples, minPeriod, maxPeriod, tolerance);
```

```ts [WebAssembly]
const result = Loop.detect(options);
```

```csharp [C#]
var result = Loop.Detect(samples, minPeriod, maxPeriod, tolerance);
```

```java [Java]
var result = Loop.detect(samples, minPeriod, maxPeriod, tolerance);
```

```python [Python]
result = Loop.detect(samples, minPeriod, maxPeriod, tolerance)
```

```go [Go]
result, _, err := client.Loop.Detect(ctx, options.LoopDetectOptions{MaxPeriod: maxPeriod, MinPeriod: minPeriod, Samples: samples, Tolerance: tolerance})
```

```rust [Rust]
let result = Loop::detect(LoopDetectOptions::new(max_period, min_period, samples, tolerance))?;
```

```cpp [C++]
auto result = Loop::detect(samples, min_period, max_period, tolerance);
```

:::

**Parameters** (the fields of `LoopDetectOptions`)

| Name                                                                                                  | Type                                               | Required | Description               |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------- |
| `maxPeriod` (TypeScript, WebAssembly, Java, Python) · `MaxPeriod` (C#, Go) · `max_period` (Rust, C++) | `number`                                           | yes      | Maximum candidate period. |
| `minPeriod` (TypeScript, WebAssembly, Java, Python) · `MinPeriod` (C#, Go) · `min_period` (Rust, C++) | `number`                                           | yes      | Minimum candidate period. |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)                     | [LoopSample](/reference/sdk/models/l#LoopSample)[] | yes      | The sampled signal.       |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                 | `number`                                           | yes      | Maximum allowed mismatch. |

**Returns** [LoopDetectResult](/reference/sdk/models/l#LoopDetectResult): The detected loop period, if any
