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

/** Adds typed command endpoint factories to the `CommandValue` oneOf model. */
export function addCommandValueFactories(modelDir: string): void {
  const path = join(modelDir, 'CommandValue.java');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  if (text.includes('public static CommandValue scalar(')) return;
  const marker =
    '  public static void validateJsonElement(JsonElement jsonElement) throws IOException {';
  if (!text.includes(marker)) return;
  const factories = `  /** Creates a scalar command endpoint value. */
  public static CommandValue scalar(double value) {
    return new CommandValue(new CommandValueScalar().kind(CommandValueScalar.KindEnum.SCALAR).value(value));
  }

  /** Creates a 2D vector command endpoint value. */
  public static CommandValue vector2(Vector2 value) {
    return new CommandValue(new CommandValueVector2().kind(CommandValueVector2.KindEnum.VECTOR2).value(value));
  }

  /** Creates a color command endpoint value. */
  public static CommandValue color(Color4 value) {
    return new CommandValue(new CommandValueColor().kind(CommandValueColor.KindEnum.COLOR).value(value));
  }

  /** Creates a parameter command endpoint value. */
  public static CommandValue parameter(ParameterValue value) {
    return new CommandValue(new CommandValueParameter().kind(CommandValueParameter.KindEnum.PARAMETER).value(value));
  }

  /** Creates an absent command endpoint value. */
  public static CommandValue none() {
    return new CommandValue(new CommandValueNone().kind(CommandValueNone.KindEnum.NONE));
  }

`;
  text = text.replace(marker, factories + marker);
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
