---
title: Parsing
outline: [2]
---

# Parsing

A library class: its methods are called on the class itself.

| Method                              | Summary                                                                                                                                      |
| ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| [parseGltf](#parseGltf)             | Parse a glTF binary or text mesh into a 3D mesh node.                                                                                        |
| [parseObj](#parseObj)               | Parse Wavefront OBJ text into a 3D mesh node.                                                                                                |
| [parseOsb](#parseOsb)               | Parse .osb storyboard text into a sprite-count summary.                                                                                      |
| [parseOsu](#parseOsu)               | Parse .osu beatmap text into the typed beatmap model.                                                                                        |
| [parseStl](#parseStl)               | Parse binary or text STL mesh data into a 3D mesh node.                                                                                      |
| [parseStoryboard](#parseStoryboard) | Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers. |

## parseGltf {#parseGltf}

Parse a glTF binary or text mesh into a 3D mesh node.

::: code-group

```ts [TypeScript]
const result = Parsing.parseGltf(bytes);
const result = Parsing.parseGltf(bytes, options);
```

```ts [WebAssembly]
const result = Parsing.parseGltf(options);
```

```csharp [C#]
var result = Parsing.ParseGltf(bytes);
var result = Parsing.ParseGltf(bytes, options);
```

```java [Java]
var result = Parsing.parseGltf(bytes);
var result = Parsing.parseGltf(bytes, options);
```

```python [Python]
result = Parsing.parse_gltf(bytes)
result = Parsing.parse_gltf(bytes, options)
```

```go [Go]
result, _, err := client.Parsing.ParseGltf(ctx, options.ParseBytesOptions{Bytes: bytes})
```

```rust [Rust]
let result = Parsing::parse_gltf(ParseBytesOptions::new(bytes))?;
```

```cpp [C++]
auto result = Parsing::parse_gltf(bytes);
auto result = Parsing::parse_gltf(bytes, options);
```

:::

**Parameters** (the fields of `ParseBytesOptions`)

| Name                                                                                                           | Type                                                       | Required | Description               |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------- |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go)                                  | `integer`[]                                                | yes      | The file bytes.           |
| `parseOptions` (TypeScript, WebAssembly, Java, Python) · `ParseOptions` (C#, Go) · `parse_options` (Rust, C++) | [ObjParseOptions](/reference/sdk/models/o#ObjParseOptions) |          | Parsing/material options. |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): The parsed mesh node

## parseObj {#parseObj}

Parse Wavefront OBJ text into a 3D mesh node.

::: code-group

```ts [TypeScript]
const result = Parsing.parseObj(text);
const result = Parsing.parseObj(text, options);
```

```ts [WebAssembly]
const result = Parsing.parseObj(options);
```

```csharp [C#]
var result = Parsing.ParseObj(text);
var result = Parsing.ParseObj(text, options);
```

```java [Java]
var result = Parsing.parseObj(text);
var result = Parsing.parseObj(text, options);
```

```python [Python]
result = Parsing.parse_obj(text)
result = Parsing.parse_obj(text, options)
```

```go [Go]
result, _, err := client.Parsing.ParseObj(ctx, options.ParseObjOptions{Text: text})
```

```rust [Rust]
let result = Parsing::parse_obj(ParseObjOptions::new(text))?;
```

```cpp [C++]
auto result = Parsing::parse_obj(text);
auto result = Parsing::parse_obj(text, options);
```

:::

**Parameters** (the fields of `ParseObjOptions`)

| Name                                                                                                           | Type                                                       | Required | Description               |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------- |
| `parseOptions` (TypeScript, WebAssembly, Java, Python) · `ParseOptions` (C#, Go) · `parse_options` (Rust, C++) | [ObjParseOptions](/reference/sdk/models/o#ObjParseOptions) |          | Parsing/material options. |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                    | `string`                                                   | yes      | The OBJ text.             |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): The parsed mesh node

## parseOsb {#parseOsb}

Parse .osb storyboard text into a sprite-count summary.

::: code-group

```ts [TypeScript]
const result = Parsing.parseOsb(text);
```

```ts [WebAssembly]
const result = Parsing.parseOsb(options);
```

```csharp [C#]
var result = Parsing.ParseOsb(text);
```

```java [Java]
var result = Parsing.parseOsb(text);
```

```python [Python]
result = Parsing.parse_osb(text)
```

```go [Go]
result, _, err := client.Parsing.ParseOsb(ctx, options.TextRequestOptions{Text: text})
```

```rust [Rust]
let result = Parsing::parse_osb(TextRequestOptions::new(text))?;
```

```cpp [C++]
auto result = Parsing::parse_osb(text);
```

:::

**Parameters** (the fields of `TextRequestOptions`)

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

**Returns** [ParseOsbResult](/reference/sdk/models/p#ParseOsbResult): The storyboard summary

## parseOsu {#parseOsu}

Parse .osu beatmap text into the typed beatmap model.

::: code-group

```ts [TypeScript]
const result = Parsing.parseOsu(text);
```

```ts [WebAssembly]
const result = Parsing.parseOsu(options);
```

```csharp [C#]
var result = Parsing.ParseOsu(text);
```

```java [Java]
var result = Parsing.parseOsu(text);
```

```python [Python]
result = Parsing.parse_osu(text)
```

```go [Go]
result, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{Text: text})
```

```rust [Rust]
let result = Parsing::parse_osu(TextRequestOptions::new(text))?;
```

```cpp [C++]
auto result = Parsing::parse_osu(text);
```

:::

**Parameters** (the fields of `TextRequestOptions`)

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

**Returns** [Beatmap](/reference/sdk/models/b#Beatmap): The parsed beatmap

## parseStl {#parseStl}

Parse binary or text STL mesh data into a 3D mesh node.

::: code-group

```ts [TypeScript]
const result = Parsing.parseStl(bytes);
const result = Parsing.parseStl(bytes, options);
```

```ts [WebAssembly]
const result = Parsing.parseStl(options);
```

```csharp [C#]
var result = Parsing.ParseStl(bytes);
var result = Parsing.ParseStl(bytes, options);
```

```java [Java]
var result = Parsing.parseStl(bytes);
var result = Parsing.parseStl(bytes, options);
```

```python [Python]
result = Parsing.parse_stl(bytes)
result = Parsing.parse_stl(bytes, options)
```

```go [Go]
result, _, err := client.Parsing.ParseStl(ctx, options.ParseBytesOptions{Bytes: bytes})
```

```rust [Rust]
let result = Parsing::parse_stl(ParseBytesOptions::new(bytes))?;
```

```cpp [C++]
auto result = Parsing::parse_stl(bytes);
auto result = Parsing::parse_stl(bytes, options);
```

:::

**Parameters** (the fields of `ParseBytesOptions`)

| Name                                                                                                           | Type                                                       | Required | Description               |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------- |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go)                                  | `integer`[]                                                | yes      | The file bytes.           |
| `parseOptions` (TypeScript, WebAssembly, Java, Python) · `ParseOptions` (C#, Go) · `parse_options` (Rust, C++) | [ObjParseOptions](/reference/sdk/models/o#ObjParseOptions) |          | Parsing/material options. |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): The parsed mesh node

## parseStoryboard {#parseStoryboard}

Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.

::: code-group

```ts [TypeScript]
const result = Parsing.parseStoryboard(text);
const result = Parsing.parseStoryboard(text, options);
```

```ts [WebAssembly]
const result = Parsing.parseStoryboard(options);
```

```csharp [C#]
var result = Parsing.ParseStoryboard(text);
var result = Parsing.ParseStoryboard(text, options);
```

```java [Java]
var result = Parsing.parseStoryboard(text);
var result = Parsing.parseStoryboard(text, options);
```

```python [Python]
result = Parsing.parse_storyboard(text)
result = Parsing.parse_storyboard(text, options)
```

```go [Go]
result, _, err := client.Parsing.ParseStoryboard(ctx, options.ParseStoryboardOptions{Text: text})
```

```rust [Rust]
let result = Parsing::parse_storyboard(ParseStoryboardOptions::new(text))?;
```

```cpp [C++]
auto result = Parsing::parse_storyboard(text);
auto result = Parsing::parse_storyboard(text, options);
```

:::

**Parameters** (the fields of `ParseStoryboardOptions`)

| Name                                                                                                        | Type                | Required | Description                                                                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++) | `boolean` \| `null` |          | Detect consistently repeating commands and turn them into loop groups (default `true`; `false` keeps the authored command layout). |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                 | `string`            | yes      | The `.osb` or `.osu [Events]` text payload.                                                                                        |

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The parsed storyboard
