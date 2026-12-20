import { existsSync, readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectPythonTransport } from './accessors';
export { emitPythonClient } from '../../osb_client';

import { specPath } from '../../shared';

/** The command endpoint is a scalar, vector or color; pydantic must accept any. */
export function relaxCommandValues(modelsDir: string): void {
  for (const file of ['command_request.py', 'group_command_request.py']) {
    const path = join(modelsDir, file);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    text = text
      .replace('end: Optional[Dict[str, Any]]', 'end: Optional[Any]')
      .replace('start: Optional[Dict[str, Any]]', 'start: Optional[Any]');
    writeFileSync(path, text, 'utf8');
  }
}

/** Allows request models to accept raw branch models for oneOf child fields. */
export function coerceChildUnionFields(modelsDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        {
          required?: string[];
          properties?: Record<string, any>;
          oneOf?: any[];
        }
      >;
    };
  };
  const snake = (name: string) =>
    name
      .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
      .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
      .toLowerCase();
  const refName = (schema: any): string | undefined => schema?.$ref?.split('/').pop();
  const unionBranches = (ref: string): string[] =>
    (spec.components.schemas[ref]?.oneOf ?? [])
      .map((part: any) => refName(part))
      .filter((name: string | undefined): name is string => Boolean(name));
  for (const [schemaName, schema] of Object.entries(spec.components.schemas)) {
    if (!schemaName.endsWith('Request')) continue;
    const unions: { field: string; union: string; branches: string[]; list: boolean }[] = [];
    for (const [property, definition] of Object.entries(schema.properties ?? {})) {
      const inner = definition?.oneOf?.find((part: any) => part.type !== 'null') ?? definition;
      let ref = refName(inner);
      let list = false;
      if (
        !ref &&
        (Array.isArray(inner?.type) ? inner.type.includes('array') : inner?.type === 'array')
      ) {
        ref = refName(inner.items);
        list = true;
      }
      if (!ref) continue;
      const branches = unionBranches(ref);
      if (branches.length === 0) continue;
      unions.push({ field: snake(property), union: ref, branches, list });
    }
    if (unions.length === 0) continue;
    const path = join(modelsDir, `${snake(schemaName)}.py`);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    if (text.includes('coerce_child_union')) continue;
    for (const union of unions) {
      const needed = [union.union, ...union.branches];
      for (const type of needed) {
        const importLine = `from osbtk.models.${snake(type)} import ${type}`;
        if (!text.includes(importLine)) {
          text = `${text.replace(/\nclass /, `\n${importLine}\nclass `)}`;
        }
      }
    }
    if (/from pydantic import ([^\n]+)/.test(text)) {
      text = text.replace(/from pydantic import ([^\n]+)/, (match, imports) =>
        /\bfield_validator\b/.test(imports)
          ? match
          : `from pydantic import ${imports}, field_validator`
      );
    }
    const validators = unions
      .map(union => {
        if (union.list) {
          return `    @field_validator(${JSON.stringify(union.field)}, mode='before')
    @classmethod
    def _coerce_child_union_${union.field}(cls, value):
        if value is None:
            return value
        return [
            item
            if isinstance(item, ${union.union}) or not isinstance(item, (${union.branches.join(', ')}))
            else ${union.union}(item)
            for item in value
        ]
`;
        }
        return `    @field_validator(${JSON.stringify(union.field)}, mode='before')
    @classmethod
    def _coerce_child_union_${union.field}(cls, value):
        if value is None or isinstance(value, ${union.union}):
            return value
        if isinstance(value, (${union.branches.join(', ')})):
            return ${union.union}(value)
        return value
`;
      })
      .join('\n');
    const marker = /^    def (?:__init__|to_str)\(/m;
    if (!marker.test(text)) continue;
    text = text.replace(marker, `${validators}\n$&`);
    writeFileSync(path, text, 'utf8');
  }
}

/** Adds a positional `CubicBezierEasing(x1, y1, x2, y2, intensity?)` constructor. */
export function addCubicBezierConstructor(modelsDir: string): void {
  const path = join(modelsDir, 'cubic_bezier_easing.py');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  if (text.includes('def __init__(self, x1:')) return;
  const marker = '    def to_str(self) -> str:';
  if (!text.includes(marker)) return;
  const constructor = `    def __init__(
        self,
        x1: Optional[float] = None,
        y1: Optional[float] = None,
        x2: Optional[float] = None,
        y2: Optional[float] = None,
        intensity: Optional[float] = None,
        **data: Any,
    ) -> None:
        if x1 is not None:
            data.update({"x1": x1, "y1": y1, "x2": x2, "y2": y2, "intensity": 1.0 if intensity is None else intensity})
        super().__init__(**data)

`;
  text = text.replace(marker, constructor + marker, 1);
  writeFileSync(path, text, 'utf8');
}

function snake(name: string): string {
  return name
    .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
    .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
    .toLowerCase();
}

/** Adds OpenTK.Mathematics-style constructors, static fields, factories and operations. */
export function addPythonMathConvenience(modelsDir: string): void {
  const inject = (file: string, marker: string, methods: string, afterClass = ''): void => {
    const path = join(modelsDir, file);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      return;
    }
    if (text.includes(marker)) return;
    text = text.replace(/^import json$/m, 'import json\nimport math');
    const target = '    def to_str(self) -> str:';
    if (!text.includes(target)) return;
    text = text.replace(target, `${methods}\n\n${target}`);
    if (afterClass) text = `${text.trimEnd()}\n\n${afterClass}\n`;
    writeFileSync(path, text, 'utf8');
  };

  inject(
    'vector2.py',
    'def __math_ops__',
    `    def __math_ops__(self) -> None:
        """Marker for injected math operations."""
        pass

    def __init__(
        self,
        x: Union[StrictFloat, StrictInt] = 0.0,
        y: Optional[Union[StrictFloat, StrictInt]] = None,
        **data: Any,
    ) -> None:
        if y is None:
            y = x
        data["x"] = x
        data["y"] = y
        super().__init__(**data)

    @property
    def length(self) -> float:
        return math.sqrt(self.x * self.x + self.y * self.y)

    @property
    def length_squared(self) -> float:
        return self.x * self.x + self.y * self.y

    def add(self, other: "Vector2") -> "Vector2":
        return Vector2(self.x + other.x, self.y + other.y)

    def subtract(self, other: "Vector2") -> "Vector2":
        return Vector2(self.x - other.x, self.y - other.y)

    def multiply(self, factor: float) -> "Vector2":
        return Vector2(self.x * factor, self.y * factor)

    def divide(self, factor: float) -> "Vector2":
        return Vector2(self.x / factor, self.y / factor)

    def dot(self, other: "Vector2") -> float:
        return self.x * other.x + self.y * other.y

    def distance(self, other: "Vector2") -> float:
        return (self - other).length

    def lerp(self, other: "Vector2", amount: float) -> "Vector2":
        return Vector2(self.x + (other.x - self.x) * amount, self.y + (other.y - self.y) * amount)

    def normalized(self) -> "Vector2":
        length = self.length
        return Vector2(self.x, self.y) if length == 0 else self.divide(length)

    def normalize(self) -> None:
        normalized = self.normalized()
        self.x, self.y = normalized.x, normalized.y

    def perpendicular(self) -> "Vector2":
        return Vector2(-self.y, self.x)

    def clamp(self, minimum: "Vector2", maximum: "Vector2") -> "Vector2":
        return Vector2(
            min(max(self.x, minimum.x), maximum.x),
            min(max(self.y, minimum.y), maximum.y),
        )

    def min(self, other: "Vector2") -> "Vector2":
        return Vector2(min(self.x, other.x), min(self.y, other.y))

    def max(self, other: "Vector2") -> "Vector2":
        return Vector2(max(self.x, other.x), max(self.y, other.y))

    @classmethod
    def from_scalar(cls, value: float) -> "Vector2":
        return cls(value, value)

    def __add__(self, other: "Vector2") -> "Vector2":
        return self.add(other)

    def __sub__(self, other: "Vector2") -> "Vector2":
        return self.subtract(other)

    def __mul__(self, factor: float) -> "Vector2":
        return self.multiply(factor)

    def __rmul__(self, factor: float) -> "Vector2":
        return self.multiply(factor)

    def __truediv__(self, factor: float) -> "Vector2":
        return self.divide(factor)

    def __neg__(self) -> "Vector2":
        return Vector2(-self.x, -self.y)`,
    `Vector2.Zero = Vector2(0.0, 0.0)
Vector2.One = Vector2(1.0, 1.0)
Vector2.UnitX = Vector2(1.0, 0.0)
Vector2.UnitY = Vector2(0.0, 1.0)
Vector2.ZERO = Vector2.Zero
Vector2.ONE = Vector2.One
Vector2.UNIT_X = Vector2.UnitX
Vector2.UNIT_Y = Vector2.UnitY`
  );

  inject(
    'vector3.py',
    'def __math_ops__',
    `    def __math_ops__(self) -> None:
        """Marker for injected math operations."""
        pass

    def __init__(
        self,
        x: Union[StrictFloat, StrictInt] = 0.0,
        y: Optional[Union[StrictFloat, StrictInt]] = None,
        z: Optional[Union[StrictFloat, StrictInt]] = None,
        **data: Any,
    ) -> None:
        if y is None:
            y = x
        if z is None:
            z = x
        data["x"] = x
        data["y"] = y
        data["z"] = z
        super().__init__(**data)

    @property
    def length(self) -> float:
        return math.sqrt(self.x * self.x + self.y * self.y + self.z * self.z)

    @property
    def length_squared(self) -> float:
        return self.x * self.x + self.y * self.y + self.z * self.z

    def add(self, other: "Vector3") -> "Vector3":
        return Vector3(self.x + other.x, self.y + other.y, self.z + other.z)

    def subtract(self, other: "Vector3") -> "Vector3":
        return Vector3(self.x - other.x, self.y - other.y, self.z - other.z)

    def multiply(self, factor: float) -> "Vector3":
        return Vector3(self.x * factor, self.y * factor, self.z * factor)

    def divide(self, factor: float) -> "Vector3":
        return Vector3(self.x / factor, self.y / factor, self.z / factor)

    def dot(self, other: "Vector3") -> float:
        return self.x * other.x + self.y * other.y + self.z * other.z

    def cross(self, other: "Vector3") -> "Vector3":
        return Vector3(
            self.y * other.z - self.z * other.y,
            self.z * other.x - self.x * other.z,
            self.x * other.y - self.y * other.x,
        )

    def distance(self, other: "Vector3") -> float:
        return (self - other).length

    def lerp(self, other: "Vector3", amount: float) -> "Vector3":
        return Vector3(
            self.x + (other.x - self.x) * amount,
            self.y + (other.y - self.y) * amount,
            self.z + (other.z - self.z) * amount,
        )

    def normalized(self) -> "Vector3":
        length = self.length
        return Vector3(self.x, self.y, self.z) if length == 0 else self.divide(length)

    def normalize(self) -> None:
        normalized = self.normalized()
        self.x, self.y, self.z = normalized.x, normalized.y, normalized.z

    def xy(self) -> Any:
        from osbtk.models.vector2 import Vector2
        return Vector2(self.x, self.y)

    @classmethod
    def from_scalar(cls, value: float) -> "Vector3":
        return cls(value, value, value)

    def __add__(self, other: "Vector3") -> "Vector3":
        return self.add(other)

    def __sub__(self, other: "Vector3") -> "Vector3":
        return self.subtract(other)

    def __mul__(self, factor: float) -> "Vector3":
        return self.multiply(factor)

    def __rmul__(self, factor: float) -> "Vector3":
        return self.multiply(factor)

    def __truediv__(self, factor: float) -> "Vector3":
        return self.divide(factor)

    def __neg__(self) -> "Vector3":
        return Vector3(-self.x, -self.y, -self.z)`,
    `Vector3.Zero = Vector3(0.0, 0.0, 0.0)
Vector3.One = Vector3(1.0, 1.0, 1.0)
Vector3.UnitX = Vector3(1.0, 0.0, 0.0)
Vector3.UnitY = Vector3(0.0, 1.0, 0.0)
Vector3.UnitZ = Vector3(0.0, 0.0, 1.0)
Vector3.ZERO = Vector3.Zero
Vector3.ONE = Vector3.One
Vector3.UNIT_X = Vector3.UnitX
Vector3.UNIT_Y = Vector3.UnitY
Vector3.UNIT_Z = Vector3.UnitZ`
  );

  inject(
    'vector4.py',
    'def __math_ops__',
    `    def __math_ops__(self) -> None:
        """Marker for injected math operations."""
        pass

    def __init__(
        self,
        x: Union[StrictFloat, StrictInt] = 0.0,
        y: Optional[Union[StrictFloat, StrictInt]] = None,
        z: Optional[Union[StrictFloat, StrictInt]] = None,
        w: Optional[Union[StrictFloat, StrictInt]] = None,
        **data: Any,
    ) -> None:
        if y is None:
            y = x
        if z is None:
            z = x
        if w is None:
            w = x
        data.update({"x": x, "y": y, "z": z, "w": w})
        super().__init__(**data)

    @property
    def length(self) -> float:
        return math.sqrt(self.x * self.x + self.y * self.y + self.z * self.z + self.w * self.w)

    @property
    def length_squared(self) -> float:
        return self.x * self.x + self.y * self.y + self.z * self.z + self.w * self.w

    def add(self, other: "Vector4") -> "Vector4":
        return Vector4(self.x + other.x, self.y + other.y, self.z + other.z, self.w + other.w)

    def subtract(self, other: "Vector4") -> "Vector4":
        return Vector4(self.x - other.x, self.y - other.y, self.z - other.z, self.w - other.w)

    def multiply(self, factor: float) -> "Vector4":
        return Vector4(self.x * factor, self.y * factor, self.z * factor, self.w * factor)

    def divide(self, factor: float) -> "Vector4":
        return Vector4(self.x / factor, self.y / factor, self.z / factor, self.w / factor)

    def dot(self, other: "Vector4") -> float:
        return self.x * other.x + self.y * other.y + self.z * other.z + self.w * other.w

    def distance(self, other: "Vector4") -> float:
        return (self - other).length

    def lerp(self, other: "Vector4", amount: float) -> "Vector4":
        return Vector4(
            self.x + (other.x - self.x) * amount,
            self.y + (other.y - self.y) * amount,
            self.z + (other.z - self.z) * amount,
            self.w + (other.w - self.w) * amount,
        )

    def normalized(self) -> "Vector4":
        length = self.length
        return Vector4(self.x, self.y, self.z, self.w) if length == 0 else self.divide(length)

    def normalize(self) -> None:
        normalized = self.normalized()
        self.x, self.y, self.z, self.w = normalized.x, normalized.y, normalized.z, normalized.w

    def xyz(self) -> Any:
        from osbtk.models.vector3 import Vector3
        return Vector3(self.x, self.y, self.z)

    @classmethod
    def from_scalar(cls, value: float) -> "Vector4":
        return cls(value, value, value, value)

    def __add__(self, other: "Vector4") -> "Vector4":
        return self.add(other)

    def __sub__(self, other: "Vector4") -> "Vector4":
        return self.subtract(other)

    def __mul__(self, factor: float) -> "Vector4":
        return self.multiply(factor)

    def __rmul__(self, factor: float) -> "Vector4":
        return self.multiply(factor)

    def __truediv__(self, factor: float) -> "Vector4":
        return self.divide(factor)

    def __neg__(self) -> "Vector4":
        return Vector4(-self.x, -self.y, -self.z, -self.w)`,
    `Vector4.Zero = Vector4(0.0, 0.0, 0.0, 0.0)
Vector4.One = Vector4(1.0, 1.0, 1.0, 1.0)
Vector4.UnitX = Vector4(1.0, 0.0, 0.0, 0.0)
Vector4.UnitY = Vector4(0.0, 1.0, 0.0, 0.0)
Vector4.UnitZ = Vector4(0.0, 0.0, 1.0, 0.0)
Vector4.UnitW = Vector4(0.0, 0.0, 0.0, 1.0)
Vector4.ZERO = Vector4.Zero
Vector4.ONE = Vector4.One
Vector4.UNIT_X = Vector4.UnitX
Vector4.UNIT_Y = Vector4.UnitY
Vector4.UNIT_Z = Vector4.UnitZ
Vector4.UNIT_W = Vector4.UnitW`
  );

  inject(
    'box2.py',
    'def __math_ops__',
    `    def __math_ops__(self) -> None:
        """Marker for injected math operations."""
        pass

    def __init__(self, min: Any = None, max: Any = None, **data: Any) -> None:
        from osbtk.models.vector2 import Vector2
        if min is None:
            min = Vector2(0.0, 0.0)
        if max is None:
            max = Vector2(0.0, 0.0)
        data.update({"min": min, "max": max})
        super().__init__(**data)

    @property
    def center(self) -> Any:
        return self.min.add(self.max).multiply(0.5)

    @property
    def size(self) -> Any:
        return self.max.subtract(self.min)

    @property
    def half_size(self) -> Any:
        return self.size.multiply(0.5)

    @property
    def width(self) -> float:
        return self.max.x - self.min.x

    @property
    def height(self) -> float:
        return self.max.y - self.min.y

    def contains(self, point: Any) -> bool:
        return self.min.x <= point.x <= self.max.x and self.min.y <= point.y <= self.max.y

    def intersects(self, other: "Box2") -> bool:
        return (
            self.min.x <= other.max.x
            and self.max.x >= other.min.x
            and self.min.y <= other.max.y
            and self.max.y >= other.min.y
        )

    def inflated(self, amount: Any) -> "Box2":
        return Box2(self.min.subtract(amount), self.max.add(amount))

    def translated(self, offset: Any) -> "Box2":
        return Box2(self.min.add(offset), self.max.add(offset))

    @classmethod
    def from_center_size(cls, center: Any, size: Any) -> "Box2":
        half = size.multiply(0.5)
        return cls(center.subtract(half), center.add(half))

    @classmethod
    def from_points(cls, points: List[Any]) -> "Box2":
        from osbtk.models.vector2 import Vector2
        if not points:
            return cls(Vector2(0.0, 0.0), Vector2(0.0, 0.0))
        minimum = points[0]
        maximum = points[0]
        for point in points[1:]:
            minimum = minimum.min(point)
            maximum = maximum.max(point)
        return cls(minimum, maximum)`,
    `Box2.Zero = Box2()\nBox2.ZERO = Box2.Zero`
  );

  inject(
    'quaternion.py',
    'def __math_ops__',
    `    def __math_ops__(self) -> None:
        """Marker for injected math operations."""
        pass

    def __init__(
        self,
        x: Union[StrictFloat, StrictInt] = 0.0,
        y: Union[StrictFloat, StrictInt] = 0.0,
        z: Union[StrictFloat, StrictInt] = 0.0,
        w: Union[StrictFloat, StrictInt] = 1.0,
        **data: Any,
    ) -> None:
        data.update({"x": x, "y": y, "z": z, "w": w})
        super().__init__(**data)

    @property
    def length(self) -> float:
        return math.sqrt(self.x * self.x + self.y * self.y + self.z * self.z + self.w * self.w)

    @property
    def length_squared(self) -> float:
        return self.x * self.x + self.y * self.y + self.z * self.z + self.w * self.w

    def normalized(self) -> "Quaternion":
        length = self.length
        if length == 0:
            return Quaternion(0.0, 0.0, 0.0, 1.0)
        return Quaternion(self.x / length, self.y / length, self.z / length, self.w / length)

    def normalize(self) -> None:
        normalized = self.normalized()
        self.x, self.y, self.z, self.w = normalized.x, normalized.y, normalized.z, normalized.w

    def conjugate(self) -> "Quaternion":
        return Quaternion(-self.x, -self.y, -self.z, self.w)

    def inverted(self) -> "Quaternion":
        length_squared = self.length_squared
        if length_squared == 0:
            return Quaternion(0.0, 0.0, 0.0, 1.0)
        c = self.conjugate()
        return Quaternion(c.x / length_squared, c.y / length_squared, c.z / length_squared, c.w / length_squared)

    def transform(self, vector: Any) -> Any:
        from osbtk.models.vector3 import Vector3
        q = self.normalized()
        u = Vector3(q.x, q.y, q.z)
        t = u.cross(vector).multiply(2.0)
        return vector.add(t.multiply(q.w)).add(u.cross(t))

    def to_matrix(self) -> Any:
        from osbtk.models.matrix4 import Matrix4
        q = self.normalized()
        xx, yy, zz = q.x * q.x, q.y * q.y, q.z * q.z
        xy, xz, yz = q.x * q.y, q.x * q.z, q.y * q.z
        wx, wy, wz = q.w * q.x, q.w * q.y, q.w * q.z
        return Matrix4([
            1 - 2 * (yy + zz), 2 * (xy + wz), 2 * (xz - wy), 0.0,
            2 * (xy - wz), 1 - 2 * (xx + zz), 2 * (yz + wx), 0.0,
            2 * (xz + wy), 2 * (yz - wx), 1 - 2 * (xx + yy), 0.0,
            0.0, 0.0, 0.0, 1.0,
        ])

    @classmethod
    def from_axis_angle(cls, axis: Any, angle: float) -> "Quaternion":
        normalized = axis.normalized()
        s = math.sin(angle * 0.5)
        return cls(normalized.x * s, normalized.y * s, normalized.z * s, math.cos(angle * 0.5))

    @classmethod
    def from_euler_angles(cls, x: float, y: float, z: float) -> "Quaternion":
        sx, cx = math.sin(x * 0.5), math.cos(x * 0.5)
        sy, cy = math.sin(y * 0.5), math.cos(y * 0.5)
        sz, cz = math.sin(z * 0.5), math.cos(z * 0.5)
        return cls(
            sx * cy * cz - cx * sy * sz,
            cx * sy * cz + sx * cy * sz,
            cx * cy * sz - sx * sy * cz,
            cx * cy * cz + sx * sy * sz,
        )

    @classmethod
    def from_euler(cls, x: float, y: float, z: float) -> "Quaternion":
        return cls.from_euler_angles(x, y, z)

    def multiply(self, other: "Quaternion") -> "Quaternion":
        return Quaternion(
            self.w * other.x + self.x * other.w + self.y * other.z - self.z * other.y,
            self.w * other.y - self.x * other.z + self.y * other.w + self.z * other.x,
            self.w * other.z + self.x * other.y - self.y * other.x + self.z * other.w,
            self.w * other.w - self.x * other.x - self.y * other.y - self.z * other.z,
        )

    @classmethod
    def slerp(cls, a: "Quaternion", b: "Quaternion", amount: float) -> "Quaternion":
        first = a.normalized()
        second = b.normalized()
        dot = first.x * second.x + first.y * second.y + first.z * second.z + first.w * second.w
        if dot < 0:
            second = Quaternion(-second.x, -second.y, -second.z, -second.w)
            dot = -dot
        if dot > 0.9995:
            return cls(
                first.x + (second.x - first.x) * amount,
                first.y + (second.y - first.y) * amount,
                first.z + (second.z - first.z) * amount,
                first.w + (second.w - first.w) * amount,
            ).normalized()
        theta = math.acos(min(max(dot, -1.0), 1.0))
        sin_theta = math.sin(theta)
        wa = math.sin((1.0 - amount) * theta) / sin_theta
        wb = math.sin(amount * theta) / sin_theta
        return cls(
            first.x * wa + second.x * wb,
            first.y * wa + second.y * wb,
            first.z * wa + second.z * wb,
            first.w * wa + second.w * wb,
        ).normalized()

    def __mul__(self, other: Any) -> Any:
        if isinstance(other, Quaternion):
            return self.multiply(other)
        return self.transform(other)`,
    `Quaternion.Identity = Quaternion(0.0, 0.0, 0.0, 1.0)\nQuaternion.Zero = Quaternion(0.0, 0.0, 0.0, 0.0)\nQuaternion.IDENTITY = Quaternion.Identity\nQuaternion.ZERO = Quaternion.Zero`
  );

  inject(
    'color4.py',
    'def __math_ops__',
    `    def __math_ops__(self) -> None:
        """Marker for injected math operations."""
        pass

    def __init__(
        self,
        r: Union[StrictFloat, StrictInt] = 1.0,
        g: Union[StrictFloat, StrictInt] = 1.0,
        b: Union[StrictFloat, StrictInt] = 1.0,
        a: Union[StrictFloat, StrictInt] = 1.0,
        **data: Any,
    ) -> None:
        data.update({"r": r, "g": g, "b": b, "a": a})
        super().__init__(**data)

    @classmethod
    def from_rgb(cls, r: float, g: float, b: float) -> "Color4":
        return cls(r, g, b, 1.0)

    @classmethod
    def from_rgba8(cls, r: int, g: int, b: int, a: int = 255) -> "Color4":
        return cls(r / 255.0, g / 255.0, b / 255.0, a / 255.0)

    def to_rgba8(self) -> tuple[int, int, int, int]:
        return (
            round(min(max(self.r, 0.0), 1.0) * 255),
            round(min(max(self.g, 0.0), 1.0) * 255),
            round(min(max(self.b, 0.0), 1.0) * 255),
            round(min(max(self.a, 0.0), 1.0) * 255),
        )

    @classmethod
    def from_hsv(cls, hue: float, saturation: float, value: float, alpha: float = 1.0) -> "Color4":
        if saturation == 0:
            return cls(value, value, value, alpha)
        h = ((hue % 1.0 + 1.0) % 1.0) * 6.0
        i = math.floor(h)
        f = h - i
        p = value * (1.0 - saturation)
        q = value * (1.0 - saturation * f)
        t = value * (1.0 - saturation * (1.0 - f))
        index = i % 6
        r, g, b = (
            (value, t, p) if index == 0 else
            (q, value, p) if index == 1 else
            (p, value, t) if index == 2 else
            (p, q, value) if index == 3 else
            (t, p, value) if index == 4 else
            (value, p, q)
        )
        return cls(r, g, b, alpha)

    @classmethod
    def from_hsb(cls, hue: float, saturation: float, brightness: float, alpha: float = 1.0) -> "Color4":
        return cls.from_hsv(hue, saturation, brightness, alpha)

    def lerp(self, other: "Color4", amount: float) -> "Color4":
        return Color4(
            self.r + (other.r - self.r) * amount,
            self.g + (other.g - self.g) * amount,
            self.b + (other.b - self.b) * amount,
            self.a + (other.a - self.a) * amount,
        )`,
    `Color4.White = Color4(1.0, 1.0, 1.0, 1.0)
Color4.Black = Color4(0.0, 0.0, 0.0, 1.0)
Color4.Transparent = Color4(1.0, 1.0, 1.0, 0.0)
Color4.Red = Color4(1.0, 0.0, 0.0, 1.0)
Color4.Green = Color4(0.0, 1.0, 0.0, 1.0)
Color4.Blue = Color4(0.0, 0.0, 1.0, 1.0)
Color4.Yellow = Color4(1.0, 1.0, 0.0, 1.0)
Color4.Cyan = Color4(0.0, 1.0, 1.0, 1.0)
Color4.Magenta = Color4(1.0, 0.0, 1.0, 1.0)
Color4.Gray = Color4(0.5, 0.5, 0.5, 1.0)`
  );

  inject(
    'matrix4.py',
    'def __math_ops__',
    `    def __math_ops__(self) -> None:
        """Marker for injected math operations."""
        pass

    def __init__(self, m: Optional[List[Union[StrictFloat, StrictInt]]] = None, **data: Any) -> None:
        if m is None:
            m = [
                1.0, 0.0, 0.0, 0.0,
                0.0, 1.0, 0.0, 0.0,
                0.0, 0.0, 1.0, 0.0,
                0.0, 0.0, 0.0, 1.0,
            ]
        data["m"] = m
        super().__init__(**data)

    @classmethod
    def identity(cls) -> "Matrix4":
        return cls()

    @classmethod
    def translation(cls, v: Any) -> "Matrix4":
        m = cls().m.copy()
        m[12], m[13], m[14] = v.x, v.y, v.z
        return cls(m)

    @classmethod
    def scale(cls, v: Any) -> "Matrix4":
        m = cls().m.copy()
        m[0], m[5], m[10] = v.x, v.y, v.z
        return cls(m)

    @classmethod
    def rotation_x(cls, angle: float) -> "Matrix4":
        s, c = math.sin(angle), math.cos(angle)
        m = cls().m.copy()
        m[5], m[6], m[9], m[10] = c, s, -s, c
        return cls(m)

    @classmethod
    def rotation_y(cls, angle: float) -> "Matrix4":
        s, c = math.sin(angle), math.cos(angle)
        m = cls().m.copy()
        m[0], m[2], m[8], m[10] = c, -s, s, c
        return cls(m)

    @classmethod
    def rotation_z(cls, angle: float) -> "Matrix4":
        s, c = math.sin(angle), math.cos(angle)
        m = cls().m.copy()
        m[0], m[1], m[4], m[5] = c, s, -s, c
        return cls(m)

    @classmethod
    def from_euler_xyz(cls, x: float, y: float, z: float) -> "Matrix4":
        return cls.rotation_z(z).multiply(cls.rotation_y(y)).multiply(cls.rotation_x(x))

    @classmethod
    def from_quaternion(cls, quaternion: Any) -> "Matrix4":
        q = quaternion.normalized()
        xx, yy, zz = q.x * q.x, q.y * q.y, q.z * q.z
        xy, xz, yz = q.x * q.y, q.x * q.z, q.y * q.z
        wx, wy, wz = q.w * q.x, q.w * q.y, q.w * q.z
        return cls([
            1.0 - 2.0 * (yy + zz), 2.0 * (xy + wz), 2.0 * (xz - wy), 0.0,
            2.0 * (xy - wz), 1.0 - 2.0 * (xx + zz), 2.0 * (yz + wx), 0.0,
            2.0 * (xz + wy), 2.0 * (yz - wx), 1.0 - 2.0 * (xx + yy), 0.0,
            0.0, 0.0, 0.0, 1.0,
        ])

    @classmethod
    def look_at(cls, eye: Any, target: Any, up: Any) -> "Matrix4":
        from osbtk.models.vector3 import Vector3
        forward = Vector3(target.x - eye.x, target.y - eye.y, target.z - eye.z).normalized()
        side = forward.cross(Vector3(up.x, up.y, up.z)).normalized()
        up2 = side.cross(forward)
        return cls([
            side.x, up2.x, -forward.x, 0.0,
            side.y, up2.y, -forward.y, 0.0,
            side.z, up2.z, -forward.z, 0.0,
            -side.dot(eye), -up2.dot(eye), forward.dot(eye), 1.0,
        ])

    @classmethod
    def perspective(cls, fov_y: float, aspect: float, near: float, far: float) -> "Matrix4":
        f = 1.0 / math.tan(fov_y * 0.5)
        span = 1.0 / (near - far)
        m = [0.0] * 16
        m[0] = f / aspect
        m[5] = f
        m[10] = (near + far) * span
        m[11] = -1.0
        m[14] = 2.0 * near * far * span
        return cls(m)

    @classmethod
    def orthographic(cls, left: float, right: float, bottom: float, top: float, near: float, far: float) -> "Matrix4":
        m = [0.0] * 16
        m[0] = 2.0 / (right - left)
        m[5] = 2.0 / (top - bottom)
        m[10] = -2.0 / (far - near)
        m[12] = -(right + left) / (right - left)
        m[13] = -(top + bottom) / (top - bottom)
        m[14] = -(far + near) / (far - near)
        m[15] = 1.0
        return cls(m)

    def multiply(self, other: "Matrix4") -> "Matrix4":
        out = [0.0] * 16
        for col in range(4):
            for row in range(4):
                out[col * 4 + row] = sum(self.m[k * 4 + row] * other.m[col * 4 + k] for k in range(4))
        return Matrix4(out)

    def transform(self, value: Any) -> Any:
        from osbtk.models.vector4 import Vector4
        m = self.m
        return Vector4(
            m[0] * value.x + m[4] * value.y + m[8] * value.z + m[12] * value.w,
            m[1] * value.x + m[5] * value.y + m[9] * value.z + m[13] * value.w,
            m[2] * value.x + m[6] * value.y + m[10] * value.z + m[14] * value.w,
            m[3] * value.x + m[7] * value.y + m[11] * value.z + m[15] * value.w,
        )

    def transform_point(self, value: Any) -> Any:
        from osbtk.models.vector3 import Vector3
        from osbtk.models.vector4 import Vector4
        clip = self.transform(Vector4(value.x, value.y, value.z, 1.0))
        if abs(clip.w) < 1e-12:
            return Vector3(clip.x, clip.y, clip.z)
        return Vector3(clip.x / clip.w, clip.y / clip.w, clip.z / clip.w)

    def transpose(self) -> "Matrix4":
        out = [0.0] * 16
        for col in range(4):
            for row in range(4):
                out[col * 4 + row] = self.m[row * 4 + col]
        return Matrix4(out)

    def determinant(self) -> float:
        m = self.m
        def at(col: int, row: int) -> float:
            return m[col * 4 + row]
        def minor(row: int, col: int) -> float:
            values = [
                at(c, r)
                for r in range(4) if r != row
                for c in range(4) if c != col
            ]
            return (
                values[0] * (values[4] * values[8] - values[5] * values[7])
                - values[1] * (values[3] * values[8] - values[5] * values[6])
                + values[2] * (values[3] * values[7] - values[4] * values[6])
            )
        return sum((1 if col % 2 == 0 else -1) * at(col, 0) * minor(0, col) for col in range(4))

    def __mul__(self, other: Any) -> Any:
        if isinstance(other, Matrix4):
            return self.multiply(other)
        return self.transform(other)`,
    `Matrix4.Identity = Matrix4()\nMatrix4.Zero = Matrix4([0.0] * 16)\nMatrix4.IDENTITY = Matrix4.Identity\nMatrix4.ZERO = Matrix4.Zero`
  );
}

/** Adds real Pydantic inheritance for allOf Info/State models and prunes inherited fields. */
export function addAllOfModelInheritance(modelsDir: string): void {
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
    const properties = new Set(Object.keys(schema.properties ?? {}).map(snake));
    for (const part of schema.allOf ?? []) {
      for (const property of Object.keys(part.properties ?? {}).map(snake))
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
    const path = join(modelsDir, `${snake(name)}.py`);
    if (!existsSync(path)) continue;
    const inherited = new Set(collect(parent));
    const classMarker = `class ${name}(BaseModel):`;
    const parentMarker = `class ${name}(${parent}):`;
    const lines = readFileSync(path, 'utf8').split('\n');
    const out: string[] = [];
    let inClass = false;
    let changed = false;
    for (const line of lines) {
      if (line === classMarker) {
        out.push(parentMarker);
        inClass = true;
        changed = true;
        continue;
      }
      if (inClass && line.startsWith('    __properties:')) {
        inClass = false;
      }
      if (inClass) {
        const field = /^    ([a-z_][a-z0-9_]*): /.exec(line)?.[1];
        if (field && inherited.has(field)) {
          changed = true;
          continue;
        }
      }
      out.push(line);
    }
    if (!changed) continue;
    let text = out.join('\n');
    const importLine = `from osbtk.models.${snake(parent)} import ${parent}`;
    if (!text.includes(importLine)) {
      text = text.replace(/\nclass /, `\n${importLine}\nclass `);
    }
    writeFileSync(path, text, 'utf8');
  }
}

/** Gives read-only fields a default so request models can be constructed without them. */
export function defaultReadOnlyFields(modelsDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        {
          properties?: Record<string, { readOnly?: boolean; default?: unknown }>;
        }
      >;
    };
  };
  for (const file of readdirSync(modelsDir).filter(file => file.endsWith('.py'))) {
    const path = join(modelsDir, file);
    let text = readFileSync(path, 'utf8');
    const classMatch = /^class (\w+)\(BaseModel\):/m.exec(text);
    if (!classMatch) continue;
    const properties = spec.components.schemas[classMatch[1]!]?.properties ?? {};
    let changed = false;
    for (const [property, definition] of Object.entries(properties)) {
      if (!definition.readOnly) continue;
      const field = snake(property);
      const fallback =
        definition.default === undefined
          ? 'None'
          : typeof definition.default === 'string'
            ? JSON.stringify(definition.default)
            : String(definition.default);
      const pattern = new RegExp(`^(    ${field}: .+? = Field\\()(.+)(\\)\\s*)$`, 'm');
      const next = text.replace(pattern, (match, head, args, tail) =>
        args.includes('default=') ? match : `${head}default=${fallback}, ${args}${tail}`
      );
      if (next !== text) {
        text = next;
        changed = true;
      }
    }
    if (changed) writeFileSync(path, text, 'utf8');
  }
}

/** Adds positional required-field constructors to generated Python pydantic models. */
export function addRequiredModelConstructors(modelsDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        { required?: string[]; properties?: Record<string, { readOnly?: boolean }> }
      >;
    };
  };
  for (const file of readdirSync(modelsDir).filter(file => file.endsWith('.py'))) {
    let text = readFileSync(join(modelsDir, file), 'utf8');
    const classMatch = /^class (\w+)\(BaseModel\):/m.exec(text);
    if (!classMatch) continue;
    const name = classMatch[1]!;
    const schema = spec.components.schemas[name];
    const required = [...(schema?.required ?? [])]
      .filter(property => !schema?.properties?.[property]?.readOnly)
      .sort();
    if (required.length === 0 || text.includes('    def __init__(')) continue;
    const fields = new Map<string, { name: string; type: string }>();
    for (const match of text.matchAll(/^    ([A-Za-z_]\w*): (.+?) = Field\((.+)\)\s*$/gm)) {
      const [, fieldName, fieldType, fieldArgs] = match;
      const entry = { name: fieldName!, type: fieldType!.trim() };
      fields.set(fieldName!, entry);
      const alias = /alias=["']([^"']+)["']/.exec(fieldArgs!);
      if (alias) fields.set(alias[1]!, entry);
    }
    if (required.some(property => !fields.has(property))) continue;
    const selected = required.map(property => fields.get(property)!);
    const parameters = selected
      .map(field => `        ${field.name}: ${field.type} = _MODEL_FIELD_UNSET,`)
      .join('\n');
    const updates = selected
      .map(
        field =>
          `        if ${field.name} is not _MODEL_FIELD_UNSET:\n            data[${JSON.stringify(field.name)}] = ${field.name}`
      )
      .join('\n');
    const constructor = [
      '    def __init__(',
      '        self,',
      parameters,
      '        **data: Any,',
      '    ) -> None:',
      '        """Initializes the model with its required fields populated."""',
      updates,
      '        super().__init__(**data)',
      '',
      '',
    ].join('\n');
    const marker = '    def to_str(self) -> str:';
    const classMarker = `class ${name}(BaseModel):`;
    if (!text.includes(marker) || !text.includes(classMarker)) continue;
    text = text.replace(marker, constructor + marker);
    text = text.replace(classMarker, '_MODEL_FIELD_UNSET: Any = object()\n\n\n' + classMarker);
    writeFileSync(join(modelsDir, file), text, 'utf8');
  }
}

/** Adds a positional `Easing(value, intensity?)` constructor to the named easing model. */
export function addEasingConstructor(modelsDir: string): void {
  const path = join(modelsDir, 'easing.py');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  if (text.includes('def __init__(self, value:')) return;
  const marker = '    def to_str(self) -> str:';
  if (!text.includes(marker)) return;
  const constructor = `    def __init__(
        self,
        value: Optional[OsbEasing] = None,
        intensity: Optional[float] = None,
        **data: Any,
    ) -> None:
        if value is not None:
            data.update({"value": value, "intensity": 1.0 if intensity is None else intensity})
        super().__init__(**data)

`;
  text = text.replace(marker, constructor + marker, 1);
  writeFileSync(path, text, 'utf8');
}
