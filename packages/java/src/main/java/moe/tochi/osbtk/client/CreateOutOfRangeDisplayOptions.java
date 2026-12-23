package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Out-of-Range Display` Utility effect.
 */
public final class CreateOutOfRangeDisplayOptions {
    /**
     * Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance).
     */
    public final Long channel;
    /**
     * Highlight Color.
     */
    public final Color4 highlightColor;

    private CreateOutOfRangeDisplayOptions(Builder builder) {
        this.channel = builder.channel;
        this.highlightColor = builder.highlightColor;
    }

    /**
     * Creates options for `CreateOutOfRangeDisplayOptions` with positional values.
     */
    public CreateOutOfRangeDisplayOptions() {
        this.channel = null;
        this.highlightColor = null;
    }

    /**
     * Creates options for `CreateOutOfRangeDisplayOptions` with positional values.
     */
    public CreateOutOfRangeDisplayOptions(Long channel) {
        this.channel = channel;
        this.highlightColor = null;
    }

    /**
     * Creates options for `CreateOutOfRangeDisplayOptions` with positional values.
     */
    public CreateOutOfRangeDisplayOptions(Long channel, Color4 highlightColor) {
        this.channel = channel;
        this.highlightColor = highlightColor;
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
     * Builder for {@link CreateOutOfRangeDisplayOptions}.
     */
    public static final class Builder {
        private Long channel;
        private Color4 highlightColor;

        /**
         * Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance).
         */
        public Builder channel(Long value) {
            this.channel = value;
            return this;
        }

        /**
         * Highlight Color.
         */
        public Builder highlightColor(Color4 value) {
            this.highlightColor = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOutOfRangeDisplayOptions build() {
            return new CreateOutOfRangeDisplayOptions(this);
        }
    }
}
