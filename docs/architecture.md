# Architecture

These diagrams are rendered from the Mermaid sources in
[`docs/architecture`](https://github.com/tochiResources/osb-toolkit/tree/dev/docs/architecture)
with `yarn diagrams`. Each diagram has a light and a dark variant that follows
the documentation theme.

## System overview

The workspace layers: foundation crates, the storyboard engine, the wire
contract, capability libraries, the native bridge and the SDK surfaces.

<img class="osbtk-diagram osbtk-diagram-light" src="/architecture/01-system.svg" alt="System architecture">
<img class="osbtk-diagram osbtk-diagram-dark" src="/architecture/01-system.dark.svg" alt="System architecture">

## Crate dependencies

How the workspace crates depend on one another, from the foundation up to the
native, WASM and SDK surfaces.

<img class="osbtk-diagram osbtk-diagram-light" src="/architecture/02-crates.svg" alt="Crate dependency graph">
<img class="osbtk-diagram osbtk-diagram-dark" src="/architecture/02-crates.dark.svg" alt="Crate dependency graph">

## Contract and SDK pipeline

How [`crates/osb-api`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-api)
becomes the OpenAPI document, the generated SDKs, the native/WASM bridges and
the generated documentation.

<img class="osbtk-diagram osbtk-diagram-light" src="/architecture/03-pipeline.svg" alt="Contract and SDK pipeline">
<img class="osbtk-diagram osbtk-diagram-dark" src="/architecture/03-pipeline.dark.svg" alt="Contract and SDK pipeline">

## Runtime classes

The runtime class hierarchy exposed by the SDKs.

<img class="osbtk-diagram osbtk-diagram-light" src="/architecture/04-classes.svg" alt="Runtime class hierarchy">
<img class="osbtk-diagram osbtk-diagram-dark" src="/architecture/04-classes.dark.svg" alt="Runtime class hierarchy">
