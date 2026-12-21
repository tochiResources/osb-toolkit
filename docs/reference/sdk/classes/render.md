---
title: Render
outline: [2]
---

# Render

A library class: its methods are called on the class itself.

| Method                  | Summary                                                                                                                                                                                   |
| ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [planBakes](#planBakes) | Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only. |

## planBakes {#planBakes}

Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.

::: code-group

```ts [TypeScript]
const result = await Render.planBakes(project);
const result = await Render.planBakes(project, options);
```

```ts [WebAssembly]
const result = Render.planBakes(options);
```

```csharp [C#]
var result = Render.PlanBakes(project);
var result = Render.PlanBakes(project, options);
```

```java [Java]
var result = Render.planBakes(project);
var result = Render.planBakes(project, options);
```

```python [Python]
result = Render.plan_bakes(project)
result = Render.plan_bakes(project, options)
```

```go [Go]
result, _, err := client.Render.PlanBakes(ctx, options.RenderPlanBakesOptions{Project: project})
```

```rust [Rust]
let result = Render::plan_bakes(RenderPlanBakesOptions::new(project))?;
```

```cpp [C++]
auto result = Render::plan_bakes(project);
auto result = Render::plan_bakes(project, options);
```

:::

**Parameters** (the fields of `RenderPlanBakesOptions`)

| Name                                                                              | Type                                                                 | Required | Description                |
| --------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | -------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [BakePlanOptions](/reference/sdk/models/b#BakePlanOptions) \| `null` |          | The planning options.      |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go) | [AeProject](/reference/sdk/models/a#AeProject)                       | yes      | The After Effects project. |

**Returns** [BakePlan](/reference/sdk/models/b#BakePlan): The plan
