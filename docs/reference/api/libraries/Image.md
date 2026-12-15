# Image

The abstract stateless osbClient `Image` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `info`

Read an image's dimensions and format metadata from a file path.

```ts
static info(path: string): ImageInfo
static info(options: PathOptions): ImageInfo
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `process`

Apply image filters, transforms and effects and write the result to an output path.

```ts
static process(options: ImageOptions, output: string, path: string): ImageInfo
static process(options: ImageProcessOptions): ImageInfo
```

**Options — `ImageProcessOptions`**

An image processing request: read `path`, apply `options`, write `output`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `options` | `ImageOptions` | yes | The processing options. |
| `output` | `string` | yes | The output file path (its extension selects the format). |
| `path` | `string` | yes | The input file path. |
