package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene2d;
import java.util.List;

/**
 * Wire request for `Scene2d.activeCamera` with its payload fields.
 */
public final class Scene2dActiveCameraOptions {
    /**
     * The scene to inspect.
     */
    public final Scene2d scene;
    /**
     * The query time in milliseconds (any time when omitted).
     */
    public final Double time;

    private Scene2dActiveCameraOptions(Builder builder) {
        this.scene = builder.scene;
        this.time = builder.time;
    }

    /**
     * Creates options for `Scene2dActiveCameraOptions` with positional values.
     */
    public Scene2dActiveCameraOptions(Scene2d scene) {
        java.util.Objects.requireNonNull(scene, "scene");
        this.scene = scene;
        this.time = null;
    }

    /**
     * Creates options for `Scene2dActiveCameraOptions` with positional values.
     */
    public Scene2dActiveCameraOptions(Scene2d scene, Double time) {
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
     * Builder for {@link Scene2dActiveCameraOptions}.
     */
    public static final class Builder {
        private Scene2d scene;
        private Double time;

        /**
         * The scene to inspect.
         */
        public Builder scene(Scene2d value) {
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
        public Scene2dActiveCameraOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene2dActiveCameraOptions(this);
        }
    }
}
