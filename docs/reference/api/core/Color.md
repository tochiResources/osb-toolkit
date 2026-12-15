# Color

The osbClient `Color` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `adjustHue`

Rotate a color's HSL hue by the given angle in degrees.

```ts
adjustHue(): unknown
adjustHue(alpha: number | null): unknown
adjustHue(alpha: number | null, amount: number | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
adjustHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
adjustHue(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `apply`

Apply a named color operation to a single color.

```ts
apply(): unknown
apply(alpha: number | null): unknown
apply(alpha: number | null, amount: number | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
apply(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
apply(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `applyChannel`

Apply a named color operation to every keyframe in a color channel.

```ts
applyChannel(): unknown
applyChannel(alpha: number | null): unknown
applyChannel(alpha: number | null, amount: number | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
applyChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
applyChannel(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `call`

Dispatch a raw color helper by name.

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

### `complement`

Return the color with its HSL hue rotated by 180 degrees.

```ts
complement(): unknown
complement(alpha: number | null): unknown
complement(alpha: number | null, amount: number | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
complement(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
complement(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `darken`

Reduce a color's HSL lightness by the given amount.

```ts
darken(): unknown
darken(alpha: number | null): unknown
darken(alpha: number | null, amount: number | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
darken(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
darken(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `desaturate`

Reduce a color's HSL saturation by the given amount.

```ts
desaturate(): unknown
desaturate(alpha: number | null): unknown
desaturate(alpha: number | null, amount: number | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
desaturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
desaturate(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `fade`

Set a color's alpha channel to the given alpha value.

```ts
fade(): unknown
fade(alpha: number | null): unknown
fade(alpha: number | null, amount: number | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
fade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
fade(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `fadeIn`

Raise a color's alpha channel by the given amount.

```ts
fadeIn(): unknown
fadeIn(alpha: number | null): unknown
fadeIn(alpha: number | null, amount: number | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
fadeIn(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
fadeIn(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `fadeOut`

Lower a color's alpha channel by the given amount.

```ts
fadeOut(): unknown
fadeOut(alpha: number | null): unknown
fadeOut(alpha: number | null, amount: number | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
fadeOut(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
fadeOut(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `fromSpace`

Convert an (x, y, z, w) tuple from the chosen color space back to a color.

```ts
fromSpace(): unknown
fromSpace(alpha: number | null): unknown
fromSpace(alpha: number | null, amount: number | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
fromSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
fromSpace(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `gradient`

Sample a multi-stop gradient at a normalized time in the chosen color space.

```ts
gradient(): unknown
gradient(alpha: number | null): unknown
gradient(alpha: number | null, amount: number | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
gradient(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
gradient(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `gradientChannel`

Build a color keyframe channel by sampling a gradient across a time range.

```ts
gradientChannel(): unknown
gradientChannel(alpha: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
gradientChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
gradientChannel(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `grayscale`

Drop HSL saturation to zero while preserving lightness and alpha.

```ts
grayscale(): unknown
grayscale(alpha: number | null): unknown
grayscale(alpha: number | null, amount: number | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
grayscale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
grayscale(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `invert`

Invert RGB channels while keeping alpha unchanged.

```ts
invert(): unknown
invert(alpha: number | null): unknown
invert(alpha: number | null, amount: number | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
invert(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
invert(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `lighten`

Raise a color's HSL lightness by the given amount.

```ts
lighten(): unknown
lighten(alpha: number | null): unknown
lighten(alpha: number | null, amount: number | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
lighten(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
lighten(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `mix`

Blend two colors using a weighted mix that accounts for alpha.

```ts
mix(): unknown
mix(alpha: number | null): unknown
mix(alpha: number | null, amount: number | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
mix(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
mix(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `offset`

Add a per-component (x, y, z, w) delta to a color in the chosen color space.

```ts
offset(): unknown
offset(alpha: number | null): unknown
offset(alpha: number | null, amount: number | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
offset(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
offset(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `offsetChannel`

Offset every keyframe in a color channel by a per-component delta.

```ts
offsetChannel(): unknown
offsetChannel(alpha: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
offsetChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
offsetChannel(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `opacify`

Increase a color's alpha channel by the given amount.

```ts
opacify(): unknown
opacify(alpha: number | null): unknown
opacify(alpha: number | null, amount: number | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
opacify(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
opacify(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `randomize`

Jitter a color's components within seeded per-component ranges in the chosen space.

```ts
randomize(): unknown
randomize(alpha: number | null): unknown
randomize(alpha: number | null, amount: number | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
randomize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
randomize(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `randomizeChannel`

Jitter every keyframe of a color channel within seeded per-component ranges.

```ts
randomizeChannel(): unknown
randomizeChannel(alpha: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
randomizeChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
randomizeChannel(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `rotateHue`

Rotate a color's HSL hue by the given angle in degrees.

```ts
rotateHue(): unknown
rotateHue(alpha: number | null): unknown
rotateHue(alpha: number | null, amount: number | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
rotateHue(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
rotateHue(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `saturate`

Raise a color's HSL saturation by the given amount.

```ts
saturate(): unknown
saturate(alpha: number | null): unknown
saturate(alpha: number | null, amount: number | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
saturate(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
saturate(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `scale`

Multiply a color's components by a per-component factor in the chosen color space.

```ts
scale(): unknown
scale(alpha: number | null): unknown
scale(alpha: number | null, amount: number | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
scale(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
scale(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `scaleChannel`

Multiply every keyframe of a color channel by a per-component factor.

```ts
scaleChannel(): unknown
scaleChannel(alpha: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
scaleChannel(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
scaleChannel(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `setComponent`

Replace one component of a color in the chosen color space.

```ts
setComponent(): unknown
setComponent(alpha: number | null): unknown
setComponent(alpha: number | null, amount: number | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
setComponent(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
setComponent(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `shade`

Mix a color toward black by the given weight.

```ts
shade(): unknown
shade(alpha: number | null): unknown
shade(alpha: number | null, amount: number | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
shade(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
shade(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `tint`

Mix a color toward white by the given weight.

```ts
tint(): unknown
tint(alpha: number | null): unknown
tint(alpha: number | null, amount: number | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
tint(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
tint(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `toSpace`

Convert a color to an (x, y, z, w) tuple in the chosen color space.

```ts
toSpace(): unknown
toSpace(alpha: number | null): unknown
toSpace(alpha: number | null, amount: number | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
toSpace(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
toSpace(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `transparentize`

Decrease a color's alpha channel by the given amount.

```ts
transparentize(): unknown
transparentize(alpha: number | null): unknown
transparentize(alpha: number | null, amount: number | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
transparentize(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
transparentize(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |

### `withAlpha`

Return a color with its alpha channel set to the given value.

```ts
withAlpha(): unknown
withAlpha(alpha: number | null): unknown
withAlpha(alpha: number | null, amount: number | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown): unknown
withAlpha(alpha: number | null, amount: number | null, channel: unknown, color: Color4 | null, component: number | null, count: number | null, degrees: number | null, delta: unknown, end: number | null, factor: unknown, max: unknown, min: unknown, op: string | null, other: Color4 | null, repeat: boolean | null, seed: number | null, space: string | null, start: number | null, stops: ColorStopInput[] | null, t: number | null, value: unknown, weight: number | null): unknown
withAlpha(options: ColorOptions): unknown
```

**Options — `ColorOptions`**

A color helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount/weight. |
| `channel` | `unknown` | no | A color keyframe channel. |
| `color` | `Color4 | null` | no | The `color` value. |
| `component` | `number | null` | no | The component index for setComponent. |
| `count` | `number | null` | no | The gradient channel sample count. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `delta` | `unknown` | no | A vec4 delta for offset/offsetChannel/randomize. |
| `end` | `number | null` | no | The gradient channel range end. |
| `factor` | `unknown` | no | A vec4 factor for scale/scaleChannel. |
| `max` | `unknown` | no | The maximum vec4 for randomize. |
| `min` | `unknown` | no | The minimum vec4 for randomize. |
| `op` | `string | null` | no | The named color operation for `apply`/`applyChannel`. |
| `other` | `Color4 | null` | no | The `other` value. |
| `repeat` | `boolean | null` | no | Whether gradients repeat. |
| `seed` | `number | null` | no | The randomization seed. |
| `space` | `string | null` | no | The color space (`rgb`, `hsl`, `hsv`, `oklab`). |
| `start` | `number | null` | no | The gradient channel range start. |
| `stops` | `ColorStopInput[] | null` | no | Gradient stops. |
| `t` | `number | null` | no | The gradient sample time. |
| `value` | `unknown` | no | A numeric value (setComponent/fromSpace vector). |
| `weight` | `number | null` | no | The mixing/tint weight. |
