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
- **`Media.exportStoryboardVideo`:** the scenario's own storyboard (the
  `OSBTK_BENCH_OSB` file or the generated one), full length, at 320×180 and
  24 fps (H.264 `ultrafast`, CRF 40), rendered and encoded by the system
  `ffmpeg` (or WebCodecs/Mediabunny in the browser). Reported per frame and per
  second of video. Full-length video exports are slow, so this benchmark runs
  locally with `yarn bench` and is not part of CI; `OSBTK_BENCH_VIDEO_WIDTH`,
  `OSBTK_BENCH_VIDEO_HEIGHT`, `OSBTK_BENCH_VIDEO_FPS` and
  `OSBTK_BENCH_VIDEO_SECONDS` (a clipped first N seconds, unset for full length)
  override the video settings for quick local checks.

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

## Results

<!-- bench:start -->

Run `yarn bench --write` to fill in this table.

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
