package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Backwards` Audio effect.
 */
public final class CreateBackwardsOptions {
    /**
     * Swap Channels.
     */
    public final Boolean swapChannels;

    private CreateBackwardsOptions(Builder builder) {
        this.swapChannels = builder.swapChannels;
    }

    /**
     * Creates options for `CreateBackwardsOptions` with positional values.
     */
    public CreateBackwardsOptions() {
        this.swapChannels = null;
    }

    /**
     * Creates options for `CreateBackwardsOptions` with positional values.
     */
    public CreateBackwardsOptions(Boolean swapChannels) {
        this.swapChannels = swapChannels;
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
     * Builder for {@link CreateBackwardsOptions}.
     */
    public static final class Builder {
        private Boolean swapChannels;

        /**
         * Swap Channels.
         */
        public Builder swapChannels(Boolean value) {
            this.swapChannels = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBackwardsOptions build() {
            return new CreateBackwardsOptions(this);
        }
    }
}
