package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Scene3d;
import java.util.List;

/**
 * Wire request for `Scene3d.addCamera` with its payload fields.
 */
public final class Scene3dAddCameraOptions {
    /**
     * The camera to add.
     */
    public final Camera3d camera;
    /**
     * The scene to update.
     */
    public final Scene3d scene;

    private Scene3dAddCameraOptions(Builder builder) {
        this.camera = builder.camera;
        this.scene = builder.scene;
    }

    /**
     * Creates options for `Scene3dAddCameraOptions` with positional values.
     */
    public Scene3dAddCameraOptions(Camera3d camera, Scene3d scene) {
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
     * Builder for {@link Scene3dAddCameraOptions}.
     */
    public static final class Builder {
        private Camera3d camera;
        private Scene3d scene;

        /**
         * The camera to add.
         */
        public Builder camera(Camera3d value) {
            this.camera = value;
            return this;
        }

        /**
         * The scene to update.
         */
        public Builder scene(Scene3d value) {
            this.scene = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Scene3dAddCameraOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene3dAddCameraOptions(this);
        }
    }
}
