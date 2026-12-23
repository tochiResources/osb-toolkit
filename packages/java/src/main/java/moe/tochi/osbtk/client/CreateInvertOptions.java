package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Invert` Channel effect.
 */
public final class CreateInvertOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha).
     */
    public final Long channel;

    private CreateInvertOptions(Builder builder) {
        this.blend = builder.blend;
        this.channel = builder.channel;
    }

    /**
     * Creates options for `CreateInvertOptions` with positional values.
     */
    public CreateInvertOptions() {
        this.blend = null;
        this.channel = null;
    }

    /**
     * Creates options for `CreateInvertOptions` with positional values.
     */
    public CreateInvertOptions(Long channel) {
        this.blend = null;
        this.channel = channel;
    }

    /**
     * Creates options for `CreateInvertOptions` with positional values.
     */
    public CreateInvertOptions(Long channel, Double blend) {
        this.blend = blend;
        this.channel = channel;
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
     * Builder for {@link CreateInvertOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Long channel;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha).
         */
        public Builder channel(Long value) {
            this.channel = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateInvertOptions build() {
            return new CreateInvertOptions(this);
        }
    }
}
