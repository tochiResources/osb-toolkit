# Benchmarks

Every SDK calls the same Rust engine. The SDKs differ in how a call reaches it:

- **Rust** links the engine in-process, so it is the baseline.
- **C#, Java, Go, Python and C++** load the native `osb_native` library and send
  each call across its C ABI as JSON, then decode the result into their own
  models.
- **TypeScript** runs the engine as WebAssembly (`@tochii/osb-sdk-wasm`), also
  exchanging JSON.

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
  adapter is available and encoded by the pure-Rust codecs (the system `ffmpeg`
  is only an explicit fallback for unsupported combinations; browsers use
  WebCodecs/Mediabunny). Reported per frame and per second of video. Full-length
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

Each figure is the median of the timed runs after a warm-up: 7 runs on the
generated storyboards, 3 on the real ones.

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

### Per-call transport

`Engine.version`, the smallest call, averaged over each timed run.

| SDK | `Engine.version` per call |
| --- | --- |
| Rust (in-process) | 2.18 µs |
| C++ | 0.44 µs |
| C# | 48.02 µs |
| Java | 48.69 µs |
| Go | 43.95 µs |
| Python | 3.14 µs |
| TypeScript (WASM) | 9.75 µs |

<BenchmarkChart transport />

### Generated `small`: 1,000 sprites × 10 commands

10,000 commands, 0.3 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 13.9 ms | 15.6 ms | 33.0 ms | 119 ms | 11.7 ms | 280 ms |
| C++ | 106 ms (7.60x) | 121 ms (7.73x) | 164 ms (4.96x) | 315 ms (2.64x) | 94.7 ms (8.11x) | 2.27 s (8.11x) |
| C# | 99.3 ms (7.14x) | 132 ms (8.43x) | 159 ms (4.81x) | 696 ms (5.84x) | 89.7 ms (7.69x) | 2.15 s (7.68x) |
| Java | 108 ms (7.78x) | 124 ms (7.94x) | 189 ms (5.73x) | 541 ms (4.54x) | 94.1 ms (8.06x) | 2.26 s (8.06x) |
| Go | 107 ms (7.70x) | 139 ms (8.93x) | 174 ms (5.27x) | 672 ms (5.64x) | 96.8 ms (8.30x) | 2.32 s (8.29x) |
| Python | 98.3 ms (7.07x) | 119 ms (7.65x) | 157 ms (4.75x) | 4.43 s (37.19x) | 94.0 ms (8.05x) | 2.25 s (8.05x) |
| TypeScript (WASM) | 39.1 ms (2.81x) | 37.9 ms (2.43x) | 57.2 ms (1.73x) | 139 ms (1.17x) | 16.6 ms (1.42x) | 398 ms (1.42x) |

<BenchmarkChart scenario="small" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 9.7 ms | 0.8 ms | 2.2 ms | 0.6 ms |
| C++ | 27.5 ms (2.84x) | 17.8 ms (22.25x) | 26.1 ms (11.86x) | 18.0 ms (30.00x) |
| C# | 34.9 ms (3.60x) | 18.7 ms (23.37x) | 29.0 ms (13.18x) | 18.4 ms (30.67x) |
| Java | 30.7 ms (3.16x) | 20.4 ms (25.50x) | 30.6 ms (13.91x) | 20.7 ms (34.50x) |
| Go | 36.0 ms (3.71x) | 24.3 ms (30.38x) | 32.5 ms (14.77x) | 22.2 ms (37.00x) |
| Python | 28.7 ms (2.96x) | 19.0 ms (23.75x) | 28.1 ms (12.77x) | 19.1 ms (31.83x) |
| TypeScript (WASM) | 8.9 ms (0.92x) | 3.0 ms (3.75x) | 6.2 ms (2.82x) | 2.0 ms (3.33x) |

<BenchmarkChart scenario="small" io />

### Generated `medium`: 4,000 sprites × 24 commands

96,000 commands, 2.4 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 125 ms | 128 ms | 286 ms | 998 ms | 14.5 ms | 348 ms |
| C++ | 901 ms (7.21x) | 1.09 s (8.49x) | 1.36 s (4.77x) | 2.57 s (2.57x) | 112 ms (7.76x) | 2.70 s (7.76x) |
| C# | 904 ms (7.23x) | 1.06 s (8.28x) | 1.38 s (4.83x) | 4.80 s (4.81x) | 113 ms (7.83x) | 2.72 s (7.83x) |
| Java | 1.07 s (8.60x) | 1.07 s (8.33x) | 1.41 s (4.93x) | 3.92 s (3.93x) | 113 ms (7.82x) | 2.72 s (7.82x) |
| Go | 942 ms (7.54x) | 1.11 s (8.63x) | 1.45 s (5.08x) | 5.58 s (5.59x) | 114 ms (7.88x) | 2.74 s (7.88x) |
| Python | 907 ms (7.26x) | 1.04 s (8.08x) | 1.38 s (4.83x) | 36.61 s (36.69x) | 111 ms (7.69x) | 2.67 s (7.69x) |
| TypeScript (WASM) | 240 ms (1.92x) | 274 ms (2.14x) | 421 ms (1.47x) | 1.11 s (1.11x) | 21.2 ms (1.46x) | 509 ms (1.46x) |

<BenchmarkChart scenario="medium" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 21.8 ms | 10.3 ms | 20.6 ms | 9.1 ms |
| C++ | 269 ms (12.32x) | 169 ms (16.38x) | 243 ms (11.82x) | 171 ms (18.77x) |
| C# | 240 ms (11.02x) | 171 ms (16.58x) | 250 ms (12.11x) | 175 ms (19.24x) |
| Java | 271 ms (12.41x) | 193 ms (18.76x) | 276 ms (13.40x) | 174 ms (19.07x) |
| Go | 301 ms (13.81x) | 215 ms (20.85x) | 295 ms (14.31x) | 212 ms (23.34x) |
| Python | 259 ms (11.88x) | 193 ms (18.72x) | 265 ms (12.88x) | 188 ms (20.60x) |
| TypeScript (WASM) | 45.7 ms (2.10x) | 16.6 ms (1.61x) | 43.6 ms (2.12x) | 14.6 ms (1.60x) |

<BenchmarkChart scenario="medium" io />

### Generated `large`: 20,000 sprites × 50 commands

1,000,000 commands, 25.3 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 1.19 s | 1.30 s | 2.72 s | 16.71 s | 44.2 ms | 1.06 s |
| C++ | 8.93 s (7.48x) | 10.46 s (8.06x) | 13.90 s (5.12x) | 25.30 s (1.51x) | 292 ms (6.60x) | 7.00 s (6.60x) |
| C# | 8.96 s (7.51x) | 10.40 s (8.01x) | 13.65 s (5.02x) | 53.22 s (3.19x) | 301 ms (6.82x) | 7.23 s (6.82x) |
| Java | 9.38 s (7.86x) | 10.66 s (8.21x) | 14.93 s (5.49x) | 48.14 s (2.88x) | 297 ms (6.73x) | 7.14 s (6.73x) |
| Go | 9.16 s (7.68x) | 10.67 s (8.22x) | 13.97 s (5.14x) | 56.91 s (3.41x) | 328 ms (7.42x) | 7.87 s (7.43x) |
| Python | 12.53 s (10.50x) | 14.57 s (11.23x) | 21.20 s (7.80x) | 6.94 min (24.93x) | 339 ms (7.67x) | 8.14 s (7.67x) |
| TypeScript (WASM) | 2.49 s (2.09x) | 2.84 s (2.19x) | 4.33 s (1.59x) | 11.04 s (0.66x) | 73.4 ms (1.66x) | 1.76 s (1.66x) |

<BenchmarkChart scenario="large" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 231 ms | 100 ms | 230 ms | 95.4 ms |
| C++ | 2.60 s (11.23x) | 1.84 s (18.33x) | 2.61 s (11.31x) | 1.80 s (18.83x) |
| C# | 2.69 s (11.61x) | 2.30 s (22.95x) | 2.56 s (11.09x) | 1.81 s (19.00x) |
| Java | 3.02 s (13.05x) | 1.93 s (19.21x) | 2.82 s (12.25x) | 1.90 s (19.88x) |
| Go | 3.54 s (15.33x) | 2.46 s (24.54x) | 3.34 s (14.51x) | 2.32 s (24.29x) |
| Python | 3.05 s (13.18x) | 2.11 s (20.98x) | 3.22 s (13.99x) | 2.18 s (22.89x) |
| TypeScript (WASM) | 569 ms (2.46x) | 186 ms (1.85x) | 576 ms (2.50x) | 160 ms (1.68x) |

<BenchmarkChart scenario="large" io />

### [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567)

188,875 commands, 7.7 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 311 ms | 425 ms | 756 ms | 2.29 s | 7.1 ms | 170 ms |
| C++ | 2.18 s (7.03x) | 3.08 s (7.26x) | 3.30 s (4.36x) | 6.01 s (2.63x) | 126 ms (17.78x) | 3.02 s (17.76x) |
| C# | 2.21 s (7.11x) | 3.27 s (7.70x) | 3.36 s (4.45x) | 10.32 s (4.51x) | 107 ms (15.13x) | 2.57 s (15.12x) |
| Java | 2.09 s (6.72x) | 2.98 s (7.02x) | 3.33 s (4.40x) | 9.06 s (3.96x) | 94.9 ms (13.42x) | 2.28 s (13.42x) |
| Go | 1.99 s (6.42x) | 2.95 s (6.94x) | 3.43 s (4.54x) | 11.90 s (5.20x) | 95.6 ms (13.52x) | 2.29 s (13.51x) |
| Python | 2.11 s (6.80x) | 2.81 s (6.61x) | 3.42 s (4.52x) | 1.22 min (32.03x) | 100 ms (14.19x) | 2.41 s (14.18x) |
| TypeScript (WASM) | 595 ms (1.92x) | 665 ms (1.57x) | 1.13 s (1.50x) | 2.64 s (1.15x) | 34.9 ms (4.93x) | 836 ms (4.93x) |

<BenchmarkChart scenario="beatmapset-2301567" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 191 ms | 33.5 ms | 66.5 ms | 29.6 ms |
| C++ | 1.12 s (5.86x) | 963 ms (28.74x) | 1.22 s (18.37x) | 734 ms (24.80x) |
| C# | 816 ms (4.28x) | 569 ms (16.99x) | 805 ms (12.10x) | 554 ms (18.71x) |
| Java | 884 ms (4.63x) | 588 ms (17.54x) | 883 ms (13.28x) | 572 ms (19.31x) |
| Go | 1.00 s (5.25x) | 737 ms (21.99x) | 1.08 s (16.18x) | 852 ms (28.78x) |
| Python | 835 ms (4.38x) | 561 ms (16.76x) | 814 ms (12.24x) | 588 ms (19.85x) |
| TypeScript (WASM) | 183 ms (0.96x) | 102 ms (3.05x) | 164 ms (2.47x) | 53.1 ms (1.79x) |

<BenchmarkChart scenario="beatmapset-2301567" io />

### [compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1](https://osu.ppy.sh/beatmapsets/1777727)

112,036 commands, 4.2 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 186 ms | 251 ms | 471 ms | 1.33 s | 18.3 ms | 440 ms |
| C++ | 1.18 s (6.36x) | 1.80 s (7.18x) | 2.03 s (4.30x) | 4.11 s (3.10x) | 137 ms (7.46x) | 3.28 s (7.46x) |
| C# | 1.25 s (6.70x) | 2.04 s (8.13x) | 2.19 s (4.65x) | 9.04 s (6.82x) | 182 ms (9.94x) | 4.37 s (9.94x) |
| Java | 1.62 s (8.72x) | 2.57 s (10.27x) | 2.78 s (5.91x) | 6.94 s (5.23x) | 175 ms (9.56x) | 4.20 s (9.56x) |
| Go | 1.49 s (8.02x) | 2.41 s (9.62x) | 2.50 s (5.31x) | 10.28 s (7.75x) | 155 ms (8.47x) | 3.72 s (8.47x) |
| Python | 1.47 s (7.92x) | 2.39 s (9.54x) | 2.69 s (5.71x) | 1.02 min (46.17x) | 197 ms (10.75x) | 4.72 s (10.75x) |
| TypeScript (WASM) | 436 ms (2.34x) | 609 ms (2.43x) | 902 ms (1.92x) | 2.41 s (1.81x) | 47.3 ms (2.58x) | 1.14 s (2.58x) |

<BenchmarkChart scenario="beatmapset-1777727" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 298 ms | 18.7 ms | 40.6 ms | 17.7 ms |
| C++ | 468 ms (1.57x) | 326 ms (17.45x) | 479 ms (11.79x) | 319 ms (18.00x) |
| C# | 753 ms (2.52x) | 462 ms (24.71x) | 673 ms (16.57x) | 470 ms (26.55x) |
| Java | 821 ms (2.75x) | 441 ms (23.59x) | 750 ms (18.47x) | 540 ms (30.53x) |
| Go | 662 ms (2.22x) | 447 ms (23.89x) | 722 ms (17.79x) | 445 ms (25.13x) |
| Python | 863 ms (2.89x) | 577 ms (30.84x) | 753 ms (18.55x) | 659 ms (37.20x) |
| TypeScript (WASM) | 494 ms (1.65x) | 77.3 ms (4.13x) | 115 ms (2.84x) | 43.1 ms (2.44x) |

<BenchmarkChart scenario="beatmapset-1777727" io />

### [Endorfin. & Feryquitous - Sincuvate](https://osu.ppy.sh/beatmapsets/1382661)

217,725 commands, 7.6 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 453 ms | 570 ms | 1.07 s | 2.83 s | 21.0 ms | 503 ms |
| C++ | 2.18 s (4.81x) | 2.99 s (5.25x) | 3.54 s (3.32x) | 6.32 s (2.24x) | 138 ms (6.59x) | 3.32 s (6.59x) |
| C# | 2.05 s (4.53x) | 3.36 s (5.89x) | 3.82 s (3.58x) | 11.50 s (4.07x) | 132 ms (6.31x) | 3.18 s (6.31x) |
| Java | 2.15 s (4.73x) | 2.92 s (5.12x) | 3.56 s (3.34x) | 9.47 s (3.35x) | 135 ms (6.45x) | 3.25 s (6.45x) |
| Go | 2.16 s (4.76x) | 3.07 s (5.40x) | 3.47 s (3.26x) | 12.87 s (4.55x) | 137 ms (6.54x) | 3.29 s (6.54x) |
| Python | 2.06 s (4.56x) | 2.85 s (5.01x) | 3.33 s (3.12x) | 1.50 min (31.82x) | 138 ms (6.58x) | 3.31 s (6.59x) |
| TypeScript (WASM) | 571 ms (1.26x) | 695 ms (1.22x) | 1.10 s (1.03x) | 2.64 s (0.93x) | 29.6 ms (1.41x) | 711 ms (1.41x) |

<BenchmarkChart scenario="beatmapset-1382661" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 196 ms | 33.7 ms | 80.8 ms | 32.0 ms |
| C++ | 797 ms (4.07x) | 534 ms (15.85x) | 770 ms (9.53x) | 527 ms (16.46x) |
| C# | 808 ms (4.13x) | 543 ms (16.12x) | 786 ms (9.73x) | 536 ms (16.76x) |
| Java | 848 ms (4.34x) | 553 ms (16.41x) | 883 ms (10.93x) | 585 ms (18.27x) |
| Go | 925 ms (4.73x) | 634 ms (18.80x) | 942 ms (11.66x) | 628 ms (19.62x) |
| Python | 793 ms (4.05x) | 523 ms (15.53x) | 765 ms (9.47x) | 532 ms (16.63x) |
| TypeScript (WASM) | 179 ms (0.92x) | 56.5 ms (1.68x) | 155 ms (1.92x) | 56.7 ms (1.77x) |

<BenchmarkChart scenario="beatmapset-1382661" io />

### [Camellia vs Akira Complex - Reality Distortion](https://osu.ppy.sh/beatmapsets/582089)

491,311 commands, 20.7 MB.

| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |
| --- | --- | --- | --- | --- | --- | --- |
| Rust (in-process) | 3.18 s | 3.48 s | 4.53 s | 7.55 s | 51.2 ms | 1.23 s |
| C++ | 13.92 s (4.37x) | 16.59 s (4.76x) | 18.13 s (4.00x) | 18.41 s (2.44x) | 270 ms (5.27x) | 6.48 s (5.27x) |
| C# | 13.94 s (4.38x) | 17.18 s (4.93x) | 18.14 s (4.00x) | 40.75 s (5.40x) | 406 ms (7.94x) | 9.76 s (7.94x) |
| Java | 15.99 s (5.02x) | 20.03 s (5.75x) | 21.22 s (4.68x) | 41.76 s (5.53x) | 353 ms (6.90x) | 8.48 s (6.90x) |
| Go | 14.25 s (4.48x) | 23.69 s (6.80x) | 22.72 s (5.02x) | 38.89 s (5.15x) | 274 ms (5.35x) | 6.58 s (5.35x) |
| Python | 13.84 s (4.35x) | 16.75 s (4.81x) | 18.01 s (3.97x) | 3.22 min (25.61x) | 285 ms (5.57x) | 6.85 s (5.57x) |
| TypeScript (WASM) | 3.71 s (1.16x) | 4.10 s (1.18x) | 5.70 s (1.26x) | 7.66 s (1.01x) | 117 ms (2.28x) | 2.81 s (2.28x) |

<BenchmarkChart scenario="beatmapset-582089" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK | Native write | Native read | Memory write | Memory read |
| --- | --- | --- | --- | --- |
| Rust (in-process) | 177 ms | 83.0 ms | 166 ms | 78.8 ms |
| C++ | 1.99 s (11.21x) | 1.44 s (17.38x) | 2.01 s (12.14x) | 1.41 s (17.89x) |
| C# | 3.08 s (17.39x) | 2.11 s (25.44x) | 2.70 s (16.31x) | 2.38 s (30.22x) |
| Java | 2.56 s (14.43x) | 1.65 s (19.92x) | 2.29 s (13.83x) | 1.59 s (20.14x) |
| Go | 2.40 s (13.57x) | 1.66 s (19.97x) | 2.40 s (14.48x) | 1.66 s (21.01x) |
| Python | 2.25 s (12.68x) | 1.43 s (17.24x) | 2.23 s (13.47x) | 1.51 s (19.16x) |
| TypeScript (WASM) | 474 ms (2.68x) | 169 ms (2.04x) | 467 ms (2.82x) | 160 ms (2.03x) |

<BenchmarkChart scenario="beatmapset-582089" io />

### Optimization features

Measured on [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567) with `Optimize.optimizeOsb`; each row enables one option (or the combined `all` set). Command counts come from the optimizer stats, sizes are the UTF-8 `.osb` bytes before and after.

| Pass | Commands | Size | Rust (in-process) | C++ | C# | Java | Go | Python | TypeScript (WASM) |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| `removeRedundant`: Remove zero-duration no-op commands | 187,977 -> 183,242 (-2.5%) | 7.75 MB -> 7.55 MB (-2.5%) | 697 ms | 3.29 s (4.73x) | 3.26 s (4.68x) | 3.20 s (4.59x) | 3.31 s (4.75x) | 3.22 s (4.62x) | 1.17 s (1.68x) |
| `deduplicate`: Remove duplicate commands | 187,977 -> 187,683 (-0.2%) | 7.75 MB -> 7.72 MB (-0.4%) | 692 ms | 3.43 s (4.96x) | 3.20 s (4.63x) | 3.25 s (4.70x) | 3.86 s (5.58x) | 3.25 s (4.69x) | 1.13 s (1.63x) |
| `mergeAdjacent`: Merge continuous commands | 187,977 -> 39,649 (-78.9%) | 7.75 MB -> 1.55 MB (-80.0%) | 401 ms | 2.58 s (6.44x) | 2.35 s (5.86x) | 2.41 s (5.99x) | 4.85 s (12.09x) | 2.33 s (5.80x) | 726 ms (1.81x) |
| `deduplicateSprites`: Remove duplicate sprites | 187,977 -> 187,977 (0.0%) | 7.75 MB -> 7.73 MB (-0.3%) | 1.54 s | 13.51 s (8.80x) | 7.14 s (4.65x) | 7.27 s (4.74x) | 12.52 s (8.15x) | 7.34 s (4.78x) | 1.89 s (1.23x) |
| `removeInvisibleSprites`: Remove never-drawn sprites | 187,977 -> 187,977 (0.0%) | 7.75 MB -> 7.73 MB (-0.3%) | 821 ms | 4.59 s (5.60x) | 3.24 s (3.95x) | 3.32 s (4.05x) | 3.67 s (4.47x) | 3.29 s (4.00x) | 1.14 s (1.38x) |
| `flattenLoops`: Expand loop groups | 199,152 -> 199,152 (0.0%) | 7.75 MB -> 8.01 MB (+3.4%) | 1.47 s | 3.91 s (2.67x) | 3.20 s (2.18x) | 3.34 s (2.28x) | 3.58 s (2.44x) | 3.59 s (2.45x) | 1.09 s (0.75x) |
| `flattenTriggers`: Expand trigger groups | 187,977 -> 187,977 (0.0%) | 7.75 MB -> 7.73 MB (-0.3%) | 1.17 s | 3.81 s (3.24x) | 3.16 s (2.69x) | 3.20 s (2.73x) | 3.51 s (2.99x) | 3.21 s (2.73x) | 1.08 s (0.92x) |
| `splitThreshold`: Split commands longer than 1000 ms | 187,977 -> 803,743 (+327.6%) | 7.75 MB -> 50.62 MB (+553.4%) | 2.77 s | 9.13 s (3.29x) | 8.39 s (3.02x) | 8.52 s (3.07x) | 10.73 s (3.87x) | 9.10 s (3.28x) | 3.06 s (1.11x) |
| `sortSprites`: Sort sprites by earliest command | 187,977 -> 187,977 (0.0%) | 7.75 MB -> 7.73 MB (-0.3%) | 785 ms | 3.60 s (4.58x) | 3.27 s (4.16x) | 3.41 s (4.34x) | 3.82 s (4.86x) | 3.40 s (4.34x) | 1.11 s (1.41x) |
| `all`: Combine the shrinking passes (except split/flatten) | 187,977 -> 35,012 (-81.4%) | 7.75 MB -> 1.35 MB (-82.6%) | 1.06 s | 7.14 s (6.73x) | 6.25 s (5.89x) | 6.16 s (5.81x) | 6.87 s (6.48x) | 6.73 s (6.35x) | 1.46 s (1.38x) |

<OptimizationChart />

<OptimizationChart mode="time" />

### Overall comparison

Median of each SDK's per-dataset time for every operation over the 7 completed scenarios, with each median shown as a speedup relative to the slowest SDK in its column (1.00x = slowest; higher is faster). The **overall** figure is the median of an SDK's column speedups (higher wins), and the top three are marked with gold, silver and bronze crowns.

| # | SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second | Overall |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Overall winner" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-gold" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#fff3a3"/><stop offset="0.55" stop-color="#f7c948"/><stop offset="1" stop-color="#d99a16"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-gold)" stroke="#a16207" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#fff7cc" stroke="#a16207" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#fff7cc" stroke="#a16207" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#fff7cc" stroke="#a16207" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#b7791f"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#fde68a" opacity="0.7"/></svg> **Rust (in-process)** | 311 ms (7.01x) | 425 ms (7.70x) | 756 ms (4.54x) | 2.29 s (32.03x) | 18.3 ms (7.54x) | 440 ms (7.54x) | **7.54x** |
| 2 | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Second place" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-silver" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#ffffff"/><stop offset="0.55" stop-color="#cbd5e1"/><stop offset="1" stop-color="#94a3b8"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-silver)" stroke="#475569" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#f8fafc" stroke="#475569" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#f8fafc" stroke="#475569" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#f8fafc" stroke="#475569" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#64748b"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#f1f5f9" opacity="0.7"/></svg> **TypeScript (WASM)** | 571 ms (3.82x) | 665 ms (4.92x) | 1.10 s (3.13x) | 2.64 s (27.80x) | 34.9 ms (3.96x) | 836 ms (3.96x) | 3.96x |
| 3 | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Third place" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-bronze" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#fcd9b6"/><stop offset="0.55" stop-color="#cd7f32"/><stop offset="1" stop-color="#92400e"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-bronze)" stroke="#78350f" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#fff7ed" stroke="#78350f" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#fff7ed" stroke="#78350f" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#fff7ed" stroke="#78350f" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#92400e"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#fed7aa" opacity="0.7"/></svg> **Go** | 1.99 s (1.09x) | 2.95 s (1.11x) | 3.43 s (1.00x) | 11.90 s (6.16x) | 137 ms (1.01x) | 3.29 s (1.01x) | 1.05x |
| 4 | C# | 2.05 s (1.06x) | 3.27 s (1.00x) | 3.36 s (1.02x) | 10.32 s (7.10x) | 132 ms (1.04x) | 3.18 s (1.04x) | 1.04x |
| 5 | Java | 2.09 s (1.04x) | 2.92 s (1.12x) | 3.33 s (1.03x) | 9.06 s (8.09x) | 135 ms (1.02x) | 3.25 s (1.02x) | 1.04x |
| 6 | C++ | 2.18 s (1.00x) | 2.99 s (1.09x) | 3.30 s (1.04x) | 6.01 s (12.18x) | 137 ms (1.01x) | 3.28 s (1.01x) | 1.03x |
| 7 | Python | 2.06 s (1.06x) | 2.81 s (1.17x) | 3.33 s (1.03x) | 1.22 min (1.00x) | 138 ms (1.00x) | 3.31 s (1.00x) | 1.02x |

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
