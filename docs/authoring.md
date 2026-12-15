# Authoring and `.osb` round-trips

The SDKs expose one class tree: `OsbGenerator`/`Layer`/`Sprite` for the live
storyboard, `Scene2d`/`Scene3d` for scene values, `Parsing` for `.osu`/`.osb`
input, `Optimize` for `.osb` transformation/export, and `Core` for the
non-runtime surface.

There is **no separate `Generator.exportOsb` operation**. `.osb` export is the
optimizer's lossless exporter, exposed as `Optimize.optimizeOsb`; with all
optimization options off it re-serializes the parsed storyboard unchanged. The
built live model is read back with `Generator.storyboard()`.

## TypeScript authoring

The safe authoring path is `createStoryboard(callback)` or
`createStoryboard(options, callback)`. It creates the runtime, passes it to the
callback and disposes it afterwards by default, including when the callback
throws or rejects. The options set the global runtime options such as `width`
and `height`, plus `dispose` (default `true`). Set `dispose: false` to keep the
runtime alive after the callback for explicit cleanup; the callback's result
(for example the built storyboard model) is returned.

```ts
import { Easing, OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

const storyboard = await createStoryboard(async sb => {
  const layer = await sb.getLayer('Foreground');
  const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre, {
    x: 320,
    y: 240,
  });
  await sprite.move(Easing.OutQuad, 0, 1000, { x: 320, y: 240 }, { x: 320, y: 100 });
  await sprite.fade([0.42, 0, 0.58, 1], 0, 1000, 0, 1);
  await sprite.endGroup();
  return sb.generator.storyboard();
});

console.log(`layers: ${storyboard.layers.length}`);

// Global runtime options are passed as the first argument:
const custom = await createStoryboard({ width: 800, height: 600 }, async sb => {
  return sb.generator.storyboard();
});
```

Explicit `new OsbRuntime(...)` / `sb.dispose()` remains available for hosts
that need to manage the runtime lifetime themselves.

## `.osb` parsing and export

```ts
import { osb } from '@tochii/osb-sdk-js';

const text = osb.io.readText('storyboard.osb');

// Parse into the typed model (summary/validation path).
const parsed = await osb.parsing.parseOsb(text);

// Losslessly re-serialize, or optimize with the same pass.
const { osb: exported, stats } = await osb.optimize.optimizeOsb(text, {
  options: {
    removeRedundant: false,
    deduplicate: false,
    mergeAdjacent: false,
  },
});
osb.io.writeText('storyboard.out.osb', exported);
console.log(parsed.spriteCount, stats);
```

To export the **live authored model** (the object returned by
`Generator.storyboard()`) rather than `.osb` text, use
`Optimize.optimizeStoryboard`:

```ts
const model = await sb.generator.storyboard();
const { osb: text, stats } = await osb.optimize.optimizeStoryboard({}, model);
```

With all options off it serializes the model to `.osb`; the same options as
`optimizeOsb` apply (deduplication, merging, splitting, flattening loops and
triggers, sprite de-duplication and ordering).

The same operations are `Parsing.ParseOsb` / `Optimize.OptimizeOsb` (C#),
`osb.Parsing.parseOsb` / `osb.Optimize.optimizeOsb` (Java),
`osb.parsing.parse_osb` / `osb.optimize.optimize_osb` (Python),
`Parsing.ParseOsb` / `Optimize.OptimizeOsb` (Go), and
`parsing().parse_osb` / `optimize().optimize_osb` (C++).

## Rust

`create_storyboard(|sb| ...)` scopes a runtime and drops it when the
callback returns, errors or panics; `create_storyboard_with(options, callback)`
takes the global runtime options. The callback returns a `Result`, so the built
model or another derived value can escape the scope:

```rust
use osb_sdk::models::{Easing, OsbOrigin, Vector2};

let storyboard = osb_sdk::create_storyboard(|sb| {
    let handle = sb.create_sprite_at(
        "Foreground",
        "sb/dot.png",
        OsbOrigin::Centre,
        Vector2 { x: 320.0, y: 240.0 },
    )?;
    sb.move_(
        &handle,
        0.0,
        1000.0,
        Vector2 { x: 320.0, y: 240.0 },
        Vector2 { x: 320.0, y: 100.0 },
        Easing::OutQuad,
    )?;
    sb.storyboard()
})?;
```

`create_storyboard_with(osb_sdk::StoryboardOptions { width: 800.0, height: 600.0, ..Default::default() }, |sb| ...)`
passes non-default options; set `dispose: false` to leave the runtime alive.

For `.osb` text use `Optimize::optimize_osb` (lossless when every option is
false) and `Parsing::parse_osb`/`parse_osu` for input. The runtime's scene bake
is `Scene3d.generate` / `Scene2d.generate`; those return the baked model.

## C# / Java / Python / Go / C++

The safe scoped helper is available in every SDK; it initializes the runtime,
passes it to the callback and always releases it afterwards (including on
errors): `osb.Storyboarding.CreateStoryboard` (C#),
`osb.Storyboarding.createStoryboard` (Java), `create_storyboard` (Python),
`osbtk.CreateStoryboard`/`clientkit.CreateStoryboard` (Go) and
`osbtk::sdk::create_storyboard` (C++). Each also has an options overload/value
form for the global runtime options such as resolution. All of them default
`dispose` to `true`; pass `Dispose = false` (C#), `.dispose(false)` (Java),
`StoryboardOptions(dispose=False)` (Python), a false `Dispose` pointer (Go),
`dispose: false` (Rust) or `dispose = false` (C++) to keep the runtime alive
after the callback and dispose or close it explicitly later.

```csharp
Storyboard storyboard = osb.Storyboarding.CreateStoryboard(sb =>
{
    sb.GetLayer("Foreground").CreateSprite("sb/dot.png", OsbOrigin.Centre);
    return sb.Storyboard;
});
```

```java
Storyboard storyboard = osb.Storyboarding.createStoryboard(sb -> {
    new Layer(sb.layerApi(), sb.sprite(), sb.generator().getLayer("Foreground"))
        .createSprite("sb/dot.png", OsbOrigin.CENTRE);
});
```

```python
def author(sb):
    sb.get_layer("Foreground").create_sprite("sb/dot.png", "Centre")
    return sb.generator.storyboard()


storyboard = create_storyboard(author)
```

```go
err := clientkit.CreateStoryboard(func(sb *clientkit.OsbRuntime) error {
    layer, err := sb.GetLayer("Foreground")
    if err != nil {
        return err
    }
    _, _, err = layer.CreateSprite(ctx, options.CreateSpriteOptions{
        Path: "sb/dot.png", Origin: osbtk.OSBORIGIN_CENTRE,
    })
    return err
})
```

```cpp
osbtk::sdk::create_storyboard(library, [](osbtk::sdk::OsbRuntime& sb) {
    sb.create_sprite("Foreground", "sb/dot.png");
});
```

The underlying explicit runtime classes remain available (`Entry.Storyboarding.OsbRuntime`
in C#, `OsbRuntime` in Java/Python/Go/C++, `osb_client::OsbRuntime` / `osb_sdk::OsbRuntime` in
Rust) for hosts that manage the lifetime themselves. Read the built model with
`Storyboard`/`storyboard()`; parse and export with each SDK's `Parsing` and
`Optimize` clients.

## Scene values

Scenes are values and bake themselves. Generators, layers and groups are the
only places that create sprites: the generator creates scene sprite nodes, while
layers and groups create storyboard sprites.

```ts
const root = await osb.scene2d.createNode({ name: 'root' });
const sprite = (
  await osb.generator.createSprite({
    dimension: SceneKind.Scene2d,
    texturePath: 'sb/dot.png',
    origin: OsbOrigin.Centre,
  })
).node2d!;
const scene = await osb.scene2d.addChild(sprite, { root });
const storyboard = await osb.scene2d.generate(scene); // Storyboard model
```

`Scene2d` also accepts `Line2d`, `Triangle2d` and `Mesh2d` leaves. `Line2d`
resolves its animated start/end/thickness to one stretched sprite, `Triangle2d`
to two filled sprites, and `Mesh2d` to one or two sprites per face (honouring
material names). Their factories are `Line2d.create`, `Triangle2d.create` and
`Mesh2d.create` on the same entry point as the scene clients.

`Scene3d` mirrors this with `createNode`, `createLine`, `createTriangle`,
`createMesh`, `createCamera`, `addChild`, `timeRange` and `generate`; scene
sprite nodes come from `Generator.createSprite` with `dimension:
SceneKind.Scene3d`:

```ts
const sprite = (
  await osb.generator.createSprite({
    dimension: SceneKind.Scene3d,
    texturePath: 'sb/dot.png',
    origin3d: 4,
  })
).node3d!;
const node = (await osb.generator.createNode({ dimension: SceneKind.Scene3d, name: 'root' }))
  .node3d!;
const scene = await osb.generator.generateScene({
  scene3d: { nodes: [await osb.scene3d.addChild(sprite, { nodes: [node] })], camera: {} },
});
```

`Object3d.parseObj`/`parseStl`/`parseGltf`, `Subdivision.sprite`,
`Procedural.generate` and `Text.layout`/`plane` are generated library classes.
Generator-level helpers are also generated (`getLayer`, `createGroup`,
`createScene`, `createWorld`, `createNode`, `createSprite`, `createLine`,
`createTriangle`, `createMesh`, `createCamera`, `generateScene`,
`beginTransaction`/`commitTransaction`/`rollbackTransaction` and
`audioDuration`). Generator getters resolve existing objects by index or name:
`getSprite`, `getLine`, `getTriangle`, `getMesh`, `getScene` and `getCamera`.

`getLayer` is the only layer get-or-create entry point. It accepts a `name`
(resolving an existing layer or creating a named custom layer on first use with
an optional `osbLayer` assignment) or an `index` (searching layers in draw order,
optionally filtered by `osbLayer`):

```ts
const lyrics = await sb.getLayer('Lyrics', OsbLayer.Overlay); // resolves or creates
const hud = await sb.getLayer('Hud', OsbLayer.Pass); // resolves or creates
const background = await sb.getLayer(0);
const foreground = await sb.getLayer(0, OsbLayer.Foreground);
```

Layers and groups can host nested groups. A `Group` exposes the layer container
operations (sprites, animations, samples, flush/discard, depth ordering) and
sprite-style transform commands that resolve with vector math into every
descendant sprite:

```ts
const group = await foreground.createGroup();
await group.rotate(Easing.OutSine, 0, 1000, 0, 0.35);
await group.fade(Easing.OutQuad, 0, 1000, 1, 0.8);
const child = await group.createSprite('sb/child.png', OsbOrigin.Centre);
```

Group handles are shared with layer handles, so `layer.createGroup()` and
`group.createGroup()` nest groups, and sprites created inside a transformed
group export with the group transform baked in.

## Worlds, scenes, cameras and timelines

A generator runtime has **one world** and can create **multiple scenes**.
`Generator.createWorld` fails if the runtime already has a world; `Generator.createScene`
adds another scene. A world's initial space is 20x a scene by default (configurable
between 10x and 50x), and that world space drives camera clip defaults, depth-of-field
and LOD thresholds (`World.space`, `World.lodAt`, `World.dofAt`).

Cameras extend nodes: they carry a name, selection index, transform timeline,
opacity/tint and child nodes, and may be animated like any other node. Cameras may
only be added to worlds, scenes and timelines; scenes may only be added to worlds
and timelines; timelines may only be added to worlds and scenes. The active camera
and active scene are the active-command entries with the largest index:

```ts
const world = await sb.generator.createWorld({ name: 'main' });
const scene = await sb.generator.createScene(SceneKind.Scene2d);
const timeline = await sb.generator.createTimeline({ name: 'context' });

const camA = await osb.scene2d.createCamera();
const camB = { ...(await osb.scene2d.createCamera()), index: 10 };
const withCamera = await osb.scene2d.addCamera({ scene: scene.scene2d!, camera: camB });
const active = await osb.scene2d.activeCamera({ scene: withCamera, time: 0 });
```

`World.addScene`, `World.addCamera`, `World.addTimeline`, `Scene2d.addCamera`/
`addTimeline`, `Scene3d.addCamera`/`addTimeline`, and `TimelineContext.addCamera`/
`addScene` enforce the ownership rules. `World.generate` bakes the active scene
through its active camera using the world space.

A timeline context can host cameras and scenes and owns switchable mapsets and
`.osu` difficulties. Generator context queries (`Generator.beatmap`, `bpmAt`,
`beatDurationAt`, `hitObjects`, `timingPoints`, ...) read the active timeline
difficulty first:

```ts
await sb.generator.assignMapset({
  mapset: { name: 'mapset', beatmaps: [easy, hard] },
});
await sb.generator.selectDifficulty({ difficulty: 'Hard' });
const bpm = await sb.generator.bpmAt({ time: 0 });
const context = await sb.generator.activeContext({ time: 0 });
```

The stateless `World.*` and `TimelineContext.*` clients provide the same value
operations (`assignMapset`, `assignDifficulty`, `selectMapset`,
`selectDifficulty`, `activeBeatmap`, `contextInfo`) for editor tooling.
