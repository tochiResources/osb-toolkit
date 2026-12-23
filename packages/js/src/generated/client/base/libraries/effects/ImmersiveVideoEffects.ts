import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { ImmersiveVideoEffectsAPI } from '../../../../api/effects/ImmersiveVideoEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateVRBlurOptions, CreateVRChromaticAberrationsOptions, CreateVRColorGradientsOptions, CreateVRConverterOptions, CreateVRDeNoiseOptions, CreateVRDigitalGlitchOptions, CreateVRFractalNoiseOptions, CreateVRGlowOptions, CreateVRPlaneToSphereOptions, CreateVRRotateSphereOptions, CreateVRSharpenOptions, CreateVRSphereToPlaneOptions } from '../../../options';
import { isCreateVRBlurOptions, isCreateVRChromaticAberrationsOptions, isCreateVRColorGradientsOptions, isCreateVRConverterOptions, isCreateVRDeNoiseOptions, isCreateVRDigitalGlitchOptions, isCreateVRFractalNoiseOptions, isCreateVRGlowOptions, isCreateVRPlaneToSphereOptions, isCreateVRRotateSphereOptions, isCreateVRSharpenOptions, isCreateVRSphereToPlaneOptions } from '../../../options';

/**
 * The stateless osbClient `ImmersiveVideoEffects` base client.
 */
export abstract class ImmersiveVideoEffects {
    /** The stateless native bridge configuration resolved by the `ImmersiveVideoEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ImmersiveVideoEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `ImmersiveVideoEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ImmersiveVideoEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param blurriness Blurriness [range 0..1000].
     *
     * @returns The configured effect model
     */
    static createVRBlur(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, blurriness: number | null): Effect;
    /**
     * Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Blur` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRBlur(options: CreateVRBlurOptions): Effect;
    /**
     * Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Blur` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRBlur(...args: unknown[]): Effect {
        const options: CreateVRBlurOptions =
            args.length === 1 && isCreateVRBlurOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], blurriness: args[3] } as CreateVRBlurOptions)
            : (() => {
                  throw new TypeError(`createVRBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRBlur(options));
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
     * @returns The configured effect model
     */
    static createVRChromaticAberrations(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, centerTilt: number | null, centerPan: number | null, aberrationRed: number | null, aberrationGreen: number | null, aberrationBlue: number | null, falloff: number | null, falloffInvert: boolean | null): Effect;
    /**
     * Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Chromatic Aberrations` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRChromaticAberrations(options: CreateVRChromaticAberrationsOptions): Effect;
    /**
     * Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Chromatic Aberrations` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRChromaticAberrations(...args: unknown[]): Effect {
        const options: CreateVRChromaticAberrationsOptions =
            args.length === 1 && isCreateVRChromaticAberrationsOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], centerTilt: args[3], centerPan: args[4], aberrationRed: args[5], aberrationGreen: args[6], aberrationBlue: args[7], falloff: args[8], falloffInvert: args[9] } as CreateVRChromaticAberrationsOptions)
            : (() => {
                  throw new TypeError(`createVRChromaticAberrations: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRChromaticAberrations(options));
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
     * @returns The configured effect model
     */
    static createVRColorGradients(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, enablePoint1: boolean | null, point1: Vector2 | null, color1: Color4 | null, enablePoint2: boolean | null, point2: Vector2 | null, color2: Color4 | null, enablePoint3: boolean | null, point3: Vector2 | null, color3: Color4 | null, enablePoint4: boolean | null, point4: Vector2 | null, color4: Color4 | null, enablePoint5: boolean | null, point5: Vector2 | null, color5: Color4 | null, blend: number | null, gradientBlend: number | null, enablePoint6: boolean | null, point6: Vector2 | null, color6: Color4 | null, enablePoint7: boolean | null, point7: Vector2 | null, color7: Color4 | null, enablePoint8: boolean | null, point8: Vector2 | null, color8: Color4 | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Color Gradients` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRColorGradients(options: CreateVRColorGradientsOptions): Effect;
    /**
     * Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Color Gradients` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRColorGradients(...args: unknown[]): Effect {
        const options: CreateVRColorGradientsOptions =
            args.length === 1 && isCreateVRColorGradientsOptions(args[0])
            ? args[0]
            : args.length === 31
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], enablePoint1: args[3], point1: args[4], color1: args[5], enablePoint2: args[6], point2: args[7], color2: args[8], enablePoint3: args[9], point3: args[10], color3: args[11], enablePoint4: args[12], point4: args[13], color4: args[14], enablePoint5: args[15], point5: args[16], color5: args[17], blend: args[18], gradientBlend: args[19], enablePoint6: args[20], point6: args[21], color6: args[22], enablePoint7: args[23], point7: args[24], color7: args[25], enablePoint8: args[26], point8: args[27], color8: args[28], opacity: args[29], blendingMode: args[30] } as CreateVRColorGradientsOptions)
            : (() => {
                  throw new TypeError(`createVRColorGradients: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRColorGradients(options));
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
     * @returns The configured effect model
     */
    static createVRConverter(frameLayout: number | null, sourceProjection: number | null, sourceHorizontalFov: number | null, targetProjection: number | null, targetHorizontalFov: number | null, outputFrameWidth: number | null, tilt: number | null, pan: number | null, roll: number | null, invertRotation: boolean | null, sourceFullDomeFov: number | null, targetFullDomeFov: number | null): Effect;
    /**
     * Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Converter` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRConverter(options: CreateVRConverterOptions): Effect;
    /**
     * Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Converter` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRConverter(...args: unknown[]): Effect {
        const options: CreateVRConverterOptions =
            args.length === 1 && isCreateVRConverterOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ frameLayout: args[0], sourceProjection: args[1], sourceHorizontalFov: args[2], targetProjection: args[3], targetHorizontalFov: args[4], outputFrameWidth: args[5], tilt: args[6], pan: args[7], roll: args[8], invertRotation: args[9], sourceFullDomeFov: args[10], targetFullDomeFov: args[11] } as CreateVRConverterOptions)
            : (() => {
                  throw new TypeError(`createVRConverter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRConverter(options));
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
     * @returns The configured effect model
     */
    static createVRDeNoise(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, noiseType: number | null, noiseLevel: number | null, detail: number | null): Effect;
    /**
     * Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR De-Noise` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRDeNoise(options: CreateVRDeNoiseOptions): Effect;
    /**
     * Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR De-Noise` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRDeNoise(...args: unknown[]): Effect {
        const options: CreateVRDeNoiseOptions =
            args.length === 1 && isCreateVRDeNoiseOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], noiseType: args[3], noiseLevel: args[4], detail: args[5] } as CreateVRDeNoiseOptions)
            : (() => {
                  throw new TypeError(`createVRDeNoise: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRDeNoise(options));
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
     * @returns The configured effect model
     */
    static createVRDigitalGlitch(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, poiScale: number | null, poiAspect: number | null, masterAmplitude: number | null, distortionRate: number | null, distortionComplexity: number | null, distortionEvolution: number | null, evolutionOptionsCycleEvolution: boolean | null, evolutionOptionsCycle: number | null, geometricDistortion: number | null, geometryDistortionX: number | null, geometryDistortionY: number | null, geometryDistortionZ: number | null, geometricHorizontalDisplacement: number | null, geometricVerticalDisplacement: number | null, colorDistortion: number | null, colorEvolution: number | null, colorRedOffset: number | null, colorGreenOffset: number | null, colorBlueOffset: number | null, scanlines: number | null, scanlineSpacing: number | null, targetTilt: number | null, targetPan: number | null, targetRadius: number | null, targetFeather: number | null, transformScaleX: number | null, transformScaleY: number | null, transformScaleZ: number | null, transformTranslateX: number | null, transformTranslateY: number | null, transformTranslateZ: number | null, subSettingsSubInfluence: number | null, subSettingsSubScaling: number | null, noiseStrength: number | null, noiseQuantity: number | null, noiseScale: number | null, noiseEvolution: number | null, noiseColorNoise: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Digital Glitch` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRDigitalGlitch(options: CreateVRDigitalGlitchOptions): Effect;
    /**
     * Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Digital Glitch` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRDigitalGlitch(...args: unknown[]): Effect {
        const options: CreateVRDigitalGlitchOptions =
            args.length === 1 && isCreateVRDigitalGlitchOptions(args[0])
            ? args[0]
            : args.length === 42
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], poiScale: args[3], poiAspect: args[4], masterAmplitude: args[5], distortionRate: args[6], distortionComplexity: args[7], distortionEvolution: args[8], evolutionOptionsCycleEvolution: args[9], evolutionOptionsCycle: args[10], geometricDistortion: args[11], geometryDistortionX: args[12], geometryDistortionY: args[13], geometryDistortionZ: args[14], geometricHorizontalDisplacement: args[15], geometricVerticalDisplacement: args[16], colorDistortion: args[17], colorEvolution: args[18], colorRedOffset: args[19], colorGreenOffset: args[20], colorBlueOffset: args[21], scanlines: args[22], scanlineSpacing: args[23], targetTilt: args[24], targetPan: args[25], targetRadius: args[26], targetFeather: args[27], transformScaleX: args[28], transformScaleY: args[29], transformScaleZ: args[30], transformTranslateX: args[31], transformTranslateY: args[32], transformTranslateZ: args[33], subSettingsSubInfluence: args[34], subSettingsSubScaling: args[35], noiseStrength: args[36], noiseQuantity: args[37], noiseScale: args[38], noiseEvolution: args[39], noiseColorNoise: args[40], randomSeed: args[41] } as CreateVRDigitalGlitchOptions)
            : (() => {
                  throw new TypeError(`createVRDigitalGlitch: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRDigitalGlitch(options));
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
     * @returns The configured effect model
     */
    static createVRFractalNoise(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, fractalType: number | null, contrast: number | null, brightness: number | null, invert: boolean | null, complexity: number | null, evolution: number | null, transformScale: number | null, transformTilt: number | null, transformPan: number | null, transformRoll: number | null, subSettingsSubInfluence: number | null, subSettingsSubScaling: number | null, subSettingsSubTilt: number | null, subSettingsSubPan: number | null, subSettingsSubRoll: number | null, randomSeed: number | null, opacity: number | null, blendingMode: number | null): Effect;
    /**
     * Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Fractal Noise` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRFractalNoise(options: CreateVRFractalNoiseOptions): Effect;
    /**
     * Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Fractal Noise` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRFractalNoise(...args: unknown[]): Effect {
        const options: CreateVRFractalNoiseOptions =
            args.length === 1 && isCreateVRFractalNoiseOptions(args[0])
            ? args[0]
            : args.length === 21
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], fractalType: args[3], contrast: args[4], brightness: args[5], invert: args[6], complexity: args[7], evolution: args[8], transformScale: args[9], transformTilt: args[10], transformPan: args[11], transformRoll: args[12], subSettingsSubInfluence: args[13], subSettingsSubScaling: args[14], subSettingsSubTilt: args[15], subSettingsSubPan: args[16], subSettingsSubRoll: args[17], randomSeed: args[18], opacity: args[19], blendingMode: args[20] } as CreateVRFractalNoiseOptions)
            : (() => {
                  throw new TypeError(`createVRFractalNoise: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRFractalNoise(options));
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
     * @returns The configured effect model
     */
    static createVRGlow(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, luminanceThreshold: number | null, glowRadius: number | null, glowBrightness: number | null, glowSaturation: number | null, useTintColor: boolean | null, tintColor: Color4 | null): Effect;
    /**
     * Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Glow` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRGlow(options: CreateVRGlowOptions): Effect;
    /**
     * Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Glow` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRGlow(...args: unknown[]): Effect {
        const options: CreateVRGlowOptions =
            args.length === 1 && isCreateVRGlowOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], luminanceThreshold: args[3], glowRadius: args[4], glowBrightness: args[5], glowSaturation: args[6], useTintColor: args[7], tintColor: args[8] } as CreateVRGlowOptions)
            : (() => {
                  throw new TypeError(`createVRGlow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRGlow(options));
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
     * @returns The configured effect model
     */
    static createVRPlaneToSphere(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, scale: number | null, stereoDisparity: number | null, feather: number | null, tilt: number | null, pan: number | null, roll: number | null, rotateProjectionTilt: number | null, rotateProjectionPan: number | null, rotateProjectionRoll: number | null): Effect;
    /**
     * Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Plane to Sphere` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRPlaneToSphere(options: CreateVRPlaneToSphereOptions): Effect;
    /**
     * Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Plane to Sphere` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRPlaneToSphere(...args: unknown[]): Effect {
        const options: CreateVRPlaneToSphereOptions =
            args.length === 1 && isCreateVRPlaneToSphereOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], scale: args[3], stereoDisparity: args[4], feather: args[5], tilt: args[6], pan: args[7], roll: args[8], rotateProjectionTilt: args[9], rotateProjectionPan: args[10], rotateProjectionRoll: args[11] } as CreateVRPlaneToSphereOptions)
            : (() => {
                  throw new TypeError(`createVRPlaneToSphere: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRPlaneToSphere(options));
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
     * @returns The configured effect model
     */
    static createVRRotateSphere(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, invertRotation: boolean | null, tilt: number | null, pan: number | null, roll: number | null): Effect;
    /**
     * Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Rotate Sphere` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRRotateSphere(options: CreateVRRotateSphereOptions): Effect;
    /**
     * Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Rotate Sphere` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRRotateSphere(...args: unknown[]): Effect {
        const options: CreateVRRotateSphereOptions =
            args.length === 1 && isCreateVRRotateSphereOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], invertRotation: args[3], tilt: args[4], pan: args[5], roll: args[6] } as CreateVRRotateSphereOptions)
            : (() => {
                  throw new TypeError(`createVRRotateSphere: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRRotateSphere(options));
    }

    /**
     * Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param frameLayout Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     * @param horizontalFieldOfView Horizontal Field of View [range 1..360].
     * @param verticalFieldOfView Vertical Field of View [range 1..180].
     * @param sharpenAmount Sharpen Amount [range 0..100].
     *
     * @returns The configured effect model
     */
    static createVRSharpen(frameLayout: number | null, horizontalFieldOfView: number | null, verticalFieldOfView: number | null, sharpenAmount: number | null): Effect;
    /**
     * Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Sharpen` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRSharpen(options: CreateVRSharpenOptions): Effect;
    /**
     * Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Sharpen` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRSharpen(...args: unknown[]): Effect {
        const options: CreateVRSharpenOptions =
            args.length === 1 && isCreateVRSharpenOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ frameLayout: args[0], horizontalFieldOfView: args[1], verticalFieldOfView: args[2], sharpenAmount: args[3] } as CreateVRSharpenOptions)
            : (() => {
                  throw new TypeError(`createVRSharpen: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRSharpen(options));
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
     * @returns The configured effect model
     */
    static createVRSphereToPlane(frameLayout: number | null, inputFormat: number | null, outputFrameWidth: number | null, outputFrameRatio: number | null, horizontalFov: number | null, tilt: number | null, pan: number | null, roll: number | null, invertRotation: boolean | null): Effect;
    /**
     * Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Sphere to Plane` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRSphereToPlane(options: CreateVRSphereToPlaneOptions): Effect;
    /**
     * Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `VR Sphere to Plane` Immersive Video effect.
     *
     * @returns The configured effect model
     */
    static createVRSphereToPlane(...args: unknown[]): Effect {
        const options: CreateVRSphereToPlaneOptions =
            args.length === 1 && isCreateVRSphereToPlaneOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ frameLayout: args[0], inputFormat: args[1], outputFrameWidth: args[2], outputFrameRatio: args[3], horizontalFov: args[4], tilt: args[5], pan: args[6], roll: args[7], invertRotation: args[8] } as CreateVRSphereToPlaneOptions)
            : (() => {
                  throw new TypeError(`createVRSphereToPlane: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImmersiveVideoEffectsAPI(this.configuration).createVRSphereToPlane(options));
    }
}
