package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Set Matte` Channel effect.
 */
public final class CreateSetMatteOptions {
    /**
     * Composite Matte with Original.
     */
    public final Boolean compositeMatteWithOriginal;
    /**
     * Invert Matte.
     */
    public final Boolean invertMatte;
    /**
     * Premultiply Matte Layer.
     */
    public final Boolean premultiplyMatteLayer;
    /**
     * Stretch Matte to Fit.
     */
    public final Boolean stretchMatteToFit;
    /**
     * Use For Matte (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Off).
     */
    public final Long takeMatteFrom;
    /**
     * Take Matte From Layer.
     */
    public final Integer takeMatteFromLayer;

    private CreateSetMatteOptions(Builder builder) {
        this.compositeMatteWithOriginal = builder.compositeMatteWithOriginal;
        this.invertMatte = builder.invertMatte;
        this.premultiplyMatteLayer = builder.premultiplyMatteLayer;
        this.stretchMatteToFit = builder.stretchMatteToFit;
        this.takeMatteFrom = builder.takeMatteFrom;
        this.takeMatteFromLayer = builder.takeMatteFromLayer;
    }

    /**
     * Creates options for `CreateSetMatteOptions` with positional values.
     */
    public CreateSetMatteOptions() {
        this.compositeMatteWithOriginal = null;
        this.invertMatte = null;
        this.premultiplyMatteLayer = null;
        this.stretchMatteToFit = null;
        this.takeMatteFrom = null;
        this.takeMatteFromLayer = null;
    }

    /**
     * Creates options for `CreateSetMatteOptions` with positional values.
     */
    public CreateSetMatteOptions(Integer takeMatteFromLayer) {
        this.compositeMatteWithOriginal = null;
        this.invertMatte = null;
        this.premultiplyMatteLayer = null;
        this.stretchMatteToFit = null;
        this.takeMatteFrom = null;
        this.takeMatteFromLayer = takeMatteFromLayer;
    }

    /**
     * Creates options for `CreateSetMatteOptions` with positional values.
     */
    public CreateSetMatteOptions(Integer takeMatteFromLayer, Long takeMatteFrom) {
        this.compositeMatteWithOriginal = null;
        this.invertMatte = null;
        this.premultiplyMatteLayer = null;
        this.stretchMatteToFit = null;
        this.takeMatteFrom = takeMatteFrom;
        this.takeMatteFromLayer = takeMatteFromLayer;
    }

    /**
     * Creates options for `CreateSetMatteOptions` with positional values.
     */
    public CreateSetMatteOptions(Integer takeMatteFromLayer, Long takeMatteFrom, Boolean invertMatte) {
        this.compositeMatteWithOriginal = null;
        this.invertMatte = invertMatte;
        this.premultiplyMatteLayer = null;
        this.stretchMatteToFit = null;
        this.takeMatteFrom = takeMatteFrom;
        this.takeMatteFromLayer = takeMatteFromLayer;
    }

    /**
     * Creates options for `CreateSetMatteOptions` with positional values.
     */
    public CreateSetMatteOptions(Integer takeMatteFromLayer, Long takeMatteFrom, Boolean invertMatte, Boolean stretchMatteToFit) {
        this.compositeMatteWithOriginal = null;
        this.invertMatte = invertMatte;
        this.premultiplyMatteLayer = null;
        this.stretchMatteToFit = stretchMatteToFit;
        this.takeMatteFrom = takeMatteFrom;
        this.takeMatteFromLayer = takeMatteFromLayer;
    }

    /**
     * Creates options for `CreateSetMatteOptions` with positional values.
     */
    public CreateSetMatteOptions(Integer takeMatteFromLayer, Long takeMatteFrom, Boolean invertMatte, Boolean stretchMatteToFit, Boolean compositeMatteWithOriginal) {
        this.compositeMatteWithOriginal = compositeMatteWithOriginal;
        this.invertMatte = invertMatte;
        this.premultiplyMatteLayer = null;
        this.stretchMatteToFit = stretchMatteToFit;
        this.takeMatteFrom = takeMatteFrom;
        this.takeMatteFromLayer = takeMatteFromLayer;
    }

    /**
     * Creates options for `CreateSetMatteOptions` with positional values.
     */
    public CreateSetMatteOptions(Integer takeMatteFromLayer, Long takeMatteFrom, Boolean invertMatte, Boolean stretchMatteToFit, Boolean compositeMatteWithOriginal, Boolean premultiplyMatteLayer) {
        this.compositeMatteWithOriginal = compositeMatteWithOriginal;
        this.invertMatte = invertMatte;
        this.premultiplyMatteLayer = premultiplyMatteLayer;
        this.stretchMatteToFit = stretchMatteToFit;
        this.takeMatteFrom = takeMatteFrom;
        this.takeMatteFromLayer = takeMatteFromLayer;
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
     * Builder for {@link CreateSetMatteOptions}.
     */
    public static final class Builder {
        private Boolean compositeMatteWithOriginal;
        private Boolean invertMatte;
        private Boolean premultiplyMatteLayer;
        private Boolean stretchMatteToFit;
        private Long takeMatteFrom;
        private Integer takeMatteFromLayer;

        /**
         * Composite Matte with Original.
         */
        public Builder compositeMatteWithOriginal(Boolean value) {
            this.compositeMatteWithOriginal = value;
            return this;
        }

        /**
         * Invert Matte.
         */
        public Builder invertMatte(Boolean value) {
            this.invertMatte = value;
            return this;
        }

        /**
         * Premultiply Matte Layer.
         */
        public Builder premultiplyMatteLayer(Boolean value) {
            this.premultiplyMatteLayer = value;
            return this;
        }

        /**
         * Stretch Matte to Fit.
         */
        public Builder stretchMatteToFit(Boolean value) {
            this.stretchMatteToFit = value;
            return this;
        }

        /**
         * Use For Matte (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Off).
         */
        public Builder takeMatteFrom(Long value) {
            this.takeMatteFrom = value;
            return this;
        }

        /**
         * Take Matte From Layer.
         */
        public Builder takeMatteFromLayer(Integer value) {
            this.takeMatteFromLayer = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSetMatteOptions build() {
            return new CreateSetMatteOptions(this);
        }
    }
}
