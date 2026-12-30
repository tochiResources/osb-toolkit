---
title: EffectLayer2d
outline: [2]
---

# EffectLayer2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Layer2d](/reference/sdk/classes/layer2d).

| Method                          | Summary                                                                                                                                  |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| [addEffect](#addEffect)         | Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children. |
| [addEffects](#addEffects)       | Add several effects to a 2D effect layer and return its effects.                                                                         |
| [getEffect](#getEffect)         | Look up one effect on a 2D effect layer by index.                                                                                        |
| [getEffects](#getEffects)       | Read the effects attached to a 2D effect layer.                                                                                          |
| [removeEffect](#removeEffect)   | Remove one effect from a 2D effect layer by index and return the removed effect.                                                         |
| [removeEffects](#removeEffects) | Remove several effects from a 2D effect layer by index and return the removed effects.                                                   |

## addEffect {#addEffect}

Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.

::: code-group

```ts [TypeScript]
const result = effectLayer2d.addEffect(effect);
const result = effectLayer2d.addEffect(effect, options);
```

```ts [WebAssembly]
const result = effectLayer2d.addEffect(options);
```

```csharp [C#]
var result = effectLayer2d.AddEffect(effect);
var result = effectLayer2d.AddEffect(effect, options);
```

```java [Java]
var result = effectLayer2d.addEffect(effect);
var result = effectLayer2d.addEffect(effect, options);
```

```python [Python]
result = effect_layer2d.add_effect(effect)
result = effect_layer2d.add_effect(effect, options)
```

```go [Go]
result, _, err := effectLayer2d.AddEffect(ctx, options.EffectLayer2dAddOptions{Effect: effect})
```

```rust [Rust]
let result = effect_layer2d.add_effect(EffectLayer2dAddOptions::new(effect))?;
```

```cpp [C++]
auto result = effect_layer2d.add_effect(effect);
auto result = effect_layer2d.add_effect(effect, options);
```

:::

**Parameters** (the fields of `EffectLayer2dAddOptions`)

| Name                                                                            | Type                                       | Required | Description                                         |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------------------------------- |
| `effect` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effect` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)   | yes      | The effect to add.                                  |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer` \| `null`                        |          | An optional insertion index (appends when omitted). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value.                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.

## addEffects {#addEffects}

Add several effects to a 2D effect layer and return its effects.

::: code-group

```ts [TypeScript]
const result = effectLayer2d.addEffects(effects);
```

```ts [WebAssembly]
const result = effectLayer2d.addEffects(options);
```

```csharp [C#]
var result = effectLayer2d.AddEffects(effects);
```

```java [Java]
var result = effectLayer2d.addEffects(effects);
```

```python [Python]
result = effect_layer2d.add_effects(effects)
```

```go [Go]
result, _, err := effectLayer2d.AddEffects(ctx, options.EffectLayer2dAddEffectsOptions{Effects: effects})
```

```rust [Rust]
let result = effect_layer2d.add_effects(EffectLayer2dAddEffectsOptions::new(effects))?;
```

```cpp [C++]
auto result = effect_layer2d.add_effects(effects);
```

:::

**Parameters** (the fields of `EffectLayer2dAddEffectsOptions`)

| Name                                                                              | Type                                       | Required | Description             |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)[] | yes      | The effects to add.     |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value. |

**Returns** [EffectsResult](/reference/sdk/models/e#EffectsResult): Add several effects to a 2D effect layer and return its effects.

## getEffect {#getEffect}

Look up one effect on a 2D effect layer by index.

::: code-group

```ts [TypeScript]
const result = effectLayer2d.getEffect(index);
```

```ts [WebAssembly]
const result = effectLayer2d.getEffect(options);
```

```csharp [C#]
var result = effectLayer2d.GetEffect(index);
```

```java [Java]
var result = effectLayer2d.getEffect(index);
```

```python [Python]
result = effect_layer2d.get_effect(index)
```

```go [Go]
result, _, err := effectLayer2d.GetEffect(ctx, options.EffectLayer2dGetOptions{Index: index})
```

```rust [Rust]
let result = effect_layer2d.get_effect(EffectLayer2dGetOptions::new(index))?;
```

```cpp [C++]
auto result = effect_layer2d.get_effect(index);
```

:::

**Parameters** (the fields of `EffectLayer2dGetOptions`)

| Name                                                                          | Type                                       | Required | Description                  |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer`                                  | yes      | The effect index to look up. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value.      |

**Returns** [Effect](/reference/sdk/models/e#Effect): Look up one effect on a 2D effect layer by index.

## getEffects {#getEffects}

Read the effects attached to a 2D effect layer.

::: code-group

```ts [TypeScript]
const result = effectLayer2d.getEffects();
```

```ts [WebAssembly]
const result = effectLayer2d.getEffects();
```

```csharp [C#]
var result = effectLayer2d.GetEffects();
```

```java [Java]
var result = effectLayer2d.getEffects();
```

```python [Python]
result = effect_layer2d.get_effects()
```

```go [Go]
result, _, err := effectLayer2d.GetEffects(ctx)
```

```rust [Rust]
let result = effect_layer2d.get_effects()?;
```

```cpp [C++]
auto result = effect_layer2d.get_effects();
```

:::

**Parameters**

| Name                                                                          | Type                                       | Required | Description             |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value. |

**Returns** [EffectsResult](/reference/sdk/models/e#EffectsResult): Read the effects attached to a 2D effect layer.

## removeEffect {#removeEffect}

Remove one effect from a 2D effect layer by index and return the removed effect.

::: code-group

```ts [TypeScript]
const result = effectLayer2d.removeEffect(index);
```

```ts [WebAssembly]
const result = effectLayer2d.removeEffect(options);
```

```csharp [C#]
var result = effectLayer2d.RemoveEffect(index);
```

```java [Java]
var result = effectLayer2d.removeEffect(index);
```

```python [Python]
result = effect_layer2d.remove_effect(index)
```

```go [Go]
result, _, err := effectLayer2d.RemoveEffect(ctx, options.EffectLayer2dRemoveOptions{Index: index})
```

```rust [Rust]
let result = effect_layer2d.remove_effect(EffectLayer2dRemoveOptions::new(index))?;
```

```cpp [C++]
auto result = effect_layer2d.remove_effect(index);
```

:::

**Parameters** (the fields of `EffectLayer2dRemoveOptions`)

| Name                                                                          | Type                                       | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer`                                  | yes      | The effect index to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value.     |

**Returns** [Effect](/reference/sdk/models/e#Effect): Remove one effect from a 2D effect layer by index and return the removed effect.

## removeEffects {#removeEffects}

Remove several effects from a 2D effect layer by index and return the removed effects.

::: code-group

```ts [TypeScript]
const result = effectLayer2d.removeEffects(indexes);
```

```ts [WebAssembly]
const result = effectLayer2d.removeEffects(options);
```

```csharp [C#]
var result = effectLayer2d.RemoveEffects(indexes);
```

```java [Java]
var result = effectLayer2d.removeEffects(indexes);
```

```python [Python]
result = effect_layer2d.remove_effects(indexes)
```

```go [Go]
result, _, err := effectLayer2d.RemoveEffects(ctx, options.EffectLayer2dRemoveEffectsOptions{Indexes: indexes})
```

```rust [Rust]
let result = effect_layer2d.remove_effects(EffectLayer2dRemoveEffectsOptions::new(indexes))?;
```

```cpp [C++]
auto result = effect_layer2d.remove_effects(indexes);
```

:::

**Parameters** (the fields of `EffectLayer2dRemoveEffectsOptions`)

| Name                                                                              | Type                                       | Required | Description                   |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                | yes      | The effect indexes to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value.       |

**Returns** [EffectsResult](/reference/sdk/models/e#EffectsResult): Remove several effects from a 2D effect layer by index and return the removed effects.
