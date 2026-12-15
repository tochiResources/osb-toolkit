# Easing

The osbClient `Easing` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `amplifyBezier`

Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

```ts
amplifyBezier(t: number, x1: number, x2: number, y1: number, y2: number): number
amplifyBezier(t: number, x1: number, x2: number, y1: number, y2: number, amount: number | null): number
amplifyBezier(options: EasingAmplifyBezierOptions): number
```

**Options — `EasingAmplifyBezierOptions`**

Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `t` | `number` | yes | The normalized time. |
| `x1` | `number` | yes | The cubic-bezier x1 control point. |
| `x2` | `number` | yes | The cubic-bezier x2 control point. |
| `y1` | `number` | yes | The cubic-bezier y1 control point. |
| `y2` | `number` | yes | The cubic-bezier y2 control point. |
| `amount` | `number | null` | no | The amplification amount (default `2`). |

### `amplifyEasing`

Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

```ts
amplifyEasing(amount: number, easing: Easing, t: number): number
amplifyEasing(options: EasingAmplifyEasingOptions): number
```

**Options — `EasingAmplifyEasingOptions`**

Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The amplification amount. |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time. |

### `bezierValue`

Evaluate a cubic-bezier easing curve at normalized time t.

```ts
bezierValue(t: number, x1: number, x2: number, y1: number, y2: number): number
bezierValue(options: EasingBezierValueOptions): number
```

**Options — `EasingBezierValueOptions`**

Evaluate a cubic-bezier easing curve at normalized time t.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `t` | `number` | yes | The normalized time. |
| `x1` | `number` | yes | The cubic-bezier x1 control point. |
| `x2` | `number` | yes | The cubic-bezier x2 control point. |
| `y1` | `number` | yes | The cubic-bezier y1 control point. |
| `y2` | `number` | yes | The cubic-bezier y2 control point. |

### `blendEasing`

Blend the outputs of two easing functions by an amount in 0..1.

```ts
blendEasing(a: Easing, b: Easing, t: number): number
blendEasing(a: Easing, b: Easing, t: number, amount: number | null): number
blendEasing(options: EasingBlendEasingOptions): number
```

**Options — `EasingBlendEasingOptions`**

Blend the outputs of two easing functions by an amount in 0..1.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing` | yes | The first easing. |
| `b` | `Easing` | yes | The second easing. |
| `t` | `number` | yes | The normalized time. |
| `amount` | `number | null` | no | The blend amount (default `0.5`). |

### `call`

Dispatch a raw easing helper by name.

```ts
call(name: string): unknown
call(name: string, input: unknown): unknown
call(options: HelperOptions): unknown
```

**Options — `HelperOptions`**

A motion-graphics helper call: a helper `name` plus its input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The helper name, e.g. `flatten`, `orbit`, `selectCommands`. |
| `input` | `unknown` | no | The helper's input (a keyframe channel, a command list, or its parameters). |

### `composeEasing`

Compose two easing functions as outer(inner(t)).

```ts
composeEasing(inner: Easing, outer: Easing, t: number): number
composeEasing(options: EasingComposeEasingOptions): number
```

**Options — `EasingComposeEasingOptions`**

Compose two easing functions as outer(inner(t)).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `inner` | `Easing` | yes | The inner easing. |
| `outer` | `Easing` | yes | The outer easing. |
| `t` | `number` | yes | The normalized time. |

### `mirrorEasing`

Mirror an easing about t = 0.5 while keeping the endpoints fixed.

```ts
mirrorEasing(easing: Easing, t: number): number
mirrorEasing(options: EasingMirrorEasingOptions): number
```

**Options — `EasingMirrorEasingOptions`**

Mirror an easing about t = 0.5 while keeping the endpoints fixed.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time. |

### `pingPongEasing`

Run an easing forward over the first half and backward over the second.

```ts
pingPongEasing(easing: Easing, t: number): number
pingPongEasing(options: EasingPingPongEasingOptions): number
```

**Options — `EasingPingPongEasingOptions`**

Run an easing forward over the first half and backward over the second.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time. |

### `remapEasing`

Evaluate a piecewise easing remap defined by segments.

```ts
remapEasing(segments: EasingSegmentInput[], t: number): number
remapEasing(options: EasingRemapEasingOptions): number
```

**Options — `EasingRemapEasingOptions`**

Evaluate a piecewise easing remap defined by segments.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `segments` | `EasingSegmentInput[]` | yes | The piecewise remap segments. |
| `t` | `number` | yes | The normalized time. |

### `repeatEasing`

Tile an easing function a number of times across normalized time.

```ts
repeatEasing(easing: Easing, t: number): number
repeatEasing(easing: Easing, t: number, count: number | null): number
repeatEasing(options: EasingRepeatEasingOptions): number
```

**Options — `EasingRepeatEasingOptions`**

Tile an easing function a number of times across normalized time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time. |
| `count` | `number | null` | no | The repeat count (default `2`). |

### `reverseEasing`

Time-reverse an easing function while keeping the endpoints fixed.

```ts
reverseEasing(easing: Easing, t: number): number
reverseEasing(options: EasingReverseEasingOptions): number
```

**Options — `EasingReverseEasingOptions`**

Time-reverse an easing function while keeping the endpoints fixed.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time. |

### `sampleBezier`

Sample a cubic-bezier easing curve into a list of values.

```ts
sampleBezier(x1: number, x2: number, y1: number, y2: number): number[]
sampleBezier(x1: number, x2: number, y1: number, y2: number, count: number | null): number[]
sampleBezier(options: EasingSampleBezierOptions): number[]
```

**Options — `EasingSampleBezierOptions`**

Sample a cubic-bezier easing curve into a list of values.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `x1` | `number` | yes | The cubic-bezier x1 control point. |
| `x2` | `number` | yes | The cubic-bezier x2 control point. |
| `y1` | `number` | yes | The cubic-bezier y1 control point. |
| `y2` | `number` | yes | The cubic-bezier y2 control point. |
| `count` | `number | null` | no | The sample count (default `8`). |

### `sampleEasing`

Sample a named easing function into a list of evenly spaced values.

```ts
sampleEasing(easing: Easing): number[]
sampleEasing(easing: Easing, count: number | null): number[]
sampleEasing(options: EasingSampleEasingOptions): number[]
```

**Options — `EasingSampleEasingOptions`**

Sample a named easing function into a list of evenly spaced values.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `count` | `number | null` | no | The sample count (default `8`). |

### `staggerEasing`

Return the stagger offset for an element index and step.

```ts
staggerEasing(index: number, step: number): number
staggerEasing(options: EasingStaggerEasingOptions): number
```

**Options — `EasingStaggerEasingOptions`**

Return the stagger offset for an element index and step.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number` | yes | The stagger index. |
| `step` | `number` | yes | The stagger step. |

### `stretchEasing`

Evaluate an easing over a subrange by remapping normalized time before applying it.

```ts
stretchEasing(easing: Easing, from: number, t: number, to: number): number
stretchEasing(options: EasingStretchEasingOptions): number
```

**Options — `EasingStretchEasingOptions`**

Evaluate an easing over a subrange by remapping normalized time before applying it.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `from` | `number` | yes | The remap range start. |
| `t` | `number` | yes | The normalized time. |
| `to` | `number` | yes | The remap range end. |
