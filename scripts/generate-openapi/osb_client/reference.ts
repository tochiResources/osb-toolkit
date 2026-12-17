import { existsSync, mkdirSync, readdirSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { tagSection } from '../layout';
import { root } from '../shared';
import {
  clientName,
  isRuntimeTag,
  optionFor,
  orderedProperties,
  readContract,
  tagConstants,
} from './shared';
import { tsPropertyType, tsResultType } from './typescript';

/** Result wrappers the osbClient clients unwrap into ordinary values. */
const unwrappedResults: Record<string, string> = {
  OkResult: '`void`',
  BoolResult: '`boolean`',
  ScalarResult: '`number`',
  EasingResult: '`number`',
  NumberListResult: '`number[]`',
  Vector2Result: '`Vector2`',
  Vector3Result: '`Vector3`',
  Vector3ListResult: '`Vector3[]`',
  ColorResult: '`Color4`',
  ChannelResult: '`Channel2d`',
  CommandListResult: '`StoryboardCommand[]`',
  TimelineResult: '`TimelineTree`',
  TimelineClipListResult: '`TimelineClipItem[]`',
  KeyframeTransformResult: '`Channel2d | StoryboardCommand[]`',
  OptionalTimeRangeResult: '`TimeRangeResult | null`',
  RandomResult: '`number`',
  AudioDurationResult: '`number`',
  SpriteCountResult: '`number`',
  ImportOsbResult: '`number`',
  GroupFlushResult: '`number`',
  GroupDiscardResult: '`number`',
  VersionResult: '`string`',
  OptionalPointResult: '`Vector2 | null`',
  Vector4Result: '`Vector4`',
  Matrix4Result: '`Matrix4`',
  QuaternionResult: '`Quaternion`',
  Box2Result: '`Box2`',
  RgbaColorResult: '`RgbaColor`',
  HelperResult: '`unknown`',
  LayerHandle: '`Layer`',
  Handle: '`Sprite`',
};

interface RequestUsage {
  option: string;
  properties: number;
  tags: string[];
}

/** Adds the osbClient mapping notes to the raw model pages and rebuilds their index. */
function annotateModels(
  output: string,
  requests: Map<string, RequestUsage>,
  contract: ReturnType<typeof readContract>
): void {
  const models = join(output, 'models');
  const files = readdirSync(models).filter(file => file.endsWith('.md') && file !== 'index.md');
  for (const file of files) {
    const name = file.replace(/\.md$/, '');
    const path = join(models, file);
    const notes: string[] = [];
    const usage = requests.get(name);
    if (usage) {
      const clients = usage.tags
        .map(tag => {
          const name = clientName(tag);
          return `[\`${name}\`](../${tagSection(tag, isRuntimeTag(contract, tag))}/${name}.md)`;
        })
        .join(', ');
      if (usage.properties === 0) {
        notes.push(
          `Handle-bound only${clients ? ` (${clients})` : ''}: the osbClient takes the bound handle directly, so no \`<X>Options\` type is generated.`
        );
      } else {
        notes.push(
          `osbClient SDK type: \`${usage.option}\`${clients ? ` (${clients})` : ''}. ` +
            'Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.'
        );
      }
    }
    if (unwrappedResults[name]) {
      notes.push(`osbClient SDKs unwrap this result to ${unwrappedResults[name]}.`);
    }
    if (notes.length > 0) {
      writeFileSync(
        path,
        `${notes.map(note => `> ${note}`).join('\n')}\n\n${readFileSync(path, 'utf8')}`,
        'utf8'
      );
    }
  }

  const modelList = files.map(file => `- [${file.replace(/\.md$/, '')}](./${file})`).sort();
  const requestRows = [...requests.entries()]
    .sort(([a], [b]) => a.localeCompare(b))
    .map(([request, usage]) => {
      const clients = usage.tags
        .map(tag => {
          const name = clientName(tag);
          return `[\`${name}\`](../${tagSection(tag, isRuntimeTag(contract, tag))}/${name}.md)`;
        })
        .join(', ');
      const osbClientType = usage.properties > 0 ? `\`${usage.option}\`` : '—';
      return `| [\`${request}\`](./${request}.md) | ${osbClientType} | ${clients} |`;
    });
  const resultRows = Object.entries(unwrappedResults).map(
    ([name, value]) => `| [\`${name}\`](./${name}.md) | ${value} |`
  );

  writeFileSync(
    join(models, 'index.md'),
    [
      '# Models',
      '',
      ...modelList,
      '',
      '## osbClient options',
      '',
      'Request models are exposed to the osbClient SDKs as the matching `*Options` type,',
      'except lookup requests whose clients take positional index/name values',
      '(`GeneratorObjectRequest`) and handle-bound requests.',
      'Handle properties (`layerHandle`, `sprite` and numeric `layer`) are bound by the',
      '`Layer`/`Group`/`Sprite` clients and omitted from `<X>Options`. Requests that contain only',
      'handle fields have no options type; the osbClient takes the bound handle',
      'directly (shown as `—`).',
      '',
      '| Request model | osbClient type | Client |',
      '| --- | --- | --- |',
      ...requestRows,
      '',
      '## Unwrapped results',
      '',
      'The osbClient clients return ordinary values instead of these wrapper models;',
      'the raw models stay available on the generated API clients.',
      '',
      '| Result model | osbClient value |',
      '| --- | --- |',
      ...resultRows,
      '',
    ].join('\n'),
    'utf8'
  );
}

const rustDoc = `# Rust osb_client module

The \`osb-sdk\` crate generates \`crates/osb-sdk/src/osb_client.rs\`: one \`<X>Options\`
struct per request and one client per tag.

- Stateless tags are static unit structs whose operations are associated
  functions (for example \`Core::version()\`). They have no instance state, no
  constructor and no \`Disposable\` implementation, and resolve the generated API
  against the shared stateless native bridge.
- Only the runtime-bound superset \`Generator\` can be initialized explicitly
  (with \`Generator::new(options: impl Into<GeneratorOptions>)\` — accepting
  \`GeneratorOptions\`, a width, a \`(width, height)\` tuple or the default — or
  \`Generator::default()\`). \`GeneratorOptions\` contains the shared
  \`GeneratorContextOptions\` (including \`width\`/\`height\`) plus an optional
  configuration value. Remember to dispose or drop it after use to release its
  runtime. Its factory methods return the concrete \`Layer\`, \`Group\`, \`Sprite\`,
  \`Animation\` and \`Sample\` clients, and its \`create_audio()\` factory returns an
  \`Audio\` client sharing the same runtime. Other runtime clients cannot be
  constructed explicitly.
- \`osb_client::create_storyboard\` / \`create_storyboard_with\` run a callback with
  a live \`Generator\` and drop it afterwards unless \`dispose: false\` is set on
  \`StoryboardOptions\` (which composes \`context: GeneratorContextOptions\` with
  \`dispose\`), including on errors and panics. \`create_storyboard_with\` accepts
  anything convertible into \`StoryboardOptions\`, including a width or a
  \`(width, height)\` tuple.
- Every \`<X>Options\` struct provides \`new(required fields)\` plus \`From\`
  conversions for its required-field tuple (and \`From<T>\` for single-field
  options), so generated operations accept options or their required values
  positionally through \`impl Into<XOptions>\`.

\`\`\`rust
use osb_sdk::osb_client::*;
use osb_sdk::models;

let storyboard = osb_sdk::osb_client::create_storyboard(|sb| {
    let mut layer = sb.get_layer(LayerHandleOptions {
        name: Some("Foreground".to_string()),
        index: None,
        osb_layer: None,
    })?;
    let mut sprite = layer.create_sprite(CreateSpriteOptions {
        path: "sb/dot.png".to_string(),
        origin: models::OsbOrigin::Centre,
        position: None,
        layer: None,
    })?;
    sprite.command(CommandOptions {
        kind: "move".to_string(),
        start_time: 0.0,
        end_time: 1000.0,
        easing: models::Easing::None,
        start: Some(serde_json::json!({ "x": 0.0, "y": 0.0 })),
        end: Some(serde_json::json!({ "x": 100.0, "y": 0.0 })),
        parameter: None,
        start_value: None,
        end_value: None,
        cubic_bezier: None,
    })?;
    drop(sprite);
    drop(layer);
    sb.storyboard()
})?;
\`\`\`
`;

const cppDoc = `# C++ osb_client headers

\`packages/cpp/osbtk_osb_client.hpp\` is the generated umbrella for the
high-level clients. The implementation is code-split under
\`packages/cpp/osbtk/osb_client/\`: \`models.hpp\`, \`options/<category>.hpp\`,
\`serializers/\`, \`base/<category>.hpp\`, \`clients/{stateless,runtime}/\` and
\`impl/<section>/<category>/<Tag>.hpp\`. It contains the \`<X>Options\` structs,
static stateless \`detail::<X>Base\` implementations and the public \`<X>\`
classes, mirroring the category folder layout of the other SDKs. The
hand-written legacy SDK is likewise split under \`packages/cpp/osbtk/sdk/\` and
included by \`osbtk_sdk.hpp\`.

- Constructing \`osbtk::osb_client::Client client(library)\` configures the shared
  stateless native bridge. Stateless classes are abstract and resolve the
  generated API against that bridge; call their static operations directly, for
  example \`osbtk::osb_client::Text::layout(options)\`. They have no disposal.
- \`osbtk::osb_client::Generator\` is the only runtime client that can be
  initialized explicitly with \`GeneratorOptions\` (inheriting
  \`GeneratorContextOptions\` and adding an optional configuration library).
  Remember to dispose it after use to release its native runtime. Its
  \`get_layer\`/\`get_sprite\` factories return concrete \`Layer\`/\`Sprite\` clients,
  and \`create_audio()\` returns an \`Audio\` client bound to the same runtime
  bridge. Other runtime clients cannot be initialized explicitly; obtain them
  from factory methods. \`EffectGenerator\` is the abstract effect-script
  subclass with an overridable \`generate()\`.
- Complex request options are typed structs (\`ImageOptions\`, \`Shape\`,
  \`RgbaColor\`, \`ExtractFramesOptions\`, ...). Only the contract's free-form
  values stay JSON strings (command \`start_json\`/\`end_json\`, helper
  \`input_json\` and the \`Scene3d.generate\` scene \`input_json\`).
- Optional fields are \`std::optional\` where the contract makes them optional.
- \`osbtk::osb_client::create_storyboard\` runs a callback with a live
  \`Generator&\` and destroys it afterwards unless \`dispose: false\` is set on
  \`StoryboardOptions\` (which inherits \`GeneratorContextOptions\`), including
  when the callback throws. It also accepts the resolution positionally as
  \`create_storyboard(library, width, height, callback)\`.
- Generated operations provide positional overloads for their required fields
  (and the remaining positional arities) before the \`<X>Options\` overload;
  existing aggregate initialization with \`{...}\` continues to work for options
  and model structs.

\`\`\`cpp
osbtk::Library library(path);
osbtk::osb_client::Client client(library);
osbtk::osb_client::create_storyboard(library, [](osbtk::osb_client::Generator& sb) {
    osbtk::osb_client::Layer layer = sb.get_layer("Foreground");
    osbtk::osb_client::Sprite sprite =
        layer.create_sprite({"sb/dot.png", osbtk::sdk::OsbOrigin::Centre});
    sprite.command(
        {"move", 0.0, 1000.0, "None", R"({"x":0,"y":0})", R"({"x":100,"y":0})", ""});
});
\`\`\`
`;

/**
 * Writes the class-shaped SDK reference from the contract: the osbClient clients,
 * their `<X>Options` types, the positional overloads and the unwrapped result
 * shapes. The raw model pages are generated separately from OpenAPI markdown.
 */
export function emitOsbClientDocs(): void {
  const contract = readContract();
  const output = join(root, 'docs', 'reference', 'api');
  const sections: Record<'runtime' | 'core' | 'libraries', string[]> = {
    runtime: [],
    core: [],
    libraries: [],
  };
  const requests = new Map<string, RequestUsage>();
  for (const [tag, operations] of contract.operations) {
    for (const op of operations) {
      if (!op.body?.endsWith('Request')) continue;
      const option = optionFor(contract, op);
      if (!option) continue;
      const entry = requests.get(op.body) ?? {
        option: option.name,
        properties: option.properties.length,
        tags: [],
      };
      if (!entry.tags.includes(tag)) entry.tags.push(tag);
      requests.set(op.body, entry);
    }
  }

  for (const section of ['runtime', 'core', 'libraries'] as const) {
    rmSync(join(output, section), { recursive: true, force: true });
  }

  for (const [tag, operations] of [...contract.operations].sort()) {
    const section = tagSection(tag, isRuntimeTag(contract, tag));
    const name = clientName(tag);
    sections[section].push(name);
    mkdirSync(join(output, section), { recursive: true });
    const isStatic = !isRuntimeTag(contract, tag);
    const generatorContext = contract.options.get('GeneratorContextRequest');
    const generatorContextRows = generatorContext
      ? orderedProperties(generatorContext).map(property => {
          const description = (property.description ?? '').replaceAll('|', '\\|');
          return `| \`${property.name}\` | \`${tsPropertyType(property)}\` | ${property.required ? 'yes' : 'no'} | ${description} |`;
        })
      : [];
    const generatorConstruction =
      tag === 'Generator'
        ? [
            '## Construction',
            '',
            '```ts',
            'new Generator()',
            'new Generator(width: number, height?: number)',
            'new Generator(options: GeneratorOptions)',
            '',
            'createStoryboard(callback)',
            'createStoryboard(width: number, callback)',
            'createStoryboard(width: number, height: number, callback)',
            'createStoryboard(options: StoryboardOptions, callback)',
            '```',
            '',
            '**Options - `GeneratorOptions`**',
            '',
            'Extends `GeneratorContextOptions` with the client configuration fallback used to execute generated API requests.',
            '',
            '| Property | Type | Required | Description |',
            '| --- | --- | --- | --- |',
            ...generatorContextRows,
            '| `configuration` | `Configuration \\| null` | no | The client configuration used to execute generated API requests. |',
            '',
            '**Options - `StoryboardOptions`**',
            '',
            'Extends `GeneratorContextOptions` with the scoped-runtime disposal flag used by `createStoryboard` / `client.create`.',
            '',
            '| Property | Type | Required | Description |',
            '| --- | --- | --- | --- |',
            ...generatorContextRows,
            '| `dispose` | `boolean` | no | Whether to dispose the runtime after the callback completes (default `true`). |',
            '',
            '`EffectGenerator` is the abstract subclass of the generated `Generator` base that effect scripts extend; override `generate()` and call `super.generate()` to build the storyboard model.',
            '',
          ]
        : [];
    const constants = tagConstants(contract, tag);
    const constantType = (kind: string) =>
      kind === 'vector2' ? '`Vector2`' : kind === 'box2' ? '`Box2`' : '`number`';
    const constantSection = constants.length
      ? [
          '## Constants',
          '',
          '| Constant | Type | Value | Description |',
          '| --- | --- | --- | --- |',
          ...constants.map(constant => {
            const description = (constant.description ?? '').replaceAll('|', '\\|');
            const value = JSON.stringify(constant.value).replaceAll('|', '\\|');
            return `| \`${constant.name}\` | ${constantType(constant.kind)} | \`${value}\` | ${description} |`;
          }),
          '',
        ]
      : [];
    const lines = [
      `# ${name}`,
      '',
      ...(isStatic
        ? [
            `The abstract stateless osbClient \`${name}\` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.`,
          ]
        : tag === 'Generator'
          ? [
              `The osbClient \`${name}\` client. This is the only runtime client initialized explicitly; remember to dispose or close it after use to release its native runtime.`,
            ]
          : [
              `The abstract runtime osbClient \`${name}\` client. Obtain an instance from a \`Generator\` or another runtime factory; it cannot be initialized explicitly.`,
            ]),
      '',
      'Its overloads take positional values from the',
      'smallest required arity upward, then the `<X>Options` form; results are',
      'unwrapped into ordinary values.',
      '',
      ...generatorConstruction,
      ...constantSection,
      '## Methods',
      '',
    ];

    for (const op of operations) {
      const option = optionFor(contract, op);
      const result = tsResultType(tag, op);
      const signatures: string[] = [];
      const generatorObjectGetter = new Set([
        'getWorld',
        'getGroup',
        'getNode',
        'getNode2d',
        'getNode3d',
        'getScene',
        'getCamera',
        'getCamera2d',
        'getCamera3d',
      ]);
      if (tag === 'Generator' && (op.name === 'getLayer' || op.name === 'createGroup')) {
        signatures.push(
          ...(op.name === 'createGroup' ? [`createGroup(layer: Layer): ${result}`] : []),
          `${op.name}(name: string): ${result}`,
          `${op.name}(name: string, osbLayer: OsbLayer | null): ${result}`,
          `${op.name}(index: number): ${result}`,
          `${op.name}(index: number, osbLayer: OsbLayer | null): ${result}`,
          `${op.name}(options: LayerHandleOptions): ${result}`
        );
      } else if (tag === 'Generator' && generatorObjectGetter.has(op.name)) {
        if (op.name === 'getWorld') signatures.push(`getWorld(): ${result}`);
        signatures.push(
          `${op.name}(index: number): ${result}`,
          `${op.name}(name: string): ${result}`
        );
      } else if (tag === 'Layer' && op.body === 'HandleRequest') {
        signatures.push(`${op.name}(sprite: number): ${result}`);
      } else if (
        (tag === 'Layer' || tag === 'Group') &&
        ['createSprite', 'createAnimation', 'createSample'].includes(op.name) &&
        option &&
        option.properties.length > 0
      ) {
        const layerType = 'Layer | OsbLayer | string';
        if (op.name === 'createSprite') {
          signatures.push(
            `createSprite(layer: ${layerType}, path: string, origin: OsbOrigin): ${result}`,
            `createSprite(layer: ${layerType}, path: string, origin: OsbOrigin, position: Vector2 | null): ${result}`
          );
        } else if (op.name === 'createAnimation') {
          signatures.push(
            `createAnimation(layer: ${layerType}, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): ${result}`
          );
        } else {
          signatures.push(
            `createSample(layer: ${layerType}, path: string, time: number): ${result}`,
            `createSample(layer: ${layerType}, path: string, time: number, volume: number | null): ${result}`
          );
        }
        const order = orderedProperties(option);
        const requiredCount = order.filter(property => property.required).length;
        for (let arity = requiredCount; arity <= order.length; arity++) {
          const parameters = order
            .slice(0, arity)
            .map(property => `${property.name}: ${tsPropertyType(property)}`)
            .join(', ');
          signatures.push(`${op.name}(${parameters}): ${result}`);
        }
        signatures.push(`${op.name}(options: ${option.name}): ${result}`);
      } else if (option && option.properties.length > 0) {
        const order = orderedProperties(option);
        const requiredCount = order.filter(property => property.required).length;
        for (let arity = requiredCount; arity <= order.length; arity++) {
          const parameters = order
            .slice(0, arity)
            .map(property => `${property.name}: ${tsPropertyType(property)}`)
            .join(', ');
          signatures.push(`${op.name}(${parameters}): ${result}`);
        }
        signatures.push(`${op.name}(options: ${option.name}): ${result}`);
      } else {
        signatures.push(`${op.name}(): ${result}`);
      }

      lines.push(`### \`${op.name}\``, '');
      const description = op.description || op.summary;
      if (description) lines.push(description.trim(), '');
      lines.push(
        '```ts',
        ...signatures.map(signature => (isStatic ? `static ${signature}` : signature)),
        '```',
        ''
      );

      if (option && option.properties.length > 0) {
        lines.push(
          `**Options — \`${option.name}\`**`,
          '',
          option.description ? `${option.description.trim()}\n` : '',
          '| Property | Type | Required | Description |',
          '| --- | --- | --- | --- |',
          ...orderedProperties(option).map(property => {
            const description = (property.description ?? '').replaceAll('|', '\\|');
            const type =
              option.source.includes('Create') &&
              property.name === 'layer' &&
              (property.type === 'string' || property.type === 'OsbLayer')
                ? `Layer | OsbLayer | string${property.nullable ? ' | null' : ''}`
                : tsPropertyType(property);
            return `| \`${property.name}\` | \`${type}\` | ${property.required ? 'yes' : 'no'} | ${description} |`;
          }),
          ''
        );
      }
    }

    writeFileSync(join(output, section, `${name}.md`), `${lines.join('\n').trimEnd()}\n`, 'utf8');
  }

  if (existsSync(join(output, 'models'))) annotateModels(output, requests, contract);
  writeFileSync(join(output, 'rust.md'), rustDoc, 'utf8');
  writeFileSync(join(output, 'cpp.md'), cppDoc, 'utf8');

  const list = (names: string[], section: 'runtime' | 'core' | 'libraries') =>
    names
      .sort()
      .map(name => `- [${name}](./${section}/${name}.md)`)
      .join('\n');

  writeFileSync(
    join(output, 'index.md'),
    [
      '# SDK reference',
      '',
      'The typed SDK surface, generated from the native bridge contract. Tags',
      'without the `x-osbtk-runtime` marker are stateless static clients that',
      'cannot be instantiated. Only `Generator` is an explicitly initialized',
      'runtime client; remember to dispose or close it after use. Other runtime',
      'clients are abstract and returned by factory methods.',
      '',
      'Every options-based operation takes the required fields positionally',
      '(ordered by ascending arity), then the `<X>Options` form. TypeScript, C#,',
      'Java, Python and C++ emit real overloads and positional constructors for',
      'required fields; Rust provides `Options::new(...)`/`From` conversions and',
      'Go provides `New<X>Options(...)` constructors plus scoped helper variants',
      'because those languages do not overload. Single-field results are',
      'unwrapped: `OkResult` is',
      '`void`, `BoolResult` a boolean, scalar wrappers a number, and so on.',
      '',
      'Worlds own world space, hosted cameras and their clip defaults; resolved',
      'world space always covers every hosted camera clip range. Scenes contain',
      'nodes and timelines only, never cameras or clip settings. The world root',
      'also inherits node transform fields that transform elements in the world',
      'without transforming world space itself.',
      '',
      '## Runtime',
      '',
      list(sections.runtime, 'runtime'),
      '',
      '## Core',
      '',
      list(sections.core, 'core'),
      '',
      '## Libraries',
      '',
      list(sections.libraries, 'libraries'),
      '',
      '## osbClient mapping',
      '',
      'Request models map to a `<X>Options` type in the osbClient SDKs, except for',
      'generator lookup requests (which take index/name directly) and handle-bound requests;',
      'wrapper results are unwrapped into ordinary values. The',
      '[models index](./models/index.md#osbclient-options) lists both mappings.',
      '',
      '## Other osbClient surfaces',
      '',
      '- [Rust osb_client module](./rust.md)',
      '- [C++ osb_client header](./cpp.md)',
      '',
      '## Models',
      '',
      'The shared request/response models are documented in the',
      '[models index](./models/index.md).',
      '',
    ].join('\n'),
    'utf8'
  );

  console.log(`openapi: generated SDK docs into ${output}`);
}
