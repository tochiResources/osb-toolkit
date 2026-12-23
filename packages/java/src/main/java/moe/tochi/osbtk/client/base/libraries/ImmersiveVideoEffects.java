package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ImmersiveVideoEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateVRBlurRequest;
import moe.tochi.osbtk.model.CreateVRChromaticAberrationsRequest;
import moe.tochi.osbtk.model.CreateVRColorGradientsRequest;
import moe.tochi.osbtk.model.CreateVRConverterRequest;
import moe.tochi.osbtk.model.CreateVRDeNoiseRequest;
import moe.tochi.osbtk.model.CreateVRDigitalGlitchRequest;
import moe.tochi.osbtk.model.CreateVRFractalNoiseRequest;
import moe.tochi.osbtk.model.CreateVRGlowRequest;
import moe.tochi.osbtk.model.CreateVRPlaneToSphereRequest;
import moe.tochi.osbtk.model.CreateVRRotateSphereRequest;
import moe.tochi.osbtk.model.CreateVRSharpenRequest;
import moe.tochi.osbtk.model.CreateVRSphereToPlaneRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateVRBlurOptions;
import moe.tochi.osbtk.client.CreateVRChromaticAberrationsOptions;
import moe.tochi.osbtk.client.CreateVRColorGradientsOptions;
import moe.tochi.osbtk.client.CreateVRConverterOptions;
import moe.tochi.osbtk.client.CreateVRDeNoiseOptions;
import moe.tochi.osbtk.client.CreateVRDigitalGlitchOptions;
import moe.tochi.osbtk.client.CreateVRFractalNoiseOptions;
import moe.tochi.osbtk.client.CreateVRGlowOptions;
import moe.tochi.osbtk.client.CreateVRPlaneToSphereOptions;
import moe.tochi.osbtk.client.CreateVRRotateSphereOptions;
import moe.tochi.osbtk.client.CreateVRSharpenOptions;
import moe.tochi.osbtk.client.CreateVRSphereToPlaneOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `ImmersiveVideoEffects` base client.
 */
public abstract class ImmersiveVideoEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param blurriness Blurriness [range 0..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRBlur(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double blurriness) throws ApiException {
        return createVRBlur(CreateVRBlurOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).blurriness(blurriness).build());
    }

    /**
     * Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Blur` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRBlur(CreateVRBlurOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRBlur(new CreateVRBlurRequest()
            .blurriness(options.blurriness)
            .frameLayout(options.frameLayout)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param centerTilt Center Tilt.
     * @param centerPan Center Pan.
     * @param aberrationRed Aberration (Red) [range -100..100].
     * @param aberrationGreen Aberration (Green) [range -100..100].
     * @param aberrationBlue Aberration (Blue) [range -100..100].
     * @param falloff Falloff Distance [range 0..100].
     * @param falloffInvert Falloff Invert.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRChromaticAberrations(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double centerTilt, Double centerPan, Double aberrationRed, Double aberrationGreen, Double aberrationBlue, Double falloff, Boolean falloffInvert) throws ApiException {
        return createVRChromaticAberrations(CreateVRChromaticAberrationsOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).centerTilt(centerTilt).centerPan(centerPan).aberrationRed(aberrationRed).aberrationGreen(aberrationGreen).aberrationBlue(aberrationBlue).falloff(falloff).falloffInvert(falloffInvert).build());
    }

    /**
     * Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Chromatic Aberrations` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRChromaticAberrations(CreateVRChromaticAberrationsOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRChromaticAberrations(new CreateVRChromaticAberrationsRequest()
            .aberrationBlue(options.aberrationBlue)
            .aberrationGreen(options.aberrationGreen)
            .aberrationRed(options.aberrationRed)
            .centerPan(options.centerPan)
            .centerTilt(options.centerTilt)
            .falloff(options.falloff)
            .falloffInvert(options.falloffInvert)
            .frameLayout(options.frameLayout)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param enablePoint1 Enable Point 1.
     * @param point1 Point 1.
     * @param color1 Color 1.
     * @param enablePoint2 Enable Point 2.
     * @param point2 Point 2.
     * @param color2 Color 2.
     * @param enablePoint3 Enable Point 3.
     * @param point3 Point 3.
     * @param color3 Color 3.
     * @param enablePoint4 Enable Point 4.
     * @param point4 Point 4.
     * @param color4 Color 4.
     * @param enablePoint5 Enable Point 5.
     * @param point5 Point 5.
     * @param color5 Color 5.
     * @param blend Gradient Power [range 0.1..10].
     * @param gradientBlend Gradient Blend [range 0..100].
     * @param enablePoint6 Enable Point 6.
     * @param point6 Point 6.
     * @param color6 Color 6.
     * @param enablePoint7 Enable Point 7.
     * @param point7 Point 7.
     * @param color7 Color 7.
     * @param enablePoint8 Enable Point 8.
     * @param point8 Point 8.
     * @param color8 Color 8.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRColorGradients(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7, Vector2 point7, Color4 color7, Boolean enablePoint8, Vector2 point8, Color4 color8, Double opacity, Long blendingMode) throws ApiException {
        return createVRColorGradients(CreateVRColorGradientsOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).enablePoint1(enablePoint1).point1(point1).color1(color1).enablePoint2(enablePoint2).point2(point2).color2(color2).enablePoint3(enablePoint3).point3(point3).color3(color3).enablePoint4(enablePoint4).point4(point4).color4(color4).enablePoint5(enablePoint5).point5(point5).color5(color5).blend(blend).gradientBlend(gradientBlend).enablePoint6(enablePoint6).point6(point6).color6(color6).enablePoint7(enablePoint7).point7(point7).color7(color7).enablePoint8(enablePoint8).point8(point8).color8(color8).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Color Gradients` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRColorGradients(CreateVRColorGradientsOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRColorGradients(new CreateVRColorGradientsRequest()
            .blend(options.blend)
            .blendingMode(options.blendingMode)
            .color1(options.color1)
            .color2(options.color2)
            .color3(options.color3)
            .color4(options.color4)
            .color5(options.color5)
            .color6(options.color6)
            .color7(options.color7)
            .color8(options.color8)
            .enablePoint1(options.enablePoint1)
            .enablePoint2(options.enablePoint2)
            .enablePoint3(options.enablePoint3)
            .enablePoint4(options.enablePoint4)
            .enablePoint5(options.enablePoint5)
            .enablePoint6(options.enablePoint6)
            .enablePoint7(options.enablePoint7)
            .enablePoint8(options.enablePoint8)
            .frameLayout(options.frameLayout)
            .gradientBlend(options.gradientBlend)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .opacity(options.opacity)
            .point1(options.point1)
            .point2(options.point2)
            .point3(options.point3)
            .point4(options.point4)
            .point5(options.point5)
            .point6(options.point6)
            .point7(options.point7)
            .point8(options.point8)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param sourceProjection Source Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
     * @param sourceHorizontalFov Source Horizontal FOV [range 1..360].
     * @param targetProjection Target Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
     * @param targetHorizontalFov Target Horizontal FOV [range 1..360].
     * @param outputFrameWidth Output Frame Width [range 0..16384].
     * @param tilt Tilt (X Axis).
     * @param pan Pan (Y Axis).
     * @param roll Roll (Z Axis).
     * @param invertRotation Invert Rotation.
     * @param sourceFullDomeFov Source FullDome FOV [range 1..360].
     * @param targetFullDomeFov Target FullDome FOV [range 1..360].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRConverter(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov, Double outputFrameWidth, Double tilt, Double pan, Double roll, Boolean invertRotation, Double sourceFullDomeFov, Double targetFullDomeFov) throws ApiException {
        return createVRConverter(CreateVRConverterOptions.builder().frameLayout(frameLayout).sourceProjection(sourceProjection).sourceHorizontalFov(sourceHorizontalFov).targetProjection(targetProjection).targetHorizontalFov(targetHorizontalFov).outputFrameWidth(outputFrameWidth).tilt(tilt).pan(pan).roll(roll).invertRotation(invertRotation).sourceFullDomeFov(sourceFullDomeFov).targetFullDomeFov(targetFullDomeFov).build());
    }

    /**
     * Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Converter` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRConverter(CreateVRConverterOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRConverter(new CreateVRConverterRequest()
            .frameLayout(options.frameLayout)
            .invertRotation(options.invertRotation)
            .outputFrameWidth(options.outputFrameWidth)
            .pan(options.pan)
            .roll(options.roll)
            .sourceFullDomeFov(options.sourceFullDomeFov)
            .sourceHorizontalFov(options.sourceHorizontalFov)
            .sourceProjection(options.sourceProjection)
            .targetFullDomeFov(options.targetFullDomeFov)
            .targetHorizontalFov(options.targetHorizontalFov)
            .targetProjection(options.targetProjection)
            .tilt(options.tilt));
    }

    /**
     * Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param noiseType Noise Type (0: Random Valued, 1: Salt-and-Pepper).
     * @param noiseLevel Noise Level [range 0..100].
     * @param detail Detail [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRDeNoise(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long noiseType, Double noiseLevel, Double detail) throws ApiException {
        return createVRDeNoise(CreateVRDeNoiseOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).noiseType(noiseType).noiseLevel(noiseLevel).detail(detail).build());
    }

    /**
     * Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR De-Noise` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRDeNoise(CreateVRDeNoiseOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRDeNoise(new CreateVRDeNoiseRequest()
            .detail(options.detail)
            .frameLayout(options.frameLayout)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .noiseLevel(options.noiseLevel)
            .noiseType(options.noiseType)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param poiScale POI Scale [range 0..1000].
     * @param poiAspect POI Aspect [range 0.01..100].
     * @param masterAmplitude Master Amplitude [range 0..500].
     * @param distortionRate Distortion Rate [range 0..60].
     * @param distortionComplexity Distortion Complexity [range 1..100].
     * @param distortionEvolution Distortion Evolution.
     * @param evolutionOptionsCycleEvolution Cycle Evolution.
     * @param evolutionOptionsCycle Cycle (in Revolutions) [range 1..1000].
     * @param geometricDistortion Geometric Distortion [range 0..100].
     * @param geometryDistortionX Geometry Distortion X [range 0..400].
     * @param geometryDistortionY Geometry Distortion Y [range 0..400].
     * @param geometryDistortionZ Geometry Distortion Z [range 0..400].
     * @param geometricHorizontalDisplacement Horizontal Displacement [range 0..400].
     * @param geometricVerticalDisplacement Vertical Displacement [range 0..400].
     * @param colorDistortion Color Distortion [range 0..100].
     * @param colorEvolution Color Evolution.
     * @param colorRedOffset Red Offset [range -10..10].
     * @param colorGreenOffset Green Offset [range -10..10].
     * @param colorBlueOffset Blue Offset [range -10..10].
     * @param scanlines Scanlines [range 0..100].
     * @param scanlineSpacing Scanline Spacing [range 2..100].
     * @param targetTilt Target Tilt.
     * @param targetPan Target Pan.
     * @param targetRadius Target Radius [range 0..180].
     * @param targetFeather Target Feather [range 0..180].
     * @param transformScaleX Scale X [range 1..10000].
     * @param transformScaleY Scale Y [range 1..10000].
     * @param transformScaleZ Scale Z [range 1..10000].
     * @param transformTranslateX Translate X [range -10000..10000].
     * @param transformTranslateY Translate Y [range -10000..10000].
     * @param transformTranslateZ Translate Z [range -10000..10000].
     * @param subSettingsSubInfluence Sub Influence [range 0..100].
     * @param subSettingsSubScaling Sub Scaling [range 10..100].
     * @param noiseStrength Noise Strength [range 0..100].
     * @param noiseQuantity Noise Quantity [range 0..100].
     * @param noiseScale Noise Scale [range 1..100].
     * @param noiseEvolution Noise Evolution.
     * @param noiseColorNoise Color Noise [range 0..100].
     * @param randomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRDigitalGlitch(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double poiScale, Double poiAspect, Double masterAmplitude, Double distortionRate, Double distortionComplexity, Double distortionEvolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double geometricDistortion, Double geometryDistortionX, Double geometryDistortionY, Double geometryDistortionZ, Double geometricHorizontalDisplacement, Double geometricVerticalDisplacement, Double colorDistortion, Double colorEvolution, Double colorRedOffset, Double colorGreenOffset, Double colorBlueOffset, Double scanlines, Double scanlineSpacing, Double targetTilt, Double targetPan, Double targetRadius, Double targetFeather, Double transformScaleX, Double transformScaleY, Double transformScaleZ, Double transformTranslateX, Double transformTranslateY, Double transformTranslateZ, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double noiseStrength, Double noiseQuantity, Double noiseScale, Double noiseEvolution, Double noiseColorNoise, Double randomSeed) throws ApiException {
        return createVRDigitalGlitch(CreateVRDigitalGlitchOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).poiScale(poiScale).poiAspect(poiAspect).masterAmplitude(masterAmplitude).distortionRate(distortionRate).distortionComplexity(distortionComplexity).distortionEvolution(distortionEvolution).evolutionOptionsCycleEvolution(evolutionOptionsCycleEvolution).evolutionOptionsCycle(evolutionOptionsCycle).geometricDistortion(geometricDistortion).geometryDistortionX(geometryDistortionX).geometryDistortionY(geometryDistortionY).geometryDistortionZ(geometryDistortionZ).geometricHorizontalDisplacement(geometricHorizontalDisplacement).geometricVerticalDisplacement(geometricVerticalDisplacement).colorDistortion(colorDistortion).colorEvolution(colorEvolution).colorRedOffset(colorRedOffset).colorGreenOffset(colorGreenOffset).colorBlueOffset(colorBlueOffset).scanlines(scanlines).scanlineSpacing(scanlineSpacing).targetTilt(targetTilt).targetPan(targetPan).targetRadius(targetRadius).targetFeather(targetFeather).transformScaleX(transformScaleX).transformScaleY(transformScaleY).transformScaleZ(transformScaleZ).transformTranslateX(transformTranslateX).transformTranslateY(transformTranslateY).transformTranslateZ(transformTranslateZ).subSettingsSubInfluence(subSettingsSubInfluence).subSettingsSubScaling(subSettingsSubScaling).noiseStrength(noiseStrength).noiseQuantity(noiseQuantity).noiseScale(noiseScale).noiseEvolution(noiseEvolution).noiseColorNoise(noiseColorNoise).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Digital Glitch` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRDigitalGlitch(CreateVRDigitalGlitchOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRDigitalGlitch(new CreateVRDigitalGlitchRequest()
            .colorBlueOffset(options.colorBlueOffset)
            .colorDistortion(options.colorDistortion)
            .colorEvolution(options.colorEvolution)
            .colorGreenOffset(options.colorGreenOffset)
            .colorRedOffset(options.colorRedOffset)
            .distortionComplexity(options.distortionComplexity)
            .distortionEvolution(options.distortionEvolution)
            .distortionRate(options.distortionRate)
            .evolutionOptionsCycle(options.evolutionOptionsCycle)
            .evolutionOptionsCycleEvolution(options.evolutionOptionsCycleEvolution)
            .frameLayout(options.frameLayout)
            .geometricDistortion(options.geometricDistortion)
            .geometricHorizontalDisplacement(options.geometricHorizontalDisplacement)
            .geometricVerticalDisplacement(options.geometricVerticalDisplacement)
            .geometryDistortionX(options.geometryDistortionX)
            .geometryDistortionY(options.geometryDistortionY)
            .geometryDistortionZ(options.geometryDistortionZ)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .masterAmplitude(options.masterAmplitude)
            .noiseColorNoise(options.noiseColorNoise)
            .noiseEvolution(options.noiseEvolution)
            .noiseQuantity(options.noiseQuantity)
            .noiseScale(options.noiseScale)
            .noiseStrength(options.noiseStrength)
            .poiAspect(options.poiAspect)
            .poiScale(options.poiScale)
            .randomSeed(options.randomSeed)
            .scanlineSpacing(options.scanlineSpacing)
            .scanlines(options.scanlines)
            .subSettingsSubInfluence(options.subSettingsSubInfluence)
            .subSettingsSubScaling(options.subSettingsSubScaling)
            .targetFeather(options.targetFeather)
            .targetPan(options.targetPan)
            .targetRadius(options.targetRadius)
            .targetTilt(options.targetTilt)
            .transformScaleX(options.transformScaleX)
            .transformScaleY(options.transformScaleY)
            .transformScaleZ(options.transformScaleZ)
            .transformTranslateX(options.transformTranslateX)
            .transformTranslateY(options.transformTranslateY)
            .transformTranslateZ(options.transformTranslateZ)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param fractalType Fractal Type (0: Basic, 1: Turbulent Sharp, 2: Max, 3: Strings).
     * @param contrast Contrast [range 0..10000].
     * @param brightness Brightness [range -10000..10000].
     * @param invert Invert.
     * @param complexity Complexity [range 1..20].
     * @param evolution Evolution.
     * @param transformScale Scale [range 1..10000].
     * @param transformTilt Tilt (X Axis).
     * @param transformPan Pan (Y Axis).
     * @param transformRoll Roll (Z Axis).
     * @param subSettingsSubInfluence Sub Influence [range 0..100].
     * @param subSettingsSubScaling Sub Scaling [range 10..100].
     * @param subSettingsSubTilt Sub Tilt (X Axis).
     * @param subSettingsSubPan Sub Pan (Y Axis).
     * @param subSettingsSubRoll Sub Roll (Z Axis).
     * @param randomSeed Random Seed [range 0..10000].
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRFractalNoise(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long fractalType, Double contrast, Double brightness, Boolean invert, Double complexity, Double evolution, Double transformScale, Double transformTilt, Double transformPan, Double transformRoll, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubTilt, Double subSettingsSubPan, Double subSettingsSubRoll, Double randomSeed, Double opacity, Long blendingMode) throws ApiException {
        return createVRFractalNoise(CreateVRFractalNoiseOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).fractalType(fractalType).contrast(contrast).brightness(brightness).invert(invert).complexity(complexity).evolution(evolution).transformScale(transformScale).transformTilt(transformTilt).transformPan(transformPan).transformRoll(transformRoll).subSettingsSubInfluence(subSettingsSubInfluence).subSettingsSubScaling(subSettingsSubScaling).subSettingsSubTilt(subSettingsSubTilt).subSettingsSubPan(subSettingsSubPan).subSettingsSubRoll(subSettingsSubRoll).randomSeed(randomSeed).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Fractal Noise` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRFractalNoise(CreateVRFractalNoiseOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRFractalNoise(new CreateVRFractalNoiseRequest()
            .blendingMode(options.blendingMode)
            .brightness(options.brightness)
            .complexity(options.complexity)
            .contrast(options.contrast)
            .evolution(options.evolution)
            .fractalType(options.fractalType)
            .frameLayout(options.frameLayout)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .invert(options.invert)
            .opacity(options.opacity)
            .randomSeed(options.randomSeed)
            .subSettingsSubInfluence(options.subSettingsSubInfluence)
            .subSettingsSubPan(options.subSettingsSubPan)
            .subSettingsSubRoll(options.subSettingsSubRoll)
            .subSettingsSubScaling(options.subSettingsSubScaling)
            .subSettingsSubTilt(options.subSettingsSubTilt)
            .transformPan(options.transformPan)
            .transformRoll(options.transformRoll)
            .transformScale(options.transformScale)
            .transformTilt(options.transformTilt)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param luminanceThreshold Luma Threshold [range 0..100].
     * @param glowRadius Glow Radius [range 0..1000].
     * @param glowBrightness Glow Brightness [range 0..1000].
     * @param glowSaturation Glow Saturation [range 0..400].
     * @param useTintColor Use Tint Color.
     * @param tintColor Tint Color.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRGlow(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double luminanceThreshold, Double glowRadius, Double glowBrightness, Double glowSaturation, Boolean useTintColor, Color4 tintColor) throws ApiException {
        return createVRGlow(CreateVRGlowOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).luminanceThreshold(luminanceThreshold).glowRadius(glowRadius).glowBrightness(glowBrightness).glowSaturation(glowSaturation).useTintColor(useTintColor).tintColor(tintColor).build());
    }

    /**
     * Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Glow` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRGlow(CreateVRGlowOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRGlow(new CreateVRGlowRequest()
            .frameLayout(options.frameLayout)
            .glowBrightness(options.glowBrightness)
            .glowRadius(options.glowRadius)
            .glowSaturation(options.glowSaturation)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .luminanceThreshold(options.luminanceThreshold)
            .tintColor(options.tintColor)
            .useTintColor(options.useTintColor)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param scale Scale (Degrees) [range 1..179].
     * @param stereoDisparity Stereo Disparity (Degrees) [range -90..90].
     * @param feather Feather [range 0..100].
     * @param tilt Tilt (X Axis).
     * @param pan Pan (Y Axis).
     * @param roll Roll (Z Axis).
     * @param rotateProjectionTilt Projection Tilt (X Axis).
     * @param rotateProjectionPan Projection Pan (Y Axis).
     * @param rotateProjectionRoll Projection Roll (Z Axis).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRPlaneToSphere(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity, Double feather, Double tilt, Double pan, Double roll, Double rotateProjectionTilt, Double rotateProjectionPan, Double rotateProjectionRoll) throws ApiException {
        return createVRPlaneToSphere(CreateVRPlaneToSphereOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).scale(scale).stereoDisparity(stereoDisparity).feather(feather).tilt(tilt).pan(pan).roll(roll).rotateProjectionTilt(rotateProjectionTilt).rotateProjectionPan(rotateProjectionPan).rotateProjectionRoll(rotateProjectionRoll).build());
    }

    /**
     * Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Plane to Sphere` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRPlaneToSphere(CreateVRPlaneToSphereOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRPlaneToSphere(new CreateVRPlaneToSphereRequest()
            .feather(options.feather)
            .frameLayout(options.frameLayout)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .pan(options.pan)
            .roll(options.roll)
            .rotateProjectionPan(options.rotateProjectionPan)
            .rotateProjectionRoll(options.rotateProjectionRoll)
            .rotateProjectionTilt(options.rotateProjectionTilt)
            .scale(options.scale)
            .stereoDisparity(options.stereoDisparity)
            .tilt(options.tilt)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param invertRotation Invert Rotation.
     * @param tilt Tilt (X Axis).
     * @param pan Pan (Y Axis).
     * @param roll Roll (Z Axis).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRRotateSphere(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean invertRotation, Double tilt, Double pan, Double roll) throws ApiException {
        return createVRRotateSphere(CreateVRRotateSphereOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).invertRotation(invertRotation).tilt(tilt).pan(pan).roll(roll).build());
    }

    /**
     * Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Rotate Sphere` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRRotateSphere(CreateVRRotateSphereOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRRotateSphere(new CreateVRRotateSphereRequest()
            .frameLayout(options.frameLayout)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .invertRotation(options.invertRotation)
            .pan(options.pan)
            .roll(options.roll)
            .tilt(options.tilt)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param sharpenAmount Sharpen Amount [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRSharpen(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double sharpenAmount) throws ApiException {
        return createVRSharpen(CreateVRSharpenOptions.builder().frameLayout(frameLayout).horizontalFieldOfView(horizontalFieldOfView).verticalFieldOfView(verticalFieldOfView).sharpenAmount(sharpenAmount).build());
    }

    /**
     * Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Sharpen` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRSharpen(CreateVRSharpenOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRSharpen(new CreateVRSharpenRequest()
            .frameLayout(options.frameLayout)
            .horizontalFieldOfView(options.horizontalFieldOfView)
            .sharpenAmount(options.sharpenAmount)
            .verticalFieldOfView(options.verticalFieldOfView));
    }

    /**
     * Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param inputFormat Input Format (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
     * @param outputFrameWidth Output Frame Width [range 0..16384].
     * @param outputFrameRatio Output Frame Ratio [range 0..20].
     * @param horizontalFov Horizontal FOV [range 1..179].
     * @param tilt Tilt (X Axis).
     * @param pan Pan (Y Axis).
     * @param roll Roll (Z Axis).
     * @param invertRotation Invert Rotation.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRSphereToPlane(Long frameLayout, Long inputFormat, Double outputFrameWidth, Double outputFrameRatio, Double horizontalFov, Double tilt, Double pan, Double roll, Boolean invertRotation) throws ApiException {
        return createVRSphereToPlane(CreateVRSphereToPlaneOptions.builder().frameLayout(frameLayout).inputFormat(inputFormat).outputFrameWidth(outputFrameWidth).outputFrameRatio(outputFrameRatio).horizontalFov(horizontalFov).tilt(tilt).pan(pan).roll(roll).invertRotation(invertRotation).build());
    }

    /**
     * Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Sphere to Plane` Immersive Video effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVRSphereToPlane(CreateVRSphereToPlaneOptions options) throws ApiException {
        return new ImmersiveVideoEffectsAPI(configuration()).createVRSphereToPlane(new CreateVRSphereToPlaneRequest()
            .frameLayout(options.frameLayout)
            .horizontalFov(options.horizontalFov)
            .inputFormat(options.inputFormat)
            .invertRotation(options.invertRotation)
            .outputFrameRatio(options.outputFrameRatio)
            .outputFrameWidth(options.outputFrameWidth)
            .pan(options.pan)
            .roll(options.roll)
            .tilt(options.tilt));
    }
}
