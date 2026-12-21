# Third-party notices

osbTK's own code is MIT-licensed (see [LICENSE](LICENSE)). The builds also ship
code from other projects, under the licenses below. Their copyright notices and
license texts are kept in each project's source, linked here; anyone
redistributing osbTK keeps these notices with it.

## SQLite

The native library and the WASM build compile in [SQLite](https://sqlite.org/)
(through `rusqlite`/`libsqlite3-sys` natively and `sqlite-wasm-rs` in WASM).
SQLite is in the [public domain](https://sqlite.org/copyright.html).

## Mediabunny

`@tochii/osb-sdk-wasm` depends on [Mediabunny](https://github.com/Vanilagy/mediabunny)
(Copyright Vanilagy), unmodified, for exporting and probing video in the browser.
Mediabunny is licensed under the [Mozilla Public License 2.0](https://www.mozilla.org/MPL/2.0/):
its source is available from its repository and npm, and MPL-2.0 covers only
Mediabunny's own files, not osbTK's code.

## EffectCraft and craft-libs

After Effects keyframe evaluation in
`crates/osb-runtime/src/after_effects/keyframes/`, the effect/GPU pipeline
ideas in `crates/osb-image-gen/src/ae/` and `crates/osb-gpu/` (Lumetri Color
parameter mapping and GPU compute architecture) reimplement ideas and numeric
behaviour from [EffectCraft](https://github.com/storytold/effectcraft)
(`crates/keyframe`, `crates/geom`, `crates/effects`, `crates/gpu`) and
[craft-libs](https://github.com/storytold/craft-libs) (`crates/aep`), Copyright
(c) 2026 ArtCraft Team and the EffectCraft/craft-libs contributors. Both
projects are dual-licensed under MIT OR Apache-2.0; osbTK uses their MIT terms
and includes no EffectCraft or craft-libs crates.

## FFmpeg

osbTK does not include FFmpeg. The native SDKs (and the JavaScript SDK on
Node) run the `ffmpeg` and `ffprobe` executables already installed on the
user's machine, which keep their own [license](https://ffmpeg.org/legal.html).

## Rust crates

The native library (`osb-native`) and the WASM build (`osb-wasm`) compile in
these crates. The list comes from `cargo tree -e normal,build` for both;
regenerate it when the dependencies change. Where a crate offers a choice of
licenses, osbTK uses it under the MIT option where there is one.

| Crate                                                                                 | Version | License                             |
| ------------------------------------------------------------------------------------- | ------- | ----------------------------------- |
| [`ab_glyph`](https://crates.io/crates/ab_glyph)                                       | 0.2.33  | Apache-2.0                          |
| [`ab_glyph_rasterizer`](https://crates.io/crates/ab_glyph_rasterizer)                 | 0.1.10  | Apache-2.0                          |
| [`adler2`](https://crates.io/crates/adler2)                                           | 2.0.1   | 0BSD OR MIT OR Apache-2.0           |
| [`autocfg`](https://crates.io/crates/autocfg)                                         | 1.5.1   | Apache-2.0 OR MIT                   |
| [`bitflags`](https://crates.io/crates/bitflags)                                       | 2.13.2  | MIT OR Apache-2.0                   |
| [`bumpalo`](https://crates.io/crates/bumpalo)                                         | 3.20.3  | MIT OR Apache-2.0                   |
| [`bytemuck`](https://crates.io/crates/bytemuck)                                       | 1.25.2  | Zlib OR Apache-2.0 OR MIT           |
| [`byteorder-lite`](https://crates.io/crates/byteorder-lite)                           | 0.1.0   | Unlicense OR MIT                    |
| [`cc`](https://crates.io/crates/cc)                                                   | 1.8.0   | MIT OR Apache-2.0                   |
| [`cfg-if`](https://crates.io/crates/cfg-if)                                           | 1.0.5   | MIT OR Apache-2.0                   |
| [`color_quant`](https://crates.io/crates/color_quant)                                 | 1.1.0   | MIT                                 |
| [`constant_time_eq`](https://crates.io/crates/constant_time_eq)                       | 0.6.2   | CC0-1.0 OR MIT-0 OR Apache-2.0      |
| [`crc32fast`](https://crates.io/crates/crc32fast)                                     | 1.5.2   | MIT OR Apache-2.0                   |
| [`crossbeam-deque`](https://crates.io/crates/crossbeam-deque)                         | 0.8.8   | MIT OR Apache-2.0                   |
| [`crossbeam-epoch`](https://crates.io/crates/crossbeam-epoch)                         | 0.9.21  | MIT OR Apache-2.0                   |
| [`crossbeam-utils`](https://crates.io/crates/crossbeam-utils)                         | 0.8.23  | MIT OR Apache-2.0                   |
| [`either`](https://crates.io/crates/either)                                           | 1.19.0  | MIT OR Apache-2.0                   |
| [`equivalent`](https://crates.io/crates/equivalent)                                   | 1.0.2   | Apache-2.0 OR MIT                   |
| [`fallible-iterator`](https://crates.io/crates/fallible-iterator)                     | 0.3.0   | MIT OR Apache-2.0                   |
| [`fallible-streaming-iterator`](https://crates.io/crates/fallible-streaming-iterator) | 0.1.9   | MIT OR Apache-2.0                   |
| [`fdeflate`](https://crates.io/crates/fdeflate)                                       | 0.3.7   | MIT OR Apache-2.0                   |
| [`find-msvc-tools`](https://crates.io/crates/find-msvc-tools)                         | 0.1.14  | MIT OR Apache-2.0                   |
| [`flate2`](https://crates.io/crates/flate2)                                           | 1.1.11  | MIT OR Apache-2.0                   |
| [`foldhash`](https://crates.io/crates/foldhash)                                       | 0.2.0   | Zlib                                |
| [`font8x8`](https://crates.io/crates/font8x8)                                         | 0.3.1   | MIT                                 |
| [`futures-core`](https://crates.io/crates/futures-core)                               | 0.3.34  | MIT OR Apache-2.0                   |
| [`futures-task`](https://crates.io/crates/futures-task)                               | 0.3.34  | MIT OR Apache-2.0                   |
| [`futures-util`](https://crates.io/crates/futures-util)                               | 0.3.34  | MIT OR Apache-2.0                   |
| [`getrandom`](https://crates.io/crates/getrandom)                                     | 0.4.4   | MIT OR Apache-2.0                   |
| [`gif`](https://crates.io/crates/gif)                                                 | 0.14.2  | MIT OR Apache-2.0                   |
| [`hashbrown`](https://crates.io/crates/hashbrown)                                     | 0.17.1  | MIT OR Apache-2.0                   |
| [`hashlink`](https://crates.io/crates/hashlink)                                       | 0.12.3  | MIT OR Apache-2.0                   |
| [`i_float`](https://crates.io/crates/i_float)                                         | 5.0.0   | MIT                                 |
| [`i_key_sort`](https://crates.io/crates/i_key_sort)                                   | 0.12.0  | MIT                                 |
| [`i_overlay`](https://crates.io/crates/i_overlay)                                     | 9.3.0   | MIT OR Apache-2.0                   |
| [`i_shape`](https://crates.io/crates/i_shape)                                         | 5.0.0   | MIT                                 |
| [`i_tree`](https://crates.io/crates/i_tree)                                           | 0.20.0  | MIT                                 |
| [`image`](https://crates.io/crates/image)                                             | 0.25.10 | MIT OR Apache-2.0                   |
| [`image-webp`](https://crates.io/crates/image-webp)                                   | 0.2.5   | MIT OR Apache-2.0                   |
| [`indexmap`](https://crates.io/crates/indexmap)                                       | 2.14.2  | Apache-2.0 OR MIT                   |
| [`itoa`](https://crates.io/crates/itoa)                                               | 1.0.18  | MIT OR Apache-2.0                   |
| [`js-sys`](https://crates.io/crates/js-sys)                                           | 0.3.106 | MIT OR Apache-2.0                   |
| [`libm`](https://crates.io/crates/libm)                                               | 0.2.16  | MIT                                 |
| [`libsqlite3-sys`](https://crates.io/crates/libsqlite3-sys)                           | 0.41.0  | MIT                                 |
| [`log`](https://crates.io/crates/log)                                                 | 0.4.34  | MIT OR Apache-2.0                   |
| [`lzma-rs`](https://crates.io/crates/lzma-rs)                                         | 0.3.0   | MIT                                 |
| [`memchr`](https://crates.io/crates/memchr)                                           | 2.8.3   | Unlicense OR MIT                    |
| [`miniz_oxide`](https://crates.io/crates/miniz_oxide)                                 | 0.8.9   | MIT OR Zlib OR Apache-2.0           |
| [`moxcms`](https://crates.io/crates/moxcms)                                           | 0.8.1   | BSD-3-Clause OR Apache-2.0          |
| [`num-complex`](https://crates.io/crates/num-complex)                                 | 0.4.6   | MIT OR Apache-2.0                   |
| [`num-integer`](https://crates.io/crates/num-integer)                                 | 0.1.47  | MIT OR Apache-2.0                   |
| [`num-traits`](https://crates.io/crates/num-traits)                                   | 0.2.19  | MIT OR Apache-2.0                   |
| [`once_cell`](https://crates.io/crates/once_cell)                                     | 1.21.4  | MIT OR Apache-2.0                   |
| [`owned_ttf_parser`](https://crates.io/crates/owned_ttf_parser)                       | 0.25.3  | Apache-2.0                          |
| [`pin-project-lite`](https://crates.io/crates/pin-project-lite)                       | 0.2.17  | Apache-2.0 OR MIT                   |
| [`pkg-config`](https://crates.io/crates/pkg-config)                                   | 0.3.34  | MIT OR Apache-2.0                   |
| [`png`](https://crates.io/crates/png)                                                 | 0.18.1  | MIT OR Apache-2.0                   |
| [`primal-check`](https://crates.io/crates/primal-check)                               | 0.3.4   | MIT OR Apache-2.0                   |
| [`proc-macro2`](https://crates.io/crates/proc-macro2)                                 | 1.0.107 | MIT OR Apache-2.0                   |
| [`pxfm`](https://crates.io/crates/pxfm)                                               | 0.1.30  | BSD-3-Clause OR Apache-2.0          |
| [`quick-error`](https://crates.io/crates/quick-error)                                 | 2.0.1   | MIT OR Apache-2.0                   |
| [`quote`](https://crates.io/crates/quote)                                             | 1.0.47  | MIT OR Apache-2.0                   |
| [`rayon`](https://crates.io/crates/rayon)                                             | 1.12.0  | MIT OR Apache-2.0                   |
| [`rayon-core`](https://crates.io/crates/rayon-core)                                   | 1.13.0  | MIT OR Apache-2.0                   |
| [`rsqlite-vfs`](https://crates.io/crates/rsqlite-vfs)                                 | 0.2.0   | MIT                                 |
| [`rusqlite`](https://crates.io/crates/rusqlite)                                       | 0.44.0  | MIT                                 |
| [`rustfft`](https://crates.io/crates/rustfft)                                         | 6.4.1   | MIT OR Apache-2.0                   |
| [`rustversion`](https://crates.io/crates/rustversion)                                 | 1.0.23  | MIT OR Apache-2.0                   |
| [`ryu`](https://crates.io/crates/ryu)                                                 | 1.0.23  | Apache-2.0 OR BSL-1.0               |
| [`serde`](https://crates.io/crates/serde)                                             | 1.0.230 | MIT OR Apache-2.0                   |
| [`serde_core`](https://crates.io/crates/serde_core)                                   | 1.0.230 | MIT OR Apache-2.0                   |
| [`serde_derive`](https://crates.io/crates/serde_derive)                               | 1.0.230 | MIT OR Apache-2.0                   |
| [`serde_json`](https://crates.io/crates/serde_json)                                   | 1.0.157 | MIT OR Apache-2.0                   |
| [`serde_norway`](https://crates.io/crates/serde_norway)                               | 0.9.42  | MIT OR Apache-2.0                   |
| [`shlex`](https://crates.io/crates/shlex)                                             | 2.0.1   | MIT OR Apache-2.0                   |
| [`simd-adler32`](https://crates.io/crates/simd-adler32)                               | 0.3.10  | MIT                                 |
| [`slab`](https://crates.io/crates/slab)                                               | 0.4.12  | MIT                                 |
| [`smallvec`](https://crates.io/crates/smallvec)                                       | 1.16.6  | MIT OR Apache-2.0                   |
| [`sqlite-wasm-rs`](https://crates.io/crates/sqlite-wasm-rs)                           | 0.7.1   | MIT                                 |
| [`strength_reduce`](https://crates.io/crates/strength_reduce)                         | 0.2.4   | MIT OR Apache-2.0                   |
| [`syn`](https://crates.io/crates/syn)                                                 | 2.0.119 | MIT OR Apache-2.0                   |
| [`thiserror`](https://crates.io/crates/thiserror)                                     | 2.0.21  | MIT OR Apache-2.0                   |
| [`thiserror-impl`](https://crates.io/crates/thiserror-impl)                           | 2.0.21  | MIT OR Apache-2.0                   |
| [`transpose`](https://crates.io/crates/transpose)                                     | 0.2.3   | MIT OR Apache-2.0                   |
| [`ttf-parser`](https://crates.io/crates/ttf-parser)                                   | 0.25.1  | MIT OR Apache-2.0                   |
| [`typed-path`](https://crates.io/crates/typed-path)                                   | 0.13.0  | MIT OR Apache-2.0                   |
| [`unicode-ident`](https://crates.io/crates/unicode-ident)                             | 1.0.26  | (MIT OR Apache-2.0) AND Unicode-3.0 |
| [`unsafe-libyaml-norway`](https://crates.io/crates/unsafe-libyaml-norway)             | 0.2.15  | MIT                                 |
| [`utoipa`](https://crates.io/crates/utoipa)                                           | 6.0.0   | MIT OR Apache-2.0                   |
| [`utoipa-gen`](https://crates.io/crates/utoipa-gen)                                   | 6.0.1   | MIT OR Apache-2.0                   |
| [`vcpkg`](https://crates.io/crates/vcpkg)                                             | 0.2.15  | MIT OR Apache-2.0                   |
| [`wasm-bindgen`](https://crates.io/crates/wasm-bindgen)                               | 0.2.129 | MIT OR Apache-2.0                   |
| [`wasm-bindgen-macro`](https://crates.io/crates/wasm-bindgen-macro)                   | 0.2.129 | MIT OR Apache-2.0                   |
| [`wasm-bindgen-macro-support`](https://crates.io/crates/wasm-bindgen-macro-support)   | 0.2.129 | MIT OR Apache-2.0                   |
| [`wasm-bindgen-shared`](https://crates.io/crates/wasm-bindgen-shared)                 | 0.2.129 | MIT OR Apache-2.0                   |
| [`weezl`](https://crates.io/crates/weezl)                                             | 0.1.12  | MIT OR Apache-2.0                   |
| [`windows-link`](https://crates.io/crates/windows-link)                               | 0.2.1   | MIT OR Apache-2.0                   |
| [`windows-sys`](https://crates.io/crates/windows-sys)                                 | 0.61.2  | MIT OR Apache-2.0                   |
| [`zeroize`](https://crates.io/crates/zeroize)                                         | 1.9.2   | Apache-2.0 OR MIT                   |
| [`zeroize_derive`](https://crates.io/crates/zeroize_derive)                           | 1.5.0   | Apache-2.0 OR MIT                   |
| [`zip`](https://crates.io/crates/zip)                                                 | 9.9.0   | MIT                                 |
| [`zlib-rs`](https://crates.io/crates/zlib-rs)                                         | 0.6.8   | Zlib                                |
| [`zmij`](https://crates.io/crates/zmij)                                               | 1.0.23  | MIT                                 |
| [`zopfli`](https://crates.io/crates/zopfli)                                           | 0.8.4   | Apache-2.0                          |
| [`zune-core`](https://crates.io/crates/zune-core)                                     | 0.5.3   | MIT OR Apache-2.0 OR Zlib           |
| [`zune-jpeg`](https://crates.io/crates/zune-jpeg)                                     | 0.5.15  | MIT OR Apache-2.0 OR Zlib           |

The `Apache-2.0` crates are used unmodified; their license text and any
`NOTICE` file are in their source, linked above.
