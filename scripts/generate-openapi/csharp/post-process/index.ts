import { existsSync, readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectCSharpTransport } from './accessors';
export { emitCSharpClient } from '../../osb_client';
export { allowNetStandardHttpProperties, extendCSharpErrors } from './errors';

import { specPath } from '../../shared';

function pascal(name: string): string {
  return name.charAt(0).toUpperCase() + name.slice(1);
}

function splitParams(text: string): string[] {
  const parts: string[] = [];
  let depth = 0;
  let start = 0;
  for (let index = 0; index < text.length; index++) {
    const char = text[index];
    if (char === '<' || char === '(' || char === '[') depth++;
    if (char === '>' || char === ')' || char === ']') depth--;
    if (char === ',' && depth === 0) {
      parts.push(text.slice(start, index).trim());
      start = index + 1;
    }
  }
  const tail = text.slice(start).trim();
  if (tail) parts.push(tail);
  return parts;
}

/** Rewrites the generated cubic-bezier constructor to positional `(x1, y1, x2, y2, intensity?)`. */
export function addCubicBezierConstructor(modelDir: string): void {
  const path = join(modelDir, 'CubicBezierEasing.cs');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  text = text.replace(
    '        protected CubicBezierEasing() { }',
    '        public CubicBezierEasing()\n        {\n            this.Intensity = 2D;\n        }'
  );
  const ctor =
    /        public CubicBezierEasing\(double intensity = [\d.]+D, double x1 = default, double x2 = default, double y1 = default, double y2 = default\)\s*\{[\s\S]*?\n        \}/;
  if (ctor.test(text)) {
    text = text.replace(
      ctor,
      `        public CubicBezierEasing(double x1, double y1, double x2, double y2, double intensity = 1D)
        {
            this.X1 = x1;
            this.Y1 = y1;
            this.X2 = x2;
            this.Y2 = y2;
            this.Intensity = intensity;
        }`
    );
  }
  writeFileSync(path, text, 'utf8');
}

/** Makes the generated EasingValue oneOf converter handle string/named easing primitives. */
export function fixEasingValueJson(modelDir: string): void {
  const path = join(modelDir, 'EasingValue.cs');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  const fromJson =
    /        public static EasingValue FromJson\(string jsonString\)\s*\{[\s\S]*?\n        \}\n\n\n        \/\/\/ <summary>\n        \/\/\/ To validate/;
  text = text.replace(
    fromJson,
    `        public static EasingValue FromJson(string jsonString)
        {
            if (string.IsNullOrEmpty(jsonString))
            {
                return null;
            }
            JToken token = JToken.Parse(jsonString);
            if (token.Type == JTokenType.String)
            {
                return new EasingValue(JsonConvert.DeserializeObject<OsbEasing>(jsonString, EasingValue.SerializerSettings));
            }
            if (token.Type == JTokenType.Object)
            {
                JObject obj = (JObject)token;
                if (obj["x1"] == null && (obj["value"] != null || obj["intensity"] != null))
                {
                    return new EasingValue(JsonConvert.DeserializeObject<Easing>(jsonString, EasingValue.SerializerSettings));
                }
                return new EasingValue(JsonConvert.DeserializeObject<CubicBezierEasing>(jsonString, EasingValue.SerializerSettings));
            }
            if (token.Type == JTokenType.Array)
            {
                JArray array = (JArray)token;
                if (array.Count == 4)
                {
                    double[] points = array.ToObject<double[]>();
                    return new EasingValue(new CubicBezierEasing(points[0], points[1], points[2], points[3]));
                }
            }
            throw new InvalidDataException("The JSON string " + jsonString + " cannot be deserialized into any schema defined.");
        }


        /// <summary>
        /// To validate`
  );
  const readJson =
    /        public override object ReadJson\(JsonReader reader, Type objectType, object existingValue, JsonSerializer serializer\)\s*\{[\s\S]*?\n        \}\n\n        \/\/\/ <summary>\n        \/\/\/ Check if the object can be converted/;
  text = text.replace(
    readJson,
    `        public override object ReadJson(JsonReader reader, Type objectType, object existingValue, JsonSerializer serializer)
        {
            if (reader.TokenType == JsonToken.Null)
            {
                return null;
            }
            JToken token = JToken.Load(reader);
            return EasingValue.FromJson(token.ToString(Formatting.None));
        }

        /// <summary>
        /// Check if the object can be converted`
  );
  const writeJson =
    /        public override void WriteJson\(JsonWriter writer, object value, JsonSerializer serializer\)\s*\{[\s\S]*?\n        \}\n\n        \/\/\/ <summary>\n        \/\/\/ To convert a JSON string/;
  text = text.replace(
    writeJson,
    `        public override void WriteJson(JsonWriter writer, object value, JsonSerializer serializer)
        {
            string json = (string)(typeof(EasingValue).GetMethod("ToJson").Invoke(value, null));
            if (string.IsNullOrEmpty(json))
            {
                writer.WriteNull();
                return;
            }
            JToken.Parse(json).WriteTo(writer);
        }

        /// <summary>
        /// To convert a JSON string`
  );
  writeFileSync(path, text, 'utf8');
}

/** Rewrites the generated Easing constructor to positional `(value, intensity?)`. */
export function addEasingConstructor(modelDir: string): void {
  const path = join(modelDir, 'Easing.cs');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  text = text.replace(
    '        protected Easing() { }',
    '        public Easing()\n        {\n            this.Intensity = 1D;\n        }'
  );
  const ctor =
    /        public Easing\(double intensity = 1D, OsbEasing\?? value = default\)\s*\{[\s\S]*?\n        \}/;
  if (ctor.test(text)) {
    text = text.replace(
      ctor,
      `        public Easing(OsbEasing value, double intensity = 1D)
        {
            this.Value = value;
            this.Intensity = intensity;
        }`
    );
  }
  writeFileSync(path, text, 'utf8');
}

/** Rewrites math model constructors to OpenTK-compatible component order. */
export function fixMathConstructors(modelDir: string): void {
  const rewrite = (file: string, ctorPattern: RegExp, replacement: string): void => {
    const path = join(modelDir, file);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      return;
    }
    text = text.replace(ctorPattern, replacement);
    writeFileSync(path, text, 'utf8');
  };
  rewrite(
    'Vector4.cs',
    /        public Vector4\(double w = default, double x = default, double y = default, double z = default\)\s*\{[\s\S]*?\n        \}/,
    `        public Vector4(double x = default, double y = default, double z = default, double w = default)
        {
            this.X = x;
            this.Y = y;
            this.Z = z;
            this.W = w;
        }`
  );
  rewrite(
    'Color4.cs',
    /        public Color4\(double a = default, double b = default, double g = default, double r = default\)\s*\{[\s\S]*?\n        \}/,
    `        public Color4(double r = default, double g = default, double b = default, double a = default)
        {
            this.R = r;
            this.G = g;
            this.B = b;
            this.A = a;
        }`
  );
  rewrite(
    'Quaternion.cs',
    /        public Quaternion\(double w = default, double x = default, double y = default, double z = default\)\s*\{[\s\S]*?\n        \}/,
    `        public Quaternion(double x = default, double y = default, double z = default, double w = default)
        {
            this.X = x;
            this.Y = y;
            this.Z = z;
            this.W = w;
        }`
  );
  rewrite(
    'Box2.cs',
    /        public Box2\(Vector2 max = default, Vector2 min = default\)\s*\{[\s\S]*?\n        \}/,
    `        public Box2(Vector2 min = default, Vector2 max = default)
        {
            this.Min = min;
            this.Max = max;
        }`
  );
}

/** Adds OpenTK.Mathematics-style constructors, static fields, factories and operations. */
export function addMathConvenience(modelDir: string): void {
  const append = (file: string, marker: string, text: string): void => {
    const path = join(modelDir, file);
    let current: string;
    try {
      current = readFileSync(path, 'utf8');
    } catch {
      return;
    }
    if (current.includes(marker)) return;
    writeFileSync(path, `${current}\n${text}\n`, 'utf8');
  };

  const methodDocs: Record<string, string> = {
    Add: 'Adds two values component-wise.',
    Subtract: 'Subtracts one value from another component-wise.',
    Divide: 'Divides a value by a scalar.',
    Dot: 'Computes the dot product.',
    Cross: 'Computes the cross product.',
    Distance: 'Computes the distance between two values.',
    Lerp: 'Interpolates between two values.',
    Clamp: 'Clamps the components to the supplied bounds.',
    Min: 'Returns the component-wise minimum.',
    Max: 'Returns the component-wise maximum.',
    Normalize: 'Normalizes the value in place or returns a normalized copy.',
    Normalized: 'Returns a unit-length copy of this value.',
    Perpendicular: 'Returns a vector perpendicular to this one.',
    FromScalar: 'Creates a value with every component set to the scalar.',
    FromCenterSize: 'Creates a box from its center and size.',
    FromPoints: 'Creates a box enclosing the supplied points.',
    FromRgb: 'Creates a color from red, green and blue components.',
    FromRgba8: 'Creates a color from 8-bit red, green, blue and alpha components.',
    ToRgba8: 'Converts the color to 8-bit red, green, blue and alpha components.',
    FromHsv: 'Creates a color from hue, saturation, value and alpha.',
    FromHsb: 'Creates a color from hue, saturation, brightness and alpha.',
    FromAxisAngle: 'Creates a rotation around an axis by an angle in radians.',
    FromEulerAngles: 'Creates a rotation from Euler angles in radians.',
    FromEuler: 'Creates a rotation from Euler angles in radians.',
    Slerp: 'Spherically interpolates between two rotations.',
    Conjugate: 'Returns the conjugate of this rotation.',
    Inverted: 'Returns the inverse of this rotation.',
    Transform: 'Transforms a vector by this rotation or matrix.',
    TransformPoint: 'Transforms a point by this matrix with perspective divide.',
    ToMatrix: 'Converts this rotation to a 4x4 matrix.',
    Contains: 'Returns whether the box contains the point.',
    Intersects: 'Returns whether the box intersects another box.',
    Inflated: 'Returns a box expanded by the supplied amount.',
    Translated: 'Returns a box translated by the supplied offset.',
    CreateTranslation: 'Creates a translation matrix.',
    Translation: 'Creates a translation matrix.',
    CreateScale: 'Creates a scaling matrix.',
    Scale: 'Creates a scaling matrix.',
    CreateRotationX: 'Creates a rotation matrix around the X axis.',
    RotationX: 'Creates a rotation matrix around the X axis.',
    CreateRotationY: 'Creates a rotation matrix around the Y axis.',
    RotationY: 'Creates a rotation matrix around the Y axis.',
    CreateRotationZ: 'Creates a rotation matrix around the Z axis.',
    RotationZ: 'Creates a rotation matrix around the Z axis.',
    FromEulerXyz: 'Creates a rotation matrix from Euler angles in radians.',
    CreateFromQuaternion: 'Creates a rotation matrix from a quaternion.',
    FromQuaternion: 'Creates a rotation matrix from a quaternion.',
    CreateLookAt: 'Creates a view matrix looking from eye toward target.',
    LookAt: 'Creates a view matrix looking from eye toward target.',
    CreatePerspectiveFieldOfView: 'Creates a perspective projection matrix.',
    Perspective: 'Creates a perspective projection matrix.',
    CreateOrthographic: 'Creates an orthographic projection matrix.',
    Orthographic: 'Creates an orthographic projection matrix.',
    Multiply: 'Multiplies this matrix or value by another.',
    Determinant: 'Computes the determinant of this matrix.',
    Transpose: 'Returns the transpose of this matrix.',
    Equals: 'Returns whether this value equals another object.',
    GetHashCode: 'Returns a hash code for this value.',
  };

  const documentClass = (chunk: string): string => {
    const lines = chunk.split('\n');
    const result: string[] = [];
    let typeName = '';
    for (const line of lines) {
      const classMatch = /^    public partial class (\w+)/.exec(line);
      if (classMatch) {
        typeName = classMatch[1];
        result.push(
          `    /// <summary>Provides OpenTK-style helpers for <c>${typeName}</c>.</summary>`
        );
      }
      const previous = result.length > 0 ? result[result.length - 1].trim() : '';
      if (line.startsWith('        public ') && !previous.startsWith('///')) {
        let doc = 'Provides a value member.';
        const fieldMatch = /^        public static readonly (\w+) (\w+)/.exec(line);
        const ctorMatch = /^        public (\w+)\s*\(/.exec(line);
        const operatorMatch = /^        public static \w+ operator ([^\s(]+)\s*\(/.exec(line);
        const propertyMatch = /^        public (?:static readonly )?[\w<>.]+ (\w+)\s*=>/.exec(line);
        const methodMatch = /^        public (?:static |override )*(?:[\w<>.]+ )+(\w+)\s*\(/.exec(
          line
        );
        if (fieldMatch) doc = `The <c>${fieldMatch[1]}.${fieldMatch[2]}</c> value.`;
        else if (operatorMatch) doc = `Applies the <c>${operatorMatch[1]}</c> operator.`;
        else if (ctorMatch && ctorMatch[1] === typeName)
          doc = `Initializes a new <c>${typeName}</c> instance.`;
        else if (propertyMatch) doc = `Gets the <c>${propertyMatch[1]}</c> value.`;
        else if (methodMatch)
          doc = methodDocs[methodMatch[1]] ?? `Performs the <c>${methodMatch[1]}</c> operation.`;
        result.push(`        /// <summary>${doc}</summary>`);
      }
      result.push(line);
    }
    return result.join('\n');
  };

  const blocks: Array<[string, string, string]> = [
    [
      'Vector2.cs',
      'public static readonly Vector2 Zero',
      `
namespace tochiRes.osbTK.Model
{
    public partial class Vector2
    {
        public static readonly Vector2 Zero = new(0.0, 0.0);
        public static readonly Vector2 One = new(1.0, 1.0);
        public static readonly Vector2 UnitX = new(1.0, 0.0);
        public static readonly Vector2 UnitY = new(0.0, 1.0);

        public Vector2(double value) : this(value, value) { }
        public Vector2(Vector2 other) : this(other.X, other.Y) { }

        public double Length => System.Math.Sqrt(X * X + Y * Y);
        public double LengthSquared => X * X + Y * Y;
        public Vector2 Normalized()
        {
            double length = Length;
            return length == 0.0 ? new Vector2(this) : new Vector2(X / length, Y / length);
        }
        public void Normalize() { var n = Normalized(); X = n.X; Y = n.Y; }
        public Vector2 Perpendicular() => new(-Y, X);
        public double Dot(Vector2 other) => X * other.X + Y * other.Y;
        public double Distance(Vector2 other) => (this - other).Length;
        public Vector2 Lerp(Vector2 other, double amount) =>
            new(X + (other.X - X) * amount, Y + (other.Y - Y) * amount);
        public Vector2 Clamp(Vector2 min, Vector2 max) =>
            new(System.Math.Min(System.Math.Max(X, min.X), max.X), System.Math.Min(System.Math.Max(Y, min.Y), max.Y));

        public static Vector2 FromScalar(double value) => new(value, value);
        public static Vector2 Add(Vector2 a, Vector2 b) => a + b;
        public static Vector2 Subtract(Vector2 a, Vector2 b) => a - b;
        public static Vector2 Multiply(Vector2 a, double factor) => a * factor;
        public static Vector2 Divide(Vector2 a, double factor) => a / factor;
        public static double Dot(Vector2 a, Vector2 b) => a.Dot(b);
        public static double Distance(Vector2 a, Vector2 b) => a.Distance(b);
        public static Vector2 Lerp(Vector2 a, Vector2 b, double amount) => a.Lerp(b, amount);
        public static Vector2 Min(Vector2 a, Vector2 b) => new(System.Math.Min(a.X, b.X), System.Math.Min(a.Y, b.Y));
        public static Vector2 Max(Vector2 a, Vector2 b) => new(System.Math.Max(a.X, b.X), System.Math.Max(a.Y, b.Y));
        public static Vector2 Normalize(Vector2 value) => value.Normalized();

        public static Vector2 operator +(Vector2 a, Vector2 b) => new(a.X + b.X, a.Y + b.Y);
        public static Vector2 operator -(Vector2 a, Vector2 b) => new(a.X - b.X, a.Y - b.Y);
        public static Vector2 operator -(Vector2 value) => new(-value.X, -value.Y);
        public static Vector2 operator *(Vector2 value, double factor) => new(value.X * factor, value.Y * factor);
        public static Vector2 operator *(double factor, Vector2 value) => value * factor;
        public static Vector2 operator /(Vector2 value, double factor) => new(value.X / factor, value.Y / factor);
        public override bool Equals(object obj) => obj is Vector2 other && X.Equals(other.X) && Y.Equals(other.Y);
        public override int GetHashCode() => System.HashCode.Combine(X, Y);
    }
}`,
    ],
    [
      'Vector3.cs',
      'public static readonly Vector3 Zero',
      `
namespace tochiRes.osbTK.Model
{
    public partial class Vector3
    {
        public static readonly Vector3 Zero = new(0.0, 0.0, 0.0);
        public static readonly Vector3 One = new(1.0, 1.0, 1.0);
        public static readonly Vector3 UnitX = new(1.0, 0.0, 0.0);
        public static readonly Vector3 UnitY = new(0.0, 1.0, 0.0);
        public static readonly Vector3 UnitZ = new(0.0, 0.0, 1.0);

        public Vector3(double value) : this(value, value, value) { }
        public Vector3(Vector3 other) : this(other.X, other.Y, other.Z) { }

        public double Length => System.Math.Sqrt(X * X + Y * Y + Z * Z);
        public double LengthSquared => X * X + Y * Y + Z * Z;
        public Vector3 Normalized()
        {
            double length = Length;
            return length == 0.0 ? new Vector3(this) : new Vector3(X / length, Y / length, Z / length);
        }
        public void Normalize() { var n = Normalized(); X = n.X; Y = n.Y; Z = n.Z; }
        public double Dot(Vector3 other) => X * other.X + Y * other.Y + Z * other.Z;
        public Vector3 Cross(Vector3 other) =>
            new(Y * other.Z - Z * other.Y, Z * other.X - X * other.Z, X * other.Y - Y * other.X);
        public double Distance(Vector3 other) => (this - other).Length;
        public Vector3 Lerp(Vector3 other, double amount) =>
            new(X + (other.X - X) * amount, Y + (other.Y - Y) * amount, Z + (other.Z - Z) * amount);
        public Vector3 Clamp(Vector3 min, Vector3 max) =>
            new(System.Math.Min(System.Math.Max(X, min.X), max.X), System.Math.Min(System.Math.Max(Y, min.Y), max.Y), System.Math.Min(System.Math.Max(Z, min.Z), max.Z));

        public static Vector3 FromScalar(double value) => new(value, value, value);
        public static Vector3 Add(Vector3 a, Vector3 b) => a + b;
        public static Vector3 Subtract(Vector3 a, Vector3 b) => a - b;
        public static Vector3 Multiply(Vector3 a, double factor) => a * factor;
        public static Vector3 Divide(Vector3 a, double factor) => a / factor;
        public static double Dot(Vector3 a, Vector3 b) => a.Dot(b);
        public static Vector3 Cross(Vector3 a, Vector3 b) => a.Cross(b);
        public static double Distance(Vector3 a, Vector3 b) => a.Distance(b);
        public static Vector3 Lerp(Vector3 a, Vector3 b, double amount) => a.Lerp(b, amount);
        public static Vector3 Min(Vector3 a, Vector3 b) =>
            new(System.Math.Min(a.X, b.X), System.Math.Min(a.Y, b.Y), System.Math.Min(a.Z, b.Z));
        public static Vector3 Max(Vector3 a, Vector3 b) =>
            new(System.Math.Max(a.X, b.X), System.Math.Max(a.Y, b.Y), System.Math.Max(a.Z, b.Z));
        public static Vector3 Normalize(Vector3 value) => value.Normalized();

        public static Vector3 operator +(Vector3 a, Vector3 b) => new(a.X + b.X, a.Y + b.Y, a.Z + b.Z);
        public static Vector3 operator -(Vector3 a, Vector3 b) => new(a.X - b.X, a.Y - b.Y, a.Z - b.Z);
        public static Vector3 operator -(Vector3 value) => new(-value.X, -value.Y, -value.Z);
        public static Vector3 operator *(Vector3 value, double factor) => new(value.X * factor, value.Y * factor, value.Z * factor);
        public static Vector3 operator *(double factor, Vector3 value) => value * factor;
        public static Vector3 operator /(Vector3 value, double factor) => new(value.X / factor, value.Y / factor, value.Z / factor);
        public override bool Equals(object obj) => obj is Vector3 other && X.Equals(other.X) && Y.Equals(other.Y) && Z.Equals(other.Z);
        public override int GetHashCode() => System.HashCode.Combine(X, Y, Z);
    }
}`,
    ],
    [
      'Vector4.cs',
      'public static readonly Vector4 Zero',
      `
namespace tochiRes.osbTK.Model
{
    public partial class Vector4
    {
        public static readonly Vector4 Zero = new(0.0, 0.0, 0.0, 0.0);
        public static readonly Vector4 One = new(1.0, 1.0, 1.0, 1.0);
        public static readonly Vector4 UnitX = new(1.0, 0.0, 0.0, 0.0);
        public static readonly Vector4 UnitY = new(0.0, 1.0, 0.0, 0.0);
        public static readonly Vector4 UnitZ = new(0.0, 0.0, 1.0, 0.0);
        public static readonly Vector4 UnitW = new(0.0, 0.0, 0.0, 1.0);

        public Vector4(double value) : this(value, value, value, value) { }
        public Vector4(Vector4 other) : this(other.X, other.Y, other.Z, other.W) { }

        public double Length => System.Math.Sqrt(X * X + Y * Y + Z * Z + W * W);
        public double LengthSquared => X * X + Y * Y + Z * Z + W * W;
        public Vector4 Normalized()
        {
            double length = Length;
            return length == 0.0 ? new Vector4(this) : new Vector4(X / length, Y / length, Z / length, W / length);
        }
        public void Normalize() { var n = Normalized(); X = n.X; Y = n.Y; Z = n.Z; W = n.W; }
        public double Dot(Vector4 other) => X * other.X + Y * other.Y + Z * other.Z + W * other.W;
        public double Distance(Vector4 other) => (this - other).Length;
        public Vector4 Lerp(Vector4 other, double amount) =>
            new(X + (other.X - X) * amount, Y + (other.Y - Y) * amount, Z + (other.Z - Z) * amount, W + (other.W - W) * amount);

        public static Vector4 FromScalar(double value) => new(value, value, value, value);
        public static Vector4 Add(Vector4 a, Vector4 b) => a + b;
        public static Vector4 Subtract(Vector4 a, Vector4 b) => a - b;
        public static Vector4 Multiply(Vector4 a, double factor) => a * factor;
        public static Vector4 Divide(Vector4 a, double factor) => a / factor;
        public static double Dot(Vector4 a, Vector4 b) => a.Dot(b);
        public static Vector4 Lerp(Vector4 a, Vector4 b, double amount) => a.Lerp(b, amount);
        public static Vector4 Normalize(Vector4 value) => value.Normalized();

        public static Vector4 operator +(Vector4 a, Vector4 b) => new(a.X + b.X, a.Y + b.Y, a.Z + b.Z, a.W + b.W);
        public static Vector4 operator -(Vector4 a, Vector4 b) => new(a.X - b.X, a.Y - b.Y, a.Z - b.Z, a.W - b.W);
        public static Vector4 operator -(Vector4 value) => new(-value.X, -value.Y, -value.Z, -value.W);
        public static Vector4 operator *(Vector4 value, double factor) => new(value.X * factor, value.Y * factor, value.Z * factor, value.W * factor);
        public static Vector4 operator *(double factor, Vector4 value) => value * factor;
        public static Vector4 operator /(Vector4 value, double factor) => new(value.X / factor, value.Y / factor, value.Z / factor, value.W / factor);
        public override bool Equals(object obj) => obj is Vector4 other && X.Equals(other.X) && Y.Equals(other.Y) && Z.Equals(other.Z) && W.Equals(other.W);
        public override int GetHashCode() => System.HashCode.Combine(X, Y, Z, W);
    }
}`,
    ],
    [
      'Box2.cs',
      'public static readonly Box2 Zero',
      `
namespace tochiRes.osbTK.Model
{
    public partial class Box2
    {
        public static readonly Box2 Zero = new(Vector2.Zero, Vector2.Zero);
        public Box2(Box2 other) : this(new Vector2(other.Min), new Vector2(other.Max)) { }
        public Vector2 Center => (Min + Max) * 0.5;
        public Vector2 Size => Max - Min;
        public Vector2 HalfSize => Size * 0.5;
        public double Width => Max.X - Min.X;
        public double Height => Max.Y - Min.Y;
        public bool Contains(Vector2 point) => point.X >= Min.X && point.X <= Max.X && point.Y >= Min.Y && point.Y <= Max.Y;
        public bool Intersects(Box2 other) =>
            Min.X <= other.Max.X && Max.X >= other.Min.X && Min.Y <= other.Max.Y && Max.Y >= other.Min.Y;
        public Box2 Inflated(Vector2 amount) => new(Min - amount, Max + amount);
        public Box2 Translated(Vector2 offset) => new(Min + offset, Max + offset);

        public static Box2 FromCenterSize(Vector2 center, Vector2 size)
        {
            Vector2 half = size * 0.5;
            return new(center - half, center + half);
        }
        public static Box2 FromPoints(System.Collections.Generic.IEnumerable<Vector2> points)
        {
            using var enumerator = points.GetEnumerator();
            if (!enumerator.MoveNext()) return Zero;
            Vector2 min = enumerator.Current;
            Vector2 max = enumerator.Current;
            while (enumerator.MoveNext())
            {
                min = Vector2.Min(min, enumerator.Current);
                max = Vector2.Max(max, enumerator.Current);
            }
            return new(min, max);
        }
    }
}`,
    ],
    [
      'Quaternion.cs',
      'public static readonly Quaternion Identity',
      `
namespace tochiRes.osbTK.Model
{
    public partial class Quaternion
    {
        public static readonly Quaternion Identity = new(0.0, 0.0, 0.0, 1.0);
        public static readonly Quaternion Zero = new(0.0, 0.0, 0.0, 0.0);
        public Quaternion(Quaternion other) : this(other.X, other.Y, other.Z, other.W) { }

        public double Length => System.Math.Sqrt(X * X + Y * Y + Z * Z + W * W);
        public double LengthSquared => X * X + Y * Y + Z * Z + W * W;
        public Quaternion Normalized()
        {
            double length = Length;
            return length == 0.0 ? new Quaternion(Identity) : new Quaternion(X / length, Y / length, Z / length, W / length);
        }
        public void Normalize() { var n = Normalized(); X = n.X; Y = n.Y; Z = n.Z; W = n.W; }
        public Quaternion Conjugate() => new(-X, -Y, -Z, W);
        public Quaternion Inverted()
        {
            double lengthSquared = LengthSquared;
            if (lengthSquared == 0.0) return new Quaternion(Identity);
            var c = Conjugate();
            return new Quaternion(c.X / lengthSquared, c.Y / lengthSquared, c.Z / lengthSquared, c.W / lengthSquared);
        }
        public Vector3 Transform(Vector3 vector)
        {
            var u = new Vector3(X, Y, Z);
            var t = u.Cross(vector) * 2.0;
            return vector + t * W + u.Cross(t);
        }
        public Matrix4 ToMatrix()
        {
            var q = Normalized();
            double xx = q.X * q.X, yy = q.Y * q.Y, zz = q.Z * q.Z;
            double xy = q.X * q.Y, xz = q.X * q.Z, yz = q.Y * q.Z;
            double wx = q.W * q.X, wy = q.W * q.Y, wz = q.W * q.Z;
            return new Matrix4(new System.Collections.Generic.List<double>
            {
                1.0 - 2.0 * (yy + zz), 2.0 * (xy + wz), 2.0 * (xz - wy), 0.0,
                2.0 * (xy - wz), 1.0 - 2.0 * (xx + zz), 2.0 * (yz + wx), 0.0,
                2.0 * (xz + wy), 2.0 * (yz - wx), 1.0 - 2.0 * (xx + yy), 0.0,
                0.0, 0.0, 0.0, 1.0
            });
        }

        public static Quaternion FromAxisAngle(Vector3 axis, double angle)
        {
            var normalized = axis.Normalized();
            double half = angle * 0.5;
            double sin = System.Math.Sin(half);
            return new Quaternion(normalized.X * sin, normalized.Y * sin, normalized.Z * sin, System.Math.Cos(half));
        }
        public static Quaternion FromEulerAngles(double x, double y, double z)
        {
            double sx = System.Math.Sin(x * 0.5), cx = System.Math.Cos(x * 0.5);
            double sy = System.Math.Sin(y * 0.5), cy = System.Math.Cos(y * 0.5);
            double sz = System.Math.Sin(z * 0.5), cz = System.Math.Cos(z * 0.5);
            return new Quaternion(
                sx * cy * cz - cx * sy * sz,
                cx * sy * cz + sx * cy * sz,
                cx * cy * sz - sx * sy * cz,
                cx * cy * cz + sx * sy * sz);
        }
        public static Quaternion FromEuler(double x, double y, double z) => FromEulerAngles(x, y, z);
        public static Quaternion Slerp(Quaternion a, Quaternion b, double amount)
        {
            a = a.Normalized();
            b = b.Normalized();
            double dot = a.X * b.X + a.Y * b.Y + a.Z * b.Z + a.W * b.W;
            if (dot < 0.0) { b = new Quaternion(-b.X, -b.Y, -b.Z, -b.W); dot = -dot; }
            if (dot > 0.9995)
                return new Quaternion(a.X + (b.X - a.X) * amount, a.Y + (b.Y - a.Y) * amount, a.Z + (b.Z - a.Z) * amount, a.W + (b.W - a.W) * amount).Normalized();
            double theta = System.Math.Acos(System.Math.Min(System.Math.Max(dot, -1.0), 1.0));
            double sinTheta = System.Math.Sin(theta);
            double wa = System.Math.Sin((1.0 - amount) * theta) / sinTheta;
            double wb = System.Math.Sin(amount * theta) / sinTheta;
            return new Quaternion(a.X * wa + b.X * wb, a.Y * wa + b.Y * wb, a.Z * wa + b.Z * wb, a.W * wa + b.W * wb).Normalized();
        }
        public static Quaternion operator *(Quaternion a, Quaternion b) => new(
            a.W * b.X + a.X * b.W + a.Y * b.Z - a.Z * b.Y,
            a.W * b.Y - a.X * b.Z + a.Y * b.W + a.Z * b.X,
            a.W * b.Z + a.X * b.Y - a.Y * b.X + a.Z * b.W,
            a.W * b.W - a.X * b.X - a.Y * b.Y - a.Z * b.Z);
        public static Vector3 operator *(Quaternion q, Vector3 v) => q.Transform(v);
    }
}`,
    ],
    [
      'Color4.cs',
      'public static readonly Color4 White',
      `
namespace tochiRes.osbTK.Model
{
    public partial class Color4
    {
        public static readonly Color4 White = new(1.0, 1.0, 1.0, 1.0);
        public static readonly Color4 Black = new(0.0, 0.0, 0.0, 1.0);
        public static readonly Color4 Transparent = new(1.0, 1.0, 1.0, 0.0);
        public static readonly Color4 Red = new(1.0, 0.0, 0.0, 1.0);
        public static readonly Color4 Green = new(0.0, 1.0, 0.0, 1.0);
        public static readonly Color4 Blue = new(0.0, 0.0, 1.0, 1.0);
        public static readonly Color4 Yellow = new(1.0, 1.0, 0.0, 1.0);
        public static readonly Color4 Cyan = new(0.0, 1.0, 1.0, 1.0);
        public static readonly Color4 Magenta = new(1.0, 0.0, 1.0, 1.0);
        public static readonly Color4 Gray = new(0.5, 0.5, 0.5, 1.0);

        public Color4(double r, double g, double b) : this(r, g, b, 1.0) { }
        public Color4(Color4 other) : this(other.R, other.G, other.B, other.A) { }
        public static Color4 FromRgb(double r, double g, double b) => new(r, g, b, 1.0);
        public static Color4 FromRgba8(int r, int g, int b, int a = 255) =>
            new(r / 255.0, g / 255.0, b / 255.0, a / 255.0);
        public (int R, int G, int B, int A) ToRgba8() => (
            (int)System.Math.Round(System.Math.Min(System.Math.Max(R, 0.0), 1.0) * 255.0),
            (int)System.Math.Round(System.Math.Min(System.Math.Max(G, 0.0), 1.0) * 255.0),
            (int)System.Math.Round(System.Math.Min(System.Math.Max(B, 0.0), 1.0) * 255.0),
            (int)System.Math.Round(System.Math.Min(System.Math.Max(A, 0.0), 1.0) * 255.0));
        public static Color4 FromHsv(double hue, double saturation, double value, double alpha = 1.0)
        {
            if (saturation == 0.0) return new Color4(value, value, value, alpha);
            double h = ((hue % 1.0 + 1.0) % 1.0) * 6.0;
            int i = (int)System.Math.Floor(h);
            double f = h - i, p = value * (1.0 - saturation), q = value * (1.0 - saturation * f), t = value * (1.0 - saturation * (1.0 - f));
            return (i % 6) switch
            {
                0 => new Color4(value, t, p, alpha),
                1 => new Color4(q, value, p, alpha),
                2 => new Color4(p, value, t, alpha),
                3 => new Color4(p, q, value, alpha),
                4 => new Color4(t, p, value, alpha),
                _ => new Color4(value, p, q, alpha),
            };
        }
        public static Color4 FromHsb(double hue, double saturation, double brightness, double alpha = 1.0) => FromHsv(hue, saturation, brightness, alpha);
        public static Color4 Lerp(Color4 a, Color4 b, double amount) => a.Lerp(b, amount);
        public Color4 Lerp(Color4 other, double amount) => new(
            R + (other.R - R) * amount,
            G + (other.G - G) * amount,
            B + (other.B - B) * amount,
            A + (other.A - A) * amount);
        public override bool Equals(object obj) => obj is Color4 other && R.Equals(other.R) && G.Equals(other.G) && B.Equals(other.B) && A.Equals(other.A);
        public override int GetHashCode() => System.HashCode.Combine(R, G, B, A);
    }
}`,
    ],
    [
      'Matrix4.cs',
      'public static readonly Matrix4 Identity',
      `
namespace tochiRes.osbTK.Model
{
    public partial class Matrix4
    {
        public static readonly Matrix4 Identity = new(new System.Collections.Generic.List<double>
        {
            1.0, 0.0, 0.0, 0.0,
            0.0, 1.0, 0.0, 0.0,
            0.0, 0.0, 1.0, 0.0,
            0.0, 0.0, 0.0, 1.0
        });
        public static readonly Matrix4 Zero = new(new System.Collections.Generic.List<double>(new double[16]));
        public Matrix4(params double[] values) : this(new System.Collections.Generic.List<double>(values)) { }

        public static Matrix4 CreateTranslation(Vector3 translation)
        {
            var m = new System.Collections.Generic.List<double>(Identity.M);
            m[12] = translation.X;
            m[13] = translation.Y;
            m[14] = translation.Z;
            return new Matrix4(m);
        }
        public static Matrix4 Translation(Vector3 translation) => CreateTranslation(translation);
        public static Matrix4 CreateScale(Vector3 scale)
        {
            var m = new System.Collections.Generic.List<double>(Identity.M);
            m[0] = scale.X; m[5] = scale.Y; m[10] = scale.Z;
            return new Matrix4(m);
        }
        public static Matrix4 Scale(Vector3 scale) => CreateScale(scale);
        public static Matrix4 CreateRotationX(double angle)
        {
            double s = System.Math.Sin(angle), c = System.Math.Cos(angle);
            var m = new System.Collections.Generic.List<double>(Identity.M);
            m[5] = c; m[6] = s; m[9] = -s; m[10] = c;
            return new Matrix4(m);
        }
        public static Matrix4 RotationX(double angle) => CreateRotationX(angle);
        public static Matrix4 CreateRotationY(double angle)
        {
            double s = System.Math.Sin(angle), c = System.Math.Cos(angle);
            var m = new System.Collections.Generic.List<double>(Identity.M);
            m[0] = c; m[2] = -s; m[8] = s; m[10] = c;
            return new Matrix4(m);
        }
        public static Matrix4 RotationY(double angle) => CreateRotationY(angle);
        public static Matrix4 CreateRotationZ(double angle)
        {
            double s = System.Math.Sin(angle), c = System.Math.Cos(angle);
            var m = new System.Collections.Generic.List<double>(Identity.M);
            m[0] = c; m[1] = s; m[4] = -s; m[5] = c;
            return new Matrix4(m);
        }
        public static Matrix4 RotationZ(double angle) => CreateRotationZ(angle);
        public static Matrix4 FromEulerXyz(double x, double y, double z) => CreateRotationZ(z).Multiply(CreateRotationY(y)).Multiply(CreateRotationX(x));
        public static Matrix4 CreateFromQuaternion(Quaternion q)
        {
            q = q.Normalized();
            double xx = q.X * q.X, yy = q.Y * q.Y, zz = q.Z * q.Z;
            double xy = q.X * q.Y, xz = q.X * q.Z, yz = q.Y * q.Z;
            double wx = q.W * q.X, wy = q.W * q.Y, wz = q.W * q.Z;
            return new Matrix4(new System.Collections.Generic.List<double>
            {
                1.0 - 2.0 * (yy + zz), 2.0 * (xy + wz), 2.0 * (xz - wy), 0.0,
                2.0 * (xy - wz), 1.0 - 2.0 * (xx + zz), 2.0 * (yz + wx), 0.0,
                2.0 * (xz + wy), 2.0 * (yz - wx), 1.0 - 2.0 * (xx + yy), 0.0,
                0.0, 0.0, 0.0, 1.0
            });
        }
        public static Matrix4 FromQuaternion(Quaternion q) => CreateFromQuaternion(q);
        public static Matrix4 CreateLookAt(Vector3 eye, Vector3 target, Vector3 up)
        {
            Vector3 forward = (target - eye).Normalized();
            Vector3 side = forward.Cross(up).Normalized();
            Vector3 up2 = side.Cross(forward);
            var m = new double[16];
            m[0] = side.X; m[4] = side.Y; m[8] = side.Z;
            m[1] = up2.X; m[5] = up2.Y; m[9] = up2.Z;
            m[2] = -forward.X; m[6] = -forward.Y; m[10] = -forward.Z;
            m[12] = -side.Dot(eye); m[13] = -up2.Dot(eye); m[14] = forward.Dot(eye); m[15] = 1.0;
            return new Matrix4(new System.Collections.Generic.List<double>(m));
        }
        public static Matrix4 LookAt(Vector3 eye, Vector3 target, Vector3 up) => CreateLookAt(eye, target, up);
        public static Matrix4 CreatePerspectiveFieldOfView(double fovY, double aspect, double near, double far)
        {
            double f = 1.0 / System.Math.Tan(fovY * 0.5), range = 1.0 / (near - far);
            var m = new double[16];
            m[0] = f / aspect; m[5] = f; m[10] = (near + far) * range; m[11] = -1.0; m[14] = 2.0 * near * far * range;
            return new Matrix4(new System.Collections.Generic.List<double>(m));
        }
        public static Matrix4 Perspective(double fovY, double aspect, double near, double far) => CreatePerspectiveFieldOfView(fovY, aspect, near, far);
        public static Matrix4 CreateOrthographic(double left, double right, double bottom, double top, double near, double far)
        {
            var m = new double[16];
            m[0] = 2.0 / (right - left); m[5] = 2.0 / (top - bottom); m[10] = -2.0 / (far - near);
            m[12] = -(right + left) / (right - left); m[13] = -(top + bottom) / (top - bottom); m[14] = -(far + near) / (far - near); m[15] = 1.0;
            return new Matrix4(new System.Collections.Generic.List<double>(m));
        }
        public static Matrix4 Orthographic(double left, double right, double bottom, double top, double near, double far) => CreateOrthographic(left, right, bottom, top, near, far);
        public Matrix4 Multiply(Matrix4 other)
        {
            var o = new double[16];
            for (int col = 0; col < 4; col++)
                for (int row = 0; row < 4; row++)
                    for (int k = 0; k < 4; k++)
                        o[col * 4 + row] += M[k * 4 + row] * other.M[col * 4 + k];
            return new Matrix4(new System.Collections.Generic.List<double>(o));
        }
        public Vector4 Transform(Vector4 value) => new(
            M[0] * value.X + M[4] * value.Y + M[8] * value.Z + M[12] * value.W,
            M[1] * value.X + M[5] * value.Y + M[9] * value.Z + M[13] * value.W,
            M[2] * value.X + M[6] * value.Y + M[10] * value.Z + M[14] * value.W,
            M[3] * value.X + M[7] * value.Y + M[11] * value.Z + M[15] * value.W);
        public Vector3 TransformPoint(Vector3 point)
        {
            Vector4 clip = Transform(new Vector4(point.X, point.Y, point.Z, 1.0));
            if (System.Math.Abs(clip.W) < 1e-12) return new Vector3(clip.X, clip.Y, clip.Z);
            return new Vector3(clip.X / clip.W, clip.Y / clip.W, clip.Z / clip.W);
        }
        public double Determinant()
        {
            double Minor(int row, int col)
            {
                var values = new double[9];
                int index = 0;
                for (int r = 0; r < 4; r++)
                {
                    if (r == row) continue;
                    for (int c = 0; c < 4; c++)
                    {
                        if (c == col) continue;
                        if (index < 9) values[index] = M[c * 4 + r];
                        index++;
                    }
                }
                return values[0] * (values[4] * values[8] - values[5] * values[7])
                    - values[1] * (values[3] * values[8] - values[5] * values[6])
                    + values[2] * (values[3] * values[7] - values[4] * values[6]);
            }
            double det = 0.0;
            for (int col = 0; col < 4; col++) det += (col % 2 == 0 ? 1.0 : -1.0) * M[col * 4] * Minor(0, col);
            return det;
        }
        public Matrix4 Transpose()
        {
            var o = new double[16];
            for (int col = 0; col < 4; col++)
                for (int row = 0; row < 4; row++)
                    o[col * 4 + row] = M[row * 4 + col];
            return new Matrix4(new System.Collections.Generic.List<double>(o));
        }
        public static Matrix4 Transpose(Matrix4 value) => value.Transpose();
        public static double Determinant(Matrix4 value) => value.Determinant();
        public static Vector3 TransformPoint(Matrix4 matrix, Vector3 point) => matrix.TransformPoint(point);
        public static Matrix4 operator *(Matrix4 a, Matrix4 b) => a.Multiply(b);
        public static Vector4 operator *(Matrix4 a, Vector4 v) => a.Transform(v);
    }
}`,
    ],
  ];
  for (const [file, marker, chunk] of blocks) {
    append(file, marker, documentClass(chunk));
  }
}

/** Relaxes read-only required fields so responses without them use their default. */
export function relaxCSharpReadOnlyFields(modelDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        {
          properties?: Record<string, { readOnly?: boolean }>;
          allOf?: Array<{ $ref?: string; properties?: Record<string, { readOnly?: boolean }> }>;
        }
      >;
    };
  };
  const collectReadOnly = (schemaName: string, seen = new Set<string>()): string[] => {
    if (seen.has(schemaName)) return [];
    seen.add(schemaName);
    const schema = spec.components.schemas[schemaName];
    if (!schema) return [];
    const direct = Object.entries(schema.properties ?? {})
      .filter(([, property]) => property.readOnly)
      .map(([name]) => name);
    const inherited = (schema.allOf ?? []).flatMap(part => {
      if (part.properties) {
        return Object.entries(part.properties)
          .filter(([, property]) => property.readOnly)
          .map(([name]) => name);
      }
      const ref = part.$ref?.split('/').pop();
      return ref ? collectReadOnly(ref, seen) : [];
    });
    return [...new Set([...direct, ...inherited])];
  };
  for (const schemaName of Object.keys(spec.components.schemas)) {
    const readOnly = collectReadOnly(schemaName);
    if (readOnly.length === 0) continue;
    const path = join(modelDir, `${schemaName}.cs`);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    for (const property of readOnly) {
      text = text.replace(
        new RegExp(
          `\\[DataMember\\(Name = "${property}", IsRequired = true, EmitDefaultValue = true\\)\\]`
        ),
        `[DataMember(Name = "${property}", EmitDefaultValue = true)]`
      );
    }
    writeFileSync(path, text, 'utf8');
  }
}

/** Adds base classes for allOf Info/State models and removes duplicated inherited members. */
export function addAllOfModelInheritance(modelDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        {
          allOf?: Array<{ $ref?: string; properties?: Record<string, unknown> }>;
          properties?: Record<string, unknown>;
        }
      >;
    };
  };
  const schemas = spec.components.schemas;
  const collect = (name: string, seen = new Set<string>()): string[] => {
    if (seen.has(name)) return [];
    seen.add(name);
    const schema = schemas[name];
    if (!schema) return [];
    const properties = new Set(Object.keys(schema.properties ?? {}).map(pascal));
    for (const part of schema.allOf ?? []) {
      for (const property of Object.keys(part.properties ?? {}).map(pascal))
        properties.add(property);
      const ref = part.$ref?.split('/').pop();
      if (!ref) continue;
      for (const property of collect(ref, seen)) properties.add(property);
    }
    return [...properties];
  };
  for (const [name, schema] of Object.entries(schemas)) {
    if (!/(?:Info|State)$/.test(name) || !schema.allOf) continue;
    const ref = schema.allOf.find(part => part.$ref)?.$ref;
    if (!ref) continue;
    const parent = ref.split('/').pop()!;
    const path = join(modelDir, `${name}.cs`);
    if (!existsSync(path)) continue;
    const inherited = new Set(collect(parent));
    const original = readFileSync(path, 'utf8');
    const lines = original.split(/\r?\n/);
    const out: string[] = [];
    let changed = false;
    let constructorSeen = false;
    for (let index = 0; index < lines.length; index++) {
      const line = lines[index]!;
      if (line === `    public partial class ${name} : IValidatableObject`) {
        out.push(`    public partial class ${name} : ${parent}, IValidatableObject`);
        changed = true;
        continue;
      }
      if (line === '        public virtual string ToJson()') {
        out.push('        public override string ToJson()');
        changed = true;
        continue;
      }
      const inheritedParamDoc = /^        \/\/\/ <param name="(\w+)">/.exec(line);
      if (inheritedParamDoc && inherited.has(pascal(inheritedParamDoc[1]!))) {
        changed = true;
        continue;
      }
      const ctor = line.match(new RegExp('^        public ' + name + '\\((.*)\\)$'));
      if (ctor && !constructorSeen && line.includes('= default')) {
        constructorSeen = true;
        const params = splitParams(ctor[1]!).filter(param => {
          const paramName = param.split('=')[0]!.trim().split(/\s+/).pop() ?? '';
          return !inherited.has(pascal(paramName));
        });
        if (params.length === 0) {
          // Drop a parameterless public constructor; the protected JsonConstructor remains.
          while (out.length > 0 && out[out.length - 1]!.startsWith('        ///')) out.pop();
          let cursor = index + 1;
          let depth = 0;
          let started = false;
          for (; cursor < lines.length; cursor++) {
            for (const ch of lines[cursor]!) {
              if (ch === '{') {
                depth++;
                started = true;
              } else if (ch === '}') depth--;
            }
            if (started && depth === 0) break;
          }
          index = cursor;
          changed = true;
          continue;
        }
        out.push('        public ' + name + '(' + params.join(', ') + ')');
        changed = true;
        continue;
      }
      if (
        constructorSeen &&
        /^            \/\/ to ensure "\w+" is required \(not null\)$/.test(line)
      ) {
        const requiredProperty = /^            \/\/ to ensure "(\w+)" is required/.exec(line)?.[1];
        if (requiredProperty && inherited.has(pascal(requiredProperty))) {
          let cursor = index + 1;
          let depth = 0;
          let started = false;
          for (; cursor < lines.length; cursor++) {
            for (const ch of lines[cursor]!) {
              if (ch === '{') {
                depth++;
                started = true;
              } else if (ch === '}') depth--;
            }
            if (started && depth === 0) break;
          }
          index = cursor;
          changed = true;
          continue;
        }
      }
      if (constructorSeen && /^            this\.(\w+) = \w+;$/.test(line)) {
        const property = /^            this\.(\w+) = \w+;$/.exec(line)![1]!;
        if (inherited.has(property)) {
          changed = true;
          continue;
        }
      }
      const dataMember = /^        \[DataMember\(Name = "([^"]+)"/.exec(line);
      if (dataMember) {
        const property = pascal(dataMember[1]!);
        if (inherited.has(property)) {
          // Remove the property's doc comment from the output.
          while (out.length > 0 && out[out.length - 1]!.startsWith('        ///')) {
            out.pop();
          }
          // Skip the attribute, property declaration, and attached ShouldSerialize method.
          let cursor = index + 1;
          while (cursor < lines.length && !/^        public\s/.test(lines[cursor]!)) cursor++;
          cursor++;
          if (
            cursor < lines.length &&
            lines[cursor]!.trim() === '' &&
            cursor + 1 < lines.length &&
            lines[cursor + 1]!.startsWith('        /// <summary>')
          ) {
            cursor++;
          }
          // skip a ShouldSerialize<Prop>() method if it follows
          let lookahead = cursor;
          while (
            lookahead < lines.length &&
            (lines[lookahead]!.startsWith('        ///') ||
              lines[lookahead]!.startsWith('        //'))
          )
            lookahead++;
          if (
            lookahead < lines.length &&
            lines[lookahead]!.includes(`ShouldSerialize${property}()`)
          ) {
            let braceCandidate = lookahead;
            while (braceCandidate < lines.length && !lines[braceCandidate]!.includes('{'))
              braceCandidate++;
            let depth = 0;
            for (let end = braceCandidate; end < lines.length; end++) {
              for (const ch of lines[end]!) {
                if (ch === '{') depth++;
                else if (ch === '}') depth--;
              }
              if (depth === 0 && end >= braceCandidate) {
                cursor = end + 1;
                break;
              }
            }
          }
          index = cursor - 1;
          changed = true;
          continue;
        }
      }
      out.push(line);
    }
    if (changed) writeFileSync(path, out.join('\n'), 'utf8');
  }
}

/** Adds implicit conversions so the oneOf child wrappers accept their branch models directly. */
export function addChildUnionImplicitConversions(modelDir: string): void {
  const unions: Record<string, string[]> = {
    Node2dChild: ['StoryboardSprite', 'StoryboardLayer', 'Node2d'],
    Node3dChild: ['StoryboardSprite', 'StoryboardLayer', 'Node3d'],
    EasingValue: ['OsbEasing', 'Easing', 'CubicBezierEasing'],
  };
  for (const [union, branches] of Object.entries(unions)) {
    const path = join(modelDir, `${union}.cs`);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    if (text.includes(`implicit operator ${union}(`)) continue;
    const marker =
      '        /// <summary>\n        /// Returns the string presentation of the object';
    if (!text.includes(marker)) continue;
    const operators = branches
      .map(
        branch =>
          `        /// <summary>\n        /// Converts a <see cref="${branch}" /> to a <see cref="${union}" />.\n        /// </summary>\n` +
          `        public static implicit operator ${union}(${branch} value) => new ${union}(value);\n`
      )
      .join('\n');
    text = text.replace(marker, `${operators}\n${marker}`);
    writeFileSync(path, text, 'utf8');
  }
}

/** Adds required-field positional constructor overloads to generated C# model classes. */
export function addRequiredModelConstructors(modelDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        { required?: string[]; properties?: Record<string, { readOnly?: boolean }> }
      >;
    };
  };
  for (const file of readdirSync(modelDir).filter(file => file.endsWith('.cs'))) {
    const name = file.slice(0, -3);
    const schema = spec.components.schemas[name];
    const required = [...(schema?.required ?? [])]
      .filter(property => !schema?.properties?.[property]?.readOnly)
      .sort();
    if (required.length === 0) continue;
    const path = join(modelDir, file);
    const lines = readFileSync(path, 'utf8').split('\n');
    const types = new Map<string, string>();
    for (const line of lines) {
      const match = /^\s*public\s+(.+?)\s+([A-Z]\w*)\s*\{\s*get;\s*set;\s*\}\s*$/.exec(line);
      if (match) types.set(match[2]!, match[1]!.trim());
    }
    const properties = required.map(pascal);
    if (properties.some(property => !types.has(property))) continue;
    const signatureIndex = lines.findIndex(
      line => line.startsWith(`        public ${name}(`) && line.includes('= default')
    );
    if (signatureIndex < 0) continue;
    const signature = lines[signatureIndex]!;
    const open = signature.indexOf('(');
    const close = signature.lastIndexOf(')');
    const params = splitParams(signature.slice(open + 1, close));
    // Keep constructors that already expose positional required parameters.
    if (params.some(param => !param.includes('= default'))) continue;
    const existingTypes = params.map(param =>
      param
        .split('=')[0]!
        .trim()
        .replace(/\s+\w+$/, '')
    );
    const requiredTypes = properties.map(property => types.get(property)!);
    if (
      existingTypes.length === requiredTypes.length &&
      existingTypes.every((type, index) => type === requiredTypes[index])
    ) {
      continue;
    }
    let endIndex = signatureIndex;
    for (let index = signatureIndex; index < lines.length; index++) {
      if (lines[index] === '        }') {
        endIndex = index;
        break;
      }
    }
    const parameters = properties.map(property => `${types.get(property)!} ${property}`).join(', ');
    const assignments = properties.map(property => `            this.${property} = ${property};`);
    const block = [
      '',
      '        /// <summary>',
      `        /// Initializes a new instance of ${name} with its required fields.`,
      '        /// </summary>',
      ...properties.map(
        property => `        /// <param name="${property}">The ${property} value.</param>`
      ),
      `        public ${name}(${parameters})`,
      '        {',
      ...assignments,
      '        }',
    ];
    lines.splice(endIndex + 1, 0, ...block);
    writeFileSync(path, lines.join('\n'), 'utf8');
  }
}
