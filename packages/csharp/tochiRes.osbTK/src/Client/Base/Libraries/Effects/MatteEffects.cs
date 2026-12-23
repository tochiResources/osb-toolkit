#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `MatteEffects` base client.
/// </summary>
public abstract class MatteEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `MatteEffects` API client bound to the stateless native bridge.</summary>
    protected static MatteEffectsAPI Api =>
        new MatteEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="geometricSoftness1">Geometric Softness 1 [range 0..1000].</param>
    /// <param name="choke1">Choke 1 [range -127..127].</param>
    /// <param name="grayLevelSoftness1">Gray Level Softness 1 [range 0..100].</param>
    /// <param name="geometricSoftness2">Geometric Softness 2 [range 0..1000].</param>
    /// <param name="choke2">Choke 2 [range -127..127].</param>
    /// <param name="grayLevelSoftness2">Gray Level Softness 2 [range 0..100].</param>
    /// <param name="iterations">Iterations [range 1..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMatteChoker(double? geometricSoftness1, double? choke1, double? grayLevelSoftness1, double? geometricSoftness2, double? choke2, double? grayLevelSoftness2, double? iterations) =>
        CreateMatteChoker(new CreateMatteChokerOptions { GeometricSoftness1 = geometricSoftness1, Choke1 = choke1, GrayLevelSoftness1 = grayLevelSoftness1, GeometricSoftness2 = geometricSoftness2, Choke2 = choke2, GrayLevelSoftness2 = grayLevelSoftness2, Iterations = iterations });

    /// <summary>
    /// Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Matte Choker` Matte effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMatteChoker(CreateMatteChokerOptions options) => Api.CreateMatteChoker(new Model.CreateMatteChokerRequest(choke1: options.Choke1, choke2: options.Choke2, geometricSoftness1: options.GeometricSoftness1, geometricSoftness2: options.GeometricSoftness2, grayLevelSoftness1: options.GrayLevelSoftness1, grayLevelSoftness2: options.GrayLevelSoftness2, iterations: options.Iterations));

    /// <summary>
    /// Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="objectPoint">Object Point.</param>
    /// <param name="useBox">Use Box.</param>
    /// <param name="boxTopLeft">Box Top Left.</param>
    /// <param name="boxBottomRight">Box Bottom Right.</param>
    /// <param name="objectTrackingTrackObject">Track Object.</param>
    /// <param name="objectTrackingReferenceFrame">Reference Frame.</param>
    /// <param name="objectTrackingFramesBefore">Frames Before [range 0..600].</param>
    /// <param name="objectTrackingFramesAfter">Frames After [range 0..600].</param>
    /// <param name="objectMatteFeather">Feather [range 0..100].</param>
    /// <param name="objectMatteContrast">Contrast [range 0..100].</param>
    /// <param name="objectMatteShiftEdge">Shift Edge [range -100..100].</param>
    /// <param name="invert">Invert.</param>
    /// <param name="view">View (0: Final Output, 1: Matte).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateObjectMatte(Model.Vector2 objectPoint, bool? useBox, Model.Vector2 boxTopLeft, Model.Vector2 boxBottomRight, bool? objectTrackingTrackObject, double? objectTrackingReferenceFrame, double? objectTrackingFramesBefore, double? objectTrackingFramesAfter, double? objectMatteFeather, double? objectMatteContrast, double? objectMatteShiftEdge, bool? invert, int? view) =>
        CreateObjectMatte(new CreateObjectMatteOptions { ObjectPoint = objectPoint, UseBox = useBox, BoxTopLeft = boxTopLeft, BoxBottomRight = boxBottomRight, ObjectTrackingTrackObject = objectTrackingTrackObject, ObjectTrackingReferenceFrame = objectTrackingReferenceFrame, ObjectTrackingFramesBefore = objectTrackingFramesBefore, ObjectTrackingFramesAfter = objectTrackingFramesAfter, ObjectMatteFeather = objectMatteFeather, ObjectMatteContrast = objectMatteContrast, ObjectMatteShiftEdge = objectMatteShiftEdge, Invert = invert, View = view });

    /// <summary>
    /// Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Object Matte` Matte effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateObjectMatte(CreateObjectMatteOptions options) => Api.CreateObjectMatte(new Model.CreateObjectMatteRequest(boxBottomRight: options.BoxBottomRight, boxTopLeft: options.BoxTopLeft, invert: options.Invert, objectMatteContrast: options.ObjectMatteContrast, objectMatteFeather: options.ObjectMatteFeather, objectMatteShiftEdge: options.ObjectMatteShiftEdge, objectPoint: options.ObjectPoint, objectTrackingFramesAfter: options.ObjectTrackingFramesAfter, objectTrackingFramesBefore: options.ObjectTrackingFramesBefore, objectTrackingReferenceFrame: options.ObjectTrackingReferenceFrame, objectTrackingTrackObject: options.ObjectTrackingTrackObject, useBox: options.UseBox, view: options.View));

    /// <summary>
    /// Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="smooth">Smooth [range 0..100].</param>
    /// <param name="feather">Feather [range 0..100].</param>
    /// <param name="choke">Choke [range -100..100].</param>
    /// <param name="reduceChatter">Reduce Chatter [range 0..100].</param>
    /// <param name="useMotionBlur">Use Motion Blur.</param>
    /// <param name="motionBlurMotionBlurSamples">Motion Blur Samples [range 1..64].</param>
    /// <param name="motionBlurShutterAngle">Shutter Angle [range 0..720].</param>
    /// <param name="motionBlurHigherQuality">Higher Quality.</param>
    /// <param name="decontaminate">Decontaminate Edge Colors.</param>
    /// <param name="decontaminationAmount">Decontamination Amount [range 0..100].</param>
    /// <param name="extendWhereSmoothed">Extend Where Smoothed.</param>
    /// <param name="increaseDecontaminationRadius">Increase Decontamination Radius [range 0..100].</param>
    /// <param name="viewDecontaminationMap">View Decontamination Map.</param>
    /// <param name="radius">Additional Edge Radius [range 1..200].</param>
    /// <param name="alphaContrast">Alpha Contrast [range 100..1000].</param>
    /// <param name="invert">Invert.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRefineHardMatte(double? smooth, double? feather, double? choke, double? reduceChatter, bool? useMotionBlur, double? motionBlurMotionBlurSamples, double? motionBlurShutterAngle, bool? motionBlurHigherQuality, bool? decontaminate, double? decontaminationAmount, bool? extendWhereSmoothed, double? increaseDecontaminationRadius, bool? viewDecontaminationMap, double? radius, double? alphaContrast, bool? invert) =>
        CreateRefineHardMatte(new CreateRefineHardMatteOptions { Smooth = smooth, Feather = feather, Choke = choke, ReduceChatter = reduceChatter, UseMotionBlur = useMotionBlur, MotionBlurMotionBlurSamples = motionBlurMotionBlurSamples, MotionBlurShutterAngle = motionBlurShutterAngle, MotionBlurHigherQuality = motionBlurHigherQuality, Decontaminate = decontaminate, DecontaminationAmount = decontaminationAmount, ExtendWhereSmoothed = extendWhereSmoothed, IncreaseDecontaminationRadius = increaseDecontaminationRadius, ViewDecontaminationMap = viewDecontaminationMap, Radius = radius, AlphaContrast = alphaContrast, Invert = invert });

    /// <summary>
    /// Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Refine Hard Matte` Matte effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRefineHardMatte(CreateRefineHardMatteOptions options) => Api.CreateRefineHardMatte(new Model.CreateRefineHardMatteRequest(alphaContrast: options.AlphaContrast, choke: options.Choke, decontaminate: options.Decontaminate, decontaminationAmount: options.DecontaminationAmount, extendWhereSmoothed: options.ExtendWhereSmoothed, feather: options.Feather, increaseDecontaminationRadius: options.IncreaseDecontaminationRadius, invert: options.Invert, motionBlurHigherQuality: options.MotionBlurHigherQuality, motionBlurMotionBlurSamples: options.MotionBlurMotionBlurSamples, motionBlurShutterAngle: options.MotionBlurShutterAngle, radius: options.Radius, reduceChatter: options.ReduceChatter, smooth: options.Smooth, useMotionBlur: options.UseMotionBlur, viewDecontaminationMap: options.ViewDecontaminationMap));

    /// <summary>
    /// Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="calculateEdgeDetails">Calculate Edge Details.</param>
    /// <param name="radius">Additional Edge Radius [range 1..200].</param>
    /// <param name="viewEdgeRegion">View Edge Region.</param>
    /// <param name="smooth">Smooth [range 0..100].</param>
    /// <param name="feather">Feather [range 0..100].</param>
    /// <param name="contrast">Contrast [range 0..100].</param>
    /// <param name="shiftEdge">Shift Edge [range -100..100].</param>
    /// <param name="chatterReduction">Chatter Reduction [range 1..4].</param>
    /// <param name="reduceChatter">Reduce Chatter [range 0..100].</param>
    /// <param name="useMotionBlur">Use Motion Blur.</param>
    /// <param name="motionBlurMotionBlurSamples">Motion Blur Samples [range 1..64].</param>
    /// <param name="motionBlurShutterAngle">Shutter Angle [range 0..720].</param>
    /// <param name="motionBlurHigherQuality">Higher Quality.</param>
    /// <param name="decontaminate">Decontaminate Edge Colors.</param>
    /// <param name="decontaminationDecontaminationAmount">Decontamination Amount [range 0..100].</param>
    /// <param name="decontaminationExtendWhereSmoothed">Extend Where Smoothed.</param>
    /// <param name="decontaminationIncreaseDecontaminationRadius">Increase Decontamination Radius [range 0..100].</param>
    /// <param name="decontaminationViewDecontaminationMap">View Decontamination Map.</param>
    /// <param name="invert">Invert.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRefineSoftMatte(bool? calculateEdgeDetails, double? radius, bool? viewEdgeRegion, double? smooth, double? feather, double? contrast, double? shiftEdge, double? chatterReduction, double? reduceChatter, bool? useMotionBlur, double? motionBlurMotionBlurSamples, double? motionBlurShutterAngle, bool? motionBlurHigherQuality, bool? decontaminate, double? decontaminationDecontaminationAmount, bool? decontaminationExtendWhereSmoothed, double? decontaminationIncreaseDecontaminationRadius, bool? decontaminationViewDecontaminationMap, bool? invert) =>
        CreateRefineSoftMatte(new CreateRefineSoftMatteOptions { CalculateEdgeDetails = calculateEdgeDetails, Radius = radius, ViewEdgeRegion = viewEdgeRegion, Smooth = smooth, Feather = feather, Contrast = contrast, ShiftEdge = shiftEdge, ChatterReduction = chatterReduction, ReduceChatter = reduceChatter, UseMotionBlur = useMotionBlur, MotionBlurMotionBlurSamples = motionBlurMotionBlurSamples, MotionBlurShutterAngle = motionBlurShutterAngle, MotionBlurHigherQuality = motionBlurHigherQuality, Decontaminate = decontaminate, DecontaminationDecontaminationAmount = decontaminationDecontaminationAmount, DecontaminationExtendWhereSmoothed = decontaminationExtendWhereSmoothed, DecontaminationIncreaseDecontaminationRadius = decontaminationIncreaseDecontaminationRadius, DecontaminationViewDecontaminationMap = decontaminationViewDecontaminationMap, Invert = invert });

    /// <summary>
    /// Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Refine Soft Matte` Matte effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRefineSoftMatte(CreateRefineSoftMatteOptions options) => Api.CreateRefineSoftMatte(new Model.CreateRefineSoftMatteRequest(calculateEdgeDetails: options.CalculateEdgeDetails, chatterReduction: options.ChatterReduction, contrast: options.Contrast, decontaminate: options.Decontaminate, decontaminationDecontaminationAmount: options.DecontaminationDecontaminationAmount, decontaminationExtendWhereSmoothed: options.DecontaminationExtendWhereSmoothed, decontaminationIncreaseDecontaminationRadius: options.DecontaminationIncreaseDecontaminationRadius, decontaminationViewDecontaminationMap: options.DecontaminationViewDecontaminationMap, feather: options.Feather, invert: options.Invert, motionBlurHigherQuality: options.MotionBlurHigherQuality, motionBlurMotionBlurSamples: options.MotionBlurMotionBlurSamples, motionBlurShutterAngle: options.MotionBlurShutterAngle, radius: options.Radius, reduceChatter: options.ReduceChatter, shiftEdge: options.ShiftEdge, smooth: options.Smooth, useMotionBlur: options.UseMotionBlur, viewEdgeRegion: options.ViewEdgeRegion));

    /// <summary>
    /// Create a configured `Roto Brush &amp; Refine Edge` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="version">Version (0: 1.0, 1: 2.0, 2: 3.0).</param>
    /// <param name="quality">Quality (0: Standard, 1: Best).</param>
    /// <param name="rotoBrushPropagationSearchRadius">Search Radius [range 0..100].</param>
    /// <param name="rotoBrushPropagationMotionThreshold">Motion Threshold [range 0..100].</param>
    /// <param name="rotoBrushPropagationMotionDamping">Motion Damping [range 0..100].</param>
    /// <param name="rotoBrushPropagationViewSearchRegion">View Search Region.</param>
    /// <param name="rotoBrushMatteFeather">Feather [range 0..100].</param>
    /// <param name="rotoBrushMatteContrast">Contrast [range 0..100].</param>
    /// <param name="rotoBrushMatteShiftEdge">Shift Edge [range -100..100].</param>
    /// <param name="rotoBrushMatteReduceChatter">Reduce Chatter [range 0..100].</param>
    /// <param name="rotoBrushMatteObject">Show Object [range 0..32].</param>
    /// <param name="refineEdgeMatteSmooth">Smooth [range 0..100].</param>
    /// <param name="refineEdgeMatteFeather">Feather [range 0..100].</param>
    /// <param name="refineEdgeMatteContrast">Contrast [range 0..100].</param>
    /// <param name="refineEdgeMatteShiftEdge">Shift Edge [range -100..100].</param>
    /// <param name="refineEdgeMatteReduceChatter">Reduce Chatter [range 0..100].</param>
    /// <param name="refineEdgeMatteUseMotionBlur">Use Motion Blur.</param>
    /// <param name="refineEdgeMatteMotionBlurMotionBlurSamples">Samples [range 1..64].</param>
    /// <param name="refineEdgeMatteMotionBlurShutterAngle">Shutter Angle [range 0..720].</param>
    /// <param name="refineEdgeMatteMotionBlurHigherQuality">Higher Quality.</param>
    /// <param name="refineEdgeMatteDecontaminateEdgeColors">Decontaminate Edge Colors.</param>
    /// <param name="refineEdgeMatteDecontaminationDecontaminationAmount">Decontamination Amount [range 0..100].</param>
    /// <param name="refineEdgeMatteDecontaminationExtendWhereSmoothed">Extend Where Smoothed.</param>
    /// <param name="refineEdgeMatteDecontaminationIncreaseDecontaminationRadius">Increase Decontamination Radius [range 0..100].</param>
    /// <param name="refineEdgeMatteDecontaminationViewDecontaminationMap">View Decontamination Map.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRotoBrushRefineEdge(int? version, int? quality, double? rotoBrushPropagationSearchRadius, double? rotoBrushPropagationMotionThreshold, double? rotoBrushPropagationMotionDamping, bool? rotoBrushPropagationViewSearchRegion, double? rotoBrushMatteFeather, double? rotoBrushMatteContrast, double? rotoBrushMatteShiftEdge, double? rotoBrushMatteReduceChatter, double? rotoBrushMatteObject, double? refineEdgeMatteSmooth, double? refineEdgeMatteFeather, double? refineEdgeMatteContrast, double? refineEdgeMatteShiftEdge, double? refineEdgeMatteReduceChatter, bool? refineEdgeMatteUseMotionBlur, double? refineEdgeMatteMotionBlurMotionBlurSamples, double? refineEdgeMatteMotionBlurShutterAngle, bool? refineEdgeMatteMotionBlurHigherQuality, bool? refineEdgeMatteDecontaminateEdgeColors, double? refineEdgeMatteDecontaminationDecontaminationAmount, bool? refineEdgeMatteDecontaminationExtendWhereSmoothed, double? refineEdgeMatteDecontaminationIncreaseDecontaminationRadius, bool? refineEdgeMatteDecontaminationViewDecontaminationMap) =>
        CreateRotoBrushRefineEdge(new CreateRotoBrushRefineEdgeOptions { Version = version, Quality = quality, RotoBrushPropagationSearchRadius = rotoBrushPropagationSearchRadius, RotoBrushPropagationMotionThreshold = rotoBrushPropagationMotionThreshold, RotoBrushPropagationMotionDamping = rotoBrushPropagationMotionDamping, RotoBrushPropagationViewSearchRegion = rotoBrushPropagationViewSearchRegion, RotoBrushMatteFeather = rotoBrushMatteFeather, RotoBrushMatteContrast = rotoBrushMatteContrast, RotoBrushMatteShiftEdge = rotoBrushMatteShiftEdge, RotoBrushMatteReduceChatter = rotoBrushMatteReduceChatter, RotoBrushMatteObject = rotoBrushMatteObject, RefineEdgeMatteSmooth = refineEdgeMatteSmooth, RefineEdgeMatteFeather = refineEdgeMatteFeather, RefineEdgeMatteContrast = refineEdgeMatteContrast, RefineEdgeMatteShiftEdge = refineEdgeMatteShiftEdge, RefineEdgeMatteReduceChatter = refineEdgeMatteReduceChatter, RefineEdgeMatteUseMotionBlur = refineEdgeMatteUseMotionBlur, RefineEdgeMatteMotionBlurMotionBlurSamples = refineEdgeMatteMotionBlurMotionBlurSamples, RefineEdgeMatteMotionBlurShutterAngle = refineEdgeMatteMotionBlurShutterAngle, RefineEdgeMatteMotionBlurHigherQuality = refineEdgeMatteMotionBlurHigherQuality, RefineEdgeMatteDecontaminateEdgeColors = refineEdgeMatteDecontaminateEdgeColors, RefineEdgeMatteDecontaminationDecontaminationAmount = refineEdgeMatteDecontaminationDecontaminationAmount, RefineEdgeMatteDecontaminationExtendWhereSmoothed = refineEdgeMatteDecontaminationExtendWhereSmoothed, RefineEdgeMatteDecontaminationIncreaseDecontaminationRadius = refineEdgeMatteDecontaminationIncreaseDecontaminationRadius, RefineEdgeMatteDecontaminationViewDecontaminationMap = refineEdgeMatteDecontaminationViewDecontaminationMap });

    /// <summary>
    /// Create a configured `Roto Brush &amp; Refine Edge` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Roto Brush &amp; Refine Edge` Matte effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRotoBrushRefineEdge(CreateRotoBrushRefineEdgeOptions options) => Api.CreateRotoBrushRefineEdge(new Model.CreateRotoBrushRefineEdgeRequest(quality: options.Quality, refineEdgeMatteContrast: options.RefineEdgeMatteContrast, refineEdgeMatteDecontaminateEdgeColors: options.RefineEdgeMatteDecontaminateEdgeColors, refineEdgeMatteDecontaminationDecontaminationAmount: options.RefineEdgeMatteDecontaminationDecontaminationAmount, refineEdgeMatteDecontaminationExtendWhereSmoothed: options.RefineEdgeMatteDecontaminationExtendWhereSmoothed, refineEdgeMatteDecontaminationIncreaseDecontaminationRadius: options.RefineEdgeMatteDecontaminationIncreaseDecontaminationRadius, refineEdgeMatteDecontaminationViewDecontaminationMap: options.RefineEdgeMatteDecontaminationViewDecontaminationMap, refineEdgeMatteFeather: options.RefineEdgeMatteFeather, refineEdgeMatteMotionBlurHigherQuality: options.RefineEdgeMatteMotionBlurHigherQuality, refineEdgeMatteMotionBlurMotionBlurSamples: options.RefineEdgeMatteMotionBlurMotionBlurSamples, refineEdgeMatteMotionBlurShutterAngle: options.RefineEdgeMatteMotionBlurShutterAngle, refineEdgeMatteReduceChatter: options.RefineEdgeMatteReduceChatter, refineEdgeMatteShiftEdge: options.RefineEdgeMatteShiftEdge, refineEdgeMatteSmooth: options.RefineEdgeMatteSmooth, refineEdgeMatteUseMotionBlur: options.RefineEdgeMatteUseMotionBlur, rotoBrushMatteContrast: options.RotoBrushMatteContrast, rotoBrushMatteFeather: options.RotoBrushMatteFeather, rotoBrushMatteObject: options.RotoBrushMatteObject, rotoBrushMatteReduceChatter: options.RotoBrushMatteReduceChatter, rotoBrushMatteShiftEdge: options.RotoBrushMatteShiftEdge, rotoBrushPropagationMotionDamping: options.RotoBrushPropagationMotionDamping, rotoBrushPropagationMotionThreshold: options.RotoBrushPropagationMotionThreshold, rotoBrushPropagationSearchRadius: options.RotoBrushPropagationSearchRadius, rotoBrushPropagationViewSearchRegion: options.RotoBrushPropagationViewSearchRegion, varVersion: options.Version));

    /// <summary>
    /// Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Final Output, 1: Matte).</param>
    /// <param name="chokeMatte">Choke Matte [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSimpleChoker(int? view, double? chokeMatte) =>
        CreateSimpleChoker(new CreateSimpleChokerOptions { View = view, ChokeMatte = chokeMatte });

    /// <summary>
    /// Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Simple Choker` Matte effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSimpleChoker(CreateSimpleChokerOptions options) => Api.CreateSimpleChoker(new Model.CreateSimpleChokerRequest(chokeMatte: options.ChokeMatte, view: options.View));

    /// <summary>
    /// Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blendMode">Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).</param>
    /// <param name="invert">Invert.</param>
    /// <param name="renderEdgeWidth">Render edge width.</param>
    /// <param name="renderType">Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout).</param>
    /// <param name="shapeColour">Shape colour.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTrackedShapeMatte(int? blendMode, bool? invert, bool? renderEdgeWidth, int? renderType, Model.Color4 shapeColour, double? opacity) =>
        CreateTrackedShapeMatte(new CreateTrackedShapeMatteOptions { BlendMode = blendMode, Invert = invert, RenderEdgeWidth = renderEdgeWidth, RenderType = renderType, ShapeColour = shapeColour, Opacity = opacity });

    /// <summary>
    /// Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Tracked Shape Matte` Matte effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTrackedShapeMatte(CreateTrackedShapeMatteOptions options) => Api.CreateTrackedShapeMatte(new Model.CreateTrackedShapeMatteRequest(blendMode: options.BlendMode, invert: options.Invert, opacity: options.Opacity, renderEdgeWidth: options.RenderEdgeWidth, renderType: options.RenderType, shapeColour: options.ShapeColour));
}
