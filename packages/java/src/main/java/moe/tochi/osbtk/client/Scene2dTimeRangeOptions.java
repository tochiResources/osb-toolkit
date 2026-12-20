package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene2d;
import java.util.List;
import java.util.Map;

/**
 * A `Scene2d.timeRange` request: read a scene's keyframed span.
 */
public final class Scene2dTimeRangeOptions {
    /**
     * The scene to inspect.
     */
    public final Scene2d scene;

    private Scene2dTimeRangeOptions(Builder builder) {
        this.scene = builder.scene;
    }

    /**
     * Creates options for `Scene2dTimeRangeOptions` with positional values.
     */
    public Scene2dTimeRangeOptions(Scene2d scene) {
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
     * Builder for {@link Scene2dTimeRangeOptions}.
     */
    public static final class Builder {
        private Scene2d scene;

        /**
         * The scene to inspect.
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
        public Scene2dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene2dTimeRangeOptions(this);
        }
    }
}
