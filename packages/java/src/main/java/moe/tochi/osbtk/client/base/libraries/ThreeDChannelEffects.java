package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ThreeDChannelEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Create3DChannelExtractRequest;
import moe.tochi.osbtk.model.Create3DLayerInstanceRequest;
import moe.tochi.osbtk.model.CreateCryptomatteRequest;
import moe.tochi.osbtk.model.CreateDepthMatteRequest;
import moe.tochi.osbtk.model.CreateDepthOfFieldRequest;
import moe.tochi.osbtk.model.CreateEXtractoRRequest;
import moe.tochi.osbtk.model.CreateFog3DRequest;
import moe.tochi.osbtk.model.CreateIDMatteRequest;
import moe.tochi.osbtk.model.CreateIDentifierRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.client.Create3DChannelExtractOptions;
import moe.tochi.osbtk.client.Create3DLayerInstanceOptions;
import moe.tochi.osbtk.client.CreateCryptomatteOptions;
import moe.tochi.osbtk.client.CreateDepthMatteOptions;
import moe.tochi.osbtk.client.CreateDepthOfFieldOptions;
import moe.tochi.osbtk.client.CreateEXtractoROptions;
import moe.tochi.osbtk.client.CreateFog3DOptions;
import moe.tochi.osbtk.client.CreateIDMatteOptions;
import moe.tochi.osbtk.client.CreateIDentifierOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `ThreeDChannelEffects` base client.
 */
public abstract class ThreeDChannelEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param channel 3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID).
     * @param blackPoint Black Point [range -1000000..1000000].
     * @param whitePoint White Point [range -1000000..1000000].
     * @param clampOutput Clamp Output.
     * @param invertDepthMap Invert Depth Map.
     * @param antialias Anti-alias.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DChannelExtract(Long channel, Double blackPoint, Double whitePoint, Boolean clampOutput, Boolean invertDepthMap, Boolean antialias) throws ApiException {
        return create3DChannelExtract(Create3DChannelExtractOptions.builder().channel(channel).blackPoint(blackPoint).whitePoint(whitePoint).clampOutput(clampOutput).invertDepthMap(invertDepthMap).antialias(antialias).build());
    }

    /**
     * Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Channel Extract` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DChannelExtract(Create3DChannelExtractOptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).create3DChannelExtract(new Create3DChannelExtractRequest()
            .antialias(options.antialias)
            .blackPoint(options.blackPoint)
            .channel(options.channel)
            .clampOutput(options.clampOutput)
            .invertDepthMap(options.invertDepthMap)
            .whitePoint(options.whitePoint));
    }

    /**
     * Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param layer Layer.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DLayerInstance(Integer layer) throws ApiException {
        return create3DLayerInstance(Create3DLayerInstanceOptions.builder().layer(layer).build());
    }

    /**
     * Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Layer Instance` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DLayerInstance(Create3DLayerInstanceOptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).create3DLayerInstance(new Create3DLayerInstanceRequest()
            .layer(options.layer));
    }

    /**
     * Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param layer Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset).
     * @param selection Selection.
     * @param display Display (0: Colors, 1: Matte, 2: Preview).
     * @param matteOnly Matte Only.
     * @param layerName Layer Name.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCryptomatte(Long layer, String selection, Long display, Boolean matteOnly, String layerName) throws ApiException {
        return createCryptomatte(CreateCryptomatteOptions.builder().layer(layer).selection(selection).display(display).matteOnly(matteOnly).layerName(layerName).build());
    }

    /**
     * Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cryptomatte` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCryptomatte(CreateCryptomatteOptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).createCryptomatte(new CreateCryptomatteRequest()
            .display(options.display)
            .layer(options.layer)
            .layerName(options.layerName)
            .matteOnly(options.matteOnly)
            .selection(options.selection));
    }

    /**
     * Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param depth Depth [range -1000000..1000000].
     * @param feather Feather [range 0..1000000].
     * @param invert Invert.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDepthMatte(Double depth, Double feather, Boolean invert) throws ApiException {
        return createDepthMatte(CreateDepthMatteOptions.builder().depth(depth).feather(feather).invert(invert).build());
    }

    /**
     * Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Depth Matte` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDepthMatte(CreateDepthMatteOptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).createDepthMatte(new CreateDepthMatteRequest()
            .depth(options.depth)
            .feather(options.feather)
            .invert(options.invert));
    }

    /**
     * Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param focalPlane Focal Plane [range -1000000..1000000].
     * @param maximumRadius Maximum Radius [range 0..500].
     * @param focalPlaneThickness Focal Plane Thickness [range 0..1000000].
     * @param focalBias Focal Bias [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDepthOfField(Double focalPlane, Double maximumRadius, Double focalPlaneThickness, Double focalBias) throws ApiException {
        return createDepthOfField(CreateDepthOfFieldOptions.builder().focalPlane(focalPlane).maximumRadius(maximumRadius).focalPlaneThickness(focalPlaneThickness).focalBias(focalBias).build());
    }

    /**
     * Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Depth of Field` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDepthOfField(CreateDepthOfFieldOptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).createDepthOfField(new CreateDepthOfFieldRequest()
            .focalBias(options.focalBias)
            .focalPlane(options.focalPlane)
            .focalPlaneThickness(options.focalPlaneThickness)
            .maximumRadius(options.maximumRadius));
    }

    /**
     * Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param red Red.
     * @param green Green.
     * @param blue Blue.
     * @param alpha Alpha.
     * @param blackPoint Black Point [range -1000000..1000000].
     * @param whitePoint White Point [range -1000000..1000000].
     * @param unMult UnMult.
     * @param clip Clip.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEXtractoR(String red, String green, String blue, String alpha, Double blackPoint, Double whitePoint, Boolean unMult, Boolean clip) throws ApiException {
        return createEXtractoR(CreateEXtractoROptions.builder().red(red).green(green).blue(blue).alpha(alpha).blackPoint(blackPoint).whitePoint(whitePoint).unMult(unMult).clip(clip).build());
    }

    /**
     * Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `EXtractoR` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEXtractoR(CreateEXtractoROptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).createEXtractoR(new CreateEXtractoRRequest()
            .alpha(options.alpha)
            .blackPoint(options.blackPoint)
            .blue(options.blue)
            .clip(options.clip)
            .green(options.green)
            .red(options.red)
            .unMult(options.unMult)
            .whitePoint(options.whitePoint));
    }

    /**
     * Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param fogColor Fog Color.
     * @param fogStartDepth Fog Start Depth [range -1000000..1000000].
     * @param fogEndDepth Fog End Depth [range -1000000..1000000].
     * @param fogOpacity Fog Opacity [range 0..100].
     * @param scatteringDensity Scattering Density [range 0..100].
     * @param foggyBackground Foggy Background.
     * @param gradientLayer Gradient Layer.
     * @param layerContribution Layer Contribution [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFog3D(Color4 fogColor, Double fogStartDepth, Double fogEndDepth, Double fogOpacity, Double scatteringDensity, Boolean foggyBackground, Integer gradientLayer, Double layerContribution) throws ApiException {
        return createFog3D(CreateFog3DOptions.builder().fogColor(fogColor).fogStartDepth(fogStartDepth).fogEndDepth(fogEndDepth).fogOpacity(fogOpacity).scatteringDensity(scatteringDensity).foggyBackground(foggyBackground).gradientLayer(gradientLayer).layerContribution(layerContribution).build());
    }

    /**
     * Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fog 3D` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFog3D(CreateFog3DOptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).createFog3D(new CreateFog3DRequest()
            .fogColor(options.fogColor)
            .fogEndDepth(options.fogEndDepth)
            .fogOpacity(options.fogOpacity)
            .fogStartDepth(options.fogStartDepth)
            .foggyBackground(options.foggyBackground)
            .gradientLayer(options.gradientLayer)
            .layerContribution(options.layerContribution)
            .scatteringDensity(options.scatteringDensity));
    }

    /**
     * Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param auxChannel Aux. Channel (0: Object ID, 1: Material ID).
     * @param idSelection ID Selection [range 0..65535].
     * @param feather Feather [range 0..100].
     * @param invert Invert.
     * @param useCoverage Use Coverage.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createIDMatte(Long auxChannel, Double idSelection, Double feather, Boolean invert, Boolean useCoverage) throws ApiException {
        return createIDMatte(CreateIDMatteOptions.builder().auxChannel(auxChannel).idSelection(idSelection).feather(feather).invert(invert).useCoverage(useCoverage).build());
    }

    /**
     * Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `ID Matte` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createIDMatte(CreateIDMatteOptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).createIDMatte(new CreateIDMatteRequest()
            .auxChannel(options.auxChannel)
            .feather(options.feather)
            .idSelection(options.idSelection)
            .invert(options.invert)
            .useCoverage(options.useCoverage));
    }

    /**
     * Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param channelType Channel Type (0: Object ID, 1: Material ID).
     * @param display Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw).
     * @param id ID [range 0..65535].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createIDentifier(Long channelType, Long display, Double id) throws ApiException {
        return createIDentifier(CreateIDentifierOptions.builder().channelType(channelType).display(display).id(id).build());
    }

    /**
     * Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `IDentifier` 3D Channel effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createIDentifier(CreateIDentifierOptions options) throws ApiException {
        return new ThreeDChannelEffectsAPI(configuration()).createIDentifier(new CreateIDentifierRequest()
            .channelType(options.channelType)
            .display(options.display)
            .id(options.id));
    }
}
