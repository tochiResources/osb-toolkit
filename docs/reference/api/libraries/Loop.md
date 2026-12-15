# Loop

The abstract stateless osbClient `Loop` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `detect`

Detect a repeating loop period in a channel or sample sequence.

```ts
static detect(maxPeriod: number, minPeriod: number, samples: LoopSampleInput[], tolerance: number): LoopDetectResult
static detect(options: LoopDetectOptions): LoopDetectResult
```

**Options — `LoopDetectOptions`**

Detect a repeating loop period in a channel or sample sequence.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `maxPeriod` | `number` | yes | Maximum candidate period. |
| `minPeriod` | `number` | yes | Minimum candidate period. |
| `samples` | `LoopSampleInput[]` | yes | The sampled signal. |
| `tolerance` | `number` | yes | Maximum allowed mismatch. |
