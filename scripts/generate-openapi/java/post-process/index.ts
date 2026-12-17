import { readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectJavaTransport } from './accessors';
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
    this.intensity = intensity == null ? 2.0 : intensity;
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

/** Adds OpenTK.Mathematics-style constructors, static fields, factories and operations. */
export function addJavaMathConvenience(modelDir: string): void {
  const inject = (file: string, markerText: string, text: string): void => {
    const path = join(modelDir, file);
    let current: string;
    try {
      current = readFileSync(path, 'utf8');
    } catch {
      return;
    }
    if (current.includes(markerText)) return;
    const markers = [
      '  @Override\n  public boolean equals(Object o) {',
      '  public static HashSet<String> openapiFields;',
      '  private String toIndentedString(Object o) {',
    ];
    const marker = markers.find(candidate => current.includes(candidate));
    if (!marker) return;
    current = current.replace(marker, `${text}\n\n${marker}`);
    writeFileSync(path, current, 'utf8');
  };

  inject(
    'Vector2.java',
    'public static final Vector2 ZERO',
    `  public static final Vector2 ZERO = new Vector2(0.0, 0.0);
  public static final Vector2 Zero = ZERO;
  public static final Vector2 ONE = new Vector2(1.0, 1.0);
  public static final Vector2 One = ONE;
  public static final Vector2 UNIT_X = new Vector2(1.0, 0.0);
  public static final Vector2 UnitX = UNIT_X;
  public static final Vector2 UNIT_Y = new Vector2(0.0, 1.0);
  public static final Vector2 UnitY = UNIT_Y;

  public Vector2(Double value) {
    this(value, value);
  }

  public static Vector2 zero() { return new Vector2(0.0, 0.0); }
  public static Vector2 one() { return new Vector2(1.0, 1.0); }
  public static Vector2 unitX() { return new Vector2(1.0, 0.0); }
  public static Vector2 unitY() { return new Vector2(0.0, 1.0); }
  public static Vector2 fromScalar(double value) { return new Vector2(value, value); }
  public double length() { return Math.sqrt(getX() * getX() + getY() * getY()); }
  public double lengthSquared() { return getX() * getX() + getY() * getY(); }
  public Vector2 add(Vector2 other) { return new Vector2(getX() + other.getX(), getY() + other.getY()); }
  public Vector2 subtract(Vector2 other) { return new Vector2(getX() - other.getX(), getY() - other.getY()); }
  public Vector2 multiply(double factor) { return new Vector2(getX() * factor, getY() * factor); }
  public Vector2 divide(double factor) { return new Vector2(getX() / factor, getY() / factor); }
  public double dot(Vector2 other) { return getX() * other.getX() + getY() * other.getY(); }
  public double distance(Vector2 other) { return subtract(other).length(); }
  public Vector2 lerp(Vector2 other, double amount) {
    return new Vector2(getX() + (other.getX() - getX()) * amount, getY() + (other.getY() - getY()) * amount);
  }
  public Vector2 normalized() {
    double length = length();
    return length == 0.0 ? new Vector2(getX(), getY()) : divide(length);
  }
  public void normalize() {
    Vector2 value = normalized();
    setX(value.getX());
    setY(value.getY());
  }
  public Vector2 perpendicular() { return new Vector2(-getY(), getX()); }
  public Vector2 clamp(Vector2 min, Vector2 max) {
    return new Vector2(
        Math.min(Math.max(getX(), min.getX()), max.getX()),
        Math.min(Math.max(getY(), min.getY()), max.getY()));
  }
  public Vector2 min(Vector2 other) { return new Vector2(Math.min(getX(), other.getX()), Math.min(getY(), other.getY())); }
  public Vector2 max(Vector2 other) { return new Vector2(Math.max(getX(), other.getX()), Math.max(getY(), other.getY())); }
  public static Vector2 add(Vector2 a, Vector2 b) { return a.add(b); }
  public static Vector2 subtract(Vector2 a, Vector2 b) { return a.subtract(b); }
  public static Vector2 multiply(Vector2 a, double factor) { return a.multiply(factor); }
  public static Vector2 divide(Vector2 a, double factor) { return a.divide(factor); }
  public static double dot(Vector2 a, Vector2 b) { return a.dot(b); }
  public static double distance(Vector2 a, Vector2 b) { return a.distance(b); }
  public static Vector2 lerp(Vector2 a, Vector2 b, double amount) { return a.lerp(b, amount); }
  public static Vector2 min(Vector2 a, Vector2 b) { return a.min(b); }
  public static Vector2 max(Vector2 a, Vector2 b) { return a.max(b); }
  public static Vector2 normalize(Vector2 a) { return a.normalized(); }`
  );

  inject(
    'Vector3.java',
    'public static final Vector3 ZERO',
    `  public static final Vector3 ZERO = new Vector3(0.0, 0.0, 0.0);
  public static final Vector3 Zero = ZERO;
  public static final Vector3 ONE = new Vector3(1.0, 1.0, 1.0);
  public static final Vector3 One = ONE;
  public static final Vector3 UNIT_X = new Vector3(1.0, 0.0, 0.0);
  public static final Vector3 UnitX = UNIT_X;
  public static final Vector3 UNIT_Y = new Vector3(0.0, 1.0, 0.0);
  public static final Vector3 UnitY = UNIT_Y;
  public static final Vector3 UNIT_Z = new Vector3(0.0, 0.0, 1.0);
  public static final Vector3 UnitZ = UNIT_Z;

  public Vector3(Double value) { this(value, value, value); }

  public static Vector3 zero() { return new Vector3(0.0, 0.0, 0.0); }
  public static Vector3 one() { return new Vector3(1.0, 1.0, 1.0); }
  public static Vector3 unitX() { return new Vector3(1.0, 0.0, 0.0); }
  public static Vector3 unitY() { return new Vector3(0.0, 1.0, 0.0); }
  public static Vector3 unitZ() { return new Vector3(0.0, 0.0, 1.0); }
  public static Vector3 fromScalar(double value) { return new Vector3(value, value, value); }
  public double length() { return Math.sqrt(getX() * getX() + getY() * getY() + getZ() * getZ()); }
  public double lengthSquared() { return getX() * getX() + getY() * getY() + getZ() * getZ(); }
  public Vector3 add(Vector3 other) { return new Vector3(getX() + other.getX(), getY() + other.getY(), getZ() + other.getZ()); }
  public Vector3 subtract(Vector3 other) { return new Vector3(getX() - other.getX(), getY() - other.getY(), getZ() - other.getZ()); }
  public Vector3 multiply(double factor) { return new Vector3(getX() * factor, getY() * factor, getZ() * factor); }
  public Vector3 divide(double factor) { return new Vector3(getX() / factor, getY() / factor, getZ() / factor); }
  public double dot(Vector3 other) { return getX() * other.getX() + getY() * other.getY() + getZ() * other.getZ(); }
  public Vector3 cross(Vector3 other) {
    return new Vector3(
        getY() * other.getZ() - getZ() * other.getY(),
        getZ() * other.getX() - getX() * other.getZ(),
        getX() * other.getY() - getY() * other.getX());
  }
  public double distance(Vector3 other) { return subtract(other).length(); }
  public Vector3 lerp(Vector3 other, double amount) {
    return new Vector3(
        getX() + (other.getX() - getX()) * amount,
        getY() + (other.getY() - getY()) * amount,
        getZ() + (other.getZ() - getZ()) * amount);
  }
  public Vector3 normalized() {
    double length = length();
    return length == 0.0 ? new Vector3(getX(), getY(), getZ()) : divide(length);
  }
  public void normalize() {
    Vector3 value = normalized();
    setX(value.getX());
    setY(value.getY());
    setZ(value.getZ());
  }
  public Vector2 xy() { return new Vector2(getX(), getY()); }
  public static Vector3 add(Vector3 a, Vector3 b) { return a.add(b); }
  public static Vector3 subtract(Vector3 a, Vector3 b) { return a.subtract(b); }
  public static Vector3 multiply(Vector3 a, double factor) { return a.multiply(factor); }
  public static Vector3 divide(Vector3 a, double factor) { return a.divide(factor); }
  public static double dot(Vector3 a, Vector3 b) { return a.dot(b); }
  public static Vector3 cross(Vector3 a, Vector3 b) { return a.cross(b); }
  public static double distance(Vector3 a, Vector3 b) { return a.distance(b); }
  public static Vector3 lerp(Vector3 a, Vector3 b, double amount) { return a.lerp(b, amount); }
  public static Vector3 normalize(Vector3 a) { return a.normalized(); }`
  );

  inject(
    'Vector4.java',
    'public static final Vector4 ZERO',
    `  public static final Vector4 ZERO = new Vector4(0.0, 0.0, 0.0, 0.0);
  public static final Vector4 Zero = ZERO;
  public static final Vector4 ONE = new Vector4(1.0, 1.0, 1.0, 1.0);
  public static final Vector4 One = ONE;
  public static final Vector4 UNIT_X = new Vector4(1.0, 0.0, 0.0, 0.0);
  public static final Vector4 UnitX = UNIT_X;
  public static final Vector4 UNIT_Y = new Vector4(0.0, 1.0, 0.0, 0.0);
  public static final Vector4 UnitY = UNIT_Y;
  public static final Vector4 UNIT_Z = new Vector4(0.0, 0.0, 1.0, 0.0);
  public static final Vector4 UnitZ = UNIT_Z;
  public static final Vector4 UNIT_W = new Vector4(0.0, 0.0, 0.0, 1.0);
  public static final Vector4 UnitW = UNIT_W;

  public Vector4(Double value) { this(value, value, value, value); }

  public static Vector4 zero() { return new Vector4(0.0, 0.0, 0.0, 0.0); }
  public static Vector4 one() { return new Vector4(1.0, 1.0, 1.0, 1.0); }
  public static Vector4 fromScalar(double value) { return new Vector4(value, value, value, value); }
  public double length() { return Math.sqrt(getX() * getX() + getY() * getY() + getZ() * getZ() + getW() * getW()); }
  public double lengthSquared() { return getX() * getX() + getY() * getY() + getZ() * getZ() + getW() * getW(); }
  public Vector4 add(Vector4 other) {
    return new Vector4(getX() + other.getX(), getY() + other.getY(), getZ() + other.getZ(), getW() + other.getW());
  }
  public Vector4 subtract(Vector4 other) {
    return new Vector4(getX() - other.getX(), getY() - other.getY(), getZ() - other.getZ(), getW() - other.getW());
  }
  public Vector4 multiply(double factor) {
    return new Vector4(getX() * factor, getY() * factor, getZ() * factor, getW() * factor);
  }
  public Vector4 divide(double factor) {
    return new Vector4(getX() / factor, getY() / factor, getZ() / factor, getW() / factor);
  }
  public double dot(Vector4 other) {
    return getX() * other.getX() + getY() * other.getY() + getZ() * other.getZ() + getW() * other.getW();
  }
  public double distance(Vector4 other) { return subtract(other).length(); }
  public Vector4 lerp(Vector4 other, double amount) {
    return new Vector4(
        getX() + (other.getX() - getX()) * amount,
        getY() + (other.getY() - getY()) * amount,
        getZ() + (other.getZ() - getZ()) * amount,
        getW() + (other.getW() - getW()) * amount);
  }
  public Vector4 normalized() {
    double length = length();
    return length == 0.0 ? new Vector4(getX(), getY(), getZ(), getW()) : divide(length);
  }
  public void normalize() {
    Vector4 value = normalized();
    setX(value.getX());
    setY(value.getY());
    setZ(value.getZ());
    setW(value.getW());
  }
  public Vector3 xyz() { return new Vector3(getX(), getY(), getZ()); }
  public static Vector4 add(Vector4 a, Vector4 b) { return a.add(b); }
  public static Vector4 subtract(Vector4 a, Vector4 b) { return a.subtract(b); }
  public static Vector4 multiply(Vector4 a, double factor) { return a.multiply(factor); }
  public static Vector4 divide(Vector4 a, double factor) { return a.divide(factor); }
  public static double dot(Vector4 a, Vector4 b) { return a.dot(b); }
  public static Vector4 lerp(Vector4 a, Vector4 b, double amount) { return a.lerp(b, amount); }
  public static Vector4 normalize(Vector4 a) { return a.normalized(); }`
  );

  inject(
    'Box2.java',
    'public static final Box2 ZERO',
    `  public static final Box2 ZERO = new Box2(new Vector2(0.0, 0.0), new Vector2(0.0, 0.0));
  public static final Box2 Zero = ZERO;

  public Vector2 getCenter() { return getMin().add(getMax()).multiply(0.5); }
  public Vector2 getSize() { return getMax().subtract(getMin()); }
  public Vector2 getHalfSize() { return getSize().multiply(0.5); }
  public double getWidth() { return getMax().getX() - getMin().getX(); }
  public double getHeight() { return getMax().getY() - getMin().getY(); }
  public boolean contains(Vector2 point) {
    return point.getX() >= getMin().getX() && point.getX() <= getMax().getX()
        && point.getY() >= getMin().getY() && point.getY() <= getMax().getY();
  }
  public boolean intersects(Box2 other) {
    return getMin().getX() <= other.getMax().getX() && getMax().getX() >= other.getMin().getX()
        && getMin().getY() <= other.getMax().getY() && getMax().getY() >= other.getMin().getY();
  }
  public Box2 inflated(Vector2 amount) { return new Box2(getMin().subtract(amount), getMax().add(amount)); }
  public Box2 translated(Vector2 offset) { return new Box2(getMin().add(offset), getMax().add(offset)); }
  public static Box2 zero() { return new Box2(new Vector2(0.0, 0.0), new Vector2(0.0, 0.0)); }
  public static Box2 fromCenterSize(Vector2 center, Vector2 size) {
    Vector2 half = size.multiply(0.5);
    return new Box2(center.subtract(half), center.add(half));
  }
  public static Box2 fromPoints(java.util.List<Vector2> points) {
    if (points.isEmpty()) return zero();
    Vector2 min = points.get(0);
    Vector2 max = points.get(0);
    for (Vector2 point : points) {
      min = min.min(point);
      max = max.max(point);
    }
    return new Box2(min, max);
  }`
  );

  inject(
    'Quaternion.java',
    'public static final Quaternion IDENTITY',
    `  public static final Quaternion IDENTITY = new Quaternion(0.0, 0.0, 0.0, 1.0);
  public static final Quaternion Identity = IDENTITY;
  public static final Quaternion ZERO = new Quaternion(0.0, 0.0, 0.0, 0.0);
  public static final Quaternion Zero = ZERO;

  public static Quaternion identity() { return new Quaternion(0.0, 0.0, 0.0, 1.0); }
  public double length() { return Math.sqrt(getX() * getX() + getY() * getY() + getZ() * getZ() + getW() * getW()); }
  public double lengthSquared() { return getX() * getX() + getY() * getY() + getZ() * getZ() + getW() * getW(); }
  public Quaternion normalized() {
    double length = length();
    return length == 0.0 ? identity() : new Quaternion(getX() / length, getY() / length, getZ() / length, getW() / length);
  }
  public void normalize() {
    Quaternion value = normalized();
    setX(value.getX()); setY(value.getY()); setZ(value.getZ()); setW(value.getW());
  }
  public Quaternion conjugate() { return new Quaternion(-getX(), -getY(), -getZ(), getW()); }
  public Quaternion inverted() {
    double lengthSquared = lengthSquared();
    if (lengthSquared == 0.0) return identity();
    Quaternion c = conjugate();
    return new Quaternion(c.getX() / lengthSquared, c.getY() / lengthSquared, c.getZ() / lengthSquared, c.getW() / lengthSquared);
  }
  public Vector3 transform(Vector3 vector) {
    Quaternion q = normalized();
    Vector3 u = new Vector3(q.getX(), q.getY(), q.getZ());
    Vector3 t = u.cross(vector).multiply(2.0);
    return vector.add(t.multiply(q.getW())).add(u.cross(t));
  }
  public Matrix4 toMatrix() {
    Quaternion q = normalized();
    double xx = q.getX() * q.getX(), yy = q.getY() * q.getY(), zz = q.getZ() * q.getZ();
    double xy = q.getX() * q.getY(), xz = q.getX() * q.getZ(), yz = q.getY() * q.getZ();
    double wx = q.getW() * q.getX(), wy = q.getW() * q.getY(), wz = q.getW() * q.getZ();
    java.util.List<Double> m = new java.util.ArrayList<>();
    m.add(1 - 2 * (yy + zz)); m.add(2 * (xy + wz)); m.add(2 * (xz - wy)); m.add(0.0);
    m.add(2 * (xy - wz)); m.add(1 - 2 * (xx + zz)); m.add(2 * (yz + wx)); m.add(0.0);
    m.add(2 * (xz + wy)); m.add(2 * (yz - wx)); m.add(1 - 2 * (xx + yy)); m.add(0.0);
    m.add(0.0); m.add(0.0); m.add(0.0); m.add(1.0);
    return new Matrix4(m);
  }
  public static Quaternion fromAxisAngle(Vector3 axis, double angle) {
    Vector3 normalized = axis.normalized();
    double sin = Math.sin(angle * 0.5);
    return new Quaternion(normalized.getX() * sin, normalized.getY() * sin, normalized.getZ() * sin, Math.cos(angle * 0.5));
  }
  public static Quaternion fromEulerAngles(double x, double y, double z) {
    double sx = Math.sin(x * 0.5), cx = Math.cos(x * 0.5);
    double sy = Math.sin(y * 0.5), cy = Math.cos(y * 0.5);
    double sz = Math.sin(z * 0.5), cz = Math.cos(z * 0.5);
    return new Quaternion(
        sx * cy * cz - cx * sy * sz,
        cx * sy * cz + sx * cy * sz,
        cx * cy * sz - sx * sy * cz,
        cx * cy * cz + sx * sy * sz);
  }
  public static Quaternion fromEuler(double x, double y, double z) { return fromEulerAngles(x, y, z); }
  public Quaternion multiply(Quaternion other) {
    return new Quaternion(
        getW() * other.getX() + getX() * other.getW() + getY() * other.getZ() - getZ() * other.getY(),
        getW() * other.getY() - getX() * other.getZ() + getY() * other.getW() + getZ() * other.getX(),
        getW() * other.getZ() + getX() * other.getY() - getY() * other.getX() + getZ() * other.getW(),
        getW() * other.getW() - getX() * other.getX() - getY() * other.getY() - getZ() * other.getZ());
  }
  public static Quaternion slerp(Quaternion a, Quaternion b, double amount) {
    Quaternion first = a.normalized();
    Quaternion second = b.normalized();
    double dot = first.getX() * second.getX() + first.getY() * second.getY()
        + first.getZ() * second.getZ() + first.getW() * second.getW();
    if (dot < 0.0) {
      second = new Quaternion(-second.getX(), -second.getY(), -second.getZ(), -second.getW());
      dot = -dot;
    }
    if (dot > 0.9995) {
      return new Quaternion(
          first.getX() + (second.getX() - first.getX()) * amount,
          first.getY() + (second.getY() - first.getY()) * amount,
          first.getZ() + (second.getZ() - first.getZ()) * amount,
          first.getW() + (second.getW() - first.getW()) * amount).normalized();
    }
    double theta = Math.acos(Math.min(Math.max(dot, -1.0), 1.0));
    double sinTheta = Math.sin(theta);
    double wa = Math.sin((1.0 - amount) * theta) / sinTheta;
    double wb = Math.sin(amount * theta) / sinTheta;
    return new Quaternion(
        first.getX() * wa + second.getX() * wb,
        first.getY() * wa + second.getY() * wb,
        first.getZ() * wa + second.getZ() * wb,
        first.getW() * wa + second.getW() * wb).normalized();
  }`
  );

  inject(
    'Color4.java',
    'public static final Color4 WHITE',
    `  public static final Color4 WHITE = new Color4(1.0, 1.0, 1.0, 1.0);
  public static final Color4 White = WHITE;
  public static final Color4 BLACK = new Color4(0.0, 0.0, 0.0, 1.0);
  public static final Color4 Black = BLACK;
  public static final Color4 TRANSPARENT = new Color4(1.0, 1.0, 1.0, 0.0);
  public static final Color4 Transparent = TRANSPARENT;
  public static final Color4 RED = new Color4(1.0, 0.0, 0.0, 1.0);
  public static final Color4 Red = RED;
  public static final Color4 GREEN = new Color4(0.0, 1.0, 0.0, 1.0);
  public static final Color4 Green = GREEN;
  public static final Color4 BLUE = new Color4(0.0, 0.0, 1.0, 1.0);
  public static final Color4 Blue = BLUE;
  public static final Color4 YELLOW = new Color4(1.0, 1.0, 0.0, 1.0);
  public static final Color4 Yellow = YELLOW;
  public static final Color4 CYAN = new Color4(0.0, 1.0, 1.0, 1.0);
  public static final Color4 Cyan = CYAN;
  public static final Color4 MAGENTA = new Color4(1.0, 0.0, 1.0, 1.0);
  public static final Color4 Magenta = MAGENTA;
  public static final Color4 GRAY = new Color4(0.5, 0.5, 0.5, 1.0);
  public static final Color4 Gray = GRAY;

  public Color4(Double r, Double g, Double b) { this(r, g, b, 1.0); }
  public static Color4 fromRgb(double r, double g, double b) { return new Color4(r, g, b, 1.0); }
  public static Color4 fromRgba8(int r, int g, int b, int a) {
    return new Color4(r / 255.0, g / 255.0, b / 255.0, a / 255.0);
  }
  public int[] toRgba8() {
    return new int[] {
        (int) Math.round(Math.min(Math.max(getR(), 0.0), 1.0) * 255.0),
        (int) Math.round(Math.min(Math.max(getG(), 0.0), 1.0) * 255.0),
        (int) Math.round(Math.min(Math.max(getB(), 0.0), 1.0) * 255.0),
        (int) Math.round(Math.min(Math.max(getA(), 0.0), 1.0) * 255.0)
    };
  }
  public static Color4 fromHsv(double hue, double saturation, double value, double alpha) {
    if (saturation == 0.0) return new Color4(value, value, value, alpha);
    double h = ((hue % 1.0 + 1.0) % 1.0) * 6.0;
    int i = (int) Math.floor(h);
    double f = h - i;
    double p = value * (1.0 - saturation);
    double q = value * (1.0 - saturation * f);
    double t = value * (1.0 - saturation * (1.0 - f));
    switch (i % 6) {
      case 0: return new Color4(value, t, p, alpha);
      case 1: return new Color4(q, value, p, alpha);
      case 2: return new Color4(p, value, t, alpha);
      case 3: return new Color4(p, q, value, alpha);
      case 4: return new Color4(t, p, value, alpha);
      default: return new Color4(value, p, q, alpha);
    }
  }
  public static Color4 fromHsv(double hue, double saturation, double value) {
    return fromHsv(hue, saturation, value, 1.0);
  }
  public static Color4 fromHsb(double hue, double saturation, double brightness, double alpha) {
    return fromHsv(hue, saturation, brightness, alpha);
  }
  public Color4 lerp(Color4 other, double amount) {
    return new Color4(
        getR() + (other.getR() - getR()) * amount,
        getG() + (other.getG() - getG()) * amount,
        getB() + (other.getB() - getB()) * amount,
        getA() + (other.getA() - getA()) * amount);
  }
  public static Color4 lerp(Color4 a, Color4 b, double amount) { return a.lerp(b, amount); }`
  );

  inject(
    'Matrix4.java',
    'public static final Matrix4 IDENTITY',
    `  public static final Matrix4 IDENTITY = new Matrix4(java.util.Arrays.asList(
      1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0));
  public static final Matrix4 Identity = IDENTITY;
  public static final Matrix4 ZERO = new Matrix4(java.util.Collections.nCopies(16, 0.0));
  public static final Matrix4 Zero = ZERO;

  public Matrix4(double... values) {
    this(java.util.Arrays.stream(values).boxed().toList());
  }
  public static Matrix4 identity() { return new Matrix4(new java.util.ArrayList<>(IDENTITY.getM())); }
  public static Matrix4 translation(Vector3 translation) {
    java.util.List<Double> m = identity().getM();
    m.set(12, translation.getX());
    m.set(13, translation.getY());
    m.set(14, translation.getZ());
    return new Matrix4(m);
  }
  public static Matrix4 scale(Vector3 scale) {
    java.util.List<Double> m = identity().getM();
    m.set(0, scale.getX()); m.set(5, scale.getY()); m.set(10, scale.getZ());
    return new Matrix4(m);
  }
  public static Matrix4 rotationX(double angle) {
    double s = Math.sin(angle), c = Math.cos(angle);
    java.util.List<Double> m = identity().getM();
    m.set(5, c); m.set(6, s); m.set(9, -s); m.set(10, c);
    return new Matrix4(m);
  }
  public static Matrix4 rotationY(double angle) {
    double s = Math.sin(angle), c = Math.cos(angle);
    java.util.List<Double> m = identity().getM();
    m.set(0, c); m.set(2, -s); m.set(8, s); m.set(10, c);
    return new Matrix4(m);
  }
  public static Matrix4 rotationZ(double angle) {
    double s = Math.sin(angle), c = Math.cos(angle);
    java.util.List<Double> m = identity().getM();
    m.set(0, c); m.set(1, s); m.set(4, -s); m.set(5, c);
    return new Matrix4(m);
  }
  public static Matrix4 fromEulerXyz(double x, double y, double z) {
    return rotationZ(z).multiply(rotationY(y)).multiply(rotationX(x));
  }
  public static Matrix4 fromQuaternion(Quaternion quaternion) {
    Quaternion q = quaternion.normalized();
    double xx = q.getX() * q.getX(), yy = q.getY() * q.getY(), zz = q.getZ() * q.getZ();
    double xy = q.getX() * q.getY(), xz = q.getX() * q.getZ(), yz = q.getY() * q.getZ();
    double wx = q.getW() * q.getX(), wy = q.getW() * q.getY(), wz = q.getW() * q.getZ();
    return new Matrix4(java.util.Arrays.asList(
        1.0 - 2.0 * (yy + zz), 2.0 * (xy + wz), 2.0 * (xz - wy), 0.0,
        2.0 * (xy - wz), 1.0 - 2.0 * (xx + zz), 2.0 * (yz + wx), 0.0,
        2.0 * (xz + wy), 2.0 * (yz - wx), 1.0 - 2.0 * (xx + yy), 0.0,
        0.0, 0.0, 0.0, 1.0));
  }
  public static Matrix4 lookAt(Vector3 eye, Vector3 target, Vector3 up) {
    Vector3 forward = target.subtract(eye).normalized();
    Vector3 side = forward.cross(up).normalized();
    Vector3 up2 = side.cross(forward);
    return new Matrix4(java.util.Arrays.asList(
        side.getX(), up2.getX(), -forward.getX(), 0.0,
        side.getY(), up2.getY(), -forward.getY(), 0.0,
        side.getZ(), up2.getZ(), -forward.getZ(), 0.0,
        -side.dot(eye), -up2.dot(eye), forward.dot(eye), 1.0));
  }
  public static Matrix4 perspective(double fovY, double aspect, double near, double far) {
    double f = 1.0 / Math.tan(fovY * 0.5), range = 1.0 / (near - far);
    java.util.List<Double> m = new java.util.ArrayList<>(java.util.Collections.nCopies(16, 0.0));
    m.set(0, f / aspect); m.set(5, f); m.set(10, (near + far) * range); m.set(11, -1.0); m.set(14, 2.0 * near * far * range);
    return new Matrix4(m);
  }
  public static Matrix4 orthographic(double left, double right, double bottom, double top, double near, double far) {
    java.util.List<Double> m = new java.util.ArrayList<>(java.util.Collections.nCopies(16, 0.0));
    m.set(0, 2.0 / (right - left)); m.set(5, 2.0 / (top - bottom)); m.set(10, -2.0 / (far - near));
    m.set(12, -(right + left) / (right - left)); m.set(13, -(top + bottom) / (top - bottom));
    m.set(14, -(far + near) / (far - near)); m.set(15, 1.0);
    return new Matrix4(m);
  }
  public Matrix4 multiply(Matrix4 other) {
    java.util.List<Double> o = new java.util.ArrayList<>(java.util.Collections.nCopies(16, 0.0));
    for (int col = 0; col < 4; col++) {
      for (int row = 0; row < 4; row++) {
        double sum = 0.0;
        for (int k = 0; k < 4; k++) {
          sum += getM().get(k * 4 + row) * other.getM().get(col * 4 + k);
        }
        o.set(col * 4 + row, sum);
      }
    }
    return new Matrix4(o);
  }
  public Vector4 transform(Vector4 value) {
    java.util.List<Double> m = getM();
    return new Vector4(
        m.get(0) * value.getX() + m.get(4) * value.getY() + m.get(8) * value.getZ() + m.get(12) * value.getW(),
        m.get(1) * value.getX() + m.get(5) * value.getY() + m.get(9) * value.getZ() + m.get(13) * value.getW(),
        m.get(2) * value.getX() + m.get(6) * value.getY() + m.get(10) * value.getZ() + m.get(14) * value.getW(),
        m.get(3) * value.getX() + m.get(7) * value.getY() + m.get(11) * value.getZ() + m.get(15) * value.getW());
  }
  public Vector3 transformPoint(Vector3 point) {
    Vector4 clip = transform(new Vector4(point.getX(), point.getY(), point.getZ(), 1.0));
    double w = clip.getW();
    if (Math.abs(w) < 1e-12) return new Vector3(clip.getX(), clip.getY(), clip.getZ());
    return new Vector3(clip.getX() / w, clip.getY() / w, clip.getZ() / w);
  }
  public static Vector3 transformPoint(Matrix4 matrix, Vector3 point) { return matrix.transformPoint(point); }
  public Matrix4 transpose() {
    java.util.List<Double> o = new java.util.ArrayList<>(java.util.Collections.nCopies(16, 0.0));
    for (int col = 0; col < 4; col++) {
      for (int row = 0; row < 4; row++) {
        o.set(col * 4 + row, getM().get(row * 4 + col));
      }
    }
    return new Matrix4(o);
  }
  public double determinant() {
    java.util.List<Double> m = getM();
    double det = 0.0;
    for (int col = 0; col < 4; col++) {
      java.util.List<Double> values = new java.util.ArrayList<>();
      for (int r = 0; r < 4; r++) {
        if (r == 0) continue;
        for (int c = 0; c < 4; c++) {
          if (c == col) continue;
          values.add(m.get(c * 4 + r));
        }
      }
      double minor = values.get(0) * (values.get(4) * values.get(8) - values.get(5) * values.get(7))
          - values.get(1) * (values.get(3) * values.get(8) - values.get(5) * values.get(6))
          + values.get(2) * (values.get(3) * values.get(7) - values.get(4) * values.get(6));
      det += (col % 2 == 0 ? 1 : -1) * m.get(col * 4) * minor;
    }
    return det;
  }
  public static Matrix4 transpose(Matrix4 matrix) { return matrix.transpose(); }
  public static double determinant(Matrix4 matrix) { return matrix.determinant(); }`
  );
}
