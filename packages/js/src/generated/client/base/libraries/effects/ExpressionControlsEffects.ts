import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { ExpressionControlsEffectsAPI } from '../../../../api/effects/ExpressionControlsEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Create3DPointControlOptions, CreateAngleControlOptions, CreateCheckboxControlOptions, CreateColorControlOptions, CreateDropdownMenuControlOptions, CreateLayerControlOptions, CreatePointControlOptions, CreateSliderControlOptions, CreateStereo3DControlsOptions } from '../../../options';
import { isCreate3DPointControlOptions, isCreateAngleControlOptions, isCreateCheckboxControlOptions, isCreateColorControlOptions, isCreateDropdownMenuControlOptions, isCreateLayerControlOptions, isCreatePointControlOptions, isCreateSliderControlOptions, isCreateStereo3DControlsOptions } from '../../../options';

/**
 * The stateless osbClient `ExpressionControlsEffects` base client.
 */
export abstract class ExpressionControlsEffects {
    /** The stateless native bridge configuration resolved by the `ExpressionControlsEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ExpressionControlsEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `ExpressionControlsEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ExpressionControlsEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param point 3D Point.
     *
     * @returns The configured effect model
     */
    static create3DPointControl(point: Vector3 | null): Effect;
    /**
     * Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Point Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static create3DPointControl(options: Create3DPointControlOptions): Effect;
    /**
     * Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Point Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static create3DPointControl(...args: unknown[]): Effect {
        const options: Create3DPointControlOptions =
            args.length === 1 && isCreate3DPointControlOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ point: args[0] } as Create3DPointControlOptions)
            : (() => {
                  throw new TypeError(`create3DPointControl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).create3DPointControl(options));
    }

    /**
     * Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param angle Angle.
     *
     * @returns The configured effect model
     */
    static createAngleControl(angle: number | null): Effect;
    /**
     * Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Angle Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createAngleControl(options: CreateAngleControlOptions): Effect;
    /**
     * Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Angle Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createAngleControl(...args: unknown[]): Effect {
        const options: CreateAngleControlOptions =
            args.length === 1 && isCreateAngleControlOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as CreateAngleControlOptions)
            : (() => {
                  throw new TypeError(`createAngleControl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).createAngleControl(options));
    }

    /**
     * Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param checkbox Checkbox.
     *
     * @returns The configured effect model
     */
    static createCheckboxControl(checkbox: boolean | null): Effect;
    /**
     * Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Checkbox Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createCheckboxControl(options: CreateCheckboxControlOptions): Effect;
    /**
     * Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Checkbox Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createCheckboxControl(...args: unknown[]): Effect {
        const options: CreateCheckboxControlOptions =
            args.length === 1 && isCreateCheckboxControlOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ checkbox: args[0] } as CreateCheckboxControlOptions)
            : (() => {
                  throw new TypeError(`createCheckboxControl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).createCheckboxControl(options));
    }

    /**
     * Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param color Color.
     *
     * @returns The configured effect model
     */
    static createColorControl(color: Color4 | null): Effect;
    /**
     * Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createColorControl(options: CreateColorControlOptions): Effect;
    /**
     * Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createColorControl(...args: unknown[]): Effect {
        const options: CreateColorControlOptions =
            args.length === 1 && isCreateColorControlOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as CreateColorControlOptions)
            : (() => {
                  throw new TypeError(`createColorControl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).createColorControl(options));
    }

    /**
     * Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param menu Menu (0: Item 1, 1: Item 2, 2: Item 3).
     *
     * @returns The configured effect model
     */
    static createDropdownMenuControl(menu: number | null): Effect;
    /**
     * Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dropdown Menu Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createDropdownMenuControl(options: CreateDropdownMenuControlOptions): Effect;
    /**
     * Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dropdown Menu Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createDropdownMenuControl(...args: unknown[]): Effect {
        const options: CreateDropdownMenuControlOptions =
            args.length === 1 && isCreateDropdownMenuControlOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ menu: args[0] } as CreateDropdownMenuControlOptions)
            : (() => {
                  throw new TypeError(`createDropdownMenuControl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).createDropdownMenuControl(options));
    }

    /**
     * Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param layer Layer.
     *
     * @returns The configured effect model
     */
    static createLayerControl(layer: number | null): Effect;
    /**
     * Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Layer Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createLayerControl(options: CreateLayerControlOptions): Effect;
    /**
     * Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Layer Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createLayerControl(...args: unknown[]): Effect {
        const options: CreateLayerControlOptions =
            args.length === 1 && isCreateLayerControlOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ layer: args[0] } as CreateLayerControlOptions)
            : (() => {
                  throw new TypeError(`createLayerControl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).createLayerControl(options));
    }

    /**
     * Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param point Point.
     *
     * @returns The configured effect model
     */
    static createPointControl(point: Vector2 | null): Effect;
    /**
     * Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Point Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createPointControl(options: CreatePointControlOptions): Effect;
    /**
     * Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Point Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createPointControl(...args: unknown[]): Effect {
        const options: CreatePointControlOptions =
            args.length === 1 && isCreatePointControlOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ point: args[0] } as CreatePointControlOptions)
            : (() => {
                  throw new TypeError(`createPointControl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).createPointControl(options));
    }

    /**
     * Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param slider Slider [range -1000000..1000000].
     *
     * @returns The configured effect model
     */
    static createSliderControl(slider: number | null): Effect;
    /**
     * Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Slider Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createSliderControl(options: CreateSliderControlOptions): Effect;
    /**
     * Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Slider Control` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createSliderControl(...args: unknown[]): Effect {
        const options: CreateSliderControlOptions =
            args.length === 1 && isCreateSliderControlOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ slider: args[0] } as CreateSliderControlOptions)
            : (() => {
                  throw new TypeError(`createSliderControl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).createSliderControl(options));
    }

    /**
     * Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param configuration Configuration (0: Stereo Pair (Left & Right), 1: Center & Right, 2: Center & Left).
     * @param sceneDepth Stereo Scene Depth [range 0..100].
     * @param convergence Enable Convergence.
     * @param convergenceOf Convergence Of (0: Camera Point of Interest, 1: Camera Zoom Plane).
     * @param zOffset Convergence Z Offset [range -100000..100000].
     *
     * @returns The configured effect model
     */
    static createStereo3DControls(configuration: number | null, sceneDepth: number | null, convergence: boolean | null, convergenceOf: number | null, zOffset: number | null): Effect;
    /**
     * Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stereo 3D Controls` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createStereo3DControls(options: CreateStereo3DControlsOptions): Effect;
    /**
     * Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stereo 3D Controls` Expression Controls effect.
     *
     * @returns The configured effect model
     */
    static createStereo3DControls(...args: unknown[]): Effect {
        const options: CreateStereo3DControlsOptions =
            args.length === 1 && isCreateStereo3DControlsOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ configuration: args[0], sceneDepth: args[1], convergence: args[2], convergenceOf: args[3], zOffset: args[4] } as CreateStereo3DControlsOptions)
            : (() => {
                  throw new TypeError(`createStereo3DControls: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ExpressionControlsEffectsAPI(this.configuration).createStereo3DControls(options));
    }
}
