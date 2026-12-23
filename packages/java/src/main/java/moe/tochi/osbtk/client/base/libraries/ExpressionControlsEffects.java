package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ExpressionControlsEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Create3DPointControlRequest;
import moe.tochi.osbtk.model.CreateAngleControlRequest;
import moe.tochi.osbtk.model.CreateCheckboxControlRequest;
import moe.tochi.osbtk.model.CreateColorControlRequest;
import moe.tochi.osbtk.model.CreateDropdownMenuControlRequest;
import moe.tochi.osbtk.model.CreateLayerControlRequest;
import moe.tochi.osbtk.model.CreatePointControlRequest;
import moe.tochi.osbtk.model.CreateSliderControlRequest;
import moe.tochi.osbtk.model.CreateStereo3DControlsRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.Create3DPointControlOptions;
import moe.tochi.osbtk.client.CreateAngleControlOptions;
import moe.tochi.osbtk.client.CreateCheckboxControlOptions;
import moe.tochi.osbtk.client.CreateColorControlOptions;
import moe.tochi.osbtk.client.CreateDropdownMenuControlOptions;
import moe.tochi.osbtk.client.CreateLayerControlOptions;
import moe.tochi.osbtk.client.CreatePointControlOptions;
import moe.tochi.osbtk.client.CreateSliderControlOptions;
import moe.tochi.osbtk.client.CreateStereo3DControlsOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `ExpressionControlsEffects` base client.
 */
public abstract class ExpressionControlsEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param point 3D Point.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DPointControl(Vector3 point) throws ApiException {
        return create3DPointControl(Create3DPointControlOptions.builder().point(point).build());
    }

    /**
     * Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Point Control` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create3DPointControl(Create3DPointControlOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).create3DPointControl(new Create3DPointControlRequest()
            .point(options.point));
    }

    /**
     * Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param angle Angle.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAngleControl(Double angle) throws ApiException {
        return createAngleControl(CreateAngleControlOptions.builder().angle(angle).build());
    }

    /**
     * Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Angle Control` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAngleControl(CreateAngleControlOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).createAngleControl(new CreateAngleControlRequest()
            .angle(options.angle));
    }

    /**
     * Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param checkbox Checkbox.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCheckboxControl(Boolean checkbox) throws ApiException {
        return createCheckboxControl(CreateCheckboxControlOptions.builder().checkbox(checkbox).build());
    }

    /**
     * Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Checkbox Control` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCheckboxControl(CreateCheckboxControlOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).createCheckboxControl(new CreateCheckboxControlRequest()
            .checkbox(options.checkbox));
    }

    /**
     * Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param color Color.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorControl(Color4 color) throws ApiException {
        return createColorControl(CreateColorControlOptions.builder().color(color).build());
    }

    /**
     * Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Control` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorControl(CreateColorControlOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).createColorControl(new CreateColorControlRequest()
            .color(options.color));
    }

    /**
     * Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param menu Menu (0: Item 1, 1: Item 2, 2: Item 3).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDropdownMenuControl(Long menu) throws ApiException {
        return createDropdownMenuControl(CreateDropdownMenuControlOptions.builder().menu(menu).build());
    }

    /**
     * Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dropdown Menu Control` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDropdownMenuControl(CreateDropdownMenuControlOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).createDropdownMenuControl(new CreateDropdownMenuControlRequest()
            .menu(options.menu));
    }

    /**
     * Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param layer Layer.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLayerControl(Integer layer) throws ApiException {
        return createLayerControl(CreateLayerControlOptions.builder().layer(layer).build());
    }

    /**
     * Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Layer Control` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLayerControl(CreateLayerControlOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).createLayerControl(new CreateLayerControlRequest()
            .layer(options.layer));
    }

    /**
     * Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param point Point.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPointControl(Vector2 point) throws ApiException {
        return createPointControl(CreatePointControlOptions.builder().point(point).build());
    }

    /**
     * Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Point Control` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPointControl(CreatePointControlOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).createPointControl(new CreatePointControlRequest()
            .point(options.point));
    }

    /**
     * Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param slider Slider [range -1000000..1000000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSliderControl(Double slider) throws ApiException {
        return createSliderControl(CreateSliderControlOptions.builder().slider(slider).build());
    }

    /**
     * Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Slider Control` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSliderControl(CreateSliderControlOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).createSliderControl(new CreateSliderControlRequest()
            .slider(options.slider));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStereo3DControls(Long configuration, Double sceneDepth, Boolean convergence, Long convergenceOf, Double zOffset) throws ApiException {
        return createStereo3DControls(CreateStereo3DControlsOptions.builder().configuration(configuration).sceneDepth(sceneDepth).convergence(convergence).convergenceOf(convergenceOf).zOffset(zOffset).build());
    }

    /**
     * Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stereo 3D Controls` Expression Controls effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStereo3DControls(CreateStereo3DControlsOptions options) throws ApiException {
        return new ExpressionControlsEffectsAPI(configuration()).createStereo3DControls(new CreateStereo3DControlsRequest()
            ._configuration(options.configuration)
            .convergence(options.convergence)
            .convergenceOf(options.convergenceOf)
            .sceneDepth(options.sceneDepth)
            .zOffset(options.zOffset));
    }
}
