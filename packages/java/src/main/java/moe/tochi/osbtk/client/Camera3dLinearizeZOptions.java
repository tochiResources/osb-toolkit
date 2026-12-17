package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dState;
import java.util.List;
import java.util.Map;

/**
 * Linearize a normalized device depth value through the camera's clip planes.
 */
public final class Camera3dLinearizeZOptions {
    /**
     * The sampled camera state.
     */
    public final Camera3dState camera;
    /**
     * The normalized device depth.
     */
    public final Double z;

    private Camera3dLinearizeZOptions(Builder builder) {
        this.camera = builder.camera;
        this.z = builder.z;
    }

    /**
     * Creates options for `Camera3dLinearizeZOptions` with positional values.
     */
    public Camera3dLinearizeZOptions(Camera3dState camera, Double z) {
        java.util.Objects.requireNonNull(camera, "camera");
        java.util.Objects.requireNonNull(z, "z");
        this.camera = camera;
        this.z = z;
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
     * Builder for {@link Camera3dLinearizeZOptions}.
     */
    public static final class Builder {
        private Camera3dState camera;
        private Double z;

        /**
         * The sampled camera state.
         */
        public Builder camera(Camera3dState value) {
            this.camera = value;
            return this;
        }

        /**
         * The normalized device depth.
         */
        public Builder z(Double value) {
            this.z = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Camera3dLinearizeZOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(z, "z");
            return new Camera3dLinearizeZOptions(this);
        }
    }
}
