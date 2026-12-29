package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `EXtractoR` 3D Channel effect.
 */
public final class CreateEXtractoROptions {
    /**
     * Alpha.
     */
    public final String alpha;
    /**
     * Black Point [range -1000000..1000000].
     */
    public final Double blackPoint;
    /**
     * Blue.
     */
    public final String blue;
    /**
     * Clip.
     */
    public final Boolean clip;
    /**
     * Green.
     */
    public final String green;
    /**
     * Red.
     */
    public final String red;
    /**
     * UnMult.
     */
    public final Boolean unMult;
    /**
     * White Point [range -1000000..1000000].
     */
    public final Double whitePoint;

    private CreateEXtractoROptions(Builder builder) {
        this.alpha = builder.alpha;
        this.blackPoint = builder.blackPoint;
        this.blue = builder.blue;
        this.clip = builder.clip;
        this.green = builder.green;
        this.red = builder.red;
        this.unMult = builder.unMult;
        this.whitePoint = builder.whitePoint;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions() {
        this.alpha = null;
        this.blackPoint = null;
        this.blue = null;
        this.clip = null;
        this.green = null;
        this.red = null;
        this.unMult = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions(String red) {
        this.alpha = null;
        this.blackPoint = null;
        this.blue = null;
        this.clip = null;
        this.green = null;
        this.red = red;
        this.unMult = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions(String red, String green) {
        this.alpha = null;
        this.blackPoint = null;
        this.blue = null;
        this.clip = null;
        this.green = green;
        this.red = red;
        this.unMult = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions(String red, String green, String blue) {
        this.alpha = null;
        this.blackPoint = null;
        this.blue = blue;
        this.clip = null;
        this.green = green;
        this.red = red;
        this.unMult = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions(String red, String green, String blue, String alpha) {
        this.alpha = alpha;
        this.blackPoint = null;
        this.blue = blue;
        this.clip = null;
        this.green = green;
        this.red = red;
        this.unMult = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions(String red, String green, String blue, String alpha, Double blackPoint) {
        this.alpha = alpha;
        this.blackPoint = blackPoint;
        this.blue = blue;
        this.clip = null;
        this.green = green;
        this.red = red;
        this.unMult = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions(String red, String green, String blue, String alpha, Double blackPoint, Double whitePoint) {
        this.alpha = alpha;
        this.blackPoint = blackPoint;
        this.blue = blue;
        this.clip = null;
        this.green = green;
        this.red = red;
        this.unMult = null;
        this.whitePoint = whitePoint;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions(String red, String green, String blue, String alpha, Double blackPoint, Double whitePoint, Boolean unMult) {
        this.alpha = alpha;
        this.blackPoint = blackPoint;
        this.blue = blue;
        this.clip = null;
        this.green = green;
        this.red = red;
        this.unMult = unMult;
        this.whitePoint = whitePoint;
    }

    /**
     * Creates options for `CreateEXtractoROptions` with positional values.
     */
    public CreateEXtractoROptions(String red, String green, String blue, String alpha, Double blackPoint, Double whitePoint, Boolean unMult, Boolean clip) {
        this.alpha = alpha;
        this.blackPoint = blackPoint;
        this.blue = blue;
        this.clip = clip;
        this.green = green;
        this.red = red;
        this.unMult = unMult;
        this.whitePoint = whitePoint;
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
     * Builder for {@link CreateEXtractoROptions}.
     */
    public static final class Builder {
        private String alpha;
        private Double blackPoint;
        private String blue;
        private Boolean clip;
        private String green;
        private String red;
        private Boolean unMult;
        private Double whitePoint;

        /**
         * Alpha.
         */
        public Builder alpha(String value) {
            this.alpha = value;
            return this;
        }

        /**
         * Black Point [range -1000000..1000000].
         */
        public Builder blackPoint(Double value) {
            this.blackPoint = value;
            return this;
        }

        /**
         * Blue.
         */
        public Builder blue(String value) {
            this.blue = value;
            return this;
        }

        /**
         * Clip.
         */
        public Builder clip(Boolean value) {
            this.clip = value;
            return this;
        }

        /**
         * Green.
         */
        public Builder green(String value) {
            this.green = value;
            return this;
        }

        /**
         * Red.
         */
        public Builder red(String value) {
            this.red = value;
            return this;
        }

        /**
         * UnMult.
         */
        public Builder unMult(Boolean value) {
            this.unMult = value;
            return this;
        }

        /**
         * White Point [range -1000000..1000000].
         */
        public Builder whitePoint(Double value) {
            this.whitePoint = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateEXtractoROptions build() {
            return new CreateEXtractoROptions(this);
        }
    }
}
