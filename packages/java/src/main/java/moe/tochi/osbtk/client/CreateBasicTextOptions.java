package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Basic Text` Obsolete effect.
 */
public final class CreateBasicTextOptions {
    /**
     * Alignment (0: Left, 1: Center, 2: Right).
     */
    public final Long alignment;
    /**
     * Composite On Original.
     */
    public final Boolean compositeOnOriginal;
    /**
     * Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     */
    public final Long fillAndStrokeDisplayOptions;
    /**
     * Fill Color.
     */
    public final Color4 fillAndStrokeFillColor;
    /**
     * Stroke Color.
     */
    public final Color4 fillAndStrokeStrokeColor;
    /**
     * Stroke Width [range 0..50].
     */
    public final Double fillAndStrokeStrokeWidth;
    /**
     * Line Spacing [range 0..1000].
     */
    public final Double lineSpacing;
    /**
     * Position.
     */
    public final Vector2 position;
    /**
     * Size [range 0..512].
     */
    public final Double size;
    /**
     * Text.
     */
    public final String text;
    /**
     * Tracking [range -100..100].
     */
    public final Double tracking;

    private CreateBasicTextOptions(Builder builder) {
        this.alignment = builder.alignment;
        this.compositeOnOriginal = builder.compositeOnOriginal;
        this.fillAndStrokeDisplayOptions = builder.fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = builder.fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = builder.fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = builder.fillAndStrokeStrokeWidth;
        this.lineSpacing = builder.lineSpacing;
        this.position = builder.position;
        this.size = builder.size;
        this.text = builder.text;
        this.tracking = builder.tracking;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions() {
        this.alignment = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.lineSpacing = null;
        this.position = null;
        this.size = null;
        this.text = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text) {
        this.alignment = null;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.lineSpacing = null;
        this.position = null;
        this.size = null;
        this.text = text;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.lineSpacing = null;
        this.position = null;
        this.size = null;
        this.text = text;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.lineSpacing = null;
        this.position = position;
        this.size = null;
        this.text = text;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.lineSpacing = null;
        this.position = position;
        this.size = null;
        this.text = text;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.lineSpacing = null;
        this.position = position;
        this.size = null;
        this.text = text;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = null;
        this.lineSpacing = null;
        this.position = position;
        this.size = null;
        this.text = text;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.lineSpacing = null;
        this.position = position;
        this.size = null;
        this.text = text;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.lineSpacing = null;
        this.position = position;
        this.size = size;
        this.text = text;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size, Double tracking) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.lineSpacing = null;
        this.position = position;
        this.size = size;
        this.text = text;
        this.tracking = tracking;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size, Double tracking, Double lineSpacing) {
        this.alignment = alignment;
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.lineSpacing = lineSpacing;
        this.position = position;
        this.size = size;
        this.text = text;
        this.tracking = tracking;
    }

    /**
     * Creates options for `CreateBasicTextOptions` with positional values.
     */
    public CreateBasicTextOptions(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size, Double tracking, Double lineSpacing, Boolean compositeOnOriginal) {
        this.alignment = alignment;
        this.compositeOnOriginal = compositeOnOriginal;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.lineSpacing = lineSpacing;
        this.position = position;
        this.size = size;
        this.text = text;
        this.tracking = tracking;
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
     * Builder for {@link CreateBasicTextOptions}.
     */
    public static final class Builder {
        private Long alignment;
        private Boolean compositeOnOriginal;
        private Long fillAndStrokeDisplayOptions;
        private Color4 fillAndStrokeFillColor;
        private Color4 fillAndStrokeStrokeColor;
        private Double fillAndStrokeStrokeWidth;
        private Double lineSpacing;
        private Vector2 position;
        private Double size;
        private String text;
        private Double tracking;

        /**
         * Alignment (0: Left, 1: Center, 2: Right).
         */
        public Builder alignment(Long value) {
            this.alignment = value;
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
         * Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
         */
        public Builder fillAndStrokeDisplayOptions(Long value) {
            this.fillAndStrokeDisplayOptions = value;
            return this;
        }

        /**
         * Fill Color.
         */
        public Builder fillAndStrokeFillColor(Color4 value) {
            this.fillAndStrokeFillColor = value;
            return this;
        }

        /**
         * Stroke Color.
         */
        public Builder fillAndStrokeStrokeColor(Color4 value) {
            this.fillAndStrokeStrokeColor = value;
            return this;
        }

        /**
         * Stroke Width [range 0..50].
         */
        public Builder fillAndStrokeStrokeWidth(Double value) {
            this.fillAndStrokeStrokeWidth = value;
            return this;
        }

        /**
         * Line Spacing [range 0..1000].
         */
        public Builder lineSpacing(Double value) {
            this.lineSpacing = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        /**
         * Size [range 0..512].
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Text.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * Tracking [range -100..100].
         */
        public Builder tracking(Double value) {
            this.tracking = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBasicTextOptions build() {
            return new CreateBasicTextOptions(this);
        }
    }
}
