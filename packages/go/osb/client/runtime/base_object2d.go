package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// object2dBase is the abstract generated base client for Object2d.
type object2dBase struct {
	api         *osb.Object2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newObject2dBase(api *osb.Object2dService, session *osb.ClientSession, owns bool, values ...any) *object2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &object2dBase{api: api, session: session, ownsSession: owns, value: value}
}

// Close releases this client's native bridge if it owns one.
func (c *object2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *object2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// StateAt: Sample a 2D object node's transform, opacity and color state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: The sampled 2D object state
func (c *object2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osb.Object2dState, *http.Response, error) {
	body := osb.NewObject2dStateRequest(runtimeBindingValue[osb.Node2d](c.value), options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}

// AddChild: Append a child object to a 2D parent object and return the updated object.
//
// ctx: The request context.
// options: Append a child to a 2D object.
//
// returns: Append a child object to a 2D parent object and return the updated object.
func (c *object2dBase) AddChild(ctx context.Context, options osbClient.Object2dAddChildOptions) (*Object2d, *http.Response, error) {
	body := osb.NewObject2dAddChildRequest(options.Child, runtimeBindingValue[osb.Object2d](c.value))
	value, resp, err := c.api.AddChild(ctx).Object2dAddChildRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object2d", value).(*Object2d), resp, nil
}

// AddChildren: Append several children to a 2D parent object and return the updated object.
//
// ctx: The request context.
// options: Append several children to a 2D object.
//
// returns: Append several children to a 2D parent object and return the updated object.
func (c *object2dBase) AddChildren(ctx context.Context, options osbClient.Object2dAddChildrenOptions) (*Object2d, *http.Response, error) {
	body := osb.NewObject2dAddChildrenRequest(options.Children, runtimeBindingValue[osb.Object2d](c.value))
	value, resp, err := c.api.AddChildren(ctx).Object2dAddChildrenRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object2d", value).(*Object2d), resp, nil
}

// AnchorAt: Sample the 2D object's local anchor at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's local anchor at a time.
func (c *object2dBase) AnchorAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.AnchorAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Color: Apply a color command to the 2D object and its descendants.
//
// ctx: The request context.
// options: A 2D object color mutation request.
//
// returns: Apply a color command to the 2D object and its descendants.
func (c *object2dBase) Color(ctx context.Context, options osbClient.Object2dColorOptions) (*http.Response, error) {
	body := osb.NewObject2dColorRequest()
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Color(ctx).Object2dColorRequest(*body).Execute()
	return resp, err
}

// ColorAt: Sample the 2D object's color at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's color at a time.
func (c *object2dBase) ColorAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ColorAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorHsb: Apply a color-HSB command to the 2D object and its descendants.
//
// ctx: The request context.
// options: A 2D object color mutation request.
//
// returns: Apply a color-HSB command to the 2D object and its descendants.
func (c *object2dBase) ColorHsb(ctx context.Context, options osbClient.Object2dColorOptions) (*http.Response, error) {
	body := osb.NewObject2dColorRequest()
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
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
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.ColorHsb(ctx).Object2dColorRequest(*body).Execute()
	return resp, err
}

// ColorHsbAt: Sample the 2D object's color-HSB value at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's color-HSB value at a time.
func (c *object2dBase) ColorHsbAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ColorHsbAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Configure: Configure the 2D object's state, flags and children and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Configure the 2D object's state, flags and children and return its information.
func (c *object2dBase) Configure(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Object2dInfo, *http.Response, error) {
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

// Fade: Apply an opacity fade command to the 2D object and its descendants.
//
// ctx: The request context.
// options: A 2D object fade-opacity mutation request.
//
// returns: Apply an opacity fade command to the 2D object and its descendants.
func (c *object2dBase) Fade(ctx context.Context, options osbClient.Object2dFadeOptions) (*http.Response, error) {
	body := osb.NewObject2dFadeRequest()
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
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Fade(ctx).Object2dFadeRequest(*body).Execute()
	return resp, err
}

// Info: Return the 2D object's identity, hierarchy and configuration information.
//
// ctx: The request context.
//
// returns: Return the 2D object's identity, hierarchy and configuration information.
func (c *object2dBase) Info(ctx context.Context) (*osb.Object2dInfo, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.Info(ctx).Object2dRequest(*body).Execute()
}

// IsActive: Return whether the 2D object has active commands at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return whether the 2D object has active commands at a time.
func (c *object2dBase) IsActive(ctx context.Context, options osbClient.Object2dTimeOptions) (bool, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.IsActive(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// OpacityAt: Sample the 2D object's opacity at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's opacity at a time.
func (c *object2dBase) OpacityAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.OpacityAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Parent: Return the 2D object's parent in its scene tree, when present.
//
// ctx: The request context.
// options: A request for the current object's parent in a tree.
//
// returns: Return the 2D object's parent in its scene tree, when present.
func (c *object2dBase) Parent(ctx context.Context, options osbClient.ParentOptions) (*osb.OptionalObject2dResult, *http.Response, error) {
	body := osb.NewParentRequest()
	if c.value != nil {
		body.SetChild(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Scene != nil {
		body.SetScene(*options.Scene)
	}
	if options.Scene3d != nil {
		body.SetScene3d(*options.Scene3d)
	}
	return c.api.Parent(ctx).ParentRequest(*body).Execute()
}

// PositionAt: Sample the 2D object's local position at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's local position at a time.
func (c *object2dBase) PositionAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.PositionAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RemoveChild: Remove a child by index from a 2D parent object and return the updated object.
//
// ctx: The request context.
// options: Remove a child from a 2D object by index.
//
// returns: Remove a child by index from a 2D parent object and return the updated object.
func (c *object2dBase) RemoveChild(ctx context.Context, options osbClient.Object2dRemoveChildOptions) (*Object2d, *http.Response, error) {
	body := osb.NewObject2dRemoveChildRequest(options.Index, runtimeBindingValue[osb.Object2d](c.value))
	value, resp, err := c.api.RemoveChild(ctx).Object2dRemoveChildRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object2d", value).(*Object2d), resp, nil
}

// RemoveChildren: Remove several children by index from a 2D parent object and return the updated object.
//
// ctx: The request context.
// options: Remove several children from a 2D object by index.
//
// returns: Remove several children by index from a 2D parent object and return the updated object.
func (c *object2dBase) RemoveChildren(ctx context.Context, options osbClient.Object2dRemoveChildrenOptions) (*Object2d, *http.Response, error) {
	body := osb.NewObject2dRemoveChildrenRequest(options.Indexes, runtimeBindingValue[osb.Object2d](c.value))
	value, resp, err := c.api.RemoveChildren(ctx).Object2dRemoveChildrenRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object2d", value).(*Object2d), resp, nil
}

// RotationAt: Sample the 2D object's local rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's local rotation at a time.
func (c *object2dBase) RotationAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.RotationAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleAt: Sample the 2D object's local scale at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's local scale at a time.
func (c *object2dBase) ScaleAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ScaleAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// SetExclude: Set whether the 2D object is excluded from output.
//
// ctx: The request context.
// options: A 2D object exclusion mutation request.
//
// returns: Set whether the 2D object is excluded from output.
func (c *object2dBase) SetExclude(ctx context.Context, options osbClient.Object2dExcludeOptions) (*http.Response, error) {
	body := osb.NewObject2dExcludeRequest(options.Exclude, runtimeBindingValue[osb.Object2d](c.value))
	_, resp, err := c.api.SetExclude(ctx).Object2dExcludeRequest(*body).Execute()
	return resp, err
}

// SetInitialState: Update the 2D object's initial state and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Update the 2D object's initial state and return its information.
func (c *object2dBase) SetInitialState(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Object2dInfo, *http.Response, error) {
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

// TimeRange: Return the 2D object subtree's keyframed time span.
//
// ctx: The request context.
//
// returns: Return the 2D object subtree's keyframed time span.
func (c *object2dBase) TimeRange(ctx context.Context) (*osb.TimeRangeResult, *http.Response, error) {
	body := osb.NewObject2dTimeRangeRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.TimeRange(ctx).Object2dTimeRangeRequest(*body).Execute()
}

// WorldAnchorAt: Sample the 2D object's world anchor at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's world anchor at a time.
func (c *object2dBase) WorldAnchorAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.WorldAnchorAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldColorAt: Sample the 2D object's world color at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's world color at a time.
func (c *object2dBase) WorldColorAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.WorldColorAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldOpacityAt: Sample the 2D object's world opacity at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's world opacity at a time.
func (c *object2dBase) WorldOpacityAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.WorldOpacityAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// WorldPositionAt: Sample the 2D object's world position at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's world position at a time.
func (c *object2dBase) WorldPositionAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.WorldPositionAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldRotationAt: Sample the 2D object's world rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's world rotation at a time.
func (c *object2dBase) WorldRotationAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.WorldRotationAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// WorldScaleAt: Sample the 2D object's world scale at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2D object's world scale at a time.
func (c *object2dBase) WorldScaleAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.WorldScaleAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
