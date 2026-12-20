# tochiRes.osbTK

docs: [osbtk.tochi.moe](https://osbtk.tochi.moe)
github: [tochiResources/osb-toolkit](https://github.com/tochiResources/osb-toolkit)

## Frameworks

The package targets `netstandard2.0` and `net8.0`, so it runs on:

- .NET 8 and newer (the `net8.0` build);
- .NET Framework 4.6.1+, .NET Core 2.0 to .NET 7, Mono and Unity (the
  `netstandard2.0` build).

## Native library

Calls run in the native `osb_native` library, which the package ships under
`runtimes/<rid>/native/` for `win-x64`, `win-x86`, `win-arm64`, `linux-x64`,
`linux-x86`, `linux-arm64`, `linux-arm`, `osx-x64` and `osx-arm64`. The SDK
loads the one matching the process, so a 32-bit (x86) app gets the 32-bit
library. .NET Framework projects get each Windows library copied to
`osbtk-native/<arch>/` in their output. Set `OSBTK_NATIVE_LIB` to load a library
from another path.

.NET has no official `linux-x86` runtime; that library is for runtimes such as
Mono.
