package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Key` Obsolete effect.
 */
public final class CreateColorKeyOptions {
    /**
     * Color Tolerance [range 0..255].
     */
    public final Double colorTolerance;
    /**
     * Edge Feather [range 0..100].
     */
    public final Double edgeFeather;
    /**
     * Edge Thin [range -5..5].
     */
    public final Double edgeThin;
    /**
     * Key Color.
     */
    public final Color4 keyColor;

    private CreateColorKeyOptions(Builder builder) {
        this.colorTolerance = builder.colorTolerance;
        this.edgeFeather = builder.edgeFeather;
        this.edgeThin = builder.edgeThin;
        this.keyColor = builder.keyColor;
    }

    /**
     * Creates options for `CreateColorKeyOptions` with positional values.
     */
    public CreateColorKeyOptions() {
        this.colorTolerance = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.keyColor = null;
    }

    /**
     * Creates options for `CreateColorKeyOptions` with positional values.
     */
    public CreateColorKeyOptions(Color4 keyColor) {
        this.colorTolerance = null;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.keyColor = keyColor;
    }

    /**
     * Creates options for `CreateColorKeyOptions` with positional values.
     */
    public CreateColorKeyOptions(Color4 keyColor, Double colorTolerance) {
        this.colorTolerance = colorTolerance;
        this.edgeFeather = null;
        this.edgeThin = null;
        this.keyColor = keyColor;
    }

    /**
     * Creates options for `CreateColorKeyOptions` with positional values.
     */
    public CreateColorKeyOptions(Color4 keyColor, Double colorTolerance, Double edgeThin) {
        this.colorTolerance = colorTolerance;
        this.edgeFeather = null;
        this.edgeThin = edgeThin;
        this.keyColor = keyColor;
    }

    /**
     * Creates options for `CreateColorKeyOptions` with positional values.
     */
    public CreateColorKeyOptions(Color4 keyColor, Double colorTolerance, Double edgeThin, Double edgeFeather) {
        this.colorTolerance = colorTolerance;
        this.edgeFeather = edgeFeather;
        this.edgeThin = edgeThin;
        this.keyColor = keyColor;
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
     * Builder for {@link CreateColorKeyOptions}.
     */
    public static final class Builder {
        private Double colorTolerance;
        private Double edgeFeather;
        private Double edgeThin;
        private Color4 keyColor;

        /**
         * Color Tolerance [range 0..255].
         */
        public Builder colorTolerance(Double value) {
            this.colorTolerance = value;
            return this;
        }

        /**
         * Edge Feather [range 0..100].
         */
        public Builder edgeFeather(Double value) {
            this.edgeFeather = value;
            return this;
        }

        /**
         * Edge Thin [range -5..5].
         */
        public Builder edgeThin(Double value) {
            this.edgeThin = value;
            return this;
        }

        /**
         * Key Color.
         */
        public Builder keyColor(Color4 value) {
            this.keyColor = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorKeyOptions build() {
            return new CreateColorKeyOptions(this);
        }
    }
}
