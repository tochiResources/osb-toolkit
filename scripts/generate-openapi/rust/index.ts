import { execSync } from 'node:child_process';
import { cpSync, mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { emitRustOsbClient } from '../osb_client';
import { restructureRustGenerated } from '../post-process/structure';
import { root, runGenerator, targets } from '../shared';

/** Generates the Rust SDK models (the client/runtime are hand-written). */
export function generateRust(): void {
  const out = mkdtempSync(join(tmpdir(), 'osbtk-ogen-rust-'));
  try {
    runGenerator({
      out,
      generator: 'rust',
      globalProperty: 'models,supportingFiles',
      additionalProperties: 'packageName=osb_sdk,packageVersion=0.1.0,hideGenerationTimestamp=true',
    });

    // Only the generated models are used; `lib.rs`/`client.rs`/`runtime.rs`
    // are hand-written and live beside them.
    rmSync(targets.rust, { recursive: true, force: true });
    cpSync(join(out, 'src', 'models'), targets.rust, { recursive: true });
    // Read-only model fields are always populated by the runtime. Keep them
    // deserializable when absent from user-authored request values.
    const spec = JSON.parse(
      readFileSync(join(root, 'packages', 'openapi', 'osbtk.openapi.json'), 'utf8')
    ) as {
      components: {
        schemas: Record<string, { properties?: Record<string, { readOnly?: boolean }> }>;
      };
    };
    for (const [schemaName, schema] of Object.entries(spec.components.schemas)) {
      const readOnly = Object.entries(schema.properties ?? {})
        .filter(([, property]) => property.readOnly)
        .map(([name]) => name);
      if (readOnly.length === 0) continue;
      const snakeName = schemaName
        .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
        .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
        .toLowerCase();
      const path = join(targets.rust, `${snakeName}.rs`);
      let text = readFileSync(path, 'utf8');
      for (const property of readOnly) {
        const definition = schema.properties?.[property] as { default?: unknown } | undefined;
        const rawDefault = definition?.default;
        const fallback =
          rawDefault === undefined
            ? 'Default::default()'
            : typeof rawDefault === 'string'
              ? `${JSON.stringify(rawDefault)}.to_string()`
              : String(rawDefault);
        const field = property
          .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
          .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
          .toLowerCase();
        // Read-only fields are omitted from serialized request models but
        // remain deserializable (and defaulted) for runtime responses.
        text = text.replace(
          new RegExp(`#\\[serde\\(rename = "${property}"(?:, default)?\\)\\]`),
          `#[serde(rename = "${property}", default, skip_serializing)]`
        );
        // Constructors only take authorable required fields; read-only fields
        // use their schema default.
        const newStart = text.indexOf('    pub fn new(');
        if (newStart >= 0) {
          const open = text.indexOf('(', newStart);
          const close = text.indexOf(')', open);
          if (open >= 0 && close > open) {
            const source = text.slice(open + 1, close);
            const parts: string[] = [];
            let depth = 0;
            let start = 0;
            for (let index = 0; index < source.length; index++) {
              const char = source[index]!;
              if (char === '<' || char === '(' || char === '[') depth++;
              else if (char === '>' || char === ')' || char === ']') depth--;
              else if (char === ',' && depth === 0) {
                parts.push(source.slice(start, index));
                start = index + 1;
              }
            }
            parts.push(source.slice(start));
            const kept = parts.filter(param => !new RegExp(`^\\s*${field}\\s*:`).test(param));
            text = `${text.slice(0, open + 1)}${kept
              .map(param => param.trim())
              .filter(Boolean)
              .join(', ')}${text.slice(close)}`;
          }
        }
        text = text.replace(
          new RegExp(`^(\\s*)${field},\\r?\\n`, 'm'),
          `$1${field}: ${fallback},\n`
        );
      }
      writeFileSync(path, text, 'utf8');
    }

    // Child unions accept their branch models directly through `From`.
    for (const [union, node] of [
      ['Node2dChild', 'Node2d'],
      ['Node3dChild', 'Node3d'],
    ] as const) {
      const childPath = join(
        targets.rust,
        `${union.replace(/([a-z0-9])([A-Z])/g, '$1_$2').toLowerCase()}.rs`
      );
      const childText = readFileSync(childPath, 'utf8');
      if (!childText.includes('impl From<models::StoryboardSprite>')) {
        const additions = `
impl From<models::StoryboardSprite> for ${union} {
    fn from(value: models::StoryboardSprite) -> Self {
        Self::StoryboardSprite(Box::new(value))
    }
}

impl From<models::StoryboardLayer> for ${union} {
    fn from(value: models::StoryboardLayer) -> Self {
        Self::StoryboardLayer(Box::new(value))
    }
}

impl From<models::${node}> for ${union} {
    fn from(value: models::${node}) -> Self {
        Self::${node}(Box::new(value))
    }
}
`;
        writeFileSync(childPath, `${childText}${additions}`, 'utf8');
      }
    }

    // Typed command endpoint values need ergonomic constructors because the
    // generated discriminated `oneOf` inner `Kind` enums are module-private.
    const appendOnce = (fileName: string, marker: string, addition: string): void => {
      const filePath = join(targets.rust, fileName);
      const current = readFileSync(filePath, 'utf8');
      if (current.includes(marker)) return;
      writeFileSync(filePath, `${current.replace(/\s*$/, '\n')}${addition}`, 'utf8');
    };
    appendOnce(
      'baked_value_scalar.rs',
      'pub fn scalar(value: f64)',
      `
impl BakedValueScalar {
    /// Builds a scalar command value.
    pub fn scalar(value: f64) -> Self {
        Self { kind: Kind::Scalar, value }
    }
}
`
    );
    appendOnce(
      'baked_value_vector2.rs',
      'pub fn vector2(value: models::Vector2)',
      `
impl BakedValueVector2 {
    /// Builds a 2D vector command value.
    pub fn vector2(value: models::Vector2) -> Self {
        Self { kind: Kind::Vector2, value: Box::new(value) }
    }
}
`
    );
    appendOnce(
      'command_value_scalar.rs',
      'pub fn scalar(value: f64)',
      `
impl CommandValueScalar {
    /// Builds a scalar command value.
    pub fn scalar(value: f64) -> Self {
        Self { kind: Kind::Scalar, value }
    }
}
`
    );
    appendOnce(
      'command_value_vector2.rs',
      'pub fn vector2(value: models::Vector2)',
      `
impl CommandValueVector2 {
    /// Builds a 2D vector command value.
    pub fn vector2(value: models::Vector2) -> Self {
        Self { kind: Kind::Vector2, value: Box::new(value) }
    }
}
`
    );
    appendOnce(
      'command_value_color.rs',
      'pub fn color(value: models::Color4)',
      `
impl CommandValueColor {
    /// Builds a color command value.
    pub fn color(value: models::Color4) -> Self {
        Self { kind: Kind::Color, value: Box::new(value) }
    }
}
`
    );
    appendOnce(
      'command_value_parameter.rs',
      'pub fn parameter(value: models::ParameterValue)',
      `
impl CommandValueParameter {
    /// Builds a parameter command value.
    pub fn parameter(value: models::ParameterValue) -> Self {
        Self { kind: Kind::Parameter, value: Box::new(value) }
    }
}
`
    );
    appendOnce(
      'command_value_none.rs',
      'pub fn none()',
      `
impl CommandValueNone {
    /// Builds an absent command value.
    pub fn none() -> Self {
        Self { kind: Kind::None }
    }
}
`
    );
    appendOnce(
      'command_value.rs',
      'pub fn scalar(value: f64) -> Self',
      `
impl CommandValue {
    /// Builds a scalar command value.
    pub fn scalar(value: f64) -> Self {
        Self::CommandValueScalar(Box::new(models::CommandValueScalar::scalar(value)))
    }

    /// Builds a 2D vector command value.
    pub fn vector2(value: models::Vector2) -> Self {
        Self::CommandValueVector2(Box::new(models::CommandValueVector2::vector2(value)))
    }

    /// Builds a color command value.
    pub fn color(value: models::Color4) -> Self {
        Self::CommandValueColor(Box::new(models::CommandValueColor::color(value)))
    }

    /// Builds a parameter command value.
    pub fn parameter(value: models::ParameterValue) -> Self {
        Self::CommandValueParameter(Box::new(models::CommandValueParameter::parameter(value)))
    }

    /// Builds an absent command value.
    pub fn none() -> Self {
        Self::CommandValueNone(Box::new(models::CommandValueNone::none()))
    }
}

impl From<f64> for CommandValue {
    fn from(value: f64) -> Self {
        Self::scalar(value)
    }
}

impl From<models::Vector2> for CommandValue {
    fn from(value: models::Vector2) -> Self {
        Self::vector2(value)
    }
}

impl From<models::Color4> for CommandValue {
    fn from(value: models::Color4) -> Self {
        Self::color(value)
    }
}
`
    );

    // `Box2` only wraps two `Vector2` values; keep them inline so the public
    // convention bounds can be `const`s without heap allocation.
    const box2Path = join(targets.rust, 'box2.rs');
    const box2 = readFileSync(box2Path, 'utf8')
      .replaceAll('pub max: Box<models::Vector2>,', 'pub max: models::Vector2,')
      .replaceAll('pub min: Box<models::Vector2>,', 'pub min: models::Vector2,')
      .replace(
        '        Box2 {\n            max: Box::new(max),\n            min: Box::new(min),\n        }',
        '        Box2 { max, min }'
      );
    writeFileSync(box2Path, box2, 'utf8');
    restructureRustGenerated(targets.rust);
    emitRustOsbClient();
    execSync('cargo fmt -p osb-sdk', { cwd: root, stdio: 'inherit', shell: true });
    console.log(`openapi: generated Rust SDK models into ${targets.rust}`);
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
