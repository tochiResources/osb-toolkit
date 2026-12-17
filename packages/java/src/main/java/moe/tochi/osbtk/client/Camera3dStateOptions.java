package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to sample a 3D camera.
 */
public final class Camera3dStateOptions {
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Camera3dStateOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `Camera3dStateOptions` with positional values.
     */
    public Camera3dStateOptions(Double time) {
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
     * Builder for {@link Camera3dStateOptions}.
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
        public Camera3dStateOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new Camera3dStateOptions(this);
        }
    }
}
