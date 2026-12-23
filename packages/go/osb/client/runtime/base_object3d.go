package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// object3dBase is the abstract generated base client for Object3d.
type object3dBase struct {
	api         *osb.Object3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newObject3dBase(api *osb.Object3dService, session *osb.ClientSession, owns bool, values ...any) *object3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &object3dBase{api: api, session: session, ownsSession: owns, value: value}
}

// Close releases this client's native bridge if it owns one.
func (c *object3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *object3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// StateAt: Sample a 3D object node's world transform, opacity and depth state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: The sampled 3D object state
func (c *object3dBase) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osb.Object3dState, *http.Response, error) {
	body := osb.NewObject3dStateRequest(runtimeBindingValue[osb.Node3d](c.value), options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}

// AddChild: Append a child object to a 3D parent object and return the updated object.
//
// ctx: The request context.
// options: Append a child to a 3D object.
//
// returns: Append a child object to a 3D parent object and return the updated object.
func (c *object3dBase) AddChild(ctx context.Context, options osbClient.Object3dAddChildOptions) (*Object3d, *http.Response, error) {
	body := osb.NewObject3dAddChildRequest(options.Child, runtimeBindingValue[osb.Object3d](c.value))
	value, resp, err := c.api.AddChild(ctx).Object3dAddChildRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object3d", value).(*Object3d), resp, nil
}

// AddChildren: Append several children to a 3D parent object and return the updated object.
//
// ctx: The request context.
// options: Append several children to a 3D object.
//
// returns: Append several children to a 3D parent object and return the updated object.
func (c *object3dBase) AddChildren(ctx context.Context, options osbClient.Object3dAddChildrenOptions) (*Object3d, *http.Response, error) {
	body := osb.NewObject3dAddChildrenRequest(options.Children, runtimeBindingValue[osb.Object3d](c.value))
	value, resp, err := c.api.AddChildren(ctx).Object3dAddChildrenRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object3d", value).(*Object3d), resp, nil
}

// AnchorAt: Sample the 2D (3D) object's local anchor at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's local anchor at a time.
func (c *object3dBase) AnchorAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AnchorAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// AnchorXAt: Sample the 3D object's local X anchor at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local X anchor at a time.
func (c *object3dBase) AnchorXAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AnchorXAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AnchorYAt: Sample the 3D object's local Y anchor at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local Y anchor at a time.
func (c *object3dBase) AnchorYAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AnchorYAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AnchorZAt: Sample the 3D object's local Z anchor at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local Z anchor at a time.
func (c *object3dBase) AnchorZAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.AnchorZAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Color: Apply a color command to the 2D (3D) object and its descendants.
//
// ctx: The request context.
// options: A 3D object color mutation request.
//
// returns: Apply a color command to the 2D (3D) object and its descendants.
func (c *object3dBase) Color(ctx context.Context, options osbClient.Object3dColorOptions) (*http.Response, error) {
	body := osb.NewObject3dColorRequest(options.StartTime)
	if options.Color != nil {
		body.SetColor(*options.Color)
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
	_, resp, err := c.api.Color(ctx).Object3dColorRequest(*body).Execute()
	return resp, err
}

// ColorAt: Sample the 2D (3D) object's color at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's color at a time.
func (c *object3dBase) ColorAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ColorAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorEasingAt: Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
func (c *object3dBase) ColorEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ColorEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ColorHsb: Apply a color-HSB command to the 2D (3D) object and its descendants.
//
// ctx: The request context.
// options: A 3D object color mutation request.
//
// returns: Apply a color-HSB command to the 2D (3D) object and its descendants.
func (c *object3dBase) ColorHsb(ctx context.Context, options osbClient.Object3dColorOptions) (*http.Response, error) {
	body := osb.NewObject3dColorRequest(options.StartTime)
	if options.Color != nil {
		body.SetColor(*options.Color)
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
	_, resp, err := c.api.ColorHsb(ctx).Object3dColorRequest(*body).Execute()
	return resp, err
}

// ColorHsbAt: Sample the 2D (3D) object's color-HSB value at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's color-HSB value at a time.
func (c *object3dBase) ColorHsbAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ColorHsbAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorHsbEasingAt: Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
func (c *object3dBase) ColorHsbEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ColorHsbEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Configure: Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 3D object's static configuration and return its information. Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
//
// returns: Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *object3dBase) Configure(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Object3dInfo, *http.Response, error) {
	body := osb.NewObject3dConfigureRequest()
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
	return c.api.Configure(ctx).Object3dConfigureRequest(*body).Execute()
}

// Fade: Apply an opacity fade command to the 2D (3D) object and its descendants.
//
// ctx: The request context.
// options: A 3D object fade-opacity mutation request.
//
// returns: Apply an opacity fade command to the 2D (3D) object and its descendants.
func (c *object3dBase) Fade(ctx context.Context, options osbClient.Object3dFadeOptions) (*http.Response, error) {
	body := osb.NewObject3dFadeRequest(options.StartTime)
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
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	_, resp, err := c.api.Fade(ctx).Object3dFadeRequest(*body).Execute()
	return resp, err
}

// FadeEasingAt: Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
func (c *object3dBase) FadeEasingAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.FadeEasingAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// GetChild: Return the child at an index of a 3D parent object, such as one unit of a text.
//
// ctx: The request context.
// options: Look up a child of a 3D object by index.
//
// returns: Return the child at an index of a 3D parent object, such as one unit of a text.
func (c *object3dBase) GetChild(ctx context.Context, options osbClient.Object3dGetChildOptions) (*Node3d, *http.Response, error) {
	body := osb.NewObject3dGetChildRequest(options.Index, runtimeBindingValue[osb.Object3d](c.value))
	value, resp, err := c.api.GetChild(ctx).Object3dGetChildRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// Info: Return the 2D (3D) object's identity, hierarchy and configuration information.
//
// ctx: The request context.
//
// returns: Return the 2D (3D) object's identity, hierarchy and configuration information.
func (c *object3dBase) Info(ctx context.Context) (*osb.Object3dInfo, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.Info(ctx).Object3dRequest(*body).Execute()
}

// IsActive: Return whether the 2D (3D) object has active commands at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return whether the 2D (3D) object has active commands at a time.
func (c *object3dBase) IsActive(ctx context.Context, options osbClient.Object3dTimeOptions) (bool, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.IsActive(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// OpacityAt: Sample the 2D (3D) object's opacity at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's opacity at a time.
func (c *object3dBase) OpacityAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.OpacityAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Parent: Return the 2D (3D) object's parent in its scene tree, when present.
//
// ctx: The request context.
// options: A request for the current object's parent in a tree.
//
// returns: Return the 2D (3D) object's parent in its scene tree, when present.
func (c *object3dBase) Parent(ctx context.Context, options osbClient.ParentOptions) (*osb.OptionalObject3dResult, *http.Response, error) {
	body := osb.NewParentRequest()
	if c.value != nil {
		body.SetChild3d(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Scene != nil {
		body.SetScene(*options.Scene)
	}
	if options.Scene3d != nil {
		body.SetScene3d(*options.Scene3d)
	}
	return c.api.Parent(ctx).ParentRequest(*body).Execute()
}

// PositionAt: Sample the 2D (3D) object's local position at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's local position at a time.
func (c *object3dBase) PositionAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.PositionAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// PositionXAt: Sample the 3D object's local X position at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local X position at a time.
func (c *object3dBase) PositionXAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.PositionXAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// PositionYAt: Sample the 3D object's local Y position at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local Y position at a time.
func (c *object3dBase) PositionYAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.PositionYAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// PositionZAt: Sample the 3D object's local Z position at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local Z position at a time.
func (c *object3dBase) PositionZAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.PositionZAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RemoveChild: Remove a child by index from a 3D parent object and return the updated object.
//
// ctx: The request context.
// options: Remove a child from a 3D object by index.
//
// returns: Remove a child by index from a 3D parent object and return the updated object.
func (c *object3dBase) RemoveChild(ctx context.Context, options osbClient.Object3dRemoveChildOptions) (*Object3d, *http.Response, error) {
	body := osb.NewObject3dRemoveChildRequest(options.Index, runtimeBindingValue[osb.Object3d](c.value))
	value, resp, err := c.api.RemoveChild(ctx).Object3dRemoveChildRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object3d", value).(*Object3d), resp, nil
}

// RemoveChildren: Remove several children by index from a 3D parent object and return the updated object.
//
// ctx: The request context.
// options: Remove several children from a 3D object by index.
//
// returns: Remove several children by index from a 3D parent object and return the updated object.
func (c *object3dBase) RemoveChildren(ctx context.Context, options osbClient.Object3dRemoveChildrenOptions) (*Object3d, *http.Response, error) {
	body := osb.NewObject3dRemoveChildrenRequest(options.Indexes, runtimeBindingValue[osb.Object3d](c.value))
	value, resp, err := c.api.RemoveChildren(ctx).Object3dRemoveChildrenRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object3d", value).(*Object3d), resp, nil
}

// RotationAt: Sample the 2D (3D) object's local rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's local rotation at a time.
func (c *object3dBase) RotationAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotationAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotationXAt: Sample the 3D object's local X rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local X rotation at a time.
func (c *object3dBase) RotationXAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotationXAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotationYAt: Sample the 3D object's local Y rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local Y rotation at a time.
func (c *object3dBase) RotationYAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotationYAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotationZAt: Sample the 3D object's local Z rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local Z rotation at a time.
func (c *object3dBase) RotationZAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.RotationZAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleAt: Sample the 2D (3D) object's local scale at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's local scale at a time.
func (c *object3dBase) ScaleAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ScaleXAt: Sample the 3D object's local X scale at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local X scale at a time.
func (c *object3dBase) ScaleXAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleXAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleYAt: Sample the 3D object's local Y scale at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local Y scale at a time.
func (c *object3dBase) ScaleYAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleYAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleZAt: Sample the 3D object's local Z scale at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3D object's local Z scale at a time.
func (c *object3dBase) ScaleZAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ScaleZAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// SetExclude: Set whether the 2D (3D) object is excluded from output.
//
// ctx: The request context.
// options: A 3D object exclusion mutation request.
//
// returns: Set whether the 2D (3D) object is excluded from output.
func (c *object3dBase) SetExclude(ctx context.Context, options osbClient.Object3dExcludeOptions) (*http.Response, error) {
	body := osb.NewObject3dExcludeRequest(options.Exclude, runtimeBindingValue[osb.Object3d](c.value))
	_, resp, err := c.api.SetExclude(ctx).Object3dExcludeRequest(*body).Execute()
	return resp, err
}

// TimeRange: Return the 2D (3D) object subtree's keyframed time span.
//
// ctx: The request context.
//
// returns: Return the 2D (3D) object subtree's keyframed time span.
func (c *object3dBase) TimeRange(ctx context.Context) (*osb.TimeRangeResult, *http.Response, error) {
	body := osb.NewObject3dTimeRangeRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.TimeRange(ctx).Object3dTimeRangeRequest(*body).Execute()
}

// WorldAnchorAt: Sample the 2D (3D) object's world anchor at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's world anchor at a time.
func (c *object3dBase) WorldAnchorAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.WorldAnchorAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldColorAt: Sample the 2D (3D) object's world color at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's world color at a time.
func (c *object3dBase) WorldColorAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.WorldColorAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldOpacityAt: Sample the 2D (3D) object's world opacity at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's world opacity at a time.
func (c *object3dBase) WorldOpacityAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.WorldOpacityAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// WorldPositionAt: Sample the 2D (3D) object's world position at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's world position at a time.
func (c *object3dBase) WorldPositionAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.WorldPositionAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldRotationAt: Sample the 2D (3D) object's world rotation at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's world rotation at a time.
func (c *object3dBase) WorldRotationAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.WorldRotationAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldScaleAt: Sample the 2D (3D) object's world scale at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 2D (3D) object's world scale at a time.
func (c *object3dBase) WorldScaleAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.WorldScaleAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
