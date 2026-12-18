import { readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

/** Appends OpenTK.Mathematics-style factories, static fields and operations to math models. */
export function addTypeScriptMathConvenience(modelsDir: string): void {
  const append = (file: string, marker: string, text: string): void => {
    const path = join(modelsDir, file);
    let current: string;
    try {
      current = readFileSync(path, 'utf8');
    } catch {
      return;
    }
    if (current.includes(marker)) return;
    writeFileSync(path, `${current}\n${text}\n`, 'utf8');
  };

  append(
    'Vector2.ts',
    'export function Vector2(',
    `/** A 2D vector with OpenTK-style instance helpers. */
export type Vector2Instance = Vector2 & {
    readonly length: number;
    readonly lengthSquared: number;
    add(other: Vector2): Vector2Instance;
    subtract(other: Vector2): Vector2Instance;
    multiply(factor: number): Vector2Instance;
    divide(factor: number): Vector2Instance;
    dot(other: Vector2): number;
    distance(other: Vector2): number;
    lerp(other: Vector2, amount: number): Vector2Instance;
    normalized(): Vector2Instance;
    normalize(): void;
    perpendicular(): Vector2Instance;
    clamp(min: Vector2, max: Vector2): Vector2Instance;
    min(other: Vector2): Vector2Instance;
    max(other: Vector2): Vector2Instance;
};
const __vector2Prototype = {
    get length() { const s = this as unknown as Vector2Instance; return Math.sqrt(s.x * s.x + s.y * s.y); },
    get lengthSquared() { const s = this as unknown as Vector2Instance; return s.x * s.x + s.y * s.y; },
    add(this: Vector2Instance, other: Vector2): Vector2Instance { return __createVector2(this.x + other.x, this.y + other.y); },
    subtract(this: Vector2Instance, other: Vector2): Vector2Instance { return __createVector2(this.x - other.x, this.y - other.y); },
    multiply(this: Vector2Instance, factor: number): Vector2Instance { return __createVector2(this.x * factor, this.y * factor); },
    divide(this: Vector2Instance, factor: number): Vector2Instance { return __createVector2(this.x / factor, this.y / factor); },
    dot(this: Vector2Instance, other: Vector2): number { return this.x * other.x + this.y * other.y; },
    distance(this: Vector2Instance, other: Vector2): number { return Math.sqrt((this.x - other.x) ** 2 + (this.y - other.y) ** 2); },
    lerp(this: Vector2Instance, other: Vector2, amount: number): Vector2Instance {
        return __createVector2(this.x + (other.x - this.x) * amount, this.y + (other.y - this.y) * amount);
    },
    normalized(this: Vector2Instance): Vector2Instance {
        const length = this.length;
        return length === 0 ? __createVector2(this.x, this.y) : __createVector2(this.x / length, this.y / length);
    },
    normalize(this: Vector2Instance): void {
        const length = this.length;
        if (length === 0) return;
        this.x /= length; this.y /= length;
    },
    perpendicular(this: Vector2Instance): Vector2Instance { return __createVector2(-this.y, this.x); },
    clamp(this: Vector2Instance, min: Vector2, max: Vector2): Vector2Instance {
        return __createVector2(Math.min(Math.max(this.x, min.x), max.x), Math.min(Math.max(this.y, min.y), max.y));
    },
    min(this: Vector2Instance, other: Vector2): Vector2Instance { return __createVector2(Math.min(this.x, other.x), Math.min(this.y, other.y)); },
    max(this: Vector2Instance, other: Vector2): Vector2Instance { return __createVector2(Math.max(this.x, other.x), Math.max(this.y, other.y)); },
};
function __createVector2(x: number, y: number): Vector2Instance {
    const value = Object.create(__vector2Prototype) as Vector2Instance;
    value.x = x; value.y = y;
    return value;
}
/** Creates a 2D vector (a single argument sets both components). */
export function Vector2(x: number = 0, y: number = x): Vector2Instance {
    return __createVector2(x, y);
}
export namespace Vector2 {
    export const Zero: Vector2Instance = __createVector2(0, 0);
    export const One: Vector2Instance = __createVector2(1, 1);
    export const UnitX: Vector2Instance = __createVector2(1, 0);
    export const UnitY: Vector2Instance = __createVector2(0, 1);
    export const FromScalar = (value: number): Vector2Instance => __createVector2(value, value);
    export const Add = (a: Vector2, b: Vector2): Vector2Instance => __createVector2(a.x + b.x, a.y + b.y);
    export const Subtract = (a: Vector2, b: Vector2): Vector2Instance => __createVector2(a.x - b.x, a.y - b.y);
    export const Multiply = (a: Vector2, factor: number): Vector2Instance => __createVector2(a.x * factor, a.y * factor);
    export const Divide = (a: Vector2, factor: number): Vector2Instance => __createVector2(a.x / factor, a.y / factor);
    export const Dot = (a: Vector2, b: Vector2): number => a.x * b.x + a.y * b.y;
    export const Distance = (a: Vector2, b: Vector2): number => Math.sqrt((a.x - b.x) ** 2 + (a.y - b.y) ** 2);
    export const Lerp = (a: Vector2, b: Vector2, amount: number): Vector2Instance =>
        __createVector2(a.x + (b.x - a.x) * amount, a.y + (b.y - a.y) * amount);
    export const Min = (a: Vector2, b: Vector2): Vector2Instance => __createVector2(Math.min(a.x, b.x), Math.min(a.y, b.y));
    export const Max = (a: Vector2, b: Vector2): Vector2Instance => __createVector2(Math.max(a.x, b.x), Math.max(a.y, b.y));
}`
  );

  append(
    'Vector3.ts',
    'export function Vector3(',
    `import type { Vector2 as Vector2Type } from './Vector2';
import { Vector2 as makeVector2 } from './Vector2';
/** A 3D vector with OpenTK-style instance helpers. */
export type Vector3Instance = Vector3 & {
    readonly length: number;
    readonly lengthSquared: number;
    add(other: Vector3): Vector3Instance;
    subtract(other: Vector3): Vector3Instance;
    multiply(factor: number): Vector3Instance;
    divide(factor: number): Vector3Instance;
    dot(other: Vector3): number;
    cross(other: Vector3): Vector3Instance;
    distance(other: Vector3): number;
    lerp(other: Vector3, amount: number): Vector3Instance;
    normalized(): Vector3Instance;
    normalize(): void;
    clamp(min: Vector3, max: Vector3): Vector3Instance;
    xy(): Vector2Type;
};
const __vector3Prototype = {
    get length() { const s = this as unknown as Vector3Instance; return Math.sqrt(s.x * s.x + s.y * s.y + s.z * s.z); },
    get lengthSquared() { const s = this as unknown as Vector3Instance; return s.x * s.x + s.y * s.y + s.z * s.z; },
    add(this: Vector3Instance, other: Vector3): Vector3Instance { return __createVector3(this.x + other.x, this.y + other.y, this.z + other.z); },
    subtract(this: Vector3Instance, other: Vector3): Vector3Instance { return __createVector3(this.x - other.x, this.y - other.y, this.z - other.z); },
    multiply(this: Vector3Instance, factor: number): Vector3Instance { return __createVector3(this.x * factor, this.y * factor, this.z * factor); },
    divide(this: Vector3Instance, factor: number): Vector3Instance { return __createVector3(this.x / factor, this.y / factor, this.z / factor); },
    dot(this: Vector3Instance, other: Vector3): number { return this.x * other.x + this.y * other.y + this.z * other.z; },
    cross(this: Vector3Instance, other: Vector3): Vector3Instance {
        return __createVector3(this.y * other.z - this.z * other.y, this.z * other.x - this.x * other.z, this.x * other.y - this.y * other.x);
    },
    distance(this: Vector3Instance, other: Vector3): number {
        return Math.sqrt((this.x - other.x) ** 2 + (this.y - other.y) ** 2 + (this.z - other.z) ** 2);
    },
    lerp(this: Vector3Instance, other: Vector3, amount: number): Vector3Instance {
        return __createVector3(
            this.x + (other.x - this.x) * amount,
            this.y + (other.y - this.y) * amount,
            this.z + (other.z - this.z) * amount
        );
    },
    normalized(this: Vector3Instance): Vector3Instance {
        const length = this.length;
        return length === 0 ? __createVector3(this.x, this.y, this.z) : __createVector3(this.x / length, this.y / length, this.z / length);
    },
    normalize(this: Vector3Instance): void {
        const length = this.length;
        if (length === 0) return;
        this.x /= length; this.y /= length; this.z /= length;
    },
    clamp(this: Vector3Instance, min: Vector3, max: Vector3): Vector3Instance {
        return __createVector3(
            Math.min(Math.max(this.x, min.x), max.x),
            Math.min(Math.max(this.y, min.y), max.y),
            Math.min(Math.max(this.z, min.z), max.z)
        );
    },
    xy(this: Vector3Instance): Vector2Type { return makeVector2(this.x, this.y); },
};
function __createVector3(x: number, y: number, z: number): Vector3Instance {
    const value = Object.create(__vector3Prototype) as Vector3Instance;
    value.x = x; value.y = y; value.z = z;
    return value;
}
/** Creates a 3D vector (a single argument sets all components). */
export function Vector3(x: number = 0, y: number = x, z: number = x): Vector3Instance {
    return __createVector3(x, y, z);
}
export namespace Vector3 {
    export const Zero: Vector3Instance = __createVector3(0, 0, 0);
    export const One: Vector3Instance = __createVector3(1, 1, 1);
    export const UnitX: Vector3Instance = __createVector3(1, 0, 0);
    export const UnitY: Vector3Instance = __createVector3(0, 1, 0);
    export const UnitZ: Vector3Instance = __createVector3(0, 0, 1);
    export const FromScalar = (value: number): Vector3Instance => __createVector3(value, value, value);
    export const Add = (a: Vector3, b: Vector3): Vector3Instance => __createVector3(a.x + b.x, a.y + b.y, a.z + b.z);
    export const Subtract = (a: Vector3, b: Vector3): Vector3Instance => __createVector3(a.x - b.x, a.y - b.y, a.z - b.z);
    export const Multiply = (a: Vector3, factor: number): Vector3Instance => __createVector3(a.x * factor, a.y * factor, a.z * factor);
    export const Divide = (a: Vector3, factor: number): Vector3Instance => __createVector3(a.x / factor, a.y / factor, a.z / factor);
    export const Dot = (a: Vector3, b: Vector3): number => a.x * b.x + a.y * b.y + a.z * b.z;
    export const Cross = (a: Vector3, b: Vector3): Vector3Instance => __createVector3(
        a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x
    );
    export const Distance = (a: Vector3, b: Vector3): number =>
        Math.sqrt((a.x - b.x) ** 2 + (a.y - b.y) ** 2 + (a.z - b.z) ** 2);
    export const Lerp = (a: Vector3, b: Vector3, amount: number): Vector3Instance => __createVector3(
        a.x + (b.x - a.x) * amount, a.y + (b.y - a.y) * amount, a.z + (b.z - a.z) * amount
    );
}`
  );

  append(
    'Vector4.ts',
    'export function Vector4(',
    `import type { Vector3 as Vector3Type } from './Vector3';
import { Vector3 as makeVector3 } from './Vector3';
/** A 4D vector with OpenTK-style instance helpers. */
export type Vector4Instance = Vector4 & {
    readonly length: number;
    readonly lengthSquared: number;
    add(other: Vector4): Vector4Instance;
    subtract(other: Vector4): Vector4Instance;
    multiply(factor: number): Vector4Instance;
    divide(factor: number): Vector4Instance;
    dot(other: Vector4): number;
    distance(other: Vector4): number;
    lerp(other: Vector4, amount: number): Vector4Instance;
    normalized(): Vector4Instance;
    normalize(): void;
    xyz(): Vector3Type;
};
const __vector4Prototype = {
    get length() { const s = this as unknown as Vector4Instance; return Math.sqrt(s.x * s.x + s.y * s.y + s.z * s.z + s.w * s.w); },
    get lengthSquared() { const s = this as unknown as Vector4Instance; return s.x * s.x + s.y * s.y + s.z * s.z + s.w * s.w; },
    add(this: Vector4Instance, other: Vector4): Vector4Instance { return __createVector4(this.x + other.x, this.y + other.y, this.z + other.z, this.w + other.w); },
    subtract(this: Vector4Instance, other: Vector4): Vector4Instance { return __createVector4(this.x - other.x, this.y - other.y, this.z - other.z, this.w - other.w); },
    multiply(this: Vector4Instance, factor: number): Vector4Instance { return __createVector4(this.x * factor, this.y * factor, this.z * factor, this.w * factor); },
    divide(this: Vector4Instance, factor: number): Vector4Instance { return __createVector4(this.x / factor, this.y / factor, this.z / factor, this.w / factor); },
    dot(this: Vector4Instance, other: Vector4): number { return this.x * other.x + this.y * other.y + this.z * other.z + this.w * other.w; },
    distance(this: Vector4Instance, other: Vector4): number {
        return Math.sqrt((this.x - other.x) ** 2 + (this.y - other.y) ** 2 + (this.z - other.z) ** 2 + (this.w - other.w) ** 2);
    },
    lerp(this: Vector4Instance, other: Vector4, amount: number): Vector4Instance {
        return __createVector4(
            this.x + (other.x - this.x) * amount,
            this.y + (other.y - this.y) * amount,
            this.z + (other.z - this.z) * amount,
            this.w + (other.w - this.w) * amount
        );
    },
    normalized(this: Vector4Instance): Vector4Instance {
        const length = this.length;
        return length === 0 ? __createVector4(this.x, this.y, this.z, this.w) : __createVector4(this.x / length, this.y / length, this.z / length, this.w / length);
    },
    normalize(this: Vector4Instance): void {
        const length = this.length;
        if (length === 0) return;
        this.x /= length; this.y /= length; this.z /= length; this.w /= length;
    },
    xyz(this: Vector4Instance): Vector3Type { return makeVector3(this.x, this.y, this.z); },
};
function __createVector4(x: number, y: number, z: number, w: number): Vector4Instance {
    const value = Object.create(__vector4Prototype) as Vector4Instance;
    value.x = x; value.y = y; value.z = z; value.w = w;
    return value;
}
/** Creates a 4D vector (a single argument sets all components). */
export function Vector4(x: number = 0, y: number = x, z: number = x, w: number = x): Vector4Instance {
    return __createVector4(x, y, z, w);
}
export namespace Vector4 {
    export const Zero: Vector4Instance = __createVector4(0, 0, 0, 0);
    export const One: Vector4Instance = __createVector4(1, 1, 1, 1);
    export const UnitX: Vector4Instance = __createVector4(1, 0, 0, 0);
    export const UnitY: Vector4Instance = __createVector4(0, 1, 0, 0);
    export const UnitZ: Vector4Instance = __createVector4(0, 0, 1, 0);
    export const UnitW: Vector4Instance = __createVector4(0, 0, 0, 1);
    export const FromScalar = (value: number): Vector4Instance => __createVector4(value, value, value, value);
    export const Add = (a: Vector4, b: Vector4): Vector4Instance => __createVector4(a.x + b.x, a.y + b.y, a.z + b.z, a.w + b.w);
    export const Subtract = (a: Vector4, b: Vector4): Vector4Instance => __createVector4(a.x - b.x, a.y - b.y, a.z - b.z, a.w - b.w);
    export const Multiply = (a: Vector4, factor: number): Vector4Instance => __createVector4(a.x * factor, a.y * factor, a.z * factor, a.w * factor);
    export const Divide = (a: Vector4, factor: number): Vector4Instance => __createVector4(a.x / factor, a.y / factor, a.z / factor, a.w / factor);
    export const Dot = (a: Vector4, b: Vector4): number => a.x * b.x + a.y * b.y + a.z * b.z + a.w * b.w;
    export const Distance = (a: Vector4, b: Vector4): number =>
        Math.sqrt((a.x - b.x) ** 2 + (a.y - b.y) ** 2 + (a.z - b.z) ** 2 + (a.w - b.w) ** 2);
    export const Lerp = (a: Vector4, b: Vector4, amount: number): Vector4Instance => __createVector4(
        a.x + (b.x - a.x) * amount, a.y + (b.y - a.y) * amount, a.z + (b.z - a.z) * amount, a.w + (b.w - a.w) * amount
    );
}`
  );

  append(
    'Box2.ts',
    'export function Box2(',
    `import { Vector2 as makeVector2 } from './Vector2';
/** A 2D axis-aligned box with OpenTK-style instance helpers. */
export type Box2Instance = Box2 & {
    readonly center: Vector2;
    readonly size: Vector2;
    readonly halfSize: Vector2;
    readonly width: number;
    readonly height: number;
    contains(point: Vector2): boolean;
    intersects(other: Box2): boolean;
    inflated(amount: Vector2): Box2Instance;
    translated(offset: Vector2): Box2Instance;
};
const __box2Prototype = {
    get center() { const s = this as unknown as Box2Instance; return makeVector2((s.min.x + s.max.x) * 0.5, (s.min.y + s.max.y) * 0.5); },
    get size() { const s = this as unknown as Box2Instance; return makeVector2(s.max.x - s.min.x, s.max.y - s.min.y); },
    get halfSize() { const s = this as unknown as Box2Instance; return makeVector2((s.max.x - s.min.x) * 0.5, (s.max.y - s.min.y) * 0.5); },
    get width() { const s = this as unknown as Box2Instance; return s.max.x - s.min.x; },
    get height() { const s = this as unknown as Box2Instance; return s.max.y - s.min.y; },
    contains(this: Box2Instance, point: Vector2): boolean {
        return point.x >= this.min.x && point.x <= this.max.x && point.y >= this.min.y && point.y <= this.max.y;
    },
    intersects(this: Box2Instance, other: Box2): boolean {
        return this.min.x <= other.max.x && this.max.x >= other.min.x && this.min.y <= other.max.y && this.max.y >= other.min.y;
    },
    inflated(this: Box2Instance, amount: Vector2): Box2Instance {
        return __createBox2(makeVector2(this.min.x - amount.x, this.min.y - amount.y), makeVector2(this.max.x + amount.x, this.max.y + amount.y));
    },
    translated(this: Box2Instance, offset: Vector2): Box2Instance {
        return __createBox2(makeVector2(this.min.x + offset.x, this.min.y + offset.y), makeVector2(this.max.x + offset.x, this.max.y + offset.y));
    },
};
function __createBox2(min: Vector2, max: Vector2): Box2Instance {
    const value = Object.create(__box2Prototype) as Box2Instance;
    value.min = min; value.max = max;
    return value;
}
/** Creates a bounding box from minimum and maximum corners. */
export function Box2(min: Vector2 = makeVector2(0, 0), max: Vector2 = makeVector2(0, 0)): Box2Instance {
    return __createBox2(min, max);
}
export namespace Box2 {
    export const Zero: Box2Instance = __createBox2(makeVector2(0, 0), makeVector2(0, 0));
    export const FromCenterSize = (center: Vector2, size: Vector2): Box2Instance =>
        __createBox2(
            makeVector2(center.x - size.x * 0.5, center.y - size.y * 0.5),
            makeVector2(center.x + size.x * 0.5, center.y + size.y * 0.5)
        );
    export const FromPoints = (points: readonly Vector2[]): Box2Instance => {
        if (points.length === 0) return Zero;
        let minX = points[0]!.x, minY = points[0]!.y, maxX = points[0]!.x, maxY = points[0]!.y;
        for (const point of points.slice(1)) {
            minX = Math.min(minX, point.x); minY = Math.min(minY, point.y);
            maxX = Math.max(maxX, point.x); maxY = Math.max(maxY, point.y);
        }
        return __createBox2(makeVector2(minX, minY), makeVector2(maxX, maxY));
    };
}`
  );

  append(
    'Quaternion.ts',
    'export function Quaternion(',
    `import type { Matrix4 as Matrix4Type } from './Matrix4';
import { Matrix4 as makeMatrix4 } from './Matrix4';
import type { Vector3 as Vector3Type } from './Vector3';
import { Vector3 as makeVector3 } from './Vector3';
/** A quaternion rotation with OpenTK-style instance helpers. */
export type QuaternionInstance = Quaternion & {
    readonly length: number;
    readonly lengthSquared: number;
    normalized(): QuaternionInstance;
    normalize(): void;
    conjugate(): QuaternionInstance;
    inverted(): QuaternionInstance;
    transform(vector: Vector3Type): Vector3Type;
    toMatrix(): Matrix4Type;
    multiply(other: Quaternion): QuaternionInstance;
};
const __quaternionPrototype = {
    get length() { const s = this as unknown as QuaternionInstance; return Math.sqrt(s.x * s.x + s.y * s.y + s.z * s.z + s.w * s.w); },
    get lengthSquared() { const s = this as unknown as QuaternionInstance; return s.x * s.x + s.y * s.y + s.z * s.z + s.w * s.w; },
    normalized(this: QuaternionInstance): QuaternionInstance {
        const length = this.length;
        return length === 0 ? __createQuaternion(0, 0, 0, 1) : __createQuaternion(this.x / length, this.y / length, this.z / length, this.w / length);
    },
    normalize(this: QuaternionInstance): void {
        const length = this.length;
        if (length === 0) { this.x = 0; this.y = 0; this.z = 0; this.w = 1; return; }
        this.x /= length; this.y /= length; this.z /= length; this.w /= length;
    },
    conjugate(this: QuaternionInstance): QuaternionInstance { return __createQuaternion(-this.x, -this.y, -this.z, this.w); },
    inverted(this: QuaternionInstance): QuaternionInstance {
        const lengthSquared = this.lengthSquared;
        if (lengthSquared === 0) return __createQuaternion(0, 0, 0, 1);
        return __createQuaternion(-this.x / lengthSquared, -this.y / lengthSquared, -this.z / lengthSquared, this.w / lengthSquared);
    },
    transform(this: QuaternionInstance, vector: Vector3Type): Vector3Type {
        const q = this.normalized();
        const ux = q.x, uy = q.y, uz = q.z;
        const tx = 2 * (uy * vector.z - uz * vector.y);
        const ty = 2 * (uz * vector.x - ux * vector.z);
        const tz = 2 * (ux * vector.y - uy * vector.x);
        const cx = uy * tz - uz * ty;
        const cy = uz * tx - ux * tz;
        const cz = ux * ty - uy * tx;
        return makeVector3(vector.x + q.w * tx + cx, vector.y + q.w * ty + cy, vector.z + q.w * tz + cz);
    },
    toMatrix(this: QuaternionInstance): Matrix4Type {
        const q = this.normalized();
        const xx = q.x * q.x, yy = q.y * q.y, zz = q.z * q.z;
        const xy = q.x * q.y, xz = q.x * q.z, yz = q.y * q.z;
        const wx = q.w * q.x, wy = q.w * q.y, wz = q.w * q.z;
        return makeMatrix4([
            1 - 2 * (yy + zz), 2 * (xy + wz), 2 * (xz - wy), 0,
            2 * (xy - wz), 1 - 2 * (xx + zz), 2 * (yz + wx), 0,
            2 * (xz + wy), 2 * (yz - wx), 1 - 2 * (xx + yy), 0,
            0, 0, 0, 1,
        ]);
    },
    multiply(this: QuaternionInstance, other: Quaternion): QuaternionInstance {
        return __createQuaternion(
            this.w * other.x + this.x * other.w + this.y * other.z - this.z * other.y,
            this.w * other.y - this.x * other.z + this.y * other.w + this.z * other.x,
            this.w * other.z + this.x * other.y - this.y * other.x + this.z * other.w,
            this.w * other.w - this.x * other.x - this.y * other.y - this.z * other.z
        );
    },
};
function __createQuaternion(x: number, y: number, z: number, w: number): QuaternionInstance {
    const value = Object.create(__quaternionPrototype) as QuaternionInstance;
    value.x = x; value.y = y; value.z = z; value.w = w;
    return value;
}
/** Creates a quaternion from its components (x, y, z, w). */
export function Quaternion(x: number = 0, y: number = 0, z: number = 0, w: number = 1): QuaternionInstance {
    return __createQuaternion(x, y, z, w);
}
function makeQuaternionFrom(value: Quaternion): QuaternionInstance {
    return __createQuaternion(value.x, value.y, value.z, value.w);
}
export namespace Quaternion {
    export const Identity: QuaternionInstance = __createQuaternion(0, 0, 0, 1);
    export const Zero: QuaternionInstance = __createQuaternion(0, 0, 0, 0);
    export const FromAxisAngle = (axis: Vector3Type, angle: number): QuaternionInstance => {
        const length = Math.sqrt(axis.x * axis.x + axis.y * axis.y + axis.z * axis.z) || 1;
        const ax = axis.x / length, ay = axis.y / length, az = axis.z / length;
        const sin = Math.sin(angle * 0.5);
        return __createQuaternion(ax * sin, ay * sin, az * sin, Math.cos(angle * 0.5));
    };
    export const FromEulerAngles = (x: number, y: number, z: number): QuaternionInstance => {
        const sx = Math.sin(x * 0.5), cx = Math.cos(x * 0.5);
        const sy = Math.sin(y * 0.5), cy = Math.cos(y * 0.5);
        const sz = Math.sin(z * 0.5), cz = Math.cos(z * 0.5);
        return __createQuaternion(
            sx * cy * cz - cx * sy * sz,
            cx * sy * cz + sx * cy * sz,
            cx * cy * sz - sx * sy * cz,
            cx * cy * cz + sx * sy * sz
        );
    };
    export const FromEuler = FromEulerAngles;
    export const Slerp = (a: Quaternion, b: Quaternion, amount: number): QuaternionInstance => {
        let from = makeQuaternionFrom(a);
        let to = makeQuaternionFrom(b);
        let dot = from.x * to.x + from.y * to.y + from.z * to.z + from.w * to.w;
        if (dot < 0) { to = __createQuaternion(-to.x, -to.y, -to.z, -to.w); dot = -dot; }
        if (dot > 0.9995) {
            return __createQuaternion(
                from.x + (to.x - from.x) * amount,
                from.y + (to.y - from.y) * amount,
                from.z + (to.z - from.z) * amount,
                from.w + (to.w - from.w) * amount
            ).normalized();
        }
        const theta = Math.acos(Math.min(Math.max(dot, -1), 1));
        const sinTheta = Math.sin(theta);
        const wa = Math.sin((1 - amount) * theta) / sinTheta;
        const wb = Math.sin(amount * theta) / sinTheta;
        return __createQuaternion(
            from.x * wa + to.x * wb,
            from.y * wa + to.y * wb,
            from.z * wa + to.z * wb,
            from.w * wa + to.w * wb
        ).normalized();
    };
    export const Multiply = (a: Quaternion, b: Quaternion): QuaternionInstance => __createQuaternion(
        a.w * b.x + a.x * b.w + a.y * b.z - a.z * b.y,
        a.w * b.y - a.x * b.z + a.y * b.w + a.z * b.x,
        a.w * b.z + a.x * b.y - a.y * b.x + a.z * b.w,
        a.w * b.w - a.x * b.x - a.y * b.y - a.z * b.z
    );
    export const Transform = (q: Quaternion, v: Vector3Type): Vector3Type =>
        makeQuaternionFrom(q).transform(v);
}`
  );

  append(
    'Color4.ts',
    'export function Color4(',
    `/** An RGBA color with OpenTK-style instance helpers. */
export type Color4Instance = Color4 & {
    lerp(other: Color4, amount: number): Color4Instance;
    toRgba8(): [number, number, number, number];
};
const __color4Prototype = {
    lerp(this: Color4Instance, other: Color4, amount: number): Color4Instance {
        return __createColor4(
            this.r + (other.r - this.r) * amount,
            this.g + (other.g - this.g) * amount,
            this.b + (other.b - this.b) * amount,
            this.a + (other.a - this.a) * amount
        );
    },
    toRgba8(this: Color4Instance): [number, number, number, number] {
        const byte = (value: number) => Math.round(Math.min(Math.max(value, 0), 1) * 255);
        return [byte(this.r), byte(this.g), byte(this.b), byte(this.a)];
    },
};
function __createColor4(r: number, g: number, b: number, a: number): Color4Instance {
    const value = Object.create(__color4Prototype) as Color4Instance;
    value.r = r; value.g = g; value.b = b; value.a = a;
    return value;
}
/** Creates a linear RGBA color with channels in 0..1. */
export function Color4(r: number = 1, g: number = 1, b: number = 1, a: number = 1): Color4Instance {
    return __createColor4(r, g, b, a);
}
export namespace Color4 {
    export const White: Color4Instance = __createColor4(1, 1, 1, 1);
    export const Black: Color4Instance = __createColor4(0, 0, 0, 1);
    export const Transparent: Color4Instance = __createColor4(1, 1, 1, 0);
    export const Red: Color4Instance = __createColor4(1, 0, 0, 1);
    export const Green: Color4Instance = __createColor4(0, 1, 0, 1);
    export const Blue: Color4Instance = __createColor4(0, 0, 1, 1);
    export const Yellow: Color4Instance = __createColor4(1, 1, 0, 1);
    export const Cyan: Color4Instance = __createColor4(0, 1, 1, 1);
    export const Magenta: Color4Instance = __createColor4(1, 0, 1, 1);
    export const Gray: Color4Instance = __createColor4(0.5, 0.5, 0.5, 1);
    export const FromRgb = (r: number, g: number, b: number): Color4Instance => __createColor4(r, g, b, 1);
    export const FromRgba8 = (r: number, g: number, b: number, a: number = 255): Color4Instance =>
        __createColor4(r / 255, g / 255, b / 255, a / 255);
    export const FromHsv = (hue: number, saturation: number, value: number, alpha: number = 1): Color4Instance => {
        if (saturation === 0) return __createColor4(value, value, value, alpha);
        const h = (((hue % 1) + 1) % 1) * 6;
        const i = Math.floor(h);
        const f = h - i;
        const p = value * (1 - saturation);
        const q = value * (1 - saturation * f);
        const t = value * (1 - saturation * (1 - f));
        switch (i % 6) {
            case 0: return __createColor4(value, t, p, alpha);
            case 1: return __createColor4(q, value, p, alpha);
            case 2: return __createColor4(p, value, t, alpha);
            case 3: return __createColor4(p, q, value, alpha);
            case 4: return __createColor4(t, p, value, alpha);
            default: return __createColor4(value, p, q, alpha);
        }
    };
    export const FromHsb = FromHsv;
    export const Lerp = (a: Color4, b: Color4, amount: number): Color4Instance =>
        __createColor4(a.r + (b.r - a.r) * amount, a.g + (b.g - a.g) * amount, a.b + (b.b - a.b) * amount, a.a + (b.a - a.a) * amount);
}`
  );

  append(
    'Matrix4.ts',
    'export function Matrix4(',
    `import type { Vector4 as Vector4Type } from './Vector4';
import { Vector4 as makeVector4 } from './Vector4';
import type { Vector3 as Vector3Type } from './Vector3';
import { Vector3 as makeVector3 } from './Vector3';
import type { Quaternion as QuaternionType } from './Quaternion';
/** A 4x4 column-major matrix with OpenTK-style instance helpers. */
export type Matrix4Instance = Matrix4 & {
    multiply(other: Matrix4): Matrix4Instance;
    transform(value: Vector4Type): Vector4Type;
    transformPoint(value: Vector3Type): Vector3Type;
    transpose(): Matrix4Instance;
    determinant(): number;
};
const __IDENTITY_M = [1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1];
const __matrix4Prototype = {
    multiply(this: Matrix4Instance, other: Matrix4): Matrix4Instance {
        const o = new Array<number>(16).fill(0);
        for (let col = 0; col < 4; col++) {
            for (let row = 0; row < 4; row++) {
                for (let k = 0; k < 4; k++) o[col * 4 + row]! += (this.m[k * 4 + row] ?? 0) * (other.m[col * 4 + k] ?? 0);
            }
        }
        return __createMatrix4(o);
    },
    transform(this: Matrix4Instance, value: Vector4Type): Vector4Type {
        const m = this.m;
        return makeVector4(
            (m[0] ?? 0) * value.x + (m[4] ?? 0) * value.y + (m[8] ?? 0) * value.z + (m[12] ?? 0) * value.w,
            (m[1] ?? 0) * value.x + (m[5] ?? 0) * value.y + (m[9] ?? 0) * value.z + (m[13] ?? 0) * value.w,
            (m[2] ?? 0) * value.x + (m[6] ?? 0) * value.y + (m[10] ?? 0) * value.z + (m[14] ?? 0) * value.w,
            (m[3] ?? 0) * value.x + (m[7] ?? 0) * value.y + (m[11] ?? 0) * value.z + (m[15] ?? 0) * value.w
        );
    },
    transformPoint(this: Matrix4Instance, value: Vector3Type): Vector3Type {
        const m = this.m;
        const at = (index: number) => m[index] ?? 0;
        const x = at(0) * value.x + at(4) * value.y + at(8) * value.z + at(12);
        const y = at(1) * value.x + at(5) * value.y + at(9) * value.z + at(13);
        const z = at(2) * value.x + at(6) * value.y + at(10) * value.z + at(14);
        const w = at(3) * value.x + at(7) * value.y + at(11) * value.z + at(15);
        if (Math.abs(w) < 1e-12) return makeVector3(x, y, z);
        return makeVector3(x / w, y / w, z / w);
    },
    transpose(this: Matrix4Instance): Matrix4Instance {
        const o = new Array<number>(16).fill(0);
        for (let col = 0; col < 4; col++) for (let row = 0; row < 4; row++) o[col * 4 + row] = this.m[row * 4 + col] ?? 0;
        return __createMatrix4(o);
    },
    determinant(this: Matrix4Instance): number {
        const at = (col: number, row: number) => this.m[col * 4 + row] ?? 0;
        const minor = (row: number, col: number): number => {
            const v: number[] = [];
            for (let r = 0; r < 4; r++) {
                if (r === row) continue;
                for (let c = 0; c < 4; c++) {
                    if (c === col) continue;
                    v.push(at(c, r));
                }
            }
            return v[0]! * (v[4]! * v[8]! - v[5]! * v[7]!)
                - v[1]! * (v[3]! * v[8]! - v[5]! * v[6]!)
                + v[2]! * (v[3]! * v[7]! - v[4]! * v[6]!);
        };
        let det = 0;
        for (let col = 0; col < 4; col++) det += (col % 2 === 0 ? 1 : -1) * at(col, 0) * minor(0, col);
        return det;
    },
};
function __createMatrix4(m: readonly number[]): Matrix4Instance {
    const value = Object.create(__matrix4Prototype) as Matrix4Instance;
    value.m = Array.from({ length: 16 }, (_, index) => m[index] ?? 0);
    return value;
}
/** Creates a 4x4 column-major matrix (defaults to the identity matrix). */
export function Matrix4(m: readonly number[] = __IDENTITY_M): Matrix4Instance {
    return __createMatrix4(m);
}
export namespace Matrix4 {
    export const Identity: Matrix4Instance = __createMatrix4(__IDENTITY_M);
    export const Zero: Matrix4Instance = __createMatrix4(new Array(16).fill(0));
    export const CreateTranslation = (translation: { x: number; y: number; z: number }): Matrix4Instance => {
        const m = [...__IDENTITY_M];
        m[12] = translation.x; m[13] = translation.y; m[14] = translation.z;
        return __createMatrix4(m);
    };
    export const Translation = CreateTranslation;
    export const CreateScale = (scale: { x: number; y: number; z: number }): Matrix4Instance => {
        const m = [...__IDENTITY_M];
        m[0] = scale.x; m[5] = scale.y; m[10] = scale.z;
        return __createMatrix4(m);
    };
    export const Scale = CreateScale;
    export const CreateRotationX = (angle: number): Matrix4Instance => {
        const s = Math.sin(angle), c = Math.cos(angle);
        const m = [...__IDENTITY_M];
        m[5] = c; m[6] = s; m[9] = -s; m[10] = c;
        return __createMatrix4(m);
    };
    export const RotationX = CreateRotationX;
    export const CreateRotationY = (angle: number): Matrix4Instance => {
        const s = Math.sin(angle), c = Math.cos(angle);
        const m = [...__IDENTITY_M];
        m[0] = c; m[2] = -s; m[8] = s; m[10] = c;
        return __createMatrix4(m);
    };
    export const RotationY = CreateRotationY;
    export const CreateRotationZ = (angle: number): Matrix4Instance => {
        const s = Math.sin(angle), c = Math.cos(angle);
        const m = [...__IDENTITY_M];
        m[0] = c; m[1] = s; m[4] = -s; m[5] = c;
        return __createMatrix4(m);
    };
    export const RotationZ = CreateRotationZ;
    export const FromEulerXyz = (x: number, y: number, z: number): Matrix4Instance =>
        CreateRotationZ(z).multiply(CreateRotationY(y)).multiply(CreateRotationX(x));
    const normalize3 = (v: Vector3Type): Vector3Type => {
        const length = Math.sqrt(v.x * v.x + v.y * v.y + v.z * v.z) || 1;
        return makeVector3(v.x / length, v.y / length, v.z / length);
    };
    const cross3 = (a: Vector3Type, b: Vector3Type): Vector3Type =>
        makeVector3(a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x);
    const dot3 = (a: Vector3Type, b: Vector3Type): number => a.x * b.x + a.y * b.y + a.z * b.z;
    export const CreateFromQuaternion = (quaternion: QuaternionType): Matrix4Instance => {
        const length = Math.sqrt(quaternion.x ** 2 + quaternion.y ** 2 + quaternion.z ** 2 + quaternion.w ** 2) || 1;
        const x = quaternion.x / length, y = quaternion.y / length, z = quaternion.z / length, w = quaternion.w / length;
        const xx = x * x, yy = y * y, zz = z * z;
        const xy = x * y, xz = x * z, yz = y * z;
        const wx = w * x, wy = w * y, wz = w * z;
        return __createMatrix4([
            1 - 2 * (yy + zz), 2 * (xy + wz), 2 * (xz - wy), 0,
            2 * (xy - wz), 1 - 2 * (xx + zz), 2 * (yz + wx), 0,
            2 * (xz + wy), 2 * (yz - wx), 1 - 2 * (xx + yy), 0,
            0, 0, 0, 1
        ]);
    };
    export const FromQuaternion = CreateFromQuaternion;
    export const CreateLookAt = (eye: Vector3Type, target: Vector3Type, up: Vector3Type): Matrix4Instance => {
        const forward = normalize3(makeVector3(target.x - eye.x, target.y - eye.y, target.z - eye.z));
        const side = normalize3(cross3(forward, up));
        const up2 = cross3(side, forward);
        return __createMatrix4([
            side.x, up2.x, -forward.x, 0,
            side.y, up2.y, -forward.y, 0,
            side.z, up2.z, -forward.z, 0,
            -dot3(side, eye), -dot3(up2, eye), dot3(forward, eye), 1
        ]);
    };
    export const LookAt = CreateLookAt;
    export const CreatePerspectiveFieldOfView = (fovY: number, aspect: number, near: number, far: number): Matrix4Instance => {
        const f = 1 / Math.tan(fovY * 0.5);
        const range = 1 / (near - far);
        const m = new Array<number>(16).fill(0);
        m[0] = f / aspect; m[5] = f; m[10] = (near + far) * range; m[11] = -1; m[14] = 2 * near * far * range;
        return __createMatrix4(m);
    };
    export const Perspective = CreatePerspectiveFieldOfView;
    export const CreateOrthographic = (left: number, right: number, bottom: number, top: number, near: number, far: number): Matrix4Instance => {
        const m = new Array<number>(16).fill(0);
        m[0] = 2 / (right - left); m[5] = 2 / (top - bottom); m[10] = -2 / (far - near);
        m[12] = -(right + left) / (right - left); m[13] = -(top + bottom) / (top - bottom);
        m[14] = -(far + near) / (far - near); m[15] = 1;
        return __createMatrix4(m);
    };
    export const Orthographic = CreateOrthographic;
    export const Multiply = (a: Matrix4, b: Matrix4): Matrix4Instance => (a as Matrix4Instance).multiply(b);
    export const Transpose = (a: Matrix4): Matrix4Instance => (a as Matrix4Instance).transpose();
    export const Determinant = (a: Matrix4): number => (a as Matrix4Instance).determinant();
    export const TransformPoint = (a: Matrix4, point: Vector3Type): Vector3Type =>
        (a as Matrix4Instance).transformPoint(point);
}`
  );
}
