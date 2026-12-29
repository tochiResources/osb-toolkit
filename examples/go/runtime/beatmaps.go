//go:build ignore

// Runtime mapset loading, mapset context queries and the Beatmap/ControlPoint clients.
// Load a mapset folder with LoadMapset and pick a difficulty by name with
// GetBeatmap; load a single .osu file only when that one file is wanted.
//
// Run from examples/go:
//   go run ./runtime/beatmaps.go

package main

import (
	"context"
	"path/filepath"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	root := helpers.CreateTempRoot("runtime-beatmaps")
	defer helpers.RemoveDirAll(root)

	if err := helpers.WriteText(filepath.Join(root, "map.osu"), helpers.OSU); err != nil {
		panic(err)
	}

	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		// Load the whole mapset folder, then pick a difficulty by name.
		mapset, _, err := sb.LoadMapset(ctx, options.PathOptions{Path: root})
		if err != nil {
			panic(err)
		}

		mapsetVersions := make([]string, 0, len(mapset.Beatmaps))

		for _, beatmap := range mapset.Beatmaps {
			mapsetVersions = append(mapsetVersions, beatmap.Version)
		}

		beatmapCount, _, err := sb.BeatmapCount(ctx)
		if err != nil {
			panic(err)
		}

		beatmaps, _, err := sb.Beatmaps(ctx)
		if err != nil {
			panic(err)
		}

		selected, _, err := sb.SelectBeatmap(ctx, options.BeatmapNameOptions{Name: "Normal"})
		if err != nil {
			panic(err)
		}

		beatmap, _, err := sb.GetBeatmap(ctx, options.BeatmapNameOptions{Name: "Normal"})
		if err != nil {
			panic(err)
		}

		activeBeatmap, _, err := sb.Beatmap(ctx)
		if err != nil {
			panic(err)
		}

		// Read the beatmap: hit objects, control points, timing points and ticks.
		hitObjects, _, err := sb.HitObjects(ctx)
		if err != nil {
			panic(err)
		}

		controlPoints, _, err := sb.ControlPoints(ctx)
		if err != nil {
			panic(err)
		}

		timingPoints, _, err := sb.TimingPoints(ctx)
		if err != nil {
			panic(err)
		}

		timingTicks, _, err := sb.TimingTicks(ctx, options.TimingTickSpanOptions{
			StartTime: 0, EndTime: 2000, SnapDivisor: 4,
		})

		if err != nil {
			panic(err)
		}

		// Timing queries at a time: the active timing point, control point, BPM and beat length.
		timingPointAt, _, err := sb.TimingPointAt(ctx, options.TimeOptions{Time: 1000})
		if err != nil {
			panic(err)
		}

		controlPointAt, _, err := sb.ControlPointAt(ctx, options.TimeOptions{Time: 1000})
		if err != nil {
			panic(err)
		}

		beatmapInfoClient, _, err := beatmap.Info(ctx)
		if err != nil {
			panic(err)
		}

		beatmapInfo := helpers.AsModel[osb.Beatmap](beatmapInfoClient.Value())

		beatmapDifficulty, _, err := beatmap.DifficultyRange(ctx, options.DifficultyRangeOptions{
			Difficulty: 5, Max: 10, Mid: 6, Min: 4,
		})

		if err != nil {
			panic(err)
		}

		bpmAt, _, err := beatmap.BpmAt(ctx, options.BeatmapTimeOptions{Time: 1000})
		if err != nil {
			panic(err)
		}

		beatDurationAt, _, err := beatmap.BeatDurationAt(ctx, options.BeatmapTimeOptions{
			Time: 1000,
		})

		if err != nil {
			panic(err)
		}

		beatmapControlPoint, _, err := beatmap.ControlPointAt(ctx, options.BeatmapTimeOptions{
			Time: 1000,
		})

		if err != nil {
			panic(err)
		}

		beatmapControlPoints, _, err := beatmap.ControlPoints(ctx)
		if err != nil {
			panic(err)
		}

		beatmapTimingPoint, _, err := beatmap.TimingPointAt(ctx, options.BeatmapTimeOptions{
			Time: 1000,
		})

		if err != nil {
			panic(err)
		}

		beatmapTimingPoints, _, err := beatmap.TimingPoints(ctx)
		if err != nil {
			panic(err)
		}

		beatmapHitObjects, _, err := beatmap.HitObjects(ctx)
		if err != nil {
			panic(err)
		}

		beatmapHitObjectCount, _, err := beatmap.HitObjectCount(ctx)
		if err != nil {
			panic(err)
		}

		beatmapTicks, _, err := beatmap.TimingTicks(ctx, options.TimingTickOptions{
			StartTime: 0, EndTime: 1000, SnapDivisor: 4,
		})

		if err != nil {
			panic(err)
		}

		controlPoint := helpers.AsModel[osb.Beatmap](beatmap.Value()).TimingPoints[0]
		cp := osbClientRuntime.NewControlPointWithValue(controlPoint)
		defer cp.Close()
		cpBpm, _, err := cp.Bpm(ctx)
		if err != nil {
			panic(err)
		}

		cpInherited, _, err := cp.IsInherited(ctx)
		if err != nil {
			panic(err)
		}

		var cpTime any

		if beatmapControlPoint.ControlPoint.IsSet() && beatmapControlPoint.ControlPoint.Get() != nil {
			cpTime = beatmapControlPoint.ControlPoint.Get().Time
		}

		timingPointTime := helpers.AsModel[osb.ControlPoint](beatmapTimingPoint.Value()).Time

		helpers.Print(map[string]any{
			"mapset":            mapsetVersions,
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
			"timingPoint":       timingPointTime,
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
