package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `IDentifier` 3D Channel effect.
 */
public final class CreateIDentifierOptions {
    /**
     * Channel Type (0: Object ID, 1: Material ID).
     */
    public final Long channelType;
    /**
     * Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw).
     */
    public final Long display;
    /**
     * ID [range 0..65535].
     */
    public final Double id;

    private CreateIDentifierOptions(Builder builder) {
        this.channelType = builder.channelType;
        this.display = builder.display;
        this.id = builder.id;
    }

    /**
     * Creates options for `CreateIDentifierOptions` with positional values.
     */
    public CreateIDentifierOptions() {
        this.channelType = null;
        this.display = null;
        this.id = null;
    }

    /**
     * Creates options for `CreateIDentifierOptions` with positional values.
     */
    public CreateIDentifierOptions(Long channelType) {
        this.channelType = channelType;
        this.display = null;
        this.id = null;
    }

    /**
     * Creates options for `CreateIDentifierOptions` with positional values.
     */
    public CreateIDentifierOptions(Long channelType, Long display) {
        this.channelType = channelType;
        this.display = display;
        this.id = null;
    }

    /**
     * Creates options for `CreateIDentifierOptions` with positional values.
     */
    public CreateIDentifierOptions(Long channelType, Long display, Double id) {
        this.channelType = channelType;
        this.display = display;
        this.id = id;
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
     * Builder for {@link CreateIDentifierOptions}.
     */
    public static final class Builder {
        private Long channelType;
        private Long display;
        private Double id;

        /**
         * Channel Type (0: Object ID, 1: Material ID).
         */
        public Builder channelType(Long value) {
            this.channelType = value;
            return this;
        }

        /**
         * Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw).
         */
        public Builder display(Long value) {
            this.display = value;
            return this;
        }

        /**
         * ID [range 0..65535].
         */
        public Builder id(Double value) {
            this.id = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateIDentifierOptions build() {
            return new CreateIDentifierOptions(this);
        }
    }
}
