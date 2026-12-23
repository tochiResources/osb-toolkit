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

// Additive: Toggle additive blending on to the 3d node.
//
// ctx: The request context.
// options: A toggle command request (additive, flipH, flipV) for a 3D node.
//
// returns: Toggle additive blending on to the 3d node.
func (c *node3dBase) Additive(ctx context.Context, options osbClient.Node3dToggleCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dToggleCommandRequest(options.StartTime)
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	_, resp, err := c.api.Additive(ctx).Node3dToggleCommandRequest(*body).Execute()
	return resp, err
}

// AdditiveEasingAt: Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
func (c *node3dBase) AdditiveEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AdditiveEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Anchor: Append an anchor command to the 3d node.
//
// ctx: The request context.
// options: A vector command request for a 3D node.
//
// returns: Append an anchor command to the 3d node.
func (c *node3dBase) Anchor(ctx context.Context, options osbClient.Node3dVectorCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dVectorCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.Anchor(ctx).Node3dVectorCommandRequest(*body).Execute()
	return resp, err
}

// AnchorEasingAt: Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
func (c *node3dBase) AnchorEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AnchorEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AnchorX: Append an X-axis anchor command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append an X-axis anchor command to the 3d node.
func (c *node3dBase) AnchorX(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.AnchorX(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// AnchorXEasingAt: Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
func (c *node3dBase) AnchorXEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AnchorXEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AnchorY: Append a Y-axis anchor command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Y-axis anchor command to the 3d node.
func (c *node3dBase) AnchorY(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.AnchorY(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// AnchorYEasingAt: Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
func (c *node3dBase) AnchorYEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AnchorYEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AnchorZ: Append a Z-axis anchor command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Z-axis anchor command to the 3d node.
func (c *node3dBase) AnchorZ(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.AnchorZ(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// AnchorZEasingAt: Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
func (c *node3dBase) AnchorZEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AnchorZEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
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

// Configure: Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 3D node's static configuration (the shared object configuration plus origin, pivot, depth and sorting).
//
// returns: Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *node3dBase) Configure(ctx context.Context, options osbClient.Node3dConfigureOptions) (*osb.Node3dInfo, *http.Response, error) {
	body := osb.NewNode3dConfigureRequest()
	if options.ActiveSpans != nil {
		body.SetActiveSpans(options.ActiveSpans)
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
	if options.SortIndex != nil {
		body.SetSortIndex(*options.SortIndex)
	}
	if options.Sorter != nil {
		body.SetSorter(*options.Sorter)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.Configure(ctx).Node3dConfigureRequest(*body).Execute()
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

// FlipH: Toggle horizontal flipping on to the 3d node.
//
// ctx: The request context.
// options: A toggle command request (additive, flipH, flipV) for a 3D node.
//
// returns: Toggle horizontal flipping on to the 3d node.
func (c *node3dBase) FlipH(ctx context.Context, options osbClient.Node3dToggleCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dToggleCommandRequest(options.StartTime)
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	_, resp, err := c.api.FlipH(ctx).Node3dToggleCommandRequest(*body).Execute()
	return resp, err
}

// FlipHEasingAt: Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
func (c *node3dBase) FlipHEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.FlipHEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FlipV: Toggle vertical flipping on to the 3d node.
//
// ctx: The request context.
// options: A toggle command request (additive, flipH, flipV) for a 3D node.
//
// returns: Toggle vertical flipping on to the 3d node.
func (c *node3dBase) FlipV(ctx context.Context, options osbClient.Node3dToggleCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dToggleCommandRequest(options.StartTime)
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	_, resp, err := c.api.FlipV(ctx).Node3dToggleCommandRequest(*body).Execute()
	return resp, err
}

// FlipVEasingAt: Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
func (c *node3dBase) FlipVEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.FlipVEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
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
	body := osb.NewNode3dVectorCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.Move(ctx).Node3dVectorCommandRequest(*body).Execute()
	return resp, err
}

// MoveEasingAt: Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
func (c *node3dBase) MoveEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.MoveEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MoveX: Append a horizontal move command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a horizontal move command to the 3d node.
func (c *node3dBase) MoveX(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.MoveX(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// MoveXEasingAt: Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
func (c *node3dBase) MoveXEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.MoveXEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MoveY: Append a vertical move command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a vertical move command to the 3d node.
func (c *node3dBase) MoveY(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.MoveY(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// MoveYEasingAt: Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
func (c *node3dBase) MoveYEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.MoveYEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MoveZ: Append a Z-axis move command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Z-axis move command to the 3d node.
func (c *node3dBase) MoveZ(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.MoveZ(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// MoveZEasingAt: Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
func (c *node3dBase) MoveZEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.MoveZEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Orientation: Append a quaternion orientation command to the 3d node.
//
// ctx: The request context.
// options: An orientation command request for a 3D node using quaternion interpolation.
//
// returns: Append a quaternion orientation command to the 3d node.
func (c *node3dBase) Orientation(ctx context.Context, options osbClient.Node3dOrientationOptions) (*http.Response, error) {
	body := osb.NewNode3dOrientationRequest()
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

// OrientationAt: Sample the 3d node's orientation quaternion at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d node's orientation quaternion at a time.
func (c *node3dBase) OrientationAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.OrientationAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// OrientationEasingAt: Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
func (c *node3dBase) OrientationEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.OrientationEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Parameter: Append a parameter command to the 3d node.
//
// ctx: The request context.
// options: A parameter command request for a 3D node.
//
// returns: Append a parameter command to the 3d node.
func (c *node3dBase) Parameter(ctx context.Context, options osbClient.Node3dParameterCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dParameterCommandRequest(options.StartTime)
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
	_, resp, err := c.api.Parameter(ctx).Node3dParameterCommandRequest(*body).Execute()
	return resp, err
}

// ParameterEasingAt: Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
func (c *node3dBase) ParameterEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ParameterEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Rotate: Append a rotation command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a rotation command to the 3d node.
func (c *node3dBase) Rotate(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.Rotate(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateEasingAt: Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
func (c *node3dBase) RotateEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotateEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotateX: Append an X-axis rotation command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append an X-axis rotation command to the 3d node.
func (c *node3dBase) RotateX(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.RotateX(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateXEasingAt: Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
func (c *node3dBase) RotateXEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotateXEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotateY: Append a Y-axis rotation command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Y-axis rotation command to the 3d node.
func (c *node3dBase) RotateY(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.RotateY(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateYEasingAt: Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
func (c *node3dBase) RotateYEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotateYEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotateZ: Append a Z-axis rotation command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Z-axis rotation command to the 3d node.
func (c *node3dBase) RotateZ(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.RotateZ(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateZEasingAt: Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
func (c *node3dBase) RotateZEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotateZEasingAt(ctx).Object3dTimeRequest(*body).Execute()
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
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.Scale(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleEasingAt: Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
func (c *node3dBase) ScaleEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleVec: Append a per-axis scale command to the 3d node.
//
// ctx: The request context.
// options: A vector command request for a 3D node.
//
// returns: Append a per-axis scale command to the 3d node.
func (c *node3dBase) ScaleVec(ctx context.Context, options osbClient.Node3dVectorCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dVectorCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.ScaleVec(ctx).Node3dVectorCommandRequest(*body).Execute()
	return resp, err
}

// ScaleVecEasingAt: Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
func (c *node3dBase) ScaleVecEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleVecEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleX: Append an X-axis scale command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append an X-axis scale command to the 3d node.
func (c *node3dBase) ScaleX(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.ScaleX(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleXEasingAt: Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
func (c *node3dBase) ScaleXEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleXEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleY: Append a Y-axis scale command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Y-axis scale command to the 3d node.
func (c *node3dBase) ScaleY(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.ScaleY(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleYEasingAt: Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
func (c *node3dBase) ScaleYEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleYEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleZ: Append a Z-axis scale command to the 3d node.
//
// ctx: The request context.
// options: A scalar command request for a 3D node.
//
// returns: Append a Z-axis scale command to the 3d node.
func (c *node3dBase) ScaleZ(ctx context.Context, options osbClient.Node3dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode3dScalarCommandRequest(options.Start, options.StartTime)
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
	_, resp, err := c.api.ScaleZ(ctx).Node3dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleZEasingAt: Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
func (c *node3dBase) ScaleZEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleZEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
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
