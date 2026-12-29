package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Delay` Audio effect.
 */
public final class CreateDelayOptions {
    /**
     * Delay Amount [range 0..100].
     */
    public final Double delayAmount;
    /**
     * Delay Time (milliseconds) [range 1..10000].
     */
    public final Double delayTime;
    /**
     * Dry Out [range 0..100].
     */
    public final Double dryOut;
    /**
     * Feedback [range 0..100].
     */
    public final Double feedback;
    /**
     * Wet Out [range 0..100].
     */
    public final Double wetOut;

    private CreateDelayOptions(Builder builder) {
        this.delayAmount = builder.delayAmount;
        this.delayTime = builder.delayTime;
        this.dryOut = builder.dryOut;
        this.feedback = builder.feedback;
        this.wetOut = builder.wetOut;
    }

    /**
     * Creates options for `CreateDelayOptions` with positional values.
     */
    public CreateDelayOptions() {
        this.delayAmount = null;
        this.delayTime = null;
        this.dryOut = null;
        this.feedback = null;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateDelayOptions` with positional values.
     */
    public CreateDelayOptions(Double delayTime) {
        this.delayAmount = null;
        this.delayTime = delayTime;
        this.dryOut = null;
        this.feedback = null;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateDelayOptions` with positional values.
     */
    public CreateDelayOptions(Double delayTime, Double delayAmount) {
        this.delayAmount = delayAmount;
        this.delayTime = delayTime;
        this.dryOut = null;
        this.feedback = null;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateDelayOptions` with positional values.
     */
    public CreateDelayOptions(Double delayTime, Double delayAmount, Double feedback) {
        this.delayAmount = delayAmount;
        this.delayTime = delayTime;
        this.dryOut = null;
        this.feedback = feedback;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateDelayOptions` with positional values.
     */
    public CreateDelayOptions(Double delayTime, Double delayAmount, Double feedback, Double dryOut) {
        this.delayAmount = delayAmount;
        this.delayTime = delayTime;
        this.dryOut = dryOut;
        this.feedback = feedback;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateDelayOptions` with positional values.
     */
    public CreateDelayOptions(Double delayTime, Double delayAmount, Double feedback, Double dryOut, Double wetOut) {
        this.delayAmount = delayAmount;
        this.delayTime = delayTime;
        this.dryOut = dryOut;
        this.feedback = feedback;
        this.wetOut = wetOut;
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
     * Builder for {@link CreateDelayOptions}.
     */
    public static final class Builder {
        private Double delayAmount;
        private Double delayTime;
        private Double dryOut;
        private Double feedback;
        private Double wetOut;

        /**
         * Delay Amount [range 0..100].
         */
        public Builder delayAmount(Double value) {
            this.delayAmount = value;
            return this;
        }

        /**
         * Delay Time (milliseconds) [range 1..10000].
         */
        public Builder delayTime(Double value) {
            this.delayTime = value;
            return this;
        }

        /**
         * Dry Out [range 0..100].
         */
        public Builder dryOut(Double value) {
            this.dryOut = value;
            return this;
        }

        /**
         * Feedback [range 0..100].
         */
        public Builder feedback(Double value) {
            this.feedback = value;
            return this;
        }

        /**
         * Wet Out [range 0..100].
         */
        public Builder wetOut(Double value) {
            this.wetOut = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDelayOptions build() {
            return new CreateDelayOptions(this);
        }
    }
}
