# Easing

The osbClient `Easing` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `amplifyBezier`

Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

```ts
amplifyBezier(): unknown
amplifyBezier(a: Easing | null): unknown
amplifyBezier(a: Easing | null, amount: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
amplifyBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
amplifyBezier(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `amplifyEasing`

Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

```ts
amplifyEasing(): unknown
amplifyEasing(a: Easing | null): unknown
amplifyEasing(a: Easing | null, amount: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
amplifyEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
amplifyEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `bezierValue`

Evaluate a cubic-bezier easing curve at normalized time t.

```ts
bezierValue(): unknown
bezierValue(a: Easing | null): unknown
bezierValue(a: Easing | null, amount: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
bezierValue(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
bezierValue(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `blendEasing`

Blend the outputs of two easing functions by an amount in 0..1.

```ts
blendEasing(): unknown
blendEasing(a: Easing | null): unknown
blendEasing(a: Easing | null, amount: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
blendEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
blendEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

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
composeEasing(): unknown
composeEasing(a: Easing | null): unknown
composeEasing(a: Easing | null, amount: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
composeEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
composeEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `mirrorEasing`

Mirror an easing about t = 0.5 while keeping the endpoints fixed.

```ts
mirrorEasing(): unknown
mirrorEasing(a: Easing | null): unknown
mirrorEasing(a: Easing | null, amount: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
mirrorEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
mirrorEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `pingPongEasing`

Run an easing forward over the first half and backward over the second.

```ts
pingPongEasing(): unknown
pingPongEasing(a: Easing | null): unknown
pingPongEasing(a: Easing | null, amount: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
pingPongEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
pingPongEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `remapEasing`

Evaluate a piecewise easing remap defined by segments.

```ts
remapEasing(): unknown
remapEasing(a: Easing | null): unknown
remapEasing(a: Easing | null, amount: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
remapEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
remapEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `repeatEasing`

Tile an easing function a number of times across normalized time.

```ts
repeatEasing(): unknown
repeatEasing(a: Easing | null): unknown
repeatEasing(a: Easing | null, amount: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
repeatEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
repeatEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `reverseEasing`

Time-reverse an easing function while keeping the endpoints fixed.

```ts
reverseEasing(): unknown
reverseEasing(a: Easing | null): unknown
reverseEasing(a: Easing | null, amount: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
reverseEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
reverseEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `sampleBezier`

Sample a cubic-bezier easing curve into a list of values.

```ts
sampleBezier(): unknown
sampleBezier(a: Easing | null): unknown
sampleBezier(a: Easing | null, amount: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
sampleBezier(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
sampleBezier(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `sampleEasing`

Sample a named easing function into a list of evenly spaced values.

```ts
sampleEasing(): unknown
sampleEasing(a: Easing | null): unknown
sampleEasing(a: Easing | null, amount: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
sampleEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
sampleEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `staggerEasing`

Return the stagger offset for an element index and step.

```ts
staggerEasing(): unknown
staggerEasing(a: Easing | null): unknown
staggerEasing(a: Easing | null, amount: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
staggerEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
staggerEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `stretchEasing`

Evaluate an easing over a subrange by remapping normalized time before applying it.

```ts
stretchEasing(): unknown
stretchEasing(a: Easing | null): unknown
stretchEasing(a: Easing | null, amount: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
stretchEasing(a: Easing | null, amount: number | null, b: Easing | null, count: number | null, easing: Easing | null, from: number | null, index: number | null, inner: Easing | null, outer: Easing | null, segments: EasingSegmentInput[] | null, step: number | null, t: number | null, to: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
stretchEasing(options: EasingHelperOptions): unknown
```

**Options — `EasingHelperOptions`**

An easing helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Easing | null` | no | The `a` value. |
| `amount` | `number | null` | no | The amplification amount. |
| `b` | `Easing | null` | no | The `b` value. |
| `count` | `number | null` | no | The repeat/sample count. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `from` | `number | null` | no | The remap range start. |
| `index` | `number | null` | no | The stagger index. |
| `inner` | `Easing | null` | no | The `inner` value. |
| `outer` | `Easing | null` | no | The `outer` value. |
| `segments` | `EasingSegmentInput[] | null` | no | The piecewise remap segments. |
| `step` | `number | null` | no | The stagger step. |
| `t` | `number | null` | no | The normalized time. |
| `to` | `number | null` | no | The remap range end. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |
