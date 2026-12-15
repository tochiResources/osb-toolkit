package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dState;
import java.util.List;

/**
 * A `Camera3d.linearizeZ` request.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Camera3dState camera;
        private Double z;

        public Builder camera(Camera3dState value) {
            this.camera = value;
            return this;
        }

        public Builder z(Double value) {
            this.z = value;
            return this;
        }

        public Camera3dLinearizeZOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(z, "z");
            return new Camera3dLinearizeZOptions(this);
        }
    }
}
