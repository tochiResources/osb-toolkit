package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera2d;
import moe.tochi.osbtk.model.Scene2d;
import java.util.List;

/**
 * Wire request for `Scene2d.addCamera` with its payload fields.
 */
public final class Scene2dAddCameraOptions {
    /**
     * The camera to add.
     */
    public final Camera2d camera;
    /**
     * The scene to update.
     */
    public final Scene2d scene;

    private Scene2dAddCameraOptions(Builder builder) {
        this.camera = builder.camera;
        this.scene = builder.scene;
    }

    /**
     * Creates options for `Scene2dAddCameraOptions` with positional values.
     */
    public Scene2dAddCameraOptions(Camera2d camera, Scene2d scene) {
        java.util.Objects.requireNonNull(camera, "camera");
        java.util.Objects.requireNonNull(scene, "scene");
        this.camera = camera;
        this.scene = scene;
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
     * Builder for {@link Scene2dAddCameraOptions}.
     */
    public static final class Builder {
        private Camera2d camera;
        private Scene2d scene;

        /**
         * The camera to add.
         */
        public Builder camera(Camera2d value) {
            this.camera = value;
            return this;
        }

        /**
         * The scene to update.
         */
        public Builder scene(Scene2d value) {
            this.scene = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Scene2dAddCameraOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene2dAddCameraOptions(this);
        }
    }
}
