package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// sprite3dBase is the abstract generated base client for Sprite3d.
type sprite3dBase struct {
	node3dBase
	api         *osb.Sprite3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newSprite3dBase(api *osb.Sprite3dService, session *osb.ClientSession, owns bool, values ...any) *sprite3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &sprite3dBase{node3dBase: *newNode3dBase(session.API.Node3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *sprite3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *sprite3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Additive: Apply an additive-blend command to the 3d sprite.
//
// ctx: The request context.
// options: An additive-blend mutation request for a 3D sprite.
//
// returns: Apply an additive-blend command to the 3d sprite.
func (c *sprite3dBase) Additive(ctx context.Context, options osbClient.Object3dAdditiveOptions) (*http.Response, error) {
	body := osb.NewObject3dAdditiveRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Additive(ctx).Object3dAdditiveRequest(*body).Execute()
	return resp, err
}

// AdditiveAt: Return whether the 3d sprite is additive at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return whether the 3d sprite is additive at a time.
func (c *sprite3dBase) AdditiveAt(ctx context.Context, options osbClient.Object3dTimeOptions) (bool, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AdditiveAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Configure: Configure the 3d sprite's state and flags and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Configure the 3d sprite's state and flags and return its information.
func (c *sprite3dBase) Configure(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Sprite3dInfo, *http.Response, error) {
	body := osb.NewObject3dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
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
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(options.End)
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
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Orientation != nil {
		body.SetOrientation(*options.Orientation)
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
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.RotationX != nil {
		body.SetRotationX(*options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(*options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(*options.RotationZ)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.Configure(ctx).Object3dConfigureRequest(*body).Execute()
}

// DofAt: Return the 3d sprite's depth-of-field fallback information at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return the 3d sprite's depth-of-field fallback information at a time.
func (c *sprite3dBase) DofAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.DOFSpriteInfo, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.DofAt(ctx).Object3dTimeRequest(*body).Execute()
}

// Info: Return the 3d sprite's identity, transform, texture and fallback information.
//
// ctx: The request context.
//
// returns: Return the 3d sprite's identity, transform, texture and fallback information.
func (c *sprite3dBase) Info(ctx context.Context) (*osb.Sprite3dInfo, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.Info(ctx).Object3dRequest(*body).Execute()
}

// LodAt: Return the 3d sprite's level-of-detail fallback information at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return the 3d sprite's level-of-detail fallback information at a time.
func (c *sprite3dBase) LodAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.LODSpriteInfo, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.LodAt(ctx).Object3dTimeRequest(*body).Execute()
}

// SetInitialState: Update the 3d sprite's initial state and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Update the 3d sprite's initial state and return its information.
func (c *sprite3dBase) SetInitialState(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Sprite3dInfo, *http.Response, error) {
	body := osb.NewObject3dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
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
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(options.End)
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
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Orientation != nil {
		body.SetOrientation(*options.Orientation)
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
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.RotationX != nil {
		body.SetRotationX(*options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(*options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(*options.RotationZ)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.SetInitialState(ctx).Object3dConfigureRequest(*body).Execute()
}

// StateAt: Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
func (c *sprite3dBase) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osb.Sprite3dState, *http.Response, error) {
	body := osb.NewObject3dStateRequest(runtimeBindingValue[osb.Node3d](c.value), options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}

// TexturePathAt: Return the 3d sprite's active texture path at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return the 3d sprite's active texture path at a time.
func (c *sprite3dBase) TexturePathAt(ctx context.Context, options osbClient.Object3dTimeOptions) (string, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.TexturePathAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// WriteOsb: Write the 3d sprite as .osb text.
//
// ctx: The request context.
// options: A `.osb` write request for a 3D object.
//
// returns: Write the 3d sprite as .osb text.
func (c *sprite3dBase) WriteOsb(ctx context.Context, options osbClient.Object3dWriteOsbOptions) (string, *http.Response, error) {
	body := osb.NewObject3dWriteOsbRequest()
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	value, resp, err := c.api.WriteOsb(ctx).Object3dWriteOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
