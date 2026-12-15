# ControlPoint

The abstract stateless osbClient `ControlPoint` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `bpm`

Return the control point's effective beats per minute.

```ts
static bpm(controlPoint: ControlPoint): number
static bpm(options: ControlPointValueOptions): number
```

**Options — `ControlPointValueOptions`**

A property query against a control point.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `controlPoint` | `ControlPoint` | yes | The control point whose properties are queried. |

### `isInherited`

Return whether the control point is inherited rather than a red timing point.

```ts
static isInherited(controlPoint: ControlPoint): boolean
static isInherited(options: ControlPointValueOptions): boolean
```

**Options — `ControlPointValueOptions`**

A property query against a control point.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `controlPoint` | `ControlPoint` | yes | The control point whose properties are queried. |
