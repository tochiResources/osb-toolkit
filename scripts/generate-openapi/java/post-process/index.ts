import { readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { emitJavaClient } from '../../osb_client';

import { specPath } from '../../shared';

/** Adds `CubicBezierEasing(x1, y1, x2, y2, intensity?)` constructors. */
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
   * Creates a cubic-bezier easing from its control points and intensity.
   *
   * @param x1 The first control point's x coordinate.
   * @param y1 The first control point's y coordinate.
   * @param x2 The second control point's x coordinate.
   * @param y2 The second control point's y coordinate.
   * @param intensity The optional intensity multiplier.
   */
  public CubicBezierEasing(Double x1, Double y1, Double x2, Double y2, Double intensity) {
    this.x1 = x1;
    this.y1 = y1;
    this.x2 = x2;
    this.y2 = y2;
    this.intensity = intensity == null ? 1.0 : intensity;
  }`;
  text = text.replace(marker, constructors, 1);
  writeFileSync(path, text, 'utf8');
}

/** Adds typed command endpoint factories to the `CommandValue` oneOf model. */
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
    const schema = spec.components.schemas[name];
    const required = [...(schema?.required ?? [])]
      .filter(property => !schema?.properties?.[property]?.readOnly)
      .sort();
    const path = join(modelDir, file);
    let source = readFileSync(path, 'utf8');
    const readOnly = Object.entries(schema?.properties ?? {})
      .filter(([, property]) => property.readOnly)
      .map(([property]) => property);
    if (readOnly.length > 0) {
      const lines = source.split('\n');
      for (let index = 0; index < lines.length;) {
        if (!lines[index]!.startsWith(`  public ${name}(`)) {
          index++;
          continue;
        }
        let end = index;
        while (end < lines.length && !lines[end]!.includes(') {')) end++;
        if (end >= lines.length) break;
        const signature = lines.slice(index, end + 1).join('\n');
        const open = signature.indexOf('(');
        const close = signature.lastIndexOf(')');
        const params = signature
          .slice(open + 1, close)
          .split(',')
          .map(part => part.trim())
          .filter(Boolean)
          .map(part => /(\w+)$/.exec(part)?.[1] ?? '');
        if (!params.some(param => readOnly.includes(param))) {
          index = end + 1;
          continue;
        }
        let bodyEnd = end;
        while (bodyEnd < lines.length && lines[bodyEnd] !== '  }') bodyEnd++;
        let start = index;
        while (start > 0) {
          const previous = lines[start - 1]!.trim();
          if (
            previous === '' ||
            previous.startsWith('/**') ||
            previous.startsWith('*') ||
            previous === '*/' ||
            previous.startsWith('*/')
          ) {
            start--;
            if (previous.startsWith('/**')) break;
          } else {
            break;
          }
        }
        lines.splice(start, bodyEnd - start + 1);
        index = start;
      }
      source = lines.join('\n');
    }
    if (required.length === 0) {
      writeFileSync(path, source, 'utf8');
      continue;
    }
    const lines = source.split('\n');
    const types = new Map<string, string>();
    for (const line of lines) {
      const match = /^\s*private\s+(?!static)(.+?)\s+(\w+)(?:\s*=\s*[^;]+)?;\s*$/.exec(line);
      if (match) types.set(match[2]!, match[1]!.trim());
    }
    if (required.some(property => !types.has(property))) continue;
    const existingConstructors = [
      ...source.matchAll(new RegExp(`public ${name}\\(([\\s\\S]*?)\\)\\s*\\{`, 'g')),
    ].map(match =>
      match[1]!
        .split(',')
        .map(part => part.trim())
        .filter(Boolean)
        .map(part => part.replace(/\s+\w+$/, '').trim())
    );
    const requiredTypes = required.map(property => types.get(property)!);
    const hasMatchingConstructor = existingConstructors.some(
      params =>
        params.length === requiredTypes.length &&
        params.every((type, index) => type === requiredTypes[index])
    );
    if (hasMatchingConstructor) continue;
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

/** Adds a positional `Easing(value, intensity?)` constructor to the named easing model. */
export function addEasingConstructors(modelDir: string): void {
  const path = join(modelDir, 'Easing.java');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  if (text.includes('public Easing(OsbEasing value')) return;
  const marker = '  public Easing() {\n  }';
  if (!text.includes(marker)) return;
  const constructor = `  public Easing() {
  }

  public Easing(OsbEasing value) {
    this(value, 1.0);
  }

  public Easing(OsbEasing value, Double intensity) {
    this.value = value;
    this.intensity = intensity == null ? 1.0 : intensity;
  }`;
  text = text.replace(marker, constructor, 1);
  writeFileSync(path, text, 'utf8');
}

/** Rewrites math model constructors to OpenTK-compatible component order. */
export function fixJavaMathConstructors(modelDir: string): void {
  const rewrite = (file: string, pattern: RegExp, replacement: string): void => {
    const path = join(modelDir, file);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      return;
    }
    text = text.replace(pattern, replacement);
    writeFileSync(path, text, 'utf8');
  };
  rewrite(
    'Vector4.java',
    /  public Vector4\(Double w, Double x, Double y, Double z\) \{[\s\S]*?\n  \}/,
    `  public Vector4(Double x, Double y, Double z, Double w) {
    this.x = java.util.Objects.requireNonNull(x, "x");
    this.y = java.util.Objects.requireNonNull(y, "y");
    this.z = java.util.Objects.requireNonNull(z, "z");
    this.w = java.util.Objects.requireNonNull(w, "w");
  }`
  );
  rewrite(
    'Color4.java',
    /  public Color4\(Double a, Double b, Double g, Double r\) \{[\s\S]*?\n  \}/,
    `  public Color4(Double r, Double g, Double b, Double a) {
    this.r = java.util.Objects.requireNonNull(r, "r");
    this.g = java.util.Objects.requireNonNull(g, "g");
    this.b = java.util.Objects.requireNonNull(b, "b");
    this.a = java.util.Objects.requireNonNull(a, "a");
  }`
  );
  rewrite(
    'Quaternion.java',
    /  public Quaternion\(Double w, Double x, Double y, Double z\) \{[\s\S]*?\n  \}/,
    `  public Quaternion(Double x, Double y, Double z, Double w) {
    this.x = java.util.Objects.requireNonNull(x, "x");
    this.y = java.util.Objects.requireNonNull(y, "y");
    this.z = java.util.Objects.requireNonNull(z, "z");
    this.w = java.util.Objects.requireNonNull(w, "w");
  }`
  );
  rewrite(
    'Box2.java',
    /  public Box2\(Vector2 max, Vector2 min\) \{[\s\S]*?\n  \}/,
    `  public Box2(Vector2 min, Vector2 max) {
    this.min = java.util.Objects.requireNonNull(min, "min");
    this.max = java.util.Objects.requireNonNull(max, "max");
  }`
  );
}

