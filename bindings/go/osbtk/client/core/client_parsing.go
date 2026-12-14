package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Parsing is the clean high-level client.
type Parsing struct {
	api *osbtk.ParsingService
}

func NewParsing(api *osbtk.ParsingService) *Parsing {
	return &Parsing{api: api}
}

func IsParsing(value any) bool {
	_, ok := value.(*Parsing)
	return ok
}

// ExportOsu: A request to export a beatmap as `.osu` text.
//
// ctx: The request context.
// options: A request to export a beatmap as `.osu` text.
//
// returns: The serialized .osu text
func (c *Parsing) ExportOsu(ctx context.Context, options clean.ExportOsuOptions) (*osbtk.ExportOsuResult, *http.Response, error) {
	body := osbtk.NewExportOsuRequest(options.Beatmap)
	return c.api.ExportOsu(ctx).ExportOsuRequest(*body).Execute()
}

// ExportOsz: An `.osz` export request.
//
// ctx: The request context.
// options: An `.osz` export request.
//
// returns: The written archive manifest
func (c *Parsing) ExportOsz(ctx context.Context, options clean.OszExportOptions) (*osbtk.OszManifest, *http.Response, error) {
	body := osbtk.NewOszExportRequest(options.Files, options.Output)
	return c.api.ExportOsz(ctx).OszExportRequest(*body).Execute()
}

// ImportOsz: An `.osz` import request.
//
// ctx: The request context.
// options: An `.osz` import request.
//
// returns: The extracted archive manifest
func (c *Parsing) ImportOsz(ctx context.Context, options clean.OszImportOptions) (*osbtk.OszManifest, *http.Response, error) {
	body := osbtk.NewOszImportRequest(options.OutputDir, options.Path)
	return c.api.ImportOsz(ctx).OszImportRequest(*body).Execute()
}

// ParseOsb: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The storyboard summary
func (c *Parsing) ParseOsb(ctx context.Context, options clean.TextOptions) (*osbtk.ParseOsbResult, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.ParseOsb(ctx).TextRequest(*body).Execute()
}

// ParseOsu: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The parsed beatmap
func (c *Parsing) ParseOsu(ctx context.Context, options clean.TextOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.ParseOsu(ctx).TextRequest(*body).Execute()
}

// ParseOsuFile: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The parsed beatmap
func (c *Parsing) ParseOsuFile(ctx context.Context, options clean.PathOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.ParseOsuFile(ctx).PathRequest(*body).Execute()
}

// Simplify: A Douglas-Peucker simplification request.
//
// ctx: The request context.
// options: A Douglas-Peucker simplification request.
//
// returns: The simplified polyline
func (c *Parsing) Simplify(ctx context.Context, options clean.SimplifyOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewSimplifyRequest(options.Points, options.Tolerance)
	return c.api.Simplify(ctx).SimplifyRequest(*body).Execute()
}
