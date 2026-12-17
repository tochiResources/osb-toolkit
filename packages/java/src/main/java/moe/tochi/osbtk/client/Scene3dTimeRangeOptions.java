package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene3d;
import java.util.List;
import java.util.Map;

/**
 * A `Scene3d.timeRange` request: read a scene's keyframed span.
 */
public final class Scene3dTimeRangeOptions {
    /**
     * The scene to inspect.
     */
    public final Scene3d scene;

    private Scene3dTimeRangeOptions(Builder builder) {
        this.scene = builder.scene;
    }

    /**
     * Creates options for `Scene3dTimeRangeOptions` with positional values.
     */
    public Scene3dTimeRangeOptions(Scene3d scene) {
        java.util.Objects.requireNonNull(scene, "scene");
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
     * Builder for {@link Scene3dTimeRangeOptions}.
     */
    public static final class Builder {
        private Scene3d scene;

        /**
         * The scene to inspect.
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
        public Scene3dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene3dTimeRangeOptions(this);
        }
    }
}
