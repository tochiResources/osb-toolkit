package shared

import (
	"fmt"
	"math"
	"sort"
	"strings"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// Synthetic beatmap, lyric glyph metrics and particle presets for the
// pipeline. The beatmap supplies the timing point and the hit objects that
// the follow and highlight effects react to; the bitmap sizes match the
// mapset assets.

var angelicFollowWindows = [][2]float64{
	{75431, 77022},
	{79976, 80772},
	{82704, 84181},
	{86795, 88045},
	{91795, 92590},
	{92704, 93499},
	{93613, 94408},
	{94522, 95317},
	{95431, 96795},
	{106340, 107135},
	{107249, 108044},
	{108158, 108953},
	{109067, 109862},
	{109976, 111340},
	{262704, 284522},
	{284522, 285885},
	{285885, 291795},
}

var angelicFollowCounts = []int{8, 4, 8, 6, 6, 5, 6, 4, 8, 10, 5, 6, 5, 4, 138, 3, 18}

var angelicHighlightWindows = [][2]float64{
	{233613, 236795},
	{237249, 240431},
	{240886, 244067},
	{244522, 247931},
	{248158, 251340},
	{251795, 254976},
	{255431, 258613},
	{259067, 262476},
}

var angelicHighlightIterations = []int{67, 67, 67, 67, 67, 67, 67, 65}

func jsRound(value float64) float64 {
	return math.Floor(value + 0.5)
}

func syntheticBeatmap() string {
	lines := []string{
		"osu file format v14",
		"",
		"[General]",
		"AudioFilename: audio.ogg",
		"Mode: 0",
		"StackLeniency: 0.1",
		"",
		"[Metadata]",
		"Title:Angelic layer (Kurubukko Remix)",
		"Artist:SHIKI",
		"Creator:Lince Cosmico",
		"Version:Astral Voyager",
		"BeatmapSetID:2301567",
		"",
		"[Difficulty]",
		"CircleSize:4",
		"OverallDifficulty:8.4",
		"ApproachRate:9",
		"SliderMultiplier:1.6",
		"SliderTickRate:1",
		"",
		"[TimingPoints]",
		"482,454.545454545455,4,2,1,30,1,0",
		"",
		"[HitObjects]",
	}
	first := true
	type hitLine struct {
		time float64
		line string
	}
	hits := make([]hitLine, 0)
	addHit := func(x, y, time float64, circle bool, length float64) {
		cx := int64(jsRound(x))
		cy := int64(jsRound(y))
		if circle {
			hits = append(hits, hitLine{
				time: time,
				line: fmt.Sprintf("%d,%d,%d,1,0,0:0:0:0:", cx, cy, int64(jsRound(time))),
			})
			return
		}
		ex := int64(jsRound(x + length))
		hits = append(hits, hitLine{
			time: time,
			line: fmt.Sprintf("%d,%d,%d,2,0,L|%d:%d,1,%s,0|0,2:0|0,0:0:0:",
				cx, cy, int64(jsRound(time)), ex, cy, fmt.Sprintf("%.6f", length)),
		})
	}
	for windowIndex, window := range angelicFollowWindows {
		start, end := window[0], window[1]
		count := angelicFollowCounts[windowIndex]
		span := end - start - 12
		for index := 0; index < count; index++ {
			denominator := count
			if denominator < 1 {
				denominator = 1
			}
			time := start + 6 + (span * float64(index) / float64(denominator))
			x := 80 + float64((index*37+windowIndex*23)%440)
			y := 80 + float64((index*29+windowIndex*17)%300)
			addHit(x, y, time, first, 8)
			first = false
		}
	}
	for windowIndex, window := range angelicHighlightWindows {
		start := window[0]
		iterations := angelicHighlightIterations[windowIndex]
		timestep := angelicBeat / 16
		duration := 5 + float64(iterations-1)*timestep + timestep/2
		pixelLength := (duration * 1.6 * 100) / angelicBeat
		addHit(120+float64(windowIndex*20), 140+float64(windowIndex*24), start+100, false, pixelLength)
	}
	sort.SliceStable(hits, func(i, j int) bool {
		return hits[i].time < hits[j].time
	})
	for _, hit := range hits {
		lines = append(lines, hit.line)
	}
	return strings.Join(lines, "\n") + "\n"
}

type glyphMetric struct {
	Path    string
	Advance float64
	OffsetY float64
}

func glyphMetrics() map[string]glyphMetric {
	entries := []struct {
		character string
		advance   float64
		offsetY   float64
	}{
		{"b", 45, 16},
		{"e", 42, 33},
		{"a", 39, 33},
		{"t", 31, 20},
		{"m", 55, 33},
		{"p", 45, 33},
		{":", 15, 35},
		{"l", 17, 16},
		{"i", 13, 16},
		{"n", 44, 33},
		{"c", 41, 33},
		{"o", 44, 33},
		{"s", 37, 33},
		{"r", 29, 33},
		{"y", 39, 20},
		{"d", 45, 16},
		{"h", 44, 16},
		{"u", 44, 33},
		{"z", 37, 33},
		{"k", 39, 16},
	}
	metrics := make(map[string]glyphMetric, len(entries))
	for _, entry := range entries {
		hex := fmt.Sprintf("%04x", []rune(entry.character)[0])
		metrics[entry.character] = glyphMetric{
			Path:    "sb/lyrics/" + hex + ".png",
			Advance: entry.advance,
			OffsetY: entry.offsetY,
		}
	}
	return metrics
}

type particleOptions struct {
	Path          string
	Origin        osb.OsbOrigin
	Scale         vec2
	Rotation      float64
	Color         osb.Color4
	ColorVariance float64
	Additive      bool
	ParticleCount int
	Lifetime      float64
	SpawnOrigin   vec2
	SpawnSpread   float64
	Angle         float64
	CutoffAtY     float64
	AngleSpread   float64
	Speed         float64
	Easing        osb.OsbEasing
	LayerName     string
	OsbLayer      osb.OsbLayer
	VaryingSpeed  bool
	Feather       bool
}

var featherAOptions = particleOptions{
	Path:          "sb/feather/feather1.png",
	Origin:        osb.OSBORIGIN_CENTRE,
	Scale:         vec2{X: 0.05, Y: 0.05},
	Rotation:      360,
	Color:         colorFeatherA,
	ColorVariance: 0.2,
	Additive:      true,
	ParticleCount: 200,
	Lifetime:      5000,
	SpawnOrigin:   vec2{X: 320, Y: 200},
	SpawnSpread:   100,
	Angle:         -20,
	CutoffAtY:     0,
	AngleSpread:   20,
	Speed:         50,
	Easing:        osb.OSBEASING_NONE,
	LayerName:     "feathers",
	OsbLayer:      osb.OSBLAYER_FOREGROUND,
	VaryingSpeed:  true,
	Feather:       true,
}

var featherBOptions = func() particleOptions {
	options := featherAOptions
	options.Color = colorFeatherB
	options.ColorVariance = 0.6
	options.Angle = -160
	return options
}()

var slowOptions = particleOptions{
	Path:          "sb/p.png",
	Origin:        osb.OSBORIGIN_CENTRE,
	Scale:         vec2{X: 0.01, Y: 0.01},
	Rotation:      0,
	Color:         colorWhite,
	ColorVariance: 0,
	Additive:      true,
	ParticleCount: 150,
	Lifetime:      10000,
	SpawnOrigin:   vec2{X: 320, Y: 480},
	SpawnSpread:   360,
	Angle:         -90,
	CutoffAtY:     300,
	AngleSpread:   60,
	Speed:         10,
	Easing:        osb.OSBEASING_NONE,
	LayerName:     "",
	OsbLayer:      osb.OSBLAYER_BACKGROUND,
}

var particleBottomOptions = func() particleOptions {
	options := slowOptions
	options.Path = "sb/p.png"
	options.Scale = vec2{X: 0.005, Y: 0.005}
	options.ParticleCount = 200
	options.Speed = 50
	options.LayerName = "particles bottom"
	options.OsbLayer = osb.OSBLAYER_BACKGROUND
	return options
}()

var particleTopOptions = func() particleOptions {
	options := particleBottomOptions
	options.Scale = vec2{X: 0.01, Y: 0.01}
	options.ParticleCount = 100
	options.LayerName = "particles top"
	options.OsbLayer = osb.OSBLAYER_OVERLAY
	return options
}()
