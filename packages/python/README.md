# osbtk-sdk

docs: [osbtk.tochi.moe](https://osbtk.tochi.moe)
github: [tochiResources/osb-toolkit](https://github.com/tochiResources/osb-toolkit)

## Native library

The wheel bundles the native `osb_native` library for `windows-x64`,
`windows-x86`, `windows-arm64`, `linux-x64`, `linux-x86`, `linux-arm64`,
`linux-arm` (ARMv7), `macos-x64` and `macos-arm64`, and loads the one matching
the interpreter: a 32-bit Python on a 64-bit OS gets the 32-bit library. Set
`OSBTK_NATIVE_LIB` to load a library from another path.
