package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera2dInput;
import java.util.List;

/**
 * A request to sample a 2D camera.
 */
public final class Camera2dStateOptions {
    /**
     * The camera to sample.
     */
    public final Camera2dInput camera;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Camera2dStateOptions(Builder builder) {
        this.camera = builder.camera;
        this.time = builder.time;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Camera2dInput camera;
        private Double time;

        public Builder camera(Camera2dInput value) {
            this.camera = value;
            return this;
        }

        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        public Camera2dStateOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(time, "time");
            return new Camera2dStateOptions(this);
        }
    }
}
