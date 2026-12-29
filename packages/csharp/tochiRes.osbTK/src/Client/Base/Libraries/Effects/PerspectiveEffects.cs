#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `PerspectiveEffects` base client.
/// </summary>
public abstract class PerspectiveEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `PerspectiveEffects` API client bound to the stateless native bridge.</summary>
    protected static PerspectiveEffectsAPI Api =>
        new PerspectiveEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="shotType">Shot Type (0: Fixed Angle of View, 1: Variable Zoom, 2: Specify Angle of View).</param>
    /// <param name="horizontalAngleOfView">Horizontal Angle of View [range 1..170].</param>
    /// <param name="showTrackPoints">Show Track Points (0: 2D Source, 1: 3D Solved).</param>
    /// <param name="renderTrackPoints">Render Track Points.</param>
    /// <param name="trackPointSize">Track Point Size [range 0..1000].</param>
    /// <param name="targetSize">Target Size [range 1..1000].</param>
    /// <param name="advancedSolveMethod">Solve Method (0: Auto Detect, 1: Typical, 2: Mostly Flat Scene, 3: Tripod Pan).</param>
    /// <param name="advancedDetailedAnalysis">Detailed Analysis.</param>
    /// <param name="advancedLensDistortion">Solve Lens Distortion.</param>
    /// <param name="advancedUndistort">Undistort Footage.</param>
    /// <param name="advancedAutoDeletePoints">Auto-delete Points Across Time.</param>
    /// <param name="advancedHideWarningBanner">Hide Warning Banner.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DCameraTracker(int? shotType, double? horizontalAngleOfView, int? showTrackPoints, bool? renderTrackPoints, double? trackPointSize, double? targetSize, int? advancedSolveMethod, bool? advancedDetailedAnalysis, bool? advancedLensDistortion, bool? advancedUndistort, bool? advancedAutoDeletePoints, bool? advancedHideWarningBanner) =>
        Create3DCameraTracker(new Create3DCameraTrackerOptions { ShotType = shotType, HorizontalAngleOfView = horizontalAngleOfView, ShowTrackPoints = showTrackPoints, RenderTrackPoints = renderTrackPoints, TrackPointSize = trackPointSize, TargetSize = targetSize, AdvancedSolveMethod = advancedSolveMethod, AdvancedDetailedAnalysis = advancedDetailedAnalysis, AdvancedLensDistortion = advancedLensDistortion, AdvancedUndistort = advancedUndistort, AdvancedAutoDeletePoints = advancedAutoDeletePoints, AdvancedHideWarningBanner = advancedHideWarningBanner });

    /// <summary>
    /// Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `3D Camera Tracker` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DCameraTracker(Create3DCameraTrackerOptions options) => Api.Create3DCameraTracker(new Model.Create3DCameraTrackerRequest(advancedAutoDeletePoints: options.AdvancedAutoDeletePoints, advancedDetailedAnalysis: options.AdvancedDetailedAnalysis, advancedHideWarningBanner: options.AdvancedHideWarningBanner, advancedLensDistortion: options.AdvancedLensDistortion, advancedSolveMethod: options.AdvancedSolveMethod, advancedUndistort: options.AdvancedUndistort, horizontalAngleOfView: options.HorizontalAngleOfView, renderTrackPoints: options.RenderTrackPoints, shotType: options.ShotType, showTrackPoints: options.ShowTrackPoints, targetSize: options.TargetSize, trackPointSize: options.TrackPointSize));

    /// <summary>
    /// Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="leftView">Left View.</param>
    /// <param name="rightView">Right View.</param>
    /// <param name="sceneConvergence">Scene Convergence [range -1000..1000].</param>
    /// <param name="verticalAlignment">Vertical Alignment [range -1000..1000].</param>
    /// <param name="units">Units (0: Pixels, 1: % of Source).</param>
    /// <param name="leftRightSwap">Swap Left-Right.</param>
    /// <param name="view3d">3D View (0: Stereo Pair (Side by Side), 1: Over Under, 2: Interlace Upper L Lower R, 3: Red Green LR, 4: Red Blue LR, 5: Balanced Colored Red Blue, 6: Balanced Red Green LR, 7: Balanced Red Blue LR, 8: Difference).</param>
    /// <param name="balance">Balance [range 0..20].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DGlasses(int? leftView, int? rightView, double? sceneConvergence, double? verticalAlignment, int? units, bool? leftRightSwap, int? view3d, double? balance) =>
        Create3DGlasses(new Create3DGlassesOptions { LeftView = leftView, RightView = rightView, SceneConvergence = sceneConvergence, VerticalAlignment = verticalAlignment, Units = units, LeftRightSwap = leftRightSwap, View3d = view3d, Balance = balance });

    /// <summary>
    /// Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `3D Glasses` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DGlasses(Create3DGlassesOptions options) => Api.Create3DGlasses(new Model.Create3DGlassesRequest(balance: options.Balance, leftRightSwap: options.LeftRightSwap, leftView: options.LeftView, rightView: options.RightView, sceneConvergence: options.SceneConvergence, units: options.Units, verticalAlignment: options.VerticalAlignment, view3d: options.View3d));

    /// <summary>
    /// Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="edgeThickness">Edge Thickness [range 0..200].</param>
    /// <param name="lightAngle">Light Angle.</param>
    /// <param name="lightColor">Light Color.</param>
    /// <param name="lightIntensity">Light Intensity [range 0..1].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBevelAlpha(double? edgeThickness, double? lightAngle, Model.Color4 lightColor, double? lightIntensity) =>
        CreateBevelAlpha(new CreateBevelAlphaOptions { EdgeThickness = edgeThickness, LightAngle = lightAngle, LightColor = lightColor, LightIntensity = lightIntensity });

    /// <summary>
    /// Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Bevel Alpha` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBevelAlpha(CreateBevelAlphaOptions options) => Api.CreateBevelAlpha(new Model.CreateBevelAlphaRequest(edgeThickness: options.EdgeThickness, lightAngle: options.LightAngle, lightColor: options.LightColor, lightIntensity: options.LightIntensity));

    /// <summary>
    /// Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="edgeThickness">Edge Thickness [range 0..0.5].</param>
    /// <param name="lightAngle">Light Angle.</param>
    /// <param name="lightColor">Light Color.</param>
    /// <param name="lightIntensity">Light Intensity [range 0..1].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBevelEdges(double? edgeThickness, double? lightAngle, Model.Color4 lightColor, double? lightIntensity) =>
        CreateBevelEdges(new CreateBevelEdgesOptions { EdgeThickness = edgeThickness, LightAngle = lightAngle, LightColor = lightColor, LightIntensity = lightIntensity });

    /// <summary>
    /// Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Bevel Edges` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBevelEdges(CreateBevelEdgesOptions options) => Api.CreateBevelEdges(new Model.CreateBevelEdgesRequest(edgeThickness: options.EdgeThickness, lightAngle: options.LightAngle, lightColor: options.LightColor, lightIntensity: options.LightIntensity));

    /// <summary>
    /// Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..30000].</param>
    /// <param name="position">Position.</param>
    /// <param name="positionZ">Position Z [range -10000..10000].</param>
    /// <param name="rotation">Rotation.</param>
    /// <param name="rotationX">Rotation X.</param>
    /// <param name="rotationY">Rotation Y.</param>
    /// <param name="rotationZ">Rotation Z.</param>
    /// <param name="rotationOrder">Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).</param>
    /// <param name="render">Render (0: Full, 1: Outside, 2: Inside).</param>
    /// <param name="lightIntensity">Light Intensity [range 0..400].</param>
    /// <param name="lightColor">Light Color.</param>
    /// <param name="lightHeight">Light Height [range -90..90].</param>
    /// <param name="lightDirection">Light Direction.</param>
    /// <param name="ambient">Ambient [range 0..200].</param>
    /// <param name="diffuse">Diffuse [range 0..200].</param>
    /// <param name="specular">Specular [range 0..200].</param>
    /// <param name="roughness">Roughness [range 0.001..0.5].</param>
    /// <param name="metal">Metal [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCylinderWrap(double? radius, Model.Vector2 position, double? positionZ, double? rotation, double? rotationX, double? rotationY, double? rotationZ, int? rotationOrder, int? render, double? lightIntensity, Model.Color4 lightColor, double? lightHeight, double? lightDirection, double? ambient, double? diffuse, double? specular, double? roughness, double? metal) =>
        CreateCylinderWrap(new CreateCylinderWrapOptions { Radius = radius, Position = position, PositionZ = positionZ, Rotation = rotation, RotationX = rotationX, RotationY = rotationY, RotationZ = rotationZ, RotationOrder = rotationOrder, Render = render, LightIntensity = lightIntensity, LightColor = lightColor, LightHeight = lightHeight, LightDirection = lightDirection, Ambient = ambient, Diffuse = diffuse, Specular = specular, Roughness = roughness, Metal = metal });

    /// <summary>
    /// Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Cylinder Wrap` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCylinderWrap(CreateCylinderWrapOptions options) => Api.CreateCylinderWrap(new Model.CreateCylinderWrapRequest(ambient: options.Ambient, diffuse: options.Diffuse, lightColor: options.LightColor, lightDirection: options.LightDirection, lightHeight: options.LightHeight, lightIntensity: options.LightIntensity, metal: options.Metal, position: options.Position, positionZ: options.PositionZ, radius: options.Radius, render: options.Render, rotation: options.Rotation, rotationOrder: options.RotationOrder, rotationX: options.RotationX, rotationY: options.RotationY, rotationZ: options.RotationZ, roughness: options.Roughness, specular: options.Specular));

    /// <summary>
    /// Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="color">Shadow Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="direction">Direction.</param>
    /// <param name="distance">Distance [range 0..32000].</param>
    /// <param name="softness">Softness [range 0..30000].</param>
    /// <param name="shadowOnly">Shadow Only.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDropShadow(Model.Color4 color, double? opacity, double? direction, double? distance, double? softness, bool? shadowOnly) =>
        CreateDropShadow(new CreateDropShadowOptions { Color = color, Opacity = opacity, Direction = direction, Distance = distance, Softness = softness, ShadowOnly = shadowOnly });

    /// <summary>
    /// Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Drop Shadow` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDropShadow(CreateDropShadowOptions options) => Api.CreateDropShadow(new Model.CreateDropShadowRequest(color: options.Color, direction: options.Direction, distance: options.Distance, opacity: options.Opacity, shadowOnly: options.ShadowOnly, softness: options.Softness));

    /// <summary>
    /// Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="environment">Environment.</param>
    /// <param name="mapping">Mapping (0: Spherical, 1: Probe, 2: Vertical Cross).</param>
    /// <param name="horizontalPan">Horizontal Pan.</param>
    /// <param name="filterEnvironment">Filter Environment.</param>
    /// <param name="height">Height [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEnvironmentMap(int? environment, int? mapping, double? horizontalPan, bool? filterEnvironment, double? height) =>
        CreateEnvironmentMap(new CreateEnvironmentMapOptions { Environment = environment, Mapping = mapping, HorizontalPan = horizontalPan, FilterEnvironment = filterEnvironment, Height = height });

    /// <summary>
    /// Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Environment Map` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEnvironmentMap(CreateEnvironmentMapOptions options) => Api.CreateEnvironmentMap(new Model.CreateEnvironmentMapRequest(varEnvironment: options.Environment, filterEnvironment: options.FilterEnvironment, height: options.Height, horizontalPan: options.HorizontalPan, mapping: options.Mapping));

    /// <summary>
    /// Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="color">Shadow Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="lightSource">Light Source.</param>
    /// <param name="projectionDistance">Projection Distance [range 0..1000].</param>
    /// <param name="softness">Softness [range 0..1000].</param>
    /// <param name="render">Render (0: Regular, 1: Glass Edge).</param>
    /// <param name="colorInfluence">Color Influence [range 0..100].</param>
    /// <param name="shadowOnly">Shadow Only.</param>
    /// <param name="resizeLayer">Resize Layer.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialShadow(Model.Color4 color, double? opacity, Model.Vector2 lightSource, double? projectionDistance, double? softness, int? render, double? colorInfluence, bool? shadowOnly, bool? resizeLayer) =>
        CreateRadialShadow(new CreateRadialShadowOptions { Color = color, Opacity = opacity, LightSource = lightSource, ProjectionDistance = projectionDistance, Softness = softness, Render = render, ColorInfluence = colorInfluence, ShadowOnly = shadowOnly, ResizeLayer = resizeLayer });

    /// <summary>
    /// Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Radial Shadow` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialShadow(CreateRadialShadowOptions options) => Api.CreateRadialShadow(new Model.CreateRadialShadowRequest(color: options.Color, colorInfluence: options.ColorInfluence, lightSource: options.LightSource, opacity: options.Opacity, projectionDistance: options.ProjectionDistance, render: options.Render, resizeLayer: options.ResizeLayer, shadowOnly: options.ShadowOnly, softness: options.Softness));

    /// <summary>
    /// Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..4000].</param>
    /// <param name="offset">Offset.</param>
    /// <param name="rotationX">Rotation X.</param>
    /// <param name="rotationY">Rotation Y.</param>
    /// <param name="rotationZ">Rotation Z.</param>
    /// <param name="rotationOrder">Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).</param>
    /// <param name="render">Render (0: Full, 1: Outside, 2: Inside).</param>
    /// <param name="lightIntensity">Light Intensity [range 0..400].</param>
    /// <param name="lightColor">Light Color.</param>
    /// <param name="lightHeight">Light Height [range -90..90].</param>
    /// <param name="lightDirection">Light Direction.</param>
    /// <param name="ambient">Ambient [range 0..200].</param>
    /// <param name="diffuse">Diffuse [range 0..200].</param>
    /// <param name="specular">Specular [range 0..200].</param>
    /// <param name="roughness">Roughness [range 0.001..0.5].</param>
    /// <param name="metal">Metal [range 0..100].</param>
    /// <param name="reflective">Reflective [range 0..100].</param>
    /// <param name="reflectionMap">Reflection Map.</param>
    /// <param name="internalShadows">Internal Shadows [range 0..100].</param>
    /// <param name="transparencyFalloff">Transparency Falloff [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSphereWrap(double? radius, Model.Vector2 offset, double? rotationX, double? rotationY, double? rotationZ, int? rotationOrder, int? render, double? lightIntensity, Model.Color4 lightColor, double? lightHeight, double? lightDirection, double? ambient, double? diffuse, double? specular, double? roughness, double? metal, double? reflective, int? reflectionMap, double? internalShadows, double? transparencyFalloff) =>
        CreateSphereWrap(new CreateSphereWrapOptions { Radius = radius, Offset = offset, RotationX = rotationX, RotationY = rotationY, RotationZ = rotationZ, RotationOrder = rotationOrder, Render = render, LightIntensity = lightIntensity, LightColor = lightColor, LightHeight = lightHeight, LightDirection = lightDirection, Ambient = ambient, Diffuse = diffuse, Specular = specular, Roughness = roughness, Metal = metal, Reflective = reflective, ReflectionMap = reflectionMap, InternalShadows = internalShadows, TransparencyFalloff = transparencyFalloff });

    /// <summary>
    /// Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Sphere Wrap` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSphereWrap(CreateSphereWrapOptions options) => Api.CreateSphereWrap(new Model.CreateSphereWrapRequest(ambient: options.Ambient, diffuse: options.Diffuse, internalShadows: options.InternalShadows, lightColor: options.LightColor, lightDirection: options.LightDirection, lightHeight: options.LightHeight, lightIntensity: options.LightIntensity, metal: options.Metal, offset: options.Offset, radius: options.Radius, reflectionMap: options.ReflectionMap, reflective: options.Reflective, render: options.Render, rotationOrder: options.RotationOrder, rotationX: options.RotationX, rotationY: options.RotationY, rotationZ: options.RotationZ, roughness: options.Roughness, specular: options.Specular, transparencyFalloff: options.TransparencyFalloff));

    /// <summary>
    /// Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="from">From.</param>
    /// <param name="to">To.</param>
    /// <param name="height">Height [range 0..1000].</param>
    /// <param name="coneAngle">Cone Angle [range 0.1..89.9].</param>
    /// <param name="edgeSoftness">Edge Softness [range 0..100].</param>
    /// <param name="color">Color.</param>
    /// <param name="intensity">Intensity [range 0..400].</param>
    /// <param name="render">Render (0: Light, 1: Light Only).</param>
    /// <param name="gelLayer">Gel Layer.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSurfaceSpotlight(Model.Vector2 from, Model.Vector2 to, double? height, double? coneAngle, double? edgeSoftness, Model.Color4 color, double? intensity, int? render, int? gelLayer) =>
        CreateSurfaceSpotlight(new CreateSurfaceSpotlightOptions { From = from, To = to, Height = height, ConeAngle = coneAngle, EdgeSoftness = edgeSoftness, Color = color, Intensity = intensity, Render = render, GelLayer = gelLayer });

    /// <summary>
    /// Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Surface Spotlight` Perspective effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSurfaceSpotlight(CreateSurfaceSpotlightOptions options) => Api.CreateSurfaceSpotlight(new Model.CreateSurfaceSpotlightRequest(color: options.Color, coneAngle: options.ConeAngle, edgeSoftness: options.EdgeSoftness, from: options.From, gelLayer: options.GelLayer, height: options.Height, intensity: options.Intensity, render: options.Render, to: options.To));
}
