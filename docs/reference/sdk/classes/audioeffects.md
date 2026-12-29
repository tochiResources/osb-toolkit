---
title: AudioEffects
outline: [2]
---

# AudioEffects

A library class: its methods are called on the class itself.

| Method                                    | Summary                                                                                              |
| ----------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| [createBackwards](#createBackwards)       | Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.       |
| [createBassTreble](#createBassTreble)     | Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.   |
| [createCompressor](#createCompressor)     | Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.      |
| [createDelay](#createDelay)               | Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.           |
| [createDistortion](#createDistortion)     | Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.      |
| [createFlangeChorus](#createFlangeChorus) | Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults. |
| [createGate](#createGate)                 | Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.            |
| [createHighLowPass](#createHighLowPass)   | Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.   |
| [createModulator](#createModulator)       | Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.       |
| [createParametricEQ](#createParametricEQ) | Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.   |
| [createReverb](#createReverb)             | Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.          |
| [createStereoMixer](#createStereoMixer)   | Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.    |
| [createTone](#createTone)                 | Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.            |

## createBackwards {#createBackwards}

Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createBackwards(swapChannels);
```

```ts [WebAssembly]
const result = AudioEffects.createBackwards(options);
```

```csharp [C#]
var result = AudioEffects.CreateBackwards(swapChannels);
```

```java [Java]
var result = AudioEffects.createBackwards(swapChannels);
```

```python [Python]
result = AudioEffects.create_backwards(swapChannels)
```

```go [Go]
result, _, err := client.AudioEffects.CreateBackwards(ctx, options.CreateBackwardsOptions{})
```

```rust [Rust]
let result = AudioEffects::create_backwards(CreateBackwardsOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_backwards(swap_channels);
```

:::

**Parameters** (the fields of `CreateBackwardsOptions`)

| Name                                                                                                           | Type                | Required | Description    |
| -------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------- |
| `swapChannels` (TypeScript, WebAssembly, Java, Python) · `SwapChannels` (C#, Go) · `swap_channels` (Rust, C++) | `boolean` \| `null` |          | Swap Channels. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBassTreble {#createBassTreble}

Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createBassTreble(bass, treble);
```

```ts [WebAssembly]
const result = AudioEffects.createBassTreble(options);
```

```csharp [C#]
var result = AudioEffects.CreateBassTreble(bass, treble);
```

```java [Java]
var result = AudioEffects.createBassTreble(bass, treble);
```

```python [Python]
result = AudioEffects.create_bass_treble(bass, treble)
```

```go [Go]
result, _, err := client.AudioEffects.CreateBassTreble(ctx, options.CreateBassTrebleOptions{})
```

```rust [Rust]
let result = AudioEffects::create_bass_treble(CreateBassTrebleOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_bass_treble(bass, treble);
```

:::

**Parameters** (the fields of `CreateBassTrebleOptions`)

| Name                                                                            | Type               | Required | Description               |
| ------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------- |
| `bass` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bass` (C#, Go)     | `number` \| `null` |          | Bass [range -100..100].   |
| `treble` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Treble` (C#, Go) | `number` \| `null` |          | Treble [range -100..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCompressor {#createCompressor}

Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createCompressor(
    threshold,
    ratio,
    knee,
    attack,
    release,
    autoRelease,
    makeupGain,
    outputLimit
);
```

```ts [WebAssembly]
const result = AudioEffects.createCompressor(options);
```

```csharp [C#]
var result = AudioEffects.CreateCompressor(threshold, ratio, knee, attack, release, autoRelease, makeupGain, outputLimit);
```

```java [Java]
var result = AudioEffects.createCompressor(threshold, ratio, knee, attack, release, autoRelease, makeupGain, outputLimit);
```

```python [Python]
result = AudioEffects.create_compressor(threshold, ratio, knee, attack, release, autoRelease, makeupGain, outputLimit)
```

```go [Go]
result, _, err := client.AudioEffects.CreateCompressor(ctx, options.CreateCompressorOptions{})
```

```rust [Rust]
let result = AudioEffects::create_compressor(CreateCompressorOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_compressor(threshold, ratio, knee, attack, release, auto_release, makeup_gain, output_limit);
```

:::

**Parameters** (the fields of `CreateCompressorOptions`)

| Name                                                                                                        | Type                | Required | Description                       |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------- |
| `attack` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Attack` (C#, Go)                             | `number` \| `null`  |          | Attack (ms) [range 0..400].       |
| `autoRelease` (TypeScript, WebAssembly, Java, Python) · `AutoRelease` (C#, Go) · `auto_release` (Rust, C++) | `boolean` \| `null` |          | Auto Release.                     |
| `knee` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Knee` (C#, Go)                                 | `number` \| `null`  |          | Knee (dB) [range 0..30].          |
| `makeupGain` (TypeScript, WebAssembly, Java, Python) · `MakeupGain` (C#, Go) · `makeup_gain` (Rust, C++)    | `number` \| `null`  |          | Makeup Gain (dB) [range -30..30]. |
| `outputLimit` (TypeScript, WebAssembly, Java, Python) · `OutputLimit` (C#, Go) · `output_limit` (Rust, C++) | `number` \| `null`  |          | Output Limit (dB) [range -30..0]. |
| `ratio` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ratio` (C#, Go)                               | `number` \| `null`  |          | Ratio (x:1) [range 0.4..30].      |
| `release` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Release` (C#, Go)                           | `number` \| `null`  |          | Release (ms) [range 1..4000].     |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                       | `number` \| `null`  |          | Threshold (dB) [range -60..0].    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDelay {#createDelay}

Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createDelay(delayTime, delayAmount, feedback, dryOut, wetOut);
```

```ts [WebAssembly]
const result = AudioEffects.createDelay(options);
```

```csharp [C#]
var result = AudioEffects.CreateDelay(delayTime, delayAmount, feedback, dryOut, wetOut);
```

```java [Java]
var result = AudioEffects.createDelay(delayTime, delayAmount, feedback, dryOut, wetOut);
```

```python [Python]
result = AudioEffects.create_delay(delayTime, delayAmount, feedback, dryOut, wetOut)
```

```go [Go]
result, _, err := client.AudioEffects.CreateDelay(ctx, options.CreateDelayOptions{})
```

```rust [Rust]
let result = AudioEffects::create_delay(CreateDelayOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_delay(delay_time, delay_amount, feedback, dry_out, wet_out);
```

:::

**Parameters** (the fields of `CreateDelayOptions`)

| Name                                                                                                        | Type               | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------- |
| `delayAmount` (TypeScript, WebAssembly, Java, Python) · `DelayAmount` (C#, Go) · `delay_amount` (Rust, C++) | `number` \| `null` |          | Delay Amount [range 0..100].                |
| `delayTime` (TypeScript, WebAssembly, Java, Python) · `DelayTime` (C#, Go) · `delay_time` (Rust, C++)       | `number` \| `null` |          | Delay Time (milliseconds) [range 1..10000]. |
| `dryOut` (TypeScript, WebAssembly, Java, Python) · `DryOut` (C#, Go) · `dry_out` (Rust, C++)                | `number` \| `null` |          | Dry Out [range 0..100].                     |
| `feedback` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feedback` (C#, Go)                         | `number` \| `null` |          | Feedback [range 0..100].                    |
| `wetOut` (TypeScript, WebAssembly, Java, Python) · `WetOut` (C#, Go) · `wet_out` (Rust, C++)                | `number` \| `null` |          | Wet Out [range 0..100].                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDistortion {#createDistortion}

Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createDistortion(
    distortionType,
    drive,
    gain,
    mix,
    volume,
    bitDepth,
    downsample
);
```

```ts [WebAssembly]
const result = AudioEffects.createDistortion(options);
```

```csharp [C#]
var result = AudioEffects.CreateDistortion(distortionType, drive, gain, mix, volume, bitDepth, downsample);
```

```java [Java]
var result = AudioEffects.createDistortion(distortionType, drive, gain, mix, volume, bitDepth, downsample);
```

```python [Python]
result = AudioEffects.create_distortion(distortionType, drive, gain, mix, volume, bitDepth, downsample)
```

```go [Go]
result, _, err := client.AudioEffects.CreateDistortion(ctx, options.CreateDistortionOptions{})
```

```rust [Rust]
let result = AudioEffects::create_distortion(CreateDistortionOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_distortion(distortion_type, drive, gain, mix, volume, bit_depth, downsample);
```

:::

**Parameters** (the fields of `CreateDistortionOptions`)

| Name                                                                                                                 | Type                | Required | Description                                                                            |
| -------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------- |
| `bitDepth` (TypeScript, WebAssembly, Java, Python) · `BitDepth` (C#, Go) · `bit_depth` (Rust, C++)                   | `number` \| `null`  |          | Resolution (bit) [range 1..24].                                                        |
| `distortionType` (TypeScript, WebAssembly, Java, Python) · `DistortionType` (C#, Go) · `distortion_type` (Rust, C++) | `integer` \| `null` |          | Type (0: Soft Clip, 1: Hard Clip, 2: Saturation 1, 3: Saturation 2, 4: Tube, 5: Fuzz). |
| `downsample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Downsample` (C#, Go)                              | `number` \| `null`  |          | Downsample (x) [range 1..64].                                                          |
| `drive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Drive` (C#, Go)                                        | `number` \| `null`  |          | Drive [range 0..100].                                                                  |
| `gain` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gain` (C#, Go)                                          | `number` \| `null`  |          | Gain [range 0..300].                                                                   |
| `mix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mix` (C#, Go)                                            | `number` \| `null`  |          | Mix [range 0..100].                                                                    |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                                      | `number` \| `null`  |          | Volume [range 0..100].                                                                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFlangeChorus {#createFlangeChorus}

Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createFlangeChorus(
    voiceSeparationTime,
    voices,
    modulationRate,
    modulationDepth,
    voicePhaseChange,
    invertPhase,
    stereoVoices,
    dryOut,
    wetOut
);
```

```ts [WebAssembly]
const result = AudioEffects.createFlangeChorus(options);
```

```csharp [C#]
var result = AudioEffects.CreateFlangeChorus(voiceSeparationTime, voices, modulationRate, modulationDepth, voicePhaseChange, invertPhase, stereoVoices, dryOut, wetOut);
```

```java [Java]
var result = AudioEffects.createFlangeChorus(voiceSeparationTime, voices, modulationRate, modulationDepth, voicePhaseChange, invertPhase, stereoVoices, dryOut, wetOut);
```

```python [Python]
result = AudioEffects.create_flange_chorus(voiceSeparationTime, voices, modulationRate, modulationDepth, voicePhaseChange, invertPhase, stereoVoices, dryOut, wetOut)
```

```go [Go]
result, _, err := client.AudioEffects.CreateFlangeChorus(ctx, options.CreateFlangeChorusOptions{})
```

```rust [Rust]
let result = AudioEffects::create_flange_chorus(CreateFlangeChorusOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_flange_chorus(voice_separation_time, voices, modulation_rate, modulation_depth, voice_phase_change, invert_phase, stereo_voices, dry_out, wet_out);
```

:::

**Parameters** (the fields of `CreateFlangeChorusOptions`)

| Name                                                                                                                                 | Type                | Required | Description                                |
| ------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ------------------------------------------ |
| `dryOut` (TypeScript, WebAssembly, Java, Python) · `DryOut` (C#, Go) · `dry_out` (Rust, C++)                                         | `number` \| `null`  |          | Dry Out [range 0..100].                    |
| `invertPhase` (TypeScript, WebAssembly, Java, Python) · `InvertPhase` (C#, Go) · `invert_phase` (Rust, C++)                          | `boolean` \| `null` |          | Invert Phase.                              |
| `modulationDepth` (TypeScript, WebAssembly, Java, Python) · `ModulationDepth` (C#, Go) · `modulation_depth` (Rust, C++)              | `number` \| `null`  |          | Modulation Depth [range 0..100].           |
| `modulationRate` (TypeScript, WebAssembly, Java, Python) · `ModulationRate` (C#, Go) · `modulation_rate` (Rust, C++)                 | `number` \| `null`  |          | Modulation Rate [range 0..10].             |
| `stereoVoices` (TypeScript, WebAssembly, Java, Python) · `StereoVoices` (C#, Go) · `stereo_voices` (Rust, C++)                       | `boolean` \| `null` |          | Stereo Voices.                             |
| `voicePhaseChange` (TypeScript, WebAssembly, Java, Python) · `VoicePhaseChange` (C#, Go) · `voice_phase_change` (Rust, C++)          | `number` \| `null`  |          | Voice Phase Change.                        |
| `voiceSeparationTime` (TypeScript, WebAssembly, Java, Python) · `VoiceSeparationTime` (C#, Go) · `voice_separation_time` (Rust, C++) | `number` \| `null`  |          | Voice Separation Time (ms) [range 0..100]. |
| `voices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Voices` (C#, Go)                                                      | `number` \| `null`  |          | Voices [range 1..8].                       |
| `wetOut` (TypeScript, WebAssembly, Java, Python) · `WetOut` (C#, Go) · `wet_out` (Rust, C++)                                         | `number` \| `null`  |          | Wet Out [range 0..100].                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGate {#createGate}

Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createGate(threshold, attack, hold, release);
```

```ts [WebAssembly]
const result = AudioEffects.createGate(options);
```

```csharp [C#]
var result = AudioEffects.CreateGate(threshold, attack, hold, release);
```

```java [Java]
var result = AudioEffects.createGate(threshold, attack, hold, release);
```

```python [Python]
result = AudioEffects.create_gate(threshold, attack, hold, release)
```

```go [Go]
result, _, err := client.AudioEffects.CreateGate(ctx, options.CreateGateOptions{})
```

```rust [Rust]
let result = AudioEffects::create_gate(CreateGateOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_gate(threshold, attack, hold, release);
```

:::

**Parameters** (the fields of `CreateGateOptions`)

| Name                                                                                  | Type               | Required | Description                    |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------ |
| `attack` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Attack` (C#, Go)       | `number` \| `null` |          | Attack (ms) [range 0..1000].   |
| `hold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hold` (C#, Go)           | `number` \| `null` |          | Hold (ms) [range 0..2500].     |
| `release` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Release` (C#, Go)     | `number` \| `null` |          | Release (ms) [range 5..4000].  |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go) | `number` \| `null` |          | Threshold (dB) [range -60..0]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createHighLowPass {#createHighLowPass}

Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createHighLowPass(filterOptions, cutoffFrequency, dryOut, wetOut);
```

```ts [WebAssembly]
const result = AudioEffects.createHighLowPass(options);
```

```csharp [C#]
var result = AudioEffects.CreateHighLowPass(filterOptions, cutoffFrequency, dryOut, wetOut);
```

```java [Java]
var result = AudioEffects.createHighLowPass(filterOptions, cutoffFrequency, dryOut, wetOut);
```

```python [Python]
result = AudioEffects.create_high_low_pass(filterOptions, cutoffFrequency, dryOut, wetOut)
```

```go [Go]
result, _, err := client.AudioEffects.CreateHighLowPass(ctx, options.CreateHighLowPassOptions{})
```

```rust [Rust]
let result = AudioEffects::create_high_low_pass(CreateHighLowPassOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_high_low_pass(filter_options, cutoff_frequency, dry_out, wet_out);
```

:::

**Parameters** (the fields of `CreateHighLowPassOptions`)

| Name                                                                                                                    | Type                | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------- |
| `cutoffFrequency` (TypeScript, WebAssembly, Java, Python) · `CutoffFrequency` (C#, Go) · `cutoff_frequency` (Rust, C++) | `number` \| `null`  |          | Cutoff Frequency [range 20..20000].         |
| `dryOut` (TypeScript, WebAssembly, Java, Python) · `DryOut` (C#, Go) · `dry_out` (Rust, C++)                            | `number` \| `null`  |          | Dry Out [range 0..100].                     |
| `filterOptions` (TypeScript, WebAssembly, Java, Python) · `FilterOptions` (C#, Go) · `filter_options` (Rust, C++)       | `integer` \| `null` |          | Filter Options (0: High Pass, 1: Low Pass). |
| `wetOut` (TypeScript, WebAssembly, Java, Python) · `WetOut` (C#, Go) · `wet_out` (Rust, C++)                            | `number` \| `null`  |          | Wet Out [range 0..100].                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createModulator {#createModulator}

Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createModulator(
    modulationType,
    modulationRate,
    modulationDepth,
    amplitudeModulation
);
```

```ts [WebAssembly]
const result = AudioEffects.createModulator(options);
```

```csharp [C#]
var result = AudioEffects.CreateModulator(modulationType, modulationRate, modulationDepth, amplitudeModulation);
```

```java [Java]
var result = AudioEffects.createModulator(modulationType, modulationRate, modulationDepth, amplitudeModulation);
```

```python [Python]
result = AudioEffects.create_modulator(modulationType, modulationRate, modulationDepth, amplitudeModulation)
```

```go [Go]
result, _, err := client.AudioEffects.CreateModulator(ctx, options.CreateModulatorOptions{})
```

```rust [Rust]
let result = AudioEffects::create_modulator(CreateModulatorOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_modulator(modulation_type, modulation_rate, modulation_depth, amplitude_modulation);
```

:::

**Parameters** (the fields of `CreateModulatorOptions`)

| Name                                                                                                                                | Type                | Required | Description                             |
| ----------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------- |
| `amplitudeModulation` (TypeScript, WebAssembly, Java, Python) · `AmplitudeModulation` (C#, Go) · `amplitude_modulation` (Rust, C++) | `number` \| `null`  |          | Amplitude Modulation [range 0..100].    |
| `modulationDepth` (TypeScript, WebAssembly, Java, Python) · `ModulationDepth` (C#, Go) · `modulation_depth` (Rust, C++)             | `number` \| `null`  |          | Modulation Depth [range 0..100].        |
| `modulationRate` (TypeScript, WebAssembly, Java, Python) · `ModulationRate` (C#, Go) · `modulation_rate` (Rust, C++)                | `number` \| `null`  |          | Modulation Rate [range 0..100].         |
| `modulationType` (TypeScript, WebAssembly, Java, Python) · `ModulationType` (C#, Go) · `modulation_type` (Rust, C++)                | `integer` \| `null` |          | Modulation Type (0: Sine, 1: Triangle). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createParametricEQ {#createParametricEQ}

Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createParametricEQ(
    band1Enable,
    band1Frequency,
    band1Bandwidth,
    band1BoostCut,
    band2Enable,
    band2Frequency,
    band2Bandwidth,
    band2BoostCut,
    band3Enable,
    band3Frequency,
    band3Bandwidth,
    band3BoostCut
);
```

```ts [WebAssembly]
const result = AudioEffects.createParametricEQ(options);
```

```csharp [C#]
var result = AudioEffects.CreateParametricEQ(band1Enable, band1Frequency, band1Bandwidth, band1BoostCut, band2Enable, band2Frequency, band2Bandwidth, band2BoostCut, band3Enable, band3Frequency, band3Bandwidth, band3BoostCut);
```

```java [Java]
var result = AudioEffects.createParametricEQ(band1Enable, band1Frequency, band1Bandwidth, band1BoostCut, band2Enable, band2Frequency, band2Bandwidth, band2BoostCut, band3Enable, band3Frequency, band3Bandwidth, band3BoostCut);
```

```python [Python]
result = AudioEffects.create_parametric_eq(band1Enable, band1Frequency, band1Bandwidth, band1BoostCut, band2Enable, band2Frequency, band2Bandwidth, band2BoostCut, band3Enable, band3Frequency, band3Bandwidth, band3BoostCut)
```

```go [Go]
result, _, err := client.AudioEffects.CreateParametricEQ(ctx, options.CreateParametricEQOptions{})
```

```rust [Rust]
let result = AudioEffects::create_parametric_eq(CreateParametricEQOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_parametric_eq(band1_enable, band1_frequency, band1_bandwidth, band1_boost_cut, band2_enable, band2_frequency, band2_bandwidth, band2_boost_cut, band3_enable, band3_frequency, band3_bandwidth, band3_boost_cut);
```

:::

**Parameters** (the fields of `CreateParametricEQOptions`)

| Name                                                                                                                 | Type                | Required | Description                         |
| -------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------- |
| `band1Bandwidth` (TypeScript, WebAssembly, Java, Python) · `Band1Bandwidth` (C#, Go) · `band1_bandwidth` (Rust, C++) | `number` \| `null`  |          | Band 1 Bandwidth [range 1..100].    |
| `band1BoostCut` (TypeScript, WebAssembly, Java, Python) · `Band1BoostCut` (C#, Go) · `band1_boost_cut` (Rust, C++)   | `number` \| `null`  |          | Band 1 Boost/Cut [range -24..24].   |
| `band1Enable` (TypeScript, WebAssembly, Java, Python) · `Band1Enable` (C#, Go) · `band1_enable` (Rust, C++)          | `boolean` \| `null` |          | Band 1 Enabled.                     |
| `band1Frequency` (TypeScript, WebAssembly, Java, Python) · `Band1Frequency` (C#, Go) · `band1_frequency` (Rust, C++) | `number` \| `null`  |          | Band 1 Frequency [range 20..20000]. |
| `band2Bandwidth` (TypeScript, WebAssembly, Java, Python) · `Band2Bandwidth` (C#, Go) · `band2_bandwidth` (Rust, C++) | `number` \| `null`  |          | Band 2 Bandwidth [range 1..100].    |
| `band2BoostCut` (TypeScript, WebAssembly, Java, Python) · `Band2BoostCut` (C#, Go) · `band2_boost_cut` (Rust, C++)   | `number` \| `null`  |          | Band 2 Boost/Cut [range -24..24].   |
| `band2Enable` (TypeScript, WebAssembly, Java, Python) · `Band2Enable` (C#, Go) · `band2_enable` (Rust, C++)          | `boolean` \| `null` |          | Band 2 Enabled.                     |
| `band2Frequency` (TypeScript, WebAssembly, Java, Python) · `Band2Frequency` (C#, Go) · `band2_frequency` (Rust, C++) | `number` \| `null`  |          | Band 2 Frequency [range 20..20000]. |
| `band3Bandwidth` (TypeScript, WebAssembly, Java, Python) · `Band3Bandwidth` (C#, Go) · `band3_bandwidth` (Rust, C++) | `number` \| `null`  |          | Band 3 Bandwidth [range 1..100].    |
| `band3BoostCut` (TypeScript, WebAssembly, Java, Python) · `Band3BoostCut` (C#, Go) · `band3_boost_cut` (Rust, C++)   | `number` \| `null`  |          | Band 3 Boost/Cut [range -24..24].   |
| `band3Enable` (TypeScript, WebAssembly, Java, Python) · `Band3Enable` (C#, Go) · `band3_enable` (Rust, C++)          | `boolean` \| `null` |          | Band 3 Enabled.                     |
| `band3Frequency` (TypeScript, WebAssembly, Java, Python) · `Band3Frequency` (C#, Go) · `band3_frequency` (Rust, C++) | `number` \| `null`  |          | Band 3 Frequency [range 20..20000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createReverb {#createReverb}

Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createReverb(reverbTime, diffusion, decay, brightness, dryOut, wetOut);
```

```ts [WebAssembly]
const result = AudioEffects.createReverb(options);
```

```csharp [C#]
var result = AudioEffects.CreateReverb(reverbTime, diffusion, decay, brightness, dryOut, wetOut);
```

```java [Java]
var result = AudioEffects.createReverb(reverbTime, diffusion, decay, brightness, dryOut, wetOut);
```

```python [Python]
result = AudioEffects.create_reverb(reverbTime, diffusion, decay, brightness, dryOut, wetOut)
```

```go [Go]
result, _, err := client.AudioEffects.CreateReverb(ctx, options.CreateReverbOptions{})
```

```rust [Rust]
let result = AudioEffects::create_reverb(CreateReverbOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_reverb(reverb_time, diffusion, decay, brightness, dry_out, wet_out);
```

:::

**Parameters** (the fields of `CreateReverbOptions`)

| Name                                                                                                     | Type               | Required | Description                                 |
| -------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------- |
| `brightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brightness` (C#, Go)                  | `number` \| `null` |          | Brightness [range 0..100].                  |
| `decay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decay` (C#, Go)                            | `number` \| `null` |          | Decay [range 0..100].                       |
| `diffusion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Diffusion` (C#, Go)                    | `number` \| `null` |          | Diffusion [range 0..100].                   |
| `dryOut` (TypeScript, WebAssembly, Java, Python) · `DryOut` (C#, Go) · `dry_out` (Rust, C++)             | `number` \| `null` |          | Dry Out [range 0..100].                     |
| `reverbTime` (TypeScript, WebAssembly, Java, Python) · `ReverbTime` (C#, Go) · `reverb_time` (Rust, C++) | `number` \| `null` |          | Reverb Time (milliseconds) [range 1..5000]. |
| `wetOut` (TypeScript, WebAssembly, Java, Python) · `WetOut` (C#, Go) · `wet_out` (Rust, C++)             | `number` \| `null` |          | Wet Out [range 0..100].                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createStereoMixer {#createStereoMixer}

Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createStereoMixer(
    leftLevel,
    rightLevel,
    leftPan,
    rightPan,
    invertPhase
);
```

```ts [WebAssembly]
const result = AudioEffects.createStereoMixer(options);
```

```csharp [C#]
var result = AudioEffects.CreateStereoMixer(leftLevel, rightLevel, leftPan, rightPan, invertPhase);
```

```java [Java]
var result = AudioEffects.createStereoMixer(leftLevel, rightLevel, leftPan, rightPan, invertPhase);
```

```python [Python]
result = AudioEffects.create_stereo_mixer(leftLevel, rightLevel, leftPan, rightPan, invertPhase)
```

```go [Go]
result, _, err := client.AudioEffects.CreateStereoMixer(ctx, options.CreateStereoMixerOptions{})
```

```rust [Rust]
let result = AudioEffects::create_stereo_mixer(CreateStereoMixerOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_stereo_mixer(left_level, right_level, left_pan, right_pan, invert_phase);
```

:::

**Parameters** (the fields of `CreateStereoMixerOptions`)

| Name                                                                                                        | Type                | Required | Description                  |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------- |
| `invertPhase` (TypeScript, WebAssembly, Java, Python) · `InvertPhase` (C#, Go) · `invert_phase` (Rust, C++) | `boolean` \| `null` |          | Invert Phase.                |
| `leftLevel` (TypeScript, WebAssembly, Java, Python) · `LeftLevel` (C#, Go) · `left_level` (Rust, C++)       | `number` \| `null`  |          | Left Level [range 0..400].   |
| `leftPan` (TypeScript, WebAssembly, Java, Python) · `LeftPan` (C#, Go) · `left_pan` (Rust, C++)             | `number` \| `null`  |          | Left Pan [range -100..100].  |
| `rightLevel` (TypeScript, WebAssembly, Java, Python) · `RightLevel` (C#, Go) · `right_level` (Rust, C++)    | `number` \| `null`  |          | Right Level [range 0..400].  |
| `rightPan` (TypeScript, WebAssembly, Java, Python) · `RightPan` (C#, Go) · `right_pan` (Rust, C++)          | `number` \| `null`  |          | Right Pan [range -100..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTone {#createTone}

Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = AudioEffects.createTone(
    waveformOptions,
    frequency1,
    frequency2,
    frequency3,
    frequency4,
    frequency5,
    level
);
```

```ts [WebAssembly]
const result = AudioEffects.createTone(options);
```

```csharp [C#]
var result = AudioEffects.CreateTone(waveformOptions, frequency1, frequency2, frequency3, frequency4, frequency5, level);
```

```java [Java]
var result = AudioEffects.createTone(waveformOptions, frequency1, frequency2, frequency3, frequency4, frequency5, level);
```

```python [Python]
result = AudioEffects.create_tone(waveformOptions, frequency1, frequency2, frequency3, frequency4, frequency5, level)
```

```go [Go]
result, _, err := client.AudioEffects.CreateTone(ctx, options.CreateToneOptions{})
```

```rust [Rust]
let result = AudioEffects::create_tone(CreateToneOptions::default())?;
```

```cpp [C++]
auto result = AudioEffects::create_tone(waveform_options, frequency1, frequency2, frequency3, frequency4, frequency5, level);
```

:::

**Parameters** (the fields of `CreateToneOptions`)

| Name                                                                                                                    | Type                | Required | Description                                                                 |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------------------- |
| `frequency1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frequency1` (C#, Go)                                 | `number` \| `null`  |          | Frequency 1 [range 0..22000].                                               |
| `frequency2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frequency2` (C#, Go)                                 | `number` \| `null`  |          | Frequency 2 [range 0..22000].                                               |
| `frequency3` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frequency3` (C#, Go)                                 | `number` \| `null`  |          | Frequency 3 [range 0..22000].                                               |
| `frequency4` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frequency4` (C#, Go)                                 | `number` \| `null`  |          | Frequency 4 [range 0..22000].                                               |
| `frequency5` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frequency5` (C#, Go)                                 | `number` \| `null`  |          | Frequency 5 [range 0..22000].                                               |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)                                           | `number` \| `null`  |          | Level [range 0..100].                                                       |
| `waveformOptions` (TypeScript, WebAssembly, Java, Python) · `WaveformOptions` (C#, Go) · `waveform_options` (Rust, C++) | `integer` \| `null` |          | Waveform Options (0: Sine, 1: Triangle, 2: Saw, 3: Square, 4: White Noise). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
