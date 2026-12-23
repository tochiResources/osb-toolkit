package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// mesh3dBase is the abstract generated base client for Mesh3d.
type mesh3dBase struct {
	sprite3dBase
	api         *osb.Mesh3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newMesh3dBase(api *osb.Mesh3dService, session *osb.ClientSession, owns bool, values ...any) *mesh3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &mesh3dBase{sprite3dBase: *newSprite3dBase(session.API.Sprite3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *mesh3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *mesh3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Configure: Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 3D mesh's static configuration and geometry.
//
// returns: Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *mesh3dBase) Configure(ctx context.Context, options osbClient.Mesh3dConfigureOptions) (*osb.Mesh3dInfo, *http.Response, error) {
	body := osb.NewMesh3dConfigureRequest()
	if options.ActiveSpans != nil {
		body.SetActiveSpans(options.ActiveSpans)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.CommandSplitThreshold != nil {
		body.SetCommandSplitThreshold(*options.CommandSplitThreshold)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.DofSprites != nil {
		body.SetDofSprites(options.DofSprites)
	}
	if options.Effects != nil {
		body.SetEffects(options.Effects)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
	}
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.LodDisabled != nil {
		body.SetLodDisabled(*options.LodDisabled)
	}
	if options.LodLevel != nil {
		body.SetLodLevel(*options.LodLevel)
	}
	if options.LodSprites != nil {
		body.SetLodSprites(options.LodSprites)
	}
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Points != nil {
		body.SetPoints(options.Points)
	}
	if options.SortIndex != nil {
		body.SetSortIndex(*options.SortIndex)
	}
	if options.Sorter != nil {
		body.SetSorter(*options.Sorter)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.Configure(ctx).Mesh3dConfigureRequest(*body).Execute()
}

// FacesAt: Return the 3d mesh's faces at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return the 3d mesh's faces at a time.
func (c *mesh3dBase) FacesAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.MeshFacesResult, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.FacesAt(ctx).Object3dTimeRequest(*body).Execute()
}

// Info: Return the 3d mesh's identity, transform and geometry information.
//
// ctx: The request context.
//
// returns: Return the 3d mesh's identity, transform and geometry information.
func (c *mesh3dBase) Info(ctx context.Context) (*osb.Mesh3dInfo, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.Info(ctx).Object3dRequest(*body).Execute()
}

// MaterialsAt: Return the 3d mesh's material map at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return the 3d mesh's material map at a time.
func (c *mesh3dBase) MaterialsAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.MeshMaterialsResult, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.MaterialsAt(ctx).Object3dTimeRequest(*body).Execute()
}

// PointsAt: Sample the 3d mesh's points at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d mesh's points at a time.
func (c *mesh3dBase) PointsAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.PointListResult, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.PointsAt(ctx).Object3dTimeRequest(*body).Execute()
}

// RotationFlip: Flip the rotation of a 3d mesh state.
//
// ctx: The request context.
// options: A request to reflect a 3D mesh state across its local axes.
//
// returns: Flip the rotation of a 3d mesh state.
func (c *mesh3dBase) RotationFlip(ctx context.Context, options osbClient.Mesh3dRotationFlipOptions) (*osb.Object3dState, *http.Response, error) {
	body := osb.NewMesh3dRotationFlipRequest(options.State)
	if options.Flip != nil {
		body.SetFlip(*options.Flip)
	}
	return c.api.RotationFlip(ctx).Mesh3dRotationFlipRequest(*body).Execute()
}

// StateAt: Sample the 3d mesh's full sprite and mesh state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: Sample the 3d mesh's full sprite and mesh state at a time.
func (c *mesh3dBase) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osb.Mesh3dState, *http.Response, error) {
	body := osb.NewObject3dStateRequest(runtimeBindingValue[osb.Node3d](c.value), options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}

// VerticesAt: Sample the 3d mesh's vertices at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d mesh's vertices at a time.
func (c *mesh3dBase) VerticesAt(ctx context.Context, options osbClient.Object3dTimeOptions) ([]osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.VerticesAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}
