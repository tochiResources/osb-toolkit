package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dState;
import java.util.List;
import java.util.Map;

/**
 * Evaluate the camera's near/far distance fade opacity at a depth.
 */
public final class Camera3dOpacityAtOptions {
    /**
     * The sampled camera state.
     */
    public final Camera3dState camera;
    /**
     * The projected `w` distance.
     */
    public final Double distance;

    private Camera3dOpacityAtOptions(Builder builder) {
        this.camera = builder.camera;
        this.distance = builder.distance;
    }

    /**
     * Creates options for `Camera3dOpacityAtOptions` with positional values.
     */
    public Camera3dOpacityAtOptions(Camera3dState camera, Double distance) {
        java.util.Objects.requireNonNull(camera, "camera");
        java.util.Objects.requireNonNull(distance, "distance");
        this.camera = camera;
        this.distance = distance;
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
     * Builder for {@link Camera3dOpacityAtOptions}.
     */
    public static final class Builder {
        private Camera3dState camera;
        private Double distance;

        /**
         * The sampled camera state.
         */
        public Builder camera(Camera3dState value) {
            this.camera = value;
            return this;
        }

        /**
         * The projected `w` distance.
         */
        public Builder distance(Double value) {
            this.distance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Camera3dOpacityAtOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(distance, "distance");
            return new Camera3dOpacityAtOptions(this);
        }
    }
}
