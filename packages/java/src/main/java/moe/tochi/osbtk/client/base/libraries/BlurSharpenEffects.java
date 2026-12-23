package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.BlurSharpenEffectsAPI;
import moe.tochi.osbtk.model.CreateBilateralBlurRequest;
import moe.tochi.osbtk.model.CreateCameraLensBlurRequest;
import moe.tochi.osbtk.model.CreateCameraShakeDeblurRequest;
import moe.tochi.osbtk.model.CreateChannelBlurRequest;
import moe.tochi.osbtk.model.CreateCompoundBlurRequest;
import moe.tochi.osbtk.model.CreateCrossBlurRequest;
import moe.tochi.osbtk.model.CreateDirectionalBlurRequest;
import moe.tochi.osbtk.model.CreateFastBoxBlurRequest;
import moe.tochi.osbtk.model.CreateFastRadialBlurRequest;
import moe.tochi.osbtk.model.CreateGaussianBlurRequest;
import moe.tochi.osbtk.model.CreateRadialBlurRequest;
import moe.tochi.osbtk.model.CreateSharpenRequest;
import moe.tochi.osbtk.model.CreateSmartBlurRequest;
import moe.tochi.osbtk.model.CreateUnsharpMaskRequest;
import moe.tochi.osbtk.model.CreateVariableRadialBlurRequest;
import moe.tochi.osbtk.model.CreateVectorBlurRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateBilateralBlurOptions;
import moe.tochi.osbtk.client.CreateCameraLensBlurOptions;
import moe.tochi.osbtk.client.CreateCameraShakeDeblurOptions;
import moe.tochi.osbtk.client.CreateChannelBlurOptions;
import moe.tochi.osbtk.client.CreateCompoundBlurOptions;
import moe.tochi.osbtk.client.CreateCrossBlurOptions;
import moe.tochi.osbtk.client.CreateDirectionalBlurOptions;
import moe.tochi.osbtk.client.CreateFastBoxBlurOptions;
import moe.tochi.osbtk.client.CreateFastRadialBlurOptions;
import moe.tochi.osbtk.client.CreateGaussianBlurOptions;
import moe.tochi.osbtk.client.CreateRadialBlurOptions;
import moe.tochi.osbtk.client.CreateSharpenOptions;
import moe.tochi.osbtk.client.CreateSmartBlurOptions;
import moe.tochi.osbtk.client.CreateUnsharpMaskOptions;
import moe.tochi.osbtk.client.CreateVariableRadialBlurOptions;
import moe.tochi.osbtk.client.CreateVectorBlurOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `BlurSharpenEffects` base client.
 */
public abstract class BlurSharpenEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..200].
     * @param threshold Threshold [range 0..100].
     * @param colorize Colorize.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBilateralBlur(Double radius, Double threshold, Boolean colorize) throws ApiException {
        return createBilateralBlur(CreateBilateralBlurOptions.builder().radius(radius).threshold(threshold).colorize(colorize).build());
    }

    /**
     * Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bilateral Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBilateralBlur(CreateBilateralBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createBilateralBlur(new CreateBilateralBlurRequest()
            .colorize(options.colorize)
            .radius(options.radius)
            .threshold(options.threshold));
    }

    /**
     * Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param blurRadius Blur Radius [range 0..500].
     * @param irisPropertiesIrisShape Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle).
     * @param irisPropertiesIrisRoundness Roundness [range 0..100].
     * @param irisPropertiesIrisAspectRatio Aspect Ratio [range 0.01..100].
     * @param irisPropertiesIrisRotation Rotation.
     * @param irisPropertiesDiffractionFringe Diffraction Fringe [range 0..500].
     * @param blurMapBlurMapLayer Layer.
     * @param blurMapChannel Channel (0: Luminance, 1: Alpha, 2: Color).
     * @param blurMapPlacement Placement (0: Center, 1: Stretch).
     * @param blurMapBlurFocalDistance Blur Focal Distance [range 0..255].
     * @param blurMapInvertBlurMap Invert Blur Map.
     * @param highlightSpecularBrightness Gain [range 0..100].
     * @param highlightSpecularThreshold Threshold [range 0..255].
     * @param highlightHighlightSaturation Saturation [range 0..100].
     * @param repeatEdge Repeat Edge Pixels.
     * @param useLinear Use Linear Working Space.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCameraLensBlur(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement, Double blurMapBlurFocalDistance, Boolean blurMapInvertBlurMap, Double highlightSpecularBrightness, Double highlightSpecularThreshold, Double highlightHighlightSaturation, Boolean repeatEdge, Boolean useLinear) throws ApiException {
        return createCameraLensBlur(CreateCameraLensBlurOptions.builder().blurRadius(blurRadius).irisPropertiesIrisShape(irisPropertiesIrisShape).irisPropertiesIrisRoundness(irisPropertiesIrisRoundness).irisPropertiesIrisAspectRatio(irisPropertiesIrisAspectRatio).irisPropertiesIrisRotation(irisPropertiesIrisRotation).irisPropertiesDiffractionFringe(irisPropertiesDiffractionFringe).blurMapBlurMapLayer(blurMapBlurMapLayer).blurMapChannel(blurMapChannel).blurMapPlacement(blurMapPlacement).blurMapBlurFocalDistance(blurMapBlurFocalDistance).blurMapInvertBlurMap(blurMapInvertBlurMap).highlightSpecularBrightness(highlightSpecularBrightness).highlightSpecularThreshold(highlightSpecularThreshold).highlightHighlightSaturation(highlightHighlightSaturation).repeatEdge(repeatEdge).useLinear(useLinear).build());
    }

    /**
     * Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Camera Lens Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCameraLensBlur(CreateCameraLensBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createCameraLensBlur(new CreateCameraLensBlurRequest()
            .blurMapBlurFocalDistance(options.blurMapBlurFocalDistance)
            .blurMapBlurMapLayer(options.blurMapBlurMapLayer)
            .blurMapChannel(options.blurMapChannel)
            .blurMapInvertBlurMap(options.blurMapInvertBlurMap)
            .blurMapPlacement(options.blurMapPlacement)
            .blurRadius(options.blurRadius)
            .highlightHighlightSaturation(options.highlightHighlightSaturation)
            .highlightSpecularBrightness(options.highlightSpecularBrightness)
            .highlightSpecularThreshold(options.highlightSpecularThreshold)
            .irisPropertiesDiffractionFringe(options.irisPropertiesDiffractionFringe)
            .irisPropertiesIrisAspectRatio(options.irisPropertiesIrisAspectRatio)
            .irisPropertiesIrisRotation(options.irisPropertiesIrisRotation)
            .irisPropertiesIrisRoundness(options.irisPropertiesIrisRoundness)
            .irisPropertiesIrisShape(options.irisPropertiesIrisShape)
            .repeatEdge(options.repeatEdge)
            .useLinear(options.useLinear));
    }

    /**
     * Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param blurDuration Blur Duration [range 1..10].
     * @param deblurMethod Deblur Method (0: High Quality (slower), 1: Standard).
     * @param strength Strength [range 100..200].
     * @param shakeSensitivity Shake Sensitivity [range 0..100].
     * @param searchRange Search Range [range 0..64].
     * @param patchSize Patch Size [range 8..256].
     * @param threshold Threshold [range 0..500].
     * @param showBlurryFrames Show Blurry Frames.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCameraShakeDeblur(Double blurDuration, Long deblurMethod, Double strength, Double shakeSensitivity, Double searchRange, Double patchSize, Double threshold, Boolean showBlurryFrames) throws ApiException {
        return createCameraShakeDeblur(CreateCameraShakeDeblurOptions.builder().blurDuration(blurDuration).deblurMethod(deblurMethod).strength(strength).shakeSensitivity(shakeSensitivity).searchRange(searchRange).patchSize(patchSize).threshold(threshold).showBlurryFrames(showBlurryFrames).build());
    }

    /**
     * Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Camera-Shake Deblur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCameraShakeDeblur(CreateCameraShakeDeblurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createCameraShakeDeblur(new CreateCameraShakeDeblurRequest()
            .blurDuration(options.blurDuration)
            .deblurMethod(options.deblurMethod)
            .patchSize(options.patchSize)
            .searchRange(options.searchRange)
            .shakeSensitivity(options.shakeSensitivity)
            .showBlurryFrames(options.showBlurryFrames)
            .strength(options.strength)
            .threshold(options.threshold));
    }

    /**
     * Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param redBlurriness Red Blurriness [range 0..3000].
     * @param greenBlurriness Green Blurriness [range 0..3000].
     * @param blueBlurriness Blue Blurriness [range 0..3000].
     * @param alphaBlurriness Alpha Blurriness [range 0..3000].
     * @param repeatEdge Repeat Edge Pixels.
     * @param dimensions Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelBlur(Double redBlurriness, Double greenBlurriness, Double blueBlurriness, Double alphaBlurriness, Boolean repeatEdge, Long dimensions) throws ApiException {
        return createChannelBlur(CreateChannelBlurOptions.builder().redBlurriness(redBlurriness).greenBlurriness(greenBlurriness).blueBlurriness(blueBlurriness).alphaBlurriness(alphaBlurriness).repeatEdge(repeatEdge).dimensions(dimensions).build());
    }

    /**
     * Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelBlur(CreateChannelBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createChannelBlur(new CreateChannelBlurRequest()
            .alphaBlurriness(options.alphaBlurriness)
            .blueBlurriness(options.blueBlurriness)
            .dimensions(options.dimensions)
            .greenBlurriness(options.greenBlurriness)
            .redBlurriness(options.redBlurriness)
            .repeatEdge(options.repeatEdge));
    }

    /**
     * Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param blurLayer Blur Layer.
     * @param maximumBlur Maximum Blur [range 0..1000].
     * @param stretchMapToFit Stretch Map to Fit.
     * @param invertBlur Invert Blur.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCompoundBlur(Integer blurLayer, Double maximumBlur, Boolean stretchMapToFit, Boolean invertBlur) throws ApiException {
        return createCompoundBlur(CreateCompoundBlurOptions.builder().blurLayer(blurLayer).maximumBlur(maximumBlur).stretchMapToFit(stretchMapToFit).invertBlur(invertBlur).build());
    }

    /**
     * Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compound Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCompoundBlur(CreateCompoundBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createCompoundBlur(new CreateCompoundBlurRequest()
            .blurLayer(options.blurLayer)
            .invertBlur(options.invertBlur)
            .maximumBlur(options.maximumBlur)
            .stretchMapToFit(options.stretchMapToFit));
    }

    /**
     * Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param radiusX Radius X [range 0..500].
     * @param radiusY Radius Y [range 0..500].
     * @param transferMode Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten).
     * @param repeatEdge Repeat Edge Pixels.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCrossBlur(Double radiusX, Double radiusY, Long transferMode, Boolean repeatEdge) throws ApiException {
        return createCrossBlur(CreateCrossBlurOptions.builder().radiusX(radiusX).radiusY(radiusY).transferMode(transferMode).repeatEdge(repeatEdge).build());
    }

    /**
     * Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cross Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCrossBlur(CreateCrossBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createCrossBlur(new CreateCrossBlurRequest()
            .radiusX(options.radiusX)
            .radiusY(options.radiusY)
            .repeatEdge(options.repeatEdge)
            .transferMode(options.transferMode));
    }

    /**
     * Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param direction Direction.
     * @param length Blur Length [range 0..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDirectionalBlur(Double direction, Double length) throws ApiException {
        return createDirectionalBlur(CreateDirectionalBlurOptions.builder().direction(direction).length(length).build());
    }

    /**
     * Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Directional Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDirectionalBlur(CreateDirectionalBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createDirectionalBlur(new CreateDirectionalBlurRequest()
            .direction(options.direction)
            .length(options.length));
    }

    /**
     * Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Blur Radius [range 0..3000].
     * @param iterations Iterations [range 1..50].
     * @param dimensions Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     * @param repeatEdge Repeat Edge Pixels.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFastBoxBlur(Double radius, Double iterations, Long dimensions, Boolean repeatEdge) throws ApiException {
        return createFastBoxBlur(CreateFastBoxBlurOptions.builder().radius(radius).iterations(iterations).dimensions(dimensions).repeatEdge(repeatEdge).build());
    }

    /**
     * Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fast Box Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFastBoxBlur(CreateFastBoxBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createFastBoxBlur(new CreateFastBoxBlurRequest()
            .dimensions(options.dimensions)
            .iterations(options.iterations)
            .radius(options.radius)
            .repeatEdge(options.repeatEdge));
    }

    /**
     * Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param amount Amount [range 0..100].
     * @param zoom Zoom (0: Standard, 1: Brightest, 2: Darkest).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFastRadialBlur(Vector2 center, Double amount, Long zoom) throws ApiException {
        return createFastRadialBlur(CreateFastRadialBlurOptions.builder().center(center).amount(amount).zoom(zoom).build());
    }

    /**
     * Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fast Radial Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFastRadialBlur(CreateFastRadialBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createFastRadialBlur(new CreateFastRadialBlurRequest()
            .amount(options.amount)
            .center(options.center)
            .zoom(options.zoom));
    }

    /**
     * Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param blurriness Blurriness [range 0..30000].
     * @param dimensions Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     * @param repeatEdge Repeat Edge Pixels.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGaussianBlur(Double blurriness, Long dimensions, Boolean repeatEdge) throws ApiException {
        return createGaussianBlur(CreateGaussianBlurOptions.builder().blurriness(blurriness).dimensions(dimensions).repeatEdge(repeatEdge).build());
    }

    /**
     * Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gaussian Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGaussianBlur(CreateGaussianBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createGaussianBlur(new CreateGaussianBlurRequest()
            .blurriness(options.blurriness)
            .dimensions(options.dimensions)
            .repeatEdge(options.repeatEdge));
    }

    /**
     * Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range 0..1000].
     * @param center Center.
     * @param type Type (0: Spin, 1: Zoom).
     * @param antialiasing Antialiasing (Best Quality) (0: Low, 1: High).
     * @param randomSeed Random Seed [range 0..100000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialBlur(Double amount, Vector2 center, Long type, Long antialiasing, Double randomSeed) throws ApiException {
        return createRadialBlur(CreateRadialBlurOptions.builder().amount(amount).center(center).type(type).antialiasing(antialiasing).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialBlur(CreateRadialBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createRadialBlur(new CreateRadialBlurRequest()
            .amount(options.amount)
            .antialiasing(options.antialiasing)
            .center(options.center)
            .randomSeed(options.randomSeed)
            .type(options.type));
    }

    /**
     * Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Sharpen Amount [range 0..4000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSharpen(Double amount) throws ApiException {
        return createSharpen(CreateSharpenOptions.builder().amount(amount).build());
    }

    /**
     * Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Sharpen` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSharpen(CreateSharpenOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createSharpen(new CreateSharpenRequest()
            .amount(options.amount));
    }

    /**
     * Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..100].
     * @param threshold Threshold [range 0..100].
     * @param mode Mode (0: Normal, 1: Edge Only, 2: Overlay Edge).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSmartBlur(Double radius, Double threshold, Long mode) throws ApiException {
        return createSmartBlur(CreateSmartBlurOptions.builder().radius(radius).threshold(threshold).mode(mode).build());
    }

    /**
     * Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Smart Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSmartBlur(CreateSmartBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createSmartBlur(new CreateSmartBlurRequest()
            .mode(options.mode)
            .radius(options.radius)
            .threshold(options.threshold));
    }

    /**
     * Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range 0..500].
     * @param radius Radius [range 0.1..500].
     * @param threshold Threshold [range 0..255].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createUnsharpMask(Double amount, Double radius, Double threshold) throws ApiException {
        return createUnsharpMask(CreateUnsharpMaskOptions.builder().amount(amount).radius(radius).threshold(threshold).build());
    }

    /**
     * Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Unsharp Mask` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createUnsharpMask(CreateUnsharpMaskOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createUnsharpMask(new CreateUnsharpMaskRequest()
            .amount(options.amount)
            .radius(options.radius)
            .threshold(options.threshold));
    }

    /**
     * Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param type Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading).
     * @param amount Amount [range -100..100].
     * @param quality Quality [range 1..100].
     * @param center Center.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVariableRadialBlur(Long type, Double amount, Double quality, Vector2 center) throws ApiException {
        return createVariableRadialBlur(CreateVariableRadialBlurOptions.builder().type(type).amount(amount).quality(quality).center(center).build());
    }

    /**
     * Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Variable Radial Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVariableRadialBlur(CreateVariableRadialBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createVariableRadialBlur(new CreateVariableRadialBlurRequest()
            .amount(options.amount)
            .center(options.center)
            .quality(options.quality)
            .type(options.type));
    }

    /**
     * Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param type Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading).
     * @param amount Amount [range 0..500].
     * @param angleOffset Angle Offset.
     * @param ridgeSmoothness Ridge Smoothness [range 0..100].
     * @param vectorMap Vector Map.
     * @param property Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     * @param mapSoftness Map Softness [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVectorBlur(Long type, Double amount, Double angleOffset, Double ridgeSmoothness, Integer vectorMap, Long property, Double mapSoftness) throws ApiException {
        return createVectorBlur(CreateVectorBlurOptions.builder().type(type).amount(amount).angleOffset(angleOffset).ridgeSmoothness(ridgeSmoothness).vectorMap(vectorMap).property(property).mapSoftness(mapSoftness).build());
    }

    /**
     * Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vector Blur` Blur & Sharpen effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVectorBlur(CreateVectorBlurOptions options) throws ApiException {
        return new BlurSharpenEffectsAPI(configuration()).createVectorBlur(new CreateVectorBlurRequest()
            .amount(options.amount)
            .angleOffset(options.angleOffset)
            .mapSoftness(options.mapSoftness)
            .property(options.property)
            .ridgeSmoothness(options.ridgeSmoothness)
            .type(options.type)
            .vectorMap(options.vectorMap));
    }
}
