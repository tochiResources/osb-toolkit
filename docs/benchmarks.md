# Benchmarks

Every SDK calls the same Rust engine. The SDKs differ in how a call reaches it:

- **Rust** links the engine in-process, so it is the baseline.
- **C#, Java, Go, Python and C++** load the native `osb_native` library and send
  each call across its C ABI as binary wire frames, decoding typed results
  directly into their own models.
- **TypeScript** runs the engine as WebAssembly (`@tochii/osb-sdk-wasm`) and
  exchanges the same binary wire frames.

Each SDK's benchmark example (under
[`examples/`](https://github.com/tochiResources/osb-toolkit/tree/dev/examples),
in each SDK's `benchmark/` folder) times the same calls on the same input:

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
- **Media export clips (retained outputs):**
  [`scripts/bench-media.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/scripts/bench-media.ts)
  uses the native Rust SDK to export a 15-second clip starting at the beatmap preview
  time to video, animated GIF and PNG frames for every real storyboard fixture
  with visible hit objects, follow points and a generated autopilot cursor,
  keeps the outputs under [`artifacts/media-bench/<id>/`](https://github.com/tochiResources/osb-toolkit/tree/dev/artifacts/media-bench) (plus `report.md`), and
  records timings in the media section below and in
  [`artifacts/media-bench/results.json`](https://github.com/tochiResources/osb-toolkit/blob/dev/artifacts/media-bench/results.json). Run it locally with
  `yarn bench:media`; `yarn bench:media --full --write` also renders each
  storyboard's full-length video and updates the media section of this page
  (`--full` alone keeps the full videos; `--seconds`, `--runs` and
  `--only <ids>` override the clip settings). It is not run by CI.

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
    above and in
    [`fixtures/storyboards/index.json`](https://github.com/tochiResources/osb-toolkit/blob/dev/fixtures/storyboards/index.json);
    they are used here only to measure the toolkit.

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

Snapshot options: default timed runs, 1 warm-up, 10,000 version calls, full-length video.

### Per-call transport

`Engine.version`, the smallest call, averaged over each timed run.

| SDK               | `Engine.version` per call |
| ----------------- | ------------------------- |
| Rust (in-process) | 3.79 µs                   |
| C++               | 0.19 µs                   |
| C#                | 7.13 µs                   |
| Java              | 13.42 µs                  |
| Go                | 18.92 µs                  |
| Python            | 2.65 µs                   |
| TypeScript (WASM) | 15.83 µs                  |

<BenchmarkChart transport />

### Generated `small`: 1,000 sprites × 10 commands

10,000 commands, 0.3 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export          | Video / frame  | Video / second |
| ----------------- | ------------------ | ------------------------- | ---------------------- | --------------- | -------------- | -------------- |
| Rust (in-process) | 7.2 ms             | 8.6 ms                    | 20.0 ms                | 95.1 ms         | 4.4 ms         | 106 ms         |
| C++               | 8.5 ms (1.18x)     | 9.8 ms (1.14x)            | 21.0 ms (1.05x)        | 90.3 ms (0.95x) | 4.3 ms (0.98x) | 104 ms (0.98x) |
| C#                | 7.0 ms (0.97x)     | 9.4 ms (1.09x)            | 20.9 ms (1.04x)        | 375 ms (3.94x)  | 4.4 ms (1.01x) | 107 ms (1.01x) |
| Java              | 6.9 ms (0.96x)     | 8.4 ms (0.98x)            | 23.2 ms (1.16x)        | 160 ms (1.68x)  | 4.5 ms (1.02x) | 108 ms (1.02x) |
| Go                | 6.8 ms (0.94x)     | 8.1 ms (0.94x)            | 24.4 ms (1.22x)        | 99.0 ms (1.04x) | 4.5 ms (1.01x) | 107 ms (1.01x) |
| Python            | 5.0 ms (0.69x)     | 6.3 ms (0.73x)            | 14.5 ms (0.72x)        | 293 ms (3.08x)  | 4.3 ms (0.98x) | 103 ms (0.98x) |
| TypeScript (WASM) | 7.8 ms (1.08x)     | 9.2 ms (1.07x)            | 16.4 ms (0.82x)        | 44.4 ms (0.47x) | 5.2 ms (1.19x) | 125 ms (1.19x) |

<BenchmarkChart scenario="small" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write   | Native read     | Memory write    | Memory read     |
| ----------------- | -------------- | --------------- | --------------- | --------------- |
| Rust (in-process) | 7.5 ms         | 0.2 ms          | 0.2 ms          | 0.1 ms          |
| C++               | 8.1 ms (1.08x) | 1.3 ms (6.50x)  | 2.5 ms (12.50x) | 1.2 ms (12.00x) |
| C#                | 8.0 ms (1.07x) | 1.9 ms (9.50x)  | 2.2 ms (11.00x) | 1.9 ms (19.00x) |
| Java              | 6.5 ms (0.87x) | 4.8 ms (24.00x) | 5.8 ms (29.00x) | 4.2 ms (42.00x) |
| Go                | 8.0 ms (1.07x) | 6.8 ms (34.00x) | 6.7 ms (33.50x) | 6.0 ms (60.00x) |
| Python            | 0.8 ms (0.11x) | 0.3 ms (1.50x)  | 0.4 ms (2.00x)  | 0.2 ms (2.00x)  |
| TypeScript (WASM) | 7.8 ms (1.04x) | 0.8 ms (4.00x)  | 2.0 ms (10.00x) | 0.5 ms (5.00x)  |

<BenchmarkChart scenario="small" io />

### Generated `medium`: 4,000 sprites × 24 commands

96,000 commands, 2.4 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export         | Video / frame  | Video / second  |
| ----------------- | ------------------ | ------------------------- | ---------------------- | -------------- | -------------- | --------------- |
| Rust (in-process) | 51.5 ms            | 61.6 ms                   | 141 ms                 | 777 ms         | 3.5 ms         | 83.5 ms         |
| C++               | 68.2 ms (1.32x)    | 78.6 ms (1.28x)           | 175 ms (1.24x)         | 758 ms (0.98x) | 3.6 ms (1.03x) | 86.5 ms (1.04x) |
| C#                | 55.9 ms (1.09x)    | 66.1 ms (1.07x)           | 164 ms (1.16x)         | 3.24 s (4.18x) | 3.6 ms (1.03x) | 85.6 ms (1.02x) |
| Java              | 71.7 ms (1.39x)    | 84.6 ms (1.37x)           | 198 ms (1.40x)         | 1.27 s (1.64x) | 3.6 ms (1.04x) | 87.0 ms (1.04x) |
| Go                | 52.1 ms (1.01x)    | 65.0 ms (1.06x)           | 195 ms (1.39x)         | 759 ms (0.98x) | 3.6 ms (1.04x) | 86.7 ms (1.04x) |
| Python            | 46.2 ms (0.90x)    | 55.9 ms (0.91x)           | 139 ms (0.98x)         | 2.53 s (3.26x) | 3.5 ms (1.01x) | 84.6 ms (1.01x) |
| TypeScript (WASM) | 65.0 ms (1.26x)    | 81.0 ms (1.31x)           | 155 ms (1.10x)         | 392 ms (0.50x) | 7.6 ms (2.17x) | 181 ms (2.17x)  |

<BenchmarkChart scenario="medium" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read      | Memory write    | Memory read      |
| ----------------- | --------------- | ---------------- | --------------- | ---------------- |
| Rust (in-process) | 8.4 ms          | 3.4 ms           | 7.3 ms          | 3.3 ms           |
| C++               | 39.7 ms (4.73x) | 16.9 ms (4.97x)  | 36.5 ms (5.00x) | 16.2 ms (4.91x)  |
| C#                | 27.1 ms (3.23x) | 16.5 ms (4.85x)  | 24.0 ms (3.29x) | 18.0 ms (5.45x)  |
| Java              | 44.6 ms (5.31x) | 28.7 ms (8.44x)  | 42.6 ms (5.84x) | 28.2 ms (8.55x)  |
| Go                | 52.0 ms (6.19x) | 48.2 ms (14.18x) | 50.0 ms (6.85x) | 47.0 ms (14.24x) |
| Python            | 10.8 ms (1.29x) | 5.6 ms (1.65x)   | 10.0 ms (1.37x) | 5.5 ms (1.67x)   |
| TypeScript (WASM) | 15.6 ms (1.86x) | 4.7 ms (1.38x)   | 14.2 ms (1.95x) | 3.6 ms (1.09x)   |

<BenchmarkChart scenario="medium" io />

### Generated `large`: 20,000 sprites × 50 commands

1,000,000 commands, 25.3 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export          | Video / frame   | Video / second |
| ----------------- | ------------------ | ------------------------- | ---------------------- | --------------- | --------------- | -------------- |
| Rust (in-process) | 506 ms             | 600 ms                    | 1.40 s                 | 14.04 s         | 15.7 ms         | 377 ms         |
| C++               | 688 ms (1.36x)     | 781 ms (1.30x)            | 1.71 s (1.22x)         | 8.27 s (0.59x)  | 15.2 ms (0.97x) | 365 ms (0.97x) |
| C#                | 578 ms (1.14x)     | 645 ms (1.08x)            | 1.72 s (1.23x)         | 28.38 s (2.02x) | 15.1 ms (0.96x) | 361 ms (0.96x) |
| Java              | 630 ms (1.25x)     | 794 ms (1.32x)            | 1.91 s (1.37x)         | 19.62 s (1.40x) | 15.1 ms (0.96x) | 362 ms (0.96x) |
| Go                | 509 ms (1.01x)     | 595 ms (0.99x)            | 1.82 s (1.30x)         | 7.24 s (0.52x)  | 15.2 ms (0.97x) | 364 ms (0.97x) |
| Python            | 546 ms (1.08x)     | 637 ms (1.06x)            | 1.48 s (1.06x)         | 25.22 s (1.80x) | 15.1 ms (0.96x) | 362 ms (0.96x) |
| TypeScript (WASM) | 655 ms (1.29x)     | 784 ms (1.31x)            | 1.48 s (1.06x)         | 4.17 s (0.30x)  | 23.5 ms (1.50x) | 564 ms (1.50x) |

<BenchmarkChart scenario="large" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write   | Native read     | Memory write   | Memory read     |
| ----------------- | -------------- | --------------- | -------------- | --------------- |
| Rust (in-process) | 113 ms         | 49.8 ms         | 94.4 ms        | 41.0 ms         |
| C++               | 446 ms (3.96x) | 186 ms (3.74x)  | 420 ms (4.45x) | 179 ms (4.36x)  |
| C#                | 396 ms (3.51x) | 156 ms (3.14x)  | 363 ms (3.85x) | 159 ms (3.89x)  |
| Java              | 529 ms (4.70x) | 338 ms (6.78x)  | 493 ms (5.23x) | 336 ms (8.20x)  |
| Go                | 546 ms (4.84x) | 493 ms (9.89x)  | 521 ms (5.52x) | 483 ms (11.78x) |
| Python            | 136 ms (1.20x) | 63.1 ms (1.27x) | 113 ms (1.19x) | 54.0 ms (1.32x) |
| TypeScript (WASM) | 198 ms (1.76x) | 52.7 ms (1.06x) | 170 ms (1.80x) | 43.8 ms (1.07x) |

<BenchmarkChart scenario="large" io />

### [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567)

188,875 commands, 7.7 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export         | Video / frame   | Video / second |
| ----------------- | ------------------ | ------------------------- | ---------------------- | -------------- | --------------- | -------------- |
| Rust (in-process) | 128 ms             | 239 ms                    | 399 ms                 | 1.55 s         | 7.7 ms          | 184 ms         |
| C++               | 170 ms (1.33x)     | 289 ms (1.21x)            | 495 ms (1.24x)         | 1.63 s (1.05x) | 7.6 ms (1.00x)  | 183 ms (1.00x) |
| C#                | 140 ms (1.09x)     | 560 ms (2.34x)            | 461 ms (1.16x)         | 3.46 s (2.23x) | 7.5 ms (0.98x)  | 181 ms (0.98x) |
| Java              | 169 ms (1.32x)     | 414 ms (1.73x)            | 543 ms (1.36x)         | 3.16 s (2.03x) | 7.6 ms (1.00x)  | 183 ms (1.00x) |
| Go                | 125 ms (0.97x)     | 502 ms (2.10x)            | 536 ms (1.35x)         | 1.94 s (1.25x) | 7.7 ms (1.00x)  | 184 ms (1.00x) |
| Python            | 122 ms (0.95x)     | 437 ms (1.83x)            | 407 ms (1.02x)         | 1.96 s (1.26x) | 7.6 ms (0.99x)  | 182 ms (0.99x) |
| TypeScript (WASM) | 200 ms (1.56x)     | 254 ms (1.06x)            | 421 ms (1.06x)         | 930 ms (0.60x) | 43.0 ms (5.61x) | 1.03 s (5.61x) |

<BenchmarkChart scenario="beatmapset-2301567" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read     | Memory write    | Memory read     |
| ----------------- | --------------- | --------------- | --------------- | --------------- |
| Rust (in-process) | 132 ms          | 11.9 ms         | 20.3 ms         | 9.9 ms          |
| C++               | 135 ms (1.03x)  | 54.4 ms (4.57x) | 127 ms (6.24x)  | 52.6 ms (5.31x) |
| C#                | 133 ms (1.01x)  | 74.3 ms (6.24x) | 77.1 ms (3.80x) | 72.5 ms (7.32x) |
| Java              | 173 ms (1.32x)  | 128 ms (10.71x) | 173 ms (8.51x)  | 123 ms (12.39x) |
| Go                | 164 ms (1.25x)  | 155 ms (13.00x) | 161 ms (7.93x)  | 154 ms (15.58x) |
| Python            | 37.1 ms (0.28x) | 18.8 ms (1.58x) | 32.7 ms (1.61x) | 17.1 ms (1.73x) |
| TypeScript (WASM) | 131 ms (1.00x)  | 16.6 ms (1.39x) | 43.8 ms (2.16x) | 10.7 ms (1.08x) |

<BenchmarkChart scenario="beatmapset-2301567" io />

### [compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1](https://osu.ppy.sh/beatmapsets/1777727)

112,036 commands, 4.2 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export         | Video / frame   | Video / second |
| ----------------- | ------------------ | ------------------------- | ---------------------- | -------------- | --------------- | -------------- |
| Rust (in-process) | 82.5 ms            | 188 ms                    | 237 ms                 | 943 ms         | 7.0 ms          | 169 ms         |
| C++               | 111 ms (1.34x)     | 219 ms (1.16x)            | 293 ms (1.24x)         | 960 ms (1.02x) | 6.9 ms (0.98x)  | 166 ms (0.98x) |
| C#                | 89.6 ms (1.09x)    | 471 ms (2.51x)            | 274 ms (1.16x)         | 3.59 s (3.81x) | 7.0 ms (0.99x)  | 167 ms (0.99x) |
| Java              | 114 ms (1.38x)     | 297 ms (1.58x)            | 342 ms (1.44x)         | 1.80 s (1.90x) | 6.9 ms (0.98x)  | 166 ms (0.98x) |
| Go                | 84.4 ms (1.02x)    | 436 ms (2.32x)            | 321 ms (1.35x)         | 1.01 s (1.07x) | 6.9 ms (0.98x)  | 166 ms (0.98x) |
| Python            | 78.5 ms (0.95x)    | 391 ms (2.08x)            | 245 ms (1.03x)         | 2.91 s (3.09x) | 6.9 ms (0.98x)  | 165 ms (0.98x) |
| TypeScript (WASM) | 93.6 ms (1.13x)    | 184 ms (0.98x)            | 269 ms (1.14x)         | 504 ms (0.54x) | 40.3 ms (5.71x) | 967 ms (5.72x) |

<BenchmarkChart scenario="beatmapset-1777727" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read      | Memory write    | Memory read      |
| ----------------- | --------------- | ---------------- | --------------- | ---------------- |
| Rust (in-process) | 275 ms          | 6.9 ms           | 11.5 ms         | 5.8 ms           |
| C++               | 277 ms (1.01x)  | 28.3 ms (4.10x)  | 67.2 ms (5.84x) | 27.5 ms (4.74x)  |
| C#                | 277 ms (1.00x)  | 44.5 ms (6.45x)  | 52.9 ms (4.60x) | 41.9 ms (7.22x)  |
| Java              | 81.4 ms (0.30x) | 56.5 ms (8.19x)  | 80.4 ms (6.99x) | 53.9 ms (9.29x)  |
| Go                | 268 ms (0.97x)  | 92.0 ms (13.33x) | 90.0 ms (7.83x) | 89.5 ms (15.43x) |
| Python            | 19.1 ms (0.07x) | 9.7 ms (1.41x)   | 16.6 ms (1.44x) | 8.8 ms (1.52x)   |
| TypeScript (WASM) | 275 ms (1.00x)  | 8.7 ms (1.26x)   | 26.4 ms (2.30x) | 6.1 ms (1.05x)   |

<BenchmarkChart scenario="beatmapset-1777727" io />

### [Endorfin. & Feryquitous - Sincuvate](https://osu.ppy.sh/beatmapsets/1382661)

217,725 commands, 7.6 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export         | Video / frame   | Video / second |
| ----------------- | ------------------ | ------------------------- | ---------------------- | -------------- | --------------- | -------------- |
| Rust (in-process) | 135 ms             | 255 ms                    | 431 ms                 | 1.81 s         | 7.4 ms          | 178 ms         |
| C++               | 187 ms (1.38x)     | 310 ms (1.22x)            | 526 ms (1.22x)         | 1.83 s (1.01x) | 7.5 ms (1.01x)  | 180 ms (1.01x) |
| C#                | 150 ms (1.11x)     | 601 ms (2.36x)            | 497 ms (1.15x)         | 7.31 s (4.04x) | 7.8 ms (1.06x)  | 188 ms (1.06x) |
| Java              | 195 ms (1.44x)     | 396 ms (1.55x)            | 605 ms (1.40x)         | 3.87 s (2.14x) | 7.7 ms (1.03x)  | 184 ms (1.03x) |
| Go                | 147 ms (1.09x)     | 562 ms (2.21x)            | 577 ms (1.34x)         | 1.83 s (1.01x) | 7.5 ms (1.01x)  | 180 ms (1.01x) |
| Python            | 138 ms (1.02x)     | 474 ms (1.86x)            | 435 ms (1.01x)         | 5.70 s (3.15x) | 7.5 ms (1.01x)  | 179 ms (1.01x) |
| TypeScript (WASM) | 170 ms (1.26x)     | 273 ms (1.07x)            | 464 ms (1.08x)         | 975 ms (0.54x) | 31.6 ms (4.25x) | 757 ms (4.24x) |

<BenchmarkChart scenario="beatmapset-1382661" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read     | Memory write    | Memory read     |
| ----------------- | --------------- | --------------- | --------------- | --------------- |
| Rust (in-process) | 152 ms          | 11.6 ms         | 20.7 ms         | 9.6 ms          |
| C++               | 153 ms (1.01x)  | 56.3 ms (4.85x) | 134 ms (6.47x)  | 55.3 ms (5.76x) |
| C#                | 153 ms (1.01x)  | 54.8 ms (4.72x) | 95.1 ms (4.59x) | 92.1 ms (9.59x) |
| Java              | 224 ms (1.48x)  | 151 ms (13.05x) | 194 ms (9.35x)  | 136 ms (14.17x) |
| Go                | 174 ms (1.15x)  | 163 ms (14.03x) | 164 ms (7.91x)  | 161 ms (16.73x) |
| Python            | 32.6 ms (0.21x) | 17.6 ms (1.52x) | 31.8 ms (1.54x) | 17.1 ms (1.78x) |
| TypeScript (WASM) | 152 ms (1.00x)  | 15.7 ms (1.35x) | 43.5 ms (2.10x) | 11.4 ms (1.19x) |

<BenchmarkChart scenario="beatmapset-1382661" io />

### [Camellia vs Akira Complex - Reality Distortion](https://osu.ppy.sh/beatmapsets/582089)

491,311 commands, 20.7 MB.

| SDK               | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export          | Video / frame   | Video / second |
| ----------------- | ------------------ | ------------------------- | ---------------------- | --------------- | --------------- | -------------- |
| Rust (in-process) | 610 ms             | 1.03 s                    | 1.53 s                 | 6.31 s          | 18.8 ms         | 452 ms         |
| C++               | 746 ms (1.22x)     | 1.17 s (1.14x)            | 1.79 s (1.17x)         | 5.52 s (0.88x)  | 18.6 ms (0.99x) | 446 ms (0.99x) |
| C#                | 640 ms (1.05x)     | 2.17 s (2.11x)            | 1.70 s (1.11x)         | 21.84 s (3.46x) | 18.7 ms (0.99x) | 448 ms (0.99x) |
| Java              | 736 ms (1.21x)     | 1.46 s (1.42x)            | 2.02 s (1.32x)         | 11.77 s (1.86x) | 18.6 ms (0.99x) | 448 ms (0.99x) |
| Go                | 613 ms (1.01x)     | 1.96 s (1.90x)            | 1.89 s (1.23x)         | 5.26 s (0.83x)  | 18.5 ms (0.98x) | 444 ms (0.98x) |
| Python            | 605 ms (0.99x)     | 2.05 s (1.99x)            | 1.52 s (0.99x)         | 15.51 s (2.46x) | 18.5 ms (0.98x) | 445 ms (0.98x) |
| TypeScript (WASM) | 624 ms (1.02x)     | 990 ms (0.96x)            | 1.54 s (1.00x)         | 3.01 s (0.48x)  | 28.9 ms (1.54x) | 694 ms (1.54x) |

<BenchmarkChart scenario="beatmapset-582089" />

**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):

| SDK               | Native write    | Native read     | Memory write    | Memory read     |
| ----------------- | --------------- | --------------- | --------------- | --------------- |
| Rust (in-process) | 94.5 ms         | 34.8 ms         | 72.1 ms         | 32.0 ms         |
| C++               | 361 ms (3.82x)  | 153 ms (4.40x)  | 348 ms (4.82x)  | 150 ms (4.69x)  |
| C#                | 255 ms (2.70x)  | 205 ms (5.88x)  | 244 ms (3.38x)  | 193 ms (6.03x)  |
| Java              | 489 ms (5.18x)  | 331 ms (9.50x)  | 467 ms (6.47x)  | 336 ms (10.51x) |
| Go                | 437 ms (4.62x)  | 407 ms (11.69x) | 419 ms (5.82x)  | 403 ms (12.59x) |
| Python            | 81.7 ms (0.86x) | 37.5 ms (1.08x) | 64.0 ms (0.89x) | 33.6 ms (1.05x) |
| TypeScript (WASM) | 335 ms (3.54x)  | 43.1 ms (1.24x) | 308 ms (4.28x)  | 32.4 ms (1.01x) |

<BenchmarkChart scenario="beatmapset-582089" io />

### Optimization features

Measured on [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567) with `Optimize.optimizeOsb`; each row enables one option (or the combined `all` set). Command counts come from the optimizer stats, sizes are the UTF-8 `.osb` bytes before and after.

| Pass                                                       | Commands                     | Size                          | Rust (in-process) | C++            | C#             | Java           | Go             | Python         | TypeScript (WASM) |
| ---------------------------------------------------------- | ---------------------------- | ----------------------------- | ----------------- | -------------- | -------------- | -------------- | -------------- | -------------- | ----------------- |
| `removeRedundant`: Remove zero-duration no-op commands     | 187,977 -> 183,242 (-2.5%)   | 7.75 MB -> 7.46 MB (-3.7%)    | 364 ms            | 464 ms (1.28x) | 419 ms (1.15x) | 511 ms (1.40x) | 503 ms (1.38x) | 383 ms (1.05x) | 391 ms (1.08x)    |
| `deduplicate`: Remove duplicate commands                   | 187,977 -> 187,683 (-0.2%)   | 7.75 MB -> 7.55 MB (-2.5%)    | 374 ms            | 477 ms (1.28x) | 429 ms (1.15x) | 526 ms (1.41x) | 513 ms (1.37x) | 399 ms (1.07x) | 411 ms (1.10x)    |
| `mergeAdjacent`: Merge continuous commands                 | 187,977 -> 39,649 (-78.9%)   | 7.75 MB -> 1.41 MB (-81.8%)   | 180 ms            | 239 ms (1.33x) | 193 ms (1.08x) | 241 ms (1.34x) | 206 ms (1.15x) | 187 ms (1.04x) | 210 ms (1.17x)    |
| `deduplicateSprites`: Remove duplicate sprites             | 187,977 -> 187,977 (0.0%)    | 7.75 MB -> 7.56 MB (-2.5%)    | 985 ms            | 1.02 s (1.04x) | 960 ms (0.97x) | 1.10 s (1.12x) | 1.05 s (1.07x) | 967 ms (0.98x) | 969 ms (0.98x)    |
| `removeInvisibleSprites`: Remove never-drawn sprites       | 187,977 -> 187,977 (0.0%)    | 7.75 MB -> 7.56 MB (-2.5%)    | 377 ms            | 480 ms (1.27x) | 429 ms (1.14x) | 517 ms (1.37x) | 523 ms (1.39x) | 398 ms (1.06x) | 406 ms (1.08x)    |
| `flattenLoops`: Expand loop groups                         | 199,152 -> 199,152 (0.0%)    | 7.75 MB -> 7.84 MB (+1.2%)    | 381 ms            | 489 ms (1.28x) | 434 ms (1.14x) | 537 ms (1.41x) | 585 ms (1.54x) | 400 ms (1.05x) | 404 ms (1.06x)    |
| `flattenTriggers`: Expand trigger groups                   | 187,977 -> 187,977 (0.0%)    | 7.75 MB -> 7.56 MB (-2.5%)    | 369 ms            | 465 ms (1.26x) | 419 ms (1.13x) | 518 ms (1.40x) | 502 ms (1.36x) | 391 ms (1.06x) | 397 ms (1.07x)    |
| `splitThreshold`: Split commands longer than 1000 ms       | 187,977 -> 803,743 (+327.6%) | 7.75 MB -> 49.52 MB (+539.2%) | 1.38 s            | 1.70 s (1.23x) | 1.71 s (1.24x) | 2.10 s (1.52x) | 2.40 s (1.73x) | 1.46 s (1.06x) | 1.34 s (0.97x)    |
| `sortSprites`: Sort sprites by earliest command            | 187,977 -> 187,977 (0.0%)    | 7.75 MB -> 7.56 MB (-2.5%)    | 393 ms            | 482 ms (1.23x) | 454 ms (1.16x) | 525 ms (1.33x) | 515 ms (1.31x) | 404 ms (1.03x) | 421 ms (1.07x)    |
| `all`: Combine the shrinking passes (except split/flatten) | 187,977 -> 35,012 (-81.4%)   | 7.75 MB -> 1.28 MB (-83.5%)   | 746 ms            | 783 ms (1.05x) | 722 ms (0.97x) | 799 ms (1.07x) | 747 ms (1.00x) | 746 ms (1.00x) | 776 ms (1.04x)    |

<OptimizationChart />

<OptimizationChart mode="time" />

### Overall comparison

Median of each SDK's per-dataset time for every operation over the 7 completed scenarios, with each median shown as a speedup relative to the slowest SDK in its column (1.00x = slowest; higher is faster). The **overall** figure is the median of an SDK's column speedups (higher wins), and the top three are marked with gold, silver and bronze crowns.

| #   | SDK                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export         | Video / frame   | Video / second | Overall   |
| --- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------ | ------------------------- | ---------------------- | -------------- | --------------- | -------------- | --------- |
| 1   | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Overall winner" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-gold" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#fff3a3"/><stop offset="0.55" stop-color="#f7c948"/><stop offset="1" stop-color="#d99a16"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-gold)" stroke="#a16207" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#fff7cc" stroke="#a16207" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#fff7cc" stroke="#a16207" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#fff7cc" stroke="#a16207" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#b7791f"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#fde68a" opacity="0.7"/></svg> **Rust (in-process)** | 128 ms (1.33x)     | 239 ms (2.34x)            | 399 ms (1.36x)         | 1.55 s (2.31x) | 7.4 ms (3.89x)  | 178 ms (3.89x) | **2.33x** |
| 2   | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Second place" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-silver" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#ffffff"/><stop offset="0.55" stop-color="#cbd5e1"/><stop offset="1" stop-color="#94a3b8"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-silver)" stroke="#475569" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#f8fafc" stroke="#475569" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#f8fafc" stroke="#475569" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#f8fafc" stroke="#475569" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#64748b"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#f1f5f9" opacity="0.7"/></svg> **C++**             | 170 ms (1.00x)     | 289 ms (1.94x)            | 495 ms (1.10x)         | 1.63 s (2.21x) | 7.5 ms (3.85x)  | 180 ms (3.85x) | 2.07x     |
| 3   | <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="Third place" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="osbtk-crown-bronze" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#fcd9b6"/><stop offset="0.55" stop-color="#cd7f32"/><stop offset="1" stop-color="#92400e"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#osbtk-crown-bronze)" stroke="#78350f" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="#fff7ed" stroke="#78350f" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="#fff7ed" stroke="#78350f" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="#fff7ed" stroke="#78350f" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="#92400e"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="#fed7aa" opacity="0.7"/></svg> **Go**               | 125 ms (1.36x)     | 502 ms (1.12x)            | 536 ms (1.01x)         | 1.83 s (1.96x) | 7.5 ms (3.84x)  | 180 ms (3.84x) | 1.66x     |
| 4   | Python                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | 122 ms (1.39x)     | 437 ms (1.28x)            | 407 ms (1.34x)         | 2.91 s (1.23x) | 7.5 ms (3.87x)  | 179 ms (3.87x) | 1.37x     |
| 5   | Java                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | 169 ms (1.00x)     | 396 ms (1.41x)            | 543 ms (1.00x)         | 3.16 s (1.14x) | 7.6 ms (3.79x)  | 183 ms (3.79x) | 1.28x     |
| 6   | C#                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | 140 ms (1.22x)     | 560 ms (1.00x)            | 461 ms (1.18x)         | 3.59 s (1.00x) | 7.5 ms (3.84x)  | 181 ms (3.84x) | 1.20x     |
| 7   | TypeScript (WASM)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | 170 ms (1.00x)     | 254 ms (2.20x)            | 421 ms (1.29x)         | 930 ms (3.86x) | 28.9 ms (1.00x) | 694 ms (1.00x) | 1.15x     |

<OverallChart />

<!-- bench:end -->

<!-- media-bench:start -->

### Media export clips (preview-time start, gameplay + autopilot cursor)

Rendered on win32 10.0.19045, AMD Ryzen 7 1800X Eight-Core Processor with the shared `osb_native` library (loaded through the JS SDK's `/native` entry): video 640x360/24 fps (CRF 40, ultrafast), GIF 480x270/12 fps and PNG frames 640x360/2 fps. Gameplay hit objects (including follow points) and a generated autopilot cursor are enabled. Each clip starts at the beatmap's preview time (the request leaves `start` unset; `end = preview + 15s`) and lasts 15 s. The full video renders the whole storyboard, from 0 s to its end, at the video settings.

| Storyboard                                                                    | Preview   | Video                 | GIF                   | Frames                | Full video               | Retained video                                   |
| ----------------------------------------------------------------------------- | --------- | --------------------- | --------------------- | --------------------- | ------------------------ | ------------------------------------------------ |
| SHIKI - Angelic layer (Kurubukko Remix)                                       | 202.300 s | 10714.9 ms (15.000 s) | 25812.2 ms (15.000 s) | 1286.8 ms (30 frames) | 146403.3 ms (320.792 s)  | [`artifacts/media-bench/2301567/2301567-full.mp4`](https://github.com/tochiResources/osb-toolkit/blob/dev/artifacts/media-bench/2301567/2301567-full.mp4) |
| compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1 | 553.443 s | 18513.9 ms (15.000 s) | 32675.9 ms (15.000 s) | 8747.0 ms (30 frames) | 737652.0 ms (1005.542 s) | [`artifacts/media-bench/1777727/1777727-full.mp4`](https://github.com/tochiResources/osb-toolkit/blob/dev/artifacts/media-bench/1777727/1777727-full.mp4) |
| Endorfin. & Feryquitous - Sincuvate                                           | 111.736 s | 8360.4 ms (15.000 s)  | 22717.3 ms (15.000 s) | 1729.3 ms (30 frames) | 94432.8 ms (213.958 s)   | [`artifacts/media-bench/1382661/1382661-full.mp4`](https://github.com/tochiResources/osb-toolkit/blob/dev/artifacts/media-bench/1382661/1382661-full.mp4) |
| Camellia vs Akira Complex - Reality Distortion                                | 258.653 s | 13566.8 ms (15.000 s) | 23424.1 ms (15.000 s) | 3011.5 ms (30 frames) | 406924.1 ms (642.167 s)  | [`artifacts/media-bench/582089/582089-full.mp4`](https://github.com/tochiResources/osb-toolkit/blob/dev/artifacts/media-bench/582089/582089-full.mp4)   |

Raw timings and retained artifact paths: [`artifacts/media-bench/results.json`](https://github.com/tochiResources/osb-toolkit/blob/dev/artifacts/media-bench/results.json).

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
[`artifacts/media-bench/`](https://github.com/tochiResources/osb-toolkit/tree/dev/artifacts/media-bench), local only and never run by CI):

```sh
yarn bench:media --full --write
yarn bench:media --only 2301567,582089 --seconds 15 --runs 1
```

`yarn bench` is the exception: it explicitly builds the release native library
first so timings reflect optimized code. An SDK whose toolchain is missing is
skipped. The TypeScript benchmark needs a release WASM package for meaningful
numbers (`yarn workspace @tochii/osb-sdk-wasm build:wasm:release`); ordinary
development builds of the WASM package default to debug.
