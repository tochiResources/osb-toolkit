# Easing

The abstract stateless osbClient `Easing` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `amplifyBezier`

Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

```ts
static amplifyBezier(t: number, x1: number, x2: number, y1: number, y2: number): number
static amplifyBezier(t: number, x1: number, x2: number, y1: number, y2: number, amount: number | null): number
static amplifyBezier(options: EasingAmplifyBezierOptions): number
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
static amplifyEasing(amount: number, easing: Easing, t: number): number
static amplifyEasing(options: EasingAmplifyEasingOptions): number
```

**Options — `EasingAmplifyEasingOptions`**

Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The amplification amount. |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time. |

### `applyEasing`

Evaluate a named easing function at a normalized time in 0..1.

```ts
static applyEasing(easing: Easing, t: number): number
static applyEasing(options: ApplyEasingOptions): number
```

**Options — `ApplyEasingOptions`**

An easing evaluation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time in `0.0..=1.0`. |

### `bezierValue`

Evaluate a cubic-bezier easing curve at normalized time t.

```ts
static bezierValue(t: number, x1: number, x2: number, y1: number, y2: number): number
static bezierValue(options: EasingBezierValueOptions): number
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
static blendEasing(a: Easing, b: Easing, t: number): number
static blendEasing(a: Easing, b: Easing, t: number, amount: number | null): number
static blendEasing(options: EasingBlendEasingOptions): number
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
static call(name: string): unknown
static call(name: string, input: unknown): unknown
static call(options: HelperOptions): unknown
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
static composeEasing(inner: Easing, outer: Easing, t: number): number
static composeEasing(options: EasingComposeEasingOptions): number
```

**Options — `EasingComposeEasingOptions`**

Compose two easing functions as outer(inner(t)).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `inner` | `Easing` | yes | The inner easing. |
| `outer` | `Easing` | yes | The outer easing. |
| `t` | `number` | yes | The normalized time. |

### `easingValue`

Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

```ts
static easingValue(t: number): number
static easingValue(t: number, easing: Easing | null): number
static easingValue(t: number, easing: Easing | null, cubicBezier: CubicBezierEasing | null): number
static easingValue(options: EasingValueOptions): number
```

**Options — `EasingValueOptions`**

A named-or-custom easing evaluation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `t` | `number` | yes | The normalized time in `0.0..=1.0`. |
| `easing` | `Easing | null` | no | A named easing (used when `cubicBezier` is absent). |
| `cubicBezier` | `CubicBezierEasing | null` | no | A CSS-style cubic-bezier easing. |

### `mirrorEasing`

Mirror an easing about t = 0.5 while keeping the endpoints fixed.

```ts
static mirrorEasing(easing: Easing, t: number): number
static mirrorEasing(options: EasingMirrorEasingOptions): number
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
static pingPongEasing(easing: Easing, t: number): number
static pingPongEasing(options: EasingPingPongEasingOptions): number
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
static remapEasing(segments: EasingSegment[], t: number): number
static remapEasing(options: EasingRemapEasingOptions): number
```

**Options — `EasingRemapEasingOptions`**

Evaluate a piecewise easing remap defined by segments.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `segments` | `EasingSegment[]` | yes | The piecewise remap segments. |
| `t` | `number` | yes | The normalized time. |

### `repeatEasing`

Tile an easing function a number of times across normalized time.

```ts
static repeatEasing(easing: Easing, t: number): number
static repeatEasing(easing: Easing, t: number, count: number | null): number
static repeatEasing(options: EasingRepeatEasingOptions): number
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
static reverseEasing(easing: Easing, t: number): number
static reverseEasing(options: EasingReverseEasingOptions): number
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
static sampleBezier(x1: number, x2: number, y1: number, y2: number): number[]
static sampleBezier(x1: number, x2: number, y1: number, y2: number, count: number | null): number[]
static sampleBezier(options: EasingSampleBezierOptions): number[]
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
static sampleEasing(easing: Easing): number[]
static sampleEasing(easing: Easing, count: number | null): number[]
static sampleEasing(options: EasingSampleEasingOptions): number[]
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
static staggerEasing(index: number, step: number): number
static staggerEasing(options: EasingStaggerEasingOptions): number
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
static stretchEasing(easing: Easing, from: number, t: number, to: number): number
static stretchEasing(options: EasingStretchEasingOptions): number
```

**Options — `EasingStretchEasingOptions`**

Evaluate an easing over a subrange by remapping normalized time before applying it.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `from` | `number` | yes | The remap range start. |
| `t` | `number` | yes | The normalized time. |
| `to` | `number` | yes | The remap range end. |
