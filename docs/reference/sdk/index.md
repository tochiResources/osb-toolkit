---
title: SDK reference
outline: [2, 3]
---

# SDK reference

Every SDK exposes the same classes and models, generated from one contract
([`packages/openapi/osbtk.openapi.json`](https://github.com/tochiResources/osb-toolkit/blob/dev/packages/openapi/osbtk.openapi.json)). Each class page shows every method
as a call in each SDK, with its parameters and its return type; the models
list each field under its name in each SDK.

Factories return the concrete runtime class (for example `Layer2d.createSprite`
returns `Sprite2d`, not the generic `Object2d` base). Runtime classes mirror the
native value hierarchy: `Object2d` → `Node2d` → `Sprite2d`, with `Line2d`,
`Triangle2d`, `Mesh2d` and `Animation2d` derived from `Sprite2d`; `Camera2d` derives
from `Node2d` and `Scene2d` from `Object2d` via `StoryboardObjectScene2d`, and the 3D
classes mirror the same tree from `Object3d`. Class and model pages list inherited
and derived types; methods
and fields inherited from a base type are documented on the base page.

## SDKs

| SDK         | Package                                             | Version | Methods | Parameters | Members | Positional overloads |
| ----------- | --------------------------------------------------- | ------- | ------- | ---------- | ------- | -------------------- |
| TypeScript  | `@tochii/osb-sdk-js`                                | 0.20.1  | camel   | camel      | camel   | yes                  |
| WebAssembly | `@tochii/osb-sdk-wasm`                              | 0.20.0  | camel   | camel      | camel   | no (options structs) |
| C#          | `tochiRes.osbTK`                                    | 0.21.1  | pascal  | camel      | pascal  | yes                  |
| Java        | `moe.tochi:osbtk-sdk`                               | 0.21.1  | camel   | camel      | camel   | yes                  |
| Python      | `osbtk-sdk`                                         | 0.21.1  | snake   | camel      | camel   | yes                  |
| Go          | `github.com/tochiResources/osb-toolkit/packages/go` | 0.21.1  | pascal  | camel      | pascal  | no (options structs) |
| Rust        | `osb-sdk`                                           | 0.21.1  | snake   | snake      | snake   | no (options structs) |
| C++         | `osbtk`                                             | 0.21.4  | snake   | snake      | snake   | yes                  |

Go calls take a `context.Context` and an options struct; Rust calls take an
options struct (`::new` takes its required fields) and return a `Result`;
WebAssembly calls take a `StatelessRequest` options object and run synchronously.

## Libraries

A library class: its methods are called on the class itself.

[Adapter](/reference/sdk/classes/adapter) (4) · [AfterEffects](/reference/sdk/classes/aftereffects) (10) · [Assets](/reference/sdk/classes/assets) (3) · [AudioEffects](/reference/sdk/classes/audioeffects) (13) · [BlurSharpenEffects](/reference/sdk/classes/blursharpeneffects) (16) · [Box2](/reference/sdk/classes/box2) (4) · [ChannelEffects](/reference/sdk/classes/channeleffects) (13) · [Color](/reference/sdk/classes/color) (39) · [ColorCorrectionEffects](/reference/sdk/classes/colorcorrectioneffects) (40) · [Command](/reference/sdk/classes/command) (30) · [Curve](/reference/sdk/classes/curve) (17) · [Diagnostics](/reference/sdk/classes/diagnostics) (5) · [DistortEffects](/reference/sdk/classes/distorteffects) (39) · [Easing](/reference/sdk/classes/easing) (17) · [Engine](/reference/sdk/classes/engine) (4) · [ExpressionControlsEffects](/reference/sdk/classes/expressioncontrolseffects) (9) · [GenerateEffects](/reference/sdk/classes/generateeffects) (26) · [Helpers](/reference/sdk/classes/helpers) (3) · [Image](/reference/sdk/classes/image) (23) · [ImageGen](/reference/sdk/classes/imagegen) (2) · [ImmersiveVideoEffects](/reference/sdk/classes/immersivevideoeffects) (12) · [ImportPlan](/reference/sdk/classes/importplan) (5) · [IO](/reference/sdk/classes/io) (100) · [Keyframe](/reference/sdk/classes/keyframe) (18) · [KeyingEffects](/reference/sdk/classes/keyingeffects) (12) · [Loop](/reference/sdk/classes/loop) (1) · [Mask](/reference/sdk/classes/mask) (2) · [Math](/reference/sdk/classes/math) (30) · [Matrix4](/reference/sdk/classes/matrix4) (16) · [MatteEffects](/reference/sdk/classes/matteeffects) (7) · [Media](/reference/sdk/classes/media) (12) · [NoiseGrainEffects](/reference/sdk/classes/noisegraineffects) (13) · [ObsoleteEffects](/reference/sdk/classes/obsoleteeffects) (9) · [Optimize](/reference/sdk/classes/optimize) (6) · [Orientation](/reference/sdk/classes/orientation) (1) · [Origin](/reference/sdk/classes/origin) (5) · [OsuPlayfield](/reference/sdk/classes/osuplayfield) (11) · [PaintEffects](/reference/sdk/classes/painteffects) (1) · [Parsing](/reference/sdk/classes/parsing) (6) · [PerspectiveEffects](/reference/sdk/classes/perspectiveeffects) (10) · [Procedural](/reference/sdk/classes/procedural) (1) · [Project](/reference/sdk/classes/project) (11) · [Quaternion](/reference/sdk/classes/quaternion) (11) · [Render](/reference/sdk/classes/render) (1) · [Scriptgen](/reference/sdk/classes/scriptgen) (3) · [SimulationEffects](/reference/sdk/classes/simulationeffects) (18) · [Sqlite](/reference/sdk/classes/sqlite) (16) · [StoryboardField](/reference/sdk/classes/storyboardfield) (4) · [StylizeEffects](/reference/sdk/classes/stylizeeffects) (25) · [Subdivision](/reference/sdk/classes/subdivision) (1) · [Text](/reference/sdk/classes/text) (6) · [TextEffects](/reference/sdk/classes/texteffects) (2) · [ThreeDChannelEffects](/reference/sdk/classes/threedchanneleffects) (9) · [TimeEffects](/reference/sdk/classes/timeeffects) (8) · [Timeline](/reference/sdk/classes/timeline) (17) · [TimelineContext](/reference/sdk/classes/timelinecontext) (8) · [TransitionEffects](/reference/sdk/classes/transitioneffects) (17) · [UtilityEffects](/reference/sdk/classes/utilityeffects) (9) · [Vector2](/reference/sdk/classes/vector2) (15) · [Vector3](/reference/sdk/classes/vector3) (11) · [Vector4](/reference/sdk/classes/vector4) (6)

## Runtime objects

A runtime object: its methods are called on an instance, which holds its state in the native engine.

[Animation](/reference/sdk/classes/animation) (7) · [Animation2d](/reference/sdk/classes/animation2d) (9) · [Animation3d](/reference/sdk/classes/animation3d) (9) · [Audio](/reference/sdk/classes/audio) (4) · [Beatmap](/reference/sdk/classes/beatmap) (13) · [Camera2d](/reference/sdk/classes/camera2d) (13) · [Camera3d](/reference/sdk/classes/camera3d) (15) · [ControlPoint](/reference/sdk/classes/controlpoint) (3) · [EffectLayer](/reference/sdk/classes/effectlayer) (6) · [EffectLayer2d](/reference/sdk/classes/effectlayer2d) (6) · [EffectLayer3d](/reference/sdk/classes/effectlayer3d) (6) · [Generator](/reference/sdk/classes/generator) (110) · [Group](/reference/sdk/classes/group) (29) · [Layer](/reference/sdk/classes/layer) (23) · [Layer2d](/reference/sdk/classes/layer2d) (14) · [Layer3d](/reference/sdk/classes/layer3d) (15) · [Line2d](/reference/sdk/classes/line2d) (16) · [Line3d](/reference/sdk/classes/line3d) (16) · [Mesh2d](/reference/sdk/classes/mesh2d) (18) · [Mesh3d](/reference/sdk/classes/mesh3d) (18) · [Node2d](/reference/sdk/classes/node2d) (58) · [Node3d](/reference/sdk/classes/node3d) (70) · [Object2d](/reference/sdk/classes/object2d) (39) · [Object3d](/reference/sdk/classes/object3d) (43) · [Sample](/reference/sdk/classes/sample) (5) · [Scene2d](/reference/sdk/classes/scene2d) (21) · [Scene3d](/reference/sdk/classes/scene3d) (21) · [Sprite](/reference/sdk/classes/sprite) (33) · [Sprite2d](/reference/sdk/classes/sprite2d) (20) · [Sprite3d](/reference/sdk/classes/sprite3d) (20) · [StoryboardObjectGenerator](/reference/sdk/classes/storyboardobjectgenerator) (8) · [StoryboardObjectScene2d](/reference/sdk/classes/storyboardobjectscene2d) (2) · [StoryboardObjectScene3d](/reference/sdk/classes/storyboardobjectscene3d) (2) · [Triangle2d](/reference/sdk/classes/triangle2d) (14) · [Triangle3d](/reference/sdk/classes/triangle3d) (14) · [World](/reference/sdk/classes/world) (9) · [World2d](/reference/sdk/classes/world2d) (1) · [World3d](/reference/sdk/classes/world3d) (1)

## Values

A value type: its methods are called on a value and return a new one.

## Models

1396 models: [A](/reference/sdk/models/a) · [B](/reference/sdk/models/b) · [C](/reference/sdk/models/c) · [D](/reference/sdk/models/d) · [E](/reference/sdk/models/e) · [F](/reference/sdk/models/f) · [G](/reference/sdk/models/g) · [H](/reference/sdk/models/h) · [I](/reference/sdk/models/i) · [K](/reference/sdk/models/k) · [L](/reference/sdk/models/l) · [M](/reference/sdk/models/m) · [N](/reference/sdk/models/n) · [O](/reference/sdk/models/o) · [P](/reference/sdk/models/p) · [Q](/reference/sdk/models/q) · [R](/reference/sdk/models/r) · [S](/reference/sdk/models/s) · [T](/reference/sdk/models/t) · [U](/reference/sdk/models/u) · [V](/reference/sdk/models/v) · [W](/reference/sdk/models/w)
