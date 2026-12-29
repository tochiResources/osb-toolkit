package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Timecode` Text effect.
 */
public final class CreateTimecodeOptions {
    /**
     * Box Color.
     */
    public final Color4 boxColor;
    /**
     * Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)).
     */
    public final Long displayFormat;
    /**
     * Drop Frame.
     */
    public final Boolean dropFrame;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Composite on Original.
     */
    public final Boolean renderOnOriginal;
    /**
     * Show Box.
     */
    public final Boolean showBox;
    /**
     * Starting Frame [range -1000000..1000000].
     */
    public final Double startingFrame;
    /**
     * Text Color.
     */
    public final Color4 textColor;
    /**
     * Text Position.
     */
    public final Vector2 textPosition;
    /**
     * Text Size [range 0..512].
     */
    public final Double textSize;
    /**
     * Time Source (0: Layer Source, 1: Composition, 2: Custom).
     */
    public final Long timeSource;
    /**
     * Time Units [range 1..120].
     */
    public final Double timeUnits;

    private CreateTimecodeOptions(Builder builder) {
        this.boxColor = builder.boxColor;
        this.displayFormat = builder.displayFormat;
        this.dropFrame = builder.dropFrame;
        this.opacity = builder.opacity;
        this.renderOnOriginal = builder.renderOnOriginal;
        this.showBox = builder.showBox;
        this.startingFrame = builder.startingFrame;
        this.textColor = builder.textColor;
        this.textPosition = builder.textPosition;
        this.textSize = builder.textSize;
        this.timeSource = builder.timeSource;
        this.timeUnits = builder.timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions() {
        this.boxColor = null;
        this.displayFormat = null;
        this.dropFrame = null;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = null;
        this.textColor = null;
        this.textPosition = null;
        this.textSize = null;
        this.timeSource = null;
        this.timeUnits = null;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = null;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = null;
        this.textColor = null;
        this.textPosition = null;
        this.textSize = null;
        this.timeSource = null;
        this.timeUnits = null;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = null;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = null;
        this.textColor = null;
        this.textPosition = null;
        this.textSize = null;
        this.timeSource = timeSource;
        this.timeUnits = null;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = null;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = null;
        this.textColor = null;
        this.textPosition = null;
        this.textSize = null;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = null;
        this.textColor = null;
        this.textPosition = null;
        this.textSize = null;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = startingFrame;
        this.textColor = null;
        this.textPosition = null;
        this.textSize = null;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame, Vector2 textPosition) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = startingFrame;
        this.textColor = null;
        this.textPosition = textPosition;
        this.textSize = null;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame, Vector2 textPosition, Double textSize) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = startingFrame;
        this.textColor = null;
        this.textPosition = textPosition;
        this.textSize = textSize;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame, Vector2 textPosition, Double textSize, Color4 textColor) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = null;
        this.startingFrame = startingFrame;
        this.textColor = textColor;
        this.textPosition = textPosition;
        this.textSize = textSize;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame, Vector2 textPosition, Double textSize, Color4 textColor, Boolean showBox) {
        this.boxColor = null;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = showBox;
        this.startingFrame = startingFrame;
        this.textColor = textColor;
        this.textPosition = textPosition;
        this.textSize = textSize;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame, Vector2 textPosition, Double textSize, Color4 textColor, Boolean showBox, Color4 boxColor) {
        this.boxColor = boxColor;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = null;
        this.renderOnOriginal = null;
        this.showBox = showBox;
        this.startingFrame = startingFrame;
        this.textColor = textColor;
        this.textPosition = textPosition;
        this.textSize = textSize;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame, Vector2 textPosition, Double textSize, Color4 textColor, Boolean showBox, Color4 boxColor, Double opacity) {
        this.boxColor = boxColor;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = opacity;
        this.renderOnOriginal = null;
        this.showBox = showBox;
        this.startingFrame = startingFrame;
        this.textColor = textColor;
        this.textPosition = textPosition;
        this.textSize = textSize;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
    }

    /**
     * Creates options for `CreateTimecodeOptions` with positional values.
     */
    public CreateTimecodeOptions(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame, Vector2 textPosition, Double textSize, Color4 textColor, Boolean showBox, Color4 boxColor, Double opacity, Boolean renderOnOriginal) {
        this.boxColor = boxColor;
        this.displayFormat = displayFormat;
        this.dropFrame = dropFrame;
        this.opacity = opacity;
        this.renderOnOriginal = renderOnOriginal;
        this.showBox = showBox;
        this.startingFrame = startingFrame;
        this.textColor = textColor;
        this.textPosition = textPosition;
        this.textSize = textSize;
        this.timeSource = timeSource;
        this.timeUnits = timeUnits;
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
     * Builder for {@link CreateTimecodeOptions}.
     */
    public static final class Builder {
        private Color4 boxColor;
        private Long displayFormat;
        private Boolean dropFrame;
        private Double opacity;
        private Boolean renderOnOriginal;
        private Boolean showBox;
        private Double startingFrame;
        private Color4 textColor;
        private Vector2 textPosition;
        private Double textSize;
        private Long timeSource;
        private Double timeUnits;

        /**
         * Box Color.
         */
        public Builder boxColor(Color4 value) {
            this.boxColor = value;
            return this;
        }

        /**
         * Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)).
         */
        public Builder displayFormat(Long value) {
            this.displayFormat = value;
            return this;
        }

        /**
         * Drop Frame.
         */
        public Builder dropFrame(Boolean value) {
            this.dropFrame = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Composite on Original.
         */
        public Builder renderOnOriginal(Boolean value) {
            this.renderOnOriginal = value;
            return this;
        }

        /**
         * Show Box.
         */
        public Builder showBox(Boolean value) {
            this.showBox = value;
            return this;
        }

        /**
         * Starting Frame [range -1000000..1000000].
         */
        public Builder startingFrame(Double value) {
            this.startingFrame = value;
            return this;
        }

        /**
         * Text Color.
         */
        public Builder textColor(Color4 value) {
            this.textColor = value;
            return this;
        }

        /**
         * Text Position.
         */
        public Builder textPosition(Vector2 value) {
            this.textPosition = value;
            return this;
        }

        /**
         * Text Size [range 0..512].
         */
        public Builder textSize(Double value) {
            this.textSize = value;
            return this;
        }

        /**
         * Time Source (0: Layer Source, 1: Composition, 2: Custom).
         */
        public Builder timeSource(Long value) {
            this.timeSource = value;
            return this;
        }

        /**
         * Time Units [range 1..120].
         */
        public Builder timeUnits(Double value) {
            this.timeUnits = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTimecodeOptions build() {
            return new CreateTimecodeOptions(this);
        }
    }
}
