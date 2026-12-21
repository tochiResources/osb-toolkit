---
title: StoryboardField
outline: [2]
---

# StoryboardField

A library class: its methods are called on the class itself.

| Method                                      | Summary                                                          |
| ------------------------------------------- | ---------------------------------------------------------------- |
| [getBoundsCompact](#getBoundsCompact)       | Return the compact storyboard bounds (0, 0) to (640, 480).       |
| [getBoundsWidescreen](#getBoundsWidescreen) | Return the widescreen storyboard bounds (-107, 0) to (747, 480). |
| [getSizeCompact](#getSizeCompact)           | Return the compact 4:3 storyboard canvas size (640x480).         |
| [getSizeWidescreen](#getSizeWidescreen)     | Return the widescreen 16:9 storyboard canvas size (854x480).     |

## getBoundsCompact {#getBoundsCompact}

Return the compact storyboard bounds (0, 0) to (640, 480).

::: code-group

```ts [TypeScript]
const result = await StoryboardField.getBoundsCompact();
```

```ts [WebAssembly]
const result = StoryboardField.getBoundsCompact();
```

```csharp [C#]
var result = StoryboardField.GetBoundsCompact();
```

```java [Java]
var result = StoryboardField.getBoundsCompact();
```

```python [Python]
result = StoryboardField.get_bounds_compact()
```

```go [Go]
result, _, err := client.StoryboardField.GetBoundsCompact(ctx)
```

```rust [Rust]
let result = StoryboardField::get_bounds_compact()?;
```

```cpp [C++]
auto result = StoryboardField::get_bounds_compact();
```

:::

**Returns** [Box2](/reference/sdk/models/b#Box2): The compact storyboard bounds

## getBoundsWidescreen {#getBoundsWidescreen}

Return the widescreen storyboard bounds (-107, 0) to (747, 480).

::: code-group

```ts [TypeScript]
const result = await StoryboardField.getBoundsWidescreen();
```

```ts [WebAssembly]
const result = StoryboardField.getBoundsWidescreen();
```

```csharp [C#]
var result = StoryboardField.GetBoundsWidescreen();
```

```java [Java]
var result = StoryboardField.getBoundsWidescreen();
```

```python [Python]
result = StoryboardField.get_bounds_widescreen()
```

```go [Go]
result, _, err := client.StoryboardField.GetBoundsWidescreen(ctx)
```

```rust [Rust]
let result = StoryboardField::get_bounds_widescreen()?;
```

```cpp [C++]
auto result = StoryboardField::get_bounds_widescreen();
```

:::

**Returns** [Box2](/reference/sdk/models/b#Box2): The widescreen storyboard bounds

## getSizeCompact {#getSizeCompact}

Return the compact 4:3 storyboard canvas size (640x480).

::: code-group

```ts [TypeScript]
const result = await StoryboardField.getSizeCompact();
```

```ts [WebAssembly]
const result = StoryboardField.getSizeCompact();
```

```csharp [C#]
var result = StoryboardField.GetSizeCompact();
```

```java [Java]
var result = StoryboardField.getSizeCompact();
```

```python [Python]
result = StoryboardField.get_size_compact()
```

```go [Go]
result, _, err := client.StoryboardField.GetSizeCompact(ctx)
```

```rust [Rust]
let result = StoryboardField::get_size_compact()?;
```

```cpp [C++]
auto result = StoryboardField::get_size_compact();
```

:::

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The compact storyboard size (640x480)

## getSizeWidescreen {#getSizeWidescreen}

Return the widescreen 16:9 storyboard canvas size (854x480).

::: code-group

```ts [TypeScript]
const result = await StoryboardField.getSizeWidescreen();
```

```ts [WebAssembly]
const result = StoryboardField.getSizeWidescreen();
```

```csharp [C#]
var result = StoryboardField.GetSizeWidescreen();
```

```java [Java]
var result = StoryboardField.getSizeWidescreen();
```

```python [Python]
result = StoryboardField.get_size_widescreen()
```

```go [Go]
result, _, err := client.StoryboardField.GetSizeWidescreen(ctx)
```

```rust [Rust]
let result = StoryboardField::get_size_widescreen()?;
```

```cpp [C++]
auto result = StoryboardField::get_size_widescreen();
```

:::

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The widescreen storyboard size (854x480)
