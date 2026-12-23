package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Compound Blur` Blur & Sharpen effect.
 */
public final class CreateCompoundBlurOptions {
    /**
     * Blur Layer.
     */
    public final Integer blurLayer;
    /**
     * Invert Blur.
     */
    public final Boolean invertBlur;
    /**
     * Maximum Blur [range 0..1000].
     */
    public final Double maximumBlur;
    /**
     * Stretch Map to Fit.
     */
    public final Boolean stretchMapToFit;

    private CreateCompoundBlurOptions(Builder builder) {
        this.blurLayer = builder.blurLayer;
        this.invertBlur = builder.invertBlur;
        this.maximumBlur = builder.maximumBlur;
        this.stretchMapToFit = builder.stretchMapToFit;
    }

    /**
     * Creates options for `CreateCompoundBlurOptions` with positional values.
     */
    public CreateCompoundBlurOptions() {
        this.blurLayer = null;
        this.invertBlur = null;
        this.maximumBlur = null;
        this.stretchMapToFit = null;
    }

    /**
     * Creates options for `CreateCompoundBlurOptions` with positional values.
     */
    public CreateCompoundBlurOptions(Integer blurLayer) {
        this.blurLayer = blurLayer;
        this.invertBlur = null;
        this.maximumBlur = null;
        this.stretchMapToFit = null;
    }

    /**
     * Creates options for `CreateCompoundBlurOptions` with positional values.
     */
    public CreateCompoundBlurOptions(Integer blurLayer, Double maximumBlur) {
        this.blurLayer = blurLayer;
        this.invertBlur = null;
        this.maximumBlur = maximumBlur;
        this.stretchMapToFit = null;
    }

    /**
     * Creates options for `CreateCompoundBlurOptions` with positional values.
     */
    public CreateCompoundBlurOptions(Integer blurLayer, Double maximumBlur, Boolean stretchMapToFit) {
        this.blurLayer = blurLayer;
        this.invertBlur = null;
        this.maximumBlur = maximumBlur;
        this.stretchMapToFit = stretchMapToFit;
    }

    /**
     * Creates options for `CreateCompoundBlurOptions` with positional values.
     */
    public CreateCompoundBlurOptions(Integer blurLayer, Double maximumBlur, Boolean stretchMapToFit, Boolean invertBlur) {
        this.blurLayer = blurLayer;
        this.invertBlur = invertBlur;
        this.maximumBlur = maximumBlur;
        this.stretchMapToFit = stretchMapToFit;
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
     * Builder for {@link CreateCompoundBlurOptions}.
     */
    public static final class Builder {
        private Integer blurLayer;
        private Boolean invertBlur;
        private Double maximumBlur;
        private Boolean stretchMapToFit;

        /**
         * Blur Layer.
         */
        public Builder blurLayer(Integer value) {
            this.blurLayer = value;
            return this;
        }

        /**
         * Invert Blur.
         */
        public Builder invertBlur(Boolean value) {
            this.invertBlur = value;
            return this;
        }

        /**
         * Maximum Blur [range 0..1000].
         */
        public Builder maximumBlur(Double value) {
            this.maximumBlur = value;
            return this;
        }

        /**
         * Stretch Map to Fit.
         */
        public Builder stretchMapToFit(Boolean value) {
            this.stretchMapToFit = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCompoundBlurOptions build() {
            return new CreateCompoundBlurOptions(this);
        }
    }
}
