package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Range` Keying effect.
 */
public final class CreateColorRangeOptions {
    /**
     * Color Space (0: Lab, 1: YUV, 2: RGB).
     */
    public final Long colorSpace;
    /**
     * Fuzziness [range 0..255].
     */
    public final Double fuzziness;
    /**
     * Max (a, U, G) [range 0..255].
     */
    public final Double maxA;
    /**
     * Max (b, V, B) [range 0..255].
     */
    public final Double maxB;
    /**
     * Max (L, Y, R) [range 0..255].
     */
    public final Double maxL;
    /**
     * Min (a, U, G) [range 0..255].
     */
    public final Double minA;
    /**
     * Min (b, V, B) [range 0..255].
     */
    public final Double minB;
    /**
     * Min (L, Y, R) [range 0..255].
     */
    public final Double minL;

    private CreateColorRangeOptions(Builder builder) {
        this.colorSpace = builder.colorSpace;
        this.fuzziness = builder.fuzziness;
        this.maxA = builder.maxA;
        this.maxB = builder.maxB;
        this.maxL = builder.maxL;
        this.minA = builder.minA;
        this.minB = builder.minB;
        this.minL = builder.minL;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions() {
        this.colorSpace = null;
        this.fuzziness = null;
        this.maxA = null;
        this.maxB = null;
        this.maxL = null;
        this.minA = null;
        this.minB = null;
        this.minL = null;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions(Double fuzziness) {
        this.colorSpace = null;
        this.fuzziness = fuzziness;
        this.maxA = null;
        this.maxB = null;
        this.maxL = null;
        this.minA = null;
        this.minB = null;
        this.minL = null;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions(Double fuzziness, Long colorSpace) {
        this.colorSpace = colorSpace;
        this.fuzziness = fuzziness;
        this.maxA = null;
        this.maxB = null;
        this.maxL = null;
        this.minA = null;
        this.minB = null;
        this.minL = null;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions(Double fuzziness, Long colorSpace, Double minL) {
        this.colorSpace = colorSpace;
        this.fuzziness = fuzziness;
        this.maxA = null;
        this.maxB = null;
        this.maxL = null;
        this.minA = null;
        this.minB = null;
        this.minL = minL;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions(Double fuzziness, Long colorSpace, Double minL, Double maxL) {
        this.colorSpace = colorSpace;
        this.fuzziness = fuzziness;
        this.maxA = null;
        this.maxB = null;
        this.maxL = maxL;
        this.minA = null;
        this.minB = null;
        this.minL = minL;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions(Double fuzziness, Long colorSpace, Double minL, Double maxL, Double minA) {
        this.colorSpace = colorSpace;
        this.fuzziness = fuzziness;
        this.maxA = null;
        this.maxB = null;
        this.maxL = maxL;
        this.minA = minA;
        this.minB = null;
        this.minL = minL;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions(Double fuzziness, Long colorSpace, Double minL, Double maxL, Double minA, Double maxA) {
        this.colorSpace = colorSpace;
        this.fuzziness = fuzziness;
        this.maxA = maxA;
        this.maxB = null;
        this.maxL = maxL;
        this.minA = minA;
        this.minB = null;
        this.minL = minL;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions(Double fuzziness, Long colorSpace, Double minL, Double maxL, Double minA, Double maxA, Double minB) {
        this.colorSpace = colorSpace;
        this.fuzziness = fuzziness;
        this.maxA = maxA;
        this.maxB = null;
        this.maxL = maxL;
        this.minA = minA;
        this.minB = minB;
        this.minL = minL;
    }

    /**
     * Creates options for `CreateColorRangeOptions` with positional values.
     */
    public CreateColorRangeOptions(Double fuzziness, Long colorSpace, Double minL, Double maxL, Double minA, Double maxA, Double minB, Double maxB) {
        this.colorSpace = colorSpace;
        this.fuzziness = fuzziness;
        this.maxA = maxA;
        this.maxB = maxB;
        this.maxL = maxL;
        this.minA = minA;
        this.minB = minB;
        this.minL = minL;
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
     * Builder for {@link CreateColorRangeOptions}.
     */
    public static final class Builder {
        private Long colorSpace;
        private Double fuzziness;
        private Double maxA;
        private Double maxB;
        private Double maxL;
        private Double minA;
        private Double minB;
        private Double minL;

        /**
         * Color Space (0: Lab, 1: YUV, 2: RGB).
         */
        public Builder colorSpace(Long value) {
            this.colorSpace = value;
            return this;
        }

        /**
         * Fuzziness [range 0..255].
         */
        public Builder fuzziness(Double value) {
            this.fuzziness = value;
            return this;
        }

        /**
         * Max (a, U, G) [range 0..255].
         */
        public Builder maxA(Double value) {
            this.maxA = value;
            return this;
        }

        /**
         * Max (b, V, B) [range 0..255].
         */
        public Builder maxB(Double value) {
            this.maxB = value;
            return this;
        }

        /**
         * Max (L, Y, R) [range 0..255].
         */
        public Builder maxL(Double value) {
            this.maxL = value;
            return this;
        }

        /**
         * Min (a, U, G) [range 0..255].
         */
        public Builder minA(Double value) {
            this.minA = value;
            return this;
        }

        /**
         * Min (b, V, B) [range 0..255].
         */
        public Builder minB(Double value) {
            this.minB = value;
            return this;
        }

        /**
         * Min (L, Y, R) [range 0..255].
         */
        public Builder minL(Double value) {
            this.minL = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorRangeOptions build() {
            return new CreateColorRangeOptions(this);
        }
    }
}
