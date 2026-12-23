package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// node2dBase is the abstract generated base client for Node2d.
type node2dBase struct {
	object2dBase
	api         *osb.Node2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newNode2dBase(api *osb.Node2dService, session *osb.ClientSession, owns bool, values ...any) *node2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &node2dBase{object2dBase: *newObject2dBase(session.API.Object2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *node2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *node2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Additive: Toggle additive blending on to the 2d node.
//
// ctx: The request context.
// options: A toggle command request (additive, flipH, flipV) for a 2D node.
//
// returns: Toggle additive blending on to the 2d node.
func (c *node2dBase) Additive(ctx context.Context, options osbClient.Node2dToggleCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dToggleCommandRequest(options.StartTime)
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.Additive(ctx).Node2dToggleCommandRequest(*body).Execute()
	return resp, err
}

// AdditiveEasingAt: Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
func (c *node2dBase) AdditiveEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.AdditiveEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Anchor: Append an anchor command to the 2d node.
//
// ctx: The request context.
// options: A vector command request for a 2D node.
//
// returns: Append an anchor command to the 2d node.
func (c *node2dBase) Anchor(ctx context.Context, options osbClient.Node2dVectorCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dVectorCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.Anchor(ctx).Node2dVectorCommandRequest(*body).Execute()
	return resp, err
}

// AnchorEasingAt: Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
func (c *node2dBase) AnchorEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.AnchorEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AnchorX: Append an X-axis anchor command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append an X-axis anchor command to the 2d node.
func (c *node2dBase) AnchorX(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.AnchorX(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// AnchorXEasingAt: Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
func (c *node2dBase) AnchorXEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.AnchorXEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AnchorY: Append a Y-axis anchor command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append a Y-axis anchor command to the 2d node.
func (c *node2dBase) AnchorY(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.AnchorY(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// AnchorYEasingAt: Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
func (c *node2dBase) AnchorYEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.AnchorYEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ClearAllCommands: Remove all commands from the 2d node.
//
// ctx: The request context.
// options: A node command-clear request.
//
// returns: Remove all commands from the 2d node.
func (c *node2dBase) ClearAllCommands(ctx context.Context, options osbClient.Node2dClearOptions) (bool, *http.Response, error) {
	body := osb.NewNode2dClearRequest()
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.ToTime != nil {
		body.SetToTime(*options.ToTime)
	}
	value, resp, err := c.api.ClearAllCommands(ctx).Node2dClearRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ClearCommands: Clear matching commands from the 2d node.
//
// ctx: The request context.
// options: A node command-clear request.
//
// returns: Clear matching commands from the 2d node.
func (c *node2dBase) ClearCommands(ctx context.Context, options osbClient.Node2dClearOptions) (bool, *http.Response, error) {
	body := osb.NewNode2dClearRequest()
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.ToTime != nil {
		body.SetToTime(*options.ToTime)
	}
	value, resp, err := c.api.ClearCommands(ctx).Node2dClearRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Command: Append a transform command to the 2d node.
//
// ctx: The request context.
// options: A 2D node command request (also used by scene-embedded nodes).
//
// returns: Append a transform command to the 2d node.
func (c *node2dBase) Command(ctx context.Context, options osbClient.Node2dCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dCommandRequest()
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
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
	_, resp, err := c.api.Command(ctx).Node2dCommandRequest(*body).Execute()
	return resp, err
}

// CommandStats: Return command statistics for the 2d node.
//
// ctx: The request context.
//
// returns: Return command statistics for the 2d node.
func (c *node2dBase) CommandStats(ctx context.Context) (*osb.SpriteCommandStats, *http.Response, error) {
	body := osb.NewNode2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.CommandStats(ctx).Node2dRequest(*body).Execute()
}

// Commands: Return the 2d node's commands, loops and triggers.
//
// ctx: The request context.
//
// returns: Return the 2d node's commands, loops and triggers.
func (c *node2dBase) Commands(ctx context.Context) (*osb.SpriteCommandsResult, *http.Response, error) {
	body := osb.NewNode2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.Commands(ctx).Node2dRequest(*body).Execute()
}

// Configure: Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 2D node's static configuration (the shared object configuration plus its origin).
//
// returns: Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *node2dBase) Configure(ctx context.Context, options osbClient.Node2dConfigureOptions) (*osb.Node2dInfo, *http.Response, error) {
	body := osb.NewNode2dConfigureRequest()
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Configure(ctx).Node2dConfigureRequest(*body).Execute()
}

// EndGroup: Close the most recent loop or trigger command group on the 2d node.
//
// ctx: The request context.
//
// returns: Close the most recent loop or trigger command group on the 2d node.
func (c *node2dBase) EndGroup(ctx context.Context) (*http.Response, error) {
	body := osb.NewNode2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	_, resp, err := c.api.EndGroup(ctx).Node2dRequest(*body).Execute()
	return resp, err
}

// FlipH: Toggle horizontal flipping on to the 2d node.
//
// ctx: The request context.
// options: A toggle command request (additive, flipH, flipV) for a 2D node.
//
// returns: Toggle horizontal flipping on to the 2d node.
func (c *node2dBase) FlipH(ctx context.Context, options osbClient.Node2dToggleCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dToggleCommandRequest(options.StartTime)
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.FlipH(ctx).Node2dToggleCommandRequest(*body).Execute()
	return resp, err
}

// FlipHEasingAt: Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
func (c *node2dBase) FlipHEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.FlipHEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FlipV: Toggle vertical flipping on to the 2d node.
//
// ctx: The request context.
// options: A toggle command request (additive, flipH, flipV) for a 2D node.
//
// returns: Toggle vertical flipping on to the 2d node.
func (c *node2dBase) FlipV(ctx context.Context, options osbClient.Node2dToggleCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dToggleCommandRequest(options.StartTime)
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.FlipV(ctx).Node2dToggleCommandRequest(*body).Execute()
	return resp, err
}

// FlipVEasingAt: Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
func (c *node2dBase) FlipVEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.FlipVEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// InScreenBounds: Check whether the 2d node's sampled bounds intersect the screen.
//
// ctx: The request context.
// options: A node screen-bounds query.
//
// returns: Check whether the 2d node's sampled bounds intersect the screen.
func (c *node2dBase) InScreenBounds(ctx context.Context, options osbClient.Node2dBoundsOptions) (bool, *http.Response, error) {
	body := osb.NewNode2dBoundsRequest(runtimeBindingValue[osb.Object2d](c.value), options.Size, options.Time)
	if options.Bounds != nil {
		body.SetBounds(*options.Bounds)
	}
	if options.OriginOffset != nil {
		body.SetOriginOffset(*options.OriginOffset)
	}
	value, resp, err := c.api.InScreenBounds(ctx).Node2dBoundsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Info: Return the 2d node's identity, hierarchy and transform information.
//
// ctx: The request context.
//
// returns: Return the 2d node's identity, hierarchy and transform information.
func (c *node2dBase) Info(ctx context.Context) (*osb.Node2dInfo, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.Info(ctx).Object2dRequest(*body).Execute()
}

// Move: Append a move command to the 2d node.
//
// ctx: The request context.
// options: A vector command request for a 2D node.
//
// returns: Append a move command to the 2d node.
func (c *node2dBase) Move(ctx context.Context, options osbClient.Node2dVectorCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dVectorCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.Move(ctx).Node2dVectorCommandRequest(*body).Execute()
	return resp, err
}

// MoveEasingAt: Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
func (c *node2dBase) MoveEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.MoveEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MoveX: Append a horizontal move command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append a horizontal move command to the 2d node.
func (c *node2dBase) MoveX(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.MoveX(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// MoveXEasingAt: Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
func (c *node2dBase) MoveXEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.MoveXEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MoveY: Append a vertical move command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append a vertical move command to the 2d node.
func (c *node2dBase) MoveY(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.MoveY(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// MoveYEasingAt: Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
func (c *node2dBase) MoveYEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.MoveYEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Orientation: Append a quaternion orientation command to the 2d node.
//
// ctx: The request context.
// options: An orientation command request for a 2D node using quaternion interpolation.
//
// returns: Append a quaternion orientation command to the 2d node.
func (c *node2dBase) Orientation(ctx context.Context, options osbClient.Node2dOrientationOptions) (*http.Response, error) {
	body := osb.NewNode2dOrientationRequest()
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Orientation(ctx).Node2dOrientationRequest(*body).Execute()
	return resp, err
}

// OrientationAt: Sample the 2d node's orientation quaternion at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2d node's orientation quaternion at a time.
func (c *node2dBase) OrientationAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.OrientationAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// OrientationEasingAt: Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
func (c *node2dBase) OrientationEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.OrientationEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Parameter: Append a parameter command to the 2d node.
//
// ctx: The request context.
// options: A parameter command request for a 2D node.
//
// returns: Append a parameter command to the 2d node.
func (c *node2dBase) Parameter(ctx context.Context, options osbClient.Node2dParameterCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dParameterCommandRequest(options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Parameter != nil {
		body.SetParameter(*options.Parameter)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	_, resp, err := c.api.Parameter(ctx).Node2dParameterCommandRequest(*body).Execute()
	return resp, err
}

// ParameterEasingAt: Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
func (c *node2dBase) ParameterEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ParameterEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Rotate: Append a rotation command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append a rotation command to the 2d node.
func (c *node2dBase) Rotate(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.Rotate(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateEasingAt: Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
func (c *node2dBase) RotateEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.RotateEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotateX: Append an X-axis rotation command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append an X-axis rotation command to the 2d node.
func (c *node2dBase) RotateX(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.RotateX(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateXEasingAt: Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
func (c *node2dBase) RotateXEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.RotateXEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotateY: Append a Y-axis rotation command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append a Y-axis rotation command to the 2d node.
func (c *node2dBase) RotateY(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.RotateY(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// RotateYEasingAt: Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
func (c *node2dBase) RotateYEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.RotateYEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Scale: Append a uniform scale command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append a uniform scale command to the 2d node.
func (c *node2dBase) Scale(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.Scale(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleEasingAt: Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
func (c *node2dBase) ScaleEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ScaleEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleVec: Append a per-axis scale command to the 2d node.
//
// ctx: The request context.
// options: A vector command request for a 2D node.
//
// returns: Append a per-axis scale command to the 2d node.
func (c *node2dBase) ScaleVec(ctx context.Context, options osbClient.Node2dVectorCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dVectorCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.ScaleVec(ctx).Node2dVectorCommandRequest(*body).Execute()
	return resp, err
}

// ScaleVecEasingAt: Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
func (c *node2dBase) ScaleVecEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ScaleVecEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleX: Append an X-axis scale command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append an X-axis scale command to the 2d node.
func (c *node2dBase) ScaleX(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.ScaleX(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleXEasingAt: Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
func (c *node2dBase) ScaleXEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ScaleXEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleY: Append a Y-axis scale command to the 2d node.
//
// ctx: The request context.
// options: A scalar command request for a 2D node.
//
// returns: Append a Y-axis scale command to the 2d node.
func (c *node2dBase) ScaleY(ctx context.Context, options osbClient.Node2dScalarCommandOptions) (*http.Response, error) {
	body := osb.NewNode2dScalarCommandRequest(options.Start, options.StartTime)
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.ScaleY(ctx).Node2dScalarCommandRequest(*body).Execute()
	return resp, err
}

// ScaleYEasingAt: Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
func (c *node2dBase) ScaleYEasingAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ScaleYEasingAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// SetName: Set the 2d node's display name.
//
// ctx: The request context.
// options: A node name update request.
//
// returns: Set the 2d node's display name.
func (c *node2dBase) SetName(ctx context.Context, options osbClient.Node2dNameOptions) (*http.Response, error) {
	body := osb.NewNode2dNameRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	_, resp, err := c.api.SetName(ctx).Node2dNameRequest(*body).Execute()
	return resp, err
}

// StartLoopGroup: Start a loop command group on the 2d node.
//
// ctx: The request context.
// options: A node loop-group start request.
//
// returns: Start a loop command group on the 2d node.
func (c *node2dBase) StartLoopGroup(ctx context.Context, options osbClient.Node2dLoopOptions) (*http.Response, error) {
	body := osb.NewNode2dLoopRequest()
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.StartLoopGroup(ctx).Node2dLoopRequest(*body).Execute()
	return resp, err
}

// StartTriggerGroup: Start a trigger command group on the 2d node.
//
// ctx: The request context.
// options: A node trigger-group start request.
//
// returns: Start a trigger command group on the 2d node.
func (c *node2dBase) StartTriggerGroup(ctx context.Context, options osbClient.Node2dTriggerOptions) (*http.Response, error) {
	body := osb.NewNode2dTriggerRequest()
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.StartTriggerGroup(ctx).Node2dTriggerRequest(*body).Execute()
	return resp, err
}

// StateAt: Sample the 2d node's transform and object state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: Sample the 2d node's transform and object state at a time.
func (c *node2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osb.Node2dState, *http.Response, error) {
	body := osb.NewObject2dStateRequest(runtimeBindingValue[osb.Node2d](c.value), options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}
