package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Extract` Keying effect.
 */
public final class CreateExtractOptions {
    /**
     * Black Point [range 0..255].
     */
    public final Double blackPoint;
    /**
     * Black Softness [range 0..255].
     */
    public final Double blackSoftness;
    /**
     * Channel (0: Luminance, 1: Red, 2: Green, 3: Blue, 4: Alpha).
     */
    public final Long channel;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * White Point [range 0..255].
     */
    public final Double whitePoint;
    /**
     * White Softness [range 0..255].
     */
    public final Double whiteSoftness;

    private CreateExtractOptions(Builder builder) {
        this.blackPoint = builder.blackPoint;
        this.blackSoftness = builder.blackSoftness;
        this.channel = builder.channel;
        this.invert = builder.invert;
        this.whitePoint = builder.whitePoint;
        this.whiteSoftness = builder.whiteSoftness;
    }

    /**
     * Creates options for `CreateExtractOptions` with positional values.
     */
    public CreateExtractOptions() {
        this.blackPoint = null;
        this.blackSoftness = null;
        this.channel = null;
        this.invert = null;
        this.whitePoint = null;
        this.whiteSoftness = null;
    }

    /**
     * Creates options for `CreateExtractOptions` with positional values.
     */
    public CreateExtractOptions(Long channel) {
        this.blackPoint = null;
        this.blackSoftness = null;
        this.channel = channel;
        this.invert = null;
        this.whitePoint = null;
        this.whiteSoftness = null;
    }

    /**
     * Creates options for `CreateExtractOptions` with positional values.
     */
    public CreateExtractOptions(Long channel, Double blackPoint) {
        this.blackPoint = blackPoint;
        this.blackSoftness = null;
        this.channel = channel;
        this.invert = null;
        this.whitePoint = null;
        this.whiteSoftness = null;
    }

    /**
     * Creates options for `CreateExtractOptions` with positional values.
     */
    public CreateExtractOptions(Long channel, Double blackPoint, Double whitePoint) {
        this.blackPoint = blackPoint;
        this.blackSoftness = null;
        this.channel = channel;
        this.invert = null;
        this.whitePoint = whitePoint;
        this.whiteSoftness = null;
    }

    /**
     * Creates options for `CreateExtractOptions` with positional values.
     */
    public CreateExtractOptions(Long channel, Double blackPoint, Double whitePoint, Double blackSoftness) {
        this.blackPoint = blackPoint;
        this.blackSoftness = blackSoftness;
        this.channel = channel;
        this.invert = null;
        this.whitePoint = whitePoint;
        this.whiteSoftness = null;
    }

    /**
     * Creates options for `CreateExtractOptions` with positional values.
     */
    public CreateExtractOptions(Long channel, Double blackPoint, Double whitePoint, Double blackSoftness, Double whiteSoftness) {
        this.blackPoint = blackPoint;
        this.blackSoftness = blackSoftness;
        this.channel = channel;
        this.invert = null;
        this.whitePoint = whitePoint;
        this.whiteSoftness = whiteSoftness;
    }

    /**
     * Creates options for `CreateExtractOptions` with positional values.
     */
    public CreateExtractOptions(Long channel, Double blackPoint, Double whitePoint, Double blackSoftness, Double whiteSoftness, Boolean invert) {
        this.blackPoint = blackPoint;
        this.blackSoftness = blackSoftness;
        this.channel = channel;
        this.invert = invert;
        this.whitePoint = whitePoint;
        this.whiteSoftness = whiteSoftness;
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
     * Builder for {@link CreateExtractOptions}.
     */
    public static final class Builder {
        private Double blackPoint;
        private Double blackSoftness;
        private Long channel;
        private Boolean invert;
        private Double whitePoint;
        private Double whiteSoftness;

        /**
         * Black Point [range 0..255].
         */
        public Builder blackPoint(Double value) {
            this.blackPoint = value;
            return this;
        }

        /**
         * Black Softness [range 0..255].
         */
        public Builder blackSoftness(Double value) {
            this.blackSoftness = value;
            return this;
        }

        /**
         * Channel (0: Luminance, 1: Red, 2: Green, 3: Blue, 4: Alpha).
         */
        public Builder channel(Long value) {
            this.channel = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * White Point [range 0..255].
         */
        public Builder whitePoint(Double value) {
            this.whitePoint = value;
            return this;
        }

        /**
         * White Softness [range 0..255].
         */
        public Builder whiteSoftness(Double value) {
            this.whiteSoftness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateExtractOptions build() {
            return new CreateExtractOptions(this);
        }
    }
}
