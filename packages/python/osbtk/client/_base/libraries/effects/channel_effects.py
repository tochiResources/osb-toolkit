from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.channel_effects_api import ChannelEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_arithmetic_request import CreateArithmeticRequest
from osbtk.models.api.effects.create_blend_request import CreateBlendRequest
from osbtk.models.api.effects.create_calculations_request import CreateCalculationsRequest
from osbtk.models.api.effects.create_channel_combiner_request import CreateChannelCombinerRequest
from osbtk.models.api.effects.create_compound_arithmetic_request import CreateCompoundArithmeticRequest
from osbtk.models.api.effects.create_invert_request import CreateInvertRequest
from osbtk.models.api.effects.create_minimax_request import CreateMinimaxRequest
from osbtk.models.api.effects.create_remove_color_matting_request import CreateRemoveColorMattingRequest
from osbtk.models.api.effects.create_set_channels_request import CreateSetChannelsRequest
from osbtk.models.api.effects.create_set_matte_request import CreateSetMatteRequest
from osbtk.models.api.effects.create_shift_channels_request import CreateShiftChannelsRequest
from osbtk.models.api.effects.create_solid_composite_request import CreateSolidCompositeRequest
from osbtk.models.api.effects.create_source_composite_request import CreateSourceCompositeRequest
from osbtk.models.effects.effect import Effect
from osbtk.client.options import CreateArithmeticOptions, CreateBlendOptions, CreateCalculationsOptions, CreateChannelCombinerOptions, CreateCompoundArithmeticOptions, CreateInvertOptions, CreateMinimaxOptions, CreateRemoveColorMattingOptions, CreateSetChannelsOptions, CreateSetMatteOptions, CreateShiftChannelsOptions, CreateSolidCompositeOptions, CreateSourceCompositeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ChannelEffects(ABC):
    """The stateless osb_client `ChannelEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ChannelEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ChannelEffectsAPI:
        """Returns the generated `ChannelEffects` API bound to the stateless native bridge."""
        return ChannelEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_arithmetic(cls, operator: Optional[int], redValue: Optional[float], greenValue: Optional[float], blueValue: Optional[float], clip: Optional[bool]) -> Effect:
        """Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            operator: Operator (0: And, 1: Or, 2: Xor, 3: Add, 4: Subtract, 5: Difference, 6: Min, 7: Max, 8: Block Above, 9: Block Below, 10: Slice, 11: Multiply, 12: Screen).
            redValue: Red Value [range 0..255].
            greenValue: Green Value [range 0..255].
            blueValue: Blue Value [range 0..255].
            clip: Clip Result Values.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_arithmetic(cls, options: CreateArithmeticOptions) -> Effect:
        """Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Arithmetic` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_arithmetic(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateArithmeticOptions) else CreateArithmeticOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_arithmetic(CreateArithmeticRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_blend(cls, blendWithLayer: Optional[int], mode: Optional[int], blendWithOriginal: Optional[float], ifLayerSizesDiffer: Optional[int]) -> Effect:
        """Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            blendWithLayer: Blend With Layer.
            mode: Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only).
            blendWithOriginal: Blend With Original [range 0..100].
            ifLayerSizesDiffer: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_blend(cls, options: CreateBlendOptions) -> Effect:
        """Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Blend` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_blend(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBlendOptions) else CreateBlendOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_blend(CreateBlendRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_calculations(cls, inputChannel: Optional[int], invertInput: Optional[bool], secondLayer: Optional[int], secondLayerChannel: Optional[int], secondLayerOpacity: Optional[float], invertSecondLayer: Optional[bool], stretchSecondLayerToFit: Optional[bool], blendingMode: Optional[int], preserveTransparency: Optional[bool]) -> Effect:
        """Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            inputChannel: Input Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
            invertInput: Invert Input.
            secondLayer: Second Layer.
            secondLayerChannel: Second Layer Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
            secondLayerOpacity: Second Layer Opacity [range 0..100].
            invertSecondLayer: Invert Second Layer.
            stretchSecondLayerToFit: Stretch Second Layer to Fit.
            blendingMode: Blending Mode (0: Normal, 1: Darken, 2: Multiply, 3: Color Burn, 4: Linear Burn, 5: Add, 6: Lighten, 7: Screen, 8: Color Dodge, 9: Linear Dodge, 10: Overlay, 11: Soft Light, 12: Hard Light, 13: Linear Light, 14: Vivid Light, 15: Pin Light, 16: Hard Mix, 17: Difference, 18: Exclusion, 19: Hue, 20: Saturation, 21: Luminosity).
            preserveTransparency: Preserve Transparency.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_calculations(cls, options: CreateCalculationsOptions) -> Effect:
        """Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Calculations` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_calculations(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCalculationsOptions) else CreateCalculationsOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_calculations(CreateCalculationsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_channel_combiner(cls, useSecondLayer: Optional[bool], sourceLayer: Optional[int], from_: Optional[int], to: Optional[int], invert: Optional[bool], solidAlpha: Optional[bool]) -> Effect:
        """Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            useSecondLayer: Use 2nd Layer.
            sourceLayer: Source Layer.
            from_: From (0: RGB to HLS, 1: HLS to RGB, 2: RGB to YUV, 3: YUV to RGB, 4: Red, 5: Green, 6: Blue, 7: Alpha, 8: Lightness, 9: Hue, 10: Saturation, 11: Luminance, 12: Max RGB, 13: Min RGB).
            to: To (0: Red Only, 1: Green Only, 2: Blue Only, 3: Alpha Only, 4: Lightness Only, 5: Hue Only, 6: Saturation Only, 7: Grayscale, 8: Saturation Multiplied).
            invert: Invert.
            solidAlpha: Solid Alpha.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_channel_combiner(cls, options: CreateChannelCombinerOptions) -> Effect:
        """Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Channel Combiner` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_channel_combiner(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateChannelCombinerOptions) else CreateChannelCombinerOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_channel_combiner(CreateChannelCombinerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_compound_arithmetic(cls, secondSource: Optional[int], operator: Optional[int], operateOnChannels: Optional[int], overflowBehavior: Optional[int], stretchSecondSourceToFit: Optional[bool], blendWithOriginal: Optional[float]) -> Effect:
        """Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            secondSource: Second Source Layer.
            operator: Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: And, 6: Or, 7: Xor, 8: Lighten, 9: Darken, 10: Minimum, 11: Maximum, 12: Screen, 13: Overlay, 14: Hard Light).
            operateOnChannels: Operate On Channels (0: RGB, 1: ARGB, 2: Alpha).
            overflowBehavior: Overflow Behavior (0: Clip, 1: Wrap, 2: Scale).
            stretchSecondSourceToFit: Stretch Second Source to Fit.
            blendWithOriginal: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_compound_arithmetic(cls, options: CreateCompoundArithmeticOptions) -> Effect:
        """Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Compound Arithmetic` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_compound_arithmetic(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCompoundArithmeticOptions) else CreateCompoundArithmeticOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_compound_arithmetic(CreateCompoundArithmeticRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_invert(cls, channel: Optional[int], blend: Optional[float]) -> Effect:
        """Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            channel: Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha).
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_invert(cls, options: CreateInvertOptions) -> Effect:
        """Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Invert` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_invert(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateInvertOptions) else CreateInvertOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_invert(CreateInvertRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_minimax(cls, operation: Optional[int], radius: Optional[float], channel: Optional[int], direction: Optional[int], dontShrinkEdges: Optional[bool]) -> Effect:
        """Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            operation: Operation (0: Minimum, 1: Maximum, 2: Minimum Then Maximum, 3: Maximum Then Minimum).
            radius: Radius [range 0..500].
            channel: Channel (0: Color, 1: Alpha, 2: Alpha and Color, 3: Red, 4: Green, 5: Blue).
            direction: Direction (0: Horizontal & Vertical, 1: Just Horizontal, 2: Just Vertical).
            dontShrinkEdges: Don't Shrink Edges.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_minimax(cls, options: CreateMinimaxOptions) -> Effect:
        """Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Minimax` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_minimax(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMinimaxOptions) else CreateMinimaxOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_minimax(CreateMinimaxRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_remove_color_matting(cls, backgroundColor: Optional[Color4], clipHdr: Optional[bool]) -> Effect:
        """Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            backgroundColor: Background Color.
            clipHdr: Clip HDR Values.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_remove_color_matting(cls, options: CreateRemoveColorMattingOptions) -> Effect:
        """Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Remove Color Matting` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_remove_color_matting(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRemoveColorMattingOptions) else CreateRemoveColorMattingOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_remove_color_matting(CreateRemoveColorMattingRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_set_channels(cls, sourceLayer1: Optional[int], setRedTo: Optional[int], sourceLayer2: Optional[int], setGreenTo: Optional[int], sourceLayer3: Optional[int], setBlueTo: Optional[int], sourceLayer4: Optional[int], setAlphaTo: Optional[int], stretchLayersToFit: Optional[bool]) -> Effect:
        """Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            sourceLayer1: Source Layer 1.
            setRedTo: Set Red To Source 1's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
            sourceLayer2: Source Layer 2.
            setGreenTo: Set Green To Source 2's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
            sourceLayer3: Source Layer 3.
            setBlueTo: Set Blue To Source 3's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
            sourceLayer4: Source Layer 4.
            setAlphaTo: Set Alpha To Source 4's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
            stretchLayersToFit: Stretch Layers to Fit.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_set_channels(cls, options: CreateSetChannelsOptions) -> Effect:
        """Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Set Channels` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_set_channels(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSetChannelsOptions) else CreateSetChannelsOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_set_channels(CreateSetChannelsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_set_matte(cls, takeMatteFromLayer: Optional[int], takeMatteFrom: Optional[int], invertMatte: Optional[bool], stretchMatteToFit: Optional[bool], compositeMatteWithOriginal: Optional[bool], premultiplyMatteLayer: Optional[bool]) -> Effect:
        """Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            takeMatteFromLayer: Take Matte From Layer.
            takeMatteFrom: Use For Matte (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Off).
            invertMatte: Invert Matte.
            stretchMatteToFit: Stretch Matte to Fit.
            compositeMatteWithOriginal: Composite Matte with Original.
            premultiplyMatteLayer: Premultiply Matte Layer.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_set_matte(cls, options: CreateSetMatteOptions) -> Effect:
        """Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Set Matte` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_set_matte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSetMatteOptions) else CreateSetMatteOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_set_matte(CreateSetMatteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_shift_channels(cls, takeAlphaFrom: Optional[int], takeRedFrom: Optional[int], takeGreenFrom: Optional[int], takeBlueFrom: Optional[int]) -> Effect:
        """Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            takeAlphaFrom: Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
            takeRedFrom: Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
            takeGreenFrom: Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
            takeBlueFrom: Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_shift_channels(cls, options: CreateShiftChannelsOptions) -> Effect:
        """Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Shift Channels` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_shift_channels(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateShiftChannelsOptions) else CreateShiftChannelsOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_shift_channels(CreateShiftChannelsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_solid_composite(cls, sourceOpacity: Optional[float], color: Optional[Color4], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            sourceOpacity: Source Opacity [range 0..100].
            color: Color.
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_solid_composite(cls, options: CreateSolidCompositeOptions) -> Effect:
        """Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Solid Composite` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_solid_composite(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSolidCompositeOptions) else CreateSolidCompositeOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_solid_composite(CreateSolidCompositeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_source_composite(cls, topLayer: Optional[int], opacity: Optional[float], compositeOriginal: Optional[int], rgbOnly: Optional[bool]) -> Effect:
        """Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            topLayer: Top Layer.
            opacity: Opacity [range 0..100].
            compositeOriginal: Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha).
            rgbOnly: RGB Only.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_source_composite(cls, options: CreateSourceCompositeOptions) -> Effect:
        """Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Source Composite` Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_source_composite(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSourceCompositeOptions) else CreateSourceCompositeOptions(*args, **kwargs)
        return ChannelEffectsAPI(cls._configuration()).create_source_composite(CreateSourceCompositeRequest(**to_kwargs(options)))
