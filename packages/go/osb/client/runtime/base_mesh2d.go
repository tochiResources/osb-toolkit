package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// mesh2dBase is the abstract generated base client for Mesh2d.
type mesh2dBase struct {
	sprite2dBase
	api         *osb.Mesh2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newMesh2dBase(api *osb.Mesh2dService, session *osb.ClientSession, owns bool, values ...any) *mesh2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &mesh2dBase{sprite2dBase: *newSprite2dBase(session.API.Sprite2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *mesh2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *mesh2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Configure: Configure the 2d mesh's state and geometry and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Configure the 2d mesh's state and geometry and return its information.
func (c *mesh2dBase) Configure(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Mesh2dInfo, *http.Response, error) {
	body := osb.NewObject2dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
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
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
	}
	if options.FlipH != nil {
		body.SetFlipH(*options.FlipH)
	}
	if options.FlipV != nil {
		body.SetFlipV(*options.FlipV)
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
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Points != nil {
		body.SetPoints(options.Points)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	return c.api.Configure(ctx).Object2dConfigureRequest(*body).Execute()
}

// FacesAt: Return the 2d mesh's faces at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return the 2d mesh's faces at a time.
func (c *mesh2dBase) FacesAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.MeshFacesResult, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.FacesAt(ctx).Object2dTimeRequest(*body).Execute()
}

// Info: Return the 2d mesh's identity, sprite, vertices, faces, materials, textures, shaders, maps and file-type information.
//
// ctx: The request context.
//
// returns: Return the 2d mesh's identity, sprite, vertices, faces, materials, textures, shaders, maps and file-type information.
func (c *mesh2dBase) Info(ctx context.Context) (*osb.Mesh2dInfo, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.Info(ctx).Object2dRequest(*body).Execute()
}

// MaterialsAt: Return the 2d mesh's material map at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return the 2d mesh's material map at a time.
func (c *mesh2dBase) MaterialsAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.MeshMaterialsResult, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.MaterialsAt(ctx).Object2dTimeRequest(*body).Execute()
}

// PointsAt: Sample the 2d mesh's points at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2d mesh's points at a time.
func (c *mesh2dBase) PointsAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.PointListResult, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.PointsAt(ctx).Object2dTimeRequest(*body).Execute()
}

// RotationFlip: Flip the rotation of a 2d mesh state.
//
// ctx: The request context.
// options: A request to reflect a 2D mesh state across its local axes.
//
// returns: Flip the rotation of a 2d mesh state.
func (c *mesh2dBase) RotationFlip(ctx context.Context, options osbClient.Mesh2dRotationFlipOptions) (*osb.Object2dState, *http.Response, error) {
	body := osb.NewMesh2dRotationFlipRequest(options.State)
	if options.Flip != nil {
		body.SetFlip(*options.Flip)
	}
	return c.api.RotationFlip(ctx).Mesh2dRotationFlipRequest(*body).Execute()
}

// SetInitialState: Update the 2d mesh's initial state and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Update the 2d mesh's initial state and return its information.
func (c *mesh2dBase) SetInitialState(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Mesh2dInfo, *http.Response, error) {
	body := osb.NewObject2dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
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
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
	}
	if options.FlipH != nil {
		body.SetFlipH(*options.FlipH)
	}
	if options.FlipV != nil {
		body.SetFlipV(*options.FlipV)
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
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Points != nil {
		body.SetPoints(options.Points)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	return c.api.SetInitialState(ctx).Object2dConfigureRequest(*body).Execute()
}

// StateAt: Sample the 2d mesh's full sprite and mesh state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: Sample the 2d mesh's full sprite and mesh state at a time.
func (c *mesh2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osb.Mesh2dState, *http.Response, error) {
	body := osb.NewObject2dStateRequest(runtimeBindingValue[osb.Node2d](c.value), options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}

// VerticesAt: Sample the 2d mesh's vertices at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2d mesh's vertices at a time.
func (c *mesh2dBase) VerticesAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.PointListResult, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.VerticesAt(ctx).Object2dTimeRequest(*body).Execute()
}
