package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// afterEffectsBase is the stateless generated base client for AfterEffects.
type afterEffectsBase struct{}

// api returns the generated AfterEffects service bound to the shared stateless native bridge.
func (c afterEffectsBase) api() *osb.AfterEffectsService {
	return osb.StatelessAPI().AfterEffectsAPI
}

// ParseAep: Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
//
// ctx: The request context.
// options: `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
//
// returns: The project
func (c afterEffectsBase) ParseAep(ctx context.Context, options osbClient.AeParseAepOptions) (*osb.AeProject, *http.Response, error) {
	body := osb.NewAeParseAepRequest()
	if options.Bytes != nil {
		body.SetBytes(options.Bytes)
	}
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	return c.api().ParseAep(ctx).AeParseAepRequest(*body).Execute()
}

// ParseAepx: Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
//
// ctx: The request context.
// options: `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
//
// returns: The project
func (c afterEffectsBase) ParseAepx(ctx context.Context, options osbClient.AeParseAepxOptions) (*osb.AeProject, *http.Response, error) {
	body := osb.NewAeParseAepxRequest()
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.Text != nil {
		body.SetText(*options.Text)
	}
	return c.api().ParseAepx(ctx).AeParseAepxRequest(*body).Execute()
}

// ParseLive: Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
//
// ctx: The request context.
// options: `AfterEffects.parseLive`: the live-extraction rows of a project database.
//
// returns: The project
func (c afterEffectsBase) ParseLive(ctx context.Context, options osbClient.AeParseLiveOptions) (*osb.AeProject, *http.Response, error) {
	body := osb.NewAeParseLiveRequest(options.Snapshot)
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api().ParseLive(ctx).AeParseLiveRequest(*body).Execute()
}
