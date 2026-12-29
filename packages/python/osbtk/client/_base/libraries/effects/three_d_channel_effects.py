from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.three_d_channel_effects_api import ThreeDChannelEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create3_d_channel_extract_request import Create3DChannelExtractRequest
from osbtk.models.api.effects.create3_d_layer_instance_request import Create3DLayerInstanceRequest
from osbtk.models.api.effects.create_cryptomatte_request import CreateCryptomatteRequest
from osbtk.models.api.effects.create_depth_matte_request import CreateDepthMatteRequest
from osbtk.models.api.effects.create_depth_of_field_request import CreateDepthOfFieldRequest
from osbtk.models.api.effects.create_e_xtracto_r_request import CreateEXtractoRRequest
from osbtk.models.api.effects.create_fog3_d_request import CreateFog3DRequest
from osbtk.models.api.effects.create_id_matte_request import CreateIDMatteRequest
from osbtk.models.api.effects.create_i_dentifier_request import CreateIDentifierRequest
from osbtk.models.effects.effect import Effect
from osbtk.client.options import Create3DChannelExtractOptions, Create3DLayerInstanceOptions, CreateCryptomatteOptions, CreateDepthMatteOptions, CreateDepthOfFieldOptions, CreateEXtractoROptions, CreateFog3DOptions, CreateIDMatteOptions, CreateIDentifierOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ThreeDChannelEffects(ABC):
    """The stateless osb_client `ThreeDChannelEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ThreeDChannelEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ThreeDChannelEffectsAPI:
        """Returns the generated `ThreeDChannelEffects` API bound to the stateless native bridge."""
        return ThreeDChannelEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create3_d_channel_extract(cls, channel: Optional[int], blackPoint: Optional[float], whitePoint: Optional[float], clampOutput: Optional[bool], invertDepthMap: Optional[bool], antialias: Optional[bool]) -> Effect:
        """Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            channel: 3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID).
            blackPoint: Black Point [range -1000000..1000000].
            whitePoint: White Point [range -1000000..1000000].
            clampOutput: Clamp Output.
            invertDepthMap: Invert Depth Map.
            antialias: Anti-alias.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create3_d_channel_extract(cls, options: Create3DChannelExtractOptions) -> Effect:
        """Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `3D Channel Extract` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create3_d_channel_extract(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], Create3DChannelExtractOptions) else Create3DChannelExtractOptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create3_d_channel_extract(Create3DChannelExtractRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create3_d_layer_instance(cls, layer: Optional[int]) -> Effect:
        """Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            layer: Layer.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create3_d_layer_instance(cls, options: Create3DLayerInstanceOptions) -> Effect:
        """Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `3D Layer Instance` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create3_d_layer_instance(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], Create3DLayerInstanceOptions) else Create3DLayerInstanceOptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create3_d_layer_instance(Create3DLayerInstanceRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_cryptomatte(cls, layer: Optional[int], selection: Optional[str], display: Optional[int], matteOnly: Optional[bool], layerName: Optional[str]) -> Effect:
        """Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            layer: Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset).
            selection: Selection.
            display: Display (0: Colors, 1: Matte, 2: Preview).
            matteOnly: Matte Only.
            layerName: Layer Name.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_cryptomatte(cls, options: CreateCryptomatteOptions) -> Effect:
        """Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Cryptomatte` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_cryptomatte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCryptomatteOptions) else CreateCryptomatteOptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create_cryptomatte(CreateCryptomatteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_depth_matte(cls, depth: Optional[float], feather: Optional[float], invert: Optional[bool]) -> Effect:
        """Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            depth: Depth [range -1000000..1000000].
            feather: Feather [range 0..1000000].
            invert: Invert.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_depth_matte(cls, options: CreateDepthMatteOptions) -> Effect:
        """Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Depth Matte` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_depth_matte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDepthMatteOptions) else CreateDepthMatteOptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create_depth_matte(CreateDepthMatteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_depth_of_field(cls, focalPlane: Optional[float], maximumRadius: Optional[float], focalPlaneThickness: Optional[float], focalBias: Optional[float]) -> Effect:
        """Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            focalPlane: Focal Plane [range -1000000..1000000].
            maximumRadius: Maximum Radius [range 0..500].
            focalPlaneThickness: Focal Plane Thickness [range 0..1000000].
            focalBias: Focal Bias [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_depth_of_field(cls, options: CreateDepthOfFieldOptions) -> Effect:
        """Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Depth of Field` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_depth_of_field(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDepthOfFieldOptions) else CreateDepthOfFieldOptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create_depth_of_field(CreateDepthOfFieldRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_e_xtracto_r(cls, red: Optional[str], green: Optional[str], blue: Optional[str], alpha: Optional[str], blackPoint: Optional[float], whitePoint: Optional[float], unMult: Optional[bool], clip: Optional[bool]) -> Effect:
        """Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            red: Red.
            green: Green.
            blue: Blue.
            alpha: Alpha.
            blackPoint: Black Point [range -1000000..1000000].
            whitePoint: White Point [range -1000000..1000000].
            unMult: UnMult.
            clip: Clip.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_e_xtracto_r(cls, options: CreateEXtractoROptions) -> Effect:
        """Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `EXtractoR` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_e_xtracto_r(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateEXtractoROptions) else CreateEXtractoROptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create_e_xtracto_r(CreateEXtractoRRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_fog3_d(cls, fogColor: Optional[Color4], fogStartDepth: Optional[float], fogEndDepth: Optional[float], fogOpacity: Optional[float], scatteringDensity: Optional[float], foggyBackground: Optional[bool], gradientLayer: Optional[int], layerContribution: Optional[float]) -> Effect:
        """Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            fogColor: Fog Color.
            fogStartDepth: Fog Start Depth [range -1000000..1000000].
            fogEndDepth: Fog End Depth [range -1000000..1000000].
            fogOpacity: Fog Opacity [range 0..100].
            scatteringDensity: Scattering Density [range 0..100].
            foggyBackground: Foggy Background.
            gradientLayer: Gradient Layer.
            layerContribution: Layer Contribution [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_fog3_d(cls, options: CreateFog3DOptions) -> Effect:
        """Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Fog 3D` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_fog3_d(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFog3DOptions) else CreateFog3DOptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create_fog3_d(CreateFog3DRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_id_matte(cls, auxChannel: Optional[int], idSelection: Optional[float], feather: Optional[float], invert: Optional[bool], useCoverage: Optional[bool]) -> Effect:
        """Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            auxChannel: Aux. Channel (0: Object ID, 1: Material ID).
            idSelection: ID Selection [range 0..65535].
            feather: Feather [range 0..100].
            invert: Invert.
            useCoverage: Use Coverage.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_id_matte(cls, options: CreateIDMatteOptions) -> Effect:
        """Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `ID Matte` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_id_matte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateIDMatteOptions) else CreateIDMatteOptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create_id_matte(CreateIDMatteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_i_dentifier(cls, channelType: Optional[int], display: Optional[int], id: Optional[float]) -> Effect:
        """Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            channelType: Channel Type (0: Object ID, 1: Material ID).
            display: Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw).
            id: ID [range 0..65535].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_i_dentifier(cls, options: CreateIDentifierOptions) -> Effect:
        """Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `IDentifier` 3D Channel effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_i_dentifier(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateIDentifierOptions) else CreateIDentifierOptions(*args, **kwargs)
        return ThreeDChannelEffectsAPI(cls._configuration()).create_i_dentifier(CreateIDentifierRequest(**to_kwargs(options)))
