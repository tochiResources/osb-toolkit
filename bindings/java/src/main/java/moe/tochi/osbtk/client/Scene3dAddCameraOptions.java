package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dInput;
import moe.tochi.osbtk.model.Scene3dInput;
import java.util.List;

/**
 * Wire request for `Scene3d.addCamera` with its payload fields.
 */
public final class Scene3dAddCameraOptions {
    /**
     * The camera to add.
     */
    public final Camera3dInput camera;
    /**
     * The scene to update.
     */
    public final Scene3dInput scene;

    private Scene3dAddCameraOptions(Builder builder) {
        this.camera = builder.camera;
        this.scene = builder.scene;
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
        private Camera3dInput camera;
        private Scene3dInput scene;

        /**
         * The camera to add.
         */
        public Builder camera(Camera3dInput value) {
            this.camera = value;
            return this;
        }

        /**
         * The scene to update.
         */
        public Builder scene(Scene3dInput value) {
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
