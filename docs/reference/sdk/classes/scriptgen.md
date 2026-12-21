---
title: Scriptgen
outline: [2]
---

# Scriptgen

A library class: its methods are called on the class itself.

| Method                  | Summary                                                                                                                                                              |
| ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [aebrew](#aebrew)       | Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.                                                             |
| [sdk](#sdk)             | Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.                                                              |
| [storybrew](#storybrew) | Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer. |

## aebrew {#aebrew}

Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.

::: code-group

```ts [TypeScript]
const result = await Scriptgen.aebrew();
const result = await Scriptgen.aebrew(storyboard);
const result = await Scriptgen.aebrew(storyboard, options);
const result = await Scriptgen.aebrew(storyboard, options, moreOptions);
```

```ts [WebAssembly]
const result = Scriptgen.aebrew(options);
```

```csharp [C#]
var result = Scriptgen.Aebrew();
var result = Scriptgen.Aebrew(storyboard);
var result = Scriptgen.Aebrew(storyboard, options);
var result = Scriptgen.Aebrew(storyboard, options, moreOptions);
```

```java [Java]
var result = Scriptgen.aebrew();
var result = Scriptgen.aebrew(storyboard);
var result = Scriptgen.aebrew(storyboard, options);
var result = Scriptgen.aebrew(storyboard, options, moreOptions);
```

```python [Python]
result = Scriptgen.aebrew()
result = Scriptgen.aebrew(storyboard)
result = Scriptgen.aebrew(storyboard, options)
result = Scriptgen.aebrew(storyboard, options, moreOptions)
```

```go [Go]
result, _, err := client.Scriptgen.Aebrew(ctx, options.ScriptgenAeBrewOptions{})
```

```rust [Rust]
let result = Scriptgen::aebrew(ScriptgenAeBrewOptions::default())?;
```

```cpp [C++]
auto result = Scriptgen::aebrew();
auto result = Scriptgen::aebrew(storyboard);
auto result = Scriptgen::aebrew(storyboard, options);
auto result = Scriptgen::aebrew(storyboard, options, more_options);
```

:::

**Parameters** (the fields of `ScriptgenAeBrewOptions`)

| Name                                                                                    | Type                                                                         | Required | Description                                                            |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `bake` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bake` (C#, Go)             | [AeStoryboardOptions](/reference/sdk/models/a#AeStoryboardOptions) \| `null` |          | The baking options for `project`.                                      |
| `generate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Generate` (C#, Go)     | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null`         |          | Generate options applied to `project`'s keyframes before baking.       |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [AeBrewScriptOptions](/reference/sdk/models/a#AeBrewScriptOptions) \| `null` |          | The script options.                                                    |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)       | [AeProject](/reference/sdk/models/a#AeProject) \| `null`                     |          | The After Effects project to bake (used when `storyboard` is omitted). |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`                   |          | The storyboard to mirror.                                              |

**Returns** [GeneratedFiles](/reference/sdk/models/g#GeneratedFiles): The files

## sdk {#sdk}

Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.

::: code-group

```ts [TypeScript]
const result = await Scriptgen.sdk(project);
const result = await Scriptgen.sdk(project, language);
const result = await Scriptgen.sdk(project, language, module);
```

```ts [WebAssembly]
const result = Scriptgen.sdk(options);
```

```csharp [C#]
var result = Scriptgen.Sdk(project);
var result = Scriptgen.Sdk(project, language);
var result = Scriptgen.Sdk(project, language, module);
```

```java [Java]
var result = Scriptgen.sdk(project);
var result = Scriptgen.sdk(project, language);
var result = Scriptgen.sdk(project, language, module);
```

```python [Python]
result = Scriptgen.sdk(project)
result = Scriptgen.sdk(project, language)
result = Scriptgen.sdk(project, language, module)
```

```go [Go]
result, _, err := client.Scriptgen.Sdk(ctx, options.ScriptgenSdkOptions{Project: project})
```

```rust [Rust]
let result = Scriptgen::sdk(ScriptgenSdkOptions::new(project))?;
```

```cpp [C++]
auto result = Scriptgen::sdk(project);
auto result = Scriptgen::sdk(project, language);
auto result = Scriptgen::sdk(project, language, module);
```

:::

**Parameters** (the fields of `ScriptgenSdkOptions`)

| Name                                                                                | Type                                               | Required | Description                                                |
| ----------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `language` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Language` (C#, Go) | [SdkLanguage](/reference/sdk/models/s#SdkLanguage) |          | The language to emit.                                      |
| `module` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Module` (C#, Go)     | `string` \| `null`                                 |          | The module (class/constant) name (`AeProject` by default). |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)   | [AeProject](/reference/sdk/models/a#AeProject)     | yes      | The After Effects project.                                 |

**Returns** [GeneratedFile](/reference/sdk/models/g#GeneratedFile): The file

## storybrew {#storybrew}

Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.

::: code-group

```ts [TypeScript]
const result = await Scriptgen.storybrew();
const result = await Scriptgen.storybrew(storyboard);
const result = await Scriptgen.storybrew(storyboard, options);
const result = await Scriptgen.storybrew(storyboard, options, moreOptions);
```

```ts [WebAssembly]
const result = Scriptgen.storybrew(options);
```

```csharp [C#]
var result = Scriptgen.Storybrew();
var result = Scriptgen.Storybrew(storyboard);
var result = Scriptgen.Storybrew(storyboard, options);
var result = Scriptgen.Storybrew(storyboard, options, moreOptions);
```

```java [Java]
var result = Scriptgen.storybrew();
var result = Scriptgen.storybrew(storyboard);
var result = Scriptgen.storybrew(storyboard, options);
var result = Scriptgen.storybrew(storyboard, options, moreOptions);
```

```python [Python]
result = Scriptgen.storybrew()
result = Scriptgen.storybrew(storyboard)
result = Scriptgen.storybrew(storyboard, options)
result = Scriptgen.storybrew(storyboard, options, moreOptions)
```

```go [Go]
result, _, err := client.Scriptgen.Storybrew(ctx, options.ScriptgenStorybrewOptions{})
```

```rust [Rust]
let result = Scriptgen::storybrew(ScriptgenStorybrewOptions::default())?;
```

```cpp [C++]
auto result = Scriptgen::storybrew();
auto result = Scriptgen::storybrew(storyboard);
auto result = Scriptgen::storybrew(storyboard, options);
auto result = Scriptgen::storybrew(storyboard, options, more_options);
```

:::

**Parameters** (the fields of `ScriptgenStorybrewOptions`)

| Name                                                                                    | Type                                                                               | Required | Description                                                            |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `bake` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bake` (C#, Go)             | [AeStoryboardOptions](/reference/sdk/models/a#AeStoryboardOptions) \| `null`       |          | The baking options for `project`.                                      |
| `generate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Generate` (C#, Go)     | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null`               |          | Generate options applied to `project`'s keyframes before baking.       |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [StorybrewScriptOptions](/reference/sdk/models/s#StorybrewScriptOptions) \| `null` |          | The script options.                                                    |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)       | [AeProject](/reference/sdk/models/a#AeProject) \| `null`                           |          | The After Effects project to bake (used when `storyboard` is omitted). |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`                         |          | The storyboard to mirror.                                              |

**Returns** [GeneratedFiles](/reference/sdk/models/g#GeneratedFiles): The files
