//go:build ignore

// Benchmark: per-call transport cost and four storyboard-sized native operations.
//
// Times Engine.Version (the smallest call: what crossing into the native
// library and decoding the result costs) and Parsing.ParseOsb,
// Diagnostics.DiagnoseOsb, Optimize.OptimizeOsb and the export (the parsed
// Storyboard model back to `.osb` text with IO.ExportStoryboard, then written
// to a file) on one storyboard: the `.osb` file at OSBTK_BENCH_OSB, or a generated one of
// OSBTK_BENCH_SPRITES sprites
// (default 4,000) with OSBTK_BENCH_COMMANDS commands each (default 24).
// OSBTK_BENCH_RUNS (default 7), OSBTK_BENCH_WARMUPS (default 1) and
// OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing.
// OSBTK_BENCH_PIPELINE=1 builds the export model with the Angelic Layer pipeline
// instead of parsing the fixture, and OSBTK_BENCH_OPTIMIZE=1 also times the
// optimization passes. Prints one `BENCH {json}` line; `yarn bench` runs every
// SDK's benchmark over several scenarios and tabulates them.
//
// Run from examples/go:
//   go run ./benchmark/benchmark.go

package main

import (
	"context"
	"fmt"
	"math"
	"os"
	"path/filepath"
	"sort"
	"strconv"
	"strings"
	"time"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	angelic "github.com/tochiResources/osb-toolkit/examples/go/storyboard"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

var (
	runs         = setting("OSBTK_BENCH_RUNS", 7)
	warmups      = setting("OSBTK_BENCH_WARMUPS", 1)
	versionCalls = setting("OSBTK_BENCH_VERSION_CALLS", 10000)
)

func setting(name string, fallback int) int {
	if value, err := strconv.Atoi(os.Getenv(name)); err == nil {
		return value
	}

	return fallback
}

func positiveSetting(name string, fallback float64) float64 {
	if value, err := strconv.ParseFloat(os.Getenv(name), 64); err == nil && value > 0 {
		return value
	}

	return fallback
}

// storyboard is the benchmark storyboard: the OSBTK_BENCH_OSB file, or the
// generated one every SDK's benchmark builds the same way.
func storyboard() string {
	if path := os.Getenv("OSBTK_BENCH_OSB"); path != "" {
		text, err := os.ReadFile(path)
		if err != nil {
			panic(err)
		}

		return string(text)
	}

	sprites := setting("OSBTK_BENCH_SPRITES", 4000)
	commands := setting("OSBTK_BENCH_COMMANDS", 24)
	var osb strings.Builder
	osb.WriteString("[Events]\n")

	for i := 0; i < sprites; i++ {
		fmt.Fprintf(&osb, "Sprite,Foreground,Centre,\"sb/p%d.png\",320,240\n", i%50)

		for k := 0; k < commands; k++ {
			c := k / 2
			s := i*10 + c*500

			if k%2 == 0 {
				fmt.Fprintf(&osb, " F,0,%d,%d,0,1\n", s, s+500)
			} else {
				fmt.Fprintf(&osb, " M,1,%d,%d,%d,%d,%d,%d\n", s, s+500, c, c*2, c+10, c*3)
			}
		}
	}

	return osb.String()
}

// median is the median of `runs` timed runs after the warm-ups, in milliseconds.
func median(action func() error) float64 {
	for i := 0; i < warmups; i++ {
		if err := action(); err != nil {
			panic(err)
		}
	}

	times := make([]float64, runs)

	for i := range times {
		start := time.Now()

		if err := action(); err != nil {
			panic(err)
		}

		times[i] = float64(time.Since(start).Nanoseconds()) / 1e6
	}

	sort.Float64s(times)
	return times[runs/2]
}

// videoExport exports from the beatmap preview time (full length unless OSBTK_BENCH_VIDEO_SECONDS
// is set).
func videoExport(
	ctx context.Context,
	client *clientkit.Client,
	osbText string,
	resourceDir string,
	beatmap *osb.Beatmap,
) (float64, float64, float64) {
	output := filepath.Join(os.TempDir(), fmt.Sprintf("osbtk-bench-video-%d.mp4", os.Getpid()))
	width := int32(math.Max(1, math.Round(positiveSetting("OSBTK_BENCH_VIDEO_WIDTH", 320))))
	height := int32(math.Max(1, math.Round(positiveSetting("OSBTK_BENCH_VIDEO_HEIGHT", 180))))
	fps := positiveSetting("OSBTK_BENCH_VIDEO_FPS", 24)
	seconds := positiveSetting("OSBTK_BENCH_VIDEO_SECONDS", 0)
	preview := 0.0

	if beatmap != nil && beatmap.PreviewTime != nil && *beatmap.PreviewTime >= 0 {
		preview = *beatmap.PreviewTime / 1000
	}

	exportOptions := options.StoryboardVideoOptions{
		Text:        osbText,
		ResourceDir: resourceDir,
		Output:      output,
		Width:       width,
		Height:      height,
		Fps:         helpers.Ptr(fps),
		Crf:         helpers.Ptr[int32](40),
		Preset:      helpers.Ptr(osb.VIDEOPRESET_ULTRAFAST),
		Beatmap:     beatmap,
	}

	if seconds > 0 {
		exportOptions.End = helpers.Ptr(preview + seconds)
	}

	duration := 0.0

	ms := median(func() error {
		info, _, err := client.Media.ExportStoryboardVideo(ctx, exportOptions)
		if err != nil {
			return err
		}

		duration = info.Duration
		return nil
	})

	os.Remove(output)
	return ms, duration, fps
}

type optimizeProfile struct {
	id      string
	options osb.OptimizeOptions
}

func buildOptimizeOptions(set func(*osb.OptimizeOptions)) osb.OptimizeOptions {
	var optimizeOptions osb.OptimizeOptions
	set(&optimizeOptions)
	return optimizeOptions
}

func optimizeProfiles() []optimizeProfile {
	return []optimizeProfile{
		{"removeRedundant", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetRemoveRedundant(true) })},
		{"deduplicate", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetDeduplicate(true) })},
		{"mergeAdjacent", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetMergeAdjacent(true) })},
		{"deduplicateSprites", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetDeduplicateSprites(true) })},
		{"removeInvisibleSprites", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetRemoveInvisibleSprites(true) })},
		{"flattenLoops", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetFlattenLoops(true) })},
		{"flattenTriggers", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetFlattenTriggers(true) })},
		{"splitThreshold", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetSplitThreshold(1000) })},
		{"sortSprites", buildOptimizeOptions(func(o *osb.OptimizeOptions) { o.SetSortSprites(true) })},
		{"all", buildOptimizeOptions(func(o *osb.OptimizeOptions) {
			o.SetRemoveRedundant(true)
			o.SetDeduplicate(true)
			o.SetMergeAdjacent(true)
			o.SetDeduplicateSprites(true)
			o.SetRemoveInvisibleSprites(true)
			o.SetSortSprites(true)
		})},
	}
}

func optimizationProfiles(ctx context.Context, client *clientkit.Client, osbText string) string {
	bytesBefore := len(osbText)
	var builder strings.Builder
	builder.WriteByte('[')

	for index, profile := range optimizeProfiles() {
		if index > 0 {
			builder.WriteByte(',')
		}

		var result *osb.OptimizeResult

		ms := median(func() error {
			var err error

			result, _, err = client.Optimize.OptimizeOsb(ctx, options.OptimizeRequestOptions{
				Text:    osbText,
				Options: profile.options,
			})

			return err
		})

		stats := result.GetStats()

		fmt.Fprintf(
			&builder,
			"{\"id\":\"%s\",\"ms\":%.1f,\"commandsBefore\":%d,\"commandsAfter\":%d,\"bytesBefore\":%d,\"bytesAfter\":%d}",
			profile.id,
			ms,
			stats.CommandsBefore,
			stats.CommandsAfter,
			bytesBefore,
			len(result.GetOsb()),
		)
	}

	builder.WriteByte(']')
	return builder.String()
}

func ioBenchmarks(ctx context.Context, client *clientkit.Client, osbText string) string {
	nativePath := filepath.Join(os.TempDir(), fmt.Sprintf("osbtk-bench-io-%d.osb", os.Getpid()))
	osb.SetFilesystemContext("native")

	nativeWrite := median(func() error {
		_, _, err := client.IO.WriteString(ctx, options.IoWriteTextOptions{
			Path:    nativePath,
			Content: osbText,
		})

		return err
	})

	nativeRead := median(func() error {
		text, _, err := client.IO.ReadString(ctx, options.PathOptions{Path: nativePath})
		if err != nil {
			return err
		}

		if len(text) != len(osbText) {
			return fmt.Errorf("IO read length mismatch")
		}

		return nil
	})

	os.Remove(nativePath)

	memoryPath := "/osbtk-bench-io.osb"
	osb.SetFilesystemContext("memory")

	memoryWrite := median(func() error {
		_, _, err := client.IO.WriteString(ctx, options.IoWriteTextOptions{
			Path:    memoryPath,
			Content: osbText,
		})

		return err
	})

	memoryRead := median(func() error {
		text, _, err := client.IO.ReadString(ctx, options.PathOptions{Path: memoryPath})
		if err != nil {
			return err
		}

		if len(text) != len(osbText) {
			return fmt.Errorf("IO read length mismatch")
		}

		return nil
	})

	_, _ = client.IO.RemoveFile(ctx, options.PathOptions{Path: memoryPath})
	osb.SetFilesystemContext("native")

	return fmt.Sprintf(
		",\"io\":{\"native\":{\"writeMs\":%.1f,\"readMs\":%.1f},\"memory\":{\"writeMs\":%.1f,\"readMs\":%.1f}}",
		nativeWrite, nativeRead, memoryWrite, memoryRead,
	)
}

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	text := storyboard()
	var optimizeOptions osb.OptimizeOptions
	optimizeOptions.SetDeduplicate(true)
	optimizeOptions.SetRemoveRedundant(false)
	optimizeOptions.SetMergeAdjacent(false)
	optimizeOptions.SetFlattenLoops(false)
	optimizeOptions.SetFlattenTriggers(false)
	optimizeOptions.SetDeduplicateSprites(false)
	optimizeOptions.SetSortSprites(false)

	versionMs := median(func() error {
		for i := 0; i < versionCalls; i++ {
			if _, _, err := client.Engine.Version(ctx); err != nil {
				return err
			}
		}

		return nil
	})

	parseMs := median(func() error {
		_, _, err := client.Parsing.ParseOsb(ctx, options.TextRequestOptions{Text: text})
		return err
	})

	diagnoseMs := median(func() error {
		_, _, err := client.Diagnostics.DiagnoseOsb(ctx, options.TextRequestOptions{Text: text})
		return err
	})

	optimizeMs := median(func() error {
		_, _, err := client.Optimize.OptimizeOsb(ctx, options.OptimizeRequestOptions{
			Text:    text,
			Options: optimizeOptions,
		})

		return err
	})

	// The export starts from the storyboard model, the way a script that builds
	// or edits a storyboard ends: model -> .osb text -> file. The Angelic Layer
	// scenario can build that model through the pipeline instead of parsing the
	// fixture text.
	var model osb.Storyboard

	if os.Getenv("OSBTK_BENCH_PIPELINE") == "1" {
		model, err = angelic.BuildAngelicLayer(ctx, client)
		if err != nil {
			panic(err)
		}
	} else {
		parsedModel, _, parseErr := client.Parsing.ParseStoryboard(
			ctx,
			options.ParseStoryboardOptions{Text: text},
		)

		if parseErr != nil {
			panic(parseErr)
		}

		model = *parsedModel
	}

	exportPath := filepath.Join(os.TempDir(), fmt.Sprintf("osbtk-bench-%d.osb", os.Getpid()))

	exportMs := median(func() error {
		exported, _, err := client.IO.ExportStoryboard(ctx, options.ExportStoryboardOptions{
			Storyboard: model,
		})

		if err != nil {
			return err
		}

		_, _, err = client.IO.WriteString(ctx, options.IoWriteTextOptions{
			Path:    exportPath,
			Content: exported,
		})

		return err
	})

	os.Remove(exportPath)
	resourceDir := "."

	if source := os.Getenv("OSBTK_BENCH_OSB"); source != "" {
		resourceDir = filepath.Dir(source)
	}

	var beatmap *osb.Beatmap

	if beatmapPath := os.Getenv("OSBTK_BENCH_BEATMAP"); beatmapPath != "" {
		if raw, readErr := os.ReadFile(beatmapPath); readErr == nil {
			parsedBeatmap, _, parseErr := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{
				Text: string(raw),
			})

			if parseErr != nil {
				panic(parseErr)
			}

			beatmap = parsedBeatmap
		}
	}

	videoMs, videoDuration, videoFps := videoExport(ctx, client, text, resourceDir, beatmap)
	videoFrames := int(math.Max(1, math.Round(videoDuration*videoFps)))

	videoJSON := fmt.Sprintf(
		",\"videoExportMs\":%.1f,\"videoFrames\":%d,\"videoSeconds\":%.3f",
		videoMs, videoFrames, videoDuration,
	)

	optimizationJSON := ""

	if os.Getenv("OSBTK_BENCH_OPTIMIZE") == "1" {
		optimizationJSON = ",\"optimization\":" + optimizationProfiles(ctx, client, text)
	}

	ioJSON := ioBenchmarks(ctx, client, text)

	fmt.Printf(
		"BENCH {\"sdk\":\"go\",\"versionUs\":%.2f,\"parseOsbMs\":%.1f,\"diagnoseOsbMs\":%.1f,\"optimizeOsbMs\":%.1f,\"exportOsbMs\":%.1f%s%s%s}\n",
		versionMs*1000/float64(versionCalls),
		parseMs,
		diagnoseMs,
		optimizeMs,
		exportMs,
		videoJSON,
		optimizationJSON,
		ioJSON,
	)
}
