# Loop

The osbClient `Loop` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `detect`

Detect a repeating loop period in a channel or sample sequence.

```ts
detect(maxPeriod: number, minPeriod: number, samples: LoopSampleInput[], tolerance: number): LoopDetectResult
detect(options: LoopDetectOptions): LoopDetectResult
```

**Options — `LoopDetectOptions`**

Detect a repeating loop period in a channel or sample sequence.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `maxPeriod` | `number` | yes | Maximum candidate period. |
| `minPeriod` | `number` | yes | Minimum candidate period. |
| `samples` | `LoopSampleInput[]` | yes | The sampled signal. |
| `tolerance` | `number` | yes | Maximum allowed mismatch. |
