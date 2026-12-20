package shared

import (
	"math"
	"sort"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// Shared constants, deterministic RNG, channels and geometry for the
// Angelic Layer storyboard pipeline.

const (
	angelicWidth         = 854.0
	angelicHeight        = 480.0
	angelicBeat          = 454.545454545455
	angelicIntBeat       = 454.0
	angelicAudioDuration = 321000.0
)

var (
	colorWhite        = osb.Color4{R: 1, G: 1, B: 1, A: 1}
	colorBlack        = osb.Color4{R: 0, G: 0, B: 0, A: 1}
	colorAntiqueWhite = osb.Color4{R: 250.0 / 255.0, G: 235.0 / 255.0, B: 215.0 / 255.0, A: 1}
	colorSmoke        = osb.Color4{R: 0.5266665, G: 0.8390663, B: 1, A: 1}
	colorBeige        = osb.Color4{R: 0.9137547, G: 0.9137547, B: 0.9137547, A: 1}
	colorFeather1     = osb.Color4{R: 0.21321559, G: 0.2646741, B: 0.28693986, A: 1}
	colorRoyalBlue    = osb.Color4{R: 0.2549, G: 0.4118, B: 0.8824, A: 1}
	colorFeatherA     = osb.Color4{R: 0.7372549, G: 0.9333334, B: 1, A: 0.1}
	colorFeatherB     = osb.Color4{R: 0.7399999, G: 0.93500006, B: 1, A: 0.10333328}
	colorLyricsMin    = osb.Color4{R: 1, G: 1, B: 1, A: 1}
	colorLyricsMax    = osb.Color4{R: 120.0 / 255.0, G: 120.0 / 255.0, B: 120.0 / 255.0, A: 1}
)

type bitmapSize struct {
	Width  float64
	Height float64
}

var angelicBitmaps = map[string]bitmapSize{
	"sb/p.png":                {Width: 530, Height: 534},
	"sb/feather/feather1.png": {Width: 365, Height: 1021},
	"sb/feather/feather2.png": {Width: 137, Height: 397},
	"sb/feather/feather3.png": {Width: 105, Height: 329},
}

type vec2 struct {
	X float64
	Y float64
}

func deg(value float64) float64 {
	return (value * math.Pi) / 180
}

func rgba(color osb.Color4) []float64 {
	return []float64{color.R, color.G, color.B, color.A}
}

func clamp(value, min, max float64) float64 {
	return math.Min(max, math.Max(min, value))
}

func lerp(a, b, t float64) float64 {
	return a + (b-a)*t
}

// angelicRng is a deterministic 32-bit seeded RNG matching .NET's legacy
// System.Random.
type angelicRng struct {
	seedArray [56]int32
	inext     int32
	inextp    int32
}

func newAngelicRng(seed int) *angelicRng {
	rng := &angelicRng{inext: 0, inextp: 21}
	seedValue := int64(int32(seed))
	subtraction := seedValue
	if seedValue == -2147483648 {
		subtraction = 2147483647
	} else if subtraction < 0 {
		subtraction = -subtraction
	}
	mj := int64(161803398) - subtraction
	rng.seedArray[55] = int32(mj)
	mk := int64(1)
	for i := 1; i < 55; i++ {
		index := (21 * i) % 55
		rng.seedArray[index] = int32(mk)
		mk = mj - mk
		if mk < 0 {
			mk += 2147483647
		}
		mj = int64(rng.seedArray[index])
	}
	for k := 1; k < 5; k++ {
		for i := 1; i < 56; i++ {
			rng.seedArray[i] = rng.seedArray[i] - rng.seedArray[1+((i+30)%55)]
			if rng.seedArray[i] < 0 {
				rng.seedArray[i] = rng.seedArray[i] + 2147483647
			}
		}
	}
	return rng
}

func (r *angelicRng) sample() float64 {
	r.inext = r.inext + 1
	if r.inext >= 56 {
		r.inext = 1
	}
	r.inextp = r.inextp + 1
	if r.inextp >= 56 {
		r.inextp = 1
	}
	value := r.seedArray[r.inext] - r.seedArray[r.inextp]
	if value == 2147483647 {
		value--
	}
	if value < 0 {
		value += 2147483647
	}
	r.seedArray[r.inext] = value
	return float64(value) * (1.0 / 2147483647.0)
}

func (r *angelicRng) rangeFloat(min, max float64) float64 {
	return min + r.sample()*(max-min)
}

func (r *angelicRng) int(min, max int) int {
	if max <= min {
		return min
	}
	return int(math.Trunc(r.sample()*float64(max-min))) + min
}

func (r *angelicRng) float(min, max float64) float64 {
	return float64(float32(min + r.sample()*(max-min)))
}

var angelicRandom = newAngelicRng(0)

func seedAngelicRng(seed int) {
	angelicRandom = newAngelicRng(seed)
}

func rnd(min, max float64) float64 {
	return angelicRandom.rangeFloat(min, max)
}

func rndf(min, max float64) float64 {
	return angelicRandom.float(min, max)
}

func ri(min, max int) int {
	return angelicRandom.int(min, max)
}

type channelEntry[T any] struct {
	Time  float64
	Value T
}

// channel is a keyframed channel with linear interpolation; missing times use
// the fallback.
type channel[T any] struct {
	fallback    T
	values      map[float64]T
	interpolate func(a, b T, t float64) T
}

func newAngelicChannel[T any](fallback T, interpolate func(a, b T, t float64) T) *channel[T] {
	return &channel[T]{
		fallback:    fallback,
		values:      map[float64]T{},
		interpolate: interpolate,
	}
}

func lerpScalar(a, b, t float64) float64 {
	return lerp(a, b, t)
}

func lerpVector(a, b []float64, t float64) []float64 {
	out := make([]float64, len(a))
	for index := range a {
		out[index] = lerp(a[index], b[index], t)
	}
	return out
}

func newScalarChannel(fallback float64) *channel[float64] {
	return newAngelicChannel(fallback, lerpScalar)
}

func newVectorChannel(fallback []float64) *channel[[]float64] {
	return newAngelicChannel(fallback, lerpVector)
}

func (c *channel[T]) add(time float64, value T) {
	c.values[time] = value
}

func (c *channel[T]) size() int {
	return len(c.values)
}

func (c *channel[T]) entries() []channelEntry[T] {
	keys := make([]float64, 0, len(c.values))
	for key := range c.values {
		keys = append(keys, key)
	}
	sort.Float64s(keys)
	out := make([]channelEntry[T], len(keys))
	for index, key := range keys {
		out[index] = channelEntry[T]{Time: key, Value: c.values[key]}
	}
	return out
}

func (c *channel[T]) valueAt(time float64) T {
	if len(c.values) == 0 {
		return c.fallback
	}
	keys := c.entries()
	if time <= keys[0].Time {
		return keys[0].Value
	}
	if time >= keys[len(keys)-1].Time {
		return keys[len(keys)-1].Value
	}
	for index := 0; index < len(keys)-1; index++ {
		t0, v0 := keys[index].Time, keys[index].Value
		t1, v1 := keys[index+1].Time, keys[index+1].Value
		if time <= t1 {
			t := 0.0
			if t1 != t0 {
				t = (time - t0) / (t1 - t0)
			}
			return c.interpolate(v0, v1, t)
		}
	}
	return keys[len(keys)-1].Value
}

type channel3 struct {
	X *channel[float64]
	Y *channel[float64]
	Z *channel[float64]
}

func newChannel3() *channel3 {
	return &channel3{
		X: newScalarChannel(0),
		Y: newScalarChannel(0),
		Z: newScalarChannel(0),
	}
}

func positionKeys(position *channel3) []osb.Keyframe3 {
	timeSet := map[float64]struct{}{}
	for _, item := range position.X.entries() {
		timeSet[item.Time] = struct{}{}
	}
	for _, item := range position.Y.entries() {
		timeSet[item.Time] = struct{}{}
	}
	for _, item := range position.Z.entries() {
		timeSet[item.Time] = struct{}{}
	}
	times := make([]float64, 0, len(timeSet))
	for time := range timeSet {
		times = append(times, time)
	}
	sort.Float64s(times)
	keys := make([]osb.Keyframe3, len(times))
	for index, time := range times {
		keys[index] = osb.Keyframe3{
			Time:  time,
			Value: []float64{position.X.valueAt(time), position.Y.valueAt(time), position.Z.valueAt(time)},
		}
	}
	return keys
}

func vector2Keys(c *channel[[]float64]) []osb.Keyframe2 {
	entries := c.entries()
	keys := make([]osb.Keyframe2, len(entries))
	for index, entry := range entries {
		keys[index] = osb.Keyframe2{Time: entry.Time, Value: append([]float64(nil), entry.Value...)}
	}
	return keys
}

func scalarKeys(c *channel[float64]) []osb.Keyframe1 {
	entries := c.entries()
	keys := make([]osb.Keyframe1, len(entries))
	for index, entry := range entries {
		keys[index] = osb.Keyframe1{Time: entry.Time, Value: entry.Value}
	}
	return keys
}

func colorKeys(c *channel[[]float64]) []osb.Keyframe4 {
	entries := c.entries()
	keys := make([]osb.Keyframe4, len(entries))
	for index, entry := range entries {
		keys[index] = osb.Keyframe4{Time: entry.Time, Value: append([]float64(nil), entry.Value...)}
	}
	return keys
}

func vector3Keys(c *channel[[]float64]) []osb.Keyframe3 {
	entries := c.entries()
	keys := make([]osb.Keyframe3, len(entries))
	for index, entry := range entries {
		keys[index] = osb.Keyframe3{Time: entry.Time, Value: append([]float64(nil), entry.Value...)}
	}
	return keys
}

// setHelperScalar adds a short keyed impulse (with optional hold/reset), as
// the 3D effects use.
func setHelperScalar(c *channel[float64], time, duration, value, resetDuration float64, holdReset bool) {
	delay := duration
	if delay < 10 {
		delay = 10
	}
	previous := c.valueAt(time)
	if c.size() > 0 {
		c.add(time, previous)
	}
	c.add(time+8+delay, value)
	if resetDuration > 0 && holdReset {
		c.add(time+8+delay+resetDuration, value)
	}
	if resetDuration > 0 {
		extra := 0.0
		if holdReset {
			extra = 10
		}
		c.add(time+8+delay+resetDuration+extra, previous)
	}
}

// setHelperVector adds a short keyed impulse (with optional hold/reset), as
// the 3D effects use.
func setHelperVector(c *channel[[]float64], time, duration float64, value []float64, resetDuration float64, holdReset bool) {
	delay := duration
	if delay < 10 {
		delay = 10
	}
	previous := c.valueAt(time)
	if c.size() > 0 {
		c.add(time, append([]float64(nil), previous...))
	}
	c.add(time+8+delay, append([]float64(nil), value...))
	if resetDuration > 0 && holdReset {
		c.add(time+8+delay+resetDuration, append([]float64(nil), value...))
	}
	if resetDuration > 0 {
		extra := 0.0
		if holdReset {
			extra = 10
		}
		c.add(time+8+delay+resetDuration+extra, append([]float64(nil), previous...))
	}
}

func rgbToHsl(color osb.Color4) (float64, float64, float64, float64) {
	maxValue := math.Max(color.R, math.Max(color.G, color.B))
	minValue := math.Min(color.R, math.Min(color.G, color.B))
	l := (maxValue + minValue) / 2
	if maxValue == minValue {
		return 0, 0, l, color.A
	}
	d := maxValue - minValue
	s := d / (maxValue + minValue)
	if l > 0.5 {
		s = d / (2 - maxValue - minValue)
	}
	h := 0.0
	if maxValue == color.R {
		h = (color.G - color.B) / d
		if color.G < color.B {
			h += 6
		}
	} else if maxValue == color.G {
		h = (color.B-color.R)/d + 2
	} else {
		h = (color.R-color.G)/d + 4
	}
	return h / 6, s, l, color.A
}

func hslToRgb(h, s, l, a float64) osb.Color4 {
	if s == 0 {
		return osb.Color4{R: l, G: l, B: l, A: a}
	}
	hue := func(p, q, t float64) float64 {
		value := t
		if value < 0 {
			value += 1
		}
		if value > 1 {
			value -= 1
		}
		if value < 1.0/6.0 {
			return p + (q-p)*6*value
		}
		if value < 1.0/2.0 {
			return q
		}
		if value < 2.0/3.0 {
			return p + (q-p)*(2.0/3.0-value)*6
		}
		return p
	}
	q := l * (1 + s)
	if l >= 0.5 {
		q = l + s - l*s
	}
	p := 2*l - q
	return osb.Color4{
		R: hue(p, q, h+1.0/3.0),
		G: hue(p, q, h),
		B: hue(p, q, h-1.0/3.0),
		A: a,
	}
}

func originVector(origin osb.OsbOrigin, w, h float64) vec2 {
	switch origin {
	case osb.OSBORIGIN_TOP_LEFT:
		return vec2{0, 0}
	case osb.OSBORIGIN_TOP_CENTRE:
		return vec2{-w / 2, 0}
	case osb.OSBORIGIN_TOP_RIGHT:
		return vec2{-w, 0}
	case osb.OSBORIGIN_CENTRE_LEFT:
		return vec2{0, -h / 2}
	case osb.OSBORIGIN_CENTRE:
		return vec2{-w / 2, -h / 2}
	case osb.OSBORIGIN_CENTRE_RIGHT:
		return vec2{-w, -h / 2}
	case osb.OSBORIGIN_BOTTOM_LEFT:
		return vec2{0, -h}
	case osb.OSBORIGIN_BOTTOM_CENTRE:
		return vec2{-w / 2, -h}
	case osb.OSBORIGIN_BOTTOM_RIGHT:
		return vec2{-w, -h}
	default:
		return vec2{0, 0}
	}
}

// The widescreen storyboard bounds used by the particle visibility checks.
const (
	screenLeft   = -106.6667
	screenRight  = 746.6666
	screenTop    = 0.0
	screenBottom = 480.0
)

var (
	screenCenter = vec2{X: (screenLeft + screenRight) / 2, Y: (screenTop + screenBottom) / 2}
	screenHalf   = vec2{X: (screenRight - screenLeft) / 2, Y: (screenBottom - screenTop) / 2}
)

// inScreenBounds reports whether a moving sprite's oriented box ever
// intersects the screen bounds.
func inScreenBounds(
	size bitmapSize,
	start, end vec2,
	rotation float64,
	scale vec2,
	origin osb.OsbOrigin,
	duration float64,
) bool {
	w := size.Width * scale.X
	h := size.Height * scale.Y
	offset := originVector(origin, w, h)
	cosValue := math.Abs(math.Cos(rotation))
	sinValue := math.Abs(math.Sin(rotation))
	halfW := w / 2
	halfH := h / 2
	for t := 0.0; t < duration; t += 200 {
		progress := 0.0
		if duration != 0 {
			progress = t / duration
		}
		cx := lerp(start.X, end.X, progress) + offset.X + w/2
		cy := lerp(start.Y, end.Y, progress) + offset.Y + h/2
		dx := cx - screenCenter.X
		dy := cy - screenCenter.Y
		if math.Abs(dx) > halfW*cosValue+halfH*sinValue+screenHalf.X {
			continue
		}
		if math.Abs(dy) > halfW*sinValue+halfH*cosValue+screenHalf.Y {
			continue
		}
		if math.Abs(dx*cosValue+dy*sinValue) > screenHalf.X*cosValue+screenHalf.Y*sinValue+halfW {
			continue
		}
		if math.Abs(-dx*sinValue+dy*cosValue) > screenHalf.X*sinValue+screenHalf.Y*cosValue+halfH {
			continue
		}
		return true
	}
	return false
}
