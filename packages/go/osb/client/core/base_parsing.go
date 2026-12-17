package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// parsingBase is the stateless generated base client for Parsing.
type parsingBase struct{}

// api returns the generated Parsing service bound to the shared stateless native bridge.
func (c parsingBase) api() *osb.ParsingService {
	return osb.StatelessAPI().ParsingAPI
}

// ExportOsu: Serialize a beatmap model back to .osu text.
//
// ctx: The request context.
// options: A request to export a beatmap as `.osu` text.
//
// returns: The serialized .osu text
func (c parsingBase) ExportOsu(ctx context.Context, options osbClient.ExportOsuOptions) (*osb.ExportOsuResult, *http.Response, error) {
	body := osb.NewExportOsuRequest(options.Beatmap)
	return c.api().ExportOsu(ctx).ExportOsuRequest(*body).Execute()
}

// ExportOsz: Pack the listed files into an .osz archive and return its manifest.
//
// ctx: The request context.
// options: An `.osz` export request.
//
// returns: The written archive manifest
func (c parsingBase) ExportOsz(ctx context.Context, options osbClient.OszExportOptions) (*osb.OszManifest, *http.Response, error) {
	body := osb.NewOszExportRequest(options.Files, options.Output)
	return c.api().ExportOsz(ctx).OszExportRequest(*body).Execute()
}

// ImportOsz: Extract an .osz archive into a directory and return its manifest.
//
// ctx: The request context.
// options: An `.osz` import request.
//
// returns: The extracted archive manifest
func (c parsingBase) ImportOsz(ctx context.Context, options osbClient.OszImportOptions) (*osb.OszManifest, *http.Response, error) {
	body := osb.NewOszImportRequest(options.OutputDir, options.Path)
	return c.api().ImportOsz(ctx).OszImportRequest(*body).Execute()
}

// ParseGltf: Parse a glTF binary or text mesh into a 3D mesh node.
//
// ctx: The request context.
// options: A binary STL/GLB parsing request.
//
// returns: The parsed mesh node
func (c parsingBase) ParseGltf(ctx context.Context, options osbClient.ParseBytesOptions) (*osb.Node3d, *http.Response, error) {
	body := osb.NewParseBytesRequest(options.Bytes)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api().ParseGltf(ctx).ParseBytesRequest(*body).Execute()
}

// ParseObj: Parse Wavefront OBJ text into a 3D mesh node.
//
// ctx: The request context.
// options: A text-based OBJ parsing request.
//
// returns: The parsed mesh node
func (c parsingBase) ParseObj(ctx context.Context, options osbClient.ParseObjOptions) (*osb.Node3d, *http.Response, error) {
	body := osb.NewParseObjRequest(options.Text)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api().ParseObj(ctx).ParseObjRequest(*body).Execute()
}

// ParseOsb: Parse .osb storyboard text into a sprite-count summary.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The storyboard summary
func (c parsingBase) ParseOsb(ctx context.Context, options osbClient.TextRequestOptions) (*osb.ParseOsbResult, *http.Response, error) {
	body := osb.NewTextRequest(options.Text)
	return c.api().ParseOsb(ctx).TextRequest(*body).Execute()
}

// ParseOsu: Parse .osu beatmap text into the typed beatmap model.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The parsed beatmap
func (c parsingBase) ParseOsu(ctx context.Context, options osbClient.TextRequestOptions) (*osb.Beatmap, *http.Response, error) {
	body := osb.NewTextRequest(options.Text)
	return c.api().ParseOsu(ctx).TextRequest(*body).Execute()
}

// ParseOsuFile: Parse a .osu beatmap file into the typed beatmap model.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The parsed beatmap
func (c parsingBase) ParseOsuFile(ctx context.Context, options osbClient.PathOptions) (*osb.Beatmap, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ParseOsuFile(ctx).PathRequest(*body).Execute()
}

// ParseStl: Parse binary or text STL mesh data into a 3D mesh node.
//
// ctx: The request context.
// options: A binary STL/GLB parsing request.
//
// returns: The parsed mesh node
func (c parsingBase) ParseStl(ctx context.Context, options osbClient.ParseBytesOptions) (*osb.Node3d, *http.Response, error) {
	body := osb.NewParseBytesRequest(options.Bytes)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api().ParseStl(ctx).ParseBytesRequest(*body).Execute()
}

// Simplify: Simplify a polyline with Douglas-Peucker tolerance.
//
// ctx: The request context.
// options: A Douglas-Peucker simplification request.
//
// returns: The simplified polyline
func (c parsingBase) Simplify(ctx context.Context, options osbClient.SimplifyOptions) (*osb.PointListResult, *http.Response, error) {
	body := osb.NewSimplifyRequest(options.Points, options.Tolerance)
	return c.api().Simplify(ctx).SimplifyRequest(*body).Execute()
}
