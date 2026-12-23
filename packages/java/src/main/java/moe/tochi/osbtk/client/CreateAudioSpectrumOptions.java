package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Audio Spectrum` Generate effect.
 */
public final class CreateAudioSpectrumOptions {
    /**
     * Audio Duration (milliseconds) [range 1..30000].
     */
    public final Double audioDuration;
    /**
     * Audio Layer.
     */
    public final Integer audioLayer;
    /**
     * Audio Offset (milliseconds) [range -30000..30000].
     */
    public final Double audioOffset;
    /**
     * Blend Overlapping Colors.
     */
    public final Boolean blendOverlappingColors;
    /**
     * Color Symmetry.
     */
    public final Boolean colorSymmetry;
    /**
     * Composite On Original.
     */
    public final Boolean compositeOnOriginal;
    /**
     * Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
     */
    public final Long displayOptions;
    /**
     * Duration Averaging.
     */
    public final Boolean durationAveraging;
    /**
     * Dynamic Hue Phase.
     */
    public final Boolean dynamicHuePhase;
    /**
     * End Frequency [range 1..20000].
     */
    public final Double endFrequency;
    /**
     * End Point.
     */
    public final Vector2 endPoint;
    /**
     * Frequency bands [range 1..4096].
     */
    public final Double frequencyBands;
    /**
     * Hue Interpolation.
     */
    public final Double hueInterpolation;
    /**
     * Inside Color.
     */
    public final Color4 insideColor;
    /**
     * Maximum Height [range 0..10000].
     */
    public final Double maximumHeight;
    /**
     * Outside Color.
     */
    public final Color4 outsideColor;
    /**
     * Path.
     */
    public final Double path;
    /**
     * Side Options (0: Side A, 1: Side B, 2: Side A & B).
     */
    public final Long sideOptions;
    /**
     * Softness [range 0..100].
     */
    public final Double softness;
    /**
     * Start Frequency [range 1..20000].
     */
    public final Double startFrequency;
    /**
     * Start Point.
     */
    public final Vector2 startPoint;
    /**
     * Thickness [range 0..1000].
     */
    public final Double thickness;
    /**
     * Use Polar Path.
     */
    public final Boolean usePolarPath;

    private CreateAudioSpectrumOptions(Builder builder) {
        this.audioDuration = builder.audioDuration;
        this.audioLayer = builder.audioLayer;
        this.audioOffset = builder.audioOffset;
        this.blendOverlappingColors = builder.blendOverlappingColors;
        this.colorSymmetry = builder.colorSymmetry;
        this.compositeOnOriginal = builder.compositeOnOriginal;
        this.displayOptions = builder.displayOptions;
        this.durationAveraging = builder.durationAveraging;
        this.dynamicHuePhase = builder.dynamicHuePhase;
        this.endFrequency = builder.endFrequency;
        this.endPoint = builder.endPoint;
        this.frequencyBands = builder.frequencyBands;
        this.hueInterpolation = builder.hueInterpolation;
        this.insideColor = builder.insideColor;
        this.maximumHeight = builder.maximumHeight;
        this.outsideColor = builder.outsideColor;
        this.path = builder.path;
        this.sideOptions = builder.sideOptions;
        this.softness = builder.softness;
        this.startFrequency = builder.startFrequency;
        this.startPoint = builder.startPoint;
        this.thickness = builder.thickness;
        this.usePolarPath = builder.usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions() {
        this.audioDuration = null;
        this.audioLayer = null;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = null;
        this.endPoint = null;
        this.frequencyBands = null;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = null;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = null;
        this.startPoint = null;
        this.thickness = null;
        this.usePolarPath = null;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = null;
        this.endPoint = null;
        this.frequencyBands = null;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = null;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = null;
        this.startPoint = null;
        this.thickness = null;
        this.usePolarPath = null;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = null;
        this.endPoint = null;
        this.frequencyBands = null;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = null;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = null;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = null;
        this.endPoint = endPoint;
        this.frequencyBands = null;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = null;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = null;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = null;
        this.endPoint = endPoint;
        this.frequencyBands = null;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = null;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = null;
        this.endPoint = endPoint;
        this.frequencyBands = null;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = null;
        this.endPoint = endPoint;
        this.frequencyBands = null;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = null;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = null;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.sideOptions = null;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = null;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = null;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = blendOverlappingColors;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = null;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = null;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors, Double hueInterpolation) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = blendOverlappingColors;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = null;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = hueInterpolation;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = null;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors, Double hueInterpolation, Boolean dynamicHuePhase) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = blendOverlappingColors;
        this.colorSymmetry = null;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = dynamicHuePhase;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = hueInterpolation;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = null;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors, Double hueInterpolation, Boolean dynamicHuePhase, Boolean colorSymmetry) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = blendOverlappingColors;
        this.colorSymmetry = colorSymmetry;
        this.compositeOnOriginal = null;
        this.displayOptions = null;
        this.durationAveraging = null;
        this.dynamicHuePhase = dynamicHuePhase;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = hueInterpolation;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = null;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors, Double hueInterpolation, Boolean dynamicHuePhase, Boolean colorSymmetry, Long displayOptions) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = blendOverlappingColors;
        this.colorSymmetry = colorSymmetry;
        this.compositeOnOriginal = null;
        this.displayOptions = displayOptions;
        this.durationAveraging = null;
        this.dynamicHuePhase = dynamicHuePhase;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = hueInterpolation;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = null;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors, Double hueInterpolation, Boolean dynamicHuePhase, Boolean colorSymmetry, Long displayOptions, Long sideOptions) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = blendOverlappingColors;
        this.colorSymmetry = colorSymmetry;
        this.compositeOnOriginal = null;
        this.displayOptions = displayOptions;
        this.durationAveraging = null;
        this.dynamicHuePhase = dynamicHuePhase;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = hueInterpolation;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = sideOptions;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors, Double hueInterpolation, Boolean dynamicHuePhase, Boolean colorSymmetry, Long displayOptions, Long sideOptions, Boolean durationAveraging) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = blendOverlappingColors;
        this.colorSymmetry = colorSymmetry;
        this.compositeOnOriginal = null;
        this.displayOptions = displayOptions;
        this.durationAveraging = durationAveraging;
        this.dynamicHuePhase = dynamicHuePhase;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = hueInterpolation;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = sideOptions;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
    }

    /**
     * Creates options for `CreateAudioSpectrumOptions` with positional values.
     */
    public CreateAudioSpectrumOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors, Double hueInterpolation, Boolean dynamicHuePhase, Boolean colorSymmetry, Long displayOptions, Long sideOptions, Boolean durationAveraging, Boolean compositeOnOriginal) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.blendOverlappingColors = blendOverlappingColors;
        this.colorSymmetry = colorSymmetry;
        this.compositeOnOriginal = compositeOnOriginal;
        this.displayOptions = displayOptions;
        this.durationAveraging = durationAveraging;
        this.dynamicHuePhase = dynamicHuePhase;
        this.endFrequency = endFrequency;
        this.endPoint = endPoint;
        this.frequencyBands = frequencyBands;
        this.hueInterpolation = hueInterpolation;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.sideOptions = sideOptions;
        this.softness = softness;
        this.startFrequency = startFrequency;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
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
     * Builder for {@link CreateAudioSpectrumOptions}.
     */
    public static final class Builder {
        private Double audioDuration;
        private Integer audioLayer;
        private Double audioOffset;
        private Boolean blendOverlappingColors;
        private Boolean colorSymmetry;
        private Boolean compositeOnOriginal;
        private Long displayOptions;
        private Boolean durationAveraging;
        private Boolean dynamicHuePhase;
        private Double endFrequency;
        private Vector2 endPoint;
        private Double frequencyBands;
        private Double hueInterpolation;
        private Color4 insideColor;
        private Double maximumHeight;
        private Color4 outsideColor;
        private Double path;
        private Long sideOptions;
        private Double softness;
        private Double startFrequency;
        private Vector2 startPoint;
        private Double thickness;
        private Boolean usePolarPath;

        /**
         * Audio Duration (milliseconds) [range 1..30000].
         */
        public Builder audioDuration(Double value) {
            this.audioDuration = value;
            return this;
        }

        /**
         * Audio Layer.
         */
        public Builder audioLayer(Integer value) {
            this.audioLayer = value;
            return this;
        }

        /**
         * Audio Offset (milliseconds) [range -30000..30000].
         */
        public Builder audioOffset(Double value) {
            this.audioOffset = value;
            return this;
        }

        /**
         * Blend Overlapping Colors.
         */
        public Builder blendOverlappingColors(Boolean value) {
            this.blendOverlappingColors = value;
            return this;
        }

        /**
         * Color Symmetry.
         */
        public Builder colorSymmetry(Boolean value) {
            this.colorSymmetry = value;
            return this;
        }

        /**
         * Composite On Original.
         */
        public Builder compositeOnOriginal(Boolean value) {
            this.compositeOnOriginal = value;
            return this;
        }

        /**
         * Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
         */
        public Builder displayOptions(Long value) {
            this.displayOptions = value;
            return this;
        }

        /**
         * Duration Averaging.
         */
        public Builder durationAveraging(Boolean value) {
            this.durationAveraging = value;
            return this;
        }

        /**
         * Dynamic Hue Phase.
         */
        public Builder dynamicHuePhase(Boolean value) {
            this.dynamicHuePhase = value;
            return this;
        }

        /**
         * End Frequency [range 1..20000].
         */
        public Builder endFrequency(Double value) {
            this.endFrequency = value;
            return this;
        }

        /**
         * End Point.
         */
        public Builder endPoint(Vector2 value) {
            this.endPoint = value;
            return this;
        }

        /**
         * Frequency bands [range 1..4096].
         */
        public Builder frequencyBands(Double value) {
            this.frequencyBands = value;
            return this;
        }

        /**
         * Hue Interpolation.
         */
        public Builder hueInterpolation(Double value) {
            this.hueInterpolation = value;
            return this;
        }

        /**
         * Inside Color.
         */
        public Builder insideColor(Color4 value) {
            this.insideColor = value;
            return this;
        }

        /**
         * Maximum Height [range 0..10000].
         */
        public Builder maximumHeight(Double value) {
            this.maximumHeight = value;
            return this;
        }

        /**
         * Outside Color.
         */
        public Builder outsideColor(Color4 value) {
            this.outsideColor = value;
            return this;
        }

        /**
         * Path.
         */
        public Builder path(Double value) {
            this.path = value;
            return this;
        }

        /**
         * Side Options (0: Side A, 1: Side B, 2: Side A & B).
         */
        public Builder sideOptions(Long value) {
            this.sideOptions = value;
            return this;
        }

        /**
         * Softness [range 0..100].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Start Frequency [range 1..20000].
         */
        public Builder startFrequency(Double value) {
            this.startFrequency = value;
            return this;
        }

        /**
         * Start Point.
         */
        public Builder startPoint(Vector2 value) {
            this.startPoint = value;
            return this;
        }

        /**
         * Thickness [range 0..1000].
         */
        public Builder thickness(Double value) {
            this.thickness = value;
            return this;
        }

        /**
         * Use Polar Path.
         */
        public Builder usePolarPath(Boolean value) {
            this.usePolarPath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateAudioSpectrumOptions build() {
            return new CreateAudioSpectrumOptions(this);
        }
    }
}
