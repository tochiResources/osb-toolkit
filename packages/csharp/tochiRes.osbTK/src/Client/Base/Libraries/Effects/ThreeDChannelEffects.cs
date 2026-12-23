#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ThreeDChannelEffects` base client.
/// </summary>
public abstract class ThreeDChannelEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ThreeDChannelEffects` API client bound to the stateless native bridge.</summary>
    protected static ThreeDChannelEffectsAPI Api =>
        new ThreeDChannelEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="channel">3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID).</param>
    /// <param name="blackPoint">Black Point [range -1000000..1000000].</param>
    /// <param name="whitePoint">White Point [range -1000000..1000000].</param>
    /// <param name="clampOutput">Clamp Output.</param>
    /// <param name="invertDepthMap">Invert Depth Map.</param>
    /// <param name="antialias">Anti-alias.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DChannelExtract(int? channel, double? blackPoint, double? whitePoint, bool? clampOutput, bool? invertDepthMap, bool? antialias) =>
        Create3DChannelExtract(new Create3DChannelExtractOptions { Channel = channel, BlackPoint = blackPoint, WhitePoint = whitePoint, ClampOutput = clampOutput, InvertDepthMap = invertDepthMap, Antialias = antialias });

    /// <summary>
    /// Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `3D Channel Extract` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DChannelExtract(Create3DChannelExtractOptions options) => Api.Create3DChannelExtract(new Model.Create3DChannelExtractRequest(antialias: options.Antialias, blackPoint: options.BlackPoint, channel: options.Channel, clampOutput: options.ClampOutput, invertDepthMap: options.InvertDepthMap, whitePoint: options.WhitePoint));

    /// <summary>
    /// Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="layer">Layer.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DLayerInstance(int? layer) =>
        Create3DLayerInstance(new Create3DLayerInstanceOptions { Layer = layer });

    /// <summary>
    /// Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `3D Layer Instance` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create3DLayerInstance(Create3DLayerInstanceOptions options) => Api.Create3DLayerInstance(new Model.Create3DLayerInstanceRequest(layer: options.Layer));

    /// <summary>
    /// Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="layer">Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset).</param>
    /// <param name="selection">Selection.</param>
    /// <param name="display">Display (0: Colors, 1: Matte, 2: Preview).</param>
    /// <param name="matteOnly">Matte Only.</param>
    /// <param name="layerName">Layer Name.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCryptomatte(int? layer, string selection, int? display, bool? matteOnly, string layerName) =>
        CreateCryptomatte(new CreateCryptomatteOptions { Layer = layer, Selection = selection, Display = display, MatteOnly = matteOnly, LayerName = layerName });

    /// <summary>
    /// Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Cryptomatte` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCryptomatte(CreateCryptomatteOptions options) => Api.CreateCryptomatte(new Model.CreateCryptomatteRequest(display: options.Display, layer: options.Layer, layerName: options.LayerName, matteOnly: options.MatteOnly, selection: options.Selection));

    /// <summary>
    /// Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="depth">Depth [range -1000000..1000000].</param>
    /// <param name="feather">Feather [range 0..1000000].</param>
    /// <param name="invert">Invert.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDepthMatte(double? depth, double? feather, bool? invert) =>
        CreateDepthMatte(new CreateDepthMatteOptions { Depth = depth, Feather = feather, Invert = invert });

    /// <summary>
    /// Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Depth Matte` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDepthMatte(CreateDepthMatteOptions options) => Api.CreateDepthMatte(new Model.CreateDepthMatteRequest(depth: options.Depth, feather: options.Feather, invert: options.Invert));

    /// <summary>
    /// Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="focalPlane">Focal Plane [range -1000000..1000000].</param>
    /// <param name="maximumRadius">Maximum Radius [range 0..500].</param>
    /// <param name="focalPlaneThickness">Focal Plane Thickness [range 0..1000000].</param>
    /// <param name="focalBias">Focal Bias [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDepthOfField(double? focalPlane, double? maximumRadius, double? focalPlaneThickness, double? focalBias) =>
        CreateDepthOfField(new CreateDepthOfFieldOptions { FocalPlane = focalPlane, MaximumRadius = maximumRadius, FocalPlaneThickness = focalPlaneThickness, FocalBias = focalBias });

    /// <summary>
    /// Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Depth of Field` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDepthOfField(CreateDepthOfFieldOptions options) => Api.CreateDepthOfField(new Model.CreateDepthOfFieldRequest(focalBias: options.FocalBias, focalPlane: options.FocalPlane, focalPlaneThickness: options.FocalPlaneThickness, maximumRadius: options.MaximumRadius));

    /// <summary>
    /// Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="red">Red.</param>
    /// <param name="green">Green.</param>
    /// <param name="blue">Blue.</param>
    /// <param name="alpha">Alpha.</param>
    /// <param name="blackPoint">Black Point [range -1000000..1000000].</param>
    /// <param name="whitePoint">White Point [range -1000000..1000000].</param>
    /// <param name="unMult">UnMult.</param>
    /// <param name="clip">Clip.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEXtractoR(string red, string green, string blue, string alpha, double? blackPoint, double? whitePoint, bool? unMult, bool? clip) =>
        CreateEXtractoR(new CreateEXtractoROptions { Red = red, Green = green, Blue = blue, Alpha = alpha, BlackPoint = blackPoint, WhitePoint = whitePoint, UnMult = unMult, Clip = clip });

    /// <summary>
    /// Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `EXtractoR` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEXtractoR(CreateEXtractoROptions options) => Api.CreateEXtractoR(new Model.CreateEXtractoRRequest(alpha: options.Alpha, blackPoint: options.BlackPoint, blue: options.Blue, clip: options.Clip, green: options.Green, red: options.Red, unMult: options.UnMult, whitePoint: options.WhitePoint));

    /// <summary>
    /// Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="fogColor">Fog Color.</param>
    /// <param name="fogStartDepth">Fog Start Depth [range -1000000..1000000].</param>
    /// <param name="fogEndDepth">Fog End Depth [range -1000000..1000000].</param>
    /// <param name="fogOpacity">Fog Opacity [range 0..100].</param>
    /// <param name="scatteringDensity">Scattering Density [range 0..100].</param>
    /// <param name="foggyBackground">Foggy Background.</param>
    /// <param name="gradientLayer">Gradient Layer.</param>
    /// <param name="layerContribution">Layer Contribution [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFog3D(Model.Color4 fogColor, double? fogStartDepth, double? fogEndDepth, double? fogOpacity, double? scatteringDensity, bool? foggyBackground, int? gradientLayer, double? layerContribution) =>
        CreateFog3D(new CreateFog3DOptions { FogColor = fogColor, FogStartDepth = fogStartDepth, FogEndDepth = fogEndDepth, FogOpacity = fogOpacity, ScatteringDensity = scatteringDensity, FoggyBackground = foggyBackground, GradientLayer = gradientLayer, LayerContribution = layerContribution });

    /// <summary>
    /// Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Fog 3D` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFog3D(CreateFog3DOptions options) => Api.CreateFog3D(new Model.CreateFog3DRequest(fogColor: options.FogColor, fogEndDepth: options.FogEndDepth, fogOpacity: options.FogOpacity, fogStartDepth: options.FogStartDepth, foggyBackground: options.FoggyBackground, gradientLayer: options.GradientLayer, layerContribution: options.LayerContribution, scatteringDensity: options.ScatteringDensity));

    /// <summary>
    /// Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="auxChannel">Aux. Channel (0: Object ID, 1: Material ID).</param>
    /// <param name="idSelection">ID Selection [range 0..65535].</param>
    /// <param name="feather">Feather [range 0..100].</param>
    /// <param name="invert">Invert.</param>
    /// <param name="useCoverage">Use Coverage.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateIDMatte(int? auxChannel, double? idSelection, double? feather, bool? invert, bool? useCoverage) =>
        CreateIDMatte(new CreateIDMatteOptions { AuxChannel = auxChannel, IdSelection = idSelection, Feather = feather, Invert = invert, UseCoverage = useCoverage });

    /// <summary>
    /// Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `ID Matte` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateIDMatte(CreateIDMatteOptions options) => Api.CreateIDMatte(new Model.CreateIDMatteRequest(auxChannel: options.AuxChannel, feather: options.Feather, idSelection: options.IdSelection, invert: options.Invert, useCoverage: options.UseCoverage));

    /// <summary>
    /// Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="channelType">Channel Type (0: Object ID, 1: Material ID).</param>
    /// <param name="display">Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw).</param>
    /// <param name="id">ID [range 0..65535].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateIDentifier(int? channelType, int? display, double? id) =>
        CreateIDentifier(new CreateIDentifierOptions { ChannelType = channelType, Display = display, Id = id });

    /// <summary>
    /// Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `IDentifier` 3D Channel effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateIDentifier(CreateIDentifierOptions options) => Api.CreateIDentifier(new Model.CreateIDentifierRequest(channelType: options.ChannelType, display: options.Display, id: options.Id));
}
