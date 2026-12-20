---
title: AfterEffects
outline: [2]
---

# AfterEffects

A library class: its methods are called on the class itself.

| Method                  | Summary                                                                                                                                                                         |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [parseAep](#parseAep)   | Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes. |
| [parseAepx](#parseAepx) | Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.                                                                                           |
| [parseLive](#parseLive) | Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).                                 |

## parseAep {#parseAep}

Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.

::: code-group

```ts [TypeScript]
const result = await AfterEffects.parseAep();
const result = await AfterEffects.parseAep(bytes);
const result = await AfterEffects.parseAep(bytes, options);
```

```csharp [C#]
var result = AfterEffects.ParseAep();
var result = AfterEffects.ParseAep(bytes);
var result = AfterEffects.ParseAep(bytes, options);
```

```java [Java]
var result = AfterEffects.parseAep();
var result = AfterEffects.parseAep(bytes);
var result = AfterEffects.parseAep(bytes, options);
```

```python [Python]
result = AfterEffects.parse_aep()
result = AfterEffects.parse_aep(bytes)
result = AfterEffects.parse_aep(bytes, options)
```

```go [Go]
result, _, err := client.AfterEffects.ParseAep(ctx, options.AeParseAepOptions{})
```

```rust [Rust]
let result = AfterEffects::parse_aep(AeParseAepOptions::default())?;
```

```cpp [C++]
auto result = AfterEffects::parse_aep();
auto result = AfterEffects::parse_aep(bytes);
auto result = AfterEffects::parse_aep(bytes, options);
```

:::

**Parameters** (the fields of `AeParseAepOptions`)

| Name                                                                 | Type                                                               | Required | Description                                              |
| -------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------- |
| `bytes` (TypeScript, Java, Python, Rust, C++) · `Bytes` (C#, Go)     | `integer`[]                                                        |          | The `.aep` file bytes.                                   |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go) | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null` |          | How keyframes are parsed (custom easing intensity, ...). |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` \| `null`                                                 |          | The `.aep` file path (used when `bytes` is empty).       |

**Returns** [AeProject](/reference/sdk/models/a#AeProject): The project

## parseAepx {#parseAepx}

Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.

::: code-group

```ts [TypeScript]
const result = await AfterEffects.parseAepx();
const result = await AfterEffects.parseAepx(options);
const result = await AfterEffects.parseAepx(options, moreOptions);
```

```csharp [C#]
var result = AfterEffects.ParseAepx();
var result = AfterEffects.ParseAepx(options);
var result = AfterEffects.ParseAepx(options, moreOptions);
```

```java [Java]
var result = AfterEffects.parseAepx();
var result = AfterEffects.parseAepx(options);
var result = AfterEffects.parseAepx(options, moreOptions);
```

```python [Python]
result = AfterEffects.parse_aepx()
result = AfterEffects.parse_aepx(options)
result = AfterEffects.parse_aepx(options, moreOptions)
```

```go [Go]
result, _, err := client.AfterEffects.ParseAepx(ctx, options.AeParseAepxOptions{})
```

```rust [Rust]
let result = AfterEffects::parse_aepx(AeParseAepxOptions::default())?;
```

```cpp [C++]
auto result = AfterEffects::parse_aepx();
auto result = AfterEffects::parse_aepx(options);
auto result = AfterEffects::parse_aepx(options, more_options);
```

:::

**Parameters** (the fields of `AeParseAepxOptions`)

| Name                                                                 | Type                                                               | Required | Description                                              |
| -------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------- |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go) | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null` |          | How keyframes are parsed (custom easing intensity, ...). |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` \| `null`                                                 |          | The `.aepx` file path (used when `text` is absent).      |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)       | `string` \| `null`                                                 |          | The `.aepx` document text.                               |

**Returns** [AeProject](/reference/sdk/models/a#AeProject): The project

## parseLive {#parseLive}

Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).

::: code-group

```ts [TypeScript]
const result = await AfterEffects.parseLive(snapshot);
const result = await AfterEffects.parseLive(snapshot, options);
```

```csharp [C#]
var result = AfterEffects.ParseLive(snapshot);
var result = AfterEffects.ParseLive(snapshot, options);
```

```java [Java]
var result = AfterEffects.parseLive(snapshot);
var result = AfterEffects.parseLive(snapshot, options);
```

```python [Python]
result = AfterEffects.parse_live(snapshot)
result = AfterEffects.parse_live(snapshot, options)
```

```go [Go]
result, _, err := client.AfterEffects.ParseLive(ctx, options.AeParseLiveOptions{Snapshot: snapshot})
```

```rust [Rust]
let result = AfterEffects::parse_live(AeParseLiveOptions::new(snapshot))?;
```

```cpp [C++]
auto result = AfterEffects::parse_live(snapshot);
auto result = AfterEffects::parse_live(snapshot, options);
```

:::

**Parameters** (the fields of `AeParseLiveOptions`)

| Name                                                                   | Type                                                               | Required | Description                                                |
| ---------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ---------------------------------------------------------- |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go)   | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null` |          | How keyframes are parsed (custom easing intensity, ...).   |
| `snapshot` (TypeScript, Java, Python, Rust, C++) · `Snapshot` (C#, Go) | [AeLiveSnapshot](/reference/sdk/models/a#AeLiveSnapshot)           | yes      | The rows (from `Project.snapshotAe` or a live extraction). |

**Returns** [AeProject](/reference/sdk/models/a#AeProject): The project
