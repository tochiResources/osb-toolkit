package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Channel Offset` Color Correction effect.
 */
public final class CreateChannelOffsetOptions {
    /**
     * Blue Phase.
     */
    public final Double bluePhase;
    /**
     * Green Phase.
     */
    public final Double greenPhase;
    /**
     * Overflow (0: Wrap, 1: Solarize, 2: Polarize).
     */
    public final Long overflow;
    /**
     * Red Phase.
     */
    public final Double redPhase;

    private CreateChannelOffsetOptions(Builder builder) {
        this.bluePhase = builder.bluePhase;
        this.greenPhase = builder.greenPhase;
        this.overflow = builder.overflow;
        this.redPhase = builder.redPhase;
    }

    /**
     * Creates options for `CreateChannelOffsetOptions` with positional values.
     */
    public CreateChannelOffsetOptions() {
        this.bluePhase = null;
        this.greenPhase = null;
        this.overflow = null;
        this.redPhase = null;
    }

    /**
     * Creates options for `CreateChannelOffsetOptions` with positional values.
     */
    public CreateChannelOffsetOptions(Double redPhase) {
        this.bluePhase = null;
        this.greenPhase = null;
        this.overflow = null;
        this.redPhase = redPhase;
    }

    /**
     * Creates options for `CreateChannelOffsetOptions` with positional values.
     */
    public CreateChannelOffsetOptions(Double redPhase, Double greenPhase) {
        this.bluePhase = null;
        this.greenPhase = greenPhase;
        this.overflow = null;
        this.redPhase = redPhase;
    }

    /**
     * Creates options for `CreateChannelOffsetOptions` with positional values.
     */
    public CreateChannelOffsetOptions(Double redPhase, Double greenPhase, Double bluePhase) {
        this.bluePhase = bluePhase;
        this.greenPhase = greenPhase;
        this.overflow = null;
        this.redPhase = redPhase;
    }

    /**
     * Creates options for `CreateChannelOffsetOptions` with positional values.
     */
    public CreateChannelOffsetOptions(Double redPhase, Double greenPhase, Double bluePhase, Long overflow) {
        this.bluePhase = bluePhase;
        this.greenPhase = greenPhase;
        this.overflow = overflow;
        this.redPhase = redPhase;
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
     * Builder for {@link CreateChannelOffsetOptions}.
     */
    public static final class Builder {
        private Double bluePhase;
        private Double greenPhase;
        private Long overflow;
        private Double redPhase;

        /**
         * Blue Phase.
         */
        public Builder bluePhase(Double value) {
            this.bluePhase = value;
            return this;
        }

        /**
         * Green Phase.
         */
        public Builder greenPhase(Double value) {
            this.greenPhase = value;
            return this;
        }

        /**
         * Overflow (0: Wrap, 1: Solarize, 2: Polarize).
         */
        public Builder overflow(Long value) {
            this.overflow = value;
            return this;
        }

        /**
         * Red Phase.
         */
        public Builder redPhase(Double value) {
            this.redPhase = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateChannelOffsetOptions build() {
            return new CreateChannelOffsetOptions(this);
        }
    }
}
