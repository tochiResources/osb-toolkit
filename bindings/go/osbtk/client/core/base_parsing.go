package core

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// parsingBase is the abstract generated base client for Parsing.
type parsingBase struct {
	api *osbtk.ParsingService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newParsingBase(api *osbtk.ParsingService, session *osbtk.ClientSession, owns bool) *parsingBase {
	return &parsingBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *parsingBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *parsingBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// ExportOsu: Serialize a beatmap model back to .osu text.
//
// ctx: The request context.
// options: A request to export a beatmap as `.osu` text.
//
// returns: The serialized .osu text
func (c *parsingBase) ExportOsu(ctx context.Context, options osbClient.ExportOsuOptions) (*osbtk.ExportOsuResult, *http.Response, error) {
	body := osbtk.NewExportOsuRequest(options.Beatmap)
	return c.api.ExportOsu(ctx).ExportOsuRequest(*body).Execute()
}

// ExportOsz: Pack the listed files into an .osz archive and return its manifest.
//
// ctx: The request context.
// options: An `.osz` export request.
//
// returns: The written archive manifest
func (c *parsingBase) ExportOsz(ctx context.Context, options osbClient.OszExportOptions) (*osbtk.OszManifest, *http.Response, error) {
	body := osbtk.NewOszExportRequest(options.Files, options.Output)
	return c.api.ExportOsz(ctx).OszExportRequest(*body).Execute()
}

// ImportOsz: Extract an .osz archive into a directory and return its manifest.
//
// ctx: The request context.
// options: An `.osz` import request.
//
// returns: The extracted archive manifest
func (c *parsingBase) ImportOsz(ctx context.Context, options osbClient.OszImportOptions) (*osbtk.OszManifest, *http.Response, error) {
	body := osbtk.NewOszImportRequest(options.OutputDir, options.Path)
	return c.api.ImportOsz(ctx).OszImportRequest(*body).Execute()
}

// ParseOsb: Parse .osb storyboard text into a sprite-count summary.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The storyboard summary
func (c *parsingBase) ParseOsb(ctx context.Context, options osbClient.TextOptions) (*osbtk.ParseOsbResult, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.ParseOsb(ctx).TextRequest(*body).Execute()
}

// ParseOsu: Parse .osu beatmap text into the typed beatmap model.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The parsed beatmap
func (c *parsingBase) ParseOsu(ctx context.Context, options osbClient.TextOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.ParseOsu(ctx).TextRequest(*body).Execute()
}

// ParseOsuFile: Parse a .osu beatmap file into the typed beatmap model.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The parsed beatmap
func (c *parsingBase) ParseOsuFile(ctx context.Context, options osbClient.PathOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.ParseOsuFile(ctx).PathRequest(*body).Execute()
}

// Simplify: Simplify a polyline with Douglas-Peucker tolerance.
//
// ctx: The request context.
// options: A Douglas-Peucker simplification request.
//
// returns: The simplified polyline
func (c *parsingBase) Simplify(ctx context.Context, options osbClient.SimplifyOptions) (*osbtk.PointListResult, *http.Response, error) {
	body := osbtk.NewSimplifyRequest(options.Points, options.Tolerance)
	return c.api.Simplify(ctx).SimplifyRequest(*body).Execute()
}
