package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Bevel Edges` Perspective effect.
 */
public final class CreateBevelEdgesOptions {
    /**
     * Edge Thickness [range 0..0.5].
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

    private CreateBevelEdgesOptions(Builder builder) {
        this.edgeThickness = builder.edgeThickness;
        this.lightAngle = builder.lightAngle;
        this.lightColor = builder.lightColor;
        this.lightIntensity = builder.lightIntensity;
    }

    /**
     * Creates options for `CreateBevelEdgesOptions` with positional values.
     */
    public CreateBevelEdgesOptions() {
        this.edgeThickness = null;
        this.lightAngle = null;
        this.lightColor = null;
        this.lightIntensity = null;
    }

    /**
     * Creates options for `CreateBevelEdgesOptions` with positional values.
     */
    public CreateBevelEdgesOptions(Double edgeThickness) {
        this.edgeThickness = edgeThickness;
        this.lightAngle = null;
        this.lightColor = null;
        this.lightIntensity = null;
    }

    /**
     * Creates options for `CreateBevelEdgesOptions` with positional values.
     */
    public CreateBevelEdgesOptions(Double edgeThickness, Double lightAngle) {
        this.edgeThickness = edgeThickness;
        this.lightAngle = lightAngle;
        this.lightColor = null;
        this.lightIntensity = null;
    }

    /**
     * Creates options for `CreateBevelEdgesOptions` with positional values.
     */
    public CreateBevelEdgesOptions(Double edgeThickness, Double lightAngle, Color4 lightColor) {
        this.edgeThickness = edgeThickness;
        this.lightAngle = lightAngle;
        this.lightColor = lightColor;
        this.lightIntensity = null;
    }

    /**
     * Creates options for `CreateBevelEdgesOptions` with positional values.
     */
    public CreateBevelEdgesOptions(Double edgeThickness, Double lightAngle, Color4 lightColor, Double lightIntensity) {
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
     * Builder for {@link CreateBevelEdgesOptions}.
     */
    public static final class Builder {
        private Double edgeThickness;
        private Double lightAngle;
        private Color4 lightColor;
        private Double lightIntensity;

        /**
         * Edge Thickness [range 0..0.5].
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
        public CreateBevelEdgesOptions build() {
            return new CreateBevelEdgesOptions(this);
        }
    }
}
