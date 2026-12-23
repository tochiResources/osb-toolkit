package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Bevel Alpha` Perspective effect.
 */
public final class CreateBevelAlphaOptions {
    /**
     * Edge Thickness [range 0..200].
     */
    public final Double edgeThickness;
    /**
     * Light Angle.
     */
    public final Double lightAngle;
    /**
     * Light Color.
     */
    public final Color4 lightColor;
    /**
     * Light Intensity [range 0..1].
     */
    public final Double lightIntensity;

    private CreateBevelAlphaOptions(Builder builder) {
        this.edgeThickness = builder.edgeThickness;
        this.lightAngle = builder.lightAngle;
        this.lightColor = builder.lightColor;
        this.lightIntensity = builder.lightIntensity;
    }

    /**
     * Creates options for `CreateBevelAlphaOptions` with positional values.
     */
    public CreateBevelAlphaOptions() {
        this.edgeThickness = null;
        this.lightAngle = null;
        this.lightColor = null;
        this.lightIntensity = null;
    }

    /**
     * Creates options for `CreateBevelAlphaOptions` with positional values.
     */
    public CreateBevelAlphaOptions(Double edgeThickness) {
        this.edgeThickness = edgeThickness;
        this.lightAngle = null;
        this.lightColor = null;
        this.lightIntensity = null;
    }

    /**
     * Creates options for `CreateBevelAlphaOptions` with positional values.
     */
    public CreateBevelAlphaOptions(Double edgeThickness, Double lightAngle) {
        this.edgeThickness = edgeThickness;
        this.lightAngle = lightAngle;
        this.lightColor = null;
        this.lightIntensity = null;
    }

    /**
     * Creates options for `CreateBevelAlphaOptions` with positional values.
     */
    public CreateBevelAlphaOptions(Double edgeThickness, Double lightAngle, Color4 lightColor) {
        this.edgeThickness = edgeThickness;
        this.lightAngle = lightAngle;
        this.lightColor = lightColor;
        this.lightIntensity = null;
    }

    /**
     * Creates options for `CreateBevelAlphaOptions` with positional values.
     */
    public CreateBevelAlphaOptions(Double edgeThickness, Double lightAngle, Color4 lightColor, Double lightIntensity) {
        this.edgeThickness = edgeThickness;
        this.lightAngle = lightAngle;
        this.lightColor = lightColor;
        this.lightIntensity = lightIntensity;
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
     * Builder for {@link CreateBevelAlphaOptions}.
     */
    public static final class Builder {
        private Double edgeThickness;
        private Double lightAngle;
        private Color4 lightColor;
        private Double lightIntensity;

        /**
         * Edge Thickness [range 0..200].
         */
        public Builder edgeThickness(Double value) {
            this.edgeThickness = value;
            return this;
        }

        /**
         * Light Angle.
         */
        public Builder lightAngle(Double value) {
            this.lightAngle = value;
            return this;
        }

        /**
         * Light Color.
         */
        public Builder lightColor(Color4 value) {
            this.lightColor = value;
            return this;
        }

        /**
         * Light Intensity [range 0..1].
         */
        public Builder lightIntensity(Double value) {
            this.lightIntensity = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBevelAlphaOptions build() {
            return new CreateBevelAlphaOptions(this);
        }
    }
}
