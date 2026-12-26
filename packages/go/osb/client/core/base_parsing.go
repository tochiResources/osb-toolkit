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

// ParseStoryboard: Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
//
// ctx: The request context.
// options: A request parsing storyboard text into the storyboard model.
//
// returns: The parsed storyboard
func (c parsingBase) ParseStoryboard(ctx context.Context, options osbClient.ParseStoryboardOptions) (*osb.Storyboard, *http.Response, error) {
	body := osb.NewParseStoryboardRequest(options.Text)
	if options.DetectLoops != nil {
		body.SetDetectLoops(*options.DetectLoops)
	}
	return c.api().ParseStoryboard(ctx).ParseStoryboardRequest(*body).Execute()
}
