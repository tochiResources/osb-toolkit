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

The scenarios:

- **Generated storyboards** of a set size: `small` (1,000 sprites × 10
  commands), `medium` (4,000 × 24) and `large` (20,000 × 50, a million
  commands).
- **Real storyboards** from osu! beatmap sets (their `.osb` files are not part
  of the repository; `--songs` below reads them from an osu! install):

  | Beatmap set                                                                                                             | Commands | `.osb` size |
  | ----------------------------------------------------------------------------------------------------------------------- | -------- | ----------- |
  | [SHIKI - Angelic layer (Kurubukko Remix)](https://osu.ppy.sh/beatmapsets/2301567)                                       | 188,875  | 7.7 MB      |
  | [compllege / Diverse System / wavforme - Taishi.App.Team//songs_compilation::1](https://osu.ppy.sh/beatmapsets/1777727) | 112,036  | 4.2 MB      |
  | [Endorfin. & Feryquitous - Sincuvate](https://osu.ppy.sh/beatmapsets/1382661)                                           | 217,725  | 7.6 MB      |
  | [Camellia vs Akira Complex - Reality Distortion](https://osu.ppy.sh/beatmapsets/582089)                                 | 491,311  | 20.7 MB     |

  Commands are the indented lines of the `[Events]` section, loops and
  triggers included.

Each figure is the median of the timed runs after a warm-up: 7 runs on the
generated storyboards, 3 on the real ones.

## Results

<!-- bench:start -->

Run `yarn bench --write` to fill in this table.

<!-- bench:end -->

## Running them

From the repository root, with each language's toolchain installed:

```sh
yarn bench                                   # every SDK, the generated scenarios
yarn bench --only rust,csharp                # some SDKs
yarn bench --scenarios medium                # some generated scenarios
yarn bench --sprites 50000 --commands 40     # plus a custom generated scenario
yarn bench --osb path/to/storyboard.osb      # plus any .osb file (repeatable)
yarn bench --songs "<osu!>/Songs"            # plus the beatmap sets above, by ID
yarn bench --songs "<osu!>/Songs" --beatmaps 2301567,582089
yarn bench --runs 5 --warmups 2 --version-calls 50000
yarn bench --write                           # also updates the results above
```

`--songs` (or `OSBTK_SONGS_DIR`) is an osu! `Songs` folder: each beatmap set is
the folder whose name starts with its ID, and its largest `.osb` is used.

Every benchmark also runs on its own with the same settings, as environment
variables: `OSBTK_BENCH_OSB` (a `.osb` file), `OSBTK_BENCH_SPRITES`,
`OSBTK_BENCH_COMMANDS`, `OSBTK_BENCH_RUNS`, `OSBTK_BENCH_WARMUPS` and
`OSBTK_BENCH_VERSION_CALLS`.

`yarn bench` builds the release native library first. An SDK whose toolchain is
missing is skipped. The TypeScript benchmark needs the WASM package
(`yarn workspace @tochii/osb-sdk-wasm build:wasm`).
