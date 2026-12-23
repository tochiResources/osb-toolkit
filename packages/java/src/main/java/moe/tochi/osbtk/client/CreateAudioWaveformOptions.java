package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Audio Waveform` Generate effect.
 */
public final class CreateAudioWaveformOptions {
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
     * Composite On Original.
     */
    public final Boolean compositeOnOriginal;
    /**
     * Displayed Samples [range 2..4096].
     */
    public final Double displayedSamples;
    /**
     * Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
     */
    public final Long displayOptions;
    /**
     * End Point.
     */
    public final Vector2 endPoint;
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
     * Random Seed (Analog) [range 1..10000].
     */
    public final Double randomSeed;
    /**
     * Softness [range 0..100].
     */
    public final Double softness;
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
    /**
     * Waveform Options (0: Mono, 1: Left, 2: Right).
     */
    public final Long waveformOptions;

    private CreateAudioWaveformOptions(Builder builder) {
        this.audioDuration = builder.audioDuration;
        this.audioLayer = builder.audioLayer;
        this.audioOffset = builder.audioOffset;
        this.compositeOnOriginal = builder.compositeOnOriginal;
        this.displayedSamples = builder.displayedSamples;
        this.displayOptions = builder.displayOptions;
        this.endPoint = builder.endPoint;
        this.insideColor = builder.insideColor;
        this.maximumHeight = builder.maximumHeight;
        this.outsideColor = builder.outsideColor;
        this.path = builder.path;
        this.randomSeed = builder.randomSeed;
        this.softness = builder.softness;
        this.startPoint = builder.startPoint;
        this.thickness = builder.thickness;
        this.usePolarPath = builder.usePolarPath;
        this.waveformOptions = builder.waveformOptions;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions() {
        this.audioDuration = null;
        this.audioLayer = null;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = null;
        this.displayOptions = null;
        this.endPoint = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = null;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = null;
        this.thickness = null;
        this.usePolarPath = null;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = null;
        this.displayOptions = null;
        this.endPoint = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = null;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = null;
        this.thickness = null;
        this.usePolarPath = null;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = null;
        this.displayOptions = null;
        this.endPoint = null;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = null;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = null;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = null;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = null;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = null;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = null;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = null;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = null;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = null;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight) {
        this.audioDuration = null;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = null;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = null;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = null;
        this.softness = softness;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Double randomSeed) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = null;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = randomSeed;
        this.softness = softness;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Double randomSeed, Color4 insideColor) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = null;
        this.path = path;
        this.randomSeed = randomSeed;
        this.softness = softness;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Double randomSeed, Color4 insideColor, Color4 outsideColor) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.randomSeed = randomSeed;
        this.softness = softness;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Double randomSeed, Color4 insideColor, Color4 outsideColor, Long waveformOptions) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = null;
        this.endPoint = endPoint;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.randomSeed = randomSeed;
        this.softness = softness;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = waveformOptions;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Double randomSeed, Color4 insideColor, Color4 outsideColor, Long waveformOptions, Long displayOptions) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = null;
        this.displayedSamples = displayedSamples;
        this.displayOptions = displayOptions;
        this.endPoint = endPoint;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.randomSeed = randomSeed;
        this.softness = softness;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = waveformOptions;
    }

    /**
     * Creates options for `CreateAudioWaveformOptions` with positional values.
     */
    public CreateAudioWaveformOptions(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Double randomSeed, Color4 insideColor, Color4 outsideColor, Long waveformOptions, Long displayOptions, Boolean compositeOnOriginal) {
        this.audioDuration = audioDuration;
        this.audioLayer = audioLayer;
        this.audioOffset = audioOffset;
        this.compositeOnOriginal = compositeOnOriginal;
        this.displayedSamples = displayedSamples;
        this.displayOptions = displayOptions;
        this.endPoint = endPoint;
        this.insideColor = insideColor;
        this.maximumHeight = maximumHeight;
        this.outsideColor = outsideColor;
        this.path = path;
        this.randomSeed = randomSeed;
        this.softness = softness;
        this.startPoint = startPoint;
        this.thickness = thickness;
        this.usePolarPath = usePolarPath;
        this.waveformOptions = waveformOptions;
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
     * Builder for {@link CreateAudioWaveformOptions}.
     */
    public static final class Builder {
        private Double audioDuration;
        private Integer audioLayer;
        private Double audioOffset;
        private Boolean compositeOnOriginal;
        private Double displayedSamples;
        private Long displayOptions;
        private Vector2 endPoint;
        private Color4 insideColor;
        private Double maximumHeight;
        private Color4 outsideColor;
        private Double path;
        private Double randomSeed;
        private Double softness;
        private Vector2 startPoint;
        private Double thickness;
        private Boolean usePolarPath;
        private Long waveformOptions;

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
         * Composite On Original.
         */
        public Builder compositeOnOriginal(Boolean value) {
            this.compositeOnOriginal = value;
            return this;
        }

        /**
         * Displayed Samples [range 2..4096].
         */
        public Builder displayedSamples(Double value) {
            this.displayedSamples = value;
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
         * End Point.
         */
        public Builder endPoint(Vector2 value) {
            this.endPoint = value;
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
         * Random Seed (Analog) [range 1..10000].
         */
        public Builder randomSeed(Double value) {
            this.randomSeed = value;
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
         * Waveform Options (0: Mono, 1: Left, 2: Right).
         */
        public Builder waveformOptions(Long value) {
            this.waveformOptions = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateAudioWaveformOptions build() {
            return new CreateAudioWaveformOptions(this);
        }
    }
}
