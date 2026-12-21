---
title: Audio
outline: [2]
---

# Audio

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                              | Summary                                                                                          |
| ----------------------------------- | ------------------------------------------------------------------------------------------------ |
| [audioDuration](#audioDuration)     | Return the duration of the runtime's loaded audio in milliseconds.                               |
| [fft](#fft)                         | Sample FFT magnitudes from a WAV file at a time with the requested bin count.                    |
| [getFft](#getFft)                   | Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options. |
| [getFftFrequency](#getFftFrequency) | Return the dominant or custom FFT frequency in hertz.                                            |

## audioDuration {#audioDuration}

Return the duration of the runtime's loaded audio in milliseconds.

::: code-group

```ts [TypeScript]
const result = await audio.audioDuration();
```

```ts [WebAssembly]
const result = audio.audioDuration();
```

```csharp [C#]
var result = audio.AudioDuration();
```

```java [Java]
var result = audio.audioDuration();
```

```python [Python]
result = audio.audio_duration()
```

```go [Go]
result, _, err := audio.AudioDuration(ctx)
```

```rust [Rust]
let result = audio.audio_duration()?;
```

```cpp [C++]
auto result = audio.audio_duration();
```

:::

**Returns** [AudioDurationResult](/reference/sdk/models/a#AudioDurationResult): The loaded audio duration

## fft {#fft}

Sample FFT magnitudes from a WAV file at a time with the requested bin count.

::: code-group

```ts [TypeScript]
const result = await Audio.fft(path);
const result = await Audio.fft(path, options);
```

```ts [WebAssembly]
const result = Audio.fft(options);
```

```csharp [C#]
var result = Audio.Fft(path);
var result = Audio.Fft(path, options);
```

```java [Java]
var result = Audio.fft(path);
var result = Audio.fft(path, options);
```

```python [Python]
result = Audio.fft(path)
result = Audio.fft(path, options)
```

```go [Go]
result, _, err := client.Audio.Fft(ctx, options.FftOptions{Path: path})
```

```rust [Rust]
let result = Audio::fft(FftOptions::new(path))?;
```

```cpp [C++]
auto result = Audio::fft(path);
auto result = Audio::fft(path, options);
```

:::

**Parameters** (the fields of `FftOptions`)

| Name                                                                                                                                 | Type                                                     | Required | Description                                                         |
| ------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ------------------------------------------------------------------- |
| `cutoff` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cutoff` (C#, Go)                                                      | `number` \| `null`                                       |          | A normalization cut-off fraction in `0..=1`.                        |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                                                      | [OsbEasing](/reference/sdk/models/o#OsbEasing) \| `null` |          | The easing applied across the bins.                                 |
| `floatingPointValues` (TypeScript, WebAssembly, Java, Python) · `FloatingPointValues` (C#, Go) · `floating_point_values` (Rust, C++) | `integer` \| `null`                                      |          | Number of raw FFT floating-point values (default 1024).             |
| `frequencyCutoff` (TypeScript, WebAssembly, Java, Python) · `FrequencyCutoff` (C#, Go) · `frequency_cutoff` (Rust, C++)              | `number` \| `null`                                       |          | A frequency cut-off in hertz.                                       |
| `lengthMultiplier` (TypeScript, WebAssembly, Java, Python) · `LengthMultiplier` (C#, Go) · `length_multiplier` (Rust, C++)           | `integer` \| `null`                                      |          | Output length multiplier (source default 10 for advanced sampling). |
| `magnitudes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Magnitudes` (C#, Go)                                              | `integer` \| `null`                                      |          | Number of frequency bins.                                           |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                                          | `string`                                                 | yes      | Path to the audio file.                                             |
| `splitChannels` (TypeScript, WebAssembly, Java, Python) · `SplitChannels` (C#, Go) · `split_channels` (Rust, C++)                    | `boolean` \| `null`                                      |          | Whether to duplicate each bin into separate channel values.         |
| `stretch` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stretch` (C#, Go)                                                    | `number` \| `null`                                       |          | Spectrum stretch factor (1.0 by default).                           |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                          | `number` \| `null`                                       |          | Sample time in milliseconds.                                        |

**Returns** [FftResult](/reference/sdk/models/f#FftResult): The FFT magnitudes

## getFft {#getFft}

Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

::: code-group

```ts [TypeScript]
const result = await audio.getFft(time, magnitudes);
const result = await audio.getFft(time, magnitudes, cutoff);
const result = await audio.getFft(time, magnitudes, cutoff, easing);
const result = await audio.getFft(time, magnitudes, cutoff, easing, options);
```

```ts [WebAssembly]
const result = audio.getFft(options);
```

```csharp [C#]
var result = audio.GetFft(time, magnitudes);
var result = audio.GetFft(time, magnitudes, cutoff);
var result = audio.GetFft(time, magnitudes, cutoff, easing);
var result = audio.GetFft(time, magnitudes, cutoff, easing, options);
```

```java [Java]
var result = audio.getFft(time, magnitudes);
var result = audio.getFft(time, magnitudes, cutoff);
var result = audio.getFft(time, magnitudes, cutoff, easing);
var result = audio.getFft(time, magnitudes, cutoff, easing, options);
```

```python [Python]
result = audio.get_fft(time, magnitudes)
result = audio.get_fft(time, magnitudes, cutoff)
result = audio.get_fft(time, magnitudes, cutoff, easing)
result = audio.get_fft(time, magnitudes, cutoff, easing, options)
```

```go [Go]
result, _, err := audio.GetFft(ctx, options.GetFftOptions{Magnitudes: magnitudes, Time: time})
```

```rust [Rust]
let result = audio.get_fft(GetFftOptions::new(magnitudes, time))?;
```

```cpp [C++]
auto result = audio.get_fft(time, magnitudes);
auto result = audio.get_fft(time, magnitudes, cutoff);
auto result = audio.get_fft(time, magnitudes, cutoff, easing);
auto result = audio.get_fft(time, magnitudes, cutoff, easing, options);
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

Return the dominant or custom FFT frequency in hertz.

::: code-group

```ts [TypeScript]
const result = await audio.getFftFrequency();
const result = await audio.getFftFrequency(customFrequency);
const result = await audio.getFftFrequency(customFrequency, options);
```

```ts [WebAssembly]
const result = audio.getFftFrequency(options);
```

```csharp [C#]
var result = audio.GetFftFrequency();
var result = audio.GetFftFrequency(customFrequency);
var result = audio.GetFftFrequency(customFrequency, options);
```

```java [Java]
var result = audio.getFftFrequency();
var result = audio.getFftFrequency(customFrequency);
var result = audio.getFftFrequency(customFrequency, options);
```

```python [Python]
result = audio.get_fft_frequency()
result = audio.get_fft_frequency(customFrequency)
result = audio.get_fft_frequency(customFrequency, options)
```

```go [Go]
result, _, err := audio.GetFftFrequency(ctx, options.FftFrequencyOptions{})
```

```rust [Rust]
let result = audio.get_fft_frequency(FftFrequencyOptions::default())?;
```

```cpp [C++]
auto result = audio.get_fft_frequency();
auto result = audio.get_fft_frequency(custom_frequency);
auto result = audio.get_fft_frequency(custom_frequency, options);
```

:::

**Parameters** (the fields of `FftFrequencyOptions`)

| Name                                                                                                                    | Type               | Required | Description                                                   |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------- |
| `customFrequency` (TypeScript, WebAssembly, Java, Python) · `CustomFrequency` (C#, Go) · `custom_frequency` (Rust, C++) | `number` \| `null` |          | A positive custom frequency override in hertz.                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                             | `string` \| `null` |          | Optional audio path (relative to the mapset root) to inspect. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The FFT frequency in hertz
