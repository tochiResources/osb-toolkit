# ControlPoint

The osbClient `ControlPoint` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `bpm`

Return the control point's effective beats per minute.

```ts
bpm(controlPoint: ControlPoint): number
bpm(options: ControlPointValueOptions): number
```

**Options — `ControlPointValueOptions`**

A `ControlPoint.*` value query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `controlPoint` | `ControlPoint` | yes | The control point value. |

### `isInherited`

Return whether the control point is inherited rather than a red timing point.

```ts
isInherited(controlPoint: ControlPoint): boolean
isInherited(options: ControlPointValueOptions): boolean
```

**Options — `ControlPointValueOptions`**

A `ControlPoint.*` value query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `controlPoint` | `ControlPoint` | yes | The control point value. |
