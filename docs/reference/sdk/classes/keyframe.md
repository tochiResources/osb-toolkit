---
title: Keyframe
outline: [2]
---

# Keyframe

A library class: its methods are called on the class itself.

| Method                                  | Summary                                                                                   |
| --------------------------------------- | ----------------------------------------------------------------------------------------- |
| [alignKeyframes](#alignKeyframes)       | Snap keyframe times to a beat grid with optional offset and subdivision.                  |
| [call](#call)                           | Dispatch a raw keyframe helper by name.                                                   |
| [easeKeyframes](#easeKeyframes)         | Re-ease keyframe spans by inserting intermediate samples for the requested easing.        |
| [flatten](#flatten)                     | Collapse a keyframe channel to a constant value using the chosen mode.                    |
| [loopKeyframes](#loopKeyframes)         | Repeat a keyframe channel several times, optionally ping-ponging copies.                  |
| [mergeKeyframes](#mergeKeyframes)       | Blend a second keyframe channel into the first by the requested amount.                   |
| [mirror](#mirror)                       | Reflect keyframe values about a pivot value.                                              |
| [offsetKeyframes](#offsetKeyframes)     | Offset keyframe values by a scalar delta or a delta channel.                              |
| [pulse](#pulse)                         | Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase. |
| [randomize](#randomize)                 | Add seeded jitter to keyframe values within the requested range and step.                 |
| [repeatKeyframes](#repeatKeyframes)     | Repeat a keyframe channel several times across a time span.                               |
| [resampleKeyframes](#resampleKeyframes) | Resample a keyframe channel to a fixed time step or sample count.                         |
| [reverseKeyframes](#reverseKeyframes)   | Reverse keyframe timing within a time range while preserving values.                      |
| [scaleKeyframes](#scaleKeyframes)       | Multiply keyframe values by a scaling factor.                                             |
| [scatter](#scatter)                     | Generate seeded scattered 3D points around a center with a spread.                        |
| [simplifyKeyframes](#simplifyKeyframes) | Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.         |
| [smoothKeyframes](#smoothKeyframes)     | Smooth keyframe values with a moving-average window.                                      |
| [stagger](#stagger)                     | Return the stagger offset for an element index and step.                                  |

## alignKeyframes {#alignKeyframes}

Snap keyframe times to a beat grid with optional offset and subdivision.

::: code-group

```ts [TypeScript]
const result = await Keyframe.alignKeyframes();
const result = await Keyframe.alignKeyframes(beat);
const result = await Keyframe.alignKeyframes(beat, options);
```

```ts [WebAssembly]
const result = Keyframe.alignKeyframes(options);
```

```csharp [C#]
var result = Keyframe.AlignKeyframes();
var result = Keyframe.AlignKeyframes(beat);
var result = Keyframe.AlignKeyframes(beat, options);
```

```java [Java]
var result = Keyframe.alignKeyframes();
var result = Keyframe.alignKeyframes(beat);
var result = Keyframe.alignKeyframes(beat, options);
```

```python [Python]
result = Keyframe.align_keyframes()
result = Keyframe.align_keyframes(beat)
result = Keyframe.align_keyframes(beat, options)
```

```go [Go]
result, _, err := client.Keyframe.AlignKeyframes(ctx, options.KeyframeAlignKeyframesOptions{})
```

```rust [Rust]
let result = Keyframe::align_keyframes(KeyframeAlignKeyframesOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::align_keyframes();
auto result = Keyframe::align_keyframes(beat);
auto result = Keyframe::align_keyframes(beat, options);
```

:::

**Parameters** (the fields of `KeyframeAlignKeyframesOptions`)

| Name                                                                                      | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `beat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beat` (C#, Go)               | `number` \| `null`                                                               |          | The alignment beat duration.                              |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)         | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)       | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)               | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)           | `number` \| `null`                                                               |          | The alignment offset.                                     |
| `subdivision` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Subdivision` (C#, Go) | `integer` \| `null`                                                              |          | The alignment subdivision.                                |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The aligned keyframe channel or command list

## call {#call}

Dispatch a raw keyframe helper by name.

::: code-group

```ts [TypeScript]
const result = await Keyframe.call(name);
const result = await Keyframe.call(name, input);
```

```ts [WebAssembly]
const result = Keyframe.call(options);
```

```csharp [C#]
var result = Keyframe.Call(name);
var result = Keyframe.Call(name, input);
```

```java [Java]
var result = Keyframe.call(name);
var result = Keyframe.call(name, input);
```

```python [Python]
result = Keyframe.call(name)
result = Keyframe.call(name, input)
```

```go [Go]
result, _, err := client.Keyframe.Call(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Keyframe::call(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Keyframe::call(name);
auto result = Keyframe::call(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [HelperResult](/reference/sdk/models/h#HelperResult): The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper

## easeKeyframes {#easeKeyframes}

Re-ease keyframe spans by inserting intermediate samples for the requested easing.

::: code-group

```ts [TypeScript]
const result = await Keyframe.easeKeyframes(easing);
const result = await Keyframe.easeKeyframes(easing, options);
```

```ts [WebAssembly]
const result = Keyframe.easeKeyframes(options);
```

```csharp [C#]
var result = Keyframe.EaseKeyframes(easing);
var result = Keyframe.EaseKeyframes(easing, options);
```

```java [Java]
var result = Keyframe.easeKeyframes(easing);
var result = Keyframe.easeKeyframes(easing, options);
```

```python [Python]
result = Keyframe.ease_keyframes(easing)
result = Keyframe.ease_keyframes(easing, options)
```

```go [Go]
result, _, err := client.Keyframe.EaseKeyframes(ctx, options.KeyframeEaseKeyframesOptions{Easing: easing})
```

```rust [Rust]
let result = Keyframe::ease_keyframes(KeyframeEaseKeyframesOptions::new(easing))?;
```

```cpp [C++]
auto result = Keyframe::ease_keyframes(easing);
auto result = Keyframe::ease_keyframes(easing, options);
```

:::

**Parameters** (the fields of `KeyframeEaseKeyframesOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)     | [EasingValue](/reference/sdk/models/e#EasingValue)                               | yes      | The easing function.                                      |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)   | `integer` \| `null`                                                              |          | The sample count.                                         |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The re-eased keyframe channel or command list

## flatten {#flatten}

Collapse a keyframe channel to a constant value using the chosen mode.

::: code-group

```ts [TypeScript]
const result = await Keyframe.flatten();
const result = await Keyframe.flatten(axis);
const result = await Keyframe.flatten(axis, options);
```

```ts [WebAssembly]
const result = Keyframe.flatten(options);
```

```csharp [C#]
var result = Keyframe.Flatten();
var result = Keyframe.Flatten(axis);
var result = Keyframe.Flatten(axis, options);
```

```java [Java]
var result = Keyframe.flatten();
var result = Keyframe.flatten(axis);
var result = Keyframe.flatten(axis, options);
```

```python [Python]
result = Keyframe.flatten()
result = Keyframe.flatten(axis)
result = Keyframe.flatten(axis, options)
```

```go [Go]
result, _, err := client.Keyframe.Flatten(ctx, options.KeyframeFlattenOptions{})
```

```rust [Rust]
let result = Keyframe::flatten(KeyframeFlattenOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::flatten();
auto result = Keyframe::flatten(axis);
auto result = Keyframe::flatten(axis, options);
```

:::

**Parameters** (the fields of `KeyframeFlattenOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)         | [ChannelAxis](/reference/sdk/models/c#ChannelAxis) \| `null`                     |          | The channel axis.                                         |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)         | [FlattenMode](/reference/sdk/models/f#FlattenMode) \| `null`                     |          | The flatten mode.                                         |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)       | `number` \| `null`                                                               |          | The constant value when `mode` is `value`.                |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The flattened keyframe channel or command list

## loopKeyframes {#loopKeyframes}

Repeat a keyframe channel several times, optionally ping-ponging copies.

::: code-group

```ts [TypeScript]
const result = await Keyframe.loopKeyframes();
const result = await Keyframe.loopKeyframes(channel);
const result = await Keyframe.loopKeyframes(channel, options);
```

```ts [WebAssembly]
const result = Keyframe.loopKeyframes(options);
```

```csharp [C#]
var result = Keyframe.LoopKeyframes();
var result = Keyframe.LoopKeyframes(channel);
var result = Keyframe.LoopKeyframes(channel, options);
```

```java [Java]
var result = Keyframe.loopKeyframes();
var result = Keyframe.loopKeyframes(channel);
var result = Keyframe.loopKeyframes(channel, options);
```

```python [Python]
result = Keyframe.loop_keyframes()
result = Keyframe.loop_keyframes(channel)
result = Keyframe.loop_keyframes(channel, options)
```

```go [Go]
result, _, err := client.Keyframe.LoopKeyframes(ctx, options.KeyframeLoopKeyframesOptions{})
```

```rust [Rust]
let result = Keyframe::loop_keyframes(KeyframeLoopKeyframesOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::loop_keyframes();
auto result = Keyframe::loop_keyframes(channel);
auto result = Keyframe::loop_keyframes(channel, options);
```

:::

**Parameters** (the fields of `KeyframeLoopKeyframesOptions`)

| Name                                                                                               | Type                                                                             | Required | Description                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                  | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                      | `integer` \| `null`                                                              |          | The repeat count.                                         |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                          | `number` \| `null`                                                               |          | The range end time.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `pingPong` (TypeScript, WebAssembly, Java, Python) · `PingPong` (C#, Go) · `ping_pong` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether repeats ping-pong.                                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                      | `number` \| `null`                                                               |          | The range start time.                                     |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The looped keyframe channel or command list

## mergeKeyframes {#mergeKeyframes}

Blend a second keyframe channel into the first by the requested amount.

::: code-group

```ts [TypeScript]
const result = await Keyframe.mergeKeyframes(other);
const result = await Keyframe.mergeKeyframes(other, options);
```

```ts [WebAssembly]
const result = Keyframe.mergeKeyframes(options);
```

```csharp [C#]
var result = Keyframe.MergeKeyframes(other);
var result = Keyframe.MergeKeyframes(other, options);
```

```java [Java]
var result = Keyframe.mergeKeyframes(other);
var result = Keyframe.mergeKeyframes(other, options);
```

```python [Python]
result = Keyframe.merge_keyframes(other)
result = Keyframe.merge_keyframes(other, options)
```

```go [Go]
result, _, err := client.Keyframe.MergeKeyframes(ctx, options.KeyframeMergeKeyframesOptions{Other: other})
```

```rust [Rust]
let result = Keyframe::merge_keyframes(KeyframeMergeKeyframesOptions::new(other))?;
```

```cpp [C++]
auto result = Keyframe::merge_keyframes(other);
auto result = Keyframe::merge_keyframes(other, options);
```

:::

**Parameters** (the fields of `KeyframeMergeKeyframesOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)     | `number` \| `null`                                                               |          | The merge amount.                                         |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)       | [Channel2d](/reference/sdk/models/c#Channel2d)                                   | yes      | The second keyframe channel.                              |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The merged keyframe channel or command list

## mirror {#mirror}

Reflect keyframe values about a pivot value.

::: code-group

```ts [TypeScript]
const result = await Keyframe.mirror();
const result = await Keyframe.mirror(axis);
const result = await Keyframe.mirror(axis, options);
```

```ts [WebAssembly]
const result = Keyframe.mirror(options);
```

```csharp [C#]
var result = Keyframe.Mirror();
var result = Keyframe.Mirror(axis);
var result = Keyframe.Mirror(axis, options);
```

```java [Java]
var result = Keyframe.mirror();
var result = Keyframe.mirror(axis);
var result = Keyframe.mirror(axis, options);
```

```python [Python]
result = Keyframe.mirror()
result = Keyframe.mirror(axis)
result = Keyframe.mirror(axis, options)
```

```go [Go]
result, _, err := client.Keyframe.Mirror(ctx, options.KeyframeMirrorOptions{})
```

```rust [Rust]
let result = Keyframe::mirror(KeyframeMirrorOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::mirror();
auto result = Keyframe::mirror(axis);
auto result = Keyframe::mirror(axis, options);
```

:::

**Parameters** (the fields of `KeyframeMirrorOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)         | [ChannelAxis](/reference/sdk/models/c#ChannelAxis) \| `null`                     |          | The channel axis.                                         |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)       | `number` \| `null`                                                               |          | The mirror pivot value.                                   |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The mirrored keyframe channel or command list

## offsetKeyframes {#offsetKeyframes}

Offset keyframe values by a scalar delta or a delta channel.

::: code-group

```ts [TypeScript]
const result = await Keyframe.offsetKeyframes();
const result = await Keyframe.offsetKeyframes(channel);
const result = await Keyframe.offsetKeyframes(channel, options);
```

```ts [WebAssembly]
const result = Keyframe.offsetKeyframes(options);
```

```csharp [C#]
var result = Keyframe.OffsetKeyframes();
var result = Keyframe.OffsetKeyframes(channel);
var result = Keyframe.OffsetKeyframes(channel, options);
```

```java [Java]
var result = Keyframe.offsetKeyframes();
var result = Keyframe.offsetKeyframes(channel);
var result = Keyframe.offsetKeyframes(channel, options);
```

```python [Python]
result = Keyframe.offset_keyframes()
result = Keyframe.offset_keyframes(channel)
result = Keyframe.offset_keyframes(channel, options)
```

```go [Go]
result, _, err := client.Keyframe.OffsetKeyframes(ctx, options.KeyframeOffsetKeyframesOptions{})
```

```rust [Rust]
let result = Keyframe::offset_keyframes(KeyframeOffsetKeyframesOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::offset_keyframes();
auto result = Keyframe::offset_keyframes(channel);
auto result = Keyframe::offset_keyframes(channel, options);
```

:::

**Parameters** (the fields of `KeyframeOffsetKeyframesOptions`)

| Name                                                                                                           | Type                                                                             | Required | Description                                               |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                              | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                            | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go)                                  | `number` \| `null`                                                               |          | The offset delta.                                         |
| `deltaChannel` (TypeScript, WebAssembly, Java, Python) · `DeltaChannel` (C#, Go) · `delta_channel` (Rust, C++) | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | A delta channel for offsetting.                           |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                                    | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The offset keyframe channel or command list

## pulse {#pulse}

Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

::: code-group

```ts [TypeScript]
const result = await Keyframe.pulse();
const result = await Keyframe.pulse(amplitude);
const result = await Keyframe.pulse(amplitude, options);
```

```ts [WebAssembly]
const result = Keyframe.pulse(options);
```

```csharp [C#]
var result = Keyframe.Pulse();
var result = Keyframe.Pulse(amplitude);
var result = Keyframe.Pulse(amplitude, options);
```

```java [Java]
var result = Keyframe.pulse();
var result = Keyframe.pulse(amplitude);
var result = Keyframe.pulse(amplitude, options);
```

```python [Python]
result = Keyframe.pulse()
result = Keyframe.pulse(amplitude)
result = Keyframe.pulse(amplitude, options)
```

```go [Go]
result, _, err := client.Keyframe.Pulse(ctx, options.KeyframePulseOptions{})
```

```rust [Rust]
let result = Keyframe::pulse(KeyframePulseOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::pulse();
auto result = Keyframe::pulse(amplitude);
auto result = Keyframe::pulse(amplitude, options);
```

:::

**Parameters** (the fields of `KeyframePulseOptions`)

| Name                                                                                  | Type               | Required | Description           |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | --------------------- |
| `amplitude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amplitude` (C#, Go) | `number` \| `null` |          | The pulse amplitude.  |
| `base` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Base` (C#, Go)           | `number` \| `null` |          | The pulse base value. |
| `duration` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Duration` (C#, Go)   | `number` \| `null` |          | The pulse duration.   |
| `frequency` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frequency` (C#, Go) | `number` \| `null` |          | The pulse frequency.  |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)         | `number` \| `null` |          | The pulse phase.      |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)           | `number` \| `null` |          | The sample step.      |

**Returns** [ChannelResult](/reference/sdk/models/c#ChannelResult): The generated pulse channel

## randomize {#randomize}

Add seeded jitter to keyframe values within the requested range and step.

::: code-group

```ts [TypeScript]
const result = await Keyframe.randomize();
const result = await Keyframe.randomize(axis);
const result = await Keyframe.randomize(axis, options);
```

```ts [WebAssembly]
const result = Keyframe.randomize(options);
```

```csharp [C#]
var result = Keyframe.Randomize();
var result = Keyframe.Randomize(axis);
var result = Keyframe.Randomize(axis, options);
```

```java [Java]
var result = Keyframe.randomize();
var result = Keyframe.randomize(axis);
var result = Keyframe.randomize(axis, options);
```

```python [Python]
result = Keyframe.randomize()
result = Keyframe.randomize(axis)
result = Keyframe.randomize(axis, options)
```

```go [Go]
result, _, err := client.Keyframe.Randomize(ctx, options.KeyframeRandomizeOptions{})
```

```rust [Rust]
let result = Keyframe::randomize(KeyframeRandomizeOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::randomize();
auto result = Keyframe::randomize(axis);
auto result = Keyframe::randomize(axis, options);
```

:::

**Parameters** (the fields of `KeyframeRandomizeOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)         | [ChannelAxis](/reference/sdk/models/c#ChannelAxis) \| `null`                     |          | The channel axis.                                         |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)           | `number` \| `null`                                                               |          | The randomization maximum.                                |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)           | `number` \| `null`                                                               |          | The randomization minimum.                                |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)         | `integer` \| `null`                                                              |          | The deterministic randomization seed.                     |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)         | `number` \| `null`                                                               |          | The sample step.                                          |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The randomized keyframe channel or command list

## repeatKeyframes {#repeatKeyframes}

Repeat a keyframe channel several times across a time span.

::: code-group

```ts [TypeScript]
const result = await Keyframe.repeatKeyframes();
const result = await Keyframe.repeatKeyframes(channel);
const result = await Keyframe.repeatKeyframes(channel, options);
```

```ts [WebAssembly]
const result = Keyframe.repeatKeyframes(options);
```

```csharp [C#]
var result = Keyframe.RepeatKeyframes();
var result = Keyframe.RepeatKeyframes(channel);
var result = Keyframe.RepeatKeyframes(channel, options);
```

```java [Java]
var result = Keyframe.repeatKeyframes();
var result = Keyframe.repeatKeyframes(channel);
var result = Keyframe.repeatKeyframes(channel, options);
```

```python [Python]
result = Keyframe.repeat_keyframes()
result = Keyframe.repeat_keyframes(channel)
result = Keyframe.repeat_keyframes(channel, options)
```

```go [Go]
result, _, err := client.Keyframe.RepeatKeyframes(ctx, options.KeyframeRepeatKeyframesOptions{})
```

```rust [Rust]
let result = Keyframe::repeat_keyframes(KeyframeRepeatKeyframesOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::repeat_keyframes();
auto result = Keyframe::repeat_keyframes(channel);
auto result = Keyframe::repeat_keyframes(channel, options);
```

:::

**Parameters** (the fields of `KeyframeRepeatKeyframesOptions`)

| Name                                                                                               | Type                                                                             | Required | Description                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                  | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                      | `integer` \| `null`                                                              |          | The repeat count.                                         |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                          | `number` \| `null`                                                               |          | The range end time.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `pingPong` (TypeScript, WebAssembly, Java, Python) · `PingPong` (C#, Go) · `ping_pong` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether repeats ping-pong.                                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                      | `number` \| `null`                                                               |          | The range start time.                                     |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The repeated keyframe channel or command list

## resampleKeyframes {#resampleKeyframes}

Resample a keyframe channel to a fixed time step or sample count.

::: code-group

```ts [TypeScript]
const result = await Keyframe.resampleKeyframes();
const result = await Keyframe.resampleKeyframes(channel);
const result = await Keyframe.resampleKeyframes(channel, options);
```

```ts [WebAssembly]
const result = Keyframe.resampleKeyframes(options);
```

```csharp [C#]
var result = Keyframe.ResampleKeyframes();
var result = Keyframe.ResampleKeyframes(channel);
var result = Keyframe.ResampleKeyframes(channel, options);
```

```java [Java]
var result = Keyframe.resampleKeyframes();
var result = Keyframe.resampleKeyframes(channel);
var result = Keyframe.resampleKeyframes(channel, options);
```

```python [Python]
result = Keyframe.resample_keyframes()
result = Keyframe.resample_keyframes(channel)
result = Keyframe.resample_keyframes(channel, options)
```

```go [Go]
result, _, err := client.Keyframe.ResampleKeyframes(ctx, options.KeyframeResampleKeyframesOptions{})
```

```rust [Rust]
let result = Keyframe::resample_keyframes(KeyframeResampleKeyframesOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::resample_keyframes();
auto result = Keyframe::resample_keyframes(channel);
auto result = Keyframe::resample_keyframes(channel, options);
```

:::

**Parameters** (the fields of `KeyframeResampleKeyframesOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)       | `integer` \| `null`                                                              |          | The sample count.                                         |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)         | `number` \| `null`                                                               |          | The sample step.                                          |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The resampled keyframe channel or command list

## reverseKeyframes {#reverseKeyframes}

Reverse keyframe timing within a time range while preserving values.

::: code-group

```ts [TypeScript]
const result = await Keyframe.reverseKeyframes();
const result = await Keyframe.reverseKeyframes(channel);
const result = await Keyframe.reverseKeyframes(channel, options);
```

```ts [WebAssembly]
const result = Keyframe.reverseKeyframes(options);
```

```csharp [C#]
var result = Keyframe.ReverseKeyframes();
var result = Keyframe.ReverseKeyframes(channel);
var result = Keyframe.ReverseKeyframes(channel, options);
```

```java [Java]
var result = Keyframe.reverseKeyframes();
var result = Keyframe.reverseKeyframes(channel);
var result = Keyframe.reverseKeyframes(channel, options);
```

```python [Python]
result = Keyframe.reverse_keyframes()
result = Keyframe.reverse_keyframes(channel)
result = Keyframe.reverse_keyframes(channel, options)
```

```go [Go]
result, _, err := client.Keyframe.ReverseKeyframes(ctx, options.KeyframeReverseKeyframesOptions{})
```

```rust [Rust]
let result = Keyframe::reverse_keyframes(KeyframeReverseKeyframesOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::reverse_keyframes();
auto result = Keyframe::reverse_keyframes(channel);
auto result = Keyframe::reverse_keyframes(channel, options);
```

:::

**Parameters** (the fields of `KeyframeReverseKeyframesOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                                               |          | The range end time.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                                               |          | The range start time.                                     |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The reversed keyframe channel or command list

## scaleKeyframes {#scaleKeyframes}

Multiply keyframe values by a scaling factor.

::: code-group

```ts [TypeScript]
const result = await Keyframe.scaleKeyframes(factor);
const result = await Keyframe.scaleKeyframes(factor, options);
```

```ts [WebAssembly]
const result = Keyframe.scaleKeyframes(options);
```

```csharp [C#]
var result = Keyframe.ScaleKeyframes(factor);
var result = Keyframe.ScaleKeyframes(factor, options);
```

```java [Java]
var result = Keyframe.scaleKeyframes(factor);
var result = Keyframe.scaleKeyframes(factor, options);
```

```python [Python]
result = Keyframe.scale_keyframes(factor)
result = Keyframe.scale_keyframes(factor, options)
```

```go [Go]
result, _, err := client.Keyframe.ScaleKeyframes(ctx, options.KeyframeScaleKeyframesOptions{Factor: factor})
```

```rust [Rust]
let result = Keyframe::scale_keyframes(KeyframeScaleKeyframesOptions::new(factor))?;
```

```cpp [C++]
auto result = Keyframe::scale_keyframes(factor);
auto result = Keyframe::scale_keyframes(factor, options);
```

:::

**Parameters** (the fields of `KeyframeScaleKeyframesOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go)     | `number`                                                                         | yes      | The scaling factor.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The scaled keyframe channel or command list

## scatter {#scatter}

Generate seeded scattered 3D points around a center with a spread.

::: code-group

```ts [TypeScript]
const result = await Keyframe.scatter();
const result = await Keyframe.scatter(count);
const result = await Keyframe.scatter(count, options);
```

```ts [WebAssembly]
const result = Keyframe.scatter(options);
```

```csharp [C#]
var result = Keyframe.Scatter();
var result = Keyframe.Scatter(count);
var result = Keyframe.Scatter(count, options);
```

```java [Java]
var result = Keyframe.scatter();
var result = Keyframe.scatter(count);
var result = Keyframe.scatter(count, options);
```

```python [Python]
result = Keyframe.scatter()
result = Keyframe.scatter(count)
result = Keyframe.scatter(count, options)
```

```go [Go]
result, _, err := client.Keyframe.Scatter(ctx, options.KeyframeScatterOptions{})
```

```rust [Rust]
let result = Keyframe::scatter(KeyframeScatterOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::scatter();
auto result = Keyframe::scatter(count);
auto result = Keyframe::scatter(count, options);
```

:::

**Parameters** (the fields of `KeyframeScatterOptions`)

| Name                                                                            | Type                                                 | Required | Description                           |
| ------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer` \| `null`                                  |          | The point count.                      |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)       | [Vector4](/reference/sdk/models/v#Vector4) \| `null` |          | The maximum corner.                   |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)       | [Vector4](/reference/sdk/models/v#Vector4) \| `null` |          | The minimum corner.                   |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)     | `integer` \| `null`                                  |          | The deterministic randomization seed. |
| `spread` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Spread` (C#, Go) | `number` \| `null`                                   |          | The scatter spread.                   |

**Returns** [Vector3ListResult](/reference/sdk/models/v#Vector3ListResult): The seeded scattered 3D points

## simplifyKeyframes {#simplifyKeyframes}

Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

::: code-group

```ts [TypeScript]
const result = await Keyframe.simplifyKeyframes();
const result = await Keyframe.simplifyKeyframes(channel);
const result = await Keyframe.simplifyKeyframes(channel, options);
```

```ts [WebAssembly]
const result = Keyframe.simplifyKeyframes(options);
```

```csharp [C#]
var result = Keyframe.SimplifyKeyframes();
var result = Keyframe.SimplifyKeyframes(channel);
var result = Keyframe.SimplifyKeyframes(channel, options);
```

```java [Java]
var result = Keyframe.simplifyKeyframes();
var result = Keyframe.simplifyKeyframes(channel);
var result = Keyframe.simplifyKeyframes(channel, options);
```

```python [Python]
result = Keyframe.simplify_keyframes()
result = Keyframe.simplify_keyframes(channel)
result = Keyframe.simplify_keyframes(channel, options)
```

```go [Go]
result, _, err := client.Keyframe.SimplifyKeyframes(ctx, options.KeyframeSimplifyKeyframesOptions{})
```

```rust [Rust]
let result = Keyframe::simplify_keyframes(KeyframeSimplifyKeyframesOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::simplify_keyframes();
auto result = Keyframe::simplify_keyframes(channel);
auto result = Keyframe::simplify_keyframes(channel, options);
```

:::

**Parameters** (the fields of `KeyframeSimplifyKeyframesOptions`)

| Name                                                                                  | Type                                                                             | Required | Description                                               |
| ------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)     | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)   | `integer` \| `null`                                                              |          | The decimal precision.                                    |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go) | `number` \| `null`                                                               |          | The simplification tolerance.                             |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The simplified keyframe channel or command list

## smoothKeyframes {#smoothKeyframes}

Smooth keyframe values with a moving-average window.

::: code-group

```ts [TypeScript]
const result = await Keyframe.smoothKeyframes();
const result = await Keyframe.smoothKeyframes(channel);
const result = await Keyframe.smoothKeyframes(channel, options);
```

```ts [WebAssembly]
const result = Keyframe.smoothKeyframes(options);
```

```csharp [C#]
var result = Keyframe.SmoothKeyframes();
var result = Keyframe.SmoothKeyframes(channel);
var result = Keyframe.SmoothKeyframes(channel, options);
```

```java [Java]
var result = Keyframe.smoothKeyframes();
var result = Keyframe.smoothKeyframes(channel);
var result = Keyframe.smoothKeyframes(channel, options);
```

```python [Python]
result = Keyframe.smooth_keyframes()
result = Keyframe.smooth_keyframes(channel)
result = Keyframe.smooth_keyframes(channel, options)
```

```go [Go]
result, _, err := client.Keyframe.SmoothKeyframes(ctx, options.KeyframeSmoothKeyframesOptions{})
```

```rust [Rust]
let result = Keyframe::smooth_keyframes(KeyframeSmoothKeyframesOptions::default())?;
```

```cpp [C++]
auto result = Keyframe::smooth_keyframes();
auto result = Keyframe::smooth_keyframes(channel);
auto result = Keyframe::smooth_keyframes(channel, options);
```

:::

**Parameters** (the fields of `KeyframeSmoothKeyframesOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `window` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Window` (C#, Go)     | `integer` \| `null`                                                              |          | The smoothing window size.                                |

**Returns** [KeyframeTransformResult](/reference/sdk/models/k#KeyframeTransformResult): The smoothed keyframe channel or command list

## stagger {#stagger}

Return the stagger offset for an element index and step.

::: code-group

```ts [TypeScript]
const result = await Keyframe.stagger(index, step);
```

```ts [WebAssembly]
const result = Keyframe.stagger(options);
```

```csharp [C#]
var result = Keyframe.Stagger(index, step);
```

```java [Java]
var result = Keyframe.stagger(index, step);
```

```python [Python]
result = Keyframe.stagger(index, step)
```

```go [Go]
result, _, err := client.Keyframe.Stagger(ctx, options.KeyframeStaggerOptions{Index: index, Step: step})
```

```rust [Rust]
let result = Keyframe::stagger(KeyframeStaggerOptions::new(index, step))?;
```

```cpp [C++]
auto result = Keyframe::stagger(index, step);
```

:::

**Parameters** (the fields of `KeyframeStaggerOptions`)

| Name                                                                          | Type      | Required | Description        |
| ----------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The stagger index. |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)   | `number`  | yes      | The stagger step.  |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The stagger offset in milliseconds
