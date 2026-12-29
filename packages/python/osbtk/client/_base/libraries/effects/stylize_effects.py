from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.stylize_effects_api import StylizeEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_block_reveal_request import CreateBlockRevealRequest
from osbtk.models.api.effects.create_brush_strokes_request import CreateBrushStrokesRequest
from osbtk.models.api.effects.create_cartoon_request import CreateCartoonRequest
from osbtk.models.api.effects.create_channel_threshold_request import CreateChannelThresholdRequest
from osbtk.models.api.effects.create_color_emboss_request import CreateColorEmbossRequest
from osbtk.models.api.effects.create_edge_tile_repeat_request import CreateEdgeTileRepeatRequest
from osbtk.models.api.effects.create_emboss_request import CreateEmbossRequest
from osbtk.models.api.effects.create_film_burn_request import CreateFilmBurnRequest
from osbtk.models.api.effects.create_find_edges_request import CreateFindEdgesRequest
from osbtk.models.api.effects.create_glass_relief_request import CreateGlassReliefRequest
from osbtk.models.api.effects.create_glow_request import CreateGlowRequest
from osbtk.models.api.effects.create_hexagonal_tiles_request import CreateHexagonalTilesRequest
from osbtk.models.api.effects.create_kaleidoscope_request import CreateKaleidoscopeRequest
from osbtk.models.api.effects.create_mosaic_request import CreateMosaicRequest
from osbtk.models.api.effects.create_motion_tile_request import CreateMotionTileRequest
from osbtk.models.api.effects.create_palette_map_request import CreatePaletteMapRequest
from osbtk.models.api.effects.create_plastic_shading_request import CreatePlasticShadingRequest
from osbtk.models.api.effects.create_posterize_request import CreatePosterizeRequest
from osbtk.models.api.effects.create_rgb_threshold_request import CreateRGBThresholdRequest
from osbtk.models.api.effects.create_roughen_edges_request import CreateRoughenEdgesRequest
from osbtk.models.api.effects.create_scatter_request import CreateScatterRequest
from osbtk.models.api.effects.create_strobe_light_request import CreateStrobeLightRequest
from osbtk.models.api.effects.create_texturize_request import CreateTexturizeRequest
from osbtk.models.api.effects.create_threshold_request import CreateThresholdRequest
from osbtk.models.api.effects.create_vignette_request import CreateVignetteRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateBlockRevealOptions, CreateBrushStrokesOptions, CreateCartoonOptions, CreateChannelThresholdOptions, CreateColorEmbossOptions, CreateEdgeTileRepeatOptions, CreateEmbossOptions, CreateFilmBurnOptions, CreateFindEdgesOptions, CreateGlassReliefOptions, CreateGlowOptions, CreateHexagonalTilesOptions, CreateKaleidoscopeOptions, CreateMosaicOptions, CreateMotionTileOptions, CreatePaletteMapOptions, CreatePlasticShadingOptions, CreatePosterizeOptions, CreateRGBThresholdOptions, CreateRoughenEdgesOptions, CreateScatterOptions, CreateStrobeLightOptions, CreateTexturizeOptions, CreateThresholdOptions, CreateVignetteOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class StylizeEffects(ABC):
    """The stateless osb_client `StylizeEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `StylizeEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> StylizeEffectsAPI:
        """Returns the generated `StylizeEffects` API bound to the stateless native bridge."""
        return StylizeEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_block_reveal(cls, completion: Optional[float], scans: Optional[float], scanlines: Optional[bool], smoothing: Optional[bool], startCleared: Optional[bool], bilinear: Optional[bool]) -> Effect:
        """Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            completion: Completion [range 0..100].
            scans: Scans [range 1..32].
            scanlines: Scanlines.
            smoothing: Smoothing.
            startCleared: Start Cleared.
            bilinear: Bilinear.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_block_reveal(cls, options: CreateBlockRevealOptions) -> Effect:
        """Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Block Reveal` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_block_reveal(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBlockRevealOptions) else CreateBlockRevealOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_block_reveal(CreateBlockRevealRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_brush_strokes(cls, strokeAngle: Optional[float], brushSize: Optional[float], strokeLength: Optional[float], strokeDensity: Optional[float], strokeRandomness: Optional[float], paintSurface: Optional[int], blendWithOriginal: Optional[float]) -> Effect:
        """Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            strokeAngle: Stroke Angle.
            brushSize: Brush Size [range 0..5].
            strokeLength: Stroke Length [range 0..40].
            strokeDensity: Stroke Density [range 0..2].
            strokeRandomness: Stroke Randomness [range 0..2].
            paintSurface: Paint Surface (0: Paint On Original Image, 1: Paint On Transparent, 2: Paint On White, 3: Paint On Black).
            blendWithOriginal: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_brush_strokes(cls, options: CreateBrushStrokesOptions) -> Effect:
        """Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Brush Strokes` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_brush_strokes(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBrushStrokesOptions) else CreateBrushStrokesOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_brush_strokes(CreateBrushStrokesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_cartoon(cls, render: Optional[int], detailRadius: Optional[float], detailThreshold: Optional[float], fillShadingSteps: Optional[float], fillShadingSmoothness: Optional[float], edgeEdgeThreshold: Optional[float], edgeEdgeWidth: Optional[float], edgeEdgeSoftness: Optional[float], edgeEdgeOpacity: Optional[float], advancedEdgeEnhancement: Optional[float], advancedEdgeBlackLevel: Optional[float], advancedEdgeContrast: Optional[float]) -> Effect:
        """Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            render: Render (0: Fill, 1: Edges, 2: Fill & Edges).
            detailRadius: Detail Radius [range 0..50].
            detailThreshold: Detail Threshold [range 0..100].
            fillShadingSteps: Shading Steps [range 1..64].
            fillShadingSmoothness: Shading Smoothness [range 0..100].
            edgeEdgeThreshold: Threshold [range 0..5].
            edgeEdgeWidth: Width [range 0..10].
            edgeEdgeSoftness: Softness [range 0..100].
            edgeEdgeOpacity: Opacity [range 0..100].
            advancedEdgeEnhancement: Edge Enhancement [range -100..100].
            advancedEdgeBlackLevel: Edge Black Level [range 0..100].
            advancedEdgeContrast: Edge Contrast [range 0..1].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_cartoon(cls, options: CreateCartoonOptions) -> Effect:
        """Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Cartoon` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_cartoon(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCartoonOptions) else CreateCartoonOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_cartoon(CreateCartoonRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_channel_threshold(cls, threshold: Optional[float], channel: Optional[int], invert: Optional[bool], blend: Optional[float]) -> Effect:
        """Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            threshold: Threshold [range 0..255].
            channel: Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha).
            invert: Invert.
            blend: Blend w. Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_channel_threshold(cls, options: CreateChannelThresholdOptions) -> Effect:
        """Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Channel Threshold` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_channel_threshold(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateChannelThresholdOptions) else CreateChannelThresholdOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_channel_threshold(CreateChannelThresholdRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_emboss(cls, direction: Optional[float], relief: Optional[float], contrast: Optional[float], blend: Optional[float]) -> Effect:
        """Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            direction: Direction.
            relief: Relief [range 0..10].
            contrast: Contrast [range 0..500].
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_emboss(cls, options: CreateColorEmbossOptions) -> Effect:
        """Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Emboss` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_emboss(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorEmbossOptions) else CreateColorEmbossOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_color_emboss(CreateColorEmbossRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_edge_tile_repeat(cls, expandRight: Optional[float], expandLeft: Optional[float], expandDown: Optional[float], expandUp: Optional[float], tiling: Optional[int], blendBorders: Optional[float]) -> Effect:
        """Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            expandRight: Expand Right [range 0..4000].
            expandLeft: Expand Left [range 0..4000].
            expandDown: Expand Down [range 0..4000].
            expandUp: Expand Up [range 0..4000].
            tiling: Tiling (0: Repeat, 1: Unfold, 2: Checker Flip H, 3: Checker Flip V, 4: Checker Flip).
            blendBorders: Blend Borders [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_edge_tile_repeat(cls, options: CreateEdgeTileRepeatOptions) -> Effect:
        """Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Edge Tile Repeat` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_edge_tile_repeat(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateEdgeTileRepeatOptions) else CreateEdgeTileRepeatOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_edge_tile_repeat(CreateEdgeTileRepeatRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_emboss(cls, direction: Optional[float], relief: Optional[float], contrast: Optional[float], blend: Optional[float]) -> Effect:
        """Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            direction: Direction.
            relief: Relief [range 0..10].
            contrast: Contrast [range 0..500].
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_emboss(cls, options: CreateEmbossOptions) -> Effect:
        """Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Emboss` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_emboss(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateEmbossOptions) else CreateEmbossOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_emboss(CreateEmbossRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_film_burn(cls, burn: Optional[float], center: Optional[Vector2], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            burn: Burn [range 0..100].
            center: Center.
            randomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_film_burn(cls, options: CreateFilmBurnOptions) -> Effect:
        """Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Film Burn` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_film_burn(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFilmBurnOptions) else CreateFilmBurnOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_film_burn(CreateFilmBurnRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_find_edges(cls, invert: Optional[bool], blend: Optional[float]) -> Effect:
        """Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            invert: Invert.
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_find_edges(cls, options: CreateFindEdgesOptions) -> Effect:
        """Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Find Edges` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_find_edges(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFindEdgesOptions) else CreateFindEdgesOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_find_edges(CreateFindEdgesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_glass_relief(cls, bumpMap: Optional[int], property: Optional[int], softness: Optional[float], height: Optional[float], displacement: Optional[float], using: Optional[int], lightIntensity: Optional[float], lightColor: Optional[Color4], lightType: Optional[int], lightHeight: Optional[float], lightPosition: Optional[Vector2], lightDirection: Optional[float], ambient: Optional[float], diffuse: Optional[float], specular: Optional[float], roughness: Optional[float], metal: Optional[float]) -> Effect:
        """Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            bumpMap: Bump Map.
            property: Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
            softness: Softness [range 0..200].
            height: Height [range -100..100].
            displacement: Displacement [range -500..500].
            using: Using (0: Effect Light, 1: AE Lights).
            lightIntensity: Light Intensity [range 0..400].
            lightColor: Light Color.
            lightType: Light Type (0: Distant Light, 1: Point Light).
            lightHeight: Light Height [range -100..100].
            lightPosition: Light Position.
            lightDirection: Light Direction.
            ambient: Ambient [range 0..200].
            diffuse: Diffuse [range 0..200].
            specular: Specular [range 0..200].
            roughness: Roughness [range 0.001..0.5].
            metal: Metal [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_glass_relief(cls, options: CreateGlassReliefOptions) -> Effect:
        """Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Glass Relief` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_glass_relief(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGlassReliefOptions) else CreateGlassReliefOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_glass_relief(CreateGlassReliefRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_glow(cls, based: Optional[int], threshold: Optional[float], radius: Optional[float], intensity: Optional[float], operation: Optional[int], glowOperation: Optional[int], colors: Optional[int], colorLooping: Optional[int], colorLoops: Optional[float], colorPhase: Optional[float], abMidpoint: Optional[float], colorA: Optional[Color4], colorB: Optional[Color4], glowDimensions: Optional[int]) -> Effect:
        """Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            based: Glow Based On (0: Alpha Channel, 1: Color Channels).
            threshold: Glow Threshold [range 0..100].
            radius: Glow Radius [range 0..1000].
            intensity: Glow Intensity [range 0..255].
            operation: Composite Original (0: On Top, 1: Behind, 2: None).
            glowOperation: Glow Operation (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Color Dodge, 8: Color Burn, 9: Darken, 10: Lighten, 11: Difference, 12: Exclusion, 13: Hue, 14: Saturation, 15: Color, 16: Luminosity).
            colors: Glow Colors (0: Original Colors, 1: A & B Colors, 2: Arbitrary Map).
            colorLooping: Color Looping (0: Sawtooth A>B, 1: Sawtooth B>A, 2: Triangle A>B>A, 3: Triangle B>A>B).
            colorLoops: Color Loops [range 1..127].
            colorPhase: Color Phase.
            abMidpoint: A & B Midpoint [range 0..100].
            colorA: Color A.
            colorB: Color B.
            glowDimensions: Glow Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_glow(cls, options: CreateGlowOptions) -> Effect:
        """Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Glow` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_glow(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGlowOptions) else CreateGlowOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_glow(CreateGlowRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_hexagonal_tiles(cls, render: Optional[int], radius: Optional[float], center: Optional[Vector2], lockCenterTile: Optional[bool], rotate: Optional[float], smearing: Optional[float]) -> Effect:
        """Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            render: Render (0: Normal, 1: Mirrored, 2: Rotated).
            radius: Radius [range 1..4000].
            center: Center.
            lockCenterTile: Lock Center Tile.
            rotate: Rotate.
            smearing: Smearing [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_hexagonal_tiles(cls, options: CreateHexagonalTilesOptions) -> Effect:
        """Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Hexagonal Tiles` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_hexagonal_tiles(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateHexagonalTilesOptions) else CreateHexagonalTilesOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_hexagonal_tiles(CreateHexagonalTilesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_kaleidoscope(cls, center: Optional[Vector2], size: Optional[float], mirroring: Optional[int], rotation: Optional[float], floatingCenter: Optional[bool]) -> Effect:
        """Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            center: Center.
            size: Size [range 1..1000].
            mirroring: Mirroring (0: Flower, 1: Starlish, 2: Unfold, 3: Wheel, 4: Triangles).
            rotation: Rotation.
            floatingCenter: Floating Center.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_kaleidoscope(cls, options: CreateKaleidoscopeOptions) -> Effect:
        """Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Kaleidoscope` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_kaleidoscope(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateKaleidoscopeOptions) else CreateKaleidoscopeOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_kaleidoscope(CreateKaleidoscopeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_mosaic(cls, horizontal: Optional[float], vertical: Optional[float], sharpColors: Optional[bool]) -> Effect:
        """Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            horizontal: Horizontal Blocks [range 1..4000].
            vertical: Vertical Blocks [range 1..4000].
            sharpColors: Sharp Colors.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_mosaic(cls, options: CreateMosaicOptions) -> Effect:
        """Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Mosaic` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_mosaic(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMosaicOptions) else CreateMosaicOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_mosaic(CreateMosaicRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_motion_tile(cls, tileCenter: Optional[Vector2], tileWidth: Optional[float], tileHeight: Optional[float], outputWidth: Optional[float], outputHeight: Optional[float], mirrorEdges: Optional[bool], phase: Optional[float], horizontalPhaseShift: Optional[bool]) -> Effect:
        """Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            tileCenter: Tile Center.
            tileWidth: Tile Width [range 1..1000].
            tileHeight: Tile Height [range 1..1000].
            outputWidth: Output Width [range 1..1000].
            outputHeight: Output Height [range 1..1000].
            mirrorEdges: Mirror Edges.
            phase: Phase.
            horizontalPhaseShift: Horizontal Phase Shift.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_motion_tile(cls, options: CreateMotionTileOptions) -> Effect:
        """Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Motion Tile` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_motion_tile(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMotionTileOptions) else CreateMotionTileOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_motion_tile(CreateMotionTileRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_palette_map(cls, flowLayer: Optional[int], property: Optional[int], smoothness: Optional[float], sampleA: Optional[Vector2], sampleB: Optional[Vector2], phase: Optional[float], colorLoop: Optional[int]) -> Effect:
        """Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            flowLayer: Flow Layer.
            property: Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Hue, 7: Saturation).
            smoothness: Smoothness [range 0..200].
            sampleA: Sample A.
            sampleB: Sample B.
            phase: Phase.
            colorLoop: Color Loop (0: 1x, 1: 2x, 2: 3x, 3: 4x).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_palette_map(cls, options: CreatePaletteMapOptions) -> Effect:
        """Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Palette Map` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_palette_map(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePaletteMapOptions) else CreatePaletteMapOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_palette_map(CreatePaletteMapRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_plastic_shading(cls, bumpLayer: Optional[int], property: Optional[int], softness: Optional[float], height: Optional[float], cutMin: Optional[float], cutMax: Optional[float], using: Optional[int], lightIntensity: Optional[float], lightColor: Optional[Color4], lightType: Optional[int], lightHeight: Optional[float], lightPosition: Optional[Vector2], lightDirection: Optional[float], ambientLightColor: Optional[Color4], ambient: Optional[float], diffuse: Optional[float], dust: Optional[float], specular: Optional[float], roughness: Optional[float], metal: Optional[float]) -> Effect:
        """Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            bumpLayer: Bump Layer.
            property: Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
            softness: Softness [range 0..200].
            height: Height [range -100..100].
            cutMin: Cut Min [range 0..100].
            cutMax: Cut Max [range 0..100].
            using: Using (0: Effect Light, 1: AE Lights).
            lightIntensity: Light Intensity [range 0..400].
            lightColor: Light Color.
            lightType: Light Type (0: Distant Light, 1: Point Light).
            lightHeight: Light Height [range -100..100].
            lightPosition: Light Position.
            lightDirection: Light Direction.
            ambientLightColor: Ambient Light Color.
            ambient: Ambient [range 0..200].
            diffuse: Diffuse [range 0..200].
            dust: Dust [range 0..100].
            specular: Specular [range 0..200].
            roughness: Roughness [range 0.001..0.5].
            metal: Metal [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_plastic_shading(cls, options: CreatePlasticShadingOptions) -> Effect:
        """Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Plastic Shading` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_plastic_shading(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePlasticShadingOptions) else CreatePlasticShadingOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_plastic_shading(CreatePlasticShadingRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_posterize(cls, level: Optional[float]) -> Effect:
        """Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            level: Level [range 2..255].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_posterize(cls, options: CreatePosterizeOptions) -> Effect:
        """Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Posterize` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_posterize(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePosterizeOptions) else CreatePosterizeOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_posterize(CreatePosterizeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_rgb_threshold(cls, redThreshold: Optional[float], greenThreshold: Optional[float], blueThreshold: Optional[float], invertRed: Optional[bool], invertGreen: Optional[bool], invertBlue: Optional[bool], blend: Optional[float]) -> Effect:
        """Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            redThreshold: Red Threshold [range 0..255].
            greenThreshold: Green Threshold [range 0..255].
            blueThreshold: Blue Threshold [range 0..255].
            invertRed: Invert Red Channel.
            invertGreen: Invert Green Channel.
            invertBlue: Invert Blue Channel.
            blend: Blend w. Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_rgb_threshold(cls, options: CreateRGBThresholdOptions) -> Effect:
        """Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `RGB Threshold` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_rgb_threshold(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRGBThresholdOptions) else CreateRGBThresholdOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_rgb_threshold(CreateRGBThresholdRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_roughen_edges(cls, edgeType: Optional[int], edgeColor: Optional[Color4], border: Optional[float], edgeSharpness: Optional[float], fractalInfluence: Optional[float], scale: Optional[float], stretch: Optional[float], offset: Optional[Vector2], complexity: Optional[float], evolution: Optional[float], evolutionOptionsCycleEvolution: Optional[bool], evolutionOptionsCycle: Optional[float], evolutionOptionsRandomSeed: Optional[float]) -> Effect:
        """Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            edgeType: Edge Type (0: Roughen, 1: Roughen Color, 2: Cut, 3: Spiky, 4: Rusty, 5: Rusty Color, 6: Photocopy, 7: Photocopy Color).
            edgeColor: Edge Color.
            border: Border [range 0..500].
            edgeSharpness: Edge Sharpness [range 0..10].
            fractalInfluence: Fractal Influence [range 0..1].
            scale: Scale [range 10..1000].
            stretch: Stretch Width or Height [range -10..10].
            offset: Offset (Turbulence).
            complexity: Complexity [range 1..10].
            evolution: Evolution.
            evolutionOptionsCycleEvolution: Cycle Evolution.
            evolutionOptionsCycle: Cycle (in Revolutions) [range 1..1000].
            evolutionOptionsRandomSeed: Random Seed [range 0..10000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_roughen_edges(cls, options: CreateRoughenEdgesOptions) -> Effect:
        """Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Roughen Edges` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_roughen_edges(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRoughenEdgesOptions) else CreateRoughenEdgesOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_roughen_edges(CreateRoughenEdgesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_scatter(cls, amount: Optional[float], grain: Optional[int], randomizeEveryFrame: Optional[bool]) -> Effect:
        """Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Scatter Amount [range 0..1000].
            grain: Grain (0: Both, 1: Horizontal, 2: Vertical).
            randomizeEveryFrame: Scatter Randomness.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_scatter(cls, options: CreateScatterOptions) -> Effect:
        """Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Scatter` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_scatter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateScatterOptions) else CreateScatterOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_scatter(CreateScatterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_strobe_light(cls, strobeColor: Optional[Color4], blendWithOriginal: Optional[float], strobeDuration: Optional[float], strobePeriod: Optional[float], randomStrobeProbability: Optional[float], strobe: Optional[int], strobeOperator: Optional[int], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            strobeColor: Strobe Color.
            blendWithOriginal: Blend With Original [range 0..100].
            strobeDuration: Strobe Duration (secs) [range 0..30].
            strobePeriod: Strobe Period (secs) [range 0..30].
            randomStrobeProbability: Random Strobe Probability [range 0..100].
            strobe: Strobe (0: Operates On Color Only, 1: Makes Layer Transparent).
            strobeOperator: Strobe Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: Screen, 6: Lighten, 7: Darken).
            randomSeed: Random Seed [range 0..100000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_strobe_light(cls, options: CreateStrobeLightOptions) -> Effect:
        """Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Strobe Light` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_strobe_light(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateStrobeLightOptions) else CreateStrobeLightOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_strobe_light(CreateStrobeLightRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_texturize(cls, textureLayer: Optional[int], lightDirection: Optional[float], textureContrast: Optional[float], texturePlacement: Optional[int]) -> Effect:
        """Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            textureLayer: Texture Layer.
            lightDirection: Light Direction.
            textureContrast: Texture Contrast [range 0..2].
            texturePlacement: Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_texturize(cls, options: CreateTexturizeOptions) -> Effect:
        """Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Texturize` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_texturize(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTexturizeOptions) else CreateTexturizeOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_texturize(CreateTexturizeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_threshold(cls, level: Optional[float]) -> Effect:
        """Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            level: Level [range 0..255].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_threshold(cls, options: CreateThresholdOptions) -> Effect:
        """Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Threshold` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_threshold(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateThresholdOptions) else CreateThresholdOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_threshold(CreateThresholdRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vignette(cls, amount: Optional[float], angleOfView: Optional[float], center: Optional[Vector2], pinHighlights: Optional[float]) -> Effect:
        """Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Amount [range -100..100].
            angleOfView: Angle of View [range 0..179].
            center: Center.
            pinHighlights: Pin Highlights [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vignette(cls, options: CreateVignetteOptions) -> Effect:
        """Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Vignette` Stylize effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vignette(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVignetteOptions) else CreateVignetteOptions(*args, **kwargs)
        return StylizeEffectsAPI(cls._configuration()).create_vignette(CreateVignetteRequest(**to_kwargs(options)))
