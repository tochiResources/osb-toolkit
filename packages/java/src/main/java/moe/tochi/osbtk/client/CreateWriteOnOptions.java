package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Write-on` Generate effect.
 */
public final class CreateWriteOnOptions {
    /**
     * Brush Hardness [range 0..100].
     */
    public final Double brushHardness;
    /**
     * Brush Opacity [range 0..100].
     */
    public final Double brushOpacity;
    /**
     * Brush Position.
     */
    public final Vector2 brushPosition;
    /**
     * Brush Size [range 0..200].
     */
    public final Double brushSize;
    /**
     * Brush Spacing (secs) [range 0.001..5].
     */
    public final Double brushSpacing;
    /**
     * Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size & Hardness).
     */
    public final Long brushTimeProperties;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     */
    public final Long paintStyle;
    /**
     * Paint Time Properties (0: None, 1: Opacity, 2: Color).
     */
    public final Long paintTimeProperties;
    /**
     * Stroke Length (secs) [range 0..30].
     */
    public final Double strokeLength;

    private CreateWriteOnOptions(Builder builder) {
        this.brushHardness = builder.brushHardness;
        this.brushOpacity = builder.brushOpacity;
        this.brushPosition = builder.brushPosition;
        this.brushSize = builder.brushSize;
        this.brushSpacing = builder.brushSpacing;
        this.brushTimeProperties = builder.brushTimeProperties;
        this.color = builder.color;
        this.paintStyle = builder.paintStyle;
        this.paintTimeProperties = builder.paintTimeProperties;
        this.strokeLength = builder.strokeLength;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions() {
        this.brushHardness = null;
        this.brushOpacity = null;
        this.brushPosition = null;
        this.brushSize = null;
        this.brushSpacing = null;
        this.brushTimeProperties = null;
        this.color = null;
        this.paintStyle = null;
        this.paintTimeProperties = null;
        this.strokeLength = null;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition) {
        this.brushHardness = null;
        this.brushOpacity = null;
        this.brushPosition = brushPosition;
        this.brushSize = null;
        this.brushSpacing = null;
        this.brushTimeProperties = null;
        this.color = null;
        this.paintStyle = null;
        this.paintTimeProperties = null;
        this.strokeLength = null;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color) {
        this.brushHardness = null;
        this.brushOpacity = null;
        this.brushPosition = brushPosition;
        this.brushSize = null;
        this.brushSpacing = null;
        this.brushTimeProperties = null;
        this.color = color;
        this.paintStyle = null;
        this.paintTimeProperties = null;
        this.strokeLength = null;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color, Double brushSize) {
        this.brushHardness = null;
        this.brushOpacity = null;
        this.brushPosition = brushPosition;
        this.brushSize = brushSize;
        this.brushSpacing = null;
        this.brushTimeProperties = null;
        this.color = color;
        this.paintStyle = null;
        this.paintTimeProperties = null;
        this.strokeLength = null;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color, Double brushSize, Double brushHardness) {
        this.brushHardness = brushHardness;
        this.brushOpacity = null;
        this.brushPosition = brushPosition;
        this.brushSize = brushSize;
        this.brushSpacing = null;
        this.brushTimeProperties = null;
        this.color = color;
        this.paintStyle = null;
        this.paintTimeProperties = null;
        this.strokeLength = null;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color, Double brushSize, Double brushHardness, Double brushOpacity) {
        this.brushHardness = brushHardness;
        this.brushOpacity = brushOpacity;
        this.brushPosition = brushPosition;
        this.brushSize = brushSize;
        this.brushSpacing = null;
        this.brushTimeProperties = null;
        this.color = color;
        this.paintStyle = null;
        this.paintTimeProperties = null;
        this.strokeLength = null;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color, Double brushSize, Double brushHardness, Double brushOpacity, Double strokeLength) {
        this.brushHardness = brushHardness;
        this.brushOpacity = brushOpacity;
        this.brushPosition = brushPosition;
        this.brushSize = brushSize;
        this.brushSpacing = null;
        this.brushTimeProperties = null;
        this.color = color;
        this.paintStyle = null;
        this.paintTimeProperties = null;
        this.strokeLength = strokeLength;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color, Double brushSize, Double brushHardness, Double brushOpacity, Double strokeLength, Double brushSpacing) {
        this.brushHardness = brushHardness;
        this.brushOpacity = brushOpacity;
        this.brushPosition = brushPosition;
        this.brushSize = brushSize;
        this.brushSpacing = brushSpacing;
        this.brushTimeProperties = null;
        this.color = color;
        this.paintStyle = null;
        this.paintTimeProperties = null;
        this.strokeLength = strokeLength;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color, Double brushSize, Double brushHardness, Double brushOpacity, Double strokeLength, Double brushSpacing, Long paintTimeProperties) {
        this.brushHardness = brushHardness;
        this.brushOpacity = brushOpacity;
        this.brushPosition = brushPosition;
        this.brushSize = brushSize;
        this.brushSpacing = brushSpacing;
        this.brushTimeProperties = null;
        this.color = color;
        this.paintStyle = null;
        this.paintTimeProperties = paintTimeProperties;
        this.strokeLength = strokeLength;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color, Double brushSize, Double brushHardness, Double brushOpacity, Double strokeLength, Double brushSpacing, Long paintTimeProperties, Long brushTimeProperties) {
        this.brushHardness = brushHardness;
        this.brushOpacity = brushOpacity;
        this.brushPosition = brushPosition;
        this.brushSize = brushSize;
        this.brushSpacing = brushSpacing;
        this.brushTimeProperties = brushTimeProperties;
        this.color = color;
        this.paintStyle = null;
        this.paintTimeProperties = paintTimeProperties;
        this.strokeLength = strokeLength;
    }

    /**
     * Creates options for `CreateWriteOnOptions` with positional values.
     */
    public CreateWriteOnOptions(Vector2 brushPosition, Color4 color, Double brushSize, Double brushHardness, Double brushOpacity, Double strokeLength, Double brushSpacing, Long paintTimeProperties, Long brushTimeProperties, Long paintStyle) {
        this.brushHardness = brushHardness;
        this.brushOpacity = brushOpacity;
        this.brushPosition = brushPosition;
        this.brushSize = brushSize;
        this.brushSpacing = brushSpacing;
        this.brushTimeProperties = brushTimeProperties;
        this.color = color;
        this.paintStyle = paintStyle;
        this.paintTimeProperties = paintTimeProperties;
        this.strokeLength = strokeLength;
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
     * Builder for {@link CreateWriteOnOptions}.
     */
    public static final class Builder {
        private Double brushHardness;
        private Double brushOpacity;
        private Vector2 brushPosition;
        private Double brushSize;
        private Double brushSpacing;
        private Long brushTimeProperties;
        private Color4 color;
        private Long paintStyle;
        private Long paintTimeProperties;
        private Double strokeLength;

        /**
         * Brush Hardness [range 0..100].
         */
        public Builder brushHardness(Double value) {
            this.brushHardness = value;
            return this;
        }

        /**
         * Brush Opacity [range 0..100].
         */
        public Builder brushOpacity(Double value) {
            this.brushOpacity = value;
            return this;
        }

        /**
         * Brush Position.
         */
        public Builder brushPosition(Vector2 value) {
            this.brushPosition = value;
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
         * Brush Spacing (secs) [range 0.001..5].
         */
        public Builder brushSpacing(Double value) {
            this.brushSpacing = value;
            return this;
        }

        /**
         * Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size & Hardness).
         */
        public Builder brushTimeProperties(Long value) {
            this.brushTimeProperties = value;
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
         * Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
         */
        public Builder paintStyle(Long value) {
            this.paintStyle = value;
            return this;
        }

        /**
         * Paint Time Properties (0: None, 1: Opacity, 2: Color).
         */
        public Builder paintTimeProperties(Long value) {
            this.paintTimeProperties = value;
            return this;
        }

        /**
         * Stroke Length (secs) [range 0..30].
         */
        public Builder strokeLength(Double value) {
            this.strokeLength = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateWriteOnOptions build() {
            return new CreateWriteOnOptions(this);
        }
    }
}
