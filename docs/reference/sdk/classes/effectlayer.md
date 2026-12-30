---
title: EffectLayer
outline: [2]
---

# EffectLayer

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Layer](/reference/sdk/classes/layer).

| Method                          | Summary                                                                                                                                                                   |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [addEffect](#addEffect)         | Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects. |
| [addEffects](#addEffects)       | Add several effects to an effect layer and return its effects.                                                                                                            |
| [getEffect](#getEffect)         | Look up one effect on an effect layer by index.                                                                                                                           |
| [getEffects](#getEffects)       | Read the effects attached to an effect layer.                                                                                                                             |
| [removeEffect](#removeEffect)   | Remove one effect from an effect layer by index and return the removed effect.                                                                                            |
| [removeEffects](#removeEffects) | Remove several effects from an effect layer by index and return the removed effects.                                                                                      |

## addEffect {#addEffect}

Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.

::: code-group

```ts [TypeScript]
const result = effectLayer.addEffect(effect);
const result = effectLayer.addEffect(effect, options);
```

```ts [WebAssembly]
const result = effectLayer.addEffect(options);
```

```csharp [C#]
var result = effectLayer.AddEffect(effect);
var result = effectLayer.AddEffect(effect, options);
```

```java [Java]
var result = effectLayer.addEffect(effect);
var result = effectLayer.addEffect(effect, options);
```

```python [Python]
result = effect_layer.add_effect(effect)
result = effect_layer.add_effect(effect, options)
```

```go [Go]
result, _, err := effectLayer.AddEffect(ctx, options.EffectLayerAddOptions{Effect: effect})
```

```rust [Rust]
let result = effect_layer.add_effect(EffectLayerAddOptions::new(effect))?;
```

```cpp [C++]
auto result = effect_layer.add_effect(effect);
auto result = effect_layer.add_effect(effect, options);
```

:::

**Parameters** (the fields of `EffectLayerAddOptions`)

| Name                                                                            | Type                                     | Required | Description                                         |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------------------------------------- |
| `effect` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effect` (C#, Go) | [Effect](/reference/sdk/models/e#Effect) | yes      | The effect to add.                                  |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer` \| `null`                      |          | An optional insertion index (appends when omitted). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer`                                |          | The target layer handle.                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.

## addEffects {#addEffects}

Add several effects to an effect layer and return its effects.

::: code-group

```ts [TypeScript]
const result = effectLayer.addEffects(effects);
```

```ts [WebAssembly]
const result = effectLayer.addEffects(options);
```

```csharp [C#]
var result = effectLayer.AddEffects(effects);
```

```java [Java]
var result = effectLayer.addEffects(effects);
```

```python [Python]
result = effect_layer.add_effects(effects)
```

```go [Go]
result, _, err := effectLayer.AddEffects(ctx, options.EffectLayerAddEffectsOptions{Effects: effects})
```

```rust [Rust]
let result = effect_layer.add_effects(EffectLayerAddEffectsOptions::new(effects))?;
```

```cpp [C++]
auto result = effect_layer.add_effects(effects);
```

:::

**Parameters** (the fields of `EffectLayerAddEffectsOptions`)

| Name                                                                              | Type                                       | Required | Description              |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)[] | yes      | The effects to add.      |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | `integer`                                  |          | The target layer handle. |

**Returns** [EffectsResult](/reference/sdk/models/e#EffectsResult): Add several effects to an effect layer and return its effects.

## getEffect {#getEffect}

Look up one effect on an effect layer by index.

::: code-group

```ts [TypeScript]
const result = effectLayer.getEffect(index);
```

```ts [WebAssembly]
const result = effectLayer.getEffect(options);
```

```csharp [C#]
var result = effectLayer.GetEffect(index);
```

```java [Java]
var result = effectLayer.getEffect(index);
```

```python [Python]
result = effect_layer.get_effect(index)
```

```go [Go]
result, _, err := effectLayer.GetEffect(ctx, options.EffectLayerGetOptions{Index: index})
```

```rust [Rust]
let result = effect_layer.get_effect(EffectLayerGetOptions::new(index))?;
```

```cpp [C++]
auto result = effect_layer.get_effect(index);
```

:::

**Parameters** (the fields of `EffectLayerGetOptions`)

| Name                                                                          | Type      | Required | Description                  |
| ----------------------------------------------------------------------------- | --------- | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The effect index to look up. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` |          | The target layer handle.     |

**Returns** [Effect](/reference/sdk/models/e#Effect): Look up one effect on an effect layer by index.

## getEffects {#getEffects}

Read the effects attached to an effect layer.

::: code-group

```ts [TypeScript]
const result = effectLayer.getEffects();
```

```ts [WebAssembly]
const result = effectLayer.getEffects();
```

```csharp [C#]
var result = effectLayer.GetEffects();
```

```java [Java]
var result = effectLayer.getEffects();
```

```python [Python]
result = effect_layer.get_effects()
```

```go [Go]
result, _, err := effectLayer.GetEffects(ctx)
```

```rust [Rust]
let result = effect_layer.get_effects()?;
```

```cpp [C++]
auto result = effect_layer.get_effects();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description              |
| ----------------------------------------------------------------------------- | --------- | -------- | ------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` |          | The target layer handle. |

**Returns** [EffectsResult](/reference/sdk/models/e#EffectsResult): Read the effects attached to an effect layer.

## removeEffect {#removeEffect}

Remove one effect from an effect layer by index and return the removed effect.

::: code-group

```ts [TypeScript]
const result = effectLayer.removeEffect(index);
```

```ts [WebAssembly]
const result = effectLayer.removeEffect(options);
```

```csharp [C#]
var result = effectLayer.RemoveEffect(index);
```

```java [Java]
var result = effectLayer.removeEffect(index);
```

```python [Python]
result = effect_layer.remove_effect(index)
```

```go [Go]
result, _, err := effectLayer.RemoveEffect(ctx, options.EffectLayerRemoveOptions{Index: index})
```

```rust [Rust]
let result = effect_layer.remove_effect(EffectLayerRemoveOptions::new(index))?;
```

```cpp [C++]
auto result = effect_layer.remove_effect(index);
```

:::

**Parameters** (the fields of `EffectLayerRemoveOptions`)

| Name                                                                          | Type      | Required | Description                 |
| ----------------------------------------------------------------------------- | --------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The effect index to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` |          | The target layer handle.    |

**Returns** [Effect](/reference/sdk/models/e#Effect): Remove one effect from an effect layer by index and return the removed effect.

## removeEffects {#removeEffects}

Remove several effects from an effect layer by index and return the removed effects.

::: code-group

```ts [TypeScript]
const result = effectLayer.removeEffects(indexes);
```

```ts [WebAssembly]
const result = effectLayer.removeEffects(options);
```

```csharp [C#]
var result = effectLayer.RemoveEffects(indexes);
```

```java [Java]
var result = effectLayer.removeEffects(indexes);
```

```python [Python]
result = effect_layer.remove_effects(indexes)
```

```go [Go]
result, _, err := effectLayer.RemoveEffects(ctx, options.EffectLayerRemoveEffectsOptions{Indexes: indexes})
```

```rust [Rust]
let result = effect_layer.remove_effects(EffectLayerRemoveEffectsOptions::new(indexes))?;
```

```cpp [C++]
auto result = effect_layer.remove_effects(indexes);
```

:::

**Parameters** (the fields of `EffectLayerRemoveEffectsOptions`)

| Name                                                                              | Type        | Required | Description                   |
| --------------------------------------------------------------------------------- | ----------- | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[] | yes      | The effect indexes to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | `integer`   |          | The target layer handle.      |

**Returns** [EffectsResult](/reference/sdk/models/e#EffectsResult): Remove several effects from an effect layer by index and return the removed effects.
