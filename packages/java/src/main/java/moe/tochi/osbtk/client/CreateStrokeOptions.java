package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Stroke` Generate effect.
 */
public final class CreateStrokeOptions {
    /**
     * All Masks.
     */
    public final Boolean allMasks;
    /**
     * Brush Hardness [range 0..100].
     */
    public final Double brushHardness;
    /**
     * Brush Size [range 0..200].
     */
    public final Double brushSize;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * End [range 0..100].
     */
    public final Double end;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     */
    public final Long paintStyle;
    /**
     * Path.
     */
    public final Double path;
    /**
     * Spacing [range 0..100].
     */
    public final Double spacing;
    /**
     * Start [range 0..100].
     */
    public final Double start;
    /**
     * Stroke Sequentially.
     */
    public final Boolean strokeSequentially;

    private CreateStrokeOptions(Builder builder) {
        this.allMasks = builder.allMasks;
        this.brushHardness = builder.brushHardness;
        this.brushSize = builder.brushSize;
        this.color = builder.color;
        this.end = builder.end;
        this.opacity = builder.opacity;
        this.paintStyle = builder.paintStyle;
        this.path = builder.path;
        this.spacing = builder.spacing;
        this.start = builder.start;
        this.strokeSequentially = builder.strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions() {
        this.allMasks = null;
        this.brushHardness = null;
        this.brushSize = null;
        this.color = null;
        this.end = null;
        this.opacity = null;
        this.paintStyle = null;
        this.path = null;
        this.spacing = null;
        this.start = null;
        this.strokeSequentially = null;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path) {
        this.allMasks = null;
        this.brushHardness = null;
        this.brushSize = null;
        this.color = null;
        this.end = null;
        this.opacity = null;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = null;
        this.strokeSequentially = null;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks) {
        this.allMasks = allMasks;
        this.brushHardness = null;
        this.brushSize = null;
        this.color = null;
        this.end = null;
        this.opacity = null;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = null;
        this.strokeSequentially = null;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially) {
        this.allMasks = allMasks;
        this.brushHardness = null;
        this.brushSize = null;
        this.color = null;
        this.end = null;
        this.opacity = null;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = null;
        this.strokeSequentially = strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color) {
        this.allMasks = allMasks;
        this.brushHardness = null;
        this.brushSize = null;
        this.color = color;
        this.end = null;
        this.opacity = null;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = null;
        this.strokeSequentially = strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color, Double brushSize) {
        this.allMasks = allMasks;
        this.brushHardness = null;
        this.brushSize = brushSize;
        this.color = color;
        this.end = null;
        this.opacity = null;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = null;
        this.strokeSequentially = strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color, Double brushSize, Double brushHardness) {
        this.allMasks = allMasks;
        this.brushHardness = brushHardness;
        this.brushSize = brushSize;
        this.color = color;
        this.end = null;
        this.opacity = null;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = null;
        this.strokeSequentially = strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color, Double brushSize, Double brushHardness, Double opacity) {
        this.allMasks = allMasks;
        this.brushHardness = brushHardness;
        this.brushSize = brushSize;
        this.color = color;
        this.end = null;
        this.opacity = opacity;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = null;
        this.strokeSequentially = strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color, Double brushSize, Double brushHardness, Double opacity, Double start) {
        this.allMasks = allMasks;
        this.brushHardness = brushHardness;
        this.brushSize = brushSize;
        this.color = color;
        this.end = null;
        this.opacity = opacity;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = start;
        this.strokeSequentially = strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color, Double brushSize, Double brushHardness, Double opacity, Double start, Double end) {
        this.allMasks = allMasks;
        this.brushHardness = brushHardness;
        this.brushSize = brushSize;
        this.color = color;
        this.end = end;
        this.opacity = opacity;
        this.paintStyle = null;
        this.path = path;
        this.spacing = null;
        this.start = start;
        this.strokeSequentially = strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color, Double brushSize, Double brushHardness, Double opacity, Double start, Double end, Double spacing) {
        this.allMasks = allMasks;
        this.brushHardness = brushHardness;
        this.brushSize = brushSize;
        this.color = color;
        this.end = end;
        this.opacity = opacity;
        this.paintStyle = null;
        this.path = path;
        this.spacing = spacing;
        this.start = start;
        this.strokeSequentially = strokeSequentially;
    }

    /**
     * Creates options for `CreateStrokeOptions` with positional values.
     */
    public CreateStrokeOptions(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color, Double brushSize, Double brushHardness, Double opacity, Double start, Double end, Double spacing, Long paintStyle) {
        this.allMasks = allMasks;
        this.brushHardness = brushHardness;
        this.brushSize = brushSize;
        this.color = color;
        this.end = end;
        this.opacity = opacity;
        this.paintStyle = paintStyle;
        this.path = path;
        this.spacing = spacing;
        this.start = start;
        this.strokeSequentially = strokeSequentially;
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
     * Builder for {@link CreateStrokeOptions}.
     */
    public static final class Builder {
        private Boolean allMasks;
        private Double brushHardness;
        private Double brushSize;
        private Color4 color;
        private Double end;
        private Double opacity;
        private Long paintStyle;
        private Double path;
        private Double spacing;
        private Double start;
        private Boolean strokeSequentially;

        /**
         * All Masks.
         */
        public Builder allMasks(Boolean value) {
            this.allMasks = value;
            return this;
        }

        /**
         * Brush Hardness [range 0..100].
         */
        public Builder brushHardness(Double value) {
            this.brushHardness = value;
            return this;
        }

        /**
         * Brush Size [range 0..200].
         */
        public Builder brushSize(Double value) {
            this.brushSize = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * End [range 0..100].
         */
        public Builder end(Double value) {
            this.end = value;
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
         * Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
         */
        public Builder paintStyle(Long value) {
            this.paintStyle = value;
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
         * Spacing [range 0..100].
         */
        public Builder spacing(Double value) {
            this.spacing = value;
            return this;
        }

        /**
         * Start [range 0..100].
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * Stroke Sequentially.
         */
        public Builder strokeSequentially(Boolean value) {
            this.strokeSequentially = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateStrokeOptions build() {
            return new CreateStrokeOptions(this);
        }
    }
}
