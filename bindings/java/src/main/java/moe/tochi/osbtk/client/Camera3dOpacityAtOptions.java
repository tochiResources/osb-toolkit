package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dState;
import java.util.List;

/**
 * A `Camera3d.opacityAt` request.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Camera3dState camera;
        private Double distance;

        public Builder camera(Camera3dState value) {
            this.camera = value;
            return this;
        }

        public Builder distance(Double value) {
            this.distance = value;
            return this;
        }

        public Camera3dOpacityAtOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(distance, "distance");
            return new Camera3dOpacityAtOptions(this);
        }
    }
}
