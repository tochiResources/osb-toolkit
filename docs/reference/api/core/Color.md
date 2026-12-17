# Color

The abstract stateless osbClient `Color` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `adjustHue`

Rotate a color's HSL hue by the given angle in degrees.

```ts
static adjustHue(color: Color4, degrees: number): Color4
static adjustHue(options: ColorAdjustHueOptions): Color4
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
static apply(color: Color4, op: ColorApplyOp): Color4
static apply(color: Color4, op: ColorApplyOp, alpha: number | null): Color4
static apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null): Color4
static apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null): Color4
static apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null): Color4
static apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null): Color4
static apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null): Color4
static apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null, value: number | null): Color4
static apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null, value: number | null, weight: number | null): Color4
static apply(options: ColorApplyOptions): Color4
```

**Options — `ColorApplyOptions`**

Apply a named color operation to a single color.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `op` | `ColorApplyOp` | yes | The named color operation. |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount. |
| `component` | `number | null` | no | The component index. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `other` | `Color4 | null` | no | The second color for `mix`. |
| `space` | `ColorSpace | null` | no | The color space. |
| `value` | `number | null` | no | The numeric component operand for the color operation. |
| `weight` | `number | null` | no | The mixing weight. |

### `applyChannel`

Apply a named color operation to every keyframe in a color channel.

```ts
static applyChannel(channel: Channel2d, op: ColorApplyOp): Channel2d
static applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null): Channel2d
static applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null): Channel2d
static applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null): Channel2d
static applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null): Channel2d
static applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null): Channel2d
static applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null): Channel2d
static applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null, value: number | null): Channel2d
static applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null, value: number | null, weight: number | null): Channel2d
static applyChannel(options: ColorApplyChannelOptions): Channel2d
```

**Options — `ColorApplyChannelOptions`**

Apply a named color operation to every keyframe in a color channel.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The color keyframe channel. |
| `op` | `ColorApplyOp` | yes | The named color operation. |
| `alpha` | `number | null` | no | The target alpha. |
| `amount` | `number | null` | no | The operation amount. |
| `component` | `number | null` | no | The component index. |
| `degrees` | `number | null` | no | The hue rotation in degrees. |
| `other` | `Color4 | null` | no | The second color for `mix`. |
| `space` | `ColorSpace | null` | no | The color space. |
| `value` | `number | null` | no | The numeric component operand applied to each channel keyframe. |
| `weight` | `number | null` | no | The mixing weight. |

### `call`

Dispatch a raw color helper by name.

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

### `complement`

Return the color with its HSL hue rotated by 180 degrees.

```ts
static complement(color: Color4): Color4
static complement(options: ColorComplementOptions): Color4
```

**Options — `ColorComplementOptions`**

Return the color with its HSL hue rotated by 180 degrees.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |

### `darken`

Reduce a color's HSL lightness by the given amount.

```ts
static darken(amount: number, color: Color4): Color4
static darken(options: ColorDarkenOptions): Color4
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
static desaturate(amount: number, color: Color4): Color4
static desaturate(options: ColorDesaturateOptions): Color4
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
static fade(alpha: number, color: Color4): Color4
static fade(options: ColorFadeOptions): Color4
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
static fadeIn(amount: number, color: Color4): Color4
static fadeIn(options: ColorFadeInOptions): Color4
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
static fadeOut(amount: number, color: Color4): Color4
static fadeOut(options: ColorFadeOutOptions): Color4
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
static fromSpace(value: Vector4): Color4
static fromSpace(value: Vector4, space: ColorSpace | null): Color4
static fromSpace(options: ColorFromSpaceOptions): Color4
```

**Options — `ColorFromSpaceOptions`**

Convert an (x, y, z, w) tuple from the chosen color space back to a color.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector4` | yes | The color components in the source space. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `gradient`

Sample a multi-stop gradient at a normalized time in the chosen color space.

```ts
static gradient(stops: ColorStop[], t: number): Color4
static gradient(stops: ColorStop[], t: number, repeat: boolean | null): Color4
static gradient(stops: ColorStop[], t: number, repeat: boolean | null, space: ColorSpace | null): Color4
static gradient(options: ColorGradientOptions): Color4
```

**Options — `ColorGradientOptions`**

Sample a multi-stop gradient at a normalized time in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `stops` | `ColorStop[]` | yes | The gradient stops. |
| `t` | `number` | yes | The sample time. |
| `repeat` | `boolean | null` | no | Whether the gradient repeats. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `gradientChannel`

Build a color keyframe channel by sampling a gradient across a time range.

```ts
static gradientChannel(stops: ColorStop[]): Channel2d
static gradientChannel(stops: ColorStop[], count: number | null): Channel2d
static gradientChannel(stops: ColorStop[], count: number | null, end: number | null): Channel2d
static gradientChannel(stops: ColorStop[], count: number | null, end: number | null, repeat: boolean | null): Channel2d
static gradientChannel(stops: ColorStop[], count: number | null, end: number | null, repeat: boolean | null, space: ColorSpace | null): Channel2d
static gradientChannel(stops: ColorStop[], count: number | null, end: number | null, repeat: boolean | null, space: ColorSpace | null, start: number | null): Channel2d
static gradientChannel(options: ColorGradientChannelOptions): Channel2d
```

**Options — `ColorGradientChannelOptions`**

Build a color keyframe channel by sampling a gradient across a time range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `stops` | `ColorStop[]` | yes | The gradient stops. |
| `count` | `number | null` | no | The sample count (default `16`). |
| `end` | `number | null` | no | The range end. |
| `repeat` | `boolean | null` | no | Whether the gradient repeats. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |
| `start` | `number | null` | no | The range start. |

### `grayscale`

Drop HSL saturation to zero while preserving lightness and alpha.

```ts
static grayscale(color: Color4): Color4
static grayscale(options: ColorGrayscaleOptions): Color4
```

**Options — `ColorGrayscaleOptions`**

Drop HSL saturation to zero while preserving lightness and alpha.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |

### `invert`

Invert RGB channels while keeping alpha unchanged.

```ts
static invert(color: Color4): Color4
static invert(options: ColorInvertOptions): Color4
```

**Options — `ColorInvertOptions`**

Invert RGB channels while keeping alpha unchanged.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |

### `lighten`

Raise a color's HSL lightness by the given amount.

```ts
static lighten(amount: number, color: Color4): Color4
static lighten(options: ColorLightenOptions): Color4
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
static mix(color: Color4, other: Color4): Color4
static mix(color: Color4, other: Color4, space: ColorSpace | null): Color4
static mix(color: Color4, other: Color4, space: ColorSpace | null, weight: number | null): Color4
static mix(options: ColorMixOptions): Color4
```

**Options — `ColorMixOptions`**

Blend two colors using a weighted mix that accounts for alpha.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `other` | `Color4` | yes | The second color. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |
| `weight` | `number | null` | no | The mixing weight (default `0.5`). |

### `offset`

Add a per-component (x, y, z, w) delta to a color in the chosen color space.

```ts
static offset(color: Color4, delta: Vector4): Color4
static offset(color: Color4, delta: Vector4, space: ColorSpace | null): Color4
static offset(options: ColorOffsetOptions): Color4
```

**Options — `ColorOffsetOptions`**

Add a per-component (x, y, z, w) delta to a color in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `delta` | `Vector4` | yes | The per-component delta. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `offsetChannel`

Offset every keyframe in a color channel by a per-component delta.

```ts
static offsetChannel(channel: Channel2d, delta: Vector4): Channel2d
static offsetChannel(channel: Channel2d, delta: Vector4, space: ColorSpace | null): Channel2d
static offsetChannel(options: ColorOffsetChannelOptions): Channel2d
```

**Options — `ColorOffsetChannelOptions`**

Offset every keyframe in a color channel by a per-component delta.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The color keyframe channel. |
| `delta` | `Vector4` | yes | The per-component delta. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `opacify`

Increase a color's alpha channel by the given amount.

```ts
static opacify(amount: number, color: Color4): Color4
static opacify(options: ColorOpacifyOptions): Color4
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
static randomize(color: Color4): Color4
static randomize(color: Color4, max: Vector4 | null): Color4
static randomize(color: Color4, max: Vector4 | null, min: Vector4 | null): Color4
static randomize(color: Color4, max: Vector4 | null, min: Vector4 | null, seed: number | null): Color4
static randomize(color: Color4, max: Vector4 | null, min: Vector4 | null, seed: number | null, space: ColorSpace | null): Color4
static randomize(options: ColorRandomizeOptions): Color4
```

**Options — `ColorRandomizeOptions`**

Jitter a color's components within seeded per-component ranges in the chosen space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `max` | `Vector4 | null` | no | The maximum component offset. |
| `min` | `Vector4 | null` | no | The minimum component offset. |
| `seed` | `number | null` | no | The deterministic randomization seed. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `randomizeChannel`

Jitter every keyframe of a color channel within seeded per-component ranges.

```ts
static randomizeChannel(channel: Channel2d): Channel2d
static randomizeChannel(channel: Channel2d, max: Vector4 | null): Channel2d
static randomizeChannel(channel: Channel2d, max: Vector4 | null, min: Vector4 | null): Channel2d
static randomizeChannel(channel: Channel2d, max: Vector4 | null, min: Vector4 | null, seed: number | null): Channel2d
static randomizeChannel(channel: Channel2d, max: Vector4 | null, min: Vector4 | null, seed: number | null, space: ColorSpace | null): Channel2d
static randomizeChannel(options: ColorRandomizeChannelOptions): Channel2d
```

**Options — `ColorRandomizeChannelOptions`**

Jitter every keyframe of a color channel within seeded per-component ranges.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The color keyframe channel. |
| `max` | `Vector4 | null` | no | The maximum component offset. |
| `min` | `Vector4 | null` | no | The minimum component offset. |
| `seed` | `number | null` | no | The deterministic randomization seed. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `rotateHue`

Rotate a color's HSL hue by the given angle in degrees.

```ts
static rotateHue(color: Color4, degrees: number): Color4
static rotateHue(options: ColorRotateHueOptions): Color4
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
static saturate(amount: number, color: Color4): Color4
static saturate(options: ColorSaturateOptions): Color4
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
static scale(color: Color4, factor: Vector4): Color4
static scale(color: Color4, factor: Vector4, space: ColorSpace | null): Color4
static scale(options: ColorScaleOptions): Color4
```

**Options — `ColorScaleOptions`**

Multiply a color's components by a per-component factor in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `factor` | `Vector4` | yes | The per-component factor. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `scaleChannel`

Multiply every keyframe of a color channel by a per-component factor.

```ts
static scaleChannel(channel: Channel2d, factor: Vector4): Channel2d
static scaleChannel(channel: Channel2d, factor: Vector4, space: ColorSpace | null): Channel2d
static scaleChannel(options: ColorScaleChannelOptions): Channel2d
```

**Options — `ColorScaleChannelOptions`**

Multiply every keyframe of a color channel by a per-component factor.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The color keyframe channel. |
| `factor` | `Vector4` | yes | The per-component factor. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `setComponent`

Replace one component of a color in the chosen color space.

```ts
static setComponent(color: Color4, component: number, value: number): Color4
static setComponent(color: Color4, component: number, value: number, space: ColorSpace | null): Color4
static setComponent(options: ColorSetComponentOptions): Color4
```

**Options — `ColorSetComponentOptions`**

Replace one component of a color in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `component` | `number` | yes | The component index. |
| `value` | `number` | yes | The new component value. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `shade`

Mix a color toward black by the given weight.

```ts
static shade(color: Color4): Color4
static shade(color: Color4, space: ColorSpace | null): Color4
static shade(color: Color4, space: ColorSpace | null, weight: number | null): Color4
static shade(options: ColorShadeOptions): Color4
```

**Options — `ColorShadeOptions`**

Mix a color toward black by the given weight.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |
| `weight` | `number | null` | no | The shade weight (default `0.5`). |

### `tint`

Mix a color toward white by the given weight.

```ts
static tint(color: Color4): Color4
static tint(color: Color4, space: ColorSpace | null): Color4
static tint(color: Color4, space: ColorSpace | null, weight: number | null): Color4
static tint(options: ColorTintOptions): Color4
```

**Options — `ColorTintOptions`**

Mix a color toward white by the given weight.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |
| `weight` | `number | null` | no | The tint weight (default `0.5`). |

### `toSpace`

Convert a color to an (x, y, z, w) tuple in the chosen color space.

```ts
static toSpace(color: Color4): number[]
static toSpace(color: Color4, space: ColorSpace | null): number[]
static toSpace(options: ColorToSpaceOptions): number[]
```

**Options — `ColorToSpaceOptions`**

Convert a color to an (x, y, z, w) tuple in the chosen color space.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `space` | `ColorSpace | null` | no | The color space (default `rgb`). |

### `transparentize`

Decrease a color's alpha channel by the given amount.

```ts
static transparentize(amount: number, color: Color4): Color4
static transparentize(options: ColorTransparentizeOptions): Color4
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
static withAlpha(alpha: number, color: Color4): Color4
static withAlpha(options: ColorWithAlphaOptions): Color4
```

**Options — `ColorWithAlphaOptions`**

Return a color with its alpha channel set to the given value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `alpha` | `number` | yes | The target alpha. |
| `color` | `Color4` | yes | The input color. |
