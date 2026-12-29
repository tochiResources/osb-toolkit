package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.DistortEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateBezierWarpRequest;
import moe.tochi.osbtk.model.CreateBulgeRequest;
import moe.tochi.osbtk.model.CreateCornerPinRequest;
import moe.tochi.osbtk.model.CreateDetailPreservingUpscaleRequest;
import moe.tochi.osbtk.model.CreateDirectionalSmearRequest;
import moe.tochi.osbtk.model.CreateDisplacementMapRequest;
import moe.tochi.osbtk.model.CreateDualLensWarpRequest;
import moe.tochi.osbtk.model.CreateDualSplitWarpRequest;
import moe.tochi.osbtk.model.CreateFlexibleBendRequest;
import moe.tochi.osbtk.model.CreateLensDistortionRequest;
import moe.tochi.osbtk.model.CreateLiquifyRequest;
import moe.tochi.osbtk.model.CreateMagnifyRequest;
import moe.tochi.osbtk.model.CreateMeshWarpRequest;
import moe.tochi.osbtk.model.CreateMirrorRequest;
import moe.tochi.osbtk.model.CreateOffsetRequest;
import moe.tochi.osbtk.model.CreateOpticsCompensationRequest;
import moe.tochi.osbtk.model.CreateOrganicDisplacementRequest;
import moe.tochi.osbtk.model.CreatePageCurlRequest;
import moe.tochi.osbtk.model.CreatePerspectivePinRequest;
import moe.tochi.osbtk.model.CreatePolarCoordinatesRequest;
import moe.tochi.osbtk.model.CreatePulsedRippleRequest;
import moe.tochi.osbtk.model.CreatePuppetRequest;
import moe.tochi.osbtk.model.CreateReshapeRequest;
import moe.tochi.osbtk.model.CreateRippleRequest;
import moe.tochi.osbtk.model.CreateRollingShutterRepairRequest;
import moe.tochi.osbtk.model.CreateScaledTilesRequest;
import moe.tochi.osbtk.model.CreateSlantRequest;
import moe.tochi.osbtk.model.CreateSmearRequest;
import moe.tochi.osbtk.model.CreateSpherizeRequest;
import moe.tochi.osbtk.model.CreateSplitWarpRequest;
import moe.tochi.osbtk.model.CreateTileGridRequest;
import moe.tochi.osbtk.model.CreateTransformRequest;
import moe.tochi.osbtk.model.CreateTurbulentDisplaceRequest;
import moe.tochi.osbtk.model.CreateTwirlLegacyRequest;
import moe.tochi.osbtk.model.CreateTwirlRequest;
import moe.tochi.osbtk.model.CreateTwoPointBendRequest;
import moe.tochi.osbtk.model.CreateWarpRequest;
import moe.tochi.osbtk.model.CreateWarpStabilizerRequest;
import moe.tochi.osbtk.model.CreateWaveWarpRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateBezierWarpOptions;
import moe.tochi.osbtk.client.CreateBulgeOptions;
import moe.tochi.osbtk.client.CreateCornerPinOptions;
import moe.tochi.osbtk.client.CreateDetailPreservingUpscaleOptions;
import moe.tochi.osbtk.client.CreateDirectionalSmearOptions;
import moe.tochi.osbtk.client.CreateDisplacementMapOptions;
import moe.tochi.osbtk.client.CreateDualLensWarpOptions;
import moe.tochi.osbtk.client.CreateDualSplitWarpOptions;
import moe.tochi.osbtk.client.CreateFlexibleBendOptions;
import moe.tochi.osbtk.client.CreateLensDistortionOptions;
import moe.tochi.osbtk.client.CreateLiquifyOptions;
import moe.tochi.osbtk.client.CreateMagnifyOptions;
import moe.tochi.osbtk.client.CreateMeshWarpOptions;
import moe.tochi.osbtk.client.CreateMirrorOptions;
import moe.tochi.osbtk.client.CreateOffsetOptions;
import moe.tochi.osbtk.client.CreateOpticsCompensationOptions;
import moe.tochi.osbtk.client.CreateOrganicDisplacementOptions;
import moe.tochi.osbtk.client.CreatePageCurlOptions;
import moe.tochi.osbtk.client.CreatePerspectivePinOptions;
import moe.tochi.osbtk.client.CreatePolarCoordinatesOptions;
import moe.tochi.osbtk.client.CreatePulsedRippleOptions;
import moe.tochi.osbtk.client.CreatePuppetOptions;
import moe.tochi.osbtk.client.CreateReshapeOptions;
import moe.tochi.osbtk.client.CreateRippleOptions;
import moe.tochi.osbtk.client.CreateRollingShutterRepairOptions;
import moe.tochi.osbtk.client.CreateScaledTilesOptions;
import moe.tochi.osbtk.client.CreateSlantOptions;
import moe.tochi.osbtk.client.CreateSmearOptions;
import moe.tochi.osbtk.client.CreateSpherizeOptions;
import moe.tochi.osbtk.client.CreateSplitWarpOptions;
import moe.tochi.osbtk.client.CreateTileGridOptions;
import moe.tochi.osbtk.client.CreateTransformOptions;
import moe.tochi.osbtk.client.CreateTurbulentDisplaceOptions;
import moe.tochi.osbtk.client.CreateTwirlLegacyOptions;
import moe.tochi.osbtk.client.CreateTwirlOptions;
import moe.tochi.osbtk.client.CreateTwoPointBendOptions;
import moe.tochi.osbtk.client.CreateWarpOptions;
import moe.tochi.osbtk.client.CreateWarpStabilizerOptions;
import moe.tochi.osbtk.client.CreateWaveWarpOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `DistortEffects` base client.
 */
public abstract class DistortEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param topLeftVertex Top Left Vertex.
     * @param topLeftTangent Top Left Tangent.
     * @param topRightTangent Top Right Tangent.
     * @param rightTopVertex Right Top Vertex.
     * @param rightTopTangent Right Top Tangent.
     * @param rightBottomTangent Right Bottom Tangent.
     * @param bottomRightVertex Bottom Right Vertex.
     * @param bottomRightTangent Bottom Right Tangent.
     * @param bottomLeftTangent Bottom Left Tangent.
     * @param leftBottomVertex Left Bottom Vertex.
     * @param leftBottomTangent Left Bottom Tangent.
     * @param leftTopTangent Left Top Tangent.
     * @param quality Quality [range 1..10].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBezierWarp(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent, Vector2 bottomRightVertex, Vector2 bottomRightTangent, Vector2 bottomLeftTangent, Vector2 leftBottomVertex, Vector2 leftBottomTangent, Vector2 leftTopTangent, Double quality) throws ApiException {
        return createBezierWarp(CreateBezierWarpOptions.builder().topLeftVertex(topLeftVertex).topLeftTangent(topLeftTangent).topRightTangent(topRightTangent).rightTopVertex(rightTopVertex).rightTopTangent(rightTopTangent).rightBottomTangent(rightBottomTangent).bottomRightVertex(bottomRightVertex).bottomRightTangent(bottomRightTangent).bottomLeftTangent(bottomLeftTangent).leftBottomVertex(leftBottomVertex).leftBottomTangent(leftBottomTangent).leftTopTangent(leftTopTangent).quality(quality).build());
    }

    /**
     * Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bezier Warp` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBezierWarp(CreateBezierWarpOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createBezierWarp(new CreateBezierWarpRequest()
            .bottomLeftTangent(options.bottomLeftTangent)
            .bottomRightTangent(options.bottomRightTangent)
            .bottomRightVertex(options.bottomRightVertex)
            .leftBottomTangent(options.leftBottomTangent)
            .leftBottomVertex(options.leftBottomVertex)
            .leftTopTangent(options.leftTopTangent)
            .quality(options.quality)
            .rightBottomTangent(options.rightBottomTangent)
            .rightTopTangent(options.rightTopTangent)
            .rightTopVertex(options.rightTopVertex)
            .topLeftTangent(options.topLeftTangent)
            .topLeftVertex(options.topLeftVertex)
            .topRightTangent(options.topRightTangent));
    }

    /**
     * Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param hradius Horizontal Radius [range 0..4000].
     * @param vradius Vertical Radius [range 0..4000].
     * @param center Bulge Center.
     * @param height Bulge Height [range -4..4].
     * @param taperRadius Taper Radius [range 0..100].
     * @param antialiasing Antialiasing (Best Qual Only) (0: Low, 1: High).
     * @param pinAllEdges Pin All Edges.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBulge(Double hradius, Double vradius, Vector2 center, Double height, Double taperRadius, Long antialiasing, Boolean pinAllEdges) throws ApiException {
        return createBulge(CreateBulgeOptions.builder().hradius(hradius).vradius(vradius).center(center).height(height).taperRadius(taperRadius).antialiasing(antialiasing).pinAllEdges(pinAllEdges).build());
    }

    /**
     * Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bulge` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBulge(CreateBulgeOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createBulge(new CreateBulgeRequest()
            .antialiasing(options.antialiasing)
            .center(options.center)
            .height(options.height)
            .hradius(options.hradius)
            .pinAllEdges(options.pinAllEdges)
            .taperRadius(options.taperRadius)
            .vradius(options.vradius));
    }

    /**
     * Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param ul Upper Left.
     * @param ur Upper Right.
     * @param ll Lower Left.
     * @param lr Lower Right.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCornerPin(Vector2 ul, Vector2 ur, Vector2 ll, Vector2 lr) throws ApiException {
        return createCornerPin(CreateCornerPinOptions.builder().ul(ul).ur(ur).ll(ll).lr(lr).build());
    }

    /**
     * Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Corner Pin` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCornerPin(CreateCornerPinOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createCornerPin(new CreateCornerPinRequest()
            .ll(options.ll)
            .lr(options.lr)
            .ul(options.ul)
            .ur(options.ur));
    }

    /**
     * Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param scale Scale [range 100..1000].
     * @param reduceNoise Reduce Noise [range 0..100].
     * @param detail Detail [range 0..100].
     * @param alpha Alpha (0: Bilinear, 1: Bicubic).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDetailPreservingUpscale(Double scale, Double reduceNoise, Double detail, Long alpha) throws ApiException {
        return createDetailPreservingUpscale(CreateDetailPreservingUpscaleOptions.builder().scale(scale).reduceNoise(reduceNoise).detail(detail).alpha(alpha).build());
    }

    /**
     * Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Detail-preserving Upscale` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDetailPreservingUpscale(CreateDetailPreservingUpscaleOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createDetailPreservingUpscale(new CreateDetailPreservingUpscaleRequest()
            .alpha(options.alpha)
            .detail(options.detail)
            .reduceNoise(options.reduceNoise)
            .scale(options.scale));
    }

    /**
     * Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param from From.
     * @param to To.
     * @param reach Reach [range -100..100].
     * @param radius Radius [range 0..4000].
     * @param tipType Tip Type (0: Rounded, 1: Flat).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDirectionalSmear(Vector2 from, Vector2 to, Double reach, Double radius, Long tipType) throws ApiException {
        return createDirectionalSmear(CreateDirectionalSmearOptions.builder().from(from).to(to).reach(reach).radius(radius).tipType(tipType).build());
    }

    /**
     * Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Directional Smear` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDirectionalSmear(CreateDirectionalSmearOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createDirectionalSmear(new CreateDirectionalSmearRequest()
            .from(options.from)
            .radius(options.radius)
            .reach(options.reach)
            .tipType(options.tipType)
            .to(options.to));
    }

    /**
     * Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param displacementMapLayer Displacement Map Layer.
     * @param useForHorizontal Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     * @param maxHorizontal Max Horizontal Displacement [range -32000..32000].
     * @param useForVertical Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     * @param maxVertical Max Vertical Displacement [range -32000..32000].
     * @param displacementMapBehavior Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).
     * @param wrapPixelsAround Wrap Pixels Around.
     * @param expandOutput Expand Output.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDisplacementMap(Integer displacementMapLayer, Long useForHorizontal, Double maxHorizontal, Long useForVertical, Double maxVertical, Long displacementMapBehavior, Boolean wrapPixelsAround, Boolean expandOutput) throws ApiException {
        return createDisplacementMap(CreateDisplacementMapOptions.builder().displacementMapLayer(displacementMapLayer).useForHorizontal(useForHorizontal).maxHorizontal(maxHorizontal).useForVertical(useForVertical).maxVertical(maxVertical).displacementMapBehavior(displacementMapBehavior).wrapPixelsAround(wrapPixelsAround).expandOutput(expandOutput).build());
    }

    /**
     * Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Displacement Map` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDisplacementMap(CreateDisplacementMapOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createDisplacementMap(new CreateDisplacementMapRequest()
            .displacementMapBehavior(options.displacementMapBehavior)
            .displacementMapLayer(options.displacementMapLayer)
            .expandOutput(options.expandOutput)
            .maxHorizontal(options.maxHorizontal)
            .maxVertical(options.maxVertical)
            .useForHorizontal(options.useForHorizontal)
            .useForVertical(options.useForVertical)
            .wrapPixelsAround(options.wrapPixelsAround));
    }

    /**
     * Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param finerControls Finer Controls.
     * @param knot1 Knot 1.
     * @param amount1 Amount 1 [range -400..100].
     * @param knot2 Knot 2.
     * @param amount2 Amount 2 [range -400..100].
     * @param tileEdges Tile Edges.
     * @param antialiasing Antialiasing (0: Low, 1: Medium, 2: High).
     * @param falloff Falloff [range 0.01..10].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDualLensWarp(Boolean finerControls, Vector2 knot1, Double amount1, Vector2 knot2, Double amount2, Boolean tileEdges, Long antialiasing, Double falloff) throws ApiException {
        return createDualLensWarp(CreateDualLensWarpOptions.builder().finerControls(finerControls).knot1(knot1).amount1(amount1).knot2(knot2).amount2(amount2).tileEdges(tileEdges).antialiasing(antialiasing).falloff(falloff).build());
    }

    /**
     * Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dual Lens Warp` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDualLensWarp(CreateDualLensWarpOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createDualLensWarp(new CreateDualLensWarpRequest()
            .amount1(options.amount1)
            .amount2(options.amount2)
            .antialiasing(options.antialiasing)
            .falloff(options.falloff)
            .finerControls(options.finerControls)
            .knot1(options.knot1)
            .knot2(options.knot2)
            .tileEdges(options.tileEdges));
    }

    /**
     * Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param pointA Point A.
     * @param pointB Point B.
     * @param split1 Split 1 [range 0..1000].
     * @param split2 Split 2 [range 0..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDualSplitWarp(Vector2 pointA, Vector2 pointB, Double split1, Double split2) throws ApiException {
        return createDualSplitWarp(CreateDualSplitWarpOptions.builder().pointA(pointA).pointB(pointB).split1(split1).split2(split2).build());
    }

    /**
     * Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dual Split Warp` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDualSplitWarp(CreateDualSplitWarpOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createDualSplitWarp(new CreateDualSplitWarpRequest()
            .pointA(options.pointA)
            .pointB(options.pointB)
            .split1(options.split1)
            .split2(options.split2));
    }

    /**
     * Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range -200..200].
     * @param style Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer).
     * @param adjustToDistance Adjust To Distance.
     * @param top Top.
     * @param base Base.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFlexibleBend(Double amount, Long style, Boolean adjustToDistance, Vector2 top, Vector2 base) throws ApiException {
        return createFlexibleBend(CreateFlexibleBendOptions.builder().amount(amount).style(style).adjustToDistance(adjustToDistance).top(top).base(base).build());
    }

    /**
     * Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Flexible Bend` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFlexibleBend(CreateFlexibleBendOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createFlexibleBend(new CreateFlexibleBendRequest()
            .adjustToDistance(options.adjustToDistance)
            .amount(options.amount)
            .base(options.base)
            .style(options.style)
            .top(options.top));
    }

    /**
     * Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param size Size [range 0..400].
     * @param convergence Convergence [range -100..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLensDistortion(Vector2 center, Double size, Double convergence) throws ApiException {
        return createLensDistortion(CreateLensDistortionOptions.builder().center(center).size(size).convergence(convergence).build());
    }

    /**
     * Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lens Distortion` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLensDistortion(CreateLensDistortionOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createLensDistortion(new CreateLensDistortionRequest()
            .center(options.center)
            .convergence(options.convergence)
            .size(options.size));
    }

    /**
     * Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param tool Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw).
     * @param brushSize Brush Size [range 1..600].
     * @param brushPressure Brush Pressure [range 1..100].
     * @param freezeAreaMask Freeze Area Mask.
     * @param turbulentJitter Turbulent Jitter [range 1..100].
     * @param reconstructionMode Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).
     * @param viewFreezeAreaMask View Freeze Area Mask.
     * @param viewMesh View Mesh.
     * @param meshSize Mesh Size (0: Small, 1: Medium, 2: Large).
     * @param meshColor Mesh Color.
     * @param distortionMeshOffset Distortion Mesh Offset.
     * @param distortionPercentage Distortion Percentage [range 0..200].
     * @param distortionDisplayQuality Distortion Display Quality (0: Draft, 1: Smooth).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLiquify(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode, Boolean viewFreezeAreaMask, Boolean viewMesh, Long meshSize, Color4 meshColor, Vector2 distortionMeshOffset, Double distortionPercentage, Long distortionDisplayQuality) throws ApiException {
        return createLiquify(CreateLiquifyOptions.builder().tool(tool).brushSize(brushSize).brushPressure(brushPressure).freezeAreaMask(freezeAreaMask).turbulentJitter(turbulentJitter).reconstructionMode(reconstructionMode).viewFreezeAreaMask(viewFreezeAreaMask).viewMesh(viewMesh).meshSize(meshSize).meshColor(meshColor).distortionMeshOffset(distortionMeshOffset).distortionPercentage(distortionPercentage).distortionDisplayQuality(distortionDisplayQuality).build());
    }

    /**
     * Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Liquify` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLiquify(CreateLiquifyOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createLiquify(new CreateLiquifyRequest()
            .brushPressure(options.brushPressure)
            .brushSize(options.brushSize)
            .distortionDisplayQuality(options.distortionDisplayQuality)
            .distortionMeshOffset(options.distortionMeshOffset)
            .distortionPercentage(options.distortionPercentage)
            .freezeAreaMask(options.freezeAreaMask)
            .meshColor(options.meshColor)
            .meshSize(options.meshSize)
            .reconstructionMode(options.reconstructionMode)
            .tool(options.tool)
            .turbulentJitter(options.turbulentJitter)
            .viewFreezeAreaMask(options.viewFreezeAreaMask)
            .viewMesh(options.viewMesh));
    }

    /**
     * Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param shape Shape (0: Circle, 1: Square).
     * @param center Center.
     * @param magnification Magnification [range 1..10000].
     * @param link Link (0: None, 1: Size To Magnification, 2: Size & Feather To Magnification).
     * @param size Size [range 0..4000].
     * @param feather Feather [range 0..4000].
     * @param opacity Opacity [range 0..100].
     * @param scaling Scaling (0: Standard, 1: Soft, 2: Scatter).
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
     * @param resizeLayer Resize Layer.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMagnify(Long shape, Vector2 center, Double magnification, Long link, Double size, Double feather, Double opacity, Long scaling, Long blendingMode, Boolean resizeLayer) throws ApiException {
        return createMagnify(CreateMagnifyOptions.builder().shape(shape).center(center).magnification(magnification).link(link).size(size).feather(feather).opacity(opacity).scaling(scaling).blendingMode(blendingMode).resizeLayer(resizeLayer).build());
    }

    /**
     * Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Magnify` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMagnify(CreateMagnifyOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createMagnify(new CreateMagnifyRequest()
            .blendingMode(options.blendingMode)
            .center(options.center)
            .feather(options.feather)
            .link(options.link)
            .magnification(options.magnification)
            .opacity(options.opacity)
            .resizeLayer(options.resizeLayer)
            .scaling(options.scaling)
            .shape(options.shape)
            .size(options.size));
    }

    /**
     * Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param rows Rows [range 1..31].
     * @param columns Columns [range 1..31].
     * @param quality Quality [range 1..10].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMeshWarp(Double rows, Double columns, Double quality) throws ApiException {
        return createMeshWarp(CreateMeshWarpOptions.builder().rows(rows).columns(columns).quality(quality).build());
    }

    /**
     * Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mesh Warp` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMeshWarp(CreateMeshWarpOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createMeshWarp(new CreateMeshWarpRequest()
            .columns(options.columns)
            .quality(options.quality)
            .rows(options.rows));
    }

    /**
     * Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param center Reflection Center.
     * @param angle Reflection Angle.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMirror(Vector2 center, Double angle) throws ApiException {
        return createMirror(CreateMirrorOptions.builder().center(center).angle(angle).build());
    }

    /**
     * Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mirror` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMirror(CreateMirrorOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createMirror(new CreateMirrorRequest()
            .angle(options.angle)
            .center(options.center));
    }

    /**
     * Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param shift Shift Center To.
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOffset(Vector2 shift, Double blend) throws ApiException {
        return createOffset(CreateOffsetOptions.builder().shift(shift).blend(blend).build());
    }

    /**
     * Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Offset` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOffset(CreateOffsetOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createOffset(new CreateOffsetRequest()
            .blend(options.blend)
            .shift(options.shift));
    }

    /**
     * Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param fieldOfView Field Of View (FOV) [range 0..180].
     * @param reverseLensDistortion Reverse Lens Distortion.
     * @param fovOrientation FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal).
     * @param viewCenter View Center.
     * @param optimalPixels Optimal Pixels (Invalidates Resize).
     * @param resize Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOpticsCompensation(Double fieldOfView, Boolean reverseLensDistortion, Long fovOrientation, Vector2 viewCenter, Boolean optimalPixels, Long resize) throws ApiException {
        return createOpticsCompensation(CreateOpticsCompensationOptions.builder().fieldOfView(fieldOfView).reverseLensDistortion(reverseLensDistortion).fovOrientation(fovOrientation).viewCenter(viewCenter).optimalPixels(optimalPixels).resize(resize).build());
    }

    /**
     * Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Optics Compensation` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOpticsCompensation(CreateOpticsCompensationOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createOpticsCompensation(new CreateOpticsCompensationRequest()
            .fieldOfView(options.fieldOfView)
            .fovOrientation(options.fovOrientation)
            .optimalPixels(options.optimalPixels)
            .resize(options.resize)
            .reverseLensDistortion(options.reverseLensDistortion)
            .viewCenter(options.viewCenter));
    }

    /**
     * Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param blobLayer Blob Layer.
     * @param property Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     * @param softness Softness [range 0..500].
     * @param cutAway Cut Away [range 0..100].
     * @param using Using (0: Effect Light, 1: AE Lights).
     * @param lightIntensity Light Intensity [range 0..1000].
     * @param lightColor Light Color.
     * @param lightType Light Type (0: Distant Light, 1: Point Light).
     * @param lightHeight Light Height [range 0..100].
     * @param lightPosition Light Position.
     * @param lightDirection Light Direction.
     * @param ambient Ambient [range 0..200].
     * @param diffuse Diffuse [range 0..200].
     * @param specular Specular [range 0..200].
     * @param roughness Roughness [range 0.001..1].
     * @param metal Metal [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOrganicDisplacement(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal) throws ApiException {
        return createOrganicDisplacement(CreateOrganicDisplacementOptions.builder().blobLayer(blobLayer).property(property).softness(softness).cutAway(cutAway).using(using).lightIntensity(lightIntensity).lightColor(lightColor).lightType(lightType).lightHeight(lightHeight).lightPosition(lightPosition).lightDirection(lightDirection).ambient(ambient).diffuse(diffuse).specular(specular).roughness(roughness).metal(metal).build());
    }

    /**
     * Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Organic Displacement` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOrganicDisplacement(CreateOrganicDisplacementOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createOrganicDisplacement(new CreateOrganicDisplacementRequest()
            .ambient(options.ambient)
            .blobLayer(options.blobLayer)
            .cutAway(options.cutAway)
            .diffuse(options.diffuse)
            .lightColor(options.lightColor)
            .lightDirection(options.lightDirection)
            .lightHeight(options.lightHeight)
            .lightIntensity(options.lightIntensity)
            .lightPosition(options.lightPosition)
            .lightType(options.lightType)
            .metal(options.metal)
            .property(options.property)
            .roughness(options.roughness)
            .softness(options.softness)
            .specular(options.specular)
            .using(options.using));
    }

    /**
     * Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param controls Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner).
     * @param foldPosition Fold Position.
     * @param foldDirection Fold Direction.
     * @param foldRadius Fold Radius [range 0..1000].
     * @param lightDirection Light Direction.
     * @param render Render (0: Front & Back Page, 1: Back Page, 2: Front Page).
     * @param backPage Back Page.
     * @param backPageOpacity Back Opacity [range 0..100].
     * @param paperColor Paper Color.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPageCurl(Long controls, Vector2 foldPosition, Double foldDirection, Double foldRadius, Double lightDirection, Long render, Integer backPage, Double backPageOpacity, Color4 paperColor) throws ApiException {
        return createPageCurl(CreatePageCurlOptions.builder().controls(controls).foldPosition(foldPosition).foldDirection(foldDirection).foldRadius(foldRadius).lightDirection(lightDirection).render(render).backPage(backPage).backPageOpacity(backPageOpacity).paperColor(paperColor).build());
    }

    /**
     * Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Page Curl` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPageCurl(CreatePageCurlOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createPageCurl(new CreatePageCurlRequest()
            .backPage(options.backPage)
            .backPageOpacity(options.backPageOpacity)
            .controls(options.controls)
            .foldDirection(options.foldDirection)
            .foldPosition(options.foldPosition)
            .foldRadius(options.foldRadius)
            .lightDirection(options.lightDirection)
            .paperColor(options.paperColor)
            .render(options.render));
    }

    /**
     * Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param topLeft Top Left.
     * @param topRight Top Right.
     * @param bottomLeft Bottom Left.
     * @param bottomRight Bottom Right.
     * @param perspective Perspective [range 0..100].
     * @param unstretch Unstretch.
     * @param expandTop Top [range -200..1000].
     * @param expandLeft Left [range -200..1000].
     * @param expandRight Right [range -200..1000].
     * @param expandBottom Bottom [range -200..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPerspectivePin(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft, Vector2 bottomRight, Double perspective, Boolean unstretch, Double expandTop, Double expandLeft, Double expandRight, Double expandBottom) throws ApiException {
        return createPerspectivePin(CreatePerspectivePinOptions.builder().topLeft(topLeft).topRight(topRight).bottomLeft(bottomLeft).bottomRight(bottomRight).perspective(perspective).unstretch(unstretch).expandTop(expandTop).expandLeft(expandLeft).expandRight(expandRight).expandBottom(expandBottom).build());
    }

    /**
     * Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Perspective Pin` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPerspectivePin(CreatePerspectivePinOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createPerspectivePin(new CreatePerspectivePinRequest()
            .bottomLeft(options.bottomLeft)
            .bottomRight(options.bottomRight)
            .expandBottom(options.expandBottom)
            .expandLeft(options.expandLeft)
            .expandRight(options.expandRight)
            .expandTop(options.expandTop)
            .perspective(options.perspective)
            .topLeft(options.topLeft)
            .topRight(options.topRight)
            .unstretch(options.unstretch));
    }

    /**
     * Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param interpolation Interpolation [range 0..100].
     * @param conversion Type of Conversion (0: Rect to Polar, 1: Polar to Rect).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPolarCoordinates(Double interpolation, Long conversion) throws ApiException {
        return createPolarCoordinates(CreatePolarCoordinatesOptions.builder().interpolation(interpolation).conversion(conversion).build());
    }

    /**
     * Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Polar Coordinates` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPolarCoordinates(CreatePolarCoordinatesOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createPolarCoordinates(new CreatePolarCoordinatesRequest()
            .conversion(options.conversion)
            .interpolation(options.interpolation));
    }

    /**
     * Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param pulseLevel Pulse Level (animate) [range -1000..1000].
     * @param timeSpan Time Span (sec) [range 0.01..100].
     * @param amplitude Amplitude [range -1000..1000].
     * @param renderBump Render Bump As Well.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPulsedRipple(Vector2 center, Double pulseLevel, Double timeSpan, Double amplitude, Boolean renderBump) throws ApiException {
        return createPulsedRipple(CreatePulsedRippleOptions.builder().center(center).pulseLevel(pulseLevel).timeSpan(timeSpan).amplitude(amplitude).renderBump(renderBump).build());
    }

    /**
     * Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pulsed Ripple` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPulsedRipple(CreatePulsedRippleOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createPulsedRipple(new CreatePulsedRippleRequest()
            .amplitude(options.amplitude)
            .center(options.center)
            .pulseLevel(options.pulseLevel)
            .renderBump(options.renderBump)
            .timeSpan(options.timeSpan));
    }

    /**
     * Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param refinement Mesh Rotation Refinement [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPuppet(Double refinement) throws ApiException {
        return createPuppet(CreatePuppetOptions.builder().refinement(refinement).build());
    }

    /**
     * Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Puppet` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPuppet(CreatePuppetOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createPuppet(new CreatePuppetRequest()
            .refinement(options.refinement));
    }

    /**
     * Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param sourceMask Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param destinationMask Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param boundaryMask Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param percent Percent [range 0..100].
     * @param elasticity Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
     * @param interpolation Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createReshape(Long sourceMask, Long destinationMask, Long boundaryMask, Double percent, Long elasticity, Long interpolation) throws ApiException {
        return createReshape(CreateReshapeOptions.builder().sourceMask(sourceMask).destinationMask(destinationMask).boundaryMask(boundaryMask).percent(percent).elasticity(elasticity).interpolation(interpolation).build());
    }

    /**
     * Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reshape` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createReshape(CreateReshapeOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createReshape(new CreateReshapeRequest()
            .boundaryMask(options.boundaryMask)
            .destinationMask(options.destinationMask)
            .elasticity(options.elasticity)
            .interpolation(options.interpolation)
            .percent(options.percent)
            .sourceMask(options.sourceMask));
    }

    /**
     * Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..100].
     * @param center Center of Ripple.
     * @param conversion Type of Conversion (0: Asymmetric, 1: Symmetric).
     * @param speed Wave Speed [range -15..15].
     * @param waveWidth Wave Width [range 1..1000].
     * @param waveHeight Wave Height [range 0..400].
     * @param phase Ripple Phase.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRipple(Double radius, Vector2 center, Long conversion, Double speed, Double waveWidth, Double waveHeight, Double phase) throws ApiException {
        return createRipple(CreateRippleOptions.builder().radius(radius).center(center).conversion(conversion).speed(speed).waveWidth(waveWidth).waveHeight(waveHeight).phase(phase).build());
    }

    /**
     * Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ripple` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRipple(CreateRippleOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createRipple(new CreateRippleRequest()
            .center(options.center)
            .conversion(options.conversion)
            .phase(options.phase)
            .radius(options.radius)
            .speed(options.speed)
            .waveHeight(options.waveHeight)
            .waveWidth(options.waveWidth));
    }

    /**
     * Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param rollingShutterRate Rolling Shutter Rate [range 0..100].
     * @param scanDirection Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left).
     * @param advancedMethod Method (0: Warp, 1: Pixel Motion).
     * @param advancedDetailedAnalysis Detailed Analysis.
     * @param advancedPixelMotionDetail Pixel Motion Detail [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRollingShutterRepair(Double rollingShutterRate, Long scanDirection, Long advancedMethod, Boolean advancedDetailedAnalysis, Double advancedPixelMotionDetail) throws ApiException {
        return createRollingShutterRepair(CreateRollingShutterRepairOptions.builder().rollingShutterRate(rollingShutterRate).scanDirection(scanDirection).advancedMethod(advancedMethod).advancedDetailedAnalysis(advancedDetailedAnalysis).advancedPixelMotionDetail(advancedPixelMotionDetail).build());
    }

    /**
     * Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Rolling Shutter Repair` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRollingShutterRepair(CreateRollingShutterRepairOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createRollingShutterRepair(new CreateRollingShutterRepairRequest()
            .advancedDetailedAnalysis(options.advancedDetailedAnalysis)
            .advancedMethod(options.advancedMethod)
            .advancedPixelMotionDetail(options.advancedPixelMotionDetail)
            .rollingShutterRate(options.rollingShutterRate)
            .scanDirection(options.scanDirection));
    }

    /**
     * Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param scale Scale [range 1..10000].
     * @param center Center.
     * @param blendWithOriginal Blend w. Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScaledTiles(Double scale, Vector2 center, Double blendWithOriginal) throws ApiException {
        return createScaledTiles(CreateScaledTilesOptions.builder().scale(scale).center(center).blendWithOriginal(blendWithOriginal).build());
    }

    /**
     * Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scaled Tiles` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScaledTiles(CreateScaledTilesOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createScaledTiles(new CreateScaledTilesRequest()
            .blendWithOriginal(options.blendWithOriginal)
            .center(options.center)
            .scale(options.scale));
    }

    /**
     * Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param slant Slant [range -1000..1000].
     * @param stretching Stretching.
     * @param height Height [range -1000..1000].
     * @param floor Floor.
     * @param setColor Set Color.
     * @param color Color.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSlant(Double slant, Boolean stretching, Double height, Vector2 floor, Boolean setColor, Color4 color) throws ApiException {
        return createSlant(CreateSlantOptions.builder().slant(slant).stretching(stretching).height(height).floor(floor).setColor(setColor).color(color).build());
    }

    /**
     * Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Slant` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSlant(CreateSlantOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createSlant(new CreateSlantRequest()
            .color(options.color)
            .floor(options.floor)
            .height(options.height)
            .setColor(options.setColor)
            .slant(options.slant)
            .stretching(options.stretching));
    }

    /**
     * Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param sourceMask Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param boundaryMask Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param maskOffset Mask Offset.
     * @param maskRotation Mask Rotation.
     * @param maskScale Mask Scale [range 1..1000].
     * @param percent Percent [range 0..100].
     * @param elasticity Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
     * @param interpolation Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSmear(Long sourceMask, Long boundaryMask, Vector2 maskOffset, Double maskRotation, Double maskScale, Double percent, Long elasticity, Long interpolation) throws ApiException {
        return createSmear(CreateSmearOptions.builder().sourceMask(sourceMask).boundaryMask(boundaryMask).maskOffset(maskOffset).maskRotation(maskRotation).maskScale(maskScale).percent(percent).elasticity(elasticity).interpolation(interpolation).build());
    }

    /**
     * Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Smear` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSmear(CreateSmearOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createSmear(new CreateSmearRequest()
            .boundaryMask(options.boundaryMask)
            .elasticity(options.elasticity)
            .interpolation(options.interpolation)
            .maskOffset(options.maskOffset)
            .maskRotation(options.maskRotation)
            .maskScale(options.maskScale)
            .percent(options.percent)
            .sourceMask(options.sourceMask));
    }

    /**
     * Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..2500].
     * @param center Center of Sphere.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSpherize(Double radius, Vector2 center) throws ApiException {
        return createSpherize(CreateSpherizeOptions.builder().radius(radius).center(center).build());
    }

    /**
     * Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Spherize` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSpherize(CreateSpherizeOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createSpherize(new CreateSpherizeRequest()
            .center(options.center)
            .radius(options.radius));
    }

    /**
     * Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param pointA Point A.
     * @param pointB Point B.
     * @param split Split [range 0..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSplitWarp(Vector2 pointA, Vector2 pointB, Double split) throws ApiException {
        return createSplitWarp(CreateSplitWarpOptions.builder().pointA(pointA).pointB(pointB).split(split).build());
    }

    /**
     * Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Split Warp` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSplitWarp(CreateSplitWarpOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createSplitWarp(new CreateSplitWarpRequest()
            .pointA(options.pointA)
            .pointB(options.pointB)
            .split(options.split));
    }

    /**
     * Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param horizontalScale Horizontal Scale [range 1..1000].
     * @param verticalScale Vertical Scale [range 1..1000].
     * @param tileSize Tile Size [range 0.5..100].
     * @param rotation Rotation.
     * @param cutTiles Cut Tiles.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTileGrid(Double horizontalScale, Double verticalScale, Double tileSize, Double rotation, Boolean cutTiles) throws ApiException {
        return createTileGrid(CreateTileGridOptions.builder().horizontalScale(horizontalScale).verticalScale(verticalScale).tileSize(tileSize).rotation(rotation).cutTiles(cutTiles).build());
    }

    /**
     * Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tile Grid` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTileGrid(CreateTileGridOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createTileGrid(new CreateTileGridRequest()
            .cutTiles(options.cutTiles)
            .horizontalScale(options.horizontalScale)
            .rotation(options.rotation)
            .tileSize(options.tileSize)
            .verticalScale(options.verticalScale));
    }

    /**
     * Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param anchor Anchor Point.
     * @param position Position.
     * @param uniform Uniform Scale.
     * @param scaleHeight Scale Height [range -30000..30000].
     * @param scaleWidth Scale Width [range -30000..30000].
     * @param skew Skew [range -70..70].
     * @param skewAxis Skew Axis.
     * @param rotation Rotation.
     * @param opacity Opacity [range 0..100].
     * @param useCompositionShutterAngle Use Composition's Shutter Angle.
     * @param shutterAngle Shutter Angle [range 0..720].
     * @param sampling Sampling (0: Bilinear, 1: Bicubic).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTransform(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth, Double skew, Double skewAxis, Double rotation, Double opacity, Boolean useCompositionShutterAngle, Double shutterAngle, Long sampling) throws ApiException {
        return createTransform(CreateTransformOptions.builder().anchor(anchor).position(position).uniform(uniform).scaleHeight(scaleHeight).scaleWidth(scaleWidth).skew(skew).skewAxis(skewAxis).rotation(rotation).opacity(opacity).useCompositionShutterAngle(useCompositionShutterAngle).shutterAngle(shutterAngle).sampling(sampling).build());
    }

    /**
     * Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Transform` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTransform(CreateTransformOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createTransform(new CreateTransformRequest()
            .anchor(options.anchor)
            .opacity(options.opacity)
            .position(options.position)
            .rotation(options.rotation)
            .sampling(options.sampling)
            .scaleHeight(options.scaleHeight)
            .scaleWidth(options.scaleWidth)
            .shutterAngle(options.shutterAngle)
            .skew(options.skew)
            .skewAxis(options.skewAxis)
            .uniform(options.uniform)
            .useCompositionShutterAngle(options.useCompositionShutterAngle));
    }

    /**
     * Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param displacement Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).
     * @param amount Amount [range -10000..10000].
     * @param size Size [range 2..4000].
     * @param offset Offset (Turbulence).
     * @param complexity Complexity [range 1..10].
     * @param evolution Evolution.
     * @param evolutionOptionsCycleEvolution Cycle Evolution.
     * @param evolutionOptionsCycle Cycle (in Revolutions) [range 1..1000].
     * @param evolutionOptionsRandomSeed Random Seed [range 0..100000].
     * @param pinning Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked).
     * @param resizeLayer Resize Layer.
     * @param antialiasing Antialiasing for Best Quality (0: Low, 1: High).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTurbulentDisplace(Long displacement, Double amount, Double size, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed, Long pinning, Boolean resizeLayer, Long antialiasing) throws ApiException {
        return createTurbulentDisplace(CreateTurbulentDisplaceOptions.builder().displacement(displacement).amount(amount).size(size).offset(offset).complexity(complexity).evolution(evolution).evolutionOptionsCycleEvolution(evolutionOptionsCycleEvolution).evolutionOptionsCycle(evolutionOptionsCycle).evolutionOptionsRandomSeed(evolutionOptionsRandomSeed).pinning(pinning).resizeLayer(resizeLayer).antialiasing(antialiasing).build());
    }

    /**
     * Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Turbulent Displace` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTurbulentDisplace(CreateTurbulentDisplaceOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createTurbulentDisplace(new CreateTurbulentDisplaceRequest()
            .amount(options.amount)
            .antialiasing(options.antialiasing)
            .complexity(options.complexity)
            .displacement(options.displacement)
            .evolution(options.evolution)
            .evolutionOptionsCycle(options.evolutionOptionsCycle)
            .evolutionOptionsCycleEvolution(options.evolutionOptionsCycleEvolution)
            .evolutionOptionsRandomSeed(options.evolutionOptionsRandomSeed)
            .offset(options.offset)
            .pinning(options.pinning)
            .resizeLayer(options.resizeLayer)
            .size(options.size));
    }

    /**
     * Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param angle Angle.
     * @param radius Twirl Radius [range 0..100].
     * @param center Twirl Center.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTwirl(Double angle, Double radius, Vector2 center) throws ApiException {
        return createTwirl(CreateTwirlOptions.builder().angle(angle).radius(radius).center(center).build());
    }

    /**
     * Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twirl` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTwirl(CreateTwirlOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createTwirl(new CreateTwirlRequest()
            .angle(options.angle)
            .center(options.center)
            .radius(options.radius));
    }

    /**
     * Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param angle Angle.
     * @param radius Twirl Radius [range 0..100].
     * @param center Twirl Center.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTwirlLegacy(Double angle, Double radius, Vector2 center) throws ApiException {
        return createTwirlLegacy(CreateTwirlLegacyOptions.builder().angle(angle).radius(radius).center(center).build());
    }

    /**
     * Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twirl (Legacy)` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTwirlLegacy(CreateTwirlLegacyOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createTwirlLegacy(new CreateTwirlLegacyRequest()
            .angle(options.angle)
            .center(options.center)
            .radius(options.radius));
    }

    /**
     * Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param bend Bend.
     * @param start Start.
     * @param end End.
     * @param renderPrestart Render Prestart (0: None, 1: Static).
     * @param distort Distort (0: Normal, 1: Preserve Length).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTwoPointBend(Double bend, Vector2 start, Vector2 end, Long renderPrestart, Long distort) throws ApiException {
        return createTwoPointBend(CreateTwoPointBendOptions.builder().bend(bend).start(start).end(end).renderPrestart(renderPrestart).distort(distort).build());
    }

    /**
     * Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Two-Point Bend` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTwoPointBend(CreateTwoPointBendOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createTwoPointBend(new CreateTwoPointBendRequest()
            .bend(options.bend)
            .distort(options.distort)
            .end(options.end)
            .renderPrestart(options.renderPrestart)
            .start(options.start));
    }

    /**
     * Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param warpStyle Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist).
     * @param warpAxis Warp Axis (0: Horizontal, 1: Vertical).
     * @param bend Bend [range -100..100].
     * @param horizontalDistortion Horizontal Distortion [range -100..100].
     * @param verticalDistortion Vertical Distortion [range -100..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWarp(Long warpStyle, Long warpAxis, Double bend, Double horizontalDistortion, Double verticalDistortion) throws ApiException {
        return createWarp(CreateWarpOptions.builder().warpStyle(warpStyle).warpAxis(warpAxis).bend(bend).horizontalDistortion(horizontalDistortion).verticalDistortion(verticalDistortion).build());
    }

    /**
     * Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWarp(CreateWarpOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createWarp(new CreateWarpRequest()
            .bend(options.bend)
            .horizontalDistortion(options.horizontalDistortion)
            .verticalDistortion(options.verticalDistortion)
            .warpAxis(options.warpAxis)
            .warpStyle(options.warpStyle));
    }

    /**
     * Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param stabilizationResult Result (0: Smooth Motion, 1: No Motion).
     * @param stabilizationSmoothness Smoothness [range 0..1000].
     * @param stabilizationMethod Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).
     * @param stabilizationPreserveScale Preserve Scale.
     * @param bordersFraming Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges).
     * @param bordersAutoScaleMaximumScale Maximum Scale [range 100..1000].
     * @param bordersAutoScaleActionSafeMargin Action-safe Margin [range 0..45].
     * @param bordersAdditionalScale Additional Scale [range 1..1000].
     * @param advancedDetailedAnalysis Detailed Analysis.
     * @param advancedFastAnalysis Fast Analysis.
     * @param advancedRollingShutterRipple Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).
     * @param advancedCropLessSmoothMore Crop Less <-> Smooth More [range 0..100].
     * @param advancedSynthesizeInputRange Synthesis Input Range (seconds) [range 0..10].
     * @param advancedSynthesizeEdgeFeather Synthesis Edge Feather [range 0..100].
     * @param advancedEdgeCroppingLeft Left [range 0..1000].
     * @param advancedEdgeCroppingTop Top [range 0..1000].
     * @param advancedEdgeCroppingRight Right [range 0..1000].
     * @param advancedEdgeCroppingBottom Bottom [range 0..1000].
     * @param advancedObjective Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).
     * @param advancedTargetLayer Target Layer.
     * @param advancedHideWarningBanner Hide Warning Banner.
     * @param advancedShowTrackPoints Show Track Points.
     * @param advancedTrackPointSize Track Point Size [range 0..1000].
     * @param advancedAutoDeletePoints Auto-delete Points Across Time.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWarpStabilizer(Long stabilizationResult, Double stabilizationSmoothness, Long stabilizationMethod, Boolean stabilizationPreserveScale, Long bordersFraming, Double bordersAutoScaleMaximumScale, Double bordersAutoScaleActionSafeMargin, Double bordersAdditionalScale, Boolean advancedDetailedAnalysis, Boolean advancedFastAnalysis, Long advancedRollingShutterRipple, Double advancedCropLessSmoothMore, Double advancedSynthesizeInputRange, Double advancedSynthesizeEdgeFeather, Double advancedEdgeCroppingLeft, Double advancedEdgeCroppingTop, Double advancedEdgeCroppingRight, Double advancedEdgeCroppingBottom, Long advancedObjective, Integer advancedTargetLayer, Boolean advancedHideWarningBanner, Boolean advancedShowTrackPoints, Double advancedTrackPointSize, Boolean advancedAutoDeletePoints) throws ApiException {
        return createWarpStabilizer(CreateWarpStabilizerOptions.builder().stabilizationResult(stabilizationResult).stabilizationSmoothness(stabilizationSmoothness).stabilizationMethod(stabilizationMethod).stabilizationPreserveScale(stabilizationPreserveScale).bordersFraming(bordersFraming).bordersAutoScaleMaximumScale(bordersAutoScaleMaximumScale).bordersAutoScaleActionSafeMargin(bordersAutoScaleActionSafeMargin).bordersAdditionalScale(bordersAdditionalScale).advancedDetailedAnalysis(advancedDetailedAnalysis).advancedFastAnalysis(advancedFastAnalysis).advancedRollingShutterRipple(advancedRollingShutterRipple).advancedCropLessSmoothMore(advancedCropLessSmoothMore).advancedSynthesizeInputRange(advancedSynthesizeInputRange).advancedSynthesizeEdgeFeather(advancedSynthesizeEdgeFeather).advancedEdgeCroppingLeft(advancedEdgeCroppingLeft).advancedEdgeCroppingTop(advancedEdgeCroppingTop).advancedEdgeCroppingRight(advancedEdgeCroppingRight).advancedEdgeCroppingBottom(advancedEdgeCroppingBottom).advancedObjective(advancedObjective).advancedTargetLayer(advancedTargetLayer).advancedHideWarningBanner(advancedHideWarningBanner).advancedShowTrackPoints(advancedShowTrackPoints).advancedTrackPointSize(advancedTrackPointSize).advancedAutoDeletePoints(advancedAutoDeletePoints).build());
    }

    /**
     * Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp Stabilizer` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWarpStabilizer(CreateWarpStabilizerOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createWarpStabilizer(new CreateWarpStabilizerRequest()
            .advancedAutoDeletePoints(options.advancedAutoDeletePoints)
            .advancedCropLessSmoothMore(options.advancedCropLessSmoothMore)
            .advancedDetailedAnalysis(options.advancedDetailedAnalysis)
            .advancedEdgeCroppingBottom(options.advancedEdgeCroppingBottom)
            .advancedEdgeCroppingLeft(options.advancedEdgeCroppingLeft)
            .advancedEdgeCroppingRight(options.advancedEdgeCroppingRight)
            .advancedEdgeCroppingTop(options.advancedEdgeCroppingTop)
            .advancedFastAnalysis(options.advancedFastAnalysis)
            .advancedHideWarningBanner(options.advancedHideWarningBanner)
            .advancedObjective(options.advancedObjective)
            .advancedRollingShutterRipple(options.advancedRollingShutterRipple)
            .advancedShowTrackPoints(options.advancedShowTrackPoints)
            .advancedSynthesizeEdgeFeather(options.advancedSynthesizeEdgeFeather)
            .advancedSynthesizeInputRange(options.advancedSynthesizeInputRange)
            .advancedTargetLayer(options.advancedTargetLayer)
            .advancedTrackPointSize(options.advancedTrackPointSize)
            .bordersAdditionalScale(options.bordersAdditionalScale)
            .bordersAutoScaleActionSafeMargin(options.bordersAutoScaleActionSafeMargin)
            .bordersAutoScaleMaximumScale(options.bordersAutoScaleMaximumScale)
            .bordersFraming(options.bordersFraming)
            .stabilizationMethod(options.stabilizationMethod)
            .stabilizationPreserveScale(options.stabilizationPreserveScale)
            .stabilizationResult(options.stabilizationResult)
            .stabilizationSmoothness(options.stabilizationSmoothness));
    }

    /**
     * Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param waveType Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).
     * @param height Wave Height [range -1000..1000].
     * @param width Wave Width [range 1..10000].
     * @param direction Direction.
     * @param speed Wave Speed [range -100..100].
     * @param pinning Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges).
     * @param phase Phase.
     * @param antialiasing Antialiasing (Best Quality) (0: Low, 1: High).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWaveWarp(Long waveType, Double height, Double width, Double direction, Double speed, Long pinning, Double phase, Long antialiasing) throws ApiException {
        return createWaveWarp(CreateWaveWarpOptions.builder().waveType(waveType).height(height).width(width).direction(direction).speed(speed).pinning(pinning).phase(phase).antialiasing(antialiasing).build());
    }

    /**
     * Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Wave Warp` Distort effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWaveWarp(CreateWaveWarpOptions options) throws ApiException {
        return new DistortEffectsAPI(configuration()).createWaveWarp(new CreateWaveWarpRequest()
            .antialiasing(options.antialiasing)
            .direction(options.direction)
            .height(options.height)
            .phase(options.phase)
            .pinning(options.pinning)
            .speed(options.speed)
            .waveType(options.waveType)
            .width(options.width));
    }
}
