import { execSync } from 'node:child_process';
import { cpSync, mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { emitRustOsbClient } from '../osb_client';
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
    emitRustOsbClient();
    execSync('cargo fmt -p osb-sdk', { cwd: root, stdio: 'inherit', shell: true });
    console.log(`openapi: generated Rust SDK models into ${targets.rust}`);
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
