import { readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectJavaTransport } from './accessors';
export { emitJavaClient } from '../../osb_client';

import { specPath } from '../../shared';

/** Adds `CubicBezierEasing(x1, y1, x2, y2, amplify?)` constructors. */
export function addCubicBezierConstructors(modelDir: string): void {
  const path = join(modelDir, 'CubicBezierEasing.java');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  if (text.includes('public CubicBezierEasing(Double x1')) return;
  const marker = '  public CubicBezierEasing() {\n  }';
  if (!text.includes(marker)) return;
  const constructors = `  public CubicBezierEasing() {
  }

  /**
   * Creates a cubic-bezier easing from its control points.
   *
   * @param x1 The first control point's x coordinate.
   * @param y1 The first control point's y coordinate.
   * @param x2 The second control point's x coordinate.
   * @param y2 The second control point's y coordinate.
   */
  public CubicBezierEasing(Double x1, Double y1, Double x2, Double y2) {
    this(x1, y1, x2, y2, null);
  }

  /**
   * Creates a cubic-bezier easing from its control points and amplification.
   *
   * @param x1 The first control point's x coordinate.
   * @param y1 The first control point's y coordinate.
   * @param x2 The second control point's x coordinate.
   * @param y2 The second control point's y coordinate.
   * @param amplify The optional amplification scalar.
   */
  public CubicBezierEasing(Double x1, Double y1, Double x2, Double y2, Double amplify) {
    this.x1 = x1;
    this.y1 = y1;
    this.x2 = x2;
    this.y2 = y2;
    this.amplify = amplify;
  }`;
  text = text.replace(marker, constructors, 1);
  writeFileSync(path, text, 'utf8');
}

/** Adds required-field positional constructors to generated Java model classes. */
export function addRequiredModelConstructors(modelDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: { schemas: Record<string, { required?: string[] }> };
  };
  const primitives = new Set([
    'boolean',
    'byte',
    'char',
    'short',
    'int',
    'long',
    'float',
    'double',
  ]);
  for (const file of readdirSync(modelDir).filter(file => file.endsWith('.java'))) {
    const name = file.slice(0, -5);
    const required = [...(spec.components.schemas[name]?.required ?? [])].sort();
    if (required.length === 0) continue;
    const path = join(modelDir, file);
    const lines = readFileSync(path, 'utf8').split('\n');
    const types = new Map<string, string>();
    for (const line of lines) {
      const match = /^\s*private\s+(?!static)(.+?)\s+(\w+)(?:\s*=\s*[^;]+)?;\s*$/.exec(line);
      if (match) types.set(match[2]!, match[1]!.trim());
    }
    if (required.some(property => !types.has(property))) continue;
    const hasParameterizedConstructor = lines.some(line => {
      const match = new RegExp(`^  public ${name}\\((.+)\\)\\s*\\{$`).exec(line);
      return match !== null && match[1]!.trim().length > 0;
    });
    if (hasParameterizedConstructor) continue;
    const markerIndex = lines.findIndex(line => line === `  public ${name}() {`);
    if (markerIndex < 0) continue;
    let endIndex = markerIndex + 1;
    while (endIndex < lines.length && lines[endIndex] !== '  }') endIndex++;
    const parameters = required.map(property => `${types.get(property)!} ${property}`).join(', ');
    const assignments = required.map(property => {
      const type = types.get(property)!;
      return primitives.has(type)
        ? `    this.${property} = ${property};`
        : `    this.${property} = java.util.Objects.requireNonNull(${property}, "${property}");`;
    });
    const javadoc = [
      '  /**',
      `   * Creates a new {@code ${name}} with its required fields populated.`,
      '   *',
      ...required.map(property => `   * @param ${property} the ${property} value`),
      '   */',
    ];
    lines.splice(
      endIndex + 1,
      0,
      '',
      ...javadoc,
      `  public ${name}(${parameters}) {`,
      ...assignments,
      '  }'
    );
    writeFileSync(path, lines.join('\n'), 'utf8');
  }
}
