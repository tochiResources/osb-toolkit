# Authoring and exporting a storyboard

Every SDK exposes the same class tree: `Generator`/`Layer`/`Sprite` for the live
storyboard, `Scene2d`/`Scene3d` for scene values, `Curve`/`Parsing` for the
stateless math, and the `Core` subpath for the non-runtime surface. The
`Generator` class exports the built storyboard as `.osb` text:

```ts
const exported = await runtime.generator.exportOsb(); // { text: string }
```

The same operation is `Generator.ExportOsb()` (C#), `osb.Generator.exportOsb()`
(Java), `osb.generator.export_osb()` (Python), `runtime.Generator.ExportOsb()`
(Go), `runtime.export_osb()` (C++), and `runtime.generator().export_osb()`
(Rust). The result is the canonical `.osb` document, ready to write to
`storyboard.osb`.

## TypeScript

```ts
import { Easing, OsbOrigin, Runtime } from '@tochii/osb-sdk-js';

const runtime = new Runtime(640, 480);
const layer = await runtime.layer('Foreground');
const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre, { x: 320, y: 240 });
await sprite.command('move', 0, 1000, Easing.OutQuad, { x: 320, y: 240 }, { x: 320, y: 100 });
await sprite.endGroup();

const { text } = await runtime.generator.exportOsb();
runtime.free();
```

## Rust

```rust
use osb_sdk::clean::{CommandOptions, CreateSpriteOptions, Runtime};
use osb_sdk::models::{Easing, OsbOrigin, Vector2};

let mut runtime = Runtime::new(640.0, 480.0);
let mut layer = runtime.layer("Foreground")?;
let mut sprite = layer.create_sprite(CreateSpriteOptions {
    path: "sb/dot.png".into(),
    origin: OsbOrigin::Centre,
    position: Some(Vector2 { x: 320.0, y: 240.0 }),
    layer: None,
})?;
sprite.command(CommandOptions {
    kind: "move".into(),
    start_time: 0.0,
    end_time: 1000.0,
    easing: Easing::OutQuad,
    start: Some(serde_json::json!({ "x": 320.0, "y": 240.0 })),
    end: Some(serde_json::json!({ "x": 320.0, "y": 100.0 })),
    parameter: None,
})?;
sprite.end_group()?;
let text = runtime.generator().export_osb()?.text;
```

## C# / Java / Python / Go / C++

The same flow uses `Entry.Storyboarding.Runtime` (C#), `osb.Generator` (Java),
`Generator` (Python), `clientkit.NewRuntime` (Go) and `osbtk::sdk::Runtime`
(C++). Each exposes `ExportOsb`/`exportOsb`/`export_osb` returning the `.osb`
text.

## Scene values

Scenes are values and bake themselves:

```ts
const sprite = await osb.scene2d.createSprite({
  texturePath: 'sb/dot.png',
  origin: OsbOrigin.Centre,
});
const scene = await osb.scene2d.addChild(sprite, { root: { name: 'root' } });
const storyboard = await osb.scene2d.generate(scene); // Storyboard model
```

`Scene3d` mirrors this with `createNode`, `createSprite`, `addChild`,
`timeRange` and `generate`.
