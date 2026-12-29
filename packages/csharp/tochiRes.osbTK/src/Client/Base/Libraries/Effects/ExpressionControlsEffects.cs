#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ExpressionControlsEffects` base client.
/// </summary>
public abstract class ExpressionControlsEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ExpressionControlsEffects` API client bound to the stateless native bridge.</summary>
    protected static ExpressionControlsEffectsAPI Api =>
        new ExpressionControlsEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="point">3D Point.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DPointControl(Model.Vector3 point) =>
        Create3DPointControl(new Create3DPointControlOptions { Point = point });

    /// <summary>
    /// Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `3D Point Control` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DPointControl(Create3DPointControlOptions options) => Api.Create3DPointControl(new Model.Create3DPointControlRequest(point: options.Point));

    /// <summary>
    /// Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="angle">Angle.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAngleControl(double? angle) =>
        CreateAngleControl(new CreateAngleControlOptions { Angle = angle });

    /// <summary>
    /// Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Angle Control` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAngleControl(CreateAngleControlOptions options) => Api.CreateAngleControl(new Model.CreateAngleControlRequest(angle: options.Angle));

    /// <summary>
    /// Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="checkbox">Checkbox.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCheckboxControl(bool? checkbox) =>
        CreateCheckboxControl(new CreateCheckboxControlOptions { Checkbox = checkbox });

    /// <summary>
    /// Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Checkbox Control` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCheckboxControl(CreateCheckboxControlOptions options) => Api.CreateCheckboxControl(new Model.CreateCheckboxControlRequest(checkbox: options.Checkbox));

    /// <summary>
    /// Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="color">Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorControl(Model.Color4 color) =>
        CreateColorControl(new CreateColorControlOptions { Color = color });

    /// <summary>
    /// Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Control` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorControl(CreateColorControlOptions options) => Api.CreateColorControl(new Model.CreateColorControlRequest(color: options.Color));

    /// <summary>
    /// Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="menu">Menu (0: Item 1, 1: Item 2, 2: Item 3).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDropdownMenuControl(int? menu) =>
        CreateDropdownMenuControl(new CreateDropdownMenuControlOptions { Menu = menu });

    /// <summary>
    /// Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Dropdown Menu Control` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDropdownMenuControl(CreateDropdownMenuControlOptions options) => Api.CreateDropdownMenuControl(new Model.CreateDropdownMenuControlRequest(menu: options.Menu));

    /// <summary>
    /// Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="layer">Layer.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLayerControl(int? layer) =>
        CreateLayerControl(new CreateLayerControlOptions { Layer = layer });

    /// <summary>
    /// Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Layer Control` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLayerControl(CreateLayerControlOptions options) => Api.CreateLayerControl(new Model.CreateLayerControlRequest(layer: options.Layer));

    /// <summary>
    /// Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="point">Point.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePointControl(Model.Vector2 point) =>
        CreatePointControl(new CreatePointControlOptions { Point = point });

    /// <summary>
    /// Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Point Control` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePointControl(CreatePointControlOptions options) => Api.CreatePointControl(new Model.CreatePointControlRequest(point: options.Point));

    /// <summary>
    /// Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="slider">Slider [range -1000000..1000000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSliderControl(double? slider) =>
        CreateSliderControl(new CreateSliderControlOptions { Slider = slider });

    /// <summary>
    /// Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Slider Control` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSliderControl(CreateSliderControlOptions options) => Api.CreateSliderControl(new Model.CreateSliderControlRequest(slider: options.Slider));

    /// <summary>
    /// Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="configuration">Configuration (0: Stereo Pair (Left &amp; Right), 1: Center &amp; Right, 2: Center &amp; Left).</param>
    /// <param name="sceneDepth">Stereo Scene Depth [range 0..100].</param>
    /// <param name="convergence">Enable Convergence.</param>
    /// <param name="convergenceOf">Convergence Of (0: Camera Point of Interest, 1: Camera Zoom Plane).</param>
    /// <param name="zOffset">Convergence Z Offset [range -100000..100000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStereo3DControls(int? configuration, double? sceneDepth, bool? convergence, int? convergenceOf, double? zOffset) =>
        CreateStereo3DControls(new CreateStereo3DControlsOptions { Configuration = configuration, SceneDepth = sceneDepth, Convergence = convergence, ConvergenceOf = convergenceOf, ZOffset = zOffset });

    /// <summary>
    /// Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Stereo 3D Controls` Expression Controls effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStereo3DControls(CreateStereo3DControlsOptions options) => Api.CreateStereo3DControls(new Model.CreateStereo3DControlsRequest(varConfiguration: options.Configuration, convergence: options.Convergence, convergenceOf: options.ConvergenceOf, sceneDepth: options.SceneDepth, zOffset: options.ZOffset));
}
