package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dInput;
import java.util.List;

/**
 * A request to sample a 3D camera.
 */
public final class Camera3dStateOptions {
    /**
     * The camera to sample.
     */
    public final Camera3dInput camera;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Camera3dStateOptions(Builder builder) {
        this.camera = builder.camera;
        this.time = builder.time;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Camera3dInput camera;
        private Double time;

        public Builder camera(Camera3dInput value) {
            this.camera = value;
            return this;
        }

        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        public Camera3dStateOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(time, "time");
            return new Camera3dStateOptions(this);
        }
    }
}
