package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera2d;
import java.util.List;

/**
 * A request to sample a 2D camera.
 */
public final class Camera2dStateOptions {
    /**
     * The camera to sample.
     */
    public final Camera2d camera;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Camera2dStateOptions(Builder builder) {
        this.camera = builder.camera;
        this.time = builder.time;
    }

    /**
     * Creates options for `Camera2dStateOptions` with positional values.
     */
    public Camera2dStateOptions(Camera2d camera, Double time) {
        java.util.Objects.requireNonNull(camera, "camera");
        java.util.Objects.requireNonNull(time, "time");
        this.camera = camera;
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
     * Builder for {@link Camera2dStateOptions}.
     */
    public static final class Builder {
        private Camera2d camera;
        private Double time;

        /**
         * The camera to sample.
         */
        public Builder camera(Camera2d value) {
            this.camera = value;
            return this;
        }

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
        public Camera2dStateOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(time, "time");
            return new Camera2dStateOptions(this);
        }
    }
}
