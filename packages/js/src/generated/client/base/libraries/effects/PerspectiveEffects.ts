import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { PerspectiveEffectsAPI } from '../../../../api/effects/PerspectiveEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Create3DCameraTrackerOptions, Create3DGlassesOptions, CreateBevelAlphaOptions, CreateBevelEdgesOptions, CreateCylinderWrapOptions, CreateDropShadowOptions, CreateEnvironmentMapOptions, CreateRadialShadowOptions, CreateSphereWrapOptions, CreateSurfaceSpotlightOptions } from '../../../options';
import { isCreate3DCameraTrackerOptions, isCreate3DGlassesOptions, isCreateBevelAlphaOptions, isCreateBevelEdgesOptions, isCreateCylinderWrapOptions, isCreateDropShadowOptions, isCreateEnvironmentMapOptions, isCreateRadialShadowOptions, isCreateSphereWrapOptions, isCreateSurfaceSpotlightOptions } from '../../../options';

/**
 * The stateless osbClient `PerspectiveEffects` base client.
 */
export abstract class PerspectiveEffects {
    /** The stateless native bridge configuration resolved by the `PerspectiveEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `PerspectiveEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `PerspectiveEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `PerspectiveEffects` must be bound to a stateless native bridge.');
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
     * @returns The configured effect model
     */
    static create3DCameraTracker(shotType: number | null, horizontalAngleOfView: number | null, showTrackPoints: number | null, renderTrackPoints: boolean | null, trackPointSize: number | null, targetSize: number | null, advancedSolveMethod: number | null, advancedDetailedAnalysis: boolean | null, advancedLensDistortion: boolean | null, advancedUndistort: boolean | null, advancedAutoDeletePoints: boolean | null, advancedHideWarningBanner: boolean | null): Effect;
    /**
     * Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Camera Tracker` Perspective effect.
     *
     * @returns The configured effect model
     */
    static create3DCameraTracker(options: Create3DCameraTrackerOptions): Effect;
    /**
     * Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Camera Tracker` Perspective effect.
     *
     * @returns The configured effect model
     */
    static create3DCameraTracker(...args: unknown[]): Effect {
        const options: Create3DCameraTrackerOptions =
            args.length === 1 && isCreate3DCameraTrackerOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ shotType: args[0], horizontalAngleOfView: args[1], showTrackPoints: args[2], renderTrackPoints: args[3], trackPointSize: args[4], targetSize: args[5], advancedSolveMethod: args[6], advancedDetailedAnalysis: args[7], advancedLensDistortion: args[8], advancedUndistort: args[9], advancedAutoDeletePoints: args[10], advancedHideWarningBanner: args[11] } as Create3DCameraTrackerOptions)
            : (() => {
                  throw new TypeError(`create3DCameraTracker: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).create3DCameraTracker(options));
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
     * @returns The configured effect model
     */
    static create3DGlasses(leftView: number | null, rightView: number | null, sceneConvergence: number | null, verticalAlignment: number | null, units: number | null, leftRightSwap: boolean | null, view3d: number | null, balance: number | null): Effect;
    /**
     * Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Glasses` Perspective effect.
     *
     * @returns The configured effect model
     */
    static create3DGlasses(options: Create3DGlassesOptions): Effect;
    /**
     * Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Glasses` Perspective effect.
     *
     * @returns The configured effect model
     */
    static create3DGlasses(...args: unknown[]): Effect {
        const options: Create3DGlassesOptions =
            args.length === 1 && isCreate3DGlassesOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ leftView: args[0], rightView: args[1], sceneConvergence: args[2], verticalAlignment: args[3], units: args[4], leftRightSwap: args[5], view3d: args[6], balance: args[7] } as Create3DGlassesOptions)
            : (() => {
                  throw new TypeError(`create3DGlasses: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).create3DGlasses(options));
    }

    /**
     * Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param edgeThickness Edge Thickness [range 0..200].
     * @param lightAngle Light Angle.
     * @param lightColor Light Color.
     * @param lightIntensity Light Intensity [range 0..1].
     *
     * @returns The configured effect model
     */
    static createBevelAlpha(edgeThickness: number | null, lightAngle: number | null, lightColor: Color4 | null, lightIntensity: number | null): Effect;
    /**
     * Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bevel Alpha` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createBevelAlpha(options: CreateBevelAlphaOptions): Effect;
    /**
     * Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bevel Alpha` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createBevelAlpha(...args: unknown[]): Effect {
        const options: CreateBevelAlphaOptions =
            args.length === 1 && isCreateBevelAlphaOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ edgeThickness: args[0], lightAngle: args[1], lightColor: args[2], lightIntensity: args[3] } as CreateBevelAlphaOptions)
            : (() => {
                  throw new TypeError(`createBevelAlpha: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).createBevelAlpha(options));
    }

    /**
     * Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param edgeThickness Edge Thickness [range 0..0.5].
     * @param lightAngle Light Angle.
     * @param lightColor Light Color.
     * @param lightIntensity Light Intensity [range 0..1].
     *
     * @returns The configured effect model
     */
    static createBevelEdges(edgeThickness: number | null, lightAngle: number | null, lightColor: Color4 | null, lightIntensity: number | null): Effect;
    /**
     * Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bevel Edges` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createBevelEdges(options: CreateBevelEdgesOptions): Effect;
    /**
     * Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bevel Edges` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createBevelEdges(...args: unknown[]): Effect {
        const options: CreateBevelEdgesOptions =
            args.length === 1 && isCreateBevelEdgesOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ edgeThickness: args[0], lightAngle: args[1], lightColor: args[2], lightIntensity: args[3] } as CreateBevelEdgesOptions)
            : (() => {
                  throw new TypeError(`createBevelEdges: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).createBevelEdges(options));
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
     * @returns The configured effect model
     */
    static createCylinderWrap(radius: number | null, position: Vector2 | null, positionZ: number | null, rotation: number | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, rotationOrder: number | null, render: number | null, lightIntensity: number | null, lightColor: Color4 | null, lightHeight: number | null, lightDirection: number | null, ambient: number | null, diffuse: number | null, specular: number | null, roughness: number | null, metal: number | null): Effect;
    /**
     * Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cylinder Wrap` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createCylinderWrap(options: CreateCylinderWrapOptions): Effect;
    /**
     * Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cylinder Wrap` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createCylinderWrap(...args: unknown[]): Effect {
        const options: CreateCylinderWrapOptions =
            args.length === 1 && isCreateCylinderWrapOptions(args[0])
            ? args[0]
            : args.length === 18
            ? ({ radius: args[0], position: args[1], positionZ: args[2], rotation: args[3], rotationX: args[4], rotationY: args[5], rotationZ: args[6], rotationOrder: args[7], render: args[8], lightIntensity: args[9], lightColor: args[10], lightHeight: args[11], lightDirection: args[12], ambient: args[13], diffuse: args[14], specular: args[15], roughness: args[16], metal: args[17] } as CreateCylinderWrapOptions)
            : (() => {
                  throw new TypeError(`createCylinderWrap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).createCylinderWrap(options));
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
     * @returns The configured effect model
     */
    static createDropShadow(color: Color4 | null, opacity: number | null, direction: number | null, distance: number | null, softness: number | null, shadowOnly: boolean | null): Effect;
    /**
     * Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Drop Shadow` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createDropShadow(options: CreateDropShadowOptions): Effect;
    /**
     * Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Drop Shadow` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createDropShadow(...args: unknown[]): Effect {
        const options: CreateDropShadowOptions =
            args.length === 1 && isCreateDropShadowOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ color: args[0], opacity: args[1], direction: args[2], distance: args[3], softness: args[4], shadowOnly: args[5] } as CreateDropShadowOptions)
            : (() => {
                  throw new TypeError(`createDropShadow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).createDropShadow(options));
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
     * @returns The configured effect model
     */
    static createEnvironmentMap(environment: number | null, mapping: number | null, horizontalPan: number | null, filterEnvironment: boolean | null, height: number | null): Effect;
    /**
     * Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Environment Map` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createEnvironmentMap(options: CreateEnvironmentMapOptions): Effect;
    /**
     * Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Environment Map` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createEnvironmentMap(...args: unknown[]): Effect {
        const options: CreateEnvironmentMapOptions =
            args.length === 1 && isCreateEnvironmentMapOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ environment: args[0], mapping: args[1], horizontalPan: args[2], filterEnvironment: args[3], height: args[4] } as CreateEnvironmentMapOptions)
            : (() => {
                  throw new TypeError(`createEnvironmentMap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).createEnvironmentMap(options));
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
     * @returns The configured effect model
     */
    static createRadialShadow(color: Color4 | null, opacity: number | null, lightSource: Vector2 | null, projectionDistance: number | null, softness: number | null, render: number | null, colorInfluence: number | null, shadowOnly: boolean | null, resizeLayer: boolean | null): Effect;
    /**
     * Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Shadow` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createRadialShadow(options: CreateRadialShadowOptions): Effect;
    /**
     * Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Shadow` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createRadialShadow(...args: unknown[]): Effect {
        const options: CreateRadialShadowOptions =
            args.length === 1 && isCreateRadialShadowOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ color: args[0], opacity: args[1], lightSource: args[2], projectionDistance: args[3], softness: args[4], render: args[5], colorInfluence: args[6], shadowOnly: args[7], resizeLayer: args[8] } as CreateRadialShadowOptions)
            : (() => {
                  throw new TypeError(`createRadialShadow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).createRadialShadow(options));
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
     * @returns The configured effect model
     */
    static createSphereWrap(radius: number | null, offset: Vector2 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, rotationOrder: number | null, render: number | null, lightIntensity: number | null, lightColor: Color4 | null, lightHeight: number | null, lightDirection: number | null, ambient: number | null, diffuse: number | null, specular: number | null, roughness: number | null, metal: number | null, reflective: number | null, reflectionMap: number | null, internalShadows: number | null, transparencyFalloff: number | null): Effect;
    /**
     * Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Sphere Wrap` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createSphereWrap(options: CreateSphereWrapOptions): Effect;
    /**
     * Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Sphere Wrap` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createSphereWrap(...args: unknown[]): Effect {
        const options: CreateSphereWrapOptions =
            args.length === 1 && isCreateSphereWrapOptions(args[0])
            ? args[0]
            : args.length === 20
            ? ({ radius: args[0], offset: args[1], rotationX: args[2], rotationY: args[3], rotationZ: args[4], rotationOrder: args[5], render: args[6], lightIntensity: args[7], lightColor: args[8], lightHeight: args[9], lightDirection: args[10], ambient: args[11], diffuse: args[12], specular: args[13], roughness: args[14], metal: args[15], reflective: args[16], reflectionMap: args[17], internalShadows: args[18], transparencyFalloff: args[19] } as CreateSphereWrapOptions)
            : (() => {
                  throw new TypeError(`createSphereWrap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).createSphereWrap(options));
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
     * @returns The configured effect model
     */
    static createSurfaceSpotlight(from: Vector2 | null, to: Vector2 | null, height: number | null, coneAngle: number | null, edgeSoftness: number | null, color: Color4 | null, intensity: number | null, render: number | null, gelLayer: number | null): Effect;
    /**
     * Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Surface Spotlight` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createSurfaceSpotlight(options: CreateSurfaceSpotlightOptions): Effect;
    /**
     * Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Surface Spotlight` Perspective effect.
     *
     * @returns The configured effect model
     */
    static createSurfaceSpotlight(...args: unknown[]): Effect {
        const options: CreateSurfaceSpotlightOptions =
            args.length === 1 && isCreateSurfaceSpotlightOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ from: args[0], to: args[1], height: args[2], coneAngle: args[3], edgeSoftness: args[4], color: args[5], intensity: args[6], render: args[7], gelLayer: args[8] } as CreateSurfaceSpotlightOptions)
            : (() => {
                  throw new TypeError(`createSurfaceSpotlight: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PerspectiveEffectsAPI(this.configuration).createSurfaceSpotlight(options));
    }
}
