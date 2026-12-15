package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Scene2dInput;
import java.util.List;

/**
 * Wire request for `Scene2d.addCamera` with its payload fields.
 */
public final class Scene2dAddCameraOptions {
    /**
     * The camera to add.
     */
    public final Camera2dInput camera;
    /**
     * The scene to update.
     */
    public final Scene2dInput scene;

    private Scene2dAddCameraOptions(Builder builder) {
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
     * Builder for {@link Scene2dAddCameraOptions}.
     */
    public static final class Builder {
        private Camera2dInput camera;
        private Scene2dInput scene;

        /**
         * The camera to add.
         */
        public Builder camera(Camera2dInput value) {
            this.camera = value;
            return this;
        }

        /**
         * The scene to update.
         */
        public Builder scene(Scene2dInput value) {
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
