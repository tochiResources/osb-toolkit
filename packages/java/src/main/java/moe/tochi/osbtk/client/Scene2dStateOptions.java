package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 2D scene sampling request.
 */
public final class Scene2dStateOptions {
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Scene2dStateOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `Scene2dStateOptions` with positional values.
     */
    public Scene2dStateOptions(Double time) {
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
     * Builder for {@link Scene2dStateOptions}.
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
        public Scene2dStateOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new Scene2dStateOptions(this);
        }
    }
}
