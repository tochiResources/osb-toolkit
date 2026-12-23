from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.distort_effects_api import DistortEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_bezier_warp_request import CreateBezierWarpRequest
from osbtk.models.api.effects.create_bulge_request import CreateBulgeRequest
from osbtk.models.api.effects.create_corner_pin_request import CreateCornerPinRequest
from osbtk.models.api.effects.create_detail_preserving_upscale_request import CreateDetailPreservingUpscaleRequest
from osbtk.models.api.effects.create_directional_smear_request import CreateDirectionalSmearRequest
from osbtk.models.api.effects.create_displacement_map_request import CreateDisplacementMapRequest
from osbtk.models.api.effects.create_dual_lens_warp_request import CreateDualLensWarpRequest
from osbtk.models.api.effects.create_dual_split_warp_request import CreateDualSplitWarpRequest
from osbtk.models.api.effects.create_flexible_bend_request import CreateFlexibleBendRequest
from osbtk.models.api.effects.create_lens_distortion_request import CreateLensDistortionRequest
from osbtk.models.api.effects.create_liquify_request import CreateLiquifyRequest
from osbtk.models.api.effects.create_magnify_request import CreateMagnifyRequest
from osbtk.models.api.effects.create_mesh_warp_request import CreateMeshWarpRequest
from osbtk.models.api.effects.create_mirror_request import CreateMirrorRequest
from osbtk.models.api.effects.create_offset_request import CreateOffsetRequest
from osbtk.models.api.effects.create_optics_compensation_request import CreateOpticsCompensationRequest
from osbtk.models.api.effects.create_organic_displacement_request import CreateOrganicDisplacementRequest
from osbtk.models.api.effects.create_page_curl_request import CreatePageCurlRequest
from osbtk.models.api.effects.create_perspective_pin_request import CreatePerspectivePinRequest
from osbtk.models.api.effects.create_polar_coordinates_request import CreatePolarCoordinatesRequest
from osbtk.models.api.effects.create_pulsed_ripple_request import CreatePulsedRippleRequest
from osbtk.models.api.effects.create_puppet_request import CreatePuppetRequest
from osbtk.models.api.effects.create_reshape_request import CreateReshapeRequest
from osbtk.models.api.effects.create_ripple_request import CreateRippleRequest
from osbtk.models.api.effects.create_rolling_shutter_repair_request import CreateRollingShutterRepairRequest
from osbtk.models.api.effects.create_scaled_tiles_request import CreateScaledTilesRequest
from osbtk.models.api.effects.create_slant_request import CreateSlantRequest
from osbtk.models.api.effects.create_smear_request import CreateSmearRequest
from osbtk.models.api.effects.create_spherize_request import CreateSpherizeRequest
from osbtk.models.api.effects.create_split_warp_request import CreateSplitWarpRequest
from osbtk.models.api.effects.create_tile_grid_request import CreateTileGridRequest
from osbtk.models.api.effects.create_transform_request import CreateTransformRequest
from osbtk.models.api.effects.create_turbulent_displace_request import CreateTurbulentDisplaceRequest
from osbtk.models.api.effects.create_twirl_legacy_request import CreateTwirlLegacyRequest
from osbtk.models.api.effects.create_twirl_request import CreateTwirlRequest
from osbtk.models.api.effects.create_two_point_bend_request import CreateTwoPointBendRequest
from osbtk.models.api.effects.create_warp_request import CreateWarpRequest
from osbtk.models.api.effects.create_warp_stabilizer_request import CreateWarpStabilizerRequest
from osbtk.models.api.effects.create_wave_warp_request import CreateWaveWarpRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateBezierWarpOptions, CreateBulgeOptions, CreateCornerPinOptions, CreateDetailPreservingUpscaleOptions, CreateDirectionalSmearOptions, CreateDisplacementMapOptions, CreateDualLensWarpOptions, CreateDualSplitWarpOptions, CreateFlexibleBendOptions, CreateLensDistortionOptions, CreateLiquifyOptions, CreateMagnifyOptions, CreateMeshWarpOptions, CreateMirrorOptions, CreateOffsetOptions, CreateOpticsCompensationOptions, CreateOrganicDisplacementOptions, CreatePageCurlOptions, CreatePerspectivePinOptions, CreatePolarCoordinatesOptions, CreatePulsedRippleOptions, CreatePuppetOptions, CreateReshapeOptions, CreateRippleOptions, CreateRollingShutterRepairOptions, CreateScaledTilesOptions, CreateSlantOptions, CreateSmearOptions, CreateSpherizeOptions, CreateSplitWarpOptions, CreateTileGridOptions, CreateTransformOptions, CreateTurbulentDisplaceOptions, CreateTwirlLegacyOptions, CreateTwirlOptions, CreateTwoPointBendOptions, CreateWarpOptions, CreateWarpStabilizerOptions, CreateWaveWarpOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class DistortEffects(ABC):
    """The stateless osb_client `DistortEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `DistortEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> DistortEffectsAPI:
        """Returns the generated `DistortEffects` API bound to the stateless native bridge."""
        return DistortEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_bezier_warp(cls, topLeftVertex: Optional[Vector2], topLeftTangent: Optional[Vector2], topRightTangent: Optional[Vector2], rightTopVertex: Optional[Vector2], rightTopTangent: Optional[Vector2], rightBottomTangent: Optional[Vector2], bottomRightVertex: Optional[Vector2], bottomRightTangent: Optional[Vector2], bottomLeftTangent: Optional[Vector2], leftBottomVertex: Optional[Vector2], leftBottomTangent: Optional[Vector2], leftTopTangent: Optional[Vector2], quality: Optional[float]) -> Effect:
        """Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            topLeftVertex: Top Left Vertex.
            topLeftTangent: Top Left Tangent.
            topRightTangent: Top Right Tangent.
            rightTopVertex: Right Top Vertex.
            rightTopTangent: Right Top Tangent.
            rightBottomTangent: Right Bottom Tangent.
            bottomRightVertex: Bottom Right Vertex.
            bottomRightTangent: Bottom Right Tangent.
            bottomLeftTangent: Bottom Left Tangent.
            leftBottomVertex: Left Bottom Vertex.
            leftBottomTangent: Left Bottom Tangent.
            leftTopTangent: Left Top Tangent.
            quality: Quality [range 1..10].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_bezier_warp(cls, options: CreateBezierWarpOptions) -> Effect:
        """Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Bezier Warp` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_bezier_warp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBezierWarpOptions) else CreateBezierWarpOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_bezier_warp(CreateBezierWarpRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_bulge(cls, hradius: Optional[float], vradius: Optional[float], center: Optional[Vector2], height: Optional[float], taperRadius: Optional[float], antialiasing: Optional[int], pinAllEdges: Optional[bool]) -> Effect:
        """Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            hradius: Horizontal Radius [range 0..4000].
            vradius: Vertical Radius [range 0..4000].
            center: Bulge Center.
            height: Bulge Height [range -4..4].
            taperRadius: Taper Radius [range 0..100].
            antialiasing: Antialiasing (Best Qual Only) (0: Low, 1: High).
            pinAllEdges: Pin All Edges.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_bulge(cls, options: CreateBulgeOptions) -> Effect:
        """Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Bulge` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_bulge(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBulgeOptions) else CreateBulgeOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_bulge(CreateBulgeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_corner_pin(cls, ul: Optional[Vector2], ur: Optional[Vector2], ll: Optional[Vector2], lr: Optional[Vector2]) -> Effect:
        """Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            ul: Upper Left.
            ur: Upper Right.
            ll: Lower Left.
            lr: Lower Right.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_corner_pin(cls, options: CreateCornerPinOptions) -> Effect:
        """Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Corner Pin` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_corner_pin(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCornerPinOptions) else CreateCornerPinOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_corner_pin(CreateCornerPinRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_detail_preserving_upscale(cls, scale: Optional[float], reduceNoise: Optional[float], detail: Optional[float], alpha: Optional[int]) -> Effect:
        """Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            scale: Scale [range 100..1000].
            reduceNoise: Reduce Noise [range 0..100].
            detail: Detail [range 0..100].
            alpha: Alpha (0: Bilinear, 1: Bicubic).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_detail_preserving_upscale(cls, options: CreateDetailPreservingUpscaleOptions) -> Effect:
        """Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Detail-preserving Upscale` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_detail_preserving_upscale(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDetailPreservingUpscaleOptions) else CreateDetailPreservingUpscaleOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_detail_preserving_upscale(CreateDetailPreservingUpscaleRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_directional_smear(cls, from_: Optional[Vector2], to: Optional[Vector2], reach: Optional[float], radius: Optional[float], tipType: Optional[int]) -> Effect:
        """Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            from_: From.
            to: To.
            reach: Reach [range -100..100].
            radius: Radius [range 0..4000].
            tipType: Tip Type (0: Rounded, 1: Flat).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_directional_smear(cls, options: CreateDirectionalSmearOptions) -> Effect:
        """Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Directional Smear` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_directional_smear(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDirectionalSmearOptions) else CreateDirectionalSmearOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_directional_smear(CreateDirectionalSmearRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_displacement_map(cls, displacementMapLayer: Optional[int], useForHorizontal: Optional[int], maxHorizontal: Optional[float], useForVertical: Optional[int], maxVertical: Optional[float], displacementMapBehavior: Optional[int], wrapPixelsAround: Optional[bool], expandOutput: Optional[bool]) -> Effect:
        """Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            displacementMapLayer: Displacement Map Layer.
            useForHorizontal: Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
            maxHorizontal: Max Horizontal Displacement [range -32000..32000].
            useForVertical: Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
            maxVertical: Max Vertical Displacement [range -32000..32000].
            displacementMapBehavior: Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).
            wrapPixelsAround: Wrap Pixels Around.
            expandOutput: Expand Output.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_displacement_map(cls, options: CreateDisplacementMapOptions) -> Effect:
        """Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Displacement Map` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_displacement_map(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDisplacementMapOptions) else CreateDisplacementMapOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_displacement_map(CreateDisplacementMapRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_dual_lens_warp(cls, finerControls: Optional[bool], knot1: Optional[Vector2], amount1: Optional[float], knot2: Optional[Vector2], amount2: Optional[float], tileEdges: Optional[bool], antialiasing: Optional[int], falloff: Optional[float]) -> Effect:
        """Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            finerControls: Finer Controls.
            knot1: Knot 1.
            amount1: Amount 1 [range -400..100].
            knot2: Knot 2.
            amount2: Amount 2 [range -400..100].
            tileEdges: Tile Edges.
            antialiasing: Antialiasing (0: Low, 1: Medium, 2: High).
            falloff: Falloff [range 0.01..10].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_dual_lens_warp(cls, options: CreateDualLensWarpOptions) -> Effect:
        """Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Dual Lens Warp` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_dual_lens_warp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDualLensWarpOptions) else CreateDualLensWarpOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_dual_lens_warp(CreateDualLensWarpRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_dual_split_warp(cls, pointA: Optional[Vector2], pointB: Optional[Vector2], split1: Optional[float], split2: Optional[float]) -> Effect:
        """Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            pointA: Point A.
            pointB: Point B.
            split1: Split 1 [range 0..1000].
            split2: Split 2 [range 0..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_dual_split_warp(cls, options: CreateDualSplitWarpOptions) -> Effect:
        """Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Dual Split Warp` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_dual_split_warp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDualSplitWarpOptions) else CreateDualSplitWarpOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_dual_split_warp(CreateDualSplitWarpRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_flexible_bend(cls, amount: Optional[float], style: Optional[int], adjustToDistance: Optional[bool], top: Optional[Vector2], base: Optional[Vector2]) -> Effect:
        """Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Amount [range -200..200].
            style: Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer).
            adjustToDistance: Adjust To Distance.
            top: Top.
            base: Base.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_flexible_bend(cls, options: CreateFlexibleBendOptions) -> Effect:
        """Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Flexible Bend` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_flexible_bend(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFlexibleBendOptions) else CreateFlexibleBendOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_flexible_bend(CreateFlexibleBendRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_lens_distortion(cls, center: Optional[Vector2], size: Optional[float], convergence: Optional[float]) -> Effect:
        """Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            center: Center.
            size: Size [range 0..400].
            convergence: Convergence [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_lens_distortion(cls, options: CreateLensDistortionOptions) -> Effect:
        """Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Lens Distortion` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_lens_distortion(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLensDistortionOptions) else CreateLensDistortionOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_lens_distortion(CreateLensDistortionRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_liquify(cls, tool: Optional[int], brushSize: Optional[float], brushPressure: Optional[float], freezeAreaMask: Optional[float], turbulentJitter: Optional[float], reconstructionMode: Optional[int], viewFreezeAreaMask: Optional[bool], viewMesh: Optional[bool], meshSize: Optional[int], meshColor: Optional[Color4], distortionMeshOffset: Optional[Vector2], distortionPercentage: Optional[float], distortionDisplayQuality: Optional[int]) -> Effect:
        """Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            tool: Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw).
            brushSize: Brush Size [range 1..600].
            brushPressure: Brush Pressure [range 1..100].
            freezeAreaMask: Freeze Area Mask.
            turbulentJitter: Turbulent Jitter [range 1..100].
            reconstructionMode: Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).
            viewFreezeAreaMask: View Freeze Area Mask.
            viewMesh: View Mesh.
            meshSize: Mesh Size (0: Small, 1: Medium, 2: Large).
            meshColor: Mesh Color.
            distortionMeshOffset: Distortion Mesh Offset.
            distortionPercentage: Distortion Percentage [range 0..200].
            distortionDisplayQuality: Distortion Display Quality (0: Draft, 1: Smooth).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_liquify(cls, options: CreateLiquifyOptions) -> Effect:
        """Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Liquify` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_liquify(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLiquifyOptions) else CreateLiquifyOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_liquify(CreateLiquifyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_magnify(cls, shape: Optional[int], center: Optional[Vector2], magnification: Optional[float], link: Optional[int], size: Optional[float], feather: Optional[float], opacity: Optional[float], scaling: Optional[int], blendingMode: Optional[int], resizeLayer: Optional[bool]) -> Effect:
        """Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            shape: Shape (0: Circle, 1: Square).
            center: Center.
            magnification: Magnification [range 1..10000].
            link: Link (0: None, 1: Size To Magnification, 2: Size & Feather To Magnification).
            size: Size [range 0..4000].
            feather: Feather [range 0..4000].
            opacity: Opacity [range 0..100].
            scaling: Scaling (0: Standard, 1: Soft, 2: Scatter).
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
            resizeLayer: Resize Layer.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_magnify(cls, options: CreateMagnifyOptions) -> Effect:
        """Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Magnify` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_magnify(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMagnifyOptions) else CreateMagnifyOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_magnify(CreateMagnifyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_mesh_warp(cls, rows: Optional[float], columns: Optional[float], quality: Optional[float]) -> Effect:
        """Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            rows: Rows [range 1..31].
            columns: Columns [range 1..31].
            quality: Quality [range 1..10].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_mesh_warp(cls, options: CreateMeshWarpOptions) -> Effect:
        """Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Mesh Warp` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_mesh_warp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMeshWarpOptions) else CreateMeshWarpOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_mesh_warp(CreateMeshWarpRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_mirror(cls, center: Optional[Vector2], angle: Optional[float]) -> Effect:
        """Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            center: Reflection Center.
            angle: Reflection Angle.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_mirror(cls, options: CreateMirrorOptions) -> Effect:
        """Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Mirror` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_mirror(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMirrorOptions) else CreateMirrorOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_mirror(CreateMirrorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_offset(cls, shift: Optional[Vector2], blend: Optional[float]) -> Effect:
        """Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            shift: Shift Center To.
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_offset(cls, options: CreateOffsetOptions) -> Effect:
        """Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Offset` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_offset(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOffsetOptions) else CreateOffsetOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_offset(CreateOffsetRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_optics_compensation(cls, fieldOfView: Optional[float], reverseLensDistortion: Optional[bool], fovOrientation: Optional[int], viewCenter: Optional[Vector2], optimalPixels: Optional[bool], resize: Optional[int]) -> Effect:
        """Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            fieldOfView: Field Of View (FOV) [range 0..180].
            reverseLensDistortion: Reverse Lens Distortion.
            fovOrientation: FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal).
            viewCenter: View Center.
            optimalPixels: Optimal Pixels (Invalidates Resize).
            resize: Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_optics_compensation(cls, options: CreateOpticsCompensationOptions) -> Effect:
        """Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Optics Compensation` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_optics_compensation(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOpticsCompensationOptions) else CreateOpticsCompensationOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_optics_compensation(CreateOpticsCompensationRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_organic_displacement(cls, blobLayer: Optional[int], property: Optional[int], softness: Optional[float], cutAway: Optional[float], using: Optional[int], lightIntensity: Optional[float], lightColor: Optional[Color4], lightType: Optional[int], lightHeight: Optional[float], lightPosition: Optional[Vector2], lightDirection: Optional[float], ambient: Optional[float], diffuse: Optional[float], specular: Optional[float], roughness: Optional[float], metal: Optional[float]) -> Effect:
        """Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            blobLayer: Blob Layer.
            property: Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
            softness: Softness [range 0..500].
            cutAway: Cut Away [range 0..100].
            using: Using (0: Effect Light, 1: AE Lights).
            lightIntensity: Light Intensity [range 0..1000].
            lightColor: Light Color.
            lightType: Light Type (0: Distant Light, 1: Point Light).
            lightHeight: Light Height [range 0..100].
            lightPosition: Light Position.
            lightDirection: Light Direction.
            ambient: Ambient [range 0..200].
            diffuse: Diffuse [range 0..200].
            specular: Specular [range 0..200].
            roughness: Roughness [range 0.001..1].
            metal: Metal [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_organic_displacement(cls, options: CreateOrganicDisplacementOptions) -> Effect:
        """Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Organic Displacement` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_organic_displacement(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOrganicDisplacementOptions) else CreateOrganicDisplacementOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_organic_displacement(CreateOrganicDisplacementRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_page_curl(cls, controls: Optional[int], foldPosition: Optional[Vector2], foldDirection: Optional[float], foldRadius: Optional[float], lightDirection: Optional[float], render: Optional[int], backPage: Optional[int], backPageOpacity: Optional[float], paperColor: Optional[Color4]) -> Effect:
        """Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            controls: Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner).
            foldPosition: Fold Position.
            foldDirection: Fold Direction.
            foldRadius: Fold Radius [range 0..1000].
            lightDirection: Light Direction.
            render: Render (0: Front & Back Page, 1: Back Page, 2: Front Page).
            backPage: Back Page.
            backPageOpacity: Back Opacity [range 0..100].
            paperColor: Paper Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_page_curl(cls, options: CreatePageCurlOptions) -> Effect:
        """Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Page Curl` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_page_curl(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePageCurlOptions) else CreatePageCurlOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_page_curl(CreatePageCurlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_perspective_pin(cls, topLeft: Optional[Vector2], topRight: Optional[Vector2], bottomLeft: Optional[Vector2], bottomRight: Optional[Vector2], perspective: Optional[float], unstretch: Optional[bool], expandTop: Optional[float], expandLeft: Optional[float], expandRight: Optional[float], expandBottom: Optional[float]) -> Effect:
        """Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            topLeft: Top Left.
            topRight: Top Right.
            bottomLeft: Bottom Left.
            bottomRight: Bottom Right.
            perspective: Perspective [range 0..100].
            unstretch: Unstretch.
            expandTop: Top [range -200..1000].
            expandLeft: Left [range -200..1000].
            expandRight: Right [range -200..1000].
            expandBottom: Bottom [range -200..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_perspective_pin(cls, options: CreatePerspectivePinOptions) -> Effect:
        """Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Perspective Pin` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_perspective_pin(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePerspectivePinOptions) else CreatePerspectivePinOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_perspective_pin(CreatePerspectivePinRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_polar_coordinates(cls, interpolation: Optional[float], conversion: Optional[int]) -> Effect:
        """Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            interpolation: Interpolation [range 0..100].
            conversion: Type of Conversion (0: Rect to Polar, 1: Polar to Rect).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_polar_coordinates(cls, options: CreatePolarCoordinatesOptions) -> Effect:
        """Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Polar Coordinates` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_polar_coordinates(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePolarCoordinatesOptions) else CreatePolarCoordinatesOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_polar_coordinates(CreatePolarCoordinatesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_pulsed_ripple(cls, center: Optional[Vector2], pulseLevel: Optional[float], timeSpan: Optional[float], amplitude: Optional[float], renderBump: Optional[bool]) -> Effect:
        """Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            center: Center.
            pulseLevel: Pulse Level (animate) [range -1000..1000].
            timeSpan: Time Span (sec) [range 0.01..100].
            amplitude: Amplitude [range -1000..1000].
            renderBump: Render Bump As Well.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_pulsed_ripple(cls, options: CreatePulsedRippleOptions) -> Effect:
        """Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Pulsed Ripple` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_pulsed_ripple(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePulsedRippleOptions) else CreatePulsedRippleOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_pulsed_ripple(CreatePulsedRippleRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_puppet(cls, refinement: Optional[float]) -> Effect:
        """Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            refinement: Mesh Rotation Refinement [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_puppet(cls, options: CreatePuppetOptions) -> Effect:
        """Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Puppet` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_puppet(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePuppetOptions) else CreatePuppetOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_puppet(CreatePuppetRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_reshape(cls, sourceMask: Optional[int], destinationMask: Optional[int], boundaryMask: Optional[int], percent: Optional[float], elasticity: Optional[int], interpolation: Optional[int]) -> Effect:
        """Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            sourceMask: Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
            destinationMask: Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
            boundaryMask: Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
            percent: Percent [range 0..100].
            elasticity: Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
            interpolation: Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_reshape(cls, options: CreateReshapeOptions) -> Effect:
        """Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Reshape` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_reshape(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateReshapeOptions) else CreateReshapeOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_reshape(CreateReshapeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ripple(cls, radius: Optional[float], center: Optional[Vector2], conversion: Optional[int], speed: Optional[float], waveWidth: Optional[float], waveHeight: Optional[float], phase: Optional[float]) -> Effect:
        """Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..100].
            center: Center of Ripple.
            conversion: Type of Conversion (0: Asymmetric, 1: Symmetric).
            speed: Wave Speed [range -15..15].
            waveWidth: Wave Width [range 1..1000].
            waveHeight: Wave Height [range 0..400].
            phase: Ripple Phase.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ripple(cls, options: CreateRippleOptions) -> Effect:
        """Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Ripple` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ripple(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRippleOptions) else CreateRippleOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_ripple(CreateRippleRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_rolling_shutter_repair(cls, rollingShutterRate: Optional[float], scanDirection: Optional[int], advancedMethod: Optional[int], advancedDetailedAnalysis: Optional[bool], advancedPixelMotionDetail: Optional[float]) -> Effect:
        """Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            rollingShutterRate: Rolling Shutter Rate [range 0..100].
            scanDirection: Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left).
            advancedMethod: Method (0: Warp, 1: Pixel Motion).
            advancedDetailedAnalysis: Detailed Analysis.
            advancedPixelMotionDetail: Pixel Motion Detail [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_rolling_shutter_repair(cls, options: CreateRollingShutterRepairOptions) -> Effect:
        """Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Rolling Shutter Repair` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_rolling_shutter_repair(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRollingShutterRepairOptions) else CreateRollingShutterRepairOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_rolling_shutter_repair(CreateRollingShutterRepairRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_scaled_tiles(cls, scale: Optional[float], center: Optional[Vector2], blendWithOriginal: Optional[float]) -> Effect:
        """Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            scale: Scale [range 1..10000].
            center: Center.
            blendWithOriginal: Blend w. Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_scaled_tiles(cls, options: CreateScaledTilesOptions) -> Effect:
        """Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Scaled Tiles` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_scaled_tiles(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateScaledTilesOptions) else CreateScaledTilesOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_scaled_tiles(CreateScaledTilesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_slant(cls, slant: Optional[float], stretching: Optional[bool], height: Optional[float], floor: Optional[Vector2], setColor: Optional[bool], color: Optional[Color4]) -> Effect:
        """Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            slant: Slant [range -1000..1000].
            stretching: Stretching.
            height: Height [range -1000..1000].
            floor: Floor.
            setColor: Set Color.
            color: Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_slant(cls, options: CreateSlantOptions) -> Effect:
        """Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Slant` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_slant(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSlantOptions) else CreateSlantOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_slant(CreateSlantRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_smear(cls, sourceMask: Optional[int], boundaryMask: Optional[int], maskOffset: Optional[Vector2], maskRotation: Optional[float], maskScale: Optional[float], percent: Optional[float], elasticity: Optional[int], interpolation: Optional[int]) -> Effect:
        """Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            sourceMask: Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
            boundaryMask: Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
            maskOffset: Mask Offset.
            maskRotation: Mask Rotation.
            maskScale: Mask Scale [range 1..1000].
            percent: Percent [range 0..100].
            elasticity: Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
            interpolation: Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_smear(cls, options: CreateSmearOptions) -> Effect:
        """Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Smear` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_smear(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSmearOptions) else CreateSmearOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_smear(CreateSmearRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_spherize(cls, radius: Optional[float], center: Optional[Vector2]) -> Effect:
        """Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..2500].
            center: Center of Sphere.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_spherize(cls, options: CreateSpherizeOptions) -> Effect:
        """Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Spherize` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_spherize(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSpherizeOptions) else CreateSpherizeOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_spherize(CreateSpherizeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_split_warp(cls, pointA: Optional[Vector2], pointB: Optional[Vector2], split: Optional[float]) -> Effect:
        """Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            pointA: Point A.
            pointB: Point B.
            split: Split [range 0..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_split_warp(cls, options: CreateSplitWarpOptions) -> Effect:
        """Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Split Warp` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_split_warp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSplitWarpOptions) else CreateSplitWarpOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_split_warp(CreateSplitWarpRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_tile_grid(cls, horizontalScale: Optional[float], verticalScale: Optional[float], tileSize: Optional[float], rotation: Optional[float], cutTiles: Optional[bool]) -> Effect:
        """Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            horizontalScale: Horizontal Scale [range 1..1000].
            verticalScale: Vertical Scale [range 1..1000].
            tileSize: Tile Size [range 0.5..100].
            rotation: Rotation.
            cutTiles: Cut Tiles.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_tile_grid(cls, options: CreateTileGridOptions) -> Effect:
        """Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Tile Grid` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_tile_grid(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTileGridOptions) else CreateTileGridOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_tile_grid(CreateTileGridRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_transform(cls, anchor: Optional[Vector2], position: Optional[Vector2], uniform: Optional[bool], scaleHeight: Optional[float], scaleWidth: Optional[float], skew: Optional[float], skewAxis: Optional[float], rotation: Optional[float], opacity: Optional[float], useCompositionShutterAngle: Optional[bool], shutterAngle: Optional[float], sampling: Optional[int]) -> Effect:
        """Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            anchor: Anchor Point.
            position: Position.
            uniform: Uniform Scale.
            scaleHeight: Scale Height [range -30000..30000].
            scaleWidth: Scale Width [range -30000..30000].
            skew: Skew [range -70..70].
            skewAxis: Skew Axis.
            rotation: Rotation.
            opacity: Opacity [range 0..100].
            useCompositionShutterAngle: Use Composition's Shutter Angle.
            shutterAngle: Shutter Angle [range 0..720].
            sampling: Sampling (0: Bilinear, 1: Bicubic).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_transform(cls, options: CreateTransformOptions) -> Effect:
        """Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Transform` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_transform(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTransformOptions) else CreateTransformOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_transform(CreateTransformRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_turbulent_displace(cls, displacement: Optional[int], amount: Optional[float], size: Optional[float], offset: Optional[Vector2], complexity: Optional[float], evolution: Optional[float], evolutionOptionsCycleEvolution: Optional[bool], evolutionOptionsCycle: Optional[float], evolutionOptionsRandomSeed: Optional[float], pinning: Optional[int], resizeLayer: Optional[bool], antialiasing: Optional[int]) -> Effect:
        """Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            displacement: Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).
            amount: Amount [range -10000..10000].
            size: Size [range 2..4000].
            offset: Offset (Turbulence).
            complexity: Complexity [range 1..10].
            evolution: Evolution.
            evolutionOptionsCycleEvolution: Cycle Evolution.
            evolutionOptionsCycle: Cycle (in Revolutions) [range 1..1000].
            evolutionOptionsRandomSeed: Random Seed [range 0..100000].
            pinning: Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked).
            resizeLayer: Resize Layer.
            antialiasing: Antialiasing for Best Quality (0: Low, 1: High).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_turbulent_displace(cls, options: CreateTurbulentDisplaceOptions) -> Effect:
        """Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Turbulent Displace` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_turbulent_displace(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTurbulentDisplaceOptions) else CreateTurbulentDisplaceOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_turbulent_displace(CreateTurbulentDisplaceRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_twirl(cls, angle: Optional[float], radius: Optional[float], center: Optional[Vector2]) -> Effect:
        """Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            angle: Angle.
            radius: Twirl Radius [range 0..100].
            center: Twirl Center.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_twirl(cls, options: CreateTwirlOptions) -> Effect:
        """Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Twirl` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_twirl(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTwirlOptions) else CreateTwirlOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_twirl(CreateTwirlRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_twirl_legacy(cls, angle: Optional[float], radius: Optional[float], center: Optional[Vector2]) -> Effect:
        """Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            angle: Angle.
            radius: Twirl Radius [range 0..100].
            center: Twirl Center.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_twirl_legacy(cls, options: CreateTwirlLegacyOptions) -> Effect:
        """Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Twirl (Legacy)` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_twirl_legacy(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTwirlLegacyOptions) else CreateTwirlLegacyOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_twirl_legacy(CreateTwirlLegacyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_two_point_bend(cls, bend: Optional[float], start: Optional[Vector2], end: Optional[Vector2], renderPrestart: Optional[int], distort: Optional[int]) -> Effect:
        """Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            bend: Bend.
            start: Start.
            end: End.
            renderPrestart: Render Prestart (0: None, 1: Static).
            distort: Distort (0: Normal, 1: Preserve Length).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_two_point_bend(cls, options: CreateTwoPointBendOptions) -> Effect:
        """Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Two-Point Bend` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_two_point_bend(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTwoPointBendOptions) else CreateTwoPointBendOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_two_point_bend(CreateTwoPointBendRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_warp(cls, warpStyle: Optional[int], warpAxis: Optional[int], bend: Optional[float], horizontalDistortion: Optional[float], verticalDistortion: Optional[float]) -> Effect:
        """Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            warpStyle: Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist).
            warpAxis: Warp Axis (0: Horizontal, 1: Vertical).
            bend: Bend [range -100..100].
            horizontalDistortion: Horizontal Distortion [range -100..100].
            verticalDistortion: Vertical Distortion [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_warp(cls, options: CreateWarpOptions) -> Effect:
        """Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Warp` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_warp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateWarpOptions) else CreateWarpOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_warp(CreateWarpRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_warp_stabilizer(cls, stabilizationResult: Optional[int], stabilizationSmoothness: Optional[float], stabilizationMethod: Optional[int], stabilizationPreserveScale: Optional[bool], bordersFraming: Optional[int], bordersAutoScaleMaximumScale: Optional[float], bordersAutoScaleActionSafeMargin: Optional[float], bordersAdditionalScale: Optional[float], advancedDetailedAnalysis: Optional[bool], advancedFastAnalysis: Optional[bool], advancedRollingShutterRipple: Optional[int], advancedCropLessSmoothMore: Optional[float], advancedSynthesizeInputRange: Optional[float], advancedSynthesizeEdgeFeather: Optional[float], advancedEdgeCroppingLeft: Optional[float], advancedEdgeCroppingTop: Optional[float], advancedEdgeCroppingRight: Optional[float], advancedEdgeCroppingBottom: Optional[float], advancedObjective: Optional[int], advancedTargetLayer: Optional[int], advancedHideWarningBanner: Optional[bool], advancedShowTrackPoints: Optional[bool], advancedTrackPointSize: Optional[float], advancedAutoDeletePoints: Optional[bool]) -> Effect:
        """Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            stabilizationResult: Result (0: Smooth Motion, 1: No Motion).
            stabilizationSmoothness: Smoothness [range 0..1000].
            stabilizationMethod: Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).
            stabilizationPreserveScale: Preserve Scale.
            bordersFraming: Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges).
            bordersAutoScaleMaximumScale: Maximum Scale [range 100..1000].
            bordersAutoScaleActionSafeMargin: Action-safe Margin [range 0..45].
            bordersAdditionalScale: Additional Scale [range 1..1000].
            advancedDetailedAnalysis: Detailed Analysis.
            advancedFastAnalysis: Fast Analysis.
            advancedRollingShutterRipple: Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).
            advancedCropLessSmoothMore: Crop Less <-> Smooth More [range 0..100].
            advancedSynthesizeInputRange: Synthesis Input Range (seconds) [range 0..10].
            advancedSynthesizeEdgeFeather: Synthesis Edge Feather [range 0..100].
            advancedEdgeCroppingLeft: Left [range 0..1000].
            advancedEdgeCroppingTop: Top [range 0..1000].
            advancedEdgeCroppingRight: Right [range 0..1000].
            advancedEdgeCroppingBottom: Bottom [range 0..1000].
            advancedObjective: Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).
            advancedTargetLayer: Target Layer.
            advancedHideWarningBanner: Hide Warning Banner.
            advancedShowTrackPoints: Show Track Points.
            advancedTrackPointSize: Track Point Size [range 0..1000].
            advancedAutoDeletePoints: Auto-delete Points Across Time.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_warp_stabilizer(cls, options: CreateWarpStabilizerOptions) -> Effect:
        """Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Warp Stabilizer` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_warp_stabilizer(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateWarpStabilizerOptions) else CreateWarpStabilizerOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_warp_stabilizer(CreateWarpStabilizerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_wave_warp(cls, waveType: Optional[int], height: Optional[float], width: Optional[float], direction: Optional[float], speed: Optional[float], pinning: Optional[int], phase: Optional[float], antialiasing: Optional[int]) -> Effect:
        """Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            waveType: Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).
            height: Wave Height [range -1000..1000].
            width: Wave Width [range 1..10000].
            direction: Direction.
            speed: Wave Speed [range -100..100].
            pinning: Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges).
            phase: Phase.
            antialiasing: Antialiasing (Best Quality) (0: Low, 1: High).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_wave_warp(cls, options: CreateWaveWarpOptions) -> Effect:
        """Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Wave Warp` Distort effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_wave_warp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateWaveWarpOptions) else CreateWaveWarpOptions(*args, **kwargs)
        return DistortEffectsAPI(cls._configuration()).create_wave_warp(CreateWaveWarpRequest(**to_kwargs(options)))
