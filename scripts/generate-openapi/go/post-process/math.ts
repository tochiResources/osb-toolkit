import { readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

/** Rewrites math constructors to OpenTK-compatible order and adds convenience APIs. */
export function addGoMathConvenience(dir: string): void {
  const read = (file: string): string | undefined => {
    try {
      return readFileSync(join(dir, file), 'utf8');
    } catch {
      return undefined;
    }
  };
  const write = (file: string, text: string): void => {
    writeFileSync(join(dir, file), text, 'utf8');
  };
  const withMathImport = (text: string): string =>
    text.includes('"math"') ? text : text.replace('import (\n', 'import (\n\t"math"\n');
  const append = (file: string, marker: string, addition: string): void => {
    let text = read(file);
    if (text === undefined || text.includes(marker)) return;
    if (addition.includes('math.')) text = withMathImport(text);
    write(file, `${text.trimEnd()}\n${addition}\n`);
  };
  const rewrite = (file: string, pattern: RegExp, replacement: string): void => {
    const text = read(file);
    if (text === undefined) return;
    write(file, text.replace(pattern, replacement));
  };

  rewrite(
    'model_vector4.go',
    /func NewVector4\(w float64, x float64, y float64, z float64\) \*Vector4 \{[\s\S]*?\n\}/,
    `func NewVector4(x float64, y float64, z float64, w float64) *Vector4 {
	this := Vector4{}
	this.X = x
	this.Y = y
	this.Z = z
	this.W = w
	return &this
}`
  );
  rewrite(
    'model_color4.go',
    /func NewColor4\(a float64, b float64, g float64, r float64\) \*Color4 \{[\s\S]*?\n\}/,
    `func NewColor4(r float64, g float64, b float64, a float64) *Color4 {
	this := Color4{}
	this.R = r
	this.G = g
	this.B = b
	this.A = a
	return &this
}`
  );
  rewrite(
    'model_quaternion.go',
    /func NewQuaternion\(w float64, x float64, y float64, z float64\) \*Quaternion \{[\s\S]*?\n\}/,
    `func NewQuaternion(x float64, y float64, z float64, w float64) *Quaternion {
	this := Quaternion{}
	this.X = x
	this.Y = y
	this.Z = z
	this.W = w
	return &this
}`
  );
  rewrite(
    'model_box2.go',
    /func NewBox2\(max Vector2, min Vector2\) \*Box2 \{[\s\S]*?\n\}/,
    `func NewBox2(min Vector2, max Vector2) *Box2 {
	this := Box2{}
	this.Min = min
	this.Max = max
	return &this
}`
  );

  append(
    'model_vector2.go',
    'func Vector2FromScalar',
    `var (
	Vector2Zero  = Vector2{X: 0, Y: 0}
	Vector2One   = Vector2{X: 1, Y: 1}
	Vector2UnitX = Vector2{X: 1, Y: 0}
	Vector2UnitY = Vector2{X: 0, Y: 1}
)

// Vector2FromScalar creates a vector with both components set to value.
func Vector2FromScalar(value float64) Vector2 { return Vector2{X: value, Y: value} }

func (v Vector2) Length() float64        { return math.Sqrt(v.X*v.X + v.Y*v.Y) }
func (v Vector2) LengthSquared() float64 { return v.X*v.X + v.Y*v.Y }
func (v Vector2) Add(other Vector2) Vector2 { return Vector2{X: v.X + other.X, Y: v.Y + other.Y} }
func (v Vector2) Subtract(other Vector2) Vector2 { return Vector2{X: v.X - other.X, Y: v.Y - other.Y} }
func (v Vector2) Multiply(factor float64) Vector2 { return Vector2{X: v.X * factor, Y: v.Y * factor} }
func (v Vector2) Divide(factor float64) Vector2 { return Vector2{X: v.X / factor, Y: v.Y / factor} }
func (v Vector2) Negate() Vector2 { return Vector2{X: -v.X, Y: -v.Y} }
func (v Vector2) Dot(other Vector2) float64 { return v.X*other.X + v.Y*other.Y }
func (v Vector2) Distance(other Vector2) float64 { return v.Subtract(other).Length() }
func (v Vector2) Lerp(other Vector2, amount float64) Vector2 {
	return Vector2{X: v.X + (other.X-v.X)*amount, Y: v.Y + (other.Y-v.Y)*amount}
}
func (v Vector2) Normalized() Vector2 {
	length := v.Length()
	if length == 0 {
		return v
	}
	return v.Divide(length)
}
func (v *Vector2) Normalize() { *v = v.Normalized() }
func (v Vector2) Perpendicular() Vector2 { return Vector2{X: -v.Y, Y: v.X} }
func (v Vector2) Clamp(min Vector2, max Vector2) Vector2 {
	return Vector2{X: math.Min(math.Max(v.X, min.X), max.X), Y: math.Min(math.Max(v.Y, min.Y), max.Y)}
}
func (v Vector2) Min(other Vector2) Vector2 { return Vector2{X: math.Min(v.X, other.X), Y: math.Min(v.Y, other.Y)} }
func (v Vector2) Max(other Vector2) Vector2 { return Vector2{X: math.Max(v.X, other.X), Y: math.Max(v.Y, other.Y)} }`
  );

  append(
    'model_vector3.go',
    'func Vector3FromScalar',
    `var (
	Vector3Zero  = Vector3{X: 0, Y: 0, Z: 0}
	Vector3One   = Vector3{X: 1, Y: 1, Z: 1}
	Vector3UnitX = Vector3{X: 1, Y: 0, Z: 0}
	Vector3UnitY = Vector3{X: 0, Y: 1, Z: 0}
	Vector3UnitZ = Vector3{X: 0, Y: 0, Z: 1}
)

func Vector3FromScalar(value float64) Vector3 { return Vector3{X: value, Y: value, Z: value} }
func (v Vector3) Length() float64 { return math.Sqrt(v.X*v.X + v.Y*v.Y + v.Z*v.Z) }
func (v Vector3) LengthSquared() float64 { return v.X*v.X + v.Y*v.Y + v.Z*v.Z }
func (v Vector3) Add(other Vector3) Vector3 { return Vector3{X: v.X + other.X, Y: v.Y + other.Y, Z: v.Z + other.Z} }
func (v Vector3) Subtract(other Vector3) Vector3 { return Vector3{X: v.X - other.X, Y: v.Y - other.Y, Z: v.Z - other.Z} }
func (v Vector3) Multiply(factor float64) Vector3 { return Vector3{X: v.X * factor, Y: v.Y * factor, Z: v.Z * factor} }
func (v Vector3) Divide(factor float64) Vector3 { return Vector3{X: v.X / factor, Y: v.Y / factor, Z: v.Z / factor} }
func (v Vector3) Negate() Vector3 { return Vector3{X: -v.X, Y: -v.Y, Z: -v.Z} }
func (v Vector3) Dot(other Vector3) float64 { return v.X*other.X + v.Y*other.Y + v.Z*other.Z }
func (v Vector3) Cross(other Vector3) Vector3 {
	return Vector3{X: v.Y*other.Z - v.Z*other.Y, Y: v.Z*other.X - v.X*other.Z, Z: v.X*other.Y - v.Y*other.X}
}
func (v Vector3) Distance(other Vector3) float64 { return v.Subtract(other).Length() }
func (v Vector3) Lerp(other Vector3, amount float64) Vector3 {
	return Vector3{
		X: v.X + (other.X-v.X)*amount,
		Y: v.Y + (other.Y-v.Y)*amount,
		Z: v.Z + (other.Z-v.Z)*amount,
	}
}
func (v Vector3) Normalized() Vector3 {
	length := v.Length()
	if length == 0 {
		return v
	}
	return v.Divide(length)
}
func (v *Vector3) Normalize() { *v = v.Normalized() }
func (v Vector3) XY() Vector2 { return Vector2{X: v.X, Y: v.Y} }`
  );

  append(
    'model_vector4.go',
    'func Vector4FromScalar',
    `var (
	Vector4Zero  = Vector4{X: 0, Y: 0, Z: 0, W: 0}
	Vector4One   = Vector4{X: 1, Y: 1, Z: 1, W: 1}
	Vector4UnitX = Vector4{X: 1, Y: 0, Z: 0, W: 0}
	Vector4UnitY = Vector4{X: 0, Y: 1, Z: 0, W: 0}
	Vector4UnitZ = Vector4{X: 0, Y: 0, Z: 1, W: 0}
	Vector4UnitW = Vector4{X: 0, Y: 0, Z: 0, W: 1}
)

func Vector4FromScalar(value float64) Vector4 { return Vector4{X: value, Y: value, Z: value, W: value} }
func (v Vector4) Length() float64 { return math.Sqrt(v.X*v.X + v.Y*v.Y + v.Z*v.Z + v.W*v.W) }
func (v Vector4) LengthSquared() float64 { return v.X*v.X + v.Y*v.Y + v.Z*v.Z + v.W*v.W }
func (v Vector4) Add(other Vector4) Vector4 {
	return Vector4{X: v.X + other.X, Y: v.Y + other.Y, Z: v.Z + other.Z, W: v.W + other.W}
}
func (v Vector4) Subtract(other Vector4) Vector4 {
	return Vector4{X: v.X - other.X, Y: v.Y - other.Y, Z: v.Z - other.Z, W: v.W - other.W}
}
func (v Vector4) Multiply(factor float64) Vector4 { return Vector4{X: v.X * factor, Y: v.Y * factor, Z: v.Z * factor, W: v.W * factor} }
func (v Vector4) Divide(factor float64) Vector4 { return Vector4{X: v.X / factor, Y: v.Y / factor, Z: v.Z / factor, W: v.W / factor} }
func (v Vector4) Dot(other Vector4) float64 { return v.X*other.X + v.Y*other.Y + v.Z*other.Z + v.W*other.W }
func (v Vector4) Distance(other Vector4) float64 { return v.Subtract(other).Length() }
func (v Vector4) Lerp(other Vector4, amount float64) Vector4 {
	return Vector4{
		X: v.X + (other.X-v.X)*amount,
		Y: v.Y + (other.Y-v.Y)*amount,
		Z: v.Z + (other.Z-v.Z)*amount,
		W: v.W + (other.W-v.W)*amount,
	}
}
func (v Vector4) Normalized() Vector4 {
	length := v.Length()
	if length == 0 {
		return v
	}
	return v.Divide(length)
}
func (v *Vector4) Normalize() { *v = v.Normalized() }
func (v Vector4) XYZ() Vector3 { return Vector3{X: v.X, Y: v.Y, Z: v.Z} }`
  );

  append(
    'model_box2.go',
    'func Box2FromCenterSize',
    `var Box2Zero = Box2{Min: Vector2Zero, Max: Vector2Zero}

func Box2FromCenterSize(center Vector2, size Vector2) Box2 {
	half := size.Multiply(0.5)
	return Box2{Min: center.Subtract(half), Max: center.Add(half)}
}
func Box2FromPoints(points []Vector2) Box2 {
	if len(points) == 0 {
		return Box2Zero
	}
	min, max := points[0], points[0]
	for _, point := range points[1:] {
		min = min.Min(point)
		max = max.Max(point)
	}
	return Box2{Min: min, Max: max}
}
func (b Box2) Center() Vector2 { return b.Min.Add(b.Max).Multiply(0.5) }
func (b Box2) Size() Vector2 { return b.Max.Subtract(b.Min) }
func (b Box2) HalfSize() Vector2 { return b.Size().Multiply(0.5) }
func (b Box2) Width() float64 { return b.Max.X - b.Min.X }
func (b Box2) Height() float64 { return b.Max.Y - b.Min.Y }
func (b Box2) Contains(point Vector2) bool {
	return point.X >= b.Min.X && point.X <= b.Max.X && point.Y >= b.Min.Y && point.Y <= b.Max.Y
}
func (b Box2) Intersects(other Box2) bool {
	return b.Min.X <= other.Max.X && b.Max.X >= other.Min.X && b.Min.Y <= other.Max.Y && b.Max.Y >= other.Min.Y
}
func (b Box2) Inflated(amount Vector2) Box2 { return Box2{Min: b.Min.Subtract(amount), Max: b.Max.Add(amount)} }
func (b Box2) Translated(offset Vector2) Box2 { return Box2{Min: b.Min.Add(offset), Max: b.Max.Add(offset)} }`
  );

  append(
    'model_quaternion.go',
    'var QuaternionIdentity',
    `var (
	QuaternionIdentity = Quaternion{X: 0, Y: 0, Z: 0, W: 1}
	QuaternionZero     = Quaternion{}
)

func QuaternionFromAxisAngle(axis Vector3, angle float64) Quaternion {
	normalized := axis.Normalized()
	sin := math.Sin(angle * 0.5)
	return Quaternion{X: normalized.X * sin, Y: normalized.Y * sin, Z: normalized.Z * sin, W: math.Cos(angle * 0.5)}
}
func QuaternionFromEulerAngles(x, y, z float64) Quaternion {
	sx, cx := math.Sin(x*0.5), math.Cos(x*0.5)
	sy, cy := math.Sin(y*0.5), math.Cos(y*0.5)
	sz, cz := math.Sin(z*0.5), math.Cos(z*0.5)
	return Quaternion{
		X: sx*cy*cz - cx*sy*sz,
		Y: cx*sy*cz + sx*cy*sz,
		Z: cx*cy*sz - sx*sy*cz,
		W: cx*cy*cz + sx*sy*sz,
	}
}
func QuaternionFromEuler(x, y, z float64) Quaternion { return QuaternionFromEulerAngles(x, y, z) }
func (q Quaternion) Length() float64 { return math.Sqrt(q.X*q.X + q.Y*q.Y + q.Z*q.Z + q.W*q.W) }
func (q Quaternion) LengthSquared() float64 { return q.X*q.X + q.Y*q.Y + q.Z*q.Z + q.W*q.W }
func (q Quaternion) Normalized() Quaternion {
	length := q.Length()
	if length == 0 {
		return QuaternionIdentity
	}
	return Quaternion{X: q.X / length, Y: q.Y / length, Z: q.Z / length, W: q.W / length}
}
func (q *Quaternion) Normalize() { *q = q.Normalized() }
func (q Quaternion) Conjugate() Quaternion { return Quaternion{X: -q.X, Y: -q.Y, Z: -q.Z, W: q.W} }
func (q Quaternion) Inverted() Quaternion {
	lengthSquared := q.LengthSquared()
	if lengthSquared == 0 {
		return QuaternionIdentity
	}
	c := q.Conjugate()
	return Quaternion{X: c.X / lengthSquared, Y: c.Y / lengthSquared, Z: c.Z / lengthSquared, W: c.W / lengthSquared}
}
func (q Quaternion) Transform(vector Vector3) Vector3 {
	n := q.Normalized()
	u := Vector3{X: n.X, Y: n.Y, Z: n.Z}
	t := u.Cross(vector).Multiply(2)
	return vector.Add(t.Multiply(n.W)).Add(u.Cross(t))
}
func (q Quaternion) ToMatrix() Matrix4 {
	n := q.Normalized()
	xx, yy, zz := n.X*n.X, n.Y*n.Y, n.Z*n.Z
	xy, xz, yz := n.X*n.Y, n.X*n.Z, n.Y*n.Z
	wx, wy, wz := n.W*n.X, n.W*n.Y, n.W*n.Z
	return Matrix4{M: []float64{
		1 - 2*(yy+zz), 2 * (xy + wz), 2 * (xz - wy), 0,
		2 * (xy - wz), 1 - 2*(xx+zz), 2 * (yz + wx), 0,
		2 * (xz + wy), 2 * (yz - wx), 1 - 2*(xx+yy), 0,
		0, 0, 0, 1,
	}}
}
func (q Quaternion) Multiply(other Quaternion) Quaternion {
	return Quaternion{
		X: q.W*other.X + q.X*other.W + q.Y*other.Z - q.Z*other.Y,
		Y: q.W*other.Y - q.X*other.Z + q.Y*other.W + q.Z*other.X,
		Z: q.W*other.Z + q.X*other.Y - q.Y*other.X + q.Z*other.W,
		W: q.W*other.W - q.X*other.X - q.Y*other.Y - q.Z*other.Z,
	}
}
func QuaternionSlerp(a, b Quaternion, amount float64) Quaternion {
	first, second := a.Normalized(), b.Normalized()
	dot := first.X*second.X + first.Y*second.Y + first.Z*second.Z + first.W*second.W
	if dot < 0 {
		second = Quaternion{X: -second.X, Y: -second.Y, Z: -second.Z, W: -second.W}
		dot = -dot
	}
	if dot > 0.9995 {
		return Quaternion{
			X: first.X + (second.X-first.X)*amount,
			Y: first.Y + (second.Y-first.Y)*amount,
			Z: first.Z + (second.Z-first.Z)*amount,
			W: first.W + (second.W-first.W)*amount,
		}.Normalized()
	}
	theta := math.Acos(math.Min(math.Max(dot, -1), 1))
	sinTheta := math.Sin(theta)
	wa := math.Sin((1-amount)*theta) / sinTheta
	wb := math.Sin(amount*theta) / sinTheta
	return Quaternion{
		X: first.X*wa + second.X*wb,
		Y: first.Y*wa + second.Y*wb,
		Z: first.Z*wa + second.Z*wb,
		W: first.W*wa + second.W*wb,
	}.Normalized()
}`
  );

  append(
    'model_color4.go',
    'var Color4White',
    `var (
	Color4White       = Color4{R: 1, G: 1, B: 1, A: 1}
	Color4Black       = Color4{R: 0, G: 0, B: 0, A: 1}
	Color4Transparent = Color4{R: 1, G: 1, B: 1, A: 0}
	Color4Red         = Color4{R: 1, G: 0, B: 0, A: 1}
	Color4Green       = Color4{R: 0, G: 1, B: 0, A: 1}
	Color4Blue        = Color4{R: 0, G: 0, B: 1, A: 1}
	Color4Yellow      = Color4{R: 1, G: 1, B: 0, A: 1}
	Color4Cyan        = Color4{R: 0, G: 1, B: 1, A: 1}
	Color4Magenta     = Color4{R: 1, G: 0, B: 1, A: 1}
	Color4Gray        = Color4{R: 0.5, G: 0.5, B: 0.5, A: 1}
)

func Color4FromRgb(r, g, b float64) Color4 { return Color4{R: r, G: g, B: b, A: 1} }
func Color4FromRgba8(r, g, b, a int) Color4 {
	return Color4{R: float64(r) / 255, G: float64(g) / 255, B: float64(b) / 255, A: float64(a) / 255}
}
func (c Color4) ToRgba8() [4]int {
	return [4]int{
		int(math.Round(math.Min(math.Max(c.R, 0), 1) * 255)),
		int(math.Round(math.Min(math.Max(c.G, 0), 1) * 255)),
		int(math.Round(math.Min(math.Max(c.B, 0), 1) * 255)),
		int(math.Round(math.Min(math.Max(c.A, 0), 1) * 255)),
	}
}
func Color4FromHsv(hue, saturation, value, alpha float64) Color4 {
	if saturation == 0 {
		return Color4{R: value, G: value, B: value, A: alpha}
	}
	h := (math.Mod(math.Mod(hue, 1)+1, 1)) * 6
	i := math.Floor(h)
	f := h - i
	p := value * (1 - saturation)
	q := value * (1 - saturation*f)
	t := value * (1 - saturation*(1-f))
	var r, g, b float64
	switch int(i) % 6 {
	case 0:
		r, g, b = value, t, p
	case 1:
		r, g, b = q, value, p
	case 2:
		r, g, b = p, value, t
	case 3:
		r, g, b = p, q, value
	case 4:
		r, g, b = t, p, value
	default:
		r, g, b = value, p, q
	}
	return Color4{R: r, G: g, B: b, A: alpha}
}
func Color4FromHsb(hue, saturation, brightness, alpha float64) Color4 {
	return Color4FromHsv(hue, saturation, brightness, alpha)
}
func (c Color4) Lerp(other Color4, amount float64) Color4 {
	return Color4{
		R: c.R + (other.R-c.R)*amount,
		G: c.G + (other.G-c.G)*amount,
		B: c.B + (other.B-c.B)*amount,
		A: c.A + (other.A-c.A)*amount,
	}
}`
  );

  append(
    'model_matrix4.go',
    'var Matrix4Identity',
    `var (
	Matrix4Identity = Matrix4{M: []float64{1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1}}
	Matrix4Zero     = Matrix4{M: make([]float64, 16)}
)

func NewMatrix4Identity() *Matrix4 {
	m := append([]float64(nil), Matrix4Identity.M...)
	return &Matrix4{M: m}
}
func Matrix4Translation(translation Vector3) Matrix4 {
	m := append([]float64(nil), Matrix4Identity.M...)
	m[12], m[13], m[14] = translation.X, translation.Y, translation.Z
	return Matrix4{M: m}
}
func Matrix4Scale(scale Vector3) Matrix4 {
	m := append([]float64(nil), Matrix4Identity.M...)
	m[0], m[5], m[10] = scale.X, scale.Y, scale.Z
	return Matrix4{M: m}
}
func Matrix4RotationX(angle float64) Matrix4 {
	s, c := math.Sin(angle), math.Cos(angle)
	m := append([]float64(nil), Matrix4Identity.M...)
	m[5], m[6], m[9], m[10] = c, s, -s, c
	return Matrix4{M: m}
}
func Matrix4RotationY(angle float64) Matrix4 {
	s, c := math.Sin(angle), math.Cos(angle)
	m := append([]float64(nil), Matrix4Identity.M...)
	m[0], m[2], m[8], m[10] = c, -s, s, c
	return Matrix4{M: m}
}
func Matrix4RotationZ(angle float64) Matrix4 {
	s, c := math.Sin(angle), math.Cos(angle)
	m := append([]float64(nil), Matrix4Identity.M...)
	m[0], m[1], m[4], m[5] = c, s, -s, c
	return Matrix4{M: m}
}
func Matrix4FromEulerXyz(x, y, z float64) Matrix4 {
	return Matrix4RotationZ(z).Multiply(Matrix4RotationY(y)).Multiply(Matrix4RotationX(x))
}
func Matrix4FromQuaternion(q Quaternion) Matrix4 {
	q = q.Normalized()
	xx, yy, zz := q.X*q.X, q.Y*q.Y, q.Z*q.Z
	xy, xz, yz := q.X*q.Y, q.X*q.Z, q.Y*q.Z
	wx, wy, wz := q.W*q.X, q.W*q.Y, q.W*q.Z
	return Matrix4{M: []float64{
		1 - 2*(yy+zz), 2 * (xy + wz), 2 * (xz - wy), 0,
		2 * (xy - wz), 1 - 2*(xx+zz), 2 * (yz + wx), 0,
		2 * (xz + wy), 2 * (yz - wx), 1 - 2*(xx+yy), 0,
		0, 0, 0, 1,
	}}
}
func Matrix4LookAt(eye, target, up Vector3) Matrix4 {
	forward := target.Subtract(eye).Normalized()
	side := forward.Cross(up).Normalized()
	up2 := side.Cross(forward)
	return Matrix4{M: []float64{
		side.X, up2.X, -forward.X, 0,
		side.Y, up2.Y, -forward.Y, 0,
		side.Z, up2.Z, -forward.Z, 0,
		-side.Dot(eye), -up2.Dot(eye), forward.Dot(eye), 1,
	}}
}
func Matrix4Perspective(fovY, aspect, near, far float64) Matrix4 {
	f := 1 / math.Tan(fovY*0.5)
	span := 1 / (near - far)
	m := make([]float64, 16)
	m[0] = f / aspect
	m[5] = f
	m[10] = (near + far) * span
	m[11] = -1
	m[14] = 2 * near * far * span
	return Matrix4{M: m}
}
func Matrix4Orthographic(left, right, bottom, top, near, far float64) Matrix4 {
	m := make([]float64, 16)
	m[0] = 2 / (right - left)
	m[5] = 2 / (top - bottom)
	m[10] = -2 / (far - near)
	m[12] = -(right + left) / (right - left)
	m[13] = -(top + bottom) / (top - bottom)
	m[14] = -(far + near) / (far - near)
	m[15] = 1
	return Matrix4{M: m}
}
func (m Matrix4) at(col, row int) float64 {
	index := col*4 + row
	if index < 0 || index >= len(m.M) {
		return 0
	}
	return m.M[index]
}
func (m Matrix4) Multiply(other Matrix4) Matrix4 {
	out := make([]float64, 16)
	for col := 0; col < 4; col++ {
		for row := 0; row < 4; row++ {
			for k := 0; k < 4; k++ {
				out[col*4+row] += m.at(k, row) * other.at(col, k)
			}
		}
	}
	return Matrix4{M: out}
}
func (m Matrix4) Transform(value Vector4) Vector4 {
	return Vector4{
		X: m.at(0, 0)*value.X + m.at(1, 0)*value.Y + m.at(2, 0)*value.Z + m.at(3, 0)*value.W,
		Y: m.at(0, 1)*value.X + m.at(1, 1)*value.Y + m.at(2, 1)*value.Z + m.at(3, 1)*value.W,
		Z: m.at(0, 2)*value.X + m.at(1, 2)*value.Y + m.at(2, 2)*value.Z + m.at(3, 2)*value.W,
		W: m.at(0, 3)*value.X + m.at(1, 3)*value.Y + m.at(2, 3)*value.Z + m.at(3, 3)*value.W,
	}
}
func (m Matrix4) TransformPoint(value Vector3) Vector3 {
	clip := m.Transform(Vector4{X: value.X, Y: value.Y, Z: value.Z, W: 1})
	if math.Abs(clip.W) < 1e-12 {
		return Vector3{X: clip.X, Y: clip.Y, Z: clip.Z}
	}
	return Vector3{X: clip.X / clip.W, Y: clip.Y / clip.W, Z: clip.Z / clip.W}
}
func Matrix4TransformPoint(matrix Matrix4, value Vector3) Vector3 { return matrix.TransformPoint(value) }
func (m Matrix4) Transpose() Matrix4 {
	out := make([]float64, 16)
	for col := 0; col < 4; col++ {
		for row := 0; row < 4; row++ {
			out[col*4+row] = m.at(row, col)
		}
	}
	return Matrix4{M: out}
}
func (m Matrix4) Determinant() float64 {
	minor := func(row, col int) float64 {
		values := make([]float64, 0, 9)
		for r := 0; r < 4; r++ {
			if r == row {
				continue
			}
			for c := 0; c < 4; c++ {
				if c == col {
					continue
				}
				values = append(values, m.at(c, r))
			}
		}
		return values[0]*(values[4]*values[8]-values[5]*values[7]) -
			values[1]*(values[3]*values[8]-values[5]*values[6]) +
			values[2]*(values[3]*values[7]-values[4]*values[6])
	}
	det := 0.0
	for col := 0; col < 4; col++ {
		sign := 1.0
		if col%2 != 0 {
			sign = -1.0
		}
		det += sign * m.at(col, 0) * minor(0, col)
	}
	return det
}`
  );
}
