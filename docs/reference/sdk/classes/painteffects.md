---
title: PaintEffects
outline: [2]
---

# PaintEffects

A library class: its methods are called on the class itself.

| Method                      | Summary                                                                                    |
| --------------------------- | ------------------------------------------------------------------------------------------ |
| [createPaint](#createPaint) | Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults. |

## createPaint {#createPaint}

Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PaintEffects.createPaint(onTransparent);
```

```ts [WebAssembly]
const result = PaintEffects.createPaint(options);
```

```csharp [C#]
var result = PaintEffects.CreatePaint(onTransparent);
```

```java [Java]
var result = PaintEffects.createPaint(onTransparent);
```

```python [Python]
result = PaintEffects.create_paint(onTransparent)
```

```go [Go]
result, _, err := client.PaintEffects.CreatePaint(ctx, options.CreatePaintOptions{})
```

```rust [Rust]
let result = PaintEffects::create_paint(CreatePaintOptions::default())?;
```

```cpp [C++]
auto result = PaintEffects::create_paint(on_transparent);
```

:::

**Parameters** (the fields of `CreatePaintOptions`)

| Name                                                                                                              | Type                | Required | Description           |
| ----------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------- |
| `onTransparent` (TypeScript, WebAssembly, Java, Python) · `OnTransparent` (C#, Go) · `on_transparent` (Rust, C++) | `boolean` \| `null` |          | Paint on Transparent. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
