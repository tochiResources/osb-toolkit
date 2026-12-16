package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene3d;
import java.util.List;

/**
 * Wire request for `Scene3d.activeCamera` with its payload fields.
 */
public final class Scene3dActiveCameraOptions {
    /**
     * The scene to inspect.
     */
    public final Scene3d scene;
    /**
     * The query time in milliseconds (any time when omitted).
     */
    public final Double time;

    private Scene3dActiveCameraOptions(Builder builder) {
        this.scene = builder.scene;
        this.time = builder.time;
    }

    /**
     * Creates options for `Scene3dActiveCameraOptions` with positional values.
     */
    public Scene3dActiveCameraOptions(Scene3d scene) {
        java.util.Objects.requireNonNull(scene, "scene");
        this.scene = scene;
        this.time = null;
    }

    /**
     * Creates options for `Scene3dActiveCameraOptions` with positional values.
     */
    public Scene3dActiveCameraOptions(Scene3d scene, Double time) {
        java.util.Objects.requireNonNull(scene, "scene");
        this.scene = scene;
        this.time = time;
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
     * Builder for {@link Scene3dActiveCameraOptions}.
     */
    public static final class Builder {
        private Scene3d scene;
        private Double time;

        /**
         * The scene to inspect.
         */
        public Builder scene(Scene3d value) {
            this.scene = value;
            return this;
        }

        /**
         * The query time in milliseconds (any time when omitted).
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Scene3dActiveCameraOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene3dActiveCameraOptions(this);
        }
    }
}
