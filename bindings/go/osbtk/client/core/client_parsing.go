package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Parsing is the OsbClient high-level client.
type Parsing struct {
	api *osbtk.ParsingService
}

// NewParsing creates a Parsing OsbClient.
func NewParsing(api *osbtk.ParsingService) *Parsing {
	return &Parsing{api: api}
}

// IsParsing reports whether `value` is a `*Parsing` client.
func IsParsing(value any) bool {
	_, ok := value.(*Parsing)
	return ok
}

// ExportOsu: Serialize a beatmap model back to .osu text.
//
// ctx: The request context.
// options: A request to export a beatmap as `.osu` text.
//
// returns: The serialized .osu text
func (c *Parsing) ExportOsu(ctx context.Context, options osbClient.ExportOsuOptions) (*osbtk.ExportOsuResult, *http.Response, error) {
	body := osbtk.NewExportOsuRequest(options.Beatmap)
	return c.api.ExportOsu(ctx).ExportOsuRequest(*body).Execute()
}

// ExportOsz: Pack the listed files into an .osz archive and return its manifest.
//
// ctx: The request context.
// options: An `.osz` export request.
//
// returns: The written archive manifest
func (c *Parsing) ExportOsz(ctx context.Context, options osbClient.OszExportOptions) (*osbtk.OszManifest, *http.Response, error) {
	body := osbtk.NewOszExportRequest(options.Files, options.Output)
	return c.api.ExportOsz(ctx).OszExportRequest(*body).Execute()
}

// ImportOsz: Extract an .osz archive into a directory and return its manifest.
//
// ctx: The request context.
// options: An `.osz` import request.
//
// returns: The extracted archive manifest
func (c *Parsing) ImportOsz(ctx context.Context, options osbClient.OszImportOptions) (*osbtk.OszManifest, *http.Response, error) {
	body := osbtk.NewOszImportRequest(options.OutputDir, options.Path)
	return c.api.ImportOsz(ctx).OszImportRequest(*body).Execute()
}

// ParseOsb: Parse .osb storyboard text into a sprite-count summary.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The storyboard summary
func (c *Parsing) ParseOsb(ctx context.Context, options osbClient.TextOptions) (*osbtk.ParseOsbResult, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.ParseOsb(ctx).TextRequest(*body).Execute()
}

// ParseOsu: Parse .osu beatmap text into the typed beatmap model.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The parsed beatmap
func (c *Parsing) ParseOsu(ctx context.Context, options osbClient.TextOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.ParseOsu(ctx).TextRequest(*body).Execute()
}

// ParseOsuFile: Parse a .osu beatmap file into the typed beatmap model.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The parsed beatmap
func (c *Parsing) ParseOsuFile(ctx context.Context, options osbClient.PathOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.ParseOsuFile(ctx).PathRequest(*body).Execute()
}

// Simplify: Simplify a polyline with Douglas-Peucker tolerance.
//
// ctx: The request context.
// options: A Douglas-Peucker simplification request.
//
// returns: The simplified polyline
func (c *Parsing) Simplify(ctx context.Context, options osbClient.SimplifyOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewSimplifyRequest(options.Points, options.Tolerance)
	return c.api.Simplify(ctx).SimplifyRequest(*body).Execute()
}
