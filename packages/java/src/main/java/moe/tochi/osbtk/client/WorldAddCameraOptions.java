package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneCameraValue;
import java.util.List;
import java.util.Map;

/**
 * Wire request for `World.addCamera` with its payload fields.
 */
public final class WorldAddCameraOptions {
    /**
     * The camera to add.
     */
    public final SceneCameraValue camera;

    private WorldAddCameraOptions(Builder builder) {
        this.camera = builder.camera;
    }

    /**
     * Creates options for `WorldAddCameraOptions` with positional values.
     */
    public WorldAddCameraOptions(SceneCameraValue camera) {
        java.util.Objects.requireNonNull(camera, "camera");
        this.camera = camera;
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
     * Builder for {@link WorldAddCameraOptions}.
     */
    public static final class Builder {
        private SceneCameraValue camera;

        /**
         * The camera to add.
         */
        public Builder camera(SceneCameraValue value) {
            this.camera = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldAddCameraOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            return new WorldAddCameraOptions(this);
        }
    }
}
