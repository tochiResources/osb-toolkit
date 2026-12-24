# Benchmarks

Every SDK calls the same Rust engine. The SDKs differ in how a call reaches it:

- **Rust** links the engine in-process, so it is the baseline.
- **C#, Java, Go, Python and C++** load the native `osb_native` library and send
  each call across its C ABI as binary wire frames, decoding typed results
  directly into their own models.
- **TypeScript** runs the engine as WebAssembly (`@tochii/osb-sdk-wasm`) and
  exchanges the same binary wire frames.

Each SDK's benchmark example (`examples/<language>/benchmark/`) times the same
calls on the same input:

- **`Engine.version`, per call:** the smallest call, timed over 10,000 calls.
  It is almost all transport: crossing into the engine and decoding the result.
- **`Parsing.parseOsb`, `Diagnostics.diagnoseOsb`, `Optimize.optimizeOsb`:** one
  call each on a scenario's storyboard. The engine's work is the same in every
  SDK; the rest is moving the storyboard text in and decoding a large result out.
- **`IO.exportStoryboard` + write:** exports the storyboard model to `.osb` text
  and writes it to a temporary file. For the Angelic Layer showcase scenario the
  model is built by the example's storyboard pipeline instead of parsing the
  fixture, measuring the real model-to-`.osb` path a generated storyboard takes.
- **Optimization features:** on the Angelic Layer showcase storyboard, each
  `Optimize.optimizeOsb` option is timed on its own (and combined in `all`),
  recording the command count and `.osb` byte size before and after the pass.
  The table and charts show how much each optimization feature shrinks the
  storyboard and how long it takes in each SDK.
- **IO contexts (`IO.writeString` / `IO.readString`):** the scenario's
  storyboard text is written to and read from a temporary file in the native
  file-system context and an in-memory path in the memory context, timed
  separately for each SDK. The tables and charts show read and write latency in
  both contexts.
- **`Media.exportStoryboardVideo`:** the scenario's own storyboard (the
  `OSBTK_BENCH_OSB` file or the generated one), full length, at 320×180 and
  24 fps (H.264, CRF 40), rendered with the GPU compositor when a hardware
  adapter is available and encoded by the pure-Rust codecs (system `ffmpeg` is
  only an explicit opt-in fallback for unsupported combinations). Reported per
  frame and per second of video. Full-length
  video exports are slow, so this benchmark runs locally with `yarn bench` and
  is not part of CI; `OSBTK_BENCH_VIDEO_WIDTH`, `OSBTK_BENCH_VIDEO_HEIGHT`,
  `OSBTK_BENCH_VIDEO_FPS` and `OSBTK_BENCH_VIDEO_SECONDS` (a clipped first N
  seconds, unset for full length) override the video settings for quick local
  checks.

The scenarios:

- **Generated storyboards** of a set size: `small` (1,000 sprites × 10
  commands), `medium` (4,000 × 24) and `large` (20,000 × 50, a million
  commands).
- **Real storyboards** from osu! beatmap sets, stored in the repository under
  [`fixtures/storyboards`](https://github.com/tochiResources/osb-toolkit/tree/dev/fixtures/storyboards)
  so every machine and CI run measures the same files:

  | Beatmap set                                                                                                             | Storyboarder                                | Commands | `.osb` size |
  | ----------------------------------------------------------------------------------------------------------------------- | ------------------------------------------- | -------- | ----------- |
  | [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567)                                       | [tochiii](https://osu.ppy.sh/users/3664366) | 188,875  | 7.7 MB      |
  | [compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1](https://osu.ppy.sh/beatmapsets/1777727) | [tochiii](https://osu.ppy.sh/users/3664366) | 112,036  | 4.2 MB      |
  | [Endorfin. & Feryquitous - Sincuvate](https://osu.ppy.sh/beatmapsets/1382661)                                           | [LeeGod](https://osu.ppy.sh/users/15148343) | 217,725  | 7.6 MB      |
  | [Camellia vs Akira Complex - Reality Distortion](https://osu.ppy.sh/beatmapsets/582089)                                 | [rrtyui](https://osu.ppy.sh/users/352328)   | 491,311  | 20.7 MB     |

  Commands are the indented lines of the `[Events]` section, loops and
  triggers included. Each storyboard is its storyboarder's work, credited
  above and in `fixtures/storyboards/index.json`; they are used here only to
  measure the toolkit.

By default each figure is the median of the timed runs after a warm-up: 7 runs
on the generated storyboards and 3 on the real ones. The snapshot line at the
top of the results records the exact options used for the current tables.

**Contents**

- [Results](#results)
  - [Per-call transport](#per-call-transport)
  - [Generated `small`: 1,000 sprites × 10 commands](#generated-small-1-000-sprites-×-10-commands)
  - [Generated `medium`: 4,000 sprites × 24 commands](#generated-medium-4-000-sprites-×-24-commands)
  - [Generated `large`: 20,000 sprites × 50 commands](#generated-large-20-000-sprites-×-50-commands)
  - [SHIKI - Angelic layer (Kurubukko Remix)](#shiki-angelic-layer-kurubukko-remix)
  - [compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1](#compllege-diverse-system-wavforme-taishi-app-team-songs-compilation-1)
  - [Endorfin. & Feryquitous - Sincuvate](#endorfin-feryquitous-sincuvate)
  - [Camellia vs Akira Complex - Reality Distortion](#camellia-vs-akira-complex-reality-distortion)
  - [Optimization features](#optimization-features)
  - [Overall comparison](#overall-comparison)
- [Running them](#running-them)

## Results

<!-- bench:start -->

Measured on win32 10.0.19045, AMD Ryzen 7 1800X Eight-Core Processor. The ratio beside each figure is against the Rust SDK.

Snapshot options: 1 timed run, 0 warm-ups, 1,000 version calls, video clipped to 0.5s.

### Per-call transport

`Engine.version`, the smallest call, averaged over each timed run.

| SDK | `Engine.version` per call |
| --- | --- |
| Rust (in-process) | 2.71 µs |
| C++ | 0.45 µs |
| C# | 136.75 µs |
| Java | 2409.00 µs |
| Go | 52.23 µs |
| Python | 3.16 µs |
| TypeScript (WASM) | 38.09 µs |

<BenchmarkChart transport />

### Generated `small`: 1,000 sprites × 10 commands

10,000 commands, 0.3 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 14.9 ms | 16.6 ms | 27.3 ms | 119 ms | 92.0 ms | 2.21 s |
| C++ | 108 ms (7.23x) | 115 ms (6.95x) | 146 ms (5.34x) | 366 ms (3.07x) | 198 ms (2.15x) | 4.74 s (2.15x) |
| C# | 103 ms (6.91x) | 117 ms (7.03x) | 138 ms (5.06x) | 1.20 s (10.08x) | 93.9 ms (1.02x) | 2.25 s (1.02x) |
| Java | 113 ms (7.57x) | 127 ms (7.66x) | 152 ms (5.58x) | 1.14 s (9.55x) | 192 ms (2.08x) | 4.60 s (2.08x) |
| Go | 86.1 ms (5.78x) | 105 ms (6.35x) | 129 ms (4.71x) | 835 ms (7.01x) | 202 ms (2.20x) | 4.85 s (2.20x) |
| Python | 84.4 ms (5.66x) | 102 ms (6.16x) | 115 ms (4.20x) | 3.85 s (32.30x) | 189 ms (2.05x) | 4.53 s (2.05x) |
| TypeScript (WASM) | 66.0 ms (4.43x) | 41.3 ms (2.49x) | 56.9 ms (2.08x) | 340 ms (2.85x) | 22.4 ms (0.24x) | 538 ms (0.24x) |

<BenchmarkChart scenario="small" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 1.3 ms | 7.5 ms | 0.6 ms | 0.3 ms |
| C++ | 4.3 ms (3.31x) | 7.6 ms (1.01x) | 3.3 ms (5.50x) | 0.3 ms (1.00x) |
| C# | 3.6 ms (2.77x) | 7.7 ms (1.03x) | 2.7 ms (4.50x) | 1.9 ms (6.33x) |
| Java | 7.1 ms (5.46x) | 9.1 ms (1.21x) | 6.3 ms (10.50x) | 4.9 ms (16.33x) |
| Go | 9.1 ms (7.00x) | 8.2 ms (1.09x) | 8.4 ms (14.00x) | 8.1 ms (27.00x) |
| Python | 1.2 ms (0.92x) | 7.7 ms (1.03x) | 0.5 ms (0.83x) | 0.3 ms (1.00x) |
| TypeScript (WASM) | 2.1 ms (1.62x) | 8.8 ms (1.17x) | 1.9 ms (3.17x) | 0.8 ms (2.67x) |

<BenchmarkChart scenario="small" io />

### Generated `medium`: 4,000 sprites × 24 commands

96,000 commands, 2.4 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 96.9 ms | 112 ms | 239 ms | 982 ms | 100 ms | 2.41 s |
| C++ | 844 ms (8.71x) | 979 ms (8.76x) | 1.26 s (5.30x) | 3.03 s (3.08x) | 249 ms (2.49x) | 5.99 s (2.49x) |
| C# | 796 ms (8.22x) | 929 ms (8.31x) | 1.14 s (4.78x) | 9.10 s (9.26x) | 166 ms (1.65x) | 3.97 s (1.65x) |
| Java | 795 ms (8.20x) | 927 ms (8.29x) | 1.26 s (5.28x) | 8.07 s (8.22x) | 253 ms (2.52x) | 6.06 s (2.52x) |
| Go | 756 ms (7.80x) | 909 ms (8.13x) | 1.09 s (4.56x) | 7.15 s (7.28x) | 251 ms (2.50x) | 6.01 s (2.50x) |
| Python | 744 ms (7.68x) | 882 ms (7.89x) | 1.01 s (4.22x) | 37.76 s (38.45x) | 248 ms (2.48x) | 5.96 s (2.48x) |
| TypeScript (WASM) | 309 ms (3.19x) | 239 ms (2.14x) | 364 ms (1.52x) | 2.62 s (2.67x) | 36.7 ms (0.37x) | 880 ms (0.37x) |

<BenchmarkChart scenario="medium" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 10.5 ms | 7.5 ms | 7.4 ms | 3.7 ms |
| C++ | 37.8 ms (3.60x) | 7.7 ms (1.03x) | 36.8 ms (4.97x) | 6.4 ms (1.73x) |
| C# | 24.7 ms (2.35x) | 18.9 ms (2.52x) | 23.3 ms (3.15x) | 16.3 ms (4.41x) |
| Java | 50.9 ms (4.85x) | 43.6 ms (5.81x) | 60.8 ms (8.22x) | 40.7 ms (11.00x) |
| Go | 73.6 ms (7.01x) | 65.4 ms (8.72x) | 62.2 ms (8.41x) | 56.7 ms (15.32x) |
| Python | 12.3 ms (1.17x) | 12.1 ms (1.61x) | 9.9 ms (1.34x) | 5.1 ms (1.38x) |
| TypeScript (WASM) | 8.5 ms (0.81x) | 10.6 ms (1.41x) | 7.8 ms (1.05x) | 4.3 ms (1.16x) |

<BenchmarkChart scenario="medium" io />

### Generated `large`: 20,000 sprites × 50 commands

1,000,000 commands, 25.3 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 965 ms | 1.06 s | 2.22 s | 13.90 s | 193 ms | 4.64 s |
| C++ | 8.54 s (8.84x) | 9.90 s (9.36x) | 12.86 s (5.78x) | 31.27 s (2.25x) | 939 ms (4.86x) | 22.55 s (4.86x) |
| C# | 8.03 s (8.32x) | 9.29 s (8.78x) | 10.58 s (4.76x) | 1.53 min (6.63x) | 764 ms (3.95x) | 18.33 s (3.95x) |
| Java | 7.71 s (7.99x) | 9.04 s (8.55x) | 11.35 s (5.10x) | 1.31 min (5.64x) | 847 ms (4.38x) | 20.32 s (4.38x) |
| Go | 7.57 s (7.85x) | 8.85 s (8.37x) | 10.57 s (4.76x) | 1.18 min (5.10x) | 838 ms (4.33x) | 20.10 s (4.33x) |
| Python | 7.53 s (7.80x) | 8.84 s (8.35x) | 10.06 s (4.52x) | 6.39 min (27.60x) | 827 ms (4.28x) | 19.86 s (4.28x) |
| TypeScript (WASM) | 8.27 s (8.57x) | 2.29 s (2.16x) | 3.53 s (1.59x) | 25.91 s (1.86x) | 181 ms (0.94x) | 4.35 s (0.94x) |

<BenchmarkChart scenario="large" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 124 ms | 47.5 ms | 86.1 ms | 43.0 ms |
| C++ | 405 ms (3.26x) | 80.6 ms (1.70x) | 390 ms (4.52x) | 88.4 ms (2.06x) |
| C# | 357 ms (2.87x) | 178 ms (3.75x) | 218 ms (2.53x) | 162 ms (3.76x) |
| Java | 818 ms (6.58x) | 364 ms (7.66x) | 496 ms (5.76x) | 337 ms (7.84x) |
| Go | 721 ms (5.80x) | 636 ms (13.40x) | 666 ms (7.73x) | 626 ms (14.56x) |
| Python | 117 ms (0.94x) | 56.6 ms (1.19x) | 83.1 ms (0.97x) | 44.0 ms (1.02x) |
| TypeScript (WASM) | 107 ms (0.86x) | 60.1 ms (1.27x) | 94.1 ms (1.09x) | 40.7 ms (0.95x) |

<BenchmarkChart scenario="large" io />

### [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567)

188,875 commands, 7.7 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 207 ms | 321 ms | 539 ms | 1.96 s | 46.4 ms | 1.11 s |
| C++ | 1.95 s (9.44x) | 2.41 s (7.52x) | 3.12 s (5.80x) | 6.42 s (3.27x) | 182 ms (3.93x) | 4.37 s (3.93x) |
| C# | 1.57 s (7.59x) | 2.77 s (8.62x) | 2.21 s (4.10x) | 10.07 s (5.13x) | 479 ms (10.32x) | 11.49 s (10.32x) |
| Java | 1.60 s (7.76x) | 2.46 s (7.66x) | 2.36 s (4.38x) | 15.53 s (7.92x) | 181 ms (3.91x) | 4.35 s (3.91x) |
| Go | 1.53 s (7.40x) | 2.38 s (7.42x) | 2.29 s (4.24x) | 16.88 s (8.60x) | 183 ms (3.93x) | 4.38 s (3.93x) |
| Python | 1.54 s (7.46x) | 2.34 s (7.30x) | 2.16 s (4.01x) | 27.21 s (13.87x) | 185 ms (4.00x) | 4.45 s (3.99x) |
| TypeScript (WASM) | 739 ms (3.57x) | 672 ms (2.09x) | 856 ms (1.59x) | 5.14 s (2.62x) | 1.17 s (25.21x) | 28.07 s (25.20x) |

<BenchmarkChart scenario="beatmapset-2301567" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 24.0 ms | 136 ms | 19.7 ms | 10.1 ms |
| C++ | 97.5 ms (4.06x) | 138 ms (1.01x) | 94.4 ms (4.79x) | 17.5 ms (1.73x) |
| C# | 71.7 ms (2.99x) | 152 ms (1.12x) | 130 ms (6.60x) | 84.8 ms (8.40x) |
| Java | 202 ms (8.41x) | 124 ms (0.91x) | 189 ms (9.59x) | 136 ms (13.44x) |
| Go | 215 ms (8.95x) | 199 ms (1.46x) | 209 ms (10.62x) | 192 ms (19.05x) |
| Python | 45.0 ms (1.88x) | 153 ms (1.13x) | 29.3 ms (1.49x) | 14.0 ms (1.39x) |
| TypeScript (WASM) | 32.0 ms (1.33x) | 138 ms (1.01x) | 33.4 ms (1.70x) | 14.3 ms (1.42x) |

<BenchmarkChart scenario="beatmapset-2301567" io />

### [compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1](https://osu.ppy.sh/beatmapsets/1777727)

112,036 commands, 4.2 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 138 ms | 250 ms | 347 ms | 1.23 s | 489 ms | 11.73 s |
| C++ | 1.11 s (8.04x) | 1.66 s (6.63x) | 1.84 s (5.29x) | 4.28 s (3.48x) | 2.22 s (4.54x) | 53.22 s (4.54x) |
| C# | 963 ms (7.00x) | 2.08 s (8.31x) | 1.60 s (4.62x) | 11.27 s (9.16x) | 3.32 s (6.79x) | 1.33 min (6.79x) |
| Java | 1.02 s (7.41x) | 1.86 s (7.44x) | 1.59 s (4.58x) | 9.84 s (8.00x) | 2.19 s (4.49x) | 52.63 s (4.49x) |
| Go | 953 ms (6.92x) | 1.73 s (6.93x) | 1.47 s (4.23x) | 8.85 s (7.19x) | 2.24 s (4.58x) | 53.72 s (4.58x) |
| Python | 945 ms (6.86x) | 1.70 s (6.77x) | 1.41 s (4.06x) | 45.37 s (36.87x) | 2.19 s (4.48x) | 52.54 s (4.48x) |
| TypeScript (WASM) | 443 ms (3.22x) | 493 ms (1.97x) | 545 ms (1.57x) | 3.27 s (2.66x) | 4.31 s (8.83x) | 1.73 min (8.83x) |

<BenchmarkChart scenario="beatmapset-1777727" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 40.1 ms | 274 ms | 15.9 ms | 6.4 ms |
| C++ | 116 ms (2.88x) | 276 ms (1.01x) | 135 ms (8.48x) | 31.9 ms (4.98x) |
| C# | 219 ms (5.46x) | 118 ms (0.43x) | 32.7 ms (2.06x) | 25.8 ms (4.03x) |
| Java | 99.8 ms (2.49x) | 72.4 ms (0.26x) | 99.1 ms (6.23x) | 67.5 ms (10.55x) |
| Go | 135 ms (3.37x) | 269 ms (0.98x) | 113 ms (7.11x) | 111 ms (17.36x) |
| Python | 23.1 ms (0.58x) | 310 ms (1.13x) | 15.3 ms (0.96x) | 7.5 ms (1.17x) |
| TypeScript (WASM) | 14.6 ms (0.36x) | 283 ms (1.03x) | 20.7 ms (1.30x) | 7.3 ms (1.14x) |

<BenchmarkChart scenario="beatmapset-1777727" io />

### [Endorfin. & Feryquitous - Sincuvate](https://osu.ppy.sh/beatmapsets/1382661)

217,725 commands, 7.6 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 243 ms | 398 ms | 757 ms | 2.31 s | 434 ms | 10.42 s |
| C++ | 2.05 s (8.40x) | 2.69 s (6.76x) | 3.23 s (4.27x) | 7.46 s (3.23x) | 1.31 s (3.02x) | 31.43 s (3.02x) |
| C# | 1.78 s (7.32x) | 3.02 s (7.58x) | 2.50 s (3.30x) | 20.75 s (8.99x) | 992 ms (2.28x) | 23.80 s (2.28x) |
| Java | 1.81 s (7.45x) | 2.84 s (7.13x) | 2.84 s (3.75x) | 17.80 s (7.71x) | 1.29 s (2.96x) | 30.87 s (2.96x) |
| Go | 1.79 s (7.34x) | 2.71 s (6.79x) | 2.68 s (3.54x) | 16.16 s (7.00x) | 1.25 s (2.89x) | 30.10 s (2.89x) |
| Python | 1.74 s (7.16x) | 2.62 s (6.59x) | 2.42 s (3.20x) | 1.47 min (38.23x) | 1.29 s (2.98x) | 31.07 s (2.98x) |
| TypeScript (WASM) | 801 ms (3.29x) | 733 ms (1.84x) | 939 ms (1.24x) | 5.88 s (2.55x) | 273 ms (0.63x) | 6.55 s (0.63x) |

<BenchmarkChart scenario="beatmapset-1382661" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 57.6 ms | 158 ms | 27.4 ms | 12.3 ms |
| C++ | 296 ms (5.13x) | 148 ms (0.94x) | 122 ms (4.44x) | 22.0 ms (1.79x) |
| C# | 85.9 ms (1.49x) | 150 ms (0.95x) | 77.6 ms (2.83x) | 55.0 ms (4.47x) |
| Java | 148 ms (2.57x) | 120 ms (0.76x) | 153 ms (5.58x) | 116 ms (9.40x) |
| Go | 254 ms (4.41x) | 211 ms (1.34x) | 192 ms (7.01x) | 182 ms (14.80x) |
| Python | 57.7 ms (1.00x) | 165 ms (1.04x) | 30.5 ms (1.11x) | 15.8 ms (1.28x) |
| TypeScript (WASM) | 27.3 ms (0.47x) | 162 ms (1.03x) | 25.9 ms (0.95x) | 13.4 ms (1.09x) |

<BenchmarkChart scenario="beatmapset-1382661" io />

### [Camellia vs Akira Complex - Reality Distortion](https://osu.ppy.sh/beatmapsets/582089)

491,311 commands, 20.7 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 2.90 s | 3.35 s | 3.95 s | 7.38 s | 127 ms | 3.05 s |
| C++ | 13.55 s (4.67x) | 15.92 s (4.75x) | 17.32 s (4.38x) | 22.15 s (3.00x) | 673 ms (5.30x) | 16.14 s (5.30x) |
| C# | 13.07 s (4.50x) | 16.82 s (5.02x) | 15.81 s (4.00x) | 1.00 min (8.15x) | 1.28 s (10.04x) | 30.60 s (10.04x) |
| Java | 13.30 s (4.58x) | 15.91 s (4.75x) | 15.73 s (3.98x) | 53.42 s (7.24x) | 656 ms (5.17x) | 15.76 s (5.17x) |
| Go | 13.19 s (4.54x) | 16.40 s (4.90x) | 15.81 s (4.00x) | 45.67 s (6.19x) | 664 ms (5.23x) | 15.93 s (5.23x) |
| Python | 13.20 s (4.55x) | 16.69 s (4.98x) | 15.45 s (3.91x) | 3.44 min (27.94x) | 654 ms (5.15x) | 15.69 s (5.15x) |
| TypeScript (WASM) | 9.16 s (3.16x) | 5.37 s (1.60x) | 5.66 s (1.43x) | 17.00 s (2.30x) | 1.39 s (10.99x) | 33.47 s (10.99x) |

<BenchmarkChart scenario="beatmapset-582089" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 106 ms | 85.3 ms | 67.7 ms | 33.9 ms |
| C++ | 340 ms (3.19x) | 72.0 ms (0.84x) | 314 ms (4.64x) | 58.3 ms (1.72x) |
| C# | 335 ms (3.15x) | 153 ms (1.79x) | 787 ms (11.62x) | 138 ms (4.08x) |
| Java | 666 ms (6.27x) | 424 ms (4.97x) | 585 ms (8.64x) | 372 ms (10.96x) |
| Go | 592 ms (5.57x) | 523 ms (6.13x) | 478 ms (7.06x) | 504 ms (14.86x) |
| Python | 101 ms (0.95x) | 134 ms (1.57x) | 92.3 ms (1.36x) | 43.8 ms (1.29x) |
| TypeScript (WASM) | 87.5 ms (0.82x) | 108 ms (1.27x) | 72.4 ms (1.07x) | 57.8 ms (1.71x) |

<BenchmarkChart scenario="beatmapset-582089" io />

### Optimization features

Measured on [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567) with `Optimize.optimizeOsb`; each row enables one option (or the combined `all` set). Command counts come from the optimizer stats, sizes are the UTF-8 `.osb` bytes before and after.

| Pass | Commands | Size | Rust (in-process) | C++ | C# | Java | Go | Python | TypeScript (WASM) |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| `removeRedundant`: Remove zero-duration no-op commands | 187,977 -> 183,242 (-2.5%) | 7.75 MB -> 7.55 MB (-2.5%) | 535 ms | 2.85 s (5.33x) | 2.33 s (4.35x) | 2.23 s (4.16x) | 2.30 s (4.30x) | 2.09 s (3.91x) | 804 ms (1.50x) |
| `deduplicate`: Remove duplicate commands | 187,977 -> 187,683 (-0.2%) | 7.75 MB -> 7.72 MB (-0.4%) | 542 ms | 2.92 s (5.39x) | 2.29 s (4.23x) | 2.27 s (4.18x) | 2.30 s (4.24x) | 2.15 s (3.96x) | 826 ms (1.52x) |
| `mergeAdjacent`: Merge continuous commands | 187,977 -> 39,649 (-78.9%) | 7.75 MB -> 1.55 MB (-80.0%) | 289 ms | 2.11 s (7.31x) | 1.79 s (6.18x) | 1.77 s (6.11x) | 1.77 s (6.11x) | 1.74 s (6.00x) | 498 ms (1.72x) |
| `deduplicateSprites`: Remove duplicate sprites | 187,977 -> 187,977 (0.0%) | 7.75 MB -> 7.73 MB (-0.3%) | 1.10 s | 6.46 s (5.90x) | 6.04 s (5.51x) | 5.80 s (5.29x) | 5.88 s (5.37x) | 5.66 s (5.17x) | 1.70 s (1.55x) |
| `removeInvisibleSprites`: Remove never-drawn sprites | 187,977 -> 187,977 (0.0%) | 7.75 MB -> 7.73 MB (-0.3%) | 537 ms | 2.95 s (5.49x) | 2.33 s (4.34x) | 2.31 s (4.30x) | 2.34 s (4.37x) | 2.19 s (4.08x) | 829 ms (1.54x) |
| `flattenLoops`: Expand loop groups | 199,152 -> 199,152 (0.0%) | 7.75 MB -> 8.01 MB (+3.4%) | 536 ms | 2.88 s (5.38x) | 2.24 s (4.18x) | 2.26 s (4.21x) | 2.29 s (4.28x) | 2.14 s (3.99x) | 820 ms (1.53x) |
| `flattenTriggers`: Expand trigger groups | 187,977 -> 187,977 (0.0%) | 7.75 MB -> 7.73 MB (-0.3%) | 523 ms | 2.86 s (5.46x) | 2.20 s (4.20x) | 2.26 s (4.33x) | 2.38 s (4.54x) | 2.12 s (4.06x) | 821 ms (1.57x) |
| `splitThreshold`: Split commands longer than 1000 ms | 187,977 -> 803,743 (+327.6%) | 7.75 MB -> 50.62 MB (+553.4%) | 1.97 s | 7.56 s (3.83x) | 4.58 s (2.32x) | 5.07 s (2.57x) | 5.17 s (2.62x) | 4.34 s (2.20x) | 2.51 s (1.27x) |
| `sortSprites`: Sort sprites by earliest command | 187,977 -> 187,977 (0.0%) | 7.75 MB -> 7.73 MB (-0.3%) | 555 ms | 2.96 s (5.33x) | 2.27 s (4.10x) | 2.32 s (4.18x) | 2.38 s (4.28x) | 2.19 s (3.94x) | 835 ms (1.50x) |
| `all`: Combine the shrinking passes (except split/flatten) | 187,977 -> 35,012 (-81.4%) | 7.75 MB -> 1.35 MB (-82.6%) | 838 ms | 5.60 s (6.69x) | 5.37 s (6.41x) | 5.21 s (6.22x) | 5.37 s (6.41x) | 5.24 s (6.26x) | 1.37 s (1.64x) |

<OptimizationChart />

<OptimizationChart mode="time" />

### Overall comparison

Median of each SDK's per-dataset time for every operation over the 7 completed scenarios, with each median shown as a speedup relative to the slowest SDK in its column (1.00x = slowest; higher is faster). The **overall** figure is the median of an SDK's column speedups (higher wins), and the top three are marked with gold, silver and bronze crowns.

| # | SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second | Overall |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Overall winner" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-gold" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#fff3a3"/><stop offset="0.55" stop-color="#f7c948"/><stop offset="1" stop-color="#d99a16"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-gold)" stroke="#a16207" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#fff7cc" stroke="#a16207" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#fff7cc" stroke="#a16207" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#fff7cc" stroke="#a16207" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#b7791f"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#fde68a" opacity="0.7"/></svg> **Rust (in-process)** | 207 ms (9.44x) | 321 ms (8.62x) | 539 ms (5.80x) | 1.96 s (23.13x) | 127 ms (6.02x) | 3.05 s (6.02x) | **7.32x** |
| 2 | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Second place" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-silver" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#ffffff"/><stop offset="0.55" stop-color="#cbd5e1"/><stop offset="1" stop-color="#94a3b8"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-silver)" stroke="#475569" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#f8fafc" stroke="#475569" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#f8fafc" stroke="#475569" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#f8fafc" stroke="#475569" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#64748b"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#f1f5f9" opacity="0.7"/></svg> **TypeScript (WASM)** | 739 ms (2.64x) | 672 ms (4.12x) | 856 ms (3.65x) | 5.14 s (8.83x) | 273 ms (2.80x) | 6.55 s (2.80x) | 3.22x |
| 3 | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Third place" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-bronze" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#fcd9b6"/><stop offset="0.55" stop-color="#cd7f32"/><stop offset="1" stop-color="#92400e"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-bronze)" stroke="#78350f" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#fff7ed" stroke="#78350f" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#fff7ed" stroke="#78350f" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#fff7ed" stroke="#78350f" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#92400e"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#fed7aa" opacity="0.7"/></svg> **Go** | 1.53 s (1.28x) | 2.38 s (1.16x) | 2.29 s (1.37x) | 16.16 s (2.81x) | 664 ms (1.15x) | 15.93 s (1.15x) | 1.22x |
| 4 | Java | 1.60 s (1.22x) | 2.46 s (1.13x) | 2.36 s (1.32x) | 15.53 s (2.92x) | 656 ms (1.16x) | 15.76 s (1.16x) | 1.19x |
| 5 | Python | 1.54 s (1.27x) | 2.34 s (1.18x) | 2.16 s (1.45x) | 45.37 s (1.00x) | 654 ms (1.17x) | 15.69 s (1.17x) | 1.17x |
| 6 | C++ | 1.95 s (1.00x) | 2.41 s (1.15x) | 3.12 s (1.00x) | 6.42 s (7.06x) | 673 ms (1.14x) | 16.14 s (1.14x) | 1.14x |
| 7 | C# | 1.57 s (1.24x) | 2.77 s (1.00x) | 2.21 s (1.41x) | 11.27 s (4.03x) | 764 ms (1.00x) | 18.33 s (1.00x) | 1.12x |

<OverallChart />

<!-- bench:end -->

## Running them

From the repository root, with each language's toolchain installed:

```sh
yarn bench                                   # every SDK, every scenario
yarn bench --only rust,csharp                # some SDKs
yarn bench --scenarios medium                # some generated scenarios
yarn bench --sprites 50000 --commands 40     # plus a custom generated scenario
yarn bench --osb path/to/storyboard.osb      # plus any .osb file (repeatable)
yarn bench --beatmaps 2301567,582089         # only some of the beatmap sets above
yarn bench --beatmaps none                   # only the generated scenarios
yarn bench --runs 5 --warmups 2 --version-calls 50000
yarn bench --write                           # also updates the results above
```

Every benchmark also runs on its own with the same settings, as environment
variables: `OSBTK_BENCH_OSB` (a `.osb` file), `OSBTK_BENCH_SPRITES`,
`OSBTK_BENCH_COMMANDS`, `OSBTK_BENCH_RUNS`, `OSBTK_BENCH_WARMUPS`,
`OSBTK_BENCH_VERSION_CALLS`, `OSBTK_BENCH_VIDEO_WIDTH`,
`OSBTK_BENCH_VIDEO_HEIGHT`, `OSBTK_BENCH_VIDEO_FPS`,
`OSBTK_BENCH_VIDEO_SECONDS`, `OSBTK_BENCH_PIPELINE` (build the export model with
the Angelic Layer pipeline) and `OSBTK_BENCH_OPTIMIZE` (also time every
optimization pass).

`yarn bench` is the exception: it explicitly builds the release native library
first so timings reflect optimized code. An SDK whose toolchain is missing is
skipped. The TypeScript benchmark needs a release WASM package for meaningful
numbers (`yarn workspace @tochii/osb-sdk-wasm build:wasm:release`); ordinary
development builds of the WASM package default to debug.
