# Color

The osbClient `Color` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `adjustHue`

Rotate a color's HSL hue by the given angle in degrees.

```ts
adjustHue(color: Color4, degrees: number): Color4
adjustHue(options: ColorAdjustHueOptions): Color4
```

**Options — `ColorAdjustHueOptions`**

Rotate a color's HSL hue by the given angle in degrees.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `degrees` | `number` | yes | The hue rotation in degrees. |

### `apply`

Apply a named color operation to a single color.

```ts
apply(color: Color4, op: string): Color4
apply(color: Color4, op: string, alpha: number | null): Color4
apply(color: Color4, op: string, alpha: number | null, amount: number | null): Color4
apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null): Color4
apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null): Color4
apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null): Color4
apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null): Color4
apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null, value: number | null): Color4
apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null, value: number | null, weight: number | null): Color4
apply(options: ColorApplyOptions): Color4
```

**Options — `ColorApplyOptions`**

Apply a named color operation to a single color.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `op` | `string` | yes | The named color operation. |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount. |
| `component` | `number | null` | no | The component index. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `other` | `Color4 | null` | no | The second color for `mix`. |
| `space` | `string | null` | no | The color space. |
| `value` | `number | null` | no | The numeric component operand for the color operation. |
| `weight` | `number | null` | no | The mixing weight. |

### `applyChannel`

Apply a named color operation to every keyframe in a color channel.

```ts
applyChannel(channel: Channel2d, op: string): Channel2d
applyChannel(channel: Channel2d, op: string, alpha: number | null): Channel2d
applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null): Channel2d
applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null): Channel2d
applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null): Channel2d
applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null): Channel2d
applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null): Channel2d
applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null, value: number | null): Channel2d
applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null, value: number | null, weight: number | null): Channel2d
applyChannel(options: ColorApplyChannelOptions): Channel2d
```

**Options — `ColorApplyChannelOptions`**

Apply a named color operation to every keyframe in a color channel.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The color keyframe channel. |
| `op` | `string` | yes | The named color operation. |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount. |
| `component` | `number | null` | no | The component index. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `other` | `Color4 | null` | no | The second color for `mix`. |
| `space` | `string | null` | no | The color space. |
| `value` | `number | null` | no | The numeric component operand applied to each channel keyframe. |
| `weight` | `number | null` | no | The mixing weight. |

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
complement(color: Color4): Color4
complement(options: ColorComplementOptions): Color4
```

**Options — `ColorComplementOptions`**

Return the color with its HSL hue rotated by 180 degrees.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |

### `darken`

Reduce a color's HSL lightness by the given amount.

```ts
darken(amount: number, color: Color4): Color4
darken(options: ColorDarkenOptions): Color4
```

**Options — `ColorDarkenOptions`**

Reduce a color's HSL lightness by the given amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The operation amount. |
| `color` | `Color4` | yes | The input color. |

### `desaturate`

Reduce a color's HSL saturation by the given amount.

```ts
desaturate(amount: number, color: Color4): Color4
desaturate(options: ColorDesaturateOptions): Color4
```

**Options — `ColorDesaturateOptions`**

Reduce a color's HSL saturation by the given amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The operation amount. |
| `color` | `Color4` | yes | The input color. |

### `fade`

Set a color's alpha channel to the given alpha value.

```ts
fade(alpha: number, color: Color4): Color4
fade(options: ColorFadeOptions): Color4
```

**Options — `ColorFadeOptions`**

Set a color's alpha channel to the given alpha value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number` | yes | The target alpha. |
| `color` | `Color4` | yes | The input color. |

### `fadeIn`

Raise a color's alpha channel by the given amount.

```ts
fadeIn(amount: number, color: Color4): Color4
fadeIn(options: ColorFadeInOptions): Color4
```

**Options — `ColorFadeInOptions`**

Raise a color's alpha channel by the given amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The operation amount. |
| `color` | `Color4` | yes | The input color. |

### `fadeOut`

Lower a color's alpha channel by the given amount.

```ts
fadeOut(amount: number, color: Color4): Color4
fadeOut(options: ColorFadeOutOptions): Color4
```

**Options — `ColorFadeOutOptions`**

Lower a color's alpha channel by the given amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The operation amount. |
| `color` | `Color4` | yes | The input color. |

### `fromSpace`

Convert an (x, y, z, w) tuple from the chosen color space back to a color.

```ts
fromSpace(value: number[]): Color4
fromSpace(value: number[], space: string | null): Color4
fromSpace(options: ColorFromSpaceOptions): Color4
```

**Options — `ColorFromSpaceOptions`**

Convert an (x, y, z, w) tuple from the chosen color space back to a color.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number[]` | yes | The color components in the source space. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `gradient`

Sample a multi-stop gradient at a normalized time in the chosen color space.

```ts
gradient(stops: ColorStopInput[], t: number): Color4
gradient(stops: ColorStopInput[], t: number, repeat: boolean | null): Color4
gradient(stops: ColorStopInput[], t: number, repeat: boolean | null, space: string | null): Color4
gradient(options: ColorGradientOptions): Color4
```

**Options — `ColorGradientOptions`**

Sample a multi-stop gradient at a normalized time in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `stops` | `ColorStopInput[]` | yes | The gradient stops. |
| `t` | `number` | yes | The sample time. |
| `repeat` | `boolean | null` | no | Whether the gradient repeats. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `gradientChannel`

Build a color keyframe channel by sampling a gradient across a time range.

```ts
gradientChannel(stops: ColorStopInput[]): Channel2d
gradientChannel(stops: ColorStopInput[], count: number | null): Channel2d
gradientChannel(stops: ColorStopInput[], count: number | null, end: number | null): Channel2d
gradientChannel(stops: ColorStopInput[], count: number | null, end: number | null, repeat: boolean | null): Channel2d
gradientChannel(stops: ColorStopInput[], count: number | null, end: number | null, repeat: boolean | null, space: string | null): Channel2d
gradientChannel(stops: ColorStopInput[], count: number | null, end: number | null, repeat: boolean | null, space: string | null, start: number | null): Channel2d
gradientChannel(options: ColorGradientChannelOptions): Channel2d
```

**Options — `ColorGradientChannelOptions`**

Build a color keyframe channel by sampling a gradient across a time range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `stops` | `ColorStopInput[]` | yes | The gradient stops. |
| `count` | `number | null` | no | The sample count (default `16`). |
| `end` | `number | null` | no | The range end. |
| `repeat` | `boolean | null` | no | Whether the gradient repeats. |
| `space` | `string | null` | no | The color space (default `rgb`). |
| `start` | `number | null` | no | The range start. |

### `grayscale`

Drop HSL saturation to zero while preserving lightness and alpha.

```ts
grayscale(color: Color4): Color4
grayscale(options: ColorGrayscaleOptions): Color4
```

**Options — `ColorGrayscaleOptions`**

Drop HSL saturation to zero while preserving lightness and alpha.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |

### `invert`

Invert RGB channels while keeping alpha unchanged.

```ts
invert(color: Color4): Color4
invert(options: ColorInvertOptions): Color4
```

**Options — `ColorInvertOptions`**

Invert RGB channels while keeping alpha unchanged.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |

### `lighten`

Raise a color's HSL lightness by the given amount.

```ts
lighten(amount: number, color: Color4): Color4
lighten(options: ColorLightenOptions): Color4
```

**Options — `ColorLightenOptions`**

Raise a color's HSL lightness by the given amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The operation amount. |
| `color` | `Color4` | yes | The input color. |

### `mix`

Blend two colors using a weighted mix that accounts for alpha.

```ts
mix(color: Color4, other: Color4): Color4
mix(color: Color4, other: Color4, space: string | null): Color4
mix(color: Color4, other: Color4, space: string | null, weight: number | null): Color4
mix(options: ColorMixOptions): Color4
```

**Options — `ColorMixOptions`**

Blend two colors using a weighted mix that accounts for alpha.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `other` | `Color4` | yes | The second color. |
| `space` | `string | null` | no | The color space (default `rgb`). |
| `weight` | `number | null` | no | The mixing weight (default `0.5`). |

### `offset`

Add a per-component (x, y, z, w) delta to a color in the chosen color space.

```ts
offset(color: Color4, delta: number[]): Color4
offset(color: Color4, delta: number[], space: string | null): Color4
offset(options: ColorOffsetOptions): Color4
```

**Options — `ColorOffsetOptions`**

Add a per-component (x, y, z, w) delta to a color in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `delta` | `number[]` | yes | The per-component delta. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `offsetChannel`

Offset every keyframe in a color channel by a per-component delta.

```ts
offsetChannel(channel: Channel2d, delta: number[]): Channel2d
offsetChannel(channel: Channel2d, delta: number[], space: string | null): Channel2d
offsetChannel(options: ColorOffsetChannelOptions): Channel2d
```

**Options — `ColorOffsetChannelOptions`**

Offset every keyframe in a color channel by a per-component delta.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The color keyframe channel. |
| `delta` | `number[]` | yes | The per-component delta. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `opacify`

Increase a color's alpha channel by the given amount.

```ts
opacify(amount: number, color: Color4): Color4
opacify(options: ColorOpacifyOptions): Color4
```

**Options — `ColorOpacifyOptions`**

Increase a color's alpha channel by the given amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The operation amount. |
| `color` | `Color4` | yes | The input color. |

### `randomize`

Jitter a color's components within seeded per-component ranges in the chosen space.

```ts
randomize(color: Color4): Color4
randomize(color: Color4, max: number[] | null): Color4
randomize(color: Color4, max: number[] | null, min: number[] | null): Color4
randomize(color: Color4, max: number[] | null, min: number[] | null, seed: number | null): Color4
randomize(color: Color4, max: number[] | null, min: number[] | null, seed: number | null, space: string | null): Color4
randomize(options: ColorRandomizeOptions): Color4
```

**Options — `ColorRandomizeOptions`**

Jitter a color's components within seeded per-component ranges in the chosen space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `max` | `number[] | null` | no | The maximum component offset. |
| `min` | `number[] | null` | no | The minimum component offset. |
| `seed` | `number | null` | no | The deterministic randomization seed. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `randomizeChannel`

Jitter every keyframe of a color channel within seeded per-component ranges.

```ts
randomizeChannel(channel: Channel2d): Channel2d
randomizeChannel(channel: Channel2d, max: number[] | null): Channel2d
randomizeChannel(channel: Channel2d, max: number[] | null, min: number[] | null): Channel2d
randomizeChannel(channel: Channel2d, max: number[] | null, min: number[] | null, seed: number | null): Channel2d
randomizeChannel(channel: Channel2d, max: number[] | null, min: number[] | null, seed: number | null, space: string | null): Channel2d
randomizeChannel(options: ColorRandomizeChannelOptions): Channel2d
```

**Options — `ColorRandomizeChannelOptions`**

Jitter every keyframe of a color channel within seeded per-component ranges.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The color keyframe channel. |
| `max` | `number[] | null` | no | The maximum component offset. |
| `min` | `number[] | null` | no | The minimum component offset. |
| `seed` | `number | null` | no | The deterministic randomization seed. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `rotateHue`

Rotate a color's HSL hue by the given angle in degrees.

```ts
rotateHue(color: Color4, degrees: number): Color4
rotateHue(options: ColorRotateHueOptions): Color4
```

**Options — `ColorRotateHueOptions`**

Rotate a color's HSL hue by the given angle in degrees.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `degrees` | `number` | yes | The hue rotation in degrees. |

### `saturate`

Raise a color's HSL saturation by the given amount.

```ts
saturate(amount: number, color: Color4): Color4
saturate(options: ColorSaturateOptions): Color4
```

**Options — `ColorSaturateOptions`**

Raise a color's HSL saturation by the given amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The operation amount. |
| `color` | `Color4` | yes | The input color. |

### `scale`

Multiply a color's components by a per-component factor in the chosen color space.

```ts
scale(color: Color4, factor: number[]): Color4
scale(color: Color4, factor: number[], space: string | null): Color4
scale(options: ColorScaleOptions): Color4
```

**Options — `ColorScaleOptions`**

Multiply a color's components by a per-component factor in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `factor` | `number[]` | yes | The per-component factor. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `scaleChannel`

Multiply every keyframe of a color channel by a per-component factor.

```ts
scaleChannel(channel: Channel2d, factor: number[]): Channel2d
scaleChannel(channel: Channel2d, factor: number[], space: string | null): Channel2d
scaleChannel(options: ColorScaleChannelOptions): Channel2d
```

**Options — `ColorScaleChannelOptions`**

Multiply every keyframe of a color channel by a per-component factor.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The color keyframe channel. |
| `factor` | `number[]` | yes | The per-component factor. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `setComponent`

Replace one component of a color in the chosen color space.

```ts
setComponent(color: Color4, component: number, value: number): Color4
setComponent(color: Color4, component: number, value: number, space: string | null): Color4
setComponent(options: ColorSetComponentOptions): Color4
```

**Options — `ColorSetComponentOptions`**

Replace one component of a color in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `component` | `number` | yes | The component index. |
| `value` | `number` | yes | The new component value. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `shade`

Mix a color toward black by the given weight.

```ts
shade(color: Color4): Color4
shade(color: Color4, space: string | null): Color4
shade(color: Color4, space: string | null, weight: number | null): Color4
shade(options: ColorShadeOptions): Color4
```

**Options — `ColorShadeOptions`**

Mix a color toward black by the given weight.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `space` | `string | null` | no | The color space (default `rgb`). |
| `weight` | `number | null` | no | The shade weight (default `0.5`). |

### `tint`

Mix a color toward white by the given weight.

```ts
tint(color: Color4): Color4
tint(color: Color4, space: string | null): Color4
tint(color: Color4, space: string | null, weight: number | null): Color4
tint(options: ColorTintOptions): Color4
```

**Options — `ColorTintOptions`**

Mix a color toward white by the given weight.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `space` | `string | null` | no | The color space (default `rgb`). |
| `weight` | `number | null` | no | The tint weight (default `0.5`). |

### `toSpace`

Convert a color to an (x, y, z, w) tuple in the chosen color space.

```ts
toSpace(color: Color4): number[]
toSpace(color: Color4, space: string | null): number[]
toSpace(options: ColorToSpaceOptions): number[]
```

**Options — `ColorToSpaceOptions`**

Convert a color to an (x, y, z, w) tuple in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `space` | `string | null` | no | The color space (default `rgb`). |

### `transparentize`

Decrease a color's alpha channel by the given amount.

```ts
transparentize(amount: number, color: Color4): Color4
transparentize(options: ColorTransparentizeOptions): Color4
```

**Options — `ColorTransparentizeOptions`**

Decrease a color's alpha channel by the given amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amount` | `number` | yes | The operation amount. |
| `color` | `Color4` | yes | The input color. |

### `withAlpha`

Return a color with its alpha channel set to the given value.

```ts
withAlpha(alpha: number, color: Color4): Color4
withAlpha(options: ColorWithAlphaOptions): Color4
```

**Options — `ColorWithAlphaOptions`**

Return a color with its alpha channel set to the given value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number` | yes | The target alpha. |
| `color` | `Color4` | yes | The input color. |
