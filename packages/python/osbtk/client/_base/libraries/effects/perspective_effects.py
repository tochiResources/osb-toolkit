from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.perspective_effects_api import PerspectiveEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create3_d_camera_tracker_request import Create3DCameraTrackerRequest
from osbtk.models.api.effects.create3_d_glasses_request import Create3DGlassesRequest
from osbtk.models.api.effects.create_bevel_alpha_request import CreateBevelAlphaRequest
from osbtk.models.api.effects.create_bevel_edges_request import CreateBevelEdgesRequest
from osbtk.models.api.effects.create_cylinder_wrap_request import CreateCylinderWrapRequest
from osbtk.models.api.effects.create_drop_shadow_request import CreateDropShadowRequest
from osbtk.models.api.effects.create_environment_map_request import CreateEnvironmentMapRequest
from osbtk.models.api.effects.create_radial_shadow_request import CreateRadialShadowRequest
from osbtk.models.api.effects.create_sphere_wrap_request import CreateSphereWrapRequest
from osbtk.models.api.effects.create_surface_spotlight_request import CreateSurfaceSpotlightRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import Create3DCameraTrackerOptions, Create3DGlassesOptions, CreateBevelAlphaOptions, CreateBevelEdgesOptions, CreateCylinderWrapOptions, CreateDropShadowOptions, CreateEnvironmentMapOptions, CreateRadialShadowOptions, CreateSphereWrapOptions, CreateSurfaceSpotlightOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class PerspectiveEffects(ABC):
    """The stateless osb_client `PerspectiveEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `PerspectiveEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> PerspectiveEffectsAPI:
        """Returns the generated `PerspectiveEffects` API bound to the stateless native bridge."""
        return PerspectiveEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create3_d_camera_tracker(cls, shotType: Optional[int], horizontalAngleOfView: Optional[float], showTrackPoints: Optional[int], renderTrackPoints: Optional[bool], trackPointSize: Optional[float], targetSize: Optional[float], advancedSolveMethod: Optional[int], advancedDetailedAnalysis: Optional[bool], advancedLensDistortion: Optional[bool], advancedUndistort: Optional[bool], advancedAutoDeletePoints: Optional[bool], advancedHideWarningBanner: Optional[bool]) -> Effect:
        """Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            shotType: Shot Type (0: Fixed Angle of View, 1: Variable Zoom, 2: Specify Angle of View).
            horizontalAngleOfView: Horizontal Angle of View [range 1..170].
            showTrackPoints: Show Track Points (0: 2D Source, 1: 3D Solved).
            renderTrackPoints: Render Track Points.
            trackPointSize: Track Point Size [range 0..1000].
            targetSize: Target Size [range 1..1000].
            advancedSolveMethod: Solve Method (0: Auto Detect, 1: Typical, 2: Mostly Flat Scene, 3: Tripod Pan).
            advancedDetailedAnalysis: Detailed Analysis.
            advancedLensDistortion: Solve Lens Distortion.
            advancedUndistort: Undistort Footage.
            advancedAutoDeletePoints: Auto-delete Points Across Time.
            advancedHideWarningBanner: Hide Warning Banner.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create3_d_camera_tracker(cls, options: Create3DCameraTrackerOptions) -> Effect:
        """Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `3D Camera Tracker` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create3_d_camera_tracker(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], Create3DCameraTrackerOptions) else Create3DCameraTrackerOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create3_d_camera_tracker(Create3DCameraTrackerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create3_d_glasses(cls, leftView: Optional[int], rightView: Optional[int], sceneConvergence: Optional[float], verticalAlignment: Optional[float], units: Optional[int], leftRightSwap: Optional[bool], view3d: Optional[int], balance: Optional[float]) -> Effect:
        """Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            leftView: Left View.
            rightView: Right View.
            sceneConvergence: Scene Convergence [range -1000..1000].
            verticalAlignment: Vertical Alignment [range -1000..1000].
            units: Units (0: Pixels, 1: % of Source).
            leftRightSwap: Swap Left-Right.
            view3d: 3D View (0: Stereo Pair (Side by Side), 1: Over Under, 2: Interlace Upper L Lower R, 3: Red Green LR, 4: Red Blue LR, 5: Balanced Colored Red Blue, 6: Balanced Red Green LR, 7: Balanced Red Blue LR, 8: Difference).
            balance: Balance [range 0..20].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create3_d_glasses(cls, options: Create3DGlassesOptions) -> Effect:
        """Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `3D Glasses` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create3_d_glasses(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], Create3DGlassesOptions) else Create3DGlassesOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create3_d_glasses(Create3DGlassesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_bevel_alpha(cls, edgeThickness: Optional[float], lightAngle: Optional[float], lightColor: Optional[Color4], lightIntensity: Optional[float]) -> Effect:
        """Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            edgeThickness: Edge Thickness [range 0..200].
            lightAngle: Light Angle.
            lightColor: Light Color.
            lightIntensity: Light Intensity [range 0..1].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_bevel_alpha(cls, options: CreateBevelAlphaOptions) -> Effect:
        """Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Bevel Alpha` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_bevel_alpha(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBevelAlphaOptions) else CreateBevelAlphaOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create_bevel_alpha(CreateBevelAlphaRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_bevel_edges(cls, edgeThickness: Optional[float], lightAngle: Optional[float], lightColor: Optional[Color4], lightIntensity: Optional[float]) -> Effect:
        """Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            edgeThickness: Edge Thickness [range 0..0.5].
            lightAngle: Light Angle.
            lightColor: Light Color.
            lightIntensity: Light Intensity [range 0..1].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_bevel_edges(cls, options: CreateBevelEdgesOptions) -> Effect:
        """Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Bevel Edges` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_bevel_edges(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBevelEdgesOptions) else CreateBevelEdgesOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create_bevel_edges(CreateBevelEdgesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_cylinder_wrap(cls, radius: Optional[float], position: Optional[Vector2], positionZ: Optional[float], rotation: Optional[float], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], rotationOrder: Optional[int], render: Optional[int], lightIntensity: Optional[float], lightColor: Optional[Color4], lightHeight: Optional[float], lightDirection: Optional[float], ambient: Optional[float], diffuse: Optional[float], specular: Optional[float], roughness: Optional[float], metal: Optional[float]) -> Effect:
        """Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..30000].
            position: Position.
            positionZ: Position Z [range -10000..10000].
            rotation: Rotation.
            rotationX: Rotation X.
            rotationY: Rotation Y.
            rotationZ: Rotation Z.
            rotationOrder: Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
            render: Render (0: Full, 1: Outside, 2: Inside).
            lightIntensity: Light Intensity [range 0..400].
            lightColor: Light Color.
            lightHeight: Light Height [range -90..90].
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
    def create_cylinder_wrap(cls, options: CreateCylinderWrapOptions) -> Effect:
        """Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Cylinder Wrap` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_cylinder_wrap(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCylinderWrapOptions) else CreateCylinderWrapOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create_cylinder_wrap(CreateCylinderWrapRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_drop_shadow(cls, color: Optional[Color4], opacity: Optional[float], direction: Optional[float], distance: Optional[float], softness: Optional[float], shadowOnly: Optional[bool]) -> Effect:
        """Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            color: Shadow Color.
            opacity: Opacity [range 0..100].
            direction: Direction.
            distance: Distance [range 0..32000].
            softness: Softness [range 0..30000].
            shadowOnly: Shadow Only.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_drop_shadow(cls, options: CreateDropShadowOptions) -> Effect:
        """Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Drop Shadow` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_drop_shadow(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDropShadowOptions) else CreateDropShadowOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create_drop_shadow(CreateDropShadowRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_environment_map(cls, environment: Optional[int], mapping: Optional[int], horizontalPan: Optional[float], filterEnvironment: Optional[bool], height: Optional[float]) -> Effect:
        """Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            environment: Environment.
            mapping: Mapping (0: Spherical, 1: Probe, 2: Vertical Cross).
            horizontalPan: Horizontal Pan.
            filterEnvironment: Filter Environment.
            height: Height [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_environment_map(cls, options: CreateEnvironmentMapOptions) -> Effect:
        """Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Environment Map` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_environment_map(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateEnvironmentMapOptions) else CreateEnvironmentMapOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create_environment_map(CreateEnvironmentMapRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_radial_shadow(cls, color: Optional[Color4], opacity: Optional[float], lightSource: Optional[Vector2], projectionDistance: Optional[float], softness: Optional[float], render: Optional[int], colorInfluence: Optional[float], shadowOnly: Optional[bool], resizeLayer: Optional[bool]) -> Effect:
        """Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            color: Shadow Color.
            opacity: Opacity [range 0..100].
            lightSource: Light Source.
            projectionDistance: Projection Distance [range 0..1000].
            softness: Softness [range 0..1000].
            render: Render (0: Regular, 1: Glass Edge).
            colorInfluence: Color Influence [range 0..100].
            shadowOnly: Shadow Only.
            resizeLayer: Resize Layer.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_radial_shadow(cls, options: CreateRadialShadowOptions) -> Effect:
        """Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Radial Shadow` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_radial_shadow(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRadialShadowOptions) else CreateRadialShadowOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create_radial_shadow(CreateRadialShadowRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_sphere_wrap(cls, radius: Optional[float], offset: Optional[Vector2], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], rotationOrder: Optional[int], render: Optional[int], lightIntensity: Optional[float], lightColor: Optional[Color4], lightHeight: Optional[float], lightDirection: Optional[float], ambient: Optional[float], diffuse: Optional[float], specular: Optional[float], roughness: Optional[float], metal: Optional[float], reflective: Optional[float], reflectionMap: Optional[int], internalShadows: Optional[float], transparencyFalloff: Optional[float]) -> Effect:
        """Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..4000].
            offset: Offset.
            rotationX: Rotation X.
            rotationY: Rotation Y.
            rotationZ: Rotation Z.
            rotationOrder: Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
            render: Render (0: Full, 1: Outside, 2: Inside).
            lightIntensity: Light Intensity [range 0..400].
            lightColor: Light Color.
            lightHeight: Light Height [range -90..90].
            lightDirection: Light Direction.
            ambient: Ambient [range 0..200].
            diffuse: Diffuse [range 0..200].
            specular: Specular [range 0..200].
            roughness: Roughness [range 0.001..0.5].
            metal: Metal [range 0..100].
            reflective: Reflective [range 0..100].
            reflectionMap: Reflection Map.
            internalShadows: Internal Shadows [range 0..100].
            transparencyFalloff: Transparency Falloff [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_sphere_wrap(cls, options: CreateSphereWrapOptions) -> Effect:
        """Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Sphere Wrap` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_sphere_wrap(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSphereWrapOptions) else CreateSphereWrapOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create_sphere_wrap(CreateSphereWrapRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_surface_spotlight(cls, from_: Optional[Vector2], to: Optional[Vector2], height: Optional[float], coneAngle: Optional[float], edgeSoftness: Optional[float], color: Optional[Color4], intensity: Optional[float], render: Optional[int], gelLayer: Optional[int]) -> Effect:
        """Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            from_: From.
            to: To.
            height: Height [range 0..1000].
            coneAngle: Cone Angle [range 0.1..89.9].
            edgeSoftness: Edge Softness [range 0..100].
            color: Color.
            intensity: Intensity [range 0..400].
            render: Render (0: Light, 1: Light Only).
            gelLayer: Gel Layer.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_surface_spotlight(cls, options: CreateSurfaceSpotlightOptions) -> Effect:
        """Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Surface Spotlight` Perspective effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_surface_spotlight(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSurfaceSpotlightOptions) else CreateSurfaceSpotlightOptions(*args, **kwargs)
        return PerspectiveEffectsAPI(cls._configuration()).create_surface_spotlight(CreateSurfaceSpotlightRequest(**to_kwargs(options)))
