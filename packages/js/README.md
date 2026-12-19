# @tochii/osb-sdk-js

docs: [osb-toolkit.tochi.moe](https://osb-toolkit.tochi.moe)
github: [tochiResources/osb-toolkit](https://github.com/tochiResources/osb-toolkit)

## Node version

`@tochii/osb-sdk-js` runs on `@tochii/osb-sdk-wasm`, so it has the same
requirements:

- **Node 22.5 or newer** (`engines`) runs the published ESM build as is.
- **Older Node hosts** (12.2+), such as Adobe CEP panels with Node enabled, work
  when both packages are bundled and transpiled for the host; the runtime then
  loads through the host's CommonJS `require`. See the
  [`@tochii/osb-sdk-wasm` README](../wasm/README.md#node-version) for the
  `__osbtk_wasm_path` override a bundle needs when it ships the WASM files elsewhere.
