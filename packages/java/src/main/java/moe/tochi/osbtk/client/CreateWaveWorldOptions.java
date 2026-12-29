package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Wave World` Simulation effect.
 */
public final class CreateWaveWorldOptions {
    /**
     * Ground.
     */
    public final Integer groundGround;
    /**
     * Height [range 0..2].
     */
    public final Double groundHeight;
    /**
     * Steepness [range 0..2].
     */
    public final Double groundSteepness;
    /**
     * Wave Strength [range 0..1].
     */
    public final Double groundWaveStrength;
    /**
     * Brightness [range -1..2].
     */
    public final Double heightMapControlsBrightness;
    /**
     * Contrast [range 0..4].
     */
    public final Double heightMapControlsContrast;
    /**
     * Gamma Adjustment [range 0.01..10].
     */
    public final Double heightMapControlsGamma;
    /**
     * Render Dry Areas As (0: Solid, 1: Transparent).
     */
    public final Long heightMapControlsRenderDryAreasAs;
    /**
     * Transparency [range 0..1].
     */
    public final Double heightMapControlsTransparency;
    /**
     * Amplitude [range -5..5].
     */
    public final Double producer1Producer1Amplitude;
    /**
     * Angle.
     */
    public final Double producer1Producer1Angle;
    /**
     * Frequency [range 0..30].
     */
    public final Double producer1Producer1Frequency;
    /**
     * Height/Length [range 0..2].
     */
    public final Double producer1Producer1Length;
    /**
     * Phase.
     */
    public final Double producer1Producer1Phase;
    /**
     * Position.
     */
    public final Vector2 producer1Producer1Position;
    /**
     * Type (0: Ring, 1: Line).
     */
    public final Long producer1Producer1Type;
    /**
     * Width [range 0..2].
     */
    public final Double producer1Producer1Width;
    /**
     * Amplitude [range -5..5].
     */
    public final Double producer2Producer2Amplitude;
    /**
     * Angle.
     */
    public final Double producer2Producer2Angle;
    /**
     * Frequency [range 0..30].
     */
    public final Double producer2Producer2Frequency;
    /**
     * Height/Length [range 0..2].
     */
    public final Double producer2Producer2Length;
    /**
     * Phase.
     */
    public final Double producer2Producer2Phase;
    /**
     * Position.
     */
    public final Vector2 producer2Producer2Position;
    /**
     * Type (0: Ring, 1: Line).
     */
    public final Long producer2Producer2Type;
    /**
     * Width [range 0..2].
     */
    public final Double producer2Producer2Width;
    /**
     * Damping [range 0..5].
     */
    public final Double simulationDamping;
    /**
     * Grid Res Downsamples.
     */
    public final Boolean simulationGridResDownsamples;
    /**
     * Grid Resolution [range 1..400].
     */
    public final Double simulationGridResolution;
    /**
     * Pre-roll (seconds) [range 0..30].
     */
    public final Double simulationPreRoll;
    /**
     * Reflect Edges (0: None, 1: Left, 2: Top, 3: Right, 4: Bottom, 5: All).
     */
    public final Long simulationReflectEdges;
    /**
     * Wave Speed [range 0..5].
     */
    public final Double simulationWaveSpeed;
    /**
     * View (0: Wireframe Preview, 1: Height Map).
     */
    public final Long view;
    /**
     * Horizontal Rotation.
     */
    public final Double wireframeControlsHorizontalRotation;
    /**
     * Vertical Rotation [range 0..90].
     */
    public final Double wireframeControlsVerticalRotation;
    /**
     * Vertical Scale [range 0..10].
     */
    public final Double wireframeControlsVerticalScale;

    private CreateWaveWorldOptions(Builder builder) {
        this.groundGround = builder.groundGround;
        this.groundHeight = builder.groundHeight;
        this.groundSteepness = builder.groundSteepness;
        this.groundWaveStrength = builder.groundWaveStrength;
        this.heightMapControlsBrightness = builder.heightMapControlsBrightness;
        this.heightMapControlsContrast = builder.heightMapControlsContrast;
        this.heightMapControlsGamma = builder.heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = builder.heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = builder.heightMapControlsTransparency;
        this.producer1Producer1Amplitude = builder.producer1Producer1Amplitude;
        this.producer1Producer1Angle = builder.producer1Producer1Angle;
        this.producer1Producer1Frequency = builder.producer1Producer1Frequency;
        this.producer1Producer1Length = builder.producer1Producer1Length;
        this.producer1Producer1Phase = builder.producer1Producer1Phase;
        this.producer1Producer1Position = builder.producer1Producer1Position;
        this.producer1Producer1Type = builder.producer1Producer1Type;
        this.producer1Producer1Width = builder.producer1Producer1Width;
        this.producer2Producer2Amplitude = builder.producer2Producer2Amplitude;
        this.producer2Producer2Angle = builder.producer2Producer2Angle;
        this.producer2Producer2Frequency = builder.producer2Producer2Frequency;
        this.producer2Producer2Length = builder.producer2Producer2Length;
        this.producer2Producer2Phase = builder.producer2Producer2Phase;
        this.producer2Producer2Position = builder.producer2Producer2Position;
        this.producer2Producer2Type = builder.producer2Producer2Type;
        this.producer2Producer2Width = builder.producer2Producer2Width;
        this.simulationDamping = builder.simulationDamping;
        this.simulationGridResDownsamples = builder.simulationGridResDownsamples;
        this.simulationGridResolution = builder.simulationGridResolution;
        this.simulationPreRoll = builder.simulationPreRoll;
        this.simulationReflectEdges = builder.simulationReflectEdges;
        this.simulationWaveSpeed = builder.simulationWaveSpeed;
        this.view = builder.view;
        this.wireframeControlsHorizontalRotation = builder.wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = builder.wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = builder.wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions() {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = null;
        this.heightMapControlsContrast = null;
        this.heightMapControlsGamma = null;
        this.heightMapControlsRenderDryAreasAs = null;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = null;
        this.wireframeControlsHorizontalRotation = null;
        this.wireframeControlsVerticalRotation = null;
        this.wireframeControlsVerticalScale = null;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = null;
        this.heightMapControlsContrast = null;
        this.heightMapControlsGamma = null;
        this.heightMapControlsRenderDryAreasAs = null;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = null;
        this.wireframeControlsVerticalRotation = null;
        this.wireframeControlsVerticalScale = null;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = null;
        this.heightMapControlsContrast = null;
        this.heightMapControlsGamma = null;
        this.heightMapControlsRenderDryAreasAs = null;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = null;
        this.wireframeControlsVerticalScale = null;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = null;
        this.heightMapControlsContrast = null;
        this.heightMapControlsGamma = null;
        this.heightMapControlsRenderDryAreasAs = null;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = null;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = null;
        this.heightMapControlsContrast = null;
        this.heightMapControlsGamma = null;
        this.heightMapControlsRenderDryAreasAs = null;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = null;
        this.heightMapControlsGamma = null;
        this.heightMapControlsRenderDryAreasAs = null;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = null;
        this.heightMapControlsRenderDryAreasAs = null;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = null;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = null;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = null;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = null;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = null;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = null;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = null;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = null;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll) {
        this.groundGround = null;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround) {
        this.groundGround = groundGround;
        this.groundHeight = null;
        this.groundSteepness = null;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness) {
        this.groundGround = groundGround;
        this.groundHeight = null;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = null;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = null;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = null;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = null;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = null;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = null;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = null;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = null;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = null;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = null;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = null;
        this.producer2Producer2Type = producer2Producer2Type;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type, Vector2 producer2Producer2Position) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = null;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = producer2Producer2Position;
        this.producer2Producer2Type = producer2Producer2Type;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type, Vector2 producer2Producer2Position, Double producer2Producer2Length) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = producer2Producer2Length;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = producer2Producer2Position;
        this.producer2Producer2Type = producer2Producer2Type;
        this.producer2Producer2Width = null;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type, Vector2 producer2Producer2Position, Double producer2Producer2Length, Double producer2Producer2Width) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = null;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = producer2Producer2Length;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = producer2Producer2Position;
        this.producer2Producer2Type = producer2Producer2Type;
        this.producer2Producer2Width = producer2Producer2Width;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type, Vector2 producer2Producer2Position, Double producer2Producer2Length, Double producer2Producer2Width, Double producer2Producer2Angle) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = null;
        this.producer2Producer2Angle = producer2Producer2Angle;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = producer2Producer2Length;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = producer2Producer2Position;
        this.producer2Producer2Type = producer2Producer2Type;
        this.producer2Producer2Width = producer2Producer2Width;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type, Vector2 producer2Producer2Position, Double producer2Producer2Length, Double producer2Producer2Width, Double producer2Producer2Angle, Double producer2Producer2Amplitude) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = producer2Producer2Amplitude;
        this.producer2Producer2Angle = producer2Producer2Angle;
        this.producer2Producer2Frequency = null;
        this.producer2Producer2Length = producer2Producer2Length;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = producer2Producer2Position;
        this.producer2Producer2Type = producer2Producer2Type;
        this.producer2Producer2Width = producer2Producer2Width;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type, Vector2 producer2Producer2Position, Double producer2Producer2Length, Double producer2Producer2Width, Double producer2Producer2Angle, Double producer2Producer2Amplitude, Double producer2Producer2Frequency) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = producer2Producer2Amplitude;
        this.producer2Producer2Angle = producer2Producer2Angle;
        this.producer2Producer2Frequency = producer2Producer2Frequency;
        this.producer2Producer2Length = producer2Producer2Length;
        this.producer2Producer2Phase = null;
        this.producer2Producer2Position = producer2Producer2Position;
        this.producer2Producer2Type = producer2Producer2Type;
        this.producer2Producer2Width = producer2Producer2Width;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates options for `CreateWaveWorldOptions` with positional values.
     */
    public CreateWaveWorldOptions(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type, Vector2 producer2Producer2Position, Double producer2Producer2Length, Double producer2Producer2Width, Double producer2Producer2Angle, Double producer2Producer2Amplitude, Double producer2Producer2Frequency, Double producer2Producer2Phase) {
        this.groundGround = groundGround;
        this.groundHeight = groundHeight;
        this.groundSteepness = groundSteepness;
        this.groundWaveStrength = groundWaveStrength;
        this.heightMapControlsBrightness = heightMapControlsBrightness;
        this.heightMapControlsContrast = heightMapControlsContrast;
        this.heightMapControlsGamma = heightMapControlsGamma;
        this.heightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs;
        this.heightMapControlsTransparency = heightMapControlsTransparency;
        this.producer1Producer1Amplitude = producer1Producer1Amplitude;
        this.producer1Producer1Angle = producer1Producer1Angle;
        this.producer1Producer1Frequency = producer1Producer1Frequency;
        this.producer1Producer1Length = producer1Producer1Length;
        this.producer1Producer1Phase = producer1Producer1Phase;
        this.producer1Producer1Position = producer1Producer1Position;
        this.producer1Producer1Type = producer1Producer1Type;
        this.producer1Producer1Width = producer1Producer1Width;
        this.producer2Producer2Amplitude = producer2Producer2Amplitude;
        this.producer2Producer2Angle = producer2Producer2Angle;
        this.producer2Producer2Frequency = producer2Producer2Frequency;
        this.producer2Producer2Length = producer2Producer2Length;
        this.producer2Producer2Phase = producer2Producer2Phase;
        this.producer2Producer2Position = producer2Producer2Position;
        this.producer2Producer2Type = producer2Producer2Type;
        this.producer2Producer2Width = producer2Producer2Width;
        this.simulationDamping = simulationDamping;
        this.simulationGridResDownsamples = simulationGridResDownsamples;
        this.simulationGridResolution = simulationGridResolution;
        this.simulationPreRoll = simulationPreRoll;
        this.simulationReflectEdges = simulationReflectEdges;
        this.simulationWaveSpeed = simulationWaveSpeed;
        this.view = view;
        this.wireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation;
        this.wireframeControlsVerticalRotation = wireframeControlsVerticalRotation;
        this.wireframeControlsVerticalScale = wireframeControlsVerticalScale;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link CreateWaveWorldOptions}.
     */
    public static final class Builder {
        private Integer groundGround;
        private Double groundHeight;
        private Double groundSteepness;
        private Double groundWaveStrength;
        private Double heightMapControlsBrightness;
        private Double heightMapControlsContrast;
        private Double heightMapControlsGamma;
        private Long heightMapControlsRenderDryAreasAs;
        private Double heightMapControlsTransparency;
        private Double producer1Producer1Amplitude;
        private Double producer1Producer1Angle;
        private Double producer1Producer1Frequency;
        private Double producer1Producer1Length;
        private Double producer1Producer1Phase;
        private Vector2 producer1Producer1Position;
        private Long producer1Producer1Type;
        private Double producer1Producer1Width;
        private Double producer2Producer2Amplitude;
        private Double producer2Producer2Angle;
        private Double producer2Producer2Frequency;
        private Double producer2Producer2Length;
        private Double producer2Producer2Phase;
        private Vector2 producer2Producer2Position;
        private Long producer2Producer2Type;
        private Double producer2Producer2Width;
        private Double simulationDamping;
        private Boolean simulationGridResDownsamples;
        private Double simulationGridResolution;
        private Double simulationPreRoll;
        private Long simulationReflectEdges;
        private Double simulationWaveSpeed;
        private Long view;
        private Double wireframeControlsHorizontalRotation;
        private Double wireframeControlsVerticalRotation;
        private Double wireframeControlsVerticalScale;

        /**
         * Ground.
         */
        public Builder groundGround(Integer value) {
            this.groundGround = value;
            return this;
        }

        /**
         * Height [range 0..2].
         */
        public Builder groundHeight(Double value) {
            this.groundHeight = value;
            return this;
        }

        /**
         * Steepness [range 0..2].
         */
        public Builder groundSteepness(Double value) {
            this.groundSteepness = value;
            return this;
        }

        /**
         * Wave Strength [range 0..1].
         */
        public Builder groundWaveStrength(Double value) {
            this.groundWaveStrength = value;
            return this;
        }

        /**
         * Brightness [range -1..2].
         */
        public Builder heightMapControlsBrightness(Double value) {
            this.heightMapControlsBrightness = value;
            return this;
        }

        /**
         * Contrast [range 0..4].
         */
        public Builder heightMapControlsContrast(Double value) {
            this.heightMapControlsContrast = value;
            return this;
        }

        /**
         * Gamma Adjustment [range 0.01..10].
         */
        public Builder heightMapControlsGamma(Double value) {
            this.heightMapControlsGamma = value;
            return this;
        }

        /**
         * Render Dry Areas As (0: Solid, 1: Transparent).
         */
        public Builder heightMapControlsRenderDryAreasAs(Long value) {
            this.heightMapControlsRenderDryAreasAs = value;
            return this;
        }

        /**
         * Transparency [range 0..1].
         */
        public Builder heightMapControlsTransparency(Double value) {
            this.heightMapControlsTransparency = value;
            return this;
        }

        /**
         * Amplitude [range -5..5].
         */
        public Builder producer1Producer1Amplitude(Double value) {
            this.producer1Producer1Amplitude = value;
            return this;
        }

        /**
         * Angle.
         */
        public Builder producer1Producer1Angle(Double value) {
            this.producer1Producer1Angle = value;
            return this;
        }

        /**
         * Frequency [range 0..30].
         */
        public Builder producer1Producer1Frequency(Double value) {
            this.producer1Producer1Frequency = value;
            return this;
        }

        /**
         * Height/Length [range 0..2].
         */
        public Builder producer1Producer1Length(Double value) {
            this.producer1Producer1Length = value;
            return this;
        }

        /**
         * Phase.
         */
        public Builder producer1Producer1Phase(Double value) {
            this.producer1Producer1Phase = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder producer1Producer1Position(Vector2 value) {
            this.producer1Producer1Position = value;
            return this;
        }

        /**
         * Type (0: Ring, 1: Line).
         */
        public Builder producer1Producer1Type(Long value) {
            this.producer1Producer1Type = value;
            return this;
        }

        /**
         * Width [range 0..2].
         */
        public Builder producer1Producer1Width(Double value) {
            this.producer1Producer1Width = value;
            return this;
        }

        /**
         * Amplitude [range -5..5].
         */
        public Builder producer2Producer2Amplitude(Double value) {
            this.producer2Producer2Amplitude = value;
            return this;
        }

        /**
         * Angle.
         */
        public Builder producer2Producer2Angle(Double value) {
            this.producer2Producer2Angle = value;
            return this;
        }

        /**
         * Frequency [range 0..30].
         */
        public Builder producer2Producer2Frequency(Double value) {
            this.producer2Producer2Frequency = value;
            return this;
        }

        /**
         * Height/Length [range 0..2].
         */
        public Builder producer2Producer2Length(Double value) {
            this.producer2Producer2Length = value;
            return this;
        }

        /**
         * Phase.
         */
        public Builder producer2Producer2Phase(Double value) {
            this.producer2Producer2Phase = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder producer2Producer2Position(Vector2 value) {
            this.producer2Producer2Position = value;
            return this;
        }

        /**
         * Type (0: Ring, 1: Line).
         */
        public Builder producer2Producer2Type(Long value) {
            this.producer2Producer2Type = value;
            return this;
        }

        /**
         * Width [range 0..2].
         */
        public Builder producer2Producer2Width(Double value) {
            this.producer2Producer2Width = value;
            return this;
        }

        /**
         * Damping [range 0..5].
         */
        public Builder simulationDamping(Double value) {
            this.simulationDamping = value;
            return this;
        }

        /**
         * Grid Res Downsamples.
         */
        public Builder simulationGridResDownsamples(Boolean value) {
            this.simulationGridResDownsamples = value;
            return this;
        }

        /**
         * Grid Resolution [range 1..400].
         */
        public Builder simulationGridResolution(Double value) {
            this.simulationGridResolution = value;
            return this;
        }

        /**
         * Pre-roll (seconds) [range 0..30].
         */
        public Builder simulationPreRoll(Double value) {
            this.simulationPreRoll = value;
            return this;
        }

        /**
         * Reflect Edges (0: None, 1: Left, 2: Top, 3: Right, 4: Bottom, 5: All).
         */
        public Builder simulationReflectEdges(Long value) {
            this.simulationReflectEdges = value;
            return this;
        }

        /**
         * Wave Speed [range 0..5].
         */
        public Builder simulationWaveSpeed(Double value) {
            this.simulationWaveSpeed = value;
            return this;
        }

        /**
         * View (0: Wireframe Preview, 1: Height Map).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Horizontal Rotation.
         */
        public Builder wireframeControlsHorizontalRotation(Double value) {
            this.wireframeControlsHorizontalRotation = value;
            return this;
        }

        /**
         * Vertical Rotation [range 0..90].
         */
        public Builder wireframeControlsVerticalRotation(Double value) {
            this.wireframeControlsVerticalRotation = value;
            return this;
        }

        /**
         * Vertical Scale [range 0..10].
         */
        public Builder wireframeControlsVerticalScale(Double value) {
            this.wireframeControlsVerticalScale = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateWaveWorldOptions build() {
            return new CreateWaveWorldOptions(this);
        }
    }
}
