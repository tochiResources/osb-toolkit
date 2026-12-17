# Engine

The abstract stateless osbClient `Engine` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `version`

Return the native osbTK engine version string.

```ts
static version(): string
```
