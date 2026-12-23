package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Cineon Converter` Utility effect.
 */
public final class CreateCineonConverterOptions {
    /**
     * Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log).
     */
    public final Long conversionType;
    /**
     * Gamma [range 0.05..5].
     */
    public final Double gamma;
    /**
     * Highlight Rolloff [range 0..100].
     */
    public final Double highlightRolloff;
    /**
     * Internal Black Point [range -1..2].
     */
    public final Double internalBlackPoint;
    /**
     * Internal White Point [range -1..2].
     */
    public final Double internalWhitePoint;
    /**
     * 10 Bit Black Point [range 0..1023].
     */
    public final Double tenBitBlackPoint;
    /**
     * 10 Bit White Point [range 0..1023].
     */
    public final Double tenBitWhitePoint;

    private CreateCineonConverterOptions(Builder builder) {
        this.conversionType = builder.conversionType;
        this.gamma = builder.gamma;
        this.highlightRolloff = builder.highlightRolloff;
        this.internalBlackPoint = builder.internalBlackPoint;
        this.internalWhitePoint = builder.internalWhitePoint;
        this.tenBitBlackPoint = builder.tenBitBlackPoint;
        this.tenBitWhitePoint = builder.tenBitWhitePoint;
    }

    /**
     * Creates options for `CreateCineonConverterOptions` with positional values.
     */
    public CreateCineonConverterOptions() {
        this.conversionType = null;
        this.gamma = null;
        this.highlightRolloff = null;
        this.internalBlackPoint = null;
        this.internalWhitePoint = null;
        this.tenBitBlackPoint = null;
        this.tenBitWhitePoint = null;
    }

    /**
     * Creates options for `CreateCineonConverterOptions` with positional values.
     */
    public CreateCineonConverterOptions(Long conversionType) {
        this.conversionType = conversionType;
        this.gamma = null;
        this.highlightRolloff = null;
        this.internalBlackPoint = null;
        this.internalWhitePoint = null;
        this.tenBitBlackPoint = null;
        this.tenBitWhitePoint = null;
    }

    /**
     * Creates options for `CreateCineonConverterOptions` with positional values.
     */
    public CreateCineonConverterOptions(Long conversionType, Double tenBitBlackPoint) {
        this.conversionType = conversionType;
        this.gamma = null;
        this.highlightRolloff = null;
        this.internalBlackPoint = null;
        this.internalWhitePoint = null;
        this.tenBitBlackPoint = tenBitBlackPoint;
        this.tenBitWhitePoint = null;
    }

    /**
     * Creates options for `CreateCineonConverterOptions` with positional values.
     */
    public CreateCineonConverterOptions(Long conversionType, Double tenBitBlackPoint, Double internalBlackPoint) {
        this.conversionType = conversionType;
        this.gamma = null;
        this.highlightRolloff = null;
        this.internalBlackPoint = internalBlackPoint;
        this.internalWhitePoint = null;
        this.tenBitBlackPoint = tenBitBlackPoint;
        this.tenBitWhitePoint = null;
    }

    /**
     * Creates options for `CreateCineonConverterOptions` with positional values.
     */
    public CreateCineonConverterOptions(Long conversionType, Double tenBitBlackPoint, Double internalBlackPoint, Double tenBitWhitePoint) {
        this.conversionType = conversionType;
        this.gamma = null;
        this.highlightRolloff = null;
        this.internalBlackPoint = internalBlackPoint;
        this.internalWhitePoint = null;
        this.tenBitBlackPoint = tenBitBlackPoint;
        this.tenBitWhitePoint = tenBitWhitePoint;
    }

    /**
     * Creates options for `CreateCineonConverterOptions` with positional values.
     */
    public CreateCineonConverterOptions(Long conversionType, Double tenBitBlackPoint, Double internalBlackPoint, Double tenBitWhitePoint, Double internalWhitePoint) {
        this.conversionType = conversionType;
        this.gamma = null;
        this.highlightRolloff = null;
        this.internalBlackPoint = internalBlackPoint;
        this.internalWhitePoint = internalWhitePoint;
        this.tenBitBlackPoint = tenBitBlackPoint;
        this.tenBitWhitePoint = tenBitWhitePoint;
    }

    /**
     * Creates options for `CreateCineonConverterOptions` with positional values.
     */
    public CreateCineonConverterOptions(Long conversionType, Double tenBitBlackPoint, Double internalBlackPoint, Double tenBitWhitePoint, Double internalWhitePoint, Double gamma) {
        this.conversionType = conversionType;
        this.gamma = gamma;
        this.highlightRolloff = null;
        this.internalBlackPoint = internalBlackPoint;
        this.internalWhitePoint = internalWhitePoint;
        this.tenBitBlackPoint = tenBitBlackPoint;
        this.tenBitWhitePoint = tenBitWhitePoint;
    }

    /**
     * Creates options for `CreateCineonConverterOptions` with positional values.
     */
    public CreateCineonConverterOptions(Long conversionType, Double tenBitBlackPoint, Double internalBlackPoint, Double tenBitWhitePoint, Double internalWhitePoint, Double gamma, Double highlightRolloff) {
        this.conversionType = conversionType;
        this.gamma = gamma;
        this.highlightRolloff = highlightRolloff;
        this.internalBlackPoint = internalBlackPoint;
        this.internalWhitePoint = internalWhitePoint;
        this.tenBitBlackPoint = tenBitBlackPoint;
        this.tenBitWhitePoint = tenBitWhitePoint;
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
     * Builder for {@link CreateCineonConverterOptions}.
     */
    public static final class Builder {
        private Long conversionType;
        private Double gamma;
        private Double highlightRolloff;
        private Double internalBlackPoint;
        private Double internalWhitePoint;
        private Double tenBitBlackPoint;
        private Double tenBitWhitePoint;

        /**
         * Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log).
         */
        public Builder conversionType(Long value) {
            this.conversionType = value;
            return this;
        }

        /**
         * Gamma [range 0.05..5].
         */
        public Builder gamma(Double value) {
            this.gamma = value;
            return this;
        }

        /**
         * Highlight Rolloff [range 0..100].
         */
        public Builder highlightRolloff(Double value) {
            this.highlightRolloff = value;
            return this;
        }

        /**
         * Internal Black Point [range -1..2].
         */
        public Builder internalBlackPoint(Double value) {
            this.internalBlackPoint = value;
            return this;
        }

        /**
         * Internal White Point [range -1..2].
         */
        public Builder internalWhitePoint(Double value) {
            this.internalWhitePoint = value;
            return this;
        }

        /**
         * 10 Bit Black Point [range 0..1023].
         */
        public Builder tenBitBlackPoint(Double value) {
            this.tenBitBlackPoint = value;
            return this;
        }

        /**
         * 10 Bit White Point [range 0..1023].
         */
        public Builder tenBitWhitePoint(Double value) {
            this.tenBitWhitePoint = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCineonConverterOptions build() {
            return new CreateCineonConverterOptions(this);
        }
    }
}
