package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.MatteEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateMatteChokerRequest;
import moe.tochi.osbtk.model.CreateObjectMatteRequest;
import moe.tochi.osbtk.model.CreateRefineHardMatteRequest;
import moe.tochi.osbtk.model.CreateRefineSoftMatteRequest;
import moe.tochi.osbtk.model.CreateRotoBrushRefineEdgeRequest;
import moe.tochi.osbtk.model.CreateSimpleChokerRequest;
import moe.tochi.osbtk.model.CreateTrackedShapeMatteRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateMatteChokerOptions;
import moe.tochi.osbtk.client.CreateObjectMatteOptions;
import moe.tochi.osbtk.client.CreateRefineHardMatteOptions;
import moe.tochi.osbtk.client.CreateRefineSoftMatteOptions;
import moe.tochi.osbtk.client.CreateRotoBrushRefineEdgeOptions;
import moe.tochi.osbtk.client.CreateSimpleChokerOptions;
import moe.tochi.osbtk.client.CreateTrackedShapeMatteOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `MatteEffects` base client.
 */
public abstract class MatteEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param geometricSoftness1 Geometric Softness 1 [range 0..1000].
     * @param choke1 Choke 1 [range -127..127].
     * @param grayLevelSoftness1 Gray Level Softness 1 [range 0..100].
     * @param geometricSoftness2 Geometric Softness 2 [range 0..1000].
     * @param choke2 Choke 2 [range -127..127].
     * @param grayLevelSoftness2 Gray Level Softness 2 [range 0..100].
     * @param iterations Iterations [range 1..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMatteChoker(Double geometricSoftness1, Double choke1, Double grayLevelSoftness1, Double geometricSoftness2, Double choke2, Double grayLevelSoftness2, Double iterations) throws ApiException {
        return createMatteChoker(CreateMatteChokerOptions.builder().geometricSoftness1(geometricSoftness1).choke1(choke1).grayLevelSoftness1(grayLevelSoftness1).geometricSoftness2(geometricSoftness2).choke2(choke2).grayLevelSoftness2(grayLevelSoftness2).iterations(iterations).build());
    }

    /**
     * Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Matte Choker` Matte effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMatteChoker(CreateMatteChokerOptions options) throws ApiException {
        return new MatteEffectsAPI(configuration()).createMatteChoker(new CreateMatteChokerRequest()
            .choke1(options.choke1)
            .choke2(options.choke2)
            .geometricSoftness1(options.geometricSoftness1)
            .geometricSoftness2(options.geometricSoftness2)
            .grayLevelSoftness1(options.grayLevelSoftness1)
            .grayLevelSoftness2(options.grayLevelSoftness2)
            .iterations(options.iterations));
    }

    /**
     * Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param objectPoint Object Point.
     * @param useBox Use Box.
     * @param boxTopLeft Box Top Left.
     * @param boxBottomRight Box Bottom Right.
     * @param objectTrackingTrackObject Track Object.
     * @param objectTrackingReferenceFrame Reference Frame.
     * @param objectTrackingFramesBefore Frames Before [range 0..600].
     * @param objectTrackingFramesAfter Frames After [range 0..600].
     * @param objectMatteFeather Feather [range 0..100].
     * @param objectMatteContrast Contrast [range 0..100].
     * @param objectMatteShiftEdge Shift Edge [range -100..100].
     * @param invert Invert.
     * @param view View (0: Final Output, 1: Matte).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createObjectMatte(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame, Double objectTrackingFramesBefore, Double objectTrackingFramesAfter, Double objectMatteFeather, Double objectMatteContrast, Double objectMatteShiftEdge, Boolean invert, Long view) throws ApiException {
        return createObjectMatte(CreateObjectMatteOptions.builder().objectPoint(objectPoint).useBox(useBox).boxTopLeft(boxTopLeft).boxBottomRight(boxBottomRight).objectTrackingTrackObject(objectTrackingTrackObject).objectTrackingReferenceFrame(objectTrackingReferenceFrame).objectTrackingFramesBefore(objectTrackingFramesBefore).objectTrackingFramesAfter(objectTrackingFramesAfter).objectMatteFeather(objectMatteFeather).objectMatteContrast(objectMatteContrast).objectMatteShiftEdge(objectMatteShiftEdge).invert(invert).view(view).build());
    }

    /**
     * Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Object Matte` Matte effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createObjectMatte(CreateObjectMatteOptions options) throws ApiException {
        return new MatteEffectsAPI(configuration()).createObjectMatte(new CreateObjectMatteRequest()
            .boxBottomRight(options.boxBottomRight)
            .boxTopLeft(options.boxTopLeft)
            .invert(options.invert)
            .objectMatteContrast(options.objectMatteContrast)
            .objectMatteFeather(options.objectMatteFeather)
            .objectMatteShiftEdge(options.objectMatteShiftEdge)
            .objectPoint(options.objectPoint)
            .objectTrackingFramesAfter(options.objectTrackingFramesAfter)
            .objectTrackingFramesBefore(options.objectTrackingFramesBefore)
            .objectTrackingReferenceFrame(options.objectTrackingReferenceFrame)
            .objectTrackingTrackObject(options.objectTrackingTrackObject)
            .useBox(options.useBox)
            .view(options.view));
    }

    /**
     * Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param smooth Smooth [range 0..100].
     * @param feather Feather [range 0..100].
     * @param choke Choke [range -100..100].
     * @param reduceChatter Reduce Chatter [range 0..100].
     * @param useMotionBlur Use Motion Blur.
     * @param motionBlurMotionBlurSamples Motion Blur Samples [range 1..64].
     * @param motionBlurShutterAngle Shutter Angle [range 0..720].
     * @param motionBlurHigherQuality Higher Quality.
     * @param decontaminate Decontaminate Edge Colors.
     * @param decontaminationAmount Decontamination Amount [range 0..100].
     * @param extendWhereSmoothed Extend Where Smoothed.
     * @param increaseDecontaminationRadius Increase Decontamination Radius [range 0..100].
     * @param viewDecontaminationMap View Decontamination Map.
     * @param radius Additional Edge Radius [range 1..200].
     * @param alphaContrast Alpha Contrast [range 100..1000].
     * @param invert Invert.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRefineHardMatte(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationAmount, Boolean extendWhereSmoothed, Double increaseDecontaminationRadius, Boolean viewDecontaminationMap, Double radius, Double alphaContrast, Boolean invert) throws ApiException {
        return createRefineHardMatte(CreateRefineHardMatteOptions.builder().smooth(smooth).feather(feather).choke(choke).reduceChatter(reduceChatter).useMotionBlur(useMotionBlur).motionBlurMotionBlurSamples(motionBlurMotionBlurSamples).motionBlurShutterAngle(motionBlurShutterAngle).motionBlurHigherQuality(motionBlurHigherQuality).decontaminate(decontaminate).decontaminationAmount(decontaminationAmount).extendWhereSmoothed(extendWhereSmoothed).increaseDecontaminationRadius(increaseDecontaminationRadius).viewDecontaminationMap(viewDecontaminationMap).radius(radius).alphaContrast(alphaContrast).invert(invert).build());
    }

    /**
     * Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Refine Hard Matte` Matte effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRefineHardMatte(CreateRefineHardMatteOptions options) throws ApiException {
        return new MatteEffectsAPI(configuration()).createRefineHardMatte(new CreateRefineHardMatteRequest()
            .alphaContrast(options.alphaContrast)
            .choke(options.choke)
            .decontaminate(options.decontaminate)
            .decontaminationAmount(options.decontaminationAmount)
            .extendWhereSmoothed(options.extendWhereSmoothed)
            .feather(options.feather)
            .increaseDecontaminationRadius(options.increaseDecontaminationRadius)
            .invert(options.invert)
            .motionBlurHigherQuality(options.motionBlurHigherQuality)
            .motionBlurMotionBlurSamples(options.motionBlurMotionBlurSamples)
            .motionBlurShutterAngle(options.motionBlurShutterAngle)
            .radius(options.radius)
            .reduceChatter(options.reduceChatter)
            .smooth(options.smooth)
            .useMotionBlur(options.useMotionBlur)
            .viewDecontaminationMap(options.viewDecontaminationMap));
    }

    /**
     * Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param calculateEdgeDetails Calculate Edge Details.
     * @param radius Additional Edge Radius [range 1..200].
     * @param viewEdgeRegion View Edge Region.
     * @param smooth Smooth [range 0..100].
     * @param feather Feather [range 0..100].
     * @param contrast Contrast [range 0..100].
     * @param shiftEdge Shift Edge [range -100..100].
     * @param chatterReduction Chatter Reduction [range 1..4].
     * @param reduceChatter Reduce Chatter [range 0..100].
     * @param useMotionBlur Use Motion Blur.
     * @param motionBlurMotionBlurSamples Motion Blur Samples [range 1..64].
     * @param motionBlurShutterAngle Shutter Angle [range 0..720].
     * @param motionBlurHigherQuality Higher Quality.
     * @param decontaminate Decontaminate Edge Colors.
     * @param decontaminationDecontaminationAmount Decontamination Amount [range 0..100].
     * @param decontaminationExtendWhereSmoothed Extend Where Smoothed.
     * @param decontaminationIncreaseDecontaminationRadius Increase Decontamination Radius [range 0..100].
     * @param decontaminationViewDecontaminationMap View Decontamination Map.
     * @param invert Invert.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRefineSoftMatte(Boolean calculateEdgeDetails, Double radius, Boolean viewEdgeRegion, Double smooth, Double feather, Double contrast, Double shiftEdge, Double chatterReduction, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationDecontaminationAmount, Boolean decontaminationExtendWhereSmoothed, Double decontaminationIncreaseDecontaminationRadius, Boolean decontaminationViewDecontaminationMap, Boolean invert) throws ApiException {
        return createRefineSoftMatte(CreateRefineSoftMatteOptions.builder().calculateEdgeDetails(calculateEdgeDetails).radius(radius).viewEdgeRegion(viewEdgeRegion).smooth(smooth).feather(feather).contrast(contrast).shiftEdge(shiftEdge).chatterReduction(chatterReduction).reduceChatter(reduceChatter).useMotionBlur(useMotionBlur).motionBlurMotionBlurSamples(motionBlurMotionBlurSamples).motionBlurShutterAngle(motionBlurShutterAngle).motionBlurHigherQuality(motionBlurHigherQuality).decontaminate(decontaminate).decontaminationDecontaminationAmount(decontaminationDecontaminationAmount).decontaminationExtendWhereSmoothed(decontaminationExtendWhereSmoothed).decontaminationIncreaseDecontaminationRadius(decontaminationIncreaseDecontaminationRadius).decontaminationViewDecontaminationMap(decontaminationViewDecontaminationMap).invert(invert).build());
    }

    /**
     * Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Refine Soft Matte` Matte effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRefineSoftMatte(CreateRefineSoftMatteOptions options) throws ApiException {
        return new MatteEffectsAPI(configuration()).createRefineSoftMatte(new CreateRefineSoftMatteRequest()
            .calculateEdgeDetails(options.calculateEdgeDetails)
            .chatterReduction(options.chatterReduction)
            .contrast(options.contrast)
            .decontaminate(options.decontaminate)
            .decontaminationDecontaminationAmount(options.decontaminationDecontaminationAmount)
            .decontaminationExtendWhereSmoothed(options.decontaminationExtendWhereSmoothed)
            .decontaminationIncreaseDecontaminationRadius(options.decontaminationIncreaseDecontaminationRadius)
            .decontaminationViewDecontaminationMap(options.decontaminationViewDecontaminationMap)
            .feather(options.feather)
            .invert(options.invert)
            .motionBlurHigherQuality(options.motionBlurHigherQuality)
            .motionBlurMotionBlurSamples(options.motionBlurMotionBlurSamples)
            .motionBlurShutterAngle(options.motionBlurShutterAngle)
            .radius(options.radius)
            .reduceChatter(options.reduceChatter)
            .shiftEdge(options.shiftEdge)
            .smooth(options.smooth)
            .useMotionBlur(options.useMotionBlur)
            .viewEdgeRegion(options.viewEdgeRegion));
    }

    /**
     * Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param version Version (0: 1.0, 1: 2.0, 2: 3.0).
     * @param quality Quality (0: Standard, 1: Best).
     * @param rotoBrushPropagationSearchRadius Search Radius [range 0..100].
     * @param rotoBrushPropagationMotionThreshold Motion Threshold [range 0..100].
     * @param rotoBrushPropagationMotionDamping Motion Damping [range 0..100].
     * @param rotoBrushPropagationViewSearchRegion View Search Region.
     * @param rotoBrushMatteFeather Feather [range 0..100].
     * @param rotoBrushMatteContrast Contrast [range 0..100].
     * @param rotoBrushMatteShiftEdge Shift Edge [range -100..100].
     * @param rotoBrushMatteReduceChatter Reduce Chatter [range 0..100].
     * @param rotoBrushMatteObject Show Object [range 0..32].
     * @param refineEdgeMatteSmooth Smooth [range 0..100].
     * @param refineEdgeMatteFeather Feather [range 0..100].
     * @param refineEdgeMatteContrast Contrast [range 0..100].
     * @param refineEdgeMatteShiftEdge Shift Edge [range -100..100].
     * @param refineEdgeMatteReduceChatter Reduce Chatter [range 0..100].
     * @param refineEdgeMatteUseMotionBlur Use Motion Blur.
     * @param refineEdgeMatteMotionBlurMotionBlurSamples Samples [range 1..64].
     * @param refineEdgeMatteMotionBlurShutterAngle Shutter Angle [range 0..720].
     * @param refineEdgeMatteMotionBlurHigherQuality Higher Quality.
     * @param refineEdgeMatteDecontaminateEdgeColors Decontaminate Edge Colors.
     * @param refineEdgeMatteDecontaminationDecontaminationAmount Decontamination Amount [range 0..100].
     * @param refineEdgeMatteDecontaminationExtendWhereSmoothed Extend Where Smoothed.
     * @param refineEdgeMatteDecontaminationIncreaseDecontaminationRadius Increase Decontamination Radius [range 0..100].
     * @param refineEdgeMatteDecontaminationViewDecontaminationMap View Decontamination Map.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRotoBrushRefineEdge(Long version, Long quality, Double rotoBrushPropagationSearchRadius, Double rotoBrushPropagationMotionThreshold, Double rotoBrushPropagationMotionDamping, Boolean rotoBrushPropagationViewSearchRegion, Double rotoBrushMatteFeather, Double rotoBrushMatteContrast, Double rotoBrushMatteShiftEdge, Double rotoBrushMatteReduceChatter, Double rotoBrushMatteObject, Double refineEdgeMatteSmooth, Double refineEdgeMatteFeather, Double refineEdgeMatteContrast, Double refineEdgeMatteShiftEdge, Double refineEdgeMatteReduceChatter, Boolean refineEdgeMatteUseMotionBlur, Double refineEdgeMatteMotionBlurMotionBlurSamples, Double refineEdgeMatteMotionBlurShutterAngle, Boolean refineEdgeMatteMotionBlurHigherQuality, Boolean refineEdgeMatteDecontaminateEdgeColors, Double refineEdgeMatteDecontaminationDecontaminationAmount, Boolean refineEdgeMatteDecontaminationExtendWhereSmoothed, Double refineEdgeMatteDecontaminationIncreaseDecontaminationRadius, Boolean refineEdgeMatteDecontaminationViewDecontaminationMap) throws ApiException {
        return createRotoBrushRefineEdge(CreateRotoBrushRefineEdgeOptions.builder().version(version).quality(quality).rotoBrushPropagationSearchRadius(rotoBrushPropagationSearchRadius).rotoBrushPropagationMotionThreshold(rotoBrushPropagationMotionThreshold).rotoBrushPropagationMotionDamping(rotoBrushPropagationMotionDamping).rotoBrushPropagationViewSearchRegion(rotoBrushPropagationViewSearchRegion).rotoBrushMatteFeather(rotoBrushMatteFeather).rotoBrushMatteContrast(rotoBrushMatteContrast).rotoBrushMatteShiftEdge(rotoBrushMatteShiftEdge).rotoBrushMatteReduceChatter(rotoBrushMatteReduceChatter).rotoBrushMatteObject(rotoBrushMatteObject).refineEdgeMatteSmooth(refineEdgeMatteSmooth).refineEdgeMatteFeather(refineEdgeMatteFeather).refineEdgeMatteContrast(refineEdgeMatteContrast).refineEdgeMatteShiftEdge(refineEdgeMatteShiftEdge).refineEdgeMatteReduceChatter(refineEdgeMatteReduceChatter).refineEdgeMatteUseMotionBlur(refineEdgeMatteUseMotionBlur).refineEdgeMatteMotionBlurMotionBlurSamples(refineEdgeMatteMotionBlurMotionBlurSamples).refineEdgeMatteMotionBlurShutterAngle(refineEdgeMatteMotionBlurShutterAngle).refineEdgeMatteMotionBlurHigherQuality(refineEdgeMatteMotionBlurHigherQuality).refineEdgeMatteDecontaminateEdgeColors(refineEdgeMatteDecontaminateEdgeColors).refineEdgeMatteDecontaminationDecontaminationAmount(refineEdgeMatteDecontaminationDecontaminationAmount).refineEdgeMatteDecontaminationExtendWhereSmoothed(refineEdgeMatteDecontaminationExtendWhereSmoothed).refineEdgeMatteDecontaminationIncreaseDecontaminationRadius(refineEdgeMatteDecontaminationIncreaseDecontaminationRadius).refineEdgeMatteDecontaminationViewDecontaminationMap(refineEdgeMatteDecontaminationViewDecontaminationMap).build());
    }

    /**
     * Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Roto Brush & Refine Edge` Matte effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRotoBrushRefineEdge(CreateRotoBrushRefineEdgeOptions options) throws ApiException {
        return new MatteEffectsAPI(configuration()).createRotoBrushRefineEdge(new CreateRotoBrushRefineEdgeRequest()
            .quality(options.quality)
            .refineEdgeMatteContrast(options.refineEdgeMatteContrast)
            .refineEdgeMatteDecontaminateEdgeColors(options.refineEdgeMatteDecontaminateEdgeColors)
            .refineEdgeMatteDecontaminationDecontaminationAmount(options.refineEdgeMatteDecontaminationDecontaminationAmount)
            .refineEdgeMatteDecontaminationExtendWhereSmoothed(options.refineEdgeMatteDecontaminationExtendWhereSmoothed)
            .refineEdgeMatteDecontaminationIncreaseDecontaminationRadius(options.refineEdgeMatteDecontaminationIncreaseDecontaminationRadius)
            .refineEdgeMatteDecontaminationViewDecontaminationMap(options.refineEdgeMatteDecontaminationViewDecontaminationMap)
            .refineEdgeMatteFeather(options.refineEdgeMatteFeather)
            .refineEdgeMatteMotionBlurHigherQuality(options.refineEdgeMatteMotionBlurHigherQuality)
            .refineEdgeMatteMotionBlurMotionBlurSamples(options.refineEdgeMatteMotionBlurMotionBlurSamples)
            .refineEdgeMatteMotionBlurShutterAngle(options.refineEdgeMatteMotionBlurShutterAngle)
            .refineEdgeMatteReduceChatter(options.refineEdgeMatteReduceChatter)
            .refineEdgeMatteShiftEdge(options.refineEdgeMatteShiftEdge)
            .refineEdgeMatteSmooth(options.refineEdgeMatteSmooth)
            .refineEdgeMatteUseMotionBlur(options.refineEdgeMatteUseMotionBlur)
            .rotoBrushMatteContrast(options.rotoBrushMatteContrast)
            .rotoBrushMatteFeather(options.rotoBrushMatteFeather)
            .rotoBrushMatteObject(options.rotoBrushMatteObject)
            .rotoBrushMatteReduceChatter(options.rotoBrushMatteReduceChatter)
            .rotoBrushMatteShiftEdge(options.rotoBrushMatteShiftEdge)
            .rotoBrushPropagationMotionDamping(options.rotoBrushPropagationMotionDamping)
            .rotoBrushPropagationMotionThreshold(options.rotoBrushPropagationMotionThreshold)
            .rotoBrushPropagationSearchRadius(options.rotoBrushPropagationSearchRadius)
            .rotoBrushPropagationViewSearchRegion(options.rotoBrushPropagationViewSearchRegion)
            .version(options.version));
    }

    /**
     * Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Final Output, 1: Matte).
     * @param chokeMatte Choke Matte [range -100..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSimpleChoker(Long view, Double chokeMatte) throws ApiException {
        return createSimpleChoker(CreateSimpleChokerOptions.builder().view(view).chokeMatte(chokeMatte).build());
    }

    /**
     * Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Simple Choker` Matte effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSimpleChoker(CreateSimpleChokerOptions options) throws ApiException {
        return new MatteEffectsAPI(configuration()).createSimpleChoker(new CreateSimpleChokerRequest()
            .chokeMatte(options.chokeMatte)
            .view(options.view));
    }

    /**
     * Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param blendMode Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).
     * @param invert Invert.
     * @param renderEdgeWidth Render edge width.
     * @param renderType Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout).
     * @param shapeColour Shape colour.
     * @param opacity Opacity [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTrackedShapeMatte(Long blendMode, Boolean invert, Boolean renderEdgeWidth, Long renderType, Color4 shapeColour, Double opacity) throws ApiException {
        return createTrackedShapeMatte(CreateTrackedShapeMatteOptions.builder().blendMode(blendMode).invert(invert).renderEdgeWidth(renderEdgeWidth).renderType(renderType).shapeColour(shapeColour).opacity(opacity).build());
    }

    /**
     * Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tracked Shape Matte` Matte effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTrackedShapeMatte(CreateTrackedShapeMatteOptions options) throws ApiException {
        return new MatteEffectsAPI(configuration()).createTrackedShapeMatte(new CreateTrackedShapeMatteRequest()
            .blendMode(options.blendMode)
            .invert(options.invert)
            .opacity(options.opacity)
            .renderEdgeWidth(options.renderEdgeWidth)
            .renderType(options.renderType)
            .shapeColour(options.shapeColour));
    }
}
