package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// optimizeBase is the stateless generated base client for Optimize.
type optimizeBase struct{}

// api returns the generated Optimize service bound to the shared stateless native bridge.
func (c optimizeBase) api() *osb.OptimizeService {
	return osb.StatelessAPI().OptimizeAPI
}

// OptimizeOsb: Optimize .osb storyboard text and return the rewritten text with statistics.
//
// ctx: The request context.
// options: An `.osb` optimization request.
//
// returns: The optimized `.osb` text and stats
func (c optimizeBase) OptimizeOsb(ctx context.Context, options osbClient.OptimizeRequestOptions) (*osb.OptimizeResult, *http.Response, error) {
	body := osb.NewOptimizeRequest(options.Options, options.Text)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	return c.api().OptimizeOsb(ctx).OptimizeRequest(*body).Execute()
}

// OptimizeOsu: Remove duplicate or unnecessary timing points from .osu text and return statistics.
//
// ctx: The request context.
// options: An `.osu` optimization request.
//
// returns: The optimized `.osu` text and stats
func (c optimizeBase) OptimizeOsu(ctx context.Context, options osbClient.OptimizeOsuOptions) (*osb.OptimizeOsuResult, *http.Response, error) {
	body := osb.NewOptimizeOsuRequest(options.Text)
	return c.api().OptimizeOsu(ctx).OptimizeOsuRequest(*body).Execute()
}

// OptimizeStoryboard: Optimize a storyboard model and return the rewritten .osb text with statistics.
//
// ctx: The request context.
// options: A live-model optimization/export request.
//
// returns: The optimized `.osb` text and stats
func (c optimizeBase) OptimizeStoryboard(ctx context.Context, options osbClient.OptimizeStoryboardOptions) (*osb.OptimizeResult, *http.Response, error) {
	body := osb.NewOptimizeStoryboardRequest(options.Options, options.Storyboard)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	return c.api().OptimizeStoryboard(ctx).OptimizeStoryboardRequest(*body).Execute()
}

// ReduceCommands: Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
//
// ctx: The request context.
// options: `Optimize.reduceCommands`: resample and simplify an existing storyboard's commands with the generate sampling (per kind; loops and triggers kept).
//
// returns: The reduced storyboard and counts
func (c optimizeBase) ReduceCommands(ctx context.Context, options osbClient.OptimizeReduceCommandsOptions) (*osb.OptimizeReduceCommandsResult, *http.Response, error) {
	body := osb.NewOptimizeReduceCommandsRequest()
	if options.DetectLoops != nil {
		body.SetDetectLoops(*options.DetectLoops)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Storyboard != nil {
		body.SetStoryboard(*options.Storyboard)
	}
	if options.Text != nil {
		body.SetText(*options.Text)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	return c.api().ReduceCommands(ctx).OptimizeReduceCommandsRequest(*body).Execute()
}

// ReduceKeyframes: Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
//
// ctx: The request context.
// options: `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
//
// returns: The reduced keyframes
func (c optimizeBase) ReduceKeyframes(ctx context.Context, options osbClient.OptimizeReduceKeyframesOptions) (*osb.KeyframesResult, *http.Response, error) {
	body := osb.NewOptimizeReduceKeyframesRequest(options.Keyframes)
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	return c.api().ReduceKeyframes(ctx).OptimizeReduceKeyframesRequest(*body).Execute()
}

// SmoothKeyframes: Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
//
// ctx: The request context.
// options: `Optimize.smoothKeyframes`: remove jitter from a keyframe list without reducing it.
//
// returns: The smoothed keyframes
func (c optimizeBase) SmoothKeyframes(ctx context.Context, options osbClient.OptimizeSmoothKeyframesOptions) (*osb.KeyframesResult, *http.Response, error) {
	body := osb.NewOptimizeSmoothKeyframesRequest(options.Keyframes)
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	return c.api().SmoothKeyframes(ctx).OptimizeSmoothKeyframesRequest(*body).Execute()
}
