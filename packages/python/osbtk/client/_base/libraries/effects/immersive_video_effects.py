from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.immersive_video_effects_api import ImmersiveVideoEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_vr_blur_request import CreateVRBlurRequest
from osbtk.models.api.effects.create_vr_chromatic_aberrations_request import CreateVRChromaticAberrationsRequest
from osbtk.models.api.effects.create_vr_color_gradients_request import CreateVRColorGradientsRequest
from osbtk.models.api.effects.create_vr_converter_request import CreateVRConverterRequest
from osbtk.models.api.effects.create_vrde_noise_request import CreateVRDeNoiseRequest
from osbtk.models.api.effects.create_vr_digital_glitch_request import CreateVRDigitalGlitchRequest
from osbtk.models.api.effects.create_vr_fractal_noise_request import CreateVRFractalNoiseRequest
from osbtk.models.api.effects.create_vr_glow_request import CreateVRGlowRequest
from osbtk.models.api.effects.create_vr_plane_to_sphere_request import CreateVRPlaneToSphereRequest
from osbtk.models.api.effects.create_vr_rotate_sphere_request import CreateVRRotateSphereRequest
from osbtk.models.api.effects.create_vr_sharpen_request import CreateVRSharpenRequest
from osbtk.models.api.effects.create_vr_sphere_to_plane_request import CreateVRSphereToPlaneRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateVRBlurOptions, CreateVRChromaticAberrationsOptions, CreateVRColorGradientsOptions, CreateVRConverterOptions, CreateVRDeNoiseOptions, CreateVRDigitalGlitchOptions, CreateVRFractalNoiseOptions, CreateVRGlowOptions, CreateVRPlaneToSphereOptions, CreateVRRotateSphereOptions, CreateVRSharpenOptions, CreateVRSphereToPlaneOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ImmersiveVideoEffects(ABC):
    """The stateless osb_client `ImmersiveVideoEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ImmersiveVideoEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ImmersiveVideoEffectsAPI:
        """Returns the generated `ImmersiveVideoEffects` API bound to the stateless native bridge."""
        return ImmersiveVideoEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_vr_blur(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], blurriness: Optional[float]) -> Effect:
        """Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            blurriness: Blurriness [range 0..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_blur(cls, options: CreateVRBlurOptions) -> Effect:
        """Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Blur` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRBlurOptions) else CreateVRBlurOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_blur(CreateVRBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_chromatic_aberrations(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], centerTilt: Optional[float], centerPan: Optional[float], aberrationRed: Optional[float], aberrationGreen: Optional[float], aberrationBlue: Optional[float], falloff: Optional[float], falloffInvert: Optional[bool]) -> Effect:
        """Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            centerTilt: Center Tilt.
            centerPan: Center Pan.
            aberrationRed: Aberration (Red) [range -100..100].
            aberrationGreen: Aberration (Green) [range -100..100].
            aberrationBlue: Aberration (Blue) [range -100..100].
            falloff: Falloff Distance [range 0..100].
            falloffInvert: Falloff Invert.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_chromatic_aberrations(cls, options: CreateVRChromaticAberrationsOptions) -> Effect:
        """Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Chromatic Aberrations` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_chromatic_aberrations(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRChromaticAberrationsOptions) else CreateVRChromaticAberrationsOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_chromatic_aberrations(CreateVRChromaticAberrationsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_color_gradients(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], enablePoint1: Optional[bool], point1: Optional[Vector2], color1: Optional[Color4], enablePoint2: Optional[bool], point2: Optional[Vector2], color2: Optional[Color4], enablePoint3: Optional[bool], point3: Optional[Vector2], color3: Optional[Color4], enablePoint4: Optional[bool], point4: Optional[Vector2], color4: Optional[Color4], enablePoint5: Optional[bool], point5: Optional[Vector2], color5: Optional[Color4], blend: Optional[float], gradientBlend: Optional[float], enablePoint6: Optional[bool], point6: Optional[Vector2], color6: Optional[Color4], enablePoint7: Optional[bool], point7: Optional[Vector2], color7: Optional[Color4], enablePoint8: Optional[bool], point8: Optional[Vector2], color8: Optional[Color4], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            enablePoint1: Enable Point 1.
            point1: Point 1.
            color1: Color 1.
            enablePoint2: Enable Point 2.
            point2: Point 2.
            color2: Color 2.
            enablePoint3: Enable Point 3.
            point3: Point 3.
            color3: Color 3.
            enablePoint4: Enable Point 4.
            point4: Point 4.
            color4: Color 4.
            enablePoint5: Enable Point 5.
            point5: Point 5.
            color5: Color 5.
            blend: Gradient Power [range 0.1..10].
            gradientBlend: Gradient Blend [range 0..100].
            enablePoint6: Enable Point 6.
            point6: Point 6.
            color6: Color 6.
            enablePoint7: Enable Point 7.
            point7: Point 7.
            color7: Color 7.
            enablePoint8: Enable Point 8.
            point8: Point 8.
            color8: Color 8.
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_color_gradients(cls, options: CreateVRColorGradientsOptions) -> Effect:
        """Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Color Gradients` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_color_gradients(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRColorGradientsOptions) else CreateVRColorGradientsOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_color_gradients(CreateVRColorGradientsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_converter(cls, frameLayout: Optional[int], sourceProjection: Optional[int], sourceHorizontalFov: Optional[float], targetProjection: Optional[int], targetHorizontalFov: Optional[float], outputFrameWidth: Optional[float], tilt: Optional[float], pan: Optional[float], roll: Optional[float], invertRotation: Optional[bool], sourceFullDomeFov: Optional[float], targetFullDomeFov: Optional[float]) -> Effect:
        """Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            sourceProjection: Source Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
            sourceHorizontalFov: Source Horizontal FOV [range 1..360].
            targetProjection: Target Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
            targetHorizontalFov: Target Horizontal FOV [range 1..360].
            outputFrameWidth: Output Frame Width [range 0..16384].
            tilt: Tilt (X Axis).
            pan: Pan (Y Axis).
            roll: Roll (Z Axis).
            invertRotation: Invert Rotation.
            sourceFullDomeFov: Source FullDome FOV [range 1..360].
            targetFullDomeFov: Target FullDome FOV [range 1..360].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_converter(cls, options: CreateVRConverterOptions) -> Effect:
        """Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Converter` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_converter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRConverterOptions) else CreateVRConverterOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_converter(CreateVRConverterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_de_noise(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], noiseType: Optional[int], noiseLevel: Optional[float], detail: Optional[float]) -> Effect:
        """Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            noiseType: Noise Type (0: Random Valued, 1: Salt-and-Pepper).
            noiseLevel: Noise Level [range 0..100].
            detail: Detail [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_de_noise(cls, options: CreateVRDeNoiseOptions) -> Effect:
        """Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR De-Noise` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_de_noise(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRDeNoiseOptions) else CreateVRDeNoiseOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_de_noise(CreateVRDeNoiseRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_digital_glitch(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], poiScale: Optional[float], poiAspect: Optional[float], masterAmplitude: Optional[float], distortionRate: Optional[float], distortionComplexity: Optional[float], distortionEvolution: Optional[float], evolutionOptionsCycleEvolution: Optional[bool], evolutionOptionsCycle: Optional[float], geometricDistortion: Optional[float], geometryDistortionX: Optional[float], geometryDistortionY: Optional[float], geometryDistortionZ: Optional[float], geometricHorizontalDisplacement: Optional[float], geometricVerticalDisplacement: Optional[float], colorDistortion: Optional[float], colorEvolution: Optional[float], colorRedOffset: Optional[float], colorGreenOffset: Optional[float], colorBlueOffset: Optional[float], scanlines: Optional[float], scanlineSpacing: Optional[float], targetTilt: Optional[float], targetPan: Optional[float], targetRadius: Optional[float], targetFeather: Optional[float], transformScaleX: Optional[float], transformScaleY: Optional[float], transformScaleZ: Optional[float], transformTranslateX: Optional[float], transformTranslateY: Optional[float], transformTranslateZ: Optional[float], subSettingsSubInfluence: Optional[float], subSettingsSubScaling: Optional[float], noiseStrength: Optional[float], noiseQuantity: Optional[float], noiseScale: Optional[float], noiseEvolution: Optional[float], noiseColorNoise: Optional[float], randomSeed: Optional[float]) -> Effect:
        """Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            poiScale: POI Scale [range 0..1000].
            poiAspect: POI Aspect [range 0.01..100].
            masterAmplitude: Master Amplitude [range 0..500].
            distortionRate: Distortion Rate [range 0..60].
            distortionComplexity: Distortion Complexity [range 1..100].
            distortionEvolution: Distortion Evolution.
            evolutionOptionsCycleEvolution: Cycle Evolution.
            evolutionOptionsCycle: Cycle (in Revolutions) [range 1..1000].
            geometricDistortion: Geometric Distortion [range 0..100].
            geometryDistortionX: Geometry Distortion X [range 0..400].
            geometryDistortionY: Geometry Distortion Y [range 0..400].
            geometryDistortionZ: Geometry Distortion Z [range 0..400].
            geometricHorizontalDisplacement: Horizontal Displacement [range 0..400].
            geometricVerticalDisplacement: Vertical Displacement [range 0..400].
            colorDistortion: Color Distortion [range 0..100].
            colorEvolution: Color Evolution.
            colorRedOffset: Red Offset [range -10..10].
            colorGreenOffset: Green Offset [range -10..10].
            colorBlueOffset: Blue Offset [range -10..10].
            scanlines: Scanlines [range 0..100].
            scanlineSpacing: Scanline Spacing [range 2..100].
            targetTilt: Target Tilt.
            targetPan: Target Pan.
            targetRadius: Target Radius [range 0..180].
            targetFeather: Target Feather [range 0..180].
            transformScaleX: Scale X [range 1..10000].
            transformScaleY: Scale Y [range 1..10000].
            transformScaleZ: Scale Z [range 1..10000].
            transformTranslateX: Translate X [range -10000..10000].
            transformTranslateY: Translate Y [range -10000..10000].
            transformTranslateZ: Translate Z [range -10000..10000].
            subSettingsSubInfluence: Sub Influence [range 0..100].
            subSettingsSubScaling: Sub Scaling [range 10..100].
            noiseStrength: Noise Strength [range 0..100].
            noiseQuantity: Noise Quantity [range 0..100].
            noiseScale: Noise Scale [range 1..100].
            noiseEvolution: Noise Evolution.
            noiseColorNoise: Color Noise [range 0..100].
            randomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_digital_glitch(cls, options: CreateVRDigitalGlitchOptions) -> Effect:
        """Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Digital Glitch` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_digital_glitch(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRDigitalGlitchOptions) else CreateVRDigitalGlitchOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_digital_glitch(CreateVRDigitalGlitchRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_fractal_noise(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], fractalType: Optional[int], contrast: Optional[float], brightness: Optional[float], invert: Optional[bool], complexity: Optional[float], evolution: Optional[float], transformScale: Optional[float], transformTilt: Optional[float], transformPan: Optional[float], transformRoll: Optional[float], subSettingsSubInfluence: Optional[float], subSettingsSubScaling: Optional[float], subSettingsSubTilt: Optional[float], subSettingsSubPan: Optional[float], subSettingsSubRoll: Optional[float], randomSeed: Optional[float], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            fractalType: Fractal Type (0: Basic, 1: Turbulent Sharp, 2: Max, 3: Strings).
            contrast: Contrast [range 0..10000].
            brightness: Brightness [range -10000..10000].
            invert: Invert.
            complexity: Complexity [range 1..20].
            evolution: Evolution.
            transformScale: Scale [range 1..10000].
            transformTilt: Tilt (X Axis).
            transformPan: Pan (Y Axis).
            transformRoll: Roll (Z Axis).
            subSettingsSubInfluence: Sub Influence [range 0..100].
            subSettingsSubScaling: Sub Scaling [range 10..100].
            subSettingsSubTilt: Sub Tilt (X Axis).
            subSettingsSubPan: Sub Pan (Y Axis).
            subSettingsSubRoll: Sub Roll (Z Axis).
            randomSeed: Random Seed [range 0..10000].
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_fractal_noise(cls, options: CreateVRFractalNoiseOptions) -> Effect:
        """Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Fractal Noise` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_fractal_noise(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRFractalNoiseOptions) else CreateVRFractalNoiseOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_fractal_noise(CreateVRFractalNoiseRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_glow(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], luminanceThreshold: Optional[float], glowRadius: Optional[float], glowBrightness: Optional[float], glowSaturation: Optional[float], useTintColor: Optional[bool], tintColor: Optional[Color4]) -> Effect:
        """Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            luminanceThreshold: Luma Threshold [range 0..100].
            glowRadius: Glow Radius [range 0..1000].
            glowBrightness: Glow Brightness [range 0..1000].
            glowSaturation: Glow Saturation [range 0..400].
            useTintColor: Use Tint Color.
            tintColor: Tint Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_glow(cls, options: CreateVRGlowOptions) -> Effect:
        """Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Glow` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_glow(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRGlowOptions) else CreateVRGlowOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_glow(CreateVRGlowRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_plane_to_sphere(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], scale: Optional[float], stereoDisparity: Optional[float], feather: Optional[float], tilt: Optional[float], pan: Optional[float], roll: Optional[float], rotateProjectionTilt: Optional[float], rotateProjectionPan: Optional[float], rotateProjectionRoll: Optional[float]) -> Effect:
        """Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            scale: Scale (Degrees) [range 1..179].
            stereoDisparity: Stereo Disparity (Degrees) [range -90..90].
            feather: Feather [range 0..100].
            tilt: Tilt (X Axis).
            pan: Pan (Y Axis).
            roll: Roll (Z Axis).
            rotateProjectionTilt: Projection Tilt (X Axis).
            rotateProjectionPan: Projection Pan (Y Axis).
            rotateProjectionRoll: Projection Roll (Z Axis).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_plane_to_sphere(cls, options: CreateVRPlaneToSphereOptions) -> Effect:
        """Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Plane to Sphere` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_plane_to_sphere(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRPlaneToSphereOptions) else CreateVRPlaneToSphereOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_plane_to_sphere(CreateVRPlaneToSphereRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_rotate_sphere(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], invertRotation: Optional[bool], tilt: Optional[float], pan: Optional[float], roll: Optional[float]) -> Effect:
        """Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            invertRotation: Invert Rotation.
            tilt: Tilt (X Axis).
            pan: Pan (Y Axis).
            roll: Roll (Z Axis).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_rotate_sphere(cls, options: CreateVRRotateSphereOptions) -> Effect:
        """Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Rotate Sphere` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_rotate_sphere(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRRotateSphereOptions) else CreateVRRotateSphereOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_rotate_sphere(CreateVRRotateSphereRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_sharpen(cls, frameLayout: Optional[int], horizontalFieldOfView: Optional[float], verticalFieldOfView: Optional[float], sharpenAmount: Optional[float]) -> Effect:
        """Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            horizontalFieldOfView: Horizontal Field of View [range 1..360].
            verticalFieldOfView: Vertical Field of View [range 1..180].
            sharpenAmount: Sharpen Amount [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_sharpen(cls, options: CreateVRSharpenOptions) -> Effect:
        """Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Sharpen` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_sharpen(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRSharpenOptions) else CreateVRSharpenOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_sharpen(CreateVRSharpenRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vr_sphere_to_plane(cls, frameLayout: Optional[int], inputFormat: Optional[int], outputFrameWidth: Optional[float], outputFrameRatio: Optional[float], horizontalFov: Optional[float], tilt: Optional[float], pan: Optional[float], roll: Optional[float], invertRotation: Optional[bool]) -> Effect:
        """Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            frameLayout: Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
            inputFormat: Input Format (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
            outputFrameWidth: Output Frame Width [range 0..16384].
            outputFrameRatio: Output Frame Ratio [range 0..20].
            horizontalFov: Horizontal FOV [range 1..179].
            tilt: Tilt (X Axis).
            pan: Pan (Y Axis).
            roll: Roll (Z Axis).
            invertRotation: Invert Rotation.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vr_sphere_to_plane(cls, options: CreateVRSphereToPlaneOptions) -> Effect:
        """Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `VR Sphere to Plane` Immersive Video effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vr_sphere_to_plane(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVRSphereToPlaneOptions) else CreateVRSphereToPlaneOptions(*args, **kwargs)
        return ImmersiveVideoEffectsAPI(cls._configuration()).create_vr_sphere_to_plane(CreateVRSphereToPlaneRequest(**to_kwargs(options)))
