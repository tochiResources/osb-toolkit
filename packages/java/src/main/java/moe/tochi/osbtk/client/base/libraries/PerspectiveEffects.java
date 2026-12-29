package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.PerspectiveEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Create3DCameraTrackerRequest;
import moe.tochi.osbtk.model.Create3DGlassesRequest;
import moe.tochi.osbtk.model.CreateBevelAlphaRequest;
import moe.tochi.osbtk.model.CreateBevelEdgesRequest;
import moe.tochi.osbtk.model.CreateCylinderWrapRequest;
import moe.tochi.osbtk.model.CreateDropShadowRequest;
import moe.tochi.osbtk.model.CreateEnvironmentMapRequest;
import moe.tochi.osbtk.model.CreateRadialShadowRequest;
import moe.tochi.osbtk.model.CreateSphereWrapRequest;
import moe.tochi.osbtk.model.CreateSurfaceSpotlightRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Create3DCameraTrackerOptions;
import moe.tochi.osbtk.client.Create3DGlassesOptions;
import moe.tochi.osbtk.client.CreateBevelAlphaOptions;
import moe.tochi.osbtk.client.CreateBevelEdgesOptions;
import moe.tochi.osbtk.client.CreateCylinderWrapOptions;
import moe.tochi.osbtk.client.CreateDropShadowOptions;
import moe.tochi.osbtk.client.CreateEnvironmentMapOptions;
import moe.tochi.osbtk.client.CreateRadialShadowOptions;
import moe.tochi.osbtk.client.CreateSphereWrapOptions;
import moe.tochi.osbtk.client.CreateSurfaceSpotlightOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `PerspectiveEffects` base client.
 */
public abstract class PerspectiveEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param shotType Shot Type (0: Fixed Angle of View, 1: Variable Zoom, 2: Specify Angle of View).
     * @param horizontalAngleOfView Horizontal Angle of View [range 1..170].
     * @param showTrackPoints Show Track Points (0: 2D Source, 1: 3D Solved).
     * @param renderTrackPoints Render Track Points.
     * @param trackPointSize Track Point Size [range 0..1000].
     * @param targetSize Target Size [range 1..1000].
     * @param advancedSolveMethod Solve Method (0: Auto Detect, 1: Typical, 2: Mostly Flat Scene, 3: Tripod Pan).
     * @param advancedDetailedAnalysis Detailed Analysis.
     * @param advancedLensDistortion Solve Lens Distortion.
     * @param advancedUndistort Undistort Footage.
     * @param advancedAutoDeletePoints Auto-delete Points Across Time.
     * @param advancedHideWarningBanner Hide Warning Banner.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DCameraTracker(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize, Double targetSize, Long advancedSolveMethod, Boolean advancedDetailedAnalysis, Boolean advancedLensDistortion, Boolean advancedUndistort, Boolean advancedAutoDeletePoints, Boolean advancedHideWarningBanner) throws ApiException {
        return create3DCameraTracker(Create3DCameraTrackerOptions.builder().shotType(shotType).horizontalAngleOfView(horizontalAngleOfView).showTrackPoints(showTrackPoints).renderTrackPoints(renderTrackPoints).trackPointSize(trackPointSize).targetSize(targetSize).advancedSolveMethod(advancedSolveMethod).advancedDetailedAnalysis(advancedDetailedAnalysis).advancedLensDistortion(advancedLensDistortion).advancedUndistort(advancedUndistort).advancedAutoDeletePoints(advancedAutoDeletePoints).advancedHideWarningBanner(advancedHideWarningBanner).build());
    }

    /**
     * Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Camera Tracker` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DCameraTracker(Create3DCameraTrackerOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).create3DCameraTracker(new Create3DCameraTrackerRequest()
            .advancedAutoDeletePoints(options.advancedAutoDeletePoints)
            .advancedDetailedAnalysis(options.advancedDetailedAnalysis)
            .advancedHideWarningBanner(options.advancedHideWarningBanner)
            .advancedLensDistortion(options.advancedLensDistortion)
            .advancedSolveMethod(options.advancedSolveMethod)
            .advancedUndistort(options.advancedUndistort)
            .horizontalAngleOfView(options.horizontalAngleOfView)
            .renderTrackPoints(options.renderTrackPoints)
            .shotType(options.shotType)
            .showTrackPoints(options.showTrackPoints)
            .targetSize(options.targetSize)
            .trackPointSize(options.trackPointSize));
    }

    /**
     * Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param leftView Left View.
     * @param rightView Right View.
     * @param sceneConvergence Scene Convergence [range -1000..1000].
     * @param verticalAlignment Vertical Alignment [range -1000..1000].
     * @param units Units (0: Pixels, 1: % of Source).
     * @param leftRightSwap Swap Left-Right.
     * @param view3d 3D View (0: Stereo Pair (Side by Side), 1: Over Under, 2: Interlace Upper L Lower R, 3: Red Green LR, 4: Red Blue LR, 5: Balanced Colored Red Blue, 6: Balanced Red Green LR, 7: Balanced Red Blue LR, 8: Difference).
     * @param balance Balance [range 0..20].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DGlasses(Integer leftView, Integer rightView, Double sceneConvergence, Double verticalAlignment, Long units, Boolean leftRightSwap, Long view3d, Double balance) throws ApiException {
        return create3DGlasses(Create3DGlassesOptions.builder().leftView(leftView).rightView(rightView).sceneConvergence(sceneConvergence).verticalAlignment(verticalAlignment).units(units).leftRightSwap(leftRightSwap).view3d(view3d).balance(balance).build());
    }

    /**
     * Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Glasses` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DGlasses(Create3DGlassesOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).create3DGlasses(new Create3DGlassesRequest()
            .balance(options.balance)
            .leftRightSwap(options.leftRightSwap)
            .leftView(options.leftView)
            .rightView(options.rightView)
            .sceneConvergence(options.sceneConvergence)
            .units(options.units)
            .verticalAlignment(options.verticalAlignment)
            .view3d(options.view3d));
    }

    /**
     * Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param edgeThickness Edge Thickness [range 0..200].
     * @param lightAngle Light Angle.
     * @param lightColor Light Color.
     * @param lightIntensity Light Intensity [range 0..1].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBevelAlpha(Double edgeThickness, Double lightAngle, Color4 lightColor, Double lightIntensity) throws ApiException {
        return createBevelAlpha(CreateBevelAlphaOptions.builder().edgeThickness(edgeThickness).lightAngle(lightAngle).lightColor(lightColor).lightIntensity(lightIntensity).build());
    }

    /**
     * Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bevel Alpha` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBevelAlpha(CreateBevelAlphaOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).createBevelAlpha(new CreateBevelAlphaRequest()
            .edgeThickness(options.edgeThickness)
            .lightAngle(options.lightAngle)
            .lightColor(options.lightColor)
            .lightIntensity(options.lightIntensity));
    }

    /**
     * Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param edgeThickness Edge Thickness [range 0..0.5].
     * @param lightAngle Light Angle.
     * @param lightColor Light Color.
     * @param lightIntensity Light Intensity [range 0..1].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBevelEdges(Double edgeThickness, Double lightAngle, Color4 lightColor, Double lightIntensity) throws ApiException {
        return createBevelEdges(CreateBevelEdgesOptions.builder().edgeThickness(edgeThickness).lightAngle(lightAngle).lightColor(lightColor).lightIntensity(lightIntensity).build());
    }

    /**
     * Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bevel Edges` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBevelEdges(CreateBevelEdgesOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).createBevelEdges(new CreateBevelEdgesRequest()
            .edgeThickness(options.edgeThickness)
            .lightAngle(options.lightAngle)
            .lightColor(options.lightColor)
            .lightIntensity(options.lightIntensity));
    }

    /**
     * Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..30000].
     * @param position Position.
     * @param positionZ Position Z [range -10000..10000].
     * @param rotation Rotation.
     * @param rotationX Rotation X.
     * @param rotationY Rotation Y.
     * @param rotationZ Rotation Z.
     * @param rotationOrder Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
     * @param render Render (0: Full, 1: Outside, 2: Inside).
     * @param lightIntensity Light Intensity [range 0..400].
     * @param lightColor Light Color.
     * @param lightHeight Light Height [range -90..90].
     * @param lightDirection Light Direction.
     * @param ambient Ambient [range 0..200].
     * @param diffuse Diffuse [range 0..200].
     * @param specular Specular [range 0..200].
     * @param roughness Roughness [range 0.001..0.5].
     * @param metal Metal [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCylinderWrap(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal) throws ApiException {
        return createCylinderWrap(CreateCylinderWrapOptions.builder().radius(radius).position(position).positionZ(positionZ).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).rotationOrder(rotationOrder).render(render).lightIntensity(lightIntensity).lightColor(lightColor).lightHeight(lightHeight).lightDirection(lightDirection).ambient(ambient).diffuse(diffuse).specular(specular).roughness(roughness).metal(metal).build());
    }

    /**
     * Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cylinder Wrap` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCylinderWrap(CreateCylinderWrapOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).createCylinderWrap(new CreateCylinderWrapRequest()
            .ambient(options.ambient)
            .diffuse(options.diffuse)
            .lightColor(options.lightColor)
            .lightDirection(options.lightDirection)
            .lightHeight(options.lightHeight)
            .lightIntensity(options.lightIntensity)
            .metal(options.metal)
            .position(options.position)
            .positionZ(options.positionZ)
            .radius(options.radius)
            .render(options.render)
            .rotation(options.rotation)
            .rotationOrder(options.rotationOrder)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .roughness(options.roughness)
            .specular(options.specular));
    }

    /**
     * Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param color Shadow Color.
     * @param opacity Opacity [range 0..100].
     * @param direction Direction.
     * @param distance Distance [range 0..32000].
     * @param softness Softness [range 0..30000].
     * @param shadowOnly Shadow Only.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDropShadow(Color4 color, Double opacity, Double direction, Double distance, Double softness, Boolean shadowOnly) throws ApiException {
        return createDropShadow(CreateDropShadowOptions.builder().color(color).opacity(opacity).direction(direction).distance(distance).softness(softness).shadowOnly(shadowOnly).build());
    }

    /**
     * Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Drop Shadow` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDropShadow(CreateDropShadowOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).createDropShadow(new CreateDropShadowRequest()
            .color(options.color)
            .direction(options.direction)
            .distance(options.distance)
            .opacity(options.opacity)
            .shadowOnly(options.shadowOnly)
            .softness(options.softness));
    }

    /**
     * Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param environment Environment.
     * @param mapping Mapping (0: Spherical, 1: Probe, 2: Vertical Cross).
     * @param horizontalPan Horizontal Pan.
     * @param filterEnvironment Filter Environment.
     * @param height Height [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEnvironmentMap(Integer environment, Long mapping, Double horizontalPan, Boolean filterEnvironment, Double height) throws ApiException {
        return createEnvironmentMap(CreateEnvironmentMapOptions.builder().environment(environment).mapping(mapping).horizontalPan(horizontalPan).filterEnvironment(filterEnvironment).height(height).build());
    }

    /**
     * Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Environment Map` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEnvironmentMap(CreateEnvironmentMapOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).createEnvironmentMap(new CreateEnvironmentMapRequest()
            .environment(options.environment)
            .filterEnvironment(options.filterEnvironment)
            .height(options.height)
            .horizontalPan(options.horizontalPan)
            .mapping(options.mapping));
    }

    /**
     * Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param color Shadow Color.
     * @param opacity Opacity [range 0..100].
     * @param lightSource Light Source.
     * @param projectionDistance Projection Distance [range 0..1000].
     * @param softness Softness [range 0..1000].
     * @param render Render (0: Regular, 1: Glass Edge).
     * @param colorInfluence Color Influence [range 0..100].
     * @param shadowOnly Shadow Only.
     * @param resizeLayer Resize Layer.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialShadow(Color4 color, Double opacity, Vector2 lightSource, Double projectionDistance, Double softness, Long render, Double colorInfluence, Boolean shadowOnly, Boolean resizeLayer) throws ApiException {
        return createRadialShadow(CreateRadialShadowOptions.builder().color(color).opacity(opacity).lightSource(lightSource).projectionDistance(projectionDistance).softness(softness).render(render).colorInfluence(colorInfluence).shadowOnly(shadowOnly).resizeLayer(resizeLayer).build());
    }

    /**
     * Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Shadow` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialShadow(CreateRadialShadowOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).createRadialShadow(new CreateRadialShadowRequest()
            .color(options.color)
            .colorInfluence(options.colorInfluence)
            .lightSource(options.lightSource)
            .opacity(options.opacity)
            .projectionDistance(options.projectionDistance)
            .render(options.render)
            .resizeLayer(options.resizeLayer)
            .shadowOnly(options.shadowOnly)
            .softness(options.softness));
    }

    /**
     * Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..4000].
     * @param offset Offset.
     * @param rotationX Rotation X.
     * @param rotationY Rotation Y.
     * @param rotationZ Rotation Z.
     * @param rotationOrder Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
     * @param render Render (0: Full, 1: Outside, 2: Inside).
     * @param lightIntensity Light Intensity [range 0..400].
     * @param lightColor Light Color.
     * @param lightHeight Light Height [range -90..90].
     * @param lightDirection Light Direction.
     * @param ambient Ambient [range 0..200].
     * @param diffuse Diffuse [range 0..200].
     * @param specular Specular [range 0..200].
     * @param roughness Roughness [range 0.001..0.5].
     * @param metal Metal [range 0..100].
     * @param reflective Reflective [range 0..100].
     * @param reflectionMap Reflection Map.
     * @param internalShadows Internal Shadows [range 0..100].
     * @param transparencyFalloff Transparency Falloff [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSphereWrap(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal, Double reflective, Integer reflectionMap, Double internalShadows, Double transparencyFalloff) throws ApiException {
        return createSphereWrap(CreateSphereWrapOptions.builder().radius(radius).offset(offset).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).rotationOrder(rotationOrder).render(render).lightIntensity(lightIntensity).lightColor(lightColor).lightHeight(lightHeight).lightDirection(lightDirection).ambient(ambient).diffuse(diffuse).specular(specular).roughness(roughness).metal(metal).reflective(reflective).reflectionMap(reflectionMap).internalShadows(internalShadows).transparencyFalloff(transparencyFalloff).build());
    }

    /**
     * Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Sphere Wrap` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSphereWrap(CreateSphereWrapOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).createSphereWrap(new CreateSphereWrapRequest()
            .ambient(options.ambient)
            .diffuse(options.diffuse)
            .internalShadows(options.internalShadows)
            .lightColor(options.lightColor)
            .lightDirection(options.lightDirection)
            .lightHeight(options.lightHeight)
            .lightIntensity(options.lightIntensity)
            .metal(options.metal)
            .offset(options.offset)
            .radius(options.radius)
            .reflectionMap(options.reflectionMap)
            .reflective(options.reflective)
            .render(options.render)
            .rotationOrder(options.rotationOrder)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .roughness(options.roughness)
            .specular(options.specular)
            .transparencyFalloff(options.transparencyFalloff));
    }

    /**
     * Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param from From.
     * @param to To.
     * @param height Height [range 0..1000].
     * @param coneAngle Cone Angle [range 0.1..89.9].
     * @param edgeSoftness Edge Softness [range 0..100].
     * @param color Color.
     * @param intensity Intensity [range 0..400].
     * @param render Render (0: Light, 1: Light Only).
     * @param gelLayer Gel Layer.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSurfaceSpotlight(Vector2 from, Vector2 to, Double height, Double coneAngle, Double edgeSoftness, Color4 color, Double intensity, Long render, Integer gelLayer) throws ApiException {
        return createSurfaceSpotlight(CreateSurfaceSpotlightOptions.builder().from(from).to(to).height(height).coneAngle(coneAngle).edgeSoftness(edgeSoftness).color(color).intensity(intensity).render(render).gelLayer(gelLayer).build());
    }

    /**
     * Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Surface Spotlight` Perspective effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSurfaceSpotlight(CreateSurfaceSpotlightOptions options) throws ApiException {
        return new PerspectiveEffectsAPI(configuration()).createSurfaceSpotlight(new CreateSurfaceSpotlightRequest()
            .color(options.color)
            .coneAngle(options.coneAngle)
            .edgeSoftness(options.edgeSoftness)
            .from(options.from)
            .gelLayer(options.gelLayer)
            .height(options.height)
            .intensity(options.intensity)
            .render(options.render)
            .to(options.to));
    }
}
