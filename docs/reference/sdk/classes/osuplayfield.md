---
title: OsuPlayfield
outline: [2]
---

# OsuPlayfield

A library class: its methods are called on the class itself.

| Method                                                          | Summary                                                                                                                                   |
| --------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| [getCentre](#getCentre)                                         | Return the storyboard centre (320, 240).                                                                                                  |
| [getHitobjectStackingOffset](#getHitobjectStackingOffset)       | Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size). |
| [getObjectRadius](#getObjectRadius)                             | Return the base osu! hit-object radius before circle-size scaling (64).                                                                   |
| [getPlayfieldCentre](#getPlayfieldCentre)                       | Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).                                                       |
| [getSize](#getSize)                                             | Return the osu! playfield (editor grid) size in osu! pixels (512x384).                                                                    |
| [getStoryboardBounds](#getStoryboardBounds)                     | Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).                                                     |
| [getStoryboardOffset](#getStoryboardOffset)                     | Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).                                             |
| [getStoryboardSize](#getStoryboardSize)                         | Return the compact storyboard canvas size used for playfield conversion (640x480).                                                        |
| [getStoryboardWidescreenBounds](#getStoryboardWidescreenBounds) | Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).                                               |
| [getStoryboardWidescreenSize](#getStoryboardWidescreenSize)     | Return the widescreen storyboard canvas size (854x480).                                                                                   |

## getCentre {#getCentre}

Return the storyboard centre (320, 240).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getCentre();
```

```ts [WebAssembly]
const result = OsuPlayfield.getCentre();
```

```csharp [C#]
var result = OsuPlayfield.GetCentre();
```

```java [Java]
var result = OsuPlayfield.getCentre();
```

```python [Python]
result = OsuPlayfield.get_centre()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetCentre(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_centre()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_centre();
```

:::

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The storyboard centre (320, 240)

## getHitobjectStackingOffset {#getHitobjectStackingOffset}

Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getHitobjectStackingOffset();
```

```ts [WebAssembly]
const result = OsuPlayfield.getHitobjectStackingOffset();
```

```csharp [C#]
var result = OsuPlayfield.GetHitobjectStackingOffset();
```

```java [Java]
var result = OsuPlayfield.getHitobjectStackingOffset();
```

```python [Python]
result = OsuPlayfield.get_hitobject_stacking_offset()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetHitobjectStackingOffset(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_hitobject_stacking_offset()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_hitobject_stacking_offset();
```

:::

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The base hit-object stacking offset (6.4)

## getObjectRadius {#getObjectRadius}

Return the base osu! hit-object radius before circle-size scaling (64).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getObjectRadius();
```

```ts [WebAssembly]
const result = OsuPlayfield.getObjectRadius();
```

```csharp [C#]
var result = OsuPlayfield.GetObjectRadius();
```

```java [Java]
var result = OsuPlayfield.getObjectRadius();
```

```python [Python]
result = OsuPlayfield.get_object_radius()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetObjectRadius(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_object_radius()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_object_radius();
```

:::

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The base hit-object radius (64)

## getPlayfieldCentre {#getPlayfieldCentre}

Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getPlayfieldCentre();
```

```ts [WebAssembly]
const result = OsuPlayfield.getPlayfieldCentre();
```

```csharp [C#]
var result = OsuPlayfield.GetPlayfieldCentre();
```

```java [Java]
var result = OsuPlayfield.getPlayfieldCentre();
```

```python [Python]
result = OsuPlayfield.get_playfield_centre()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetPlayfieldCentre(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_playfield_centre()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_playfield_centre();
```

:::

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The osu! playfield centre in playfield coordinates (256, 192)

## getSize {#getSize}

Return the osu! playfield (editor grid) size in osu! pixels (512x384).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getSize();
```

```ts [WebAssembly]
const result = OsuPlayfield.getSize();
```

```csharp [C#]
var result = OsuPlayfield.GetSize();
```

```java [Java]
var result = OsuPlayfield.getSize();
```

```python [Python]
result = OsuPlayfield.get_size()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetSize(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_size()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_size();
```

:::

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The osu! playfield size (512x384)

## getStoryboardBounds {#getStoryboardBounds}

Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getStoryboardBounds();
```

```ts [WebAssembly]
const result = OsuPlayfield.getStoryboardBounds();
```

```csharp [C#]
var result = OsuPlayfield.GetStoryboardBounds();
```

```java [Java]
var result = OsuPlayfield.getStoryboardBounds();
```

```python [Python]
result = OsuPlayfield.get_storyboard_bounds()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetStoryboardBounds(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_storyboard_bounds()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_storyboard_bounds();
```

:::

**Returns** [Box2](/reference/sdk/models/b#Box2): The compact storyboard bounds

## getStoryboardOffset {#getStoryboardOffset}

Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getStoryboardOffset();
```

```ts [WebAssembly]
const result = OsuPlayfield.getStoryboardOffset();
```

```csharp [C#]
var result = OsuPlayfield.GetStoryboardOffset();
```

```java [Java]
var result = OsuPlayfield.getStoryboardOffset();
```

```python [Python]
result = OsuPlayfield.get_storyboard_offset()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetStoryboardOffset(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_storyboard_offset()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_storyboard_offset();
```

:::

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The playfield-to-storyboard offset (64, 56)

## getStoryboardSize {#getStoryboardSize}

Return the compact storyboard canvas size used for playfield conversion (640x480).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getStoryboardSize();
```

```ts [WebAssembly]
const result = OsuPlayfield.getStoryboardSize();
```

```csharp [C#]
var result = OsuPlayfield.GetStoryboardSize();
```

```java [Java]
var result = OsuPlayfield.getStoryboardSize();
```

```python [Python]
result = OsuPlayfield.get_storyboard_size()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetStoryboardSize(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_storyboard_size()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_storyboard_size();
```

:::

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The compact storyboard size (640x480)

## getStoryboardWidescreenBounds {#getStoryboardWidescreenBounds}

Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getStoryboardWidescreenBounds();
```

```ts [WebAssembly]
const result = OsuPlayfield.getStoryboardWidescreenBounds();
```

```csharp [C#]
var result = OsuPlayfield.GetStoryboardWidescreenBounds();
```

```java [Java]
var result = OsuPlayfield.getStoryboardWidescreenBounds();
```

```python [Python]
result = OsuPlayfield.get_storyboard_widescreen_bounds()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetStoryboardWidescreenBounds(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_storyboard_widescreen_bounds()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_storyboard_widescreen_bounds();
```

:::

**Returns** [Box2](/reference/sdk/models/b#Box2): The widescreen storyboard bounds

## getStoryboardWidescreenSize {#getStoryboardWidescreenSize}

Return the widescreen storyboard canvas size (854x480).

::: code-group

```ts [TypeScript]
const result = await OsuPlayfield.getStoryboardWidescreenSize();
```

```ts [WebAssembly]
const result = OsuPlayfield.getStoryboardWidescreenSize();
```

```csharp [C#]
var result = OsuPlayfield.GetStoryboardWidescreenSize();
```

```java [Java]
var result = OsuPlayfield.getStoryboardWidescreenSize();
```

```python [Python]
result = OsuPlayfield.get_storyboard_widescreen_size()
```

```go [Go]
result, _, err := client.OsuPlayfield.GetStoryboardWidescreenSize(ctx)
```

```rust [Rust]
let result = OsuPlayfield::get_storyboard_widescreen_size()?;
```

```cpp [C++]
auto result = OsuPlayfield::get_storyboard_widescreen_size();
```

:::

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The widescreen storyboard size (854x480)
