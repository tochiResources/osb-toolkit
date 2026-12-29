---
title: Generator
outline: [2]
---

# Generator

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                                                  | Summary                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [activeContext](#activeContext)                         | Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [activeTimeline](#activeTimeline)                       | Select the active timeline at a time: the active-command timeline with the largest index.                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [addDependency](#addDependency)                         | Register a project-relative path as a generator dependency for host watching.                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| [applyGenerate](#applyGenerate)                         | Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`. |
| [assignDifficulty](#assignDifficulty)                   | Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [assignMapset](#assignMapset)                           | Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| [audioDuration](#audioDuration)                         | Return the duration of the runtime's loaded audio in milliseconds.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [beatDurationAt](#beatDurationAt)                       | Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [beatmap](#beatmap)                                     | Return the currently selected beatmap, or null when none is loaded.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [beatmapCount](#beatmapCount)                           | Return the number of beatmaps loaded into the generator context.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [beatmaps](#beatmaps)                                   | Return every beatmap loaded into the generator context.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| [beginTransaction](#beginTransaction)                   | Snapshot the current storyboard so later changes can be rolled back.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [bpmAt](#bpmAt)                                         | Return the active beatmap's BPM at a time, preferring the active timeline difficulty.                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [clearCache](#clearCache)                               | Clear the shared generator memory and disk cache, including cached `Generator.applyGenerate` results and cached textures.                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [commitTransaction](#commitTransaction)                 | Accept the most recent transaction snapshot and keep its changes.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| [configureContext](#configureContext)                   | Update the generator context paths, name, storyboard folder and RNG seed.                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [configureSampling](#configureSampling)                 | Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.                                                                                                                                                                                                                                                                                                                                                        |
| [configureSamplingColor](#configureSamplingColor)       | Set the generator's sampling of generated `color` commands. Returns the configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [configureSamplingFade](#configureSamplingFade)         | Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [configureSamplingMove](#configureSamplingMove)         | Set the generator's sampling of generated `move` commands. Returns the configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [configureSamplingMoveX](#configureSamplingMoveX)       | Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [configureSamplingMoveY](#configureSamplingMoveY)       | Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [configureSamplingRotate](#configureSamplingRotate)     | Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [configureSamplingScale](#configureSamplingScale)       | Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [configureSamplingScaleVec](#configureSamplingScaleVec) | Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| [contextInfo](#contextInfo)                             | Return the generator context metadata, log and tracked dependencies.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [controlPointAt](#controlPointAt)                       | Return the control point active in the loaded beatmap at a time.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [controlPoints](#controlPoints)                         | Return all control points from the loaded beatmap.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [createAudio](#createAudio)                             | Create an audio client bound to this generator's runtime.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [createBeatmap](#createBeatmap)                         | Create a beatmap value from typed fields and return the runtime Beatmap client.                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [createCamera2d](#createCamera2d)                       | Create an empty 2D camera value for use in a world.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [createCamera3d](#createCamera3d)                       | Create an empty 3D camera value for use in a world.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [createCommandLoop](#createCommandLoop)                 | Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [createCommandOffset](#createCommandOffset)             | Create a time offset for generated commands (every command, or the listed kinds).                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| [createControlPoint](#createControlPoint)               | Create a control-point value from typed fields and return the runtime ControlPoint client.                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| [createEasingIntensity](#createEasingIntensity)         | Create an easing intensity for generated commands (every command, or the listed kinds).                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| [createGenerateFilter](#createGenerateFilter)           | Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.                                                                                                                                                                                                                                                                                                                                                                                                           |
| [createGenerateOptions](#createGenerateOptions)         | Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.                                                                                                                                                                                                                                                                                                                                                                                                                       |
| [createGroup](#createGroup)                             | Create an anonymous nested child group beneath a layer selected like getLayer.                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [createNode2d](#createNode2d)                           | Create an empty 2D group node with an optional layer and name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [createNode3d](#createNode3d)                           | Create an empty 3D group node with an optional layer and name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [createObject2d](#createObject2d)                       | Create an empty 2D object value.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [createObject3d](#createObject3d)                       | Create an empty 3D object value.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [createSampling](#createSampling)                       | Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.                                                                                                                                                                                                                                                                                                                                                                   |
| [createSamplingColor](#createSamplingColor)             | Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [createSamplingFade](#createSamplingFade)               | Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [createSamplingMove](#createSamplingMove)               | Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [createSamplingMoveX](#createSamplingMoveX)             | Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [createSamplingMoveY](#createSamplingMoveY)             | Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [createSamplingRotate](#createSamplingRotate)           | Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.                                                                                                                                                                                                                                                                                                                                                                                                                   |
| [createSamplingScale](#createSamplingScale)             | Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [createSamplingScaleVec](#createSamplingScaleVec)       | Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [createScene2d](#createScene2d)                         | Create an empty 2D scene value for building a baked storyboard.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [createScene3d](#createScene3d)                         | Create an empty 3D scene value for building a baked storyboard.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [createTimeline](#createTimeline)                       | Create a timeline context and append it to the runtime's world when one exists.                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [createWorld](#createWorld)                             | Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.                                                                                                                                                                                                                                                                                                                       |
| [createWorld2d](#createWorld2d)                         | Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [createWorld3d](#createWorld3d)                         | Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [generate](#generate)                                   | Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -&gt; sprite -&gt; start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.                                                                                                                                                                                                              |
| [generateScene](#generateScene)                         | Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [getBeatmap](#getBeatmap)                               | Return a loaded beatmap by difficulty name, or null when it is missing.                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| [getBitmap](#getBitmap)                                 | Read image dimensions and metadata from an arbitrary file path.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [getCamera](#getCamera)                                 | Find a generator or world camera by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [getCamera2d](#getCamera2d)                             | Find a 2D generator or world camera by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [getCamera3d](#getCamera3d)                             | Find a 3D generator or world camera by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [getControlPoint](#getControlPoint)                     | Find a control point in the generator's active beatmap by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| [getFft](#getFft)                                       | Sample FFT magnitudes from the loaded audio with cutoff and advanced options.                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| [getFftFrequency](#getFftFrequency)                     | Return the dominant or custom FFT frequency for the loaded audio.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| [getGroup](#getGroup)                                   | Find a storyboard group by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [getLayer](#getLayer)                                   | Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.                                                                                                                                                                                                                                                                                                                                                                                         |
| [getLayer2d](#getLayer2d)                               | Resolve or create a storyboard layer by name or index and bind it to the 2D object model.                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [getLayer3d](#getLayer3d)                               | Resolve or create a storyboard layer by name or index and bind it to the 3D object model.                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [getMapsetBitmap](#getMapsetBitmap)                     | Read image dimensions from a path relative to the mapset root.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [getNode](#getNode)                                     | Find a generator or scene node by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [getNode2d](#getNode2d)                                 | Find a generator or 2D scene node by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [getNode3d](#getNode3d)                                 | Find a generator or 3D scene node by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [getObject2d](#getObject2d)                             | Find a object object in the generator's 2d scene by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [getObject3d](#getObject3d)                             | Find a object object in the generator's 3d scene by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [getProjectBitmap](#getProjectBitmap)                   | Read image dimensions from a path relative to the project root.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [getScene](#getScene)                                   | Find a generator scene by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| [getWorld](#getWorld)                                   | Find the generator runtime's world by index or name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [hitObjects](#hitObjects)                               | Return the hit objects from the loaded beatmap.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [importOsb](#importOsb)                                 | Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [isWatched](#isWatched)                                 | Return whether a path is registered as a generator dependency.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [loadAudio](#loadAudio)                                 | Load a WAV audio file into the generator context and return its duration.                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [loadBeatmap](#loadBeatmap)                             | Parse .osu text and make it the active beatmap.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [loadBeatmapFile](#loadBeatmapFile)                     | Parse a .osu file and make it the active beatmap.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| [loadMapset](#loadMapset)                               | Load every .osu file from a mapset directory into the context.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [log](#log)                                             | Append a line to the generator log.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [logText](#logText)                                     | Return the accumulated generator log text.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| [random](#random)                                       | Return a deterministic random number in the requested range.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| [randomInt](#randomInt)                                 | Return a deterministic random 64-bit integer in the requested range.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [randomSeed](#randomSeed)                               | Return the current deterministic RNG seed.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| [readMapsetFile](#readMapsetFile)                       | Read a text file relative to the mapset root.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| [readProjectFile](#readProjectFile)                     | Read a text file relative to the project root.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| [rollbackTransaction](#rollbackTransaction)             | Restore the storyboard to the most recent transaction snapshot.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [sampling](#sampling)                                   | Return the generator's configured command sampling.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [scenes](#scenes)                                       | Return the scenes created in the runtime and their count.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [seed](#seed)                                           | Set the generator's deterministic RNG seed and return it.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [selectBeatmap](#selectBeatmap)                         | Select a loaded beatmap by difficulty name and report whether it exists.                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| [selectDifficulty](#selectDifficulty)                   | Switch the active .osu difficulty of a runtime timeline context by name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| [selectMapset](#selectMapset)                           | Switch the active mapset of a runtime timeline context by name.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [selectTimeline](#selectTimeline)                       | Select the active timeline context by index or name for generator context queries.                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [setLog](#setLog)                                       | Replace the generator log text.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| [spriteCount](#spriteCount)                             | Return the number of sprites in the generated storyboard.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [storyboard](#storyboard)                               | Return the current storyboard model built by the generator.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| [timingPointAt](#timingPointAt)                         | Return the red timing point active in the loaded beatmap at a time.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| [timingPoints](#timingPoints)                           | Return the red timing points from the loaded beatmap.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [timingTicks](#timingTicks)                             | Generate timing ticks over a span using the loaded beatmap.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| [world](#world)                                         | Return the runtime's single world, or null when no world has been created yet.                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

## activeContext {#activeContext}

Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.

::: code-group

```ts [TypeScript]
const result = generator.activeContext();
const result = generator.activeContext(time);
const result = generator.activeContext(time, options);
```

```ts [WebAssembly]
const result = generator.activeContext(options);
```

```csharp [C#]
var result = generator.ActiveContext();
var result = generator.ActiveContext(time);
var result = generator.ActiveContext(time, options);
```

```java [Java]
var result = generator.activeContext();
var result = generator.activeContext(time);
var result = generator.activeContext(time, options);
```

```python [Python]
result = generator.active_context()
result = generator.active_context(time)
result = generator.active_context(time, options)
```

```go [Go]
result, _, err := generator.ActiveContext(ctx, options.GeneratorTimelineInfoOptions{})
```

```rust [Rust]
let result = generator.active_context(GeneratorTimelineInfoOptions::default())?;
```

```cpp [C++]
auto result = generator.active_context();
auto result = generator.active_context(time);
auto result = generator.active_context(time, options);
```

:::

**Parameters** (the fields of `GeneratorTimelineInfoOptions`)

| Name                                                                                | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)         | `number` \| `null`  |          | The time in milliseconds used for the BPM sample (default `0`). |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null` |          | The target timeline index (defaults to the active timeline).    |

**Returns** [TimelineContextInfo](/reference/sdk/models/t#TimelineContextInfo): The active timeline context information

## activeTimeline {#activeTimeline}

Select the active timeline at a time: the active-command timeline with the largest index.

::: code-group

```ts [TypeScript]
const result = generator.activeTimeline();
const result = generator.activeTimeline(time);
const result = generator.activeTimeline(time, options);
```

```ts [WebAssembly]
const result = generator.activeTimeline(options);
```

```csharp [C#]
var result = generator.ActiveTimeline();
var result = generator.ActiveTimeline(time);
var result = generator.ActiveTimeline(time, options);
```

```java [Java]
var result = generator.activeTimeline();
var result = generator.activeTimeline(time);
var result = generator.activeTimeline(time, options);
```

```python [Python]
result = generator.active_timeline()
result = generator.active_timeline(time)
result = generator.active_timeline(time, options)
```

```go [Go]
result, _, err := generator.ActiveTimeline(ctx, options.GeneratorTimelineInfoOptions{})
```

```rust [Rust]
let result = generator.active_timeline(GeneratorTimelineInfoOptions::default())?;
```

```cpp [C++]
auto result = generator.active_timeline();
auto result = generator.active_timeline(time);
auto result = generator.active_timeline(time, options);
```

:::

**Parameters** (the fields of `GeneratorTimelineInfoOptions`)

| Name                                                                                | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)         | `number` \| `null`  |          | The time in milliseconds used for the BPM sample (default `0`). |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null` |          | The target timeline index (defaults to the active timeline).    |

**Returns** [ActiveItemResult](/reference/sdk/models/a#ActiveItemResult): The active timeline selection

## addDependency {#addDependency}

Register a project-relative path as a generator dependency for host watching.

::: code-group

```ts [TypeScript]
const result = generator.addDependency(path);
```

```ts [WebAssembly]
const result = generator.addDependency(options);
```

```csharp [C#]
var result = generator.AddDependency(path);
```

```java [Java]
var result = generator.addDependency(path);
```

```python [Python]
result = generator.add_dependency(path)
```

```go [Go]
result, _, err := generator.AddDependency(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.add_dependency(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.add_dependency(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The dependency was registered for host watching

## applyGenerate {#applyGenerate}

Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.

::: code-group

```ts [TypeScript]
const result = generator.applyGenerate();
const result = generator.applyGenerate(options);
```

```ts [WebAssembly]
const result = generator.applyGenerate(options);
```

```csharp [C#]
var result = generator.ApplyGenerate();
var result = generator.ApplyGenerate(options);
```

```java [Java]
var result = generator.applyGenerate();
var result = generator.applyGenerate(options);
```

```python [Python]
result = generator.apply_generate()
result = generator.apply_generate(options)
```

```go [Go]
result, _, err := generator.ApplyGenerate(ctx, options.GeneratorGenerateOptions{})
```

```rust [Rust]
let result = generator.apply_generate(GeneratorGenerateOptions::default())?;
```

```cpp [C++]
auto result = generator.apply_generate();
auto result = generator.apply_generate(options);
```

:::

**Parameters** (the fields of `GeneratorGenerateOptions`)

| Name                                                                              | Type                                                                 | Required | Description                                                                                                                         |
| --------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null` |          | The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The post-process was applied

## assignDifficulty {#assignDifficulty}

Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

::: code-group

```ts [TypeScript]
const result = generator.assignDifficulty(beatmap);
const result = generator.assignDifficulty(beatmap, options);
```

```ts [WebAssembly]
const result = generator.assignDifficulty(options);
```

```csharp [C#]
var result = generator.AssignDifficulty(beatmap);
var result = generator.AssignDifficulty(beatmap, options);
```

```java [Java]
var result = generator.assignDifficulty(beatmap);
var result = generator.assignDifficulty(beatmap, options);
```

```python [Python]
result = generator.assign_difficulty(beatmap)
result = generator.assign_difficulty(beatmap, options)
```

```go [Go]
result, _, err := generator.AssignDifficulty(ctx, options.GeneratorAssignDifficultyOptions{Beatmap: beatmap})
```

```rust [Rust]
let result = generator.assign_difficulty(GeneratorAssignDifficultyOptions::new(beatmap))?;
```

```cpp [C++]
auto result = generator.assign_difficulty(beatmap);
auto result = generator.assign_difficulty(beatmap, options);
```

:::

**Parameters** (the fields of `GeneratorAssignDifficultyOptions`)

| Name                                                                                | Type                                       | Required | Description                                                  |
| ----------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)   | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The `.osu` beatmap difficulty to assign.                     |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)     | `string` \| `null`                         |          | The target mapset name (defaults to the active mapset).      |
| `select` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Select` (C#, Go)     | `boolean` \| `null`                        |          | Whether to activate the difficulty (default `true`).         |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null`                        |          | The target timeline index (defaults to the active timeline). |

**Returns** [TimelineContextInfo](/reference/sdk/models/t#TimelineContextInfo): The updated timeline context information

## assignMapset {#assignMapset}

Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.

::: code-group

```ts [TypeScript]
const result = generator.assignMapset(mapset);
const result = generator.assignMapset(mapset, options);
```

```ts [WebAssembly]
const result = generator.assignMapset(options);
```

```csharp [C#]
var result = generator.AssignMapset(mapset);
var result = generator.AssignMapset(mapset, options);
```

```java [Java]
var result = generator.assignMapset(mapset);
var result = generator.assignMapset(mapset, options);
```

```python [Python]
result = generator.assign_mapset(mapset)
result = generator.assign_mapset(mapset, options)
```

```go [Go]
result, _, err := generator.AssignMapset(ctx, options.GeneratorAssignMapsetOptions{Mapset: mapset})
```

```rust [Rust]
let result = generator.assign_mapset(GeneratorAssignMapsetOptions::new(mapset))?;
```

```cpp [C++]
auto result = generator.assign_mapset(mapset);
auto result = generator.assign_mapset(mapset, options);
```

:::

**Parameters** (the fields of `GeneratorAssignMapsetOptions`)

| Name                                                                                | Type                                     | Required | Description                                                  |
| ----------------------------------------------------------------------------------- | ---------------------------------------- | -------- | ------------------------------------------------------------ |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)     | [Mapset](/reference/sdk/models/m#Mapset) | yes      | The mapset to assign.                                        |
| `select` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Select` (C#, Go)     | `boolean` \| `null`                      |          | Whether to activate the mapset (default `true`).             |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null`                      |          | The target timeline index (defaults to the active timeline). |

**Returns** [TimelineContextInfo](/reference/sdk/models/t#TimelineContextInfo): The updated timeline context information

## audioDuration {#audioDuration}

Return the duration of the runtime's loaded audio in milliseconds.

::: code-group

```ts [TypeScript]
const result = generator.audioDuration();
```

```ts [WebAssembly]
const result = generator.audioDuration();
```

```csharp [C#]
var result = generator.AudioDuration();
```

```java [Java]
var result = generator.audioDuration();
```

```python [Python]
result = generator.audio_duration()
```

```go [Go]
result, _, err := generator.AudioDuration(ctx)
```

```rust [Rust]
let result = generator.audio_duration()?;
```

```cpp [C++]
auto result = generator.audio_duration();
```

:::

**Returns** [AudioDurationResult](/reference/sdk/models/a#AudioDurationResult): The loaded audio duration in milliseconds

## beatDurationAt {#beatDurationAt}

Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.

::: code-group

```ts [TypeScript]
const result = generator.beatDurationAt(time);
```

```ts [WebAssembly]
const result = generator.beatDurationAt(options);
```

```csharp [C#]
var result = generator.BeatDurationAt(time);
```

```java [Java]
var result = generator.beatDurationAt(time);
```

```python [Python]
result = generator.beat_duration_at(time)
```

```go [Go]
result, _, err := generator.BeatDurationAt(ctx, options.TimeOptions{Time: time})
```

```rust [Rust]
let result = generator.beat_duration_at(TimeOptions::new(time))?;
```

```cpp [C++]
auto result = generator.beat_duration_at(time);
```

:::

**Parameters** (the fields of `TimeOptions`)

| Name                                                                        | Type     | Required | Description               |
| --------------------------------------------------------------------------- | -------- | -------- | ------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number` | yes      | The time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The active beatmap beat duration at the queried time

## beatmap {#beatmap}

Return the currently selected beatmap, or null when none is loaded.

::: code-group

```ts [TypeScript]
const result = generator.beatmap();
```

```ts [WebAssembly]
const result = generator.beatmap();
```

```csharp [C#]
var result = generator.Beatmap();
```

```java [Java]
var result = generator.beatmap();
```

```python [Python]
result = generator.beatmap()
```

```go [Go]
result, _, err := generator.Beatmap(ctx)
```

```rust [Rust]
let result = generator.beatmap()?;
```

```cpp [C++]
auto result = generator.beatmap();
```

:::

**Returns** [Beatmap](/reference/sdk/models/b#Beatmap): The loaded beatmap, or null

## beatmapCount {#beatmapCount}

Return the number of beatmaps loaded into the generator context.

::: code-group

```ts [TypeScript]
const result = generator.beatmapCount();
```

```ts [WebAssembly]
const result = generator.beatmapCount();
```

```csharp [C#]
var result = generator.BeatmapCount();
```

```java [Java]
var result = generator.beatmapCount();
```

```python [Python]
result = generator.beatmap_count()
```

```go [Go]
result, _, err := generator.BeatmapCount(ctx)
```

```rust [Rust]
let result = generator.beatmap_count()?;
```

```cpp [C++]
auto result = generator.beatmap_count();
```

:::

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The number of loaded beatmaps

## beatmaps {#beatmaps}

Return every beatmap loaded into the generator context.

::: code-group

```ts [TypeScript]
const result = generator.beatmaps();
```

```ts [WebAssembly]
const result = generator.beatmaps();
```

```csharp [C#]
var result = generator.Beatmaps();
```

```java [Java]
var result = generator.beatmaps();
```

```python [Python]
result = generator.beatmaps()
```

```go [Go]
result, _, err := generator.Beatmaps(ctx)
```

```rust [Rust]
let result = generator.beatmaps()?;
```

```cpp [C++]
auto result = generator.beatmaps();
```

:::

**Returns** [BeatmapsResult](/reference/sdk/models/b#BeatmapsResult): The loaded beatmaps

## beginTransaction {#beginTransaction}

Snapshot the current storyboard so later changes can be rolled back.

::: code-group

```ts [TypeScript]
const result = generator.beginTransaction();
```

```ts [WebAssembly]
const result = generator.beginTransaction();
```

```csharp [C#]
var result = generator.BeginTransaction();
```

```java [Java]
var result = generator.beginTransaction();
```

```python [Python]
result = generator.begin_transaction()
```

```go [Go]
result, _, err := generator.BeginTransaction(ctx)
```

```rust [Rust]
let result = generator.begin_transaction()?;
```

```cpp [C++]
auto result = generator.begin_transaction();
```

:::

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The storyboard snapshot was recorded for rollback

## bpmAt {#bpmAt}

Return the active beatmap's BPM at a time, preferring the active timeline difficulty.

::: code-group

```ts [TypeScript]
const result = generator.bpmAt(time);
```

```ts [WebAssembly]
const result = generator.bpmAt(options);
```

```csharp [C#]
var result = generator.BpmAt(time);
```

```java [Java]
var result = generator.bpmAt(time);
```

```python [Python]
result = generator.bpm_at(time)
```

```go [Go]
result, _, err := generator.BpmAt(ctx, options.TimeOptions{Time: time})
```

```rust [Rust]
let result = generator.bpm_at(TimeOptions::new(time))?;
```

```cpp [C++]
auto result = generator.bpm_at(time);
```

:::

**Parameters** (the fields of `TimeOptions`)

| Name                                                                        | Type     | Required | Description               |
| --------------------------------------------------------------------------- | -------- | -------- | ------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number` | yes      | The time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The active beatmap BPM at the queried time

## clearCache {#clearCache}

Clear the shared generator memory and disk cache, including cached `Generator.applyGenerate` results and cached textures.

::: code-group

```ts [TypeScript]
const result = generator.clearCache();
```

```ts [WebAssembly]
const result = generator.clearCache();
```

```csharp [C#]
var result = generator.ClearCache();
```

```java [Java]
var result = generator.clearCache();
```

```python [Python]
result = generator.clear_cache()
```

```go [Go]
result, _, err := generator.ClearCache(ctx)
```

```rust [Rust]
let result = generator.clear_cache()?;
```

```cpp [C++]
auto result = generator.clear_cache();
```

:::

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The cache was cleared

## commitTransaction {#commitTransaction}

Accept the most recent transaction snapshot and keep its changes.

::: code-group

```ts [TypeScript]
const result = generator.commitTransaction();
```

```ts [WebAssembly]
const result = generator.commitTransaction();
```

```csharp [C#]
var result = generator.CommitTransaction();
```

```java [Java]
var result = generator.commitTransaction();
```

```python [Python]
result = generator.commit_transaction()
```

```go [Go]
result, _, err := generator.CommitTransaction(ctx)
```

```rust [Rust]
let result = generator.commit_transaction()?;
```

```cpp [C++]
auto result = generator.commit_transaction();
```

:::

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether a transaction was committed

## configureContext {#configureContext}

Update the generator context paths, name, storyboard folder and RNG seed.

::: code-group

```ts [TypeScript]
const result = generator.configureContext();
const result = generator.configureContext(baseName);
const result = generator.configureContext(baseName, options);
```

```ts [WebAssembly]
const result = generator.configureContext(options);
```

```csharp [C#]
var result = generator.ConfigureContext();
var result = generator.ConfigureContext(baseName);
var result = generator.ConfigureContext(baseName, options);
```

```java [Java]
var result = generator.configureContext();
var result = generator.configureContext(baseName);
var result = generator.configureContext(baseName, options);
```

```python [Python]
result = generator.configure_context()
result = generator.configure_context(baseName)
result = generator.configure_context(baseName, options)
```

```go [Go]
result, _, err := generator.ConfigureContext(ctx, options.GeneratorContextOptions{})
```

```rust [Rust]
let result = generator.configure_context(GeneratorContextOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_context();
auto result = generator.configure_context(base_name);
auto result = generator.configure_context(base_name, options);
```

:::

**Parameters** (the fields of `GeneratorContextOptions`)

| Name                                                                                                                       | Type                                                                     | Required | Description                                                      |
| -------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ---------------------------------------------------------------- |
| `baseName` (TypeScript, WebAssembly, Java, Python) · `BaseName` (C#, Go) · `base_name` (Rust, C++)                         | `string` \| `null`                                                       |          | The script base identifier.                                      |
| `filesystem` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filesystem` (C#, Go)                                    | [FilesystemContext](/reference/sdk/models/f#FilesystemContext) \| `null` |          | The filesystem context (`native` or `memory`; default `native`). |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                            | `number` \| `null`                                                       |          | The storyboard height in pixels (default `480`).                 |
| `mapsetPath` (TypeScript, WebAssembly, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)                   | `string` \| `null`                                                       |          | The mapset root directory.                                       |
| `multithreaded` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Multithreaded` (C#, Go)                              | `boolean` \| `null`                                                      |          | Whether the effect is marked multithreaded (default `true`).     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                | `string` \| `null`                                                       |          | The script name.                                                 |
| `projectPath` (TypeScript, WebAssembly, Java, Python) · `ProjectPath` (C#, Go) · `project_path` (Rust, C++)                | `string` \| `null`                                                       |          | The project root directory.                                      |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                   | `integer` \| `null`                                                      |          | Optionally reseed the deterministic RNG.                         |
| `storyboardFolder` (TypeScript, WebAssembly, Java, Python) · `StoryboardFolder` (C#, Go) · `storyboard_folder` (Rust, C++) | `string` \| `null`                                                       |          | The storyboard folder name.                                      |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                              | `number` \| `null`                                                       |          | The storyboard width in pixels (default `640`).                  |

**Returns** [GeneratorContextInfo](/reference/sdk/models/g#GeneratorContextInfo): The updated generator context metadata

## configureSampling {#configureSampling}

Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSampling();
const result = generator.configureSampling(algorithm);
const result = generator.configureSampling(algorithm, timeStep);
const result = generator.configureSampling(algorithm, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSampling(options);
```

```csharp [C#]
var result = generator.ConfigureSampling();
var result = generator.ConfigureSampling(algorithm);
var result = generator.ConfigureSampling(algorithm, timeStep);
var result = generator.ConfigureSampling(algorithm, timeStep, options);
```

```java [Java]
var result = generator.configureSampling();
var result = generator.configureSampling(algorithm);
var result = generator.configureSampling(algorithm, timeStep);
var result = generator.configureSampling(algorithm, timeStep, options);
```

```python [Python]
result = generator.configure_sampling()
result = generator.configure_sampling(algorithm)
result = generator.configure_sampling(algorithm, timeStep)
result = generator.configure_sampling(algorithm, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSampling(ctx, options.SamplingOptions{})
```

```rust [Rust]
let result = generator.configure_sampling(SamplingOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling();
auto result = generator.configure_sampling(algorithm);
auto result = generator.configure_sampling(algorithm, time_step);
auto result = generator.configure_sampling(algorithm, time_step, options);
```

:::

**Parameters** (the fields of `SamplingOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                   |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------- |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The default reduction algorithm for every kind.                               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [ColorSampling](/reference/sdk/models/c#ColorSampling) \| `null`         |          | `color` sampling.                                                             |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | The default decimal places for every kind.                                    |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts selected easings into sampled linear commands (disabled by default). |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | The default end threshold (ms before the last keyframe kept as sampled).      |
| `fade` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fade` (C#, Go)                                          | [FadeSampling](/reference/sdk/models/f#FadeSampling) \| `null`           |          | `fade` sampling.                                                              |
| `move` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Move` (C#, Go)                                          | [MoveSampling](/reference/sdk/models/m#MoveSampling) \| `null`           |          | `move` sampling.                                                              |
| `moveX` (TypeScript, WebAssembly, Java, Python) · `MoveX` (C#, Go) · `move_x` (Rust, C++)                            | [MoveXSampling](/reference/sdk/models/m#MoveXSampling) \| `null`         |          | `moveX` sampling.                                                             |
| `moveY` (TypeScript, WebAssembly, Java, Python) · `MoveY` (C#, Go) · `move_y` (Rust, C++)                            | [MoveYSampling](/reference/sdk/models/m#MoveYSampling) \| `null`         |          | `moveY` sampling.                                                             |
| `rotate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotate` (C#, Go)                                      | [RotateSampling](/reference/sdk/models/r#RotateSampling) \| `null`       |          | `rotate` sampling.                                                            |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null`     |          | A sampling value to start from; the other fields override it.                 |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [ScaleSampling](/reference/sdk/models/s#ScaleSampling) \| `null`         |          | `scale` sampling.                                                             |
| `scaleVec` (TypeScript, WebAssembly, Java, Python) · `ScaleVec` (C#, Go) · `scale_vec` (Rust, C++)                   | [ScaleVecSampling](/reference/sdk/models/s#ScaleVecSampling) \| `null`   |          | `scaleVec` sampling.                                                          |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | The default jitter smoothing for every kind (off by default).                 |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | The default start threshold (ms from the first keyframe kept as sampled).     |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | The default start and end threshold (ms kept as sampled) for every kind.      |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The default sample step in milliseconds for every kind.                       |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## configureSamplingColor {#configureSamplingColor}

Set the generator's sampling of generated `color` commands. Returns the configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSamplingColor();
const result = generator.configureSamplingColor(algorithm);
const result = generator.configureSamplingColor(algorithm, tolerance);
const result = generator.configureSamplingColor(algorithm, tolerance, timeStep);
const result = generator.configureSamplingColor(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSamplingColor(options);
```

```csharp [C#]
var result = generator.ConfigureSamplingColor();
var result = generator.ConfigureSamplingColor(algorithm);
var result = generator.ConfigureSamplingColor(algorithm, tolerance);
var result = generator.ConfigureSamplingColor(algorithm, tolerance, timeStep);
var result = generator.ConfigureSamplingColor(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.configureSamplingColor();
var result = generator.configureSamplingColor(algorithm);
var result = generator.configureSamplingColor(algorithm, tolerance);
var result = generator.configureSamplingColor(algorithm, tolerance, timeStep);
var result = generator.configureSamplingColor(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.configure_sampling_color()
result = generator.configure_sampling_color(algorithm)
result = generator.configure_sampling_color(algorithm, tolerance)
result = generator.configure_sampling_color(algorithm, tolerance, timeStep)
result = generator.configure_sampling_color(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSamplingColor(ctx, options.SamplingColorOptions{})
```

```rust [Rust]
let result = generator.configure_sampling_color(SamplingColorOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling_color();
auto result = generator.configure_sampling_color(algorithm);
auto result = generator.configure_sampling_color(algorithm, tolerance);
auto result = generator.configure_sampling_color(algorithm, tolerance, time_step);
auto result = generator.configure_sampling_color(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingColorOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ColorSampling](/reference/sdk/models/c#ColorSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## configureSamplingFade {#configureSamplingFade}

Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSamplingFade();
const result = generator.configureSamplingFade(algorithm);
const result = generator.configureSamplingFade(algorithm, tolerance);
const result = generator.configureSamplingFade(algorithm, tolerance, timeStep);
const result = generator.configureSamplingFade(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSamplingFade(options);
```

```csharp [C#]
var result = generator.ConfigureSamplingFade();
var result = generator.ConfigureSamplingFade(algorithm);
var result = generator.ConfigureSamplingFade(algorithm, tolerance);
var result = generator.ConfigureSamplingFade(algorithm, tolerance, timeStep);
var result = generator.ConfigureSamplingFade(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.configureSamplingFade();
var result = generator.configureSamplingFade(algorithm);
var result = generator.configureSamplingFade(algorithm, tolerance);
var result = generator.configureSamplingFade(algorithm, tolerance, timeStep);
var result = generator.configureSamplingFade(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.configure_sampling_fade()
result = generator.configure_sampling_fade(algorithm)
result = generator.configure_sampling_fade(algorithm, tolerance)
result = generator.configure_sampling_fade(algorithm, tolerance, timeStep)
result = generator.configure_sampling_fade(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSamplingFade(ctx, options.SamplingFadeOptions{})
```

```rust [Rust]
let result = generator.configure_sampling_fade(SamplingFadeOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling_fade();
auto result = generator.configure_sampling_fade(algorithm);
auto result = generator.configure_sampling_fade(algorithm, tolerance);
auto result = generator.configure_sampling_fade(algorithm, tolerance, time_step);
auto result = generator.configure_sampling_fade(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingFadeOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [FadeSampling](/reference/sdk/models/f#FadeSampling) \| `null`           |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## configureSamplingMove {#configureSamplingMove}

Set the generator's sampling of generated `move` commands. Returns the configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSamplingMove();
const result = generator.configureSamplingMove(algorithm);
const result = generator.configureSamplingMove(algorithm, tolerance);
const result = generator.configureSamplingMove(algorithm, tolerance, timeStep);
const result = generator.configureSamplingMove(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSamplingMove(options);
```

```csharp [C#]
var result = generator.ConfigureSamplingMove();
var result = generator.ConfigureSamplingMove(algorithm);
var result = generator.ConfigureSamplingMove(algorithm, tolerance);
var result = generator.ConfigureSamplingMove(algorithm, tolerance, timeStep);
var result = generator.ConfigureSamplingMove(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.configureSamplingMove();
var result = generator.configureSamplingMove(algorithm);
var result = generator.configureSamplingMove(algorithm, tolerance);
var result = generator.configureSamplingMove(algorithm, tolerance, timeStep);
var result = generator.configureSamplingMove(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.configure_sampling_move()
result = generator.configure_sampling_move(algorithm)
result = generator.configure_sampling_move(algorithm, tolerance)
result = generator.configure_sampling_move(algorithm, tolerance, timeStep)
result = generator.configure_sampling_move(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSamplingMove(ctx, options.SamplingMoveOptions{})
```

```rust [Rust]
let result = generator.configure_sampling_move(SamplingMoveOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling_move();
auto result = generator.configure_sampling_move(algorithm);
auto result = generator.configure_sampling_move(algorithm, tolerance);
auto result = generator.configure_sampling_move(algorithm, tolerance, time_step);
auto result = generator.configure_sampling_move(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingMoveOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveSampling](/reference/sdk/models/m#MoveSampling) \| `null`           |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## configureSamplingMoveX {#configureSamplingMoveX}

Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSamplingMoveX();
const result = generator.configureSamplingMoveX(algorithm);
const result = generator.configureSamplingMoveX(algorithm, tolerance);
const result = generator.configureSamplingMoveX(algorithm, tolerance, timeStep);
const result = generator.configureSamplingMoveX(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSamplingMoveX(options);
```

```csharp [C#]
var result = generator.ConfigureSamplingMoveX();
var result = generator.ConfigureSamplingMoveX(algorithm);
var result = generator.ConfigureSamplingMoveX(algorithm, tolerance);
var result = generator.ConfigureSamplingMoveX(algorithm, tolerance, timeStep);
var result = generator.ConfigureSamplingMoveX(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.configureSamplingMoveX();
var result = generator.configureSamplingMoveX(algorithm);
var result = generator.configureSamplingMoveX(algorithm, tolerance);
var result = generator.configureSamplingMoveX(algorithm, tolerance, timeStep);
var result = generator.configureSamplingMoveX(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.configure_sampling_move_x()
result = generator.configure_sampling_move_x(algorithm)
result = generator.configure_sampling_move_x(algorithm, tolerance)
result = generator.configure_sampling_move_x(algorithm, tolerance, timeStep)
result = generator.configure_sampling_move_x(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSamplingMoveX(ctx, options.SamplingMoveXOptions{})
```

```rust [Rust]
let result = generator.configure_sampling_move_x(SamplingMoveXOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling_move_x();
auto result = generator.configure_sampling_move_x(algorithm);
auto result = generator.configure_sampling_move_x(algorithm, tolerance);
auto result = generator.configure_sampling_move_x(algorithm, tolerance, time_step);
auto result = generator.configure_sampling_move_x(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingMoveXOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveXSampling](/reference/sdk/models/m#MoveXSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## configureSamplingMoveY {#configureSamplingMoveY}

Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSamplingMoveY();
const result = generator.configureSamplingMoveY(algorithm);
const result = generator.configureSamplingMoveY(algorithm, tolerance);
const result = generator.configureSamplingMoveY(algorithm, tolerance, timeStep);
const result = generator.configureSamplingMoveY(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSamplingMoveY(options);
```

```csharp [C#]
var result = generator.ConfigureSamplingMoveY();
var result = generator.ConfigureSamplingMoveY(algorithm);
var result = generator.ConfigureSamplingMoveY(algorithm, tolerance);
var result = generator.ConfigureSamplingMoveY(algorithm, tolerance, timeStep);
var result = generator.ConfigureSamplingMoveY(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.configureSamplingMoveY();
var result = generator.configureSamplingMoveY(algorithm);
var result = generator.configureSamplingMoveY(algorithm, tolerance);
var result = generator.configureSamplingMoveY(algorithm, tolerance, timeStep);
var result = generator.configureSamplingMoveY(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.configure_sampling_move_y()
result = generator.configure_sampling_move_y(algorithm)
result = generator.configure_sampling_move_y(algorithm, tolerance)
result = generator.configure_sampling_move_y(algorithm, tolerance, timeStep)
result = generator.configure_sampling_move_y(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSamplingMoveY(ctx, options.SamplingMoveYOptions{})
```

```rust [Rust]
let result = generator.configure_sampling_move_y(SamplingMoveYOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling_move_y();
auto result = generator.configure_sampling_move_y(algorithm);
auto result = generator.configure_sampling_move_y(algorithm, tolerance);
auto result = generator.configure_sampling_move_y(algorithm, tolerance, time_step);
auto result = generator.configure_sampling_move_y(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingMoveYOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveYSampling](/reference/sdk/models/m#MoveYSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## configureSamplingRotate {#configureSamplingRotate}

Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSamplingRotate();
const result = generator.configureSamplingRotate(algorithm);
const result = generator.configureSamplingRotate(algorithm, tolerance);
const result = generator.configureSamplingRotate(algorithm, tolerance, timeStep);
const result = generator.configureSamplingRotate(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSamplingRotate(options);
```

```csharp [C#]
var result = generator.ConfigureSamplingRotate();
var result = generator.ConfigureSamplingRotate(algorithm);
var result = generator.ConfigureSamplingRotate(algorithm, tolerance);
var result = generator.ConfigureSamplingRotate(algorithm, tolerance, timeStep);
var result = generator.ConfigureSamplingRotate(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.configureSamplingRotate();
var result = generator.configureSamplingRotate(algorithm);
var result = generator.configureSamplingRotate(algorithm, tolerance);
var result = generator.configureSamplingRotate(algorithm, tolerance, timeStep);
var result = generator.configureSamplingRotate(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.configure_sampling_rotate()
result = generator.configure_sampling_rotate(algorithm)
result = generator.configure_sampling_rotate(algorithm, tolerance)
result = generator.configure_sampling_rotate(algorithm, tolerance, timeStep)
result = generator.configure_sampling_rotate(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSamplingRotate(ctx, options.SamplingRotateOptions{})
```

```rust [Rust]
let result = generator.configure_sampling_rotate(SamplingRotateOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling_rotate();
auto result = generator.configure_sampling_rotate(algorithm);
auto result = generator.configure_sampling_rotate(algorithm, tolerance);
auto result = generator.configure_sampling_rotate(algorithm, tolerance, time_step);
auto result = generator.configure_sampling_rotate(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingRotateOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [RotateSampling](/reference/sdk/models/r#RotateSampling) \| `null`       |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## configureSamplingScale {#configureSamplingScale}

Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSamplingScale();
const result = generator.configureSamplingScale(algorithm);
const result = generator.configureSamplingScale(algorithm, tolerance);
const result = generator.configureSamplingScale(algorithm, tolerance, timeStep);
const result = generator.configureSamplingScale(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSamplingScale(options);
```

```csharp [C#]
var result = generator.ConfigureSamplingScale();
var result = generator.ConfigureSamplingScale(algorithm);
var result = generator.ConfigureSamplingScale(algorithm, tolerance);
var result = generator.ConfigureSamplingScale(algorithm, tolerance, timeStep);
var result = generator.ConfigureSamplingScale(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.configureSamplingScale();
var result = generator.configureSamplingScale(algorithm);
var result = generator.configureSamplingScale(algorithm, tolerance);
var result = generator.configureSamplingScale(algorithm, tolerance, timeStep);
var result = generator.configureSamplingScale(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.configure_sampling_scale()
result = generator.configure_sampling_scale(algorithm)
result = generator.configure_sampling_scale(algorithm, tolerance)
result = generator.configure_sampling_scale(algorithm, tolerance, timeStep)
result = generator.configure_sampling_scale(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSamplingScale(ctx, options.SamplingScaleOptions{})
```

```rust [Rust]
let result = generator.configure_sampling_scale(SamplingScaleOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling_scale();
auto result = generator.configure_sampling_scale(algorithm);
auto result = generator.configure_sampling_scale(algorithm, tolerance);
auto result = generator.configure_sampling_scale(algorithm, tolerance, time_step);
auto result = generator.configure_sampling_scale(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingScaleOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ScaleSampling](/reference/sdk/models/s#ScaleSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## configureSamplingScaleVec {#configureSamplingScaleVec}

Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.configureSamplingScaleVec();
const result = generator.configureSamplingScaleVec(algorithm);
const result = generator.configureSamplingScaleVec(algorithm, tolerance);
const result = generator.configureSamplingScaleVec(algorithm, tolerance, timeStep);
const result = generator.configureSamplingScaleVec(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.configureSamplingScaleVec(options);
```

```csharp [C#]
var result = generator.ConfigureSamplingScaleVec();
var result = generator.ConfigureSamplingScaleVec(algorithm);
var result = generator.ConfigureSamplingScaleVec(algorithm, tolerance);
var result = generator.ConfigureSamplingScaleVec(algorithm, tolerance, timeStep);
var result = generator.ConfigureSamplingScaleVec(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.configureSamplingScaleVec();
var result = generator.configureSamplingScaleVec(algorithm);
var result = generator.configureSamplingScaleVec(algorithm, tolerance);
var result = generator.configureSamplingScaleVec(algorithm, tolerance, timeStep);
var result = generator.configureSamplingScaleVec(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.configure_sampling_scale_vec()
result = generator.configure_sampling_scale_vec(algorithm)
result = generator.configure_sampling_scale_vec(algorithm, tolerance)
result = generator.configure_sampling_scale_vec(algorithm, tolerance, timeStep)
result = generator.configure_sampling_scale_vec(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.ConfigureSamplingScaleVec(ctx, options.SamplingScaleVecOptions{})
```

```rust [Rust]
let result = generator.configure_sampling_scale_vec(SamplingScaleVecOptions::default())?;
```

```cpp [C++]
auto result = generator.configure_sampling_scale_vec();
auto result = generator.configure_sampling_scale_vec(algorithm);
auto result = generator.configure_sampling_scale_vec(algorithm, tolerance);
auto result = generator.configure_sampling_scale_vec(algorithm, tolerance, time_step);
auto result = generator.configure_sampling_scale_vec(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingScaleVecOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ScaleVecSampling](/reference/sdk/models/s#ScaleVecSampling) \| `null`   |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## contextInfo {#contextInfo}

Return the generator context metadata, log and tracked dependencies.

::: code-group

```ts [TypeScript]
const result = generator.contextInfo();
```

```ts [WebAssembly]
const result = generator.contextInfo();
```

```csharp [C#]
var result = generator.ContextInfo();
```

```java [Java]
var result = generator.contextInfo();
```

```python [Python]
result = generator.context_info()
```

```go [Go]
result, _, err := generator.ContextInfo(ctx)
```

```rust [Rust]
let result = generator.context_info()?;
```

```cpp [C++]
auto result = generator.context_info();
```

:::

**Returns** [GeneratorContextInfo](/reference/sdk/models/g#GeneratorContextInfo): The generator context metadata

## controlPointAt {#controlPointAt}

Return the control point active in the loaded beatmap at a time.

::: code-group

```ts [TypeScript]
const result = generator.controlPointAt(time);
```

```ts [WebAssembly]
const result = generator.controlPointAt(options);
```

```csharp [C#]
var result = generator.ControlPointAt(time);
```

```java [Java]
var result = generator.controlPointAt(time);
```

```python [Python]
result = generator.control_point_at(time)
```

```go [Go]
result, _, err := generator.ControlPointAt(ctx, options.TimeOptions{Time: time})
```

```rust [Rust]
let result = generator.control_point_at(TimeOptions::new(time))?;
```

```cpp [C++]
auto result = generator.control_point_at(time);
```

:::

**Parameters** (the fields of `TimeOptions`)

| Name                                                                        | Type     | Required | Description               |
| --------------------------------------------------------------------------- | -------- | -------- | ------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number` | yes      | The time in milliseconds. |

**Returns** [ControlPoint](/reference/sdk/models/c#ControlPoint): The active control point, or null

## controlPoints {#controlPoints}

Return all control points from the loaded beatmap.

::: code-group

```ts [TypeScript]
const result = generator.controlPoints();
```

```ts [WebAssembly]
const result = generator.controlPoints();
```

```csharp [C#]
var result = generator.ControlPoints();
```

```java [Java]
var result = generator.controlPoints();
```

```python [Python]
result = generator.control_points()
```

```go [Go]
result, _, err := generator.ControlPoints(ctx)
```

```rust [Rust]
let result = generator.control_points()?;
```

```cpp [C++]
auto result = generator.control_points();
```

:::

**Returns** [ControlPointsResult](/reference/sdk/models/c#ControlPointsResult): The active beatmap's control points

## createAudio {#createAudio}

Create an audio client bound to this generator's runtime.

::: code-group

```ts [TypeScript]
const result = generator.createAudio();
```

```ts [WebAssembly]
const result = generator.createAudio();
```

```csharp [C#]
var result = generator.CreateAudio();
```

```java [Java]
var result = generator.createAudio();
```

```python [Python]
result = generator.create_audio()
```

```go [Go]
result, _, err := generator.CreateAudio(ctx)
```

```rust [Rust]
let result = generator.create_audio()?;
```

```cpp [C++]
auto result = generator.create_audio();
```

:::

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The audio client is ready

## createBeatmap {#createBeatmap}

Create a beatmap value from typed fields and return the runtime Beatmap client.

::: code-group

```ts [TypeScript]
const result = generator.createBeatmap();
const result = generator.createBeatmap(approachRate);
const result = generator.createBeatmap(approachRate, options);
```

```ts [WebAssembly]
const result = generator.createBeatmap(options);
```

```csharp [C#]
var result = generator.CreateBeatmap();
var result = generator.CreateBeatmap(approachRate);
var result = generator.CreateBeatmap(approachRate, options);
```

```java [Java]
var result = generator.createBeatmap();
var result = generator.createBeatmap(approachRate);
var result = generator.createBeatmap(approachRate, options);
```

```python [Python]
result = generator.create_beatmap()
result = generator.create_beatmap(approachRate)
result = generator.create_beatmap(approachRate, options)
```

```go [Go]
result, _, err := generator.CreateBeatmap(ctx, options.BeatmapCreateOptions{})
```

```rust [Rust]
let result = generator.create_beatmap(BeatmapCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_beatmap();
auto result = generator.create_beatmap(approach_rate);
auto result = generator.create_beatmap(approach_rate, options);
```

:::

**Parameters** (the fields of `BeatmapCreateOptions`)

| Name                                                                                                                          | Type                                                   | Required | Description                                                  |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------ |
| `approachRate` (TypeScript, WebAssembly, Java, Python) · `ApproachRate` (C#, Go) · `approach_rate` (Rust, C++)                | `number`                                               |          | Approach rate.                                               |
| `artist` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Artist` (C#, Go)                                               | `string`                                               |          | The map artist.                                              |
| `artistUnicode` (TypeScript, WebAssembly, Java, Python) · `ArtistUnicode` (C#, Go) · `artist_unicode` (Rust, C++)             | `string`                                               |          | The map artist in its original script.                       |
| `audioFilename` (TypeScript, WebAssembly, Java, Python) · `AudioFilename` (C#, Go) · `audio_filename` (Rust, C++)             | `string`                                               |          | The audio filename.                                          |
| `audioLeadIn` (TypeScript, WebAssembly, Java, Python) · `AudioLeadIn` (C#, Go) · `audio_lead_in` (Rust, C++)                  | `number`                                               |          | `[General]` `AudioLeadIn` in milliseconds.                   |
| `backgroundPath` (TypeScript, WebAssembly, Java, Python) · `BackgroundPath` (C#, Go) · `background_path` (Rust, C++)          | `string` \| `null`                                     |          | The mapset background filename.                              |
| `beatmapSetId` (TypeScript, WebAssembly, Java, Python) · `BeatmapSetId` (C#, Go) · `beatmap_set_id` (Rust, C++)               | `integer`                                              |          | The beatmap set id.                                          |
| `bookmarks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bookmarks` (C#, Go)                                         | `number`[]                                             |          | Editor bookmark timestamps.                                  |
| `breaks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Breaks` (C#, Go)                                               | [BeatmapBreak](/reference/sdk/models/b#BeatmapBreak)[] |          | Break intervals.                                             |
| `circleSize` (TypeScript, WebAssembly, Java, Python) · `CircleSize` (C#, Go) · `circle_size` (Rust, C++)                      | `number`                                               |          | Circle size.                                                 |
| `comboColors` (TypeScript, WebAssembly, Java, Python) · `ComboColors` (C#, Go) · `combo_colors` (Rust, C++)                   | [Color4](/reference/sdk/models/c#Color4)[]             |          | Combo colors.                                                |
| `creator` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Creator` (C#, Go)                                             | `string`                                               |          | The map creator.                                             |
| `formatVersion` (TypeScript, WebAssembly, Java, Python) · `FormatVersion` (C#, Go) · `format_version` (Rust, C++)             | `integer`                                              |          | The `.osu` format version.                                   |
| `hitObjects` (TypeScript, WebAssembly, Java, Python) · `HitObjects` (C#, Go) · `hit_objects` (Rust, C++)                      | [HitObject](/reference/sdk/models/h#HitObject)[]       |          | Hit objects.                                                 |
| `hpDrainRate` (TypeScript, WebAssembly, Java, Python) · `HpDrainRate` (C#, Go) · `hp_drain_rate` (Rust, C++)                  | `number`                                               |          | HP drain rate.                                               |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                                                       | `integer`                                              |          | The beatmap id.                                              |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)                                                   | `integer`                                              |          | The ruleset mode.                                            |
| `overallDifficulty` (TypeScript, WebAssembly, Java, Python) · `OverallDifficulty` (C#, Go) · `overall_difficulty` (Rust, C++) | `number`                                               |          | Overall difficulty.                                          |
| `previewTime` (TypeScript, WebAssembly, Java, Python) · `PreviewTime` (C#, Go) · `preview_time` (Rust, C++)                   | `number`                                               |          | `[General]` `PreviewTime` in milliseconds (`-1` when unset). |
| `sliderMultiplier` (TypeScript, WebAssembly, Java, Python) · `SliderMultiplier` (C#, Go) · `slider_multiplier` (Rust, C++)    | `number`                                               |          | Slider velocity multiplier.                                  |
| `sliderTickRate` (TypeScript, WebAssembly, Java, Python) · `SliderTickRate` (C#, Go) · `slider_tick_rate` (Rust, C++)         | `number`                                               |          | Slider tick rate.                                            |
| `source` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Source` (C#, Go)                                               | `string`                                               |          | The map's source.                                            |
| `stackLeniency` (TypeScript, WebAssembly, Java, Python) · `StackLeniency` (C#, Go) · `stack_leniency` (Rust, C++)             | `number`                                               |          | Stack leniency.                                              |
| `tags` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tags` (C#, Go)                                                   | `string`                                               |          | The map's tags.                                              |
| `timingPoints` (TypeScript, WebAssembly, Java, Python) · `TimingPoints` (C#, Go) · `timing_points` (Rust, C++)                | [ControlPoint](/reference/sdk/models/c#ControlPoint)[] |          | Timing points.                                               |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                                 | `string`                                               |          | The map title.                                               |
| `titleUnicode` (TypeScript, WebAssembly, Java, Python) · `TitleUnicode` (C#, Go) · `title_unicode` (Rust, C++)                | `string`                                               |          | The map title in its original script.                        |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go)                                             | `string`                                               |          | The difficulty name.                                         |

**Returns** [Beatmap](/reference/sdk/models/b#Beatmap): Create a beatmap value from typed fields and return the runtime Beatmap client.

## createCamera2d {#createCamera2d}

Create an empty 2D camera value for use in a world.

::: code-group

```ts [TypeScript]
const result = generator.createCamera2d();
const result = generator.createCamera2d(index);
const result = generator.createCamera2d(index, options);
```

```ts [WebAssembly]
const result = generator.createCamera2d(options);
```

```csharp [C#]
var result = generator.CreateCamera2d();
var result = generator.CreateCamera2d(index);
var result = generator.CreateCamera2d(index, options);
```

```java [Java]
var result = generator.createCamera2d();
var result = generator.createCamera2d(index);
var result = generator.createCamera2d(index, options);
```

```python [Python]
result = generator.create_camera2d()
result = generator.create_camera2d(index)
result = generator.create_camera2d(index, options)
```

```go [Go]
result, _, err := generator.CreateCamera2d(ctx, options.GeneratorCamera2dCreateOptions{})
```

```rust [Rust]
let result = generator.create_camera2d(GeneratorCamera2dCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_camera2d();
auto result = generator.create_camera2d(index);
auto result = generator.create_camera2d(index, options);
```

:::

**Parameters** (the fields of `GeneratorCamera2dCreateOptions`)

| Name                                                                          | Type                | Required | Description                                    |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | An optional camera selection index.            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional camera name for generator lookups. |

**Returns** [Camera2d](/reference/sdk/models/c#Camera2d): A new 2D camera value

## createCamera3d {#createCamera3d}

Create an empty 3D camera value for use in a world.

::: code-group

```ts [TypeScript]
const result = generator.createCamera3d();
const result = generator.createCamera3d(index);
const result = generator.createCamera3d(index, options);
```

```ts [WebAssembly]
const result = generator.createCamera3d(options);
```

```csharp [C#]
var result = generator.CreateCamera3d();
var result = generator.CreateCamera3d(index);
var result = generator.CreateCamera3d(index, options);
```

```java [Java]
var result = generator.createCamera3d();
var result = generator.createCamera3d(index);
var result = generator.createCamera3d(index, options);
```

```python [Python]
result = generator.create_camera3d()
result = generator.create_camera3d(index)
result = generator.create_camera3d(index, options)
```

```go [Go]
result, _, err := generator.CreateCamera3d(ctx, options.GeneratorCamera3dCreateOptions{})
```

```rust [Rust]
let result = generator.create_camera3d(GeneratorCamera3dCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_camera3d();
auto result = generator.create_camera3d(index);
auto result = generator.create_camera3d(index, options);
```

:::

**Parameters** (the fields of `GeneratorCamera3dCreateOptions`)

| Name                                                                                  | Type                                                                   | Required | Description                                         |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)         | `integer` \| `null`                                                    |          | An optional camera selection index.                 |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)           | [Camera3dKind](/reference/sdk/models/c#Camera3dKind) \| `null`         |          | The 3D projection kind (default perspective).       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` \| `null`                                                     |          | An optional camera name for generator lookups.      |
| `occlusion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Occlusion` (C#, Go) | [OcclusionOptions](/reference/sdk/models/o#OcclusionOptions) \| `null` |          | Occlusion culling / hidden-surface removal options. |

**Returns** [Camera3d](/reference/sdk/models/c#Camera3d): A new 3D camera value

## createCommandLoop {#createCommandLoop}

Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.

::: code-group

```ts [TypeScript]
const result = generator.createCommandLoop(count);
const result = generator.createCommandLoop(count, startTime);
const result = generator.createCommandLoop(count, startTime, kinds);
```

```ts [WebAssembly]
const result = generator.createCommandLoop(options);
```

```csharp [C#]
var result = generator.CreateCommandLoop(count);
var result = generator.CreateCommandLoop(count, startTime);
var result = generator.CreateCommandLoop(count, startTime, kinds);
```

```java [Java]
var result = generator.createCommandLoop(count);
var result = generator.createCommandLoop(count, startTime);
var result = generator.createCommandLoop(count, startTime, kinds);
```

```python [Python]
result = generator.create_command_loop(count)
result = generator.create_command_loop(count, startTime)
result = generator.create_command_loop(count, startTime, kinds)
```

```go [Go]
result, _, err := generator.CreateCommandLoop(ctx, options.CommandLoopCreateOptions{Count: count})
```

```rust [Rust]
let result = generator.create_command_loop(CommandLoopCreateOptions::new(count))?;
```

```cpp [C++]
auto result = generator.create_command_loop(count);
auto result = generator.create_command_loop(count, start_time);
auto result = generator.create_command_loop(count, start_time, kinds);
```

:::

**Parameters** (the fields of `CommandLoopCreateOptions`)

| Name                                                                                                  | Type                                                                     | Required | Description                                                               |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `integer`                                                                | yes      | How many times the loop repeats.                                          |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)                         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to wrap (default: every top-level command).             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` \| `null`                                                       |          | The loop start time in milliseconds (default: the first wrapped command). |

**Returns** [CommandLoop](/reference/sdk/models/c#CommandLoop): The command loop

## createCommandOffset {#createCommandOffset}

Create a time offset for generated commands (every command, or the listed kinds).

::: code-group

```ts [TypeScript]
const result = generator.createCommandOffset(offset);
const result = generator.createCommandOffset(offset, kinds);
```

```ts [WebAssembly]
const result = generator.createCommandOffset(options);
```

```csharp [C#]
var result = generator.CreateCommandOffset(offset);
var result = generator.CreateCommandOffset(offset, kinds);
```

```java [Java]
var result = generator.createCommandOffset(offset);
var result = generator.createCommandOffset(offset, kinds);
```

```python [Python]
result = generator.create_command_offset(offset)
result = generator.create_command_offset(offset, kinds)
```

```go [Go]
result, _, err := generator.CreateCommandOffset(ctx, options.CommandOffsetCreateOptions{Offset: offset})
```

```rust [Rust]
let result = generator.create_command_offset(CommandOffsetCreateOptions::new(offset))?;
```

```cpp [C++]
auto result = generator.create_command_offset(offset);
auto result = generator.create_command_offset(offset, kinds);
```

:::

**Parameters** (the fields of `CommandOffsetCreateOptions`)

| Name                                                                            | Type                                                                     | Required | Description                                          |
| ------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ---------------------------------------------------- |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)   | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to shift (default: every command). |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go) | `number`                                                                 | yes      | The offset in milliseconds.                          |

**Returns** [CommandOffset](/reference/sdk/models/c#CommandOffset): The command offset

## createControlPoint {#createControlPoint}

Create a control-point value from typed fields and return the runtime ControlPoint client.

::: code-group

```ts [TypeScript]
const result = generator.createControlPoint();
const result = generator.createControlPoint(beatDuration);
const result = generator.createControlPoint(beatDuration, options);
```

```ts [WebAssembly]
const result = generator.createControlPoint(options);
```

```csharp [C#]
var result = generator.CreateControlPoint();
var result = generator.CreateControlPoint(beatDuration);
var result = generator.CreateControlPoint(beatDuration, options);
```

```java [Java]
var result = generator.createControlPoint();
var result = generator.createControlPoint(beatDuration);
var result = generator.createControlPoint(beatDuration, options);
```

```python [Python]
result = generator.create_control_point()
result = generator.create_control_point(beatDuration)
result = generator.create_control_point(beatDuration, options)
```

```go [Go]
result, _, err := generator.CreateControlPoint(ctx, options.ControlPointCreateOptions{})
```

```rust [Rust]
let result = generator.create_control_point(ControlPointCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_control_point();
auto result = generator.create_control_point(beat_duration);
auto result = generator.create_control_point(beat_duration, options);
```

:::

**Parameters** (the fields of `ControlPointCreateOptions`)

| Name                                                                                                                         | Type                                           | Required | Description                             |
| ---------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------------------------------- |
| `beatDuration` (TypeScript, WebAssembly, Java, Python) · `BeatDuration` (C#, Go) · `beat_duration` (Rust, C++)               | `number`                                       |          | Beat duration in milliseconds.          |
| `beatPerMeasure` (TypeScript, WebAssembly, Java, Python) · `BeatPerMeasure` (C#, Go) · `beat_per_measure` (Rust, C++)        | `integer`                                      |          | Beats per measure.                      |
| `customSampleSet` (TypeScript, WebAssembly, Java, Python) · `CustomSampleSet` (C#, Go) · `custom_sample_set` (Rust, C++)     | `integer`                                      |          | The custom sample-set index.            |
| `effectFlags` (TypeScript, WebAssembly, Java, Python) · `EffectFlags` (C#, Go) · `effect_flags` (Rust, C++)                  | `integer`                                      |          | The osu! effect flags bitfield.         |
| `isKiai` (TypeScript, WebAssembly, Java, Python) · `IsKiai` (C#, Go) · `is_kiai` (Rust, C++)                                 | `boolean`                                      |          | Whether kiai time is active.            |
| `omitFirstBarLine` (TypeScript, WebAssembly, Java, Python) · `OmitFirstBarLine` (C#, Go) · `omit_first_bar_line` (Rust, C++) | `boolean`                                      |          | Whether the first bar line is omitted.  |
| `sampleSet` (TypeScript, WebAssembly, Java, Python) · `SampleSet` (C#, Go) · `sample_set` (Rust, C++)                        | [SampleSet](/reference/sdk/models/s#SampleSet) |          | The sample set.                         |
| `speedMultiplier` (TypeScript, WebAssembly, Java, Python) · `SpeedMultiplier` (C#, Go) · `speed_multiplier` (Rust, C++)      | `number`                                       |          | Slider velocity multiplier.             |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                  | `number`                                       |          | The point's start time in milliseconds. |
| `timingChange` (TypeScript, WebAssembly, Java, Python) · `TimingChange` (C#, Go) · `timing_change` (Rust, C++)               | `boolean`                                      |          | Whether this is a red line.             |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                                              | `number`                                       |          | The default sample volume.              |

**Returns** [ControlPoint](/reference/sdk/models/c#ControlPoint): Create a control-point value from typed fields and return the runtime ControlPoint client.

## createEasingIntensity {#createEasingIntensity}

Create an easing intensity for generated commands (every command, or the listed kinds).

::: code-group

```ts [TypeScript]
const result = generator.createEasingIntensity(intensity);
const result = generator.createEasingIntensity(intensity, kinds);
```

```ts [WebAssembly]
const result = generator.createEasingIntensity(options);
```

```csharp [C#]
var result = generator.CreateEasingIntensity(intensity);
var result = generator.CreateEasingIntensity(intensity, kinds);
```

```java [Java]
var result = generator.createEasingIntensity(intensity);
var result = generator.createEasingIntensity(intensity, kinds);
```

```python [Python]
result = generator.create_easing_intensity(intensity)
result = generator.create_easing_intensity(intensity, kinds)
```

```go [Go]
result, _, err := generator.CreateEasingIntensity(ctx, options.EasingIntensityCreateOptions{Intensity: intensity})
```

```rust [Rust]
let result = generator.create_easing_intensity(EasingIntensityCreateOptions::new(intensity))?;
```

```cpp [C++]
auto result = generator.create_easing_intensity(intensity);
auto result = generator.create_easing_intensity(intensity, kinds);
```

:::

**Parameters** (the fields of `EasingIntensityCreateOptions`)

| Name                                                                                  | Type                                                                     | Required | Description                                            |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------ |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go) | `number`                                                                 | yes      | The easing intensity.                                  |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to re-ease (default: every command). |

**Returns** [EasingIntensity](/reference/sdk/models/e#EasingIntensity): The easing intensity

## createGenerateFilter {#createGenerateFilter}

Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.

::: code-group

```ts [TypeScript]
const result = generator.createGenerateFilter();
const result = generator.createGenerateFilter(names);
const result = generator.createGenerateFilter(names, options);
```

```ts [WebAssembly]
const result = generator.createGenerateFilter(options);
```

```csharp [C#]
var result = generator.CreateGenerateFilter();
var result = generator.CreateGenerateFilter(names);
var result = generator.CreateGenerateFilter(names, options);
```

```java [Java]
var result = generator.createGenerateFilter();
var result = generator.createGenerateFilter(names);
var result = generator.createGenerateFilter(names, options);
```

```python [Python]
result = generator.create_generate_filter()
result = generator.create_generate_filter(names)
result = generator.create_generate_filter(names, options)
```

```go [Go]
result, _, err := generator.CreateGenerateFilter(ctx, options.GenerateFilterCreateOptions{})
```

```rust [Rust]
let result = generator.create_generate_filter(GenerateFilterCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_generate_filter();
auto result = generator.create_generate_filter(names);
auto result = generator.create_generate_filter(names, options);
```

:::

**Parameters** (the fields of `GenerateFilterCreateOptions`)

| Name                                                                                                           | Type                                                                     | Required | Description                   |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ----------------------------- |
| `ids` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ids` (C#, Go)                                      | `integer`[]                                                              |          | Stored object ids.            |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)                                  | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | Command kinds.                |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go)                                | `string`[]                                                               |          | Storyboard layer identifiers. |
| `names` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Names` (C#, Go)                                  | `string`[]                                                               |          | Sprite or object names.       |
| `texturePaths` (TypeScript, WebAssembly, Java, Python) · `TexturePaths` (C#, Go) · `texture_paths` (Rust, C++) | `string`[]                                                               |          | Sprite texture paths.         |

**Returns** [GenerateFilter](/reference/sdk/models/g#GenerateFilter): The generate filter

## createGenerateOptions {#createGenerateOptions}

Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.

::: code-group

```ts [TypeScript]
const result = generator.createGenerateOptions();
const result = generator.createGenerateOptions(sampling);
const result = generator.createGenerateOptions(sampling, timeStep);
const result = generator.createGenerateOptions(sampling, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createGenerateOptions(options);
```

```csharp [C#]
var result = generator.CreateGenerateOptions();
var result = generator.CreateGenerateOptions(sampling);
var result = generator.CreateGenerateOptions(sampling, timeStep);
var result = generator.CreateGenerateOptions(sampling, timeStep, options);
```

```java [Java]
var result = generator.createGenerateOptions();
var result = generator.createGenerateOptions(sampling);
var result = generator.createGenerateOptions(sampling, timeStep);
var result = generator.createGenerateOptions(sampling, timeStep, options);
```

```python [Python]
result = generator.create_generate_options()
result = generator.create_generate_options(sampling)
result = generator.create_generate_options(sampling, timeStep)
result = generator.create_generate_options(sampling, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateGenerateOptions(ctx, options.GenerateOptionsCreateOptions{})
```

```rust [Rust]
let result = generator.create_generate_options(GenerateOptionsCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_generate_options();
auto result = generator.create_generate_options(sampling);
auto result = generator.create_generate_options(sampling, time_step);
auto result = generator.create_generate_options(sampling, time_step, options);
```

:::

**Parameters** (the fields of `GenerateOptionsCreateOptions`)

| Name                                                                                                                                                    | Type                                                                   | Required | Description                                                                                                                           |
| ------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `adobeDiskCache` (TypeScript, WebAssembly, Java, Python) · `AdobeDiskCache` (C#, Go) · `adobe_disk_cache` (Rust, C++)                                   | `boolean`                                                              |          | Use Adobe After Effects disk-cache composition frames (default true).                                                                 |
| `adobeDiskCacheDirectories` (TypeScript, WebAssembly, Java, Python) · `AdobeDiskCacheDirectories` (C#, Go) · `adobe_disk_cache_directories` (Rust, C++) | `string`[]                                                             |          | Additional Adobe After Effects disk-cache folders to search.                                                                          |
| `adobeDiskCacheDirectory` (TypeScript, WebAssembly, Java, Python) · `AdobeDiskCacheDirectory` (C#, Go) · `adobe_disk_cache_directory` (Rust, C++)       | `string` \| `null`                                                     |          | Adobe After Effects disk-cache folder (created when missing).                                                                         |
| `animationScale` (TypeScript, WebAssembly, Java, Python) · `AnimationScale` (C#, Go) · `animation_scale` (Rust, C++)                                    | `number` \| `null`                                                     |          | Render resolution multiplier for generated animation frames.                                                                          |
| `backend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                                       | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend)         |          | Processing backend preference (`auto`/`cpu`/`gpu`).                                                                                   |
| `cache` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cache` (C#, Go)                                                                           | `boolean`                                                              |          | Cache generated results in the shared memory/disk cache (true by default; false disables cache reads and writes).                     |
| `cacheDirectories` (TypeScript, WebAssembly, Java, Python) · `CacheDirectories` (C#, Go) · `cache_directories` (Rust, C++)                              | `string`[]                                                             |          | Cache folder paths.                                                                                                                   |
| `cpuCores` (TypeScript, WebAssembly, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                                      | `integer`[]                                                            |          | Explicit logical CPU core indices.                                                                                                    |
| `diskCache` (TypeScript, WebAssembly, Java, Python) · `DiskCache` (C#, Go) · `disk_cache` (Rust, C++)                                                   | `boolean`                                                              |          | Store generated artifacts in a disk cache.                                                                                            |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)                                                | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`             |          | Converts selected easings into sampled linear commands (disabled by default).                                                         |
| `easingIntensities` (TypeScript, WebAssembly, Java, Python) · `EasingIntensities` (C#, Go) · `easing_intensities` (Rust, C++)                           | [EasingIntensity](/reference/sdk/models/e#EasingIntensity)[]           |          | Easing intensities, from `Generator.createEasingIntensity`.                                                                           |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                                       | [GenerateFilter](/reference/sdk/models/g#GenerateFilter) \| `null`     |          | What to drop, from `Generator.createGenerateFilter`.                                                                                  |
| `gpuAdapter` (TypeScript, WebAssembly, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                                                | `string` \| `null`                                                     |          | Preferred GPU adapter name substring.                                                                                                 |
| `gpuIndex` (TypeScript, WebAssembly, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                                      | `integer` \| `null`                                                    |          | Explicit GPU adapter index.                                                                                                           |
| `hardwareAcceleration` (TypeScript, WebAssembly, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++)                  | `boolean`                                                              |          | Enable GPU hardware acceleration where available (default true; false forces CPU processing and reports GPU-only effects as skipped). |
| `include` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Include` (C#, Go)                                                                       | [GenerateFilter](/reference/sdk/models/g#GenerateFilter) \| `null`     |          | What to keep, from `Generator.createGenerateFilter`.                                                                                  |
| `loops` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Loops` (C#, Go)                                                                           | [CommandLoop](/reference/sdk/models/c#CommandLoop)[]                   |          | Loop groups, from `Generator.createCommandLoop`.                                                                                      |
| `maxCpuCores` (TypeScript, WebAssembly, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                                            | `integer` \| `null`                                                    |          | Maximum CPU worker threads.                                                                                                           |
| `maxGpuFrames` (TypeScript, WebAssembly, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                                         | `integer` \| `null`                                                    |          | Maximum GPU frames allowed in flight.                                                                                                 |
| `maxGpuVramMb` (TypeScript, WebAssembly, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                                        | `integer` \| `null`                                                    |          | Maximum GPU VRAM budget in MiB.                                                                                                       |
| `maxMemoryMb` (TypeScript, WebAssembly, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                                            | `integer` \| `null`                                                    |          | Maximum CPU memory budget in MiB.                                                                                                     |
| `multithreaded` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Multithreaded` (C#, Go)                                                           | `boolean`                                                              |          | Generate concurrently with multiple threads (default `true`).                                                                         |
| `occlusion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Occlusion` (C#, Go)                                                                   | [OcclusionOptions](/reference/sdk/models/o#OcclusionOptions) \| `null` |          | Occlusion culling / hidden-surface removal / visible-surface determination options applied to the bake.                               |
| `offsets` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offsets` (C#, Go)                                                                       | [CommandOffset](/reference/sdk/models/c#CommandOffset)[]               |          | Time offsets, from `Generator.createCommandOffset`.                                                                                   |
| `projection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Projection` (C#, Go)                                                                 | [AeProjectionMode](/reference/sdk/models/a#AeProjectionMode)           |          | How 3D layers and cameras are projected (`auto`/`flat2d`/ `orthographic`/`perspective`).                                              |
| `projectionDepthFade` (TypeScript, WebAssembly, Java, Python) · `ProjectionDepthFade` (C#, Go) · `projection_depth_fade` (Rust, C++)                    | `boolean`                                                              |          | Fade/clip layers near or behind the camera (default true).                                                                            |
| `projectionWarp` (TypeScript, WebAssembly, Java, Python) · `ProjectionWarp` (C#, Go) · `projection_warp` (Rust, C++)                                    | `boolean`                                                              |          | Perspective-correctly warp baked 3D textures into screen space (default true).                                                        |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                                                     | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null`   |          | The command sampling, from `Generator.createSampling`.                                                                                |
| `spriteScale` (TypeScript, WebAssembly, Java, Python) · `SpriteScale` (C#, Go) · `sprite_scale` (Rust, C++)                                             | `number` \| `null`                                                     |          | Render resolution multiplier for generated sprites.                                                                                   |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                                                      | `number` \| `null`                                                     |          | The sample step in milliseconds for baked objects.                                                                                    |

**Returns** [GenerateOptions](/reference/sdk/models/g#GenerateOptions): The generate options

## createGroup {#createGroup}

Create an anonymous nested child group beneath a layer selected like getLayer.

::: code-group

```ts [TypeScript]
const result = generator.createGroup();
const result = generator.createGroup(name);
const result = generator.createGroup(name, osbLayer);
const result = generator.createGroup(name, osbLayer, options);
```

```ts [WebAssembly]
const result = generator.createGroup(options);
```

```csharp [C#]
var result = generator.CreateGroup();
var result = generator.CreateGroup(name);
var result = generator.CreateGroup(name, osbLayer);
var result = generator.CreateGroup(name, osbLayer, options);
```

```java [Java]
var result = generator.createGroup();
var result = generator.createGroup(name);
var result = generator.createGroup(name, osbLayer);
var result = generator.createGroup(name, osbLayer, options);
```

```python [Python]
result = generator.create_group()
result = generator.create_group(name)
result = generator.create_group(name, osbLayer)
result = generator.create_group(name, osbLayer, options)
```

```go [Go]
result, _, err := generator.CreateGroup(ctx, options.LayerHandleOptions{})
```

```rust [Rust]
let result = generator.create_group(LayerHandleOptions::default())?;
```

```cpp [C++]
auto result = generator.create_group();
auto result = generator.create_group(name);
auto result = generator.create_group(name, osb_layer);
auto result = generator.create_group(name, osb_layer, options);
```

:::

**Parameters** (the fields of `LayerHandleOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up, optionally constrained by `osbLayer`.                                                                                                                                                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients when binding a layer value.                                                                                                                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use.                                                                                                                                                   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`. |

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The created group handle

## createNode2d {#createNode2d}

Create an empty 2D group node with an optional layer and name.

::: code-group

```ts [TypeScript]
const result = generator.createNode2d();
const result = generator.createNode2d(layer);
const result = generator.createNode2d(layer, name);
```

```ts [WebAssembly]
const result = generator.createNode2d(options);
```

```csharp [C#]
var result = generator.CreateNode2d();
var result = generator.CreateNode2d(layer);
var result = generator.CreateNode2d(layer, name);
```

```java [Java]
var result = generator.createNode2d();
var result = generator.createNode2d(layer);
var result = generator.createNode2d(layer, name);
```

```python [Python]
result = generator.create_node2d()
result = generator.create_node2d(layer)
result = generator.create_node2d(layer, name)
```

```go [Go]
result, _, err := generator.CreateNode2d(ctx, options.Node2dCreateOptions{})
```

```rust [Rust]
let result = generator.create_node2d(Node2dCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_node2d();
auto result = generator.create_node2d(layer);
auto result = generator.create_node2d(layer, name);
```

:::

**Parameters** (the fields of `Node2dCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An existing storyboard layer handle to bind the node to.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | A label for debugging.                                                   |

**Returns** [Node2d](/reference/sdk/models/n#Node2d): A new 2D group node value

## createNode3d {#createNode3d}

Create an empty 3D group node with an optional layer and name.

::: code-group

```ts [TypeScript]
const result = generator.createNode3d();
const result = generator.createNode3d(layer);
const result = generator.createNode3d(layer, name);
```

```ts [WebAssembly]
const result = generator.createNode3d(options);
```

```csharp [C#]
var result = generator.CreateNode3d();
var result = generator.CreateNode3d(layer);
var result = generator.CreateNode3d(layer, name);
```

```java [Java]
var result = generator.createNode3d();
var result = generator.createNode3d(layer);
var result = generator.createNode3d(layer, name);
```

```python [Python]
result = generator.create_node3d()
result = generator.create_node3d(layer)
result = generator.create_node3d(layer, name)
```

```go [Go]
result, _, err := generator.CreateNode3d(ctx, options.Node3dCreateOptions{})
```

```rust [Rust]
let result = generator.create_node3d(Node3dCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_node3d();
auto result = generator.create_node3d(layer);
auto result = generator.create_node3d(layer, name);
```

:::

**Parameters** (the fields of `Node3dCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An existing storyboard layer handle to bind the node to.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | A label for debugging.                                                   |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): A new 3D group node value

## createObject2d {#createObject2d}

Create an empty 2D object value.

::: code-group

```ts [TypeScript]
const result = generator.createObject2d();
const result = generator.createObject2d(layer);
const result = generator.createObject2d(layer, name);
```

```ts [WebAssembly]
const result = generator.createObject2d(options);
```

```csharp [C#]
var result = generator.CreateObject2d();
var result = generator.CreateObject2d(layer);
var result = generator.CreateObject2d(layer, name);
```

```java [Java]
var result = generator.createObject2d();
var result = generator.createObject2d(layer);
var result = generator.createObject2d(layer, name);
```

```python [Python]
result = generator.create_object2d()
result = generator.create_object2d(layer)
result = generator.create_object2d(layer, name)
```

```go [Go]
result, _, err := generator.CreateObject2d(ctx, options.Node2dCreateOptions{})
```

```rust [Rust]
let result = generator.create_object2d(Node2dCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_object2d();
auto result = generator.create_object2d(layer);
auto result = generator.create_object2d(layer, name);
```

:::

**Parameters** (the fields of `Node2dCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An existing storyboard layer handle to bind the node to.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | A label for debugging.                                                   |

**Returns** [Object2d](/reference/sdk/models/o#Object2d): Create an empty 2D object value.

## createObject3d {#createObject3d}

Create an empty 3D object value.

::: code-group

```ts [TypeScript]
const result = generator.createObject3d();
const result = generator.createObject3d(layer);
const result = generator.createObject3d(layer, name);
```

```ts [WebAssembly]
const result = generator.createObject3d(options);
```

```csharp [C#]
var result = generator.CreateObject3d();
var result = generator.CreateObject3d(layer);
var result = generator.CreateObject3d(layer, name);
```

```java [Java]
var result = generator.createObject3d();
var result = generator.createObject3d(layer);
var result = generator.createObject3d(layer, name);
```

```python [Python]
result = generator.create_object3d()
result = generator.create_object3d(layer)
result = generator.create_object3d(layer, name)
```

```go [Go]
result, _, err := generator.CreateObject3d(ctx, options.Node3dCreateOptions{})
```

```rust [Rust]
let result = generator.create_object3d(Node3dCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_object3d();
auto result = generator.create_object3d(layer);
auto result = generator.create_object3d(layer, name);
```

:::

**Parameters** (the fields of `Node3dCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An existing storyboard layer handle to bind the node to.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | A label for debugging.                                                   |

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Create an empty 3D object value.

## createSampling {#createSampling}

Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.

::: code-group

```ts [TypeScript]
const result = generator.createSampling();
const result = generator.createSampling(algorithm);
const result = generator.createSampling(algorithm, timeStep);
const result = generator.createSampling(algorithm, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSampling(options);
```

```csharp [C#]
var result = generator.CreateSampling();
var result = generator.CreateSampling(algorithm);
var result = generator.CreateSampling(algorithm, timeStep);
var result = generator.CreateSampling(algorithm, timeStep, options);
```

```java [Java]
var result = generator.createSampling();
var result = generator.createSampling(algorithm);
var result = generator.createSampling(algorithm, timeStep);
var result = generator.createSampling(algorithm, timeStep, options);
```

```python [Python]
result = generator.create_sampling()
result = generator.create_sampling(algorithm)
result = generator.create_sampling(algorithm, timeStep)
result = generator.create_sampling(algorithm, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSampling(ctx, options.SamplingOptions{})
```

```rust [Rust]
let result = generator.create_sampling(SamplingOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling();
auto result = generator.create_sampling(algorithm);
auto result = generator.create_sampling(algorithm, time_step);
auto result = generator.create_sampling(algorithm, time_step, options);
```

:::

**Parameters** (the fields of `SamplingOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                   |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------- |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The default reduction algorithm for every kind.                               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [ColorSampling](/reference/sdk/models/c#ColorSampling) \| `null`         |          | `color` sampling.                                                             |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | The default decimal places for every kind.                                    |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts selected easings into sampled linear commands (disabled by default). |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | The default end threshold (ms before the last keyframe kept as sampled).      |
| `fade` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fade` (C#, Go)                                          | [FadeSampling](/reference/sdk/models/f#FadeSampling) \| `null`           |          | `fade` sampling.                                                              |
| `move` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Move` (C#, Go)                                          | [MoveSampling](/reference/sdk/models/m#MoveSampling) \| `null`           |          | `move` sampling.                                                              |
| `moveX` (TypeScript, WebAssembly, Java, Python) · `MoveX` (C#, Go) · `move_x` (Rust, C++)                            | [MoveXSampling](/reference/sdk/models/m#MoveXSampling) \| `null`         |          | `moveX` sampling.                                                             |
| `moveY` (TypeScript, WebAssembly, Java, Python) · `MoveY` (C#, Go) · `move_y` (Rust, C++)                            | [MoveYSampling](/reference/sdk/models/m#MoveYSampling) \| `null`         |          | `moveY` sampling.                                                             |
| `rotate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotate` (C#, Go)                                      | [RotateSampling](/reference/sdk/models/r#RotateSampling) \| `null`       |          | `rotate` sampling.                                                            |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null`     |          | A sampling value to start from; the other fields override it.                 |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [ScaleSampling](/reference/sdk/models/s#ScaleSampling) \| `null`         |          | `scale` sampling.                                                             |
| `scaleVec` (TypeScript, WebAssembly, Java, Python) · `ScaleVec` (C#, Go) · `scale_vec` (Rust, C++)                   | [ScaleVecSampling](/reference/sdk/models/s#ScaleVecSampling) \| `null`   |          | `scaleVec` sampling.                                                          |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | The default jitter smoothing for every kind (off by default).                 |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | The default start threshold (ms from the first keyframe kept as sampled).     |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | The default start and end threshold (ms kept as sampled) for every kind.      |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The default sample step in milliseconds for every kind.                       |

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The command sampling

## createSamplingColor {#createSamplingColor}

Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

::: code-group

```ts [TypeScript]
const result = generator.createSamplingColor();
const result = generator.createSamplingColor(algorithm);
const result = generator.createSamplingColor(algorithm, tolerance);
const result = generator.createSamplingColor(algorithm, tolerance, timeStep);
const result = generator.createSamplingColor(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSamplingColor(options);
```

```csharp [C#]
var result = generator.CreateSamplingColor();
var result = generator.CreateSamplingColor(algorithm);
var result = generator.CreateSamplingColor(algorithm, tolerance);
var result = generator.CreateSamplingColor(algorithm, tolerance, timeStep);
var result = generator.CreateSamplingColor(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.createSamplingColor();
var result = generator.createSamplingColor(algorithm);
var result = generator.createSamplingColor(algorithm, tolerance);
var result = generator.createSamplingColor(algorithm, tolerance, timeStep);
var result = generator.createSamplingColor(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.create_sampling_color()
result = generator.create_sampling_color(algorithm)
result = generator.create_sampling_color(algorithm, tolerance)
result = generator.create_sampling_color(algorithm, tolerance, timeStep)
result = generator.create_sampling_color(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSamplingColor(ctx, options.SamplingColorOptions{})
```

```rust [Rust]
let result = generator.create_sampling_color(SamplingColorOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling_color();
auto result = generator.create_sampling_color(algorithm);
auto result = generator.create_sampling_color(algorithm, tolerance);
auto result = generator.create_sampling_color(algorithm, tolerance, time_step);
auto result = generator.create_sampling_color(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingColorOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ColorSampling](/reference/sdk/models/c#ColorSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [ColorSampling](/reference/sdk/models/c#ColorSampling): The `color` sampling

## createSamplingFade {#createSamplingFade}

Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

::: code-group

```ts [TypeScript]
const result = generator.createSamplingFade();
const result = generator.createSamplingFade(algorithm);
const result = generator.createSamplingFade(algorithm, tolerance);
const result = generator.createSamplingFade(algorithm, tolerance, timeStep);
const result = generator.createSamplingFade(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSamplingFade(options);
```

```csharp [C#]
var result = generator.CreateSamplingFade();
var result = generator.CreateSamplingFade(algorithm);
var result = generator.CreateSamplingFade(algorithm, tolerance);
var result = generator.CreateSamplingFade(algorithm, tolerance, timeStep);
var result = generator.CreateSamplingFade(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.createSamplingFade();
var result = generator.createSamplingFade(algorithm);
var result = generator.createSamplingFade(algorithm, tolerance);
var result = generator.createSamplingFade(algorithm, tolerance, timeStep);
var result = generator.createSamplingFade(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.create_sampling_fade()
result = generator.create_sampling_fade(algorithm)
result = generator.create_sampling_fade(algorithm, tolerance)
result = generator.create_sampling_fade(algorithm, tolerance, timeStep)
result = generator.create_sampling_fade(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSamplingFade(ctx, options.SamplingFadeOptions{})
```

```rust [Rust]
let result = generator.create_sampling_fade(SamplingFadeOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling_fade();
auto result = generator.create_sampling_fade(algorithm);
auto result = generator.create_sampling_fade(algorithm, tolerance);
auto result = generator.create_sampling_fade(algorithm, tolerance, time_step);
auto result = generator.create_sampling_fade(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingFadeOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [FadeSampling](/reference/sdk/models/f#FadeSampling) \| `null`           |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [FadeSampling](/reference/sdk/models/f#FadeSampling): The `fade` sampling

## createSamplingMove {#createSamplingMove}

Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

::: code-group

```ts [TypeScript]
const result = generator.createSamplingMove();
const result = generator.createSamplingMove(algorithm);
const result = generator.createSamplingMove(algorithm, tolerance);
const result = generator.createSamplingMove(algorithm, tolerance, timeStep);
const result = generator.createSamplingMove(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSamplingMove(options);
```

```csharp [C#]
var result = generator.CreateSamplingMove();
var result = generator.CreateSamplingMove(algorithm);
var result = generator.CreateSamplingMove(algorithm, tolerance);
var result = generator.CreateSamplingMove(algorithm, tolerance, timeStep);
var result = generator.CreateSamplingMove(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.createSamplingMove();
var result = generator.createSamplingMove(algorithm);
var result = generator.createSamplingMove(algorithm, tolerance);
var result = generator.createSamplingMove(algorithm, tolerance, timeStep);
var result = generator.createSamplingMove(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.create_sampling_move()
result = generator.create_sampling_move(algorithm)
result = generator.create_sampling_move(algorithm, tolerance)
result = generator.create_sampling_move(algorithm, tolerance, timeStep)
result = generator.create_sampling_move(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSamplingMove(ctx, options.SamplingMoveOptions{})
```

```rust [Rust]
let result = generator.create_sampling_move(SamplingMoveOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling_move();
auto result = generator.create_sampling_move(algorithm);
auto result = generator.create_sampling_move(algorithm, tolerance);
auto result = generator.create_sampling_move(algorithm, tolerance, time_step);
auto result = generator.create_sampling_move(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingMoveOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveSampling](/reference/sdk/models/m#MoveSampling) \| `null`           |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [MoveSampling](/reference/sdk/models/m#MoveSampling): The `move` sampling

## createSamplingMoveX {#createSamplingMoveX}

Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

::: code-group

```ts [TypeScript]
const result = generator.createSamplingMoveX();
const result = generator.createSamplingMoveX(algorithm);
const result = generator.createSamplingMoveX(algorithm, tolerance);
const result = generator.createSamplingMoveX(algorithm, tolerance, timeStep);
const result = generator.createSamplingMoveX(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSamplingMoveX(options);
```

```csharp [C#]
var result = generator.CreateSamplingMoveX();
var result = generator.CreateSamplingMoveX(algorithm);
var result = generator.CreateSamplingMoveX(algorithm, tolerance);
var result = generator.CreateSamplingMoveX(algorithm, tolerance, timeStep);
var result = generator.CreateSamplingMoveX(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.createSamplingMoveX();
var result = generator.createSamplingMoveX(algorithm);
var result = generator.createSamplingMoveX(algorithm, tolerance);
var result = generator.createSamplingMoveX(algorithm, tolerance, timeStep);
var result = generator.createSamplingMoveX(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.create_sampling_move_x()
result = generator.create_sampling_move_x(algorithm)
result = generator.create_sampling_move_x(algorithm, tolerance)
result = generator.create_sampling_move_x(algorithm, tolerance, timeStep)
result = generator.create_sampling_move_x(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSamplingMoveX(ctx, options.SamplingMoveXOptions{})
```

```rust [Rust]
let result = generator.create_sampling_move_x(SamplingMoveXOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling_move_x();
auto result = generator.create_sampling_move_x(algorithm);
auto result = generator.create_sampling_move_x(algorithm, tolerance);
auto result = generator.create_sampling_move_x(algorithm, tolerance, time_step);
auto result = generator.create_sampling_move_x(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingMoveXOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveXSampling](/reference/sdk/models/m#MoveXSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [MoveXSampling](/reference/sdk/models/m#MoveXSampling): The `moveX` sampling

## createSamplingMoveY {#createSamplingMoveY}

Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

::: code-group

```ts [TypeScript]
const result = generator.createSamplingMoveY();
const result = generator.createSamplingMoveY(algorithm);
const result = generator.createSamplingMoveY(algorithm, tolerance);
const result = generator.createSamplingMoveY(algorithm, tolerance, timeStep);
const result = generator.createSamplingMoveY(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSamplingMoveY(options);
```

```csharp [C#]
var result = generator.CreateSamplingMoveY();
var result = generator.CreateSamplingMoveY(algorithm);
var result = generator.CreateSamplingMoveY(algorithm, tolerance);
var result = generator.CreateSamplingMoveY(algorithm, tolerance, timeStep);
var result = generator.CreateSamplingMoveY(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.createSamplingMoveY();
var result = generator.createSamplingMoveY(algorithm);
var result = generator.createSamplingMoveY(algorithm, tolerance);
var result = generator.createSamplingMoveY(algorithm, tolerance, timeStep);
var result = generator.createSamplingMoveY(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.create_sampling_move_y()
result = generator.create_sampling_move_y(algorithm)
result = generator.create_sampling_move_y(algorithm, tolerance)
result = generator.create_sampling_move_y(algorithm, tolerance, timeStep)
result = generator.create_sampling_move_y(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSamplingMoveY(ctx, options.SamplingMoveYOptions{})
```

```rust [Rust]
let result = generator.create_sampling_move_y(SamplingMoveYOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling_move_y();
auto result = generator.create_sampling_move_y(algorithm);
auto result = generator.create_sampling_move_y(algorithm, tolerance);
auto result = generator.create_sampling_move_y(algorithm, tolerance, time_step);
auto result = generator.create_sampling_move_y(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingMoveYOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveYSampling](/reference/sdk/models/m#MoveYSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [MoveYSampling](/reference/sdk/models/m#MoveYSampling): The `moveY` sampling

## createSamplingRotate {#createSamplingRotate}

Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

::: code-group

```ts [TypeScript]
const result = generator.createSamplingRotate();
const result = generator.createSamplingRotate(algorithm);
const result = generator.createSamplingRotate(algorithm, tolerance);
const result = generator.createSamplingRotate(algorithm, tolerance, timeStep);
const result = generator.createSamplingRotate(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSamplingRotate(options);
```

```csharp [C#]
var result = generator.CreateSamplingRotate();
var result = generator.CreateSamplingRotate(algorithm);
var result = generator.CreateSamplingRotate(algorithm, tolerance);
var result = generator.CreateSamplingRotate(algorithm, tolerance, timeStep);
var result = generator.CreateSamplingRotate(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.createSamplingRotate();
var result = generator.createSamplingRotate(algorithm);
var result = generator.createSamplingRotate(algorithm, tolerance);
var result = generator.createSamplingRotate(algorithm, tolerance, timeStep);
var result = generator.createSamplingRotate(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.create_sampling_rotate()
result = generator.create_sampling_rotate(algorithm)
result = generator.create_sampling_rotate(algorithm, tolerance)
result = generator.create_sampling_rotate(algorithm, tolerance, timeStep)
result = generator.create_sampling_rotate(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSamplingRotate(ctx, options.SamplingRotateOptions{})
```

```rust [Rust]
let result = generator.create_sampling_rotate(SamplingRotateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling_rotate();
auto result = generator.create_sampling_rotate(algorithm);
auto result = generator.create_sampling_rotate(algorithm, tolerance);
auto result = generator.create_sampling_rotate(algorithm, tolerance, time_step);
auto result = generator.create_sampling_rotate(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingRotateOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [RotateSampling](/reference/sdk/models/r#RotateSampling) \| `null`       |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [RotateSampling](/reference/sdk/models/r#RotateSampling): The `rotate` sampling

## createSamplingScale {#createSamplingScale}

Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

::: code-group

```ts [TypeScript]
const result = generator.createSamplingScale();
const result = generator.createSamplingScale(algorithm);
const result = generator.createSamplingScale(algorithm, tolerance);
const result = generator.createSamplingScale(algorithm, tolerance, timeStep);
const result = generator.createSamplingScale(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSamplingScale(options);
```

```csharp [C#]
var result = generator.CreateSamplingScale();
var result = generator.CreateSamplingScale(algorithm);
var result = generator.CreateSamplingScale(algorithm, tolerance);
var result = generator.CreateSamplingScale(algorithm, tolerance, timeStep);
var result = generator.CreateSamplingScale(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.createSamplingScale();
var result = generator.createSamplingScale(algorithm);
var result = generator.createSamplingScale(algorithm, tolerance);
var result = generator.createSamplingScale(algorithm, tolerance, timeStep);
var result = generator.createSamplingScale(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.create_sampling_scale()
result = generator.create_sampling_scale(algorithm)
result = generator.create_sampling_scale(algorithm, tolerance)
result = generator.create_sampling_scale(algorithm, tolerance, timeStep)
result = generator.create_sampling_scale(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSamplingScale(ctx, options.SamplingScaleOptions{})
```

```rust [Rust]
let result = generator.create_sampling_scale(SamplingScaleOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling_scale();
auto result = generator.create_sampling_scale(algorithm);
auto result = generator.create_sampling_scale(algorithm, tolerance);
auto result = generator.create_sampling_scale(algorithm, tolerance, time_step);
auto result = generator.create_sampling_scale(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingScaleOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ScaleSampling](/reference/sdk/models/s#ScaleSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [ScaleSampling](/reference/sdk/models/s#ScaleSampling): The `scale` sampling

## createSamplingScaleVec {#createSamplingScaleVec}

Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.

::: code-group

```ts [TypeScript]
const result = generator.createSamplingScaleVec();
const result = generator.createSamplingScaleVec(algorithm);
const result = generator.createSamplingScaleVec(algorithm, tolerance);
const result = generator.createSamplingScaleVec(algorithm, tolerance, timeStep);
const result = generator.createSamplingScaleVec(algorithm, tolerance, timeStep, options);
```

```ts [WebAssembly]
const result = generator.createSamplingScaleVec(options);
```

```csharp [C#]
var result = generator.CreateSamplingScaleVec();
var result = generator.CreateSamplingScaleVec(algorithm);
var result = generator.CreateSamplingScaleVec(algorithm, tolerance);
var result = generator.CreateSamplingScaleVec(algorithm, tolerance, timeStep);
var result = generator.CreateSamplingScaleVec(algorithm, tolerance, timeStep, options);
```

```java [Java]
var result = generator.createSamplingScaleVec();
var result = generator.createSamplingScaleVec(algorithm);
var result = generator.createSamplingScaleVec(algorithm, tolerance);
var result = generator.createSamplingScaleVec(algorithm, tolerance, timeStep);
var result = generator.createSamplingScaleVec(algorithm, tolerance, timeStep, options);
```

```python [Python]
result = generator.create_sampling_scale_vec()
result = generator.create_sampling_scale_vec(algorithm)
result = generator.create_sampling_scale_vec(algorithm, tolerance)
result = generator.create_sampling_scale_vec(algorithm, tolerance, timeStep)
result = generator.create_sampling_scale_vec(algorithm, tolerance, timeStep, options)
```

```go [Go]
result, _, err := generator.CreateSamplingScaleVec(ctx, options.SamplingScaleVecOptions{})
```

```rust [Rust]
let result = generator.create_sampling_scale_vec(SamplingScaleVecOptions::default())?;
```

```cpp [C++]
auto result = generator.create_sampling_scale_vec();
auto result = generator.create_sampling_scale_vec(algorithm);
auto result = generator.create_sampling_scale_vec(algorithm, tolerance);
auto result = generator.create_sampling_scale_vec(algorithm, tolerance, time_step);
auto result = generator.create_sampling_scale_vec(algorithm, tolerance, time_step, options);
```

:::

**Parameters** (the fields of `SamplingScaleVecOptions`)

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ScaleVecSampling](/reference/sdk/models/s#ScaleVecSampling) \| `null`   |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

**Returns** [ScaleVecSampling](/reference/sdk/models/s#ScaleVecSampling): The `scaleVec` sampling

## createScene2d {#createScene2d}

Create an empty 2D scene value for building a baked storyboard.

::: code-group

```ts [TypeScript]
const result = generator.createScene2d();
const result = generator.createScene2d(index);
const result = generator.createScene2d(index, options);
```

```ts [WebAssembly]
const result = generator.createScene2d(options);
```

```csharp [C#]
var result = generator.CreateScene2d();
var result = generator.CreateScene2d(index);
var result = generator.CreateScene2d(index, options);
```

```java [Java]
var result = generator.createScene2d();
var result = generator.createScene2d(index);
var result = generator.createScene2d(index, options);
```

```python [Python]
result = generator.create_scene2d()
result = generator.create_scene2d(index)
result = generator.create_scene2d(index, options)
```

```go [Go]
result, _, err := generator.CreateScene2d(ctx, options.SceneCreateOptions{})
```

```rust [Rust]
let result = generator.create_scene2d(SceneCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_scene2d();
auto result = generator.create_scene2d(index);
auto result = generator.create_scene2d(index, options);
```

:::

**Parameters** (the fields of `SceneCreateOptions`)

| Name                                                                          | Type                | Required | Description                                   |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | An optional scene selection index.            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional scene name for generator lookups. |

**Returns** [Scene2d](/reference/sdk/models/s#Scene2d): A new empty 2D scene value

## createScene3d {#createScene3d}

Create an empty 3D scene value for building a baked storyboard.

::: code-group

```ts [TypeScript]
const result = generator.createScene3d();
const result = generator.createScene3d(index);
const result = generator.createScene3d(index, options);
```

```ts [WebAssembly]
const result = generator.createScene3d(options);
```

```csharp [C#]
var result = generator.CreateScene3d();
var result = generator.CreateScene3d(index);
var result = generator.CreateScene3d(index, options);
```

```java [Java]
var result = generator.createScene3d();
var result = generator.createScene3d(index);
var result = generator.createScene3d(index, options);
```

```python [Python]
result = generator.create_scene3d()
result = generator.create_scene3d(index)
result = generator.create_scene3d(index, options)
```

```go [Go]
result, _, err := generator.CreateScene3d(ctx, options.SceneCreateOptions{})
```

```rust [Rust]
let result = generator.create_scene3d(SceneCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_scene3d();
auto result = generator.create_scene3d(index);
auto result = generator.create_scene3d(index, options);
```

:::

**Parameters** (the fields of `SceneCreateOptions`)

| Name                                                                          | Type                | Required | Description                                   |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | An optional scene selection index.            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional scene name for generator lookups. |

**Returns** [Scene3d](/reference/sdk/models/s#Scene3d): A new empty 3D scene value

## createTimeline {#createTimeline}

Create a timeline context and append it to the runtime's world when one exists.

::: code-group

```ts [TypeScript]
const result = generator.createTimeline();
const result = generator.createTimeline(index);
const result = generator.createTimeline(index, options);
```

```ts [WebAssembly]
const result = generator.createTimeline(options);
```

```csharp [C#]
var result = generator.CreateTimeline();
var result = generator.CreateTimeline(index);
var result = generator.CreateTimeline(index, options);
```

```java [Java]
var result = generator.createTimeline();
var result = generator.createTimeline(index);
var result = generator.createTimeline(index, options);
```

```python [Python]
result = generator.create_timeline()
result = generator.create_timeline(index)
result = generator.create_timeline(index, options)
```

```go [Go]
result, _, err := generator.CreateTimeline(ctx, options.GeneratorTimelineCreateOptions{})
```

```rust [Rust]
let result = generator.create_timeline(GeneratorTimelineCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_timeline();
auto result = generator.create_timeline(index);
auto result = generator.create_timeline(index, options);
```

:::

**Parameters** (the fields of `GeneratorTimelineCreateOptions`)

| Name                                                                          | Type                | Required | Description                         |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The timeline's selection index.     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional label for the timeline. |

**Returns** [TimelineContext](/reference/sdk/models/t#TimelineContext): The new timeline context

## createWorld {#createWorld}

Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.

::: code-group

```ts [TypeScript]
const result = generator.createWorld();
const result = generator.createWorld(children);
const result = generator.createWorld(children, options);
```

```ts [WebAssembly]
const result = generator.createWorld(options);
```

```csharp [C#]
var result = generator.CreateWorld();
var result = generator.CreateWorld(children);
var result = generator.CreateWorld(children, options);
```

```java [Java]
var result = generator.createWorld();
var result = generator.createWorld(children);
var result = generator.createWorld(children, options);
```

```python [Python]
result = generator.create_world()
result = generator.create_world(children)
result = generator.create_world(children, options)
```

```go [Go]
result, _, err := generator.CreateWorld(ctx, options.WorldCreateOptions{})
```

```rust [Rust]
let result = generator.create_world(WorldCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_world();
auto result = generator.create_world(children);
auto result = generator.create_world(children, options);
```

:::

**Parameters** (the fields of `WorldCreateOptions`)

| Name                                                                                                  | Type                                                                         | Required | Description                                                                               |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                   | [Node3d](/reference/sdk/models/n#Node3d)[]                                   |          | Top-level nodes hosted by the world; they inherit the world node transform.               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root tint keyframes applied to elements in the world.                               |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`                                                           |          | An optional label for the world.                                                          |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root opacity keyframes applied to elements in the world.                            |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)             | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world. |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root pivot keyframes applied to elements in the world.                              |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root position keyframes applied to elements in the world.                           |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root Euler rotation keyframes in radians applied to elements in the world.          |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root X-axis rotation keyframes applied to elements in the world.                    |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Y-axis rotation keyframes applied to elements in the world.                    |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Z-axis rotation keyframes applied to elements in the world.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root scale keyframes applied to elements in the world.                              |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)                         | [WorldSpace](/reference/sdk/models/w#WorldSpace) \| `null`                   |          | The world space configuration.                                                            |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                   | [TransformTimeline3d](/reference/sdk/models/t#TransformTimeline3d) \| `null` |          | The world node's per-field transform timeline applied to elements in the world.           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)          | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root depth-offset keyframes applied to elements in the world.                       |

**Returns** [World](/reference/sdk/models/w#World): The created world value

## createWorld2d {#createWorld2d}

Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.

::: code-group

```ts [TypeScript]
const result = generator.createWorld2d();
const result = generator.createWorld2d(children);
const result = generator.createWorld2d(children, options);
```

```ts [WebAssembly]
const result = generator.createWorld2d(options);
```

```csharp [C#]
var result = generator.CreateWorld2d();
var result = generator.CreateWorld2d(children);
var result = generator.CreateWorld2d(children, options);
```

```java [Java]
var result = generator.createWorld2d();
var result = generator.createWorld2d(children);
var result = generator.createWorld2d(children, options);
```

```python [Python]
result = generator.create_world2d()
result = generator.create_world2d(children)
result = generator.create_world2d(children, options)
```

```go [Go]
result, _, err := generator.CreateWorld2d(ctx, options.WorldCreateOptions{})
```

```rust [Rust]
let result = generator.create_world2d(WorldCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_world2d();
auto result = generator.create_world2d(children);
auto result = generator.create_world2d(children, options);
```

:::

**Parameters** (the fields of `WorldCreateOptions`)

| Name                                                                                                  | Type                                                                         | Required | Description                                                                               |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                   | [Node3d](/reference/sdk/models/n#Node3d)[]                                   |          | Top-level nodes hosted by the world; they inherit the world node transform.               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root tint keyframes applied to elements in the world.                               |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`                                                           |          | An optional label for the world.                                                          |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root opacity keyframes applied to elements in the world.                            |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)             | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world. |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root pivot keyframes applied to elements in the world.                              |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root position keyframes applied to elements in the world.                           |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root Euler rotation keyframes in radians applied to elements in the world.          |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root X-axis rotation keyframes applied to elements in the world.                    |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Y-axis rotation keyframes applied to elements in the world.                    |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Z-axis rotation keyframes applied to elements in the world.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root scale keyframes applied to elements in the world.                              |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)                         | [WorldSpace](/reference/sdk/models/w#WorldSpace) \| `null`                   |          | The world space configuration.                                                            |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                   | [TransformTimeline3d](/reference/sdk/models/t#TransformTimeline3d) \| `null` |          | The world node's per-field transform timeline applied to elements in the world.           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)          | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root depth-offset keyframes applied to elements in the world.                       |

**Returns** [World](/reference/sdk/models/w#World): Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.

## createWorld3d {#createWorld3d}

Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.

::: code-group

```ts [TypeScript]
const result = generator.createWorld3d();
const result = generator.createWorld3d(children);
const result = generator.createWorld3d(children, options);
```

```ts [WebAssembly]
const result = generator.createWorld3d(options);
```

```csharp [C#]
var result = generator.CreateWorld3d();
var result = generator.CreateWorld3d(children);
var result = generator.CreateWorld3d(children, options);
```

```java [Java]
var result = generator.createWorld3d();
var result = generator.createWorld3d(children);
var result = generator.createWorld3d(children, options);
```

```python [Python]
result = generator.create_world3d()
result = generator.create_world3d(children)
result = generator.create_world3d(children, options)
```

```go [Go]
result, _, err := generator.CreateWorld3d(ctx, options.WorldCreateOptions{})
```

```rust [Rust]
let result = generator.create_world3d(WorldCreateOptions::default())?;
```

```cpp [C++]
auto result = generator.create_world3d();
auto result = generator.create_world3d(children);
auto result = generator.create_world3d(children, options);
```

:::

**Parameters** (the fields of `WorldCreateOptions`)

| Name                                                                                                  | Type                                                                         | Required | Description                                                                               |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                   | [Node3d](/reference/sdk/models/n#Node3d)[]                                   |          | Top-level nodes hosted by the world; they inherit the world node transform.               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root tint keyframes applied to elements in the world.                               |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`                                                           |          | An optional label for the world.                                                          |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root opacity keyframes applied to elements in the world.                            |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)             | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world. |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root pivot keyframes applied to elements in the world.                              |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root position keyframes applied to elements in the world.                           |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root Euler rotation keyframes in radians applied to elements in the world.          |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root X-axis rotation keyframes applied to elements in the world.                    |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Y-axis rotation keyframes applied to elements in the world.                    |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Z-axis rotation keyframes applied to elements in the world.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root scale keyframes applied to elements in the world.                              |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)                         | [WorldSpace](/reference/sdk/models/w#WorldSpace) \| `null`                   |          | The world space configuration.                                                            |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                   | [TransformTimeline3d](/reference/sdk/models/t#TransformTimeline3d) \| `null` |          | The world node's per-field transform timeline applied to elements in the world.           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)          | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root depth-offset keyframes applied to elements in the world.                       |

**Returns** [World](/reference/sdk/models/w#World): Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.

## generate {#generate}

Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -&gt; sprite -&gt; start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.

::: code-group

```ts [TypeScript]
const result = generator.generate();
const result = generator.generate(options);
```

```ts [WebAssembly]
const result = generator.generate(options);
```

```csharp [C#]
var result = generator.Generate();
var result = generator.Generate(options);
```

```java [Java]
var result = generator.generate();
var result = generator.generate(options);
```

```python [Python]
result = generator.generate()
result = generator.generate(options)
```

```go [Go]
result, _, err := generator.Generate(ctx, options.GeneratorGenerateOptions{})
```

```rust [Rust]
let result = generator.generate(GeneratorGenerateOptions::default())?;
```

```cpp [C++]
auto result = generator.generate();
auto result = generator.generate(options);
```

:::

**Parameters** (the fields of `GeneratorGenerateOptions`)

| Name                                                                              | Type                                                                 | Required | Description                                                                                                                         |
| --------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null` |          | The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`. |

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The built storyboard model

## generateScene {#generateScene}

Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.

::: code-group

```ts [TypeScript]
const result = generator.generateScene(scene);
const result = generator.generateScene(scene, options);
```

```ts [WebAssembly]
const result = generator.generateScene(options);
```

```csharp [C#]
var result = generator.GenerateScene(scene);
var result = generator.GenerateScene(scene, options);
```

```java [Java]
var result = generator.generateScene(scene);
var result = generator.generateScene(scene, options);
```

```python [Python]
result = generator.generate_scene(scene)
result = generator.generate_scene(scene, options)
```

```go [Go]
result, _, err := generator.GenerateScene(ctx, options.SceneGenerateOptions{Scene: scene})
```

```rust [Rust]
let result = generator.generate_scene(SceneGenerateOptions::new(scene))?;
```

```cpp [C++]
auto result = generator.generate_scene(scene);
auto result = generator.generate_scene(scene, options);
```

:::

**Parameters** (the fields of `SceneGenerateOptions`)

| Name                                                                              | Type                                                                 | Required | Description                                                                                                                         |
| --------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null` |          | The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`. |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene](/reference/sdk/models/s#Scene)                               | yes      | The 2D or 3D scene.                                                                                                                 |

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The baked storyboard model

## getBeatmap {#getBeatmap}

Return a loaded beatmap by difficulty name, or null when it is missing.

::: code-group

```ts [TypeScript]
const result = generator.getBeatmap(name);
```

```ts [WebAssembly]
const result = generator.getBeatmap(options);
```

```csharp [C#]
var result = generator.GetBeatmap(name);
```

```java [Java]
var result = generator.getBeatmap(name);
```

```python [Python]
result = generator.get_beatmap(name)
```

```go [Go]
result, _, err := generator.GetBeatmap(ctx, options.BeatmapNameOptions{Name: name})
```

```rust [Rust]
let result = generator.get_beatmap(BeatmapNameOptions::new(name))?;
```

```cpp [C++]
auto result = generator.get_beatmap(name);
```

:::

**Parameters** (the fields of `BeatmapNameOptions`)

| Name                                                                        | Type     | Required | Description                              |
| --------------------------------------------------------------------------- | -------- | -------- | ---------------------------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | `string` | yes      | The beatmap difficulty name (`version`). |

**Returns** [Beatmap](/reference/sdk/models/b#Beatmap): The named beatmap, or null

## getBitmap {#getBitmap}

Read image dimensions and metadata from an arbitrary file path.

::: code-group

```ts [TypeScript]
const result = generator.getBitmap(path);
```

```ts [WebAssembly]
const result = generator.getBitmap(options);
```

```csharp [C#]
var result = generator.GetBitmap(path);
```

```java [Java]
var result = generator.getBitmap(path);
```

```python [Python]
result = generator.get_bitmap(path)
```

```go [Go]
result, _, err := generator.GetBitmap(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.get_bitmap(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.get_bitmap(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BitmapInfo](/reference/sdk/models/b#BitmapInfo): The image dimensions at an arbitrary path

## getCamera {#getCamera}

Find a generator or world camera by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getCamera();
```

```ts [WebAssembly]
const result = generator.getCamera();
```

```csharp [C#]
var result = generator.GetCamera();
```

```java [Java]
var result = generator.getCamera();
```

```python [Python]
result = generator.get_camera()
```

```go [Go]
result, _, err := generator.GetCamera(ctx)
```

```rust [Rust]
let result = generator.get_camera()?;
```

```cpp [C++]
auto result = generator.get_camera();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [SceneCameraValue](/reference/sdk/models/s#SceneCameraValue): The matching camera value

## getCamera2d {#getCamera2d}

Find a 2D generator or world camera by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getCamera2d();
```

```ts [WebAssembly]
const result = generator.getCamera2d();
```

```csharp [C#]
var result = generator.GetCamera2d();
```

```java [Java]
var result = generator.getCamera2d();
```

```python [Python]
result = generator.get_camera2d()
```

```go [Go]
result, _, err := generator.GetCamera2d(ctx)
```

```rust [Rust]
let result = generator.get_camera2d()?;
```

```cpp [C++]
auto result = generator.get_camera2d();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [Camera2d](/reference/sdk/models/c#Camera2d): The matching 2D camera value

## getCamera3d {#getCamera3d}

Find a 3D generator or world camera by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getCamera3d();
```

```ts [WebAssembly]
const result = generator.getCamera3d();
```

```csharp [C#]
var result = generator.GetCamera3d();
```

```java [Java]
var result = generator.getCamera3d();
```

```python [Python]
result = generator.get_camera3d()
```

```go [Go]
result, _, err := generator.GetCamera3d(ctx)
```

```rust [Rust]
let result = generator.get_camera3d()?;
```

```cpp [C++]
auto result = generator.get_camera3d();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [Camera3d](/reference/sdk/models/c#Camera3d): The matching 3D camera value

## getControlPoint {#getControlPoint}

Find a control point in the generator's active beatmap by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getControlPoint();
```

```ts [WebAssembly]
const result = generator.getControlPoint();
```

```csharp [C#]
var result = generator.GetControlPoint();
```

```java [Java]
var result = generator.getControlPoint();
```

```python [Python]
result = generator.get_control_point()
```

```go [Go]
result, _, err := generator.GetControlPoint(ctx)
```

```rust [Rust]
let result = generator.get_control_point()?;
```

```cpp [C++]
auto result = generator.get_control_point();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [ControlPoint](/reference/sdk/models/c#ControlPoint): Find a control point in the generator's active beatmap by index or name.

## getFft {#getFft}

Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

::: code-group

```ts [TypeScript]
const result = generator.getFft(time, magnitudes);
const result = generator.getFft(time, magnitudes, cutoff);
const result = generator.getFft(time, magnitudes, cutoff, easing);
const result = generator.getFft(time, magnitudes, cutoff, easing, options);
```

```ts [WebAssembly]
const result = generator.getFft(options);
```

```csharp [C#]
var result = generator.GetFft(time, magnitudes);
var result = generator.GetFft(time, magnitudes, cutoff);
var result = generator.GetFft(time, magnitudes, cutoff, easing);
var result = generator.GetFft(time, magnitudes, cutoff, easing, options);
```

```java [Java]
var result = generator.getFft(time, magnitudes);
var result = generator.getFft(time, magnitudes, cutoff);
var result = generator.getFft(time, magnitudes, cutoff, easing);
var result = generator.getFft(time, magnitudes, cutoff, easing, options);
```

```python [Python]
result = generator.get_fft(time, magnitudes)
result = generator.get_fft(time, magnitudes, cutoff)
result = generator.get_fft(time, magnitudes, cutoff, easing)
result = generator.get_fft(time, magnitudes, cutoff, easing, options)
```

```go [Go]
result, _, err := generator.GetFft(ctx, options.GetFftOptions{Magnitudes: magnitudes, Time: time})
```

```rust [Rust]
let result = generator.get_fft(GetFftOptions::new(magnitudes, time))?;
```

```cpp [C++]
auto result = generator.get_fft(time, magnitudes);
auto result = generator.get_fft(time, magnitudes, cutoff);
auto result = generator.get_fft(time, magnitudes, cutoff, easing);
auto result = generator.get_fft(time, magnitudes, cutoff, easing, options);
```

:::

**Parameters** (the fields of `GetFftOptions`)

| Name                                                                                                                                 | Type                                                     | Required | Description                                                                              |
| ------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------- |
| `cutoff` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cutoff` (C#, Go)                                                      | `number` \| `null`                                       |          | A normalization cut-off fraction in `0..=1`.                                             |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                                                      | [OsbEasing](/reference/sdk/models/o#OsbEasing) \| `null` |          | The easing applied across the bins.                                                      |
| `floatingPointValues` (TypeScript, WebAssembly, Java, Python) · `FloatingPointValues` (C#, Go) · `floating_point_values` (Rust, C++) | `integer` \| `null`                                      |          | Number of raw FFT floating-point values (default 1024).                                  |
| `frequencyCutoff` (TypeScript, WebAssembly, Java, Python) · `FrequencyCutoff` (C#, Go) · `frequency_cutoff` (Rust, C++)              | `number` \| `null`                                       |          | A frequency cut-off in hertz (enables advanced spectrum sampling).                       |
| `lengthMultiplier` (TypeScript, WebAssembly, Java, Python) · `LengthMultiplier` (C#, Go) · `length_multiplier` (Rust, C++)           | `integer` \| `null`                                      |          | Output length multiplier (source default 10 for advanced sampling).                      |
| `magnitudes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Magnitudes` (C#, Go)                                              | `integer`                                                | yes      | Number of frequency bins.                                                                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                                          | `string` \| `null`                                       |          | Optional audio path (relative to the mapset root) to sample instead of the loaded audio. |
| `splitChannels` (TypeScript, WebAssembly, Java, Python) · `SplitChannels` (C#, Go) · `split_channels` (Rust, C++)                    | `boolean` \| `null`                                      |          | Whether to duplicate each bin into separate channel values.                              |
| `stretch` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stretch` (C#, Go)                                                    | `number` \| `null`                                       |          | Spectrum stretch factor (1.0 by default).                                                |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                          | `number`                                                 | yes      | Sample time in milliseconds.                                                             |

**Returns** [FftResult](/reference/sdk/models/f#FftResult): The FFT magnitudes

## getFftFrequency {#getFftFrequency}

Return the dominant or custom FFT frequency for the loaded audio.

::: code-group

```ts [TypeScript]
const result = generator.getFftFrequency();
const result = generator.getFftFrequency(customFrequency);
const result = generator.getFftFrequency(customFrequency, options);
```

```ts [WebAssembly]
const result = generator.getFftFrequency(options);
```

```csharp [C#]
var result = generator.GetFftFrequency();
var result = generator.GetFftFrequency(customFrequency);
var result = generator.GetFftFrequency(customFrequency, options);
```

```java [Java]
var result = generator.getFftFrequency();
var result = generator.getFftFrequency(customFrequency);
var result = generator.getFftFrequency(customFrequency, options);
```

```python [Python]
result = generator.get_fft_frequency()
result = generator.get_fft_frequency(customFrequency)
result = generator.get_fft_frequency(customFrequency, options)
```

```go [Go]
result, _, err := generator.GetFftFrequency(ctx, options.FftFrequencyOptions{})
```

```rust [Rust]
let result = generator.get_fft_frequency(FftFrequencyOptions::default())?;
```

```cpp [C++]
auto result = generator.get_fft_frequency();
auto result = generator.get_fft_frequency(custom_frequency);
auto result = generator.get_fft_frequency(custom_frequency, options);
```

:::

**Parameters** (the fields of `FftFrequencyOptions`)

| Name                                                                                                                    | Type               | Required | Description                                                   |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------- |
| `customFrequency` (TypeScript, WebAssembly, Java, Python) · `CustomFrequency` (C#, Go) · `custom_frequency` (Rust, C++) | `number` \| `null` |          | A positive custom frequency override in hertz.                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                             | `string` \| `null` |          | Optional audio path (relative to the mapset root) to inspect. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The FFT frequency in hertz

## getGroup {#getGroup}

Find a storyboard group by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getGroup();
```

```ts [WebAssembly]
const result = generator.getGroup();
```

```csharp [C#]
var result = generator.GetGroup();
```

```java [Java]
var result = generator.getGroup();
```

```python [Python]
result = generator.get_group()
```

```go [Go]
result, _, err := generator.GetGroup(ctx)
```

```rust [Rust]
let result = generator.get_group()?;
```

```cpp [C++]
auto result = generator.get_group();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The matching group handle

## getLayer {#getLayer}

Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.

::: code-group

```ts [TypeScript]
const result = generator.getLayer();
const result = generator.getLayer(name);
const result = generator.getLayer(name, osbLayer);
const result = generator.getLayer(name, osbLayer, options);
```

```ts [WebAssembly]
const result = generator.getLayer(options);
```

```csharp [C#]
var result = generator.GetLayer();
var result = generator.GetLayer(name);
var result = generator.GetLayer(name, osbLayer);
var result = generator.GetLayer(name, osbLayer, options);
```

```java [Java]
var result = generator.getLayer();
var result = generator.getLayer(name);
var result = generator.getLayer(name, osbLayer);
var result = generator.getLayer(name, osbLayer, options);
```

```python [Python]
result = generator.get_layer()
result = generator.get_layer(name)
result = generator.get_layer(name, osbLayer)
result = generator.get_layer(name, osbLayer, options)
```

```go [Go]
result, _, err := generator.GetLayer(ctx, options.LayerHandleOptions{})
```

```rust [Rust]
let result = generator.get_layer(LayerHandleOptions::default())?;
```

```cpp [C++]
auto result = generator.get_layer();
auto result = generator.get_layer(name);
auto result = generator.get_layer(name, osb_layer);
auto result = generator.get_layer(name, osb_layer, options);
```

:::

**Parameters** (the fields of `LayerHandleOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up, optionally constrained by `osbLayer`.                                                                                                                                                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients when binding a layer value.                                                                                                                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use.                                                                                                                                                   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`. |

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The resolved layer handle

## getLayer2d {#getLayer2d}

Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

::: code-group

```ts [TypeScript]
const result = generator.getLayer2d();
const result = generator.getLayer2d(name);
const result = generator.getLayer2d(name, osbLayer);
const result = generator.getLayer2d(name, osbLayer, options);
```

```ts [WebAssembly]
const result = generator.getLayer2d(options);
```

```csharp [C#]
var result = generator.GetLayer2d();
var result = generator.GetLayer2d(name);
var result = generator.GetLayer2d(name, osbLayer);
var result = generator.GetLayer2d(name, osbLayer, options);
```

```java [Java]
var result = generator.getLayer2d();
var result = generator.getLayer2d(name);
var result = generator.getLayer2d(name, osbLayer);
var result = generator.getLayer2d(name, osbLayer, options);
```

```python [Python]
result = generator.get_layer2d()
result = generator.get_layer2d(name)
result = generator.get_layer2d(name, osbLayer)
result = generator.get_layer2d(name, osbLayer, options)
```

```go [Go]
result, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{})
```

```rust [Rust]
let result = generator.get_layer2d(LayerHandleOptions::default())?;
```

```cpp [C++]
auto result = generator.get_layer2d();
auto result = generator.get_layer2d(name);
auto result = generator.get_layer2d(name, osb_layer);
auto result = generator.get_layer2d(name, osb_layer, options);
```

:::

**Parameters** (the fields of `LayerHandleOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up, optionally constrained by `osbLayer`.                                                                                                                                                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients when binding a layer value.                                                                                                                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use.                                                                                                                                                   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`. |

**Returns** [Layer2d](/reference/sdk/models/l#Layer2d): Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

## getLayer3d {#getLayer3d}

Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

::: code-group

```ts [TypeScript]
const result = generator.getLayer3d();
const result = generator.getLayer3d(name);
const result = generator.getLayer3d(name, osbLayer);
const result = generator.getLayer3d(name, osbLayer, options);
```

```ts [WebAssembly]
const result = generator.getLayer3d(options);
```

```csharp [C#]
var result = generator.GetLayer3d();
var result = generator.GetLayer3d(name);
var result = generator.GetLayer3d(name, osbLayer);
var result = generator.GetLayer3d(name, osbLayer, options);
```

```java [Java]
var result = generator.getLayer3d();
var result = generator.getLayer3d(name);
var result = generator.getLayer3d(name, osbLayer);
var result = generator.getLayer3d(name, osbLayer, options);
```

```python [Python]
result = generator.get_layer3d()
result = generator.get_layer3d(name)
result = generator.get_layer3d(name, osbLayer)
result = generator.get_layer3d(name, osbLayer, options)
```

```go [Go]
result, _, err := generator.GetLayer3d(ctx, options.LayerHandleOptions{})
```

```rust [Rust]
let result = generator.get_layer3d(LayerHandleOptions::default())?;
```

```cpp [C++]
auto result = generator.get_layer3d();
auto result = generator.get_layer3d(name);
auto result = generator.get_layer3d(name, osb_layer);
auto result = generator.get_layer3d(name, osb_layer, options);
```

:::

**Parameters** (the fields of `LayerHandleOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up, optionally constrained by `osbLayer`.                                                                                                                                                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients when binding a layer value.                                                                                                                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use.                                                                                                                                                   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`. |

**Returns** [Layer3d](/reference/sdk/models/l#Layer3d): Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

## getMapsetBitmap {#getMapsetBitmap}

Read image dimensions from a path relative to the mapset root.

::: code-group

```ts [TypeScript]
const result = generator.getMapsetBitmap(path);
```

```ts [WebAssembly]
const result = generator.getMapsetBitmap(options);
```

```csharp [C#]
var result = generator.GetMapsetBitmap(path);
```

```java [Java]
var result = generator.getMapsetBitmap(path);
```

```python [Python]
result = generator.get_mapset_bitmap(path)
```

```go [Go]
result, _, err := generator.GetMapsetBitmap(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.get_mapset_bitmap(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.get_mapset_bitmap(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BitmapInfo](/reference/sdk/models/b#BitmapInfo): The mapset image dimensions

## getNode {#getNode}

Find a generator or scene node by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getNode();
```

```ts [WebAssembly]
const result = generator.getNode();
```

```csharp [C#]
var result = generator.GetNode();
```

```java [Java]
var result = generator.getNode();
```

```python [Python]
result = generator.get_node()
```

```go [Go]
result, _, err := generator.GetNode(ctx)
```

```rust [Rust]
let result = generator.get_node()?;
```

```cpp [C++]
auto result = generator.get_node();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): The matching node value

## getNode2d {#getNode2d}

Find a generator or 2D scene node by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getNode2d();
```

```ts [WebAssembly]
const result = generator.getNode2d();
```

```csharp [C#]
var result = generator.GetNode2d();
```

```java [Java]
var result = generator.getNode2d();
```

```python [Python]
result = generator.get_node2d()
```

```go [Go]
result, _, err := generator.GetNode2d(ctx)
```

```rust [Rust]
let result = generator.get_node2d()?;
```

```cpp [C++]
auto result = generator.get_node2d();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [Node2d](/reference/sdk/models/n#Node2d): The matching 2D node value

## getNode3d {#getNode3d}

Find a generator or 3D scene node by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getNode3d();
```

```ts [WebAssembly]
const result = generator.getNode3d();
```

```csharp [C#]
var result = generator.GetNode3d();
```

```java [Java]
var result = generator.getNode3d();
```

```python [Python]
result = generator.get_node3d()
```

```go [Go]
result, _, err := generator.GetNode3d(ctx)
```

```rust [Rust]
let result = generator.get_node3d()?;
```

```cpp [C++]
auto result = generator.get_node3d();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): The matching 3D node value

## getObject2d {#getObject2d}

Find a object object in the generator's 2d scene by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getObject2d();
```

```ts [WebAssembly]
const result = generator.getObject2d();
```

```csharp [C#]
var result = generator.GetObject2d();
```

```java [Java]
var result = generator.getObject2d();
```

```python [Python]
result = generator.get_object2d()
```

```go [Go]
result, _, err := generator.GetObject2d(ctx)
```

```rust [Rust]
let result = generator.get_object2d()?;
```

```cpp [C++]
auto result = generator.get_object2d();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [Object2d](/reference/sdk/models/o#Object2d): Find a object object in the generator's 2d scene by index or name.

## getObject3d {#getObject3d}

Find a object object in the generator's 3d scene by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getObject3d();
```

```ts [WebAssembly]
const result = generator.getObject3d();
```

```csharp [C#]
var result = generator.GetObject3d();
```

```java [Java]
var result = generator.getObject3d();
```

```python [Python]
result = generator.get_object3d()
```

```go [Go]
result, _, err := generator.GetObject3d(ctx)
```

```rust [Rust]
let result = generator.get_object3d()?;
```

```cpp [C++]
auto result = generator.get_object3d();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Find a object object in the generator's 3d scene by index or name.

## getProjectBitmap {#getProjectBitmap}

Read image dimensions from a path relative to the project root.

::: code-group

```ts [TypeScript]
const result = generator.getProjectBitmap(path);
```

```ts [WebAssembly]
const result = generator.getProjectBitmap(options);
```

```csharp [C#]
var result = generator.GetProjectBitmap(path);
```

```java [Java]
var result = generator.getProjectBitmap(path);
```

```python [Python]
result = generator.get_project_bitmap(path)
```

```go [Go]
result, _, err := generator.GetProjectBitmap(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.get_project_bitmap(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.get_project_bitmap(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BitmapInfo](/reference/sdk/models/b#BitmapInfo): The project image dimensions

## getScene {#getScene}

Find a generator scene by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getScene();
```

```ts [WebAssembly]
const result = generator.getScene();
```

```csharp [C#]
var result = generator.GetScene();
```

```java [Java]
var result = generator.getScene();
```

```python [Python]
result = generator.get_scene()
```

```go [Go]
result, _, err := generator.GetScene(ctx)
```

```rust [Rust]
let result = generator.get_scene()?;
```

```cpp [C++]
auto result = generator.get_scene();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [Scene](/reference/sdk/models/s#Scene): The matching scene value

## getWorld {#getWorld}

Find the generator runtime's world by index or name.

::: code-group

```ts [TypeScript]
const result = generator.getWorld();
```

```ts [WebAssembly]
const result = generator.getWorld();
```

```csharp [C#]
var result = generator.GetWorld();
```

```java [Java]
var result = generator.getWorld();
```

```python [Python]
result = generator.get_world()
```

```go [Go]
result, _, err := generator.GetWorld(ctx)
```

```rust [Rust]
let result = generator.get_world()?;
```

```cpp [C++]
auto result = generator.get_world();
```

:::

**Parameters**

| Name                                                                          | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

**Returns** [World](/reference/sdk/models/w#World): The matching world value

## hitObjects {#hitObjects}

Return the hit objects from the loaded beatmap.

::: code-group

```ts [TypeScript]
const result = generator.hitObjects();
```

```ts [WebAssembly]
const result = generator.hitObjects();
```

```csharp [C#]
var result = generator.HitObjects();
```

```java [Java]
var result = generator.hitObjects();
```

```python [Python]
result = generator.hit_objects()
```

```go [Go]
result, _, err := generator.HitObjects(ctx)
```

```rust [Rust]
let result = generator.hit_objects()?;
```

```cpp [C++]
auto result = generator.hit_objects();
```

:::

**Returns** [HitObjectsResult](/reference/sdk/models/h#HitObjectsResult): The active beatmap's hit objects

## importOsb {#importOsb}

Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.

::: code-group

```ts [TypeScript]
const result = generator.importOsb(path);
const result = generator.importOsb(path, options);
```

```ts [WebAssembly]
const result = generator.importOsb(options);
```

```csharp [C#]
var result = generator.ImportOsb(path);
var result = generator.ImportOsb(path, options);
```

```java [Java]
var result = generator.importOsb(path);
var result = generator.importOsb(path, options);
```

```python [Python]
result = generator.import_osb(path)
result = generator.import_osb(path, options)
```

```go [Go]
result, _, err := generator.ImportOsb(ctx, options.ImportOsbOptions{Path: path})
```

```rust [Rust]
let result = generator.import_osb(ImportOsbOptions::new(path))?;
```

```cpp [C++]
auto result = generator.import_osb(path);
auto result = generator.import_osb(path, options);
```

:::

**Parameters** (the fields of `ImportOsbOptions`)

| Name                                                                                                        | Type                | Required | Description                                                                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++) | `boolean` \| `null` |          | Detect consistently repeating commands and turn them into loop groups (default `true`; `false` keeps the authored command layout). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`            | yes      | The `.osb` file path.                                                                                                              |

**Returns** [ImportOsbResult](/reference/sdk/models/i#ImportOsbResult): The sprite count after import

## isWatched {#isWatched}

Return whether a path is registered as a generator dependency.

::: code-group

```ts [TypeScript]
const result = generator.isWatched(path);
```

```ts [WebAssembly]
const result = generator.isWatched(options);
```

```csharp [C#]
var result = generator.IsWatched(path);
```

```java [Java]
var result = generator.isWatched(path);
```

```python [Python]
result = generator.is_watched(path)
```

```go [Go]
result, _, err := generator.IsWatched(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.is_watched(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.is_watched(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path is a registered dependency

## loadAudio {#loadAudio}

Load a WAV audio file into the generator context and return its duration.

::: code-group

```ts [TypeScript]
const result = generator.loadAudio(path);
```

```ts [WebAssembly]
const result = generator.loadAudio(options);
```

```csharp [C#]
var result = generator.LoadAudio(path);
```

```java [Java]
var result = generator.loadAudio(path);
```

```python [Python]
result = generator.load_audio(path)
```

```go [Go]
result, _, err := generator.LoadAudio(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.load_audio(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.load_audio(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [AudioDurationResult](/reference/sdk/models/a#AudioDurationResult): The loaded audio duration in milliseconds

## loadBeatmap {#loadBeatmap}

Parse .osu text and make it the active beatmap.

::: code-group

```ts [TypeScript]
const result = generator.loadBeatmap(text);
```

```ts [WebAssembly]
const result = generator.loadBeatmap(options);
```

```csharp [C#]
var result = generator.LoadBeatmap(text);
```

```java [Java]
var result = generator.loadBeatmap(text);
```

```python [Python]
result = generator.load_beatmap(text)
```

```go [Go]
result, _, err := generator.LoadBeatmap(ctx, options.TextRequestOptions{Text: text})
```

```rust [Rust]
let result = generator.load_beatmap(TextRequestOptions::new(text))?;
```

```cpp [C++]
auto result = generator.load_beatmap(text);
```

:::

**Parameters** (the fields of `TextRequestOptions`)

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

**Returns** [LoadBeatmapResult](/reference/sdk/models/l#LoadBeatmapResult): A summary of the loaded beatmap

## loadBeatmapFile {#loadBeatmapFile}

Parse a .osu file and make it the active beatmap.

::: code-group

```ts [TypeScript]
const result = generator.loadBeatmapFile(path);
```

```ts [WebAssembly]
const result = generator.loadBeatmapFile(options);
```

```csharp [C#]
var result = generator.LoadBeatmapFile(path);
```

```java [Java]
var result = generator.loadBeatmapFile(path);
```

```python [Python]
result = generator.load_beatmap_file(path)
```

```go [Go]
result, _, err := generator.LoadBeatmapFile(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.load_beatmap_file(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.load_beatmap_file(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [LoadBeatmapResult](/reference/sdk/models/l#LoadBeatmapResult): A summary of the loaded beatmap

## loadMapset {#loadMapset}

Load every .osu file from a mapset directory into the context.

::: code-group

```ts [TypeScript]
const result = generator.loadMapset(path);
```

```ts [WebAssembly]
const result = generator.loadMapset(options);
```

```csharp [C#]
var result = generator.LoadMapset(path);
```

```java [Java]
var result = generator.loadMapset(path);
```

```python [Python]
result = generator.load_mapset(path)
```

```go [Go]
result, _, err := generator.LoadMapset(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.load_mapset(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.load_mapset(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BeatmapsResult](/reference/sdk/models/b#BeatmapsResult): The beatmaps loaded from the mapset directory

## log {#log}

Append a line to the generator log.

::: code-group

```ts [TypeScript]
const result = generator.log(text);
```

```ts [WebAssembly]
const result = generator.log(options);
```

```csharp [C#]
var result = generator.Log(text);
```

```java [Java]
var result = generator.log(text);
```

```python [Python]
result = generator.log(text)
```

```go [Go]
result, _, err := generator.Log(ctx, options.TextRequestOptions{Text: text})
```

```rust [Rust]
let result = generator.log(TextRequestOptions::new(text))?;
```

```cpp [C++]
auto result = generator.log(text);
```

:::

**Parameters** (the fields of `TextRequestOptions`)

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The line was appended to the generator log

## logText {#logText}

Return the accumulated generator log text.

::: code-group

```ts [TypeScript]
const result = generator.logText();
```

```ts [WebAssembly]
const result = generator.logText();
```

```csharp [C#]
var result = generator.LogText();
```

```java [Java]
var result = generator.logText();
```

```python [Python]
result = generator.log_text()
```

```go [Go]
result, _, err := generator.LogText(ctx)
```

```rust [Rust]
let result = generator.log_text()?;
```

```cpp [C++]
auto result = generator.log_text();
```

:::

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The generator log text

## random {#random}

Return a deterministic random number in the requested range.

::: code-group

```ts [TypeScript]
const result = generator.random(min, max);
```

```ts [WebAssembly]
const result = generator.random(options);
```

```csharp [C#]
var result = generator.Random(min, max);
```

```java [Java]
var result = generator.random(min, max);
```

```python [Python]
result = generator.random(min, max)
```

```go [Go]
result, _, err := generator.Random(ctx, options.RandomOptions{Max: max, Min: min})
```

```rust [Rust]
let result = generator.random(RandomOptions::new(max, min))?;
```

```cpp [C++]
auto result = generator.random(min, max);
```

:::

**Parameters** (the fields of `RandomOptions`)

| Name                                                                      | Type     | Required | Description                |
| ------------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go) | `number` | yes      | The exclusive upper bound. |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go) | `number` | yes      | The inclusive lower bound. |

**Returns** [RandomResult](/reference/sdk/models/r#RandomResult): A deterministic random value

## randomInt {#randomInt}

Return a deterministic random 64-bit integer in the requested range.

::: code-group

```ts [TypeScript]
const result = generator.randomInt(min, max);
```

```ts [WebAssembly]
const result = generator.randomInt(options);
```

```csharp [C#]
var result = generator.RandomInt(min, max);
```

```java [Java]
var result = generator.randomInt(min, max);
```

```python [Python]
result = generator.random_int(min, max)
```

```go [Go]
result, _, err := generator.RandomInt(ctx, options.RandomIntOptions{Max: max, Min: min})
```

```rust [Rust]
let result = generator.random_int(RandomIntOptions::new(max, min))?;
```

```cpp [C++]
auto result = generator.random_int(min, max);
```

:::

**Parameters** (the fields of `RandomIntOptions`)

| Name                                                                      | Type      | Required | Description                |
| ------------------------------------------------------------------------- | --------- | -------- | -------------------------- |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go) | `integer` | yes      | The exclusive upper bound. |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go) | `integer` | yes      | The inclusive lower bound. |

**Returns** [IntResult](/reference/sdk/models/i#IntResult): A deterministic random integer in min..max

## randomSeed {#randomSeed}

Return the current deterministic RNG seed.

::: code-group

```ts [TypeScript]
const result = generator.randomSeed();
```

```ts [WebAssembly]
const result = generator.randomSeed();
```

```csharp [C#]
var result = generator.RandomSeed();
```

```java [Java]
var result = generator.randomSeed();
```

```python [Python]
result = generator.random_seed()
```

```go [Go]
result, _, err := generator.RandomSeed(ctx)
```

```rust [Rust]
let result = generator.random_seed()?;
```

```cpp [C++]
auto result = generator.random_seed();
```

:::

**Returns** [SeedResult](/reference/sdk/models/s#SeedResult): The current RNG seed

## readMapsetFile {#readMapsetFile}

Read a text file relative to the mapset root.

::: code-group

```ts [TypeScript]
const result = generator.readMapsetFile(path);
```

```ts [WebAssembly]
const result = generator.readMapsetFile(options);
```

```csharp [C#]
var result = generator.ReadMapsetFile(path);
```

```java [Java]
var result = generator.readMapsetFile(path);
```

```python [Python]
result = generator.read_mapset_file(path)
```

```go [Go]
result, _, err := generator.ReadMapsetFile(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.read_mapset_file(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.read_mapset_file(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The mapset file's text contents

## readProjectFile {#readProjectFile}

Read a text file relative to the project root.

::: code-group

```ts [TypeScript]
const result = generator.readProjectFile(path);
```

```ts [WebAssembly]
const result = generator.readProjectFile(options);
```

```csharp [C#]
var result = generator.ReadProjectFile(path);
```

```java [Java]
var result = generator.readProjectFile(path);
```

```python [Python]
result = generator.read_project_file(path)
```

```go [Go]
result, _, err := generator.ReadProjectFile(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = generator.read_project_file(PathOptions::new(path))?;
```

```cpp [C++]
auto result = generator.read_project_file(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The project file's text contents

## rollbackTransaction {#rollbackTransaction}

Restore the storyboard to the most recent transaction snapshot.

::: code-group

```ts [TypeScript]
const result = generator.rollbackTransaction();
```

```ts [WebAssembly]
const result = generator.rollbackTransaction();
```

```csharp [C#]
var result = generator.RollbackTransaction();
```

```java [Java]
var result = generator.rollbackTransaction();
```

```python [Python]
result = generator.rollback_transaction()
```

```go [Go]
result, _, err := generator.RollbackTransaction(ctx)
```

```rust [Rust]
let result = generator.rollback_transaction()?;
```

```cpp [C++]
auto result = generator.rollback_transaction();
```

:::

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether a transaction was rolled back

## sampling {#sampling}

Return the generator's configured command sampling.

::: code-group

```ts [TypeScript]
const result = generator.sampling();
```

```ts [WebAssembly]
const result = generator.sampling();
```

```csharp [C#]
var result = generator.Sampling();
```

```java [Java]
var result = generator.sampling();
```

```python [Python]
result = generator.sampling()
```

```go [Go]
result, _, err := generator.Sampling(ctx)
```

```rust [Rust]
let result = generator.sampling()?;
```

```cpp [C++]
auto result = generator.sampling();
```

:::

**Returns** [CommandSampling](/reference/sdk/models/c#CommandSampling): The configured command sampling

## scenes {#scenes}

Return the scenes created in the runtime and their count.

::: code-group

```ts [TypeScript]
const result = generator.scenes();
```

```ts [WebAssembly]
const result = generator.scenes();
```

```csharp [C#]
var result = generator.Scenes();
```

```java [Java]
var result = generator.scenes();
```

```python [Python]
result = generator.scenes()
```

```go [Go]
result, _, err := generator.Scenes(ctx)
```

```rust [Rust]
let result = generator.scenes()?;
```

```cpp [C++]
auto result = generator.scenes();
```

:::

**Returns** [SceneListResult](/reference/sdk/models/s#SceneListResult): The runtime's scenes and count

## seed {#seed}

Set the generator's deterministic RNG seed and return it.

::: code-group

```ts [TypeScript]
const result = generator.seed(seed);
```

```ts [WebAssembly]
const result = generator.seed(options);
```

```csharp [C#]
var result = generator.Seed(seed);
```

```java [Java]
var result = generator.seed(seed);
```

```python [Python]
result = generator.seed(seed)
```

```go [Go]
result, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: seed})
```

```rust [Rust]
let result = generator.seed(RandomSeedOptions::new(seed))?;
```

```cpp [C++]
auto result = generator.seed(seed);
```

:::

**Parameters** (the fields of `RandomSeedOptions`)

| Name                                                                        | Type      | Required | Description       |
| --------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go) | `integer` | yes      | The new RNG seed. |

**Returns** [SeedResult](/reference/sdk/models/s#SeedResult): The applied RNG seed

## selectBeatmap {#selectBeatmap}

Select a loaded beatmap by difficulty name and report whether it exists.

::: code-group

```ts [TypeScript]
const result = generator.selectBeatmap(name);
```

```ts [WebAssembly]
const result = generator.selectBeatmap(options);
```

```csharp [C#]
var result = generator.SelectBeatmap(name);
```

```java [Java]
var result = generator.selectBeatmap(name);
```

```python [Python]
result = generator.select_beatmap(name)
```

```go [Go]
result, _, err := generator.SelectBeatmap(ctx, options.BeatmapNameOptions{Name: name})
```

```rust [Rust]
let result = generator.select_beatmap(BeatmapNameOptions::new(name))?;
```

```cpp [C++]
auto result = generator.select_beatmap(name);
```

:::

**Parameters** (the fields of `BeatmapNameOptions`)

| Name                                                                        | Type     | Required | Description                              |
| --------------------------------------------------------------------------- | -------- | -------- | ---------------------------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | `string` | yes      | The beatmap difficulty name (`version`). |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether a beatmap with the name exists and is now active

## selectDifficulty {#selectDifficulty}

Switch the active .osu difficulty of a runtime timeline context by name.

::: code-group

```ts [TypeScript]
const result = generator.selectDifficulty(difficulty);
const result = generator.selectDifficulty(difficulty, options);
```

```ts [WebAssembly]
const result = generator.selectDifficulty(options);
```

```csharp [C#]
var result = generator.SelectDifficulty(difficulty);
var result = generator.SelectDifficulty(difficulty, options);
```

```java [Java]
var result = generator.selectDifficulty(difficulty);
var result = generator.selectDifficulty(difficulty, options);
```

```python [Python]
result = generator.select_difficulty(difficulty)
result = generator.select_difficulty(difficulty, options)
```

```go [Go]
result, _, err := generator.SelectDifficulty(ctx, options.GeneratorSelectDifficultyOptions{Difficulty: difficulty})
```

```rust [Rust]
let result = generator.select_difficulty(GeneratorSelectDifficultyOptions::new(difficulty))?;
```

```cpp [C++]
auto result = generator.select_difficulty(difficulty);
auto result = generator.select_difficulty(difficulty, options);
```

:::

**Parameters** (the fields of `GeneratorSelectDifficultyOptions`)

| Name                                                                                    | Type                | Required | Description                                                  |
| --------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------ |
| `difficulty` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Difficulty` (C#, Go) | `string`            | yes      | The difficulty name (`.osu` `version`) to activate.          |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)         | `string` \| `null`  |          | The mapset name (defaults to the active mapset).             |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)     | `integer` \| `null` |          | The target timeline index (defaults to the active timeline). |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the difficulty was selected

## selectMapset {#selectMapset}

Switch the active mapset of a runtime timeline context by name.

::: code-group

```ts [TypeScript]
const result = generator.selectMapset(name);
const result = generator.selectMapset(name, options);
```

```ts [WebAssembly]
const result = generator.selectMapset(options);
```

```csharp [C#]
var result = generator.SelectMapset(name);
var result = generator.SelectMapset(name, options);
```

```java [Java]
var result = generator.selectMapset(name);
var result = generator.selectMapset(name, options);
```

```python [Python]
result = generator.select_mapset(name)
result = generator.select_mapset(name, options)
```

```go [Go]
result, _, err := generator.SelectMapset(ctx, options.GeneratorSelectMapsetOptions{Name: name})
```

```rust [Rust]
let result = generator.select_mapset(GeneratorSelectMapsetOptions::new(name))?;
```

```cpp [C++]
auto result = generator.select_mapset(name);
auto result = generator.select_mapset(name, options);
```

:::

**Parameters** (the fields of `GeneratorSelectMapsetOptions`)

| Name                                                                                | Type                | Required | Description                                                  |
| ----------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------ |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)         | `string`            | yes      | The mapset name to activate.                                 |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null` |          | The target timeline index (defaults to the active timeline). |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the mapset was selected

## selectTimeline {#selectTimeline}

Select the active timeline context by index or name for generator context queries.

::: code-group

```ts [TypeScript]
const result = generator.selectTimeline();
const result = generator.selectTimeline(index);
const result = generator.selectTimeline(index, options);
```

```ts [WebAssembly]
const result = generator.selectTimeline(options);
```

```csharp [C#]
var result = generator.SelectTimeline();
var result = generator.SelectTimeline(index);
var result = generator.SelectTimeline(index, options);
```

```java [Java]
var result = generator.selectTimeline();
var result = generator.selectTimeline(index);
var result = generator.selectTimeline(index, options);
```

```python [Python]
result = generator.select_timeline()
result = generator.select_timeline(index)
result = generator.select_timeline(index, options)
```

```go [Go]
result, _, err := generator.SelectTimeline(ctx, options.GeneratorTimelineSelectOptions{})
```

```rust [Rust]
let result = generator.select_timeline(GeneratorTimelineSelectOptions::default())?;
```

```cpp [C++]
auto result = generator.select_timeline();
auto result = generator.select_timeline(index);
auto result = generator.select_timeline(index, options);
```

:::

**Parameters** (the fields of `GeneratorTimelineSelectOptions`)

| Name                                                                          | Type                | Required | Description                                                            |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The timeline index to select (by list position when `name` is absent). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The timeline name to select.                                           |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether a matching timeline was selected

## setLog {#setLog}

Replace the generator log text.

::: code-group

```ts [TypeScript]
const result = generator.setLog(text);
```

```ts [WebAssembly]
const result = generator.setLog(options);
```

```csharp [C#]
var result = generator.SetLog(text);
```

```java [Java]
var result = generator.setLog(text);
```

```python [Python]
result = generator.set_log(text)
```

```go [Go]
result, _, err := generator.SetLog(ctx, options.TextRequestOptions{Text: text})
```

```rust [Rust]
let result = generator.set_log(TextRequestOptions::new(text))?;
```

```cpp [C++]
auto result = generator.set_log(text);
```

:::

**Parameters** (the fields of `TextRequestOptions`)

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The generator log text was replaced

## spriteCount {#spriteCount}

Return the number of sprites in the generated storyboard.

::: code-group

```ts [TypeScript]
const result = generator.spriteCount();
```

```ts [WebAssembly]
const result = generator.spriteCount();
```

```csharp [C#]
var result = generator.SpriteCount();
```

```java [Java]
var result = generator.spriteCount();
```

```python [Python]
result = generator.sprite_count()
```

```go [Go]
result, _, err := generator.SpriteCount(ctx)
```

```rust [Rust]
let result = generator.sprite_count()?;
```

```cpp [C++]
auto result = generator.sprite_count();
```

:::

**Returns** [SpriteCountResult](/reference/sdk/models/s#SpriteCountResult): The storyboard sprite count

## storyboard {#storyboard}

Return the current storyboard model built by the generator.

::: code-group

```ts [TypeScript]
const result = generator.storyboard();
```

```ts [WebAssembly]
const result = generator.storyboard();
```

```csharp [C#]
var result = generator.Storyboard();
```

```java [Java]
var result = generator.storyboard();
```

```python [Python]
result = generator.storyboard()
```

```go [Go]
result, _, err := generator.Storyboard(ctx)
```

```rust [Rust]
let result = generator.storyboard()?;
```

```cpp [C++]
auto result = generator.storyboard();
```

:::

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The built storyboard model

## timingPointAt {#timingPointAt}

Return the red timing point active in the loaded beatmap at a time.

::: code-group

```ts [TypeScript]
const result = generator.timingPointAt(time);
```

```ts [WebAssembly]
const result = generator.timingPointAt(options);
```

```csharp [C#]
var result = generator.TimingPointAt(time);
```

```java [Java]
var result = generator.timingPointAt(time);
```

```python [Python]
result = generator.timing_point_at(time)
```

```go [Go]
result, _, err := generator.TimingPointAt(ctx, options.TimeOptions{Time: time})
```

```rust [Rust]
let result = generator.timing_point_at(TimeOptions::new(time))?;
```

```cpp [C++]
auto result = generator.timing_point_at(time);
```

:::

**Parameters** (the fields of `TimeOptions`)

| Name                                                                        | Type     | Required | Description               |
| --------------------------------------------------------------------------- | -------- | -------- | ------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number` | yes      | The time in milliseconds. |

**Returns** [ControlPoint](/reference/sdk/models/c#ControlPoint): The active red timing point

## timingPoints {#timingPoints}

Return the red timing points from the loaded beatmap.

::: code-group

```ts [TypeScript]
const result = generator.timingPoints();
```

```ts [WebAssembly]
const result = generator.timingPoints();
```

```csharp [C#]
var result = generator.TimingPoints();
```

```java [Java]
var result = generator.timingPoints();
```

```python [Python]
result = generator.timing_points()
```

```go [Go]
result, _, err := generator.TimingPoints(ctx)
```

```rust [Rust]
let result = generator.timing_points()?;
```

```cpp [C++]
auto result = generator.timing_points();
```

:::

**Returns** [TimingPointsResult](/reference/sdk/models/t#TimingPointsResult): The active beatmap's red timing points

## timingTicks {#timingTicks}

Generate timing ticks over a span using the loaded beatmap.

::: code-group

```ts [TypeScript]
const result = generator.timingTicks(startTime, endTime, snapDivisor);
```

```ts [WebAssembly]
const result = generator.timingTicks(options);
```

```csharp [C#]
var result = generator.TimingTicks(startTime, endTime, snapDivisor);
```

```java [Java]
var result = generator.timingTicks(startTime, endTime, snapDivisor);
```

```python [Python]
result = generator.timing_ticks(startTime, endTime, snapDivisor)
```

```go [Go]
result, _, err := generator.TimingTicks(ctx, options.TimingTickSpanOptions{EndTime: endTime, SnapDivisor: snapDivisor, StartTime: startTime})
```

```rust [Rust]
let result = generator.timing_ticks(TimingTickSpanOptions::new(end_time, snap_divisor, start_time))?;
```

```cpp [C++]
auto result = generator.timing_ticks(start_time, end_time, snap_divisor);
```

:::

**Parameters** (the fields of `TimingTickSpanOptions`)

| Name                                                                                                        | Type      | Required | Description                                                         |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)             | `number`  | yes      | The range end time in milliseconds.                                 |
| `snapDivisor` (TypeScript, WebAssembly, Java, Python) · `SnapDivisor` (C#, Go) · `snap_divisor` (Rust, C++) | `integer` | yes      | The subdivision count per beat (for example `4` for quarter beats). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)       | `number`  | yes      | The range start time in milliseconds.                               |

**Returns** [TimingTicksResult](/reference/sdk/models/t#TimingTicksResult): The timing ticks in the requested range

## world {#world}

Return the runtime's single world, or null when no world has been created yet.

::: code-group

```ts [TypeScript]
const result = generator.world();
```

```ts [WebAssembly]
const result = generator.world();
```

```csharp [C#]
var result = generator.World();
```

```java [Java]
var result = generator.world();
```

```python [Python]
result = generator.world()
```

```go [Go]
result, _, err := generator.World(ctx)
```

```rust [Rust]
let result = generator.world()?;
```

```cpp [C++]
auto result = generator.world();
```

:::

**Returns** [OptionalWorldResult](/reference/sdk/models/o#OptionalWorldResult): The runtime's world, or null
