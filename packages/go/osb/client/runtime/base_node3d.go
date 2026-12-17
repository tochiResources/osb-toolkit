package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// node3dBase is the abstract generated base client for Node3d.
type node3dBase struct {
	object3dBase
	api         *osb.Node3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newNode3dBase(api *osb.Node3dService, session *osb.ClientSession, owns bool, values ...any) *node3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &node3dBase{object3dBase: *newObject3dBase(session.API.Object3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *node3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *node3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Additive: Append an additive-blend parameter command to the 3d node.
//
// ctx: The request context.
// options: A parameter command request for a 3D node.
//
// returns: Append an additive-blend parameter command to the 3d node.
func (c *node3dBase) Additive(ctx context.Context, options osbClient.Node3dParameterCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dParameterCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Parameter != nil {
		body.SetParameter(*options.Parameter)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Additive(ctx).Node3dParameterCommandRequest(*body).Execute()
	return resp, err
}

// Anchor: Append an anchor command to the 3d node.
//
// ctx: The request context.
// options: A vector command request for a 3D node.
//
// returns: Append an anchor command to the 3d node.
func (c *node3dBase) Anchor(ctx context.Context, options osbClient.Node3dVectorCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dVectorCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Anchor(ctx).Node3dVectorCommandRequest(*body).Execute()
	return resp, err
}

// AnchorX: Append an X-axis anchor command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append an X-axis anchor command to the 3d node.
func (c *node3dBase) AnchorX(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.AnchorX(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// AnchorY: Append a Y-axis anchor command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Y-axis anchor command to the 3d node.
func (c *node3dBase) AnchorY(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.AnchorY(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// AnchorZ: Append a Z-axis anchor command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Z-axis anchor command to the 3d node.
func (c *node3dBase) AnchorZ(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.AnchorZ(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ClearAllCommands: Remove all commands from the 3d node.
//
// ctx: The request context.
// options: A 3D node command-clear request.
//
// returns: Remove all commands from the 3d node.
func (c *node3dBase) ClearAllCommands(ctx context.Context, options osbClient.Node3dClearOptions) (bool, *http.Response, error) {
	body := osb.NewNode3dClearRequest()
	if options.CleanCut != nil {
		body.SetCleanCut(*options.CleanCut)
	}
	if options.FromTime != nil {
		body.SetFromTime(*options.FromTime)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.ToTime != nil {
		body.SetToTime(*options.ToTime)
	}
	value, resp, err := c.api.ClearAllCommands(ctx).Node3dClearRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ClearCommands: Clear matching commands from the 3d node.
//
// ctx: The request context.
// options: A 3D node command-clear request.
//
// returns: Clear matching commands from the 3d node.
func (c *node3dBase) ClearCommands(ctx context.Context, options osbClient.Node3dClearOptions) (bool, *http.Response, error) {
	body := osb.NewNode3dClearRequest()
	if options.CleanCut != nil {
		body.SetCleanCut(*options.CleanCut)
	}
	if options.FromTime != nil {
		body.SetFromTime(*options.FromTime)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.ToTime != nil {
		body.SetToTime(*options.ToTime)
	}
	value, resp, err := c.api.ClearCommands(ctx).Node3dClearRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Command: Append a transform command to the 3d node.
//
// ctx: The request context.
// options: A 3D node command request.
//
// returns: Append a transform command to the 3d node.
func (c *node3dBase) Command(ctx context.Context, options osbClient.Node3dCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Parameter != nil {
		body.SetParameter(*options.Parameter)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Command(ctx).Node3dCommandRequest(*body).Execute()
	return resp, err
}

// CommandStats: Return command statistics for the 3d node.
//
// ctx: The request context.
//
// returns: Return command statistics for the 3d node.
func (c *node3dBase) CommandStats(ctx context.Context) (*osb.SpriteCommandStats, *http.Response, error) {
	body := osb.NewNode3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.CommandStats(ctx).Node3dRequest(*body).Execute()
}

// Commands: Return the 3d node's commands, loops and triggers.
//
// ctx: The request context.
//
// returns: Return the 3d node's commands, loops and triggers.
func (c *node3dBase) Commands(ctx context.Context) (*osb.SpriteCommandsResult, *http.Response, error) {
	body := osb.NewNode3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.Commands(ctx).Node3dRequest(*body).Execute()
}

// Configure: Configure the 3d node's state and flags and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Configure the 3d node's state and flags and return its information.
func (c *node3dBase) Configure(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Node3dInfo, *http.Response, error) {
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

// DimensionsAt: Sample the 3d node's dimensions at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d node's dimensions at a time.
func (c *node3dBase) DimensionsAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.DimensionsAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// EndGroup: Close the most recent loop or trigger command group on the 3d node.
//
// ctx: The request context.
//
// returns: Close the most recent loop or trigger command group on the 3d node.
func (c *node3dBase) EndGroup(ctx context.Context) (*http.Response, error) {
	body := osb.NewNode3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	_, resp, err := c.api.EndGroup(ctx).Node3dRequest(*body).Execute()
	return resp, err
}

// FlipH: Append a horizontal-flip parameter command to the 3d node.
//
// ctx: The request context.
// options: A parameter command request for a 3D node.
//
// returns: Append a horizontal-flip parameter command to the 3d node.
func (c *node3dBase) FlipH(ctx context.Context, options osbClient.Node3dParameterCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dParameterCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Parameter != nil {
		body.SetParameter(*options.Parameter)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.FlipH(ctx).Node3dParameterCommandRequest(*body).Execute()
	return resp, err
}

// FlipV: Append a vertical-flip parameter command to the 3d node.
//
// ctx: The request context.
// options: A parameter command request for a 3D node.
//
// returns: Append a vertical-flip parameter command to the 3d node.
func (c *node3dBase) FlipV(ctx context.Context, options osbClient.Node3dParameterCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dParameterCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Parameter != nil {
		body.SetParameter(*options.Parameter)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.FlipV(ctx).Node3dParameterCommandRequest(*body).Execute()
	return resp, err
}

// InScreenBounds: Check whether the 3d node's sampled bounds intersect the screen.
//
// ctx: The request context.
// options: A node screen-bounds query in 3D.
//
// returns: Check whether the 3d node's sampled bounds intersect the screen.
func (c *node3dBase) InScreenBounds(ctx context.Context, options osbClient.Node3dBoundsOptions) (bool, *http.Response, error) {
	body := osb.NewNode3dBoundsRequest(runtimeBindingValue[osb.Object3d](c.value), options.Size, options.Time)
	if options.Bounds != nil {
		body.SetBounds(*options.Bounds)
	}
	if options.OriginOffset != nil {
		body.SetOriginOffset(*options.OriginOffset)
	}
	value, resp, err := c.api.InScreenBounds(ctx).Node3dBoundsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Info: Return the 3d node's identity, hierarchy and transform information.
//
// ctx: The request context.
//
// returns: Return the 3d node's identity, hierarchy and transform information.
func (c *node3dBase) Info(ctx context.Context) (*osb.Node3dInfo, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.Info(ctx).Object3dRequest(*body).Execute()
}

// Move: Append a move command to the 3d node.
//
// ctx: The request context.
// options: A vector command request for a 3D node.
//
// returns: Append a move command to the 3d node.
func (c *node3dBase) Move(ctx context.Context, options osbClient.Node3dVectorCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dVectorCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Move(ctx).Node3dVectorCommandRequest(*body).Execute()
	return resp, err
}

// MoveX: Append a horizontal move command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a horizontal move command to the 3d node.
func (c *node3dBase) MoveX(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.MoveX(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// MoveY: Append a vertical move command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a vertical move command to the 3d node.
func (c *node3dBase) MoveY(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.MoveY(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// MoveZ: Append a Z-axis move command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Z-axis move command to the 3d node.
func (c *node3dBase) MoveZ(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.MoveZ(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// Orientation: Append a quaternion orientation command to the 3d node.
//
// ctx: The request context.
// options: An orientation command request for a 3D node using quaternion interpolation.
//
// returns: Append a quaternion orientation command to the 3d node.
func (c *node3dBase) Orientation(ctx context.Context, options osbClient.Node3dOrientationOptions) (*http.Response, error) {
	body := osb.NewNode3dOrientationRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if options.LockedAxes != nil {
		body.SetLockedAxes(options.LockedAxes)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Orientation(ctx).Node3dOrientationRequest(*body).Execute()
	return resp, err
}

// Parameter: Append a parameter command to the 3d node.
//
// ctx: The request context.
// options: A parameter command request for a 3D node.
//
// returns: Append a parameter command to the 3d node.
func (c *node3dBase) Parameter(ctx context.Context, options osbClient.Node3dParameterCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dParameterCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Parameter != nil {
		body.SetParameter(*options.Parameter)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Parameter(ctx).Node3dParameterCommandRequest(*body).Execute()
	return resp, err
}

// Rotate: Append a rotation command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a rotation command to the 3d node.
func (c *node3dBase) Rotate(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Rotate(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateX: Append an X-axis rotation command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append an X-axis rotation command to the 3d node.
func (c *node3dBase) RotateX(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.RotateX(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateY: Append a Y-axis rotation command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Y-axis rotation command to the 3d node.
func (c *node3dBase) RotateY(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.RotateY(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateZ: Append a Z-axis rotation command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Z-axis rotation command to the 3d node.
func (c *node3dBase) RotateZ(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.RotateZ(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotationXAt: Sample the 3d node's X rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d node's X rotation at a time.
func (c *node3dBase) RotationXAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotationXAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotationYAt: Sample the 3d node's Y rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d node's Y rotation at a time.
func (c *node3dBase) RotationYAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotationYAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotationZAt: Sample the 3d node's Z rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d node's Z rotation at a time.
func (c *node3dBase) RotationZAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotationZAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Scale: Append a uniform scale command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a uniform scale command to the 3d node.
func (c *node3dBase) Scale(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Scale(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleVec: Append a per-axis scale command to the 3d node.
//
// ctx: The request context.
// options: A vector command request for a 3D node.
//
// returns: Append a per-axis scale command to the 3d node.
func (c *node3dBase) ScaleVec(ctx context.Context, options osbClient.Node3dVectorCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dVectorCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.ScaleVec(ctx).Node3dVectorCommandRequest(*body).Execute()
	return resp, err
}

// ScaleX: Append an X-axis scale command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append an X-axis scale command to the 3d node.
func (c *node3dBase) ScaleX(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.ScaleX(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleY: Append a Y-axis scale command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Y-axis scale command to the 3d node.
func (c *node3dBase) ScaleY(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.ScaleY(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleZ: Append a Z-axis scale command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Z-axis scale command to the 3d node.
func (c *node3dBase) ScaleZ(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest()
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.ScaleZ(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// SetInitialState: Update the 3d node's initial state and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Update the 3d node's initial state and return its information.
func (c *node3dBase) SetInitialState(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Node3dInfo, *http.Response, error) {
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

// SetName: Set the 3d node's display name.
//
// ctx: The request context.
// options: A 3D node name update request.
//
// returns: Set the 3d node's display name.
func (c *node3dBase) SetName(ctx context.Context, options osbClient.Node3dNameOptions) (*http.Response, error) {
	body := osb.NewNode3dNameRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	_, resp, err := c.api.SetName(ctx).Node3dNameRequest(*body).Execute()
	return resp, err
}

// StartLoopGroup: Start a loop command group on the 3d node.
//
// ctx: The request context.
// options: A 3D node loop-group start request.
//
// returns: Start a loop command group on the 3d node.
func (c *node3dBase) StartLoopGroup(ctx context.Context, options osbClient.Node3dLoopOptions) (*http.Response, error) {
	body := osb.NewNode3dLoopRequest()
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.StartLoopGroup(ctx).Node3dLoopRequest(*body).Execute()
	return resp, err
}

// StartTriggerGroup: Start a trigger command group on the 3d node.
//
// ctx: The request context.
// options: A 3D node trigger-group start request.
//
// returns: Start a trigger command group on the 3d node.
func (c *node3dBase) StartTriggerGroup(ctx context.Context, options osbClient.Node3dTriggerOptions) (*http.Response, error) {
	body := osb.NewNode3dTriggerRequest()
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if options.Group != nil {
		body.SetGroup(*options.Group)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.StartTriggerGroup(ctx).Node3dTriggerRequest(*body).Execute()
	return resp, err
}

// StateAt: Sample the 3d node's transform and object state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: Sample the 3d node's transform and object state at a time.
func (c *node3dBase) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osb.Node3dState, *http.Response, error) {
	body := osb.NewObject3dStateRequest(runtimeBindingValue[osb.Node3d](c.value), options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}

// WorldDimensionsAt: Sample the 3d node's world dimensions at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d node's world dimensions at a time.
func (c *node3dBase) WorldDimensionsAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.WorldDimensionsAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldZDepthAt: Sample the 3d node's world depth at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d node's world depth at a time.
func (c *node3dBase) WorldZDepthAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.WorldZDepthAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ZDepthAt: Sample the 3d node's local depth at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d node's local depth at a time.
func (c *node3dBase) ZDepthAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ZDepthAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
