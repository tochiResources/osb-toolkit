package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// world3dBase is the abstract generated base client for World3d.
type world3dBase struct {
	worldBase
	api         *osb.World3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newWorld3dBase(api *osb.World3dService, session *osb.ClientSession, owns bool, values ...any) *world3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &world3dBase{worldBase: *newWorldBase(session.API.WorldAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *world3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *world3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Create: Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
func (c *world3dBase) Create(ctx context.Context, options osbClient.WorldCreateOptions) (*World3d, *http.Response, error) {
	body := osb.NewWorldCreateRequest()
	if options.Children != nil {
		body.SetChildren(options.Children)
	}
	if options.Color != nil {
		body.SetColor(options.Color)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Opacity != nil {
		body.SetOpacity(options.Opacity)
	}
	if options.Orientation != nil {
		body.SetOrientation(options.Orientation)
	}
	if options.Pivot != nil {
		body.SetPivot(options.Pivot)
	}
	if options.Position != nil {
		body.SetPosition(options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(options.Rotation)
	}
	if options.RotationX != nil {
		body.SetRotationX(options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(options.RotationZ)
	}
	if options.Scale != nil {
		body.SetScale(options.Scale)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Timeline != nil {
		body.SetTimeline(*options.Timeline)
	}
	if options.ZDepth != nil {
		body.SetZDepth(options.ZDepth)
	}
	value, resp, err := c.api.Create(ctx).WorldCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World3d", value).(*World3d), resp, nil
}
