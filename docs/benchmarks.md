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
  `OSBTK_BENCH_OSB` file or the generated one), at 320×180 and 24 fps (H.264,
  CRF 40), rendered with the GPU compositor when a hardware adapter is
  available and encoded by the pure-Rust codecs (system `ffmpeg` is only an
  explicit opt-in fallback for unsupported combinations). For real beatmap-set
  scenarios the benchmark passes the map's `.osu` beatmap model
  (`OSBTK_BENCH_BEATMAP`), so the export starts at the beatmap's preview time
  by default. Reported per frame and per second of video. Full-length video
  exports are slow, so this benchmark runs locally with `yarn bench` and is not
  part of CI; `OSBTK_BENCH_VIDEO_WIDTH`, `OSBTK_BENCH_VIDEO_HEIGHT`,
  `OSBTK_BENCH_VIDEO_FPS` and `OSBTK_BENCH_VIDEO_SECONDS` (clips that many
  seconds from the export start time, which is the preview time for real
  beatmap scenarios; unset for full length) override the video settings for
  quick local checks.
- **Media export clips (retained outputs):** `scripts/bench-media.ts` uses the
  native Rust SDK to export a 15-second clip starting at the beatmap preview
  time to video, animated GIF and PNG frames for every real storyboard fixture
  with visible hit objects, follow points and a generated autopilot cursor,
  keeps the outputs under `artifacts/media-bench/<id>/` (plus `report.md`), and
  records timings in the media section below and in
  `artifacts/media-bench/results.json`. Run it locally with
  `yarn bench:media`; `yarn bench:media --write` updates the media section of
  this page. It is not run by CI (`--seconds`, `--runs` and `--only <ids>`
  override the defaults).

The scenarios:

- **Generated storyboards** of a set size: `small` (1,000 sprites × 10
  commands), `medium` (4,000 × 24) and `large` (20,000 × 50, a million
  commands).
- **Real storyboards** from osu! beatmap sets, stored in the repository under
  [`fixtures/storyboards`](https://github.com/tochiResources/osb-toolkit/tree/dev/fixtures/storyboards)
  so every local benchmark run measures the same files:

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

Snapshot options: 1 timed run, 0 warm-ups, 1,000 version calls, video 0.5s clip from the export start time.

### Per-call transport

`Engine.version`, the smallest call, averaged over each timed run.

| SDK               | `Engine.version` per call |
| ----------------- | ------------------------- |
| Rust (in-process) | 3.12 µs                   |
| C++               | 0.23 µs                   |
| C#                | 194.61 µs                 |
| Java              | 2240.12 µs                |
| Go                | 27.74 µs                  |
| Python            | 2.78 µs                   |
| TypeScript (WASM) | 32.31 µs                  |

<BenchmarkChart transport />

### Generated `small`: 1,000 sprites × 10 commands

10,000 commands, 0.3 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export          | Video / frame   | Video / second |
| ----------------- | ------------------ | ------------------------- | ---------------------- | --------------- | --------------- | -------------- |
| Rust (in-process) | 12.0 ms            | 19.4 ms                   | 25.7 ms                | 123 ms          | 94.5 ms         | 2.27 s         |
| C++               | 13.8 ms (1.15x)    | 20.4 ms (1.05x)           | 29.0 ms (1.13x)        | 90.9 ms (0.74x) | 105 ms (1.11x)  | 2.52 s (1.11x) |
| C#                | 29.3 ms (2.44x)    | 27.3 ms (1.41x)           | 45.8 ms (1.78x)        | 505 ms (4.09x)  | 7.0 ms (0.07x)  | 168 ms (0.07x) |
| Java              | 43.5 ms (3.63x)    | 40.1 ms (2.07x)           | 63.9 ms (2.49x)        | 411 ms (3.33x)  | 96.7 ms (1.02x) | 2.32 s (1.02x) |
| Go                | 12.2 ms (1.02x)    | 18.2 ms (0.94x)           | 33.8 ms (1.32x)        | 128 ms (1.04x)  | 88.9 ms (0.94x) | 2.13 s (0.94x) |
| Python            | 10.9 ms (0.91x)    | 16.9 ms (0.87x)           | 23.5 ms (0.91x)        | 3.13 s (25.34x) | 94.8 ms (1.00x) | 2.28 s (1.00x) |
| TypeScript (WASM) | 53.8 ms (4.48x)    | 56.7 ms (2.92x)           | 49.9 ms (1.94x)        | 301 ms (2.44x)  | 21.8 ms (0.23x) | 524 ms (0.23x) |

<BenchmarkChart scenario="small" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write   | Native read    | Memory write   | Memory read     |
| ----------------- | -------------- | -------------- | -------------- | --------------- |
| Rust (in-process) | 1.3 ms         | 7.4 ms         | 0.7 ms         | 0.3 ms          |
| C++               | 4.7 ms (3.62x) | 6.8 ms (0.92x) | 3.8 ms (5.43x) | 1.8 ms (6.00x)  |
| C#                | 3.3 ms (2.54x) | 7.9 ms (1.07x) | 3.0 ms (4.29x) | 2.1 ms (7.00x)  |
| Java              | 7.0 ms (5.38x) | 8.4 ms (1.14x) | 6.0 ms (8.57x) | 4.7 ms (15.67x) |
| Go                | 7.4 ms (5.69x) | 7.6 ms (1.03x) | 6.3 ms (9.00x) | 6.3 ms (21.00x) |
| Python            | 1.1 ms (0.85x) | 7.3 ms (0.99x) | 0.4 ms (0.57x) | 0.2 ms (0.67x)  |
| TypeScript (WASM) | 1.9 ms (1.46x) | 9.0 ms (1.22x) | 1.6 ms (2.29x) | 0.7 ms (2.33x)  |

<BenchmarkChart scenario="small" io />

### Generated `medium`: 4,000 sprites × 24 commands

96,000 commands, 2.4 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export           | Video / frame   | Video / second |
| ----------------- | ------------------ | ------------------------- | ---------------------- | ---------------- | --------------- | -------------- |
| Rust (in-process) | 97.7 ms            | 350 ms                    | 221 ms                 | 1.21 s           | 110 ms          | 2.64 s         |
| C++               | 112 ms (1.14x)     | 348 ms (1.00x)            | 244 ms (1.10x)         | 760 ms (0.63x)   | 118 ms (1.07x)  | 2.83 s (1.07x) |
| C#                | 115 ms (1.18x)     | 332 ms (0.95x)            | 259 ms (1.17x)         | 3.17 s (2.62x)   | 32.6 ms (0.30x) | 783 ms (0.30x) |
| Java              | 151 ms (1.55x)     | 376 ms (1.08x)            | 382 ms (1.73x)         | 2.12 s (1.75x)   | 120 ms (1.09x)  | 2.89 s (1.09x) |
| Go                | 94.4 ms (0.97x)    | 333 ms (0.95x)            | 269 ms (1.22x)         | 1.18 s (0.98x)   | 115 ms (1.05x)  | 2.76 s (1.05x) |
| Python            | 102 ms (1.05x)     | 322 ms (0.92x)            | 218 ms (0.99x)         | 31.64 s (26.16x) | 118 ms (1.07x)  | 2.84 s (1.07x) |
| TypeScript (WASM) | 265 ms (2.71x)     | 704 ms (2.01x)            | 316 ms (1.43x)         | 2.63 s (2.18x)   | 73.6 ms (0.67x) | 1.77 s (0.67x) |

<BenchmarkChart scenario="medium" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read     | Memory write    | Memory read      |
| ----------------- | --------------- | --------------- | --------------- | ---------------- |
| Rust (in-process) | 10.3 ms         | 7.6 ms          | 7.3 ms          | 3.6 ms           |
| C++               | 40.6 ms (3.94x) | 16.6 ms (2.18x) | 37.8 ms (5.18x) | 17.0 ms (4.72x)  |
| C#                | 31.3 ms (3.04x) | 18.2 ms (2.39x) | 23.7 ms (3.25x) | 16.5 ms (4.58x)  |
| Java              | 48.9 ms (4.75x) | 36.7 ms (4.83x) | 46.9 ms (6.42x) | 32.3 ms (8.97x)  |
| Go                | 72.0 ms (6.99x) | 53.6 ms (7.05x) | 52.8 ms (7.23x) | 49.6 ms (13.78x) |
| Python            | 13.9 ms (1.35x) | 12.7 ms (1.67x) | 10.5 ms (1.44x) | 5.9 ms (1.64x)   |
| TypeScript (WASM) | 8.6 ms (0.83x)  | 9.4 ms (1.24x)  | 7.1 ms (0.97x)  | 3.9 ms (1.08x)   |

<BenchmarkChart scenario="medium" io />

### Generated `large`: 20,000 sprites × 50 commands

1,000,000 commands, 25.3 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export            | Video / frame  | Video / second  |
| ----------------- | ------------------ | ------------------------- | ---------------------- | ----------------- | -------------- | --------------- |
| Rust (in-process) | 965 ms             | 9.45 s                    | 2.23 s                 | 22.77 s           | 879 ms         | 21.10 s         |
| C++               | 1.15 s (1.19x)     | 9.12 s (0.97x)            | 2.49 s (1.12x)         | 8.10 s (0.36x)    | 848 ms (0.96x) | 20.36 s (0.96x) |
| C#                | 1.01 s (1.04x)     | 9.16 s (0.97x)            | 2.37 s (1.06x)         | 38.07 s (1.67x)   | 756 ms (0.86x) | 18.16 s (0.86x) |
| Java              | 1.12 s (1.16x)     | 9.02 s (0.95x)            | 2.98 s (1.34x)         | 26.37 s (1.16x)   | 834 ms (0.95x) | 20.03 s (0.95x) |
| Go                | 961 ms (1.00x)     | 8.85 s (0.94x)            | 2.68 s (1.20x)         | 17.24 s (0.76x)   | 824 ms (0.94x) | 19.78 s (0.94x) |
| Python            | 973 ms (1.01x)     | 8.88 s (0.94x)            | 2.24 s (1.01x)         | 5.47 min (14.42x) | 826 ms (0.94x) | 19.83 s (0.94x) |
| TypeScript (WASM) | 7.45 s (7.73x)     | 19.57 s (2.07x)           | 3.02 s (1.36x)         | 37.62 s (1.65x)   | 1.62 s (1.84x) | 38.79 s (1.84x) |

<BenchmarkChart scenario="large" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write   | Native read     | Memory write   | Memory read     |
| ----------------- | -------------- | --------------- | -------------- | --------------- |
| Rust (in-process) | 116 ms         | 48.6 ms         | 91.7 ms        | 49.8 ms         |
| C++               | 432 ms (3.72x) | 181 ms (3.73x)  | 421 ms (4.60x) | 187 ms (3.75x)  |
| C#                | 284 ms (2.45x) | 201 ms (4.13x)  | 255 ms (2.78x) | 192 ms (3.86x)  |
| Java              | 596 ms (5.13x) | 342 ms (7.04x)  | 432 ms (4.71x) | 342 ms (6.86x)  |
| Go                | 620 ms (5.35x) | 516 ms (10.62x) | 550 ms (6.00x) | 515 ms (10.34x) |
| Python            | 141 ms (1.21x) | 70.8 ms (1.46x) | 115 ms (1.25x) | 58.7 ms (1.18x) |
| TypeScript (WASM) | 108 ms (0.93x) | 54.1 ms (1.11x) | 101 ms (1.10x) | 41.4 ms (0.83x) |

<BenchmarkChart scenario="large" io />

### [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567)

188,875 commands, 7.7 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export           | Video / frame  | Video / second  |
| ----------------- | ------------------ | ------------------------- | ---------------------- | ---------------- | -------------- | --------------- |
| Rust (in-process) | 212 ms             | 391 ms                    | 545 ms                 | 2.06 s           | 408 ms         | 9.80 s          |
| C++               | 262 ms (1.24x)     | 429 ms (1.10x)            | 643 ms (1.18x)         | 1.68 s (0.82x)   | 393 ms (0.96x) | 9.44 s (0.96x)  |
| C#                | 235 ms (1.11x)     | 1.01 s (2.59x)            | 607 ms (1.11x)         | 3.85 s (1.87x)   | 285 ms (0.70x) | 6.85 s (0.70x)  |
| Java              | 288 ms (1.36x)     | 751 ms (1.92x)            | 753 ms (1.38x)         | 3.77 s (1.83x)   | 368 ms (0.90x) | 8.83 s (0.90x)  |
| Go                | 205 ms (0.97x)     | 702 ms (1.79x)            | 679 ms (1.25x)         | 2.63 s (1.28x)   | 410 ms (1.00x) | 9.84 s (1.00x)  |
| Python            | 212 ms (1.00x)     | 673 ms (1.72x)            | 543 ms (1.00x)         | 22.83 s (11.11x) | 392 ms (0.96x) | 9.41 s (0.96x)  |
| TypeScript (WASM) | 622 ms (2.94x)     | 668 ms (1.71x)            | 768 ms (1.41x)         | 4.72 s (2.30x)   | 1.37 s (3.36x) | 32.91 s (3.36x) |

<BenchmarkChart scenario="beatmapset-2301567" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read    | Memory write    | Memory read     |
| ----------------- | --------------- | -------------- | --------------- | --------------- |
| Rust (in-process) | 29.7 ms         | 126 ms         | 25.5 ms         | 12.6 ms         |
| C++               | 126 ms (4.25x)  | 131 ms (1.04x) | 129 ms (5.06x)  | 54.6 ms (4.33x) |
| C#                | 74.3 ms (2.50x) | 160 ms (1.27x) | 135 ms (5.29x)  | 97.3 ms (7.72x) |
| Java              | 185 ms (6.23x)  | 126 ms (1.00x) | 165 ms (6.47x)  | 126 ms (9.97x)  |
| Go                | 178 ms (5.99x)  | 168 ms (1.34x) | 176 ms (6.89x)  | 166 ms (13.15x) |
| Python            | 33.1 ms (1.11x) | 151 ms (1.20x) | 32.2 ms (1.26x) | 16.8 ms (1.33x) |
| TypeScript (WASM) | 33.6 ms (1.13x) | 129 ms (1.03x) | 31.9 ms (1.25x) | 11.5 ms (0.91x) |

<BenchmarkChart scenario="beatmapset-2301567" io />

### [compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1](https://osu.ppy.sh/beatmapsets/1777727)

112,036 commands, 4.2 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export           | Video / frame   | Video / second    |
| ----------------- | ------------------ | ------------------------- | ---------------------- | ---------------- | --------------- | ----------------- |
| Rust (in-process) | 138 ms             | 2.14 min                  | 345 ms                 | 1.28 s           | 13.60 s         | 5.44 min          |
| C++               | 186 ms (1.35x)     | 2.05 min (0.96x)          | 386 ms (1.12x)         | 978 ms (0.77x)   | 11.84 s (0.87x) | 4.74 min (0.87x)  |
| C#                | 157 ms (1.14x)     | 2.07 min (0.97x)          | 507 ms (1.47x)         | 3.62 s (2.84x)   | 11.78 s (0.87x) | 4.71 min (0.87x)  |
| Java              | 199 ms (1.44x)     | 2.43 min (1.14x)          | 507 ms (1.47x)         | 2.37 s (1.86x)   | 17.20 s (1.26x) | 6.88 min (1.26x)  |
| Go                | 135 ms (0.98x)     | 2.01 min (0.94x)          | 423 ms (1.23x)         | 1.31 s (1.02x)   | 11.72 s (0.86x) | 4.69 min (0.86x)  |
| Python            | 134 ms (0.98x)     | 2.20 min (1.03x)          | 336 ms (0.97x)         | 34.55 s (27.09x) | 12.59 s (0.93x) | 5.04 min (0.93x)  |
| TypeScript (WASM) | 399 ms (2.90x)     | 5.76 min (2.70x)          | 473 ms (1.37x)         | 2.77 s (2.17x)   | 32.74 s (2.41x) | 13.09 min (2.41x) |

<BenchmarkChart scenario="beatmapset-1777727" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read     | Memory write    | Memory read      |
| ----------------- | --------------- | --------------- | --------------- | ---------------- |
| Rust (in-process) | 19.6 ms         | 275 ms          | 13.5 ms         | 6.7 ms           |
| C++               | 81.2 ms (4.14x) | 273 ms (0.99x)  | 68.7 ms (5.09x) | 30.2 ms (4.51x)  |
| C#                | 96.3 ms (4.91x) | 212 ms (0.77x)  | 88.5 ms (6.56x) | 32.9 ms (4.91x)  |
| Java              | 107 ms (5.46x)  | 74.0 ms (0.27x) | 105 ms (7.78x)  | 68.2 ms (10.18x) |
| Go                | 116 ms (5.94x)  | 270 ms (0.98x)  | 102 ms (7.59x)  | 97.9 ms (14.61x) |
| Python            | 75.9 ms (3.87x) | 314 ms (1.14x)  | 22.1 ms (1.64x) | 9.4 ms (1.40x)   |
| TypeScript (WASM) | 14.6 ms (0.74x) | 274 ms (1.00x)  | 17.4 ms (1.29x) | 6.4 ms (0.96x)   |

<BenchmarkChart scenario="beatmapset-1777727" io />

### [Endorfin. & Feryquitous - Sincuvate](https://osu.ppy.sh/beatmapsets/1382661)

217,725 commands, 7.6 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export            | Video / frame  | Video / second  |
| ----------------- | ------------------ | ------------------------- | ---------------------- | ----------------- | -------------- | --------------- |
| Rust (in-process) | 241 ms             | 665 ms                    | 623 ms                 | 2.56 s            | 612 ms         | 14.68 s         |
| C++               | 294 ms (1.22x)     | 675 ms (1.02x)            | 701 ms (1.12x)         | 2.05 s (0.80x)    | 538 ms (0.88x) | 12.90 s (0.88x) |
| C#                | 271 ms (1.12x)     | 1.32 s (1.98x)            | 717 ms (1.15x)         | 6.62 s (2.58x)    | 187 ms (0.30x) | 4.48 s (0.30x)  |
| Java              | 333 ms (1.38x)     | 999 ms (1.50x)            | 1.21 s (1.94x)         | 4.98 s (1.94x)    | 570 ms (0.93x) | 13.68 s (0.93x) |
| Go                | 244 ms (1.01x)     | 976 ms (1.47x)            | 762 ms (1.22x)         | 2.54 s (0.99x)    | 585 ms (0.96x) | 14.03 s (0.96x) |
| Python            | 243 ms (1.01x)     | 975 ms (1.47x)            | 612 ms (0.98x)         | 1.10 min (25.82x) | 623 ms (1.02x) | 14.96 s (1.02x) |
| TypeScript (WASM) | 733 ms (3.04x)     | 1.32 s (1.99x)            | 856 ms (1.37x)         | 5.51 s (2.15x)    | 529 ms (0.86x) | 12.69 s (0.86x) |

<BenchmarkChart scenario="beatmapset-1382661" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read    | Memory write    | Memory read     |
| ----------------- | --------------- | -------------- | --------------- | --------------- |
| Rust (in-process) | 101 ms          | 165 ms         | 91.2 ms         | 12.9 ms         |
| C++               | 340 ms (3.37x)  | 186 ms (1.12x) | 130 ms (1.42x)  | 56.4 ms (4.37x) |
| C#                | 83.0 ms (0.82x) | 141 ms (0.85x) | 75.8 ms (0.83x) | 60.8 ms (4.71x) |
| Java              | 234 ms (2.32x)  | 160 ms (0.97x) | 323 ms (3.54x)  | 147 ms (11.39x) |
| Go                | 263 ms (2.60x)  | 202 ms (1.22x) | 237 ms (2.60x)  | 194 ms (15.02x) |
| Python            | 127 ms (1.26x)  | 213 ms (1.29x) | 50.3 ms (0.55x) | 17.6 ms (1.36x) |
| TypeScript (WASM) | 25.4 ms (0.25x) | 161 ms (0.97x) | 24.6 ms (0.27x) | 12.2 ms (0.95x) |

<BenchmarkChart scenario="beatmapset-1382661" io />

### [Camellia vs Akira Complex - Reality Distortion](https://osu.ppy.sh/beatmapsets/582089)

491,311 commands, 20.7 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export            | Video / frame  | Video / second  |
| ----------------- | ------------------ | ------------------------- | ---------------------- | ----------------- | -------------- | --------------- |
| Rust (in-process) | 3.20 s             | 4.77 s                    | 4.21 s                 | 7.61 s            | 712 ms         | 17.07 s         |
| C++               | 3.31 s (1.04x)     | 4.75 s (1.00x)            | 4.42 s (1.05x)         | 5.56 s (0.73x)    | 711 ms (1.00x) | 17.05 s (1.00x) |
| C#                | 3.25 s (1.02x)     | 6.42 s (1.35x)            | 4.84 s (1.15x)         | 18.31 s (2.41x)   | 610 ms (0.86x) | 14.63 s (0.86x) |
| Java              | 3.24 s (1.01x)     | 5.53 s (1.16x)            | 4.71 s (1.12x)         | 11.58 s (1.52x)   | 749 ms (1.05x) | 17.96 s (1.05x) |
| Go                | 3.18 s (0.99x)     | 5.83 s (1.22x)            | 4.63 s (1.10x)         | 6.87 s (0.90x)    | 713 ms (1.00x) | 17.09 s (1.00x) |
| Python            | 3.12 s (0.97x)     | 5.99 s (1.26x)            | 4.14 s (0.98x)         | 2.77 min (21.84x) | 666 ms (0.94x) | 15.97 s (0.94x) |
| TypeScript (WASM) | 8.37 s (2.62x)     | 7.50 s (1.57x)            | 4.99 s (1.18x)         | 14.78 s (1.94x)   | 1.49 s (2.10x) | 35.83 s (2.10x) |

<BenchmarkChart scenario="beatmapset-582089" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read     | Memory write    | Memory read     |
| ----------------- | --------------- | --------------- | --------------- | --------------- |
| Rust (in-process) | 92.7 ms         | 76.1 ms         | 110 ms          | 45.6 ms         |
| C++               | 435 ms (4.69x)  | 160 ms (2.10x)  | 357 ms (3.25x)  | 146 ms (3.19x)  |
| C#                | 1.40 s (15.08x) | 255 ms (3.35x)  | 296 ms (2.70x)  | 241 ms (5.27x)  |
| Java              | 853 ms (9.21x)  | 427 ms (5.61x)  | 623 ms (5.68x)  | 453 ms (9.94x)  |
| Go                | 629 ms (6.79x)  | 445 ms (5.85x)  | 474 ms (4.32x)  | 438 ms (9.61x)  |
| Python            | 139 ms (1.50x)  | 122 ms (1.61x)  | 82.3 ms (0.75x) | 44.3 ms (0.97x) |
| TypeScript (WASM) | 87.7 ms (0.95x) | 98.2 ms (1.29x) | 68.6 ms (0.62x) | 31.9 ms (0.70x) |

<BenchmarkChart scenario="beatmapset-582089" io />

### Optimization features

Measured on [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567) with `Optimize.optimizeOsb`; each row enables one option (or the combined `all` set). Command counts come from the optimizer stats, sizes are the UTF-8 `.osb` bytes before and after.

| Pass                                                       | Commands                     | Size                          | Rust (in-process) | C++            | C#             | Java           | Go             | Python         | TypeScript (WASM) |
| ---------------------------------------------------------- | ---------------------------- | ----------------------------- | ----------------- | -------------- | -------------- | -------------- | -------------- | -------------- | ----------------- |
| `removeRedundant`: Remove zero-duration no-op commands     | 187,977 -> 183,242 (-2.5%)   | 7.75 MB -> 7.55 MB (-2.5%)    | 673 ms            | 753 ms (1.12x) | 669 ms (0.99x) | 874 ms (1.30x) | 695 ms (1.03x) | 552 ms (0.82x) | 711 ms (1.06x)    |
| `deduplicate`: Remove duplicate commands                   | 187,977 -> 187,683 (-0.2%)   | 7.75 MB -> 7.72 MB (-0.4%)    | 555 ms            | 619 ms (1.11x) | 586 ms (1.06x) | 849 ms (1.53x) | 656 ms (1.18x) | 581 ms (1.05x) | 734 ms (1.32x)    |
| `mergeAdjacent`: Merge continuous commands                 | 187,977 -> 39,649 (-78.9%)   | 7.75 MB -> 1.55 MB (-80.0%)   | 293 ms            | 331 ms (1.13x) | 311 ms (1.06x) | 523 ms (1.78x) | 311 ms (1.06x) | 288 ms (0.98x) | 423 ms (1.44x)    |
| `deduplicateSprites`: Remove duplicate sprites             | 187,977 -> 187,977 (0.0%)    | 7.75 MB -> 7.73 MB (-0.3%)    | 1.12 s            | 1.19 s (1.07x) | 1.15 s (1.03x) | 1.39 s (1.24x) | 1.25 s (1.12x) | 1.07 s (0.95x) | 1.60 s (1.43x)    |
| `removeInvisibleSprites`: Remove never-drawn sprites       | 187,977 -> 187,977 (0.0%)    | 7.75 MB -> 7.73 MB (-0.3%)    | 546 ms            | 620 ms (1.14x) | 584 ms (1.07x) | 864 ms (1.58x) | 667 ms (1.22x) | 562 ms (1.03x) | 751 ms (1.37x)    |
| `flattenLoops`: Expand loop groups                         | 199,152 -> 199,152 (0.0%)    | 7.75 MB -> 8.01 MB (+3.4%)    | 545 ms            | 644 ms (1.18x) | 582 ms (1.07x) | 864 ms (1.59x) | 689 ms (1.26x) | 562 ms (1.03x) | 730 ms (1.34x)    |
| `flattenTriggers`: Expand trigger groups                   | 187,977 -> 187,977 (0.0%)    | 7.75 MB -> 7.73 MB (-0.3%)    | 536 ms            | 609 ms (1.14x) | 577 ms (1.08x) | 888 ms (1.66x) | 668 ms (1.25x) | 553 ms (1.03x) | 717 ms (1.34x)    |
| `splitThreshold`: Split commands longer than 1000 ms       | 187,977 -> 803,743 (+327.6%) | 7.75 MB -> 50.62 MB (+553.4%) | 1.98 s            | 2.20 s (1.11x) | 2.27 s (1.15x) | 2.96 s (1.49x) | 3.02 s (1.53x) | 2.01 s (1.02x) | 2.24 s (1.13x)    |
| `sortSprites`: Sort sprites by earliest command            | 187,977 -> 187,977 (0.0%)    | 7.75 MB -> 7.73 MB (-0.3%)    | 563 ms            | 634 ms (1.13x) | 608 ms (1.08x) | 882 ms (1.57x) | 678 ms (1.20x) | 572 ms (1.02x) | 741 ms (1.31x)    |
| `all`: Combine the shrinking passes (except split/flatten) | 187,977 -> 35,012 (-81.4%)   | 7.75 MB -> 1.35 MB (-82.6%)   | 831 ms            | 875 ms (1.05x) | 836 ms (1.01x) | 1.02 s (1.23x) | 853 ms (1.03x) | 799 ms (0.96x) | 1.28 s (1.54x)    |

<OptimizationChart />

<OptimizationChart mode="time" />

### Overall comparison

Median of each SDK's per-dataset time for every operation over the 7 completed scenarios, with each median shown as a speedup relative to the slowest SDK in its column (1.00x = slowest; higher is faster). The **overall** figure is the median of an SDK's column speedups (higher wins), and the top three are marked with gold, silver and bronze crowns.

| #   | SDK                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export          | Video / frame  | Video / second  | Overall   |
| --- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------ | ------------------------- | ---------------------- | --------------- | -------------- | --------------- | --------- |
| 1   | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Overall winner" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-gold" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#fff3a3"/><stop offset="0.55" stop-color="#f7c948"/><stop offset="1" stop-color="#d99a16"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-gold)" stroke="#a16207" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#fff7cc" stroke="#a16207" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#fff7cc" stroke="#a16207" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#fff7cc" stroke="#a16207" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#b7791f"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#fde68a" opacity="0.7"/></svg> **C#**    | 235 ms (2.65x)     | 1.32 s (1.00x)            | 607 ms (1.27x)         | 3.85 s (8.98x)  | 285 ms (4.81x) | 6.85 s (4.81x)  | **3.73x** |
| 2   | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Second place" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-silver" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#ffffff"/><stop offset="0.55" stop-color="#cbd5e1"/><stop offset="1" stop-color="#94a3b8"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-silver)" stroke="#475569" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#f8fafc" stroke="#475569" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#f8fafc" stroke="#475569" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#f8fafc" stroke="#475569" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#64748b"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#f1f5f9" opacity="0.7"/></svg> **C++** | 262 ms (2.37x)     | 675 ms (1.96x)            | 643 ms (1.20x)         | 1.68 s (20.59x) | 538 ms (2.55x) | 12.90 s (2.55x) | 2.46x     |
| 3   | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Third place" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-bronze" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#fcd9b6"/><stop offset="0.55" stop-color="#cd7f32"/><stop offset="1" stop-color="#92400e"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-bronze)" stroke="#78350f" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#fff7ed" stroke="#78350f" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#fff7ed" stroke="#78350f" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#fff7ed" stroke="#78350f" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#92400e"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#fed7aa" opacity="0.7"/></svg> **Go**   | 205 ms (3.03x)     | 976 ms (1.35x)            | 679 ms (1.13x)         | 2.54 s (13.58x) | 585 ms (2.35x) | 14.03 s (2.35x) | 2.35x     |
| 4   | Java                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | 288 ms (2.16x)     | 999 ms (1.32x)            | 753 ms (1.02x)         | 3.77 s (9.16x)  | 570 ms (2.41x) | 13.68 s (2.41x) | 2.28x     |
| 5   | Rust (in-process)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | 212 ms (2.94x)     | 665 ms (1.99x)            | 545 ms (1.41x)         | 2.06 s (16.81x) | 612 ms (2.24x) | 14.68 s (2.24x) | 2.24x     |
| 6   | Python                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | 212 ms (2.93x)     | 975 ms (1.36x)            | 543 ms (1.42x)         | 34.55 s (1.00x) | 623 ms (2.20x) | 14.96 s (2.20x) | 1.81x     |
| 7   | TypeScript (WASM)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | 622 ms (1.00x)     | 1.32 s (1.00x)            | 768 ms (1.00x)         | 4.72 s (7.31x)  | 1.37 s (1.00x) | 32.91 s (1.00x) | 1.00x     |

<OverallChart />

<!-- bench:end -->

<!-- media-bench:start -->

### Media export clips (preview-time start, gameplay + autopilot cursor)

Rendered on win32 10.0.19045, AMD Ryzen 7 1800X Eight-Core Processor with the shared `osb_native` library (loaded through the JS SDK's `/native` entry): video 640x360/24 fps (CRF 40, ultrafast), GIF 480x270/12 fps and PNG frames 640x360/2 fps. Gameplay hit objects (including follow points) and a generated autopilot cursor are enabled. Each clip starts at the beatmap's preview time (the request leaves `start` unset; `end = preview + 15s`) and lasts 15 s.

| Storyboard                                                                    | Preview   | Video                  | GIF                   | Frames                 | Retained video                              |
| ----------------------------------------------------------------------------- | --------- | ---------------------- | --------------------- | ---------------------- | ------------------------------------------- |
| SHIKI - Angelic layer (Kurubukko Remix)                                       | 202.300 s | 31784.6 ms (15.000 s)  | 34754.8 ms (15.000 s) | 3309.0 ms (30 frames)  | `artifacts/media-bench/2301567/2301567.mp4` |
| compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1 | 553.443 s | 112967.0 ms (15.000 s) | 80872.7 ms (15.000 s) | 16228.9 ms (30 frames) | `artifacts/media-bench/1777727/1777727.mp4` |
| Endorfin. & Feryquitous - Sincuvate                                           | 111.736 s | 42945.2 ms (15.000 s)  | 40045.0 ms (15.000 s) | 5188.4 ms (30 frames)  | `artifacts/media-bench/1382661/1382661.mp4` |
| Camellia vs Akira Complex - Reality Distortion                                | 258.653 s | 60896.4 ms (15.000 s)  | 54835.8 ms (15.000 s) | 8694.6 ms (30 frames)  | `artifacts/media-bench/582089/582089.mp4`   |

Raw timings and retained artifact paths: `artifacts/media-bench/results.json`.

<!-- media-bench:end -->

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
variables: `OSBTK_BENCH_OSB` (a `.osb` file), `OSBTK_BENCH_BEATMAP` (the `.osu`
beatmap model used for preview-time start/audio timing), `OSBTK_BENCH_SPRITES`,
`OSBTK_BENCH_COMMANDS`, `OSBTK_BENCH_RUNS`, `OSBTK_BENCH_WARMUPS`,
`OSBTK_BENCH_VERSION_CALLS`, `OSBTK_BENCH_VIDEO_WIDTH`,
`OSBTK_BENCH_VIDEO_HEIGHT`, `OSBTK_BENCH_VIDEO_FPS`,
`OSBTK_BENCH_VIDEO_SECONDS`, `OSBTK_BENCH_PIPELINE` (build the export model with
the Angelic Layer pipeline) and `OSBTK_BENCH_OPTIMIZE` (also time every
optimization pass).

Media clips (video/GIF/frames at the preview time, retained under
`artifacts/media-bench/`, local only and never run by CI):

```sh
yarn bench:media --write
yarn bench:media --only 2301567,582089 --seconds 15 --runs 1
```

`yarn bench` is the exception: it explicitly builds the release native library
first so timings reflect optimized code. An SDK whose toolchain is missing is
skipped. The TypeScript benchmark needs a release WASM package for meaningful
numbers (`yarn workspace @tochii/osb-sdk-wasm build:wasm:release`); ordinary
development builds of the WASM package default to debug.
