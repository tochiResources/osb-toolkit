package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// scriptgenBase is the stateless generated base client for Scriptgen.
type scriptgenBase struct{}

// api returns the generated Scriptgen service bound to the shared stateless native bridge.
func (c scriptgenBase) api() *osb.ScriptgenService {
	return osb.StatelessAPI().ScriptgenAPI
}

// Aebrew: Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
//
// ctx: The request context.
// options: `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
//
// returns: The files
func (c scriptgenBase) Aebrew(ctx context.Context, options osbClient.ScriptgenAeBrewOptions) (*osb.GeneratedFiles, *http.Response, error) {
	body := osb.NewScriptgenAeBrewRequest()
	if options.Bake != nil {
		body.SetBake(*options.Bake)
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
	if options.Storyboard != nil {
		body.SetStoryboard(*options.Storyboard)
	}
	return c.api().Aebrew(ctx).ScriptgenAeBrewRequest(*body).Execute()
}

// Sdk: Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
//
// ctx: The request context.
// options: `Scriptgen.sdk`.
//
// returns: The file
func (c scriptgenBase) Sdk(ctx context.Context, options osbClient.ScriptgenSdkOptions) (*osb.GeneratedFile, *http.Response, error) {
	body := osb.NewScriptgenSdkRequest(options.Project)
	if options.Language != nil {
		body.SetLanguage(*options.Language)
	}
	if options.Module != nil {
		body.SetModule(*options.Module)
	}
	return c.api().Sdk(ctx).ScriptgenSdkRequest(*body).Execute()
}

// Storybrew: Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
//
// ctx: The request context.
// options: `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard` composition) or from baking `project` (one source file per composition).
//
// returns: The files
func (c scriptgenBase) Storybrew(ctx context.Context, options osbClient.ScriptgenStorybrewOptions) (*osb.GeneratedFiles, *http.Response, error) {
	body := osb.NewScriptgenStorybrewRequest()
	if options.Bake != nil {
		body.SetBake(*options.Bake)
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
	if options.Storyboard != nil {
		body.SetStoryboard(*options.Storyboard)
	}
	return c.api().Storybrew(ctx).ScriptgenStorybrewRequest(*body).Execute()
}
