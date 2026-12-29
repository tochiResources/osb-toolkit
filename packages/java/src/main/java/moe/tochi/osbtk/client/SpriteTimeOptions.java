package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A sprite handle pair plus a sample time.
 */
public final class SpriteTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private SpriteTimeOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `SpriteTimeOptions` with positional values.
     */
    public SpriteTimeOptions(Double time) {
        java.util.Objects.requireNonNull(time, "time");
        this.time = time;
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
     * Builder for {@link SpriteTimeOptions}.
     */
    public static final class Builder {
        private Double time;

        /**
         * The sample time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteTimeOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new SpriteTimeOptions(this);
        }
    }
}
