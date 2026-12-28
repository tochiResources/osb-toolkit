package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// importPlanBase is the stateless generated base client for ImportPlan.
type importPlanBase struct{}

// api returns the generated ImportPlan service bound to the shared stateless native bridge.
func (c importPlanBase) api() *osb.ImportPlanService {
	return osb.StatelessAPI().ImportPlanAPI
}

// BakeAeProject: Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
//
// ctx: The request context.
// options: `ImportPlan.fromAeProject`.
//
// returns: The storyboard and bake report
func (c importPlanBase) BakeAeProject(ctx context.Context, options osbClient.ImportPlanFromAeProjectOptions) (*osb.AeBakeResult, *http.Response, error) {
	body := osb.NewImportPlanFromAeProjectRequest()
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	if options.Generate != nil {
		body.SetGenerate(*options.Generate)
	}
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Project != nil {
		body.SetProject(*options.Project)
	}
	if options.Snapshot != nil {
		body.SetSnapshot(*options.Snapshot)
	}
	return c.api().BakeAeProject(ctx).ImportPlanFromAeProjectRequest(*body).Execute()
}

// BaseName: The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
//
// ctx: The request context.
// options: `ImportPlan.baseName`.
//
// returns: The base name
func (c importPlanBase) BaseName(ctx context.Context, options osbClient.ImportPlanBaseNameOptions) (string, *http.Response, error) {
	body := osb.NewImportPlanBaseNameRequest(options.Mapset)
	if options.Artist != nil {
		body.SetArtist(*options.Artist)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	value, resp, err := c.api().BaseName(ctx).ImportPlanBaseNameRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// Create: Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
//
// ctx: The request context.
// options: `ImportPlan.create`.
//
// returns: The import plan
func (c importPlanBase) Create(ctx context.Context, options osbClient.ImportPlanCreateOptions) (*osb.ImportPlan, *http.Response, error) {
	body := osb.NewImportPlanCreateRequest()
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Storyboard != nil {
		body.SetStoryboard(*options.Storyboard)
	}
	if options.Text != nil {
		body.SetText(*options.Text)
	}
	return c.api().Create(ctx).ImportPlanCreateRequest(*body).Execute()
}

// Estimate: Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
//
// ctx: The request context.
// options: `ImportPlan.estimate`.
//
// returns: The estimate
func (c importPlanBase) Estimate(ctx context.Context, options osbClient.ImportPlanEstimateOptions) (*osb.ImportEstimate, *http.Response, error) {
	body := osb.NewImportPlanEstimateRequest(options.Plan)
	if options.MaxLayersPerComp != nil {
		body.SetMaxLayersPerComp(*options.MaxLayersPerComp)
	}
	return c.api().Estimate(ctx).ImportPlanEstimateRequest(*body).Execute()
}

// FromAeProject: Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
//
// ctx: The request context.
// options: `ImportPlan.fromAeProject`.
//
// returns: The storyboard
func (c importPlanBase) FromAeProject(ctx context.Context, options osbClient.ImportPlanFromAeProjectOptions) (*osb.Storyboard, *http.Response, error) {
	body := osb.NewImportPlanFromAeProjectRequest()
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	if options.Generate != nil {
		body.SetGenerate(*options.Generate)
	}
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Project != nil {
		body.SetProject(*options.Project)
	}
	if options.Snapshot != nil {
		body.SetSnapshot(*options.Snapshot)
	}
	return c.api().FromAeProject(ctx).ImportPlanFromAeProjectRequest(*body).Execute()
}
