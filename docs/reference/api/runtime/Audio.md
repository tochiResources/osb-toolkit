# Audio

The abstract runtime osbClient `Audio` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `audioDuration`

Return the duration of the runtime's loaded audio in milliseconds.

```ts
audioDuration(): number
```

### `fft`

Sample FFT magnitudes from a WAV file at a time with the requested bin count.

```ts
fft(path: string): FftResult
fft(path: string, cutoff: number | null): FftResult
fft(path: string, cutoff: number | null, easing: OsbEasing | null): FftResult
fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null): FftResult
fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null): FftResult
fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): FftResult
fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null): FftResult
fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null): FftResult
fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null, stretch: number | null): FftResult
fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null, stretch: number | null, time: number | null): FftResult
fft(options: FftOptions): FftResult
```

**Options — `FftOptions`**

An FFT request against a `.wav` file.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | Path to the audio file. |
| `cutoff` | `number | null` | no | A normalization cut-off fraction in `0..=1`. |
| `easing` | `OsbEasing | null` | no | The easing applied across the bins. |
| `floatingPointValues` | `number | null` | no | Number of raw FFT floating-point values (default 1024). |
| `frequencyCutoff` | `number | null` | no | A frequency cut-off in hertz. |
| `lengthMultiplier` | `number | null` | no | Output length multiplier (source default 10 for advanced sampling). |
| `magnitudes` | `number | null` | no | Number of frequency bins. |
| `splitChannels` | `boolean | null` | no | Whether to duplicate each bin into separate channel values. |
| `stretch` | `number | null` | no | Spectrum stretch factor (1.0 by default). |
| `time` | `number | null` | no | Sample time in milliseconds. |

### `getFft`

Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.

```ts
getFft(time: number, magnitudes: number): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null, stretch: number | null): FftResult
getFft(options: GetFftOptions): FftResult
```

**Options — `GetFftOptions`**

An FFT request against the runtime's loaded audio.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | Sample time in milliseconds. |
| `magnitudes` | `number` | yes | Number of frequency bins. |
| `cutoff` | `number | null` | no | A normalization cut-off fraction in `0..=1`. |
| `easing` | `OsbEasing | null` | no | The easing applied across the bins. |
| `floatingPointValues` | `number | null` | no | Number of raw FFT floating-point values (default 1024). |
| `frequencyCutoff` | `number | null` | no | A frequency cut-off in hertz (enables advanced spectrum sampling). |
| `lengthMultiplier` | `number | null` | no | Output length multiplier (source default 10 for advanced sampling). |
| `path` | `string | null` | no | Optional audio path (relative to the mapset root) to sample instead of
the loaded audio. |
| `splitChannels` | `boolean | null` | no | Whether to duplicate each bin into separate channel values. |
| `stretch` | `number | null` | no | Spectrum stretch factor (1.0 by default). |

### `getFftFrequency`

Return the dominant or custom FFT frequency in hertz.

```ts
getFftFrequency(): number
getFftFrequency(customFrequency: number | null): number
getFftFrequency(customFrequency: number | null, path: string | null): number
getFftFrequency(options: FftFrequencyOptions): number
```

**Options — `FftFrequencyOptions`**

Query the FFT frequency for an audio path or custom override.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `customFrequency` | `number | null` | no | A positive custom frequency override in hertz. |
| `path` | `string | null` | no | Optional audio path (relative to the mapset root) to inspect. |
