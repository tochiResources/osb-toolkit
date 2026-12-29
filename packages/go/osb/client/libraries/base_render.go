package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// renderBase is the stateless generated base client for Render.
type renderBase struct{}

// api returns the generated Render service bound to the shared stateless native bridge.
func (c renderBase) api() *osb.RenderService {
	return osb.StatelessAPI().RenderAPI
}

// PlanBakes: Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
//
// ctx: The request context.
// options: `Render.planBakes`.
//
// returns: The plan
func (c renderBase) PlanBakes(ctx context.Context, options osbClient.RenderPlanBakesOptions) (*osb.BakePlan, *http.Response, error) {
	body := osb.NewRenderPlanBakesRequest(options.Project)
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api().PlanBakes(ctx).RenderPlanBakesRequest(*body).Execute()
}
