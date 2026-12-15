//go:build ignore

// Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.
//
// Run from examples/go:
//   go run ./runtime/beatmaps.go

package main

import (
	"context"
	"path/filepath"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	root := shared.CreateTempRoot("runtime-beatmaps")
	defer shared.RemoveDirAll(root)
	osuPath := filepath.Join(root, "map.osu")
	if err := shared.WriteText(osuPath, shared.OSU); err != nil {
		panic(err)
	}

	err := clientkit.CreateStoryboard(func(sb *clientkit.OsbRuntime) error {

		client, err := clientkit.New()
		if err != nil {
			panic(err)
		}

		loaded, _, err := sb.Generator.LoadBeatmap(ctx, options.TextOptions{Text: shared.OSU})
		if err != nil {
			panic(err)
		}
		loadedFile := shared.Attempt("Generator.loadBeatmapFile", func() (*osbtk.LoadBeatmapResult, error) {
			value, _, err := sb.Generator.LoadBeatmapFile(ctx, options.PathOptions{Path: osuPath})
			return value, err
		})
		beatmapCount, _, err := sb.Generator.BeatmapCount(ctx)
		if err != nil {
			panic(err)
		}
		beatmaps, _, err := sb.Generator.Beatmaps(ctx)
		if err != nil {
			panic(err)
		}
		selected, _, err := sb.Generator.SelectBeatmap(ctx, options.BeatmapNameOptions{Name: "Normal"})
		if err != nil {
			panic(err)
		}
		beatmap, _, err := sb.Generator.GetBeatmap(ctx, options.BeatmapNameOptions{Name: "Normal"})
		if err != nil {
			panic(err)
		}
		activeBeatmap, _, err := sb.Generator.Beatmap(ctx)
		if err != nil {
			panic(err)
		}
		hitObjects, _, err := sb.Generator.HitObjects(ctx)
		if err != nil {
			panic(err)
		}
		controlPoints, _, err := sb.Generator.ControlPoints(ctx)
		if err != nil {
			panic(err)
		}
		timingPoints, _, err := sb.Generator.TimingPoints(ctx)
		if err != nil {
			panic(err)
		}
		timingTicks, _, err := sb.Generator.TimingTicks(ctx, options.TimingTickSpanOptions{
			StartTime: 0, EndTime: 2000, SnapDivisor: 4,
		})
		if err != nil {
			panic(err)
		}
		timingPointAt, _, err := sb.Generator.TimingPointAt(ctx, options.TimeOptions{Time: 1000})
		if err != nil {
			panic(err)
		}
		controlPointAt, _, err := sb.Generator.ControlPointAt(ctx, options.TimeOptions{Time: 1000})
		if err != nil {
			panic(err)
		}

		beatmapInfo, _, err := client.Beatmap.Info(ctx, options.BeatmapValueOptions{Beatmap: *beatmap})
		if err != nil {
			panic(err)
		}
		beatmapDifficulty, _, err := client.Beatmap.DifficultyRange(ctx, options.DifficultyRangeOptions{
			Difficulty: 5, Max: 10, Mid: 6, Min: 4,
		})
		if err != nil {
			panic(err)
		}
		bpmAt, _, err := client.Beatmap.BpmAt(ctx, options.BeatmapTimeOptions{Beatmap: *beatmap, Time: 1000})
		if err != nil {
			panic(err)
		}
		beatDurationAt, _, err := client.Beatmap.BeatDurationAt(ctx, options.BeatmapTimeOptions{
			Beatmap: *beatmap, Time: 1000,
		})
		if err != nil {
			panic(err)
		}
		beatmapControlPoint, _, err := client.Beatmap.ControlPointAt(ctx, options.BeatmapTimeOptions{
			Beatmap: *beatmap, Time: 1000,
		})
		if err != nil {
			panic(err)
		}
		beatmapControlPoints, _, err := client.Beatmap.ControlPoints(ctx, options.BeatmapValueOptions{Beatmap: *beatmap})
		if err != nil {
			panic(err)
		}
		beatmapTimingPoint, _, err := client.Beatmap.TimingPointAt(ctx, options.BeatmapTimeOptions{
			Beatmap: *beatmap, Time: 1000,
		})
		if err != nil {
			panic(err)
		}
		beatmapTimingPoints, _, err := client.Beatmap.TimingPoints(ctx, options.BeatmapValueOptions{Beatmap: *beatmap})
		if err != nil {
			panic(err)
		}
		beatmapHitObjects, _, err := client.Beatmap.HitObjects(ctx, options.BeatmapValueOptions{Beatmap: *beatmap})
		if err != nil {
			panic(err)
		}
		beatmapHitObjectCount, _, err := client.Beatmap.HitObjectCount(ctx, options.BeatmapValueOptions{Beatmap: *beatmap})
		if err != nil {
			panic(err)
		}
		beatmapTicks, _, err := client.Beatmap.TimingTicks(ctx, options.TimingTickOptions{
			Beatmap: *beatmap, StartTime: 0, EndTime: 1000, SnapDivisor: 4,
		})
		if err != nil {
			panic(err)
		}

		controlPoint := beatmap.TimingPoints[0]
		cpBpm, _, err := client.ControlPoint.Bpm(ctx, options.ControlPointValueOptions{ControlPoint: controlPoint})
		if err != nil {
			panic(err)
		}
		cpInherited, _, err := client.ControlPoint.IsInherited(ctx, options.ControlPointValueOptions{
			ControlPoint: controlPoint,
		})
		if err != nil {
			panic(err)
		}

		var cpTime any
		if beatmapControlPoint.ControlPoint.IsSet() && beatmapControlPoint.ControlPoint.Get() != nil {
			cpTime = beatmapControlPoint.ControlPoint.Get().Time
		}

		shared.Print(map[string]any{
			"loaded":            loaded.HitObjects,
			"loadedFile":        loadedFile,
			"beatmapCount":      beatmapCount,
			"beatmaps":          beatmaps.Count,
			"selected":          selected,
			"title":             beatmapInfo.Title,
			"active":            activeBeatmap.Version,
			"hitObjects":        len(hitObjects.HitObjects),
			"controlPoints":     len(controlPoints.ControlPoints),
			"timingPoints":      len(timingPoints.TimingPoints),
			"timingTicks":       len(timingTicks.Ticks),
			"timingPointAt":     timingPointAt.Time,
			"controlPointAt":    controlPointAt.Time,
			"difficulty":        beatmapDifficulty,
			"bpmAt":             bpmAt,
			"beatDurationAt":    beatDurationAt,
			"cp":                cpTime,
			"cpCount":           len(beatmapControlPoints.ControlPoints),
			"timingPoint":       beatmapTimingPoint.Time,
			"timingPointCount":  len(beatmapTimingPoints.TimingPoints),
			"beatmapHitObjects": len(beatmapHitObjects.HitObjects),
			"hitObjectCount":    beatmapHitObjectCount,
			"ticks":             len(beatmapTicks.Ticks),
			"cpBpm":             cpBpm,
			"cpInherited":       cpInherited,
		})
		return nil
	})
	if err != nil {
		panic(err)
	}
}
