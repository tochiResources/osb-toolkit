package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Emboss` Stylize effect.
 */
public final class CreateColorEmbossOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Contrast [range 0..500].
     */
    public final Double contrast;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Relief [range 0..10].
     */
    public final Double relief;

    private CreateColorEmbossOptions(Builder builder) {
        this.blend = builder.blend;
        this.contrast = builder.contrast;
        this.direction = builder.direction;
        this.relief = builder.relief;
    }

    /**
     * Creates options for `CreateColorEmbossOptions` with positional values.
     */
    public CreateColorEmbossOptions() {
        this.blend = null;
        this.contrast = null;
        this.direction = null;
        this.relief = null;
    }

    /**
     * Creates options for `CreateColorEmbossOptions` with positional values.
     */
    public CreateColorEmbossOptions(Double direction) {
        this.blend = null;
        this.contrast = null;
        this.direction = direction;
        this.relief = null;
    }

    /**
     * Creates options for `CreateColorEmbossOptions` with positional values.
     */
    public CreateColorEmbossOptions(Double direction, Double relief) {
        this.blend = null;
        this.contrast = null;
        this.direction = direction;
        this.relief = relief;
    }

    /**
     * Creates options for `CreateColorEmbossOptions` with positional values.
     */
    public CreateColorEmbossOptions(Double direction, Double relief, Double contrast) {
        this.blend = null;
        this.contrast = contrast;
        this.direction = direction;
        this.relief = relief;
    }

    /**
     * Creates options for `CreateColorEmbossOptions` with positional values.
     */
    public CreateColorEmbossOptions(Double direction, Double relief, Double contrast, Double blend) {
        this.blend = blend;
        this.contrast = contrast;
        this.direction = direction;
        this.relief = relief;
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
     * Builder for {@link CreateColorEmbossOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Double contrast;
        private Double direction;
        private Double relief;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Contrast [range 0..500].
         */
        public Builder contrast(Double value) {
            this.contrast = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder direction(Double value) {
            this.direction = value;
            return this;
        }

        /**
         * Relief [range 0..10].
         */
        public Builder relief(Double value) {
            this.relief = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorEmbossOptions build() {
            return new CreateColorEmbossOptions(this);
        }
    }
}
