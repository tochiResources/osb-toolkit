# Helpers

The osbClient `Helpers` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `call`

Dispatch a shared motion-graphics helper by name with a raw input object.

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

### `commands`

Dispatch a storyboard command helper such as select, shift or merge by name.

```ts
commands(name: string): StoryboardCommand[]
commands(name: string, input: unknown): StoryboardCommand[]
commands(options: HelperOptions): StoryboardCommand[]
```

**Options — `HelperOptions`**

A motion-graphics helper call: a helper `name` plus its input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The helper name, e.g. `flatten`, `orbit`, `selectCommands`. |
| `input` | `unknown` | no | The helper's input (a keyframe channel, a command list, or its parameters). |

### `keyframes`

Dispatch a keyframe channel helper such as flatten, scale or align by name.

```ts
keyframes(name: string): unknown
keyframes(name: string, input: unknown): unknown
keyframes(options: HelperOptions): unknown
```

**Options — `HelperOptions`**

A motion-graphics helper call: a helper `name` plus its input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The helper name, e.g. `flatten`, `orbit`, `selectCommands`. |
| `input` | `unknown` | no | The helper's input (a keyframe channel, a command list, or its parameters). |
