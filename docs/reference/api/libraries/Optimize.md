# Optimize

The clean `Optimize` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `optimizeOsb`

```ts
optimizeOsb(options: OptimizeOptionsInput, text: string): OptimizeResult
optimizeOsb(options: OptimizeOptions): OptimizeResult
```

**Options — `OptimizeOptions`**

An `.osb` optimization request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `options` | `OptimizeOptionsInput` | yes | The optimization options. |
| `text` | `string` | yes | The `.osb` storyboard text. |

### `optimizeOsu`

```ts
optimizeOsu(text: string): OptimizeOsuResult
optimizeOsu(options: OptimizeOsuOptions): OptimizeOsuResult
```

**Options — `OptimizeOsuOptions`**

An `.osu` optimization request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The `.osu` beatmap text. |

### `optimizeStoryboard`

```ts
optimizeStoryboard(options: OptimizeOptionsInput, storyboard: Storyboard): OptimizeResult
optimizeStoryboard(options: OptimizeStoryboardOptions): OptimizeResult
```

**Options — `OptimizeStoryboardOptions`**

A live-model optimization/export request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `options` | `OptimizeOptionsInput` | yes | The optimization options. |
| `storyboard` | `Storyboard` | yes | The storyboard model (`Generator.storyboard` shape). |
