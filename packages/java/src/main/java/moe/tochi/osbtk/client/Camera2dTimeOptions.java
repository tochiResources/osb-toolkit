package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 2D camera time request.
 */
public final class Camera2dTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Camera2dTimeOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `Camera2dTimeOptions` with positional values.
     */
    public Camera2dTimeOptions(Double time) {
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
     * Builder for {@link Camera2dTimeOptions}.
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
        public Camera2dTimeOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new Camera2dTimeOptions(this);
        }
    }
}
