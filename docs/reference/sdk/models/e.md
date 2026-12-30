---
title: Models · E
outline: [2]
---

# Models · E

## Easing {#Easing}

A named easing wrapper used by contract factory helpers.

| Name                                                                                  | Type                                           | Required | Description                                                                                                                    |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go) | `number`                                       |          | How strong the easing should be (`>1` strengthens the deviation from linear, `<1` relaxes it toward linear; `1` is unchanged). |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)         | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The named easing function.                                                                                                     |

## EasingAmplifyBezierRequest {#EasingAmplifyBezierRequest}

Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.

| Name                                                                            | Type               | Required | Description                             |
| ------------------------------------------------------------------------------- | ------------------ | -------- | --------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null` |          | The amplification amount (default `2`). |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`           | yes      | The normalized time.                    |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go)         | `number`           | yes      | The cubic-bezier x1 control point.      |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go)         | `number`           | yes      | The cubic-bezier x2 control point.      |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go)         | `number`           | yes      | The cubic-bezier y1 control point.      |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go)         | `number`           | yes      | The cubic-bezier y2 control point.      |

## EasingAmplifyEasingRequest {#EasingAmplifyEasingRequest}

Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.

| Name                                                                            | Type                                           | Required | Description               |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                       | yes      | The amplification amount. |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.      |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time.      |

## EasingBake {#EasingBake}

Converts selected command easings into plain linear commands sampled along
their easing curve, so output no longer depends on runtime easing evaluation.

| Name                                                                                                           | Type                                                                     | Required | Description                                                           |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | --------------------------------------------------------------------- |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                            | `integer` \| `null`                                                      |          | Decimal places each sampled value is rounded to.                      |
| `enabled` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Enabled` (C#, Go)                              | `boolean` \| `null`                                                      |          | Whether the conversion is enabled (default `true`).                   |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)                                  | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | Command kinds to convert; empty converts every command kind.          |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)                                    | [EasingBakeMode](/reference/sdk/models/e#EasingBakeMode) \| `null`       |          | Which easing kinds to convert (default `both`).                       |
| `namedEasings` (TypeScript, WebAssembly, Java, Python) · `NamedEasings` (C#, Go) · `named_easings` (Rust, C++) | [OsbEasing](/reference/sdk/models/o#OsbEasing)[]                         |          | Restrict named-easing conversion to these named easings (empty: all). |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)             | `number` \| `null`                                                       |          | Sample step in milliseconds for the baked commands.                   |

## EasingBakeMode {#EasingBakeMode}

Which easing kinds [`EasingBake`] converts into sampled linear commands.

One of `"named"`, `"cubicBezier"`, `"both"`.

## EasingBezierValueRequest {#EasingBezierValueRequest}

Evaluate a cubic-bezier easing curve at normalized time t.

| Name                                                                    | Type     | Required | Description                        |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------------------- |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)   | `number` | yes      | The normalized time.               |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go) | `number` | yes      | The cubic-bezier x1 control point. |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go) | `number` | yes      | The cubic-bezier x2 control point. |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go) | `number` | yes      | The cubic-bezier y1 control point. |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go) | `number` | yes      | The cubic-bezier y2 control point. |

## EasingBlendEasingRequest {#EasingBlendEasingRequest}

Blend the outputs of two easing functions by an amount in 0..1.

| Name                                                                            | Type                                           | Required | Description                       |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go)           | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The first easing.                 |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null`                             |          | The blend amount (default `0.5`). |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go)           | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The second easing.                |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time.              |

## EasingComposeEasingRequest {#EasingComposeEasingRequest}

Compose two easing functions as outer(inner(t)).

| Name                                                                          | Type                                           | Required | Description          |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `inner` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Inner` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The inner easing.    |
| `outer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Outer` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The outer easing.    |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)         | `number`                                       | yes      | The normalized time. |

## EasingIntensity {#EasingIntensity}

Sets the easing intensity of generated commands.

| Name                                                                                  | Type                                                                     | Required | Description                                                 |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ----------------------------------------------------------- |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go) | `number`                                                                 | yes      | The easing intensity (`1` is the plain easing).             |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to re-ease; empty re-eases every command. |

## EasingIntensityCreateRequest {#EasingIntensityCreateRequest}

`Generator.createEasingIntensity`: build an easing intensity.

| Name                                                                                  | Type                                                                     | Required | Description                                            |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------ |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go) | `number`                                                                 | yes      | The easing intensity.                                  |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to re-ease (default: every command). |

## EasingMirrorEasingRequest {#EasingMirrorEasingRequest}

Mirror an easing about t = 0.5 while keeping the endpoints fixed.

| Name                                                                            | Type                                           | Required | Description          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time. |

## EasingPingPongEasingRequest {#EasingPingPongEasingRequest}

Run an easing forward over the first half and backward over the second.

| Name                                                                            | Type                                           | Required | Description          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time. |

## EasingRemapEasingRequest {#EasingRemapEasingRequest}

Evaluate a piecewise easing remap defined by segments.

| Name                                                                                | Type                                                     | Required | Description                   |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------------------------- |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go) | [EasingSegment](/reference/sdk/models/e#EasingSegment)[] | yes      | The piecewise remap segments. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)               | `number`                                                 | yes      | The normalized time.          |

## EasingRepeatEasingRequest {#EasingRepeatEasingRequest}

Tile an easing function a number of times across normalized time.

| Name                                                                            | Type                                           | Required | Description                     |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer` \| `null`                            |          | The repeat count (default `2`). |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.            |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time.            |

## EasingResult {#EasingResult}

An easing function applied to a normalized time.

| Name                                                                          | Type     | Required | Description                               |
| ----------------------------------------------------------------------------- | -------- | -------- | ----------------------------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The eased progress at the requested time. |

## EasingReverseEasingRequest {#EasingReverseEasingRequest}

Time-reverse an easing function while keeping the endpoints fixed.

| Name                                                                            | Type                                           | Required | Description          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time. |

## EasingSampleBezierRequest {#EasingSampleBezierRequest}

Sample a cubic-bezier easing curve into a list of values.

| Name                                                                          | Type                | Required | Description                        |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go) | `integer` \| `null` |          | The sample count (default `8`).    |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go)       | `number`            | yes      | The cubic-bezier x1 control point. |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go)       | `number`            | yes      | The cubic-bezier x2 control point. |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go)       | `number`            | yes      | The cubic-bezier y1 control point. |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go)       | `number`            | yes      | The cubic-bezier y2 control point. |

## EasingSampleEasingRequest {#EasingSampleEasingRequest}

Sample a named easing function into a list of evenly spaced values.

| Name                                                                            | Type                                           | Required | Description                     |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer` \| `null`                            |          | The sample count (default `8`). |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.            |

## EasingSegment {#EasingSegment}

A piecewise easing remap segment.

| Name                                                                            | Type                                                     | Required | Description                            |
| ------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | -------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) \| `null` |          | The easing applied inside the segment. |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)       | `number`                                                 | yes      | The segment end in normalized time.    |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)     | `number`                                                 | yes      | The output value at start.             |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)   | `number`                                                 | yes      | The segment start in normalized time.  |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)         | `number`                                                 | yes      | The output value at end.               |

## EasingStaggerEasingRequest {#EasingStaggerEasingRequest}

Return the stagger offset for an element index and step.

| Name                                                                          | Type      | Required | Description        |
| ----------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The stagger index. |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)   | `number`  | yes      | The stagger step.  |

## EasingStretchEasingRequest {#EasingStretchEasingRequest}

Evaluate an easing over a subrange by remapping normalized time before applying it.

| Name                                                                            | Type                                           | Required | Description            |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ---------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.   |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)     | `number`                                       | yes      | The remap range start. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time.   |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)         | `number`                                       | yes      | The remap range end.   |

## EasingValue {#EasingValue}

The easing accepted by storyboard commands: a named easing or a custom
CSS-style cubic-bezier curve.

One of [OsbEasing](/reference/sdk/models/o#OsbEasing), [CubicBezierEasing](/reference/sdk/models/c#CubicBezierEasing), [Easing](/reference/sdk/models/e#Easing).

## EasingValueRequest {#EasingValueRequest}

A named-or-custom easing evaluation request.

| Name                                                                            | Type                                               | Required | Description                                       |
| ------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function or custom cubic-bezier curve. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                           | yes      | The normalized time in `0.0..=1.0`.               |

## Effect {#Effect}

One configured effect (an effect instance with its parameters).

| Name                                                                                                        | Type                                               | Required | Description                                                                                                                      |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++) | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] |          | The time spans the effect is active in (empty means always active).                                                              |
| `category` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Category` (C#, Go)                         | `string`                                           |          | The effect category (the Effects & Presets group, for example `Blur & Sharpen`, `Color Correction` or `Generate`).               |
| `effectType` (TypeScript, WebAssembly, Java, Python) · `EffectType` (C#, Go) · `effect_type` (Rust, C++)    | `string`                                           |          | The effect family/type slug (for example `gaussianBlur` or `fill`).                                                              |
| `enabled` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Enabled` (C#, Go)                           | `boolean`                                          |          | Whether the effect is enabled.                                                                                                   |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                                     | `string`                                           |          | The stable effect id (`ec.<category>.<slug>` or an After Effects match name when the effect came from an After Effects project). |
| `matchName` (TypeScript, WebAssembly, Java, Python) · `MatchName` (C#, Go) · `match_name` (Rust, C++)       | `string`                                           |          | The After Effects match name (for example `ADBE Fill`), when known.                                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string`                                           |          | The display name (for example `Gaussian Blur` or `Fill`).                                                                        |
| `params` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Params` (C#, Go)                             | `object` \| `null`                                 |          | Configured parameters keyed by parameter id or name.                                                                             |

## EffectLayer {#EffectLayer}

A layer bound to the effect-layer model (raw storyboard layer handle).

| Name                                                                                               | Type                                         | Required | Description                                        |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                  | [Effect](/reference/sdk/models/e#Effect)[]   |          | The effects attached to the layer.                 |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                    | yes      | The storyboard layer handle.                       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string`                                     |          | The layer name.                                    |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) |          | The osu! layer the layer's objects are written to. |

## EffectLayer2d {#EffectLayer2d}

A storyboard layer bound to the 2D effect-layer model.

| Name                                                                              | Type                                       | Required | Description                        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ---------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)[] |          | The effects attached to the layer. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The storyboard layer value.        |

## EffectLayer2dAddEffectsRequest {#EffectLayer2dAddEffectsRequest}

Add several effects to a 2D layer (`EffectLayer2d.addEffects`).

| Name                                                                              | Type                                       | Required | Description             |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)[] | yes      | The effects to add.     |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value. |

## EffectLayer2dAddRequest {#EffectLayer2dAddRequest}

Add one effect to a 2D layer (`EffectLayer2d.addEffect`).

| Name                                                                            | Type                                       | Required | Description                                         |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------------------------------- |
| `effect` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effect` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)   | yes      | The effect to add.                                  |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer` \| `null`                        |          | An optional insertion index (appends when omitted). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value.                             |

## EffectLayer2dGetEffectsRequest {#EffectLayer2dGetEffectsRequest}

Read the effects on a 2D layer (`EffectLayer2d.getEffects`).

| Name                                                                          | Type                                       | Required | Description             |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value. |

## EffectLayer2dGetRequest {#EffectLayer2dGetRequest}

Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).

| Name                                                                          | Type                                       | Required | Description                  |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer`                                  | yes      | The effect index to look up. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value.      |

## EffectLayer2dRemoveEffectsRequest {#EffectLayer2dRemoveEffectsRequest}

Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).

| Name                                                                              | Type                                       | Required | Description                   |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                | yes      | The effect indexes to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value.       |

## EffectLayer2dRemoveRequest {#EffectLayer2dRemoveRequest}

Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).

| Name                                                                          | Type                                       | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer`                                  | yes      | The effect index to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The target layer value.     |

## EffectLayer3d {#EffectLayer3d}

A storyboard layer bound to the 3D effect-layer model.

| Name                                                                              | Type                                       | Required | Description                        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ---------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)[] |          | The effects attached to the layer. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The storyboard layer value.        |

## EffectLayer3dAddEffectsRequest {#EffectLayer3dAddEffectsRequest}

Add several effects to a 3D layer (`EffectLayer3d.addEffects`).

| Name                                                                              | Type                                       | Required | Description             |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)[] | yes      | The effects to add.     |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The target layer value. |

## EffectLayer3dAddRequest {#EffectLayer3dAddRequest}

Add one effect to a 3D layer (`EffectLayer3d.addEffect`).

| Name                                                                            | Type                                       | Required | Description                                         |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------------------------------- |
| `effect` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effect` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)   | yes      | The effect to add.                                  |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer` \| `null`                        |          | An optional insertion index (appends when omitted). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The target layer value.                             |

## EffectLayer3dGetEffectsRequest {#EffectLayer3dGetEffectsRequest}

Read the effects on a 3D layer (`EffectLayer3d.getEffects`).

| Name                                                                          | Type                                       | Required | Description             |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The target layer value. |

## EffectLayer3dGetRequest {#EffectLayer3dGetRequest}

Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).

| Name                                                                          | Type                                       | Required | Description                  |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer`                                  | yes      | The effect index to look up. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The target layer value.      |

## EffectLayer3dRemoveEffectsRequest {#EffectLayer3dRemoveEffectsRequest}

Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).

| Name                                                                              | Type                                       | Required | Description                   |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                | yes      | The effect indexes to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The target layer value.       |

## EffectLayer3dRemoveRequest {#EffectLayer3dRemoveRequest}

Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).

| Name                                                                          | Type                                       | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer`                                  | yes      | The effect index to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The target layer value.     |

## EffectLayerAddEffectsRequest {#EffectLayerAddEffectsRequest}

Add several effects to a layer handle (`EffectLayer.addEffects`).

| Name                                                                              | Type                                       | Required | Description              |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)[] | yes      | The effects to add.      |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | `integer`                                  |          | The target layer handle. |

## EffectLayerAddRequest {#EffectLayerAddRequest}

Add one effect to a layer handle (`EffectLayer.addEffect`).

| Name                                                                            | Type                                     | Required | Description                                         |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------------------------------------- |
| `effect` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effect` (C#, Go) | [Effect](/reference/sdk/models/e#Effect) | yes      | The effect to add.                                  |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer` \| `null`                      |          | An optional insertion index (appends when omitted). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer`                                |          | The target layer handle.                            |

## EffectLayerCreateRequest {#EffectLayerCreateRequest}

Create an effect layer (or resolve an existing layer bound to the
effect-layer model).

| Name                                                                                                        | Type                                                   | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up.                                                        |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use. |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer.                    |

## EffectLayerGetEffectsRequest {#EffectLayerGetEffectsRequest}

Read the effects on a layer handle (`EffectLayer.getEffects`).

| Name                                                                          | Type      | Required | Description              |
| ----------------------------------------------------------------------------- | --------- | -------- | ------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` |          | The target layer handle. |

## EffectLayerGetRequest {#EffectLayerGetRequest}

Look up one effect on a layer handle (`EffectLayer.getEffect`).

| Name                                                                          | Type      | Required | Description                  |
| ----------------------------------------------------------------------------- | --------- | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The effect index to look up. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` |          | The target layer handle.     |

## EffectLayerRemoveEffectsRequest {#EffectLayerRemoveEffectsRequest}

Remove several effects from a layer handle (`EffectLayer.removeEffects`).

| Name                                                                              | Type        | Required | Description                   |
| --------------------------------------------------------------------------------- | ----------- | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[] | yes      | The effect indexes to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | `integer`   |          | The target layer handle.      |

## EffectLayerRemoveRequest {#EffectLayerRemoveRequest}

Remove one effect from a layer handle (`EffectLayer.removeEffect`).

| Name                                                                          | Type      | Required | Description                 |
| ----------------------------------------------------------------------------- | --------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The effect index to remove. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` |          | The target layer handle.    |

## EffectsResult {#EffectsResult}

A list of configured effects.

| Name                                                                              | Type                                       | Required | Description                      |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go) | [Effect](/reference/sdk/models/e#Effect)[] |          | The effects in attachment order. |

## EllipseRequest {#EllipseRequest}

An ellipse sampling request.

| Name                                                                                            | Type                                       | Required | Description                          |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------ |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                 | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The ellipse centre.                  |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                   | `integer` \| `null`                        |          | The number of points (default `64`). |
| `radiusX` (TypeScript, WebAssembly, Java, Python) · `RadiusX` (C#, Go) · `radius_x` (Rust, C++) | `number`                                   | yes      | The horizontal radius.               |
| `radiusY` (TypeScript, WebAssembly, Java, Python) · `RadiusY` (C#, Go) · `radius_y` (Rust, C++) | `number`                                   | yes      | The vertical radius.                 |

## EncodeVideoRequest {#EncodeVideoRequest}

An image-sequence encoding request (frames -&gt; video).

| Name                                                                                                           | Type                                                         | Required | Description                                                                                             |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------- |
| `codec` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Codec` (C#, Go)                                  | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`   |          | The video codec (default `libx264`).                                                                    |
| `crf` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Crf` (C#, Go)                                      | `integer` \| `null`                                          |          | The constant-rate-factor quality (`0`-`51`; lower is better).                                           |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)       | `string` \| `null`                                           |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).                         |
| `ffprobePath` (TypeScript, WebAssembly, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++)    | `string` \| `null`                                           |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`). |
| `fps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fps` (C#, Go)                                      | `number`                                                     | yes      | The frame rate.                                                                                         |
| `inputPattern` (TypeScript, WebAssembly, Java, Python) · `InputPattern` (C#, Go) · `input_pattern` (Rust, C++) | `string`                                                     | yes      | The input filename pattern (e.g. `frames/frame_%04d.png`).                                              |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                | `string`                                                     | yes      | The output video path.                                                                                  |
| `pixelFormat` (TypeScript, WebAssembly, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)    | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `yuv420p`).                                                            |

## EngineConfigureMemoryRequest {#EngineConfigureMemoryRequest}

`Engine.configureMemory`: the limits to change; absent fields keep their value.

| Name                                                                                                               | Type                | Required | Description                                                                           |
| ------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ------------------------------------------------------------------------------------- |
| `cacheBytes` (TypeScript, WebAssembly, Java, Python) · `CacheBytes` (C#, Go) · `cache_bytes` (Rust, C++)           | `integer` \| `null` |          | The most bytes the in-memory caches keep (`0` disables them).                         |
| `recycleBytes` (TypeScript, WebAssembly, Java, Python) · `RecycleBytes` (C#, Go) · `recycle_bytes` (Rust, C++)     | `integer` \| `null` |          | Release memory once an idle runtime retains at least this many bytes (`0` = never).   |
| `recycleIdleMs` (TypeScript, WebAssembly, Java, Python) · `RecycleIdleMs` (C#, Go) · `recycle_idle_ms` (Rust, C++) | `integer` \| `null` |          | How long the runtime must be idle before that release, in milliseconds (`0` = never). |

## ErrorResult {#ErrorResult}

The error envelope returned when an operation fails.

| Name                                                                          | Type     | Required | Description                     |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------------------- |
| `error` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Error` (C#, Go) | `string` | yes      | A human-readable error message. |

## ExportedSegment {#ExportedSegment}

One segment written by a storyboard export.

| Name                                                                                | Type      | Required | Description                                                  |
| ----------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------------------ |
| `duration` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Duration` (C#, Go) | `number`  | yes      | The segment's duration in seconds.                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number`  | yes      | The resolved end time in seconds (beatmap/audio timeline).   |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)     | `integer` | yes      | The number of frames rendered.                               |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)     | `string`  | yes      | The video/GIF file or the frame directory written.           |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number`  | yes      | The resolved start time in seconds (beatmap/audio timeline). |

## ExportOsbRequest {#ExportOsbRequest}

A direct `.osb` export request from raw text.

| Name                                                                                                                 | Type                                                               | Required | Description                              |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ---------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings.         |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | `string`                                                           | yes      | The `.osb` storyboard text to re-export. |

## ExportOsuRequest {#ExportOsuRequest}

A request to export a beatmap as `.osu` text.

| Name                                                                              | Type                                       | Required | Description               |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap to serialize. |

## ExportOsuResult {#ExportOsuResult}

The exported `.osu` text.

| Name                                                                        | Type     | Required | Description                 |
| --------------------------------------------------------------------------- | -------- | -------- | --------------------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The serialized `.osu` text. |

## ExportSegment {#ExportSegment}

A time range of a storyboard export (`Media.exportStoryboardVideo`,
`Media.exportStoryboardGIF`, `Media.exportStoryboardFrames`).

| Name                                                                            | Type               | Required | Description                                                                                                                                                                               |
| ------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)       | `number` \| `null` |          | The end time in seconds, like the request's `end` (default: the request's `end`).                                                                                                         |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` \| `null` |          | This segment's video/GIF file or frame directory (default: the request's output with a `_01`, `_02`, ... suffix for files, or a `segment_01`, `segment_02`, ... subdirectory for frames). |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)   | `number` \| `null` |          | The start time in seconds, like the request's `start` (default: the request's `start`).                                                                                                   |

## ExportSettings {#ExportSettings}

Writer/export controls for `.osb` text output.

| Name                                                                                                                      | Type                | Required | Description                                                                                                                        |
| ------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++)               | `boolean` \| `null` |          | Detect consistently repeating commands and export them as loop groups (default `true`; `false` keeps the authored command layout). |
| `numberFormat` (TypeScript, WebAssembly, Java, Python) · `NumberFormat` (C#, Go) · `number_format` (Rust, C++)            | `string` \| `null`  |          | Optional number format pattern (`F2` or `0.###`-style).                                                                            |
| `numberPrecision` (TypeScript, WebAssembly, Java, Python) · `NumberPrecision` (C#, Go) · `number_precision` (Rust, C++)   | `integer` \| `null` |          | Maximum decimal places for formatted numbers.                                                                                      |
| `optimiseSprites` (TypeScript, WebAssembly, Java, Python) · `OptimiseSprites` (C#, Go) · `optimise_sprites` (Rust, C++)   | `boolean` \| `null` |          | Split sprites whose command count exceeds `commandSplitThreshold` (default `false`).                                               |
| `useFloatForMove` (TypeScript, WebAssembly, Java, Python) · `UseFloatForMove` (C#, Go) · `use_float_for_move` (Rust, C++) | `boolean` \| `null` |          | Emit move coordinates as floats (`false` rounds them to integers).                                                                 |
| `useFloatForTime` (TypeScript, WebAssembly, Java, Python) · `UseFloatForTime` (C#, Go) · `use_float_for_time` (Rust, C++) | `boolean` \| `null` |          | Emit command/sample times as floats (`false` truncates to whole ms).                                                               |

## ExportStoryboardRequest {#ExportStoryboardRequest}

A direct `.osb` export request from a storyboard model.

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard model to export.  |

## ExtractAudioRequest {#ExtractAudioRequest}

An audio-extraction request (media -&gt; audio file).

| Name                                                                                                     | Type               | Required | Description                                                                     |
| -------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------- |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++) | `string` \| `null` |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`). |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go)                            | `string`           | yes      | The input media path.                                                           |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                          | `string`           | yes      | The output audio path (its extension selects the format).                       |

## ExtractFramesRequest {#ExtractFramesRequest}

A frame-extraction request (video -&gt; image sequence).

| Name                                                                                                        | Type                                                         | Required | Description                                                                     |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                               | `integer` \| `null`                                          |          | The maximum number of frames to extract.                                        |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                   | `number` \| `null`                                           |          | The end time in seconds (exclusive).                                            |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)    | `string` \| `null`                                           |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`). |
| `fps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fps` (C#, Go)                                   | `number` \| `null`                                           |          | The sampling rate (frames per second); defaults to the source rate.             |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                             | `integer` \| `null`                                          |          | Scale frames to this height.                                                    |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go)                               | `string`                                                     | yes      | The input media path.                                                           |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++)       | `string`                                                     | yes      | The directory to write frames into.                                             |
| `pixelFormat` (TypeScript, WebAssembly, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++) | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `png` for frames).                             |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                               | `number` \| `null`                                           |          | The start time in seconds.                                                      |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                               | `integer` \| `null`                                          |          | Scale frames to this width.                                                     |
