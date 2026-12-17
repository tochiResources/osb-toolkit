# ControlPoint

The abstract runtime osbClient `ControlPoint` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `bpm`

Return the control point's effective beats per minute.

```ts
bpm(): number
```

### `isInherited`

Return whether the control point is inherited rather than a red timing point.

```ts
isInherited(): boolean
```

### `configure`

Update the control point runtime value's fields and return it.

```ts
configure(): ControlPoint
configure(isKiai: boolean | null): ControlPoint
configure(isKiai: boolean | null, time: number | null): ControlPoint
configure(isKiai: boolean | null, time: number | null, volume: number | null): ControlPoint
configure(options: ControlPointConfigureOptions): ControlPoint
```

**Options — `ControlPointConfigureOptions`**

A control-point update request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `isKiai` | `boolean | null` | no | Whether kiai time is active. |
| `time` | `number | null` | no | The point's start time in milliseconds. |
| `volume` | `number | null` | no | The default sample volume. |
